package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.adjust.config.ImageAdjustMobClick;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.mob.impl.AVUploadPicStickerMobHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS5S2101000_16 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S2101000_16 aLambdaS5S2101000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJI = ImageAdjustMobClick.LJI(aLambdaS5S2101000_16.i3, (VideoPublishEditModel) aLambdaS5S2101000_16.l2);
        eventMapBuilderLJI.appendParam("photo_ratio", aLambdaS5S2101000_16.s0);
        eventMapBuilderLJI.appendParam("pinch_type", aLambdaS5S2101000_16.s1);
        creativeMobEvent.appendParam(eventMapBuilderLJI.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S2101000_16 aLambdaS5S2101000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJII = ImageAdjustMobClick.LJII((CreationData) aLambdaS5S2101000_16.l2, aLambdaS5S2101000_16.i3);
        eventMapBuilderLJII.appendParam("photo_ratio", aLambdaS5S2101000_16.s0);
        eventMapBuilderLJII.appendParam("pinch_type", aLambdaS5S2101000_16.s1);
        creativeMobEvent.appendParam(eventMapBuilderLJII.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS5S2101000_16 aLambdaS5S2101000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        creativeMobEvent.appendParam("shoot_way", ((AVUploadPicStickerMobHelper) aLambdaS5S2101000_16.l2).LIZ.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((AVUploadPicStickerMobHelper) aLambdaS5S2101000_16.l2).LIZ.F);
        creativeMobEvent.appendParam("prop_id", aLambdaS5S2101000_16.s1);
        creativeMobEvent.appendParam("click_content", aLambdaS5S2101000_16.s0);
        creativeMobEvent.appendParam("content_cnt", aLambdaS5S2101000_16.i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S2101000_16(AVUploadPicStickerMobHelper aVUploadPicStickerMobHelper, String str, String str2, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = aVUploadPicStickerMobHelper;
        this.s1 = str;
        this.s0 = str2;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S2101000_16(VideoPublishEditModel videoPublishEditModel, int i, String str, String str2, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = videoPublishEditModel;
        this.i3 = i;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S2101000_16(CreationData creationData, int i, String str, String str2, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = creationData;
        this.i3 = i;
        this.s0 = str;
        this.s1 = str2;
    }
}
