package com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery;

import X.C0DSC;
import X.C1HI6;
import X.C332810CuS;
import X.C332840CuV;
import X.C333150Cv0;
import X.C333380CvN;
import X.C333600Cvj;
import X.C343520DRz;
import X.InterfaceC331340Cs5;
import X.InterfaceC333300CvF;
import X.InterfaceC333330CvI;
import X.InterfaceC333500CvZ;
import X.InterfaceC333590Cvi;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.GalleryModel;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock;
import com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.AnchorV4PhotoWithTitleVH;
import com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.AnchorV4VideoPlayerCompatVH;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.vh.GalleryVideoVH;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionLayout;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPhotoDraweeView;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionViewHolder;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class GalleryCompatAdapter extends C343520DRz {
    public InterfaceC333330CvI h;
    public InterfaceC333590Cvi i;
    public final List<InterfaceC333300CvF> g = new ArrayList();
    public final Function1<Float, Unit> j = new ALambdaS891S0100000_7(this, 245);
    public final Function2<View, RectF, Unit> k = new ALambdaS944S0100000_7(this, 97);

    @Override // X.C343520DRz, com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        onViewAttachedToWindow((GalleryCompatAdapter) viewHolder);
    }

    @Override // X.C343520DRz, com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        onViewDetachedFromWindow((GalleryCompatAdapter) viewHolder);
    }

    public final C332810CuS LLLLLIL(int i) {
        GalleryModel galleryModel;
        List<? extends GalleryModel> list = this.b;
        if (list != null) {
            galleryModel = (GalleryModel) CollectionsKt___CollectionsKt.getOrNull(list, i);
        } else {
            galleryModel = null;
        }
        if (!(galleryModel instanceof C332810CuS)) {
            return null;
        }
        return (C332810CuS) galleryModel;
    }

    @Override // X.C343520DRz, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        GalleryModel galleryModel;
        List<? extends GalleryModel> list = this.b;
        if (list != null && (galleryModel = list.get(i)) != null) {
            return galleryModel.getType();
        }
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C343520DRz, com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter
    public final void onViewAttachedToWindow(TransitionViewHolder holder) {
        InterfaceC333500CvZ interfaceC333500CvZ;
        C332840CuV c332840CuVE2;
        InterfaceC333330CvI interfaceC333330CvI;
        GalleryLayerItemStateManager galleryLayerItemStateManagerLIZJ;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (C333150Cv0.LIZ() && (holder instanceof InterfaceC333500CvZ) && (interfaceC333500CvZ = (InterfaceC333500CvZ) holder) != null && (c332840CuVE2 = interfaceC333500CvZ.e2()) != null && (interfaceC333330CvI = this.h) != null && (galleryLayerItemStateManagerLIZJ = interfaceC333330CvI.LIZJ()) != null) {
            galleryLayerItemStateManagerLIZJ.LIZ(c332840CuVE2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C343520DRz, com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter
    public final void onViewDetachedFromWindow(TransitionViewHolder holder) {
        InterfaceC333500CvZ interfaceC333500CvZ;
        InterfaceC333330CvI interfaceC333330CvI;
        GalleryLayerItemStateManager galleryLayerItemStateManagerLIZJ;
        InterfaceC333300CvF interfaceC333300CvF;
        C332810CuS c332810CuSLLLLLIL;
        InterfaceC331340Cs5 interfaceC331340Cs5;
        PlayerBlock player;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (!C333150Cv0.LIZIZ() && (c332810CuSLLLLLIL = LLLLLIL(holder.getAdapterPosition())) != null && (interfaceC331340Cs5 = c332810CuSLLLLLIL.LIZ) != null && (player = interfaceC331340Cs5.getPlayer()) != null) {
            player.LJJII(true);
        }
        if ((holder instanceof InterfaceC333300CvF) && (interfaceC333300CvF = (InterfaceC333300CvF) holder) != null) {
            interfaceC333300CvF.onViewDetachedFromWindow();
        }
        if (C333150Cv0.LIZ() && (holder instanceof InterfaceC333500CvZ) && (interfaceC333500CvZ = (InterfaceC333500CvZ) holder) != null) {
            C332840CuV c332840CuVE2 = interfaceC333500CvZ.e2();
            if (c332840CuVE2 != null && (interfaceC333330CvI = this.h) != null && (galleryLayerItemStateManagerLIZJ = interfaceC333330CvI.LIZJ()) != null) {
                galleryLayerItemStateManagerLIZJ.LJI(c332840CuVE2);
            }
            interfaceC333500CvZ.LLIIIJ();
        }
    }

    @Override // X.C343520DRz, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        onBindViewHolder(i, (TransitionViewHolder) viewHolder);
    }

    @Override // X.C343520DRz, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return onCreateViewHolder(i, viewGroup);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008a  */
    @Override // X.C343520DRz
    /* renamed from: LLLLJI */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(int r6, com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionViewHolder r7) {
        /*
            r5 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0CuS r3 = r5.LLLLLIL(r6)
            r4 = 0
            if (r3 == 0) goto L8a
            int r0 = r3.getType()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r2 == 0) goto L8a
            int r1 = r2.intValue()
            r0 = 2
            if (r1 != r0) goto L42
            boolean r0 = r7 instanceof X.InterfaceC333300CvF
            if (r0 == 0) goto L2b
            r1 = r7
            X.0CvF r1 = (X.InterfaceC333300CvF) r1
            if (r1 == 0) goto L2b
            X.0Cs5 r0 = r3.LIZ
            r1.a2(r6, r0)
        L2b:
            boolean r0 = r7 instanceof X.C0DSC
            if (r0 == 0) goto L41
            X.0DSC r7 = (X.C0DSC) r7
            if (r7 == 0) goto L41
            com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPhotoDraweeView r2 = r7.a
            if (r2 == 0) goto L41
            r1 = 2131394170(0x7f0a7e7a, float:1.8409017E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            r2.setTag(r1, r0)
        L41:
            return
        L42:
            int r1 = r2.intValue()
            r0 = 7
            if (r1 != r0) goto L71
            boolean r0 = r7 instanceof com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.AnchorV4PhotoWithTitleVH
            if (r0 == 0) goto L6b
            r2 = r7
            com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.AnchorV4PhotoWithTitleVH r2 = (com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.AnchorV4PhotoWithTitleVH) r2
            if (r2 == 0) goto L6b
            java.util.List<? extends com.bytedance.android.ec.model.GalleryModel> r0 = r5.b
            if (r0 == 0) goto L6f
            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r0, r6)
            com.bytedance.android.ec.model.GalleryModel r1 = (com.bytedance.android.ec.model.GalleryModel) r1
        L5c:
            boolean r0 = r1 instanceof com.bytedance.android.ec.model.GalleryMediaModel
            if (r0 == 0) goto L68
            com.bytedance.android.ec.model.GalleryMediaModel r1 = (com.bytedance.android.ec.model.GalleryMediaModel) r1
            if (r1 == 0) goto L68
            java.lang.String r4 = r1.getSkuDescTitle()
        L68:
            r2.j2(r4)
        L6b:
            super.onBindViewHolder(r6, r7)
            goto L2b
        L6f:
            r1 = r4
            goto L5c
        L71:
            int r1 = r2.intValue()
            r0 = 8
            if (r1 != r0) goto L8a
            boolean r0 = r7 instanceof X.C333380CvN
            if (r0 == 0) goto L2b
            r1 = r7
            X.0CvN r1 = (X.C333380CvN) r1
            if (r1 == 0) goto L2b
            X.0CvL r0 = new X.0CvL
            r0.<init>()
            r1.d = r0
            goto L2b
        L8a:
            super.onBindViewHolder(r6, r7)
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryCompatAdapter.onBindViewHolder(int, com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionViewHolder):void");
    }

    @Override // X.C343520DRz
    /* renamed from: LLLLL */
    public final TransitionViewHolder onCreateViewHolder(int i, ViewGroup parent) throws Throwable {
        TransitionViewHolder anchorV4VideoPlayerCompatVH;
        int i2;
        GalleryContext galleryContextLIZ;
        GalleryContext galleryContextLIZ2;
        ITransitionParams iTransitionParams;
        InterfaceC333330CvI interfaceC333330CvI;
        C0DSC c0dsc;
        TransitionPhotoDraweeView transitionPhotoDraweeView;
        GalleryLayerItemStateManager galleryLayerItemStateManagerLIZJ;
        C333600Cvj c333600Cvj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Function0<Rect> function0LJFF = null;
        if (i != 2) {
            if (i != 5) {
                if (i != 7) {
                    if (i != 8) {
                        anchorV4VideoPlayerCompatVH = super.onCreateViewHolder(i, parent);
                    } else {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0d40, parent, false);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                        anchorV4VideoPlayerCompatVH = new C333380CvN(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, null, true, 2);
                    }
                } else {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0d43, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                    anchorV4VideoPlayerCompatVH = new AnchorV4PhotoWithTitleVH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.i);
                }
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0d42, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
                anchorV4VideoPlayerCompatVH = new C333600Cvj(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, this.i);
            }
        } else if (C333150Cv0.LIZIZ()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0d47, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "inflate(...)");
            InterfaceC333330CvI interfaceC333330CvI2 = this.h;
            if (interfaceC333330CvI2 != null) {
                galleryContextLIZ2 = interfaceC333330CvI2.LIZ();
            } else {
                galleryContextLIZ2 = null;
            }
            anchorV4VideoPlayerCompatVH = new GalleryVideoVH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, galleryContextLIZ2);
            ((ArrayList) this.g).add(anchorV4VideoPlayerCompatVH);
        } else {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
            if (C333150Cv0.LIZ()) {
                i2 = R.layout.__res_0x7f0d0d46;
            } else {
                i2 = R.layout.__res_0x7f0d0d45;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i2, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, "inflate(...)");
            InterfaceC333330CvI interfaceC333330CvI3 = this.h;
            if (interfaceC333330CvI3 != null) {
                galleryContextLIZ = interfaceC333330CvI3.LIZ();
            } else {
                galleryContextLIZ = null;
            }
            anchorV4VideoPlayerCompatVH = new AnchorV4VideoPlayerCompatVH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, true, true, galleryContextLIZ, new ALambdaS891S0100000_7(this, 244));
            ((ArrayList) this.g).add(anchorV4VideoPlayerCompatVH);
        }
        if (C333150Cv0.LIZ()) {
            boolean z = anchorV4VideoPlayerCompatVH instanceof C0DSC;
            if (z) {
                iTransitionParams = ((C0DSC) anchorV4VideoPlayerCompatVH).a;
            } else {
                View view = anchorV4VideoPlayerCompatVH.itemView;
                if (view instanceof TransitionLayout) {
                    iTransitionParams = (TransitionLayout) view;
                }
                if ((anchorV4VideoPlayerCompatVH instanceof C333600Cvj) && (c333600Cvj = (C333600Cvj) anchorV4VideoPlayerCompatVH) != null) {
                    c333600Cvj.g = true;
                }
                interfaceC333330CvI = this.h;
                if (interfaceC333330CvI != null && (galleryLayerItemStateManagerLIZJ = interfaceC333330CvI.LIZJ()) != null) {
                    anchorV4VideoPlayerCompatVH.getTransitionLayout().addTransitionListener(galleryLayerItemStateManagerLIZJ.LJIIZILJ);
                }
                if (z && (c0dsc = (C0DSC) anchorV4VideoPlayerCompatVH) != null && (transitionPhotoDraweeView = c0dsc.a) != null) {
                    transitionPhotoDraweeView.setZoomListener(this.j);
                    transitionPhotoDraweeView.addBoundsChangeListener(this.k);
                    final C0DSC c0dsc2 = (C0DSC) anchorV4VideoPlayerCompatVH;
                    transitionPhotoDraweeView.setCallback(new C1HI6() { // from class: X.0CvK
                        public final Matrix LIZIZ = new Matrix();
                        public float LIZJ = Float.MAX_VALUE;

                        @Override // X.C1HI6
                        public final Matrix LIZ() {
                            return this.LIZIZ;
                        }

                        @Override // X.C1HI6
                        public final void LIZIZ(View imageView, RectF imageBounds) {
                            InterfaceC333330CvI interfaceC333330CvI4;
                            float f;
                            Intrinsics.checkNotNullParameter(imageView, "imageView");
                            Intrinsics.checkNotNullParameter(imageBounds, "imageBounds");
                            this.LIZIZ.reset();
                            while (imageView != null && !(imageView instanceof RecyclerView)) {
                                if (imageView.getParent() instanceof TransitionLayout) {
                                    break;
                                }
                                Object parent2 = imageView.getParent();
                                if (parent2 instanceof View) {
                                    imageView = (View) parent2;
                                } else {
                                    imageView = null;
                                }
                            }
                            imageView = null;
                            float height = c0dsc2.getTransitionLayout().getHeight();
                            float width = c0dsc2.getTransitionLayout().getWidth();
                            if (imageBounds.height() <= 0.0f || imageBounds.width() <= 0.0f || height <= 0.0f || width <= 0.0f || imageView == null || imageView.getHeight() <= 0 || (interfaceC333330CvI4 = this.h) == null) {
                                return;
                            }
                            if (this.LIZJ > imageView.getHeight()) {
                                this.LIZJ = imageView.getHeight();
                            }
                            float fHeight = 1.0f;
                            if (height <= this.LIZJ) {
                                f = 1.0f;
                            } else {
                                float height2 = imageView.getHeight();
                                float f2 = this.LIZJ;
                                f = (height2 - f2) / (height - f2);
                            }
                            float fLIZLLL = interfaceC333330CvI4.LIZLLL();
                            float fLJ = (height - (interfaceC333330CvI4.LJ() + AnchorV4PhotoWithTitleVH.l)) - fLIZLLL;
                            if (f < 1.0f) {
                                float f3 = width / height;
                                float fWidth = imageBounds.width() / imageBounds.height();
                                if (f3 < fWidth) {
                                    height = width / fWidth;
                                }
                                if (fLJ < height) {
                                    fHeight = fLJ / height;
                                }
                                float f4 = 1;
                                float f5 = f4 - ((f4 - fHeight) * f);
                                this.LIZIZ.postScale(f5, f5, imageBounds.centerX(), imageBounds.top);
                                float f6 = 2;
                                this.LIZIZ.postTranslate(0.0f, ((fLIZLLL + (fLJ / f6)) - ((imageView.getY() + imageBounds.top) + ((imageBounds.height() / f6) * f5))) * f);
                                return;
                            }
                            if (imageBounds.height() > fLJ) {
                                fHeight = fLJ / imageBounds.height();
                            }
                            this.LIZIZ.postScale(fHeight, fHeight, imageBounds.centerX(), imageBounds.centerY());
                            this.LIZIZ.postTranslate(0.0f, (fLIZLLL + (fLJ / 2)) - imageBounds.centerY());
                        }
                    });
                }
            }
            if (iTransitionParams != null) {
                iTransitionParams.setDragReturnAnimationEnabled(true);
                iTransitionParams.setMaxDragTransitionFactor(0.3f);
                InterfaceC333330CvI interfaceC333330CvI4 = this.h;
                if (interfaceC333330CvI4 != null) {
                    function0LJFF = interfaceC333330CvI4.LJFF();
                }
                iTransitionParams.setGetExitRect(function0LJFF);
            }
            if (anchorV4VideoPlayerCompatVH instanceof C333600Cvj) {
                c333600Cvj.g = true;
            }
            interfaceC333330CvI = this.h;
            if (interfaceC333330CvI != null) {
                anchorV4VideoPlayerCompatVH.getTransitionLayout().addTransitionListener(galleryLayerItemStateManagerLIZJ.LJIIZILJ);
            }
            if (z) {
                transitionPhotoDraweeView.setZoomListener(this.j);
                transitionPhotoDraweeView.addBoundsChangeListener(this.k);
                final C0DSC c0dsc22 = (C0DSC) anchorV4VideoPlayerCompatVH;
                transitionPhotoDraweeView.setCallback(new C1HI6() { // from class: X.0CvK
                    public final Matrix LIZIZ = new Matrix();
                    public float LIZJ = Float.MAX_VALUE;

                    @Override // X.C1HI6
                    public final Matrix LIZ() {
                        return this.LIZIZ;
                    }

                    @Override // X.C1HI6
                    public final void LIZIZ(View imageView, RectF imageBounds) {
                        InterfaceC333330CvI interfaceC333330CvI42;
                        float f;
                        Intrinsics.checkNotNullParameter(imageView, "imageView");
                        Intrinsics.checkNotNullParameter(imageBounds, "imageBounds");
                        this.LIZIZ.reset();
                        while (imageView != null && !(imageView instanceof RecyclerView)) {
                            if (imageView.getParent() instanceof TransitionLayout) {
                                break;
                            }
                            Object parent2 = imageView.getParent();
                            if (parent2 instanceof View) {
                                imageView = (View) parent2;
                            } else {
                                imageView = null;
                            }
                        }
                        imageView = null;
                        float height = c0dsc22.getTransitionLayout().getHeight();
                        float width = c0dsc22.getTransitionLayout().getWidth();
                        if (imageBounds.height() <= 0.0f || imageBounds.width() <= 0.0f || height <= 0.0f || width <= 0.0f || imageView == null || imageView.getHeight() <= 0 || (interfaceC333330CvI42 = this.h) == null) {
                            return;
                        }
                        if (this.LIZJ > imageView.getHeight()) {
                            this.LIZJ = imageView.getHeight();
                        }
                        float fHeight = 1.0f;
                        if (height <= this.LIZJ) {
                            f = 1.0f;
                        } else {
                            float height2 = imageView.getHeight();
                            float f2 = this.LIZJ;
                            f = (height2 - f2) / (height - f2);
                        }
                        float fLIZLLL = interfaceC333330CvI42.LIZLLL();
                        float fLJ = (height - (interfaceC333330CvI42.LJ() + AnchorV4PhotoWithTitleVH.l)) - fLIZLLL;
                        if (f < 1.0f) {
                            float f3 = width / height;
                            float fWidth = imageBounds.width() / imageBounds.height();
                            if (f3 < fWidth) {
                                height = width / fWidth;
                            }
                            if (fLJ < height) {
                                fHeight = fLJ / height;
                            }
                            float f4 = 1;
                            float f5 = f4 - ((f4 - fHeight) * f);
                            this.LIZIZ.postScale(f5, f5, imageBounds.centerX(), imageBounds.top);
                            float f6 = 2;
                            this.LIZIZ.postTranslate(0.0f, ((fLIZLLL + (fLJ / f6)) - ((imageView.getY() + imageBounds.top) + ((imageBounds.height() / f6) * f5))) * f);
                            return;
                        }
                        if (imageBounds.height() > fLJ) {
                            fHeight = fLJ / imageBounds.height();
                        }
                        this.LIZIZ.postScale(fHeight, fHeight, imageBounds.centerX(), imageBounds.centerY());
                        this.LIZIZ.postTranslate(0.0f, (fLIZLLL + (fLJ / 2)) - imageBounds.centerY());
                    }
                });
            }
        }
        return anchorV4VideoPlayerCompatVH;
    }
}
