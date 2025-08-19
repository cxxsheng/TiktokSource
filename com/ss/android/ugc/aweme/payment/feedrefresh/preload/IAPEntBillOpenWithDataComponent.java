package com.ss.android.ugc.aweme.payment.feedrefresh.preload;

import X.C1535710pxO;
import X.C1538300q1Z;
import X.InterfaceC1659530tB6;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.annie.param.AnnieXLiveContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.payment.experiment.EntBillContainerOpt;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance;
import com.ss.android.ugc.aweme.payment.inneranniex.AutoOpenAnnieCardStep;
import com.ss.android.ugc.aweme.payment.inneranniex.AutoOpenAnnieXCardMonitor;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes26.dex */
public final class IAPEntBillOpenWithDataComponent extends AbsFeedComponent {
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public Job f11527m;
    public final CoroutineScope n;
    public final CoroutineScope o;
    public Uri p;
    public HybridDialog q;
    public C1535710pxO r;
    public final IAPEntBillOpenWithDataComponent$annieLiveDialogCommonLifeCycle$1 s;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "IAPEntBillOpenWithDataComponent";
    }

    public final String LJL() {
        return (String) this.j.getValue();
    }

    public final boolean LJJZ() {
        long j;
        if (((Boolean) EntBillContainerOpt.LIZIZ.getValue()).booleanValue()) {
            EntBillPreloadViewModel entBillPreloadViewModel = (EntBillPreloadViewModel) this.k.getValue();
            if (entBillPreloadViewModel != null) {
                j = entBillPreloadViewModel.b;
            } else {
                j = -1;
            }
            if (EntBillContainerOpt.LIZ(j)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        String strLJL = LJL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected, position:");
        sb.append(i);
        sb.append(", eventType=");
        sb.append(this.a.getFeedParamP().getEventType());
        ALog.d(strLJL, StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.ss.android.ugc.aweme.payment.feedrefresh.preload.IAPEntBillOpenWithDataComponent$annieLiveDialogCommonLifeCycle$1] */
    public IAPEntBillOpenWithDataComponent(final InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 369));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 402));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 650));
        this.n = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain()));
        this.o = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()));
        Uri uri = Uri.parse("");
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        this.p = uri;
        this.s = new CommonLifecycle() { // from class: com.ss.android.ugc.aweme.payment.feedrefresh.preload.IAPEntBillOpenWithDataComponent$annieLiveDialogCommonLifeCycle$1
            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLynxFirstScreen() {
                String aid;
                EntBillPreloadViewModel entBillPreloadViewModel;
                VideoItemParams videoItemParams;
                String json;
                View hybridView;
                super.onLynxFirstScreen();
                Aweme currentAweme = this.LIZ.getCurrentAweme();
                String aid2 = null;
                if (currentAweme != null) {
                    aid = currentAweme.getAid();
                } else {
                    aid = null;
                }
                AutoOpenAnnieXCardMonitor.LIZIZ(aid, AutoOpenAnnieCardStep.FIRST_SCREEN);
                FragmentActivity nullableActivity = this.LIZ.getNullableActivity();
                if (nullableActivity != null) {
                    MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(nullableActivity, CameraPositionConfigMaxFrameSize.DEFAULT));
                }
                if (!this.LIZ.LJJZ() && (entBillPreloadViewModel = (EntBillPreloadViewModel) this.LIZ.k.getValue()) != null) {
                    Aweme currentAweme2 = this.LIZ.getCurrentAweme();
                    TicketEntrance ticketEntrance = TicketEntrance.AUTO_SHOW;
                    IFeedViewHolder currentViewHolderP = feedContext.getCurrentViewHolderP();
                    if (currentViewHolderP != null) {
                        videoItemParams = currentViewHolderP.getVideoItemParams();
                    } else {
                        videoItemParams = null;
                    }
                    Map mapYk1 = entBillPreloadViewModel.Yk1(currentAweme2, ticketEntrance, videoItemParams);
                    if (mapYk1 != null) {
                        String strLJL = this.LIZ.LJL();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onLynxFirstScreen2 start find preload data for aid=");
                        Aweme currentAweme3 = this.LIZ.getCurrentAweme();
                        if (currentAweme3 != null) {
                            aid2 = currentAweme3.getAid();
                        }
                        sb.append(aid2);
                        sb.append(", useStandardAnnie = ");
                        sb.append(this.LIZ.LJJZ());
                        ALog.i(strLJL, StringBuilderCache.release(sb));
                        Object obj = mapYk1.get("client_data_status_msg");
                        if (obj == null) {
                            obj = "no_status_msg";
                        }
                        try {
                            json = GsonUtil.toJson(mapYk1);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.feedrefresh.pre1.IAPEntBillOpenWithDataComponent$annieLiveDialogCommonLifeCycle$1", "onLynxFirstScreen", "java/lang/Exception", ProfileManager.VERSION);
                            String strLJL2 = this.LIZ.LJL();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("onLynxFirstScreen2 update Json error,");
                            sb2.append(e);
                            ALog.e(strLJL2, StringBuilderCache.release(sb2));
                            json = "";
                        }
                        Intrinsics.checkNotNull(json);
                        if (json.length() > 0) {
                            HybridDialog hybridDialog = this.LIZ.q;
                            if (hybridDialog != null && (hybridView = hybridDialog.getHybridView()) != null && (hybridView instanceof LynxView)) {
                                ((LynxView) hybridView).updateData(json);
                            }
                            C1535710pxO c1535710pxO = this.LIZ.r;
                            if (c1535710pxO != null) {
                                c1535710pxO.LIZ().updateData(json);
                            }
                            System.currentTimeMillis();
                            ALog.i(this.LIZ.LJL(), "onLynxFirstScreen2 update Json data Compleeeeeeeeeeeeete, clientDataStatusMsg = " + obj);
                            this.LIZ.getClass();
                        }
                        if (mapYk1.isEmpty() || !mapYk1.containsKey("client_data_status") || Intrinsics.areEqual(mapYk1.get("client_data_status"), "0")) {
                            ALog.i(this.LIZ.LJL(), "onLynxFirstScreen2 update Json data, but clientDataStatus 0, clientDataStatusMsg = " + obj);
                        }
                    }
                }
                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS862S0100000_31(this.LIZ, 401));
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadSuccess(View view) {
                super.onLoadSuccess(view);
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onInit(C1538300q1Z annieContext) {
                AnnieXLiveContext annieXLiveContext;
                Intrinsics.checkNotNullParameter(annieContext, "annieContext");
                super.onInit(annieContext);
                String strLJL = this.LIZ.LJL();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onInit annieContext:");
                sb.append(annieContext);
                sb.append(" globalProps:");
                Map<String, Object> globalProps = null;
                if ((annieContext instanceof AnnieXLiveContext) && (annieXLiveContext = (AnnieXLiveContext) annieContext) != null) {
                    globalProps = annieXLiveContext.getGlobalProps();
                }
                sb.append(globalProps);
                ALog.i(strLJL, StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadFail(View view, String str, String str2) {
                FragmentActivity nullableActivity = this.LIZ.getNullableActivity();
                if (nullableActivity != null) {
                    MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(nullableActivity, 767));
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onPrepareInitDataStart(String scheme, String fallbackUrl, boolean z) {
                Intrinsics.checkNotNullParameter(scheme, "scheme");
                Intrinsics.checkNotNullParameter(fallbackUrl, "fallbackUrl");
                super.onPrepareInitDataStart(scheme, fallbackUrl, z);
                ALog.i(this.LIZ.LJL(), "onPrepareInitDataStart");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS844S0100000_13(this, 649));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJLIL(X.C1573880qwx r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.payment.feedrefresh.preload.IAPEntBillOpenWithDataComponent$onReceiveOpenFlow$1
            if (r0 == 0) goto L81
            r4 = r10
            com.ss.android.ugc.aweme.payment.feedrefresh.preload.IAPEntBillOpenWithDataComponent$onReceiveOpenFlow$1 r4 = (com.ss.android.ugc.aweme.payment.feedrefresh.preload.IAPEntBillOpenWithDataComponent$onReceiveOpenFlow$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L81
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r7 = r4.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r6 = 1
            if (r0 == 0) goto L3c
            if (r0 != r6) goto L87
            java.lang.Object r5 = r4.L$0
            com.ss.android.ugc.aweme.payment.feedrefresh.preload.IAPEntBillOpenWithDataComponent r5 = (com.ss.android.ugc.aweme.payment.feedrefresh.preload.IAPEntBillOpenWithDataComponent) r5
            kotlin.ResultKt.throwOnFailure(r7)
        L26:
            android.net.Uri r7 = (android.net.Uri) r7
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            r2 = 0
            kotlin.jvm.internal.ALambdaS305S0300000_31 r1 = new kotlin.jvm.internal.ALambdaS305S0300000_31
            r0 = 16
            r1.<init>(r5, r7, r4, r0)
            com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt.runOnUiThread(r5, r2, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3c:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.String r3 = r8.LJL()
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "receive openAnnieXCardFlow for aid:"
            r2.append(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.LJFF
            r1 = 0
            if (r0 == 0) goto L7d
            java.lang.String r0 = r0.getAid()
        L55:
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.ss.android.agilelogger.ALog.i(r3, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.LJFF
            if (r0 == 0) goto L67
            java.lang.String r1 = r0.getAid()
        L67:
            com.ss.android.ugc.aweme.payment.inneranniex.AutoOpenAnnieCardStep r0 = com.ss.android.ugc.aweme.payment.inneranniex.AutoOpenAnnieCardStep.RECEIVE_OPEN_FLOW
            com.ss.android.ugc.aweme.payment.inneranniex.AutoOpenAnnieXCardMonitor.LIZIZ(r1, r0)
            java.lang.String r2 = r9.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r9.LJFF
            r4.L$0 = r8
            r4.label = r6
            java.lang.String r0 = "dialog_receive_anniex_card_flow"
            java.lang.Object r7 = r8.LJLJI(r2, r1, r0, r4)
            if (r7 != r5) goto L7f
            return r5
        L7d:
            r0 = r1
            goto L55
        L7f:
            r5 = r8
            goto L26
        L81:
            com.ss.android.ugc.aweme.payment.feedrefresh.preload.IAPEntBillOpenWithDataComponent$onReceiveOpenFlow$1 r4 = new com.ss.android.ugc.aweme.payment.feedrefresh.preload.IAPEntBillOpenWithDataComponent$onReceiveOpenFlow$1
            r4.<init>(r8, r10)
            goto L12
        L87:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.feedrefresh.preload.IAPEntBillOpenWithDataComponent.LJLIL(X.0qwx, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0229  */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJLJI(java.lang.String r13, com.ss.android.ugc.aweme.feed.model.Aweme r14, java.lang.String r15, kotlin.coroutines.Continuation<? super android.net.Uri> r16) {
        /*
            Method dump skipped, instructions count: 603
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.feedrefresh.preload.IAPEntBillOpenWithDataComponent.LJLJI(java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
