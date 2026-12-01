package com.gathin.tvhome;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;

/**
 * The open lock the icon-only network button (icon_only_buttons) shows while the configured VPN app's VPN is
 * down, held in {@link VpnBadge}'s red: the button's own tint (white, dark when focused) is ignored, so the one
 * state worth noticing stays red.
 */
final class VpnOffIcon extends DrawableWrapper {
    VpnOffIcon(Drawable openLock) {
        super(openLock.mutate());
        getDrawable().setTint(VpnBadge.RED);
    }

    @Override
    public void setTintList(ColorStateList tint) {
    }
}
