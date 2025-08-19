package com.bytedance.bdp.appbase.strategy;

import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import java.io.File;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface BdpAppStrategyService extends IBdpService {
    void downloadStrategyPackage(String str);

    void executeModel(TaskConfig taskConfig, TaskResultCallback taskResultCallback, JSONObject jSONObject, Map<String, Bitmap> map);

    int getActiveUser();

    int getActiveUserForColdBoot();

    JSONObject getCurrentLoadAvg();

    JSONObject getCurrentPythiaScore();

    JSONObject getCurrentWatson();

    double getModelScore(modelType modeltype, String str);

    void inference(TaskConfig taskConfig, TaskResultCallback taskResultCallback, JSONObject jSONObject, Map<String, Bitmap> map, boolean z);

    void inference(TaskConfig taskConfig, TaskResultCallback taskResultCallback, JSONObject jSONObject, boolean z);

    void init(Context context);

    boolean isPitayaReady();

    void partialBlankCheck(Bitmap bitmap, TaskConfig taskConfig, JSONObject jSONObject, TaskResultCallback taskResultCallback, boolean z);

    void pornCheck(TaskConfig taskConfig, TaskResultCallback taskResultCallback, JSONObject jSONObject);

    void setLoadAvgValidTime(long j);

    @Deprecated(message = "请使用[setStrategyConfig]替换")
    void setStrategyConfig(JSONObject jSONObject, boolean z);

    void setStrategyConfig(JSONObject jSONObject, boolean z, Function0<? extends JSONObject> function0);

    void setWatsonValidTime(long j);

    void updateStrategyPackage(String str);

    void uploadImageByImageX(Map<String, ? extends Object> map, File file, BdpHostImageXUploadListener bdpHostImageXUploadListener);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class modelType {
        public static final /* synthetic */ modelType[] $VALUES;
        public static final modelType FEED_MP_CTR_PROB;

        public static modelType valueOf(String str) {
            return (modelType) Enum.valueOf(modelType.class, str);
        }

        public static modelType[] values() {
            return (modelType[]) $VALUES.clone();
        }

        static {
            modelType modeltype = new modelType();
            FEED_MP_CTR_PROB = modeltype;
            $VALUES = new modelType[]{modeltype};
        }
    }
}
