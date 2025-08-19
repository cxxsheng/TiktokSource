package com.ss.android.ugc.aweme.privacy.model;

import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class PermissionDialogConfig {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final String LJI;
    public final Function3<List<String>, List<String>, Boolean, Unit> LJII;
    public final List<DataSource> LJIIIIZZ;
    public final boolean LJIIIZ;
    public final List<SortSource> LJIIJ;
    public final boolean LJIIJJI;
    public final int LJIIL;
    public final int LJIILIIL;
    public final boolean LJIILJJIL;
    public final Function1<PanelPerformanceStep, Unit> LJIILL;
    public final Function1<SearchPerformanceStep, Unit> LJIILLIIL;
    public final Map<String, String> LJIIZILJ;
    public final int LJIJ;

    public PermissionDialogConfig() {
        throw null;
    }

    public PermissionDialogConfig(String permissionTitleText, String str, Function3 function3, List dataSources, List sortSources, Map map, int i) {
        Intrinsics.checkNotNullParameter(permissionTitleText, "permissionTitleText");
        Intrinsics.checkNotNullParameter(dataSources, "dataSources");
        Intrinsics.checkNotNullParameter(sortSources, "sortSources");
        this.LIZ = permissionTitleText;
        this.LIZIZ = str;
        this.LIZJ = null;
        this.LIZLLL = false;
        this.LJ = true;
        this.LJFF = true;
        this.LJI = "确认 (%d)";
        this.LJII = function3;
        this.LJIIIIZZ = dataSources;
        this.LJIIIZ = false;
        this.LJIIJ = sortSources;
        this.LJIIJJI = true;
        this.LJIIL = 100;
        this.LJIILIIL = 0;
        this.LJIILJJIL = true;
        this.LJIILL = null;
        this.LJIILLIIL = null;
        this.LJIIZILJ = map;
        this.LJIJ = i;
    }
}
