package kotlin.jvm.internal;

import X.C284420Ayb;
import X.C764880Tsh;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.coverchoose.CoverEventInfo;
import com.ss.android.ugc.aweme.setting.performance.PublishPrivacyParamsOpt;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi.NaviScene;
import com.ss.android.ugc.aweme.utils.StoryPermissionBeforePublishChecker;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS3S2201000_18 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public Object l2;
    public Object l3;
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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS3S2201000_18 aLambdaS3S2201000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS3S2201000_18.s0);
        creativeMobEvent.appendParam("privacy_status", aLambdaS3S2201000_18.i4);
        Object objValueOf = null;
        creativeMobEvent.appendParam("check_stack", CollectionsKt___CollectionsKt.joinToString$default(StoryPermissionBeforePublishChecker.LIZJ, null, null, null, 0, null, null, 63, null));
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, "click_publish_check");
        creativeMobEvent.appendParam("user_list", C284420Ayb.LIZ((List) aLambdaS3S2201000_18.l2));
        C764880Tsh c764880Tsh = (C764880Tsh) aLambdaS3S2201000_18.l3;
        List<String> list = null;
        if (c764880Tsh != null) {
            objValueOf = Integer.valueOf(c764880Tsh.LIZ);
        }
        creativeMobEvent.appendParam("origin_privacy_status", objValueOf);
        C764880Tsh c764880Tsh2 = (C764880Tsh) aLambdaS3S2201000_18.l3;
        if (c764880Tsh2 != null) {
            list = c764880Tsh2.LIZLLL;
        }
        creativeMobEvent.appendParam("origin_user_list", C284420Ayb.LIZ(list));
        Lazy lazy = PublishPrivacyParamsOpt.LIZ;
        creativeMobEvent.appendParam("hit_exp", PublishPrivacyParamsOpt.LIZ(aLambdaS3S2201000_18.s1) ? 1 : 0);
        creativeMobEvent.appendParam("shoot_way", aLambdaS3S2201000_18.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S2201000_18 aLambdaS3S2201000_18, Object obj) {
        String str;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("item_id", aLambdaS3S2201000_18.s1);
        creativeMobEvent.appendParam("cover_shape", aLambdaS3S2201000_18.s0);
        String enterFrom = ((NaviScene) aLambdaS3S2201000_18.l3).LLLFF().getEnterFrom();
        if (enterFrom == null) {
            enterFrom = "";
        }
        creativeMobEvent.appendParam("enter_from", enterFrom);
        creativeMobEvent.appendParam("is_from_after_pub_detect", aLambdaS3S2201000_18.i4);
        if (((NaviScene) aLambdaS3S2201000_18.l3).LLJLLIL().LIZ()) {
            str = "picture";
        } else {
            str = "template";
        }
        creativeMobEvent.appendParam("detect_click_page", str);
        if (((NaviScene) aLambdaS3S2201000_18.l3).LLLILZJ()) {
            str2 = "after_pub";
        } else {
            str2 = "before_pub";
        }
        creativeMobEvent.appendParam("occur_stage", str2);
        CoverEventInfo coverEventInfo = (CoverEventInfo) aLambdaS3S2201000_18.l2;
        if (coverEventInfo != null) {
            creativeMobEvent.appendParam("detect_result", coverEventInfo.getDetectResult());
            creativeMobEvent.appendParam("low_quality_num", coverEventInfo.getLowQualityNum());
            creativeMobEvent.appendParam("low_quality_detail", coverEventInfo.getLowQualityDetail());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S2201000_18 aLambdaS3S2201000_18, Object obj) {
        String str;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("item_id", aLambdaS3S2201000_18.s1);
        creativeMobEvent.appendParam("cover_shape", aLambdaS3S2201000_18.s0);
        String enterFrom = ((NaviScene) aLambdaS3S2201000_18.l3).LLLFF().getEnterFrom();
        if (enterFrom == null) {
            enterFrom = "";
        }
        creativeMobEvent.appendParam("enter_from", enterFrom);
        creativeMobEvent.appendParam("is_from_after_pub_detect", aLambdaS3S2201000_18.i4);
        if (((NaviScene) aLambdaS3S2201000_18.l3).LLJLLIL().LIZ()) {
            str = "picture";
        } else {
            str = "template";
        }
        creativeMobEvent.appendParam("detect_click_page", str);
        if (((NaviScene) aLambdaS3S2201000_18.l3).LLLILZJ()) {
            str2 = "after_pub";
        } else {
            str2 = "before_pub";
        }
        creativeMobEvent.appendParam("occur_stage", str2);
        CoverEventInfo coverEventInfo = (CoverEventInfo) aLambdaS3S2201000_18.l2;
        if (coverEventInfo != null) {
            creativeMobEvent.appendParam("detect_result", coverEventInfo.getDetectResult());
            creativeMobEvent.appendParam("low_quality_num", coverEventInfo.getLowQualityNum());
            creativeMobEvent.appendParam("low_quality_detail", coverEventInfo.getLowQualityDetail());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS3S2201000_18(String str, String str2, int i, List<String> list, C764880Tsh c764880Tsh, String str3) {
        super(1);
        this.$t = str3;
        this.s0 = str;
        this.i4 = str2;
        this.l2 = i;
        this.l3 = list;
        this.s1 = c764880Tsh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S2201000_18(String str, String str2, NaviScene naviScene, int i, CoverEventInfo coverEventInfo, int i2) {
        super(1);
        this.$t = i2;
        this.s1 = str;
        this.s0 = str2;
        this.l3 = naviScene;
        this.i4 = i;
        this.l2 = coverEventInfo;
    }
}
