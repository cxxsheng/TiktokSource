package com.ss.android.ugc.aweme.payment.qmodule;

import X.C1690800tzX;
import X.C1692470u2E;
import X.C1692480u2F;
import X.C1692800u2l;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C818150VwQ;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.BitmapSupplier;
import com.bytedance.lighten.core.listener.IBitmapFactory;
import com.bytedance.lighten.core.listener.ITransform;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.postprocessors.BlurPostProcessor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedBlurCoverModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBlurCoverModule";
    }

    public FeedBlurCoverModule() {
        super(R.id.iiz);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C818150VwQ() { // from class: X.08u8
            public SmartImageView a;

            @Override // X.C818150VwQ
            public final void onBindSafe(QModel qModel) {
                Aweme aweme;
                Video video;
                UrlModel cover;
                super.onBindSafe(qModel);
                VideoItemParams videoItemParams = this.videoItemParams;
                if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                    View view = getView();
                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.lighten.loader.SmartImageView");
                    SmartImageView smartImageView = (SmartImageView) view;
                    this.a = smartImageView;
                    Intrinsics.checkNotNull(smartImageView);
                    Video video2 = aweme.getVideo();
                    if ((video2 == null || (cover = video2.getThumbCover()) == null) && ((video = aweme.getVideo()) == null || (cover = video.getMediumCover()) == null)) {
                        Video video3 = aweme.getVideo();
                        if (video3 != null) {
                            cover = video3.getCover();
                        } else {
                            cover = null;
                        }
                    }
                    smartImageView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(smartImageView.getContext(), R.color.__res_0x7f0603d9));
                    if (cover != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
                        final Context context = smartImageView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        lightenImageRequestBuilderLoad.transform(new ITransform(context) { // from class: X.0wDu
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
                                    new BlurPostProcessor(25, this.LIZ, 1).process(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, srcBitmap);
                                    srcBitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                                    Result.m1866constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pay.qp.blu10", "tra2", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                }
                                BitmapSupplier bitmapSupplierCreateBitmap = factory.createBitmap(srcBitmap);
                                Intrinsics.checkNotNullExpressionValue(bitmapSupplierCreateBitmap, "createBitmap(...)");
                                return bitmapSupplierCreateBitmap;
                            }
                        });
                        lightenImageRequestBuilderLoad.into(smartImageView);
                        lightenImageRequestBuilderLoad.display();
                    } else {
                        smartImageView.setController(null);
                    }
                    SmartImageView smartImageView2 = this.a;
                    if (smartImageView2 != null) {
                        ViewExtensionsKt.LJIIIIZZ(smartImageView2);
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel instanceof VideoItemParams) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (videoItemParams.getAweme() != null) {
                if (C1692800u2l.LJ(videoItemParams.getAweme())) {
                    return 0;
                }
                if (C1693080u3D.LJIILJJIL(videoItemParams.getAweme())) {
                    if (!C1692480u2F.LIZIZ(videoItemParams.getAweme())) {
                        return 8;
                    }
                    return 0;
                }
                if ((C1692470u2E.LJ(videoItemParams.getAweme()) || C1693080u3D.LJIILL(videoItemParams.getAweme())) && !C1693090u3E.LJFF(videoItemParams.getAweme()) && !C1693090u3E.LJJ(videoItemParams.getAweme())) {
                    if (!C1692470u2E.LJI(videoItemParams.getAweme()) && !C1690800tzX.LIZJ(videoItemParams.getAweme())) {
                        return 8;
                    }
                    return 0;
                }
            }
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        SmartImageView smartImageView = new SmartImageView(context);
        smartImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new FrameLayout.LayoutParams(-1, -1, 17));
        return smartImageView;
    }
}
