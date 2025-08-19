package com.ss.android.ugc.aweme.hotspot.hotsearch.comment;

import X.C0XH1;
import X.C859310Xgc;
import X.C859350Xgg;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder;
import com.bytedance.ies.ezlist.paging.EzPagingResult;
import com.bytedance.ies.ezlist.paging.EzPagingSource;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.AdditionalInfoStruct;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotFlowCardInfoStruct;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotFlowCardItem;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.intent.HotSearchCommentParam;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes14.dex */
public final class HotSearchCommentListPagingSource implements EzPagingSource<Long, HotFlowCardItem> {
    public final C859310Xgc a;
    public final HashSet<String> b;
    public boolean c;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchCommentListPagingSource", f = "HotSearchCommentListViewModel.kt", i = {0}, l = {154}, m = "loadMore", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchCommentListPagingSource$loadMore$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HotSearchCommentListPagingSource.this.loadMore(null, this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchCommentListPagingSource", f = "HotSearchCommentListViewModel.kt", i = {0, 0, 0, 1, 1, 1}, l = {84, 106}, m = "refresh", n = {"this", "param", "cursor", "this", "result", "cursor"}, s = {"L$0", "L$1", "J$0", "L$0", "L$1", "J$0"})
    /* renamed from: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchCommentListPagingSource$refresh$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2431351 extends ContinuationImpl {
        public long J$0;
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public C2431351(Continuation<? super C2431351> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HotSearchCommentListPagingSource.this.refresh(null, this);
        }
    }

    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    public final Object getKey() {
        return EzPagingSource.DefaultImpls.getKey(this);
    }

    public HotSearchCommentListPagingSource(C859310Xgc vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.a = vm;
        this.b = new HashSet<>();
    }

    public final List<HotFlowCardItem> LIZIZ(ArrayList<HotFlowCardItem> arrayList) {
        Integer cardType;
        Comment comment;
        String cid;
        String cid2;
        Comment comment2;
        HotFlowCardInfoStruct data;
        Comment comment3;
        String cid3;
        if (arrayList != null) {
            Iterator<HotFlowCardItem> it = arrayList.iterator();
            while (it != null && it.hasNext()) {
                HotFlowCardItem next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                HotFlowCardItem hotFlowCardItem = next;
                HashMap<Integer, KClass<? extends EzViewHolder<HotFlowCardItem>>> map = C859350Xgg.LIZ;
                Set<Integer> setKeySet = C859350Xgg.LIZ.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                if (CollectionsKt___CollectionsKt.contains(setKeySet, hotFlowCardItem.getCardType()) && ((cardType = hotFlowCardItem.getCardType()) == null || cardType.intValue() != 5 || ((data = hotFlowCardItem.getData()) != null && (comment3 = data.getComment()) != null && (cid3 = comment3.getCid()) != null && cid3.length() != 0))) {
                    Integer cardType2 = hotFlowCardItem.getCardType();
                    if (cardType2 != null && cardType2.intValue() == 5) {
                        HashSet<String> hashSet = this.b;
                        HotFlowCardInfoStruct data2 = hotFlowCardItem.getData();
                        if (data2 != null && (comment2 = data2.getComment()) != null) {
                            cid2 = comment2.getCid();
                        } else {
                            cid2 = null;
                        }
                        if (CollectionsKt___CollectionsKt.contains(hashSet, cid2)) {
                        }
                    }
                    HotFlowCardInfoStruct data3 = hotFlowCardItem.getData();
                    if (data3 != null && (comment = data3.getComment()) != null && (cid = comment.getCid()) != null) {
                        this.b.add(cid);
                    }
                }
                it.remove();
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    public final Object loadLatest(C0XH1<Long> c0xh1, Continuation<? super EzPagingResult<Long, HotFlowCardItem>> continuation) {
        EzPagingResult.Companion.getClass();
        return EzPagingResult.Companion.LIZ();
    }

    public static void LIZ(AdditionalInfoStruct additionalInfoStruct, HotSearchCommentParam hotSearchCommentParam) {
        if (hotSearchCommentParam != null) {
            Long discussingPv = hotSearchCommentParam.getDiscussingPv();
            if (discussingPv != null) {
                long jLongValue = discussingPv.longValue();
                if (jLongValue > 0) {
                    additionalInfoStruct.setDiscussingPV(Long.valueOf(jLongValue));
                }
            }
            String hotspotDesc = hotSearchCommentParam.getHotspotDesc();
            if (hotspotDesc == null) {
                hotspotDesc = "";
            }
            if (hotspotDesc.length() > 0) {
                additionalInfoStruct.setHotspotDesc(hotspotDesc);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0143  */
    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadMore(X.C0XH1<java.lang.Long> r15, kotlin.coroutines.Continuation<? super com.bytedance.ies.ezlist.paging.EzPagingResult<java.lang.Long, com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotFlowCardItem>> r16) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchCommentListPagingSource.loadMore(X.0XH1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004a  */
    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object refresh(X.C0XH1<java.lang.Long> r16, kotlin.coroutines.Continuation<? super com.bytedance.ies.ezlist.paging.EzPagingResult<java.lang.Long, com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotFlowCardItem>> r17) {
        /*
            Method dump skipped, instructions count: 565
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchCommentListPagingSource.refresh(X.0XH1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
