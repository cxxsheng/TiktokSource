package com.ss.android.ugc.aweme.share.qrcode.service;

import X.AbstractC20650215kX;
import X.AbstractC20650415kZ;
import X.C1090390eN8;
import X.C1094560eTr;
import X.C20651215kh;
import X.InterfaceC1094340eTV;
import android.app.Activity;
import android.view.ViewGroup;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.share.ShareQrCodeManager;
import com.ss.android.ugc.aweme.share.UgPublishShareService;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.share.qrcode.paramsgroup.ShareQrCodeClickParamsGroup;
import com.ss.android.ugc.aweme.share.qrcode.paramsgroup.ShareQrPublishParamsGroup;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class UgPublishShareServiceImpl implements UgPublishShareService {
    public static volatile UgPublishShareServiceImpl LIZ;

    public static UgPublishShareServiceImpl LJ() {
        if (LIZ == null) {
            synchronized (UgPublishShareServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new UgPublishShareServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.share.UgPublishShareService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.share.UgPublishShareService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.share.UgPublishShareService
    public final int LIZJ() {
        ShareQrCodeClickParamsGroup.INSTANCE.getClass();
        return 1 % ShareQrCodeClickParamsGroup.LIZ.size();
    }

    public static UgPublishShareService LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(UgPublishShareService.class, false);
        if (serviceFromMap != null) {
            return (UgPublishShareService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.share.UgPublishShareService
    public final boolean LIZLLL(Activity activity, final AwemeSharePackage sharePackage, List list, final Function1 function1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!(sharePackage instanceof AwemeSharePackage)) {
            if (function1 != null) {
                function1.invoke(2);
                return false;
            }
            return false;
        }
        sharePackage.getExtras().putString(ExtraKey.enterFrom.getValue(), "homepage_familiar");
        sharePackage.getExtras().putString("platform_im", "chat_publish");
        sharePackage.getExtras().putString("enter_method", "share_after_publish");
        final ShareQrPublishParamsGroup shareQrPublishParamsGroup = ShareQrPublishParamsGroup.INSTANCE;
        QrShowInfo qrShowInfoLJIIL = shareQrPublishParamsGroup.LJIIL(activity, sharePackage);
        C20651215kh c20651215kh = new C20651215kh(new AbstractC20650415kZ() { // from class: com.ss.android.ugc.aweme.share.qrcode.service.UgPublishShareServiceImpl$shareAfterPublish$bindViewListener$1
            @Override // X.AbstractC20650415kZ
            public final ViewGroup LIZIZ(ShareQrcodeConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return shareQrPublishParamsGroup.LJIILJJIL(config, sharePackage);
            }

            @Override // X.AbstractC20650415kZ
            public final ViewGroup LIZJ(ShareQrcodeConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return shareQrPublishParamsGroup.LJIILL(config, sharePackage);
            }

            @Override // X.AbstractC20650415kZ
            public final void LJ(ShareQrcodeConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
                ShareQrPublishParamsGroup shareQrPublishParamsGroup2 = shareQrPublishParamsGroup;
                SharePackage sharePackage2 = sharePackage;
                final Function1<Integer, Unit> function12 = function1;
                shareQrPublishParamsGroup2.LJJ(config, new C1090390eN8() { // from class: X.0eTU
                    @Override // X.C1090390eN8
                    public final void LIZJ() {
                        Function1<Integer, Unit> function13 = function12;
                        if (function13 != null) {
                            function13.invoke(0);
                        }
                    }

                    @Override // X.C1090390eN8
                    public final void LIZLLL() {
                        Function1<Integer, Unit> function13 = function12;
                        if (function13 != null) {
                            function13.invoke(2);
                        }
                    }
                }, sharePackage2);
                InterfaceC1094340eTV dialog = config.getDymModel().getDialog();
                if (dialog != null) {
                    final Function1<Integer, Unit> function13 = function1;
                    dialog.setDismissListener(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.share.qrcode.service.UgPublishShareServiceImpl$shareAfterPublish$bindViewListener$1$startShare$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            Function1<Integer, Unit> function14 = function13;
                            if (function14 != null) {
                                function14.invoke(1);
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
        });
        c20651215kh.LIZIZ = CommandServiceImpl.LIZJ().LIZIZ(sharePackage.a);
        c20651215kh.LIZIZ(shareQrPublishParamsGroup.LJIIIIZZ(sharePackage));
        c20651215kh.LIZLLL(shareQrPublishParamsGroup.LJIIJ(sharePackage));
        c20651215kh.LIZJ(qrShowInfoLJIIL);
        c20651215kh.LIZ(activity);
        c20651215kh.LJIIJ = sharePackage.getIdentifier();
        c20651215kh.LJIIJJI = sharePackage.getExtras().getString("enter_from");
        c20651215kh.LJI = Integer.valueOf(1 % C1094560eTr.LIZ.size());
        final ShareQrcodeConfig shareQrcodeConfig = new ShareQrcodeConfig(c20651215kh);
        Map<String, Object> map = shareQrcodeConfig.LJII;
        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type java.lang.Object");
        map.put("ImList", list);
        ShareQrCodeManager.LIZIZ(shareQrcodeConfig, new AbstractC20650215kX() { // from class: X.0eTG
            @Override // X.AbstractC20650215kX
            public final void LIZ(int i, boolean z) {
                shareQrPublishParamsGroup.LJIJJLI(shareQrcodeConfig, i, z, sharePackage);
            }

            @Override // X.AbstractC20650215kX
            public final void LIZIZ(int i, boolean z) {
                shareQrPublishParamsGroup.LJIL(shareQrcodeConfig, i, z, sharePackage);
            }
        });
        return true;
    }
}
