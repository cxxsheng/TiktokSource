package kotlin.jvm.internal;

import X.C711590Row;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.subtitle.mob.InfiniSubtitleMobKt;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SlotsType;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS1S2210000_17 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;
    public boolean z4;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S2210000_17 aLambdaS1S2210000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = InfiniSubtitleMobKt.LIZ((CreationData) aLambdaS1S2210000_17.l2);
        if (aLambdaS1S2210000_17.z4) {
            str = "clip_edit_page";
        } else {
            str = "video_edit_page";
        }
        eventMapBuilderLIZ.appendParam("enter_from", str);
        eventMapBuilderLIZ.appendParam("enter_method", aLambdaS1S2210000_17.s0);
        eventMapBuilderLIZ.appendParam("recognition_status", aLambdaS1S2210000_17.s1);
        String strName = ((SlotsType) aLambdaS1S2210000_17.l3).name();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        eventMapBuilderLIZ.appendParam("track_type", lowerCase);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S2210000_17 aLambdaS1S2210000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = InfiniSubtitleMobKt.LIZ((CreationData) aLambdaS1S2210000_17.l2);
        if (aLambdaS1S2210000_17.z4) {
            str = "clip_edit_page";
        } else {
            str = "video_edit_page";
        }
        eventMapBuilderLIZ.appendParam("enter_from", str);
        eventMapBuilderLIZ.appendParam("enter_method", aLambdaS1S2210000_17.s0);
        eventMapBuilderLIZ.appendParam("recognition_status", aLambdaS1S2210000_17.s1);
        String strName = ((SlotsType) aLambdaS1S2210000_17.l3).name();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        eventMapBuilderLIZ.appendParam("track_type", lowerCase);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S2210000_17 aLambdaS1S2210000_17, Object obj) {
        String str;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair<Integer, Integer> pairLJJLIIIJ = MobUtilsKt.LJJLIIIJ((VideoPublishEditModel) aLambdaS1S2210000_17.l3);
        int iIntValue = pairLJJLIIIJ.getFirst().intValue();
        int iIntValue2 = pairLJJLIIIJ.getSecond().intValue();
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS1S2210000_17.l3).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("enter_from", aLambdaS1S2210000_17.s0);
        String str3 = aLambdaS1S2210000_17.s1;
        if (str3 == null) {
            str3 = "click_cover";
        }
        creativeMobEvent.appendParam("enter_method", str3);
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS1S2210000_17.l3).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("shoot_entrance", ((VideoPublishEditModel) aLambdaS1S2210000_17.l3).getEditReportModel().getStoryShootEntrance());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS1S2210000_17.l3));
        creativeMobEvent.appendParam("content_source", ((VideoPublishEditModel) aLambdaS1S2210000_17.l3).getEditReportModel().getContentSource());
        int i = 1;
        if (iIntValue + iIntValue2 <= 1) {
            i = 0;
        }
        creativeMobEvent.appendParam("is_multi_content", i);
        creativeMobEvent.appendParam("photo_source", ((VideoPublishEditModel) aLambdaS1S2210000_17.l3).getEditReportModel().getPhotoSource());
        if (aLambdaS1S2210000_17.z4) {
            str = "cover_choose";
        } else {
            str = "cover_edit";
        }
        creativeMobEvent.appendParam("click_btn_type", str);
        creativeMobEvent.appendParam("publish_content_type", VideoPublishEditModelExtKt.LJJJJIZL((VideoPublishEditModel) aLambdaS1S2210000_17.l3));
        if (((VideoPublishEditModel) aLambdaS1S2210000_17.l3).isEditAwemeMode()) {
            creativeMobEvent.appendParam("is_again_edit", ProfileManager.VERSION);
        } else {
            creativeMobEvent.appendParam("is_again_edit", "0");
        }
        C711590Row.LIZ((VideoPublishEditModel) aLambdaS1S2210000_17.l3, creativeMobEvent);
        if (((VideoPublishEditModel) aLambdaS1S2210000_17.l3).getPublishModel().isCoverImageEdited()) {
            str2 = "edit";
        } else {
            str2 = "add";
        }
        creativeMobEvent.appendParam("action_type", str2);
        Map<? extends String, ? extends String> map = (Map) aLambdaS1S2210000_17.l2;
        if (map != null) {
            creativeMobEvent.appendParam(map);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S2210000_17(CreationData creationData, boolean z, String str, String str2, SlotsType slotsType, int i) {
        super(1);
        this.$t = i;
        this.l2 = creationData;
        this.z4 = z;
        this.s0 = str;
        this.s1 = str2;
        this.l3 = slotsType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S2210000_17(VideoPublishEditModel videoPublishEditModel, VideoPublishEditModel videoPublishEditModel2, String str, String str2, boolean z, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l3 = videoPublishEditModel;
        this.s0 = videoPublishEditModel2;
        this.s1 = str;
        this.z4 = str2;
        this.l2 = z;
    }
}
