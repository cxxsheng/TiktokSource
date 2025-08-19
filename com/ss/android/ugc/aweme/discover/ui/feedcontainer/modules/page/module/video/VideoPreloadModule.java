package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.video;

import X.C0Z4H;
import X.C0ZHL;
import X.C1314230kCA;
import X.C13J7;
import X.C13S7;
import X.C20058113Tk;
import X.C211400kv;
import X.InterfaceC887870Yla;
import Y.AObjectS159S0100000_21;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchVideoFirstPreloadOpt;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchVideoFrequencyOpt;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchVideoPreRenderOpt;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchVideoPreloadAB;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchVideoPreloadOpt;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.video.VideoPreloadModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.video.preload.IPreloader;
import com.ss.android.ugc.aweme.video.preload.PreloadType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.peak.DetailPeakInfoHolder;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes15.dex */
public final class VideoPreloadModule extends BaseModule {
    public String f;
    public volatile int i;
    public volatile int j;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 721));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 722));
    public Integer g = 0;
    public final String h = C20058113Tk.LIZIZ("scene_search_");

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        C13J7.LIZ().LJJJJJL(this.h);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onResume() {
        boolean zPush = SceneContextTracker.push(this, "onResume", "business");
        super.onResume();
        SceneContextTracker.pop(zPush);
        C13J7.LIZ().LJJJJLI(this.h);
    }

    public static boolean I0(Object obj) {
        Aweme awemeL0 = L0(obj);
        if (!C211400kv.LIZ) {
            if (awemeL0 != null) {
                C13S7.LIZJ(null, awemeL0);
                return true;
            }
            return false;
        }
        if (awemeL0 != null && !awemeL0.isBrief) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        C13J7.LIZ().LJIJ(this.h, null);
    }

    public static List K0(List list) {
        Object data;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BusinessDataItem businessDataItem = ((FeedStructModel) it.next()).getBusinessDataItem();
            if (businessDataItem != null && (data = businessDataItem.getData()) != null) {
                arrayList.add(data);
            }
        }
        return arrayList;
    }

    public static Aweme L0(Object obj) {
        if (obj instanceof DynamicCardData) {
            List<Aweme> awemeList = ((DynamicPatch) obj).getAwemeList();
            if (awemeList != null) {
                return (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) awemeList);
            }
            return null;
        }
        if (obj instanceof SearchMixFeed) {
            return ((BaseFlowFeed) obj).getAweme();
        }
        if (obj instanceof Aweme) {
            return (Aweme) obj;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        C0Z4H c0z4h = (C0Z4H) this.e.getValue();
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 304));
        }
        C0Z4H c0z4h2 = (C0Z4H) this.e.getValue();
        if (c0z4h2 != null) {
            c0z4h2.LJJJJJ(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 305));
        }
    }

    public final void O0(int i) {
        List listLJJIIZ;
        Aweme awemeL0;
        String nickname;
        InterfaceC887870Yla interfaceC887870Yla = (InterfaceC887870Yla) this.d.getValue();
        if (interfaceC887870Yla != null && (listLJJIIZ = interfaceC887870Yla.LJJIIZ()) != null && (awemeL0 = L0(CollectionsKt___CollectionsKt.getOrNull(listLJJIIZ, i))) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updatePreloadVideo ");
            User author = awemeL0.getAuthor();
            if (author != null) {
                nickname = author.getNickname();
            } else {
                nickname = null;
            }
            sb.append(nickname);
            StringBuilderCache.release(sb);
            if (GeneralSearchVideoPreloadAB.LIZ().LIZIZ() && !DetailPeakInfoHolder.getInstance().isInValleyPeriod()) {
                return;
            }
            C13S7.LJIIL(awemeL0, GeneralSearchVideoPreloadAB.LIZ().LIZLLL() * 1024, PreloadType.Normal.INSTANCE, new IPreloader.TaskConfig(GeneralSearchVideoPreloadAB.LIZ().LJFF()));
        }
    }

    public final void P0(final int i) {
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(this.j, ((Number) GeneralSearchVideoFrequencyOpt.LIZLLL.getValue()).intValue());
        if (((Boolean) GeneralSearchVideoFrequencyOpt.LIZJ.getValue()).booleanValue() && this.i <= i && i < this.i + iCoerceAtMost) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("position ");
            sb.append(i);
            sb.append(" has preloaded, lastPosition: ");
            sb.append(this.i);
            sb.append(", offset: ");
            sb.append(iCoerceAtMost);
            sb.append(", return");
            StringBuilderCache.release(sb);
            return;
        }
        if (((Boolean) GeneralSearchVideoPreloadOpt.LIZIZ.getValue()).booleanValue()) {
            TTExecutors.getBackgroundThreadPool().submit(new Runnable() { // from class: X.0Yd2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.J0(i);
                }
            });
        } else {
            J0(i);
        }
    }

    public final void N0(List<? extends Object> list) {
        Object next;
        String aid;
        String aid2;
        InterfaceC887870Yla interfaceC887870Yla;
        String str;
        if (C211400kv.LIZ && (str = this.f) != null && StringExtKt.isNotNullOrEmpty(str)) {
            return;
        }
        String nickname = null;
        if (list != null || ((interfaceC887870Yla = (InterfaceC887870Yla) this.d.getValue()) != null && (list = interfaceC887870Yla.LJJIIZ()) != null)) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (I0(next)) {
                    break;
                }
            }
            next = null;
        } else {
            next = null;
        }
        Aweme awemeL0 = L0(next);
        if (awemeL0 != null && (aid2 = awemeL0.getAid()) != null && aid2.equals(this.f)) {
            return;
        }
        if (this.f == null) {
            if (awemeL0 != null) {
                aid = awemeL0.getAid();
            } else {
                aid = null;
            }
            this.f = aid;
        }
        if (awemeL0 == null) {
            return;
        }
        if (((Boolean) GeneralSearchVideoPreRenderOpt.LIZIZ.getValue()).booleanValue()) {
            C1314230kCA.LIZ(awemeL0);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadFirstVideo  ");
        User author = awemeL0.getAuthor();
        if (author != null) {
            nickname = author.getNickname();
        }
        sb.append(nickname);
        StringBuilderCache.release(sb);
        if (GeneralSearchVideoPreloadAB.LIZ().LIZJ() && !DetailPeakInfoHolder.getInstance().isInValleyPeriod()) {
            return;
        }
        C13S7.LJIIL(awemeL0, GeneralSearchVideoPreloadAB.LIZ().LJ() * 1024, PreloadType.Normal.INSTANCE, new IPreloader.TaskConfig(GeneralSearchVideoPreloadAB.LIZ().LJI()));
    }

    public final void J0(int i) {
        List listLJJIIZ;
        String str;
        PageConfig pageConfig;
        String nickname;
        InterfaceC887870Yla interfaceC887870Yla = (InterfaceC887870Yla) this.d.getValue();
        if (interfaceC887870Yla != null && (listLJJIIZ = interfaceC887870Yla.LJJIIZ()) != null) {
            if (!I0(CollectionsKt___CollectionsKt.getOrNull(listLJJIIZ, i))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("position ");
                sb.append(i);
                sb.append(" no video");
                StringBuilderCache.release(sb);
                return;
            }
            int i2 = 0;
            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf(i));
            int iLJII = GeneralSearchVideoPreloadAB.LIZ().LJII() + 1;
            int i3 = i + 1;
            int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(listLJJIIZ);
            if (i3 <= lastIndex) {
                while (arrayListArrayListOf.size() < iLJII) {
                    if (I0(CollectionsKt___CollectionsKt.getOrNull(listLJJIIZ, i3))) {
                        arrayListArrayListOf.add(Integer.valueOf(i3));
                    }
                    if (i3 == lastIndex) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListArrayListOf, 10));
            Iterator it = arrayListArrayListOf.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((Number) it.next()).intValue()));
            }
            arrayList.toString();
            CollectionsKt__CollectionsKt.getLastIndex(listLJJIIZ);
            if (arrayListArrayListOf.size() == 1) {
                this.g = (Integer) CollectionsKt___CollectionsKt.first((List) arrayListArrayListOf);
            }
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(this.j, ((Number) GeneralSearchVideoFrequencyOpt.LIZLLL.getValue()).intValue());
            final ArrayList arrayList2 = new ArrayList();
            Iterator it2 = listLJJIIZ.iterator();
            while (true) {
                str = null;
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                int i4 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (arrayListArrayListOf.contains(Integer.valueOf(i2))) {
                    if (((Boolean) GeneralSearchVideoFrequencyOpt.LIZJ.getValue()).booleanValue() && this.i <= i2 && i2 < this.i + iCoerceAtMost) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("index ");
                        sb2.append(i2);
                        sb2.append(" has preloaded, lastPosition: ");
                        sb2.append(this.i);
                        sb2.append(", offset: ");
                        sb2.append(iCoerceAtMost);
                        sb2.append(", return null");
                        StringBuilderCache.release(sb2);
                    } else {
                        Aweme awemeL0 = L0(next);
                        if (awemeL0 != null) {
                            arrayList2.add(awemeL0);
                        }
                    }
                }
                i2 = i4;
            }
            this.i = i;
            this.j = arrayListArrayListOf.size();
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                User author = ((Aweme) it3.next()).getAuthor();
                if (author != null) {
                    nickname = author.getNickname();
                } else {
                    nickname = null;
                }
                arrayList3.add(nickname);
            }
            arrayList3.toString();
            if (((Boolean) GeneralSearchVideoPreRenderOpt.LIZJ.getValue()).booleanValue()) {
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    C1314230kCA.LIZ((Aweme) it4.next());
                    arrayList4.add(Unit.INSTANCE);
                }
                return;
            }
            if (((Boolean) GeneralSearchVideoPreloadOpt.LIZ.getValue()).booleanValue()) {
                TTExecutors.getBackgroundThreadPool().submit(new Runnable() { // from class: X.0Yd1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str2;
                        PageConfig pageConfig2;
                        List<Aweme> list = arrayList2;
                        VideoPreloadModule videoPreloadModule = this;
                        String str3 = videoPreloadModule.h;
                        C0ZHL c0zhlB0 = videoPreloadModule.B0();
                        if (c0zhlB0 != null && (pageConfig2 = c0zhlB0.LJ) != null) {
                            str2 = pageConfig2.LIZ;
                        } else {
                            str2 = null;
                        }
                        C13S7.LIZ(str3, str2, list, true, true);
                    }
                });
                return;
            }
            String str2 = this.h;
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null && (pageConfig = c0zhlB0.LJ) != null) {
                str = pageConfig.LIZ;
            }
            C13S7.LIZ(str2, str, arrayList2, true, true);
        }
    }

    public final void M0(List<? extends Object> list) {
        String nickname;
        String aid;
        String aid2;
        PageConfig pageConfig;
        InterfaceC887870Yla interfaceC887870Yla;
        String str;
        if (C211400kv.LIZ && (str = this.f) != null && StringExtKt.isNotNullOrEmpty(str)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        String str2 = null;
        if (list != null || ((interfaceC887870Yla = (InterfaceC887870Yla) this.d.getValue()) != null && (list = interfaceC887870Yla.LJJIIZ()) != null)) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (!I0(obj)) {
                    return;
                }
                Aweme awemeL0 = L0(obj);
                if (awemeL0 != null && (aid2 = awemeL0.getAid()) != null && aid2.equals(this.f)) {
                    return;
                }
                if (this.f == null) {
                    if (awemeL0 != null) {
                        aid = awemeL0.getAid();
                    } else {
                        aid = null;
                    }
                    this.f = aid;
                }
                if (awemeL0 == null) {
                    return;
                }
                arrayList.add(awemeL0);
                if (((Boolean) GeneralSearchVideoPreRenderOpt.LIZIZ.getValue()).booleanValue()) {
                    C1314230kCA.LIZ(awemeL0);
                    return;
                }
                if (!((Boolean) GeneralSearchVideoFirstPreloadOpt.LIZLLL.getValue()).booleanValue()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("preloadFirstVideo  ");
                    User author = awemeL0.getAuthor();
                    if (author != null) {
                        nickname = author.getNickname();
                    } else {
                        nickname = null;
                    }
                    sb.append(nickname);
                    StringBuilderCache.release(sb);
                    if (GeneralSearchVideoPreloadAB.LIZ().LIZJ() && !DetailPeakInfoHolder.getInstance().isInValleyPeriod()) {
                        return;
                    } else {
                        C13S7.LJIIL(awemeL0, GeneralSearchVideoPreloadAB.LIZ().LJ() * 1024, PreloadType.Normal.INSTANCE, new IPreloader.TaskConfig(GeneralSearchVideoPreloadAB.LIZ().LJI()));
                    }
                }
                arrayList2.add(Unit.INSTANCE);
            }
        }
        if (((Boolean) GeneralSearchVideoFirstPreloadOpt.LIZLLL.getValue()).booleanValue() && !arrayList.isEmpty()) {
            String str3 = this.h;
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null && (pageConfig = c0zhlB0.LJ) != null) {
                str2 = pageConfig.LIZ;
            }
            C13S7.LIZ(str3, str2, arrayList, true, true);
        }
    }

    public final void Q0(List<? extends Object> list, final boolean z) {
        final ArrayList arrayList;
        ArrayList arrayList2;
        PageConfig pageConfig;
        String nickname;
        String str = null;
        if (list != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : list) {
                if (I0(obj)) {
                    arrayList3.add(obj);
                }
            }
            arrayList = new ArrayList();
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                Aweme awemeL0 = L0(it.next());
                if (awemeL0 != null) {
                    arrayList.add(awemeL0);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                User author = ((Aweme) it2.next()).getAuthor();
                if (author != null) {
                    nickname = author.getNickname();
                } else {
                    nickname = null;
                }
                arrayList2.add(nickname);
            }
        } else {
            arrayList2 = null;
        }
        Objects.toString(arrayList2);
        if (((Boolean) GeneralSearchVideoPreloadOpt.LIZ.getValue()).booleanValue()) {
            TTExecutors.getBackgroundThreadPool().submit(new Runnable() { // from class: X.0Yd0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str2;
                    PageConfig pageConfig2;
                    List<Aweme> list2 = arrayList;
                    boolean z2 = z;
                    VideoPreloadModule videoPreloadModule = this;
                    String str3 = videoPreloadModule.h;
                    C0ZHL c0zhlB0 = videoPreloadModule.B0();
                    if (c0zhlB0 != null && (pageConfig2 = c0zhlB0.LJ) != null) {
                        str2 = pageConfig2.LIZ;
                    } else {
                        str2 = null;
                    }
                    C13S7.LIZ(str3, str2, list2, z2, z2);
                }
            });
            return;
        }
        String str2 = this.h;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (pageConfig = c0zhlB0.LJ) != null) {
            str = pageConfig.LIZ;
        }
        C13S7.LIZ(str2, str, arrayList, z, z);
    }
}
