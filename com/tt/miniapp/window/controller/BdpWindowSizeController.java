package com.tt.miniapp.window.controller;

import android.graphics.Rect;
import android.os.SystemClock;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.serviceapi.hostimpl.ui.control.IWindowSizeController;
import com.bytedance.bdp.serviceapi.hostimpl.ui.listener.OnWindowSizeChangeListener;
import com.bytedance.bdp.serviceapi.hostimpl.ui.modal.BdpAvailableWindowSize;
import com.bytedance.bdp.serviceapi.hostimpl.ui.modal.BdpViewConfigStore;
import com.bytedance.bdp.serviceapi.hostimpl.ui.modal.BdpWindowSizeConfig;
import com.bytedance.bdp.serviceapi.hostimpl.ui.modal.BdpWindowSizeStore;
import com.bytedance.bdp.serviceapi.hostimpl.ui.modal.BdpWindowSizeUpdate;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.ALambdaS320S0300000_47;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public final class BdpWindowSizeController implements IWindowSizeController, Observer<BdpWindowSizeUpdate> {
    public static final BdpWindowSizeController INSTANCE = new BdpWindowSizeController();

    private final void addViewWindowSizeLiveData(View view) {
        if (view != null && BdpViewConfigStore.INSTANCE.getViewWindowSizeLiveData(view) == null) {
            BdpPool.runOnMain(new ALambdaS572S0200000_47(view, this, 64));
        }
    }

    private final void removeViewLayoutChangeListener(View view) {
        BdpViewConfigStore bdpViewConfigStore;
        View.OnLayoutChangeListener viewSizeLayoutListener;
        if (view != null && (viewSizeLayoutListener = (bdpViewConfigStore = BdpViewConfigStore.INSTANCE).getViewSizeLayoutListener(view)) != null) {
            view.removeOnLayoutChangeListener(viewSizeLayoutListener);
            bdpViewConfigStore.saveViewSizeLayoutListener(view, null);
        }
    }

    private final void removeViewWindowSIzeLiveData(View view) {
        MutableLiveData<BdpWindowSizeUpdate> viewWindowSizeLiveData;
        if (view != null && (viewWindowSizeLiveData = BdpViewConfigStore.INSTANCE.getViewWindowSizeLiveData(view)) != null) {
            BdpPool.runOnMain(new ALambdaS320S0300000_47((MutableLiveData) viewWindowSizeLiveData, (MutableLiveData<BdpWindowSizeUpdate>) this, (BdpWindowSizeController) view, (View) 23));
        }
    }

    private final void addViewLayoutChangeListener(View view) {
        if (view == null) {
            return;
        }
        BdpViewConfigStore bdpViewConfigStore = BdpViewConfigStore.INSTANCE;
        if (bdpViewConfigStore.getViewSizeLayoutListener(view) == null) {
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = view.getWidth();
            final Ref.IntRef intRef2 = new Ref.IntRef();
            intRef2.element = view.getHeight();
            View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: com.tt.miniapp.window.controller.BdpWindowSizeController$addViewLayoutChangeListener$listener$1
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View v, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    int i9;
                    int i10 = i3 - i;
                    if (i10 > 0 && (i9 = i4 - i2) > 0) {
                        Ref.IntRef intRef3 = intRef;
                        if (intRef3.element == i10 && intRef2.element == i9) {
                            return;
                        }
                        intRef3.element = i10;
                        intRef2.element = i9;
                        BdpWindowSizeController bdpWindowSizeController = BdpWindowSizeController.INSTANCE;
                        Intrinsics.checkNotNullExpressionValue(v, "v");
                        bdpWindowSizeController.updateViewSize(v, new Rect(i, i2, i3, i4), new Rect(i5, i6, i7, i8), false);
                    }
                }
            };
            view.addOnLayoutChangeListener(onLayoutChangeListener);
            bdpViewConfigStore.saveViewSizeLayoutListener(view, onLayoutChangeListener);
        }
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(BdpWindowSizeUpdate bdpWindowSizeUpdate) {
        View view;
        OnWindowSizeChangeListener listener;
        if (bdpWindowSizeUpdate != null && (view = bdpWindowSizeUpdate.getView()) != null) {
            int orientation = bdpWindowSizeUpdate.getOrientation();
            CopyOnWriteArraySet<BdpWindowSizeStore> windowSizeStores = BdpViewConfigStore.INSTANCE.getWindowSizeStores(view);
            if (windowSizeStores != null) {
                Iterator<BdpWindowSizeStore> it = windowSizeStores.iterator();
                while (it.hasNext()) {
                    BdpWindowSizeStore next = it.next();
                    if ((next.getConfig().getOrientation() & orientation) != 0 && (listener = next.getListener()) != null) {
                        listener.onChange(bdpWindowSizeUpdate);
                    }
                }
                return;
            }
            return;
        }
        BdpLogger.e("BdpWindowSizeController", "onChanged：view is null!");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.control.IWindowSizeController
    public void removeWindowSizeChangeListener(Observer<BdpWindowSizeUpdate> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (!(observer instanceof BdpWindowSizeStore)) {
            return;
        }
        BdpWindowSizeStore bdpWindowSizeStore = (BdpWindowSizeStore) observer;
        View view = bdpWindowSizeStore.getConfig().getView();
        BdpViewConfigStore bdpViewConfigStore = BdpViewConfigStore.INSTANCE;
        CopyOnWriteArraySet<BdpWindowSizeStore> windowSizeStores = bdpViewConfigStore.getWindowSizeStores(view);
        if (windowSizeStores != null && windowSizeStores.remove(observer)) {
            bdpViewConfigStore.saveWindowSizeStores(view, windowSizeStores);
        }
        CopyOnWriteArraySet<BdpWindowSizeStore> windowSizeStores2 = bdpViewConfigStore.getWindowSizeStores(view);
        if (windowSizeStores2 == null || windowSizeStores2.isEmpty()) {
            removeViewLayoutChangeListener(view);
            removeViewWindowSIzeLiveData(view);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeWindowSizeChangeListener: cost time ");
        sb.append(SystemClock.uptimeMillis() - jUptimeMillis);
        sb.append(",listener=");
        sb.append(bdpWindowSizeStore.getListener());
        BdpLogger.d("BdpWindowSizeController", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.control.IWindowSizeController
    public Observer<BdpWindowSizeUpdate> addWindowSizeChangeListener(BdpWindowSizeConfig windowSizeConfig, final boolean z, OnWindowSizeChangeListener listener) {
        Intrinsics.checkNotNullParameter(windowSizeConfig, "windowSizeConfig");
        Intrinsics.checkNotNullParameter(listener, "listener");
        long jUptimeMillis = SystemClock.uptimeMillis();
        final View view = windowSizeConfig.getView();
        if (view == null) {
            BdpLogger.e("BdpWindowSizeController", "addWindowSizeChangeListener：view is null");
            return null;
        }
        BdpViewConfigStore bdpViewConfigStore = BdpViewConfigStore.INSTANCE;
        CopyOnWriteArraySet<BdpWindowSizeStore> windowSizeStores = bdpViewConfigStore.getWindowSizeStores(view);
        if (windowSizeStores == null) {
            windowSizeStores = new CopyOnWriteArraySet<>();
        }
        BdpWindowSizeStore bdpWindowSizeStore = new BdpWindowSizeStore(windowSizeConfig, listener);
        windowSizeStores.add(bdpWindowSizeStore);
        bdpViewConfigStore.saveWindowSizeStores(view, windowSizeStores);
        addViewLayoutChangeListener(view);
        addViewWindowSizeLiveData(view);
        if (z) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: com.tt.miniapp.window.controller.BdpWindowSizeController.addWindowSizeChangeListener.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Rect rect = new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                    BdpWindowSizeController.INSTANCE.updateViewSize(view, rect, rect, z);
                }
            });
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addWindowSizeChangeListener: cost time ");
        sb.append(SystemClock.uptimeMillis() - jUptimeMillis);
        sb.append(",listener=");
        sb.append(listener);
        BdpLogger.d("BdpWindowSizeController", StringBuilderCache.release(sb));
        return bdpWindowSizeStore;
    }

    public final void updateViewSize(View view, Rect rect, Rect rect2, boolean z) {
        float f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density;
        int iWidth = rect.width();
        int iHeight = rect.height();
        int i = 0;
        if (f > 0.0f && iWidth > 0 && iHeight > 0) {
            if (z) {
                i = 3;
            } else {
                if (iWidth != rect2.width()) {
                    i = 1;
                }
                if (iHeight != rect2.height()) {
                    i |= 2;
                }
            }
            BdpWindowSizeUpdate bdpWindowSizeUpdate = new BdpWindowSizeUpdate(i, new BdpAvailableWindowSize(iWidth, iHeight), new WeakReference(view));
            MutableLiveData<BdpWindowSizeUpdate> viewWindowSizeLiveData = BdpViewConfigStore.INSTANCE.getViewWindowSizeLiveData(view);
            if (viewWindowSizeLiveData != null) {
                viewWindowSizeLiveData.postValue(bdpWindowSizeUpdate);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateWindowSize: size error! density=");
        sb.append(f);
        sb.append(",width=");
        sb.append(iWidth);
        sb.append(",height=");
        sb.append(iHeight);
        BdpLogger.e("BdpWindowSizeController", StringBuilderCache.release(sb));
    }
}
