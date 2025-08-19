package com.tt.option.share;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.appbase.service.protocol.share.entity.ShareAppMessageEntity;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareBaseInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.share.ScreenShotShareManager;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class ShareInfoModel extends BdpShareBaseInfo implements Serializable {
    public static final HashSet<String> bdpLogsNeedAppendSchema = new HashSet<String>() { // from class: com.tt.option.share.ShareInfoModel.1
        {
            add("ug_attribution_link");
            add("ug_attribution_type");
        }
    };
    public BdpAppContext appContext;
    public final IAppInfo mAppInfo;
    public Boolean shareDirect;
    public JSONObject shareResult;
    public boolean withScreenShotImg;
    public final boolean withShareTicket;

    public static class ShareExtraInfoModel extends BdpShareBaseInfo.ShareExtraInfo {
        public boolean LIZ;
        public final String LIZIZ;

        public void onClipSuccess() {
            this.LIZ = true;
        }

        public enum UnmountType {
            NOT_WHITE("not_white"),
            BLACK("black"),
            NOT_MOUNT_SELF("not_mount_self"),
            USER_NO_PERMISSION("user_no_permission");

            public final String type;

            @Override // java.lang.Enum
            public String toString() {
                return this.type;
            }

            UnmountType(String str) {
                this.type = str;
            }
        }

        public String getOriginStickerId() {
            return this.LIZIZ;
        }

        public boolean hasClip() {
            return this.LIZ;
        }

        public void removeCutTemplateId() {
            this.extraJson.remove("cutTemplateId");
        }

        public void removePoiInfo() {
            this.extraJson.remove("poi_info");
        }

        public void removeSpuId() {
            this.extraJson.remove("spu_id");
        }

        public void removeStickerId() {
            this.extraJson.remove("sticker_id");
        }

        public String getAliasId() {
            return this.extraJson.optString("alias_id", null);
        }

        public int getAllSelfSelection() {
            return this.extraJson.optInt("all_self_selection", 0);
        }

        public String getAnchorType() {
            return this.extraJson.optString("anchorType", null);
        }

        public int getAppType() {
            return this.extraJson.optInt("app_type", 0);
        }

        public int getBcAuthType() {
            return this.extraJson.optInt("auth_bc_type", 0);
        }

        public boolean getHideMicroAppAnchorEntrance() {
            return this.extraJson.optBoolean("hide_micro_app_anchor_entrance", false);
        }

        public boolean getMatchAnchorSelection() {
            if (this.extraJson.optInt("match_anchor_selection", 0) != 1) {
                return false;
            }
            return true;
        }

        public JSONObject getPoiInfo() {
            return this.extraJson.optJSONObject("poi_info");
        }

        public boolean getShowMicroAppMountEntrance() {
            if (this.extraJson.optInt("show_microapp_mount_entrance", 1) == 1) {
                return true;
            }
            return false;
        }

        public String getSpuId() {
            return this.extraJson.optString("spu_id", null);
        }

        public String getStickerId() {
            return this.extraJson.optString("sticker_id", null);
        }

        public String getTagInfo() {
            return this.extraJson.optString("tag_info", null);
        }

        public String getUnmountReason() {
            return this.extraJson.optString("unmount_reason", null);
        }

        public String getUnmountType() {
            return this.extraJson.optString("unmount_type", null);
        }

        public String getVideoPath() {
            return this.extraJson.optString("videoPath", null);
        }

        public boolean hasCutTemplateId() {
            if (getCutTemplateId() != null) {
                return true;
            }
            return false;
        }

        public int hasDefaultBgm() {
            if (this.extraJson.optString("defaultBgm", null) != null) {
                return 1;
            }
            return 0;
        }

        public Boolean hasPoiInfo() {
            return Boolean.valueOf(this.extraJson.has("poi_info"));
        }

        public boolean hasStickerId() {
            if (getStickerId() != null) {
                return true;
            }
            return false;
        }

        public boolean isAbortWhenCutTemplateUnavailable() {
            return this.extraJson.optBoolean("abortWhenCutTemplateUnavailable", false);
        }

        public boolean isAbortWhenStickIdUnavailable() {
            return this.extraJson.optBoolean("abortWhenStickIdUnavailable", false);
        }

        public String getCutTemplateId() {
            String strOptString = this.extraJson.optString("cutTemplateId", null);
            if (TextUtils.isEmpty(strOptString)) {
                return null;
            }
            return strOptString;
        }

        public void setDismissMicroAppAnchor() throws JSONException {
            try {
                JSONObject jSONObjectOptJSONObject = this.extraJson.optJSONObject("anchor");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                jSONObjectOptJSONObject.putOpt("show", Boolean.FALSE);
                this.extraJson.putOpt("anchor", jSONObjectOptJSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.opt1.sha.sha134", "setDismissMicroAppAnchor", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("ShareInfoModel", e);
            }
        }

        public boolean validPoiInfo() {
            JSONObject jSONObjectOptJSONObject = this.extraJson.optJSONObject("poi_info");
            if (jSONObjectOptJSONObject == null) {
                return false;
            }
            String strOptString = jSONObjectOptJSONObject.optString("poi_name");
            if (TextUtils.isEmpty(jSONObjectOptJSONObject.optString("poi_id")) || TextUtils.isEmpty(strOptString)) {
                return false;
            }
            return true;
        }

        public void replaceVideoPath(String str) throws JSONException {
            updateData("videoPath", str);
        }

        public void setAnchorType(String str) throws JSONException {
            try {
                this.extraJson.putOpt("anchorType", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.tt.opt1.sha.sha134", "setAnchorType", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("ShareInfoModel", e);
            }
        }

        public void setHideMicroAppAnchorEntrance(boolean z) throws JSONException {
            try {
                this.extraJson.putOpt("hide_micro_app_anchor_entrance", Boolean.valueOf(z));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.opt1.sha.sha134", "setHideMicroAppAnchorEntrance", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("ShareInfoModel", e);
            }
        }

        public void setPaiDouyinPermAlignExp(boolean z) throws JSONException {
            try {
                if (z) {
                    this.extraJson.putOpt("pai_douyin_test", "2");
                } else {
                    this.extraJson.putOpt("pai_douyin_test", "0");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.opt1.sha.sha134", "setPaiDouyinPermAlignExp", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("ShareInfoModel", e);
            }
        }

        public ShareExtraInfoModel(BdpAppContext bdpAppContext, JSONObject jSONObject) throws JSONException {
            super(jSONObject);
            String strOptString = this.extraJson.optString("videoPath");
            if (!TextUtils.isEmpty(strOptString)) {
                String realPath = ((PathService) bdpAppContext.getService(PathService.class)).toRealPath(strOptString);
                if (!TextUtils.isEmpty(realPath)) {
                    try {
                        this.extraJson.put("videoPath", realPath);
                        this.extraJson.put("videoType", 0);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.tt.opt1.sha.sha134", "<i", "org/json/JSONException", ProfileManager.VERSION);
                        BdpLogger.e("ShareInfoModel", "ShareInfoModelExtra", e);
                    }
                }
            }
            if (this.extraJson.has("sticker_id")) {
                this.LIZIZ = this.extraJson.optString("sticker_id");
            }
            this.extraJson.optInt("isDefaultShare");
        }
    }

    public IAppInfo getAppInfo() {
        return this.mAppInfo;
    }

    public boolean isWithShareTicket() {
        return this.withShareTicket;
    }

    public ShareExtraInfoModel getExtra() {
        return (ShareExtraInfoModel) this.shareExtra;
    }

    public String getLinkTitle() {
        return (String) this.shareExtra.getData("link_title");
    }

    public boolean isExtraContainVideoPath() {
        return !TextUtils.isEmpty(getExtra().getVideoPath());
    }

    public boolean isNeedAnchorAttach() {
        if (!TextUtils.equals(this.innerChannel, UGCMonitor.TYPE_VIDEO) && !TextUtils.equals(this.innerChannel, "anchor") && !TextUtils.equals(this.innerChannel, "live_anchor")) {
            return false;
        }
        JSONObject jSONObject = (JSONObject) this.shareExtra.getData("anchor");
        if (jSONObject == null) {
            return true;
        }
        return jSONObject.optBoolean("show", true);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareBaseInfo
    public JSONObject toJson() throws JSONException {
        JSONObject json = super.toJson();
        if (json != null) {
            try {
                json.put("withShareTicket", this.withShareTicket);
                return json;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.tt.opt1.sha.sha11", "tj", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("ShareInfoModel", e);
            }
        }
        return json;
    }

    public String getValueFromQuery(String str) {
        String str2 = this.queryString;
        if (str2 != null && !str2.isEmpty()) {
            try {
                return Uri.parse(Uri.decode(this.queryString)).getQueryParameter(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.opt1.sha.sha11", "getValueFromQuery", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("ShareInfoModel", e);
            }
        }
        return null;
    }

    public final void LIZ(IAppInfo iAppInfo) {
        BdpShareBaseInfo.ShareAppInfo shareAppInfo = new BdpShareBaseInfo.ShareAppInfo();
        this.shareAppInfo = shareAppInfo;
        shareAppInfo.appId = iAppInfo.getAppId();
        this.shareAppInfo.ttId = iAppInfo.getTtId();
        this.shareAppInfo.appName = iAppInfo.getAppName();
        this.shareAppInfo.appIcon = iAppInfo.getIcon();
        this.shareAppInfo.type = iAppInfo.getType();
        this.shareAppInfo.token = iAppInfo.getToken();
        if (iAppInfo.getMetaInfo() != null) {
            this.shareAppInfo.appSummary = iAppInfo.getMetaInfo().summary;
        }
    }

    public static ShareInfoModel parse(BdpAppContext bdpAppContext, ShareAppMessageEntity shareAppMessageEntity) {
        return new ShareInfoModel(bdpAppContext, shareAppMessageEntity);
    }

    public static ShareInfoModel parse(BdpAppContext bdpAppContext, JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return new ShareInfoModel(bdpAppContext, jSONObject);
    }

    public static ShareInfoModel parse(BdpAppContext bdpAppContext, String str) {
        JSONObject jSONObject = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.opt1.sha.sha11", "pa", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("ShareInfoModel", "parse", e);
        }
        return parse(bdpAppContext, jSONObject);
    }

    public ShareInfoModel(BdpAppContext bdpAppContext, JSONObject jSONObject) throws JSONException {
        super(jSONObject);
        this.shareDirect = Boolean.FALSE;
        this.shareResult = null;
        this.appContext = bdpAppContext;
        this.mAppInfo = bdpAppContext.getAppInfo();
        LIZ(bdpAppContext.getAppInfo());
        LIZIZ(bdpAppContext, jSONObject, null);
        if (TextUtils.equals(this.from, "screenshot")) {
            ScreenShotShareManager screenShotShareManager = ScreenShotShareManager.INSTANCE;
            this.shareId = screenShotShareManager.getCurShareId();
            this.screenShotPath = screenShotShareManager.getScreenShotFile().getAbsolutePath();
        }
        this.queryString = this.path;
        this.withShareTicket = jSONObject.optBoolean("withShareTicket");
        this.isVideoShare = TextUtils.equals(this.innerChannel, UGCMonitor.TYPE_VIDEO);
        this.shareAppInfo.schema = toSchema(this, true);
    }

    public ShareInfoModel(BdpAppContext bdpAppContext, ShareAppMessageEntity shareAppMessageEntity) throws JSONException {
        JSONObject bdpLog;
        this.shareDirect = Boolean.FALSE;
        this.shareResult = null;
        this.appContext = bdpAppContext;
        IAppInfo appInfo = bdpAppContext.getAppInfo();
        this.mAppInfo = appInfo;
        LIZ(appInfo);
        this.innerChannel = shareAppMessageEntity.LIZ;
        String str = shareAppMessageEntity.LIZIZ;
        this.from = str;
        this.functionFrom = shareAppMessageEntity.LIZJ;
        this.title = shareAppMessageEntity.LIZLLL;
        this.desc = shareAppMessageEntity.LJ;
        this.imageUrl = shareAppMessageEntity.LJFF;
        this.templateId = shareAppMessageEntity.LJI;
        this.path = shareAppMessageEntity.LJIIIIZZ;
        this.query = shareAppMessageEntity.LJII;
        this.entryPath = shareAppMessageEntity.LJIIIZ;
        this.linkTitle = shareAppMessageEntity.LJIIJ;
        this.imShareType = shareAppMessageEntity.LJIIL;
        this.taskIds = shareAppMessageEntity.LJIILIIL;
        if (TextUtils.equals(str, "screenshot")) {
            ScreenShotShareManager screenShotShareManager = ScreenShotShareManager.INSTANCE;
            this.shareId = screenShotShareManager.getCurShareId();
            if (screenShotShareManager.getScreenShotFile() != null) {
                this.screenShotPath = screenShotShareManager.getScreenShotFile().getAbsolutePath();
            }
        }
        LIZIZ(bdpAppContext, null, shareAppMessageEntity.LJIILJJIL);
        if ("imCoupon".equals(this.from)) {
            JSONObject jSONObject = shareAppMessageEntity.LJIILL;
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    try {
                        String next = itKeys.next();
                        this.shareExtra.updateBdpLogParam(next, jSONObject.get(next));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.tt.opt1.sha.sha11", "initBdpLogObj", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
            JSONObject jSONObject2 = shareAppMessageEntity.LJIILLIIL;
            if (jSONObject2 != null) {
                Iterator<String> itKeys2 = jSONObject2.keys();
                while (itKeys2.hasNext()) {
                    try {
                        String next2 = itKeys2.next();
                        this.shareExtra.updateBdpAnyParam(next2, jSONObject2.get(next2));
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.tt.opt1.sha.sha11", "initBdpLogObj", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                }
            }
            InnerEventHelper.mpShareClickEvent(bdpAppContext, this.innerChannel, this.from, null);
        }
        SchemaInfo schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
        if (schemeInfo != null && (bdpLog = schemeInfo.getBdpLog()) != null) {
            Iterator<String> it = bdpLogsNeedAppendSchema.iterator();
            while (it.hasNext()) {
                String next3 = it.next();
                if (bdpLog.has(next3)) {
                    if (next3.equals("ug_attribution_type")) {
                        this.shareExtra.updateBdpLogParam(next3, "be_shared");
                    } else {
                        this.shareExtra.updateBdpLogParam(next3, bdpLog.optString(next3, ""));
                    }
                }
            }
        }
        this.queryString = this.path;
        this.withShareTicket = shareAppMessageEntity.LJIIJJI;
        this.isVideoShare = TextUtils.equals(this.innerChannel, UGCMonitor.TYPE_VIDEO);
        this.shareAppInfo.schema = toSchema(this, true);
    }

    public static String toSchema(ShareInfoModel shareInfoModel, boolean z) throws JSONException {
        SchemaInfo.Host host;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", shareInfoModel.shareAppInfo.appName);
            jSONObject.put("icon", shareInfoModel.shareAppInfo.appIcon);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.opt1.sha.sha11", "tsc", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("ShareInfoModel", e);
        }
        SchemaInfo.Builder builder = new SchemaInfo.Builder();
        builder.appId(shareInfoModel.shareAppInfo.appId);
        builder.meta(jSONObject);
        builder.versionType(SchemaInfo.VersionType.current);
        builder.protocol(BdpAppInfoUtil.getInstance().getHostString(1008, "sslocal"));
        if (shareInfoModel.shareAppInfo.type == 1) {
            host = SchemaInfo.Host.MICROAPP;
        } else {
            host = SchemaInfo.Host.MICROGAME;
        }
        builder.host(host);
        if (z) {
            JSONObject bdpLogParam = shareInfoModel.shareExtra.getBdpLogParam();
            try {
                bdpLogParam.put("launch_from", "publish_weitoutiao");
                if (!TextUtils.isEmpty(shareInfoModel.shareId)) {
                    bdpLogParam.put("share_id", shareInfoModel.shareId);
                }
                if (TextUtils.equals(shareInfoModel.from, "screenshot")) {
                    bdpLogParam.put("is_screenshot", ProfileManager.VERSION);
                }
                if (TextUtils.equals(shareInfoModel.from, "rewardVideo")) {
                    bdpLogParam.put("is_from_ad_share", ProfileManager.VERSION);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.opt1.sha.sha11", "tsc", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("ShareInfoModel", e2);
            }
            builder.bdpLog(bdpLogParam);
        }
        String str = shareInfoModel.path;
        if (!TextUtils.isEmpty(str)) {
            builder.startPage(Uri.decode(str));
        }
        String str2 = shareInfoModel.query;
        if (!TextUtils.isEmpty(str2)) {
            try {
                builder.query(new JSONObject(Uri.decode(str2)));
            } catch (JSONException e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.opt1.sha.sha11", "tsc", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        String str3 = shareInfoModel.shareAppInfo.token;
        if (!TextUtils.isEmpty(str3)) {
            builder.token(str3);
        }
        SchemaInfo schemeInfo = shareInfoModel.getAppInfo().getSchemeInfo();
        if (schemeInfo != null && schemeInfo.getBdpMiniAppVersion() > 0) {
            builder.customField("bdp_miniapp_version", String.valueOf(schemeInfo.getBdpMiniAppVersion()));
        }
        JSONArray jSONArray = shareInfoModel.taskIds;
        if (jSONArray != null && jSONArray.length() > 0) {
            builder.customField("share_task_ids", jSONArray.toString());
        }
        return builder.build().toSchema();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.bytedance.bdp.appbase.context.BdpAppContext r7, org.json.JSONObject r8, org.json.JSONObject r9) throws org.json.JSONException {
        /*
            r6 = this;
            if (r9 != 0) goto L3a
            if (r8 == 0) goto L1c
            java.lang.String r0 = "extra"
            org.json.JSONObject r5 = r8.optJSONObject(r0)
            if (r5 != 0) goto L39
            java.lang.String r1 = r8.optString(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L39
            org.json.JSONObject r9 = new org.json.JSONObject     // Catch: org.json.JSONException -> L22
            r9.<init>(r1)     // Catch: org.json.JSONException -> L22
            goto L3a
        L1c:
            org.json.JSONObject r9 = new org.json.JSONObject
            r9.<init>()
            goto L3a
        L22:
            r4 = move-exception
            java.lang.String r3 = "org/json/JSONException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.tt.opt1.sha.sha11"
            java.lang.String r0 = "initShareExtra"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r0 = 0
            r1[r0] = r4
            java.lang.String r0 = "ShareInfoModel"
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r0, r1)
        L39:
            r9 = r5
        L3a:
            com.tt.option.share.ShareInfoModel$ShareExtraInfoModel r0 = new com.tt.option.share.ShareInfoModel$ShareExtraInfoModel
            r0.<init>(r7, r9)
            r6.shareExtra = r0
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r7.getAppInfo()
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r5 = r0.getSchemeInfo()
            if (r5 == 0) goto L64
            long r3 = r5.getBdpMiniAppVersion()
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L64
            com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareBaseInfo$ShareExtraInfo r2 = r6.shareExtra
            long r0 = r5.getBdpMiniAppVersion()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = "bdp_miniapp_version"
            r2.updateBdpAnyParam(r0, r1)
        L64:
            org.json.JSONArray r0 = r6.taskIds
            if (r0 == 0) goto L7b
            int r0 = r0.length()
            if (r0 <= 0) goto L7b
            com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareBaseInfo$ShareExtraInfo r2 = r6.shareExtra
            org.json.JSONArray r0 = r6.taskIds
            java.lang.String r1 = r0.toString()
            java.lang.String r0 = "share_task_ids"
            r2.updateBdpAnyParam(r0, r1)
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.option.share.ShareInfoModel.LIZIZ(com.bytedance.bdp.appbase.context.BdpAppContext, org.json.JSONObject, org.json.JSONObject):void");
    }
}
