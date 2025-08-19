package kotlin.jvm.internal;

import X.C0P1E;
import X.C0P1F;
import X.C0P1L;
import X.C0P1M;
import X.C0P20;
import X.C0P22;
import X.C0P23;
import X.C0P2U;
import X.C0P3T;
import X.C0P9S;
import X.C470810IRo;
import X.C642180P0r;
import X.C642490P1w;
import X.InterfaceC314510CEk;
import X.InterfaceC642090P0i;
import X.InterfaceC642410P1o;
import X.InterfaceC642710P2s;
import X.InterfaceC642720P2t;
import X.InterfaceC671650QGa;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkDynamicWidget;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.handler.AudioLayoutDynamicHandler;
import com.bytedance.android.live.soloktv.template.resource.TemplateResourceDownloader;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.live.livelink.kmp.api.base.video.Status;
import com.bytedance.live.livelink.kmp.api.core.mixer.RTCWaterMarkRegion;
import com.bytedance.live.livelink.kmp.impl.base.rtc.AndroidWaterMarkManager;
import com.bytedance.live.livelink.kmp.impl.core.audio.CommonAudioManager;
import com.bytedance.live.livelink.kmp.impl.core.link.LinkManager;
import com.bytedance.live.livelink.kmp.impl.extend.chorus.ChorusManager;
import com.bytedance.live.livelink.kmp.impl.extend.spatialaudio.SpatialAudioManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.audio.ISpatialAudio;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.VideoPixelFormat;
import com.ss.bytertc.engine.type.MediaStreamType;
import com.ss.bytertc.engine.video.RemoteVideoSinkConfig;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class ALambdaS144S1200000_15 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S1200000_15(AndroidWaterMarkManager androidWaterMarkManager, String str, RTCWaterMarkRegion rTCWaterMarkRegion, int i) {
        super(0);
        this.$t = i;
        this.l2 = androidWaterMarkManager;
        this.s0 = str;
        this.l1 = rTCWaterMarkRegion;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS144S1200000_15 aLambdaS144S1200000_15) {
        ((ArrayList) ((TemplateResourceDownloader) aLambdaS144S1200000_15.l2).LIZ).remove((DownloadTask) aLambdaS144S1200000_15.l1);
        ((TemplateResourceDownloader) aLambdaS144S1200000_15.l2).LIZIZ.remove(aLambdaS144S1200000_15.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS144S1200000_15 aLambdaS144S1200000_15) {
        ((ArrayList) ((TemplateResourceDownloader) aLambdaS144S1200000_15.l2).LIZ).remove((DownloadTask) aLambdaS144S1200000_15.l1);
        ((TemplateResourceDownloader) aLambdaS144S1200000_15.l2).LIZIZ.remove(aLambdaS144S1200000_15.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS144S1200000_15 aLambdaS144S1200000_15) {
        ISpatialAudio iSpatialAudioLJIIJ = C642490P1w.LJIIJ((SpatialAudioManager) aLambdaS144S1200000_15.l2, aLambdaS144S1200000_15.s0);
        if (iSpatialAudioLJIIJ != null) {
            iSpatialAudioLJIIJ.updateSelfPosition(C0P23.LIZ((C0P2U) aLambdaS144S1200000_15.l1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS144S1200000_15 aLambdaS144S1200000_15) {
        LiveCore.Builder.ILogMonitor logMonitor;
        C0P1E c0p1eLJIJJLI = ((LinkManager) aLambdaS144S1200000_15.l2).LIZ.LJIJJLI();
        if (c0p1eLJIJJLI != null) {
            String type = aLambdaS144S1200000_15.s0;
            JSONObject jSONObject = new JSONObject(((JsonObject) aLambdaS144S1200000_15.l1).toString());
            Intrinsics.checkNotNullParameter(type, "type");
            LiveCore.Builder builderLJIILLIIL = c0p1eLJIJJLI.LJIILLIIL();
            if (builderLJIILLIIL != null && (logMonitor = builderLJIILLIIL.getLogMonitor()) != null) {
                logMonitor.onLogMonitor(type, jSONObject);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS144S1200000_15 aLambdaS144S1200000_15) {
        InterfaceC671650QGa interactAnimationService;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (interactAnimationService = iInteractService.getInteractAnimationService()) != null) {
            interactAnimationService.LIZLLL(4);
        }
        ((MultiLinkDynamicWidget) aLambdaS144S1200000_15.l2).p = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Lynx-3d兼容-3d动画播放完毕，开始继续消费灵活布局动画，同时清除对3d动画的等待 layoutManager=");
        sb.append((MultiLinkDynamicWidget) aLambdaS144S1200000_15.l2);
        ALogger.i("MultiLinkDynamicWidgetNew", StringBuilderCache.release(sb));
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("key", aLambdaS144S1200000_15.s0);
        InterfaceC314510CEk interfaceC314510CEkDynamicService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicService();
        if (interfaceC314510CEkDynamicService != null) {
            interfaceC314510CEkDynamicService.X3("audio_layout", jsonObject, "request_animate_queue_result", false);
        }
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        final Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS144S1200000_15.l1;
        schedulerMainThread.scheduleDirect(new Runnable() { // from class: X.0Q2V
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0QGB.LJJJI.getClass();
                C0QGB c0qgbLIZ = C0QGC.LIZ();
                if (c0qgbLIZ != null) {
                    c0qgbLIZ.h8(objectRef.element);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS144S1200000_15 aLambdaS144S1200000_15) {
        InterfaceC671650QGa interactAnimationService;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (interactAnimationService = iInteractService.getInteractAnimationService()) != null) {
            interactAnimationService.LIZLLL(4);
        }
        ((AudioLayoutDynamicHandler) aLambdaS144S1200000_15.l2).LIZLLL = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Lynx-3d兼容-3d动画播放完毕，开始继续消费灵活布局动画，同时清除对3d动画的等待 layoutManager=");
        sb.append((AudioLayoutDynamicHandler) aLambdaS144S1200000_15.l2);
        ALogger.i("MultiLinkDynamicWidget", StringBuilderCache.release(sb));
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("key", aLambdaS144S1200000_15.s0);
        InterfaceC314510CEk interfaceC314510CEkDynamicService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicService();
        if (interfaceC314510CEkDynamicService != null) {
            interfaceC314510CEkDynamicService.X3("audio_layout", jsonObject, "request_animate_queue_result", false);
        }
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        final Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS144S1200000_15.l1;
        schedulerMainThread.scheduleDirect(new Runnable() { // from class: X.0Q2W
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0QGB.LJJJI.getClass();
                C0QGB c0qgbLIZ = C0QGC.LIZ();
                if (c0qgbLIZ != null) {
                    c0qgbLIZ.h8(objectRef.element);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS144S1200000_15 aLambdaS144S1200000_15) {
        Object obj;
        AndroidWaterMarkManager androidWaterMarkManager = (AndroidWaterMarkManager) aLambdaS144S1200000_15.l2;
        if (androidWaterMarkManager.LIZIZ == null) {
            HashMap<String, RTCWaterMarkRegion> map = new HashMap<>();
            androidWaterMarkManager.getClass();
            androidWaterMarkManager.LIZIZ = map;
        }
        if (((AndroidWaterMarkManager) aLambdaS144S1200000_15.l2).LIZIZ.containsKey(aLambdaS144S1200000_15.s0)) {
            RTCWaterMarkRegion rTCWaterMarkRegion = (RTCWaterMarkRegion) aLambdaS144S1200000_15.l1;
            if (rTCWaterMarkRegion.LJII == null) {
                RTCWaterMarkRegion rTCWaterMarkRegion2 = ((AndroidWaterMarkManager) aLambdaS144S1200000_15.l2).LIZIZ.get(aLambdaS144S1200000_15.s0);
                if (rTCWaterMarkRegion2 != null) {
                    obj = rTCWaterMarkRegion2.LJII;
                } else {
                    obj = null;
                }
                rTCWaterMarkRegion.LJII = obj;
            }
        }
        ((AndroidWaterMarkManager) aLambdaS144S1200000_15.l2).LIZIZ.put(aLambdaS144S1200000_15.s0, (RTCWaterMarkRegion) aLambdaS144S1200000_15.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS144S1200000_15 aLambdaS144S1200000_15) {
        C0P20 c0p20LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unPublishAudioStream roomId=");
        sb.append(aLambdaS144S1200000_15.s0);
        sb.append(" streamIndex=");
        sb.append((StreamIndex) aLambdaS144S1200000_15.l1);
        C0P9S.LIZJ("CommonAudioManager", StringBuilderCache.release(sb));
        InterfaceC642710P2s interfaceC642710P2sLJIIIIZZ = ((CommonAudioManager) aLambdaS144S1200000_15.l2).LIZ.LJIIIIZZ();
        if (interfaceC642710P2sLJIIIIZZ != null && (c0p20LIZJ = interfaceC642710P2sLJIIIIZZ.LIZJ(aLambdaS144S1200000_15.s0)) != null) {
            c0p20LIZJ.LIZJ((StreamIndex) aLambdaS144S1200000_15.l1, MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS144S1200000_15 aLambdaS144S1200000_15) {
        C0P1M c0p1mLIZIZ = C642490P1w.LIZIZ((ChorusManager) aLambdaS144S1200000_15.l2);
        if (c0p1mLIZIZ != null) {
            c0p1mLIZIZ.LJIIZILJ((C0P3T) aLambdaS144S1200000_15.l1);
        }
        ChorusManager chorusManager = (ChorusManager) aLambdaS144S1200000_15.l2;
        C0P3T c0p3t = (C0P3T) aLambdaS144S1200000_15.l1;
        chorusManager.getClass();
        Intrinsics.checkNotNullParameter(c0p3t, "<set-?>");
        chorusManager.LJIJI = c0p3t;
        C0P1M c0p1mLIZIZ2 = C642490P1w.LIZIZ((ChorusManager) aLambdaS144S1200000_15.l2);
        if (c0p1mLIZIZ2 != null) {
            String mainChorusUid = aLambdaS144S1200000_15.s0;
            Intrinsics.checkNotNullParameter(mainChorusUid, "mainChorusUid");
            C0P1F.LIZIZ(c0p1mLIZIZ2, c0p1mLIZIZ2.LIZ, "mainChorusUid", mainChorusUid);
        }
        ChorusManager chorusManager2 = (ChorusManager) aLambdaS144S1200000_15.l2;
        String str = aLambdaS144S1200000_15.s0;
        chorusManager2.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        chorusManager2.LIZLLL = str;
        C0P22 c0p22LJII = C642490P1w.LJII((ChorusManager) aLambdaS144S1200000_15.l2);
        if (c0p22LJII != null) {
            c0p22LJII.LJFF(true, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS144S1200000_15 aLambdaS144S1200000_15) {
        InterfaceC642410P1o interfaceC642410P1oLIZ;
        String strLJIIIIZZ;
        if (((C0P1L) aLambdaS144S1200000_15.l2).LIZIZ.LIZLLL == Status.STOPPED) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("already stop, not deal with userjoin message: roomId=");
            sb.append(aLambdaS144S1200000_15.s0);
            sb.append(" userInfo=");
            sb.append((UserInfo) aLambdaS144S1200000_15.l1);
            sb.append(" object=[");
            sb.append((C0P1L) aLambdaS144S1200000_15.l2);
            sb.append(']');
            C0P9S.LIZJ("Video_VideoSubscribeManager", StringBuilderCache.release(sb));
        } else {
            C642180P0r c642180P0r = new C642180P0r(((C0P1L) aLambdaS144S1200000_15.l2).LIZ, (UserInfo) aLambdaS144S1200000_15.l1);
            InterfaceC642720P2t interfaceC642720P2t = c642180P0r.h;
            if (interfaceC642720P2t != null) {
                interfaceC642720P2t.LJ();
            }
            c642180P0r.LIZ(((C0P1L) aLambdaS144S1200000_15.l2).LJ);
            c642180P0r.c = ((C0P1L) aLambdaS144S1200000_15.l2).LIZLLL;
            RemoteStreamKey remoteStreamKey = new RemoteStreamKey(aLambdaS144S1200000_15.s0, ((UserInfo) aLambdaS144S1200000_15.l1).uid, StreamIndex.STREAM_INDEX_MAIN);
            RemoteVideoSinkConfig remoteVideoSinkConfig = new RemoteVideoSinkConfig();
            C0P1L c0p1l = (C0P1L) aLambdaS144S1200000_15.l2;
            if (c0p1l.LJIILIIL == null) {
                VideoPixelFormat videoPixelFormat = VideoPixelFormat.I420;
                C0P1M c0p1mLIZ = c0p1l.LIZ.LIZ();
                if (c0p1mLIZ != null && (strLJIIIIZZ = c0p1mLIZ.LJIIIIZZ()) != null && (!StringsKt__StringsKt.isBlank(strLJIIIIZZ))) {
                    boolean zLIZ = C470810IRo.LIZ(strLJIIIIZZ, "rtc_ab_android_hwdec_tex_render", "rtc_enable_tex_render", false);
                    if (zLIZ) {
                        videoPixelFormat = VideoPixelFormat.UNKNOWN;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("renderABResult=");
                    sb2.append(zLIZ);
                    C0P9S.LIZJ("Video_VideoSubscribeManager", StringBuilderCache.release(sb2));
                }
                c0p1l.LJIILIIL = videoPixelFormat;
            }
            VideoPixelFormat videoPixelFormat2 = c0p1l.LJIILIIL;
            if (videoPixelFormat2 == null) {
                videoPixelFormat2 = VideoPixelFormat.I420;
            }
            remoteVideoSinkConfig.pixelFormat = videoPixelFormat2;
            InterfaceC642090P0i interfaceC642090P0iLJIIZILJ = ((C0P1L) aLambdaS144S1200000_15.l2).LIZ.LJIIZILJ();
            if (interfaceC642090P0iLJIIZILJ != null && (interfaceC642410P1oLIZ = interfaceC642090P0iLJIIZILJ.LIZ()) != null) {
                interfaceC642410P1oLIZ.LJJ(remoteStreamKey, c642180P0r, remoteVideoSinkConfig);
            }
            C0P1L c0p1l2 = (C0P1L) aLambdaS144S1200000_15.l2;
            ConcurrentHashMap<String, C642180P0r> concurrentHashMap = c0p1l2.LJI;
            UserInfo userInfo = (UserInfo) aLambdaS144S1200000_15.l1;
            synchronized (concurrentHashMap) {
                String str = userInfo.uid;
                Intrinsics.checkNotNullExpressionValue(str, "userInfo.uid");
                if (str.length() > 0 && !c0p1l2.LJI.containsKey(userInfo.uid)) {
                    ConcurrentHashMap<String, C642180P0r> concurrentHashMap2 = c0p1l2.LJI;
                    String str2 = userInfo.uid;
                    Intrinsics.checkNotNullExpressionValue(str2, "userInfo.uid");
                    concurrentHashMap2.put(str2, c642180P0r);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("subscribeVideoSinkMap add ");
                    sb3.append(userInfo.uid);
                    C0P9S.LIZJ("Video_VideoSubscribeManager", StringBuilderCache.release(sb3));
                } else {
                    c642180P0r.g.LIZIZ = null;
                    InterfaceC642720P2t interfaceC642720P2t2 = c642180P0r.h;
                    if (interfaceC642720P2t2 != null) {
                        interfaceC642720P2t2.release();
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Already received onUserJoined of ");
                    sb4.append(userInfo.uid);
                    C0P9S.LIZIZ("Video_VideoSubscribeManager", StringBuilderCache.release(sb4));
                }
            }
            C0P22 c0p22LJIJ = ((C0P1L) aLambdaS144S1200000_15.l2).LIZ.LJIJ();
            if (c0p22LJIJ != null) {
                c0p22LJIJ.LJFF(true, false);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S1200000_15(String str, StreamIndex streamIndex, CommonAudioManager commonAudioManager, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = streamIndex;
        this.l2 = commonAudioManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S1200000_15(ChorusManager chorusManager, C0P3T c0p3t, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = chorusManager;
        this.l1 = c0p3t;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S1200000_15(TemplateResourceDownloader templateResourceDownloader, DownloadTask downloadTask, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = templateResourceDownloader;
        this.l1 = downloadTask;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS144S1200000_15(MultiLinkDynamicWidget multiLinkDynamicWidget, MultiLinkDynamicWidget multiLinkDynamicWidget2, String str, Ref.ObjectRef<Function0<Unit>> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l2 = multiLinkDynamicWidget;
        this.s0 = multiLinkDynamicWidget2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S1200000_15(LinkManager linkManager, String str, JsonObject jsonObject, int i) {
        super(0);
        this.$t = i;
        this.l2 = linkManager;
        this.s0 = str;
        this.l1 = jsonObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S1200000_15(SpatialAudioManager spatialAudioManager, String str, C0P2U c0p2u, int i) {
        super(0);
        this.$t = i;
        this.l2 = spatialAudioManager;
        this.s0 = str;
        this.l1 = c0p2u;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S1200000_15(C0P1L c0p1l, String str, UserInfo userInfo, int i) {
        super(0);
        this.$t = i;
        this.l2 = c0p1l;
        this.s0 = str;
        this.l1 = userInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS144S1200000_15(AudioLayoutDynamicHandler audioLayoutDynamicHandler, AudioLayoutDynamicHandler audioLayoutDynamicHandler2, String str, Ref.ObjectRef<Function0<Unit>> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l2 = audioLayoutDynamicHandler;
        this.s0 = audioLayoutDynamicHandler2;
        this.l1 = str;
    }
}
