package com.minigame.merge.miniapp.game.more.common;

import X.C477550IhK;
import X.RunnableC485680IuR;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.SafetyUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.helper.SettingsHelper;
import com.bytedance.scene.Scene;
import com.minigame.merge.miniapp.game.more.common.entity.MGMetaInfoDataEntity;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.util.TimeMeter;
import java.nio.charset.StandardCharsets;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public class MGUtil extends ContextService<BdpAppContext> {
    public long a;
    public volatile String b;

    public static <T> void callFailed(MGDataCallback<T> mGDataCallback, int i, String str) {
    }

    public static <T> void callSucceed(MGDataCallback<T> mGDataCallback, T t2) {
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public boolean disableClick() {
        long jCurrentMillis = TimeMeter.currentMillis();
        if (jCurrentMillis - this.a > 600) {
            this.a = jCurrentMillis;
            return false;
        }
        return true;
    }

    public MGUtil(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    public static boolean getResFromMsg(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("success: ");
    }

    public static String appInfo2Str(IAppInfo iAppInfo) {
        MGMetaInfoDataEntity mGMetaInfoDataEntityExtractAppInfoData = extractAppInfoData(iAppInfo);
        if (mGMetaInfoDataEntityExtractAppInfoData == null) {
            return "";
        }
        Parcel parcelObtain = Parcel.obtain();
        mGMetaInfoDataEntityExtractAppInfoData.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return Base64.encodeToString(bArrMarshall, 0);
    }

    public static MGMetaInfoDataEntity extractAppInfoData(IAppInfo iAppInfo) {
        MGMetaInfoDataEntity mGMetaInfoDataEntityExtractMetaInfoData = extractMetaInfoData(iAppInfo.getMetaInfo(), iAppInfo.getVersionType());
        mGMetaInfoDataEntityExtractMetaInfoData.h = iAppInfo.getLocation();
        return mGMetaInfoDataEntityExtractMetaInfoData;
    }

    public static MGMetaInfoDataEntity str2AppMetaInfoData(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        byte[] bArrDecode = Base64.decode(str, 0);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArrDecode, 0, bArrDecode.length);
        parcelObtain.setDataPosition(0);
        MGMetaInfoDataEntity mGMetaInfoDataEntityCreateFromParcel = MGMetaInfoDataEntity.CREATOR.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return mGMetaInfoDataEntityCreateFromParcel;
    }

    public String buildTicket(String str) {
        if (!TextUtils.isEmpty(this.b)) {
            return this.b;
        }
        String strGenRandomString = SafetyUtil.genRandomString();
        String strGenRandomString2 = SafetyUtil.genRandomString();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strGenRandomString);
        sb.append(str);
        sb.append(strGenRandomString2);
        String strEncodeToString = Base64.encodeToString(StringBuilderCache.release(sb).getBytes(StandardCharsets.UTF_8), 0);
        this.b = strEncodeToString;
        return strEncodeToString;
    }

    public static void preDownloadGame(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C477550IhK c477550IhK = new C477550IhK();
        JSONArray jSONArray = new JSONArray();
        C477550IhK c477550IhK2 = new C477550IhK();
        ((ArrayMap) c477550IhK2.LIZIZ).put("appId", str);
        ((ArrayMap) c477550IhK2.LIZIZ).put("appType", 1);
        ((ArrayMap) c477550IhK2.LIZIZ).put("priority", 2);
        jSONArray.put(c477550IhK2.LIZ());
        c477550IhK.LIZIZ(jSONArray, "appList");
        String sdkSettingsScene = SettingsHelper.INSTANCE.getSdkSettingsScene("in_mp");
        C477550IhK c477550IhK3 = new C477550IhK();
        ((ArrayMap) c477550IhK3.LIZIZ).put("launch_from", "in_mp");
        ((ArrayMap) c477550IhK3.LIZIZ).put("entrance_form", "in_mp");
        ((ArrayMap) c477550IhK3.LIZIZ).put("location", "fixed");
        ((ArrayMap) c477550IhK3.LIZIZ).put(Scene.SCENE_SERVICE, sdkSettingsScene);
        c477550IhK.LIZIZ(c477550IhK3.LIZ(), "extraData");
        BdpPool.execute(BdpTask.TaskType.IO, new RunnableC485680IuR(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c477550IhK.LIZ()), new IpcBaseCallback<Bundle>() { // from class: com.minigame.merge.miniapp.game.more.common.MGUtil.1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str2, Bundle bundle) {
                if (i == 100 && bundle != null) {
                    AppBrandLogger.d("_MG_Util", "preDownloadGame", str, "result:", Boolean.valueOf(bundle.getBoolean("preload_app_result")), bundle.getString("preload_app_failed_message", ""));
                }
            }
        }));
    }

    public static String buildDelimiter(Context context, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#");
        sb.append(context.getPackageName());
        sb.append("_");
        sb.append(str);
        sb.append("#");
        return StringBuilderCache.release(sb);
    }

    public static String meteInfo2Str(MetaInfo metaInfo, SchemaInfo.VersionType versionType) {
        MGMetaInfoDataEntity mGMetaInfoDataEntityExtractMetaInfoData = extractMetaInfoData(metaInfo, versionType);
        if (mGMetaInfoDataEntityExtractMetaInfoData == null) {
            return "";
        }
        Parcel parcelObtain = Parcel.obtain();
        mGMetaInfoDataEntityExtractMetaInfoData.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return Base64.encodeToString(bArrMarshall, 0);
    }

    public static String mkMsg(boolean z, String str) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("success: ");
        } else {
            sb.append("fail: ");
        }
        sb.append(str);
        return sb.toString();
    }

    public static MGMetaInfoDataEntity extractMetaInfoData(MetaInfo metaInfo, SchemaInfo.VersionType versionType) {
        boolean z;
        if (metaInfo == null) {
            return null;
        }
        boolean z2 = metaInfo.isGame;
        if (versionType != null && !versionType.equals(SchemaInfo.VersionType.current)) {
            z = true;
        } else {
            z = false;
        }
        MGMetaInfoDataEntity mGMetaInfoDataEntity = new MGMetaInfoDataEntity();
        mGMetaInfoDataEntity.a = metaInfo.appId;
        mGMetaInfoDataEntity.b = metaInfo.appName;
        mGMetaInfoDataEntity.f = z2;
        mGMetaInfoDataEntity.c = metaInfo.icon;
        mGMetaInfoDataEntity.e = metaInfo.isLandScape;
        mGMetaInfoDataEntity.d = z;
        if (versionType != null) {
            mGMetaInfoDataEntity.g = versionType.name();
        }
        mGMetaInfoDataEntity.i = metaInfo.ttId;
        return mGMetaInfoDataEntity;
    }

    public static String encrypt(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        String str4 = new String(Base64.decode(str2, 0), StandardCharsets.UTF_8);
        if (!str4.contains(str3)) {
            return str;
        }
        String[] strArrSplit = str4.split(str3, 2);
        if (strArrSplit.length == 2 && !TextUtils.isEmpty(strArrSplit[0]) && !TextUtils.isEmpty(strArrSplit[0])) {
            return SafetyUtil.AESEncrypt(strArrSplit[0], strArrSplit[1], str);
        }
        return str;
    }

    public static String decrypt(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        String str4 = new String(Base64.decode(str2, 0), StandardCharsets.UTF_8);
        if (!str4.contains(str3)) {
            return str;
        }
        String[] strArrSplit = str4.split(str3, 2);
        if (strArrSplit.length == 2 && !TextUtils.isEmpty(strArrSplit[0]) && !TextUtils.isEmpty(strArrSplit[0])) {
            String strAESDecrypt = SafetyUtil.AESDecrypt(strArrSplit[0], strArrSplit[1], str);
            if (!TextUtils.isEmpty(strAESDecrypt)) {
                return strAESDecrypt;
            }
        }
        return str;
    }
}
