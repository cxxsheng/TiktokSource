package com.bytedance.frameworks.plugin.core.res;

import X.C02TL;
import X.C02TM;
import X.C0IS9;
import X.C1276110jCg;
import X.C457700HqP;
import X.C457930Hqm;
import X.C458280HrL;
import X.C458290HrM;
import X.C458540Hrl;
import X.InterfaceC2319991Fko;
import android.content.res.AssetFileDescriptor;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Movie;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.core.MiraResourcesManager;
import com.bytedance.mira.resources.TypedArrayWrapperSynchronizedPool;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ActivityLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes49.dex */
public class MiraResourcesWrapper extends Resources {
    public final InterfaceC2319991Fko mResourceIdVisitor;
    public final Resources mResources;

    private int getHtcBugCompatId(int i) {
        if (i == 67764272) {
            return 25;
        }
        if (i == 67764273) {
            return 3;
        }
        if (i == 67764274) {
            return 25;
        }
        return i == 67764275 ? 10 : 0;
    }

    private boolean isHtcBugCompat(int i) {
        return false;
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i) {
        return com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper_com_ss_android_ugc_aweme_lancet_ApplicationResourcesLancet_getDrawable(this, i);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i, Resources.Theme theme) {
        return com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper_com_ss_android_ugc_aweme_lancet_ApplicationResourcesLancet_getDrawable(this, i, theme);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawableForDensity(int i, int i2) {
        return com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper_com_ss_android_ugc_aweme_lancet_ApplicationResourcesLancet_getDrawableForDensity(this, i, i2);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawableForDensity(int i, int i2, Resources.Theme theme) {
        return com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper_com_ss_android_ugc_aweme_lancet_ApplicationResourcesLancet_getDrawableForDensity(this, i, i2, theme);
    }

    @Override // android.content.res.Resources
    public String getString(int i) {
        return com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper_com_ss_android_ugc_aweme_lancet_ApplicationResourcesLancet_getString(this, i);
    }

    public Resources getResources() {
        return this.mResources;
    }

    @Override // android.content.res.Resources
    public Configuration getConfiguration() {
        return this.mResources.getConfiguration();
    }

    @Override // android.content.res.Resources
    public DisplayMetrics getDisplayMetrics() {
        return this.mResources.getDisplayMetrics();
    }

    public DisplayMetrics getSuperDisplayMetrics() {
        return super.getDisplayMetrics();
    }

    private Resources getGlobalRealResources() {
        MiraResourcesManager.LJ().getClass();
        Resources resourcesLIZJ = MiraResourcesManager.LIZJ();
        if (resourcesLIZJ instanceof MiraResourcesWrapper) {
            return ((MiraResourcesWrapper) resourcesLIZJ).getResources();
        }
        return resourcesLIZJ;
    }

    @Override // android.content.res.Resources
    public String getResourceEntryName(int i) {
        return this.mResources.getResourceEntryName(i);
    }

    @Override // android.content.res.Resources
    public String getResourceName(int i) {
        return this.mResources.getResourceName(i);
    }

    @Override // android.content.res.Resources
    public String getResourcePackageName(int i) {
        return this.mResources.getResourcePackageName(i);
    }

    @Override // android.content.res.Resources
    public String getResourceTypeName(int i) {
        return this.mResources.getResourceTypeName(i);
    }

    private boolean isLetvBugCompat(int i) {
        if (i == 0) {
            "letv".equals(Build.BRAND.toLowerCase());
            return false;
        }
        return false;
    }

    private void notifyResourceIdAccess(int i) {
        InterfaceC2319991Fko interfaceC2319991Fko;
        if (C457700HqP.LIZ().LIZLLL.LJIILL && (interfaceC2319991Fko = this.mResourceIdVisitor) != null) {
            interfaceC2319991Fko.LIZ(i);
        }
    }

    @Override // android.content.res.Resources
    public TypedArray obtainTypedArray(int i) {
        try {
            return this.mResources.obtainTypedArray(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "obtainTypedArray", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            handleException(e);
            return null;
        }
    }

    public MiraResourcesWrapper(Resources resources) throws NoSuchFieldException, SecurityException, IllegalArgumentException {
        super(resources.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
        this.mResources = resources;
        if (C457700HqP.LIZ().LIZLLL.LJIILL) {
            replaceResourcesSynchronizedPool(this);
            this.mResourceIdVisitor = C457700HqP.LIZ().LIZLLL.LJJ;
        } else {
            this.mResourceIdVisitor = null;
        }
    }

    private void replaceResourcesSynchronizedPool(Resources resources) throws NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            TypedArrayWrapperSynchronizedPool typedArrayWrapperSynchronizedPool = new TypedArrayWrapperSynchronizedPool(5, resources);
            if (C457930Hqm.LIZJ()) {
                Field fieldLIZIZ = C02TM.LIZIZ(Resources.class, "mTypedArrayPool");
                if (fieldLIZIZ != null) {
                    C02TL.LJFF(fieldLIZIZ, resources, typedArrayWrapperSynchronizedPool);
                    return;
                }
                return;
            }
            C02TL.LJ(resources, "mTypedArrayPool", typedArrayWrapperSynchronizedPool);
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "replaceResourcesSynchronizedPool", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public String com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getString$___twin___(int i) {
        try {
            return this.mResources.getString(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getString$___twin___", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            try {
                return getGlobalRealResources().getString(i);
            } catch (Resources.NotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getString$___twin___", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                if (i != 0) {
                    handleException(e2);
                    return null;
                }
                return null;
            }
        }
    }

    @Override // android.content.res.Resources
    public XmlResourceParser getAnimation(int i) {
        try {
            try {
                XmlResourceParser animation = this.mResources.getAnimation(i);
                notifyResourceIdAccess(i);
                return animation;
            } catch (Resources.NotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "gani", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                try {
                    XmlResourceParser animation2 = getGlobalRealResources().getAnimation(i);
                    notifyResourceIdAccess(i);
                    return animation2;
                } catch (Resources.NotFoundException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "gani", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                    handleException(e2);
                    notifyResourceIdAccess(i);
                    return null;
                }
            }
        } catch (Throwable th) {
            notifyResourceIdAccess(i);
            throw th;
        }
    }

    @Override // android.content.res.Resources
    public boolean getBoolean(int i) {
        try {
            return this.mResources.getBoolean(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "gboo", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            try {
                return getGlobalRealResources().getBoolean(i);
            } catch (Resources.NotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "gboo", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                handleException(e2);
                return false;
            }
        }
    }

    @Override // android.content.res.Resources
    public int getColor(int i) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.mResources, i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "gcol", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getGlobalRealResources(), i);
            } catch (Resources.NotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "gcol", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                handleException(e2);
                return 0;
            }
        }
    }

    @Override // android.content.res.Resources
    public ColorStateList getColorStateList(int i) {
        try {
            return this.mResources.getColorStateList(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "getColorStateList", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            try {
                return getGlobalRealResources().getColorStateList(i);
            } catch (Resources.NotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "getColorStateList", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                handleException(e2);
                return null;
            }
        }
    }

    @Override // android.content.res.Resources
    public float getDimension(int i) {
        try {
            return this.mResources.getDimension(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "getDimension", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            if (isHtcBugCompat(i)) {
                return getHtcBugCompatId(i);
            }
            try {
                return getGlobalRealResources().getDimension(i);
            } catch (Resources.NotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "getDimension", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                handleException(e2);
                return 0.0f;
            }
        }
    }

    @Override // android.content.res.Resources
    public int getDimensionPixelOffset(int i) {
        try {
            return this.mResources.getDimensionPixelOffset(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "getDimensionPixelOffset", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            if (isHtcBugCompat(i)) {
                return getHtcBugCompatId(i);
            }
            try {
                return getGlobalRealResources().getDimensionPixelOffset(i);
            } catch (Resources.NotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "getDimensionPixelOffset", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                handleException(e2);
                return 0;
            }
        }
    }

    @Override // android.content.res.Resources
    public int getDimensionPixelSize(int i) {
        try {
            return this.mResources.getDimensionPixelSize(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "getDimensionPixelSize", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            if (isHtcBugCompat(i)) {
                return getHtcBugCompatId(i);
            }
            try {
                return getGlobalRealResources().getDimensionPixelSize(i);
            } catch (Resources.NotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "getDimensionPixelSize", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                handleException(e2);
                return 0;
            }
        }
    }

    @Override // android.content.res.Resources
    public int[] getIntArray(int i) {
        try {
            return this.mResources.getIntArray(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "getIntArray", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            try {
                return getGlobalRealResources().getIntArray(i);
            } catch (Resources.NotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "getIntArray", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                handleException(e2);
                return null;
            }
        }
    }

    @Override // android.content.res.Resources
    public int getInteger(int i) {
        try {
            return this.mResources.getInteger(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "getInteger", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            try {
                return getGlobalRealResources().getInteger(i);
            } catch (Resources.NotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "getInteger", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                handleException(e2);
                return 0;
            }
        }
    }

    @Override // android.content.res.Resources
    public XmlResourceParser getLayout(int i) {
        try {
            try {
                XmlResourceParser layout = this.mResources.getLayout(i);
                notifyResourceIdAccess(i);
                return layout;
            } catch (Resources.NotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "getLayout", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                try {
                    XmlResourceParser layout2 = getGlobalRealResources().getLayout(i);
                    notifyResourceIdAccess(i);
                    return layout2;
                } catch (Resources.NotFoundException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "getLayout", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                    handleException(e2);
                    notifyResourceIdAccess(i);
                    return null;
                }
            }
        } catch (Throwable th) {
            notifyResourceIdAccess(i);
            throw th;
        }
    }

    @Override // android.content.res.Resources
    public Movie getMovie(int i) {
        try {
            return this.mResources.getMovie(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "getMovie", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            try {
                return getGlobalRealResources().getMovie(i);
            } catch (Resources.NotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "getMovie", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                handleException(e2);
                return null;
            }
        }
    }

    @Override // android.content.res.Resources
    public String[] getStringArray(int i) {
        try {
            return this.mResources.getStringArray(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "getStringArray", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            try {
                return getGlobalRealResources().getStringArray(i);
            } catch (Resources.NotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "getStringArray", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                handleException(e2);
                return null;
            }
        }
    }

    @Override // android.content.res.Resources
    public CharSequence getText(int i) {
        try {
            return this.mResources.getText(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "gte", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            try {
                return getGlobalRealResources().getText(i);
            } catch (Resources.NotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "gte", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                handleException(e2);
                return null;
            }
        }
    }

    @Override // android.content.res.Resources
    public CharSequence[] getTextArray(int i) {
        try {
            return this.mResources.getTextArray(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "getTextArray", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            try {
                return getGlobalRealResources().getTextArray(i);
            } catch (Resources.NotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "getTextArray", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                handleException(e2);
                return null;
            }
        }
    }

    @Override // android.content.res.Resources
    public XmlResourceParser getXml(int i) {
        try {
            try {
                XmlResourceParser xml = this.mResources.getXml(i);
                notifyResourceIdAccess(i);
                return xml;
            } catch (Resources.NotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "getXml", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                try {
                    XmlResourceParser xml2 = getGlobalRealResources().getXml(i);
                    notifyResourceIdAccess(i);
                    return xml2;
                } catch (Resources.NotFoundException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "getXml", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                    handleException(e2);
                    notifyResourceIdAccess(i);
                    return null;
                }
            }
        } catch (Throwable th) {
            notifyResourceIdAccess(i);
            throw th;
        }
    }

    @Override // android.content.res.Resources
    public InputStream openRawResource(int i) {
        try {
            return this.mResources.openRawResource(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "openRawResource", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            try {
                return getGlobalRealResources().openRawResource(i);
            } catch (Resources.NotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "openRawResource", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                handleException(e2);
                return null;
            }
        }
    }

    @Override // android.content.res.Resources
    public AssetFileDescriptor openRawResourceFd(int i) {
        try {
            return this.mResources.openRawResourceFd(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "openRawResourceFd", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            try {
                return getGlobalRealResources().openRawResourceFd(i);
            } catch (Resources.NotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "openRawResourceFd", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                handleException(e2);
                return null;
            }
        }
    }

    public Drawable com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getDrawable$___twin___(int i) {
        try {
            return this.mResources.getDrawable(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getDrawable$___twin___", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            handleException(e);
            return null;
        } catch (Resources.NotFoundException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getDrawable$___twin___", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            if (isLetvBugCompat(i)) {
                return null;
            }
            if ("android.support.v7.widget.VectorEnabledTintResources".equals(this.mResources.getClass().getName())) {
                return C458280HrL.LIZIZ(this.mResources, i);
            }
            if ("android.support.v7.widget.TintResources".equals(this.mResources.getClass().getName())) {
                return C458290HrM.LIZIZ(this.mResources, i);
            }
            return getGlobalRealResources().getDrawable(i);
        } finally {
            notifyResourceIdAccess(i);
        }
    }

    private void handleException(Resources.NotFoundException notFoundException) {
        if ((notFoundException.toString().contains("android.content.res.Resources") || notFoundException.toString().contains("Error inflating class") || notFoundException.toString().contains("java.lang.ArrayIndexOutOfBoundsException")) && !notFoundException.toString().contains("OutOfMemoryError")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Resources#Assets: ");
            sb.append(C458540Hrl.LIZIZ(this.mResources.getAssets()));
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("  ResMrg#Res#Assets: ");
            MiraResourcesManager.LJ().getClass();
            sb2.append(C458540Hrl.LIZIZ(MiraResourcesManager.LIZJ().getAssets()));
            String strRelease2 = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease2);
            sb3.append("  AssetPathCache#Assets: ");
            sb3.append(MiraResourcesManager.LJ().LIZLLL());
            String strRelease3 = StringBuilderCache.release(sb3);
            if (Build.VERSION.SDK_INT >= 24) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strRelease3);
                sb4.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb4.append(notFoundException.getMessage());
                throw new Resources.NotFoundException(StringBuilderCache.release(sb4), (Exception) notFoundException.getCause());
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(strRelease3);
            sb5.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb5.append(notFoundException.getMessage());
            throw new Resources.NotFoundException(StringBuilderCache.release(sb5));
        }
        throw notFoundException;
    }

    public static Drawable com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper_com_ss_android_ugc_aweme_lancet_ApplicationResourcesLancet_getDrawable(MiraResourcesWrapper miraResourcesWrapper, int i) {
        Drawable drawableCom_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getDrawable$___twin___ = miraResourcesWrapper.com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getDrawable$___twin___(i);
        C1276110jCg.LIZ(drawableCom_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getDrawable$___twin___, i, miraResourcesWrapper);
        return drawableCom_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getDrawable$___twin___;
    }

    @Override // android.content.res.Resources
    public void parseBundleExtras(XmlResourceParser xmlResourceParser, Bundle bundle) throws XmlPullParserException, IOException {
        this.mResources.parseBundleExtras(xmlResourceParser, bundle);
    }

    public static String com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper_com_ss_android_ugc_aweme_lancet_ApplicationResourcesLancet_getString(MiraResourcesWrapper miraResourcesWrapper, int i) {
        String strLIZ = C0IS9.LIZ(i);
        if (strLIZ != null) {
            return strLIZ;
        }
        String strCom_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getString$___twin___ = miraResourcesWrapper.com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getString$___twin___(i);
        C0IS9.LIZIZ(i, strCom_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getString$___twin___);
        return strCom_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getString$___twin___;
    }

    @Override // android.content.res.Resources
    public void updateConfiguration(Configuration configuration, DisplayMetrics displayMetrics) {
        INVOKESPECIAL_com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper_com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration(this, configuration, displayMetrics);
        Resources resources = this.mResources;
        if (resources != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration(resources, configuration, displayMetrics);
        }
    }

    @Override // android.content.res.Resources
    public TypedArray obtainAttributes(AttributeSet attributeSet, int[] iArr) {
        try {
            return this.mResources.obtainAttributes(attributeSet, iArr);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "obtainAttributes", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            handleException(e);
            return null;
        }
    }

    public Drawable com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getDrawable$___twin___(int i, Resources.Theme theme) {
        try {
            return this.mResources.getDrawable(i, theme);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getDrawable$___twin___", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            handleException(e);
            return null;
        } catch (Resources.NotFoundException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getDrawable$___twin___", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            if (isLetvBugCompat(i)) {
                return null;
            }
            return getGlobalRealResources().getDrawable(i, theme);
        } finally {
            notifyResourceIdAccess(i);
        }
    }

    @Override // android.content.res.Resources
    public String getQuantityString(int i, int i2) {
        try {
            return this.mResources.getQuantityString(i, i2);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "getQuantityString", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            try {
                return getGlobalRealResources().getQuantityString(i, i2);
            } catch (Resources.NotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "getQuantityString", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                handleException(e2);
                return null;
            }
        }
    }

    @Override // android.content.res.Resources
    public CharSequence getQuantityText(int i, int i2) {
        try {
            return this.mResources.getQuantityText(i, i2);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "getQuantityText", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            try {
                return getGlobalRealResources().getQuantityText(i, i2);
            } catch (Resources.NotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "getQuantityText", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                handleException(e2);
                return null;
            }
        }
    }

    @Override // android.content.res.Resources
    public String getString(int i, Object... objArr) {
        try {
            return this.mResources.getString(i, objArr);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "gstr", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            try {
                return getGlobalRealResources().getString(i, objArr);
            } catch (Resources.NotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "gstr", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                if (i != 0) {
                    handleException(e2);
                    return null;
                }
                return null;
            }
        }
    }

    public Drawable com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getDrawableForDensity$___twin___(int i, int i2) {
        try {
            try {
                Drawable drawableForDensity = this.mResources.getDrawableForDensity(i, i2);
                notifyResourceIdAccess(i);
                return drawableForDensity;
            } catch (Resources.NotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getDrawableForDensity$___twin___", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                try {
                    Drawable drawableForDensity2 = getGlobalRealResources().getDrawableForDensity(i, i2);
                    notifyResourceIdAccess(i);
                    return drawableForDensity2;
                } catch (Resources.NotFoundException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getDrawableForDensity$___twin___", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                    handleException(e2);
                    notifyResourceIdAccess(i);
                    return null;
                }
            }
        } catch (Throwable th) {
            notifyResourceIdAccess(i);
            throw th;
        }
    }

    @Override // android.content.res.Resources
    public CharSequence getText(int i, CharSequence charSequence) {
        try {
            return this.mResources.getText(i, charSequence);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "gte", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            try {
                return getGlobalRealResources().getText(i, charSequence);
            } catch (Resources.NotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "gte", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                handleException(e2);
                return null;
            }
        }
    }

    @Override // android.content.res.Resources
    public InputStream openRawResource(int i, TypedValue typedValue) {
        try {
            return this.mResources.openRawResource(i, typedValue);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "openRawResource", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            try {
                return getGlobalRealResources().openRawResource(i, typedValue);
            } catch (Resources.NotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "openRawResource", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                handleException(e2);
                return null;
            }
        }
    }

    public static Drawable com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper_com_ss_android_ugc_aweme_lancet_ApplicationResourcesLancet_getDrawableForDensity(MiraResourcesWrapper miraResourcesWrapper, int i, int i2) {
        Drawable drawableCom_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getDrawableForDensity$___twin___ = miraResourcesWrapper.com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getDrawableForDensity$___twin___(i, i2);
        C1276110jCg.LIZ(drawableCom_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getDrawableForDensity$___twin___, i, miraResourcesWrapper);
        return drawableCom_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getDrawableForDensity$___twin___;
    }

    @Override // android.content.res.Resources
    public int getIdentifier(String str, String str2, String str3) {
        return this.mResources.getIdentifier(str, str2, str3);
    }

    @Override // android.content.res.Resources
    public void parseBundleExtra(String str, AttributeSet attributeSet, Bundle bundle) throws XmlPullParserException {
        this.mResources.parseBundleExtra(str, attributeSet, bundle);
    }

    public static Drawable com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper_com_ss_android_ugc_aweme_lancet_ApplicationResourcesLancet_getDrawable(MiraResourcesWrapper miraResourcesWrapper, int i, Resources.Theme theme) {
        Drawable drawableCom_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getDrawable$___twin___ = miraResourcesWrapper.com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getDrawable$___twin___(i, theme);
        C1276110jCg.LIZ(drawableCom_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getDrawable$___twin___, i, miraResourcesWrapper);
        return drawableCom_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getDrawable$___twin___;
    }

    @Override // android.content.res.Resources
    public float getFraction(int i, int i2, int i3) {
        try {
            return this.mResources.getFraction(i, i2, i3);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "getFraction", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            handleException(e);
            return 0.0f;
        }
    }

    public static void INVOKESPECIAL_com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper_com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration(Resources resources, Configuration configuration, DisplayMetrics displayMetrics) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.updateConfiguration(configuration, displayMetrics);
            return;
        }
        TiktokSkinHelper.supportResUpdateConfig(configuration);
        super.updateConfiguration(configuration, displayMetrics);
        if (Build.VERSION.SDK_INT >= 26) {
            TiktokSkinHelper.flush(resources);
        }
        ActivityLancet.lastHasUpdateResourcesRef = null;
        ActivityLancet.lastActivityCls = null;
    }

    public Drawable com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getDrawableForDensity$___twin___(int i, int i2, Resources.Theme theme) {
        try {
            try {
                Drawable drawableForDensity = this.mResources.getDrawableForDensity(i, i2, theme);
                notifyResourceIdAccess(i);
                return drawableForDensity;
            } catch (Resources.NotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getDrawableForDensity$___twin___", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                try {
                    Drawable drawableForDensity2 = getGlobalRealResources().getDrawableForDensity(i, i2, theme);
                    notifyResourceIdAccess(i);
                    return drawableForDensity2;
                } catch (Resources.NotFoundException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getDrawableForDensity$___twin___", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                    handleException(e2);
                    notifyResourceIdAccess(i);
                    return null;
                }
            }
        } catch (Throwable th) {
            notifyResourceIdAccess(i);
            throw th;
        }
    }

    @Override // android.content.res.Resources
    public void getValue(String str, TypedValue typedValue, boolean z) throws Resources.NotFoundException {
        try {
            this.mResources.getValue(str, typedValue, z);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "gva", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            try {
                getGlobalRealResources().getValue(str, typedValue, z);
            } catch (Resources.NotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "gva", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                handleException(e2);
            }
        }
    }

    @Override // android.content.res.Resources
    public String getQuantityString(int i, int i2, Object... objArr) {
        try {
            return this.mResources.getQuantityString(i, i2, objArr);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "getQuantityString", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            try {
                return getGlobalRealResources().getQuantityString(i, i2, objArr);
            } catch (Resources.NotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "getQuantityString", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                handleException(e2);
                return null;
            }
        }
    }

    @Override // android.content.res.Resources
    public void getValue(int i, TypedValue typedValue, boolean z) throws Resources.NotFoundException {
        try {
            this.mResources.getValue(i, typedValue, z);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "gva", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            try {
                getGlobalRealResources().getValue(i, typedValue, z);
            } catch (Resources.NotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "gva", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                handleException(e2);
            }
        }
    }

    public static Drawable com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper_com_ss_android_ugc_aweme_lancet_ApplicationResourcesLancet_getDrawableForDensity(MiraResourcesWrapper miraResourcesWrapper, int i, int i2, Resources.Theme theme) {
        Drawable drawableCom_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getDrawableForDensity$___twin___ = miraResourcesWrapper.com_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getDrawableForDensity$___twin___(i, i2, theme);
        C1276110jCg.LIZ(drawableCom_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getDrawableForDensity$___twin___, i, miraResourcesWrapper);
        return drawableCom_bytedance_frameworks_plugin_core_res_MiraResourcesWrapper__getDrawableForDensity$___twin___;
    }

    @Override // android.content.res.Resources
    public void getValueForDensity(int i, int i2, TypedValue typedValue, boolean z) throws Resources.NotFoundException {
        try {
            this.mResources.getValueForDensity(i, i2, typedValue, z);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "getValueForDensity", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            try {
                getGlobalRealResources().getValueForDensity(i, i2, typedValue, z);
            } catch (Resources.NotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper", "getValueForDensity", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                handleException(e2);
            }
        }
    }
}
