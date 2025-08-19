package com.ss.android.ugc.aweme.music.utils;

import X.AbstractC1338900kpx;
import X.C1335430kkM;
import X.C1335610kke;
import X.C1338870kpu;
import X.C1338880kpv;
import X.C1338970kq4;
import X.C972120bIN;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.trends.ab.UgIdScene;
import com.ss.ugc.aweme.UnifiedMusicGroupStruct;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS110S1200000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class MusicPageReqUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static C1338870kpu LIZIZ(MusicDetailFragmentData pageData) {
        String str;
        Music music;
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        C1338870kpu c1338870kpu = new C1338870kpu(0);
        LIZ(c1338870kpu, pageData);
        String rhapRetrieverNames = pageData.getRhapRetrieverNames();
        C1338970kq4 c1338970kq4 = c1338870kpu.LJIIL;
        KProperty<?>[] kPropertyArr = C1338870kpu.LJJIFFI;
        c1338970kq4.LIZJ(c1338870kpu, kPropertyArr[0], rhapRetrieverNames);
        c1338870kpu.LJIILLIIL.LIZJ(c1338870kpu, kPropertyArr[4], 1);
        if (pageData.isMultiDetail()) {
            Aweme aweme = pageData.getAweme();
            if (aweme != null && (music = aweme.keyClip) != null) {
                str = music.passThrough;
            } else {
                str = null;
            }
            c1338870kpu.LJIIJ.LIZJ(c1338870kpu, AbstractC1338900kpx.LJIIJJI[5], str);
            c1338870kpu.LJIIZILJ.LIZJ(c1338870kpu, kPropertyArr[8], 1);
        }
        c1338870kpu.LJIJ.LIZJ(c1338870kpu, kPropertyArr[9], pageData.getAwemeId());
        return c1338870kpu;
    }

    public static void LIZLLL(MusicDetail musicDetail, C1338880kpv c1338880kpv) {
        String str;
        if (musicDetail != null && (str = c1338880kpv.LJIJJ) != null && !StringsKt__StringsKt.isBlank(str)) {
            C1335610kke.LIZIZ.LIZ(new ALambdaS110S1200000_28(str, c1338880kpv, musicDetail, 3));
        }
    }

    public static void LIZ(AbstractC1338900kpx abstractC1338900kpx, MusicDetailFragmentData musicDetailFragmentData) {
        String string;
        UnifiedMusicGroupStruct unifiedMusicGroupStruct;
        Triple value;
        String musicId = musicDetailFragmentData.getMusicId();
        if (musicId == null || (string = StringsKt__StringsKt.trim((CharSequence) musicId).toString()) == null) {
            string = "";
        }
        abstractC1338900kpx.LJFF(string);
        if (Intrinsics.areEqual(musicDetailFragmentData.getFrom(), "trends_page")) {
            value = C972120bIN.LIZ(TuplesKt.to(musicDetailFragmentData.getUgId(), musicDetailFragmentData.getMajorUgId()), musicDetailFragmentData.getMinorUgId());
        } else {
            Aweme aweme = musicDetailFragmentData.getAweme();
            if (aweme == null || (unifiedMusicGroupStruct = aweme.unifiedMusicGroup) == null) {
                unifiedMusicGroupStruct = new UnifiedMusicGroupStruct();
            }
            value = C972120bIN.LIZ(TuplesKt.to(Long.valueOf(unifiedMusicGroupStruct.ugId), Long.valueOf(unifiedMusicGroupStruct.majorUgId)), Long.valueOf(unifiedMusicGroupStruct.minorUgId));
        }
        Intrinsics.checkNotNullParameter(value, "value");
        Triple<Long, Long, Long> tripleLIZ = C1335430kkM.LIZ((Long) value.getFirst(), (Long) value.getSecond(), (Long) value.getThird(), UgIdScene.MUSIC);
        Long first = tripleLIZ.getFirst();
        Long second = tripleLIZ.getSecond();
        Long third = tripleLIZ.getThird();
        C1338970kq4 c1338970kq4 = abstractC1338900kpx.LJI;
        KProperty<?>[] kPropertyArr = AbstractC1338900kpx.LJIIJJI;
        c1338970kq4.LIZJ(abstractC1338900kpx, kPropertyArr[1], first);
        abstractC1338900kpx.LJII.LIZJ(abstractC1338900kpx, kPropertyArr[2], second);
        abstractC1338900kpx.LJIIIIZZ.LIZJ(abstractC1338900kpx, kPropertyArr[3], third);
        abstractC1338900kpx.LJIIIZ.LIZJ(abstractC1338900kpx, kPropertyArr[4], musicDetailFragmentData.getMusicUnavailableReason());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0083 A[PHI: r1
      0x0083: PHI (r1v5 java.lang.String) = (r1v4 java.lang.String), (r1v13 java.lang.String) binds: [B:6:0x007b, B:9:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1338880kpv LIZJ(com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData r9, kotlin.jvm.functions.Function1 r10) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.utils.MusicPageReqUtils.LIZJ(com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData, kotlin.jvm.functions.Function1):X.0kpv");
    }
}
