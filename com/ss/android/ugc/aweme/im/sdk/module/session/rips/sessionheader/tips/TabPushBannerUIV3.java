package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips;

import X.C15JX;
import X.C1882040yxz;
import X.C20540815Jb;
import X.C20540915Jc;
import X.InterfaceC1728110uxi;
import Y.ACListenerS18S0200000_4;
import Y.AObjectS179S0100000_42;
import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.experiment.IMMessageTabBigFontOpt;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes38.dex */
public final class TabPushBannerUIV3 extends RipsUI<TabPushBannerLogicV3, C15JX> {
    public DuxTextView contentView;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final DuxTextView getContentView() {
        return this.contentView;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C15JX initialState() {
        return new C15JX(false);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        if (IMMessageTabBigFontOpt.LIZ()) {
            return R.layout.__res_0x7f0d1b57;
        }
        return R.layout.__res_0x7f0d1b56;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        IMExtKt.LJIIJ(RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.TabPushBannerUIV3.onCreate.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C15JX) obj).a);
            }
        }), AFLambdaS365S0000000_12.get$arr$(428)), getLifecycleOwner(), new AObjectS179S0100000_42(this, 94));
    }

    public final void setContentView(DuxTextView duxTextView) {
        this.contentView = duxTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabPushBannerUIV3(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.bn0);
        if (duxTextView != null) {
            duxTextView.setMovementMethod(LinkMovementMethod.getInstance());
            C20540915Jc c20540915Jc = C20540815Jb.LIZ;
            Context context = duxTextView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            duxTextView.setText(C20540815Jb.LIZ(context, new ALambdaS888S0100000_4(this, 297)));
        } else {
            duxTextView = null;
        }
        this.contentView = duxTextView;
        DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.cy4);
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS18S0200000_4(duxImageView, this, 202));
        }
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.TabPushBannerUIV3.onViewCreated.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C15JX) obj).a);
            }
        }).observe(getLifecycleOwner(), new C1882040yxz(new ALambdaS903S0100000_19(myView, 499)));
    }
}
