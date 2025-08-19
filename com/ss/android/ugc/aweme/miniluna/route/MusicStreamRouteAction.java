package com.ss.android.ugc.aweme.miniluna.route;

import X.C1900440zRf;
import X.C2191561Aj9;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.route.ICustomIntentRoute;
import com.bytedance.router.route.IRouteAction;
import com.bytedance.router.route.ISafeRoute;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.abtest.bean.DspOfflineEvaluationAB;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.entrance.EntranceUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS110S0101000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class MusicStreamRouteAction implements IRouteAction, ICustomIntentRoute, ISafeRoute {
    public static final C2191561Aj9 Companion = new Object() { // from class: X.1Aj9
    };

    private final Integer getIntValue(String str) {
        Integer numValueOf = null;
        if (str == null) {
            return null;
        }
        try {
            numValueOf = Integer.valueOf(Integer.parseInt(str));
            return numValueOf;
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.rou.mus3", "gint3va", "java/lang/NumberFormatException", ProfileManager.VERSION);
            return numValueOf;
        }
    }

    private final String urlDecode(String str) {
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.rou.mus3", "urdec", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            return null;
        }
    }

    private final boolean inSupportAppIdList(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            int appId = AppContextManager.INSTANCE.getAppId();
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            forEachInt(jSONArray, new ALambdaS110S0101000_4(appId, booleanRef, 6));
            return booleanRef.element;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.rou.mus3", "insupappidli", "org/json/JSONException", ProfileManager.VERSION);
            return true;
        }
    }

    private final List<String> toStringList(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        try {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(jSONArray.opt(i).toString());
            }
            return arrayList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min4.rou.mus3", "tstrli", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    private final boolean checkAllowOpen(Bundle bundle) {
        String string;
        String strUrlDecode;
        String strLJFF;
        if (bundle == null || (string = bundle.getString("support_app_id")) == null || (strUrlDecode = urlDecode(string)) == null || strUrlDecode.length() <= 0 || 1 == 0 || inSupportAppIdList(strUrlDecode)) {
            return true;
        }
        String string2 = bundle.getString("error_toast");
        if (string2 == null || (strLJFF = urlDecode(string2)) == null || strLJFF.length() <= 0) {
            strLJFF = C1900440zRf.LJFF(R.string.__res_0x7f115c16);
        }
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), strLJFF, null, null, 0, false, null, false, 252, null);
        return false;
    }

    private final void forEachInt(JSONArray jSONArray, Function1<? super Integer, Unit> function1) {
        try {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                function1.invoke(Integer.valueOf(jSONArray.optInt(i)));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.rou.mus3", "foeaint3", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.bytedance.router.route.ICustomIntentRoute
    public Intent getIntent(Context context, String str, Bundle bundle) {
        String string = null;
        if (context == null) {
            return null;
        }
        if (bundle != null) {
            string = bundle.getString("mini_luna");
        }
        if (Intrinsics.areEqual(string, ProfileManager.VERSION)) {
            return buildMiniIntent(context, str, bundle);
        }
        return buildDspIntent(context, str, bundle);
    }

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(final Context context, String str, Bundle bundle) {
        String string;
        final Intent intentBuildMiniIntent;
        if (context == null) {
            return Boolean.TRUE;
        }
        if (str != null) {
            MusicLoggerUtil.LJJJJJL(str);
        }
        if (!checkAllowOpen(bundle)) {
            return Boolean.TRUE;
        }
        if (bundle != null) {
            string = bundle.getString("mini_luna");
        } else {
            string = null;
        }
        boolean z = true;
        if (!Intrinsics.areEqual(string, ProfileManager.VERSION) && ((Number) DspOfflineEvaluationAB.LIZ.getValue()).longValue() <= 0) {
            z = false;
            intentBuildMiniIntent = buildDspIntent(context, str, bundle);
        } else {
            intentBuildMiniIntent = buildMiniIntent(context, str, bundle);
        }
        if (intentBuildMiniIntent == null) {
            return Boolean.TRUE;
        }
        if (!AccountProxyService.userService().isLogin() && !z) {
            AccountProxyService.showLogin(context, "", "", null, new AccountProxyService.OnLoginCallback() { // from class: X.1Aj8
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle2) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle2);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    EntranceUtils entranceUtils = EntranceUtils.LIZ;
                    Context context2 = context;
                    Intent intent = intentBuildMiniIntent;
                    entranceUtils.getClass();
                    EntranceUtils.LJI(context2, intent);
                }
            });
        } else {
            EntranceUtils.LIZ.getClass();
            EntranceUtils.LJI(context, intentBuildMiniIntent);
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final android.content.Intent buildDspIntent(android.content.Context r13, java.lang.String r14, android.os.Bundle r15) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniluna.route.MusicStreamRouteAction.buildDspIntent(android.content.Context, java.lang.String, android.os.Bundle):android.content.Intent");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00de  */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final android.content.Intent buildMiniIntent(android.content.Context r36, java.lang.String r37, android.os.Bundle r38) {
        /*
            Method dump skipped, instructions count: 692
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniluna.route.MusicStreamRouteAction.buildMiniIntent(android.content.Context, java.lang.String, android.os.Bundle):android.content.Intent");
    }
}
