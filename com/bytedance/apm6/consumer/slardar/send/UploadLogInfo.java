package com.bytedance.apm6.consumer.slardar.send;

import X.C1283360jON;
import X.C1284320jPv;
import X.C1284350jPy;
import X.C399801aD;
import X.InterfaceC1284330jPw;
import X.InterfaceC1284400jQ3;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm6.consumer.slardar.Constants;
import com.bytedance.apm6.consumer.slardar.header.HeaderInfo;
import com.bytedance.apm6.consumer.slardar.header.HeaderManager;
import com.bytedance.apm6.consumer.slardar.header.HeaderUtils;
import com.bytedance.apm6.foundation.context.ApmContext;
import com.bytedance.apm6.util.ListUtils;
import com.bytedance.apm6.util.Tools;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.slardar.config.IConfigManager;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public interface UploadLogInfo {
    String getName();

    String getReportPath();

    List<String> getUrls();

    byte[] serialize(HashMap<Long, JSONArray> map);

    public static class DoubleSendLogInfo implements UploadLogInfo {
        @Override // com.bytedance.apm6.consumer.slardar.send.UploadLogInfo
        public String getName() {
            return "double_send";
        }

        @Override // com.bytedance.apm6.consumer.slardar.send.UploadLogInfo
        public String getReportPath() {
            return "double_send";
        }

        @Override // com.bytedance.apm6.consumer.slardar.send.UploadLogInfo
        public List<String> getUrls() {
            return LogReportController.getInstance().getDoubleSendUrlList();
        }

        @Override // com.bytedance.apm6.consumer.slardar.send.UploadLogInfo
        public byte[] serialize(HashMap<Long, JSONArray> map) throws JSONException {
            try {
                JSONArray jSONArray = new JSONArray();
                for (Long l : map.keySet()) {
                    HeaderInfo headerInfo = HeaderManager.getInstance().getHeaderInfo(String.valueOf(l));
                    if (headerInfo == null) {
                        if (C1284350jPy.LIZ()) {
                            String str = Constants.TAG;
                            String str2 = "HeaderInfo null for key " + l;
                            InterfaceC1284330jPw interfaceC1284330jPw = C1284320jPv.LIZ;
                            if (interfaceC1284330jPw != null) {
                                interfaceC1284330jPw.w(str, str2);
                            }
                        }
                    } else {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("data", map.get(l));
                        jSONObject.put("header", HeaderUtils.serialize(headerInfo));
                        jSONArray.put(jSONObject);
                    }
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("list", jSONArray);
                if (C1284350jPy.LIZ()) {
                    C1284320jPv.LIZ(Constants.TAG, "request:" + jSONObject2);
                }
                InterfaceC1284400jQ3 interfaceC1284400jQ3 = (InterfaceC1284400jQ3) C1283360jON.LIZ(InterfaceC1284400jQ3.class);
                if (interfaceC1284400jQ3 != null) {
                    jSONObject2 = interfaceC1284400jQ3.LIZ();
                }
                return Tools.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm6.con37.slardar.sen4.UploadLogInfo$DoubleSendLogInfo", "ser6", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
    }

    public static class ExceptionLogInfo implements UploadLogInfo {
        @Override // com.bytedance.apm6.consumer.slardar.send.UploadLogInfo
        public String getName() {
            return BgAudioManagerClient.API_CALLBACK_EXCEPTION;
        }

        @Override // com.bytedance.apm6.consumer.slardar.send.UploadLogInfo
        public String getReportPath() {
            return "/monitor/collect/c/exception";
        }

        @Override // com.bytedance.apm6.consumer.slardar.send.UploadLogInfo
        public List<String> getUrls() {
            return LogReportController.getInstance().getExceptionUrlList();
        }

        @Override // com.bytedance.apm6.consumer.slardar.send.UploadLogInfo
        public byte[] serialize(HashMap<Long, JSONArray> map) throws JSONException {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                Iterator<Long> it = map.keySet().iterator();
                while (it.hasNext()) {
                    JSONArray jSONArray2 = map.get(it.next());
                    if (jSONArray2 != null) {
                        for (int i = 0; i < jSONArray2.length(); i++) {
                            jSONArray.put(jSONArray2.get(i));
                        }
                    }
                }
                jSONObject.put("header", HeaderUtils.serialize(HeaderManager.getInstance().getHeaderInfo(String.valueOf(HeaderUtils.getUniqueHeaderId()))));
                jSONObject.put("data", jSONArray);
                return Tools.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm6.con37.slardar.sen4.UploadLogInfo$ExceptionLogInfo", "ser6", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
    }

    public static class MonitorLogInfo implements UploadLogInfo {
        @Override // com.bytedance.apm6.consumer.slardar.send.UploadLogInfo
        public String getName() {
            return "log";
        }

        @Override // com.bytedance.apm6.consumer.slardar.send.UploadLogInfo
        public String getReportPath() {
            return "/monitor/collect/batch/";
        }

        @Override // com.bytedance.apm6.consumer.slardar.send.UploadLogInfo
        public List<String> getUrls() {
            return LogReportController.getInstance().getReportList();
        }

        @Override // com.bytedance.apm6.consumer.slardar.send.UploadLogInfo
        public byte[] serialize(HashMap<Long, JSONArray> map) throws JSONException {
            HeaderInfo headerInfo;
            try {
                JSONArray jSONArray = new JSONArray();
                for (Long l : map.keySet()) {
                    HeaderInfo headerInfo2 = HeaderManager.getInstance().getHeaderInfo(String.valueOf(l));
                    if (headerInfo2 == null) {
                        if (C1284350jPy.LIZ()) {
                            String str = Constants.TAG;
                            String str2 = "HeaderInfo null for key " + l;
                            InterfaceC1284330jPw interfaceC1284330jPw = C1284320jPv.LIZ;
                            if (interfaceC1284330jPw != null) {
                                interfaceC1284330jPw.w(str, str2);
                            }
                        }
                    } else {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("data", map.get(l));
                        jSONObject.put("header", HeaderUtils.serialize(headerInfo2));
                        jSONArray.put(jSONObject);
                    }
                }
                JSONArray items = DropDataMonitor.getInstance().getItems();
                if (items != null && items.length() > 0 && (headerInfo = HeaderManager.getInstance().getHeaderInfo(String.valueOf(HeaderUtils.getUniqueHeaderId()))) != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("data", items);
                    jSONObject2.put("header", HeaderUtils.serialize(headerInfo));
                    jSONArray.put(jSONObject2);
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("list", jSONArray);
                IConfigManager iConfigManager = (IConfigManager) ServiceManager.getService(IConfigManager.class);
                if (iConfigManager != null) {
                    JSONObject jSONObjectRetrieveSettingsParams = iConfigManager.retrieveSettingsParams();
                    JSONObject jSONObject4 = new JSONObject();
                    String strValueOf = String.valueOf(ApmContext.getAid());
                    if (!TextUtils.isEmpty(strValueOf) && !strValueOf.equals("0")) {
                        jSONObject4.put(strValueOf, jSONObjectRetrieveSettingsParams);
                        jSONObject3.put("settings_params", jSONObject4);
                    }
                }
                if (C1284350jPy.LIZ()) {
                    C1284320jPv.LIZ(Constants.TAG, "request:" + jSONObject3);
                }
                InterfaceC1284400jQ3 interfaceC1284400jQ3 = (InterfaceC1284400jQ3) C1283360jON.LIZ(InterfaceC1284400jQ3.class);
                if (interfaceC1284400jQ3 != null) {
                    jSONObject3 = interfaceC1284400jQ3.LIZ();
                }
                return Tools.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm6.con37.slardar.sen4.UploadLogInfo$MonitorLogInfo", "ser6", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
    }

    public static class TraceLogInfo implements UploadLogInfo {
        @Override // com.bytedance.apm6.consumer.slardar.send.UploadLogInfo
        public String getName() {
            return "trace";
        }

        @Override // com.bytedance.apm6.consumer.slardar.send.UploadLogInfo
        public String getReportPath() {
            return "/monitor/collect/c/trace_collect";
        }

        @Override // com.bytedance.apm6.consumer.slardar.send.UploadLogInfo
        public List<String> getUrls() {
            return LogReportController.getInstance().getTraceUrlList();
        }

        @Override // com.bytedance.apm6.consumer.slardar.send.UploadLogInfo
        public byte[] serialize(HashMap<Long, JSONArray> map) throws JSONException {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                Iterator<Long> it = map.keySet().iterator();
                while (it.hasNext()) {
                    JSONArray jSONArray2 = map.get(it.next());
                    if (jSONArray2 != null) {
                        for (int i = 0; i < jSONArray2.length(); i++) {
                            try {
                                List<Object> listLIZ = C399801aD.LIZ(JSONArrayProtectorUtils.getJSONObject(jSONArray2, i));
                                if (!ListUtils.LIZIZ(listLIZ)) {
                                    Iterator it2 = ((ArrayList) listLIZ).iterator();
                                    while (it2.hasNext()) {
                                        Object next = it2.next();
                                        jSONArray.put(next);
                                        if (C1284350jPy.LIZ()) {
                                            C1284320jPv.LIZ(Constants.TAG, com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR + next);
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.apm6.con37.slardar.sen4.UploadLogInfo$TraceLogInfo", "ser6", "java/lang/Exception", ProfileManager.VERSION);
                                C1284320jPv.LIZJ(Constants.TAG, "serialize", e);
                            }
                        }
                    }
                }
                if (C1284350jPy.LIZ()) {
                    C1284320jPv.LIZ(Constants.TAG, "jsonArray:" + jSONArray);
                }
                jSONObject.put("header", HeaderUtils.serialize(HeaderManager.getInstance().getHeaderInfo(String.valueOf(HeaderUtils.getUniqueHeaderId()))));
                jSONObject.put("data", jSONArray);
                return Tools.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.apm6.con37.slardar.sen4.UploadLogInfo$TraceLogInfo", "ser6", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
    }
}
