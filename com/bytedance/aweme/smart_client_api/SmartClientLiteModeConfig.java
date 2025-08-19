package com.bytedance.aweme.smart_client_api;

import X.C967570bB2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class SmartClientLiteModeConfig implements ReflectionCall {
    public static final C967570bB2 Companion = new Object() { // from class: X.0bB2
    };
    public final List<String> moduleList;
    public final int setupMode;

    public final SmartClientLiteModeConfig copy(int i, List<String> list) {
        return new SmartClientLiteModeConfig(i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SmartClientLiteModeConfig)) {
            return false;
        }
        SmartClientLiteModeConfig smartClientLiteModeConfig = (SmartClientLiteModeConfig) obj;
        return this.setupMode == smartClientLiteModeConfig.setupMode && Intrinsics.areEqual(this.moduleList, smartClientLiteModeConfig.moduleList);
    }

    public int hashCode() {
        int i = this.setupMode * 31;
        List<String> list = this.moduleList;
        return i + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmartClientLiteModeConfig(setupMode=");
        sb.append(this.setupMode);
        sb.append(", moduleList=");
        sb.append(this.moduleList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getModuleList() {
        return this.moduleList;
    }

    public final int getSetupMode() {
        return this.setupMode;
    }

    public SmartClientLiteModeConfig(int i, List<String> list) {
        this.setupMode = i;
        this.moduleList = list;
    }
}
