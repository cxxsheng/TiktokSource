package com.ss.android.ugc.aweme.profile.tab.util;

import X.C2261691DXo;
import X.C2262471DaE;
import X.C2262601DaR;
import X.C399840FfH;
import X.C411420Fxx;
import X.InterfaceC2264241Dd5;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.interfaces.WeakItemDataType;
import com.ss.android.ugc.aweme.profile.model.ProfileAwemeExtKt;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkKt;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.api.data.WeakItem;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS11S1001000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ProfileWeakPostManager implements InterfaceC2264241Dd5 {
    public static final ProfileWeakPostManager LIZ = new ProfileWeakPostManager();

    @Override // X.InterfaceC2264241Dd5
    public final boolean LIZLLL() {
        return ((Boolean) ProfileWeakRefreshExperiment.LIZ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC2264241Dd5
    public final void LIZIZ(Aweme aweme) {
        Object next;
        int iLIZ;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String aid = aweme.getAid();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C2261691DXo.LIZ.getClass();
        String strLJII = C2261691DXo.LJII(aweme);
        if (strLJII != null && strLJII.length() > 0) {
            linkedHashMap.put(new WeakItem(strLJII, C399840FfH.LIZ(aweme), WeakItem.PostType.NORMAL.getValue()), -1);
        }
        Set setKeySet = linkedHashMap.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Iterator it = setKeySet.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((WeakItem) next).LIZIZ(), aid)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        WeakItem weakItem = (WeakItem) next;
        if (weakItem == null || (iLIZ = weakItem.LIZ()) == WeakItemDataType.NONE.getValue()) {
            return;
        }
        ALambdaS11S1001000_9 aLambdaS11S1001000_9 = new ALambdaS11S1001000_9(aid, iLIZ, 1);
        C411420Fxx c411420Fxx = new C411420Fxx();
        c411420Fxx.LIZIZ.putAll(new C2262471DaE(new C2262601DaR(AccountProxyService.userService().getCurUser().getUid(), AccountProxyService.userService().getCurUser().getSecUid(), 1), FormatExtensionKtKt.toJSONString(setKeySet), "22").LIZ());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WeakPost: ");
        sb.append(c411420Fxx.LIZIZ);
        StringBuilderCache.release(sb);
        Lazy lazy = PandaLog.LIZ;
        PandaNetworkKt.LIZ(c411420Fxx, PandaNetApi.WeakPost, aLambdaS11S1001000_9);
    }

    @Override // X.InterfaceC2264241Dd5
    public final void LIZJ(Aweme aweme, Aweme aweme2) {
        if (aweme != null) {
            ProfileAwemeExtKt.LIZ(aweme, aweme2);
        }
    }

    @Override // X.InterfaceC2264241Dd5
    public final boolean LIZ(int i, WeakItemDataType dataType) {
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        if ((i & dataType.getValue()) != 0) {
            return true;
        }
        return false;
    }
}
