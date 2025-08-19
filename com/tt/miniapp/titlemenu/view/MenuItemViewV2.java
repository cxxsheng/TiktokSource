package com.tt.miniapp.titlemenu.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.util.LargeFontModeUtil;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MenuItemViewV2 extends IMenuItemView {
    public static void android_widget_ImageView_fork_by_sceneContext_setId(ImageView imageView, int i) {
        imageView.setId(i);
        SceneContextHookUtil.setViewInvokePoint(imageView, "com.tt.miniapp.titlemenu.view.MenuItemViewV2.<init>()");
    }

    public boolean com_tt_miniapp_titlemenu_view_MenuItemViewV2__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tt.miniapp.titlemenu.view.IMenuItemView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_titlemenu_view_MenuItemViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuItemViewV2(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        LargeFontModeUtil largeFontModeUtil = LargeFontModeUtil.INSTANCE;
        this.mIconWidth = largeFontModeUtil.getMiddlePx(48.0f);
        this.mIconHeight = largeFontModeUtil.getMiddlePx(48.0f);
        this.mIconImageView = new ImageView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mIconImageView, new LinearLayout.LayoutParams(this.mIconWidth, this.mIconHeight));
        this.mIconImageView.setImageDrawable(new ColorDrawable(-1));
        int iDip2Px = (int) UIUtils.dip2Px(context, 12.0f);
        this.mIconImageView.setPadding(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
        android_widget_ImageView_fork_by_sceneContext_setId(this.mIconImageView, LinearLayout.generateViewId());
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(ResUtils.getColor(R.color.__res_0x7f060e6c));
        gradientDrawable.setShape(1);
        this.mIconImageView.setBackground(gradientDrawable);
        this.mLabelTextView = new TextView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) UIUtils.dip2Px(context, 66.0f), -2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mLabelTextView, layoutParams);
        this.mLabelTextView.setTextColor(ResUtils.getColor(R.color.__res_0x7f0602ad));
        this.mLabelTextView.setTextSize(1, (int) ((11 * largeFontModeUtil.getMiddleRatio()) + 0.5f));
        layoutParams.topMargin = (int) UIUtils.dip2Px(context, 8.0f);
        this.mLabelTextView.setGravity(17);
        this.mLabelTextView.setMaxLines(2);
        this.mLabelTextView.setEllipsize(TextUtils.TruncateAt.END);
        this.mLabelTextView.setLineSpacing(UIUtils.dip2Px(context, 2.0f), 1.0f);
        addView(this.mIconImageView);
        addView(this.mLabelTextView);
        setOrientation(1);
        setGravity(17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-2, -2));
    }

    public static boolean com_tt_miniapp_titlemenu_view_MenuItemViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(MenuItemViewV2 menuItemViewV2, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(menuItemViewV2.com_tt_miniapp_titlemenu_view_MenuItemViewV2__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, menuItemViewV2);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.tit2.v.MenuItemViewV2", "com_tt_miniapp_titlemenu_view_MenuItemViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
