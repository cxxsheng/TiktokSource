package com.ss.android.ugc.aweme.feed.detail.music;

import X.C1337670kny;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.MusicAwemeList;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes54.dex */
public final class MusicDetailAwemeDataExtension extends CommonDataExtension<DetailFeedParam, List<? extends Aweme>> {
    public long cursor;
    public final HashSet<String> awemeIdList = new HashSet<>();
    public final AtomicBoolean hasMore = new AtomicBoolean(true);

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return this.hasMore.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> queryAwemeListByIds() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r5.getFeedParam()
            java.lang.String r4 = r0.getIds()
            r3 = 0
            if (r4 == 0) goto L2a
            r2 = 91
            r1 = 2
            r0 = 0
            boolean r0 = kotlin.text.StringsKt.contains$default(r4, r2, r3, r1, r0)
            if (r0 != 0) goto L2c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            r1.append(r4)
            r0 = 93
            r1.append(r0)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r4 != 0) goto L2c
        L2a:
            java.lang.String r4 = ""
        L2c:
            int r0 = r4.length()
            if (r0 != 0) goto L37
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        L37:
            X.0FWR r0 = new X.0FWR
            r0.<init>()
            com.ss.android.ugc.aweme.DetailFeedService r3 = com.ss.android.ugc.aweme.DetailFeedServiceImpl.LIZ()
            if (r3 == 0) goto L55
            java.lang.String r2 = r0.LIZ
            java.lang.String r1 = r0.LIZIZ
            java.lang.String r0 = r0.LIZJ
            com.ss.android.ugc.aweme.detail.model.BatchDetailList r0 = r3.queryBatchAweme(r4, r2, r1, r0)
            if (r0 == 0) goto L55
            java.util.List r0 = r0.getItems()
            if (r0 == 0) goto L55
            return r0
        L55:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.detail.music.MusicDetailAwemeDataExtension.queryAwemeListByIds():java.util.List");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        List<? extends Aweme> injectData = getInjectData();
        if (injectData != null) {
            Iterator<T> it = injectData.iterator();
            while (it.hasNext()) {
                String aid = ((Aweme) it.next()).getAid();
                if (aid != null) {
                    this.awemeIdList.add(aid);
                }
            }
        }
        String ids = getFeedParam().getIds();
        if (ids != null && ids.length() != 0) {
            HashSet<String> hashSet = this.awemeIdList;
            String ids2 = getFeedParam().getIds();
            Intrinsics.checkNotNullExpressionValue(ids2, "getIds(...)");
            hashSet.addAll(StringsKt__StringsKt.split$default((CharSequence) ids2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
        }
        return (List) getInjectData();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doLoadMore(Continuation<? super List<? extends Aweme>> continuation) {
        return requestMusicDetail(false, continuation);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doRefresh(Continuation<? super List<? extends Aweme>> continuation) {
        String ids = getFeedParam().getIds();
        if (ids != null && ids.length() != 0) {
            return queryAwemeListByIds();
        }
        return requestMusicDetail(true, continuation);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    public final Object requestMusicDetail(boolean z, Continuation<? super List<? extends Aweme>> continuation) {
        boolean z2;
        String musicId = getFeedParam().getMusicId();
        boolean z3 = false;
        if (musicId != null && !StringsKt__StringsKt.isBlank(musicId)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            this.hasMore.set(false);
            this.cursor = 0L;
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (z) {
            this.cursor = 0L;
            this.hasMore.set(true);
        }
        C1337670kny c1337670kny = C1337670kny.LIZIZ;
        String musicId2 = getFeedParam().getMusicId();
        Intrinsics.checkNotNull(musicId2);
        MusicAwemeList musicAwemeListLJI = c1337670kny.LJI((int) this.cursor, musicId2);
        ArrayList arrayList = new ArrayList();
        List<Aweme> items = musicAwemeListLJI.getItems();
        if (items != null) {
            for (Aweme aweme : items) {
                String aid = aweme.getAid();
                if (aid != null && aid.length() != 0) {
                    HashSet<String> hashSet = this.awemeIdList;
                    String aid2 = aweme.getAid();
                    Intrinsics.checkNotNull(aid2);
                    if (hashSet.contains(aid2)) {
                    }
                }
                arrayList.add(aweme);
                HashSet<String> hashSet2 = this.awemeIdList;
                String aid3 = aweme.getAid();
                if (aid3 == null) {
                    aid3 = "";
                }
                hashSet2.add(aid3);
            }
        }
        AtomicBoolean atomicBoolean = this.hasMore;
        if (musicAwemeListLJI.getHasMore() == 1) {
            z3 = true;
        }
        atomicBoolean.set(z3);
        this.cursor = musicAwemeListLJI.getCursor();
        return arrayList;
    }
}
