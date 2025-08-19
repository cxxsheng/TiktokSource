package com.ss.android.ugc.aweme.storage.platform;

import X.C2221021BpZ;
import X.C437301gG;
import X.InterfaceC2221051Bpc;
import X.InterfaceC2221061Bpd;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.oplus.phonemanager.appselfclean.policy.AbstractAppSelfClean;
import com.oplus.phonemanager.appselfclean.policy.SelfScanListener;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.IStorageManagerService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class OPPOCleanManager extends AbstractAppSelfClean {
    public boolean checked;
    public final InterfaceC2221061Bpd cleanCallback = new InterfaceC2221061Bpd() { // from class: X.1BpS
        @Override // X.InterfaceC2221061Bpd
        public final void LJIIJJI(int i, long j) {
        }

        @Override // X.InterfaceC2221061Bpd
        public final void LIZIZ() {
            SelfScanListener selfScanListener = this.LIZ.selfScanListener;
            if (selfScanListener != null) {
                selfScanListener.onSafeCleanUpStart();
            }
        }

        @Override // X.InterfaceC2221061Bpd
        public final void LJIIL(long j) {
            SelfScanListener selfScanListener = this.LIZ.selfScanListener;
            if (selfScanListener != null) {
                selfScanListener.onSafeCleanUpFinish(j);
            }
        }
    };
    public boolean isVerify;
    public SelfScanListener selfScanListener;

    public final boolean getChecked() {
        return this.checked;
    }

    public final boolean isVerify() {
        return this.isVerify;
    }

    @Override // com.oplus.phonemanager.appselfclean.policy.AbstractAppSelfClean
    public boolean isSupport() {
        return isEnable();
    }

    @Override // com.oplus.phonemanager.appselfclean.policy.AbstractAppSelfClean
    public void cancelSafeCleanUp() {
        if (!isEnable()) {
            return;
        }
        C2221021BpZ.LJIIIZ();
    }

    @Override // com.oplus.phonemanager.appselfclean.policy.AbstractAppSelfClean
    public String getAction() {
        if (!isEnable()) {
            return "";
        }
        return "snssdk1128://setting/diskManager";
    }

    private final boolean isEnable() {
        if (this.checked) {
            return this.isVerify;
        }
        IStorageManagerService iStorageManagerService = C2221021BpZ.LIZ;
        boolean zLJII = C2221021BpZ.LJII(AppContextManager.INSTANCE.getApplicationContext());
        this.isVerify = zLJII;
        this.checked = true;
        return zLJII;
    }

    @Override // com.oplus.phonemanager.appselfclean.policy.AbstractAppSelfClean
    public void safeCleanUp() {
        if (!isEnable()) {
            return;
        }
        IStorageManagerService iStorageManagerService = C2221021BpZ.LIZ;
        C2221021BpZ.LIZIZ("OPPOCleanManager", this.cleanCallback);
    }

    public final void setChecked(boolean z) {
        this.checked = z;
    }

    public final void setVerify(boolean z) {
        this.isVerify = z;
    }

    @Override // com.oplus.phonemanager.appselfclean.policy.AbstractAppSelfClean
    public void cancelScan(int i) {
        if (!isEnable()) {
            return;
        }
        C2221021BpZ.LJIIJ();
    }

    @Override // com.oplus.phonemanager.appselfclean.policy.AbstractAppSelfClean
    public void onEvent(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "verifyfail");
            eventMapBuilderNewBuilder.appendParam(params);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C437301gG.LIZ(mapBuilder);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sto1.pla.OPPOCleanManager", "oe", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.oplus.phonemanager.appselfclean.policy.AbstractAppSelfClean
    public void scan(final int i, final SelfScanListener list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!isEnable()) {
            return;
        }
        this.selfScanListener = list;
        InterfaceC2221051Bpc interfaceC2221051Bpc = new InterfaceC2221051Bpc() { // from class: X.1BpR
            @Override // X.InterfaceC2221051Bpc
            public final void LIZLLL() {
                list.onScanCancel(i);
            }

            @Override // X.InterfaceC2221051Bpc
            public final void LJ() {
                list.onScanStart(i);
            }

            @Override // X.InterfaceC2221051Bpc
            public final void LJFF(long j) {
                int i2 = i;
                if (i2 > 2) {
                    list.onScanFinish(1, C2221021BpZ.LIZJ(1, null));
                    list.onScanFinish(2, j);
                } else {
                    list.onScanFinish(i2, j);
                }
            }

            @Override // X.InterfaceC2221051Bpc
            public final void LJI(int i2, long j, String str) {
                list.onScanProgress(str, j, i2);
            }
        };
        IStorageManagerService iStorageManagerService = C2221021BpZ.LIZ;
        if (i > 2) {
            i = 2;
        }
        C2221021BpZ.LIZJ(i, interfaceC2221051Bpc);
    }
}
