package com.bytedance.android.livesdkapi.service;

import X.InterfaceC1446410ndM;
import X.InterfaceC1446490ndU;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.config.FastStartLiveConfig;
import java.util.ArrayList;

/* loaded from: classes22.dex */
public interface IBaseBroadcastService extends IService {
    void cameraDirtyDetect(float f, int i);

    void enterStableModel(boolean z, String str);

    void fastStartLive(FragmentActivity fragmentActivity, FastStartLiveConfig fastStartLiveConfig, ArrayList<InterfaceC1446410ndM> arrayList, InterfaceC1446490ndU interfaceC1446490ndU);

    void fastStartLiveForSchema(Context context, FastStartLiveConfig fastStartLiveConfig, ArrayList<InterfaceC1446410ndM> arrayList, InterfaceC1446490ndU interfaceC1446490ndU);

    void onInnerPushViewClick(int i);

    void onSaveInstanceState(Bundle bundle);

    void restoreVideoRecordActivity(Context context);

    void showRestartBroadcastConfirmDialog(Context context);

    void startContinueBroadcastActivity(Activity activity, String str, InterfaceC1446490ndU interfaceC1446490ndU);

    void startMultiProcessContinueBroadcastActivity(Activity activity, String str);
}
