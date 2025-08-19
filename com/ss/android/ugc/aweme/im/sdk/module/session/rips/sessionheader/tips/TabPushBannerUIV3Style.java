package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips;

import X.C15JX;
import X.C1882040yxz;
import X.C20540815Jb;
import X.C20540915Jc;
import X.C403960Flv;
import X.InterfaceC1728110uxi;
import Y.ACListenerS18S0200000_4;
import Y.AObjectS179S0100000_42;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.experiment.IMMessageTabBigFontOpt;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes38.dex */
public final class TabPushBannerUIV3Style extends RipsUI<TabPushBannerLogicV3, C15JX> {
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
        return R.layout.__res_0x7f0d1b58;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        IMExtKt.LJIIJ(RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.TabPushBannerUIV3Style.onCreate.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C15JX) obj).a);
            }
        }), AFLambdaS365S0000000_12.get$arr$(429)), getLifecycleOwner(), new AObjectS179S0100000_42(this, 95));
    }

    public final void setContentView(DuxTextView duxTextView) {
        this.contentView = duxTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabPushBannerUIV3Style(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.bn0);
        if (duxTextView != null) {
            C20540915Jc c20540915Jc = C20540815Jb.LIZ;
            Context context = duxTextView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            duxTextView.setText(C20540815Jb.LIZ(context, null));
        } else {
            duxTextView = null;
        }
        this.contentView = duxTextView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(myView, new ACListenerS18S0200000_4(myView, this, 203));
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.bm_);
        if (imageView != null) {
            if (C403960Flv.LIZJ) {
                imageView.setVisibility(8);
            } else if (C403960Flv.LIZLLL) {
                imageView.setVisibility(0);
            }
        }
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.TabPushBannerUIV3Style.onViewCreated.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C15JX) obj).a);
            }
        }).observe(getLifecycleOwner(), new C1882040yxz(new ALambdaS903S0100000_19(myView, LivePhotoEditExperiments.DEFAULT)));
    }
}
