package com.ss.android.ugc.aweme.networkopt.platform;

import X.AbstractC20163113oA;
import X.C1282260jMb;
import X.C1290030jZ8;
import X.C13WV;
import X.C20123313hk;
import X.C20151113mE;
import X.InterfaceC20165613oZ;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.douyin.janna.Janna;
import com.ss.android.ugc.aweme.networkopt.ABConfig;
import com.ss.android.ugc.aweme.networkopt.NetworkDancer;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes36.dex */
public final class XMWeakNetKit implements C13WV {
    public Janna LIZ;
    public C20151113mE LIZIZ;
    public final List<Integer> LIZJ = new ArrayList<Integer>() { // from class: com.ss.android.ugc.aweme.networkopt.platform.XMWeakNetKit.1
        {
            add(1000);
        }
    };

    @Override // X.C13WV
    public final void LIZ() {
        if (ABConfig.LJFF() != 0) {
            LJIIJ(2);
        }
    }

    @Override // X.C13WV
    public final void LIZJ() throws JSONException {
        if (ABConfig.LJFF() != 0) {
            C20123313hk.LIZLLL(4);
            LJIIJ(1);
        }
    }

    @Override // X.C13WV
    public final void LIZLLL() {
        if (ABConfig.LJFF() != 0) {
            LJ();
        }
    }

    @Override // X.C13WV
    public final void LJFF() {
        if (ABConfig.LJFF() != 0) {
            LJIIJ(3);
        }
    }

    @Override // X.C13WV
    public final void LJI() {
        if (ABConfig.LJFF() != 0) {
            LJIIJ(4);
        }
    }

    @Override // X.C13WV
    public final void LJII() throws JSONException {
        if (ABConfig.LJFF() != 0) {
            C20123313hk.LIZJ(4);
            LJIIJ(5);
        }
    }

    @Override // X.C13WV
    public final void LJIIIIZZ() {
        if (ABConfig.LJFF() != 0) {
            LJIIJ(6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.13mE, X.13oZ] */
    public final void LJ() {
        Janna janna = C1290030jZ8.LIZ;
        this.LIZ = janna;
        if (janna != null && !janna.LIZ) {
            janna.LIZIZ(AppContextManager.INSTANCE.getApplicationContext());
        }
        if (this.LIZIZ == null) {
            ?? r2 = new InterfaceC20165613oZ() { // from class: X.13mE
                @Override // X.InterfaceC20165613oZ
                public void onEvent(C20037413Ll c20037413Ll) {
                    if (c20037413Ll.LIZ == 1000) {
                        Bundle bundle = c20037413Ll.LIZIZ;
                        int i = bundle.getInt("weak_net_type");
                        bundle.getInt("weak_net_duration");
                        this.LIZ.getClass();
                        if (((Boolean) ABConfig.LJIILJJIL.getValue()).booleanValue() && i == 1) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("弱网信息更改信号接收：enterType：");
                            sb.append(i);
                            C20123313hk.LJI(StringBuilderCache.release(sb));
                            Bundle bundle2 = new Bundle();
                            bundle2.putInt("type", i);
                            bundle2.putInt("enteringTime", 0);
                            bundle2.putInt("leavingTime", 0);
                            NetworkDancer.LIZIZ().LJ(bundle2);
                        }
                    }
                }
            };
            this.LIZIZ = r2;
            this.LIZ.LIZLLL(r2, this.LIZJ);
        }
    }

    @Override // X.C13WV
    public final void LIZIZ(boolean z) {
        if (ABConfig.LJFF() != 0) {
            LJ();
        }
    }

    @Override // X.C13WV
    public final void LJIIIZ(Bundle bundle) {
        if (ABConfig.LJFF() == 0 || !((Boolean) ABConfig.LJIILJJIL.getValue()).booleanValue()) {
            return;
        }
        NetworkDancer.LIZIZ().LJ(bundle);
    }

    public final void LJIIJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("上报网络事件event=");
        sb.append(i);
        C20123313hk.LJI(StringBuilderCache.release(sb));
        AbstractC20163113oA abstractC20163113oA = this.LIZ.LIZIZ.LIZIZ;
        if (abstractC20163113oA != null) {
            abstractC20163113oA.LJIILJJIL(i);
            C1282260jMb.LIZ("PlatformAdapter", "setAppWeakNetPredictInfo called");
        }
    }
}
