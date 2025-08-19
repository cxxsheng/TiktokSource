package com.ss.android.ugc.aweme.watchlater.service;

import X.C5620020x;
import X.C565360Lzf;
import X.C565370Lzg;
import Y.ACallableS400S0100000_13;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.watchlater.network.api.WatchLaterApi;
import com.ss.android.ugc.aweme.watchlater.network.model.response.WatchLaterStruct;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class WatchLaterNetApiServiceImpl implements IWatchLaterNetApiService {
    public static volatile WatchLaterNetApiServiceImpl LIZ;

    public static WatchLaterNetApiServiceImpl LJFF() {
        if (LIZ == null) {
            synchronized (WatchLaterNetApiServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new WatchLaterNetApiServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.watchlater.service.IWatchLaterNetApiService
    public final Task<WatchLaterStruct> LIZ(Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Task<WatchLaterStruct> taskCallInBackground = Task.callInBackground(new ACallableS400S0100000_13((Map) params, 24));
        Intrinsics.checkNotNullExpressionValue(taskCallInBackground, "callInBackground(...)");
        return taskCallInBackground;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    @Override // com.ss.android.ugc.aweme.watchlater.service.IWatchLaterNetApiService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.util.Map<java.lang.String, ? extends java.lang.Object> r8, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.watchlater.service.WatchLaterNetApiServiceImpl$getWatchLaterData$1
            if (r0 == 0) goto L57
            r6 = r9
            com.ss.android.ugc.aweme.watchlater.service.WatchLaterNetApiServiceImpl$getWatchLaterData$1 r6 = (com.ss.android.ugc.aweme.watchlater.service.WatchLaterNetApiServiceImpl$getWatchLaterData$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L57
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 0
            r3 = 2
            r2 = 1
            if (r0 == 0) goto L27
            if (r0 == r2) goto L3e
            if (r0 != r3) goto L5d
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            return r1
        L27:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.watchlater.service.WatchLaterNetApiServiceImpl$getWatchLaterData$watchLaterDataFlow$1 r0 = new com.ss.android.ugc.aweme.watchlater.service.WatchLaterNetApiServiceImpl$getWatchLaterData$watchLaterDataFlow$1
            r0.<init>(r4)
            r6.L$0 = r8
            r6.label = r2
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r6)
            if (r1 != r5) goto L45
            return r5
        L3e:
            java.lang.Object r8 = r6.L$0
            java.util.Map r8 = (java.util.Map) r8
            kotlin.ResultKt.throwOnFailure(r1)
        L45:
            X.0Lyv r1 = (X.AbstractC564900Lyv) r1
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>(r8)
            r6.L$0 = r4
            r6.label = r3
            java.lang.Object r1 = r1.il1(r0, r6)
            if (r1 != r5) goto L26
            return r5
        L57:
            com.ss.android.ugc.aweme.watchlater.service.WatchLaterNetApiServiceImpl$getWatchLaterData$1 r6 = new com.ss.android.ugc.aweme.watchlater.service.WatchLaterNetApiServiceImpl$getWatchLaterData$1
            r6.<init>(r7, r9)
            goto L12
        L5d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.watchlater.service.WatchLaterNetApiServiceImpl.LIZIZ(java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.ss.android.ugc.aweme.watchlater.service.IWatchLaterNetApiService
    public final Object LIZJ(Map<String, ? extends Object> map, Continuation<? super WatchLaterStruct> continuation) {
        String string;
        int iIntValue;
        Integer num;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object obj = linkedHashMap.get("aid");
        if (obj == null || (string = obj.toString()) == null) {
            string = "";
        }
        Object obj2 = linkedHashMap.get("action_type");
        if ((obj2 instanceof Integer) && (num = (Integer) obj2) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 1;
        }
        C565360Lzf c565360LzfLIZ = C565370Lzg.LIZ(map);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put(string, c565360LzfLIZ);
        C5620020x c5620020x = new C5620020x(linkedHashMap2, iIntValue);
        WatchLaterApi.LIZ.getClass();
        return WatchLaterApi.Companion.LIZJ.upsertWatchLaterData(c5620020x, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0060 A[SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.watchlater.service.IWatchLaterNetApiService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(java.util.List r10, kotlin.coroutines.Continuation r11) {
        /*
            r9 = this;
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.util.Iterator r8 = r10.iterator()
        L9:
            boolean r0 = r8.hasNext()
            r5 = 1
            if (r0 == 0) goto L69
            java.lang.Object r3 = r8.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = (com.ss.android.ugc.aweme.feed.model.Aweme) r3
            com.ss.ugc.aweme.PlayProgressStruct r0 = r3.playProgress
            r7 = 0
            if (r0 == 0) goto L67
            int r6 = r0.watchTimes
            if (r6 != 0) goto L26
        L1f:
            boolean r0 = X.C565300LzZ.LIZ(r3)
            if (r0 == 0) goto L26
            r6 = 1
        L26:
            r0 = 3
            kotlin.Pair[] r4 = new kotlin.Pair[r0]
            com.ss.ugc.aweme.PlayProgressStruct r0 = r3.playProgress
            if (r0 == 0) goto L64
            long r0 = r0.playProgress
        L2f:
            java.lang.Long r1 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r0)
            java.lang.String r0 = "play_duration"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r4[r7] = r0
            java.lang.String r1 = "loop_status"
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r6)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r4[r5] = r0
            java.lang.String r1 = "from_source"
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r5)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 2
            r4[r0] = r1
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r4)
            java.lang.String r0 = r3.getAid()
            if (r0 != 0) goto L60
            java.lang.String r0 = ""
        L60:
            r2.put(r0, r1)
            goto L9
        L64:
            r0 = 0
            goto L2f
        L67:
            r6 = 0
            goto L1f
        L69:
            X.020x r1 = new X.020x
            r1.<init>(r2, r5)
            com.ss.android.ugc.aweme.watchlater.network.api.WatchLaterApi$Companion r0 = com.ss.android.ugc.aweme.watchlater.network.api.WatchLaterApi.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.watchlater.network.api.WatchLaterApi r0 = com.ss.android.ugc.aweme.watchlater.network.api.WatchLaterApi.Companion.LIZJ
            java.lang.Object r0 = r0.upsertWatchLaterData(r1, r11)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.watchlater.service.WatchLaterNetApiServiceImpl.LIZLLL(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.097W] */
    @Override // com.ss.android.ugc.aweme.watchlater.service.IWatchLaterNetApiService
    public final Object LJ(Map<String, ? extends Object> map, Continuation<? super WatchLaterStruct> continuation) {
        final List listEmptyList;
        final List listEmptyList2;
        final int iIntValue;
        Integer num;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object obj = linkedHashMap.get("remove_item_ids");
        if (!(obj instanceof List) || (listEmptyList = (List) obj) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Object obj2 = linkedHashMap.get("exempt_item_ids");
        if (!(obj2 instanceof List) || (listEmptyList2 = (List) obj2) == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        Object obj3 = linkedHashMap.get("remove_type");
        if ((obj3 instanceof Integer) && (num = (Integer) obj3) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        ?? r1 = new Object(listEmptyList, listEmptyList2, iIntValue) { // from class: X.097W

            @SerializedName("remove_item_ids")
            public final List<String> LIZ;

            @SerializedName("exempt_item_ids")
            public final List<String> LIZIZ;

            @SerializedName("remove_type")
            public final int LIZJ;

            public final boolean equals(Object obj4) {
                if (this == obj4) {
                    return true;
                }
                if (!(obj4 instanceof C097W)) {
                    return false;
                }
                C097W c097w = (C097W) obj4;
                return Intrinsics.areEqual(this.LIZ, c097w.LIZ) && Intrinsics.areEqual(this.LIZIZ, c097w.LIZIZ) && this.LIZJ == c097w.LIZJ;
            }

            public final int hashCode() {
                int iHashCode = this.LIZ.hashCode() * 31;
                List<String> list = this.LIZIZ;
                return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.LIZJ;
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("WatchLaterRemoveBody(removeIds=");
                sb.append(this.LIZ);
                sb.append(", exemptIds=");
                sb.append(this.LIZIZ);
                sb.append(", removeType=");
                sb.append(this.LIZJ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                Intrinsics.checkNotNullParameter(listEmptyList, "removeIds");
                this.LIZ = listEmptyList;
                this.LIZIZ = listEmptyList2;
                this.LIZJ = iIntValue;
            }
        };
        WatchLaterApi.LIZ.getClass();
        return WatchLaterApi.Companion.LIZJ.removeVideoInWatchLater(r1, continuation);
    }
}
