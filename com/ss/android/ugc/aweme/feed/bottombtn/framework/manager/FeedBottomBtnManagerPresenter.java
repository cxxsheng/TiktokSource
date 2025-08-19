package com.ss.android.ugc.aweme.feed.bottombtn.framework.manager;

import X.AnonymousClass0412;
import X.C1025120cfr;
import X.C10G3;
import X.C18EF;
import X.C18EI;
import X.C19L7;
import X.C19LA;
import X.C2131008Gj;
import X.C778702uE;
import X.C783420UhV;
import Y.AObserverS235S0100000_1;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.BottomBtnSelectedFixAB;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.model.FeedBottomBtnBizModuleContainer;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.model.FeedBottomBtnManagerStateVM;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.strategy.FeedBottomBtnStrategy;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.utils.FeedBottomBtnLog;
import com.ss.android.ugc.aweme.feed.model.FeedQuickModuleStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QIMust;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedBottomBtnManagerPresenter extends QPresenter implements QIMust {
    public final Context a;
    public final FeedParam b;
    public boolean c;
    public boolean d;
    public C778702uE e;
    public VideoItemParams f;
    public C19LA g;
    public final C18EF h;
    public FeedBottomBtnStrategy i;
    public final C19L7 j;
    public final FeedBottomBtnManagerStateVM k;
    public final FeedItemFragmentVM l;

    /* renamed from: m, reason: collision with root package name */
    public FeedBottomBtnBizModuleContainer f9805m;
    public final Function1<String, IFeedBottomBtnAbility> n;
    public final Lazy o;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        IFeedBottomBtnPresenter iFeedBottomBtnPresenterLIZ;
        FeedBottomBtnBizModuleContainer feedBottomBtnBizModuleContainer = this.f9805m;
        if (feedBottomBtnBizModuleContainer != null && (iFeedBottomBtnPresenterLIZ = feedBottomBtnBizModuleContainer.LIZ()) != null) {
            iFeedBottomBtnPresenterLIZ.unbind();
        }
        T();
        this.g = null;
    }

    public final void T() {
        C18EI c18ei;
        AnonymousClass0412 anonymousClass0412;
        FeedBottomBtnManagerStateVM feedBottomBtnManagerStateVM = this.k;
        if (feedBottomBtnManagerStateVM != null && (c18ei = feedBottomBtnManagerStateVM.b) != null && c18ei.LJ) {
            FeedBottomBtnBizModuleContainer feedBottomBtnBizModuleContainer = this.f9805m;
            if (feedBottomBtnBizModuleContainer != null && (anonymousClass0412 = (AnonymousClass0412) feedBottomBtnBizModuleContainer.LIZJ.getValue()) != null) {
                anonymousClass0412.setRealVisibility(8);
            }
            c18ei.LJ = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        QIMust qIMust;
        Iterator it = ((List) this.o.getValue()).iterator();
        while (it.hasNext()) {
            IFeedBottomBtnPresenter iFeedBottomBtnPresenterLIZ = ((FeedBottomBtnBizModuleContainer) it.next()).LIZ();
            if ((iFeedBottomBtnPresenterLIZ instanceof QIMust) && (qIMust = (QIMust) iFeedBottomBtnPresenterLIZ) != null) {
                qIMust.mustUnbind();
            }
        }
    }

    public final void W(VideoItemParams videoItemParams) {
        QLiveData<Boolean> qLiveData;
        ALambdaS928S0100000_44 aLambdaS928S0100000_44 = new ALambdaS928S0100000_44(this, 100);
        FeedItemFragmentVM feedItemFragmentVM = this.l;
        if (feedItemFragmentVM != null) {
            qLiveData = feedItemFragmentVM.a;
        } else {
            qLiveData = null;
        }
        if (((Number) BottomBtnSelectedFixAB.LIZ.getValue()).intValue() == 1 && qLiveData != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
            aLambdaS928S0100000_44.invoke(Boolean.TRUE);
        }
        if (qLiveData != null) {
            C1025120cfr feedItemFragment = videoItemParams.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            qLiveData.observe(feedItemFragment, new AObserverS235S0100000_1(aLambdaS928S0100000_44, 9));
        }
        if (IPadCommonServiceDelegate.INSTANCE.isPad() && !FeedLargeScreenAdaption.LIZIZ()) {
            C10G3 c10g3 = C10G3.LIZIZ;
            QContext qContext = getQContext();
            C1025120cfr feedItemFragment2 = videoItemParams.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
            String eventType = videoItemParams.getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            c10g3.LIZLLL(qContext, feedItemFragment2, eventType, true, new ALambdaS903S0100000_19(this, 451));
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C1025120cfr c1025120cfr;
        if (!(qModel instanceof VideoItemParams)) {
            return;
        }
        if (!this.c && (c1025120cfr = ((VideoItemParams) qModel).feedItemFragment) != null && c1025120cfr.isAdded()) {
            try {
                C1025120cfr feedItemFragment = ((VideoItemParams) qModel).feedItemFragment;
                Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                W((VideoItemParams) qModel);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.bot1.fra1.man.fee59", "obi", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            this.c = true;
        }
        FeedBottomBtnBizModuleContainer feedBottomBtnBizModuleContainer = this.f9805m;
        if (feedBottomBtnBizModuleContainer == null) {
            return;
        }
        AnonymousClass0412 anonymousClass0412 = (AnonymousClass0412) feedBottomBtnBizModuleContainer.LIZJ.getValue();
        if (anonymousClass0412.getParent() == null) {
            View view = getView();
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) view).addView(anonymousClass0412);
        }
        View realBizView = anonymousClass0412.getRealBizView();
        if (realBizView != null) {
            feedBottomBtnBizModuleContainer.LIZ().bind(this.f, realBizView, getQContext().getUiManager());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x007d A[PHI: r0 r10
      0x007d: PHI (r0v17 X.19LC) = (r0v13 X.19LC), (r0v22 X.19LC) binds: [B:40:0x007b, B:38:0x0077] A[DONT_GENERATE, DONT_INLINE]
      0x007d: PHI (r10v2 java.lang.String) = (r10v0 java.lang.String), (r10v3 java.lang.String) binds: [B:40:0x007b, B:38:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.bottombtn.framework.manager.FeedBottomBtnManagerPresenter.V(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:182:0x00f8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x00ac A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    /* JADX WARN: Type inference failed for: r0v71, types: [X.18EH] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.02uE, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U(com.ss.android.ugc.aweme.feed.model.VideoItemParams r19) {
        /*
            Method dump skipped, instructions count: 798
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.bottombtn.framework.manager.FeedBottomBtnManagerPresenter.U(com.ss.android.ugc.aweme.feed.model.VideoItemParams):void");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        QIMust qIMust;
        if (!(qModel instanceof VideoItemParams)) {
            return;
        }
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        FeedQuickModuleStruct feedQuickModuleStructLJJI = videoItemParams.LJJI();
        if (feedQuickModuleStructLJJI != null && feedQuickModuleStructLJJI.LIZIZ("FeedBottomBtnManagerModule")) {
            return;
        }
        U(videoItemParams);
        Iterator it = ((List) this.o.getValue()).iterator();
        while (it.hasNext()) {
            IFeedBottomBtnPresenter iFeedBottomBtnPresenterLIZ = ((FeedBottomBtnBizModuleContainer) it.next()).LIZ();
            if ((iFeedBottomBtnPresenterLIZ instanceof QIMust) && (qIMust = (QIMust) iFeedBottomBtnPresenterLIZ) != null) {
                qIMust.mustBind(qModel, qUIManager);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X(java.lang.String r7, kotlin.jvm.functions.Function1<? super com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnShowResult, kotlin.Unit> r8) {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.f
            r3 = 0
            r2 = 1
            if (r0 != 0) goto L50
            com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnShowResult r5 = com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnShowResult.ERROR
        L8:
            r8.invoke(r5)
            com.ss.android.ugc.aweme.feed.bottombtn.framework.utils.FeedBottomBtnLog$StageTag r4 = com.ss.android.ugc.aweme.feed.bottombtn.framework.utils.FeedBottomBtnLog.StageTag.STABLE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r7)
            java.lang.String r0 = " onBtnReadyToShow, result = "
            r1.append(r0)
            java.lang.String r0 = r5.name()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.feed.bottombtn.framework.utils.FeedBottomBtnLog.LIZ(r4, r0)
            com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnShowResult r0 = com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnShowResult.SUCCESS
            if (r5 != r0) goto L4f
            com.ss.android.ugc.aweme.feed.bottombtn.framework.model.FeedBottomBtnManagerStateVM r0 = r6.k
            if (r0 == 0) goto L4c
            X.18EI r1 = r0.b
            if (r1 == 0) goto L4c
            boolean r0 = r1.LJ
            if (r0 != 0) goto L4c
            com.ss.android.ugc.aweme.feed.bottombtn.framework.model.FeedBottomBtnBizModuleContainer r0 = r6.f9805m
            if (r0 == 0) goto L48
            kotlin.Lazy r0 = r0.LIZJ
            java.lang.Object r0 = r0.getValue()
            X.0412 r0 = (X.AnonymousClass0412) r0
            if (r0 == 0) goto L48
            r0.setRealVisibility(r3)
        L48:
            r1.LJ = r2
            r1.LIZLLL = r2
        L4c:
            r6.V(r7)
        L4f:
            return
        L50:
            com.ss.android.ugc.aweme.feed.bottombtn.framework.model.FeedBottomBtnManagerStateVM r0 = r6.k
            if (r0 == 0) goto L63
            X.18EI r0 = r0.b
            if (r0 == 0) goto L63
            java.lang.String r0 = r0.LIZIZ
        L5a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 != 0) goto L65
            com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnShowResult r5 = com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnShowResult.NOT_ACTIVATED
            goto L8
        L63:
            r0 = 0
            goto L5a
        L65:
            com.ss.android.ugc.aweme.feed.bottombtn.framework.model.FeedBottomBtnManagerStateVM r0 = r6.k
            if (r0 == 0) goto L74
            X.18EI r0 = r0.b
            if (r0 == 0) goto L74
            boolean r0 = r0.LJ
            if (r0 != r2) goto L74
            com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnShowResult r5 = com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnShowResult.IS_SHOWING
            goto L8
        L74:
            android.view.View r0 = r6.getView()
            android.view.ViewGroup r0 = X.C2146908Mm.LIZ(r0)
            if (r0 == 0) goto Ld0
            int r0 = r0.getVisibility()
            if (r0 != 0) goto La6
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.f
            if (r0 == 0) goto La2
            X.0t1s r1 = r0.LJIJJLI()
            if (r1 == 0) goto La2
            com.ss.android.ugc.aweme.feed.quick.QEntry r0 = com.ss.android.ugc.aweme.feed.quick.QEntry.ENTRY_ACTION_BUTTON
            java.util.ArrayList r1 = r1.LIZJ(r0)
            if (r1 == 0) goto La2
            java.lang.String r0 = "FeedBottomBtnManagerModule"
            boolean r0 = r1.contains(r0)
            if (r0 != r2) goto La2
            com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnShowResult r5 = com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnShowResult.AVOID_BY_OTHER_BTN
            goto L8
        La2:
            com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnShowResult r5 = com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnShowResult.SUCCESS
            goto L8
        La6:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.f
            if (r0 == 0) goto Lc4
            X.0t1s r1 = r0.LJIJJLI()
            if (r1 == 0) goto Lc4
            com.ss.android.ugc.aweme.feed.quick.QEntry r0 = com.ss.android.ugc.aweme.feed.quick.QEntry.COMBINE_BOTTOM_BAR_AND_ACTION_BUTTON
            java.util.ArrayList r1 = r1.LIZJ(r0)
            if (r1 == 0) goto Lc4
            java.lang.String r0 = "FeedBottomActionGroupModule"
            boolean r0 = r1.contains(r0)
            if (r0 != r2) goto Lc4
            com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnShowResult r5 = com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnShowResult.AVOID_BY_OTHER_BAR
            goto L8
        Lc4:
            X.19L7 r0 = r6.j
            if (r0 == 0) goto Ld0
            boolean r0 = r0.a
            if (r0 != r2) goto Ld0
            com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnShowResult r5 = com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnShowResult.BTN_AVOID_V3
            goto L8
        Ld0:
            com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnShowResult r5 = com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnShowResult.ERROR
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.bottombtn.framework.manager.FeedBottomBtnManagerPresenter.X(java.lang.String, kotlin.jvm.functions.Function1):void");
    }

    public FeedBottomBtnManagerPresenter(Context context, Fragment fragment, FeedParam feedParam) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.a = context;
        this.b = feedParam;
        this.h = new C18EF();
        if (fragment instanceof C1025120cfr) {
            FeedBottomBtnLog.LIZ(FeedBottomBtnLog.StageTag.INIT, "initVM");
            C1025120cfr c1025120cfr = (C1025120cfr) fragment;
            this.j = C783420UhV.LIZ(c1025120cfr);
            FeedBottomBtnManagerStateVM.d.getClass();
            this.k = C2131008Gj.LIZ(c1025120cfr);
            try {
                objCreateFailure = (FeedItemFragmentVM) ViewModelProviders.of(fragment).get(FeedItemFragmentVM.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.bot1.fra1.man.fee59", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            this.l = (FeedItemFragmentVM) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure);
        }
        this.n = new ALambdaS928S0100000_44(this, 99);
        this.o = CommonUtilsKt.LJJIIZ(new ALambdaS875S0100000_44(this, 288));
    }
}
