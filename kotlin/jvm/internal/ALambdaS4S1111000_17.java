package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleMobExtKt;
import com.ss.android.ugc.aweme.tools.infini.subtitle.mob.InfiniSubtitleMobKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS4S1111000_17 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l1;
    public String s0;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S1111000_17 aLambdaS4S1111000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = SubtitleMobExtKt.LIZ((VideoPublishEditModel) aLambdaS4S1111000_17.l1, false);
        eventMapBuilderLIZ.appendParam("language", aLambdaS4S1111000_17.s0);
        eventMapBuilderLIZ.appendParam("subtitle_cnt", aLambdaS4S1111000_17.i3);
        eventMapBuilderLIZ.appendParam("status", aLambdaS4S1111000_17.z2 ? 1 : 0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS4S1111000_17 aLambdaS4S1111000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = InfiniSubtitleMobKt.LIZ((CreationData) aLambdaS4S1111000_17.l1);
        eventMapBuilderLIZ.appendParam("enter_from", "video_edit_page");
        eventMapBuilderLIZ.appendParam("subtitle_cnt", aLambdaS4S1111000_17.i3);
        eventMapBuilderLIZ.appendParam("is_delete_subtitle", aLambdaS4S1111000_17.z2 ? 1 : 0);
        eventMapBuilderLIZ.appendParam("exit_method", aLambdaS4S1111000_17.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S1111000_17 aLambdaS4S1111000_17, Object obj) {
        String str;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((EditInfoStickerConfigure) aLambdaS4S1111000_17.l1).LIZ);
        creativeMobEvent.appendParam("draft_id", ((EditInfoStickerConfigure) aLambdaS4S1111000_17.l1).LIZIZ);
        if (aLambdaS4S1111000_17.z2) {
            str = "edit_post_page";
        } else {
            str = "video_edit_page";
        }
        creativeMobEvent.appendParam("enter_from", str);
        creativeMobEvent.appendParam("prop_id", aLambdaS4S1111000_17.s0);
        creativeMobEvent.appendParam("shoot_way", ((EditInfoStickerConfigure) aLambdaS4S1111000_17.l1).LIZJ);
        if (aLambdaS4S1111000_17.i3 == 0) {
            str2 = "finger_gesture";
        } else {
            str2 = "click_button";
        }
        creativeMobEvent.appendParam("enter_method", str2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S1111000_17(CreationData creationData, int i, boolean z, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = creationData;
        this.i3 = i;
        this.z2 = z;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S1111000_17(VideoPublishEditModel videoPublishEditModel, String str, int i, boolean z, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = videoPublishEditModel;
        this.s0 = str;
        this.i3 = i;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S1111000_17(EditInfoStickerConfigure editInfoStickerConfigure, boolean z, String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = editInfoStickerConfigure;
        this.z2 = z;
        this.s0 = str;
        this.i3 = i;
    }
}
