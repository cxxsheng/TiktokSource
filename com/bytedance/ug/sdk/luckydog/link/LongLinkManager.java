package com.bytedance.ug.sdk.luckydog.link;

import X.C204999153i;
import X.C205000153j;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes37.dex */
public class LongLinkManager extends EmptyLifecycleCallback {
    public String a;
    public String b;
    public boolean c;
    public final HashMap<Activity, C204999153i> d = new HashMap<>();

    public static LongLinkManager getInstance() {
        return C205000153j.LIZ;
    }

    public String getLongLinkUrl() {
        return this.a;
    }

    public String getShortLinkUrl() {
        return this.b;
    }

    public LongLinkManager() {
        LifecycleSDK.registerAppLifecycleCallback(this);
        this.a = SharePrefHelper.getInstance().getPref("long_link_url", "wss://activity-frontier.awemeughun.com/webcast/im/push/ug_2025_mango/");
        this.b = SharePrefHelper.getInstance().getPref("short_link_url", "https://polaris.zijieapi.com/webcast/im/fetch/ug_2025_mango/");
        this.c = SharePrefHelper.getInstance().getPref("is_anchor", Boolean.FALSE);
    }

    public String getLongLinkInfo() {
        boolean z;
        StringBuilder sb = new StringBuilder("当前连接");
        sb.append(this.d.size());
        sb.append("条: \n");
        for (Map.Entry<Activity, C204999153i> entry : this.d.entrySet()) {
            if (entry != null) {
                if (entry.getValue() != null) {
                    C204999153i value = entry.getValue();
                    sb.append(value.f);
                    sb.append(": ");
                    if (value.a != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                }
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback
    public final void onActivityDestroyed(Activity activity) {
        LuckyDogLogger.i("long_link_LongLinkManager", "onActivityDestroyed() called; 兜底保证断开，是否需要 ");
        if (activity == null) {
            LuckyDogLogger.i("long_link_LongLinkManager", "onActivityDestroyed() activity为空，return");
            return;
        }
        C204999153i c204999153i = this.d.get(activity);
        if (c204999153i != null) {
            String name = activity.getClass().getName();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onActivityDestroyed() called; 页面销毁，断开和移除; activityName = ");
            sb.append(name);
            sb.append("; size = ");
            sb.append(this.d.size());
            LuckyDogLogger.i("long_link_LongLinkManager", StringBuilderCache.release(sb));
            c204999153i.LIZJ();
        }
        this.d.remove(activity);
    }

    public synchronized boolean tryStopConnect(Activity activity) {
        LuckyDogLogger.i("long_link_LongLinkManager", "tryStopConnect() called;");
        if (activity == null) {
            LuckyDogLogger.i("long_link_LongLinkManager", "tryStopConnect() 参数错误，return");
            return false;
        }
        C204999153i c204999153i = this.d.get(activity);
        String name = activity.getClass().getName();
        if (c204999153i != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryStopConnect() 存在进行断开链接; activityName = ");
            sb.append(name);
            sb.append("; size = ");
            sb.append(this.d.size());
            LuckyDogLogger.i("long_link_LongLinkManager", StringBuilderCache.release(sb));
            c204999153i.LIZJ();
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tryStopConnect() 当前没有连接; activityName = ");
            sb2.append(name);
            sb2.append("; size = ");
            sb2.append(this.d.size());
            LuckyDogLogger.i("long_link_LongLinkManager", StringBuilderCache.release(sb2));
        }
        this.d.remove(activity);
        return true;
    }

    public synchronized boolean tryStartConnect(Activity activity, long j, String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryStartConnect() called; roomId = ");
        sb.append(j);
        LuckyDogLogger.i("long_link_LongLinkManager", StringBuilderCache.release(sb));
        if (activity != null && j >= 0) {
            String name = activity.getClass().getName();
            C204999153i c204999153i = this.d.get(activity);
            if (c204999153i != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("tryStartConnect() 当前activity已经包含连接器，直接取出进行连接; activityName = ");
                sb2.append(name);
                sb2.append("; size = ");
                sb2.append(this.d.size());
                LuckyDogLogger.i("long_link_LongLinkManager", StringBuilderCache.release(sb2));
                c204999153i.LIZIZ(activity, j, this.a, this.b);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("tryStartConnect() 当前activity还没有连接，新建连接; activityName");
                sb3.append(name);
                sb3.append("; size = ");
                sb3.append(this.d.size());
                LuckyDogLogger.i("long_link_LongLinkManager", StringBuilderCache.release(sb3));
                C204999153i c204999153i2 = new C204999153i();
                c204999153i2.LIZIZ(activity, j, str, str2);
                this.d.put(activity, c204999153i2);
            }
            return true;
        }
        LuckyDogLogger.i("long_link_LongLinkManager", "tryStartConnect() 参数异常 return");
        return false;
    }
}
