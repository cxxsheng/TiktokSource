package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.lvideoIaa;

import X.C1012503qq;
import X.C1670160tSF;
import X.C1684710tpi;
import X.C1693280u3X;
import X.C1693430u3m;
import X.C1694220u53;
import X.C1694230u54;
import X.C1694520u5X;
import X.C1695330u6q;
import X.C1CZ5;
import X.C555120Lj9;
import X.C778570UZg;
import X.C960790b06;
import X.C960800b07;
import X.C964790b6Y;
import X.InterfaceC1684530tpQ;
import X.InterfaceC1685090tqK;
import Y.ACListenerS45S0200000_33;
import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonStatus;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import com.ss.android.ugc.aweme.payment.utils.PaymentStatusMonitorHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.LVideoAdChargeInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class LandscapeLVideoAdsPaymentTipPresenter extends LandscapeFragmentBasePresenter implements C1CZ5 {
    public boolean A;
    public InterfaceC1685090tqK B;
    public Boolean C;
    public LandscapeFeedItem u;
    public View v;
    public DuxTextView w;
    public DuxTextView x;
    public final Lazy y;
    public InterfaceC1684530tpQ z;

    @Override // X.C1CZ5
    public final void LJI(Long l) {
    }

    @Override // X.C1CZ5
    public final void LJIJI() {
    }

    @Override // X.C1CZ5
    public final void LJLJJI(C1670160tSF params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public final void LLJJL() {
        super.LLJJL();
        LLLILZJ("onPageSelected");
        InterfaceC1685090tqK interfaceC1685090tqK = this.B;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.onShow();
        }
        InterfaceC1684530tpQ interfaceC1684530tpQ = this.z;
        if (interfaceC1684530tpQ != null) {
            interfaceC1684530tpQ.LIZ();
        }
    }

    public final String LLLIILIL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LLJZ().p1);
        sb.append("_land");
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, X.InterfaceC1689750txq
    public final void onPause() {
        this.k = false;
        LLLILZJ("onPause");
        InterfaceC1684530tpQ interfaceC1684530tpQ = this.z;
        if (interfaceC1684530tpQ != null) {
            interfaceC1684530tpQ.reset();
        }
        InterfaceC1685090tqK interfaceC1685090tqK = this.B;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.onHide();
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, X.InterfaceC1689750txq
    public final void onResume() {
        this.k = true;
        InterfaceC1684530tpQ interfaceC1684530tpQ = this.z;
        if (interfaceC1684530tpQ != null) {
            interfaceC1684530tpQ.LIZ();
        }
        InterfaceC1685090tqK interfaceC1685090tqK = this.B;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.onShow();
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public final void LLJL() {
        super.LLJL();
        LLLILZJ("onPageUnSelected");
        this.A = false;
        View view = this.v;
        if (view != null) {
            ViewExtensionsKt.makeGone(view);
        }
        LLJZIJLIL().u2.setValue(Boolean.FALSE);
        InterfaceC1685090tqK interfaceC1685090tqK = this.B;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.onHide();
        }
        InterfaceC1684530tpQ interfaceC1684530tpQ = this.z;
        if (interfaceC1684530tpQ != null) {
            interfaceC1684530tpQ.reset();
        }
    }

    public final String LLLIL() {
        String aid;
        Aweme aweme;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdsLVideo aid:");
        LandscapeFeedItem landscapeFeedItem = this.u;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" LandscapeAdsPaymentTipPresenter");
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        LLLILZJ("onUnBind");
        AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS864S0100000_33(this, 502));
        InterfaceC1684530tpQ interfaceC1684530tpQ = this.z;
        if (interfaceC1684530tpQ != null) {
            interfaceC1684530tpQ.reset();
        }
        InterfaceC1685090tqK interfaceC1685090tqK = this.B;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.onHide();
        }
        InterfaceC1685090tqK interfaceC1685090tqK2 = this.B;
        if (interfaceC1685090tqK2 != null) {
            interfaceC1685090tqK2.release();
        }
        this.z = null;
    }

    public final void LLLILZ() {
        CePaidEntrance cePaidEntrance;
        String eventType;
        if (Intrinsics.areEqual(this.C, Boolean.valueOf(this.A))) {
            return;
        }
        this.C = Boolean.valueOf(this.A);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_double_list", "0");
        linkedHashMap.put("ce_button_status", CeButtonStatus.NONE.getValue());
        if (this.A) {
            cePaidEntrance = CePaidEntrance.AGAIN_TEXT_ENTRAY;
        } else {
            cePaidEntrance = CePaidEntrance.TEXT_ENTRAY;
        }
        linkedHashMap.put("ce_paid_entrance", cePaidEntrance.getValue());
        InterfaceC1685090tqK interfaceC1685090tqK = this.B;
        if (interfaceC1685090tqK != null) {
            LandscapeFeedItem landscapeFeedItem = this.u;
            if (landscapeFeedItem == null || (eventType = landscapeFeedItem.getEventType()) == null) {
                eventType = "";
            }
            interfaceC1685090tqK.LJIJ(eventType, "ce_iaacontent_button_show", linkedHashMap);
        }
    }

    @Override // X.C1CZ5
    public final void LJFF(C1694220u53 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C1CZ5
    public final void LJIILJJIL(C1695330u6q paymentData) {
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
    }

    @Override // X.C1CZ5
    public final void LJJ(C1694230u54 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C1CZ5
    public final void LJJI(C1694220u53 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C1CZ5
    public final void LJJJLZIJ(C964790b6Y params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeLVideoAdsPaymentTipPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 426));
    }

    @Override // X.C1CZ5
    public final void LJIILIIL(C1684710tpi params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LLLILZJ("onBlockShow");
        this.A = false;
        View view = this.v;
        if (view != null) {
            ViewExtensionsKt.makeGone(view);
        }
        LLJZIJLIL().u2.setValue(Boolean.FALSE);
    }

    @Override // X.C1CZ5
    public final void LJIIJ(C960800b07 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LLLIZZ("onPreviewing");
        this.A = false;
        LLLILZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("试看 ");
        sb.append(C555120Lj9.LIZ(params.LIZ, Boolean.FALSE));
        LLLJ(StringBuilderCache.release(sb), "免费解锁时长");
    }

    public final void LLLILZJ(String str) {
        String strLLLIL = LLLIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LandscapeLVideoAdsPaymentTipPresenter.class.getSimpleName());
        sb.append(' ');
        sb.append(str);
        ALog.d(strLLLIL, StringBuilderCache.release(sb));
    }

    public final void LLLIZZ(String str) {
        String strLLLIL = LLLIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LandscapeLVideoAdsPaymentTipPresenter.class.getSimpleName());
        sb.append(' ');
        sb.append(str);
        ALog.v(strLLLIL, StringBuilderCache.release(sb));
    }

    @Override // X.C1CZ5
    public final void LJII(C960790b06 params) {
        Aweme aweme;
        LVideoAdChargeInfo lVideoAdChargeInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        LLLIZZ("onAdAwardTiming");
        LandscapeFeedItem landscapeFeedItem = this.u;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null && (lVideoAdChargeInfo = aweme.lvideoAdChargeConfig) != null) {
            long j = lVideoAdChargeInfo.remainedAdCount;
            this.A = true;
            LLLILZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("剩余观看时长 ");
            sb.append(C555120Lj9.LIZ(params.LIZ * 1000, Boolean.FALSE));
            sb.append(' ');
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("再看");
            sb2.append(j);
            sb2.append("次解锁全集");
            LLLJ(strRelease, StringBuilderCache.release(sb2));
        }
    }

    public final void LLLJ(String str, String str2) {
        DuxTextView duxTextView = this.w;
        if (duxTextView != null) {
            duxTextView.setText(str);
        }
        DuxTextView duxTextView2 = this.x;
        if (duxTextView2 != null) {
            duxTextView2.setText(str2);
        }
        View view = this.v;
        if (view != null && !ViewExtensionsKt.isVisibile(view)) {
            View view2 = this.v;
            if (view2 != null) {
                ViewExtensionsKt.LJIIIIZZ(view2);
            }
            LLJZIJLIL().u2.setValue(Boolean.TRUE);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        InterfaceC1685090tqK interfaceC1685090tqKLJI;
        Aweme aweme;
        InterfaceC1685090tqK interfaceC1685090tqKLJI2;
        Aweme aweme2;
        InterfaceC1685090tqK interfaceC1685090tqKLJIILIIL;
        String aid;
        Aweme aweme3;
        String aid2;
        Aweme aweme4;
        Intrinsics.checkNotNullParameter(view, "view");
        PaymentStatusMonitorHelper paymentStatusMonitorHelperLJIIL = null;
        Activity activity = null;
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            this.u = landscapeFeedItem;
            LLLILZJ("init");
            IPaymentService iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL();
            if (iPaymentServiceLJIILJJIL != null) {
                LandscapeFeedItem landscapeFeedItem2 = this.u;
                if (landscapeFeedItem2 != null && (aweme4 = landscapeFeedItem2.getAweme()) != null) {
                    aid2 = aweme4.getAid();
                } else {
                    aid2 = null;
                }
                interfaceC1685090tqKLJI = iPaymentServiceLJIILJJIL.LJI(aid2, LLLIILIL());
            } else {
                interfaceC1685090tqKLJI = null;
            }
            this.B = interfaceC1685090tqKLJI;
            TimonTransmit.android_view_View_post(getView(), new Runnable() { // from class: X.03qp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup.LayoutParams layoutParams = this.a.getView().getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.getView(), marginLayoutParams);
                }
            });
            LLJZIJLIL().u2.setValue(Boolean.FALSE);
            View view2 = getQuery().view();
            ViewExtensionsKt.makeGone(view2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS45S0200000_33(view2, this, 7));
            this.v = view2;
            this.w = (DuxTextView) getQuery().find(R.id._8g_res_0x7f0a05b7).view();
            this.x = (DuxTextView) getQuery().find(R.id._8e_res_0x7f0a05b5).view();
            LLJZIJLIL().Z.observe(getQContext().lifecycleOwner(), new C1012503qq(new ALambdaS888S0100000_4(this, 521)));
            C1694520u5X c1694520u5X = C1694520u5X.LIZIZ;
            LandscapeFeedItem landscapeFeedItem3 = this.u;
            if (landscapeFeedItem3 != null) {
                aweme = landscapeFeedItem3.getAweme();
            } else {
                aweme = null;
            }
            if (c1694520u5X.LJIIL(aweme)) {
                IPaymentService iPaymentServiceLJIILJJIL2 = PaymentService.LJIILJJIL();
                if (iPaymentServiceLJIILJJIL2 != null) {
                    LandscapeFeedItem landscapeFeedItem4 = this.u;
                    if (landscapeFeedItem4 != null && (aweme3 = landscapeFeedItem4.getAweme()) != null) {
                        aid = aweme3.getAid();
                    } else {
                        aid = null;
                    }
                    interfaceC1685090tqKLJI2 = iPaymentServiceLJIILJJIL2.LJI(aid, LLLIILIL());
                } else {
                    interfaceC1685090tqKLJI2 = null;
                }
                this.B = interfaceC1685090tqKLJI2;
                LandscapeFeedItem landscapeFeedItem5 = this.u;
                if (landscapeFeedItem5 != null && (aweme2 = landscapeFeedItem5.getAweme()) != null) {
                    C1695330u6q c1695330u6qLIZLLL = C1693430u3m.LIZIZ.LIZLLL(aweme2);
                    Map<String, String> mapLIZ = C778570UZg.LIZIZ.LIZ(aweme2, LLJZ().g1, LLJZ().k4, LLJZ().P3, LLJZ().G2, true);
                    if (this.B == null) {
                        if (c1695330u6qLIZLLL != null) {
                            IPaymentService iPaymentServiceLJIILJJIL3 = PaymentService.LJIILJJIL();
                            if (iPaymentServiceLJIILJJIL3 != null) {
                                C1693280u3X c1693280u3X = new C1693280u3X(c1695330u6qLIZLLL, LLLIILIL());
                                c1693280u3X.LIZJ = getQContext().context();
                                c1693280u3X.LJ = mapLIZ;
                                interfaceC1685090tqKLJIILIIL = iPaymentServiceLJIILJJIL3.LJIILIIL(c1693280u3X.LIZ());
                            } else {
                                interfaceC1685090tqKLJIILIIL = null;
                            }
                            this.B = interfaceC1685090tqKLJIILIIL;
                        }
                        InterfaceC1685090tqK interfaceC1685090tqK = this.B;
                        if (interfaceC1685090tqK != null) {
                            interfaceC1685090tqK.LJIIJJI();
                        }
                    }
                    IPaymentService iPaymentServiceLJIILJJIL4 = PaymentService.LJIILJJIL();
                    if (iPaymentServiceLJIILJJIL4 != null) {
                        String strLLLIILIL = LLLIILIL();
                        Context context = getQContext().context();
                        if (context instanceof Activity) {
                            activity = (Activity) context;
                        }
                        paymentStatusMonitorHelperLJIIL = iPaymentServiceLJIILJJIL4.LJIIL(activity, c1695330u6qLIZLLL, strLLLIILIL, mapLIZ);
                    }
                    this.z = paymentStatusMonitorHelperLJIIL;
                }
                if (this.b) {
                    InterfaceC1685090tqK interfaceC1685090tqK2 = this.B;
                    if (interfaceC1685090tqK2 != null) {
                        interfaceC1685090tqK2.onShow();
                    }
                    InterfaceC1684530tpQ interfaceC1684530tpQ = this.z;
                    if (interfaceC1684530tpQ != null) {
                        interfaceC1684530tpQ.LIZ();
                    }
                }
            }
            AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS864S0100000_33(this, 501));
        }
    }
}
