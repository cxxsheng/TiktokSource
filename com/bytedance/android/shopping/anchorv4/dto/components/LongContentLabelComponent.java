package com.bytedance.android.shopping.anchorv4.dto.components;

import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.Background;
import com.bytedance.android.shopping.anchorv4.dto.base.ShowEvent;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public class LongContentLabelComponent implements Serializable {

    @SerializedName("action")
    public Action action;

    @SerializedName("align_strategy")
    public int alignStrategy;

    @SerializedName("background")
    public final Background background;

    @SerializedName("head_buttons")
    public TagsScrollBoxComponent headButtons;

    @SerializedName("head_coupon_buttons")
    public final MultiCouponButtonComponent headCouponButtons;

    @SerializedName("head_labels")
    public final MultiGradientTextWithIconsComponent headLabels;

    @SerializedName("is_hide")
    public Boolean isHide;

    @SerializedName("lynx_air_card")
    public final LynxAirCardComponent lynxAirCard;

    @SerializedName("lynx_card")
    public final LynxCardComponent lynxCard;

    @SerializedName("show_event")
    public final List<ShowEvent> showEvent;

    @SerializedName("states")
    public final List<LongContentLabelComponent> states;

    @SerializedName("status_id")
    public final String statusId;

    @SerializedName("tag")
    public final String tag;

    @SerializedName("tail_buttons")
    public final TagsScrollBoxComponent tailButtons;

    public final Action getAction() {
        return this.action;
    }

    public final int getAlignStrategy() {
        return this.alignStrategy;
    }

    public final Background getBackground() {
        return this.background;
    }

    public final TagsScrollBoxComponent getHeadButtons() {
        return this.headButtons;
    }

    public final MultiCouponButtonComponent getHeadCouponButtons() {
        return this.headCouponButtons;
    }

    public final MultiGradientTextWithIconsComponent getHeadLabels() {
        return this.headLabels;
    }

    public final LynxAirCardComponent getLynxAirCard() {
        return this.lynxAirCard;
    }

    public final LynxCardComponent getLynxCard() {
        return this.lynxCard;
    }

    public final List<ShowEvent> getShowEvent() {
        return this.showEvent;
    }

    public final List<LongContentLabelComponent> getStates() {
        return this.states;
    }

    public final String getStatusId() {
        return this.statusId;
    }

    public final String getTag() {
        return this.tag;
    }

    public final TagsScrollBoxComponent getTailButtons() {
        return this.tailButtons;
    }

    public final Boolean isHide() {
        return this.isHide;
    }

    public LongContentLabelComponent() {
        this(null, null, null, null, null, null, 0, null, null, null, null, null, null, Boolean.FALSE);
    }

    public final void setAction(Action action) {
        this.action = action;
    }

    public final void setAlignStrategy(int i) {
        this.alignStrategy = i;
    }

    public final void setHeadButtons(TagsScrollBoxComponent tagsScrollBoxComponent) {
        this.headButtons = tagsScrollBoxComponent;
    }

    public final void setHide(Boolean bool) {
        this.isHide = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LongContentLabelComponent(Action action, TagsScrollBoxComponent tagsScrollBoxComponent, MultiCouponButtonComponent multiCouponButtonComponent, MultiGradientTextWithIconsComponent multiGradientTextWithIconsComponent, TagsScrollBoxComponent tagsScrollBoxComponent2, Background background, int i, String str, List<? extends LongContentLabelComponent> list, List<ShowEvent> list2, LynxCardComponent lynxCardComponent, LynxAirCardComponent lynxAirCardComponent, String str2, Boolean bool) {
        this.action = action;
        this.headButtons = tagsScrollBoxComponent;
        this.headCouponButtons = multiCouponButtonComponent;
        this.headLabels = multiGradientTextWithIconsComponent;
        this.tailButtons = tagsScrollBoxComponent2;
        this.background = background;
        this.alignStrategy = i;
        this.statusId = str;
        this.states = list;
        this.showEvent = list2;
        this.lynxCard = lynxCardComponent;
        this.lynxAirCard = lynxAirCardComponent;
        this.tag = str2;
        this.isHide = bool;
    }
}
