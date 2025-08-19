package com.bytedance.android.shopping.anchorv4.voavhs.head.gallery;

import X.C333640Cvn;
import Y.ASListenerS1S0300000_7;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.PhotoViewDialogFragment;
import com.bytedance.android.ui.ec.widget.photodraweeview.IIndicatorView;
import com.bytedance.android.ui.ec.widget.photodraweeview.OnDismissListener;
import com.bytedance.android.ui.ec.widget.photodraweeview.OnPageSelectedListener;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class PhotoViewDialogFragment extends DialogFragment implements SceneInterface {
    public float backgroundAlphaFactor;
    public float backgroundAlphaFactorWhenDragEnd;
    public int currentPosInternal;
    public Rect defaultStartRect;
    public ArrayList<IIndicatorView> indicatorViews;
    public boolean isAnimatedShow;
    public Function0<Unit> onDestroyListener;
    public OnDismissListener onDismissListener;
    public OnPageSelectedListener onPageSelectedListener;
    public RecyclerView pager;
    public FrameLayout rootContainer;
    public final TransitionPagerAdapter<?> transitionAdapter;

    public void dispatchScroll(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
    }

    public void dispatchScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
    }

    public String getSceneFullName() {
        return "com/bytedance/android/shopping/anchorv4/voavhs/head/gallery/PhotoViewDialogFragment";
    }

    public String getSceneSimpleName() {
        return "PhotoViewDialogFragment";
    }

    public void onPageSelected(int i, boolean z) {
    }

    public final int getCurrentPosInternal() {
        return this.currentPosInternal;
    }

    public final int getCurrentPosition() {
        return this.currentPosInternal;
    }

    public final Rect getDefaultStartRect() {
        return this.defaultStartRect;
    }

    public final Function0<Unit> getOnDestroyListener() {
        return this.onDestroyListener;
    }

    public final OnDismissListener getOnDismissListener() {
        return this.onDismissListener;
    }

    public final OnPageSelectedListener getOnPageSelectedListener() {
        return this.onPageSelectedListener;
    }

    public final TransitionPagerAdapter<?> getTransitionAdapter() {
        return this.transitionAdapter;
    }

    public final boolean isAnimatedShow() {
        return this.isAnimatedShow;
    }

    public final RecyclerView getPager() {
        RecyclerView recyclerView = this.pager;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pager");
        return null;
    }

    public final FrameLayout getRootContainer() {
        FrameLayout frameLayout = this.rootContainer;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
        return null;
    }

    private final void initAdapter() {
        getPager().setAdapter(this.transitionAdapter);
        this.transitionAdapter.setInternalTransitionListener(new TransitionListener() { // from class: X.0DRC
            @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
            public final void onTransitionBegin(int i) {
                Iterator<IIndicatorView> it = this.a.indicatorViews.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionBegin(i);
                }
            }

            @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
            public final void onTransitionEnd(int i) {
                if (i != 2) {
                    if (i == 3) {
                        PhotoViewDialogFragment photoViewDialogFragment = this.a;
                        photoViewDialogFragment.backgroundAlphaFactorWhenDragEnd = photoViewDialogFragment.backgroundAlphaFactor;
                    }
                } else {
                    this.a.dismiss();
                    FragmentActivity activity = this.a.getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                }
                Iterator<IIndicatorView> it = this.a.indicatorViews.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionEnd(i);
                }
            }

            @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
            public final void onTransitionChanged(int i, float f) {
                float fMax;
                PhotoViewDialogFragment photoViewDialogFragment = this.a;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                fMax = 1.0f;
                            } else {
                                fMax = 1 - Math.max(f, 0.0f);
                            }
                        } else {
                            fMax = (1 - f) * photoViewDialogFragment.backgroundAlphaFactorWhenDragEnd;
                        }
                    } else {
                        float f2 = photoViewDialogFragment.backgroundAlphaFactorWhenDragEnd;
                        fMax = ((1 - f2) * f) + f2;
                    }
                } else {
                    fMax = f;
                }
                photoViewDialogFragment.backgroundAlphaFactor = fMax;
                this.a.getRootContainer().getBackground().setAlpha((int) (this.a.backgroundAlphaFactor * 255));
                Iterator<IIndicatorView> it = this.a.indicatorViews.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionChanged(i, f);
                }
            }
        });
        this.transitionAdapter.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.0Di7
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                super.onChanged();
                PhotoViewDialogFragment photoViewDialogFragment = this.LIZ;
                Iterator<IIndicatorView> it = photoViewDialogFragment.indicatorViews.iterator();
                while (it.hasNext()) {
                    it.next().onDataChanged(photoViewDialogFragment.getTransitionAdapter());
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2) {
                super.onItemRangeChanged(i, i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                super.onItemRangeInserted(i, i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
                super.onItemRangeRemoved(i, i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2, int i3) {
                super.onItemRangeMoved(i, i2, i3);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2, Object obj) {
                super.onItemRangeChanged(i, i2, obj);
            }
        });
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        this.transitionAdapter.onDestroy();
        OnDismissListener onDismissListener = this.onDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(this.currentPosInternal);
        }
        super.dismissAllowingStateLoss();
    }

    public void dispatchOnPageSelected() {
        Iterator<IIndicatorView> it = this.indicatorViews.iterator();
        while (it.hasNext()) {
            it.next().onPageSelected(this.currentPosInternal);
        }
        onPageSelected$default(this, this.currentPosInternal, false, 2, null);
        OnPageSelectedListener onPageSelectedListener = this.onPageSelectedListener;
        if (onPageSelectedListener != null) {
            onPageSelectedListener.onPageSelected(this.currentPosInternal);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Dialog dialog = getDialog();
        if (dialog != null && dialog.isShowing()) {
            dismiss();
        } else {
            this.transitionAdapter.onDestroy();
        }
        Function0<Unit> function0 = this.onDestroyListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        Window window;
        super.onResume();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 2);
            int i = Build.VERSION.SDK_INT;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), OpenOptimizeTakePhotoMaxH.OPTION_H);
            if (i > 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
        }
    }

    public final void setAnimatedShow(boolean z) {
        this.isAnimatedShow = z;
    }

    public final void setOnDestroyListener(Function0<Unit> function0) {
        this.onDestroyListener = function0;
    }

    public final void setOnDismissListener(OnDismissListener onDismissListener) {
        this.onDismissListener = onDismissListener;
    }

    public final void setOnPageSelectedListener(OnPageSelectedListener onPageSelectedListener) {
        this.onPageSelectedListener = onPageSelectedListener;
    }

    public final void setDefaultStartRect(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "<set-?>");
        this.defaultStartRect = rect;
    }

    public final void setPager(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.pager = recyclerView;
    }

    public final void setRootContainer(FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.rootContainer = frameLayout;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        initAllViews(context);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, 0);
    }

    public final void setCurrentPosInternal(int i) {
        if (this.currentPosInternal != i) {
            this.currentPosInternal = i;
            dispatchOnPageSelected();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void addIndicatorView(IIndicatorView indicatorView) {
        Intrinsics.checkNotNullParameter(indicatorView, "indicatorView");
        this.indicatorViews.add(indicatorView);
        getRootContainer().addView((View) indicatorView);
        indicatorView.onAttach(this.currentPosInternal, this.transitionAdapter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void removeIndicatorView(IIndicatorView indicatorView) {
        Intrinsics.checkNotNullParameter(indicatorView, "indicatorView");
        this.indicatorViews.remove(indicatorView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(getRootContainer(), (View) indicatorView);
        indicatorView.onDetach(this.currentPosInternal, this.transitionAdapter);
    }

    public PhotoViewDialogFragment(TransitionPagerAdapter<?> transitionAdapter) {
        int width;
        Window window;
        WindowManager windowManager;
        Display defaultDisplay;
        Window window2;
        WindowManager windowManager2;
        Display defaultDisplay2;
        Intrinsics.checkNotNullParameter(transitionAdapter, "transitionAdapter");
        this.transitionAdapter = transitionAdapter;
        this.currentPosInternal = -1;
        Rect rect = new Rect();
        Dialog dialog = getDialog();
        int height = 0;
        if (dialog != null && (window2 = dialog.getWindow()) != null && (windowManager2 = window2.getWindowManager()) != null && (defaultDisplay2 = windowManager2.getDefaultDisplay()) != null) {
            width = defaultDisplay2.getWidth();
        } else {
            width = 0;
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null && (windowManager = window.getWindowManager()) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            height = defaultDisplay.getHeight();
        }
        int i = width / 2;
        rect.left = i;
        int i2 = height / 2;
        rect.top = i2;
        rect.right = i;
        rect.bottom = i2;
        this.defaultStartRect = rect;
        this.indicatorViews = new ArrayList<>();
        this.backgroundAlphaFactor = 1.0f;
        this.backgroundAlphaFactorWhenDragEnd = 1.0f;
    }

    public void initAllViews(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        setRootContainer(frameLayout);
        RecyclerView recyclerView = new RecyclerView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, new ViewGroup.LayoutParams(-1, -1));
        setPager(recyclerView);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        RecyclerView pager = getPager();
        linearLayoutManager.setOrientation(0);
        pager.setLayoutManager(linearLayoutManager);
        new PagerSnapHelper().attachToRecyclerView(getPager());
        getRootContainer().addView(getPager(), 0);
        getPager().addOnScrollListener(new ASListenerS1S0300000_7(this, linearLayoutManager, 1));
        initAdapter();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FrameLayout rootContainer = getRootContainer();
        try {
            rootContainer.setBackgroundColor(C333640Cvn.LIZIZ(R.color.__res_0x7f0603d9));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.vo.hea5.gal.pho58", "ocv", "java/lang/Throwable", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(th);
        }
        if (this.isAnimatedShow) {
            getRootContainer().getBackground().setAlpha(0);
            this.backgroundAlphaFactor = 0.0f;
        }
        return rootContainer;
    }

    public final void showAnimated(FragmentManager fragmentManager, int i, Rect rect) {
        if (fragmentManager == null) {
            return;
        }
        Dialog dialog = getDialog();
        if (dialog != null && dialog.isShowing()) {
            return;
        }
        if (i >= this.transitionAdapter.getItemCount()) {
            setCurrentPosInternal(0);
            showNow(fragmentManager, "compat_anchor_v4_gallery");
            return;
        }
        setCurrentPosInternal(i);
        getPager().scrollToPosition(i);
        TransitionPagerAdapter<?> transitionPagerAdapter = this.transitionAdapter;
        if (rect == null) {
            rect = this.defaultStartRect;
        }
        transitionPagerAdapter.setEnterAnimationParams(i, rect);
        this.isAnimatedShow = true;
        showNow(fragmentManager, "compat_anchor_v4_gallery");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showAnimated(androidx.fragment.app.FragmentManager r6, int r7, android.view.View r8) {
        /*
            r5 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            if (r6 != 0) goto L8
            return
        L8:
            boolean r0 = r8 instanceof com.facebook.drawee.view.GenericDraweeView
            if (r0 == 0) goto L48
            r0 = r8
            com.facebook.drawee.view.DraweeView r0 = (com.facebook.drawee.view.DraweeView) r0
        Lf:
            r4 = 0
            if (r0 == 0) goto L30
            com.facebook.drawee.interfaces.DraweeHierarchy r0 = r0.getHierarchy()
            com.facebook.drawee.generic.GenericDraweeHierarchy r0 = (com.facebook.drawee.generic.GenericDraweeHierarchy) r0
            if (r0 == 0) goto L30
            android.graphics.RectF r1 = new android.graphics.RectF
            r1.<init>()
            r0.getActualImageBounds(r1)
            float r0 = r1.width()
            int r3 = (int) r0
            float r0 = r1.height()
            int r2 = (int) r0
            if (r2 == 0) goto L30
            if (r3 != 0) goto L38
        L30:
            int r3 = r8.getWidth()
            int r2 = r8.getHeight()
        L38:
            r0 = 2
            int[] r1 = new int[r0]
            r1[r4] = r3
            r0 = 1
            r1[r0] = r2
            android.graphics.Rect r0 = com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionUtils.calculateStartRect(r8, r1)
            r5.showAnimated(r6, r7, r0)
            return
        L48:
            r0 = 0
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.PhotoViewDialogFragment.showAnimated(androidx.fragment.app.FragmentManager, int, android.view.View):void");
    }

    public static /* synthetic */ void onPageSelected$default(PhotoViewDialogFragment photoViewDialogFragment, int i, boolean z, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                z = false;
            }
            photoViewDialogFragment.onPageSelected(i, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onPageSelected");
    }
}
