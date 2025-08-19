package com.bytedance.lighten.core;

import X.InterfaceC1214770hbk;
import X.InterfaceC1891670zDW;
import X.InterfaceC1892020zE5;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.LightenConfig;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.net.LightenConfigInit;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class Lighten {
    public static final InterfaceC1892020zE5 LIZ;
    public static volatile LightenConfig LIZIZ;
    public static volatile InterfaceC1891670zDW LIZJ;
    public static volatile boolean LIZLLL;
    public static String LJ;

    public static InterfaceC1214770hbk LIZ() {
        if (!LIZLLL) {
            return null;
        }
        return LIZ.getCache();
    }

    public static LightenConfig LIZIZ() {
        if (LIZIZ == null) {
            if (LIZJ != null) {
                LightenConfig lightenConfig = (LightenConfig) ((LightenConfigInit) LIZJ).LIZIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(lightenConfig, "<get-config>(...)");
                LIZIZ = lightenConfig;
            } else {
                throw new IllegalStateException("Lighten:lighten is not initialized, call Lighten.init");
            }
        }
        return LIZIZ;
    }

    static {
        InterfaceC1892020zE5 interfaceC1892020zE5;
        try {
            interfaceC1892020zE5 = (InterfaceC1892020zE5) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.lighten.loader.FrescoImageLoaderDelegate").asSubclass(InterfaceC1892020zE5.class).getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lig21.co.del.FrescoDelegate", "findDelegate", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (interfaceC1892020zE5 == null) {
            try {
                interfaceC1892020zE5 = (InterfaceC1892020zE5) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.lighten.loader.GlideImageLoaderDelegate").asSubclass(InterfaceC1892020zE5.class).getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.lig21.co.del.GlideDelegate", "findDelegate", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            if (interfaceC1892020zE5 == null) {
                try {
                    interfaceC1892020zE5 = (InterfaceC1892020zE5) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.lighten.loader.PicassoImageLoaderDelegate").asSubclass(InterfaceC1892020zE5.class).getConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.lig21.co.del.PicassoDelegate", "findDelegate", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                }
                if (interfaceC1892020zE5 == null) {
                    interfaceC1892020zE5 = new InterfaceC1892020zE5() { // from class: X.0zDo
                        @Override // X.InterfaceC1891700zDZ
                        public final void display(C1892360zEd c1892360zEd) {
                        }

                        @Override // X.InterfaceC1891700zDZ
                        public final void download(C1892360zEd c1892360zEd) {
                        }

                        @Override // X.InterfaceC1892020zE5
                        public final InterfaceC1214770hbk getCache() {
                            return null;
                        }

                        @Override // X.InterfaceC1892020zE5
                        public final void init(InterfaceC1891670zDW interfaceC1891670zDW) {
                        }

                        @Override // X.InterfaceC1892020zE5
                        public final void init(LightenConfig lightenConfig) {
                        }

                        @Override // X.InterfaceC1892020zE5
                        public final void lazyInit() {
                        }

                        @Override // X.InterfaceC1892020zE5
                        public final void lazyInitOnBootFinish() {
                        }

                        @Override // X.InterfaceC1892020zE5
                        public final LightenImageRequestBuilder load(int i) {
                            return null;
                        }

                        @Override // X.InterfaceC1892020zE5
                        public final LightenImageRequestBuilder load(Uri uri) {
                            return null;
                        }

                        @Override // X.InterfaceC1892020zE5
                        public final LightenImageRequestBuilder load(BaseImageUrlModel baseImageUrlModel) {
                            return null;
                        }

                        @Override // X.InterfaceC1892020zE5
                        public final LightenImageRequestBuilder load(File file) {
                            return null;
                        }

                        @Override // X.InterfaceC1892020zE5
                        public final LightenImageRequestBuilder load(Object obj) {
                            return null;
                        }

                        @Override // X.InterfaceC1892020zE5
                        public final LightenImageRequestBuilder load(String str) {
                            return null;
                        }

                        @Override // X.InterfaceC1891700zDZ
                        public final void loadBitmap(C1892360zEd c1892360zEd) {
                        }

                        @Override // X.InterfaceC1891700zDZ
                        public final void prefetchToBitmapCache(C1892360zEd c1892360zEd) {
                        }

                        @Override // X.InterfaceC1891700zDZ
                        public final void prefetchToDiskCache(C1892360zEd c1892360zEd) {
                        }

                        @Override // X.InterfaceC1891700zDZ
                        public final void trimDisk(int i) {
                        }

                        @Override // X.InterfaceC1891700zDZ
                        public final void trimMemory(int i) {
                        }
                    };
                }
            }
        }
        LIZ = interfaceC1892020zE5;
    }

    public static LightenImageRequestBuilder LIZJ(Uri uri) {
        return LIZ.load(uri);
    }

    public static LightenImageRequestBuilder load(BaseImageUrlModel baseImageUrlModel) {
        return LIZ.load(baseImageUrlModel);
    }

    public static LightenImageRequestBuilder load(int i) {
        return LIZ.load(i);
    }

    public static void init(LightenConfig lightenConfig) {
        if (LIZLLL) {
            return;
        }
        LIZLLL = true;
        LIZIZ = lightenConfig;
        LJ = lightenConfig.LIZ.getPackageName();
        LIZ.init(lightenConfig);
    }

    public static LightenImageRequestBuilder load(File file) {
        if (!file.exists()) {
            return LightenImageRequestBuilder.LJJJZ;
        }
        return LIZ.load(file);
    }

    public static LightenImageRequestBuilder load(Object obj) {
        if (obj instanceof File) {
            return load((File) obj);
        }
        if (obj instanceof String) {
            return load((String) obj);
        }
        if (obj instanceof Uri) {
            return LIZJ((Uri) obj);
        }
        if (obj instanceof BaseImageUrlModel) {
            return load((BaseImageUrlModel) obj);
        }
        return LIZ.load(obj);
    }

    public static LightenImageRequestBuilder load(String str) {
        if (TextUtils.isEmpty(str)) {
            return LightenImageRequestBuilder.LJJJZ;
        }
        return LIZ.load(str);
    }
}
