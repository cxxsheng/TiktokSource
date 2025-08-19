package com.ss.android.ugc.aweme.social;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes5.dex */
public final class StoryServiceImpl$mobResourceDownload$1 extends Lambda implements Function1<EventMapBuilder, Unit> {
    public final /* synthetic */ long $duration;
    public final /* synthetic */ String $errorMsg;
    public final /* synthetic */ Long $fileSize;
    public final /* synthetic */ int $hasCache;
    public final /* synthetic */ String $mimeType;
    public final /* synthetic */ String $shootWay;
    public final /* synthetic */ int $success;
    public final /* synthetic */ String $url;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryServiceImpl$mobResourceDownload$1(long j, int i, int i2, String str, String str2, String str3, Long l, String str4) {
        super(1);
        this.$duration = j;
        this.$success = i;
        this.$hasCache = i2;
        this.$url = str;
        this.$errorMsg = str2;
        this.$shootWay = str3;
        this.$fileSize = l;
        this.$mimeType = str4;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
        EventMapBuilder creativeMobEvent = eventMapBuilder;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("resource_type", "image_album");
        creativeMobEvent.appendParam("duration", this.$duration);
        creativeMobEvent.appendParam("status", this.$success);
        creativeMobEvent.appendParam("has_cache", this.$hasCache);
        creativeMobEvent.appendParam("resource_id", this.$url);
        creativeMobEvent.appendParam("error_msg", this.$errorMsg);
        creativeMobEvent.appendParam("shoot_way", this.$shootWay);
        creativeMobEvent.appendParam("file_size", this.$fileSize);
        creativeMobEvent.appendParam("mime_type", this.$mimeType);
        return Unit.INSTANCE;
    }
}
