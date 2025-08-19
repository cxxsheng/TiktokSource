package com.ss.android.ugc.aweme.discover.mixfeed.rank;

import X.C0LNU;
import X.C0ZHL;
import X.C146900aW;
import X.C890590Ypy;
import X.C897930Z4i;
import X.InterfaceC890540Ypt;
import androidx.core.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.mixfeed.rank.SearchMixOutFeedRankDepend;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank.SearchMixOutFeedRankModule;
import com.ss.android.ugc.aweme.rank.api.IRankDepend;
import com.ss.android.ugc.aweme.rank.api.utils.WriteThreadSafeLinkedHashMap;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes15.dex */
public final class SearchMixOutFeedRankDepend implements IRankDepend<C890590Ypy, double[]> {
    public static final SearchMixOutFeedRankDepend a = new SearchMixOutFeedRankDepend();
    public static WeakReference<SearchMixOutFeedRankModule> b;
    public static final Lazy c;

    @Override // com.ss.android.ugc.aweme.rank.api.IRankDepend
    public final int LLLLLLIL() {
        SearchMixOutFeedRankModule searchMixOutFeedRankModule = b.get();
        if (searchMixOutFeedRankModule != null) {
            return searchMixOutFeedRankModule.LLLLLLIL();
        }
        return 0;
    }

    static {
        new WeakReference(null);
        b = new WeakReference<>(null);
        new WriteThreadSafeLinkedHashMap<Integer, C890590Ypy>() { // from class: com.ss.android.ugc.aweme.discover.mixfeed.rank.SearchMixOutFeedRankDepend$cache$1
            public /* bridge */ boolean containsKey(Integer num) {
                return super.containsKey((Object) num);
            }

            public /* bridge */ boolean containsValue(C890590Ypy c890590Ypy) {
                return super.containsValue((Object) c890590Ypy);
            }

            public /* bridge */ C890590Ypy get(Integer num) {
                return (C890590Ypy) super.get((Object) num);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (!(obj instanceof Integer)) {
                    return false;
                }
                return containsKey((Integer) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (!(obj instanceof C890590Ypy)) {
                    return false;
                }
                return containsValue((C890590Ypy) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ C890590Ypy get(Object obj) {
                if (!(obj instanceof Integer)) {
                    return null;
                }
                return get((Integer) obj);
            }

            public /* bridge */ C890590Ypy remove(int i) {
                return (C890590Ypy) super.remove((Object) Integer.valueOf(i));
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<Integer, C890590Ypy> entry) {
                if (size() > 60) {
                    return true;
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                if (!(obj instanceof Integer)) {
                    return null;
                }
                return get((Integer) obj);
            }

            @Override // com.ss.android.ugc.aweme.rank.api.utils.WriteThreadSafeLinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ C890590Ypy remove(Object obj) {
                if (!(obj instanceof Integer)) {
                    return null;
                }
                return remove(((Number) obj).intValue());
            }

            @Override // com.ss.android.ugc.aweme.rank.api.utils.WriteThreadSafeLinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                if (!(obj instanceof Integer)) {
                    return null;
                }
                return remove(((Number) obj).intValue());
            }

            public /* bridge */ C890590Ypy getOrDefault(Integer num, C890590Ypy c890590Ypy) {
                return (C890590Ypy) super.getOrDefault((Object) num, (Integer) c890590Ypy);
            }

            public /* bridge */ boolean remove(Integer num, C890590Ypy c890590Ypy) {
                return super.remove((Object) num, (Object) c890590Ypy);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                if (!(obj instanceof Integer)) {
                    return obj2;
                }
                return getOrDefault((Integer) obj, (C890590Ypy) obj2);
            }

            public final /* bridge */ C890590Ypy getOrDefault(Object obj, C890590Ypy c890590Ypy) {
                if (!(obj instanceof Integer)) {
                    return c890590Ypy;
                }
                return getOrDefault((Integer) obj, c890590Ypy);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if (!(obj instanceof Integer) || !(obj2 instanceof C890590Ypy)) {
                    return false;
                }
                return remove((Integer) obj, (C890590Ypy) obj2);
            }
        };
        c = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(262));
    }

    public static Pair LIZJ() {
        C0ZHL c0zhlB0;
        SearchResultParam searchResultParamLJIIIZ;
        String keyword;
        C0ZHL c0zhlB02;
        String strLJIIIIZZ;
        SearchMixOutFeedRankModule searchMixOutFeedRankModule = b.get();
        if (searchMixOutFeedRankModule != null && (c0zhlB0 = searchMixOutFeedRankModule.B0()) != null && (searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB0)) != null && (keyword = searchResultParamLJIIIZ.getKeyword()) != null && (c0zhlB02 = searchMixOutFeedRankModule.B0()) != null && (strLJIIIIZZ = C897930Z4i.LJIIIIZZ(c0zhlB02)) != null) {
            return new Pair(strLJIIIIZZ, keyword);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rank.api.IRankDepend
    public final double[] LJJIJ() {
        double[] dArr;
        C0LNU c0lnu;
        SearchMixOutFeedRankModule searchMixOutFeedRankModule = b.get();
        if (searchMixOutFeedRankModule == null || (c0lnu = searchMixOutFeedRankModule.d) == null || (dArr = c0lnu.LIZ) == null) {
            dArr = new double[16];
            int i = 0;
            do {
                dArr[i] = -1.0d;
                i++;
            } while (i < 16);
        }
        return dArr;
    }

    public final String LIZ() {
        List listTakeLast;
        JSONArray jSONArray = new JSONArray();
        if (C146900aW.LIZ) {
            List<C890590Ypy> listLJLLLL = LJLLLL(((Number) c.getValue()).intValue());
            if (listLJLLLL != null) {
                Iterator<C890590Ypy> it = listLJLLLL.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().LIZLLL);
                }
            }
        } else {
            List<C890590Ypy> listLJLLLL2 = LJLLLL(UserPublishActiveness.INVALID_VALUE);
            if (listLJLLLL2 != null && (listTakeLast = CollectionsKt___CollectionsKt.takeLast(listLJLLLL2, ((Number) c.getValue()).intValue())) != null) {
                Iterator it2 = listTakeLast.iterator();
                while (it2.hasNext()) {
                    jSONArray.put(((C890590Ypy) it2.next()).LIZLLL);
                }
            }
        }
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.rank.SearchMixOutFeedRankDepend.LIZIZ():java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.rank.api.IRankDepend
    public final List<C890590Ypy> LJLLLL(int i) {
        SearchMixOutFeedRankModule searchMixOutFeedRankModule = b.get();
        if (searchMixOutFeedRankModule != null) {
            return searchMixOutFeedRankModule.LJLLLL(i);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rank.api.IRankDepend
    public final void LLLIIIL(final List<? extends C890590Ypy> items, final InterfaceC890540Ypt<C890590Ypy> callback) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0Ypq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    SearchMixOutFeedRankDepend searchMixOutFeedRankDepend = SearchMixOutFeedRankDepend.a;
                    SearchMixOutFeedRankModule searchMixOutFeedRankModule = SearchMixOutFeedRankDepend.b.get();
                    if (searchMixOutFeedRankModule != null) {
                        searchMixOutFeedRankModule.LLLIIIL(items, callback);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ra.SearchMixOutFeedRankDepend$replaceItems$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    callback.onFailed(e);
                }
            }
        });
    }
}
