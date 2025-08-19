package com.bytedance.framwork.core.sdklib.apm6.header;

import android.os.Process;
import com.bytedance.framwork.core.sdklib.apm6.SDKContext;
import com.bytedance.framwork.core.sdklib.apm6.safety.Logger;
import com.bytedance.framwork.core.sdklib.util.JsonUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class HeaderManager {
    public static volatile HeaderManager sInstance;
    public ConcurrentHashMap<Long, ConcurrentHashMap<Long, JSONObject>> headers = new ConcurrentHashMap<>();
    public volatile boolean isAlreadyCleanUp = false;

    public static long getHeaderId() {
        return (System.currentTimeMillis() << 16) | Process.myPid();
    }

    private synchronized void cleanExpireFile() {
        if (this.isAlreadyCleanUp) {
            return;
        }
        this.isAlreadyCleanUp = true;
        HeaderStoreManager.getInstance().deleteExpireFile();
    }

    public static HeaderManager getInstance() {
        if (sInstance == null) {
            synchronized (HeaderManager.class) {
                if (sInstance == null) {
                    sInstance = new HeaderManager();
                }
            }
        }
        return sInstance;
    }

    private String getFileName(long j, long j2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(j);
        sb.append("_");
        sb.append(j2);
        return StringBuilderCache.release(sb);
    }

    public long init(long j, JSONObject jSONObject) {
        long headerId = getHeaderId();
        if (!this.headers.containsKey(Long.valueOf(j))) {
            this.headers.put(Long.valueOf(j), new ConcurrentHashMap<>());
        }
        this.headers.get(Long.valueOf(j)).put(Long.valueOf(headerId), jSONObject);
        String fileName = getFileName(j, headerId);
        if (SDKContext.isDebugMode()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("header init:");
            sb.append(j);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(fileName);
            sb.append(" ");
            sb.append(jSONObject);
            Logger.d("APM-SDK", StringBuilderCache.release(sb));
        }
        HeaderStoreManager.getInstance().saveHeader(fileName, JsonUtil.deepCopy(jSONObject));
        cleanExpireFile();
        return headerId;
    }

    public JSONObject getHeader(long j, long j2) {
        ConcurrentHashMap<Long, JSONObject> concurrentHashMap = this.headers.get(Long.valueOf(j));
        if (concurrentHashMap != null && concurrentHashMap.containsKey(Long.valueOf(j2))) {
            return concurrentHashMap.get(Long.valueOf(j2));
        }
        JSONObject header = HeaderStoreManager.getInstance().getHeader(getFileName(j, j2));
        if (SDKContext.isDebugMode()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("header init:");
            sb.append(j);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(j2);
            sb.append(" ");
            sb.append(getFileName(j, j2));
            Logger.d("APM-SDK", StringBuilderCache.release(sb));
        }
        if (!this.headers.containsKey(Long.valueOf(j))) {
            this.headers.put(Long.valueOf(j), new ConcurrentHashMap<>());
        }
        if (header != null) {
            this.headers.get(Long.valueOf(j)).put(Long.valueOf(j2), header);
        } else {
            header = SDKContext.getHeaderInfo(j);
            if (header == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("header==null ");
                sb2.append(j);
                Logger.e("APM-SDK", StringBuilderCache.release(sb2));
                return header;
            }
        }
        return header;
    }
}
