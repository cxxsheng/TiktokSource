package com.bytedance.gamecp.cloudgame_impl.providerv2;

import X.AnonymousClass1255;
import X.AnonymousClass1258;
import X.C123Y;
import X.C124N;
import X.C124W;
import X.C129P;
import X.C197407125i;
import X.C197506129d;
import X.C197510129h;
import X.C19756012Bf;
import X.C19758012Bz;
import X.C826900WPd;
import X.InterfaceC197421125w;
import X.RunnableC197404125f;
import Y.ACListenerS111S0300000_39;
import Y.ACListenerS67S0101000_39;
import android.content.Context;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class CGMapPlayProvider extends C123Y implements C129P {
    public String c;
    public String d;
    public boolean e;
    public boolean g;
    public int h;
    public boolean i;
    public final String b = "CGMapPlayProvider";
    public boolean f = true;
    public final Lazy j = LazyKt__LazyJVMKt.lazy((CGMapPlayProvider$handler$2) new Function0<Handler>() { // from class: com.bytedance.gamecp.cloudgame_impl.providerv2.CGMapPlayProvider$handler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "CGMapPlayProvider$handler$2_invoke");
            return transmitHandler;
        }
    });
    public final RunnableC197404125f k = new Runnable() { // from class: X.125f
        public CallbackRunnable _d_p;

        /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[PHI: r1 r3 r6 r7
          0x0029: PHI (r1v10 com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam) = 
          (r1v3 com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam)
          (r1v11 com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam)
         binds: [B:19:0x009a, B:12:0x0025] A[DONT_GENERATE, DONT_INLINE]
          0x0029: PHI (r3v4 java.lang.String) = (r3v1 java.lang.String), (r3v5 java.lang.String) binds: [B:19:0x009a, B:12:0x0025] A[DONT_GENERATE, DONT_INLINE]
          0x0029: PHI (r6v3 java.lang.String) = (r6v1 java.lang.String), (r6v4 java.lang.String) binds: [B:19:0x009a, B:12:0x0025] A[DONT_GENERATE, DONT_INLINE]
          0x0029: PHI (r7v2 java.lang.Long) = (r7v0 java.lang.Long), (r7v3 java.lang.Long) binds: [B:19:0x009a, B:12:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                r10 = this;
                com.bytedance.gamecp.cloudgame_impl.providerv2.CGMapPlayProvider r5 = r10.a
                boolean r0 = r5.e
                if (r0 == 0) goto L95
                X.12Bz r1 = r5.a
                r8 = 0
                if (r1 == 0) goto L96
                java.lang.Class<com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeContextProvider> r0 = com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeContextProvider.class
                kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
                com.bytedance.gamecp.cloudgame_impl.providerv2.base.ICloudGameRuntimeProvider r0 = r1.LIZ(r0)
                com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeContextProvider r0 = (com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeContextProvider) r0
                if (r0 == 0) goto L96
                com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam r1 = r0.b
                if (r1 == 0) goto L97
                java.lang.String r6 = r1.LJ
                java.lang.String r3 = r1.LIZLLL
                java.lang.String r0 = r1.LJIILL
                if (r0 == 0) goto L99
                java.lang.Long r7 = kotlin.text.StringsKt.toLongOrNull(r0)
            L29:
                java.lang.String r8 = r1.LIZ()
            L2d:
                java.lang.String r2 = r5.b
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "start fetch map info, gameId: "
                r1.append(r0)
                r1.append(r6)
                java.lang.String r0 = " videoId: "
                r1.append(r0)
                r1.append(r7)
                java.lang.String r0 = ", mapId: "
                r1.append(r0)
                r1.append(r8)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                X.C197347123a.LIZLLL(r2, r0)
                X.12CK r1 = X.C12CK.LIZ()
                java.lang.Class<com.bytedance.gamecp.cloudgame_impl.api.LiveCloudGameApi> r0 = com.bytedance.gamecp.cloudgame_impl.api.LiveCloudGameApi.class
                java.lang.Object r0 = r1.LIZIZ(r0)
                com.bytedance.gamecp.cloudgame_impl.api.LiveCloudGameApi r0 = (com.bytedance.gamecp.cloudgame_impl.api.LiveCloudGameApi) r0
                io.reactivex.Observable r1 = r0.getGameMapByItemIDs(r7, r6, r8, r3)
                io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
                io.reactivex.Observable r1 = r1.subscribeOn(r0)
                io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
                io.reactivex.Observable r3 = r1.observeOn(r0)
                kotlin.jvm.internal.ALambdaS29S2200000_39 r4 = new kotlin.jvm.internal.ALambdaS29S2200000_39
                r9 = 0
                r4.<init>(r5, r6, r7, r8, r9)
                Y.AConsumerS126S0100000_39 r2 = new Y.AConsumerS126S0100000_39
                r0 = 118(0x76, float:1.65E-43)
                r2.<init>(r4, r0)
                kotlin.jvm.internal.ALambdaS29S2200000_39 r4 = new kotlin.jvm.internal.ALambdaS29S2200000_39
                r9 = 1
                r4.<init>(r5, r6, r7, r8, r9)
                Y.AConsumerS126S0100000_39 r1 = new Y.AConsumerS126S0100000_39
                r0 = 118(0x76, float:1.65E-43)
                r1.<init>(r4, r0)
                io.reactivex.disposables.Disposable r1 = r3.subscribe(r2, r1)
                io.reactivex.disposables.CompositeDisposable r0 = r5.l
                X.AnonymousClass1208.LIZ(r1, r0)
            L95:
                return
            L96:
                r1 = r8
            L97:
                r6 = r8
                r3 = r8
            L99:
                r7 = r8
                if (r1 == 0) goto L2d
                goto L29
            */
            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC197404125f.run():void");
        }
    };
    public CompositeDisposable l = new CompositeDisposable();

    @Override // X.C123Y, com.bytedance.gamecp.cloudgame_impl.providerv2.base.ICloudGameRuntimeProvider
    public final void onRemove() {
        this.a = null;
        LJJJJZI(null);
        this.l.dispose();
    }

    public final void LJJJLZIJ() {
        Unit unit;
        String str;
        try {
            C124W c124wLIZ = AnonymousClass1255.LIZ(this);
            String str2 = "0";
            if (c124wLIZ != null) {
                if (!this.f) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                c124wLIZ.LJJLIIIJLLLLLLLZ("is_map_ready", str);
            }
            C197407125i c197407125iLIZ = C124N.LIZ(this);
            if (c197407125iLIZ != null) {
                if (this.f) {
                    str2 = ProfileManager.VERSION;
                }
                c197407125iLIZ.LJJJJJL(str2, "is_map_ready");
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.CGMapPlayProvider", "updateCommonParams", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.C129P
    public final void LJJJIL(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // X.C129P
    public final void onGameClose(CloudGameCloseReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    public final void LJJJJZI(Boolean bool) {
        if (bool != null) {
            this.f = bool.booleanValue();
            LJJJLZIJ();
        }
        QmiHandler.removeCallbacks2((Handler) this.j.getValue(), this.k);
        this.g = false;
        this.e = false;
        this.h = 0;
    }

    @Override // X.C129P
    public final void LJJIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (C197510129h.LIZ.getValue().LIZ()) {
            LJJJJZI(Boolean.TRUE);
            this.l.dispose();
            this.l = new CompositeDisposable();
            this.i = false;
        }
    }

    public final void LJJJLL(boolean z) {
        if (z) {
            ((Handler) this.j.getValue()).post(this.k);
        } else {
            ((Handler) this.j.getValue()).postDelayed(this.k, C197510129h.LIZ.getValue().LIZIZ());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, android.app.Dialog] */
    public final void LJJJLIIL(MapPollingErrorType mapPollingErrorType) throws JSONException {
        Object objCreateFailure;
        CGRuntimeProvider cGRuntimeProvider;
        AnonymousClass1258 anonymousClass1258LJJIJL;
        Context context;
        C19756012Bf c19756012BfLIZ;
        LJJJJZI(Boolean.FALSE);
        C19758012Bz c19758012Bz = this.a;
        Object obj = null;
        if (c19758012Bz != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null && (anonymousClass1258LJJIJL = cGRuntimeProvider.LJJIJL()) != null) {
            InterfaceC197421125w interfaceC197421125w = anonymousClass1258LJJIJL.LIZ;
            if (interfaceC197421125w != null && (c19756012BfLIZ = interfaceC197421125w.LIZ()) != null) {
                c19756012BfLIZ.E1();
            }
            CloudGameDialogHelper cloudGameDialogHelper = anonymousClass1258LJJIJL.LJ;
            if (cloudGameDialogHelper != 0) {
                InterfaceC197421125w interfaceC197421125w2 = anonymousClass1258LJJIJL.LIZ;
                if (interfaceC197421125w2 != null) {
                    context = interfaceC197421125w2.context();
                } else {
                    context = null;
                }
                int errorCode = mapPollingErrorType.getErrorCode();
                ALambdaS870S0100000_39 aLambdaS870S0100000_39 = new ALambdaS870S0100000_39(anonymousClass1258LJJIJL, 334);
                if (context != null) {
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    ?? LJIIJJI = HostProxy.getHostService().getHostBusiness().LJIIJJI(context, "温馨提示", C826900WPd.LJIIJ(R.string.__res_0x7f1134c8), C826900WPd.LJIIJ(R.string.__res_0x7f1134ab), new ACListenerS67S0101000_39(errorCode, cloudGameDialogHelper, 0), C826900WPd.LJIIJ(R.string.__res_0x7f1134f1), new ACListenerS111S0300000_39(cloudGameDialogHelper, aLambdaS870S0100000_39, objectRef, 6));
                    cloudGameDialogHelper.LJIIL(LJIIJJI);
                    objectRef.element = LJIIJJI;
                    if (LJIIJJI != 0) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(LJIIJJI);
                    }
                }
            }
        }
        C197407125i c197407125iLIZ = C124N.LIZ(this);
        if (c197407125iLIZ != null) {
            int errorCode2 = mapPollingErrorType.getErrorCode();
            C197506129d c197506129d = c197407125iLIZ.i;
            c197506129d.a.LJJJ("ttlive_cg_map_polling_fail", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("error_code", Integer.valueOf(errorCode2))));
            try {
                objCreateFailure = c197506129d.a.LJJJJZI().put("error_code", errorCode2);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.mon.cgm", "monitorMapPollingError", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            C197407125i.LJJLIL("dygame_tech_cg_map_polling_fail", (JSONObject) obj, new JSONObject());
            c197506129d.a.LJIILIIL("boot", "map_polling_fail", Integer.valueOf(errorCode2), null, null, null);
        }
    }
}
