package com.bytedance.android.shopping.anchorv4.bottom;

import X.C325400CiV;
import X.C332350Cti;
import com.bytedance.android.ec.core.data.Action;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.VO;
import com.bytedance.android.shopping.anchorv4.dto.components.LynxCardComponent;
import com.bytedance.android.shopping.anchorv4.dto.components.TagsScrollBoxComponent;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BottomButtonVO implements Serializable {
    public static final C325400CiV Companion = new C325400CiV();

    @SerializedName("config")
    public final BottomButtonConfig bottomButtonConfig;
    public final Lazy bottomButtonMeta$delegate;

    @SerializedName("bottom_valid_height_ratio")
    public final Float bottomValidHeightRatio;
    public ComponentDTO component;

    @SerializedName("left_items")
    public final TagsScrollBoxComponent leftItems;

    @SerializedName("lynx_tip")
    public final LynxCardComponent lynxTip;

    @SerializedName("right_button_divider")
    public final Divider rightButtonDivider;

    @SerializedName("right_buttons")
    public final List<BottomButtonElement> rightButtons;

    @SerializedName("right_buttons_small_mode")
    public final List<BottomButtonElement> rightButtonsSmallMode;
    public Action<C332350Cti> showSkuAction;

    @SerializedName("supermarket")
    public final LynxCardComponent superMarketVO;

    @SerializedName("tip")
    public final TextWithOneIconElement tipVO;

    public final BottomButtonVO copy(TagsScrollBoxComponent tagsScrollBoxComponent, List<BottomButtonElement> list, List<BottomButtonElement> list2, Divider divider, TextWithOneIconElement textWithOneIconElement, LynxCardComponent lynxCardComponent, LynxCardComponent lynxCardComponent2, Float f, BottomButtonConfig bottomButtonConfig, Action<C332350Cti> action, ComponentDTO componentDTO) {
        return new BottomButtonVO(tagsScrollBoxComponent, list, list2, divider, textWithOneIconElement, lynxCardComponent, lynxCardComponent2, f, bottomButtonConfig, action, componentDTO);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BottomButtonVO)) {
            return false;
        }
        BottomButtonVO bottomButtonVO = (BottomButtonVO) obj;
        return Intrinsics.areEqual(this.leftItems, bottomButtonVO.leftItems) && Intrinsics.areEqual(this.rightButtons, bottomButtonVO.rightButtons) && Intrinsics.areEqual(this.rightButtonsSmallMode, bottomButtonVO.rightButtonsSmallMode) && Intrinsics.areEqual(this.rightButtonDivider, bottomButtonVO.rightButtonDivider) && Intrinsics.areEqual(this.tipVO, bottomButtonVO.tipVO) && Intrinsics.areEqual(this.lynxTip, bottomButtonVO.lynxTip) && Intrinsics.areEqual(this.superMarketVO, bottomButtonVO.superMarketVO) && Intrinsics.areEqual((Object) this.bottomValidHeightRatio, (Object) bottomButtonVO.bottomValidHeightRatio) && Intrinsics.areEqual(this.bottomButtonConfig, bottomButtonVO.bottomButtonConfig) && Intrinsics.areEqual(this.showSkuAction, bottomButtonVO.showSkuAction) && Intrinsics.areEqual(this.component, bottomButtonVO.component);
    }

    public int hashCode() {
        TagsScrollBoxComponent tagsScrollBoxComponent = this.leftItems;
        int iHashCode = (tagsScrollBoxComponent == null ? 0 : tagsScrollBoxComponent.hashCode()) * 31;
        List<BottomButtonElement> list = this.rightButtons;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<BottomButtonElement> list2 = this.rightButtonsSmallMode;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Divider divider = this.rightButtonDivider;
        int iHashCode4 = (iHashCode3 + (divider == null ? 0 : divider.hashCode())) * 31;
        TextWithOneIconElement textWithOneIconElement = this.tipVO;
        int iHashCode5 = (iHashCode4 + (textWithOneIconElement == null ? 0 : textWithOneIconElement.hashCode())) * 31;
        LynxCardComponent lynxCardComponent = this.lynxTip;
        int iHashCode6 = (iHashCode5 + (lynxCardComponent == null ? 0 : lynxCardComponent.hashCode())) * 31;
        LynxCardComponent lynxCardComponent2 = this.superMarketVO;
        int iHashCode7 = (iHashCode6 + (lynxCardComponent2 == null ? 0 : lynxCardComponent2.hashCode())) * 31;
        Float f = this.bottomValidHeightRatio;
        int iHashCode8 = (iHashCode7 + (f == null ? 0 : f.hashCode())) * 31;
        BottomButtonConfig bottomButtonConfig = this.bottomButtonConfig;
        int iHashCode9 = (iHashCode8 + (bottomButtonConfig == null ? 0 : bottomButtonConfig.hashCode())) * 31;
        Action<C332350Cti> action = this.showSkuAction;
        int iHashCode10 = (iHashCode9 + (action == null ? 0 : action.hashCode())) * 31;
        ComponentDTO componentDTO = this.component;
        return iHashCode10 + (componentDTO != null ? componentDTO.hashCode() : 0);
    }

    public String toString() {
        return "BottomButtonVO(leftItems=" + this.leftItems + ", rightButtons=" + this.rightButtons + ", rightButtonsSmallMode=" + this.rightButtonsSmallMode + ", rightButtonDivider=" + this.rightButtonDivider + ", tipVO=" + this.tipVO + ", lynxTip=" + this.lynxTip + ", superMarketVO=" + this.superMarketVO + ", bottomValidHeightRatio=" + this.bottomValidHeightRatio + ", bottomButtonConfig=" + this.bottomButtonConfig + ", showSkuAction=" + this.showSkuAction + ", component=" + this.component + ')';
    }

    public final BottomButtonConfig getBottomButtonConfig() {
        return this.bottomButtonConfig;
    }

    public final Float getBottomValidHeightRatio() {
        return this.bottomValidHeightRatio;
    }

    public final ComponentDTO getComponent() {
        return this.component;
    }

    public final TagsScrollBoxComponent getLeftItems() {
        return this.leftItems;
    }

    public final LynxCardComponent getLynxTip() {
        return this.lynxTip;
    }

    public final Divider getRightButtonDivider() {
        return this.rightButtonDivider;
    }

    public final List<BottomButtonElement> getRightButtons() {
        return this.rightButtons;
    }

    public final List<BottomButtonElement> getRightButtonsSmallMode() {
        return this.rightButtonsSmallMode;
    }

    public final Action<C332350Cti> getShowSkuAction() {
        return this.showSkuAction;
    }

    public final LynxCardComponent getSuperMarketVO() {
        return this.superMarketVO;
    }

    public final TextWithOneIconElement getTipVO() {
        return this.tipVO;
    }

    public final BottomButtonMeta getBottomButtonMetaValue() {
        return getBottomButtonMeta();
    }

    public BottomButtonVO() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    public final BottomButtonMeta getBottomButtonMeta() {
        return (BottomButtonMeta) this.bottomButtonMeta$delegate.getValue();
    }

    public final TextWithOneIconElement getAddCartComponent() {
        List<TextWithOneIconElement> buttonList;
        TagsScrollBoxComponent tagsScrollBoxComponent = this.leftItems;
        if (tagsScrollBoxComponent != null && (buttonList = tagsScrollBoxComponent.getButtonList()) != null) {
            for (TextWithOneIconElement textWithOneIconElement : buttonList) {
                if (Intrinsics.areEqual(textWithOneIconElement.getElementId(), "购物车")) {
                    return textWithOneIconElement;
                }
            }
            return null;
        }
        return null;
    }

    public final void setComponent(ComponentDTO componentDTO) {
        this.component = componentDTO;
    }

    public final void setShowSkuAction(Action<C332350Cti> action) {
        this.showSkuAction = action;
    }

    public BottomButtonVO(TagsScrollBoxComponent tagsScrollBoxComponent, List<BottomButtonElement> list, List<BottomButtonElement> list2, Divider divider, TextWithOneIconElement textWithOneIconElement, LynxCardComponent lynxCardComponent, LynxCardComponent lynxCardComponent2, Float f, BottomButtonConfig bottomButtonConfig, Action<C332350Cti> action, ComponentDTO componentDTO) {
        this.leftItems = tagsScrollBoxComponent;
        this.rightButtons = list;
        this.rightButtonsSmallMode = list2;
        this.rightButtonDivider = divider;
        this.tipVO = textWithOneIconElement;
        this.lynxTip = lynxCardComponent;
        this.superMarketVO = lynxCardComponent2;
        this.bottomValidHeightRatio = f;
        this.bottomButtonConfig = bottomButtonConfig;
        this.showSkuAction = action;
        this.component = componentDTO;
        this.bottomButtonMeta$delegate = LazyKt__LazyJVMKt.lazy(new Function0<BottomButtonMeta>() { // from class: com.bytedance.android.shopping.anchorv4.bottom.BottomButtonVO$bottomButtonMeta$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ BottomButtonMeta invoke() {
                JsonObject meta;
                C325400CiV c325400CiV = BottomButtonVO.Companion;
                ComponentDTO component = this.this$0.getComponent();
                c325400CiV.getClass();
                if (component != null) {
                    try {
                        VO vo = component.getVo();
                        if (vo != null) {
                            meta = vo.getMeta();
                        } else {
                            meta = null;
                        }
                        return (BottomButtonMeta) GsonUtil.fromJson(meta, BottomButtonMeta.class);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.bot.bot15", "pamet1", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                return null;
            }
        });
    }
}
