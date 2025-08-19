package com.bytedance.widget;

import X.C0DWT;
import X.C0DWV;
import X.C2272481DqN;
import X.InterfaceC2272491DqO;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.widget.WidgetManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class WidgetManager {
    public static final Companion Companion = new Companion();
    public final Lazy asyncLayoutInflater$delegate;
    public final View contentView;
    public final Lifecycle parentLifecycle;
    public final Lazy syncLayoutInflater$delegate;
    public C2272481DqN widgetHostInternal;
    public final HashMap<Widget, ViewGroup> widgetViewGroupHashMap;
    public final CopyOnWriteArrayList<Widget> widgets;

    private final AsyncLayoutInflater getAsyncLayoutInflater() {
        return (AsyncLayoutInflater) this.asyncLayoutInflater$delegate.getValue();
    }

    private final LayoutInflater getSyncLayoutInflater() {
        Object value = this.syncLayoutInflater$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-syncLayoutInflater>(...)");
        return (LayoutInflater) value;
    }

    private final C2272481DqN getWidgetHost() {
        C2272481DqN c2272481DqN = this.widgetHostInternal;
        if (c2272481DqN != null) {
            return c2272481DqN;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    public static final class Companion {
        public final WidgetManager of(Widget widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            return widget.getChildWidgetManager$widget_release();
        }

        public final WidgetManager of(FragmentActivity activity, View view) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return create(activity, null, view);
        }

        public final WidgetManager of(Fragment fragment, View view) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            return create(null, fragment, view);
        }

        private final WidgetManager create(FragmentActivity fragmentActivity, Fragment fragment, View view) {
            String str = C2272481DqN.j;
            C2272481DqN c2272481DqNLIZ = C0DWT.LIZ(fragmentActivity, fragment);
            Companion companion = WidgetManager.Companion;
            Lifecycle lifecycle = c2272481DqNLIZ.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "it.lifecycle");
            return companion.of(lifecycle, c2272481DqNLIZ, view);
        }

        public final WidgetManager of(Lifecycle lifecycle, C2272481DqN widgetHost, View view) {
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            Intrinsics.checkNotNullParameter(widgetHost, "widgetHost");
            widgetHost.getClass();
            WidgetManager widgetManager = (WidgetManager) ((WeakHashMap) widgetHost.f).get(lifecycle);
            if (widgetManager == null) {
                WidgetManager widgetManager2 = new WidgetManager(widgetHost, view, lifecycle);
                ((WeakHashMap) widgetHost.f).put(lifecycle, widgetManager2);
                return widgetManager2;
            }
            return widgetManager;
        }
    }

    public final WidgetManager load(Widget widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (this.widgets.contains(widget)) {
            return this;
        }
        widget.setWidgetHost$widget_release(getWidgetHost());
        this.widgets.add(widget);
        getWidgetHost().uV(widget);
        this.parentLifecycle.addObserver(widget);
        return this;
    }

    public final WidgetManager unload(Widget widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.parentLifecycle.removeObserver(widget);
        int i = C0DWV.LIZ[this.parentLifecycle.getCurrentState().ordinal()];
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i == 5) {
                        widget.pause$widget_release();
                        widget.stop$widget_release();
                        widget.destroy$widget_release();
                    }
                } else {
                    widget.stop$widget_release();
                    widget.destroy$widget_release();
                }
            } else {
                widget.destroy$widget_release();
            }
        } else if (!widget.isDestroyed$widget_release()) {
            widget.destroy$widget_release();
        }
        widget.setWidgetHost$widget_release(null);
        this.widgets.remove(widget);
        if (this.widgetViewGroupHashMap.containsKey(widget)) {
            ViewGroup viewGroup = this.widgetViewGroupHashMap.get(widget);
            Intrinsics.checkNotNull(viewGroup);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            this.widgetViewGroupHashMap.remove(widget);
        }
        C2272481DqN widgetHost = getWidgetHost();
        widgetHost.getClass();
        Iterator it = ((ArrayList) widgetHost.e).iterator();
        while (it.hasNext()) {
            ((InterfaceC2272491DqO) it.next()).LIZ();
        }
        return this;
    }

    private final void continueLoad(Widget widget, ViewGroup viewGroup, View view) {
        widget.setContentView$widget_release(view);
        viewGroup.addView(view);
        this.widgets.add(widget);
        getWidgetHost().uV(widget);
        this.parentLifecycle.addObserver(widget);
    }

    public WidgetManager(C2272481DqN widgetHost, View view, Lifecycle parentLifecycle) {
        Intrinsics.checkNotNullParameter(widgetHost, "widgetHost");
        Intrinsics.checkNotNullParameter(parentLifecycle, "parentLifecycle");
        this.contentView = view;
        this.parentLifecycle = parentLifecycle;
        this.asyncLayoutInflater$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(widgetHost, 105));
        this.syncLayoutInflater$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(widgetHost, 106));
        this.widgets = new CopyOnWriteArrayList<>();
        this.widgetViewGroupHashMap = new HashMap<>();
        this.widgetHostInternal = widgetHost;
        ALambdaS880S0100000_49 aLambdaS880S0100000_49 = new ALambdaS880S0100000_49(this, 104);
        widgetHost.getClass();
        widgetHost.g.add(aLambdaS880S0100000_49);
    }

    public final WidgetManager load(int i, final Widget widget, boolean z) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (widget.getLayoutId() <= 0) {
            load(widget);
            return this;
        }
        View view = this.contentView;
        if (view != null) {
            widget.setWidgetHost$widget_release(getWidgetHost());
            final ViewGroup container = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
            Intrinsics.checkNotNullExpressionValue(container, "container");
            widget.setContainerView$widget_release(container);
            this.widgetViewGroupHashMap.put(widget, container);
            if (z) {
                getAsyncLayoutInflater().LIZ(widget.getLayoutId(), container, new AsyncLayoutInflater.OnInflateFinishedListener() { // from class: X.1DqP
                    @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
                    public final /* synthetic */ void onCancel(int i2) {
                        AsyncLayoutInflater.OnInflateFinishedListener.CC.$default$onCancel(this, i2);
                    }

                    @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
                    public final void onInflateFinished(View view2, int i2, ViewGroup viewGroup) {
                        WidgetManager.load$lambda$1(this.LIZ, widget, container, view2, i2, viewGroup);
                    }
                });
                return this;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getSyncLayoutInflater(), widget.getLayoutId(), container, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "syncLayoutInflater.infla…youtId, container, false)");
            continueLoad(widget, container, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return this;
        }
        "make sure this WidgetManager is created with rootView".toString();
        throw new IllegalArgumentException("make sure this WidgetManager is created with rootView");
    }

    public static final void load$lambda$1(WidgetManager this$0, Widget widget, ViewGroup container, View view, int i, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(widget, "$widget");
        Intrinsics.checkNotNullParameter(view, "view");
        if (this$0.widgetHostInternal != null && !this$0.getWidgetHost().isDetached() && !this$0.getWidgetHost().isRemoving() && this$0.parentLifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
            Intrinsics.checkNotNullExpressionValue(container, "container");
            this$0.continueLoad(widget, container, view);
        }
    }
}
