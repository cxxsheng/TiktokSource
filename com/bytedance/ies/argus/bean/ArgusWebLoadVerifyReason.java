package com.bytedance.ies.argus.bean;

import X.InterfaceC1524270pew;

/* loaded from: classes26.dex */
public enum ArgusWebLoadVerifyReason implements InterfaceC1524270pew {
    BLACK_PROTOCOL(-1, "hit black protocol"),
    BLACK_URL_REG(-2, "hit black url reg"),
    HIT_SEC_LINK_SCENE(-5, "container context's secLinkScene is"),
    FORCE_TO_HTTPS(-6, "domain in share cookie list and use http is forbidden"),
    WHITE_URL(1, "hit white url"),
    ALREADY_SEC_LINK_PAGE(2, "already secLink page"),
    REWRITE_BY_SEC_LINK(3, "rewrite by secLink"),
    PASS_BY_SEC_LINK_SERVER(4, "pass by secLink server"),
    HAS_TRIGGER_CHECK(5, "has triggered checked"),
    REDIRECT_LAST_URL_IS_SEC_LINK_PAGE(6, "redirect last url is secLink page"),
    RELOAD_SEC_URL(7, "reload sec url"),
    REDIRECT_REWRITE_URL(8, "redirect rewrite url, will trigger reload"),
    NO_SEC_LINK_SCENE(9, "no secLink scene"),
    SEC_LINK_HANDLER_IS_NULL(1001, "secLinkHandler is null"),
    SEC_LINK_VERIFY_MODE_NOT_ENABLE(1002, "secLinkVerifyMode not enable");

    public final int code;
    public final String strValue;

    @Override // X.InterfaceC1524270pew
    public int getCode() {
        return this.code;
    }

    @Override // X.InterfaceC1524270pew
    public String getStrValue() {
        return this.strValue;
    }

    ArgusWebLoadVerifyReason(int i, String str) {
        this.code = i;
        this.strValue = str;
    }
}
