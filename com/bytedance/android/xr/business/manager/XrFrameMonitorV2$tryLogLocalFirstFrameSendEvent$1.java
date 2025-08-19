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

@DebugMetadata(c = "com.bytedance.android.xr.business.manager.XrFrameMonitorV2$tryLogLocalFirstFrameSendEvent$1", f = "XrFrameMonitorV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes31.dex */
public final class XrFrameMonitorV2$tryLogLocalFirstFrameSendEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ XrRoomInfo $roomInfo;
    public final /* synthetic */ long $totalDuration;
    public int label;
    public final /* synthetic */ C1823820xS5 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrFrameMonitorV2$tryLogLocalFirstFrameSendEvent$1(C1823820xS5 c1823820xS5, XrRoomInfo xrRoomInfo, long j, Continuation<? super XrFrameMonitorV2$tryLogLocalFirstFrameSendEvent$1> continuation) {
        super(2, continuation);
        this.this$0 = c1823820xS5;
        this.$roomInfo = xrRoomInfo;
        this.$totalDuration = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XrFrameMonitorV2$tryLogLocalFirstFrameSendEvent$1(this.this$0, this.$roomInfo, this.$totalDuration, continuation);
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
                eventMapBuilderNewBuilder.appendParam("self_has_open_mic", Boxing.boxBoolean(c1823820xS5.W));
                eventMapBuilderNewBuilder.appendParam("self_has_open_camera", Boxing.boxBoolean(c1823820xS5.f3770X));
                eventMapBuilderNewBuilder.appendParam("self_open_mic_when_accept", Boxing.boxBoolean(c1823820xS5.U));
                eventMapBuilderNewBuilder.appendParam("self_open_camera_when_accept", Boxing.boxBoolean(c1823820xS5.V));
                eventMapBuilderNewBuilder.appendParam("open_video_publish_success", c1823820xS5.f3771Y);
                eventMapBuilderNewBuilder.appendParam("open_audio_publish_success", c1823820xS5.Z);
                eventMapBuilderNewBuilder.appendParam("open_video_publish_duration", c1823820xS5.H0);
                eventMapBuilderNewBuilder.appendParam("open_audio_publish_duration", c1823820xS5.L0);
                eventMapBuilderNewBuilder.appendParam("first_local_video_frame_width", c1823820xS5.P0);
                eventMapBuilderNewBuilder.appendParam("first_local_video_frame_height", c1823820xS5.V0);
                eventMapBuilderNewBuilder.appendParam("first_local_video_frame_rotation", c1823820xS5.b1);
                eventMapBuilderNewBuilder.appendParam("send_video_frame_success", Boxing.boxBoolean(c1823820xS5.p));
                eventMapBuilderNewBuilder.appendParam("send_audio_frame_success", Boxing.boxBoolean(c1823820xS5.q));
                eventMapBuilderNewBuilder.appendParam("first_local_audio_frame_send_duration", c1823820xS5.y);
                eventMapBuilderNewBuilder.appendParam("first_local_video_frame_send_duration", c1823820xS5.x);
                eventMapBuilderNewBuilder.appendParam("first_local_video_frame_captured", Boxing.boxBoolean(c1823820xS5.g1));
                eventMapBuilderNewBuilder.appendParam("has_other_participator_join_rtc_room", Boxing.boxBoolean(c1823820xS5.B));
                eventMapBuilderNewBuilder.appendParam("first_local_audio_frame_captured", Boxing.boxBoolean(c1823820xS5.p1));
                eventMapBuilderNewBuilder.appendParam("first_local_video_frame_encoded", c1823820xS5.u1);
                eventMapBuilderNewBuilder.appendParam("first_local_audio_frame_encoded", c1823820xS5.v1);
                eventMapBuilderNewBuilder.appendParam("first_local_audio_capture_fail_reason", c1823820xS5.x1);
                eventMapBuilderNewBuilder.appendParam("first_local_video_capture_fail_reason", c1823820xS5.y1);
                eventMapBuilderNewBuilder.appendParam("in_foreground_when_accept", Boxing.boxBoolean(c1823820xS5.T));
                eventMapBuilderNewBuilder.appendParam("max_rtc_user_cnt", c1823820xS5.A);
                eventMapBuilderNewBuilder.appendParam("duration", j);
                eventMapBuilderNewBuilder.appendParam("session_id", xrRoomInfo.LJI.getSessionId());
                String lowerCase = xrRoomInfo.LIZ.name().toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                eventMapBuilderNewBuilder.appendParam("rtc_user_role", lowerCase);
                eventMapBuilderNewBuilder.appendParam("call_type", xrRoomInfo.LJIIIIZZ());
                eventMapBuilderNewBuilder.appendParam("rtc_media_type", xrRoomInfo.LJIILIIL());
                eventMapBuilderNewBuilder.appendParam("room_id", xrRoomInfo.LJIIZILJ());
                eventMapBuilderNewBuilder.appendParam("source", xrRoomInfo.LJI.getSource());
                eventMapBuilderNewBuilder.appendParam("self_join_rtc_room_success", Boxing.boxBoolean(c1823820xS5.C));
                if (c1823820xS5.Z != 1) {
                    eventMapBuilderNewBuilder.appendParam("open_audio_publish_fail_reason", c1823820xS5.C1);
                }
                if (c1823820xS5.f3771Y != 1) {
                    eventMapBuilderNewBuilder.appendParam("open_video_publish_fail_reason", c1823820xS5.H1);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("rd_im_voip_first_frame_send_event", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.xr.business.manager.XrFrameMonitorV2", "com.bytedance.android.xr.business.manager.XrFrameMonitorV2$tryLogLocalFirstFrameSendEvent$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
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
