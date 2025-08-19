package com.ss.android.ugc.aweme.payment.popup;

import X.AnonymousClass0997;
import X.C2332308yE;
import X.InterfaceC2332408yF;
import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.payment.popup.model.ThemeConfigKey;
import com.ss.android.ugc.aweme.payment.popup.model.ThemeConfigResponse;
import com.ss.android.ugc.aweme.payment.repurchase.model.ContentPayCouponApplyResponse;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public final class PopupInfoManager {
    public static ThemeConfigResponse LIZJ;
    public static int LJ;
    public static final Map<String, List<AnonymousClass0997>> LIZ = new LinkedHashMap();
    public static final Map<String, ContentPayCouponApplyResponse> LIZIZ = new LinkedHashMap();
    public static final String LIZLLL = "Popup_InfoManager";

    public static AnonymousClass0997 LIZIZ(String str) {
        List list;
        Object obj = null;
        if (str == null || (list = (List) ((LinkedHashMap) LIZ).get(str)) == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            AnonymousClass0997 anonymousClass0997 = (AnonymousClass0997) next;
            if (anonymousClass0997.LJIIIIZZ == 7 && anonymousClass0997.LJII * 1000 > System.currentTimeMillis()) {
                obj = next;
                break;
            }
        }
        return (AnonymousClass0997) obj;
    }

    public static String LIZJ(String str) {
        ThemeConfigResponse themeConfigResponse;
        List<C2332308yE> list;
        if (str == null) {
            str = ThemeConfigKey.playletCenter.getKey();
        }
        if (str == null || (themeConfigResponse = LIZJ) == null || (list = themeConfigResponse.a) == null) {
            return null;
        }
        for (C2332308yE c2332308yE : list) {
            if (Intrinsics.areEqual(c2332308yE.LIZ, str)) {
                String str2 = c2332308yE.LIZIZ;
                if (str2 == null) {
                    return null;
                }
                return JSONObjectProtectorUtils.getString(new JSONObject(str2), "header_background_url");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public static void LIZ(String str, InterfaceC2332408yF callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        String str2 = LIZLLL;
        ALog.i(str2, "start fetchThemeConfig");
        String strLIZJ = LIZJ(str);
        if (strLIZJ != null) {
            callback.onSuccess(strLIZJ);
            ALog.i(str2, "fetchThemeConfig success getPlayletSkyThemeBg catch and return");
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new PopupInfoManager$fetchPlayletThemeConfig$2(str, callback, null), 3, null);
        }
    }
}
