package com.ss.android.ugc.aweme.longvideoplus.ad;

import X.AnonymousClass1450;
import X.AnonymousClass1451;
import X.AnonymousClass1456;
import X.AnonymousClass1458;
import X.C0UML;
import X.C1114080ezL;
import X.C1684140ton;
import X.C1693090u3E;
import X.C1695730u7U;
import X.C19899512mk;
import X.C20111113fm;
import X.C202490144v;
import X.C202491144w;
import X.C928510aA2;
import X.InterfaceC1684460tpJ;
import X.RunnableC606902Ie;
import Y.AConsumerS127S0100000_40;
import android.content.Context;
import android.text.TextUtils;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.utils.LiveBlurProcessor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.exp.CopyRightLVideoMidAdsExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService;
import com.ss.android.ugc.aweme.longvideoplus.ad.api.MLVideoMidAdsApi;
import com.ss.android.ugc.aweme.longvideoplus.ad.api.MLVideoMidAdsRequestApi;
import com.ss.android.ugc.aweme.longvideoplus.ad.api.MLVideoMidAdsResponse;
import com.ss.android.ugc.aweme.longvideoplus.ad.common.AdPlayState;
import com.ss.android.ugc.aweme.longvideoplus.ad.common.InterstitialAdFreeScene;
import com.ss.android.ugc.aweme.longvideoplus.ad.common.PlayerIntegratedState;
import com.ss.android.ugc.aweme.longvideoplus.ad.common.ReleaseAdPlayerReason;
import com.ss.android.ugc.aweme.longvideoplus.settings.MLVideoMidAdsSetting;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.ugc.aweme.EpisodeHighlight;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.VideoInsertionAdConfig;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS17S1110000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes36.dex */
public final class MLVideoMidAdServiceImpl implements IMLVideoMidAdService {
    public static volatile MLVideoMidAdServiceImpl LIZJ;
    public InterstitialAdFreeScene LIZ = InterstitialAdFreeScene.NONE;
    public final ConcurrentHashMap<String, InterfaceC1684460tpJ> LIZIZ = new ConcurrentHashMap<>();

    public static MLVideoMidAdServiceImpl LJJI() {
        if (LIZJ == null) {
            synchronized (MLVideoMidAdServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new MLVideoMidAdServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final boolean LJFF() {
        if (!CopyRightLVideoMidAdsExperiment.LIZ() || this.LIZ == InterstitialAdFreeScene.NONE) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final String LJIIZILJ() {
        if (!CopyRightLVideoMidAdsExperiment.LIZ()) {
            String lowerCase = "NONE".toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase;
        }
        String lowerCase2 = this.LIZ.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return lowerCase2;
    }

    public static Float LJJIFFI(Aweme aweme) {
        Video video = aweme.getVideo();
        if (video != null) {
            Integer numValueOf = Integer.valueOf(video.getWidth());
            if (numValueOf.intValue() > 0) {
                int iIntValue = numValueOf.intValue();
                Video video2 = aweme.getVideo();
                if (video2 != null) {
                    if (Integer.valueOf(video2.getHeight()).intValue() > 0) {
                        return Float.valueOf(iIntValue / r1.intValue());
                    }
                }
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final void LJJ(String source) {
        InterstitialAdFreeScene interstitialAdFreeSceneLIZ;
        InterstitialAdFreeScene interstitialAdFreeScene;
        Intrinsics.checkNotNullParameter(source, "source");
        if (!CopyRightLVideoMidAdsExperiment.LIZ() || (interstitialAdFreeSceneLIZ = C0UML.LIZ(source)) == (interstitialAdFreeScene = InterstitialAdFreeScene.NONE)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exitInterstitialAdFreeScene, source: ");
        sb.append(interstitialAdFreeSceneLIZ.name());
        ALog.i("MLVideoMidAdServiceImpl", StringBuilderCache.release(sb));
        this.LIZ = interstitialAdFreeScene;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final InterfaceC1684460tpJ LIZLLL(final AnonymousClass1450 midAdParam, boolean z) {
        Intrinsics.checkNotNullParameter(midAdParam, "midAdParam");
        if (!z) {
            return new AnonymousClass1458(midAdParam);
        }
        return new C202491144w(midAdParam) { // from class: X.144v
            public final AnonymousClass1450 LJIILJJIL;

            @Override // X.C202491144w
            public final String LJIJ() {
                return this.LJIILJJIL.LIZLLL;
            }

            @Override // X.C202491144w
            public final boolean LJIJJ() {
                FragmentActivity fragmentActivity = this.LJIILJJIL.LIZJ;
                if (fragmentActivity != null && fragmentActivity.isFinishing()) {
                    return true;
                }
                FragmentActivity fragmentActivity2 = this.LJIILJJIL.LIZJ;
                if (fragmentActivity2 != null && fragmentActivity2.isDestroyed()) {
                    return true;
                }
                return false;
            }

            @Override // X.C202491144w, X.InterfaceC1684150too
            public final void onUnbind() {
                boolean z2;
                FragmentActivity fragmentActivity;
                FragmentActivity fragmentActivity2 = this.LJIILJJIL.LIZJ;
                if (fragmentActivity2 != null && fragmentActivity2.isFinishing()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 || ((fragmentActivity = this.LJIILJJIL.LIZJ) != null && fragmentActivity.isDestroyed())) {
                    C202489144u c202489144u = this.LJIIIIZZ;
                    c202489144u.getClass();
                    C202489144u c202489144u2 = new C202489144u(c202489144u.LIZ, c202489144u.LIZIZ, c202489144u.LIZJ, c202489144u.LIZLLL, c202489144u.LJ);
                    c202489144u2.LJFF = c202489144u.LJFF;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.putAll(c202489144u.LJI);
                    c202489144u2.LJI = linkedHashMap;
                    String enterFrom = this.LJIILJJIL.LJ;
                    Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                    c202489144u2.LJFF = enterFrom;
                    String previousPage = this.LJIILJJIL.LIZLLL;
                    Intrinsics.checkNotNullParameter(previousPage, "previousPage");
                    c202489144u2.LIZJ("onUnbind");
                } else {
                    this.LJIIIIZZ.LIZJ("onUnbind");
                }
                super.onUnbind();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(midAdParam);
                Intrinsics.checkNotNullParameter(midAdParam, "midAdParam");
                this.LJIILJJIL = midAdParam;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final void LJIIIIZZ(FragmentActivity fragmentActivity, InterfaceC1684460tpJ controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        if (fragmentActivity == null) {
            return;
        }
        this.LIZIZ.put(String.valueOf(fragmentActivity.hashCode()), controller);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final boolean LJIIJJI(Aweme aweme, String str) {
        if (CopyRightLVideoMidAdsExperiment.LIZ() && C1693090u3E.LJIIZILJ(aweme) && Intrinsics.areEqual(str, "homepage_hot")) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final void LJII(FragmentActivity fragmentActivity, Aweme aweme) {
        String aid;
        if (fragmentActivity != null && aweme != null && CopyRightLVideoMidAdsExperiment.LIZ()) {
            String aid2 = null;
            InterfaceC1684460tpJ interfaceC1684460tpJLIZJ = LIZJ(fragmentActivity, null, true);
            if (interfaceC1684460tpJLIZJ == null) {
                return;
            }
            Aweme awemeLJI = interfaceC1684460tpJLIZJ.LJI();
            if (awemeLJI != null) {
                aid = awemeLJI.getAid();
            } else {
                aid = null;
            }
            if (!TextUtils.isEmpty(aid)) {
                if (awemeLJI != null) {
                    aid2 = awemeLJI.getAid();
                }
                if (Intrinsics.areEqual(aid2, aweme.getAid())) {
                    interfaceC1684460tpJLIZJ.LIZJ(ReleaseAdPlayerReason.DISLIKE_AD);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final void LJIIL(FragmentActivity fragmentActivity, InterfaceC1684460tpJ controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        if (fragmentActivity != null && Intrinsics.areEqual(this.LIZIZ.get(String.valueOf(fragmentActivity.hashCode())), controller)) {
            this.LIZIZ.remove(String.valueOf(fragmentActivity.hashCode()));
        }
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final void LJIILJJIL(FragmentActivity fragmentActivity, String source) {
        InterstitialAdFreeScene interstitialAdFreeSceneLIZ;
        Intrinsics.checkNotNullParameter(source, "source");
        if (!CopyRightLVideoMidAdsExperiment.LIZ() || (interstitialAdFreeSceneLIZ = C0UML.LIZ(source)) == InterstitialAdFreeScene.NONE) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterInterstitialAdFreeScene, source: ");
        sb.append(interstitialAdFreeSceneLIZ.name());
        ALog.i("MLVideoMidAdServiceImpl", StringBuilderCache.release(sb));
        this.LIZ = interstitialAdFreeSceneLIZ;
        InterfaceC1684460tpJ interfaceC1684460tpJLIZJ = LIZJ(fragmentActivity, null, true);
        if (interfaceC1684460tpJLIZJ == null) {
            return;
        }
        interfaceC1684460tpJLIZJ.LIZJ(ReleaseAdPlayerReason.ENTER_INTERSTITIAL_AD_FREE_SCENE);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final boolean LJIILL(Aweme aweme, String str) {
        PlayerIntegratedState playerIntegratedState;
        String aid;
        if (LJIIJJI(aweme, str) && !LJFF()) {
            Set<String> set = AnonymousClass1451.LIZ;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            if (aweme != null && (aid = aweme.getAid()) != null) {
                str2 = aid;
            }
            AnonymousClass1456 anonymousClass1456LIZJ = AnonymousClass1451.LIZJ(str, str2);
            if (anonymousClass1456LIZJ != null) {
                playerIntegratedState = anonymousClass1456LIZJ.LIZIZ;
            } else {
                playerIntegratedState = null;
            }
            if (playerIntegratedState == PlayerIntegratedState.HAS_INTEGRATED_AD_PLAYING) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final void LJIJI(FragmentActivity fragmentActivity, Aweme aweme, String str) {
        C202491144w c202491144w;
        if (!LJIIJJI(aweme, str)) {
            return;
        }
        InterfaceC1684460tpJ interfaceC1684460tpJLIZJ = LIZJ(fragmentActivity, aweme, false);
        if ((interfaceC1684460tpJLIZJ instanceof C202490144v) && (c202491144w = (C202491144w) interfaceC1684460tpJLIZJ) != null && c202491144w.LJIIIZ()) {
            c202491144w.LJIL(AdPlayState.PLAY_BREAK);
        }
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final void LJIJJ(FragmentActivity fragmentActivity, Aweme aweme, String str) {
        InterfaceC1684460tpJ interfaceC1684460tpJLIZJ;
        if (LJIIJJI(aweme, str) && !LJFF() && (interfaceC1684460tpJLIZJ = LIZJ(fragmentActivity, aweme, false)) != null) {
            interfaceC1684460tpJLIZJ.LJII();
        }
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final long LJIJJLI(FragmentActivity fragmentActivity, Aweme aweme, String str) {
        InterfaceC1684460tpJ interfaceC1684460tpJLIZJ;
        if (LJIIJJI(aweme, str) && !LJFF() && (interfaceC1684460tpJLIZJ = LIZJ(fragmentActivity, aweme, false)) != null) {
            return interfaceC1684460tpJLIZJ.LJIIL();
        }
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final InterfaceC1684460tpJ LIZJ(FragmentActivity fragmentActivity, Aweme aweme, boolean z) {
        InterfaceC1684460tpJ interfaceC1684460tpJ;
        String aid;
        String aid2;
        if (fragmentActivity != null && (interfaceC1684460tpJ = this.LIZIZ.get(String.valueOf(fragmentActivity.hashCode()))) != null) {
            if (!z) {
                Aweme awemeLJIIIIZZ = interfaceC1684460tpJ.LJIIIIZZ();
                if (awemeLJIIIIZZ != null) {
                    aid = awemeLJIIIIZZ.getAid();
                } else {
                    aid = null;
                }
                if (aweme != null) {
                    aid2 = aweme.getAid();
                } else {
                    aid2 = null;
                }
                if (Intrinsics.areEqual(aid, aid2)) {
                }
            }
            return interfaceC1684460tpJ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final Aweme LJIIJ(FragmentActivity activity, Aweme aweme, String str) {
        InterfaceC1684460tpJ interfaceC1684460tpJLIZJ;
        Aweme awemeLJI;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (LJIIJJI(aweme, str) && !LJFF() && (interfaceC1684460tpJLIZJ = LIZJ(activity, aweme, false)) != null && interfaceC1684460tpJLIZJ.LJIIIZ() && (awemeLJI = interfaceC1684460tpJLIZJ.LJI()) != null) {
            return awemeLJI;
        }
        return aweme;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final Aweme LIZ(FragmentActivity fragmentActivity, Aweme aweme, String str) {
        String aid;
        String aid2;
        Aweme awemeLJIIIIZZ;
        if (CopyRightLVideoMidAdsExperiment.LIZ() && CommonAdUtilsKt.LJIIJJI(aweme) && fragmentActivity != null && Intrinsics.areEqual(str, "homepage_hot") && !LJFF()) {
            String aid3 = null;
            InterfaceC1684460tpJ interfaceC1684460tpJLIZJ = LIZJ(fragmentActivity, null, true);
            if (interfaceC1684460tpJLIZJ == null) {
                return aweme;
            }
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (!TextUtils.isEmpty(aid)) {
                Aweme awemeLJI = interfaceC1684460tpJLIZJ.LJI();
                if (awemeLJI != null) {
                    aid2 = awemeLJI.getAid();
                } else {
                    aid2 = null;
                }
                if (aweme != null) {
                    aid3 = aweme.getAid();
                }
                if (Intrinsics.areEqual(aid2, aid3) && (awemeLJIIIIZZ = interfaceC1684460tpJLIZJ.LJIIIIZZ()) != null) {
                    return awemeLJIIIIZZ;
                }
            }
        }
        return aweme;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final Pair<List<EpisodeHighlight>, Long> LIZIZ(Aweme aweme, long j, long j2) {
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        List<EpisodeHighlight> list;
        Video video;
        Object arrayList;
        List<Long> list2;
        Long l;
        if (aweme == null || (lVideoBriefStruct = aweme.lvideoBrief) == null || (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) == null || (list = episodeInfoStructNew.highlights) == null || list.isEmpty() || (video = aweme.getVideo()) == null) {
            return null;
        }
        long duration = video.getDuration();
        long j3 = 1000;
        long j4 = duration / j3;
        long j5 = j2 / j3;
        long j6 = j / j3;
        if (j4 <= 0 || j5 <= 0 || j6 == j5) {
            return null;
        }
        if (j4 >= j5) {
            arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        } else {
            arrayList = new ArrayList();
            VideoInsertionAdConfig videoInsertionAdConfig = aweme.insertionAdConfig;
            if (videoInsertionAdConfig == null || (list2 = videoInsertionAdConfig.insertTime) == null || (l = (Long) CollectionsKt___CollectionsKt.getOrNull(list2, 0)) == null) {
                return null;
            }
            long jLongValue = l.longValue();
            long j7 = j2 - duration;
            for (EpisodeHighlight episodeHighlight : list) {
                long j8 = episodeHighlight.startTimeMillis;
                if (j8 >= jLongValue) {
                    j8 += j7;
                }
                long j9 = episodeHighlight.endTimeMillis;
                if (j9 > jLongValue) {
                    j9 += j7;
                }
                arrayList.add(new EpisodeHighlight(episodeHighlight.title, Long.valueOf(j8), Long.valueOf(j9), Long.valueOf(episodeHighlight.highlightEpisodeId), Long.valueOf(episodeHighlight.highlightItemId), episodeHighlight.unknownFields()));
            }
        }
        return new Pair<>(arrayList, Long.valueOf(j2));
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final boolean LJIL(FragmentActivity fragmentActivity, String str, Aweme aweme, Aweme aweme2) {
        InterfaceC1684460tpJ interfaceC1684460tpJLIZJ;
        String aid;
        if (!LJIIJJI(aweme, str) || !CommonAdUtilsKt.LJIIJJI(aweme2) || LJFF() || (interfaceC1684460tpJLIZJ = LIZJ(fragmentActivity, aweme, false)) == null || !interfaceC1684460tpJLIZJ.LJIIIZ()) {
            return false;
        }
        Aweme awemeLJI = interfaceC1684460tpJLIZJ.LJI();
        String aid2 = null;
        if (awemeLJI != null) {
            aid = awemeLJI.getAid();
        } else {
            aid = null;
        }
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        }
        if (!Intrinsics.areEqual(aid, aid2)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final int LJIILIIL(FragmentActivity fragmentActivity, String str, Aweme aweme, int i) {
        VideoInsertionAdConfig videoInsertionAdConfig;
        List<Long> list;
        Long l;
        Long lLJIIJJI;
        if (LJIIJJI(aweme, str) && i != 0 && !LJFF() && aweme != null && (videoInsertionAdConfig = aweme.insertionAdConfig) != null && (list = videoInsertionAdConfig.insertTime) != null && (l = (Long) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
            l.longValue();
            Video video = aweme.getVideo();
            if (video != null) {
                int duration = video.getDuration();
                int i2 = duration / 1000;
                InterfaceC1684460tpJ interfaceC1684460tpJLIZJ = LIZJ(fragmentActivity, aweme, false);
                if (interfaceC1684460tpJLIZJ != null && (lLJIIJJI = interfaceC1684460tpJLIZJ.LJIIJJI()) != null) {
                    int iLongValue = (int) lLJIIJJI.longValue();
                    int iLJIIL = ((int) interfaceC1684460tpJLIZJ.LJIIL()) / 1000;
                    if (iLJIIL > 0 && i2 > 0 && iLJIIL > i2) {
                        return MathKt__MathJVMKt.roundToInt(((i * 1.0f) * iLongValue) / duration);
                    }
                }
            }
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final float LJIJ(FragmentActivity fragmentActivity, String str, Aweme aweme, float f) {
        VideoInsertionAdConfig videoInsertionAdConfig;
        List<Long> list;
        Long l;
        Long lLJIIJJI;
        if (LJIIJJI(aweme, str) && fragmentActivity != null && !LJFF() && aweme != null && (videoInsertionAdConfig = aweme.insertionAdConfig) != null && (list = videoInsertionAdConfig.insertTime) != null && (l = (Long) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
            int iLongValue = (int) l.longValue();
            Video video = aweme.getVideo();
            if (video != null) {
                int duration = video.getDuration();
                InterfaceC1684460tpJ interfaceC1684460tpJLIZJ = LIZJ(fragmentActivity, aweme, false);
                if (interfaceC1684460tpJLIZJ != null && (lLJIIJJI = interfaceC1684460tpJLIZJ.LJIIJJI()) != null) {
                    int iLongValue2 = (int) lLJIIJJI.longValue();
                    int iLJIIL = (int) interfaceC1684460tpJLIZJ.LJIIL();
                    if (iLJIIL > 0 && duration > 0 && iLJIIL > duration) {
                        int i = (int) (f * 0.01f * (duration + iLongValue2));
                        if (i <= iLongValue) {
                            iLongValue = i;
                        } else if (i <= iLongValue || i > iLongValue + iLongValue2) {
                            iLongValue = i - iLongValue2;
                        }
                        return (iLongValue * 100.0f) / duration;
                    }
                }
            }
        }
        return f;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final void LJI(FragmentActivity fragmentActivity, String str, Aweme aweme, Aweme aweme2) {
        String aid;
        String aid2;
        AnonymousClass1458 anonymousClass1458;
        PlayerIntegratedState playerIntegratedState;
        ISimPlayer iSimPlayer;
        ISimPlayer.IPlayState playState;
        ISimPlayer iSimPlayer2;
        if (LJIIJJI(aweme, str)) {
            Aweme aweme3 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            } else {
                aid2 = null;
            }
            if (Intrinsics.areEqual(aid, aid2)) {
                InterfaceC1684460tpJ interfaceC1684460tpJLIZJ = LIZJ(fragmentActivity, aweme, false);
                if ((interfaceC1684460tpJLIZJ instanceof AnonymousClass1458) && (anonymousClass1458 = (AnonymousClass1458) interfaceC1684460tpJLIZJ) != null) {
                    ALog.i(anonymousClass1458.LIZIZ, "backFromLandscapeActivity");
                    anonymousClass1458.LJIJJLI("backFromLandscapeActivity");
                    AnonymousClass1456 anonymousClass1456 = anonymousClass1458.LJ;
                    if (anonymousClass1456 != null && anonymousClass1456.LIZIZ != null) {
                        if (anonymousClass1456 != null) {
                            playerIntegratedState = anonymousClass1456.LIZIZ;
                        } else {
                            playerIntegratedState = null;
                        }
                        if (playerIntegratedState != PlayerIntegratedState.NOT_INTEGRATED) {
                            Surface surface = anonymousClass1458.LJIIJ.LJI;
                            if (surface != null && (iSimPlayer2 = anonymousClass1458.LJIILJJIL.LJII) != null) {
                                iSimPlayer2.setMidRollSurface(surface, true);
                            }
                            ISimPlayer iSimPlayer3 = anonymousClass1458.LJIILJJIL.LJII;
                            if (iSimPlayer3 != null) {
                                iSimPlayer3.setAdOnUIPlayListener(anonymousClass1458.LJIIJJI);
                            }
                            ISimPlayer iSimPlayer4 = anonymousClass1458.LJIILJJIL.LJII;
                            if (iSimPlayer4 != null) {
                                iSimPlayer4.setOnSurfaceSwitchListener(anonymousClass1458.LJIIL);
                            }
                            if (anonymousClass1458.LJIIIZ()) {
                                C20111113fm c20111113fm = anonymousClass1458.LJIILIIL;
                                AnonymousClass1456 anonymousClass14562 = anonymousClass1458.LJ;
                                if (anonymousClass14562 != null) {
                                    aweme3 = anonymousClass14562.LIZ;
                                }
                                if (c20111113fm.LIZIZ(aweme3) && (iSimPlayer = anonymousClass1458.LJIILJJIL.LJII) != null && (playState = iSimPlayer.getPlayState()) != null && playState.isPlaying()) {
                                    anonymousClass1458.LJIL(AdPlayState.PLAY);
                                    anonymousClass1458.LJIIIIZZ.LIZ();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final String LJIILLIIL(FragmentActivity fragmentActivity, String str, Aweme aweme, int i, float f) {
        VideoInsertionAdConfig videoInsertionAdConfig;
        List<Long> list;
        Long l;
        Aweme awemeLJI;
        Video video;
        UrlModel originCover;
        List<String> urlList;
        String str2;
        Long lLJIIJJI;
        int i2;
        if (LJIIJJI(aweme, str) && i != 0 && !LJFF() && aweme != null && (videoInsertionAdConfig = aweme.insertionAdConfig) != null && (list = videoInsertionAdConfig.insertTime) != null && (l = (Long) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
            int iLongValue = (int) l.longValue();
            Video video2 = aweme.getVideo();
            if (video2 != null) {
                int duration = video2.getDuration() / 1000;
                InterfaceC1684460tpJ interfaceC1684460tpJLIZJ = LIZJ(fragmentActivity, aweme, false);
                if (interfaceC1684460tpJLIZJ != null && (awemeLJI = interfaceC1684460tpJLIZJ.LJI()) != null && (video = awemeLJI.getVideo()) != null && (originCover = video.getOriginCover()) != null && (urlList = originCover.getUrlList()) != null && (str2 = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0)) != null && (lLJIIJJI = interfaceC1684460tpJLIZJ.LJIIJJI()) != null) {
                    int iLongValue2 = (int) lLJIIJJI.longValue();
                    int iLJIIL = ((int) interfaceC1684460tpJLIZJ.LJIIL()) / 1000;
                    if (iLJIIL > 0 && duration > 0 && iLJIIL > duration && iLongValue <= (i2 = (int) (f * 0.01f * (r6 + iLongValue2))) && i2 <= iLongValue + iLongValue2) {
                        return str2;
                    }
                }
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final void LJ(final Aweme aweme, final String eventType, String previousPage, final String source, boolean z) {
        String str;
        String str2;
        C19899512mk c19899512mkLIZIZ;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(source, "source");
        if (!z) {
            str = eventType;
        } else {
            str = previousPage;
        }
        Set<String> set = AnonymousClass1451.LIZ;
        String aid = aweme.getAid();
        String str3 = "";
        if (aid == null) {
            aid = "";
        }
        LRUCache<String, C19899512mk> lRUCacheLIZIZ = AnonymousClass1451.LIZJ.LIZIZ(str);
        if (lRUCacheLIZIZ != null && (c19899512mkLIZIZ = lRUCacheLIZIZ.LIZIZ(aid)) != null) {
            long j = c19899512mkLIZIZ.LIZIZ;
            long jLIZ = C1114080ezL.LIZ();
            if (jLIZ <= 0) {
                jLIZ = System.currentTimeMillis();
            }
            if (j >= jLIZ) {
                ALog.i(source, "preloadAdAweme, has preload aweme, return");
                return;
            } else {
                if (lRUCacheLIZIZ != null) {
                    lRUCacheLIZIZ.LIZLLL(aid);
                }
                QExecutor.INSTANCE.LIZIZ().post(new RunnableC606902Ie(false, true));
            }
        }
        String aid2 = aweme.getAid();
        if (aid2 == null) {
            aid2 = "";
        }
        AnonymousClass1456 anonymousClass1456LIZJ = AnonymousClass1451.LIZJ(str, aid2);
        if (anonymousClass1456LIZJ != null && anonymousClass1456LIZJ.LIZ != null) {
            ALog.i(source, "preloadAdAweme, has cache aweme, return");
            return;
        }
        final boolean zLIZ = C1684140ton.LIZ(aweme);
        MLVideoMidAdsRequestApi mLVideoMidAdsRequestApi = (MLVideoMidAdsRequestApi) MLVideoMidAdsApi.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(mLVideoMidAdsRequestApi, "<get-mLVideoMidAdsRequestApi>(...)");
        String aid3 = aweme.getAid();
        if (aid3 == null) {
            aid3 = "";
        }
        boolean zLIZ2 = C1684140ton.LIZ(aweme);
        boolean zIsCopyRightLongVideo = aweme.isCopyRightLongVideo();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", eventType);
        linkedHashMap.put("previous_page", previousPage);
        linkedHashMap.put("album_id", C1695730u7U.LJIIZILJ(aweme));
        linkedHashMap.put("episode_id", C1695730u7U.LJIJJLI(aweme));
        linkedHashMap.put("highlight_episode_id", C1695730u7U.LJIIIIZZ(aweme));
        String longVideoFromGroupId = aweme.getLongVideoFromGroupId();
        if (longVideoFromGroupId != null || (longVideoFromGroupId = aweme.getAid()) != null) {
            str3 = longVideoFromGroupId;
        }
        linkedHashMap.put("from_item_id", str3);
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        linkedHashMap.put("is_landscape_status", str2);
        mLVideoMidAdsRequestApi.requestAds(aid3, zLIZ2, zIsCopyRightLongVideo ? 1 : 0, 1, linkedHashMap).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40((Function1) new Function1<MLVideoMidAdsResponse, Unit>() { // from class: com.ss.android.ugc.aweme.longvideoplus.ad.MLVideoMidAdServiceImpl$preloadAdAweme$disposable$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MLVideoMidAdsResponse mLVideoMidAdsResponse) {
                Aweme aweme2;
                String strRelease;
                float fFloatValue;
                float fFloatValue2;
                LogPbBean logPbBean;
                String imprId;
                MLVideoMidAdsResponse mLVideoMidAdsResponse2 = mLVideoMidAdsResponse;
                String str4 = "";
                Aweme aweme3 = null;
                if (TextUtils.isEmpty(mLVideoMidAdsResponse2.getRawData())) {
                    ALog.e(source, "preloadAdAweme success but disable ad from server");
                    strRelease = "disable ad from server";
                } else {
                    try {
                        aweme2 = (Aweme) GsonProtectorUtils.fromJson(GsonUtil.getGson(), mLVideoMidAdsResponse2.getRawData(), Aweme.class);
                    } catch (JsonSyntaxException e) {
                        e = e;
                        aweme2 = null;
                    }
                    try {
                        if (aweme2 != null) {
                            Set<String> set2 = AnonymousClass1451.LIZ;
                            String aid4 = aweme2.getAid();
                            if (aid4 == null) {
                                aid4 = "";
                            }
                            if (AnonymousClass1451.LIZ.contains(aid4)) {
                                ALog.i(source, "preloadAdAweme success but ad is dislike by author before");
                                strRelease = "dislike by author before";
                            } else {
                                if (zLIZ && MLVideoMidAdsSetting.LIZ().LIZ()) {
                                    MLVideoMidAdServiceImpl mLVideoMidAdServiceImpl = this;
                                    Aweme aweme4 = aweme;
                                    mLVideoMidAdServiceImpl.getClass();
                                    Float fLJJIFFI = MLVideoMidAdServiceImpl.LJJIFFI(aweme4);
                                    if (fLJJIFFI != null) {
                                        fFloatValue = fLJJIFFI.floatValue();
                                    } else {
                                        fFloatValue = Float.MAX_VALUE;
                                    }
                                    this.getClass();
                                    Float fLJJIFFI2 = MLVideoMidAdServiceImpl.LJJIFFI(aweme2);
                                    if (fLJJIFFI2 != null) {
                                        fFloatValue2 = fLJJIFFI2.floatValue();
                                    } else {
                                        fFloatValue2 = Float.MIN_VALUE;
                                    }
                                    if (fFloatValue < fFloatValue2) {
                                        ALog.i(source, "preloadAdAweme success but filter ad when ad ratio bigger than main");
                                        strRelease = "filter ad when ad ratio bigger than main";
                                    }
                                }
                                ALog.i(source, "preloadAdAweme success");
                                String str5 = eventType;
                                String aid5 = aweme.getAid();
                                if (aid5 == null) {
                                    aid5 = "";
                                }
                                AnonymousClass1451.LIZIZ(aweme2, str5, aid5);
                                aweme3 = aweme2;
                                strRelease = "";
                            }
                        } else {
                            ALog.i(source, "preloadAdAweme success but parse failed, error: aweme is null");
                            strRelease = "parse failed, aweme is null";
                        }
                    } catch (JsonSyntaxException e2) {
                        e = e2;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon11.ad.MLVideoMidAdServiceImpl$preloadAdAweme$disposable$1", "inv1", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                        String str6 = source;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("preloadAdAweme success but parse failed, error: ");
                        sb.append(e.getMessage());
                        ALog.e(str6, StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("parse failed, ");
                        String message = e.getMessage();
                        if (message == null) {
                            message = "JsonSyntaxException";
                        }
                        sb2.append(message);
                        strRelease = StringBuilderCache.release(sb2);
                        aweme3 = aweme2;
                        boolean z2 = zLIZ;
                        Aweme aweme5 = aweme;
                        logPbBean = mLVideoMidAdsResponse2.getLogPbBean();
                        if (logPbBean != null) {
                            str4 = imprId;
                        }
                        C928510aA2.LIZIZ(1, z2, aweme5, aweme3, true, strRelease, str4);
                        return Unit.INSTANCE;
                    }
                    aweme3 = aweme2;
                }
                boolean z22 = zLIZ;
                Aweme aweme52 = aweme;
                logPbBean = mLVideoMidAdsResponse2.getLogPbBean();
                if (logPbBean != null && (imprId = logPbBean.getImprId()) != null) {
                    str4 = imprId;
                }
                C928510aA2.LIZIZ(1, z22, aweme52, aweme3, true, strRelease, str4);
                return Unit.INSTANCE;
            }
        }, 56), new AConsumerS127S0100000_40((Function1) new ALambdaS17S1110000_22(source, zLIZ, aweme, 4), 56));
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final void LJIIIZ(Context context, Aweme mainAweme, View mainVideoView, Aweme adAweme, View adVideoView, View view, boolean z, String logTag) {
        Float fLJJIFFI;
        View view2;
        FrameLayout.LayoutParams layoutParams;
        HSImageView hSImageView;
        Video video;
        UrlModel originCover;
        List<String> urlList;
        String str;
        Intrinsics.checkNotNullParameter(mainAweme, "mainAweme");
        Intrinsics.checkNotNullParameter(mainVideoView, "mainVideoView");
        Intrinsics.checkNotNullParameter(adAweme, "adAweme");
        Intrinsics.checkNotNullParameter(adVideoView, "adVideoView");
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        if (context != null && (fLJJIFFI = LJJIFFI(mainAweme)) != null) {
            float fFloatValue = fLJJIFFI.floatValue();
            Integer numValueOf = Integer.valueOf(mainVideoView.getWidth());
            if (numValueOf.intValue() > 0 && 1 != 0) {
                numValueOf.intValue();
                Integer numValueOf2 = Integer.valueOf(mainVideoView.getHeight());
                if (numValueOf2.intValue() > 0) {
                    numValueOf2.intValue();
                    int iMax = Math.max(mainVideoView.getWidth(), mainVideoView.getHeight());
                    int iMin = Math.min(mainVideoView.getWidth(), mainVideoView.getHeight());
                    Video video2 = adAweme.getVideo();
                    if (video2 != null) {
                        Integer numValueOf3 = Integer.valueOf(video2.getWidth());
                        if (numValueOf3.intValue() > 0) {
                            int iIntValue = numValueOf3.intValue();
                            Video video3 = adAweme.getVideo();
                            if (video3 != null) {
                                Integer numValueOf4 = Integer.valueOf(video3.getHeight());
                                if (numValueOf4.intValue() > 0) {
                                    int iIntValue2 = numValueOf4.intValue();
                                    Float fLJJIFFI2 = LJJIFFI(adAweme);
                                    if (fLJJIFFI2 != null) {
                                        float fFloatValue2 = fLJJIFFI2.floatValue();
                                        Object parent = adVideoView.getParent();
                                        if ((parent instanceof FrameLayout) && (view2 = (View) parent) != null) {
                                            if (fFloatValue == fFloatValue2) {
                                                ALog.i(logTag, "tryResizeMidAdVideo, mainVideoRatio equal adVideoRatio, return");
                                                return;
                                            }
                                            if (!z) {
                                                if (!(mainVideoView.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
                                                    ALog.i(logTag, "tryResizeMidAdVideo, isLandscape: false, layoutParams is not match, return");
                                                    return;
                                                }
                                            } else if (!(mainVideoView.getLayoutParams() instanceof ConstraintLayout.LayoutParams)) {
                                                ALog.i(logTag, "tryResizeMidAdVideo, isLandscape: true, layoutParams is not match, return");
                                                return;
                                            }
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("tryResizeMidAdVideo, mainVideoRatio: ");
                                            sb.append(fFloatValue);
                                            sb.append(", adVideoRatio: ");
                                            sb.append(fFloatValue2);
                                            ALog.i(logTag, StringBuilderCache.release(sb));
                                            if (!z) {
                                                ViewGroup.LayoutParams layoutParams2 = mainVideoView.getLayoutParams();
                                                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                                                layoutParams = new FrameLayout.LayoutParams((FrameLayout.LayoutParams) layoutParams2);
                                                layoutParams.width = iMax;
                                                layoutParams.height = iMin;
                                            } else {
                                                layoutParams = new FrameLayout.LayoutParams(-1, -1);
                                            }
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                                            if (fFloatValue > fFloatValue2) {
                                                iMax = (iIntValue * iMin) / iIntValue2;
                                            } else {
                                                iMin = (iIntValue2 * iMax) / iIntValue;
                                            }
                                            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iMax, iMin);
                                            layoutParams3.gravity = 17;
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(adVideoView, layoutParams3);
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("tryResizeMidAdVideo, targetWidth: ");
                                            sb2.append(iMax);
                                            sb2.append(", targetHeight: ");
                                            sb2.append(iMin);
                                            ALog.i(logTag, StringBuilderCache.release(sb2));
                                            adVideoView.requestLayout();
                                            if ((view instanceof HSImageView) && (hSImageView = (HSImageView) view) != null && (video = adAweme.getVideo()) != null && (originCover = video.getOriginCover()) != null && (urlList = originCover.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0)) != null) {
                                                ALog.i(logTag, "initAdVideoBlurBgContainer");
                                                ViewExtensionsKt.LJIIIIZZ(hSImageView);
                                                LiveImageUtils.LJIILLIIL(hSImageView, str, new LiveBlurProcessor(5, iIntValue / iIntValue2, null));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
