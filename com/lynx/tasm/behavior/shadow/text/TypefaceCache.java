package com.lynx.tasm.behavior.shadow.text;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.fontface.FontFaceManager;
import com.lynx.tasm.utils.FontFaceParser;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes46.dex */
public class TypefaceCache {
    public static final Map<String, Typeface[]> sFontFamilyCache = new HashMap();
    public static final Map<Typeface, Typeface[]> sTypefaceCache = new HashMap();
    public static final String[] sFileExtensions = {"", "_bold", "_italic", "_bold_italic"};
    public static final String[] sFileSuffixes = {".ttf", ".otf"};
    public static ConcurrentHashMap<String, AssetsFontCache> mAssetFontCache = new ConcurrentHashMap<>();
    public static final List<LazyProvider> sLazyProviders = new ArrayList();

    public interface LazyProvider {
        Typeface getTypeface(String str, int i);
    }

    /* loaded from: classes21.dex */
    public interface TypefaceListener {
        void onTypefaceUpdate(Typeface typeface, int i);
    }

    public static class AssetsFontCache {
        public Typeface mTypeface;

        public AssetsFontCache(Typeface typeface) {
            this.mTypeface = typeface;
        }
    }

    public static synchronized boolean containsTypeface(String str) {
        return sFontFamilyCache.containsKey(str);
    }

    public static synchronized void removeLazyProvider(LazyProvider lazyProvider) {
        sLazyProviders.remove(lazyProvider);
    }

    public static synchronized void addLazyProvider(LazyProvider lazyProvider) {
        if (lazyProvider == null) {
            return;
        }
        sLazyProviders.add(lazyProvider);
    }

    public static synchronized void removePreRegisteredFontCache(String str) {
        if (str == null) {
            sFontFamilyCache.clear();
        } else {
            sFontFamilyCache.remove(str);
        }
    }

    public static void cacheFullStyleTypefacesFromFile(String str, String str2) {
        int i = 0;
        do {
            cacheTypefaceFromFile(str, i, str2);
            i++;
        } while (i < 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized boolean containsTypeface(java.lang.String r2, int r3) {
        /*
            java.lang.Class<com.lynx.tasm.behavior.shadow.text.TypefaceCache> r1 = com.lynx.tasm.behavior.shadow.text.TypefaceCache.class
            monitor-enter(r1)
            java.util.Map<java.lang.String, android.graphics.Typeface[]> r0 = com.lynx.tasm.behavior.shadow.text.TypefaceCache.sFontFamilyCache     // Catch: java.lang.Throwable -> L16
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> L16
            android.graphics.Typeface[] r0 = (android.graphics.Typeface[]) r0     // Catch: java.lang.Throwable -> L16
            if (r0 == 0) goto L13
            r0 = r0[r3]     // Catch: java.lang.Throwable -> L16
            if (r0 == 0) goto L13
            r0 = 1
            goto L14
        L13:
            r0 = 0
        L14:
            monitor-exit(r1)
            return r0
        L16:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.shadow.text.TypefaceCache.containsTypeface(java.lang.String, int):boolean");
    }

    public static synchronized Typeface getCachedTypeface(String str, int i) {
        Typeface typeface;
        Typeface typeface2;
        Typeface[] typefaceArr = sFontFamilyCache.get(str);
        if (typefaceArr != null && (typeface2 = typefaceArr[i]) != null) {
            return typeface2;
        }
        for (LazyProvider lazyProvider : sLazyProviders) {
            if (lazyProvider != null && (typeface = lazyProvider.getTypeface(str, i)) != null) {
                cacheTypeface(str, i, typeface);
                return typeface;
            }
        }
        return null;
    }

    public static synchronized Typeface getTypeface(Typeface typeface, int i) {
        if (typeface == null) {
            return Typeface.defaultFromStyle(i);
        }
        Map<Typeface, Typeface[]> map = sTypefaceCache;
        Typeface[] typefaceArr = map.get(typeface);
        if (typefaceArr == null) {
            typefaceArr = new Typeface[4];
            typefaceArr[typeface.getStyle()] = typeface;
        } else {
            Typeface typeface2 = typefaceArr[i];
            if (typeface2 != null) {
                return typeface2;
            }
        }
        Typeface typefaceCreate = Typeface.create(typeface, i);
        typefaceArr[i] = typefaceCreate;
        map.put(typefaceCreate, typefaceArr);
        return typefaceCreate;
    }

    public static void cacheFullStyleTypefacesFromAssets(AssetManager assetManager, String str, String str2) {
        int i = 0;
        do {
            cacheTypefaceFromAssets(assetManager, str, i, str2);
            i++;
        } while (i < 4);
    }

    public static synchronized void cacheTypeface(String str, int i, Typeface typeface) {
        Map<String, Typeface[]> map = sFontFamilyCache;
        Typeface[] typefaceArr = map.get(str);
        if (typefaceArr == null) {
            typefaceArr = new Typeface[4];
            map.put(str, typefaceArr);
        }
        typefaceArr[i] = typeface;
        sTypefaceCache.put(typeface, typefaceArr);
    }

    public static void cacheTypefaceFromFile(String str, int i, String str2) {
        TraceEvent.beginSection("text.TypefaceCache.cacheTypefaceFromFile");
        Typeface typefaceFromFile = getTypefaceFromFile(str, i, str2);
        if (typefaceFromFile != null) {
            cacheTypeface(str, i, typefaceFromFile);
        }
        TraceEvent.endSection("text.TypefaceCache.cacheTypefaceFromFile");
    }

    public static synchronized Typeface getTypeface(LynxContext lynxContext, String str, int i) {
        for (String str2 : str.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
            String strTrim = FontFaceParser.trim(str2);
            if (!TextUtils.isEmpty(strTrim)) {
                Typeface cachedTypeface = getCachedTypeface(strTrim, i);
                if (cachedTypeface == null) {
                    Typeface typeface = FontFaceManager.getInstance().getTypeface(lynxContext, strTrim, i, null);
                    if (typeface != null) {
                        return typeface;
                    }
                } else {
                    return cachedTypeface;
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Can't not find typeface for fontFamily: ");
        sb.append(str);
        sb.append(" in lynx.");
        LLog.v("TypefaceCache", StringBuilderCache.release(sb));
        return null;
    }

    public static Typeface getTypefaceFromFile(String str, int i, String str2) {
        String[] strArr = sFileExtensions;
        String str3 = strArr[i];
        StringBuilder sb = new StringBuilder(32);
        sb.append(str2);
        String str4 = "/";
        if (str2.endsWith("/") || str2.equals("")) {
            str4 = "";
        }
        sb.append(str4);
        sb.append(str);
        sb.append(str3);
        int length = sb.length();
        for (String str5 : strArr) {
            sb.append(str5);
            try {
                return GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(sb.toString());
            } catch (RuntimeException e) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Exception happens whe cacheTypefaceFromFile with message ");
                sb2.append(e.getMessage());
                LLog.w("TypefaceCache", StringBuilderCache.release(sb2));
                sb.setLength(length);
            }
        }
        return null;
    }

    public static void cacheTypefaceFromAssets(AssetManager assetManager, String str, int i, String str2) {
        Typeface typefaceFromAssets = getTypefaceFromAssets(assetManager, str, i, str2);
        if (typefaceFromAssets != null) {
            cacheTypeface(str, i, typefaceFromAssets);
        }
    }

    public static Typeface getTypefaceFromAssets(AssetManager assetManager, String str, int i, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(str2);
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        if (mAssetFontCache.containsKey(strRelease)) {
            return mAssetFontCache.get(strRelease).mTypeface;
        }
        String str3 = sFileExtensions[i];
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append(str2);
        String str4 = "/";
        if (str2.endsWith("/") || str2.equals("")) {
            str4 = "";
        }
        sb2.append(str4);
        sb2.append(str);
        sb2.append(str3);
        int length = sb2.length();
        for (String str5 : sFileSuffixes) {
            String string = sb2.toString();
            if (!string.endsWith(str5)) {
                sb2.append(str5);
                string = sb2.toString();
            }
            try {
                Typeface typefaceCreateFromAsset = Typeface.createFromAsset(assetManager, string);
                mAssetFontCache.put(strRelease, new AssetsFontCache(typefaceCreateFromAsset));
                return typefaceCreateFromAsset;
            } catch (RuntimeException e) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Exception happens whe cacheTypefaceFromAssets with message ");
                sb3.append(e.getMessage());
                LLog.w("TypefaceCache", StringBuilderCache.release(sb3));
                sb2.setLength(length);
            }
        }
        mAssetFontCache.put(strRelease, new AssetsFontCache(null));
        return null;
    }
}
