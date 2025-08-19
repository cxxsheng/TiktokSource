package com.ss.android.ugc.aweme.feed.bottombar.novel;

import X.C0XNL;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.infopanel.action.IDuxInfoPanelActionView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.bottombar.novel.DuxInfoPanelDoubleBtnWithCheckBoxActionView;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import defpackage.v2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class DuxInfoPanelDoubleBtnWithCheckBoxActionView extends LinearLayout implements IDuxInfoPanelActionView {
    public final DuxButton a;
    public final DuxButton b;
    public final DuxCheckBox c;
    public final DuxTextView d;

    @Override // com.bytedance.dux.infopanel.action.IDuxInfoPanelActionView
    public View getView() {
        return this;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.nov.DuxInfoPanelDoubleBtnWithCheckBoxActionView", "com_ss_android_ugc_aweme_feed_bottombar_novel_DuxInfoPanelDoubleBtnWithCheckBoxActionView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuxInfoPanelDoubleBtnWithCheckBoxActionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LinearLayout.inflate(context, R.layout.__res_0x7f0d0960, this);
        setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, -2));
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        setPadding(eCDensityUtil.getDp(16), eCDensityUtil.getDp(12), eCDensityUtil.getDp(16), eCDensityUtil.getDp(15));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cnr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (DuxButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cl__res_0x7f0a157d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (DuxButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b8a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (DuxCheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dhc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.d = duxTextView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS40S0100000_2(this, 2038));
        if (TiktokSkinHelper.isNightMode()) {
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BFFFFFFF"));
        }
    }

    public final void LIZ(CharSequence charSequence, String str, View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b.setText(charSequence);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, listener);
        if (str != null && str.length() != 0) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
            lightenImageRequestBuilderLoad.with(getContext());
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.05dx
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    if (bitmap == null) {
                        return;
                    }
                    DuxInfoPanelDoubleBtnWithCheckBoxActionView duxInfoPanelDoubleBtnWithCheckBoxActionView = this.a;
                    try {
                        duxInfoPanelDoubleBtnWithCheckBoxActionView.b.setIcon(new BitmapDrawable(duxInfoPanelDoubleBtnWithCheckBoxActionView.b.getResources(), bitmap));
                        duxInfoPanelDoubleBtnWithCheckBoxActionView.b.setIconGravity(2);
                        duxInfoPanelDoubleBtnWithCheckBoxActionView.b.setIconPadding(ECDensityUtil.INSTANCE.getDp(4));
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.bo.nov.DuxInfoPanelDoubleBtnWithCheckBoxActionView$configRightBtn$1", "ocom21", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            });
        }
    }
}
