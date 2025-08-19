package com.bytedance.photodraweeview;

import X.C1261570ipE;
import X.C337060D3d;
import X.C818860VxZ;
import Y.ASListenerS30S0100000_42;
import android.R;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.core.app.ComponentActivity;
import androidx.core.view.ViewGroupKt;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.photodraweeview.ExtensionsKt;
import com.bytedance.photodraweeview.IIndicatorView;
import com.bytedance.photodraweeview.OnPageSelectedListener;
import com.bytedance.photodraweeview.PhotoViewerDialog;
import com.bytedance.photodraweeview.circular.LooperHorizontalLinearLayoutManager;
import com.bytedance.photodraweeview.transition.TransitionListener;
import com.bytedance.photodraweeview.transition.TransitionPagerAdapter;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class PhotoViewerDialog extends Dialog implements OnPageSelectedListener, ByteXGenericLifecycleObserver {
    public int _currentPos;
    public float backgroundAlphaFactor;
    public float backgroundAlphaFactorWhenDragEnd;
    public Rect defaultStartRect;
    public int dismissAnimationType;
    public ArrayList<IIndicatorView> indicatorViews;
    public boolean isAnimatedShow;
    public boolean isInfinityLoop;
    public OnDismissListener onDismissListener;
    public OnPageSelectedListener onPageSelectedListener;
    public OrientationHelper orientationHelper;
    public RecyclerView pager;
    public IRestoreTransitionProvider restoreTransitionProvider;
    public final FrameLayout rootContainer;
    public final TransitionPagerAdapter<?> transitionAdapter;

    public void com_bytedance_photodraweeview_PhotoViewerDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_photodraweeview_PhotoViewerDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_photodraweeview_PhotoViewerDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_photodraweeview_PhotoViewerDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_photodraweeview_PhotoViewerDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_photodraweeview_PhotoViewerDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_photodraweeview_PhotoViewerDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final int getCurrentPos() {
        return this._currentPos;
    }

    public final Rect getDefaultStartRect() {
        return this.defaultStartRect;
    }

    public final int getDismissAnimationType() {
        return this.dismissAnimationType;
    }

    public final OnDismissListener getOnDismissListener() {
        return this.onDismissListener;
    }

    public final OnPageSelectedListener getOnPageSelectedListener() {
        return this.onPageSelectedListener;
    }

    public final RecyclerView getPager() {
        return this.pager;
    }

    public final IRestoreTransitionProvider getRestoreTransitionProvider() {
        return this.restoreTransitionProvider;
    }

    public final FrameLayout getRootContainer() {
        return this.rootContainer;
    }

    public final TransitionPagerAdapter<?> getTransitionAdapter() {
        return this.transitionAdapter;
    }

    public final boolean isInfinityLoop() {
        return this.isInfinityLoop;
    }

    private final void makeNavigateBarTransparent() {
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 134217728);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        this.transitionAdapter.onDestroy();
        OnDismissListener onDismissListener = this.onDismissListener;
        if (onDismissListener != null) {
            onDismissListener.LIZ();
        }
        super.dismiss();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        if (isShowing()) {
            dismiss();
        } else {
            this.transitionAdapter.onDestroy();
        }
    }

    private final void initAdapter() {
        this.pager.setAdapter(this.transitionAdapter);
        this.transitionAdapter.setInternalTransitionListener(new TransitionListener() { // from class: X.16Hn
            @Override // com.bytedance.photodraweeview.transition.TransitionListener
            public final void onTransitionBegin(int i) {
                Iterator<IIndicatorView> it = this.a.indicatorViews.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionBegin(i);
                }
            }

            @Override // com.bytedance.photodraweeview.transition.TransitionListener
            public final void onTransitionEnd(int i) {
                if (i != 2) {
                    if (i == 3) {
                        PhotoViewerDialog photoViewerDialog = this.a;
                        photoViewerDialog.backgroundAlphaFactorWhenDragEnd = photoViewerDialog.backgroundAlphaFactor;
                    }
                } else {
                    this.a.dismiss();
                }
                Iterator<IIndicatorView> it = this.a.indicatorViews.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionEnd(i);
                }
            }

            @Override // com.bytedance.photodraweeview.transition.TransitionListener
            public final void onTransitionChanged(int i, float f) {
                float fMin;
                PhotoViewerDialog photoViewerDialog = this.a;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            fMin = 1.0f;
                            if (i == 3) {
                                fMin = 1 - Math.min(1.0f, Math.max(f, 0.0f));
                            }
                        } else {
                            fMin = photoViewerDialog.backgroundAlphaFactorWhenDragEnd * (1 - f);
                        }
                    } else {
                        float f2 = photoViewerDialog.backgroundAlphaFactorWhenDragEnd;
                        fMin = f2 + ((1 - f2) * f);
                    }
                } else {
                    fMin = f;
                }
                photoViewerDialog.backgroundAlphaFactor = fMin;
                Drawable background = this.a.getRootContainer().getBackground();
                Intrinsics.checkNotNullExpressionValue(background, "rootContainer.background");
                background.setAlpha((int) (this.a.backgroundAlphaFactor * 255));
                Iterator<IIndicatorView> it = this.a.indicatorViews.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionChanged(i, f);
                }
            }
        });
        this.transitionAdapter.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.16Hq
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                super.onChanged();
                Iterator<IIndicatorView> it = this.LIZ.indicatorViews.iterator();
                while (it.hasNext()) {
                    it.next().Bg(this.LIZ.getTransitionAdapter());
                }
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
            public final void onItemRangeChanged(int i, int i2) {
                super.onItemRangeChanged(i, i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2, Object obj) {
                super.onItemRangeChanged(i, i2, obj);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2, int i3) {
                super.onItemRangeMoved(i, i2, i3);
            }
        });
    }

    private final void updateLayoutManager() {
        RecyclerView.LayoutManager looperHorizontalLinearLayoutManager;
        RecyclerView recyclerView = this.pager;
        if (this.isInfinityLoop) {
            looperHorizontalLinearLayoutManager = new LooperHorizontalLinearLayoutManager(getContext());
        } else {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
            linearLayoutManager.setOrientation(0);
            looperHorizontalLinearLayoutManager = linearLayoutManager;
        }
        recyclerView.setLayoutManager(looperHorizontalLinearLayoutManager);
        this.orientationHelper = OrientationHelper.createHorizontalHelper(this.pager.getLayoutManager());
    }

    @Override // com.bytedance.photodraweeview.OnPageSelectedListener
    public void onPageSelected(int i) {
        OnPageSelectedListener.DefaultImpls.onPageSelected(this, i);
    }

    @Override // com.bytedance.photodraweeview.OnPageSelectedListener
    public void onPageUnselected(int i) {
        OnPageSelectedListener.DefaultImpls.onPageUnselected(this, i);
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

    public final void setDismissAnimationType(int i) {
        this.dismissAnimationType = i;
        this.transitionAdapter.setDismissAnimationType$photodraweeview_release(i);
    }

    public final void setRestoreTransitionProvider(IRestoreTransitionProvider iRestoreTransitionProvider) {
        this.restoreTransitionProvider = iRestoreTransitionProvider;
        this.transitionAdapter.setRestoreTransitionProvider$photodraweeview_release(iRestoreTransitionProvider);
    }

    public static void INVOKESPECIAL_com_bytedance_photodraweeview_PhotoViewerDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_photodraweeview_PhotoViewerDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(PhotoViewerDialog photoViewerDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(photoViewerDialog, false);
        }
        photoViewerDialog.com_bytedance_photodraweeview_PhotoViewerDialog__hide$___twin___();
    }

    public static void com_bytedance_photodraweeview_PhotoViewerDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(PhotoViewerDialog photoViewerDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(photoViewerDialog, true);
        }
        photoViewerDialog.com_bytedance_photodraweeview_PhotoViewerDialog__onStart$___twin___();
    }

    public static void com_bytedance_photodraweeview_PhotoViewerDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(PhotoViewerDialog photoViewerDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(photoViewerDialog, false);
        }
        photoViewerDialog.com_bytedance_photodraweeview_PhotoViewerDialog__onStop$___twin___();
    }

    public final void bindRestoreRecyclerView(final RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        setRestoreTransitionProvider(new IRestoreTransitionProvider() { // from class: X.16Hz
            @Override // com.bytedance.photodraweeview.IRestoreTransitionProvider
            public final View getRestoreView(int i) {
                for (View view : ViewGroupKt.getChildren(recyclerView)) {
                    if (recyclerView.getChildAdapterPosition(view) == i) {
                        GenericDraweeView genericDraweeViewLIZ = ExtensionsKt.LIZ(view);
                        if (genericDraweeViewLIZ != null) {
                            return genericDraweeViewLIZ;
                        }
                        return view;
                    }
                }
                return null;
            }
        });
    }

    public final void setInfinityLoop(boolean z) {
        if (z != this.isInfinityLoop) {
            this.isInfinityLoop = z;
            updateLayoutManager();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void addIndicatorView(IIndicatorView indicatorView) {
        Intrinsics.checkNotNullParameter(indicatorView, "indicatorView");
        this.indicatorViews.add(indicatorView);
        this.rootContainer.addView((View) indicatorView);
        indicatorView.Gp(this._currentPos, this.transitionAdapter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void removeIndicatorView(IIndicatorView indicatorView) {
        Intrinsics.checkNotNullParameter(indicatorView, "indicatorView");
        this.indicatorViews.remove(indicatorView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.rootContainer, (View) indicatorView);
        indicatorView.Ey(this.transitionAdapter);
    }

    public final void show(int i) {
        if (!isShowing()) {
            this.pager.scrollToPosition(i);
            setCurrentPos(i, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
        }
    }

    private final void dispatchOnPageUnSelected(int i) {
        Iterator<IIndicatorView> it = this.indicatorViews.iterator();
        while (it.hasNext()) {
            it.next().onPageUnselected(i);
        }
        onPageUnselected(i);
        OnPageSelectedListener onPageSelectedListener = this.onPageSelectedListener;
        if (onPageSelectedListener != null) {
            onPageSelectedListener.onPageUnselected(i);
        }
        this.transitionAdapter.onPageUnselected(i);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.requestFeature(1);
        }
        setContentView(this.rootContainer);
        Window window2 = getWindow();
        if (window2 != null) {
            WindowManager.LayoutParams attributes = window2.getAttributes();
            window2.setLayout(-1, -1);
            window2.setBackgroundDrawable(new ColorDrawable(0));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2).setPadding(0, 0, 0, 0);
            int i = Build.VERSION.SDK_INT;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, Integer.MIN_VALUE);
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "window.decorView");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, OpenOptimizeTakePhotoMaxH.OPTION_H);
            if (i > 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            makeNavigateBarTransparent();
            FrameLayout frameLayout = this.rootContainer;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            frameLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.black));
            if (this.isAnimatedShow) {
                Drawable background = this.rootContainer.getBackground();
                Intrinsics.checkNotNullExpressionValue(background, "rootContainer.background");
                background.setAlpha(0);
                this.backgroundAlphaFactor = 0.0f;
            }
        }
    }

    @Override // com.bytedance.photodraweeview.OnPageSelectedListener
    public void onPageSelected(int i, boolean z) {
        OnPageSelectedListener.DefaultImpls.onPageSelected(this, i, z);
    }

    public final void setCurrentPos(int i, boolean z) {
        int i2 = this._currentPos;
        if (i2 != i) {
            dispatchOnPageUnSelected(i2);
            this._currentPos = i;
            dispatchOnPageSelected(i, z);
        }
    }

    public final void showAnimated(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        GenericDraweeView genericDraweeViewLIZ = ExtensionsKt.LIZ(view);
        if (genericDraweeViewLIZ != null) {
            view = genericDraweeViewLIZ;
        }
        showAnimated(i, C337060D3d.LIZ(view));
    }

    private final void dispatchOnPageSelected(int i, boolean z) {
        Iterator<IIndicatorView> it = this.indicatorViews.iterator();
        while (it.hasNext()) {
            it.next().onPageSelected(i);
        }
        onPageSelected(i);
        OnPageSelectedListener onPageSelectedListener = this.onPageSelectedListener;
        if (onPageSelectedListener != null) {
            onPageSelectedListener.onPageSelected(i);
        }
        this.transitionAdapter.onPageSelected(i);
        Iterator<IIndicatorView> it2 = this.indicatorViews.iterator();
        while (it2.hasNext()) {
            it2.next().onPageSelected(i, z);
        }
        onPageSelected(i, z);
        OnPageSelectedListener onPageSelectedListener2 = this.onPageSelectedListener;
        if (onPageSelectedListener2 != null) {
            onPageSelectedListener2.onPageSelected(i, z);
        }
        this.transitionAdapter.onPageSelected(i, z);
    }

    public final void showAnimated(int i, Rect rect) {
        if (!isShowing()) {
            if (i >= this.transitionAdapter.getItemCount()) {
                setCurrentPos(0, false);
                this.pager.scrollToPosition(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
                return;
            }
            setCurrentPos(i, false);
            this.pager.scrollToPosition(i);
            TransitionPagerAdapter<?> transitionPagerAdapter = this.transitionAdapter;
            if (rect == null) {
                rect = this.defaultStartRect;
            }
            transitionPagerAdapter.setEnterAnimationParams$photodraweeview_release(i, rect);
            this.isAnimatedShow = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoViewerDialog(Context context, TransitionPagerAdapter<?> transitionAdapter) {
        int width;
        int height;
        Lifecycle lifecycle;
        WindowManager windowManager;
        Display defaultDisplay;
        WindowManager windowManager2;
        Display defaultDisplay2;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(transitionAdapter, "transitionAdapter");
        this.transitionAdapter = transitionAdapter;
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        this.rootContainer = frameLayout;
        this._currentPos = -1;
        Rect rect = new Rect();
        Window window = getWindow();
        if (window != null && (windowManager2 = window.getWindowManager()) != null && (defaultDisplay2 = windowManager2.getDefaultDisplay()) != null) {
            width = defaultDisplay2.getWidth();
        } else {
            width = 0;
        }
        Window window2 = getWindow();
        if (window2 != null && (windowManager = window2.getWindowManager()) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            height = defaultDisplay.getHeight();
        } else {
            height = 0;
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
        RecyclerView recyclerView = new RecyclerView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, new ViewGroup.LayoutParams(-1, -1));
        this.pager = recyclerView;
        new PagerSnapHelper().attachToRecyclerView(this.pager);
        frameLayout.addView(this.pager, 0);
        this.pager.addOnScrollListener(new ASListenerS30S0100000_42(this, 10));
        initAdapter();
        ComponentActivity componentActivity = (ComponentActivity) (context instanceof FragmentActivity ? context : null);
        if (componentActivity != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        updateLayoutManager();
    }

    public final void showAnimated(final int i, final View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (z && this.restoreTransitionProvider == null) {
            setRestoreTransitionProvider(new IRestoreTransitionProvider() { // from class: X.16Hs
                @Override // com.bytedance.photodraweeview.IRestoreTransitionProvider
                public final View getRestoreView(int i2) {
                    if (i2 == i) {
                        return view;
                    }
                    return null;
                }
            });
        }
        showAnimated(i, view);
    }
}
