package com.ss.android.ugc.aweme.longervideo.landscape.split.module;

import X.C202515145u;
import X.C2380809El;
import X.InterfaceC2386409Gp;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.split.module.SpiltRelatedVideoListPresenter$requestRelatedVideoList$1$feedItemList$1$1", f = "SplitRelatedVideoListModule.kt", i = {0}, l = {144}, m = "invokeSuspend", n = {"start"}, s = {"J$0"})
/* loaded from: classes45.dex */
public final class SpiltRelatedVideoListPresenter$requestRelatedVideoList$1$feedItemList$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super FeedItemList>, Object> {
    public final /* synthetic */ String $aid;
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ LandscapeFeedItem $feedItem;
    public long J$0;
    public int label;
    public final /* synthetic */ SpiltRelatedVideoListPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpiltRelatedVideoListPresenter$requestRelatedVideoList$1$feedItemList$1$1(LandscapeFeedItem landscapeFeedItem, Aweme aweme, SpiltRelatedVideoListPresenter spiltRelatedVideoListPresenter, String str, Continuation<? super SpiltRelatedVideoListPresenter$requestRelatedVideoList$1$feedItemList$1$1> continuation) {
        super(2, continuation);
        this.$feedItem = landscapeFeedItem;
        this.$aweme = aweme;
        this.this$0 = spiltRelatedVideoListPresenter;
        this.$aid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SpiltRelatedVideoListPresenter$requestRelatedVideoList$1$feedItemList$1$1(this.$feedItem, this.$aweme, this.this$0, this.$aid, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super FeedItemList> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long jElapsedRealtime;
        String aid;
        String imprId;
        Integer numValueOf;
        List<Aweme> items;
        Integer numValueOf2;
        String str;
        LogPbBean logPb;
        Object objLIZIZ = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        String str2 = "";
        if (i != 0) {
            if (i == 1) {
                jElapsedRealtime = this.J$0;
                ResultKt.throwOnFailure(objLIZIZ);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objLIZIZ);
            jElapsedRealtime = SystemClock.elapsedRealtime();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (LandscapeFeedItem preRelatedItem = this.$feedItem.getPreRelatedItem(); preRelatedItem != null && arrayList.size() < 10; preRelatedItem = preRelatedItem.getPreRelatedItem()) {
                Aweme aweme = preRelatedItem.getAweme();
                if (aweme == null || (aid = aweme.getAid()) == null) {
                    aid = "";
                }
                arrayList.add(0, aid);
                arrayList2.add(0, Boxing.boxInt(!preRelatedItem.isFromXiGua() ? 1 : 0));
            }
            InterfaceC2386409Gp<C202515145u, FeedItemList> interfaceC2386409Gp = this.this$0.e;
            String secAuthorUid = this.$aweme.getSecAuthorUid();
            Intrinsics.checkNotNullExpressionValue(secAuthorUid, "getSecAuthorUid(...)");
            HashMap map = new HashMap();
            map.put("biz_entrance", "horizontal");
            map.put("related_item_jump_count", Boxing.boxInt(arrayList.size()));
            map.put("related_item_jump_gid_list", arrayList);
            map.put("is_related_item_jump_gid_aweme", arrayList2);
            String json = GsonUtil.toJson(map);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            int i2 = !this.$aweme.isAwemeFromXiGua() ? 1 : 0;
            String str3 = this.$aid;
            C202515145u c202515145u = new C202515145u(str3, secAuthorUid, str3, str3, i2, json, "medium_video", this.$aweme, 1568);
            c202515145u.LJIIJJI = 0;
            this.J$0 = jElapsedRealtime;
            this.label = 1;
            objLIZIZ = interfaceC2386409Gp.LIZIZ(c202515145u, this);
            if (objLIZIZ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        SpiltRelatedVideoListPresenter spiltRelatedVideoListPresenter = this.this$0;
        FeedItemList feedItemList = (FeedItemList) objLIZIZ;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        spiltRelatedVideoListPresenter.getClass();
        C2380809El c2380809El = new C2380809El();
        c2380809El.LIZ = "/aweme/v2/medium_related/feed/";
        c2380809El.LIZJ = jElapsedRealtime2;
        String statusMsg = null;
        if (feedItemList != null && (logPb = feedItemList.getLogPb()) != null) {
            imprId = logPb.getImprId();
        } else {
            imprId = null;
        }
        c2380809El.LJII = imprId;
        LandscapeActivityVM landscapeActivityVM = (LandscapeActivityVM) spiltRelatedVideoListPresenter.c.getValue();
        if (landscapeActivityVM != null && (str = landscapeActivityVM.g1) != null) {
            str2 = str;
        }
        c2380809El.LJIIIIZZ = str2;
        if (feedItemList != null && (items = feedItemList.getItems()) != null) {
            if (feedItemList.getStatusCode() == 0) {
                if (!items.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
                    for (Aweme aweme2 : items) {
                        if (aweme2 != null) {
                            numValueOf2 = Integer.valueOf(aweme2.getAwemeType());
                        } else {
                            numValueOf2 = null;
                        }
                        arrayList3.add(numValueOf2);
                    }
                    String awemeTypeList = FormatExtensionKtKt.toJSONString(arrayList3);
                    c2380809El.LIZIZ = true;
                    Intrinsics.checkNotNullParameter(awemeTypeList, "awemeTypeList");
                    c2380809El.LJ = awemeTypeList;
                    c2380809El.LIZLLL = Integer.valueOf(items.size());
                } else {
                    c2380809El.LIZIZ = false;
                    c2380809El.LJFF = 100001;
                    c2380809El.LJI = "null_or_empty_list";
                }
            } else {
                c2380809El.LIZIZ = false;
                c2380809El.LJFF = Integer.valueOf(feedItemList.getStatusCode());
                c2380809El.LJI = feedItemList.getStatusMsg();
            }
        } else {
            c2380809El.LIZIZ = false;
            if (feedItemList != null) {
                numValueOf = Integer.valueOf(feedItemList.getStatusCode());
            } else {
                numValueOf = null;
            }
            c2380809El.LJFF = numValueOf;
            if (feedItemList != null) {
                statusMsg = feedItemList.getStatusMsg();
            }
            c2380809El.LJI = statusMsg;
        }
        c2380809El.LIZ();
        return objLIZIZ;
    }
}
