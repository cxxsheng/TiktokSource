package com.lynx.canvas;

import X.C1765950vwk;
import X.InterfaceC1673770tY4;
import android.content.res.AssetManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes30.dex */
public class CanvasFontRegistry {
    public static volatile CanvasFontRegistry mInstance;
    public final ArrayList<C1765950vwk> mFontInfoCache = new ArrayList<>();
    public boolean mNativeReady = false;
    public final HashSet<InterfaceC1673770tY4> mFontLazyProviders = new HashSet<>();

    private native void nativeOnRegisterFontLazyProvider();

    private native boolean nativeRegisterFont(String str, String str2, int i, int i2);

    public static void onNativeReady() {
        GetInstance().syncFontCacheOnNativeReady();
    }

    public static void onNativeFirstUseComplexLayout() {
        Krypton.inst().loadLibrary("kryptoni18n", true);
    }

    public HashSet<InterfaceC1673770tY4> copyLazyProviders() {
        HashSet<InterfaceC1673770tY4> hashSet;
        synchronized (this) {
            hashSet = new HashSet<>(this.mFontLazyProviders);
        }
        return hashSet;
    }

    public static CanvasFontRegistry GetInstance() {
        if (mInstance == null) {
            synchronized (CanvasFontRegistry.class) {
                if (mInstance == null) {
                    mInstance = new CanvasFontRegistry();
                }
            }
        }
        return mInstance;
    }

    public static AssetManager getAssetManager() {
        Krypton kryptonInst = Krypton.inst();
        try {
            if (kryptonInst.LIZ) {
                return kryptonInst.LIZJ.getAssets();
            }
            return null;
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getAssetManager error ");
            sb.append(th.toString());
            KryptonLLog.i("CanvasFontRegistry", StringBuilderCache.release(sb));
            return null;
        }
    }

    private void syncFontCacheOnNativeReady() {
        synchronized (this) {
            if (this.mNativeReady) {
                return;
            }
            this.mNativeReady = true;
            Iterator<C1765950vwk> it = this.mFontInfoCache.iterator();
            while (it.hasNext()) {
                C1765950vwk next = it.next();
                nativeRegisterFont(next.LIZ, next.LIZIZ, next.LIZJ, next.LIZLLL);
            }
            this.mFontInfoCache.clear();
            if (this.mFontLazyProviders.size() > 0) {
                nativeOnRegisterFontLazyProvider();
            }
        }
    }

    public void registerFontLazyProvider(InterfaceC1673770tY4 interfaceC1673770tY4) {
        if (interfaceC1673770tY4 == null) {
            return;
        }
        synchronized (this) {
            this.mFontLazyProviders.add(interfaceC1673770tY4);
            KryptonLLog.i("CanvasFontRegistry", "register font lazy provider");
            if (this.mNativeReady) {
                nativeOnRegisterFontLazyProvider();
            }
        }
    }

    public static String getLocalFontUrlFromPlatformProvider(String str, int i, int i2) {
        Iterator<InterfaceC1673770tY4> it = GetInstance().copyLazyProviders().iterator();
        while (it.hasNext()) {
            String strLIZ = it.next().LIZ(str);
            if (strLIZ != null && strLIZ.length() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getLocalFontUrlByFamilyName ");
                sb.append(str);
                sb.append(" success ");
                sb.append(strLIZ);
                KryptonLLog.i("CanvasFontRegistry", StringBuilderCache.release(sb));
                return strLIZ;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getLocalFontUrlByFamilyName ");
        sb2.append(str);
        sb2.append(" not found ");
        KryptonLLog.i("CanvasFontRegistry", StringBuilderCache.release(sb2));
        return "";
    }

    public boolean registerFont(String str, String str2, int i, int i2) {
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0 && i >= 0 && i2 >= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("registerFont ");
            sb.append(str);
            KryptonLLog.i("CanvasFontRegistry", StringBuilderCache.release(sb));
            synchronized (this) {
                if (this.mNativeReady) {
                    return nativeRegisterFont(str, str2, i, i2);
                }
                C1765950vwk c1765950vwk = new C1765950vwk();
                c1765950vwk.LIZ = str;
                c1765950vwk.LIZIZ = str2;
                c1765950vwk.LIZJ = i;
                c1765950vwk.LIZLLL = i2;
                this.mFontInfoCache.add(c1765950vwk);
                return true;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("registerFont ");
        sb2.append(str);
        sb2.append(" param error");
        KryptonLLog.e("CanvasFontRegistry", StringBuilderCache.release(sb2));
        return false;
    }
}
