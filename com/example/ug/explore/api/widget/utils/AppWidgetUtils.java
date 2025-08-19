package com.example.ug.explore.api.widget.utils;

import X.C0I3G;
import X.C464450I3c;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;

/* loaded from: classes3.dex */
public final class AppWidgetUtils {
    public static final AppWidgetUtils LIZ = new AppWidgetUtils();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(137));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(139));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(136));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(138));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(140));

    public static C0I3G LIZ() {
        return (C0I3G) LIZLLL.getValue();
    }

    public static InstallStatusUtil LIZIZ() {
        return (InstallStatusUtil) LIZIZ.getValue();
    }

    public static C464450I3c LIZJ() {
        return (C464450I3c) LJ.getValue();
    }

    public static AppWidgetMappingsUtil LIZLLL() {
        return (AppWidgetMappingsUtil) LJFF.getValue();
    }

    public final RomStatusUtil getRomStatus() {
        return (RomStatusUtil) LIZJ.getValue();
    }
}
