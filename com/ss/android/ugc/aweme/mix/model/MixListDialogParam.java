package com.ss.android.ugc.aweme.mix.model;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MixListDialogParam {
    public final String LIZ;
    public final String LIZIZ;
    public final MixStruct LIZJ;
    public final Aweme LIZLLL;
    public final Aweme LJ;
    public final boolean LJFF;
    public final String LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final Map<String, Object> LJIIIZ;

    public MixListDialogParam() {
        throw null;
    }

    public MixListDialogParam(String eventType, String previousPage, MixStruct mixInfo, Aweme aweme, Aweme aweme2, boolean z, String str, boolean z2, boolean z3, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        aweme = (i & 8) != 0 ? null : aweme;
        aweme2 = (i & 16) != 0 ? null : aweme2;
        z = (i & 32) != 0 ? false : z;
        str = (i & 64) != 0 ? null : str;
        z2 = (i & 128) != 0 ? false : z2;
        z3 = (i & 256) != 0 ? true : z3;
        map = (i & 512) != 0 ? null : map;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(mixInfo, "mixInfo");
        this.LIZ = eventType;
        this.LIZIZ = previousPage;
        this.LIZJ = mixInfo;
        this.LIZLLL = aweme;
        this.LJ = aweme2;
        this.LJFF = z;
        this.LJI = str;
        this.LJII = z2;
        this.LJIIIIZZ = z3;
        this.LJIIIZ = map;
    }
}
