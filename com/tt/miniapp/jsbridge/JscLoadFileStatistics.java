package com.tt.miniapp.jsbridge;

import com.bytedance.unisus.unicorn.LoadScriptSample;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class JscLoadFileStatistics {
    public CodeStat cp;
    public CodeStat industry;
    public CodeStat ttjssdk;

    public final void reset() {
        this.ttjssdk = null;
        this.industry = null;
        this.cp = null;
    }

    public final void calcToParams(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        CodeStat codeStat = this.ttjssdk;
        if (codeStat != null) {
            codeStat.calcToParams("jssdk", params);
        }
        CodeStat codeStat2 = this.industry;
        if (codeStat2 != null) {
            codeStat2.calcToParams("industry", params);
        }
        CodeStat codeStat3 = this.cp;
        if (codeStat3 != null) {
            codeStat3.calcToParams("cp", params);
        }
        reset();
    }

    public final void calc(LoadScriptSample s) {
        CodeStat codeStat;
        Intrinsics.checkNotNullParameter(s, "s");
        int i = s.codeSize;
        long j = s.end - s.start;
        String str = s.path;
        JsFileSourceHelper jsFileSourceHelper = JsFileSourceHelper.INSTANCE;
        String str2 = jsFileSourceHelper.parsePathFrom(str).from;
        if (jsFileSourceHelper.isFromInBundleLib(str2)) {
            codeStat = this.ttjssdk;
            if (codeStat == null) {
                codeStat = new CodeStat();
                this.ttjssdk = codeStat;
            }
        } else if (jsFileSourceHelper.isFromInIndustry(str2)) {
            codeStat = this.industry;
            if (codeStat == null) {
                codeStat = new CodeStat();
                this.industry = codeStat;
            }
        } else {
            codeStat = this.cp;
            if (codeStat == null) {
                codeStat = new CodeStat();
                this.cp = codeStat;
            }
        }
        codeStat.count++;
        codeStat.dur += j;
        codeStat.codeSize += i;
        if (s.cacheHit) {
            codeStat.cacheSize += i;
        }
    }

    public static final class CodeStat {
        public int cacheSize;
        public int codeSize;
        public int count;
        public long dur;

        public final void calcToParams(String name, JSONObject paramsJo) throws JSONException {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(paramsJo, "paramsJo");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("count", this.count);
            jSONObject.put("dur", this.dur);
            jSONObject.put("dur", this.dur);
            jSONObject.put("code_size", this.codeSize);
            jSONObject.put("cache_size", this.cacheSize);
            paramsJo.put(name, jSONObject);
        }
    }
}
