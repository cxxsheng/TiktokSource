package kotlin.jvm.internal;

import X.C0GK2;
import X.C0GNX;
import X.C0GNZ;
import X.C0HQ8;
import X.C2268221DjV;
import X.C406070FpK;
import X.C408400Ft5;
import X.C414570G7g;
import X.C418770GNk;
import X.C765500Tth;
import android.content.Intent;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.album.AlbumComposerCompat;
import com.ss.android.ugc.aweme.services.composer.camera.CameraComposerDsl;
import com.ss.android.ugc.aweme.services.composer.camera.ModeDsl;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.editor.Audio;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.feature.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.cutsamemv.helper.MobHelper;
import com.ss.ugc.aweme.creation.TmpChunJieConfig;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes2.dex */
public class ALambdaS60S1000000_9 extends Lambda implements Function1 {
    public final int $t;
    public String s0;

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
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            case 54:
                return invoke$54(this, obj);
            case 55:
                return invoke$55(this, obj);
            case 56:
                return invoke$56(this, obj);
            case 57:
                return invoke$57(this, obj);
            case 58:
                return invoke$58(this, obj);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj);
            case 60:
                return invoke$60(this, obj);
            case 61:
                return invoke$61(this, obj);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS60S1000000_9(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        ModeDsl mode = (ModeDsl) obj;
        Intrinsics.checkNotNullParameter(mode, "$this$mode");
        mode.setCurrentMode(aLambdaS60S1000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setAutoLoadMusicId(aLambdaS60S1000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setAutoLoadMusicId(aLambdaS60S1000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setAutoLoadMusicId(aLambdaS60S1000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setAutoLoadMusicId(aLambdaS60S1000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setAutoLoadMusicId(aLambdaS60S1000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setAutoLoadMusicId(aLambdaS60S1000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setAutoLoadMusicId(aLambdaS60S1000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setAutoLoadMusicId(aLambdaS60S1000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setAutoLoadMusicId(aLambdaS60S1000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setAutoLoadMusicId(aLambdaS60S1000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setAutoLoadMusicId(aLambdaS60S1000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.appendParam("edit_slide_scene", aLambdaS60S1000000_9.s0);
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.appendParam("edit_slide_scene", aLambdaS60S1000000_9.s0);
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        C406070FpK c406070FpK;
        Map map = (Map) obj;
        Intrinsics.checkNotNullParameter(map, "map");
        List list = (List) map.get(aLambdaS60S1000000_9.s0);
        if (list != null && (c406070FpK = (C406070FpK) CollectionsKt___CollectionsKt.firstOrNull(list)) != null) {
            return c406070FpK.LIZJ;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setCreationId(aLambdaS60S1000000_9.s0);
        bizData.setEnterFrom("mini_app");
        bizData.setShootWay("album_upload");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setCreationId(aLambdaS60S1000000_9.s0);
        bizData.setEnterFrom("");
        bizData.setShootWay("ChooseMediaHelper");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.mode(new ALambdaS60S1000000_9(aLambdaS60S1000000_9.s0, 14));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        User it = (User) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(aLambdaS60S1000000_9.s0, "getUid")) {
            return it.getUid();
        }
        return it.getSecUid();
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.setInitialTab("inspire");
        camera.setExtraInspireCategoryId(aLambdaS60S1000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        C0GK2 stepConcurrentEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepConcurrentEndAndReport, "$this$stepConcurrentEndAndReport");
        stepConcurrentEndAndReport.param("status", 1);
        stepConcurrentEndAndReport.param("error_code", -100018);
        stepConcurrentEndAndReport.param("error_msg", aLambdaS60S1000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 1);
        endConcurrentReportableProcedure.param("error_code", -100015);
        endConcurrentReportableProcedure.param("error_msg", aLambdaS60S1000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        C0GK2 stepStartAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepStartAndReport, "$this$stepStartAndReport");
        stepStartAndReport.param("request_background_state", aLambdaS60S1000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        C0GNZ it = (C0GNZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = it.LIZ;
        AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
        return Boolean.valueOf(Intrinsics.areEqual(str, AIGCPerfMonitor.LIZIZ(aLambdaS60S1000000_9.s0, true)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.getEffectFetchService().preloadSticker(C765500Tth.LIZ(), aLambdaS60S1000000_9.s0, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str = aLambdaS60S1000000_9.s0;
        if (str == null) {
            str = "no_id";
        }
        creativeMobEvent.appendParam("creation_id", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS60S1000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS60S1000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS60S1000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = MobHelper.LIZ();
        eventMapBuilderLIZ.appendParam("order", aLambdaS60S1000000_9.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = MobHelper.LIZ();
        eventMapBuilderLIZ.appendParam("order", aLambdaS60S1000000_9.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = MobHelper.LIZ();
        eventMapBuilderLIZ.appendParam("order", aLambdaS60S1000000_9.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        C408400Ft5 oldInfo = (C408400Ft5) obj;
        Intrinsics.checkNotNullParameter(oldInfo, "oldInfo");
        return Boolean.valueOf(Intrinsics.areEqual(oldInfo.LIZ, aLambdaS60S1000000_9.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = MobHelper.LIZ();
        eventMapBuilderLIZ.appendParam("is_toasted", aLambdaS60S1000000_9.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = MobHelper.LIZ();
        eventMapBuilderLIZ.appendParam("order", aLambdaS60S1000000_9.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = MobHelper.LIZ();
        eventMapBuilderLIZ.appendParam("is_toasted", aLambdaS60S1000000_9.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = MobHelper.LIZ();
        eventMapBuilderLIZ.appendParam("order", aLambdaS60S1000000_9.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = MobHelper.LIZ();
        eventMapBuilderLIZ.appendParam("order", aLambdaS60S1000000_9.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = MobHelper.LIZ();
        eventMapBuilderLIZ.appendParam("order", aLambdaS60S1000000_9.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = MobHelper.LIZ();
        eventMapBuilderLIZ.appendParam("order", aLambdaS60S1000000_9.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setEnterFrom(aLambdaS60S1000000_9.s0);
        bizData.setShootWay("prop_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setEnterFrom(aLambdaS60S1000000_9.s0);
        bizData.setShootWay("prop_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("click_type", aLambdaS60S1000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay("direct_shoot");
        bizData.setPreviousPage("feed_page");
        bizData.setAiUploadEntrance("ai_upload_anchor");
        bizData.setEnterFrom(aLambdaS60S1000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS60S1000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS60S1000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("tab_name", aLambdaS60S1000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("tab_name", aLambdaS60S1000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        Intent intent = (Intent) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (C414570G7g.LIZ(aLambdaS60S1000000_9.s0) && !intent.hasExtra("sticker_id")) {
            intent.putExtra("sticker_id", aLambdaS60S1000000_9.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("aigc_create_way", "effect_card_detail");
        creativeMobEvent.appendParam("enter_from", aLambdaS60S1000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setChooseScene(14);
        album.setColumnCount(3);
        album.setItemIconMode(AlbumItemIconMode.MODE_ICON_NUMBER);
        album.setHintText(aLambdaS60S1000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        Map map = (Map) obj;
        Intrinsics.checkNotNullParameter(map, "map");
        List list = (List) map.get(aLambdaS60S1000000_9.s0);
        if (list != null) {
            Long lValueOf = 0L;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                lValueOf = Long.valueOf(lValueOf.longValue() + ((C406070FpK) it.next()).LIZIZ);
            }
            return lValueOf;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 1);
        endConcurrentReportableProcedure.param("error_code", -100017);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadAigcTemplateResource fail msg:");
        sb.append(aLambdaS60S1000000_9.s0);
        endConcurrentReportableProcedure.param("error_msg", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        AICreationTaskInfo it = (AICreationTaskInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getTaskId(), aLambdaS60S1000000_9.s0)) {
            return AICreationTaskInfo.LIZ(it, null, null, 0, "", 0, null, null, false, 16777199);
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(MapsKt__MapsKt.hashMapOf(TuplesKt.to("toast_type", "prop"), TuplesKt.to("prop_id", aLambdaS60S1000000_9.s0), TuplesKt.to("enter_from", "video_shoot_page")));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        C418770GNk postState = (C418770GNk) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C418770GNk.LIZ(postState, aLambdaS60S1000000_9.s0, null, 0L, null, null, null, null, null, null, null, false, false, false, null, null, false, null, null, null, 0, null, false, 0, 8388606);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) throws NumberFormatException {
        int i;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = MobHelper.LIZ();
        eventMapBuilderLIZ.appendParam("status", "failed");
        String str = aLambdaS60S1000000_9.s0;
        if (str != null) {
            i = Integer.parseInt(str);
        } else {
            i = 0;
        }
        eventMapBuilderLIZ.appendParam("duration", i);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) throws NumberFormatException {
        int i;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = MobHelper.LIZ();
        eventMapBuilderLIZ.appendParam("status", "succeed");
        String str = aLambdaS60S1000000_9.s0;
        if (str != null) {
            i = Integer.parseInt(str);
        } else {
            i = 0;
        }
        eventMapBuilderLIZ.appendParam("duration", i);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) throws NumberFormatException {
        int i;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = MobHelper.LIZ();
        eventMapBuilderLIZ.appendParam("status", "canceled");
        String str = aLambdaS60S1000000_9.s0;
        if (str != null) {
            i = Integer.parseInt(str);
        } else {
            i = 0;
        }
        eventMapBuilderLIZ.appendParam("duration", i);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setEnterFrom("chat_group_photo_detail");
        bizData.setShootEnterFrom("chat_group_photo_detail");
        bizData.setShootWay("chat_group_photo");
        bizData.activity(AFLambdaS362S0000000_9.get$arr$(141));
        String str = aLambdaS60S1000000_9.s0;
        Boolean bool = Boolean.TRUE;
        bizData.setChunJieConfig(new TmpChunJieConfig(str, new LinkedHashMap(), bool, bool, null, str));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        Object objCreateFailure;
        File file = (File) obj;
        Intrinsics.checkNotNullParameter(file, "file");
        String str = aLambdaS60S1000000_9.s0;
        try {
            boolean z = false;
            if (file.isFile()) {
                String canonicalPath = file.getCanonicalPath();
                Intrinsics.checkNotNullExpressionValue(canonicalPath, "getCanonicalPath(...)");
                if (StringsKt__StringsKt.contains$default((CharSequence) canonicalPath, (CharSequence) str, false, 2, (Object) null) && (Intrinsics.areEqual(FilesKt__UtilsKt.getExtension(file), "pb") || Intrinsics.areEqual(FilesKt__UtilsKt.getExtension(file), "parcel"))) {
                    z = true;
                }
            }
            objCreateFailure = Boolean.valueOf(z);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.ini.SplashAwemeCacheOptHelper$delete$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        return (Boolean) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setAlbum(CreationDslKt.album(AFLambdaS362S0000000_9.get$arr$(170)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS60S1000000_9(aLambdaS60S1000000_9.s0, 12)));
        creation.setFeatureConfig(CreationDslKt.featureConfig(AFLambdaS396S0000000_38.get$arr$(311)));
        creation.setCallback(CreationDslKt.callback(AFLambdaS413S0000000_53.get$arr$(307)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        String path = (String) obj;
        Intrinsics.checkNotNullParameter(path, "path");
        StringBuilder sb = new StringBuilder(aLambdaS60S1000000_9.s0);
        if (!StringsKt__StringsJVMKt.endsWith$default(aLambdaS60S1000000_9.s0, "/", false, 2, null)) {
            sb.append(File.separator);
        }
        sb.append(String.valueOf(System.currentTimeMillis()));
        sb.append("_");
        sb.append(C0HQ8.LJIILJJIL(path));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C0HQ8.LIZ(path, string);
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS60S1000000_9 aLambdaS60S1000000_9, Object obj) {
        ClipComposer clip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(clip, "$this$clip");
        clip.setFileUrl(aLambdaS60S1000000_9.s0);
        clip.setFileUri(aLambdaS60S1000000_9.s0);
        clip.setFastImport(true);
        Pair<Integer, Integer> pairLJJIFFI = C2268221DjV.LIZ().LJJIIJ().LJJIFFI();
        clip.setCanvasSize(TuplesKt.to(Integer.valueOf((pairLJJIFFI.getSecond().intValue() * 9) / 16), pairLJJIFFI.getSecond()));
        clip.setOriginWidth((pairLJJIFFI.getSecond().intValue() * 9) / 16);
        clip.setOriginHeight(pairLJJIFFI.getSecond().intValue());
        clip.setFrom(InfiniResourceFrom.UPLOAD);
        clip.setType(InfiniResourceMode.IMAGE);
        return Unit.INSTANCE;
    }
}
