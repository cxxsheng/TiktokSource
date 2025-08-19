package com.ss.android.ugc.aweme.comment.model;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MediaSliMobDetector {
    public static final Companion Companion = new Companion();
    public final Map<String, MediaLoadData> map = new LinkedHashMap();

    public static final class Companion {
    }

    public final void LIZIZ(String str) {
        MediaLoadData mediaLoadData;
        if (str != null && (mediaLoadData = this.map.get(str)) != null) {
            mediaLoadData.LJIIIIZZ();
        }
    }

    public final void LIZLLL(String str) {
        if (str == null) {
            return;
        }
        this.map.remove(str);
        MediaLoadData mediaLoadData = new MediaLoadData();
        mediaLoadData.LJIIJJI(System.currentTimeMillis());
        mediaLoadData.LJIILIIL();
        mediaLoadData.LJII();
        this.map.put(str, mediaLoadData);
    }

    public final void LJ(String str) {
        MediaLoadData mediaLoadData;
        if (str != null && (mediaLoadData = this.map.get(str)) != null) {
            mediaLoadData.LJIIJ("success");
            if (mediaLoadData.LJFF() == 0) {
                mediaLoadData.LJIIL(System.currentTimeMillis());
            }
        }
    }

    public final CommentMediaMobParam LIZJ(String str) {
        String strLIZLLL;
        Integer numLIZJ;
        String strLIZ;
        String strLJI;
        String strLIZIZ = null;
        if (str == null) {
            return null;
        }
        MediaLoadData mediaLoadData = this.map.get(str);
        this.map.remove(str);
        if (mediaLoadData != null) {
            strLIZLLL = mediaLoadData.LIZLLL();
            numLIZJ = mediaLoadData.LIZJ();
            strLIZ = mediaLoadData.LIZ();
            strLJI = mediaLoadData.LJI();
        } else {
            strLIZLLL = null;
            numLIZJ = null;
            strLIZ = null;
            strLJI = null;
        }
        long j = -1;
        if (mediaLoadData != null) {
            long jLJ = mediaLoadData.LJ();
            long jLJFF = mediaLoadData.LJFF();
            if (Intrinsics.areEqual(mediaLoadData.LIZLLL(), "success") && jLJ < jLJFF) {
                j = jLJFF - jLJ;
            }
        }
        if (mediaLoadData != null) {
            strLIZIZ = mediaLoadData.LIZIZ();
        }
        return new CommentMediaMobParam(strLIZLLL, numLIZJ, strLIZ, strLJI, j, strLIZIZ);
    }

    public final void LIZ(Integer num, String str) {
        MediaLoadData mediaLoadData;
        if (str != null && (mediaLoadData = this.map.get(str)) != null) {
            mediaLoadData.LJIIJ("fail");
            mediaLoadData.LJIIIZ(num);
        }
    }
}
