package com.ss.android.ugc.aweme.pad_impl.screen_cast;

import O.O;
import X.C109X;
import X.C2212041Bb5;
import X.C2213141Bcr;
import X.C2213171Bcu;
import X.C2218951BmE;
import Y.ARunnableS42S0400000_47;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.cast.common.Dispatcher;
import com.byted.cast.common.api.IBrowseDataListener;
import com.byted.cast.common.api.ICastSink;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.config.IInitListener;
import com.byted.cast.common.sink.ClientInfo;
import com.byted.cast.common.sink.IMessageListener;
import com.byted.cast.common.sink.IServerListener;
import com.byted.cast.common.sink.ServerInfo;
import com.byted.cast.common.sink.ServiceInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.pad_api.plugin.castscreen.IPadBusinessScreenCastService;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadCastInitOptExperiment;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadScreenCastSinkMultiAppsExperiment;
import com.ss.android.ugc.aweme.pad_impl.screen_cast.experiment.PadScreenCastSinkExperiment;
import com.ss.android.ugc.aweme.pad_impl.screen_cast.mob.PadScreenShareMobType;
import com.ss.android.ugc.aweme.pad_impl.screen_cast.mob.PadScreenSharePopClickType;
import com.ss.android.ugc.aweme.pad_impl.screen_cast.setting.PadCastConfigSetting;
import com.ss.cast.sink.api.ByteCastSink;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class PadBusinessScreenCastServiceImpl implements IPadBusinessScreenCastService {
    public static volatile PadBusinessScreenCastServiceImpl LIZ;

    public static PadBusinessScreenCastServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (PadBusinessScreenCastServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PadBusinessScreenCastServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IPadBusinessScreenCastService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadBusinessScreenCastService.class, false);
        if (serviceFromMap != null) {
            return (IPadBusinessScreenCastService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.plugin.castscreen.IPadBusinessScreenCastService
    public final boolean LIZ() {
        if (((Number) PadScreenCastSinkMultiAppsExperiment.LIZ.getValue()).intValue() != 1) {
            return false;
        }
        return ((Boolean) PadCastInitOptExperiment.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.plugin.castscreen.IPadBusinessScreenCastService
    public final void LIZIZ() {
        String strLIZIZ;
        if (((Number) PadScreenCastSinkMultiAppsExperiment.LIZ.getValue()).intValue() != 1 || !((Boolean) PadScreenCastSinkExperiment.LIZ.getValue()).booleanValue()) {
            return;
        }
        String strLIZ = null;
        try {
            strLIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(AppContextManager.INSTANCE.getApplicationContext().getContentResolver(), "bluetooth_name");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.scr29.pad41", "inbytcassdk", "java/lang/Exception", ProfileManager.VERSION);
            C109X.LIZ("PadBusinessScreenCastServiceImpl", O.C("get device name error:", e.getMessage()));
            C2213141Bcr c2213141Bcr = (C2213141Bcr) PadCastConfigSetting.LIZIZ.getValue();
            if (c2213141Bcr != null) {
                strLIZIZ = c2213141Bcr.LIZIZ();
            } else {
                strLIZIZ = null;
            }
        }
        String str = C2218951BmE.LIZ;
        C2213141Bcr c2213141Bcr2 = (C2213141Bcr) PadCastConfigSetting.LIZIZ.getValue();
        if (c2213141Bcr2 != null) {
            strLIZ = c2213141Bcr2.LIZ();
        }
        if (ByteCastSink.LIZJ == null) {
            synchronized (ByteCastSink.class) {
                if (ByteCastSink.LIZJ == null) {
                    ByteCastSink.LIZJ = new ByteCastSink();
                }
            }
        }
        ByteCastSink byteCastSink = ByteCastSink.LIZJ;
        if (strLIZ != null) {
            C2218951BmE.LIZ = strLIZ;
        }
        C2213171Bcu c2213171Bcu = new IBrowseDataListener() { // from class: X.1Bcu
            @Override // com.byted.cast.common.api.IBrowseDataListener
            public final String getBrowseData() {
                return "{\"pad_cast_sink_for_aweme\": 1}";
            }
        };
        C2212041Bb5 c2212041Bb5 = byteCastSink.LIZ;
        c2212041Bb5.LJJIZ = c2213171Bcu;
        ICastSink iCastSink = c2212041Bb5.LIZ;
        if (iCastSink != null) {
            iCastSink.setBrowseDataListener(c2213171Bcu);
        }
        ICastSink iCastSink2 = c2212041Bb5.LIZIZ;
        if (iCastSink2 != null) {
            iCastSink2.setBrowseDataListener(c2213171Bcu);
        }
        byteCastSink.LIZLLL(new IServerListener() { // from class: X.1Bcn
            @Override // com.byted.cast.common.sink.IServerListener
            public final void onConnect(int i, ClientInfo clientInfo) {
            }

            @Override // com.byted.cast.common.sink.IServerListener
            public final void onDisconnect(int i, ClientInfo clientInfo) {
            }

            @Override // com.byted.cast.common.sink.IServerListener
            public final void onStop(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pad byte cast sink Server stop:serviceID = ");
                sb.append(i);
                ALog.e("PadCastController", StringBuilderCache.release(sb));
            }

            @Override // com.byted.cast.common.sink.IServerListener
            public final void onStart(int i, ServerInfo serverInfo) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pad byte cast sink Server start:serviceID = ");
                sb.append(i);
                sb.append("， serverInfo = ");
                sb.append(serverInfo);
                ALog.e("PadCastController", StringBuilderCache.release(sb));
            }

            @Override // com.byted.cast.common.sink.IServerListener
            public final void onError(int i, int i2, String str2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pad byte cast sink Server Error:id = ");
                sb.append(i);
                sb.append(" , errCode = ");
                sb.append(i2);
                sb.append(" , errMsg = ");
                sb.append(str2);
                ALog.e("PadCastController", StringBuilderCache.release(sb));
            }
        });
        byteCastSink.LIZIZ(new IMessageListener() { // from class: X.1BmD
            public final /* synthetic */ boolean LIZ = false;

            @Override // com.byted.cast.common.sink.IMessageListener
            public final String onMessageSync(String str2) throws JSONException {
                Object obj;
                if (str2 != null && StringsKt__StringsJVMKt.startsWith$default(str2, "sslocal://webcast_room", false, 2, null)) {
                    JSONObject jSONObject = new JSONObject();
                    boolean z = this.LIZ;
                    boolean zIsLogin = AccountProxyService.userService().isLogin();
                    String str3 = ProfileManager.VERSION;
                    if (!zIsLogin) {
                        obj = "0";
                    } else {
                        obj = ProfileManager.VERSION;
                    }
                    jSONObject.put("is_pad_login", obj);
                    if (!z) {
                        str3 = "0";
                    }
                    jSONObject.put("enable_pad_cast_login", str3);
                    jSONObject.put("state", AccountProxyService.loginService().LJIJJ(false));
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                }
                return "";
            }

            @Override // com.byted.cast.common.sink.IMessageListener
            public final void onMessage(ServiceInfo serviceInfo, final String str2) {
                String str3;
                C2219441Bn1.LIZJ(PadScreenShareMobType.RECEIVE_SHARE, str2, null);
                if (!TextUtils.isEmpty(str2) && serviceInfo != null) {
                    boolean z = this.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(serviceInfo.ip);
                    sb.append('_');
                    sb.append(serviceInfo.port);
                    final String strRelease = StringBuilderCache.release(sb);
                    boolean z2 = C2218951BmE.LIZLLL.getBoolean(strRelease, true);
                    Uri uri = Uri.parse(str2);
                    String host = uri.getHost();
                    if (host != null && host.hashCode() == 394502407 && host.equals("webcast_room")) {
                        Uri.Builder builderBuildUpon = uri.buildUpon();
                        if (z) {
                            str3 = ProfileManager.VERSION;
                        } else {
                            str3 = "0";
                        }
                        str2 = builderBuildUpon.appendQueryParameter("enable_pad_cast_login", str3).build().toString();
                    }
                    if (z2 && !StringsKt__StringsJVMKt.equals("login", uri.getHost(), true)) {
                        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity != null) {
                            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(currentActivity);
                            duxAlertDialogBuilder.title(C2218951BmE.LIZ);
                            DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, C2218951BmE.LIZIZ, new DialogInterface.OnClickListener() { // from class: X.1BmG
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    ALog.d("PadCastController", "refuse to get cast source");
                                    C2219441Bn1.LIZJ(PadScreenShareMobType.CLICK_POP, str2, PadScreenSharePopClickType.CANCEL);
                                }
                            }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
                            DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, C2218951BmE.LIZJ, new DialogInterface.OnClickListener() { // from class: X.1BmF
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    ALog.d("PadCastController", "allow to get cast source");
                                    C2219441Bn1.LIZJ(PadScreenShareMobType.CLICK_POP, str2, PadScreenSharePopClickType.ALLOW);
                                    C2218951BmE.LIZLLL.storeBoolean(strRelease, false);
                                    C2218951BmE.LIZ(str2);
                                }
                            }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
                            duxAlertDialogBuilder.show();
                            C2219441Bn1.LIZJ(PadScreenShareMobType.SHOW_POPUP, str2, null);
                            return;
                        }
                        return;
                    }
                    C2218951BmE.LIZ(str2);
                }
            }
        });
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        Config.Builder builder = new Config.Builder();
        builder.setLicensePath("");
        builder.setAppId("1128");
        builder.setProjectId("04e29d9d-f08d-4f47-9163-25f3b42e4639");
        builder.setLocalProtocols("BDLink");
        builder.setDeviceId(TeaAgent.getServerDeviceId());
        builder.setPrivateChannel("searchPad");
        if (strLIZIZ == null) {
            strLIZIZ = "抖音Pad";
        }
        builder.setServiceName(strLIZIZ);
        builder.enableDebug(false);
        Dispatcher.getInstance().runOnByteCastThread(new ARunnableS42S0400000_47(byteCastSink, builder.build(), applicationContext, new IInitListener() { // from class: X.1Bcz
            @Override // com.byted.cast.common.config.IInitListener
            public final /* synthetic */ void onError(int i, String str2) {
                IInitListener.CC.$default$onError(this, i, str2);
            }

            @Override // com.byted.cast.common.config.IInitListener
            public final void onSuccess() {
                C109X.LIZLLL("PadCastController", "pad cast sink init success!!");
            }

            @Override // com.byted.cast.common.config.IInitListener
            public final void onFail(int i, String str2, Exception exc) {
                String message;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pad cast sink init fail!!, errCode = ");
                sb.append(i);
                sb.append(",errMsg = ");
                sb.append(str2);
                sb.append(", e= ");
                if (exc != null) {
                    message = exc.getMessage();
                } else {
                    message = null;
                }
                sb.append(message);
                C109X.LIZIZ("PadCastController", StringBuilderCache.release(sb));
            }
        }, 0));
    }
}
