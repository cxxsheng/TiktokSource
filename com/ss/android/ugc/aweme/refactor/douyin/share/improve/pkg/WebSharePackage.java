package com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg;

import X.AbstractC20673315oG;
import X.C0IJF;
import X.C1280360jJX;
import X.C1440650nU4;
import X.C20673115oE;
import X.C20679615pH;
import X.C784380Uj3;
import X.InterfaceC1094210eTI;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.web.share.model.WebShareInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.net.URL;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class WebSharePackage extends SharePackage {
    public static final Companion Companion = new Companion();
    public String imagePath;

    @JvmStatic
    public static final WebSharePackage parseLocalImage(Context context, WebShareInfo webShareInfo, String str) {
        return Companion.parseLocalImage(context, webShareInfo, str);
    }

    @JvmStatic
    public static final WebSharePackage parseWebInfo(Context context, WebShareInfo webShareInfo, String str) {
        return Companion.parseWebInfo(context, webShareInfo, str);
    }

    @JvmStatic
    public static final WebSharePackage parseWebInfo(Context context, String str, JSONObject jSONObject, String str2, String str3) {
        return Companion.parseWebInfo(context, str, jSONObject, str2, str3);
    }

    public final String getImagePath() {
        return this.imagePath;
    }

    public final SharePackage.Builder toBuilder() {
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.LJ = getUrl();
        builder.LJFF = getUrlV2();
        builder.LJI = getUrlV2Version();
        builder.LIZLLL = getDescription();
        builder.LIZJ = getTitle();
        builder.LIZIZ = getIdentifier();
        builder.LIZ = getItemType();
        builder.LJIIJ.putAll(getExtras());
        return builder;
    }

    public final void setImagePath(String str) {
        this.imagePath = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebSharePackage(SharePackage.Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SharePackage
    public AbstractC20673315oG selectContent(InterfaceC1094210eTI channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        String url = getUrl();
        getUrlV2();
        getUrlV2Version();
        C20673115oE c20673115oE = new C20673115oE(url, getTitle(), getDescription());
        String imageFilePath = FrescoHelper.getImageFilePath(this.imagePath);
        if (!TextUtils.isEmpty(imageFilePath)) {
            Intrinsics.checkNotNull(imageFilePath);
            c20673115oE.LIZLLL("thumb_path", imageFilePath);
        }
        return c20673115oE;
    }

    public static final class Companion {
        private final String getMetaData(JSONObject jSONObject, String str) {
            String strOptString = jSONObject.optString(str);
            if (strOptString == null || Intrinsics.areEqual(strOptString, "null")) {
                return null;
            }
            return strOptString;
        }

        @JvmStatic
        public final WebSharePackage parseLocalImage(Context context, WebShareInfo shareInfo, String urlForIm) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(shareInfo, "shareInfo");
            Intrinsics.checkNotNullParameter(urlForIm, "urlForIm");
            SharePackage.Builder builder = new SharePackage.Builder();
            builder.itemType("pic");
            builder.LIZIZ = "web";
            String title = shareInfo.getTitle();
            Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
            builder.LJI(title);
            String desc = shareInfo.getDesc();
            Intrinsics.checkNotNullExpressionValue(desc, "getDesc(...)");
            builder.LIZ(desc);
            String strLIZ = C1280360jJX.LIZ(shareInfo.getUrl());
            if (strLIZ == null) {
                strLIZ = "";
            }
            builder.LJ = strLIZ;
            WebSharePackage webSharePackage = new WebSharePackage(builder);
            Bundle extras = webSharePackage.getExtras();
            extras.putString("app_name", context.getString(R.string.app_name));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file://");
            sb.append(shareInfo.getImagePath());
            extras.putString("thumb_url", StringBuilderCache.release(sb));
            extras.putString("thumb_path", shareInfo.getImagePath());
            extras.putString("url_for_im_share", urlForIm);
            extras.putString("tips", shareInfo.getTips());
            webSharePackage.setImagePath(shareInfo.getImagePath());
            FrescoHelper.LJIJJ(webSharePackage.getImagePath(), null);
            return webSharePackage;
        }

        @JvmStatic
        public final WebSharePackage parseWebInfo(Context context, WebShareInfo shareInfo, String urlForIm) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(shareInfo, "shareInfo");
            Intrinsics.checkNotNullParameter(urlForIm, "urlForIm");
            SharePackage.Builder builder = new SharePackage.Builder();
            builder.itemType("web");
            builder.LIZIZ = "web";
            String title = shareInfo.getTitle();
            Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
            builder.LJI(title);
            String desc = shareInfo.getDesc();
            Intrinsics.checkNotNullExpressionValue(desc, "getDesc(...)");
            builder.LIZ(desc);
            String strLIZ = C1280360jJX.LIZ(shareInfo.getUrl());
            if (strLIZ == null) {
                strLIZ = "";
            }
            builder.LJ = strLIZ;
            String urlV2 = shareInfo.getUrlV2();
            Intrinsics.checkNotNullExpressionValue(urlV2, "getUrlV2(...)");
            builder.LJFF = urlV2;
            String urlV2Version = shareInfo.getUrlV2Version();
            Intrinsics.checkNotNullExpressionValue(urlV2Version, "getUrlV2Version(...)");
            builder.LJI = urlV2Version;
            WebSharePackage webSharePackage = new WebSharePackage(builder);
            Bundle extras = webSharePackage.getExtras();
            extras.putString("app_name", context.getString(R.string.app_name));
            extras.putString("thumb_url", shareInfo.getImage());
            extras.putString("url_for_im_share", urlForIm);
            extras.putString("tips", shareInfo.getTips());
            extras.putString("enter_from", "h5_page");
            webSharePackage.setImagePath(shareInfo.getImage());
            FrescoHelper.LJIJJ(webSharePackage.getImagePath(), null);
            return webSharePackage;
        }

        @JvmStatic
        public final WebSharePackage parseWebInfo(Context context, String title, JSONObject meta, String currentUrl, String paramsTitle) {
            boolean z;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(meta, "meta");
            Intrinsics.checkNotNullParameter(currentUrl, "currentUrl");
            Intrinsics.checkNotNullParameter(paramsTitle, "paramsTitle");
            SharePackage.Builder builder = new SharePackage.Builder();
            builder.itemType("web");
            Companion companion = WebSharePackage.Companion;
            String metaData = companion.getMetaData(meta, MiPushMessage.KEY_TITLE);
            String str = "";
            if (metaData == null) {
                metaData = "";
            }
            builder.LIZJ = metaData;
            if (metaData.length() == 0) {
                String metaData2 = companion.getMetaData(meta, "originTitle");
                if (metaData2 == null) {
                    metaData2 = "";
                }
                builder.LIZJ = metaData2;
            }
            String metaData3 = companion.getMetaData(meta, "url");
            if (metaData3 == null) {
                metaData3 = "";
            }
            builder.LJ = metaData3;
            String metaData4 = companion.getMetaData(meta, "urlV2");
            if (metaData4 == null) {
                metaData4 = "";
            }
            builder.LJFF = metaData4;
            String metaData5 = companion.getMetaData(meta, "urlV2Version");
            if (metaData5 == null) {
                metaData5 = "";
            }
            builder.LJI = metaData5;
            String str2 = builder.LIZJ;
            if (str2 == null || str2.length() == 0) {
                if (title != null && title.length() != 0 && !Intrinsics.areEqual(title, "undefined")) {
                    Intrinsics.checkNotNullParameter(title, "title");
                    builder.LIZJ = title;
                } else {
                    builder.LIZJ = paramsTitle;
                }
            }
            String metaData6 = companion.getMetaData(meta, MiPushMessage.KEY_DESC);
            if (metaData6 == null) {
                metaData6 = "";
            }
            builder.LIZLLL = metaData6;
            if (metaData6.length() == 0) {
                String metaData7 = companion.getMetaData(meta, "desc");
                if (metaData7 == null) {
                    metaData7 = "";
                }
                builder.LIZLLL = metaData7;
            }
            String str3 = builder.LIZLLL;
            if (str3 == null || str3.length() == 0) {
                String metaData8 = companion.getMetaData(meta, "originDescription");
                if (metaData8 != null) {
                    str = metaData8;
                }
                builder.LIZLLL = str;
            }
            String str4 = builder.LIZLLL;
            if (str4 == null || str4.length() == 0) {
                builder.LIZLLL = " ";
            }
            if (builder.LJ != null && (!StringsKt__StringsKt.isBlank(r0))) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                C1440650nU4 c1440650nU4 = new C1440650nU4(builder.LJ);
                SharedPreferences sharedPreferencesLJ = C0IJF.LJIIL().LJ(AppContextManager.INSTANCE.getApplicationContext());
                if (sharedPreferencesLJ == null || !sharedPreferencesLJ.getBoolean("disable_ucode_in_share_url", false)) {
                    c1440650nU4.LIZLLL("u_code", C784380Uj3.LIZ(AccountProxyService.userService().getCurUserId()));
                }
                if (!C20679615pH.LIZ()) {
                    c1440650nU4.LIZLLL("iid", DeviceRegisterManager.getInstallId());
                }
                String strLJ = c1440650nU4.LJ();
                Intrinsics.checkNotNullExpressionValue(strLJ, "build(...)");
                builder.LJII(strLJ);
            } else {
                builder.LJ = currentUrl;
            }
            String str5 = builder.LJFF;
            if (str5 != null && str5.length() > 0) {
                C1440650nU4 c1440650nU42 = new C1440650nU4(builder.LJFF);
                SharedPreferences sharedPreferencesLJ2 = C0IJF.LJIIL().LJ(AppContextManager.INSTANCE.getApplicationContext());
                if (sharedPreferencesLJ2 == null || !sharedPreferencesLJ2.getBoolean("disable_ucode_in_share_url", false)) {
                    c1440650nU42.LIZLLL("u_code", C784380Uj3.LIZ(AccountProxyService.userService().getCurUserId()));
                }
                if (!C20679615pH.LIZ()) {
                    c1440650nU42.LIZLLL("iid", DeviceRegisterManager.getInstallId());
                }
                String strLJ2 = c1440650nU42.LJ();
                Intrinsics.checkNotNullExpressionValue(strLJ2, "build(...)");
                builder.LJFF = strLJ2;
            } else {
                builder.LJFF = currentUrl;
            }
            WebSharePackage webSharePackage = new WebSharePackage(builder);
            String metaData9 = companion.getMetaData(meta, "image");
            if ((((metaData9 == null || metaData9.length() == 0) && (metaData9 = companion.getMetaData(meta, "originImage")) == null) || metaData9.length() == 0) && ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getExperimentService().LJJLIIJ()) {
                try {
                    URL url = new URL(builder.LJ);
                    String protocol = url.getProtocol();
                    String host = url.getHost();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(protocol);
                    sb.append("://");
                    sb.append(host);
                    sb.append("/favicon.ico");
                    metaData9 = StringBuilderCache.release(sb);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.re.dou.sha.imp.pk.web80", "pawei", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            Bundle extras = webSharePackage.getExtras();
            extras.putString("app_name", context.getString(R.string.app_name));
            extras.putString("thumb_url", metaData9);
            Companion companion2 = WebSharePackage.Companion;
            extras.putString("hint", companion2.getMetaData(meta, "hint"));
            extras.putString("uiExtra", companion2.getMetaData(meta, "uiExtra"));
            extras.putString("aweType", companion2.getMetaData(meta, "aweType"));
            extras.putString("msgTrack", companion2.getMetaData(meta, "msgTrack"));
            extras.putString("bgUrl", companion2.getMetaData(meta, "bgUrl"));
            extras.putString("panel_name", "share_3row_panel");
            extras.putString("schema_type", "11");
            webSharePackage.setImagePath(metaData9);
            FrescoHelper.LJIJJ(metaData9, null);
            return webSharePackage;
        }
    }
}
