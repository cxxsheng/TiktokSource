package com.ss.android.ugc.aweme.diversion;

import X.C0BGH;
import X.C1455805g9;
import X.C1502505ng;
import X.C1502605nh;
import X.C19NU;
import X.C19NX;
import X.C440190H7u;
import X.InterfaceC1502805nj;
import X.InterfaceC1502905nk;
import X.InterfaceC21571319Nk;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS94S0100000_6;
import Y.ADListenerS696S0100000_2;
import android.content.Context;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.diversion.api.IDiversionAppService;
import com.ss.android.ugc.aweme.diversion.model.ComplianceInfo;
import com.ss.android.ugc.aweme.utils.ThirdApkUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.ALambdaS86S0400000_6;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.ALambdaS95S1000000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes40.dex */
public final class DiversionAppService implements IDiversionAppService {
    public static volatile DiversionAppService LIZLLL;
    public boolean LIZIZ;
    public boolean LIZJ;

    public static DiversionAppService LJII() {
        if (LIZLLL == null) {
            synchronized (DiversionAppService.class) {
                if (LIZLLL == null) {
                    LIZLLL = new DiversionAppService();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.diversion.api.IDiversionAppService
    public final boolean LIZ() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.diversion.api.IDiversionAppService
    public final boolean LIZIZ(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return ThirdApkUtils.isAppInstall(C440190H7u.LIZ, packageName);
    }

    @Override // com.ss.android.ugc.aweme.diversion.api.IDiversionAppService
    public final C1455805g9 LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1455805g9(context);
    }

    @Override // com.ss.android.ugc.aweme.diversion.api.IDiversionAppService
    public final C0BGH LIZJ(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C0BGH(context, z);
    }

    @Override // com.ss.android.ugc.aweme.diversion.api.IDiversionAppService
    public final void LIZLLL(String zLinkUrl, InterfaceC21571319Nk interfaceC21571319Nk) {
        Intrinsics.checkNotNullParameter(zLinkUrl, "zLinkUrl");
        ReportShortChainHelper.LIZIZ(zLinkUrl, interfaceC21571319Nk);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.19Nf] */
    @Override // com.ss.android.ugc.aweme.diversion.api.IDiversionAppService
    public final void LJ(Context context, final C19NX diversionAppConfig) {
        String token;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diversionAppConfig, "diversionAppConfig");
        if (this.LIZJ) {
            return;
        }
        String packageName = diversionAppConfig.LIZ;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        boolean zIsAppInstall = ThirdApkUtils.isAppInstall(C440190H7u.LIZ, packageName);
        C19NU c19nu = new C19NU(this, diversionAppConfig, zIsAppInstall, context);
        ?? r1 = new InterfaceC1502805nj() { // from class: X.19Nf
            @Override // X.InterfaceC1502805nj
            public final void LIZ(boolean z) {
                InterfaceC1502805nj interfaceC1502805nj = diversionAppConfig.LJIIL;
                if (interfaceC1502805nj != null) {
                    interfaceC1502805nj.LIZ(z);
                }
            }
        };
        if (zIsAppInstall) {
            if (diversionAppConfig.LJ) {
                InterfaceC1502905nk interfaceC1502905nk = diversionAppConfig.LJFF;
                if (interfaceC1502905nk != 0) {
                    interfaceC1502905nk.LIZ(c19nu, r1);
                    return;
                }
                return;
            }
            ReportShortChainHelper.LIZIZ(ReportShortChainHelper.LIZ(diversionAppConfig), diversionAppConfig.LJIILIIL);
            TokenCert tokenCert = new TokenCert(diversionAppConfig.LIZIZ);
            String url = diversionAppConfig.LIZJ;
            Intrinsics.checkNotNullParameter(url, "url");
            AppJumpEntry.checkStartActivityAuth(tokenCert, null, new ALambdaS95S1000000_44(url, 3));
            return;
        }
        String zLinkUrl = diversionAppConfig.LJI;
        Intrinsics.checkNotNullParameter(zLinkUrl, "zLinkUrl");
        try {
            token = (String) CollectionsKt___CollectionsKt.last(StringsKt__StringsKt.split$default((CharSequence) zLinkUrl, new String[]{"/"}, false, 0, 6, (Object) null));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.div.div3", "gzlintok", "java/lang/Exception", ProfileManager.VERSION);
            token = "";
        }
        ALambdaS86S0400000_6 aLambdaS86S0400000_6 = new ALambdaS86S0400000_6(this, context, diversionAppConfig, c19nu, 4);
        ALambdaS569S0200000_44 aLambdaS569S0200000_44 = new ALambdaS569S0200000_44(context, this, 33);
        Intrinsics.checkNotNullParameter(token, "token");
        ((IDownloadSixElements) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://safe.usergrowth.com.cn").build().create(IDownloadSixElements.class)).getSixElements(token).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS479S0200000_6(aLambdaS86S0400000_6, (Function1<? super ComplianceInfo, Unit>) aLambdaS569S0200000_44, (Function0<Unit>) 83), 414), new AConsumerS94S0100000_6((Function1) new ALambdaS888S0100000_4(aLambdaS569S0200000_44, (Function0<Unit>) 184), 414));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.05ng] */
    @Override // com.ss.android.ugc.aweme.diversion.api.IDiversionAppService
    public final C1502505ng LJI(final Context context, final C1502605nh params, final boolean z, final boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        return new InterfaceC1502905nk(context, params, z, z2) { // from class: X.05ng
            public final Context LIZ;
            public final C1502605nh LIZIZ;
            public final boolean LIZJ;
            public final boolean LIZLLL;

            @Override // X.InterfaceC1502905nk
            public final void LIZ(C19NU dialogStatueChangedListener, final C21570819Nf checkBoxListener) {
                Intrinsics.checkNotNullParameter(dialogStatueChangedListener, "dialogStatueChangedListener");
                Intrinsics.checkNotNullParameter(checkBoxListener, "checkBoxListener");
                C1384405Nf c1384405Nf = new C1384405Nf(this.LIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1384405Nf.LIZJ, new ACListenerS40S0100000_2(c1384405Nf, 1902));
                c1384405Nf.LIZ.setOnCheckedChangeListener(new InterfaceC675100QTh() { // from class: X.05ni
                    @Override // X.InterfaceC675100QTh
                    public final void LIZ(DuxCheckBox buttonView, boolean z3) {
                        Intrinsics.checkNotNullParameter(buttonView, "buttonView");
                        checkBoxListener.LIZ(z3);
                    }
                });
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1384405Nf.LIZJ, R.id.dh__res_0x7f0a1b1f);
                if (textView != null) {
                    textView.setTextSize(1, 13.0f);
                }
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this.LIZ);
                if (this.LIZJ) {
                    duxAlertDialogBuilder.body(c1384405Nf);
                }
                String str = this.LIZIZ.LIZLLL;
                if (str != null && str.length() != 0) {
                    duxAlertDialogBuilder.message(this.LIZIZ.LIZLLL);
                }
                duxAlertDialogBuilder.title(this.LIZIZ.LIZ);
                duxAlertDialogBuilder.negativeButton(this.LIZIZ.LIZJ, new ALambdaS939S0100000_2(dialogStatueChangedListener, 25));
                duxAlertDialogBuilder.positiveButton(this.LIZIZ.LIZIZ, new ALambdaS939S0100000_2(dialogStatueChangedListener, 26));
                duxAlertDialogBuilder.onDismiss(new ADListenerS696S0100000_2(dialogStatueChangedListener, 7));
                DuxAlertDialog duxAlertDialogLIZ = duxAlertDialogBuilder.LIZ();
                duxAlertDialogLIZ.setCancelable(this.LIZLLL);
                duxAlertDialogLIZ.setCanceledOnTouchOutside(false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogLIZ);
                dialogStatueChangedListener.onShow();
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                this.LIZ = context;
                this.LIZIZ = params;
                this.LIZJ = z;
                this.LIZLLL = z2;
            }
        };
    }
}
