package com.ss.android.ugc.campaign.popup.gold;

import X.C0LNW;
import X.C0LZ6;
import X.C112J;
import X.C1152270fyw;
import X.C1155410g40;
import X.C1155940g4r;
import X.C1157360g79;
import X.C543870LEo;
import X.C856600XcF;
import X.InterfaceC1152280fyx;
import android.app.Activity;
import android.net.Uri;
import android.os.BaseBundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitService;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.SimpleCustomPopViewTask;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ug.sdk.luckycat.service.ILuckyCatLynxPopupService;
import com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class NormalGoldPopupTask extends SimpleCustomPopViewTask {
    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [X.0fyp] */
    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, C856600XcF wrapper) throws JSONException {
        final String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        NormalGoldTrigger normalGoldTrigger = NormalGoldTrigger.LIZ;
        normalGoldTrigger.getClass();
        BaseBundle baseBundle = (BaseBundle) PopViewManager.LIZLLL(C0LNW.LIZ(normalGoldTrigger));
        if (baseBundle == null || (string = baseBundle.getString("douyin_dialog_url")) == null) {
            string = "";
        }
        if (!TextUtils.isEmpty(string) && currentActivity != null) {
            C856600XcF c856600XcF = C0LZ6.LIZ;
            C0LZ6.LIZ = wrapper;
            TransmitHandler transmitHandler = C0LZ6.LIZIZ;
            FragmentActivity fragmentActivity = null;
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
            transmitHandler.postDelayed(new Runnable() { // from class: X.0fyq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C856600XcF c856600XcF2 = C0LZ6.LIZ;
                    if (c856600XcF2 != null) {
                        c856600XcF2.LIZIZ();
                    }
                    C0LZ6.LIZ = null;
                }
            }, 15000L);
            HashMap map = new HashMap();
            final ?? r3 = new InterfaceC1152280fyx() { // from class: X.0fyp
                @Override // X.InterfaceC1152280fyx
                public final void onLoadSuccess() {
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onLoadSuccess schema:");
                    sb.append(string);
                    campaignLogger.i("NormalGoldPopupTask", StringBuilderCache.release(sb));
                    QmiHandler.removeCallbacksAndMessages2(C0LZ6.LIZIZ, null);
                }

                @Override // X.InterfaceC1152280fyx
                public final void onOpen() {
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onOpen schema:");
                    sb.append(string);
                    campaignLogger.i("NormalGoldPopupTask", StringBuilderCache.release(sb));
                }

                @Override // X.InterfaceC1152280fyx
                public final void onClose() {
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onClose schema:");
                    sb.append(string);
                    campaignLogger.i("NormalGoldPopupTask", StringBuilderCache.release(sb));
                    C856600XcF c856600XcF2 = C0LZ6.LIZ;
                    if (c856600XcF2 != null) {
                        c856600XcF2.LIZIZ();
                    }
                    C0LZ6.LIZ = null;
                }

                @Override // X.InterfaceC1152280fyx
                public final void onLoadFailed(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onLoadFailed schema:");
                    sb.append(string);
                    sb.append(" throwable:");
                    sb.append(throwable.getMessage());
                    campaignLogger.i("NormalGoldPopupTask", StringBuilderCache.release(sb));
                    C856600XcF c856600XcF2 = C0LZ6.LIZ;
                    if (c856600XcF2 != null) {
                        c856600XcF2.LIZIZ();
                    }
                    C0LZ6.LIZ = null;
                }
            };
            final AFLambdaS383S0000000_25 aFLambdaS383S0000000_25 = AFLambdaS383S0000000_25.get$arr$(619);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("snssdk");
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            sb.append(appContextManager.getAppId());
            if (C1155940g4r.LJFF(string, StringBuilderCache.release(sb))) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                campaignLogger.i("GoldLynxService", "openLynxPopup, is luckycat schema");
                if (currentActivity instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) currentActivity;
                }
                if (fragmentActivity == null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("openPolarisLynxPopup failed, context=");
                    sb2.append(fragmentActivity);
                    campaignLogger.e("GoldLynxService", StringBuilderCache.release(sb2));
                    C1152270fyw.LIZ("NormalGoldPopupTask", string, "luckycat", "context=null");
                    if (aFLambdaS383S0000000_25 != null) {
                        aFLambdaS383S0000000_25.invoke(Boolean.FALSE);
                        return;
                    }
                    return;
                }
                if (string.length() == 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("openPolarisLynxPopup failed, schema=");
                    sb3.append(string);
                    campaignLogger.e("GoldLynxService", StringBuilderCache.release(sb3));
                    C1152270fyw.LIZ("NormalGoldPopupTask", string, "luckycat", "schema.isNullOrEmpty");
                    if (aFLambdaS383S0000000_25 == null) {
                        return;
                    }
                    aFLambdaS383S0000000_25.invoke(Boolean.FALSE);
                    return;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("snssdk");
                sb4.append(appContextManager.getAppId());
                if (!C1155940g4r.LJFF(string, StringBuilderCache.release(sb4))) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("openPolarisLynxPopup failed, is not luckycat schema, schema=");
                    sb5.append(string);
                    campaignLogger.e("GoldLynxService", StringBuilderCache.release(sb5));
                    C1152270fyw.LIZ("NormalGoldPopupTask", string, "luckycat", "isLuckyCatSchema=false");
                    if (aFLambdaS383S0000000_25 == null) {
                        return;
                    }
                    aFLambdaS383S0000000_25.invoke(Boolean.FALSE);
                    return;
                }
                String redirectSchema = C1157360g79.LIZ().getRedirectSchema(string);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("openPolarisLynxPopup, targetSchema=");
                sb6.append(redirectSchema);
                campaignLogger.i("GoldLynxService", StringBuilderCache.release(sb6));
                final long jCurrentTimeMillis = System.currentTimeMillis();
                C1155410g40 c1155410g40 = C1155410g40.b;
                Intrinsics.checkNotNull(redirectSchema);
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
                final String str = string;
                ILuckyCatLynxPopupService.DefaultImpls.showPopup$default(c1155410g40, fragmentActivity, redirectSchema, jSONObject, new ILynxPopupCallback() { // from class: X.0fys
                    public final /* synthetic */ String LIZIZ = "NormalGoldPopupTask";

                    @Override // com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback
                    public final void onHide() {
                    }

                    @Override // com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback
                    public final void onStartLoad() {
                    }

                    @Override // com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback
                    public final void onShow() {
                        InterfaceC1152280fyx interfaceC1152280fyx = r3;
                        if (interfaceC1152280fyx != null) {
                            interfaceC1152280fyx.onOpen();
                        }
                    }

                    @Override // com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback
                    public final void onLoadSucceed() {
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("openPolarisLynxPopup success, cost=");
                        sb7.append(jCurrentTimeMillis2);
                        campaignLogger2.i("GoldLynxService", StringBuilderCache.release(sb7));
                        C1152270fyw.LIZIZ(jCurrentTimeMillis2, this.LIZIZ, str, "luckycat");
                        Function1<Boolean, Unit> function1 = aFLambdaS383S0000000_25;
                        if (function1 != null) {
                            function1.invoke(Boolean.TRUE);
                        }
                        InterfaceC1152280fyx interfaceC1152280fyx = r3;
                        if (interfaceC1152280fyx != null) {
                            interfaceC1152280fyx.onLoadSuccess();
                        }
                    }

                    @Override // com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback
                    public final void onClose(int i) {
                        InterfaceC1152280fyx interfaceC1152280fyx = r3;
                        if (interfaceC1152280fyx != null) {
                            interfaceC1152280fyx.onClose();
                        }
                    }

                    @Override // com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback
                    public final void onLoadFailed(int i, String errorMsg) {
                        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("openPolarisLynxPopup fail, errorCode=");
                        sb7.append(i);
                        sb7.append(", errorMsg=");
                        sb7.append(errorMsg);
                        campaignLogger2.e("GoldLynxService", StringBuilderCache.release(sb7));
                        String str2 = this.LIZIZ;
                        String str3 = str;
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("errorCode=");
                        sb8.append(i);
                        sb8.append(", errorMsg=");
                        sb8.append(errorMsg);
                        C1152270fyw.LIZ(str2, str3, "luckycat", StringBuilderCache.release(sb8));
                        Function1<Boolean, Unit> function1 = aFLambdaS383S0000000_25;
                        if (function1 != null) {
                            function1.invoke(Boolean.FALSE);
                        }
                        InterfaceC1152280fyx interfaceC1152280fyx = r3;
                        if (interfaceC1152280fyx != null) {
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append("errorCode:");
                            sb9.append(i);
                            sb9.append(" errorMsg:");
                            sb9.append(errorMsg);
                            interfaceC1152280fyx.onLoadFailed(new Throwable(StringBuilderCache.release(sb9)));
                        }
                    }
                }, false, 16, null);
                return;
            }
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            campaignLogger2.i("GoldLynxService", "openLynxPopup, is bullet schema");
            if (string.length() == 0) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("openBulletLynxPopup failed, schema=");
                sb7.append(string);
                campaignLogger2.e("GoldLynxService", StringBuilderCache.release(sb7));
                C1152270fyw.LIZ("NormalGoldPopupTask", string, "bullet", "schema.isNullOrEmpty");
                if (aFLambdaS383S0000000_25 == null) {
                    return;
                }
                aFLambdaS383S0000000_25.invoke(Boolean.FALSE);
                return;
            }
            BulletService.createIBulletServicebyMonsterPlugin(false).ensureInitialized(ILynxKitService.class);
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("openBulletLynxPopup, targetSchema=");
            sb8.append(string);
            campaignLogger2.i("GoldLynxService", StringBuilderCache.release(sb8));
            Uri uri = Uri.parse(string);
            final long jCurrentTimeMillis2 = System.currentTimeMillis();
            BulletSdk bulletSdk = BulletSdk.INSTANCE;
            Intrinsics.checkNotNull(uri);
            RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
            LynxInitDataWrapper lynxInitDataWrapper = new LynxInitDataWrapper();
            for (Map.Entry entry2 : map.entrySet()) {
                lynxInitDataWrapper.put((String) entry2.getKey(), entry2.getValue());
            }
            routerOpenConfig.setLynxInitData(lynxInitDataWrapper);
            final String str2 = string;
            routerOpenConfig.setUiLifecycleListener(new C543870LEo() { // from class: X.0fyr
                public final /* synthetic */ String c = "NormalGoldPopupTask";

                @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onClose(IBulletUIComponent component) {
                    Intrinsics.checkNotNullParameter(component, "component");
                    InterfaceC1152280fyx interfaceC1152280fyx = r3;
                    if (interfaceC1152280fyx != null) {
                        interfaceC1152280fyx.onClose();
                    }
                }

                @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onOpen(IBulletUIComponent component) {
                    Intrinsics.checkNotNullParameter(component, "component");
                    InterfaceC1152280fyx interfaceC1152280fyx = r3;
                    if (interfaceC1152280fyx != null) {
                        interfaceC1152280fyx.onOpen();
                    }
                }

                @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onLoadSuccess(IBulletUIComponent component) {
                    Intrinsics.checkNotNullParameter(component, "component");
                    long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                    CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("openBulletLynxPopup success, cost=");
                    sb9.append(jCurrentTimeMillis3);
                    campaignLogger3.i("GoldLynxService", StringBuilderCache.release(sb9));
                    C1152270fyw.LIZIZ(jCurrentTimeMillis3, this.c, str2, "bullet");
                    Function1<Boolean, Unit> function1 = aFLambdaS383S0000000_25;
                    if (function1 != null) {
                        function1.invoke(Boolean.TRUE);
                    }
                    InterfaceC1152280fyx interfaceC1152280fyx = r3;
                    if (interfaceC1152280fyx != null) {
                        interfaceC1152280fyx.onLoadSuccess();
                    }
                }

                @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onLoadFailed(IBulletUIComponent iBulletUIComponent, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    String stackTraceString = Log.getStackTraceString(throwable);
                    Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                    CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("openBulletLynxPopup fail, t=");
                    sb9.append(stackTraceString);
                    campaignLogger3.e("GoldLynxService", StringBuilderCache.release(sb9));
                    C1152270fyw.LIZ(this.c, str2, "bullet", stackTraceString);
                    Function1<Boolean, Unit> function1 = aFLambdaS383S0000000_25;
                    if (function1 != null) {
                        function1.invoke(Boolean.FALSE);
                    }
                    InterfaceC1152280fyx interfaceC1152280fyx = r3;
                    if (interfaceC1152280fyx != null) {
                        interfaceC1152280fyx.onLoadFailed(throwable);
                    }
                }
            });
            bulletSdk.open(currentActivity, uri, routerOpenConfig, "default_bid");
            return;
        }
        wrapper.LIZIZ();
    }
}
