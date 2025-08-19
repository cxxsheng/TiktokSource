package com.ss.android.ugc.aweme.projectscreen_api.init.live;

import X.C1D7C;
import X.C1D7F;
import X.C395601Yx;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.business.IHostLiveByteCast;
import com.bytedance.android.livehostapi.business.IHostLiveByteCastForSaas;
import com.bytedance.android.livehostapi.business.IMiddlewareHostLiveByteCast;
import com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastPlayInfo;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastPlayState;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceImpl;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.iac.iacGen.api.CastApi;
import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.iac.iacGen.impl.CastImpl;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.ott.cast.entity.play.PlayInfo;
import com.bytedance.ott.cast.entity.play.PlayState;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceImpl;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController;
import com.bytedance.ott.sourceui.api.log.CastSourceUIApiAppLogEvent;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastCompatibleExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastInnerEnableExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastLegoShowIconExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastPortraitLiveStreamOpt;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastUiOptExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.LiveCastRefreshOptExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.LiveCastUseStreamDataOptExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.init.CastUIInitHelper;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class HostLiveByteCast implements IHostLiveByteCast {
    @Override // com.bytedance.android.livehostapi.business.IHostLiveByteCastForSaas
    public final /* synthetic */ boolean enable() {
        return IHostLiveByteCastForSaas.CC.$default$enable(this);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveByteCastForSaas
    public final /* synthetic */ View getLoadingAnimationView() {
        return IHostLiveByteCastForSaas.CC.$default$getLoadingAnimationView(this);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveByteCastForSaas
    public final /* synthetic */ void initCastSDK() {
        IHostLiveByteCastForSaas.CC.$default$initCastSDK(this);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveByteCastForSaas
    public final /* synthetic */ boolean isCastSDKInit() {
        return IHostLiveByteCastForSaas.CC.$default$isCastSDKInit(this);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveByteCastForSaas
    public final /* synthetic */ void startLoadingAnimation() {
        IHostLiveByteCastForSaas.CC.$default$startLoadingAnimation(this);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveByteCastForSaas
    public final /* synthetic */ void stopLoadingAnimation() {
        IHostLiveByteCastForSaas.CC.$default$stopLoadingAnimation(this);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveByteCast
    public String liveClarityStrategy() {
        return "{\"enable\":false,\"recommend_solution_title\":\"\",\"other_solution_title\":\"\",\"recommend_tag_text\":\"享4K\",\"resolution_limit\":8294400,\"clarity_tag_text\":\"鲜时光专享\"}";
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveByteCast
    public boolean canShowBtn() {
        return C1D7C.LIZIZ();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveByteCast
    public void clearCompatibleResolution() {
        CastSourceUIManager.INSTANCE.clearCompatibleResolution();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public void closeAllCastActivity() {
        CastSourceUIManager.INSTANCE.closeAllCastActivity();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public void closeSearchActivity() {
        CastSourceUIManager.INSTANCE.closeSearchActivity();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveByteCast
    public boolean enableCastPreSearch() {
        return C395601Yx.LIZ();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public void exitCasting() {
        ICastSourceUIController.DefaultImpls.exitCasting$default(CastSourceUIManager.INSTANCE, null, 1, null);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public JSONObject getCastUISettings() {
        return CastSourceUIManager.INSTANCE.getCastUISettings();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveByteCast
    public int getCurrentCastingSceneId() {
        return CastSourceUIManager.INSTANCE.getCurrentCastingSceneId();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveByteCast
    public long getCurrentPlayPosition() {
        return CastSourceUIManager.INSTANCE.getCurrentPlayPosition();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public String getScreencastSessionId() {
        return CastSourceUIApiAppLogEvent.INSTANCE.getScreencastSessionId();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public String getScreencastType() {
        return CastSourceUIApiAppLogEvent.INSTANCE.getScreencastType();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveByteCast, com.bytedance.android.livehostapi.business.IMiddlewareHostLiveByteCast
    public boolean hostEntryEnable() {
        return C1D7C.LIZIZ();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveByteCast, com.bytedance.android.livehostapi.business.IMiddlewareHostLiveByteCast
    public void initCastUI() {
        CastUIInitHelper.INSTANCE.initCastUI();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public boolean isCasting() {
        return CastSourceUIManager.INSTANCE.isCasting();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveByteCast
    public boolean isValid() {
        return CastLegoShowIconExperiment.getDistance();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public void liveGoRealTime() {
        CastSourceUIManager.INSTANCE.liveGoRealTime();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveByteCast
    public boolean performChangeLiveFlow() {
        return CastSourceUIManager.INSTANCE.performChangeLiveFlow();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public boolean performOpenFeedBack() {
        return CastSourceUIManager.INSTANCE.performOpenFeedBack();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public void preSearchDevice() {
        CastSourceUIManager.INSTANCE.preSearchDevice();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public void stopSearchDevice() {
        CastSourceUIManager.INSTANCE.stopPreSearchDevice();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public ILiveCastSourceUIDevice getCastingDevice() {
        ICastSourceUIDevice castingDevice = CastSourceUIManager.INSTANCE.getCastingDevice();
        if (castingDevice == null) {
            return null;
        }
        return LiveCastBusinessConvertUtil.LIZIZ(castingDevice);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public boolean isSearchDialogShowing() {
        return CastSourceUIManager.INSTANCE.isSearchDialogShowing().booleanValue();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveByteCast
    public boolean liveCastH265Disable() {
        return ((Boolean) LiveCastRefreshOptExperiment.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveByteCast
    public boolean liveCastUseStreamData() {
        return ((Boolean) LiveCastUseStreamDataOptExperiment.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveByteCast
    public int liveOnlySupportXsgForMatchRoom() {
        return ABManager.getInstance().getIntValue(true, "live_cast_only_support_xsg_match_room_client_android", 31744, 0);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveByteCast
    public boolean liveOnlySupportXsg() {
        if (ABManager.getInstance().getIntValue(true, "live_cast_only_support_xsg_client_android", 31744, 0) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveByteCast
    public boolean useNewPortraitUi() {
        if (((Boolean) CastPortraitLiveStreamOpt.LIZ.getValue()).booleanValue() && CastUiOptExperiment.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostLiveByteCast
    public boolean castEnabled() {
        CastApi castApiLIZ;
        if (!IMiddlewareHostLiveByteCast.CC.$default$castEnabled(this) || !CastLegoShowIconExperiment.getDistance()) {
            return false;
        }
        Intrinsics.checkNotNullParameter(IaC.INSTANCE, "<this>");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(CastApi.class, false);
        if (serviceFromMap != null) {
            castApiLIZ = (CastApi) serviceFromMap;
        } else {
            castApiLIZ = CastImpl.LIZ();
        }
        Intrinsics.checkNotNullExpressionValue(castApiLIZ, "getService(...)");
        castApiLIZ.getIntegration_control().getClass();
        if (!canShowBtn()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveByteCast
    public boolean enableCompatible() {
        Lazy lazy = CastCompatibleExperiment.LIZ;
        boolean zOptBoolean = false;
        try {
            zOptBoolean = new JSONObject((String) CastCompatibleExperiment.LIZ.getValue()).optBoolean("enable", false);
            return zOptBoolean;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro11.ex.CastCompatibleExperiment", "enableCompatible", "java/lang/Throwable", ProfileManager.VERSION);
            return zOptBoolean;
        }
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public ILiveCastSourceImpl getCastSourceImpl() {
        ICastSourceImpl castSourceImpl = CastSourceUIManager.INSTANCE.getCastSourceImpl();
        if (castSourceImpl == null) {
            return null;
        }
        return (ILiveCastSourceImpl) LiveCastBusinessConvertUtil.LIZ.LIZ(castSourceImpl, new ALambdaS879S0100000_48(castSourceImpl, 490), new ALambdaS932S0100000_48(castSourceImpl, 393));
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public LiveCastPlayInfo getCastingPlayInfo() {
        PlayInfo castingPlayInfo = CastSourceUIManager.INSTANCE.getCastingPlayInfo();
        if (castingPlayInfo == null) {
            return null;
        }
        return (LiveCastPlayInfo) LiveCastBusinessConvertUtil.LIZ.LIZ(castingPlayInfo, AFLambdaS346S0000000_48.get$arr$(531), new ALambdaS932S0100000_48(castingPlayInfo, 392));
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public LiveCastPlayState getPlayState() {
        PlayState playState = CastSourceUIManager.INSTANCE.getPlayState();
        Intrinsics.checkNotNullParameter(playState, "playState");
        switch (C1D7F.LIZ[playState.ordinal()]) {
            case 1:
                return LiveCastPlayState.UNKNOWN;
            case 2:
                return LiveCastPlayState.LOADING;
            case 3:
                return LiveCastPlayState.PLAYING;
            case 4:
                return LiveCastPlayState.PAUSED;
            case 5:
                return LiveCastPlayState.STOP;
            case 6:
                return LiveCastPlayState.COMPLETE;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveByteCast
    public Long getSearchTimeoutPeriodWifiXsg() {
        boolean z = true;
        String stringValue = ABManager.getInstance().getStringValue(true, "live_cast_xsg_search_timeout_client_android", 31744, "{\"showNotBDLink\":true,\"searchTimeoutWifiXsg\":0}");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        if (stringValue.length() != 0) {
            z = false;
        }
        if (!z) {
            try {
                JSONObject jSONObject = new JSONObject(stringValue);
                if (jSONObject.has("searchTimeoutWifiXsg")) {
                    return Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "searchTimeoutWifiXsg"));
                }
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro11.ex.liv291", "gseatim2per7wifxs", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveByteCast
    public Boolean isXsgDeviceShowNotBDLink() {
        boolean z = true;
        String stringValue = ABManager.getInstance().getStringValue(true, "live_cast_xsg_search_timeout_client_android", 31744, "{\"showNotBDLink\":true,\"searchTimeoutWifiXsg\":0}");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        if (stringValue.length() != 0) {
            z = false;
        }
        if (!z) {
            try {
                JSONObject jSONObject = new JSONObject(stringValue);
                if (jSONObject.has("showNotBDLink")) {
                    return Boolean.valueOf(JSONObjectProtectorUtils.getBoolean(jSONObject, "showNotBDLink"));
                }
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro11.ex.liv291", "isxsdevsnot1bdlin", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    private final boolean isFalse(Boolean bool) {
        return Intrinsics.areEqual(bool, Boolean.FALSE);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public Object getOptions(int i) {
        return CastSourceUIManager.INSTANCE.getOptions(i);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public String getFeedBackSchema(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
        return CastSourceUIManager.INSTANCE.getFeedBackSchema(LiveCastSDKConvertUtil.LIZ(iLiveCastSourceUIDepend));
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public boolean getShowControlFeedback(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
        return CastSourceUIManager.INSTANCE.getShowControlFeedback(LiveCastSDKConvertUtil.LIZ(iLiveCastSourceUIDepend));
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public boolean isOfficalDevice(ILiveCastSourceUIDevice iLiveCastSourceUIDevice) {
        if (iLiveCastSourceUIDevice == null) {
            return false;
        }
        return CastSourceUIManager.INSTANCE.isOfficialDevice(LiveCastSDKConvertUtil.LIZJ(iLiveCastSourceUIDevice));
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public void logScreenCastEnter(Function1<? super JSONObject, Unit> appendLogExtra) throws JSONException {
        Intrinsics.checkNotNullParameter(appendLogExtra, "appendLogExtra");
        CastSourceUIManager.INSTANCE.logScreenCastEnter(appendLogExtra);
    }

    private final List<String> toStringList(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String strOptString = jSONArray.optString(i);
            if (strOptString != null) {
                arrayList.add(strOptString);
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public void addGlobalPlayListener(ILiveCastSourceUIPlayerListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ICastSourceUIPlayerListener iCastSourceUIPlayerListener = (ICastSourceUIPlayerListener) LiveCastSDKConvertUtil.LIZ.LIZ(listener, new ALambdaS879S0100000_48(listener, 493), new ALambdaS932S0100000_48(listener, 397));
        if (iCastSourceUIPlayerListener != null) {
            CastSourceUIManager.INSTANCE.addGlobalPlayListener(iCastSourceUIPlayerListener);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public void forceReplay(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
        if (CastInnerEnableExperiment.LIZ() && isCasting()) {
            ICastInnerService.LIZ.getInstance().LJIIJJI("enter_live_cast");
        }
        CastSourceUIManager.INSTANCE.forceReplay(LiveCastSDKConvertUtil.LIZ(iLiveCastSourceUIDepend));
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00f1 A[Catch: Exception -> 0x0166, TryCatch #0 {Exception -> 0x0166, blocks: (B:14:0x002c, B:16:0x0038, B:18:0x003f, B:20:0x0045, B:22:0x004d, B:24:0x0057, B:26:0x0060, B:28:0x0067, B:30:0x006d, B:37:0x007d, B:38:0x0081, B:40:0x0087, B:42:0x008f, B:44:0x0096, B:46:0x009c, B:53:0x00ac, B:54:0x00b0, B:56:0x00b6, B:58:0x00bf, B:60:0x00de, B:62:0x00e4, B:68:0x00f1, B:70:0x00f9, B:72:0x0100, B:74:0x0106, B:81:0x011e, B:82:0x0122, B:84:0x0128, B:86:0x0130, B:88:0x013b, B:91:0x0142, B:93:0x014a, B:95:0x0155, B:100:0x0161, B:77:0x0115, B:49:0x00a3, B:33:0x0074, B:98:0x015c, B:67:0x00ed), top: B:106:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0142 A[Catch: Exception -> 0x0166, TryCatch #0 {Exception -> 0x0166, blocks: (B:14:0x002c, B:16:0x0038, B:18:0x003f, B:20:0x0045, B:22:0x004d, B:24:0x0057, B:26:0x0060, B:28:0x0067, B:30:0x006d, B:37:0x007d, B:38:0x0081, B:40:0x0087, B:42:0x008f, B:44:0x0096, B:46:0x009c, B:53:0x00ac, B:54:0x00b0, B:56:0x00b6, B:58:0x00bf, B:60:0x00de, B:62:0x00e4, B:68:0x00f1, B:70:0x00f9, B:72:0x0100, B:74:0x0106, B:81:0x011e, B:82:0x0122, B:84:0x0128, B:86:0x0130, B:88:0x013b, B:91:0x0142, B:93:0x014a, B:95:0x0155, B:100:0x0161, B:77:0x0115, B:49:0x00a3, B:33:0x0074, B:98:0x015c, B:67:0x00ed), top: B:106:0x002c }] */
    @Override // com.bytedance.android.livehostapi.business.IHostLiveByteCast
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<java.lang.String> getOrderedLiveStreamList(com.bytedance.android.livesdkapi.depend.model.live.Room r19) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.projectscreen_api.init.live.HostLiveByteCast.getOrderedLiveStreamList(com.bytedance.android.livesdkapi.depend.model.live.Room):java.util.List");
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public void appendCastSDKLogCommonParams(String eventName, JSONObject params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        CastSourceUIManager.INSTANCE.appendCastSDKLogCommonParams(eventName, params);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public View getCastHalfControlView(Context context, ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
        return CastSourceUIManager.INSTANCE.getCastHalfControlView(context, LiveCastSDKConvertUtil.LIZ(iLiveCastSourceUIDepend));
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public View getCastLandscapeControlView(Context context, ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
        return CastSourceUIManager.INSTANCE.getCastLandscapeControlView(context, LiveCastSDKConvertUtil.LIZ(iLiveCastSourceUIDepend));
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public void sendBusinessEvent(int i, JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        CastSourceUIManager.INSTANCE.sendBusinessEvent(i, params);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public void sendCastSDKLog(String eventName, JSONObject params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        CastSourceUIManager.INSTANCE.sendCastSDKLog(eventName, params);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public void sendToast(ILiveCastSourceUIDevice iLiveCastSourceUIDevice, String str) {
        if (iLiveCastSourceUIDevice == null) {
            return;
        }
        CastSourceUIManager.INSTANCE.sendToast(LiveCastSDKConvertUtil.LIZJ(iLiveCastSourceUIDevice), str);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public void startCastGuideDialog(Context context, ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
        Intrinsics.checkNotNullParameter(context, "context");
        CastSourceUIManager.INSTANCE.startCastGuideDialog(context, LiveCastSDKConvertUtil.LIZ(iLiveCastSourceUIDepend));
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public boolean startCastLandscapeSearchActivity(Context context, ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
        Intrinsics.checkNotNullParameter(context, "context");
        return CastSourceUIManager.INSTANCE.startCastLandscapeSearchActivity(context, LiveCastSDKConvertUtil.LIZ(iLiveCastSourceUIDepend));
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public boolean startCastSearchActivity(Context context, ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
        Intrinsics.checkNotNullParameter(context, "context");
        return CastSourceUIManager.INSTANCE.startCastSearchActivity(context, LiveCastSDKConvertUtil.LIZ(iLiveCastSourceUIDepend));
    }

    private final void forEachJSONObject(JSONArray jSONArray, Function1<? super JSONObject, Unit> function1) {
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                function1.invoke(jSONObjectOptJSONObject);
            }
        }
    }

    private final void forEachString(JSONArray jSONArray, Function1<? super String, Unit> function1) {
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String strOptString = jSONArray.optString(i);
            if (strOptString != null) {
                function1.invoke(strOptString);
            }
        }
    }

    private final boolean hasStringElementMatches(JSONArray jSONArray, Function1<? super String, Boolean> function1) {
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String strOptString = jSONArray.optString(i);
            if (strOptString != null && function1.invoke(strOptString).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager
    public boolean startCastControlActivity(Context context, ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (CastInnerEnableExperiment.LIZ() && isCasting()) {
            ICastInnerService.LIZ.getInstance().LJIIJJI("enter_live_cast");
        }
        return CastSourceUIManager.INSTANCE.startCastControlActivity(context, LiveCastSDKConvertUtil.LIZ(iLiveCastSourceUIDepend));
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveByteCast, com.bytedance.android.livehostapi.business.IMiddlewareHostLiveByteCast
    public boolean useRouteOutCertIdToIntentReplay(String scene, Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        return useRouteOutCertIdToIntent(scene, context, intent);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveByteCast
    public int startCast(Context context, ILiveCastSourceUIDepend iLiveCastSourceUIDepend, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (CastInnerEnableExperiment.LIZ() && isCasting()) {
            ICastInnerService.LIZ.getInstance().LJIIJJI("enter_live_cast");
        }
        return CastSourceUIManager.INSTANCE.startCast(context, LiveCastSDKConvertUtil.LIZ(iLiveCastSourceUIDepend), z);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveByteCast
    public boolean useRouteOutCertIdToIntent(String scene, Context context, Intent intent) {
        String str;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        RouteOutCertDataHelper routeOutCertDataHelper = RouteOutCertDataHelper.INSTANCE;
        routeOutCertDataHelper.injectRouteOutCertIdToIntent("16451842", intent);
        HashMap map = new HashMap();
        map.put("scene_id", scene);
        if (scene.equals("104")) {
            str = "live";
        } else {
            str = "replay";
        }
        map.put("enter_from", str);
        routeOutCertDataHelper.injectBizReportParamsToIntent(intent, map);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        return true;
    }
}
