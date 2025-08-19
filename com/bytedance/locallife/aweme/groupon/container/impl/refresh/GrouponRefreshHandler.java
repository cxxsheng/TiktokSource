package com.bytedance.locallife.aweme.groupon.container.impl.refresh;

import X.C972310bIg;
import X.C972340bIj;
import X.C972460bIv;
import X.C973600bKl;
import X.InterfaceC972330bIi;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.EnumMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes17.dex */
public final class GrouponRefreshHandler<Data extends InterfaceC972330bIi, ReqParams> {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final C972340bIj<Data, ReqParams> LIZ;
    public final String LIZIZ;
    public final NearbyPageType LIZJ;
    public final Lazy LIZLLL;
    public final CoroutineScope LJ;
    public final AtomicBoolean LJFF;
    public volatile C973600bKl LJI;
    public final Set<RefreshScene> LJII;
    public final Map<RefreshScene, Data> LJIIIIZZ;

    public GrouponRefreshHandler() {
        throw null;
    }

    public GrouponRefreshHandler(C972340bIj c972340bIj, NearbyPageType pageType) {
        String tag = c972340bIj.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = c972340bIj;
        this.LIZIZ = tag;
        this.LIZJ = pageType;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(34));
        this.LIZLLL = lazy;
        this.LJ = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus((CoroutineContext) lazy.getValue()));
        this.LJFF = new AtomicBoolean(false);
        this.LJII = new CopyOnWriteArraySet();
        this.LJIIIIZZ = new EnumMap(RefreshScene.class);
    }

    public final Object LIZIZ(C973600bKl event, C972460bIv c972460bIv, Continuation<? super C972310bIg> continuation) {
        boolean z;
        if (c972460bIv != null) {
            C972460bIv.LIZ(c972460bIv, "realRefresh");
        }
        Intrinsics.checkNotNullParameter(event, "event");
        C972340bIj<Data, ReqParams> c972340bIj = this.LIZ;
        c972340bIj.getClass();
        if (c972340bIj.LIZLLL.contains(event.LIZ) && c972340bIj.LJ.contains(event.LIZIZ)) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = this.LJFF.get();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrouponRefreshHandler - ");
        sb.append(this.LIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("canRefresh ; isSupportEvent : ");
        sb2.append(z);
        sb2.append(" ; isRefreshing : ");
        sb2.append(z2);
        CrashlyticsWrapper.log(strRelease, StringBuilderCache.release(sb2));
        if (z && (!z2 || event.LIZIZ.notRefreshCheck(this.LIZJ))) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("GrouponRefreshHandler - ");
            sb3.append(this.LIZIZ);
            String strRelease2 = StringBuilderCache.release(sb3);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("refresh : ");
            sb4.append(event);
            CrashlyticsWrapper.log(strRelease2, StringBuilderCache.release(sb4));
            RefreshScene refreshScene = event.LIZ;
            if (refreshScene == RefreshScene.NOW) {
                return LIZ(event, c972460bIv, continuation);
            }
            if (((CopyOnWriteArraySet) this.LJII).contains(refreshScene)) {
                this.LJI = null;
                return LIZ(event, c972460bIv, continuation);
            }
            this.LJI = event;
            return new C972310bIg(this.LIZIZ, null);
        }
        return new C972310bIg(this.LIZIZ, Boxing.boxBoolean(true));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C973600bKl r10, X.C972460bIv r11, kotlin.coroutines.Continuation<? super X.C972310bIg> r12) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.refresh.GrouponRefreshHandler.LIZ(X.0bKl, X.0bIv, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
