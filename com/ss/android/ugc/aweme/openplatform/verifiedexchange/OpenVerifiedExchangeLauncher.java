package com.ss.android.ugc.aweme.openplatform.verifiedexchange;

import X.C0LIH;
import X.C0LIX;
import X.C0LJS;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.openplatform.verifiedexchange.ui.VerifiedExchangeBottomSheetDialogFragment;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class OpenVerifiedExchangeLauncher {
    public final C0LJS LIZ;
    public VerifiedExchangeBottomSheetDialogFragment LIZIZ;
    public final C0LIH LIZJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class VerifiedExchangeResult {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ VerifiedExchangeResult[] $VALUES;
        public static final VerifiedExchangeResult CANCEL;
        public static final VerifiedExchangeResult GRANT_NETWORK_ERR;
        public static final VerifiedExchangeResult INVALID_GRANT;
        public static final VerifiedExchangeResult PARAMS_ERROR;
        public static final VerifiedExchangeResult SUCCESS;

        public static EnumEntries<VerifiedExchangeResult> getEntries() {
            return $ENTRIES;
        }

        public static VerifiedExchangeResult[] values() {
            return (VerifiedExchangeResult[]) $VALUES.clone();
        }

        static {
            VerifiedExchangeResult verifiedExchangeResult = new VerifiedExchangeResult("CANCEL", 0);
            CANCEL = verifiedExchangeResult;
            VerifiedExchangeResult verifiedExchangeResult2 = new VerifiedExchangeResult("SUCCESS", 1);
            SUCCESS = verifiedExchangeResult2;
            VerifiedExchangeResult verifiedExchangeResult3 = new VerifiedExchangeResult("INVALID_GRANT", 2);
            INVALID_GRANT = verifiedExchangeResult3;
            VerifiedExchangeResult verifiedExchangeResult4 = new VerifiedExchangeResult("GRANT_NETWORK_ERR", 3);
            GRANT_NETWORK_ERR = verifiedExchangeResult4;
            VerifiedExchangeResult verifiedExchangeResult5 = new VerifiedExchangeResult("PARAMS_ERROR", 4);
            PARAMS_ERROR = verifiedExchangeResult5;
            VerifiedExchangeResult[] verifiedExchangeResultArr = {verifiedExchangeResult, verifiedExchangeResult2, verifiedExchangeResult3, verifiedExchangeResult4, verifiedExchangeResult5};
            $VALUES = verifiedExchangeResultArr;
            $ENTRIES = EnumEntriesKt.enumEntries(verifiedExchangeResultArr);
        }

        public static VerifiedExchangeResult valueOf(String str) {
            return (VerifiedExchangeResult) Enum.valueOf(VerifiedExchangeResult.class, str);
        }

        public VerifiedExchangeResult(String str, int i) {
        }
    }

    public static JSONObject LIZ(SendAuth$Response sendAuth$Response) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errorCode", sendAuth$Response.errorCode);
            String str = sendAuth$Response.errorMsg;
            if (str != null) {
                jSONObject.put("errorMsg", str);
            }
            String str2 = sendAuth$Response.authCode;
            if (str2 != null) {
                jSONObject.put("authCode", str2);
            }
            String str3 = sendAuth$Response.LIZ;
            if (str3 != null) {
                jSONObject.put("state", str3);
            }
            String str4 = sendAuth$Response.grantedPermissions;
            if (str4 != null) {
                jSONObject.put("grantedPermissions", str4);
                return jSONObject;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ver16.ope93", "bujob", "org/json/JSONException", ProfileManager.VERSION);
            ALog.e("OpenVerifiedExchangeLauncher", e);
        }
        return jSONObject;
    }

    public OpenVerifiedExchangeLauncher(C0LJS params, C0LIX c0lix) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
        this.LIZJ = new C0LIH(c0lix);
    }
}
