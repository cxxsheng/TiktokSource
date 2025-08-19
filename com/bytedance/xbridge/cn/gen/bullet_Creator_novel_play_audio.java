package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import android.content.Context;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.ugc.aweme.novelapi.AudioPlayMgr;
import com.bytedance.ies.ugc.aweme.novelapi.AudioPlayMgr$observer$2$a;
import com.bytedance.ies.ugc.aweme.novelapi.jsb.NovelMethodProxy;
import com.bytedance.ies.ugc.aweme.novelapi.jsb.e0;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.simkit.model.builder.PlayerOptionsBuilder;
import com.ss.android.ugc.aweme.simkit.model.builder.SimDataBuilder;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.MediaType;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class bullet_Creator_novel_play_audio {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new e0(contextProviderFactory) { // from class: X.0l6k
            public final String c;

            @Override // com.bytedance.ies.ugc.aweme.novelapi.jsb.e0, X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.c;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "provider");
                this.c = "novel.play_audio";
            }

            @Override // com.bytedance.ies.ugc.aweme.novelapi.jsb.e0, X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                String sessionId;
                Activity activityLIZ;
                Object objCreateFailure;
                int iIntValue;
                Lifecycle lifecycle;
                IKitViewService kitView;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String strOptString = params.optString("url");
                String bookId = params.optString("book_id");
                double dOptDouble = params.optDouble("speed", 1.0d);
                Intrinsics.checkNotNull(strOptString);
                int iIntValue2 = 0;
                if (strOptString.length() == 0) {
                    iReturn.onFailed(0, "url empty");
                    return;
                }
                IBulletContainer iBulletContainer = (IBulletContainer) this.a.provideInstance(IBulletContainer.class);
                if (iBulletContainer == null || (kitView = iBulletContainer.getKitView()) == null || (sessionId = kitView.getSessionId()) == null) {
                    sessionId = "";
                }
                String strOptString2 = params.optString("bgm_url");
                final float fOptDouble = (float) params.optDouble("bgm_volume", 0.08d);
                Context context = (Context) this.a.provideInstance(Context.class);
                if (context == null) {
                    activityLIZ = null;
                } else {
                    try {
                        NovelMethodProxy.LIZ.getClass();
                        activityLIZ = NovelMethodProxy.LIZ(context);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.nov1.js.ada.nov10", "h", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                }
                if (activityLIZ instanceof FragmentActivity) {
                    objCreateFailure = (FragmentActivity) activityLIZ;
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                ComponentActivity componentActivity = (ComponentActivity) objCreateFailure;
                Lazy lazy = AudioPlayMgr.LIZ;
                Intrinsics.checkNotNull(bookId);
                float f = (float) dOptDouble;
                Intrinsics.checkNotNullParameter(bookId, "bookId");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(bookId);
                sb.append('_');
                sb.append(sessionId);
                String strRelease = StringBuilderCache.release(sb);
                if (!AudioPlayMgr.LJFF || !Intrinsics.areEqual(AudioPlayMgr.LJ, strRelease)) {
                    AudioPlayMgr.LJ = strRelease;
                    AudioPlayMgr.LJFF = true;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("play key=");
                    sb2.append(strRelease);
                    ALog.d("AudioPlayMgr", StringBuilderCache.release(sb2));
                    AudioPlayMgr.LIZIZ().release();
                    SimDataBuilder simDataBuilder = new SimDataBuilder();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append("_tts");
                    simDataBuilder.setSourceID(StringBuilderCache.release(sb3));
                    C20121713hU c20121713hUCreatePlayItem = simDataBuilder.createPlayItem();
                    c20121713hUCreatePlayItem.LIZIZ(strOptString);
                    PlayerOptionsBuilder playerOptionsBuilderPlayerOptions = c20121713hUCreatePlayItem.LIZ().playerOptions();
                    MediaType mediaType = MediaType.AUDIO;
                    playerOptionsBuilderPlayerOptions.setMediaType(mediaType);
                    playerOptionsBuilderPlayerOptions.setSpeed(f);
                    playerOptionsBuilderPlayerOptions.setLoop(false);
                    Integer num = (Integer) ((LinkedHashMap) AudioPlayMgr.LIZIZ).get(strRelease);
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    playerOptionsBuilderPlayerOptions.setStartTime(iIntValue);
                    PlayRequest playRequestBuildPlayRequest = playerOptionsBuilderPlayerOptions.setUpToBuilder().toBuild().buildPlayRequest();
                    AudioPlayMgr.LIZIZ().setOnUIPlayListener(new OnUIPlayListener() { // from class: X.0k82
                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                            return OnUIPlayListener.CC.$default$getWrapperedListener(this);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
                            OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                            OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onBuffering(String str, boolean z) {
                            OnUIPlayListener.CC.$default$onBuffering(this, str, z);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onBuffering(boolean z) {
                            OnUIPlayListener.CC.$default$onBuffering(this, z);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                            OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
                            OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onDecoderBuffering(boolean z) {
                            OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                            OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                            OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                            OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPausePlay(String str) {
                            OnUIPlayListener.CC.$default$onPausePlay(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayCompleted(String str) {
                            OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayCompleted(String str, int i) {
                            OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                            OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                            OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
                            OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayPause(String str) {
                            OnUIPlayListener.CC.$default$onPlayPause(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayPrepare(String str) {
                            OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayProgressChange(float f2) {
                            OnUIPlayListener.CC.$default$onPlayProgressChange(this, f2);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
                            OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
                            OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayRelease(String str) {
                            OnUIPlayListener.CC.$default$onPlayRelease(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayStop(String str) {
                            OnUIPlayListener.CC.$default$onPlayStop(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                            OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayStop(String str, boolean z) {
                            OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                            OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlaying(String str) {
                            OnUIPlayListener.CC.$default$onPlaying(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPreRenderSessionMissed(String str) {
                            OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPreparePlay(String str) {
                            OnUIPlayListener.CC.$default$onPreparePlay(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                            OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                            OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                            OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onResumePlay(String str) {
                            OnUIPlayListener.CC.$default$onResumePlay(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                            OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                            OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onSeekEnd(String str, boolean z) {
                            OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onSeekStart(String str, int i, float f2) {
                            OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f2);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onSpeedChanged(String str, float f2) {
                            OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f2);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                            OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                            OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onPlayPrepared(String str) {
                            ISimplifyPlayer iSimplifyPlayer;
                            InterfaceC1310080k5T legacy = AudioPlayMgr.LIZIZ().getLegacy();
                            if (legacy != null && (iSimplifyPlayer = ((C1312000k8Z) legacy).LIZ.mPlayer) != null) {
                                iSimplifyPlayer.setLoop(false);
                            }
                        }
                    });
                    AudioPlayMgr.LIZIZ().prepare(playRequestBuildPlayRequest);
                    if (LoaderUtil.INSTANCE.isNotNullOrEmpty(strOptString2)) {
                        AudioPlayMgr.LIZ().release();
                        SimDataBuilder simDataBuilder2 = new SimDataBuilder();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(strRelease);
                        sb4.append("_bgm");
                        simDataBuilder2.setSourceID(StringBuilderCache.release(sb4));
                        C20121713hU c20121713hUCreatePlayItem2 = simDataBuilder2.createPlayItem();
                        c20121713hUCreatePlayItem2.LIZIZ(strOptString2);
                        PlayerOptionsBuilder playerOptionsBuilderPlayerOptions2 = c20121713hUCreatePlayItem2.LIZ().playerOptions();
                        playerOptionsBuilderPlayerOptions2.setMediaType(mediaType);
                        playerOptionsBuilderPlayerOptions2.setLoop(true);
                        Integer num2 = (Integer) ((LinkedHashMap) AudioPlayMgr.LIZLLL).get(strRelease);
                        if (num2 != null) {
                            iIntValue2 = num2.intValue();
                        }
                        playerOptionsBuilderPlayerOptions2.setStartTime(iIntValue2);
                        PlayRequest playRequestBuildPlayRequest2 = playerOptionsBuilderPlayerOptions2.setUpToBuilder().toBuild().buildPlayRequest();
                        AudioPlayMgr.LIZ().setOnUIPlayListener(new OnUIPlayListener() { // from class: X.0k83
                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                                return OnUIPlayListener.CC.$default$getWrapperedListener(this);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
                                OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                                OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onBuffering(String str, boolean z) {
                                OnUIPlayListener.CC.$default$onBuffering(this, str, z);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onBuffering(boolean z) {
                                OnUIPlayListener.CC.$default$onBuffering(this, z);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                                OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
                                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onDecoderBuffering(boolean z) {
                                OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                                OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                                OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                                OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPausePlay(String str) {
                                OnUIPlayListener.CC.$default$onPausePlay(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayCompleted(String str) {
                                OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayCompleted(String str, int i) {
                                OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                                OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
                                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayPause(String str) {
                                OnUIPlayListener.CC.$default$onPlayPause(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayPrepare(String str) {
                                OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayProgressChange(float f2) {
                                OnUIPlayListener.CC.$default$onPlayProgressChange(this, f2);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
                                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
                                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayRelease(String str) {
                                OnUIPlayListener.CC.$default$onPlayRelease(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayStop(String str) {
                                OnUIPlayListener.CC.$default$onPlayStop(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayStop(String str, boolean z) {
                                OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                                OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlaying(String str) {
                                OnUIPlayListener.CC.$default$onPlaying(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPreRenderSessionMissed(String str) {
                                OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPreparePlay(String str) {
                                OnUIPlayListener.CC.$default$onPreparePlay(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                                OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onResumePlay(String str) {
                                OnUIPlayListener.CC.$default$onResumePlay(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                                OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onSeekEnd(String str, boolean z) {
                                OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onSeekStart(String str, int i, float f2) {
                                OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f2);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onSpeedChanged(String str, float f2) {
                                OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f2);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                                OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                                OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final void onPlayPrepared(String str) {
                                ISimplifyPlayer iSimplifyPlayer;
                                InterfaceC1310080k5T legacy = AudioPlayMgr.LIZ().getLegacy();
                                if (legacy != null && (iSimplifyPlayer = ((C1312000k8Z) legacy).LIZ.mPlayer) != null) {
                                    float volume = iSimplifyPlayer.getVolume() * fOptDouble;
                                    iSimplifyPlayer.setVolume(volume, volume);
                                }
                            }
                        });
                        AudioPlayMgr.LIZ().prepare(playRequestBuildPlayRequest2);
                    }
                    if (componentActivity != null && (lifecycle = componentActivity.getLifecycle()) != null) {
                        Lazy lazy2 = AudioPlayMgr.LJI;
                        lifecycle.removeObserver((AudioPlayMgr$observer$2$a) lazy2.getValue());
                        lifecycle.addObserver((AudioPlayMgr$observer$2$a) lazy2.getValue());
                    }
                }
                iReturn.onRawSuccess(new JSONObject());
            }
        };
    }
}
