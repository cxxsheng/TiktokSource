package com.bytedance.router;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.bytedance.router.interceptor.IInterceptorProvider;
import com.bytedance.router.interceptor.RewriteManager;
import com.bytedance.router.mapping.SmartRouterInterceptor;
import com.bytedance.router.util.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes44.dex */
public class InterceptManager {
    public static RewriteManager mRewriteManager;
    public IInterceptorProvider interceptorProvider;
    public volatile boolean mInterceptorProviderIsInited;
    public SmartRouterInterceptor mSmartRouterInterceptor;
    public AtomicBoolean mIsInited = new AtomicBoolean(false);
    public LinkedList<IInterceptor> mInterceptors = new LinkedList<>();
    public Map<String, IInterceptor> mAssignInterceptors = new HashMap();
    public LinkedList<IInterceptor> mSafeInterceptors = new LinkedList<>();

    public RewriteManager getRewriteManager() {
        return mRewriteManager;
    }

    public InterceptManager() {
        if (mRewriteManager == null) {
            mRewriteManager = new RewriteManager();
        }
        this.mSmartRouterInterceptor = new SmartRouterInterceptor();
    }

    public void initInterceptors() {
        if (this.mIsInited.get()) {
            return;
        }
        synchronized (this) {
            if (!this.mIsInited.get()) {
                if (!RouteManager.getInstance().getExpConfig().enableInterceptorArchOpt) {
                    this.mInterceptors.add(mRewriteManager);
                }
                ArrayList arrayList = new ArrayList();
                this.mSmartRouterInterceptor.initInterceptors(arrayList);
                this.mInterceptors.addAll(arrayList);
                HashMap map = new HashMap();
                this.mSmartRouterInterceptor.initAssignInterceptors(map);
                this.mAssignInterceptors.putAll(map);
                ArrayList arrayList2 = new ArrayList();
                this.mSmartRouterInterceptor.initSafeInterceptors(arrayList2);
                this.mSafeInterceptors.addAll(arrayList2);
            }
            this.mIsInited.set(true);
        }
    }

    public void addInterceptorProvider(IInterceptorProvider iInterceptorProvider) {
        if (iInterceptorProvider == null) {
            return;
        }
        this.interceptorProvider = iInterceptorProvider;
    }

    public void addAssignInterceptors(Map<String, IInterceptor> map) {
        if (map == null) {
            return;
        }
        synchronized (this) {
            this.mAssignInterceptors.putAll(map);
        }
    }

    public void addInterceptor(IInterceptor iInterceptor) {
        if (iInterceptor == null) {
            return;
        }
        synchronized (this) {
            this.mInterceptors.add(iInterceptor);
        }
    }

    public void addInterceptors(LinkedList<IInterceptor> linkedList) {
        if (linkedList == null) {
            return;
        }
        synchronized (this) {
            this.mInterceptors.addAll(linkedList);
        }
    }

    public void addSafeInterceptor(IInterceptor iInterceptor) {
        if (iInterceptor == null) {
            return;
        }
        synchronized (this) {
            this.mSafeInterceptors.add(iInterceptor);
        }
    }

    public void addSafeInterceptors(LinkedList<IInterceptor> linkedList) {
        if (linkedList == null) {
            return;
        }
        synchronized (this) {
            this.mSafeInterceptors.addAll(linkedList);
        }
    }

    public void removeInterceptor(IInterceptor iInterceptor) {
        if (iInterceptor == null) {
            return;
        }
        synchronized (this) {
            this.mInterceptors.remove(iInterceptor);
        }
    }

    public void removeSafeInterceptor(IInterceptor iInterceptor) {
        if (iInterceptor == null) {
            return;
        }
        synchronized (this) {
            this.mSafeInterceptors.remove(iInterceptor);
        }
    }

    public void removeAssignInterceptor(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this) {
            this.mAssignInterceptors.remove(str);
        }
    }

    public void addAssignInterceptor(String str, IInterceptor iInterceptor) {
        if (!TextUtils.isEmpty(str) && iInterceptor != null) {
            synchronized (this) {
                this.mAssignInterceptors.put(str, iInterceptor);
            }
        }
    }

    public String processSafeInterceptor(Context context, RouteIntent routeIntent) {
        String url;
        HashMap map = new HashMap();
        map.put("context", context);
        if (routeIntent == null) {
            url = "";
        } else {
            url = routeIntent.getUrl();
        }
        map.put("routeIntent.uri", url);
        Logger.i("processSafeInterceptor() called", map);
        if (routeIntent == null) {
            Logger.i("processSafeInterceptor() return by routeIntent == null");
            return null;
        }
        synchronized (this) {
            Iterator<IInterceptor> it = this.mSafeInterceptors.iterator();
            while (it.hasNext()) {
                IInterceptor next = it.next();
                if (next.matchInterceptRules(routeIntent)) {
                    map.put("interceptor", next.getName());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("processSafeInterceptor() matchInterceptRules by ");
                    sb.append(next.getName());
                    Logger.i(StringBuilderCache.release(sb), map);
                    if (next.onInterceptRoute(context, routeIntent)) {
                        Logger.i("processSafeInterceptor() return by interceptor.onInterceptRoute", map);
                        return next.getName();
                    }
                }
            }
            return null;
        }
    }

    public String processRouteIntent(Context context, RouteIntent routeIntent) {
        String url;
        if (routeIntent == null) {
            url = "";
        } else {
            url = routeIntent.getUrl();
        }
        HashMap map = new HashMap();
        map.put("context", context);
        map.put("routeIntent.uri", url);
        Logger.i("processRouteIntent() called", map);
        if (routeIntent == null) {
            Logger.i("processRouteIntent() return by routeIntent == null");
            return null;
        }
        synchronized (this) {
            if (!this.mInterceptorProviderIsInited) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("processRouteIntent() call with mInterceptorProviderIsInited = [");
                sb.append(this.mInterceptorProviderIsInited);
                sb.append("]");
                Logger.i(StringBuilderCache.release(sb));
                IInterceptorProvider iInterceptorProvider = this.interceptorProvider;
                if (iInterceptorProvider != null) {
                    this.mInterceptors.addAll(iInterceptorProvider.getInterceptors());
                }
                this.mInterceptorProviderIsInited = true;
            }
            Iterator<IInterceptor> it = this.mInterceptors.iterator();
            while (it.hasNext()) {
                IInterceptor next = it.next();
                if (next.matchInterceptRules(routeIntent)) {
                    map.put("interceptor", next.getName());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("processRouteIntent() matchInterceptRules by ");
                    sb2.append(next.getName());
                    Logger.i(StringBuilderCache.release(sb2), map);
                    if (next.onInterceptRoute(context, routeIntent)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("processRouteIntent() return by ");
                        sb3.append(next.getName());
                        Logger.i(StringBuilderCache.release(sb3), map);
                        return next.getName();
                    }
                }
            }
            return null;
        }
    }

    public boolean whetherIntercept(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        synchronized (this) {
            if (!this.mInterceptorProviderIsInited) {
                IInterceptorProvider iInterceptorProvider = this.interceptorProvider;
                if (iInterceptorProvider != null) {
                    this.mInterceptors.addAll(iInterceptorProvider.getInterceptors());
                }
                this.mInterceptorProviderIsInited = true;
            }
            RouteIntent.Builder builder = new RouteIntent.Builder(str);
            builder.withSafeMode(z);
            RouteIntent routeIntentBuild = builder.build();
            if (z) {
                Iterator<IInterceptor> it = this.mSafeInterceptors.iterator();
                while (it.hasNext()) {
                    if (it.next().matchInterceptRules(routeIntentBuild)) {
                        return true;
                    }
                }
            } else {
                if (RouteManager.getInstance().getExpConfig().enableInterceptorArchOpt && (InterceptorArchOptHelper.whetherInterceptByCommon(routeIntentBuild) || InterceptorArchOptHelper.whetherInterceptByCommonListen(routeIntentBuild) || InterceptorArchOptHelper.whetherInterceptByBizInterceptor(routeIntentBuild))) {
                    return true;
                }
                Iterator<IInterceptor> it2 = this.mInterceptors.iterator();
                while (it2.hasNext()) {
                    if (it2.next().matchInterceptRules(routeIntentBuild)) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public String processAssignInterceptor(Context context, List<String> list, RouteIntent routeIntent) {
        if (routeIntent == null) {
            Logger.i("processAssignInterceptor() returned: with null == routeIntent");
            return null;
        }
        synchronized (this) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                IInterceptor iInterceptor = this.mAssignInterceptors.get(it.next());
                if (iInterceptor != null && iInterceptor.onInterceptRoute(context, routeIntent)) {
                    HashMap map = new HashMap();
                    map.put("interceptor", iInterceptor.getName());
                    Logger.i("processAssignInterceptor() returned with iInterceptor.onInterceptRoute", map);
                    return iInterceptor.getName();
                }
            }
            return null;
        }
    }
}
