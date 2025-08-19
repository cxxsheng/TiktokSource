package com.ss.android.ugc.aweme.payment.qpresenter.payment;

import X.AnonymousClass0998;
import X.C1670160tSF;
import X.C1679780thl;
import X.C1684710tpi;
import X.C1692570u2O;
import X.C1692800u2l;
import X.C1692850u2q;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1699130uCy;
import X.C16EO;
import X.C510560JtT;
import X.C817760Vvn;
import X.C960800b07;
import X.InterfaceC1685090tqK;
import Y.ACListenerS32S0300000_33;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS45S0200000_33;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.exp.PaymentUnPaid2BuyOptExperiment;
import com.ss.android.ugc.aweme.exp.PaymentVideoRefreshOptimizeII;
import com.ss.android.ugc.aweme.exp.RevenueVipVideoWeakenJoinTagExp;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.danmaku.uimodule.DanmakuVerticalEntrance;
import com.ss.android.ugc.aweme.payment.experiment.EntBillSmartPreloadExperiments;
import com.ss.android.ugc.aweme.payment.repurchase.RePurchaseVM;
import com.ss.android.ugc.aweme.payment.trackevent.FeedPaymentTrackUtil;
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ContentChargeStruct;
import com.ss.ugc.aweme.EntertainmentItemLabel;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.EntertainmentRightLabel;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes28.dex */
public final class FeedPaymentTagPresenterV2 extends C1692570u2O {
    public static final /* synthetic */ int S = 0;
    public View E;
    public DuxTextView F;
    public DuxTextView G;
    public LinearLayout H;
    public DuxTextView I;

    /* renamed from: J, reason: collision with root package name */
    public LinearLayout f11551J;
    public View K;
    public boolean L;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f11552O;
    public final Lazy P = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS864S0100000_33(this, 838));
    public final Lazy Q = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 837));
    public final Lazy R = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 836));

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJJ() {
        super.LJJJJ();
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 835));
    }

    public final void LJJLIIIJJI() {
        View view;
        if ((!C1693080u3D.LJIJ(this.h) || !((Boolean) RevenueVipVideoWeakenJoinTagExp.LIZIZ.getValue()).booleanValue()) && (view = this.E) != null) {
            ViewExtensionsKt.LJIIIIZZ(view);
        }
    }

    public final boolean LJJLIIIJLLLLLLLZ() {
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        if (iDanmakuServiceLIZ.O()) {
            IDanmakuService iDanmakuServiceLIZ2 = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ2, "getService(...)");
            if (iDanmakuServiceLIZ2.v0(this.h)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final String LJJLIIJ() {
        ContentChargeStruct contentChargeStruct;
        String str;
        EntertainmentItemLabel entertainmentItemLabel;
        EntertainmentRightLabel entertainmentRightLabel;
        Aweme mAweme = this.h;
        Intrinsics.checkNotNullExpressionValue(mAweme, "mAweme");
        if (C1693080u3D.LJFF(mAweme)) {
            EntertainmentUIConfig entertainmentUIConfig = this.h.entertainmentUiConfig;
            if (entertainmentUIConfig == null || (entertainmentItemLabel = entertainmentUIConfig.itemLabelInfo) == null || (entertainmentRightLabel = entertainmentItemLabel.rightLabel) == null) {
                return null;
            }
            return entertainmentRightLabel.text;
        }
        Aweme aweme = this.h;
        if (aweme != null && (contentChargeStruct = aweme.chargeInfo) != null && (str = contentChargeStruct.noRightText) != null && str.length() > 0) {
            return str;
        }
        if (C1692800u2l.LIZ(this.h)) {
            return "领券购买";
        }
        return "购买";
    }

    public final void LJJZ() {
        if (!Intrinsics.areEqual(this.i, "others_homepage") || ((Number) EntBillSmartPreloadExperiments.LIZ.getValue()).intValue() != 1) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new FeedPaymentTagPresenterV2$tryEntBillSmartPreload$1(this, null), 3, null);
    }

    public final void LJJLI() {
        Aweme aweme;
        Aweme aweme2;
        Aweme aweme3;
        C1692850u2q c1692850u2qLIZ = PaymentVideoRefreshOptimizeII.LIZ();
        if (c1692850u2qLIZ != null && c1692850u2qLIZ.LIZJ() && (aweme = this.h) != null && C1693080u3D.LJIIZILJ(aweme) && (aweme2 = this.h) != null && C1693080u3D.LIZLLL(aweme2)) {
            Aweme aweme4 = this.h;
            if (aweme4 == null || !C1693090u3E.LJII(aweme4) || ((aweme3 = this.h) != null && C1693080u3D.LJIIIZ(aweme3))) {
                if (LJJLIIIJLLLLLLLZ()) {
                    getQContext().getUiManager().setVisibility(DanmakuVerticalEntrance.class, 0);
                    return;
                }
                return;
            } else {
                if (LJJLIIIJLLLLLLLZ()) {
                    return;
                }
                getQContext().getUiManager().setVisibility(DanmakuVerticalEntrance.class, 8);
                return;
            }
        }
        if (!LJJLIIIJLLLLLLLZ()) {
            return;
        }
        getQContext().getUiManager().setVisibility(DanmakuVerticalEntrance.class, 0);
    }

    public final String LJJLIIIJ() {
        boolean z;
        EntertainmentProductStruct entertainmentProductStruct;
        String str;
        EntertainmentProductStruct entertainmentProductStruct2;
        EntertainmentProductStruct entertainmentProductStruct3;
        EntertainmentUIConfig entertainmentUIConfig;
        EntertainmentItemLabel entertainmentItemLabel;
        EntertainmentRightLabel entertainmentRightLabel;
        Aweme aweme = this.h;
        if (aweme != null && C1693080u3D.LJFF(aweme)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Aweme aweme2 = this.h;
            if (aweme2 == null || (entertainmentUIConfig = aweme2.entertainmentUiConfig) == null || (entertainmentItemLabel = entertainmentUIConfig.itemLabelInfo) == null || (entertainmentRightLabel = entertainmentItemLabel.rightLabel) == null) {
                return null;
            }
            return entertainmentRightLabel.schema;
        }
        Aweme aweme3 = this.h;
        if (aweme3 != null && C1693080u3D.LJIIZILJ(aweme3) && C1692800u2l.LJFF(this.h)) {
            Aweme aweme4 = this.h;
            if (aweme4 != null && (entertainmentProductStruct3 = aweme4.entertainmentProductInfo) != null) {
                str = entertainmentProductStruct3.buyPanelSchema;
            } else {
                str = null;
            }
            if (StringExtKt.isNotNullOrEmpty(str)) {
                Aweme aweme5 = this.h;
                if (aweme5 == null || (entertainmentProductStruct2 = aweme5.entertainmentProductInfo) == null) {
                    return null;
                }
                return entertainmentProductStruct2.buyPanelSchema;
            }
        }
        Aweme aweme6 = this.h;
        if (aweme6 == null || (entertainmentProductStruct = aweme6.entertainmentProductInfo) == null) {
            return null;
        }
        return entertainmentProductStruct.buySchema;
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJIL() {
        super.LJJJIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedPaymentTagPresenter 添加付费试看播放器回调, aweme=");
        sb.append(this.g.getAweme().getDesc());
        sb.append(", videoItemParams=");
        sb.append(this.g);
        ALog.i("FeedPaymentTagV2", StringBuilderCache.release(sb));
        this.L = false;
        this.M = false;
        this.f11552O = false;
        this.N = false;
        PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
        if (paymentStatusUtils.hasAwemePaid(this.h)) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 830));
        } else if (!paymentStatusUtils.isAwemePreview(this.h) && paymentStatusUtils.isChargeAwemeAndNotLimitedFree(this.h)) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 831));
        } else if (paymentStatusUtils.isChargeAwemeAndNotLimitedFree(this.h)) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 832));
        }
        if (!paymentStatusUtils.hasAwemePaid(this.h)) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 833));
        }
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 834));
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJL() {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentTagPresenterV2.LJJL():void");
    }

    public final void LJJLIIIJILLIZJL() {
        this.E = getQuery().LJIIJ(R.id.s8__res_0x7f0a7e67).LJJIJL();
        this.F = (DuxTextView) getQuery().LJIIJ(R.id.esf).LJJIJL();
        this.H = (LinearLayout) getQuery().LJIIJ(R.id.pt8).LJJIJL();
        this.I = (DuxTextView) getQuery().LJIIJ(R.id.s6j).LJJIJL();
        this.G = (DuxTextView) getQuery().LJIIJ(R.id._1t7_res_0x7f0ab4ee).LJJIJL();
        this.f11551J = (LinearLayout) getQuery().LJIIJ(R.id.pf4).LJJIJL();
        this.K = getQuery().LJIIJ(R.id._4s7_res_0x7f0ac7ad).LJJIJL();
        View view = this.E;
        if (view != null) {
            ViewExtensionsKt.makeGone(view);
        }
        ALog.i("FeedPaymentTagV2", "initViews");
    }

    public final void LJJLIL() {
        String str;
        EntertainmentItemLabel entertainmentItemLabel;
        ContentChargeStruct contentChargeStruct;
        if (!C16EO.LJJJJJL(this.h)) {
            Aweme aweme = this.h;
            String str2 = null;
            if (aweme != null && (contentChargeStruct = aweme.chargeInfo) != null) {
                str = contentChargeStruct.hasRightText;
            } else {
                str = null;
            }
            if (StringExtKt.isNotNullOrEmpty(str)) {
                LinearLayout linearLayout = this.f11551J;
                if (linearLayout != null) {
                    linearLayout.setBackgroundResource(R.drawable.__res_0x7f081316);
                }
                this.N = true;
                DuxTextView duxTextView = this.I;
                if (duxTextView != null) {
                    ViewExtensionsKt.makeGone(duxTextView);
                }
                LinearLayout linearLayout2 = this.H;
                if (linearLayout2 != null) {
                    ViewExtensionsKt.makeGone(linearLayout2);
                }
                DuxTextView duxTextView2 = this.F;
                if (duxTextView2 != null) {
                    Aweme mAweme = this.h;
                    Intrinsics.checkNotNullExpressionValue(mAweme, "mAweme");
                    if (C1693080u3D.LJFF(mAweme)) {
                        EntertainmentUIConfig entertainmentUIConfig = this.h.entertainmentUiConfig;
                        if (entertainmentUIConfig != null && (entertainmentItemLabel = entertainmentUIConfig.itemLabelInfo) != null) {
                            str2 = entertainmentItemLabel.text;
                        }
                    } else {
                        ContentChargeStruct contentChargeStruct2 = this.h.chargeInfo;
                        if (contentChargeStruct2 == null || (str2 = contentChargeStruct2.hasRightText) == null || str2.length() <= 0) {
                            str2 = "已购买";
                        }
                    }
                    duxTextView2.setText(str2);
                }
                DuxTextView duxTextView3 = this.F;
                if (duxTextView3 != null) {
                    ViewExtensionsKt.LJIIIIZZ(duxTextView3);
                }
                View view = this.E;
                if (view != null) {
                    view.setClickable(false);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(view, 3339));
                }
                LJJLIIIJJI();
                return;
            }
        }
        View view2 = this.E;
        if (view2 != null) {
            ViewExtensionsKt.makeGone(view2);
        }
        ALog.i("FeedPaymentTagV2", "setPaidState rootView gone");
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0149  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJLJLI() {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentTagPresenterV2.LJJLIIIJLJLI():void");
    }

    @Override // X.C1692570u2O, com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2, X.C1348700l5l
    public final void LJJJ(VideoItemParams videoItemParams) {
        super.LJJJ(videoItemParams);
        if (this.f != null) {
            LJJLIIIJILLIZJL();
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2, X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        NextLiveData<Pair<String, AnonymousClass0998>> nextLiveData;
        super.LJJIJLIJ(fragment);
        RePurchaseVM rePurchaseVM = (RePurchaseVM) this.Q.getValue();
        if (rePurchaseVM != null && (nextLiveData = rePurchaseVM.b) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C510560JtT(new ALambdaS903S0100000_19(this, 535)), true);
        }
    }

    public final String LJJLIIIIJ(long j) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long minutes = timeUnit.toMinutes(j);
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(minutes), Long.valueOf(timeUnit.toSeconds(j) - TimeUnit.MINUTES.toSeconds(minutes))}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJJLL(Aweme aweme) {
        String str;
        ContentChargeStruct contentChargeStruct;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Aweme aweme2 = this.h;
        if (aweme2 != null) {
            PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
            if (paymentStatusUtils.LJ(aweme2)) {
                if (paymentStatusUtils.hasAwemePaid(this.h)) {
                    if (!C16EO.LJJJJJL(this.h)) {
                        Aweme aweme3 = this.h;
                        if (aweme3 != null && (contentChargeStruct = aweme3.chargeInfo) != null) {
                            str = contentChargeStruct.hasRightText;
                        } else {
                            str = null;
                        }
                        if (!StringExtKt.isNotNullOrEmpty(str)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                LJJLIIIJJI();
                LJJZ();
                if (this.L) {
                    return;
                }
                LJJLIIIJLJLI();
                this.L = true;
            }
        }
    }

    @Override // X.C1692570u2O, X.C1CZ5
    public final void LJLJJI(C1670160tSF params) {
        String aid;
        String aid2;
        MutableLiveData<Pair<Long, Long>> mutableLiveData;
        C1679780thl c1679780thl;
        MutableLiveData<Pair<Long, Long>> mutableLiveData2;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LIZ) {
            Aweme aweme = this.h;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (!TextUtils.isEmpty(aid)) {
                String str = params.LIZIZ;
                Aweme aweme2 = this.h;
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                } else {
                    aid2 = null;
                }
                if (TextUtils.equals(str, aid2)) {
                    VideoItemParams videoItemParams = this.g;
                    Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
                    LJJLL(videoItemParams, null);
                    View view = this.E;
                    if (view != null) {
                        view.requestLayout();
                    }
                    C1679780thl c1679780thl2 = (C1679780thl) this.P.getValue();
                    if (c1679780thl2 != null && (mutableLiveData = c1679780thl2.h) != null && mutableLiveData.getValue() != null && (c1679780thl = (C1679780thl) this.P.getValue()) != null && (mutableLiveData2 = c1679780thl.h) != null) {
                        mutableLiveData2.setValue(null);
                    }
                    if (LJJLIIIJLLLLLLLZ()) {
                        getQContext().getUiManager().setVisibility(DanmakuVerticalEntrance.class, 0);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJJIZ(boolean r8) {
        /*
            r7 = this;
            X.0tqK r3 = r7.LJJJZ()
            if (r3 == 0) goto Laf
            java.lang.String r2 = r7.i
            java.lang.String r0 = "mEventType"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r5 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r7.g
            r4 = 1
            r6 = 0
            if (r0 == 0) goto Lbc
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJJ()
            if (r0 == 0) goto Lbc
            java.util.HashMap r0 = com.ss.android.ugc.aweme.payment.trackevent.FeedPaymentTrackUtil.Companion.LJJ(r6, r0, r4)
        L21:
            r5.appendParam(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.h
            java.util.Map r0 = com.ss.android.ugc.aweme.payment.trackevent.FeedPaymentTrackUtil.Companion.LJIILL(r0, r6)
            r5.appendParam(r0)
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r7.g
            if (r0 == 0) goto Lb9
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJJ()
        L35:
            java.util.Map r0 = com.ss.android.ugc.aweme.payment.trackevent.FeedPaymentTrackUtil.Companion.LIZ(r0)
            r5.appendParam(r0)
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = r7.i
            r5.appendParam(r1, r0)
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r7.g
            if (r0 == 0) goto Lb7
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJJ()
            if (r0 == 0) goto Lb7
            java.lang.String r1 = r0.getPreviousPage()
        L51:
            java.lang.String r0 = "previous_page"
            r5.appendParam(r0, r1)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.h
            if (r0 == 0) goto Lb5
            java.lang.String r1 = r0.getPlaySlideMethod()
        L5e:
            java.lang.String r0 = "play_video_method"
            r5.appendParam(r0, r1)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.h
            boolean r1 = X.C1692800u2l.LIZ(r0)
            java.lang.String r0 = "is_have_coupon"
            r5.appendParam(r0, r1)
            if (r8 == 0) goto L7f
            boolean r0 = r7.f11552O
            if (r0 == 0) goto Lb2
            com.ss.android.ugc.aweme.payment.trackevent.STATUS r0 = com.ss.android.ugc.aweme.payment.trackevent.STATUS.TRAIL_END
        L76:
            java.lang.String r1 = r0.getValue()
            java.lang.String r0 = "status"
            r5.appendParam(r0, r1)
        L7f:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.h
            if (r0 == 0) goto La6
            boolean r0 = X.C1693080u3D.LJIIZILJ(r0)
            if (r0 != r4) goto La6
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.h
            boolean r0 = X.C1692800u2l.LJFF(r0)
            if (r0 == 0) goto Lb0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.h
            if (r0 == 0) goto L9b
            com.ss.ugc.aweme.EntertainmentProductStruct r0 = r0.entertainmentProductInfo
            if (r0 == 0) goto L9b
            java.lang.String r6 = r0.buyPanelSchema
        L9b:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r6)
            if (r0 == 0) goto Lb0
        La1:
            java.lang.String r0 = "is_balance_sufficient"
            r5.appendParam(r0, r4)
        La6:
            java.util.Map r1 = r5.builder()
            java.lang.String r0 = "paid_logo_click"
            r3.LJIJ(r2, r0, r1)
        Laf:
            return
        Lb0:
            r4 = 0
            goto La1
        Lb2:
            com.ss.android.ugc.aweme.payment.trackevent.STATUS r0 = com.ss.android.ugc.aweme.payment.trackevent.STATUS.ON_TRIAL
            goto L76
        Lb5:
            r1 = r6
            goto L5e
        Lb7:
            r1 = r6
            goto L51
        Lb9:
            r0 = r6
            goto L35
        Lbc:
            r0 = r6
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentTagPresenterV2.LJJLIIIJJIZ(boolean):void");
    }

    public final void LJJLJLI(AnonymousClass0998 anonymousClass0998) {
        C1699130uCy.LJIJ(this.h.getMixInfo());
        Aweme mAweme = this.h;
        Intrinsics.checkNotNullExpressionValue(mAweme, "mAweme");
        if (C1693080u3D.LJFF(mAweme)) {
            LJJL();
        } else {
            DuxTextView duxTextView = this.G;
            if (duxTextView != null) {
                duxTextView.setText(LJJLIIJ());
            }
        }
        if (!this.h.isSeriesAweme() && PaymentUnPaid2BuyOptExperiment.LIZ()) {
            DuxTextView duxTextView2 = this.I;
            if (duxTextView2 != null) {
                ViewExtensionsKt.makeGone(duxTextView2);
            }
            View view = this.K;
            if (view != null) {
                ViewExtensionsKt.makeGone(view);
            }
            LinearLayout linearLayout = this.f11551J;
            if (linearLayout != null) {
                linearLayout.setBackgroundResource(R.drawable.__res_0x7f081316);
            }
        } else {
            LinearLayout linearLayout2 = this.f11551J;
            if (linearLayout2 != null) {
                linearLayout2.setBackgroundResource(R.drawable.__res_0x7f081318);
            }
            DuxTextView duxTextView3 = this.I;
            if (duxTextView3 != null) {
                duxTextView3.setBackgroundResource(R.drawable.__res_0x7f081317);
            }
            DuxTextView duxTextView4 = this.I;
            if (duxTextView4 != null) {
                ViewExtensionsKt.LJIIIIZZ(duxTextView4);
            }
        }
        LinearLayout linearLayout3 = this.H;
        if (linearLayout3 != null) {
            ViewExtensionsKt.LJIIIIZZ(linearLayout3);
        }
        DuxTextView duxTextView5 = this.F;
        if (duxTextView5 != null) {
            ViewExtensionsKt.makeGone(duxTextView5);
        }
        View view2 = this.E;
        if (view2 != null) {
            view2.setClickable(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS45S0200000_33(view2, this, 24));
        }
        PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
        Aweme aweme = this.h;
        paymentStatusUtils.getClass();
        if ((PaymentStatusUtils.LIZJ(aweme) || (anonymousClass0998 != null && anonymousClass0998.LIZ)) && Intrinsics.areEqual(this.g.LJJ().getEventType(), "playlet")) {
            LinearLayout linearLayout4 = this.H;
            if (linearLayout4 != null) {
                ViewExtensionsKt.makeGone(linearLayout4);
            }
            DuxTextView duxTextView6 = this.I;
            if (duxTextView6 != null) {
                duxTextView6.setBackgroundResource(R.drawable.__res_0x7f081315);
            }
            View view3 = this.E;
            if (view3 != null) {
                view3.setClickable(false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(view3, 3341));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2, X.C1348700l5l
    public final void LJJIL(View view, VideoItemParams videoItemParams) {
        super.LJJIL(view, videoItemParams);
        Aweme aweme = this.h;
        if (aweme != null && videoItemParams != null && PaymentStatusUtils.INSTANCE.LJ(aweme)) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS558S0200000_33(this, videoItemParams, 79));
        }
    }

    public final void LJJLJ(VideoItemParams videoItemParams, AnonymousClass0998 anonymousClass0998) {
        if (!this.h.isSeriesAweme() && !C1693080u3D.LJIJ(this.h) && PaymentUnPaid2BuyOptExperiment.LIZ()) {
            LinearLayout linearLayout = this.f11551J;
            if (linearLayout != null) {
                linearLayout.setBackgroundResource(R.drawable.__res_0x7f081316);
            }
            DuxTextView duxTextView = this.I;
            if (duxTextView != null) {
                ViewExtensionsKt.makeGone(duxTextView);
            }
            View view = this.K;
            if (view != null) {
                ViewExtensionsKt.makeGone(view);
            }
        } else {
            LinearLayout linearLayout2 = this.f11551J;
            if (linearLayout2 != null) {
                linearLayout2.setBackgroundResource(R.drawable.__res_0x7f081318);
            }
            DuxTextView duxTextView2 = this.I;
            if (duxTextView2 != null) {
                duxTextView2.setBackgroundResource(R.drawable.__res_0x7f081317);
            }
            DuxTextView duxTextView3 = this.I;
            if (duxTextView3 != null) {
                ViewExtensionsKt.LJIIIIZZ(duxTextView3);
            }
        }
        LinearLayout linearLayout3 = this.H;
        if (linearLayout3 != null) {
            ViewExtensionsKt.LJIIIIZZ(linearLayout3);
        }
        DuxTextView duxTextView4 = this.F;
        if (duxTextView4 != null) {
            ViewExtensionsKt.LJIIIIZZ(duxTextView4);
        }
        LJJLIIIJJI();
        View view2 = this.E;
        if (view2 != null) {
            view2.setClickable(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS32S0300000_33(view2, videoItemParams, this, 4));
        }
        PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
        Aweme aweme = this.h;
        paymentStatusUtils.getClass();
        if ((PaymentStatusUtils.LIZJ(aweme) || (anonymousClass0998 != null && anonymousClass0998.LIZ)) && Intrinsics.areEqual(videoItemParams.LJJ().getEventType(), "playlet")) {
            LinearLayout linearLayout4 = this.H;
            if (linearLayout4 != null) {
                ViewExtensionsKt.makeGone(linearLayout4);
            }
            View view3 = this.E;
            if (view3 != null) {
                view3.setClickable(false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(view3, 3340));
            }
        }
    }

    public final void LJJLL(VideoItemParams videoItemParams, AnonymousClass0998 anonymousClass0998) {
        String strLJFF;
        EntertainmentItemLabel entertainmentItemLabel;
        Aweme mAweme = this.h;
        Intrinsics.checkNotNullExpressionValue(mAweme, "mAweme");
        if (C1693080u3D.LJFF(mAweme)) {
            LJJL();
        } else {
            DuxTextView duxTextView = this.G;
            if (duxTextView != null) {
                duxTextView.setText(LJJLIIJ());
            }
            DuxTextView duxTextView2 = this.I;
            if (duxTextView2 != null) {
                Aweme mAweme2 = this.h;
                Intrinsics.checkNotNullExpressionValue(mAweme2, "mAweme");
                if (C1693080u3D.LJFF(mAweme2)) {
                    Aweme aweme = this.h;
                    EntertainmentUIConfig entertainmentUIConfig = aweme.entertainmentUiConfig;
                    if (entertainmentUIConfig == null || (entertainmentItemLabel = entertainmentUIConfig.itemLabelInfo) == null || (strLJFF = entertainmentItemLabel.text) == null) {
                        if (C1693080u3D.LJIJ(aweme)) {
                            strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f111b97);
                        } else {
                            strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f111b95);
                        }
                    }
                    Intrinsics.checkNotNull(strLJFF);
                } else {
                    if (C1693080u3D.LJIJ(this.h)) {
                        strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f111b97);
                    } else {
                        strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f111b95);
                    }
                    Intrinsics.checkNotNull(strLJFF);
                }
                duxTextView2.setText(strLJFF);
            }
        }
        PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
        if (paymentStatusUtils.hasAwemePaid(this.h)) {
            LJJLIL();
            ALog.i("FeedPaymentTagV2", "setPaidState");
        } else if (!paymentStatusUtils.isAwemePreview(this.h) && paymentStatusUtils.isChargeAwemeAndNotLimitedFree(this.h)) {
            LJJLJLI(anonymousClass0998);
            ALog.i("FeedPaymentTagV2", "setUnPaidUnPreviewState");
        } else {
            LJJLJ(videoItemParams, anonymousClass0998);
            ALog.i("FeedPaymentTagV2", "setPreviewState");
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJLL(boolean z, Aweme aweme, C960800b07 params) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJJJLL(z, aweme, params);
        this.f11552O = false;
        if (z) {
            ALog.i("FeedPaymentTagV2", "FeedPaymentTagPresenter 第一次试看开始");
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJLIIL(boolean z, Aweme aweme, C960800b07 params) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJJJLIIL(z, aweme, params);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedPaymentTagPresenter 试看剩余时间：");
        sb.append(LJJLIIIIJ(params.LIZ));
        ALog.i("FeedPaymentTagV2", StringBuilderCache.release(sb));
        DuxTextView duxTextView = this.F;
        if (duxTextView != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("试看");
            sb2.append(LJJLIIIIJ(params.LIZ));
            duxTextView.setText(StringBuilderCache.release(sb2));
        }
        if (C1693080u3D.LJIJ(this.h) && ((Boolean) RevenueVipVideoWeakenJoinTagExp.LIZIZ.getValue()).booleanValue()) {
            if (((int) (params.LIZ / 1000)) <= ((Number) RevenueVipVideoWeakenJoinTagExp.LIZ.getValue()).intValue()) {
                View view = this.E;
                if (view != null) {
                    ViewExtensionsKt.LJIIIIZZ(view);
                    return;
                }
                return;
            }
            View view2 = this.E;
            if (view2 == null) {
                return;
            }
            ViewExtensionsKt.LJII(view2);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJJZ(boolean z, Aweme aweme, C1684710tpi params, Boolean bool, Boolean bool2) {
        FeedParam feedParamLJJ;
        String playSlideMethod;
        FeedParam feedParamLJJ2;
        DuxTextView duxTextView;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJJJJZ(z, aweme, params, bool, bool2);
        ALog.i("FeedPaymentTagV2", "FeedPaymentTagPresenter 试看结束");
        if (!this.f11552O && (duxTextView = this.F) != null) {
            duxTextView.setText("试看00:00");
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FeedPaymentTagPresenterV2_onPreviewEndNoDuplicate");
        transmitHandler.post(new Runnable() { // from class: X.0u2X
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DuxTextView duxTextView2 = this.a.F;
                if (duxTextView2 != null) {
                    duxTextView2.setText("试看结束");
                }
            }
        });
        if (!this.M) {
            InterfaceC1685090tqK interfaceC1685090tqKLJJJZ = LJJJZ();
            if (interfaceC1685090tqKLJJJZ != null) {
                String mEventType = this.i;
                Intrinsics.checkNotNullExpressionValue(mEventType, "mEventType");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                String previousPage = null;
                eventMapBuilderNewBuilder.appendParam(FeedPaymentTrackUtil.Companion.LJIILL(this.h, null));
                VideoItemParams videoItemParams = this.g;
                if (videoItemParams != null) {
                    feedParamLJJ = videoItemParams.LJJ();
                } else {
                    feedParamLJJ = null;
                }
                eventMapBuilderNewBuilder.appendParam(FeedPaymentTrackUtil.Companion.LIZ(feedParamLJJ));
                eventMapBuilderNewBuilder.appendParam("enter_from", this.i);
                Aweme aweme2 = this.h;
                if (aweme2 != null) {
                    playSlideMethod = aweme2.getPlaySlideMethod();
                } else {
                    playSlideMethod = null;
                }
                eventMapBuilderNewBuilder.appendParam("play_video_method", playSlideMethod);
                VideoItemParams videoItemParams2 = this.g;
                if (videoItemParams2 != null && (feedParamLJJ2 = videoItemParams2.LJJ()) != null) {
                    previousPage = feedParamLJJ2.getPreviousPage();
                }
                eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
                interfaceC1685090tqKLJJJZ.LJIJ(mEventType, "trial_end", eventMapBuilderNewBuilder.builder());
            }
            this.M = true;
        }
        this.f11552O = true;
    }
}
