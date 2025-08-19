package kotlin.jvm.internal;

import X.AbstractC2274651Dts;
import X.C0GX3;
import X.C0GY5;
import X.C0QQ5;
import X.C0R1H;
import X.C0R56;
import X.C0R5H;
import X.C0R5U;
import X.C0R93;
import X.C0RF3;
import X.C0RF4;
import X.C0RJV;
import X.C0RJW;
import X.C0RJX;
import X.C0ROO;
import X.C0RV0;
import X.C0TQG;
import X.C0TQS;
import X.C1879630yu6;
import X.C1ATL;
import X.C1ICE;
import X.C680160QfL;
import X.C685260QnZ;
import X.C685320Qnf;
import X.C692410Qz6;
import X.C694110R4k;
import X.C694510R5y;
import X.C696860REz;
import X.C697780RIn;
import X.C697930RJc;
import X.C702230RZq;
import X.C708270Rja;
import X.C739390Ssg;
import X.C754390Tbm;
import X.C761100Tmb;
import X.InterfaceC687550QrG;
import X.InterfaceC688550Qss;
import X.InterfaceC688630Qt0;
import X.InterfaceC690560Qw7;
import X.InterfaceC697230RGk;
import X.InterfaceC704930ReC;
import X.InterfaceC708180RjR;
import Y.AActionS202S0300000_16;
import Y.AConsumerS103S0100000_16;
import Y.AObjectS209S0300000_16;
import Y.AObjectS350S0200000_16;
import android.animation.Animator;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.KeyEventDispatcher;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.persistent.SharedPrefsEditorCompat;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionContext;
import com.bytedance.creativex.recorder.sticker.core.StickerCoreLogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.scene.navigation.NavigationScene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.common.base.Stopwatch;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.MvChoosePhotoScene;
import com.ss.android.ugc.aweme.album.api.impl.InfiniChosenForAdvanceEditorImpl;
import com.ss.android.ugc.aweme.album.api.impl.InfiniChosenForPublishPageResultImpl;
import com.ss.android.ugc.aweme.album.api.impl.InfiniReChosenForEditPageResultImpl;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.photo.jump.tasks.AICreationMainCameraTakePhotoByGLCacheTask;
import com.ss.android.ugc.aweme.photo.jump.tasks.PostAssembleIntentTask;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.services.external.ui.EditConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.machine.VideoRecordFlowMachine;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.IPM;
import com.ss.android.ugc.aweme.shortvideo.ratio.ratiofunction.RecordRatioImpl;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.AwemeRecordControlComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.RecordStickerMusicChangeHandler;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.xbiz.CreationXBizRecordComponent;
import com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.EnterRecordPreloadModel;
import com.ss.android.ugc.aweme.sticker.type.game.RecordGameStickerHandlerFactory;
import com.ss.android.ugc.aweme.sticker.types.game.IGameContext;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvThemeData;
import com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.PhotoMvChosenResultImpl;
import com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.download.PicResDownManager;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityWatchDog;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.text.util.TextUtil;
import com.ss.ugc.aweme.creative.VideoQualityParams;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import dmt.av.video.SingleImageCoverBitmapData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public class ALambdaS290S0300000_16 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS290S0300000_16(C0ROO c0roo, RecordStickerLogicComponent recordStickerLogicComponent, Effect effect, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0roo;
        this.l2 = recordStickerLogicComponent;
        this.l1 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS290S0300000_16(AbstractC2274651Dts abstractC2274651Dts, ObjectContainer objectContainer, C685260QnZ c685260QnZ, int i) {
        super(0);
        this.$t = i;
        this.l2 = abstractC2274651Dts;
        this.l0 = objectContainer;
        this.l1 = c685260QnZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS290S0300000_16(ICaptureSessionContext iCaptureSessionContext, ICaptureSessionContext iCaptureSessionContext2, ICaptureSessionContext iCaptureSessionContext3, List<? extends InterfaceC704930ReC> list) {
        super(0);
        this.$t = list;
        this.l0 = iCaptureSessionContext;
        this.l2 = iCaptureSessionContext2;
        this.l1 = iCaptureSessionContext3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS290S0300000_16(Scene scene, KClass kClass, KClass kClass2, int i) {
        super(0);
        this.$t = i;
        this.l0 = scene;
        this.l1 = kClass;
        this.l2 = kClass2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS290S0300000_16(MvChoosePhotoScene mvChoosePhotoScene, MvChoosePhotoScene mvChoosePhotoScene2, C0QQ5<C1879630yu6> c0qq5, PixelRequireMaterial pixelRequireMaterial) {
        super(0);
        this.$t = pixelRequireMaterial;
        this.l2 = mvChoosePhotoScene;
        this.l0 = mvChoosePhotoScene2;
        this.l1 = c0qq5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS290S0300000_16(InfiniChosenForAdvanceEditorImpl infiniChosenForAdvanceEditorImpl, InfiniChosenForAdvanceEditorImpl infiniChosenForAdvanceEditorImpl2, List<MyMediaModel> list, InfiniComposer infiniComposer) {
        super(0);
        this.$t = infiniComposer;
        this.l2 = infiniChosenForAdvanceEditorImpl;
        this.l0 = infiniChosenForAdvanceEditorImpl2;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS290S0300000_16(InfiniChosenForPublishPageResultImpl infiniChosenForPublishPageResultImpl, InfiniChosenForPublishPageResultImpl infiniChosenForPublishPageResultImpl2, List<MyMediaModel> list, InfiniComposer infiniComposer) {
        super(0);
        this.$t = infiniComposer;
        this.l2 = infiniChosenForPublishPageResultImpl;
        this.l0 = infiniChosenForPublishPageResultImpl2;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS290S0300000_16(InfiniReChosenForEditPageResultImpl infiniReChosenForEditPageResultImpl, InfiniReChosenForEditPageResultImpl infiniReChosenForEditPageResultImpl2, List<MyMediaModel> list, InfiniComposer infiniComposer) {
        super(0);
        this.$t = infiniComposer;
        this.l2 = infiniReChosenForEditPageResultImpl;
        this.l0 = infiniReChosenForEditPageResultImpl2;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS290S0300000_16(ShortVideoContext shortVideoContext, ShortVideoContext shortVideoContext2, Ref.ObjectRef<List<C1879630yu6>> objectRef, InfiniComposer infiniComposer) {
        super(0);
        this.$t = infiniComposer;
        this.l2 = shortVideoContext;
        this.l1 = shortVideoContext2;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS290S0300000_16(RecordStickerMusicChangeHandler recordStickerMusicChangeHandler, Effect effect, InterfaceC688630Qt0 interfaceC688630Qt0, int i) {
        super(0);
        this.$t = i;
        this.l2 = recordStickerMusicChangeHandler;
        this.l0 = effect;
        this.l1 = interfaceC688630Qt0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS290S0300000_16(EnterRecordPreloadModel enterRecordPreloadModel, EnterRecordPreloadModel enterRecordPreloadModel2, List<? extends Effect> list, StickerCoreLogicComponent<InterfaceC697230RGk> stickerCoreLogicComponent) {
        super(0);
        this.$t = stickerCoreLogicComponent;
        this.l0 = enterRecordPreloadModel;
        this.l1 = enterRecordPreloadModel2;
        this.l2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS290S0300000_16(PhotoMvChosenResultImpl photoMvChosenResultImpl, Intent intent, ShortVideoContext shortVideoContext, int i) {
        super(0);
        this.$t = i;
        this.l2 = photoMvChosenResultImpl;
        this.l0 = intent;
        this.l1 = shortVideoContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS290S0300000_16(PhotoMvChosenResultImpl photoMvChosenResultImpl, PhotoMvChosenResultImpl photoMvChosenResultImpl2, ArrayList<MediaModel> arrayList, Stopwatch stopwatch) {
        super(0);
        this.$t = stopwatch;
        this.l2 = photoMvChosenResultImpl;
        this.l0 = photoMvChosenResultImpl2;
        this.l1 = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS290S0300000_16(PicResDownManager picResDownManager, InterfaceC708180RjR interfaceC708180RjR, MvThemeData mvThemeData, int i) {
        super(0);
        this.$t = i;
        this.l2 = picResDownManager;
        this.l0 = interfaceC708180RjR;
        this.l1 = mvThemeData;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this);
            case 48:
                return invoke$48(this);
            case 49:
                return invoke$49(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        return C1ATL.LIZ((Scene) aLambdaS290S0300000_16.l0, (KClass) aLambdaS290S0300000_16.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS290S0300000_16.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        return C1ATL.LIZ((Scene) aLambdaS290S0300000_16.l0, (KClass) aLambdaS290S0300000_16.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS290S0300000_16.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        ((RecordRatioImpl) aLambdaS290S0300000_16.l2).LJIL((Function1) aLambdaS290S0300000_16.l1, (Function1) aLambdaS290S0300000_16.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        return C1ATL.LIZ((Scene) aLambdaS290S0300000_16.l0, (KClass) aLambdaS290S0300000_16.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS290S0300000_16.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        ((RecordRatioImpl) aLambdaS290S0300000_16.l2).LJJ((Function1) aLambdaS290S0300000_16.l1, (Function1) aLambdaS290S0300000_16.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        return C1ATL.LIZ((Scene) aLambdaS290S0300000_16.l0, (KClass) aLambdaS290S0300000_16.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS290S0300000_16.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        return C1ATL.LIZ((Scene) aLambdaS290S0300000_16.l0, (KClass) aLambdaS290S0300000_16.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS290S0300000_16.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        return C1ATL.LIZ((Scene) aLambdaS290S0300000_16.l0, (KClass) aLambdaS290S0300000_16.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS290S0300000_16.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        return C1ATL.LIZ((Scene) aLambdaS290S0300000_16.l0, (KClass) aLambdaS290S0300000_16.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS290S0300000_16.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        return C1ATL.LIZ((Scene) aLambdaS290S0300000_16.l0, (KClass) aLambdaS290S0300000_16.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS290S0300000_16.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        RecordStickerMusicChangeHandler recordStickerMusicChangeHandler = (RecordStickerMusicChangeHandler) aLambdaS290S0300000_16.l2;
        FaceStickerBean faceStickerBeanLIZ = C0RV0.LIZ((Effect) aLambdaS290S0300000_16.l0);
        Intrinsics.checkNotNullExpressionValue(faceStickerBeanLIZ, "covert(...)");
        recordStickerMusicChangeHandler.LIZIZ(faceStickerBeanLIZ, ((InterfaceC688630Qt0) aLambdaS290S0300000_16.l1).Zm0());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        ((MvChoosePhotoScene) aLambdaS290S0300000_16.l2).crop((C0QQ5) aLambdaS290S0300000_16.l0, (PixelRequireMaterial) aLambdaS290S0300000_16.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        return C1ATL.LIZ((Scene) aLambdaS290S0300000_16.l0, (KClass) aLambdaS290S0300000_16.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS290S0300000_16.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        return C1ATL.LIZ((Scene) aLambdaS290S0300000_16.l0, (KClass) aLambdaS290S0300000_16.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS290S0300000_16.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        return C1ATL.LIZ((Scene) aLambdaS290S0300000_16.l0, (KClass) aLambdaS290S0300000_16.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS290S0300000_16.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        return C1ATL.LIZ((Scene) aLambdaS290S0300000_16.l0, (KClass) aLambdaS290S0300000_16.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS290S0300000_16.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        return C1ATL.LIZ((Scene) aLambdaS290S0300000_16.l0, (KClass) aLambdaS290S0300000_16.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS290S0300000_16.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        ((PhotoMvChosenResultImpl) aLambdaS290S0300000_16.l2).LJFF((Intent) aLambdaS290S0300000_16.l0, (ShortVideoContext) aLambdaS290S0300000_16.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        ((PhotoMvChosenResultImpl) aLambdaS290S0300000_16.l2).LJFF((Intent) aLambdaS290S0300000_16.l0, (ShortVideoContext) aLambdaS290S0300000_16.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        new C708270Rja((PicResDownManager) aLambdaS290S0300000_16.l2, (InterfaceC708180RjR) aLambdaS290S0300000_16.l0, (MvThemeData) aLambdaS290S0300000_16.l1).onFailed();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        ((MvChoosePhotoScene) aLambdaS290S0300000_16.l2).crop((C0QQ5) aLambdaS290S0300000_16.l0, (PixelRequireMaterial) aLambdaS290S0300000_16.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        new C708270Rja((PicResDownManager) aLambdaS290S0300000_16.l2, (InterfaceC708180RjR) aLambdaS290S0300000_16.l0, (MvThemeData) aLambdaS290S0300000_16.l1).onFailed();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        return C1ATL.LIZ((Scene) aLambdaS290S0300000_16.l0, (KClass) aLambdaS290S0300000_16.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS290S0300000_16.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        return C1ATL.LIZ((Scene) aLambdaS290S0300000_16.l0, (KClass) aLambdaS290S0300000_16.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS290S0300000_16.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        return C1ATL.LIZ((Scene) aLambdaS290S0300000_16.l0, (KClass) aLambdaS290S0300000_16.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS290S0300000_16.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        return C1ATL.LIZ((Scene) aLambdaS290S0300000_16.l0, (KClass) aLambdaS290S0300000_16.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS290S0300000_16.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        return C1ATL.LIZ((Scene) aLambdaS290S0300000_16.l0, (KClass) aLambdaS290S0300000_16.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS290S0300000_16.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        return C1ATL.LIZ((Scene) aLambdaS290S0300000_16.l0, (KClass) aLambdaS290S0300000_16.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS290S0300000_16.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        return C1ATL.LIZ((Scene) aLambdaS290S0300000_16.l0, (KClass) aLambdaS290S0300000_16.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS290S0300000_16.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        return C1ATL.LIZ((Scene) aLambdaS290S0300000_16.l0, (KClass) aLambdaS290S0300000_16.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS290S0300000_16.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        return C1ATL.LIZ((Scene) aLambdaS290S0300000_16.l0, (KClass) aLambdaS290S0300000_16.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS290S0300000_16.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        ((MvChoosePhotoScene) aLambdaS290S0300000_16.l2).crop((C0QQ5) aLambdaS290S0300000_16.l0, (PixelRequireMaterial) aLambdaS290S0300000_16.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        ((MvChoosePhotoScene) aLambdaS290S0300000_16.l2).crop((C0QQ5) aLambdaS290S0300000_16.l0, (PixelRequireMaterial) aLambdaS290S0300000_16.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("session context updated from origin: [");
        sb.append((ICaptureSessionContext) aLambdaS290S0300000_16.l0);
        sb.append("], to new: [");
        sb.append((ICaptureSessionContext) aLambdaS290S0300000_16.l2);
        sb.append("], using strategies: [");
        sb.append((List) aLambdaS290S0300000_16.l1);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        VideoQualityParams videoQualityParams = (VideoQualityParams) ((InfiniReChosenForEditPageResultImpl) aLambdaS290S0300000_16.l2).f8562m.getValue();
        List list = (List) aLambdaS290S0300000_16.l0;
        Intrinsics.checkNotNull(list);
        C754390Tbm.LIZ(videoQualityParams, list, ((InfiniComposer) aLambdaS290S0300000_16.l1).getPacks());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        TextUtil.LIZ().doOnNext(new AConsumerS103S0100000_16((Function1) new ALambdaS239S0300000_16((EditConfig) aLambdaS290S0300000_16.l1, (EditConfig) aLambdaS290S0300000_16.l2, (Ref.ObjectRef<Intent>) aLambdaS290S0300000_16.l0, (Context) 56), 8)).doOnComplete(new AActionS202S0300000_16((EditConfig) aLambdaS290S0300000_16.l1, (Ref.ObjectRef) aLambdaS290S0300000_16.l2, (Context) aLambdaS290S0300000_16.l0, 0)).subscribe();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        IPM.LIZ.LIZ(0L, "tool_perf_start_record", AFLambdaS371S0000000_16.get$arr$(126));
        ((AICreationMainCameraTakePhotoByGLCacheTask) aLambdaS290S0300000_16.l2).LIZLLL((C697930RJc) aLambdaS290S0300000_16.l1, new ALambdaS900S0100000_16((C0R93) aLambdaS290S0300000_16.l0, 320), new ALambdaS953S0100000_16((C0R93) aLambdaS290S0300000_16.l0, 19));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        C697780RIn c697780RInLJI = ((PostAssembleIntentTask) aLambdaS290S0300000_16.l2).LJI();
        Bitmap bitmap = (Bitmap) aLambdaS290S0300000_16.l1;
        c697780RInLJI.getClass();
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Integer numValueOf = Integer.valueOf(ViewCompat.MEASURED_STATE_MASK);
        ((PostAssembleIntentTask) aLambdaS290S0300000_16.l2).LJIIIZ((SingleImageCoverBitmapData) aLambdaS290S0300000_16.l0, TuplesKt.to(numValueOf, numValueOf));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        ((C0ROO) aLambdaS290S0300000_16.l0).LIZLLL = ((RecordStickerLogicComponent) aLambdaS290S0300000_16.l2).B().LJJIJIIJIL().LJIIJ().LIZIZ((Effect) aLambdaS290S0300000_16.l1, true) ? 1 : 0;
        ((C0ROO) aLambdaS290S0300000_16.l0).LJFF = System.currentTimeMillis();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        ((C0ROO) aLambdaS290S0300000_16.l0).LIZLLL = ((RecordStickerLogicComponent) aLambdaS290S0300000_16.l2).B().LJJIJIIJIL().LJIIJ().LIZIZ((Effect) aLambdaS290S0300000_16.l1, true) ? 1 : 0;
        ((C0ROO) aLambdaS290S0300000_16.l0).LJFF = System.currentTimeMillis();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        ((PhotoMvChosenResultImpl) aLambdaS290S0300000_16.l2).LJI(-1);
        PhotoMvChosenResultImpl photoMvChosenResultImpl = (PhotoMvChosenResultImpl) aLambdaS290S0300000_16.l2;
        ArrayList arrayList = (ArrayList) aLambdaS290S0300000_16.l0;
        Stopwatch stopwatch = (Stopwatch) aLambdaS290S0300000_16.l1;
        Intrinsics.checkNotNull(stopwatch);
        photoMvChosenResultImpl.getClass();
        PhotoMvChosenResultImpl.LJ(0, arrayList, stopwatch);
        CreativeStyleToastFactory.LIZJ(((PhotoMvChosenResultImpl) aLambdaS290S0300000_16.l2).a, C739390Ssg.LIZJ(R.string.__res_0x7f11853e));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        VideoQualityParams videoQualityParams = (VideoQualityParams) ((InfiniChosenForAdvanceEditorImpl) aLambdaS290S0300000_16.l2).f8560m.getValue();
        List list = (List) aLambdaS290S0300000_16.l0;
        Intrinsics.checkNotNull(list);
        C754390Tbm.LIZ(videoQualityParams, list, ((InfiniComposer) aLambdaS290S0300000_16.l1).getPacks());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        VideoQualityParams videoQualityParams = (VideoQualityParams) ((InfiniChosenForPublishPageResultImpl) aLambdaS290S0300000_16.l2).f8561m.getValue();
        List list = (List) aLambdaS290S0300000_16.l0;
        Intrinsics.checkNotNull(list);
        C754390Tbm.LIZ(videoQualityParams, list, ((InfiniComposer) aLambdaS290S0300000_16.l1).getPacks());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        ExecutorService executorService = VideoQualityWatchDog.LIZ;
        ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS290S0300000_16.l2;
        List tarotModelList = (List) ((Ref.ObjectRef) aLambdaS290S0300000_16.l1).element;
        List<PackComposer> packs = ((InfiniComposer) aLambdaS290S0300000_16.l0).getPacks();
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(tarotModelList, "tarotModelList");
        Intrinsics.checkNotNullParameter(packs, "packs");
        VideoQualityWatchDog.LJIIL(VideoQualityWatchDog.LJIIJJI(shortVideoContext), tarotModelList, packs);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        boolean z;
        boolean z2 = ((C0R5U) ((VideoRecordFlowMachine) aLambdaS290S0300000_16.l2).o.getValue()).LJIIL;
        Boolean bool = (Boolean) ((VideoRecordFlowMachine) aLambdaS290S0300000_16.l2).LIZLLL().oS0().getValue();
        if (z2 && bool.booleanValue()) {
            ((AwemeRecordControlComponent) aLambdaS290S0300000_16.l1).u0(new C694110R4k((C0R56) aLambdaS290S0300000_16.l0));
            z = true;
        } else {
            if (!((VideoRecordFlowMachine) aLambdaS290S0300000_16.l2).LJIIZILJ().j.cv().exists()) {
                ((VideoRecordFlowMachine) aLambdaS290S0300000_16.l2).LJIIZILJ().j.cv().mkdirs();
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        ((AwemeRecordControlComponent) aLambdaS290S0300000_16.l1).b71(((VideoRecordFlowMachine) aLambdaS290S0300000_16.l2).LJI().b.x, true);
        ((VideoRecordFlowMachine) aLambdaS290S0300000_16.l2).LIZLLL().zW0(new C0R5H(4));
        AwemeRecordControlComponent awemeRecordControlComponent = (AwemeRecordControlComponent) aLambdaS290S0300000_16.l1;
        C0R56 event = (C0R56) aLambdaS290S0300000_16.l0;
        awemeRecordControlComponent.getClass();
        Intrinsics.checkNotNullParameter(event, "event");
        awemeRecordControlComponent.j.LJI(event);
        ((AwemeRecordControlComponent) aLambdaS290S0300000_16.l1).C1.LJFF(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS290S0300000_16 r14) {
        /*
            com.ss.android.ugc.aweme.sticker.slideslip.refactor.EnterRecordPreloadModel$Companion r0 = com.ss.android.ugc.aweme.sticker.slideslip.refactor.EnterRecordPreloadModel.Companion
            java.lang.Object r4 = r14.l0
            com.ss.android.ugc.aweme.sticker.slideslip.refactor.EnterRecordPreloadModel r4 = (com.ss.android.ugc.aweme.sticker.slideslip.refactor.EnterRecordPreloadModel) r4
            r0.getClass()
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.bytedance.keva.Keva r2 = com.ss.android.ugc.aweme.sticker.slideslip.refactor.EnterRecordPreloadModel.repo
            java.lang.String r1 = "CLICK_HISTORY"
            java.lang.String r0 = ""
            java.lang.String r8 = r2.getString(r1, r0)
            r7 = 1
            if (r8 == 0) goto L52
            java.lang.String r0 = ","
            java.lang.String[] r9 = new java.lang.String[]{r0}
            r10 = 0
            r12 = 6
            r13 = 0
            r11 = r10
            java.util.List r5 = kotlin.text.StringsKt.split$default(r8, r9, r10, r11, r12, r13)
            if (r5 == 0) goto L52
            int r1 = r5.size()
            int r0 = r4.getMinRecordDay()
            if (r1 < r0) goto La0
            boolean r0 = r5 instanceof java.util.Collection
            if (r0 == 0) goto L81
            r0 = r5
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L81
            r3 = 0
        L43:
            float r1 = (float) r3
            int r0 = r5.size()
            float r0 = (float) r0
            float r1 = r1 / r0
            float r0 = r4.getPreloadInvokeThreshold()
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto La0
        L52:
            java.lang.Object r0 = r14.l0
            com.ss.android.ugc.aweme.sticker.slideslip.refactor.EnterRecordPreloadModel r0 = (com.ss.android.ugc.aweme.sticker.slideslip.refactor.EnterRecordPreloadModel) r0
            int r6 = r0.getPreloadSize()
            r5 = 1
        L5b:
            if (r5 >= r6) goto La0
            java.lang.Object r0 = r14.l1
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r4 = kotlin.collections.CollectionsKt.getOrNull(r0, r5)
            com.ss.android.ugc.effectmanager.effect.model.Effect r4 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r4
            if (r4 == 0) goto L7e
            java.lang.Object r0 = r14.l2
            com.bytedance.creativex.recorder.sticker.core.StickerCoreLogicComponent r0 = (com.bytedance.creativex.recorder.sticker.core.StickerCoreLogicComponent) r0
            X.0RRo r3 = r0.B()
            X.0Gpa r2 = new X.0Gpa
            int r0 = r5 * 2
            int r0 = r0 - r7
            long r0 = (long) r0
            r2.<init>(r4, r5, r0)
            r0 = 0
            r3.LJFF(r2, r0)
        L7e:
            int r5 = r5 + 1
            goto L5b
        L81:
            java.util.Iterator r2 = r5.iterator()
            r3 = 0
        L86:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L43
            java.lang.Object r1 = r2.next()
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L86
            int r3 = r3 + 1
            if (r3 >= 0) goto L86
            kotlin.collections.CollectionsKt.throwCountOverflow()
            goto L86
        La0:
            com.ss.android.ugc.aweme.sticker.slideslip.refactor.EnterRecordPreloadModel$Companion r1 = com.ss.android.ugc.aweme.sticker.slideslip.refactor.EnterRecordPreloadModel.Companion
            java.lang.Object r0 = r14.l0
            com.ss.android.ugc.aweme.sticker.slideslip.refactor.EnterRecordPreloadModel r0 = (com.ss.android.ugc.aweme.sticker.slideslip.refactor.EnterRecordPreloadModel) r0
            r1.getClass()
            com.ss.android.ugc.aweme.sticker.slideslip.refactor.EnterRecordPreloadModel.Companion.LIZIZ(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS290S0300000_16.invoke$1(kotlin.jvm.internal.ALambdaS290S0300000_16):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        C694510R5y c694510R5yQi1;
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS290S0300000_16.l2;
        ObjectContainer objectContainer = (ObjectContainer) aLambdaS290S0300000_16.l0;
        C685260QnZ c685260QnZ = (C685260QnZ) aLambdaS290S0300000_16.l1;
        NavigationScene navigationSceneLIZIZ = C0GY5.LIZIZ(abstractC2274651Dts);
        InterfaceC687550QrG interfaceC687550QrG = C685320Qnf.LIZIZ;
        if (interfaceC687550QrG == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraApiComponent");
            interfaceC687550QrG = null;
        }
        interfaceC687550QrG.Go().observe(navigationSceneLIZIZ, new AObjectS350S0200000_16(objectContainer, c685260QnZ, 4));
        InterfaceC687550QrG interfaceC687550QrG2 = C685320Qnf.LIZIZ;
        if (interfaceC687550QrG2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraApiComponent");
            interfaceC687550QrG2 = null;
        }
        interfaceC687550QrG2.FX0().observe(navigationSceneLIZIZ, new AObjectS350S0200000_16(objectContainer, c685260QnZ, 5));
        InterfaceC687550QrG interfaceC687550QrG3 = C685320Qnf.LIZIZ;
        if (interfaceC687550QrG3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraApiComponent");
            interfaceC687550QrG3 = null;
        }
        interfaceC687550QrG3.sz0().observe(navigationSceneLIZIZ, new AObjectS350S0200000_16(objectContainer, c685260QnZ, 6));
        ((C0R1H) objectContainer.LJII(null, InterfaceC687550QrG.class)).F71().observe(navigationSceneLIZIZ, new AObjectS209S0300000_16(abstractC2274651Dts, objectContainer, c685260QnZ, 0));
        InterfaceC690560Qw7 interfaceC690560Qw7 = (InterfaceC690560Qw7) objectContainer.LJIILIIL(null, InterfaceC690560Qw7.class);
        if (interfaceC690560Qw7 != null && (c694510R5yQi1 = interfaceC690560Qw7.Qi1()) != null) {
            c694510R5yQi1.observe(navigationSceneLIZIZ, new AObjectS350S0200000_16(objectContainer, c685260QnZ, 7));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        String str;
        String str2;
        ShortVideoContext shortVideoContext = ((CreationXBizRecordComponent) aLambdaS290S0300000_16.l2).getShortVideoContext();
        C0TQS c0tqsLJIILLIIL = null;
        if (shortVideoContext == null || (str = shortVideoContext.F) == null) {
            str = "error";
        }
        ShortVideoContext shortVideoContext2 = ((CreationXBizRecordComponent) aLambdaS290S0300000_16.l2).getShortVideoContext();
        if (shortVideoContext2 != null) {
            c0tqsLJIILLIIL = C0TQG.LJIILLIIL(shortVideoContext2);
        }
        C0RJX c0rjx = (C0RJX) aLambdaS290S0300000_16.l1;
        if (c0rjx instanceof C0RJW) {
            str2 = UGCMonitor.TYPE_PHOTO;
        } else if (c0rjx instanceof C0RJV) {
            str2 = "live_photo";
        } else {
            str2 = "unknown";
        }
        C702230RZq c702230RZq = new C702230RZq(((CreationXBizRecordComponent) aLambdaS290S0300000_16.l2).s0(), ((CreationXBizRecordComponent) aLambdaS290S0300000_16.l2).t0(), ((CreationXBizRecordComponent) aLambdaS290S0300000_16.l2).x0(), ((CreationXBizRecordComponent) aLambdaS290S0300000_16.l2).u0());
        ArrayList arrayList = (ArrayList) aLambdaS290S0300000_16.l0;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new C761100Tmb((String) it.next(), "shoot", null));
        }
        return new C1ICE(str, c0tqsLJIILLIIL, str2, c702230RZq, arrayList2);
    }

    /* JADX WARN: Type inference failed for: r12v0, types: [X.0Qz8] */
    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS290S0300000_16 aLambdaS290S0300000_16) {
        C0GX3 c0gx3;
        FrameLayout frameLayout;
        FrameLayout frameLayoutSJ;
        RecordGameStickerHandlerFactory recordGameStickerHandlerFactory = (RecordGameStickerHandlerFactory) aLambdaS290S0300000_16.l2;
        AppCompatActivity appCompatActivity = recordGameStickerHandlerFactory.c;
        ObjectContainer objectContainer = recordGameStickerHandlerFactory.a;
        C680160QfL c680160QfL = recordGameStickerHandlerFactory.f;
        KProperty<?>[] kPropertyArr = RecordGameStickerHandlerFactory.g;
        if (c680160QfL.getValue(recordGameStickerHandlerFactory, kPropertyArr[1]) instanceof C0GX3) {
            RecordGameStickerHandlerFactory recordGameStickerHandlerFactory2 = (RecordGameStickerHandlerFactory) aLambdaS290S0300000_16.l2;
            c0gx3 = (C0GX3) recordGameStickerHandlerFactory2.f.getValue(recordGameStickerHandlerFactory2, kPropertyArr[1]);
            Intrinsics.checkNotNull(c0gx3, "null cannot be cast to non-null type com.ss.android.ugc.tools.view.activity.AVListenableActivityRegistry");
        } else {
            KeyEventDispatcher.Component component = ((RecordGameStickerHandlerFactory) aLambdaS290S0300000_16.l2).c;
            Intrinsics.checkNotNull(component, "null cannot be cast to non-null type com.ss.android.ugc.tools.view.activity.AVListenableActivityRegistry");
            c0gx3 = (C0GX3) component;
        }
        RecordGameStickerHandlerFactory recordGameStickerHandlerFactory3 = (RecordGameStickerHandlerFactory) aLambdaS290S0300000_16.l2;
        InterfaceC687550QrG interfaceC687550QrG = recordGameStickerHandlerFactory3.d;
        ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16(recordGameStickerHandlerFactory3, 888);
        final Function0 function0 = (Function0) aLambdaS290S0300000_16.l1;
        RecordGameStickerHandlerFactory recordGameStickerHandlerFactory4 = (RecordGameStickerHandlerFactory) aLambdaS290S0300000_16.l2;
        InterfaceC688550Qss interfaceC688550Qss = (InterfaceC688550Qss) recordGameStickerHandlerFactory4.f.getValue(recordGameStickerHandlerFactory4, kPropertyArr[1]);
        if (interfaceC688550Qss != null && (frameLayoutSJ = interfaceC688550Qss.sJ()) != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayoutSJ, ((RecordGameStickerHandlerFactory) aLambdaS290S0300000_16.l2).b);
        } else {
            frameLayout = null;
        }
        return new C696860REz(appCompatActivity, objectContainer, c0gx3, interfaceC687550QrG, new C0RF3(frameLayout), new IGameContext(function0) { // from class: X.0Qz8
            public final Function0<? extends InterfaceC697230RGk> LIZ;

            @Override // com.ss.android.ugc.aweme.sticker.types.game.IGameContext
            public final void LIZIZ() {
                C700060RRh.LJIIIIZZ(this.LIZ.invoke(), null);
            }

            @Override // com.ss.android.ugc.aweme.sticker.types.game.IGameContext
            public final void cancelSticker() {
                this.LIZ.invoke().NF(null);
            }

            @Override // com.ss.android.ugc.aweme.sticker.types.game.IGameContext
            public final void LIZ() {
                SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(C2268221DjV.LIZIZ(), "publish", 0).edit();
                editorEdit.putInt("record_mode", 1);
                SharedPrefsEditorCompat.apply(editorEdit);
            }

            {
                this.LIZ = function0;
            }
        }, new C692410Qz6(aLambdaS847S0100000_16), (C0RF4) aLambdaS290S0300000_16.l0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS290S0300000_16(EditConfig editConfig, EditConfig editConfig2, Ref.ObjectRef<Intent> objectRef, Context context) {
        super(0);
        this.$t = context;
        this.l1 = editConfig;
        this.l2 = editConfig2;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS290S0300000_16(AwemeRecordControlComponent awemeRecordControlComponent, VideoRecordFlowMachine videoRecordFlowMachine, C0R56 c0r56, int i) {
        super(0);
        this.$t = i;
        this.l1 = awemeRecordControlComponent;
        this.l2 = videoRecordFlowMachine;
        this.l0 = c0r56;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS290S0300000_16(CreationXBizRecordComponent creationXBizRecordComponent, CreationXBizRecordComponent creationXBizRecordComponent2, C0RJX c0rjx, ArrayList<String> arrayList) {
        super(0);
        this.$t = arrayList;
        this.l2 = creationXBizRecordComponent;
        this.l1 = creationXBizRecordComponent2;
        this.l0 = c0rjx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS290S0300000_16(AICreationMainCameraTakePhotoByGLCacheTask aICreationMainCameraTakePhotoByGLCacheTask, C697930RJc c697930RJc, C0R93 c0r93, int i) {
        super(0);
        this.$t = i;
        this.l2 = aICreationMainCameraTakePhotoByGLCacheTask;
        this.l1 = c697930RJc;
        this.l0 = c0r93;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS290S0300000_16(RecordGameStickerHandlerFactory recordGameStickerHandlerFactory, RecordGameStickerHandlerFactory recordGameStickerHandlerFactory2, Function0<? extends InterfaceC697230RGk> function0, C0RF4 c0rf4) {
        super(0);
        this.$t = c0rf4;
        this.l2 = recordGameStickerHandlerFactory;
        this.l1 = recordGameStickerHandlerFactory2;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS290S0300000_16(VideoRecordFlowMachine videoRecordFlowMachine, AwemeRecordControlComponent awemeRecordControlComponent, C0R56 c0r56, int i) {
        super(0);
        this.$t = i;
        this.l2 = videoRecordFlowMachine;
        this.l1 = awemeRecordControlComponent;
        this.l0 = c0r56;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS290S0300000_16(PostAssembleIntentTask postAssembleIntentTask, Bitmap bitmap, SingleImageCoverBitmapData singleImageCoverBitmapData, int i) {
        super(0);
        this.$t = i;
        this.l2 = postAssembleIntentTask;
        this.l1 = bitmap;
        this.l0 = singleImageCoverBitmapData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS290S0300000_16(RecordRatioImpl recordRatioImpl, RecordRatioImpl recordRatioImpl2, Function1<? super Animator, Unit> function1, Function1<? super Animator, Unit> function12) {
        super(0);
        this.$t = function12;
        this.l2 = recordRatioImpl;
        this.l1 = recordRatioImpl2;
        this.l0 = function1;
    }
}
