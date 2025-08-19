package com.bytedance.android.shopping.commentv3.data;

import X.C0DOI;
import X.C15S3;
import X.C15SW;
import X.C15SY;
import X.C20562315Ri;
import Y.AConsumerS129S0100000_42;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.commentv3.action.handler.tracker.EntranceType;
import com.bytedance.android.shopping.commentv3.action.handler.tracker.EventName;
import com.bytedance.android.shopping.commentv3.data.interfaces.CommentGroup;
import com.bytedance.android.shopping.commentv3.data.interfaces.CommentGroupList;
import com.bytedance.android.shopping.commentv3.data.interfaces.CommentResponse;
import com.bytedance.android.shopping.commentv3.data.interfaces.ICommentFetchApi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS23S1110000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CommentCachePool {
    public CommentResponse LIZIZ;
    public boolean LIZLLL;
    public boolean LJ;
    public C20562315Ri LJI;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(20));
    public final Map<String, C15SW> LIZJ = new LinkedHashMap();
    public String LJFF = "";

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RequestStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RequestStatus[] $VALUES;
        public static final RequestStatus STATUS_DEFAULT;
        public static final RequestStatus STATUS_READY;
        public static final RequestStatus STATUS_REQUESTING;
        public final int status;

        public static EnumEntries<RequestStatus> getEntries() {
            return $ENTRIES;
        }

        public final int getStatus() {
            return this.status;
        }

        public static RequestStatus[] values() {
            return (RequestStatus[]) $VALUES.clone();
        }

        static {
            RequestStatus requestStatus = new RequestStatus("STATUS_DEFAULT", 0, -1);
            STATUS_DEFAULT = requestStatus;
            RequestStatus requestStatus2 = new RequestStatus("STATUS_REQUESTING", 1, 0);
            STATUS_REQUESTING = requestStatus2;
            RequestStatus requestStatus3 = new RequestStatus("STATUS_READY", 2, 1);
            STATUS_READY = requestStatus3;
            RequestStatus[] requestStatusArr = {requestStatus, requestStatus2, requestStatus3};
            $VALUES = requestStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(requestStatusArr);
        }

        public static RequestStatus valueOf(String str) {
            return (RequestStatus) Enum.valueOf(RequestStatus.class, str);
        }

        public RequestStatus(String str, int i, int i2) {
            this.status = i2;
        }
    }

    public final void LIZJ(boolean z) {
        if (z) {
            if (!this.LIZLLL) {
                C0DOI.LJFF(this.LJFF).LJ("same_comments_api_duration");
                this.LIZLLL = true;
                return;
            }
            return;
        }
        if (this.LJ) {
            return;
        }
        C0DOI.LJFF(this.LJFF).LJ("comments_api_duration");
        this.LJ = true;
    }

    public final void LIZLLL(boolean z) {
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("CommentCachePool");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("monitorApiDurationStart, isSimilarRequest:");
        sb.append(z);
        eCLoggerTag.i(StringBuilderCache.release(sb));
        if (z) {
            if (!this.LIZLLL) {
                C0DOI.LJFF(this.LJFF).LIZIZ("same_comments_api_duration");
            }
        } else {
            if (this.LJ) {
                return;
            }
            C0DOI.LJFF(this.LJFF).LIZIZ("comments_api_duration");
        }
    }

    public final void LIZIZ(boolean z, String str, CommentResponse commentResponse, Throwable th) {
        EventName eventName;
        String message;
        CommentResponse commentResponse2;
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("CommentCachePool");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleResponse, cacheKey: ");
        sb.append(str);
        sb.append(", success: ");
        sb.append(z);
        eCLoggerTag.i(StringBuilderCache.release(sb));
        C20562315Ri c20562315Ri = this.LJI;
        if (th != null) {
            eventName = EventName.ERROR;
        } else {
            eventName = EventName.STATE;
        }
        String event = eventName.getEvent();
        String type = EntranceType.FETCH_COMMENT_LIST.getType();
        Pair[] pairArr = new Pair[1];
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("class:CommentCachePool, method:handleResponse, info: success:");
        sb2.append(z);
        sb2.append(", cacheKey:");
        sb2.append(str);
        sb2.append(", throwable: ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb2.append(message);
        pairArr[0] = TuplesKt.to("message", StringBuilderCache.release(sb2));
        C15S3.LIZ(c20562315Ri, event, type, MapsKt__MapsKt.mutableMapOf(pairArr), null, null, ReportExperiment.MASK_REPORT);
        C15SW c15sw = (C15SW) ((LinkedHashMap) this.LIZJ).get(str);
        if (c15sw != null) {
            c15sw.LIZ = RequestStatus.STATUS_READY.getStatus();
            if (z) {
                commentResponse2 = commentResponse;
            } else {
                commentResponse2 = null;
            }
            c15sw.LIZIZ = commentResponse2;
            Function2<? super Boolean, ? super CommentResponse, Unit> function2 = c15sw.LIZJ;
            if (function2 != null) {
                Boolean boolValueOf = Boolean.valueOf(z);
                if (!z) {
                    commentResponse = null;
                }
                function2.invoke(boolValueOf, commentResponse);
            }
            c15sw.LIZJ = null;
            this.LIZJ.put(str, c15sw);
        }
    }

    public final void LIZ(Map<String, Object> requestMap, List<String> list, List<String> list2, boolean z, boolean z2, boolean z3, Function2<? super Boolean, ? super CommentResponse, Unit> function2) {
        boolean z4;
        String strRelease;
        boolean z5;
        Observable<CommentResponse> observableObserveOn;
        Disposable disposableSubscribe;
        CommentResponse commentResponse;
        CommentGroupList groups;
        List<CommentGroup> listGroups;
        int size;
        CommentGroupList groups2;
        List<CommentGroup> listGroups2;
        Intrinsics.checkNotNullParameter(requestMap, "requestMap");
        ECLogService eCLogService = ECLogService.INSTANCE;
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag("CommentCachePool");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch, isPreload: ");
        sb.append(z3);
        sb.append(", isSimilar: ");
        sb.append(z);
        eCLoggerTag.i(StringBuilderCache.release(sb));
        CommentResponse commentResponse2 = this.LIZIZ;
        if (commentResponse2 != null && (groups = commentResponse2.getGroups()) != null && (listGroups = groups.getListGroups()) != null && !listGroups.isEmpty()) {
            CommentResponse commentResponse3 = this.LIZIZ;
            if (commentResponse3 != null && (groups2 = commentResponse3.getGroups()) != null && (listGroups2 = groups2.getListGroups()) != null) {
                size = listGroups2.size();
            } else {
                size = 0;
            }
            C0DOI.LJFF(this.LJFF).LJIIIIZZ("preload_comments_size", String.valueOf(size));
            z4 = true;
        } else {
            C0DOI.LJFF(this.LJFF).LJIIIIZZ("preload_comments_size", GeckoXAdapter.INVALID_BUCKET_ID);
            z4 = false;
        }
        if (!z3 && z4) {
            eCLogService.tag("CommentCachePool").i("use first frame data");
            LIZLLL(z);
            LIZJ(z);
            C0DOI.LJFF(this.LJFF).LJIIIIZZ("use_preload_data", ProfileManager.VERSION);
            if (function2 != null) {
                function2.invoke(Boolean.TRUE, this.LIZIZ);
            }
            this.LIZIZ = null;
        }
        C20562315Ri c20562315Ri = this.LJI;
        EventName eventName = EventName.STATE;
        String event = eventName.getEvent();
        EntranceType entranceType = EntranceType.FETCH_COMMENT_LIST;
        String type = entranceType.getType();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("class:CommentCachePool, method:fetch, info: isPreload:");
        sb2.append(z3);
        sb2.append(", isSimilar:");
        sb2.append(z);
        sb2.append(", firstFrameDataReady: ");
        sb2.append(z4);
        C15S3.LIZ(c20562315Ri, event, type, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("message", StringBuilderCache.release(sb2))), null, null, ReportExperiment.MASK_REPORT);
        LinkedHashMap linkedHashMap = (LinkedHashMap) requestMap;
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(linkedHashMap.get("cursor"), linkedHashMap.get("product_id"), linkedHashMap.get("tag_id"), linkedHashMap.get("tag_version"), linkedHashMap.get("stat_id"), linkedHashMap.get("need_page"), linkedHashMap.get("sort_type"));
        if (z2) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(linkedHashMap.get("shop_id"));
            sb3.append('_');
            strRelease = StringBuilderCache.release(sb3);
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(list);
            sb4.append('_');
            sb4.append(linkedHashMap.get("is_similar_data"));
            sb4.append('_');
            strRelease = StringBuilderCache.release(sb4);
        }
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listMutableListOf, "_", strRelease, null, 0, null, CommentCachePool$genRspCacheKey$1.INSTANCE, 28, null);
        C15SW c15sw = (C15SW) ((LinkedHashMap) this.LIZJ).get(strJoinToString$default);
        if (c15sw != null && c15sw.LIZ == RequestStatus.STATUS_READY.getStatus()) {
            z5 = true;
        } else {
            z5 = false;
        }
        ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag("CommentCachePool");
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("fetch, cacheKey: ");
        sb5.append(strJoinToString$default);
        sb5.append(", hitCache: ");
        sb5.append(z5);
        eCLoggerTag2.i(StringBuilderCache.release(sb5));
        C20562315Ri c20562315Ri2 = this.LJI;
        String event2 = eventName.getEvent();
        String type2 = entranceType.getType();
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("class:CommentCachePool, method:fetch, info: cacheKey:");
        sb6.append(strJoinToString$default);
        sb6.append(", hitCache:");
        sb6.append(z5);
        C15S3.LIZ(c20562315Ri2, event2, type2, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("message", StringBuilderCache.release(sb6))), null, null, ReportExperiment.MASK_REPORT);
        if (z5) {
            if (function2 != null) {
                Boolean bool = Boolean.TRUE;
                C15SW c15sw2 = (C15SW) ((LinkedHashMap) this.LIZJ).get(strJoinToString$default);
                if (c15sw2 != null) {
                    commentResponse = c15sw2.LIZIZ;
                } else {
                    commentResponse = null;
                }
                function2.invoke(bool, commentResponse);
                return;
            }
            return;
        }
        C15SW c15sw3 = (C15SW) ((LinkedHashMap) this.LIZJ).get(strJoinToString$default);
        if (c15sw3 != null && c15sw3.LIZ == RequestStatus.STATUS_REQUESTING.getStatus()) {
            C15SW c15sw4 = (C15SW) ((LinkedHashMap) this.LIZJ).get(strJoinToString$default);
            if (c15sw4 != null) {
                c15sw4.LIZJ = function2;
                return;
            }
            return;
        }
        LIZLLL(z);
        this.LIZJ.put(strJoinToString$default, new C15SW(RequestStatus.STATUS_REQUESTING.getStatus(), null, function2));
        if (z2) {
            ICommentFetchApi.LIZ.getClass();
            observableObserveOn = C15SY.LIZIZ.fetchShopComment(requestMap).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        } else {
            ICommentFetchApi.LIZ.getClass();
            observableObserveOn = C15SY.LIZIZ.fetchProductComment(requestMap, list, list2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        }
        if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS23S1110000_42(this, z, strJoinToString$default, 2), 13), new AConsumerS129S0100000_42((Function1) new ALambdaS23S1110000_42(this, z, strJoinToString$default, 3), 13))) != null) {
            ((CompositeDisposable) this.LIZ.getValue()).add(disposableSubscribe);
        }
    }
}
