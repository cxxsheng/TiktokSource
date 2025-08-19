package com.tt.miniapp.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.ui.image.RoundedImageView;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes4.dex */
public class ViewUtils {
    public static void setImageViewStyle(ImageView imageView, int i) {
        if (imageView != null && (imageView instanceof RoundedImageView) && i >= 0) {
            ((RoundedImageView) imageView).setCornerRadius(i);
        }
    }

    public static Drawable changeColor(Context context, int i, int i2) {
        Drawable drawableMutate = ContextCompat.getDrawable(context, i).mutate();
        DrawableCompat.wrap(drawableMutate);
        DrawableCompat.setTintList(drawableMutate, ColorStateList.valueOf(i2));
        return drawableMutate;
    }

    public static void setSwitchBgColor(Context context, AppbrandSwitch appbrandSwitch, String str) {
        if (appbrandSwitch == null || TextUtils.isEmpty(str)) {
            return;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{-16842912}, ResUtils.getDrawable(R.drawable.__res_0x7f085ccf));
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, changeColor(context, R.drawable.__res_0x7f085cd0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str)));
        appbrandSwitch.setTrackDrawable(stateListDrawable);
    }

    public static void setButtonStyle(Button button, String str, String str2, int i) {
        if (button == null) {
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (!TextUtils.isEmpty(str)) {
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        }
        if (!TextUtils.isEmpty(str2)) {
            button.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2));
        }
        if (i >= 0) {
            if (button.getMeasuredHeight() > 0 && i > button.getMeasuredHeight() / 2) {
                i = button.getMeasuredHeight() / 2;
            }
            gradientDrawable.setCornerRadius(i);
        }
        if (!TextUtils.isEmpty(str) || i >= 0) {
            button.setBackground(gradientDrawable);
        }
    }
}
