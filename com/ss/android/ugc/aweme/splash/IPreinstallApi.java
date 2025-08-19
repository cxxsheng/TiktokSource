package com.ss.android.ugc.aweme.splash;

import android.content.Context;
import android.content.Intent;
import com.ss.android.ugc.aweme.lego.LegoTask;

/* loaded from: classes3.dex */
public interface IPreinstallApi {
    LegoTask createZoinSoTask();

    void inceptionClassLoader(Context context, ClassLoader classLoader);

    boolean isNeedToDecodedSoByZoin(Context context);

    void startPermissionActivity(Context context);

    void startPermissionActivityFromDeepLink(Context context, Intent intent);

    void startPermissionActivityWithIntent(Context context, Intent intent);
}
