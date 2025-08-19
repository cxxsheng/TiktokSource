package com.tt.miniapp.util;

import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.strategy.PitayaPackageInfo;
import com.bytedance.bdp.appbase.strategy.StrategyError;
import com.bytedance.bdp.appbase.strategy.StrategyEventHelper;
import com.bytedance.bdp.appbase.strategy.StrategyManager;
import com.bytedance.bdp.appbase.strategy.TaskConfig;
import com.bytedance.bdp.appbase.strategy.TaskResultCallback;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.util.BlankViewUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BlankViewUtil$checkPartialBlank$1$callback$1 implements TaskResultCallback {
    public final /* synthetic */ BdpAppContext $appContext;
    public final /* synthetic */ PuppetValue<BlankViewUtil.DetectResult> $puppet;
    public final /* synthetic */ BlankViewUtil.DetectResult $result;
    public final /* synthetic */ long $startClock;
    public final /* synthetic */ long $startTime;
    public final /* synthetic */ TaskConfig $taskConfig;
    public final /* synthetic */ Flow $that;

    @Override // com.bytedance.bdp.appbase.strategy.TaskResultCallback
    public void onResult(boolean z, StrategyError strategyError, JSONObject jSONObject, JSONObject jSONObject2, PitayaPackageInfo pitayaPackageInfo) {
        boolean z2;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        JSONArray jSONArrayOptJSONArray3;
        StrategyManager.Strategy strategy;
        SchemaInfo schemeInfo;
        IAppInfo appInfo;
        IAppInfo appInfo2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("「半白屏检测」success = ");
        sb.append(z);
        sb.append(", outputData = ");
        sb.append(jSONObject);
        sb.append(" error = ");
        sb.append(strategyError);
        sb.append(' ');
        BdpLogger.i("BlankUtil", StringBuilderCache.release(sb));
        if (jSONObject != null && jSONObject.optInt("result", 0) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (pitayaPackageInfo != null && (strategy = pitayaPackageInfo.getStrategy()) != null && strategy.getEnable()) {
            MetaInfo metaInfo = null;
            if (1 != 0) {
                StrategyEventHelper strategyEventHelper = StrategyEventHelper.INSTANCE;
                long j = this.$startTime;
                String strValueOf = String.valueOf(z2);
                TaskConfig taskConfig = this.$taskConfig;
                BdpAppContext bdpAppContext = this.$appContext;
                if (bdpAppContext != null && (appInfo2 = bdpAppContext.getAppInfo()) != null) {
                    schemeInfo = appInfo2.getSchemeInfo();
                } else {
                    schemeInfo = null;
                }
                BdpAppContext bdpAppContext2 = this.$appContext;
                if (bdpAppContext2 != null && (appInfo = bdpAppContext2.getAppInfo()) != null) {
                    metaInfo = appInfo.getMetaInfo();
                }
                strategyEventHelper.reportInferenceResult(j, strValueOf, z, taskConfig, schemeInfo, metaInfo, strategyError, jSONObject, pitayaPackageInfo, null, null);
            }
        }
        File file = (File) this.$that.get("snapshot_file");
        if (file != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        this.$result.setPartialBlankSuccess(z);
        this.$result.setPartialBlank(z2);
        if (jSONObject != null && (jSONArrayOptJSONArray3 = jSONObject.optJSONArray("bboxs")) != null) {
            BlankViewUtil.DetectResult detectResult = this.$result;
            if (jSONArrayOptJSONArray3.length() != 0) {
                detectResult.setBboxs(new ArrayList<>());
                int length = jSONArrayOptJSONArray3.length();
                for (int i = 0; i < length; i++) {
                    JSONArray jSONArrayOptJSONArray4 = jSONArrayOptJSONArray3.optJSONArray(i);
                    StringBuilder sb2 = new StringBuilder();
                    int length2 = jSONArrayOptJSONArray4.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        sb2.append(jSONArrayOptJSONArray4.optInt(i2));
                        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                    sb2.deleteCharAt(sb2.length() - 1);
                    ArrayList<String> bboxs = detectResult.getBboxs();
                    if (bboxs != null) {
                        bboxs.add(sb2.toString());
                    }
                }
            }
        }
        BlankViewUtil.DetectResult detectResult2 = this.$result;
        JsonUtils.Companion companion = JsonUtils.Companion;
        if (jSONObject != null) {
            jSONArrayOptJSONArray = jSONObject.optJSONArray("class_labels");
        } else {
            jSONArrayOptJSONArray = null;
        }
        String summary = null;
        detectResult2.setClassLabels(companion.jsonArray2List(jSONArrayOptJSONArray, true));
        ArrayList<Float> arrayList = new ArrayList<>();
        if (jSONObject != null && (jSONArrayOptJSONArray2 = jSONObject.optJSONArray("scores")) != null) {
            BlankViewUtil.DetectResult detectResult3 = this.$result;
            int length3 = jSONArrayOptJSONArray2.length();
            for (int i3 = 0; i3 < length3; i3++) {
                arrayList.add(Float.valueOf(jSONArrayOptJSONArray2.optInt(i3) / 100.0f));
            }
            if (!arrayList.isEmpty()) {
                detectResult3.setScores(arrayList);
            }
        }
        if (!z) {
            BlankViewUtil.DetectResult detectResult4 = this.$result;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("checkPartialBlank: ");
            if (strategyError != null) {
                summary = strategyError.getSummary();
            }
            sb3.append(summary);
            sb3.append('.');
            detectResult4.setErrMsg(StringBuilderCache.release(sb3));
        }
        this.$result.setPartialBlankDetectDuration(SystemClock.elapsedRealtime() - this.$startClock);
        this.$puppet.resume(this.$result);
    }

    public BlankViewUtil$checkPartialBlank$1$callback$1(long j, TaskConfig taskConfig, BdpAppContext bdpAppContext, Flow flow, BlankViewUtil.DetectResult detectResult, long j2, PuppetValue<BlankViewUtil.DetectResult> puppetValue) {
        this.$startTime = j;
        this.$taskConfig = taskConfig;
        this.$appContext = bdpAppContext;
        this.$that = flow;
        this.$result = detectResult;
        this.$startClock = j2;
        this.$puppet = puppetValue;
    }
}
