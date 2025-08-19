package com.ss.edgeai.utils;

import com.ss.edgeai.pojo.ModelInfo;
import com.ss.edgeai.remote.Response;
import java.io.File;
import java.util.List;
import java.util.Set;

/* loaded from: classes47.dex */
public class ModelUtil {
    public static boolean isLocalModelReady(ModelInfo modelInfo) {
        if (modelInfo == null) {
            return false;
        }
        File file = new File(modelInfo.modelPath);
        if (!file.isFile() || !file.exists()) {
            return false;
        }
        return true;
    }

    public static boolean isModelMatch(Response.Model model, ModelInfo modelInfo) {
        if (modelInfo == null || !model.version.equals(modelInfo.modelVersion) || !model.fileUrl.uri.equals(modelInfo.modelChecksum)) {
            return false;
        }
        return true;
    }

    public static boolean shouldApplyDownload(Response.Model model, Set<String> set) {
        Response.ModelSchema modelSchema;
        Response.ModelSchemaIn modelSchemaIn;
        List<Response.ModelSchemaItem> list;
        if (model == null || (modelSchema = model.schema) == null || (modelSchemaIn = modelSchema.in) == null || (list = modelSchemaIn.keyList) == null) {
            return false;
        }
        for (Response.ModelSchemaItem modelSchemaItem : list) {
            if (modelSchemaItem.valueSource != 0 && !set.contains(modelSchemaItem.key)) {
                return false;
            }
        }
        return true;
    }
}
