package com.ss.android.ugc.aweme.qrcode.presenter;

import X.C20714915uy;
import X.C2077007y9;
import X.C2360431HLi;
import X.C2360451HLk;
import X.C2360481HLn;
import X.C960810b08;
import X.InterfaceC2360521HLr;
import X.InterfaceC2360551HLu;
import X.InterfaceC2360561HLv;
import Y.ACallableS437S0100000_51;
import Y.AContinuationS192S0300000_42;
import Y.AContinuationS684S0100000_39;
import Y.AContinuationS687S0100000_42;
import Y.AContinuationS695S0100000_51;
import android.content.Context;
import android.content.Intent;
import android.os.Vibrator;
import androidx.fragment.app.FragmentActivity;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.promotion.api.campaign.util.ISocialCampaignParamInjector;
import com.ss.android.ugc.aweme.promotion.api.campaign.util.SocialCampaignExpressParam;
import com.ss.android.ugc.aweme.qrcode.data.HandleSuccessEvent;
import com.ss.android.ugc.aweme.qrcode.experiment.ScanQrcodeTypeExperiment;
import com.ss.android.ugc.aweme.qrcode.handler.BusinessHandlerManager;
import com.ss.android.ugc.aweme.qrcode.handler.ScanFrom;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter;
import com.ss.android.ugc.aweme.qrcode.presenter.QRCodeScanPresenterV2;
import com.ss.android.ugc.aweme.qrcode.presenter.ScanSuccessObj;
import com.ss.android.ugc.aweme.qrcode.utils.ScanLoggerImpl;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiQRCodeExp;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes48.dex */
public final class QRCodeScanPresenterV2 implements InterfaceC2360561HLv, ISocialCampaignParamInjector, InterfaceC2360551HLu {
    public AmeSSActivity LIZ;
    public IScanView LIZIZ;
    public InterfaceC2360521HLr LIZJ;
    public boolean LIZLLL;
    public final C2360431HLi LJ = new C2360431HLi(this, this);
    public final BusinessHandlerManager LJFF = new BusinessHandlerManager();
    public final QRCodeScanPresenterV2 LJI = this;
    public SocialCampaignExpressParam LJII;

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
    public final long LIZIZ() {
        return 65536L;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
    public final void onActivityResult(int i, int i2, Intent intent) {
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
    public final void onPause() {
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
    public final void onResume() {
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
    public final void dismissLoading() {
        IScanPresenter.DefaultImpls.dismissLoading(this);
        IScanView iScanView = this.LIZIZ;
        if (iScanView != null) {
            iScanView.LLLJL();
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
    public final void showLoading() {
        IScanPresenter.DefaultImpls.showLoading(this);
        IScanView iScanView = this.LIZIZ;
        if (iScanView != null) {
            iScanView.showLoadingDialog();
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
    public final void start() {
        IScanView iScanView = this.LIZIZ;
        if (iScanView != null) {
            iScanView.mq(false);
        }
    }

    @Override // X.InterfaceC2360551HLu
    public final Intent getIntent() {
        Intent intentLIZJ;
        InterfaceC2360521HLr interfaceC2360521HLr = this.LIZJ;
        if (interfaceC2360521HLr == null || (intentLIZJ = interfaceC2360521HLr.LIZJ()) == null) {
            AmeSSActivity ameSSActivity = this.LIZ;
            if (ameSSActivity != null) {
                return ameSSActivity.getIntent();
            }
            return null;
        }
        return intentLIZJ;
    }

    @Override // X.InterfaceC2360561HLv
    public final boolean isViewValid() {
        AmeSSActivity ameSSActivity = this.LIZ;
        if (ameSSActivity != null) {
            if (ameSSActivity.isViewValid()) {
                return true;
            }
            return false;
        }
        InterfaceC2360521HLr interfaceC2360521HLr = this.LIZJ;
        if (interfaceC2360521HLr != null && interfaceC2360521HLr.isViewValid()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
    public final void onCreate() {
        if (this.LIZLLL) {
            C2360451HLk.LIZIZ.getClass();
            C2360451HLk.LIZJ.LIZIZ("扫码流程开始 -> QRCodeScanPresenterV2");
        }
        EventBus.getDefault().register(this);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
    public final void onDestroy() {
        EventBus.getDefault().unregister(this);
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        if (this.LIZLLL) {
            C2360451HLk c2360451HLk = C2360451HLk.LIZIZ;
            c2360451HLk.getClass();
            C2360451HLk.LIZJ.LIZIZ("扫码流程结束 -> QRCodeScanPresenterV2");
            c2360451HLk.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.promotion.api.campaign.util.ISocialCampaignParamInjector
    public final void setSocialCampaignExpressParam(SocialCampaignExpressParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LJII = param;
    }

    public final void LJIIIIZZ(C20714915uy c20714915uy) {
        String stringExtra;
        String str;
        if (c20714915uy == null) {
            return;
        }
        Intent intent = this.LJI.getIntent();
        if (intent != null) {
            stringExtra = intent.getStringExtra("perception_scan_id");
        } else {
            stringExtra = null;
        }
        C2360451HLk.LIZIZ.getClass();
        ScanLoggerImpl scanLoggerImpl = C2360451HLk.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get PERCEPTION_SCAN_ID ");
        sb.append(stringExtra);
        scanLoggerImpl.LIZ(StringBuilderCache.release(sb));
        if (stringExtra != null && stringExtra.length() != 0) {
            if (c20714915uy.LJFF && !Intrinsics.areEqual(c20714915uy.LJIIIZ, "disable_jump")) {
                str = "";
            } else {
                str = c20714915uy.LIZ;
            }
            EventBusWrapper.post(new C960810b08(str, stringExtra));
        }
        if (c20714915uy.LJFF && c20714915uy.LJIIJ) {
            EventBus.getDefault().post(new HandleSuccessEvent(1, 0, null, 6, null));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onHandleSuccessEvent(HandleSuccessEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    IScanView iScanView = this.LIZIZ;
                    if (iScanView != null) {
                        iScanView.LLLJL();
                    }
                    IScanView iScanView2 = this.LIZIZ;
                    if (iScanView2 != null) {
                        iScanView2.stopCamera();
                    }
                    IScanView iScanView3 = this.LIZIZ;
                    if (iScanView3 != null) {
                        iScanView3.vq();
                        return;
                    }
                    return;
                }
                return;
            }
            IScanView iScanView4 = this.LIZIZ;
            if (iScanView4 != null) {
                iScanView4.LLLJL();
            }
            C2077007y9.LIZ(event.LIZIZ, new ALambdaS882S0100000_51(this, 316));
            return;
        }
        IScanView iScanView5 = this.LIZIZ;
        if (iScanView5 != null) {
            iScanView5.stopCamera();
        }
        IScanView iScanView6 = this.LIZIZ;
        if (iScanView6 != null) {
            iScanView6.LLLJL();
        }
        IScanView iScanView7 = this.LIZIZ;
        if (iScanView7 != null) {
            iScanView7.O4(event.LIZJ);
        }
        IScanView iScanView8 = this.LIZIZ;
        if (iScanView8 == null) {
            return;
        }
        iScanView8.Ni(event.LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
    public final void LIZ(final ScanSuccessObj obj) {
        final ScanFrom scanFrom;
        Task taskCall;
        InterfaceC2360521HLr interfaceC2360521HLr;
        Intrinsics.checkNotNullParameter(obj, "obj");
        C2360481HLn.LIZ("扫码识别成功", AFLambdaS411S0000000_51.get$arr$(110)).LIZ();
        StringBuilder sb = new StringBuilder("onScanSuccess");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(", type:");
        sb2.append(obj.LIZIZ);
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(", result:");
        sb3.append(obj.LIZJ);
        sb.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(", scanPageFrom:");
        sb4.append(obj.LIZLLL);
        sb.append(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(", enterFrom:");
        sb5.append(obj.LJ);
        sb.append(StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(", isFromAlbum:");
        sb6.append(obj.LIZ);
        sb.append(StringBuilderCache.release(sb6));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        C2360451HLk.LIZIZ.getClass();
        C2360451HLk.LIZLLL.LIZJ(string);
        if (((Boolean) ScanQrcodeTypeExperiment.LIZ.getValue()).booleanValue()) {
            if (obj.LIZ) {
                scanFrom = ScanFrom.SCAN_ALBUM;
            } else if (Intrinsics.areEqual(obj.LJFF, "scan_cam")) {
                scanFrom = ScanFrom.SCAN_CAMERA;
            } else {
                scanFrom = ScanFrom.SCAN_UNKNOWN;
            }
        } else if (obj.LIZ) {
            scanFrom = ScanFrom.SCAN_ALBUM;
        } else {
            scanFrom = ScanFrom.SCAN_CAMERA;
        }
        SearchMultiQRCodeExp searchMultiQRCodeExp = SearchMultiQRCodeExp.INSTANCE;
        if (searchMultiQRCodeExp.isOpen()) {
            taskCall = Task.call(new Callable() { // from class: X.08Cj
                @Override // java.util.concurrent.Callable
                public final /* bridge */ /* synthetic */ Object call() {
                    return Unit.INSTANCE;
                }
            });
            Intrinsics.checkNotNull(taskCall);
        } else {
            taskCall = Task.call(new ACallableS437S0100000_51(this, 8), Task.UI_THREAD_EXECUTOR);
            Intrinsics.checkNotNull(taskCall);
        }
        AContinuationS192S0300000_42 aContinuationS192S0300000_42 = new AContinuationS192S0300000_42(obj, scanFrom, this, 2);
        ExecutorService executorService = Task.BACKGROUND_EXECUTOR;
        Task taskContinueWith = taskCall.continueWith(aContinuationS192S0300000_42, executorService);
        Intrinsics.checkNotNullExpressionValue(taskContinueWith, "continueWith(...)");
        if (searchMultiQRCodeExp.isOpen()) {
            taskContinueWith.continueWith(new AContinuationS695S0100000_51(this, 11), Task.UI_THREAD_EXECUTOR);
        }
        taskContinueWith.continueWith(new Continuation() { // from class: X.1HLh
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:32:0x009c  */
            @Override // bolts.Continuation
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object then(bolts.Task r13) throws java.lang.IllegalAccessException, java.lang.InstantiationException {
                /*
                    Method dump skipped, instructions count: 431
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2360421HLh.then(bolts.Task):java.lang.Object");
            }
        }, executorService).continueWith(new AContinuationS687S0100000_42(obj, 9), Task.UI_THREAD_EXECUTOR).continueWith(new Continuation() { // from class: X.12b7
            @Override // bolts.Continuation
            public final Object then(Task task) {
                ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
                String str = objectRef.element;
                ScanSuccessObj scanSuccessObj = obj;
                iLoginServiceLoginService.LJJIL(str, scanSuccessObj.LJII, scanSuccessObj.LJIIIIZZ);
                return Unit.INSTANCE;
            }
        }, executorService).continueWith(new AContinuationS684S0100000_39(obj, 2), executorService);
        if (!searchMultiQRCodeExp.isOpen()) {
            FragmentActivity fragmentActivityLIZ = this.LIZ;
            if (fragmentActivityLIZ != null || ((interfaceC2360521HLr = this.LIZJ) != null && (fragmentActivityLIZ = interfaceC2360521HLr.LIZ()) != null)) {
                Object systemService = fragmentActivityLIZ.getSystemService("vibrator");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
                ((Vibrator) systemService).vibrate(200L);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
    public final void LJ(final int i, final boolean z) {
        IScanView iScanView;
        if (!isViewValid()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("扫码识别失败, errorType=");
        sb.append(i);
        sb.append(", code=");
        sb.append(-1);
        C2360481HLn.LIZ(StringBuilderCache.release(sb), AFLambdaS411S0000000_51.get$arr$(109)).LIZ();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "QRCodeScanPresenterV2_onScanFailed");
        transmitHandler.post(new Runnable() { // from class: X.1GqB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i2;
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                if (z) {
                    QRCodeScanPresenterV2 qRCodeScanPresenterV2 = this;
                    int i3 = i;
                    qRCodeScanPresenterV2.getClass();
                    if (i3 == -3000) {
                        i2 = R.string.__res_0x7f1187f2;
                    } else {
                        i2 = R.string.__res_0x7f117785;
                    }
                } else {
                    i2 = R.string.open_camera_failed;
                }
                UIUtils.displayToast(applicationContext, i2);
                this.dismissLoading();
            }
        });
        if (z && (iScanView = this.LIZIZ) != null) {
            iScanView.startScan();
        }
    }

    public QRCodeScanPresenterV2(AmeSSActivity ameSSActivity, IScanView iScanView, InterfaceC2360521HLr interfaceC2360521HLr) {
        this.LIZ = ameSSActivity;
        this.LIZIZ = iScanView;
        this.LIZJ = interfaceC2360521HLr;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
    public final void LIZJ(int i, int i2, String result, String str, boolean z) {
        String str2;
        Intrinsics.checkNotNullParameter(result, "result");
        if (z) {
            str2 = "scan_album";
        } else {
            str2 = "scan_cam";
        }
        LIZ(new ScanSuccessObj(z, i, result, i2, str, str2, "", null, null, null));
    }
}
