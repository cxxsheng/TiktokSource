package com.ss.android.ugc.aweme.xiaoyi;

import X.C199926134f;
import X.C439140H3t;
import X.InterfaceC20031013Iz;
import Y.ACallableS133S0200000_40;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class CardLifecycleReceiver extends BroadcastReceiver {
    public static InterfaceC20031013Iz LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public final DonationCenterImpl LIZ = DonationCenterImpl.a;
    public AsyncContext _async_context;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public static boolean LIZIZ(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iHashCode = str.hashCode();
        if (iHashCode != -1533489387) {
            if (iHashCode != -1533287124) {
                if (iHashCode == -250842312 && str.equals("onCardUpdate")) {
                    if (jCurrentTimeMillis - LIZJ < 30000) {
                        C439140H3t.LIZ(AFLambdaS338S0000000_40.get$arr$(907));
                        return true;
                    }
                    LIZJ = jCurrentTimeMillis;
                    return false;
                }
            } else if (str.equals("onCardShow")) {
                if (jCurrentTimeMillis - LIZLLL < PageSessionHandleDelay.DEFAULT) {
                    C439140H3t.LIZ(AFLambdaS338S0000000_40.get$arr$(908));
                    return true;
                }
                LIZLLL = jCurrentTimeMillis;
                return false;
            }
        } else if (str.equals("onCardLoad")) {
            if (jCurrentTimeMillis - LJ < 30000) {
                C439140H3t.LIZ(AFLambdaS338S0000000_40.get$arr$(909));
                return true;
            }
            LJ = jCurrentTimeMillis;
            return false;
        }
        C439140H3t.LIZ(new ALambdaS105S1000000_7(str, 97));
        return false;
    }

    public final void LIZ(Context context, final Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        C439140H3t.LIZ(AFLambdaS338S0000000_40.get$arr$(910));
        if (context != null && intent != null && intent.getBooleanExtra("flag_donation_card", false)) {
            if (LIZIZ != null) {
                Task.callInBackground(new ACallableS133S0200000_40(intent, this, 4));
                return;
            }
            C439140H3t.LIZ(AFLambdaS338S0000000_40.get$arr$(911));
            ServiceConnection serviceConnection = new ServiceConnection() { // from class: com.ss.android.ugc.aweme.xiaoyi.CardLifecycleReceiver.onReceive.3
                public AsyncContext _async_context;

                @Override // android.content.ServiceConnection
                public final void onBindingDied(ComponentName componentName) {
                    C439140H3t.LIZ(AFLambdaS338S0000000_40.get$arr$(912));
                    CardLifecycleReceiver.LIZIZ = null;
                }

                @Override // android.content.ServiceConnection
                public final void onNullBinding(ComponentName componentName) {
                    C439140H3t.LIZ(AFLambdaS338S0000000_40.get$arr$(913));
                    CardLifecycleReceiver.LIZIZ = null;
                }

                @Override // android.content.ServiceConnection
                public final void onServiceDisconnected(ComponentName componentName) {
                    C439140H3t.LIZ(AFLambdaS338S0000000_40.get$arr$(915));
                    CardLifecycleReceiver.LIZIZ = null;
                }

                @Override // android.content.ServiceConnection
                public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
                    InterfaceC20031013Iz interfaceC20031013Iz;
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        C439140H3t.LIZ(AFLambdaS338S0000000_40.get$arr$(914));
                        if (iBinder == null) {
                            interfaceC20031013Iz = null;
                        } else {
                            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ss.android.ugc.aweme.performance.opt.CardLifecycleInterface");
                            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC20031013Iz)) {
                                interfaceC20031013Iz = (InterfaceC20031013Iz) iInterfaceQueryLocalInterface;
                            } else {
                                interfaceC20031013Iz = new InterfaceC20031013Iz(iBinder) { // from class: X.13J6
                                    public final IBinder a;

                                    @Override // android.os.IInterface
                                    public final IBinder asBinder() {
                                        return this.a;
                                    }

                                    {
                                        this.a = iBinder;
                                    }

                                    @Override // X.InterfaceC20031013Iz
                                    public final void LLIIIJ(String str) {
                                        Parcel parcelObtain = Parcel.obtain();
                                        Parcel parcelObtain2 = Parcel.obtain();
                                        try {
                                            parcelObtain.writeInterfaceToken("com.ss.android.ugc.aweme.performance.opt.CardLifecycleInterface");
                                            parcelObtain.writeString(str);
                                            this.a.transact(1, parcelObtain, parcelObtain2, 0);
                                            parcelObtain2.readException();
                                        } finally {
                                            parcelObtain2.recycle();
                                            parcelObtain.recycle();
                                        }
                                    }

                                    @Override // X.InterfaceC20031013Iz
                                    public final void LLIIJI(String str) {
                                        Parcel parcelObtain = Parcel.obtain();
                                        Parcel parcelObtain2 = Parcel.obtain();
                                        try {
                                            parcelObtain.writeInterfaceToken("com.ss.android.ugc.aweme.performance.opt.CardLifecycleInterface");
                                            parcelObtain.writeString(str);
                                            this.a.transact(2, parcelObtain, parcelObtain2, 0);
                                            parcelObtain2.readException();
                                        } finally {
                                            parcelObtain2.recycle();
                                            parcelObtain.recycle();
                                        }
                                    }
                                };
                            }
                        }
                        CardLifecycleReceiver.LIZIZ = interfaceC20031013Iz;
                        CardLifecycleReceiver cardLifecycleReceiver = this;
                        Intent intent2 = intent;
                        cardLifecycleReceiver.getClass();
                        Task.callInBackground(new ACallableS133S0200000_40(intent2, cardLifecycleReceiver, 4));
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }
            };
            Context applicationContext = context.getApplicationContext();
            Intent intent2 = new Intent();
            intent2.setClassName("com.ss.hmos.ugc.aweme", "com.ss.hmos.ugc.aweme.lib.remote.UpdateServiceShellService");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(applicationContext, intent2, serviceConnection, 0);
        }
    }

    public static void LIZJ(String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strLJI = C199926134f.LJI("xiaoyi_show_info_store_key", "");
        List arrayList = new ArrayList();
        if (!Intrinsics.areEqual(strLJI, "")) {
            Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), strLJI, new TypeToken<List<Pair<? extends Long, ? extends String>>>() { // from class: X.01Rj
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            arrayList = (List) objFromJson;
        }
        arrayList.add(new Pair(Long.valueOf(jCurrentTimeMillis), str));
        arrayList.add(new Pair(Long.valueOf(7200000 + jCurrentTimeMillis), str));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("show_data", str2);
        jSONObject.put("timestamp", jCurrentTimeMillis);
        jSONObject.put("show_type", str);
        String json = GsonProtectorUtils.toJson(new Gson(), arrayList);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C199926134f.LJIILIIL("xiaoyi_show_info_store_key", json);
        String json2 = GsonProtectorUtils.toJson(new Gson(), jSONObject);
        Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
        C199926134f.LJIILIIL("xiaoyi_show_report_store_key", json2);
        C199926134f.LJIIIZ("xiaoyi_card_already_shown", true);
    }
}
