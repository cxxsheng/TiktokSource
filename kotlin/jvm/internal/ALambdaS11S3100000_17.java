package kotlin.jvm.internal;

import X.C0T70;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.text2.edit.ui.TextStickerInputLayoutHelper;
import com.ss.android.ugc.aweme.sticker.text2.edit.ui.VideoTextStickerInputLayoutHelper;
import com.ss.android.ugc.aweme.tools.infini.subtitle.mob.InfiniSubtitleMobKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS11S3100000_17 extends Lambda implements Function1 {
    public final int $t;
    public Object l3;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS11S3100000_17 aLambdaS11S3100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJIIIIZZ = NoteMobUtils.LJIIIIZZ((CreationData) aLambdaS11S3100000_17.l3);
        eventMapBuilderLJIIIIZZ.appendParam("text_template_id", aLambdaS11S3100000_17.s0);
        eventMapBuilderLJIIIIZZ.appendParam("tab_name", aLambdaS11S3100000_17.s1);
        eventMapBuilderLJIIIIZZ.appendParam(MiPushMessage.KEY_TITLE, aLambdaS11S3100000_17.s2);
        creativeMobEvent.appendParam(eventMapBuilderLJIIIIZZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS11S3100000_17 aLambdaS11S3100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZIZ = ((NewCoverMob) aLambdaS11S3100000_17.l3).LIZIZ();
        eventMapBuilderLIZIZ.appendParam("text_template_id", aLambdaS11S3100000_17.s0);
        eventMapBuilderLIZIZ.appendParam(MiPushMessage.KEY_TITLE, aLambdaS11S3100000_17.s2);
        eventMapBuilderLIZIZ.appendParam("tab_name", aLambdaS11S3100000_17.s1);
        creativeMobEvent.appendParam(eventMapBuilderLIZIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS11S3100000_17 aLambdaS11S3100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((VideoTextStickerInputLayoutHelper) aLambdaS11S3100000_17.l3).LIZ.getShortVideoContext().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("action_type", aLambdaS11S3100000_17.s0);
        String str = aLambdaS11S3100000_17.s2;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("typo_word", str);
        String str3 = aLambdaS11S3100000_17.s1;
        if (str3 != null) {
            str2 = str3;
        }
        creativeMobEvent.appendParam("cue_word", str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS11S3100000_17 aLambdaS11S3100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = InfiniSubtitleMobKt.LIZ((CreationData) aLambdaS11S3100000_17.l3);
        String str = aLambdaS11S3100000_17.s0;
        C0T70.LIZIZ(eventMapBuilderLIZ, "enter_from", str, StringExtKt.isNotNullOrEmpty(str));
        eventMapBuilderLIZ.appendParam("enter_method", aLambdaS11S3100000_17.s1);
        eventMapBuilderLIZ.appendParam("language", aLambdaS11S3100000_17.s2);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS11S3100000_17 aLambdaS11S3100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = InfiniSubtitleMobKt.LIZ((CreationData) aLambdaS11S3100000_17.l3);
        eventMapBuilderLIZ.appendParam("enter_from", aLambdaS11S3100000_17.s0);
        eventMapBuilderLIZ.appendParam("is_subtitle", ProfileManager.VERSION);
        eventMapBuilderLIZ.appendParam("enter_method", aLambdaS11S3100000_17.s1);
        eventMapBuilderLIZ.appendParam("language", aLambdaS11S3100000_17.s2);
        eventMapBuilderLIZ.appendParam("is_subtitle", 1);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS11S3100000_17 aLambdaS11S3100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((TextStickerInputLayoutHelper) aLambdaS11S3100000_17.l3).LIZ.getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("action_type", aLambdaS11S3100000_17.s0);
        String str = aLambdaS11S3100000_17.s2;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("typo_word", str);
        String str3 = aLambdaS11S3100000_17.s1;
        if (str3 != null) {
            str2 = str3;
        }
        creativeMobEvent.appendParam("cue_word", str2);
        creativeMobEvent.appendParam("page", "sticker");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S3100000_17(CreationData creationData, String str, String str2, String str3, int i) {
        super(1);
        this.$t = i;
        this.l3 = creationData;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S3100000_17(VideoTextStickerInputLayoutHelper videoTextStickerInputLayoutHelper, String str, String str2, String str3, int i) {
        super(1);
        this.$t = i;
        this.l3 = videoTextStickerInputLayoutHelper;
        this.s0 = str;
        this.s2 = str2;
        this.s1 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S3100000_17(NewCoverMob newCoverMob, String str, String str2, String str3, int i) {
        super(1);
        this.$t = i;
        this.l3 = newCoverMob;
        this.s0 = str;
        this.s2 = str2;
        this.s1 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S3100000_17(TextStickerInputLayoutHelper textStickerInputLayoutHelper, String str, String str2, String str3, int i) {
        super(1);
        this.$t = i;
        this.l3 = textStickerInputLayoutHelper;
        this.s0 = str;
        this.s2 = str2;
        this.s1 = str3;
    }
}
