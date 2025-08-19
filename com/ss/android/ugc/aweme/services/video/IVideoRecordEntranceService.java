package com.ss.android.ugc.aweme.services.video;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.ss.android.ugc.aweme.services.composer.common.Creation;

/* loaded from: classes5.dex */
public interface IVideoRecordEntranceService {
    void notifyToolPermissionActivity(Context context, Intent intent, boolean z, boolean z2, boolean z3);

    void notifyToolPermissionActivityWithComposer(Context context, Intent intent, Creation creation, boolean z, boolean z2, boolean z3);

    void startChangeBanMusicEditActivity(Context context, Intent intent);

    void startScanPermissionActivity(Context context, Intent intent);

    void startSuperEntranceRecordActivity(Activity activity, Intent intent);

    void startToolPermissionActivity(Activity activity, Intent intent);

    void startToolPermissionActivity(Activity activity, Intent intent, boolean z, boolean z2, boolean z3);

    void startToolPermissionActivity(Context context, Intent intent);

    void startToolPermissionActivityWithComposer(Activity activity, Intent intent, Creation creation);

    void startToolPermissionActivityWithComposer(Activity activity, Intent intent, Creation creation, boolean z, boolean z2, boolean z3);

    void startToolPermissionActivityWithComposer(Context context, Intent intent, Creation creation);
}
