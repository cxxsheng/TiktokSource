package com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.viewholder;

import X.AbstractC1662280tFX;
import X.AbstractC1663320tHD;
import X.C0B9L;
import X.C1661240tDr;
import X.C1663350tHG;
import X.C1664260tIj;
import X.C1664500tJ7;
import X.C1664810tJc;
import X.C1665420tKb;
import X.C1665620tKv;
import X.C1665820tLF;
import X.C1667410tNo;
import X.C1885490z3Y;
import X.C418520GMl;
import X.C831880WdT;
import X.InterfaceC1661880tEt;
import X.InterfaceC1664930tJo;
import X.InterfaceC1885430z3S;
import X.InterfaceC831900WdV;
import Y.ACListenerS43S0100000_6;
import Y.AObjectS87S0200000_33;
import Y.ATListenerS639S0100000_33;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.ui.scale.assemble.AssembleScaleView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.PipelineDraweeController;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.interfaces.DraweeController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.InteractStickerContainer;
import com.ss.android.ugc.aweme.base.InteractStickerLayoutManager;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.viewholder.SlidesDetailPhotoItemViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.photos.InteractTagViewGroup;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.horizon.ab.BlurHashMetaDataSetting;
import com.ss.android.ugc.aweme.horizon.ab.PhotosBlurHashAB;
import com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener;
import com.ss.android.ugc.aweme.horizon.model.HorizonImageLoadParams;
import com.ss.android.ugc.aweme.horizon.model.HorizonModelHelper;
import com.ss.android.ugc.aweme.horizon.utils.CommonHorizonUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchInteractionStickersWhitelistSettings;
import com.ss.android.ugc.aweme.search.api.spv.model.ScaleType;
import com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext;
import com.ss.android.ugc.aweme.setting.StickersContainerUnify;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.aweme.utils.StickerUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ImagePreview;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.PhotoModel;
import com.ss.ugc.aweme.TagBean;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes28.dex */
public final class SlidesDetailPhotoItemViewHolder extends AbstractC1663320tHD implements InterfaceC1664930tJo, InterfaceC1661880tEt {
    public final AssembleScaleView n;
    public final LottieAnimationView o;
    public final ImageView p;
    public final InteractTagViewGroup q;
    public final InteractStickerContainer r;
    public final InteractStickerContainer s;

    /* renamed from: t, reason: collision with root package name */
    public InteractStickerParams f9441t;
    public ImageUrlStruct u;
    public C1664260tIj v;
    public final AObjectS87S0200000_33 w;

    @Override // X.InterfaceC1664930tJo
    public final View LIZ() {
        return this.a;
    }

    @Override // X.AbstractC1662280tFX, X.InterfaceC1661750tEg
    public final View LIZIZ() {
        return this.n;
    }

    @Override // X.InterfaceC1664930tJo
    public final AssembleScaleView LIZJ() {
        return this.n;
    }

    @Override // X.InterfaceC1664930tJo
    public final View T4() {
        return this.n;
    }

    public final void LJIIIZ() {
        if (PhotosScaleService.INSTANCE.LJIIIZ()) {
            ViewCompat.postOnAnimation(this.d, new Runnable() { // from class: X.0tDt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIIIZ();
                }
            });
        } else {
            ViewCompat.postOnAnimation(this.d, new Runnable() { // from class: X.0tFY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJFF();
                }
            });
        }
    }

    @Override // X.InterfaceC1661880tEt
    public final void tryDismissInteractStickerPop() {
        InteractStickerLayoutManager layoutManager;
        InteractStickerLayoutManager layoutManager2;
        InteractStickerContainer interactStickerContainer = this.r;
        if (interactStickerContainer != null && (layoutManager2 = interactStickerContainer.getLayoutManager()) != null) {
            layoutManager2.LIZ();
        }
        InteractStickerContainer interactStickerContainer2 = this.s;
        if (interactStickerContainer2 != null && (layoutManager = interactStickerContainer2.getLayoutManager()) != null) {
            layoutManager.LIZ();
        }
    }

    @Override // X.AbstractC1662280tFX, X.InterfaceC1661750tEg
    public final Bitmap getBitmap() {
        DraweeController controller;
        Drawable drawable;
        Drawable drawable2;
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        Bitmap bitmap;
        AbstractDraweeController abstractDraweeController;
        AssembleScaleView assembleScaleView = this.n;
        if (assembleScaleView != null) {
            controller = assembleScaleView.getController();
        } else {
            controller = null;
        }
        if ((controller instanceof PipelineDraweeController) && (abstractDraweeController = (AbstractDraweeController) controller) != null) {
            drawable = abstractDraweeController.getDrawable();
        } else {
            drawable = null;
        }
        if ((drawable instanceof BitmapDrawable) && (bitmapDrawable2 = (BitmapDrawable) drawable) != null && (bitmap = bitmapDrawable2.getBitmap()) != null) {
            return bitmap;
        }
        AssembleScaleView assembleScaleView2 = this.n;
        if (assembleScaleView2 != null) {
            drawable2 = assembleScaleView2.getDrawable();
        } else {
            drawable2 = null;
        }
        if (!(drawable2 instanceof BitmapDrawable) || (bitmapDrawable = (BitmapDrawable) drawable2) == null) {
            return null;
        }
        return bitmapDrawable.getBitmap();
    }

    @Override // X.AbstractC1662280tFX
    public final void LJFF() {
        ImageUrlStruct urlStruct;
        PhotoModel photoModel = this.i;
        if (photoModel != null && (urlStruct = photoModel.getUrlStruct()) != null) {
            LJIIJ(urlStruct.width, urlStruct.height);
            InteractStickerContainer interactStickerContainer = this.r;
            if (interactStickerContainer != null) {
                interactStickerContainer.LIZJ(this.f9441t, new C1665620tKv(urlStruct.width, urlStruct.height, 0, 0), AFLambdaS331S0000000_33.get$arr$(140));
            }
            InteractStickerContainer interactStickerContainer2 = this.s;
            if (interactStickerContainer2 != null) {
                InteractStickerParams interactStickerParams = this.f9441t;
                int i = urlStruct.width;
                StickerUtils stickerUtils = StickerUtils.INSTANCE;
                Aweme aweme = this.e.LIZLLL;
                stickerUtils.getClass();
                NormalTrackTimeStamp normalTrackTimeStampLIZLLL = StickerUtils.LIZLLL(aweme);
                interactStickerContainer2.LIZJ(interactStickerParams, new C1665620tKv(i, (int) ((i * StickerUtils.LIZJ(normalTrackTimeStampLIZLLL, this.k)) / StickerUtils.LJ(normalTrackTimeStampLIZLLL, this.k)), 0, 0), AFLambdaS331S0000000_33.get$arr$(141));
            }
            LJIIJJI(this.i);
            InteractStickerContainer interactStickerContainer3 = this.r;
            if (interactStickerContainer3 != null) {
                interactStickerContainer3.LIZ(0);
            }
            InteractStickerContainer interactStickerContainer4 = this.s;
            if (interactStickerContainer4 != null) {
                interactStickerContainer4.LIZ(0);
            }
        }
    }

    @Override // X.AbstractC1662280tFX
    public final void onPageScrollStateChanged(int i) {
        InteractStickerLayoutManager layoutManager;
        InteractStickerLayoutManager layoutManager2;
        InteractStickerContainer interactStickerContainer = this.r;
        if (interactStickerContainer != null && (layoutManager2 = interactStickerContainer.getLayoutManager()) != null) {
            layoutManager2.LIZ();
        }
        InteractStickerContainer interactStickerContainer2 = this.s;
        if (interactStickerContainer2 != null && (layoutManager = interactStickerContainer2.getLayoutManager()) != null) {
            layoutManager.LIZ();
        }
    }

    @Override // X.AbstractC1662280tFX
    public final void LJI(boolean z) {
        this.j = false;
        this.p.setVisibility(8);
        AbstractC1662280tFX.LJ(this.o);
        this.n.setImageBitmap(null);
        this.n.setPlaceholderImage((Drawable) null);
        InteractTagViewGroup interactTagViewGroup = this.q;
        if (interactTagViewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(interactTagViewGroup);
        }
        tryDismissInteractStickerPop();
        InteractStickerContainer interactStickerContainer = this.s;
        if (interactStickerContainer != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(interactStickerContainer);
        }
        this.i = null;
        PhotosScaleService.INSTANCE.LJIIIIZZ(this.w);
    }

    public final void LJIILIIL(ViewGroup viewGroup) {
        FrameLayout.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (viewGroup != null) {
            layoutParams2 = viewGroup.getLayoutParams();
        }
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.width = this.n.getLayoutParams().width;
            int i = this.n.getLayoutParams().width;
            StickerUtils stickerUtils = StickerUtils.INSTANCE;
            Aweme aweme = this.e.LIZLLL;
            stickerUtils.getClass();
            NormalTrackTimeStamp normalTrackTimeStampLIZLLL = StickerUtils.LIZLLL(aweme);
            layoutParams.height = (int) ((i * StickerUtils.LIZJ(normalTrackTimeStampLIZLLL, this.k)) / StickerUtils.LJ(normalTrackTimeStampLIZLLL, this.k));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(com.ss.ugc.aweme.PhotoModel r15) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.viewholder.SlidesDetailPhotoItemViewHolder.LJIIJJI(com.ss.ugc.aweme.PhotoModel):void");
    }

    public final void LJIIL(PhotoModel photoModel) {
        ImageUrlStruct urlStruct;
        List<InteractStickerStruct> list;
        List<InteractStickerStruct> list2;
        if (photoModel == null) {
            return;
        }
        if (Intrinsics.areEqual(this.e.LIZ, "general_search")) {
            String[] strArr = SearchInteractionStickersWhitelistSettings.LIZ;
            if (!SearchInteractionStickersWhitelistSettings.LIZ(19)) {
                return;
            }
        }
        InteractTagViewGroup interactTagViewGroup = this.q;
        if (interactTagViewGroup != null) {
            this.e.getClass();
            InteractStickerParams.InteractSceneType interactSceneType = null;
            interactTagViewGroup.setListener(null);
            if (photoModel.getTagList().isEmpty() && (urlStruct = photoModel.getUrlStruct()) != null && (list = urlStruct.interactionStickers) != null && (!list.isEmpty())) {
                ArrayList arrayList = new ArrayList();
                ImageUrlStruct urlStruct2 = photoModel.getUrlStruct();
                if (urlStruct2 != null && (list2 = urlStruct2.interactionStickers) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list2) {
                        if (((InteractStickerStruct) obj).getType() == 19) {
                            arrayList2.add(obj);
                        }
                    }
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        InteractStickerStruct interactStickerStruct = (InteractStickerStruct) it.next();
                        Intrinsics.checkNotNull(interactStickerStruct);
                        C1661240tDr c1661240tDr = this.e;
                        TagBean tagBeanLIZ = C1665820tLF.LIZ(interactStickerStruct, c1661240tDr.LIZLLL, c1661240tDr.LIZ);
                        if (tagBeanLIZ != null) {
                            arrayList.add(tagBeanLIZ);
                        }
                    }
                }
                photoModel.setTagList(arrayList);
            }
            C1661240tDr c1661240tDr2 = this.e;
            Aweme aweme = c1661240tDr2.LIZLLL;
            String str = c1661240tDr2.LIZ;
            InteractStickerParams interactStickerParams = this.f9441t;
            if (interactStickerParams != null) {
                interactSceneType = interactStickerParams.LJIL;
            }
            interactTagViewGroup.LIZLLL(photoModel.getTagList(), aweme, str, interactSceneType);
        }
    }

    public final void LJIIJ(int i, int i2) {
        List<InteractStickerStruct> interactStickerStructs;
        LJII(i2, i, this.n);
        LJII(i2, i, this.q);
        InteractStickerContainer interactStickerContainer = this.r;
        if (interactStickerContainer != null) {
            LJII(i2, i, interactStickerContainer);
        }
        LJIILIIL(this.s);
        Aweme aweme = this.e.LIZLLL;
        if (aweme != null) {
            interactStickerStructs = aweme.getInteractStickerStructs();
        } else {
            interactStickerStructs = null;
        }
        if (StickersContainerUnify.useNewTagViewGroupSize(interactStickerStructs)) {
            LJIILIIL(this.q);
            this.q.setUseNewTagViewGroupSize(true);
            ToolsLogUtil.d(C418520GMl.LIZIZ, "[SlidesDetailPhotoItemViewHolder.kt adjustSizeAndPosition] sticker position, 设置标记容器大小为global");
        }
    }

    @Override // X.AbstractC1662280tFX
    public final void LIZLLL(PhotoModel photoModel, int i) {
        final ImageUrlStruct urlStruct;
        int i2;
        int i3;
        Uri lowImageUri;
        boolean zLJFF;
        String str;
        this.j = true;
        this.e.getClass();
        C1665420tKb c1665420tKb = new C1665420tKb();
        C1661240tDr c1661240tDr = this.e;
        c1665420tKb.LIZ = c1661240tDr.LIZLLL;
        c1665420tKb.LIZJ = null;
        c1661240tDr.getClass();
        c1665420tKb.LIZIZ = null;
        this.f9441t = c1665420tKb.LIZ();
        this.n.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0462
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                view.getGlobalVisibleRect(new Rect());
                outline.setRoundRect(new Rect(0, 0, view.getWidth(), view.getHeight()), 0.0f);
            }
        });
        this.n.setClipToOutline(false);
        this.i = photoModel;
        if (photoModel != null) {
            urlStruct = photoModel.getUrlStruct();
        } else {
            urlStruct = null;
        }
        this.u = urlStruct;
        this.h = i;
        if (urlStruct != null) {
            i2 = urlStruct.width;
            i3 = urlStruct.height;
        } else {
            i2 = 0;
            i3 = 0;
        }
        LJIIJ(i2, i3);
        AssembleScaleView assembleScaleView = this.n;
        if (assembleScaleView != null) {
            assembleScaleView.setTag(R.id.yk3, urlStruct);
        }
        if (this.e.LIZJ.getEnterFrom() == 6 && this.h == 0) {
            View view = this.a;
            if (view != null) {
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.k, R.color.__res_0x7f060040));
            }
        } else if (this.e.LIZJ.getAdapterSkinMode()) {
            View view2 = this.a;
            if (view2 != null) {
                view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.k, R.color.__res_0x7f060117));
            }
        } else {
            View view3 = this.a;
            if (view3 != null) {
                view3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.k, R.color.ConstBGInverse));
            }
        }
        Fragment fragment = this.e.LIZIZ;
        if (fragment != null) {
            this.g.v.observe(fragment, new C0B9L(new ALambdaS917S0100000_33(this, 208)), false);
        }
        Context context = this.k;
        if (photoModel != null) {
            lowImageUri = photoModel.getLowImageUri();
        } else {
            lowImageUri = null;
        }
        if (urlStruct != null) {
            HorizonImageLoadListener horizonImageLoadListener = this.e.LJII;
            if (horizonImageLoadListener != null) {
                horizonImageLoadListener.onStarted(this.h);
            }
            int i4 = urlStruct.width;
            int i5 = urlStruct.height;
            ScaleType scaleType = this.e.LIZJ.getScaleType();
            Intrinsics.checkNotNullParameter(scaleType, "scaleType");
            com.bytedance.lighten.core.ScaleType scaleType2 = com.bytedance.lighten.core.ScaleType.CENTER_CROP;
            if (i5 > 0) {
                float f = (i4 * 1.0f) / (i5 * 1.0f);
                int i6 = C1663350tHG.LIZ[scaleType.ordinal()];
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 == 3) {
                            scaleType2 = com.bytedance.lighten.core.ScaleType.FIT_CENTER;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                } else if (f != PhotosService.LIZIZ.LJJJJLL()) {
                    scaleType2 = com.bytedance.lighten.core.ScaleType.FIT_CENTER;
                }
            }
            if (this.v == null) {
                this.v = new C1664260tIj(this.e, this);
            }
            final C1664260tIj c1664260tIj = this.v;
            if (c1664260tIj != null) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(scaleType2, "scaleType");
                final Ref.LongRef longRef = new Ref.LongRef();
                longRef.element = System.currentTimeMillis();
                SlidesDetailPhotoItemViewHolder slidesDetailPhotoItemViewHolder = c1664260tIj.LIZ;
                LottieAnimationView lottieAnimationView = c1664260tIj.LIZLLL;
                slidesDetailPhotoItemViewHolder.getClass();
                if (lottieAnimationView != null) {
                    lottieAnimationView.setVisibility(0);
                    lottieAnimationView.playAnimation();
                }
                c1664260tIj.LJ.setVisibility(8);
                ImagePreview imagePreview = urlStruct.preview;
                if (imagePreview != null) {
                    String str2 = imagePreview.data;
                    if (str2 != null && str2.length() != 0 && (str = imagePreview.metaKey) != null && str.length() != 0) {
                        String str3 = (String) ((Map) BlurHashMetaDataSetting.LIZIZ.getValue()).get(imagePreview.metaKey);
                        if (str3 != null && str3.length() != 0) {
                            if (((PhotosBlurHashAB.BlurHashConfig) PhotosBlurHashAB.LIZIZ.getValue()).getEnable()) {
                                c1664260tIj.LIZJ.setPreviewHashImage(str3, imagePreview.data, new C1885490z3Y((int) imagePreview.type, 1, 1, urlStruct.width, urlStruct.height), new InterfaceC1885430z3S() { // from class: X.0tIl
                                    @Override // X.InterfaceC1885430z3S
                                    public final void LIZ(String str4, String str5) {
                                        c1664260tIj.LIZJ(str4, str5, urlStruct);
                                    }

                                    @Override // X.InterfaceC1885430z3S
                                    public final void LIZIZ(long j, Bitmap bitmap) {
                                        Long lValueOf;
                                        C1664260tIj c1664260tIj2 = c1664260tIj;
                                        ImageUrlStruct imageUrlStruct = urlStruct;
                                        c1664260tIj2.getClass();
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
                                        c1664360tIt.LIZ = c1664260tIj2.LIZ.h;
                                        HorizonImageLoadListener horizonImageLoadListener2 = c1664260tIj2.LIZIZ.LJII;
                                        if (horizonImageLoadListener2 != null) {
                                            horizonImageLoadListener2.onBlurHashCompleted(c1664360tIt);
                                        }
                                        C417520GIp.LIZ(new ALambdaS864S0100000_33(c1664260tIj2, 261));
                                    }
                                });
                            }
                        } else {
                            c1664260tIj.LIZJ(null, "metadata is invalid", urlStruct);
                        }
                    } else {
                        c1664260tIj.LIZJ(null, "preview data is invalid", urlStruct);
                    }
                }
                AssembleScaleView imageView = c1664260tIj.LIZJ;
                DummyImageDisplayListener dummyImageDisplayListener = new DummyImageDisplayListener() { // from class: X.0tIi
                    @Override // com.bytedance.lighten.core.listener.DummyImageDisplayListener, com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onStart(Uri uri, View view4) {
                        super.onStart(uri, view4);
                        Ref.LongRef longRef2 = longRef;
                        if (longRef2.element < 0) {
                            longRef2.element = System.currentTimeMillis();
                        }
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view4, Throwable th) {
                        String message;
                        String message2;
                        String str4;
                        String strLJII;
                        int i7;
                        String aid;
                        String string;
                        List<String> list;
                        List<String> list2;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onFailed throwable:");
                        String str5 = null;
                        if (th != null) {
                            message = th.getMessage();
                        } else {
                            message = null;
                        }
                        sb.append(message);
                        StringBuilderCache.release(sb);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("display fail onFailed throwable:");
                        if (th != null) {
                            message2 = th.getMessage();
                        } else {
                            message2 = null;
                        }
                        sb2.append(message2);
                        CrashlyticsWrapper.log(4, "SlidesPhotoDisplayProxy", StringBuilderCache.release(sb2));
                        C1664260tIj c1664260tIj2 = c1664260tIj;
                        if (c1664260tIj2.LIZ.j && Intrinsics.areEqual(c1664260tIj2.LIZJ.getTag(R.id.yk3), urlStruct)) {
                            c1664260tIj.LIZJ.setPlaceholderImage((Drawable) null);
                            CrashlyticsWrapper.log(4, "SlidesPhotoDisplayProxy", "failView visibility cause of display fail");
                            c1664260tIj.LJ.setVisibility(0);
                            C1664260tIj c1664260tIj3 = c1664260tIj;
                            SlidesDetailPhotoItemViewHolder slidesDetailPhotoItemViewHolder2 = c1664260tIj3.LIZ;
                            LottieAnimationView lottieAnimationView2 = c1664260tIj3.LIZLLL;
                            slidesDetailPhotoItemViewHolder2.getClass();
                            AbstractC1662280tFX.LJ(lottieAnimationView2);
                            long jCurrentTimeMillis = System.currentTimeMillis() - longRef.element;
                            C1664260tIj c1664260tIj4 = c1664260tIj;
                            HorizonImageLoadParams horizonImageLoadParams = new HorizonImageLoadParams();
                            horizonImageLoadParams.LJFF = jCurrentTimeMillis;
                            horizonImageLoadParams.LIZJ = 0;
                            ImageUrlStruct imageUrlStruct = urlStruct;
                            if (imageUrlStruct != null && (list2 = imageUrlStruct.urlList) != null) {
                                str4 = (String) CollectionsKt___CollectionsKt.getOrNull(list2, 0);
                            } else {
                                str4 = null;
                            }
                            horizonImageLoadParams.LJIIJ = str4;
                            C1664260tIj c1664260tIj5 = c1664260tIj;
                            ImageUrlStruct imageUrlStruct2 = urlStruct;
                            c1664260tIj5.getClass();
                            if (imageUrlStruct2 == null) {
                                strLJII = "";
                            } else {
                                strLJII = AwemeUtilKt.LJII(CollectionsKt__CollectionsJVMKt.listOf(imageUrlStruct2));
                            }
                            horizonImageLoadParams.LJJIIZI = strLJII;
                            ImageUrlStruct imageUrlStruct3 = urlStruct;
                            if (imageUrlStruct3 != null) {
                                i7 = imageUrlStruct3.clipType;
                            } else {
                                i7 = 0;
                            }
                            horizonImageLoadParams.LJIILJJIL = i7;
                            horizonImageLoadParams.LJIIIZ = 0;
                            c1664260tIj4.LIZ(horizonImageLoadParams);
                            longRef.element = -1L;
                            C1661790tEk c1661790tEk = new C1661790tEk();
                            Aweme aweme = c1664260tIj.LIZIZ.LIZLLL;
                            if (aweme != null) {
                                aid = aweme.getAid();
                            } else {
                                aid = null;
                            }
                            c1661790tEk.LIZ = aid;
                            C1664260tIj c1664260tIj6 = c1664260tIj;
                            c1661790tEk.LIZJ = c1664260tIj6.LIZIZ.LIZ;
                            c1661790tEk.LIZIZ = c1664260tIj6.LIZ.h;
                            if (th != null) {
                                string = th.toString();
                            } else {
                                string = null;
                            }
                            c1661790tEk.LIZLLL = string;
                            ImageUrlStruct imageUrlStruct4 = urlStruct;
                            if (imageUrlStruct4 != null && (list = imageUrlStruct4.urlList) != null) {
                                str5 = (String) CollectionsKt___CollectionsKt.getOrNull(list, 0);
                            }
                            c1661790tEk.LJ = str5;
                            C1664210tIe.LIZIZ(c1661790tEk);
                            HorizonImageLoadListener horizonImageLoadListener2 = c1664260tIj.LIZIZ.LJII;
                            if (horizonImageLoadListener2 != null) {
                                horizonImageLoadListener2.onFailed(horizonImageLoadParams);
                            }
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
                    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onComplete(android.net.Uri r9, android.view.View r10, com.bytedance.lighten.core.ImageInfo r11, android.graphics.drawable.Animatable r12) {
                        /*
                            Method dump skipped, instructions count: 315
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1664250tIi.onComplete(android.net.Uri, android.view.View, com.bytedance.lighten.core.ImageInfo, android.graphics.drawable.Animatable):void");
                    }
                };
                Aweme aweme = c1664260tIj.LIZIZ.LIZLLL;
                if (aweme != null) {
                    zLJFF = C1667410tNo.LJFF(aweme);
                } else {
                    zLJFF = false;
                }
                Integer num = -1;
                Intrinsics.checkNotNullParameter(imageView, "imageView");
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(HorizonModelHelper.LIZIZ(urlStruct, false));
                lightenImageRequestBuilderLoad.into(imageView);
                lightenImageRequestBuilderLoad.actualImageScaleType(scaleType2);
                CommonHorizonUtils.INSTANCE.getClass();
                int iLJFF = CommonHorizonUtils.LJFF(urlStruct, zLJFF, false);
                if (iLJFF > 0) {
                    lightenImageRequestBuilderLoad.LJJJJZ = new C1664500tJ7(iLJFF);
                } else if (CommonHorizonUtils.LIZJ()) {
                    lightenImageRequestBuilderLoad.LJJIII = new C1664810tJc(32768);
                }
                lightenImageRequestBuilderLoad.LIZIZ = lowImageUri;
                if (num != null && num.intValue() >= 0) {
                    lightenImageRequestBuilderLoad.LJIILLIIL = num.intValue();
                }
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad.callerId("slides");
                lightenImageRequestBuilderLoad.display(dummyImageDisplayListener);
            }
        }
        LJIIL(photoModel);
        if (this.f3595m == null) {
            InterfaceC831900WdV interfaceC831900WdV = new InterfaceC831900WdV() { // from class: X.0tHE
                @Override // X.InterfaceC831900WdV
                public final void LIZ(Configuration configuration) {
                    int i7;
                    int i8;
                    ImageUrlStruct urlStruct2;
                    ImageUrlStruct urlStruct3;
                    int i9 = 0;
                    if (configuration != null && this.LIZ.l == configuration.orientation) {
                        return;
                    }
                    ScreenUtils.initScreenSize(this.LIZ.k);
                    SlidesDetailPhotoItemViewHolder slidesDetailPhotoItemViewHolder2 = this.LIZ;
                    AssembleScaleView assembleScaleView2 = slidesDetailPhotoItemViewHolder2.n;
                    PhotoModel photoModel2 = slidesDetailPhotoItemViewHolder2.i;
                    if (photoModel2 != null && (urlStruct3 = photoModel2.getUrlStruct()) != null) {
                        i7 = urlStruct3.height;
                    } else {
                        i7 = 0;
                    }
                    PhotoModel photoModel3 = this.LIZ.i;
                    if (photoModel3 != null && (urlStruct2 = photoModel3.getUrlStruct()) != null) {
                        i8 = urlStruct2.width;
                    } else {
                        i8 = 0;
                    }
                    slidesDetailPhotoItemViewHolder2.LJII(i7, i8, assembleScaleView2);
                    SlidesDetailPhotoItemViewHolder slidesDetailPhotoItemViewHolder3 = this.LIZ;
                    if (configuration != null) {
                        i9 = configuration.orientation;
                    }
                    slidesDetailPhotoItemViewHolder3.l = i9;
                }
            };
            this.f3595m = interfaceC831900WdV;
            Context context2 = this.k;
            C831880WdT.LIZ(context2, context2, interfaceC831900WdV);
        }
        this.n.setEnableBlock(AFLambdaS331S0000000_33.get$arr$(139));
        this.n.setRealContainer(this);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.d, new ATListenerS639S0100000_33(this, 4));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.d, new View.OnLongClickListener() { // from class: X.0B9N
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view4) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view4);
                }
                OperateMonitor.onLongClick(view4, C0B9N.class.getName());
                return LIZ(this, view4);
            }

            public static boolean LIZ(C0B9N c0b9n, View view4) {
                View.OnLongClickListener onLongClickListener;
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c0b9n.toString());
                        sb.append(',');
                        if (view4 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view4.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ui.pho3.vie.SlidesDetailPhotoItemViewHolder$bind$5", "com_ss_android_ugc_aweme_discover_mixfeed_ui_photosview_viewholder_SlidesDetailPhotoItemViewHolder$bind$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                c0b9n.a.getClass();
                boolean zOnLongClick = false;
                if (!c0b9n.a.n.LJIILIIL()) {
                    SlidesDetailPhotoItemViewHolder slidesDetailPhotoItemViewHolder2 = c0b9n.a;
                    C0B9O c0b9o = slidesDetailPhotoItemViewHolder2.e.LJIIIIZZ;
                    if ((c0b9o == null || !c0b9o.onLongPressIntercept(slidesDetailPhotoItemViewHolder2.n)) && (onLongClickListener = c0b9n.a.e.LJFF) != null) {
                        zOnLongClick = onLongClickListener.onLongClick(view4);
                    }
                }
                Boolean boolValueOf = Boolean.valueOf(zOnLongClick);
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, new ACListenerS43S0100000_6(this, 436));
        ViewCompat.setAccessibilityDelegate(this.d, new AccessibilityDelegateCompat() { // from class: X.0tGf
            public final void LIZ(View view4) {
                this.a.e.getClass();
                InterfaceC1661720tEd interfaceC1661720tEd = this.a.g.c;
                if (interfaceC1661720tEd != null && interfaceC1661720tEd.isPlaying()) {
                    if (view4 != null) {
                        view4.setContentDescription(this.a.k.getResources().getString(R.string.__res_0x7f112ede));
                    }
                } else {
                    if (view4 == null) {
                        return;
                    }
                    view4.setContentDescription(this.a.k.getResources().getString(R.string.__res_0x7f112ee0));
                }
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public void onInitializeAccessibilityEvent(View host, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(event, "event");
                super.onInitializeAccessibilityEvent(host, event);
                LIZ(host);
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(event, "event");
                super.onPopulateAccessibilityEvent(host, event);
                LIZ(host);
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View host, int i7, Bundle bundle) {
                Intrinsics.checkNotNullParameter(host, "host");
                if (i7 != 16) {
                    if (i7 == 64) {
                        LIZ(host);
                    }
                } else {
                    this.a.e.getClass();
                }
                return super.performAccessibilityAction(host, i7, bundle);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlidesDetailPhotoItemViewHolder(View view, C1661240tDr params, ISlidesContext slidesContext) {
        int i;
        super(view, params, slidesContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(slidesContext, "slidesContext");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.lgv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.n = (AssembleScaleView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.o = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.loading_view);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.lg0);
        this.p = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.lq4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.q = (InteractTagViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.r = (InteractStickerContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.l3n);
        this.s = (InteractStickerContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.j24);
        this.v = new C1664260tIj(params, this);
        View view2 = this.a;
        Context context = this.k;
        if (!params.LIZJ.getAdapterSkinMode()) {
            i = R.color.ConstBGInverse;
        } else {
            i = R.color.__res_0x7f060117;
        }
        view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
        imageView.setImageResource(R.drawable.__res_0x7f084bbf);
        this.w = new AObjectS87S0200000_33(params, this, 17);
    }
}
