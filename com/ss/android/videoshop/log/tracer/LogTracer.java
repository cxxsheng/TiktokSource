package com.ss.android.videoshop.log.tracer;

import X.C2330251G3g;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.videoshop.entity.PlayEntity;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes47.dex */
public final class LogTracer {
    public static final /* synthetic */ LogTracer[] $VALUES;
    public static final LogTracer INS;
    public Map<PlayEntity, LinkedList<C2330251G3g>> traceMap = new HashMap();
    public int maxTraceCount = 100;

    static {
        LogTracer logTracer = new LogTracer();
        INS = logTracer;
        $VALUES = new LogTracer[]{logTracer};
    }

    public static LogTracer[] values() {
        return (LogTracer[]) $VALUES.clone();
    }

    public void setMaxTraceCount(int i) {
        this.maxTraceCount = i;
    }

    public static LogTracer valueOf(String str) {
        return (LogTracer) Enum.valueOf(LogTracer.class, str);
    }

    public List<C2330251G3g> removeTraceList(PlayEntity playEntity) {
        LinkedList<C2330251G3g> linkedListRemove = this.traceMap.remove(playEntity);
        if (linkedListRemove != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeTraceList title:");
            sb.append(playEntity.getTitle());
            sb.append(" map.size:");
            sb.append(this.traceMap.size());
            StringBuilderCache.release(sb);
        }
        return linkedListRemove;
    }

    public JSONObject getTracesJson(PlayEntity playEntity) throws JSONException {
        Pair pair;
        JSONObject jSONObject = new JSONObject();
        if (playEntity != null) {
            if (playEntity.getVideoModel() != null) {
                pair = new Pair("video_model", playEntity.getVideoId());
            } else if (!TextUtils.isEmpty(playEntity.getLocalUrl())) {
                pair = new Pair("local_url", playEntity.getLocalUrl());
            } else if (!TextUtils.isEmpty(playEntity.getVideoUrl())) {
                pair = new Pair("video_url", playEntity.getVideoUrl());
            } else {
                playEntity.getLocalVideoSource();
                pair = new Pair("vid", playEntity.getVideoId());
            }
        } else {
            pair = null;
        }
        if (pair != null) {
            try {
                jSONObject.put((String) pair.first, pair.second);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.videoshop.log.tracer.LogTracer", "getTracesJson", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        List<C2330251G3g> listRemoveTraceList = removeTraceList(playEntity);
        if (listRemoveTraceList == null || listRemoveTraceList.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            for (C2330251G3g c2330251G3g : listRemoveTraceList) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("pathId", c2330251G3g.LIZ);
                jSONObject2.put("id", c2330251G3g.LIZIZ);
                jSONObject2.put("timestamp", c2330251G3g.LIZJ);
                jSONObject2.put("level", c2330251G3g.LIZLLL);
                jSONObject2.put("errCode", 0);
                Map<String, String> map = c2330251G3g.LJ;
                if (map != null) {
                    HashMap map2 = (HashMap) map;
                    if (!map2.isEmpty()) {
                        JSONArray jSONArray2 = new JSONArray();
                        for (Map.Entry entry : map2.entrySet()) {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put((String) entry.getKey(), entry.getValue());
                            jSONArray2.put(jSONObject3);
                        }
                        jSONObject2.put("data", jSONArray2);
                    }
                }
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("traces", jSONArray);
            return jSONObject;
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.videoshop.log.tracer.LogTracer", "getTracesJson", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return jSONObject;
        }
    }

    public void addTrace(PlayEntity playEntity, C2330251G3g c2330251G3g) {
        if (playEntity != null && c2330251G3g != null) {
            LinkedList<C2330251G3g> linkedList = this.traceMap.get(playEntity);
            if (linkedList == null) {
                LinkedList<C2330251G3g> linkedList2 = new LinkedList<>();
                this.traceMap.put(playEntity, linkedList2);
                linkedList2.add(c2330251G3g);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addTrace title:");
                sb.append(playEntity.getTitle());
                sb.append(" trace:");
                sb.append(c2330251G3g.LIZIZ);
                sb.append(" map.size:");
                sb.append(this.traceMap.size());
                StringBuilderCache.release(sb);
                return;
            }
            if (this.maxTraceCount < linkedList.size()) {
                linkedList.removeFirst();
                linkedList.add(c2330251G3g);
            } else {
                linkedList.add(c2330251G3g);
            }
        }
    }
}
