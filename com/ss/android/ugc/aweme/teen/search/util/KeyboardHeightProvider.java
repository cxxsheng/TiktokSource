package com.ss.android.ugc.aweme.teen.search.util;

import X.C1295300jhd;
import X.InterfaceC1311240k7L;
import android.app.Activity;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.provider.Settings;
import android.view.View;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes22.dex */
public final class KeyboardHeightProvider extends PopupWindow {
    public static final Lazy<Handler> LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(469));
    public static final ArrayList<Function0<Unit>> LJIILJJIL = new ArrayList<>();
    public final Activity LIZ;
    public boolean LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public final TransmitHandler LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public final ArrayList<InterfaceC1311240k7L> LJIIJJI;
    public Function0<Unit> LJIIL;

    public final int LIZIZ() {
        if (RomUtils.isMiuiRom()) {
            try {
                if (Settings.Global.getInt(this.LIZ.getContentResolver(), "force_fsg_nav_bar", 0) == 0) {
                    return ScreenUtils.getNavigationBarHeight(this.LIZ);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.sea.uti.KeyboardHeightProvider", "isMIUIVirtualBarEnable", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return 0;
    }

    public final void LIZ() {
        int i;
        int iCoerceAtLeast;
        Point point = new Point();
        this.LIZ.getWindowManager().getDefaultDisplay().getSize(point);
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(this.LIZJ, rect);
        int i2 = this.LIZ.getResources().getConfiguration().orientation;
        if (C1295300jhd.LIZ() && this.LJIIJ != i2) {
            this.LJIIJ = i2;
            if (this.LJIIIIZZ > 0) {
                int screenHeight = UIUtils.getScreenHeight(this.LIZ);
                int screenWidth = UIUtils.getScreenWidth(this.LIZ);
                if (i2 == 2) {
                    iCoerceAtLeast = RangesKt___RangesKt.coerceAtMost(screenHeight, screenWidth);
                } else {
                    iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(screenHeight, screenWidth);
                }
                this.LJIIIIZZ = (iCoerceAtLeast - LIZIZ()) - UIUtils.getStatusBarHeight(this.LIZ);
                this.LJFF = point.y;
            }
        }
        int iHeight = rect.height() - LIZIZ();
        if (this.LJIIIIZZ > 0 && (i = this.LJFF) > 0 && this.LJI > 0) {
            int i3 = point.y;
            this.LJI = i3;
            int i4 = this.LJIIIZ;
            if (1 > i4 || i4 >= 100 || rect.top != 0) {
                i4 = 0;
            }
            int iMax = Math.max(Math.abs(i - i3) - rect.top, 0);
            int i5 = this.LJIIIIZZ;
            int i6 = ((i5 - iHeight) - iMax) + i4;
            if (i5 > 200 && iHeight != this.LJ) {
                int iMax2 = Math.max(0, i6);
                Iterator<InterfaceC1311240k7L> it = this.LJIIJJI.iterator();
                while (it.hasNext()) {
                    it.next().LIZ(iMax2);
                }
            }
            this.LJ = iHeight;
            return;
        }
        this.LJIIIZ = rect.top;
        this.LJIIIIZZ = iHeight;
        this.LJ = iHeight;
        int i7 = point.y;
        this.LJFF = i7;
        this.LJI = i7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyboardHeightProvider(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LJ = -1;
        this.LJFF = -1;
        this.LJI = -1;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "KeyboardHeightProvider_<init>_mainHandler");
        this.LJII = transmitHandler;
        this.LJIIIIZZ = -1;
        this.LJIIIZ = -1;
        this.LJIIJ = -1;
        this.LJIIJJI = new ArrayList<>();
        this.LJIIL = new ALambdaS859S0100000_28(this, 959);
        setContentView(View.inflate(activity, R.layout.__res_0x7f0d36d9, null));
        this.LIZLLL = activity.findViewById(android.R.id.content);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.fzy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        setSoftInputMode(21);
        setInputMethodMode(1);
        setWidth(0);
        setHeight(-1);
        Function0<Unit> function0 = this.LJIIL;
        if (function0 != null) {
            LJIILJJIL.add(function0);
        }
    }
}
