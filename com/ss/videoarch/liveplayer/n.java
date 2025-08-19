package com.ss.videoarch.liveplayer;

import X.C434240Gtf;
import X.C434600GuF;
import X.InterfaceC434540Gu9;
import android.text.TextUtils;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.videoarch.liveplayer.log.LiveError;
import com.ss.videoarch.liveplayer.log.MyLog;
import com.ss.videoarch.liveplayer.m;

/* loaded from: classes3.dex */
public final class n implements InterfaceC434540Gu9 {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ o LIZJ;

    public class a implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ LiveError a;
        public final /* synthetic */ String b;

        @Override // java.lang.Runnable
        public final void run() {
            LiveError liveError = this.a;
            if (liveError != null) {
                MyLog.i("VLDNSParser DNSError", liveError.toString());
                o oVar = n.this.LIZJ;
                m.b bVar = oVar.d;
                if (bVar.LJII) {
                    oVar.f.LJJLL(this.a);
                } else {
                    oVar.o.LIZIZ(this.a, bVar.LJI);
                    n nVar = n.this;
                    o oVar2 = nVar.LIZJ;
                    String str = nVar.LIZIZ;
                    oVar2.LIZIZ(str, str, this.b, nVar.LIZ);
                    return;
                }
            }
            o oVar3 = n.this.LIZJ;
            if (oVar3.d.LJIIIIZZ) {
                MyLog.i("VLDNSParser DNSCancel", "cancel");
                n nVar2 = n.this;
                o oVar4 = nVar2.LIZJ;
                String str2 = nVar2.LIZIZ;
                oVar4.LIZIZ(str2, str2, this.b, nVar2.LIZ);
                return;
            }
            String str3 = this.b;
            String strLIZ = oVar3.LIZ(str3, false);
            if (!TextUtils.isEmpty(strLIZ) && !strLIZ.equals(this.b)) {
                str3 = strLIZ;
            }
            String strLJ = n.this.LIZIZ;
            String str4 = this.b;
            if (str4 != null && str4.length() != 0) {
                strLJ = C434600GuF.LJ(n.this.LIZIZ, str3, false);
            } else {
                str3 = "none";
            }
            n.this.LIZJ.f.LJJJJJ();
            n nVar3 = n.this;
            o oVar5 = nVar3.LIZJ;
            C434240Gtf c434240Gtf = oVar5.f;
            c434240Gtf.f1584t = str3;
            c434240Gtf.u = false;
            oVar5.p = str3;
            oVar5.LIZIZ(strLJ, nVar3.LIZIZ, str3, nVar3.LIZ);
        }

        public a(LiveError liveError, String str) {
            this.a = liveError;
            this.b = str;
        }
    }

    public n(o oVar, String str, String str2) {
        this.LIZJ = oVar;
        this.LIZ = str;
        this.LIZIZ = str2;
    }

    @Override // X.InterfaceC434540Gu9
    public final void LIZ(String str, String str2, LiveError liveError, boolean z) {
        String str3 = this.LIZ;
        if (str3 != null && str != null && str3.equals(str)) {
            o oVar = this.LIZJ;
            C434240Gtf c434240Gtf = oVar.f;
            c434240Gtf.ec = oVar.j;
            c434240Gtf.LJJLJLI(!z, false);
            if (!z) {
                String strLIZ = this.LIZJ.LIZ(str2, false);
                if (TextUtils.isEmpty(strLIZ) || strLIZ.equals(str2)) {
                    strLIZ = str2;
                }
                String strLJ = this.LIZIZ;
                if (str2 != null && str2.length() != 0) {
                    strLJ = C434600GuF.LJ(this.LIZIZ, strLIZ, false);
                } else {
                    strLIZ = "none";
                }
                this.LIZJ.f.LJJJJJ();
                o oVar2 = this.LIZJ;
                C434240Gtf c434240Gtf2 = oVar2.f;
                c434240Gtf2.f1584t = strLIZ;
                c434240Gtf2.u = false;
                oVar2.p = strLIZ;
                oVar2.LIZIZ(strLJ, this.LIZIZ, strLIZ, this.LIZ);
                return;
            }
            AsyncStackHandler.postAtFrontOfQueue(this.LIZJ.f14187t, new a(liveError, str2));
        }
    }
}
