package com.bytedance.timon.network.downgrade.config;

import com.bytedance.timon.network.api.model.BaseNetworkMatchConfig;
import com.bytedance.timon.network.api.model.PathMatchType;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes21.dex */
public final class DowngradeSensitiveConfig extends BaseNetworkMatchConfig {

    @SerializedName("action")
    public final String action;

    @SerializedName("id")
    public final int id;

    @SerializedName("level")
    public final int level;

    @SerializedName("sensitive_data_keys")
    public final List<String> sensitiveDataKeys;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.id), Integer.valueOf(this.level), this.sensitiveDataKeys, this.action};
    }

    public final DowngradeSensitiveConfig copy(int i, int i2, List<String> list, String str) {
        return new DowngradeSensitiveConfig(i, i2, list, str);
    }

    @Override // com.bytedance.timon.network.api.model.BaseNetworkMatchConfig
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DowngradeSensitiveConfig) {
            return CheckNpe.checkEqual(((DowngradeSensitiveConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    @Override // com.bytedance.timon.network.api.model.BaseNetworkMatchConfig
    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DowngradeSensitiveConfig:%s,%s,%s,%s", getObjects());
    }

    public final String getAction() {
        return this.action;
    }

    public final int getId() {
        return this.id;
    }

    public final int getLevel() {
        return this.level;
    }

    public final List<String> getSensitiveDataKeys() {
        return this.sensitiveDataKeys;
    }

    public DowngradeSensitiveConfig() {
        this(0, 0, CollectionsKt__CollectionsKt.emptyList(), "mark");
    }

    public DowngradeSensitiveConfig(int i, int i2, List<String> list, String str) {
        super("", CollectionsKt__CollectionsKt.emptyList(), PathMatchType.PathMatchTypeAllEqual);
        this.id = i;
        this.level = i2;
        this.sensitiveDataKeys = list;
        this.action = str;
    }
}
