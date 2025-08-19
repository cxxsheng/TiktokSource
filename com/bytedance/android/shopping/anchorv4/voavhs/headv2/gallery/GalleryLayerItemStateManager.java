package com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery;

import X.AbstractC333320CvH;
import X.C0DSC;
import X.C333140Cuz;
import X.C333310CvG;
import X.C363000E4x;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryLayerItemStateManager;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryViewModel;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPhotoDraweeView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS17S0100001_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class GalleryLayerItemStateManager {
    public final Function0<RecyclerView> LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public GalleryViewModel LJ;
    public ValueAnimator LJFF;
    public ValueAnimator LJI;
    public ValueAnimator LJII;
    public ValueAnimator LJIIIIZZ;
    public final List<AbstractC333320CvH> LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public int LJIILL;
    public boolean LJIILLIIL;
    public final C333140Cuz LJIIZILJ;

    public final void LIZLLL(List<? extends AbstractC333320CvH> list) {
        LIZIZ(this.LIZ.invoke(), list);
        LJIIIIZZ(list);
        LJII(this, null, 0.0f, 0.0f, false, new ALambdaS480S0200000_7((List) list, (List<? extends AbstractC333320CvH>) this, (GalleryLayerItemStateManager) 80), 14);
    }

    public final void LJ(boolean z) {
        float f;
        float f2;
        if (this.LJIIJJI == 0 || z == this.LIZJ) {
            return;
        }
        this.LIZJ = z;
        if (z) {
            f = 1.0f;
            f2 = 0.0f;
        } else {
            f = 0.0f;
            f2 = 1.0f;
        }
        this.LJFF = LJII(this, this.LJFF, f, f2, false, new ALambdaS17S0100001_7(this, f2, 1), 8);
    }

    public final void LJIIIIZZ(List<? extends AbstractC333320CvH> list) {
        C0DSC c0dsc;
        TransitionPhotoDraweeView transitionPhotoDraweeView;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.LIZ.invoke().findViewHolderForAdapterPosition(this.LJIILL);
        RectF availableImageBounds = null;
        if ((viewHolderFindViewHolderForAdapterPosition instanceof C0DSC) && (c0dsc = (C0DSC) viewHolderFindViewHolderForAdapterPosition) != null && (transitionPhotoDraweeView = c0dsc.a) != null) {
            availableImageBounds = transitionPhotoDraweeView.getAvailableImageBounds();
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((AbstractC333320CvH) it.next()).LIZIZ(availableImageBounds);
        }
    }

    public final void LIZ(AbstractC333320CvH item) {
        Intrinsics.checkNotNullParameter(item, "item");
        C333310CvG c333310CvG = item.LIZIZ;
        if (c333310CvG.LIZ) {
            this.LJIIJ++;
        }
        if (c333310CvG.LIZIZ) {
            this.LJIIJJI++;
        }
        if (c333310CvG.LIZLLL != -1) {
            this.LJIILIIL++;
        }
        if (c333310CvG.LJ) {
            this.LJIILJJIL++;
        }
        if (c333310CvG.LIZJ) {
            this.LJIIL++;
        }
        ((ArrayList) this.LJIIIZ).add(item);
        if (item.LIZIZ.LJFF) {
            item.LIZ.setVisibility(8);
        }
        if (this.LJIILLIIL) {
            LIZLLL(CollectionsKt__CollectionsJVMKt.listOf(item));
        }
    }

    public final void LIZJ(boolean z) {
        float f;
        float f2;
        if (this.LIZLLL == z) {
            return;
        }
        this.LIZLLL = z;
        Iterator it = ((ArrayList) this.LJIIIZ).iterator();
        while (it.hasNext()) {
            ((AbstractC333320CvH) it.next()).LIZJ(z);
        }
        if (this.LJIIL == 0) {
            return;
        }
        if (this.LIZLLL) {
            f = 1.0f;
            f2 = 0.0f;
        } else {
            f = 0.0f;
            f2 = 1.0f;
            LJIIIIZZ(this.LJIIIZ);
        }
        this.LJIIIIZZ = LJII(this, this.LJIIIIZZ, f, f2, false, new ALambdaS17S0100001_7(this, f2, 0), 8);
    }

    public final void LJFF(float f) {
        boolean z;
        float f2;
        float f3;
        if (this.LJIIJ != 0 && !this.LIZJ) {
            double d = f;
            if (d <= 1.02d && d >= 0.98d) {
                z = false;
            } else {
                z = true;
            }
            if (z == this.LIZIZ) {
                return;
            }
            this.LIZIZ = z;
            if (z) {
                f2 = 1.0f;
                f3 = 0.0f;
            } else {
                f2 = 0.0f;
                f3 = 1.0f;
            }
            this.LJI = LJII(this, this.LJI, f2, f3, false, new ALambdaS17S0100001_7(this, f3, 2), 8);
        }
    }

    public final void LJI(AbstractC333320CvH item) {
        Intrinsics.checkNotNullParameter(item, "item");
        C333310CvG c333310CvG = item.LIZIZ;
        if (c333310CvG.LIZ) {
            this.LJIIJ--;
        }
        if (c333310CvG.LIZIZ) {
            this.LJIIJJI--;
        }
        if (c333310CvG.LIZLLL != -1) {
            this.LJIILIIL--;
        }
        if (c333310CvG.LJ) {
            this.LJIILJJIL--;
        }
        if (c333310CvG.LIZJ) {
            this.LJIIL--;
        }
        ((ArrayList) this.LJIIIZ).remove(item);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Cuz] */
    public GalleryLayerItemStateManager(boolean z, Function0<? extends RecyclerView> getPager) {
        Intrinsics.checkNotNullParameter(getPager, "getPager");
        this.LIZ = getPager;
        this.LJIIIZ = new ArrayList();
        this.LJIILL = -1;
        this.LJIILLIIL = !z;
        this.LJIIZILJ = new TransitionListener() { // from class: X.0Cuz
            @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
            public final void onTransitionBegin(int i) {
                if (i == 2) {
                    this.a.LJ(true);
                }
            }

            @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
            public final void onTransitionEnd(int i) {
                if (i == 0) {
                    GalleryViewModel galleryViewModel = this.a.LJ;
                    if (galleryViewModel != null) {
                        GalleryViewModel.Yk1(galleryViewModel.f, 3);
                    }
                    GalleryLayerItemStateManager galleryLayerItemStateManager = this.a;
                    galleryLayerItemStateManager.LJIILLIIL = true;
                    galleryLayerItemStateManager.LIZLLL(galleryLayerItemStateManager.LJIIIZ);
                }
            }

            @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
            public final void onTransitionChanged(int i, float f) {
                boolean z2 = true;
                if (i != 1 && i != 3) {
                    return;
                }
                GalleryLayerItemStateManager galleryLayerItemStateManager = this.a;
                if (i != 3 && f >= 0.99d) {
                    z2 = false;
                }
                galleryLayerItemStateManager.LJ(z2);
            }
        };
    }

    public final void LIZIZ(RecyclerView recyclerView, List<? extends AbstractC333320CvH> list) {
        float x;
        Integer num;
        RectF availableImageBounds;
        C0DSC c0dsc;
        TransitionPhotoDraweeView transitionPhotoDraweeView;
        Boolean boolValueOf;
        C0DSC c0dsc2;
        TransitionPhotoDraweeView transitionPhotoDraweeView2;
        C0DSC c0dsc3;
        TransitionPhotoDraweeView transitionPhotoDraweeView3;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(list, "list");
        if (!this.LJIILLIIL) {
            return;
        }
        int width = recyclerView.getWidth();
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if (childAt.getX() >= 0.0f) {
                RecyclerView.ViewHolder viewHolderFindContainingViewHolder = recyclerView.findContainingViewHolder(childAt);
                if (viewHolderFindContainingViewHolder != null) {
                    Integer numValueOf = Integer.valueOf(viewHolderFindContainingViewHolder.getAdapterPosition());
                    if (childAt.getX() != 0.0f && numValueOf.intValue() != 0) {
                        if ((viewHolderFindContainingViewHolder instanceof C0DSC) && (c0dsc3 = (C0DSC) viewHolderFindContainingViewHolder) != null && (transitionPhotoDraweeView3 = c0dsc3.a) != null) {
                            availableImageBounds = transitionPhotoDraweeView3.getAvailableImageBounds();
                        } else {
                            availableImageBounds = null;
                        }
                        Integer numValueOf2 = Integer.valueOf(numValueOf.intValue() - 1);
                        View viewLIZJ = C363000E4x.LIZJ(i - 1, recyclerView);
                        if (viewLIZJ != null) {
                            RecyclerView.ViewHolder viewHolderFindContainingViewHolder2 = recyclerView.findContainingViewHolder(viewLIZJ);
                            if ((viewHolderFindContainingViewHolder2 instanceof C0DSC) && (c0dsc2 = (C0DSC) viewHolderFindContainingViewHolder2) != null && (transitionPhotoDraweeView2 = c0dsc2.a) != null) {
                                transitionPhotoDraweeView2.getAvailableImageBounds();
                            }
                        }
                        float f = width;
                        x = (f - childAt.getX()) / f;
                        num = numValueOf;
                        numValueOf = numValueOf2;
                    } else {
                        if ((viewHolderFindContainingViewHolder instanceof C0DSC) && (c0dsc = (C0DSC) viewHolderFindContainingViewHolder) != null && (transitionPhotoDraweeView = c0dsc.a) != null) {
                            transitionPhotoDraweeView.getAvailableImageBounds();
                        }
                        x = 0.0f;
                        num = null;
                        availableImageBounds = null;
                    }
                    if (numValueOf != null) {
                        int iIntValue = numValueOf.intValue();
                        if (num != null && iIntValue >= num.intValue()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("curPos must be smaller than nextPos, cur=");
                            sb.append(iIntValue);
                            sb.append(" next=");
                            sb.append(num);
                            throw new IllegalArgumentException(StringBuilderCache.release(sb));
                        }
                        if (this.LJIILIIL > 0) {
                            for (AbstractC333320CvH abstractC333320CvH : list) {
                                if (abstractC333320CvH.LIZIZ.LIZLLL == 0) {
                                    boolean zLIZ = abstractC333320CvH.LIZ(iIntValue);
                                    if (num == null) {
                                        abstractC333320CvH.LIZ.setTranslationX(zLIZ ? 0.0f : width);
                                    } else if (zLIZ != abstractC333320CvH.LIZ(num.intValue())) {
                                        if (zLIZ) {
                                            abstractC333320CvH.LIZ.setTranslationX(-(width * x));
                                        } else {
                                            abstractC333320CvH.LIZ.setTranslationX((1 - x) * width);
                                        }
                                    }
                                }
                            }
                        }
                        if (this.LJIILJJIL > 0) {
                            for (AbstractC333320CvH abstractC333320CvH2 : list) {
                                if (abstractC333320CvH2.LIZIZ.LJ) {
                                    if (availableImageBounds != null) {
                                        availableImageBounds.height();
                                    }
                                    boolean zLIZ2 = abstractC333320CvH2.LIZ(iIntValue);
                                    if (num != null) {
                                        boolValueOf = Boolean.valueOf(abstractC333320CvH2.LIZ(num.intValue()));
                                    } else {
                                        boolValueOf = null;
                                    }
                                    if (!zLIZ2) {
                                        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                                        }
                                    } else {
                                        Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
                                    }
                                }
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    public static void LJIIIZ(View view, float f, float f2, AbstractC333320CvH abstractC333320CvH) {
        boolean z;
        boolean z2 = true;
        if (f2 == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (view.getVisibility() == 8) {
                view.setVisibility(0);
            }
        } else {
            if (view.getVisibility() == 8) {
                return;
            }
            if (f2 == f) {
                view.setVisibility(8);
            }
        }
        if (view.getAlpha() != f2) {
            view.setAlpha(f);
        }
        if (f2 == f) {
            if (f2 != 1.0f) {
                z2 = false;
            }
            abstractC333320CvH.LIZLLL(z2);
        }
    }

    public static ValueAnimator LJII(GalleryLayerItemStateManager galleryLayerItemStateManager, Animator animator, float f, float f2, boolean z, Function1 function1, int i) {
        if ((i & 1) != 0) {
            animator = null;
        }
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        galleryLayerItemStateManager.getClass();
        if (animator != null) {
            animator.cancel();
        }
        if (z) {
            function1.invoke(Float.valueOf(f2));
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(100L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(function1, 57));
        valueAnimatorOfFloat.start();
        return valueAnimatorOfFloat;
    }
}
