package com.minigame.merge.option.share;

import X.C1805840wz5;
import X.C484670Iso;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.share.BdpShareBaseInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.share.entity.ShareAppMessageEntity;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.ShareMessageModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class ShareInfoModel extends BdpShareBaseInfo implements Serializable {
    public String cardType;
    public IAppInfo mAppInfo;
    public Boolean shareDirect;
    public boolean useDynamicShare;
    public boolean withShareTicket;

    public IAppInfo getAppInfo() {
        return this.mAppInfo;
    }

    public String getCardType() {
        return this.cardType;
    }

    public boolean isUseDynamicShare() {
        return this.useDynamicShare;
    }

    public boolean isWithShareTicket() {
        return this.withShareTicket;
    }

    public C1805840wz5 getExtra() {
        return (C1805840wz5) this.shareExtra;
    }

    public String getLinkTitle() {
        return (String) this.shareExtra.getData("link_title");
    }

    public boolean isExtraContainVideoPath() {
        return !TextUtils.isEmpty(getExtra().LJFF());
    }

    public boolean isExtraContainPictures() {
        if (getExtra().LIZJ() != null && !getExtra().LIZJ().isEmpty()) {
            return true;
        }
        return false;
    }

    public void setCardType(String str) {
        this.cardType = str;
    }

    public ShareInfoModel(BdpAppContext bdpAppContext) {
        this.shareDirect = Boolean.FALSE;
        this.useDynamicShare = true;
        this.cardType = null;
        this.mAppInfo = bdpAppContext.getAppInfo();
        LIZ(bdpAppContext.getAppInfo());
        this.isVideoShare = TextUtils.equals(this.innerChannel, UGCMonitor.TYPE_VIDEO);
        this.isPictureShare = TextUtils.equals(this.innerChannel, "picture");
    }

    public final void LIZ(IAppInfo iAppInfo) {
        String str;
        BdpShareBaseInfo.ShareAppInfo shareAppInfo = new BdpShareBaseInfo.ShareAppInfo();
        this.shareAppInfo = shareAppInfo;
        shareAppInfo.appId = iAppInfo.getAppId();
        this.shareAppInfo.appName = iAppInfo.getAppName();
        this.shareAppInfo.appIcon = iAppInfo.getIcon();
        this.shareAppInfo.ttId = iAppInfo.getTtId();
        this.shareAppInfo.type = iAppInfo.getType();
        this.shareAppInfo.token = iAppInfo.getToken();
        this.shareAppInfo.orientation = iAppInfo.isLandScape() ? 1 : 0;
        if (iAppInfo.getType() != 2 && iAppInfo.getType() != 7) {
            str = this.path;
        } else {
            str = this.query;
        }
        this.queryString = str;
    }

    public static ShareInfoModel parse(BdpAppContext bdpAppContext, String str) {
        JSONObject jSONObject = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.opt1.sha.sha11", "pa", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("ShareInfoModel", "parse", e);
        }
        return parse(bdpAppContext, jSONObject);
    }

    public ShareInfoModel(BdpAppContext bdpAppContext, ShareAppMessageEntity shareAppMessageEntity) {
        this.shareDirect = Boolean.FALSE;
        this.useDynamicShare = true;
        this.cardType = null;
        this.mAppInfo = bdpAppContext.getAppInfo();
        this.innerChannel = shareAppMessageEntity.getChannel();
        this.title = shareAppMessageEntity.getTitle();
        this.desc = shareAppMessageEntity.getDesc();
        this.linkTitle = shareAppMessageEntity.getLinkTitle();
        this.imageUrl = shareAppMessageEntity.getImageUrl();
        this.templateId = shareAppMessageEntity.getTemplateId();
        this.query = shareAppMessageEntity.getQuery();
        this.path = shareAppMessageEntity.getPath();
        this.shareExtra = new C1805840wz5(bdpAppContext, shareAppMessageEntity.getExtra());
        this.entryPath = shareAppMessageEntity.getEntryPath();
        this.withShareTicket = shareAppMessageEntity.getWithShareTicket();
        LIZ(bdpAppContext.getAppInfo());
        this.isVideoShare = TextUtils.equals(this.innerChannel, UGCMonitor.TYPE_VIDEO);
        this.isPictureShare = TextUtils.equals(this.innerChannel, "picture");
    }

    public static ShareInfoModel parse(BdpAppContext bdpAppContext, ShareAppMessageEntity shareAppMessageEntity) throws JSONException {
        ShareInfoModel shareInfoModel = new ShareInfoModel(bdpAppContext, shareAppMessageEntity);
        shareInfoModel.shareAppInfo.schema = toSchema(shareInfoModel, true);
        JSONObject jSONObject = new JSONObject();
        try {
            SchemaInfo schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
            if (schemeInfo != null && schemeInfo.getBdpMiniAppVersion() > 0) {
                jSONObject.put("bdp_miniapp_version", schemeInfo.getBdpMiniAppVersion());
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.opt1.sha.sha11", "pa", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        shareInfoModel.shareExtra.updateData("bdp_any_params", jSONObject);
        return shareInfoModel;
    }

    public void addQueryParams(String str, Object obj) throws JSONException {
        JSONObject jSONObject;
        if (str != null && obj != null) {
            try {
                if (!TextUtils.isEmpty(this.queryString)) {
                    jSONObject = new JSONObject(this.queryString);
                } else {
                    jSONObject = new JSONObject();
                }
                jSONObject.put(str, obj);
                this.queryString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.opt1.sha.sha11", "addQueryParams", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("append query params err:" + e, new Object[0]);
            }
        }
    }

    public ShareInfoModel(BdpAppContext bdpAppContext, JSONObject jSONObject) {
        super(jSONObject);
        this.shareDirect = Boolean.FALSE;
        this.useDynamicShare = true;
        this.cardType = null;
        this.mAppInfo = bdpAppContext.getAppInfo();
        LIZ(bdpAppContext.getAppInfo());
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
        if (jSONObjectOptJSONObject == null) {
            String strOptString = jSONObject.optString(MiPushMessage.KEY_EXTRA);
            if (!TextUtils.isEmpty(strOptString)) {
                try {
                    jSONObjectOptJSONObject = new JSONObject(strOptString);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.opt1.sha.sha11", "<i", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("ShareInfoModel", e);
                }
            }
        }
        this.shareExtra = new C1805840wz5(bdpAppContext, jSONObjectOptJSONObject);
        this.withShareTicket = jSONObject.optBoolean("withShareTicket");
        this.isVideoShare = TextUtils.equals(this.innerChannel, UGCMonitor.TYPE_VIDEO);
        this.isPictureShare = TextUtils.equals(this.innerChannel, "picture");
    }

    public static ShareInfoModel parse(BdpAppContext bdpAppContext, JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return null;
        }
        ShareInfoModel shareInfoModel = new ShareInfoModel(bdpAppContext, jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        try {
            SchemaInfo schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
            if (schemeInfo != null && schemeInfo.getBdpMiniAppVersion() > 0) {
                jSONObject2.put("bdp_miniapp_version", schemeInfo.getBdpMiniAppVersion());
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.opt1.sha.sha11", "pa", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        shareInfoModel.shareExtra.updateData("bdp_any_params", jSONObject2);
        shareInfoModel.shareAppInfo.schema = toSchema(shareInfoModel, true);
        return shareInfoModel;
    }

    public static String toSchema(ShareInfoModel shareInfoModel, boolean z) throws JSONException {
        SchemaInfo.Host host;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", shareInfoModel.shareAppInfo.appName);
            jSONObject.put("icon", shareInfoModel.shareAppInfo.appIcon);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.opt1.sha.sha11", "tsc", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("ShareInfoModel", e);
        }
        SchemaInfo.Builder builder = new SchemaInfo.Builder();
        builder.appId(shareInfoModel.shareAppInfo.appId);
        builder.meta(jSONObject);
        builder.versionType(SchemaInfo.VersionType.current);
        builder.protocol(HostAppInfoUtil.getInstance().getHostString(1008, "sslocal"));
        if (shareInfoModel.shareAppInfo.type == 1) {
            host = SchemaInfo.Host.MICROAPP;
        } else {
            host = SchemaInfo.Host.MICROGAME;
        }
        builder.host(host);
        int i = shareInfoModel.shareAppInfo.type;
        if ((i == 2 || i == 7) && !TextUtils.isEmpty(shareInfoModel.queryString)) {
            try {
                builder.query(new JSONObject(Uri.decode(shareInfoModel.queryString)));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.mi.me.opt1.sha.sha11", "tsc", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            String str = shareInfoModel.queryString;
            if (!TextUtils.isEmpty(str)) {
                builder.startPage(Uri.decode(str));
            }
        }
        String str2 = shareInfoModel.shareAppInfo.token;
        if (!TextUtils.isEmpty(str2)) {
            builder.token(str2);
        }
        SchemaInfo schemeInfo = shareInfoModel.getAppInfo().getSchemeInfo();
        if (schemeInfo != null && schemeInfo.getBdpMiniAppVersion() > 0) {
            builder.customField("bdp_miniapp_version", String.valueOf(schemeInfo.getBdpMiniAppVersion()));
        }
        return builder.build().toSchema();
    }

    public static void updateShareInfo(BdpAppContext bdpAppContext, ShareInfoModel shareInfoModel, ShareMessageModel.DataModel dataModel) {
        if (!TextUtils.isEmpty(dataModel.title)) {
            shareInfoModel.title = dataModel.title;
        }
        if (!TextUtils.isEmpty(dataModel.description)) {
            shareInfoModel.desc = dataModel.description;
        }
        if (!TextUtils.isEmpty(dataModel.token)) {
            shareInfoModel.shareToken = dataModel.token;
        }
        if (!TextUtils.isEmpty(dataModel.imageurl)) {
            shareInfoModel.imageUrl = dataModel.imageurl;
        }
        if (!TextUtils.isEmpty(dataModel.miniimageurl)) {
            shareInfoModel.miniImageUrl = dataModel.miniimageurl;
        }
        if (!TextUtils.isEmpty(dataModel.ugurl)) {
            shareInfoModel.outerShareUrl = dataModel.ugurl;
        }
        if (dataModel.isDefaultDesc.booleanValue() && (bdpAppContext instanceof C484670Iso)) {
            shareInfoModel.desc = ((C484670Iso) bdpAppContext).e.getAppSummary();
        }
        if (dataModel.isDefaultImageUrl.booleanValue()) {
            shareInfoModel.imageUrl = bdpAppContext.getAppInfo().getIcon();
        }
        if (dataModel.isDefaultTitle.booleanValue()) {
            shareInfoModel.title = bdpAppContext.getAppInfo().getAppName();
        }
        if (!TextUtils.isEmpty(dataModel.shareextra)) {
            try {
                JSONObject jSONObject = new JSONObject(dataModel.shareextra);
                if (shareInfoModel.shareExtra == null) {
                    shareInfoModel.shareExtra = new C1805840wz5(bdpAppContext, new JSONObject());
                }
                shareInfoModel.shareExtra.replace(jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.opt1.sha.sha11", "ushi", "org/json/JSONException", ProfileManager.VERSION);
                AppBrandLogger.eWithThrowable("ShareInfoModel", "", e);
            }
        }
        shareInfoModel.imMsgType = 110;
        shareInfoModel.imMsgContent = dataModel.carddata;
        shareInfoModel.canMountAnchor = dataModel.canMountAnchor;
        shareInfoModel.cardType = dataModel.cardType;
    }
}
