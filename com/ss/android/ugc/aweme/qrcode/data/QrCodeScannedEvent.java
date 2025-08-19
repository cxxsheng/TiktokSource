package com.ss.android.ugc.aweme.qrcode.data;

import X.AbstractC20793016Ib;
import X.C8398039t;
import X.InterfaceC1992507kW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class QrCodeScannedEvent extends AbstractC20793016Ib<QrCodeScannedEvent> {
    public String LJIJJ;
    public String LJIJJLI;
    public String LJIL;
    public String LJJ;
    public String LJJI;
    public String LJJIFFI;
    public String LJJII;
    public Map<String, String> LJJIII;
    public Map<String, String> LJJIIJ;

    public QrCodeScannedEvent() {
        super("qr_code_scanned");
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
        Object objCreateFailure;
        String str = this.LJIJJ;
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        LJ("url_content", str, c8398039t);
        LJ("enter_method", this.LJIJJLI, c8398039t);
        LJ("from_user_code", this.LJJ, c8398039t);
        LJ("qr_code_type", this.LJJI, c8398039t);
        LJ("previous_page", this.LJJIFFI, c8398039t);
        LJ("qr_code_content_type", this.LJIL, c8398039t);
        LJ("enter_from", this.LIZJ, c8398039t);
        LJ("tab_name", this.LJJII, c8398039t);
        Map<String, String> map = this.LJJIII;
        if (map != null) {
            appendExtraParams(map);
        }
        Map<String, String> map2 = this.LJJIIJ;
        if (map2 != null) {
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                try {
                    JSONObject jSONObject = new JSONObject(entry.getValue());
                    Iterator<String> itKeys = jSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        try {
                            LJ(next, jSONObject.get(next).toString(), InterfaceC1992507kW.LIZ);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.qr.dat.qrc6", "bup", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.qr.dat.qrc6", "bup", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    LJ(entry.getKey(), entry.getValue(), InterfaceC1992507kW.LIZ);
                }
            }
        }
    }
}
