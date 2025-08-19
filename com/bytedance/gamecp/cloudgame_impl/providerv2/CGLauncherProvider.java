package com.bytedance.gamecp.cloudgame_impl.providerv2;

import X.C123Y;
import X.C124M;
import X.C124N;
import X.C124O;
import X.C124W;
import X.C197347123a;
import X.C197348123b;
import X.C197349123c;
import X.C197407125i;
import X.C19758012Bz;
import X.C1EWE;
import android.content.Context;
import com.bytedance.android.gamecp.base.core.service.depend.IGameCloudGameStatusListener;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.api.BootConfigResponse;
import com.bytedance.gamecp.cloudgame_impl.instance.CGInstanceManagerV2;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.model.XPlaySyncState;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeContextProvider;
import com.bytedance.gamecp.cloudgame_impl.utils.PreCheckUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS215S1100000_39;
import kotlin.jvm.internal.ALambdaS313S0300000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;

/* loaded from: classes35.dex */
public final class CGLauncherProvider extends C123Y {
    public final String b = "CGLauncherProvider";
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(250));

    public final boolean LJJJJZI() {
        CGCoreProvider cGCoreProvider;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz == null || (cGCoreProvider = (CGCoreProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) == null || !cGCoreProvider.LJJLI()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0127 A[Catch: all -> 0x012f, TryCatch #1 {all -> 0x012f, blocks: (B:60:0x011d, B:62:0x0127, B:63:0x0129), top: B:124:0x011d }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJLZIJ(android.content.Context r15, com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.providerv2.CGLauncherProvider.LJJJLZIJ(android.content.Context, com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c3, code lost:
    
        if (r2 == false) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0237  */
    /* JADX WARN: Type inference failed for: r0v39, types: [T, android.app.Dialog, com.bytedance.android.gamecp.common.ui.LiveDialog] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJLIIL(android.content.Context r19, com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam r20, com.bytedance.android.gamecp.base.core.service.depend.IGameCloudGameStatusListener r21, com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 746
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.providerv2.CGLauncherProvider.LJJJLIIL(android.content.Context, com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam, com.bytedance.android.gamecp.base.core.service.depend.IGameCloudGameStatusListener, com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive):void");
    }

    public final void LJJJLL(final Context context, final CloudGameStartParam cloudGameStartParam, Boolean bool, final IGameCloudGameStatusListener iGameCloudGameStatusListener, final IXPlayApiForLive iXPlayApiForLive, final Function0<Unit> function0) throws JSONException {
        final C124O c124o;
        CGBootConfigProvider cGBootConfigProvider;
        BootConfigResponse bootConfigResponse;
        C19758012Bz c19758012Bz;
        C124W c124wLIZIZ;
        C124W c124wLIZ;
        if (cloudGameStartParam == null) {
            C197347123a.LIZ(this.b, "CloudGameStartParam is null");
            return;
        }
        final String gameId = cloudGameStartParam.LIZLLL;
        if (!LJJJJZI() && (c124wLIZ = C197349123c.LIZ(gameId)) != null) {
            c124wLIZ.LJJJLZIJ(cloudGameStartParam, false);
        }
        String str = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openCloudGameInternal, gameIsRunning = ");
        sb.append(LJJJJZI());
        C197347123a.LIZLLL(str, StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            Lazy lazy = PreCheckUtils.LIZ;
            PreCheckUtils.LIZIZ(context, cloudGameStartParam, new Function0<Unit>() { // from class: com.bytedance.gamecp.cloudgame_impl.providerv2.CGLauncherProvider$openCloudGameInternal$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                    C197347123a.LIZLLL(this.this$0.b, "txPreGameLogin next");
                    this.this$0.LJJJLL(context, cloudGameStartParam, Boolean.TRUE, iGameCloudGameStatusListener, iXPlayApiForLive, function0);
                    return Unit.INSTANCE;
                }
            }, new ALambdaS215S1100000_39(this, gameId, 28));
            return;
        }
        if (cloudGameStartParam.LJJL) {
            C197407125i c197407125iLIZ = C124N.LIZ(this);
            if (c197407125iLIZ != null) {
                c197407125iLIZ.LJIIZILJ(gameId, "ttlive_cg_launch_start", MapsKt__MapsKt.emptyMap());
            }
            if (iXPlayApiForLive != null && (Intrinsics.areEqual(cloudGameStartParam.LJJ, "discover_card") || Intrinsics.areEqual(cloudGameStartParam.LJJ, "subscribe_card"))) {
                cloudGameStartParam.LJJJLZIJ = XPlaySyncState.BOOT;
                C19758012Bz c19758012Bz2 = this.a;
                if (c19758012Bz2 != null && (cGBootConfigProvider = (CGBootConfigProvider) c19758012Bz2.LIZIZ(Reflection.getOrCreateKotlinClass(CGBootConfigProvider.class))) != null && (bootConfigResponse = cGBootConfigProvider.b) != null && (c19758012Bz = this.a) != null && (c124wLIZIZ = C197349123c.LIZIZ(c19758012Bz)) != null) {
                    c124wLIZIZ.LJJJZ(bootConfigResponse);
                }
                C124W c124wLIZ2 = C197349123c.LIZ(cloudGameStartParam.LIZLLL);
                if (c124wLIZ2 != null) {
                    c124wLIZ2.LJJLIIIJLLLLLLLZ("is_prelogin_scene", ProfileManager.VERSION);
                }
            }
            C19758012Bz c19758012Bz3 = this.a;
            if (c19758012Bz3 != null && (c124o = (C124O) c19758012Bz3.LIZ(Reflection.getOrCreateKotlinClass(C124O.class))) != null) {
                final ALambdaS313S0300000_39 aLambdaS313S0300000_39 = new ALambdaS313S0300000_39(this, context, cloudGameStartParam, 28);
                Intrinsics.checkNotNullParameter(gameId, "gameId");
                IXPlayApiForLive iXPlayApiForLiveLJJIII = HostProxy.getHostService().getCloudGameService().LJJIII();
                if (iXPlayApiForLiveLJJIII != null) {
                    if (iXPlayApiForLiveLJJIII.isPluginInstalled()) {
                        aLambdaS313S0300000_39.invoke();
                        c124o.c = false;
                        C1EWE.LIZIZ(4, c124o.b, "installPluginIfNeed, cloud plugin already install");
                        return;
                    }
                    C124M c124mLIZJ = C197348123b.LIZJ(gameId);
                    if (c124mLIZJ != null) {
                        c124mLIZJ.LJIILL();
                    }
                    C124W c124wLIZ3 = C197349123c.LIZ(gameId);
                    if (c124wLIZ3 != null) {
                        c124wLIZ3.l.LIZ.LJL("livesdk_cg_plugin_download", MapsKt__MapsKt.emptyMap());
                    }
                    C1EWE.LIZIZ(4, c124o.b, "installPluginIfNeed, cloud plugin not install, install it");
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    c124o.c = true;
                    iXPlayApiForLiveLJJIII.installPlugin(false, new IXPlayApiForLive.IPluginInstallListener() { // from class: X.124L
                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IPluginInstallListener
                        public final void onSuccess(String str2, boolean z) {
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            aLambdaS313S0300000_39.invoke();
                            C124M c124mLIZJ2 = C197348123b.LIZJ(gameId);
                            if (c124mLIZJ2 != null) {
                                c124mLIZJ2.LJIIJ(jCurrentTimeMillis2);
                            }
                            C124W c124wLIZ4 = C197349123c.LIZ(gameId);
                            if (c124wLIZ4 != null) {
                                c124wLIZ4.l.LIZ.LJL("livesdk_cg_plugin_download_result", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("result", "success")));
                            }
                            C1EWE.LIZIZ(4, c124o.b, "installPluginIfNeed, cloud plugin install success");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IPluginInstallListener
                        public final void onFailed(String str2, boolean z, int i) {
                            CGRuntimeContextProvider cGRuntimeContextProvider;
                            C124V c124vLJJJLIIL;
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            C124M c124mLIZJ2 = C197348123b.LIZJ(gameId);
                            if (c124mLIZJ2 != null) {
                                c124mLIZJ2.LJJIJ(i, jCurrentTimeMillis2);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("xplay plugin ");
                                sb2.append(i);
                                c124mLIZJ2.LJJII(-106, null, StringBuilderCache.release(sb2));
                            }
                            C124W c124wLIZ4 = C197349123c.LIZ(gameId);
                            if (c124wLIZ4 != null) {
                                c124wLIZ4.l.LIZ.LJL("livesdk_cg_plugin_download_result", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("result", "fail")));
                            }
                            C19758012Bz c19758012Bz4 = c124o.a;
                            if (c19758012Bz4 != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz4.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null && (c124vLJJJLIIL = cGRuntimeContextProvider.LJJJLIIL()) != null) {
                                c124vLJJJLIIL.LIZ();
                            }
                            CGInstanceManagerV2.LJFF(gameId);
                            C1EWE.LIZIZ(6, c124o.b, "installPluginIfNeed, cloud plugin install fail");
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }
}
