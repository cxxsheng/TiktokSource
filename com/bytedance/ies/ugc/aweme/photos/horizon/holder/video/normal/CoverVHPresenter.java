package com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal;

import X.C1660260tCH;
import X.C1662670tGA;
import X.C1662890tGW;
import X.C1664360tIt;
import X.C1664430tJ0;
import X.C1885490z3Y;
import X.C2226908hE;
import X.C2333908yU;
import X.InterfaceC1885430z3S;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal.CoverVHPresenter;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.PipelineDraweeController;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.interfaces.DraweeController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.pinch.context.IImageContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.ab.BlurHashMetaDataSetting;
import com.ss.android.ugc.aweme.horizon.ab.PhotosBlurHashAB;
import com.ss.android.ugc.aweme.horizon.ability.ExtendVideoHolderAbility;
import com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener;
import com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.aweme.horizon.model.HorizonImageLoadParams;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.ImagePreview;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class CoverVHPresenter extends CommonVHPresenter {
    public final ExtendVideoHolderAbility p;
    public final LottieAnimationView q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final C1662670tGA f7802t;
    public long u;
    public long v;
    public long w;
    public boolean x;
    public HorizonImageLoadParams y;

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1660310tCM
    public final String getTag() {
        return "CoverVHPresenter";
    }

    public final SmartImageView LJIIIZ() {
        return (SmartImageView) this.r.getValue();
    }

    public final void LJIIJJI() {
        this.q.setVisibility(8);
        this.q.cancelAnimation();
        C1660260tCH.LIZ(this, "hideLoadingAnimation").LIZLLL();
    }

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1660690tCy
    public final void onViewHolderUnSelected() {
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(this, "onViewHolderUnSelected");
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "hash_code", Integer.valueOf(hashCode()));
        c1664430tJ0LIZ.LIZLLL();
    }

    public final HorizonImageLoadParams LJIIJ() {
        int i;
        String str;
        String aid;
        List<ImageUrlStruct> list;
        ImageUrlStruct urlStruct;
        ImageUrlStruct urlStruct2;
        if (this.y == null) {
            HorizonImageLoadParams horizonImageLoadParams = new HorizonImageLoadParams();
            horizonImageLoadParams.LIZ = this.k.getEventType();
            horizonImageLoadParams.LIZIZ = this.k.LIZIZ().LJJJ.ordinal();
            horizonImageLoadParams.LJ = this.h;
            CommonHorizonStruct commonHorizonStruct = this.l;
            int size = 0;
            if (commonHorizonStruct != null && (urlStruct2 = commonHorizonStruct.getUrlStruct()) != null) {
                i = urlStruct2.clipType;
            } else {
                i = 0;
            }
            horizonImageLoadParams.LJIILJJIL = i;
            CommonHorizonStruct commonHorizonStruct2 = this.l;
            if (commonHorizonStruct2 == null || (urlStruct = commonHorizonStruct2.getUrlStruct()) == null || (str = urlStruct.uri) == null) {
                str = "";
            }
            horizonImageLoadParams.LJIIJ = str;
            Aweme aweme = this.k.getAweme();
            if (aweme != null && (list = aweme.images) != null) {
                size = list.size();
            }
            horizonImageLoadParams.LJIIJJI = size;
            Aweme aweme2 = this.k.getAweme();
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            horizonImageLoadParams.LJIIL = aid;
            this.y = horizonImageLoadParams;
        }
        HorizonImageLoadParams horizonImageLoadParams2 = this.y;
        Intrinsics.checkNotNull(horizonImageLoadParams2);
        return horizonImageLoadParams2;
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter, com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1663700tHp
    public final void LIZLLL(boolean z) {
        super.LIZLLL(z);
        LJIIJJI();
        this.y = null;
        this.x = false;
        this.u = -1L;
        this.v = -1L;
        this.w = -1L;
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(this, "unBind");
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "hash_code", Integer.valueOf(hashCode()));
        c1664430tJ0LIZ.LIZLLL();
    }

    public final void LJIILIIL(Throwable th) {
        User author;
        String message;
        long jCurrentTimeMillis = 0;
        if (this.v > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - this.v;
        }
        this.w = jCurrentTimeMillis;
        HorizonImageLoadListener horizonImageLoadListener = this.k.LJJIII;
        String nickname = null;
        if (horizonImageLoadListener != null) {
            HorizonImageLoadParams horizonImageLoadParamsLJIIJ = LJIIJ();
            horizonImageLoadParamsLJIIJ.LIZJ = 0;
            horizonImageLoadParamsLJIIJ.LJFF = this.w;
            horizonImageLoadParamsLJIIJ.LJIIIZ = 0;
            if (th == null || (message = th.getMessage()) == null) {
                message = "";
            }
            horizonImageLoadParamsLJIIJ.LJII = message;
            horizonImageLoadListener.onFailed(horizonImageLoadParamsLJIIJ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCoverLoadFailed: pos=");
        sb.append(this.h);
        sb.append(' ');
        Aweme aweme = this.k.getAweme();
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        }
        sb.append(nickname);
        StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverVHPresenter(C1662890tGW vhContext, ExtendVideoHolderAbility ability) {
        super(vhContext);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.p = ability;
        this.q = (LottieAnimationView) this.e.LIZIZ(R.id.loading_view);
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 123));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 124));
        ViewModel viewModel = new ViewModelProvider(this.d).get((Class<ViewModel>) C1662670tGA.class);
        Intrinsics.checkNotNullExpressionValue(viewModel, "ViewModelProvider(innerOwner).get(VM::class.java)");
        this.f7802t = (C1662670tGA) viewModel;
        this.u = -1L;
        this.v = -1L;
        this.w = -1L;
        this.o.imageContext = new IImageContext() { // from class: X.0tIs
            @Override // com.ss.android.ugc.aweme.familiar.feed.api.pinch.context.IImageContext
            public final Bitmap getBitmap() {
                DraweeController controller;
                Drawable drawable;
                BitmapDrawable bitmapDrawable;
                AbstractDraweeController abstractDraweeController;
                SmartImageView smartImageViewLJIIIZ = this.LIZ.LJIIIZ();
                if (smartImageViewLJIIIZ != null) {
                    controller = smartImageViewLJIIIZ.getController();
                } else {
                    controller = null;
                }
                if ((controller instanceof PipelineDraweeController) && (abstractDraweeController = (AbstractDraweeController) controller) != null) {
                    drawable = abstractDraweeController.getDrawable();
                } else {
                    drawable = null;
                }
                if (!(drawable instanceof BitmapDrawable) || (bitmapDrawable = (BitmapDrawable) drawable) == null) {
                    return null;
                }
                return bitmapDrawable.getBitmap();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter
    public final void LJIIIIZZ(CommonHorizonStruct struct, int i) {
        List<String> list;
        Aweme aweme;
        List<ImageUrlStruct> list2;
        final ImageUrlStruct imageUrlStruct;
        ImagePreview imagePreview;
        String str;
        SmartImageView smartImageViewLJIIIZ;
        Intrinsics.checkNotNullParameter(struct, "struct");
        C2226908hE c2226908hELIZLLL = this.p.LIZLLL(struct);
        if (c2226908hELIZLLL != null) {
            list = c2226908hELIZLLL.LIZIZ;
        } else {
            list = null;
        }
        if (list == null || list.isEmpty()) {
            LJIILIIL(new Throwable("url is null"));
        }
        View view = (View) this.s.getValue();
        if (view != null) {
            ViewExtensionsKt.makeGone(view);
        }
        if (!this.x && this.p.LJ()) {
            SmartImageView smartImageViewLJIIIZ2 = LJIIIZ();
            if (smartImageViewLJIIIZ2 != null) {
                smartImageViewLJIIIZ2.setAlpha(0.0f);
            }
            CoroutinesUtilsKt.LJIIJJI(new CoverVHPresenter$hideCoverTemp$1(this, null));
        }
        if (!this.p.LJIIJ(this.k) && (aweme = this.k.getAweme()) != null && (list2 = aweme.images) != null && (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list2, this.h)) != null && (imagePreview = imageUrlStruct.preview) != null) {
            String str2 = imagePreview.data;
            if (str2 != null && str2.length() != 0 && (str = imagePreview.metaKey) != null && str.length() != 0) {
                String str3 = (String) ((Map) BlurHashMetaDataSetting.LIZIZ.getValue()).get(imagePreview.metaKey);
                if (str3 != null && str3.length() != 0) {
                    if (((PhotosBlurHashAB.BlurHashConfig) PhotosBlurHashAB.LIZIZ.getValue()).getEnable() && (smartImageViewLJIIIZ = LJIIIZ()) != null) {
                        smartImageViewLJIIIZ.setPreviewHashImage(str3, imagePreview.data, new C1885490z3Y((int) imagePreview.type, 1, 1, imageUrlStruct.width, imageUrlStruct.height), new InterfaceC1885430z3S() { // from class: X.0tIm
                            @Override // X.InterfaceC1885430z3S
                            public final void LIZ(String str4, String str5) {
                                this.LIZ.LJIIL(str4, str5, imageUrlStruct);
                            }

                            @Override // X.InterfaceC1885430z3S
                            public final void LIZIZ(long j, Bitmap bitmap) {
                                Long lValueOf;
                                CoverVHPresenter coverVHPresenter = this.LIZ;
                                ImageUrlStruct imageUrlStruct2 = imageUrlStruct;
                                coverVHPresenter.getClass();
                                C1664360tIt c1664360tIt = new C1664360tIt();
                                c1664360tIt.LIZIZ = (int) j;
                                ImagePreview imagePreview2 = imageUrlStruct2.preview;
                                if (imagePreview2 != null) {
                                    lValueOf = Long.valueOf(imagePreview2.type);
                                } else {
                                    lValueOf = null;
                                }
                                c1664360tIt.LJFF = lValueOf;
                                c1664360tIt.LIZJ = 1;
                                c1664360tIt.LIZ = coverVHPresenter.h;
                                HorizonImageLoadListener horizonImageLoadListener = coverVHPresenter.k.LJJIII;
                                if (horizonImageLoadListener != null) {
                                    horizonImageLoadListener.onBlurHashCompleted(c1664360tIt);
                                }
                                C417520GIp.LIZ(new ALambdaS864S0100000_33(coverVHPresenter, 125));
                            }
                        });
                    }
                } else {
                    LJIIL(null, "metadata is invalid", imageUrlStruct);
                }
            } else {
                LJIIL(null, "preview data is invalid", imageUrlStruct);
            }
        }
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(this, "onBind");
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "position", Integer.valueOf(i));
        c1664430tJ0LIZ.LIZLLL();
        this.f7802t.b.LIZJ(this.d, new C2333908yU(new ALambdaS917S0100000_33(this, 113)));
        this.f7802t.c.LIZJ(this.d, new C2333908yU(new ALambdaS917S0100000_33(this, 114)));
        this.f7802t.d.LIZJ(this.d, new C2333908yU(new ALambdaS917S0100000_33(this, 115)));
        this.f7802t.e.LIZJ(this.d, new C2333908yU(new ALambdaS917S0100000_33(this, 116)));
        this.f7802t.f3594m.LIZJ(this.d, new C2333908yU(new ALambdaS917S0100000_33(this, 117)));
        this.o.g.LIZJ(this.d, new C2333908yU(new ALambdaS917S0100000_33(this, 118)));
    }

    public final void LJIIL(String str, String str2, ImageUrlStruct imageUrlStruct) {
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
}
