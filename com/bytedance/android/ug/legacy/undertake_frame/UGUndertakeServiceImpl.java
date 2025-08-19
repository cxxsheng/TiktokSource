package com.bytedance.android.ug.legacy.undertake_frame;

import X.C1104770ekK;
import X.C1108600eqV;
import X.C1108610eqW;
import X.C1108620eqX;
import X.C1108630eqY;
import com.bytedance.android.ug.legacy.api.IUGUndertakeService;
import com.bytedance.android.ug.legacy.bargain.BargainNetworkHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class UGUndertakeServiceImpl implements IUGUndertakeService {
    public static volatile UGUndertakeServiceImpl LIZ;

    public static UGUndertakeServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (UGUndertakeServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new UGUndertakeServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.ug.legacy.api.IUGUndertakeService
    public final String LIZIZ() {
        C1108600eqV c1108600eqVLIZLLL;
        C1108600eqV c1108600eqVLIZLLL2;
        C1108610eqW c1108610eqWLIZJ;
        C1108620eqX c1108620eqX = C1108620eqX.LIZ;
        Iterator it = ((ConcurrentHashMap) UGUndertakeBizServerDataFetcher.LIZ()).entrySet().iterator();
        while (true) {
            String strLIZ = "";
            while (it.hasNext()) {
                C1104770ekK c1104770ekK = (C1104770ekK) ((Map.Entry) it.next()).getValue();
                if (strLIZ.length() != 0 || (c1108600eqVLIZLLL = c1104770ekK.LIZLLL()) == null || !c1108600eqVLIZLLL.LIZ() || !C1108630eqY.LIZ(c1104770ekK) || ((c1108600eqVLIZLLL2 = c1104770ekK.LIZLLL()) != null && (c1108610eqWLIZJ = c1108600eqVLIZLLL2.LIZJ()) != null && (strLIZ = c1108610eqWLIZJ.LIZ()) != null)) {
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLoginTrigBizThemeId() called, return themeId = ");
            sb.append(strLIZ);
            CrashlyticsWrapper.log(4, "UGUndertakeFrame", StringBuilderCache.release(sb));
            return strLIZ;
        }
    }

    @Override // com.bytedance.android.ug.legacy.api.IUGUndertakeService
    public final void LIZ(String diversionChannel, String diversionType, String crossToken, String taskType, String gdLabel, String diversionChannelType) {
        Intrinsics.checkNotNullParameter(diversionChannel, "diversionChannel");
        Intrinsics.checkNotNullParameter(diversionType, "diversionType");
        Intrinsics.checkNotNullParameter(crossToken, "crossToken");
        Intrinsics.checkNotNullParameter(taskType, "taskType");
        Intrinsics.checkNotNullParameter(gdLabel, "gdLabel");
        Intrinsics.checkNotNullParameter(diversionChannelType, "diversionChannelType");
        BargainNetworkHelper.LIZJ(diversionChannel, diversionType, crossToken, taskType, gdLabel, diversionChannelType);
    }
}
