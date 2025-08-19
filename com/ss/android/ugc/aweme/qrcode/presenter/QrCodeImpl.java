package com.ss.android.ugc.aweme.qrcode.presenter;

import X.C013D;
import X.C10876047b;
import X.C20714815ux;
import X.C21327418Rp;
import X.InterfaceC194875115y;
import X.InterfaceC20714515uu;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.interceptor.IInterceptor;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.qrcode.data.ImplicitCodeParserResp;
import com.ss.android.ugc.aweme.qrcode.handler.ScanFrom;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import com.ss.android.ugc.aweme.qrcode.interceptor.ScanRouteInterceptor;
import com.ss.android.ugc.aweme.qrcode.preprocess.GetCodeDataProcessStrategy$doProcessInter$1$implicitCodeParserResp$1;
import com.ss.android.ugc.aweme.qrcode.scanner.DefaultMediaQRCodeScanner;
import com.ss.android.ugc.aweme.qrcode.view.QRCodePermissionActivity;
import com.ss.android.ugc.aweme.qrcode.view.ScanQRCodeActivityV2;
import com.ss.android.ugc.aweme.qrcode.web.ImplicitCodeParser;
import com.ss.android.ugc.aweme.qrcode.web.ImplicitCodeParserApi;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes38.dex */
public final class QrCodeImpl implements IQrCodeService {
    public static volatile QrCodeImpl LIZ;

    public static QrCodeImpl LJIIL() {
        if (LIZ == null) {
            synchronized (QrCodeImpl.class) {
                if (LIZ == null) {
                    LIZ = new QrCodeImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IQrCodeService
    public final Class<? extends Activity> LJII() {
        return QRCodePermissionActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IQrCodeService
    public final int LJIIIZ() {
        if (C013D.LIZ) {
            return R.drawable.__res_0x7f082eb1;
        }
        return R.drawable.__res_0x7f0851e9;
    }

    public static IQrCodeService LJIIJJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IQrCodeService.class, false);
        if (serviceFromMap != null) {
            return (IQrCodeService) serviceFromMap;
        }
        return LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IQrCodeService
    public final List<Object> LJIIIIZZ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new IInterceptor() { // from class: X.0Vpc
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "ScanAndQRCodeRouteInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                Uri uri;
                Uri uri2;
                if (routeIntent != null) {
                    uri = routeIntent.getUri();
                } else {
                    uri = null;
                }
                if (!StringsKt__StringsJVMKt.startsWith$default(String.valueOf(uri), "aweme://aweme/scan", false, 2, null)) {
                    if (routeIntent != null) {
                        uri2 = routeIntent.getUri();
                    } else {
                        uri2 = null;
                    }
                    if (!StringsKt__StringsJVMKt.startsWith$default(String.valueOf(uri2), "snssdk1128://aweme/scan", false, 2, null)) {
                        return false;
                    }
                }
                return true;
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                    return true;
                }
                return false;
            }
        });
        arrayList.add(new ScanRouteInterceptor());
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IQrCodeService
    public final void LJIIJ(Activity activity) {
        ScanQRCodeActivityV2.h4(0, activity);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IQrCodeService
    public final boolean LJFF(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        C20714815ux c20714815ux = new C20714815ux(true);
        String result = scanResult.getResult();
        int i = scanResult.LIZIZ;
        ScanFrom scanFrom = scanResult.LIZJ;
        scanResult.getPageFrom();
        return c20714815ux.LIZJ(result, i, scanFrom);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IQrCodeService
    public final int LIZLLL(String str) {
        if (!TextUtils.isEmpty(str)) {
            str.getClass();
            switch (str.hashCode()) {
                case -1670304842:
                    if (str.equals("template_detail")) {
                        return 71;
                    }
                    break;
                case -677145915:
                    if (str.equals("forward")) {
                        return 19;
                    }
                    break;
                case -400675352:
                    if (str.equals("poilist")) {
                        return 7;
                    }
                    break;
                case -186119313:
                    if (str.equals("bodydancelist")) {
                        return 8;
                    }
                    break;
                case 3322092:
                    if (str.equals("live")) {
                        return 5;
                    }
                    break;
                case 3599307:
                    if (str.equals("user")) {
                        return 4;
                    }
                    break;
                case 104263205:
                    if (str.equals("music")) {
                        return 3;
                    }
                    break;
                case 112202875:
                    if (str.equals(UGCMonitor.TYPE_VIDEO)) {
                        return 1;
                    }
                    break;
                case 1402633315:
                    if (str.equals("challenge")) {
                        return 2;
                    }
                    break;
                case 1948294547:
                    if (str.equals("sticker_detail")) {
                        return 17;
                    }
                    break;
            }
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IQrCodeService
    public final void openQRCodeScanActivity(Context context, boolean z) {
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://aweme/scan");
        smartRouteBuildRoute.withParam("finishAfterScan", z);
        smartRouteBuildRoute.open();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IQrCodeService
    public final void LIZ(Context context, String pageEnterFrom, boolean z) {
        Intrinsics.checkNotNullParameter(pageEnterFrom, "pageEnterFrom");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://aweme/scan");
        smartRouteBuildRoute.withParam("finishAfterScan", z);
        smartRouteBuildRoute.withParam("page_enter_from", pageEnterFrom);
        smartRouteBuildRoute.open();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.15ut] */
    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IQrCodeService
    public final void LJ(UrlModel urlModel, final InterfaceC20714515uu getColorSuccessful, Context context) {
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        Intrinsics.checkNotNullParameter(getColorSuccessful, "getColorSuccessful");
        Intrinsics.checkNotNullParameter(context, "context");
        RelationService.INSTANCE.qrService().LJI(context, urlModel, new InterfaceC194875115y() { // from class: X.15ut
            @Override // X.InterfaceC194875115y
            public final void onFailed() {
            }

            @Override // X.InterfaceC194875115y
            public final void onSuccess(int i, int i2) {
                getColorSuccessful.LIZ(i);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IQrCodeService
    public final void openQRCodeScanActivity(Context context, boolean z, int i) {
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://aweme/scan");
        smartRouteBuildRoute.withParam("finishAfterScan", z);
        smartRouteBuildRoute.withParam("page_from", i);
        smartRouteBuildRoute.open();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IQrCodeService
    public final ImplicitCodeParserResp LIZIZ(String carrierType, String code, GetCodeDataProcessStrategy$doProcessInter$1$implicitCodeParserResp$1 provider) {
        Intrinsics.checkNotNullParameter(carrierType, "carrierType");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Lazy lazy = ImplicitCodeParser.LIZ;
        try {
            String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(provider).second;
            ImplicitCodeParserApi implicitCodeParserApi = (ImplicitCodeParserApi) ImplicitCodeParser.LIZ.getValue();
            Intrinsics.checkNotNull(str);
            return implicitCodeParserApi.parserImplicitCode(str, carrierType, code, "scan").get();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.web.imp23", "paimp10cod", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.047b] */
    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IQrCodeService
    public final C10876047b LJI(final Context context, final float f, final float f2, final float f3, final float f4) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new View(context, f, f2, f3, f4) { // from class: X.047b
            public final float a;
            public final float b;
            public final float c;
            public final float d;
            public final Paint e;

            @Override // android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.v.ScanMaskView", "com_ss_android_ugc_aweme_qrcode_view_ScanMaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.view.View
            public final void onDraw(Canvas canvas) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                this.e.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060183));
                this.e.setAntiAlias(true);
                int screenWidth = ScreenUtils.getScreenWidth(getContext());
                int screenHeight = ScreenUtils.getScreenHeight(getContext());
                float f5 = this.a - 0.0f;
                float f6 = this.b + 0.0f;
                float f7 = this.c - 0.0f;
                float f8 = this.d + 0.0f;
                float f9 = screenWidth;
                canvas.drawRect(0.0f, 0.0f, f9, f5, this.e);
                float f10 = 1;
                float f11 = f6 + f10;
                canvas.drawRect(0.0f, f5, f7, f11, this.e);
                canvas.drawRect(f8 + f10, f5, f9, f11, this.e);
                canvas.drawRect(0.0f, f11, f9, screenHeight, this.e);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
                this.a = f2;
                this.b = f4;
                this.c = f;
                this.d = f3;
                this.e = new Paint();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IQrCodeService
    public final void LIZJ(Context context, String filePath, C21327418Rp settings, boolean z, Function1 listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(listener, "listener");
        new DefaultMediaQRCodeScanner(context, null, true, z).LIZIZ(filePath, settings, listener);
    }
}
