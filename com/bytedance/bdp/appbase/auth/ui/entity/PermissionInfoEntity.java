package com.bytedance.bdp.appbase.auth.ui.entity;

import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class PermissionInfoEntity {
    public BdpPermission bdpPermission;
    public SandboxJsonObject extraData;
    public String permissionKey;
    public String permissionName;
    public String permissionSuffix;
    public PermissionType permissionType;

    public enum PermissionType {
        REQUIRED,
        DEFAULT_CHOSEN,
        DEFAULT_NOT_CHOSEN
    }

    public static class Builder {
        public String LIZ;
        public String LIZIZ;
        public String LIZJ;
        public PermissionType LIZLLL;
        public SandboxJsonObject LJ;

        public final PermissionInfoEntity build() {
            String str = this.LIZ;
            Intrinsics.checkNotNull(str);
            String str2 = this.LIZIZ;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            String str4 = this.LIZJ;
            if (str4 != null) {
                str3 = str4;
            }
            PermissionType permissionType = this.LIZLLL;
            if (permissionType == null) {
                permissionType = PermissionType.DEFAULT_CHOSEN;
            }
            return new PermissionInfoEntity(str, str2, str3, permissionType, this.LJ);
        }

        public final Builder setExtraData(SandboxJsonObject sandboxJsonObject) {
            this.LJ = sandboxJsonObject;
            return this;
        }

        public final Builder setPermissionKey(String permissionKey) {
            Intrinsics.checkNotNullParameter(permissionKey, "permissionKey");
            this.LIZ = permissionKey;
            return this;
        }

        public final Builder setPermissionName(String permissionName) {
            Intrinsics.checkNotNullParameter(permissionName, "permissionName");
            this.LIZIZ = permissionName;
            return this;
        }

        public final Builder setPermissionSuffix(String permissionSuffix) {
            Intrinsics.checkNotNullParameter(permissionSuffix, "permissionSuffix");
            this.LIZJ = permissionSuffix;
            return this;
        }

        public final Builder setPermissionType(PermissionType permissionType) {
            Intrinsics.checkNotNullParameter(permissionType, "permissionType");
            this.LIZLLL = permissionType;
            return this;
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PermissionInfoEntity(permissionKey='");
        sb.append(this.permissionKey);
        sb.append("', permissionName='");
        sb.append(this.permissionName);
        sb.append("', permissionSuffix='");
        sb.append(this.permissionSuffix);
        sb.append("', permissionType=");
        sb.append(this.permissionType);
        sb.append(", extraData=");
        sb.append(this.extraData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public PermissionInfoEntity(String permissionKey, String permissionName, String permissionSuffix, PermissionType permissionType, SandboxJsonObject sandboxJsonObject) {
        Intrinsics.checkNotNullParameter(permissionKey, "permissionKey");
        Intrinsics.checkNotNullParameter(permissionName, "permissionName");
        Intrinsics.checkNotNullParameter(permissionSuffix, "permissionSuffix");
        Intrinsics.checkNotNullParameter(permissionType, "permissionType");
        this.permissionKey = permissionKey;
        this.permissionName = permissionName;
        this.permissionSuffix = permissionSuffix;
        this.permissionType = permissionType;
        this.extraData = sandboxJsonObject;
    }
}
