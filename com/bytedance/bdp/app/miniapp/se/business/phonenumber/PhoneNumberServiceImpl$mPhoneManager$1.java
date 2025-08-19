package com.bytedance.bdp.app.miniapp.se.business.phonenumber;

import X.C478750IjG;
import X.C487200Iwt;
import X.C487210Iwu;
import X.C487320Ix5;
import X.C487480IxL;
import X.C487490IxM;
import X.C487590IxW;
import X.C487600IxX;
import X.InterfaceC487260Iwz;
import X.InterfaceC487270Ix0;
import com.bytedance.bdp.app.miniapp.se.business.phonenumber.PhoneNumberServiceImpl;
import com.bytedance.bdp.app.miniapp.se.contextservice.phonenumber.PhoneNumberConstant$GetBindPhoneNumberFailType;
import com.bytedance.bdp.appbase.account.AccountHelper;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.permission.contextservice.manager.PhoneNumberOptimizeAB;
import com.tt.miniapp.permission.ui.phone.PhoneNumberRequester;
import com.tt.miniapphost.EventHelper;
import com.tt.miniapphost.process.HostProcessBridge;
import kotlin.jvm.internal.ALambdaS51S2200000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PhoneNumberServiceImpl$mPhoneManager$1 implements InterfaceC487260Iwz {
    public final /* synthetic */ PhoneNumberServiceImpl LIZ;

    public PhoneNumberServiceImpl$mPhoneManager$1(PhoneNumberServiceImpl phoneNumberServiceImpl) {
        this.LIZ = phoneNumberServiceImpl;
    }

    @Override // X.InterfaceC487260Iwz
    public final void LIZ(final C487590IxW localPhoneNumberFetchListener, String appId) {
        Intrinsics.checkNotNullParameter(localPhoneNumberFetchListener, "localPhoneNumberFetchListener");
        Intrinsics.checkNotNullParameter(appId, "appId");
        final PhoneNumberServiceImpl phoneNumberServiceImpl = this.LIZ;
        HostProcessBridge.getLocalPhoneNumber(appId, new IpcBaseCallback<String>() { // from class: com.bytedance.bdp.app.miniapp.se.business.phonenumber.PhoneNumberServiceImpl$mPhoneManager$1$getLocalPhoneNumber$1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, String str2) {
                boolean z;
                if (i == 100) {
                    if (str2 != null && str2.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    try {
                        if (!z) {
                            try {
                                JSONObject jSONObject = new JSONObject(str2);
                                String phoneMask = jSONObject.optString("phoneMask");
                                int iOptInt = jSONObject.optInt("code", -1);
                                if (iOptInt != 0) {
                                    SimpleDataFetchListener<C487200Iwt> simpleDataFetchListener = localPhoneNumberFetchListener;
                                    DataFetchResult.Companion companion = DataFetchResult.Companion;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("obtain phone mask error code:");
                                    sb.append(iOptInt);
                                    simpleDataFetchListener.onCompleted(companion.createInternalError(StringBuilderCache.release(sb)));
                                    EventHelper.reportGetLocalPhoneNumberEvent(phoneNumberServiceImpl.getAppContext(), false);
                                    return;
                                }
                                SimpleDataFetchListener<C487200Iwt> simpleDataFetchListener2 = localPhoneNumberFetchListener;
                                DataFetchResult.Companion companion2 = DataFetchResult.Companion;
                                Intrinsics.checkNotNullExpressionValue(phoneMask, "phoneMask");
                                simpleDataFetchListener2.onCompleted(companion2.createOK(new C487200Iwt(phoneMask, iOptInt)));
                                EventHelper.reportGetLocalPhoneNumberEvent(phoneNumberServiceImpl.getAppContext(), true);
                                return;
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.bu.phonenumber.PhoneNumberServiceImpl$mPhoneManager$1$getLocalPhoneNumber$1", "ores1", "org/json/JSONException", ProfileManager.VERSION);
                            }
                        }
                        localPhoneNumberFetchListener.onCompleted(DataFetchResult.Companion.createInternalError("callback is null"));
                        EventHelper.reportGetLocalPhoneNumberEvent(phoneNumberServiceImpl.getAppContext(), false);
                        return;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.bu.phonenumber.PhoneNumberServiceImpl$mPhoneManager$1$getLocalPhoneNumber$1", "ores1", "java/lang/Throwable", ProfileManager.VERSION);
                        BdpLogger.e("PhoneNumberServiceImpl", th);
                        localPhoneNumberFetchListener.onCompleted(DataFetchResult.Companion.createNativeException(th));
                        EventHelper.reportGetLocalPhoneNumberEvent(phoneNumberServiceImpl.getAppContext(), false);
                        return;
                    }
                }
                localPhoneNumberFetchListener.onCompleted(DataFetchResult.Companion.createInternalError("ipc fail"));
                EventHelper.reportGetLocalPhoneNumberEvent(phoneNumberServiceImpl.getAppContext(), false);
            }
        });
    }

    @Override // X.InterfaceC487260Iwz
    public final void LIZIZ(final C487600IxX localPhoneNumberTokenFetchListener, String appId) {
        Intrinsics.checkNotNullParameter(localPhoneNumberTokenFetchListener, "localPhoneNumberTokenFetchListener");
        Intrinsics.checkNotNullParameter(appId, "appId");
        final PhoneNumberServiceImpl phoneNumberServiceImpl = this.LIZ;
        HostProcessBridge.getLocalPhoneNumberToken(appId, new IpcBaseCallback<String>() { // from class: com.bytedance.bdp.app.miniapp.se.business.phonenumber.PhoneNumberServiceImpl$mPhoneManager$1$getLocalPhoneNumberToken$1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, String str2) {
                boolean z;
                if (i == 100) {
                    if (str2 != null && str2.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    try {
                        if (!z) {
                            try {
                                JSONObject jSONObject = new JSONObject(str2);
                                String verifyToken = jSONObject.optString("verifyToken");
                                String from = jSONObject.optString("from");
                                int iOptInt = jSONObject.optInt("code", -1);
                                if (iOptInt != 0) {
                                    SimpleDataFetchListener<C487210Iwu> simpleDataFetchListener = localPhoneNumberTokenFetchListener;
                                    DataFetchResult.Companion companion = DataFetchResult.Companion;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("obtain phone token error code:");
                                    sb.append(iOptInt);
                                    sb.append(" from:");
                                    sb.append(from);
                                    simpleDataFetchListener.onCompleted(companion.createInternalError(StringBuilderCache.release(sb)));
                                    EventHelper.reportGetLocalPhoneNumberTokenEvent(phoneNumberServiceImpl.getAppContext(), false);
                                    return;
                                }
                                SimpleDataFetchListener<C487210Iwu> simpleDataFetchListener2 = localPhoneNumberTokenFetchListener;
                                DataFetchResult.Companion companion2 = DataFetchResult.Companion;
                                Intrinsics.checkNotNullExpressionValue(verifyToken, "verifyToken");
                                Intrinsics.checkNotNullExpressionValue(from, "from");
                                simpleDataFetchListener2.onCompleted(companion2.createOK(new C487210Iwu(verifyToken, from, iOptInt)));
                                EventHelper.reportGetLocalPhoneNumberTokenEvent(phoneNumberServiceImpl.getAppContext(), true);
                                return;
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.bu.phonenumber.PhoneNumberServiceImpl$mPhoneManager$1$getLocalPhoneNumberToken$1", "ores1", "org/json/JSONException", ProfileManager.VERSION);
                            }
                        }
                        localPhoneNumberTokenFetchListener.onCompleted(DataFetchResult.Companion.createInternalError("callback is null"));
                        EventHelper.reportGetLocalPhoneNumberTokenEvent(phoneNumberServiceImpl.getAppContext(), false);
                        return;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.bu.phonenumber.PhoneNumberServiceImpl$mPhoneManager$1$getLocalPhoneNumberToken$1", "ores1", "java/lang/Throwable", ProfileManager.VERSION);
                        BdpLogger.e("PhoneNumberServiceImpl", th);
                        localPhoneNumberTokenFetchListener.onCompleted(DataFetchResult.Companion.createNativeException(th));
                        EventHelper.reportGetLocalPhoneNumberTokenEvent(phoneNumberServiceImpl.getAppContext(), false);
                        return;
                    }
                }
                localPhoneNumberTokenFetchListener.onCompleted(DataFetchResult.Companion.createInternalError("ipc fail"));
                EventHelper.reportGetLocalPhoneNumberTokenEvent(phoneNumberServiceImpl.getAppContext(), false);
            }
        });
    }

    public final void LIZLLL(String str, String str2, ExtendDataFetchListener<C487480IxL, PhoneNumberConstant$GetBindPhoneNumberFailType> extendDataFetchListener) {
        Chain<NetResult<C478750IjG>> chainRequestPhoneNumberList = new PhoneNumberRequester(this.LIZ.getAppContext()).requestPhoneNumberList(new C487320Ix5());
        chainRequestPhoneNumberList.runOnMain();
        chainRequestPhoneNumberList.map(new ALambdaS51S2200000_11(this.LIZ, (PhoneNumberServiceImpl) str, str2, (String) extendDataFetchListener, (ExtendDataFetchListener<C487480IxL, PhoneNumberConstant$GetBindPhoneNumberFailType>) 7)).start();
    }

    @Override // X.InterfaceC487260Iwz
    public final void LIZJ(final String str, final String str2, final C487490IxM getBindPhoneNumberListener) {
        Intrinsics.checkNotNullParameter(getBindPhoneNumberListener, "getBindPhoneNumberListener");
        String str3 = "";
        if (PhoneNumberOptimizeAB.INSTANCE.getEnablePhoneNumberAuthOpt()) {
            BdpLogger.i("PhoneNumberServiceImpl", "getBindPhoneNumberV2");
            Event.builder("mp_auth_process_trigger", this.LIZ.getAppContext(), null, null).flush();
            AccountHelper accountHelper = AccountHelper.INSTANCE;
            String appId = this.LIZ.getAppContext().getAppInfo().getAppId();
            if (appId != null) {
                str3 = appId;
            }
            String str4 = accountHelper.getUserInfo(str3).phoneNum;
            if (str4 != null && !StringsKt__StringsKt.isBlank(str4)) {
                BdpLogger.i("PhoneNumberServiceImpl", "has douyin bind phone number ");
                LIZLLL(str, str2, getBindPhoneNumberListener);
                return;
            } else {
                BdpLogger.i("PhoneNumberServiceImpl", "trigger bind phone");
                final PhoneNumberServiceImpl phoneNumberServiceImpl = this.LIZ;
                phoneNumberServiceImpl.requestBindPhoneNumber(new InterfaceC487270Ix0() { // from class: X.0Iwm
                    @Override // X.InterfaceC487270Ix0
                    public final void onSuccess() {
                        boolean z;
                        AccountHelper accountHelper2 = AccountHelper.INSTANCE;
                        String appId2 = phoneNumberServiceImpl.getAppContext().getAppInfo().getAppId();
                        if (appId2 == null) {
                            appId2 = "";
                        }
                        String str5 = accountHelper2.getUserInfo(appId2).phoneNum;
                        if (str5 != null && !StringsKt__StringsKt.isBlank(str5)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            BdpLogger.i("PhoneNumberServiceImpl", "bind phone fail");
                            getBindPhoneNumberListener.onCompleted(ExtendDataFetchResult.Companion.createInternalError("bind phone number fail", null));
                        } else {
                            BdpLogger.i("PhoneNumberServiceImpl", "bind douyin phone number success");
                            this.LIZLLL(str, str2, getBindPhoneNumberListener);
                        }
                    }

                    @Override // X.InterfaceC487270Ix0
                    public final void onFail(int i) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("requestBindPhoneNumber failed: ");
                        sb.append(i);
                        BdpLogger.i("PhoneNumberServiceImpl", StringBuilderCache.release(sb));
                        if (i == 1) {
                            getBindPhoneNumberListener.onCompleted(ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_FEATURE_NOT_SUPPORTED, null));
                        } else {
                            getBindPhoneNumberListener.onCompleted(ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_USER_AUTH_DENY, null));
                        }
                    }
                });
                return;
            }
        }
        BdpLogger.i("PhoneNumberServiceImpl", "getBindPhoneNumberV1");
        Event.builder("mp_auth_process_trigger", this.LIZ.getAppContext(), null, null).flush();
        AccountHelper accountHelper2 = AccountHelper.INSTANCE;
        String appId2 = this.LIZ.getAppContext().getAppInfo().getAppId();
        if (appId2 != null) {
            str3 = appId2;
        }
        String phoneNum = accountHelper2.getUserInfo(str3).phoneNum;
        if (phoneNum != null && !StringsKt__StringsKt.isBlank(phoneNum)) {
            PhoneNumberServiceImpl phoneNumberServiceImpl2 = this.LIZ;
            Intrinsics.checkNotNullExpressionValue(phoneNum, "phoneNum");
            phoneNumberServiceImpl2.requestPhoneNumberPermission(phoneNum, str, str2, getBindPhoneNumberListener);
        } else {
            BdpLogger.i("PhoneNumberServiceImpl", "trigger bind phone");
            final PhoneNumberServiceImpl phoneNumberServiceImpl3 = this.LIZ;
            phoneNumberServiceImpl3.requestBindPhoneNumber(new InterfaceC487270Ix0() { // from class: X.0Iwo
                @Override // X.InterfaceC487270Ix0
                public final void onSuccess() {
                    AccountHelper accountHelper3 = AccountHelper.INSTANCE;
                    String appId3 = phoneNumberServiceImpl3.getAppContext().getAppInfo().getAppId();
                    if (appId3 == null) {
                        appId3 = "";
                    }
                    String bindPhoneNum = accountHelper3.getUserInfo(appId3).phoneNum;
                    if (bindPhoneNum != null && !StringsKt__StringsKt.isBlank(bindPhoneNum)) {
                        PhoneNumberServiceImpl phoneNumberServiceImpl4 = phoneNumberServiceImpl3;
                        Intrinsics.checkNotNullExpressionValue(bindPhoneNum, "bindPhoneNum");
                        phoneNumberServiceImpl4.requestPhoneNumberPermission(bindPhoneNum, str, str2, getBindPhoneNumberListener);
                    } else {
                        BdpLogger.i("PhoneNumberServiceImpl", "bind phone fail");
                        getBindPhoneNumberListener.onCompleted(ExtendDataFetchResult.Companion.createInternalError("bind phone number fail", null));
                    }
                }

                @Override // X.InterfaceC487270Ix0
                public final void onFail(int i) {
                    if (i == 1) {
                        getBindPhoneNumberListener.onCompleted(ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_FEATURE_NOT_SUPPORTED, null));
                    } else {
                        getBindPhoneNumberListener.onCompleted(ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_USER_AUTH_DENY, null));
                    }
                }
            });
        }
    }
}
