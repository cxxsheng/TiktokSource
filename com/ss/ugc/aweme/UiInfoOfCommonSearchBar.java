package com.ss.ugc.aweme;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class UiInfoOfCommonSearchBar implements Serializable {

    @SerializedName("icon")
    public final List<Icon> icon;

    @SerializedName("text")
    public final List<Text> text;

    public final UiInfoOfCommonSearchBar copy(List<Text> list, List<Icon> list2) {
        return new UiInfoOfCommonSearchBar(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UiInfoOfCommonSearchBar)) {
            return false;
        }
        UiInfoOfCommonSearchBar uiInfoOfCommonSearchBar = (UiInfoOfCommonSearchBar) obj;
        return Intrinsics.areEqual(this.text, uiInfoOfCommonSearchBar.text) && Intrinsics.areEqual(this.icon, uiInfoOfCommonSearchBar.icon);
    }

    public int hashCode() {
        List<Text> list = this.text;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Icon> list2 = this.icon;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UiInfoOfCommonSearchBar(text=");
        sb.append(this.text);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Icon> getIcon() {
        return this.icon;
    }

    public final List<Text> getText() {
        return this.text;
    }

    public UiInfoOfCommonSearchBar() {
        this(null, null);
    }

    public final boolean hasHintText() {
        List<Text> list = this.text;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((Text) it.next()).isTitleText()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public UiInfoOfCommonSearchBar(List<Text> list, List<Icon> list2) {
        this.text = list;
        this.icon = list2;
    }
}
