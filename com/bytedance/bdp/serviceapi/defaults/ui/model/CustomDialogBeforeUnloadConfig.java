package com.bytedance.bdp.serviceapi.defaults.ui.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CustomDialogBeforeUnloadConfig {
    public final String cancelText;
    public final String confirmText;
    public List<CustomDialogContentData> contentData;
    public final List<ContentDataChangeListener> dataListener;
    public final boolean enable;
    public boolean hasMore;
    public final String title;
    public final String type;

    public interface ContentDataChangeListener {
        void onContentDataChange(CustomDialogBeforeUnloadConfig customDialogBeforeUnloadConfig);
    }

    public final CustomDialogBeforeUnloadConfig copy(boolean z, String type, String str, String str2, String str3, boolean z2) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new CustomDialogBeforeUnloadConfig(z, type, str, str2, str3, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CustomDialogBeforeUnloadConfig)) {
            return false;
        }
        CustomDialogBeforeUnloadConfig customDialogBeforeUnloadConfig = (CustomDialogBeforeUnloadConfig) obj;
        return this.enable == customDialogBeforeUnloadConfig.enable && Intrinsics.areEqual(this.type, customDialogBeforeUnloadConfig.type) && Intrinsics.areEqual(this.title, customDialogBeforeUnloadConfig.title) && Intrinsics.areEqual(this.cancelText, customDialogBeforeUnloadConfig.cancelText) && Intrinsics.areEqual(this.confirmText, customDialogBeforeUnloadConfig.confirmText) && this.hasMore == customDialogBeforeUnloadConfig.hasMore;
    }

    public int hashCode() {
        int iHashCode = (((this.enable ? 1231 : 1237) * 31) + this.type.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cancelText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.confirmText;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.hasMore ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomDialogBeforeUnloadConfig(enable=");
        sb.append(this.enable);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", cancelText=");
        sb.append(this.cancelText);
        sb.append(", confirmText=");
        sb.append(this.confirmText);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCancelText() {
        return this.cancelText;
    }

    public final String getConfirmText() {
        return this.confirmText;
    }

    public final List<CustomDialogContentData> getContentData() {
        return this.contentData;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void registerDataChangeListener(ContentDataChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.dataListener.add(listener);
    }

    public final void unregisterDataChangeListener(ContentDataChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.dataListener.remove(listener);
    }

    public final void setContentData(List<CustomDialogContentData> contentData) {
        Intrinsics.checkNotNullParameter(contentData, "contentData");
        this.contentData = contentData;
        Iterator<T> it = this.dataListener.iterator();
        while (it.hasNext()) {
            ((ContentDataChangeListener) it.next()).onContentDataChange(this);
        }
    }

    public CustomDialogBeforeUnloadConfig(boolean z, String type, String str, String str2, String str3, boolean z2) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.enable = z;
        this.type = type;
        this.title = str;
        this.cancelText = str2;
        this.confirmText = str3;
        this.hasMore = z2;
        this.contentData = new ArrayList();
        this.dataListener = new ArrayList();
    }
}
