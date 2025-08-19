package com.ss.ugc.aweme.large_font_mode_impl.cache;

import X.C19307710Yu;
import X.C20643715jU;
import X.C20643815jV;
import X.InterfaceC20643615jT;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.legou.biz.api.IFontModeSyncService;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_impl.cache.callback.ElderModeChangeManager;
import com.ss.ugc.aweme.large_font_mode_impl.system.SystemFontScaleHelper;
import com.ss.ugc.aweme.large_font_mode_impl.system.SystemFontStatus;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class FontUserSetting {
    public static final Keva LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final CopyOnWriteArrayList<InterfaceC20643615jT> LIZLLL;
    public static int LJ;
    public static boolean LJFF;
    public static FontMode LJI;
    public static FontMode LJII;
    public static FontMode LJIIIIZZ;

    public static FontMode LIZIZ() {
        FontMode fontMode = LJI;
        Intrinsics.checkNotNullParameter(fontMode, "<this>");
        FontMode fontMode2 = FontMode.LargeFont115;
        FontMode fontMode3 = FontMode.LargeFont130;
        if (ArraysKt___ArraysKt.contains(new FontMode[]{fontMode2, FontMode.LargeFont125, fontMode3, FontMode.LargeFont160}, fontMode)) {
            LIZLLL(true);
            if (!SystemFontStatus.LIZ()) {
                fontMode2 = fontMode3;
            }
            LJ(fontMode2);
        } else {
            LIZLLL(false);
            LJ(FontMode.StandardFont100);
        }
        FontMode value = FontMode.Uninitialized;
        Intrinsics.checkNotNullParameter(value, "value");
        LJI = value;
        LIZ.storeString("fontMode", value.getModeId());
        return LJII;
    }

    static {
        FontMode fontModeLIZ;
        Keva repo = Keva.getRepo("largeFontModeRepo");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZ = repo;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(692));
        LIZIZ = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(349));
        LIZJ = lazy2;
        CopyOnWriteArrayList<InterfaceC20643615jT> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        copyOnWriteArrayList.add(C20643815jV.LIZIZ);
        LIZLLL = copyOnWriteArrayList;
        boolean z = false;
        LJ = repo.getInt("elder_mode_delay", 0);
        boolean z2 = repo.getBoolean("elder_mode", false);
        int i = LJ;
        if (i != 1) {
            if (i != 2) {
                z = z2;
            } else {
                LJ = 0;
                repo.storeInt("elder_mode_delay", 0);
                repo.storeBoolean("elder_mode", true);
                z = true;
            }
        } else {
            LJ = 0;
            repo.storeInt("elder_mode_delay", 0);
            repo.storeBoolean("elder_mode", false);
        }
        ((IFontModeSyncService) lazy2.getValue()).LIZLLL(LIZJ("fontModeV2", null), z);
        if (z2 != z) {
            ((ElderModeChangeManager) lazy.getValue()).LIZ(z);
        }
        LJFF = z;
        LJI = LIZJ("fontMode", "Uninitialized");
        LJII = LIZJ("fontModeV2", null);
        if (LJI != FontMode.Uninitialized) {
            LJ(LIZIZ());
        }
        if (LJFF) {
            fontModeLIZ = LIZ(FontMode.LargeFont130V2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("current is elderMode, target FontMode:");
            sb.append(fontModeLIZ);
            C20643715jU.LIZ(StringBuilderCache.release(sb));
        } else {
            IFontModeSyncService iFontModeSyncService = (IFontModeSyncService) lazy2.getValue();
            fontModeLIZ = LIZ(LJII);
            iFontModeSyncService.LIZIZ(fontModeLIZ);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fontSizeSettingV2:");
            sb2.append(LJII);
            sb2.append(", target FontMode:");
            sb2.append(fontModeLIZ);
            C20643715jU.LIZ(StringBuilderCache.release(sb2));
        }
        LJIIIIZZ = fontModeLIZ;
    }

    public static void LJ(FontMode value) {
        Intrinsics.checkNotNullParameter(value, "value");
        LJII = value;
        LIZ.storeString("fontModeV2", value.getModeId());
    }

    public static FontMode LIZ(FontMode fontMode) {
        Intrinsics.checkNotNullParameter(fontMode, "fontMode");
        int i = C19307710Yu.LIZ[fontMode.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3 && i != 4) {
                if (i == 5) {
                    FontMode fontMode2 = FontMode.StandardFont100;
                    LJ(fontMode2);
                    return fontMode2;
                }
                return fontMode;
            }
            if (SystemFontStatus.LIZ()) {
                return FontMode.LargeFont115;
            }
            return FontMode.LargeFont130;
        }
        return FontMode.LargeFont115;
    }

    public static void LIZLLL(boolean z) {
        boolean z2 = LJFF;
        LJFF = z;
        Keva keva = LIZ;
        keva.storeBoolean("elder_mode", z);
        if (z2 != LJFF) {
            ((ElderModeChangeManager) LIZIZ.getValue()).LIZ(z);
        }
        if (LJ != 0) {
            LJ = 0;
            keva.storeInt("elder_mode_delay", 0);
        }
    }

    public static void LJFF(FontMode newFontMode) {
        FontMode fontModeLIZ;
        boolean z;
        float fFloatValue;
        Intrinsics.checkNotNullParameter(newFontMode, "newFontMode");
        FontMode fontMode = LJIIIIZZ;
        float fontScale = fontMode.getFontScale();
        if (newFontMode == FontMode.FollowSystem) {
            newFontMode.setFontScale(SystemFontStatus.LIZIZ());
            if (SystemFontScaleHelper.LJI()) {
                fFloatValue = SystemFontStatus.LJFF;
            } else {
                fFloatValue = ((Number) SystemFontStatus.LIZLLL.getValue()).floatValue();
            }
            newFontMode.setSpecialScale(fFloatValue);
        }
        LJIIIIZZ = newFontMode;
        if (LJI != FontMode.Uninitialized) {
            fontModeLIZ = LIZIZ();
        } else {
            fontModeLIZ = LIZ(newFontMode);
        }
        LJ(fontModeLIZ);
        Iterator<InterfaceC20643615jT> it = LIZLLL.iterator();
        while (it.hasNext()) {
            InterfaceC20643615jT next = it.next();
            if (newFontMode.getFontScale() == fontScale) {
                z = true;
            } else {
                z = false;
            }
            next.LIZ(fontMode, newFontMode, !z);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static FontMode LIZJ(String str, String str2) {
        Keva keva = LIZ;
        if (str2 == null) {
            str2 = "100";
        }
        String string = keva.getString(str, str2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        switch (string.hashCode()) {
            case -916201861:
                if (string.equals("Uninitialized")) {
                    return FontMode.Uninitialized;
                }
                break;
            case 48:
                if (string.equals("0")) {
                    return FontMode.FollowSystem;
                }
                break;
            case 48625:
                if (string.equals("100")) {
                    return FontMode.StandardFont100;
                }
                break;
            case 48661:
                if (string.equals("115")) {
                    return FontMode.LargeFont115;
                }
                break;
            case 48692:
                if (string.equals("125")) {
                    return FontMode.LargeFont125;
                }
                break;
            case 48718:
                if (string.equals("130")) {
                    return FontMode.LargeFont130;
                }
                break;
            case 48811:
                if (string.equals("160")) {
                    return FontMode.LargeFont160;
                }
                break;
            case 1449754854:
                if (string.equals("115_v2")) {
                    return FontMode.LargeFont115V2;
                }
                break;
            case 1451452941:
                if (string.equals("130_v2")) {
                    return FontMode.LargeFont130V2;
                }
                break;
        }
        return FontMode.StandardFont100;
    }
}
