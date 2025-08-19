package com.bytedance.bdp.appbase.base.utils;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Build;
import android.os.PowerManager;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BatteryUtil {
    public static final BatteryUtil INSTANCE = new BatteryUtil();

    public static final class BatteryProperties {
        public final Context LIZ;
        public final Intent LIZIZ;

        public final int getHealth() {
            Intent intent = this.LIZIZ;
            if (intent == null) {
                return 1;
            }
            return intent.getIntExtra("health", 1);
        }

        public final boolean getPresent() {
            Intent intent = this.LIZIZ;
            if (intent == null) {
                return true;
            }
            return intent.getBooleanExtra("present", true);
        }

        public final int getStatus() {
            Intent intent = this.LIZIZ;
            if (intent == null) {
                return 1;
            }
            return intent.getIntExtra("status", 1);
        }

        public final String getTechnology() {
            Intent intent = this.LIZIZ;
            if (intent != null) {
                return intent.getStringExtra("technology");
            }
            return null;
        }

        public final int getTemperature() {
            Intent intent = this.LIZIZ;
            if (intent == null) {
                return Integer.MIN_VALUE;
            }
            return intent.getIntExtra("temperature", Integer.MIN_VALUE);
        }

        public final int getVoltage() {
            Intent intent = this.LIZIZ;
            if (intent == null) {
                return -1;
            }
            return intent.getIntExtra("voltage", -1);
        }

        public final boolean getBatteryLow() {
            boolean z = true;
            if (Build.VERSION.SDK_INT >= 28) {
                Intent intent = this.LIZIZ;
                if (intent != null) {
                    if (getCapacity() > 15.0d) {
                        z = false;
                    }
                    return intent.getBooleanExtra("battery_low", z);
                }
                if (getCapacity() <= 15.0d) {
                    return true;
                }
                return false;
            }
            if (getCapacity() <= 15.0d) {
                return true;
            }
            return false;
        }

        public final int getCurrentThermalStatus() {
            int currentThermalStatus = -1;
            if (Build.VERSION.SDK_INT >= 29) {
                try {
                    currentThermalStatus = ((PowerManager) this.LIZ.getSystemService(PowerManager.class)).getCurrentThermalStatus();
                    return currentThermalStatus;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.bat2", "gcuthe3sta", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("BatteryUtil", e);
                }
            }
            return currentThermalStatus;
        }

        public final double getCapacity() {
            int intExtra;
            try {
                return ((BatteryManager) this.LIZ.getSystemService(BatteryManager.class)).getIntProperty(4);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.bat2", "gcap3", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("BatteryUtil", e);
                Intent intent = this.LIZIZ;
                int intExtra2 = -1;
                if (intent != null) {
                    intExtra = intent.getIntExtra("level", -1);
                } else {
                    intExtra = -1;
                }
                double d = intExtra * 100.0d;
                Intent intent2 = this.LIZIZ;
                if (intent2 != null) {
                    intExtra2 = intent2.getIntExtra("scale", -1);
                }
                double d2 = d / intExtra2;
                if (Double.isNaN(d2) || (!Double.isInfinite(d2) && !Double.isNaN(d2))) {
                    return -1.0d;
                }
                return d2;
            }
        }

        public final long getEnergyCounter() {
            int intProperty;
            try {
                long longProperty = ((BatteryManager) this.LIZ.getSystemService(BatteryManager.class)).getLongProperty(5);
                if (longProperty == Long.MIN_VALUE) {
                    try {
                        intProperty = ((BatteryManager) this.LIZ.getSystemService(BatteryManager.class)).getIntProperty(1);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.bat2", "gcha11cou2", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("BatteryUtil", e);
                        intProperty = -1;
                    }
                    return intProperty * 1 * getVoltage();
                }
                return longProperty;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.bd.app.ba.ut.bat2", "genecou2", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("BatteryUtil", e2);
                return Long.MIN_VALUE;
            }
        }

        public BatteryProperties(Context mContext) {
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            this.LIZ = mContext;
            this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(mContext.getApplicationContext(), null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        }
    }

    public final BatteryProperties getInstance(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new BatteryProperties(context);
    }
}
