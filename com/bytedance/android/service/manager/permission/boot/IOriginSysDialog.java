package com.bytedance.android.service.manager.permission.boot;

import android.app.Activity;
import com.bytedance.common.push.interfaze.RequestResultCallback;

/* loaded from: classes3.dex */
public interface IOriginSysDialog extends RequestResultCallback {
    void showOriginSysDialog(Activity activity, IOriginSysDialogShowResultCallback iOriginSysDialogShowResultCallback);
}
