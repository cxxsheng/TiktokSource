package com.ss.android.ugc.aweme.bizlogic.imcontact.datacheck;

import X.C377300Ek1;
import X.C378740EmL;
import X.C378790EmQ;
import X.C378800EmR;
import X.C378820EmT;
import X.InterfaceC378950Emg;
import com.GlobalProxyLancet;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.bizlogic.imcontact.pack.IMUserPackService;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes54.dex */
public final class IMContactDataDiffCheckParser {
    public final Object LIZ(C378740EmL c378740EmL, Continuation<? super List<C378790EmQ>> continuation) {
        C378820EmT c378820EmT = c378740EmL.LJI;
        if (!c378820EmT.LIZ && !c378820EmT.LIZIZ) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new IMContactDataDiffCheckParser$loadReportData$2(c378740EmL, this, null), continuation);
    }

    public static C377300Ek1 LIZIZ(IMUser iMUser, String str, List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (InterfaceC378950Emg interfaceC378950Emg : IMUserPackService.LIZIZ()) {
            if (!list.contains(C378800EmR.LIZ(interfaceC378950Emg))) {
                JsonObject jsonObjectLIZ = interfaceC378950Emg.LIZ(iMUser);
                String strLIZLLL = interfaceC378950Emg.LIZLLL();
                if (jsonObjectLIZ != null && strLIZLLL.length() > 0) {
                    linkedHashMap.put(strLIZLLL, jsonObjectLIZ);
                }
            }
        }
        String uid = iMUser.getUid();
        if (uid == null) {
            uid = "";
        }
        return new C377300Ek1(uid, linkedHashMap, str);
    }
}
