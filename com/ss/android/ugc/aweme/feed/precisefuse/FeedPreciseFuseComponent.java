package com.ss.android.ugc.aweme.feed.precisefuse;

import X.AbstractC1979207iN;
import X.C088200Er;
import X.C1272520j6t;
import X.C1690660tzJ;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Npth;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.IFeedSlardarCrashCustomDataProvider;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.precisefuse.FeedPreciseFuseComponent;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes21.dex */
public final class FeedPreciseFuseComponent extends AbsFeedComponent {
    public static final ConcurrentHashMap<String, String> k = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, String> l = new ConcurrentHashMap<>();

    /* renamed from: m, reason: collision with root package name */
    public static final CopyOnWriteArrayList<String> f10005m = new CopyOnWriteArrayList<>();
    public final Mutex j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedPreciseFuseComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        if (C088200Er.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJJZ());
            sb.append("onDestroy");
            C1272520j6t.LIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPause() {
        if (C088200Er.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJJZ());
            sb.append("onPause");
            C1272520j6t.LIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onResume() {
        if (C088200Er.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJJZ());
            sb.append("onResume");
            C1272520j6t.LIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStart() {
        if (C088200Er.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJJZ());
            sb.append("onStart");
            C1272520j6t.LIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStop() {
        if (C088200Er.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJJZ());
            sb.append("onStop");
            C1272520j6t.LIZ(StringBuilderCache.release(sb));
        }
    }

    static {
        if (C088200Er.LIZ) {
            Npth.addAttachUserData(new AttachUserData() { // from class: X.0j6s
                @Override // com.bytedance.crash.AttachUserData
                public final Map<? extends String, ? extends String> getUserData(CrashType crashType) {
                    ConcurrentHashMap<String, String> concurrentHashMap = FeedPreciseFuseComponent.l;
                    if (!concurrentHashMap.isEmpty()) {
                        concurrentHashMap.toString();
                        FeedPreciseFuseComponent.k.put("feed_info", concurrentHashMap.toString());
                    }
                    CopyOnWriteArrayList<String> copyOnWriteArrayList = FeedPreciseFuseComponent.f10005m;
                    if (!copyOnWriteArrayList.isEmpty()) {
                        FeedPreciseFuseComponent.k.put("lifecycle_info", copyOnWriteArrayList.toString());
                    }
                    Set services = ServiceManager.get().getServices(IFeedSlardarCrashCustomDataProvider.class, true);
                    Intrinsics.checkNotNullExpressionValue(services, "getServices(...)");
                    Iterator it = services.iterator();
                    while (it.hasNext()) {
                        for (Map.Entry<String, String> entry : ((IFeedSlardarCrashCustomDataProvider) it.next()).getCrashCustomData().entrySet()) {
                            FeedPreciseFuseComponent.k.put(entry.getKey(), entry.getValue());
                        }
                    }
                    return FeedPreciseFuseComponent.k;
                }
            }, CrashType.ALL);
        }
    }

    public final String LJJZ() {
        IFeedPreciseFuseTimeUtils iFeedPreciseFuseTimeUtilsLIZIZ;
        String simpleName;
        AbstractC1979207iN abstractC1979207iN;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('\n');
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedPreciseFuseTimeUtils.class, false);
        if (serviceFromMap != null) {
            iFeedPreciseFuseTimeUtilsLIZIZ = (IFeedPreciseFuseTimeUtils) serviceFromMap;
        } else {
            iFeedPreciseFuseTimeUtilsLIZIZ = IFeedPreciseFuseTimeUtilsDefaultImpl.LIZIZ();
        }
        sb.append(iFeedPreciseFuseTimeUtilsLIZIZ.LIZ());
        sb.append(": ");
        sb.append(LJJLIIJ().getClass().getSimpleName());
        sb.append(' ');
        Fragment fragment = getFragment();
        Boolean boolValueOf = null;
        if (fragment != null) {
            simpleName = fragment.getClass().getSimpleName();
        } else {
            simpleName = null;
        }
        sb.append(simpleName);
        sb.append(" userVisibleHint=");
        Object obj = this.a;
        if ((obj instanceof BaseListFragmentPanel) && (abstractC1979207iN = (AbstractC1979207iN) obj) != null) {
            boolValueOf = Boolean.valueOf(abstractC1979207iN.getUserVisibleHint());
        }
        sb.append(boolValueOf);
        sb.append(' ');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ() {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.precisefuse.FeedPreciseFuseComponent.LJIIIZ():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedPreciseFuseComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = MutexKt.Mutex$default(false, 1, null);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onActivityCreated(Bundle bundle) {
        if (C088200Er.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJJZ());
            sb.append("onActivityCreated");
            C1272520j6t.LIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        if (C088200Er.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJJZ());
            sb.append("onCreate");
            C1272520j6t.LIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (C088200Er.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJJZ());
            sb.append("handlePauseP");
            C1272520j6t.LIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (C088200Er.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJJZ());
            sb.append("handleResumeP");
            C1272520j6t.LIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (C088200Er.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJJZ());
            sb.append("onCreateView");
            C1272520j6t.LIZ(StringBuilderCache.release(sb));
            return null;
        }
        return null;
    }
}
