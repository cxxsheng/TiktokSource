package com.tt.miniapp.secrecy.ui;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.secrecy.SecrecyEntity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SecrecyTipViewHelper {
    public final SecrecyUIHelper uiHelper;

    public final SecrecyUIHelper getUiHelper() {
        return this.uiHelper;
    }

    public SecrecyTipViewHelper(SecrecyUIHelper uiHelper) {
        Intrinsics.checkNotNullParameter(uiHelper, "uiHelper");
        this.uiHelper = uiHelper;
    }

    public final View createTipView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SecrecyEntity shownEntity = this.uiHelper.getShownEntity();
        if (shownEntity != null) {
            int i = shownEntity.type;
            ImageView imageView = new ImageView(context);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) UIUtils.sp2Px(context, 12.0f), (int) UIUtils.sp2Px(context, 12.0f));
            layoutParams.rightMargin = (int) UIUtils.dip2Px(context, 2.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
            imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            imageView.setBackground(getTipIcon(context, i));
            TextView textView = new TextView(context);
            textView.setText(getTipStr(context, i));
            textView.setTextSize(12.0f);
            textView.setTextColor(ResUtils.getColor(R.color.__res_0x7f060450));
            textView.setTypeface(Typeface.create("sans-serif-medium", 0));
            LinearLayout linearLayout = new LinearLayout(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-2, -2));
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            int iDip2Px = (int) UIUtils.dip2Px(context, 4.0f);
            int iDip2Px2 = (int) UIUtils.dip2Px(context, 1.5f);
            linearLayout.setPadding(iDip2Px, iDip2Px2, iDip2Px, iDip2Px2);
            linearLayout.addView(imageView);
            linearLayout.addView(textView);
            linearLayout.setBackground(ResUtils.getDrawable(R.drawable.__res_0x7f084633));
            return linearLayout;
        }
        return null;
    }

    private final Drawable getTipIcon(Context context, int i) {
        if (i == MiniAppPermissions.RECORD_AUDIO.getPermissionId()) {
            return context.getDrawable(R.drawable.__res_0x7f0846d6);
        }
        if (i == MiniAppPermissions.LOCATION.getPermissionId()) {
            return context.getDrawable(R.drawable.__res_0x7f0846d4);
        }
        return null;
    }

    private final String getTipStr(Context context, int i) {
        if (i == MiniAppPermissions.RECORD_AUDIO.getPermissionId()) {
            return context.getString(R.string.__res_0x7f115b6a);
        }
        if (i == MiniAppPermissions.LOCATION.getPermissionId()) {
            return context.getString(R.string.__res_0x7f115b69);
        }
        return null;
    }
}
