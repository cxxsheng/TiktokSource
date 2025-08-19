package com.bytedance.bdp.bdpbase.schema;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SchemaChecker {
    public static final SchemaChecker INSTANCE = new SchemaChecker();

    @Deprecated(message = "use string parameter")
    public final SchemaInfo.BdpsumCheckResult checkBdpSum(SchemaInfo schemaInfo) {
        SchemaInfo.BdpsumCheckResult bdpsumCheckResultCheckBdpSum;
        if (schemaInfo == null || (bdpsumCheckResultCheckBdpSum = INSTANCE.checkBdpSum(schemaInfo.toSchema())) == null) {
            return SchemaInfo.BdpsumCheckResult.NONE;
        }
        return bdpsumCheckResultCheckBdpSum;
    }

    public final SchemaInfo.SceneCheckResult checkScene(SchemaInfo schemaInfo) {
        if (schemaInfo == null) {
            return SchemaInfo.SceneCheckResult.NONE;
        }
        String scene = schemaInfo.getScene();
        if (TextUtils.isEmpty(scene)) {
            return SchemaInfo.SceneCheckResult.NONE;
        }
        if (Intrinsics.areEqual(scene, "0")) {
            return SchemaInfo.SceneCheckResult.DEFAULT;
        }
        return SchemaInfo.SceneCheckResult.NORMAL;
    }

    public final boolean isNormalUri(String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            Uri.parse(uri).getQueryParameterNames();
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.sc.sch13", "isnoruri", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @JvmStatic
    public static final String techTypeToMpTypeString(int i) {
        if (i != 0 && i != 1) {
            if (i != 2) {
                if (i != 6) {
                    if (i != 7) {
                        if (i != 16) {
                            if (i != 17) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("unknown:");
                                sb.append(i);
                                return StringBuilderCache.release(sb);
                            }
                            return "interaction_game";
                        }
                        return "sonic_game";
                    }
                    return "sc_game";
                }
                return "micro_app";
            }
            return "micro_game";
        }
        return "micro_app";
    }

    public final SchemaInfo.LaunchFromCheckResult checkLaunchFrom(SchemaInfo schemaInfo) {
        String strOptString;
        if (schemaInfo == null) {
            return SchemaInfo.LaunchFromCheckResult.NEITHER;
        }
        boolean z = !TextUtils.isEmpty(schemaInfo.getCustomField("launch_from"));
        JSONObject bdpLog = schemaInfo.getBdpLog();
        if (bdpLog != null) {
            strOptString = bdpLog.optString("launch_from");
        } else {
            strOptString = null;
        }
        if (!TextUtils.isEmpty(strOptString)) {
            if (z) {
                return SchemaInfo.LaunchFromCheckResult.BOTH;
            }
            return SchemaInfo.LaunchFromCheckResult.INNER;
        }
        if (z) {
            return SchemaInfo.LaunchFromCheckResult.OUTER;
        }
        return SchemaInfo.LaunchFromCheckResult.NEITHER;
    }

    public final SchemaInfo.LocationCheckResult checkLocation(SchemaInfo schemaInfo) {
        String strOptString;
        if (schemaInfo == null) {
            return SchemaInfo.LocationCheckResult.NEITHER;
        }
        boolean z = !TextUtils.isEmpty(schemaInfo.getCustomField("location"));
        JSONObject bdpLog = schemaInfo.getBdpLog();
        if (bdpLog != null) {
            strOptString = bdpLog.optString("location");
        } else {
            strOptString = null;
        }
        if (!TextUtils.isEmpty(strOptString)) {
            if (z) {
                return SchemaInfo.LocationCheckResult.BOTH;
            }
            return SchemaInfo.LocationCheckResult.INNER;
        }
        if (z) {
            return SchemaInfo.LocationCheckResult.OUTER;
        }
        return SchemaInfo.LocationCheckResult.NEITHER;
    }

    public final SchemaInfo.TTidCheckResult checkTTid(SchemaInfo schemaInfo) {
        String strOptString;
        if (schemaInfo == null) {
            return SchemaInfo.TTidCheckResult.NEITHER;
        }
        boolean z = !TextUtils.isEmpty(schemaInfo.getCustomField("ttid"));
        JSONObject bdpLog = schemaInfo.getBdpLog();
        if (bdpLog != null) {
            strOptString = bdpLog.optString("ttid");
        } else {
            strOptString = null;
        }
        if (!TextUtils.isEmpty(strOptString)) {
            if (z) {
                return SchemaInfo.TTidCheckResult.BOTH;
            }
            return SchemaInfo.TTidCheckResult.INNER;
        }
        if (z) {
            return SchemaInfo.TTidCheckResult.OUTER;
        }
        return SchemaInfo.TTidCheckResult.NEITHER;
    }

    @JvmStatic
    public static final int getTechTypeFromAppId(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        try {
            if (appId.length() == 20) {
                String strSubstring = appId.substring(18);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                CharsKt.checkRadix(16);
                return Integer.parseInt(strSubstring, 16);
            }
            SchemaInfo.Companion companion = SchemaInfo.Companion;
            if (!companion.getUC_APP_SET$bdp_base_release().contains(appId)) {
                if (!companion.getLYNX_APP_ID_SET$bdp_base_release().contains(appId)) {
                    return 0;
                }
                return 10;
            }
            return 7;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.sc.sch13", "gtectyfappid", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    public final SchemaInfo.BdpsumCheckResult checkBdpSum(String str) throws NoSuchAlgorithmException {
        if (TextUtils.isEmpty(str)) {
            return SchemaInfo.BdpsumCheckResult.NONE;
        }
        Intrinsics.checkNotNull(str);
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"&bdpsum="}, false, 0, 6, (Object) null);
        if (listSplit$default.size() < 2) {
            return SchemaInfo.BdpsumCheckResult.NONE;
        }
        String str2 = (String) listSplit$default.get(1);
        String strGenBdpSum$bdp_base_release = genBdpSum$bdp_base_release((String) listSplit$default.get(0));
        if (TextUtils.isEmpty(str2)) {
            return SchemaInfo.BdpsumCheckResult.NONE;
        }
        if (TextUtils.isEmpty(strGenBdpSum$bdp_base_release)) {
            return SchemaInfo.BdpsumCheckResult.ERROR;
        }
        if (Intrinsics.areEqual(str2, strGenBdpSum$bdp_base_release)) {
            return SchemaInfo.BdpsumCheckResult.NORMAL;
        }
        return SchemaInfo.BdpsumCheckResult.ERROR;
    }

    public final String genBdpSum$bdp_base_release(String str) throws NoSuchAlgorithmException {
        String schemaOriStr = str;
        Intrinsics.checkNotNullParameter(schemaOriStr, "schemaOriStr");
        if (TextUtils.isEmpty(schemaOriStr)) {
            return "";
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) schemaOriStr, (CharSequence) "://", false, 2, (Object) null)) {
            String[] strArr = (String[]) StringsKt__StringsKt.split$default((CharSequence) schemaOriStr, new String[]{"://"}, false, 0, 6, (Object) null).toArray(new String[0]);
            if (strArr.length < 2) {
                return "";
            }
            schemaOriStr = strArr[1];
        }
        StringBuilder sb = StringBuilderCache.get();
        String strSubstring = schemaOriStr.substring(0, 10);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        sb.append("bytetimordance");
        String strSubstring2 = schemaOriStr.substring(10);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        sb.append(strSubstring2);
        String schemaMd5 = CharacterUtils.md5Hex(StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(schemaMd5)) {
            return "";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        Intrinsics.checkNotNullExpressionValue(schemaMd5, "schemaMd5");
        String strSubstring3 = schemaMd5.substring(2, 6);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        sb2.append(strSubstring3);
        String strSubstring4 = schemaMd5.substring(20, 23);
        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
        sb2.append(strSubstring4);
        return StringBuilderCache.release(sb2);
    }
}
