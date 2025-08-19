package com.ss.android.ugc.aweme.tools.infini.music.edit.panel;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes11.dex */
public final class InfiniMusicAnchorComponent$logLunaStarAnchorRequest$1 extends Lambda implements Function1<EventMapBuilder, Unit> {
    public final /* synthetic */ int $cachedAutoBindStatus;
    public final /* synthetic */ int $existedAnchorType;
    public final /* synthetic */ Boolean $isSameMusic;
    public final /* synthetic */ String $lunaSongId;
    public final /* synthetic */ String $openPlatformClientKey;
    public final /* synthetic */ String $originMusicId;
    public final /* synthetic */ String $stage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniMusicAnchorComponent$logLunaStarAnchorRequest$1(String str, int i, int i2, String str2, String str3, String str4, Boolean bool) {
        super(1);
        this.$stage = str;
        this.$cachedAutoBindStatus = i;
        this.$existedAnchorType = i2;
        this.$openPlatformClientKey = str2;
        this.$originMusicId = str3;
        this.$lunaSongId = str4;
        this.$isSameMusic = bool;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
        EventMapBuilder creativeMobEvent = eventMapBuilder;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("stage", this.$stage);
        creativeMobEvent.appendParam("auto_bind_status", this.$cachedAutoBindStatus);
        creativeMobEvent.appendParam("existed_anchor_type", this.$existedAnchorType);
        String str = this.$openPlatformClientKey;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("open_platform_client_key", str);
        creativeMobEvent.appendParam("clip_id", this.$originMusicId);
        String str3 = this.$lunaSongId;
        if (str3 != null) {
            str2 = str3;
        }
        creativeMobEvent.appendParam("song_id", str2);
        Boolean bool = this.$isSameMusic;
        if (bool != null) {
            creativeMobEvent.appendParam("is_same_music", Boolean.valueOf(bool.booleanValue()));
        }
        return Unit.INSTANCE;
    }
}
