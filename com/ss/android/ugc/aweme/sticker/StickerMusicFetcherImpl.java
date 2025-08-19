package com.ss.android.ugc.aweme.sticker;

import X.C0RQX;
import X.C1AOH;
import X.C1DR4;
import X.C2268221DjV;
import X.C432510Gqs;
import X.C699860RQn;
import X.InterfaceC1347030l34;
import X.InterfaceC1357870lKY;
import X.InterfaceC2259851DQm;
import X.InterfaceC722480SFn;
import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.musicStream.EffectMusicUseStreamDownload;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.StickerMusicFetcherImpl;
import com.ss.android.ugc.aweme.tools.music.MusicExternalServiceImpl;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS0S2020100_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class StickerMusicFetcherImpl implements InterfaceC1357870lKY {
    public static final StickerMusicFetcherImpl LIZ = new StickerMusicFetcherImpl();
    public static String LIZIZ;
    public static String LIZJ;
    public static String LIZLLL;

    public static String LIZLLL() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        String str = LIZJ;
        String str2 = "default_null";
        if (str == null) {
            str = "default_null";
        }
        jSONObject2.put("creation_id", str);
        String str3 = LIZLLL;
        if (str3 != null) {
            str2 = str3;
        }
        jSONObject2.put("shoot_way", str2);
        jSONObject.put("recommend_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0RQN] */
    public static void LIZJ(final MusicModel musicModel) {
        final boolean zLIZ = EffectMusicUseStreamDownload.LIZ();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (zLIZ) {
            C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
            ToolsLogUtil.i(c432510Gqs, "=== MusicStreamDownload: === StickerMusicFetcherImpl.downloadMusic : start stream download ===");
            InterfaceC2259851DQm interfaceC2259851DQmLJ = MusicExternalServiceImpl.LJIIJJI().LJ();
            if (interfaceC2259851DQmLJ != null) {
                UrlModel url = musicModel.getUrl();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(StickerMusicFetcherImpl.class.getSimpleName());
                sb.append(":downloadMusic");
                interfaceC2259851DQmLJ.LIZJ(url, StringBuilderCache.release(sb), new InterfaceC722480SFn() { // from class: X.0RQO
                    @Override // X.InterfaceC722480SFn
                    public final void onStart() {
                    }

                    @Override // X.InterfaceC722480SFn
                    public final void onFinish(String str) {
                        String musicId = musicModel.getMusicId();
                        Intrinsics.checkNotNullExpressionValue(musicId, "getMusicId(...)");
                        StickerMusicFetcherImpl.LJ(System.currentTimeMillis() - jCurrentTimeMillis, musicId, String.valueOf(str), zLIZ, true);
                    }

                    @Override // X.InterfaceC722480SFn
                    public final void LIZ(String str) {
                        C1G59.LIZLLL(C1DWT.LIZIZ, "RecommendMusicPreloadHelper", "music file stream download success");
                        booleanRef.element = true;
                        String musicId = musicModel.getMusicId();
                        Intrinsics.checkNotNullExpressionValue(musicId, "getMusicId(...)");
                        StickerMusicFetcherImpl.LJI(System.currentTimeMillis() - jCurrentTimeMillis, musicId, String.valueOf(str), zLIZ, true);
                    }

                    @Override // X.InterfaceC722480SFn
                    public final void onError(String str, String str2) {
                        boolean z = booleanRef.element;
                        String musicId = musicModel.getMusicId();
                        Intrinsics.checkNotNullExpressionValue(musicId, "getMusicId(...)");
                        StickerMusicFetcherImpl.LJFF(System.currentTimeMillis() - jCurrentTimeMillis, musicId, String.valueOf(str), z, zLIZ);
                    }
                });
            }
            ToolsLogUtil.i(c432510Gqs, "=== MusicStreamDownload: === StickerMusicFetcherImpl.downloadMusic : end stream download ===");
            return;
        }
        C432510Gqs c432510Gqs2 = C432510Gqs.LIZIZ;
        ToolsLogUtil.i(c432510Gqs2, "=== MusicStreamDownload: === StickerMusicFetcherImpl.downloadMusic : start normal download ===");
        C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        c1aohLJLJLLL.LJJJZ(applicationLIZIZ, musicModel, new C1DR4() { // from class: X.0RQN
            @Override // X.C1DR4
            public final void onProgress(int i) {
            }

            @Override // X.C1DR4
            public final void onStart() {
                C1G59.LIZLLL(C1DWT.LIZIZ, "RecommendMusicPreloadHelper", "music file download start");
            }

            @Override // X.C1DR4
            public final void LIZ(String musicFile, MusicWaveBean musicWaveBean) {
                Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                C1G59.LIZLLL(C1DWT.LIZIZ, "RecommendMusicPreloadHelper", "music file download success");
                String musicId = musicModel.getMusicId();
                Intrinsics.checkNotNullExpressionValue(musicId, "getMusicId(...)");
                UrlModel url2 = musicModel.getUrl();
                Intrinsics.checkNotNullExpressionValue(url2, "getUrl(...)");
                StickerMusicFetcherImpl.LJ(System.currentTimeMillis() - jCurrentTimeMillis, musicId, String.valueOf(C414940G8r.LIZ(url2)), zLIZ, true);
            }

            @Override // X.C1DR4
            public final void LIZIZ(Integer num, String str) {
                boolean z = booleanRef.element;
                String musicId = musicModel.getMusicId();
                Intrinsics.checkNotNullExpressionValue(musicId, "getMusicId(...)");
                UrlModel url2 = musicModel.getUrl();
                Intrinsics.checkNotNullExpressionValue(url2, "getUrl(...)");
                StickerMusicFetcherImpl.LJFF(System.currentTimeMillis() - jCurrentTimeMillis, musicId, String.valueOf(C414940G8r.LIZ(url2)), z, zLIZ);
            }
        });
        ToolsLogUtil.i(c432510Gqs2, "=== MusicStreamDownload: === StickerMusicFetcherImpl.downloadMusic : end normal download ===");
    }

    @Override // X.InterfaceC1357870lKY
    public final void LIZ(Effect effect) {
        String str;
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (!C699860RQn.LJIL(effect) && !C0RQX.LJJIIJZLJL(effect) && !C699860RQn.LJIIJJI(effect)) {
            List<String> music = effect.getMusic();
            if (music != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) music)) != null) {
                C2268221DjV.LIZ().LJIILLIIL().getMusicService().preloadRecommendWithSoftBind(effect.getEffectId(), effect.getResourceId(), LIZJ, LIZLLL(), str, AFLambdaS371S0000000_16.get$arr$(350));
            } else {
                C2268221DjV.LIZ().LJIILLIIL().getMusicService().preloadRecommendInfo(LIZIZ, effect.getEffectId(), effect.getResourceId(), LIZJ, LIZLLL(), AFLambdaS371S0000000_16.get$arr$(351));
            }
        }
    }

    public static void LJ(long j, String str, String str2, boolean z, boolean z2) {
        CreativeMonitorExperiment.LJII("music_panel_download_music_prop_page", new ALambdaS0S2020100_16(str, str2, z, j, z2, 0));
    }

    public static void LJFF(long j, String str, String str2, boolean z, boolean z2) {
        if (z) {
            LJ(System.currentTimeMillis() - j, str, str2, z2, false);
        } else {
            LJI(System.currentTimeMillis() - j, str, str2, z2, false);
        }
    }

    public static void LJI(long j, String str, String str2, boolean z, boolean z2) {
        CreativeMonitorExperiment.LJII("music_panel_download_music_prop_page_stream", new ALambdaS0S2020100_16(str, str2, z, j, z2, 1));
    }

    @Override // X.InterfaceC1357870lKY
    public final void LIZIZ(final String musicId, final Function0 onError, final Function1 onProgress, final Function2 onSuccess, final boolean z) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(onProgress, "onProgress");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        C2268221DjV.LIZ().LJLJLLL().LJIIIIZZ(musicId, new InterfaceC1347030l34() { // from class: X.0RQQ
            @Override // X.InterfaceC1347030l34
            public final void LIZ(Exception exc) {
                onError.invoke();
            }

            /* JADX WARN: Removed duplicated region for block: B:28:0x0071  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x0085  */
            @Override // X.InterfaceC1347030l34
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(final com.ss.android.ugc.aweme.shortvideo.AVMusic r23) {
                /*
                    Method dump skipped, instructions count: 292
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0RQQ.LIZIZ(com.ss.android.ugc.aweme.shortvideo.AVMusic):void");
            }
        }, null);
    }
}
