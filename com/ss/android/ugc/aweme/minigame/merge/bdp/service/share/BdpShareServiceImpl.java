package com.ss.android.ugc.aweme.minigame.merge.bdp.service.share;

import X.C1805760wyx;
import X.C1807300x1R;
import X.C1807320x1T;
import X.C485620IuL;
import X.InterfaceC1800210wq0;
import X.RunnableC1805770wyy;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.byted.mgl.merge.service.api.share.BdpGenerateShareImgCallback;
import com.byted.mgl.merge.service.api.share.BdpShareBaseInfo;
import com.byted.mgl.merge.service.api.share.BdpShareCallback;
import com.byted.mgl.merge.service.api.share.BdpShareDialogCallback;
import com.byted.mgl.merge.service.api.share.BdpShareService;
import com.byted.mgl.merge.service.api.share.ShareImCallbackInfo;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.request.BdpRequestCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.minigame.merge.option.share.ShareInfoModel;
import com.ss.android.ugc.aweme.im.service.model.FloatingTipsParams;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.miniapp.EventMapBuilder;
import com.ss.android.ugc.aweme.miniapp_api.depend.IIMDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IMonitorDepend;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.ss.android.ugc.aweme.minigame.merge.bdp.service.share.BdpShareServiceImpl;
import com.ss.android.ugc.aweme.minigame.merge.views.MainProcessProxyActivity;
import com.ss.android.ugc.aweme.minigame_api.merge.MicroConstants;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameRouterDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.model.MiniGameImExtra;
import com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameDependServiceImpl;
import com.ss.android.ugc.aweme.minigame_impl.merge.bdp.ipc.AwemeGameIpcProvider;
import com.ss.android.ugc.aweme.port.in.IAVShootMobService;
import com.ss.android.ugc.aweme.services.IAVServiceProxy;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.tt.miniapp.settings.util.SettingsUtil;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.process.callback.IpcCallback;
import com.tt.miniapphost.util.ProcessIpcUtil;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS154S0400000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class BdpShareServiceImpl implements BdpShareService {
    public static final ConcurrentLinkedQueue<Pair<String, List<Object>>> b = new ConcurrentLinkedQueue<>();
    public BdpShareCallback a;

    @Override // com.byted.mgl.merge.service.api.share.BdpShareService
    public final boolean isSupportPictureToken() {
        return false;
    }

    @Override // com.byted.mgl.merge.service.api.share.BdpShareService
    public final void clearShareInfo() {
        b.clear();
    }

    @Override // com.byted.mgl.merge.service.api.share.BdpShareService
    public final Pair<String, List<Object>> getNextShareInfo() {
        return b.poll();
    }

    @Override // com.byted.mgl.merge.service.api.share.BdpShareService
    public final void registerShareCallback(BdpShareCallback bdpShareCallback) {
        this.a = bdpShareCallback;
    }

    @Override // com.byted.mgl.merge.service.api.share.BdpShareService
    public final void addShareInfo(Pair<String, ? extends List<Object>> shareInfo) {
        Intrinsics.checkNotNullParameter(shareInfo, "shareInfo");
        b.offer(shareInfo);
    }

    public static JSONArray LIZ(List list) throws JSONException {
        if (list == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            JSONObject jSONObjectLIZLLL = LIZLLL(it.next());
            if (jSONObjectLIZLLL != null) {
                jSONArray.put(jSONObjectLIZLLL);
            }
        }
        return jSONArray;
    }

    public static JSONObject LIZLLL(Object obj) throws JSONException {
        if (obj instanceof IMUser) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("contact_type", 0);
            IMUser iMUser = (IMUser) obj;
            jSONObject.put("to_user_id", iMUser.getUid());
            jSONObject.put("followStatus", iMUser.getFollowStatus());
            return jSONObject;
        }
        if (obj instanceof IMConversation) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("contact_type", 1);
            jSONObject2.put("to_user_id", ((IMConversation) obj).getConversationId());
            return jSONObject2;
        }
        return null;
    }

    public static JSONArray LIZJ(Bundle bundle) throws JSONException {
        if (bundle == null) {
            return null;
        }
        Serializable serializable = bundle.getSerializable("selected_contact");
        Serializable serializable2 = bundle.getSerializable("conversation_ids");
        if (serializable == null && serializable2 == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        if (serializable instanceof HashSet) {
            Iterator it = ((HashSet) serializable).iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                JSONObject jSONObjectLIZLLL = LIZLLL(it.next());
                if (jSONObjectLIZLLL != null) {
                    jSONArray.put(jSONObjectLIZLLL);
                }
            }
        }
        if (serializable2 instanceof HashSet) {
            Iterator it2 = ((HashSet) serializable2).iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                JSONObject jSONObjectLIZLLL2 = LIZLLL(it2.next());
                if (jSONObjectLIZLLL2 != null) {
                    jSONArray.put(jSONObjectLIZLLL2);
                }
            }
        }
        return jSONArray;
    }

    @Override // com.byted.mgl.merge.service.api.share.BdpShareService
    public final boolean isBlockChannelDefault(String str, boolean z) {
        if (TextUtils.equals(str, UGCMonitor.TYPE_VIDEO) && z) {
            return true;
        }
        return false;
    }

    public final void LJ(final Bundle bundle, final BdpShareCallback bdpShareCallback) {
        Serializable serializable;
        MiniGameImExtra miniGameImExtra;
        if (bundle == null) {
            if (bdpShareCallback != null) {
                bdpShareCallback.onSuccess(null, null);
            }
            serializable = null;
        } else {
            serializable = bundle.getSerializable("invite_callback_key");
        }
        if ((serializable instanceof MiniGameImExtra) && (miniGameImExtra = (MiniGameImExtra) serializable) != null) {
            JSONArray jSONArray = new JSONArray();
            try {
                Object obj = miniGameImExtra.secIds;
                if (obj == null) {
                    obj = "";
                }
                jSONArray = new JSONArray(obj);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.bd.se.sha.BdpShareServiceImpl", "makeSuccceedUserInfoCallback", "org/json/JSONException", ProfileManager.VERSION);
            }
            if (jSONArray.length() > 0) {
                ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).getUserInfo(jSONArray.optString(0), new BdpAwemeService.UserInfoCallback() { // from class: X.0wzo
                    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.UserInfoCallback
                    public final void onResult(String str, String str2, String str3) {
                        BdpShareCallback bdpShareCallback2 = bdpShareCallback;
                        if (bdpShareCallback2 != null) {
                            String string = new ShareImCallbackInfo(str, str2, str3).toString();
                            BdpShareServiceImpl bdpShareServiceImpl = this;
                            Bundle bundle2 = bundle;
                            bdpShareServiceImpl.getClass();
                            bdpShareCallback2.onSuccess(string, BdpShareServiceImpl.LIZJ(bundle2));
                        }
                    }
                });
                return;
            }
        }
        if (bdpShareCallback != null) {
            bdpShareCallback.onSuccess(null, LIZJ(bundle));
        }
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [X.0wzn] */
    @Override // com.byted.mgl.merge.service.api.share.BdpShareService
    public final boolean share(final Activity activity, final BdpShareBaseInfo shareInfoModel, final BdpShareCallback bdpShareCallback) {
        String string;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shareInfoModel, "shareInfoModel");
        String str = shareInfoModel.imMsgContent;
        if (str != null && str.length() != 0) {
            BdpPool.postMain(new ALambdaS154S0400000_35(this, activity, shareInfoModel, bdpShareCallback, 7));
            return true;
        }
        final C1805760wyx c1805760wyx = new C1805760wyx(activity);
        BdpThreadUtil.runOnUIThread(new RunnableC1805770wyy(c1805760wyx));
        Bundle bundleLJI = C485620IuL.LJI();
        if (bundleLJI != null) {
            string = bundleLJI.getString("sessionId");
        } else {
            string = null;
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        JSONObject jsonHostFirst = SettingsUtil.getJsonHostFirst(GameSettings.MGL_DYNATIC_CARD_STYLE.toString());
        if (jsonHostFirst != null) {
            intRef.element = jsonHostFirst.optInt("type", 0);
        }
        String appId = shareInfoModel.shareAppInfo.appId;
        Intrinsics.checkNotNullExpressionValue(appId, "appId");
        int i = intRef.element;
        final ?? r7 = new InterfaceC1800210wq0() { // from class: X.0wzn
            @Override // X.InterfaceC1800210wq0
            public final void LIZIZ() {
                BdpShareServiceImpl bdpShareServiceImpl = this.LIZ;
                int i2 = intRef.element;
                BdpShareBaseInfo bdpShareBaseInfo = shareInfoModel;
                bdpShareServiceImpl.LIZIZ(i2, bdpShareBaseInfo, c1805760wyx, activity, bdpShareCallback, bdpShareBaseInfo.shareAppInfo.appIcon);
            }

            @Override // X.InterfaceC1800210wq0
            public final void LIZ(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                this.LIZ.LIZIZ(intRef.element, shareInfoModel, c1805760wyx, activity, bdpShareCallback, url);
            }
        };
        Uri.Builder builderBuildUpon = Uri.parse("https://minigame.zijieapi.com/mgplatform/api/apps/data/get_social_card_cfg").buildUpon();
        builderBuildUpon.appendQueryParameter("mp_id", appId);
        builderBuildUpon.appendQueryParameter("card_type", String.valueOf(i));
        HashMap map = new HashMap();
        if (string != null) {
            map.put("x-tma-host-sessionid", string);
        } else {
            r7.LIZIZ();
        }
        String string2 = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(string2, BdpFromSource.merge);
        builder.addHostCommonParams(true);
        builder.setHeaders(map);
        builder.get();
        BdpNetworkManager.Companion.with(activity).queueRequest(builder.build(), new BdpRequestCallback() { // from class: X.0wpz
            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public final void onCancel(int i2, BdpNetRequest request) {
                Intrinsics.checkNotNullParameter(request, "request");
            }

            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public final void onStart(int i2) {
            }

            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public final void onFinish(int i2, BdpNetRequest request, BdpNetResponse response) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(response, "response");
                if (!response.isSuccessful()) {
                    r7.LIZIZ();
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(response.stringBody());
                    if (jSONObject.optInt("err_no") != 0) {
                        r7.LIZIZ();
                        return;
                    }
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONObject("data").optJSONArray("configs");
                    int length = jSONArrayOptJSONArray.length();
                    String strOptString = "";
                    for (int i3 = 0; i3 < length; i3++) {
                        JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i3);
                        jSONObject2.optInt("card_type", 0);
                        strOptString = jSONObject2.optString("img_url", "");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    }
                    r7.LIZ(strOptString);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.bd.se.sha.ImGetTccConfig$getTccConfig$1", "ofin1", "org/json/JSONException", ProfileManager.VERSION);
                    r7.LIZIZ();
                }
            }
        });
        return true;
    }

    public final void LJFF(final Activity activity, BdpShareBaseInfo shareInfoModel, BdpShareCallback bdpShareCallback) {
        final BdpShareCallback bdpShareCallback2;
        JSONObject jsonHostFirst;
        ArrayList<String> arrayList;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shareInfoModel, "shareInfoModel");
        if (bdpShareCallback == null) {
            bdpShareCallback2 = this.a;
        } else {
            bdpShareCallback2 = bdpShareCallback;
        }
        if (shareInfoModel.shareAppInfo == null) {
            return;
        }
        boolean z = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appid:");
        sb.append(shareInfoModel.shareAppInfo.appId);
        sb.append(" query:");
        sb.append(shareInfoModel.queryString);
        sb.append(" has_extra_data:");
        sb.append(shareInfoModel.getExtraString());
        AppBrandLogger.i("share_info_extra_checker", StringBuilderCache.release(sb));
        IMonitorDepend monitorDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getMonitorDepend();
        if (monitorDepend != null) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("appid", shareInfoModel.shareAppInfo.appId);
            eventMapBuilder.appendParam("schema", shareInfoModel.shareAppInfo.schema);
            eventMapBuilder.appendParam("query", shareInfoModel.queryString);
            eventMapBuilder.appendParam("has_extra", !TextUtils.isEmpty(shareInfoModel.getExtraString()) ? 1 : 0);
            monitorDepend.onEventV3("share_info_model", eventMapBuilder.builder());
        }
        if (TextUtils.equals(UGCMonitor.TYPE_VIDEO, shareInfoModel.innerChannel) && (shareInfoModel instanceof ShareInfoModel)) {
            VideoShareHelper.LIZ.LIZJ(activity, (ShareInfoModel) shareInfoModel, bdpShareCallback2);
            return;
        }
        String schema = null;
        Map<String, String> shootCommonParams = null;
        if (TextUtils.equals("picture", shareInfoModel.innerChannel) && (shareInfoModel instanceof ShareInfoModel)) {
            ShareInfoModel shareInfoModel2 = (ShareInfoModel) shareInfoModel;
            Intrinsics.checkNotNullParameter(shareInfoModel2, "shareInfoModel");
            if (!TextUtils.equals("picture", shareInfoModel2.innerChannel)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("not picture channel share , channel =  ");
                sb2.append(shareInfoModel2.innerChannel);
                BdpLogger.e("VideoShareHelper", StringBuilderCache.release(sb2));
                return;
            }
            Intent intent = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
            intent.addFlags(268435456);
            shareInfoModel2.shareExtra.updateData("deletable", Boolean.TRUE);
            VideoShareHelper.LIZ(shareInfoModel2, intent, 2, false);
            intent.putExtra("micro_app_content_title", (String) shareInfoModel2.getExtraData("contentTitle"));
            String str = (String) shareInfoModel2.getExtraData("bgmStrategy");
            if (str == null) {
                str = "random";
            }
            intent.putExtra("bgm_strategy", str);
            String str2 = (String) shareInfoModel2.getExtraData("contentDescription");
            if (str2 == null) {
                str2 = "";
            }
            intent.putExtra(MiPushMessage.KEY_DESC, str2);
            intent.putExtra("micro_app_title", shareInfoModel2.title);
            JSONArray jSONArray = (JSONArray) shareInfoModel2.getExtraData("hashtag_list");
            if (jSONArray == null) {
                arrayList = new ArrayList<>();
            } else {
                arrayList = new ArrayList<>();
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    arrayList.add(jSONArray.optString(i));
                }
            }
            intent.putStringArrayListExtra("hashtag_list", arrayList);
            intent.putStringArrayListExtra("picture_paths", shareInfoModel2.getExtra().LIZJ());
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            BdpLogger.d("VideoShareHelper", "openImageVideoEdit, creationId = " + string);
            intent.putExtra("creation_id", string);
            intent.putExtra("shoot_way", "mp_share_page");
            ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new C1807320x1T(bdpShareCallback));
            intent.putExtra("proxy_type", 23);
            VideoShareHelper.LJ(activity, intent);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("shoot_way", "mp_share_page");
            jSONObject.put("creation_id", string);
            IAVServiceProxy iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin = AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false);
            if (iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin != null) {
                IAVShootMobService shootMobService = iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin.getShootMobService();
                if (shootMobService != null) {
                    shootCommonParams = shootMobService.getShootCommonParams();
                }
                ExtensionsKt.putAll(jSONObject, shootCommonParams);
            }
            C485620IuL.LJII("shoot", jSONObject);
            return;
        }
        if (TextUtils.equals("fancyCodeShare", shareInfoModel.innerChannel)) {
            BdpPool.runOnMain(new ALambdaS154S0400000_35(activity, shareInfoModel, bdpShareCallback, this, 6));
            return;
        }
        if (TextUtils.equals("aweme_friend", shareInfoModel.innerChannel)) {
            IMiniGameRouterDepend routerDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getRouterDepend();
            if (routerDepend == null) {
                return;
            }
            routerDepend.openShareGameActivity(activity, C1807300x1R.LIZ(shareInfoModel));
            return;
        }
        if (TextUtils.equals(shareInfoModel.shareType, "copy")) {
            IMiniGameBaseLibDepend baseLibDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getBaseLibDepend();
            if (baseLibDepend != null) {
                baseLibDepend.copyLink(activity, shareInfoModel.outerShareUrl);
            }
            if (bdpShareCallback2 == null) {
                return;
            }
            bdpShareCallback2.onSuccess("success", null);
            return;
        }
        if (TextUtils.equals(shareInfoModel.shareType, "chat_mergeIM")) {
            ((AwemeGameIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AwemeGameIpcProvider.class)).updateShareDialogInfo(C1807300x1R.LIZ(shareInfoModel));
            return;
        }
        if (!TextUtils.equals(shareInfoModel.shareType, "chat_merge") && !TextUtils.equals(shareInfoModel.from, "quick_share_more")) {
            if (!TextUtils.equals(shareInfoModel.shareType, "weixin") && !TextUtils.equals(shareInfoModel.shareType, "qq") && !TextUtils.equals(shareInfoModel.shareType, "qzone") && !TextUtils.equals(shareInfoModel.shareType, "weixin_moments")) {
                if (TextUtils.equals(shareInfoModel.shareType, "chat_share_direct")) {
                    Intent intent2 = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
                    intent2.putExtra("proxy_type", 22);
                    intent2.putExtra("micro_app_schema", shareInfoModel.shareAppInfo.schema);
                    ProcessIpcUtil.fillCrossProcessCallbackIntent(intent2, new IpcCallback() { // from class: X.0wzy
                        @Override // com.tt.miniapphost.process.callback.IpcCallback
                        public final void onIpcConnectError() {
                            BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                            if (bdpShareCallback3 != null) {
                                bdpShareCallback3.onFail("ipc fail", null);
                            }
                        }

                        @Override // com.tt.miniapphost.process.callback.IpcCallback
                        public final void onIpcCallback(Bundle bundle) {
                            if (bundle == null) {
                                BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                                if (bdpShareCallback3 != null) {
                                    bdpShareCallback3.onFail(null, null);
                                    return;
                                }
                                return;
                            }
                            if (bundle.getBoolean("proxy_result")) {
                                this.LJ(bundle, bdpShareCallback2);
                                return;
                            }
                            BdpShareCallback bdpShareCallback4 = bdpShareCallback2;
                            if (bdpShareCallback4 == null) {
                                return;
                            }
                            bdpShareCallback4.onCancel(null);
                        }
                    });
                    IMiniGameRouterDepend routerDepend2 = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getRouterDepend();
                    if (routerDepend2 == null) {
                        return;
                    }
                    routerDepend2.openImShareActivity(activity, intent2, C1807300x1R.LIZ(shareInfoModel), new OnMicroShareEventListener() { // from class: X.0x1U
                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final /* synthetic */ void onDialogClick(String str3, String str4) {
                            OnMicroShareEventListener.CC.$default$onDialogClick(this, str3, str4);
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final /* synthetic */ void onDialogHide(String str3) {
                            OnMicroShareEventListener.CC.$default$onDialogHide(this, str3);
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final /* synthetic */ void onDialogShow(String str3) {
                            OnMicroShareEventListener.CC.$default$onDialogShow(this, str3);
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onItemClick(String str3, boolean z2) {
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onCancel(String str3) {
                            BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                            if (bdpShareCallback3 != null) {
                                bdpShareCallback3.onCancel(str3);
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onFail(String str3) {
                            BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                            if (bdpShareCallback3 != null) {
                                bdpShareCallback3.onFail(str3, null);
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onSuccess(String str3) {
                            BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                            if (bdpShareCallback3 != null) {
                                bdpShareCallback3.onSuccess(str3, null);
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onFail(String str3, List<Object> list) {
                            BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                            if (bdpShareCallback3 != null) {
                                this.getClass();
                                bdpShareCallback3.onFail(str3, BdpShareServiceImpl.LIZ(list));
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onSuccess(String str3, List<Object> list) {
                            BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                            if (bdpShareCallback3 != null) {
                                this.getClass();
                                bdpShareCallback3.onSuccess(str3, BdpShareServiceImpl.LIZ(list));
                            }
                        }
                    });
                    return;
                }
                if (TextUtils.equals(shareInfoModel.shareType, "chat_share_message_direct")) {
                    Intent intent3 = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
                    intent3.putExtra("proxy_type", 21);
                    intent3.putExtra("micro_app_schema", shareInfoModel.shareAppInfo.schema);
                    ProcessIpcUtil.fillCrossProcessCallbackIntent(intent3, new IpcCallback() { // from class: X.0wzw
                        @Override // com.tt.miniapphost.process.callback.IpcCallback
                        public final void onIpcConnectError() {
                            BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                            if (bdpShareCallback3 != null) {
                                bdpShareCallback3.onFail("ipc fail", null);
                            }
                        }

                        @Override // com.tt.miniapphost.process.callback.IpcCallback
                        public final void onIpcCallback(Bundle bundle) {
                            if (bundle != null && bundle.getBoolean("proxy_result")) {
                                this.LJ(bundle, bdpShareCallback2);
                                return;
                            }
                            BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                            if (bdpShareCallback3 == null) {
                                return;
                            }
                            this.getClass();
                            bdpShareCallback3.onFail(null, BdpShareServiceImpl.LIZJ(bundle));
                        }
                    });
                    IMiniGameRouterDepend routerDepend3 = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getRouterDepend();
                    if (routerDepend3 == null) {
                        return;
                    }
                    routerDepend3.openImShareActivity(activity, intent3, C1807300x1R.LIZ(shareInfoModel), new OnMicroShareEventListener() { // from class: X.0x1U
                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final /* synthetic */ void onDialogClick(String str3, String str4) {
                            OnMicroShareEventListener.CC.$default$onDialogClick(this, str3, str4);
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final /* synthetic */ void onDialogHide(String str3) {
                            OnMicroShareEventListener.CC.$default$onDialogHide(this, str3);
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final /* synthetic */ void onDialogShow(String str3) {
                            OnMicroShareEventListener.CC.$default$onDialogShow(this, str3);
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onItemClick(String str3, boolean z2) {
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onCancel(String str3) {
                            BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                            if (bdpShareCallback3 != null) {
                                bdpShareCallback3.onCancel(str3);
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onFail(String str3) {
                            BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                            if (bdpShareCallback3 != null) {
                                bdpShareCallback3.onFail(str3, null);
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onSuccess(String str3) {
                            BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                            if (bdpShareCallback3 != null) {
                                bdpShareCallback3.onSuccess(str3, null);
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onFail(String str3, List<Object> list) {
                            BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                            if (bdpShareCallback3 != null) {
                                this.getClass();
                                bdpShareCallback3.onFail(str3, BdpShareServiceImpl.LIZ(list));
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onSuccess(String str3, List<Object> list) {
                            BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                            if (bdpShareCallback3 != null) {
                                this.getClass();
                                bdpShareCallback3.onSuccess(str3, BdpShareServiceImpl.LIZ(list));
                            }
                        }
                    });
                    return;
                }
                if (TextUtils.equals(shareInfoModel.shareType, "chat_share_group_direct")) {
                    Intent intent4 = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
                    intent4.putExtra("proxy_type", 25);
                    intent4.putExtra("conversation_id", (String) shareInfoModel.getExtraData("to_user_id"));
                    intent4.putExtra("msg_type", shareInfoModel.imMsgType);
                    intent4.putExtra("msg_content", shareInfoModel.imMsgContent);
                    ProcessIpcUtil.fillCrossProcessCallbackIntent(intent4, new IpcCallback() { // from class: X.0wzx
                        @Override // com.tt.miniapphost.process.callback.IpcCallback
                        public final void onIpcConnectError() {
                            BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                            if (bdpShareCallback3 != null) {
                                bdpShareCallback3.onFail("ipc fail", null);
                            }
                        }

                        @Override // com.tt.miniapphost.process.callback.IpcCallback
                        public final void onIpcCallback(Bundle bundle) {
                            if (bundle != null && bundle.getBoolean("proxy_result")) {
                                this.LJ(bundle, bdpShareCallback2);
                                return;
                            }
                            BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                            if (bdpShareCallback3 == null) {
                                return;
                            }
                            this.getClass();
                            bdpShareCallback3.onFail(null, BdpShareServiceImpl.LIZJ(bundle));
                        }
                    });
                    IMiniGameRouterDepend routerDepend4 = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getRouterDepend();
                    if (routerDepend4 == null) {
                        return;
                    }
                    routerDepend4.openImShareActivity(activity, intent4, C1807300x1R.LIZ(shareInfoModel), new OnMicroShareEventListener() { // from class: X.0x1U
                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final /* synthetic */ void onDialogClick(String str3, String str4) {
                            OnMicroShareEventListener.CC.$default$onDialogClick(this, str3, str4);
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final /* synthetic */ void onDialogHide(String str3) {
                            OnMicroShareEventListener.CC.$default$onDialogHide(this, str3);
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final /* synthetic */ void onDialogShow(String str3) {
                            OnMicroShareEventListener.CC.$default$onDialogShow(this, str3);
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onItemClick(String str3, boolean z2) {
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onCancel(String str3) {
                            BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                            if (bdpShareCallback3 != null) {
                                bdpShareCallback3.onCancel(str3);
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onFail(String str3) {
                            BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                            if (bdpShareCallback3 != null) {
                                bdpShareCallback3.onFail(str3, null);
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onSuccess(String str3) {
                            BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                            if (bdpShareCallback3 != null) {
                                bdpShareCallback3.onSuccess(str3, null);
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onFail(String str3, List<Object> list) {
                            BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                            if (bdpShareCallback3 != null) {
                                this.getClass();
                                bdpShareCallback3.onFail(str3, BdpShareServiceImpl.LIZ(list));
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onSuccess(String str3, List<Object> list) {
                            BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                            if (bdpShareCallback3 != null) {
                                this.getClass();
                                bdpShareCallback3.onSuccess(str3, BdpShareServiceImpl.LIZ(list));
                            }
                        }
                    });
                    return;
                }
                if (TextUtils.equals(shareInfoModel.from, "quick_share")) {
                    Pair<String, List<Object>> nextShareInfo = getNextShareInfo();
                    if (nextShareInfo != null) {
                        String first = nextShareInfo.getFirst();
                        Bundle bundle = new Bundle();
                        final List<Object> second = nextShareInfo.getSecond();
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : second) {
                            if (obj instanceof Serializable) {
                                arrayList2.add(obj);
                            }
                        }
                        Iterator it = arrayList2.iterator();
                        int i2 = 0;
                        while (it.hasNext()) {
                            Object next = it.next();
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            bundle.putSerializable(String.valueOf(i2), (Serializable) next);
                            i2 = i3;
                        }
                        BdpLogger.i("BdpShareServiceImpl", "send message{" + first + "} to " + second.size() + " contacts from quick_share");
                        Intent intent5 = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
                        intent5.putExtra("proxy_type", 27);
                        intent5.putExtra("enter_from", "mp_more_selected_friendlist");
                        intent5.putExtra("extra_data", C1807300x1R.LIZ(shareInfoModel));
                        intent5.putExtra("contactList", bundle);
                        intent5.putExtra("contactListSize", bundle.size());
                        intent5.putExtra("message", first);
                        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent5, new IpcCallback() { // from class: X.0x1Y
                            @Override // com.tt.miniapphost.process.callback.IpcCallback
                            public final void onIpcConnectError() {
                                BdpLogger.e("BdpShareServiceImpl", "open share dialog ipc error");
                                BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                                if (bdpShareCallback3 != null) {
                                    bdpShareCallback3.onFail("ipc fail", null);
                                }
                            }

                            @Override // com.tt.miniapphost.process.callback.IpcCallback
                            public final void onIpcCallback(Bundle bundle2) {
                                if (bundle2 == null) {
                                    BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                                    if (bdpShareCallback3 != null) {
                                        bdpShareCallback3.onFail("data is null", null);
                                        return;
                                    }
                                    return;
                                }
                                String string2 = bundle2.getString("proxy_final_result");
                                if (bundle2.getBoolean("proxy_result")) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("share directly success, result=");
                                    sb3.append(string2);
                                    BdpLogger.i("BdpShareServiceImpl", StringBuilderCache.release(sb3));
                                    IIMDepend iMDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getIMDepend();
                                    if (iMDepend != null) {
                                        Activity activity2 = activity;
                                        iMDepend.showImSnackBar(activity2, second, new FloatingTipsParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity2.getWindow()), null, null, null, null, null, 62), null, null);
                                    }
                                    BdpShareCallback bdpShareCallback4 = bdpShareCallback2;
                                    if (bdpShareCallback4 == null) {
                                        return;
                                    }
                                    bdpShareCallback4.onSuccess(string2, null);
                                    return;
                                }
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("share directly fail, result=");
                                sb4.append(string2);
                                BdpLogger.i("BdpShareServiceImpl", StringBuilderCache.release(sb4));
                                BdpShareCallback bdpShareCallback5 = bdpShareCallback2;
                                if (bdpShareCallback5 == null) {
                                    return;
                                }
                                bdpShareCallback5.onFail(string2, null);
                            }
                        });
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent5);
                        return;
                    }
                    if (bdpShareCallback2 == null) {
                        return;
                    }
                    bdpShareCallback2.onFail("share info is null", null);
                    return;
                }
                IMiniGameRouterDepend routerDepend5 = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getRouterDepend();
                if (routerDepend5 == null) {
                    return;
                }
                routerDepend5.openShareCommandDialog(activity, C1807300x1R.LIZ(shareInfoModel), new OnMicroShareEventListener() { // from class: X.0x1U
                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                    public final /* synthetic */ void onDialogClick(String str3, String str4) {
                        OnMicroShareEventListener.CC.$default$onDialogClick(this, str3, str4);
                    }

                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                    public final /* synthetic */ void onDialogHide(String str3) {
                        OnMicroShareEventListener.CC.$default$onDialogHide(this, str3);
                    }

                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                    public final /* synthetic */ void onDialogShow(String str3) {
                        OnMicroShareEventListener.CC.$default$onDialogShow(this, str3);
                    }

                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                    public final void onItemClick(String str3, boolean z2) {
                    }

                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                    public final void onCancel(String str3) {
                        BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                        if (bdpShareCallback3 != null) {
                            bdpShareCallback3.onCancel(str3);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                    public final void onFail(String str3) {
                        BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                        if (bdpShareCallback3 != null) {
                            bdpShareCallback3.onFail(str3, null);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                    public final void onSuccess(String str3) {
                        BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                        if (bdpShareCallback3 != null) {
                            bdpShareCallback3.onSuccess(str3, null);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                    public final void onFail(String str3, List<Object> list) {
                        BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                        if (bdpShareCallback3 != null) {
                            this.getClass();
                            bdpShareCallback3.onFail(str3, BdpShareServiceImpl.LIZ(list));
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                    public final void onSuccess(String str3, List<Object> list) {
                        BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                        if (bdpShareCallback3 != null) {
                            this.getClass();
                            bdpShareCallback3.onSuccess(str3, BdpShareServiceImpl.LIZ(list));
                        }
                    }
                });
                return;
            }
            if (shareInfoModel.shareAppInfo.type == 2 && !TextUtils.equals("screenshot", shareInfoModel.position) && (jsonHostFirst = SettingsUtil.getJsonHostFirst("bdp_share_token")) != null && jsonHostFirst.optInt("open", 0) == 1) {
                SchemaInfo.Builder builder = new SchemaInfo.Builder(shareInfoModel.shareAppInfo.schema);
                String SHARE_TOKEN = MicroConstants.Scene.SHARE_TOKEN;
                Intrinsics.checkNotNullExpressionValue(SHARE_TOKEN, "SHARE_TOKEN");
                builder.scene(SHARE_TOKEN);
                String shareToken = shareInfoModel.shareToken;
                Intrinsics.checkNotNullExpressionValue(shareToken, "shareToken");
                builder.customField("share_token", shareToken);
                builder.bdpLogLaunchFrom("share");
                builder.bdpLogLocation("share_token");
                SchemaInfo schemaInfoBuild = builder.build();
                IMiniGameRouterDepend routerDepend6 = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getRouterDepend();
                if (routerDepend6 != null) {
                    BdpShareBaseInfo.ShareAppInfo shareAppInfo = shareInfoModel.shareAppInfo;
                    String str3 = shareAppInfo.appId;
                    String str4 = shareAppInfo.appName;
                    if (schemaInfoBuild != null) {
                        schema = schemaInfoBuild.toSchema();
                    }
                    routerDepend6.showCommandDialog(activity, str3, str4, schema, shareInfoModel.shareType, new OnMicroShareEventListener() { // from class: X.0x1U
                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final /* synthetic */ void onDialogClick(String str32, String str42) {
                            OnMicroShareEventListener.CC.$default$onDialogClick(this, str32, str42);
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final /* synthetic */ void onDialogHide(String str32) {
                            OnMicroShareEventListener.CC.$default$onDialogHide(this, str32);
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final /* synthetic */ void onDialogShow(String str32) {
                            OnMicroShareEventListener.CC.$default$onDialogShow(this, str32);
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onItemClick(String str32, boolean z2) {
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onCancel(String str32) {
                            BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                            if (bdpShareCallback3 != null) {
                                bdpShareCallback3.onCancel(str32);
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onFail(String str32) {
                            BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                            if (bdpShareCallback3 != null) {
                                bdpShareCallback3.onFail(str32, null);
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onSuccess(String str32) {
                            BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                            if (bdpShareCallback3 != null) {
                                bdpShareCallback3.onSuccess(str32, null);
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onFail(String str32, List<Object> list) {
                            BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                            if (bdpShareCallback3 != null) {
                                this.getClass();
                                bdpShareCallback3.onFail(str32, BdpShareServiceImpl.LIZ(list));
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onSuccess(String str32, List<Object> list) {
                            BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                            if (bdpShareCallback3 != null) {
                                this.getClass();
                                bdpShareCallback3.onSuccess(str32, BdpShareServiceImpl.LIZ(list));
                            }
                        }
                    });
                    return;
                }
                return;
            }
            IMiniGameRouterDepend routerDepend7 = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getRouterDepend();
            if (routerDepend7 == null) {
                return;
            }
            routerDepend7.openShareCommandDialog(activity, C1807300x1R.LIZ(shareInfoModel), new OnMicroShareEventListener() { // from class: X.0x1U
                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final /* synthetic */ void onDialogClick(String str32, String str42) {
                    OnMicroShareEventListener.CC.$default$onDialogClick(this, str32, str42);
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final /* synthetic */ void onDialogHide(String str32) {
                    OnMicroShareEventListener.CC.$default$onDialogHide(this, str32);
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final /* synthetic */ void onDialogShow(String str32) {
                    OnMicroShareEventListener.CC.$default$onDialogShow(this, str32);
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final void onItemClick(String str32, boolean z2) {
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final void onCancel(String str32) {
                    BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                    if (bdpShareCallback3 != null) {
                        bdpShareCallback3.onCancel(str32);
                    }
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final void onFail(String str32) {
                    BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                    if (bdpShareCallback3 != null) {
                        bdpShareCallback3.onFail(str32, null);
                    }
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final void onSuccess(String str32) {
                    BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                    if (bdpShareCallback3 != null) {
                        bdpShareCallback3.onSuccess(str32, null);
                    }
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final void onFail(String str32, List<Object> list) {
                    BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                    if (bdpShareCallback3 != null) {
                        this.getClass();
                        bdpShareCallback3.onFail(str32, BdpShareServiceImpl.LIZ(list));
                    }
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final void onSuccess(String str32, List<Object> list) {
                    BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                    if (bdpShareCallback3 != null) {
                        this.getClass();
                        bdpShareCallback3.onSuccess(str32, BdpShareServiceImpl.LIZ(list));
                    }
                }
            });
            return;
        }
        Intent intent6 = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
        intent6.putExtra("proxy_type", 3);
        intent6.putExtra("micro_app_schema", shareInfoModel.shareAppInfo.schema);
        BdpShareBaseInfo.ShareAppInfo shareAppInfo2 = shareInfoModel.shareAppInfo;
        if (shareAppInfo2 == null || shareAppInfo2.orientation != 1) {
            z = false;
        }
        intent6.putExtra("is_landScape", z);
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent6, new IpcCallback() { // from class: X.0wzp
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcConnectError() {
                BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                if (bdpShareCallback3 != null) {
                    bdpShareCallback3.onFail("ipc fail", null);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onIpcCallback(android.os.Bundle r4) {
                /*
                    r3 = this;
                    if (r4 == 0) goto L30
                    java.lang.String r0 = "proxy_result"
                    boolean r1 = r4.getBoolean(r0)
                    r0 = 1
                    if (r1 != r0) goto L30
                Lb:
                    r2 = 0
                    if (r0 == 0) goto L1f
                    com.byted.mgl.merge.service.api.share.BdpShareCallback r1 = r1
                    if (r1 == 0) goto L1e
                    com.ss.android.ugc.aweme.minigame.merge.bdp.service.share.BdpShareServiceImpl r0 = r2
                    r0.getClass()
                    org.json.JSONArray r0 = com.ss.android.ugc.aweme.minigame.merge.bdp.service.share.BdpShareServiceImpl.LIZJ(r4)
                    r1.onSuccess(r2, r0)
                L1e:
                    return
                L1f:
                    com.byted.mgl.merge.service.api.share.BdpShareCallback r1 = r1
                    if (r1 == 0) goto L1e
                    com.ss.android.ugc.aweme.minigame.merge.bdp.service.share.BdpShareServiceImpl r0 = r2
                    r0.getClass()
                    org.json.JSONArray r0 = com.ss.android.ugc.aweme.minigame.merge.bdp.service.share.BdpShareServiceImpl.LIZJ(r4)
                    r1.onFail(r2, r0)
                    return
                L30:
                    r0 = 0
                    goto Lb
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1806300wzp.onIpcCallback(android.os.Bundle):void");
            }
        });
        IMiniGameRouterDepend routerDepend8 = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getRouterDepend();
        if (routerDepend8 == null) {
            return;
        }
        routerDepend8.openImShareActivity(activity, intent6, C1807300x1R.LIZ(shareInfoModel), new OnMicroShareEventListener() { // from class: X.0x1U
            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
            public final /* synthetic */ void onDialogClick(String str32, String str42) {
                OnMicroShareEventListener.CC.$default$onDialogClick(this, str32, str42);
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
            public final /* synthetic */ void onDialogHide(String str32) {
                OnMicroShareEventListener.CC.$default$onDialogHide(this, str32);
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
            public final /* synthetic */ void onDialogShow(String str32) {
                OnMicroShareEventListener.CC.$default$onDialogShow(this, str32);
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
            public final void onItemClick(String str32, boolean z2) {
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
            public final void onCancel(String str32) {
                BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                if (bdpShareCallback3 != null) {
                    bdpShareCallback3.onCancel(str32);
                }
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
            public final void onFail(String str32) {
                BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                if (bdpShareCallback3 != null) {
                    bdpShareCallback3.onFail(str32, null);
                }
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
            public final void onSuccess(String str32) {
                BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                if (bdpShareCallback3 != null) {
                    bdpShareCallback3.onSuccess(str32, null);
                }
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
            public final void onFail(String str32, List<Object> list) {
                BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                if (bdpShareCallback3 != null) {
                    this.getClass();
                    bdpShareCallback3.onFail(str32, BdpShareServiceImpl.LIZ(list));
                }
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
            public final void onSuccess(String str32, List<Object> list) {
                BdpShareCallback bdpShareCallback3 = bdpShareCallback2;
                if (bdpShareCallback3 != null) {
                    this.getClass();
                    bdpShareCallback3.onSuccess(str32, BdpShareServiceImpl.LIZ(list));
                }
            }
        });
    }

    @Override // com.byted.mgl.merge.service.api.share.BdpShareService
    public final void generateShareImgWithIcon(final Context context, String str, final String str2, final BdpGenerateShareImgCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (context == null) {
            callback.onFail("generate share image failed, context is null");
            return;
        }
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
        lightenImageRequestBuilderLoad.with(context);
        lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.0XDx
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onProgress(float f) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCanceled() {
                callback.onFail("[generateShareImgByAppIcon] onCanceled");
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                String message;
                BdpGenerateShareImgCallback bdpGenerateShareImgCallback = callback;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[generateShareImgByAppIcon] onFailed:");
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                sb.append(message);
                bdpGenerateShareImgCallback.onFail(StringBuilderCache.release(sb));
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:40:0x023e A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Type inference failed for: r11v11 */
            /* JADX WARN: Type inference failed for: r11v12 */
            /* JADX WARN: Type inference failed for: r11v13 */
            /* JADX WARN: Type inference failed for: r11v14 */
            /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r11v7 */
            /* JADX WARN: Type inference failed for: r11v9 */
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onCompleted(android.graphics.Bitmap r31) throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 600
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C849460XDx.onCompleted(android.graphics.Bitmap):void");
            }
        });
    }

    @Override // com.byted.mgl.merge.service.api.share.BdpShareService
    public final void openShareDialog(final Activity activity, BdpShareBaseInfo bdpShareBaseInfo, final BdpShareDialogCallback bdpShareDialogCallback, boolean z) {
        String str;
        BdpShareBaseInfo.ShareAppInfo shareAppInfo;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
        intent.putExtra("proxy_type", 24);
        if (bdpShareBaseInfo != null) {
            String str2 = (String) bdpShareBaseInfo.getExtraData("origin_conversation_id");
            if (str2 != null) {
                intent.putExtra("origin_conversation_id", str2);
            }
            Boolean bool = (Boolean) bdpShareBaseInfo.getExtraData("useTeamInvitationStyle");
            if (bool != null) {
                intent.putExtra("use_team_invitation_style", bool.booleanValue());
            }
            String str3 = (String) bdpShareBaseInfo.getExtraData("shareImagePath");
            if (str3 != null) {
                intent.putExtra("share_image_path", str3);
            }
        }
        boolean z2 = false;
        if (bdpShareBaseInfo != null && (shareAppInfo = bdpShareBaseInfo.shareAppInfo) != null && shareAppInfo.orientation == 1) {
            z2 = true;
        }
        intent.putExtra("is_landScape", z2);
        Bundle bundle = null;
        if (bdpShareBaseInfo != null) {
            str = bdpShareBaseInfo.position;
        } else {
            str = null;
        }
        if (TextUtils.equals("screenshot", str)) {
            intent.putExtra("proxy_type", 28);
            if (bdpShareBaseInfo != null) {
                bundle = bdpShareBaseInfo.screenshotShareInfo;
            }
            intent.putExtra("share_screenshot_info", bundle);
        }
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new IpcCallback() { // from class: X.0x1X
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcConnectError() {
                BdpLogger.e("BdpShareServiceImpl", "open share dialog ipc error");
                BdpShareDialogCallback bdpShareDialogCallback2 = bdpShareDialogCallback;
                if (bdpShareDialogCallback2 != null) {
                    bdpShareDialogCallback2.onCancel();
                }
            }

            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcCallback(Bundle bundle2) {
                JSONArray jSONArray = null;
                if (bundle2 == null) {
                    BdpShareCallback bdpShareCallback = this.LIZ.a;
                    if (bdpShareCallback != null) {
                        bdpShareCallback.onFail("call back data is null", null);
                        return;
                    }
                    BdpShareDialogCallback bdpShareDialogCallback2 = bdpShareDialogCallback;
                    if (bdpShareDialogCallback2 == null) {
                        return;
                    }
                    bdpShareDialogCallback2.onCancel();
                    return;
                }
                String string = bundle2.getString("proxy_final_result");
                if (bundle2.getBoolean("proxy_result")) {
                    if (bundle2.getBoolean("isItemClick")) {
                        BdpShareDialogCallback bdpShareDialogCallback3 = bdpShareDialogCallback;
                        if (bdpShareDialogCallback3 == null) {
                            return;
                        }
                        bdpShareDialogCallback3.onItemClick(string, bundle2.getBoolean("canCallback"));
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("open share dialog success, result=");
                    sb.append(string);
                    BdpLogger.i("BdpShareServiceImpl", StringBuilderCache.release(sb));
                    ArrayList arrayList = new ArrayList();
                    int i = bundle2.getInt("proxy_event_extra");
                    for (int i2 = 0; i2 < i; i2++) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("proxy_event_extra");
                        sb2.append(i2);
                        Serializable serializable = bundle2.getSerializable(StringBuilderCache.release(sb2));
                        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMContact");
                        arrayList.add(serializable);
                    }
                    IIMDepend iMDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getIMDepend();
                    if (iMDepend != null) {
                        Activity activity2 = activity;
                        jSONArray = null;
                        iMDepend.showImSnackBar(activity2, arrayList, new FloatingTipsParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity2.getWindow()), null, null, null, null, null, 62), null, null);
                    }
                    BdpShareCallback bdpShareCallback2 = this.LIZ.a;
                    if (bdpShareCallback2 != null) {
                        bdpShareCallback2.onSuccess(string, jSONArray);
                        return;
                    }
                    BdpShareDialogCallback bdpShareDialogCallback4 = bdpShareDialogCallback;
                    if (bdpShareDialogCallback4 == null) {
                        return;
                    }
                    bdpShareDialogCallback4.onSuccess(string);
                    return;
                }
                if (bundle2.getBoolean("proxy_cancel")) {
                    BdpShareCallback bdpShareCallback3 = this.LIZ.a;
                    if (bdpShareCallback3 != null) {
                        bdpShareCallback3.onCancel(string);
                        return;
                    }
                    BdpShareDialogCallback bdpShareDialogCallback5 = bdpShareDialogCallback;
                    if (bdpShareDialogCallback5 == null) {
                        return;
                    }
                    bdpShareDialogCallback5.onCancel();
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("open share dialog fail, result=");
                sb3.append(string);
                BdpLogger.i("BdpShareServiceImpl", StringBuilderCache.release(sb3));
                BdpShareCallback bdpShareCallback4 = this.LIZ.a;
                if (bdpShareCallback4 == null) {
                    return;
                }
                bdpShareCallback4.onFail(string, null);
            }
        });
        VideoShareHelper.LJ(activity, intent);
    }

    @Override // com.byted.mgl.merge.service.api.share.BdpShareService
    public final void openShareDialog(Activity activity, BdpShareBaseInfo bdpShareBaseInfo, String[] strArr, final BdpShareDialogCallback bdpShareDialogCallback, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IMiniGameRouterDepend routerDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getRouterDepend();
        if (routerDepend != null) {
            routerDepend.openShareDialog(activity, strArr, new OnMicroShareEventListener() { // from class: X.0x1W
                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final /* synthetic */ void onDialogClick(String str, String str2) {
                    OnMicroShareEventListener.CC.$default$onDialogClick(this, str, str2);
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final /* synthetic */ void onDialogHide(String str) {
                    OnMicroShareEventListener.CC.$default$onDialogHide(this, str);
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final /* synthetic */ void onDialogShow(String str) {
                    OnMicroShareEventListener.CC.$default$onDialogShow(this, str);
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final void onFail(String str) {
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final void onFail(String str, List<Object> list) {
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final void onCancel(String str) {
                    BdpShareDialogCallback bdpShareDialogCallback2 = bdpShareDialogCallback;
                    if (bdpShareDialogCallback2 != null) {
                        bdpShareDialogCallback2.onCancel();
                    }
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final void onSuccess(String str) {
                    BdpShareDialogCallback bdpShareDialogCallback2 = bdpShareDialogCallback;
                    if (bdpShareDialogCallback2 != null) {
                        bdpShareDialogCallback2.onSuccess(str);
                    }
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final void onItemClick(String str, boolean z2) {
                    BdpShareDialogCallback bdpShareDialogCallback2 = bdpShareDialogCallback;
                    if (bdpShareDialogCallback2 != null) {
                        bdpShareDialogCallback2.onItemClick(str, z2);
                    }
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final void onSuccess(String str, List<Object> list) {
                    BdpShareDialogCallback bdpShareDialogCallback2 = bdpShareDialogCallback;
                    if (bdpShareDialogCallback2 != null) {
                        bdpShareDialogCallback2.onSuccess(str);
                    }
                }
            });
        }
    }

    public final void LIZIZ(int i, final BdpShareBaseInfo bdpShareBaseInfo, final C1805760wyx c1805760wyx, final Activity activity, final BdpShareCallback bdpShareCallback, String str) {
        String strRelease;
        int i2;
        if ((TextUtils.isEmpty(str) && i == 0) || !TextUtils.isEmpty(str)) {
            HashMap map = new HashMap();
            String[] strArr = {"大家都在玩", "本周热门游戏", "点击立即玩", "人在线中"};
            IntRange indices = ArraysKt___ArraysKt.getIndices(strArr);
            Random.Default r7 = Random.Default;
            int iRandom = RangesKt___RangesKt.random(indices, r7);
            if (iRandom == 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(RangesKt___RangesKt.random(new IntRange(LivePhotoEditExperiments.DEFAULT, 3000), r7));
                sb.append(strArr[3]);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = strArr[iRandom];
            }
            if (i != 1) {
                if (i != 2) {
                    map.put("card_id", "0");
                    map.put("middle_text", bdpShareBaseInfo.desc);
                    if (!TextUtils.isEmpty(bdpShareBaseInfo.title)) {
                        map.put("top_text", bdpShareBaseInfo.title);
                    } else {
                        map.put("top_text", bdpShareBaseInfo.shareAppInfo.appName);
                    }
                    map.put("img", bdpShareBaseInfo.imageUrl);
                    map.put("schema", bdpShareBaseInfo.shareAppInfo.schema);
                    map.put("pre_schema", bdpShareBaseInfo.shareAppInfo.schema);
                } else {
                    map.put("card_id", "2");
                    map.put("middle_text", strRelease);
                    map.put(MiPushMessage.KEY_CONTENT, "小游戏");
                    map.put("top_text", bdpShareBaseInfo.shareAppInfo.appName);
                    map.put("img", bdpShareBaseInfo.shareAppInfo.appIcon);
                    map.put("content_top_text", bdpShareBaseInfo.desc);
                    map.put("content_bottom_text", strRelease);
                    map.put("bottom_img", str);
                    map.put(MiPushMessage.KEY_TITLE, bdpShareBaseInfo.title);
                    map.put("tap_schema", bdpShareBaseInfo.shareAppInfo.schema);
                    map.put("pre_schema", bdpShareBaseInfo.shareAppInfo.schema);
                }
            } else {
                map.put("card_id", ProfileManager.VERSION);
                map.put("bottom_text", bdpShareBaseInfo.desc);
                map.put(MiPushMessage.KEY_CONTENT, "小游戏");
                if (!TextUtils.isEmpty(bdpShareBaseInfo.title)) {
                    map.put("top_text", bdpShareBaseInfo.title);
                } else {
                    map.put("top_text", bdpShareBaseInfo.shareAppInfo.appName);
                }
                map.put("img", str);
                map.put("tap_schema", bdpShareBaseInfo.shareAppInfo.schema);
                map.put("pre_schema", bdpShareBaseInfo.shareAppInfo.schema);
            }
            map.put(MiPushMessage.KEY_DESC, bdpShareBaseInfo.desc);
            map.put("push_detail", bdpShareBaseInfo.desc);
            map.put("_param_for_special", "micro_game");
            map.put("mp_id", bdpShareBaseInfo.shareAppInfo.appId);
            map.put("mp_name", bdpShareBaseInfo.shareAppInfo.appName);
            map.put("launch_from", "chat");
            map.put("location", "share_chat");
            map.put(Scene.SCENE_SERVICE, "024001");
            if (i != 1) {
                if (i != 2) {
                    i2 = 11049;
                } else {
                    i2 = 11048;
                }
            } else {
                i2 = 11047;
            }
            ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).fetchBulletContent(110, i2, map, new BdpAwemeService.FetchBulletContentCallBack() { // from class: com.ss.android.ugc.aweme.minigame.merge.bdp.service.share.BdpShareServiceImpl$generateMsgContentAndDoShare$1
                @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.FetchBulletContentCallBack
                public final void onFailed() {
                    c1805760wyx.LIZ("success", null);
                    BdpPool.postMain(new ALambdaS154S0400000_35(this, activity, bdpShareBaseInfo, bdpShareCallback, 4));
                }

                @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.FetchBulletContentCallBack
                public final void onSuccess(int i3, Map<String, ?> map2) {
                    bdpShareBaseInfo.imMsgType = i3;
                    JSONObject jSONObject = new JSONObject(map2);
                    bdpShareBaseInfo.imMsgContent = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    c1805760wyx.LIZ("success", null);
                    BdpPool.postMain(new ALambdaS154S0400000_35(this, activity, bdpShareBaseInfo, bdpShareCallback, 5));
                }
            });
        }
    }
}
