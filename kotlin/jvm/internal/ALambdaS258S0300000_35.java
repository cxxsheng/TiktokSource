package kotlin.jvm.internal;

import X.C1544500qBZ;
import X.C1761410vpQ;
import X.C1770500w45;
import X.C1770510w46;
import X.C1771900w6L;
import X.C1772090w6e;
import X.C1782890wO4;
import X.C1783220wOb;
import X.C1783230wOc;
import X.C1791470wbu;
import X.C1797010wkq;
import X.C21505118z8;
import X.C705580RfF;
import X.InterfaceC1791490wbw;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.publish.NowCameraPublishView;
import com.bytedance.alligator.tools.now.camera.publish.NowPublishViewModel;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback;
import com.bytedance.creativex.litecam.media.LiteCamVEMediaController;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsOperateRtcEngineApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.rtc.OperateRtcEngineApiHandler;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.sonic.base.SonicApp;
import com.bytedance.sonic.canvas.SonicCanvasService;
import com.bytedance.sonic.canvas.SonicView;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.he.jsbinding.JsScopedContext;
import com.ss.android.mannor.ability.feedback.IFeedbackApi;
import com.ss.android.ugc.asve.recorder.media.VEMediaController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.runtime.widget.PinchImageView;
import com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$initMannor$6$createRetrofit$1;
import com.ss.android.ugc.aweme.services.camera.IMomentCamera;
import com.ss.android.ugc.aweme.services.camera.IMomentCameraImCallback;
import com.ss.android.ugc.aweme.services.camera.MomentCameraFacing;
import com.ss.android.ugc.aweme.services.camera.MomentShootInfo;
import com.ss.android.ugc.aweme.services.camera.PublishMediaType;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage;
import com.ss.android.ugc.closefriends.camera.publish.MomentPublishViewModel;
import com.ss.android.ugc.closefriends.camera.shoot.MomentShootViewModel;
import com.ss.android.ugc.closefriends.camera.shoot.album.IMAlbumWidget;
import com.ss.android.ugc.closefriends.camera.shoot.album.MomentAlbumWidget;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.ImCameraFragment;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.ImPublishView;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.ImShootView;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.RandomAnimViewModel;
import com.ss.android.ugc.closefriends.camera.utils.CloseUtils;
import com.ss.android.ugc.closefriends.camera.viewmodel.MomentCameraStageViewModel;
import com.ss.android.ugc.closefriends.editor.MomentEdit;
import com.ss.android.ugc.gamora.recorder.inspire.InspireVideoCoverController;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VERecorder;
import com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer;
import com.tt.miniapp.component.nativeview.canvas.Canvas;
import com.tt.miniapp.component.nativeview.canvas.SonicCanvasRenderer;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class ALambdaS258S0300000_35 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS258S0300000_35(Bitmap bitmap, NowCameraPublishView nowCameraPublishView, Matrix matrix, int i) {
        super(1);
        this.$t = i;
        this.l0 = bitmap;
        this.l2 = nowCameraPublishView;
        this.l1 = matrix;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS258S0300000_35(FragmentActivity fragmentActivity, StyleTextView styleTextView, ImShootView imShootView, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = styleTextView;
        this.l2 = imShootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS258S0300000_35(LiteCamVEMediaController liteCamVEMediaController, LiteCamVEMediaController liteCamVEMediaController2, Function1<? super Integer, Unit> function1, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = liteCamVEMediaController;
        this.l0 = liteCamVEMediaController2;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS258S0300000_35(EventMapBuilder eventMapBuilder, InspireVideoCoverController inspireVideoCoverController, C1797010wkq c1797010wkq, int i) {
        super(1);
        this.$t = i;
        this.l0 = eventMapBuilder;
        this.l2 = inspireVideoCoverController;
        this.l1 = c1797010wkq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS258S0300000_35(IMAlbumWidget iMAlbumWidget, Context context, Fragment fragment, int i) {
        super(1);
        this.$t = i;
        this.l2 = iMAlbumWidget;
        this.l0 = context;
        this.l1 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS258S0300000_35(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, OnInvitePanelCallback onInvitePanelCallback, int i) {
        super(1);
        this.$t = i;
        this.l1 = booleanRef;
        this.l2 = booleanRef2;
        this.l0 = onInvitePanelCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS258S0300000_35(Ref.ObjectRef objectRef, Ref.ObjectRef<ApiCallbackData> objectRef2, OperateRtcEngineApiHandler operateRtcEngineApiHandler, AbsOperateRtcEngineApiHandler.ParamParser paramParser) {
        super(1);
        this.$t = paramParser;
        this.l0 = objectRef;
        this.l2 = objectRef2;
        this.l1 = operateRtcEngineApiHandler;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS258S0300000_35 aLambdaS258S0300000_35, Object obj) {
        C1772090w6e c1772090w6e;
        ((Boolean) obj).booleanValue();
        Bitmap bitmap = (Bitmap) aLambdaS258S0300000_35.l0;
        if (bitmap != null) {
            NowCameraPublishView nowCameraPublishView = (NowCameraPublishView) aLambdaS258S0300000_35.l2;
            Matrix matrix = (Matrix) aLambdaS258S0300000_35.l1;
            NowPublishViewModel nowPublishViewModel = nowCameraPublishView.f5243t;
            if (nowPublishViewModel != null) {
                nowPublishViewModel.dl1(bitmap);
            }
            NowPublishViewModel nowPublishViewModel2 = nowCameraPublishView.f5243t;
            if (nowPublishViewModel2 != null && (c1772090w6e = nowPublishViewModel2.f) != null) {
                nowCameraPublishView.LJIILJJIL(c1772090w6e, false);
            }
            PinchImageView ivPhotoEditPreview = nowCameraPublishView.getIvPhotoEditPreview();
            if (ivPhotoEditPreview != null) {
                ivPhotoEditPreview.LJIIZILJ(matrix);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS258S0300000_35 aLambdaS258S0300000_35, Object obj) {
        C1761410vpQ c1761410vpQ;
        ((Number) obj).intValue();
        VERecorder vERecorder = ((LiteCamVEMediaController) aLambdaS258S0300000_35.l2).LIZ;
        Function1 function1 = (Function1) aLambdaS258S0300000_35.l0;
        if (function1 != null) {
            c1761410vpQ = new C1761410vpQ(function1);
        } else {
            c1761410vpQ = null;
        }
        vERecorder.LIZIZ.deleteLastFrag(c1761410vpQ);
        Function0 function0 = (Function0) aLambdaS258S0300000_35.l1;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS258S0300000_35 aLambdaS258S0300000_35, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderNewBuilder = (EventMapBuilder) aLambdaS258S0300000_35.l0;
        if (eventMapBuilderNewBuilder == null) {
            eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        }
        InspireVideoCoverController inspireVideoCoverController = (InspireVideoCoverController) aLambdaS258S0300000_35.l2;
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C1797010wkq c1797010wkq = (C1797010wkq) aLambdaS258S0300000_35.l1;
        inspireVideoCoverController.getClass();
        InspireVideoCoverController.LIZ(eventMapBuilderNewBuilder, c1797010wkq);
        creativeMobEvent.appendParam(eventMapBuilderNewBuilder.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS258S0300000_35 aLambdaS258S0300000_35, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderNewBuilder = (EventMapBuilder) aLambdaS258S0300000_35.l0;
        if (eventMapBuilderNewBuilder == null) {
            eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        }
        InspireVideoCoverController inspireVideoCoverController = (InspireVideoCoverController) aLambdaS258S0300000_35.l2;
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C1797010wkq c1797010wkq = (C1797010wkq) aLambdaS258S0300000_35.l1;
        inspireVideoCoverController.getClass();
        InspireVideoCoverController.LIZ(eventMapBuilderNewBuilder, c1797010wkq);
        creativeMobEvent.appendParam(eventMapBuilderNewBuilder.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS258S0300000_35 aLambdaS258S0300000_35, Object obj) {
        SonicCanvasService sonicCanvasService;
        JsScopedContext it = (JsScopedContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SonicApp sonicApp = ((SonicCanvasRenderer) aLambdaS258S0300000_35.l2).mSonicApp;
        if (sonicApp != null && (sonicCanvasService = (SonicCanvasService) sonicApp.getService(SonicCanvasService.class)) != null) {
            sonicCanvasService.addView((SonicView) aLambdaS258S0300000_35.l1);
        }
        ((Canvas.AddViewResultListener) aLambdaS258S0300000_35.l0).onSuccess(Long.parseLong(((SonicView) aLambdaS258S0300000_35.l1).getId()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS258S0300000_35 aLambdaS258S0300000_35, Object obj) {
        SonicCanvasService sonicCanvasService;
        JsScopedContext it = (JsScopedContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SonicApp sonicApp = ((SonicCanvasRenderer) aLambdaS258S0300000_35.l2).mSonicApp;
        if (sonicApp != null && (sonicCanvasService = (SonicCanvasService) sonicApp.getService(SonicCanvasService.class)) != null) {
            sonicCanvasService.addView((SonicView) aLambdaS258S0300000_35.l1);
        }
        ((Canvas.AddViewResultListener) aLambdaS258S0300000_35.l0).onSuccess(Long.parseLong(((SonicView) aLambdaS258S0300000_35.l1).getId()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS258S0300000_35 aLambdaS258S0300000_35, Object obj) {
        SonicCanvasService sonicCanvasService;
        JsScopedContext it = (JsScopedContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SonicApp sonicApp = ((SonicCanvasRenderer) aLambdaS258S0300000_35.l2).mSonicApp;
        if (sonicApp != null && (sonicCanvasService = (SonicCanvasService) sonicApp.getService(SonicCanvasService.class)) != null) {
            sonicCanvasService.addView((SonicView) aLambdaS258S0300000_35.l1);
        }
        ((Canvas.AddViewResultListener) aLambdaS258S0300000_35.l0).onSuccess(Long.parseLong(((SonicView) aLambdaS258S0300000_35.l1).getId()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS258S0300000_35 aLambdaS258S0300000_35, Object obj) {
        SonicCanvasService sonicCanvasService;
        JsScopedContext it = (JsScopedContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SonicApp sonicApp = ((SonicCanvasRenderer) aLambdaS258S0300000_35.l2).mSonicApp;
        if (sonicApp != null && (sonicCanvasService = (SonicCanvasService) sonicApp.getService(SonicCanvasService.class)) != null) {
            sonicCanvasService.addView((SonicView) aLambdaS258S0300000_35.l1);
        }
        ((Canvas.AddViewResultListener) aLambdaS258S0300000_35.l0).onSuccess(Long.parseLong(((SonicView) aLambdaS258S0300000_35.l1).getId()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS258S0300000_35 aLambdaS258S0300000_35, Object obj) {
        SonicCanvasService sonicCanvasService;
        JsScopedContext it = (JsScopedContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SonicApp sonicApp = ((SonicCanvasRenderer) aLambdaS258S0300000_35.l2).mSonicApp;
        if (sonicApp != null && (sonicCanvasService = (SonicCanvasService) sonicApp.getService(SonicCanvasService.class)) != null) {
            sonicCanvasService.LIZJ((SonicView) aLambdaS258S0300000_35.l1);
        }
        AbsCanvasRenderer.RemoveResultListener removeResultListener = (AbsCanvasRenderer.RemoveResultListener) aLambdaS258S0300000_35.l0;
        if (removeResultListener != null) {
            removeResultListener.onSuccess();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS258S0300000_35 aLambdaS258S0300000_35, Object obj) {
        ((Number) obj).intValue();
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZIZ()) {
            C705580RfF.LIZ.logD("CameraKit deleteLastFrag async=0");
            ((VEMediaController) aLambdaS258S0300000_35.l2).LIZ.LIZIZ.deleteLastFrag();
        } else {
            VERecorder vERecorder = ((VEMediaController) aLambdaS258S0300000_35.l2).LIZ;
            final Function1 function1 = (Function1) aLambdaS258S0300000_35.l0;
            vERecorder.LIZIZ.deleteLastFrag(new VEListener.VECallListener() { // from class: X.0Rtf
                @Override // com.ss.android.vesdk.VEListener.VECallListener
                public final void onDone(int i) {
                    C705580RfF c705580RfF = C705580RfF.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CameraKit deleteLastFrag async=1, ret=");
                    sb.append(i);
                    c705580RfF.logD(StringBuilderCache.release(sb));
                    Function1<Integer, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Integer.valueOf(i));
                    }
                }
            });
        }
        Function0 function0 = (Function0) aLambdaS258S0300000_35.l1;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS258S0300000_35 aLambdaS258S0300000_35, Object obj) {
        OnInvitePanelCallback onInvitePanelCallback;
        Throwable th = (Throwable) obj;
        ((Ref.BooleanRef) aLambdaS258S0300000_35.l1).element = true;
        if (((Ref.BooleanRef) aLambdaS258S0300000_35.l2).element && (onInvitePanelCallback = (OnInvitePanelCallback) aLambdaS258S0300000_35.l0) != null) {
            onInvitePanelCallback.onInviteFail("invite fail");
        }
        BdpLogger.e("SocialInvite", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS258S0300000_35 aLambdaS258S0300000_35, Object obj) {
        OnInvitePanelCallback onInvitePanelCallback;
        Throwable th = (Throwable) obj;
        ((Ref.BooleanRef) aLambdaS258S0300000_35.l1).element = true;
        if (((Ref.BooleanRef) aLambdaS258S0300000_35.l2).element && (onInvitePanelCallback = (OnInvitePanelCallback) aLambdaS258S0300000_35.l0) != null) {
            onInvitePanelCallback.onInviteFail("invite fail");
        }
        BdpLogger.e("SocialInvite", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS258S0300000_35 aLambdaS258S0300000_35, Object obj) {
        ((Boolean) obj).booleanValue();
        if (((MomentCameraFacing) aLambdaS258S0300000_35.l1) == MomentCameraFacing.BACK_WIDE) {
            ((IMomentCamera) aLambdaS258S0300000_35.l0).getCameraSetting().getBackSetting().resetZoom();
        }
        ((MomentShootViewModel) aLambdaS258S0300000_35.l2).j.LIZ(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS258S0300000_35 aLambdaS258S0300000_35, Object obj) {
        FragmentActivity fragmentActivity;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1771900w6L.LIZ.onEventV3("close_friends_moment_upload");
        IMAlbumWidget iMAlbumWidget = (IMAlbumWidget) aLambdaS258S0300000_35.l2;
        iMAlbumWidget.h = true;
        Context context = (Context) aLambdaS258S0300000_35.l0;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            CloseUtils.LJFF(fragmentActivity, new ALambdaS309S0300000_35(iMAlbumWidget, fragmentActivity, (Fragment) aLambdaS258S0300000_35.l1, 27));
        }
        ((IMAlbumWidget) aLambdaS258S0300000_35.l2).h = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS258S0300000_35 aLambdaS258S0300000_35, Object obj) throws JSONException {
        String videoPath;
        MomentPublishViewModel viewModel;
        MomentEdit momentEdit;
        String str;
        String str2;
        Integer videoType;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ImPublishView imPublishView = (ImPublishView) aLambdaS258S0300000_35.l2;
        MomentShootInfo momentShootInfo = (MomentShootInfo) aLambdaS258S0300000_35.l1;
        MomentPublishViewModel momentPublishViewModel = (MomentPublishViewModel) aLambdaS258S0300000_35.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("play video: ");
        PublishMediaType sourceType = null;
        if (momentShootInfo != null) {
            videoPath = momentShootInfo.getVideoPath();
        } else {
            videoPath = null;
        }
        sb.append(videoPath);
        sb.append(" success");
        StringBuilderCache.release(sb);
        if (zBooleanValue) {
            String str3 = C1770500w45.LIZ;
            long jCurrentTimeMillis = System.currentTimeMillis();
            MomentShootInfo momentShootInfo2 = momentPublishViewModel.d;
            if (momentShootInfo2 != null && (videoType = momentShootInfo2.getVideoType()) != null && videoType.intValue() == 0) {
                str = UGCMonitor.TYPE_VIDEO;
            } else {
                str = UGCMonitor.TYPE_PHOTO;
            }
            MomentShootInfo momentShootInfo3 = momentPublishViewModel.d;
            if (momentShootInfo3 != null) {
                sourceType = momentShootInfo3.getSourceType();
            }
            if (sourceType == PublishMediaType.CONTENT_TYPE_UPLOAD_SINGLE_PICTURE) {
                str2 = "upload";
            } else {
                str2 = "shoot";
            }
            C1770500w45.LIZ(new C1770510w46(jCurrentTimeMillis, str, str2));
        }
        if (imPublishView.H && zBooleanValue && (viewModel = imPublishView.getViewModel()) != null && (momentEdit = viewModel.p) != null) {
            momentEdit.pause();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS258S0300000_35 aLambdaS258S0300000_35, Object obj) {
        MomentPageStage momentPageStage;
        if (CloseUtils.LIZLLL((FragmentActivity) aLambdaS258S0300000_35.l0)) {
            ((StyleTextView) aLambdaS258S0300000_35.l1).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((ImShootView) aLambdaS258S0300000_35.l2).getContext().getResources(), R.color.TextReverse));
            ((StyleTextView) aLambdaS258S0300000_35.l1).setClickable(false);
        }
        ImShootView imShootView = (ImShootView) aLambdaS258S0300000_35.l2;
        MomentCameraStageViewModel momentCameraStageViewModel = imShootView.f13787m;
        if (momentCameraStageViewModel != null) {
            momentPageStage = momentCameraStageViewModel.b;
        } else {
            momentPageStage = null;
        }
        if (momentPageStage == MomentPageStage.SHOOT && imShootView.LJIILIIL()) {
            ((ImShootView) aLambdaS258S0300000_35.l2).LJIILLIIL();
            ((ImShootView) aLambdaS258S0300000_35.l2).LJIILL("permission grant");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS258S0300000_35 aLambdaS258S0300000_35, Object obj) {
        List<Bitmap> it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RandomAnimViewModel randomAnimViewModel = (RandomAnimViewModel) aLambdaS258S0300000_35.l2;
        randomAnimViewModel.j = false;
        if (!randomAnimViewModel.e) {
            randomAnimViewModel.c = new Triple<>((Pair) aLambdaS258S0300000_35.l1, (List) aLambdaS258S0300000_35.l0, randomAnimViewModel.bl1(it));
            RandomAnimViewModel randomAnimViewModel2 = (RandomAnimViewModel) aLambdaS258S0300000_35.l2;
            randomAnimViewModel2.f.setValue(randomAnimViewModel2.c);
        }
        Function0<Unit> function0 = ((RandomAnimViewModel) aLambdaS258S0300000_35.l2).k;
        if (function0 != null) {
            function0.invoke();
        }
        ((RandomAnimViewModel) aLambdaS258S0300000_35.l2).k = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS258S0300000_35 aLambdaS258S0300000_35, Object obj) {
        FragmentActivity fragmentActivity;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MomentAlbumWidget momentAlbumWidget = (MomentAlbumWidget) aLambdaS258S0300000_35.l2;
        if (!momentAlbumWidget.f) {
            momentAlbumWidget.f = true;
            Fragment fragment = (Fragment) aLambdaS258S0300000_35.l1;
            if (fragment instanceof ImCameraFragment) {
                HashMap map = new HashMap();
                map.put("is_random", "0");
                IMomentCameraImCallback iMomentCameraImCallback = ((ImCameraFragment) fragment).p;
                if (iMomentCameraImCallback != null) {
                    IMomentCameraImCallback.DefaultImpls.tryMob$default(iMomentCameraImCallback, "im_click_upload_entrance", map, false, 4, null);
                }
            }
            C1771900w6L.LIZ.onEventV3("close_friends_moment_upload");
            Context context = (Context) aLambdaS258S0300000_35.l0;
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                CloseUtils.LJFF(fragmentActivity, new ALambdaS309S0300000_35((MomentAlbumWidget) aLambdaS258S0300000_35.l2, fragmentActivity, (Fragment) aLambdaS258S0300000_35.l1, 28));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData] */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData] */
    /* JADX WARN: Type inference failed for: r0v26, types: [T, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData] */
    /* JADX WARN: Type inference failed for: r0v32, types: [T, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData] */
    /* JADX WARN: Type inference failed for: r0v42, types: [T, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS258S0300000_35 aLambdaS258S0300000_35, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue != 0) {
            if (iIntValue != 21100) {
                if (iIntValue != 21103) {
                    if (iIntValue != 21104) {
                        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS258S0300000_35.l0;
                        ApiCallbackData.Builder.Companion companion = ApiCallbackData.Builder.Companion;
                        String apiName = ((OperateRtcEngineApiHandler) aLambdaS258S0300000_35.l2).getApiName();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("call rtc operation fail, sdk api return errorCode = ");
                        sb.append(iIntValue);
                        objectRef.element = companion.createFail(apiName, StringBuilderCache.release(sb), 102).build();
                        if (Intrinsics.areEqual("joinRoom", ((AbsOperateRtcEngineApiHandler.ParamParser) aLambdaS258S0300000_35.l1).getType())) {
                            Ref.ObjectRef objectRef2 = (Ref.ObjectRef) aLambdaS258S0300000_35.l0;
                            String apiName2 = ((OperateRtcEngineApiHandler) aLambdaS258S0300000_35.l2).getApiName();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("join room params error, result = ");
                            sb2.append(iIntValue);
                            objectRef2.element = companion.createFail(apiName2, StringBuilderCache.release(sb2), 103).build();
                        }
                    } else {
                        Ref.ObjectRef objectRef3 = (Ref.ObjectRef) aLambdaS258S0300000_35.l0;
                        ApiCallbackData.Builder.Companion companion2 = ApiCallbackData.Builder.Companion;
                        String apiName3 = ((OperateRtcEngineApiHandler) aLambdaS258S0300000_35.l2).getApiName();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("params error, result = ");
                        sb3.append(iIntValue);
                        objectRef3.element = companion2.createFail(apiName3, StringBuilderCache.release(sb3), 103).build();
                    }
                } else {
                    ((Ref.ObjectRef) aLambdaS258S0300000_35.l0).element = ((OperateRtcEngineApiHandler) aLambdaS258S0300000_35.l2).buildSystemAuthDeny();
                }
            } else {
                ((Ref.ObjectRef) aLambdaS258S0300000_35.l0).element = ApiCallbackData.Builder.Companion.createFail(((OperateRtcEngineApiHandler) aLambdaS258S0300000_35.l2).getApiName(), "rtc engine not ready, need to call tt.getRtcEngine first", 101).build();
            }
        } else {
            ((Ref.ObjectRef) aLambdaS258S0300000_35.l0).element = ApiCallbackData.Builder.Companion.createOk(((OperateRtcEngineApiHandler) aLambdaS258S0300000_35.l2).getApiName(), null).build();
        }
        ((OperateRtcEngineApiHandler) aLambdaS258S0300000_35.l2).callbackData((ApiCallbackData) ((Ref.ObjectRef) aLambdaS258S0300000_35.l0).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS258S0300000_35 aLambdaS258S0300000_35, Object obj) throws JSONException {
        int iIntValue;
        String deviceId;
        String versionName;
        Integer numValueOf;
        long jLongValue;
        IFeedbackApi iFeedbackApi;
        C1782890wO4 callbackParams = (C1782890wO4) obj;
        Intrinsics.checkNotNullParameter(callbackParams, "callbackParams");
        Integer num = callbackParams.LIZJ;
        if (num == null) {
            iIntValue = 0;
        } else {
            iIntValue = num.intValue();
        }
        String str = callbackParams.LIZLLL;
        if (str == null) {
            str = "";
        }
        C1783230wOc c1783230wOc = (C1783230wOc) aLambdaS258S0300000_35.l1;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("content_type", "ad");
        jSONObject2.put("report_from", "mannor");
        jSONObject2.put("report_type_id", iIntValue);
        jSONObject2.put("report_type_name", str);
        jSONObject2.put("text", str);
        jSONObject2.put("platform", "android");
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        JsonObject jsonObject = null;
        if (iHostContextDepend == null) {
            deviceId = null;
        } else {
            deviceId = iHostContextDepend.getDeviceId();
        }
        jSONObject2.put("device_id", deviceId);
        C21505118z8 c21505118z8 = C21505118z8.LIZ;
        c21505118z8.LIZ();
        IHostContextDepend iHostContextDepend2 = C1544500qBZ.LIZLLL;
        if (iHostContextDepend2 == null) {
            versionName = null;
        } else {
            versionName = iHostContextDepend2.getVersionName();
        }
        jSONObject2.put("version", versionName);
        IHostContextDepend iHostContextDepend3 = C1544500qBZ.LIZLLL;
        if (iHostContextDepend3 == null) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(iHostContextDepend3.getAppId());
        }
        jSONObject2.put("aid", numValueOf);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("log_extra", c1783230wOc.LIZ);
        Long l = c1783230wOc.LIZIZ;
        if (l == null) {
            jLongValue = 0;
        } else {
            jLongValue = l.longValue();
        }
        jSONObject3.put("cid", jLongValue);
        jSONObject2.put(MiPushMessage.KEY_EXTRA, jSONObject3);
        c21505118z8.LIZ();
        jSONObject.put("origin", (Object) null);
        jSONObject.put("data", jSONObject2);
        InterfaceC1791490wbw interfaceC1791490wbwLIZ = C1791470wbu.LIZ();
        if (interfaceC1791490wbwLIZ != null && (iFeedbackApi = (IFeedbackApi) ((BdpMannorAdServiceImpl$initMannor$6$createRetrofit$1) interfaceC1791490wbwLIZ).LIZ(IFeedbackApi.class)) != null) {
            JsonElement jsonElement = GsonProtectorUtils.parse(new JsonParser(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            if (jsonElement instanceof JsonObject) {
                jsonObject = (JsonObject) jsonElement;
            }
            Call<String> callDoPostJson = iFeedbackApi.doPostJson("/api/ad/v1/report/feedback/", jsonObject, null, null, true);
            if (callDoPostJson != null) {
                callDoPostJson.enqueue(new Callback<String>() { // from class: X.02SP
                    @Override // com.bytedance.retrofit2.Callback
                    public final void onFailure(Call<String> call, Throwable t2) {
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(t2, "t");
                    }

                    @Override // com.bytedance.retrofit2.Callback
                    public final void onResponse(Call<String> call, SsResponse<String> response) {
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(response, "response");
                    }
                });
            }
        }
        C1783220wOb.LIZ((Dialog) aLambdaS258S0300000_35.l0, (Function1) aLambdaS258S0300000_35.l2, callbackParams);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS258S0300000_35(RandomAnimViewModel randomAnimViewModel, RandomAnimViewModel randomAnimViewModel2, Pair<String, String> pair, List<String> list) {
        super(1);
        this.$t = list;
        this.l2 = randomAnimViewModel;
        this.l1 = randomAnimViewModel2;
        this.l0 = pair;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS258S0300000_35(SonicCanvasRenderer sonicCanvasRenderer, SonicView sonicView, AbsCanvasRenderer.RemoveResultListener removeResultListener, int i) {
        super(1);
        this.$t = i;
        this.l2 = sonicCanvasRenderer;
        this.l1 = sonicView;
        this.l0 = removeResultListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS258S0300000_35(SonicCanvasRenderer sonicCanvasRenderer, SonicView sonicView, Canvas.AddViewResultListener addViewResultListener, int i) {
        super(1);
        this.$t = i;
        this.l2 = sonicCanvasRenderer;
        this.l1 = sonicView;
        this.l0 = addViewResultListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS258S0300000_35(MomentAlbumWidget momentAlbumWidget, Fragment fragment, Context context, int i) {
        super(1);
        this.$t = i;
        this.l2 = momentAlbumWidget;
        this.l1 = fragment;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS258S0300000_35(ImPublishView imPublishView, MomentShootInfo momentShootInfo, MomentPublishViewModel momentPublishViewModel, int i) {
        super(1);
        this.$t = i;
        this.l2 = imPublishView;
        this.l1 = momentShootInfo;
        this.l0 = momentPublishViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS258S0300000_35(VEMediaController vEMediaController, VEMediaController vEMediaController2, Function0<Unit> function0, Function1<? super Integer, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = vEMediaController;
        this.l1 = vEMediaController2;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS258S0300000_35(MomentCameraFacing momentCameraFacing, IMomentCamera iMomentCamera, MomentShootViewModel momentShootViewModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = momentCameraFacing;
        this.l0 = iMomentCamera;
        this.l2 = momentShootViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS258S0300000_35(C1783230wOc c1783230wOc, C1783230wOc c1783230wOc2, Dialog dialog, Function1<? super C1782890wO4, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = c1783230wOc;
        this.l0 = c1783230wOc2;
        this.l2 = dialog;
    }
}
