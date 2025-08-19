package com.bytedance.android.shopping.store.tabkit.container;

import X.C618830O8w;
import X.InterfaceC618860O8z;
import X.RunnableC618840O8x;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.common.uiext.ExtensionsKt;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.bytedance.android.shopping.store.tabkit.container.TabKitBottomSheetBehavior;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class TabKitBottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public final int A;
    public VelocityTracker B;
    public boolean C;
    public final Set<InterfaceC618860O8z> D;
    public boolean E;
    public final C618830O8w F;
    public int a;
    public boolean b;
    public int c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f7281m;
    public int n;
    public int o;
    public int p;
    public int q;
    public WeakReference<View> r;
    public ViewDragHelper s;

    /* renamed from: t, reason: collision with root package name */
    public int f7282t;
    public int u;
    public int v;
    public int w;
    public int x;
    public boolean y;
    public final int z;

    public static final class Companion {
    }

    public final int getExpandedOffset() {
        if (this.b) {
            return this.o;
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0O8w] */
    public TabKitBottomSheetBehavior() {
        this.a = 4;
        this.b = true;
        this.e = true;
        this.f = true;
        this.x = -1;
        this.y = true;
        this.D = new LinkedHashSet();
        this.F = new ViewDragHelper.Callback(this) { // from class: X.0O8w
            public final /* synthetic */ TabKitBottomSheetBehavior<V> LIZ;

            {
                this.LIZ = this;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewDragStateChanged(int i) {
                if (i == 1) {
                    this.LIZ.setStateInternal(1);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewVerticalDragRange(View child) {
                Intrinsics.checkNotNullParameter(child, "child");
                TabKitBottomSheetBehavior<V> tabKitBottomSheetBehavior = this.LIZ;
                if (tabKitBottomSheetBehavior.d) {
                    return tabKitBottomSheetBehavior.n;
                }
                return tabKitBottomSheetBehavior.q;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View child, int i) {
                Object value;
                Object value2;
                Object value3;
                Intrinsics.checkNotNullParameter(child, "child");
                TabKitBottomSheetBehavior<V> tabKitBottomSheetBehavior = this.LIZ;
                if (tabKitBottomSheetBehavior.a == 1) {
                    return false;
                }
                ViewDragHelper viewDragHelper = tabKitBottomSheetBehavior.s;
                if (viewDragHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                    viewDragHelper = null;
                }
                if (viewDragHelper.getViewDragState() == 2) {
                    return true;
                }
                this.LIZ.getClass();
                TabKitBottomSheetBehavior<V> tabKitBottomSheetBehavior2 = this.LIZ;
                int i2 = tabKitBottomSheetBehavior2.u - tabKitBottomSheetBehavior2.v;
                if (Math.abs(tabKitBottomSheetBehavior2.f7282t - tabKitBottomSheetBehavior2.w) > Math.abs(i2)) {
                    ECShopABSettings eCShopABSettings = ECShopABSettings.LIZ;
                    Object shopSetting = 0;
                    if (Intrinsics.areEqual("ec_shop_interaction_opt", "ec_shop_launch_opt_common_2")) {
                        if (ECShopABSettings.LIZJ == null) {
                            if (OptSettingManager.autoAnalysisChangedConfig()) {
                                IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                                if (iShoppingPerfOptService == null || (value3 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) == null) {
                                    value3 = shopSetting;
                                }
                                shopSetting = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value3, shopSetting);
                            } else {
                                IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                                if (iShoppingPerfOptService2 != null && (value2 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) != null) {
                                    shopSetting = value2;
                                }
                            }
                            ECShopABSettings.LIZJ = (Integer) shopSetting;
                        }
                        shopSetting = ECShopABSettings.LIZJ;
                        if (shopSetting == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                        }
                    } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
                        try {
                            if (OptSettingManager.autoAnalysisChangedConfig()) {
                                Object obj = ExperimentEntityUtiilKt.setting("ec_shop_interaction_opt", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                                if (obj == null) {
                                    Intrinsics.throwNpe();
                                }
                                shopSetting = OptSettingManager.getShopSetting("ec_shop_interaction_opt", obj, shopSetting);
                            } else {
                                Object value4 = ExperimentEntityUtiilKt.setting("ec_shop_interaction_opt", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                                if (value4 == null) {
                                    Intrinsics.throwNpe();
                                }
                                shopSetting = value4;
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ecs", "getsho3int29opt1", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    } else if (OptSettingManager.autoAnalysisChangedConfig()) {
                        IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                        if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("ec_shop_interaction_opt", shopSetting, true)) == null) {
                            value = shopSetting;
                        }
                        shopSetting = OptSettingManager.getHostSettings("ec_shop_interaction_opt", value, shopSetting);
                    } else {
                        IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                        if (iShoppingPerfOptService4 != null && (value4 = iShoppingPerfOptService4.getValue("ec_shop_interaction_opt", shopSetting, true)) != null) {
                            shopSetting = value4;
                        }
                    }
                    ECShopABSettings.LIZIZ.put("ec_shop_interaction_opt", shopSetting);
                    if (((Number) shopSetting).intValue() == 1) {
                        return false;
                    }
                }
                if (i2 == 0) {
                    return false;
                }
                TabKitBottomSheetBehavior<V> tabKitBottomSheetBehavior3 = this.LIZ;
                if ((tabKitBottomSheetBehavior3.a != 4 || (!tabKitBottomSheetBehavior3.d && i2 >= 0)) && LIZ(tabKitBottomSheetBehavior3.f7282t, tabKitBottomSheetBehavior3.u, -i2, child) != null) {
                    return false;
                }
                return true;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View child, int i, int i2) {
                Intrinsics.checkNotNullParameter(child, "child");
                return child.getLeft();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View releasedChild, float f, float f2) {
                Intrinsics.checkNotNullParameter(releasedChild, "releasedChild");
                this.LIZ.LJI(f2, releasedChild, false);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View child, int i, int i2) {
                int i3;
                int expandedOffset;
                Intrinsics.checkNotNullParameter(child, "child");
                TabKitBottomSheetBehavior<V> tabKitBottomSheetBehavior = this.LIZ;
                if (tabKitBottomSheetBehavior.d) {
                    i3 = tabKitBottomSheetBehavior.n;
                } else {
                    i3 = tabKitBottomSheetBehavior.q;
                }
                if (tabKitBottomSheetBehavior.e) {
                    expandedOffset = tabKitBottomSheetBehavior.getExpandedOffset();
                } else {
                    expandedOffset = tabKitBottomSheetBehavior.q;
                }
                return RangesKt___RangesKt.coerceIn(i, expandedOffset, i3);
            }

            public final View LIZ(int i, int i2, int i3, View view) {
                View childAt;
                View viewLIZ;
                if (view.getVisibility() == 0) {
                    ViewDragHelper viewDragHelper = this.LIZ.s;
                    if (viewDragHelper == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                        viewDragHelper = null;
                    }
                    if (viewDragHelper.isViewUnder(view, i, i2) || (view.getParent() instanceof ViewPager)) {
                        if (view.canScrollVertically(i3)) {
                            return view;
                        }
                        if (view instanceof ViewGroup) {
                            if (view instanceof ViewPager) {
                                ViewPager viewPager = (ViewPager) view;
                                int currentItem = viewPager.getCurrentItem();
                                int childCount = viewPager.getChildCount();
                                for (int i4 = 0; i4 < childCount; i4++) {
                                    childAt = viewPager.getChildAt(i4);
                                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.viewpager.widget.ViewPager.LayoutParams");
                                    ViewPager.LayoutParams layoutParams2 = (ViewPager.LayoutParams) layoutParams;
                                    try {
                                        Field declaredField = layoutParams2.getClass().getDeclaredField("position");
                                        declaredField.setAccessible(true);
                                        Object obj = declaredField.get(layoutParams2);
                                        if (!layoutParams2.LIZ && (obj instanceof Integer) && currentItem == ((Number) obj).intValue()) {
                                            break;
                                        }
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.con.TabKitBottomSheetBehavior$dragCallback$1", "gcuv", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                }
                                childAt = null;
                                if (childAt != null && (viewLIZ = LIZ(i, i2, i3, childAt)) != null) {
                                    return viewLIZ;
                                }
                            } else {
                                ViewGroup viewGroup = (ViewGroup) view;
                                for (int childCount2 = viewGroup.getChildCount() - 1; -1 < childCount2; childCount2--) {
                                    View childAt2 = viewGroup.getChildAt(childCount2);
                                    Intrinsics.checkNotNull(childAt2);
                                    View viewLIZ2 = LIZ(i - childAt2.getLeft(), i2 - childAt2.getTop(), i3, childAt2);
                                    if (viewLIZ2 != null) {
                                        return viewLIZ2;
                                    }
                                }
                            }
                        }
                    }
                }
                return null;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View child, int i, int i2, int i3, int i4) {
                Intrinsics.checkNotNullParameter(child, "child");
                this.LIZ.LJFF(i2, i4);
            }
        };
    }

    public static final class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: X.0O96
            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new TabKitBottomSheetBehavior.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel source) {
                Intrinsics.checkNotNullParameter(source, "source");
                return new TabKitBottomSheetBehavior.SavedState(source);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final TabKitBottomSheetBehavior.SavedState createFromParcel(Parcel source, ClassLoader loader) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(loader, "loader");
                return new TabKitBottomSheetBehavior.SavedState(source);
            }
        };
        public final int a;
        public final int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SavedState(Parcel source) {
            super(source);
            Intrinsics.checkNotNullParameter(source, "source");
            this.a = source.readInt();
            this.b = source.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            super.writeToParcel(dest, i);
            dest.writeInt(this.a);
            dest.writeInt(this.b);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SavedState(Parcelable superState, int i, int i2) {
            super(superState);
            Intrinsics.checkNotNullParameter(superState, "superState");
            this.a = i;
            this.b = i2;
        }
    }

    public final void setHideable(boolean z) {
        if (this.d != z) {
            this.d = z;
            if (!z && this.a == 5) {
                setState(4);
            }
        }
    }

    public final void setPeekHeight(int i) {
        WeakReference<View> weakReference;
        View view;
        if (i == -1) {
            if (!this.k) {
                this.k = true;
            } else {
                return;
            }
        } else {
            if (!this.k && this.c == i) {
                return;
            }
            this.k = false;
            this.c = Math.max(0, i);
            this.q = this.n - i;
        }
        int i2 = this.a;
        if ((i2 == 4 || i2 == 5) && (weakReference = this.r) != null && (view = weakReference.get()) != null) {
            view.requestLayout();
        }
    }

    public final void setStateInternal(int i) {
        View view;
        if (this.a != i) {
            this.a = i;
            WeakReference<View> weakReference = this.r;
            if (weakReference != null && (view = weakReference.get()) != null) {
                Iterator<T> it = this.D.iterator();
                while (it.hasNext()) {
                    ((InterfaceC618860O8z) it.next()).onStateChanged(view, i);
                }
            }
        }
    }

    public final void setState(final int i) {
        if (this.a == i) {
            return;
        }
        WeakReference<View> weakReference = this.r;
        if (weakReference == null) {
            this.E = true;
            if (i == 4 || i == 3 || i == 6 || (this.d && i == 5)) {
                this.a = i;
                return;
            }
            return;
        }
        this.E = false;
        final View view = weakReference.get();
        if (view != null) {
            this.h = true;
            if (view.getParent() != null && view.getParent().isLayoutRequested() && ViewCompat.isAttachedToWindow(view)) {
                TimonTransmit.android_view_View_post(view, new Runnable(this) { // from class: X.0O8y
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ TabKitBottomSheetBehavior<V> a;

                    {
                        this.a = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.startSettlingAnimation(view, i);
                    }
                });
            } else {
                startSettlingAnimation(view, i);
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final Parcelable onSaveInstanceState(CoordinatorLayout parent, V child) {
        int i;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState(parent, child);
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = Bundle.EMPTY;
        }
        Intrinsics.checkNotNull(parcelableOnSaveInstanceState);
        int i2 = this.a;
        if (this.k) {
            i = -1;
        } else {
            i = this.c;
        }
        return new SavedState(parcelableOnSaveInstanceState, i2, i);
    }

    public final void LJFF(int i, int i2) {
        View view;
        int expandedOffset;
        WeakReference<View> weakReference = this.r;
        if (weakReference != null && (view = weakReference.get()) != null) {
            int i3 = this.q;
            if (i > i3) {
                expandedOffset = this.n - i3;
            } else {
                expandedOffset = i3 - getExpandedOffset();
            }
            for (InterfaceC618860O8z interfaceC618860O8z : this.D) {
                if (expandedOffset == 0) {
                    interfaceC618860O8z.LIZ(view, 0.0f);
                    interfaceC618860O8z.LIZIZ(0.0f, this.q - i, i2, this.a, view);
                } else {
                    float f = expandedOffset;
                    interfaceC618860O8z.LIZ(view, (this.q - i) / f);
                    int i4 = this.q - i;
                    interfaceC618860O8z.LIZIZ(i4 / f, i4, i2, this.a, view);
                }
            }
        }
    }

    public final void startSettlingAnimation(View view, int i) {
        int expandedOffset;
        if (i == 4) {
            expandedOffset = this.q;
        } else if (i == 3) {
            expandedOffset = getExpandedOffset();
        } else if (i == 6) {
            int i2 = this.p;
            if (this.b && i2 <= (expandedOffset = this.o)) {
                i = 3;
            } else {
                expandedOffset = i2;
            }
        } else if (i == 5 && this.d) {
            expandedOffset = this.n;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid state: ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        ViewDragHelper viewDragHelper = this.s;
        if (viewDragHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
            viewDragHelper = null;
        }
        if (viewDragHelper.smoothSlideViewTo(view, view.getLeft(), expandedOffset)) {
            setStateInternal(2);
            ViewCompat.postOnAnimation(view, new RunnableC618840O8x(this, view, i));
        } else {
            setStateInternal(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0O8w] */
    public TabKitBottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int iMax;
        int i;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 4;
        this.b = true;
        this.e = true;
        this.f = true;
        this.x = -1;
        this.y = true;
        this.D = new LinkedHashSet();
        this.F = new ViewDragHelper.Callback(this) { // from class: X.0O8w
            public final /* synthetic */ TabKitBottomSheetBehavior<V> LIZ;

            {
                this.LIZ = this;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewDragStateChanged(int i2) {
                if (i2 == 1) {
                    this.LIZ.setStateInternal(1);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewVerticalDragRange(View child) {
                Intrinsics.checkNotNullParameter(child, "child");
                TabKitBottomSheetBehavior<V> tabKitBottomSheetBehavior = this.LIZ;
                if (tabKitBottomSheetBehavior.d) {
                    return tabKitBottomSheetBehavior.n;
                }
                return tabKitBottomSheetBehavior.q;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View child, int i2) {
                Object value;
                Object value2;
                Object value3;
                Intrinsics.checkNotNullParameter(child, "child");
                TabKitBottomSheetBehavior<V> tabKitBottomSheetBehavior = this.LIZ;
                if (tabKitBottomSheetBehavior.a == 1) {
                    return false;
                }
                ViewDragHelper viewDragHelper = tabKitBottomSheetBehavior.s;
                if (viewDragHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                    viewDragHelper = null;
                }
                if (viewDragHelper.getViewDragState() == 2) {
                    return true;
                }
                this.LIZ.getClass();
                TabKitBottomSheetBehavior<V> tabKitBottomSheetBehavior2 = this.LIZ;
                int i22 = tabKitBottomSheetBehavior2.u - tabKitBottomSheetBehavior2.v;
                if (Math.abs(tabKitBottomSheetBehavior2.f7282t - tabKitBottomSheetBehavior2.w) > Math.abs(i22)) {
                    ECShopABSettings eCShopABSettings = ECShopABSettings.LIZ;
                    Object shopSetting = 0;
                    if (Intrinsics.areEqual("ec_shop_interaction_opt", "ec_shop_launch_opt_common_2")) {
                        if (ECShopABSettings.LIZJ == null) {
                            if (OptSettingManager.autoAnalysisChangedConfig()) {
                                IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                                if (iShoppingPerfOptService == null || (value3 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) == null) {
                                    value3 = shopSetting;
                                }
                                shopSetting = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value3, shopSetting);
                            } else {
                                IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                                if (iShoppingPerfOptService2 != null && (value2 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) != null) {
                                    shopSetting = value2;
                                }
                            }
                            ECShopABSettings.LIZJ = (Integer) shopSetting;
                        }
                        shopSetting = ECShopABSettings.LIZJ;
                        if (shopSetting == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                        }
                    } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
                        try {
                            if (OptSettingManager.autoAnalysisChangedConfig()) {
                                Object obj = ExperimentEntityUtiilKt.setting("ec_shop_interaction_opt", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                                if (obj == null) {
                                    Intrinsics.throwNpe();
                                }
                                shopSetting = OptSettingManager.getShopSetting("ec_shop_interaction_opt", obj, shopSetting);
                            } else {
                                Object value4 = ExperimentEntityUtiilKt.setting("ec_shop_interaction_opt", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                                if (value4 == null) {
                                    Intrinsics.throwNpe();
                                }
                                shopSetting = value4;
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ecs", "getsho3int29opt1", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    } else if (OptSettingManager.autoAnalysisChangedConfig()) {
                        IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                        if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("ec_shop_interaction_opt", shopSetting, true)) == null) {
                            value = shopSetting;
                        }
                        shopSetting = OptSettingManager.getHostSettings("ec_shop_interaction_opt", value, shopSetting);
                    } else {
                        IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                        if (iShoppingPerfOptService4 != null && (value4 = iShoppingPerfOptService4.getValue("ec_shop_interaction_opt", shopSetting, true)) != null) {
                            shopSetting = value4;
                        }
                    }
                    ECShopABSettings.LIZIZ.put("ec_shop_interaction_opt", shopSetting);
                    if (((Number) shopSetting).intValue() == 1) {
                        return false;
                    }
                }
                if (i22 == 0) {
                    return false;
                }
                TabKitBottomSheetBehavior<V> tabKitBottomSheetBehavior3 = this.LIZ;
                if ((tabKitBottomSheetBehavior3.a != 4 || (!tabKitBottomSheetBehavior3.d && i22 >= 0)) && LIZ(tabKitBottomSheetBehavior3.f7282t, tabKitBottomSheetBehavior3.u, -i22, child) != null) {
                    return false;
                }
                return true;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View child, int i2, int i22) {
                Intrinsics.checkNotNullParameter(child, "child");
                return child.getLeft();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View releasedChild, float f, float f2) {
                Intrinsics.checkNotNullParameter(releasedChild, "releasedChild");
                this.LIZ.LJI(f2, releasedChild, false);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View child, int i2, int i22) {
                int i3;
                int expandedOffset;
                Intrinsics.checkNotNullParameter(child, "child");
                TabKitBottomSheetBehavior<V> tabKitBottomSheetBehavior = this.LIZ;
                if (tabKitBottomSheetBehavior.d) {
                    i3 = tabKitBottomSheetBehavior.n;
                } else {
                    i3 = tabKitBottomSheetBehavior.q;
                }
                if (tabKitBottomSheetBehavior.e) {
                    expandedOffset = tabKitBottomSheetBehavior.getExpandedOffset();
                } else {
                    expandedOffset = tabKitBottomSheetBehavior.q;
                }
                return RangesKt___RangesKt.coerceIn(i2, expandedOffset, i3);
            }

            public final View LIZ(int i2, int i22, int i3, View view) {
                View childAt;
                View viewLIZ;
                if (view.getVisibility() == 0) {
                    ViewDragHelper viewDragHelper = this.LIZ.s;
                    if (viewDragHelper == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                        viewDragHelper = null;
                    }
                    if (viewDragHelper.isViewUnder(view, i2, i22) || (view.getParent() instanceof ViewPager)) {
                        if (view.canScrollVertically(i3)) {
                            return view;
                        }
                        if (view instanceof ViewGroup) {
                            if (view instanceof ViewPager) {
                                ViewPager viewPager = (ViewPager) view;
                                int currentItem = viewPager.getCurrentItem();
                                int childCount = viewPager.getChildCount();
                                for (int i4 = 0; i4 < childCount; i4++) {
                                    childAt = viewPager.getChildAt(i4);
                                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.viewpager.widget.ViewPager.LayoutParams");
                                    ViewPager.LayoutParams layoutParams2 = (ViewPager.LayoutParams) layoutParams;
                                    try {
                                        Field declaredField = layoutParams2.getClass().getDeclaredField("position");
                                        declaredField.setAccessible(true);
                                        Object obj = declaredField.get(layoutParams2);
                                        if (!layoutParams2.LIZ && (obj instanceof Integer) && currentItem == ((Number) obj).intValue()) {
                                            break;
                                        }
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.con.TabKitBottomSheetBehavior$dragCallback$1", "gcuv", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                }
                                childAt = null;
                                if (childAt != null && (viewLIZ = LIZ(i2, i22, i3, childAt)) != null) {
                                    return viewLIZ;
                                }
                            } else {
                                ViewGroup viewGroup = (ViewGroup) view;
                                for (int childCount2 = viewGroup.getChildCount() - 1; -1 < childCount2; childCount2--) {
                                    View childAt2 = viewGroup.getChildAt(childCount2);
                                    Intrinsics.checkNotNull(childAt2);
                                    View viewLIZ2 = LIZ(i2 - childAt2.getLeft(), i22 - childAt2.getTop(), i3, childAt2);
                                    if (viewLIZ2 != null) {
                                        return viewLIZ2;
                                    }
                                }
                            }
                        }
                    }
                }
                return null;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View child, int i2, int i22, int i3, int i4) {
                Intrinsics.checkNotNullParameter(child, "child");
                this.LIZ.LJFF(i22, i4);
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.behavior_hideable, R.attr.behavior_peekHeight, R.attr.__res_0x7f040138, R.attr.__res_0x7f040196});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(1);
        setPeekHeight((typedValuePeekValue == null || (i = typedValuePeekValue.data) != -1) ? typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1) : i);
        setHideable(typedArrayObtainStyledAttributes.getBoolean(0, false));
        boolean z = typedArrayObtainStyledAttributes.getBoolean(3, true);
        if (this.b != z) {
            this.b = z;
            if (this.r != null) {
                if (z) {
                    iMax = Math.max(this.n - this.f7281m, this.o);
                } else {
                    iMax = this.n - this.f7281m;
                }
                this.q = iMax;
            }
            setStateInternal((this.b && this.a == 6) ? 3 : this.a);
        }
        this.i = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.z = viewConfiguration.getScaledMinimumFlingVelocity();
        this.A = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onRestoreInstanceState(CoordinatorLayout parent, V child, Parcelable state) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(state, "state");
        SavedState savedState = (SavedState) state;
        Parcelable superState = savedState.getSuperState();
        if (superState == null) {
            superState = Bundle.EMPTY;
        }
        super.onRestoreInstanceState(parent, child, superState);
        setPeekHeight(savedState.b);
        int i = savedState.a;
        if (i == 1 || i == 2) {
            i = 4;
        }
        this.a = i;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onInterceptTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
        ViewDragHelper viewDragHelper;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.f && child.isShown()) {
            int actionMasked = event.getActionMasked();
            this.f7282t = (int) event.getX();
            this.u = (int) event.getY();
            ViewDragHelper viewDragHelper2 = null;
            if (actionMasked == 0) {
                this.x = -1;
                VelocityTracker velocityTracker = this.B;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                }
                this.B = null;
            }
            if (this.B == null) {
                this.B = VelocityTracker.obtain();
            }
            VelocityTracker velocityTracker2 = this.B;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(event);
            }
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    this.x = -1;
                    if (!this.y) {
                        this.y = true;
                        return false;
                    }
                }
            } else {
                this.x = event.getPointerId(event.getActionIndex());
                this.v = (int) event.getY();
                this.w = (int) event.getX();
                ViewDragHelper viewDragHelper3 = this.s;
                if (viewDragHelper3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                } else {
                    viewDragHelper2 = viewDragHelper3;
                }
                viewDragHelper2.abort();
                this.C = false;
                if (!parent.isPointInChildBounds(child, this.f7282t, this.v)) {
                    ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("shop_bottom_sheet");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Not touching the sheet. parent=");
                    sb.append(parent);
                    sb.append("\nchild=");
                    sb.append(child);
                    sb.append("\n,lastTouchX=");
                    sb.append(this.f7282t);
                    sb.append("\n,initialTouchY=");
                    sb.append(this.v);
                    eCLoggerTag.d(StringBuilderCache.release(sb));
                    this.y = false;
                }
            }
            if (!this.y || (viewDragHelper = this.s) == null || !viewDragHelper.shouldInterceptTouchEvent(event)) {
                return false;
            }
            return true;
        }
        this.y = false;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onLayoutChild(CoordinatorLayout parent, V child, int i) {
        int iMax;
        View view;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        if (parent.getFitsSystemWindows() && !child.getFitsSystemWindows()) {
            child.setFitsSystemWindows(true);
        }
        int top = child.getTop();
        parent.onLayoutChild(child, i);
        this.n = parent.getHeight();
        if (this.k) {
            if (this.l == 0) {
                this.l = ExtensionsKt.LIZ(64);
            }
            this.f7281m = Math.max(this.l, this.n - ((parent.getWidth() * 9) / 16));
        } else {
            this.f7281m = this.c;
        }
        int iMax2 = Math.max(0, this.n - child.getHeight());
        this.o = iMax2;
        int i2 = this.n;
        this.p = i2 / 2;
        if (this.b) {
            iMax = Math.max(i2 - this.f7281m, iMax2);
        } else {
            iMax = i2 - this.f7281m;
        }
        this.q = iMax;
        switch (this.a) {
            case 1:
            case 2:
                ViewCompat.offsetTopAndBottom(child, top - child.getTop());
                break;
            case 3:
                ViewCompat.offsetTopAndBottom(child, getExpandedOffset());
                break;
            case 4:
                ViewCompat.offsetTopAndBottom(child, iMax);
                break;
            case 5:
                ViewCompat.offsetTopAndBottom(child, this.n);
                break;
            case 6:
                ViewCompat.offsetTopAndBottom(child, this.p);
                break;
        }
        this.r = new WeakReference<>(child);
        if (this.s == null) {
            ViewDragHelper viewDragHelperCreate = ViewDragHelper.create(parent, this.F);
            Intrinsics.checkNotNullExpressionValue(viewDragHelperCreate, "create(...)");
            this.s = viewDragHelperCreate;
        }
        child.getTop();
        if (this.E) {
            this.E = false;
            WeakReference<View> weakReference = this.r;
            if (weakReference != null && (view = weakReference.get()) != null) {
                Iterator<InterfaceC618860O8z> it = this.D.iterator();
                while (it.hasNext()) {
                    it.next().onStateChanged(view, this.a);
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0023 A[PHI: r1
      0x0023: PHI (r1v10 int) = (r1v1 int), (r1v5 int), (r1v6 int), (r1v1 int), (r1v12 int) binds: [B:72:0x00ee, B:60:0x00ca, B:53:0x00ae, B:31:0x0062, B:13:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(float r9, android.view.View r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.tabkit.container.TabKitBottomSheetBehavior.LJI(float, android.view.View, boolean):void");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.f || !child.isShown()) {
            return false;
        }
        ECLogService eCLogService = ECLogService.INSTANCE;
        eCLogService.tag("shop_bottom_sheet").d("onTouchEvent lastTouchY=" + this.u + ", initialTouchY=" + this.v + ", currentY=" + event.getY() + ",child.top=" + child.getTop() + ",state=" + this.a);
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0 && this.a == 1) {
            return true;
        }
        if (this.g && child.getTop() >= this.q && ((int) event.getY()) > this.u) {
            child.setTop(this.q);
            eCLogService.tag("shop_bottom_sheet").d("onTouchEvent, intercept");
            return false;
        }
        this.f7282t = (int) event.getX();
        this.u = (int) event.getY();
        ViewDragHelper viewDragHelper = null;
        if (actionMasked == 0) {
            this.x = -1;
            VelocityTracker velocityTracker = this.B;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            this.B = null;
        }
        if (this.B == null) {
            this.B = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker2 = this.B;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(event);
        }
        ViewDragHelper viewDragHelper2 = this.s;
        if (viewDragHelper2 != null) {
            try {
                viewDragHelper2.processTouchEvent(event);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.con.tab41", "otoe", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        if (this.y && actionMasked == 2) {
            int iAbs = Math.abs(this.v - this.u);
            ViewDragHelper viewDragHelper3 = this.s;
            if (viewDragHelper3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                viewDragHelper3 = null;
            }
            if (iAbs >= viewDragHelper3.getTouchSlop()) {
                ViewDragHelper viewDragHelper4 = this.s;
                if (viewDragHelper4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                } else {
                    viewDragHelper = viewDragHelper4;
                }
                viewDragHelper.captureChildView(child, event.getPointerId(event.getActionIndex()));
            }
        }
        this.h = false;
        return this.y;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onStopNestedScroll(CoordinatorLayout coordinatorLayout, V child, View target, int i) {
        float yVelocity;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (child.getTop() == getExpandedOffset()) {
            setStateInternal(3);
            return;
        }
        if (Intrinsics.areEqual(target, (Object) null) && this.C) {
            VelocityTracker velocityTracker = this.B;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(1000, this.A);
                yVelocity = velocityTracker.getYVelocity(this.x);
            } else {
                yVelocity = 0.0f;
            }
            LJI(yVelocity, child, true);
            this.C = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V child, View target, float f, float f2) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (this.f && Intrinsics.areEqual(target, (Object) null)) {
            if (this.a != 3 || super.onNestedPreFling(coordinatorLayout, child, target, f, f2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V child, View directTargetChild, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(directTargetChild, "directTargetChild");
        Intrinsics.checkNotNullParameter(target, "target");
        this.C = false;
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("shop_bottom_sheet");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStartNestedScroll ,child.top=");
        sb.append(child.getTop());
        sb.append(",state=");
        sb.append(this.a);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V child, View target, int i, int i2, int[] consumed, int i3) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (i3 == 1 || !Intrinsics.areEqual(target, (Object) null)) {
            return;
        }
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("shop_bottom_sheet");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNestedPreScroll ,child.top=");
        sb.append(child.getTop());
        sb.append(",state=");
        sb.append(this.a);
        sb.append(", dy=");
        sb.append(i2);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        int top = child.getTop();
        int i4 = top - i2;
        if (i2 > 0) {
            if (i4 < getExpandedOffset()) {
                int expandedOffset = top - getExpandedOffset();
                consumed[1] = expandedOffset;
                ViewCompat.offsetTopAndBottom(child, -expandedOffset);
                setStateInternal(3);
            } else {
                consumed[1] = i2;
                ViewCompat.offsetTopAndBottom(child, -i2);
                setStateInternal(1);
            }
        } else if (i2 < 0 && !target.canScrollVertically(-1)) {
            int i5 = this.q;
            if (i4 > i5 && !this.d) {
                int i6 = top - i5;
                consumed[1] = i6;
                ViewCompat.offsetTopAndBottom(child, -i6);
                setStateInternal(4);
            } else {
                consumed[1] = i2;
                ViewCompat.offsetTopAndBottom(child, -i2);
                setStateInternal(1);
            }
        }
        LJFF(child.getTop(), i2);
        this.C = true;
    }
}
