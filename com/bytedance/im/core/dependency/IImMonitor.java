package com.bytedance.im.core.dependency;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public interface IImMonitor {

    public static class EmptyIMMonitor implements IImMonitor {
        @Override // com.bytedance.im.core.dependency.IImMonitor
        public final void LIZ(Throwable th) {
        }

        @Override // com.bytedance.im.core.dependency.IImMonitor
        public final void LIZIZ(JSONObject jSONObject) {
        }

        @Override // com.bytedance.im.core.dependency.IImMonitor
        public final void LIZJ(String str, JSONObject jSONObject) {
        }

        @Override // com.bytedance.im.core.dependency.IImMonitor
        public final void LIZLLL(String str, String str2, Map map) {
        }

        @Override // com.bytedance.im.core.dependency.IImMonitor
        public final void LJ(String str, JSONObject jSONObject) {
        }

        @Override // com.bytedance.im.core.dependency.IImMonitor
        public final void LJFF(JSONObject jSONObject, String str, float f) {
        }

        @Override // com.bytedance.im.core.dependency.IImMonitor
        public final boolean LJI(float f, String str) {
            return false;
        }

        @Override // com.bytedance.im.core.dependency.IImMonitor
        public final void monitorTeaEvent(String str, JSONObject jSONObject) {
        }

        @Override // com.bytedance.im.core.dependency.IImMonitor
        public final boolean needDropEventBySampling(String str) {
            return false;
        }
    }

    void LIZ(Throwable th);

    void LIZIZ(JSONObject jSONObject);

    void LIZJ(String str, JSONObject jSONObject);

    void LIZLLL(String str, String str2, Map map);

    void LJ(String str, JSONObject jSONObject);

    void LJFF(JSONObject jSONObject, String str, float f);

    boolean LJI(float f, String str);

    void monitorTeaEvent(String str, JSONObject jSONObject);

    boolean needDropEventBySampling(String str);
}
