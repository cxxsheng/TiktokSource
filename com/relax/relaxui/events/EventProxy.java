package com.relax.relaxui.events;

import X.C0QNK;
import X.InterfaceC2292221Eh7;
import android.text.TextUtils;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.event.LynxCustomEvent;
import com.lynx.tasm.event.LynxTouchEvent;
import com.relax.relaxui.value.JavaOnlyMap;
import com.relax.util.LynxUIParamAdapter;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;

/* loaded from: classes46.dex */
public class EventProxy implements InterfaceC2292221Eh7 {
    public long LIZ;
    public final HashSet<Integer> LIZIZ = new HashSet<>();
    public final HashSet<Integer> LIZJ = new HashSet<>();

    private native long nativeCreate(long j);

    private native void nativeDestroy(long j);

    private native void nativeSendCustomEvent(long j, String str, int i, JavaOnlyMap javaOnlyMap);

    private native void nativeSendGlobalEvent(long j, String str, Object obj);

    private native void nativeSendTouchEvent(long j, String str, int i, float f, float f2, float f3, float f4, float f5, float f6, long j2);

    public final void LIZ() {
        nativeDestroy(this.LIZ);
        this.LIZ = 0L;
    }

    public EventProxy(long j) {
        this.LIZ = nativeCreate(j);
    }

    public final void LIZLLL(LynxTouchEvent lynxTouchEvent) {
        if (this.LIZ == 0) {
            LLog.e("RelaxEventProxy", "sendTouchEvent failed since mNativePtr is null");
            return;
        }
        LynxTouchEvent.Point clientPoint = lynxTouchEvent.getClientPoint();
        LynxTouchEvent.Point pagePoint = lynxTouchEvent.getPagePoint();
        LynxTouchEvent.Point viewPoint = lynxTouchEvent.getViewPoint();
        nativeSendTouchEvent(this.LIZ, lynxTouchEvent.getName(), lynxTouchEvent.getTag(), clientPoint.getX(), clientPoint.getY(), pagePoint.getX(), pagePoint.getY(), viewPoint.getX(), viewPoint.getY(), lynxTouchEvent.getTimestamp());
    }

    public final void LIZIZ(LynxCustomEvent lynxCustomEvent) {
        Object obj;
        if (this.LIZ == 0) {
            LLog.e("RelaxEventProxy", "SendCustomEvent failed since mNativePtr is null");
            return;
        }
        String name = lynxCustomEvent.getName();
        String name2 = lynxCustomEvent.getName();
        if (!TextUtils.isEmpty(name2)) {
            if (name2.equals("input")) {
                LynxUIParamAdapter.LIZ(lynxCustomEvent, "cursorBegin", "cursor", true);
            } else if (LynxUIParamAdapter.LIZ.contains(name2)) {
                LynxUIParamAdapter.LIZ(lynxCustomEvent, "exposure-id", "exposureID", true);
                LynxUIParamAdapter.LIZ(lynxCustomEvent, "exposure-scene", "exposureScene", true);
                lynxCustomEvent.eventParams().put("sign", Integer.valueOf(lynxCustomEvent.getTag()));
            } else if (LynxUIParamAdapter.LIZJ.contains(name2)) {
                Map<String, Object> mapEventParams = lynxCustomEvent.eventParams();
                Map<String, Object> mapEventParams2 = lynxCustomEvent.eventParams();
                Object obj2 = "";
                if (mapEventParams2 == null || !mapEventParams2.containsKey("animation_type")) {
                    obj = "";
                } else {
                    obj = mapEventParams2.get("animation_type");
                }
                mapEventParams.put("animationType", obj);
                Map<String, Object> mapEventParams3 = lynxCustomEvent.eventParams();
                Map<String, Object> mapEventParams4 = lynxCustomEvent.eventParams();
                if (mapEventParams4 != null && mapEventParams4.containsKey("animation_name")) {
                    obj2 = mapEventParams4.get("animation_name");
                }
                mapEventParams3.put("animationName", obj2);
            } else if (LynxUIParamAdapter.LIZLLL.contains(name2)) {
                if ("fps".equals(lynxCustomEvent.getName())) {
                    LynxUIParamAdapter.LIZ(lynxCustomEvent, "max_drop_rate", "maxDropRate", true);
                }
            } else if ("error".equals(lynxCustomEvent.getName())) {
                LynxUIParamAdapter.LIZ(lynxCustomEvent, "error_code", "code", true);
                LynxUIParamAdapter.LIZ(lynxCustomEvent, BgAudioManagerClient.API_CALLBACK_ERRMSG, "data", true);
                if (!lynxCustomEvent.eventParams().containsKey("data")) {
                    LynxUIParamAdapter.LIZ(lynxCustomEvent, "msg", "data", false);
                }
            }
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        C0QNK.LIZIZ(javaOnlyMap, lynxCustomEvent.eventParams());
        long j = this.LIZ;
        if ("firstframe".equals(name)) {
            name = "firstFrame";
        }
        nativeSendCustomEvent(j, name, lynxCustomEvent.getTag(), javaOnlyMap);
    }

    public final void LIZJ(String str, JavaOnlyArray javaOnlyArray) {
        JavaOnlyMap javaOnlyMap;
        if (this.LIZ == 0) {
            LLog.e("RelaxEventProxy", "SendCustomEvent failed since mNativePtr is null");
            return;
        }
        if (javaOnlyArray != null && javaOnlyArray.size() > 0) {
            if (!TextUtils.isEmpty(str)) {
                javaOnlyMap = new JavaOnlyMap();
                if (LynxUIParamAdapter.LIZ.contains(str)) {
                    if ((javaOnlyArray.get(0) instanceof JavaOnlyArray) && (((ArrayList) javaOnlyArray.get(0)).get(0) instanceof com.lynx.react.bridge.JavaOnlyMap)) {
                        com.lynx.react.bridge.JavaOnlyMap javaOnlyMap2 = (com.lynx.react.bridge.JavaOnlyMap) ((ArrayList) javaOnlyArray.get(0)).get(0);
                        JavaOnlyMap javaOnlyMap3 = new JavaOnlyMap();
                        javaOnlyMap3.putAll(javaOnlyMap2);
                        javaOnlyMap3.put("exposureID", javaOnlyMap3.get("exposure-id"));
                        javaOnlyMap3.put("exposureScene", javaOnlyMap3.get("exposure-scene"));
                        if (!javaOnlyMap3.containsKey("sign")) {
                            javaOnlyMap3.put("sign", -1);
                        } else {
                            Object obj = javaOnlyMap3.get("sign");
                            if (obj instanceof String) {
                                try {
                                    javaOnlyMap3.put("sign", Integer.valueOf(Integer.parseInt((String) obj)));
                                } catch (NumberFormatException unused) {
                                    javaOnlyMap3.put("sign", -1);
                                }
                            }
                        }
                        javaOnlyMap.put("type", str);
                        javaOnlyMap.put("timestamp", Long.valueOf(System.currentTimeMillis()));
                        javaOnlyMap.put("target", 0);
                        javaOnlyMap.put("currentTarget", 0);
                        javaOnlyMap.put("detail", javaOnlyMap3);
                    }
                } else {
                    javaOnlyMap.put("type", str);
                    javaOnlyMap.put("timestamp", Long.valueOf(System.currentTimeMillis()));
                    javaOnlyMap.put("target", 0);
                    javaOnlyMap.put("currentTarget", 0);
                    javaOnlyMap.put("detail", javaOnlyArray);
                }
            } else {
                javaOnlyMap = null;
            }
            nativeSendGlobalEvent(this.LIZ, str, javaOnlyMap);
        }
    }
}
