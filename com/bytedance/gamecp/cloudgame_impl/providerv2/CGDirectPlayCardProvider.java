package com.bytedance.gamecp.cloudgame_impl.providerv2;

import X.C0X5S;
import X.C1095850eVw;
import X.C123Y;
import X.C129P;
import X.C1636890saa;
import X.C19613511hi;
import X.C197312121r;
import X.C19758012Bz;
import X.InterfaceC197443126s;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.base.core.service.depend.IGameCloudGameStatusListener;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.provider.CloudGameInternalDataProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.CGQueueProvider;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS158S0400000_39;
import kotlin.jvm.internal.ALambdaS64S0500000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;

/* loaded from: classes35.dex */
public final class CGDirectPlayCardProvider extends C123Y implements C129P, C0X5S {
    public InterfaceC197443126s b;
    public boolean d;
    public boolean e;
    public final C1095850eVw c = new C1095850eVw();
    public final C197312121r f = new IXPlayApiForLive.CloudGamePermissionDelegate() { // from class: X.121r
        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.CloudGamePermissionDelegate
        public final void onRequestCameraPermission(int i, Function1<? super Boolean, Unit> requestResultListener) {
            Intrinsics.checkNotNullParameter(requestResultListener, "requestResultListener");
        }

        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.CloudGamePermissionDelegate
        public final void onRequestReadPermission(int i, Function1<? super Boolean, Unit> requestResultListener) {
            Intrinsics.checkNotNullParameter(requestResultListener, "requestResultListener");
        }

        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.CloudGamePermissionDelegate
        public final void onRequestWritePermission(int i, Function1<? super Boolean, Unit> requestResultListener) {
            Intrinsics.checkNotNullParameter(requestResultListener, "requestResultListener");
        }
    };
    public final C1636890saa g = C1636890saa.a;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 327));

    @Override // X.C0X5S
    public final void LIZJ() {
    }

    @Override // X.C0X5S
    public final void LJ() {
    }

    @Override // X.C0X5S
    public final void LJIIL() {
    }

    @Override // X.C0X5S
    public final void LJJI(Bundle bundle) {
    }

    @Override // X.C0X5S
    public final void LJJJJLL() {
    }

    @Override // X.C0X5S
    public final void LJJJJZ() {
    }

    @Override // X.C0X5S
    public final void LJJIIZI() {
        LJJJJZI(null);
    }

    @Override // X.C0X5S
    public final void LJIILLIIL(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.C129P
    public final void LJJIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
    }

    @Override // X.C129P
    public final void LJJJIL(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // X.C0X5S
    public final void LJJJJ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.C0X5S
    public final void dg(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
    }

    @Override // X.C129P
    public final void onGameClose(CloudGameCloseReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005a A[PHI: r4
      0x005a: PHI (r4v3 android.app.Activity) = (r4v8 android.app.Activity), (r4v9 android.app.Activity) binds: [B:10:0x003b, B:16:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.content.Context] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJZI(android.content.Context r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L62
            android.app.Activity r4 = (android.app.Activity) r4
        L6:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "bindBiz ->>> activity = "
            r1.<init>(r0)
            r1.append(r4)
            java.lang.String r2 = r1.toString()
            r1 = 6
            java.lang.String r0 = "CGDirectPlayCardProvider"
            X.C1EWE.LIZIZ(r1, r0, r2)
            X.12Bz r1 = r3.a
            if (r1 == 0) goto L59
            java.lang.Class<com.bytedance.gamecp.cloudgame_impl.providerv2.CGCoreProvider> r0 = com.bytedance.gamecp.cloudgame_impl.providerv2.CGCoreProvider.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            com.bytedance.gamecp.cloudgame_impl.providerv2.base.ICloudGameRuntimeProvider r1 = r1.LIZIZ(r0)
            com.bytedance.gamecp.cloudgame_impl.providerv2.CGCoreProvider r1 = (com.bytedance.gamecp.cloudgame_impl.providerv2.CGCoreProvider) r1
            if (r1 == 0) goto L59
            kotlin.Lazy r0 = r3.h
            java.lang.Object r0 = r0.getValue()
            X.125n r0 = (X.C197412125n) r0
            com.bytedance.gamecp.cloudgame_impl.xplaylistener.CGXPlayWrapperListener r0 = r0.LIZ()
            r1.LJJJLL(r0, r4)
            if (r4 != 0) goto L5a
            X.12Bz r0 = r1.a
            if (r0 == 0) goto L4b
            X.127p r0 = r0.LIZ
            if (r0 == 0) goto L4b
            android.content.Context r4 = r0.getContext()
            if (r4 != 0) goto L5a
        L4b:
            com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive r1 = r1.c
            if (r1 == 0) goto L59
            X.121r r0 = r3.f
            r1.setPermissionDelegate(r0)
            X.0saa r0 = r3.g
            r1.setPureDetectCallback(r0)
        L59:
            return
        L5a:
            com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive r0 = r1.c
            if (r0 == 0) goto L4b
            r0.attachContext(r4)
            goto L4b
        L62:
            com.bytedance.android.gamecp.host_api.service.IHostService r0 = com.bytedance.android.gamecp.host_api.HostProxy.getHostService()
            com.bytedance.android.gamecp.host_api.service.IHostAppService r0 = r0.getHostAppService()
            android.app.Activity r4 = r0.getResumedActivity()
            boolean r0 = r4 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L74
            if (r4 != 0) goto L6
        L74:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.providerv2.CGDirectPlayCardProvider.LJJJJZI(android.content.Context):void");
    }

    public final void LJJJLIIL(Context ctx, CloudGameStartParam startParam, IGameCloudGameStatusListener iGameCloudGameStatusListener, IXPlayApiForLive iXPlayApiForLive, InterfaceC197443126s interfaceC197443126s) throws JSONException {
        CGLauncherProvider cGLauncherProvider;
        IXPlayApiForLive iXPlayApiForLiveLJJIII;
        CGRuntimeContextProvider cGRuntimeContextProvider;
        CGCoreProvider cGCoreProvider;
        CGCoreProvider cGCoreProvider2;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(startParam, "startParam");
        if (startParam.LJJL) {
            CGQueueProvider.Companion.LIZ(ctx, startParam.LIZLLL, new ALambdaS64S0500000_39(this, ctx, startParam, iGameCloudGameStatusListener, iXPlayApiForLive, 0));
            return;
        }
        this.b = interfaceC197443126s;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGLauncherProvider = (CGLauncherProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGLauncherProvider.class))) != null) {
            ALambdaS158S0400000_39 aLambdaS158S0400000_39 = new ALambdaS158S0400000_39(this, ctx, startParam, iXPlayApiForLive, 5);
            C19613511hi c19613511hi = CloudGameInternalDataProvider.U;
            String str = startParam.LJJIL;
            c19613511hi.getClass();
            CloudGameInternalDataProvider.f7542X = str;
            C19758012Bz c19758012Bz2 = cGLauncherProvider.a;
            if (c19758012Bz2 != null && (cGCoreProvider2 = (CGCoreProvider) c19758012Bz2.LIZIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null) {
                iXPlayApiForLiveLJJIII = cGCoreProvider2.c;
            } else {
                iXPlayApiForLiveLJJIII = null;
            }
            C19758012Bz c19758012Bz3 = cGLauncherProvider.a;
            if (c19758012Bz3 != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz3.LIZIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null) {
                if (iXPlayApiForLiveLJJIII == null) {
                    if (iXPlayApiForLive == null) {
                        iXPlayApiForLiveLJJIII = HostProxy.getHostService().getCloudGameService().LJJIII();
                    } else {
                        iXPlayApiForLiveLJJIII = iXPlayApiForLive;
                    }
                }
                cGCoreProvider.c = iXPlayApiForLiveLJJIII;
            }
            C19758012Bz c19758012Bz4 = cGLauncherProvider.a;
            if (c19758012Bz4 != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz4.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null) {
                cGRuntimeContextProvider.LJJJLL(startParam, iGameCloudGameStatusListener);
            }
            cGLauncherProvider.LJJJLL(ctx, startParam, Boolean.FALSE, iGameCloudGameStatusListener, iXPlayApiForLive, aLambdaS158S0400000_39);
        }
    }
}
