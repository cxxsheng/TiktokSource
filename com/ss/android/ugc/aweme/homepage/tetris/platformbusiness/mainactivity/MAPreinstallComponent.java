package com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity;

import X.C039G;
import X.C0I4C;
import X.C0IJF;
import X.C0O4K;
import X.C788130Up6;
import X.InterfaceC1005800cAh;
import android.app.Activity;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.app.ChannelUploadHelper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes3.dex */
public final class MAPreinstallComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection b;
    public final C0I4C a = new C0I4C();

    static {
        ArrayList arrayList = new ArrayList(2);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BEFORE_SUPER_ON_CREATE, false, "onBeforeSuperCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_CREATE, false, "onCreate"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAPreinstallComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C0I4C c0i4c = this.a;
            FragmentActivity activity = getActivity();
            c0i4c.getClass();
            if (PreinstallUtils.LIZIZ(activity)) {
                C788130Up6.LIZ.getClass();
                InterfaceC1005800cAh interfaceC1005800cAh = (InterfaceC1005800cAh) C788130Up6.LJFF(InterfaceC1005800cAh.class, activity);
                if (interfaceC1005800cAh != null) {
                    interfaceC1005800cAh.callSuperOnCreate(bundle);
                }
                PreinstallUtils.LIZJ(activity);
                activity.finish();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
                return;
            }
            return;
        }
        if (i == 102) {
            final C0I4C c0i4c2 = this.a;
            final FragmentActivity activity2 = getActivity();
            c0i4c2.getClass();
            if (C0IJF.LJIIL().LIZJ(activity2, "up_load_post_time") < ChannelUploadHelper.getMaxPostTime()) {
                if (!TextUtils.isEmpty(TeaAgent.getServerDeviceId())) {
                    C0I4C.LIZ(activity2);
                } else {
                    DeviceRegisterManager.OnDeviceConfigUpdateListener onDeviceConfigUpdateListener = new DeviceRegisterManager.OnDeviceConfigUpdateListener() { // from class: X.0I4F
                        @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
                        public final void onDidLoadLocally(boolean z2) {
                        }

                        @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
                        public final void onRemoteConfigUpdate(boolean z2, boolean z3) {
                        }

                        @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
                        public final void onDeviceRegistrationInfoChanged(String str, String str2) {
                            C0I4C c0i4c3 = c0i4c2;
                            Activity activity3 = activity2;
                            c0i4c3.getClass();
                            C0I4C.LIZ(activity3);
                        }
                    };
                    c0i4c2.getClass();
                    DeviceRegisterManager.addOnDeviceConfigUpdateListener(onDeviceConfigUpdateListener);
                }
            }
            C0I4C c0i4c3 = this.a;
            c0i4c3.getClass();
            String serverDeviceId = TeaAgent.getServerDeviceId();
            if (!TextUtils.isEmpty(serverDeviceId)) {
                ChannelUploadHelper.reportPreinstallChannelByApi(serverDeviceId);
                return;
            }
            DeviceRegisterManager.OnDeviceConfigUpdateListener onDeviceConfigUpdateListener2 = new DeviceRegisterManager.OnDeviceConfigUpdateListener() { // from class: X.0I29
                @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
                public final void onDidLoadLocally(boolean z2) {
                }

                @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
                public final void onRemoteConfigUpdate(boolean z2, boolean z3) {
                }

                @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
                public final void onDeviceRegistrationInfoChanged(String str, String str2) {
                    ChannelUploadHelper.reportPreinstallChannelByApi(str);
                }
            };
            c0i4c3.getClass();
            DeviceRegisterManager.addOnDeviceConfigUpdateListener(onDeviceConfigUpdateListener2);
        }
    }
}
