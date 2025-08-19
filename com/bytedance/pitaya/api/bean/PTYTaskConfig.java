package com.bytedance.pitaya.api.bean;

import X.C912560ZkJ;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PTYTaskConfig implements ReflectionCall {
    public static final C912560ZkJ Companion = new Object() { // from class: X.0ZkJ
    };
    public int callType;
    public final String entrance;
    public final float pendingTimeout;
    public final boolean sync;

    public final PTYTaskConfig copy(boolean z, String str, float f) {
        return new PTYTaskConfig(z, str, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PTYTaskConfig)) {
            return false;
        }
        PTYTaskConfig pTYTaskConfig = (PTYTaskConfig) obj;
        return this.sync == pTYTaskConfig.sync && Intrinsics.areEqual(this.entrance, pTYTaskConfig.entrance) && Float.compare(this.pendingTimeout, pTYTaskConfig.pendingTimeout) == 0;
    }

    public int hashCode() {
        int i = (this.sync ? 1231 : 1237) * 31;
        String str = this.entrance;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + Float.floatToIntBits(this.pendingTimeout);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PTYTaskConfig(sync=");
        sb.append(this.sync);
        sb.append(", entrance=");
        sb.append(this.entrance);
        sb.append(", pendingTimeout=");
        sb.append(this.pendingTimeout);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCallType() {
        return this.callType;
    }

    public final String getEntrance() {
        return this.entrance;
    }

    public final float getPendingTimeout() {
        return this.pendingTimeout;
    }

    public final boolean getSync() {
        return this.sync;
    }

    public PTYTaskConfig() {
        this(false, null, -1.0f);
    }

    public final void setCallType(int i) {
        this.callType = i;
    }

    public PTYTaskConfig(boolean z, String str, float f) {
        this.sync = z;
        this.entrance = str;
        this.pendingTimeout = f;
        this.callType = 1;
    }
}
