package com.bytedance.ies.sdk.widgets;

import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.ies.sdk.widgets.api.WidgetService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes34.dex */
public class DataCenter extends ViewModel {
    public Handler handler;
    public boolean isCleared;
    public LifecycleOwner lifecycleOwner;
    public Thread mainThread;
    public Map<String, Object> dataStore = new HashMap();
    public Map<String, NextLiveData<KVData>> liveDataMap = new HashMap();

    public boolean isCleared() {
        return this.isCleared;
    }

    private boolean notMainThread() {
        if (this.mainThread == null) {
            this.mainThread = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        }
        if (ThreadMethodProxy.currentThread() != this.mainThread) {
            return true;
        }
        return false;
    }

    public DataCenter() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DataCenter_<init>_handler");
        this.handler = transmitHandler;
        this.isCleared = false;
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        String string;
        WidgetService widgetService = WidgetService.getInstance();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCleared lifecycleOwner:");
        LifecycleOwner lifecycleOwner = this.lifecycleOwner;
        if (lifecycleOwner == null) {
            string = "";
        } else {
            string = lifecycleOwner.toString();
        }
        sb.append(string);
        sb.append(" DataCenter:");
        sb.append(hashCode());
        widgetService.aLogI("【widget】", StringBuilderCache.release(sb));
        this.isCleared = true;
        this.dataStore.clear();
        this.liveDataMap.clear();
        this.lifecycleOwner = null;
        QmiHandler.removeCallbacksAndMessages2(this.handler, null);
    }

    public boolean has(String str) {
        return this.dataStore.containsKey(str);
    }

    public <T> T get(String str) {
        T t2 = (T) this.dataStore.get(str);
        if (t2 != null) {
            return t2;
        }
        return null;
    }

    public DataCenter removeObserver(Observer<KVData> observer) {
        if (observer == null) {
            return this;
        }
        Iterator<NextLiveData<KVData>> it = this.liveDataMap.values().iterator();
        while (it.hasNext()) {
            it.next().removeObserver(observer);
        }
        return this;
    }

    private NextLiveData<KVData> getLiveData(String str) {
        NextLiveData<KVData> nextLiveData = this.liveDataMap.get(str);
        if (nextLiveData == null) {
            nextLiveData = new NextLiveData<>();
            if (this.dataStore.containsKey(str)) {
                nextLiveData.setValue(new KVData(str, this.dataStore.get(str)));
            }
            this.liveDataMap.put(str, nextLiveData);
        }
        return nextLiveData;
    }

    /* renamed from: put, reason: merged with bridge method [inline-methods] */
    public DataCenter lambda$put$0(final Bundle bundle) {
        if (notMainThread()) {
            this.handler.post(new Runnable() { // from class: X.072b
                @Override // java.lang.Runnable
                public final void run() {
                    this.lambda$put$0(bundle);
                }
            });
            return this;
        }
        if (bundle == null) {
            return this;
        }
        for (String str : bundle.keySet()) {
            if (str != null) {
                lambda$put$1(str, bundle.get(str));
            }
        }
        return this;
    }

    public DataCenter observe(String str, Observer<KVData> observer) {
        observe(str, observer, false);
        return this;
    }

    public DataCenter observeForever(String str, Observer<KVData> observer) {
        observeForever(str, observer, false);
        return this;
    }

    public static DataCenter create(ViewModelProvider viewModelProvider, LifecycleOwner lifecycleOwner) {
        DataCenter dataCenter = (DataCenter) viewModelProvider.get(DataCenter.class);
        dataCenter.lifecycleOwner = lifecycleOwner;
        return dataCenter;
    }

    public <T> T get(String str, T t2) {
        if (!this.dataStore.containsKey(str)) {
            return t2;
        }
        return (T) get(this.dataStore.get(str), t2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T get(Object obj, T t2) {
        if (obj == 0) {
            return null;
        }
        if (t2 != null && ((!(obj instanceof Number) || !(t2 instanceof Number)) && !t2.getClass().isAssignableFrom(obj.getClass()))) {
            return t2;
        }
        return obj;
    }

    /* renamed from: put, reason: merged with bridge method [inline-methods] */
    public DataCenter lambda$put$1(final String str, final Object obj) {
        if (notMainThread()) {
            this.handler.post(new Runnable() { // from class: X.072c
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$put$1(str, obj);
                }
            });
            return this;
        }
        this.dataStore.put(str, obj);
        NextLiveData<KVData> nextLiveData = this.liveDataMap.get(str);
        if (nextLiveData != null) {
            nextLiveData.setValue(new KVData(str, obj));
        }
        return this;
    }

    public DataCenter removeObserver(String str, Observer<KVData> observer) {
        NextLiveData<KVData> nextLiveData;
        if (!TextUtils.isEmpty(str) && observer != null && (nextLiveData = this.liveDataMap.get(str)) != null) {
            nextLiveData.removeObserver(observer);
        }
        return this;
    }

    public DataCenter observeForever(String str, Observer<KVData> observer, boolean z) {
        if (!TextUtils.isEmpty(str) && observer != null) {
            getLiveData(str).observeForever(observer, z);
        }
        return this;
    }

    public DataCenter observe(String str, Observer<KVData> observer, boolean z) {
        if (!TextUtils.isEmpty(str) && observer != null) {
            NextLiveData<KVData> liveData = getLiveData(str);
            LifecycleOwner lifecycleOwner = this.lifecycleOwner;
            if (lifecycleOwner != null) {
                liveData.observe(lifecycleOwner, observer, z);
            }
        }
        return this;
    }
}
