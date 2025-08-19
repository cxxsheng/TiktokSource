package com.bytedance.ies.bullet.service.sdk.model;

import X.C1535530px6;
import X.C1540110q4U;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.NavBtnType;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class BDPageModel implements ISchemaModel {
    public BooleanParam hideNavBar;
    public BooleanParam hideStatusBar;
    public UIColorParam navBarColor;
    public C1540110q4U navBtnType;
    public BooleanParam showCloseall;
    public UIColorParam statusBarBgColor;
    public C1535530px6 statusFontMode;
    public BooleanParam supportExchangeTheme;
    public StringParam title;
    public UIColorParam titleColor;
    public BooleanParam transStatusBar;

    public final BooleanParam getHideNavBar() {
        BooleanParam booleanParam = this.hideNavBar;
        if (booleanParam != null) {
            return booleanParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hideNavBar");
        return null;
    }

    public final BooleanParam getHideStatusBar() {
        BooleanParam booleanParam = this.hideStatusBar;
        if (booleanParam != null) {
            return booleanParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hideStatusBar");
        return null;
    }

    public final UIColorParam getNavBarColor() {
        UIColorParam uIColorParam = this.navBarColor;
        if (uIColorParam != null) {
            return uIColorParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navBarColor");
        return null;
    }

    public final C1540110q4U getNavBtnType() {
        C1540110q4U c1540110q4U = this.navBtnType;
        if (c1540110q4U != null) {
            return c1540110q4U;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navBtnType");
        return null;
    }

    public final BooleanParam getShowCloseall() {
        BooleanParam booleanParam = this.showCloseall;
        if (booleanParam != null) {
            return booleanParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("showCloseall");
        return null;
    }

    public final UIColorParam getStatusBarBgColor() {
        UIColorParam uIColorParam = this.statusBarBgColor;
        if (uIColorParam != null) {
            return uIColorParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("statusBarBgColor");
        return null;
    }

    public final C1535530px6 getStatusFontMode() {
        C1535530px6 c1535530px6 = this.statusFontMode;
        if (c1535530px6 != null) {
            return c1535530px6;
        }
        Intrinsics.throwUninitializedPropertyAccessException("statusFontMode");
        return null;
    }

    public final BooleanParam getSupportExchangeTheme() {
        BooleanParam booleanParam = this.supportExchangeTheme;
        if (booleanParam != null) {
            return booleanParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("supportExchangeTheme");
        return null;
    }

    public final StringParam getTitle() {
        StringParam stringParam = this.title;
        if (stringParam != null) {
            return stringParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_TITLE);
        return null;
    }

    public final UIColorParam getTitleColor() {
        UIColorParam uIColorParam = this.titleColor;
        if (uIColorParam != null) {
            return uIColorParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("titleColor");
        return null;
    }

    public final BooleanParam getTransStatusBar() {
        BooleanParam booleanParam = this.transStatusBar;
        if (booleanParam != null) {
            return booleanParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("transStatusBar");
        return null;
    }

    public final void setHideNavBar(BooleanParam booleanParam) {
        Intrinsics.checkNotNullParameter(booleanParam, "<set-?>");
        this.hideNavBar = booleanParam;
    }

    public final void setHideStatusBar(BooleanParam booleanParam) {
        Intrinsics.checkNotNullParameter(booleanParam, "<set-?>");
        this.hideStatusBar = booleanParam;
    }

    public final void setNavBarColor(UIColorParam uIColorParam) {
        Intrinsics.checkNotNullParameter(uIColorParam, "<set-?>");
        this.navBarColor = uIColorParam;
    }

    public final void setNavBtnType(C1540110q4U c1540110q4U) {
        Intrinsics.checkNotNullParameter(c1540110q4U, "<set-?>");
        this.navBtnType = c1540110q4U;
    }

    public final void setShowCloseall(BooleanParam booleanParam) {
        Intrinsics.checkNotNullParameter(booleanParam, "<set-?>");
        this.showCloseall = booleanParam;
    }

    public final void setStatusBarBgColor(UIColorParam uIColorParam) {
        Intrinsics.checkNotNullParameter(uIColorParam, "<set-?>");
        this.statusBarBgColor = uIColorParam;
    }

    public final void setStatusFontMode(C1535530px6 c1535530px6) {
        Intrinsics.checkNotNullParameter(c1535530px6, "<set-?>");
        this.statusFontMode = c1535530px6;
    }

    public final void setSupportExchangeTheme(BooleanParam booleanParam) {
        Intrinsics.checkNotNullParameter(booleanParam, "<set-?>");
        this.supportExchangeTheme = booleanParam;
    }

    public final void setTitle(StringParam stringParam) {
        Intrinsics.checkNotNullParameter(stringParam, "<set-?>");
        this.title = stringParam;
    }

    public final void setTitleColor(UIColorParam uIColorParam) {
        Intrinsics.checkNotNullParameter(uIColorParam, "<set-?>");
        this.titleColor = uIColorParam;
    }

    public final void setTransStatusBar(BooleanParam booleanParam) {
        Intrinsics.checkNotNullParameter(booleanParam, "<set-?>");
        this.transStatusBar = booleanParam;
    }

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaModel
    public void initWithData(ISchemaData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        Boolean bool = Boolean.FALSE;
        setHideNavBar(new BooleanParam(schemaData, "hide_nav_bar", bool));
        setHideStatusBar(new BooleanParam(schemaData, "hide_status_bar", bool));
        setNavBarColor(new UIColorParam(schemaData, "nav_bar_color", null));
        setNavBtnType(new C1540110q4U(schemaData, NavBtnType.NONE));
        setShowCloseall(new BooleanParam(schemaData, "show_closeall", bool));
        setStatusBarBgColor(new UIColorParam(schemaData, "status_bar_bg_color", null));
        setStatusFontMode(new C1535530px6(schemaData, "status_font_mode", null));
        setTitle(new StringParam(schemaData, MiPushMessage.KEY_TITLE, null));
        setTitleColor(new UIColorParam(schemaData, "title_color", null));
        setTransStatusBar(new BooleanParam(schemaData, "trans_status_bar", bool));
        setSupportExchangeTheme(new BooleanParam(schemaData, "support_exchange_theme", bool));
    }
}
