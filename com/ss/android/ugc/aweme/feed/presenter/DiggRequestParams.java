package com.ss.android.ugc.aweme.feed.presenter;

import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds;
import com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider;

/* loaded from: classes18.dex */
public final class DiggRequestParams {
    public final String LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final int LJI;
    public final String LJII;
    public final boolean LJIIIIZZ;
    public final VideoHighLightIds LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final IIMAwemeIdProvider.ImDiggInfo LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;

    public /* synthetic */ DiggRequestParams(String str, boolean z, int i, String str2, String str3, int i2, int i3, String str4, boolean z2, String str5, int i4) {
        this(str, z, i, (i4 & 8) != 0 ? null : str2, (i4 & 16) != 0 ? null : str3, (i4 & 32) != 0 ? 0 : i2, (i4 & 64) != 0 ? 0 : i3, (i4 & 128) != 0 ? "" : str4, (i4 & 256) != 0 ? false : z2, null, null, null, null, null, (i4 & 16384) != 0 ? null : str5, null);
    }

    public DiggRequestParams(String str, boolean z, int i, String str2, String str3, int i2, int i3, String str4, boolean z2, VideoHighLightIds videoHighLightIds, String str5, String str6, String str7, IIMAwemeIdProvider.ImDiggInfo imDiggInfo, String str8, String str9) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = i;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = i2;
        this.LJI = i3;
        this.LJII = str4;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = videoHighLightIds;
        this.LJIIJ = str5;
        this.LJIIJJI = str6;
        this.LJIIL = str7;
        this.LJIILIIL = imDiggInfo;
        this.LJIILJJIL = str8;
        this.LJIILL = str9;
    }
}
