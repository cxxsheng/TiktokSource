package com.ss.android.ugc.aweme.sticker.preset.effectugc;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.sticker.preset.effectugc.EffectUGCDownloader;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes2.dex */
public final class EffectUGCDownloader$mobFollowShootEffectUGCSuccess$1 extends Lambda implements Function1<EventMapBuilder, Unit> {
    public final /* synthetic */ long $durDownload;
    public final /* synthetic */ long $durURL;
    public final /* synthetic */ long $duration;
    public final /* synthetic */ String $effectId;
    public final /* synthetic */ boolean $hitCache;
    public final /* synthetic */ boolean $isPreload;
    public final /* synthetic */ String $ugcId;
    public final /* synthetic */ EffectUGCDownloader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectUGCDownloader$mobFollowShootEffectUGCSuccess$1(EffectUGCDownloader effectUGCDownloader, String str, String str2, long j, long j2, long j3, boolean z, boolean z2) {
        super(1);
        this.this$0 = effectUGCDownloader;
        this.$effectId = str;
        this.$ugcId = str2;
        this.$duration = j;
        this.$durURL = j2;
        this.$durDownload = j3;
        this.$hitCache = z;
        this.$isPreload = z2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
        EventMapBuilder creativeMobEvent = eventMapBuilder;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", this.this$0.LIZ);
        creativeMobEvent.appendParam("enter_from", this.this$0.LIZIZ);
        creativeMobEvent.appendParam("event_type", EffectUGCDownloader.EventType.SUCCESS.getValue());
        creativeMobEvent.appendParam("effect_id", this.$effectId);
        creativeMobEvent.appendParam("ugc_id", this.$ugcId);
        creativeMobEvent.appendParam("dur_ms", this.$duration);
        creativeMobEvent.appendParam("dur_request_url", this.$durURL);
        creativeMobEvent.appendParam("dur_download", this.$durDownload);
        creativeMobEvent.appendParam("hit_cache", Boolean.valueOf(this.$hitCache));
        creativeMobEvent.appendParam("is_preload", Boolean.valueOf(this.$isPreload));
        return Unit.INSTANCE;
    }
}
