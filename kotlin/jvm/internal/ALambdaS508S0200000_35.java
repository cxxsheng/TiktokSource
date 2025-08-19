package kotlin.jvm.internal;

import X.C0HHW;
import X.C1339120kqJ;
import X.C1372520liB;
import X.C1392630mEc;
import X.C1473905j4;
import X.C1758560vkp;
import X.C1766870vyE;
import X.C1768530w0u;
import X.C1769650w2i;
import X.C1769860w33;
import X.C1770180w3Z;
import X.C1771120w55;
import X.C1771700w61;
import X.C1771850w6G;
import X.C1772020w6X;
import X.C1772050w6a;
import X.C1772090w6e;
import X.C1772370w76;
import X.C1772430w7C;
import X.C1772540w7N;
import X.C1772610w7U;
import X.C1772630w7W;
import X.C1772870w7u;
import X.C1773040w8B;
import X.C1773190w8Q;
import X.C1773740w9J;
import X.C1773820w9R;
import X.C1774460wAT;
import X.C1777140wEn;
import X.C1777200wEt;
import X.C1777310wF4;
import X.C1781530wLs;
import X.C1787860wW5;
import X.C1795780wir;
import X.C1795790wis;
import X.C1797010wkq;
import X.C1803140wuj;
import X.C1AHU;
import X.C1G59;
import X.C2293861Ejl;
import X.C2384591IGg;
import X.C2553509so;
import X.C379350EnK;
import X.C542930LAy;
import X.C730400SeB;
import X.C747690TEm;
import X.InterfaceC1760440vnr;
import X.InterfaceC1772420w7B;
import X.InterfaceC1774060w9p;
import X.InterfaceC1774250wA8;
import X.InterfaceC679930Qey;
import Y.AConsumerS122S0100000_35;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.webkit.ValueCallback;
import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.NowCameraFragment;
import com.bytedance.alligator.tools.now.camera.enums.NowCameraFacing;
import com.bytedance.alligator.tools.now.camera.notes.NotesMomentAudioComponent;
import com.bytedance.alligator.tools.now.camera.publish.NowCameraPublishView;
import com.bytedance.alligator.tools.now.camera.publish.NowPublishViewModel;
import com.bytedance.alligator.tools.now.camera.recorder.NowAudioPageEvent;
import com.bytedance.alligator.tools.now.camera.recorder.NowCameraRecordEvent;
import com.bytedance.alligator.tools.now.camera.recorder.NowCameraRecorder;
import com.bytedance.alligator.tools.now.camera.shoot.NowCameraController;
import com.bytedance.alligator.tools.now.camera.shoot.NowShootViewModel;
import com.bytedance.alligator.tools.now.camera.shoot.album.NowCameraAlbumComponent;
import com.bytedance.alligator.tools.now.camera.utils.NowCameraPageLeakCheck;
import com.bytedance.alligator.tools.now.camera.utils.SystemPermissionUtils;
import com.bytedance.alligator.tools.now.camera.viewmodel.NowCameraStageViewModel;
import com.bytedance.android.gamecp.base.core.service.depend.GameRelatePackageSource;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.ui.record.VSVideoDataPushThread;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.innerability.InnerFollowAwemeUserApiHandler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.cpapi.impl.handler.media.video.CreatePreloadVideoTaskApiHandler;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiCameraController;
import com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiMediaController;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.learning.model.FeedLearningFetchModel;
import com.bytedance.ilasdk.internal.ModelManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ixigua.create.publish.video.coverpick.cut.OperationService;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.api.model.NotesMomentTabChangedEvent;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feedback.PlayerFeedbackKmpService;
import com.ss.android.ugc.aweme.live.response.Response;
import com.ss.android.ugc.aweme.miniapp.bdp.api.GetPresetCardResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.camera.IMomentCamera;
import com.ss.android.ugc.aweme.services.camera.IMomentCameraBeautyController;
import com.ss.android.ugc.aweme.services.camera.MomentCameraFacing;
import com.ss.android.ugc.aweme.services.camera.MomentCameraSetting;
import com.ss.android.ugc.aweme.services.camera.effect.IMomentBeautyRepo;
import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentFlashLightInfo;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStageKt;
import com.ss.android.ugc.aweme.services.video.ImVideoCompileService;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.specialplus.SpecialPlusConfigV2;
import com.ss.android.ugc.aweme.specialplus.SpecialPlusResProviderV2;
import com.ss.android.ugc.aweme.specialplus.SpecialPlusResource;
import com.ss.android.ugc.aweme.specialplus.SpecialPlusResourceStrategy;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.aweme.utils.permission.PermissionUtils;
import com.ss.android.ugc.aweme.video.feedback.FeedbackApi;
import com.ss.android.ugc.aweme.video.feedback.FeedbackController;
import com.ss.android.ugc.closefriends.camera.publish.MomentPublishViewModel;
import com.ss.android.ugc.closefriends.camera.shoot.CloseFriendsCameraController;
import com.ss.android.ugc.closefriends.camera.shoot.MomentShootViewModel;
import com.ss.android.ugc.closefriends.camera.shoot.beauty.MomentBeautyWidget;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.ImPublishView;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.ImShootView;
import com.ss.android.ugc.closefriends.camera.ui.progress.MomentCircleProgressSegmentView;
import com.ss.android.ugc.closefriends.camera.utils.CloseUtils;
import com.ss.android.ugc.closefriends.camera.viewmodel.MomentCameraStageViewModel;
import com.ss.android.ugc.closefriends.recorder.MomentCamera;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.inspire.InspireVideoCoverController;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.entities.VERecorderDelClipType;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* loaded from: classes30.dex */
public class ALambdaS508S0200000_35 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS508S0200000_35(C1770180w3Z c1770180w3Z, Handler handler, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1770180w3Z;
        this.l0 = handler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS508S0200000_35(C1771700w61 c1771700w61, NowCameraStageViewModel nowCameraStageViewModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1771700w61;
        this.l0 = nowCameraStageViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS508S0200000_35(InterfaceC1772420w7B interfaceC1772420w7B, NowCameraFragment nowCameraFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC1772420w7B;
        this.l1 = nowCameraFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS508S0200000_35(C1774460wAT c1774460wAT, Object obj, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1774460wAT;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS508S0200000_35(C1777140wEn c1777140wEn, OperationService operationService, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1777140wEn;
        this.l0 = operationService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS508S0200000_35(Context context, SpecialPlusConfigV2 specialPlusConfigV2, int i) {
        super(1);
        this.$t = i;
        this.l1 = context;
        this.l0 = specialPlusConfigV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS508S0200000_35(Uri uri, PlayerFeedbackKmpService playerFeedbackKmpService, int i) {
        super(1);
        this.$t = i;
        this.l0 = uri;
        this.l1 = playerFeedbackKmpService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS508S0200000_35(NotesMomentAudioComponent notesMomentAudioComponent, View.OnTouchListener onTouchListener, int i) {
        super(1);
        this.$t = i;
        this.l1 = notesMomentAudioComponent;
        this.l0 = onTouchListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS508S0200000_35(NowCameraPublishView nowCameraPublishView, C1772090w6e c1772090w6e, int i) {
        super(1);
        this.$t = i;
        this.l1 = nowCameraPublishView;
        this.l0 = c1772090w6e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS508S0200000_35(NowCameraPublishView nowCameraPublishView, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = nowCameraPublishView;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS508S0200000_35(NowCameraRecorder nowCameraRecorder, NowCameraFacing nowCameraFacing, int i) {
        super(1);
        this.$t = i;
        this.l1 = nowCameraRecorder;
        this.l0 = nowCameraFacing;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS508S0200000_35(NowCameraRecorder nowCameraRecorder, NowCameraRecorder nowCameraRecorder2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = nowCameraRecorder;
        this.l0 = nowCameraRecorder2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS508S0200000_35(NowCameraAlbumComponent nowCameraAlbumComponent, Fragment fragment, int i) {
        super(1);
        this.$t = i;
        this.l1 = nowCameraAlbumComponent;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS508S0200000_35(VSVideoDataPushThread vSVideoDataPushThread, ILivePlayerClient iLivePlayerClient, int i) {
        super(1);
        this.$t = i;
        this.l1 = vSVideoDataPushThread;
        this.l0 = iLivePlayerClient;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS508S0200000_35(ApiInvokeInfo apiInvokeInfo, CreatePreloadVideoTaskApiHandler createPreloadVideoTaskApiHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = apiInvokeInfo;
        this.l1 = createPreloadVideoTaskApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS508S0200000_35(BizApiMediaController bizApiMediaController, BizApiMediaController bizApiMediaController2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = bizApiMediaController;
        this.l0 = bizApiMediaController2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS508S0200000_35(FeedLearningFetchModel feedLearningFetchModel, C1AHU c1ahu, int i) {
        super(1);
        this.$t = i;
        this.l1 = feedLearningFetchModel;
        this.l0 = c1ahu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS508S0200000_35(MomentCameraFacing momentCameraFacing, MomentCamera momentCamera, int i) {
        super(1);
        this.$t = i;
        this.l0 = momentCameraFacing;
        this.l1 = momentCamera;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS508S0200000_35(IMomentPublishModel iMomentPublishModel, C542930LAy c542930LAy, int i) {
        super(1);
        this.$t = i;
        this.l0 = iMomentPublishModel;
        this.l1 = c542930LAy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS508S0200000_35(MomentBeautyWidget momentBeautyWidget, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = momentBeautyWidget;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS508S0200000_35(MomentBeautyWidget momentBeautyWidget, IMomentCamera iMomentCamera, int i) {
        super(1);
        this.$t = i;
        this.l1 = momentBeautyWidget;
        this.l0 = iMomentCamera;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS508S0200000_35(MomentBeautyWidget momentBeautyWidget, IMomentCameraBeautyController iMomentCameraBeautyController, int i) {
        super(1);
        this.$t = i;
        this.l1 = momentBeautyWidget;
        this.l0 = iMomentCameraBeautyController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS508S0200000_35(ImPublishView imPublishView, ImPublishView imPublishView2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = imPublishView;
        this.l0 = imPublishView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS508S0200000_35(ImShootView imShootView, ImageView imageView, int i) {
        super(1);
        this.$t = i;
        this.l1 = imShootView;
        this.l0 = imageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS508S0200000_35(ImShootView imShootView, StyleTextView styleTextView, int i) {
        super(1);
        this.$t = i;
        this.l1 = imShootView;
        this.l0 = styleTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS508S0200000_35(InspireVideoCoverController inspireVideoCoverController, C1797010wkq c1797010wkq, int i) {
        super(1);
        this.$t = i;
        this.l1 = inspireVideoCoverController;
        this.l0 = c1797010wkq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS508S0200000_35(VECameraSettings.CAMERA_FACING_ID camera_facing_id, BizApiCameraController bizApiCameraController, int i) {
        super(1);
        this.$t = i;
        this.l0 = camera_facing_id;
        this.l1 = bizApiCameraController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS508S0200000_35(WeakReference weakReference, WeakReference<NowCameraController> weakReference2, WeakReference<NowCameraStageViewModel> weakReference3) {
        super(1);
        this.$t = weakReference3;
        this.l0 = weakReference;
        this.l1 = weakReference2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS508S0200000_35(List list, List<String> list2, C1787860wW5 c1787860wW5) {
        super(1);
        this.$t = c1787860wW5;
        this.l1 = list;
        this.l0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS508S0200000_35(Map map, Map<String, String> map2, GameRelatePackageSource gameRelatePackageSource) {
        super(1);
        this.$t = gameRelatePackageSource;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS508S0200000_35(Function1 function1, Function1<? super NowCameraFacing, Unit> function12, NowCameraFacing nowCameraFacing) {
        super(1);
        this.$t = nowCameraFacing;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS508S0200000_35(Function1 function1, Function1<? super Long, Unit> function12, NowShootViewModel nowShootViewModel) {
        super(1);
        this.$t = nowShootViewModel;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS508S0200000_35(Function1 function1, Function1<? super GetPresetCardResponse, Unit> function12, Function1<? super Throwable, Unit> function13) {
        super(1);
        this.$t = function13;
        this.l1 = function1;
        this.l0 = function12;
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

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        ((Function0) aLambdaS508S0200000_35.l0).invoke();
        ((ModelManager) aLambdaS508S0200000_35.l1).LJI(false, (Exception) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        CreativeMonitorExperiment.LJII("inspire_tab_video_cover_play_stalled", new ALambdaS258S0300000_35((EventMapBuilder) obj, (InspireVideoCoverController) aLambdaS508S0200000_35.l1, (C1797010wkq) aLambdaS508S0200000_35.l0, 14));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ((NowCameraRecorder) aLambdaS508S0200000_35.l1).LJJIIJ((Function0) aLambdaS508S0200000_35.l0);
        } else {
            ((Function0) aLambdaS508S0200000_35.l0).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((Function1) aLambdaS508S0200000_35.l1).invoke(NowCameraFacing.Rear);
        } else {
            ((Function1) aLambdaS508S0200000_35.l1).invoke((NowCameraFacing) aLambdaS508S0200000_35.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map map = (Map) aLambdaS508S0200000_35.l0;
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        linkedHashMap.putAll(it);
        linkedHashMap.put("source", ((GameRelatePackageSource) aLambdaS508S0200000_35.l1).getSource());
        HostProxy.getHostService().getLogService().logV3("livesdk_game_promote_eqry_bag_info", linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            ((VSVideoDataPushThread) aLambdaS508S0200000_35.l1).LIZLLL(bitmap);
            ALogger.d("VSVideoDataPushThread", "surfaceView截图");
        } else {
            ILivePlayerClient iLivePlayerClient = (ILivePlayerClient) aLambdaS508S0200000_35.l0;
            if (iLivePlayerClient != null) {
                iLivePlayerClient.saveFrame(new ALambdaS919S0100000_35((VSVideoDataPushThread) aLambdaS508S0200000_35.l1, 89));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        VECameraSettings.Builder it = (VECameraSettings.Builder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setCameraFacing((VECameraSettings.CAMERA_FACING_ID) aLambdaS508S0200000_35.l0);
        it.setRetryCnt(((BizApiCameraController) aLambdaS508S0200000_35.l1).c.getCameraContext().LJII());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        ((Number) obj).intValue();
        InterfaceC1760440vnr recordControl = ((BizApiMediaController) aLambdaS508S0200000_35.l1).LIZ.getRecordControl();
        VERecorderDelClipType vERecorderDelClipType = new VERecorderDelClipType();
        vERecorderDelClipType.LIZ = VERecorderDelClipType.VEDelType.LAST_CLIP;
        recordControl.LJJIFFI(vERecorderDelClipType);
        Function0 function0 = (Function0) aLambdaS508S0200000_35.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error=");
        sb.append(((Throwable) obj).getMessage());
        C1758560vkp.LIZ("onResultError", StringBuilderCache.release(sb));
        ((FeedLearningFetchModel) aLambdaS508S0200000_35.l1).LJJ((C1AHU) aLambdaS508S0200000_35.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        Bitmap bitmap;
        if ((((C1777200wEt) obj).LIZIZ instanceof C1777310wF4) && (bitmap = ((C1777140wEn) aLambdaS508S0200000_35.l1).w) != null) {
            bitmap.recycle();
        }
        ((OperationService) aLambdaS508S0200000_35.l0).c.LIZ().LIZ = ((C1777140wEn) aLambdaS508S0200000_35.l1).s;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        InterfaceC1774250wA8 interfaceC1774250wA8;
        Uri uri = (Uri) obj;
        InterfaceC679930Qey interfaceC679930Qey = ((C1774460wAT) aLambdaS508S0200000_35.l1).f3739t;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
        Message messageObtainMessage = ((C1774460wAT) aLambdaS508S0200000_35.l1).j.obtainMessage(3, uri);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        ((C1774460wAT) aLambdaS508S0200000_35.l1).j.sendMessage(messageObtainMessage);
        Object obj2 = aLambdaS508S0200000_35.l0;
        if ((obj2 instanceof InterfaceC1774250wA8) && (interfaceC1774250wA8 = (InterfaceC1774250wA8) obj2) != null) {
            interfaceC1774250wA8.onSuccess();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        Response response = (Response) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch get/preset_card/ success, data: ");
        sb.append(response.data);
        BdpLogger.i("LiveShelfAnchorView", StringBuilderCache.release(sb));
        T t2 = response.data;
        if (t2 != 0) {
            Function1 function1 = (Function1) aLambdaS508S0200000_35.l1;
            Intrinsics.checkNotNull(t2);
            function1.invoke(t2);
        } else {
            ((Function1) aLambdaS508S0200000_35.l0).invoke(new Throwable("data is empty"));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        T t2 = ((Response) obj).data;
        if (t2 != 0) {
            Function1 function1 = (Function1) aLambdaS508S0200000_35.l1;
            Intrinsics.checkNotNull(t2);
            function1.invoke(t2);
        } else {
            ((Function1) aLambdaS508S0200000_35.l0).invoke(new Throwable("data is empty"));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        C730400SeB data = (C730400SeB) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        C1372520liB c1372520liB = ((NowCameraPublishView) aLambdaS508S0200000_35.l1).K;
        boolean z = true;
        if (c1372520liB != null && c1372520liB.LIZ()) {
            C1772430w7C c1772430w7CLIZ = C1772610w7U.LIZ((FragmentActivity) aLambdaS508S0200000_35.l0);
            if (c1772430w7CLIZ != null) {
                c1772430w7CLIZ.b.setValue(data);
            }
            NowPublishViewModel nowPublishViewModel = ((NowCameraPublishView) aLambdaS508S0200000_35.l1).f5243t;
            if (nowPublishViewModel != null) {
                nowPublishViewModel.q.setValue(Boolean.TRUE);
            }
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IAVProcessService.CompileResult compileResult = (IAVProcessService.CompileResult) aLambdaS508S0200000_35.l0;
        ImVideoCompileService imVideoCompileService = (ImVideoCompileService) aLambdaS508S0200000_35.l1;
        String videoPath = compileResult.getVideoPath();
        Intrinsics.checkNotNull(videoPath);
        compileResult.setVideoMd5(imVideoCompileService.getVideoFileMD5(videoPath));
        final ImVideoCompileService imVideoCompileService2 = (ImVideoCompileService) aLambdaS508S0200000_35.l1;
        final IAVProcessService.CompileResult compileResult2 = (IAVProcessService.CompileResult) aLambdaS508S0200000_35.l0;
        return Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.services.video.ImVideoCompileService$compileVideo$2$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<IAVProcessService.CompileResult> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                imVideoCompileService2.safeOnSingleNext(emitter, compileResult2);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        C1771120w55 c1771120w55;
        C730400SeB data = (C730400SeB) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS508S0200000_35.l0;
        if (fragmentActivity != null && (c1771120w55 = (C1771120w55) ViewModelProviders.of(fragmentActivity).get(C1771120w55.class)) != null) {
            c1771120w55.b.setValue(data);
        }
        MomentCameraStageViewModel momentCameraStageViewModel = ((ImPublishView) aLambdaS508S0200000_35.l1).D;
        if (momentCameraStageViewModel != null) {
            momentCameraStageViewModel.onStageChange(MomentPageStage.EDIT_TEXT_STICKER);
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        Bitmap exportBitmap = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(exportBitmap, "exportBitmap");
        MomentPublishViewModel viewModel = ((ImPublishView) aLambdaS508S0200000_35.l1).getViewModel();
        if (viewModel != null) {
            viewModel.cl1(exportBitmap);
        }
        MomentPublishViewModel viewModel2 = ((ImPublishView) aLambdaS508S0200000_35.l1).getViewModel();
        if (viewModel2 != null) {
            Context context = ((ImPublishView) aLambdaS508S0200000_35.l1).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            viewModel2.dl1(context, (Function1) aLambdaS508S0200000_35.l0);
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        Bitmap exportBitmap = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(exportBitmap, "exportBitmap");
        NowPublishViewModel nowPublishViewModel = ((NowCameraPublishView) aLambdaS508S0200000_35.l1).f5243t;
        if (nowPublishViewModel != null) {
            nowPublishViewModel.dl1(exportBitmap);
        }
        NowCameraPublishView nowCameraPublishView = (NowCameraPublishView) aLambdaS508S0200000_35.l1;
        NowPublishViewModel nowPublishViewModel2 = nowCameraPublishView.f5243t;
        if (nowPublishViewModel2 != null) {
            Context context = nowCameraPublishView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            NowPublishViewModel.fl1(nowPublishViewModel2, (FragmentActivity) context, (C1772090w6e) aLambdaS508S0200000_35.l0, false, null, 12);
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        C2384591IGg c2384591IGg = (C2384591IGg) aLambdaS508S0200000_35.l0;
        C1392630mEc c1392630mEc = ((MomentCamera) aLambdaS508S0200000_35.l1).LJ;
        if ((c1392630mEc instanceof MomentCircleProgressSegmentView) && c1392630mEc != null) {
            int i = c2384591IGg.q;
            c1392630mEc.LJ(fFloatValue, i + (c2384591IGg.p - i));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        ((Function1) aLambdaS508S0200000_35.l0).invoke(Long.valueOf(jLongValue));
        ((NowShootViewModel) aLambdaS508S0200000_35.l1).G.setValue(NowCameraRecordEvent.IDLE);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("realStopRecordAudio file length: ");
        sb.append(jLongValue);
        sb.append("us");
        C1771850w6G.LJI("NotesMoment", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        C1772630w7W tabManager = (C1772630w7W) obj;
        Intrinsics.checkNotNullParameter(tabManager, "$this$tabManager");
        ALambdaS860S0100000_29 aLambdaS860S0100000_29 = new ALambdaS860S0100000_29((NowCameraFragment) aLambdaS508S0200000_35.l1, 24);
        tabManager.getClass();
        tabManager.LIZJ = aLambdaS860S0100000_29;
        ALambdaS866S0100000_35 aLambdaS866S0100000_35 = new ALambdaS866S0100000_35((NowCameraFragment) aLambdaS508S0200000_35.l1, 5);
        ((ArrayList) tabManager.LIZ).add(aLambdaS866S0100000_35.invoke());
        boolean zLJIILJJIL = ((InterfaceC1772420w7B) aLambdaS508S0200000_35.l0).LJIILJJIL();
        ALambdaS866S0100000_35 aLambdaS866S0100000_352 = new ALambdaS866S0100000_35((InterfaceC1772420w7B) aLambdaS508S0200000_35.l0, 6);
        if (zLJIILJJIL) {
            ((ArrayList) tabManager.LIZ).add(aLambdaS866S0100000_352.invoke());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS508S0200000_35 r6, java.lang.Object r7) {
        /*
            com.ss.android.ugc.aweme.closefriends.api.model.TabIndexChangeEvent r7 = (com.ss.android.ugc.aweme.closefriends.api.model.TabIndexChangeEvent) r7
            r2 = 0
            if (r7 == 0) goto L75
            com.ss.android.ugc.aweme.closefriends.api.model.MomentTabState r0 = r7.getCurTab()
        L9:
            com.ss.android.ugc.aweme.closefriends.api.model.MomentTabState r1 = com.ss.android.ugc.aweme.closefriends.api.model.MomentTabState.NOTES_MOMENT
            if (r0 == r1) goto L25
            if (r7 == 0) goto L23
            com.ss.android.ugc.aweme.closefriends.api.model.MomentTabState r0 = r7.getPreTab()
        L13:
            if (r0 != r1) goto L25
            java.lang.Object r0 = r6.l1
            com.bytedance.alligator.tools.now.camera.notes.NotesMomentAudioComponent r0 = (com.bytedance.alligator.tools.now.camera.notes.NotesMomentAudioComponent) r0
            android.widget.ImageView r0 = r0.d
            if (r0 == 0) goto L20
            com.GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(r0, r2)
        L20:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L23:
            r0 = r2
            goto L13
        L25:
            if (r7 == 0) goto L2b
            com.ss.android.ugc.aweme.closefriends.api.model.MomentTabState r2 = r7.getCurTab()
        L2b:
            if (r2 != r1) goto L20
            java.lang.Object r0 = r6.l1
            com.bytedance.alligator.tools.now.camera.notes.NotesMomentAudioComponent r0 = (com.bytedance.alligator.tools.now.camera.notes.NotesMomentAudioComponent) r0
            com.bytedance.alligator.tools.now.camera.viewmodel.NowCameraStageViewModel r0 = r0.h
            androidx.lifecycle.MutableLiveData r0 = r0.k
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.closefriends.api.model.NotesMomentTabChangedEvent r0 = (com.ss.android.ugc.aweme.closefriends.api.model.NotesMomentTabChangedEvent) r0
            if (r0 == 0) goto L20
            com.ss.android.ugc.aweme.closefriends.api.model.NotesMomentTab r5 = r0.getCurTab()
            if (r5 == 0) goto L20
            java.lang.Object r4 = r6.l1
            com.bytedance.alligator.tools.now.camera.notes.NotesMomentAudioComponent r4 = (com.bytedance.alligator.tools.now.camera.notes.NotesMomentAudioComponent) r4
            java.lang.Object r3 = r6.l0
            android.view.View$OnTouchListener r3 = (android.view.View.OnTouchListener) r3
            androidx.fragment.app.FragmentActivity r2 = r4.b
            java.lang.String r1 = r5.getTag()
            java.lang.String r0 = "landing"
            X.C1772050w6a.LIZIZ(r2, r1, r0)
            int[] r1 = X.C1772530w7M.LIZ
            int r0 = r5.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L20
            r0 = 2
            if (r1 != r0) goto L77
            com.bytedance.alligator.tools.now.camera.shoot.NowShootViewModel r1 = r4.g
            if (r1 == 0) goto L6d
            com.bytedance.alligator.tools.now.camera.recorder.NowAudioPageEvent r0 = com.bytedance.alligator.tools.now.camera.recorder.NowAudioPageEvent.RECORD
            r1.Zk1(r0)
        L6d:
            android.widget.ImageView r0 = r4.d
            if (r0 == 0) goto L20
            com.GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(r0, r3)
            goto L20
        L75:
            r0 = r2
            goto L9
        L77:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS508S0200000_35.invoke$1(kotlin.jvm.internal.ALambdaS508S0200000_35, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022 A[PHI: r2
      0x0022: PHI (r2v2 boolean) = (r2v1 boolean), (r2v0 boolean) binds: [B:16:0x006e, B:8:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$14(kotlin.jvm.internal.ALambdaS508S0200000_35 r14, java.lang.Object r15) {
        /*
            com.bytedance.bdp.appbase.service.protocol.aweme.AwemeUserInfoModel r15 = (com.bytedance.bdp.appbase.service.protocol.aweme.AwemeUserInfoModel) r15
            java.lang.String r0 = "userModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            java.lang.Object r0 = r14.l0
            X.0wuj r0 = (X.C1803140wuj) r0
            java.lang.Integer r0 = r0.LJFF
            r2 = 1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            if (r0 != 0) goto L16
            r0 = r3
        L16:
            int r0 = r0.intValue()
            if (r0 != r2) goto L69
            boolean r0 = r15.getHasFollowed()
            if (r0 != 0) goto L70
        L22:
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService> r0 = com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r4 = r1.getService(r0)
            com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService r4 = (com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService) r4
            java.lang.String r5 = r15.getUid()
            java.lang.String r6 = r15.getSecUid()
            java.lang.Object r0 = r14.l0
            X.0wuj r0 = (X.C1803140wuj) r0
            java.lang.Integer r0 = r0.LJFF
            if (r0 == 0) goto L3f
            r3 = r0
        L3f:
            int r7 = r3.intValue()
            r8 = 329(0x149, float:4.61E-43)
            r9 = -1
            java.lang.String r10 = r15.getAwemeId()
            r12 = 0
            X.0wuh r13 = new X.0wuh
            java.lang.Object r1 = r14.l1
            com.bytedance.bdp.app.miniapp.se.cpapi.handler.innerability.InnerFollowAwemeUserApiHandler r1 = (com.bytedance.bdp.app.miniapp.se.cpapi.handler.innerability.InnerFollowAwemeUserApiHandler) r1
            java.lang.Object r0 = r14.l0
            X.0wuj r0 = (X.C1803140wuj) r0
            r13.<init>()
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r1.LIZ
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            java.lang.String r14 = r0.getAppId()
            r11 = r8
            r4.followAwemeAccountWithOutJump(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
        L66:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L69:
            r2 = 0
            boolean r0 = r15.getHasFollowed()
            if (r0 != 0) goto L22
        L70:
            java.lang.Object r0 = r14.l1
            com.bytedance.bdp.app.miniapp.se.cpapi.handler.innerability.InnerFollowAwemeUserApiHandler r0 = (com.bytedance.bdp.app.miniapp.se.cpapi.handler.innerability.InnerFollowAwemeUserApiHandler) r0
            r0.callbackOk()
            goto L66
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS508S0200000_35.invoke$14(kotlin.jvm.internal.ALambdaS508S0200000_35, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        IApiRuntimeBase apiRuntime = ((ApiInvokeInfo) aLambdaS508S0200000_35.l0).getApiRuntime();
        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
        IApiRuntimeBase currentApiRuntime = ((CreatePreloadVideoTaskApiHandler) aLambdaS508S0200000_35.l1).getCurrentApiRuntime();
        C1795790wis c1795790wis = new C1795790wis();
        c1795790wis.LIZ.put("preloadId", Integer.valueOf(iIntValue));
        c1795790wis.LIZ.put("state", "success");
        apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onPreloadVideoTaskChange", new BdpCpApiInvokeParam(c1795790wis.LIZ)).build());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        NotesMomentTabChangedEvent notesMomentTabChangedEvent = (NotesMomentTabChangedEvent) obj;
        if (notesMomentTabChangedEvent != null && !notesMomentTabChangedEvent.isInitial()) {
            C1772050w6a.LIZIZ(((NotesMomentAudioComponent) aLambdaS508S0200000_35.l1).b, notesMomentTabChangedEvent.getCurTab().getTag(), "change");
            int i = C1772540w7N.LIZ[notesMomentTabChangedEvent.getCurTab().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    NowShootViewModel nowShootViewModel = ((NotesMomentAudioComponent) aLambdaS508S0200000_35.l1).g;
                    if (nowShootViewModel != null) {
                        nowShootViewModel.Zk1(NowAudioPageEvent.RECORD);
                    }
                    ImageView imageView = ((NotesMomentAudioComponent) aLambdaS508S0200000_35.l1).d;
                    if (imageView != null) {
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(imageView, (View.OnTouchListener) aLambdaS508S0200000_35.l0);
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                ImageView imageView2 = ((NotesMomentAudioComponent) aLambdaS508S0200000_35.l1).d;
                if (imageView2 != null) {
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(imageView2, null);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        InterfaceC1774250wA8 interfaceC1774250wA8;
        Throwable th = (Throwable) obj;
        if (StringsKt__StringsJVMKt.equals$default(th.getMessage(), "LandScape_low_resolution", false, 2, null)) {
            CreativeStyleToastFactory.LJ(((C1774460wAT) aLambdaS508S0200000_35.l1).getContext(), R.string.__res_0x7f11b91f, CreativeStyleToastFactory.ToastScene.PUBLISH);
        } else if (StringsKt__StringsJVMKt.equals$default(th.getMessage(), "noLandScape_low_resolution", false, 2, null)) {
            CreativeStyleToastFactory.LJ(((C1774460wAT) aLambdaS508S0200000_35.l1).getContext(), R.string.__res_0x7f11b929, CreativeStyleToastFactory.ToastScene.PUBLISH);
        } else if (StringsKt__StringsJVMKt.equals$default(th.getMessage(), "high_resolution", false, 2, null)) {
            CreativeStyleToastFactory.LJ(((C1774460wAT) aLambdaS508S0200000_35.l1).getContext(), R.string.__res_0x7f11b91c, CreativeStyleToastFactory.ToastScene.PUBLISH);
        }
        Object obj2 = aLambdaS508S0200000_35.l0;
        if ((obj2 instanceof InterfaceC1774250wA8) && (interfaceC1774250wA8 = (InterfaceC1774250wA8) obj2) != null) {
            interfaceC1774250wA8.onFail();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        boolean z;
        final String str;
        int iIntValue = ((Number) obj).intValue();
        String[] strArr = (String[]) aLambdaS508S0200000_35.l0;
        if (strArr != null && strArr.length != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            str = "";
        } else {
            str = strArr[0];
        }
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                if (iIntValue == 3) {
                    ValueCallback<Uri[]> valueCallback = ((C1781530wLs) aLambdaS508S0200000_35.l1).d;
                    if (valueCallback == null) {
                        return null;
                    }
                    valueCallback.onReceiveValue(null);
                    return Unit.INSTANCE;
                }
            } else {
                ((C1781530wLs) aLambdaS508S0200000_35.l1).Wl(str, "");
            }
            return Unit.INSTANCE;
        }
        final C1781530wLs c1781530wLs = (C1781530wLs) aLambdaS508S0200000_35.l1;
        if (PermissionUtils.checkCameraPermission(c1781530wLs.getContext()) == 0) {
            c1781530wLs.Wl(str, "camera");
        } else {
            EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(c1781530wLs, TokenCert.Companion.with("bpea-ad_container_view_UploadFileFragment"));
            ezPermissionRequestBuilderWith.permissions("android.permission.CAMERA");
            ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0wLt
                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                public final void onResult(boolean z2, List<String> list, List<String> list2) {
                    Intrinsics.checkNotNullParameter(list, "<unused var>");
                    Intrinsics.checkNotNullParameter(list2, "<unused var>");
                    if (z2) {
                        c1781530wLs.Wl(str, "camera");
                        return;
                    }
                    ValueCallback<Uri[]> valueCallback2 = c1781530wLs.d;
                    if (valueCallback2 == null) {
                        return;
                    }
                    valueCallback2.onReceiveValue(null);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        ArrayList arrayList;
        C747690TEm result = (C747690TEm) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        ((InterfaceC1774060w9p) aLambdaS508S0200000_35.l0).LIZ(result.LIZ);
        Function1 function1 = (Function1) aLambdaS508S0200000_35.l1;
        int i = result.LIZ;
        String str = result.LIZLLL;
        int i2 = result.LJ;
        List<User> list = result.LJI;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(C1773820w9R.LIZIZ((User) it.next()));
            }
        } else {
            arrayList = null;
        }
        function1.invoke(new C1772370w76(str, i, i2, "", arrayList));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        if (((MomentBeautyWidget) aLambdaS508S0200000_35.l1).b.a.getBeautyToggle()) {
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(((MomentBeautyWidget) aLambdaS508S0200000_35.l1).d, null, null, null, 0, null, AFLambdaS362S0000000_9.get$arr$(576), 31, null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("beauty module, apply -> ");
            sb.append(strJoinToString$default);
            C1773740w9J.LIZ(StringBuilderCache.release(sb));
            ((IMomentCameraBeautyController) aLambdaS508S0200000_35.l0).applyBeauty();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        MomentPageStage momentPageStage;
        Context context = ((ImShootView) aLambdaS508S0200000_35.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (CloseUtils.LIZJ(context)) {
            ((StyleTextView) aLambdaS508S0200000_35.l0).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((ImShootView) aLambdaS508S0200000_35.l1).getContext().getResources(), R.color.TextReverse));
            ((StyleTextView) aLambdaS508S0200000_35.l0).setClickable(false);
        }
        ImShootView imShootView = (ImShootView) aLambdaS508S0200000_35.l1;
        MomentCameraStageViewModel momentCameraStageViewModel = imShootView.f13787m;
        if (momentCameraStageViewModel != null) {
            momentPageStage = momentCameraStageViewModel.b;
        } else {
            momentPageStage = null;
        }
        if (momentPageStage == MomentPageStage.SHOOT && imShootView.LJIILIIL()) {
            ((ImShootView) aLambdaS508S0200000_35.l1).LJIILLIIL();
            ((ImShootView) aLambdaS508S0200000_35.l1).LJIILL("permission grant");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        float zoomFactor;
        VECameraSettings.Builder it = (VECameraSettings.Builder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = C1769860w33.LIZ[((MomentCameraFacing) aLambdaS508S0200000_35.l0).ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    zoomFactor = ((MomentCamera) aLambdaS508S0200000_35.l1).LJIILLIIL.getBackWideSetting().getZoomFactor();
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                zoomFactor = ((MomentCamera) aLambdaS508S0200000_35.l1).LJIILLIIL.getBackSetting().getZoomFactor();
            }
        } else {
            zoomFactor = ((MomentCamera) aLambdaS508S0200000_35.l1).LJIILLIIL.getFrontSetting().getZoomFactor();
        }
        it.setDefaultZoomRatio(zoomFactor);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        VECameraSettings.Builder it = (VECameraSettings.Builder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        NowCameraRecorder nowCameraRecorder = (NowCameraRecorder) aLambdaS508S0200000_35.l1;
        NowCameraFacing facing = (NowCameraFacing) aLambdaS508S0200000_35.l0;
        C1768530w0u c1768530w0u = nowCameraRecorder.LIZLLL;
        c1768530w0u.getClass();
        Intrinsics.checkNotNullParameter(facing, "facing");
        C1769650w2i c1769650w2i = (C1769650w2i) ((LinkedHashMap) c1768530w0u.LIZ).get(facing);
        boolean z = true;
        if (c1769650w2i != null) {
            int i = c1769650w2i.LIZIZ;
            if (C1766870vyE.LIZIZ(nowCameraRecorder.LJIIL()) || (i != VECameraSettings.CAMERA_TYPE.TYPE2.ordinal() && i != VECameraSettings.CAMERA_TYPE.TYPE_OGXM_V2.ordinal())) {
                z = false;
            }
        }
        it.setDefaultZoomUsingZoomV2(z);
        it.setDefaultZoomRatio(nowCameraRecorder.LJIILLIIL(facing));
        it.setCameraZoomLimitFactor(1.0f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        String stringExtra;
        String stringExtra2;
        Intent intent;
        Intent intent2;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((NowCameraAlbumComponent) aLambdaS508S0200000_35.l1).LIZ.C) {
            ((NowCameraAlbumComponent) aLambdaS508S0200000_35.l1).LIZ.C = true;
            String str = ((NowCameraAlbumComponent) aLambdaS508S0200000_35.l1).LIZIZ;
            if (str == null) {
                C1795780wir.LIZ().getMobService().getEnterFrom();
                str = "video_shoot_page";
            }
            C1795780wir.LIZ().getMobService().getEnterMethod();
            String str2 = "click";
            C1772020w6X.LIZIZ(str, "click");
            FragmentActivity activity = ((Fragment) aLambdaS508S0200000_35.l0).getActivity();
            if (activity == null || (intent2 = activity.getIntent()) == null || (stringExtra = intent2.getStringExtra("shoot_way")) == null) {
                stringExtra = "close_friends_moment";
            }
            FragmentActivity activity2 = ((Fragment) aLambdaS508S0200000_35.l0).getActivity();
            if (activity2 == null || (intent = activity2.getIntent()) == null || (stringExtra2 = intent.getStringExtra("shoot_enter_from")) == null) {
                stringExtra2 = "";
            }
            if (((NowCameraAlbumComponent) aLambdaS508S0200000_35.l1).LIZ.c.isMainCameraModeInNowTab()) {
                str2 = "now";
            }
            C1795780wir.LIZ().getMobService().Le();
            C1772020w6X.LIZ(stringExtra, stringExtra2, str2, "fast_direct_now");
            FragmentActivity activity3 = ((Fragment) aLambdaS508S0200000_35.l0).getActivity();
            if (activity3 != null) {
                SystemPermissionUtils.LIZ.LJII(activity3, new ALambdaS309S0300000_35((NowCameraAlbumComponent) aLambdaS508S0200000_35.l1, activity3, (Fragment) aLambdaS508S0200000_35.l0, 1), null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        MomentPageStage momentPageStage;
        NowCameraController nowCameraController = (NowCameraController) ((WeakReference) aLambdaS508S0200000_35.l0).get();
        MomentPageStage momentPageStage2 = null;
        if (nowCameraController != null) {
            boolValueOf = Boolean.valueOf(nowCameraController.LJ());
        } else {
            boolValueOf = null;
        }
        NowCameraStageViewModel nowCameraStageViewModel = (NowCameraStageViewModel) ((WeakReference) aLambdaS508S0200000_35.l1).get();
        if (nowCameraStageViewModel != null && (momentPageStage = nowCameraStageViewModel.d) != null) {
            boolValueOf2 = Boolean.valueOf(MomentPageStageKt.isCameraStage(momentPageStage));
        } else {
            boolValueOf2 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NowCamera: NowCameraPageLeakCheck isCameraRunning:");
        sb.append(boolValueOf);
        sb.append(", currentState:");
        NowCameraStageViewModel nowCameraStageViewModel2 = (NowCameraStageViewModel) ((WeakReference) aLambdaS508S0200000_35.l1).get();
        if (nowCameraStageViewModel2 != null) {
            momentPageStage2 = nowCameraStageViewModel2.d;
        }
        sb.append(momentPageStage2);
        sb.append(", isCameraStage:");
        sb.append(boolValueOf2);
        sb.append(", lastCheckFrom:");
        sb.append(NowCameraPageLeakCheck.LIZ);
        sb.append(", lastCheckTo:");
        sb.append(NowCameraPageLeakCheck.LIZIZ);
        sb.append(", scrolling:");
        sb.append(NowCameraPageLeakCheck.LJ);
        String strRelease = StringBuilderCache.release(sb);
        C1771850w6G.LJII(strRelease);
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && Intrinsics.areEqual(boolValueOf2, Boolean.FALSE) && !NowCameraPageLeakCheck.LJ) {
            if (C1795780wir.LIZ().LJIIIIZZ().LJFF()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("No camera tab open camera, for security close camera: ");
                sb2.append(strRelease);
                C1771850w6G.LIZIZ(StringBuilderCache.release(sb2));
                NowCameraController nowCameraController2 = (NowCameraController) ((WeakReference) aLambdaS508S0200000_35.l0).get();
                if (nowCameraController2 != null) {
                    nowCameraController2.LIZIZ();
                }
                C1795780wir.LIZ().LIZIZ().LIZLLL(strRelease, true);
            }
            C1795780wir.LIZ().LIZIZ().LIZLLL(strRelease, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        File file = (File) obj;
        Intrinsics.checkNotNullParameter(file, "file");
        AhaUtil.Companion.getClass();
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(file.getPath());
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, "decodeFile(...)");
        byte[] bArrLIZJ = C2293861Ejl.LIZJ(Config.DEFAULT_MAX_FILE_LENGTH, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
        if (bArrLIZJ != null) {
            MultipartBody.Part partCreateFormData = MultipartBody.Part.createFormData("image", file.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), bArrLIZJ));
            FeedbackApi feedbackApi = (FeedbackApi) ((PlayerFeedbackKmpService) aLambdaS508S0200000_35.l1).LIZJ.getValue();
            Intrinsics.checkNotNull(partCreateFormData);
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            return feedbackApi.uploadImage(appContextManager.getAppId(), TeaAgent.getServerDeviceId(), TeaAgent.getInstallId(), appContextManager.getAppName(), appContextManager.getFeedbackAppKey(), appContextManager.getChannel(), partCreateFormData).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Compress result is null!Uri:");
        sb.append((Uri) aLambdaS508S0200000_35.l0);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        SpecialPlusResource specialPlusResource = (SpecialPlusResource) obj;
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchResourceFromServerAndDownload success ");
        sb.append(specialPlusResource);
        C1G59.LJIILJJIL(c1339120kqJ, "SpecialPlusV2", StringBuilderCache.release(sb));
        List<C2553509so> listLJJLIIIJLJLI = specialPlusResource.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJLIIIJLJLI, 10));
            Iterator<T> it = listLJJLIIIJLJLI.iterator();
            while (it.hasNext()) {
                arrayList.add(((C2553509so) it.next()).LIZIZ());
            }
            Lazy lazy = SpecialPlusResourceStrategy.LIZ;
            SpecialPlusResourceStrategy.LIZ().storeString("read_show_sticker_id", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        }
        List<C2553509so> listLJJLIIIJLJLI2 = specialPlusResource.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI2 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listLJJLIIIJLJLI2) {
                C2553509so c2553509so = (C2553509so) obj2;
                if (c2553509so.LIZIZ().length() > 0 && c2553509so.LIZ().length() > 0) {
                    arrayList2.add(obj2);
                }
            }
            Context context = (Context) aLambdaS508S0200000_35.l1;
            SpecialPlusConfigV2 specialPlusConfigV2 = (SpecialPlusConfigV2) aLambdaS508S0200000_35.l0;
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                C2553509so c2553509so2 = (C2553509so) it2.next();
                String str = SpecialPlusResProviderV2.LIZ;
                String strLIZ = c2553509so2.LIZ();
                String str2 = String.format("special_plus_v2_static_%s.png", Arrays.copyOf(new Object[]{c2553509so2.LIZIZ()}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                String str3 = String.format("special_plus_v2_static_temp_%s.png", Arrays.copyOf(new Object[]{c2553509so2.LIZIZ()}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                SpecialPlusResProviderV2.LIZIZ(context, specialPlusConfigV2, strLIZ, str2, str3);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        Object objCreateFailure;
        SupportSQLiteDatabase db = (SupportSQLiteDatabase) obj;
        Intrinsics.checkNotNullParameter(db, "db");
        List<String> list = (List) aLambdaS508S0200000_35.l1;
        C1787860wW5 c1787860wW5 = (C1787860wW5) aLambdaS508S0200000_35.l0;
        for (String str : list) {
            if (!StringsKt__StringsKt.isBlank(str)) {
                try {
                    db.execSQL(str);
                    C379350EnK.LIZIZ("db migration, " + c1787860wW5.LIZ() + " -> " + c1787860wW5.LIZJ() + ", sql success: " + str);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.use.in.db.UserCenterDbMigrations$getMigrations$validRemoteMigrations$2$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    C379350EnK.LIZIZ("db migration, " + c1787860wW5.LIZ() + " -> " + c1787860wW5.LIZJ() + ", error: " + thM1869exceptionOrNullimpl.getMessage());
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        File file = (File) obj;
        Intrinsics.checkNotNullParameter(file, "file");
        AhaUtil.Companion.getClass();
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(file.getPath());
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, "decodeFile(...)");
        byte[] bArrLIZJ = C2293861Ejl.LIZJ(Config.DEFAULT_MAX_FILE_LENGTH, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
        if (bArrLIZJ != null) {
            MultipartBody.Part partCreateFormData = MultipartBody.Part.createFormData("image", file.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), bArrLIZJ));
            FeedbackApi feedbackApi = ((FeedbackController) aLambdaS508S0200000_35.l1).getFeedbackApi();
            Intrinsics.checkNotNull(partCreateFormData);
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            return feedbackApi.uploadImage(appContextManager.getAppId(), TeaAgent.getServerDeviceId(), TeaAgent.getInstallId(), appContextManager.getAppName(), appContextManager.getFeedbackAppKey(), appContextManager.getChannel(), partCreateFormData).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Compress result is null!Uri:");
        sb.append((Uri) aLambdaS508S0200000_35.l0);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        Result result = (Result) obj;
        Object objM1875unboximpl = result.m1875unboximpl();
        if (Result.m1872isFailureimpl(objM1875unboximpl)) {
            objM1875unboximpl = null;
        }
        List<? extends Effect> listEmptyList = (List) objM1875unboximpl;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("beauty module, fetch result -> ");
        sb.append(Result.m1873isSuccessimpl(result.m1875unboximpl()));
        sb.append(", effect count = ");
        sb.append(listEmptyList.size());
        C1773740w9J.LIZ(StringBuilderCache.release(sb));
        if (Result.m1873isSuccessimpl(result.m1875unboximpl())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("beauty load ready, ");
            sb2.append(listEmptyList.size());
            C1771850w6G.LJII(StringBuilderCache.release(sb2));
        } else {
            C1771850w6G.LJII("beauty load failed");
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(result.m1875unboximpl());
            if (thM1869exceptionOrNullimpl != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
            }
        }
        if (((ArrayList) ((MomentBeautyWidget) aLambdaS508S0200000_35.l1).d).isEmpty() && (!listEmptyList.isEmpty())) {
            ((ArrayList) ((MomentBeautyWidget) aLambdaS508S0200000_35.l1).d).clear();
            ((ArrayList) ((MomentBeautyWidget) aLambdaS508S0200000_35.l1).d).addAll(listEmptyList);
            ((IMomentCamera) aLambdaS508S0200000_35.l0).beautyController().setBeautyEffects(listEmptyList);
            if (((MomentBeautyWidget) aLambdaS508S0200000_35.l1).b.a.getBeautyToggle()) {
                ((MomentBeautyWidget) aLambdaS508S0200000_35.l1).LIZIZ(true);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        int i;
        MomentCamera momentCamera;
        MomentBeautyWidget momentBeautyWidget = (MomentBeautyWidget) aLambdaS508S0200000_35.l1;
        View btn = (View) aLambdaS508S0200000_35.l0;
        momentBeautyWidget.getClass();
        Intrinsics.checkNotNullParameter(btn, "btn");
        IMomentBeautyRepo iMomentBeautyRepo = (IMomentBeautyRepo) momentBeautyWidget.c.getValue();
        if (iMomentBeautyRepo != null) {
            Resources resources = btn.getResources();
            if (momentBeautyWidget.b.a.getBeautyToggle()) {
                i = R.string.__res_0x7f112352;
            } else {
                i = R.string.__res_0x7f112350;
            }
            btn.setContentDescription(resources.getString(i));
            C1772870w7u.LJI(btn, new ALambdaS919S0100000_35(momentBeautyWidget, 179));
            CloseFriendsCameraController closeFriendsCameraController = momentBeautyWidget.b.c;
            if (closeFriendsCameraController != null && (momentCamera = closeFriendsCameraController.a) != null) {
                Disposable disposableSubscribe = iMomentBeautyRepo.observeResourceLoadResult().observeOn(Schedulers.io()).subscribe(new AConsumerS122S0100000_35(new ALambdaS508S0200000_35(momentBeautyWidget, momentCamera, 34), 28), new AConsumerS122S0100000_35(AFLambdaS356S0000000_4.get$arr$(637), 28));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                momentBeautyWidget.b.d.add(disposableSubscribe);
                C1771850w6G.LJIIIZ("beauty module, fetch start");
                ((IMomentBeautyRepo) momentBeautyWidget.c.getValue()).fetch();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS508S0200000_35 aLambdaS508S0200000_35, Object obj) {
        MomentCameraFacing cameraFacing;
        Integer numValueOf;
        int i;
        AccessibilityManager accessibilityManager;
        int i2;
        MomentCamera momentCamera;
        MomentCameraSetting momentCameraSetting;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CloseFriendsCameraController cameraController = ((ImShootView) aLambdaS508S0200000_35.l1).getCameraController();
        Object systemService = null;
        if (cameraController != null && (momentCamera = cameraController.a) != null && (momentCameraSetting = momentCamera.LJIILLIIL) != null) {
            cameraFacing = momentCameraSetting.getCameraFacing();
        } else {
            cameraFacing = null;
        }
        if (cameraFacing == MomentCameraFacing.BACK_WIDE) {
            C1773190w8Q.LIZJ(CukaieToast.LJ, ((ImageView) aLambdaS508S0200000_35.l0).getContext(), ((ImageView) aLambdaS508S0200000_35.l0).getContext().getString(R.string.__res_0x7f1114c0)).LIZ();
        } else {
            CloseFriendsCameraController cameraController2 = ((ImShootView) aLambdaS508S0200000_35.l1).getCameraController();
            if (cameraController2 != null) {
                numValueOf = Integer.valueOf(cameraController2.f);
            } else {
                numValueOf = null;
            }
            MomentShootViewModel momentShootViewModel = ((ImShootView) aLambdaS508S0200000_35.l1).k;
            if (momentShootViewModel != null) {
                C1773040w8B.LIZIZ();
                CloseFriendsCameraController closeFriendsCameraController = momentShootViewModel.l;
                if (closeFriendsCameraController != null) {
                    int i3 = closeFriendsCameraController.f;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("click action, flash light, current: ");
                    sb.append(i3);
                    C1771850w6G.LJIIIZ(StringBuilderCache.release(sb));
                    Iterator<MomentFlashLightInfo> it2 = momentShootViewModel.a.iterator();
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        if (it2.hasNext()) {
                            if (it2.next().getMode() == i3) {
                                break;
                            }
                            i5++;
                        } else {
                            i5 = -1;
                            break;
                        }
                    }
                    int i6 = i5 + 1;
                    if (i6 >= 0 && i6 < momentShootViewModel.a.size()) {
                        i4 = i6;
                    }
                    Object orNull = CollectionsKt___CollectionsKt.getOrNull(momentShootViewModel.a, i4);
                    if (orNull != null) {
                        momentShootViewModel.g.setValue(orNull);
                    }
                }
            }
            ImageView imageView = (ImageView) aLambdaS508S0200000_35.l0;
            Context context = imageView.getContext();
            if (numValueOf != null && numValueOf.intValue() == 0) {
                i = R.string.__res_0x7f112375;
            } else {
                i = R.string.__res_0x7f112370;
            }
            imageView.setContentDescription(context.getString(i));
            ((ImageView) aLambdaS508S0200000_35.l0).setImportantForAccessibility(2);
            Context context2 = ((ImageView) aLambdaS508S0200000_35.l0).getContext();
            if (context2 != null) {
                systemService = context2.getSystemService("accessibility");
            }
            if ((systemService instanceof AccessibilityManager) && (accessibilityManager = (AccessibilityManager) systemService) != null) {
                ImageView imageView2 = (ImageView) aLambdaS508S0200000_35.l0;
                if (C0HHW.LIZ(accessibilityManager)) {
                    Context context3 = imageView2.getContext();
                    if (numValueOf != null && numValueOf.intValue() == 0) {
                        i2 = R.string.__res_0x7f112376;
                    } else {
                        i2 = R.string.__res_0x7f112371;
                    }
                    C1473905j4.LIZ(imageView2, context3.getString(i2));
                    ThreadExtensionKt.LIZLLL(100L, new ALambdaS847S0100000_16(imageView2, 1106));
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$8(kotlin.jvm.internal.ALambdaS508S0200000_35 r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS508S0200000_35.invoke$8(kotlin.jvm.internal.ALambdaS508S0200000_35, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0175  */
    /* JADX WARN: Type inference failed for: r15v0, types: [X.0w3k] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$23(kotlin.jvm.internal.ALambdaS508S0200000_35 r17, java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 609
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS508S0200000_35.invoke$23(kotlin.jvm.internal.ALambdaS508S0200000_35, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0290  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$25(kotlin.jvm.internal.ALambdaS508S0200000_35 r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 836
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS508S0200000_35.invoke$25(kotlin.jvm.internal.ALambdaS508S0200000_35, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS508S0200000_35(Function0 function0, Function0<Unit> function02, ModelManager modelManager) {
        super(1);
        this.$t = modelManager;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS508S0200000_35(C1803140wuj c1803140wuj, InnerFollowAwemeUserApiHandler innerFollowAwemeUserApiHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1803140wuj;
        this.l1 = innerFollowAwemeUserApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS508S0200000_35(InterfaceC1774060w9p interfaceC1774060w9p, InterfaceC1774060w9p interfaceC1774060w9p2, Function1<? super C1772370w76, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = interfaceC1774060w9p;
        this.l1 = interfaceC1774060w9p2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS508S0200000_35(Uri uri, FeedbackController feedbackController, int i) {
        super(1);
        this.$t = i;
        this.l0 = uri;
        this.l1 = feedbackController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS508S0200000_35(IAVProcessService.CompileResult compileResult, ImVideoCompileService imVideoCompileService, int i) {
        super(1);
        this.$t = i;
        this.l0 = compileResult;
        this.l1 = imVideoCompileService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS508S0200000_35(C2384591IGg c2384591IGg, MomentCamera momentCamera, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2384591IGg;
        this.l1 = momentCamera;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS508S0200000_35(String[] strArr, C1781530wLs c1781530wLs, int i) {
        super(1);
        this.$t = i;
        this.l0 = strArr;
        this.l1 = c1781530wLs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS508S0200000_35(FragmentActivity fragmentActivity, ImPublishView imPublishView, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = imPublishView;
    }
}
