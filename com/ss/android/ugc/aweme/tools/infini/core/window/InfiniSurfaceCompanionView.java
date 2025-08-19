package com.ss.android.ugc.aweme.tools.infini.core.window;

import X.C0S4R;
import X.C0XNL;
import X.InterfaceC741090SvQ;
import X.InterfaceC741680SwN;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.tools.infini.aienhance.view.SwipeAnimationImageView;
import com.ss.android.ugc.aweme.tools.infini.sticker.runtime.InfoStickerTouchLayer;
import com.ss.android.ugc.aweme.tools.infini.sticker.utils.StickerDragPerfHelper;
import com.ss.android.ugc.aweme.tools.infini.sticker.utils.StickerDragPerfSetting;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import defpackage.v2;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.ReplaySubject;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS68S0201000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniSurfaceCompanionView extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public List<? extends InterfaceC741680SwN> a;
    public InfoStickerTouchLayer b;
    public StickerContainer c;
    public SwipeAnimationImageView d;
    public final Lazy e;
    public final Lazy f;
    public ViewGroup g;

    public final SwipeAnimationImageView getAiEnhanceAnimView() {
        return this.d;
    }

    @Override // android.view.View
    public final ViewGroup getRootView() {
        return this.g;
    }

    public final StickerContainer getStickerContainer() {
        return this.c;
    }

    public final InfoStickerTouchLayer getStickerTouchLayer() {
        return this.b;
    }

    private final PublishSubject<Function1<InterfaceC741090SvQ, Unit>> getWindowLifeCycleSubject() {
        return (PublishSubject) this.e.getValue();
    }

    public final void LIZIZ() {
        getWindowLifeCycleSubject().onNext(AFLambdaS373S0000000_17.get$arr$(159));
    }

    public final void LJ() {
        getWindowLifeCycleSubject().onNext(AFLambdaS373S0000000_17.get$arr$(BalanceExecutionNormalLow.ID));
    }

    public final void LJFF() {
        getWindowLifeCycleSubject().onNext(AFLambdaS373S0000000_17.get$arr$(161));
    }

    public final void LJI() {
        getWindowLifeCycleSubject().onNext(AFLambdaS373S0000000_17.get$arr$(162));
    }

    public final List<InterfaceC741680SwN> getPacks() {
        List list = this.a;
        if (list != null) {
            return list;
        }
        Intrinsics.throwUninitializedPropertyAccessException("packs");
        return null;
    }

    public final ReplaySubject<Function1<InterfaceC741090SvQ, Unit>> getReplySubject() {
        return (ReplaySubject) this.f.getValue();
    }

    public final void LIZLLL() {
        StickerDragPerfHelper stickerDragPerfHelper;
        getWindowLifeCycleSubject().onComplete();
        getReplySubject().onComplete();
        getReplySubject().a.trimHead();
        InfoStickerTouchLayer infoStickerTouchLayer = this.b;
        if (infoStickerTouchLayer != null && (stickerDragPerfHelper = infoStickerTouchLayer.w) != null && StickerDragPerfSetting.LIZ()) {
            QmiHandler.removeCallbacks2(stickerDragPerfHelper.LIZLLL, stickerDragPerfHelper.LJ);
            stickerDragPerfHelper.LJFF = null;
        }
    }

    public final void setAiEnhanceAnimView(SwipeAnimationImageView swipeAnimationImageView) {
        this.d = swipeAnimationImageView;
    }

    public final void setRootView(ViewGroup viewGroup) {
        this.g = viewGroup;
    }

    public final void setStickerContainer(StickerContainer stickerContainer) {
        this.c = stickerContainer;
    }

    public final void setStickerTouchLayer(InfoStickerTouchLayer infoStickerTouchLayer) {
        this.b = infoStickerTouchLayer;
    }

    public final void setPacks(List<? extends InterfaceC741680SwN> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.a = list;
    }

    public static View LIZ(InfiniSurfaceCompanionView infiniSurfaceCompanionView) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(infiniSurfaceCompanionView, infiniSurfaceCompanionView.getChildCount() - 1);
    }

    public final void LIZJ(int i) {
        if (i >= 0 && i < getPacks().size()) {
            InterfaceC741680SwN interfaceC741680SwN = getPacks().get(i);
            InfoStickerTouchLayer infoStickerTouchLayer = this.b;
            if (infoStickerTouchLayer != null) {
                infoStickerTouchLayer.setPack(interfaceC741680SwN);
            }
            StickerContainer stickerContainer = this.c;
            if (stickerContainer != null) {
                getWindowLifeCycleSubject().onNext(new ALambdaS68S0201000_17(interfaceC741680SwN, i, stickerContainer, 8));
            }
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.co.wi.InfiniSurfaceCompanionView", "com_ss_android_ugc_aweme_tools_infini_core_window_InfiniSurfaceCompanionView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniSurfaceCompanionView(Context context, AttributeSet attributeSet) throws Throwable {
        int i;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 525));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 524));
        if (C0S4R.LIZ()) {
            i = R.layout.__res_0x7f0d1fc8;
        } else {
            i = R.layout.__res_0x7f0d1fc7;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), i, this, true);
        this.b = (InfoStickerTouchLayer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lva);
        this.c = (StickerContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y2__res_0x7f0aa367);
        this.d = (SwipeAnimationImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mjs);
        this.g = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lsn);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }
}
