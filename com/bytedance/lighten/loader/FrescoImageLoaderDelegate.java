package com.bytedance.lighten.loader;

import X.AbstractC1891050zCW;
import X.C1238660iEH;
import X.C1878550ysM;
import X.C1878560ysN;
import X.C1885900z4D;
import X.C1886880z5n;
import X.C1889150z9S;
import X.C1890480zBb;
import X.C1890580zBl;
import X.C1891680zDX;
import X.C1891720zDb;
import X.C1891780zDh;
import X.C1892340zEb;
import X.C1892360zEd;
import X.InterfaceC1214770hbk;
import X.InterfaceC1238670iEI;
import X.InterfaceC1887710z78;
import X.InterfaceC1891670zDW;
import X.InterfaceC1891700zDZ;
import X.InterfaceC1892020zE5;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenConfig;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.config.DefaultLightenConfig;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.logging.FLog;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.core.ImagePipelineConfig;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.net.LightenConfigInit;
import java.io.File;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public class FrescoImageLoaderDelegate implements InterfaceC1892020zE5 {
    public static volatile boolean sInitialized;
    public C1891720zDb<InterfaceC1214770hbk> mFrescoCache = new C1891720zDb<InterfaceC1214770hbk>() { // from class: X.0zDa
        @Override // X.C1891720zDb
        public final InterfaceC1214770hbk LIZIZ() {
            return new C1885900z4D();
        }
    };
    public C1891720zDb<InterfaceC1891700zDZ> mImpl = new C1891720zDb<InterfaceC1891700zDZ>() { // from class: X.0zDY
        @Override // X.C1891720zDb
        public final InterfaceC1891700zDZ LIZIZ() {
            return new C1892340zEb(this.LIZJ.mFrescoCache.LIZ());
        }
    };

    @Override // X.InterfaceC1892020zE5
    public InterfaceC1214770hbk getCache() {
        return this.mFrescoCache.LIZ();
    }

    private C1878550ysM getDraweeConfigBuilder() {
        C1878550ysM c1878550ysM = new C1878550ysM();
        c1878550ysM.LIZ(new C1886880z5n());
        int i = LightenConfig.LJLIIIL;
        if (i >= 0) {
            GenericDraweeHierarchyBuilder.setDefaultFadeDuration(i);
        }
        return c1878550ysM;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, X.0z4D] */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, X.0zEb] */
    @Override // X.InterfaceC1892020zE5
    public void lazyInit() {
        this.mFrescoCache.LIZIZ = new C1885900z4D();
        this.mImpl.LIZIZ = new C1892340zEb(this.mFrescoCache.LIZ());
        sInitialized = true;
    }

    @Override // X.InterfaceC1892020zE5
    public void lazyInitOnBootFinish() {
        DefaultLightenConfig defaultLightenConfig = DefaultLightenConfig.LJLJI;
        setRequestUrlReplace(defaultLightenConfig);
        defaultLightenConfig.getClass();
        Lazy lazy = DefaultLightenConfig.LJJLIIIJLLLLLLLZ;
        KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
        ImageRequestBuilder.setEnableGlobalSecurityTag(((Boolean) lazy.getValue()).booleanValue());
        if (((Boolean) DefaultLightenConfig.LJJJLZIJ.getValue()).booleanValue()) {
            final Bitmap.Config config = (Bitmap.Config) DefaultLightenConfig.LIZJ.getValue();
            AbstractC1891050zCW.setStrategy(new AbstractC1891050zCW() { // from class: X.0zCZ
                @Override // X.AbstractC1891050zCW
                public final Bitmap.Config getBitmapConfig(String str, int i, int i2, int i3, int i4, boolean z, ImageFormat imageFormat) {
                    return config;
                }
            });
        }
        C1890580zBl c1890580zBl = (C1890580zBl) DefaultLightenConfig.LJJLJLI.getValue();
        if (c1890580zBl != null) {
            if (c1890580zBl.LIZ) {
                DefaultCacheKeyFactory.getInstance().setIgnoreRotationOptions(true);
            }
            if (c1890580zBl.LIZIZ) {
                DefaultCacheKeyFactory.getInstance().setIgnoreHttpScheme(true);
            }
            if (c1890580zBl.LIZJ) {
                C1889150z9S.setOptBitmapCacheKey(true);
            }
        }
    }

    @Override // X.InterfaceC1892020zE5
    public LightenImageRequestBuilder load(Object obj) {
        return new LightenImageRequestBuilder(obj);
    }

    @Override // X.InterfaceC1892020zE5
    public LightenImageRequestBuilder load(File file) {
        return new LightenImageRequestBuilder(Uri.fromFile(file));
    }

    private void setRequestUrlReplace(LightenConfig lightenConfig) {
        final C1891680zDX c1891680zDX = lightenConfig.LJJLIIIJILLIZJL;
        if (c1891680zDX != null) {
            if ((!c1891680zDX.LIZ() && !c1891680zDX.LIZ) || lightenConfig.LJIILLIIL) {
                return;
            }
            ImageRequestBuilder.setRequestUrlReplace(new InterfaceC1887710z78() { // from class: X.0zDc
                @Override // X.InterfaceC1887710z78
                public final Uri replaceRequestUrl(Uri uri) {
                    return this.LIZIZ.replaceUri(uri, c1891680zDX);
                }
            });
        }
    }

    @Override // X.InterfaceC1891700zDZ
    public void display(C1892360zEd c1892360zEd) {
        if (!sInitialized) {
            return;
        }
        this.mImpl.LIZ().display(c1892360zEd);
    }

    @Override // X.InterfaceC1891700zDZ
    public void download(C1892360zEd c1892360zEd) {
        if (!sInitialized) {
            return;
        }
        this.mImpl.LIZ().download(c1892360zEd);
    }

    @Override // X.InterfaceC1892020zE5
    public LightenImageRequestBuilder load(String str) {
        return new LightenImageRequestBuilder(str);
    }

    @Override // X.InterfaceC1891700zDZ
    public void loadBitmap(C1892360zEd c1892360zEd) {
        if (!sInitialized) {
            return;
        }
        this.mImpl.LIZ().loadBitmap(c1892360zEd);
    }

    @Override // X.InterfaceC1891700zDZ
    public void prefetchToBitmapCache(C1892360zEd c1892360zEd) {
        if (!sInitialized) {
            return;
        }
        this.mImpl.LIZ().prefetchToBitmapCache(c1892360zEd);
    }

    @Override // X.InterfaceC1891700zDZ
    public void prefetchToDiskCache(C1892360zEd c1892360zEd) {
        if (!sInitialized) {
            return;
        }
        this.mImpl.LIZ().prefetchToDiskCache(c1892360zEd);
    }

    @Override // X.InterfaceC1891700zDZ
    public void trimDisk(int i) {
        if (!sInitialized) {
            return;
        }
        this.mImpl.LIZ().trimDisk(i);
    }

    @Override // X.InterfaceC1891700zDZ
    public void trimMemory(int i) {
        if (!sInitialized) {
            return;
        }
        this.mImpl.LIZ().trimMemory(i);
    }

    private String getExtensionFromUri(Uri uri) {
        int iLastIndexOf;
        if (uri == null) {
            return "";
        }
        String path = uri.getPath();
        if (TextUtils.isEmpty(path) || (iLastIndexOf = path.lastIndexOf(".")) >= path.length() - 1 || iLastIndexOf < 0) {
            return "";
        }
        return path.substring(iLastIndexOf + 1);
    }

    private void setRequestUrlReplace(DefaultLightenConfig defaultLightenConfig) {
        defaultLightenConfig.getClass();
        Lazy lazy = DefaultLightenConfig.LJJLIIIJL;
        KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
        final C1891680zDX c1891680zDX = (C1891680zDX) lazy.getValue();
        if (c1891680zDX != null) {
            if ((!c1891680zDX.LIZ() && !c1891680zDX.LIZ) || ((Boolean) DefaultLightenConfig.LJIIZILJ.getValue()).booleanValue()) {
                return;
            }
            ImageRequestBuilder.setRequestUrlReplace(new InterfaceC1887710z78() { // from class: X.0zDd
                @Override // X.InterfaceC1887710z78
                public final Uri replaceRequestUrl(Uri uri) {
                    return this.LIZIZ.replaceUri(uri, c1891680zDX);
                }
            });
        }
    }

    @Override // X.InterfaceC1892020zE5
    public void init(InterfaceC1891670zDW interfaceC1891670zDW) {
        if (sInitialized) {
            return;
        }
        final LightenConfigInit lightenConfigInit = (LightenConfigInit) interfaceC1891670zDW;
        Application applicationLIZ = lightenConfigInit.LIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZ, "<get-context>(...)");
        C1891780zDh.LIZ = applicationLIZ.getApplicationContext();
        InterfaceC1238670iEI interfaceC1238670iEI = new InterfaceC1238670iEI() { // from class: X.0zDV
            public volatile ImagePipelineConfig LIZ;

            @Override // X.InterfaceC1238670iEI
            public final ImagePipelineConfig getImagePipelineConfig() {
                if (this.LIZ == null) {
                    synchronized (this) {
                        if (this.LIZ == null) {
                            LightenConfig lightenConfig = (LightenConfig) ((LightenConfigInit) lightenConfigInit).LIZIZ.getValue();
                            Intrinsics.checkNotNullExpressionValue(lightenConfig, "<get-config>(...)");
                            this.LIZ = C1890480zBb.LIZ(lightenConfig);
                        }
                    }
                }
                return this.LIZ;
            }
        };
        C1878550ysM draweeConfigBuilder = getDraweeConfigBuilder();
        Application applicationLIZ2 = lightenConfigInit.LIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZ2, "<get-context>(...)");
        draweeConfigBuilder.getClass();
        Fresco.initialize(applicationLIZ2, interfaceC1238670iEI, new C1878560ysN(draweeConfigBuilder), Boolean.FALSE);
        C1238660iEH.LIZ.LIZIZ = interfaceC1238670iEI;
        FLog.setMinimumLoggingLevel(-1);
        sInitialized = true;
    }

    @Override // X.InterfaceC1892020zE5
    public LightenImageRequestBuilder load(BaseImageUrlModel baseImageUrlModel) {
        return new LightenImageRequestBuilder(baseImageUrlModel);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, X.0z4D] */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, X.0zEb] */
    @Override // X.InterfaceC1892020zE5
    public void init(LightenConfig lightenConfig) {
        if (sInitialized) {
            return;
        }
        C1891780zDh.LIZ = lightenConfig.LIZ.getApplicationContext();
        if (lightenConfig.LJIIL) {
            ImagePipelineConfig imagePipelineConfigLIZ = C1890480zBb.LIZ(lightenConfig);
            C1878550ysM draweeConfigBuilder = getDraweeConfigBuilder();
            Context context = lightenConfig.LIZ;
            draweeConfigBuilder.getClass();
            Fresco.initialize(context, imagePipelineConfigLIZ, new C1878560ysN(draweeConfigBuilder));
            C1238660iEH.LIZ.LIZ = imagePipelineConfigLIZ;
            FLog.setMinimumLoggingLevel(lightenConfig.LJIIJJI);
        }
        this.mFrescoCache.LIZIZ = new C1885900z4D();
        this.mImpl.LIZIZ = new C1892340zEb(this.mFrescoCache.LIZ());
        setRequestUrlReplace(lightenConfig);
        ImageRequestBuilder.setEnableGlobalSecurityTag(lightenConfig.LJJLIIIJJIZ);
        sInitialized = true;
    }

    @Override // X.InterfaceC1892020zE5
    public LightenImageRequestBuilder load(Uri uri) {
        return new LightenImageRequestBuilder(uri);
    }

    @Override // X.InterfaceC1892020zE5
    public LightenImageRequestBuilder load(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("res://");
        sb.append(Lighten.LJ);
        sb.append("/");
        sb.append(i);
        return new LightenImageRequestBuilder(Uri.parse(StringBuilderCache.release(sb)));
    }

    public Uri replaceUri(Uri uri, C1891680zDX c1891680zDX) {
        if (uri != null && c1891680zDX != null && c1891680zDX.LIZ && c1891680zDX.LIZ()) {
            String path = uri.getPath();
            if (TextUtils.isEmpty(path)) {
                return uri;
            }
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            if (queryParameterNames != null && queryParameterNames.contains("x-signature")) {
                return uri;
            }
            boolean z = false;
            for (String str : c1891680zDX.LIZJ) {
                if (!TextUtils.isEmpty(str) && path.contains(str)) {
                    z = true;
                }
            }
            if (!z) {
                return uri;
            }
            String extensionFromUri = getExtensionFromUri(uri);
            if (TextUtils.isEmpty(extensionFromUri)) {
                return uri;
            }
            String lowerCase = extensionFromUri.toLowerCase();
            List<String> list = c1891680zDX.LIZLLL;
            if (list != null && list.contains(lowerCase)) {
                Uri.Builder builderBuildUpon = uri.buildUpon();
                int iLastIndexOf = path.lastIndexOf(".");
                if (iLastIndexOf > 0 && iLastIndexOf <= path.length()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(path.substring(0, iLastIndexOf));
                    sb.append(".");
                    sb.append(c1891680zDX.LIZIZ);
                    builderBuildUpon.path(StringBuilderCache.release(sb));
                    builderBuildUpon.appendQueryParameter("o", extensionFromUri);
                    return builderBuildUpon.build();
                }
                return uri;
            }
            return uri;
        }
        return uri;
    }
}
