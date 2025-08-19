package com.ss.android.ugc.aweme.tc21;

import X.C20693315rU;
import X.C438840H2p;
import X.InterfaceC20693515rW;
import android.content.Context;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.hidden_watermark.NativeHiddenWatermarkUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.tc21.api.TCSchemaCommand;
import com.ss.android.ugc.aweme.tc21.api.TCShareCommandApi;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class ShareTC21ServiceImpl implements ShareTC21Service {
    public static volatile ShareTC21ServiceImpl LIZ;

    public static ShareTC21ServiceImpl LJ() {
        if (LIZ == null) {
            synchronized (ShareTC21ServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ShareTC21ServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static ShareTC21Service LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ShareTC21Service.class, false);
        if (serviceFromMap != null) {
            return (ShareTC21Service) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.tc21.ShareTC21Service
    public final boolean LIZ(String command) {
        Intrinsics.checkNotNullParameter(command, "command");
        Lazy<TCShareCommandApi> lazy = TCSchemaCommand.LIZ;
        if (!StringUtilsKt.isNonNullOrEmpty(command) || !StringsKt__StringsJVMKt.startsWith$default(command, "activity", false, 2, null)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tc21.ShareTC21Service
    public final String LIZLLL(Bitmap bitmap) {
        String str;
        byte[] bArr;
        int[] iArr;
        String str2 = "";
        if (bitmap == null) {
            return "";
        }
        int i = C438840H2p.LIZ;
        try {
            bArr = new byte[128];
            iArr = new int[1];
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.hidden_watermark.HiddenWartermarkUtils", "getHiddenString", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (NativeHiddenWatermarkUtils.retrieveString(bitmap, 1, bArr, iArr) == 0) {
            int i2 = iArr[0];
            byte[] bArr2 = new byte[i2];
            System.arraycopy(bArr, 0, bArr2, 0, i2);
            str = new String(bArr2, "UTF-8");
        } else {
            str = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PicHidden, getPicHiddenString code: ");
        if (str != null) {
            str2 = str;
        }
        sb.append(str2);
        CrashlyticsWrapper.log(4, "CommandObserver", StringBuilderCache.release(sb));
        return str;
    }

    @Override // com.ss.android.ugc.aweme.tc21.ShareTC21Service
    public final void LIZJ(Context context, Map<String, Object> param, InterfaceC20693515rW shareListener) {
        String message;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(shareListener, "shareListener");
        try {
            C20693315rU.LIZJ(context, shareListener, new JSONObject(Json.INSTANCE.map2json(param)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tc.sha137", "stcshdi", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show share dialog, exception: ");
            sb.append(e.getMessage());
            sb.append(", cause: ");
            Throwable cause = e.getCause();
            if (cause != null) {
                message = cause.getMessage();
            } else {
                message = null;
            }
            sb.append(message);
            CrashlyticsWrapper.log(4, "ShareActivity", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.tc21.ShareTC21Service
    public final Schema LIZIZ(int i, String command, String requestTag) throws ExecutionException, InterruptedException {
        String strOptString = "";
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(requestTag, "requestTag");
        Lazy<TCShareCommandApi> lazy = TCSchemaCommand.LIZ;
        try {
            TCShareCommandApi value = TCSchemaCommand.LIZ.getValue();
            HashMap map = new HashMap();
            map.put("carrier_type", String.valueOf(i));
            map.put("code_info", command);
            map.put("source_from", "");
            String str = value.getTC21Schema(requestTag, map).get();
            int iOptInt = new JSONObject(str).optInt("status_code", -1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryTCSchemaParse, statusCode: ");
            sb.append(iOptInt);
            CrashlyticsWrapper.log(4, "ShareCommandActivity", StringBuilderCache.release(sb));
            if (iOptInt != 0) {
                String errorCode = String.valueOf(iOptInt);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("carrierType: ");
                sb2.append(i);
                String type = StringBuilderCache.release(sb2);
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                Intrinsics.checkNotNullParameter(type, "type");
                return null;
            }
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("data");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("share_user_info");
            Schema schema = (Schema) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject), Schema.class);
            schema.setShareUserName(jSONObjectOptJSONObject2.optString("nick_name", ""));
            schema.setShareUserId(jSONObjectOptJSONObject2.optString("user_id", ""));
            schema.setShareUserAvatar((UrlModel) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2.optJSONObject("avatar")), UrlModel.class));
            JSONObject jSONObjectOptJSONObject3 = new JSONObject(str).optJSONObject(MiPushMessage.KEY_EXTRA);
            if (jSONObjectOptJSONObject3 != null) {
                strOptString = jSONObjectOptJSONObject3.optString("logid", "");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("tryTCSchemaParse success, logId: ");
            sb3.append(strOptString);
            CrashlyticsWrapper.log(4, "ShareCommandActivity", StringBuilderCache.release(sb3));
            String errorCode2 = String.valueOf(iOptInt);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("carrierType: ");
            sb4.append(i);
            sb4.append(", ");
            sb4.append(schema.getActivityInfo());
            String type2 = StringBuilderCache.release(sb4);
            Intrinsics.checkNotNullParameter(errorCode2, "errorCode");
            Intrinsics.checkNotNullParameter(type2, "type");
            return schema;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tc.api.tcs", "trtcscpa", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("tryTCSchemaParse Exception: ");
            sb5.append(e.getMessage());
            CrashlyticsWrapper.log(4, "ShareCommandActivity", StringBuilderCache.release(sb5));
            return null;
        }
    }
}
