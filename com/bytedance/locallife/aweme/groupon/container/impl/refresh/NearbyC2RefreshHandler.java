package com.bytedance.locallife.aweme.groupon.container.impl.refresh;

import X.AnonymousClass0185;
import X.C441201gt;
import X.C972280bId;
import X.C972340bIj;
import X.C972350bIk;
import X.C972400bIp;
import X.C972830bJW;
import X.C973600bKl;
import X.C975920bOV;
import X.C976990bQE;
import X.C988960bjX;
import X.InterfaceC972330bIi;
import X.InterfaceC972510bJ0;
import X.InterfaceC973700bKv;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.C2FullLinkFmpComponent;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes17.dex */
public final class NearbyC2RefreshHandler implements InterfaceC972510bJ0 {
    public final NearbyPageType LIZ;
    public final NearbyC2DialogHelper LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final List<RefreshHandler<?, ?>> LJ;
    public final CopyOnWriteArrayList<InterfaceC973700bKv> LJFF;

    @Override // X.InterfaceC975580bNx
    public final List<InterfaceC973700bKv> LJ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC975580bNx
    public final void LIZ(C972340bIj<?, ?> refreshConfig) {
        Intrinsics.checkNotNullParameter(refreshConfig, "refreshConfig");
    }

    @Override // X.InterfaceC975580bNx
    public final void LIZIZ(InterfaceC973700bKv listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LJFF.contains(listener)) {
            this.LJFF.remove(listener);
        }
    }

    @Override // X.InterfaceC975580bNx
    public final void LJI(C972350bIk<?, ?> refreshConfig) {
        Intrinsics.checkNotNullParameter(refreshConfig, "refreshConfig");
        ((ArrayList) this.LJ).add(new RefreshHandler(refreshConfig, this.LIZ));
    }

    @Override // X.InterfaceC975580bNx
    public final void LJIIIIZZ(InterfaceC973700bKv listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.LJFF.contains(listener)) {
            this.LJFF.add(listener);
        }
    }

    public static final class RefreshHandler<Data extends InterfaceC972330bIi, ReqParams> {
        public final C972350bIk<Data, ReqParams> LIZ;
        public final String LIZIZ;
        public final NearbyPageType LIZJ;
        public final Lazy LIZLLL;
        public final CoroutineScope LJ;
        public final TransmitHandler LJFF;
        public final AtomicBoolean LJI;
        public volatile C973600bKl LJII;
        public final Set<RefreshScene> LJIIIIZZ;
        public final Map<RefreshScene, Data> LJIIIZ;

        public RefreshHandler() {
            throw null;
        }

        public final boolean LIZ(C973600bKl c973600bKl) {
            RefreshType refreshType;
            RefreshType refreshType2;
            RefreshType refreshType3;
            RefreshType refreshType4;
            if (C975920bOV.LIZIZ(this.LIZJ)) {
                RefreshType refreshType5 = null;
                if (c973600bKl != null) {
                    refreshType = c973600bKl.LIZIZ;
                } else {
                    refreshType = null;
                }
                if (refreshType != RefreshType.CLICK_FEED_TAB) {
                    if (c973600bKl != null) {
                        refreshType2 = c973600bKl.LIZIZ;
                    } else {
                        refreshType2 = null;
                    }
                    if (refreshType2 != RefreshType.PULL_DOWN) {
                        if (c973600bKl != null) {
                            refreshType3 = c973600bKl.LIZIZ;
                        } else {
                            refreshType3 = null;
                        }
                        if (refreshType3 != RefreshType.CLICK_BOTTOM_NAV) {
                            if (c973600bKl != null) {
                                refreshType4 = c973600bKl.LIZIZ;
                            } else {
                                refreshType4 = null;
                            }
                            if (refreshType4 != RefreshType.LOAD_MORE) {
                                if (c973600bKl != null) {
                                    refreshType5 = c973600bKl.LIZIZ;
                                }
                                if (refreshType5 == RefreshType.FEED_CACHE_AFTER) {
                                    return true;
                                }
                                return false;
                            }
                            return true;
                        }
                        return true;
                    }
                    return true;
                }
                return true;
            }
            return false;
        }

        public final boolean LIZJ(InterfaceC972330bIi interfaceC972330bIi) {
            C972830bJW<C2FullLinkFmpComponent> c972830bJW = C2FullLinkFmpComponent.LJLJL;
            C2FullLinkFmpComponent c2FullLinkFmpComponentLIZIZ = C976990bQE.LIZIZ(this.LIZJ);
            if (c2FullLinkFmpComponentLIZIZ == null) {
                return false;
            }
            if (interfaceC972330bIi instanceof C988960bjX) {
                if (c2FullLinkFmpComponentLIZIZ.LJJIJL <= 0 || c2FullLinkFmpComponentLIZIZ.LJJLIIIIJ) {
                    return true;
                }
                C441201gt.LIZ("render_priority_boost_result", "0", "0");
                return false;
            }
            if (!(interfaceC972330bIi instanceof NearbyC2FeedData)) {
                return false;
            }
            if (c2FullLinkFmpComponentLIZIZ.LJJIL <= 0 || c2FullLinkFmpComponentLIZIZ.LJJLIIIJ) {
                return true;
            }
            C441201gt.LIZ("render_priority_boost_result", "0", ProfileManager.VERSION);
            return false;
        }

        public RefreshHandler(C972350bIk c972350bIk, NearbyPageType pageType) {
            String tag = c972350bIk.LIZ;
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(pageType, "pageType");
            this.LIZ = c972350bIk;
            this.LIZIZ = tag;
            this.LIZJ = pageType;
            Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(35));
            this.LIZLLL = lazy;
            this.LJ = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus((CoroutineContext) lazy.getValue()));
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "NearbyC2RefreshHandler$RefreshHandler_<init>_mainHandler");
            this.LJFF = transmitHandler;
            this.LJI = new AtomicBoolean(false);
            new SparseArray();
            this.LJIIIIZZ = new CopyOnWriteArraySet();
            this.LJIIIZ = new EnumMap(RefreshScene.class);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x0173  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZIZ(X.C973600bKl r16, kotlin.coroutines.Continuation<? super X.C972310bIg> r17) {
            /*
                Method dump skipped, instructions count: 386
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.refresh.NearbyC2RefreshHandler.RefreshHandler.LIZIZ(X.0bKl, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC972510bJ0
    public final void LJII(C972400bIp event) {
        Intrinsics.checkNotNullParameter(event, "event");
        for (RefreshHandler<?, ?> refreshHandler : this.LJ) {
            refreshHandler.getClass();
            C972350bIk<Data, ?> c972350bIk = refreshHandler.LIZ;
            RefreshScene scene = event.LIZ;
            c972350bIk.getClass();
            Intrinsics.checkNotNullParameter(scene, "scene");
            if (!c972350bIk.LIZLLL.contains(scene)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("NearbyC2 ; NearbyC2RefreshHandler ;  - ");
                sb.append(refreshHandler.LIZIZ);
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onTriggerScene not support: ");
                sb2.append(event);
                CrashlyticsWrapper.log(strRelease, StringBuilderCache.release(sb2));
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("NearbyC2 ; NearbyC2RefreshHandler ;  - ");
                sb3.append(refreshHandler.LIZIZ);
                String strRelease2 = StringBuilderCache.release(sb3);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("onTriggerScene : ");
                sb4.append(event);
                CrashlyticsWrapper.log(strRelease2, StringBuilderCache.release(sb4));
                if (event.LIZIZ) {
                    ((CopyOnWriteArraySet) refreshHandler.LJIIIIZZ).add(event.LIZ);
                } else {
                    ((CopyOnWriteArraySet) refreshHandler.LJIIIIZZ).remove(event.LIZ);
                }
                if (event.LIZIZ) {
                    InterfaceC972330bIi interfaceC972330bIi = (InterfaceC972330bIi) ((EnumMap) refreshHandler.LJIIIZ).get(event.LIZ);
                    if (interfaceC972330bIi != null) {
                        ((EnumMap) refreshHandler.LJIIIZ).remove(event.LIZ);
                        refreshHandler.LIZ.LIZIZ.LJLJL(interfaceC972330bIi);
                    }
                    C973600bKl c973600bKl = refreshHandler.LJII;
                    if (c973600bKl != null && c973600bKl.LIZ == event.LIZ && 1 != 0) {
                        refreshHandler.LJII = null;
                        BuildersKt__Builders_commonKt.launch$default(refreshHandler.LJ, null, null, new NearbyC2RefreshHandler$RefreshHandler$onTriggerScene$3$1(refreshHandler, c973600bKl, null), 3, null);
                    }
                }
            }
        }
    }

    public NearbyC2RefreshHandler(NearbyPageType pageType, NearbyC2DialogHelper nearbyC2DialogHelper) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZIZ = nearbyC2DialogHelper;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(36));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 28));
        this.LJ = new ArrayList();
        this.LJFF = new CopyOnWriteArrayList<>();
    }

    @Override // X.InterfaceC972510bJ0
    public final void LIZJ(C973600bKl event, C972280bId c972280bId, Function1<? super Boolean, Unit> function1) {
        RefreshType refreshType;
        NearbyC2DialogHelper nearbyC2DialogHelper;
        Intrinsics.checkNotNullParameter(event, "event");
        if (AnonymousClass0185.LIZ && (((refreshType = event.LIZIZ) == RefreshType.INIT || refreshType == RefreshType.REFRESH_FULL_AND_DUAL || refreshType == RefreshType.PULL_DOWN || refreshType == RefreshType.CLICK_BOTTOM_NAV || refreshType == RefreshType.UNDERTAKE_AUTO_REFRESH || refreshType == RefreshType.CROSS_ENTRANCE_REFRESH_FULLY) && (nearbyC2DialogHelper = this.LIZIZ) != null)) {
            nearbyC2DialogHelper.LJIIIIZZ();
        }
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.LIZLLL.getValue(), null, null, new NearbyC2RefreshHandler$refresh$1(event, this, c972280bId, function1, null), 3, null);
    }
}
