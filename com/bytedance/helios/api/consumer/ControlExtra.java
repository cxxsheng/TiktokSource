package com.bytedance.helios.api.consumer;

import android.util.Pair;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ControlExtra {
    public Object apiInfo;
    public Object controlConfig;
    public Set<String> eventRuleNames;
    public final transient Map<String, Object> extra;
    public Set<Object> hitControlConfigs;
    public Pair<Boolean, Object> interceptResult;
    public boolean isFromSysCalls;
    public transient Object[] parameters;
    public transient Object result;
    public String returnType;
    public Set<Object> ruleModels;
    public transient Object thisOrClass;

    public final ControlExtra copy(Object[] objArr, String str, Pair<Boolean, Object> pair, Object obj, Object obj2, Set<String> set, Set<Object> set2, Set<Object> set3, boolean z, Object obj3, Object obj4, Map<String, Object> map) {
        return new ControlExtra(objArr, str, pair, obj, obj2, set, set2, set3, z, obj3, obj4, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ControlExtra)) {
            return false;
        }
        ControlExtra controlExtra = (ControlExtra) obj;
        return Intrinsics.areEqual(this.parameters, controlExtra.parameters) && Intrinsics.areEqual(this.returnType, controlExtra.returnType) && Intrinsics.areEqual(this.interceptResult, controlExtra.interceptResult) && Intrinsics.areEqual(this.apiInfo, controlExtra.apiInfo) && Intrinsics.areEqual(this.controlConfig, controlExtra.controlConfig) && Intrinsics.areEqual(this.eventRuleNames, controlExtra.eventRuleNames) && Intrinsics.areEqual(this.hitControlConfigs, controlExtra.hitControlConfigs) && Intrinsics.areEqual(this.ruleModels, controlExtra.ruleModels) && this.isFromSysCalls == controlExtra.isFromSysCalls && Intrinsics.areEqual(this.result, controlExtra.result) && Intrinsics.areEqual(this.thisOrClass, controlExtra.thisOrClass) && Intrinsics.areEqual(this.extra, controlExtra.extra);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        Object[] objArr = this.parameters;
        int iHashCode = (objArr != null ? Arrays.hashCode(objArr) : 0) * 31;
        String str = this.returnType;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        Pair<Boolean, Object> pair = this.interceptResult;
        int iHashCode3 = (iHashCode2 + (pair != null ? pair.hashCode() : 0)) * 31;
        Object obj = this.apiInfo;
        int iHashCode4 = (iHashCode3 + (obj != null ? obj.hashCode() : 0)) * 31;
        Object obj2 = this.controlConfig;
        int iHashCode5 = (iHashCode4 + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        Set<String> set = this.eventRuleNames;
        int iHashCode6 = (iHashCode5 + (set != null ? set.hashCode() : 0)) * 31;
        Set<Object> set2 = this.hitControlConfigs;
        int iHashCode7 = (iHashCode6 + (set2 != null ? set2.hashCode() : 0)) * 31;
        Set<Object> set3 = this.ruleModels;
        int iHashCode8 = (iHashCode7 + (set3 != null ? set3.hashCode() : 0)) * 31;
        boolean z = this.isFromSysCalls;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode8 + i) * 31;
        Object obj3 = this.result;
        int iHashCode9 = (i2 + (obj3 != null ? obj3.hashCode() : 0)) * 31;
        Object obj4 = this.thisOrClass;
        int iHashCode10 = (iHashCode9 + (obj4 != null ? obj4.hashCode() : 0)) * 31;
        Map<String, Object> map = this.extra;
        return iHashCode10 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ControlExtra(parameters=");
        sb.append(Arrays.toString(this.parameters));
        sb.append(", returnType=");
        sb.append(this.returnType);
        sb.append(", interceptResult=");
        sb.append(this.interceptResult);
        sb.append(", apiInfo=");
        sb.append(this.apiInfo);
        sb.append(", controlConfig=");
        sb.append(this.controlConfig);
        sb.append(", eventRuleNames=");
        sb.append(this.eventRuleNames);
        sb.append(", hitControlConfigs=");
        sb.append(this.hitControlConfigs);
        sb.append(", ruleModels=");
        sb.append(this.ruleModels);
        sb.append(", isFromSysCalls=");
        sb.append(this.isFromSysCalls);
        sb.append(", result=");
        sb.append(this.result);
        sb.append(", thisOrClass=");
        sb.append(this.thisOrClass);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public final Object getApiInfo() {
        return this.apiInfo;
    }

    public final Object getControlConfig() {
        return this.controlConfig;
    }

    public final Set<String> getEventRuleNames() {
        return this.eventRuleNames;
    }

    public final Map<String, Object> getExtra() {
        return this.extra;
    }

    public final Set<Object> getHitControlConfigs() {
        return this.hitControlConfigs;
    }

    public final Pair<Boolean, Object> getInterceptResult() {
        return this.interceptResult;
    }

    public final Object[] getParameters() {
        return this.parameters;
    }

    public final Object getResult() {
        return this.result;
    }

    public final String getReturnType() {
        return this.returnType;
    }

    public final Set<Object> getRuleModels() {
        return this.ruleModels;
    }

    public final Object getThisOrClass() {
        return this.thisOrClass;
    }

    public final boolean isFromSysCalls() {
        return this.isFromSysCalls;
    }

    public ControlExtra() {
        this(null, null, new Pair(Boolean.FALSE, null), null, null, new LinkedHashSet(), new LinkedHashSet(), new LinkedHashSet(), false, null, null, new LinkedHashMap());
    }

    public final void setApiInfo(Object obj) {
        this.apiInfo = obj;
    }

    public final void setControlConfig(Object obj) {
        this.controlConfig = obj;
    }

    public final void setEventRuleNames(Set<String> set) {
        this.eventRuleNames = set;
    }

    public final void setFromSysCalls(boolean z) {
        this.isFromSysCalls = z;
    }

    public final void setHitControlConfigs(Set<Object> set) {
        this.hitControlConfigs = set;
    }

    public final void setInterceptResult(Pair<Boolean, Object> pair) {
        this.interceptResult = pair;
    }

    public final void setParameters(Object[] objArr) {
        this.parameters = objArr;
    }

    public final void setResult(Object obj) {
        this.result = obj;
    }

    public final void setReturnType(String str) {
        this.returnType = str;
    }

    public final void setRuleModels(Set<Object> set) {
        this.ruleModels = set;
    }

    public final void setThisOrClass(Object obj) {
        this.thisOrClass = obj;
    }

    public ControlExtra(Object[] objArr, String str, Pair<Boolean, Object> pair, Object obj, Object obj2, Set<String> set, Set<Object> set2, Set<Object> set3, boolean z, Object obj3, Object obj4, Map<String, Object> map) {
        this.parameters = objArr;
        this.returnType = str;
        this.interceptResult = pair;
        this.apiInfo = obj;
        this.controlConfig = obj2;
        this.eventRuleNames = set;
        this.hitControlConfigs = set2;
        this.ruleModels = set3;
        this.isFromSysCalls = z;
        this.result = obj3;
        this.thisOrClass = obj4;
        this.extra = map;
    }
}
