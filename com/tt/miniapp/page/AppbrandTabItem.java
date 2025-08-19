package com.tt.miniapp.page;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes23.dex */
public class AppbrandTabItem extends RelativeLayout {
    public View mMiddleView;
    public ImageView mRedDotImageView;
    public ImageView mRedDotMoreImageView;
    public TextView mRedDotNumberTextView;
    public ImageView mTabImageView;
    public TextView mTabTextView;

    public static void android_view_View_fork_by_sceneContext_setId(View view, int i) {
        view.setId(i);
        SceneContextHookUtil.setViewInvokePoint(view, "com.tt.miniapp.page.AppbrandTabItem.initView()");
    }

    public static void android_widget_ImageView_fork_by_sceneContext_setId(ImageView imageView, int i) {
        imageView.setId(i);
        SceneContextHookUtil.setViewInvokePoint(imageView, "com.tt.miniapp.page.AppbrandTabItem.createTabImageView()");
    }

    public static void android_widget_TextView_fork_by_sceneContext_setId(TextView textView, int i) {
        textView.setId(i);
        SceneContextHookUtil.setViewInvokePoint(textView, "com.tt.miniapp.page.AppbrandTabItem.createRedDotNumberTxtView()");
    }

    public boolean com_tt_miniapp_page_AppbrandTabItem__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_page_AppbrandTabItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public View getMiddleView() {
        return this.mMiddleView;
    }

    public ImageView getRedDotImageView() {
        return this.mRedDotImageView;
    }

    public ImageView getRedDotMoreImageView() {
        return this.mRedDotMoreImageView;
    }

    public TextView getRedDotNumberTextView() {
        return this.mRedDotNumberTextView;
    }

    public ImageView getTabImageView() {
        return this.mTabImageView;
    }

    public TextView getTabTextView() {
        return this.mTabTextView;
    }

    public AppbrandTabItem(Context context) {
        this(context, null);
    }

    private void createTabImageView(Context context) {
        ImageView imageView = new ImageView(context);
        this.mTabImageView = imageView;
        android_widget_ImageView_fork_by_sceneContext_setId(imageView, View.generateViewId());
        int iDip2Px = (int) UIUtils.dip2Px(context, 32.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iDip2Px, iDip2Px);
        layoutParams.addRule(14);
        layoutParams.topMargin = (int) UIUtils.dip2Px(context, 2.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mTabImageView, layoutParams);
    }

    private void createRedDotImageView(Context context) {
        ImageView imageView = new ImageView(context);
        this.mRedDotImageView = imageView;
        android_widget_ImageView_fork_by_sceneContext_setId(imageView, View.generateViewId());
        int iDip2Px = (int) UIUtils.dip2Px(context, 6.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iDip2Px, iDip2Px);
        layoutParams.leftMargin = (int) UIUtils.dip2Px(context, 8.5f);
        layoutParams.topMargin = (int) UIUtils.dip2Px(context, 3.5f);
        layoutParams.addRule(17, this.mMiddleView.getId());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mRedDotImageView, layoutParams);
        this.mRedDotImageView.setVisibility(8);
    }

    private void createRedDotMoreImageView(Context context) {
        ImageView imageView = new ImageView(context);
        this.mRedDotMoreImageView = imageView;
        android_widget_ImageView_fork_by_sceneContext_setId(imageView, View.generateViewId());
        this.mRedDotMoreImageView.setImageDrawable(context.getResources().getDrawable(R.drawable.__res_0x7f084665));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(17, this.mMiddleView.getId());
        layoutParams.leftMargin = (int) UIUtils.dip2Px(context, 9.5f);
        layoutParams.topMargin = (int) UIUtils.dip2Px(context, 1.0f);
        this.mRedDotMoreImageView.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mRedDotMoreImageView, layoutParams);
    }

    private void createRedDotNumberTxtView(Context context) {
        TextView textView = new TextView(context);
        this.mRedDotNumberTextView = textView;
        android_widget_TextView_fork_by_sceneContext_setId(textView, View.generateViewId());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, (int) UIUtils.dip2Px(context, 12.0f));
        layoutParams.setMarginStart((int) UIUtils.dip2Px(context, 5.5f));
        layoutParams.addRule(17, this.mMiddleView.getId());
        this.mRedDotNumberTextView.setGravity(17);
        this.mRedDotNumberTextView.setIncludeFontPadding(false);
        this.mRedDotNumberTextView.setPaddingRelative((int) UIUtils.dip2Px(context, 4.0f), 0, (int) UIUtils.dip2Px(context, 4.0f), 0);
        this.mRedDotNumberTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061372));
        this.mRedDotNumberTextView.setTextSize(8.0f);
        this.mRedDotNumberTextView.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mRedDotNumberTextView, layoutParams);
    }

    private void createTabTextView(Context context) {
        TextView textView = new TextView(context);
        this.mTabTextView = textView;
        android_widget_TextView_fork_by_sceneContext_setId(textView, View.generateViewId());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(3, this.mTabImageView.getId());
        layoutParams.addRule(14);
        this.mTabTextView.setSingleLine(true);
        this.mTabTextView.setIncludeFontPadding(false);
        this.mTabTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060e19));
        this.mTabTextView.setTextSize(10.0f);
        this.mTabTextView.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mTabTextView, layoutParams);
    }

    private void initView(Context context) {
        setClickable(true);
        setFocusable(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams((int) UIUtils.dip2Px(context, 55.0f), (int) UIUtils.dip2Px(context, 51.0f));
        int iDip2Px = (int) UIUtils.dip2Px(context, 1.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        setPaddingRelative(0, iDip2Px, 0, iDip2Px);
        View view = new View(context);
        this.mMiddleView = view;
        android_view_View_fork_by_sceneContext_setId(view, View.generateViewId());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(0, 0);
        layoutParams2.addRule(14);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mMiddleView, layoutParams2);
        addView(this.mMiddleView);
        createTabImageView(context);
        addView(this.mTabImageView);
        createRedDotImageView(context);
        addView(this.mRedDotImageView);
        createRedDotNumberTxtView(context);
        addView(this.mRedDotNumberTextView);
        createRedDotMoreImageView(context);
        addView(this.mRedDotMoreImageView);
        createTabTextView(context);
        addView(this.mTabTextView);
    }

    public AppbrandTabItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static boolean com_tt_miniapp_page_AppbrandTabItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AppbrandTabItem appbrandTabItem, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(appbrandTabItem.com_tt_miniapp_page_AppbrandTabItem__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, appbrandTabItem);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.pag.AppbrandTabItem", "com_tt_miniapp_page_AppbrandTabItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public AppbrandTabItem(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView(context);
    }
}
