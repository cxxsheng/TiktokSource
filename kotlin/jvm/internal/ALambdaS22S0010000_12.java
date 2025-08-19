package kotlin.jvm.internal;

import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.playlet.tab.PlayletTabAwemeDataFetch;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.LandingStrategyDsl;
import com.ss.android.ugc.aweme.services.composer.editor.HDRComposer;
import com.ss.android.ugc.aweme.services.composer.feature.ComponentLoadMode;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfigDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditorDSL;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS22S0010000_12 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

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
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S0010000_12(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS22S0010000_12 aLambdaS22S0010000_12, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.valueOf(aLambdaS22S0010000_12.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS22S0010000_12 aLambdaS22S0010000_12, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.valueOf(!aLambdaS22S0010000_12.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS22S0010000_12 aLambdaS22S0010000_12, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.valueOf(aLambdaS22S0010000_12.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS22S0010000_12 aLambdaS22S0010000_12, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.valueOf(aLambdaS22S0010000_12.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS22S0010000_12 aLambdaS22S0010000_12, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.valueOf(aLambdaS22S0010000_12.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS22S0010000_12 aLambdaS22S0010000_12, Object obj) {
        LandingStrategyDsl landingStrategy = (LandingStrategyDsl) obj;
        Intrinsics.checkNotNullParameter(landingStrategy, "$this$landingStrategy");
        landingStrategy.setNoLanding(aLambdaS22S0010000_12.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS22S0010000_12 aLambdaS22S0010000_12, Object obj) {
        JsonObject jsonObject = (JsonObject) obj;
        if (aLambdaS22S0010000_12.z0) {
            PlayletTabAwemeDataFetch.LIZIZ = jsonObject;
        } else {
            PlayletTabAwemeDataFetch.LIZ(jsonObject);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS22S0010000_12 aLambdaS22S0010000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.memoriesService().localMemoryHelper().setMemoriesEntranceStatus(aLambdaS22S0010000_12.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS22S0010000_12 aLambdaS22S0010000_12, Object obj) {
        HDRComposer hdr = (HDRComposer) obj;
        Intrinsics.checkNotNullParameter(hdr, "$this$hdr");
        hdr.setEnable(Boolean.valueOf(aLambdaS22S0010000_12.z0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS22S0010000_12 aLambdaS22S0010000_12, Object obj) {
        HDRComposer hdr = (HDRComposer) obj;
        Intrinsics.checkNotNullParameter(hdr, "$this$hdr");
        hdr.setEnable(Boolean.valueOf(aLambdaS22S0010000_12.z0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS22S0010000_12 aLambdaS22S0010000_12, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        if (aLambdaS22S0010000_12.z0) {
            str = "checked";
        } else {
            str = "unchecked";
        }
        creativeMobEvent.appendParam("check_status", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS22S0010000_12 aLambdaS22S0010000_12, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        if (aLambdaS22S0010000_12.z0) {
            str = "checked";
        } else {
            str = "unchecked";
        }
        creativeMobEvent.appendParam("check_status", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS22S0010000_12 aLambdaS22S0010000_12, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (aLambdaS22S0010000_12.z0) {
            str = "create_new";
        } else {
            str = "add_to_album";
        }
        creativeMobEvent.appendParam("choose_album", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS22S0010000_12 aLambdaS22S0010000_12, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (aLambdaS22S0010000_12.z0) {
            str = "inside_photo";
        } else {
            str = "inside_album";
        }
        creativeMobEvent.appendParam("enter_from", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS22S0010000_12 aLambdaS22S0010000_12, Object obj) {
        PageEditorDSL editor = (PageEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.setComponentLoadMode(ComponentLoadMode.INCREASE);
        editor.setForceUseIncreaseMode(Boolean.valueOf(aLambdaS22S0010000_12.z0));
        editor.feature(new ALambdaS45S0010000_38(aLambdaS22S0010000_12.z0, 10));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS22S0010000_12 aLambdaS22S0010000_12, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(AFLambdaS396S0000000_38.get$arr$(758));
        featureConfig.editor(new ALambdaS22S0010000_12(aLambdaS22S0010000_12.z0, 12));
        return Unit.INSTANCE;
    }
}
