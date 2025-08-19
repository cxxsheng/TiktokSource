package com.ss.android.ugc.aweme.video;

import X.AbstractC824050WEe;
import X.C01VX;
import X.C0XNL;
import X.C1322460kPR;
import X.C13ZW;
import X.C20121713hU;
import X.InterfaceC1319360kKR;
import X.InterfaceC1343810kxs;
import X.InterfaceC1662260tFV;
import X.InterfaceC1664750tJW;
import X.InterfaceC20076613aD;
import X.InterfaceC20091213cZ;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.aweme.simkit.model.builder.PlayerOptionsBuilder;
import com.ss.android.ugc.aweme.simkit.model.builder.SimDataBuilder;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.MediaType;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import defpackage.v2;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class PoiSimPlayerVideoView extends AbstractC824050WEe implements InterfaceC20091213cZ {
    public String a;
    public InterfaceC1662260tFV b;

    public /* bridge */ /* synthetic */ InterfaceC20091213cZ getNextPlayerHost() {
        return null;
    }

    @Override // X.InterfaceC20091213cZ
    public FrameLayout getPlayViewContainer() {
        return this;
    }

    @Override // X.InterfaceC20091213cZ
    public /* bridge */ /* synthetic */ Surface getSurface() {
        return null;
    }

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ boolean isUseTextureViewDirectly() {
        return false;
    }

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ boolean useForSharePlayer() {
        return false;
    }

    public HashMap getParams() {
        return new HashMap();
    }

    @Override // X.AbstractC824050WEe
    public final boolean LJ() {
        InterfaceC1343810kxs playState = getPlayState();
        if (playState == null || playState.getState() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC824050WEe
    public final Boolean LIZJ() {
        InterfaceC1343810kxs playState = getPlayState();
        if (playState != null) {
            return Boolean.valueOf(playState.isPaused());
        }
        return null;
    }

    @Override // X.AbstractC824050WEe
    public final Boolean LIZLLL() {
        InterfaceC1343810kxs playState = getPlayState();
        if (playState != null) {
            return Boolean.valueOf(playState.isPlaying());
        }
        return null;
    }

    @Override // X.AbstractC824050WEe
    public final void LJIIIIZZ() {
        if (!TextUtils.isEmpty(this.a)) {
            String str = this.a;
            Intrinsics.checkNotNull(str);
            C1322460kPR.LIZ(str);
        }
    }

    public final void LJIIL() {
        if (!TextUtils.isEmpty(this.a)) {
            String str = this.a;
            Intrinsics.checkNotNull(str);
            C1322460kPR.LIZIZ(str);
        }
    }

    private final InterfaceC1343810kxs getPlayState() {
        InterfaceC1662260tFV interfaceC1662260tFV;
        if (TextUtils.isEmpty(this.a)) {
            return null;
        }
        String playerKey = this.a;
        Intrinsics.checkNotNull(playerKey);
        Intrinsics.checkNotNullParameter(playerKey, "playerKey");
        Reference reference = (Reference) ((LinkedHashMap) C1322460kPR.LIZ).get(playerKey);
        if (reference == null || (interfaceC1662260tFV = (InterfaceC1662260tFV) reference.get()) == null) {
            return null;
        }
        return interfaceC1662260tFV.getPlayState();
    }

    @Override // X.AbstractC824050WEe
    public final void LJFF() {
        InterfaceC1662260tFV interfaceC1662260tFV;
        if (!TextUtils.isEmpty(this.a)) {
            String playerKey = this.a;
            Intrinsics.checkNotNull(playerKey);
            Intrinsics.checkNotNullParameter(playerKey, "playerKey");
            Reference reference = (Reference) ((LinkedHashMap) C1322460kPR.LIZ).get(playerKey);
            if (reference != null && (interfaceC1662260tFV = (InterfaceC1662260tFV) reference.get()) != null) {
                interfaceC1662260tFV.pause();
            }
        }
    }

    @Override // X.AbstractC824050WEe
    public final void LJIIJJI() {
        InterfaceC1343810kxs playState;
        InterfaceC1662260tFV interfaceC1662260tFV = this.b;
        if (interfaceC1662260tFV == null || this.a == null) {
            return;
        }
        InterfaceC1343810kxs playState2 = interfaceC1662260tFV.getPlayState();
        if (playState2 != null && playState2.isPlaying()) {
            return;
        }
        InterfaceC1662260tFV interfaceC1662260tFV2 = this.b;
        if (interfaceC1662260tFV2 != null && (playState = interfaceC1662260tFV2.getPlayState()) != null && playState.isPaused()) {
            String str = this.a;
            Intrinsics.checkNotNull(str);
            C1322460kPR.LIZIZ(str);
        } else {
            String str2 = this.a;
            Intrinsics.checkNotNull(str2);
            C1322460kPR.LIZJ(str2);
        }
    }

    @Override // X.AbstractC824050WEe
    public final void LJI() {
        Reference reference;
        InterfaceC1662260tFV interfaceC1662260tFV;
        String str = this.a;
        if (str != null && (reference = (Reference) ((LinkedHashMap) C1322460kPR.LIZ).get(str)) != null && (interfaceC1662260tFV = (InterfaceC1662260tFV) reference.get()) != null) {
            Map<String, List<WeakReference<InterfaceC20091213cZ>>> map = C1322460kPR.LIZJ;
            List<WeakReference<InterfaceC20091213cZ>> arrayList = (List) ((LinkedHashMap) map).get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            if (arrayList.isEmpty()) {
                interfaceC1662260tFV.LIZLLL(this);
                arrayList.add(new WeakReference<>(this));
                map.put(str, arrayList);
                return;
            }
            interfaceC1662260tFV.LJ(this);
            Iterator<T> it = arrayList.iterator();
            boolean z = false;
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((Reference) it.next()).get(), this)) {
                    z = true;
                }
            }
            if (z) {
                return;
            }
            arrayList.add(new WeakReference<>(this));
        }
    }

    @Override // X.AbstractC824050WEe
    public final void LJII() {
        List list;
        String str = this.a;
        if (str != null && (list = (List) ((LinkedHashMap) C1322460kPR.LIZJ).get(str)) != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (Intrinsics.areEqual(((Reference) list.get(i)).get(), this)) {
                    if (i >= 0) {
                        int size2 = list.size() - 1;
                        if (i <= size2) {
                            while (true) {
                                list.remove(size2);
                                if (size2 == i) {
                                    break;
                                } else {
                                    size2--;
                                }
                            }
                        }
                        if (list.isEmpty()) {
                            C1322460kPR.LIZ(str);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiSimPlayerVideoView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC824050WEe
    public final void LJIIIZ(InterfaceC1319360kKR callback) {
        List list;
        Intrinsics.checkNotNullParameter(callback, "callback");
        String str = this.a;
        if (str != null && (list = (List) ((LinkedHashMap) C1322460kPR.LIZLLL).get(str)) != null) {
            list.remove(callback);
        }
    }

    @Override // X.AbstractC824050WEe
    public void setSurfaceVisibility(int i) {
        SurfaceView surfaceView;
        if (getChildCount() > 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof SurfaceView) && (surfaceView = (SurfaceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                surfaceView.setVisibility(i);
            }
        }
    }

    @Override // X.AbstractC824050WEe
    public final void LIZ(InterfaceC1319360kKR callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        String str = this.a;
        if (str != null) {
            Map<String, List<InterfaceC1319360kKR>> map = C1322460kPR.LIZLLL;
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            if (linkedHashMap.get(str) == null) {
                map.put(str, new ArrayList());
            }
            List list = (List) linkedHashMap.get(str);
            if (list != null) {
                list.add(callback);
            }
        }
    }

    @Override // X.AbstractC824050WEe
    public final void LJIIJ(float f) {
        String str;
        InterfaceC1662260tFV interfaceC1662260tFV;
        if (this.b == null || (str = this.a) == null) {
            return;
        }
        Intrinsics.checkNotNull(str);
        Reference reference = (Reference) ((LinkedHashMap) C1322460kPR.LIZ).get(str);
        if (reference != null && (interfaceC1662260tFV = (InterfaceC1662260tFV) reference.get()) != null) {
            interfaceC1662260tFV.seek(f);
        }
    }

    @Override // X.AbstractC824050WEe, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.PoiSimPlayerVideoView", "com_ss_android_ugc_aweme_video_PoiSimPlayerVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC824050WEe
    public void setMute(boolean z) {
        InterfaceC1662260tFV interfaceC1662260tFV;
        InterfaceC1664750tJW configSetter;
        InterfaceC1662260tFV interfaceC1662260tFV2;
        InterfaceC1664750tJW configSetter2;
        C13ZW c13zwLJ;
        if (!TextUtils.isEmpty(this.a)) {
            String playerKey = this.a;
            Intrinsics.checkNotNull(playerKey);
            Intrinsics.checkNotNullParameter(playerKey, "playerKey");
            InterfaceC20076613aD interfaceC20076613aD = (InterfaceC20076613aD) ((LinkedHashMap) C1322460kPR.LIZIZ).get(playerKey);
            if (interfaceC20076613aD != null && (c13zwLJ = interfaceC20076613aD.LJ()) != null) {
                c13zwLJ.LJJIJL = z;
            }
            if (z) {
                Reference reference = (Reference) ((LinkedHashMap) C1322460kPR.LIZ).get(playerKey);
                if (reference != null && (interfaceC1662260tFV2 = (InterfaceC1662260tFV) reference.get()) != null && (configSetter2 = interfaceC1662260tFV2.getConfigSetter()) != null) {
                    configSetter2.mute();
                    return;
                }
                return;
            }
            Reference reference2 = (Reference) ((LinkedHashMap) C1322460kPR.LIZ).get(playerKey);
            if (reference2 == null || (interfaceC1662260tFV = (InterfaceC1662260tFV) reference2.get()) == null || (configSetter = interfaceC1662260tFV.getConfigSetter()) == null) {
                return;
            }
            configSetter.unmute();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiSimPlayerVideoView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
    }

    @Override // X.AbstractC824050WEe
    public final void LIZIZ(final String key, String vid, String videoUrl) {
        InterfaceC1662260tFV interfaceC1662260tFVCreatePlayer;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        if (TextUtils.isEmpty(this.a)) {
            this.a = key;
            Map<String, WeakReference<InterfaceC1662260tFV>> map = C1322460kPR.LIZ;
            Reference reference = (Reference) ((LinkedHashMap) map).get(key);
            InterfaceC1662260tFV interfaceC1662260tFV = null;
            if ((reference != null && (interfaceC1662260tFVCreatePlayer = (InterfaceC1662260tFV) reference.get()) != null) || (interfaceC1662260tFVCreatePlayer = C01VX.LIZ().createPlayer()) != null) {
                interfaceC1662260tFVCreatePlayer.LJIIIZ(new IPlayListener() { // from class: X.0kKQ
                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
                        IPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                        IPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onBuffering(String str, boolean z) {
                        IPlayListener.CC.$default$onBuffering(this, str, z);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onBuffering(boolean z) {
                        IPlayListener.CC.$default$onBuffering(this, z);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                        IPlayListener.CC.$default$onCompleteLoaded(this, str, z);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
                        IPlayListener.CC.$default$onDecoderBuffering(this, str, z);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onDecoderBuffering(boolean z) {
                        IPlayListener.CC.$default$onDecoderBuffering(this, z);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onPlayCompleted(String str, int i) {
                        IPlayListener.CC.$default$onPlayCompleted(this, str, i);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                        IPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                        IPlayListener.CC.$default$onPlayFailed(this, mediaError);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
                        IPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onPlayPause(String str) {
                        IPlayListener.CC.$default$onPlayPause(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onPlayPrepare(String str) {
                        IPlayListener.CC.$default$onPlayPrepare(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onPlayProgressChange(float f) {
                        IPlayListener.CC.$default$onPlayProgressChange(this, f);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onPlayRelease(String str) {
                        IPlayListener.CC.$default$onPlayRelease(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onPlayStop(String str) {
                        IPlayListener.CC.$default$onPlayStop(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                        IPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public /* bridge */ /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                        IPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener
                    public final /* synthetic */ void onPreRenderReady(String str) {
                        OnPreRenderListener.CC.$default$onPreRenderReady(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onPreparePlay(String str) {
                        IPlayListener.CC.$default$onPreparePlay(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                        IPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                        IPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                        IPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                        IPlayListener.CC.$default$onRenderReady(this, playerEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                        IPlayListener.CC.$default$onRetryOnError(this, mediaError);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                        IPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onSeekEnd(String str, boolean z) {
                        IPlayListener.CC.$default$onSeekEnd(this, str, z);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onSeekStart(String str, int i, float f) {
                        IPlayListener.CC.$default$onSeekStart(this, str, i, f);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                        IPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                        IPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPausePlay(String str) {
                        List list = (List) ((LinkedHashMap) C1322460kPR.LIZLLL).get(key);
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                ((InterfaceC1319360kKR) it.next()).onPause();
                            }
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlayCompleted(String str) {
                        List list = (List) ((LinkedHashMap) C1322460kPR.LIZLLL).get(key);
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                ((InterfaceC1319360kKR) it.next()).onComplete();
                            }
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlaying(String str) {
                        List list = (List) ((LinkedHashMap) C1322460kPR.LIZLLL).get(key);
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                ((InterfaceC1319360kKR) it.next()).onPlay();
                            }
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onResumePlay(String str) {
                        List list = (List) ((LinkedHashMap) C1322460kPR.LIZLLL).get(key);
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                ((InterfaceC1319360kKR) it.next()).onResume();
                            }
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlayProgressChange(String str, long j, long j2) {
                        List list = (List) ((LinkedHashMap) C1322460kPR.LIZLLL).get(key);
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                ((InterfaceC1319360kKR) it.next()).LJLIL(j);
                            }
                        }
                    }
                });
                map.put(key, new WeakReference<>(interfaceC1662260tFVCreatePlayer));
                SimDataBuilder simDataBuilder = new SimDataBuilder();
                simDataBuilder.setSourceID(vid);
                C20121713hU c20121713hUCreatePlayItem = simDataBuilder.createPlayItem();
                c20121713hUCreatePlayItem.LIZIZ(videoUrl);
                c20121713hUCreatePlayItem.LIZJ = 0;
                PlayerOptionsBuilder playerOptionsBuilderPlayerOptions = c20121713hUCreatePlayItem.LIZ().playerOptions();
                playerOptionsBuilderPlayerOptions.setMediaType(MediaType.VIDEO);
                SimDataBuilder upToBuilder = playerOptionsBuilderPlayerOptions.setUpToBuilder();
                Intrinsics.checkNotNull(upToBuilder);
                InterfaceC20076613aD interfaceC20076613aDBuildIPlayRequest = upToBuilder.toBuild().buildIPlayRequest();
                Intrinsics.checkNotNullExpressionValue(interfaceC20076613aDBuildIPlayRequest, "buildIPlayRequest(...)");
                C1322460kPR.LIZIZ.put(key, interfaceC20076613aDBuildIPlayRequest);
                interfaceC1662260tFVCreatePlayer.LJI(key, CollectionsKt__CollectionsJVMKt.listOf(interfaceC20076613aDBuildIPlayRequest));
                interfaceC1662260tFV = interfaceC1662260tFVCreatePlayer;
            }
            this.b = interfaceC1662260tFV;
        }
    }
}
