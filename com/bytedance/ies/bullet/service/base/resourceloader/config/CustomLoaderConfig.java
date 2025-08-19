package com.bytedance.ies.bullet.service.base.resourceloader.config;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class CustomLoaderConfig {
    public static final Companion Companion = new Companion();
    public final boolean disableDefaultLoader;
    public List<LoaderType> loaderSequence = new ArrayList();
    public List<? extends Class<? extends IXResourceLoader>> priorityHigh;
    public List<? extends Class<? extends IXResourceLoader>> priorityLow;
    public List<? extends Class<? extends IXResourceLoader>> removedLoader;

    public final boolean getDisableDefaultLoader() {
        return this.disableDefaultLoader;
    }

    public final List<LoaderType> getLoaderSequence() {
        return this.loaderSequence;
    }

    public final List<Class<? extends IXResourceLoader>> getPriorityHigh() {
        return this.priorityHigh;
    }

    public final List<Class<? extends IXResourceLoader>> getPriorityLow() {
        return this.priorityLow;
    }

    public final List<Class<? extends IXResourceLoader>> getRemovedLoader() {
        return this.removedLoader;
    }

    public final void setPriorityHigh(List<? extends Class<? extends IXResourceLoader>> list) {
        this.priorityHigh = list;
    }

    public final void setPriorityLow(List<? extends Class<? extends IXResourceLoader>> list) {
        this.priorityLow = list;
    }

    public final void setRemovedLoader(List<? extends Class<? extends IXResourceLoader>> list) {
        this.removedLoader = list;
    }

    public final void setLoaderSequence(List<LoaderType> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.loaderSequence = list;
    }

    public CustomLoaderConfig(boolean z) {
        this.disableDefaultLoader = z;
    }

    public static final class Companion {
        public final CustomLoaderConfig from(CustomLoaderConfig customLoaderConfig) {
            if (customLoaderConfig == null) {
                return null;
            }
            CustomLoaderConfig customLoaderConfig2 = new CustomLoaderConfig(customLoaderConfig.getDisableDefaultLoader());
            if (customLoaderConfig.getRemovedLoader() != null) {
                ArrayList arrayList = new ArrayList();
                List<Class<? extends IXResourceLoader>> removedLoader = customLoaderConfig.getRemovedLoader();
                Intrinsics.checkNotNull(removedLoader);
                arrayList.addAll(removedLoader);
                customLoaderConfig2.setRemovedLoader(arrayList);
            }
            if (customLoaderConfig.getPriorityHigh() != null) {
                ArrayList arrayList2 = new ArrayList();
                List<Class<? extends IXResourceLoader>> priorityHigh = customLoaderConfig.getPriorityHigh();
                Intrinsics.checkNotNull(priorityHigh);
                arrayList2.addAll(priorityHigh);
                customLoaderConfig2.setPriorityHigh(arrayList2);
            }
            if (customLoaderConfig.getPriorityLow() != null) {
                ArrayList arrayList3 = new ArrayList();
                List<Class<? extends IXResourceLoader>> priorityLow = customLoaderConfig.getPriorityLow();
                Intrinsics.checkNotNull(priorityLow);
                arrayList3.addAll(priorityLow);
                customLoaderConfig2.setPriorityLow(arrayList3);
            }
            if (!customLoaderConfig.getLoaderSequence().isEmpty()) {
                customLoaderConfig2.getLoaderSequence().addAll(customLoaderConfig.getLoaderSequence());
            }
            return customLoaderConfig2;
        }
    }
}
