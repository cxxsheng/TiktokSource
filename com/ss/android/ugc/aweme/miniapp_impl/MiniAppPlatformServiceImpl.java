package com.ss.android.ugc.aweme.miniapp_impl;

import X.C0XYW;
import X.C1030040cnn;
import X.C16X7;
import X.C16YH;
import X.C21030085p;
import X.C2329491G0i;
import X.C2329521G0l;
import X.C965830b8E;
import Y.ACallableS427S0100000_40;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSyncData;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSyncService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.interfaze.ISyncClient;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.miniapp_api.listener.AddMicroAppAnchorCallback;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppPlatformService;
import com.ss.android.ugc.aweme.miniapp_api.settings.MiniAppStickyEventSettings;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class MiniAppPlatformServiceImpl implements IMiniAppPlatformService {
    public static volatile MiniAppPlatformServiceImpl LIZ;

    public static MiniAppPlatformServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (MiniAppPlatformServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MiniAppPlatformServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppPlatformService
    public final Class<?> getSideBarEntranceClazz() {
        return C0XYW.class;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppPlatformService
    public final Object getMiniAppCardEntryService() {
        return new C2329491G0i();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppPlatformService
    public final Object getOfficialMiniAppCardEntryService() {
        return new C2329521G0l();
    }

    public static IMiniAppPlatformService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMiniAppPlatformService.class, false);
        if (serviceFromMap != null) {
            return (IMiniAppPlatformService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppPlatformService
    public final Map<String, String> getByteSyncCommonParams() {
        return ((BdpHostSyncService) BdpManager.getInst().getService(BdpHostSyncService.class)).getCommonParams();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppPlatformService
    public final void reportMiniAppHomepageSideBar(JsonObject requestBody) {
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        Task.callInBackground(new ACallableS427S0100000_40(requestBody, 13)).continueWith((Continuation) d.a, Task.UI_THREAD_EXECUTOR);
    }

    /* loaded from: classes45.dex */
    public static final class d<TTaskResult, TContinuationResult> implements Continuation {
        public static final d<TTaskResult, TContinuationResult> a = new d<>();

        @Override // bolts.Continuation
        public final Object then(Task task) {
            Integer numValueOf;
            String str;
            BaseResponse baseResponse;
            BaseResponse baseResponse2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportMiniAppHomepageSideBar: code = ");
            if (task != null && (baseResponse2 = (BaseResponse) task.getResult()) != null) {
                numValueOf = Integer.valueOf(baseResponse2.status_code);
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(",msg = ");
            if (task != null && (baseResponse = (BaseResponse) task.getResult()) != null) {
                str = baseResponse.message;
            } else {
                str = null;
            }
            sb.append(str);
            ALog.e("MiniAppPlatformService", StringBuilderCache.release(sb));
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppPlatformService
    public final void handleByteSyncData(ISyncClient.Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.data == null) {
            return;
        }
        BdpHostSyncService bdpHostSyncService = (BdpHostSyncService) BdpManager.getInst().getService(BdpHostSyncService.class);
        String str = data.LIZ;
        String str2 = data.LIZIZ;
        String str3 = data.LJFF;
        byte[] data2 = data.data;
        Intrinsics.checkNotNullExpressionValue(data2, "data");
        bdpHostSyncService.handleByteSyncData(new BdpHostSyncData(str, str2, str3, data2, data.LIZLLL, data.LIZJ));
    }

    /* loaded from: classes30.dex */
    public static final class a<TTaskResult, TContinuationResult> implements Continuation {
        public final /* synthetic */ AddMicroAppAnchorCallback a;
        public final /* synthetic */ MicroAppModel b;
        public final /* synthetic */ MiniAppPlatformServiceImpl c;

        public a(AddMicroAppAnchorCallback addMicroAppAnchorCallback, MicroAppModel microAppModel, MiniAppPlatformServiceImpl miniAppPlatformServiceImpl) {
            this.a = addMicroAppAnchorCallback;
            this.b = microAppModel;
            this.c = miniAppPlatformServiceImpl;
        }

        @Override // bolts.Continuation
        public final TContinuationResult then(Task<C21030085p> task) throws JSONException {
            JsonObject jsonObjectLIZIZ;
            JsonElement jsonElement;
            String asString;
            String strLIZJ;
            String strLIZ;
            Intrinsics.checkNotNull(task);
            C21030085p result = task.getResult();
            if (result != null) {
                String str = "";
                if (result.LIZIZ() == 0) {
                    MicroAppModel microAppModel = this.b;
                    C965830b8E c965830b8ELIZ = result.LIZ();
                    if (c965830b8ELIZ == null || (strLIZJ = c965830b8ELIZ.LIZJ()) == null) {
                        strLIZJ = "";
                    }
                    microAppModel.setAppTitle(strLIZJ);
                    MicroAppModel microAppModel2 = this.b;
                    C965830b8E c965830b8ELIZ2 = result.LIZ();
                    if (c965830b8ELIZ2 != null && (strLIZ = c965830b8ELIZ2.LIZ()) != null) {
                        str = strLIZ;
                    }
                    microAppModel2.setDescription(str);
                    this.c.addMicroAppAnchorDirectly(this.b, this.a);
                } else if (result.LIZIZ() == 12014) {
                    AddMicroAppAnchorCallback addMicroAppAnchorCallback = this.a;
                    AddMicroAppAnchorCallback.ErrorNo errorNo = AddMicroAppAnchorCallback.ErrorNo.USER_HAS_NO_PERMISSION;
                    JSONObject jSONObject = new JSONObject();
                    C965830b8E c965830b8ELIZ3 = result.LIZ();
                    if (c965830b8ELIZ3 != null && (jsonObjectLIZIZ = c965830b8ELIZ3.LIZIZ()) != null && (jsonElement = jsonObjectLIZIZ.get("unmount_reason")) != null && (asString = jsonElement.getAsString()) != null) {
                        str = asString;
                    }
                    jSONObject.put("unmount_reason", str);
                    addMicroAppAnchorCallback.onFail(errorNo, jSONObject);
                } else {
                    AddMicroAppAnchorCallback.DefaultImpls.onFail$default(this.a, null, null, 3, null);
                }
            } else {
                AddMicroAppAnchorCallback.DefaultImpls.onFail$default(this.a, null, null, 3, null);
            }
            return (TContinuationResult) Unit.INSTANCE;
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppPlatformService
    public final void addMicroAppAnchor(MicroAppModel anchorInfo, AddMicroAppAnchorCallback callback) {
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Task taskCallInBackground = Task.callInBackground(new ACallableS427S0100000_40(anchorInfo, 12));
        Intrinsics.checkNotNullExpressionValue(taskCallInBackground, "callInBackground(...)");
        Intrinsics.checkNotNullExpressionValue(taskCallInBackground.continueWith(new a(callback, anchorInfo, this), Task.UI_THREAD_EXECUTOR), "continueWith(...)");
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppPlatformService
    public final void addMicroAppAnchorDirectly(MicroAppModel anchorInfo, AddMicroAppAnchorCallback callback) {
        Object objCreateFailure;
        String strOptString;
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            objCreateFailure = new JSONObject(anchorInfo.getExtra());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.MiniAppPlatformServiceImpl", "addMicroAppAnchorDirectly", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String strOptString2 = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("entrance_source");
            strOptString2 = jSONObject.optString("mission_id");
        } else {
            strOptString = null;
        }
        int i = 1;
        if ((strOptString2 != null && strOptString2.length() != 0) || Intrinsics.areEqual(strOptString, "ma_taskbox")) {
            i = 5;
        }
        int type = AnchorBusinessType.MICRO_APP.getTYPE();
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), anchorInfo);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        AnchorTransData anchorTransData = new AnchorTransData("user_click", type, json, anchorInfo.getAnchorTitle(), "", Integer.valueOf(i), "", null, null);
        if (MiniAppStickyEventSettings.enableStickyEvent()) {
            EventBusWrapper.postSticky(new C1030040cnn(anchorTransData));
        } else {
            EventBusWrapper.post(new C16YH(anchorTransData));
        }
        EventBusWrapper.post(new C16X7());
        callback.onSuccess();
    }
}
