package com.ss.android.ugc.aweme.search.components.monitor;

import X.AbstractC20793016Ib;
import X.C0W41;
import X.C0Y16;
import X.C0Y30;
import X.C0Y35;
import X.C0Y4L;
import X.C0YC6;
import X.C0YR2;
import X.C1693360u3f;
import X.C16EO;
import X.C2266291DgO;
import X.C8398039t;
import X.C861680XkR;
import X.C868640Xvf;
import X.InterfaceC1992507kW;
import X.InterfaceC20093313cu;
import X.InterfaceC872100Y2z;
import android.graphics.SurfaceTexture;
import android.text.TextUtils;
import android.view.Surface;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayTimeMobExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.search.ShortAnswer;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ugc.aweme.DcmInfo;
import com.ss.ugc.aweme.PlayProgressStruct;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class SearchVideoMob implements InterfaceC872100Y2z {
    public final SearchVideoDataProvider a;
    public final Lazy b;
    public String c;
    public final Lazy d;

    @Override // X.C0Y3F, X.InterfaceC873680Y9b
    public final void LJIIIIZZ() {
    }

    @Override // X.C0Y3F, X.InterfaceC873680Y9b
    public final void LJIIIZ() {
    }

    @Override // X.C0Y3F, X.InterfaceC873680Y9b
    public final void LJJLI() {
    }

    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        return null;
    }

    @Override // X.C0Y3F
    public final void LJJLJLI(int i) {
    }

    @Override // X.InterfaceC873680Y9b
    public final void LLIFFJFJJ() {
    }

    @Override // X.InterfaceC873680Y9b
    public final String M1() {
        return "defaultString";
    }

    @Override // X.C0Y3F
    public final boolean S3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final OnUIPlayListener getWrapperedListener() {
        return null;
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBufferedPercent(String str, long j, int i) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBufferedTimeMs(String str, long j) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onBuffering(boolean z) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onCompleteLoaded(String str, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onDecoderBuffering(boolean z) {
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
    public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayCompleted(String str) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str, int i) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onPlayFailed(MediaError mediaError) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPause(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayPrepared(String str) {
        OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onPlayProgressChange(float f) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayRelease(String str) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str, boolean z) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlaying(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreRenderSessionMissed(String str) {
    }

    @Override // X.C0Y3F, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(String str, PlayerEvent playerEvent) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onRenderFirstFrameFromResume(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onRetryOnError(MediaError mediaError) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(String str, MediaError mediaError) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekEnd(String str, boolean z) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekStart(String str, int i, float f) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onSpeedChanged(String str, float f) {
        OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
    }

    @Override // X.C0Y3F, X.InterfaceC20176913qO
    public final void onSurfaceAvailable(int i, int i2) {
    }

    @Override // X.C0Y3F, X.InterfaceC20176913qO
    public final void onSurfaceDestroyed() {
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
    }

    @Override // X.C0Y3F, X.InterfaceC20176913qO
    public final void onSurfaceTextureSizeChanged(int i, int i2) {
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
    }

    @Override // X.C0Y3F, X.InterfaceC20176913qO
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onVideoSizeChanged(String str, int i, int i2) {
    }

    @Override // X.InterfaceC872100Y2z
    public final C0Y35 hI() {
        return LJIIJ();
    }

    @Override // X.C0Y3F, X.InterfaceC873680Y9b
    public final void releaseMedia() {
        LJIIJ().release();
    }

    public final Aweme LJFF() {
        SearchVideoDataProvider searchVideoDataProvider = this.a;
        if (searchVideoDataProvider != null) {
            return searchVideoDataProvider.d;
        }
        return null;
    }

    public final String LJI() {
        String str;
        SearchVideoDataProvider searchVideoDataProvider = this.a;
        if (searchVideoDataProvider == null || (str = searchVideoDataProvider.v) == null) {
            return "";
        }
        return str;
    }

    public final ItemMobParam LJII() {
        SearchVideoDataProvider searchVideoDataProvider = this.a;
        if (searchVideoDataProvider != null) {
            return searchVideoDataProvider.x;
        }
        return null;
    }

    public final C0Y35 LJIIJ() {
        return (C0Y35) this.d.getValue();
    }

    public void LJIIL() {
        if (LJFF() == null) {
            return;
        }
        LIZIZ().post();
    }

    @Override // X.C0Y3F, X.InterfaceC873680Y9b
    public void LJJLIIIJLJLI() {
        LJIIJ().setAweme(LJFF());
        LJIIJ().TT();
    }

    public VideoPlayFinishMobEvent LIZIZ() {
        String str;
        String strLJI;
        String str2;
        String str3;
        String strInvoke;
        String str4;
        String strInvoke2;
        Integer num;
        String str5;
        String str6;
        Map<String, String> mapEmptyMap;
        Map<String, ? extends Object> map;
        Map<String, ? extends Object> map2;
        Set<Map.Entry<String, ? extends Object>> setEntrySet;
        String creativeIdStr;
        String logExtra;
        Function1<? super Aweme, String> function1;
        Function1<? super Aweme, String> function12;
        Integer numValueOf;
        VideoPlayFinishMobEvent videoPlayFinishMobEvent = new VideoPlayFinishMobEvent(LJII());
        ItemMobParam itemMobParamLJII = LJII();
        String creativeIdStr2 = null;
        if (itemMobParamLJII != null && (numValueOf = Integer.valueOf(itemMobParamLJII.LJIIZILJ)) != null) {
            numValueOf.intValue();
            videoPlayFinishMobEvent.LJIIJJI = String.valueOf(numValueOf);
        }
        ItemMobParam itemMobParamLJII2 = LJII();
        if (itemMobParamLJII2 != null) {
            str = itemMobParamLJII2.LJII;
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            strLJI = LJI();
        } else {
            ItemMobParam itemMobParamLJII3 = LJII();
            if (itemMobParamLJII3 != null) {
                strLJI = itemMobParamLJII3.LJII;
            } else {
                strLJI = null;
            }
            Intrinsics.checkNotNull(strLJI);
        }
        videoPlayFinishMobEvent.LIZJ = strLJI;
        ItemMobParam itemMobParamLJII4 = LJII();
        if (itemMobParamLJII4 != null) {
            str2 = itemMobParamLJII4.LJIJJ;
        } else {
            str2 = null;
        }
        videoPlayFinishMobEvent.LJJLIIIIJ = str2;
        videoPlayFinishMobEvent.LJJJJJ(LJFF());
        videoPlayFinishMobEvent.LJJLIIIJJIZ = 0;
        ItemMobParam itemMobParamLJII5 = LJII();
        if (itemMobParamLJII5 != null) {
            str3 = itemMobParamLJII5.LJIILJJIL;
        } else {
            str3 = null;
        }
        videoPlayFinishMobEvent.LJLJJLL = str3;
        ItemMobParam itemMobParamLJII6 = LJII();
        if (itemMobParamLJII6 != null && (function12 = itemMobParamLJII6.LJJIFFI) != null) {
            strInvoke = function12.invoke(LJFF());
        } else {
            strInvoke = null;
        }
        videoPlayFinishMobEvent.LJJIJIIJIL = strInvoke;
        ItemMobParam itemMobParamLJII7 = LJII();
        if (itemMobParamLJII7 != null) {
            str4 = itemMobParamLJII7.LJIIL;
        } else {
            str4 = null;
        }
        videoPlayFinishMobEvent.LJJIL = str4;
        ItemMobParam itemMobParamLJII8 = LJII();
        if (itemMobParamLJII8 != null && (function1 = itemMobParamLJII8.LJIL) != null) {
            strInvoke2 = function1.invoke(LJFF());
        } else {
            strInvoke2 = null;
        }
        videoPlayFinishMobEvent.LJJIIZI = strInvoke2;
        SearchVideoDataProvider searchVideoDataProvider = this.a;
        if (searchVideoDataProvider != null) {
            num = searchVideoDataProvider.B;
        } else {
            num = null;
        }
        videoPlayFinishMobEvent.LLD = String.valueOf(num);
        ItemMobParam itemMobParamLJII9 = LJII();
        if (itemMobParamLJII9 != null) {
            str5 = itemMobParamLJII9.LJJ;
        } else {
            str5 = null;
        }
        videoPlayFinishMobEvent.LJJIJIIJI = str5;
        ItemMobParam itemMobParamLJII10 = LJII();
        if (itemMobParamLJII10 != null) {
            str6 = itemMobParamLJII10.LJFF;
        } else {
            str6 = null;
        }
        videoPlayFinishMobEvent.LJLJL = str6;
        ItemMobParam itemMobParamLJII11 = LJII();
        if (itemMobParamLJII11 == null || (mapEmptyMap = itemMobParamLJII11.LJJIIJZLJL) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        videoPlayFinishMobEvent.appendExtraParams(mapEmptyMap);
        videoPlayFinishMobEvent.appendExtraParams(C0YR2.LIZLLL(LJFF(), "video_play_finsh", LJI()));
        SearchVideoDataProvider searchVideoDataProvider2 = this.a;
        if (searchVideoDataProvider2 != null) {
            map = searchVideoDataProvider2.u;
        } else {
            map = null;
        }
        videoPlayFinishMobEvent.LJIIIZ(map);
        Aweme awemeLJFF = LJFF();
        if (awemeLJFF != null && awemeLJFF.isAd() && C861680XkR.LIZ()) {
            videoPlayFinishMobEvent.LIZLLL("is_fullscreen", "0");
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LJFF());
            if (awemeRawAdLIZIZ != null) {
                creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
            } else {
                creativeIdStr = null;
            }
            videoPlayFinishMobEvent.LIZLLL("search_result_id", creativeIdStr);
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(LJFF());
            if (awemeRawAdLIZIZ2 != null) {
                logExtra = awemeRawAdLIZIZ2.getLogExtra();
            } else {
                logExtra = null;
            }
            videoPlayFinishMobEvent.LIZLLL("log_extra", logExtra);
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(LJFF());
            if (awemeRawAdLIZIZ3 != null) {
                creativeIdStr2 = awemeRawAdLIZIZ3.getCreativeIdStr();
            }
            videoPlayFinishMobEvent.LIZLLL("value", creativeIdStr2);
            videoPlayFinishMobEvent.LIZLLL("result_source", "ad");
        }
        ItemMobParam itemMobParamLJII12 = LJII();
        if (itemMobParamLJII12 != null && (map2 = itemMobParamLJII12.LJJLJ) != null && (setEntrySet = map2.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                videoPlayFinishMobEvent.LIZLLL((String) entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        Intrinsics.checkNotNull(videoPlayFinishMobEvent);
        LIZ(videoPlayFinishMobEvent);
        return videoPlayFinishMobEvent;
    }

    public VideoPlayMobEvent LIZJ() {
        Integer numValueOf;
        String str;
        String strLJI;
        String str2;
        String str3;
        String str4;
        String strInvoke;
        String str5;
        String strInvoke2;
        Integer num;
        String str6;
        Map<String, String> mapEmptyMap;
        Map<String, ? extends Object> map;
        long currentPosition;
        String string;
        PlayProgressStruct playProgressStruct;
        IPlayerManager iPlayerManager;
        Map<String, ? extends Object> map2;
        Set<Map.Entry<String, ? extends Object>> setEntrySet;
        String creativeIdStr;
        String logExtra;
        Function1<? super Aweme, String> function1;
        Function1<? super Aweme, String> function12;
        VideoPlayMobEvent videoPlayMobEvent = new VideoPlayMobEvent(LJII());
        ItemMobParam itemMobParamLJII = LJII();
        String creativeIdStr2 = null;
        if (itemMobParamLJII != null) {
            numValueOf = Integer.valueOf(itemMobParamLJII.LJIIZILJ);
        } else {
            numValueOf = null;
        }
        videoPlayMobEvent.LJJJJZI(numValueOf);
        ItemMobParam itemMobParamLJII2 = LJII();
        if (itemMobParamLJII2 != null) {
            str = itemMobParamLJII2.LJII;
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            strLJI = LJI();
        } else {
            ItemMobParam itemMobParamLJII3 = LJII();
            if (itemMobParamLJII3 != null) {
                strLJI = itemMobParamLJII3.LJII;
            } else {
                strLJI = null;
            }
            Intrinsics.checkNotNull(strLJI);
        }
        videoPlayMobEvent.LIZJ = strLJI;
        ItemMobParam itemMobParamLJII4 = LJII();
        if (itemMobParamLJII4 != null) {
            str2 = itemMobParamLJII4.LJIJJ;
        } else {
            str2 = null;
        }
        videoPlayMobEvent.LJJLIIIJJIZ = str2;
        videoPlayMobEvent.LJJJJJ(LJFF());
        ItemMobParam itemMobParamLJII5 = LJII();
        if (itemMobParamLJII5 != null) {
            str3 = itemMobParamLJII5.LJFF;
        } else {
            str3 = null;
        }
        videoPlayMobEvent.LJJLIIIJLLLLLLLZ = str3;
        videoPlayMobEvent.LJJLIIJ = 0;
        ItemMobParam itemMobParamLJII6 = LJII();
        if (itemMobParamLJII6 != null) {
            str4 = itemMobParamLJII6.LJIILJJIL;
        } else {
            str4 = null;
        }
        videoPlayMobEvent.LJJIJL = str4;
        ItemMobParam itemMobParamLJII7 = LJII();
        if (itemMobParamLJII7 != null && (function12 = itemMobParamLJII7.LJJIFFI) != null) {
            strInvoke = function12.invoke(LJFF());
        } else {
            strInvoke = null;
        }
        videoPlayMobEvent.LJJIJIIJIL = strInvoke;
        ItemMobParam itemMobParamLJII8 = LJII();
        if (itemMobParamLJII8 != null) {
            str5 = itemMobParamLJII8.LJIIL;
        } else {
            str5 = null;
        }
        videoPlayMobEvent.LJJIL = str5;
        ItemMobParam itemMobParamLJII9 = LJII();
        if (itemMobParamLJII9 != null && (function1 = itemMobParamLJII9.LJIL) != null) {
            strInvoke2 = function1.invoke(LJFF());
        } else {
            strInvoke2 = null;
        }
        videoPlayMobEvent.LJJIIZI = strInvoke2;
        SearchVideoDataProvider searchVideoDataProvider = this.a;
        if (searchVideoDataProvider != null) {
            num = searchVideoDataProvider.B;
        } else {
            num = null;
        }
        videoPlayMobEvent.LLJI = String.valueOf(num);
        ItemMobParam itemMobParamLJII10 = LJII();
        if (itemMobParamLJII10 != null) {
            str6 = itemMobParamLJII10.LJJ;
        } else {
            str6 = null;
        }
        videoPlayMobEvent.LJJIJIIJI = str6;
        ItemMobParam itemMobParamLJII11 = LJII();
        if (itemMobParamLJII11 == null || (mapEmptyMap = itemMobParamLJII11.LJJIIJZLJL) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        videoPlayMobEvent.appendExtraParams(mapEmptyMap);
        videoPlayMobEvent.appendExtraParams(C0YR2.LIZLLL(LJFF(), "video_play", LJI()));
        SearchVideoDataProvider searchVideoDataProvider2 = this.a;
        if (searchVideoDataProvider2 != null) {
            map = searchVideoDataProvider2.u;
        } else {
            map = null;
        }
        videoPlayMobEvent.LJIIIZ(map);
        Aweme awemeLJFF = LJFF();
        if (awemeLJFF != null && awemeLJFF.isAd() && C861680XkR.LIZ()) {
            videoPlayMobEvent.LIZLLL("is_fullscreen", "0");
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LJFF());
            if (awemeRawAdLIZIZ != null) {
                creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
            } else {
                creativeIdStr = null;
            }
            videoPlayMobEvent.LIZLLL("search_result_id", creativeIdStr);
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(LJFF());
            if (awemeRawAdLIZIZ2 != null) {
                logExtra = awemeRawAdLIZIZ2.getLogExtra();
            } else {
                logExtra = null;
            }
            videoPlayMobEvent.LIZLLL("log_extra", logExtra);
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(LJFF());
            if (awemeRawAdLIZIZ3 != null) {
                creativeIdStr2 = awemeRawAdLIZIZ3.getCreativeIdStr();
            }
            videoPlayMobEvent.LIZLLL("value", creativeIdStr2);
            videoPlayMobEvent.LIZLLL("result_source", "ad");
        }
        ItemMobParam itemMobParamLJII12 = LJII();
        if (itemMobParamLJII12 != null && (map2 = itemMobParamLJII12.LJJLJ) != null && (setEntrySet = map2.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                videoPlayMobEvent.LIZLLL((String) entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        if (ContinuePlayTimeMobExp.LIZ()) {
            SearchVideoDataProvider searchVideoDataProvider3 = this.a;
            if (searchVideoDataProvider3 != null && (iPlayerManager = searchVideoDataProvider3.r) != null) {
                currentPosition = iPlayerManager.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            videoPlayMobEvent.LIZLLL("start_moment", String.valueOf(currentPosition));
            Aweme awemeLJFF2 = LJFF();
            if (awemeLJFF2 == null || (playProgressStruct = awemeLJFF2.playProgress) == null || (string = Long.valueOf(playProgressStruct.playProgress).toString()) == null) {
                string = "";
            }
            videoPlayMobEvent.LIZLLL("server_progress_moment", string);
        }
        Intrinsics.checkNotNull(videoPlayMobEvent);
        LIZ(videoPlayMobEvent);
        return videoPlayMobEvent;
    }

    public void LJIILIIL(long j) {
        LJ(j).post();
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPausePlay(String str) {
        L5(false);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepare(String str) {
        LJIIJ().onPlayPrepare(str);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        LJIILJJIL(false);
    }

    @Override // X.C0Y3F, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    @Override // X.C0Y3F, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    public final void LJIILJJIL(boolean z) {
        SearchVideoDataProvider searchVideoDataProvider;
        p pVarLIZJ;
        if (z && (searchVideoDataProvider = this.a) != null && (pVarLIZJ = searchVideoDataProvider.LIZJ()) != null) {
            pVarLIZJ.LIZLLL = -1L;
        }
        SearchVideoDataProvider searchVideoDataProvider2 = this.a;
        if (searchVideoDataProvider2 != null) {
            searchVideoDataProvider2.D = -1L;
            p pVarLIZJ2 = searchVideoDataProvider2.LIZJ();
            if (pVarLIZJ2 != null) {
                pVarLIZJ2.LJII();
            }
        }
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayCompletedFirstTime(String str) {
        LJIIL();
        C16EO.LJJIFFI(LJFF());
        EventBusWrapper.post(new C868640Xvf());
    }

    public SearchVideoMob(SearchVideoDataProvider searchVideoDataProvider) {
        this.a = searchVideoDataProvider;
        ItemMobParam itemMobParamLJII = LJII();
        if (itemMobParamLJII != null) {
            itemMobParamLJII.LJIL = new ALambdaS905S0100000_21(this, 181);
            itemMobParamLJII.LJIIJJI(AFLambdaS353S0000000_1.get$arr$(383));
        }
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(LivePhotoEditExperiments.DEFAULT));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 932));
    }

    public void LJIIJJI(boolean z) {
        p pVarLIZJ;
        Aweme awemeLJFF;
        SearchVideoDataProvider searchVideoDataProvider = this.a;
        if (searchVideoDataProvider != null && (pVarLIZJ = searchVideoDataProvider.LIZJ()) != null && !pVarLIZJ.LJ) {
            pVarLIZJ.LJ = true;
            if (LJFF() != null) {
                if (!z && (awemeLJFF = LJFF()) != null && awemeLJFF.getAwemeType() == 132) {
                    return;
                }
                LIZJ().post();
            }
        }
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        String id;
        p pVarLIZJ;
        if (playerFirstFrameEvent != null) {
            id = playerFirstFrameEvent.getId();
        } else {
            id = null;
        }
        SearchVideoDataProvider searchVideoDataProvider = this.a;
        if (searchVideoDataProvider != null && (pVarLIZJ = searchVideoDataProvider.LIZJ()) != null) {
            pVarLIZJ.LJ = false;
        }
        LJIIJJI(false);
        LJIILJJIL(true);
        C0YC6.LIZ();
        LJIIJ().onRenderFirstFrame(id, playerFirstFrameEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0042  */
    @Override // X.InterfaceC872100Y2z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void L5(boolean r9) {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider r0 = r8.a
            if (r0 == 0) goto L49
            com.ss.android.ugc.aweme.flowfeed.utils.p r1 = r0.LIZJ()
        L8:
            r4 = -1
            if (r1 == 0) goto L42
            long r6 = r1.LIZLLL
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 <= 0) goto L42
        L12:
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 <= 0) goto L41
            long r2 = java.lang.System.currentTimeMillis()
            long r2 = r2 - r6
            if (r1 == 0) goto L1f
            r1.LIZLLL = r4
        L1f:
            com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider r0 = r8.a
            if (r0 == 0) goto L25
            r0.D = r4
        L25:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.LJFF()
            if (r0 == 0) goto L41
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 < 0) goto L41
            if (r9 != 0) goto L4b
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.LJFF()
            if (r0 == 0) goto L4b
            int r1 = r0.getAwemeType()
            r0 = 132(0x84, float:1.85E-43)
            if (r1 != r0) goto L4b
        L41:
            return
        L42:
            com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider r0 = r8.a
            if (r0 == 0) goto L41
            long r6 = r0.D
            goto L12
        L49:
            r1 = 0
            goto L8
        L4b:
            r8.LJIILIIL(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob.L5(boolean):void");
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderReady(PlayerEvent playerEvent) {
        Long lValueOf;
        String str = null;
        int awemeType = 0;
        if (LJFF() != null) {
            Object[] objArr = new Object[2];
            Aweme awemeLJFF = LJFF();
            Intrinsics.checkNotNull(awemeLJFF);
            objArr[0] = awemeLJFF.getAid();
            if (playerEvent != null) {
                lValueOf = Long.valueOf(playerEvent.LIZJ);
            } else {
                lValueOf = null;
            }
            objArr[1] = lValueOf;
            Intrinsics.checkNotNullExpressionValue(String.format("onRenderReady: preload, sourceId=%s, duration=%d", Arrays.copyOf(objArr, 2)), "format(...)");
        }
        if (playerEvent != null) {
            str = playerEvent.LIZ;
        }
        Aweme awemeLJFF2 = LJFF();
        if (awemeLJFF2 != null) {
            awemeType = awemeLJFF2.getAwemeType();
        }
        C2266291DgO.LIZIZ(str, 9, awemeType, LJFF());
        EventBusWrapper.post(new C0Y16(LJFF()));
    }

    public final void LIZ(AbstractC20793016Ib abstractC20793016Ib) {
        C0Y4L c0y4l;
        Map<String, Object> mapLIZ;
        String string;
        Aweme awemeLJFF;
        DcmInfo dcmInfo;
        ItemMobParam itemMobParam;
        String str;
        DcmInfo dcmInfo2;
        SearchVideoDataProvider searchVideoDataProvider = this.a;
        if (searchVideoDataProvider != null && (itemMobParam = searchVideoDataProvider.x) != null && (str = itemMobParam.LJIILIIL) != null) {
            abstractC20793016Ib.LJI("search_params", str);
            Aweme awemeLJFF2 = LJFF();
            if (awemeLJFF2 != null) {
                dcmInfo2 = awemeLJFF2.getDcmInfo();
            } else {
                dcmInfo2 = null;
            }
            EventTrackingUtils.mergeSearchParamsFromDcm(abstractC20793016Ib, dcmInfo2, Boolean.TRUE);
        }
        if (!((HashMap) abstractC20793016Ib.LJIILIIL).containsKey("search_params") && (awemeLJFF = LJFF()) != null && awemeLJFF.getDcmInfo() != null) {
            Aweme awemeLJFF3 = LJFF();
            if (awemeLJFF3 != null) {
                dcmInfo = awemeLJFF3.getDcmInfo();
            } else {
                dcmInfo = null;
            }
            EventTrackingUtils.mergeSearchParamsFromDcm(abstractC20793016Ib, dcmInfo, Boolean.TRUE);
        }
        SearchVideoDataProvider searchVideoDataProvider2 = this.a;
        if (searchVideoDataProvider2 != null && (c0y4l = searchVideoDataProvider2.H) != null && (mapLIZ = c0y4l.LIZ()) != null) {
            for (Map.Entry<String, Object> entry : mapLIZ.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    string = value.toString();
                } else {
                    string = null;
                }
                abstractC20793016Ib.LIZLLL(key, string);
            }
        }
    }

    public VideoPlayTimeMobEvent LJ(long j) {
        ShortAnswer shortAnswer;
        Integer numValueOf;
        String str;
        String strLJI;
        String str2;
        String str3;
        String strInvoke;
        String str4;
        String strInvoke2;
        Integer num;
        String str5;
        String str6;
        Map<String, String> mapEmptyMap;
        Map<String, ? extends Object> map;
        String str7;
        String answerText;
        int i;
        int i2;
        int i3;
        Integer numValueOf2;
        SearchVideoDataProvider searchVideoDataProvider;
        IPlayerManager iPlayerManager;
        Map<String, ? extends Object> map2;
        Set<Map.Entry<String, ? extends Object>> setEntrySet;
        String creativeIdStr;
        String logExtra;
        VideoAbstract videoAbstract;
        String contentText;
        Function1<? super Aweme, String> function1;
        Function1<? super Aweme, String> function12;
        VideoAbstract videoAbstract2;
        Aweme awemeLJFF = LJFF();
        String creativeIdStr2 = null;
        if (awemeLJFF != null && (videoAbstract2 = awemeLJFF.videoAbstract) != null) {
            shortAnswer = videoAbstract2.getShortAnswer();
        } else {
            shortAnswer = null;
        }
        VideoPlayTimeMobEvent videoPlayTimeMobEvent = new VideoPlayTimeMobEvent(LJII());
        ItemMobParam itemMobParamLJII = LJII();
        if (itemMobParamLJII != null) {
            numValueOf = Integer.valueOf(itemMobParamLJII.LJIIZILJ);
        } else {
            numValueOf = null;
        }
        videoPlayTimeMobEvent.LLIIJLIL(numValueOf);
        ItemMobParam itemMobParamLJII2 = LJII();
        if (itemMobParamLJII2 != null) {
            str = itemMobParamLJII2.LJII;
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            strLJI = LJI();
        } else {
            ItemMobParam itemMobParamLJII3 = LJII();
            if (itemMobParamLJII3 != null) {
                strLJI = itemMobParamLJII3.LJII;
            } else {
                strLJI = null;
            }
            Intrinsics.checkNotNull(strLJI);
        }
        videoPlayTimeMobEvent.LIZJ = strLJI;
        ItemMobParam itemMobParamLJII4 = LJII();
        if (itemMobParamLJII4 != null) {
            str2 = itemMobParamLJII4.LJIJJ;
        } else {
            str2 = null;
        }
        videoPlayTimeMobEvent.LJJLIIJ = str2;
        videoPlayTimeMobEvent.LJJJJL(LJFF());
        videoPlayTimeMobEvent.LJJJLIIL = j;
        videoPlayTimeMobEvent.LJJL = 0;
        ItemMobParam itemMobParamLJII5 = LJII();
        if (itemMobParamLJII5 != null) {
            str3 = itemMobParamLJII5.LJIILJJIL;
        } else {
            str3 = null;
        }
        videoPlayTimeMobEvent.LLIIL = str3;
        ItemMobParam itemMobParamLJII6 = LJII();
        if (itemMobParamLJII6 != null && (function12 = itemMobParamLJII6.LJJIFFI) != null) {
            strInvoke = function12.invoke(LJFF());
        } else {
            strInvoke = null;
        }
        videoPlayTimeMobEvent.LJJIJIIJIL = strInvoke;
        ItemMobParam itemMobParamLJII7 = LJII();
        if (itemMobParamLJII7 != null) {
            str4 = itemMobParamLJII7.LJIIL;
        } else {
            str4 = null;
        }
        videoPlayTimeMobEvent.LJJIL = str4;
        ItemMobParam itemMobParamLJII8 = LJII();
        if (itemMobParamLJII8 != null && (function1 = itemMobParamLJII8.LJIL) != null) {
            strInvoke2 = function1.invoke(LJFF());
        } else {
            strInvoke2 = null;
        }
        videoPlayTimeMobEvent.LJJIIZI = strInvoke2;
        SearchVideoDataProvider searchVideoDataProvider2 = this.a;
        if (searchVideoDataProvider2 != null) {
            num = searchVideoDataProvider2.B;
        } else {
            num = null;
        }
        videoPlayTimeMobEvent.LLILLJJLI = String.valueOf(num);
        ItemMobParam itemMobParamLJII9 = LJII();
        if (itemMobParamLJII9 != null) {
            str5 = itemMobParamLJII9.LJJ;
        } else {
            str5 = null;
        }
        videoPlayTimeMobEvent.LJJIJIIJI = str5;
        ItemMobParam itemMobParamLJII10 = LJII();
        if (itemMobParamLJII10 != null) {
            str6 = itemMobParamLJII10.LJFF;
        } else {
            str6 = null;
        }
        videoPlayTimeMobEvent.LJLL = str6;
        ItemMobParam itemMobParamLJII11 = LJII();
        if (itemMobParamLJII11 == null || (mapEmptyMap = itemMobParamLJII11.LJJIIJZLJL) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        videoPlayTimeMobEvent.appendExtraParams(mapEmptyMap);
        videoPlayTimeMobEvent.appendExtraParams(C0YR2.LIZLLL(LJFF(), "play_time", LJI()));
        SearchVideoDataProvider searchVideoDataProvider3 = this.a;
        if (searchVideoDataProvider3 != null) {
            map = searchVideoDataProvider3.u;
        } else {
            map = null;
        }
        videoPlayTimeMobEvent.LJIIIZ(map);
        if (C0W41.LIZ(LJFF())) {
            str7 = ProfileManager.VERSION;
        } else {
            str7 = null;
        }
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        videoPlayTimeMobEvent.LJ("has_abstract", str7, c8398039t);
        if (shortAnswer != null) {
            answerText = shortAnswer.getAnswerText();
        } else {
            answerText = null;
        }
        if (answerText != null && answerText.length() != 0) {
            i = 0;
        } else {
            i = 1;
        }
        videoPlayTimeMobEvent.LJ("has_summary_answer", String.valueOf(i ^ 1), c8398039t);
        if (shortAnswer != null && (contentText = shortAnswer.getContentText()) != null && contentText.length() != 0) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        videoPlayTimeMobEvent.LJ("has_topic_sentence", String.valueOf(i2 ^ 1), c8398039t);
        if (shortAnswer == null) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        videoPlayTimeMobEvent.LJ("is_search_selected", String.valueOf(i3), c8398039t);
        Aweme awemeLJFF2 = LJFF();
        if (awemeLJFF2 != null && (videoAbstract = awemeLJFF2.videoAbstract) != null) {
            numValueOf2 = Integer.valueOf(videoAbstract.getSectionsType());
        } else {
            numValueOf2 = null;
        }
        videoPlayTimeMobEvent.LJ("has_part", String.valueOf(numValueOf2), c8398039t);
        Aweme awemeLJFF3 = LJFF();
        if (awemeLJFF3 != null && awemeLJFF3.isAd() && C861680XkR.LIZ()) {
            videoPlayTimeMobEvent.LIZLLL("is_fullscreen", "0");
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LJFF());
            if (awemeRawAdLIZIZ != null) {
                creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
            } else {
                creativeIdStr = null;
            }
            videoPlayTimeMobEvent.LIZLLL("search_result_id", creativeIdStr);
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(LJFF());
            if (awemeRawAdLIZIZ2 != null) {
                logExtra = awemeRawAdLIZIZ2.getLogExtra();
            } else {
                logExtra = null;
            }
            videoPlayTimeMobEvent.LIZLLL("log_extra", logExtra);
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(LJFF());
            if (awemeRawAdLIZIZ3 != null) {
                creativeIdStr2 = awemeRawAdLIZIZ3.getCreativeIdStr();
            }
            videoPlayTimeMobEvent.LIZLLL("value", creativeIdStr2);
            videoPlayTimeMobEvent.LIZLLL("result_source", "ad");
        }
        ItemMobParam itemMobParamLJII12 = LJII();
        if (itemMobParamLJII12 != null && (map2 = itemMobParamLJII12.LJJLJ) != null && (setEntrySet = map2.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                videoPlayTimeMobEvent.LIZLLL((String) entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        if (ContinuePlayTimeMobExp.LIZ() && (searchVideoDataProvider = this.a) != null && (iPlayerManager = searchVideoDataProvider.r) != null) {
            long currentPosition = iPlayerManager.getCurrentPosition();
            if (currentPosition > 0) {
                videoPlayTimeMobEvent.LIZLLL("end_moment", String.valueOf(currentPosition));
            }
        }
        Intrinsics.checkNotNull(videoPlayTimeMobEvent);
        LIZ(videoPlayTimeMobEvent);
        return videoPlayTimeMobEvent;
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z) {
        LJIIJ().onBuffering(str, z);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(String str, boolean z) {
        LJIIJ().onDecoderBuffering(str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(String str, MediaError mediaError) {
        LJIIJ().onPlayFailed(str, mediaError);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str, JSONObject jSONObject) {
        LJIIJ().onPlayStop(str, jSONObject);
    }

    @Override // X.InterfaceC872100Y2z, X.C0Y3F, X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
        C0Y30.onPlayerInternalEvent(this, str, i, jSONObject);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(String str, long j, long j2) {
        C1693360u3f.LJIIJ(LJI(), LJFF(), null, j);
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
        onSurfaceAvailable(i, i2);
    }
}
