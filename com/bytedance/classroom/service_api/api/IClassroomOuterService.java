package com.bytedance.classroom.service_api.api;

import X.C1HMZ;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.bytedance.classroom.classroom_base.router.model.abs.AbsClassroomRouterParam;
import com.bytedance.classroom.hostapi.IHostService;

/* loaded from: classes46.dex */
public interface IClassroomOuterService {
    void handleByteSyncMessage(byte[] bArr, String str, String str2, long j);

    void init(IHostService iHostService);

    boolean isInClassroomPage();

    boolean isInitialized();

    void open(Context context, AbsClassroomRouterParam absClassroomRouterParam, C1HMZ c1hmz);

    void registerLynxGlobalEventListener(Context context);

    Fragment resolveFragment(Intent intent, int i);
}
