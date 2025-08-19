package com.bytedance.android.shopping.anchorv3.comment.data;

import X.C02YT;
import X.C0DOI;
import X.C0DSK;
import X.C15SO;
import X.C20564415Sd;
import X.C20564515Se;
import X.C20564615Sf;
import X.C20564915Si;
import com.bytedance.android.ec.model.response.PromotionCommentTagsDTO;
import com.bytedance.android.ec.model.response.PromotionCommentsDTO;
import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.ec.sdk.helper.ECommerceLogUtil;
import com.bytedance.android.shopping.anchorv3.comment.api.PromotionCommentApi;
import com.bytedance.android.shopping.anchorv3.comment.api.ShopCommentApi;
import com.bytedance.commerce.base.serialize.SerializeUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS354S0300000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CommentCacheManagerOld {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public PromotionCommentTagsDTO LIZ;
    public PromotionCommentsDTO LIZIZ;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public final HashMap<String, C20564615Sf> LIZJ = new HashMap<>();
    public final HashMap<String, C20564515Se> LIZLLL = new HashMap<>();
    public String LJII = "";

    public static String LIZ(C20564915Si c20564915Si) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c20564915Si.LIZJ);
        sb.append('_');
        sb.append(c20564915Si.LIZ);
        sb.append('_');
        sb.append(c20564915Si.LJ);
        sb.append('_');
        sb.append(c20564915Si.LJFF);
        sb.append('_');
        sb.append(c20564915Si.LJI);
        return StringBuilderCache.release(sb);
    }

    public final void LIZIZ(boolean z, boolean z2) {
        if (z) {
            if (!this.LJI) {
                C0DOI.LJFF(this.LJII).LJ("comments_page_api_duration");
                this.LJI = true;
                return;
            }
            return;
        }
        if (z2) {
            if (this.LJ) {
                return;
            }
            C0DOI.LJFF(this.LJII).LJ("same_comments_api_duration");
            this.LJ = true;
            return;
        }
        if (this.LJFF) {
            return;
        }
        C0DOI.LJFF(this.LJII).LJ("comments_api_duration");
        this.LJFF = true;
    }

    public final void LIZJ(boolean z, boolean z2) {
        ECommerceLogUtil eCommerceLogUtil = ECommerceLogUtil.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("monitorApiDurationStart, isTag:");
        sb.append(z);
        sb.append(", isSameComment:");
        sb.append(z2);
        eCommerceLogUtil.dForCommentScene("CommentCacheManagerOld", StringBuilderCache.release(sb));
        if (z) {
            if (!this.LJI) {
                C0DOI.LJFF(this.LJII).LIZIZ("comments_page_api_duration");
            }
        } else if (z2) {
            if (this.LJ) {
                return;
            }
            C0DOI.LJFF(this.LJII).LIZIZ("same_comments_api_duration");
        } else {
            if (this.LJFF) {
                return;
            }
            C0DOI.LJFF(this.LJII).LIZIZ("comments_api_duration");
        }
    }

    public final void LJ(C20564915Si requestParam, boolean z, Function2<? super Boolean, ? super PromotionCommentTagsDTO, Unit> function2) {
        boolean z2;
        long jLongValue;
        Observable<PromotionCommentTagsDTO> observableSubscribeOn;
        Observable<PromotionCommentTagsDTO> observableObserveOn;
        Observable<PromotionCommentTagsDTO> commentTags;
        Observable<PromotionCommentTagsDTO> observableSubscribeOn2;
        C20564615Sf c20564615Sf;
        C20564615Sf c20564615Sf2;
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        if (this.LIZ != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        PromotionCommentTagsDTO promotionCommentTagsDTO = null;
        if (!z && z2) {
            LIZJ(true, false);
            LIZIZ(true, false);
            if (function2 != null) {
                function2.invoke(Boolean.TRUE, this.LIZ);
            }
            this.LIZ = null;
        }
        if (C0DSK.LIZIZ()) {
            String strLIZ = LIZ(requestParam);
            if (this.LIZJ.containsKey(strLIZ) && (c20564615Sf2 = this.LIZJ.get(strLIZ)) != null && c20564615Sf2.LIZ == 0) {
                if (function2 != null) {
                    Boolean bool = Boolean.TRUE;
                    C20564615Sf c20564615Sf3 = this.LIZJ.get(strLIZ);
                    if (c20564615Sf3 != null) {
                        promotionCommentTagsDTO = c20564615Sf3.LIZJ;
                    }
                    function2.invoke(bool, promotionCommentTagsDTO);
                    return;
                }
                return;
            }
            if (this.LIZJ.containsKey(strLIZ) && (c20564615Sf = this.LIZJ.get(strLIZ)) != null && c20564615Sf.LIZ == 1) {
                C20564615Sf c20564615Sf4 = this.LIZJ.get(strLIZ);
                if (c20564615Sf4 != null) {
                    c20564615Sf4.LIZLLL = function2;
                    return;
                }
                return;
            }
            this.LIZJ.put(strLIZ, new C20564615Sf(System.currentTimeMillis(), function2));
        }
        LIZJ(true, false);
        final ALambdaS354S0300000_42 aLambdaS354S0300000_42 = new ALambdaS354S0300000_42(this, (CommentCacheManagerOld) requestParam, (C20564915Si) function2, (Function2<? super Boolean, ? super PromotionCommentTagsDTO, Unit>) 0);
        long j = requestParam.LIZ;
        Long lValueOf = Long.valueOf(requestParam.LIZJ);
        long j2 = requestParam.LIZIZ;
        long j3 = requestParam.LIZLLL;
        String str = requestParam.LJ;
        long j4 = requestParam.LJFF;
        boolean z3 = requestParam.LJI;
        String extra = requestParam.LJII;
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (z3) {
            PromotionCommentApi promotionCommentApi = (PromotionCommentApi) ECNetworkService.INSTANCE.create("https://aweme.snssdk.com", PromotionCommentApi.class);
            if (promotionCommentApi != null && (commentTags = promotionCommentApi.getCommentTags(j, j2, j3, str, j4, extra)) != null && (observableSubscribeOn2 = commentTags.subscribeOn(Schedulers.io())) != null) {
                observableObserveOn = observableSubscribeOn2.observeOn(AndroidSchedulers.mainThread());
                if (observableObserveOn == null) {
                }
            }
            observableObserveOn = Observable.error(new Exception("PromotionCommentApi.INSTANCE is null"));
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "error(...)");
        } else {
            ShopCommentApi shopCommentApi = (ShopCommentApi) ECNetworkService.INSTANCE.create("https://aweme.snssdk.com", ShopCommentApi.class);
            if (shopCommentApi != null) {
                if (lValueOf != null) {
                    jLongValue = lValueOf.longValue();
                } else {
                    jLongValue = 0;
                }
                Observable<PromotionCommentTagsDTO> commentTags2 = shopCommentApi.getCommentTags(jLongValue, j, j4, extra);
                if (commentTags2 != null && (observableSubscribeOn = commentTags2.subscribeOn(Schedulers.io())) != null) {
                    observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread());
                    if (observableObserveOn == null) {
                    }
                }
            }
            observableObserveOn = Observable.error(new Exception("PromotionCommentApi.INSTANCE is null"));
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "error(...)");
        }
        observableObserveOn.observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<PromotionCommentTagsDTO>() { // from class: X.0lLn
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                aLambdaS354S0300000_42.invoke(Boolean.FALSE, null);
            }

            @Override // io.reactivex.Observer
            public final void onNext(PromotionCommentTagsDTO promotionCommentTagsDTO2) {
                PromotionCommentTagsDTO t2 = promotionCommentTagsDTO2;
                Intrinsics.checkNotNullParameter(t2, "t");
                if (t2.getStatusCode() == 0) {
                    aLambdaS354S0300000_42.invoke(Boolean.TRUE, t2);
                } else {
                    aLambdaS354S0300000_42.invoke(Boolean.FALSE, null);
                }
            }
        });
    }

    public final void LIZLLL(final C20564415Sd requestParam, boolean z, Function2<? super Boolean, ? super PromotionCommentsDTO, Unit> function2) {
        boolean z2;
        String string;
        long jLongValue;
        Observable<PromotionCommentsDTO> observableSubscribeOn;
        Observable<PromotionCommentsDTO> observableObserveOn;
        JsonElement jsonTree;
        JsonElement jsonTree2;
        Observable<PromotionCommentsDTO> commentList;
        Observable<PromotionCommentsDTO> observableSubscribeOn2;
        boolean z3;
        boolean z4;
        List<PromotionProductCommentDTO> comments;
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        PromotionCommentsDTO promotionCommentsDTO = this.LIZIZ;
        boolean z5 = true;
        if (promotionCommentsDTO != null && (comments = promotionCommentsDTO.getComments()) != null && (!comments.isEmpty())) {
            z2 = true;
        } else {
            z2 = false;
        }
        PromotionCommentsDTO promotionCommentsDTO2 = null;
        if (!z && z2) {
            if (requestParam.LJIILJJIL != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            LIZJ(false, z3);
            if (requestParam.LJIILJJIL != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            LIZIZ(false, z4);
            C0DOI.LJFF(this.LJII).LJIIIIZZ("use_preload_data", ProfileManager.VERSION);
            if (function2 != null) {
                function2.invoke(Boolean.TRUE, this.LIZIZ);
            }
            this.LIZIZ = null;
        }
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Long[]{Long.valueOf(requestParam.LJFF), Long.valueOf(requestParam.LIZJ), Long.valueOf(requestParam.LIZ), Long.valueOf(requestParam.LJIIIIZZ), Long.valueOf(requestParam.LJIIZILJ), Long.valueOf(requestParam.LJII), Long.valueOf(requestParam.LJIIJ)});
        StringBuilder sb = StringBuilderCache.get();
        sb.append(requestParam.LIZLLL);
        sb.append('_');
        sb.append(requestParam.LJIILJJIL);
        final String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listListOf, "_", StringBuilderCache.release(sb), null, 0, null, CommentCacheManagerOld$genListCacheKey$idkey$1.INSTANCE, 28, null);
        C20564515Se c20564515Se = this.LIZLLL.get(strJoinToString$default);
        if (c20564515Se != null && c20564515Se.LIZ == 0) {
            if (function2 != null) {
                Boolean bool = Boolean.TRUE;
                C20564515Se c20564515Se2 = this.LIZLLL.get(strJoinToString$default);
                if (c20564515Se2 != null) {
                    promotionCommentsDTO2 = c20564515Se2.LIZJ;
                }
                function2.invoke(bool, promotionCommentsDTO2);
                return;
            }
            return;
        }
        C20564515Se c20564515Se3 = this.LIZLLL.get(strJoinToString$default);
        if (c20564515Se3 != null && c20564515Se3.LIZ == 1) {
            C20564515Se c20564515Se4 = this.LIZLLL.get(strJoinToString$default);
            if (c20564515Se4 != null) {
                c20564515Se4.LIZLLL = function2;
                return;
            }
            return;
        }
        if (requestParam.LJIILJJIL == 0) {
            z5 = false;
        }
        LIZJ(false, z5);
        this.LIZLLL.put(strJoinToString$default, new C20564515Se(System.currentTimeMillis(), function2));
        final Function2<Boolean, PromotionCommentsDTO, Unit> function22 = new Function2<Boolean, PromotionCommentsDTO, Unit>() { // from class: com.bytedance.android.shopping.anchorv3.comment.data.CommentCacheManagerOld$tryToFetchCommentList$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool2, PromotionCommentsDTO promotionCommentsDTO3) {
                boolean z6;
                Function2<? super Boolean, ? super PromotionCommentsDTO, Unit> function23;
                boolean zBooleanValue = bool2.booleanValue();
                PromotionCommentsDTO promotionCommentsDTO4 = promotionCommentsDTO3;
                CommentCacheManagerOld commentCacheManagerOld = this.this$0;
                if (requestParam.LJIILJJIL != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                commentCacheManagerOld.LIZIZ(false, z6);
                if (zBooleanValue && promotionCommentsDTO4 != null) {
                    C20564515Se c20564515Se5 = this.this$0.LIZLLL.get(strJoinToString$default);
                    if (c20564515Se5 != null) {
                        CommentCacheManagerOld commentCacheManagerOld2 = this.this$0;
                        String str = strJoinToString$default;
                        c20564515Se5.LIZ = 0;
                        c20564515Se5.LIZJ = promotionCommentsDTO4;
                        commentCacheManagerOld2.LIZLLL.put(str, c20564515Se5);
                    }
                } else {
                    C20564515Se c20564515Se6 = this.this$0.LIZLLL.get(strJoinToString$default);
                    if (c20564515Se6 != null) {
                        CommentCacheManagerOld commentCacheManagerOld3 = this.this$0;
                        String str2 = strJoinToString$default;
                        c20564515Se6.LIZ = -1;
                        commentCacheManagerOld3.LIZLLL.put(str2, c20564515Se6);
                    }
                }
                C20564515Se c20564515Se7 = this.this$0.LIZLLL.get(strJoinToString$default);
                if (c20564515Se7 != null && (function23 = c20564515Se7.LIZLLL) != null) {
                    function23.invoke(Boolean.valueOf(zBooleanValue), promotionCommentsDTO4);
                }
                return Unit.INSTANCE;
            }
        };
        long j = requestParam.LIZ;
        long j2 = requestParam.LJFF;
        long j3 = requestParam.LJI;
        long j4 = requestParam.LJII;
        long j5 = requestParam.LJIIIIZZ;
        Long lValueOf = Long.valueOf(requestParam.LIZJ);
        long j6 = requestParam.LIZIZ;
        String str = requestParam.LIZLLL;
        boolean z6 = requestParam.LJ;
        String surveyIds = requestParam.LJIIIZ;
        List<C15SO> list = requestParam.LJIILLIIL;
        int i = requestParam.LJIIJ;
        List<String> list2 = requestParam.LJIIJJI;
        boolean z7 = requestParam.LJIIL;
        int i2 = requestParam.LJIILIIL;
        int i3 = requestParam.LJIILJJIL;
        String extra = requestParam.LJIILL;
        long j7 = requestParam.LJIIZILJ;
        Intrinsics.checkNotNullParameter(surveyIds, "surveyIds");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (z6) {
            JsonObject jsonObject = new JsonObject();
            if (list != null) {
                jsonTree2 = SerializeUtilKt.toJsonTree(list);
            } else {
                jsonTree2 = null;
            }
            jsonObject.add("tag_filters", jsonTree2);
            String string2 = jsonObject.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            PromotionCommentApi promotionCommentApi = (PromotionCommentApi) ECNetworkService.INSTANCE.create("https://aweme.snssdk.com", PromotionCommentApi.class);
            if (promotionCommentApi != null && (commentList = promotionCommentApi.getCommentList(j, j2, j3, j4, j5, j6, j6, surveyIds, string2, str, Integer.valueOf(i), list2, Integer.valueOf(z7 ? 1 : 0), i2, Integer.valueOf(i3), extra, j7)) != null && (observableSubscribeOn2 = commentList.subscribeOn(Schedulers.io())) != null) {
                observableObserveOn = observableSubscribeOn2.observeOn(AndroidSchedulers.mainThread());
                if (observableObserveOn == null) {
                }
            }
            observableObserveOn = Observable.error(new Exception("PromotionCommentApi.INSTANCE is null"));
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "error(...)");
        } else {
            if (C02YT.LIZ()) {
                JsonObject jsonObject2 = new JsonObject();
                if (list != null) {
                    jsonTree = SerializeUtilKt.toJsonTree(list);
                } else {
                    jsonTree = null;
                }
                jsonObject2.add("tag_filters", jsonTree);
                string = jsonObject2.toString();
            } else {
                string = "";
            }
            Intrinsics.checkNotNull(string);
            ShopCommentApi shopCommentApi = (ShopCommentApi) ECNetworkService.INSTANCE.create("https://aweme.snssdk.com", ShopCommentApi.class);
            if (shopCommentApi != null) {
                if (lValueOf != null) {
                    jLongValue = lValueOf.longValue();
                } else {
                    jLongValue = 0;
                }
                Observable<PromotionCommentsDTO> commentList2 = shopCommentApi.getCommentList(jLongValue, j, j2, j3, j4, j5, Integer.valueOf(i), Integer.valueOf(z7 ? 1 : 0), string, extra, j7);
                if (commentList2 != null && (observableSubscribeOn = commentList2.subscribeOn(Schedulers.io())) != null) {
                    observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread());
                    if (observableObserveOn == null) {
                    }
                }
            }
            observableObserveOn = Observable.error(new Exception("PromotionCommentApi.INSTANCE is null"));
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "error(...)");
        }
        observableObserveOn.subscribe(new Observer<PromotionCommentsDTO>() { // from class: X.0dL2
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                function22.invoke(Boolean.FALSE, null);
            }

            @Override // io.reactivex.Observer
            public final void onNext(PromotionCommentsDTO promotionCommentsDTO3) {
                PromotionCommentsDTO t2 = promotionCommentsDTO3;
                Intrinsics.checkNotNullParameter(t2, "t");
                if (t2.getStatusCode() == 0) {
                    function22.invoke(Boolean.TRUE, t2);
                } else {
                    function22.invoke(Boolean.FALSE, null);
                }
            }
        });
    }
}
