package com.ss.android.ugc.aweme.external.ui;

import X.C0LLI;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public final class RecordServiceBaseImpl$splitVideoAudioSuspend$2$splitParams$1$mobSplit$1 extends Lambda implements Function1<EventMapBuilder, Unit> {
    public final /* synthetic */ C0LLI $config;
    public final /* synthetic */ String $errorCode;
    public final /* synthetic */ String $errorMsg;
    public final /* synthetic */ Ref.BooleanRef $optimizeEnable;
    public final /* synthetic */ RecordConfig $recordConfig;
    public final /* synthetic */ long $startTime;
    public final /* synthetic */ int $status;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordServiceBaseImpl$splitVideoAudioSuspend$2$splitParams$1$mobSplit$1(RecordConfig recordConfig, long j, int i, Ref.BooleanRef booleanRef, String str, String str2, C0LLI c0lli) {
        super(1);
        this.$recordConfig = recordConfig;
        this.$startTime = j;
        this.$status = i;
        this.$optimizeEnable = booleanRef;
        this.$errorCode = str;
        this.$errorMsg = str2;
        this.$config = c0lli;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
        String creationId;
        String enterFrom;
        String enterMethod;
        String shootway;
        String groupId;
        String groupId2;
        String musicId;
        Long awemeDuration;
        MusicModel musicModel;
        EventMapBuilder creativeMobEvent = eventMapBuilder;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        RecordConfig recordConfig = this.$recordConfig;
        Integer videoCoding = null;
        if (recordConfig != null) {
            creationId = recordConfig.getCreationId();
        } else {
            creationId = null;
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        RecordConfig recordConfig2 = this.$recordConfig;
        if (recordConfig2 != null) {
            enterFrom = recordConfig2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        creativeMobEvent.appendParam("enter_from", enterFrom);
        RecordConfig recordConfig3 = this.$recordConfig;
        if (recordConfig3 != null) {
            enterMethod = recordConfig3.getEnterMethod();
        } else {
            enterMethod = null;
        }
        creativeMobEvent.appendParam("enter_method", enterMethod);
        RecordConfig recordConfig4 = this.$recordConfig;
        if (recordConfig4 != null) {
            shootway = recordConfig4.getShootway();
        } else {
            shootway = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootway);
        RecordConfig recordConfig5 = this.$recordConfig;
        if (recordConfig5 == null || (groupId = recordConfig5.getDuetOriginId()) == null) {
            RecordConfig recordConfig6 = this.$recordConfig;
            if (recordConfig6 != null) {
                groupId = recordConfig6.getGroupId();
            } else {
                groupId = null;
            }
        }
        creativeMobEvent.appendParam("duet_original_group_id", groupId);
        RecordConfig recordConfig7 = this.$recordConfig;
        if (recordConfig7 != null) {
            groupId2 = recordConfig7.getGroupId();
        } else {
            groupId2 = null;
        }
        creativeMobEvent.appendParam("duet_group_id", groupId2);
        RecordConfig recordConfig8 = this.$recordConfig;
        if (recordConfig8 != null && (musicModel = recordConfig8.getMusicModel()) != null) {
            musicId = musicModel.getMusicId();
        } else {
            musicId = null;
        }
        creativeMobEvent.appendParam("origin_music_id", musicId);
        creativeMobEvent.appendParam("duration", System.currentTimeMillis() - this.$startTime);
        creativeMobEvent.appendParam("status_code", this.$status);
        RecordConfig recordConfig9 = this.$recordConfig;
        if (recordConfig9 != null) {
            awemeDuration = recordConfig9.getAwemeDuration();
        } else {
            awemeDuration = null;
        }
        creativeMobEvent.appendParam("duet_group_duration", awemeDuration);
        RecordConfig recordConfig10 = this.$recordConfig;
        if (recordConfig10 != null) {
            videoCoding = recordConfig10.getVideoCoding();
        }
        creativeMobEvent.appendParam("video_coding", videoCoding);
        creativeMobEvent.appendParam("optimizeEnable", Boolean.valueOf(this.$optimizeEnable.element));
        creativeMobEvent.appendParam("error_code", this.$errorCode);
        creativeMobEvent.appendParam("error_msg", this.$errorMsg);
        creativeMobEvent.appendParam("source", this.$config.LJI);
        return Unit.INSTANCE;
    }
}
