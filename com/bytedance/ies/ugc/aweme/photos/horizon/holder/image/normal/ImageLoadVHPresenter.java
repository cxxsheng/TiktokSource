package com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal;

import X.C0G0D;
import X.C1349370l6q;
import X.C1660260tCH;
import X.C1660350tCQ;
import X.C1662730tGG;
import X.C1662890tGW;
import X.C1663080tGp;
import X.C1663270tH8;
import X.C1664320tIp;
import X.C1664360tIt;
import X.C1664430tJ0;
import X.C1664480tJ5;
import X.C1664870tJi;
import X.C1664940tJp;
import X.C1885490z3Y;
import X.C506860JnV;
import X.InterfaceC1664930tJo;
import X.InterfaceC1885430z3S;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.LruCache;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.ies.ugc.aweme.ab.PhotoDetailCropExperiment;
import com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.PhotosPageFragment;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.ImageLoadVHPresenter;
import com.bytedance.ies.ugc.aweme.photos.ui.scale.assemble.AssembleScaleView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.drawee.backends.pipeline.PipelineDraweeController;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.familiar.feed.api.pinch.context.IImageContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.photos.InteractTagViewGroup;
import com.ss.android.ugc.aweme.horizon.ab.BlurHashMetaDataSetting;
import com.ss.android.ugc.aweme.horizon.ab.PhotosBlurHashAB;
import com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.aweme.horizon.model.HorizonImageLoadParams;
import com.ss.android.ugc.aweme.horizon.model.HorizonModelHelper;
import com.ss.android.ugc.aweme.horizon.utils.HorizonPhotoUrlSelector;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.ugc.aweme.ImagePreview;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ImageLoadVHPresenter extends CommonVHPresenter implements InterfaceC1664930tJo {
    public final C1663270tH8 p;
    public final LottieAnimationView q;
    public final ImageView r;
    public final AssembleScaleView s;

    /* renamed from: t, reason: collision with root package name */
    public final InteractTagViewGroup f7800t;
    public final C1662730tGG u;
    public long v;
    public final AtomicBoolean w;
    public final Lazy x;

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1660310tCM
    public final String getTag() {
        return "ImageLoadVHPresenter";
    }

    @Override // X.InterfaceC1664930tJo
    public final View LIZ() {
        return this.a;
    }

    @Override // X.InterfaceC1664930tJo
    public final AssembleScaleView LIZJ() {
        return this.s;
    }

    @Override // X.InterfaceC1664930tJo
    public final View T4() {
        return this.s;
    }

    public final void LJIIJJI() {
        this.q.setVisibility(8);
        this.q.cancelAnimation();
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter, com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1663700tHp
    public final void LIZLLL(boolean z) {
        super.LIZLLL(z);
        LJIIJJI();
        ViewExtentionKt.LIZIZ(this.r, false);
        if (C1660350tCQ.LIZ.optimizeImage) {
            this.s.setAlpha(0.0f);
        } else {
            this.s.setPlaceholderImage((Drawable) null);
        }
        this.w.set(false);
        C1664320tIp.LIZIZ.LJFF(this.k.getAweme(), Integer.valueOf(this.s.hashCode()));
    }

    public final void LJIIJ(HorizonImageLoadParams horizonImageLoadParams) {
        Integer numValueOf;
        horizonImageLoadParams.LIZ = this.k.getEventType();
        horizonImageLoadParams.LIZIZ = this.k.LIZIZ().LJJJ.ordinal();
        horizonImageLoadParams.LJ = this.h;
        ICommonHorizonView commonHorizonView = this.k.getCommonHorizonView();
        String aid = null;
        if (commonHorizonView != null) {
            numValueOf = Integer.valueOf(commonHorizonView.getClipCount());
        } else {
            numValueOf = null;
        }
        horizonImageLoadParams.LJIIJJI = C0G0D.LJI(numValueOf);
        Aweme aweme = this.k.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        }
        horizonImageLoadParams.LJIIL = aid;
        horizonImageLoadParams.LJIILL = LiveAudienceAvatarConfig.V2;
        LruCache<String, String> lruCache = HorizonPhotoUrlSelector.LIZ;
        String strLIZJ = HorizonPhotoUrlSelector.LIZJ(this.k.getAweme());
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        horizonImageLoadParams.LJIIZILJ = strLIZJ;
        horizonImageLoadParams.LJIL = C1349370l6q.LIZJ();
    }

    public final void LJIILJJIL(Throwable th) {
        ImageUrlStruct urlStruct;
        String str;
        String strLJII;
        int i;
        String message;
        List<String> list;
        CommonHorizonStruct commonHorizonStruct = this.l;
        if (commonHorizonStruct != null) {
            urlStruct = commonHorizonStruct.getUrlStruct();
        } else {
            urlStruct = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.v;
        HorizonImageLoadParams horizonImageLoadParams = new HorizonImageLoadParams();
        horizonImageLoadParams.LJFF = jCurrentTimeMillis;
        horizonImageLoadParams.LIZJ = 0;
        if (urlStruct != null && (list = urlStruct.urlList) != null) {
            str = (String) CollectionsKt___CollectionsKt.getOrNull(list, 0);
        } else {
            str = null;
        }
        horizonImageLoadParams.LJIIJ = str;
        Lazy lazy = HorizonModelHelper.LIZ;
        String str2 = "";
        if (urlStruct == null) {
            strLJII = "";
        } else {
            strLJII = AwemeUtilKt.LJII(CollectionsKt__CollectionsJVMKt.listOf(urlStruct));
        }
        horizonImageLoadParams.LJJIIZI = strLJII;
        if (urlStruct != null) {
            i = urlStruct.clipType;
        } else {
            i = 0;
        }
        horizonImageLoadParams.LJIILJJIL = i;
        if (th != null && (message = th.getMessage()) != null) {
            str2 = message;
        }
        horizonImageLoadParams.LJII = str2;
        horizonImageLoadParams.LJIIIZ = 0;
        LJIIJ(horizonImageLoadParams);
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(this, "onImageLoadFail");
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "load_params", horizonImageLoadParams.LIZIZ(null));
        c1664430tJ0LIZ.LIZLLL();
        this.v = -1L;
        EnsureManager.ensureNotReachHere(th, "image play fail");
        HorizonImageLoadListener horizonImageLoadListener = this.k.LJJIII;
        if (horizonImageLoadListener != null) {
            horizonImageLoadListener.onFailed(horizonImageLoadParams);
        }
    }

    public final boolean LJIIL(CloseableStaticBitmap closeableStaticBitmap, String str) {
        Map<String, String> extraMap;
        String nickname;
        User author;
        if (closeableStaticBitmap != null && (extraMap = closeableStaticBitmap.getExtraMap()) != null) {
            Log log = Log.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isUsedAbility ");
            Aweme aweme = this.k.getAweme();
            if (aweme != null && (author = aweme.getAuthor()) != null) {
                nickname = author.getNickname();
            } else {
                nickname = null;
            }
            sb.append(nickname);
            sb.append(' ');
            sb.append(this.h);
            sb.append(' ');
            sb.append(extraMap);
            log.d("ImageLoadVHPresenter", StringBuilderCache.release(sb));
            return Intrinsics.areEqual(extraMap.get(str), "0");
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageLoadVHPresenter(C1662890tGW vhContext, C1663270tH8 ability) {
        super(vhContext);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.p = ability;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.loading_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.q = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.lg0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.r = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.lgv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.s = (AssembleScaleView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.lq4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f7800t = (InteractTagViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        ViewModel viewModel = new ViewModelProvider(this.d).get((Class<ViewModel>) C1662730tGG.class);
        Intrinsics.checkNotNullExpressionValue(viewModel, "ViewModelProvider(this).get(VM::class.java)");
        this.u = (C1662730tGG) viewModel;
        this.v = -1L;
        this.w = new AtomicBoolean(false);
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 119));
        this.o.imageContext = new IImageContext() { // from class: X.0tIr
            @Override // com.ss.android.ugc.aweme.familiar.feed.api.pinch.context.IImageContext
            public final Bitmap getBitmap() {
                Drawable drawable;
                BitmapDrawable bitmapDrawable;
                BitmapDrawable bitmapDrawable2;
                Bitmap bitmap;
                AbstractDraweeController abstractDraweeController;
                DraweeController controller = this.LIZ.s.getController();
                if ((controller instanceof PipelineDraweeController) && (abstractDraweeController = (AbstractDraweeController) controller) != null) {
                    drawable = abstractDraweeController.getDrawable();
                } else {
                    drawable = null;
                }
                if ((drawable instanceof BitmapDrawable) && (bitmapDrawable2 = (BitmapDrawable) drawable) != null && (bitmap = bitmapDrawable2.getBitmap()) != null) {
                    return bitmap;
                }
                Drawable drawable2 = this.LIZ.s.getDrawable();
                if (!(drawable2 instanceof BitmapDrawable) || (bitmapDrawable = (BitmapDrawable) drawable2) == null) {
                    return null;
                }
                return bitmapDrawable.getBitmap();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter
    public final void LJIIIIZZ(CommonHorizonStruct struct, int i) {
        ImagePreview imagePreview;
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(struct, "struct");
        final ImageUrlStruct urlStruct = struct.getUrlStruct();
        if (!this.p.LJIIL(this.h, this.k) && urlStruct != null && (imagePreview = urlStruct.preview) != null) {
            String str2 = imagePreview.data;
            if (str2 != null && str2.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z && (str = imagePreview.metaKey) != null && str.length() != 0) {
                String str3 = (String) ((Map) BlurHashMetaDataSetting.LIZIZ.getValue()).get(imagePreview.metaKey);
                if (str3 != null && str3.length() != 0) {
                    if (((PhotosBlurHashAB.BlurHashConfig) PhotosBlurHashAB.LIZIZ.getValue()).getEnable()) {
                        this.s.setPreviewHashImage(str3, imagePreview.data, new C1885490z3Y((int) imagePreview.type, 1, 1, urlStruct.width, urlStruct.height), new InterfaceC1885430z3S() { // from class: X.0tIk
                            @Override // X.InterfaceC1885430z3S
                            public final void LIZ(String str4, String str5) {
                                this.LIZ.LJIILIIL(str4, str5, urlStruct);
                            }

                            @Override // X.InterfaceC1885430z3S
                            public final void LIZIZ(long j, Bitmap bitmap) {
                                Long lValueOf;
                                ImageLoadVHPresenter imageLoadVHPresenter = this.LIZ;
                                ImageUrlStruct imageUrlStruct = urlStruct;
                                imageLoadVHPresenter.getClass();
                                C1664360tIt c1664360tIt = new C1664360tIt();
                                c1664360tIt.LIZIZ = (int) j;
                                ImagePreview imagePreview2 = imageUrlStruct.preview;
                                if (imagePreview2 != null) {
                                    lValueOf = Long.valueOf(imagePreview2.type);
                                } else {
                                    lValueOf = null;
                                }
                                c1664360tIt.LJFF = lValueOf;
                                c1664360tIt.LIZJ = 1;
                                c1664360tIt.LIZ = imageLoadVHPresenter.h;
                                HorizonImageLoadListener horizonImageLoadListener = imageLoadVHPresenter.k.LJJIII;
                                if (horizonImageLoadListener != null) {
                                    horizonImageLoadListener.onBlurHashCompleted(c1664360tIt);
                                }
                                C417520GIp.LIZ(new ALambdaS864S0100000_33(imageLoadVHPresenter, 118));
                                if (((PhotosBlurHashAB.BlurHashConfig) PhotosBlurHashAB.LIZIZ.getValue()).getCalculateByBlurHash()) {
                                    imageLoadVHPresenter.LJIIIZ(imageUrlStruct.uri, bitmap, null);
                                }
                            }
                        });
                    }
                } else {
                    LJIILIIL(null, "metadata is invalid", urlStruct);
                }
            } else {
                LJIILIIL(null, "preview data is invalid", urlStruct);
            }
        }
        this.u.a.LIZJ(this.d, new C506860JnV(new ALambdaS917S0100000_33(this, 106)));
        this.u.b.LIZJ(this.d, new C506860JnV(new ALambdaS917S0100000_33(this, 107)));
        this.u.c.LIZJ(this.d, new C506860JnV(new ALambdaS917S0100000_33(this, 108)));
        HorizonImageLoadListener horizonImageLoadListener = this.k.LJJIII;
        if (horizonImageLoadListener != null) {
            horizonImageLoadListener.onStarted(i);
        }
        LottieAnimationView lottieAnimationView = this.q;
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.playAnimation();
        this.v = System.currentTimeMillis();
        this.s.setRealContainer(this);
        List<String> list = struct.getUrlStruct().urlList;
        if (list != null && !list.isEmpty()) {
            ViewExtentionKt.LIZIZ(this.r, false);
            return;
        }
        LJIIJJI();
        LJIILJJIL(new Throwable("url is null"));
        ViewExtentionKt.LIZIZ(this.r, true);
    }

    public final void LJIILIIL(String str, String str2, ImageUrlStruct imageUrlStruct) {
        Long lValueOf;
        C1664360tIt c1664360tIt = new C1664360tIt();
        ImagePreview imagePreview = imageUrlStruct.preview;
        if (imagePreview != null) {
            lValueOf = Long.valueOf(imagePreview.type);
        } else {
            lValueOf = null;
        }
        c1664360tIt.LJFF = lValueOf;
        c1664360tIt.LIZJ = 0;
        c1664360tIt.LIZ = this.h;
        c1664360tIt.LIZLLL = str2;
        c1664360tIt.LJ = str;
        HorizonImageLoadListener horizonImageLoadListener = this.k.LJJIII;
        if (horizonImageLoadListener != null) {
            horizonImageLoadListener.onBlurHashCompleted(c1664360tIt);
        }
    }

    public final void LJIIIZ(String str, Bitmap bitmap, C1664940tJp c1664940tJp) {
        if (bitmap == null || !this.w.compareAndSet(false, true)) {
            return;
        }
        C1664870tJi c1664870tJi = new C1664870tJi(this.k.LIZIZ().LJJJJL, this.k.getAweme(), this.k.getEventType());
        C1664320tIp c1664320tIp = C1664320tIp.LIZIZ;
        if (c1664320tIp.LJIIIIZZ(this.k)) {
            c1664320tIp.LIZ(c1664940tJp, str, c1664870tJi, this);
        } else {
            c1664320tIp.LJI(bitmap, str, c1664870tJi, this);
        }
        C1664480tJ5 c1664480tJ5 = PhotoDetailCropExperiment.LIZ;
        if (PhotoDetailCropExperiment.LIZLLL(this.k.getAweme()) && (LJFF() instanceof PhotosPageFragment) && !Intrinsics.areEqual(((C1663080tGp) this.x.getValue()).e.getValue(), Boolean.TRUE)) {
            CoroutinesUtilsKt.LIZIZ(new ALambdaS864S0100000_33(this, 117));
        }
    }
}
