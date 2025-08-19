package com.ss.android.ugc.aweme.shortvideo.scan.qrcode;

import O.O;
import X.C0RLO;
import X.C0RMQ;
import X.C2268221DjV;
import X.C684050Qlc;
import X.InterfaceC2360521HLr;
import X.InterfaceC2360561HLv;
import X.InterfaceC694490R5w;
import X.InterfaceC698560RLn;
import Y.ACallableS403S0100000_16;
import android.content.Intent;
import android.os.Vibrator;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.promotion.api.campaign.util.ISocialCampaignParamInjector;
import com.ss.android.ugc.aweme.promotion.api.campaign.util.SocialCampaignExpressParam;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanImpl;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanService;
import com.ss.android.ugc.aweme.qrcode.presenter.ScanSuccessObj;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.scan.qrcode.QRCodeResultHandler;
import com.ss.android.ugc.aweme.shortvideo.scan.result.QRCodeItem;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class QRCodeResultHandler implements C0RLO, ByteXGenericLifecycleObserver {
    public final FragmentActivity a;
    public final InterfaceC698560RLn b;
    public final String c;
    public final LifecycleOwner d;
    public final Intent e;
    public final QrCodeScanService f;
    public int g;
    public final Lazy h;
    public final Lazy i;
    public final InterfaceC2360561HLv j;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.C0RLO
    public final void hideLoading() {
        this.j.dismissLoading();
    }

    @Override // X.C0RLO
    public final void showLoading() {
        this.j.showLoading();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        InterfaceC698560RLn interfaceC698560RLn = this.b;
        if (interfaceC698560RLn != null) {
            interfaceC698560RLn.d("destroy ScanPresenter");
        }
        this.j.onDestroy();
        LifecycleOwner lifecycleOwner = this.d;
        if (lifecycleOwner == null) {
            lifecycleOwner = this.a;
        }
        lifecycleOwner.getLifecycle().removeObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        ISocialCampaignParamInjector iSocialCampaignParamInjector;
        InterfaceC698560RLn interfaceC698560RLn = this.b;
        if (interfaceC698560RLn != null) {
            interfaceC698560RLn.d("init ScanPresenter");
        }
        this.j.onCreate();
        try {
            if (this.f.LJ() && !this.f.LJIIJ(this.a)) {
                Task.call(new ACallableS403S0100000_16(this, 7), Task.BACKGROUND_EXECUTOR);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.sca.qr.qrc4", "oc", "java/lang/Exception", ProfileManager.VERSION);
            CreativeMonitorExperiment.LJII("offline_tickets_gecko_exception", new ALambdaS900S0100000_16(e, 559));
        }
        String str = this.c;
        if (str != null) {
            Object objCreateFailure = null;
            try {
                JSONObject jSONObject = new JSONObject(str);
                this.g = jSONObject.optInt("scan_page_from", 5);
                String strOptString = jSONObject.optString("social_campaign_express_param");
                if (strOptString != null) {
                    objCreateFailure = (SocialCampaignExpressParam) C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().fromJson(strOptString, SocialCampaignExpressParam.class);
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.sca.qr.qrc4", "oc", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                SocialCampaignExpressParam socialCampaignExpressParam = (SocialCampaignExpressParam) objCreateFailure;
                if (socialCampaignExpressParam != null) {
                    InterfaceC2360561HLv interfaceC2360561HLv = this.j;
                    if ((interfaceC2360561HLv instanceof ISocialCampaignParamInjector) && (iSocialCampaignParamInjector = (ISocialCampaignParamInjector) interfaceC2360561HLv) != null) {
                        iSocialCampaignParamInjector.setSocialCampaignExpressParam(socialCampaignExpressParam);
                    }
                }
                InterfaceC698560RLn interfaceC698560RLn2 = this.b;
                if (interfaceC698560RLn2 != null) {
                    interfaceC698560RLn2.d("setSocialCampaignExpressParam=" + socialCampaignExpressParam + " pageFrom=" + this.g);
                }
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }

    @Override // X.C0RLO
    public final void SK(QRCodeItem qRCodeItem, boolean z, String enterFrom, String enterMethod, boolean z2) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (qRCodeItem != null) {
            String content = qRCodeItem.getContent();
            if (content != null && content.length() != 0) {
                if (z2) {
                    try {
                        Vibrator vibrator = (Vibrator) this.i.getValue();
                        if (vibrator != null) {
                            vibrator.vibrate(30L);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.sca.qr.qrc4", "vib", "java/lang/Throwable", ProfileManager.VERSION);
                        InterfaceC698560RLn interfaceC698560RLn = this.b;
                        if (interfaceC698560RLn != null) {
                            interfaceC698560RLn.e(O.C("vibrate e=", th.getMessage()));
                        }
                    }
                }
                InterfaceC2360561HLv interfaceC2360561HLv = this.j;
                int codeType = qRCodeItem.getCodeType();
                String content2 = qRCodeItem.getContent();
                Intrinsics.checkNotNull(content2);
                interfaceC2360561HLv.LIZ(new ScanSuccessObj(z, codeType, content2, this.g, enterFrom, enterMethod, C684050Qlc.LIZLLL, qRCodeItem.getCenterLocationPercent(), qRCodeItem.getCurrentPreViewFrame(), qRCodeItem.getCoordinates()));
                return;
            }
            FragmentActivity fragmentActivity = this.a;
            CreativeStyleToastFactory.LIZJ(fragmentActivity, fragmentActivity.getString(R.string.__res_0x7f1173b3));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public QRCodeResultHandler(FragmentActivity activity, InterfaceC698560RLn interfaceC698560RLn, String str, LifecycleOwner lifecycleOwner, Intent intent, InterfaceC694490R5w interfaceC694490R5w) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = interfaceC698560RLn;
        this.c = str;
        this.d = lifecycleOwner;
        this.e = intent;
        QrCodeScanService qrCodeScanServiceLJIIL = QrCodeScanImpl.LJIIL();
        this.f = qrCodeScanServiceLJIIL;
        this.g = 5;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS541S0200000_16(this, interfaceC694490R5w, 63));
        this.h = lazy;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 593));
        this.j = qrCodeScanServiceLJIIL.LJIIIZ(new InterfaceC2360521HLr() { // from class: X.0RMd
            @Override // X.InterfaceC2360521HLr
            public final boolean LIZIZ(String objectId, String secUid, EventMapBuilder eventMapBuilder) {
                Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
                Intrinsics.checkNotNullParameter(objectId, "objectId");
                Intrinsics.checkNotNullParameter(secUid, "secUid");
                return false;
            }

            @Override // X.InterfaceC2360521HLr
            public final FragmentActivity LIZ() {
                FragmentActivity fragmentActivity = this.LIZ.a;
                Intrinsics.checkNotNull(fragmentActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                return fragmentActivity;
            }

            @Override // X.InterfaceC2360521HLr
            public final Intent LIZJ() {
                QRCodeResultHandler qRCodeResultHandler = this.LIZ;
                Intent intentSmartIntent = qRCodeResultHandler.e;
                if ((intentSmartIntent != null || (intentSmartIntent = qRCodeResultHandler.a.getIntent()) != null) && !SmartRouter.isSmartIntent(intentSmartIntent)) {
                    intentSmartIntent = SmartRouter.smartIntent(intentSmartIntent);
                    QRCodeResultHandler qRCodeResultHandler2 = this.LIZ;
                    if (qRCodeResultHandler2.d == null) {
                        qRCodeResultHandler2.a.setIntent(intentSmartIntent);
                    }
                }
                return intentSmartIntent;
            }

            @Override // X.InterfaceC2360521HLr
            public final boolean isViewValid() {
                Lifecycle lifecycle;
                LifecycleOwner lifecycleOwner2 = this.LIZ.d;
                if (lifecycleOwner2 == null || (lifecycle = lifecycleOwner2.getLifecycle()) == null) {
                    lifecycle = this.LIZ.a.getLifecycle();
                    Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                }
                if (lifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
                    return true;
                }
                return false;
            }
        }, (C0RMQ) lazy.getValue());
        (lifecycleOwner != 0 ? lifecycleOwner : activity).getLifecycle().addObserver(this);
    }
}
