package com.ss.android.ugc.aweme.feed.long_press_panel.model;

import X.C1090990eO6;
import X.C1092860eR7;
import X.C21629419e5;
import X.InterfaceC1067450dm8;
import X.InterfaceC1079200e55;
import X.InterfaceC1091230eOU;
import X.InterfaceC1659530tB6;
import X.InterfaceC2238708j8;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LongPressPanelOccasion;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPModuleStruct;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.repo.ConfigModuleRepoResult;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.subscene.LongPressPanelSubSceneEnum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogAnchorConfig;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogMobBean;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LongPressPanelParams implements QModel {
    public static final Companion.StyleMode b1 = new Companion.StyleMode(Companion.StyleMode.StyleVersion.V1, Companion.StyleMode.DarkMode.LIGHT);
    public final Lazy A;
    public final Lazy B;
    public InterfaceC2238708j8<C21629419e5> C;
    public final Set<String> D;
    public Boolean E;
    public List<C1092860eR7> F;
    public Boolean G;
    public Function2<? super View, ? super Map<String, String>, Unit> H;
    public Companion.StyleMode H0;
    public Bundle I;

    /* renamed from: J, reason: collision with root package name */
    public Map<String, ? extends Object> f9889J;
    public boolean K;
    public boolean L;
    public int L0;
    public Function0<Bitmap> M;
    public Function0<Integer> N;

    /* renamed from: O, reason: collision with root package name */
    public long f9890O;
    public String P;
    public int P0;
    public final Lazy Q;
    public String R;
    public final Lazy S;
    public LongPressDialogAnchorConfig T;
    public final Lazy U;
    public List<LPPModuleStruct> V;
    public boolean V0;
    public final Set<String> W;

    /* renamed from: X, reason: collision with root package name */
    public final Set<String> f9891X;

    /* renamed from: Y, reason: collision with root package name */
    public final Set<String> f9892Y;
    public ConfigModuleRepoResult.DataVersion Z;
    public Aweme a;
    public String e;
    public float f;
    public Function1<? super InterfaceC1079200e55, Unit> k;
    public DialogInterface.OnDismissListener l;

    /* renamed from: m, reason: collision with root package name */
    public Function1<? super InterfaceC1091230eOU, Unit> f9893m;
    public Function1<? super Integer, Unit> n;
    public C1090990eO6 o;
    public String p;
    public LongPressDialogMobBean q;

    /* renamed from: t, reason: collision with root package name */
    public String f9894t;
    public InterfaceC1067450dm8 u;
    public boolean v;
    public float w;
    public float x;
    public SharePackage y;
    public final Lazy z;
    public String b = "";
    public LongPressPanelSubSceneEnum c = LongPressPanelSubSceneEnum.DEFAULT;
    public String d = "";
    public String g = "";
    public String h = "";
    public String i = "";
    public LongPressPanelOccasion j = LongPressPanelOccasion.STANDARD;
    public String r = "";
    public String s = "";

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final Aweme getAweme() {
        return this.a;
    }

    public final Bundle getExtras() {
        return this.I;
    }

    public static final class Companion {

        public static final class StyleMode {
            public final StyleVersion LIZ;
            public final DarkMode LIZIZ;

            public final Object[] LIZ() {
                return new Object[]{this.LIZ, this.LIZIZ};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof StyleMode) {
                    return CheckNpe.checkEqual(((StyleMode) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("LongPressPanelParams$Companion$StyleMode:%s,%s", LIZ());
            }

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* loaded from: classes54.dex */
            public static final class DarkMode {
                public static final /* synthetic */ EnumEntries $ENTRIES;
                public static final /* synthetic */ DarkMode[] $VALUES;
                public static final DarkMode DARK;
                public static final DarkMode LIGHT;

                public static EnumEntries<DarkMode> getEntries() {
                    return $ENTRIES;
                }

                public static DarkMode[] values() {
                    return (DarkMode[]) $VALUES.clone();
                }

                static {
                    DarkMode darkMode = new DarkMode("LIGHT", 0);
                    LIGHT = darkMode;
                    DarkMode darkMode2 = new DarkMode("DARK", 1);
                    DARK = darkMode2;
                    DarkMode[] darkModeArr = {darkMode, darkMode2};
                    $VALUES = darkModeArr;
                    $ENTRIES = EnumEntriesKt.enumEntries(darkModeArr);
                }

                public static DarkMode valueOf(String str) {
                    return (DarkMode) Enum.valueOf(DarkMode.class, str);
                }

                public DarkMode(String str, int i) {
                }
            }

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* loaded from: classes13.dex */
            public static final class StyleVersion {
                public static final /* synthetic */ EnumEntries $ENTRIES;
                public static final /* synthetic */ StyleVersion[] $VALUES;
                public static final StyleVersion V1;
                public static final StyleVersion V2;

                public static EnumEntries<StyleVersion> getEntries() {
                    return $ENTRIES;
                }

                public static StyleVersion[] values() {
                    return (StyleVersion[]) $VALUES.clone();
                }

                static {
                    StyleVersion styleVersion = new StyleVersion("V1", 0);
                    V1 = styleVersion;
                    StyleVersion styleVersion2 = new StyleVersion("V2", 1);
                    V2 = styleVersion2;
                    StyleVersion[] styleVersionArr = {styleVersion, styleVersion2};
                    $VALUES = styleVersionArr;
                    $ENTRIES = EnumEntriesKt.enumEntries(styleVersionArr);
                }

                public static StyleVersion valueOf(String str) {
                    return (StyleVersion) Enum.valueOf(StyleVersion.class, str);
                }

                public StyleVersion(String str, int i) {
                }
            }

            public final boolean LIZIZ() {
                if (this.LIZ == StyleVersion.V2) {
                    return true;
                }
                return false;
            }

            public StyleMode(StyleVersion styleVersion, DarkMode darkMode) {
                Intrinsics.checkNotNullParameter(styleVersion, "styleVersion");
                Intrinsics.checkNotNullParameter(darkMode, "darkMode");
                this.LIZ = styleVersion;
                this.LIZIZ = darkMode;
            }
        }

        @JvmStatic
        public static LongPressPanelParams LIZ(LongPressDialogConfig config, LongPressPanelOccasion longPressPanelOccasion) {
            String strLIZJ;
            String strLIZIZ;
            String strLJ;
            Intrinsics.checkNotNullParameter(config, "config");
            LongPressPanelParams longPressPanelParams = new LongPressPanelParams();
            longPressPanelParams.setAweme(config.LIZLLL());
            String strLJIIIZ = config.LJIIIZ();
            String str = "";
            if (strLJIIIZ == null) {
                strLJIIIZ = "";
            }
            longPressPanelParams.setEnterFrom(strLJIIIZ);
            String strLJJIIZ = config.LJJIIZ();
            if (strLJJIIZ == null) {
                strLJJIIZ = "";
            }
            longPressPanelParams.d = strLJJIIZ;
            String strLJIIJ = config.LJIIJ();
            if (strLJIIJ == null) {
                strLJIIJ = "";
            }
            longPressPanelParams.setOriginEnterMethod(strLJIIJ);
            String strLIZ = config.LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            longPressPanelParams.i = strLIZ;
            LongPressDialogMobBean longPressDialogMobBeanLJIJI = config.LJIJI();
            longPressPanelParams.q = longPressDialogMobBeanLJIJI;
            String strLIZLLL = null;
            if (longPressDialogMobBeanLJIJI != null) {
                strLIZJ = longPressDialogMobBeanLJIJI.LIZJ();
            } else {
                strLIZJ = null;
            }
            longPressPanelParams.r = strLIZJ;
            if (longPressPanelParams.LJIIIIZZ()) {
                longPressPanelParams.y.getExtras().putString("search_id", longPressPanelParams.r);
            }
            if (longPressDialogMobBeanLJIJI != null) {
                strLIZIZ = longPressDialogMobBeanLJIJI.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            longPressPanelParams.s = strLIZIZ;
            if (longPressDialogMobBeanLJIJI != null) {
                strLJ = longPressDialogMobBeanLJIJI.LJ();
            } else {
                strLJ = null;
            }
            if (longPressPanelParams.LJIIIIZZ()) {
                longPressPanelParams.y.getExtras().putString("search_result_id", strLJ);
            }
            if (longPressDialogMobBeanLJIJI != null) {
                strLIZLLL = longPressDialogMobBeanLJIJI.LIZLLL();
            }
            if (longPressPanelParams.LJIIIIZZ()) {
                longPressPanelParams.y.getExtras().putString("search_keyword", strLIZLLL);
            }
            longPressPanelParams.f9894t = config.LJJIJIIJI();
            longPressPanelParams.f = config.LJFF();
            String strLJJIIZI = config.LJJIIZI();
            if (strLJJIIZI != null) {
                str = strLJJIIZI;
            }
            longPressPanelParams.h = str;
            longPressPanelParams.setExtras(config.LJIILIIL());
            longPressPanelParams.f9889J = config.LJIIL();
            longPressPanelParams.K = config.LJIILJJIL();
            longPressPanelParams.L = config.LJIILL();
            longPressPanelParams.T = config.LIZJ();
            if (longPressPanelOccasion != null) {
                longPressPanelParams.setOccasion(longPressPanelOccasion);
            }
            return longPressPanelParams;
        }
    }

    public final boolean LIZ() {
        return ((Boolean) this.S.getValue()).booleanValue();
    }

    public final String LIZJ() {
        if (TextUtils.isEmpty(this.g)) {
            return "long_press";
        }
        return this.g;
    }

    public final InterfaceC1659530tB6 LIZLLL() {
        BaseListFragmentPanel baseListFragmentPanel;
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = this.C;
        if (!(interfaceC2238708j8 instanceof BaseListFragmentPanel) || (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC2238708j8) == null) {
            return null;
        }
        baseListFragmentPanel.getFeedContext();
        return baseListFragmentPanel;
    }

    public final boolean LJ() {
        return ((Boolean) this.A.getValue()).booleanValue();
    }

    public final boolean LJFF() {
        return ((Boolean) this.B.getValue()).booleanValue();
    }

    public final boolean LJI() {
        return ((Boolean) this.Q.getValue()).booleanValue();
    }

    public final VideoItemParams LJII() {
        BaseListFragmentPanel baseListFragmentPanel;
        IFeedViewHolder curViewHolder;
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = this.C;
        if (!(interfaceC2238708j8 instanceof BaseListFragmentPanel) || (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC2238708j8) == null || (curViewHolder = baseListFragmentPanel.getCurViewHolder()) == null) {
            return null;
        }
        return curViewHolder.getVideoItemParams();
    }

    public final boolean LJIIIIZZ() {
        if (!Intrinsics.areEqual(this.b, "general_search") && !Intrinsics.areEqual(this.b, "search_result")) {
            return false;
        }
        return true;
    }

    public final String LIZIZ() {
        if (this.c != LongPressPanelSubSceneEnum.DEFAULT) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.b);
            sb.append('_');
            sb.append(this.c.getSubScene());
            return StringBuilderCache.release(sb);
        }
        return this.b;
    }

    public LongPressPanelParams() {
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.itemType("");
        this.y = new SharePackage(builder);
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 471));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 470));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 472));
        this.D = new LinkedHashSet();
        this.E = Boolean.FALSE;
        this.G = Boolean.TRUE;
        this.P = "";
        this.Q = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 473));
        this.S = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 469));
        this.U = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(229));
        this.W = new LinkedHashSet();
        this.f9891X = new LinkedHashSet();
        this.f9892Y = new LinkedHashSet();
        this.Z = ConfigModuleRepoResult.DataVersion.V1;
        this.H0 = b1;
    }

    public final void setAweme(Aweme aweme) {
        this.a = aweme;
    }

    public final void setExtras(Bundle bundle) {
        this.I = bundle;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.b = str;
    }

    public final void setOccasion(LongPressPanelOccasion longPressPanelOccasion) {
        Intrinsics.checkNotNullParameter(longPressPanelOccasion, "<set-?>");
        this.j = longPressPanelOccasion;
    }

    public final void setOriginEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.g = str;
    }

    public final void LJIIJ(LongPressPanelSubSceneEnum value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (value != this.c && AwemeRawAdExtensions.LJIIZILJ(value.getSubScene())) {
            this.c = value;
        }
    }
}
