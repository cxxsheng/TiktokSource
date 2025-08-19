package com.ss.android.ugc.aweme.miniluna.route;

import X.C12X8;
import X.C2196091AqS;
import X.C2196101AqT;
import X.C2196331Aqq;
import X.C2196381Aqv;
import X.C2196401Aqx;
import X.C2197541Asn;
import X.C2199171AvQ;
import X.C2199881AwZ;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.luna.DiversionDialogTechData;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dsp.luna.MainTitleTagStyle;
import com.ss.android.ugc.aweme.dsp.social.IMusicSocialService;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.settings.GuideUseLunaDialogScene;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS110S0101000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class MusicStreamDiversionDialogRouteAction implements IRouteAction {
    private final boolean checkAllowOpen(Bundle bundle) {
        String string;
        String strUrlDecode;
        if (bundle == null || (string = bundle.getString("support_app_id")) == null || (strUrlDecode = urlDecode(string)) == null || strUrlDecode.length() <= 0) {
            return true;
        }
        return inSupportAppIdList(strUrlDecode);
    }

    private final String urlDecode(String str) {
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.rou.mus10", "urdec", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            return null;
        }
    }

    private final MainTitleTagStyle getMainTitleTagStyle(Integer num) {
        if (num != null) {
            if (num.intValue() == 0) {
                return MainTitleTagStyle.DEFAULT;
            }
            if (num.intValue() == 1) {
                return MainTitleTagStyle.VIP;
            }
            if (num.intValue() == 2) {
                return MainTitleTagStyle.HIGH_QUALITY;
            }
        }
        return MainTitleTagStyle.DEFAULT;
    }

    private final boolean inSupportAppIdList(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            int appId = AppContextManager.INSTANCE.getAppId();
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            forEachInt(jSONArray, new ALambdaS110S0101000_4(appId, booleanRef, 5));
            return booleanRef.element;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.rou.mus10", "insupappidli", "org/json/JSONException", ProfileManager.VERSION);
            return true;
        }
    }

    private final void forEachInt(JSONArray jSONArray, Function1<? super Integer, Unit> function1) {
        try {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                function1.invoke(Integer.valueOf(jSONArray.optInt(i)));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.rou.mus10", "foeaint3", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0118 A[Catch: Exception -> 0x03e7, TryCatch #4 {Exception -> 0x03e7, blocks: (B:12:0x0023, B:14:0x0034, B:17:0x003c, B:19:0x0044, B:47:0x0083, B:50:0x0088, B:53:0x0090, B:55:0x0098, B:85:0x00dc, B:87:0x00e4, B:97:0x00f8, B:99:0x0100, B:106:0x010f, B:108:0x0118, B:111:0x0122, B:115:0x012e, B:118:0x013d, B:121:0x014c, B:125:0x0158, B:128:0x0163, B:131:0x016e, B:134:0x0179, B:137:0x0183, B:138:0x0187, B:140:0x0193, B:141:0x0199, B:143:0x019f, B:149:0x01af, B:150:0x01b1, B:156:0x01d4, B:155:0x01c8, B:148:0x01ac, B:60:0x00a3, B:62:0x00ab, B:70:0x00ba, B:72:0x00c2, B:24:0x004f, B:26:0x0057, B:34:0x0066, B:36:0x006e, B:152:0x01b7, B:153:0x01c1), top: B:217:0x0023, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0122 A[Catch: Exception -> 0x03e7, TryCatch #4 {Exception -> 0x03e7, blocks: (B:12:0x0023, B:14:0x0034, B:17:0x003c, B:19:0x0044, B:47:0x0083, B:50:0x0088, B:53:0x0090, B:55:0x0098, B:85:0x00dc, B:87:0x00e4, B:97:0x00f8, B:99:0x0100, B:106:0x010f, B:108:0x0118, B:111:0x0122, B:115:0x012e, B:118:0x013d, B:121:0x014c, B:125:0x0158, B:128:0x0163, B:131:0x016e, B:134:0x0179, B:137:0x0183, B:138:0x0187, B:140:0x0193, B:141:0x0199, B:143:0x019f, B:149:0x01af, B:150:0x01b1, B:156:0x01d4, B:155:0x01c8, B:148:0x01ac, B:60:0x00a3, B:62:0x00ab, B:70:0x00ba, B:72:0x00c2, B:24:0x004f, B:26:0x0057, B:34:0x0066, B:36:0x006e, B:152:0x01b7, B:153:0x01c1), top: B:217:0x0023, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x012e A[Catch: Exception -> 0x03e7, TryCatch #4 {Exception -> 0x03e7, blocks: (B:12:0x0023, B:14:0x0034, B:17:0x003c, B:19:0x0044, B:47:0x0083, B:50:0x0088, B:53:0x0090, B:55:0x0098, B:85:0x00dc, B:87:0x00e4, B:97:0x00f8, B:99:0x0100, B:106:0x010f, B:108:0x0118, B:111:0x0122, B:115:0x012e, B:118:0x013d, B:121:0x014c, B:125:0x0158, B:128:0x0163, B:131:0x016e, B:134:0x0179, B:137:0x0183, B:138:0x0187, B:140:0x0193, B:141:0x0199, B:143:0x019f, B:149:0x01af, B:150:0x01b1, B:156:0x01d4, B:155:0x01c8, B:148:0x01ac, B:60:0x00a3, B:62:0x00ab, B:70:0x00ba, B:72:0x00c2, B:24:0x004f, B:26:0x0057, B:34:0x0066, B:36:0x006e, B:152:0x01b7, B:153:0x01c1), top: B:217:0x0023, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x013d A[Catch: Exception -> 0x03e7, TryCatch #4 {Exception -> 0x03e7, blocks: (B:12:0x0023, B:14:0x0034, B:17:0x003c, B:19:0x0044, B:47:0x0083, B:50:0x0088, B:53:0x0090, B:55:0x0098, B:85:0x00dc, B:87:0x00e4, B:97:0x00f8, B:99:0x0100, B:106:0x010f, B:108:0x0118, B:111:0x0122, B:115:0x012e, B:118:0x013d, B:121:0x014c, B:125:0x0158, B:128:0x0163, B:131:0x016e, B:134:0x0179, B:137:0x0183, B:138:0x0187, B:140:0x0193, B:141:0x0199, B:143:0x019f, B:149:0x01af, B:150:0x01b1, B:156:0x01d4, B:155:0x01c8, B:148:0x01ac, B:60:0x00a3, B:62:0x00ab, B:70:0x00ba, B:72:0x00c2, B:24:0x004f, B:26:0x0057, B:34:0x0066, B:36:0x006e, B:152:0x01b7, B:153:0x01c1), top: B:217:0x0023, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0158 A[Catch: Exception -> 0x03e7, TryCatch #4 {Exception -> 0x03e7, blocks: (B:12:0x0023, B:14:0x0034, B:17:0x003c, B:19:0x0044, B:47:0x0083, B:50:0x0088, B:53:0x0090, B:55:0x0098, B:85:0x00dc, B:87:0x00e4, B:97:0x00f8, B:99:0x0100, B:106:0x010f, B:108:0x0118, B:111:0x0122, B:115:0x012e, B:118:0x013d, B:121:0x014c, B:125:0x0158, B:128:0x0163, B:131:0x016e, B:134:0x0179, B:137:0x0183, B:138:0x0187, B:140:0x0193, B:141:0x0199, B:143:0x019f, B:149:0x01af, B:150:0x01b1, B:156:0x01d4, B:155:0x01c8, B:148:0x01ac, B:60:0x00a3, B:62:0x00ab, B:70:0x00ba, B:72:0x00c2, B:24:0x004f, B:26:0x0057, B:34:0x0066, B:36:0x006e, B:152:0x01b7, B:153:0x01c1), top: B:217:0x0023, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0163 A[Catch: Exception -> 0x03e7, TryCatch #4 {Exception -> 0x03e7, blocks: (B:12:0x0023, B:14:0x0034, B:17:0x003c, B:19:0x0044, B:47:0x0083, B:50:0x0088, B:53:0x0090, B:55:0x0098, B:85:0x00dc, B:87:0x00e4, B:97:0x00f8, B:99:0x0100, B:106:0x010f, B:108:0x0118, B:111:0x0122, B:115:0x012e, B:118:0x013d, B:121:0x014c, B:125:0x0158, B:128:0x0163, B:131:0x016e, B:134:0x0179, B:137:0x0183, B:138:0x0187, B:140:0x0193, B:141:0x0199, B:143:0x019f, B:149:0x01af, B:150:0x01b1, B:156:0x01d4, B:155:0x01c8, B:148:0x01ac, B:60:0x00a3, B:62:0x00ab, B:70:0x00ba, B:72:0x00c2, B:24:0x004f, B:26:0x0057, B:34:0x0066, B:36:0x006e, B:152:0x01b7, B:153:0x01c1), top: B:217:0x0023, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x016e A[Catch: Exception -> 0x03e7, TryCatch #4 {Exception -> 0x03e7, blocks: (B:12:0x0023, B:14:0x0034, B:17:0x003c, B:19:0x0044, B:47:0x0083, B:50:0x0088, B:53:0x0090, B:55:0x0098, B:85:0x00dc, B:87:0x00e4, B:97:0x00f8, B:99:0x0100, B:106:0x010f, B:108:0x0118, B:111:0x0122, B:115:0x012e, B:118:0x013d, B:121:0x014c, B:125:0x0158, B:128:0x0163, B:131:0x016e, B:134:0x0179, B:137:0x0183, B:138:0x0187, B:140:0x0193, B:141:0x0199, B:143:0x019f, B:149:0x01af, B:150:0x01b1, B:156:0x01d4, B:155:0x01c8, B:148:0x01ac, B:60:0x00a3, B:62:0x00ab, B:70:0x00ba, B:72:0x00c2, B:24:0x004f, B:26:0x0057, B:34:0x0066, B:36:0x006e, B:152:0x01b7, B:153:0x01c1), top: B:217:0x0023, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0179 A[Catch: Exception -> 0x03e7, TryCatch #4 {Exception -> 0x03e7, blocks: (B:12:0x0023, B:14:0x0034, B:17:0x003c, B:19:0x0044, B:47:0x0083, B:50:0x0088, B:53:0x0090, B:55:0x0098, B:85:0x00dc, B:87:0x00e4, B:97:0x00f8, B:99:0x0100, B:106:0x010f, B:108:0x0118, B:111:0x0122, B:115:0x012e, B:118:0x013d, B:121:0x014c, B:125:0x0158, B:128:0x0163, B:131:0x016e, B:134:0x0179, B:137:0x0183, B:138:0x0187, B:140:0x0193, B:141:0x0199, B:143:0x019f, B:149:0x01af, B:150:0x01b1, B:156:0x01d4, B:155:0x01c8, B:148:0x01ac, B:60:0x00a3, B:62:0x00ab, B:70:0x00ba, B:72:0x00c2, B:24:0x004f, B:26:0x0057, B:34:0x0066, B:36:0x006e, B:152:0x01b7, B:153:0x01c1), top: B:217:0x0023, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0183 A[Catch: Exception -> 0x03e7, TryCatch #4 {Exception -> 0x03e7, blocks: (B:12:0x0023, B:14:0x0034, B:17:0x003c, B:19:0x0044, B:47:0x0083, B:50:0x0088, B:53:0x0090, B:55:0x0098, B:85:0x00dc, B:87:0x00e4, B:97:0x00f8, B:99:0x0100, B:106:0x010f, B:108:0x0118, B:111:0x0122, B:115:0x012e, B:118:0x013d, B:121:0x014c, B:125:0x0158, B:128:0x0163, B:131:0x016e, B:134:0x0179, B:137:0x0183, B:138:0x0187, B:140:0x0193, B:141:0x0199, B:143:0x019f, B:149:0x01af, B:150:0x01b1, B:156:0x01d4, B:155:0x01c8, B:148:0x01ac, B:60:0x00a3, B:62:0x00ab, B:70:0x00ba, B:72:0x00c2, B:24:0x004f, B:26:0x0057, B:34:0x0066, B:36:0x006e, B:152:0x01b7, B:153:0x01c1), top: B:217:0x0023, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0193 A[Catch: Exception -> 0x03e7, TryCatch #4 {Exception -> 0x03e7, blocks: (B:12:0x0023, B:14:0x0034, B:17:0x003c, B:19:0x0044, B:47:0x0083, B:50:0x0088, B:53:0x0090, B:55:0x0098, B:85:0x00dc, B:87:0x00e4, B:97:0x00f8, B:99:0x0100, B:106:0x010f, B:108:0x0118, B:111:0x0122, B:115:0x012e, B:118:0x013d, B:121:0x014c, B:125:0x0158, B:128:0x0163, B:131:0x016e, B:134:0x0179, B:137:0x0183, B:138:0x0187, B:140:0x0193, B:141:0x0199, B:143:0x019f, B:149:0x01af, B:150:0x01b1, B:156:0x01d4, B:155:0x01c8, B:148:0x01ac, B:60:0x00a3, B:62:0x00ab, B:70:0x00ba, B:72:0x00c2, B:24:0x004f, B:26:0x0057, B:34:0x0066, B:36:0x006e, B:152:0x01b7, B:153:0x01c1), top: B:217:0x0023, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01ac A[Catch: Exception -> 0x03e7, TryCatch #4 {Exception -> 0x03e7, blocks: (B:12:0x0023, B:14:0x0034, B:17:0x003c, B:19:0x0044, B:47:0x0083, B:50:0x0088, B:53:0x0090, B:55:0x0098, B:85:0x00dc, B:87:0x00e4, B:97:0x00f8, B:99:0x0100, B:106:0x010f, B:108:0x0118, B:111:0x0122, B:115:0x012e, B:118:0x013d, B:121:0x014c, B:125:0x0158, B:128:0x0163, B:131:0x016e, B:134:0x0179, B:137:0x0183, B:138:0x0187, B:140:0x0193, B:141:0x0199, B:143:0x019f, B:149:0x01af, B:150:0x01b1, B:156:0x01d4, B:155:0x01c8, B:148:0x01ac, B:60:0x00a3, B:62:0x00ab, B:70:0x00ba, B:72:0x00c2, B:24:0x004f, B:26:0x0057, B:34:0x0066, B:36:0x006e, B:152:0x01b7, B:153:0x01c1), top: B:217:0x0023, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01b7 A[Catch: Exception -> 0x01c7, TRY_ENTER, TryCatch #3 {Exception -> 0x01c7, blocks: (B:152:0x01b7, B:153:0x01c1), top: B:215:0x01b5, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01c1 A[Catch: Exception -> 0x01c7, TRY_LEAVE, TryCatch #3 {Exception -> 0x01c7, blocks: (B:152:0x01b7, B:153:0x01c1), top: B:215:0x01b5, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083 A[Catch: Exception -> 0x03e7, TryCatch #4 {Exception -> 0x03e7, blocks: (B:12:0x0023, B:14:0x0034, B:17:0x003c, B:19:0x0044, B:47:0x0083, B:50:0x0088, B:53:0x0090, B:55:0x0098, B:85:0x00dc, B:87:0x00e4, B:97:0x00f8, B:99:0x0100, B:106:0x010f, B:108:0x0118, B:111:0x0122, B:115:0x012e, B:118:0x013d, B:121:0x014c, B:125:0x0158, B:128:0x0163, B:131:0x016e, B:134:0x0179, B:137:0x0183, B:138:0x0187, B:140:0x0193, B:141:0x0199, B:143:0x019f, B:149:0x01af, B:150:0x01b1, B:156:0x01d4, B:155:0x01c8, B:148:0x01ac, B:60:0x00a3, B:62:0x00ab, B:70:0x00ba, B:72:0x00c2, B:24:0x004f, B:26:0x0057, B:34:0x0066, B:36:0x006e, B:152:0x01b7, B:153:0x01c1), top: B:217:0x0023, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00dc A[Catch: Exception -> 0x03e7, TRY_ENTER, TryCatch #4 {Exception -> 0x03e7, blocks: (B:12:0x0023, B:14:0x0034, B:17:0x003c, B:19:0x0044, B:47:0x0083, B:50:0x0088, B:53:0x0090, B:55:0x0098, B:85:0x00dc, B:87:0x00e4, B:97:0x00f8, B:99:0x0100, B:106:0x010f, B:108:0x0118, B:111:0x0122, B:115:0x012e, B:118:0x013d, B:121:0x014c, B:125:0x0158, B:128:0x0163, B:131:0x016e, B:134:0x0179, B:137:0x0183, B:138:0x0187, B:140:0x0193, B:141:0x0199, B:143:0x019f, B:149:0x01af, B:150:0x01b1, B:156:0x01d4, B:155:0x01c8, B:148:0x01ac, B:60:0x00a3, B:62:0x00ab, B:70:0x00ba, B:72:0x00c2, B:24:0x004f, B:26:0x0057, B:34:0x0066, B:36:0x006e, B:152:0x01b7, B:153:0x01c1), top: B:217:0x0023, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00f8 A[Catch: Exception -> 0x03e7, TryCatch #4 {Exception -> 0x03e7, blocks: (B:12:0x0023, B:14:0x0034, B:17:0x003c, B:19:0x0044, B:47:0x0083, B:50:0x0088, B:53:0x0090, B:55:0x0098, B:85:0x00dc, B:87:0x00e4, B:97:0x00f8, B:99:0x0100, B:106:0x010f, B:108:0x0118, B:111:0x0122, B:115:0x012e, B:118:0x013d, B:121:0x014c, B:125:0x0158, B:128:0x0163, B:131:0x016e, B:134:0x0179, B:137:0x0183, B:138:0x0187, B:140:0x0193, B:141:0x0199, B:143:0x019f, B:149:0x01af, B:150:0x01b1, B:156:0x01d4, B:155:0x01c8, B:148:0x01ac, B:60:0x00a3, B:62:0x00ab, B:70:0x00ba, B:72:0x00c2, B:24:0x004f, B:26:0x0057, B:34:0x0066, B:36:0x006e, B:152:0x01b7, B:153:0x01c1), top: B:217:0x0023, inners: #3 }] */
    @Override // com.bytedance.router.route.IRouteAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object open(android.content.Context r83, java.lang.String r84, android.os.Bundle r85) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1017
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniluna.route.MusicStreamDiversionDialogRouteAction.open(android.content.Context, java.lang.String, android.os.Bundle):java.lang.Object");
    }

    private final void navigate2LunaMV(String str, C12X8 zlinkParams, Integer num, Long l, C2196401Aqx c2196401Aqx, HashMap<String, String> map, boolean z) {
        if (str == null) {
            UIUtils.displayToast(AppMonitor.INSTANCE.getCurrentActivity(), "跳转失败");
            return;
        }
        GuideUseLunaUtils guideUseLunaUtils = GuideUseLunaUtils.LIZ;
        c2196401Aqx.LIZ(GuideUseLunaUtils.LIZIZ);
        AFLambdaS356S0000000_4 aFLambdaS356S0000000_4 = AFLambdaS356S0000000_4.get$arr$(439);
        Intrinsics.checkNotNullParameter(zlinkParams, "zlinkParams");
        C2199171AvQ.LIZJ(null, zlinkParams);
        guideUseLunaUtils.LJIILIIL(str, null, NetMediaType.MV, zlinkParams, num, l, c2196401Aqx, map, z, aFLambdaS356S0000000_4, null, null, null, null);
    }

    private final void navigate2LunaTrack(String str, C12X8 c12x8, Integer num, Long l, C2196381Aqv c2196381Aqv, HashMap<String, String> map, boolean z, C2196101AqT c2196101AqT) {
        String str2;
        String value;
        int i;
        C2197541Asn c2197541Asn;
        C2197541Asn c2197541Asn2;
        C2196331Aqq c2196331Aqq;
        C2197541Asn c2197541Asn3;
        DiversionDialogTechData diversionDialogTechData;
        if (str == null) {
            UIUtils.displayToast(AppMonitor.INSTANCE.getCurrentActivity(), "跳转失败");
            return;
        }
        if (c2196101AqT != null && (c2197541Asn3 = c2196101AqT.LJFF) != null && (diversionDialogTechData = c2197541Asn3.LJIJJ) != null) {
            str2 = diversionDialogTechData.a;
        } else {
            str2 = null;
        }
        c2196381Aqv.LJFF = str2;
        if (c2196101AqT == null || (c2197541Asn2 = c2196101AqT.LJFF) == null || (c2196331Aqq = c2197541Asn2.LJIILJJIL) == null || (value = c2196331Aqq.LJ) == null) {
            GuideUseLunaDialogScene.Companion.getClass();
            value = GuideUseLunaDialogScene.COMMENT.getValue();
        }
        c2196381Aqv.LJI = value;
        if (c2196101AqT != null && (c2197541Asn = c2196101AqT.LJFF) != null) {
            i = c2197541Asn.LJIILIIL;
        } else {
            i = 0;
        }
        c2196381Aqv.LJII = Integer.valueOf(i);
        HashMap<String, String> mapLIZ = C2196091AqS.LIZ(map, c2196101AqT);
        GuideUseLunaUtils guideUseLunaUtils = GuideUseLunaUtils.LIZ;
        c2196381Aqv.LIZ(GuideUseLunaUtils.LIZIZ);
        guideUseLunaUtils.LJIIL(str, c12x8, num, l, c2196381Aqv, mapLIZ, z, AFLambdaS356S0000000_4.get$arr$(440));
    }

    public final void navigate2Luna(String str, String str2, C12X8 c12x8, Integer num, Long l, C2196381Aqv c2196381Aqv, C2196401Aqx c2196401Aqx, HashMap<String, String> map, boolean z, C2196101AqT c2196101AqT) {
        if (Intrinsics.areEqual(str2, NetMediaType.MV.getServerValue())) {
            navigate2LunaMV(str, c12x8, num, l, c2196401Aqx, map, z);
        } else {
            navigate2LunaTrack(str, c12x8, num, l, c2196381Aqv, map, z, c2196101AqT);
        }
    }

    private final void logDirectToLunaDialogShow(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Integer num, Long l, GuideUseLunaDialogScene guideUseLunaDialogScene, int i, String str9, HashMap<String, String> map, String str10) {
        String strLJFF;
        String str11 = str6;
        if (str11 == null) {
            str11 = "";
        }
        IMusicSocialService iMusicSocialService = (IMusicSocialService) C2199881AwZ.LIZ(Reflection.getOrCreateKotlinClass(IMusicSocialService.class));
        if (iMusicSocialService != null) {
            strLJFF = iMusicSocialService.LJFF(num);
        } else {
            strLJFF = null;
        }
        MusicLoggerUtil.LJJLIL(str, str2, str3, str4, str5, str11, str7, str8, null, null, null, num, l, strLJFF, null, guideUseLunaDialogScene, i, str9, map, str10, 18176);
    }
}
