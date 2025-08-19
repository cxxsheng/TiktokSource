package com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.viewholder;

import X.AbstractC1662280tFX;
import X.AbstractC1662310tFa;
import X.C0B9M;
import X.C13NO;
import X.C1661240tDr;
import X.C1661510tEI;
import X.C1664360tIt;
import X.C1665420tKb;
import X.C1665820tLF;
import X.C1885490z3Y;
import X.C20279914Gs;
import X.C2226908hE;
import X.C2227308hI;
import X.InterfaceC1661650tEW;
import X.InterfaceC1661710tEc;
import X.InterfaceC1661880tEt;
import X.InterfaceC1885430z3S;
import Y.ACListenerS43S0100000_6;
import Y.AObjectS170S0100000_33;
import Y.AObjectS87S0200000_33;
import Y.ATListenerS639S0100000_33;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.PipelineDraweeController;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.interfaces.DraweeController;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.InteractSceneType;
import com.ss.android.ugc.aweme.base.InteractStickerContainer;
import com.ss.android.ugc.aweme.base.InteractStickerLayoutManager;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.viewholder.SlidesDetailVideoItemViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.quick.presenter.photos.InteractTagViewGroup;
import com.ss.android.ugc.aweme.feed.widget.CoverImageView;
import com.ss.android.ugc.aweme.feed.widget.VideoPinchViewContainer;
import com.ss.android.ugc.aweme.horizon.ab.BlurHashMetaDataSetting;
import com.ss.android.ugc.aweme.horizon.ab.PhotosBlurHashAB;
import com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener;
import com.ss.android.ugc.aweme.horizon.model.HorizonImageLoadParams;
import com.ss.android.ugc.aweme.horizon.model.HorizonModelHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchInteractionStickersWhitelistSettings;
import com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext;
import com.ss.android.ugc.aweme.setting.StickersContainerUnify;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.ugc.aweme.ImagePreview;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.PhotoModel;
import com.ss.ugc.aweme.TagBean;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SlidesDetailVideoItemViewHolder extends AbstractC1662310tFa implements InterfaceC1661880tEt {
    public final VideoPinchViewContainer l;

    /* renamed from: m, reason: collision with root package name */
    public final LottieAnimationView f9442m;
    public final CoverImageView n;
    public final View o;
    public final ImageView p;
    public final InteractTagViewGroup q;
    public final InteractStickerContainer r;
    public final InteractStickerContainer s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9443t;
    public long u;
    public final C20279914Gs v;
    public InteractStickerParams w;
    public final AObjectS87S0200000_33 x;
    public final AObjectS170S0100000_33 y;

    @Override // X.AbstractC1662310tFa, X.InterfaceC20091213cZ
    public final boolean isUseTextureViewDirectly() {
        return true;
    }

    @Override // X.AbstractC1662280tFX, X.InterfaceC1661750tEg
    public final void onViewHolderSelected(int i) {
    }

    @Override // X.AbstractC1662310tFa, X.AbstractC1662280tFX, X.InterfaceC1661750tEg
    public final View LIZIZ() {
        return this.l;
    }

    @Override // X.AbstractC1662280tFX
    public final void LJFF() {
        LJIIJJI();
    }

    @Override // X.InterfaceC20091213cZ
    public final FrameLayout getPlayViewContainer() {
        return this.l;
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
        BitmapDrawable bitmapDrawable;
        AbstractDraweeController abstractDraweeController;
        CoverImageView coverImageView = this.n;
        if (coverImageView != null) {
            controller = coverImageView.getController();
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

    @Override // X.AbstractC1662280tFX, X.InterfaceC1661750tEg
    public final void onViewHolderUnSelected() {
        InterfaceC1661650tEW interfaceC1661650tEWInvoke;
        InterfaceC1661710tEc slidesPlayer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VHCode:");
        sb.append(hashCode());
        sb.append(" position:");
        sb.append(this.h);
        sb.append(" onViewHolderUnSelected ");
        Aweme aweme = this.e.LIZLLL;
        String aid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        sb.append(aid);
        ALog.i("slides_clip", StringBuilderCache.release(sb));
        Function0<? extends InterfaceC1661650tEW> function0 = this.g.f3588m;
        if (function0 != null && (interfaceC1661650tEWInvoke = function0.invoke()) != null && (slidesPlayer = interfaceC1661650tEWInvoke.getSlidesPlayer()) != null) {
            slidesPlayer.LJIIIIZZ(this);
        }
        LJIIL();
    }

    public final void LJIIIZ() {
        long jCurrentTimeMillis;
        ISimPlayer.IVideoInfoProvider iVideoInfoProviderInvoke;
        String str;
        int size;
        String aid;
        int i;
        String fileFormat;
        float bitrate;
        long duration;
        int iIsBytevc1;
        int qualityType;
        Integer numValueOf;
        int i2;
        IPlayer.VideoInfo videoInfo;
        IPlayer.VideoInfo videoInfo2;
        IPlayer.VideoInfo videoInfo3;
        IPlayer.VideoInfo videoInfo4;
        SimVideoUrlModel simVideoUrlModelLJJIII;
        C13NO hitBitrate;
        SimVideoUrlModel simVideoUrlModelLJJIII2;
        C13NO hitBitrate2;
        SimVideoUrlModel simVideoUrlModelLJJIII3;
        C13NO hitBitrate3;
        List<ImageUrlStruct> list;
        Function0<? extends ISimPlayer.IVideoInfoProvider> function0;
        AbstractC1662280tFX.LJ(this.f9442m);
        this.n.setVisibility(8);
        this.o.setVisibility(8);
        long size2 = 0;
        if (this.u > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - this.u;
        } else {
            jCurrentTimeMillis = 0;
        }
        C1661510tEI c1661510tEI = this.g;
        Integer numValueOf2 = null;
        if (c1661510tEI != null && (function0 = c1661510tEI.K) != null) {
            iVideoInfoProviderInvoke = function0.invoke();
        } else {
            iVideoInfoProviderInvoke = null;
        }
        HorizonImageLoadParams horizonImageLoadParams = new HorizonImageLoadParams();
        C1661240tDr c1661240tDr = this.e;
        horizonImageLoadParams.LIZ = c1661240tDr.LIZ;
        horizonImageLoadParams.LIZIZ = c1661240tDr.LIZJ.getEnterFrom();
        horizonImageLoadParams.LJFF = jCurrentTimeMillis;
        horizonImageLoadParams.LIZJ = 1;
        int i3 = 0;
        horizonImageLoadParams.LIZLLL = 0;
        ImageUrlStruct imageUrlStructZk1 = this.g.Zk1(this.h);
        if (imageUrlStructZk1 == null || (str = imageUrlStructZk1.uri) == null) {
            str = "";
        }
        horizonImageLoadParams.LJIIJ = str;
        horizonImageLoadParams.LJ = this.h;
        Aweme aweme = this.e.LIZLLL;
        if (aweme != null && (list = aweme.images) != null) {
            size = list.size();
        } else {
            size = 0;
        }
        horizonImageLoadParams.LJIIJJI = size;
        Aweme aweme2 = this.e.LIZLLL;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        horizonImageLoadParams.LJIIL = aid;
        ImageUrlStruct imageUrlStructZk12 = this.g.Zk1(this.h);
        if (imageUrlStructZk12 != null) {
            i = imageUrlStructZk12.clipType;
        } else {
            i = 0;
        }
        horizonImageLoadParams.LJIILJJIL = i;
        if (iVideoInfoProviderInvoke == null || (fileFormat = iVideoInfoProviderInvoke.getFileFormat()) == null) {
            fileFormat = "mp4";
        }
        horizonImageLoadParams.LJIILL = fileFormat;
        float fLIZJ = 0.0f;
        if (iVideoInfoProviderInvoke != null) {
            bitrate = iVideoInfoProviderInvoke.getBitrate();
        } else {
            bitrate = 0.0f;
        }
        horizonImageLoadParams.LJIJ = bitrate;
        if (iVideoInfoProviderInvoke != null) {
            duration = iVideoInfoProviderInvoke.getDuration();
        } else {
            duration = 0;
        }
        horizonImageLoadParams.LJIJJLI = duration;
        if (iVideoInfoProviderInvoke != null && (simVideoUrlModelLJJIII3 = iVideoInfoProviderInvoke.LJJIII()) != null && (hitBitrate3 = simVideoUrlModelLJJIII3.getHitBitrate()) != null) {
            size2 = hitBitrate3.getSize();
        }
        horizonImageLoadParams.LJIJI = size2;
        if (iVideoInfoProviderInvoke != null && (simVideoUrlModelLJJIII2 = iVideoInfoProviderInvoke.LJJIII()) != null && (hitBitrate2 = simVideoUrlModelLJJIII2.getHitBitrate()) != null) {
            iIsBytevc1 = hitBitrate2.isBytevc1();
        } else {
            iIsBytevc1 = 0;
        }
        horizonImageLoadParams.LJJI = Integer.valueOf(iIsBytevc1);
        if (iVideoInfoProviderInvoke != null && (simVideoUrlModelLJJIII = iVideoInfoProviderInvoke.LJJIII()) != null && (hitBitrate = simVideoUrlModelLJJIII.getHitBitrate()) != null) {
            qualityType = hitBitrate.getQualityType();
        } else {
            qualityType = -1;
        }
        horizonImageLoadParams.LJIILLIIL = qualityType;
        if (iVideoInfoProviderInvoke != null) {
            fLIZJ = iVideoInfoProviderInvoke.LIZJ();
        }
        horizonImageLoadParams.LJIJJ = fLIZJ;
        StringBuilder sb = StringBuilderCache.get();
        if (iVideoInfoProviderInvoke != null && (videoInfo4 = iVideoInfoProviderInvoke.getVideoInfo()) != null) {
            numValueOf = Integer.valueOf(videoInfo4.width);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append('*');
        if (iVideoInfoProviderInvoke != null && (videoInfo3 = iVideoInfoProviderInvoke.getVideoInfo()) != null) {
            numValueOf2 = Integer.valueOf(videoInfo3.height);
        }
        sb.append(numValueOf2);
        horizonImageLoadParams.LJIILIIL = StringBuilderCache.release(sb);
        if (iVideoInfoProviderInvoke != null && (videoInfo2 = iVideoInfoProviderInvoke.getVideoInfo()) != null) {
            i2 = videoInfo2.width;
        } else {
            i2 = 0;
        }
        horizonImageLoadParams.LJJIII = i2;
        if (iVideoInfoProviderInvoke != null && (videoInfo = iVideoInfoProviderInvoke.getVideoInfo()) != null) {
            i3 = videoInfo.height;
        }
        horizonImageLoadParams.LJJIIJ = i3;
        HorizonImageLoadListener horizonImageLoadListener = this.e.LJII;
        if (horizonImageLoadListener != null) {
            horizonImageLoadListener.onCompleted(horizonImageLoadParams);
        }
    }

    public final void LJIIL() {
        final ImageUrlStruct imageUrlStruct;
        String aid;
        C2226908hE c2226908hELIZIZ;
        Video video;
        UrlModel cover;
        String uri;
        Video video2;
        ImagePreview imagePreview;
        String str;
        CoverImageView coverImageView;
        List<ImageUrlStruct> list;
        this.p.setVisibility(8);
        Aweme aweme = this.e.LIZLLL;
        UrlModel cover2 = null;
        if (aweme != null && (list = aweme.images) != null) {
            imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list, this.h);
        } else {
            imageUrlStruct = null;
        }
        if (imageUrlStruct != null && (imagePreview = imageUrlStruct.preview) != null) {
            String str2 = imagePreview.data;
            if (str2 != null && str2.length() != 0 && (str = imagePreview.metaKey) != null && str.length() != 0) {
                String str3 = (String) ((Map) BlurHashMetaDataSetting.LIZIZ.getValue()).get(imagePreview.metaKey);
                if (str3 != null && str3.length() != 0) {
                    if (((PhotosBlurHashAB.BlurHashConfig) PhotosBlurHashAB.LIZIZ.getValue()).getEnable() && (coverImageView = this.n) != null) {
                        coverImageView.setPreviewHashImage(str3, imagePreview.data, new C1885490z3Y((int) imagePreview.type, 1, 1, imageUrlStruct.width, imageUrlStruct.height), new InterfaceC1885430z3S() { // from class: X.0tIn
                            @Override // X.InterfaceC1885430z3S
                            public final void LIZ(String str4, String str5) {
                                this.LIZ.LJIIJ(str4, str5, imageUrlStruct);
                            }

                            @Override // X.InterfaceC1885430z3S
                            public final void LIZIZ(long j, Bitmap bitmap) {
                                Long lValueOf;
                                SlidesDetailVideoItemViewHolder slidesDetailVideoItemViewHolder = this.LIZ;
                                ImageUrlStruct imageUrlStruct2 = imageUrlStruct;
                                slidesDetailVideoItemViewHolder.getClass();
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
                                c1664360tIt.LIZ = slidesDetailVideoItemViewHolder.h;
                                HorizonImageLoadListener horizonImageLoadListener = slidesDetailVideoItemViewHolder.e.LJII;
                                if (horizonImageLoadListener != null) {
                                    horizonImageLoadListener.onBlurHashCompleted(c1664360tIt);
                                }
                                C417520GIp.LIZ(new ALambdaS864S0100000_33(slidesDetailVideoItemViewHolder, 260));
                            }
                        });
                    }
                } else {
                    LJIIJ(null, "metadata is invalid", imageUrlStruct);
                }
            } else {
                LJIIJ(null, "preview data is invalid", imageUrlStruct);
            }
        }
        LottieAnimationView lottieAnimationView = this.f9442m;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.playAnimation();
        }
        this.n.setVisibility(0);
        this.o.setVisibility(0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VHCode:");
        sb.append(hashCode());
        sb.append(" position:");
        sb.append(this.h);
        sb.append(" showCover ");
        Aweme aweme2 = this.e.LIZLLL;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        ALog.i("slides_clip", StringBuilderCache.release(sb));
        ImageUrlStruct imageUrlStructZk1 = this.g.Zk1(this.h);
        if (imageUrlStructZk1 != null && (video = imageUrlStructZk1.video) != null && (cover = video.getCover()) != null && (uri = cover.getUri()) != null && uri.length() != 0) {
            ImageUrlStruct imageUrlStructZk12 = this.g.Zk1(this.h);
            if (imageUrlStructZk12 != null && (video2 = imageUrlStructZk12.video) != null) {
                cover2 = video2.getCover();
            }
            c2226908hELIZIZ = C2227308hI.LIZ(cover2);
        } else {
            Lazy lazy = HorizonModelHelper.LIZ;
            c2226908hELIZIZ = HorizonModelHelper.LIZIZ(this.g.Zk1(this.h), false);
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hELIZIZ);
        lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f081464);
        lightenImageRequestBuilderLoad.callerId("SlidesVideoViewHolder");
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
        lightenImageRequestBuilderLoad.into(this.n);
        final WeakReference weakReference = new WeakReference(this.n);
        final WeakReference weakReference2 = new WeakReference(this);
        lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener(weakReference, weakReference2) { // from class: X.0tIo
            public final WeakReference<CoverImageView> LIZIZ;
            public final WeakReference<SlidesDetailVideoItemViewHolder> LIZJ;

            {
                this.LIZIZ = weakReference;
                this.LIZJ = weakReference2;
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri2, View view, Throwable th) {
                SlidesDetailVideoItemViewHolder slidesDetailVideoItemViewHolder;
                WeakReference<SlidesDetailVideoItemViewHolder> weakReference3 = this.LIZJ;
                if (weakReference3 != null && (slidesDetailVideoItemViewHolder = weakReference3.get()) != null) {
                    AbstractC1662280tFX.LJ(slidesDetailVideoItemViewHolder.f9442m);
                }
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri2, View view, ImageInfo imageInfo, Animatable animatable) {
                SlidesDetailVideoItemViewHolder slidesDetailVideoItemViewHolder;
                WeakReference<CoverImageView> weakReference3 = this.LIZIZ;
                if (weakReference3 != null) {
                    C1665990tLW.LIZ(weakReference3.get(), R.drawable.__res_0x7f081463, new C1664390tIw());
                }
                WeakReference<SlidesDetailVideoItemViewHolder> weakReference4 = this.LIZJ;
                if (weakReference4 != null && (slidesDetailVideoItemViewHolder = weakReference4.get()) != null) {
                    AbstractC1662280tFX.LJ(slidesDetailVideoItemViewHolder.f9442m);
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0254  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI() {
        /*
            Method dump skipped, instructions count: 790
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.viewholder.SlidesDetailVideoItemViewHolder.LJIIJJI():void");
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
        String aid;
        QArchLiveData<String> qArchLiveData;
        QArchLiveData<Pair<String, Boolean>> qArchLiveData2;
        this.j = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VH.unBind VHCode:");
        sb.append(hashCode());
        sb.append(' ');
        sb.append(this.h);
        sb.append(' ');
        Aweme aweme = this.e.LIZLLL;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        ALog.i("slides_clip", StringBuilderCache.release(sb));
        this.i = null;
        AbstractC1662280tFX.LJ(this.f9442m);
        CoverImageView coverImageView = this.n;
        if (coverImageView != null) {
            coverImageView.setImageURI("");
        }
        this.p.setVisibility(8);
        InteractTagViewGroup interactTagViewGroup = this.q;
        if (interactTagViewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(interactTagViewGroup);
        }
        this.u = -1L;
        C1661510tEI c1661510tEI = this.g;
        if (c1661510tEI != null && (qArchLiveData2 = c1661510tEI.D) != null) {
            qArchLiveData2.removeObserver(this.x);
        }
        C1661510tEI c1661510tEI2 = this.g;
        if (c1661510tEI2 != null && (qArchLiveData = c1661510tEI2.w) != null) {
            qArchLiveData.removeObserver(this.y);
        }
    }

    public final void LJIIIIZZ(PhotoModel photoModel) {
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
            InteractStickerParams interactStickerParams = this.w;
            if (interactStickerParams != null) {
                interactSceneType = interactStickerParams.LJIL;
            }
            interactTagViewGroup.LIZLLL(photoModel.getTagList(), aweme, str, interactSceneType);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.ss.android.ugc.aweme.base.InteractStickerContainer] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.List<com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct>] */
    public final void LJII(PhotoModel photoModel) {
        List<InteractStickerStruct> interactStickerStructs;
        ?? arrayList;
        Integer numValueOf;
        ImageUrlStruct urlStruct;
        ?? r5;
        ImageUrlStruct urlStruct2;
        ImageUrlStruct urlStruct3;
        List<InteractStickerStruct> list;
        if (StickersContainerUnify.isOpen()) {
            if (photoModel != null && (urlStruct3 = photoModel.getUrlStruct()) != null && (list = urlStruct3.interactionStickers) != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    int type = ((InteractStickerStruct) obj).getType();
                    if (Intrinsics.areEqual(this.e.LIZ, "general_search")) {
                        String[] strArr = SearchInteractionStickersWhitelistSettings.LIZ;
                        if (SearchInteractionStickersWhitelistSettings.LIZ(Integer.valueOf(type))) {
                        }
                    }
                    arrayList2.add(obj);
                }
                if (!arrayList2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        InteractStickerStruct interactStickerStruct = (InteractStickerStruct) next;
                        Intrinsics.checkNotNull(interactStickerStruct);
                        if (StickersContainerUnify.useNewStickerPosition(interactStickerStruct)) {
                            arrayList3.add(next);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        InteractStickerStruct interactStickerStruct2 = (InteractStickerStruct) next2;
                        Intrinsics.checkNotNull(interactStickerStruct2);
                        if (!StickersContainerUnify.useNewStickerPosition(interactStickerStruct2)) {
                            arrayList4.add(next2);
                        }
                    }
                    InteractStickerContainer interactStickerContainer = this.s;
                    if (interactStickerContainer != null) {
                        interactStickerContainer.bindSticker(arrayList3, this.w, InteractSceneType.INTERACT, this.e.LIZLLL, 0);
                    }
                    InteractStickerContainer interactStickerContainer2 = this.r;
                    if (interactStickerContainer2 != null) {
                        interactStickerContainer2.bindSticker(arrayList4, this.w, InteractSceneType.INTERACT, this.e.LIZLLL, 0);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (photoModel == null || (urlStruct2 = photoModel.getUrlStruct()) == null || (arrayList = urlStruct2.interactionStickers) == 0) {
            Aweme aweme = this.e.LIZLLL;
            if (aweme != null && (interactStickerStructs = aweme.getInteractStickerStructs()) != null) {
                arrayList = new ArrayList();
                for (Object obj2 : interactStickerStructs) {
                    InteractStickerStruct interactStickerStruct3 = (InteractStickerStruct) obj2;
                    if (interactStickerStruct3.clipScope == 2) {
                        Integer num = interactStickerStruct3.imageIndex;
                        if (photoModel != null && (urlStruct = photoModel.getUrlStruct()) != null) {
                            numValueOf = Integer.valueOf(urlStruct.index);
                        } else {
                            numValueOf = null;
                        }
                        if (Intrinsics.areEqual(num, numValueOf)) {
                            arrayList.add(obj2);
                        }
                    }
                }
            } else {
                return;
            }
        }
        if ((!arrayList.isEmpty()) && (r5 = this.r) != 0) {
            r5.bindSticker(arrayList, this.w, InteractSceneType.INTERACT, this.e.LIZLLL, 0);
        }
    }

    @Override // X.AbstractC1662280tFX
    public final void LIZLLL(PhotoModel photoModel, int i) {
        ImageUrlStruct urlStruct;
        ImageUrlStruct urlStruct2;
        this.j = true;
        this.i = photoModel;
        this.h = i;
        CoverImageView coverImageView = this.n;
        String aid = null;
        if (coverImageView != null) {
            if (photoModel != null) {
                urlStruct2 = photoModel.getUrlStruct();
            } else {
                urlStruct2 = null;
            }
            coverImageView.setTag(R.id.yk3, urlStruct2);
        }
        C1665420tKb c1665420tKb = new C1665420tKb();
        C1661240tDr c1661240tDr = this.e;
        c1665420tKb.LIZ = c1661240tDr.LIZLLL;
        c1665420tKb.LIZJ = null;
        c1661240tDr.getClass();
        c1665420tKb.LIZIZ = null;
        this.w = c1665420tKb.LIZ();
        LJIIJJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VH.bind VHCode:");
        sb.append(hashCode());
        sb.append(' ');
        sb.append(this.h);
        sb.append(' ');
        PhotoModel photoModel2 = this.i;
        Lazy lazy = HorizonModelHelper.LIZ;
        if (photoModel2 != null) {
            urlStruct = photoModel2.getUrlStruct();
        } else {
            urlStruct = null;
        }
        sb.append(HorizonModelHelper.LIZJ(urlStruct));
        sb.append(' ');
        Aweme aweme = this.e.LIZLLL;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        sb.append(aid);
        ALog.i("slides_clip", StringBuilderCache.release(sb));
        LJIIL();
        LJIIIIZZ(photoModel);
        LJII(photoModel);
        Fragment fragment = this.e.LIZIZ;
        if (fragment != null && fragment.getActivity() != null) {
            C1661240tDr c1661240tDr2 = this.e;
            Fragment fragment2 = c1661240tDr2.LIZIZ;
            if (fragment2 != null) {
                if (c1661240tDr2.LIZJ.getEnterFrom() == 4) {
                    this.g.D.observeForever(this.x, false);
                } else {
                    this.g.D.observe(fragment2, this.x, false);
                }
                this.g.H.observe(fragment2, new C0B9M(new ALambdaS917S0100000_33(this, 209)), true);
                this.g.v.observe(fragment2, new C0B9M(new ALambdaS917S0100000_33(this, 210)), false);
                if (this.e.LIZJ.getEnterFrom() == 4) {
                    this.g.w.observeForever(this.y, false);
                } else {
                    this.g.w.observe(fragment2, this.y, false);
                }
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.d, new ATListenerS639S0100000_33(this, 5));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.d, new View.OnLongClickListener() { // from class: X.0B9K
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, C0B9K.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(C0B9K c0b9k, View view) {
                    boolean zOnLongClick;
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",3,");
                            sb2.append(c0b9k.toString());
                            sb2.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ui.pho3.vie.SlidesDetailVideoItemViewHolder$bind$2$3", "com_ss_android_ugc_aweme_discover_mixfeed_ui_photosview_viewholder_SlidesDetailVideoItemViewHolder$bind$2$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    View.OnLongClickListener onLongClickListener = c0b9k.a.e.LJFF;
                    if (onLongClickListener != null) {
                        zOnLongClick = onLongClickListener.onLongClick(view);
                    } else {
                        zOnLongClick = false;
                    }
                    Boolean boolValueOf = Boolean.valueOf(zOnLongClick);
                    if (boolValueOf != null) {
                        return boolValueOf.booleanValue();
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, new ACListenerS43S0100000_6(this, 437));
        }
    }

    public final void LJIIJ(String str, String str2, ImageUrlStruct imageUrlStruct) {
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
        HorizonImageLoadListener horizonImageLoadListener = this.e.LJII;
        if (horizonImageLoadListener != null) {
            horizonImageLoadListener.onBlurHashCompleted(c1664360tIt);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlidesDetailVideoItemViewHolder(View view, C1661240tDr params, ISlidesContext slidesContext) {
        super(view, params, slidesContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(slidesContext, "slidesContext");
        this.l = (VideoPinchViewContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pr2);
        this.f9442m = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.loading_view);
        this.n = (CoverImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.cover);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.td1);
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.p = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.lg0);
        this.q = (InteractTagViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.lq4);
        this.r = (InteractStickerContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.l3n);
        this.s = (InteractStickerContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.j24);
        this.f9443t = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(params, 259));
        this.u = -1L;
        this.v = new C20279914Gs();
        this.x = new AObjectS87S0200000_33(this, params, 18);
        this.y = new AObjectS170S0100000_33(this, 150);
        if (params.LIZJ.getAdapterSkinMode()) {
            View view2 = this.a;
            if (view2 != null) {
                view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.k, R.color.__res_0x7f060506));
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.k, R.color.__res_0x7f060506));
            }
        }
    }
}
