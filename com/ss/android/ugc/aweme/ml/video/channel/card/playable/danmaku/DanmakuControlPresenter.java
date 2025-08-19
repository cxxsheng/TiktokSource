package com.ss.android.ugc.aweme.ml.video.channel.card.playable.danmaku;

import X.C0YXE;
import X.InterfaceC831630Wd4;
import Y.ACListenerS70S0100000_33;
import Y.AObjectS170S0100000_33;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.DanmakuControlStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class DanmakuControlPresenter extends MLVideoChannelBaseQPresenter {
    public final Lazy h;
    public final Lazy i;
    public final AObjectS170S0100000_33 j;
    public final AObjectS170S0100000_33 k;

    public DanmakuControlPresenter() {
        super(null);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 796));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 795));
        this.j = new AObjectS170S0100000_33(this, 304);
        this.k = new AObjectS170S0100000_33(this, 305);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QArchLiveData<Boolean> qArchLiveData;
        super.onUnBind();
        InterfaceC831630Wd4 interfaceC831630Wd4LIZ = PlayableCardDanmakuModuleKt.LIZ();
        if (interfaceC831630Wd4LIZ != null) {
            interfaceC831630Wd4LIZ.LJIIIIZZ(this.j);
        }
        C0YXE c0yxe = (C0YXE) this.h.getValue();
        if (c0yxe != null && (qArchLiveData = c0yxe.c) != null) {
            qArchLiveData.removeObserver(this.k);
        }
    }

    public final void Y(boolean z) {
        Aweme aweme;
        DanmakuControlStruct danmakuControlStruct;
        MLChannelPlayableCardModel mLChannelPlayableCardModel = this.f;
        boolean z2 = false;
        if (mLChannelPlayableCardModel != null && (aweme = mLChannelPlayableCardModel.a) != null && (danmakuControlStruct = aweme.danmakuControl) != null && danmakuControlStruct.enableDanmaku) {
            z2 = true;
        }
        if (!z2) {
            getQuery().find(R.id.j9a).gone();
            return;
        }
        ImageView imageView = (ImageView) getQuery().find(R.id.j9a).viewNullable();
        if (imageView != null) {
            imageView.setSelected(z);
        }
        if (z) {
            if (imageView != null) {
                imageView.setContentDescription("关闭弹幕");
            }
        } else {
            if (imageView == null) {
                return;
            }
            imageView.setContentDescription("开启弹幕");
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        Aweme aweme;
        DanmakuControlStruct danmakuControlStruct;
        String aid;
        Aweme aweme2;
        QArchLiveData<Boolean> qArchLiveData;
        super.onBind(qModel);
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        if (iDanmakuServiceLIZ.n0()) {
            IDanmakuService iDanmakuServiceLIZ2 = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ2, "getService(...)");
            int iO0 = iDanmakuServiceLIZ2.o0(true);
            IDanmakuService iDanmakuServiceLIZ3 = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ3, "getService(...)");
            int iO02 = iDanmakuServiceLIZ3.o0(false);
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{android.R.attr.state_selected}, getQContext().context().getDrawable(iO0));
            stateListDrawable.addState(new int[0], getQContext().context().getDrawable(iO02));
            AppCompatImageView appCompatImageView = (AppCompatImageView) getQuery().find(R.id.j9a).viewNullable();
            if (appCompatImageView != null) {
                appCompatImageView.setImageDrawable(stateListDrawable);
            }
        }
        MLChannelPlayableCardModel mLChannelPlayableCardModel = this.f;
        if (mLChannelPlayableCardModel != null && (aweme = mLChannelPlayableCardModel.a) != null && (danmakuControlStruct = aweme.danmakuControl) != null && danmakuControlStruct.enableDanmaku) {
            InterfaceC831630Wd4 interfaceC831630Wd4LIZ = PlayableCardDanmakuModuleKt.LIZ();
            if (interfaceC831630Wd4LIZ != null) {
                interfaceC831630Wd4LIZ.LJIIIZ(getQContext().lifecycleOwner(), this.j, false);
            }
            C0YXE c0yxe = (C0YXE) this.h.getValue();
            if (c0yxe != null && (qArchLiveData = c0yxe.c) != null) {
                qArchLiveData.observe(getQContext().lifecycleOwner(), this.k);
            }
            IDanmakuService iDanmakuServiceLIZ4 = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ4, "getService(...)");
            String strLIZIZ = PlayableCardDanmakuModuleKt.LIZIZ();
            MLChannelPlayableCardModel mLChannelPlayableCardModel2 = this.f;
            if (mLChannelPlayableCardModel2 != null && (aweme2 = mLChannelPlayableCardModel2.a) != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            Y(iDanmakuServiceLIZ4.T(strLIZIZ, aid));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getQuery().find(R.id.j9a).view(), new ACListenerS70S0100000_33(this, 13));
        } else {
            getQuery().find(R.id.j9a).gone();
        }
        View viewViewNullable = getQuery().find(R.id.j9a).viewNullable();
        if (viewViewNullable != null) {
            viewViewNullable.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.0YXJ
                @Override // android.view.View.AccessibilityDelegate
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setSelected(false);
                }
            });
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
