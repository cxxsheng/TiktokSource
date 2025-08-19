package com.ss.edgeai.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.edgeai.EdgeAi;
import com.ss.edgeai.EdgeAiException;
import com.ss.edgeai.remote.Response;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes47.dex */
public class InputPreprocessUtil {
    public static void process(EdgeAi.Input input, List<Response.InputPreprocessConfig> list) {
        Iterator<EdgeAi.SingleInputData> it = input.data.iterator();
        while (it.hasNext()) {
            processSingleData(it.next(), input.inputNames, list);
        }
    }

    public static void processSingleData(EdgeAi.SingleInputData singleInputData, String[] strArr, List<Response.InputPreprocessConfig> list) throws EdgeAiException {
        String str;
        JsonObject jsonObject;
        singleInputData.processedValues = (float[]) singleInputData.originValues.clone();
        if (list != null && !list.isEmpty()) {
            for (Response.InputPreprocessConfig inputPreprocessConfig : list) {
                if (inputPreprocessConfig != null && (str = inputPreprocessConfig.name) != null) {
                    str.getClass();
                    if (str.equals("standardscaler") && (jsonObject = inputPreprocessConfig.standardscaler) != null) {
                        try {
                            standardize(singleInputData, strArr, jsonObject);
                        } catch (RuntimeException e) {
                            CatcherTrace.reportThrowable(e, "c.s.edg.ut.InputPreprocessUtil", "processSingleData", "java/lang/RuntimeException", ProfileManager.VERSION);
                            throw new EdgeAiException(4, e.getMessage());
                        }
                    }
                } else {
                    throw new EdgeAiException(4, "config is null");
                }
            }
        }
    }

    public static void standardize(EdgeAi.SingleInputData singleInputData, String[] strArr, JsonObject jsonObject) {
        if (jsonObject == null) {
            return;
        }
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            String key = entry.getKey();
            int i = 0;
            while (true) {
                if (i >= strArr.length) {
                    break;
                }
                if (strArr[i].equals(key)) {
                    if (i >= 0 && singleInputData.processedValues[i] > 0.0f) {
                        JsonObject asJsonObject = entry.getValue().getAsJsonObject();
                        if (asJsonObject != null) {
                            for (int i2 = 0; i2 < strArr.length; i2++) {
                                JsonArray asJsonArray = asJsonObject.getAsJsonArray(strArr[i2]);
                                if (asJsonArray != null) {
                                    float asFloat = asJsonArray.get(0).getAsFloat();
                                    float asFloat2 = asJsonArray.get(1).getAsFloat();
                                    float[] fArr = singleInputData.processedValues;
                                    fArr[i2] = (fArr[i2] - asFloat) / asFloat2;
                                }
                            }
                            return;
                        }
                        return;
                    }
                } else {
                    i++;
                }
            }
        }
    }
}
