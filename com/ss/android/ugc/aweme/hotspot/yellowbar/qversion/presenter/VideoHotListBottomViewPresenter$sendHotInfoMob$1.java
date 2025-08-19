package com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter;

import X.C1320610kMS;
import X.C1690690tzM;
import X.C16EO;
import X.C1972707hK;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotUtils;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.VideoHotListBottomViewPresenter$sendHotInfoMob$1", f = "VideoHotListBottomViewPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes22.dex */
public final class VideoHotListBottomViewPresenter$sendHotInfoMob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isClick;
    public int label;
    public final /* synthetic */ C1320610kMS this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoHotListBottomViewPresenter$sendHotInfoMob$1(C1320610kMS c1320610kMS, boolean z, Continuation<? super VideoHotListBottomViewPresenter$sendHotInfoMob$1> continuation) {
        super(2, continuation);
        this.this$0 = c1320610kMS;
        this.$isClick = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoHotListBottomViewPresenter$sendHotInfoMob$1(this.this$0, this.$isClick, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        int i;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1320610kMS c1320610kMS = this.this$0;
            Aweme aweme = c1320610kMS.g;
            if (aweme != null) {
                boolean z = this.$isClick;
                HashMap map = new HashMap();
                String strLIZIZ = C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme));
                try {
                    String strOptString = new JSONObject(strLIZIZ).optString("impr_id");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    if (!TextUtils.isEmpty(strOptString)) {
                        map.put("search_id", strOptString);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.ye.qv.pre.VideoHotListBottomViewPresenter$sendHotInfoMob$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                }
                String groupId = aweme.getGroupId();
                if (groupId != null) {
                    map.put("search_result_id", groupId);
                    VideoItemParams videoItemParams = c1320610kMS.i;
                    Intrinsics.checkNotNull(videoItemParams);
                    if (videoItemParams.isInFlowFeed) {
                        map.put("list_item_id", groupId);
                    }
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", c1320610kMS.h);
                eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
                Integer numBoxInt = null;
                if (z) {
                    str = "click";
                } else {
                    str = "show";
                }
                eventMapBuilderNewBuilder.appendParam("action_type", str);
                String hotSpotWord = c1320610kMS.w.getHotSpotWord();
                String str2 = "";
                if (hotSpotWord == null) {
                    hotSpotWord = "";
                }
                eventMapBuilderNewBuilder.appendParam("search_keyword", hotSpotWord);
                Long sentenceId = c1320610kMS.w.getSentenceId();
                Intrinsics.checkNotNullExpressionValue(sentenceId, "getSentenceId(...)");
                eventMapBuilderNewBuilder.appendParam("search_keyword_id", sentenceId.longValue());
                Long sentenceId2 = c1320610kMS.w.getSentenceId();
                Intrinsics.checkNotNullExpressionValue(sentenceId2, "getSentenceId(...)");
                eventMapBuilderNewBuilder.appendParam("sentence_id", sentenceId2.longValue());
                String authorUid = aweme.getAuthorUid();
                if (authorUid == null) {
                    authorUid = "";
                }
                eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                String str3 = HotSpotUtils.LIZ;
                eventMapBuilderNewBuilder.appendParam("topic_type", HotSpotUtils.LJFF(aweme));
                eventMapBuilderNewBuilder.appendParam("first_tag_name", c1320610kMS.w.getHeader());
                eventMapBuilderNewBuilder.appendParam("aweme_type", aweme.getAwemeType());
                eventMapBuilderNewBuilder.appendParam("log_pb", strLIZIZ);
                HotListStruct hotListStruct = aweme.getHotListStruct();
                if (hotListStruct != null) {
                    numBoxInt = Boxing.boxInt(hotListStruct.getRank());
                }
                eventMapBuilderNewBuilder.appendParam("trending_rank", numBoxInt);
                eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) c1320610kMS.w.getExtra());
                HotListStruct hotListStruct2 = aweme.getHotListStruct();
                if (hotListStruct2 != null && hotListStruct2.getType() == 12) {
                    i = 1;
                } else {
                    i = 0;
                }
                eventMapBuilderNewBuilder.appendParam("is_fresh", i);
                eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_TITLE, c1320610kMS.w.getTitile());
                eventMapBuilderNewBuilder.appendParam("footer", c1320610kMS.w.getFooter());
                if (Intrinsics.areEqual("general_search", c1320610kMS.h)) {
                    VideoItemParams videoItemParams2 = c1320610kMS.i;
                    Intrinsics.checkNotNull(videoItemParams2);
                    if (videoItemParams2.isInFlowFeed) {
                        str2 = "result";
                    } else {
                        str2 = "feed";
                    }
                }
                eventMapBuilderNewBuilder.appendParam("search_trace_scene", str2);
                eventMapBuilderNewBuilder.appendParam("search_params", map);
                eventMapBuilderNewBuilder.appendParam("is_lynx", 0);
                if (z) {
                    eventMapBuilderNewBuilder.appendParam("outer_play_time", ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition());
                    eventMapBuilderNewBuilder.appendParam("outer_group_time", ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration());
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("hot_search_video_guide", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.VideoHotListBottomViewPresenter", "com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.VideoHotListBottomViewPresenter$sendHotInfoMob$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
