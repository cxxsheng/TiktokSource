package com.bytedance.bdp.app.miniapp.se.video.anchor;

import X.C1807490x1k;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.se.video.model.VideoAppInfo;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class VideoMicroAppAnchorInfo implements Serializable {
    public static final C1807490x1k Companion = new Object() { // from class: X.0x1k
    };
    public final VideoAppInfo appInfo;
    public final String extraAnchor;

    public final String getAnchorDescription() {
        JSONObject jSONObjectLIZ = LIZ();
        if (jSONObjectLIZ != null) {
            return jSONObjectLIZ.optString(MiPushMessage.KEY_DESC);
        }
        return null;
    }

    public final String getAnchorTitle() {
        String strOptString;
        JSONObject jSONObjectLIZ = LIZ();
        if (jSONObjectLIZ == null || (strOptString = jSONObjectLIZ.optString(MiPushMessage.KEY_TITLE)) == null) {
            return "";
        }
        return strOptString;
    }

    public final boolean isAnchorShow() {
        JSONObject jSONObjectLIZ = LIZ();
        if (jSONObjectLIZ == null || !jSONObjectLIZ.optBoolean("show", false)) {
            return false;
        }
        return true;
    }

    public final JSONObject LIZ() {
        Object objCreateFailure;
        try {
            objCreateFailure = new JSONObject(this.extraAnchor);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.vi.an.vid131", "gd", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (JSONObject) objCreateFailure;
    }

    public final String getAnchorPath() {
        JSONObject jSONObjectLIZ = LIZ();
        String strOptString = null;
        if (jSONObjectLIZ != null) {
            strOptString = jSONObjectLIZ.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
        }
        String strDecode = Uri.decode(strOptString);
        if (strDecode != null && (!TextUtils.isEmpty(strDecode))) {
            return strDecode;
        }
        return this.appInfo.getCurrentPage();
    }

    public final String getAnchorSchema() throws JSONException {
        String schema;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", this.appInfo.getAppName());
            jSONObject.put("icon", this.appInfo.getAppIconUrl());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.vi.an.vid131", "gancsc", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("VideoAnchorInfo", e);
        }
        SchemaInfo.Builder builder = new SchemaInfo.Builder();
        builder.appId(this.appInfo.getAppId());
        builder.meta(jSONObject);
        builder.versionType(SchemaInfo.VersionType.current);
        String hostString = BdpAppInfoUtil.getInstance().getHostString(1008, "sslocal");
        Intrinsics.checkNotNullExpressionValue(hostString, "getInstance().getHostStr…HEMA_PROTOCOL, \"sslocal\")");
        builder.protocol(hostString);
        String anchorPath = getAnchorPath();
        if (!TextUtils.isEmpty(anchorPath)) {
            builder.startPage(anchorPath);
        }
        if (!TextUtils.isEmpty(this.appInfo.getToken())) {
            String token = this.appInfo.getToken();
            Intrinsics.checkNotNull(token);
            builder.token(token);
        }
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild == null || (schema = schemaInfoBuild.toSchema()) == null) {
            return "";
        }
        return schema;
    }

    public VideoMicroAppAnchorInfo(String str, VideoAppInfo appInfo) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        this.extraAnchor = str;
        this.appInfo = appInfo;
    }
}
