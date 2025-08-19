package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import android.os.Build;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS22S1500000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class AbsAnnouncementRequester extends AbsNetRequester {
    public final BdpAppContext appContext;

    public abstract <T> T parseAgree(JSONObject jSONObject);

    public abstract <T> T parseAncModelList(JSONObject jSONObject);

    public enum ApiMethod {
        GET_ANNOUNCEMENT("get_announcement"),
        AGREE_ANNOUNCEMENT("agree_announcement");

        public final String apiName;

        public final String getApiName() {
            return this.apiName;
        }

        ApiMethod(String str) {
            this.apiName = str;
        }
    }

    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public String getHostSessionParam() {
        String str = ((UserInfoManager) this.appContext.getService(UserInfoManager.class)).getHostClientUserInfo().LJIIIIZZ;
        if (str == null) {
            return "";
        }
        return str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsAnnouncementRequester(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    public final <T> Chain<NetResult<T>> agreeAnnouncementAgree(String announcement_id) throws ReqParamError {
        Intrinsics.checkNotNullParameter(announcement_id, "announcement_id");
        HashMap map = new HashMap();
        String appId = this.appContext.getAppInfo().getAppId();
        if (appId != null) {
            map.put("mp_id", appId);
            String appId2 = HostAppInfoUtil.getInstance().getAppId();
            if (appId2 != null) {
                map.put("aid", Integer.valueOf(Integer.parseInt(appId2)));
                map.put("announcement_id", announcement_id);
                return getAnnouncementInfoApi(ApiMethod.AGREE_ANNOUNCEMENT, new HashMap<>(), map, "POST");
            }
            throw new ReqParamError("aid is empty!");
        }
        throw new ReqParamError("aid is empty!");
    }

    public final <T> Chain<NetResult<T>> getAnnouncement(String md5, String str) {
        Intrinsics.checkNotNullParameter(md5, "md5");
        HashMap map = new HashMap();
        String appId = this.appContext.getAppInfo().getAppId();
        if (appId != null) {
            map.put("mp_id", appId);
            String appId2 = HostAppInfoUtil.getInstance().getAppId();
            if (appId2 != null) {
                map.put("aid", appId2);
                map.put("md5", md5);
                String devicePlatform = HostAppInfoUtil.getHostInfo().getDevicePlatform();
                Intrinsics.checkNotNullExpressionValue(devicePlatform, "getHostInfo().devicePlatform");
                Locale ENGLISH = Locale.ENGLISH;
                Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
                String lowerCase = devicePlatform.toLowerCase(ENGLISH);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                map.put("device_platform", lowerCase);
                String versionCode = HostAppInfoUtil.getHostInfo().getVersionCode();
                Intrinsics.checkNotNullExpressionValue(versionCode, "getHostInfo().versionCode");
                map.put(Constants.EXTRA_KEY_APP_VERSION, versionCode);
                String MODEL = Build.MODEL;
                Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                map.put("device_type", MODEL);
                if (str != null) {
                    map.put("skip_realname_auth", str);
                }
                return getAnnouncementInfoApi(ApiMethod.GET_ANNOUNCEMENT, map, new HashMap<>(), "GET");
            }
            throw new ReqParamError("aid is empty!");
        }
        throw new ReqParamError("aid is empty!");
    }

    private final <T> Chain<NetResult<T>> getAnnouncementInfoApi(ApiMethod apiMethod, Map<String, String> map, Map<String, ? extends Object> map2, String str) {
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("getAnnouncement");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.onLifecycle(this.appContext);
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask(apiMethod.getApiName());
        if (builderBuildTask != null) {
            chainCreate.runOnTask(builderBuildTask);
        }
        return (Chain<NetResult<T>>) chainCreate.map(new ALambdaS22S1500000_11(this, (AbsAnnouncementRequester) apiMethod, (ApiMethod) reqInfoCollect, (ReqInfoCollect) str, (String) map, (Map<String, String>) map2, (Map<String, ? extends Object>) 0));
    }
}
