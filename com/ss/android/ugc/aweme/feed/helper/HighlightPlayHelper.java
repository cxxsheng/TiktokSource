package com.ss.android.ugc.aweme.feed.helper;

import X.C1692800u2l;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1695730u7U;
import X.C1695870u7i;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.FormatFeedCardExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.LVideoHighLight;
import com.ss.ugc.aweme.SeriesHighlight;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes28.dex */
public final class HighlightPlayHelper {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "personal_homepage", "others_homepage", "homepage_mediumvideo"});
    public static final Set<String> LIZIZ = new LinkedHashSet();

    public static void LIZ() {
        CollectionsKt__MutableCollectionsKt.removeAll(LIZIZ, (HighlightPlayHelper$clearProfileTabHistory$1) new Function1<String, Boolean>() { // from class: com.ss.android.ugc.aweme.feed.helper.HighlightPlayHelper$clearProfileTabHistory$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(String str) {
                String it = str;
                Intrinsics.checkNotNullParameter(it, "it");
                boolean z = false;
                if (StringsKt__StringsJVMKt.endsWith$default(it, "others_homepage", false, 2, null) || StringsKt__StringsJVMKt.endsWith$default(it, "personal_homepage", false, 2, null)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        });
    }

    @JvmStatic
    public static final boolean LJ(Aweme aweme) {
        if (aweme == null || aweme.videoNodeInfo == null || aweme.getAwemeType() != 128 || !FormatFeedCardExperiment.LIZ()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final int LIZJ(Aweme aweme) {
        SeriesHighlight seriesHighlight;
        LVideoHighLight lVideoHighLight;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getAwemeType() == 128 && FormatFeedCardExperiment.LIZ()) {
            LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
            EpisodeInfoStructNew episodeInfoStructNew = null;
            if (lVideoBriefStruct != null) {
                lVideoHighLight = lVideoBriefStruct.highLightInfo;
                episodeInfoStructNew = lVideoBriefStruct.episodeInfo;
            } else {
                lVideoHighLight = null;
            }
            if (C1695730u7U.LJJIII(aweme) && lVideoHighLight != null && ((int) lVideoHighLight.startTimeMsec) > 0) {
                if (!C1693090u3E.LJII(aweme)) {
                    return 2;
                }
                return 1;
            }
            if (episodeInfoStructNew != null && episodeInfoStructNew.seekTsMsec > 0) {
                return 3;
            }
        }
        if (C1695870u7i.LIZ(aweme) && (seriesHighlight = aweme.seriesHighlight) != null && seriesHighlight.startTimeMsec > 0) {
            return 2;
        }
        return 0;
    }

    @JvmStatic
    public static final boolean LIZLLL(String str, String str2) {
        Set<String> set = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('-');
        sb.append(str2);
        return set.contains(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final boolean LJFF(Aweme aweme, String str) {
        boolean z;
        String playSlideMethod;
        String playSlideMethod2;
        if (aweme != null && C1693080u3D.LJIIZILJ(aweme)) {
            z = true;
        } else {
            z = false;
        }
        String aid = null;
        if (z) {
            if (C1695870u7i.LIZ(aweme)) {
                if (TextUtils.equals("homepage_hot", str)) {
                    if (aweme != null) {
                        playSlideMethod2 = aweme.getPlaySlideMethod();
                    } else {
                        playSlideMethod2 = null;
                    }
                    if (!TextUtils.equals(playSlideMethod2, "nature_slide")) {
                        if (aweme != null) {
                            aid = aweme.getAid();
                        }
                        if (!LIZLLL(aid, str)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            if (C1692800u2l.LJI(aweme)) {
                if (aweme != null) {
                    playSlideMethod = aweme.getPlaySlideMethod();
                } else {
                    playSlideMethod = null;
                }
                if (!TextUtils.equals(playSlideMethod, "nature_slide")) {
                    if (aweme != null) {
                        aid = aweme.getAid();
                    }
                    if (!LIZLLL(aid, str)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        }
        if (CollectionsKt___CollectionsKt.contains(LIZ, str)) {
            if (aweme != null) {
                aid = aweme.getAid();
            }
            if (!LIZLLL(aid, str) && !ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0044 A[RETURN] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int LIZIZ(int r5, com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            if (r6 != 0) goto L3
            return r5
        L3:
            int r1 = r6.getAwemeType()
            r0 = 128(0x80, float:1.794E-43)
            if (r1 != r0) goto L53
            boolean r0 = com.ss.android.ugc.aweme.experiment.FormatFeedCardExperiment.LIZ()
            if (r0 == 0) goto L53
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r6.lvideoBrief
            r4 = 0
            if (r0 == 0) goto L50
            com.ss.ugc.aweme.LVideoHighLight r3 = r0.highLightInfo
            com.ss.ugc.aweme.EpisodeInfoStructNew r1 = r0.episodeInfo
        L1a:
            boolean r0 = X.C1695730u7U.LJJIII(r6)
            if (r0 == 0) goto L45
            boolean r0 = X.C1693090u3E.LJII(r6)
            if (r0 != 0) goto L53
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "highlightInfo seek to "
            r2.append(r0)
            if (r3 == 0) goto L37
            long r0 = r3.startTimeMsec
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
        L37:
            r2.append(r4)
            com.bytedance.memoryx.StringBuilderCache.release(r2)
            if (r3 == 0) goto L53
            long r3 = r3.startTimeMsec
        L41:
            int r0 = (int) r3
            if (r0 <= 0) goto L53
            return r0
        L45:
            if (r1 == 0) goto L53
            long r3 = r1.seekTsMsec
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L53
            goto L41
        L50:
            r3 = r4
            r1 = r4
            goto L1a
        L53:
            boolean r1 = X.C1693080u3D.LJIIZILJ(r6)
            r0 = 1
            if (r1 != r0) goto L80
            boolean r0 = X.C1695870u7i.LIZ(r6)
            if (r0 == 0) goto L6a
            com.ss.ugc.aweme.SeriesHighlight r0 = r6.seriesHighlight
            if (r0 == 0) goto L80
            long r1 = r0.startTimeMsec
            int r0 = (int) r1
            if (r0 <= 0) goto L80
            return r0
        L6a:
            boolean r0 = X.C1692800u2l.LJI(r6)
            if (r0 == 0) goto L80
            com.ss.ugc.aweme.SeriesStructV2 r0 = r6.seriesInfo
            if (r0 == 0) goto L80
            com.ss.ugc.aweme.ReCreationMatchedStartPlayInfo r0 = r0.reCreationMatchedStartPlayInfo
            if (r0 == 0) goto L80
            long r1 = r0.playProgress
            int r0 = (int) r1
            int r0 = r0 + (-3000)
            if (r0 <= 0) goto L80
            return r0
        L80:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.helper.HighlightPlayHelper.LIZIZ(int, com.ss.android.ugc.aweme.feed.model.Aweme):int");
    }
}
