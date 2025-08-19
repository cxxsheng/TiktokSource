package com.ss.android.ugc.aweme.feed.mensa.core;

import X.C1025120cfr;
import X.C10G3;
import X.C1241470iIo;
import X.C1279070jHS;
import X.C1318760kJT;
import X.C14BS;
import X.C1670170tSG;
import X.C1690660tzJ;
import X.C1748690vUu;
import X.C19452010wl;
import X.C19RT;
import X.C19S5;
import X.C19SJ;
import X.C19SL;
import X.C19SM;
import X.C19TB;
import X.C19TY;
import X.C21583819Sf;
import X.C21585919Ta;
import X.C2266808nf;
import X.C514050Jz6;
import X.C817380VvB;
import X.C818070VwI;
import X.C819030Vxq;
import X.InterfaceC1030850cp6;
import X.InterfaceC1659530tB6;
import X.InterfaceC21581719Rk;
import X.InterfaceC21587519Tq;
import X.InterfaceC819010Vxo;
import X.InterfaceC861103Hy;
import Y.AComparatorS94S0000000_44;
import Y.AObjectS181S0100000_44;
import Y.AObserverS249S0100000_19;
import Y.AObserverS272S0100000_44;
import Y.AObserverS389S0200000_19;
import android.content.res.Configuration;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.OptimizeCaptionMargin;
import com.ss.android.ugc.aweme.experiment.PrivacyFeedDescFlashOpt;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.desc.ui.FeedDescFrameLayout;
import com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.mensa.behavior.event.MensaEventFactory;
import com.ss.android.ugc.aweme.feed.mensa.config.FeedDescTouchEventOpt;
import com.ss.android.ugc.aweme.feed.mensa.config.MensaDefaultLinesOpt;
import com.ss.android.ugc.aweme.feed.mensa.config.MensaMultiTaskOpt;
import com.ss.android.ugc.aweme.feed.mensa.config.MensaPreloadLogicOpt;
import com.ss.android.ugc.aweme.feed.mensa.core.MensaAsyncPresenter;
import com.ss.android.ugc.aweme.feed.mensa.core.MensaTransformEngine;
import com.ss.android.ugc.aweme.feed.mensa.external.MensaCommonHelper;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaParams;
import com.ss.android.ugc.aweme.feed.mensa.utils.FeedDescLayoutEventListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.experiment.FeedLeftBottomViewStyleExp;
import com.ss.android.ugc.aweme.feed.quick.helper.DescCommonHelper;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.pad_api.business.homepage.grid.PadHomepageGridStyle;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.CommonCommentStruct;
import com.ss.ugc.aweme.FriendInteractionInfoStruct;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS131S0201000_44;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.ALambdaS620S0200000_44;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class MensaAsyncPresenter extends IExtendBusinessFeedKtAsyncPresenter<InterfaceC1030850cp6, InterfaceC21581719Rk> {
    public boolean B;
    public boolean C;
    public long D;
    public Boolean E;
    public Observer<BreakPointUpdate> F;

    /* renamed from: t, reason: collision with root package name */
    public volatile boolean f9915t;
    public MensaParams u;
    public MensaContext v;
    public final List<Runnable> w = new ArrayList();
    public final Lazy x = FeedDescExternalKt.LIZLLL(AFLambdaS342S0000000_44.get$arr$(528));
    public final Lazy y = FeedDescExternalKt.LIZLLL(AFLambdaS342S0000000_44.get$arr$(527));
    public final Lazy z = FeedDescExternalKt.LIZLLL(new ALambdaS875S0100000_44(this, 321));
    public int A = -1;

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedKtAsyncPresenter
    public final Class<InterfaceC1030850cp6> LJJJJLL() {
        return InterfaceC1030850cp6.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedKtAsyncPresenter
    public final Class<InterfaceC21581719Rk> LJJJJZ() {
        return InterfaceC21581719Rk.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedKtAsyncPresenter
    public final InterfaceC861103Hy LJJJJLI() {
        return new InterfaceC1030850cp6() { // from class: X.19TN
            @Override // X.InterfaceC1030850cp6
            public final MensaContext LLLLIILL() {
                MensaContext mensaContext = this.a.v;
                if (mensaContext == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
                    return null;
                }
                return mensaContext;
            }
        };
    }

    public final MensaObserverForwarder LJJJZ() {
        return (MensaObserverForwarder) this.z.getValue();
    }

    public final MensaTransformEngine LJJL() {
        return (MensaTransformEngine) this.x.getValue();
    }

    public final void LJJLIIIJILLIZJL() {
        MensaParams mensaParams;
        if (this.B && this.C && (mensaParams = this.u) != null) {
            this.C = false;
            ScrollMentionTextView scrollMentionTextView = mensaParams.LIZIZ.LIZ;
            if (scrollMentionTextView != null) {
                TimonTransmit.android_view_View_post(scrollMentionTextView, new Runnable() { // from class: X.19TS
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJJLI("configuration_changed");
                    }
                });
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        this.B = true;
        final MensaAsyncPresenter$asyncPageSelected$1 mensaAsyncPresenter$asyncPageSelected$1 = new MensaAsyncPresenter$asyncPageSelected$1(LJJJZ());
        MensaContext mensaContext = this.v;
        if (mensaContext == null) {
            ((ArrayList) this.w).add(new Runnable() { // from class: X.19TE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Function1 function1 = (Function1) mensaAsyncPresenter$asyncPageSelected$1;
                    MensaContext mensaContext2 = this.v;
                    if (mensaContext2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
                        mensaContext2 = null;
                    }
                    function1.invoke(mensaContext2);
                }
            });
        } else {
            mensaAsyncPresenter$asyncPageSelected$1.invoke(mensaContext);
        }
        LJJLIIIJILLIZJL();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        this.B = false;
        if (this.v == null) {
            return;
        }
        MensaObserverForwarder mensaObserverForwarderLJJJZ = LJJJZ();
        MensaContext mContext = this.v;
        if (mContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
            mContext = null;
        }
        mensaObserverForwarderLJJJZ.getClass();
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Iterator<C19TB> it = mensaObserverForwarderLJJJZ.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL(mContext);
        }
    }

    public final void LJJLIIIIJ() {
        MensaParams mensaParams;
        if (!FeedLargeScreenAdaption.LIZIZ() && (mensaParams = this.u) != null && this.v != null) {
            this.u = mensaParams.LIZ(LJJIJLIJ(), LJJIZ(), LJJJLIIL());
            MensaContext mensaContext = this.v;
            MensaContext mensaContext2 = null;
            if (mensaContext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
                mensaContext = null;
            }
            MensaParams mensaParams2 = this.u;
            if (mensaParams2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mensaParams");
                mensaParams2 = null;
            }
            mensaContext.setMParams(mensaParams2);
            mensaContext.setQuery(getQuery());
            mensaContext.setDataCenter(LJJIZ().mDataCenter);
            C10G3 c10g3 = C10G3.LIZIZ;
            PadHomepageGridStyle padHomepageGridStyle = PadHomepageGridStyle.MESSAGE_TITLE;
            MensaContext mensaContext3 = this.v;
            if (mensaContext3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
            } else {
                mensaContext2 = mensaContext3;
            }
            final C817380VvB c817380VvBLIZIZ = c10g3.LIZIZ(padHomepageGridStyle, 1, false, mensaContext2.getQContext().context(), null);
            FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.19T5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup.LayoutParams layoutParams;
                    MensaParams mensaParams3 = this.a.u;
                    if (mensaParams3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mensaParams");
                        mensaParams3 = null;
                    }
                    FeedDescFrameLayout feedDescFrameLayout = mensaParams3.LIZIZ.LJFF;
                    MensaParams mensaParams4 = this.a.u;
                    if (mensaParams4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mensaParams");
                        mensaParams4 = null;
                    }
                    ViewGroup viewGroup = mensaParams4.LIZIZ.LIZIZ;
                    if (feedDescFrameLayout != null) {
                        layoutParams = feedDescFrameLayout.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    if (layoutParams != null) {
                        if (layoutParams.width == c817380VvBLIZIZ.LIZIZ) {
                            return;
                        }
                        layoutParams.width = c817380VvBLIZIZ.LIZIZ + C1214150hak.LIZIZ(viewGroup) + C1214150hak.LIZJ(viewGroup);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(feedDescFrameLayout, layoutParams);
                    }
                    MensaAsyncPresenter mensaAsyncPresenter = this.a;
                    int i = mensaAsyncPresenter.A;
                    if (i != -1 && c817380VvBLIZIZ.LIZ > i) {
                        MensaParams mensaParams5 = mensaAsyncPresenter.u;
                        if (mensaParams5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mensaParams");
                            mensaParams5 = null;
                        }
                        mensaParams5.LJJL = true;
                    }
                    MensaAsyncPresenter mensaAsyncPresenter2 = this.a;
                    mensaAsyncPresenter2.A = c817380VvBLIZIZ.LIZ;
                    MensaTransformEngine mensaTransformEngineLJJL = mensaAsyncPresenter2.LJJL();
                    MensaContext mensaContext4 = this.a.v;
                    if (mensaContext4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
                        mensaContext4 = null;
                    }
                    mensaTransformEngineLJJL.LIZJ("refresh_width", mensaContext4, null);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v29, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        this.E = Boolean.FALSE;
        MensaTransformEngine mensaTransformEngineLJJL = LJJL();
        MensaContext context = this.v;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
            context = null;
        }
        mensaTransformEngineLJJL.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        if (((Boolean) MensaMultiTaskOpt.LIZ.getValue()).booleanValue()) {
            if (context.isRendering()) {
                context.pushInterceptTask(new Runnable() { // from class: X.19TX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                    }
                });
            }
            context.onRenderFinish();
        }
        MensaObserverForwarder mensaObserverForwarderLJJJZ = LJJJZ();
        MensaContext mContext = this.v;
        if (mContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
            mContext = null;
        }
        mensaObserverForwarderLJJJZ.getClass();
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Iterator<C19TB> it = mensaObserverForwarderLJJJZ.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJFF(mContext);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAsyncUnbind, ");
        sb.append(mContext.logExtraInfo());
        boolean z = false;
        C1241470iIo.LIZIZ(mContext, StringBuilderCache.release(sb), false);
        C19SJ c19sj = (C19SJ) this.y.getValue();
        MensaContext mContext2 = this.v;
        if (mContext2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
            mContext2 = null;
        }
        MensaParams mParams = this.u;
        if (mParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mensaParams");
            mParams = null;
        }
        c19sj.getClass();
        Intrinsics.checkNotNullParameter(mContext2, "mContext");
        Intrinsics.checkNotNullParameter(mParams, "mParams");
        SparseArray<List<C19S5>> sparseArray = c19sj.LIZIZ;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            sparseArray.keyAt(i);
            Iterator<T> it2 = sparseArray.valueAt(i).iterator();
            while (it2.hasNext()) {
                it2.next().getClass();
            }
        }
        boolean z2 = PrivacyFeedDescFlashOpt.LIZ;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        if (((Number) PrivacyFeedDescFlashOpt.LIZJ.getValue()).intValue() > 1) {
            z = true;
        }
        callResult.value = Boolean.valueOf(z);
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (!((Boolean) callScope.getCallResult().value).booleanValue()) {
            MensaContext mensaContext = this.v;
            if (mensaContext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
                mensaContext = null;
            }
            mensaContext.setDescSafely("reset", "", true);
        }
        LJJIZ().LLF(null);
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<BreakPointUpdate> observer = this.F;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJ(observer);
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJIZL(int i) {
        final MensaAsyncPresenter$onResume$1 mensaAsyncPresenter$onResume$1 = new MensaAsyncPresenter$onResume$1(LJJJZ());
        MensaContext mensaContext = this.v;
        if (mensaContext == null) {
            ((ArrayList) this.w).add(new Runnable() { // from class: X.19TF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Function1 function1 = (Function1) mensaAsyncPresenter$onResume$1;
                    MensaContext mensaContext2 = this.v;
                    if (mensaContext2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
                        mensaContext2 = null;
                    }
                    function1.invoke(mensaContext2);
                }
            });
            return;
        }
        mensaAsyncPresenter$onResume$1.invoke(mensaContext);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCommentEvent(C2266808nf event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            getQuery().LJJIJLIJ(0);
        } else {
            getQuery().LJIIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJI(int i) {
        if (this.v == null) {
            return;
        }
        MensaObserverForwarder mensaObserverForwarderLJJJZ = LJJJZ();
        MensaContext mContext = this.v;
        if (mContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
            mContext = null;
        }
        mensaObserverForwarderLJJJZ.getClass();
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Iterator<C19TB> it = mensaObserverForwarderLJJJZ.LIZ.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void onHolderPauseP(C1690660tzJ data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.onHolderPauseP(data);
        if (this.v == null) {
            return;
        }
        MensaObserverForwarder mensaObserverForwarderLJJJZ = LJJJZ();
        MensaContext mContext = this.v;
        if (mContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
            mContext = null;
        }
        mensaObserverForwarderLJJJZ.getClass();
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Iterator<C19TB> it = mensaObserverForwarderLJJJZ.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIIIIZZ(mContext);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void onHolderResumeP(C1690660tzJ data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.onHolderResumeP(data);
        if (this.v == null) {
            return;
        }
        MensaObserverForwarder mensaObserverForwarderLJJJZ = LJJJZ();
        MensaContext mContext = this.v;
        if (mContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
            mContext = null;
        }
        mensaObserverForwarderLJJJZ.getClass();
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Iterator<C19TB> it = mensaObserverForwarderLJJJZ.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIIIZ(mContext);
        }
    }

    public final void LJJLI(String str) {
        Object objCreateFailure;
        MensaContext mensaContext = null;
        try {
            InterfaceC1659530tB6 interfaceC1659530tB6 = LJJIZ().mFeedContext;
            if (interfaceC1659530tB6 != null) {
                objCreateFailure = interfaceC1659530tB6.getCurrentViewHolderP();
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.men1.co.men3", "rerenlay", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        IFeedViewHolder iFeedViewHolder = (IFeedViewHolder) objCreateFailure;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ == null) {
            return;
        }
        MensaCommonHelper mensaCommonHelper = MensaCommonHelper.LIZ;
        String str2 = this.h;
        mensaCommonHelper.getClass();
        if (!MensaCommonHelper.LJIIL(iFeedViewHolder, awemeLJJIJLIJ, str2)) {
            return;
        }
        C19SM c19sm = new C19SM(this, awemeLJJIJLIJ, str);
        MensaTransformEngine mensaTransformEngineLJJL = LJJL();
        MensaContext mensaContext2 = this.v;
        if (mensaContext2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
        } else {
            mensaContext = mensaContext2;
        }
        mensaTransformEngineLJJL.LIZJ(str, mensaContext, c19sm);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C10G3 c10g3 = C10G3.LIZIZ;
        QContext qContext = getQContext();
        String eventType = LJJIZ().getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        c10g3.LIZLLL(qContext, fragment, eventType, false, new ALambdaS928S0100000_44(this, 120));
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        QLiveData<Pair<Boolean, Integer>> qLiveData = feedItemFragmentVM.x6;
        C1025120cfr feedItemFragment = LJJIZ().feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
        qLiveData.observe(feedItemFragment, new AObserverS389S0200000_19(this, feedItemFragmentVM, 0));
        ILongVideoPlusService.LIZ.getClass();
        ILongVideoPlusService.Companion.LIZ().LJJI(LJJIZ().feedItemFragment, new AObjectS181S0100000_44(this, 189));
        QLiveData<C1690660tzJ> qLiveData2 = feedItemFragmentVM.K4;
        C1025120cfr feedItemFragment2 = LJJIZ().feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
        qLiveData2.observe(feedItemFragment2, new AObserverS272S0100000_44(this, 15));
        QLiveData<C1690660tzJ> qLiveData3 = feedItemFragmentVM.L4;
        C1025120cfr feedItemFragment3 = LJJIZ().feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment3, "feedItemFragment");
        qLiveData3.observe(feedItemFragment3, new AObserverS272S0100000_44(this, 16));
        QLiveData<Configuration> qLiveData4 = feedItemFragmentVM.S4;
        C1025120cfr feedItemFragment4 = LJJIZ().feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment4, "feedItemFragment");
        qLiveData4.observe(feedItemFragment4, new AObserverS272S0100000_44(this, 17));
        QLiveData<Boolean> qLiveData5 = feedItemFragmentVM.b7;
        C1025120cfr feedItemFragment5 = LJJIZ().feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment5, "feedItemFragment");
        qLiveData5.observe(feedItemFragment5, new AObserverS249S0100000_19(this, 18));
        feedItemFragmentVM.Yk1().observe(LJJIZ().feedItemFragment, new C514050Jz6(new ALambdaS928S0100000_44(this, BuildConfig.VERSION_CODE)));
    }

    public final void LJJJLL(int i) {
        Object objCreateFailure;
        ViewParent parent;
        ViewParent parent2;
        if (i == 0 && LJJIZ().LJJJJIZL()) {
            i = 8;
        }
        MensaParams mensaParams = this.u;
        MensaContext mensaContext = null;
        if (mensaParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mensaParams");
            mensaParams = null;
        }
        ViewGroup viewGroup = mensaParams.LIZIZ.LJI;
        if (viewGroup == null) {
            try {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), R.id._4lb_res_0x7f0ac672);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup) {
                    objCreateFailure = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.men1.co.men3", "ascharoovvis1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            viewGroup = (ViewGroup) objCreateFailure;
            MensaParams mensaParams2 = this.u;
            if (mensaParams2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mensaParams");
                mensaParams2 = null;
            }
            mensaParams2.LIZIZ.LJI = viewGroup;
            if (viewGroup == null) {
                View viewLJJIJL = getQuery().LJJIJL();
                if (viewLJJIJL != null && (parent2 = viewLJJIJL.getParent()) != null) {
                    parent = parent2.getParent();
                } else {
                    parent = null;
                }
                if (!(parent instanceof ViewGroup) || (viewGroup = (ViewGroup) parent) == null) {
                    viewGroup = (ViewGroup) getQuery().LJJIJL();
                }
            }
        }
        if (i == 0) {
            ThreadUtilsKt.runOnMainThread(new ALambdaS875S0100000_44(this, 323));
        }
        MensaContext mensaContext2 = this.v;
        if (mensaContext2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
        } else {
            mensaContext = mensaContext2;
        }
        mensaContext.runOnUi(new ALambdaS131S0201000_44(viewGroup, i, this, 5));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJ(View view, QModel qModel) {
        Object objCreateFailure;
        ScrollMentionTextView scrollMentionTextView;
        boolean z;
        ViewGroup viewGroup;
        List<C19S5> list;
        Intrinsics.checkNotNullParameter(view, "view");
        ScrollMentionTextView scrollMentionTextView2 = (ScrollMentionTextView) getQuery().LJIIJ(R.id.desc).LJJIJL();
        ViewGroup viewGroup2 = (ViewGroup) getQuery().LJIIJ(R.id.fxh).LJJIJL();
        TextView textView = (TextView) getQuery().LJIIJ(R.id._3gd_res_0x7f0abf59).LJJIJL();
        ViewGroup viewGroup3 = (ViewGroup) getQuery().LJIIJ(R.id.e2k).LJJIJL();
        ViewGroup viewGroup4 = (ViewGroup) getQuery().LJIIJ(R.id.fw1).LJJIJL();
        FeedDescFrameLayout feedDescFrameLayout = (FeedDescFrameLayout) getQuery().LJIIJ(R.id.fv__res_0x7f0a2a33).LJJIJL();
        ViewGroup viewGroup5 = (ViewGroup) getQuery().LJIIJ(R.id.e2f).LJJIJL();
        ViewGroup viewGroup6 = (ViewGroup) getQuery().LJIIJ(R.id.ezq).LJJIJL();
        ImageView imageView = (ImageView) getQuery().LJIIJ(R.id.kz4).LJJIJL();
        TextView textView2 = (TextView) getQuery().LJIIJ(R.id.yxz).LJJIJL();
        ViewGroup viewGroup7 = (ViewGroup) getQuery().LJIIJ(R.id.nv__res_0x7f0a5cf9).LJJIJL();
        TextView textView3 = (TextView) getQuery().LJIIJ(R.id._2i6_res_0x7f0ab97a).LJJIJL();
        try {
            objCreateFailure = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), R.id._4lb_res_0x7f0ac672);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.men1.co.men3", "asinvp", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        List<InterfaceC21581719Rk> extendEvents = LJJJLIIL();
        this.u = new MensaParams(LJJIZ().getAweme(), new C19SL(scrollMentionTextView2, viewGroup2, textView, viewGroup3, viewGroup4, feedDescFrameLayout, (ViewGroup) objCreateFailure, viewGroup6, imageView, textView2, viewGroup5, viewGroup7, textView3), LJJIZ(), extendEvents);
        C19TY c19ty = MensaContext.Companion;
        QContext qContext = getQContext();
        MensaParams mParams = this.u;
        if (mParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mensaParams");
            mParams = null;
        }
        MensaTransformEngine transformEngine = LJJL();
        c19ty.getClass();
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(mParams, "mParams");
        Intrinsics.checkNotNullParameter(extendEvents, "extendEvents");
        Intrinsics.checkNotNullParameter(transformEngine, "transformEngine");
        MensaContext mensaContext = new MensaContext(qContext, mParams, extendEvents, transformEngine);
        mensaContext.setEventDispatcher((C19SJ) this.y.getValue());
        mensaContext.setObserverForwarder(LJJJZ());
        this.v = mensaContext;
        Iterator it = ((ArrayList) this.w).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        ((ArrayList) this.w).clear();
        final C19SJ c19sj = (C19SJ) this.y.getValue();
        final MensaContext mContext = this.v;
        if (mContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
            mContext = null;
        }
        c19sj.getClass();
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        List<C19S5> listSynchronizedList = Collections.synchronizedList(MensaEventFactory.LIZ(mContext));
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
        for (C19S5 c19s5 : listSynchronizedList) {
            final SparseArray<List<C19S5>> sparseArray = c19sj.LIZIZ;
            IntIterator intIterator = new IntIterator() { // from class: X.19TI
                public int a;

                @Override // java.util.Iterator
                public final boolean hasNext() {
                    if (this.a < sparseArray.size()) {
                        return true;
                    }
                    return false;
                }

                @Override // kotlin.collections.IntIterator
                public final int nextInt() {
                    SparseArray<Object> sparseArray2 = sparseArray;
                    int i = this.a;
                    this.a = i + 1;
                    return sparseArray2.keyAt(i);
                }
            };
            while (intIterator.hasNext()) {
                int iIntValue = ((Number) intIterator.next()).intValue();
                if ((c19s5.LIZIZ().LIZ & iIntValue) == iIntValue && (list = c19sj.LIZIZ.get(iIntValue)) != null) {
                    Intrinsics.checkNotNull(c19s5);
                    list.add(c19s5);
                }
            }
        }
        C1279070jHS c1279070jHS = new C1279070jHS(c19sj.LIZIZ);
        while (c1279070jHS.hasNext()) {
            List list2 = (List) c1279070jHS.next();
            if (list2.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(list2, new AComparatorS94S0000000_44(1));
            }
        }
        ScrollMentionTextView scrollMentionTextView3 = C19RT.LJFF(mContext).LIZ;
        if ((scrollMentionTextView3 == null || scrollMentionTextView3.getOnSpanClickListener() == null) && (scrollMentionTextView = C19RT.LJFF(mContext).LIZ) != null) {
            C21583819Sf c21583819Sf = c19sj.LIZ;
            if (c21583819Sf == null) {
                c21583819Sf = new C21583819Sf(mContext, c19sj);
                c19sj.LIZ = c21583819Sf;
            }
            scrollMentionTextView.setOnSpanClickListener(c21583819Sf);
        }
        ScrollMentionTextView scrollMentionTextView4 = C19RT.LJFF(mContext).LIZ;
        if (scrollMentionTextView4 != null) {
            scrollMentionTextView4.setOnSpanTouchListener(new InterfaceC819010Vxo() { // from class: X.0dyw
                @Override // X.InterfaceC819010Vxo
                public final void onTouchEvent(View widget, MotionEvent event, TextExtraStruct textExtraStruct) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    Intrinsics.checkNotNullParameter(event, "event");
                    Aweme aweme = mContext.getMParams().LIZ;
                    if ((aweme == null || !aweme.isDelete()) && event.getAction() == 0) {
                        C21593119Vu.LIZJ(textExtraStruct);
                    }
                }
            });
        }
        FeedDescFrameLayout feedDescFrameLayout2 = C19RT.LJFF(mContext).LJFF;
        if (feedDescFrameLayout2 != null) {
            feedDescFrameLayout2.setLongPressListener(new InterfaceC21587519Tq() { // from class: X.19T3
                @Override // X.InterfaceC21587519Tq
                public final boolean onLongPress(float f, float f2) {
                    Aweme aweme;
                    FragmentActivity activity;
                    C19SJ c19sj2 = c19sj;
                    MensaContext mensaContext2 = mContext;
                    c19sj2.getClass();
                    DescCommonHelper descCommonHelper = DescCommonHelper.LIZ;
                    VideoItemParams videoItemParams = mensaContext2.getMParams().LIZJ;
                    descCommonHelper.getClass();
                    if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && !MusicCardExtKt.LIZIZ(aweme) && !FeedPinchService.INSTANCE.getSpeedService().LIZ()) {
                        Fragment fragment = videoItemParams.fragment;
                        if (fragment != null) {
                            activity = fragment.getActivity();
                        } else {
                            activity = null;
                        }
                        if (!C1679760thj.LIZ(activity, (int) f, (int) f2)) {
                            C19S3 c19s3 = C19S3.LIZIZ;
                            String string = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            List<C19S5> list3 = c19sj2.LIZIZ.get(8);
                            if (list3 != null) {
                                Iterator<T> it2 = list3.iterator();
                                while (it2.hasNext()) {
                                    if (((C19S5) it2.next()).LIZLLL(c19s3, mensaContext2, string) != null) {
                                        return true;
                                    }
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
            });
            if (!FeedDescTouchEventOpt.LIZ()) {
                feedDescFrameLayout2.setDispatchTouchEventListener(new FeedDescLayoutEventListener(mContext));
            }
        }
        if (FeedDescTouchEventOpt.LIZ() && (viewGroup = C19RT.LJFF(mContext).LIZIZ) != null) {
            final ALambdaS620S0200000_44 aLambdaS620S0200000_44 = new ALambdaS620S0200000_44(mContext, c19sj, 8);
            final ALambdaS569S0200000_44 aLambdaS569S0200000_44 = new ALambdaS569S0200000_44(mContext, c19sj, 40);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup, new View.OnTouchListener(mContext, aLambdaS620S0200000_44, aLambdaS569S0200000_44) { // from class: X.19PZ
                public final Function2<Float, Float, Unit> a;
                public final Function0<Unit> b;
                public final int c;
                public float d;
                public float e;
                public boolean f;

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    Integer numValueOf;
                    if (motionEvent != null) {
                        numValueOf = Integer.valueOf(motionEvent.getAction());
                    } else {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        if (numValueOf.intValue() == 0) {
                            this.d = motionEvent.getX();
                            this.e = motionEvent.getY();
                            this.a.invoke(Float.valueOf(motionEvent.getRawX()), Float.valueOf(motionEvent.getRawY()));
                            this.f = false;
                        } else if (numValueOf != null) {
                            if (numValueOf.intValue() == 2) {
                                if (!this.f && (Math.abs(motionEvent.getX() - this.d) > this.c || Math.abs(motionEvent.getY() - this.e) > this.c)) {
                                    this.b.invoke();
                                    this.f = true;
                                    return false;
                                }
                            } else if (numValueOf.intValue() == 3) {
                                if (!this.f) {
                                    this.b.invoke();
                                }
                                this.f = true;
                                return false;
                            }
                        }
                    }
                    return false;
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(mContext, "mensaContext");
                    Intrinsics.checkNotNullParameter(aLambdaS620S0200000_44, "onDown");
                    Intrinsics.checkNotNullParameter(aLambdaS569S0200000_44, "onCancel");
                    this.a = aLambdaS620S0200000_44;
                    this.b = aLambdaS569S0200000_44;
                    this.c = ViewConfiguration.get(C19RT.LIZJ(mContext)).getScaledTouchSlop();
                    this.d = -1.0f;
                    this.e = -1.0f;
                }
            });
        }
        ViewGroup viewGroup8 = C19RT.LJFF(mContext).LIZLLL;
        if (viewGroup8 != null) {
            final ALambdaS620S0200000_44 aLambdaS620S0200000_442 = new ALambdaS620S0200000_44(mContext, c19sj, 9);
            final ALambdaS569S0200000_44 aLambdaS569S0200000_442 = new ALambdaS569S0200000_44(mContext, c19sj, 41);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup8, new View.OnTouchListener(mContext, aLambdaS620S0200000_442, aLambdaS569S0200000_442) { // from class: X.19PZ
                public final Function2<Float, Float, Unit> a;
                public final Function0<Unit> b;
                public final int c;
                public float d;
                public float e;
                public boolean f;

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    Integer numValueOf;
                    if (motionEvent != null) {
                        numValueOf = Integer.valueOf(motionEvent.getAction());
                    } else {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        if (numValueOf.intValue() == 0) {
                            this.d = motionEvent.getX();
                            this.e = motionEvent.getY();
                            this.a.invoke(Float.valueOf(motionEvent.getRawX()), Float.valueOf(motionEvent.getRawY()));
                            this.f = false;
                        } else if (numValueOf != null) {
                            if (numValueOf.intValue() == 2) {
                                if (!this.f && (Math.abs(motionEvent.getX() - this.d) > this.c || Math.abs(motionEvent.getY() - this.e) > this.c)) {
                                    this.b.invoke();
                                    this.f = true;
                                    return false;
                                }
                            } else if (numValueOf.intValue() == 3) {
                                if (!this.f) {
                                    this.b.invoke();
                                }
                                this.f = true;
                                return false;
                            }
                        }
                    }
                    return false;
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(mContext, "mensaContext");
                    Intrinsics.checkNotNullParameter(aLambdaS620S0200000_442, "onDown");
                    Intrinsics.checkNotNullParameter(aLambdaS569S0200000_442, "onCancel");
                    this.a = aLambdaS620S0200000_442;
                    this.b = aLambdaS569S0200000_442;
                    this.c = ViewConfiguration.get(C19RT.LIZJ(mContext)).getScaledTouchSlop();
                    this.d = -1.0f;
                    this.e = -1.0f;
                }
            });
        }
        mContext.runOnUi(new ALambdaS545S0200000_20(mContext, c19sj, 59));
        MensaContext mensaContext2 = this.v;
        if (mensaContext2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
            mensaContext2 = null;
        }
        mensaContext2.runOnUi(new ALambdaS875S0100000_44(this, 318));
        C21585919Ta.LIZ.getClass();
        if (((Boolean) MensaPreloadLogicOpt.LIZ.getValue()).booleanValue()) {
            ((Boolean) MensaDefaultLinesOpt.LIZ.getValue()).booleanValue();
        }
        MensaObserverForwarder mensaObserverForwarderLJJJZ = LJJJZ();
        MensaContext mContext2 = this.v;
        if (mContext2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
            mContext2 = null;
        }
        mensaObserverForwarderLJJJZ.getClass();
        Intrinsics.checkNotNullParameter(mContext2, "mContext");
        Iterator<C19TB> it2 = mensaObserverForwarderLJJJZ.LIZ.iterator();
        while (it2.hasNext()) {
            it2.next().getClass();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAsyncInit, ");
        sb.append(mContext2.logExtraInfo());
        C1241470iIo.LIZIZ(mContext2, StringBuilderCache.release(sb), false);
        MensaContext mensaContext3 = this.v;
        if (mensaContext3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
            mensaContext3 = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("descView: ");
        if (scrollMentionTextView2 != null) {
            z = true;
        } else {
            z = false;
        }
        sb2.append(z);
        C1241470iIo.LIZ(mensaContext3, 4, "initMensaParams", StringBuilderCache.release(sb2), true);
        if (this.f9915t) {
            this.f9915t = false;
            LJJJIL(view, qModel);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        Object objCreateFailure;
        FriendInteractionInfoStruct friendInteractionInfoStruct;
        FeedDescFrameLayout feedDescFrameLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.v != null && this.u != null) {
            Aweme awemeLJJIJLIJ = LJJIJLIJ();
            MensaParams mensaParams = this.u;
            MensaContext mensaContext = null;
            list = null;
            List<CommonCommentStruct> list = null;
            if (mensaParams == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mensaParams");
                mensaParams = null;
            }
            this.u = mensaParams.LIZ(awemeLJJIJLIJ, LJJIZ(), LJJJLIIL());
            MensaContext mensaContext2 = this.v;
            if (mensaContext2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
                mensaContext2 = null;
            }
            MensaParams mensaParams2 = this.u;
            if (mensaParams2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mensaParams");
                mensaParams2 = null;
            }
            mensaContext2.setMParams(mensaParams2);
            mensaContext2.setQuery(getQuery());
            mensaContext2.setDataCenter(LJJIZ().mDataCenter);
            C21585919Ta c21585919Ta = C21585919Ta.LIZ;
            MensaContext context = this.v;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
                context = null;
            }
            c21585919Ta.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            if (((Boolean) MensaPreloadLogicOpt.LIZ.getValue()).booleanValue()) {
                try {
                    MensaCommonHelper mensaCommonHelper = MensaCommonHelper.LIZ;
                    MensaParams mParams = context.getMParams();
                    mensaCommonHelper.getClass();
                    Result.m1866constructorimpl(Boolean.valueOf(MensaCommonHelper.LIZIZ(mParams)));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.men1.ini.MensaPreloadObjects", "preloadOnBind", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                context.getMParams().LIZJ();
            }
            MensaObserverForwarder mensaObserverForwarderLJJJZ = LJJJZ();
            MensaContext mContext = this.v;
            if (mContext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
                mContext = null;
            }
            mensaObserverForwarderLJJJZ.getClass();
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            Iterator<C19TB> it = mensaObserverForwarderLJJJZ.LIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZ(mContext);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAsyncBind, ");
            sb.append(mContext.logExtraInfo());
            C1241470iIo.LIZIZ(mContext, StringBuilderCache.release(sb), false);
            C19SJ c19sj = (C19SJ) this.y.getValue();
            MensaContext mContext2 = this.v;
            if (mContext2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
                mContext2 = null;
            }
            MensaParams mParams2 = this.u;
            if (mParams2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mensaParams");
                mParams2 = null;
            }
            c19sj.getClass();
            Intrinsics.checkNotNullParameter(mContext2, "mContext");
            Intrinsics.checkNotNullParameter(mParams2, "mParams");
            SparseArray<List<C19S5>> sparseArray = c19sj.LIZIZ;
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                sparseArray.keyAt(i);
                Iterator<T> it2 = sparseArray.valueAt(i).iterator();
                while (it2.hasNext()) {
                    it2.next().getClass();
                }
            }
            try {
                InterfaceC1659530tB6 interfaceC1659530tB6 = LJJIZ().mFeedContext;
                if (interfaceC1659530tB6 != null) {
                    objCreateFailure = interfaceC1659530tB6.getCurrentViewHolderP();
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.men1.co.men3", "oasbi", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            IFeedViewHolder iFeedViewHolder = (IFeedViewHolder) objCreateFailure;
            if (awemeLJJIJLIJ != null) {
                MensaCommonHelper mensaCommonHelper2 = MensaCommonHelper.LIZ;
                String str = this.h;
                mensaCommonHelper2.getClass();
                if (MensaCommonHelper.LJIIL(iFeedViewHolder, awemeLJJIJLIJ, str)) {
                    LJJJLL(0);
                    MensaParams mensaParams3 = this.u;
                    if (mensaParams3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mensaParams");
                        mensaParams3 = null;
                    }
                    C19SL c19sl = mensaParams3.LIZIZ;
                    MensaContext mensaContext3 = this.v;
                    if (mensaContext3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
                        mensaContext3 = null;
                    }
                    C1318760kJT dataCenter = mensaContext3.getDataCenter();
                    if (dataCenter != null) {
                        Boolean bool = Boolean.FALSE;
                        dataCenter.bl1(bool, "ocr_pile_avoid");
                        dataCenter.bl1(0, "ocr_pile_avoid_max_lines");
                        dataCenter.bl1(bool, "is_auto_spread");
                        dataCenter.bl1(null, "is_lvideo_cover_hid");
                    }
                    if (C1670170tSG.LJIIZILJ(LJJIZ().getEventType()) || C14BS.LIZIZ.LJII().LLJLLIL(LJJIZ().LJJIFFI())) {
                        MensaContext mensaContext4 = this.v;
                        if (mensaContext4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
                            mensaContext4 = null;
                        }
                        mensaContext4.runOnUi(new ALambdaS850S0100000_19(this, 430));
                    }
                    if (FeedLeftBottomViewStyleExp.LIZ() && OptimizeCaptionMargin.LIZ()) {
                        if (C818070VwI.LIZ(LJJIZ())) {
                            MensaContext mensaContext5 = this.v;
                            if (mensaContext5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
                                mensaContext5 = null;
                            }
                            mensaContext5.runOnUi(new ALambdaS544S0200000_19(this, c19sl, 55));
                        } else {
                            MensaContext mensaContext6 = this.v;
                            if (mensaContext6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
                                mensaContext6 = null;
                            }
                            mensaContext6.runOnUi(new ALambdaS850S0100000_19(c19sl, 431));
                        }
                    }
                    if (!FeedLargeScreenAdaption.LIZIZ() && (feedDescFrameLayout = c19sl.LJFF) != null) {
                        VideoItemParams videoItemParamsLJJIZ = LJJIZ();
                        MensaContext mensaContext7 = this.v;
                        if (mensaContext7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
                            mensaContext7 = null;
                        }
                        C819030Vxq.LIZ(feedDescFrameLayout, videoItemParamsLJJIZ, mensaContext7, new ALambdaS850S0100000_19(this, 432));
                    }
                    MensaContext mensaContext8 = this.v;
                    if (mensaContext8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
                        mensaContext8 = null;
                    }
                    mensaContext8.runOnUi(new ALambdaS875S0100000_44(c19sl, 319));
                    if (awemeLJJIJLIJ.getAwemeType() == 112) {
                        MensaContext mensaContext9 = this.v;
                        if (mensaContext9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
                            mensaContext9 = null;
                        }
                        mensaContext9.runOnUi(new ALambdaS544S0200000_19(c19sl, this, 56));
                    }
                    ThreadUtilsKt.runOnMainThread(new ALambdaS875S0100000_44(this, 317));
                    MensaContext mensaContext10 = this.v;
                    if (mensaContext10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
                        mensaContext10 = null;
                    }
                    mensaContext10.runOnUi(new ALambdaS569S0200000_44(this, awemeLJJIJLIJ, 39));
                    MensaObserverForwarder mensaObserverForwarderLJJJZ2 = LJJJZ();
                    MensaContext mContext3 = this.v;
                    if (mContext3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
                        mContext3 = null;
                    }
                    mensaObserverForwarderLJJJZ2.getClass();
                    Intrinsics.checkNotNullParameter(mContext3, "mContext");
                    Iterator<C19TB> it3 = mensaObserverForwarderLJJJZ2.LIZ.iterator();
                    while (it3.hasNext()) {
                        it3.next().LIZIZ(mContext3);
                    }
                    MensaContext context2 = this.v;
                    if (context2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
                        context2 = null;
                    }
                    MensaTransformEngine mensaTransformEngineLJJL = LJJL();
                    final ALambdaS875S0100000_44 aLambdaS875S0100000_44 = new ALambdaS875S0100000_44(this, 320);
                    mensaTransformEngineLJJL.getClass();
                    Intrinsics.checkNotNullParameter(context2, "context");
                    final ALambdaS569S0200000_44 aLambdaS569S0200000_44 = new ALambdaS569S0200000_44(mensaTransformEngineLJJL, context2, 44);
                    if (context2.isRendering()) {
                        context2.pushInterceptTask(new Runnable() { // from class: X.0Uc2
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (((Boolean) MensaMultiTaskOpt.LIZ.getValue()).booleanValue()) {
                                    aLambdaS875S0100000_44.invoke().run();
                                }
                                aLambdaS569S0200000_44.invoke();
                            }
                        });
                        C1241470iIo.LIZJ(context2, 6, "start but isRendering so delay it");
                    } else {
                        aLambdaS569S0200000_44.invoke();
                    }
                    Boolean bool2 = this.E;
                    Boolean bool3 = Boolean.TRUE;
                    if (Intrinsics.areEqual(bool2, bool3)) {
                        final MensaContext context3 = this.v;
                        if (context3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
                            context3 = null;
                        }
                        Intrinsics.checkNotNullParameter(context3, "context");
                        LegoExecutor.INSTANCE.workExecutor(false).submit(new Runnable() { // from class: X.19R4
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                String aid;
                                MensaContext mensaContext11 = context3;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("monitorBindLifecycleIssue, id: ");
                                Aweme awemeLIZIZ = C19RT.LIZIZ(context3);
                                if (awemeLIZIZ != null) {
                                    aid = awemeLIZIZ.getAid();
                                } else {
                                    aid = null;
                                }
                                sb2.append(aid);
                                C1241470iIo.LIZIZ(mensaContext11, StringBuilderCache.release(sb2), false);
                                Ensure.ensureNotReachHere(new Throwable(), "MENSA_REPEAT_BIND");
                            }
                        });
                    }
                    this.E = bool3;
                    Aweme aweme = LJJIZ().getAweme();
                    if (aweme != null && (friendInteractionInfoStruct = aweme.interactiveInfo) != null) {
                        list = friendInteractionInfoStruct.commentList;
                    }
                    if (C1748690vUu.LIZIZ(list)) {
                        C19452010wl c19452010wl = C19452010wl.LIZIZ;
                        if (c19452010wl.LJFF().LJ(awemeLJJIJLIJ) && c19452010wl.LJFF().LJIILJJIL()) {
                            getQuery().LJIIL();
                        }
                    }
                    EventBusWrapper.register(this);
                    return;
                }
            }
            MensaContext mensaContext11 = this.v;
            if (mensaContext11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
                mensaContext11 = null;
            }
            mensaContext11.setDescSafely("reset", "", false);
            LJJJLL(8);
            MensaContext mensaContext12 = this.v;
            if (mensaContext12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
            } else {
                mensaContext = mensaContext12;
            }
            mensaContext.runOnUi(new ALambdaS875S0100000_44(this, 322));
            return;
        }
        C1241470iIo.LIZIZ(this, "MensaContext, pending bind", false);
        this.f9915t = true;
    }

    public final void LJJLIIIJ(Aweme aweme, C19SL c19sl, boolean z) {
        ScrollMentionTextView scrollMentionTextView = c19sl.LIZ;
        if (scrollMentionTextView != null) {
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            FeedDescExternalKt.LJI(scrollMentionTextView, R.id.emd, aid);
            MensaParams mensaParams = this.u;
            MensaParams mensaParams2 = null;
            if (mensaParams == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mensaParams");
                mensaParams = null;
            }
            FeedDescExternalKt.LJI(scrollMentionTextView, mensaParams.LJFF(), null);
            ViewGroup viewGroup = c19sl.LIZLLL;
            MensaParams mensaParams3 = this.u;
            if (mensaParams3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mensaParams");
                mensaParams3 = null;
            }
            FeedDescExternalKt.LJI(viewGroup, mensaParams3.LJFF(), null);
            FeedDescFrameLayout feedDescFrameLayout = c19sl.LJFF;
            if (feedDescFrameLayout != null) {
                feedDescFrameLayout.setUniqueIdentifier(aweme.getAid());
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(scrollMentionTextView) != 0) {
                scrollMentionTextView.scrollTo(0, 0);
            }
            if (scrollMentionTextView.getY() != 0.0f) {
                scrollMentionTextView.setY(0.0f);
            }
            scrollMentionTextView.setCanScroll(false);
            if (!z) {
                ViewGroup.LayoutParams layoutParams = scrollMentionTextView.getLayoutParams();
                layoutParams.height = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(scrollMentionTextView, layoutParams);
                scrollMentionTextView.setPadding(c19sl.LIZ.getPaddingLeft(), c19sl.LIZ.getPaddingTop(), c19sl.LIZ.getPaddingRight(), 0);
                if (((Boolean) MensaDefaultLinesOpt.LIZ.getValue()).booleanValue()) {
                    MensaParams mensaParams4 = this.u;
                    if (mensaParams4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mensaParams");
                    } else {
                        mensaParams2 = mensaParams4;
                    }
                    scrollMentionTextView.setMaxLines(mensaParams2.LIZJ());
                }
            }
            ViewGroup viewGroup2 = c19sl.LIZIZ;
            if (viewGroup2 != null) {
                viewGroup2.setPadding(0, 0, 0, 0);
            }
            ViewGroup viewGroup3 = c19sl.LIZLLL;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(8);
            }
            ViewGroup viewGroup4 = c19sl.LJII;
            if (viewGroup4 != null) {
                viewGroup4.setVisibility(8);
            }
            ViewGroup viewGroup5 = c19sl.LJII;
            if (viewGroup5 != null) {
                viewGroup5.setPadding(0, 0, 0, 0);
            }
        }
    }
}
