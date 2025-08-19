package com.ss.android.ugc.aweme.im.service.sessionlist;

import X.C1F6J;
import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes47.dex */
public interface IEcommerceSessionService extends IBusinessSessionProxy {
    public static final C1F6J Companion = new Object() { // from class: X.1F6J
    };

    void getGoodsSchema(Function1<? super String, Unit> function1);

    void showPrivacyDialog(Context context, String str);
}
