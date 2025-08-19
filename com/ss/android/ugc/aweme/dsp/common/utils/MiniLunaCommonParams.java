package com.ss.android.ugc.aweme.dsp.common.utils;

import X.C2189291AfU;
import X.C2190321Ah9;
import X.C2191661AjJ;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaEnterData;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaPage;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSubPage;
import com.ss.android.ugc.aweme.external.DiversionEntranceParam;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.miniluna.util.VipRefresher;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MiniLunaCommonParams {
    public static final /* synthetic */ int LJI = 0;
    public final MiniLunaEnterData LIZ;
    public MiniLunaSceneName LIZIZ;
    public final MiniLunaPage LIZJ;
    public final MiniLunaSubPage LIZLLL;
    public final DiversionEntranceParam LJ;
    public final DspType LJFF;

    static {
        new C2189291AfU();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MiniLunaCommonParams)) {
            return false;
        }
        MiniLunaCommonParams miniLunaCommonParams = (MiniLunaCommonParams) obj;
        return Intrinsics.areEqual(this.LIZ, miniLunaCommonParams.LIZ) && Intrinsics.areEqual(this.LIZIZ, miniLunaCommonParams.LIZIZ) && Intrinsics.areEqual(this.LIZJ, miniLunaCommonParams.LIZJ) && Intrinsics.areEqual(this.LIZLLL, miniLunaCommonParams.LIZLLL) && Intrinsics.areEqual(this.LJ, miniLunaCommonParams.LJ) && this.LJFF == miniLunaCommonParams.LJFF;
    }

    public final int hashCode() {
        MiniLunaEnterData miniLunaEnterData = this.LIZ;
        int iHashCode = (miniLunaEnterData == null ? 0 : miniLunaEnterData.hashCode()) * 31;
        MiniLunaSceneName miniLunaSceneName = this.LIZIZ;
        int iHashCode2 = (iHashCode + (miniLunaSceneName == null ? 0 : miniLunaSceneName.hashCode())) * 31;
        MiniLunaPage miniLunaPage = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (miniLunaPage == null ? 0 : miniLunaPage.hashCode())) * 31;
        MiniLunaSubPage miniLunaSubPage = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (miniLunaSubPage == null ? 0 : miniLunaSubPage.hashCode())) * 31;
        DiversionEntranceParam diversionEntranceParam = this.LJ;
        int iHashCode5 = (iHashCode4 + (diversionEntranceParam == null ? 0 : diversionEntranceParam.hashCode())) * 31;
        DspType dspType = this.LJFF;
        return iHashCode5 + (dspType != null ? dspType.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniLunaCommonParams(enterData=");
        sb.append(this.LIZ);
        sb.append(", sceneName=");
        sb.append(this.LIZIZ);
        sb.append(", miniPage=");
        sb.append(this.LIZJ);
        sb.append(", miniSubPage=");
        sb.append(this.LIZLLL);
        sb.append(", diversionEntranceParam=");
        sb.append(this.LJ);
        sb.append(", dspType=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static String LIZIZ() {
        Lazy<VipRefresher> lazy = VipRefresher.f;
        return C2190321Ah9.LIZJ(C2191661AjJ.LIZ().LJIIIIZZ());
    }

    public static String LIZ() {
        Lazy<VipRefresher> lazy = VipRefresher.f;
        String str = (String) C2191661AjJ.LIZ().LJIIL(AFLambdaS344S0000000_46.get$arr$(215), AFLambdaS344S0000000_46.get$arr$(216));
        if (str == null) {
            return "0";
        }
        return str;
    }

    public MiniLunaCommonParams(MiniLunaEnterData miniLunaEnterData, MiniLunaSceneName miniLunaSceneName, MiniLunaPage miniLunaPage, MiniLunaSubPage miniLunaSubPage, DiversionEntranceParam diversionEntranceParam, DspType dspType) {
        this.LIZ = miniLunaEnterData;
        this.LIZIZ = miniLunaSceneName;
        this.LIZJ = miniLunaPage;
        this.LIZLLL = miniLunaSubPage;
        this.LJ = diversionEntranceParam;
        this.LJFF = dspType;
    }
}
