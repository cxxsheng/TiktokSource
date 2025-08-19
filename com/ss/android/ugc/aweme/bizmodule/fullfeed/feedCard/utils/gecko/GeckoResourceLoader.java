package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils.gecko;

import X.C1010680cIZ;
import X.C1148130fsG;
import X.C1148150fsI;
import X.C1148210fsO;
import X.C320390CaQ;
import X.InterfaceC1148070fsA;
import X.InterfaceC1148090fsC;
import X.InterfaceC1148190fsM;
import X.InterfaceC20545415Kv;
import Y.ACallableS410S0100000_23;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.experiment.setting.CdnSchemaConfig;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils.gecko.GeckoResourceLoader;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes19.dex */
public final class GeckoResourceLoader implements InterfaceC20545415Kv {
    public static final /* synthetic */ int LIZJ = 0;
    public final String LIZ;
    public final Lazy LIZIZ;

    @Override // X.InterfaceC20545415Kv
    public final void LIZIZ() {
        Task.call(new ACallableS410S0100000_23(this, 4), Task.BACKGROUND_EXECUTOR);
    }

    @Override // X.InterfaceC20545415Kv
    public final boolean LIZJ() {
        boolean zIsGeckoBundleExists = GeckoUtils.isGeckoBundleExists(this.LIZ);
        if (!zIsGeckoBundleExists) {
            C1148210fsO.LIZLLL(this.LIZ);
        }
        return zIsGeckoBundleExists;
    }

    public final int LJI() {
        return ((Number) this.LIZIZ.getValue()).intValue();
    }

    @JvmStatic
    public static final void LJIILIIL(String channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        new GeckoResourceLoader(channel).LIZIZ();
    }

    public final String LJFF(String relativePath) {
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        return C1148210fsO.LIZJ(LJI(), this.LIZ, relativePath);
    }

    public GeckoResourceLoader(String mChannel) {
        Intrinsics.checkNotNullParameter(mChannel, "mChannel");
        this.LIZ = mChannel;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 125));
    }

    public final String LJ(String str) {
        String defaultSchema;
        CdnSchemaConfig cdnSchemaConfig = C320390CaQ.LIZ;
        HashMap<String, String> customSchema = cdnSchemaConfig.getCustomSchema();
        if ((customSchema == null || (defaultSchema = customSchema.get(this.LIZ)) == null) && (defaultSchema = cdnSchemaConfig.getDefaultSchema()) == null) {
            defaultSchema = "https://lf3-static.bytednsdoc.com/obj/eden-cn/zljybvzly_lcpahu_lmps_shjvs/ljhwZthlaukjlkulzlp/img/common/nearby/";
        }
        if (StringsKt__StringsJVMKt.endsWith$default(defaultSchema, "/", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(defaultSchema);
            sb.append(C1148210fsO.LIZIZ(this.LIZ, str));
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(defaultSchema);
        sb2.append(File.separator);
        sb2.append(C1148210fsO.LIZIZ(this.LIZ, str));
        return StringBuilderCache.release(sb2);
    }

    public final void LJII(Context context, final InterfaceC1148090fsC interfaceC1148090fsC, final String str) {
        try {
            String strLJ = LJ(str);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLJ);
            lightenImageRequestBuilderLoad.with(context);
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0fsE
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    String message;
                    interfaceC1148090fsC.onFail();
                    GeckoResourceLoader geckoResourceLoader = this;
                    String str2 = geckoResourceLoader.LIZ;
                    String str3 = str;
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                    GeckoResourceLoader.LJIIJJI(geckoResourceLoader, 2, str2, str3, message, 32);
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    if (bitmap != null) {
                        interfaceC1148090fsC.onSuccess(bitmap);
                        C1148130fsG c1148130fsG = new C1148130fsG(1, 2, this.LIZ, str);
                        c1148130fsG.LJFF = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
                        C1148150fsI.LIZ(c1148130fsG);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("use cdn  for file ： ");
                        sb.append(str);
                        CrashlyticsWrapper.log("GeckoResourceLoader", StringBuilderCache.release(sb));
                        return;
                    }
                    interfaceC1148090fsC.onFail();
                    GeckoResourceLoader geckoResourceLoader = this;
                    GeckoResourceLoader.LJIIJJI(geckoResourceLoader, 2, geckoResourceLoader.LIZ, str, "null_image", 32);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("use holder for file: ");
                    sb2.append(str);
                    CrashlyticsWrapper.log("GeckoResourceLoader", StringBuilderCache.release(sb2));
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.ut.ge.gec8", "lofcd", "java/lang/Exception", ProfileManager.VERSION);
            C1010680cIZ.LIZIZ(new Runnable() { // from class: X.0fsL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC1148090fsC.onFail();
                }
            });
            LJIIJJI(this, 2, this.LIZ, str, e.getMessage(), 32);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("use holder for file: ");
            sb.append(str);
            CrashlyticsWrapper.log("GeckoResourceLoader", StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC20545415Kv
    public final void LIZ(String str, final boolean z, final Context context, final InterfaceC1148090fsC callBack) {
        final String relativePath = str;
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        final GeckoResourceLoader geckoResourceLoader = this;
        InterfaceC1148070fsA interfaceC1148070fsALIZ = C1148210fsO.LIZ(geckoResourceLoader.LJI(), geckoResourceLoader.LIZ);
        try {
            try {
                if (interfaceC1148070fsALIZ.LIZ(relativePath)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("file://");
                    sb.append(interfaceC1148070fsALIZ.LIZIZ(relativePath));
                    LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(Uri.parse(StringBuilderCache.release(sb)));
                    lightenImageRequestBuilderLIZJ.with(context);
                    lightenImageRequestBuilderLIZJ.bitmapConfig(Bitmap.Config.ARGB_8888);
                    geckoResourceLoader = geckoResourceLoader;
                    lightenImageRequestBuilderLIZJ.loadBitmap(new DummyImageLoadListener() { // from class: X.0fsB
                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onFailed(Throwable th) {
                            String message;
                            String message2;
                            String message3 = null;
                            if (z) {
                                geckoResourceLoader.LJII(context, callBack, relativePath);
                                GeckoResourceLoader geckoResourceLoader2 = geckoResourceLoader;
                                String str2 = geckoResourceLoader2.LIZ;
                                String str3 = relativePath;
                                if (th != null) {
                                    message2 = th.getMessage();
                                } else {
                                    message2 = null;
                                }
                                GeckoResourceLoader.LJIIL(geckoResourceLoader2, 0, 1, str2, str3, message2, null, 32);
                            } else {
                                callBack.onFail();
                                GeckoResourceLoader geckoResourceLoader3 = geckoResourceLoader;
                                String str4 = geckoResourceLoader3.LIZ;
                                String str5 = relativePath;
                                if (th != null) {
                                    message = th.getMessage();
                                } else {
                                    message = null;
                                }
                                GeckoResourceLoader.LJIIJJI(geckoResourceLoader3, 1, str4, str5, message, 32);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("use holder for file: ");
                                sb2.append(relativePath);
                                CrashlyticsWrapper.log("GeckoResourceLoader", StringBuilderCache.release(sb2));
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("loadGeckoFail: ");
                            if (th != null) {
                                message3 = th.getMessage();
                            }
                            sb3.append(message3);
                            CrashlyticsWrapper.log(4, "GeckoResourceLoader", StringBuilderCache.release(sb3));
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onCompleted(Bitmap bitmap) {
                            if (bitmap != null) {
                                callBack.onSuccess(bitmap);
                                GeckoResourceLoader geckoResourceLoader2 = geckoResourceLoader;
                                GeckoResourceLoader.LJIIL(geckoResourceLoader2, 1, 1, geckoResourceLoader2.LIZ, relativePath, null, null, 48);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("onSuccess gecko file: ");
                                sb2.append(relativePath);
                                CrashlyticsWrapper.log("GeckoResourceLoader", StringBuilderCache.release(sb2));
                                return;
                            }
                            if (z) {
                                geckoResourceLoader.LJII(context, callBack, relativePath);
                                GeckoResourceLoader geckoResourceLoader3 = geckoResourceLoader;
                                GeckoResourceLoader.LJIIL(geckoResourceLoader3, 0, 1, geckoResourceLoader3.LIZ, relativePath, "null_image", null, 32);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("load null bitmap file : ");
                                sb3.append(relativePath);
                                CrashlyticsWrapper.log("GeckoResourceLoader", StringBuilderCache.release(sb3));
                                return;
                            }
                            callBack.onFail();
                            GeckoResourceLoader geckoResourceLoader4 = geckoResourceLoader;
                            GeckoResourceLoader.LJIIJJI(geckoResourceLoader4, 1, geckoResourceLoader4.LIZ, relativePath, "null_image", 32);
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("use holder for file : ");
                            sb4.append(relativePath);
                            CrashlyticsWrapper.log("GeckoResourceLoader", StringBuilderCache.release(sb4));
                        }
                    });
                } else if (z) {
                    geckoResourceLoader.LJII(context, callBack, relativePath);
                    LJIIL(geckoResourceLoader, 0, 1, geckoResourceLoader.LIZ, relativePath, null, null, 48);
                } else {
                    C1010680cIZ.LIZIZ(new Runnable() { // from class: X.0fsJ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            callBack.onFail();
                        }
                    });
                    relativePath = relativePath;
                    LJIIJJI(geckoResourceLoader, 1, geckoResourceLoader.LIZ, relativePath, null, 48);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("use holder for file: ");
                    sb2.append(relativePath);
                    CrashlyticsWrapper.log("GeckoResourceLoader", StringBuilderCache.release(sb2));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.ut.ge.gec8", "lobit", "java/lang/Exception", ProfileManager.VERSION);
                C1010680cIZ.LIZIZ(new Runnable() { // from class: X.0fsK
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        callBack.onFail();
                    }
                });
                LJIIJJI(geckoResourceLoader, 1, geckoResourceLoader.LIZ, relativePath, e.getMessage(), 32);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("use holder for file: ");
                sb3.append(relativePath);
                CrashlyticsWrapper.log("GeckoResourceLoader", StringBuilderCache.release(sb3));
            }
        } finally {
            interfaceC1148070fsALIZ.release();
        }
    }

    public final String LJIIJ(String jsonRelativePath, String str, Context context, InterfaceC1148090fsC interfaceC1148090fsC) {
        boolean z;
        Intrinsics.checkNotNullParameter(jsonRelativePath, "jsonRelativePath");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZJ = C1148210fsO.LIZJ(LJI(), this.LIZ, jsonRelativePath);
        if (strLIZJ != null && strLIZJ.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z && str != null && str.length() != 0 && interfaceC1148090fsC != null) {
            LJII(context, interfaceC1148090fsC, str);
            LJIIL(this, 0, 1, this.LIZ, jsonRelativePath, null, null, 48);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("use cdn json file : ");
            sb.append(jsonRelativePath);
            CrashlyticsWrapper.log("GeckoResourceLoader", StringBuilderCache.release(sb));
        } else if (strLIZJ != null && strLIZJ.length() != 0) {
            if (strLIZJ.length() != 0) {
                LJIIL(this, 1, 1, this.LIZ, jsonRelativePath, null, null, 48);
                return strLIZJ;
            }
        } else {
            LJIIL(this, 0, 1, this.LIZ, jsonRelativePath, null, null, 48);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("lottie use gecko file: ");
            sb2.append(jsonRelativePath);
            CrashlyticsWrapper.log("GeckoResourceLoader", StringBuilderCache.release(sb2));
            return strLIZJ;
        }
        return strLIZJ;
    }

    public final void LJIIIIZZ(final ImageView imageView, final String relativePath, final boolean z, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        if (imageView == null) {
            return;
        }
        C1010680cIZ.LIZ(new Callable() { // from class: X.0fs9
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Unit unit;
                GeckoResourceLoader geckoResourceLoader = this.a;
                InterfaceC1148070fsA interfaceC1148070fsALIZ = C1148210fsO.LIZ(geckoResourceLoader.LJI(), geckoResourceLoader.LIZ);
                GeckoResourceLoader geckoResourceLoader2 = this.a;
                int i3 = i;
                int i4 = imageView.getContext().getResources().getDisplayMetrics().densityDpi;
                geckoResourceLoader2.getClass();
                final BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = i3;
                options.inTargetDensity = i4;
                try {
                    try {
                        if (interfaceC1148070fsALIZ.LIZ(relativePath)) {
                            String strLIZIZ = interfaceC1148070fsALIZ.LIZIZ(relativePath);
                            if (strLIZIZ != null) {
                                GeckoResourceLoader geckoResourceLoader3 = this.a;
                                ImageView imageView2 = imageView;
                                String str = relativePath;
                                int i5 = i2;
                                geckoResourceLoader3.getClass();
                                C1010680cIZ.LIZIZ(new RunnableC1148030fs6(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(strLIZIZ, options), i5, imageView2, geckoResourceLoader3, 1, str, null));
                                unit = Unit.INSTANCE;
                            } else {
                                unit = null;
                            }
                        } else if (z) {
                            final GeckoResourceLoader geckoResourceLoader4 = this.a;
                            final ImageView imageView3 = imageView;
                            final String str2 = relativePath;
                            final int i6 = i2;
                            String strLJ = geckoResourceLoader4.LJ(str2);
                            final long jCurrentTimeMillis = System.currentTimeMillis();
                            Lighten.load(strLJ).download(new AbstractC542220L8f() { // from class: X.0fs8
                                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                                public final void onCompleted(final File file) {
                                    if (file != null && file.getAbsolutePath() != null) {
                                        final GeckoResourceLoader geckoResourceLoader5 = geckoResourceLoader4;
                                        final ImageView imageView4 = imageView3;
                                        final String str3 = str2;
                                        final BitmapFactory.Options options2 = options;
                                        final int i7 = i6;
                                        final long j = jCurrentTimeMillis;
                                        C1010680cIZ.LIZ(new Callable() { // from class: X.0fs7
                                            @Override // java.util.concurrent.Callable
                                            public final Object call() {
                                                String absolutePath = file.getAbsolutePath();
                                                if (absolutePath != null) {
                                                    GeckoResourceLoader geckoResourceLoader6 = geckoResourceLoader5;
                                                    ImageView imageView5 = imageView4;
                                                    String str4 = str3;
                                                    BitmapFactory.Options options3 = options2;
                                                    int i8 = i7;
                                                    Long lValueOf = Long.valueOf(System.currentTimeMillis() - j);
                                                    geckoResourceLoader6.getClass();
                                                    C1010680cIZ.LIZIZ(new RunnableC1148030fs6(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(absolutePath, options3), i8, imageView5, geckoResourceLoader6, 2, str4, lValueOf));
                                                    return Unit.INSTANCE;
                                                }
                                                return null;
                                            }
                                        });
                                    }
                                }

                                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                                public final void onFailed(Throwable th) {
                                    String message;
                                    final int i7 = i6;
                                    if (i7 > 0) {
                                        final ImageView imageView4 = imageView3;
                                        C1010680cIZ.LIZIZ(new Runnable() { // from class: X.0W7d
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                imageView4.setImageResource(i7);
                                            }
                                        });
                                    }
                                    GeckoResourceLoader geckoResourceLoader5 = geckoResourceLoader4;
                                    String str3 = geckoResourceLoader5.LIZ;
                                    String str4 = str2;
                                    if (th != null) {
                                        message = th.getMessage();
                                    } else {
                                        message = null;
                                    }
                                    GeckoResourceLoader.LJIIJJI(geckoResourceLoader5, 2, str3, str4, message, 32);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("use holder for file: ");
                                    sb.append(str2);
                                    CrashlyticsWrapper.log("GeckoResourceLoader", StringBuilderCache.release(sb));
                                }
                            });
                            GeckoResourceLoader geckoResourceLoader5 = this.a;
                            GeckoResourceLoader.LJIIL(geckoResourceLoader5, 0, 1, geckoResourceLoader5.LIZ, relativePath, null, null, 48);
                            unit = Unit.INSTANCE;
                        } else {
                            final int i7 = i2;
                            if (i7 > 0) {
                                final ImageView imageView4 = imageView;
                                C1010680cIZ.LIZIZ(new Runnable() { // from class: X.0W7b
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        imageView4.setImageResource(i7);
                                    }
                                });
                            }
                            GeckoResourceLoader geckoResourceLoader6 = this.a;
                            GeckoResourceLoader.LJIIJJI(geckoResourceLoader6, 1, geckoResourceLoader6.LIZ, relativePath, null, 48);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("use holder for file : ");
                            sb.append(relativePath);
                            CrashlyticsWrapper.log("GeckoResourceLoader", StringBuilderCache.release(sb));
                            unit = Unit.INSTANCE;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.ut.ge.GeckoResourceLoader$loadGeckoNinePatchImage$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                        final int i8 = i2;
                        if (i8 > 0) {
                            final ImageView imageView5 = imageView;
                            C1010680cIZ.LIZIZ(new Runnable() { // from class: X.0W7c
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    imageView5.setImageResource(i8);
                                }
                            });
                        }
                        GeckoResourceLoader geckoResourceLoader7 = this.a;
                        GeckoResourceLoader.LJIIJJI(geckoResourceLoader7, 1, geckoResourceLoader7.LIZ, relativePath, e.getMessage(), 32);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("use holder for file : ");
                        sb2.append(relativePath);
                        CrashlyticsWrapper.log("GeckoResourceLoader", StringBuilderCache.release(sb2));
                        unit = Unit.INSTANCE;
                    }
                    return unit;
                } finally {
                    interfaceC1148070fsALIZ.release();
                }
            }
        });
    }

    public final void LJIIIZ(final SmartImageView smartImageView, String relativePath, boolean z, final int i, final InterfaceC1148090fsC interfaceC1148090fsC) {
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        if (smartImageView == null) {
            return;
        }
        Context context = smartImageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LIZ(relativePath, z, context, new InterfaceC1148090fsC() { // from class: X.0fsD
            @Override // X.InterfaceC1148090fsC
            public final void onFail() {
                InterfaceC1148090fsC interfaceC1148090fsC2 = interfaceC1148090fsC;
                if (interfaceC1148090fsC2 != null) {
                    interfaceC1148090fsC2.onFail();
                }
                int i2 = i;
                if (i2 > 0) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(i2);
                    lightenImageRequestBuilderLoad.with(smartImageView.getContext());
                    lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                    lightenImageRequestBuilderLoad.into(smartImageView);
                    lightenImageRequestBuilderLoad.display();
                }
            }

            @Override // X.InterfaceC1148090fsC
            public final void onSuccess(Bitmap bitmap) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                InterfaceC1148090fsC interfaceC1148090fsC2 = interfaceC1148090fsC;
                if (interfaceC1148090fsC2 != null) {
                    interfaceC1148090fsC2.onSuccess(bitmap);
                }
                smartImageView.setImageBitmap(bitmap);
            }
        });
    }

    public static void LJIIJJI(GeckoResourceLoader geckoResourceLoader, int i, String str, String str2, String str3, int i2) {
        if ((i2 & 16) != 0) {
            str3 = null;
        }
        geckoResourceLoader.getClass();
        C1148130fsG c1148130fsG = new C1148130fsG(0, i, str, str2);
        c1148130fsG.LJFF = null;
        c1148130fsG.LJ = str3;
        C1148150fsI.LIZ(c1148130fsG);
        C1148150fsI.LIZ(new C1148130fsG(1, 3, geckoResourceLoader.LIZ, str2));
    }

    @Override // X.InterfaceC20545415Kv
    public final void LIZLLL(final String relativePath, SmartImageView imageView, int i, int i2, boolean z, final InterfaceC1148190fsM interfaceC1148190fsM) {
        String strLJ;
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        InterfaceC1148070fsA interfaceC1148070fsALIZ = C1148210fsO.LIZ(LJI(), this.LIZ);
        final Ref.IntRef intRef = new Ref.IntRef();
        try {
            try {
                if (interfaceC1148070fsALIZ.LIZ(relativePath)) {
                    intRef.element = 1;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("file://");
                    sb.append(interfaceC1148070fsALIZ.LIZIZ(relativePath));
                    strLJ = StringBuilderCache.release(sb);
                } else {
                    intRef.element = 2;
                    LJIIL(this, 0, 1, this.LIZ, relativePath, null, null, 48);
                    strLJ = LJ(relativePath);
                }
                final long jCurrentTimeMillis = System.currentTimeMillis();
                if (strLJ != null) {
                    if (intRef.element == 2 && i > 0) {
                        imageView.setPlaceholderImage(i);
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLJ);
                    lightenImageRequestBuilderLoad.into(imageView);
                    lightenImageRequestBuilderLoad.autoPlayAnimations(z);
                    lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                    lightenImageRequestBuilderLoad.LJIJI = i2;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("GeckoResourceLoader");
                    sb2.append(strLJ);
                    lightenImageRequestBuilderLoad.callerId(StringBuilderCache.release(sb2));
                    lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0fsF
                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onFailed(Uri uri, View view, Throwable th) {
                            String message;
                            InterfaceC1148190fsM interfaceC1148190fsM2 = interfaceC1148190fsM;
                            if (interfaceC1148190fsM2 != null) {
                                interfaceC1148190fsM2.onFail();
                            }
                            GeckoResourceLoader geckoResourceLoader = this;
                            int i3 = intRef.element;
                            String str = geckoResourceLoader.LIZ;
                            String str2 = relativePath;
                            String message2 = null;
                            if (th != null) {
                                message = th.getMessage();
                            } else {
                                message = null;
                            }
                            GeckoResourceLoader.LJIIJJI(geckoResourceLoader, i3, str, str2, message, 32);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("load webp fail type : ");
                            sb3.append(intRef.element);
                            sb3.append(" msg : ");
                            if (th != null) {
                                message2 = th.getMessage();
                            }
                            sb3.append(message2);
                            sb3.append(" file: ");
                            sb3.append(relativePath);
                            CrashlyticsWrapper.log("GeckoResourceLoader", StringBuilderCache.release(sb3));
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                            Long lValueOf;
                            InterfaceC1148190fsM interfaceC1148190fsM2 = interfaceC1148190fsM;
                            if (interfaceC1148190fsM2 != null) {
                                interfaceC1148190fsM2.onSuccess();
                            }
                            if (intRef.element == 2) {
                                lValueOf = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
                            } else {
                                lValueOf = null;
                            }
                            GeckoResourceLoader geckoResourceLoader = this;
                            GeckoResourceLoader.LJIIL(geckoResourceLoader, 1, intRef.element, geckoResourceLoader.LIZ, relativePath, null, lValueOf, 16);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("load webp success type : ");
                            sb3.append(intRef.element);
                            sb3.append(" file: ");
                            sb3.append(relativePath);
                            CrashlyticsWrapper.log("GeckoResourceLoader", StringBuilderCache.release(sb3));
                        }
                    });
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.ut.ge.gec8", "loweb1", "java/lang/Exception", ProfileManager.VERSION);
                if (interfaceC1148190fsM != null) {
                    interfaceC1148190fsM.onFail();
                }
                LJIIJJI(this, 1, this.LIZ, relativePath, e.getMessage(), 32);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("use holder for file: ");
                sb3.append(relativePath);
                CrashlyticsWrapper.log("GeckoResourceLoader", StringBuilderCache.release(sb3));
            }
        } finally {
            interfaceC1148070fsALIZ.release();
        }
    }

    public static void LJIIL(GeckoResourceLoader geckoResourceLoader, int i, int i2, String str, String str2, String str3, Long l, int i3) {
        if ((i3 & 16) != 0) {
            str3 = null;
        }
        if ((i3 & 32) != 0) {
            l = null;
        }
        geckoResourceLoader.getClass();
        C1148130fsG c1148130fsG = new C1148130fsG(i, i2, str, str2);
        c1148130fsG.LJ = str3;
        c1148130fsG.LJFF = l;
        C1148150fsI.LIZ(c1148130fsG);
    }
}
