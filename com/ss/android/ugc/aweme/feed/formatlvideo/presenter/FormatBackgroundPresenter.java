package com.ss.android.ugc.aweme.feed.formatlvideo.presenter;

import X.C1348700l5l;
import X.C1776610wDw;
import X.C2227308hI;
import X.C224500n2;
import X.C2260811DUe;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.view.View;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.BitmapSupplier;
import com.bytedance.lighten.core.listener.IBitmapFactory;
import com.bytedance.lighten.core.listener.ITransform;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.postprocessors.BlurPostProcessor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.formatlvideo.paid.abtest.BlurTransformExperiment;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.LVideoPreviewConfig;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS321S0300000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class FormatBackgroundPresenter extends C1348700l5l {
    public final View u;
    public SmartImageView v;
    public C2260811DUe w;
    public boolean x;

    @Override // X.C1348700l5l
    public final void LJJIZ() {
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS879S0100000_48(this, 123));
    }

    public final void LJJJJ() {
        SmartImageView smartImageView;
        SmartImageView smartImageView2;
        IPadCommonServiceDelegate iPadCommonServiceDelegate = IPadCommonServiceDelegate.INSTANCE;
        if (iPadCommonServiceDelegate.isPad() && iPadCommonServiceDelegate.LIZIZ()) {
            SmartImageView smartImageView3 = this.v;
            if (smartImageView3 != null) {
                smartImageView3.setVisibility(8);
            }
        } else if (this.x && (smartImageView = this.v) != null) {
            smartImageView.setVisibility(0);
        }
        if (!this.x) {
            boolean z = C224500n2.LIZ;
            if (C224500n2.LIZ && (smartImageView2 = this.v) != null) {
                smartImageView2.setVisibility(8);
            }
        }
    }

    public FormatBackgroundPresenter(View view) {
        this.u = view;
    }

    @Override // X.C1348700l5l
    public void LJJIL(View view, VideoItemParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS321S0300000_48(model, this, view, 6));
    }

    public final void LJJJIL(SmartImageView imageView, VideoItemParams model, boolean z) {
        LVideoPreviewConfig lVideoPreviewConfig;
        List<String> urlList;
        LVideoBriefStruct lVideoBriefStruct;
        UrlModel urlModel;
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(model, "model");
        imageView.setBackgroundColor(ResourcesCompat.getColor(getQContext().context().getResources(), R.color.__res_0x7f0603d9, null));
        Aweme aweme = model.getAweme();
        if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null) {
            lVideoPreviewConfig = lVideoBriefStruct.config;
            if (lVideoPreviewConfig != null && (urlModel = lVideoPreviewConfig.backgroudCover) != null) {
                urlList = urlModel.getUrlList();
            }
            if (urlList == null && !urlList.isEmpty()) {
                if (z) {
                    imageView.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(((C1776610wDw) BlurTransformExperiment.LIZIZ.getValue()).LIZIZ()));
                    Intrinsics.checkNotNull(lVideoPreviewConfig);
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(lVideoPreviewConfig.backgroudCover));
                    final Context context = imageView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    lightenImageRequestBuilderLoad.transform(new ITransform(context) { // from class: X.0wDv
                        public final Context LIZ;

                        @Override // com.bytedance.lighten.core.listener.ITransform
                        public final String getKey() {
                            return "BlurTransform";
                        }

                        {
                            Intrinsics.checkNotNullParameter(context, "context");
                            this.LIZ = context;
                        }

                        @Override // com.bytedance.lighten.core.listener.ITransform
                        public final BitmapSupplier transform(Bitmap srcBitmap, IBitmapFactory factory) {
                            Intrinsics.checkNotNullParameter(srcBitmap, "srcBitmap");
                            Intrinsics.checkNotNullParameter(factory, "factory");
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            try {
                                Bitmap.Config config = srcBitmap.getConfig();
                                Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
                                if (config != config2) {
                                    Bitmap bitmapCopy = srcBitmap.copy(config2, true);
                                    Intrinsics.checkNotNullExpressionValue(bitmapCopy, "copy(...)");
                                    srcBitmap = bitmapCopy;
                                }
                                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(srcBitmap.getWidth(), srcBitmap.getHeight(), Bitmap.Config.ARGB_8888);
                                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                                int iLIZJ = ((C1776610wDw) BlurTransformExperiment.LIZIZ.getValue()).LIZJ();
                                if (1 <= iLIZJ) {
                                    int i = 1;
                                    while (true) {
                                        new BlurPostProcessor(((C1776610wDw) BlurTransformExperiment.LIZIZ.getValue()).LIZ(), this.LIZ, 1).process(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, srcBitmap);
                                        if (i == iLIZJ) {
                                            break;
                                        }
                                        i++;
                                        Bitmap bitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = srcBitmap;
                                        srcBitmap = bitmap;
                                    }
                                    srcBitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("BlurPostProcessor cost:");
                                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                StringBuilderCache.release(sb);
                                Result.m1866constructorimpl(0);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.for21.pre.blu10", "tra2", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                            BitmapSupplier bitmapSupplierCreateBitmap = factory.createBitmap(srcBitmap);
                            Intrinsics.checkNotNullExpressionValue(bitmapSupplierCreateBitmap, "createBitmap(...)");
                            return bitmapSupplierCreateBitmap;
                        }
                    });
                    lightenImageRequestBuilderLoad.into(imageView);
                    lightenImageRequestBuilderLoad.display();
                } else {
                    imageView.setColorFilter((ColorFilter) null);
                    Intrinsics.checkNotNull(lVideoPreviewConfig);
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(lVideoPreviewConfig.backgroudCover));
                    lightenImageRequestBuilderLoad2.into(imageView);
                    lightenImageRequestBuilderLoad2.display();
                }
                this.x = true;
                return;
            }
            imageView.setController(null);
            this.x = false;
        }
        lVideoPreviewConfig = null;
        urlList = null;
        if (urlList == null) {
        }
        imageView.setController(null);
        this.x = false;
    }
}
