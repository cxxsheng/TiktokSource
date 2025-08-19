package com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page;

import X.C0ME3;
import X.C1B87;
import X.C1B88;
import X.C2204081B7z;
import X.InterfaceC2287851Ea4;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PageStyleConfig {
    public final C2204081B7z LIZ;
    public final boolean LIZIZ;
    public final InitStyle LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final C1B87 LJFF;
    public final LayoutConfig LJI;
    public final Function1<C0ME3, InterfaceC2287851Ea4> LJII;
    public final Function1<C2FeedConfig, Unit> LJIIIIZZ;
    public final Theme LJIIIZ;
    public final boolean LJIIJ;

    public PageStyleConfig() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PageStyleConfig)) {
            return false;
        }
        PageStyleConfig pageStyleConfig = (PageStyleConfig) obj;
        return Intrinsics.areEqual(this.LIZ, pageStyleConfig.LIZ) && this.LIZIZ == pageStyleConfig.LIZIZ && this.LIZJ == pageStyleConfig.LIZJ && this.LIZLLL == pageStyleConfig.LIZLLL && this.LJ == pageStyleConfig.LJ && Intrinsics.areEqual(this.LJFF, pageStyleConfig.LJFF) && Intrinsics.areEqual(this.LJI, pageStyleConfig.LJI) && Intrinsics.areEqual(this.LJII, pageStyleConfig.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, pageStyleConfig.LJIIIIZZ) && this.LJIIIZ == pageStyleConfig.LJIIIZ && this.LJIIJ == pageStyleConfig.LJIIJ;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31;
        Function1<C0ME3, InterfaceC2287851Ea4> function1 = this.LJII;
        return ((((((iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31) + (this.LJIIJ ? 1231 : 1237);
    }

    public final String toString() {
        return "PageStyleConfig(contentPadding=" + this.LIZ + ", supportDynamicColumn=" + this.LIZIZ + ", initStyle=" + this.LIZJ + ", enablePullToRefresh=" + this.LIZLLL + ", focusStrictMode=" + this.LJ + ", containerConfig=" + this.LJFF + ", layoutConfig=" + this.LJI + ", loadMoreFooter=" + this.LJII + ", extraC2FeedConfig=" + this.LJIIIIZZ + ", theme=" + this.LJIIIZ + ", enableHomepageTabPadding=" + this.LJIIJ + ')';
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Theme {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Theme[] $VALUES;
        public static final Theme AUTO;
        public static final Theme DARK;
        public static final Theme LIGHT;

        public static EnumEntries<Theme> getEntries() {
            return $ENTRIES;
        }

        public static Theme[] values() {
            return (Theme[]) $VALUES.clone();
        }

        static {
            Theme theme = new Theme("DARK", 0);
            DARK = theme;
            Theme theme2 = new Theme("LIGHT", 1);
            LIGHT = theme2;
            Theme theme3 = new Theme("AUTO", 2);
            AUTO = theme3;
            Theme[] themeArr = {theme, theme2, theme3};
            $VALUES = themeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(themeArr);
        }

        public static Theme valueOf(String str) {
            return (Theme) Enum.valueOf(Theme.class, str);
        }

        public Theme(String str, int i) {
        }
    }

    public static final class Builder {
        public C2204081B7z LIZ = new C2204081B7z(7);
        public boolean LIZIZ;
        public InitStyle LIZJ;
        public boolean LIZLLL;
        public boolean LJ;
        public C1B87 LJFF;
        public LayoutConfig LJI;
        public Function1<? super C2FeedConfig, Unit> LJII;
        public Theme LJIIIIZZ;
        public Function1<? super C0ME3, ? extends InterfaceC2287851Ea4> LJIIIZ;
        public boolean LJIIJ;

        public Builder() {
            boolean z;
            int i = 0;
            if (!IPadCommonServiceDelegate.INSTANCE.isPad() && !IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
                z = false;
            } else {
                z = true;
            }
            this.LIZIZ = z;
            this.LIZJ = InitStyle.SKELETON;
            this.LJFF = new C1B87(i);
            this.LJI = new LayoutConfig(i);
            this.LJII = AFLambdaS405S0000000_46.get$arr$(84);
            this.LJIIIIZZ = Theme.AUTO;
            this.LJIIJ = true;
        }

        public final void LIZIZ(Function1<? super C2FeedConfig, Unit> function1) {
            Intrinsics.checkNotNullParameter(function1, "<set-?>");
            this.LJII = function1;
        }

        public final void LIZ(Function1<? super C1B88, Unit> builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            C1B88 c1b88 = new C1B88();
            builder.invoke(c1b88);
            this.LJFF = new C1B87(c1b88.LIZ, c1b88.LIZIZ, c1b88.LIZJ, c1b88.LIZLLL, c1b88.LJ);
        }
    }

    public /* synthetic */ PageStyleConfig(int i) {
        boolean z;
        C2204081B7z c2204081B7z = new C2204081B7z(7);
        int i2 = 0;
        if (!IPadCommonServiceDelegate.INSTANCE.isPad() && !IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            z = false;
        } else {
            z = true;
        }
        this(c2204081B7z, z, InitStyle.SKELETON, false, false, new C1B87(i2), new LayoutConfig(i2), null, AFLambdaS405S0000000_46.get$arr$(83), Theme.AUTO, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PageStyleConfig(C2204081B7z contentPadding, boolean z, InitStyle initStyle, boolean z2, boolean z3, C1B87 containerConfig, LayoutConfig layoutConfig, Function1<? super C0ME3, ? extends InterfaceC2287851Ea4> function1, Function1<? super C2FeedConfig, Unit> extraC2FeedConfig, Theme theme, boolean z4) {
        Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
        Intrinsics.checkNotNullParameter(initStyle, "initStyle");
        Intrinsics.checkNotNullParameter(containerConfig, "containerConfig");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(extraC2FeedConfig, "extraC2FeedConfig");
        Intrinsics.checkNotNullParameter(theme, "theme");
        this.LIZ = contentPadding;
        this.LIZIZ = z;
        this.LIZJ = initStyle;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = containerConfig;
        this.LJI = layoutConfig;
        this.LJII = function1;
        this.LJIIIIZZ = extraC2FeedConfig;
        this.LJIIIZ = theme;
        this.LJIIJ = z4;
    }
}
