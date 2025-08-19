package com.bytedance.ies.ugc.aweme.classroom.player;

import X.C0X0O;
import X.C1HS4;
import X.C2352021GvN;
import X.C2362141HRx;
import X.C2362151HRy;
import X.C283600AxH;
import X.C842130Wu0;
import X.C844080Wx9;
import X.C845570WzY;
import X.InterfaceC21285718Bo;
import X.InterfaceC2352071GvS;
import X.InterfaceC2362161HRz;
import Y.AComparatorS55S0000000_1;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.classroom.hostapi.dependency.video.EPPlayRequest;
import com.bytedance.classroom.hostapi.dependency.video.FirstFrameEvent;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.classroom.hostapi.dependency.video.IHostVideoPlayerListener;
import com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer;
import com.bytedance.classroom.hostapi.foundation.IHostApp;
import com.bytedance.classroom.hostapi.foundation.base.IBaseHostApp;
import com.bytedance.ies.ugc.aweme.classroom.player.EPVideoView;
import com.bytedance.ies.ugc.aweme.classroom.player.fullscreen.VideoFullScreenOperator;
import com.bytedance.ies.ugc.aweme.classroom.player.fullscreen.VideoScreenState;
import com.bytedance.ies.ugc.aweme.classroom.player.info.EPVideoStateInquirer;
import com.bytedance.ies.ugc.aweme.classroom.player.info.state.EPPlayerState;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS107S1300000_51;
import kotlin.jvm.internal.ALambdaS175S1200000_51;
import kotlin.jvm.internal.ALambdaS225S1100000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class EPPlayController implements IHostVideoPlayerListener, InterfaceC21285718Bo, InterfaceC2352071GvS, Function3<String, EPPlayerState, EPPlayerState, Unit> {
    public final EPVideoView a;
    public final IVideoPlayer b;
    public final CopyOnWriteArraySet<InterfaceC2362161HRz> c;
    public final EPVideoStateInquirer d;
    public final HashMap<Lifecycle, List<C2362141HRx>> e;
    public C2352021GvN f;
    public final IHostApp g;
    public String h;
    public final C845570WzY i;
    public boolean j;
    public boolean k;
    public final VideoFullScreenOperator l;

    @Override // com.bytedance.classroom.hostapi.dependency.video.IHostVideoPlayerListener
    public final void onSeekStart(String str, int i, float f) {
    }

    public final void LJIIIZ() {
        this.b.LJFF();
    }

    public final void LJIIJ() {
        C2352021GvN c2352021GvN;
        if (this.j && (c2352021GvN = this.f) != null) {
            c2352021GvN.f = true;
            c2352021GvN.a.postDelayed(c2352021GvN.h, 2000L);
        }
    }

    public final void LJIIIIZZ() {
        if (!this.j) {
            return;
        }
        this.j = true;
        this.b.LJIIIZ(false);
        if (this.f == null) {
            Context context = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.f = new C2352021GvN(context, this);
        }
        C2352021GvN c2352021GvN = this.f;
        if (c2352021GvN != null) {
            C2352021GvN.LIZIZ(c2352021GvN);
        }
    }

    public final Callable<C283600AxH> LIZLLL(float f) {
        return this.b.LJ(f);
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IHostVideoPlayerListener
    public final void M1(String str) {
        LIZJ("onVideoRelease", str, new ALambdaS225S1100000_51(this, str, 6));
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IHostVideoPlayerListener
    public final void N1(String str) {
        LIZJ("onVideoResume", str, new ALambdaS225S1100000_51(this, str, 7));
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IHostVideoPlayerListener
    public final void P1(String str) {
        LIZJ("onVideoPause", str, new ALambdaS225S1100000_51(this, str, 4));
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IHostVideoPlayerListener
    public final void R1(String str) {
        LIZJ("onPrepare", str, new ALambdaS225S1100000_51(this, str, 2));
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IHostVideoPlayerListener
    public final void K1(String str) {
        this.d.LIZJ = false;
        LIZJ("onVideoPlay", str, new ALambdaS225S1100000_51(this, str, 5));
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IHostVideoPlayerListener
    public final void L1(String str) {
        if (this.d.LJII().b == EPPlayerState.STATE_STOPPED) {
            return;
        }
        LJIIJ();
        LIZJ("onVideoStop", str, new ALambdaS225S1100000_51(this, str, 8));
    }

    public final void LJII(InterfaceC2362161HRz listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.c.contains(listener)) {
            this.c.add(listener);
        }
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IHostVideoPlayerListener
    public final void O1(String str) {
        if (!this.d.LIZLLL.LJII) {
            LJIIJ();
        }
        LIZJ("onVideoCompleted", str, new ALambdaS225S1100000_51(this, str, 3));
    }

    @Override // X.InterfaceC2352071GvS
    public final void onAudioFocusGain(boolean z) {
        Set<Map.Entry<Lifecycle, List<C2362141HRx>>> setEntrySet = this.e.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            Iterator it2 = ((Iterable) value).iterator();
            while (it2.hasNext()) {
                ((C2362141HRx) it2.next()).LLLZZ(this.a, this.h, z);
            }
        }
    }

    @Override // X.InterfaceC2352071GvS
    public final void onAudioFocusLoss(boolean z) {
        Set<Map.Entry<Lifecycle, List<C2362141HRx>>> setEntrySet = this.e.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            Iterator it2 = ((Iterable) value).iterator();
            while (it2.hasNext()) {
                ((C2362141HRx) it2.next()).LJZL(this.a, this.h, z);
            }
        }
    }

    @Override // X.InterfaceC21285718Bo
    public final void LIZIZ(boolean z) {
        this.d.getClass();
        Set<Map.Entry<Lifecycle, List<C2362141HRx>>> setEntrySet = this.e.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            Iterator it2 = ((Iterable) value).iterator();
            while (it2.hasNext()) {
                ((C2362141HRx) it2.next()).LLLLLLLLL(this.a, z);
            }
        }
    }

    public final void LJFF(EPPlayRequest playRequest) throws JSONException {
        boolean z;
        Intrinsics.checkNotNullParameter(playRequest, "playRequest");
        LIZJ("onSwitch play", this.h, new ALambdaS882S0100000_51(this, 174));
        this.b.LJIIJ(playRequest);
        this.h = playRequest.LIZ;
        EPVideoStateInquirer ePVideoStateInquirer = this.d;
        ePVideoStateInquirer.getClass();
        C2362151HRy c2362151HRy = ePVideoStateInquirer.LIZLLL;
        c2362151HRy.LIZ = playRequest.LIZ;
        c2362151HRy.LIZLLL = playRequest.LJIIJ;
        c2362151HRy.LJIIIZ = playRequest.LJI;
        c2362151HRy.LJI = playRequest.LJFF;
        c2362151HRy.LJII = playRequest.LJ;
        c2362151HRy.LJIIIIZZ = playRequest.isAudio();
        ePVideoStateInquirer.LIZLLL.getClass();
        ePVideoStateInquirer.LIZLLL.LJFF = playRequest.LIZLLL;
        String str = playRequest.LIZIZ;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            VideoModel videoModel = new VideoModel();
            videoModel.initWithJson(new JSONObject(str));
            List<VideoInfo> videoInfoList = videoModel.getVideoInfoList();
            if (videoInfoList != null) {
                Iterator<VideoInfo> it = videoInfoList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    VideoInfo next = it.next();
                    if (next != null) {
                        int valueInt = next.getValueInt(1);
                        int valueInt2 = next.getValueInt(2);
                        if (valueInt2 > 0 && valueInt > 0) {
                            C2362151HRy c2362151HRy2 = ePVideoStateInquirer.LIZLLL;
                            c2362151HRy2.LIZIZ = valueInt;
                            c2362151HRy2.LIZJ = valueInt2;
                            break;
                        }
                    }
                }
            }
            C2362151HRy c2362151HRy3 = ePVideoStateInquirer.LIZLLL;
            ArrayList arrayList = new ArrayList();
            Resolution[] supportResolutions = videoModel.getSupportResolutions();
            Intrinsics.checkNotNullExpressionValue(supportResolutions, "getSupportResolutions(...)");
            ArrayList arrayList2 = new ArrayList();
            for (Resolution resolution : supportResolutions) {
                IEPVideoResolution iEPVideoResolutionFromStr = IEPVideoResolution.fromStr(resolution.toString(VideoRef.TYPE_VIDEO));
                if (iEPVideoResolutionFromStr != null) {
                    arrayList2.add(iEPVideoResolutionFromStr);
                }
            }
            arrayList.addAll(arrayList2);
            if (arrayList.isEmpty()) {
                arrayList.add(IEPVideoResolution.SuperHigh);
            }
            if (arrayList.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS55S0000000_1(5));
            }
            c2362151HRy3.LJIIJ = arrayList;
        }
        C2362151HRy c2362151HRy4 = this.d.LIZLLL;
        S1(c2362151HRy4.LIZIZ, c2362151HRy4.LIZJ);
        VideoFullScreenOperator videoFullScreenOperator = this.l;
        if (videoFullScreenOperator.b == VideoScreenState.FULL) {
            z = true;
        } else {
            z = false;
        }
        int iLJIIJ = videoFullScreenOperator.LJIIJ(z);
        if (videoFullScreenOperator.LJIILLIIL(iLJIIJ)) {
            videoFullScreenOperator.LJ(iLJIIJ, z, false, false);
            videoFullScreenOperator.LJIIZILJ(iLJIIJ);
            videoFullScreenOperator.LIZLLL(iLJIIJ, z, false, false);
            videoFullScreenOperator.LJIILIIL(z, videoFullScreenOperator.LJIILL());
            videoFullScreenOperator.LIZ(iLJIIJ, true);
        }
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IHostVideoPlayerListener
    public final void onBuffering(final String str, final boolean z) {
        LIZJ("onBuffering", str, new Function0<Unit>() { // from class: com.bytedance.ies.ugc.aweme.classroom.player.EPPlayController.onBuffering.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                EPPlayController ePPlayController = EPPlayController.this;
                CopyOnWriteArraySet<InterfaceC2362161HRz> copyOnWriteArraySet = ePPlayController.c;
                String str2 = str;
                boolean z2 = z;
                Iterator<InterfaceC2362161HRz> it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    it.next().onBuffering(ePPlayController.d, str2, z2);
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IHostVideoPlayerListener
    public final void S1(int i, int i2) {
        Iterator<InterfaceC2362161HRz> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onVideoSizeChange(this.d, this.h, i, i2);
        }
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IHostVideoPlayerListener
    public final void onSeekEnd(String str, boolean z) {
        Iterator<InterfaceC2362161HRz> it = this.c.iterator();
        while (it.hasNext()) {
            InterfaceC2362161HRz next = it.next();
            EPVideoStateInquirer ePVideoStateInquirer = this.d;
            next.onSeekEnd(ePVideoStateInquirer, z, ePVideoStateInquirer.getCurrentPlayPosition());
        }
    }

    public final void LJI(Lifecycle lifecycle, C1HS4 lifVideoHandler) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(lifVideoHandler, "lifVideoHandler");
        if (this.e.get(lifecycle) == null) {
            this.e.put(lifecycle, new ArrayList());
        }
        List<C2362141HRx> list = this.e.get(lifecycle);
        if (list != null) {
            list.add(new C2362141HRx(lifecycle, this.a, lifVideoHandler));
        }
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IHostVideoPlayerListener
    public final void onVideoRenderStart(String str, FirstFrameEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IHostVideoPlayerListener.DefaultImpls.onVideoRenderStart(this, str, event);
        this.d.LIZLLL.LJIIIZ = event.getInitResolution();
        this.d.LIZLLL.LJIIJJI = event.getCodeType();
        LIZJ("onVideoRenderStart", str, new ALambdaS175S1200000_51(this, str, event, 2));
    }

    public EPPlayController(EPVideoView videoView, IVideoPlayer hostPlayer) {
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        Intrinsics.checkNotNullParameter(hostPlayer, "hostPlayer");
        this.a = videoView;
        this.b = hostPlayer;
        CopyOnWriteArraySet<InterfaceC2362161HRz> copyOnWriteArraySet = new CopyOnWriteArraySet<>();
        this.c = copyOnWriteArraySet;
        this.d = new EPVideoStateInquirer(this, hostPlayer);
        this.e = new HashMap<>();
        IHostApp iHostApp = (IHostApp) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostApp.class));
        this.g = iHostApp;
        C845570WzY c845570WzY = new C845570WzY(this);
        this.i = c845570WzY;
        this.j = true;
        this.l = new VideoFullScreenOperator(this.a);
        hostPlayer.setHostPlayerListener(this);
        copyOnWriteArraySet.add(new InterfaceC2362161HRz() { // from class: X.0Wu1
            @Override // X.InterfaceC2362161HRz
            public final void onProgressUpdate(EPVideoStateInquirer videoStateInquirer, String str, long j, long j2) {
                Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
            }

            @Override // X.InterfaceC2362161HRz
            public final void screenOrientationChangeBySensorRotate(int i, boolean z, boolean z2) {
            }

            @Override // X.InterfaceC2362161HRz
            public final void onPrepare(EPVideoStateInquirer videoStateInquirer, String str) {
                Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" onPrepare  ");
                sb.append(str);
                sb.append(' ');
                C844080Wx9.LIZ("EPVideoPlayer", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC2362161HRz
            public final void onSeekStart(EPVideoStateInquirer videoStateInquirer, long j) {
                Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSeekStart  currentPlayPosition ");
                sb.append(j);
                sb.append("  ");
                C844080Wx9.LIZ("EPVideoPlayer", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC2362161HRz
            public final void onVideoCompleted(EPVideoStateInquirer videoStateInquirer, String str) {
                Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" onVideoCompleted  播放完成 ");
                sb.append(str);
                sb.append(' ');
                C844080Wx9.LIZ("EPVideoPlayer", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC2362161HRz
            public final void onVideoPause(EPVideoStateInquirer videoStateInquirer, String str) {
                Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" onVideoPause  播放状态由播放->暂停 ");
                sb.append(str);
                sb.append(' ');
                C844080Wx9.LIZ("EPVideoPlayer", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC2362161HRz
            public final void onVideoPlay(EPVideoStateInquirer videoStateInquirer, String str) {
                Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" onVideoPlay  播放状态切换-> playing ");
                sb.append(str);
                sb.append(' ');
                C844080Wx9.LIZ("EPVideoPlayer", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC2362161HRz
            public final void onVideoRelease(EPVideoStateInquirer videoStateInquirer, String str) {
                Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" onVideoPlayRelease   释放 ");
                sb.append(str);
                sb.append(' ');
                C844080Wx9.LIZ("EPVideoPlayer", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC2362161HRz
            public final void onVideoReplay(EPVideoStateInquirer videoStateInquirer, String str) {
                Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" onVideoReplay   播放停止 ");
                sb.append(str);
                sb.append(' ');
                C844080Wx9.LIZ("EPVideoPlayer", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC2362161HRz
            public final void onVideoResume(EPVideoStateInquirer videoStateInquirer, String str) {
                Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" onVideoResume  播放状态由暂停->起播  ");
                sb.append(str);
                sb.append(' ');
                C844080Wx9.LIZ("EPVideoPlayer", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC2362161HRz
            public final void onVideoStop(EPVideoStateInquirer videoStateInquirer, String str) {
                Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" onVideoStop   播放停止 ");
                sb.append(str);
                sb.append(' ');
                C844080Wx9.LIZ("EPVideoPlayer", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC2362161HRz
            public final void onVideoRenderStart(InterfaceC842820Wv7 stateInquirer, String str, FirstFrameEvent event) {
                Intrinsics.checkNotNullParameter(stateInquirer, "stateInquirer");
                Intrinsics.checkNotNullParameter(event, "event");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" onVideoRenderStart 首帧回调 ");
                sb.append(str);
                C844080Wx9.LIZ("EPVideoPlayer", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC2362161HRz
            public final void onBuffering(EPVideoStateInquirer videoStateInquirer, String str, boolean z) {
                Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" onBuffering   开始缓冲 ");
                sb.append(str);
                sb.append("  开始 or 结束 ");
                sb.append(z);
                sb.append("  ");
                C844080Wx9.LIZ("EPVideoPlayer", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC2362161HRz
            public final void onSeekEnd(EPVideoStateInquirer videoStateInquirer, boolean z, long j) {
                Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSeekEnd  success ");
                sb.append(z);
                sb.append(" currentPlayPosition ");
                sb.append(j);
                sb.append("  ");
                C844080Wx9.LIZ("EPVideoPlayer", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC2362161HRz
            public final void onSeepedChange(EPVideoStateInquirer videoStateInquirer, float f, float f2) {
                Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSeepedChange  current ");
                sb.append(f);
                sb.append(" target ");
                sb.append(f2);
                sb.append("  ");
                C844080Wx9.LIZ("EPVideoPlayer", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC2362161HRz
            public final void onPlayStateChange(EPVideoStateInquirer ePVideoStateInquirer, String str, EPPlayerState ePPlayerState, EPPlayerState ePPlayerState2) {
                C844740WyD.LIZ(ePVideoStateInquirer, ePPlayerState, ePPlayerState2);
            }

            @Override // X.InterfaceC2362161HRz
            public final void onBufferedPercent(EPVideoStateInquirer videoStateInquirer, String str, long j, int i) {
                Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" onBufferedPercent   开始缓冲 ");
                sb.append(str);
                sb.append("   缓冲进度(视频时长) ");
                sb.append(j);
                sb.append("  percent 缓冲进度(0~100) ");
                sb.append(i);
                C844080Wx9.LIZ("EPVideoPlayer", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC2362161HRz
            public final void onVideoBitrateChanged(EPVideoStateInquirer videoStateInquirer, String str, IEPVideoResolution iEPVideoResolution, int i) {
                Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" onVideoBitrateChanged   视频清晰度或码率切换 ");
                sb.append(str);
                sb.append("   清晰度 ");
                sb.append(iEPVideoResolution);
                sb.append("  码率 ");
                sb.append(i);
                C844080Wx9.LIZ("EPVideoPlayer", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC2362161HRz
            public final void onVideoError(EPVideoStateInquirer videoStateInquirer, String str, Integer num, String str2) {
                Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" onVideoError  播放失败 ");
                sb.append(str);
                sb.append("  errorCode ");
                sb.append(num);
                sb.append(" extraInfo ");
                sb.append(str2);
                C844080Wx9.LIZ("EPVideoPlayer", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC2362161HRz
            public final void onVideoSizeChange(EPVideoStateInquirer videoStateInquirer, String str, int i, int i2) {
                Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" onVideoSizeChange  width ");
                sb.append(i);
                sb.append(" height ");
                sb.append(i2);
                C844080Wx9.LIZ("EPVideoPlayer", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC2362161HRz
            public final boolean onInterceptFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
                Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
                return false;
            }

            @Override // X.InterfaceC2362161HRz
            public final void onFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
                Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" onFullScreen fullScreen ");
                sb.append(z);
                sb.append("   targetOrientation ");
                sb.append(i);
                sb.append(" gravity ");
                sb.append(z2);
                sb.append(" byBack ");
                sb.append(z3);
                C844080Wx9.LIZ("EPVideoPlayer", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC2362161HRz
            public final void onPreFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
                Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" onPreFullScreenChange fullScreen ");
                sb.append(z);
                sb.append("   targetOrientation ");
                sb.append(i);
                sb.append(" gravity ");
                sb.append(z2);
                sb.append(" byBack ");
                sb.append(z3);
                C844080Wx9.LIZ("EPVideoPlayer", StringBuilderCache.release(sb));
            }
        });
        if (iHostApp != null) {
            iHostApp.registerAppEnterBackgroundOb(this);
        }
        ComponentCallbacks2 componentCallbacks2LJI = C842130Wu0.LJI(videoView.getContainerContext());
        if (componentCallbacks2LJI != null && (componentCallbacks2LJI instanceof LifecycleOwner)) {
            LJI(((LifecycleOwner) componentCallbacks2LJI).getLifecycle(), new C1HS4() { // from class: X.0Wwg
                @Override // X.C1HS4
                public final void LLLZZ(EPVideoView ePVideoView, String str, boolean z) {
                }

                @Override // X.C1HS4
                public final void LLJL(LifecycleOwner owner) {
                    Intrinsics.checkNotNullParameter(owner, "owner");
                }

                @Override // X.C1HS4
                public final void LLZLLLL(LifecycleOwner owner) {
                    Intrinsics.checkNotNullParameter(owner, "owner");
                }

                @Override // X.C1HS4
                public final void l(LifecycleOwner owner) {
                    Intrinsics.checkNotNullParameter(owner, "owner");
                }

                public final void LIZ(InterfaceC843780Wwf interfaceC843780Wwf) {
                    InterfaceC842820Wv7 videoStateInquirer;
                    if (interfaceC843780Wwf != null && (videoStateInquirer = interfaceC843780Wwf.getVideoStateInquirer()) != null) {
                        Boolean boolValueOf = Boolean.valueOf(videoStateInquirer.LIZIZ());
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        InterfaceC842820Wv7 videoStateInquirer2 = interfaceC843780Wwf.getVideoStateInquirer();
                        if (videoStateInquirer2 != null && videoStateInquirer2.isPaused() && !zBooleanValue) {
                            Context containerContext = interfaceC843780Wwf.getContainerContext();
                            IBaseHostApp iBaseHostApp = (IBaseHostApp) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostApp.class));
                            if (iBaseHostApp != null && containerContext == iBaseHostApp.getTopActivity()) {
                                boolValueOf.booleanValue();
                                interfaceC843780Wwf.resume();
                            }
                        }
                    }
                }

                @Override // X.C1HS4
                public final void LLLLLLJ(LifecycleOwner owner, InterfaceC843780Wwf interfaceC843780Wwf) {
                    Intrinsics.checkNotNullParameter(owner, "owner");
                    LIZ(interfaceC843780Wwf);
                }

                @Override // X.C1HS4
                public final void LLLZLL(LifecycleOwner owner, InterfaceC843780Wwf interfaceC843780Wwf) {
                    Intrinsics.checkNotNullParameter(owner, "owner");
                    if (interfaceC843780Wwf != null) {
                        interfaceC843780Wwf.clear();
                    }
                }

                @Override // X.C1HS4
                public final void LLLLLLLLL(EPVideoView ePVideoView, boolean z) {
                    InterfaceC842820Wv7 videoStateInquirer;
                    if (z && ePVideoView != null && (videoStateInquirer = ePVideoView.getVideoStateInquirer()) != null && videoStateInquirer.LJI()) {
                        LIZ(ePVideoView);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.C1HS4
                public final void w(LifecycleOwner owner, InterfaceC843780Wwf interfaceC843780Wwf) {
                    InterfaceC842820Wv7 videoStateInquirer;
                    Intrinsics.checkNotNullParameter(owner, "owner");
                    if ((owner instanceof FragmentActivity) && ((Activity) owner).isFinishing()) {
                        if (interfaceC843780Wwf != null) {
                            interfaceC843780Wwf.pause(true);
                        }
                    } else if (interfaceC843780Wwf != null && (videoStateInquirer = interfaceC843780Wwf.getVideoStateInquirer()) != null) {
                        Boolean boolValueOf = Boolean.valueOf(videoStateInquirer.isPlaying());
                        if (boolValueOf.booleanValue()) {
                            Context containerContext = interfaceC843780Wwf.getContainerContext();
                            IBaseHostApp iBaseHostApp = (IBaseHostApp) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostApp.class));
                            if (iBaseHostApp != null && containerContext == iBaseHostApp.getTopActivity()) {
                                boolValueOf.booleanValue();
                                interfaceC843780Wwf.pause(false);
                            }
                        }
                    }
                }

                @Override // X.C1HS4
                public final void LJZL(EPVideoView ePVideoView, String str, boolean z) {
                    InterfaceC842820Wv7 videoStateInquirer;
                    if (ePVideoView != null && (videoStateInquirer = ePVideoView.getVideoStateInquirer()) != null && videoStateInquirer.isPlaying()) {
                        ePVideoView.pause(true);
                    }
                }
            });
        }
        LJII(c845570WzY);
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IHostVideoPlayerListener
    public final void T1(final Integer num, final String str, final String str2) {
        LJIIJ();
        LIZJ("onVideoError", str, new Function0<Unit>() { // from class: com.bytedance.ies.ugc.aweme.classroom.player.EPPlayController$onVideoError$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                EPPlayController ePPlayController = this.this$0;
                CopyOnWriteArraySet<InterfaceC2362161HRz> copyOnWriteArraySet = ePPlayController.c;
                String str3 = str;
                Integer num2 = num;
                String str4 = str2;
                Iterator<InterfaceC2362161HRz> it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    it.next().onVideoError(ePPlayController.d, str3, num2, str4);
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IHostVideoPlayerListener
    public final void onBufferedPercent(final String str, final long j, final int i) {
        LIZJ("onBufferedPercent", str, new Function0<Unit>() { // from class: com.bytedance.ies.ugc.aweme.classroom.player.EPPlayController.onBufferedPercent.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                EPPlayController ePPlayController = EPPlayController.this;
                CopyOnWriteArraySet<InterfaceC2362161HRz> copyOnWriteArraySet = ePPlayController.c;
                String str2 = str;
                long j2 = j;
                int i2 = i;
                Iterator<InterfaceC2362161HRz> it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    it.next().onBufferedPercent(ePPlayController.d, str2, j2, i2);
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IHostVideoPlayerListener
    public final void LIZ(final long j, final long j2, final String str) {
        if (this.d.getCurrentState() == EPPlayerState.STATE_BUFFERING) {
            onBuffering(str, false);
        }
        LIZJ("onProgressUpdate", str, new Function0<Unit>() { // from class: com.bytedance.ies.ugc.aweme.classroom.player.EPPlayController$onProgressUpdate$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                EPPlayController ePPlayController = this.this$0;
                CopyOnWriteArraySet<InterfaceC2362161HRz> copyOnWriteArraySet = ePPlayController.c;
                String str2 = str;
                long j3 = j;
                long j4 = j2;
                Iterator<InterfaceC2362161HRz> it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    it.next().onProgressUpdate(ePPlayController.d, str2, j3, j4);
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IHostVideoPlayerListener
    public final void Q1(final String str, final IEPVideoResolution iEPVideoResolution, final int i) {
        if (this.d.getCurrentState().compareTo(EPPlayerState.STATE_PREPARE) <= 0) {
            return;
        }
        this.d.LIZLLL.LJIIIZ = iEPVideoResolution;
        LIZJ("onVideoBitrateChanged", str, new Function0<Unit>() { // from class: com.bytedance.ies.ugc.aweme.classroom.player.EPPlayController$onVideoBitrateChanged$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                EPPlayController ePPlayController = this.this$0;
                CopyOnWriteArraySet<InterfaceC2362161HRz> copyOnWriteArraySet = ePPlayController.c;
                String str2 = str;
                IEPVideoResolution iEPVideoResolution2 = iEPVideoResolution;
                int i2 = i;
                Iterator<InterfaceC2362161HRz> it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    it.next().onVideoBitrateChanged(ePPlayController.d, str2, iEPVideoResolution2, i2);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final void LIZJ(String str, String str2, Function0<Unit> function0) {
        String str3 = this.d.LIZLLL.LIZ;
        if (str3 != null && str2 != null && Intrinsics.areEqual(str3, str2)) {
            function0.invoke();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interrupt event ");
        sb.append(str);
        sb.append(" dispatch curSourceId != sourceId curSourceId=");
        sb.append(str3);
        sb.append(" sourceId");
        sb.append(str2);
        sb.append(' ');
        C844080Wx9.LIZIZ("EPVideoPlayer", StringBuilderCache.release(sb));
    }

    @Override // kotlin.jvm.functions.Function3
    public final Unit invoke(String str, EPPlayerState ePPlayerState, EPPlayerState ePPlayerState2) {
        String str2 = str;
        EPPlayerState current = ePPlayerState;
        EPPlayerState target = ePPlayerState2;
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(target, "target");
        LIZJ("onPlayStateChange", str2, new ALambdaS107S1300000_51(this, str2, current, target, 1));
        return Unit.INSTANCE;
    }

    public final boolean LJ(int i, boolean z, boolean z2, boolean z3) {
        Iterator<InterfaceC2362161HRz> it = this.c.iterator();
        while (it.hasNext()) {
            if (it.next().onInterceptFullScreenChange(this.d, z, i, z2, z3)) {
                return true;
            }
        }
        return false;
    }
}
