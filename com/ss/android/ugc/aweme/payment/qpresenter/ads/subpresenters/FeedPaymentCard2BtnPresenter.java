package com.ss.android.ugc.aweme.payment.qpresenter.ads.subpresenters;

import X.AbstractC1321470kNq;
import X.C03O8;
import X.C1345490l0a;
import X.C1690770tzU;
import X.C1690800tzX;
import X.C1691350u0Q;
import X.C1691380u0T;
import X.C1691620u0r;
import X.C1691640u0t;
import X.C1691750u14;
import X.C1692950u30;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1694440u5P;
import X.C1697090u9g;
import X.C16EO;
import X.C1972707hK;
import X.C1CZ5;
import X.InterfaceC1655406Tl;
import X.InterfaceC1659530tB6;
import X.InterfaceC1685090tqK;
import X.InterfaceC1691740u13;
import Y.AObserverS263S0100000_33;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.NewIAAClickFreeUtil;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import com.ss.android.ugc.aweme.payment.experiment.IAAWithStandByPaidWayExperiment;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance;
import com.ss.android.ugc.aweme.payment.model.newopt.EntertainmentUICombineType;
import com.ss.android.ugc.aweme.payment.qpresenter.ads.subpresenters.FeedPaymentCard2BtnPresenter;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonClickType;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonStatus;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonType;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import com.ss.android.ugc.aweme.payment.trackevent.CeWatchStatus;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.playlet.service.IPlayletActivityStartService;
import com.ss.android.ugc.aweme.playlet.service.IRecommondSeriesFlowVMService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.playlet.service.RecommendSeriesFlowVMService;
import com.ss.android.ugc.aweme.widget.CenterImageSpan;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AdChargeConfig;
import com.ss.ugc.aweme.EntertainmentBlockCardInfo;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import com.ss.ugc.aweme.ItemPreAccessChargeInfo;
import com.ss.ugc.aweme.PreviewConfig;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS256S0300000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class FeedPaymentCard2BtnPresenter extends C1690770tzU {

    /* renamed from: J, reason: collision with root package name */
    public final InterfaceC1691740u13 f11537J;
    public View K;
    public DuxTextView L;
    public FrameLayout M;
    public DuxTextView N;

    /* renamed from: O, reason: collision with root package name */
    public FrameLayout f11538O;
    public DuxTextView P;
    public DuxTextView Q;
    public DuxTextView R;
    public boolean U;
    public C1691750u14 V;
    public ViewModel W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f11539X;
    public final C1691620u0r S = new C1CZ5() { // from class: X.0u0r
        @Override // X.C1CZ5
        public final void LJI(Long l) {
        }

        @Override // X.C1CZ5
        public final void LJLJJI(C1670160tSF params) {
            Intrinsics.checkNotNullParameter(params, "params");
        }

        @Override // X.C1CZ5
        public final void LJIJI() {
            if (IAAWithStandByPaidWayExperiment.LIZ() && C1692470u2E.LIZJ(this.a.h)) {
                FeedPaymentCard2BtnPresenter feedPaymentCard2BtnPresenter = this.a;
                feedPaymentCard2BtnPresenter.f11539X = true;
                feedPaymentCard2BtnPresenter.LJJLIIIJJIZ();
            }
        }

        @Override // X.C1CZ5
        public final void LJFF(C1694220u53 params) {
            Intrinsics.checkNotNullParameter(params, "params");
        }

        @Override // X.C1CZ5
        public final void LJII(C960790b06 params) {
            Intrinsics.checkNotNullParameter(params, "params");
        }

        @Override // X.C1CZ5
        public final void LJIIJ(C960800b07 params) {
            Intrinsics.checkNotNullParameter(params, "params");
        }

        @Override // X.C1CZ5
        public final void LJIILIIL(C1684710tpi params) {
            Intrinsics.checkNotNullParameter(params, "params");
        }

        @Override // X.C1CZ5
        public final void LJIILJJIL(C1695330u6q paymentData) {
            Intrinsics.checkNotNullParameter(paymentData, "paymentData");
        }

        @Override // X.C1CZ5
        public final void LJJI(C1694220u53 params) {
            Intrinsics.checkNotNullParameter(params, "params");
        }

        @Override // X.C1CZ5
        public final void LJJJLZIJ(C964790b6Y params) {
            Intrinsics.checkNotNullParameter(params, "params");
        }

        @Override // X.C1CZ5
        public final void LJJ(C1694230u54 params) {
            String aid;
            Aweme aweme;
            String aid2;
            int i;
            Intrinsics.checkNotNullParameter(params, "params");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUnlockProgress: ");
            sb.append(params);
            sb.append(", currentAweme=");
            Aweme aweme2 = this.a.h;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            ALog.i("FeedPaymentCard2BtnPresenter", StringBuilderCache.release(sb));
            if (params.LIZIZ.length() > 0 && (aweme = this.a.h) != null && (aid2 = aweme.getAid()) != null && StringsKt__StringsKt.contains$default((CharSequence) aid2, (CharSequence) params.LIZIZ, false, 2, (Object) null) && (i = params.LIZ) > 0) {
                this.a.LJJLIIIJJI(i);
            }
        }
    };
    public final C1691640u0t T = new AbstractC1321470kNq<Boolean>() { // from class: X.0u0t
        @Override // X.AbstractC1321470kNq
        public final void LIZ(Boolean bool) {
            final FeedPaymentCard2BtnPresenter feedPaymentCard2BtnPresenter;
            DuxTextView duxTextView;
            if (bool.booleanValue() && (duxTextView = (feedPaymentCard2BtnPresenter = this.a).R) != null) {
                TimonTransmit.android_view_View_postDelayed(duxTextView, new Runnable() { // from class: X.0u0u
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FeedPaymentCard2BtnPresenter feedPaymentCard2BtnPresenter2 = feedPaymentCard2BtnPresenter;
                        DuxTextView duxTextView2 = feedPaymentCard2BtnPresenter2.R;
                        if (duxTextView2 != null) {
                            duxTextView2.setBackground(ContextCompat.getDrawable(feedPaymentCard2BtnPresenter2.getQContext().context(), R.drawable.__res_0x7f08128d));
                        }
                    }
                }, 1000L);
            }
        }
    };

    /* renamed from: Y, reason: collision with root package name */
    public final AObserverS263S0100000_33 f11540Y = new AObserverS263S0100000_33(this, 148);

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenter
    public final void LJJJJ() {
        super.LJJJJ();
        InterfaceC1685090tqK interfaceC1685090tqKLJJLI = LJJLI();
        if (interfaceC1685090tqKLJJLI != null) {
            interfaceC1685090tqKLJJLI.LJJII(this.S);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenter, X.C1348700l5l
    public final void LJJIZ() {
        Map<String, Function0<Unit>> map;
        String aid;
        super.LJJIZ();
        C1691750u14 c1691750u14 = this.V;
        if (c1691750u14 != null && (map = c1691750u14.g) != null) {
            Aweme aweme = this.h;
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            map.remove(aid);
        }
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 790));
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenter
    public final void LJJJIL() {
        AdChargeConfig adChargeConfig;
        super.LJJJIL();
        int i = 0;
        this.U = false;
        this.f11539X = false;
        InterfaceC1685090tqK interfaceC1685090tqKLJJLI = LJJLI();
        if (interfaceC1685090tqKLJJLI != null) {
            interfaceC1685090tqKLJJLI.LIZLLL(this.S);
        }
        Aweme aweme = this.h;
        if (aweme != null && (adChargeConfig = aweme.adChargeConfig) != null) {
            i = adChargeConfig.finishedProgress;
        }
        LJJLIIIJJI(i);
        LJJLIIIJJIZ();
    }

    public final List<EntertainmentButtonInfo> LJJJZ() {
        if (IAAWithStandByPaidWayExperiment.LIZ()) {
            List<EntertainmentButtonInfo> listLJJL = LJJL();
            if (listLJJL != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listLJJL) {
                    if (((EntertainmentButtonInfo) obj).combineType == EntertainmentUICombineType.DEFAULT_MODE.getValue()) {
                        arrayList.add(obj);
                    }
                }
                return CollectionsKt___CollectionsKt.toList(arrayList);
            }
            return null;
        }
        return LJJL();
    }

    public final List<EntertainmentButtonInfo> LJJL() {
        EntertainmentUIConfig entertainmentUIConfig;
        EntertainmentUIConfig entertainmentUIConfig2;
        EntertainmentBlockCardInfo entertainmentBlockCardInfo;
        Aweme aweme = this.h;
        boolean z = false;
        if (aweme != null && C1693080u3D.LJFF(aweme)) {
            z = true;
        }
        if (z) {
            Aweme aweme2 = this.h;
            if (aweme2 == null || (entertainmentUIConfig2 = aweme2.entertainmentUiConfig) == null || (entertainmentBlockCardInfo = entertainmentUIConfig2.blockCardInfo) == null) {
                return null;
            }
            return entertainmentBlockCardInfo.flowBottomButtons;
        }
        Aweme aweme3 = this.h;
        if (aweme3 == null || (entertainmentUIConfig = aweme3.entertainmentUiConfig) == null) {
            return null;
        }
        return entertainmentUIConfig.blockCardButtons;
    }

    public final InterfaceC1685090tqK LJJLI() {
        FeedParam feedParamLJJ;
        String paymentEntranceKey;
        IPaymentService iPaymentServiceLJIILJJIL;
        VideoItemParams videoItemParams = this.g;
        String aid = null;
        if (videoItemParams == null || (feedParamLJJ = videoItemParams.LJJ()) == null || (paymentEntranceKey = feedParamLJJ.getPaymentEntranceKey()) == null || (iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL()) == null) {
            return null;
        }
        Aweme aweme = this.h;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        return iPaymentServiceLJIILJJIL.LJI(aid, paymentEntranceKey);
    }

    public final List<EntertainmentButtonInfo> LJJLIIIIJ() {
        if (IAAWithStandByPaidWayExperiment.LIZ()) {
            List<EntertainmentButtonInfo> listLJJL = LJJL();
            if (listLJJL != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listLJJL) {
                    if (((EntertainmentButtonInfo) obj).combineType == EntertainmentUICombineType.STANDBY_MODE.getValue()) {
                        arrayList.add(obj);
                    }
                }
                return CollectionsKt___CollectionsKt.toList(arrayList);
            }
            return null;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final void LJJLIIIJJIZ() {
        List<EntertainmentButtonInfo> listLJJLIIIIJ;
        EntertainmentButtonInfo entertainmentButtonInfo;
        List<EntertainmentButtonInfo> listLJJLIIIIJ2 = LJJLIIIIJ();
        if (listLJJLIIIIJ2 != null && listLJJLIIIIJ2.size() > 0 && (listLJJLIIIIJ = LJJLIIIIJ()) != null && (entertainmentButtonInfo = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.firstOrNull((List) listLJJLIIIIJ)) != null && entertainmentButtonInfo.type == CeButtonType.BUTTON_TYPE_BUY_VIDEO.getValue()) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 791));
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenter, X.InterfaceC1685330tqi
    public final void LJJIFFI(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.U = false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0u0r] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0u0t] */
    public FeedPaymentCard2BtnPresenter(InterfaceC1691740u13 interfaceC1691740u13) {
        this.f11537J = interfaceC1691740u13;
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenter, X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        ViewModel viewModelLIZIZ;
        super.LJJIJLIJ(fragment);
        this.V = (C1691750u14) ViewModelProviders.of(getQContext().activity()).get(C1691750u14.class);
        IRecommondSeriesFlowVMService iRecommondSeriesFlowVMServiceLJIIIIZZ = RecommendSeriesFlowVMService.LJIIIIZZ();
        if (iRecommondSeriesFlowVMServiceLJIIIIZZ != null) {
            viewModelLIZIZ = iRecommondSeriesFlowVMServiceLJIIIIZZ.LIZIZ(this.g.fragment);
        } else {
            viewModelLIZIZ = null;
        }
        this.W = viewModelLIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    public final void LJJLIIIJJI(final int i) {
        T t2;
        List<EntertainmentButtonInfo> listLJJLIIIIJ;
        T next;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        T t3 = 0;
        t = 0;
        T t4 = 0;
        if (IAAWithStandByPaidWayExperiment.LIZ() && (listLJJLIIIIJ = LJJLIIIIJ()) != null && listLJJLIIIIJ.size() > 0) {
            List<EntertainmentButtonInfo> listLJJJZ = LJJJZ();
            if (listLJJJZ != null) {
                Iterator<T> it = listLJJJZ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((EntertainmentButtonInfo) next).type == 1) {
                            break;
                        }
                    } else {
                        next = 0;
                        break;
                    }
                }
            } else {
                next = 0;
            }
            objectRef.element = next;
            List<EntertainmentButtonInfo> listLJJLIIIIJ2 = LJJLIIIIJ();
            if (listLJJLIIIIJ2 != null) {
                Iterator<T> it2 = listLJJLIIIIJ2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (((EntertainmentButtonInfo) next2).type == 1) {
                        t4 = next2;
                        break;
                    }
                }
            }
            objectRef2.element = t4;
        } else {
            List<EntertainmentButtonInfo> listLJJJZ2 = LJJJZ();
            if (listLJJJZ2 != null && listLJJJZ2.size() >= 2) {
                List<EntertainmentButtonInfo> listLJJJZ3 = LJJJZ();
                if (listLJJJZ3 != null) {
                    t2 = listLJJJZ3.get(1);
                } else {
                    t2 = 0;
                }
                objectRef.element = t2;
                List<EntertainmentButtonInfo> listLJJJZ4 = LJJJZ();
                if (listLJJJZ4 != null) {
                    t3 = listLJJJZ4.get(0);
                }
                objectRef2.element = t3;
            } else {
                return;
            }
        }
        MapModeKtxKt.runOnUiThread(this, 0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.payment.qpresenter.ads.subpresenters.FeedPaymentCard2BtnPresenter$updateAdUnlockTag$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:61:0x00fd  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                /*
                    Method dump skipped, instructions count: 273
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.qpresenter.ads.subpresenters.FeedPaymentCard2BtnPresenter$updateAdUnlockTag$3.invoke():java.lang.Object");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenter, X.C1348700l5l
    public final void LJJIL(View view, VideoItemParams videoItemParams) {
        super.LJJIL(view, videoItemParams);
        this.U = false;
        this.f11539X = false;
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 789));
    }

    public final void LJJLIIIJILLIZJL(DuxTextView duxTextView, EntertainmentButtonInfo entertainmentButtonInfo) {
        Drawable drawable = ContextCompat.getDrawable(getQContext().context(), R.drawable.__res_0x7f0813f5);
        if (drawable == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(entertainmentButtonInfo.text);
        sb.append(' ');
        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new CenterImageSpan(drawable), spannableString.length() - 1, spannableString.length(), 33);
        if (duxTextView != null) {
            duxTextView.setText(spannableString);
        }
    }

    /* JADX WARN: Type inference failed for: r2v65, types: [T, com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog] */
    public final void LJJLIIIJ(EntertainmentButtonInfo entertainmentButtonInfo, boolean z) {
        String eventType;
        String eventType2;
        FeedParam feedParamLJJ;
        String eventType3;
        FeedParam feedParamLJJ2;
        String seriesId;
        String aid;
        long seriesCurrentEpisode;
        String seriesId2;
        String aid2;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedParam feedParamP;
        InterfaceC1691740u13 interfaceC1691740u13;
        FeedParam feedParamLJJ3;
        String eventType4;
        FeedParam feedParamLJJ4;
        CeButtonStatus ceButtonStatus;
        CeWatchStatus ceWatchStatus;
        FeedParam feedParamLJJ5;
        String eventType5;
        FeedParam feedParamLJJ6;
        FeedParam feedParamLJJ7;
        String eventType6;
        FeedParam feedParamLJJ8;
        FeedParam feedParamLJJ9;
        ItemPreAccessChargeInfo itemPreAccessChargeInfo;
        List<String> list;
        FeedParam feedParamLJJ10;
        String eventType7;
        FeedParam feedParamLJJ11;
        FeedParam feedParamLJJ12;
        boolean z2;
        CePaidEntrance cePaidEntrance;
        String eventType8;
        FeedParam feedParamLJJ13;
        CeWatchStatus ceWatchStatus2;
        int i = entertainmentButtonInfo.type;
        boolean z3 = false;
        if (i == 1) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Aweme aweme = this.h;
            if (aweme != null) {
                PreviewConfig previewConfigLJIJI = C1693080u3D.LJIJI(aweme);
                if (previewConfigLJIJI != null && previewConfigLJIJI.isPreview) {
                    if (this.U) {
                        ceWatchStatus2 = CeWatchStatus.TRY;
                    } else {
                        ceWatchStatus2 = CeWatchStatus.TRY_END;
                    }
                } else {
                    ceWatchStatus2 = CeWatchStatus.NO_TRY;
                }
                FragmentActivity fragmentActivity = (FragmentActivity) getQContext().activityNullable();
                InterfaceC1685090tqK interfaceC1685090tqKLJJLI = LJJLI();
                if (interfaceC1685090tqKLJJLI != null) {
                    interfaceC1685090tqKLJJLI.LJJIII(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ce_paid_entrance", CePaidEntrance.EXC_BLOCK_BUTTON.getValue()), TuplesKt.to("ce_button_status", CeButtonStatus.EMPHASIZE.getValue()), TuplesKt.to("ce_watch_status", ceWatchStatus2.getValue())), Boolean.TRUE, false, new ALambdaS256S0300000_33(fragmentActivity, (FragmentActivity) objectRef, (Ref.ObjectRef<DoubleBallLoadingDialog>) this, (FeedPaymentCard2BtnPresenter) 22));
                }
                if (fragmentActivity != null && !fragmentActivity.isFinishing() && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_hasWindowFocus(fragmentActivity)) {
                    C1345490l0a c1345490l0a = DoubleBallLoadingDialog.Companion;
                    DoubleBallLoadingDialog.CancelType cancelType = DoubleBallLoadingDialog.CancelType.VISIBLE_AFTER_5S;
                    InterfaceC1655406Tl interfaceC1655406Tl = new InterfaceC1655406Tl() { // from class: X.0u0z
                        @Override // X.InterfaceC1655406Tl
                        public final void LIZ() {
                        }
                    };
                    c1345490l0a.getClass();
                    ?? LIZIZ = C1345490l0a.LIZIZ(fragmentActivity, cancelType, interfaceC1655406Tl);
                    LIZIZ.setNoMessage();
                    LIZIZ.setBackgroundEmpty();
                    objectRef.element = LIZIZ;
                }
            }
        } else {
            String str = "";
            String str2 = "0";
            if (i == 2) {
                String str3 = entertainmentButtonInfo.schema;
                if (str3 != null) {
                    Aweme aweme2 = this.h;
                    VideoItemParams videoItemParams = this.g;
                    if (videoItemParams != null) {
                        feedParamLJJ3 = videoItemParams.LJJ();
                    } else {
                        feedParamLJJ3 = null;
                    }
                    Map<String, String> mapLIZIZ = C1691380u0T.LJI(aweme2, feedParamLJJ3, false, "FeedPaymentCard2BtnPresenter", null, 16).LIZIZ();
                    mapLIZIZ.put("ce_paid_entrance", CePaidEntrance.BLOCK_BUTTON.getValue());
                    if (C1690800tzX.LIZ(this.h)) {
                        str2 = ProfileManager.VERSION;
                    }
                    mapLIZIZ.put("has_ad_lock", str2);
                    mapLIZIZ.remove("product_id");
                    FragmentActivity fragmentActivityActivity = getQContext().activity();
                    HashMap map = new HashMap(mapLIZIZ);
                    Pair[] pairArr = new Pair[2];
                    VideoItemParams videoItemParams2 = this.g;
                    if (videoItemParams2 == null || (feedParamLJJ4 = videoItemParams2.LJJ()) == null || (eventType4 = feedParamLJJ4.getEventType()) == null) {
                        eventType4 = "";
                    }
                    pairArr[0] = TuplesKt.to("enter_from", eventType4);
                    String strLIZIZ = C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(this.h));
                    if (strLIZIZ != null) {
                        str = strLIZIZ;
                    }
                    pairArr[1] = TuplesKt.to("logid", str);
                    C1694440u5P.LIZJ(fragmentActivityActivity, str3, map, MapsKt__MapsKt.hashMapOf(pairArr), this.h, null, null);
                }
            } else if (i == 3) {
                String str4 = entertainmentButtonInfo.schema;
                if (str4 != null && (interfaceC1691740u13 = this.f11537J) != null) {
                    interfaceC1691740u13.LIZ(str4);
                }
            } else if (i == 4) {
                String str5 = entertainmentButtonInfo.schema;
                VideoItemParams videoItemParams3 = this.g;
                if (videoItemParams3 == null || (interfaceC1659530tB6 = videoItemParams3.mFeedContext) == null || (feedParamP = interfaceC1659530tB6.getFeedParamP()) == null || (eventType2 = feedParamP.getEventType()) == null) {
                    eventType2 = "";
                }
                if (!Intrinsics.areEqual(eventType2, "playlet")) {
                    PlayletVideoParam playletVideoParam = new PlayletVideoParam();
                    Aweme aweme3 = this.h;
                    if (aweme3 != null) {
                        seriesId = aweme3.getSeriesId();
                    } else {
                        seriesId = null;
                    }
                    playletVideoParam.setPlayletId(seriesId);
                    playletVideoParam.setShowDialogPlayletList(false);
                    playletVideoParam.setEnterMethod(UGCMonitor.TYPE_VIDEO);
                    Aweme aweme4 = this.h;
                    if (aweme4 != null) {
                        aid = aweme4.getAid();
                    } else {
                        aid = null;
                    }
                    playletVideoParam.setAid(aid);
                    playletVideoParam.setPopupSchema(str5);
                    playletVideoParam.setEventType(eventType2);
                    Aweme aweme5 = this.h;
                    long seriesCurrentEpisode2 = 0;
                    if (aweme5 != null) {
                        seriesCurrentEpisode = aweme5.getSeriesCurrentEpisode();
                    } else {
                        seriesCurrentEpisode = 0;
                    }
                    playletVideoParam.setEnterEpisode(seriesCurrentEpisode);
                    SeriesStructV2 seriesStructV2 = new SeriesStructV2();
                    Aweme aweme6 = this.h;
                    if (aweme6 != null) {
                        seriesId2 = aweme6.getSeriesId();
                    } else {
                        seriesId2 = null;
                    }
                    seriesStructV2.seriesId = seriesId2;
                    SeriesStatsStruct seriesStatsStruct = new SeriesStatsStruct();
                    Aweme aweme7 = this.h;
                    if (aweme7 != null) {
                        seriesCurrentEpisode2 = aweme7.getSeriesCurrentEpisode();
                    }
                    seriesStatsStruct.currentEpisode = seriesCurrentEpisode2;
                    seriesStructV2.stats = seriesStatsStruct;
                    playletVideoParam.setSeriesInfo(seriesStructV2);
                    IPlayletActivityStartService iPlayletActivityStartServiceActivity = PlayletServiceProvider.INSTANCE.activity();
                    Context context = getQContext().context();
                    Aweme aweme8 = this.h;
                    if (aweme8 != null) {
                        aid2 = aweme8.getAid();
                    } else {
                        aid2 = null;
                    }
                    iPlayletActivityStartServiceActivity.startVideoPlayActivity(context, playletVideoParam, aid2);
                } else if (str5 != null) {
                    Aweme aweme9 = this.h;
                    VideoItemParams videoItemParams4 = this.g;
                    if (videoItemParams4 != null) {
                        feedParamLJJ = videoItemParams4.LJJ();
                    } else {
                        feedParamLJJ = null;
                    }
                    Map<String, String> mapLIZIZ2 = C1691380u0T.LJI(aweme9, feedParamLJJ, false, "FeedPaymentCard2BtnPresenter", null, 16).LIZIZ();
                    mapLIZIZ2.put("ce_paid_entrance", CePaidEntrance.TRY_BUTTON.getValue());
                    mapLIZIZ2.put("has_ad_lock", "0");
                    mapLIZIZ2.remove("product_id");
                    FragmentActivity fragmentActivityActivity2 = getQContext().activity();
                    HashMap map2 = new HashMap(mapLIZIZ2);
                    Pair[] pairArr2 = new Pair[2];
                    VideoItemParams videoItemParams5 = this.g;
                    if (videoItemParams5 == null || (feedParamLJJ2 = videoItemParams5.LJJ()) == null || (eventType3 = feedParamLJJ2.getEventType()) == null) {
                        eventType3 = "";
                    }
                    pairArr2[0] = TuplesKt.to("enter_from", eventType3);
                    String strLIZIZ2 = C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(this.h));
                    if (strLIZIZ2 != null) {
                        str = strLIZIZ2;
                    }
                    pairArr2[1] = TuplesKt.to("logid", str);
                    C1694440u5P.LIZJ(fragmentActivityActivity2, str5, map2, MapsKt__MapsKt.hashMapOf(pairArr2), this.h, null, null);
                }
            } else if (i == CeButtonType.BUTTON_TYPE_AD_CHARGE_FREE_WATCH.getValue()) {
                String str6 = entertainmentButtonInfo.schema;
                Context context2 = getQContext().context();
                LifecycleOwner lifecycleOwner = getQContext().lifecycleOwner();
                Aweme aweme10 = this.h;
                VideoItemParams videoItemParams6 = this.g;
                if (videoItemParams6 != null) {
                    eventType = videoItemParams6.getEventType();
                } else {
                    eventType = null;
                }
                NewIAAClickFreeUtil.LIZIZ(str6, context2, lifecycleOwner, aweme10, eventType, this.V, this.W, "new_iaa_click_free_watch_btn", null);
            }
        }
        if (z) {
            ceButtonStatus = CeButtonStatus.EMPHASIZE;
        } else {
            ceButtonStatus = CeButtonStatus.TRANSPARENT;
        }
        PreviewConfig previewConfigLJIJI2 = C1693080u3D.LJIJI(this.h);
        if (previewConfigLJIJI2 != null && previewConfigLJIJI2.isPreview) {
            if (this.U) {
                ceWatchStatus = CeWatchStatus.TRY;
            } else {
                ceWatchStatus = CeWatchStatus.TRY_END;
            }
        } else {
            ceWatchStatus = CeWatchStatus.NO_TRY;
        }
        int i2 = entertainmentButtonInfo.type;
        if (i2 == 1) {
            Aweme aweme11 = this.h;
            VideoItemParams videoItemParams7 = this.g;
            if (videoItemParams7 != null) {
                feedParamLJJ12 = videoItemParams7.LJJ();
            } else {
                feedParamLJJ12 = null;
            }
            CeButtonClickType ceButtonClickType = CeButtonClickType.CLICK;
            List<EntertainmentButtonInfo> listLJJJZ = LJJJZ();
            if (listLJJJZ != null && listLJJJZ.size() == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            Aweme aweme12 = this.h;
            if (aweme12 != null && C1693090u3E.LJIIL(aweme12)) {
                cePaidEntrance = CePaidEntrance.EXC_BLOCK_BUTTON;
            } else {
                cePaidEntrance = CePaidEntrance.BLOCK_BUTTON;
            }
            C03O8 c03o8LIZIZ = C1691380u0T.LIZIZ(64, aweme11, feedParamLJJ12, ceButtonClickType, new C1691350u0Q(ceButtonStatus, ceWatchStatus, cePaidEntrance, z2), null, "FeedPaymentCard2BtnPresenter", false);
            VideoItemParams videoItemParams8 = this.g;
            if (videoItemParams8 != null && (feedParamLJJ13 = videoItemParams8.LJJ()) != null) {
                eventType8 = feedParamLJJ13.getEventType();
            } else {
                eventType8 = null;
            }
            C1697090u9g.LJIILJJIL(eventType8, "ce_iaacontent_button_click", c03o8LIZIZ.LIZIZ(), this.h, null);
            return;
        }
        if (i2 == 2) {
            Aweme aweme13 = this.h;
            VideoItemParams videoItemParams9 = this.g;
            if (videoItemParams9 != null) {
                feedParamLJJ10 = videoItemParams9.LJJ();
            } else {
                feedParamLJJ10 = null;
            }
            List<EntertainmentButtonInfo> listLJJJZ2 = LJJJZ();
            if (listLJJJZ2 != null && listLJJJZ2.size() == 2) {
                z3 = true;
            }
            C03O8 c03o8LJIIJ = C1691380u0T.LJIIJ(aweme13, feedParamLJJ10, false, new C1691350u0Q(ceButtonStatus, ceWatchStatus, CePaidEntrance.BLOCK_BUTTON, z3), "FeedPaymentCard2BtnPresenter", null, 32);
            VideoItemParams videoItemParams10 = this.g;
            if (videoItemParams10 != null && (feedParamLJJ11 = videoItemParams10.LJJ()) != null) {
                eventType7 = feedParamLJJ11.getEventType();
            } else {
                eventType7 = null;
            }
            C1697090u9g.LJIILJJIL(eventType7, "ce_vmembercontent_button_click", c03o8LJIIJ.LIZIZ(), this.h, null);
            return;
        }
        if (i2 == 4) {
            Aweme aweme14 = this.h;
            VideoItemParams videoItemParams11 = this.g;
            if (videoItemParams11 != null) {
                feedParamLJJ9 = videoItemParams11.LJJ();
            } else {
                feedParamLJJ9 = null;
            }
            List<EntertainmentButtonInfo> listLJJJZ3 = LJJJZ();
            if (listLJJJZ3 != null && listLJJJZ3.size() == 2) {
                z3 = true;
            }
            C1697090u9g.LJIILJJIL(this.i, "ce_playahead_button_click", C1691380u0T.LJIIIIZZ(aweme14, feedParamLJJ9, false, new C1691350u0Q(ceButtonStatus, ceWatchStatus, CePaidEntrance.BLOCK_BUTTON, z3), "FeedPaymentCard2BtnPresenter", null, 32).LIZIZ(), this.h, null);
            Aweme aweme15 = this.h;
            if (aweme15 == null || (itemPreAccessChargeInfo = aweme15.preAccessChargeInfo) == null || (list = itemPreAccessChargeInfo.clickReportLink) == null) {
                return;
            }
            C1692950u30.LIZJ("click", list);
            return;
        }
        if (i2 == CeButtonType.BUTTON_TYPE_AD_CHARGE_FREE_WATCH.getValue()) {
            Aweme aweme16 = this.h;
            VideoItemParams videoItemParams12 = this.g;
            if (videoItemParams12 != null) {
                feedParamLJJ7 = videoItemParams12.LJJ();
            } else {
                feedParamLJJ7 = null;
            }
            C03O8 c03o8LJFF = C1691380u0T.LJFF(aweme16, feedParamLJJ7, CePaidEntrance.BACKGROUND_FREE, "FeedPaymentCard2BtnPresenter");
            VideoItemParams videoItemParams13 = this.g;
            if (videoItemParams13 != null && (feedParamLJJ8 = videoItemParams13.LJJ()) != null) {
                eventType6 = feedParamLJJ8.getEventType();
            } else {
                eventType6 = null;
            }
            C1697090u9g.LJIILJJIL(eventType6, "ce_iaacontent_innerblock_click", c03o8LJFF.LIZIZ(), this.h, null);
            return;
        }
        if (i2 != 3 || !IAAWithStandByPaidWayExperiment.LIZ() || entertainmentButtonInfo.combineType != EntertainmentUICombineType.STANDBY_MODE.getValue()) {
            return;
        }
        Aweme aweme17 = this.h;
        VideoItemParams videoItemParams14 = this.g;
        if (videoItemParams14 != null) {
            feedParamLJJ5 = videoItemParams14.LJJ();
        } else {
            feedParamLJJ5 = null;
        }
        C03O8 c03o8LJ = C1691380u0T.LJ(aweme17, feedParamLJJ5, TicketEntrance.PAIDIAA_CONTENT_IAPCARD_CLICK, "FeedPaymentCard2BtnPresenter");
        VideoItemParams videoItemParams15 = this.g;
        if (videoItemParams15 != null && (feedParamLJJ6 = videoItemParams15.LJJ()) != null) {
            eventType5 = feedParamLJJ6.getEventType();
        } else {
            eventType5 = null;
        }
        C1697090u9g.LJIILJJIL(eventType5, "ce_iapcontent_button_click", c03o8LJ.LIZIZ(), this.h, null);
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenter
    public final void LJJJJLI(boolean z, Aweme aweme, FeedPlayProgressParam param, long j) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(param, "param");
        super.LJJJJLI(z, aweme, param, j);
        this.U = true;
    }
}
