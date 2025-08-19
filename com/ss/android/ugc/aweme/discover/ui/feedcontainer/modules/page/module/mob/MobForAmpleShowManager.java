package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob;

import X.C1181130gjU;
import X.C619602Nb;
import X.C899970ZCe;
import android.graphics.Rect;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultAmpleShowEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class MobForAmpleShowManager {
    public static final Lazy<MobForAmpleShowManager> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(323));
    public final ConcurrentHashMap<String, List<Pair<Float, C899970ZCe>>> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, SearchResultParam> LIZIZ = new ConcurrentHashMap<>();
    public final Rect LIZJ = new Rect();

    public final float LIZ(C899970ZCe c899970ZCe) {
        int height;
        this.LIZJ.setEmpty();
        View view = c899970ZCe.LIZ;
        if (view != null) {
            view.getGlobalVisibleRect(this.LIZJ);
        }
        float fHeight = this.LIZJ.height();
        View view2 = c899970ZCe.LIZ;
        if (view2 != null && (height = view2.getHeight()) != 0) {
            return fHeight / height;
        }
        return 0.0f;
    }

    public final synchronized void LIZIZ(String str) {
        SearchCommonMobParam searchCommonMobParam;
        String imprId;
        String str2;
        String tokenType;
        Set<String> setKeySet;
        String asString;
        JsonElement jsonElement;
        if (!SearchNewShowExperiment.LIZIZ) {
            return;
        }
        if (str != null) {
            List<Pair<Float, C899970ZCe>> listRemove = this.LIZ.remove(str);
            SearchResultParam searchResultParamRemove = this.LIZIZ.remove(str);
            if (listRemove != null) {
                Iterator<T> it = listRemove.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    C899970ZCe c899970ZCe = (C899970ZCe) pair.getSecond();
                    if (c899970ZCe != null) {
                        searchCommonMobParam = c899970ZCe.LIZJ;
                    } else {
                        searchCommonMobParam = null;
                    }
                    SearchResultAmpleShowEvent searchResultAmpleShowEvent = new SearchResultAmpleShowEvent();
                    searchResultAmpleShowEvent.LJJLIIIJL(FormatExtensionKtKt.toJSONString(c899970ZCe.LIZLLL));
                    LogPbBean logPbBean = c899970ZCe.LIZLLL;
                    if (logPbBean != null) {
                        imprId = logPbBean.getImprId();
                    } else {
                        imprId = null;
                    }
                    searchResultAmpleShowEvent.LJJLIIIJ(imprId);
                    searchResultAmpleShowEvent.LJJLL(str);
                    searchResultAmpleShowEvent.LJLI(c899970ZCe.LJFF);
                    if (searchCommonMobParam == null) {
                        str2 = null;
                    } else {
                        str2 = searchCommonMobParam.LIZIZ;
                    }
                    searchResultAmpleShowEvent.LJJZ(str2);
                    searchResultAmpleShowEvent.LJJLIIJ(Integer.valueOf(c899970ZCe.LIZIZ));
                    searchResultAmpleShowEvent.LJJI("show_percent", String.valueOf(((Number) pair.getFirst()).floatValue()));
                    Intrinsics.checkNotNull(searchResultAmpleShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.SearchResultAmpleShowEvent");
                    if (searchResultParamRemove == null) {
                        tokenType = null;
                    } else {
                        tokenType = searchResultParamRemove.getTokenType();
                    }
                    searchResultAmpleShowEvent.LJJI("token_type", tokenType);
                    Intrinsics.checkNotNull(searchResultAmpleShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.SearchResultAmpleShowEvent");
                    searchResultAmpleShowEvent.LJJIJIIJI(c899970ZCe.LJIIIIZZ);
                    searchResultAmpleShowEvent.LJJI("is_aladdin", c899970ZCe.LJII);
                    Intrinsics.checkNotNull(searchResultAmpleShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.SearchResultAmpleShowEvent");
                    searchResultAmpleShowEvent.LJJI("list_item_id", c899970ZCe.LJ);
                    Intrinsics.checkNotNull(searchResultAmpleShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.SearchResultAmpleShowEvent");
                    searchResultAmpleShowEvent.LJJI("list_result_type", c899970ZCe.LJI);
                    Intrinsics.checkNotNull(searchResultAmpleShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.SearchResultAmpleShowEvent");
                    JsonObject jsonObject = c899970ZCe.LJIIIZ;
                    if (jsonObject != null && (setKeySet = jsonObject.keySet()) != null) {
                        for (String str3 : setKeySet) {
                            try {
                                Intrinsics.checkNotNull(str3);
                                JsonObject jsonObject2 = c899970ZCe.LJIIIZ;
                                if (jsonObject2 != null && (jsonElement = jsonObject2.get(str3)) != null) {
                                    asString = jsonElement.getAsString();
                                } else {
                                    asString = null;
                                }
                                searchResultAmpleShowEvent.LJJI(str3, asString);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.mob.mob21", "mebseaid", "java/lang/Throwable", ProfileManager.VERSION);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("parse error: ");
                                sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(th));
                                C1181130gjU.LIZIZ("MobForAmpleShowManager", StringBuilderCache.release(sb), null);
                            }
                        }
                    }
                    searchResultAmpleShowEvent.post();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(String str, SearchResultParam searchResultParam, List<? extends CachalotCard<?>> list, String str2) {
        int i;
        if (SearchNewShowExperiment.LIZIZ && list != null && !C619602Nb.LIZ(list) && str != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = CollectionsKt___CollectionsKt.reversed(list).iterator();
            while (true) {
                i = 0;
                if (!it.hasNext()) {
                    break;
                }
                CachalotCard cachalotCard = (CachalotCard) it.next();
                if (arrayList.isEmpty()) {
                    C899970ZCe c899970ZCe = new C899970ZCe(cachalotCard, str2);
                    arrayList.add(new Pair(Float.valueOf(LIZ(c899970ZCe)), c899970ZCe));
                } else if (cachalotCard.getCardBottom() > cachalotCard.getContainerBottom()) {
                    C899970ZCe c899970ZCe2 = new C899970ZCe(cachalotCard, str2);
                    arrayList.add(new Pair(Float.valueOf(LIZ(c899970ZCe2)), c899970ZCe2));
                }
            }
            if (C619602Nb.LIZ(arrayList)) {
                return;
            }
            if (this.LIZ.containsKey(str)) {
                List list2 = (List) this.LIZ.get(str);
                if (list2 != 0) {
                    for (int i2 = 0; i < list2.size() && i2 < arrayList.size(); i2++) {
                        int i3 = ((C899970ZCe) ((Pair) list2.get(i)).getSecond()).LIZIZ - ((C899970ZCe) ((Pair) arrayList.get(i2)).getSecond()).LIZIZ;
                        if (i3 <= 0) {
                            if (i3 < 0) {
                                break;
                            }
                            float fFloatValue = ((Number) ((Pair) list2.get(i)).getFirst()).floatValue() - ((Number) ((Pair) arrayList.get(i2)).getFirst()).floatValue();
                            if (fFloatValue <= 0.0f) {
                                if (fFloatValue < 0.0f) {
                                    break;
                                }
                                i++;
                            }
                        }
                        arrayList = list2;
                        if (arrayList == null) {
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
            if (searchResultParam != null) {
                this.LIZIZ.put(str, searchResultParam);
            }
            this.LIZ.put(str, arrayList);
        }
    }
}
