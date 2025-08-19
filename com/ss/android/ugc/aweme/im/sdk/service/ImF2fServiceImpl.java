package com.ss.android.ugc.aweme.im.sdk.service;

import X.C1383080lzD;
import X.InterfaceC1361170lPs;
import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.im.service.service.IIMF2fService;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class ImF2fServiceImpl implements InterfaceC1361170lPs {
    public static final ImF2fServiceImpl LIZ = new ImF2fServiceImpl();
    public static volatile ImF2fServiceImpl LIZIZ;

    public static ImF2fServiceImpl LIZLLL() {
        if (LIZIZ == null) {
            synchronized (ImF2fServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ImF2fServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    public static IIMF2fService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMF2fService.class, false);
        if (serviceFromMap != null) {
            return (IIMF2fService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IIMF2fService
    public final void LIZ(Context context, String enterFrom, String enterFromLog, String enterMethodLog, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterFromLog, "enterFromLog");
        Intrinsics.checkNotNullParameter(enterMethodLog, "enterMethodLog");
        LIZIZ(context, enterFrom, enterFromLog, enterMethodLog, map, null);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IIMF2fService
    public final void LIZIZ(final Context context, final String enterFrom, final String enterFromLog, final String enterMethodLog, final HashMap<String, String> map, final HashMap<String, String> map2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterFromLog, "enterFromLog");
        Intrinsics.checkNotNullParameter(enterMethodLog, "enterMethodLog");
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(context, enterFrom, "push", null, new AccountProxyService.OnLoginCallback() { // from class: X.0lzE
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    C1383080lzD.LIZ(context, enterFrom, enterFromLog, enterMethodLog, map, map2);
                }
            });
        } else {
            C1383080lzD.LIZ(context, enterFrom, enterFromLog, enterMethodLog, map, map2);
        }
    }
}
