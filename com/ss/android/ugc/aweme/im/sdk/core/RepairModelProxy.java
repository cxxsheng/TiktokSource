package com.ss.android.ugc.aweme.im.sdk.core;

import X.C20433614qh;
import X.C20451014tV;
import X.C20451114tW;
import X.InterfaceC20451314tY;
import X.InterfaceC20451414tZ;
import X.InterfaceC562520Lv5;
import android.util.Pair;
import com.bytedance.ies.im.core.api.exp.IMDBReconstructSetting;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class RepairModelProxy implements InterfaceC562520Lv5 {
    public static final RepairModelProxy LIZ = new RepairModelProxy();
    public static final C20451014tV LIZIZ = C20451114tW.LIZ();
    public static WeakReference<InterfaceC20451314tY> LIZJ;
    public static WeakReference<InterfaceC20451414tZ> LIZLLL;

    @Override // X.InterfaceC562520Lv5
    public final long LIZ() {
        return IMDBReconstructSetting.getReconstructMinFreeSpace();
    }

    @Override // X.InterfaceC562520Lv5
    public final void LIZIZ() {
        LIZJ = null;
        LIZLLL = null;
    }

    @Override // X.InterfaceC562520Lv5
    public final long LIZLLL() {
        return IMDBReconstructSetting.INSTANCE.getLongRepairTextShowTime();
    }

    @Override // X.InterfaceC562520Lv5
    public final long LJIIIZ() {
        return IMDBReconstructSetting.INSTANCE.getLongestRepairTime();
    }

    @Override // X.InterfaceC562520Lv5
    public final long LJIILIIL() {
        LIZIZ.getClass();
        return C20433614qh.LJI().LJIILIIL();
    }

    @Override // X.InterfaceC562520Lv5
    public final Pair<Boolean, Boolean> LJIIJ() {
        LIZIZ.getClass();
        if (!C20433614qh.LJJ()) {
            Boolean bool = Boolean.FALSE;
            return new Pair<>(bool, bool);
        }
        return C20433614qh.LJI().H2(false);
    }

    @Override // X.InterfaceC562520Lv5
    public final boolean LJJIII() {
        LIZIZ.getClass();
        if (!C20433614qh.LJJ()) {
            return false;
        }
        return C20433614qh.LJI().LJJIII();
    }

    @Override // X.InterfaceC562520Lv5
    public final JSONObject LIZJ() throws JSONException {
        LIZIZ.getClass();
        if (!C20433614qh.LJJ()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("is_im_login", Boolean.FALSE);
            return jSONObject;
        }
        return C20433614qh.LJI().LIZJ();
    }

    @Override // X.InterfaceC562520Lv5
    public final Pair<Long, Long> LJJJJZ(long j) {
        return LIZIZ.LIZIZ(j);
    }

    @Override // X.InterfaceC562520Lv5
    public final boolean LJFF(Boolean bool) {
        LIZIZ.getClass();
        return C20433614qh.LJIJI().LLLLLLJ(bool);
    }

    @Override // X.InterfaceC562520Lv5
    public final long LJI(Long l) {
        LIZIZ.getClass();
        return C20433614qh.LJIJI().LLILLL(l);
    }

    @Override // X.InterfaceC562520Lv5
    public final boolean LJII(boolean z) {
        return LIZIZ.LIZLLL(new RepairModelProxy$reconstruct$1(this), new RepairModelProxy$reconstruct$2(this), z);
    }

    @Override // X.InterfaceC562520Lv5
    public final boolean LJIIIIZZ(boolean z) {
        LIZIZ.getClass();
        if (!C20433614qh.LJJ()) {
            return false;
        }
        return C20433614qh.LJI().y2(z);
    }

    @Override // X.InterfaceC562520Lv5
    public final void LJJI(boolean z) {
        LIZIZ.getClass();
        if (C20433614qh.LJJ()) {
            C20433614qh.LJI().LJJI(z);
        }
    }

    @Override // X.InterfaceC562520Lv5
    public final void LJ(InterfaceC20451314tY callback, InterfaceC20451414tZ repairStateCallback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(repairStateCallback, "repairStateCallback");
        LIZJ = new WeakReference<>(callback);
        LIZLLL = new WeakReference<>(repairStateCallback);
    }
}
