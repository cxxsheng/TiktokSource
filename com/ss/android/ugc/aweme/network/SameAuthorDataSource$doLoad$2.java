package com.ss.android.ugc.aweme.network;

import X.C1695730u7U;
import X.C20224113y0;
import X.C202515145u;
import X.C202516145v;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.modules.relatedList.preload.RVListPreloadManager;
import com.ss.android.ugc.aweme.network.RelatedApi;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.network.SameAuthorDataSource$doLoad$2", f = "SameAuthorDataSource.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes36.dex */
public final class SameAuthorDataSource$doLoad$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super FeedItemList>, Object> {
    public final /* synthetic */ boolean $fromRefresh;
    public int label;
    public final /* synthetic */ C202516145v this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SameAuthorDataSource$doLoad$2(C202516145v c202516145v, boolean z, Continuation<? super SameAuthorDataSource$doLoad$2> continuation) {
        super(2, continuation);
        this.this$0 = c202516145v;
        this.$fromRefresh = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SameAuthorDataSource$doLoad$2(this.this$0, this.$fromRefresh, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super FeedItemList> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iIntValue;
        int iIntValue2;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        String str;
        LVideoBriefStruct lVideoBriefStruct2;
        AlbumInfoStruct albumInfoStruct2;
        List<Integer> list;
        Integer num;
        Object objRecommendRelateItemsWithBiz = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        String strLJIIZILJ = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objRecommendRelateItemsWithBiz);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objRecommendRelateItemsWithBiz);
            Integer num2 = this.this$0.LIZ;
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = 15;
            }
            if (!this.$fromRefresh) {
                C202516145v c202516145v = this.this$0;
                int i2 = c202516145v.LIZJ;
                c202516145v.LIZJ = i2 + 1;
                Integer numBoxInt = Boxing.boxInt(i2);
                C202516145v c202516145v2 = this.this$0;
                numBoxInt.intValue();
                C202515145u c202515145u = c202516145v2.LJIILIIL;
                if (c202515145u != null) {
                    c202515145u.LJIIJ = c202516145v2.LIZJ;
                }
            } else {
                C202516145v c202516145v3 = this.this$0;
                c202516145v3.LIZJ = 0;
                C202515145u c202515145u2 = c202516145v3.LJIILIIL;
                if (c202515145u2 != null) {
                    c202515145u2.LJIIJ = 0;
                }
            }
            if (Intrinsics.areEqual(this.this$0.LJIIIIZZ, "long_video")) {
                return null;
            }
            C202516145v c202516145v4 = this.this$0;
            this.label = 1;
            c202516145v4.getClass();
            RelatedApi.LIZ.getClass();
            RelatedApi relatedApiLIZIZ = RelatedApi.Companion.LIZIZ();
            String str2 = c202516145v4.LIZIZ;
            int i3 = c202516145v4.LIZJ;
            String str3 = c202516145v4.LIZLLL;
            String str4 = "";
            if (str3 == null) {
                str3 = "";
            }
            String str5 = c202516145v4.LJ;
            String str6 = c202516145v4.LJFF;
            int i4 = c202516145v4.LJI;
            String str7 = c202516145v4.LJII;
            if (str7.length() == 0) {
                EnsureManager.ensureNotReachHere(new RuntimeException("related extra is empty."));
            }
            String str8 = c202516145v4.LJIIIIZZ;
            Aweme aweme = c202516145v4.LJIIIZ;
            if (aweme != null && (lVideoBriefStruct2 = aweme.lvideoBrief) != null && (albumInfoStruct2 = lVideoBriefStruct2.albumInfo) != null && (list = albumInfoStruct2.typeList) != null && (num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                iIntValue2 = num.intValue();
            } else {
                iIntValue2 = 0;
            }
            Aweme aweme2 = c202516145v4.LJIIIZ;
            if (aweme2 != null) {
                strLJIIZILJ = C1695730u7U.LJIIZILJ(aweme2);
            }
            Aweme aweme3 = c202516145v4.LJIIIZ;
            if (aweme3 != null && (lVideoBriefStruct = aweme3.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && (str = albumInfoStruct.awemeId) != null) {
                str4 = str;
            }
            objRecommendRelateItemsWithBiz = relatedApiLIZIZ.recommendRelateItemsWithBiz(0L, 0L, iIntValue, str2, i3, str3, str5, str6, i4, str7, str8, iIntValue2, strLJIIZILJ, str4, c202516145v4.LJIIJ, c202516145v4.LJIIJJI, c202516145v4.LJIIL, RelatedApi.Companion.LIZ(), this);
            if (objRecommendRelateItemsWithBiz == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        FeedItemList feedItemList = (FeedItemList) objRecommendRelateItemsWithBiz;
        if (feedItemList != null) {
            C202516145v c202516145v5 = this.this$0;
            C20224113y0 c20224113y0 = RVListPreloadManager.LIZLLL;
            String key = c202516145v5.LIZIZ;
            c20224113y0.getClass();
            Intrinsics.checkNotNullParameter(key, "key");
            List<Aweme> items = feedItemList.getItems();
            if (items != null && items.size() > 0) {
                c20224113y0.LIZ.put(key, feedItemList);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("map data: ");
                sb.append(c20224113y0.LIZ);
                StringBuilderCache.release(sb);
            }
        }
        return feedItemList;
    }
}
