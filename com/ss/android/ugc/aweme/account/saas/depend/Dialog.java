package com.ss.android.ugc.aweme.account.saas.depend;

import X.C0VQL;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class Dialog implements Serializable {
    public static final C0VQL Companion = new Object() { // from class: X.0VQL
    };
    public final String btn;
    public final int btnType;
    public final String subTitle;
    public final String title;

    public final String getBtn() {
        return this.btn;
    }

    public final int getBtnType() {
        return this.btnType;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public Dialog() {
        this("账号已退出登录", "账号登录信息失效，请重新登录", "我知道了", 1);
    }

    public Dialog(String title, String subTitle, String btn, int i) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(btn, "btn");
        this.title = title;
        this.subTitle = subTitle;
        this.btn = btn;
        this.btnType = i;
    }
}
