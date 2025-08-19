package com.ss.android.ugc.aweme.setting;

import X.C2248641Ct1;
import X.C530450KkS;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.log.ToolsLogger;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS107S1000000_9;
import kotlin.jvm.internal.Intrinsics;

@ABKey("studio_block_edit_config_enter_infini")
/* loaded from: classes17.dex */
public final class EditServiceEnterInfiniBlockConfig {
    public static final EditServiceEnterInfiniBlockConfig INSTANCE = new EditServiceEnterInfiniBlockConfig();

    @Group(isDefault = true, value = "默认配置")
    public static final Config DEFAULT = new Config(new String[0], true);
    public static final Lazy configInner$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(829));

    public static final class Config {

        @SerializedName("enable")
        public final boolean enable;

        @SerializedName("shoot_way")
        public final String[] shootWay;

        public final Config copy(String[] strArr, boolean z) {
            return new Config(strArr, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Config)) {
                return false;
            }
            Config config = (Config) obj;
            return Intrinsics.areEqual(this.shootWay, config.shootWay) && this.enable == config.enable;
        }

        public int hashCode() {
            String[] strArr = this.shootWay;
            return ((strArr == null ? 0 : Arrays.hashCode(strArr)) * 31) + (this.enable ? 1231 : 1237);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Config(shootWay=");
            sb.append(Arrays.toString(this.shootWay));
            sb.append(", enable=");
            sb.append(this.enable);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final String[] getShootWay() {
            return this.shootWay;
        }

        public Config() {
            this(new String[0], true);
        }

        public Config(String[] strArr, boolean z) {
            this.shootWay = strArr;
            this.enable = z;
        }
    }

    private final Config getConfigInner() {
        return (Config) configInner$delegate.getValue();
    }

    public final boolean canEnterInfini(String str) {
        String[] shootWay;
        boolean z = false;
        if (!getConfigInner().getEnable()) {
            return false;
        }
        boolean z2 = true;
        if (str != null && str.length() != 0 && (shootWay = getConfigInner().getShootWay()) != null && shootWay.length != 0) {
            String[] shootWay2 = getConfigInner().getShootWay();
            if (shootWay2 != null && ArraysKt___ArraysKt.contains(shootWay2, str)) {
                z = true;
            }
            z2 = true ^ z;
            ToolsLogger toolsLogger = ToolsLogger.LIZ;
            C530450KkS c530450KkS = C530450KkS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[canEnterInfini] shootWay:");
            sb.append(str);
            sb.append(" result:");
            sb.append(z2);
            toolsLogger.LIZIZ(c530450KkS, StringBuilderCache.release(sb));
            if (z2 && !EnterInfiniBlockUtil.INSTANCE.getCacheShootWay().contains(str)) {
                C2248641Ct1.LIZIZ(new ALambdaS107S1000000_9(str, 8));
            }
        }
        return z2;
    }
}
