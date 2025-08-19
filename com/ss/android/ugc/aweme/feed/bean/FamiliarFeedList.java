package com.ss.android.ugc.aweme.feed.bean;

import X.C1023370cd2;
import X.C1024430cek;
import X.InterfaceC1290090jZE;
import X.InterfaceC1921550zzi;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FamiliarFeedList extends BaseResponse implements InterfaceC1290090jZE, InterfaceC1921550zzi {

    @SerializedName("cursor")
    public long a;

    @SerializedName("level")
    public int b;

    @SerializedName("has_more")
    public int c;

    @SerializedName("data")
    public List<FamiliarFeed> d;

    @SerializedName("log_pb")
    public LogPbBean e;

    @SerializedName("recommend_user_cursor")
    public int f;

    @SerializedName("last_view")
    public C1024430cek g;

    @SerializedName("friend_update_count")
    public int h;

    @SerializedName("familiar_tolerate")
    public C1023370cd2 i;

    @SerializedName("toast")
    public String j;

    @SerializedName("cache_timestamp")
    public long k;

    @SerializedName("local_cache_timestamp")
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public transient String f9800m;
    public transient List<FamiliarFeed> n;

    public final List<FamiliarFeed> LJJLIIJ() {
        return this.d;
    }

    public final long LJJLJLI() {
        return this.k;
    }

    public final C1023370cd2 LJJLL() {
        return this.i;
    }

    public final int LJJZ() {
        return this.h;
    }

    public final long LJJZZI() {
        return this.l;
    }

    public final int LJJZZIII() {
        return this.f;
    }

    public final long getCursor() {
        return this.a;
    }

    public final int getHasMore() {
        return this.c;
    }

    public final List<FamiliarFeed> getItems() {
        return this.d;
    }

    public final C1024430cek getLastViewData() {
        return this.g;
    }

    public final int getLevel() {
        return this.b;
    }

    public final LogPbBean getLogPb() {
        return this.e;
    }

    public final String getToast() {
        return this.j;
    }

    public final boolean isHasMore() {
        if (this.c == 1) {
            return true;
        }
        return false;
    }

    public final boolean LJLI() {
        if (this.k != 0) {
            return true;
        }
        return false;
    }

    public final boolean isEmpty() {
        List<FamiliarFeed> list = this.d;
        if (list == null || list.size() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1921550zzi
    public final Integer size() {
        List<FamiliarFeed> list = this.d;
        if (list != null) {
            return Integer.valueOf(list.size());
        }
        return null;
    }

    public final String LJJLJ() {
        String strJoinToString$default;
        List<FamiliarFeed> list = this.d;
        if (list == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, null, "{", "}", 0, null, AFLambdaS380S0000000_22.get$arr$(152), 25, null)) == null) {
            return "null list";
        }
        return strJoinToString$default;
    }

    @Override // X.InterfaceC1921550zzi
    public final List<Aweme> getAwemeList() {
        List<FamiliarFeed> list = this.d;
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((BaseFlowFeed) it.next()).getAweme());
            }
            return arrayList;
        }
        return null;
    }

    public final void LJLIL(C1023370cd2 c1023370cd2) {
        this.i = c1023370cd2;
    }

    public final void LJLILLLLZI(long j) {
        this.l = j;
    }

    public final void LJLJJI(int i) {
        this.f = i;
    }

    public final void setCursor(long j) {
        this.a = j;
    }

    public final void setHasMore(int i) {
        this.c = i;
    }

    @Override // X.InterfaceC1290090jZE
    public final void setJsonData(String str) {
        this.f9800m = str;
    }

    public final void setLastViewData(C1024430cek c1024430cek) {
        this.g = c1024430cek;
    }

    public final void setLevel(int i) {
        this.b = i;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.e = logPbBean;
    }

    public final void LJJLIIIJLLLLLLLZ(Collection<? extends FamiliarFeed> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        List<FamiliarFeed> list = this.d;
        if (list != null) {
            list.addAll(items);
        }
    }

    public final void LJLIIL(Function1<? super FamiliarFeed, Boolean> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        List<FamiliarFeed> list = this.d;
        if (list != null) {
            CollectionsKt__MutableCollectionsKt.removeAll((List) list, (Function1) block);
        }
    }

    public final void setItems(List<? extends FamiliarFeed> list) {
        List<FamiliarFeed> mutableList;
        if (list != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        } else {
            mutableList = null;
        }
        this.d = mutableList;
    }

    @Override // X.InterfaceC1921550zzi
    public final void LJJIL(Function2<? super Integer, ? super Aweme, Boolean> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        List<FamiliarFeed> list = this.d;
        if (list != null) {
            CollectionsKt__MutableCollectionsKt.removeAll((List) list, (Function1) new ALambdaS885S0100000_1(block, (Function2<? super Integer, ? super Aweme, Boolean>) 150));
        }
    }

    public final void LJJLIIIJLJLI(int i, FamiliarFeed familiarFeed) {
        List<FamiliarFeed> list;
        if (familiarFeed == null) {
            return;
        }
        List<FamiliarFeed> list2 = this.d;
        int size = 0;
        if (list2 == null || list2.isEmpty()) {
            this.d = new ArrayList();
        }
        if (i >= 0) {
            List<FamiliarFeed> list3 = this.d;
            if (list3 != null) {
                size = list3.size();
            }
            if (i <= size && (list = this.d) != null) {
                list.add(i, familiarFeed);
            }
        }
    }
}
