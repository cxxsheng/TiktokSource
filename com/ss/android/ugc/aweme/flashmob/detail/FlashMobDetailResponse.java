package com.ss.android.ugc.aweme.flashmob.detail;

import X.C1335690kkm;
import X.C1337950koQ;
import X.C1338210koq;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes22.dex */
public final class FlashMobDetailResponse extends BaseResponse {
    public static final C1335690kkm Companion = new C1335690kkm();

    @SerializedName("aweme_list")
    public List<? extends Aweme> awemeList;

    @SerializedName("collect_status")
    public int collectStatus = FlashMobCollectStatus.DEFAULT.getStatus();

    @SerializedName("cursor")
    public long cursor;

    @SerializedName("flash_mob_aweme_list")
    public List<FlashMobItem> flashMobList;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("tag_list")
    public List<String> hotList;

    @SerializedName("interest_data_list")
    public List<C1338210koq> interestListData;

    @SerializedName("schema")
    public String joinFlashMobSchema;

    public final List<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public final int getCollectStatus() {
        return this.collectStatus;
    }

    public final long getCursor() {
        return this.cursor;
    }

    public final List<FlashMobItem> getFlashMobList() {
        return this.flashMobList;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final List<String> getHotList() {
        return this.hotList;
    }

    public final List<C1338210koq> getInterestListData() {
        return this.interestListData;
    }

    public final String getJoinFlashMobSchema() {
        return this.joinFlashMobSchema;
    }

    public final void combineAwemeListAndFlashMobList() {
        List listFilterNotNull;
        List listFilterNotNull2;
        boolean z;
        Integer numValueOf;
        Integer numValueOf2;
        List<? extends Aweme> list = this.awemeList;
        Integer numValueOf3 = null;
        if (list != null) {
            listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list);
        } else {
            listFilterNotNull = null;
        }
        List<FlashMobItem> list2 = this.flashMobList;
        if (list2 != null) {
            listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull(list2);
        } else {
            listFilterNotNull2 = null;
        }
        if (listFilterNotNull2 != null && (!listFilterNotNull2.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1337950koQ c1337950koQ = C1337950koQ.LIZIZ;
            ToolsLogUtil.d(c1337950koQ, "combineAwemeListAndFlashMobList | start(flashMobList -> awemeList)");
            Companion.getClass();
            List<? extends Aweme> listLIZ = C1335690kkm.LIZ(listFilterNotNull2);
            if (listLIZ != null && (!listLIZ.isEmpty())) {
                this.awemeList = listLIZ;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("combineAwemeListAndFlashMobList | end(flashMobList -> awemeList) | awemeList(");
            List<? extends Aweme> list3 = this.awemeList;
            if (list3 != null) {
                numValueOf2 = Integer.valueOf(list3.size());
            } else {
                numValueOf2 = null;
            }
            sb.append(numValueOf2);
            sb.append(") flashMobList(");
            List<FlashMobItem> list4 = this.flashMobList;
            if (list4 != null) {
                numValueOf3 = Integer.valueOf(list4.size());
            }
            sb.append(numValueOf3);
            sb.append(')');
            ToolsLogUtil.d(c1337950koQ, StringBuilderCache.release(sb));
            return;
        }
        if (listFilterNotNull == null || !(!listFilterNotNull.isEmpty())) {
            return;
        }
        ToolsLogUtil.d(C1337950koQ.LIZIZ, "combineAwemeListAndFlashMobList | start(awemeList -> flashMobList)");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
        Iterator it = listFilterNotNull.iterator();
        while (it.hasNext()) {
            arrayList.add(new FlashMobItem(1, (Aweme) it.next(), null));
        }
        if (!arrayList.isEmpty()) {
            this.flashMobList = arrayList;
        }
        C1337950koQ c1337950koQ2 = C1337950koQ.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("combineAwemeListAndFlashMobList | end(awemeList -> flashMobList) | awemeList(");
        List<? extends Aweme> list5 = this.awemeList;
        if (list5 != null) {
            numValueOf = Integer.valueOf(list5.size());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        sb2.append(") flashMobList(");
        List<FlashMobItem> list6 = this.flashMobList;
        if (list6 != null) {
            numValueOf3 = Integer.valueOf(list6.size());
        }
        sb2.append(numValueOf3);
        sb2.append(')');
        ToolsLogUtil.d(c1337950koQ2, StringBuilderCache.release(sb2));
    }

    public final void setAwemeList(List<? extends Aweme> list) {
        this.awemeList = list;
    }

    public final void setCollectStatus(int i) {
        this.collectStatus = i;
    }

    public final void setCursor(long j) {
        this.cursor = j;
    }

    public final void setFlashMobList(List<FlashMobItem> list) {
        this.flashMobList = list;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setHotList(List<String> list) {
        this.hotList = list;
    }

    public final void setInterestListData(List<C1338210koq> list) {
        this.interestListData = list;
    }

    public final void setJoinFlashMobSchema(String str) {
        this.joinFlashMobSchema = str;
    }
}
