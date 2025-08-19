package com.bytedance.android.shopping.anchorv4.dto.elements;

import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.Background;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class IconsWithSpaceElement implements Serializable {

    @SerializedName("action")
    public final Action action;

    @SerializedName("background")
    public final Background background;

    @SerializedName("icon_list")
    public final List<ImageModel> iconList;

    @SerializedName("space")
    public final int space;

    @SerializedName("states")
    public final List<IconsWithSpaceElement> states;

    @SerializedName("status_id")
    public final String statusId;

    public final IconsWithSpaceElement copy(Background background, Action action, int i, List<ImageModel> list, String str, List<IconsWithSpaceElement> list2) {
        return new IconsWithSpaceElement(background, action, i, list, str, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IconsWithSpaceElement)) {
            return false;
        }
        IconsWithSpaceElement iconsWithSpaceElement = (IconsWithSpaceElement) obj;
        return Intrinsics.areEqual(this.background, iconsWithSpaceElement.background) && Intrinsics.areEqual(this.action, iconsWithSpaceElement.action) && this.space == iconsWithSpaceElement.space && Intrinsics.areEqual(this.iconList, iconsWithSpaceElement.iconList) && Intrinsics.areEqual(this.statusId, iconsWithSpaceElement.statusId) && Intrinsics.areEqual(this.states, iconsWithSpaceElement.states);
    }

    public int hashCode() {
        Background background = this.background;
        int iHashCode = (background == null ? 0 : background.hashCode()) * 31;
        Action action = this.action;
        int iHashCode2 = (((iHashCode + (action == null ? 0 : action.hashCode())) * 31) + this.space) * 31;
        List<ImageModel> list = this.iconList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.statusId;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        List<IconsWithSpaceElement> list2 = this.states;
        return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IconsWithSpaceElement(background=");
        sb.append(this.background);
        sb.append(", action=");
        sb.append(this.action);
        sb.append(", space=");
        sb.append(this.space);
        sb.append(", iconList=");
        sb.append(this.iconList);
        sb.append(", statusId=");
        sb.append(this.statusId);
        sb.append(", states=");
        sb.append(this.states);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Action getAction() {
        return this.action;
    }

    public final Background getBackground() {
        return this.background;
    }

    public final List<ImageModel> getIconList() {
        return this.iconList;
    }

    public final int getSpace() {
        return this.space;
    }

    public final List<IconsWithSpaceElement> getStates() {
        return this.states;
    }

    public final String getStatusId() {
        return this.statusId;
    }

    public IconsWithSpaceElement() {
        this(null, null, 0, null, null, null);
    }

    public final IconsWithSpaceElement findStatus(String statusId) {
        Intrinsics.checkNotNullParameter(statusId, "statusId");
        if (Intrinsics.areEqual(this.statusId, statusId)) {
            return this;
        }
        List<IconsWithSpaceElement> list = this.states;
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((IconsWithSpaceElement) next).statusId, statusId)) {
                obj = next;
                break;
            }
        }
        return (IconsWithSpaceElement) obj;
    }

    public IconsWithSpaceElement(Background background, Action action, int i, List<ImageModel> list, String str, List<IconsWithSpaceElement> list2) {
        this.background = background;
        this.action = action;
        this.space = i;
        this.iconList = list;
        this.statusId = str;
        this.states = list2;
    }
}
