package com.bytedance.ttnet.priority;

import X.C1894730zIS;
import X.C1A54;
import android.text.TextUtils;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.ttnet.IHttpCallThrottleControl;
import com.bytedance.ttnet.config.TTHttpCallThrottleControl;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class TTHttpCallPriorityControl implements IHttpCallThrottleControl {
    public static volatile TTHttpCallPriorityControl LJ;
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public final Map<String, C1A54> LIZIZ = new ConcurrentHashMap();
    public C1A54 LIZJ = new C1894730zIS();
    public final ReadWriteLock LIZLLL = new ReentrantReadWriteLock();

    /* loaded from: classes41.dex */
    public enum ModeType {
        DEFAULT(0),
        NORMAL_DELAY(1),
        RUNTIME_DELAY(2),
        PRIORITY(3),
        NOT_REACHED(4);

        public final int value;

        public int getValue() {
            return this.value;
        }

        public static ModeType fromValue(int i) {
            for (ModeType modeType : values()) {
                if (modeType.getValue() == i) {
                    return modeType;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid value: ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }

        ModeType(int i) {
            this.value = i;
        }
    }

    public static TTHttpCallPriorityControl LIZ() {
        if (LJ == null) {
            synchronized (TTHttpCallThrottleControl.class) {
                if (LJ == null) {
                    LJ = new TTHttpCallPriorityControl();
                }
            }
        }
        return LJ;
    }

    public final void LJ() {
        C1A54 c1894730zIS = (C1A54) ((ConcurrentHashMap) this.LIZIZ).get("");
        ((ReentrantReadWriteLock) this.LIZLLL).writeLock().lock();
        try {
            this.LIZJ.LIZJ();
            if (c1894730zIS == null) {
                c1894730zIS = new C1894730zIS();
            }
            this.LIZJ = c1894730zIS;
            c1894730zIS.LIZIZ();
            Logger.debug();
        } finally {
            ((ReentrantReadWriteLock) this.LIZLLL).writeLock().unlock();
        }
    }

    @Override // com.bytedance.retrofit2.ttnet.IHttpCallThrottleControl
    public final void notifyRequestCompleted(Request request) {
        if (this.LIZ.get() && request != null) {
            this.LIZJ.notifyRequestCompleted(request);
        }
    }

    @Override // com.bytedance.retrofit2.ttnet.IHttpCallThrottleControl
    public final Request setOriginalRequestProperties(Request request) {
        if (this.LIZ.get() && request != null) {
            return this.LIZJ.setOriginalRequestProperties(request);
        }
        return request;
    }

    @Override // com.bytedance.retrofit2.ttnet.IHttpCallThrottleControl
    public final void maybeDropRequestOrBlockingDelay(Request request) {
        Logger.debug();
        if ((this.LIZ.get() || this.LIZJ.LIZLLL() == ModeType.DEFAULT) && request != null && !TextUtils.isEmpty(request.getPath())) {
            this.LIZJ.maybeDropRequestOrBlockingDelay(request);
        }
    }

    public static Integer LIZIZ(String str, Map map) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (String str2 : map.keySet()) {
            if (str.startsWith(str2)) {
                return (Integer) map.get(str2);
            }
        }
        return null;
    }

    public static Set LIZJ(String str, JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray(str)) == null) {
            return copyOnWriteArraySet;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            String strOptString = jSONArrayOptJSONArray.optString(i);
            if (!TextUtils.isEmpty(strOptString)) {
                copyOnWriteArraySet.add(strOptString);
            }
        }
        return copyOnWriteArraySet;
    }

    public static boolean LIZLLL(String str, Set set) {
        if (TextUtils.isEmpty(str) || set == null) {
            return false;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (str.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.retrofit2.ttnet.IHttpCallThrottleControl
    public final boolean maybeDropRequestOrAsyncDelay(Request request, Executor executor, Runnable runnable) {
        Logger.debug();
        if ((!this.LIZ.get() && this.LIZJ.LIZLLL() != ModeType.DEFAULT) || request == null || TextUtils.isEmpty(request.getPath())) {
            return false;
        }
        return this.LIZJ.maybeDropRequestOrAsyncDelay(request, executor, runnable);
    }
}
