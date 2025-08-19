package kotlin.jvm.internal;

import X.AbstractC2274651Dts;
import X.AbstractC684070Qle;
import X.AbstractC716790RxK;
import X.C09BQ;
import X.C0G7D;
import X.C0GDR;
import X.C0GW1;
import X.C0QM5;
import X.C0R23;
import X.C0R5U;
import X.C0R65;
import X.C0R7O;
import X.C0R8G;
import X.C0R9E;
import X.C0RB6;
import X.C0RBA;
import X.C0RBB;
import X.C0RBC;
import X.C0RCJ;
import X.C0RHL;
import X.C0RJY;
import X.C0RKQ;
import X.C0RSJ;
import X.C1339120kqJ;
import X.C1391640mD1;
import X.C1391680mD5;
import X.C1877020ypt;
import X.C1879630yu6;
import X.C1G59;
import X.C2268221DjV;
import X.C2269431DlS;
import X.C2274291DtI;
import X.C2311801FUh;
import X.C2317371Fga;
import X.C428320Gk7;
import X.C681550Qha;
import X.C682490Qj6;
import X.C683040Qjz;
import X.C684050Qlc;
import X.C685860QoX;
import X.C685950Qog;
import X.C686060Qor;
import X.C686270QpC;
import X.C689640Qud;
import X.C691740Qy1;
import X.C692300Qyv;
import X.C692310Qyw;
import X.C694350R5i;
import X.C694510R5y;
import X.C701330RWe;
import X.C703670RcA;
import X.C703880RcV;
import X.C706770RhA;
import X.C716760RxH;
import X.C739390Ssg;
import X.C767990Txi;
import X.C776220UQf;
import X.InterfaceC2274241DtD;
import X.InterfaceC680500Qft;
import X.InterfaceC682210Qie;
import X.InterfaceC683580Qkr;
import X.InterfaceC687330Qqu;
import X.InterfaceC687550QrG;
import X.InterfaceC688480Qsl;
import X.InterfaceC688550Qss;
import X.InterfaceC689670Qug;
import X.InterfaceC689830Quw;
import X.InterfaceC690560Qw7;
import X.InterfaceC690800QwV;
import X.InterfaceC692260Qyr;
import X.InterfaceC694210R4u;
import X.InterfaceC694300R5d;
import X.InterfaceC694310R5e;
import X.InterfaceC704450RdQ;
import X.InterfaceC704870Re6;
import Y.ACListenerS540S0100000_12;
import Y.ADListenerS705S0100000_16;
import Y.AObjectS286S0100000_16;
import android.app.Application;
import android.content.Intent;
import android.opengl.EGLContext;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.util.Consumer;
import androidx.core.view.KeyEventDispatcher;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LifecycleOwner;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.als.AttachOption;
import com.bytedance.als.UIRootComponent;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.feature.FeatureDSLComponentBuilder;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService;
import com.bytedance.creativex.camerakit.camera.session.event.SessionContextChangeEvent;
import com.bytedance.creativex.recorder.filter.swipe.FilterSwipeLogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.sysoptimizer.fdleak.BuildConfig;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope;
import com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment;
import com.ss.android.ugc.aweme.album.utils.AlbumExtensionKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.beauty.BeautyInfoBuriedPoint;
import com.ss.android.ugc.aweme.ecommerce.im.record.ECommerceIMRecordActivity;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.RecordRequestOptiPrefetchFilterNExp;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.im.service.model.AIEmojiRouteParam;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.inspire.InspireShootModeComponent;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.photo.jump.InfiniComposerShootPhotoBuilder;
import com.ss.android.ugc.aweme.poi.content.PoiRecordActivity;
import com.ss.android.ugc.aweme.poi.content.album.PoiAlbumBottomTabModule;
import com.ss.android.ugc.aweme.poi.content.component.PoiRecordBottomTabComponent;
import com.ss.android.ugc.aweme.poi.content.photo.PoiPhotoBottomTabModule;
import com.ss.android.ugc.aweme.poi.content.record.PoiRecordFactory;
import com.ss.android.ugc.aweme.property.AICreationFixEditSaveDraftRechoose;
import com.ss.android.ugc.aweme.property.AICreationFixEditSaveDraftRechooseNew;
import com.ss.android.ugc.aweme.property.RecordCameraFlowRefactor;
import com.ss.android.ugc.aweme.property.UnifiedPromptTextUI;
import com.ss.android.ugc.aweme.record.SolidRecordPageFactory;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.editor.AICreationComposer;
import com.ss.android.ugc.aweme.services.composer.editor.Audio;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.external.poi.content.PoiCreation;
import com.ss.android.ugc.aweme.services.external.poi.content.PoiRecordConfig;
import com.ss.android.ugc.aweme.servicimpl.QuickShootBottomTabModule;
import com.ss.android.ugc.aweme.servicimpl.SplitShootBottomTabModule;
import com.ss.android.ugc.aweme.servicimpl.TabConfig;
import com.ss.android.ugc.aweme.servicimpl.aicreation.camera.AIGCCameraActivity;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ckbeauty.CKRecordBeautyMobImpl;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.filter.RecordFilterPanelUiComponent;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.AwemeRecordFlowControlComponent;
import com.ss.android.ugc.aweme.shortvideo.gesture.RecordToolsGestureOptiLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionMob;
import com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2;
import com.ss.android.ugc.aweme.shortvideo.record.ASCameraViewLogDecorator;
import com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey;
import com.ss.android.ugc.aweme.shortvideo.record.CameraLogicComponentConfigure;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.AwemeRecordControlComponent;
import com.ss.android.ugc.aweme.shortvideo.scan.CommonScanChosenResultImpl;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanRecordRootComponent;
import com.ss.android.ugc.aweme.shortvideo.scan.result.QRCodeItem;
import com.ss.android.ugc.aweme.shortvideo.scan.result.ScanResult;
import com.ss.android.ugc.aweme.shortvideo.scan.result.ScanResultModel;
import com.ss.android.ugc.aweme.shortvideo.shootmode.LiveBottomTabMob;
import com.ss.android.ugc.aweme.shortvideo.shootmode.album.CreationAlbumShootModeComponent;
import com.ss.android.ugc.aweme.shortvideo.shootmode.litetheme.ThemeShootModeComponent;
import com.ss.android.ugc.aweme.shortvideo.shootmode.live.LiveShootModeComponent;
import com.ss.android.ugc.aweme.shortvideo.shootmode.photo.PhotoShootModeComponent;
import com.ss.android.ugc.aweme.shortvideo.shootmode.split.SplitShootModeComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.ActivityCallbackRegisterLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.RecordLogicCallbackComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.RecordUIRootComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.component.AwemeFilterLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.creationflow.RecordStage;
import com.ss.android.ugc.aweme.shortvideo.ui.scan.ScanUIRootComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.task.RecordStatus;
import com.ss.android.ugc.aweme.shortvideo.ui.task.RecordTaskManager;
import com.ss.android.ugc.aweme.social.camera.record.SocialTextShootModeComponent;
import com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent;
import com.ss.android.ugc.aweme.sticker.model.BackgroundVideo;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.aweme.sticker.panel.AwemeStickerPanelUiComponent;
import com.ss.android.ugc.aweme.sticker.type.game.GameStickerLogicComponent;
import com.ss.android.ugc.aweme.story.newinteract.RecordHandsFreeComponent;
import com.ss.android.ugc.aweme.teen.TeenRecordScene;
import com.ss.android.ugc.aweme.teen.TeenRecordUIRootComponent;
import com.ss.android.ugc.aweme.teen.ui.TeenSmartScanBottomTab;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.aweme.toolbar.optimize.OptimizedRecordToolbarCreator;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorRootComponent;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.navigation.UnifyEditorTopNavigationComponent;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.UnifyEditorPanelRootComponent;
import com.ss.android.ugc.aweme.xemoji.record.XmojiFaceRecordActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.dynamic.commerce.core.DynamicRecordContext;
import com.ss.android.ugc.dynamic.ui.DynamicVideoRecordActivity;
import com.ss.android.ugc.dynamic.utils.PerformanceHelper;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.android.ugc.gamora.recorder.bottom.StoryBaseRecordBottomTabComponent;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarEffectSlotItem;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarHandsFreeSlotItem;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarRecordItemSlotItem;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarUploadSlotItem;
import com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressComponent;
import com.ss.android.ugc.gamora.recorder.sticker.RecordStickerDependenciesKt;
import com.ss.android.ugc.gamora.recorder.sticker.extention.CategoryExtLogicComponent;
import com.ss.android.ugc.gamora.recorder.toolbar.optimize.OptimizedRecordToolbarComponent;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.vesdk.VESDK;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.camera.ToolsBar;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes9.dex */
public class ALambdaS94S0400000_16 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0400000_16(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, C684050Qlc c684050Qlc, ScanUIRootComponent scanUIRootComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l1 = c684050Qlc;
        this.l2 = scanUIRootComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0400000_16(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, ShortVideoContext shortVideoContext, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l1 = abstractC2274651Dts;
        this.l2 = shortVideoContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0400000_16(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, UnifyEditorRootComponent unifyEditorRootComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l1 = abstractC2274651Dts;
        this.l2 = unifyEditorRootComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0400000_16(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, ECommerceIMRecordActivity eCommerceIMRecordActivity, C0RBA c0rba, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l2 = eCommerceIMRecordActivity;
        this.l1 = c0rba;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0400000_16(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, PoiRecordActivity poiRecordActivity, C0RBB c0rbb, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l2 = poiRecordActivity;
        this.l1 = c0rbb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0400000_16(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, AIGCCameraActivity aIGCCameraActivity, C0RBC c0rbc, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l2 = aIGCCameraActivity;
        this.l1 = c0rbc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0400000_16(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, CameraShootMode cameraShootMode, AbstractC2274651Dts abstractC2274651Dts, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l2 = cameraShootMode;
        this.l1 = abstractC2274651Dts;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0400000_16(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, ShortVideoContext shortVideoContext, C0RB6 c0rb6, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l2 = shortVideoContext;
        this.l1 = c0rb6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0400000_16(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, RecordUIRootComponent recordUIRootComponent, AbstractC684070Qle abstractC684070Qle, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l2 = recordUIRootComponent;
        this.l1 = abstractC684070Qle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0400000_16(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, TeenRecordScene teenRecordScene, ShortVideoContext shortVideoContext, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l2 = teenRecordScene;
        this.l1 = shortVideoContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0400000_16(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, DynamicVideoRecordActivity dynamicVideoRecordActivity, CameraComponentModel cameraComponentModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l2 = dynamicVideoRecordActivity;
        this.l1 = cameraComponentModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0400000_16(C0GW1 c0gw1, FeatureDSLComponentBuilder featureDSLComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, UIRootComponent uIRootComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = featureDSLComponentBuilder;
        this.l1 = abstractC2274651Dts;
        this.l2 = uIRootComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0400000_16(C0GW1 c0gw1, FeatureDSLComponentBuilder featureDSLComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, CameraShootMode cameraShootMode, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = featureDSLComponentBuilder;
        this.l1 = abstractC2274651Dts;
        this.l2 = cameraShootMode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0400000_16(C0GW1 c0gw1, FeatureDSLComponentBuilder featureDSLComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, ShortVideoContext shortVideoContext, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = featureDSLComponentBuilder;
        this.l1 = abstractC2274651Dts;
        this.l2 = shortVideoContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0400000_16(C0GW1 c0gw1, FeatureDSLComponentBuilder featureDSLComponentBuilder, PoiRecordFactory poiRecordFactory, AbstractC2274651Dts abstractC2274651Dts, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = featureDSLComponentBuilder;
        this.l2 = poiRecordFactory;
        this.l1 = abstractC2274651Dts;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0400000_16(C0GW1 c0gw1, FeatureDSLComponentBuilder featureDSLComponentBuilder, CameraShootMode cameraShootMode, C685950Qog c685950Qog, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = featureDSLComponentBuilder;
        this.l1 = cameraShootMode;
        this.l2 = c685950Qog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0400000_16(C0GW1 c0gw1, FeatureDSLComponentBuilder featureDSLComponentBuilder, CameraShootMode cameraShootMode, AbstractC2274651Dts abstractC2274651Dts, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = featureDSLComponentBuilder;
        this.l2 = cameraShootMode;
        this.l1 = abstractC2274651Dts;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0400000_16(C0GW1 c0gw1, FeatureDSLComponentBuilder featureDSLComponentBuilder, ShortVideoContext shortVideoContext, AbstractC2274651Dts abstractC2274651Dts, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = featureDSLComponentBuilder;
        this.l2 = shortVideoContext;
        this.l1 = abstractC2274651Dts;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS94S0400000_16(InterfaceC690560Qw7 interfaceC690560Qw7, InterfaceC690560Qw7 interfaceC690560Qw72, ShortVideoContext shortVideoContext, Function1<? super C0R5U, Unit> function1, ObjectContainer objectContainer) {
        super(1);
        this.$t = objectContainer;
        this.l0 = interfaceC690560Qw7;
        this.l3 = interfaceC690560Qw72;
        this.l1 = shortVideoContext;
        this.l2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0400000_16(C0R9E c0r9e, C0RJY c0rjy, VideoFileInfo videoFileInfo, ShortVideoContext shortVideoContext, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0r9e;
        this.l2 = c0rjy;
        this.l0 = videoFileInfo;
        this.l3 = shortVideoContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0400000_16(C0R9E c0r9e, Intent intent, ShortVideoContext shortVideoContext, C0RJY c0rjy, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0r9e;
        this.l0 = intent;
        this.l3 = shortVideoContext;
        this.l2 = c0rjy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0400000_16(C0RHL c0rhl, C0R23 c0r23, ShortVideoContext shortVideoContext, ICaptureSessionProtoService iCaptureSessionProtoService, int i) {
        super(1);
        this.$t = i;
        this.l3 = c0rhl;
        this.l1 = c0r23;
        this.l2 = shortVideoContext;
        this.l0 = iCaptureSessionProtoService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS94S0400000_16(ICaptureSessionService iCaptureSessionService, ICaptureSessionService<AwemeCaptureSessionKey> iCaptureSessionService2, SessionContextChangeEvent sessionContextChangeEvent, RecordRatioComponentV2 recordRatioComponentV2, AwemeCaptureSessionKey awemeCaptureSessionKey) {
        super(1);
        this.$t = awemeCaptureSessionKey;
        this.l1 = iCaptureSessionService;
        this.l0 = iCaptureSessionService2;
        this.l3 = sessionContextChangeEvent;
        this.l2 = recordRatioComponentV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS94S0400000_16(ShortVideoContext shortVideoContext, ShortVideoContext shortVideoContext2, Intent intent, List<MyMediaModel> list, InfiniChosenResultImpl infiniChosenResultImpl) {
        super(1);
        this.$t = infiniChosenResultImpl;
        this.l2 = shortVideoContext;
        this.l0 = shortVideoContext2;
        this.l1 = intent;
        this.l3 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0400000_16(CKRecordBeautyMobImpl cKRecordBeautyMobImpl, C1391640mD1 c1391640mD1, C1391680mD5 c1391680mD5, C1391680mD5 c1391680mD52, int i) {
        super(1);
        this.$t = i;
        this.l3 = cKRecordBeautyMobImpl;
        this.l0 = c1391640mD1;
        this.l1 = c1391680mD5;
        this.l2 = c1391680mD52;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS94S0400000_16(XmojiFaceRecordActivity xmojiFaceRecordActivity, XmojiFaceRecordActivity xmojiFaceRecordActivity2, C0RKQ c0rkq, C692300Qyv<Boolean> c692300Qyv, C2311801FUh c2311801FUh) {
        super(1);
        this.$t = c2311801FUh;
        this.l3 = xmojiFaceRecordActivity;
        this.l1 = xmojiFaceRecordActivity2;
        this.l0 = c0rkq;
        this.l2 = c692300Qyv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS94S0400000_16(EditEffectPanelPerfMonitor editEffectPanelPerfMonitor, EditEffectPanelPerfMonitor editEffectPanelPerfMonitor2, Effect effect, C1877020ypt c1877020ypt, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l3 = editEffectPanelPerfMonitor;
        this.l0 = editEffectPanelPerfMonitor2;
        this.l2 = effect;
        this.l1 = c1877020ypt;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        RecordFilterPanelUiComponent recordFilterPanelUiComponentLIZ = C0R7O.LIZ((AbstractC2274651Dts) aLambdaS94S0400000_16.l1, it, (ShortVideoContext) aLambdaS94S0400000_16.l2, true);
        ((FeatureDSLComponentBuilder) aLambdaS94S0400000_16.l3).afterInit(recordFilterPanelUiComponentLIZ, jUptimeMillis);
        return recordFilterPanelUiComponentLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        CommonScanChosenResultImpl.LJ((CommonScanChosenResultImpl) aLambdaS94S0400000_16.l3, (ShortVideoContext) aLambdaS94S0400000_16.l2, (Ref.ObjectRef) aLambdaS94S0400000_16.l0, (MediaModel) aLambdaS94S0400000_16.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        CommonScanChosenResultImpl.LJ((CommonScanChosenResultImpl) aLambdaS94S0400000_16.l3, (ShortVideoContext) aLambdaS94S0400000_16.l2, (Ref.ObjectRef) aLambdaS94S0400000_16.l0, (MediaModel) aLambdaS94S0400000_16.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        RecordFilterPanelUiComponent recordFilterPanelUiComponentLIZ = C0R7O.LIZ((AbstractC2274651Dts) aLambdaS94S0400000_16.l1, it, (ShortVideoContext) aLambdaS94S0400000_16.l2, false);
        ((FeatureDSLComponentBuilder) aLambdaS94S0400000_16.l3).afterInit(recordFilterPanelUiComponentLIZ, jUptimeMillis);
        return recordFilterPanelUiComponentLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        InfiniComposerShootPhotoBuilder goInfiniEditActivity = (InfiniComposerShootPhotoBuilder) obj;
        Intrinsics.checkNotNullParameter(goInfiniEditActivity, "$this$goInfiniEditActivity");
        goInfiniEditActivity.LIZLLL((C0R9E) aLambdaS94S0400000_16.l1, (Intent) aLambdaS94S0400000_16.l0, (ShortVideoContext) aLambdaS94S0400000_16.l3, (C0RJY) aLambdaS94S0400000_16.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        RecordHandsFreeComponent recordHandsFreeComponent = new RecordHandsFreeComponent(it, (AbstractC2274651Dts) aLambdaS94S0400000_16.l1, (ShortVideoContext) aLambdaS94S0400000_16.l2);
        ((AlsComponentBuilder) aLambdaS94S0400000_16.l3).getClass();
        recordHandsFreeComponent.afterInit$als_release(jUptimeMillis);
        return recordHandsFreeComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (!RecordComponentsPerfExperiment.LIZ()) {
            AVPerformance.a.step("av_video_record_init", "RecordPageFactory#recordStickerPanelUiComponent");
        }
        AwemeStickerPanelUiComponent awemeStickerPanelUiComponentLIZIZ = RecordStickerDependenciesKt.LIZIZ(it, (AbstractC2274651Dts) aLambdaS94S0400000_16.l1, true, new ALambdaS489S0200000_16(it, (ShortVideoContext) aLambdaS94S0400000_16.l2, 123));
        ((FeatureDSLComponentBuilder) aLambdaS94S0400000_16.l3).afterInit(awemeStickerPanelUiComponentLIZIZ, jUptimeMillis);
        return awemeStickerPanelUiComponentLIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (!RecordComponentsPerfExperiment.LIZ()) {
            AVPerformance.a.step("av_video_record_init", "RecordPageFactory#createPanelUiComponent");
        }
        RecordFilterPanelUiComponent recordFilterPanelUiComponentLIZ = C0R7O.LIZ((AbstractC2274651Dts) aLambdaS94S0400000_16.l1, it, (ShortVideoContext) aLambdaS94S0400000_16.l2, true);
        ((FeatureDSLComponentBuilder) aLambdaS94S0400000_16.l3).afterInit(recordFilterPanelUiComponentLIZ, jUptimeMillis);
        return recordFilterPanelUiComponentLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        RecordToolsGestureOptiLogicComponent recordToolsGestureOptiLogicComponent = new RecordToolsGestureOptiLogicComponent(it, (AbstractC2274651Dts) aLambdaS94S0400000_16.l1);
        final ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS94S0400000_16.l2;
        recordToolsGestureOptiLogicComponent.g = new C0RCJ() { // from class: X.0RCi
            @Override // X.C0RCJ
            public final void LIZIZ() {
                C0RE6.LIZ(shortVideoContext).LJI().LJIJJ();
            }

            @Override // X.C0RCJ
            public final void LIZ() {
                Integer numValueOf;
                InterfaceC1368210lbE interfaceC1368210lbELJI = C0RE6.LIZ(shortVideoContext).LJI();
                if (RecordRequestOptiPrefetchFilterNExp.LIZ() != -1) {
                    List list = (List) interfaceC1368210lbELJI.LJIIL().LIZLLL().getValue();
                    Integer numValueOf2 = null;
                    if (list != null) {
                        numValueOf = Integer.valueOf(list.size());
                    } else {
                        numValueOf = null;
                    }
                    List list2 = (List) interfaceC1368210lbELJI.LJIIL().C9().getValue();
                    if (list2 != null) {
                        numValueOf2 = Integer.valueOf(list2.size());
                    }
                    if (!Intrinsics.areEqual(numValueOf, numValueOf2)) {
                        interfaceC1368210lbELJI.LJIIIZ(-1, true);
                    }
                }
            }
        };
        ((AlsComponentBuilder) aLambdaS94S0400000_16.l3).getClass();
        recordToolsGestureOptiLogicComponent.afterInit$als_release(jUptimeMillis);
        return recordToolsGestureOptiLogicComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        RecordHandsFreeComponent recordHandsFreeComponent = new RecordHandsFreeComponent(it, (AbstractC2274651Dts) aLambdaS94S0400000_16.l1, (ShortVideoContext) aLambdaS94S0400000_16.l2);
        ((AlsComponentBuilder) aLambdaS94S0400000_16.l3).getClass();
        recordHandsFreeComponent.afterInit$als_release(jUptimeMillis);
        return recordHandsFreeComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        FilterSwipeLogicComponent filterSwipeLogicComponent = new FilterSwipeLogicComponent((AbstractC2274651Dts) aLambdaS94S0400000_16.l1, it, Integer.valueOf(R.id.voj), UnifiedPromptTextUI.LIZ(), new ALambdaS847S0100000_16((ShortVideoContext) aLambdaS94S0400000_16.l2, 410));
        ((FeatureDSLComponentBuilder) aLambdaS94S0400000_16.l3).afterInit(filterSwipeLogicComponent, jUptimeMillis);
        return filterSwipeLogicComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AllInOneRecordControlProgressComponent allInOneRecordControlProgressComponent = new AllInOneRecordControlProgressComponent(it, (AbstractC2274651Dts) aLambdaS94S0400000_16.l1, new ALambdaS900S0100000_16((UIRootComponent) aLambdaS94S0400000_16.l2, (UIRootComponent<?>) 375));
        ((FeatureDSLComponentBuilder) aLambdaS94S0400000_16.l3).afterInit(allInOneRecordControlProgressComponent, jUptimeMillis);
        return allInOneRecordControlProgressComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        LiveShootModeComponent liveShootModeComponent = new LiveShootModeComponent(it, (AbstractC2274651Dts) aLambdaS94S0400000_16.l1, CameraShootMode.SHOOT_MODE_LIVE, AFLambdaS429S0000000_16.get$arr$(9));
        ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS94S0400000_16.l2;
        C685860QoX.LIZ(shortVideoContext, true, new LiveBottomTabMob(it, shortVideoContext), new ALambdaS541S0200000_16((AbstractC2274651Dts) aLambdaS94S0400000_16.l1, liveShootModeComponent, 69));
        ((FeatureDSLComponentBuilder) aLambdaS94S0400000_16.l3).afterInit(liveShootModeComponent, jUptimeMillis);
        return liveShootModeComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS94S0400000_16.l1;
        CameraShootMode cameraShootMode = (CameraShootMode) aLambdaS94S0400000_16.l2;
        PhotoShootModeComponent photoShootModeComponent = new PhotoShootModeComponent(it, abstractC2274651Dts, cameraShootMode, new ALambdaS953S0100000_16(cameraShootMode, 48));
        ((FeatureDSLComponentBuilder) aLambdaS94S0400000_16.l3).afterInit(photoShootModeComponent, jUptimeMillis);
        return photoShootModeComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        SplitShootModeComponent splitShootModeComponent = new SplitShootModeComponent(it, (CameraShootMode) aLambdaS94S0400000_16.l1, AFLambdaS429S0000000_16.get$arr$(22));
        ((C685950Qog) aLambdaS94S0400000_16.l2).LIZIZ = new ALambdaS847S0100000_16(splitShootModeComponent, 655);
        ((FeatureDSLComponentBuilder) aLambdaS94S0400000_16.l3).afterInit(splitShootModeComponent, jUptimeMillis);
        return splitShootModeComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        CameraShootMode cameraShootMode = (CameraShootMode) aLambdaS94S0400000_16.l2;
        InspireShootModeComponent inspireShootModeComponent = new InspireShootModeComponent(it, (AbstractC2274651Dts) aLambdaS94S0400000_16.l1, cameraShootMode, new ALambdaS953S0100000_16(cameraShootMode, 50));
        ((FeatureDSLComponentBuilder) aLambdaS94S0400000_16.l3).afterInit(inspireShootModeComponent, jUptimeMillis);
        return inspireShootModeComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        CameraShootMode cameraShootMode = (CameraShootMode) aLambdaS94S0400000_16.l2;
        CreationAlbumShootModeComponent creationAlbumShootModeComponent = new CreationAlbumShootModeComponent(it, (AbstractC2274651Dts) aLambdaS94S0400000_16.l1, cameraShootMode, new ALambdaS953S0100000_16(cameraShootMode, 51));
        ((FeatureDSLComponentBuilder) aLambdaS94S0400000_16.l3).afterInit(creationAlbumShootModeComponent, jUptimeMillis);
        return creationAlbumShootModeComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        CameraShootMode cameraShootMode = (CameraShootMode) aLambdaS94S0400000_16.l2;
        ThemeShootModeComponent themeShootModeComponent = new ThemeShootModeComponent(it, (AbstractC2274651Dts) aLambdaS94S0400000_16.l1, cameraShootMode, new ALambdaS953S0100000_16(cameraShootMode, 52));
        ((FeatureDSLComponentBuilder) aLambdaS94S0400000_16.l3).afterInit(themeShootModeComponent, jUptimeMillis);
        return themeShootModeComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ScanRecordRootComponent scanRecordRootComponent = new ScanRecordRootComponent(it, ((RecordUIRootComponent) aLambdaS94S0400000_16.l2).getContainerGroupScene(), !Intrinsics.areEqual((AbstractC684070Qle) aLambdaS94S0400000_16.l1, C684050Qlc.LIZ));
        ((AlsComponentBuilder) aLambdaS94S0400000_16.l3).getClass();
        scanRecordRootComponent.afterInit$als_release(jUptimeMillis);
        return scanRecordRootComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        CameraShootMode cameraShootMode = (CameraShootMode) aLambdaS94S0400000_16.l2;
        SocialTextShootModeComponent socialTextShootModeComponent = new SocialTextShootModeComponent(it, (AbstractC2274651Dts) aLambdaS94S0400000_16.l1, cameraShootMode, new ALambdaS953S0100000_16(cameraShootMode, 56));
        ((AlsComponentBuilder) aLambdaS94S0400000_16.l3).getClass();
        socialTextShootModeComponent.afterInit$als_release(jUptimeMillis);
        return socialTextShootModeComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        TeenRecordScene teenRecordScene = (TeenRecordScene) aLambdaS94S0400000_16.l2;
        TeenRecordUIRootComponent teenRecordUIRootComponent = new TeenRecordUIRootComponent(it, teenRecordScene, (ShortVideoContext) aLambdaS94S0400000_16.l1, teenRecordScene.c.getExtras());
        ((AlsComponentBuilder) aLambdaS94S0400000_16.l3).getClass();
        teenRecordUIRootComponent.afterInit$als_release(jUptimeMillis);
        return teenRecordUIRootComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AwemeStickerPanelUiComponent awemeStickerPanelUiComponentLIZIZ = RecordStickerDependenciesKt.LIZIZ(it, (AbstractC2274651Dts) aLambdaS94S0400000_16.l1, false, new ALambdaS489S0200000_16(it, (ShortVideoContext) aLambdaS94S0400000_16.l2, 313));
        ((FeatureDSLComponentBuilder) aLambdaS94S0400000_16.l3).afterInit(awemeStickerPanelUiComponentLIZIZ, jUptimeMillis);
        return awemeStickerPanelUiComponentLIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        final ArrayList list = (ArrayList) obj;
        Intrinsics.checkNotNullParameter(list, "list");
        final ArrayList arrayList = new ArrayList();
        final VideoPublishEditModel videoPublishEditModelLIZ = C428320Gk7.LIZ();
        if (videoPublishEditModelLIZ != null) {
            final ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS94S0400000_16.l2;
            final ArrayList arrayList2 = (ArrayList) aLambdaS94S0400000_16.l1;
            Task taskCallInBackground = Task.callInBackground(new Callable() { // from class: X.0Rkb
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    ArrayList<MediaModel> arrayList3 = list;
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                    Iterator<MediaModel> it = arrayList3.iterator();
                    while (it.hasNext()) {
                        arrayList4.add(it.next().getFileLocalUriPath());
                    }
                    String str = shortVideoContext.F;
                    Intrinsics.checkNotNullExpressionValue(str, "getCreationId(...)");
                    ArrayList<String> medias = C0SZV.LIZ(arrayList4, str, arrayList, arrayList2, videoPublishEditModelLIZ);
                    ShortVideoContext shortVideoContext2 = shortVideoContext;
                    VideoPublishEditModel model = videoPublishEditModelLIZ;
                    ArrayList<Triple<String, String, String>> arrayList5 = arrayList;
                    final String str2 = shortVideoContext2.F;
                    Intrinsics.checkNotNullExpressionValue(str2, "getCreationId(...)");
                    Intrinsics.checkNotNullParameter(medias, "medias");
                    Intrinsics.checkNotNullParameter(model, "model");
                    List<ImageEditBean> imageAlbumItems = model.getImageAlbumData().getImageAlbumItems();
                    ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageAlbumItems, 10));
                    Iterator<T> it2 = imageAlbumItems.iterator();
                    while (it2.hasNext()) {
                        arrayList6.add(((ImageEditBean) it2.next()).getOriginalImageInfo().getOriginPath());
                    }
                    final List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList6);
                    int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(2, RangesKt___RangesKt.coerceAtMost(Runtime.getRuntime().availableProcessors() - 1, 6)) * 2;
                    ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
                    builderNewBuilder.nThread(iCoerceAtLeast);
                    ExecutorService executorServiceCreateExecutor = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
                    final C0SDN c0sdnLJJLI = C2268221DjV.LIZ().LJJLI();
                    System.currentTimeMillis();
                    Iterator<String> it3 = medias.iterator();
                    final int i = 0;
                    while (it3.hasNext()) {
                        String next = it3.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        final String str3 = next;
                        if (i < 3) {
                            if (!mutableList.contains(str3)) {
                                c0sdnLJJLI.LIZ(i, str2, str3);
                            }
                        } else {
                            executorServiceCreateExecutor.submit(new Runnable() { // from class: X.0Rkc
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (!mutableList.contains(str3)) {
                                        c0sdnLJJLI.LIZ(i, str2, str3);
                                    }
                                }
                            });
                        }
                        i = i2;
                    }
                    executorServiceCreateExecutor.shutdown();
                    Intrinsics.checkNotNull(model);
                    C0SZV.LIZIZ(model, arrayList5);
                    return medias;
                }
            });
            final C683040Qjz c683040Qjz = (C683040Qjz) aLambdaS94S0400000_16.l3;
            final Intent intent = (Intent) aLambdaS94S0400000_16.l0;
            taskCallInBackground.continueWith(new Continuation() { // from class: X.0Qk0
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    c683040Qjz.getClass();
                    C428320Gk7.LIZ = videoPublishEditModelLIZ;
                    C2268221DjV.LIZ().LJJLI().LJIILLIIL(c683040Qjz.a, intent);
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        PackComposer pack = (PackComposer) obj;
        Intrinsics.checkNotNullParameter(pack, "$this$pack");
        pack.clip(new ALambdaS94S0400000_16((C0R9E) aLambdaS94S0400000_16.l1, (C0RJY) aLambdaS94S0400000_16.l2, (VideoFileInfo) aLambdaS94S0400000_16.l0, (ShortVideoContext) aLambdaS94S0400000_16.l3, 5));
        pack.setType(InfiniPackMode.SINGLE_IMAGE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        InfiniComposerShootPhotoBuilder goInfiniEditActivity = (InfiniComposerShootPhotoBuilder) obj;
        Intrinsics.checkNotNullParameter(goInfiniEditActivity, "$this$goInfiniEditActivity");
        goInfiniEditActivity.LJFF(CollectionsKt__CollectionsKt.mutableListOf((C0R9E) aLambdaS94S0400000_16.l1), (Intent) aLambdaS94S0400000_16.l0, (ShortVideoContext) aLambdaS94S0400000_16.l3, (C0RJY) aLambdaS94S0400000_16.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        boolean z;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AVPerformance.a.step("av_video_infini_edit_first_frame", "Entrance_build_data");
        ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS94S0400000_16.l2;
        Intent intent = (Intent) aLambdaS94S0400000_16.l0;
        Parcelable parcelableLJI = C701330RWe.LJI(shortVideoContext);
        if (parcelableLJI == null) {
            if (intent != null) {
                parcelableLJI = intent.getParcelableExtra("extra_ai_creation_model");
            } else {
                parcelableLJI = null;
            }
        }
        if (parcelableLJI != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && ((List) aLambdaS94S0400000_16.l1).size() > 1) {
            List list = (List) aLambdaS94S0400000_16.l1;
            Object first = it.getFirst();
            Intrinsics.checkNotNullExpressionValue(first, "<get-first>(...)");
            list.add(CollectionsKt___CollectionsKt.first((List) first));
        } else {
            List list2 = (List) aLambdaS94S0400000_16.l1;
            Object first2 = it.getFirst();
            Intrinsics.checkNotNullExpressionValue(first2, "<get-first>(...)");
            list2.addAll((Collection) first2);
        }
        return ((InfiniChosenResultImpl) aLambdaS94S0400000_16.l3).LJ((List) aLambdaS94S0400000_16.l1, (Audio) it.getSecond(), null, false, (Intent) aLambdaS94S0400000_16.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        List<String> allowList;
        CameraComposer camera;
        ToolsBar toolsBar;
        CameraComposer camera2;
        ToolsBar toolsBar2;
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        OptimizedRecordToolbarCreator optimizedRecordToolbarCreator = new OptimizedRecordToolbarCreator();
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS94S0400000_16.l1;
        Creation creation = ((ShortVideoContext) aLambdaS94S0400000_16.l2).U6;
        List<String> blockList = null;
        if (creation != null && (camera2 = creation.getCamera()) != null && (toolsBar2 = camera2.getToolsBar()) != null) {
            allowList = toolsBar2.getAllowList();
        } else {
            allowList = null;
        }
        Creation creation2 = ((ShortVideoContext) aLambdaS94S0400000_16.l2).U6;
        if (creation2 != null && (camera = creation2.getCamera()) != null && (toolsBar = camera.getToolsBar()) != null) {
            blockList = toolsBar.getBlockList();
        }
        OptimizedRecordToolbarComponent optimizedRecordToolbarComponentLIZLLL = optimizedRecordToolbarCreator.LIZLLL(abstractC2274651Dts, it, allowList, blockList);
        ((FeatureDSLComponentBuilder) aLambdaS94S0400000_16.l3).afterInit(optimizedRecordToolbarComponentLIZLLL, jUptimeMillis);
        return optimizedRecordToolbarComponentLIZLLL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ShortVideoContext shortVideoContext = ((AIGCCameraActivity) aLambdaS94S0400000_16.l2).j;
        ShortVideoContext shortVideoContext2 = null;
        if (shortVideoContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
            shortVideoContext = null;
        }
        CameraComponentModel cameraComponentModel = shortVideoContext.b;
        C0RBC c0rbc = (C0RBC) aLambdaS94S0400000_16.l1;
        ShortVideoContext shortVideoContext3 = ((AIGCCameraActivity) aLambdaS94S0400000_16.l2).j;
        if (shortVideoContext3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
        } else {
            shortVideoContext2 = shortVideoContext3;
        }
        C703670RcA c703670RcA = new C703670RcA(it, cameraComponentModel, c0rbc, shortVideoContext2.F, false, false, false, new C0RSJ((C0RBC) aLambdaS94S0400000_16.l1), false, false, AFLambdaS314S0000000_16.get$arr$(435));
        c703670RcA.T1 = true;
        c703670RcA.V1 = true;
        c703670RcA.b2 = true;
        ((AlsComponentBuilder) aLambdaS94S0400000_16.l3).getClass();
        c703670RcA.afterInit$als_release(jUptimeMillis);
        return c703670RcA;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        EventMapBuilder eventMapBuilderLJIIZILJ;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ShortVideoContext shortVideoContext = ((CKRecordBeautyMobImpl) aLambdaS94S0400000_16.l3).LIZ;
        Map<? extends String, ? extends String> mapBuilder = null;
        if (shortVideoContext != null && (eventMapBuilderLJIIZILJ = CKRecordBeautyMobImpl.LJIIZILJ(shortVideoContext, (C1391640mD1) aLambdaS94S0400000_16.l0, null, (C1391680mD5) aLambdaS94S0400000_16.l1)) != null) {
            mapBuilder = eventMapBuilderLJIIZILJ.builder();
        }
        creativeMobEvent.appendParam(mapBuilder);
        creativeMobEvent.appendParam("tab_name", ((C1391680mD5) aLambdaS94S0400000_16.l2).LIZ.LIZ);
        creativeMobEvent.appendParam("has_more_choice", !((C1391640mD1) aLambdaS94S0400000_16.l0).LIZJ.isEmpty() ? 1 : 0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$23(kotlin.jvm.internal.ALambdaS94S0400000_16 r2, java.lang.Object r3) {
        /*
            android.animation.Animator r3 = (android.animation.Animator) r3
            java.lang.Object r0 = r2.l1
            com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService r0 = (com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService) r0
            com.ss.android.ugc.asve.recorder.camera.ICameraController r0 = r0.getCameraController()
            com.ss.android.vesdk.VECameraCapture r0 = r0.LLJJI()
            com.ss.android.vesdk.VECameraSettings r0 = r0.a
            if (r0 == 0) goto L5b
            boolean r0 = com.ss.android.ugc.aweme.property.ToolsRecordFixSocialCameraChangePreview.LIZ()
            if (r0 == 0) goto L6f
            java.lang.Object r0 = r2.l0
            com.bytedance.creativex.camerakit.camera.session.event.SessionContextChangeEvent r0 = (com.bytedance.creativex.camerakit.camera.session.event.SessionContextChangeEvent) r0
            X.0R9r r0 = (X.C695480R9r) r0
            boolean r0 = r0.LIZJ
            if (r0 == 0) goto L6f
            java.lang.Object r0 = r2.l3
            com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2 r0 = (com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2) r0
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r1 = r0.getShortVideoContext()
            java.lang.Object r0 = r2.l3
            com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2 r0 = (com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2) r0
            X.0QrC r0 = r0.X0()
            if (r0 == 0) goto L6d
            com.ss.android.ugc.aweme.shootmode.CameraShootMode r0 = r0.d2()
            if (r0 == 0) goto L6d
            java.lang.String r0 = r0.getUiTag()
        L3e:
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2.i1(r1, r0)
            if (r0 == 0) goto L6f
            java.lang.Object r0 = r2.l3
            com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2 r0 = (com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2) r0
            boolean r0 = r0.Z0()
            if (r0 == 0) goto L6f
            java.lang.Object r1 = r2.l3
            com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2 r1 = (com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2) r1
            java.lang.Object r0 = r2.l0
            com.bytedance.creativex.camerakit.camera.session.event.SessionContextChangeEvent r0 = (com.bytedance.creativex.camerakit.camera.session.event.SessionContextChangeEvent) r0
            X.0R9r r0 = (X.C695480R9r) r0
            r1.c1(r0)
        L5b:
            java.lang.Object r1 = r2.l2
            com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey r1 = (com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey) r1
            if (r1 == 0) goto L6a
            java.lang.Object r0 = r2.l3
            com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2 r0 = (com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2) r0
            X.0R5y<com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey> r0 = r0.u
            r0.LJI(r1)
        L6a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L6d:
            r0 = 0
            goto L3e
        L6f:
            java.lang.Object r0 = r2.l1
            com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService r0 = (com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService) r0
            com.ss.android.ugc.asve.recorder.camera.ICameraController r0 = r0.getCameraController()
            r0.LLJJLIIIJLLLLLLLZ()
            goto L5b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS94S0400000_16.invoke$23(kotlin.jvm.internal.ALambdaS94S0400000_16, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        ScanResult scanResult;
        ArrayList arrayList;
        List list = (List) obj;
        if (list != null && (scanResult = (ScanResult) CollectionsKt___CollectionsKt.firstOrNull(list)) != null) {
            CommonScanChosenResultImpl commonScanChosenResultImpl = (CommonScanChosenResultImpl) aLambdaS94S0400000_16.l3;
            C684050Qlc.LIZ.getClass();
            C684050Qlc.LIZJ = "scan_album";
            EventBus eventBus = EventBus.getDefault();
            ArrayList arrayList2 = new ArrayList();
            if (!(scanResult instanceof QRCodeItem)) {
                scanResult = null;
            }
            if (scanResult == null || (arrayList = CollectionsKt__CollectionsKt.arrayListOf(scanResult)) == null) {
                arrayList = new ArrayList();
            }
            eventBus.post(new Pair(new ScanResultModel(arrayList2, arrayList, null, null, System.currentTimeMillis()), Boolean.TRUE));
            commonScanChosenResultImpl.h = false;
        } else {
            CommonScanChosenResultImpl.LJ((CommonScanChosenResultImpl) aLambdaS94S0400000_16.l3, (ShortVideoContext) aLambdaS94S0400000_16.l2, (Ref.ObjectRef) aLambdaS94S0400000_16.l0, (MediaModel) aLambdaS94S0400000_16.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        AlsComponentBuilder attach = (AlsComponentBuilder) obj;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        InterfaceC689670Qug interfaceC689670Qug = (InterfaceC689670Qug) aLambdaS94S0400000_16.l2;
        C689640Qud c689640Qud = (C689640Qud) aLambdaS94S0400000_16.l3;
        interfaceC689670Qug.LIZJ(attach, c689640Qud, c689640Qud.getShortVideoContext(), ((C689640Qud) aLambdaS94S0400000_16.l3).h);
        ((Ref.LongRef) aLambdaS94S0400000_16.l1).element = System.currentTimeMillis();
        InterfaceC689670Qug interfaceC689670Qug2 = (InterfaceC689670Qug) aLambdaS94S0400000_16.l2;
        C689640Qud c689640Qud2 = (C689640Qud) aLambdaS94S0400000_16.l3;
        ShortVideoContext shortVideoContext = c689640Qud2.getShortVideoContext();
        C689640Qud c689640Qud3 = (C689640Qud) aLambdaS94S0400000_16.l3;
        interfaceC689670Qug2.LIZIZ(attach, c689640Qud2, shortVideoContext, c689640Qud3.b, c689640Qud3.h);
        ((Ref.LongRef) aLambdaS94S0400000_16.l0).element = System.currentTimeMillis();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ShortVideoContext shortVideoContext = ((ECommerceIMRecordActivity) aLambdaS94S0400000_16.l2).j;
        ShortVideoContext shortVideoContext2 = null;
        if (shortVideoContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
            shortVideoContext = null;
        }
        CameraComponentModel cameraComponentModel = shortVideoContext.b;
        C0RBA c0rba = (C0RBA) aLambdaS94S0400000_16.l1;
        ShortVideoContext shortVideoContext3 = ((ECommerceIMRecordActivity) aLambdaS94S0400000_16.l2).j;
        if (shortVideoContext3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
        } else {
            shortVideoContext2 = shortVideoContext3;
        }
        C703670RcA c703670RcA = new C703670RcA(it, cameraComponentModel, c0rba, shortVideoContext2.F, false, true, false, new C0RSJ((C0RBA) aLambdaS94S0400000_16.l1), false, false, AFLambdaS314S0000000_16.get$arr$(171));
        ((AlsComponentBuilder) aLambdaS94S0400000_16.l3).getClass();
        c703670RcA.afterInit$als_release(jUptimeMillis);
        return c703670RcA;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS94S0400000_16.l2;
        C703670RcA c703670RcA = new C703670RcA(it, shortVideoContext.b, (C0RB6) aLambdaS94S0400000_16.l1, shortVideoContext.F, true, true, true, new C0RSJ((C0RB6) aLambdaS94S0400000_16.l1), false, false, AFLambdaS314S0000000_16.get$arr$(740));
        c703670RcA.T1 = true;
        c703670RcA.V1 = true;
        c703670RcA.b2 = true;
        ((AlsComponentBuilder) aLambdaS94S0400000_16.l3).getClass();
        c703670RcA.afterInit$als_release(jUptimeMillis);
        return c703670RcA;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        final ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS94S0400000_16.l2;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "return TeenBottomTabIntegrationServiceImpl");
        C686060Qor c686060Qor = new C686060Qor(it) { // from class: X.0Qoq
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "diContainer");
            }

            @Override // X.C686060Qor
            public final List<InterfaceC687330Qqu> LIZ(ObjectContainer diContainer) {
                boolean z;
                Intrinsics.checkNotNullParameter(diContainer, "diContainer");
                ArrayList arrayList = new ArrayList();
                ShortVideoContext shortVideoContext2 = null;
                Object objLJII = diContainer.LJII(null, ShortVideoContext.class);
                Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
                ShortVideoContext shortVideoContext3 = (ShortVideoContext) objLJII;
                Intrinsics.checkNotNullParameter(shortVideoContext3, "<set-?>");
                this.b = shortVideoContext3;
                arrayList.add(new SplitShootBottomTabModule(diContainer));
                String strLIZ = C686070Qos.LIZ();
                String strLIZJ = C739390Ssg.LIZJ(TabConfig.RECORD_QUICK.getTagResId());
                String strLJLLILLLL = ShortVideoContext.LJLLILLLL(15);
                Intrinsics.checkNotNullExpressionValue(strLJLLILLLL, "shootMode(...)");
                ShortVideoContext shortVideoContext4 = this.b;
                if (shortVideoContext4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                    shortVideoContext4 = null;
                }
                boolean z2 = false;
                if (13 == shortVideoContext4.P5) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new QuickShootBottomTabModule(strLIZ, strLIZJ, strLJLLILLLL, !z, diContainer));
                ShortVideoContext shortVideoContext5 = this.b;
                if (shortVideoContext5 != null) {
                    shortVideoContext2 = shortVideoContext5;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                }
                if (13 == shortVideoContext2.P5) {
                    z2 = true;
                }
                arrayList.add(new TeenSmartScanBottomTab(diContainer, z2));
                return arrayList;
            }
        };
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS94S0400000_16.l1;
        C2268221DjV.LIZ().LJJIII().LIZ().LIZ();
        C686270QpC c686270QpC = C686270QpC.LIZ;
        List<InterfaceC687330Qqu> listLIZ = c686060Qor.LIZ(it);
        Intrinsics.checkNotNull(listLIZ, "null cannot be cast to non-null type kotlin.collections.MutableList<com.ss.android.ugc.gamora.recorder.bottom.BottomTab>");
        List listAsMutableList = TypeIntrinsics.asMutableList(listLIZ);
        ((ShortVideoContext) aLambdaS94S0400000_16.l2).getEditReportModel().getShootWay();
        c686270QpC.LIZ(listAsMutableList, it);
        StoryBaseRecordBottomTabComponent storyBaseRecordBottomTabComponent = new StoryBaseRecordBottomTabComponent(abstractC2274651Dts, it, listAsMutableList);
        ((FeatureDSLComponentBuilder) aLambdaS94S0400000_16.l3).afterInit(storyBaseRecordBottomTabComponent, jUptimeMillis);
        return storyBaseRecordBottomTabComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        UnifyEditorPanelRootComponent unifyEditorPanelRootComponent = new UnifyEditorPanelRootComponent(it, (AbstractC2274651Dts) aLambdaS94S0400000_16.l1);
        UnifyEditorRootComponent unifyEditorRootComponent = (UnifyEditorRootComponent) aLambdaS94S0400000_16.l2;
        unifyEditorRootComponent.T = unifyEditorPanelRootComponent;
        unifyEditorPanelRootComponent.f.observe(unifyEditorRootComponent, new C09BQ(new ALambdaS900S0100000_16(unifyEditorRootComponent, 1145)));
        UnifyEditorPanelRootComponent unifyEditorPanelRootComponent2 = ((UnifyEditorRootComponent) aLambdaS94S0400000_16.l2).T;
        if (unifyEditorPanelRootComponent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelApi");
            unifyEditorPanelRootComponent2 = null;
        }
        C694510R5y<C767990Txi> c694510R5y = unifyEditorPanelRootComponent2.g;
        UnifyEditorRootComponent unifyEditorRootComponent2 = (UnifyEditorRootComponent) aLambdaS94S0400000_16.l2;
        c694510R5y.observe(unifyEditorRootComponent2, new AObjectS286S0100000_16(unifyEditorRootComponent2, 575));
        ((AlsComponentBuilder) aLambdaS94S0400000_16.l3).getClass();
        unifyEditorPanelRootComponent.afterInit$als_release(jUptimeMillis);
        return unifyEditorPanelRootComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        View viewFindViewById = ((AbstractC2274651Dts) aLambdaS94S0400000_16.l1).findViewById(R.id._3s4_res_0x7f0ac15f);
        ViewGroup.LayoutParams layoutParams = null;
        if (viewFindViewById != null) {
            layoutParams = viewFindViewById.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = C706770RhA.LJIILIIL(C2274291DtI.LJ((UnifyEditorRootComponent) aLambdaS94S0400000_16.l2)) + ((int) UIUtils.dip2Px(7.0f));
        }
        UnifyEditorTopNavigationComponent unifyEditorTopNavigationComponent = new UnifyEditorTopNavigationComponent(it, (AbstractC2274651Dts) aLambdaS94S0400000_16.l1);
        ((AlsComponentBuilder) aLambdaS94S0400000_16.l3).getClass();
        unifyEditorTopNavigationComponent.afterInit$als_release(jUptimeMillis);
        return unifyEditorTopNavigationComponent;
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [X.0Rci] */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0RdM] */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.0Rcm] */
    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        final ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        DynamicVideoRecordActivity dynamicVideoRecordActivity = (DynamicVideoRecordActivity) aLambdaS94S0400000_16.l2;
        final DynamicRecordContext dynamicRecordContext = dynamicVideoRecordActivity.p;
        final CameraComponentModel cameraComponentModel = (CameraComponentModel) aLambdaS94S0400000_16.l1;
        final ALambdaS896S0100000_12 aLambdaS896S0100000_12 = new ALambdaS896S0100000_12(dynamicVideoRecordActivity, BuildConfig.VERSION_CODE);
        Intrinsics.checkNotNullParameter(dynamicRecordContext, "dynamicRecordContext");
        Intrinsics.checkNotNullParameter(cameraComponentModel, "cameraComponentModel");
        final ?? r8 = new InterfaceC704450RdQ() { // from class: X.0RdM
            @Override // X.InterfaceC704450RdQ
            public final int getVideoHeight() {
                return OpenOptimizeTakePhotoMaxH.OPTION_H;
            }

            @Override // X.InterfaceC704450RdQ
            public final int getVideoWidth() {
                return OpenOptimizeTakePhotoMaxW.OPTION_W;
            }

            @Override // X.InterfaceC704450RdQ
            public final void LIZ() {
                C696210RCm c696210RCm = C696210RCm.LIZ;
            }
        };
        final ?? r9 = new InterfaceC704870Re6() { // from class: X.0Rcm
            @Override // X.InterfaceC704870Re6
            public final void LIZ(AppCompatActivity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                AlertDialog.Builder builder = new AlertDialog.Builder(activity);
                builder.setTitle(R.string.__res_0x7f110f69);
                builder.setMessage(R.string.__res_0x7f110f68);
                builder.setNegativeButton(R.string.__res_0x7f110cca, new ACListenerS540S0100000_12(activity, 44));
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShowX(builder), new ADListenerS705S0100000_16(activity, 5));
            }
        };
        final ?? r10 = new Consumer() { // from class: X.0Rci
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj2) {
                CameraLogicComponentConfigure cameraLogicComponentConfigure = (CameraLogicComponentConfigure) obj2;
                cameraLogicComponentConfigure.LIZLLL = 1;
                cameraLogicComponentConfigure.LIZ.LIZIZ = new ALambdaS900S0100000_16(cameraComponentModel, 1180);
                cameraLogicComponentConfigure.LJIJ = "extract_shot";
                Function1<CameraLogicComponentConfigure, Unit> function1 = aLambdaS896S0100000_12;
                Intrinsics.checkNotNull(cameraLogicComponentConfigure);
                function1.invoke(cameraLogicComponentConfigure);
            }
        };
        C703880RcV<InterfaceC687550QrG> c703880RcV = new C703880RcV<InterfaceC687550QrG>(it, cameraComponentModel, r8, r9, r10) { // from class: X.0Rcc
            @Override // X.C703870RcU, com.bytedance.als.LogicComponent
            public final void onDestroy() {
                super.onDestroy();
                VESDK.enableRefactorRecorder(false);
            }

            @Override // X.C703880RcV, X.C703870RcU, com.bytedance.als.LogicComponent
            public final void onResume() {
                super.onResume();
                RecordTaskManager.LIZJ(RecordStatus.RECORD_ON_RESUME);
            }

            @Override // X.C703870RcU
            public final void O0(EGLContext eGLContext, int i, int i2, int i3, int i4, long j) {
                DynamicRecordContext dynamicRecordContext2 = dynamicRecordContext;
                PerformanceHelper.LIZ(dynamicRecordContext2.d, dynamicRecordContext2.f13796m, dynamicRecordContext2.n);
                super.O0(eGLContext, i, i2, i3, i4, j);
                RecordTaskManager.LIZJ(RecordStatus.RECORD_ON_FIRST_FRAME);
            }
        };
        ((AlsComponentBuilder) aLambdaS94S0400000_16.l3).getClass();
        c703880RcV.afterInit$als_release(jUptimeMillis);
        return c703880RcV;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(((EditEffectPanelPerfMonitor) aLambdaS94S0400000_16.l3).LIZJ((Effect) aLambdaS94S0400000_16.l0, (C1877020ypt) aLambdaS94S0400000_16.l2).builder());
        creativeMobEvent.appendParam(((EditEffectPanelPerfMonitor) aLambdaS94S0400000_16.l3).LIZLLL((Effect) aLambdaS94S0400000_16.l0, (C1877020ypt) aLambdaS94S0400000_16.l2, null, null, null).builder());
        Map<? extends String, ? extends String> map = (Map) aLambdaS94S0400000_16.l1;
        if (map != null) {
            creativeMobEvent.appendParam(map);
        }
        ((EditEffectPanelPerfMonitor) aLambdaS94S0400000_16.l3).LIZ(creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ShortVideoContext shortVideoContext = ((PoiRecordActivity) aLambdaS94S0400000_16.l2).j;
        ShortVideoContext shortVideoContext2 = null;
        if (shortVideoContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
            shortVideoContext = null;
        }
        CameraComponentModel cameraComponentModel = shortVideoContext.b;
        C0RBB c0rbb = (C0RBB) aLambdaS94S0400000_16.l1;
        ShortVideoContext shortVideoContext3 = ((PoiRecordActivity) aLambdaS94S0400000_16.l2).j;
        if (shortVideoContext3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
        } else {
            shortVideoContext2 = shortVideoContext3;
        }
        C703670RcA c703670RcA = new C703670RcA(it, cameraComponentModel, c0rbb, shortVideoContext2.F, true, true, false, new C0RSJ((C0RBB) aLambdaS94S0400000_16.l1), false, false, AFLambdaS314S0000000_16.get$arr$(264));
        c703670RcA.T1 = true;
        c703670RcA.V1 = true;
        c703670RcA.b2 = true;
        ((AlsComponentBuilder) aLambdaS94S0400000_16.l3).getClass();
        c703670RcA.afterInit$als_release(jUptimeMillis);
        return c703670RcA;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        String str;
        AigcMedia aigcMedia;
        AICreationComposer aiCreationComposer = (AICreationComposer) obj;
        Intrinsics.checkNotNullParameter(aiCreationComposer, "$this$aiCreationComposer");
        aiCreationComposer.setAiCreationModel((AICreationModel) aLambdaS94S0400000_16.l1);
        ((AICreationModel) aLambdaS94S0400000_16.l1).setAigcInputResource(null);
        if ((!((List) aLambdaS94S0400000_16.l2).isEmpty()) && ((List) aLambdaS94S0400000_16.l2).size() > 1) {
            AICreationModel aICreationModel = (AICreationModel) aLambdaS94S0400000_16.l1;
            List list = (List) aLambdaS94S0400000_16.l2;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                String str2 = "image";
                if (obj2 instanceof C1879630yu6) {
                    C1879630yu6 c1879630yu6 = (C1879630yu6) obj2;
                    if (!c1879630yu6.LJI().LJFF) {
                        str2 = UGCMonitor.TYPE_VIDEO;
                    }
                    String string = c1879630yu6.LJI().LIZ;
                    if (string == null) {
                        string = c1879630yu6.LIZ.toString();
                    }
                    aigcMedia = new AigcMedia(str2, string, null, null, null, null, null);
                } else if (obj2 instanceof MyMediaModel) {
                    MyMediaModel myMediaModel = (MyMediaModel) obj2;
                    if (myMediaModel.getType() != 1) {
                        str2 = UGCMonitor.TYPE_VIDEO;
                    }
                    aigcMedia = new AigcMedia(str2, AlbumExtensionKt.LJIIIZ(myMediaModel), null, null, null, null, null);
                }
                arrayList.add(aigcMedia);
            }
            aICreationModel.setAigcInputResource(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
        }
        if ((((Boolean) AICreationFixEditSaveDraftRechoose.LIZ.getValue()).booleanValue() && !AICreationFixEditSaveDraftRechooseNew.LIZ()) || (str = ((ShortVideoContext) aLambdaS94S0400000_16.l3).F) == null || str.length() == 0) {
            ((ShortVideoContext) aLambdaS94S0400000_16.l3).LJJJJZI(UUID.randomUUID().toString());
            Intent intent = (Intent) aLambdaS94S0400000_16.l0;
            if (intent != null) {
                intent.putExtra("creation_id", ((ShortVideoContext) aLambdaS94S0400000_16.l3).F);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        String defaultTab;
        PoiRecordConfig poiRecordConfig;
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        PoiRecordFactory poiRecordFactory = (PoiRecordFactory) aLambdaS94S0400000_16.l2;
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS94S0400000_16.l1;
        poiRecordFactory.getClass();
        PoiCreation poiCreation = (PoiCreation) it.LJIILIIL(null, PoiCreation.class);
        if (poiCreation == null || (poiRecordConfig = poiCreation.getPoiRecordConfig()) == null || (defaultTab = poiRecordConfig.getDefaultTab()) == null || !(!StringsKt__StringsKt.isBlank(defaultTab))) {
            defaultTab = "images";
        }
        ArrayList arrayList = new ArrayList();
        String string = C2317371Fga.LIZ.getString(R.string.__res_0x7f1168f0);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        arrayList.add(new PoiAlbumBottomTabModule(string, C739390Ssg.LIZJ(TabConfig.RECORD_ALBUM.getTagResId()), Intrinsics.areEqual(defaultTab, "images"), it));
        String string2 = C2317371Fga.LIZ.getString(R.string.__res_0x7f1168f1);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        arrayList.add(new PoiPhotoBottomTabModule(string2, C739390Ssg.LIZJ(TabConfig.PHOTO_SHORT.getTagResId()), Intrinsics.areEqual(defaultTab, "shoot"), it));
        PoiRecordBottomTabComponent poiRecordBottomTabComponent = new PoiRecordBottomTabComponent(abstractC2274651Dts, it, arrayList);
        ((FeatureDSLComponentBuilder) aLambdaS94S0400000_16.l3).afterInit(poiRecordBottomTabComponent, jUptimeMillis);
        return poiRecordBottomTabComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        List<String> customDockBarTag;
        C682490Qj6 RecordDockBarSlotComponent = (C682490Qj6) obj;
        Intrinsics.checkNotNullParameter(RecordDockBarSlotComponent, "$this$RecordDockBarSlotComponent");
        RecordDockBarSlotComponent.LIZ(new RecordDockBarEffectSlotItem((AbstractC2274651Dts) aLambdaS94S0400000_16.l1, (ObjectContainer) aLambdaS94S0400000_16.l0));
        RecordDockBarSlotComponent.LIZ(new C681550Qha((AbstractC2274651Dts) aLambdaS94S0400000_16.l1, (ObjectContainer) aLambdaS94S0400000_16.l0));
        RecordDockBarSlotComponent.LIZ(new RecordDockBarUploadSlotItem((ObjectContainer) aLambdaS94S0400000_16.l0, (AbstractC2274651Dts) aLambdaS94S0400000_16.l1, false));
        RecordDockBarSlotComponent.LIZ(new RecordDockBarRecordItemSlotItem((AbstractC2274651Dts) aLambdaS94S0400000_16.l1, (ObjectContainer) aLambdaS94S0400000_16.l0));
        RecordDockBarSlotComponent.LIZ(new RecordDockBarHandsFreeSlotItem((AbstractC2274651Dts) aLambdaS94S0400000_16.l1, (ObjectContainer) aLambdaS94S0400000_16.l0));
        Creation creation = ((ShortVideoContext) aLambdaS94S0400000_16.l2).U6;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (customDockBarTag = pageCamera.getCustomDockBarTag()) != null) {
            SolidRecordPageFactory solidRecordPageFactory = (SolidRecordPageFactory) aLambdaS94S0400000_16.l3;
            AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS94S0400000_16.l1;
            ObjectContainer objectContainer = (ObjectContainer) aLambdaS94S0400000_16.l0;
            List list = (List) solidRecordPageFactory.LIZJ.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                ((InterfaceC682210Qie) obj2).getTag();
                if (customDockBarTag.contains("ImageSearchRecordComponent")) {
                    arrayList.add(obj2);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                RecordDockBarSlotComponent.LIZ(((InterfaceC682210Qie) it.next()).LIZ(objectContainer, abstractC2274651Dts));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (C776220UQf.LIZ()) {
            RouteOutCertDataHelper.INSTANCE.removeNotifiedRouteOutCertId("107843842");
        }
        Map map = null;
        if (ArraysKt___ArraysKt.contains((String[]) aLambdaS94S0400000_16.l2, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") && !it.contains("android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
            ChooseMediaViewModel chooseMediaViewModelXV = ((AVMediaChooseBaseFragment) aLambdaS94S0400000_16.l3).xV();
            if (chooseMediaViewModelXV != null) {
                chooseMediaViewModelXV.y = false;
            }
            Lazy lazy = CreativePermissionMob.LIZ;
            Map map2 = (Map) aLambdaS94S0400000_16.l1;
            if (map2 != null) {
                map = (Map) map2.get("permission_toast_click");
            }
            CreativePermissionMob.LJ("android.permission.READ_EXTERNAL_STORAGE", "4", map);
            ((Function0) aLambdaS94S0400000_16.l0).invoke();
        } else {
            ChooseMediaViewModel chooseMediaViewModelXV2 = ((AVMediaChooseBaseFragment) aLambdaS94S0400000_16.l3).xV();
            if (chooseMediaViewModelXV2 != null) {
                chooseMediaViewModelXV2.y = false;
            }
            Lazy lazy2 = CreativePermissionMob.LIZ;
            Map map3 = (Map) aLambdaS94S0400000_16.l1;
            if (map3 != null) {
                map = (Map) map3.get("permission_toast_click");
            }
            CreativePermissionMob.LJ("storage", "2", map);
            ((AVMediaChooseBaseFragment) aLambdaS94S0400000_16.l3).TV((Function0) aLambdaS94S0400000_16.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [X.0R5W] */
    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        final ShortVideoContext shortVideoContext;
        final C0R5U AwemeRecordControlComponent = (C0R5U) obj;
        Intrinsics.checkNotNullParameter(AwemeRecordControlComponent, "$this$AwemeRecordControlComponent");
        C694350R5i c694350R5i = new InterfaceC694300R5d() { // from class: X.0R5i
            public static final long LIZIZ = C694460R5t.LIZIZ();

            @Override // X.InterfaceC694300R5d
            public final long LIZ(CameraComponentModel context) {
                long jCoerceAtMost;
                Intrinsics.checkNotNullParameter(context, "context");
                if (context.x) {
                    jCoerceAtMost = LIZIZ;
                } else {
                    jCoerceAtMost = 15000;
                }
                AVMusic aVMusic = C701690RXo.LJ().LIZ;
                String str = context.D;
                if (aVMusic != null && str != null && str.length() != 0) {
                    jCoerceAtMost = Math.min(jCoerceAtMost, C695330R9c.LIZ(aVMusic, str));
                }
                BackgroundVideo backgroundVideo = context.u;
                if (backgroundVideo != null) {
                    Long lValueOf = Long.valueOf(backgroundVideo.getMaxDuration());
                    if (lValueOf.longValue() > 0) {
                        jCoerceAtMost = RangesKt___RangesKt.coerceAtMost(jCoerceAtMost, lValueOf.longValue());
                    }
                }
                return jCoerceAtMost - context.i;
            }
        };
        AwemeRecordControlComponent.getClass();
        Intrinsics.checkNotNullParameter(c694350R5i, "<set-?>");
        AwemeRecordControlComponent.LIZ = c694350R5i;
        AwemeRecordControlComponent.LIZIZ = true;
        AwemeRecordControlComponent.LJIIIZ = true;
        AFLambdaS371S0000000_16 aFLambdaS371S0000000_16 = AFLambdaS371S0000000_16.get$arr$(235);
        Intrinsics.checkNotNullParameter(aFLambdaS371S0000000_16, "<set-?>");
        AwemeRecordControlComponent.LJII = aFLambdaS371S0000000_16;
        AwemeRecordControlComponent.LJIIIIZZ = new ALambdaS900S0100000_16((ShortVideoContext) aLambdaS94S0400000_16.l3, 544);
        AwemeRecordControlComponent.LIZJ = new ALambdaS847S0100000_16((ShortVideoContext) aLambdaS94S0400000_16.l3, 555);
        AFLambdaS371S0000000_16 aFLambdaS371S0000000_162 = AFLambdaS371S0000000_16.get$arr$(236);
        Intrinsics.checkNotNullParameter(aFLambdaS371S0000000_162, "<set-?>");
        AwemeRecordControlComponent.LIZLLL = aFLambdaS371S0000000_162;
        final InterfaceC690560Qw7 interfaceC690560Qw7 = (InterfaceC690560Qw7) aLambdaS94S0400000_16.l0;
        AwemeRecordControlComponent.LJ = new ASCameraViewLogDecorator(new InterfaceC694310R5e() { // from class: X.0R5W
            @Override // X.InterfaceC694310R5e
            public final void LIZIZ() {
                AVPerformance.a.start("av_video_stop_record", "stopRecordAsync");
            }

            @Override // X.InterfaceC694310R5e
            public final void LIZ(int i) {
                C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MultiEditlog: stopRecordAsync ret = ");
                sb.append(i);
                sb.append(", really stop Time: ");
                sb.append(interfaceC690560Qw7.l0().getMediaController().LJJIZ());
                C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
                AVPerformance.a.end("av_video_stop_record", "stopRecordAsyncCallback");
            }
        });
        AFLambdaS314S0000000_16 aFLambdaS314S0000000_16 = AFLambdaS314S0000000_16.get$arr$(562);
        Intrinsics.checkNotNullParameter(aFLambdaS314S0000000_16, "<set-?>");
        AwemeRecordControlComponent.LJIIJ = aFLambdaS314S0000000_16;
        AFLambdaS314S0000000_16 aFLambdaS314S0000000_162 = AFLambdaS314S0000000_16.get$arr$(563);
        Intrinsics.checkNotNullParameter(aFLambdaS314S0000000_162, "<set-?>");
        AwemeRecordControlComponent.LJIIJJI = aFLambdaS314S0000000_162;
        final InterfaceC690560Qw7 interfaceC690560Qw72 = (InterfaceC690560Qw7) aLambdaS94S0400000_16.l0;
        final CameraComponentModel cameraComponentModel = ((ShortVideoContext) aLambdaS94S0400000_16.l3).b;
        Intrinsics.checkNotNullExpressionValue(cameraComponentModel, "getCameraComponentModel(...)");
        if (C692310Qyw.LIZ((ShortVideoContext) aLambdaS94S0400000_16.l3)) {
            shortVideoContext = (ShortVideoContext) aLambdaS94S0400000_16.l3;
        } else {
            shortVideoContext = null;
        }
        final ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16((ObjectContainer) aLambdaS94S0400000_16.l2, 556);
        AwemeRecordControlComponent.LJFF = new InterfaceC694210R4u(interfaceC690560Qw72, cameraComponentModel, AwemeRecordControlComponent, shortVideoContext, aLambdaS847S0100000_16) { // from class: X.0R5V
            public final InterfaceC687550QrG LIZ;
            public final CameraComponentModel LIZIZ;
            public final C0R5U LIZJ;
            public final ShortVideoContext LIZLLL;
            public final Function0<C0RHL> LJ;

            /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
            @Override // X.InterfaceC694210R4u
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 306
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0R5V.run():void");
            }

            {
                Intrinsics.checkNotNullParameter(interfaceC690560Qw72, "cameraApiComponent");
                Intrinsics.checkNotNullParameter(cameraComponentModel, "cameraComponentModel");
                Intrinsics.checkNotNullParameter(AwemeRecordControlComponent, "recordControlConfig");
                this.LIZ = interfaceC690560Qw72;
                this.LIZIZ = cameraComponentModel;
                this.LIZJ = AwemeRecordControlComponent;
                this.LIZLLL = shortVideoContext;
                this.LJ = aLambdaS847S0100000_16;
            }
        };
        Function1 function1 = (Function1) aLambdaS94S0400000_16.l1;
        if (function1 != null) {
            function1.invoke(AwemeRecordControlComponent);
        }
        AwemeRecordControlComponent.LJIIL = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        FaceStickerBean currentSticker;
        String id;
        String strRelease;
        C692300Qyv c692300QyvLu;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        C0RHL c0rhl = (C0RHL) aLambdaS94S0400000_16.l3;
        FilterBean filterBean = null;
        if (c0rhl != null) {
            currentSticker = c0rhl.getCurrentSticker();
        } else {
            currentSticker = null;
        }
        C0R23 c0r23 = (C0R23) aLambdaS94S0400000_16.l1;
        if (c0r23 != null && (c692300QyvLu = c0r23.Lu()) != null) {
            filterBean = (FilterBean) c692300QyvLu.getValue();
        }
        if (currentSticker == null) {
            id = "";
        } else {
            id = currentSticker.getId();
        }
        if (filterBean == null) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(filterBean.getId());
            sb.append("");
            strRelease = StringBuilderCache.release(sb);
        }
        creativeMobEvent.appendParam("creation_id", ((ShortVideoContext) aLambdaS94S0400000_16.l2).F);
        creativeMobEvent.appendParam("shoot_way", ((ShortVideoContext) aLambdaS94S0400000_16.l2).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("prop_list", id);
        creativeMobEvent.appendParam("filter_id_list", strRelease);
        creativeMobEvent.appendParam("fps", ((ICaptureSessionProtoService) aLambdaS94S0400000_16.l0).getRecordCallbackRegistry().getFPS());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(BeautyInfoBuriedPoint.LIZLLL(BeautyInfoBuriedPoint.LIZLLL));
        sb2.append("");
        creativeMobEvent.appendParam("beautify_used", StringBuilderCache.release(sb2));
        creativeMobEvent.appendParam("beautify_info", BeautyInfoBuriedPoint.LJFF());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (C776220UQf.LIZ()) {
            RouteOutCertDataHelper.INSTANCE.removeNotifiedRouteOutCertId("107843842");
        }
        Map map = null;
        if (ArraysKt___ArraysKt.contains((String[]) aLambdaS94S0400000_16.l2, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") && !it.contains("android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
            ChooseMediaViewModel chooseMediaViewModelXV = ((AVMediaChooseBaseFragment) aLambdaS94S0400000_16.l3).xV();
            if (chooseMediaViewModelXV != null) {
                chooseMediaViewModelXV.y = false;
            }
            Lazy lazy = CreativePermissionMob.LIZ;
            Map map2 = (Map) aLambdaS94S0400000_16.l1;
            if (map2 != null) {
                map = (Map) map2.get("permission_toast_click");
            }
            CreativePermissionMob.LJ("android.permission.READ_EXTERNAL_STORAGE", "4", map);
            ((Function0) aLambdaS94S0400000_16.l0).invoke();
        } else {
            ChooseMediaViewModel chooseMediaViewModelXV2 = ((AVMediaChooseBaseFragment) aLambdaS94S0400000_16.l3).xV();
            if (chooseMediaViewModelXV2 != null) {
                chooseMediaViewModelXV2.y = false;
            }
            Lazy lazy2 = CreativePermissionMob.LIZ;
            Map map3 = (Map) aLambdaS94S0400000_16.l1;
            if (map3 != null) {
                map = (Map) map3.get("permission_toast_click");
            }
            CreativePermissionMob.LJ("storage", "3", map);
            ((AVMediaChooseBaseFragment) aLambdaS94S0400000_16.l3).TV((Function0) aLambdaS94S0400000_16.l0);
            AVMediaChooseBaseFragment aVMediaChooseBaseFragment = (AVMediaChooseBaseFragment) aLambdaS94S0400000_16.l3;
            C0QM5.LIZJ(aVMediaChooseBaseFragment, aVMediaChooseBaseFragment.wV());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        boolean z;
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C691740Qy1 c691740Qy1 = new C691740Qy1(it, (C684050Qlc) aLambdaS94S0400000_16.l1);
        KeyEventDispatcher.Component activity = ((ScanUIRootComponent) aLambdaS94S0400000_16.l2).getActivity();
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LJIIIZ() && (activity instanceof C0R65) && ((C0R65) activity).LJJJJZI()) {
            z = true;
        } else {
            z = false;
        }
        SingleCreativeCallScope singleCreativeCallScope = new SingleCreativeCallScope(z);
        if (singleCreativeCallScope.getEnable()) {
            singleCreativeCallScope.getCallResult().setValue(Unit.INSTANCE);
        }
        if (!singleCreativeCallScope.getEnable()) {
            CallResult callResult = singleCreativeCallScope.getCallResult();
            InterfaceC2274241DtD interfaceC2274241DtD = ((ScanUIRootComponent) aLambdaS94S0400000_16.l2).a;
            Intrinsics.checkNotNull(interfaceC2274241DtD, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.ui.ActivityCallbackRegisterLogicComponent");
            ((ActivityCallbackRegisterLogicComponent) interfaceC2274241DtD).p = new ALambdaS847S0100000_16(c691740Qy1, 748);
            callResult.setValue(Unit.INSTANCE);
        }
        if (singleCreativeCallScope.getCallResult().getValue() != null) {
            ((AlsComponentBuilder) aLambdaS94S0400000_16.l3).getClass();
            c691740Qy1.afterInit$als_release(jUptimeMillis);
            return c691740Qy1;
        }
        "single_creation , singleCreationRecordEditMerge call value is null !!!".toString();
        throw new IllegalStateException("single_creation , singleCreationRecordEditMerge call value is null !!!");
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        String effect_id;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", System.currentTimeMillis() - ((Intent) aLambdaS94S0400000_16.l2).getLongExtra("extra_start_record_time", 0L));
        creativeMobEvent.appendParam("status", 1);
        Effect effect = (Effect) aLambdaS94S0400000_16.l1;
        if (effect != null) {
            effect_id = effect.getEffect_id();
        } else {
            effect_id = null;
        }
        creativeMobEvent.appendParam("prop_Id", effect_id);
        creativeMobEvent.appendParam("shoot_way", ((ShortVideoContext) aLambdaS94S0400000_16.l3).getEditReportModel().getShootWay());
        ExceptionResult exceptionResult = (ExceptionResult) aLambdaS94S0400000_16.l0;
        if (exceptionResult != null) {
            creativeMobEvent.appendParam("error_code", exceptionResult.getErrorCode());
            String msg = exceptionResult.getMsg();
            if (msg == null) {
                msg = "default error msg";
            }
            creativeMobEvent.appendParam("error_msg", msg);
        }
        if (StringsKt__StringsJVMKt.equals$default(((ShortVideoContext) aLambdaS94S0400000_16.l3).getEditReportModel().getShootWay(), "direct_shoot", false, 2, null)) {
            creativeMobEvent.appendParam("type", "plus");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        Intrinsics.checkNotNullExpressionValue(data.LIZLLL(C0GDR.class, null, new AbstractC716790RxK<C0GDR>() { // from class: X.0GWA
            @Override // X.AbstractC716790RxK
            public final C0GDR LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                Application applicationLIZIZ = C2268221DjV.LIZIZ();
                Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
                return EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        final XmojiFaceRecordActivity xmojiFaceRecordActivity = (XmojiFaceRecordActivity) aLambdaS94S0400000_16.l3;
        Intrinsics.checkNotNullExpressionValue(data.LIZLLL(ShortVideoContext.class, null, new AbstractC716790RxK<ShortVideoContext>() { // from class: X.0QuQ
            @Override // X.AbstractC716790RxK
            public final ShortVideoContext LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                ShortVideoContext shortVideoContext = xmojiFaceRecordActivity.k;
                if (shortVideoContext == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                    return null;
                }
                return shortVideoContext;
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        final XmojiFaceRecordActivity xmojiFaceRecordActivity2 = (XmojiFaceRecordActivity) aLambdaS94S0400000_16.l3;
        if (xmojiFaceRecordActivity2.p != null) {
            Intrinsics.checkNotNullExpressionValue(data.LIZLLL(AIEmojiRouteParam.class, null, new AbstractC716790RxK<AIEmojiRouteParam>() { // from class: X.0QuS
                @Override // X.AbstractC716790RxK
                public final AIEmojiRouteParam LIZIZ(ObjectContainer container) {
                    Intrinsics.checkNotNullParameter(container, "container");
                    return xmojiFaceRecordActivity2.p;
                }
            }), "crossinline provider: (O…ntainer)\n        }\n    })");
        }
        Intrinsics.checkNotNullExpressionValue(data.LIZLLL(RecordStage.class, null, new AbstractC716790RxK<RecordStage>() { // from class: X.0Qu1
            @Override // X.AbstractC716790RxK
            public final RecordStage LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return new RecordStage();
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        final C0RKQ c0rkq = (C0RKQ) aLambdaS94S0400000_16.l1;
        Intrinsics.checkNotNullExpressionValue(data.LIZLLL(C0RKQ.class, null, new AbstractC716790RxK<C0RKQ>() { // from class: X.0QuT
            @Override // X.AbstractC716790RxK
            public final C0RKQ LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return c0rkq;
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        final C692300Qyv c692300Qyv = (C692300Qyv) aLambdaS94S0400000_16.l0;
        Intrinsics.checkNotNullExpressionValue(data.LIZLLL(C692300Qyv.class, "agreementAuthorized", new AbstractC716790RxK<C692300Qyv<Boolean>>() { // from class: X.0Gaz
            @Override // X.AbstractC716790RxK
            public final C692300Qyv<Boolean> LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return c692300Qyv;
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        final XmojiFaceRecordActivity xmojiFaceRecordActivity3 = (XmojiFaceRecordActivity) aLambdaS94S0400000_16.l3;
        Intrinsics.checkNotNullExpressionValue(data.LIZLLL(Intent.class, null, new AbstractC716790RxK<Intent>() { // from class: X.0QuR
            @Override // X.AbstractC716790RxK
            public final Intent LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return xmojiFaceRecordActivity3.getIntent();
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        final XmojiFaceRecordActivity xmojiFaceRecordActivity4 = (XmojiFaceRecordActivity) aLambdaS94S0400000_16.l3;
        Intrinsics.checkNotNullExpressionValue(data.LIZLLL(LifecycleOwner.class, null, new AbstractC716790RxK<LifecycleOwner>() { // from class: X.0QuU
            @Override // X.AbstractC716790RxK
            public final LifecycleOwner LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return xmojiFaceRecordActivity4;
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        final C2311801FUh c2311801FUh = (C2311801FUh) aLambdaS94S0400000_16.l2;
        Intrinsics.checkNotNullExpressionValue(data.LIZLLL(C2311801FUh.class, null, new AbstractC716790RxK<C2311801FUh>() { // from class: X.0QuC
            @Override // X.AbstractC716790RxK
            public final C2311801FUh LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return c2311801FUh;
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        ClipComposer clip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(clip, "$this$clip");
        clip.setFrom(InfiniResourceFrom.SHOOT);
        C0R8G c0r8g = ((C0R9E) aLambdaS94S0400000_16.l1).LIZ;
        Intrinsics.checkNotNull(c0r8g);
        clip.setFileUri(c0r8g.LIZJ);
        C0R8G c0r8g2 = ((C0R9E) aLambdaS94S0400000_16.l1).LIZ;
        Intrinsics.checkNotNull(c0r8g2);
        clip.setFileUrl(c0r8g2.LIZJ);
        C0R8G c0r8g3 = ((C0R9E) aLambdaS94S0400000_16.l1).LIZ;
        Intrinsics.checkNotNull(c0r8g3);
        clip.setFileAbsolutePath(c0r8g3.LIZJ);
        C0R8G c0r8g4 = ((C0R9E) aLambdaS94S0400000_16.l1).LIZ;
        Intrinsics.checkNotNull(c0r8g4);
        clip.setOriginWidth(c0r8g4.LIZ);
        C0R8G c0r8g5 = ((C0R9E) aLambdaS94S0400000_16.l1).LIZ;
        Intrinsics.checkNotNull(c0r8g5);
        clip.setOriginHeight(c0r8g5.LIZIZ);
        clip.setRatio(((C0RJY) aLambdaS94S0400000_16.l2).LIZ());
        clip.setOriginOrientation(0);
        clip.setOriginRotation(0);
        clip.setFastImport(false);
        clip.setNeedTranscode(false);
        clip.setType(InfiniResourceMode.IMAGE);
        clip.setDuration(5000);
        VideoFileInfo videoFileInfo = (VideoFileInfo) aLambdaS94S0400000_16.l0;
        if (videoFileInfo != null) {
            clip.setOriginFps(videoFileInfo.getFps());
            clip.setOriginBitrate(videoFileInfo.getBitrate());
            clip.setOriginCodeId(videoFileInfo.getCodecType());
        }
        clip.setUseTakePhotoHD(((ShortVideoContext) aLambdaS94S0400000_16.l3).P6);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$30(kotlin.jvm.internal.ALambdaS94S0400000_16 r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS94S0400000_16.invoke$30(kotlin.jvm.internal.ALambdaS94S0400000_16, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS94S0400000_16 aLambdaS94S0400000_16, Object obj) {
        AlsComponentBuilder attach = (AlsComponentBuilder) obj;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        TeenRecordScene teenRecordScene = (TeenRecordScene) aLambdaS94S0400000_16.l3;
        AttachOption attachOption = AttachOption.IMMEDIATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(ActivityCallbackRegisterLogicComponent.class.getName());
        sb.append(" api ");
        sb.append(InterfaceC688480Qsl.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        attach.LIZ.LIZ(null, attachOption, null, InterfaceC688480Qsl.class, ActivityCallbackRegisterLogicComponent.class, new ALambdaS239S0300000_16(new C0GW1(), attach, teenRecordScene, 250));
        TeenRecordScene teenRecordScene2 = (TeenRecordScene) aLambdaS94S0400000_16.l3;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("register component ");
        sb2.append(RecordLogicCallbackComponent.class.getName());
        sb2.append(" api ");
        sb2.append(InterfaceC688550Qss.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb2));
        attach.LIZ.LIZ(null, attachOption, null, InterfaceC688550Qss.class, RecordLogicCallbackComponent.class, new ALambdaS239S0300000_16(new C0GW1(), attach, teenRecordScene2, 251));
        ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS94S0400000_16.l2;
        C0RB6 c0rb6 = (C0RB6) aLambdaS94S0400000_16.l0;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("register component ");
        sb3.append(C703670RcA.class.getName());
        sb3.append(" api ");
        sb3.append(InterfaceC690560Qw7.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb3));
        attach.LIZ.LIZ(null, attachOption, null, InterfaceC690560Qw7.class, C703670RcA.class, new ALambdaS94S0400000_16(new C0GW1(), attach, shortVideoContext, c0rb6, 41));
        ShortVideoContext shortVideoContext2 = (ShortVideoContext) aLambdaS94S0400000_16.l2;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("register component ");
        sb4.append(AwemeRecordControlComponent.class.getName());
        sb4.append(" api ");
        sb4.append(InterfaceC683580Qkr.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb4));
        attach.LIZ.LIZ(null, attachOption, null, InterfaceC683580Qkr.class, AwemeRecordControlComponent.class, new ALambdaS239S0300000_16(new C0GW1(), attach, shortVideoContext2, 252));
        if (RecordCameraFlowRefactor.LIZJ()) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("register component ");
            sb5.append(AwemeRecordFlowControlComponent.class.getName());
            sb5.append(" api ");
            sb5.append(InterfaceC690800QwV.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb5));
            attach.LIZ.LIZ(null, attachOption, null, InterfaceC690800QwV.class, AwemeRecordFlowControlComponent.class, new ALambdaS489S0200000_16(new C0GW1(), attach, 310));
        }
        ShortVideoContext shortVideoContext3 = (ShortVideoContext) aLambdaS94S0400000_16.l2;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("register component ");
        sb6.append(AwemeFilterLogicComponent.class.getName());
        sb6.append(" api ");
        sb6.append(InterfaceC689830Quw.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb6));
        attach.LIZ.LIZ(null, attachOption, null, InterfaceC689830Quw.class, AwemeFilterLogicComponent.class, new ALambdaS239S0300000_16(new C0GW1(), attach, shortVideoContext3, 253));
        ShortVideoContext shortVideoContext4 = (ShortVideoContext) aLambdaS94S0400000_16.l2;
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("register component ");
        sb7.append(RecordStickerLogicComponent.class.getName());
        sb7.append(" api ");
        sb7.append(C0RHL.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb7));
        attach.LIZ.LIZ(null, attachOption, null, C0RHL.class, RecordStickerLogicComponent.class, new ALambdaS239S0300000_16(new C0GW1(), attach, shortVideoContext4, 254));
        TeenRecordScene teenRecordScene3 = (TeenRecordScene) aLambdaS94S0400000_16.l1;
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("register component ");
        sb8.append(GameStickerLogicComponent.class.getName());
        sb8.append(" api ");
        sb8.append(InterfaceC680500Qft.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb8));
        attach.LIZ.LIZ(null, attachOption, null, InterfaceC680500Qft.class, GameStickerLogicComponent.class, new ALambdaS239S0300000_16(new C0GW1(), attach, teenRecordScene3, 255));
        TeenRecordScene teenRecordScene4 = (TeenRecordScene) aLambdaS94S0400000_16.l3;
        ShortVideoContext shortVideoContext5 = (ShortVideoContext) aLambdaS94S0400000_16.l2;
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("register component ");
        sb9.append(TeenRecordUIRootComponent.class.getName());
        sb9.append(" api ");
        sb9.append(InterfaceC692260Qyr.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb9));
        attach.LIZ.LIZ(null, attachOption, null, InterfaceC692260Qyr.class, TeenRecordUIRootComponent.class, new ALambdaS94S0400000_16(new C0GW1(), attach, teenRecordScene4, shortVideoContext5, 42));
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("register component ");
        sb10.append(CategoryExtLogicComponent.class.getName());
        sb10.append(" api ");
        sb10.append(C0G7D.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb10));
        attach.LIZ.LIZ(null, attachOption, null, C0G7D.class, CategoryExtLogicComponent.class, new ALambdaS482S0200000_9(new C0GW1(), attach, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS94S0400000_16(CommonScanChosenResultImpl commonScanChosenResultImpl, CommonScanChosenResultImpl commonScanChosenResultImpl2, ShortVideoContext shortVideoContext, Ref.ObjectRef<String> objectRef, MediaModel mediaModel) {
        super(1);
        this.$t = mediaModel;
        this.l3 = commonScanChosenResultImpl;
        this.l2 = commonScanChosenResultImpl2;
        this.l0 = shortVideoContext;
        this.l1 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0400000_16(TeenRecordScene teenRecordScene, ShortVideoContext shortVideoContext, C0RB6 c0rb6, TeenRecordScene teenRecordScene2, int i) {
        super(1);
        this.$t = i;
        this.l3 = teenRecordScene;
        this.l2 = shortVideoContext;
        this.l0 = c0rb6;
        this.l1 = teenRecordScene2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0400000_16(ShortVideoContext shortVideoContext, AbstractC2274651Dts abstractC2274651Dts, ObjectContainer objectContainer, SolidRecordPageFactory solidRecordPageFactory, int i) {
        super(1);
        this.$t = i;
        this.l2 = shortVideoContext;
        this.l1 = abstractC2274651Dts;
        this.l0 = objectContainer;
        this.l3 = solidRecordPageFactory;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS94S0400000_16(AICreationModel aICreationModel, AICreationModel aICreationModel2, List<? extends Object> list, ShortVideoContext shortVideoContext, Intent intent) {
        super(1);
        this.$t = intent;
        this.l1 = aICreationModel;
        this.l2 = aICreationModel2;
        this.l3 = list;
        this.l0 = shortVideoContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0400000_16(InterfaceC689670Qug interfaceC689670Qug, C689640Qud c689640Qud, Ref.LongRef longRef, Ref.LongRef longRef2, int i) {
        super(1);
        this.$t = i;
        this.l2 = interfaceC689670Qug;
        this.l3 = c689640Qud;
        this.l1 = longRef;
        this.l0 = longRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS94S0400000_16(String[] strArr, String[] strArr2, AVMediaChooseBaseFragment aVMediaChooseBaseFragment, Map<String, ? extends Map<String, String>> map, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = strArr;
        this.l3 = strArr2;
        this.l1 = aVMediaChooseBaseFragment;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS94S0400000_16(ShortVideoContext shortVideoContext, ShortVideoContext shortVideoContext2, ArrayList<MediaModel> arrayList, C683040Qjz c683040Qjz, Intent intent) {
        super(1);
        this.$t = intent;
        this.l2 = shortVideoContext;
        this.l1 = shortVideoContext2;
        this.l3 = arrayList;
        this.l0 = c683040Qjz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0400000_16(Intent intent, Effect effect, ShortVideoContext shortVideoContext, ExceptionResult exceptionResult, int i) {
        super(1);
        this.$t = i;
        this.l2 = intent;
        this.l1 = effect;
        this.l3 = shortVideoContext;
        this.l0 = exceptionResult;
    }
}
