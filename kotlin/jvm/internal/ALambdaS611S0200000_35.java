package kotlin.jvm.internal;

import X.AbstractC1808180x2r;
import X.C1771950w6Q;
import X.C1795780wir;
import X.C1795790wis;
import X.C1797010wkq;
import X.C1807630x1y;
import X.C1807640x1z;
import X.C1807690x24;
import X.C1807700x25;
import X.C1807720x27;
import X.C1807730x28;
import X.C1808600x3X;
import X.C424230GdW;
import X.C478000Ii3;
import X.C478020Ii5;
import X.C479190Ijy;
import X.InterfaceC1797070wkw;
import X.InterfaceC1806500x09;
import X.InterfaceC1807680x23;
import X.InterfaceC1807920x2R;
import X.InterfaceC1808200x2t;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.LinearLayout;
import androidx.core.view.MotionEventCompat;
import com.bytedance.alligator.tools.now.camera.publish.NowPublishViewModel;
import com.bytedance.alligator.tools.now.camera.shoot.album.NowCameraAlbumComponent;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.app.miniapp.bdpservice.IClipManager;
import com.bytedance.bdp.app.miniapp.bdpservice.anchor.BdpAnchorService;
import com.bytedance.bdp.app.miniapp.bdpservice.sonic.BdpSonicInitService;
import com.bytedance.bdp.app.miniapp.krypton.KryptonCanvasRenderer;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.video.BdpPublishVideoConfig;
import com.bytedance.bdp.app.miniapp.se.video.BdpVideoProcessService;
import com.bytedance.bdp.app.miniapp.se.video.ChannelBlockError;
import com.bytedance.bdp.app.miniapp.se.video.CutTemplateIdUnavailableError;
import com.bytedance.bdp.app.miniapp.se.video.SceneNotSupportError;
import com.bytedance.bdp.app.miniapp.se.video.StickerIdAndCutTemplateIdBothExistError;
import com.bytedance.bdp.app.miniapp.se.video.StickerIdUnavailableError;
import com.bytedance.bdp.app.miniapp.se.video.VideoProcessCommonError;
import com.bytedance.bdp.app.miniapp.se.video.VideoProcessError;
import com.bytedance.bdp.app.miniapp.se.video.VideoProcessPipeline;
import com.bytedance.bdp.app.miniapp.se.video.anchor.AnchorType;
import com.bytedance.bdp.app.miniapp.se.video.model.VideoExtraInfo;
import com.bytedance.bdp.app.miniapp.se.video.mount.model.VideoMountInfo;
import com.bytedance.bdp.app.miniapp.se.video.publish.VideoPublishRequester;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.VideoPublishCallbackData;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.VideoPublishInfo;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.sticker.CustomSticker;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.sticker.HashtagSticker;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.sticker.MentionSticker;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.sticker.Sticker;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.sticker.TextSticker;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.titlemarker.HashtagTitleMarker;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.titlemarker.MentionTitleMarker;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.titlemarker.TitleMarker;
import com.bytedance.bdp.app.miniapp.se.video.publish.processor.VideoStickersMarkersProcessor;
import com.bytedance.bdp.app.miniapp.se.video.utils.CheckFilePathError;
import com.bytedance.bdp.app.miniapp.se.video.utils.FileUtil;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.HandlerThreadUtil;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.NetResultHelper;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.cpapi.impl.handler.media.video.CreatePreloadVideoTaskApiHandler;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sonic.base.SonicApp;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsScopedContext;
import com.lynx.canvas.Krypton;
import com.lynx.canvas.KryptonApp;
import com.lynx.canvas.KryptonCompat;
import com.lynx.canvas.KryptonFeatureFlag;
import com.minigame.merge.miniapp.game.announcement.AncServiceImpl;
import com.minigame.merge.miniapp.game.announcement.p018enum.AncType;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.miniapp.bdp.service.openfence.BdpOpenInterceptor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.recorder.inspire.InspireVideoCoverController;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.base.activity.ActivityServiceInterface;
import com.tt.miniapp.business.media.cut.AbsClipManager;
import com.tt.miniapp.card.MiniAppCardService;
import com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer;
import com.tt.miniapp.component.nativeview.canvas.SonicCanvasRenderer;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.permission.ui.PhoneNumberAuthViewV2;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.share.ShareExperimentHelper;
import com.tt.miniapp.suffixmeta.SuffixMetaUtil;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS181S0400000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class ALambdaS611S0200000_35 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS611S0200000_35(C479190Ijy c479190Ijy, C1807690x24 c1807690x24, int i) {
        super(2);
        this.$t = i;
        this.l0 = c479190Ijy;
        this.l1 = c1807690x24;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS611S0200000_35(C1807700x25 c1807700x25, VideoPublishInfo videoPublishInfo, int i) {
        super(2);
        this.$t = i;
        this.l1 = c1807700x25;
        this.l0 = videoPublishInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS611S0200000_35(C1807720x27 c1807720x27, VideoMountInfo videoMountInfo, int i) {
        super(2);
        this.$t = i;
        this.l1 = c1807720x27;
        this.l0 = videoMountInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS611S0200000_35(AbstractC1808180x2r abstractC1808180x2r, AbstractC1808180x2r<T, CallbackData> abstractC1808180x2r2, VideoProcessPipeline<T, CallbackData> videoProcessPipeline) {
        super(2);
        this.$t = videoProcessPipeline;
        this.l0 = abstractC1808180x2r;
        this.l1 = abstractC1808180x2r2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS611S0200000_35(VideoProcessPipeline videoProcessPipeline, VideoProcessPipeline<Object, Object> videoProcessPipeline2, C479190Ijy c479190Ijy) {
        super(2);
        this.$t = c479190Ijy;
        this.l1 = videoProcessPipeline;
        this.l0 = videoProcessPipeline2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS611S0200000_35(VideoProcessPipeline videoProcessPipeline, VideoProcessPipeline<Object, Object> videoProcessPipeline2, Object obj) {
        super(2);
        this.$t = obj;
        this.l1 = videoProcessPipeline;
        this.l0 = videoProcessPipeline2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS611S0200000_35(VideoMountInfo videoMountInfo, C1807720x27 c1807720x27, int i) {
        super(2);
        this.$t = i;
        this.l0 = videoMountInfo;
        this.l1 = c1807720x27;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS611S0200000_35(VideoPublishInfo videoPublishInfo, C1807640x1z c1807640x1z, int i) {
        super(2);
        this.$t = i;
        this.l0 = videoPublishInfo;
        this.l1 = c1807640x1z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS611S0200000_35(VideoPublishInfo videoPublishInfo, C1807690x24 c1807690x24, int i) {
        super(2);
        this.$t = i;
        this.l0 = videoPublishInfo;
        this.l1 = c1807690x24;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS611S0200000_35(VideoPublishInfo videoPublishInfo, VideoStickersMarkersProcessor videoStickersMarkersProcessor, int i) {
        super(2);
        this.$t = i;
        this.l0 = videoPublishInfo;
        this.l1 = videoStickersMarkersProcessor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS611S0200000_35(VideoPublishInfo videoPublishInfo, VideoPublishInfo videoPublishInfo2, ArrayList<CustomSticker> arrayList) {
        super(2);
        this.$t = arrayList;
        this.l1 = videoPublishInfo;
        this.l0 = videoPublishInfo2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS611S0200000_35(VideoStickersMarkersProcessor videoStickersMarkersProcessor, VideoStickersMarkersProcessor videoStickersMarkersProcessor2, ArrayList<CustomSticker> arrayList) {
        super(2);
        this.$t = arrayList;
        this.l1 = videoStickersMarkersProcessor;
        this.l0 = videoStickersMarkersProcessor2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS611S0200000_35(ApiInvokeInfo apiInvokeInfo, CreatePreloadVideoTaskApiHandler createPreloadVideoTaskApiHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = apiInvokeInfo;
        this.l1 = createPreloadVideoTaskApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS611S0200000_35(AncServiceImpl ancServiceImpl, AncServiceImpl ancServiceImpl2, Ref.ObjectRef<String> objectRef) {
        super(2);
        this.$t = objectRef;
        this.l1 = ancServiceImpl;
        this.l0 = ancServiceImpl2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS611S0200000_35(BdpOpenInterceptor.InterceptorChain interceptorChain, SchemaInfo schemaInfo, int i) {
        super(2);
        this.$t = i;
        this.l0 = interceptorChain;
        this.l1 = schemaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS611S0200000_35(SonicCanvasRenderer sonicCanvasRenderer, AbsCanvasRenderer.OnInitListener onInitListener, int i) {
        super(2);
        this.$t = i;
        this.l1 = sonicCanvasRenderer;
        this.l0 = onInitListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS611S0200000_35(Object obj, Object obj2, VideoProcessPipeline<Object, Object> videoProcessPipeline) {
        super(2);
        this.$t = videoProcessPipeline;
        this.l0 = obj;
        this.l1 = obj2;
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS611S0200000_35(C1807730x28 c1807730x28, VideoMountInfo videoMountInfo, int i) {
        super(2);
        this.$t = i;
        this.l1 = c1807730x28;
        this.l0 = videoMountInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS611S0200000_35(NowPublishViewModel nowPublishViewModel, NowPublishViewModel nowPublishViewModel2, Function1<? super Boolean, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l1 = nowPublishViewModel;
        this.l0 = nowPublishViewModel2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS611S0200000_35 aLambdaS611S0200000_35, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        VideoProcessPipeline videoProcessPipeline = (VideoProcessPipeline) aLambdaS611S0200000_35.l1;
        Object obj3 = aLambdaS611S0200000_35.l0;
        videoProcessPipeline.getClass();
        VideoProcessPipeline.LIZIZ(obj3, obj2);
        return obj2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS611S0200000_35 aLambdaS611S0200000_35, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        VideoProcessPipeline videoProcessPipeline = (VideoProcessPipeline) aLambdaS611S0200000_35.l1;
        Object obj3 = aLambdaS611S0200000_35.l0;
        videoProcessPipeline.getClass();
        VideoProcessPipeline.LIZIZ(obj3, obj2);
        return obj2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS611S0200000_35 aLambdaS611S0200000_35, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        VideoProcessPipeline videoProcessPipeline = (VideoProcessPipeline) aLambdaS611S0200000_35.l1;
        Object obj3 = aLambdaS611S0200000_35.l0;
        videoProcessPipeline.getClass();
        VideoProcessPipeline.LIZIZ(obj3, obj2);
        return obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS611S0200000_35(KryptonCanvasRenderer kryptonCanvasRenderer, AbsCanvasRenderer.OnInitListener onInitListener, int i) {
        super(2);
        this.$t = i;
        this.l1 = kryptonCanvasRenderer;
        this.l0 = onInitListener;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS611S0200000_35 aLambdaS611S0200000_35, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        ((NowPublishViewModel) aLambdaS611S0200000_35.l1).s.setValue(Boolean.valueOf(zBooleanValue));
        Function1 function1 = (Function1) aLambdaS611S0200000_35.l0;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(zBooleanValue));
        }
        String str2 = C1771950w6Q.LIZ;
        C1771950w6Q.LIZJ(System.currentTimeMillis(), str, zBooleanValue);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0x2q] */
    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS611S0200000_35 aLambdaS611S0200000_35, Object obj, final Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        ((VideoProcessPipeline) aLambdaS611S0200000_35.l1).LJ();
        InterfaceC1808200x2t<T, CallbackData> target = ((VideoProcessPipeline) aLambdaS611S0200000_35.l1).getTarget();
        Activity activity = (Activity) aLambdaS611S0200000_35.l0;
        final VideoProcessPipeline videoProcessPipeline = (VideoProcessPipeline) aLambdaS611S0200000_35.l1;
        return target.LIZ(activity, obj2, new InterfaceC1807920x2R<CallbackData>() { // from class: X.0x2q
            @Override // X.InterfaceC1807920x2R
            public final void onCancel() {
                videoProcessPipeline.LIZIZ.onCancel();
            }

            @Override // X.InterfaceC1807920x2R
            public final void onSuccess() {
                videoProcessPipeline.LIZIZ.onSuccess();
            }

            @Override // X.InterfaceC1807920x2R
            public final void LIZ(VideoProcessError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                videoProcessPipeline.LIZIZ.LIZ(error);
            }

            @Override // X.InterfaceC1807920x2R
            public final void onSuccess(CallbackData callbackdata) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("origin callback data: ");
                sb.append(callbackdata);
                BdpLogger.i("miniapp_video_process_VideoProcessPipeline", StringBuilderCache.release(sb));
                List<AbstractC1808180x2r> listLIZJ = videoProcessPipeline.LIZJ();
                T t2 = obj2;
                for (AbstractC1808180x2r abstractC1808180x2r : listLIZJ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(abstractC1808180x2r.LIZ());
                    sb2.append(" processCallbackData");
                    BdpLogger.i("miniapp_video_process_VideoProcessPipeline", StringBuilderCache.release(sb2));
                    callbackdata = (CallbackData) abstractC1808180x2r.LJ(t2, callbackdata);
                }
                videoProcessPipeline.LIZIZ.onSuccess(callbackdata);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS611S0200000_35 aLambdaS611S0200000_35, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (((VideoPublishInfo) aLambdaS611S0200000_35.l0).getExtraInfo().getAnchorType() == AnchorType.POI && !((VideoPublishInfo) aLambdaS611S0200000_35.l0).getExtraInfo().isShowMicroAppMountEntrance()) {
            return ((C1807690x24) aLambdaS611S0200000_35.l1).LJI((VideoPublishInfo) aLambdaS611S0200000_35.l0);
        }
        return (VideoPublishInfo) aLambdaS611S0200000_35.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS611S0200000_35 aLambdaS611S0200000_35, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        VideoPublishInfo it = (VideoPublishInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        int i = (int) ((C479190Ijy) aLambdaS611S0200000_35.l0).LIZ;
        if (i == C1807630x1y.LIZJ.code || i == C1807630x1y.LJFF.code) {
            return ((C1807690x24) aLambdaS611S0200000_35.l1).LJI(it);
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS611S0200000_35 aLambdaS611S0200000_35, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        final JsRuntime jsRuntime = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(jsRuntime, "jsRuntime");
        final KryptonCanvasRenderer kryptonCanvasRenderer = (KryptonCanvasRenderer) aLambdaS611S0200000_35.l1;
        final AbsCanvasRenderer.OnInitListener onInitListener = (AbsCanvasRenderer.OnInitListener) aLambdaS611S0200000_35.l0;
        jsRuntime.runOnJsc("initKrypton", new JsEngine.ScopeCallback() { // from class: X.0wcy
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                final KryptonCanvasRenderer kryptonCanvasRenderer2 = kryptonCanvasRenderer;
                Object obj3 = kryptonCanvasRenderer2.LJ;
                AbsCanvasRenderer.OnInitListener onInitListener2 = onInitListener;
                JsRuntime jsRuntime2 = jsRuntime;
                synchronized (obj3) {
                    if (kryptonCanvasRenderer2.LIZLLL && kryptonCanvasRenderer2.LIZIZ != null) {
                        onInitListener2.onSuccess();
                        return;
                    }
                    try {
                        KryptonCanvasRenderer.LIZJ();
                        Krypton.inst().init(null, kryptonCanvasRenderer2.LIZ.getApplicationContext());
                        int iLIZ = KryptonCanvasRenderer.LJIILLIIL.LIZ();
                        KryptonFeatureFlag.Builder builder = new KryptonFeatureFlag.Builder();
                        builder.setGPUThreadGroup(iLIZ);
                        builder.setEnableSar(false);
                        builder.setNeedProcessGesture(true);
                        builder.setNeedBindingRaf(true);
                        builder.setEnablePerformanceStatisticsRelatedInterface(true);
                        builder.setEnableFirstFrameCallback(true);
                        builder.setUseVsyncMonitorFromService(true);
                        kryptonCanvasRenderer2.LIZIZ = new KryptonApp(builder.build(), kryptonCanvasRenderer2.LIZ.getApplicationContext());
                        ((BdpSonicInitService) BdpManager.getInst().getService(BdpSonicInitService.class)).registerServices(kryptonCanvasRenderer2.LIZ);
                        long jEnsureTaskRunnerForCurrentThread = KryptonCompat.EnsureTaskRunnerForCurrentThread();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("task runner ptr ");
                        sb.append(jEnsureTaskRunnerForCurrentThread);
                        BdpLogger.i("KryptonCanvas", StringBuilderCache.release(sb));
                        KryptonApp kryptonApp = kryptonCanvasRenderer2.LIZIZ;
                        Intrinsics.checkNotNull(kryptonApp);
                        kryptonApp.setRuntimeTaskRunner(jEnsureTaskRunnerForCurrentThread);
                        KryptonApp kryptonApp2 = kryptonCanvasRenderer2.LIZIZ;
                        Intrinsics.checkNotNull(kryptonApp2);
                        kryptonApp2.setFirstOnScreenCanvasFrameCallback(new Runnable() { // from class: X.0wd3
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                BdpLogger.i("KryptonCanvas", "krypton first paint callback");
                                AbsCanvasRenderer.FirstFrameListener firstFrameListener = kryptonCanvasRenderer2.LJFF;
                                if (firstFrameListener != null) {
                                    firstFrameListener.firstPaintCallback();
                                }
                            }
                        });
                        KryptonApp kryptonApp3 = kryptonCanvasRenderer2.LIZIZ;
                        Intrinsics.checkNotNull(kryptonApp3);
                        kryptonApp3.bootstrap(jsRuntime2.getJsEnv());
                        kryptonCanvasRenderer2.LIZLLL = true;
                        onInitListener2.onSuccess();
                        final BdpAppContext bdpAppContext = kryptonCanvasRenderer2.LIZ;
                        ((ActivityServiceInterface) bdpAppContext.getService(ActivityServiceInterface.class)).registerActivityLifecycleCallbacks(new ActivityServiceInterface.ActivityLifecycleCallbacks() { // from class: com.bytedance.bdp.app.miniapp.krypton.KryptonCanvasRenderer$setupKryptonLifeCycle$1
                            @Override // com.tt.miniapp.base.activity.ActivityServiceInterface.ActivityLifecycleCallbacks
                            public final void onActivityCreated(Activity activity, Bundle bundle) {
                            }

                            @Override // com.tt.miniapp.base.activity.ActivityServiceInterface.ActivityLifecycleCallbacks
                            public final void onActivityDestroyed(Activity activity) {
                            }

                            @Override // com.tt.miniapp.base.activity.ActivityServiceInterface.ActivityLifecycleCallbacks
                            public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                            }

                            @Override // com.tt.miniapp.base.activity.ActivityServiceInterface.ActivityLifecycleCallbacks
                            public final void onActivityStarted(Activity activity) {
                            }

                            @Override // com.tt.miniapp.base.activity.ActivityServiceInterface.ActivityLifecycleCallbacks
                            public final void onActivityStopped(Activity activity) {
                            }

                            @Override // com.tt.miniapp.base.activity.ActivityServiceInterface.ActivityLifecycleCallbacks
                            public final Object uniquelyIdentify() {
                                return kryptonCanvasRenderer2.LIZIZ;
                            }

                            @Override // com.tt.miniapp.base.activity.ActivityServiceInterface.ActivityLifecycleCallbacks
                            public final boolean shouldUnregister() {
                                if (kryptonCanvasRenderer2.LIZIZ == null) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // com.tt.miniapp.base.activity.ActivityServiceInterface.ActivityLifecycleCallbacks
                            public final void onActivityResumed(Activity activity) {
                                if (Intrinsics.areEqual(activity, bdpAppContext.getCurrentActivity())) {
                                    ((JsRuntimeService) bdpAppContext.getService(JsRuntimeService.class)).postOnJsc("setupKryptonLifeCycle onActivityResumed", new ALambdaS919S0100000_35(kryptonCanvasRenderer2, 93));
                                }
                            }

                            @Override // com.tt.miniapp.base.activity.ActivityServiceInterface.ActivityLifecycleCallbacks
                            public final void onActivityPaused(Activity activity) {
                                if (Intrinsics.areEqual(activity, bdpAppContext.getCurrentActivity())) {
                                    if (bdpAppContext.getAppInfo().isLiveInteractTool() && ((MiniAppCardService) bdpAppContext.getService(MiniAppCardService.class)).hasResumedCard()) {
                                        return;
                                    }
                                    ((JsRuntimeService) bdpAppContext.getService(JsRuntimeService.class)).postOnJsc("setupKryptonLifeCycle onActivityPaused", new ALambdaS919S0100000_35(kryptonCanvasRenderer2, 92));
                                }
                            }
                        });
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.kr.KryptonCanvasRenderer$init$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("KryptonCanvas", e);
                        kryptonCanvasRenderer2.LIZIZ = null;
                        kryptonCanvasRenderer2.LIZLLL = false;
                        onInitListener2.onFail(e);
                    }
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS611S0200000_35 aLambdaS611S0200000_35, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        VideoPublishInfo videoPublishInfo = (VideoPublishInfo) aLambdaS611S0200000_35.l1;
        return videoPublishInfo.copy(videoPublishInfo.appInfo, videoPublishInfo.from, videoPublishInfo.title, videoPublishInfo.videoPath, videoPublishInfo.taskIds, videoPublishInfo.videoDuration, videoPublishInfo.textStickers, videoPublishInfo.hashtagStickers, videoPublishInfo.mentionStickers, (ArrayList) aLambdaS611S0200000_35.l0, videoPublishInfo.mentionTitleMarkers, videoPublishInfo.hashtagTitleMarkers, videoPublishInfo.extra);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS611S0200000_35 aLambdaS611S0200000_35, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        C424230GdW c424230GdW = (C424230GdW) obj2;
        InterfaceC1797070wkw interfaceC1797070wkw = ((InspireVideoCoverController) aLambdaS611S0200000_35.l1).LJ;
        if (interfaceC1797070wkw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPlayListener");
            interfaceC1797070wkw = null;
        }
        interfaceC1797070wkw.LIZJ(iIntValue, c424230GdW);
        ((InspireVideoCoverController) aLambdaS611S0200000_35.l1).LJFF = -1;
        ((InspireVideoCoverController) aLambdaS611S0200000_35.l1).LJI = "";
        ((InspireVideoCoverController) aLambdaS611S0200000_35.l1).LJ(null, ((C1797010wkq) aLambdaS611S0200000_35.l0).LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS611S0200000_35 aLambdaS611S0200000_35, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        final JsRuntime jsRuntime = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(jsRuntime, "jsRuntime");
        final SonicCanvasRenderer sonicCanvasRenderer = (SonicCanvasRenderer) aLambdaS611S0200000_35.l1;
        final AbsCanvasRenderer.OnInitListener onInitListener = (AbsCanvasRenderer.OnInitListener) aLambdaS611S0200000_35.l0;
        jsRuntime.runOnJsc("initSonic", new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.component.nativeview.canvas.SonicCanvasRenderer$init$1$1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                SonicCanvasRenderer sonicCanvasRenderer2 = sonicCanvasRenderer;
                Object obj3 = sonicCanvasRenderer2.mSyncObj;
                AbsCanvasRenderer.OnInitListener onInitListener2 = onInitListener;
                JsRuntime jsRuntime2 = jsRuntime;
                synchronized (obj3) {
                    if (sonicCanvasRenderer2.mIsReady && sonicCanvasRenderer2.mSonicApp != null) {
                        onInitListener2.onSuccess();
                        return;
                    }
                    try {
                        sonicCanvasRenderer2.mSonicApp = new SonicApp();
                        ((BdpSonicInitService) BdpManager.getInst().getService(BdpSonicInitService.class)).registerServices(sonicCanvasRenderer2.getAppContext());
                        SonicApp sonicApp = sonicCanvasRenderer2.mSonicApp;
                        Intrinsics.checkNotNull(sonicApp);
                        sonicApp.bootstrap(jsRuntime2.getJsEnv(), sonicCanvasRenderer2.getAppContext().getApplicationContext());
                        sonicCanvasRenderer2.mIsReady = true;
                        onInitListener2.onSuccess();
                        sonicCanvasRenderer2.setupSonicAppLifeCycle(sonicCanvasRenderer2.getAppContext());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.can1.SonicCanvasRenderer$init$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("SonicCanvasRenderer", e);
                        sonicCanvasRenderer2.mSonicApp = null;
                        sonicCanvasRenderer2.mIsReady = false;
                        onInitListener2.onFail(e);
                    }
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS611S0200000_35 aLambdaS611S0200000_35, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        BdpLogger.i("miniapp_video_process_VideoProcessPipeline", "requestVideoMessage");
        return ((VideoProcessPipeline) aLambdaS611S0200000_35.l1).LIZLLL().LIZLLL(aLambdaS611S0200000_35.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS611S0200000_35 aLambdaS611S0200000_35, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Object objLIZJ = ((VideoProcessPipeline) aLambdaS611S0200000_35.l1).LIZLLL().LIZJ(obj2, (C479190Ijy) aLambdaS611S0200000_35.l0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("params after merge server response: ");
        sb.append(objLIZJ);
        BdpLogger.i("miniapp_video_process_VideoProcessPipeline", StringBuilderCache.release(sb));
        return objLIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS611S0200000_35(PhoneNumberAuthViewV2 phoneNumberAuthViewV2, LinearLayout linearLayout, int i) {
        super(2);
        this.$t = i;
        this.l1 = phoneNumberAuthViewV2;
        this.l0 = linearLayout;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS611S0200000_35 aLambdaS611S0200000_35, Object obj, Object obj2) {
        ArrayList arrayList;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        List list = (List) obj2;
        if (list != null) {
            NowCameraAlbumComponent nowCameraAlbumComponent = (NowCameraAlbumComponent) aLambdaS611S0200000_35.l1;
            arrayList = new ArrayList();
            for (Object obj3 : list) {
                nowCameraAlbumComponent.getClass();
                if (((MediaModel) obj3).getDate() * 1000 >= -1) {
                    arrayList.add(obj3);
                }
            }
        } else {
            arrayList = null;
        }
        C1795780wir.LIZ().getMonitorService().i("NowCameraAlbumComponent", "btn icon read file");
        if (zBooleanValue && arrayList != null && !arrayList.isEmpty()) {
            ((NowCameraAlbumComponent) aLambdaS611S0200000_35.l1).LJFF((Context) aLambdaS611S0200000_35.l0, ((MediaModel) arrayList.get(0)).getFileLocalUriPath());
        } else {
            ((NowCameraAlbumComponent) aLambdaS611S0200000_35.l1).LJFF((Context) aLambdaS611S0200000_35.l0, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS611S0200000_35 aLambdaS611S0200000_35, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((AbstractC1808180x2r) aLambdaS611S0200000_35.l0).LIZ());
        sb.append(" processAfterVideoMessage");
        BdpLogger.i("miniapp_video_process_VideoProcessPipeline", StringBuilderCache.release(sb));
        return ((AbstractC1808180x2r) aLambdaS611S0200000_35.l0).LIZJ(obj2).map(new ALambdaS611S0200000_35((VideoProcessPipeline) aLambdaS611S0200000_35.l1, (VideoProcessPipeline<Object, Object>) obj2, (Object) 9));
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS611S0200000_35 aLambdaS611S0200000_35, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        VideoMountInfo videoMountInfo = (VideoMountInfo) aLambdaS611S0200000_35.l0;
        VideoMountInfo.VideoMountExtraInfo extraInfo = videoMountInfo.getExtraInfo();
        C1807720x27 c1807720x27 = (C1807720x27) aLambdaS611S0200000_35.l1;
        BdpAppContext appContext = c1807720x27.LIZ;
        ((VideoMountInfo) aLambdaS611S0200000_35.l0).getExtraInfo().toJSON();
        String originPath = ((VideoMountInfo) aLambdaS611S0200000_35.l0).getExtraInfo().getMicroAppAnchorInfo().getAnchorPath();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(originPath, "originPath");
        c1807720x27.LIZIZ.getClass();
        return videoMountInfo.copy(videoMountInfo.appInfo, videoMountInfo.from, extraInfo.setMicroAppAnchorPath(originPath).toString());
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS611S0200000_35 aLambdaS611S0200000_35, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        VideoPublishRequester videoPublishRequester = (VideoPublishRequester) aLambdaS611S0200000_35.l1;
        VideoPublishInfo videoPublishInfo = (VideoPublishInfo) aLambdaS611S0200000_35.l0;
        videoPublishRequester.getClass();
        C478000Ii3 c478000Ii3 = new C478000Ii3(videoPublishInfo.getExtraInfo().getMicroAppAnchorInfo().getAnchorPath());
        c478000Ii3.LIZJ = videoPublishRequester.getPlatformSessionParam();
        c478000Ii3.LIZLLL = videoPublishInfo.getTaskIds();
        c478000Ii3.LJ = VideoExtraInfo.optString$default(videoPublishInfo.getExtraInfo(), "alias_id", null, 2, null);
        return new C478020Ii5(c478000Ii3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS611S0200000_35 aLambdaS611S0200000_35, Object obj, Object obj2) throws StickerIdUnavailableError {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        VideoExtraInfo extraInfo = ((VideoPublishInfo) aLambdaS611S0200000_35.l0).getExtraInfo();
        if (!TextUtils.isEmpty(((VideoStickersMarkersProcessor) aLambdaS611S0200000_35.l1).LIZIZ)) {
            String strOptString$default = VideoExtraInfo.optString$default(extraInfo, "sticker_id", null, 2, null);
            BdpLogger.i("miniapp_video_process_VideoStickersMarkersProcessor", "video publish with stickerId: ", strOptString$default);
            if (TextUtils.isEmpty(strOptString$default)) {
                extraInfo = extraInfo.remove("sticker_id");
                if (VideoExtraInfo.optBoolean$default(extraInfo, "abortWhenStickIdUnavailable", false, 2, null)) {
                    throw new StickerIdUnavailableError(((VideoStickersMarkersProcessor) aLambdaS611S0200000_35.l1).LIZIZ);
                }
            }
        }
        VideoPublishInfo videoPublishInfo = (VideoPublishInfo) aLambdaS611S0200000_35.l0;
        return videoPublishInfo.copy(videoPublishInfo.appInfo, videoPublishInfo.from, videoPublishInfo.title, videoPublishInfo.videoPath, videoPublishInfo.taskIds, videoPublishInfo.videoDuration, videoPublishInfo.textStickers, videoPublishInfo.hashtagStickers, videoPublishInfo.mentionStickers, videoPublishInfo.customStickers, videoPublishInfo.mentionTitleMarkers, videoPublishInfo.hashtagTitleMarkers, extraInfo.toString());
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS611S0200000_35 aLambdaS611S0200000_35, Object obj, Object obj2) {
        Flow eachJoin = (Flow) obj;
        CustomSticker customSticker = (CustomSticker) obj2;
        Intrinsics.checkNotNullParameter(eachJoin, "$this$eachJoin");
        Intrinsics.checkNotNullParameter(customSticker, "customSticker");
        BdpAppContext bdpAppContext = ((VideoStickersMarkersProcessor) aLambdaS611S0200000_35.l1).LIZ;
        String path = customSticker.getPath();
        if (path == null) {
            path = "";
        }
        Chain map = FileUtil.LIZ(bdpAppContext, path, ((Boolean) BdpPublishVideoConfig.LIZIZ.getValue()).booleanValue()).map(new ALambdaS588S0200000_12(customSticker, (CustomSticker) aLambdaS611S0200000_35.l0, (ArrayList<CustomSticker>) 0));
        final ALambdaS972S0100000_35 aLambdaS972S0100000_35 = new ALambdaS972S0100000_35(customSticker, 18);
        return map.catchJava(CheckFilePathError.class, new ICnCall() { // from class: X.0Hoo
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aLambdaS972S0100000_35;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS611S0200000_35 aLambdaS611S0200000_35, Object obj, Object obj2) {
        int i;
        int iIntValue = ((Number) obj).intValue();
        Exception exception = (Exception) obj2;
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (exception instanceof IllegalArgumentException) {
            i = 20000;
        } else {
            i = 21101;
        }
        IApiRuntimeBase apiRuntime = ((ApiInvokeInfo) aLambdaS611S0200000_35.l0).getApiRuntime();
        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
        IApiRuntimeBase currentApiRuntime = ((CreatePreloadVideoTaskApiHandler) aLambdaS611S0200000_35.l1).getCurrentApiRuntime();
        C1795790wis c1795790wis = new C1795790wis();
        c1795790wis.LIZ.put("preloadId", Integer.valueOf(iIntValue));
        c1795790wis.LIZ.put("state", "fail");
        c1795790wis.LIZ.put("errNo", Integer.valueOf(i));
        String message = exception.getMessage();
        if (message == null) {
            message = "";
        }
        c1795790wis.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, message);
        apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onPreloadVideoTaskChange", new BdpCpApiInvokeParam(c1795790wis.LIZ)).build());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS611S0200000_35 aLambdaS611S0200000_35, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        JSONObject phoneNumberData = (JSONObject) obj2;
        Intrinsics.checkNotNullParameter(phoneNumberData, "phoneNumberData");
        String phoneNumber = phoneNumberData.optString("phone_number");
        long jOptLong = phoneNumberData.optLong("id");
        if (iIntValue != 0) {
            PhoneNumberAuthViewV2 phoneNumberAuthViewV2 = (PhoneNumberAuthViewV2) aLambdaS611S0200000_35.l1;
            LinearLayout phoneNumberListView = (LinearLayout) aLambdaS611S0200000_35.l0;
            Intrinsics.checkNotNullExpressionValue(phoneNumberListView, "phoneNumberListView");
            phoneNumberAuthViewV2.createDivider(phoneNumberListView);
        }
        PhoneNumberAuthViewV2 phoneNumberAuthViewV22 = (PhoneNumberAuthViewV2) aLambdaS611S0200000_35.l1;
        LinearLayout phoneNumberListView2 = (LinearLayout) aLambdaS611S0200000_35.l0;
        Intrinsics.checkNotNullExpressionValue(phoneNumberListView2, "phoneNumberListView");
        Intrinsics.checkNotNullExpressionValue(phoneNumber, "phoneNumber");
        phoneNumberAuthViewV22.createPhoneNumberItem(phoneNumberListView2, phoneNumber, jOptLong);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS611S0200000_35 aLambdaS611S0200000_35, Object obj, Object obj2) throws VideoProcessCommonError {
        Flow join = (Flow) obj;
        NetResult netResult = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(netResult, "netResult");
        C479190Ijy c479190Ijy = (C479190Ijy) netResult.data;
        if (c479190Ijy != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get share/video_message success, data: ");
            sb.append(c479190Ijy.LIZJ);
            BdpLogger.i("miniapp_video_process_VideoProcessPipeline", StringBuilderCache.release(sb));
            Chain map = Chain.Companion.simple(aLambdaS611S0200000_35.l0).map(new ALambdaS611S0200000_35((VideoProcessPipeline) aLambdaS611S0200000_35.l1, (VideoProcessPipeline<Object, Object>) c479190Ijy, (C479190Ijy) 5));
            if (((int) c479190Ijy.LIZ) != 0) {
                List listLIZJ = ((VideoProcessPipeline) aLambdaS611S0200000_35.l1).LIZJ();
                VideoProcessPipeline videoProcessPipeline = (VideoProcessPipeline) aLambdaS611S0200000_35.l1;
                Iterator it = listLIZJ.iterator();
                while (it.hasNext()) {
                    map = map.join(new ALambdaS350S0300000_35((AbstractC1808180x2r) it.next(), (AbstractC1808180x2r<Object, Object>) c479190Ijy, (C479190Ijy) videoProcessPipeline, (VideoProcessPipeline<Object, Object>) 0));
                }
            }
            return map;
        }
        throw new VideoProcessCommonError(NetResultHelper.convertBaseServerError(netResult.errInfo));
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS611S0200000_35 aLambdaS611S0200000_35, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((AbstractC1808180x2r) aLambdaS611S0200000_35.l0).LIZ());
        sb.append(" processBeforeVideoMessage");
        BdpLogger.i("miniapp_video_process_VideoProcessPipeline", StringBuilderCache.release(sb));
        return ((AbstractC1808180x2r) aLambdaS611S0200000_35.l0).LIZLLL(obj2).map(new ALambdaS611S0200000_35((VideoProcessPipeline) aLambdaS611S0200000_35.l1, (VideoProcessPipeline<Object, Object>) obj2, (Object) 7));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS611S0200000_35(VideoProcessPipeline videoProcessPipeline, VideoProcessPipeline<T, CallbackData> videoProcessPipeline2, Activity activity) {
        super(2);
        this.$t = activity;
        this.l1 = videoProcessPipeline;
        this.l0 = videoProcessPipeline2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS611S0200000_35 aLambdaS611S0200000_35, Object obj, Object obj2) throws SceneNotSupportError, ChannelBlockError {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (((BdpAnchorService) BdpManager.getInst().getService(BdpAnchorService.class)).isSupportVideoAnchorMount(((C1807720x27) aLambdaS611S0200000_35.l1).LIZ)) {
            if (ShareExperimentHelper.INSTANCE.isVideoMountCheckTalentEnable() && (Intrinsics.areEqual(((VideoMountInfo) aLambdaS611S0200000_35.l0).getFrom(), "mission_publish") || Intrinsics.areEqual(((VideoMountInfo) aLambdaS611S0200000_35.l0).getFrom(), "mission_select"))) {
                return (VideoMountInfo) aLambdaS611S0200000_35.l0;
            }
            if (!SuffixMetaUtil.isBlockShareChannel(((C1807720x27) aLambdaS611S0200000_35.l1).LIZ, UGCMonitor.TYPE_VIDEO)) {
                return (VideoMountInfo) aLambdaS611S0200000_35.l0;
            }
            BdpLogger.e("VideoAnchorProcessor", "don't have video permission");
            throw new ChannelBlockError();
        }
        BdpLogger.e("VideoAnchorProcessor", "the current scene does not support video anchor mounting");
        throw new SceneNotSupportError();
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS611S0200000_35 aLambdaS611S0200000_35, Object obj, Object obj2) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jsonObjectCustomField;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        SchemaInfo schemeInfo = ((C1807730x28) aLambdaS611S0200000_35.l1).LIZ.getAppInfo().getSchemeInfo();
        if (schemeInfo != null && (jsonObjectCustomField = schemeInfo.getJsonObjectCustomField("mission_info")) != null) {
            jSONObjectOptJSONObject = jsonObjectCustomField.optJSONObject(MiPushMessage.KEY_EXTRA);
        } else {
            jSONObjectOptJSONObject = null;
        }
        VideoExtraInfo extraInfo = ((VideoMountInfo) aLambdaS611S0200000_35.l0).getExtraInfo();
        if (Intrinsics.areEqual(((VideoMountInfo) aLambdaS611S0200000_35.l0).getFrom(), "mission_select") && jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "missionExtra.keys()");
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(key, "key");
                extraInfo = extraInfo.put(key, jSONObjectOptJSONObject.optString(key, ""));
            }
            VideoExtraInfo videoExtraInfoPut = extraInfo.put("ttgame_showcase_mgr_path", ((VideoMountInfo) aLambdaS611S0200000_35.l0).getExtraInfo().getMicroAppAnchorInfo().getAnchorPath());
            VideoMountInfo videoMountInfo = (VideoMountInfo) aLambdaS611S0200000_35.l0;
            return videoMountInfo.copy(videoMountInfo.appInfo, videoMountInfo.from, videoExtraInfoPut.toString());
        }
        return (VideoMountInfo) aLambdaS611S0200000_35.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS611S0200000_35 aLambdaS611S0200000_35, Object obj, Object obj2) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jsonObjectCustomField;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        SchemaInfo schemeInfo = ((C1807700x25) aLambdaS611S0200000_35.l1).LIZ.getAppInfo().getSchemeInfo();
        if (schemeInfo != null && (jsonObjectCustomField = schemeInfo.getJsonObjectCustomField("mission_info")) != null) {
            jSONObjectOptJSONObject = jsonObjectCustomField.optJSONObject(MiPushMessage.KEY_EXTRA);
        } else {
            jSONObjectOptJSONObject = null;
        }
        VideoExtraInfo extraInfo = ((VideoPublishInfo) aLambdaS611S0200000_35.l0).getExtraInfo();
        if (Intrinsics.areEqual(((VideoPublishInfo) aLambdaS611S0200000_35.l0).getFrom(), "mission_publish") && jSONObjectOptJSONObject != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("missionExtra: ");
            sb.append(jSONObjectOptJSONObject);
            BdpLogger.i("miniapp_video_process_VideoMissionProcessor", StringBuilderCache.release(sb));
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "missionExtra.keys()");
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(key, "key");
                extraInfo = extraInfo.put(key, jSONObjectOptJSONObject.optString(key, ""));
            }
            VideoExtraInfo videoExtraInfoPut = extraInfo.put("ttgame_showcase_mgr_path", ((VideoPublishInfo) aLambdaS611S0200000_35.l0).getExtraInfo().getMicroAppAnchorInfo().getAnchorPath());
            VideoPublishInfo videoPublishInfo = (VideoPublishInfo) aLambdaS611S0200000_35.l0;
            return videoPublishInfo.copy(videoPublishInfo.appInfo, videoPublishInfo.from, videoPublishInfo.title, videoPublishInfo.videoPath, videoPublishInfo.taskIds, videoPublishInfo.videoDuration, videoPublishInfo.textStickers, videoPublishInfo.hashtagStickers, videoPublishInfo.mentionStickers, videoPublishInfo.customStickers, videoPublishInfo.mentionTitleMarkers, videoPublishInfo.hashtagTitleMarkers, videoExtraInfoPut.toString());
        }
        return (VideoPublishInfo) aLambdaS611S0200000_35.l0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$27(kotlin.jvm.internal.ALambdaS611S0200000_35 r7, java.lang.Object r8, java.lang.Object r9) {
        /*
            com.bytedance.bdp.appbase.chain.Flow r8 = (com.bytedance.bdp.appbase.chain.Flow) r8
            com.bytedance.bdp.appbase.netapi.base.NetResult r9 = (com.bytedance.bdp.appbase.netapi.base.NetResult) r9
            java.lang.String r0 = "$this$map"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "param"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            T r0 = r9.data
            X.0Ikz r0 = (X.C479820Ikz) r0
            r3 = 0
            if (r0 == 0) goto Lb7
            X.0Il0 r1 = r0.LIZ
        L17:
            java.lang.String r4 = "BdpDevelopInterceptor"
            r2 = 1
            r6 = 0
            if (r1 == 0) goto L49
            boolean r0 = r1.LIZ
            if (r0 == 0) goto L37
            java.lang.Object[] r1 = new java.lang.Object[r2]
            java.lang.String r0 = "has permission, continue run"
            r1[r6] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r4, r1)
            java.lang.Object r0 = r7.l0
            com.ss.android.ugc.aweme.miniapp.bdp.service.openfence.BdpOpenInterceptor$InterceptorChain r0 = (com.ss.android.ugc.aweme.miniapp.bdp.service.openfence.BdpOpenInterceptor.InterceptorChain) r0
            boolean r0 = r0.LIZJ(r2)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
        L36:
            return r3
        L37:
            java.lang.Boolean r1 = r1.LIZIZ
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L49
            com.bytedance.android.livesdkapi.util.url.UrlBuilder r5 = new com.bytedance.android.livesdkapi.util.url.UrlBuilder
            java.lang.String r0 = "//openplatform/sandbox/auth"
            r5.<init>(r0)
            goto L50
        L49:
            com.bytedance.android.livesdkapi.util.url.UrlBuilder r5 = new com.bytedance.android.livesdkapi.util.url.UrlBuilder
            java.lang.String r0 = "//openplatform/bind_debug_device/auth"
            r5.<init>(r0)
        L50:
            java.lang.String r1 = "showNotPermission"
            java.lang.String r0 = "true"
            r5.addParam(r1, r0)
            java.lang.Object r0 = r7.l1
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r0 = (com.bytedance.bdp.bdpbase.schema.SchemaInfo) r0
            java.lang.String r1 = r0.getAppId()
            java.lang.String r0 = "appId"
            r5.addParam(r0, r1)
            java.lang.Object r0 = r7.l1
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r0 = (com.bytedance.bdp.bdpbase.schema.SchemaInfo) r0
            int r1 = r0.getTechType()
            java.lang.String r0 = "appType"
            r5.addParam(r0, r1)
            java.lang.Object r0 = r7.l0
            com.ss.android.ugc.aweme.miniapp.bdp.service.openfence.BdpOpenInterceptor$InterceptorChain r0 = (com.ss.android.ugc.aweme.miniapp.bdp.service.openfence.BdpOpenInterceptor.InterceptorChain) r0
            android.content.Context r0 = r0.getContext()
            android.content.Context r1 = r0.getApplicationContext()
            java.lang.String r0 = r5.build()
            com.bytedance.router.SmartRoute r0 = com.bytedance.router.SmartRouter.buildRoute(r1, r0)
            r0.open()
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "not permission, intercept open:"
            r1.append(r0)
            java.lang.Object r0 = r7.l1
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r0 = (com.bytedance.bdp.bdpbase.schema.SchemaInfo) r0
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2[r6] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r4, r2)
            java.lang.Object r0 = r7.l0
            com.ss.android.ugc.aweme.miniapp.bdp.service.openfence.BdpOpenInterceptor$InterceptorChain r0 = (com.ss.android.ugc.aweme.miniapp.bdp.service.openfence.BdpOpenInterceptor.InterceptorChain) r0
            com.bytedance.bdp.bdpbase.core.BdpAppStatusListener r2 = r0.LIZIZ()
            if (r2 == 0) goto L36
            r1 = -3
            java.lang.String r0 = "no acl permission"
            r2.onLaunchFinish(r1, r0, r3)
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        Lb7:
            r1 = r3
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS611S0200000_35.invoke$27(kotlin.jvm.internal.ALambdaS611S0200000_35, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS611S0200000_35(VideoPublishRequester videoPublishRequester, VideoPublishInfo videoPublishInfo, int i) {
        super(2);
        this.$t = i;
        this.l1 = videoPublishRequester;
        this.l0 = videoPublishInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$17(kotlin.jvm.internal.ALambdaS611S0200000_35 r12, java.lang.Object r13, java.lang.Object r14) throws com.bytedance.bdp.app.miniapp.se.video.InvalidPoiInfoError, org.json.JSONException, com.bytedance.bdp.app.miniapp.se.video.SuperfluousPoiInfoError, com.bytedance.bdp.app.miniapp.se.video.ParamSpuIdRequiredError {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS611S0200000_35.invoke$17(kotlin.jvm.internal.ALambdaS611S0200000_35, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [X.0x04, com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService$ForeBackgroundListener] */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.0x00] */
    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS611S0200000_35 aLambdaS611S0200000_35, Object obj, Object obj2) throws CutTemplateIdUnavailableError {
        AbsClipManager absClipManager;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        String strOptString$default = VideoExtraInfo.optString$default(((VideoPublishInfo) aLambdaS611S0200000_35.l0).getExtraInfo(), "cutTemplateId", null, 2, null);
        if (!TextUtils.isEmpty(strOptString$default)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("video publish with cutTemplateId: ");
            sb.append(strOptString$default);
            BdpLogger.i("miniapp_video_process_VideoCutTemplateProcessor", StringBuilderCache.release(sb));
            IClipManager clipManager = ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).getClipManager();
            if ((clipManager instanceof AbsClipManager) && (absClipManager = (AbsClipManager) clipManager) != null && absClipManager.isClipAbilityEnable()) {
                if (!TextUtils.isEmpty(((VideoPublishInfo) aLambdaS611S0200000_35.l0).getVideoPath())) {
                    final C1807640x1z c1807640x1z = (C1807640x1z) aLambdaS611S0200000_35.l1;
                    final VideoPublishInfo videoPublishInfo = (VideoPublishInfo) aLambdaS611S0200000_35.l0;
                    c1807640x1z.getClass();
                    final ?? r4 = new InterfaceC1806500x09() { // from class: X.0x00
                        @Override // X.InterfaceC1806500x09
                        public final void LIZ(int i, String str, String str2) throws JSONException {
                            String str3;
                            C1807640x1z c1807640x1z2 = c1807640x1z;
                            c1807640x1z2.getClass();
                            if (DebugUtil.DEBUGLOG) {
                                BdpLogger.d("miniapp_video_process_VideoCutTemplateProcessor", "unregisterAutoCancelClipLegal");
                            }
                            BdpHandler bdpHandler = c1807640x1z2.LJ;
                            if (bdpHandler != null) {
                                QmiHandler.removeCallbacksAndMessages2(bdpHandler, null);
                            }
                            C1806450x04 c1806450x04 = c1807640x1z2.LJFF;
                            if (c1806450x04 != null) {
                                ((ForeBackgroundService) c1807640x1z2.LIZ.getService(ForeBackgroundService.class)).unregisterForeBackgroundListener(c1806450x04);
                            }
                            if (str != null) {
                                BdpLogger.i("miniapp_video_process_VideoCutTemplateProcessor", "executeClipTask success resultVideoPath:", str);
                                return;
                            }
                            if (i != 2) {
                                if (i != 3) {
                                    if (i != 4) {
                                        AppBrandMonitor.reportError(c1807640x1z.LIZ, null, null, "othersClipFail", String.valueOf(i), str2);
                                        str3 = "others";
                                    } else {
                                        str3 = "too_late";
                                    }
                                } else {
                                    str3 = "too_short";
                                }
                            } else {
                                str3 = "not_match";
                            }
                            BdpLogger.e("miniapp_video_process_VideoCutTemplateProcessor", "executeClipTask fail failType:", Integer.valueOf(i), "failTypeString:", str3, "failReason:", str2);
                        }
                    };
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("miniapp_video_process_VideoCutTemplateProcessor", "registerAutoCancelClipLegal");
                    }
                    Looper looper = HandlerThreadUtil.getBackgroundHandlerThread().getLooper();
                    Intrinsics.checkNotNullExpressionValue(looper, "getBackgroundHandlerThread().looper");
                    BdpHandler bdpHandler = new BdpHandler(looper);
                    QmiHandler.setName2(bdpHandler, "VideoCutTemplateProcessor_registerAutoCancelClipLegal");
                    c1807640x1z.LJ = bdpHandler;
                    int i = SettingsDAO.getInt(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), 30, Settings.BDP_BUSINESS, Settings.BdpBusiness.SHARE, Settings.Share.cut_video_max_duration);
                    BdpHandler bdpHandler2 = c1807640x1z.LJ;
                    if (bdpHandler2 != null) {
                        bdpHandler2.postDelayed(new Runnable(c1807640x1z, r4) { // from class: X.0x05
                            public CallbackRunnable _d_p;
                            public final InterfaceC1806500x09 a;
                            public final /* synthetic */ C1807640x1z b;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.b.LJI(this.a, 4, "clipOverTime");
                            }

                            {
                                Intrinsics.checkNotNullParameter(r4, "mClipTaskExecuteListener");
                                this.a = r4;
                            }
                        }, i * 1000);
                    }
                    ?? r2 = new ForeBackgroundService.DefaultForeBackgroundListener(c1807640x1z, r4) { // from class: X.0x04
                        public final InterfaceC1806500x09 LIZ;
                        public final /* synthetic */ C1807640x1z LIZIZ;

                        @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.DefaultForeBackgroundListener, com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
                        public final void onBackground() {
                            this.LIZIZ.LJI(this.LIZ, 5, "in background");
                        }

                        {
                            Intrinsics.checkNotNullParameter(r4, "mClipTaskExecuteListener");
                            this.LIZ = r4;
                        }
                    };
                    ((ForeBackgroundService) c1807640x1z.LIZ.getService(ForeBackgroundService.class)).registerForeBackgroundListener(r2);
                    c1807640x1z.LJFF = r2;
                    final ArrayList arrayList = new ArrayList(1);
                    String videoPath = videoPublishInfo.getVideoPath();
                    if (videoPath == null) {
                        videoPath = "";
                    }
                    arrayList.add(videoPath);
                    AbsClipManager.ClipTask clipTask = absClipManager.getClipTask();
                    c1807640x1z.LIZIZ.LIZ(new InterfaceC1808200x2t<VideoPublishInfo, VideoPublishCallbackData>() { // from class: X.0x21
                        @Override // X.InterfaceC1808200x2t
                        public final Chain LIZ(Activity activity, Object params, final C1808170x2q callback) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(callback, "callback");
                            Chain<Object> chainCreate = Chain.Companion.create();
                            final C1807640x1z c1807640x1z2 = c1807640x1z;
                            final VideoPublishInfo videoPublishInfo2 = videoPublishInfo;
                            final List<String> list = arrayList;
                            final InterfaceC1806500x09 interfaceC1806500x09 = r4;
                            return chainCreate.map(new Function2<Flow, Object, Unit>() { // from class: com.bytedance.bdp.app.miniapp.se.video.publish.processor.VideoCutTemplateProcessor$executeClipTask$1$execute$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Object obj3) {
                                    Flow map2 = flow;
                                    Intrinsics.checkNotNullParameter(map2, "$this$map");
                                    BdpVideoProcessService bdpVideoProcessService = (BdpVideoProcessService) BdpManager.getInst().getService(BdpVideoProcessService.class);
                                    BdpAppContext bdpAppContext = c1807640x1z2.LIZ;
                                    Activity currentActivity = bdpAppContext.getCurrentActivity();
                                    Intrinsics.checkNotNull(currentActivity);
                                    VideoPublishInfo videoPublishInfo3 = videoPublishInfo2;
                                    List<String> list2 = list;
                                    final C1807640x1z c1807640x1z3 = c1807640x1z2;
                                    final InterfaceC1806500x09 interfaceC1806500x092 = interfaceC1806500x09;
                                    AbsClipManager.ClipCallback clipCallback = new AbsClipManager.ClipCallback() { // from class: X.0x08
                                        @Override // com.tt.miniapp.business.media.cut.AbsClipManager.ClipCallback
                                        public final void onSuccess(AbsClipManager.ClipResult clipResult) {
                                            Intrinsics.checkNotNullParameter(clipResult, "clipResult");
                                            BdpLogger.i("miniapp_video_process_VideoCutTemplateProcessor", "executeClipTask onSuccess");
                                            if (c1807640x1z3.LJI.compareAndSet(false, true)) {
                                                interfaceC1806500x092.LIZ(0, clipResult.getGenerateVideoPath(), "clipSuccess");
                                            }
                                        }

                                        @Override // com.tt.miniapp.business.media.cut.AbsClipManager.ClipCallback
                                        public final void onFail(int i2, String failReason) {
                                            Intrinsics.checkNotNullParameter(failReason, "failReason");
                                            BdpLogger.i("miniapp_video_process_VideoCutTemplateProcessor", "executeClipTask onFail");
                                            if (c1807640x1z3.LJI.compareAndSet(false, true)) {
                                                interfaceC1806500x092.LIZ(i2, null, failReason);
                                            }
                                        }
                                    };
                                    final InterfaceC1807920x2R<VideoPublishCallbackData> interfaceC1807920x2R = callback;
                                    bdpVideoProcessService.videoCutSameWithSilentClip(bdpAppContext, currentActivity, videoPublishInfo3, list2, clipCallback, new InterfaceC1807680x23() { // from class: X.0x2M
                                        @Override // X.InterfaceC1807680x23
                                        public final void onCancel() {
                                            interfaceC1807920x2R.onCancel();
                                        }

                                        @Override // X.InterfaceC1807680x23
                                        public final void onSuccess() {
                                            interfaceC1807920x2R.onSuccess();
                                        }

                                        @Override // X.InterfaceC1807680x23
                                        public final void LIZ(VideoProcessError error) {
                                            Intrinsics.checkNotNullParameter(error, "error");
                                            interfaceC1807920x2R.LIZ(error);
                                        }

                                        @Override // X.InterfaceC1807680x23
                                        public final void LIZIZ(VideoPublishCallbackData result) {
                                            Intrinsics.checkNotNullParameter(result, "result");
                                            interfaceC1807920x2R.onSuccess(result);
                                        }
                                    });
                                    return Unit.INSTANCE;
                                }
                            });
                        }
                    });
                    c1807640x1z.LIZLLL = clipTask;
                } else {
                    final C1807640x1z c1807640x1z2 = (C1807640x1z) aLambdaS611S0200000_35.l1;
                    c1807640x1z2.LIZIZ.LIZ(new InterfaceC1808200x2t<VideoPublishInfo, VideoPublishCallbackData>() { // from class: X.0x22
                        @Override // X.InterfaceC1808200x2t
                        public final Chain LIZ(Activity activity, Object obj3, C1808170x2q callback) {
                            VideoPublishInfo params = (VideoPublishInfo) obj3;
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(callback, "callback");
                            return Chain.Companion.create().map(new ALambdaS181S0400000_35(c1807640x1z2, (C1807640x1z) activity, (Activity) params, (VideoPublishInfo) callback, (InterfaceC1807920x2R<VideoPublishCallbackData>) 3));
                        }
                    });
                }
            } else {
                VideoPublishInfo videoPublishInfo2 = (VideoPublishInfo) aLambdaS611S0200000_35.l0;
                return videoPublishInfo2.copy(videoPublishInfo2.appInfo, videoPublishInfo2.from, videoPublishInfo2.title, videoPublishInfo2.videoPath, videoPublishInfo2.taskIds, videoPublishInfo2.videoDuration, videoPublishInfo2.textStickers, videoPublishInfo2.hashtagStickers, videoPublishInfo2.mentionStickers, videoPublishInfo2.customStickers, videoPublishInfo2.mentionTitleMarkers, videoPublishInfo2.hashtagTitleMarkers, videoPublishInfo2.getExtraInfo().remove("cutTemplateId").toString());
            }
        } else if (!TextUtils.isEmpty(((C1807640x1z) aLambdaS611S0200000_35.l1).LIZJ) && VideoExtraInfo.optBoolean$default(((VideoPublishInfo) aLambdaS611S0200000_35.l0).getExtraInfo(), "abortWhenCutTemplateUnavailable", false, 2, null)) {
            throw new CutTemplateIdUnavailableError(((C1807640x1z) aLambdaS611S0200000_35.l1).LIZJ, "cut template id is unavailable");
        }
        return (VideoPublishInfo) aLambdaS611S0200000_35.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS611S0200000_35 aLambdaS611S0200000_35, Object obj, Object obj2) throws StickerIdAndCutTemplateIdBothExistError {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        int length;
        int length2;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (((VideoPublishInfo) aLambdaS611S0200000_35.l0).getExtraInfo().has("cutTemplateId") && ((VideoPublishInfo) aLambdaS611S0200000_35.l0).getExtraInfo().has("sticker_id")) {
            throw new StickerIdAndCutTemplateIdBothExistError();
        }
        VideoStickersMarkersProcessor videoStickersMarkersProcessor = (VideoStickersMarkersProcessor) aLambdaS611S0200000_35.l1;
        VideoPublishInfo videoPublishInfo = (VideoPublishInfo) aLambdaS611S0200000_35.l0;
        videoStickersMarkersProcessor.getClass();
        List<MentionSticker> mentionStickers = videoPublishInfo.getMentionStickers();
        ArrayList arrayList6 = null;
        if (mentionStickers != null) {
            arrayList = new ArrayList();
            for (Object obj3 : mentionStickers) {
                if (((Sticker) obj3).checkValid(videoPublishInfo.getVideoDuration())) {
                    arrayList.add(obj3);
                }
            }
        } else {
            arrayList = null;
        }
        List<HashtagSticker> hashtagStickers = videoPublishInfo.getHashtagStickers();
        if (hashtagStickers != null) {
            arrayList2 = new ArrayList();
            for (Object obj4 : hashtagStickers) {
                if (((Sticker) obj4).checkValid(videoPublishInfo.getVideoDuration())) {
                    arrayList2.add(obj4);
                }
            }
        } else {
            arrayList2 = null;
        }
        List<TextSticker> textStickers = videoPublishInfo.getTextStickers();
        if (textStickers != null) {
            arrayList3 = new ArrayList();
            for (Object obj5 : textStickers) {
                if (((Sticker) obj5).checkValid(videoPublishInfo.getVideoDuration())) {
                    arrayList3.add(obj5);
                }
            }
        } else {
            arrayList3 = null;
        }
        List<CustomSticker> customStickers = videoPublishInfo.getCustomStickers();
        if (customStickers != null) {
            arrayList4 = new ArrayList();
            for (Object obj6 : customStickers) {
                if (((Sticker) obj6).checkValid(videoPublishInfo.getVideoDuration())) {
                    arrayList4.add(obj6);
                }
            }
        } else {
            arrayList4 = null;
        }
        List<MentionTitleMarker> mentionTitleMarkers = videoPublishInfo.getMentionTitleMarkers();
        if (mentionTitleMarkers != null) {
            arrayList5 = new ArrayList();
            for (Object obj7 : mentionTitleMarkers) {
                TitleMarker titleMarker = (TitleMarker) obj7;
                String title = videoPublishInfo.getTitle();
                if (title != null) {
                    length2 = title.length();
                } else {
                    length2 = 0;
                }
                if (titleMarker.checkValid(length2)) {
                    arrayList5.add(obj7);
                }
            }
        } else {
            arrayList5 = null;
        }
        List<HashtagTitleMarker> hashtagTitleMarkers = videoPublishInfo.getHashtagTitleMarkers();
        if (hashtagTitleMarkers != null) {
            arrayList6 = new ArrayList();
            for (Object obj8 : hashtagTitleMarkers) {
                TitleMarker titleMarker2 = (TitleMarker) obj8;
                String title2 = videoPublishInfo.getTitle();
                if (title2 != null) {
                    length = title2.length();
                } else {
                    length = 0;
                }
                if (titleMarker2.checkValid(length)) {
                    arrayList6.add(obj8);
                }
            }
        }
        return videoPublishInfo.copy(videoPublishInfo.appInfo, videoPublishInfo.from, videoPublishInfo.title, videoPublishInfo.videoPath, videoPublishInfo.taskIds, videoPublishInfo.videoDuration, arrayList3, arrayList2, arrayList, arrayList4, arrayList5, arrayList6, videoPublishInfo.extra);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS611S0200000_35 aLambdaS611S0200000_35, Object obj, Object obj2) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        SharedPreferences currentGameSp;
        SharedPreferences.Editor editorEdit2;
        SharedPreferences.Editor editorPutString2;
        SharedPreferences.Editor editorEdit3;
        SharedPreferences.Editor editorPutString3;
        SharedPreferences.Editor editorEdit4;
        SharedPreferences.Editor editorClear;
        SharedPreferences.Editor editorEdit5;
        SharedPreferences.Editor editorClear2;
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        List<C1808600x3X> localCacheData = ((AncServiceImpl) aLambdaS611S0200000_35.l1).getLocalCacheData();
        ArrayList arrayList = new ArrayList();
        Map map2 = (Map) param.data;
        if (map2 != null) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS611S0200000_35.l0;
            AncServiceImpl ancServiceImpl = (AncServiceImpl) aLambdaS611S0200000_35.l1;
            Object obj3 = map2.get("md5");
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj3;
            Object obj4 = map2.get("items");
            if (Intrinsics.areEqual(str, objectRef.element)) {
                if (obj4 != 0) {
                    Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.collections.MutableList<com.minigame.merge.miniapp.game.announcement.bean.AncModel>");
                    TypeIntrinsics.asMutableList(obj4);
                    for (C1808600x3X c1808600x3X : (Iterable) obj4) {
                        if (ancServiceImpl.isPrivacyOrInterceptType(c1808600x3X)) {
                            localCacheData.add(c1808600x3X);
                        }
                    }
                }
            } else {
                SharedPreferences currentGameSp2 = ancServiceImpl.getCurrentGameSp();
                if (currentGameSp2 != null && (editorEdit5 = currentGameSp2.edit()) != null && (editorClear2 = editorEdit5.clear()) != null) {
                    editorClear2.apply();
                }
                SharedPreferences globalGameSp = ancServiceImpl.getGlobalGameSp();
                if (globalGameSp != null && (editorEdit4 = globalGameSp.edit()) != null && (editorClear = editorEdit4.clear()) != null) {
                    editorClear.apply();
                }
                SharedPreferences currentGameSp3 = ancServiceImpl.getCurrentGameSp();
                if (currentGameSp3 != null && (editorEdit3 = currentGameSp3.edit()) != null && (editorPutString3 = editorEdit3.putString("md5", str)) != null) {
                    editorPutString3.apply();
                }
                if (obj4 != 0) {
                    Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.collections.MutableList<com.minigame.merge.miniapp.game.announcement.bean.AncModel>");
                    TypeIntrinsics.asMutableList(obj4);
                    for (C1808600x3X c1808600x3X2 : (Iterable) obj4) {
                        ancServiceImpl.replaceFrequency(c1808600x3X2, localCacheData);
                        if (c1808600x3X2.LIZIZ == AncType.NOR_GLOBAL.getType()) {
                            SharedPreferences globalGameSp2 = ancServiceImpl.getGlobalGameSp();
                            if (globalGameSp2 != null && (editorEdit = globalGameSp2.edit()) != null && (editorPutString = editorEdit.putString(c1808600x3X2.LIZ, c1808600x3X2.LIZ())) != null) {
                                editorPutString.apply();
                            }
                        } else if (c1808600x3X2.LIZIZ == AncType.NOR.getType() && (currentGameSp = ancServiceImpl.getCurrentGameSp()) != null && (editorEdit2 = currentGameSp.edit()) != null && (editorPutString2 = editorEdit2.putString(c1808600x3X2.LIZ, c1808600x3X2.LIZ())) != null) {
                            editorPutString2.apply();
                        }
                    }
                    arrayList = obj4;
                }
                localCacheData = arrayList;
            }
        }
        List<C1808600x3X> list = localCacheData;
        CollectionsKt__MutableCollectionsJVMKt.sortWith(list, new Comparator() { // from class: X.0x3V
            @Override // java.util.Comparator
            public final int compare(Object obj5, Object obj6) {
                C1808600x3X c1808600x3X3 = (C1808600x3X) obj5;
                C1808600x3X c1808600x3X4 = (C1808600x3X) obj6;
                int i = c1808600x3X3.LIZIZ;
                int i2 = c1808600x3X4.LIZIZ;
                if (i == i2) {
                    return Intrinsics.compare(c1808600x3X4.LJIIL, c1808600x3X3.LJIIL);
                }
                return Intrinsics.compare(i2, i);
            }
        });
        return list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS611S0200000_35(NowCameraAlbumComponent nowCameraAlbumComponent, Context context, int i) {
        super(2);
        this.$t = i;
        this.l1 = nowCameraAlbumComponent;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS611S0200000_35(InspireVideoCoverController inspireVideoCoverController, C1797010wkq c1797010wkq, int i) {
        super(2);
        this.$t = i;
        this.l1 = inspireVideoCoverController;
        this.l0 = c1797010wkq;
    }
}
