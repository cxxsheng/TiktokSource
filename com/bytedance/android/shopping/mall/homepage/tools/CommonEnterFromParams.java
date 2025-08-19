package com.bytedance.android.shopping.mall.homepage.tools;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class CommonEnterFromParams {
    public final String componentId;
    public final String componentKey;
    public final String moduleId;
    public final String moduleKey;
    public final Integer order;
    public final String pageName;
    public final String previousPage;
    public final String resourceId;
    public final String resourceKey;

    public final CommonEnterFromParams copy(String previousPage, String pageName, String moduleId, String componentId, String resourceId, String moduleKey, String componentKey, String resourceKey, Integer num) {
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(moduleKey, "moduleKey");
        Intrinsics.checkNotNullParameter(componentKey, "componentKey");
        Intrinsics.checkNotNullParameter(resourceKey, "resourceKey");
        return new CommonEnterFromParams(previousPage, pageName, moduleId, componentId, resourceId, moduleKey, componentKey, resourceKey, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommonEnterFromParams)) {
            return false;
        }
        CommonEnterFromParams commonEnterFromParams = (CommonEnterFromParams) obj;
        return Intrinsics.areEqual(this.previousPage, commonEnterFromParams.previousPage) && Intrinsics.areEqual(this.pageName, commonEnterFromParams.pageName) && Intrinsics.areEqual(this.moduleId, commonEnterFromParams.moduleId) && Intrinsics.areEqual(this.componentId, commonEnterFromParams.componentId) && Intrinsics.areEqual(this.resourceId, commonEnterFromParams.resourceId) && Intrinsics.areEqual(this.moduleKey, commonEnterFromParams.moduleKey) && Intrinsics.areEqual(this.componentKey, commonEnterFromParams.componentKey) && Intrinsics.areEqual(this.resourceKey, commonEnterFromParams.resourceKey) && Intrinsics.areEqual(this.order, commonEnterFromParams.order);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.previousPage.hashCode() * 31) + this.pageName.hashCode()) * 31) + this.moduleId.hashCode()) * 31) + this.componentId.hashCode()) * 31) + this.resourceId.hashCode()) * 31) + this.moduleKey.hashCode()) * 31) + this.componentKey.hashCode()) * 31) + this.resourceKey.hashCode()) * 31;
        Integer num = this.order;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonEnterFromParams(previousPage=");
        sb.append(this.previousPage);
        sb.append(", pageName=");
        sb.append(this.pageName);
        sb.append(", moduleId=");
        sb.append(this.moduleId);
        sb.append(", componentId=");
        sb.append(this.componentId);
        sb.append(", resourceId=");
        sb.append(this.resourceId);
        sb.append(", moduleKey=");
        sb.append(this.moduleKey);
        sb.append(", componentKey=");
        sb.append(this.componentKey);
        sb.append(", resourceKey=");
        sb.append(this.resourceKey);
        sb.append(", order=");
        sb.append(this.order);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getComponentId() {
        return this.componentId;
    }

    public final String getComponentKey() {
        return this.componentKey;
    }

    public final String getModuleId() {
        return this.moduleId;
    }

    public final String getModuleKey() {
        return this.moduleKey;
    }

    public final Integer getOrder() {
        return this.order;
    }

    public final String getPageName() {
        return this.pageName;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final String getResourceKey() {
        return this.resourceKey;
    }

    public CommonEnterFromParams() {
        this("null", "null", "null", "null", "null", "module", "component", "resource", null);
    }

    public CommonEnterFromParams(String previousPage, String pageName, String moduleId, String componentId, String resourceId, String moduleKey, String componentKey, String resourceKey, Integer num) {
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(moduleKey, "moduleKey");
        Intrinsics.checkNotNullParameter(componentKey, "componentKey");
        Intrinsics.checkNotNullParameter(resourceKey, "resourceKey");
        this.previousPage = previousPage;
        this.pageName = pageName;
        this.moduleId = moduleId;
        this.componentId = componentId;
        this.resourceId = resourceId;
        this.moduleKey = moduleKey;
        this.componentKey = componentKey;
        this.resourceKey = resourceKey;
        this.order = num;
    }
}
