package com.bytedance.common.utility;

import X.C1285850jSO;
import android.text.TextUtils;
import android.util.Printer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes21.dex */
public final class LooperPrinterUtils {
    public static boolean isInit = false;
    public static int mMaxCount = 5;
    public static PrinterListener sListener;
    public static Printer sOriginPrinter;
    public static PrinterWrapper sPrinterWrapper;

    public interface PrinterListener {
        void onDuration(long j);
    }

    public static void addMessageLogging(Printer printer) {
        com_bytedance_common_utility_LooperPrinterUtils_com_ss_android_ugc_aweme_lancet_LooperPrinterUtilsLancet_addMessageLogging(printer);
    }

    public static List<Printer> getPrinters() {
        PrinterWrapper printerWrapper = sPrinterWrapper;
        if (printerWrapper != null) {
            return printerWrapper.mPrinters;
        }
        return null;
    }

    public static void release() {
        if (!isInit) {
            return;
        }
        isInit = false;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().setMessageLogging(sOriginPrinter);
        sPrinterWrapper = null;
    }

    public static Printer getCurrentPrinter() throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.Looper").getDeclaredField("mLogging");
            declaredField.setAccessible(true);
            return (Printer) declaredField.get(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.LooperPrinterUtils", "gcupri6", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static void init() {
        if (isInit) {
            return;
        }
        isInit = true;
        sPrinterWrapper = new PrinterWrapper();
        Printer currentPrinter = getCurrentPrinter();
        sOriginPrinter = currentPrinter;
        if (currentPrinter != null) {
            sPrinterWrapper.mPrinters.add(currentPrinter);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().setMessageLogging(sPrinterWrapper);
    }

    public static void setMaxCount(int i) {
        mMaxCount = i;
    }

    public static void setPrinterLisnter(PrinterListener printerListener) {
        sListener = printerListener;
    }

    public static void com_bytedance_common_utility_LooperPrinterUtils_com_ss_android_ugc_aweme_lancet_LooperPrinterUtilsLancet_addMessageLogging(Printer printer) {
        C1285850jSO.LJIIIZ(true);
        com_bytedance_common_utility_LooperPrinterUtils__addMessageLogging$___twin___(printer);
    }

    public static void com_bytedance_common_utility_LooperPrinterUtils__addMessageLogging$___twin___(Printer printer) {
        if (printer != null && !sPrinterWrapper.mAddPrinters.contains(printer)) {
            sPrinterWrapper.mAddPrinters.add(printer);
            sPrinterWrapper.haveAdd = true;
        }
    }

    public static void removeMessageLogging(Printer printer) {
        if (printer != null && !sPrinterWrapper.mRemovePrinters.contains(printer)) {
            sPrinterWrapper.mRemovePrinters.add(printer);
            sPrinterWrapper.haveRemove = true;
        }
    }

    public static class PrinterWrapper implements Printer {
        public List<Printer> mPrinters = new ArrayList();
        public List<Printer> mRemovePrinters = new ArrayList();
        public List<Printer> mAddPrinters = new ArrayList();
        public boolean haveRemove = false;
        public boolean haveAdd = false;

        @Override // android.util.Printer
        public void println(String str) {
            long jCurrentTimeMillis;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (LooperPrinterUtils.sListener != null) {
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                jCurrentTimeMillis = 0;
            }
            if (str.charAt(0) == '>' && this.haveAdd) {
                for (Printer printer : this.mAddPrinters) {
                    if (!this.mPrinters.contains(printer)) {
                        this.mPrinters.add(printer);
                    }
                }
                this.mAddPrinters.clear();
                this.haveAdd = false;
            }
            this.mPrinters.size();
            for (Printer printer2 : this.mPrinters) {
                if (printer2 != null) {
                    printer2.println(str);
                }
            }
            if (str.charAt(0) == '<' && this.haveRemove) {
                for (Printer printer3 : this.mRemovePrinters) {
                    this.mPrinters.remove(printer3);
                    this.mAddPrinters.remove(printer3);
                }
                this.mRemovePrinters.clear();
                this.haveRemove = false;
            }
            PrinterListener printerListener = LooperPrinterUtils.sListener;
            if (printerListener != null && jCurrentTimeMillis > 0) {
                printerListener.onDuration(System.currentTimeMillis() - jCurrentTimeMillis);
            }
        }
    }
}
