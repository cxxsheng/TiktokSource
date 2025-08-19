package kotlin.jvm.internal;

import X.AbstractC1386510m4k;
import X.AbstractC2274651Dts;
import X.C0GW1;
import X.C0R03;
import X.C0R1F;
import X.C0R50;
import X.C0R51;
import X.C0R5R;
import X.C0R5Z;
import X.C0R93;
import X.C0RCI;
import X.C0RLV;
import X.C0RXM;
import X.C1368900lcL;
import X.C1391640mD1;
import X.C1391680mD5;
import X.C1G59;
import X.C2269431DlS;
import X.C423300Gc1;
import X.C681310QhC;
import X.C681850Qi4;
import X.C682140QiX;
import X.C682610QjI;
import X.C684050Qlc;
import X.C688840QtL;
import X.C689110Qtm;
import X.C692640QzT;
import X.C694170R4q;
import X.C705310Reo;
import X.InterfaceC423310Gc2;
import X.InterfaceC681350QhG;
import X.InterfaceC681980QiH;
import X.InterfaceC682210Qie;
import X.InterfaceC682730QjU;
import X.InterfaceC683350QkU;
import X.InterfaceC684500QmL;
import X.InterfaceC686230Qp8;
import X.InterfaceC686260QpB;
import X.InterfaceC686490QpY;
import X.InterfaceC686500QpZ;
import X.InterfaceC686840Qq7;
import X.InterfaceC686860Qq9;
import X.InterfaceC688250QsO;
import X.InterfaceC688260QsP;
import X.InterfaceC688860QtN;
import X.InterfaceC689590QuY;
import X.InterfaceC690730QwO;
import X.InterfaceC690840QwZ;
import X.InterfaceC690920Qwh;
import X.InterfaceC708740RkL;
import android.graphics.Bitmap;
import android.os.SystemClock;
import com.bytedance.als.AttachOption;
import com.bytedance.als.UIRootComponent;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.feature.FeatureDSLComponentBuilder;
import com.bytedance.creativex.camerakit.camera.session.PreviewRatio;
import com.bytedance.creativex.recorder.beauty.RecordBeautyPanelComponent;
import com.bytedance.creativex.recorder.filter.api.root.FilterRootComponent;
import com.bytedance.creativex.recorder.filter.panel.FilterPanelViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.google.common.base.Stopwatch;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.poi.content.component.PoiRecordBottomTabComponent;
import com.ss.android.ugc.aweme.poi.content.component.PoiRecordDockBarComponent;
import com.ss.android.ugc.aweme.poi.content.component.PoiRecordExitComponent;
import com.ss.android.ugc.aweme.poi.content.component.PoiRecordMobComponent;
import com.ss.android.ugc.aweme.poi.content.record.PoiRecordFactory;
import com.ss.android.ugc.aweme.record.SolidRecordPageFactory;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraTabMode;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.external.poi.content.PoiCreation;
import com.ss.android.ugc.aweme.services.external.poi.content.PoiRecordConfig;
import com.ss.android.ugc.aweme.setting.RecordCKBeautyMigrateAllBusiness;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ckbeauty.CKRecordBeautyComponent;
import com.ss.android.ugc.aweme.shortvideo.ckbeauty.CKRecordBeautyMobImpl;
import com.ss.android.ugc.aweme.shortvideo.ckbeauty.CKRecordBeautyPanelComponent;
import com.ss.android.ugc.aweme.shortvideo.record.CameraLogicComponentConfigure;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.jumper.tasks.single.StopVECameraRecordTask;
import com.ss.android.ugc.aweme.shortvideo.scan.CommonScanChosenResultImpl;
import com.ss.android.ugc.aweme.shortvideo.scan.result.QRCodeItem;
import com.ss.android.ugc.aweme.shortvideo.scan.result.ScanResult;
import com.ss.android.ugc.aweme.shortvideo.scan.result.ScanResultModel;
import com.ss.android.ugc.aweme.shortvideo.shootmode.NewQuickShootTopTabUIComponent;
import com.ss.android.ugc.aweme.shortvideo.shootmode.live.LiveShootModeComponent;
import com.ss.android.ugc.aweme.shortvideo.shootmode.social.SocialCameraCommonModeComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.component.RecordPermissionComponent;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.preset.RecordPresetLoadMob;
import com.ss.android.ugc.aweme.sticker.preset.RecordPresetResourceLoader;
import com.ss.android.ugc.aweme.tools.mvtemplate.net.MvNetModule;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.gamora.recorder.bottom.root.RecordBottomRootComponent;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotComponent;
import com.ss.android.ugc.gamora.recorder.progress.root.RecordControlProgressRootComponent;
import com.ss.android.ugc.gamora.recorder.toolbar.optimize.OptimizedRecordToolbarComponent;
import com.ss.android.ugc.gamora.recorder.toolbar.root.RecordToolbarRootComponent;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes9.dex */
public class ALambdaS28S0500000_16 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS28S0500000_16(ShortVideoContext shortVideoContext, ShortVideoContext shortVideoContext2, C705310Reo c705310Reo, CameraLogicComponentConfigure cameraLogicComponentConfigure, Function0<? extends PreviewRatio> function0, ObjectContainer objectContainer) {
        super(1);
        this.$t = objectContainer;
        this.l4 = shortVideoContext;
        this.l3 = shortVideoContext2;
        this.l0 = c705310Reo;
        this.l2 = cameraLogicComponentConfigure;
        this.l1 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S0500000_16(CKRecordBeautyMobImpl cKRecordBeautyMobImpl, C1391640mD1 c1391640mD1, C1391640mD1 c1391640mD12, C1391680mD5 c1391680mD5, C1391680mD5 c1391680mD52, int i) {
        super(1);
        this.$t = i;
        this.l4 = cKRecordBeautyMobImpl;
        this.l1 = c1391640mD1;
        this.l0 = c1391640mD12;
        this.l2 = c1391680mD5;
        this.l3 = c1391680mD52;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S0500000_16(StopVECameraRecordTask stopVECameraRecordTask, C0R5R c0r5r, C0R5Z c0r5z, C0R50 c0r50, C0R93 c0r93, int i) {
        super(1);
        this.$t = i;
        this.l4 = stopVECameraRecordTask;
        this.l2 = c0r5r;
        this.l3 = c0r5z;
        this.l0 = c0r50;
        this.l1 = c0r93;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS28S0500000_16(CommonScanChosenResultImpl commonScanChosenResultImpl, CommonScanChosenResultImpl commonScanChosenResultImpl2, Bitmap bitmap, ShortVideoContext shortVideoContext, Ref.ObjectRef<String> objectRef, MediaModel mediaModel) {
        super(1);
        this.$t = mediaModel;
        this.l4 = commonScanChosenResultImpl;
        this.l0 = commonScanChosenResultImpl2;
        this.l3 = bitmap;
        this.l1 = shortVideoContext;
        this.l2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS28S0500000_16(RecordPresetResourceLoader recordPresetResourceLoader, RecordPresetResourceLoader recordPresetResourceLoader2, Ref.IntRef intRef, Stopwatch stopwatch, List<String> list, ExceptionResult exceptionResult) {
        super(1);
        this.$t = exceptionResult;
        this.l4 = recordPresetResourceLoader;
        this.l1 = recordPresetResourceLoader2;
        this.l3 = intRef;
        this.l2 = stopwatch;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S0500000_16(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, int i) {
        super(1);
        this.$t = i;
        this.l1 = num;
        this.l0 = num2;
        this.l2 = num3;
        this.l3 = num4;
        this.l4 = num5;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS28S0500000_16 aLambdaS28S0500000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        SocialCameraCommonModeComponent socialCameraCommonModeComponent = new SocialCameraCommonModeComponent(it, (AbstractC2274651Dts) aLambdaS28S0500000_16.l2, (CameraShootMode) aLambdaS28S0500000_16.l3, new ALambdaS953S0100000_16((List) aLambdaS28S0500000_16.l1, (List<? extends FeatureCameraTabMode>) 47));
        ((FeatureDSLComponentBuilder) aLambdaS28S0500000_16.l4).afterInit(socialCameraCommonModeComponent, jUptimeMillis);
        return socialCameraCommonModeComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS28S0500000_16 aLambdaS28S0500000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS28S0500000_16.l1;
        RecordDockBarSlotComponent recordDockBarSlotComponent = new RecordDockBarSlotComponent(it, abstractC2274651Dts, new ALambdaS94S0400000_16((ShortVideoContext) aLambdaS28S0500000_16.l2, abstractC2274651Dts, it, (SolidRecordPageFactory) aLambdaS28S0500000_16.l3, 15));
        ((AlsComponentBuilder) aLambdaS28S0500000_16.l4).getClass();
        recordDockBarSlotComponent.afterInit$als_release(jUptimeMillis);
        return recordDockBarSlotComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS28S0500000_16 aLambdaS28S0500000_16, Object obj) {
        Map<String, String> mapBuilder;
        EventMapBuilder eventMapBuilderLJIIZILJ;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ShortVideoContext shortVideoContext = ((CKRecordBeautyMobImpl) aLambdaS28S0500000_16.l4).LIZ;
        if (shortVideoContext != null && (eventMapBuilderLJIIZILJ = CKRecordBeautyMobImpl.LJIIZILJ(shortVideoContext, (C1391640mD1) aLambdaS28S0500000_16.l1, (C1391640mD1) aLambdaS28S0500000_16.l0, (C1391680mD5) aLambdaS28S0500000_16.l2)) != null) {
            mapBuilder = eventMapBuilderLJIIZILJ.builder();
        } else {
            mapBuilder = null;
        }
        creativeMobEvent.appendParam(mapBuilder);
        creativeMobEvent.appendParam("tab_name", ((C1391680mD5) aLambdaS28S0500000_16.l3).LIZ.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS28S0500000_16 aLambdaS28S0500000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS28S0500000_16.l2;
        CameraShootMode cameraShootMode = (CameraShootMode) aLambdaS28S0500000_16.l3;
        Intrinsics.checkNotNull((CameraShootMode) aLambdaS28S0500000_16.l1);
        NewQuickShootTopTabUIComponent newQuickShootTopTabUIComponent = new NewQuickShootTopTabUIComponent(abstractC2274651Dts, it, cameraShootMode, (CameraShootMode) aLambdaS28S0500000_16.l1);
        ((FeatureDSLComponentBuilder) aLambdaS28S0500000_16.l4).afterInit(newQuickShootTopTabUIComponent, jUptimeMillis);
        return newQuickShootTopTabUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS28S0500000_16 aLambdaS28S0500000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        CameraShootMode cameraShootMode = (CameraShootMode) aLambdaS28S0500000_16.l2;
        LiveShootModeComponent liveShootModeComponent = new LiveShootModeComponent(it, (AbstractC2274651Dts) aLambdaS28S0500000_16.l1, cameraShootMode, new ALambdaS335S0300000_16(it, (ShortVideoContext) aLambdaS28S0500000_16.l3, cameraShootMode, 3));
        ((FeatureDSLComponentBuilder) aLambdaS28S0500000_16.l4).afterInit(liveShootModeComponent, jUptimeMillis);
        return liveShootModeComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS28S0500000_16 aLambdaS28S0500000_16, Object obj) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Integer num = (Integer) aLambdaS28S0500000_16.l1;
        int iIntValue5 = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        creativeMobEvent.appendParam("all_material_cnt", iIntValue);
        Integer num2 = (Integer) aLambdaS28S0500000_16.l0;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        creativeMobEvent.appendParam("all_live_cnt", iIntValue2);
        Integer num3 = (Integer) aLambdaS28S0500000_16.l2;
        if (num3 != null) {
            iIntValue3 = num3.intValue();
        } else {
            iIntValue3 = 0;
        }
        creativeMobEvent.appendParam("all_pic_cnt", iIntValue3);
        Integer num4 = (Integer) aLambdaS28S0500000_16.l3;
        if (num4 != null) {
            iIntValue4 = num4.intValue();
        } else {
            iIntValue4 = 0;
        }
        creativeMobEvent.appendParam("all_video_cnt", iIntValue4);
        Integer num5 = (Integer) aLambdaS28S0500000_16.l4;
        if (num5 != null) {
            iIntValue5 = num5.intValue();
        }
        creativeMobEvent.appendParam("select_cnt", iIntValue5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS28S0500000_16 aLambdaS28S0500000_16, Object obj) {
        String failReason = (String) obj;
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        CreativeStyleToastFactory.LIZIZ(((Ref.IntRef) aLambdaS28S0500000_16.l1).element, ((RecordPresetResourceLoader) aLambdaS28S0500000_16.l4).a);
        ShortVideoContext shortVideoContext = ((RecordPresetResourceLoader) aLambdaS28S0500000_16.l4).g;
        long jElapsed = ((Stopwatch) aLambdaS28S0500000_16.l3).elapsed(TimeUnit.MILLISECONDS);
        String str = (String) CollectionsKt___CollectionsKt.getOrNull((List) aLambdaS28S0500000_16.l2, 0);
        if (str == null) {
            str = "";
        }
        RecordPresetLoadMob.LIZ(shortVideoContext, jElapsed, str, "", true, (ExceptionResult) aLambdaS28S0500000_16.l0, failReason, (List) aLambdaS28S0500000_16.l2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS28S0500000_16 aLambdaS28S0500000_16, Object obj) {
        Disposable disposable;
        ((InterfaceC708740RkL) aLambdaS28S0500000_16.l0).LIZIZ(((MvNetModule) aLambdaS28S0500000_16.l4).LJI, (String) ((Ref.ObjectRef) aLambdaS28S0500000_16.l1).element, ((Ref.IntRef) aLambdaS28S0500000_16.l2).element, (Throwable) ((Ref.ObjectRef) aLambdaS28S0500000_16.l3).element);
        Disposable disposable2 = ((MvNetModule) aLambdaS28S0500000_16.l4).LIZJ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = ((MvNetModule) aLambdaS28S0500000_16.l4).LIZJ) != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS28S0500000_16 aLambdaS28S0500000_16, Object obj) {
        Object objFirstOrNull;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        List<String> customDockBarTag;
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS28S0500000_16.l1;
        Iterator it2 = ((List) ((SolidRecordPageFactory) aLambdaS28S0500000_16.l3).LIZJ.getValue()).iterator();
        while (true) {
            objFirstOrNull = null;
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            ((InterfaceC682210Qie) next).getTag();
            Creation creation = ((ShortVideoContext) aLambdaS28S0500000_16.l2).U6;
            if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (customDockBarTag = pageCamera.getCustomDockBarTag()) != null) {
                objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) customDockBarTag);
            }
            if (Intrinsics.areEqual("ImageSearchRecordComponent", objFirstOrNull)) {
                objFirstOrNull = next;
                break;
            }
        }
        C682140QiX c682140QiX = new C682140QiX(abstractC2274651Dts, it, (InterfaceC682210Qie) objFirstOrNull);
        ((AlsComponentBuilder) aLambdaS28S0500000_16.l4).getClass();
        c682140QiX.afterInit$als_release(jUptimeMillis);
        return c682140QiX;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS28S0500000_16 aLambdaS28S0500000_16, Object obj) {
        Map<String, String> mapBuilder;
        EventMapBuilder eventMapBuilderLJIIZILJ;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ShortVideoContext shortVideoContext = ((CKRecordBeautyMobImpl) aLambdaS28S0500000_16.l4).LIZ;
        if (shortVideoContext != null && (eventMapBuilderLJIIZILJ = CKRecordBeautyMobImpl.LJIIZILJ(shortVideoContext, (C1391640mD1) aLambdaS28S0500000_16.l1, (C1391640mD1) aLambdaS28S0500000_16.l0, (C1391680mD5) aLambdaS28S0500000_16.l2)) != null) {
            mapBuilder = eventMapBuilderLJIIZILJ.builder();
        } else {
            mapBuilder = null;
        }
        creativeMobEvent.appendParam(mapBuilder);
        creativeMobEvent.appendParam("tab_name", ((C1391680mD5) aLambdaS28S0500000_16.l3).LIZ.LIZ);
        creativeMobEvent.appendParam("value", ((C1391640mD1) aLambdaS28S0500000_16.l1).LJ.LJII.LIZIZ);
        creativeMobEvent.appendParam("default_value", ((C1391640mD1) aLambdaS28S0500000_16.l1).LJ.LJII.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS28S0500000_16 aLambdaS28S0500000_16, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue <= 0) {
            ((StopVECameraRecordTask) aLambdaS28S0500000_16.l4).b.u0(new C694170R4q(iIntValue));
        }
        if (!((C0R5R) aLambdaS28S0500000_16.l2).LIZ) {
            ((StopVECameraRecordTask) aLambdaS28S0500000_16.l4).b.X0(true);
            ((C0R5Z) aLambdaS28S0500000_16.l3).LIZ = true;
        }
        RecordControlCoreComponent<?> recordControlCoreComponent = ((StopVECameraRecordTask) aLambdaS28S0500000_16.l4).b;
        recordControlCoreComponent.f.post(new C0R51(recordControlCoreComponent));
        ((C0R50) aLambdaS28S0500000_16.l0).getClass();
        C0RXM c0rxm = C0RXM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopRecordAsyncWrapped | nodeName: StopVECameraRecordTask, ret: ");
        sb.append(iIntValue);
        sb.append('}');
        C1G59.LIZJ(c0rxm, StringBuilderCache.release(sb));
        StopVECameraRecordTask stopVECameraRecordTask = (StopVECameraRecordTask) aLambdaS28S0500000_16.l4;
        if (!stopVECameraRecordTask.c) {
            stopVECameraRecordTask.c = true;
            ((C0R93) aLambdaS28S0500000_16.l1).LIZIZ((C0R5Z) aLambdaS28S0500000_16.l3, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS28S0500000_16 aLambdaS28S0500000_16, Object obj) {
        ScanResult scanResult;
        String id;
        List<ScanResult> list = (List) obj;
        Intrinsics.checkNotNull(list);
        if ((!list.isEmpty()) && (scanResult = (ScanResult) list.get(0)) != null && (id = scanResult.getId()) != null && id.length() != 0) {
            C0RLV c0rlv = ((CommonScanChosenResultImpl) aLambdaS28S0500000_16.l4).d;
            if (c0rlv != null) {
                c0rlv.BU((Bitmap) aLambdaS28S0500000_16.l0);
            }
            C684050Qlc.LIZ.getClass();
            C684050Qlc.LIZJ = "scan_album";
            EventBus eventBus = EventBus.getDefault();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (ScanResult scanResult2 : list) {
                if ((scanResult2 instanceof QRCodeItem) && scanResult2 != null) {
                    arrayList2.add(scanResult2);
                }
            }
            eventBus.post(new Pair(new ScanResultModel(arrayList, arrayList2, null, null, System.currentTimeMillis()), Boolean.TRUE));
            ((CommonScanChosenResultImpl) aLambdaS28S0500000_16.l4).h = false;
        } else {
            CommonScanChosenResultImpl.LJ((CommonScanChosenResultImpl) aLambdaS28S0500000_16.l4, (ShortVideoContext) aLambdaS28S0500000_16.l3, (Ref.ObjectRef) aLambdaS28S0500000_16.l1, (MediaModel) aLambdaS28S0500000_16.l2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$11(kotlin.jvm.internal.ALambdaS28S0500000_16 r17, java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS28S0500000_16.invoke$11(kotlin.jvm.internal.ALambdaS28S0500000_16, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS28S0500000_16 aLambdaS28S0500000_16, Object obj) {
        PoiRecordConfig poiRecordConfig;
        AlsComponentBuilder attach = (AlsComponentBuilder) obj;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        UIRootComponent uIRootComponent = (UIRootComponent) aLambdaS28S0500000_16.l3;
        AttachOption attachOption = AttachOption.IMMEDIATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(C682610QjI.class.getName());
        sb.append(" api ");
        sb.append(InterfaceC684500QmL.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        attach.LIZ.LIZ(null, attachOption, null, InterfaceC684500QmL.class, C682610QjI.class, new ALambdaS239S0300000_16(new C0GW1(), attach, uIRootComponent, 66));
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS28S0500000_16.l0;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("register component ");
        sb2.append(C423300Gc1.class.getName());
        sb2.append(" api ");
        sb2.append(InterfaceC423310Gc2.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb2));
        attach.LIZ.LIZ(null, attachOption, null, InterfaceC423310Gc2.class, C423300Gc1.class, new ALambdaS232S0300000_9(new C0GW1(), attach, abstractC2274651Dts, 14));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("register component ");
        sb3.append(PoiRecordMobComponent.class.getName());
        sb3.append(" api ");
        sb3.append(InterfaceC681980QiH.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb3));
        attach.LIZ.LIZ(null, attachOption, null, InterfaceC681980QiH.class, PoiRecordMobComponent.class, new ALambdaS489S0200000_16(new C0GW1(), attach, 101));
        UIRootComponent uIRootComponent2 = (UIRootComponent) aLambdaS28S0500000_16.l3;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("register component ");
        sb4.append(C0RCI.class.getName());
        sb4.append(" api ");
        sb4.append(C0R03.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb4));
        attach.LIZ.LIZ(null, attachOption, null, C0R03.class, C0RCI.class, new ALambdaS239S0300000_16(new C0GW1(), attach, uIRootComponent2, 67));
        UIRootComponent uIRootComponent3 = (UIRootComponent) aLambdaS28S0500000_16.l3;
        AbstractC1386510m4k abstractC1386510m4k = attach.LIZ;
        FeatureDSLComponentBuilder featureDSLComponentBuilder = new FeatureDSLComponentBuilder(abstractC1386510m4k, "toolbar", abstractC1386510m4k.LJ().LIZIZ);
        featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), attachOption, null, InterfaceC686860Qq9.class, RecordToolbarRootComponent.class, new ALambdaS489S0200000_16(new C0GW1(), featureDSLComponentBuilder, 106));
        featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), attachOption, null, InterfaceC690920Qwh.class, OptimizedRecordToolbarComponent.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder, uIRootComponent3, 79));
        AbstractC2274651Dts abstractC2274651Dts2 = (AbstractC2274651Dts) aLambdaS28S0500000_16.l0;
        AbstractC1386510m4k abstractC1386510m4k2 = attach.LIZ;
        FeatureDSLComponentBuilder featureDSLComponentBuilder2 = new FeatureDSLComponentBuilder(abstractC1386510m4k2, "record_control_progress", abstractC1386510m4k2.LJ().LIZIZ);
        featureDSLComponentBuilder2.getAlsLogicContainer().LIZ(featureDSLComponentBuilder2.getFeatureName(), attachOption, null, InterfaceC690730QwO.class, RecordControlProgressRootComponent.class, new ALambdaS489S0200000_16(new C0GW1(), featureDSLComponentBuilder2, 102));
        featureDSLComponentBuilder2.getAlsLogicContainer().LIZ(featureDSLComponentBuilder2.getFeatureName(), attachOption, null, C0R1F.class, C692640QzT.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder2, abstractC2274651Dts2, 73));
        PoiCreation poiCreation = (PoiCreation) aLambdaS28S0500000_16.l1;
        if (poiCreation != null && (poiRecordConfig = poiCreation.getPoiRecordConfig()) != null && poiRecordConfig.getShowQuickAlbum()) {
            AbstractC2274651Dts abstractC2274651Dts3 = (AbstractC2274651Dts) aLambdaS28S0500000_16.l0;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("register component ");
            sb5.append(PoiRecordDockBarComponent.class.getName());
            sb5.append(" api ");
            sb5.append(InterfaceC688260QsP.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb5));
            attach.LIZ.LIZ(null, attachOption, null, InterfaceC688260QsP.class, PoiRecordDockBarComponent.class, new ALambdaS239S0300000_16(new C0GW1(), attach, abstractC2274651Dts3, 68));
        }
        AbstractC2274651Dts abstractC2274651Dts4 = (AbstractC2274651Dts) aLambdaS28S0500000_16.l0;
        C2269431DlS.LIZ("register component " + RecordPermissionComponent.class.getName() + " api " + InterfaceC682730QjU.class.getName());
        attach.LIZ.LIZ(null, attachOption, null, InterfaceC682730QjU.class, RecordPermissionComponent.class, new ALambdaS239S0300000_16(new C0GW1(), attach, abstractC2274651Dts4, 69));
        PoiRecordFactory poiRecordFactory = (PoiRecordFactory) aLambdaS28S0500000_16.l4;
        AbstractC2274651Dts abstractC2274651Dts5 = (AbstractC2274651Dts) aLambdaS28S0500000_16.l0;
        AbstractC1386510m4k abstractC1386510m4k3 = attach.LIZ;
        FeatureDSLComponentBuilder featureDSLComponentBuilder3 = new FeatureDSLComponentBuilder(abstractC1386510m4k3, "bottom", abstractC1386510m4k3.LJ().LIZIZ);
        featureDSLComponentBuilder3.getAlsLogicContainer().LIZ(featureDSLComponentBuilder3.getFeatureName(), attachOption, null, InterfaceC689590QuY.class, RecordBottomRootComponent.class, new ALambdaS489S0200000_16(new C0GW1(), featureDSLComponentBuilder3, 103));
        featureDSLComponentBuilder3.getAlsLogicContainer().LIZ(featureDSLComponentBuilder3.getFeatureName(), attachOption, null, InterfaceC686230Qp8.class, PoiRecordBottomTabComponent.class, new ALambdaS94S0400000_16(new C0GW1(), featureDSLComponentBuilder3, poiRecordFactory, abstractC2274651Dts5, 10));
        featureDSLComponentBuilder3.getAlsLogicContainer().LIZ(featureDSLComponentBuilder3.getFeatureName(), attachOption, null, InterfaceC688250QsO.class, C681850Qi4.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder3, abstractC2274651Dts5, 74));
        AbstractC2274651Dts abstractC2274651Dts6 = (AbstractC2274651Dts) aLambdaS28S0500000_16.l0;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("register component ");
        sb6.append(C681310QhC.class.getName());
        sb6.append(" api ");
        sb6.append(InterfaceC681350QhG.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb6));
        attach.LIZ.LIZ(null, attachOption, null, InterfaceC681350QhG.class, C681310QhC.class, new ALambdaS239S0300000_16(new C0GW1(), attach, abstractC2274651Dts6, 70));
        AbstractC2274651Dts abstractC2274651Dts7 = (AbstractC2274651Dts) aLambdaS28S0500000_16.l0;
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("register component ");
        sb7.append(PoiRecordExitComponent.class.getName());
        sb7.append(" api ");
        sb7.append(InterfaceC683350QkU.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb7));
        attach.LIZ.LIZ(null, attachOption, null, InterfaceC683350QkU.class, PoiRecordExitComponent.class, new ALambdaS239S0300000_16(new C0GW1(), attach, abstractC2274651Dts7, 71));
        UIRootComponent uIRootComponent4 = (UIRootComponent) aLambdaS28S0500000_16.l3;
        AbstractC1386510m4k abstractC1386510m4k4 = attach.LIZ;
        FeatureDSLComponentBuilder featureDSLComponentBuilder4 = new FeatureDSLComponentBuilder(abstractC1386510m4k4, "filter", abstractC1386510m4k4.LJ().LIZIZ);
        featureDSLComponentBuilder4.getAlsLogicContainer().LIZ(featureDSLComponentBuilder4.getFeatureName(), attachOption, null, InterfaceC686840Qq7.class, FilterRootComponent.class, new ALambdaS489S0200000_16(new C0GW1(), featureDSLComponentBuilder4, 104));
        featureDSLComponentBuilder4.getAlsLogicContainer().LIZ(featureDSLComponentBuilder4.getFeatureName(), attachOption, null, FilterPanelViewModel.class, C1368900lcL.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder4, uIRootComponent4, 75));
        featureDSLComponentBuilder4.getAlsLogicContainer().LIZ(featureDSLComponentBuilder4.getFeatureName(), attachOption, null, InterfaceC686260QpB.class, C689110Qtm.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder4, uIRootComponent4, 76));
        if (RecordCKBeautyMigrateAllBusiness.enable()) {
            ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS28S0500000_16.l2;
            AbstractC2274651Dts abstractC2274651Dts8 = (AbstractC2274651Dts) aLambdaS28S0500000_16.l0;
            AbstractC1386510m4k abstractC1386510m4k5 = attach.LIZ;
            FeatureDSLComponentBuilder featureDSLComponentBuilder5 = new FeatureDSLComponentBuilder(abstractC1386510m4k5, "beauty", abstractC1386510m4k5.LJ().LIZIZ);
            featureDSLComponentBuilder5.getAlsLogicContainer().LIZ(featureDSLComponentBuilder5.getFeatureName(), attachOption, null, InterfaceC688860QtN.class, C688840QtL.class, new ALambdaS489S0200000_16(new C0GW1(), featureDSLComponentBuilder5, 105));
            featureDSLComponentBuilder5.getAlsLogicContainer().LIZ(featureDSLComponentBuilder5.getFeatureName(), attachOption, null, InterfaceC690840QwZ.class, CKRecordBeautyComponent.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder5, shortVideoContext, 77));
            featureDSLComponentBuilder5.getAlsLogicContainer().LIZ(featureDSLComponentBuilder5.getFeatureName(), attachOption, null, InterfaceC686500QpZ.class, CKRecordBeautyPanelComponent.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder5, abstractC2274651Dts8, 78));
        } else {
            UIRootComponent uIRootComponent5 = (UIRootComponent) aLambdaS28S0500000_16.l3;
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("register component ");
            sb8.append(RecordBeautyPanelComponent.class.getName());
            sb8.append(" api ");
            sb8.append(InterfaceC686490QpY.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb8));
            attach.LIZ.LIZ(null, attachOption, null, InterfaceC686490QpY.class, RecordBeautyPanelComponent.class, new ALambdaS239S0300000_16(new C0GW1(), attach, uIRootComponent5, 72));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S0500000_16(C0GW1 c0gw1, FeatureDSLComponentBuilder featureDSLComponentBuilder, CameraShootMode cameraShootMode, AbstractC2274651Dts abstractC2274651Dts, ShortVideoContext shortVideoContext, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l4 = featureDSLComponentBuilder;
        this.l2 = cameraShootMode;
        this.l1 = abstractC2274651Dts;
        this.l3 = shortVideoContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S0500000_16(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, SolidRecordPageFactory solidRecordPageFactory, ShortVideoContext shortVideoContext, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l4 = alsComponentBuilder;
        this.l1 = abstractC2274651Dts;
        this.l3 = solidRecordPageFactory;
        this.l2 = shortVideoContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S0500000_16(C0GW1 c0gw1, FeatureDSLComponentBuilder featureDSLComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, CameraShootMode cameraShootMode, CameraShootMode cameraShootMode2, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l4 = featureDSLComponentBuilder;
        this.l2 = abstractC2274651Dts;
        this.l3 = cameraShootMode;
        this.l1 = cameraShootMode2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS28S0500000_16(InterfaceC708740RkL interfaceC708740RkL, InterfaceC708740RkL interfaceC708740RkL2, MvNetModule mvNetModule, Ref.ObjectRef<String> objectRef, Ref.IntRef intRef, Ref.ObjectRef<Throwable> objectRef2) {
        super(1);
        this.$t = objectRef2;
        this.l0 = interfaceC708740RkL;
        this.l4 = interfaceC708740RkL2;
        this.l1 = mvNetModule;
        this.l2 = objectRef;
        this.l3 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S0500000_16(C0GW1 c0gw1, FeatureDSLComponentBuilder featureDSLComponentBuilder, CameraShootMode cameraShootMode, AbstractC2274651Dts abstractC2274651Dts, List list, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l4 = featureDSLComponentBuilder;
        this.l3 = cameraShootMode;
        this.l2 = abstractC2274651Dts;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S0500000_16(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, ShortVideoContext shortVideoContext, SolidRecordPageFactory solidRecordPageFactory, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l4 = alsComponentBuilder;
        this.l1 = abstractC2274651Dts;
        this.l2 = shortVideoContext;
        this.l3 = solidRecordPageFactory;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS28S0500000_16(PoiCreation poiCreation, PoiCreation poiCreation2, UIRootComponent<?> uIRootComponent, AbstractC2274651Dts abstractC2274651Dts, PoiRecordFactory poiRecordFactory, ShortVideoContext shortVideoContext) {
        super(1);
        this.$t = shortVideoContext;
        this.l1 = poiCreation;
        this.l3 = poiCreation2;
        this.l0 = uIRootComponent;
        this.l4 = abstractC2274651Dts;
        this.l2 = poiRecordFactory;
    }
}
