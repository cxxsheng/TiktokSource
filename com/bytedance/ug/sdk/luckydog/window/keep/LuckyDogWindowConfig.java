package com.bytedance.ug.sdk.luckydog.window.keep;

import X.AnonymousClass1518;
import X.AnonymousClass1534;
import X.AnonymousClass1535;
import X.C1146870fqE;
import X.C151A;
import X.C151C;
import X.C151E;
import X.C153J;
import X.C153O;
import X.C153Q;
import X.C153T;
import X.C204924150l;
import X.C204928150p;
import X.C204984152t;
import X.C204985152u;
import X.C204988152x;
import X.C204989152y;
import X.C204990152z;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.bridge.annotation.BridgeContext;
import com.bytedance.sdk.bridge.annotation.BridgeMethod;
import com.bytedance.sdk.bridge.annotation.BridgeParam;
import com.bytedance.sdk.bridge.js.JsBridgeManager;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.bytedance.ug.sdk.luckydog.api.ab.ABServiceManager;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogDialogConfig;
import com.bytedance.ug.sdk.luckydog.api.jsb.bridge.LuckyDogBridgeUtilsKt;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.DependManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalStorage;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogSettingsManager;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogSettingsService;
import com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig;
import com.bytedance.ug.sdk.luckydog.api.task.LuckyDogTaskManager;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogEventHelper;
import com.bytedance.ug.sdk.luckydog.api.util.ToastUtil;
import com.bytedance.ug.sdk.luckydog.api.window.ColdPopupModel;
import com.bytedance.ug.sdk.luckydog.api.window.DialogProperty;
import com.bytedance.ug.sdk.luckydog.api.window.IDialogRequest;
import com.bytedance.ug.sdk.luckydog.api.window.LuckyDialogConstants;
import com.bytedance.ug.sdk.luckydog.api.window.PopupModel;
import com.bytedance.ug.sdk.luckydog.api.window.WindowData;
import com.bytedance.ug.sdk.luckydog.base.manager.LuckyDogSDKConfigManager;
import com.bytedance.ug.sdk.luckydog.base.window.CancelDataModel;
import com.bytedance.ug.sdk.luckydog.base.window.ILuckyDogWindowConfig;
import com.bytedance.ug.sdk.luckydog.window.dialog.LuckyDogFlexibleDialog;
import com.bytedance.ug.sdk.luckydog.window.dialog.LuckyDogLowUpdateDialog;
import com.bytedance.ug.sdk.luckydog.window.notification.LuckyDogNotificationManager;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class LuckyDogWindowConfig implements ILuckyDogWindowConfig {
    @Override // com.bytedance.ug.sdk.luckydog.base.window.ILuckyDogWindowConfig
    public void checkShowFlexibleDialog() {
        C151E.LIZIZ();
    }

    @Override // com.bytedance.ug.sdk.luckydog.base.window.ILuckyDogWindowConfig
    public void tryShowNotification() {
        LuckyDogLogger.i("LuckyDogWindowConfig", "tryShowNotification is called");
        C204990152z.LIZJ();
    }

    private C153J getLowUpdateModel() {
        ILuckyDogCommonSettingsService iLuckyDogCommonSettingsService = (ILuckyDogCommonSettingsService) ABServiceManager.get(ILuckyDogSettingsService.class);
        if (iLuckyDogCommonSettingsService != null) {
            return (C153J) iLuckyDogCommonSettingsService.getSettingsByKey(ILuckyDogCommonSettingsService.Channel.STATIC, "data.common_info.low_update", C153J.class);
        }
        return null;
    }

    @Override // com.bytedance.ug.sdk.luckydog.base.window.ILuckyDogWindowConfig
    public void checkShowColdPopup() {
        Set<Long> set = C151E.LIZ;
        LuckyDogLogger.i("LuckyDogDialogManager", "checkShowColdPopup is called");
        LuckyDogSDKConfigManager luckyDogSDKConfigManager = C1146870fqE.LIZ;
        Runnable runnable = new Runnable() { // from class: X.1519
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String coldPopupSet;
                LuckyDogLocalSettings localSettings = LuckyDogSettingsManager.getLocalSettings();
                if (localSettings != null && (coldPopupSet = localSettings.getColdPopupSet()) != null) {
                    try {
                        ColdPopupModel coldPopupModel = (ColdPopupModel) new Gson().fromJson(coldPopupSet, ColdPopupModel.class);
                        if (coldPopupModel != null) {
                            C151E.LIZLLL(coldPopupModel);
                            LuckyDogLocalSettings localSettings2 = LuckyDogSettingsManager.getLocalSettings();
                            if (localSettings2 != null) {
                                localSettings2.setColdPopupSet(null);
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.wi.man.WindowLocalStorage", "getColdPopup", "java/lang/Throwable", ProfileManager.VERSION);
                        LuckyDogLogger.i("WindowLocalStorage", "getColdPopup meet throwable, " + th);
                    }
                }
            }
        };
        luckyDogSDKConfigManager.getClass();
        LuckyDogSDKConfigManager.LIZ(runnable);
    }

    @Override // com.bytedance.ug.sdk.luckydog.base.window.ILuckyDogWindowConfig
    public void checkShowNotification() {
        LuckyDogLogger.i("LuckyDogWindowConfig", "checkShowNotification is called");
        TransmitHandler transmitHandler = LuckyDogNotificationManager.LIZ;
        LuckyDogSDKConfigManager luckyDogSDKConfigManager = C1146870fqE.LIZ;
        C151A c151a = new C151A();
        luckyDogSDKConfigManager.getClass();
        LuckyDogSDKConfigManager.LIZ(c151a);
    }

    public LuckyDogWindowConfig() {
        try {
            String name = getClass().getClassLoader().getClass().getName();
            String name2 = ILuckyDogWindowConfig.class.getClassLoader().getClass().getName();
            LuckyDogLogger.i("LuckyDogWindowConfig", "implClassLoaderName: ".concat(name));
            LuckyDogLogger.i("LuckyDogWindowConfig", "apiClassLoaderName: ".concat(name2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.wi.keep.LuckyDogWindowConfig", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("LuckyDogWindowConfig", th.getLocalizedMessage(), th);
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.base.window.ILuckyDogWindowConfig
    public boolean showLowUpdateDialog() throws JSONException {
        C1146870fqE.LIZ.getClass();
        if (LuckyDogSDKConfigManager.LIZIZ() == null) {
            LuckyDogLogger.i("LuckyDogWindowConfig", "showLowUpdateDialog(), context is null");
            return false;
        }
        C153J lowUpdateModel = getLowUpdateModel();
        if (lowUpdateModel == null) {
            return false;
        }
        int updateVersionCode = LuckyDogApiConfigManager.INSTANCE.getUpdateVersionCode();
        int iLIZJ = lowUpdateModel.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showLowUpdateDialog(), minSupportVersion = ");
        sb.append(iLIZJ);
        sb.append(", updateVersionCode = ");
        sb.append(updateVersionCode);
        LuckyDogLogger.i("LuckyDogWindowConfig", StringBuilderCache.release(sb));
        if (updateVersionCode == 0 || updateVersionCode >= iLIZJ) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("popup_id", -1L);
        bundle.putString(MiPushMessage.KEY_TITLE, lowUpdateModel.LIZLLL());
        bundle.putString("sub_title", lowUpdateModel.LIZIZ());
        bundle.putString("button_text", lowUpdateModel.LIZ());
        bundle.putBoolean("forbid_landscape", true);
        bundle.putString("key_priority", DialogProperty.Priority.Default.name());
        bundle.putString("enter_from", "low_version");
        bundle.putLong("enter_time", System.currentTimeMillis());
        String type = LuckyDialogConstants.PopupType.LOW_POPS.getType();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("showLowUpdateDialog(), minSupportVersion = ");
        sb2.append(iLIZJ);
        sb2.append(", updateVersionCode = ");
        sb2.append(updateVersionCode);
        C151E.LJFF(-1L, type, "low_update_version", StringBuilderCache.release(sb2), true);
        LuckyDogEventHelper.sendPopupReceiveEvent(-1L, lowUpdateModel.LIZLLL(), "low_update_dialog", "low_version", 0);
        if (C204989152y.LIZ(-1L)) {
            C204989152y.LJIIJ(-1L);
        }
        C204989152y.LIZJ(LuckyDogLowUpdateDialog.class, bundle);
        return true;
    }

    @Override // com.bytedance.ug.sdk.luckydog.base.window.ILuckyDogWindowConfig
    public void showPopupDialog(PopupModel popupModel) {
        C151E.LJII(popupModel);
    }

    @Override // com.bytedance.ug.sdk.luckydog.base.window.ILuckyDogWindowConfig
    public void dialogEnqueueShow(PopupModel popupModel) {
        if (popupModel == null) {
            LuckyDogLogger.i("LuckyDogWindowConfig", "dialogEnqueueShow(), popupModel is null");
        } else {
            C204985152u.LIZJ(popupModel);
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.base.window.ILuckyDogWindowConfig
    public void tryShowDialog(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryShowDialog is called, isDelayShow = ");
        sb.append(z);
        LuckyDogLogger.i("LuckyDogWindowConfig", StringBuilderCache.release(sb));
        if (z) {
            C204989152y.LJII.postDelayed(new C153Q(), 1000L);
        } else {
            C204989152y.LJIILJJIL();
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.base.window.ILuckyDogWindowConfig
    public void handleFeedback(JSONObject jSONObject) {
        synchronized (C204984152t.LIZ) {
            if (jSONObject != null) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("feedback_schema");
                if (jSONObjectOptJSONObject != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handleFeedbackData data = ");
                    sb.append(jSONObjectOptJSONObject);
                    LuckyDogLogger.i("FeedbackUtils", StringBuilderCache.release(sb));
                    int iOptInt = jSONObjectOptJSONObject.optInt("feedback_type", 0);
                    if (iOptInt != 1) {
                        if (iOptInt != 2) {
                            if (iOptInt != 3) {
                                if (iOptInt != 4) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("not use feedback feedbackType = ");
                                    sb2.append(iOptInt);
                                    LuckyDogLogger.e("FeedbackUtils", StringBuilderCache.release(sb2));
                                    return;
                                }
                                C204984152t.LJI(jSONObjectOptJSONObject);
                            } else {
                                C204984152t.LJFF(jSONObjectOptJSONObject);
                            }
                        } else {
                            C204984152t.LIZLLL(jSONObjectOptJSONObject);
                        }
                    } else {
                        C204984152t.LJ(jSONObjectOptJSONObject);
                    }
                }
            }
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.base.window.ILuckyDogWindowConfig
    public void handleFeedbackInDebug(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        Object objCreateFailure;
        Activity activityLIZJ;
        C204984152t c204984152t = C204984152t.LIZ;
        if (!LuckyDogApiConfigManager.INSTANCE.isDebug()) {
            LuckyDogLogger.i("FeedbackUtils", "only work in debug mode");
            return;
        }
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("feedback_schema")) == null) {
            return;
        }
        LuckyDogLogger.i("FeedbackUtils", "handleFeedbackData data = " + jSONObjectOptJSONObject);
        int iOptInt = jSONObjectOptJSONObject.optInt("feedback_type", 0);
        if (iOptInt != 4) {
            LuckyDogLogger.e("FeedbackUtils", "not use feedback in debug mode, feedbackType = " + iOptInt);
            return;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("feedback_sidebar");
        if (jSONObjectOptJSONObject2 == null) {
            return;
        }
        try {
            objCreateFailure = (C204928150p) new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2), C204928150p.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.wi.fee2.FeedbackUtils", "handleFeedbackDataInDebug", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C204928150p c204928150p = (C204928150p) objCreateFailure;
        if (c204928150p == null || (activityLIZJ = AnonymousClass1534.LIZJ()) == null) {
            return;
        }
        C204924150l.c.getClass();
        C204924150l.LIZJ(activityLIZJ, c204928150p);
    }

    @Override // com.bytedance.ug.sdk.luckydog.base.window.ILuckyDogWindowConfig
    public IDialogRequest createDialogRequest(PopupModel popupModel) {
        String amount;
        Bundle bundle = new Bundle();
        bundle.putString("key_lynx_schema", popupModel.getLynxSchema());
        bundle.putLong("popup_id", popupModel.getPopupId());
        bundle.putInt("popup_type", popupModel.getPopupType());
        bundle.putString(MiPushMessage.KEY_TITLE, popupModel.getTitle());
        bundle.putString("sub_title", popupModel.getSubTitle());
        bundle.putString("button_text", popupModel.getButton());
        bundle.putStringArrayList("button_bg_color", popupModel.getButtonBgColor());
        bundle.putString("button_bg_url", popupModel.getButtonBgUrl());
        bundle.putString("bg_color", popupModel.getBgColor());
        bundle.putString("close_color", popupModel.getCloseColor());
        bundle.putBoolean("hide_close", popupModel.isHideCloseBtn());
        bundle.putString("callback_url", popupModel.getCallbackUrl());
        String unit = "";
        if (popupModel.getReward() == null) {
            amount = "";
        } else {
            amount = popupModel.getReward().getAmount();
        }
        bundle.putString("reward_amount", amount);
        if (popupModel.getReward() != null) {
            unit = popupModel.getReward().getUnit();
        }
        bundle.putString("reward_unit", unit);
        bundle.putString("pic_url", popupModel.getPicUrl());
        bundle.putString("schema", popupModel.getSchema());
        bundle.putBoolean("forbid_landscape", popupModel.isForbidLandscape());
        int i = 2;
        if (popupModel.getPosition() != 2) {
            i = 0;
        }
        bundle.putInt("key_scene", i);
        bundle.putStringArrayList("key_position_url", popupModel.getPosUrl());
        bundle.putInt("position", popupModel.getPosition());
        bundle.putStringArrayList("block_list", popupModel.getBlockList());
        bundle.putStringArrayList("allow_list", popupModel.getAllowList());
        if (popupModel.getTsExpireMs() > 0) {
            bundle.putLong("key_expire_time_ms", popupModel.getTsExpireMs());
        }
        bundle.putString("key_priority", DialogProperty.getPriorityNameByValue(popupModel.getPriority()));
        bundle.putString(MiPushMessage.KEY_EXTRA, popupModel.getExtra());
        bundle.putString("popup_key", popupModel.getPopupKey());
        bundle.putString(Scene.SCENE_SERVICE, popupModel.getScene());
        bundle.putBoolean("not_show_once", popupModel.notShowOnce());
        bundle.putBoolean("tiny_enqueue", popupModel.getTinyEnqueue());
        bundle.putBoolean("is_tiny", popupModel.getIsTiny());
        bundle.putString("enter_from", popupModel.getEnterFrom());
        if (C204989152y.LIZ(popupModel.getPopupId())) {
            C204989152y.LJIIJ(popupModel.getPopupId());
        }
        return new C204988152x(LuckyDogFlexibleDialog.class, bundle);
    }

    @Override // com.bytedance.ug.sdk.luckydog.base.window.ILuckyDogWindowConfig
    public void onShowData(WindowData windowData) {
        JSONArray jSONArrayOptJSONArray;
        int i;
        int i2;
        LuckyDogLogger.i("LuckyDogWindowConfig", "onShowData is called");
        if (windowData == null) {
            LuckyDogLogger.e("WindowDataManager", "data == null");
            return;
        }
        if (windowData.data == null) {
            LuckyDogLogger.e("WindowDataManager", "data.data == null");
            return;
        }
        LuckyDogLogger.i("WindowDataManager", "onShowData() called;");
        String str = new String(windowData.data);
        try {
            JSONObject jSONObject = new JSONObject(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onShowData, data = ");
            sb.append(str);
            LuckyDogLogger.i("WindowDataManager", StringBuilderCache.release(sb));
            long jOptLong = jSONObject.optLong("msg_id", 0L);
            int iOptInt = jSONObject.optInt("msg_type");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onShowData() msgType = ");
            sb2.append(iOptInt);
            LuckyDogLogger.i("WindowDataManager", StringBuilderCache.release(sb2));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                return;
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
            if (iOptInt != 1) {
                try {
                    if (iOptInt == 2) {
                        if (C153T.LIZ == jOptLong) {
                            return;
                        }
                        C153T.LIZ = jOptLong;
                        String strOptString = jSONObjectOptJSONObject.optString("text", "");
                        String strOptString2 = jSONObjectOptJSONObject.optString("toast_key", "");
                        AnonymousClass1535.LJIIIIZZ(strOptString, strOptString2);
                        AnonymousClass1535.LJIIIZ(strOptString, strOptString2);
                        C153O c153o = (C153O) GsonProtectorUtils.fromJson(new Gson(), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C153O.class);
                        if (c153o == null) {
                            return;
                        }
                        if (c153o.LIZIZ() == 1) {
                            i = R.drawable.__res_0x7f084495;
                        } else if (c153o.LIZIZ() == 2) {
                            i = R.drawable.__res_0x7f084494;
                        } else if (c153o.LIZIZ() == 4) {
                            i = R.drawable.__res_0x7f084496;
                        } else {
                            i = 0;
                        }
                        C1146870fqE.LIZ.getClass();
                        Context contextLIZIZ = LuckyDogSDKConfigManager.LIZIZ();
                        String strLIZJ = c153o.LIZJ();
                        if (c153o.LIZ() < 3) {
                            i2 = 0;
                        } else {
                            i2 = 1;
                        }
                        ToastUtil.showSymbolToast(contextLIZIZ, strLIZJ, i, i2);
                        return;
                    }
                    if (iOptInt == 3) {
                        long jOptLong2 = jSONObjectOptJSONObject.optLong("popup_id");
                        LuckyDogEventHelper.sendPopupReceiveEvent(jOptLong2, jSONObjectOptJSONObject.optString(MiPushMessage.KEY_TITLE), jSONObjectOptJSONObject.optString("popup_key"), "Push", 0);
                        if (jOptLong2 <= 0) {
                            return;
                        }
                        LuckyDogLocalStorage.addPopup2Set(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        C151E.LIZIZ();
                        return;
                    }
                    if (iOptInt != 4) {
                        if (iOptInt == 5) {
                            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("cross_tokens");
                            if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) {
                                return;
                            }
                            for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                                LuckyDogTaskManager luckyDogTaskManager = LuckyDogTaskManager.INSTANCE;
                                String string = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray2, i3);
                                luckyDogTaskManager.getClass();
                                ILuckyDogTaskConfig luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl();
                                if (luckyDogTaskImpl != null) {
                                    luckyDogTaskImpl.createTimerTask("silent", string);
                                }
                            }
                            return;
                        }
                        if (iOptInt != 99 || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("cancel_popup_ids")) == null || jSONArrayOptJSONArray.length() <= 0) {
                            return;
                        }
                        for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                            long j = JSONArrayProtectorUtils.getLong(jSONArrayOptJSONArray, i4);
                            Set<Long> set = C151E.LIZ;
                            LuckyDogSDKConfigManager luckyDogSDKConfigManager = C1146870fqE.LIZ;
                            C151C c151c = new C151C(j);
                            luckyDogSDKConfigManager.getClass();
                            LuckyDogSDKConfigManager.LIZ(c151c);
                        }
                        return;
                    }
                    EventCenter.enqueueEvent(new Event("luckydogOnByteSyncUpdate", System.currentTimeMillis(), new DefaultXReadableMapImpl(jSONObjectOptJSONObject)));
                    try {
                        LuckyDogLogger.i("luckydogOnByteSyncUpdate", str);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("msg_type", 4);
                        jSONObject2.put(MiPushMessage.KEY_TOPIC, jSONObjectOptJSONObject.optString(MiPushMessage.KEY_TOPIC, ""));
                        LuckyDogAppLog.onAppLogEvent("luckydog_bytesync_push_receive", jSONObject2);
                        return;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.wi.man.WindowDataManager", "onShowData", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        return;
                    }
                } catch (JSONException e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.man.WindowDataManager", "onShowData", "org/json/JSONException", ProfileManager.VERSION);
                    LuckyDogLogger.e("WindowDataManager", e.getLocalizedMessage(), e);
                    return;
                }
            }
            AnonymousClass1535.LIZLLL(jSONObjectOptJSONObject.optLong("letter_id"), jSONObjectOptJSONObject.optString(MiPushMessage.KEY_TITLE), jSONObjectOptJSONObject.optString("push_key", ""));
            AnonymousClass1518.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            TransmitHandler transmitHandler = LuckyDogNotificationManager.LIZ;
            LuckyDogSDKConfigManager luckyDogSDKConfigManager2 = C1146870fqE.LIZ;
            C151A c151a = new C151A();
            luckyDogSDKConfigManager2.getClass();
            LuckyDogSDKConfigManager.LIZ(c151a);
        } catch (JSONException e2) {
            e = e2;
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.base.window.ILuckyDogWindowConfig
    public void registerBridgeV3(WebView webView, Lifecycle lifecycle) {
        if (webView == null) {
            return;
        }
        JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(new Object() { // from class: X.1539
            @BridgeMethod("luckycatDialogQueueIsEmpty")
            public void dialogQueueIsEmpty(@BridgeContext IBridgeContext iBridgeContext) throws JSONException {
                boolean z;
                ILuckyDogDialogConfig iLuckyDogDialogConfig;
                if (iBridgeContext == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    if (C204989152y.LJI.isEmpty() && ((iLuckyDogDialogConfig = C1146870fqE.LIZ.LIZ) == null || iLuckyDogDialogConfig.isDialogQueueEmpty())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    jSONObject.put("is_empty", z);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.con.br.LuckyDogDialogQueueIsEmptyModule", "dialogQueueIsEmpty", "org/json/JSONException", ProfileManager.VERSION);
                    LuckyDogLogger.e("LuckyDogDialogQueueIsEmptyModule", e.getLocalizedMessage(), e);
                }
                iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(1, jSONObject, "success"));
            }
        }, webView);
        JsBridgeManager jsBridgeManager = JsBridgeManager.INSTANCE;
        jsBridgeManager.registerJsBridgeWithWebView(new Object() { // from class: X.1532
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @BridgeMethod("luckycatDialogAction")
            public void showH5DialogAction(@BridgeParam(defaultString = "", value = "type") String str, @BridgeParam(defaultString = "", value = "key") String str2, @BridgeParam(defaultString = "", value = "priority") String str3, @BridgeContext IBridgeContext iBridgeContext) throws JSONException {
                String string;
                if (iBridgeContext == null) {
                    return;
                }
                if ("check".equals(str)) {
                    Iterator<C204988152x> it = C204989152y.LJI.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            C204988152x next = it.next();
                            if (next.LIZJ.getBoolean("key_is_h5_request", false)) {
                                string = next.LIZJ.getString("key_h5_dialog_key", "");
                                break;
                            }
                        } else {
                            string = "";
                            break;
                        }
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("key", string);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.con.br.LuckyDogShowH5DialogActionModule", "showH5DialogAction", "org/json/JSONException", ProfileManager.VERSION);
                        LuckyDogLogger.e("LuckyDogShowH5DialogActionModule", e.getLocalizedMessage(), e);
                    }
                    iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(1, jSONObject));
                    LuckyDogLogger.i("LuckyDogShowH5DialogActionModule", "type= check, h5DialogKey= " + string);
                    return;
                }
                if (C153A.c == null) {
                    synchronized (C153A.class) {
                        if (C153A.c == null) {
                            C153A.c = new C153A();
                        }
                    }
                }
                C153A c153a = C153A.c;
                c153a.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("type: ");
                sb.append(str);
                sb.append(", priority: ");
                sb.append(str3);
                sb.append(", key: ");
                sb.append(str2);
                LuckyDogLogger.i("H5DialogRequestManager", StringBuilderCache.release(sb));
                str.getClass();
                switch (str.hashCode()) {
                    case -1274442605:
                        if (str.equals("finish")) {
                            C204989152y.LJIIJJI();
                            c153a.LIZ();
                            break;
                        }
                        break;
                    case 3529469:
                        if (str.equals("show")) {
                            C204989152y.LJIIJJI();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("enqueueH5Dialog, before enqueue QUEUE.size: ");
                            sb2.append(C204989152y.LJI.size());
                            sb2.append(", priority: ");
                            sb2.append(str3);
                            LuckyDogLogger.i("DialogActivityManager", StringBuilderCache.release(sb2));
                            Bundle bundle = new Bundle();
                            bundle.putBoolean("key_is_h5_request", true);
                            bundle.putString("key_h5_dialog_key", str2);
                            bundle.putInt("key_scene", 0);
                            bundle.putString("key_priority", str3);
                            C204989152y.LJ(AbstractActivityC205003153m.class, bundle);
                            break;
                        }
                        break;
                    case 1092462456:
                        if (str.equals("renewal") && !TextUtils.isEmpty(c153a.b) && c153a.b.equals(str2)) {
                            if (TextUtils.isEmpty(C204989152y.LJFF)) {
                                C204989152y.LJFF = "h5";
                            }
                            QmiHandler.removeMessages2(c153a.a, 1000);
                            c153a.a.sendEmptyMessageDelayed(1000, 15000L);
                            break;
                        }
                        break;
                }
                iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(1, null, "success"));
            }
        }, webView);
        jsBridgeManager.registerJsEvent("luckycatCanShowDialog", "protected");
    }

    @Override // com.bytedance.ug.sdk.luckydog.base.window.ILuckyDogWindowConfig
    public void onProcessPopupDialog(final ColdPopupModel coldPopupModel, final PopupModel popupModel, final CancelDataModel cancelDataModel, final String str) {
        LuckyDogLogger.i("LuckyDogWindowConfig", "onProcessPopupDialog is called");
        Set<Long> set = C151E.LIZ;
        LuckyDogLogger.i("LuckyDogDialogManager", "onProcessPopupDialog is called");
        LuckyDogSDKConfigManager luckyDogSDKConfigManager = C1146870fqE.LIZ;
        Runnable runnable = new Runnable() { // from class: X.151G
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                long popupId;
                boolean z;
                if (!TextUtils.equals(str, "personal_settings_cancel")) {
                    C151E.LIZLLL(coldPopupModel);
                }
                PopupModel popupModel2 = popupModel;
                String str2 = str;
                Set<Long> set2 = C151E.LIZ;
                LuckyDogLogger.i("LuckyDogDialogManager", "onShowPopup is called");
                if (popupModel2 == null) {
                    popupId = -11;
                } else {
                    popupId = popupModel2.getPopupId();
                }
                if (popupModel2 != null) {
                    z = true;
                } else {
                    z = false;
                }
                C151E.LJFF(popupId, "", "onShowPopup popup receive", "popup receive", z);
                if (popupModel2 != null && popupModel2.getPopupId() > 0) {
                    LuckyDogLocalStorage.addPopup2Set(GsonProtectorUtils.toJson(new Gson(), popupModel2));
                    if (!"polling_settings".equals(str2)) {
                        LuckyDogEventHelper.sendPopupReceiveEvent(popupModel2.getPopupId(), popupModel2.getTitle(), popupModel2.getPopupKey(), str2, popupModel2.getIsForce());
                    }
                    popupModel2.setEnterFrom(str2);
                    C151E.LJFF(popupModel2.getPopupId(), LuckyDialogConstants.PopupType.DYNAMIC_POP.getType(), "onShowPopup is called", "onShowPopup is called", true);
                    C151E.LIZIZ();
                }
                C151E.LIZJ(cancelDataModel);
            }
        };
        luckyDogSDKConfigManager.getClass();
        LuckyDogSDKConfigManager.LIZ(runnable);
    }
}
