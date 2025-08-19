package com.ss.android.ugc.aweme.discover.model.suggest;

import X.C0ZDV;
import X.C1166270gLW;
import X.C1166450gLo;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.SearchSugResponse;
import com.ss.android.ugc.aweme.search.mob.MaskSugClickMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SuggestViewModel extends ViewModel {
    public static final Companion Companion = new Companion();
    public final Lazy suggestResponse$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(206));
    public final List<List<SearchSugEntity>> sugEntityHistory = new ArrayList();
    public final Queue<List<SearchSugEntity>> sugVirtualHistory = new LinkedList();
    public final Queue<String> sugVirtualRequestIds = new LinkedList();
    public final NextLiveData<Integer> sugEnterType = new NextLiveData<>();
    public final NextLiveData<Long> sugLeaveTime = new NextLiveData<>();
    public final Lazy sugCache$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(205));

    public static final class Companion {
    }

    public final NextLiveData<Integer> bl1() {
        return this.sugEnterType;
    }

    public final List<List<SearchSugEntity>> cl1() {
        return this.sugEntityHistory;
    }

    public final NextLiveData<Long> dl1() {
        return this.sugLeaveTime;
    }

    public final void Zk1() {
        this.sugVirtualHistory.clear();
        this.sugVirtualRequestIds.clear();
    }

    public final C1166450gLo al1() {
        return (C1166450gLo) this.sugCache$delegate.getValue();
    }

    public final NextLiveData<SearchSugResponse> el1() {
        return (NextLiveData) this.suggestResponse$delegate.getValue();
    }

    public final void gl1(C0ZDV c0zdv) {
        String str;
        String groupId;
        String enterSearchFrom;
        String id;
        if (!this.sugVirtualHistory.isEmpty() && this.sugVirtualHistory.size() == this.sugVirtualRequestIds.size()) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList(this.sugVirtualHistory);
            ArrayList arrayList4 = new ArrayList(this.sugVirtualRequestIds);
            int size = arrayList3.size();
            int i = 0;
            while (true) {
                str = "";
                groupId = null;
                if (i >= size) {
                    break;
                }
                List<SearchSugEntity> list = (List) arrayList3.get(i);
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                for (SearchSugEntity searchSugEntity : list) {
                    arrayList5.add(searchSugEntity.LIZ());
                    Word wordLJI = searchSugEntity.LJI();
                    if (wordLJI == null || (id = wordLJI.getId()) == null) {
                        id = "";
                    }
                    arrayList6.add(id);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append((String) arrayList4.get(i));
                sb.append(':');
                sb.append(arrayList5);
                arrayList.add(StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((String) arrayList4.get(i));
                sb2.append(':');
                sb2.append(arrayList6);
                arrayList2.add(StringBuilderCache.release(sb2));
                i++;
            }
            MaskSugClickMobEvent maskSugClickMobEvent = new MaskSugClickMobEvent();
            SearchEnterParam searchEnterParam = c0zdv.LJI;
            if (searchEnterParam != null && (enterSearchFrom = searchEnterParam.getEnterSearchFrom()) != null) {
                str = enterSearchFrom;
            }
            maskSugClickMobEvent.LJJIJIIJI(str);
            SearchEnterParam searchEnterParam2 = c0zdv.LJI;
            if (searchEnterParam2 != null) {
                groupId = searchEnterParam2.getGroupId();
            }
            maskSugClickMobEvent.LJJIJIL(groupId);
            maskSugClickMobEvent.LJJI("masked_sug_keywords", arrayList.toString());
            maskSugClickMobEvent.LJJI("masked_sug_gids", arrayList2.toString());
            maskSugClickMobEvent.LJJLL(c0zdv.LJFF);
            maskSugClickMobEvent.LJJZ(c0zdv.LIZJ);
            maskSugClickMobEvent.LJJI("sug_session_id", C1166270gLW.LIZ());
            maskSugClickMobEvent.post();
        }
    }

    public final void Yk1(String sugVirtualRequestId, List sugVirtualList) {
        Intrinsics.checkNotNullParameter(sugVirtualList, "sugVirtualList");
        Intrinsics.checkNotNullParameter(sugVirtualRequestId, "sugVirtualRequestId");
        this.sugVirtualHistory.offer(sugVirtualList);
        this.sugVirtualRequestIds.offer(sugVirtualRequestId);
        if (this.sugVirtualHistory.size() > 10) {
            this.sugVirtualHistory.remove();
        }
        if (this.sugVirtualRequestIds.size() > 10) {
            this.sugVirtualRequestIds.remove();
        }
    }

    public final void fl1(String str, String str2) {
        String id;
        if (!this.sugVirtualHistory.isEmpty() && this.sugVirtualHistory.size() == this.sugVirtualRequestIds.size()) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList(this.sugVirtualHistory);
            ArrayList arrayList4 = new ArrayList(this.sugVirtualRequestIds);
            int size = arrayList3.size();
            for (int i = 0; i < size; i++) {
                List<SearchSugEntity> list = (List) arrayList3.get(i);
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                for (SearchSugEntity searchSugEntity : list) {
                    arrayList5.add(searchSugEntity.LIZ());
                    Word wordLJI = searchSugEntity.LJI();
                    if (wordLJI == null || (id = wordLJI.getId()) == null) {
                        id = "";
                    }
                    arrayList6.add(id);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append((String) arrayList4.get(i));
                sb.append(':');
                sb.append(arrayList5);
                arrayList.add(StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((String) arrayList4.get(i));
                sb2.append(':');
                sb2.append(arrayList6);
                arrayList2.add(StringBuilderCache.release(sb2));
            }
            MaskSugClickMobEvent maskSugClickMobEvent = new MaskSugClickMobEvent();
            maskSugClickMobEvent.LJJIJIIJI(str);
            maskSugClickMobEvent.LJJIJIL(str2);
            maskSugClickMobEvent.LJJI("masked_sug_keywords", arrayList.toString());
            maskSugClickMobEvent.LJJI("masked_sug_gids", arrayList2.toString());
            maskSugClickMobEvent.LJJI("sug_session_id", C1166270gLW.LIZ());
            maskSugClickMobEvent.post();
        }
    }
}
