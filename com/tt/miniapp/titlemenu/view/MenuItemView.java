package com.tt.miniapp.titlemenu.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes4.dex */
public class MenuItemView extends IMenuItemView {
    public static void android_widget_ImageView_fork_by_sceneContext_setId(ImageView imageView, int i) {
        imageView.setId(i);
        SceneContextHookUtil.setViewInvokePoint(imageView, "com.tt.miniapp.titlemenu.view.MenuItemView.<init>()");
    }

    public boolean com_tt_miniapp_titlemenu_view_MenuItemView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tt.miniapp.titlemenu.view.IMenuItemView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_titlemenu_view_MenuItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public MenuItemView(Context context) {
        super(context);
        Context applicationContext = context.getApplicationContext();
        this.mIconWidth = (int) UIUtils.dip2Px(context, 48.0f);
        this.mIconHeight = (int) UIUtils.dip2Px(context, 48.0f);
        this.mIconImageView = new ImageView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mIconImageView, new LinearLayout.LayoutParams(this.mIconWidth, this.mIconHeight));
        this.mIconImageView.setImageDrawable(new ColorDrawable(-1));
        int iDip2Px = (int) UIUtils.dip2Px(context, 12.0f);
        this.mIconImageView.setPadding(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
        android_widget_ImageView_fork_by_sceneContext_setId(this.mIconImageView, View.generateViewId());
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(ResUtils.getColor(applicationContext, R.color.__res_0x7f060e6c));
        float morePanelItemCornerRadiusRatio = BdpCustomUiConfig.getMorePanelItemCornerRadiusRatio();
        int i = (int) (this.mIconHeight * morePanelItemCornerRadiusRatio);
        if (morePanelItemCornerRadiusRatio == 0.5d) {
            gradientDrawable.setShape(1);
        } else {
            gradientDrawable.setCornerRadius(i);
        }
        this.mIconImageView.setBackground(gradientDrawable);
        this.mLabelWidth = (int) UIUtils.dip2Px(context, 62.0f);
        this.mLabelHeight = (int) UIUtils.dip2Px(context, 14.0f);
        this.mLabelTextView = new TextView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.mLabelWidth, -2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mLabelTextView, layoutParams);
        this.mLabelTextView.setTextColor(ResUtils.getColor(applicationContext, R.color.__res_0x7f060e1a));
        this.mLabelTextView.setGravity(17);
        this.mLabelTextView.setTextSize(0, applicationContext.getResources().getDimension(R.dimen.__res_0x7f0707ba));
        this.mLabelTextView.setMaxLines(2);
        this.mLabelTextView.setEllipsize(TextUtils.TruncateAt.END);
        this.mLabelTextView.setLineSpacing(UIUtils.dip2Px(context, 2.0f), 1.0f);
        layoutParams.topMargin = (int) UIUtils.dip2Px(context, 6.0f);
        addView(this.mIconImageView);
        addView(this.mLabelTextView);
        int i2 = this.mIconWidth;
        int i3 = this.mLabelWidth;
        this.mItemWidth = i2 < i3 ? i3 : i2;
        this.mItemHeight = this.mIconHeight + this.mLabelHeight + layoutParams.topMargin;
        setOrientation(1);
        setGravity(17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-2, -2));
    }

    public static boolean com_tt_miniapp_titlemenu_view_MenuItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(MenuItemView menuItemView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(menuItemView.com_tt_miniapp_titlemenu_view_MenuItemView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, menuItemView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.tit2.v.MenuItemView", "com_tt_miniapp_titlemenu_view_MenuItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
