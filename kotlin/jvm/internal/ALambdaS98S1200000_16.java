package kotlin.jvm.internal;

import X.C0QUA;
import X.C0QUF;
import X.C0RGI;
import X.C0RGM;
import X.C0RSD;
import X.C0SYF;
import X.C0T70;
import X.C0TH7;
import X.C1369280lcx;
import X.C1391640mD1;
import X.C1391680mD5;
import X.C1DWT;
import X.C1G4K;
import X.C1G59;
import X.C424650GeC;
import X.C430810Go8;
import X.C500380Jd3;
import X.C526060KdN;
import X.C673890QOq;
import X.C684050Qlc;
import X.C687530QrE;
import X.C692320Qyx;
import X.C692910Qzu;
import X.C697470RHi;
import X.C705360Ret;
import X.C757910ThS;
import X.C776220UQf;
import X.InterfaceC383470Ety;
import X.InterfaceC688630Qt0;
import X.InterfaceC705870Rfi;
import X.InterfaceC708840RkV;
import android.graphics.Bitmap;
import androidx.collection.RenamedLruCache;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ttve.nativePort.TEImageFactory;
import com.ss.android.ugc.aweme.album.als.search.SearchPageStatus;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.newmoment.NewMomentEnterEditParam;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.ckbeauty.CKRecordBeautyMobImpl;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionMob;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;
import com.ss.android.ugc.aweme.shortvideo.scan.permission.RecordPermissionMob;
import com.ss.android.ugc.aweme.shortvideo.scan.permission.ScanRecordPermissionStatus;
import com.ss.android.ugc.aweme.shortvideo.scan.result.QRCodeItem;
import com.ss.android.ugc.aweme.shortvideo.scan.result.ScanResult;
import com.ss.android.ugc.aweme.shortvideo.shootmode.ShootModeManageComponent;
import com.ss.android.ugc.aweme.sticker.entrance.RecordStickerEntrancePresenter;
import com.ss.android.ugc.aweme.sticker.mob.AVStickerMobHelper;
import com.ss.android.ugc.aweme.sticker.mob.impl.AVUploadPicStickerMobHelper;
import com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipMob;
import com.ss.android.ugc.aweme.sticker.types.DiyPropMobHelper;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.infini.beauty.mob.RefactorEditBeautyMobImpl;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterUIComponent;
import com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIComponent;
import com.ss.android.ugc.aweme.tools.infini.resource.NLEMusicDownloader;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.gamora.editor.filter.EditFilterDataMigrationHelper;
import com.ss.android.ugc.gamora.recorder.choosemusic.recommend.RecommendMusic;
import com.ss.android.ugc.gamora.recorder.setting.RecordSettingPanelAdapter;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creative.DyLiteParams;
import com.ss.ugc.aweme.creative.FilterModel;
import io.reactivex.ObservableEmitter;
import io.reactivex.subjects.ReplaySubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS98S1200000_16 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS98S1200000_16(C0RGM c0rgm, C0RGM c0rgm2, String str, ReplaySubject<C0RGI> replaySubject) {
        super(1);
        this.$t = replaySubject;
        this.l2 = c0rgm;
        this.s0 = c0rgm2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S1200000_16(C0RSD c0rsd, Effect effect, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = c0rsd;
        this.l1 = effect;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S1200000_16(C0RSD c0rsd, String str, Effect effect, int i) {
        super(1);
        this.$t = i;
        this.l2 = c0rsd;
        this.s0 = str;
        this.l1 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S1200000_16(InterfaceC708840RkV interfaceC708840RkV, NLEMusicDownloader nLEMusicDownloader, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC708840RkV;
        this.l2 = nLEMusicDownloader;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S1200000_16(C1391640mD1 c1391640mD1, String str, CreationData creationData, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1391640mD1;
        this.s0 = str;
        this.l1 = creationData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S1200000_16(NewMomentEnterEditParam newMomentEnterEditParam, String str, TEImageFactory.ImageInfo imageInfo, int i) {
        super(1);
        this.$t = i;
        this.l2 = newMomentEnterEditParam;
        this.s0 = str;
        this.l1 = imageInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S1200000_16(ShortVideoContext shortVideoContext, String str, Effect effect, int i) {
        super(1);
        this.$t = i;
        this.l2 = shortVideoContext;
        this.s0 = str;
        this.l1 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS98S1200000_16(ShortVideoContext shortVideoContext, ShortVideoContext shortVideoContext2, String str, Pair<String, String> pair) {
        super(1);
        this.$t = pair;
        this.l2 = shortVideoContext;
        this.s0 = shortVideoContext2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S1200000_16(CKRecordBeautyMobImpl cKRecordBeautyMobImpl, String str, C1391680mD5 c1391680mD5, int i) {
        super(1);
        this.$t = i;
        this.l2 = cKRecordBeautyMobImpl;
        this.s0 = str;
        this.l1 = c1391680mD5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S1200000_16(VideoPublishEditModel videoPublishEditModel, Integer num, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = videoPublishEditModel;
        this.l1 = num;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S1200000_16(CreationData creationData, Integer num, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = creationData;
        this.l2 = num;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S1200000_16(RecordStickerEntrancePresenter recordStickerEntrancePresenter, String str, Effect effect, int i) {
        super(1);
        this.$t = i;
        this.l2 = recordStickerEntrancePresenter;
        this.s0 = str;
        this.l1 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS98S1200000_16(AVStickerMobHelper aVStickerMobHelper, AVStickerMobHelper aVStickerMobHelper2, String str, Map<String, Object> map) {
        super(1);
        this.$t = map;
        this.l2 = aVStickerMobHelper;
        this.s0 = aVStickerMobHelper2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S1200000_16(AVUploadPicStickerMobHelper aVUploadPicStickerMobHelper, C673890QOq c673890QOq, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = aVUploadPicStickerMobHelper;
        this.l1 = c673890QOq;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S1200000_16(DiyPropMobHelper diyPropMobHelper, String str, Effect effect, int i) {
        super(1);
        this.$t = i;
        this.l2 = diyPropMobHelper;
        this.s0 = str;
        this.l1 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S1200000_16(InfiniFilterUIComponent infiniFilterUIComponent, String str, FilterBean filterBean, int i) {
        super(1);
        this.$t = i;
        this.l2 = infiniFilterUIComponent;
        this.s0 = str;
        this.l1 = filterBean;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS98S1200000_16(EditFilterDataMigrationHelper editFilterDataMigrationHelper, EditFilterDataMigrationHelper editFilterDataMigrationHelper2, String str, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = editFilterDataMigrationHelper;
        this.s0 = editFilterDataMigrationHelper2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S1200000_16(Boolean bool, String str, AvAlbumModel avAlbumModel, int i) {
        super(1);
        this.$t = i;
        this.l2 = bool;
        this.s0 = str;
        this.l1 = avAlbumModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S1200000_16(String str, C1391640mD1 c1391640mD1, CreationData creationData, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = c1391640mD1;
        this.l1 = creationData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S1200000_16(String str, C1391640mD1 c1391640mD1, RefactorEditBeautyMobImpl refactorEditBeautyMobImpl, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c1391640mD1;
        this.l2 = refactorEditBeautyMobImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S1200000_16(String str, CreationData creationData, Integer num, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = creationData;
        this.l2 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS98S1200000_16(String str, String str2, ObservableEmitter<ArrayList<?>> observableEmitter, Bitmap bitmap) {
        super(1);
        this.$t = bitmap;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = observableEmitter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS98S1200000_16(String str, String str2, Boolean bool, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.s0 = str;
        this.l1 = str2;
        this.l2 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS98S1200000_16(String str, String str2, Function0<Unit> function0, C692910Qzu c692910Qzu) {
        super(1);
        this.$t = c692910Qzu;
        this.s0 = str;
        this.l1 = str2;
        this.l2 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS98S1200000_16(String str, String str2, Function1<? super List<String>, Unit> function1, C692910Qzu c692910Qzu) {
        super(1);
        this.$t = c692910Qzu;
        this.s0 = str;
        this.l1 = str2;
        this.l2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS98S1200000_16(String str, String str2, Function1<? super String, Unit> function1, C705360Ret c705360Ret) {
        super(1);
        this.$t = c705360Ret;
        this.s0 = str;
        this.l1 = str2;
        this.l2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS98S1200000_16(List list, List<MyMediaModel> list2, C0QUA c0qua, String str) {
        super(1);
        this.$t = str;
        this.l1 = list;
        this.l2 = list2;
        this.s0 = c0qua;
    }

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        InterfaceC705870Rfi monitor = (InterfaceC705870Rfi) obj;
        Intrinsics.checkNotNullParameter(monitor, "$this$monitor");
        Function1 function1 = (Function1) aLambdaS98S1200000_16.l1;
        if (function1 != null) {
            function1.invoke(monitor);
        }
        monitor.step(aLambdaS98S1200000_16.s0, (Long) aLambdaS98S1200000_16.l2);
        monitor.finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        InterfaceC705870Rfi monitor = (InterfaceC705870Rfi) obj;
        Intrinsics.checkNotNullParameter(monitor, "$this$monitor");
        Function1 function1 = (Function1) aLambdaS98S1200000_16.l1;
        if (function1 != null) {
            function1.invoke(monitor);
        }
        monitor.step(aLambdaS98S1200000_16.s0, (Long) aLambdaS98S1200000_16.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderNewBuilder = (EventMapBuilder) aLambdaS98S1200000_16.l2;
        if (eventMapBuilderNewBuilder == null) {
            eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        MobUtilsKt.LJJJI((VideoPublishEditModel) aLambdaS98S1200000_16.l1, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("tool_type", aLambdaS98S1200000_16.s0);
        creativeMobEvent.appendParam(eventMapBuilderNewBuilder.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (C776220UQf.LIZ()) {
            RouteOutCertDataHelper.INSTANCE.removeNotifiedRouteOutCertId("107843842");
        }
        Lazy lazy = RecordPermissionMob.LIZ;
        RecordPermissionMob.LIZJ(aLambdaS98S1200000_16.s0, ProfileManager.VERSION);
        RecordPermissionMob.LIZLLL(aLambdaS98S1200000_16.s0, "confirm");
        RecordPermissionMob.LJ(aLambdaS98S1200000_16.s0);
        Function0 function0 = (Function0) aLambdaS98S1200000_16.l1;
        if (function0 != null) {
            function0.invoke();
        }
        ((C692910Qzu) aLambdaS98S1200000_16.l2).b.setValue(ScanRecordPermissionStatus.REQUEST_OVER);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (C776220UQf.LIZ()) {
            RouteOutCertDataHelper.INSTANCE.removeNotifiedRouteOutCertId("107843842");
        }
        Lazy lazy = RecordPermissionMob.LIZ;
        RecordPermissionMob.LIZJ(aLambdaS98S1200000_16.s0, "2");
        RecordPermissionMob.LIZLLL(aLambdaS98S1200000_16.s0, "deny");
        RecordPermissionMob.LJ(aLambdaS98S1200000_16.s0);
        Function0 function0 = (Function0) aLambdaS98S1200000_16.l1;
        if (function0 != null) {
            function0.invoke();
        }
        ((C692910Qzu) aLambdaS98S1200000_16.l2).b.setValue(ScanRecordPermissionStatus.REQUEST_OVER);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        List permissions = (List) obj;
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        if (C776220UQf.LIZ()) {
            RouteOutCertDataHelper.INSTANCE.removeNotifiedRouteOutCertId("107843842");
        }
        Lazy lazy = RecordPermissionMob.LIZ;
        RecordPermissionMob.LIZJ(aLambdaS98S1200000_16.s0, "3");
        RecordPermissionMob.LIZLLL(aLambdaS98S1200000_16.s0, "deny");
        RecordPermissionMob.LJ(aLambdaS98S1200000_16.s0);
        Function1 function1 = (Function1) aLambdaS98S1200000_16.l1;
        if (function1 != null) {
            function1.invoke(permissions);
        }
        ((C692910Qzu) aLambdaS98S1200000_16.l2).b.setValue(ScanRecordPermissionStatus.REQUEST_OVER);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        String uiTag;
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) it;
        ShootModeManageComponent shootModeManageComponent = (ShootModeManageComponent) aLambdaS98S1200000_16.l2;
        ShortVideoContext shortVideoContext = shootModeManageComponent.getShortVideoContext();
        CameraShootMode cameraShootMode = ((C687530QrE) aLambdaS98S1200000_16.l1).LIZ;
        if (cameraShootMode != null) {
            uiTag = cameraShootMode.getUiTag();
        } else {
            uiTag = null;
        }
        if (shootModeManageComponent.x0(shortVideoContext, uiTag, aLambdaS98S1200000_16.s0)) {
            interfaceC688630Qt0.Z6();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        if (((Number) obj).intValue() == 0 && FileUtils.LIZJ(aLambdaS98S1200000_16.s0)) {
            ((Function1) aLambdaS98S1200000_16.l1).invoke(aLambdaS98S1200000_16.s0);
            ArrayList arrayList = new ArrayList();
            arrayList.add(aLambdaS98S1200000_16.s0);
            ((C705360Ret) aLambdaS98S1200000_16.l2).LJIIZILJ.addMultiImages(arrayList);
        } else {
            ((Function1) aLambdaS98S1200000_16.l1).invoke("");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        int iIntValue;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        C1G4K.LIZ((CreationData) aLambdaS98S1200000_16.l1, creativeMobEvent);
        Integer num = (Integer) aLambdaS98S1200000_16.l2;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        creativeMobEvent.appendParam("pic_location", iIntValue + 1);
        creativeMobEvent.appendParam("tag_type", aLambdaS98S1200000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        int iIntValue;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("tag_type", aLambdaS98S1200000_16.s0);
        C1G4K.LIZ((CreationData) aLambdaS98S1200000_16.l1, creativeMobEvent);
        Integer num = (Integer) aLambdaS98S1200000_16.l2;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        creativeMobEvent.appendParam("pic_location", iIntValue + 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        int iIntValue;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("tag_type", aLambdaS98S1200000_16.s0);
        C1G4K.LIZ((CreationData) aLambdaS98S1200000_16.l1, creativeMobEvent);
        Integer num = (Integer) aLambdaS98S1200000_16.l2;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        creativeMobEvent.appendParam("pic_location", iIntValue + 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        int iIntValue;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("tag_type", aLambdaS98S1200000_16.s0);
        C1G4K.LIZ((CreationData) aLambdaS98S1200000_16.l1, creativeMobEvent);
        Integer num = (Integer) aLambdaS98S1200000_16.l2;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        creativeMobEvent.appendParam("pic_location", iIntValue + 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("in_detail", (Boolean) aLambdaS98S1200000_16.l2);
        creativeMobEvent.appendParam("delete_way", aLambdaS98S1200000_16.s0);
        AvAlbumMobUtilsKt.LIZIZ(creativeMobEvent, (AvAlbumModel) aLambdaS98S1200000_16.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        Map<String, String> mapBuilder;
        EventMapBuilder eventMapBuilderLIZ;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ShortVideoContext shortVideoContext = ((CKRecordBeautyMobImpl) aLambdaS98S1200000_16.l2).LIZ;
        if (shortVideoContext != null && (eventMapBuilderLIZ = C430810Go8.LIZ(shortVideoContext)) != null) {
            mapBuilder = eventMapBuilderLIZ.builder();
        } else {
            mapBuilder = null;
        }
        creativeMobEvent.appendParam(mapBuilder);
        creativeMobEvent.appendParam("event_type", aLambdaS98S1200000_16.s0);
        creativeMobEvent.appendParam("tab_name", ((C1391680mD5) aLambdaS98S1200000_16.l1).LIZ.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS98S1200000_16.l2).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_source", C0TH7.GV((VideoPublishEditModel) aLambdaS98S1200000_16.l1));
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS98S1200000_16.l2));
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, aLambdaS98S1200000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        SearchPageStatus searchPageStatus;
        C0QUF setState = (C0QUF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        if (((List) aLambdaS98S1200000_16.l1).isEmpty()) {
            searchPageStatus = SearchPageStatus.SEARCH_EMPTY_PAGE;
        } else {
            searchPageStatus = SearchPageStatus.SEARCH_RESULT_PAGE;
        }
        return C0QUF.LIZ(setState, new C526060KdN((List) aLambdaS98S1200000_16.l1, false, null, null, 14), searchPageStatus, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, aLambdaS98S1200000_16.s0, ((C0QUA) aLambdaS98S1200000_16.l2).LIZLLL, Boolean.TRUE, null, null, 3276796);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Lazy lazy = CreativePermissionMob.LIZ;
        creativeMobEvent.appendParam("landing_type", CreativePermissionMob.LIZIZ(aLambdaS98S1200000_16.s0));
        creativeMobEvent.appendParam("permission_type", aLambdaS98S1200000_16.s0);
        creativeMobEvent.appendParam("login_status", CreativeLoginDSLKt.LJI());
        if (Intrinsics.areEqual((Boolean) aLambdaS98S1200000_16.l1, Boolean.TRUE)) {
            creativeMobEvent.appendParam("continuous_popup", ProfileManager.VERSION);
        }
        if (C692320Qyx.LIZ()) {
            creativeMobEvent.appendParam("is_teen_mode", ProfileManager.VERSION);
        }
        Map map = (Map) aLambdaS98S1200000_16.l2;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                creativeMobEvent.appendParam((String) entry.getKey(), (String) entry.getValue());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        List<ScanResult> list = (List) obj;
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNull(list);
        Bitmap bitmap = (Bitmap) aLambdaS98S1200000_16.l1;
        for (ScanResult scanResult : list) {
            if (scanResult instanceof QRCodeItem) {
                if (bitmap != null) {
                    ((QRCodeItem) scanResult).setCurrentPreViewFrame(bitmap);
                }
                arrayList.add(scanResult);
            }
        }
        if (!arrayList.isEmpty()) {
            C684050Qlc c684050Qlc = C684050Qlc.LIZ;
            String str = aLambdaS98S1200000_16.s0;
            c684050Qlc.getClass();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            C684050Qlc.LIZJ = str;
            ((ObservableEmitter) aLambdaS98S1200000_16.l2).onNext(arrayList);
        } else {
            ((ObservableEmitter) aLambdaS98S1200000_16.l2).tryOnError(new Throwable("no result"));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam((HashMap<? extends String, ? extends String>) C757910ThS.LJ(((C0RSD) aLambdaS98S1200000_16.l2).LIZ, TuplesKt.to("prop_id", ((Effect) aLambdaS98S1200000_16.l1).getEffectId()), TuplesKt.to("enter_method", aLambdaS98S1200000_16.s0), TuplesKt.to("tab_name", ((C0RSD) aLambdaS98S1200000_16.l2).LJFF())));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam((HashMap<? extends String, ? extends String>) C757910ThS.LJ(((C0RSD) aLambdaS98S1200000_16.l2).LIZ, TuplesKt.to("prop_id", ((Effect) aLambdaS98S1200000_16.l1).getEffectId()), TuplesKt.to("enter_method", aLambdaS98S1200000_16.s0), TuplesKt.to("tab_name", ((C0RSD) aLambdaS98S1200000_16.l2).LJFF())));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        SearchPageStatus searchPageStatus;
        C0QUF postState = (C0QUF) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        if (((List) aLambdaS98S1200000_16.l1).isEmpty()) {
            searchPageStatus = SearchPageStatus.SEARCH_EMPTY_PAGE;
        } else {
            searchPageStatus = SearchPageStatus.SEARCH_RESULT_PAGE;
        }
        return C0QUF.LIZ(postState, new C526060KdN((List) aLambdaS98S1200000_16.l1, false, null, null, 14), searchPageStatus, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, aLambdaS98S1200000_16.s0, ((C0QUA) aLambdaS98S1200000_16.l2).LIZLLL, Boolean.TRUE, null, null, 3276796);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam((HashMap<? extends String, ? extends String>) C757910ThS.LJ(((C0RSD) aLambdaS98S1200000_16.l2).LIZ, TuplesKt.to("enter_method", aLambdaS98S1200000_16.s0), TuplesKt.to("tab_name", ((C0RSD) aLambdaS98S1200000_16.l2).LJFF()), TuplesKt.to("parent_pop_id", ((Effect) aLambdaS98S1200000_16.l1).getEffectId()), TuplesKt.to("prop_id", ""), TuplesKt.to("camera_direction", C424650GeC.LIZ(Integer.valueOf(((C0RSD) aLambdaS98S1200000_16.l2).LIZ.P2))), TuplesKt.to("prop_index", ((Effect) aLambdaS98S1200000_16.l1).getGradeKey())));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        creativeMobEvent.appendParam("shoot_way", ((AVUploadPicStickerMobHelper) aLambdaS98S1200000_16.l2).LIZ.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((AVUploadPicStickerMobHelper) aLambdaS98S1200000_16.l2).LIZ.F);
        String str = ((C673890QOq) aLambdaS98S1200000_16.l1).LIZIZ;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("prop_id", str);
        creativeMobEvent.appendParam("click_content", aLambdaS98S1200000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        BizDataSchemaCompat bizDataSchemaCompat;
        Map<String, Map<String, String>> composerMob;
        Map<String, String> map;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        HashMap<? extends String, ? extends String> mapLIZ = SlideSlipMob.LIZ((ShortVideoContext) aLambdaS98S1200000_16.l2);
        String str = aLambdaS98S1200000_16.s0;
        Pair pair = (Pair) aLambdaS98S1200000_16.l1;
        ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS98S1200000_16.l2;
        mapLIZ.put("click_method", str);
        mapLIZ.put("tab_name", pair.getFirst());
        mapLIZ.put("prop_id", pair.getSecond());
        Creation creation = shortVideoContext.U6;
        BizData bizData = null;
        if (creation != null) {
            bizData = creation.getBizData();
        }
        if ((bizData instanceof BizDataCompat) && (bizDataSchemaCompat = (BizDataSchemaCompat) bizData) != null && (composerMob = bizDataSchemaCompat.getComposerMob()) != null && (map = composerMob.get("close_prop_slide_bar")) != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                mapLIZ.put(entry.getKey(), entry.getValue());
            }
        }
        creativeMobEvent.appendParam(mapLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("impr_position", C697470RHi.LJ(((DiyPropMobHelper) aLambdaS98S1200000_16.l2).LIZIZ));
        creativeMobEvent.appendParam("shoot_way", ((DiyPropMobHelper) aLambdaS98S1200000_16.l2).LIZ.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("tab_name", C697470RHi.LJI(((DiyPropMobHelper) aLambdaS98S1200000_16.l2).LIZIZ));
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        creativeMobEvent.appendParam("camera_direction", C697470RHi.LIZIZ(((DiyPropMobHelper) aLambdaS98S1200000_16.l2).LIZJ));
        creativeMobEvent.appendParam("enter_method", aLambdaS98S1200000_16.s0);
        creativeMobEvent.appendParam("prop_id", C697470RHi.LJFF((Effect) aLambdaS98S1200000_16.l1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        String strLJI;
        Effect effect;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        C1391640mD1 c1391640mD1 = (C1391640mD1) aLambdaS98S1200000_16.l2;
        String name = null;
        if (c1391640mD1 != null) {
            strLJI = c1391640mD1.LJI();
        } else {
            strLJI = null;
        }
        creativeMobEvent.appendParam("style_id", strLJI);
        C1391640mD1 c1391640mD12 = (C1391640mD1) aLambdaS98S1200000_16.l2;
        if (c1391640mD12 != null && (effect = c1391640mD12.LIZ) != null) {
            name = effect.getName();
        }
        creativeMobEvent.appendParam("style_name", name);
        creativeMobEvent.appendParam("btn_type", aLambdaS98S1200000_16.s0);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS98S1200000_16.l1));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS98S1200000_16.l1));
        String creationId = ((CreationData) aLambdaS98S1200000_16.l1).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS98S1200000_16.l1).getEditReportModel().getShootWay());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        String strLJI;
        Effect effect;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("toast_type", aLambdaS98S1200000_16.s0);
        C1391640mD1 c1391640mD1 = (C1391640mD1) aLambdaS98S1200000_16.l2;
        String name = null;
        if (c1391640mD1 != null) {
            strLJI = c1391640mD1.LJI();
        } else {
            strLJI = null;
        }
        creativeMobEvent.appendParam("style_id", strLJI);
        C1391640mD1 c1391640mD12 = (C1391640mD1) aLambdaS98S1200000_16.l2;
        if (c1391640mD12 != null && (effect = c1391640mD12.LIZ) != null) {
            name = effect.getName();
        }
        creativeMobEvent.appendParam("style_name", name);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS98S1200000_16.l1));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS98S1200000_16.l1));
        String creationId = ((CreationData) aLambdaS98S1200000_16.l1).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS98S1200000_16.l1).getEditReportModel().getShootWay());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        SearchPageStatus searchPageStatus;
        C0QUF setState = (C0QUF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        if (((List) aLambdaS98S1200000_16.l1).isEmpty()) {
            searchPageStatus = SearchPageStatus.SEARCH_EMPTY_PAGE;
        } else {
            searchPageStatus = SearchPageStatus.SEARCH_RESULT_PAGE;
        }
        return C0QUF.LIZ(setState, new C526060KdN((List) aLambdaS98S1200000_16.l1, false, null, null, 14), searchPageStatus, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, aLambdaS98S1200000_16.s0, ((C0QUA) aLambdaS98S1200000_16.l2).LIZLLL, null, null, null, 3801084);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        String musicName;
        ArrayList<Music> musicList;
        Music music;
        C0RGI c0rgi = (C0RGI) obj;
        C1DWT c1dwt = C1DWT.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload success: whole load use ");
        sb.append(System.currentTimeMillis() - ((C0RGM) aLambdaS98S1200000_16.l2).LJ);
        sb.append(", music name: ");
        RecommendMusic recommendMusic = c0rgi.LIZ;
        if (recommendMusic != null && (musicList = recommendMusic.getMusicList()) != null && (music = (Music) CollectionsKt___CollectionsKt.firstOrNull((List) musicList)) != null) {
            musicName = music.getMusicName();
        } else {
            musicName = null;
        }
        sb.append(musicName);
        C1G59.LIZLLL(c1dwt, "RecommendMusicPreloadHelper", StringBuilderCache.release(sb));
        RenamedLruCache<String, C0RGI> renamedLruCache = ((C0RGM) aLambdaS98S1200000_16.l2).LIZIZ;
        String str = aLambdaS98S1200000_16.s0;
        Intrinsics.checkNotNull(c0rgi);
        renamedLruCache.put(str, c0rgi);
        ((ReplaySubject) aLambdaS98S1200000_16.l1).onNext(c0rgi);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        int i;
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((ShortVideoContext) ((RecordSettingPanelAdapter) aLambdaS98S1200000_16.l2).a.LJII(null, ShortVideoContext.class)).getEditReportModel().getShootWay());
        if (((Ratio) aLambdaS98S1200000_16.l1) == Ratio.RATIO_3_TO_4) {
            i = 34;
        } else {
            i = 916;
        }
        creativeMobEvent.appendParam("to_status", i);
        String str2 = aLambdaS98S1200000_16.s0;
        FamiliarRecordPageUtil.LIZJ.getClass();
        if (Intrinsics.areEqual(str2, FamiliarRecordPageUtil.LIZLLL)) {
            str = UGCMonitor.TYPE_PHOTO;
        } else {
            str = "fast_shoot";
        }
        creativeMobEvent.appendParam("tab_name", str);
        creativeMobEvent.appendParam("enter_method", "setting");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        int i;
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((ShortVideoContext) ((RecordSettingPanelAdapter) aLambdaS98S1200000_16.l2).a.LJII(null, ShortVideoContext.class)).getEditReportModel().getShootWay());
        if (((Ratio) aLambdaS98S1200000_16.l1) == Ratio.RATIO_3_TO_4) {
            i = 34;
        } else {
            i = 916;
        }
        creativeMobEvent.appendParam("to_status", i);
        String str2 = aLambdaS98S1200000_16.s0;
        FamiliarRecordPageUtil.LIZJ.getClass();
        if (Intrinsics.areEqual(str2, FamiliarRecordPageUtil.LIZLLL)) {
            str = UGCMonitor.TYPE_PHOTO;
        } else {
            str = "fast_shoot";
        }
        creativeMobEvent.appendParam("tab_name", str);
        creativeMobEvent.appendParam("enter_method", "setting");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (((VideoPublishEditModel) aLambdaS98S1200000_16.l2).isInCoverEditPage()) {
            str = "cover_editor_page";
        } else {
            str = "video_edit_page";
        }
        creativeMobEvent.appendParam("enter_from", str);
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS98S1200000_16.l2).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS98S1200000_16.l2).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("draft_id", ((VideoPublishEditModel) aLambdaS98S1200000_16.l2).getEditReportModel().getDraftId());
        creativeMobEvent.appendParam("filter_id", (Integer) aLambdaS98S1200000_16.l1);
        creativeMobEvent.appendParam("filter_name", aLambdaS98S1200000_16.s0);
        creativeMobEvent.appendParam("value", ((VideoPublishEditModel) aLambdaS98S1200000_16.l2).getFilterModel().getFilterIntensity());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v27, types: [T, kotlin.Unit] */
    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        String themeName;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ShortVideoContext shortVideoContext = ((AVStickerMobHelper) aLambdaS98S1200000_16.l2).b;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        String str = aLambdaS98S1200000_16.s0;
        AVStickerMobHelper aVStickerMobHelper = (AVStickerMobHelper) aLambdaS98S1200000_16.l2;
        Map map = (Map) aLambdaS98S1200000_16.l1;
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("tab_name", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_shoot_page");
        eventMapBuilderNewBuilder.appendParam("creation_id", aVStickerMobHelper.b.F);
        eventMapBuilderNewBuilder.appendParam("shoot_way", aVStickerMobHelper.b.getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("draft_id", String.valueOf(aVStickerMobHelper.b.getEditReportModel().getDraftId()));
        DyLiteParams dyLiteParams = aVStickerMobHelper.b.x6;
        if (dyLiteParams != null) {
            themeName = dyLiteParams.getThemeName();
        } else {
            themeName = null;
        }
        eventMapBuilderNewBuilder.appendParam("concept_name", themeName);
        C0T70.LIZIZ(eventMapBuilderNewBuilder, "is_teen_mode", ProfileManager.VERSION, C692320Qyx.LIZ());
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                eventMapBuilderNewBuilder.appendParam(str2, (String) value);
            } else {
                eventMapBuilderNewBuilder.appendParam(str2, value);
            }
        }
        creativeMobEvent.appendParam(eventMapBuilderNewBuilder.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ShortVideoContext shortVideoContext = ((C0RSD) aLambdaS98S1200000_16.l2).LIZ;
        Pair[] pairArr = new Pair[9];
        pairArr[0] = TuplesKt.to("enter_method", aLambdaS98S1200000_16.s0);
        pairArr[1] = TuplesKt.to("tab_name", ((C0RSD) aLambdaS98S1200000_16.l2).LJFF());
        pairArr[2] = TuplesKt.to("parent_pop_id", ((Effect) aLambdaS98S1200000_16.l1).getEffectId());
        String str = "";
        pairArr[3] = TuplesKt.to("prop_id", "");
        String str2 = ((C0RSD) aLambdaS98S1200000_16.l2).LIZ.m5;
        if (str2 == null) {
            str2 = "";
        }
        pairArr[4] = TuplesKt.to("from_prop_id", str2);
        String str3 = ((C0RSD) aLambdaS98S1200000_16.l2).LIZ.d;
        if (str3 == null) {
            str3 = "";
        }
        pairArr[5] = TuplesKt.to("music_id", str3);
        pairArr[6] = TuplesKt.to("prop_index", ((Effect) aLambdaS98S1200000_16.l1).getGradeKey());
        pairArr[7] = TuplesKt.to("effect_provider", String.valueOf(((Effect) aLambdaS98S1200000_16.l1).getProvider()));
        if (C692320Qyx.LIZ()) {
            str = ProfileManager.VERSION;
        }
        pairArr[8] = TuplesKt.to("is_teen_mode", str);
        creativeMobEvent.appendParam((HashMap<? extends String, ? extends String>) C757910ThS.LJ(shortVideoContext, pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        String strLJI;
        Effect effect;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        C1391640mD1 c1391640mD1 = (C1391640mD1) aLambdaS98S1200000_16.l1;
        String name = null;
        if (c1391640mD1 != null) {
            strLJI = c1391640mD1.LJI();
        } else {
            strLJI = null;
        }
        creativeMobEvent.appendParam("style_id", strLJI);
        C1391640mD1 c1391640mD12 = (C1391640mD1) aLambdaS98S1200000_16.l1;
        if (c1391640mD12 != null && (effect = c1391640mD12.LIZ) != null) {
            name = effect.getName();
        }
        creativeMobEvent.appendParam("style_name", name);
        creativeMobEvent.appendParam("btn_type", aLambdaS98S1200000_16.s0);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((RefactorEditBeautyMobImpl) aLambdaS98S1200000_16.l2).LIZ));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((RefactorEditBeautyMobImpl) aLambdaS98S1200000_16.l2).LIZ));
        String creationId = ((RefactorEditBeautyMobImpl) aLambdaS98S1200000_16.l2).LIZ.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("shoot_way", ((RefactorEditBeautyMobImpl) aLambdaS98S1200000_16.l2).LIZ.getEditReportModel().getShootWay());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        String strLJI;
        Effect effect;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("toast_type", aLambdaS98S1200000_16.s0);
        C1391640mD1 c1391640mD1 = (C1391640mD1) aLambdaS98S1200000_16.l1;
        String name = null;
        if (c1391640mD1 != null) {
            strLJI = c1391640mD1.LJI();
        } else {
            strLJI = null;
        }
        creativeMobEvent.appendParam("style_id", strLJI);
        C1391640mD1 c1391640mD12 = (C1391640mD1) aLambdaS98S1200000_16.l1;
        if (c1391640mD12 != null && (effect = c1391640mD12.LIZ) != null) {
            name = effect.getName();
        }
        creativeMobEvent.appendParam("style_name", name);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((RefactorEditBeautyMobImpl) aLambdaS98S1200000_16.l2).LIZ));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((RefactorEditBeautyMobImpl) aLambdaS98S1200000_16.l2).LIZ));
        String creationId = ((RefactorEditBeautyMobImpl) aLambdaS98S1200000_16.l2).LIZ.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("shoot_way", ((RefactorEditBeautyMobImpl) aLambdaS98S1200000_16.l2).LIZ.getEditReportModel().getShootWay());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        Float filterIntensity;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("creation_id", ((InfiniFilterUIComponent) aLambdaS98S1200000_16.l2).getCreationData().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((InfiniFilterUIComponent) aLambdaS98S1200000_16.l2).getCreationData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("draft_id", ((InfiniFilterUIComponent) aLambdaS98S1200000_16.l2).getCreationData().getEditReportModel().getDraftId());
        creativeMobEvent.appendParam("filter_id", (Integer) aLambdaS98S1200000_16.l1);
        creativeMobEvent.appendParam("filter_name", aLambdaS98S1200000_16.s0);
        FilterModel filterModel = ((InfiniFilterUIComponent) aLambdaS98S1200000_16.l2).Q0().r5().getData().getFilterModel();
        if (filterModel != null) {
            filterIntensity = filterModel.getFilterIntensity();
        } else {
            filterIntensity = null;
        }
        creativeMobEvent.appendParam("value", filterIntensity);
        ((InfiniFilterUIComponent) aLambdaS98S1200000_16.l2).s0(creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        String name;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((InfiniFilterUIComponent) aLambdaS98S1200000_16.l2).getCreationData().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((InfiniFilterUIComponent) aLambdaS98S1200000_16.l2).getCreationData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("draft_id", ((InfiniFilterUIComponent) aLambdaS98S1200000_16.l2).getCreationData().getEditReportModel().getDraftId());
        creativeMobEvent.appendParam("enter_method", aLambdaS98S1200000_16.s0);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((InfiniFilterUIComponent) aLambdaS98S1200000_16.l2).getCreationData()));
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJZ(((InfiniFilterUIComponent) aLambdaS98S1200000_16.l2).getCreationData()));
        creativeMobEvent.appendParam("filter_name", ((FilterBean) aLambdaS98S1200000_16.l1).getEnName());
        creativeMobEvent.appendParam("filter_id", ((FilterBean) aLambdaS98S1200000_16.l1).getId());
        EffectCategoryResponse effectCategoryResponseLIZ = C0SYF.LIZ((FilterBean) aLambdaS98S1200000_16.l1, ((InfiniFilterUIComponent) aLambdaS98S1200000_16.l2).N0().LJIIL());
        if (effectCategoryResponseLIZ == null || (name = effectCategoryResponseLIZ.getName()) == null) {
            name = "";
        }
        creativeMobEvent.appendParam("tab_name", name);
        ((InfiniFilterUIComponent) aLambdaS98S1200000_16.l2).s0(creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((FilterUIComponent) aLambdaS98S1200000_16.l2).getCreationData().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((FilterUIComponent) aLambdaS98S1200000_16.l2).getCreationData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("draft_id", ((FilterUIComponent) aLambdaS98S1200000_16.l2).getCreationData().getEditReportModel().getDraftId());
        creativeMobEvent.appendParam("enter_method", "click");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((FilterUIComponent) aLambdaS98S1200000_16.l2).getCreationData()));
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJZ(((FilterUIComponent) aLambdaS98S1200000_16.l2).getCreationData()));
        creativeMobEvent.appendParam("filter_name", ((C1369280lcx) aLambdaS98S1200000_16.l1).LIZLLL.LJFF);
        creativeMobEvent.appendParam("filter_id", ((C1369280lcx) aLambdaS98S1200000_16.l1).LIZLLL.LIZ);
        String str = aLambdaS98S1200000_16.s0;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("tab_name", str);
        ((FilterUIComponent) aLambdaS98S1200000_16.l2).t0(creativeMobEvent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$33(kotlin.jvm.internal.ALambdaS98S1200000_16 r7, java.lang.Object r8) {
        /*
            com.ss.android.ugc.aweme.shortvideo.AVMusic r8 = (com.ss.android.ugc.aweme.shortvideo.AVMusic) r8
            X.1AOH r0 = X.C2317371Fga.LJII
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            boolean r0 = r0.LJJJJLI(r8)
            if (r0 == 0) goto L7e
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r8.playUrl
            r5 = 0
            if (r0 == 0) goto L7e
            java.lang.String r0 = X.C414940G8r.LIZ(r0)
            r4 = 1
            if (r0 == 0) goto L7e
            int r0 = r0.length()
            if (r0 == 0) goto L7e
            com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil r3 = com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil.INSTANCE
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r8.playUrl
            if (r0 == 0) goto Lc1
            java.lang.String r0 = X.C414940G8r.LIZ(r0)
        L29:
            boolean r0 = r3.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L89
            com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService r0 = com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt.LIZ()
            X.1DQm r2 = r0.LJ()
            if (r2 == 0) goto L87
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r8.playUrl
            if (r0 == 0) goto L85
            java.lang.String r1 = X.C414940G8r.LIZ(r0)
        L41:
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r8.playUrl
            if (r0 == 0) goto L83
            java.lang.String r0 = r0.getUrlKey()
        L49:
            java.lang.String r0 = r2.LIZIZ(r1, r0)
        L4d:
            boolean r0 = r3.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L89
            java.lang.Object r3 = r7.l1
            X.0RkV r3 = (X.InterfaceC708840RkV) r3
            if (r3 == 0) goto L7e
            com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService r0 = com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt.LIZ()
            X.1DQm r2 = r0.LJ()
            if (r2 == 0) goto L77
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r8.playUrl
            if (r0 == 0) goto L81
            java.lang.String r1 = X.C414940G8r.LIZ(r0)
        L6b:
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r8.playUrl
            if (r0 == 0) goto L73
            java.lang.String r5 = r0.getUrlKey()
        L73:
            java.lang.String r5 = r2.LIZIZ(r1, r5)
        L77:
            java.lang.String r0 = java.lang.String.valueOf(r5)
            r3.onSuccess(r0, r4)
        L7e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L81:
            r1 = r5
            goto L6b
        L83:
            r0 = r5
            goto L49
        L85:
            r1 = r5
            goto L41
        L87:
            r0 = r5
            goto L4d
        L89:
            X.0Gqs r6 = X.C432510Gqs.LIZIZ
            java.lang.String r0 = "=== MusicStreamDownload: === NLEMusicDownloader#fetch : start stream download ==="
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.i(r6, r0)
            com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService r0 = com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt.LIZ()
            X.1DQm r5 = r0.LJ()
            if (r5 == 0) goto Lbb
            com.ss.android.ugc.aweme.base.model.UrlModel r4 = r8.playUrl
            java.lang.Object r0 = r7.l2
            com.ss.android.ugc.aweme.tools.infini.resource.NLEMusicDownloader r0 = (com.ss.android.ugc.aweme.tools.infini.resource.NLEMusicDownloader) r0
            java.lang.Class r0 = r0.getClass()
            java.lang.String r3 = r0.getSimpleName()
            java.lang.String r0 = "getSimpleName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            X.0RkU r2 = new X.0RkU
            java.lang.String r1 = r7.s0
            java.lang.Object r0 = r7.l1
            X.0RkV r0 = (X.InterfaceC708840RkV) r0
            r2.<init>()
            r5.LIZJ(r4, r3, r2)
        Lbb:
            java.lang.String r0 = "=== MusicStreamDownload: === NLEMusicDownloader#fetch : end stream download ==="
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.i(r6, r0)
            goto L7e
        Lc1:
            r0 = r5
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS98S1200000_16.invoke$33(kotlin.jvm.internal.ALambdaS98S1200000_16, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        int width;
        int height;
        ClipComposer clip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(clip, "$this$clip");
        float fFloatValue = 0.0f;
        Float fValueOf = Float.valueOf(0.0f);
        Pair<Float, Float> translate = ((NewMomentEnterEditParam) aLambdaS98S1200000_16.l2).getTranslate();
        if (translate != null) {
            fFloatValue = translate.getSecond().floatValue();
        }
        clip.setRenderTransform(TuplesKt.to(fValueOf, Float.valueOf(-fFloatValue)));
        clip.setType(InfiniResourceMode.IMAGE);
        clip.setFileUrl(aLambdaS98S1200000_16.s0);
        clip.setFileUri(aLambdaS98S1200000_16.s0);
        if (((TEImageFactory.ImageInfo) aLambdaS98S1200000_16.l1).getWidth() == 0) {
            width = ((NewMomentEnterEditParam) aLambdaS98S1200000_16.l2).getWidth();
        } else {
            width = ((TEImageFactory.ImageInfo) aLambdaS98S1200000_16.l1).getWidth();
        }
        clip.setOriginWidth(width);
        if (((TEImageFactory.ImageInfo) aLambdaS98S1200000_16.l1).getHeight() == 0) {
            height = ((NewMomentEnterEditParam) aLambdaS98S1200000_16.l2).getHeight();
        } else {
            height = ((TEImageFactory.ImageInfo) aLambdaS98S1200000_16.l1).getHeight();
        }
        clip.setOriginHeight(height);
        clip.setOriginRotation(((TEImageFactory.ImageInfo) aLambdaS98S1200000_16.l1).getRotation());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS98S1200000_16 aLambdaS98S1200000_16, Object obj) {
        List<Effect> effectList = (List) obj;
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        EditFilterDataMigrationHelper editFilterDataMigrationHelper = (EditFilterDataMigrationHelper) aLambdaS98S1200000_16.l2;
        for (Effect effect : effectList) {
            FilterBean filterBean = new FilterBean();
            filterBean.setId(Integer.parseInt(effect.getEffectId()));
            filterBean.setFilterFolder(effect.getUnzipPath());
            filterBean.setFilterFilePath(effect.getUnzipPath());
            filterBean.setResId(effect.getResourceId());
            filterBean.setExtra(effect.getExtra());
            float fLIZJ = editFilterDataMigrationHelper.LIZ.LIZJ(filterBean);
            float fLIZJ2 = editFilterDataMigrationHelper.LIZIZ.LIZJ(filterBean);
            if (fLIZJ2 == editFilterDataMigrationHelper.LIZIZ.LIZ(filterBean) && fLIZJ2 != fLIZJ) {
                editFilterDataMigrationHelper.LIZIZ.LIZLLL(filterBean, fLIZJ);
            }
        }
        Keva keva = ((EditFilterDataMigrationHelper) aLambdaS98S1200000_16.l2).LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Edit_Filter_Data_Has_Migrated_");
        sb.append(aLambdaS98S1200000_16.s0);
        keva.storeBoolean(StringBuilderCache.release(sb), true);
        ((Function0) aLambdaS98S1200000_16.l1).invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x018c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$16(kotlin.jvm.internal.ALambdaS98S1200000_16 r5, java.lang.Object r6) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS98S1200000_16.invoke$16(kotlin.jvm.internal.ALambdaS98S1200000_16, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$41(kotlin.jvm.internal.ALambdaS98S1200000_16 r4, java.lang.Object r5) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS98S1200000_16.invoke$41(kotlin.jvm.internal.ALambdaS98S1200000_16, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S1200000_16(C1391640mD1 c1391640mD1, String str, RefactorEditBeautyMobImpl refactorEditBeautyMobImpl, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1391640mD1;
        this.s0 = str;
        this.l2 = refactorEditBeautyMobImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS98S1200000_16(Function1 function1, Function1<? super InterfaceC705870Rfi, Unit> function12, String str, Long l) {
        super(1);
        this.$t = l;
        this.l1 = function1;
        this.s0 = function12;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S1200000_16(VideoPublishEditModel videoPublishEditModel, VideoPublishEditModel videoPublishEditModel2, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = videoPublishEditModel;
        this.l1 = videoPublishEditModel2;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S1200000_16(FilterUIComponent filterUIComponent, C1369280lcx c1369280lcx, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = filterUIComponent;
        this.l1 = c1369280lcx;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S1200000_16(RecordSettingPanelAdapter recordSettingPanelAdapter, Ratio ratio, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = recordSettingPanelAdapter;
        this.l1 = ratio;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S1200000_16(InfiniFilterUIComponent infiniFilterUIComponent, Integer num, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = infiniFilterUIComponent;
        this.l1 = num;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S1200000_16(EventMapBuilder eventMapBuilder, VideoPublishEditModel videoPublishEditModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = eventMapBuilder;
        this.l1 = videoPublishEditModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S1200000_16(ShootModeManageComponent shootModeManageComponent, C687530QrE c687530QrE, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = shootModeManageComponent;
        this.l1 = c687530QrE;
        this.s0 = str;
    }
}
