package com.ss.android.ugc.aweme.bullet.transcode;

import X.C19840112dA;
import X.C2218281Bl9;
import X.C2218311BlC;
import X.C2218321BlD;
import X.C2218641Blj;
import X.InterfaceC2217671BkA;
import X.InterfaceC2217741BkH;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.bullet.SearchDisableTranscodingBlankViewAB;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.bullet.transcode.SynthesisTranscodeViewModel;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeDialog;
import com.ss.android.ugc.aweme.bullet.transcode.ab.NovelTranscodeDialogAtFirst;
import com.ss.android.ugc.aweme.bullet.transcode.ab.NovelTranscodeFromServer;
import com.ss.android.ugc.aweme.bullet.transcode.jsb.SearchTranscodeWebViewJSB;
import com.ss.android.ugc.aweme.discover.absettings.SearchTranscodeDialogSettings;
import com.ss.android.ugc.aweme.search.abtest.experiment.NovelTranscodeDefaultEnable;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchWebTranscodingOptimizeEnableAB;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS189S0101000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class TranscodeCommonLogicProcessor {
    public static final C2218321BlD LJII = C2218321BlD.LIZ;
    public final FragmentActivity LIZ;
    public final String LIZIZ;
    public final InterfaceC2217741BkH LIZJ;
    public final boolean LIZLLL;
    public final InterfaceC2217671BkA LJ;
    public final String LJFF;
    public final WeakReference<FragmentActivity> LJI;

    public TranscodeCommonLogicProcessor(SearchTranscodeWebViewJSB webViewJSB) {
        Intrinsics.checkNotNullParameter(webViewJSB, "webViewJSB");
        FragmentActivity activity = webViewJSB.getActivity();
        PageType pageTypeWhenCreate = webViewJSB.getPageTypeWhenCreate();
        String srcWebViewType = webViewJSB.getSrcWebViewType();
        InterfaceC2217741BkH latch = webViewJSB.getLatch();
        boolean zIsPreTranscode = webViewJSB.isPreTranscode();
        InterfaceC2217671BkA lifeCycleListener = webViewJSB.getLifeCycleListener();
        Intrinsics.checkNotNullParameter(pageTypeWhenCreate, "pageTypeWhenCreate");
        this.LIZ = activity;
        this.LIZIZ = srcWebViewType;
        this.LIZJ = latch;
        this.LIZLLL = zIsPreTranscode;
        this.LJ = lifeCycleListener;
        this.LJFF = "TranscodeCommonLogicProcessor";
        this.LJI = new WeakReference<>(this.LIZ);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0099 A[Catch: Exception -> 0x00c8, TryCatch #1 {Exception -> 0x00c8, blocks: (B:12:0x004a, B:14:0x0055, B:16:0x005b, B:18:0x005f, B:21:0x0067, B:22:0x006b, B:24:0x006f, B:26:0x0075, B:28:0x007c, B:30:0x0080, B:36:0x0092, B:38:0x0099, B:33:0x0089, B:40:0x009d, B:46:0x00ab, B:48:0x00b1, B:50:0x00b5, B:51:0x00b8, B:53:0x00bf, B:43:0x00a4, B:56:0x00c4), top: B:91:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bf A[Catch: Exception -> 0x00c8, TryCatch #1 {Exception -> 0x00c8, blocks: (B:12:0x004a, B:14:0x0055, B:16:0x005b, B:18:0x005f, B:21:0x0067, B:22:0x006b, B:24:0x006f, B:26:0x0075, B:28:0x007c, B:30:0x0080, B:36:0x0092, B:38:0x0099, B:33:0x0089, B:40:0x009d, B:46:0x00ab, B:48:0x00b1, B:50:0x00b5, B:51:0x00b8, B:53:0x00bf, B:43:0x00a4, B:56:0x00c4), top: B:91:0x004a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.ss.android.ugc.aweme.bullet.transcode.NovelTranscodeResult r18) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.transcode.TranscodeCommonLogicProcessor.LIZJ(com.ss.android.ugc.aweme.bullet.transcode.NovelTranscodeResult):void");
    }

    public final void LIZIZ(final int i) {
        final FragmentActivity fragmentActivity;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity;
        C2218281Bl9 c2218281Bl9;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity2;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity3;
        C2218281Bl9 c2218281Bl92;
        C2218281Bl9 c2218281Bl93;
        C2218281Bl9 c2218281Bl94;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity4;
        C2218281Bl9 c2218281Bl95;
        C2218281Bl9 c2218281Bl96;
        C2218281Bl9 c2218281Bl97;
        C2218281Bl9 c2218281Bl98;
        C2218281Bl9 c2218281Bl99;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity5;
        C2218281Bl9 c2218281Bl910;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity6;
        C2218281Bl9 c2218281Bl911;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity7;
        final SearchSynthesisBulletActivity searchSynthesisBulletActivity8;
        final SearchSynthesisBulletActivity searchSynthesisBulletActivity9;
        int maxDelayTranscodeHideLoading;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity10;
        C2218321BlD c2218321BlD = LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TranscodeCommonLogicProcessor.kt TranscodeCommonLogicProcessor notification: statusCode=");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        String str = this.LIZIZ;
        c2218321BlD.getClass();
        C2218321BlD.LIZ(strRelease, str);
        String str2 = this.LJFF;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("TranscodeCommonLogicProcessor.notification: statusCode=");
        sb2.append(i);
        sb2.append(' ');
        ALog.d(str2, StringBuilderCache.release(sb2));
        C2218641Blj.LJIILLIIL(i, "");
        InterfaceC2217671BkA interfaceC2217671BkA = this.LJ;
        if (interfaceC2217671BkA != null) {
            interfaceC2217671BkA.LIZLLL(i);
        }
        WeakReference<FragmentActivity> weakReference = this.LJI;
        if (weakReference != null) {
            fragmentActivity = weakReference.get();
        } else {
            fragmentActivity = null;
        }
        if (!SearchWebTranscodingOptimizeEnableAB.LIZ()) {
            ALog.d(this.LJFF, "TranscodeCommonLogicProcessor.notification:  call checkTransCodeCondition ");
            if ((fragmentActivity instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity10 = (SearchSynthesisBulletActivity) fragmentActivity) != null && !searchSynthesisBulletActivity10.X3() && NovelTranscodeDefaultEnable.LIZ()) {
                return;
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "TranscodeCommonLogicProcessor_notification");
            Runnable runnable = new Runnable() { // from class: X.1Bk3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FragmentActivity fragmentActivity2;
                    SearchSynthesisBulletActivity searchSynthesisBulletActivity11;
                    WeakReference<FragmentActivity> weakReference2 = this.a.LJI;
                    if (weakReference2 != null && (fragmentActivity2 = weakReference2.get()) != null) {
                        int i2 = i;
                        if ((fragmentActivity2 instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity11 = (SearchSynthesisBulletActivity) fragmentActivity2) != null) {
                            searchSynthesisBulletActivity11.k5(i2);
                        }
                        ((SynthesisTranscodeViewModel) ViewModelProviders.of(fragmentActivity2).get(SynthesisTranscodeViewModel.class)).bl1();
                    }
                }
            };
            SearchTranscodeDialogSettings.TranscodeDialogConfig transcodeDialogConfigLIZ = SearchTranscodeDialogSettings.LIZ();
            if (transcodeDialogConfigLIZ != null) {
                maxDelayTranscodeHideLoading = transcodeDialogConfigLIZ.getMaxDelayTranscodeHideLoading();
            } else {
                maxDelayTranscodeHideLoading = 300;
            }
            transmitHandler.postDelayed(runnable, maxDelayTranscodeHideLoading);
            return;
        }
        if (i != 2000) {
            if (i != 2001) {
                if (i != 2003) {
                    if (i != 2200) {
                        if (i == 2201 && (fragmentActivity instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity9 = (SearchSynthesisBulletActivity) fragmentActivity) != null) {
                            Lazy lazy = TranscodeLog.LIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("小说转码失败");
                            sb3.append(this.LIZIZ);
                            TranscodeLog.LIZIZ(searchSynthesisBulletActivity9, StringBuilderCache.release(sb3), new C19840112dA());
                            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler2, "TranscodeCommonLogicProcessor_notification");
                            transmitHandler2.post(new Runnable() { // from class: X.1BlY
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    searchSynthesisBulletActivity9.V4(this.LIZIZ);
                                }
                            });
                            return;
                        }
                        return;
                    }
                    ALog.d(this.LJFF, "TranscodeCommonLogicProcessor.notification: CODE_NOVEL_TRANSCODE_SUCCESS ");
                    if (!(fragmentActivity instanceof SearchSynthesisBulletActivity) || (searchSynthesisBulletActivity8 = (SearchSynthesisBulletActivity) fragmentActivity) == null) {
                        return;
                    }
                    C2218281Bl9 c2218281Bl912 = searchSynthesisBulletActivity8.d;
                    c2218281Bl912.LJIILLIIL = 1;
                    c2218281Bl912.LJIL = true;
                    c2218281Bl912.LJIILIIL = 1;
                    String curUserId = AccountProxyService.userService().getCurUserId();
                    Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                    if (!C2218311BlC.LIZ(curUserId)) {
                        ExtensionsKt.runOnUiThread(new Runnable() { // from class: X.1BlV
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                TranscodeDialog.LIZ.getClass();
                                if (!TranscodeDialog.LJ) {
                                    searchSynthesisBulletActivity8.u5(true);
                                }
                            }
                        });
                        return;
                    } else {
                        searchSynthesisBulletActivity8.d.LJIILJJIL = true;
                        LIZ(searchSynthesisBulletActivity8, true, new ALambdaS189S0101000_47(searchSynthesisBulletActivity8, i, 2));
                        return;
                    }
                }
                ALog.d(this.LJFF, "TranscodeCommonLogicProcessor.notification: TRANSCODE_HIDE_LOADING_VIEW ");
                if (fragmentActivity == null) {
                    return;
                }
                ALog.d(this.LJFF, "TranscodeCommonLogicProcessor.notification: call checkTransCodeCondition ");
                if ((fragmentActivity instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity7 = (SearchSynthesisBulletActivity) fragmentActivity) != null && !searchSynthesisBulletActivity7.X3() && NovelTranscodeDefaultEnable.LIZ()) {
                    ALog.d(this.LJFF, "TranscodeCommonLogicProcessor.notification: false ");
                    return;
                } else {
                    ((SynthesisTranscodeViewModel) ViewModelProviders.of(fragmentActivity).get(SynthesisTranscodeViewModel.class)).bl1();
                    return;
                }
            }
            ALog.d(this.LJFF, "TranscodeCommonLogicProcessor.notification: TRANSCODE_FAILED ");
            if (fragmentActivity == null) {
                return;
            }
            Lazy lazy2 = TranscodeLog.LIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("普通转码失败");
            sb4.append(this.LIZIZ);
            TranscodeLog.LIZIZ(fragmentActivity, StringBuilderCache.release(sb4), new C19840112dA());
            boolean z = fragmentActivity instanceof SearchSynthesisBulletActivity;
            if (z && (searchSynthesisBulletActivity6 = (SearchSynthesisBulletActivity) fragmentActivity) != null && (c2218281Bl911 = searchSynthesisBulletActivity6.d) != null) {
                c2218281Bl911.LJIILLIIL = 0;
            }
            ALog.d(this.LJFF, "TranscodeCommonLogicProcessor.notification: call checkTransCodeCondition ");
            if (z) {
                SearchSynthesisBulletActivity searchSynthesisBulletActivity11 = (SearchSynthesisBulletActivity) fragmentActivity;
                if (searchSynthesisBulletActivity11 != null && !searchSynthesisBulletActivity11.X3() && NovelTranscodeDefaultEnable.LIZ()) {
                    ALog.d(this.LJFF, "TranscodeCommonLogicProcessor.notification: false ");
                    if (z && (searchSynthesisBulletActivity5 = (SearchSynthesisBulletActivity) fragmentActivity) != null && (c2218281Bl910 = searchSynthesisBulletActivity5.d) != null) {
                        c2218281Bl910.LJFF();
                        return;
                    }
                    return;
                }
                if (z) {
                    SearchSynthesisBulletActivity searchSynthesisBulletActivity12 = (SearchSynthesisBulletActivity) fragmentActivity;
                    if (searchSynthesisBulletActivity12 != null && (c2218281Bl99 = searchSynthesisBulletActivity12.d) != null) {
                        c2218281Bl99.LJIL = false;
                    }
                    if (z) {
                        SearchSynthesisBulletActivity searchSynthesisBulletActivity13 = (SearchSynthesisBulletActivity) fragmentActivity;
                        if (searchSynthesisBulletActivity13 != null && (c2218281Bl98 = searchSynthesisBulletActivity13.d) != null) {
                            c2218281Bl98.LJIIL = true;
                        }
                        if (z) {
                            SearchSynthesisBulletActivity searchSynthesisBulletActivity14 = (SearchSynthesisBulletActivity) fragmentActivity;
                            if (searchSynthesisBulletActivity14 != null && (c2218281Bl97 = searchSynthesisBulletActivity14.d) != null) {
                                c2218281Bl97.LJIJJLI = true;
                            }
                            if (z) {
                                SearchSynthesisBulletActivity searchSynthesisBulletActivity15 = (SearchSynthesisBulletActivity) fragmentActivity;
                                if (searchSynthesisBulletActivity15 != null && (c2218281Bl96 = searchSynthesisBulletActivity15.d) != null) {
                                    c2218281Bl96.LJFF();
                                }
                                if (z) {
                                    SearchSynthesisBulletActivity searchSynthesisBulletActivity16 = (SearchSynthesisBulletActivity) fragmentActivity;
                                    if (searchSynthesisBulletActivity16 != null && (c2218281Bl95 = searchSynthesisBulletActivity16.d) != null) {
                                        c2218281Bl95.LJIILJJIL = false;
                                    }
                                    if (z && (searchSynthesisBulletActivity4 = (SearchSynthesisBulletActivity) fragmentActivity) != null) {
                                        searchSynthesisBulletActivity4.X4();
                                    }
                                }
                            }
                        }
                    }
                }
            }
            ((SynthesisTranscodeViewModel) ViewModelProviders.of(fragmentActivity).get(SynthesisTranscodeViewModel.class)).bl1();
            return;
        }
        ALog.d(this.LJFF, "TranscodeCommonLogicProcessor.notification: TRANSCODE_SUCCESS ");
        Lazy lazy3 = TranscodeLog.LIZ;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("普通转码成功");
        sb5.append(this.LIZIZ);
        TranscodeLog.LIZIZ(fragmentActivity, StringBuilderCache.release(sb5), new C19840112dA());
        boolean z2 = fragmentActivity instanceof SearchSynthesisBulletActivity;
        if (z2) {
            SearchSynthesisBulletActivity searchSynthesisBulletActivity17 = (SearchSynthesisBulletActivity) fragmentActivity;
            if (searchSynthesisBulletActivity17 != null && (c2218281Bl94 = searchSynthesisBulletActivity17.d) != null) {
                c2218281Bl94.LJIILLIIL = 2;
            }
            if (z2) {
                SearchSynthesisBulletActivity searchSynthesisBulletActivity18 = (SearchSynthesisBulletActivity) fragmentActivity;
                if (searchSynthesisBulletActivity18 != null && (c2218281Bl93 = searchSynthesisBulletActivity18.d) != null) {
                    c2218281Bl93.LJIL = true;
                }
                if (z2 && (searchSynthesisBulletActivity3 = (SearchSynthesisBulletActivity) fragmentActivity) != null && (c2218281Bl92 = searchSynthesisBulletActivity3.d) != null) {
                    c2218281Bl92.LJIILIIL = 1;
                }
            }
        }
        ALog.d(this.LJFF, "TranscodeCommonLogicProcessor.notification: call checkTransCodeCondition ");
        if (z2 && (searchSynthesisBulletActivity2 = (SearchSynthesisBulletActivity) fragmentActivity) != null && !searchSynthesisBulletActivity2.X3() && NovelTranscodeDefaultEnable.LIZ()) {
            return;
        }
        String curUserId2 = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId2, "getCurUserId(...)");
        if (!C2218311BlC.LIZIZ(curUserId2)) {
            ExtensionsKt.runOnUiThread(new Runnable() { // from class: X.1BlZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SearchSynthesisBulletActivity searchSynthesisBulletActivity19;
                    FragmentActivity fragmentActivity2 = fragmentActivity;
                    if (fragmentActivity2 != null && (fragmentActivity2 instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity19 = (SearchSynthesisBulletActivity) fragmentActivity2) != null) {
                        searchSynthesisBulletActivity19.u5(false);
                    }
                }
            });
            return;
        }
        if (fragmentActivity == null) {
            return;
        }
        if ((fragmentActivity instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) fragmentActivity) != null && (c2218281Bl9 = searchSynthesisBulletActivity.d) != null) {
            c2218281Bl9.LJIILJJIL = true;
        }
        LIZ(fragmentActivity, false, null);
    }

    public static void LIZ(final FragmentActivity fragmentActivity, final boolean z, final Function0 function0) {
        int maxDelayTranscodeHideLoading;
        if (NovelTranscodeFromServer.LIZ()) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "TranscodeCommonLogicProcessor_delayHideLoadingView");
            transmitHandler.post(new Runnable() { // from class: X.1BlN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SearchSynthesisBulletActivity searchSynthesisBulletActivity;
                    SearchSynthesisBulletActivity searchSynthesisBulletActivity2;
                    if (SearchDisableTranscodingBlankViewAB.LIZ()) {
                        if (NovelTranscodeDialogAtFirst.LIZ()) {
                            boolean z2 = z;
                            if (!z2) {
                                FragmentActivity fragmentActivity2 = fragmentActivity;
                                if ((fragmentActivity2 instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity2 = (SearchSynthesisBulletActivity) fragmentActivity2) != null) {
                                    searchSynthesisBulletActivity2.h5(z2);
                                }
                            }
                        } else {
                            FragmentActivity fragmentActivity3 = fragmentActivity;
                            if ((fragmentActivity3 instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) fragmentActivity3) != null) {
                                searchSynthesisBulletActivity.h5(z);
                            }
                        }
                    }
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    ((SynthesisTranscodeViewModel) ViewModelProviders.of(fragmentActivity).get(SynthesisTranscodeViewModel.class)).bl1();
                }
            });
            return;
        }
        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler2, "TranscodeCommonLogicProcessor_delayHideLoadingView");
        Runnable runnable = new Runnable() { // from class: X.1BlO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SearchSynthesisBulletActivity searchSynthesisBulletActivity;
                SearchSynthesisBulletActivity searchSynthesisBulletActivity2;
                if (SearchDisableTranscodingBlankViewAB.LIZ()) {
                    if (NovelTranscodeDialogAtFirst.LIZ()) {
                        boolean z2 = z;
                        if (!z2) {
                            FragmentActivity fragmentActivity2 = fragmentActivity;
                            if ((fragmentActivity2 instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity2 = (SearchSynthesisBulletActivity) fragmentActivity2) != null) {
                                searchSynthesisBulletActivity2.h5(z2);
                            }
                        }
                    } else {
                        FragmentActivity fragmentActivity3 = fragmentActivity;
                        if ((fragmentActivity3 instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) fragmentActivity3) != null) {
                            searchSynthesisBulletActivity.h5(z);
                        }
                    }
                }
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                ((SynthesisTranscodeViewModel) ViewModelProviders.of(fragmentActivity).get(SynthesisTranscodeViewModel.class)).bl1();
            }
        };
        SearchTranscodeDialogSettings.TranscodeDialogConfig transcodeDialogConfigLIZ = SearchTranscodeDialogSettings.LIZ();
        if (transcodeDialogConfigLIZ != null) {
            maxDelayTranscodeHideLoading = transcodeDialogConfigLIZ.getMaxDelayTranscodeHideLoading();
        } else {
            maxDelayTranscodeHideLoading = 300;
        }
        transmitHandler2.postDelayed(runnable, maxDelayTranscodeHideLoading);
    }
}
