package com.bytedance.android.shopping.anchorv4.dto.elements;

import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.Background;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.base.Link;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TextWithOneIconElement implements Serializable {

    @SerializedName("action")
    public Action action;

    @SerializedName("align_strategy")
    public final int alignStrategy;

    @SerializedName("background")
    public final Background background;

    @SerializedName("button_type")
    public final int buttonType;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public TextElement content;

    @SerializedName("content_description")
    public final String contentDescription;

    @SerializedName("content_v2")
    public List<TextElement> contentV2;

    @SerializedName("element_id")
    public final String elementId;

    @SerializedName("half_alpha_action")
    public final Boolean halfAlphaAction;

    @SerializedName("icon")
    public final ImageModel icon;

    @SerializedName("link")
    public final Link link;

    @SerializedName("show_first_screen")
    public final boolean showFirstScreen;

    @SerializedName("space")
    public final int space;

    @SerializedName("states")
    public List<TextWithOneIconElement> states;

    @SerializedName("status_id")
    public final String statusId;

    @SerializedName("tag")
    public final String tag;

    public final TextWithOneIconElement copy(Action action, Background background, ImageModel imageModel, TextElement textElement, List<TextElement> list, int i, int i2, Boolean bool, Link link, int i3, String str, List<TextWithOneIconElement> list2, String str2, String str3, boolean z, String str4) {
        return new TextWithOneIconElement(action, background, imageModel, textElement, list, i, i2, bool, link, i3, str, list2, str2, str3, z, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextWithOneIconElement)) {
            return false;
        }
        TextWithOneIconElement textWithOneIconElement = (TextWithOneIconElement) obj;
        return Intrinsics.areEqual(this.action, textWithOneIconElement.action) && Intrinsics.areEqual(this.background, textWithOneIconElement.background) && Intrinsics.areEqual(this.icon, textWithOneIconElement.icon) && Intrinsics.areEqual(this.content, textWithOneIconElement.content) && Intrinsics.areEqual(this.contentV2, textWithOneIconElement.contentV2) && this.buttonType == textWithOneIconElement.buttonType && this.alignStrategy == textWithOneIconElement.alignStrategy && Intrinsics.areEqual(this.halfAlphaAction, textWithOneIconElement.halfAlphaAction) && Intrinsics.areEqual(this.link, textWithOneIconElement.link) && this.space == textWithOneIconElement.space && Intrinsics.areEqual(this.statusId, textWithOneIconElement.statusId) && Intrinsics.areEqual(this.states, textWithOneIconElement.states) && Intrinsics.areEqual(this.tag, textWithOneIconElement.tag) && Intrinsics.areEqual(this.contentDescription, textWithOneIconElement.contentDescription) && this.showFirstScreen == textWithOneIconElement.showFirstScreen && Intrinsics.areEqual(this.elementId, textWithOneIconElement.elementId);
    }

    public int hashCode() {
        Action action = this.action;
        int iHashCode = (action == null ? 0 : action.hashCode()) * 31;
        Background background = this.background;
        int iHashCode2 = (iHashCode + (background == null ? 0 : background.hashCode())) * 31;
        ImageModel imageModel = this.icon;
        int iHashCode3 = (iHashCode2 + (imageModel == null ? 0 : imageModel.hashCode())) * 31;
        TextElement textElement = this.content;
        int iHashCode4 = (iHashCode3 + (textElement == null ? 0 : textElement.hashCode())) * 31;
        List<TextElement> list = this.contentV2;
        int iHashCode5 = (((((iHashCode4 + (list == null ? 0 : list.hashCode())) * 31) + this.buttonType) * 31) + this.alignStrategy) * 31;
        Boolean bool = this.halfAlphaAction;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Link link = this.link;
        int iHashCode7 = (((iHashCode6 + (link == null ? 0 : link.hashCode())) * 31) + this.space) * 31;
        String str = this.statusId;
        int iHashCode8 = (iHashCode7 + (str == null ? 0 : str.hashCode())) * 31;
        List<TextWithOneIconElement> list2 = this.states;
        int iHashCode9 = (iHashCode8 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.tag;
        int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.contentDescription;
        int iHashCode11 = (((iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.showFirstScreen ? 1231 : 1237)) * 31;
        String str4 = this.elementId;
        return iHashCode11 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "TextWithOneIconElement(action=" + this.action + ", background=" + this.background + ", icon=" + this.icon + ", content=" + this.content + ", contentV2=" + this.contentV2 + ", buttonType=" + this.buttonType + ", alignStrategy=" + this.alignStrategy + ", halfAlphaAction=" + this.halfAlphaAction + ", link=" + this.link + ", space=" + this.space + ", statusId=" + this.statusId + ", states=" + this.states + ", tag=" + this.tag + ", contentDescription=" + this.contentDescription + ", showFirstScreen=" + this.showFirstScreen + ", elementId=" + this.elementId + ')';
    }

    public final Action getAction() {
        return this.action;
    }

    public final int getAlignStrategy() {
        return this.alignStrategy;
    }

    public final Background getBackground() {
        return this.background;
    }

    public final int getButtonType() {
        return this.buttonType;
    }

    public final TextElement getContent() {
        return this.content;
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final List<TextElement> getContentV2() {
        return this.contentV2;
    }

    public final String getElementId() {
        return this.elementId;
    }

    public final Boolean getHalfAlphaAction() {
        return this.halfAlphaAction;
    }

    public final ImageModel getIcon() {
        return this.icon;
    }

    public final Link getLink() {
        return this.link;
    }

    public final boolean getShowFirstScreen() {
        return this.showFirstScreen;
    }

    public final int getSpace() {
        return this.space;
    }

    public final List<TextWithOneIconElement> getStates() {
        return this.states;
    }

    public final String getStatusId() {
        return this.statusId;
    }

    public final String getTag() {
        return this.tag;
    }

    public TextWithOneIconElement() {
        this(null, null, null, null, null, 0, 1, null, null, 0, null, null, null, null, true, null);
    }

    public final void setAction(Action action) {
        this.action = action;
    }

    public final void setContent(TextElement textElement) {
        this.content = textElement;
    }

    public final void setContentV2(List<TextElement> list) {
        this.contentV2 = list;
    }

    public final void setStates(List<TextWithOneIconElement> list) {
        this.states = list;
    }

    public final TextWithOneIconElement findStatus(String statusId) {
        Object next;
        Intrinsics.checkNotNullParameter(statusId, "statusId");
        if (Intrinsics.areEqual(this.statusId, statusId)) {
            return this;
        }
        List<TextWithOneIconElement> list = this.states;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((TextWithOneIconElement) next).statusId, statusId)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            TextWithOneIconElement textWithOneIconElement = (TextWithOneIconElement) next;
            if (textWithOneIconElement != null) {
                ArrayList arrayList = new ArrayList();
                List<TextWithOneIconElement> list2 = this.states;
                if (list2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list2) {
                        if (!Intrinsics.areEqual(((TextWithOneIconElement) obj).statusId, statusId)) {
                            arrayList2.add(obj);
                        }
                    }
                    arrayList.addAll(arrayList2);
                }
                arrayList.add(this);
                textWithOneIconElement.states = arrayList;
                return textWithOneIconElement;
            }
        }
        return null;
    }

    public TextWithOneIconElement(Action action, Background background, ImageModel imageModel, TextElement textElement, List<TextElement> list, int i, int i2, Boolean bool, Link link, int i3, String str, List<TextWithOneIconElement> list2, String str2, String str3, boolean z, String str4) {
        this.action = action;
        this.background = background;
        this.icon = imageModel;
        this.content = textElement;
        this.contentV2 = list;
        this.buttonType = i;
        this.alignStrategy = i2;
        this.halfAlphaAction = bool;
        this.link = link;
        this.space = i3;
        this.statusId = str;
        this.states = list2;
        this.tag = str2;
        this.contentDescription = str3;
        this.showFirstScreen = z;
        this.elementId = str4;
    }
}
