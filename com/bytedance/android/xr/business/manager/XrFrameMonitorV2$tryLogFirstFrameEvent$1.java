package com.bytedance.android.xr.business.manager;

import X.C1823820xS5;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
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

@DebugMetadata(c = "com.bytedance.android.xr.business.manager.XrFrameMonitorV2$tryLogFirstFrameEvent$1", f = "XrFrameMonitorV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes31.dex */
public final class XrFrameMonitorV2$tryLogFirstFrameEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ XrRoomInfo $roomInfo;
    public final /* synthetic */ long $totalDuration;
    public int label;
    public final /* synthetic */ C1823820xS5 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrFrameMonitorV2$tryLogFirstFrameEvent$1(C1823820xS5 c1823820xS5, XrRoomInfo xrRoomInfo, long j, Continuation<? super XrFrameMonitorV2$tryLogFirstFrameEvent$1> continuation) {
        super(2, continuation);
        this.this$0 = c1823820xS5;
        this.$roomInfo = xrRoomInfo;
        this.$totalDuration = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XrFrameMonitorV2$tryLogFirstFrameEvent$1(this.this$0, this.$roomInfo, this.$totalDuration, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1823820xS5 c1823820xS5 = this.this$0;
            XrRoomInfo xrRoomInfo = this.$roomInfo;
            long j = this.$totalDuration;
            try {
                c1823820xS5.c.lock();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("self_join_rtc_room_before_accepted", String.valueOf(c1823820xS5.D));
                eventMapBuilderNewBuilder.appendParam("other_join_rtc_room_before_accepted", String.valueOf(c1823820xS5.E));
                eventMapBuilderNewBuilder.appendParam("voip_session_id", xrRoomInfo.LJI.getVoipSessionId());
                eventMapBuilderNewBuilder.appendParam("received_first_audio_frame", Boxing.boxBoolean(c1823820xS5.R));
                eventMapBuilderNewBuilder.appendParam("received_first_video_frame", Boxing.boxBoolean(c1823820xS5.P));
                eventMapBuilderNewBuilder.appendParam("did_other_open_camera_when_accept", Boxing.boxBoolean(c1823820xS5.i));
                eventMapBuilderNewBuilder.appendParam("did_other_open_mic_when_accept", Boxing.boxBoolean(c1823820xS5.h));
                eventMapBuilderNewBuilder.appendParam("did_other_open_camera_when_accept_delay", Boxing.boxBoolean(c1823820xS5.k));
                eventMapBuilderNewBuilder.appendParam("did_other_open_mic_when_accept_delay", Boxing.boxBoolean(c1823820xS5.j));
                eventMapBuilderNewBuilder.appendParam("did_other_publish_video_when_accept", Boxing.boxBoolean(c1823820xS5.f3768J));
                eventMapBuilderNewBuilder.appendParam("did_other_publish_audio_when_accept", Boxing.boxBoolean(c1823820xS5.I));
                eventMapBuilderNewBuilder.appendParam("did_other_publish_video_when_accept_delay", Boxing.boxBoolean(c1823820xS5.L));
                eventMapBuilderNewBuilder.appendParam("did_other_publish_audio_when_accept_delay", Boxing.boxBoolean(c1823820xS5.K));
                eventMapBuilderNewBuilder.appendParam("did_other_open_camera", Boxing.boxBoolean(c1823820xS5.d));
                eventMapBuilderNewBuilder.appendParam("did_other_open_mic", Boxing.boxBoolean(c1823820xS5.e));
                eventMapBuilderNewBuilder.appendParam("did_other_open_camera_after_accept_delay", Boxing.boxBoolean(c1823820xS5.f));
                eventMapBuilderNewBuilder.appendParam("did_other_open_mic_after_accept_delay", Boxing.boxBoolean(c1823820xS5.g));
                eventMapBuilderNewBuilder.appendParam("did_other_capture_audio", Boxing.boxBoolean(c1823820xS5.u));
                eventMapBuilderNewBuilder.appendParam("did_other_capture_video", Boxing.boxBoolean(c1823820xS5.f3773t));
                eventMapBuilderNewBuilder.appendParam("did_other_publish_audio", Boxing.boxBoolean(c1823820xS5.M));
                eventMapBuilderNewBuilder.appendParam("did_other_publish_video", Boxing.boxBoolean(c1823820xS5.N));
                eventMapBuilderNewBuilder.appendParam("has_other_participator_join_rtc_room", Boxing.boxBoolean(c1823820xS5.B));
                eventMapBuilderNewBuilder.appendParam("self_subscribe_audio_success", Boxing.boxBoolean(c1823820xS5.l));
                eventMapBuilderNewBuilder.appendParam("subscribe_audio_failed_reason", c1823820xS5.n);
                eventMapBuilderNewBuilder.appendParam("subscribe_video_failed_reason", c1823820xS5.o);
                eventMapBuilderNewBuilder.appendParam("self_subscribe_video_success", Boxing.boxBoolean(c1823820xS5.f3772m));
                eventMapBuilderNewBuilder.appendParam("subscribe_audio_duration", c1823820xS5.v);
                eventMapBuilderNewBuilder.appendParam("subscribe_video_duration", c1823820xS5.w);
                eventMapBuilderNewBuilder.appendParam("first_audio_frame_duration", c1823820xS5.S);
                eventMapBuilderNewBuilder.appendParam("first_video_frame_duration", c1823820xS5.Q);
                eventMapBuilderNewBuilder.appendParam("self_join_rtc_room_success", Boxing.boxBoolean(c1823820xS5.C));
                eventMapBuilderNewBuilder.appendParam("max_rtc_user_cnt", c1823820xS5.A);
                eventMapBuilderNewBuilder.appendParam("duration", j);
                eventMapBuilderNewBuilder.appendParam("session_id", xrRoomInfo.LJI.getSessionId());
                String lowerCase = xrRoomInfo.LIZ.name().toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                eventMapBuilderNewBuilder.appendParam("rtc_user_role", lowerCase);
                eventMapBuilderNewBuilder.appendParam("call_type", xrRoomInfo.LJIIIIZZ());
                eventMapBuilderNewBuilder.appendParam("rtc_media_type", xrRoomInfo.LJIILIIL());
                eventMapBuilderNewBuilder.appendParam("in_foreground_when_accept", Boxing.boxBoolean(c1823820xS5.T));
                eventMapBuilderNewBuilder.appendParam("room_id", xrRoomInfo.LJIIZILJ());
                eventMapBuilderNewBuilder.appendParam("source", xrRoomInfo.LJI.getSource());
                eventMapBuilderNewBuilder.appendParam("self_patch_accept_success", Boxing.boxBoolean(c1823820xS5.F));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("rd_im_voip_first_frame_event", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.xr.business.manager.XrFrameMonitorV2", "com.bytedance.android.xr.business.manager.XrFrameMonitorV2$tryLogFirstFrameEvent$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
                c1823820xS5.c.unlock();
                return Unit.INSTANCE;
            } catch (Throwable th) {
                c1823820xS5.c.unlock();
                throw th;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
