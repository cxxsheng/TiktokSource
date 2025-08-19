package com.ss.android.ugc.aweme.homepage.operation.business.lottie.skin;

import X.C1312880k9z;
import X.C14FI;
import X.C14HX;
import X.C14HY;
import X.C1BTA;
import X.C20280814Hb;
import X.C20280914Hc;
import X.C2207811BMi;
import X.C561660Lth;
import X.InterfaceC20281814Hl;
import X.InterfaceC561550LtW;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.bar.skin.SkinManagerType;
import com.ss.android.ugc.aweme.base.ConfigMode;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.experiment.HpTabBarSkinPaddingDeviceTypeExp;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.operation.business.lottie.skin.HomepageBottomSkinManagerOp;
import com.ss.android.ugc.aweme.homepage.operation.business.skin.HomeBottomSkinFixMemLeak;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes36.dex */
public final class HomepageBottomSkinManagerOp implements InterfaceC20281814Hl {
    public static final C20280814Hb LJIILL = new Object() { // from class: X.14Hb
    };
    public static final Map<ConfigMode, WeakReference<InterfaceC20281814Hl>> LJIILLIIL = new LinkedHashMap();
    public final ConfigMode LIZ;
    public volatile C14HX LIZIZ;
    public C14HX LIZJ;
    public final Lazy LIZLLL;
    public final Set<String> LJ;
    public long LJFF;
    public int LJI;
    public boolean LJII;
    public LayerDrawable LJIIIIZZ;
    public LayerDrawable LJIIIZ;
    public HashMap<String, Bitmap> LJIIJ;
    public HashMap<String, Bitmap> LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public C14FI LJIILJJIL;

    @Override // X.InterfaceC20281814Hl
    public final boolean LIZ() {
        return true;
    }

    @Override // X.InterfaceC20281814Hl
    public final void LIZLLL(boolean z) {
    }

    @Override // X.InterfaceC20281814Hl
    public final Drawable LJFF(int i, HashMap<String, Bitmap> map) {
        return null;
    }

    @Override // X.InterfaceC20281814Hl
    public final SkinManagerType getType() {
        return SkinManagerType.HOME_OPERATION;
    }

    @Override // X.InterfaceC20281814Hl
    public final boolean LIZIZ() {
        boolean z = this.LJII;
        this.LJII = false;
        return z;
    }

    @Override // X.InterfaceC20281814Hl
    public final void LJII() {
        Lazy lazy = HomeBottomSkinFixMemLeak.LIZ;
        if (!((Boolean) HomeBottomSkinFixMemLeak.LIZ.getValue()).booleanValue()) {
            this.LJIILJJIL = null;
        }
    }

    @Override // X.InterfaceC20281814Hl
    public final boolean LJI() {
        String strLIZ;
        String strRQ;
        C14HX c14hx;
        Map<String, JsonObject> mapLJI;
        Map<String, JsonObject> mapLJI2;
        if (!LJIIIIZZ(false)) {
            return true;
        }
        C14HX c14hx2 = this.LIZIZ;
        String strLIZ2 = null;
        if (c14hx2 != null) {
            strLIZ = c14hx2.LIZ();
        } else {
            strLIZ = null;
        }
        if (Intrinsics.areEqual(strLIZ, "global")) {
            return false;
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && (strRQ = bottomTabAbility.rQ()) != null && this.LIZ == ConfigMode.NORMAL) {
            C14HX c14hx3 = this.LIZIZ;
            if (c14hx3 != null) {
                strLIZ2 = c14hx3.LIZ();
            }
            if (Intrinsics.areEqual(strLIZ2, "tabs") && (c14hx = this.LIZIZ) != null && (mapLJI = c14hx.LJI()) != null && !mapLJI.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                C1BTA c1bta = C1BTA.LIZIZ;
                for (strRQ = bottomTabAbility.rQ(); strRQ.length() > 0; strRQ = c1bta.LJIJJLI(strRQ)) {
                    arrayList.add(strRQ);
                    C14HX c14hx4 = this.LIZIZ;
                    if (c14hx4 != null && (mapLJI2 = c14hx4.LJI()) != null && mapLJI2.containsKey(strRQ)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public HomepageBottomSkinManagerOp(ConfigMode configMode) {
        C14HX c14hxLIZ;
        this.LIZ = configMode;
        C561660Lth c561660Lth = C561660Lth.LIZIZ;
        C20280914Hc c20280914Hc = (C20280914Hc) c561660Lth.LIZLLL("tabbar_skin_config");
        if (c20280914Hc != null) {
            c14hxLIZ = c20280914Hc.LIZ(configMode);
        } else {
            c14hxLIZ = null;
        }
        this.LIZIZ = c14hxLIZ;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 164));
        this.LIZLLL = lazy;
        this.LJ = new LinkedHashSet();
        this.LJFF = C1312880k9z.LIZIZ.LIZLLL();
        c561660Lth.LIZIZ((InterfaceC561550LtW) lazy.getValue());
    }

    @Override // X.InterfaceC20281814Hl
    public final boolean LJIIIIZZ(boolean z) {
        C14HY c14hyLJ;
        C14HY c14hyLJ2;
        if (z) {
            C14HX c14hx = this.LIZJ;
            if (c14hx != null && c14hx.LIZIZ()) {
                this.LJ.clear();
                C14HX c14hx2 = this.LIZIZ;
                if (c14hx2 != null) {
                    c14hyLJ = c14hx2.LJ();
                } else {
                    c14hyLJ = null;
                }
                C14HX c14hx3 = this.LIZJ;
                if (c14hx3 != null) {
                    c14hyLJ2 = c14hx3.LJ();
                } else {
                    c14hyLJ2 = null;
                }
                this.LJII = !Intrinsics.areEqual(c14hyLJ, c14hyLJ2);
                this.LIZIZ = this.LIZJ;
                this.LIZJ = null;
            }
            C14HX c14hx4 = this.LIZIZ;
            if (c14hx4 != null && c14hx4.LIZIZ()) {
                this.LJFF = C1312880k9z.LIZIZ.LIZLLL();
                this.LJI = 1;
                this.LJIIL = false;
            }
        }
        C14HX c14hx5 = this.LIZIZ;
        if (c14hx5 != null && c14hx5.LJII(this.LJFF)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    @Override // X.InterfaceC20281814Hl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.C14FI r11) {
        /*
            r10 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            android.graphics.drawable.LayerDrawable r3 = r10.LJIIIIZZ
            if (r3 == 0) goto L19
            android.graphics.drawable.LayerDrawable r2 = r10.LJIIIZ
            if (r2 == 0) goto L19
            java.util.HashMap<java.lang.String, android.graphics.Bitmap> r1 = r10.LJIIJ
            if (r1 == 0) goto L19
            java.util.HashMap<java.lang.String, android.graphics.Bitmap> r0 = r10.LJIIJJI
            if (r0 == 0) goto L19
            r11.LIZ(r3, r2, r1, r0)
            return
        L19:
            r10.LJIILJJIL = r11
            X.14HX r0 = r10.LIZIZ
            java.lang.String r4 = "BottomSkin"
            r5 = 0
            if (r0 == 0) goto Lc6
            r6 = 0
            boolean r0 = r10.LJIIIIZZ(r6)
            if (r0 == 0) goto Lc6
            X.14HX r0 = r10.LIZIZ
            if (r0 == 0) goto L7b
            X.14HY r9 = r0.LJ()
            if (r9 == 0) goto L7b
            java.lang.String r3 = r9.LIZJ()
            java.lang.String r8 = ""
            if (r3 != 0) goto L3c
            r3 = r8
        L3c:
            java.lang.String r2 = r9.LIZ()
            if (r2 != 0) goto L43
            r2 = r8
        L43:
            java.lang.String r1 = r9.LIZLLL()
            if (r1 != 0) goto L4a
            r1 = r8
        L4a:
            java.lang.String r0 = r9.LJFF()
            if (r0 != 0) goto L51
            r0 = r8
        L51:
            java.util.Map r7 = X.C14HO.LIZJ(r3, r2, r1, r0)
            java.lang.String r3 = r9.LIZJ()
            if (r3 != 0) goto L5c
            r3 = r8
        L5c:
            java.lang.String r2 = r9.LIZIZ()
            if (r2 != 0) goto L63
            r2 = r8
        L63:
            java.lang.String r1 = r9.LJ()
            if (r1 != 0) goto L6a
            r1 = r8
        L6a:
            java.lang.String r0 = r9.LJI()
            if (r0 == 0) goto L71
            r8 = r0
        L71:
            java.util.Map r0 = X.C14HO.LIZJ(r3, r2, r1, r8)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r7, r0)
            if (r0 != 0) goto L7f
        L7b:
            kotlin.Pair r0 = kotlin.TuplesKt.to(r5, r5)
        L7f:
            java.lang.Object r3 = r0.getFirst()
            java.util.Map r3 = (java.util.Map) r3
            java.lang.Object r2 = r0.getSecond()
            java.util.Map r2 = (java.util.Map) r2
            if (r3 == 0) goto Lb2
            int r0 = r3.size()
            r1 = 3
            if (r0 < r1) goto Lb2
            if (r2 == 0) goto Lb2
            int r0 = r2.size()
            if (r0 < r1) goto Lb2
            boolean r0 = r10.LJIILIIL
            if (r0 == 0) goto La8
            X.1BMi r1 = X.C2207811BMi.LIZIZ
            java.lang.String r0 = "[HomepageBottomSkinManagerOp]isLoading"
            r1.LIZLLL(r4, r0)
            return
        La8:
            r0 = 1
            r10.LJIILIIL = r0
            r10.LJIIIZ(r3, r6)
            r10.LJIIIZ(r2, r0)
            return
        Lb2:
            X.1BMi r1 = X.C2207811BMi.LIZIZ
            java.lang.String r0 = "[HomepageBottomSkinManagerOp]images is null"
            r1.LIZLLL(r4, r0)
            java.lang.Throwable r1 = new java.lang.Throwable
            java.lang.String r0 = "images is null"
            r1.<init>(r0)
            r11.onFailed()
            r10.LJIILJJIL = r5
            return
        Lc6:
            X.1BMi r1 = X.C2207811BMi.LIZIZ
            java.lang.String r0 = "[HomepageBottomSkinManagerOp]loadDrawables >>> config is not valid."
            r1.LIZLLL(r4, r0)
            java.lang.Throwable r1 = new java.lang.Throwable
            java.lang.String r0 = "config is not valid."
            r1.<init>(r0)
            r11.onFailed()
            r10.LJIILJJIL = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.operation.business.lottie.skin.HomepageBottomSkinManagerOp.LJ(X.14FI):void");
    }

    @Override // X.InterfaceC20281814Hl
    public final boolean LIZJ(boolean z, boolean z2) {
        String strLIZLLL;
        String strLIZLLL2;
        if (!LJIIIIZZ(false)) {
            return true;
        }
        C14HX c14hx = this.LIZIZ;
        String strLIZLLL3 = null;
        if (c14hx != null) {
            strLIZLLL = c14hx.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        if (Intrinsics.areEqual(strLIZLLL, "global")) {
            return false;
        }
        C14HX c14hx2 = this.LIZIZ;
        if (c14hx2 != null) {
            strLIZLLL2 = c14hx2.LIZLLL();
        } else {
            strLIZLLL2 = null;
        }
        if (Intrinsics.areEqual(strLIZLLL2, "home") && z) {
            return false;
        }
        C14HX c14hx3 = this.LIZIZ;
        if (c14hx3 != null) {
            strLIZLLL3 = c14hx3.LIZLLL();
        }
        if (Intrinsics.areEqual(strLIZLLL3, "recommend") && z && z2) {
            return false;
        }
        return true;
    }

    public final void LJIIIZ(Map<String, String> map, final boolean z) {
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[HomepageBottomSkinManagerOp]loadDrawables >>> isLight:");
        sb.append(z);
        sb.append(", url : ");
        sb.append(map);
        c2207811BMi.LIZLLL("BottomSkin", StringBuilderCache.release(sb));
        final HashMap map2 = new HashMap();
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            final String str = (String) entry.getKey();
            final String str2 = (String) entry.getValue();
            Lighten.load(new File(str2)).loadBitmap(new DummyImageLoadListener() { // from class: X.14HM
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    String message;
                    C2207811BMi c2207811BMi2 = C2207811BMi.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[HomepageBottomSkinManagerOp]url load failed:");
                    sb2.append(str2);
                    sb2.append(", isLight: ");
                    sb2.append(z);
                    sb2.append(", msg: ");
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                    sb2.append(message);
                    c2207811BMi2.LIZ("BottomSkin", StringBuilderCache.release(sb2));
                    HomepageBottomSkinManagerOp homepageBottomSkinManagerOp = this;
                    homepageBottomSkinManagerOp.LJIILJJIL = null;
                    homepageBottomSkinManagerOp.LJIIJ(str, false);
                    HomepageBottomSkinManagerOp homepageBottomSkinManagerOp2 = this;
                    homepageBottomSkinManagerOp2.LJIIIIZZ = null;
                    homepageBottomSkinManagerOp2.LJIIIZ = null;
                    homepageBottomSkinManagerOp2.LJIIJ = null;
                    homepageBottomSkinManagerOp2.LJIIJJI = null;
                    homepageBottomSkinManagerOp2.LJIILIIL = false;
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    float f;
                    LayerDrawable layerDrawable;
                    HashMap<String, Bitmap> map3;
                    int iLJFF;
                    int iLIZJ;
                    C2207811BMi c2207811BMi2 = C2207811BMi.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[HomepageBottomSkinManagerOp]onComplete:");
                    sb2.append(str2);
                    sb2.append(", key:");
                    sb2.append(str);
                    sb2.append(", isLight: ");
                    sb2.append(z);
                    c2207811BMi2.LIZLLL("BottomSkin", StringBuilderCache.release(sb2));
                    if (bitmap != null) {
                        map2.put(str, bitmap);
                        HomepageBottomSkinManagerOp homepageBottomSkinManagerOp = this;
                        HashMap<String, Bitmap> map4 = map2;
                        boolean z2 = z;
                        homepageBottomSkinManagerOp.getClass();
                        if (map4.size() != 3) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("[HomepageBottomSkinManagerOp]checkDrawables return, currentSize:");
                            sb3.append(map4.size());
                            sb3.append(", targetSize:3, isLight: ");
                            sb3.append(z2);
                            c2207811BMi2.LIZLLL("BottomSkin", StringBuilderCache.release(sb3));
                            return;
                        }
                        Bitmap bitmap2 = map4.get("bg");
                        if (bitmap2 == null) {
                            return;
                        }
                        C1675120taF c1675120taF = new C1675120taF(bitmap2);
                        Bitmap bitmap3 = map4.get("left");
                        if (bitmap3 == null) {
                            return;
                        }
                        C1675120taF c1675120taF2 = new C1675120taF(bitmap3);
                        Bitmap bitmap4 = map4.get("right");
                        if (bitmap4 == null) {
                            return;
                        }
                        LayerDrawable layerDrawable2 = new LayerDrawable(new C1675120taF[]{c1675120taF, c1675120taF2, new C1675120taF(bitmap4)});
                        int i = C14HE.LJIIL;
                        C14HE c14he = C920003bv.LIZ;
                        Boolean bool = Boolean.TRUE;
                        c14he.getClass();
                        int iDp2px = UnitUtils.dp2px(C14HE.LJIIIIZZ(bool));
                        layerDrawable2.setLayerGravity(1, 8388611);
                        int width = bitmap3.getWidth();
                        int height = bitmap3.getHeight();
                        float f2 = 0.0f;
                        if (height <= 0) {
                            f = 0.0f;
                        } else {
                            f = width * (iDp2px / height);
                        }
                        int i2 = (int) f;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("[HomepageBottomSkinManagerOp]left width: ");
                        sb4.append(i2);
                        sb4.append(", height: ");
                        sb4.append(iDp2px);
                        String strRelease = StringBuilderCache.release(sb4);
                        if (!HpHomeLogPerformanceOptExp.LIZ()) {
                            PLog.LJFF("BottomSkin", strRelease);
                        }
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("[HomepageBottomSkinManagerOp]left width: ");
                        sb5.append(bitmap3.getHeight());
                        sb5.append(", height: ");
                        sb5.append(bitmap3.getWidth());
                        String strRelease2 = StringBuilderCache.release(sb5);
                        if (!HpHomeLogPerformanceOptExp.LIZ()) {
                            PLog.LJFF("BottomSkin", strRelease2);
                        }
                        layerDrawable2.setLayerHeight(1, iDp2px);
                        layerDrawable2.setLayerWidth(1, i2);
                        if (HpTabBarSkinPaddingDeviceTypeExp.LIZ()) {
                            C14HX c14hx = homepageBottomSkinManagerOp.LIZIZ;
                            if (c14hx != null) {
                                iLIZJ = c14hx.LIZJ();
                            } else {
                                iLIZJ = 0;
                            }
                            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iLIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            layerDrawable = layerDrawable2;
                            layerDrawable2.setLayerInset(1, iRoundToInt, 0, 0, 0);
                        } else {
                            layerDrawable = layerDrawable2;
                        }
                        layerDrawable.setLayerGravity(2, 8388613);
                        int width2 = bitmap4.getWidth();
                        int height2 = bitmap4.getHeight();
                        if (height2 > 0) {
                            f2 = width2 * (iDp2px / height2);
                        }
                        int i3 = (int) f2;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("[HomepageBottomSkinManagerOp]right width: ");
                        sb6.append(i3);
                        sb6.append(", height: ");
                        sb6.append(iDp2px);
                        String strRelease3 = StringBuilderCache.release(sb6);
                        if (!HpHomeLogPerformanceOptExp.LIZ()) {
                            PLog.LJFF("BottomSkin", strRelease3);
                        }
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("[HomepageBottomSkinManagerOp]right width: ");
                        sb7.append(bitmap4.getHeight());
                        sb7.append(", height: ");
                        sb7.append(bitmap4.getWidth());
                        String strRelease4 = StringBuilderCache.release(sb7);
                        if (!HpHomeLogPerformanceOptExp.LIZ()) {
                            PLog.LJFF("BottomSkin", strRelease4);
                        }
                        layerDrawable.setLayerHeight(2, iDp2px);
                        layerDrawable.setLayerWidth(2, i3);
                        if (HpTabBarSkinPaddingDeviceTypeExp.LIZ()) {
                            C14HX c14hx2 = homepageBottomSkinManagerOp.LIZIZ;
                            if (c14hx2 != null) {
                                iLJFF = c14hx2.LJFF();
                            } else {
                                iLJFF = 0;
                            }
                            layerDrawable.setLayerInset(2, 0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iLJFF, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
                        }
                        if (z2) {
                            homepageBottomSkinManagerOp.LJIIJ = map4;
                            homepageBottomSkinManagerOp.LJIIIIZZ = layerDrawable;
                        } else {
                            homepageBottomSkinManagerOp.LJIIJJI = map4;
                            homepageBottomSkinManagerOp.LJIIIZ = layerDrawable;
                        }
                        HashMap<String, Bitmap> map5 = homepageBottomSkinManagerOp.LJIIJ;
                        if (map5 == null || (map3 = homepageBottomSkinManagerOp.LJIIJJI) == null) {
                            return;
                        }
                        C14FI c14fi = homepageBottomSkinManagerOp.LJIILJJIL;
                        if (c14fi == null) {
                            c2207811BMi2.LIZLLL("BottomSkin", "[HomepageBottomSkinManagerOp]listener is null");
                        } else {
                            c14fi.LIZ(homepageBottomSkinManagerOp.LJIIIIZZ, homepageBottomSkinManagerOp.LJIIIZ, map5, map3);
                        }
                        homepageBottomSkinManagerOp.LJIIIIZZ = null;
                        homepageBottomSkinManagerOp.LJIIIZ = null;
                        homepageBottomSkinManagerOp.LJIIJ = null;
                        homepageBottomSkinManagerOp.LJIIJJI = null;
                        homepageBottomSkinManagerOp.LJIIJ(null, true);
                        homepageBottomSkinManagerOp.LJIILJJIL = null;
                        c2207811BMi2.LIZLLL("BottomSkin", "[HomepageBottomSkinManagerOp]clear");
                        homepageBottomSkinManagerOp.LJIILIIL = false;
                        return;
                    }
                    this.LJIILJJIL = null;
                }
            });
        }
    }

    public final void LJIIJ(String str, boolean z) {
        String str2;
        C14HY c14hyLJ;
        if (this.LJIIL) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("status", str2);
        linkedHashMap.put("is_from_hamb", ProfileManager.VERSION);
        linkedHashMap.put("tab_bar_mode", this.LIZ.getValue());
        String str3 = "";
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("empty_resources_path", str);
        linkedHashMap.put("reload_type", String.valueOf(this.LJI));
        C14HX c14hx = this.LIZIZ;
        if (c14hx != null && (c14hyLJ = c14hx.LJ()) != null) {
            String strLIZJ = c14hyLJ.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            linkedHashMap.put("gecko_channel", strLIZJ);
            String strLJ = c14hyLJ.LJ();
            if (strLJ == null) {
                strLJ = "";
            }
            linkedHashMap.put("left_light_path", strLJ);
            String strLJI = c14hyLJ.LJI();
            if (strLJI == null) {
                strLJI = "";
            }
            linkedHashMap.put("right_light_path", strLJI);
            String strLIZIZ = c14hyLJ.LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            linkedHashMap.put("background_light_path", strLIZIZ);
            String strLIZ = c14hyLJ.LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            linkedHashMap.put("background_dark_path", strLIZ);
            String strLIZLLL = c14hyLJ.LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            linkedHashMap.put("left_dark_path", strLIZLLL);
            String strLJFF = c14hyLJ.LJFF();
            if (strLJFF != null) {
                str3 = strLJFF;
            }
            linkedHashMap.put("right_dark_path", str3);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("bottom_bar_skin_switch_new", linkedHashMap, "com.ss.android.ugc.aweme.homepage.operation.business.lottie.skin.HomepageBottomSkinManagerOp", "com.ss.android.ugc.aweme.homepage.operation.business.lottie.skin.HomepageBottomSkinManagerOp", "monitor", "(ZLjava/lang/String;)V", "0");
        C2207811BMi.LIZIZ.LIZLLL("BottomSkin", "[HomepageBottomSkinManagerOp]monitor bottom_bar_skin_switch_new: " + linkedHashMap);
        this.LJIIL = true;
    }
}
