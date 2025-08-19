package com.ss.android.ugc.aweme.memories.cloudalbum.utils;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes45.dex */
public final class EcMob$mobPlayResult$1 extends Lambda implements Function1<EventMapBuilder, Unit> {
    public final /* synthetic */ long $albumId;
    public final /* synthetic */ String $assetId;
    public final /* synthetic */ long $duration;
    public final /* synthetic */ Integer $errorCode;
    public final /* synthetic */ String $errorMsg;
    public final /* synthetic */ boolean $isSuccess;
    public final /* synthetic */ String $mediaType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcMob$mobPlayResult$1(boolean z, long j, String str, String str2, long j2, Integer num, String str3) {
        super(1);
        this.$isSuccess = z;
        this.$duration = j;
        this.$assetId = str;
        this.$mediaType = str2;
        this.$albumId = j2;
        this.$errorCode = num;
        this.$errorMsg = str3;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
        EventMapBuilder creativeMobEvent = eventMapBuilder;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", !this.$isSuccess ? 1 : 0);
        creativeMobEvent.appendParam("duration", this.$duration);
        creativeMobEvent.appendParam("asset_id", this.$assetId);
        creativeMobEvent.appendParam("media_type", this.$mediaType);
        creativeMobEvent.appendParam("album_id", String.valueOf(this.$albumId));
        if (!this.$isSuccess) {
            creativeMobEvent.appendParam("error_code", this.$errorCode);
            creativeMobEvent.appendParam("error_msg", this.$errorMsg);
        }
        return Unit.INSTANCE;
    }
}
