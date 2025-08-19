package com.bytedance.pangle.res;

import O.O;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Movie;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.util.g;
import com.bytedance.pangle.util.j;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ActivityLancet;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.InputStream;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes49.dex */
public class PluginResources extends Resources {
    public String pluginPkg;

    @Override // android.content.res.Resources
    public XmlResourceParser getAnimation(int i) {
        try {
            return super.getAnimation(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "gani", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public boolean getBoolean(int i) {
        try {
            return super.getBoolean(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "gboo", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public int getColor(int i) {
        try {
            return INVOKESPECIAL_com_bytedance_pangle_res_PluginResources_com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this, i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "gcol", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public ColorStateList getColorStateList(int i) {
        try {
            return super.getColorStateList(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "getColorStateList", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public float getDimension(int i) {
        try {
            return super.getDimension(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "getDimension", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public int getDimensionPixelOffset(int i) {
        try {
            return super.getDimensionPixelOffset(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "getDimensionPixelOffset", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public int getDimensionPixelSize(int i) {
        try {
            return super.getDimensionPixelSize(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "getDimensionPixelSize", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i) {
        try {
            return super.getDrawable(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "gdra1", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public float getFloat(int i) {
        try {
            return super.getFloat(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "gfl", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public Typeface getFont(int i) {
        try {
            return super.getFont(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "gfon", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public int[] getIntArray(int i) {
        try {
            return super.getIntArray(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "getIntArray", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public int getInteger(int i) {
        try {
            return super.getInteger(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "getInteger", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public XmlResourceParser getLayout(int i) {
        try {
            return super.getLayout(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "getLayout", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public Movie getMovie(int i) {
        try {
            return super.getMovie(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "getMovie", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public String getResourceEntryName(int i) {
        try {
            return super.getResourceEntryName(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "gres2ent1na", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public String getResourceName(int i) {
        try {
            return super.getResourceName(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "gres2na", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public String getResourcePackageName(int i) {
        try {
            return super.getResourcePackageName(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "getResourcePackageName", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public String getResourceTypeName(int i) {
        try {
            return super.getResourceTypeName(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "getResourceTypeName", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public String getString(int i) {
        try {
            return super.getString(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "gstr", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public String[] getStringArray(int i) {
        try {
            return super.getStringArray(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "getStringArray", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public CharSequence getText(int i) {
        try {
            return super.getText(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "gte", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public CharSequence[] getTextArray(int i) {
        try {
            return super.getTextArray(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "getTextArray", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public XmlResourceParser getXml(int i) {
        try {
            return super.getXml(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "getXml", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public TypedArray obtainTypedArray(int i) {
        try {
            return super.obtainTypedArray(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "obtainTypedArray", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public InputStream openRawResource(int i) {
        try {
            return super.openRawResource(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "openRawResource", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public AssetFileDescriptor openRawResourceFd(int i) {
        try {
            return super.openRawResourceFd(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "openRawResourceFd", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    private Resources.NotFoundException handleException(Resources.NotFoundException notFoundException) {
        String str = "Resources#Assets: " + j.b(getAssets());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(notFoundException.getMessage());
        return new Resources.NotFoundException(StringBuilderCache.release(sb));
    }

    public static AssetManager appendHostRes(Resources resources) {
        String strA = g.a(Zeus.getAppApplication());
        String strB = g.b(Zeus.getAppApplication());
        List<String> listB = j.b();
        a aVar = new a();
        AssetManager assets = resources.getAssets();
        AssetManager assets2 = Zeus.getAppApplication().getAssets();
        HashSet hashSet = new HashSet(j.a(assets));
        List<String> listA = j.a(assets2);
        for (String str : listB) {
            if (!hashSet.contains(str)) {
                assets = aVar.a(assets, str, true);
            }
        }
        for (String str2 : listA) {
            if (!isOtherPlugin(str2, strA, strB) && !hashSet.contains(str2) && !listB.contains(str2)) {
                assets = aVar.a(assets, str2, false);
            }
        }
        ZeusLogger.i("Zeus/resources_pangle", O.C("pluginAssets = ", j.b(assets)));
        return assets;
    }

    public PluginResources(Resources resources, String str) {
        super(appendHostRes(resources), resources.getDisplayMetrics(), Zeus.getAppApplication().getResources().getConfiguration());
        this.pluginPkg = str;
    }

    @Override // android.content.res.Resources
    public Drawable getDrawableForDensity(int i, int i2) {
        try {
            return super.getDrawableForDensity(i, i2);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "getDrawableForDensity", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public String getQuantityString(int i, int i2) {
        try {
            return super.getQuantityString(i, i2);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "getQuantityString", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public CharSequence getQuantityText(int i, int i2) {
        try {
            return super.getQuantityText(i, i2);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "getQuantityText", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    public static int INVOKESPECIAL_com_bytedance_pangle_res_PluginResources_com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(Resources resources, int i) throws Resources.NotFoundException {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return super.getColor(i);
        }
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return super.getColor(i);
        }
        int color = super.getColor(i);
        if (ActivityLancet.forceUpdateConfiguration(resources, i, color)) {
            return super.getColor(i);
        }
        return color;
    }

    @Override // android.content.res.Resources
    public int getColor(int i, Resources.Theme theme) {
        try {
            return super.getColor(i, theme);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "gcol", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public ColorStateList getColorStateList(int i, Resources.Theme theme) {
        try {
            return super.getColorStateList(i, theme);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "getColorStateList", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i, Resources.Theme theme) {
        try {
            return super.getDrawable(i, theme);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "gdra1", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public String getString(int i, Object... objArr) {
        try {
            return super.getString(i, objArr);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "gstr", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public CharSequence getText(int i, CharSequence charSequence) {
        try {
            return super.getText(i, charSequence);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "gte", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public InputStream openRawResource(int i, TypedValue typedValue) {
        try {
            return super.openRawResource(i, typedValue);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "openRawResource", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public float getFraction(int i, int i2, int i3) {
        try {
            return super.getFraction(i, i2, i3);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "getFraction", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public void getValue(String str, TypedValue typedValue, boolean z) throws Resources.NotFoundException {
        try {
            super.getValue(str, typedValue, z);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "gva", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public Drawable getDrawableForDensity(int i, int i2, Resources.Theme theme) {
        try {
            return super.getDrawableForDensity(i, i2, theme);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "getDrawableForDensity", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public String getQuantityString(int i, int i2, Object... objArr) {
        try {
            return super.getQuantityString(i, i2, objArr);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "getQuantityString", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    @Override // android.content.res.Resources
    public void getValue(int i, TypedValue typedValue, boolean z) throws Resources.NotFoundException {
        try {
            super.getValue(i, typedValue, z);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "gva", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }

    public static boolean isOtherPlugin(String str, String str2, String str3) {
        String packageResourcePath = Zeus.getAppApplication().getPackageResourcePath();
        if (!TextUtils.isEmpty(str3)) {
            packageResourcePath = packageResourcePath.replaceFirst(str2, str3);
            str = str.replaceFirst(str2, str3);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" ");
        sb.append(packageResourcePath);
        sb.append(" ");
        sb.append(str2);
        sb.append(" ");
        sb.append(str3);
        ZeusLogger.d("Zeus/resources_pangle", StringBuilderCache.release(sb));
        if (TextUtils.equals(str, packageResourcePath) || str.contains("/tinker/patch-")) {
            return false;
        }
        if (TextUtils.isEmpty(str2) || !str.contains(str2)) {
            if (TextUtils.isEmpty(str3) || !str.contains(str3)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // android.content.res.Resources
    public void getValueForDensity(int i, int i2, TypedValue typedValue, boolean z) throws Resources.NotFoundException {
        try {
            super.getValueForDensity(i, i2, typedValue, z);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.res28.PluginResources", "getValueForDensity", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw handleException(e);
        }
    }
}
