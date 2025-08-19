package com.ss.android.ecom.pigeon.base.init.impl;

import X.C1101040eeJ;
import com.ss.android.ecom.pigeon.base.init.IMChannelModel;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public abstract class PigeonOptions {
    public int LIZ;
    public int LIZJ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIILIIL;
    public long LJIILJJIL;
    public boolean LJIIZILJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public boolean LJJIII;
    public boolean LJJIIJZLJL;
    public boolean LJJIIZ;
    public boolean LJJIJ;
    public boolean LJJIJIIJI;
    public boolean LJJIJIIJIL;
    public boolean LJJIJIL;
    public boolean LJJIJLIJ;
    public boolean LJJIL;
    public boolean LJJJJJ;
    public boolean useThreadHandlerOpt;
    public int LIZIZ = 1;
    public Set<IMChannelModel> LIZLLL = new LinkedHashSet();
    public String LJ = "";
    public String LJFF = "";
    public String LJI = "";
    public String LJII = "client";
    public String LJIIIIZZ = "";
    public String LJIIIZ = "";
    public String LJIIL = "";
    public int LJIILL = 11383;
    public final Map<String, String> LJIILLIIL = new LinkedHashMap();
    public String LJIJ = "";
    public final String LJIJJLI = "pigeonShopInfoCache";
    public final boolean LJIL = true;
    public final long LJJ = 86400000;
    public String LJJI = "";
    public String LJJIFFI = "";
    public String LJJII = "";
    public final long LJJIIJ = 1000;
    public boolean LJJIIZI = true;
    public int LJJIJL = 10;
    public final int LJJIZ = -1;
    public final int LJJJ = -1;
    public final int LJJJI = -1;
    public final int LJJJIL = -1;
    public final int LJJJJ = -1;
    public final Map<String, Integer> LJJJJI = MapsKt__MapsKt.emptyMap();
    public final Map<String, Integer> LJJJJIZL = MapsKt__MapsKt.emptyMap();
    public int LJJJJJL = 7;
    public final C1101040eeJ LJJJJL = new Object() { // from class: X.0eeJ
    };

    public abstract void LIZIZ();

    public final boolean LIZ() {
        return this.useThreadHandlerOpt;
    }

    public final Map<String, String> getCustomHeader() {
        return this.LJIILLIIL;
    }

    public final void setAppId(int i) {
        this.LJIIJ = i;
    }

    public final void setAppVersion(int i) {
        this.LJIILIIL = i;
    }

    public final void setChannelId(int i) {
        this.LJIILL = i;
    }

    public final void setDebugEnable(boolean z) {
        this.LJIJJ = z;
    }

    public final void setDisableAck(boolean z) {
        this.LJJIJ = z;
    }

    public final void setDisableReportMetrics(boolean z) {
        this.LJJIJIIJI = z;
    }

    public final void setFpId(int i) {
        this.LJIIJJI = i;
    }

    public final void setFrontierReconnetWhenAppSwitchToForeground(boolean z) {
        this.LJIIZILJ = z;
    }

    public final void setGetConvFromDatabaseBeforeCreate(boolean z) {
        this.LJJIJLIJ = z;
    }

    public final void setInstallId(long j) {
        this.LJIILJJIL = j;
    }

    public final void setMaxPullToOldWhenRepair(int i) {
        this.LJJIJL = i;
    }

    public final void setMethodId(int i) {
        this.LIZIZ = i;
    }

    public final void setPaginationLoad(boolean z) {
        this.LJJIL = z;
    }

    public final void setPullMoreMsgWhenInit(boolean z) {
        this.LJJIJIL = z;
    }

    public final void setServiceId(int i) {
        this.LIZ = i;
    }

    public final void setShouldIgnoreFrontendNeedHiddenTrueMsg(boolean z) {
        this.LJJIIZI = z;
    }

    public final void setShouldReplaceBizConversationId(boolean z) {
        this.LJJIII = z;
    }

    public final void setShowOriginalMsgOnScreen(boolean z) {
        this.LJJIJIIJIL = z;
    }

    public final void setTemaiServiceId(int i) {
        this.LIZJ = i;
    }

    public final void setTokenCacheDays(int i) {
        this.LJJJJJL = i;
    }

    public final void setUseOnInitLoadMessage(boolean z) {
        this.LJJIIZ = z;
    }

    public final void setUseRecentLink(boolean z) {
        this.LJJIIJZLJL = z;
    }

    public final void setUseThreadHandlerOpt(boolean z) {
        this.useThreadHandlerOpt = z;
    }

    public final void setUseTokenCache(boolean z) {
        this.LJJJJJ = z;
    }

    public final void setUsingBOE(boolean z) {
        this.LJIJI = z;
    }

    public final void setAppKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIIIZ = str;
    }

    public final void setDbPassword(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJ = str;
    }

    public final void setDeviceId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIIL = str;
    }

    public final void setEnv(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIJ = str;
    }

    public final void setFrontierURL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIIIIZZ = str;
    }

    public final void setHostAppId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJJIFFI = str;
    }

    public final void setHostChannel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJJII = str;
    }

    public final void setHttpRequestHost(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJFF = str;
    }

    public final void setImChannelModel(Set<IMChannelModel> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.LIZLLL = set;
    }

    public final void setPigeonPaaSHost(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJI = str;
    }

    public final void setPigeonPaaSPrefix(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJII = str;
    }

    public final void setUserAgent(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJJI = str;
    }
}
