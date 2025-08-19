package com.ss.android.ugc.aweme.im.business.chat.feature.stranger.unfold;

import X.C1711300uWb;
import X.C1720170uku;
import X.C1720800ulv;
import X.C2274008op;
import X.InterfaceC1728110uxi;
import Y.ACListenerS42S0100000_4;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.exview.ImImageView;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes29.dex */
public final class UnFoldStrangerBoxUI extends TopBarUI<UnFoldStrangerBoxLogic, C1711300uWb> {
    public ImImageView closeBtn;
    public TextView unfoldBtn;
    public TextView unfoldTextView;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1cf7;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1711300uWb initialState() {
        return new C1711300uWb(false);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.stranger.unfold.UnFoldStrangerBoxUI.onAttach.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1711300uWb) obj).b);
            }
        }), AFLambdaS365S0000000_12.get$arr$(341)).observe(getLifecycleOwner(), new C2274008op(new ALambdaS918S0100000_34(this, 441)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnFoldStrangerBoxUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, DisplayTiming.Lazy);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.lei);
        ImImageView imImageView = null;
        if (textView != null) {
            String str = C1720170uku.LIZ;
            textView.setText(C1720170uku.LIZIZ);
        } else {
            textView = null;
        }
        this.unfoldTextView = textView;
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._3sj_res_0x7f0ac14a);
        if (textView2 != null) {
            String str2 = C1720170uku.LIZ;
            textView2.setText(C1720170uku.LIZ);
            C1720800ulv.LIZIZ(textView2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS42S0100000_4(this, 328));
        } else {
            textView2 = null;
        }
        this.unfoldBtn = textView2;
        ImImageView imImageView2 = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.cjk);
        if (imImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imImageView2, new ACListenerS42S0100000_4(this, 329));
            imImageView = imImageView2;
        }
        this.closeBtn = imImageView;
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.stranger.unfold.UnFoldStrangerBoxUI.onViewCreated.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1711300uWb) obj).b);
            }
        }).observe(getLifecycleOwner(), new C2274008op(new ALambdaS477S0200000_4(myView, this, 38)));
    }
}
