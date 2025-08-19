package com.ss.android.ugc.aweme.profile.tab.api;

import X.C10K4;
import X.C10RI;
import X.C1233740i6L;
import X.C2262601DaR;
import X.C815490Vs8;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeFlowMemberServiceImpl;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab.api.PostAwemeRepo$fetchAwemePostList$2", f = "PostAwemeRepo.kt", i = {0, 1}, l = {218, 221, 228}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
/* loaded from: classes44.dex */
public final class PostAwemeRepo$fetchAwemePostList$2 extends SuspendLambda implements Function2<FlowCollector<? super FeedItemList>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C2262601DaR $requestParam;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ PostAwemeRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostAwemeRepo$fetchAwemePostList$2(C2262601DaR c2262601DaR, PostAwemeRepo postAwemeRepo, Continuation<? super PostAwemeRepo$fetchAwemePostList$2> continuation) {
        super(2, continuation);
        this.$requestParam = c2262601DaR;
        this.this$0 = postAwemeRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PostAwemeRepo$fetchAwemePostList$2 postAwemeRepo$fetchAwemePostList$2 = new PostAwemeRepo$fetchAwemePostList$2(this.$requestParam, this.this$0, continuation);
        postAwemeRepo$fetchAwemePostList$2.L$0 = obj;
        return postAwemeRepo$fetchAwemePostList$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super FeedItemList> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        String strRelease;
        int i;
        FeedItemList feedItemList;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                flowCollector = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
                feedItemList = (FeedItemList) obj;
            } else {
                flowCollector = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
                feedItemList = (FeedItemList) obj;
            }
        } else {
            ResultKt.throwOnFailure(obj);
            flowCollector = (FlowCollector) this.L$0;
            HashMap map = new HashMap();
            map.put("publish_video_strategy_type", String.valueOf(C815490Vs8.LIZ()));
            map.put("source", "0");
            int[] iArrLIZ = C10K4.LIZ(101);
            int[] iArrLIZ2 = C10K4.LIZ(CameraPositionSearchWaitTime.DEFAULT);
            String strRelease2 = "";
            if (iArrLIZ == null) {
                strRelease = "";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(iArrLIZ[0]);
                sb.append('_');
                sb.append(iArrLIZ[1]);
                strRelease = StringBuilderCache.release(sb);
            }
            map.put("user_avatar_shrink", strRelease);
            if (iArrLIZ2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(iArrLIZ2[0]);
                sb2.append('_');
                sb2.append(iArrLIZ2[1]);
                strRelease2 = StringBuilderCache.release(sb2);
            }
            map.put("video_cover_shrink", strRelease2);
            int i3 = this.$requestParam.LJIILJJIL;
            if (i3 != 0) {
                map.put("filter_type", String.valueOf(i3));
            }
            if (TextUtils.isEmpty(this.$requestParam.LIZJ)) {
                map.put("user_id", this.$requestParam.LIZIZ);
            } else {
                map.put("sec_user_id", this.$requestParam.LIZJ);
            }
            map.put("need_time_list", "0");
            if (this.$requestParam.LJIJI) {
                map.put("is_smart_load", ProfileManager.VERSION);
            }
            map.put("max_cursor", String.valueOf(this.$requestParam.LIZLLL));
            map.put("count", String.valueOf(this.$requestParam.LJ));
            map.put("show_live_replay_strategy", String.valueOf(C1233740i6L.LIZ()));
            map.put("is_order_flow", String.valueOf(FreeFlowMemberServiceImpl.LJIJI().LJIILLIIL()));
            if (Intrinsics.areEqual("general_search", this.$requestParam.LJIIIZ)) {
                i = 3;
            } else if (Intrinsics.areEqual("following", this.$requestParam.LJIIIZ)) {
                i = 6;
            } else if (Intrinsics.areEqual("co_creator_panel", this.$requestParam.LJIIIZ)) {
                i = 11;
            } else {
                i = 2;
            }
            map.put("page_from", String.valueOf(i));
            map.put("location_permission", String.valueOf(SimpleLocationHelper.Companion.isLocationEnabled() ? 1 : 0));
            String str = this.$requestParam.LJIIL;
            if (str != null && str.length() != 0) {
                map.put("collects_id", this.$requestParam.LJIIL);
            }
            map.put("familiar_collects", String.valueOf(this.$requestParam.LJIILIIL));
            String str2 = this.$requestParam.LJI;
            if (str2 != null) {
                map.put("locate_item_id", str2);
                if (this.$requestParam.LJIIIIZZ) {
                    map.put("locate_query", "true");
                    System.currentTimeMillis();
                }
                C2262601DaR c2262601DaR = this.$requestParam;
                if (c2262601DaR.LJIILLIIL == 1 && !C10RI.LJIIZILJ(c2262601DaR.LIZIZ, c2262601DaR.LIZJ)) {
                    map.put("ad_itemid", this.$requestParam.LJI);
                }
            }
            long j = this.$requestParam.LJIIJ;
            if (j >= 0) {
                map.put("forward_anchor_cursor", String.valueOf(j));
            }
            long j2 = this.$requestParam.LJIIJJI;
            if (j2 >= 0) {
                map.put("forward_end_cursor", String.valueOf(j2));
            }
            long j3 = this.$requestParam.LJII;
            if (j3 >= 0) {
                map.put("locate_item_cursor", String.valueOf(j3));
            }
            map.put("page_scene", this.$requestParam.LJIIZILJ);
            if (this.$requestParam.LIZ == 0) {
                map.put("post_serial_strategy", "0");
            }
            int i4 = this.$requestParam.LJIILJJIL;
            if (i4 != 3 && i4 != 6) {
                PostAwemeRepo postAwemeRepo = this.this$0;
                Deferred<FeedItemList> deferredFetchPublicList = postAwemeRepo.LIZ.fetchPublicList(((Number) postAwemeRepo.LIZIZ.getValue()).intValue(), map);
                this.L$0 = flowCollector;
                this.label = 2;
                obj = deferredFetchPublicList.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                feedItemList = (FeedItemList) obj;
            } else {
                PostAwemeRepo postAwemeRepo2 = this.this$0;
                Deferred<FeedItemList> deferredFetchFilterPublicList = postAwemeRepo2.LIZ.fetchFilterPublicList(((Number) postAwemeRepo2.LIZIZ.getValue()).intValue(), map);
                this.L$0 = flowCollector;
                this.label = 1;
                obj = deferredFetchFilterPublicList.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                feedItemList = (FeedItemList) obj;
            }
        }
        if (feedItemList.getStatusCode() == 0) {
            this.L$0 = null;
            this.label = 3;
            if (flowCollector.emit(feedItemList, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        ApiServerException apiServerException = new ApiServerException(feedItemList.getStatusCode());
        apiServerException.setErrorMsg(feedItemList.status_msg);
        throw apiServerException;
    }
}
