package com.bytedance.map.aweme.plugin;

import X.C2219421Bmz;
import X.C2219431Bn0;
import X.C2270881Dnn;
import X.C2270891Dno;
import X.InterfaceC2270901Dnp;
import X.InterfaceC2270911Dnq;
import X.InterfaceC789150Uqk;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.map.api.monitor.MapMonitor;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import org.json.JSONException;

/* loaded from: classes46.dex */
public class AwemePluginServiceImpl implements InterfaceC2270901Dnp {
    public final IPluginService mPluginService = OldPluginService.createIPluginServicebyMonsterPlugin(false);

    @Override // X.InterfaceC2270901Dnp
    public String getPluginPackageName() {
        return "com.bytedance.aweme.map.plugin";
    }

    public boolean isPluginInstalled(String str) {
        IPluginService iPluginService = this.mPluginService;
        if (iPluginService == null) {
            return false;
        }
        return iPluginService.checkPluginInstalled(str);
    }

    @Override // X.InterfaceC2270901Dnp
    public boolean isPluginNeedUpgrade(String str) {
        IPluginService iPluginService = this.mPluginService;
        if (iPluginService == null) {
            return false;
        }
        return iPluginService.needUpgradePlugin(str);
    }

    @Override // X.InterfaceC2270901Dnp
    public boolean loadLocalPlugin(Context context, String str) throws JSONException {
        if (this.mPluginService == null) {
            return false;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zLoad = this.mPluginService.load(str);
        MapMonitor.LIZ(SystemClock.elapsedRealtime() - jElapsedRealtime, TrackLoadSettingsAtom.TYPE, zLoad);
        return zLoad;
    }

    @Override // X.InterfaceC2270901Dnp
    public void installPlugin(Context context, String str, boolean z, final InterfaceC2270911Dnq interfaceC2270911Dnq) {
        if (this.mPluginService == null) {
            C2270891Dno c2270891Dno = (C2270891Dno) interfaceC2270911Dnq;
            C2270881Dnn c2270881Dnn = c2270891Dno.LIZIZ;
            InterfaceC2270911Dnq interfaceC2270911Dnq2 = c2270891Dno.LIZ;
            c2270881Dnn.getClass();
            C2270881Dnn.LIZIZ(interfaceC2270911Dnq2);
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
        c2219431Bn0.LIZ = context;
        c2219431Bn0.LIZIZ = str;
        c2219431Bn0.LIZJ = z;
        c2219431Bn0.LJIIIIZZ = new InterfaceC789150Uqk() { // from class: X.1Dnm
            @Override // X.InterfaceC789150Uqk
            public final /* synthetic */ void onFailed(String str2, boolean z2, int i) {
            }

            @Override // X.InterfaceC789150Uqk
            public final /* synthetic */ void onFailedInMainThread(String str2, boolean z2, int i) {
                C789140Uqj.LIZ(this, str2, z2, i);
            }

            @Override // X.InterfaceC789150Uqk
            public final /* synthetic */ void onSuccessInMainThread(String str2, boolean z2) {
                C789140Uqj.LIZIZ(this, str2, z2);
            }

            @Override // X.InterfaceC789150Uqk
            public final void onFailed(String str2, boolean z2) throws JSONException {
                C2270891Dno c2270891Dno2 = (C2270891Dno) interfaceC2270911Dnq;
                C2270881Dnn c2270881Dnn2 = c2270891Dno2.LIZIZ;
                InterfaceC2270911Dnq interfaceC2270911Dnq3 = c2270891Dno2.LIZ;
                c2270881Dnn2.getClass();
                C2270881Dnn.LIZIZ(interfaceC2270911Dnq3);
                MapMonitor.LIZ(SystemClock.elapsedRealtime() - jElapsedRealtime, "download", false);
            }

            @Override // X.InterfaceC789150Uqk
            public final void onSuccess(String str2, boolean z2) throws JSONException {
                C2270891Dno c2270891Dno2 = (C2270891Dno) interfaceC2270911Dnq;
                C2270881Dnn c2270881Dnn2 = c2270891Dno2.LIZIZ;
                c2270881Dnn2.LIZIZ.loadLocalPlugin(c2270881Dnn2.LIZ, c2270881Dnn2.LIZJ);
                C2270881Dnn c2270881Dnn3 = c2270891Dno2.LIZIZ;
                InterfaceC2270911Dnq interfaceC2270911Dnq3 = c2270891Dno2.LIZ;
                c2270881Dnn3.getClass();
                C2270881Dnn.LIZJ(interfaceC2270911Dnq3);
                C2270881Dnn.LIZLLL = true;
                MapMonitor.LIZ(SystemClock.elapsedRealtime() - jElapsedRealtime, "download", true);
            }
        };
        this.mPluginService.install(new C2219421Bmz(c2219431Bn0));
    }
}
