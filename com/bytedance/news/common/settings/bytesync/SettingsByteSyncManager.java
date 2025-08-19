package com.bytedance.news.common.settings.bytesync;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.news.common.settings.SettingsConfigProvider;
import com.bytedance.news.common.settings.SettingsManager;
import com.bytedance.news.common.settings.api.model.SettingsByteSyncModel;
import com.bytedance.news.common.settings.bytesync.SettingsByteSyncManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class SettingsByteSyncManager {
    public static String callerName;
    public static volatile int receiveCount;
    public static String taskData;
    public static String taskDataTmp;
    public static int taskId;
    public static String taskIdTmp;
    public static int taskType;
    public static long timeStamp;
    public static final char[] HEX_CHARS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static List<SettingsByteSyncListener> syncListeners = new ArrayList();

    public interface SettingsByteSyncListener {
        void onSettingsSyncRequest(SettingsByteSyncModel settingsByteSyncModel);

        void onUpdateSettingKey(SettingsByteSyncModel settingsByteSyncModel);
    }

    public static void registerByteSyncListener(SettingsByteSyncListener settingsByteSyncListener) {
        syncListeners.add(settingsByteSyncListener);
    }

    public void unregisterByteSyncListener(SettingsByteSyncListener settingsByteSyncListener) {
        syncListeners.remove(settingsByteSyncListener);
    }

    public static boolean isMd5Matched(String str) {
        ((SettingsConfigProvider) ServiceManager.getService(SettingsConfigProvider.class)).getConfig().getRequestParamsModel();
        return false;
    }

    public static String md5Hex(String str) throws NoSuchAlgorithmException {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    messageDigest.update(str.getBytes("UTF-8"));
                    byte[] bArrDigest = messageDigest.digest();
                    return toHexString(bArrDigest, 0, bArrDigest.length);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.news.com.set1.byt3.SettingsByteSyncManager", "mdhex", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static int updateSettingsFromByteSync(JSONObject jSONObject) {
        if (TextUtils.isEmpty(jSONObject.optString("task_data"))) {
            return -1;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(taskData);
            SettingsByteSyncModel settingsByteSyncModel = new SettingsByteSyncModel();
            settingsByteSyncModel.callerName = callerName;
            settingsByteSyncModel.taskData = taskData;
            settingsByteSyncModel.taskId = String.valueOf(taskId);
            settingsByteSyncModel.taskType = taskType;
            settingsByteSyncModel.timeStamp = timeStamp * 1000;
            if (TextUtils.isEmpty(callerName)) {
                if (SettingsManager.isMatchTimeToByteSync(settingsByteSyncModel)) {
                    SettingsManager.updateSettingKey(jSONObject2);
                    return 1;
                }
                return 0;
            }
            List<SettingsByteSyncListener> list = syncListeners;
            if (list != null) {
                for (SettingsByteSyncListener settingsByteSyncListener : list) {
                    if (settingsByteSyncListener != null) {
                        settingsByteSyncListener.onUpdateSettingKey(settingsByteSyncModel);
                    }
                }
                return 1;
            }
            return 1;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.news.com.set1.byt3.SettingsByteSyncManager", "updateSettingsFromByteSync", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 1;
        }
    }

    public static String onReceiveConnectEvent(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            taskType = jSONObject.optInt("task_type");
            taskId = jSONObject.optInt("task_id");
            callerName = jSONObject.optString("caller_name");
            taskData = jSONObject.optString("task_data");
            timeStamp = jSONObject.optLong("time_stamp");
            int i = taskType;
            if (i == 2) {
                updateSettingsFromByteSync(jSONObject);
            } else if (i == 1) {
                if (receiveCount == 0) {
                    receiveCount = 1;
                    if (!TextUtils.isEmpty(taskData)) {
                        taskDataTmp = taskData;
                    }
                    int i2 = taskId;
                    if (i2 != 0) {
                        taskIdTmp = String.valueOf(i2);
                    }
                    SettingsManager.MAIN_HANDLER.postDelayed(new Runnable() { // from class: X.155B
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            SettingsByteSyncModel settingsByteSyncModel = new SettingsByteSyncModel();
                            settingsByteSyncModel.callerName = SettingsByteSyncManager.callerName;
                            settingsByteSyncModel.taskData = SettingsByteSyncManager.taskDataTmp;
                            settingsByteSyncModel.taskId = SettingsByteSyncManager.taskIdTmp;
                            settingsByteSyncModel.taskType = SettingsByteSyncManager.taskType;
                            settingsByteSyncModel.timeStamp = SettingsByteSyncManager.timeStamp * 1000;
                            SettingsByteSyncManager.taskIdTmp = "";
                            SettingsByteSyncManager.taskDataTmp = "";
                            if (TextUtils.isEmpty(SettingsByteSyncManager.callerName)) {
                                if (SettingsManager.isMatchTimeToByteSync(settingsByteSyncModel)) {
                                    SettingsManager.setSettingsByteSyncModel(settingsByteSyncModel);
                                    SettingsManager.updateSettings(true);
                                }
                            } else {
                                List<SettingsByteSyncManager.SettingsByteSyncListener> list = SettingsByteSyncManager.syncListeners;
                                if (list != null) {
                                    for (SettingsByteSyncManager.SettingsByteSyncListener settingsByteSyncListener : list) {
                                        if (settingsByteSyncListener != null) {
                                            settingsByteSyncListener.onSettingsSyncRequest(settingsByteSyncModel);
                                        }
                                    }
                                }
                            }
                            SettingsByteSyncManager.receiveCount = 0;
                        }
                    }, 5000L);
                } else {
                    if (!TextUtils.isEmpty(taskData)) {
                        taskDataTmp += Constants.ACCEPT_TIME_SEPARATOR_SP + taskData;
                    }
                    if (taskId != 0) {
                        taskIdTmp += Constants.ACCEPT_TIME_SEPARATOR_SP + taskId;
                    }
                }
            } else if (i == 3) {
                if (isMd5Matched(jSONObject.optString("params_md5"))) {
                    jSONObject.put("valid_params", 1);
                    jSONObject.put("valid_time", updateSettingsFromByteSync(jSONObject));
                } else {
                    jSONObject.put("valid_params", 0);
                    jSONObject.put("valid_time", -1);
                }
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.news.com.set1.byt3.SettingsByteSyncManager", "onReceiveConnectEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return str;
        }
    }

    public static String toHexString(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            if (i >= 0 && i + i2 <= bArr.length) {
                int i3 = i2 * 2;
                char[] cArr = new char[i3];
                int i4 = 0;
                for (int i5 = 0; i5 < i2; i5++) {
                    int i6 = bArr[i5 + i] & 255;
                    int i7 = i4 + 1;
                    char[] cArr2 = HEX_CHARS;
                    cArr[i4] = cArr2[i6 >> 4];
                    i4 = i7 + 1;
                    cArr[i7] = cArr2[i6 & 15];
                }
                return new String(cArr, 0, i3);
            }
            throw new IndexOutOfBoundsException();
        }
        throw new NullPointerException("bytes is null");
    }
}
