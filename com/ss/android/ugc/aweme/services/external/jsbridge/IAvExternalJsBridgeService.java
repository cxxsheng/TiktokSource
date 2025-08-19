package com.ss.android.ugc.aweme.services.external.jsbridge;

import android.app.Activity;
import android.content.Context;
import java.lang.ref.WeakReference;

/* loaded from: classes5.dex */
public interface IAvExternalJsBridgeService {
    boolean checkActivityIsActive(Activity activity);

    IToolExternalOpenMethod getRecordOpenMethod(WeakReference<Context> weakReference);

    void openCameraPositionDetail(Context context, String str, String str2, String str3, String str4, String str5);
}
