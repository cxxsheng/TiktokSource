package com.ss.android.ugc.aweme.compliance.business.statistics;

import X.C18OE;
import Y.AConsumerS131S0100000_44;
import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.BuildEntry;
import com.bytedance.bpea.entry.api.device.info.SettingsEntry;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;
import com.bytedance.bpea.entry.api.device.info.WifiInfoEntry;
import com.bytedance.bpea.entry.api.device.info.WifiManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.base.Oaid;
import com.ss.android.ugc.aweme.compliance.business.statistics.GetDeviceIdQueryStatsMethod;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.utils.DateUtils;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS517S0200000_44;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class GetDeviceIdQueryStatsMethod extends BaseCommonJavaMethod {
    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final String LJIIIIZZ() {
        String strLJIIJ;
        int i = Build.VERSION.SDK_INT;
        if (i > 28) {
            return "";
        }
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (ContextCompat.checkSelfPermission(applicationContext, "android.permission.READ_PHONE_STATE") != 0) {
            return "";
        }
        Object systemService = applicationContext.getSystemService("phone");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        TelephonyManager telephonyManager = (TelephonyManager) systemService;
        TelephonyManagerEntry.Companion companion = TelephonyManagerEntry.Companion;
        TokenCert.Companion companion2 = TokenCert.Companion;
        String deviceId = companion.getDeviceId(telephonyManager, companion2.with("bpea-privacy_getDeviceId_for_query_stats"));
        if (!TextUtils.isEmpty(deviceId)) {
            String strLJIIJ2 = LJIIJ(deviceId);
            if (strLJIIJ2 == null) {
                return "";
            }
            return strLJIIJ2;
        }
        if (i >= 26) {
            String imei = companion.getImei(telephonyManager, companion2.with("bpea-privacy_getImei_for_query_stats"));
            if (!TextUtils.isEmpty(imei)) {
                String strLJIIJ3 = LJIIJ(imei);
                if (strLJIIJ3 == null) {
                    return "";
                }
                return strLJIIJ3;
            }
            String meid = companion.getMeid(telephonyManager, companion2.with("bpea-privacy_getMeid_for_query_stats"));
            if (!TextUtils.isEmpty(meid) && (strLJIIJ = LJIIJ(meid)) != null) {
                return strLJIIJ;
            }
        }
        return "";
    }

    public GetDeviceIdQueryStatsMethod(IESJsBridge iESJsBridge) {
        super(iESJsBridge);
    }

    public final String LJIIJ(String str) {
        String strRelease = "";
        if (str == null || str.length() <= 4) {
            return "";
        }
        for (int i = 0; i <= str.length() - 4; i++) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append('*');
            strRelease = StringBuilderCache.release(sb);
        }
        return StringsKt__StringsKt.replaceRange((CharSequence) str, 2, str.length() - 2, (CharSequence) strRelease).toString();
    }

    public final String LJIIIZ(int i) {
        String macAddress;
        switch (i) {
            case 0:
                return LJIIIIZZ();
            case 1:
                return LJIIJ(Oaid.instance(AppContextManager.INSTANCE.getApplicationContext()).getOaidId());
            case 2:
                Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("wifi");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
                WifiManager wifiManager = (WifiManager) systemService;
                try {
                    WifiManagerEntry.Companion companion = WifiManagerEntry.Companion;
                    TokenCert.Companion companion2 = TokenCert.Companion;
                    WifiInfo connectionInfo = companion.getConnectionInfo(wifiManager, companion2.with("bpea-privacy_getConnectionInfo_for_query_stats"));
                    if (connectionInfo != null) {
                        macAddress = WifiInfoEntry.Companion.getMacAddress(connectionInfo, companion2.with("bpea-privacy_getMacAddr_for_query_stats"));
                    } else {
                        macAddress = null;
                    }
                    return LJIIJ(macAddress);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.sta1.get1", "gmacadd8", "java/lang/Exception", ProfileManager.VERSION);
                    return "";
                }
            case 3:
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                if (ContextCompat.checkSelfPermission(applicationContext, "android.permission.READ_PHONE_STATE") != 0) {
                    return "";
                }
                try {
                    Object systemService2 = applicationContext.getSystemService("phone");
                    Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                    return LJIIJ(TelephonyManagerEntry.Companion.getSimSerialNumber((TelephonyManager) systemService2, TokenCert.Companion.with("bpea-privacy_getIccId_for_query_stats")));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com6.bu.sta1.get1", "gccid", "java/lang/Exception", ProfileManager.VERSION);
                    return "";
                }
            case 4:
                Context applicationContext2 = AppContextManager.INSTANCE.getApplicationContext();
                if (ContextCompat.checkSelfPermission(applicationContext2, "android.permission.READ_PHONE_STATE") != 0) {
                    return "";
                }
                try {
                    Object systemService3 = applicationContext2.getSystemService("phone");
                    Intrinsics.checkNotNull(systemService3, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                    return LJIIJ(TelephonyManagerEntry.Companion.getMeid((TelephonyManager) systemService3, TokenCert.Companion.with("bpea-privacy_getMeid_for_query_stats")));
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com6.bu.sta1.get1", "gmeid", "java/lang/Exception", ProfileManager.VERSION);
                    return "";
                }
            case 5:
                try {
                    return LJIIJ(BuildEntry.Companion.getSerial(TokenCert.Companion.with("bpea-privacy_getSn_for_query_stats")));
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com6.bu.sta1.get1", "gsn", "java/lang/Exception", ProfileManager.VERSION);
                    return "";
                }
            case 6:
                try {
                    return LJIIJ(SettingsEntry.Companion.getAndroidId(AppContextManager.INSTANCE.getApplicationContext(), TokenCert.Companion.with("bpea-privacy_getAndroidId_for_query_stats")));
                } catch (Exception e5) {
                    CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.com6.bu.sta1.get1", "ganid", "java/lang/Exception", ProfileManager.VERSION);
                    return "";
                }
            case 7:
            default:
                return "";
            case 8:
                Context applicationContext3 = AppContextManager.INSTANCE.getApplicationContext();
                if (ContextCompat.checkSelfPermission(applicationContext3, "android.permission.READ_PHONE_STATE") != 0) {
                    return "";
                }
                try {
                    Object systemService4 = applicationContext3.getSystemService("phone");
                    Intrinsics.checkNotNull(systemService4, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                    return LJIIJ(TelephonyManagerEntry.Companion.getSubscriberId((TelephonyManager) systemService4, TokenCert.Companion.with("bpea-privacy_getImsi_for_query_stats")));
                } catch (Exception e6) {
                    CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.com6.bu.sta1.get1", "gimsi", "java/lang/Exception", ProfileManager.VERSION);
                    return "";
                }
        }
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
        if (jSONObject != null) {
            if (jSONObject.has("date_limit")) {
                final int i = JSONObjectProtectorUtils.getInt(jSONObject, "date_limit");
                new Observable<ArrayList<C18OE>>(i) { // from class: X.18lo
                    public final int a;

                    @Override // io.reactivex.Observable
                    public final void subscribeActual(Observer<? super ArrayList<C18OE>> observer) {
                        try {
                            List<C1785860wSr> listLIZJ = C1786620wU5.LIZ.LIZJ(this.a);
                            if (listLIZJ != null) {
                                GetDeviceIdQueryStatsMethod getDeviceIdQueryStatsMethod = this.b;
                                SparseArray sparseArray = new SparseArray();
                                for (C1785860wSr c1785860wSr : listLIZJ) {
                                    C18OE c18oe = (C18OE) sparseArray.get(c1785860wSr.LIZIZ);
                                    if (c18oe != null) {
                                        c18oe.LIZJ += c1785860wSr.LIZJ;
                                    } else {
                                        int i2 = c1785860wSr.LIZIZ;
                                        sparseArray.append(i2, new C18OE(i2, c1785860wSr.LIZJ, ""));
                                    }
                                }
                                ArrayList arrayList = new ArrayList(sparseArray.size());
                                int i3 = 0;
                                do {
                                    C18OE c18oe2 = (C18OE) sparseArray.get(i3);
                                    if (c18oe2 != null) {
                                        String strLJIIIZ = getDeviceIdQueryStatsMethod.LJIIIZ(i3);
                                        if (strLJIIIZ == null) {
                                            strLJIIIZ = "";
                                        }
                                        c18oe2.LIZIZ = strLJIIIZ;
                                    } else {
                                        String strLJIIIZ2 = getDeviceIdQueryStatsMethod.LJIIIZ(i3);
                                        if (strLJIIIZ2 == null) {
                                            strLJIIIZ2 = "";
                                        }
                                        c18oe2 = new C18OE(i3, 0, strLJIIIZ2);
                                    }
                                    arrayList.add(c18oe2);
                                    i3++;
                                } while (i3 <= 8);
                                if (observer != null) {
                                    observer.onNext(arrayList);
                                } else {
                                    return;
                                }
                            } else if (observer == null) {
                                return;
                            }
                            observer.onComplete();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.sta1.get44", "sub1act3", "java/lang/Exception", ProfileManager.VERSION);
                            if (observer != null) {
                                observer.onError(e);
                            }
                        }
                    }

                    {
                        this.a = i;
                    }
                }.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS517S0200000_44(this, iReturn, 18), 31), new AConsumerS131S0100000_44((Function1) new ALambdaS908S0100000_24(iReturn, 376), 31));
            } else {
                new Observable<Integer>() { // from class: X.18lq
                    @Override // io.reactivex.Observable
                    public final void subscribeActual(Observer<? super Integer> observer) {
                        int iLIZIZ;
                        try {
                            C1786610wU4 c1786610wU4 = C1786620wU5.LIZ;
                            synchronized (c1786610wU4) {
                                C561410LtI c561410LtILJ = DateUtils.LJ();
                                Intrinsics.checkNotNullExpressionValue(c561410LtILJ, "getYesterdayStartAndEndTime(...)");
                                iLIZIZ = c1786610wU4.LIZIZ(c561410LtILJ.LIZ);
                            }
                            if (observer != null) {
                                observer.onNext(Integer.valueOf(iLIZIZ));
                                observer.onComplete();
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.sta1.get126", "sub1act3", "java/lang/Exception", ProfileManager.VERSION);
                            if (observer != null) {
                                observer.onError(e);
                            }
                        }
                    }
                }.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS485S0200000_12(this, iReturn, 73), 31), new AConsumerS131S0100000_44((Function1) new ALambdaS908S0100000_24(iReturn, 375), 31));
            }
        }
    }
}
