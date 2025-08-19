package com.ss.android.ugc.aweme.feed.cocreate.panel.data;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes.dex */
public final class RolePermInfo implements Serializable {

    @SerializedName("role_perm_infos")
    public final Map<String, RoleInfo> roleInfoMap;

    public final Map<String, RoleInfo> getRoleInfoMap() {
        return this.roleInfoMap;
    }
}
