package com.ss.android.ugc.push.permission_dialog.pushnotification;

import X.C0X1P;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes19.dex */
public final class CommonPushContent extends BannerInfo {
    public final Function0<Unit> actionCallback;
    public final C0X1P builder;
    public final Function1<String, Unit> dismissCallback;
    public final Function0<Unit> showCallback;

    public final Function0<Unit> getActionCallback() {
        return this.actionCallback;
    }

    public final C0X1P getBuilder() {
        return this.builder;
    }

    public final Function1<String, Unit> getDismissCallback() {
        return this.dismissCallback;
    }

    public final Function0<Unit> getShowCallback() {
        return this.showCallback;
    }

    public CommonPushContent() {
        this(null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CommonPushContent(Function0<Unit> function0, Function0<Unit> function02, Function1<? super String, Unit> function1, C0X1P c0x1p) {
        this.showCallback = function0;
        this.actionCallback = function02;
        this.dismissCallback = function1;
        this.builder = c0x1p;
    }
}
