package kotlin.jvm.internal;

import X.C0T4Q;
import X.InterfaceC744940T3x;
import android.text.TextUtils;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.pitaya.music.MusicClickPredictResult;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.android.ugc.aweme.shortvideo.permission.PublishAdvancedSettingsPanelManager;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.DanmukuSettingItem;
import com.ss.ugc.aweme.commerce.CommerceModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS12S3100000_18 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS12S3100000_18 aLambdaS12S3100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = ((ChapterMob) aLambdaS12S3100000_18.l3).LIZ();
        eventMapBuilderLIZ.appendParam("result_type", aLambdaS12S3100000_18.s1);
        eventMapBuilderLIZ.appendParam("result_reason", aLambdaS12S3100000_18.s0);
        eventMapBuilderLIZ.appendParam("token", aLambdaS12S3100000_18.s2);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS12S3100000_18 aLambdaS12S3100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ((PublishAdvancedSettingsPanelManager) aLambdaS12S3100000_18.l3).LIZ(creativeMobEvent);
        creativeMobEvent.appendParam("from_status", aLambdaS12S3100000_18.s1);
        creativeMobEvent.appendParam("to_status", aLambdaS12S3100000_18.s2);
        creativeMobEvent.appendParam("enter_from", aLambdaS12S3100000_18.s0);
        creativeMobEvent.appendParam("enter_method", "privacy_setting");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS12S3100000_18 aLambdaS12S3100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        DanmukuSettingItem danmukuSettingItem = (DanmukuSettingItem) aLambdaS12S3100000_18.l3;
        C0T4Q.LIZ(creativeMobEvent, danmukuSettingItem.LIZ, danmukuSettingItem.LIZIZ.getPageType());
        creativeMobEvent.appendParam("from_status", aLambdaS12S3100000_18.s1);
        creativeMobEvent.appendParam("to_status", aLambdaS12S3100000_18.s2);
        creativeMobEvent.appendParam("enter_from", aLambdaS12S3100000_18.s0);
        creativeMobEvent.appendParam("enter_method", "privacy_setting");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS12S3100000_18 aLambdaS12S3100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String scene = ((MusicClickPredictResult) aLambdaS12S3100000_18.l3).getScene();
        String str = "";
        if (scene == null) {
            scene = "";
        }
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, scene);
        creativeMobEvent.appendParam("predict_result", ((MusicClickPredictResult) aLambdaS12S3100000_18.l3).getMusicClickPredictResult() ? 1 : 0);
        creativeMobEvent.appendParam("business_sense", ((MusicClickPredictResult) aLambdaS12S3100000_18.l3).getBusinessName());
        creativeMobEvent.appendParam("model_version", ((MusicClickPredictResult) aLambdaS12S3100000_18.l3).getModelVersion());
        String modelInput = ((MusicClickPredictResult) aLambdaS12S3100000_18.l3).getModelInput();
        if (modelInput == null) {
            modelInput = "";
        }
        creativeMobEvent.appendParam("model_input", modelInput);
        String modelOutPut = ((MusicClickPredictResult) aLambdaS12S3100000_18.l3).getModelOutPut();
        if (modelOutPut != null) {
            str = modelOutPut;
        }
        creativeMobEvent.appendParam("model_output", str);
        creativeMobEvent.appendParam("duration", ((MusicClickPredictResult) aLambdaS12S3100000_18.l3).getDuration());
        creativeMobEvent.appendParam("success", ((MusicClickPredictResult) aLambdaS12S3100000_18.l3).getSuccess() ? 1 : 0);
        creativeMobEvent.appendParam("error_code", ((MusicClickPredictResult) aLambdaS12S3100000_18.l3).getErrorCode());
        creativeMobEvent.appendParam("enter_from", aLambdaS12S3100000_18.s1);
        creativeMobEvent.appendParam("shoot_way", aLambdaS12S3100000_18.s2);
        creativeMobEvent.appendParam("creation_id", aLambdaS12S3100000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS12S3100000_18 aLambdaS12S3100000_18, Object obj) {
        String nationalTaskEnterFrom;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("search_params", aLambdaS12S3100000_18.s1);
        creativeMobEvent.appendParam("prop_list", aLambdaS12S3100000_18.s2);
        creativeMobEvent.appendParam("shoot_way", ((InterfaceC744940T3x) aLambdaS12S3100000_18.l3).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((InterfaceC744940T3x) aLambdaS12S3100000_18.l3).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("is_draft", ((InterfaceC744940T3x) aLambdaS12S3100000_18.l3).LJIJ() ? 1 : 0);
        if (TextUtils.equals(((InterfaceC744940T3x) aLambdaS12S3100000_18.l3).getEditReportModel().getShootWay(), "task_platform")) {
            InterfaceC744940T3x mModel = (InterfaceC744940T3x) aLambdaS12S3100000_18.l3;
            Intrinsics.checkNotNullParameter(mModel, "mModel");
            CommerceModel commerceModel = mModel.getCommerceModel();
            if (commerceModel == null || (nationalTaskEnterFrom = commerceModel.getNationalTaskEnterFrom()) == null) {
                nationalTaskEnterFrom = "";
            }
            creativeMobEvent.appendParam("enter_from", nationalTaskEnterFrom);
        } else {
            creativeMobEvent.appendParam("enter_from", aLambdaS12S3100000_18.s0);
        }
        creativeMobEvent.appendParam("search_id_list", ((InterfaceC744940T3x) aLambdaS12S3100000_18.l3).Gp());
        creativeMobEvent.appendParam("search_result_id_list", ((InterfaceC744940T3x) aLambdaS12S3100000_18.l3).Pj());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S3100000_18(DanmukuSettingItem danmukuSettingItem, String str, String str2, String str3, int i) {
        super(1);
        this.$t = i;
        this.l3 = danmukuSettingItem;
        this.s1 = str;
        this.s2 = str2;
        this.s0 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S3100000_18(MusicClickPredictResult musicClickPredictResult, String str, String str2, String str3, int i) {
        super(1);
        this.$t = i;
        this.l3 = musicClickPredictResult;
        this.s1 = str;
        this.s2 = str2;
        this.s0 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S3100000_18(PublishAdvancedSettingsPanelManager publishAdvancedSettingsPanelManager, String str, String str2, String str3, int i) {
        super(1);
        this.$t = i;
        this.l3 = publishAdvancedSettingsPanelManager;
        this.s1 = str;
        this.s2 = str2;
        this.s0 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S3100000_18(ChapterMob chapterMob, String str, String str2, String str3, int i) {
        super(1);
        this.$t = i;
        this.l3 = chapterMob;
        this.s1 = str;
        this.s0 = str2;
        this.s2 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S3100000_18(String str, String str2, InterfaceC744940T3x interfaceC744940T3x, String str3, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s2 = str2;
        this.l3 = interfaceC744940T3x;
        this.s0 = str3;
    }
}
