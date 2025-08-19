package com.ss.android.ugc.aweme.innerpush.api.ab;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("legal_inner_push")
/* loaded from: classes13.dex */
public final class InnerPushLegalHandlerSettings {
    public static List<String> validKeyList;
    public static final InnerPushLegalHandlerSettings INSTANCE = new InnerPushLegalHandlerSettings();

    @Group(isDefault = true, value = "默认")
    public static final Config[] DEFAULT = new Config[0];
    public static final Lazy handlers$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(729));

    public static final class Config implements Serializable {

        @SerializedName("group")
        public final String group;

        @SerializedName("type")
        public final String type;

        public final Config copy(String str, String str2) {
            return new Config(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Config)) {
                return false;
            }
            Config config = (Config) obj;
            return Intrinsics.areEqual(this.group, config.group) && Intrinsics.areEqual(this.type, config.type);
        }

        public int hashCode() {
            String str = this.group;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.type;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Config(group=");
            sb.append(this.group);
            sb.append(", type=");
            sb.append(this.type);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getGroup() {
            return this.group;
        }

        public final String getType() {
            return this.type;
        }

        public Config() {
            this("", "");
        }

        public Config(String str, String str2) {
            this.group = str;
            this.type = str2;
        }
    }

    public final Config[] getDEFAULT() {
        return DEFAULT;
    }

    public final List<String> getValidKeyList() {
        return validKeyList;
    }

    private final Config[] getHandlers() {
        return (Config[]) handlers$delegate.getValue();
    }

    public final void setValidKeyList(List<String> list) {
        validKeyList = list;
    }

    @JvmStatic
    public static final boolean isValidIMCKey(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        InnerPushLegalHandlerSettings innerPushLegalHandlerSettings = INSTANCE;
        if (innerPushLegalHandlerSettings.getHandlers().length == 0) {
            return true;
        }
        if (validKeyList == null) {
            validKeyList = new ArrayList();
            for (Config config : innerPushLegalHandlerSettings.getHandlers()) {
                List<String> list = validKeyList;
                if (list != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(config.getGroup());
                    sb.append(':');
                    sb.append(config.getType());
                    list.add(StringBuilderCache.release(sb));
                }
            }
        }
        List<String> list2 = validKeyList;
        if (list2 == null || !list2.contains(key)) {
            return false;
        }
        return true;
    }
}
