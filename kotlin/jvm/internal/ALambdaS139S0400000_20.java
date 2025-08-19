package kotlin.jvm.internal;

import X.C112J;
import X.C856360Xbr;
import X.C856370Xbs;
import X.C856460Xc1;
import X.C856470Xc2;
import X.InterfaceC856520Xc7;
import X.InterfaceC856530Xc8;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import android.location.Criteria;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.hook.window.AppWindows;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class ALambdaS139S0400000_20 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    public static void com_bytedance_bpea_entry_api_device_info_BluetoothEntry$Companion$startScanUnsafe$2_1521180565_android_bluetooth_le_BluetoothLeScanner_startScan$0(BluetoothLeScanner bluetoothLeScanner, List list, ScanSettings scanSettings, ScanCallback scanCallback) {
        if (HeliosOptimize.shouldSkip(100025, bluetoothLeScanner)) {
            bluetoothLeScanner.startScan((List<ScanFilter>) list, scanSettings, scanCallback);
            return;
        }
        Object[] objArr = {list, scanSettings, scanCallback};
        if (HeliosOptimize.shouldSkip(100025, bluetoothLeScanner, objArr)) {
            bluetoothLeScanner.startScan((List<ScanFilter>) list, scanSettings, scanCallback);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/util/List;Landroid/bluetooth/le/ScanSettings;Landroid/bluetooth/le/ScanCallback;)V");
        extraInfo.setHashTokenValue(1521180565);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100025, "android/bluetooth/le/BluetoothLeScanner", "startScan", bluetoothLeScanner, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        bluetoothLeScanner.startScan((List<ScanFilter>) list, scanSettings, scanCallback);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS139S0400000_20 aLambdaS139S0400000_20) {
        com_bytedance_bpea_entry_api_device_info_BluetoothEntry$Companion$startScanUnsafe$2_1521180565_android_bluetooth_le_BluetoothLeScanner_startScan$0((BluetoothLeScanner) aLambdaS139S0400000_20.l3, (List) aLambdaS139S0400000_20.l1, (ScanSettings) aLambdaS139S0400000_20.l2, (ScanCallback) aLambdaS139S0400000_20.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS139S0400000_20 aLambdaS139S0400000_20) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LocationLancet_requestSingleUpdate((LocationManager) aLambdaS139S0400000_20.l3, (Criteria) aLambdaS139S0400000_20.l0, (LocationListener) aLambdaS139S0400000_20.l1, (Looper) aLambdaS139S0400000_20.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS139S0400000_20 aLambdaS139S0400000_20) {
        ThreadUtilsKt.runOnMainThread(new ALambdaS545S0200000_20((C112J) aLambdaS139S0400000_20.l0, (C856460Xc1) aLambdaS139S0400000_20.l2, 66));
        ((InterfaceC856520Xc7) aLambdaS139S0400000_20.l1).LIZ((C856370Xbs) aLambdaS139S0400000_20.l3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS139S0400000_20 aLambdaS139S0400000_20) {
        ThreadUtilsKt.runOnMainThread(new ALambdaS545S0200000_20((C112J) aLambdaS139S0400000_20.l0, (C856470Xc2) aLambdaS139S0400000_20.l2, 69));
        ((InterfaceC856530Xc8) aLambdaS139S0400000_20.l1).LIZ((C856360Xbr) aLambdaS139S0400000_20.l3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS139S0400000_20 aLambdaS139S0400000_20) {
        if (((View) aLambdaS139S0400000_20.l0).getViewTreeObserver().isAlive()) {
            ViewTreeObserver viewTreeObserver = ((View) aLambdaS139S0400000_20.l0).getViewTreeObserver();
            final Window window = (Window) aLambdaS139S0400000_20.l2;
            final AppWindows appWindows = (AppWindows) aLambdaS139S0400000_20.l3;
            final View view = (View) aLambdaS139S0400000_20.l0;
            final Object obj = aLambdaS139S0400000_20.l1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0WgA
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    if (!(window.getCallback() instanceof WindowCallbackC1907250zce) && window.getCallback() != null) {
                        Window window2 = window;
                        AppWindows appWindows2 = appWindows;
                        Window.Callback callback = window2.getCallback();
                        Intrinsics.checkNotNullExpressionValue(callback, "getCallback(...)");
                        WindowCallbackC1907250zce windowCallbackC1907250zce = new WindowCallbackC1907250zce(appWindows2, callback, window, view);
                        appWindows.LIZLLL.put(Integer.valueOf(obj.hashCode()), new WeakReference<>(windowCallbackC1907250zce));
                        window2.setCallback(windowCallbackC1907250zce);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S0400000_20(InterfaceC856520Xc7 interfaceC856520Xc7, C856370Xbs c856370Xbs, C112J c112j, C856460Xc1 c856460Xc1, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC856520Xc7;
        this.l3 = c856370Xbs;
        this.l0 = c112j;
        this.l2 = c856460Xc1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S0400000_20(BluetoothLeScanner bluetoothLeScanner, List list, ScanSettings scanSettings, ScanCallback scanCallback, int i) {
        super(0);
        this.$t = i;
        this.l3 = bluetoothLeScanner;
        this.l1 = list;
        this.l2 = scanSettings;
        this.l0 = scanCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S0400000_20(InterfaceC856530Xc8 interfaceC856530Xc8, C856360Xbr c856360Xbr, C112J c112j, C856470Xc2 c856470Xc2, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC856530Xc8;
        this.l3 = c856360Xbr;
        this.l0 = c112j;
        this.l2 = c856470Xc2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S0400000_20(LocationManager locationManager, Criteria criteria, LocationListener locationListener, Looper looper, int i) {
        super(0);
        this.$t = i;
        this.l3 = locationManager;
        this.l0 = criteria;
        this.l1 = locationListener;
        this.l2 = looper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S0400000_20(View view, Window window, AppWindows appWindows, Object obj, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l2 = window;
        this.l3 = appWindows;
        this.l1 = obj;
    }
}
