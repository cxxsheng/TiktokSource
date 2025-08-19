package com.bytedance.locallife.aweme.groupon.container.impl.refresh;

import X.C370490EXs;
import X.C972280bId;
import X.C972340bIj;
import X.C972350bIk;
import X.C972400bIp;
import X.C972410bIq;
import X.C972460bIv;
import X.C973600bKl;
import X.InterfaceC972330bIi;
import X.InterfaceC972490bIy;
import X.InterfaceC973680bKt;
import X.InterfaceC973700bKv;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.locallife.aweme.groupon.basic.utils.log.GrouponLog;
import com.bytedance.locallife.aweme.groupon.basic.utils.log.GrouponTag;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.interceptors.HideComponentsInterceptor;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.interceptors.HomePagePrefetchInterceptor;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.interceptors.LoadingRefreshAnimInterceptor;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.interceptors.NetWorkAvailableInterceptor;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.interceptors.Scroll2TopInterceptor;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.interceptors.ShowToastInterceptor;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.interceptors.StartRefreshInterceptor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes17.dex */
public final class GrouponRefreshEngine implements InterfaceC972490bIy {
    public final NearbyPageType LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public FragmentActivity LIZLLL;
    public final List<GrouponRefreshHandler<?, ?>> LJ;
    public final CopyOnWriteArrayList<InterfaceC973700bKv> LJFF;

    @Override // X.InterfaceC975580bNx
    public final List<InterfaceC973700bKv> LJ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC975580bNx
    public final void LJI(C972350bIk<?, ?> refreshConfig) {
        Intrinsics.checkNotNullParameter(refreshConfig, "refreshConfig");
    }

    @Override // X.InterfaceC975580bNx
    public final void LIZIZ(InterfaceC973700bKv listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJFF.remove(listener);
    }

    @Override // X.InterfaceC975580bNx
    public final void LJIIIIZZ(InterfaceC973700bKv listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJFF.add(listener);
    }

    @Override // X.InterfaceC975580bNx
    public final void LIZ(C972340bIj<?, ?> refreshConfig) {
        Intrinsics.checkNotNullParameter(refreshConfig, "refreshConfig");
        ((ArrayList) this.LJ).add(new GrouponRefreshHandler(refreshConfig, this.LIZ));
    }

    public GrouponRefreshEngine(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(98));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 119));
        this.LJ = new ArrayList();
        this.LJFF = new CopyOnWriteArrayList<>();
    }

    @Override // X.InterfaceC972490bIy
    public final void LJFF(C972400bIp event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator it = ((ArrayList) this.LJ).iterator();
        while (it.hasNext()) {
            GrouponRefreshHandler grouponRefreshHandler = (GrouponRefreshHandler) it.next();
            grouponRefreshHandler.getClass();
            C972340bIj<Data, ReqParams> c972340bIj = grouponRefreshHandler.LIZ;
            RefreshScene scene = event.LIZ;
            c972340bIj.getClass();
            Intrinsics.checkNotNullParameter(scene, "scene");
            if (!c972340bIj.LIZLLL.contains(scene)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GrouponRefreshHandler - ");
                sb.append(grouponRefreshHandler.LIZIZ);
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onTriggerScene not support: ");
                sb2.append(event);
                CrashlyticsWrapper.log(strRelease, StringBuilderCache.release(sb2));
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("GrouponRefreshHandler - ");
                sb3.append(grouponRefreshHandler.LIZIZ);
                String strRelease2 = StringBuilderCache.release(sb3);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("onTriggerScene : ");
                sb4.append(event);
                CrashlyticsWrapper.log(strRelease2, StringBuilderCache.release(sb4));
                if (event.LIZIZ) {
                    ((CopyOnWriteArraySet) grouponRefreshHandler.LJII).add(event.LIZ);
                } else {
                    ((CopyOnWriteArraySet) grouponRefreshHandler.LJII).remove(event.LIZ);
                }
                if (event.LIZIZ) {
                    InterfaceC972330bIi interfaceC972330bIi = (InterfaceC972330bIi) ((EnumMap) grouponRefreshHandler.LJIIIIZZ).get(event.LIZ);
                    if (interfaceC972330bIi != null) {
                        ((EnumMap) grouponRefreshHandler.LJIIIIZZ).remove(event.LIZ);
                        grouponRefreshHandler.LIZ.LIZIZ.LLIILII(interfaceC972330bIi);
                    }
                    C973600bKl c973600bKl = grouponRefreshHandler.LJI;
                    if (c973600bKl != null && c973600bKl.LIZ == event.LIZ && 1 != 0) {
                        grouponRefreshHandler.LJI = null;
                        BuildersKt__Builders_commonKt.launch$default(grouponRefreshHandler.LJ, null, null, new GrouponRefreshHandler$onTriggerScene$3$1(grouponRefreshHandler, c973600bKl, null), 3, null);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC972490bIy
    public final void LIZLLL(C972410bIq params, C972460bIv c972460bIv, Function1<? super C370490EXs, Unit> function1) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = params.LIZLLL;
        if (c972460bIv != null) {
            C972460bIv.LIZ(c972460bIv, "GrouponRefreshEngine_refresh");
        }
        GrouponTag moduleTag = GrouponTag.HOMEPAGE_REFRESH;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh event: ");
        sb.append(params.LIZ);
        String msg = StringBuilderCache.release(sb);
        Lazy lazy = GrouponLog.LIZ;
        Intrinsics.checkNotNullParameter(moduleTag, "moduleTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        String tag = moduleTag.getTag();
        if (((Boolean) GrouponLog.LIZ.getValue()).booleanValue()) {
            CrashlyticsWrapper.log(4, tag, msg);
        }
        InterfaceC973680bKt interfaceC973680bKt = params.LIZJ;
        C973600bKl c973600bKl = params.LIZ;
        C972280bId c972280bId = params.LIZIZ;
        ArrayList arrayList = new ArrayList();
        if (c973600bKl.LJII != NearbyC2PrefetchType.DIRECT) {
            arrayList.add(new HomePagePrefetchInterceptor(interfaceC973680bKt, c973600bKl, c972280bId));
        } else {
            arrayList.add(new LoadingRefreshAnimInterceptor(interfaceC973680bKt, c973600bKl, c972280bId));
            arrayList.add(new NetWorkAvailableInterceptor(interfaceC973680bKt, c973600bKl, c972280bId));
            arrayList.add(new Scroll2TopInterceptor(interfaceC973680bKt, c973600bKl, c972280bId));
            arrayList.add(new HideComponentsInterceptor(interfaceC973680bKt, c973600bKl, c972280bId));
            arrayList.add(new ShowToastInterceptor(interfaceC973680bKt, c973600bKl, c972280bId));
            arrayList.add(new StartRefreshInterceptor(interfaceC973680bKt, c973600bKl, c972280bId));
        }
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.LIZJ.getValue(), null, null, new GrouponRefreshEngine$start$1(c972460bIv, arrayList, this, function1, null), 3, null);
    }
}
