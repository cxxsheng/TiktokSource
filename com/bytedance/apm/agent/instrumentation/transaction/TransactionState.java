package com.bytedance.apm.agent.instrumentation.transaction;

import X.C1289690jYa;
import X.C1289770jYi;
import X.C1289830jYo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class TransactionState {
    public static final C1289770jYi LJIIL = C1289830jYo.LIZ;
    public String LIZ;
    public long LIZJ;
    public long LIZLLL;
    public int LJ;
    public int LJFF;
    public long LJI;
    public long LJII;
    public String LJIIIZ;
    public C1289690jYa LJIIJJI;
    public String LIZIZ = "unknown";
    public State LJIIJ = State.IS_READY;
    public final JSONObject LJIIIIZZ = new JSONObject();

    public enum State {
        IS_READY,
        IS_SENT,
        IS_COMPLETE
    }

    public final boolean LIZIZ() {
        if (this.LJIIJ.ordinal() >= State.IS_COMPLETE.ordinal()) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        if (this.LJIIJ.ordinal() >= State.IS_SENT.ordinal()) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" StartTime ");
        sb.append(this.LIZJ);
        sb.append(" BytesReceived ");
        sb.append(this.LJII);
        sb.append(" BytesSent ");
        sb.append(this.LJI);
        sb.append(" Url ");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public final C1289690jYa LIZ() throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ);
        sb.append("");
        String strRelease = StringBuilderCache.release(sb);
        if (LIZIZ()) {
            C1289770jYi c1289770jYi = LJIIL;
            this.LJIIJ.toString();
            c1289770jYi.LIZIZ();
        }
        try {
            this.LJIIIIZZ.put("startTime", strRelease);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.tra17.TransactionState", "addAssistData", "org/json/JSONException", ProfileManager.VERSION);
            C1289770jYi c1289770jYi2 = LJIIL;
            synchronized (c1289770jYi2) {
                c1289770jYi2.LIZ.getClass();
            }
        }
        if (LIZIZ()) {
            return LJI();
        }
        this.LJIIJ = State.IS_COMPLETE;
        this.LIZLLL = System.currentTimeMillis();
        return LJI();
    }

    public final C1289690jYa LJI() {
        if (!LIZIZ()) {
            LJIIL.LIZIZ();
        }
        String str = this.LIZ;
        if (str == null) {
            LJIIL.LIZ();
            return null;
        }
        if (this.LJIIJJI == null) {
            C1289690jYa c1289690jYa = new C1289690jYa(str, this.LIZIZ, this.LIZLLL - this.LIZJ, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ);
            this.LJIIJJI = c1289690jYa;
            int i = this.LJFF;
            synchronized (c1289690jYa.LJIIJJI) {
                c1289690jYa.LJFF = i;
            }
            this.LJIIJJI.getClass();
        }
        return this.LJIIJJI;
    }

    public final void LIZLLL(long j) {
        if (LIZIZ()) {
            C1289770jYi c1289770jYi = LJIIL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setBytesReceived is called on TransactionState in ");
            sb.append(this.LJIIJ);
            sb.append(" state");
            StringBuilderCache.release(sb);
            c1289770jYi.LIZIZ();
            return;
        }
        this.LJII = j;
    }

    public final void LJ(long j) {
        if (LIZIZ()) {
            C1289770jYi c1289770jYi = LJIIL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setBytesSent(...) called on TransactionState in ");
            sb.append(this.LJIIJ.toString());
            sb.append(" state");
            StringBuilderCache.release(sb);
            c1289770jYi.LIZIZ();
            return;
        }
        this.LJI = j;
        this.LJIIJ = State.IS_SENT;
    }

    public final void LJFF(int i) {
        if (LIZIZ()) {
            C1289690jYa c1289690jYa = this.LJIIJJI;
            if (c1289690jYa != null) {
                synchronized (c1289690jYa.LJIIJJI) {
                    c1289690jYa.LJFF = i;
                }
            }
            C1289770jYi c1289770jYi = LJIIL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setErrorCode(...) called on TransactionState in ");
            sb.append(this.LJIIJ.toString());
            sb.append(" state");
            StringBuilderCache.release(sb);
            c1289770jYi.LIZIZ();
            return;
        }
        this.LJFF = i;
    }
}
