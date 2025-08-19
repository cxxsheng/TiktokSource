package com.ss.android.ugc.aweme.qrcode.presenter;

import X.C055I;
import X.C1882980yzV;
import X.C21327418Rp;
import X.C21327518Rq;
import X.C21327618Rr;
import X.C2177111A2g;
import X.C2360111HKc;
import X.C2360451HLk;
import X.InterfaceC2360521HLr;
import X.InterfaceC2360561HLv;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.poi.PoiABTestServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.qrcode.utils.ScanLoggerImpl;
import com.ss.android.ugc.aweme.qrcode.view.QRCodeScanActivity;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class QrCodeScanImpl implements QrCodeScanService {
    public static QrCodeScanImpl LJIIJJI() {
        return new QrCodeScanImpl();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanService
    public final int LIZLLL() {
        return 23;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanService
    public final Class<?> LJFF() {
        return QRCodeScanActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanService
    public final C055I LJII() {
        return C2360111HKc.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanService
    public final void LJI() {
        PoiServiceImpl.LLJJJJLIIL().LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanService
    public final C21327418Rp LIZ() {
        return C21327618Rr.LIZJ(null, new C21327518Rq());
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanService
    public final void LIZIZ() {
        ShareServiceImpl.LIZIZ().setIsCanShow(false);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanService
    public final boolean LJ() {
        return PoiABTestServiceImpl.LJ().LIZIZ();
    }

    public static QrCodeScanService LJIIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(QrCodeScanService.class, false);
        if (serviceFromMap != null) {
            return (QrCodeScanService) serviceFromMap;
        }
        return new QrCodeScanImpl();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanService
    public final boolean LIZJ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return C1882980yzV.LIZ(enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanService
    public final boolean LJIIJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        NetworkUtils.NetworkType networkTypeFast = NetworkUtils.getNetworkTypeFast(context);
        String str = "";
        if (networkTypeFast != null) {
            try {
                switch (C2177111A2g.LIZ[networkTypeFast.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                        str = "wifi";
                        break;
                    case 4:
                        str = "2g";
                        break;
                    case 5:
                    case 6:
                    case 7:
                        str = "3g";
                        break;
                    case 8:
                        str = "4g";
                        break;
                    case 9:
                        str = "5g";
                        break;
                    case 10:
                        str = "mobile";
                        break;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.pre.qrc12", "isacc2wifi", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return TextUtils.equals(str, "wifi");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanService
    public final InterfaceC2360561HLv LJIIIZ(InterfaceC2360521HLr iScanHandler, IScanView iScanView) {
        Intrinsics.checkNotNullParameter(iScanHandler, "iScanHandler");
        Intrinsics.checkNotNullParameter(iScanView, "iScanView");
        QRCodeScanPresenterV2 qRCodeScanPresenterV2 = new QRCodeScanPresenterV2(null, iScanView, iScanHandler);
        qRCodeScanPresenterV2.LIZLLL = true;
        return qRCodeScanPresenterV2;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanService
    public final void LJIIIIZZ(Context fragmentActivity, PerceptionScanStartParam param, IPerceptionScanCallback callback) {
        FragmentActivity fragmentActivity2;
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C2360451HLk.LIZIZ.getClass();
        ScanLoggerImpl scanLoggerImpl = C2360451HLk.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startScanForResult, scene=");
        sb.append(param.getScene());
        sb.append(", disableAutoJump=");
        sb.append(param.getDisableAutoJump());
        scanLoggerImpl.LIZJ(StringBuilderCache.release(sb));
        if ((fragmentActivity instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) fragmentActivity) != null) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("perception_scan_param", param);
            PerceptionScanProxyFragment perceptionScanProxyFragment = new PerceptionScanProxyFragment();
            perceptionScanProxyFragment.setArguments(bundle);
            perceptionScanProxyFragment.c = callback;
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentActivity2.getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(perceptionScanProxyFragment, "PerceptionScanProxyFragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }
}
