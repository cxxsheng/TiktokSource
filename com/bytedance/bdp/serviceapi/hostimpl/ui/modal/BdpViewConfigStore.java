package com.bytedance.bdp.serviceapi.hostimpl.ui.modal;

import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.R;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class BdpViewConfigStore {
    public static final BdpViewConfigStore INSTANCE = new BdpViewConfigStore();
    public static CopyOnWriteArraySet<BdpWindowSizeStore> windowSizeStores = new CopyOnWriteArraySet<>();

    public final View.OnLayoutChangeListener getViewSizeLayoutListener(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Object obj = getViewTags(view).get(Integer.valueOf(R.id.q8w));
        if (obj instanceof View.OnLayoutChangeListener) {
            return (View.OnLayoutChangeListener) obj;
        }
        return null;
    }

    public final MutableLiveData<BdpWindowSizeUpdate> getViewWindowSizeLiveData(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Object obj = getViewTags(view).get(Integer.valueOf(R.id.q8y));
        if (obj instanceof MutableLiveData) {
            return (MutableLiveData) obj;
        }
        return null;
    }

    public final CopyOnWriteArraySet<BdpWindowSizeStore> getWindowSizeStores(View view) {
        if (view == null) {
            return windowSizeStores;
        }
        Object obj = getViewTags(view).get(Integer.valueOf(R.id.q8v));
        if (obj instanceof CopyOnWriteArraySet) {
            return (CopyOnWriteArraySet) obj;
        }
        return null;
    }

    private final ConcurrentHashMap<Integer, Object> getViewTags(View view) {
        ConcurrentHashMap<Integer, Object> concurrentHashMap;
        Object tag = view.getTag(R.id.q8x);
        ConcurrentHashMap<Integer, Object> concurrentHashMap2 = null;
        if (tag instanceof ConcurrentHashMap) {
            concurrentHashMap = (ConcurrentHashMap) tag;
        } else {
            concurrentHashMap = null;
        }
        if (concurrentHashMap != null) {
            return concurrentHashMap;
        }
        synchronized (view) {
            Object tag2 = view.getTag(R.id.q8x);
            if (tag2 instanceof ConcurrentHashMap) {
                concurrentHashMap2 = (ConcurrentHashMap) tag2;
            }
            if (concurrentHashMap2 == null) {
                concurrentHashMap2 = new ConcurrentHashMap<>(2);
                view.setTag(R.id.q8x, concurrentHashMap2);
            }
        }
        return concurrentHashMap2;
    }

    public final void saveViewSizeLayoutListener(View view, View.OnLayoutChangeListener onLayoutChangeListener) {
        Intrinsics.checkNotNullParameter(view, "view");
        Integer numValueOf = Integer.valueOf(R.id.q8w);
        if (onLayoutChangeListener == null) {
            getViewTags(view).remove(numValueOf);
        } else {
            getViewTags(view).put(numValueOf, onLayoutChangeListener);
        }
    }

    public final void saveViewWindowSizeLiveData(View view, MutableLiveData<BdpWindowSizeUpdate> mutableLiveData) {
        Intrinsics.checkNotNullParameter(view, "view");
        Integer numValueOf = Integer.valueOf(R.id.q8y);
        if (mutableLiveData == null) {
            getViewTags(view).remove(numValueOf);
        } else {
            getViewTags(view).put(numValueOf, mutableLiveData);
        }
    }

    public final void saveWindowSizeStores(View view, CopyOnWriteArraySet<BdpWindowSizeStore> stores) {
        Intrinsics.checkNotNullParameter(stores, "stores");
        if (view == null) {
            windowSizeStores = stores;
        } else {
            getViewTags(view).put(Integer.valueOf(R.id.q8v), stores);
        }
    }
}
