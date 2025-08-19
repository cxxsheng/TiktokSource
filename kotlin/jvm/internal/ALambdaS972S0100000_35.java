package kotlin.jvm.internal;

import X.C1374660lld;
import X.C1771140w57;
import X.C1771850w6G;
import X.C1771900w6L;
import X.C1772060w6b;
import X.C1772360w75;
import X.C1773540w8z;
import X.C1773740w9J;
import X.C1773870w9W;
import X.C1774160w9z;
import X.C1774200wA3;
import X.C1774220wA5;
import X.C1798730wnc;
import X.C1798740wnd;
import X.C1807690x24;
import X.C1807940x2T;
import X.C1808600x3X;
import X.C1808610x3Y;
import X.C1809000x4B;
import X.C1910030zh8;
import X.C1910050zhA;
import X.C19802412Tb;
import X.C2186281Aad;
import X.C2186611AbA;
import X.C2227861C1l;
import X.C490050J3o;
import X.C940680aTf;
import X.C942780aX3;
import X.InterfaceC1783200wOZ;
import X.InterfaceC1807920x2R;
import X.InterfaceC940690aTg;
import X.RunnableC1774170wA0;
import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.alligator.tools.now.camera.recorder.NowCameraRecorder;
import com.bytedance.alligator.tools.now.camera.shoot.NowCameraController;
import com.bytedance.alligator.tools.now.camera.shoot.NowCameraShootView;
import com.bytedance.alligator.tools.now.camera.shoot.filter.NowCameraFilterComponent;
import com.bytedance.alligator.tools.now.camera.utils.SystemPermissionUtils;
import com.bytedance.bdp.app.interactgame.biz.ui.button.LiveInteractButton;
import com.bytedance.bdp.app.miniapp.se.video.VideoProcessError;
import com.bytedance.bdp.app.miniapp.se.video.VideoProcessPipeline;
import com.bytedance.bdp.app.miniapp.se.video.anchor.AnchorType;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.VideoPublishCallbackData;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.VideoPublishInfo;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.sticker.CustomSticker;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.sticker.HashtagSticker;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.sticker.MentionSticker;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.titlemarker.HashtagTitleMarker;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.titlemarker.MentionTitleMarker;
import com.bytedance.bdp.app.miniapp.se.video.publish.processor.VideoStickersMarkersProcessor;
import com.bytedance.bdp.app.miniapp.se.video.utils.CheckFilePathError;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.CancelEvent;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.CallbackDataHelper;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.cpapi.impl.handler.favorite.RemoveFromFavoritesApiHandler;
import com.bytedance.bdp.cpapi.impl.handler.favorite.SortFavoritesApiHandler;
import com.bytedance.bdp.serviceapi.defaults.map.model.BdpPoiInfo;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ui_for_d.view.customView.NaviRenderView;
import com.bytedance.ies.ui_for_d.view.publish.ProfileNaviPublishFragment;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCheckFollowStateApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.analysis.OperateFeedbackLogApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.follow.ApiCheckFollowStateHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scx.engine.sc.SCGameEngineProxy;
import com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider;
import com.bytedance.scx.engine.sc.ipc.impl.SCXRenderProcessIpcProviderImpl;
import com.bytedance.sonic.audio.SonicAudioLoaderService;
import com.minigame.merge.miniapp.game.announcement.AncServiceImpl;
import com.minigame.merge.miniapp.game.announcement.p018enum.AncType;
import com.minigame.merge.miniapp.livecast.core.reader.WindowCaptureFrameReader;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.RTCEngineModule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.api.IMomentPrivacyPermissionService;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.services.camera.IMomentFilterController;
import com.ss.android.ugc.aweme.services.camera.MomentCameraFacing;
import com.ss.android.ugc.aweme.services.camera.SingleCameraDeviceInfo;
import com.ss.android.ugc.closefriends.camera.shoot.CloseFriendsCameraController;
import com.ss.android.ugc.closefriends.camera.shoot.MomentShootViewModel;
import com.ss.android.ugc.closefriends.camera.shoot.MomentShootViewModel$mobDeviceCameraInfo$msg$1;
import com.ss.android.ugc.closefriends.camera.shoot.effect.MomentFilterWidget;
import com.ss.android.ugc.gamora.recorder.inspire.InspireVideoCoverController;
import com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer;
import com.tt.miniapp.livecast.core.FrameWriter;
import com.tt.miniapp.livecast.core.LiveCastCache;
import com.tt.miniapp.livecast.core.decoder.LiveCastImageDecoder;
import com.tt.miniapp.livecast.core.reader.CustomerProcessFrameReader;
import com.tt.miniapp.map.AppbrandChooseLocationActivity;
import com.tt.miniapp.map.adapter.PoiListAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class ALambdaS972S0100000_35 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS972S0100000_35(InterfaceC1783200wOZ interfaceC1783200wOZ, InterfaceC1783200wOZ<Object> interfaceC1783200wOZ2) {
        super(2);
        this.$t = interfaceC1783200wOZ2;
        this.l0 = interfaceC1783200wOZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS972S0100000_35(C1807690x24 c1807690x24, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1807690x24;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS972S0100000_35(C1910030zh8 c1910030zh8, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1910030zh8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS972S0100000_35(C1910050zhA c1910050zhA, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1910050zhA;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS972S0100000_35(NowCameraShootView nowCameraShootView, int i) {
        super(2);
        this.$t = i;
        this.l0 = nowCameraShootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS972S0100000_35(NowCameraFilterComponent nowCameraFilterComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = nowCameraFilterComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS972S0100000_35(LiveInteractButton liveInteractButton, int i) {
        super(2);
        this.$t = i;
        this.l0 = liveInteractButton;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS972S0100000_35(CustomSticker customSticker, int i) {
        super(2);
        this.$t = i;
        this.l0 = customSticker;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS972S0100000_35(VideoStickersMarkersProcessor videoStickersMarkersProcessor, int i) {
        super(2);
        this.$t = i;
        this.l0 = videoStickersMarkersProcessor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS972S0100000_35(Chain chain, Chain<?> chain2) {
        super(2);
        this.$t = chain2;
        this.l0 = chain;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS972S0100000_35(RemoveFromFavoritesApiHandler removeFromFavoritesApiHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = removeFromFavoritesApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS972S0100000_35(SortFavoritesApiHandler sortFavoritesApiHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = sortFavoritesApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS972S0100000_35(ProfileNaviPublishFragment profileNaviPublishFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = profileNaviPublishFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS972S0100000_35(OperateFeedbackLogApiHandler operateFeedbackLogApiHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = operateFeedbackLogApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS972S0100000_35(ApiCheckFollowStateHandler apiCheckFollowStateHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = apiCheckFollowStateHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS972S0100000_35(SCGameEngineProxy sCGameEngineProxy, int i) {
        super(2);
        this.$t = i;
        this.l0 = sCGameEngineProxy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS972S0100000_35(SCXRenderProcessIpcProviderImpl sCXRenderProcessIpcProviderImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = sCXRenderProcessIpcProviderImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS972S0100000_35(SonicAudioLoaderService.ISonicAudioLoaderListener iSonicAudioLoaderListener, int i) {
        super(2);
        this.$t = i;
        this.l0 = iSonicAudioLoaderListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS972S0100000_35(WindowCaptureFrameReader windowCaptureFrameReader, int i) {
        super(2);
        this.$t = i;
        this.l0 = windowCaptureFrameReader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS972S0100000_35(RTCEngineModule rTCEngineModule, int i) {
        super(2);
        this.$t = i;
        this.l0 = rTCEngineModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS972S0100000_35(MomentShootViewModel momentShootViewModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = momentShootViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS972S0100000_35(MomentFilterWidget momentFilterWidget, int i) {
        super(2);
        this.$t = i;
        this.l0 = momentFilterWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS972S0100000_35(InspireVideoCoverController inspireVideoCoverController, int i) {
        super(2);
        this.$t = i;
        this.l0 = inspireVideoCoverController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS972S0100000_35(AbsCanvasRenderer.OnInitListener onInitListener, int i) {
        super(2);
        this.$t = i;
        this.l0 = onInitListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS972S0100000_35(AppbrandChooseLocationActivity appbrandChooseLocationActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = appbrandChooseLocationActivity;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            case 40:
                return invoke$40(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj, obj2);
            case 48:
                return invoke$48(this, obj, obj2);
            case 49:
                return invoke$49(this, obj, obj2);
            case 50:
                return invoke$50(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS972S0100000_35(VideoPublishInfo videoPublishInfo, int i) {
        super(2);
        this.$t = i;
        this.l0 = videoPublishInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS972S0100000_35(VideoProcessPipeline videoProcessPipeline, VideoProcessPipeline<T, CallbackData> videoProcessPipeline2) {
        super(2);
        this.$t = videoProcessPipeline2;
        this.l0 = videoProcessPipeline;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS972S0100000_35(C1773870w9W c1773870w9W, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1773870w9W;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS972S0100000_35(InterfaceC1807920x2R interfaceC1807920x2R, InterfaceC1807920x2R<VideoPublishCallbackData> interfaceC1807920x2R2) {
        super(2);
        this.$t = interfaceC1807920x2R2;
        this.l0 = interfaceC1807920x2R;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS972S0100000_35(FragmentActivity fragmentActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS972S0100000_35(C1809000x4B c1809000x4B, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1809000x4B;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS972S0100000_35(AncServiceImpl ancServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = ancServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS972S0100000_35(CustomerProcessFrameReader customerProcessFrameReader, int i) {
        super(2);
        this.$t = i;
        this.l0 = customerProcessFrameReader;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return (VideoPublishInfo) aLambdaS972S0100000_35.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return (Chain) aLambdaS972S0100000_35.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        NowCameraRecorder nowCameraRecorder;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        NowCameraController cameraController = ((NowCameraShootView) aLambdaS972S0100000_35.l0).getCameraController();
        if (cameraController != null && (nowCameraRecorder = cameraController.b) != null) {
            nowCameraRecorder.LIZLLL(iIntValue, iIntValue2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        CheckFilePathError it = (CheckFilePathError) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        return (CustomSticker) aLambdaS972S0100000_35.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Chain chain = (Chain) aLambdaS972S0100000_35.l0;
        Intrinsics.checkNotNull(chain, "null cannot be cast to non-null type com.bytedance.bdp.appbase.chain.Chain<kotlin.Any?>");
        return chain;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        if (((C1773870w9W) aLambdaS972S0100000_35.l0).getExposureCompensationEnable()) {
            ((C1773870w9W) aLambdaS972S0100000_35.l0).LIZ(fFloatValue, fFloatValue2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        JSONObject msg = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        ((SCXRenderProcessIpcProviderImpl) aLambdaS972S0100000_35.l0).sendMsgToMain(msg, (IpcBaseCallback) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        String eventName = (String) obj;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ((RTCEngineModule) aLambdaS972S0100000_35.l0).onRtcEngineStateChange(eventName, (JSONObject) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        String eventName = (String) obj;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ((RTCEngineModule) aLambdaS972S0100000_35.l0).onRtcEngineStateChange(eventName, (JSONObject) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        String id = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(id, "id");
        ((InspireVideoCoverController) aLambdaS972S0100000_35.l0).LJI = id;
        ((InspireVideoCoverController) aLambdaS972S0100000_35.l0).LJFF = iIntValue;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        Exception it = (Exception) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        ((AbsCanvasRenderer.OnInitListener) aLambdaS972S0100000_35.l0).onFail(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        Exception it = (Exception) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        ((AbsCanvasRenderer.OnInitListener) aLambdaS972S0100000_35.l0).onFail(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        String name;
        C1773540w8z data = (C1773540w8z) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFilterSwitched: ");
        FilterBean filterBean = data.LIZ;
        if (filterBean != null) {
            name = filterBean.getName();
        } else {
            name = null;
        }
        sb.append(name);
        C1771850w6G.LJIIIZ(StringBuilderCache.release(sb));
        ((NowCameraFilterComponent) aLambdaS972S0100000_35.l0).LIZLLL(data.LIZ, 1000L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        VideoPublishInfo it = (VideoPublishInfo) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        ((VideoStickersMarkersProcessor) aLambdaS972S0100000_35.l0).getClass();
        return Chain.Companion.create().map(new ALambdaS972S0100000_35(it, 19));
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        float fFloatValue;
        Integer num = (Integer) obj;
        Float f = (Float) obj2;
        if (num != null && f != null) {
            C1910030zh8 c1910030zh8 = (C1910030zh8) aLambdaS972S0100000_35.l0;
            Paint paint = new Paint();
            C1910030zh8 c1910030zh82 = (C1910030zh8) aLambdaS972S0100000_35.l0;
            paint.setColor(num.intValue());
            float[] fArr = c1910030zh82.LJIILL;
            if (fArr != null && fArr.length != 0) {
                fFloatValue = f.floatValue() * 2;
            } else {
                fFloatValue = f.floatValue();
            }
            paint.setStrokeWidth(fFloatValue);
            paint.setStyle(Paint.Style.STROKE);
            paint.setAntiAlias(true);
            c1910030zh8.LJIIZILJ = paint;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (str != null && str.length() != 0) {
            ((NaviRenderView) ((ProfileNaviPublishFragment) aLambdaS972S0100000_35.l0)._$_findCachedViewById(R.id.u7e)).setStickerPath(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (!zBooleanValue && ((NaviRenderView) ((ProfileNaviPublishFragment) aLambdaS972S0100000_35.l0)._$_findCachedViewById(R.id.u7e)).f7816m) {
            ProfileNaviPublishFragment profileNaviPublishFragment = (ProfileNaviPublishFragment) aLambdaS972S0100000_35.l0;
            profileNaviPublishFragment.getClass();
            C2186281Aad.LIZ("停止录制");
            ((NaviRenderView) profileNaviPublishFragment._$_findCachedViewById(R.id.u7e)).LJIIJ(new C2186611AbA(profileNaviPublishFragment));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        float fFloatValue;
        Integer num = (Integer) obj;
        Float f = (Float) obj2;
        if (num != null && f != null) {
            C1910050zhA c1910050zhA = (C1910050zhA) aLambdaS972S0100000_35.l0;
            Paint paint = new Paint();
            C1910050zhA c1910050zhA2 = (C1910050zhA) aLambdaS972S0100000_35.l0;
            paint.setColor(num.intValue());
            float[] fArr = c1910050zhA2.LJIILL;
            if (fArr != null && fArr.length != 0) {
                fFloatValue = f.floatValue() * 2;
            } else {
                fFloatValue = f.floatValue();
            }
            paint.setStrokeWidth(fFloatValue);
            paint.setStyle(Paint.Style.STROKE);
            paint.setAntiAlias(true);
            c1910050zhA.LJIIZILJ = paint;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        JSONObject msg = (JSONObject) obj;
        IpcBaseCallback<String> ipcBaseCallback = (IpcBaseCallback) obj2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            SCXRenderProcessIpcProvider sCXRenderProcessIpcProvider = ((SCGameEngineProxy) aLambdaS972S0100000_35.l0).LJII;
            if (sCXRenderProcessIpcProvider != null) {
                sCXRenderProcessIpcProvider.sendMsgToGame(msg, ipcBaseCallback);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.scx.eng.sc.SCGameEngineProxy$msgSender$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C19802412Tb.LIZJ("SCGameEngineProxy", "sendMsgToGame", e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        String strValueOf = String.valueOf(((C1809000x4B) aLambdaS972S0100000_35.l0).LJ);
        C1809000x4B c1809000x4B = (C1809000x4B) aLambdaS972S0100000_35.l0;
        String str = c1809000x4B.LIZ;
        String str2 = c1809000x4B.LIZIZ;
        if (str2 == null) {
            str2 = "";
        }
        return new C2227861C1l(strValueOf, str, str2, String.valueOf(c1809000x4B.LJFF), String.valueOf(((C1809000x4B) aLambdaS972S0100000_35.l0).LJI), ((C1809000x4B) aLambdaS972S0100000_35.l0).LJII);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$36(kotlin.jvm.internal.ALambdaS972S0100000_35 r2, java.lang.Object r3, java.lang.Object r4) {
        /*
            com.bytedance.bdp.appbase.chain.Flow r3 = (com.bytedance.bdp.appbase.chain.Flow) r3
            com.bytedance.bdp.appbase.netapi.base.NetResult r4 = (com.bytedance.bdp.appbase.netapi.base.NetResult) r4
            java.lang.String r0 = "$this$map"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "param"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            T r1 = r4.data
            if (r1 == 0) goto L1d
            java.lang.Object r0 = r2.l0
            X.0wOZ r0 = (X.InterfaceC1783200wOZ) r0
            r0.result(r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L26
        L1d:
            java.lang.Object r1 = r2.l0
            X.0wOZ r1 = (X.InterfaceC1783200wOZ) r1
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.result(r0)
        L26:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS972S0100000_35.invoke$36(kotlin.jvm.internal.ALambdaS972S0100000_35, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        WindowCaptureFrameReader windowCaptureFrameReader = (WindowCaptureFrameReader) aLambdaS972S0100000_35.l0;
        synchronized (windowCaptureFrameReader.LJI) {
            windowCaptureFrameReader.LJII = false;
            QmiHandler.removeCallbacksAndMessages2(windowCaptureFrameReader.LIZJ, null);
            C1774160w9z c1774160w9z = windowCaptureFrameReader.LIZ;
            if (c1774160w9z != null) {
                c1774160w9z.LIZ.post(new RunnableC1774170wA0(c1774160w9z));
                windowCaptureFrameReader.LIZ = null;
            }
            C1774220wA5.LIZ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        String name;
        C1773540w8z data = (C1773540w8z) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFilterSwitched: ");
        FilterBean filterBean = data.LIZ;
        if (filterBean != null) {
            name = filterBean.getName();
        } else {
            name = null;
        }
        sb.append(name);
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        ((MomentFilterWidget) aLambdaS972S0100000_35.l0).LJ(data.LIZ, 1000L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Object mLock = ((CustomerProcessFrameReader) aLambdaS972S0100000_35.l0).getMLock();
        CustomerProcessFrameReader customerProcessFrameReader = (CustomerProcessFrameReader) aLambdaS972S0100000_35.l0;
        synchronized (mLock) {
            customerProcessFrameReader.setReading(false);
            QmiHandler.removeCallbacksAndMessages2(customerProcessFrameReader.mCustomerHandler, null);
            LiveCastImageDecoder liveCastImageDecoder = customerProcessFrameReader.mImageReader;
            if (liveCastImageDecoder != null) {
                liveCastImageDecoder.close();
                customerProcessFrameReader.mImageReader = null;
            }
            LiveCastCache.INSTANCE.clear();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        VideoProcessPipeline videoProcessPipeline = (VideoProcessPipeline) aLambdaS972S0100000_35.l0;
        videoProcessPipeline.getClass();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("requestVideoMessage");
        return chainCreate.join(new ALambdaS611S0200000_35(videoProcessPipeline, (VideoProcessPipeline<Object, Object>) obj2, (Object) 3)).join(new ALambdaS611S0200000_35(obj2, videoProcessPipeline, (VideoProcessPipeline<Object, Object>) 6));
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        Flow catchCancel = (Flow) obj;
        CancelEvent it = (CancelEvent) obj2;
        Intrinsics.checkNotNullParameter(catchCancel, "$this$catchCancel");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.e("miniapp_video_process_VideoProcessPipeline", "pipeline canceled");
        ((VideoProcessPipeline) aLambdaS972S0100000_35.l0).LIZIZ.onCancel();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        VideoProcessError error = (VideoProcessError) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(error, "error");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pipeline failed, errorMsg: ");
        sb.append(error.getErrorMsg());
        BdpLogger.e("miniapp_video_process_VideoProcessPipeline", StringBuilderCache.release(sb));
        ((VideoProcessPipeline) aLambdaS972S0100000_35.l0).LIZIZ.LIZ(error);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(map, "$this$map");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("anchorError: ");
        sb.append(zBooleanValue);
        BdpLogger.e("miniapp_video_process_VideoAnchorProcessor", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            VideoPublishInfo videoPublishInfo = (VideoPublishInfo) aLambdaS972S0100000_35.l0;
            return videoPublishInfo.copy(videoPublishInfo.appInfo, videoPublishInfo.from, videoPublishInfo.title, videoPublishInfo.videoPath, videoPublishInfo.taskIds, videoPublishInfo.videoDuration, videoPublishInfo.textStickers, videoPublishInfo.hashtagStickers, videoPublishInfo.mentionStickers, videoPublishInfo.customStickers, videoPublishInfo.mentionTitleMarkers, videoPublishInfo.hashtagTitleMarkers, videoPublishInfo.getExtraInfo().dismissMicroAppAnchor().toString());
        }
        return (VideoPublishInfo) aLambdaS972S0100000_35.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        int size;
        Flow map = (Flow) obj;
        VideoPublishInfo it = (VideoPublishInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        ((VideoStickersMarkersProcessor) aLambdaS972S0100000_35.l0).getClass();
        ArrayList mentionStickers = it.getMentionStickers();
        if (mentionStickers != null) {
            if (mentionStickers.size() > 5) {
                List<MentionSticker> listSubList = mentionStickers.subList(0, 5);
                ArrayList arrayList = new ArrayList();
                CollectionsKt.toCollection(listSubList, arrayList);
                mentionStickers = arrayList;
            }
        } else {
            mentionStickers = null;
        }
        ArrayList mentionTitleMarkers = it.getMentionTitleMarkers();
        if (mentionTitleMarkers != null) {
            if (mentionStickers != null) {
                size = mentionStickers.size();
            } else {
                size = 0;
            }
            int i = 5 - size;
            if (mentionTitleMarkers.size() > i) {
                List<MentionTitleMarker> listSubList2 = mentionTitleMarkers.subList(0, i);
                ArrayList arrayList2 = new ArrayList();
                CollectionsKt.toCollection(listSubList2, arrayList2);
                mentionTitleMarkers = arrayList2;
            }
        } else {
            mentionTitleMarkers = null;
        }
        return it.copy(it.appInfo, it.from, it.title, it.videoPath, it.taskIds, it.videoDuration, it.textStickers, it.hashtagStickers, mentionStickers, it.customStickers, mentionTitleMarkers, it.hashtagTitleMarkers, it.extra);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        int size;
        Flow map = (Flow) obj;
        VideoPublishInfo it = (VideoPublishInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        ((VideoStickersMarkersProcessor) aLambdaS972S0100000_35.l0).getClass();
        ArrayList hashtagStickers = it.getHashtagStickers();
        if (hashtagStickers != null) {
            if (hashtagStickers.size() > 5) {
                List<HashtagSticker> listSubList = hashtagStickers.subList(0, 5);
                ArrayList arrayList = new ArrayList();
                CollectionsKt.toCollection(listSubList, arrayList);
                hashtagStickers = arrayList;
            }
        } else {
            hashtagStickers = null;
        }
        ArrayList hashtagTitleMarkers = it.getHashtagTitleMarkers();
        if (hashtagTitleMarkers != null) {
            if (hashtagStickers != null) {
                size = hashtagStickers.size();
            } else {
                size = 0;
            }
            int i = 5 - size;
            if (hashtagTitleMarkers.size() > i) {
                List<HashtagTitleMarker> listSubList2 = hashtagTitleMarkers.subList(0, i);
                ArrayList arrayList2 = new ArrayList();
                CollectionsKt.toCollection(listSubList2, arrayList2);
                hashtagTitleMarkers = arrayList2;
            }
        } else {
            hashtagTitleMarkers = null;
        }
        return it.copy(it.appInfo, it.from, it.title, it.videoPath, it.taskIds, it.videoDuration, it.textStickers, hashtagStickers, it.mentionStickers, it.customStickers, it.mentionTitleMarkers, hashtagTitleMarkers, it.extra);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        VideoPublishInfo it = (VideoPublishInfo) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        VideoStickersMarkersProcessor videoStickersMarkersProcessor = (VideoStickersMarkersProcessor) aLambdaS972S0100000_35.l0;
        videoStickersMarkersProcessor.getClass();
        ArrayList arrayList = new ArrayList();
        return Chain.Companion.create().asList(new ALambdaS949S0100000_12(it, 6)).eachJoin(new ALambdaS611S0200000_35(videoStickersMarkersProcessor, (VideoStickersMarkersProcessor) arrayList, (ArrayList<CustomSticker>) 23)).map(new ALambdaS611S0200000_35(it, (VideoPublishInfo) arrayList, (ArrayList<CustomSticker>) 24));
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        VideoPublishInfo it = (VideoPublishInfo) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        VideoStickersMarkersProcessor videoStickersMarkersProcessor = (VideoStickersMarkersProcessor) aLambdaS972S0100000_35.l0;
        videoStickersMarkersProcessor.getClass();
        Chain<Object> chainCreate = Chain.Companion.create();
        List<MentionSticker> mentionStickers = it.getMentionStickers();
        if (mentionStickers != null) {
            for (MentionSticker mentionSticker : mentionStickers) {
                chainCreate = chainCreate.join(new ALambdaS350S0300000_35(mentionSticker, videoStickersMarkersProcessor, it, 5)).map(new ALambdaS949S0100000_12(mentionSticker, 4));
            }
        }
        List<MentionTitleMarker> mentionTitleMarkers = it.getMentionTitleMarkers();
        if (mentionTitleMarkers != null) {
            for (MentionTitleMarker mentionTitleMarker : mentionTitleMarkers) {
                chainCreate = chainCreate.join(new ALambdaS350S0300000_35(videoStickersMarkersProcessor, it, mentionTitleMarker, 6)).map(new ALambdaS949S0100000_12(mentionTitleMarker, 5));
            }
        }
        return chainCreate.map(new ALambdaS972S0100000_35(it, 12));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        String name;
        C1773540w8z data = (C1773540w8z) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("afterFilterSwitched : ");
        FilterBean filterBean = data.LIZ;
        if (filterBean != null) {
            name = filterBean.getName();
        } else {
            name = null;
        }
        sb.append(name);
        C1771850w6G.LJIIIZ(StringBuilderCache.release(sb));
        NowCameraFilterComponent nowCameraFilterComponent = (NowCameraFilterComponent) aLambdaS972S0100000_35.l0;
        nowCameraFilterComponent.f5251m = data;
        nowCameraFilterComponent.LIZJ(data.LIZ, true);
        IMomentFilterController iMomentFilterControllerLIZIZ = ((NowCameraFilterComponent) aLambdaS972S0100000_35.l0).LIZIZ();
        if (iMomentFilterControllerLIZIZ != null) {
            iMomentFilterControllerLIZIZ.setFilter(data.LIZ, ((NowCameraFilterComponent) aLambdaS972S0100000_35.l0).n);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        boolean z;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ((ProfileNaviPublishFragment) aLambdaS972S0100000_35.l0)._$_findCachedViewById(R.id.rzp).setVisibility(8);
        } else {
            ((TextView) ((ProfileNaviPublishFragment) aLambdaS972S0100000_35.l0)._$_findCachedViewById(R.id.rzm)).setText(it);
            ((ProfileNaviPublishFragment) aLambdaS972S0100000_35.l0)._$_findCachedViewById(R.id.rzp).setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        String str;
        CompoundButton compoundButton = (CompoundButton) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(compoundButton, "switch");
        if (zBooleanValue) {
            SystemPermissionUtils.LJIIIIZZ((FragmentActivity) aLambdaS972S0100000_35.l0, IMomentPrivacyPermissionService.MomentPermissionScene.SET_MOMENT_SAVE_LOCAL_BY_AUTO, AFLambdaS333S0000000_35.get$arr$(29), new ALambdaS866S0100000_35(compoundButton, 75));
        }
        C1772360w75.LIZ.storeBoolean("save_local_when_publish", zBooleanValue);
        C1772060w6b.LIZ.getClass();
        C942780aX3 c942780aX3 = new C942780aX3();
        String str2 = "on";
        if (!zBooleanValue) {
            str = "on";
        } else {
            str = "off";
        }
        C940680aTf c940680aTf = InterfaceC940690aTg.LIZ;
        c942780aX3.LJ("from_status", str, c940680aTf);
        if (!zBooleanValue) {
            str2 = "off";
        }
        c942780aX3.LJ("to_status", str2, c940680aTf);
        c942780aX3.LJ("content_type", "moment", c940680aTf);
        C1771900w6L.LIZ("click_moment_auto_save", c942780aX3.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String msg = (String) obj2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue != 3) {
                    if (iIntValue != 4) {
                        if (iIntValue != 6) {
                            if (iIntValue == 7) {
                                ((OperateFeedbackLogApiHandler) aLambdaS972S0100000_35.l0).callbackInternalError(msg);
                            }
                        } else {
                            ((OperateFeedbackLogApiHandler) aLambdaS972S0100000_35.l0).callbackInvalidParam(msg);
                        }
                    } else {
                        ((OperateFeedbackLogApiHandler) aLambdaS972S0100000_35.l0).callbackNotLogin();
                    }
                } else {
                    ((OperateFeedbackLogApiHandler) aLambdaS972S0100000_35.l0).callbackMethodClosed();
                }
            } else {
                ((OperateFeedbackLogApiHandler) aLambdaS972S0100000_35.l0).callbackWriteLogsFailed(msg);
            }
        } else {
            ((OperateFeedbackLogApiHandler) aLambdaS972S0100000_35.l0).callbackOk();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        Boolean bool = (Boolean) param.data;
        if (bool != null) {
            ApiCheckFollowStateHandler apiCheckFollowStateHandler = (ApiCheckFollowStateHandler) aLambdaS972S0100000_35.l0;
            boolean zBooleanValue = bool.booleanValue();
            AbsCheckFollowStateApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsCheckFollowStateApiHandler.CallbackParamBuilder.create();
            callbackParamBuilderCreate.result(Boolean.valueOf(zBooleanValue));
            apiCheckFollowStateHandler.callbackOk(callbackParamBuilderCreate.build());
        } else {
            Throwable exc = param.errInfo.tr;
            if (exc == null) {
                exc = new Exception(param.errInfo.msg);
            }
            ((ApiCheckFollowStateHandler) aLambdaS972S0100000_35.l0).callbackNativeException(exc);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        List<C1808600x3X> param = (List) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        AncServiceImpl ancServiceImpl = (AncServiceImpl) aLambdaS972S0100000_35.l0;
        for (C1808600x3X c1808600x3X : param) {
            if (!C1808610x3Y.LIZIZ(c1808600x3X.LJIIIIZZ)) {
                if (c1808600x3X.LIZIZ != AncType.NOR.getType() && c1808600x3X.LIZIZ != AncType.NOR_GLOBAL.getType()) {
                    ancServiceImpl.linkedList.addLast(c1808600x3X);
                } else if (c1808600x3X.LIZJ > 0) {
                    ancServiceImpl.linkedList.addLast(c1808600x3X);
                }
            }
        }
        ((AncServiceImpl) aLambdaS972S0100000_35.l0).showAnnouncementDialog();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        Flow each = (Flow) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(each, "$this$each");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("push to new surface count:");
        sb.append(iIntValue);
        BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb));
        WindowCaptureFrameReader windowCaptureFrameReader = (WindowCaptureFrameReader) aLambdaS972S0100000_35.l0;
        C1774200wA3 c1774200wA3 = windowCaptureFrameReader.LJIIIIZZ;
        Rect rect = windowCaptureFrameReader.LJFF;
        if (rect == null) {
            rect = new Rect();
        }
        synchronized (c1774200wA3) {
            Bitmap bitmap = c1774200wA3.LIZIZ;
            if (bitmap != null) {
                c1774200wA3.LIZIZ(bitmap, rect);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        String name;
        C1773540w8z data = (C1773540w8z) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("afterFilterSwitched : ");
        FilterBean filterBean = data.LIZ;
        if (filterBean != null) {
            name = filterBean.getName();
        } else {
            name = null;
        }
        sb.append(name);
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        MomentFilterWidget momentFilterWidget = (MomentFilterWidget) aLambdaS972S0100000_35.l0;
        momentFilterWidget.l = data;
        momentFilterWidget.LIZLLL(data.LIZ, true);
        IMomentFilterController iMomentFilterControllerLIZJ = ((MomentFilterWidget) aLambdaS972S0100000_35.l0).LIZJ();
        if (iMomentFilterControllerLIZJ != null) {
            ((C1374660lld) iMomentFilterControllerLIZJ).setFilter(data.LIZ, ((MomentFilterWidget) aLambdaS972S0100000_35.l0).o);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        Exception e = (Exception) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(e, "e");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load audio error, msg=");
        sb.append(e.getMessage());
        BdpLogger.logOrToast("SonicAudioLoaderServiceI", StringBuilderCache.release(sb), e);
        ((SonicAudioLoaderService.ISonicAudioLoaderListener) aLambdaS972S0100000_35.l0).onError(new Error(e.getMessage()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        Flow each = (Flow) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(each, "$this$each");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("push to new surface count:");
        sb.append(iIntValue);
        BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb));
        FrameWriter frameWriter = ((CustomerProcessFrameReader) aLambdaS972S0100000_35.l0).getFrameWriter();
        Rect mRect = ((CustomerProcessFrameReader) aLambdaS972S0100000_35.l0).getMRect();
        if (mRect == null) {
            mRect = new Rect();
        }
        frameWriter.tryPushSnapshotFrame(mRect);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object it) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof Boolean) {
            if (((Boolean) it).booleanValue()) {
                ((InterfaceC1807920x2R) aLambdaS972S0100000_35.l0).onSuccess();
            } else {
                ((InterfaceC1807920x2R) aLambdaS972S0100000_35.l0).onCancel();
            }
        } else if (it instanceof VideoPublishCallbackData) {
            ((InterfaceC1807920x2R) aLambdaS972S0100000_35.l0).onSuccess(it);
        } else if (it instanceof VideoProcessError) {
            ((InterfaceC1807920x2R) aLambdaS972S0100000_35.l0).LIZ((VideoProcessError) it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) throws JSONException {
        boolean z;
        Flow map = (Flow) obj;
        VideoPublishInfo it = (VideoPublishInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        VideoPublishInfo.VideoPublishExtraInfo extraInfo = it.getExtraInfo();
        if (C490050J3o.LIZ(it.getFrom(), it.getAppInfo().getAppId()) && (it.getExtraInfo().getAnchorType() == AnchorType.POI || it.getExtraInfo().getAppType() == 1)) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isPaiDouyinTestEnable: ");
        sb.append(z);
        BdpLogger.i("miniapp_video_process_VideoAnchorProcessor", StringBuilderCache.release(sb));
        VideoPublishInfo.VideoPublishExtraInfo paiDouyinTestEnable = extraInfo.setPaiDouyinTestEnable(z);
        boolean zHasAllSelfMountPermission = paiDouyinTestEnable.hasAllSelfMountPermission();
        VideoPublishInfo.VideoPublishExtraInfo videoPublishExtraInfoDismissMicroAppAnchor = paiDouyinTestEnable;
        if (!zHasAllSelfMountPermission) {
            boolean zHasTalentTasks = paiDouyinTestEnable.hasTalentTasks();
            videoPublishExtraInfoDismissMicroAppAnchor = paiDouyinTestEnable;
            if (zHasTalentTasks) {
                BdpLogger.w("miniapp_video_process_VideoAnchorProcessor", "dismissMicroAppAnchor");
                videoPublishExtraInfoDismissMicroAppAnchor = paiDouyinTestEnable.dismissMicroAppAnchor();
            }
        }
        C1807690x24 c1807690x24 = (C1807690x24) aLambdaS972S0100000_35.l0;
        BdpAppContext appContext = c1807690x24.LIZ;
        videoPublishExtraInfoDismissMicroAppAnchor.toJSON();
        String originPath = videoPublishExtraInfoDismissMicroAppAnchor.getMicroAppAnchorInfo().getAnchorPath();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(originPath, "originPath");
        c1807690x24.LIZIZ.getClass();
        return it.copy(it.appInfo, it.from, it.title, it.videoPath, it.taskIds, it.videoDuration, it.textStickers, it.hashtagStickers, it.mentionStickers, it.customStickers, it.mentionTitleMarkers, it.hashtagTitleMarkers, videoPublishExtraInfoDismissMicroAppAnchor.setMicroAppAnchorPath(originPath).toString());
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        JSONArray jSONArrayOptJSONArray = ((VideoPublishInfo) aLambdaS972S0100000_35.l0).getExtraInfo().optJSONArray("user_list");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            String title = ((VideoPublishInfo) aLambdaS972S0100000_35.l0).getTitle();
            if (title == null) {
                title = "";
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            boolean z = false;
            int i = 0;
            while (i < length) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    String uid = jSONObjectOptJSONObject.optString("uid");
                    String nickname = jSONObjectOptJSONObject.optString("nickname");
                    if (!TextUtils.isEmpty(uid) && !TextUtils.isEmpty(nickname) && StringsKt__StringsKt.contains$default(title, "%s", z, 2, (Object) null)) {
                        MentionTitleMarker mentionTitleMarker = new MentionTitleMarker();
                        mentionTitleMarker.setStart(StringsKt__StringsKt.indexOf$default((CharSequence) title, "%s", 0, false, 6, (Object) null));
                        Intrinsics.checkNotNullExpressionValue(uid, "uid");
                        mentionTitleMarker.setUserId(uid);
                        Intrinsics.checkNotNullExpressionValue(nickname, "nickname");
                        mentionTitleMarker.setNickname(nickname);
                        arrayList.add(mentionTitleMarker);
                        title = StringsKt__StringsKt.removeRange((CharSequence) title, mentionTitleMarker.getStart(), mentionTitleMarker.getStart() + 2).toString();
                    }
                }
                i++;
                z = false;
            }
            VideoPublishInfo videoPublishInfo = (VideoPublishInfo) aLambdaS972S0100000_35.l0;
            ArrayList arrayList2 = new ArrayList();
            List<MentionTitleMarker> mentionTitleMarkers = ((VideoPublishInfo) aLambdaS972S0100000_35.l0).getMentionTitleMarkers();
            if (mentionTitleMarkers == null) {
                mentionTitleMarkers = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList2.addAll(mentionTitleMarkers);
            arrayList2.addAll(arrayList);
            return videoPublishInfo.copy(videoPublishInfo.appInfo, videoPublishInfo.from, title, videoPublishInfo.videoPath, videoPublishInfo.taskIds, videoPublishInfo.videoDuration, videoPublishInfo.textStickers, videoPublishInfo.hashtagStickers, videoPublishInfo.mentionStickers, videoPublishInfo.customStickers, arrayList2, videoPublishInfo.hashtagTitleMarkers, videoPublishInfo.extra);
        }
        return (VideoPublishInfo) aLambdaS972S0100000_35.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        String title;
        int iOptInt;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        VideoPublishInfo videoPublishInfo = (VideoPublishInfo) aLambdaS972S0100000_35.l0;
        JSONObject jSONObjectLIZIZ = C1807940x2T.LIZIZ();
        if (jSONObjectLIZIZ != null && jSONObjectLIZIZ.optInt("open") == 1 && (title = ((VideoPublishInfo) aLambdaS972S0100000_35.l0).getTitle()) != null) {
            int length = title.length();
            JSONObject jSONObjectLIZIZ2 = C1807940x2T.LIZIZ();
            int iOptInt2 = 60;
            if (jSONObjectLIZIZ2 != null) {
                iOptInt = jSONObjectLIZIZ2.optInt("title_length");
            } else {
                iOptInt = 60;
            }
            if (length > iOptInt) {
                BdpLogger.i("miniapp_video_process_VideoTitleProcessor", "video title clip");
                JSONObject jSONObjectLIZIZ3 = C1807940x2T.LIZIZ();
                if (jSONObjectLIZIZ3 != null) {
                    iOptInt2 = jSONObjectLIZIZ3.optInt("title_length");
                }
                title = title.substring(0, iOptInt2);
                Intrinsics.checkNotNullExpressionValue(title, "substring(...)");
            }
        } else {
            title = null;
        }
        return videoPublishInfo.copy(videoPublishInfo.appInfo, videoPublishInfo.from, title, videoPublishInfo.videoPath, videoPublishInfo.taskIds, videoPublishInfo.videoDuration, videoPublishInfo.textStickers, videoPublishInfo.hashtagStickers, videoPublishInfo.mentionStickers, videoPublishInfo.customStickers, videoPublishInfo.mentionTitleMarkers, videoPublishInfo.hashtagTitleMarkers, videoPublishInfo.extra);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        DataFetchResult result = (DataFetchResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.isSuccess()) {
            RemoveFromFavoritesApiHandler removeFromFavoritesApiHandler = (RemoveFromFavoritesApiHandler) aLambdaS972S0100000_35.l0;
            C1798730wnc c1798730wnc = new C1798730wnc();
            Object data = result.getData();
            if (data == null) {
                data = new JSONObject();
            }
            c1798730wnc.LIZ.put("response", data);
            removeFromFavoritesApiHandler.callbackOk(c1798730wnc.LIZ);
        } else if (result.isCustomerBizError() && result.getData() != null) {
            RemoveFromFavoritesApiHandler removeFromFavoritesApiHandler2 = (RemoveFromFavoritesApiHandler) aLambdaS972S0100000_35.l0;
            ApiCallbackData.Builder.Companion companion = ApiCallbackData.Builder.Companion;
            String apiName = removeFromFavoritesApiHandler2.getApiName();
            String errMsg = result.getErrMsg();
            if (errMsg == null) {
                errMsg = "";
            }
            ApiCallbackData.Builder builderCreateFail = companion.createFail(apiName, CallbackDataHelper.internalErrorExtraInfo(errMsg), 10401, 91, "F");
            C1798730wnc c1798730wnc2 = new C1798730wnc();
            Object data2 = result.getData();
            Intrinsics.checkNotNull(data2);
            c1798730wnc2.LIZ.put("response", data2);
            builderCreateFail.responseData(c1798730wnc2.LIZ);
            removeFromFavoritesApiHandler2.callbackData(builderCreateFail.build());
        } else {
            RemoveFromFavoritesApiHandler removeFromFavoritesApiHandler3 = (RemoveFromFavoritesApiHandler) aLambdaS972S0100000_35.l0;
            removeFromFavoritesApiHandler3.callbackData(removeFromFavoritesApiHandler3.buildCommonError(result));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        DataFetchResult result = (DataFetchResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.isSuccess()) {
            SortFavoritesApiHandler sortFavoritesApiHandler = (SortFavoritesApiHandler) aLambdaS972S0100000_35.l0;
            C1798740wnd c1798740wnd = new C1798740wnd();
            Object data = result.getData();
            if (data == null) {
                data = new JSONObject();
            }
            c1798740wnd.LIZ.put("response", data);
            sortFavoritesApiHandler.callbackOk(c1798740wnd.LIZ);
        } else if (result.isCustomerBizError() && result.getData() != null) {
            SortFavoritesApiHandler sortFavoritesApiHandler2 = (SortFavoritesApiHandler) aLambdaS972S0100000_35.l0;
            ApiCallbackData.Builder.Companion companion = ApiCallbackData.Builder.Companion;
            String apiName = sortFavoritesApiHandler2.getApiName();
            String errMsg = result.getErrMsg();
            if (errMsg == null) {
                errMsg = "";
            }
            ApiCallbackData.Builder builderCreateFail = companion.createFail(apiName, CallbackDataHelper.internalErrorExtraInfo(errMsg), 10401, 91, "F");
            C1798740wnd c1798740wnd2 = new C1798740wnd();
            Object data2 = result.getData();
            Intrinsics.checkNotNull(data2);
            c1798740wnd2.LIZ.put("response", data2);
            builderCreateFail.responseData(c1798740wnd2.LIZ);
            sortFavoritesApiHandler2.callbackData(builderCreateFail.build());
        } else {
            SortFavoritesApiHandler sortFavoritesApiHandler3 = (SortFavoritesApiHandler) aLambdaS972S0100000_35.l0;
            sortFavoritesApiHandler3.callbackData(sortFavoritesApiHandler3.buildCommonError(result));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        BdpImageService bdpImageService = (BdpImageService) BdpManager.getInst().getService(BdpImageService.class);
        Application application = ((LiveInteractButton) aLambdaS972S0100000_35.l0).LIZIZ;
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions((Uri) obj2);
        LiveInteractButton liveInteractButton = (LiveInteractButton) aLambdaS972S0100000_35.l0;
        bdpLoadImageOptions.targetView = liveInteractButton.LJI;
        String strOptString = liveInteractButton.LIZJ.LIZIZ.optString("objectFit", "contain");
        Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(OBJ…_FIT, OBJECT_FIT_CONTAIN)");
        int iHashCode = strOptString.hashCode();
        if (iHashCode != 3143043) {
            if (iHashCode != 94852023) {
                if (iHashCode == 951526612 && strOptString.equals("contain")) {
                    bdpLoadImageOptions.isCenterInside = true;
                }
            } else if (strOptString.equals("cover")) {
                bdpLoadImageOptions.isCenterCrop = true;
                bdpLoadImageOptions.resize(liveInteractButton.LJI.getWidth(), liveInteractButton.LJI.getHeight());
            }
        } else if (strOptString.equals("fill")) {
            bdpLoadImageOptions.isFitXY = true;
            bdpLoadImageOptions.bitmapAngle = liveInteractButton.LIZJ.LIZ();
        }
        bdpLoadImageOptions.bitmapLoadCallBack = new BdpBitmapLoadCallback() { // from class: X.0wjo
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public final void onSuccess() {
                BdpLogger.i("LiveInteractButton", "load image success");
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public final void onFail(Exception exc) {
                BdpLogger.i("LiveInteractButton", "load image fail, e=", exc);
            }
        };
        bdpImageService.loadImage(application, bdpLoadImageOptions);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        BdpPoiInfo headerInfo = (BdpPoiInfo) obj;
        List<? extends BdpPoiInfo> list = (List) obj2;
        Intrinsics.checkNotNullParameter(headerInfo, "headerInfo");
        Intrinsics.checkNotNullParameter(list, "list");
        AppbrandChooseLocationActivity appbrandChooseLocationActivity = (AppbrandChooseLocationActivity) aLambdaS972S0100000_35.l0;
        appbrandChooseLocationActivity.selectPoi = headerInfo;
        if (appbrandChooseLocationActivity.poiOnly) {
            PoiListAdapter poiListAdapter = appbrandChooseLocationActivity.poiListAdapter;
            List<? extends BdpPoiInfo> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            mutableList.add(0, headerInfo);
            AppbrandChooseLocationActivity appbrandChooseLocationActivity2 = (AppbrandChooseLocationActivity) aLambdaS972S0100000_35.l0;
            Iterator<T> it = mutableList.iterator();
            while (it.hasNext()) {
                ((BdpPoiInfo) it.next()).distanceInMeter = (long) appbrandChooseLocationActivity2.getDistanceToUser(headerInfo.latLng);
            }
            poiListAdapter.setPoiInfoList(mutableList);
        } else {
            headerInfo.distanceInMeter = (long) appbrandChooseLocationActivity.getDistanceToUser(headerInfo.latLng);
            AppbrandChooseLocationActivity appbrandChooseLocationActivity3 = (AppbrandChooseLocationActivity) aLambdaS972S0100000_35.l0;
            appbrandChooseLocationActivity3.setQueryCurLocationResult(new Pair<>(Integer.valueOf(appbrandChooseLocationActivity3.queryTaskId), headerInfo));
            AppbrandChooseLocationActivity appbrandChooseLocationActivity4 = (AppbrandChooseLocationActivity) aLambdaS972S0100000_35.l0;
            PoiListAdapter poiListAdapter2 = appbrandChooseLocationActivity4.poiListAdapter;
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                ((BdpPoiInfo) it2.next()).distanceInMeter = (long) appbrandChooseLocationActivity4.getDistanceToUser(headerInfo.latLng);
            }
            poiListAdapter2.setPoiInfoList(list);
        }
        ((AppbrandChooseLocationActivity) aLambdaS972S0100000_35.l0).moveToPoint(headerInfo.latLng, false, false);
        AppbrandChooseLocationActivity appbrandChooseLocationActivity5 = (AppbrandChooseLocationActivity) aLambdaS972S0100000_35.l0;
        appbrandChooseLocationActivity5.transitionScene(appbrandChooseLocationActivity5.getSCENE_NORMAL());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS972S0100000_35 aLambdaS972S0100000_35, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        SingleCameraDeviceInfo info = (SingleCameraDeviceInfo) obj2;
        Intrinsics.checkNotNullParameter(info, "info");
        MomentShootViewModel momentShootViewModel = (MomentShootViewModel) aLambdaS972S0100000_35.l0;
        momentShootViewModel.getClass();
        if (iIntValue == 1 && info.getCameraFacing() == MomentCameraFacing.BACK && ((ArrayList) momentShootViewModel.b).isEmpty()) {
            if (info.getSupportWideAngle() && MomentShootViewModel.al1().LIZLLL()) {
                ((ArrayList) momentShootViewModel.b).add(Float.valueOf(0.5f));
            }
            boolean zLIZJ = false;
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(1.0f), Float.valueOf(2.0f), Float.valueOf(3.0f)});
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : listListOf) {
                if (((Number) obj3).floatValue() <= info.getMaxZoomFactor()) {
                    arrayList.add(obj3);
                }
            }
            ((ArrayList) momentShootViewModel.b).addAll(arrayList);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init back cameraZoom: ");
            sb.append(info.getSupportWideAngle());
            sb.append(", ");
            sb.append(info.getMaxZoomFactor());
            C1771850w6G.LJII(StringBuilderCache.release(sb));
            if (!MomentShootViewModel.q) {
                MomentShootViewModel.q = true;
                C942780aX3 c942780aX3 = new C942780aX3();
                c942780aX3.LJFF("enable_wide_angle", info.getSupportWideAngle());
                c942780aX3.LIZJ(Float.valueOf(info.getMaxZoomFactor()), "max_zoom");
                Map<String, String> map = c942780aX3.LIZ;
                Intrinsics.checkNotNull(map);
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(MapsKt___MapsKt.toList(map), null, null, null, 0, null, (MomentShootViewModel$mobDeviceCameraInfo$msg$1) new Function1<Pair<? extends String, ? extends String>, CharSequence>() { // from class: com.ss.android.ugc.closefriends.camera.shoot.MomentShootViewModel$mobDeviceCameraInfo$msg$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ CharSequence invoke(Pair<? extends String, ? extends String> pair) {
                        Pair<? extends String, ? extends String> it = pair;
                        Intrinsics.checkNotNullParameter(it, "it");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(it.getFirst());
                        sb2.append(':');
                        sb2.append(it.getSecond());
                        return StringBuilderCache.release(sb2);
                    }
                }, 31, null);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("shoot page, on device info query, ");
                sb2.append(strJoinToString$default);
                C1773740w9J.LIZ(StringBuilderCache.release(sb2));
                C1771900w6L.LIZ("rd_moment_camera_info", map);
            }
            float fLIZIZ = C1771140w57.LIZIZ();
            if (!momentShootViewModel.p && fLIZIZ > 1.0f && ((ArrayList) momentShootViewModel.b).contains(Float.valueOf(fLIZIZ))) {
                momentShootViewModel.p = true;
                CloseFriendsCameraController closeFriendsCameraController = momentShootViewModel.l;
                if (closeFriendsCameraController != null) {
                    zLIZJ = closeFriendsCameraController.LIZJ();
                }
                momentShootViewModel.c.postValue(Float.valueOf(fLIZIZ));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("set default zoom: ");
                sb3.append(fLIZIZ);
                sb3.append(", isRunning:");
                sb3.append(zLIZJ);
                C1771850w6G.LJII(StringBuilderCache.release(sb3));
            }
            momentShootViewModel.d.postValue(Boolean.valueOf(!((ArrayList) momentShootViewModel.b).isEmpty()));
        }
        return Unit.INSTANCE;
    }
}
