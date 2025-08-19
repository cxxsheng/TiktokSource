package com.ss.android.ugc.aweme.hotspot.share;

import X.C0G8J;
import X.C1008460cEz;
import X.C20701515so;
import X.C824950WHq;
import X.C824960WHr;
import X.C824970WHs;
import X.C824980WHt;
import X.CallableC20678715p8;
import X.InterfaceC1094210eTI;
import X.InterfaceC20701415sn;
import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.BusinessQRShareDialog;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.hotspot.HotspotQRShareDialog;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes38.dex */
public final class HotspotShareAbility implements InterfaceC20701415sn {
    public final View LIZ;
    public final Activity LIZIZ;
    public final ShareInfo LIZJ;
    public final HashMap<String, Object> LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final CountDownLatch LJI;
    public int LJII;
    public Bitmap LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;

    @Override // X.InterfaceC20701415sn
    public final CountDownLatch LIZ() {
        return this.LJI;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI() {
        /*
            Method dump skipped, instructions count: 811
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.share.HotspotShareAbility.LJI():boolean");
    }

    public static View LJ(ViewPager viewPager) {
        Object next;
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewPager, iArr);
        Iterator<View> it = new C824980WHt(viewPager).iterator();
        while (true) {
            C824970WHs c824970WHs = (C824970WHs) it;
            if (c824970WHs.hasNext()) {
                next = c824970WHs.next();
                int[] iArr2 = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen((View) next, iArr2);
                if (iArr2[0] == iArr[0]) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (View) next;
    }

    @Override // X.InterfaceC20701415sn
    public final void LIZIZ(C20701515so qrCodePresenter) {
        Intrinsics.checkNotNullParameter(qrCodePresenter, "qrCodePresenter");
        String str = this.LJ;
        String str2 = this.LJFF;
        C0G8J c0g8j = (C0G8J) qrCodePresenter.a;
        c0g8j.getClass();
        C1008460cEz.LIZIZ().LIZ(c0g8j.a, new CallableC20678715p8(10, str, str2), 0);
    }

    public static Object LIZLLL(View view, Class cls) {
        Object objLIZLLL;
        if (view == null) {
            return null;
        }
        if (cls.isInstance(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            Iterator<View> it = new C824960WHr((ViewGroup) view).iterator();
            do {
                C824950WHq c824950WHq = (C824950WHq) it;
                if (c824950WHq.hasNext()) {
                    objLIZLLL = LIZLLL((View) c824950WHq.next(), cls);
                }
            } while (objLIZLLL == null);
            return objLIZLLL;
        }
        return null;
    }

    @Override // X.InterfaceC20701415sn
    public final BusinessQRShareDialog LIZJ(QRCodeInfo qRCodeInfo, InterfaceC1094210eTI channel) {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(channel, "channel");
        int[] screenSize = ScreenUtils.getScreenSize();
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(screenSize[0], screenSize[1], Bitmap.Config.RGB_565);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Activity activity = this.LIZIZ;
        Bitmap bitmap = this.LJIIIIZZ;
        if (bitmap != null) {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = bitmap;
        }
        int i = this.LJII;
        String strKey = channel.key();
        String str = this.LJ;
        if (str != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
        } else {
            intOrNull = null;
        }
        return new HotspotQRShareDialog(activity, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, qRCodeInfo, i, strKey, intOrNull);
    }

    public final View LJFF(View view, String str) {
        Object objCreateFailure;
        Object obj = null;
        try {
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke((Method) this.LJIIJJI.getValue(), view, new Object[]{str});
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof View) {
                objCreateFailure = (View) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.sha.hot27", "finvbna", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null) {
            obj = objCreateFailure;
        }
        return (View) obj;
    }

    public HotspotShareAbility(View rootView, Activity activity, ShareInfo shareInfo, HashMap<String, Object> extraMap) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shareInfo, "shareInfo");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        this.LIZ = rootView;
        this.LIZIZ = activity;
        this.LIZJ = shareInfo;
        this.LIZLLL = extraMap;
        this.LJ = FormatExtensionKtKt.getString(extraMap, "type");
        this.LJFF = FormatExtensionKtKt.getString(extraMap, "edition_uid");
        this.LJI = new CountDownLatch(2);
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 283));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 284));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(118));
    }
}
