package com.bytedance.gamecp.cloudgame_impl.providerv2;

import X.AnonymousClass1255;
import X.AnonymousClass1258;
import X.AnonymousClass1262;
import X.AnonymousClass1266;
import X.C0CXY;
import X.C0X5S;
import X.C123Y;
import X.C124V;
import X.C124W;
import X.C129J;
import X.C129P;
import X.C12AF;
import X.C19603311g4;
import X.C197326122f;
import X.C197347123a;
import X.C197349123c;
import X.C197371123y;
import X.C197376124d;
import X.C197406125h;
import X.C197407125i;
import X.C197408125j;
import X.C197412125n;
import X.C197424125z;
import X.C197521129s;
import X.C19758012Bz;
import X.C1EWE;
import X.InterfaceC197466127p;
import X.InterfaceC197468127r;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.base.core.service.depend.GameOrientation;
import com.bytedance.android.gamecp.base.core.service.depend.IGameCloudGameStatusListener;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.IFeatureService;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.gamecp.host_api.cloudgame.RtcConfigure;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.CloudGameLaunchCommon;
import com.bytedance.gamecp.cloudgame_impl.activity.CloudGameHostMiddleActivity;
import com.bytedance.gamecp.cloudgame_impl.bussiness.debug.XplayDebugComponent;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameFeedbackHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameFloatViewHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameHybridHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.DownloadProvider;
import com.bytedance.gamecp.cloudgame_impl.helper.GamePackageScriptHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.performance.FeatureHelper;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGXplayLifeCycle;
import com.bytedance.gamecp.cloudgame_impl.instance.CGInstanceManagerV2;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.model.LiveCloudGameState;
import com.bytedance.gamecp.cloudgame_impl.model.XPlaySyncState;
import com.bytedance.gamecp.cloudgame_impl.provider.CloudGameInternalDataProvider;
import com.bytedance.gamecp.cloudgame_impl.provider.LiveEnvProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.CloudGameProviderMethodPriority;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.CloudGameRuntimeProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.dispatcher.CGRuntimeProviderDispatcher;
import com.bytedance.gamecp.cloudgame_impl.providerv2.monitor.CGCoreMonitor;
import com.bytedance.gamecp.cloudgame_impl.xplaylistener.CGXPlayWrapperListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;

@CloudGameRuntimeProvider(isLazyInit = false, priority = Integer.MIN_VALUE)
/* loaded from: classes35.dex */
public final class CGCoreProvider extends C123Y implements C0X5S {
    public IXPlayApiForLive c;
    public boolean d;
    public final String b = "CGCoreProvider";
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 325));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 326));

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
    public final void LJJJJLL() {
    }

    @Override // X.C0X5S
    public final void LJJJJZ() {
    }

    public final boolean LJJLI() {
        InterfaceC197466127p interfaceC197466127p;
        InterfaceC197466127p interfaceC197466127p2;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null) {
            interfaceC197466127p = c19758012Bz.LIZ;
        } else {
            interfaceC197466127p = null;
        }
        if (interfaceC197466127p == null || (c19758012Bz != null && (interfaceC197466127p2 = c19758012Bz.LIZ) != null && interfaceC197466127p2.LJJLIIIJL())) {
            return false;
        }
        return true;
    }

    public final boolean LJJLIIIJ() {
        CGRuntimeContextProvider cGRuntimeContextProvider;
        CloudGameStartParam cloudGameStartParam;
        C19758012Bz c19758012Bz = this.a;
        if ((c19758012Bz == null || (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) == null || (cloudGameStartParam = cGRuntimeContextProvider.b) == null || cloudGameStartParam.LJJJLZIJ == null) && !this.d) {
            return true;
        }
        return false;
    }

    @Override // X.C0X5S
    @CloudGameProviderMethodPriority(priority = UserPublishActiveness.INVALID_VALUE)
    public final void LJJIIZI() {
        CGRuntimeContextProvider cGRuntimeContextProvider;
        String strLJJJJZI;
        Unit unit;
        if (LJJLIIIJ()) {
            try {
                IXPlayApiForLive iXPlayApiForLive = this.c;
                if (iXPlayApiForLive != null) {
                    iXPlayApiForLive.stop(true);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.cgc2", "dis2odes", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            C19758012Bz c19758012Bz = this.a;
            if (c19758012Bz != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null && (strLJJJJZI = cGRuntimeContextProvider.LJJJJZI()) != null) {
                CGInstanceManagerV2.LJFF(strLJJJJZI);
            }
        } else {
            C1EWE.LIZIZ(4, this.b, "do not release instance.");
        }
        this.d = false;
    }

    public final void LJJJZ() {
        CGRuntimeProvider cGRuntimeProvider;
        C19758012Bz c19758012Bz;
        CGRuntimeContextProvider cGRuntimeContextProvider;
        CloudGameStartParam cloudGameStartParam;
        InterfaceC197466127p interfaceC197466127p;
        Context context;
        IXPlayApiForLive iXPlayApiForLive;
        C19758012Bz c19758012Bz2 = this.a;
        if (c19758012Bz2 != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz2.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null && (c19758012Bz = this.a) != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null && (cloudGameStartParam = cGRuntimeContextProvider.b) != null) {
            CGXPlayWrapperListener cGXPlayWrapperListenerLIZ = ((C197412125n) cGRuntimeProvider.LJJIJL().LJFF.f7538m.getValue()).LIZ();
            LJJJLL(cGXPlayWrapperListenerLIZ, null);
            C19758012Bz c19758012Bz3 = this.a;
            if (c19758012Bz3 != null && (interfaceC197466127p = c19758012Bz3.LIZ) != null && (context = interfaceC197466127p.getContext()) != null && (iXPlayApiForLive = this.c) != null) {
                iXPlayApiForLive.attachContext(context);
            }
            if (cloudGameStartParam.LJJJLZIJ == XPlaySyncState.BOOT) {
                IXPlayApiForLive iXPlayApiForLive2 = this.c;
                if (iXPlayApiForLive2 != null) {
                    iXPlayApiForLive2.resumePlay();
                }
                C197412125n c197412125n = (C197412125n) cGRuntimeProvider.LJJIJL().LJFF.f7538m.getValue();
                c197412125n.onInitSuccess();
                c197412125n.onPlaySuccess();
                c197412125n.onLogin();
                c197412125n.onPlayEvent(new IXPlayApiForLive.PlayerEvent(8, null));
                return;
            }
            if (cGXPlayWrapperListenerLIZ != null) {
                LJJJLZIJ(cGXPlayWrapperListenerLIZ);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJJLIIL() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 575
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.providerv2.CGCoreProvider.LJJJLIIL():boolean");
    }

    @Override // X.C0X5S
    public final void LJIILLIIL(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.C0X5S
    public final void LJJJJ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.C0X5S
    public final void dg(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
    }

    public final void LJJJLZIJ(CGXPlayWrapperListener cGXPlayWrapperListener) {
        C197407125i c197407125i;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (c197407125i = (C197407125i) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(C197407125i.class))) != null) {
            c197407125i.LJJLIIIJLLLLLLLZ(CGCoreMonitor.LaunchStage.START_INIT_CORE);
        }
        IXPlayApiForLive iXPlayApiForLive = this.c;
        if (iXPlayApiForLive != null) {
            iXPlayApiForLive.initCore(cGXPlayWrapperListener);
        }
    }

    public final void LJJLIIIIJ(Context ctx) {
        CGRuntimeContextProvider cGRuntimeContextProvider;
        CloudGameStartParam cloudGameStartParam;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null && (cloudGameStartParam = cGRuntimeContextProvider.b) != null) {
            CloudGameHostMiddleActivity.Companion.LIZJ(ctx, cloudGameStartParam.LIZLLL, cloudGameStartParam.LJIIL, cloudGameStartParam.LIZIZ());
            StartContainerTimeoutDetector startContainerTimeoutDetector = (StartContainerTimeoutDetector) this.e.getValue();
            if (((C197521129s) startContainerTimeoutDetector.LIZJ.getValue()).LIZ() && !startContainerTimeoutDetector.LIZ.LJJLI() && HostProxy.getHostService().getHostAppService().isAppBackground()) {
                C197347123a.LIZLLL(startContainerTimeoutDetector.LIZIZ, "postTaskIfNeed");
                ThreadUtils.LIZ().postDelayed(startContainerTimeoutDetector.LIZLLL, ((C197521129s) startContainerTimeoutDetector.LIZJ.getValue()).LIZIZ());
                return;
            }
            return;
        }
        C197347123a.LIZ(this.b, "launchGameContainer, but start param null");
    }

    @Override // X.C0X5S
    public final void LJJI(Bundle bundle) {
        CGRuntimeProvider cGRuntimeProvider;
        CGRuntimeContextProvider cGRuntimeContextProvider;
        CloudGameStartParam cloudGameStartParam;
        CGLoadingProvider cGLoadingProvider;
        CloudGameHybridHelper cloudGameHybridHelper;
        GamePackageScriptHelper gamePackageScriptHelper;
        CloudGameFeedbackHelper cloudGameFeedbackHelper;
        CGRuntimeContextProvider cGRuntimeContextProvider2;
        C124V c124vLJJJLIIL;
        final C124W c124w;
        final C197407125i c197407125i;
        long jLongValue;
        C123Y c123y;
        AnonymousClass1258 anonymousClass1258LJJIJL;
        CGRuntimeProvider cGRuntimeProvider2;
        final IXPlayApiForLive iXPlayApiForLive;
        Context context;
        FrameLayout container;
        InterfaceC197466127p interfaceC197466127p;
        InterfaceC197466127p interfaceC197466127p2;
        CGCoreProvider cGCoreProvider;
        CGRuntimeProvider cGRuntimeProvider3;
        Long longOrNull;
        C197407125i c197407125i2;
        String idStr;
        boolean z;
        CGRuntimeContextProvider cGRuntimeContextProvider3;
        String strLJJJJZI;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null) {
            cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class));
        } else {
            cGRuntimeProvider = null;
        }
        C19758012Bz c19758012Bz2 = this.a;
        if (c19758012Bz2 != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz2.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null && (cloudGameStartParam = cGRuntimeContextProvider.b) != null) {
            StartContainerTimeoutDetector startContainerTimeoutDetector = (StartContainerTimeoutDetector) this.e.getValue();
            if (((C197521129s) startContainerTimeoutDetector.LIZJ.getValue()).LIZ()) {
                QmiHandler.removeCallbacks2(ThreadUtils.LIZ(), startContainerTimeoutDetector.LIZLLL);
                C19758012Bz c19758012Bz3 = startContainerTimeoutDetector.LIZ.a;
                if (c19758012Bz3 != null && (cGRuntimeContextProvider3 = (CGRuntimeContextProvider) c19758012Bz3.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null && (strLJJJJZI = cGRuntimeContextProvider3.LJJJJZI()) != null && CGInstanceManagerV2.LIZJ(strLJJJJZI) != null) {
                    z = false;
                } else {
                    z = true;
                }
                String str = startContainerTimeoutDetector.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleResult result=");
                sb.append(z);
                C197347123a.LIZLLL(str, StringBuilderCache.release(sb));
                if (z) {
                    C197347123a.LIZ(this.b, "detect container launch timeout, unexpected receive onCreate");
                    return;
                }
            }
            if (cGRuntimeProvider != null) {
                Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
                if (roomLIZJ != null) {
                    idStr = roomLIZJ.getIdStr();
                } else {
                    idStr = null;
                }
                if (C197371123y.LIZ(cloudGameStartParam.LJIJ)) {
                    idStr = cloudGameStartParam.LJIILIIL;
                } else {
                    if (idStr != null && idStr.length() != 0) {
                    }
                    CloudGameInternalDataProvider cloudGameInternalDataProvider = new CloudGameInternalDataProvider();
                    CloudGameInternalDataProvider.LJIJJLI(cloudGameInternalDataProvider, cloudGameStartParam, null, null, 6);
                    cGRuntimeProvider.LJJL(CloudGameInternalDataProvider.class, cloudGameInternalDataProvider);
                }
                LiveEnvProvider liveEnvProvider = new LiveEnvProvider();
                liveEnvProvider.LIZIZ(idStr);
                cGRuntimeProvider.LJJL(LiveEnvProvider.class, liveEnvProvider);
                CloudGameInternalDataProvider cloudGameInternalDataProvider2 = new CloudGameInternalDataProvider();
                CloudGameInternalDataProvider.LJIJJLI(cloudGameInternalDataProvider2, cloudGameStartParam, null, null, 6);
                cGRuntimeProvider.LJJL(CloudGameInternalDataProvider.class, cloudGameInternalDataProvider2);
            }
            C19758012Bz c19758012Bz4 = this.a;
            if (c19758012Bz4 != null && (c197407125i2 = (C197407125i) c19758012Bz4.LIZ(Reflection.getOrCreateKotlinClass(C197407125i.class))) != null) {
                c197407125i2.LJJLIIIJLLLLLLLZ(CGCoreMonitor.LaunchStage.CONTAINER_START);
            }
            if (cGRuntimeProvider != null) {
                String str2 = cloudGameStartParam.LJIILIIL;
                if (str2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = 0;
                }
                C19603311g4.LIZLLL();
                int i = cloudGameStartParam.LJIJ;
                boolean zAreEqual = Intrinsics.areEqual(cloudGameStartParam.LJIJJ, "same_style");
                int i2 = cloudGameStartParam.LJIJI;
                String enterMethod = cloudGameStartParam.LJJ;
                GameOrientation gameOrientation = cloudGameStartParam.LJIIL;
                Integer num = cloudGameStartParam.LJJJLL;
                if (num != null) {
                    num.intValue();
                }
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                Intrinsics.checkNotNullParameter(gameOrientation, "gameOrientation");
                cGRuntimeProvider.LJJIJL();
                if (cGRuntimeProvider.LJJJLL() == null) {
                    cGRuntimeProvider.d = new AnonymousClass1262();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("inject roomId = ");
                sb2.append(jLongValue);
                sb2.append(", scene = ");
                sb2.append(i);
                sb2.append(" appId = ");
                sb2.append("");
                C197347123a.LIZJ(StringBuilderCache.release(sb2));
                String str3 = cGRuntimeProvider.b;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("inject roomId = ");
                sb3.append(jLongValue);
                sb3.append(", scene = ");
                sb3.append(i);
                sb3.append(" appId = ");
                sb3.append("");
                C1EWE.LIZIZ(4, str3, StringBuilderCache.release(sb3));
                AnonymousClass1258 anonymousClass1258LJJJLIIL = cGRuntimeProvider.LJJJLIIL();
                if (anonymousClass1258LJJJLIIL != null) {
                    anonymousClass1258LJJJLIIL.LJJIJ = i;
                }
                AnonymousClass1258 anonymousClass1258LJJJLIIL2 = cGRuntimeProvider.LJJJLIIL();
                if (anonymousClass1258LJJJLIIL2 != null) {
                    anonymousClass1258LJJJLIIL2.LJJIJIL = zAreEqual;
                }
                AnonymousClass1258 anonymousClass1258LJJJLIIL3 = cGRuntimeProvider.LJJJLIIL();
                if (anonymousClass1258LJJJLIIL3 != null) {
                    anonymousClass1258LJJJLIIL3.LJJIJIIJI = i2;
                }
                AnonymousClass1258 anonymousClass1258LJJJLIIL4 = cGRuntimeProvider.LJJJLIIL();
                if (anonymousClass1258LJJJLIIL4 != null) {
                    anonymousClass1258LJJJLIIL4.LJJJ = enterMethod;
                }
                C19758012Bz c19758012Bz5 = cGRuntimeProvider.a;
                if (c19758012Bz5 != null && (c123y = (C123Y) c19758012Bz5.LIZ(Reflection.getOrCreateKotlinClass(C12AF.class))) != null) {
                    C19758012Bz c19758012Bz6 = c123y.a;
                    if (c19758012Bz6 != null && (cGRuntimeProvider3 = (CGRuntimeProvider) c19758012Bz6.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null) {
                        anonymousClass1258LJJIJL = cGRuntimeProvider3.LJJIJL();
                    } else {
                        anonymousClass1258LJJIJL = null;
                    }
                    C19758012Bz c19758012Bz7 = c123y.a;
                    if (c19758012Bz7 != null) {
                        cGRuntimeProvider2 = (CGRuntimeProvider) c19758012Bz7.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class));
                    } else {
                        cGRuntimeProvider2 = null;
                    }
                    C19758012Bz c19758012Bz8 = c123y.a;
                    if (c19758012Bz8 != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz8.LIZIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null) {
                        iXPlayApiForLive = cGCoreProvider.c;
                    } else {
                        iXPlayApiForLive = null;
                    }
                    C19758012Bz c19758012Bz9 = c123y.a;
                    if (c19758012Bz9 != null && (interfaceC197466127p2 = c19758012Bz9.LIZ) != null) {
                        context = interfaceC197466127p2.getContext();
                    } else {
                        context = null;
                    }
                    if (!(context instanceof Activity)) {
                        context = null;
                    }
                    C19758012Bz c19758012Bz10 = c123y.a;
                    if (c19758012Bz10 != null && (interfaceC197466127p = c19758012Bz10.LIZ) != null) {
                        container = interfaceC197466127p.getContainer();
                    } else {
                        container = null;
                    }
                    if (context != null && container != null) {
                        if (anonymousClass1258LJJIJL != null) {
                            CloudGameFloatViewHelper cloudGameFloatViewHelper = anonymousClass1258LJJIJL.LIZJ;
                            if (cloudGameFloatViewHelper != null) {
                                cloudGameFloatViewHelper.LJIIJJI(cGRuntimeProvider2, container, gameOrientation);
                            }
                            CloudGameFloatViewHelper cloudGameFloatViewHelper2 = anonymousClass1258LJJIJL.LIZJ;
                            if (cloudGameFloatViewHelper2 != null) {
                                cloudGameFloatViewHelper2.f = new C129J() { // from class: X.127l
                                    @Override // X.C129J
                                    public final List<IXPlayApiForLive.IResolutionInfo> LIZ() {
                                        List<IXPlayApiForLive.IResolutionInfo> supportResolutionInfos;
                                        IXPlayApiForLive iXPlayApiForLive2 = iXPlayApiForLive;
                                        if (iXPlayApiForLive2 == null || (supportResolutionInfos = iXPlayApiForLive2.getSupportResolutionInfos()) == null) {
                                            return CollectionsKt__CollectionsKt.emptyList();
                                        }
                                        return supportResolutionInfos;
                                    }
                                };
                            }
                        }
                    } else {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("initFloatView fail ");
                        sb4.append(context);
                        sb4.append(' ');
                        sb4.append(container);
                        C197347123a.LIZJ(StringBuilderCache.release(sb4));
                    }
                }
            }
            C19758012Bz c19758012Bz11 = this.a;
            if (c19758012Bz11 != null && (cGRuntimeContextProvider2 = (CGRuntimeContextProvider) c19758012Bz11.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null && (c124vLJJJLIIL = cGRuntimeContextProvider2.LJJJLIIL()) != null) {
                C19758012Bz c19758012Bz12 = this.a;
                if (c19758012Bz12 != null) {
                    c124w = (C124W) c19758012Bz12.LIZIZ(Reflection.getOrCreateKotlinClass(C124W.class));
                } else {
                    c124w = null;
                }
                C19758012Bz c19758012Bz13 = this.a;
                if (c19758012Bz13 != null) {
                    c197407125i = (C197407125i) c19758012Bz13.LIZIZ(Reflection.getOrCreateKotlinClass(C197407125i.class));
                } else {
                    c197407125i = null;
                }
                c124vLJJJLIIL.LIZIZ.put("cg_tracker_report_listener", new IGameCloudGameStatusListener(c124w, c197407125i) { // from class: X.127i
                    public final C124W LIZ;
                    public final C197407125i LIZIZ;

                    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameCloudGameStatusListener
                    public final void LIZ() {
                    }

                    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameCloudGameStatusListener
                    public final void onGameHide() {
                        IGameCloudGameStatusListener.DefaultImpls.onGameHide(this);
                    }

                    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameCloudGameStatusListener
                    public final void onGameOpenSuc() {
                        IGameCloudGameStatusListener.DefaultImpls.onGameOpenSuc(this);
                    }

                    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameCloudGameStatusListener
                    public final void onGameShow() {
                        IGameCloudGameStatusListener.DefaultImpls.onGameShow(this);
                    }

                    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameCloudGameStatusListener
                    public final void onGameOpenFail(CloudGameCloseReason reason) {
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        C124W c124w2 = this.LIZ;
                        if (c124w2 != null) {
                            c124w2.LJJLJ(reason);
                        }
                    }

                    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameCloudGameStatusListener
                    public final void onGameClose(CloudGameCloseReason reason) throws JSONException {
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        C197407125i c197407125i3 = this.LIZIZ;
                        if (c197407125i3 != null) {
                            c197407125i3.LJJLIIIIJ(reason.getFrom());
                        }
                        C124W c124w2 = this.LIZ;
                        if (c124w2 != null) {
                            c124w2.LJJLJ(reason);
                        }
                    }

                    {
                        this.LIZ = c124w;
                        this.LIZIZ = c197407125i;
                    }
                });
            }
            if (cGRuntimeProvider != null) {
                Intrinsics.checkNotNull(cGRuntimeProvider, "null cannot be cast to non-null type com.bytedance.gamecp.cloudgame_impl.providerv2.base.BaseCGRuntimeLifecycleProvider");
                C124W c124wLIZ = AnonymousClass1255.LIZ(cGRuntimeProvider);
                if (c124wLIZ != null) {
                    c124wLIZ.f.LJFF();
                }
                AnonymousClass1258 anonymousClass1258LJJJLIIL5 = cGRuntimeProvider.LJJJLIIL();
                if (anonymousClass1258LJJJLIIL5 != null && (cloudGameFeedbackHelper = anonymousClass1258LJJJLIIL5.LJIJI) != null) {
                    cloudGameFeedbackHelper.f7534m = 0L;
                    cloudGameFeedbackHelper.n = 0L;
                    cloudGameFeedbackHelper.o = false;
                    cloudGameFeedbackHelper.q = false;
                    cloudGameFeedbackHelper.s = false;
                    cloudGameFeedbackHelper.f7535t = 0;
                    cloudGameFeedbackHelper.u = false;
                    cloudGameFeedbackHelper.w.clear();
                    cloudGameFeedbackHelper.v.clear();
                    cloudGameFeedbackHelper.n = System.currentTimeMillis();
                }
                AnonymousClass1258 anonymousClass1258LJJJLIIL6 = cGRuntimeProvider.LJJJLIIL();
                if (anonymousClass1258LJJJLIIL6 != null && (gamePackageScriptHelper = anonymousClass1258LJJJLIIL6.LJIIL) != null) {
                    String gameId = cloudGameStartParam.LIZLLL;
                    Intrinsics.checkNotNullParameter(gameId, "gameId");
                    gamePackageScriptHelper.LJIIJ(gameId);
                }
                AnonymousClass1258 anonymousClass1258LJJJLIIL7 = cGRuntimeProvider.LJJJLIIL();
                if (anonymousClass1258LJJJLIIL7 != null && (cloudGameHybridHelper = anonymousClass1258LJJJLIIL7.LJIILJJIL) != null) {
                    cloudGameHybridHelper.d.LJFF("cg.onGameInstanceLifeCycle", CGXplayLifeCycle.CREATE.getValue(), null, false);
                }
                cGRuntimeProvider.LJJJZ(cloudGameStartParam, false);
                C19758012Bz c19758012Bz14 = cGRuntimeProvider.a;
                if (c19758012Bz14 != null && (cGLoadingProvider = (CGLoadingProvider) c19758012Bz14.LIZ(Reflection.getOrCreateKotlinClass(CGLoadingProvider.class))) != null) {
                    cGLoadingProvider.LJJJLZIJ(new ALambdaS564S0200000_39(cGRuntimeProvider, cloudGameStartParam, 76));
                }
            }
        }
    }

    public final void LJJJLL(CGXPlayWrapperListener cGXPlayWrapperListener, Activity activity) {
        FragmentActivity fragmentActivity;
        C19758012Bz c19758012Bz;
        CGRuntimeContextProvider cGRuntimeContextProvider;
        CloudGameStartParam cloudGameStartParam;
        IXPlayApiForLive iXPlayApiForLive;
        InterfaceC197466127p interfaceC197466127p;
        Context context = activity;
        if (context == null) {
            C19758012Bz c19758012Bz2 = this.a;
            if (c19758012Bz2 != null && (interfaceC197466127p = c19758012Bz2.LIZ) != null) {
                context = interfaceC197466127p.getContext();
            } else {
                context = null;
            }
        }
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (c19758012Bz = this.a) != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null && (cloudGameStartParam = cGRuntimeContextProvider.b) != null && (iXPlayApiForLive = this.c) != null) {
            iXPlayApiForLive.initCloudGameBusiness(fragmentActivity, cloudGameStartParam.LIZIZ, cloudGameStartParam.LIZJ, cloudGameStartParam.LJIIL.getType(), cloudGameStartParam.LIZLLL, cloudGameStartParam.LJIIIZ, cGXPlayWrapperListener);
        }
    }

    public final void LJJJJZI(CloudGameCloseReason reason, boolean z) {
        AnonymousClass1258 anonymousClass1258LJJIJL;
        InterfaceC197466127p interfaceC197466127p;
        CGRuntimeProviderDispatcher cGRuntimeProviderDispatcher;
        C129P c129p;
        CGRuntimeContextProvider cGRuntimeContextProvider;
        C124V c124vLJJJLIIL;
        IXPlayApiForLive iXPlayApiForLive;
        DownloadProvider downloadProviderLIZ;
        CGCoreProvider cGCoreProvider;
        C19758012Bz c19758012Bz;
        CGRuntimeContextProvider cGRuntimeContextProvider2;
        C124V c124vLJJJLIIL2;
        CGRuntimeProvider cGRuntimeProvider;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (z) {
            this.d = true;
        }
        C19758012Bz c19758012Bz2 = this.a;
        if (c19758012Bz2 != null) {
            c19758012Bz2.LIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class));
        }
        C19758012Bz c19758012Bz3 = this.a;
        if (c19758012Bz3 != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz3.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null) {
            anonymousClass1258LJJIJL = cGRuntimeProvider.LJJIJL();
        } else {
            anonymousClass1258LJJIJL = null;
        }
        C19758012Bz c19758012Bz4 = this.a;
        if (c19758012Bz4 != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz4.LIZIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null && cGCoreProvider.LJJLI() && (c19758012Bz = this.a) != null && (cGRuntimeContextProvider2 = (CGRuntimeContextProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null && (c124vLJJJLIIL2 = cGRuntimeContextProvider2.LJJJLIIL()) != null) {
            if (reason.isOpenGameFail()) {
                Collection<IGameCloudGameStatusListener> collectionValues = c124vLJJJLIIL2.LIZIZ.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                Iterator<T> it = collectionValues.iterator();
                while (it.hasNext()) {
                    ((IGameCloudGameStatusListener) it.next()).onGameOpenFail(reason);
                }
            } else {
                Collection<IGameCloudGameStatusListener> collectionValues2 = c124vLJJJLIIL2.LIZIZ.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
                Iterator<T> it2 = collectionValues2.iterator();
                while (it2.hasNext()) {
                    ((IGameCloudGameStatusListener) it2.next()).onGameClose(reason);
                }
            }
            c124vLJJJLIIL2.LIZIZ.clear();
            c124vLJJJLIIL2.LIZJ(LiveCloudGameState.GAME_CLOSE);
        }
        if (anonymousClass1258LJJIJL != null && (downloadProviderLIZ = anonymousClass1258LJJIJL.LIZ()) != null) {
            downloadProviderLIZ.LJJJJZI();
        }
        if (LJJLIIIJ() && (iXPlayApiForLive = this.c) != null) {
            iXPlayApiForLive.stop(true);
        }
        C19758012Bz c19758012Bz5 = this.a;
        if (c19758012Bz5 != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz5.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null && (c124vLJJJLIIL = cGRuntimeContextProvider.LJJJLIIL()) != null) {
            c124vLJJJLIIL.LIZIZ.clear();
        }
        String str = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("closeGame reason: ");
        sb.append(reason.getStatus());
        sb.append(' ');
        sb.append(reason.getFrom());
        sb.append(' ');
        sb.append(reason.isOpenGameFail());
        sb.append(' ');
        sb.append(reason.getFailMsg());
        C197347123a.LIZLLL(str, StringBuilderCache.release(sb));
        C19758012Bz c19758012Bz6 = this.a;
        if (c19758012Bz6 != null && (cGRuntimeProviderDispatcher = c19758012Bz6.LIZJ) != null && (c129p = (C129P) cGRuntimeProviderDispatcher.LIZJ.getValue()) != null) {
            c129p.onGameClose(reason);
        }
        C19758012Bz c19758012Bz7 = this.a;
        if (c19758012Bz7 != null && (interfaceC197466127p = c19758012Bz7.LIZ) != null) {
            interfaceC197466127p.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32, types: [X.1266] */
    public final void LJJL(Context context, boolean z, int i, int i2, CGXPlayWrapperListener cGXPlayWrapperListener, boolean z2) {
        CGRuntimeContextProvider cGRuntimeContextProvider;
        CloudGameStartParam cloudGameStartParam;
        CloudGameInternalDataProvider cloudGameInternalDataProvider;
        CloudGameInternalDataProvider cloudGameInternalDataProvider2;
        CGRuntimeProviderDispatcher cGRuntimeProviderDispatcher;
        InterfaceC197468127r interfaceC197468127rLIZIZ;
        HashMap map;
        AnonymousClass1266 anonymousClass1266;
        C197408125j c197408125j;
        final XplayDebugComponent xplayDebugComponent;
        C197326122f c197326122f;
        Intrinsics.checkNotNullParameter(context, "context");
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null && (cloudGameStartParam = cGRuntimeContextProvider.b) != null) {
            String curUserId = HostProxy.getHostService().getUserService().getCurUserId();
            String deviceId = HostProxy.getHostService().getHostContext().getDeviceId();
            C124W c124wLIZ = C197349123c.LIZ(cloudGameStartParam.LIZLLL);
            if (c124wLIZ != null) {
                cloudGameInternalDataProvider = c124wLIZ.d;
            } else {
                cloudGameInternalDataProvider = null;
            }
            CloudGameLaunchCommon.LIZLLL(context, cloudGameInternalDataProvider, cloudGameStartParam);
            C124W c124wLIZ2 = C197349123c.LIZ(cloudGameStartParam.LIZLLL);
            if (c124wLIZ2 != null) {
                cloudGameInternalDataProvider2 = c124wLIZ2.d;
            } else {
                cloudGameInternalDataProvider2 = null;
            }
            CloudGameLaunchCommon.LJ(cloudGameStartParam, cloudGameInternalDataProvider2, z2);
            IXPlayApiForLive iXPlayApiForLive = this.c;
            if (iXPlayApiForLive != null) {
                cloudGameStartParam.LJIIL.getType();
                String gameId = cloudGameStartParam.LIZLLL;
                String str = cloudGameStartParam.LJI;
                Map<String, Object> map2 = cloudGameStartParam.LJIIIIZZ;
                Map<String, String> map3 = cloudGameStartParam.LJIIIZ;
                Map<String, Object> map4 = cloudGameStartParam.LJII;
                String str2 = cloudGameStartParam.LJJII;
                String str3 = cloudGameStartParam.LJIIJ;
                Intrinsics.checkNotNullParameter(gameId, "gameId");
                IFeatureService iFeatureService = FeatureHelper.h;
                RtcConfigure rtcConfigure = (RtcConfigure) C197424125z.LIZJ(gameId, "xplay_game_render_config", RtcConfigure.class, null);
                if (rtcConfigure == null) {
                    rtcConfigure = new RtcConfigure(false, false, false, false, false, false);
                }
                if (CloudGameLaunchCommon.LJII(z)) {
                    rtcConfigure = new RtcConfigure(true, true, true, false, rtcConfigure.LIZIZ(), rtcConfigure.LIZJ());
                }
                C124W c124wLIZ3 = C197349123c.LIZ(gameId);
                int i3 = 0;
                if (c124wLIZ3 != null) {
                    C197376124d c197376124d = c124wLIZ3.o;
                    c197376124d.getClass();
                    c197376124d.LIZ.LJL("livesdk_cg_xplay_render_stats", MapsKt__MapsKt.mapOf(TuplesKt.to("external_renderer", C197376124d.LIZJ(rtcConfigure.LIZIZ())), TuplesKt.to("pure_detect", C197376124d.LIZJ(rtcConfigure.LIZJ())), TuplesKt.to("enable_video_frame", C197376124d.LIZJ(rtcConfigure.LJ())), TuplesKt.to("enable_audio_frame", C197376124d.LIZJ(rtcConfigure.LIZ())), TuplesKt.to("mute_audio_play_back", C197376124d.LIZJ(rtcConfigure.LJFF())), TuplesKt.to("enable_rtc_multi", C197376124d.LIZJ(rtcConfigure.LIZLLL()))));
                }
                C19758012Bz c19758012Bz2 = this.a;
                if (c19758012Bz2 != null && (c197326122f = (C197326122f) c19758012Bz2.LIZIZ(Reflection.getOrCreateKotlinClass(C197326122f.class))) != null) {
                    map = new HashMap();
                    map.put("LOCATION", 0);
                    if (c197326122f.LJJJJZI("android.permission.CAMERA") == 1) {
                        i3 = 1;
                    }
                    map.put("CAMERA", Integer.valueOf(i3));
                } else {
                    map = new HashMap();
                }
                C19758012Bz c19758012Bz3 = this.a;
                if (c19758012Bz3 != null && (c197408125j = (C197408125j) c19758012Bz3.LIZIZ(Reflection.getOrCreateKotlinClass(C197408125j.class))) != null && (xplayDebugComponent = c197408125j.b) != null) {
                    final String gameId2 = cloudGameStartParam.LIZLLL;
                    Intrinsics.checkNotNullParameter(gameId2, "gameId");
                    if (!C197406125h.q) {
                        anonymousClass1266 = null;
                    } else {
                        anonymousClass1266 = new C0CXY() { // from class: X.1266
                            @Override // X.C0CXY
                            public final Map<String, Object> getInitDebugInfo() {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                C197484128h c197484128hLIZJ = xplayDebugComponent.LIZJ();
                                String str4 = gameId2;
                                c197484128hLIZJ.getClass();
                                AnonymousClass1275 anonymousClass1275LIZ = C197484128h.LIZ(str4);
                                Object value = xplayDebugComponent.LIZJ.getValue();
                                String str5 = gameId2;
                                value.getClass();
                                C0CVL c0cvlLIZ = C197485128i.LIZ(str5);
                                Integer num = anonymousClass1275LIZ.LIZ;
                                if (num != null) {
                                    XplayDebugComponent xplayDebugComponent2 = xplayDebugComponent;
                                    int iIntValue = num.intValue();
                                    xplayDebugComponent2.LIZLLL = Integer.valueOf(iIntValue);
                                    linkedHashMap.put("debug_expect_kbps", String.valueOf(iIntValue));
                                }
                                Integer num2 = anonymousClass1275LIZ.LIZIZ;
                                if (num2 != null) {
                                    XplayDebugComponent xplayDebugComponent3 = xplayDebugComponent;
                                    int iIntValue2 = num2.intValue();
                                    xplayDebugComponent3.getClass();
                                    linkedHashMap.put("debug_expect_fps", String.valueOf(iIntValue2));
                                }
                                String str6 = anonymousClass1275LIZ.LIZJ;
                                if (str6 != null) {
                                    linkedHashMap.put("debug_expect_resolution", str6);
                                }
                                Integer num3 = c0cvlLIZ.LIZ;
                                if (num3 != null) {
                                    linkedHashMap.put("debug_supplier_sdk_type", String.valueOf(num3.intValue()));
                                }
                                return linkedHashMap;
                            }
                        };
                    }
                } else {
                    anonymousClass1266 = null;
                }
                iXPlayApiForLive.LJIIL(gameId, str, curUserId, deviceId, i, i2, map2, map3, map4, str2, str3, rtcConfigure, map, anonymousClass1266, cGXPlayWrapperListener);
            }
            C19758012Bz c19758012Bz4 = this.a;
            if (c19758012Bz4 != null && (cGRuntimeProviderDispatcher = c19758012Bz4.LIZJ) != null && (interfaceC197468127rLIZIZ = cGRuntimeProviderDispatcher.LIZIZ()) != null) {
                interfaceC197468127rLIZIZ.LJJIJIIJIL();
            }
            if (CGBootConfigProvider.d.getValue().booleanValue() && !CGBootConfigProvider.c) {
                CGBootConfigProvider.c = true;
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new CGBootConfigProvider$Companion$preMappingBootModel$1(null), 2, null);
            }
        }
    }
}
