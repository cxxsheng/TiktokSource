package com.bytedance.bdlocation.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.Parcel;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.monitor.LocationMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

/* loaded from: classes41.dex */
public class DimLocationCheckUtil {
    public static volatile int sDimLocationState = -5;

    public static int getDimLocationState() {
        return sDimLocationState;
    }

    public interface IMessenger extends IInterface {
        void handleMessage(Message message);

        public static abstract class Stub extends Binder implements IMessenger {
            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this;
            }

            public Stub() {
                attachInterface(this, "com.android.internal.app.IMessenger");
            }

            @Override // android.os.Binder
            public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
                Message message;
                try {
                    if (i == 1) {
                        parcel.enforceInterface("com.android.internal.app.IMessenger");
                        if (parcel.readInt() != 0) {
                            message = (Message) Message.CREATOR.createFromParcel(parcel);
                        } else {
                            message = null;
                        }
                        handleMessage(message);
                        return true;
                    }
                    if (i != 1598968902) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    parcel2.writeString("com.android.internal.app.IMessenger");
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bdl.ut.DimLocationCheckUtil$IMessenger$Stub", "onTransact", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onTransact error:");
                    sb.append(e.toString());
                    Logger.e(StringBuilderCache.release(sb));
                    return true;
                }
            }
        }
    }

    public static void setDimLocationState(int i) {
        sDimLocationState = i;
    }

    public static void startGetVivoDimLocation(Context context) {
        if (context == null) {
            Logger.i("startGetVivoDimLocation context = null");
            return;
        }
        if (!LocationUtil.isTargetBrand("vivo")) {
            Logger.i("startGetVivoDimLocation isTargetBrand:false");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), Uri.parse("content://com.vivo.permissionmanager.provider.permission/fuzzy_location_apps"), new String[]{Constants.PACKAGE_NAME, "selected_fuzzy"}, "package_name=?", new String[]{context.getPackageName()}, null);
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
                Logger.i("startGetVivoDimLocation cursor = null");
                setDimLocationState(-1);
                dimLocationCheckMonitorUpload("vivo", -1, jCurrentTimeMillis, null);
                return;
            }
            while (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(0) != null && cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(1) == 1) {
                    Logger.i("startGetVivoDimLocation true");
                    setDimLocationState(1);
                    dimLocationCheckMonitorUpload("vivo", 1, jCurrentTimeMillis, null);
                    return;
                }
            }
            Logger.i("startGetVivoDimLocation false");
            setDimLocationState(0);
            dimLocationCheckMonitorUpload("vivo", 0, jCurrentTimeMillis, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.ut.DimLocationCheckUtil", "startGetVivoDimLocation", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startGetVivoDimLocation error:");
            sb.append(e.toString());
            Logger.e(StringBuilderCache.release(sb));
            setDimLocationState(-1);
            dimLocationCheckMonitorUpload("vivo", -1, jCurrentTimeMillis, e);
        }
    }

    public static void startGetXiaomiDimLocation(Context context) {
        if (context == null) {
            Logger.i("startGetXiaomiDimLocation context = null");
            return;
        }
        if (!LocationUtil.isTargetBrand("xiaomi")) {
            Logger.i("startGetXiaomiDimLocation isTargetBrand:false");
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
            if (((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("getInt", String.class, Integer.TYPE), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"ro.miui.ui.version.code", 0})).intValue() < 11) {
                setDimLocationState(-4);
                dimLocationCheckMonitorUpload("xiaomi", -4, jCurrentTimeMillis, null);
                return;
            }
            ContentResolver contentResolver = context.getContentResolver();
            Uri uri = Uri.parse("content://com.lbe.security.miui.autostartmgr");
            Bundle bundle = new Bundle();
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            IMessenger.Stub stub = new IMessenger.Stub() { // from class: com.bytedance.bdlocation.utils.DimLocationCheckUtil.1
                @Override // com.bytedance.bdlocation.utils.DimLocationCheckUtil.IMessenger
                public void handleMessage(Message message) throws JSONException {
                    if (message == null) {
                        Logger.i("xiaomi callback message = null");
                        DimLocationCheckUtil.setDimLocationState(-1);
                        countDownLatch.countDown();
                        DimLocationCheckUtil.dimLocationCheckMonitorUpload("xiaomi", -1, jCurrentTimeMillis, null);
                        return;
                    }
                    DimLocationCheckUtil.setDimLocationState(message.arg1);
                    countDownLatch.countDown();
                    DimLocationCheckUtil.dimLocationCheckMonitorUpload("xiaomi", message.arg1, jCurrentTimeMillis, null);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("xiaomi callback Xiaomi DimLocationState: ");
                    sb.append(DimLocationCheckUtil.sDimLocationState);
                    Logger.i(StringBuilderCache.release(sb));
                }
            };
            stub.asBinder();
            bundle.putBinder("callback", stub);
            GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(contentResolver, uri, "queryLocationState", null, bundle);
            try {
                countDownLatch.await(2000L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.ut.DimLocationCheckUtil", "startGetXiaomiDimLocation", "java/lang/InterruptedException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startGetXiaomiDimLocation InterruptedException:");
                sb.append(e.toString());
                Logger.e(StringBuilderCache.release(sb));
                setDimLocationState(-1);
                dimLocationCheckMonitorUpload("xiaomi", -1, jCurrentTimeMillis, e);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bdl.ut.DimLocationCheckUtil", "startGetXiaomiDimLocation", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("startGetXiaomiDimLocation Exception:");
            sb2.append(e2.toString());
            Logger.e(StringBuilderCache.release(sb2));
            setDimLocationState(-1);
            dimLocationCheckMonitorUpload("xiaomi", -1, jCurrentTimeMillis, e2);
        }
    }

    public static void dimLocationCheckMonitorUpload(String str, int i, long j, Throwable th) throws JSONException {
        LocationMonitor.dimLocationCheckMonitor(str, i, System.currentTimeMillis() - j, th);
    }
}
