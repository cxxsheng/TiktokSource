package com.sina.weibo.sdk.utils;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.StateSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;

/* loaded from: classes43.dex */
public class ResourceManager {
    public static final String TAG = ResourceManager.class.getName();
    public static final String[] PRE_INSTALL_DRAWBLE_PATHS = {"drawable-xxhdpi", "drawable-xhdpi", "drawable-hdpi", "drawable-mdpi", "drawable-ldpi", "drawable"};

    public static Locale getLanguage() {
        Locale locale = Locale.getDefault();
        if (Locale.SIMPLIFIED_CHINESE.equals(locale) || Locale.TRADITIONAL_CHINESE.equals(locale) || (locale.getLanguage().equals("zh") && (locale.getCountry().contains("CN") || locale.getCountry().contains("TW")))) {
            return locale;
        }
        return Locale.ENGLISH;
    }

    public static String getCurrentDpiFolder(Context context) {
        int i = context.getResources().getDisplayMetrics().densityDpi;
        if (i <= 120) {
            return "drawable-ldpi";
        }
        if (i <= 160) {
            return "drawable-mdpi";
        }
        if (i <= 240) {
            return "drawable-hdpi";
        }
        if (i <= 320) {
            return "drawable-xhdpi";
        }
        return "drawable-xxhdpi";
    }

    public static Drawable getDrawable(Context context, String str) {
        return getDrawableFromAssert(context, getAppropriatePathOfDrawable(context, str), false);
    }

    public static Drawable getNinePatchDrawable(Context context, String str) {
        return getDrawableFromAssert(context, getAppropriatePathOfDrawable(context, str), true);
    }

    public static int dp2px(Context context, int i) {
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5d);
    }

    public static ColorStateList createColorStateList(int i, int i2) {
        return new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[]{R.attr.state_selected}, new int[]{R.attr.state_focused}, StateSet.WILD_CARD}, new int[]{i2, i2, i2, i});
    }

    public static Drawable extractDrawable(Context context, String str) throws IOException {
        InputStream inputStreamOpen = context.getAssets().open(str);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        TypedValue typedValue = new TypedValue();
        typedValue.density = displayMetrics.densityDpi;
        Drawable drawableCreateFromResourceStream = Drawable.createFromResourceStream(context.getResources(), typedValue, inputStreamOpen, str);
        inputStreamOpen.close();
        return drawableCreateFromResourceStream;
    }

    public static String readCountryFromAsset(Context context, String str) throws IOException {
        String str2 = "";
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            if (inputStreamOpen == null) {
                return "";
            }
            DataInputStream dataInputStream = new DataInputStream(inputStreamOpen);
            byte[] bArr = new byte[dataInputStream.available()];
            dataInputStream.read(bArr);
            String str3 = new String(bArr, "UTF-8");
            try {
                inputStreamOpen.close();
                return str3;
            } catch (IOException e) {
                e = e;
                str2 = str3;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return str2;
            }
        } catch (IOException e2) {
            e = e2;
        }
    }

    public static boolean isFileExisted(Context context, String str) throws IOException {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        InputStream inputStreamOpen = null;
        try {
            try {
                inputStreamOpen = context.getAssets().open(str);
                String str2 = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("file [");
                sb.append(str);
                sb.append("] existed");
                LogUtil.d(str2, StringBuilderCache.release(sb));
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                        return true;
                    } catch (IOException e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return true;
                    }
                }
                return true;
            } catch (IOException unused) {
                String str3 = TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("file [");
                sb2.append(str);
                sb2.append("] NOT existed");
                LogUtil.d(str3, StringBuilderCache.release(sb2));
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                        return false;
                    } catch (IOException e2) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        return false;
                    }
                }
                return false;
            }
        } catch (Throwable th) {
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                    throw th;
                } catch (IOException e3) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    throw th;
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0077, code lost:
    
        if (r4 < 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007d, code lost:
    
        if (r4 > 0) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String getAppropriatePathOfDrawable(android.content.Context r9, java.lang.String r10) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r10)
            r8 = 0
            if (r0 == 0) goto Lf
            java.lang.String r1 = com.sina.weibo.sdk.utils.ResourceManager.TAG
            java.lang.String r0 = "id is NOT correct!"
            com.sina.weibo.sdk.utils.LogUtil.e(r1, r0)
            return r8
        Lf:
            java.lang.String r7 = getCurrentDpiFolder(r9)
            java.lang.String r1 = com.sina.weibo.sdk.utils.ResourceManager.TAG
            java.lang.String r0 = "find Appropriate path..."
            com.sina.weibo.sdk.utils.LogUtil.d(r1, r0)
            r4 = 0
            r5 = -1
            r6 = -1
        L1d:
            java.lang.String[] r3 = com.sina.weibo.sdk.utils.ResourceManager.PRE_INSTALL_DRAWBLE_PATHS
            int r0 = r3.length
            java.lang.String r2 = "/"
            if (r4 >= r0) goto L4f
            r0 = r3[r4]
            boolean r0 = r0.equals(r7)
            if (r0 == 0) goto L2d
            r5 = r4
        L2d:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r0 = r3[r4]
            r1.append(r0)
            r1.append(r2)
            r1.append(r10)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            boolean r0 = isFileExisted(r9, r1)
            if (r0 == 0) goto L4c
            if (r5 != r4) goto L49
            return r1
        L49:
            if (r5 >= 0) goto L50
            r6 = r4
        L4c:
            int r4 = r4 + 1
            goto L1d
        L4f:
            r4 = -1
        L50:
            java.lang.String r1 = "Not find the appropriate path for drawable"
            if (r6 <= 0) goto L7b
            if (r4 <= 0) goto L77
            int r0 = r5 - r4
            int r1 = java.lang.Math.abs(r0)
            int r5 = r5 - r6
            int r0 = java.lang.Math.abs(r5)
            if (r1 > r0) goto L79
        L63:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r0 = r3[r4]
            r1.append(r0)
            r1.append(r2)
            r1.append(r10)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        L77:
            if (r4 >= 0) goto L80
        L79:
            r4 = r6
            goto L63
        L7b:
            if (r6 >= 0) goto L80
            if (r4 <= 0) goto L80
            goto L63
        L80:
            java.lang.String r0 = com.sina.weibo.sdk.utils.ResourceManager.TAG
            com.sina.weibo.sdk.utils.LogUtil.e(r0, r1)
            java.lang.String r0 = com.sina.weibo.sdk.utils.ResourceManager.TAG
            com.sina.weibo.sdk.utils.LogUtil.e(r0, r1)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sina.weibo.sdk.utils.ResourceManager.getAppropriatePathOfDrawable(android.content.Context, java.lang.String):java.lang.String");
    }

    public static View extractView(Context context, String str, ViewGroup viewGroup) throws IOException {
        return ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(context.getAssets().openXmlResourceParser(str), viewGroup);
    }

    public static StateListDrawable createStateListDrawable(Context context, String str, String str2) {
        Drawable drawable;
        Drawable drawable2;
        if (str.indexOf(".9") > -1) {
            drawable = getNinePatchDrawable(context, str);
        } else {
            drawable = getDrawable(context, str);
        }
        if (str2.indexOf(".9") > -1) {
            drawable2 = getNinePatchDrawable(context, str2);
        } else {
            drawable2 = getDrawable(context, str2);
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, drawable2);
        stateListDrawable.addState(new int[]{R.attr.state_selected}, drawable2);
        stateListDrawable.addState(new int[]{R.attr.state_focused}, drawable2);
        stateListDrawable.addState(StateSet.WILD_CARD, drawable);
        return stateListDrawable;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x005f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.drawable.Drawable getDrawableFromAssert(android.content.Context r10, java.lang.String r11, boolean r12) throws java.lang.Throwable {
        /*
            android.content.res.AssetManager r0 = r10.getAssets()
            r9 = 0
            java.io.InputStream r3 = r0.open(r11)     // Catch: java.lang.Throwable -> L53 java.io.IOException -> L55
            if (r3 == 0) goto L4d
            android.graphics.Bitmap r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(r3)     // Catch: java.io.IOException -> L4a java.lang.Throwable -> L5b
            android.content.res.Resources r0 = r10.getResources()     // Catch: java.io.IOException -> L4a java.lang.Throwable -> L5b
            android.util.DisplayMetrics r2 = r0.getDisplayMetrics()     // Catch: java.io.IOException -> L4a java.lang.Throwable -> L5b
            if (r12 == 0) goto L3b
            android.content.res.Resources r0 = r10.getResources()     // Catch: java.io.IOException -> L4a java.lang.Throwable -> L5b
            android.content.res.Configuration r1 = r0.getConfiguration()     // Catch: java.io.IOException -> L4a java.lang.Throwable -> L5b
            android.content.res.Resources r5 = new android.content.res.Resources     // Catch: java.io.IOException -> L4a java.lang.Throwable -> L5b
            android.content.res.AssetManager r0 = r10.getAssets()     // Catch: java.io.IOException -> L4a java.lang.Throwable -> L5b
            r5.<init>(r0, r2, r1)     // Catch: java.io.IOException -> L4a java.lang.Throwable -> L5b
            android.graphics.drawable.NinePatchDrawable r4 = new android.graphics.drawable.NinePatchDrawable     // Catch: java.io.IOException -> L4a java.lang.Throwable -> L5b
            byte[] r7 = r6.getNinePatchChunk()     // Catch: java.io.IOException -> L4a java.lang.Throwable -> L5b
            android.graphics.Rect r8 = new android.graphics.Rect     // Catch: java.io.IOException -> L4a java.lang.Throwable -> L5b
            r0 = 0
            r8.<init>(r0, r0, r0, r0)     // Catch: java.io.IOException -> L4a java.lang.Throwable -> L5b
            r4.<init>(r5, r6, r7, r8, r9)     // Catch: java.io.IOException -> L4a java.lang.Throwable -> L5b
            r9 = r4
            goto L4d
        L3b:
            int r0 = r2.densityDpi     // Catch: java.io.IOException -> L4a java.lang.Throwable -> L5b
            r6.setDensity(r0)     // Catch: java.io.IOException -> L4a java.lang.Throwable -> L5b
            android.graphics.drawable.BitmapDrawable r1 = new android.graphics.drawable.BitmapDrawable     // Catch: java.io.IOException -> L4a java.lang.Throwable -> L5b
            android.content.res.Resources r0 = r10.getResources()     // Catch: java.io.IOException -> L4a java.lang.Throwable -> L5b
            r1.<init>(r0, r6)     // Catch: java.io.IOException -> L4a java.lang.Throwable -> L5b
            goto L4c
        L4a:
            r0 = move-exception
            goto L57
        L4c:
            r9 = r1
        L4d:
            if (r3 == 0) goto L72
            r3.close()     // Catch: java.io.IOException -> L6e
            return r9
        L53:
            r1 = move-exception
            goto L5d
        L55:
            r0 = move-exception
            r3 = r9
        L57:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L5b
            goto L68
        L5b:
            r1 = move-exception
            r9 = r3
        L5d:
            if (r9 == 0) goto L67
            r9.close()     // Catch: java.io.IOException -> L63
            throw r1
        L63:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L67:
            throw r1
        L68:
            if (r3 == 0) goto L72
            r3.close()     // Catch: java.io.IOException -> L6e
            return r9
        L6e:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L72:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sina.weibo.sdk.utils.ResourceManager.getDrawableFromAssert(android.content.Context, java.lang.String, boolean):android.graphics.drawable.Drawable");
    }

    public static String getString(Context context, String str, String str2, String str3) {
        Locale language = getLanguage();
        if (Locale.SIMPLIFIED_CHINESE.equals(language) || ("zh".equals(language.getLanguage()) && language.getCountry().contains("CN"))) {
            return str2;
        }
        if (Locale.TRADITIONAL_CHINESE.equals(language) || ("zh".equals(language.getLanguage()) && language.getCountry().contains("TW"))) {
            return str3;
        }
        return str;
    }

    public static StateListDrawable createStateListDrawable(Context context, String str, String str2, String str3) {
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        if (str.indexOf(".9") > -1) {
            drawable = getNinePatchDrawable(context, str);
        } else {
            drawable = getDrawable(context, str);
        }
        if (str3.indexOf(".9") > -1) {
            drawable2 = getNinePatchDrawable(context, str3);
        } else {
            drawable2 = getDrawable(context, str3);
        }
        if (str2.indexOf(".9") > -1) {
            drawable3 = getNinePatchDrawable(context, str2);
        } else {
            drawable3 = getDrawable(context, str2);
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, drawable3);
        stateListDrawable.addState(new int[]{R.attr.state_selected}, drawable3);
        stateListDrawable.addState(new int[]{R.attr.state_focused}, drawable3);
        stateListDrawable.addState(new int[]{R.attr.enabled}, drawable2);
        stateListDrawable.addState(StateSet.WILD_CARD, drawable);
        return stateListDrawable;
    }
}
