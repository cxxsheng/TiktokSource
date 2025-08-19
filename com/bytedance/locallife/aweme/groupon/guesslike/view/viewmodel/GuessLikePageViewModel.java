package com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel;

import X.C319570CXw;
import X.C975320bNX;
import X.C975330bNY;
import X.C991430bnW;
import X.C991440bnX;
import X.C991610bno;
import X.C992170boi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.NumberOperationKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes17.dex */
public final class GuessLikePageViewModel implements ByteXGenericLifecycleObserver {
    public final C975320bNX a;
    public final C991430bnW b;
    public boolean c;
    public final Map<String, C992170boi> d;
    public final Set<String> e;
    public final List<C992170boi> f;
    public final List<C992170boi> g;
    public GuessLikeNode h;
    public C991610bno i;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final Map<String, List<String>> LIZLLL() {
        return this.a.LIZ();
    }

    public final Map<String, GuessLikeNode> LJ() {
        return this.a.LIZIZ();
    }

    public final C975330bNY LJFF() {
        return this.a.LIZJ();
    }

    public final List<String> LIZIZ(String str) {
        GuessLikeNode guessLikeNode;
        Map<String, List<String>> mapLIZLLL;
        List<String> list;
        Map<String, GuessLikeNode> mapLJ = LJ();
        if (mapLJ != null && (guessLikeNode = mapLJ.get(str)) != null) {
            ArrayList arrayList = new ArrayList();
            if (guessLikeNode.LJIIIZ()) {
                arrayList.add(str);
            } else if ((guessLikeNode.LJIIJJI() || guessLikeNode.LJIIJ()) && (mapLIZLLL = LIZLLL()) != null && (list = mapLIZLLL.get(str)) != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    List<String> listLIZIZ = LIZIZ((String) it.next());
                    if (listLIZIZ != null) {
                        arrayList.addAll(listLIZIZ);
                    }
                }
            }
            return arrayList;
        }
        return null;
    }

    public final ArrayList<String> LIZJ(String str) {
        GuessLikeNode guessLikeNode;
        Map<String, List<String>> mapLIZLLL;
        List<String> list;
        List<String> list2;
        Map<String, GuessLikeNode> mapLJ = LJ();
        if (mapLJ == null || (guessLikeNode = mapLJ.get(str)) == null) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        if (guessLikeNode.LJIIIZ()) {
            return null;
        }
        if (guessLikeNode.LJIIJJI()) {
            arrayList.add(str);
            Map<String, List<String>> mapLIZLLL2 = LIZLLL();
            if (mapLIZLLL2 != null && (list2 = mapLIZLLL2.get(str)) != null) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    ArrayList<String> arrayListLIZJ = LIZJ((String) it.next());
                    if (arrayListLIZJ != null) {
                        arrayList.addAll(arrayListLIZJ);
                    }
                }
            }
        }
        if (guessLikeNode.LJIIJ() && (mapLIZLLL = LIZLLL()) != null && (list = mapLIZLLL.get(str)) != null) {
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                ArrayList<String> arrayListLIZJ2 = LIZJ((String) it2.next());
                if (arrayListLIZJ2 != null) {
                    arrayList.addAll(arrayListLIZJ2);
                }
            }
        }
        return arrayList;
    }

    public final List<C992170boi> LJI(String str) {
        GuessLikeNode guessLikeNode;
        Map<String, List<String>> mapLIZLLL;
        List<String> list;
        Map<String, GuessLikeNode> mapLJ = LJ();
        if (mapLJ != null && (guessLikeNode = mapLJ.get(str)) != null) {
            ArrayList arrayList = new ArrayList();
            if (guessLikeNode.LJIIIZ()) {
                C992170boi c992170boiLIZIZ = this.b.b.LIZIZ(guessLikeNode);
                if (c992170boiLIZIZ != null) {
                    arrayList.add(c992170boiLIZIZ);
                }
            } else if ((guessLikeNode.LJIIJJI() || guessLikeNode.LJIIJ()) && (mapLIZLLL = LIZLLL()) != null && (list = mapLIZLLL.get(str)) != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    List<C992170boi> listLJI = LJI((String) it.next());
                    if (listLJI != null) {
                        arrayList.addAll(listLJI);
                    }
                }
            }
            return arrayList;
        }
        return null;
    }

    public final void LIZ(String nodeTag) {
        String strLJJIFFI;
        String strLJFF;
        List<String> list;
        List<String> mutableList;
        GuessLikeNode guessLikeNode;
        GuessLikeNode guessLikeNode2;
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        if (this.d.containsKey(nodeTag)) {
            C992170boi c992170boi = (C992170boi) ((LinkedHashMap) this.d).get(nodeTag);
            this.d.remove(nodeTag);
            Set<String> set = this.e;
            List<String> mutableList2 = null;
            if (c992170boi != null) {
                strLJJIFFI = c992170boi.LJJIFFI();
            } else {
                strLJJIFFI = null;
            }
            TypeIntrinsics.asMutableCollection(set).remove(strLJJIFFI);
            TypeIntrinsics.asMutableCollection(this.f).remove(c992170boi);
            Map<String, GuessLikeNode> mapLJ = LJ();
            if (mapLJ != null && (guessLikeNode2 = mapLJ.get(nodeTag)) != null) {
                strLJFF = guessLikeNode2.LJFF();
            } else {
                strLJFF = null;
            }
            if (AwemeRawAdExtensions.LJIIZILJ(strLJFF)) {
                Map<String, GuessLikeNode> mapLJ2 = LJ();
                if (mapLJ2 != null && (guessLikeNode = mapLJ2.get(strLJFF)) != null) {
                    List<String> listLIZLLL = guessLikeNode.LIZLLL();
                    if (listLIZLLL != null && (mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZLLL)) != null) {
                        mutableList2.remove(nodeTag);
                    }
                    guessLikeNode.LJIILJJIL(mutableList2);
                }
                Map<String, List<String>> mapLIZLLL = LIZLLL();
                if (mapLIZLLL != null && (list = mapLIZLLL.get(strLJFF)) != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) != null) {
                    mutableList.remove(nodeTag);
                    Map<String, List<String>> mapLIZLLL2 = LIZLLL();
                    if (mapLIZLLL2 != null) {
                        Intrinsics.checkNotNull(strLJFF);
                        mapLIZLLL2.put(strLJFF, mutableList);
                    }
                }
            }
            Map<String, GuessLikeNode> mapLJ3 = LJ();
            if (mapLJ3 != null) {
                mapLJ3.remove(nodeTag);
            }
            Map<String, List<String>> mapLIZLLL3 = LIZLLL();
            if (mapLIZLLL3 != null) {
                mapLIZLLL3.remove(nodeTag);
            }
        }
    }

    public final void LJII(boolean z) {
        Integer numValueOf;
        Map<String, GuessLikeNode> mapLJ;
        GuessLikeNode guessLikeNode;
        String str;
        C319570CXw c319570CXwLIZ;
        this.c = true;
        ((ArrayList) this.f).clear();
        ((ArrayList) this.g).clear();
        ((LinkedHashMap) this.d).clear();
        this.e.clear();
        List<C992170boi> listLJI = LJI("body");
        int i = 0;
        if (listLJI != null) {
            Iterator it = ((ArrayList) listLJI).iterator();
            while (it.hasNext()) {
                C992170boi c992170boi = (C992170boi) it.next();
                String strLJJIFFI = c992170boi.LJJIFFI();
                if (AwemeRawAdExtensions.LJIIZILJ(strLJJIFFI) && CollectionsKt___CollectionsKt.contains(this.e, strLJJIFFI)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("processNodes： getViewModelList bodyList cardId same: ");
                    sb.append(strLJJIFFI);
                    CrashlyticsWrapper.log(6, "GuessLikeData", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("processNodes：current viewModelCardIdSet : ");
                    sb2.append(CollectionsKt___CollectionsKt.joinToString$default(this.e, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                    CrashlyticsWrapper.log(6, "GuessLikeData", StringBuilderCache.release(sb2));
                } else if (z && (c319570CXwLIZ = c992170boi.LIZIZ.LIZ()) != null && c319570CXwLIZ.LIZ()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("processNodes： cacheDisable filter，cardId: ");
                    sb3.append(strLJJIFFI);
                    CrashlyticsWrapper.log(6, "GuessLikeData", StringBuilderCache.release(sb3));
                } else {
                    ((ArrayList) this.f).add(c992170boi);
                    if (strLJJIFFI != null) {
                        this.e.add(strLJJIFFI);
                    }
                }
            }
        }
        Iterator it2 = ((ArrayList) this.f).iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C992170boi c992170boi2 = (C992170boi) next;
            String str2 = c992170boi2.LIZIZ.LJIIIIZZ;
            if (str2 != null) {
                this.d.put(str2, c992170boi2);
            }
            c992170boi2.LIZLLL = i2;
            c992170boi2.LJIIJJI = z;
            i = i2;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("getViewModelList bodyList: ");
        C991610bno c991610bno = null;
        if (listLJI != null) {
            numValueOf = Integer.valueOf(((ArrayList) listLJI).size());
        } else {
            numValueOf = null;
        }
        sb4.append(numValueOf);
        StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("processNodes：final bodyViewModelList ");
        sb5.append(((ArrayList) this.f).size());
        sb5.append(": ");
        sb5.append(CollectionsKt___CollectionsKt.joinToString$default(this.f, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(97), 30, null));
        CrashlyticsWrapper.log(6, "GuessLikeData", StringBuilderCache.release(sb5));
        List<C992170boi> listLJI2 = LJI("background");
        if (listLJI2 != null) {
            ((ArrayList) this.g).addAll(listLJI2);
        }
        Iterator it3 = ((ArrayList) this.g).iterator();
        while (it3.hasNext()) {
            C992170boi c992170boi3 = (C992170boi) it3.next();
            GuessLikeNode guessLikeNode2 = c992170boi3.LIZIZ;
            if (guessLikeNode2 != null && (str = guessLikeNode2.LJIIIIZZ) != null) {
                this.d.put(str, c992170boi3);
            }
        }
        Map<String, GuessLikeNode> mapLJ2 = LJ();
        if ((mapLJ2 != null && (guessLikeNode = mapLJ2.get("feed_c2_load_more")) != null) || ((mapLJ = LJ()) != null && (guessLikeNode = mapLJ.get("feed_single_load_more")) != null)) {
            this.h = guessLikeNode;
            C991440bnX c991440bnX = this.b.b;
            c991440bnX.getClass();
            if (Intrinsics.areEqual(guessLikeNode.LJ(), "feed_load_more_card")) {
                c991610bno = new C991610bno(c991440bnX.LIZ, guessLikeNode);
            }
            this.i = c991610bno;
        }
    }

    public final void LJIIIIZZ(Map<String, List<String>> loadMoreTagList) {
        Map<String, GuessLikeNode> mapLJ;
        GuessLikeNode guessLikeNode;
        boolean z;
        List<String> listEmptyList;
        String strJoinToString$default;
        GuessLikeNode guessLikeNode2;
        String string;
        C992170boi c992170boiLIZIZ;
        Map<String, Object> mapLIZIZ;
        Object obj;
        C991610bno c991610bno;
        Intrinsics.checkNotNullParameter(loadMoreTagList, "loadMoreTagList");
        this.c = false;
        ArrayList<String> arrayListLIZJ = LIZJ("body");
        Map<String, GuessLikeNode> mapLJ2 = LJ();
        if ((mapLJ2 != null && (guessLikeNode = mapLJ2.get("feed_c2_load_more")) != null) || ((mapLJ = LJ()) != null && (guessLikeNode = mapLJ.get("feed_single_load_more")) != null)) {
            this.h = guessLikeNode;
            C991440bnX c991440bnX = this.b.b;
            c991440bnX.getClass();
            if (Intrinsics.areEqual(guessLikeNode.LJ(), "feed_load_more_card")) {
                c991610bno = new C991610bno(c991440bnX.LIZ, guessLikeNode);
            } else {
                c991610bno = null;
            }
            this.i = c991610bno;
        }
        if (arrayListLIZJ != null && !arrayListLIZJ.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            CrashlyticsWrapper.log(6, "GuessLikeData", "updateNodes：body is null");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateNodes：start bodyViewModelList：");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.f, "，", null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(98), 30, null));
        CrashlyticsWrapper.log(6, "GuessLikeData", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updateNodes：bodyList：");
        sb2.append(CollectionsKt___CollectionsKt.joinToString$default(arrayListLIZJ, "，", null, null, 0, null, null, 62, null));
        CrashlyticsWrapper.log(6, "GuessLikeData", StringBuilderCache.release(sb2));
        Iterator<String> it = arrayListLIZJ.iterator();
        while (it.hasNext()) {
            String next = it.next();
            LinkedHashMap linkedHashMap = (LinkedHashMap) loadMoreTagList;
            Collection collection = (Collection) linkedHashMap.get(next);
            if (collection != null && !collection.isEmpty()) {
                listEmptyList = (List) linkedHashMap.get(next);
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("updateNodes：bodyNodeList：");
            if (listEmptyList != null) {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listEmptyList, "，", null, null, 0, null, null, 62, null);
            } else {
                strJoinToString$default = null;
            }
            sb3.append(strJoinToString$default);
            CrashlyticsWrapper.log(6, "GuessLikeData", StringBuilderCache.release(sb3));
            if (listEmptyList != null) {
                for (String str : listEmptyList) {
                    if (this.d.containsKey(str)) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("updateNodes：viewModelMap contains：");
                        sb4.append(str);
                        CrashlyticsWrapper.log(6, "GuessLikeData", StringBuilderCache.release(sb4));
                    } else {
                        Map<String, GuessLikeNode> mapLJ3 = LJ();
                        if (mapLJ3 != null) {
                            guessLikeNode2 = mapLJ3.get(str);
                            if (guessLikeNode2 != null && (mapLIZIZ = guessLikeNode2.LIZIZ()) != null && (obj = mapLIZIZ.get("card_id")) != null) {
                                string = obj.toString();
                            }
                            if (!AwemeRawAdExtensions.LJIIZILJ(string) && CollectionsKt___CollectionsKt.contains(this.e, string)) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("addNodeToList：addNodeToList same cardId：");
                                sb5.append(string);
                                CrashlyticsWrapper.log(6, "GuessLikeData", StringBuilderCache.release(sb5));
                            } else if (guessLikeNode2 == null && (c992170boiLIZIZ = this.b.b.LIZIZ(guessLikeNode2)) != null) {
                                ((ArrayList) this.f).add(c992170boiLIZIZ);
                                c992170boiLIZIZ.LIZLLL = ((ArrayList) this.f).size();
                                this.d.put(str, c992170boiLIZIZ);
                                if (string != null) {
                                    this.e.add(string);
                                }
                            }
                        } else {
                            guessLikeNode2 = null;
                        }
                        string = null;
                        if (!AwemeRawAdExtensions.LJIIZILJ(string)) {
                        }
                        if (guessLikeNode2 == null) {
                        }
                    }
                }
            }
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("updateNodes：final bodyViewModelList：");
        sb6.append(CollectionsKt___CollectionsKt.joinToString$default(this.f, "，", null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(99), 30, null));
        CrashlyticsWrapper.log(6, "GuessLikeData", StringBuilderCache.release(sb6));
    }

    public GuessLikePageViewModel(C975320bNX currentPageModel, C991430bnW guessLikeContext) {
        Map<String, Object> mapLIZIZ;
        Object obj;
        Integer num;
        C975330bNY c975330bNYLIZJ;
        Map<String, Object> mapLIZIZ2;
        Map<String, Object> mapLIZIZ3;
        Object obj2;
        Integer num2;
        C975330bNY c975330bNYLIZJ2;
        Map<String, Object> mapLIZIZ4;
        Intrinsics.checkNotNullParameter(currentPageModel, "currentPageModel");
        Intrinsics.checkNotNullParameter(guessLikeContext, "guessLikeContext");
        this.a = currentPageModel;
        this.b = guessLikeContext;
        this.d = new LinkedHashMap();
        this.e = new LinkedHashSet();
        this.f = new ArrayList();
        this.g = new ArrayList();
        C975330bNY c975330bNYLIZJ3 = currentPageModel.LIZJ();
        if (c975330bNYLIZJ3 != null && (mapLIZIZ3 = c975330bNYLIZJ3.LIZIZ()) != null && (obj2 = mapLIZIZ3.get("has_more")) != null && (num2 = NumberOperationKt.toInt(obj2)) != null && num2.intValue() == -1 && (c975330bNYLIZJ2 = currentPageModel.LIZJ()) != null && (mapLIZIZ4 = c975330bNYLIZJ2.LIZIZ()) != null) {
            mapLIZIZ4.remove("has_more");
        }
        C975330bNY c975330bNYLIZJ4 = currentPageModel.LIZJ();
        if (c975330bNYLIZJ4 != null && (mapLIZIZ = c975330bNYLIZJ4.LIZIZ()) != null && (obj = mapLIZIZ.get("feed_start_position")) != null && (num = NumberOperationKt.toInt(obj)) != null && num.intValue() == -1 && (c975330bNYLIZJ = currentPageModel.LIZJ()) != null && (mapLIZIZ2 = c975330bNYLIZJ.LIZIZ()) != null) {
            mapLIZIZ2.remove("feed_start_position");
        }
    }
}
