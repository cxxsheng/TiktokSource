package com.ss.android.ugc.aweme.album.ui.mixed;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes9.dex */
public final class VideoImageMixedMobEventHelper$mobEcCommentBottomBtnClick$1 extends Lambda implements Function1<EventMapBuilder, Unit> {
    public final /* synthetic */ boolean $isEdit;
    public final /* synthetic */ int $picNum;
    public final /* synthetic */ String $shootWay;
    public final /* synthetic */ String $tabName;
    public final /* synthetic */ int $videoNum;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoImageMixedMobEventHelper$mobEcCommentBottomBtnClick$1(boolean z, String str, String str2, int i, int i2) {
        super(1);
        this.$isEdit = z;
        this.$shootWay = str;
        this.$tabName = str2;
        this.$picNum = i;
        this.$videoNum = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
        String str;
        EventMapBuilder creativeMobEvent = eventMapBuilder;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (this.$isEdit) {
            str = "edit";
        } else {
            str = UGCMonitor.EVENT_COMMENT;
        }
        creativeMobEvent.appendParam("button_type", str);
        creativeMobEvent.appendParam("shoot_way", this.$shootWay);
        creativeMobEvent.appendParam("tab_name", this.$tabName);
        creativeMobEvent.appendParam("pic_num", this.$picNum);
        creativeMobEvent.appendParam("video_num", this.$videoNum);
        return Unit.INSTANCE;
    }
}
