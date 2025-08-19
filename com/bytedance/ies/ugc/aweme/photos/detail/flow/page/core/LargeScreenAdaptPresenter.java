package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.core;

import X.AbstractC1071370dsS;
import X.C1071660dsv;
import X.C1077800e2p;
import X.C506730JnI;
import android.app.Activity;
import android.graphics.Rect;
import android.util.Size;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.landscape.gallery.LandscapePhotosGalleryLayout;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.vm.LargeScreenPageVM;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.slides.ab.AWEPadAlbumDetailAdapt2;
import com.bytedance.ies.ugc.aweme.slides.minidetail.widget.ContainerSizeCalculator;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class LargeScreenAdaptPresenter extends AbstractC1071370dsS implements OnBreakPointChangeListener {
    public Observer<BreakPointUpdate> h;
    public ViewGroup k;
    public ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f7774m;
    public ViewGroup n;
    public ViewGroup o;
    public ViewGroup p;
    public LandscapePhotosGalleryLayout q;
    public ViewGroup r;
    public ViewGroup s;

    /* renamed from: t, reason: collision with root package name */
    public View f7775t;
    public AvailableWindowSize v;
    public float w;
    public final OwnerViewModelLazy i = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS855S0100000_24(this, 135), null);
    public final OwnerViewModelLazy j = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(LargeScreenPageVM.class), new ALambdaS855S0100000_24(this, 134), null);
    public final ContainerSizeCalculator u = new ContainerSizeCalculator();

    @Override // X.AbstractC1077990e38
    public final void LJJIJ() {
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<BreakPointUpdate> observer = this.h;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJ(observer);
    }

    public final LargeScreenPageVM LJJJ() {
        return (LargeScreenPageVM) this.j.getValue();
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        BreakPointConfig breakPointConfig = new BreakPointConfig(LJJIJIIJIL());
        breakPointConfig.setOrientation(3);
        duxWindowAdaptManager.getClass();
        this.h = DuxWindowAdaptManager.LIZ(breakPointConfig, this);
        ((C1071660dsv) this.i.getValue()).z.LIZLLL(getOwner(), new C506730JnI(new ALambdaS908S0100000_24(this, 67)));
        ((C1071660dsv) this.i.getValue()).c.LIZLLL(getOwner(), new C506730JnI(new ALambdaS908S0100000_24(this, 68)));
    }

    public final void LJJJI() {
        View view;
        ViewGroup viewGroup = this.s;
        if (viewGroup == null || (view = this.f7775t) == null) {
            return;
        }
        ViewGroup viewGroup2 = this.p;
        ViewGroup viewGroup3 = null;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("landscapePhotosContainerParent");
            viewGroup2 = null;
        }
        if (viewGroup2.indexOfChild(view) != -1) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        ViewGroup viewGroup4 = this.p;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("landscapePhotosContainerParent");
        } else {
            viewGroup3 = viewGroup4;
        }
        viewGroup3.addView(view);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tbe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -1;
            layoutParams.height = -1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        this.k = (ViewGroup) LJJII(R.id.tbc);
        DuxWindowAdaptManager.INSTANCE.getClass();
        AvailableWindowSize availableWindowSize = null;
        this.v = DuxWindowAdaptManager.LJI(null);
        this.l = (ViewGroup) LJJII(R.id.comment_container);
        this.f7774m = (ViewGroup) LJJII(R.id.hte);
        this.n = (ViewGroup) LJJII(R.id.n82);
        ViewGroup viewGroup = (ViewGroup) LJJII(R.id.n8k);
        this.o = viewGroup;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("landscapeLeftPageContainer");
            viewGroup = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.tbf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.p = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup2 = this.o;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("landscapeLeftPageContainer");
            viewGroup2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.jp__res_0x7f0a425d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.q = (LandscapePhotosGalleryLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.r = (ViewGroup) LJJII(R.id.fht);
        AvailableWindowSize availableWindowSize2 = this.v;
        if (availableWindowSize2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curPageSize");
        } else {
            availableWindowSize = availableWindowSize2;
        }
        LJJIZ(availableWindowSize);
    }

    public final void LJJJIL() {
        View view;
        ViewGroup viewGroup = this.s;
        if (viewGroup == null || (view = this.f7775t) == null) {
            return;
        }
        if (viewGroup.indexOfChild(view) != -1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        }
        Size sizeLIZ = this.u.LIZ(getContext(), LJJIJIL().LIZIZ);
        DuxWindowAdaptManager.INSTANCE.getClass();
        ViewGroup viewGroup2 = null;
        float f = DuxWindowAdaptManager.LJI(null).LIZJ - (this.w * 2);
        float width = f / (sizeLIZ.getWidth() / sizeLIZ.getHeight());
        LJJJ().d = f;
        LJJJ().c = width;
        ViewGroup viewGroup3 = this.p;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("landscapePhotosContainerParent");
        } else {
            viewGroup2 = viewGroup3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view);
        viewGroup.addView(view, 0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tbe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -1;
            layoutParams.height = (int) width;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wjc);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.requestLayout();
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
    public final void onChange(BreakPointUpdate breakPointUpdate) {
        Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
        AvailableWindowSize pageSize = breakPointUpdate.getPageSize();
        AvailableWindowSize availableWindowSize = this.v;
        if (availableWindowSize == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curPageSize");
            availableWindowSize = null;
        }
        if (Intrinsics.areEqual(pageSize, availableWindowSize)) {
            return;
        }
        this.v = breakPointUpdate.getPageSize();
        LJJIZ(breakPointUpdate.getPageSize());
    }

    public final void LJJIZ(AvailableWindowSize availableWindowSize) {
        float f;
        float f2;
        float f3;
        PhotosService photosService = PhotosService.LIZIZ;
        if (!photosService.LJJIIZI()) {
            LJJJ().a.LJIIIIZZ(0);
            if (availableWindowSize.getWidth() >= BreakPointClass.LJII.LIZ) {
                f3 = 0.65f;
            } else if (availableWindowSize.getWidth() >= BreakPointClass.LJI.LIZ) {
                f3 = 0.75f;
            } else {
                f3 = 1.0f;
            }
            LJJJ().b.LJIIIIZZ(Float.valueOf(f3));
            LargeScreenPageVM largeScreenPageVMLJJJ = LJJJ();
            LargeScreenPageVM.Orientation orientation = LargeScreenPageVM.Orientation.VERTICAL;
            largeScreenPageVMLJJJ.getClass();
            Intrinsics.checkNotNullParameter(orientation, "orientation");
            largeScreenPageVMLJJJ.e.LJIIIIZZ(orientation);
            this.w = (availableWindowSize.LIZJ * (1 - f3)) / 2;
            LJJJIL();
            ViewGroup viewGroup = this.n;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("landscapePageContainer");
                viewGroup = null;
            }
            viewGroup.setVisibility(8);
            ViewGroup viewGroup2 = this.r;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("customCoordinatorLayout");
                viewGroup2 = null;
            }
            ViewGroup.LayoutParams layoutParams = viewGroup2.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMarginStart(0);
                marginLayoutParams.setMarginEnd(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, marginLayoutParams);
                ViewGroup viewGroup3 = this.k;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("verticalCardRootView");
                    viewGroup3 = null;
                }
                int i = (int) this.w;
                viewGroup3.setPadding(i, 0, i, viewGroup3.getPaddingBottom());
                ViewGroup viewGroup4 = this.f7774m;
                if (viewGroup4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("headerContainer");
                    viewGroup4 = null;
                }
                int i2 = (int) this.w;
                viewGroup4.setPadding(i2, 0, i2, viewGroup4.getPaddingBottom());
                LJJJJ(f3, availableWindowSize);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        if (availableWindowSize.getWidth() >= BreakPointClass.LJIIJJI.LIZ) {
            f = 0.6f;
        } else if (availableWindowSize.getWidth() < BreakPointClass.LJIIIZ.LIZ && !IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            f = 0.5f;
        } else {
            f = 0.55f;
        }
        int i3 = (int) (availableWindowSize.LIZJ * f);
        LJJJ().a.LJIIIIZZ(Integer.valueOf(i3));
        LargeScreenPageVM largeScreenPageVMLJJJ2 = LJJJ();
        LargeScreenPageVM.Orientation orientation2 = LargeScreenPageVM.Orientation.HORIZONTAL;
        largeScreenPageVMLJJJ2.getClass();
        Intrinsics.checkNotNullParameter(orientation2, "orientation");
        largeScreenPageVMLJJJ2.e.LJIIIIZZ(orientation2);
        LJJJ().b.LJIIIIZZ(Float.valueOf(1.0f));
        float f4 = 44;
        int statusBarHeight = StatusBarUtil.getStatusBarHeight() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int statusBarHeight2 = availableWindowSize.LIZLLL - StatusBarUtil.getStatusBarHeight();
        if (LJJIJIIJIL() instanceof Activity) {
            Object objLJJIJIIJIL = LJJIJIIJIL();
            Intrinsics.checkNotNull(objLJJIJIIJIL, "null cannot be cast to non-null type android.app.Activity");
            if (DeviceUtils.hasNavBar((Activity) objLJJIJIIJIL)) {
                statusBarHeight2 -= ScreenUtils.getNavigationBarHeight();
            }
        }
        int iRoundToInt = (statusBarHeight2 - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            f2 = 0.5625f;
        } else {
            f2 = 0.75f;
        }
        int iMin = Math.min(i3, (int) (iRoundToInt * f2));
        int i4 = (i3 - iMin) / 2;
        C1077800e2p c1077800e2p = new C1077800e2p(i4, statusBarHeight, iMin, iRoundToInt);
        LargeScreenPageVM largeScreenPageVMLJJJ3 = LJJJ();
        largeScreenPageVMLJJJ3.getClass();
        largeScreenPageVMLJJJ3.f.LJIIIIZZ(c1077800e2p);
        ViewGroup viewGroup5 = this.p;
        if (viewGroup5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("landscapePhotosContainerParent");
            viewGroup5 = null;
        }
        float f5 = i4;
        viewGroup5.setX(f5);
        ViewGroup viewGroup6 = this.p;
        if (viewGroup6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("landscapePhotosContainerParent");
            viewGroup6 = null;
        }
        viewGroup6.setY(statusBarHeight);
        ViewGroup viewGroup7 = this.p;
        if (viewGroup7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("landscapePhotosContainerParent");
            viewGroup7 = null;
        }
        ViewGroup.LayoutParams layoutParams2 = viewGroup7.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.width = iMin;
            layoutParams2.height = iRoundToInt;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup7, layoutParams2);
            final LandscapePhotosGalleryLayout landscapePhotosGalleryLayout = this.q;
            if (landscapePhotosGalleryLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("galleryLayout");
                landscapePhotosGalleryLayout = null;
            }
            ViewGroup.LayoutParams layoutParams3 = landscapePhotosGalleryLayout.getLayoutParams();
            if (layoutParams3 != null) {
                layoutParams3.width = iMin;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(landscapePhotosGalleryLayout, layoutParams3);
                if (AWEPadAlbumDetailAdapt2.LIZ()) {
                    final float f6 = ((iMin - 10.0f) / 2) - 40.0f;
                    if (landscapePhotosGalleryLayout.v == null) {
                        RecyclerView.ItemDecoration itemDecoration = new RecyclerView.ItemDecoration() { // from class: X.0dz4
                            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                            public final void getItemOffsets(Rect outRect, int i5, RecyclerView parent) {
                                int i6;
                                int i7;
                                Intrinsics.checkNotNullParameter(outRect, "outRect");
                                Intrinsics.checkNotNullParameter(parent, "parent");
                                if (landscapePhotosGalleryLayout.c.getItemCount() == 1) {
                                    return;
                                }
                                if (i5 == 0) {
                                    i6 = (int) f6;
                                } else {
                                    i6 = 0;
                                }
                                if (i5 == landscapePhotosGalleryLayout.c.getItemCount() - 1) {
                                    i7 = (int) f6;
                                } else {
                                    i7 = 0;
                                }
                                outRect.set(i6, 0, i7, 0);
                            }
                        };
                        landscapePhotosGalleryLayout.b.addItemDecoration(itemDecoration);
                        landscapePhotosGalleryLayout.v = itemDecoration;
                    }
                }
                photosService.LJJ(f5 + iMin);
                LJJJI();
                ViewGroup viewGroup8 = this.n;
                if (viewGroup8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("landscapePageContainer");
                    viewGroup8 = null;
                }
                viewGroup8.setVisibility(0);
                ViewGroup viewGroup9 = this.o;
                if (viewGroup9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("landscapeLeftPageContainer");
                    viewGroup9 = null;
                }
                ViewGroup.LayoutParams layoutParams4 = viewGroup9.getLayoutParams();
                if (layoutParams4 != null) {
                    layoutParams4.width = i3;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup9, layoutParams4);
                    ViewGroup viewGroup10 = this.r;
                    if (viewGroup10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("customCoordinatorLayout");
                        viewGroup10 = null;
                    }
                    ViewGroup.LayoutParams layoutParams5 = viewGroup10.getLayoutParams();
                    if (layoutParams5 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams5;
                        marginLayoutParams2.setMarginStart(i3);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup10, marginLayoutParams2);
                        ViewGroup viewGroup11 = this.k;
                        if (viewGroup11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("verticalCardRootView");
                            viewGroup11 = null;
                        }
                        viewGroup11.setPadding(0, 0, 0, viewGroup11.getPaddingBottom());
                        ViewGroup viewGroup12 = this.f7774m;
                        if (viewGroup12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("headerContainer");
                            viewGroup12 = null;
                        }
                        viewGroup12.setPadding(0, 0, 0, viewGroup12.getPaddingBottom());
                        LJJJJ(1.0f, availableWindowSize);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public final void LJJJJ(float f, AvailableWindowSize availableWindowSize) {
        ViewGroup viewGroup = null;
        if (f <= 1.0f && (!PhotosService.LIZIZ.LJJIIZI())) {
            float f2 = (availableWindowSize.LIZJ * (1 - f)) / 2;
            ViewGroup viewGroup2 = this.l;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commentContainer");
            } else {
                viewGroup = viewGroup2;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.rou);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                int i = (int) f2;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(i, 0, i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingBottom());
                return;
            }
            return;
        }
        ViewGroup viewGroup3 = this.l;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentContainer");
        } else {
            viewGroup = viewGroup3;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.rou);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(0, 0, 0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getPaddingBottom());
    }
}
