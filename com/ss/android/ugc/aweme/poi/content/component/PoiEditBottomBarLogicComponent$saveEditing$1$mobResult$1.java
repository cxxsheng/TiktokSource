package com.ss.android.ugc.aweme.poi.content.component;

import X.C688270QsQ;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.manager.VEImageBufferManager;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes5.dex */
public final class PoiEditBottomBarLogicComponent$saveEditing$1$mobResult$1 extends Lambda implements Function1<EventMapBuilder, Unit> {
    public final /* synthetic */ long $duration;
    public final /* synthetic */ String $errMsg;
    public final /* synthetic */ boolean $isSucceed;
    public final /* synthetic */ VideoPublishEditModel $model;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiEditBottomBarLogicComponent$saveEditing$1$mobResult$1(long j, VideoPublishEditModel videoPublishEditModel, boolean z, String str) {
        super(1);
        this.$duration = j;
        this.$model = videoPublishEditModel;
        this.$isSucceed = z;
        this.$errMsg = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
        EventMapBuilder creativeMobEvent = eventMapBuilder;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", C688270QsQ.LIZ);
        creativeMobEvent.appendParam("duration", this.$duration);
        creativeMobEvent.appendParam("pic_cnt", this.$model.getImageAlbumData().getImageAlbumItems().size());
        VEImageBufferManager vEImageBufferManager = VEImageBufferManager.LIZ;
        creativeMobEvent.appendParam("update_status", this.$isSucceed ? 1 : 0);
        String str = this.$errMsg;
        if (str != null) {
            creativeMobEvent.appendParam("error_msg", str);
        }
        return Unit.INSTANCE;
    }
}
