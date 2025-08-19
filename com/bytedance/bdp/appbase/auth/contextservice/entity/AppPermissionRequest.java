package com.bytedance.bdp.appbase.auth.contextservice.entity;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class AppPermissionRequest {
    public final RequestExtra extra;
    public final List<BdpPermission> needAuthPermissions;

    public final List<BdpPermission> component1() {
        return this.needAuthPermissions;
    }

    public final RequestExtra component2() {
        return this.extra;
    }

    public final AppPermissionRequest copy(List<? extends BdpPermission> needAuthPermissions, RequestExtra requestExtra) {
        Intrinsics.checkNotNullParameter(needAuthPermissions, "needAuthPermissions");
        return new AppPermissionRequest(needAuthPermissions, requestExtra);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppPermissionRequest)) {
            return false;
        }
        AppPermissionRequest appPermissionRequest = (AppPermissionRequest) obj;
        return Intrinsics.areEqual(this.needAuthPermissions, appPermissionRequest.needAuthPermissions) && Intrinsics.areEqual(this.extra, appPermissionRequest.extra);
    }

    public int hashCode() {
        int iHashCode = this.needAuthPermissions.hashCode() * 31;
        RequestExtra requestExtra = this.extra;
        return iHashCode + (requestExtra == null ? 0 : requestExtra.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppPermissionRequest(needAuthPermissions=");
        sb.append(this.needAuthPermissions);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class RequestExtra {
        public final String apiName;
        public final boolean autoSystemAuth;
        public final SandboxJsonObject extraData;
        public final List<MediaType> mediaTypes;
        public final List<Integer> needAuthPrivacyScopes;
        public final boolean systemAuthOnceOnly;

        @Deprecated(message = "目前权限模块默认会继续申请应用权限依赖的系统权限，该参数废弃")
        public static /* synthetic */ void getAutoSystemAuth$annotations() {
        }

        public static final class Builder {
            public String apiName;
            public boolean autoSystemAuth;
            public SandboxJsonObject extraData;
            public List<? extends MediaType> mediaTypes = CollectionsKt__CollectionsKt.emptyList();
            public List<Integer> needAuthPrivacyScopes;
            public boolean systemAuthOnceOnly;

            public final RequestExtra build() {
                return new RequestExtra(this.apiName, this.autoSystemAuth, this.needAuthPrivacyScopes, this.systemAuthOnceOnly, this.mediaTypes, this.extraData);
            }

            public final Builder setAutoSystemAuth(boolean z) {
                this.autoSystemAuth = z;
                return this;
            }

            public final Builder setNeedAuthPrivacyScopes(List<Integer> list) {
                this.needAuthPrivacyScopes = list;
                return this;
            }

            public final Builder setSystemAuthOnceOnly(boolean z) {
                this.systemAuthOnceOnly = z;
                return this;
            }

            public final Builder setApiName(String apiName) {
                Intrinsics.checkNotNullParameter(apiName, "apiName");
                this.apiName = apiName;
                return this;
            }

            public final Builder setExtraData(SandboxJsonObject extraData) {
                Intrinsics.checkNotNullParameter(extraData, "extraData");
                this.extraData = extraData;
                return this;
            }

            public final Builder setMediaTypes(List<? extends MediaType> mediaTypes) {
                Intrinsics.checkNotNullParameter(mediaTypes, "mediaTypes");
                this.mediaTypes = mediaTypes;
                return this;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public RequestExtra(String str, boolean z, List<Integer> list, boolean z2, List<? extends MediaType> list2, SandboxJsonObject sandboxJsonObject) {
            this.apiName = str;
            this.autoSystemAuth = z;
            this.needAuthPrivacyScopes = list;
            this.systemAuthOnceOnly = z2;
            this.mediaTypes = list2;
            this.extraData = sandboxJsonObject;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AppPermissionRequest(List<? extends BdpPermission> needAuthPermissions, RequestExtra requestExtra) {
        Intrinsics.checkNotNullParameter(needAuthPermissions, "needAuthPermissions");
        this.needAuthPermissions = needAuthPermissions;
        this.extra = requestExtra;
    }
}
