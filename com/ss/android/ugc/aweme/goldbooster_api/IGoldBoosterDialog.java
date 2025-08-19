package com.ss.android.ugc.aweme.goldbooster_api;

import X.C0WJ2;
import android.app.Activity;
import com.ss.android.ugc.aweme.goldbooster_api.model.DialogCloseWay;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes19.dex */
public interface IGoldBoosterDialog {
    C0WJ2 getCurrentDialogInfo();

    Object getPublishPermissionDialogExtConfig();

    void mobClickFailureEvent(String str, String str2, String str3, C0WJ2 c0wj2);

    void mobClickSuccessEvent(String str, String str2, C0WJ2 c0wj2);

    void mobCloseEvent(DialogCloseWay dialogCloseWay, C0WJ2 c0wj2);

    void mobRequestFailureEvent(Integer num, String str, String str2, C0WJ2 c0wj2, boolean z);

    void mobRequestSuccessEvent(long j, Integer num, String str, String str2, C0WJ2 c0wj2, boolean z);

    void mobResourceFailureEvent(String str, String str2, C0WJ2 c0wj2);

    void mobResourceSuccessEvent(long j, String str, C0WJ2 c0wj2);

    void mobShowFailureEvent(String str, C0WJ2 c0wj2, boolean z);

    void mobShowSuccessEvent(C0WJ2 c0wj2, Integer num, boolean z);

    void mobTriggerEvent(String str, C0WJ2 c0wj2, boolean z);

    void tryShowRetentionDialog(Activity activity, int i, String str, String str2, Function1<? super Integer, Unit> function1);
}
