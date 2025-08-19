package com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule;

import X.C1692800u2l;
import X.C1697760uAl;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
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
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapePayNoPreviewModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapePayNoPreviewModule";
    }

    public LandscapePayNoPreviewModule() {
        super(-1, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return new LandscapeFragmentBasePresenter(fragment) { // from class: X.08u7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
            public final void LLLFZ(View view, QModel qModel) {
                LandscapeFeedItem landscapeFeedItem;
                Aweme aweme;
                Video video;
                UrlModel cover;
                Intrinsics.checkNotNullParameter(view, "view");
                if (!(qModel instanceof LandscapeFeedItem) || (landscapeFeedItem = (LandscapeFeedItem) qModel) == null || (aweme = landscapeFeedItem.getAweme()) == null) {
                    return;
                }
                SmartImageView smartImageView = (SmartImageView) view;
                if (C1692800u2l.LJ(aweme) && !C1697760uAl.LIZIZ.LJIILIIL(aweme)) {
                    ViewExtensionsKt.LJIIIIZZ(smartImageView);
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
                        lightenImageRequestBuilderLoad.transform(new ITransform(context) { // from class: X.0wDs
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
                                System.currentTimeMillis();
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
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon.lan.hom.pre.fra.blu10", "tra2", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                }
                                BitmapSupplier bitmapSupplierCreateBitmap = factory.createBitmap(srcBitmap);
                                Intrinsics.checkNotNullExpressionValue(bitmapSupplierCreateBitmap, "createBitmap(...)");
                                return bitmapSupplierCreateBitmap;
                            }
                        });
                        lightenImageRequestBuilderLoad.into(smartImageView);
                        lightenImageRequestBuilderLoad.display();
                        return;
                    }
                    smartImageView.setController(null);
                    return;
                }
                smartImageView.setController(null);
                ViewExtensionsKt.makeGone(smartImageView);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme;
        if (qModel instanceof LandscapeFeedItem) {
            landscapeFeedItem = (LandscapeFeedItem) qModel;
        } else {
            landscapeFeedItem = null;
        }
        if (landscapeFeedItem == null || (aweme = landscapeFeedItem.getAweme()) == null || !C1692800u2l.LJ(aweme) || C1697760uAl.LIZIZ.LJIILIIL(aweme)) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        SmartImageView smartImageView = new SmartImageView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new FrameLayout.LayoutParams(-1, -1));
        return smartImageView;
    }
}
