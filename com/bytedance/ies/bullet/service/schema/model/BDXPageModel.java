package com.bytedance.ies.bullet.service.schema.model;

import X.C1535530px6;
import X.C1536640pyt;
import X.C1538270q1W;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.model.BDPageModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.OutAnimation;
import com.bytedance.ies.bullet.service.sdk.param.OutAnimationParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class BDXPageModel extends BDPageModel {
    public static final C1536640pyt Companion = new Object() { // from class: X.0pyt
    };
    public BooleanParam enableImmersionKeyboardControl;
    public BooleanParam enablePullToRefresh;
    public BooleanParam hideBack;
    public BooleanParam isAdjustPan;
    public StringParam nativeTriggerShowHideEvent;
    public OutAnimationParam needOutAnimation;
    public BooleanParam shouldFullScreen;
    public BooleanParam showKeyboard;
    public BooleanParam showMoreButton;
    public C1538270q1W softInputMode;
    public UIColorParam statusBarColor;
    public C1535530px6 statusFontDark;
    public IntegerParam titleBarStyle;
    public BooleanParam useWebviewTitle;

    public final BooleanParam getEnableImmersionKeyboardControl() {
        BooleanParam booleanParam = this.enableImmersionKeyboardControl;
        if (booleanParam != null) {
            return booleanParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("enableImmersionKeyboardControl");
        return null;
    }

    public final BooleanParam getEnablePullToRefresh() {
        BooleanParam booleanParam = this.enablePullToRefresh;
        if (booleanParam != null) {
            return booleanParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("enablePullToRefresh");
        return null;
    }

    public final BooleanParam getHideBack() {
        BooleanParam booleanParam = this.hideBack;
        if (booleanParam != null) {
            return booleanParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hideBack");
        return null;
    }

    public final StringParam getNativeTriggerShowHideEvent() {
        StringParam stringParam = this.nativeTriggerShowHideEvent;
        if (stringParam != null) {
            return stringParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("nativeTriggerShowHideEvent");
        return null;
    }

    public final OutAnimationParam getNeedOutAnimation() {
        OutAnimationParam outAnimationParam = this.needOutAnimation;
        if (outAnimationParam != null) {
            return outAnimationParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("needOutAnimation");
        return null;
    }

    public final BooleanParam getShouldFullScreen() {
        BooleanParam booleanParam = this.shouldFullScreen;
        if (booleanParam != null) {
            return booleanParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("shouldFullScreen");
        return null;
    }

    public final BooleanParam getShowKeyboard() {
        BooleanParam booleanParam = this.showKeyboard;
        if (booleanParam != null) {
            return booleanParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("showKeyboard");
        return null;
    }

    public final BooleanParam getShowMoreButton() {
        BooleanParam booleanParam = this.showMoreButton;
        if (booleanParam != null) {
            return booleanParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("showMoreButton");
        return null;
    }

    public final C1538270q1W getSoftInputMode() {
        C1538270q1W c1538270q1W = this.softInputMode;
        if (c1538270q1W != null) {
            return c1538270q1W;
        }
        Intrinsics.throwUninitializedPropertyAccessException("softInputMode");
        return null;
    }

    public final UIColorParam getStatusBarColor() {
        UIColorParam uIColorParam = this.statusBarColor;
        if (uIColorParam != null) {
            return uIColorParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("statusBarColor");
        return null;
    }

    public final C1535530px6 getStatusFontDark() {
        C1535530px6 c1535530px6 = this.statusFontDark;
        if (c1535530px6 != null) {
            return c1535530px6;
        }
        Intrinsics.throwUninitializedPropertyAccessException("statusFontDark");
        return null;
    }

    public final IntegerParam getTitleBarStyle() {
        IntegerParam integerParam = this.titleBarStyle;
        if (integerParam != null) {
            return integerParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("titleBarStyle");
        return null;
    }

    public final BooleanParam getUseWebviewTitle() {
        BooleanParam booleanParam = this.useWebviewTitle;
        if (booleanParam != null) {
            return booleanParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("useWebviewTitle");
        return null;
    }

    public final BooleanParam isAdjustPan() {
        BooleanParam booleanParam = this.isAdjustPan;
        if (booleanParam != null) {
            return booleanParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("isAdjustPan");
        return null;
    }

    public final void setAdjustPan(BooleanParam booleanParam) {
        Intrinsics.checkNotNullParameter(booleanParam, "<set-?>");
        this.isAdjustPan = booleanParam;
    }

    public final void setEnableImmersionKeyboardControl(BooleanParam booleanParam) {
        Intrinsics.checkNotNullParameter(booleanParam, "<set-?>");
        this.enableImmersionKeyboardControl = booleanParam;
    }

    public final void setEnablePullToRefresh(BooleanParam booleanParam) {
        Intrinsics.checkNotNullParameter(booleanParam, "<set-?>");
        this.enablePullToRefresh = booleanParam;
    }

    public final void setHideBack(BooleanParam booleanParam) {
        Intrinsics.checkNotNullParameter(booleanParam, "<set-?>");
        this.hideBack = booleanParam;
    }

    public final void setNativeTriggerShowHideEvent(StringParam stringParam) {
        Intrinsics.checkNotNullParameter(stringParam, "<set-?>");
        this.nativeTriggerShowHideEvent = stringParam;
    }

    public final void setNeedOutAnimation(OutAnimationParam outAnimationParam) {
        Intrinsics.checkNotNullParameter(outAnimationParam, "<set-?>");
        this.needOutAnimation = outAnimationParam;
    }

    public final void setShouldFullScreen(BooleanParam booleanParam) {
        Intrinsics.checkNotNullParameter(booleanParam, "<set-?>");
        this.shouldFullScreen = booleanParam;
    }

    public final void setShowKeyboard(BooleanParam booleanParam) {
        Intrinsics.checkNotNullParameter(booleanParam, "<set-?>");
        this.showKeyboard = booleanParam;
    }

    public final void setShowMoreButton(BooleanParam booleanParam) {
        Intrinsics.checkNotNullParameter(booleanParam, "<set-?>");
        this.showMoreButton = booleanParam;
    }

    public final void setSoftInputMode(C1538270q1W c1538270q1W) {
        Intrinsics.checkNotNullParameter(c1538270q1W, "<set-?>");
        this.softInputMode = c1538270q1W;
    }

    public final void setStatusBarColor(UIColorParam uIColorParam) {
        Intrinsics.checkNotNullParameter(uIColorParam, "<set-?>");
        this.statusBarColor = uIColorParam;
    }

    public final void setStatusFontDark(C1535530px6 c1535530px6) {
        Intrinsics.checkNotNullParameter(c1535530px6, "<set-?>");
        this.statusFontDark = c1535530px6;
    }

    public final void setTitleBarStyle(IntegerParam integerParam) {
        Intrinsics.checkNotNullParameter(integerParam, "<set-?>");
        this.titleBarStyle = integerParam;
    }

    public final void setUseWebviewTitle(BooleanParam booleanParam) {
        Intrinsics.checkNotNullParameter(booleanParam, "<set-?>");
        this.useWebviewTitle = booleanParam;
    }

    @Override // com.bytedance.ies.bullet.service.sdk.model.BDPageModel, com.bytedance.ies.bullet.service.schema.ISchemaModel
    public void initWithData(ISchemaData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        super.initWithData(schemaData);
        Boolean bool = Boolean.TRUE;
        setEnableImmersionKeyboardControl(new BooleanParam(schemaData, "enable_immersion_keyboard_control", bool));
        Boolean bool2 = Boolean.FALSE;
        setHideBack(new BooleanParam(schemaData, "hide_back", bool2));
        setAdjustPan(new BooleanParam(schemaData, "is_adjust_pan", bool));
        setNeedOutAnimation(new OutAnimationParam(schemaData, OutAnimation.AUTO));
        setShouldFullScreen(new BooleanParam(schemaData, "should_full_screen", bool2));
        setShowKeyboard(new BooleanParam(schemaData, "show_keyboard", bool2));
        setShowMoreButton(new BooleanParam(schemaData, "show_more_button", bool2));
        setSoftInputMode(new C1538270q1W(schemaData));
        setStatusBarColor(new UIColorParam(schemaData, "status_bar_color", null));
        setStatusFontDark(new C1535530px6(schemaData, "status_font_dark", null));
        setTitleBarStyle(new IntegerParam(schemaData, "title_bar_style", 0));
        setUseWebviewTitle(new BooleanParam(schemaData, "use_webview_title", bool));
        setNativeTriggerShowHideEvent(new StringParam(schemaData, "native_trigger_show_hide_event", "none"));
        setEnablePullToRefresh(new BooleanParam(schemaData, "enable_pull_down_refresh", bool2));
    }
}
