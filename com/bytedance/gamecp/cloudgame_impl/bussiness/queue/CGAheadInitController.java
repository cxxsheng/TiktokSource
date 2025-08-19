package com.bytedance.gamecp.cloudgame_impl.bussiness.queue;

import X.AbstractC1759200vlr;
import X.AnonymousClass1285;
import X.AnonymousClass1291;
import X.C124O;
import X.C127K;
import X.C127L;
import X.C127M;
import X.C127O;
import X.C197347123a;
import X.C197358123l;
import X.C197528129z;
import X.C19758012Bz;
import X.C408130Fse;
import X.C847040X4p;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.gamecp.cloudgame_impl.instance.CGInstanceManagerV2;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGCoreProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.CGInitProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.CGQueueProvider;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes35.dex */
public final class CGAheadInitController {
    public final Context LIZ;
    public final CloudGameStartParam LIZIZ;
    public final MutableLiveData<AbstractC1759200vlr> LIZJ;
    public final String LIZLLL;
    public boolean LJ;
    public final Lazy LJFF;

    public final C19758012Bz LIZJ() {
        C197358123l c197358123lLIZJ = CGInstanceManagerV2.LIZJ(this.LIZIZ.LIZLLL);
        if (c197358123lLIZJ != null) {
            return c197358123lLIZJ.LIZ;
        }
        return null;
    }

    public final CGInitProvider LIZ() {
        C19758012Bz c19758012BzLIZJ = LIZJ();
        if (c19758012BzLIZJ != null) {
            return (CGInitProvider) c19758012BzLIZJ.LIZIZ(Reflection.getOrCreateKotlinClass(CGInitProvider.class));
        }
        return null;
    }

    public final CGQueueProvider LIZIZ() {
        C19758012Bz c19758012BzLIZJ = LIZJ();
        if (c19758012BzLIZJ != null) {
            return (CGQueueProvider) c19758012BzLIZJ.LIZIZ(Reflection.getOrCreateKotlinClass(CGQueueProvider.class));
        }
        return null;
    }

    public final void LIZLLL() {
        CGCoreProvider cGCoreProvider;
        C19758012Bz c19758012BzLIZJ = LIZJ();
        if (c19758012BzLIZJ != null && (cGCoreProvider = (CGCoreProvider) c19758012BzLIZJ.LIZIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null) {
            Context contextLIZIZ = C847040X4p.LIZIZ();
            if (contextLIZIZ == null) {
                contextLIZIZ = this.LIZ;
            }
            cGCoreProvider.LJJLIIIIJ(contextLIZIZ);
        }
    }

    public final void LJFF() {
        String idStr;
        boolean z;
        AnonymousClass1285 anonymousClass1285;
        AnonymousClass1285 anonymousClass12852;
        boolean z2;
        AnonymousClass1285 anonymousClass12853;
        AnonymousClass1285 anonymousClass12854;
        C127L c127l;
        IXPlayApiForLive.IQueueToken iQueueToken;
        C124O c124o;
        Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
        Boolean boolValueOf = null;
        if (roomLIZJ != null) {
            idStr = roomLIZJ.getIdStr();
        } else {
            idStr = null;
        }
        if (idStr != null) {
            z = true;
        } else {
            z = false;
        }
        C127O c127o = new C127O(this.LIZ, z, false, false);
        C197347123a.LIZLLL(this.LIZLLL, "startGame");
        CGInitProvider cGInitProviderLIZ = LIZ();
        if (cGInitProviderLIZ != null && cGInitProviderLIZ.g) {
            C197347123a.LIZLLL(this.LIZLLL, "startGame, initReqSuc=true, launchContainer");
            LIZLLL();
            return;
        }
        CGQueueProvider cGQueueProviderLIZIZ = LIZIZ();
        if (cGQueueProviderLIZIZ != null) {
            anonymousClass1285 = cGQueueProviderLIZIZ.c;
        } else {
            anonymousClass1285 = null;
        }
        if (anonymousClass1285 instanceof C127K) {
            C197347123a.LIZLLL(this.LIZLLL, "startGame, queueing, launchContainer");
            LIZLLL();
            return;
        }
        CGQueueProvider cGQueueProviderLIZIZ2 = LIZIZ();
        if (cGQueueProviderLIZIZ2 != null) {
            anonymousClass12852 = cGQueueProviderLIZIZ2.c;
        } else {
            anonymousClass12852 = null;
        }
        if (anonymousClass12852 instanceof C127M) {
            C197347123a.LIZLLL(this.LIZLLL, "startGame, waitQueue, launchContainer");
            LIZLLL();
            return;
        }
        boolean zLIZ = C408130Fse.LIZ(this.LIZIZ.LJJ);
        C19758012Bz c19758012BzLIZJ = LIZJ();
        if (c19758012BzLIZJ != null && (c124o = (C124O) c19758012BzLIZJ.LIZIZ(Reflection.getOrCreateKotlinClass(C124O.class))) != null) {
            z2 = c124o.c;
        } else {
            z2 = false;
        }
        if (zLIZ && z2) {
            C197347123a.LIZLLL(this.LIZLLL, "startGame, passGameCenter and install plugin, launchContainer");
            LIZLLL();
            return;
        }
        if (this.LIZIZ.LJJJLZIJ != null) {
            C197347123a.LIZLLL(this.LIZLLL, "startGame, passGameCenter and install plugin, launchContainer");
            CGInitProvider cGInitProviderLIZ2 = LIZ();
            if (cGInitProviderLIZ2 != null) {
                cGInitProviderLIZ2.g = true;
            }
            CGQueueProvider cGQueueProviderLIZIZ3 = LIZIZ();
            if (cGQueueProviderLIZIZ3 != null) {
                cGQueueProviderLIZIZ3.b = false;
            }
            LIZLLL();
            return;
        }
        CGQueueProvider cGQueueProviderLIZIZ4 = LIZIZ();
        if (cGQueueProviderLIZIZ4 != null) {
            anonymousClass12853 = cGQueueProviderLIZIZ4.c;
        } else {
            anonymousClass12853 = null;
        }
        if (anonymousClass12853 instanceof C127L) {
            CGQueueProvider cGQueueProviderLIZIZ5 = LIZIZ();
            if (cGQueueProviderLIZIZ5 != null) {
                anonymousClass12854 = cGQueueProviderLIZIZ5.c;
            } else {
                anonymousClass12854 = null;
            }
            if ((anonymousClass12854 instanceof C127L) && (c127l = (C127L) anonymousClass12854) != null && (iQueueToken = c127l.LIZ) != null) {
                boolValueOf = Boolean.valueOf(iQueueToken.isLocalExpire());
            }
            String str = this.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startGame, queueReady, isLocalExpire=");
            sb.append(boolValueOf);
            C197347123a.LIZLLL(str, StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                LIZLLL();
                return;
            }
            CGQueueProvider cGQueueProviderLIZIZ6 = LIZIZ();
            if (cGQueueProviderLIZIZ6 != null) {
                C197528129z c197528129z = C197528129z.LIZ;
                Intrinsics.checkNotNullParameter(c197528129z, "<set-?>");
                cGQueueProviderLIZIZ6.c = c197528129z;
            }
        }
        C197347123a.LIZLLL(this.LIZLLL, "startGame, startInit");
        CGInitProvider cGInitProviderLIZ3 = LIZ();
        if (cGInitProviderLIZ3 != null) {
            cGInitProviderLIZ3.LJJJLL(c127o, (AnonymousClass1291) this.LJFF.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0073  */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.content.Context] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.AbstractC1759200vlr r8) {
        /*
            r7 = this;
            androidx.lifecycle.MutableLiveData<X.0vlr> r0 = r7.LIZJ
            r0.postValue(r8)
            boolean r0 = r7.LJ
            if (r0 != 0) goto L72
            r0 = 1
            r7.LJ = r0
            X.126i r4 = new X.126i
            androidx.lifecycle.MutableLiveData<X.0vlr> r1 = r7.LIZJ
            com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam r0 = r7.LIZIZ
            r4.<init>(r1, r0, r7)
            android.app.Activity r3 = X.C19596811f1.LIZIZ()
            boolean r0 = r3 instanceof com.bytedance.gamecp.cloudgame_impl.activity.CGMidShellActivity
            if (r0 == 0) goto L73
            boolean r0 = r3.isFinishing()
            if (r0 != 0) goto L73
            boolean r0 = r3.isDestroyed()
            if (r0 != 0) goto L73
        L29:
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = com.bytedance.gamecp.cloudgame_impl.activity.CGAheadInitActivity.j
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.String r6 = java.lang.String.valueOf(r0)
            java.util.Map<java.lang.String, X.126i> r0 = com.bytedance.gamecp.cloudgame_impl.activity.CGAheadInitActivity.k
            r0.put(r6, r4)
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r5 = com.bytedance.gamecp.cloudgame_impl.activity.CGAheadInitActivity.j
            X.1287 r2 = new X.1287
            r2.<init>()
            X.1296 r0 = X.AnonymousClass1296.LIZ
            java.lang.Object r0 = r0.getValue()
            X.124P r0 = (X.C124P) r0
            long r0 = r0.LIZLLL()
            r5.postDelayed(r2, r0)
            android.content.Intent r1 = new android.content.Intent
            java.lang.Class<com.bytedance.gamecp.cloudgame_impl.activity.CGAheadInitActivity> r0 = com.bytedance.gamecp.cloudgame_impl.activity.CGAheadInitActivity.class
            r1.<init>(r3, r0)
            java.lang.String r0 = "cg_ahead_queue_data_key"
            android.content.Intent r2 = r1.putExtra(r0, r6)
            java.lang.String r0 = "putExtra(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r4.LIZLLL = r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r3, r2)
        L72:
            return
        L73:
            android.content.Context r3 = r7.LIZ
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.bussiness.queue.CGAheadInitController.LJ(X.0vlr):void");
    }

    public CGAheadInitController(Context routeContext, CloudGameStartParam startParam, MutableLiveData<AbstractC1759200vlr> initEventLiveData) {
        Intrinsics.checkNotNullParameter(routeContext, "routeContext");
        Intrinsics.checkNotNullParameter(startParam, "startParam");
        Intrinsics.checkNotNullParameter(initEventLiveData, "initEventLiveData");
        this.LIZ = routeContext;
        this.LIZIZ = startParam;
        this.LIZJ = initEventLiveData;
        this.LIZLLL = "CGAheadInitController";
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 186));
    }
}
