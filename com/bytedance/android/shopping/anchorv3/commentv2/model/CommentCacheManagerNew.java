package com.bytedance.android.shopping.anchorv3.commentv2.model;

import X.C0DOI;
import X.C15SO;
import X.C15SX;
import X.C20564315Sc;
import X.C20564715Sg;
import X.C20564815Sh;
import Y.AConsumerS129S0100000_42;
import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.anchorv3.commentv2.api.CommentFirstFrameData;
import com.bytedance.android.shopping.anchorv3.commentv2.api.CommentResponse;
import com.bytedance.android.shopping.anchorv3.commentv2.api.ICommentFetchApi;
import com.bytedance.commerce.base.serialize.SerializeUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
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
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS23S1110000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CommentCacheManagerNew {
    public static final /* synthetic */ int LJI = 0;
    public CommentFirstFrameData LIZIZ;
    public boolean LIZLLL;
    public boolean LJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(12));
    public final Map<String, C15SX> LIZJ = new LinkedHashMap();
    public String LJFF = "";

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
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("CommentCacheManagerNew");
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

    public final void LIZIZ(boolean z, String str, CommentResponse commentResponse) {
        CommentResponse commentResponse2;
        C15SX c15sx = (C15SX) ((LinkedHashMap) this.LIZJ).get(str);
        if (c15sx != null) {
            c15sx.LIZ = RequestStatus.STATUS_READY.getStatus();
            if (z) {
                commentResponse2 = commentResponse;
            } else {
                commentResponse2 = null;
            }
            c15sx.LIZIZ = commentResponse2;
            Function2<? super Boolean, ? super CommentResponse, Unit> function2 = c15sx.LIZJ;
            if (function2 != null) {
                Boolean boolValueOf = Boolean.valueOf(z);
                if (!z) {
                    commentResponse = null;
                }
                function2.invoke(boolValueOf, commentResponse);
            }
            c15sx.LIZJ = null;
            this.LIZJ.put(str, c15sx);
        }
    }

    public final void LIZ(C20564715Sg requestParam, boolean z, Function2<? super Boolean, ? super CommentResponse, Unit> function2) {
        boolean z2;
        String strRelease;
        Observable<CommentResponse> observableObserveOn;
        Disposable disposableSubscribe;
        CommentFirstFrameData commentFirstFrameData;
        List<PromotionProductCommentDTO> comments;
        CommentResponse data;
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        boolean z3 = requestParam instanceof C20564315Sc;
        if (z3 && ((C20564315Sc) requestParam).LJIIZILJ != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        JsonElement jsonTree = null;
        CommentResponse commentResponse = null;
        if (!z && (commentFirstFrameData = this.LIZIZ) != null) {
            CommentResponse data2 = commentFirstFrameData.getData();
            if (data2 == null || (comments = data2.getComments()) == null) {
                C0DOI.LJFF(this.LJFF).LJIIIIZZ("preload_comments_size", GeckoXAdapter.INVALID_BUCKET_ID);
            } else {
                C0DOI.LJFF(this.LJFF).LJIIIIZZ("preload_comments_size", String.valueOf(comments.size()));
                if (!comments.isEmpty()) {
                    LIZLLL(z2);
                    LIZJ(z2);
                    C0DOI.LJFF(this.LJFF).LJIIIIZZ("use_preload_data", ProfileManager.VERSION);
                    if (function2 != null) {
                        Boolean bool = Boolean.TRUE;
                        CommentFirstFrameData commentFirstFrameData2 = this.LIZIZ;
                        if (commentFirstFrameData2 != null) {
                            data = commentFirstFrameData2.getData();
                        } else {
                            data = null;
                        }
                        function2.invoke(bool, data);
                    }
                    this.LIZIZ = null;
                }
            }
        }
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(Long.valueOf(requestParam.LIZIZ), Long.valueOf(requestParam.LIZ), Long.valueOf(requestParam.LJ), Long.valueOf(requestParam.LJIIL), Long.valueOf(requestParam.LIZLLL), Long.valueOf(requestParam.LJIIIZ), Long.valueOf(requestParam.LJI));
        if (z3) {
            StringBuilder sb = StringBuilderCache.get();
            C20564315Sc c20564315Sc = (C20564315Sc) requestParam;
            sb.append(c20564315Sc.LJIILLIIL);
            sb.append('_');
            sb.append(c20564315Sc.LJIIZILJ);
            sb.append('_');
            strRelease = StringBuilderCache.release(sb);
        } else if (requestParam instanceof C20564815Sh) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(((C20564815Sh) requestParam).LJIILJJIL);
            sb2.append('_');
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listMutableListOf, "_", strRelease, null, 0, null, CommentCacheManagerNew$genRspCacheKey$1.INSTANCE, 28, null);
        C15SX c15sx = (C15SX) ((LinkedHashMap) this.LIZJ).get(strJoinToString$default);
        if (c15sx != null && c15sx.LIZ == RequestStatus.STATUS_READY.getStatus()) {
            if (function2 != null) {
                Boolean bool2 = Boolean.TRUE;
                C15SX c15sx2 = (C15SX) ((LinkedHashMap) this.LIZJ).get(strJoinToString$default);
                if (c15sx2 != null) {
                    commentResponse = c15sx2.LIZIZ;
                }
                function2.invoke(bool2, commentResponse);
                return;
            }
            return;
        }
        C15SX c15sx3 = (C15SX) ((LinkedHashMap) this.LIZJ).get(strJoinToString$default);
        if (c15sx3 != null && c15sx3.LIZ == RequestStatus.STATUS_REQUESTING.getStatus()) {
            C15SX c15sx4 = (C15SX) ((LinkedHashMap) this.LIZJ).get(strJoinToString$default);
            if (c15sx4 != null) {
                c15sx4.LIZJ = function2;
                return;
            }
            return;
        }
        LIZLLL(z2);
        this.LIZJ.put(strJoinToString$default, new C15SX(RequestStatus.STATUS_REQUESTING.getStatus(), null, function2));
        JsonObject jsonObject = new JsonObject();
        List<C15SO> list = requestParam.LJII;
        if (list != null) {
            jsonTree = SerializeUtilKt.toJsonTree(list);
        }
        jsonObject.add("tag_filters", jsonTree);
        String string = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (z3) {
            C20564315Sc c20564315Sc2 = (C20564315Sc) requestParam;
            observableObserveOn = ((ICommentFetchApi) ECNetworkService.INSTANCE.create("https://ec.snssdk.com", ICommentFetchApi.class)).fetchProductCommentData(requestParam.LIZ, requestParam.LIZIZ, requestParam.LIZJ, requestParam.LIZLLL, requestParam.LJ, requestParam.LJFF, c20564315Sc2.LJIILJJIL, c20564315Sc2.LJIILL, c20564315Sc2.LJIILLIIL, string, Integer.valueOf(requestParam.LJI), Integer.valueOf(c20564315Sc2.LJIIZILJ), c20564315Sc2.LJIJ, c20564315Sc2.LJIJI, Integer.valueOf(requestParam.LJIIIIZZ ? 1 : 0), requestParam.LJIIIZ, requestParam.LJIIJ, requestParam.LJIIJJI, requestParam.LJIIL, requestParam.LJIILIIL).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        } else if (!(requestParam instanceof C20564815Sh)) {
            return;
        } else {
            observableObserveOn = ((ICommentFetchApi) ECNetworkService.INSTANCE.create("https://ec.snssdk.com", ICommentFetchApi.class)).fetchShopCommentData(((C20564815Sh) requestParam).LJIILJJIL, requestParam.LIZ, requestParam.LIZIZ, requestParam.LIZJ, requestParam.LIZLLL, requestParam.LJ, Integer.valueOf(requestParam.LJI), string, Integer.valueOf(requestParam.LJIIIIZZ ? 1 : 0), requestParam.LJIIIZ, requestParam.LJIIJ, requestParam.LJIIJJI, requestParam.LJIIL, requestParam.LJIILIIL).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        }
        if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS23S1110000_42(this, z2, strJoinToString$default, 0), 10), new AConsumerS129S0100000_42((Function1) new ALambdaS23S1110000_42(this, z2, strJoinToString$default, 1), 10))) != null) {
            ((CompositeDisposable) this.LIZ.getValue()).add(disposableSubscribe);
        }
    }
}
