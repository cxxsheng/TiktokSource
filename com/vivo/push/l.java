package com.vivo.push;

import android.content.Intent;
import com.vivo.push.g.ah;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;

/* loaded from: classes43.dex */
public final class l implements IPushClientFactory {
    public ah a = new ah();

    @Override // com.vivo.push.IPushClientFactory
    public final com.vivo.push.g.aa createReceiveTask(v vVar) {
        return ah.b(vVar);
    }

    @Override // com.vivo.push.IPushClientFactory
    public final s createTask(v vVar) {
        return ah.a(vVar);
    }

    @Override // com.vivo.push.IPushClientFactory
    public final v createReceiverCommand(Intent intent) {
        v uVar;
        int intExtra = intent.getIntExtra(MiPushCommandMessage.KEY_COMMAND, -1);
        if (intExtra < 0) {
            intExtra = intent.getIntExtra("method", -1);
        }
        if (intExtra != 20) {
            if (intExtra == 2016) {
                uVar = new com.vivo.push.b.l();
            } else {
                switch (intExtra) {
                    case 1:
                    case 2:
                        uVar = new com.vivo.push.b.t(intExtra);
                        break;
                    case 3:
                        uVar = new com.vivo.push.b.o();
                        break;
                    case 4:
                        uVar = new com.vivo.push.b.q();
                        break;
                    case 5:
                        uVar = new com.vivo.push.b.p();
                        break;
                    case 6:
                        uVar = new com.vivo.push.b.r();
                        break;
                    case 7:
                        uVar = new com.vivo.push.b.n();
                        break;
                    case 8:
                        uVar = new com.vivo.push.b.m();
                        break;
                    case 9:
                        uVar = new com.vivo.push.b.k();
                        break;
                    case 10:
                    case 11:
                        uVar = new com.vivo.push.b.i(intExtra);
                        break;
                    case 12:
                        uVar = new com.vivo.push.b.j();
                        break;
                    default:
                        return null;
                }
            }
        } else {
            uVar = new com.vivo.push.b.u();
        }
        d dVarA = d.a(intent);
        if (dVarA == null) {
            com.vivo.push.util.t.b("PushCommand", "bundleWapper is null");
            return uVar;
        }
        uVar.b(dVarA);
        return uVar;
    }
}
