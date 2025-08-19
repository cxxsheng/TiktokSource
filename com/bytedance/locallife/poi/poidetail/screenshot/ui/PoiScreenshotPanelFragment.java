package com.bytedance.locallife.poi.poidetail.screenshot.ui;

import X.AbstractC832020Wdh;
import X.C0HHQ;
import X.C0WER;
import X.C0XYM;
import X.C207461160a;
import X.C832010Wdg;
import X.HandlerC1438905dQ;
import X.InterfaceC832040Wdj;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS107S0100000_20;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.panel.header.BasicPanelHeader;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.widget.DuxRadiusImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PoiScreenshotPanelFragment extends DuxBasicPanelFragment {
    public static final C0XYM Companion = new C0XYM();
    public final HandlerC1438905dQ autoDismissHandler;
    public List<? extends AbstractC832020Wdh> channels;
    public C207461160a env;
    public Disposable imageDisposable;
    public String originImagePath;
    public C0WER screenshotMob;

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/locallife/poi/poidetail/screenshot/ui/PoiScreenshotPanelFragment";
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PoiScreenshotPanelFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        C207461160a c207461160a = this.env;
        if (c207461160a != null) {
            c207461160a.LJII = true;
        }
    }

    public PoiScreenshotPanelFragment() {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.05dQ
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (msg.what == 1) {
                        this.r.dismissAllowingStateLoss();
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "PoiScreenshotPanelFragment_<init>_autoDismissHandler");
        this.autoDismissHandler = (HandlerC1438905dQ) transmitHandler;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        QmiHandler.removeMessages2(this.autoDismissHandler, 1);
        Disposable disposable = this.imageDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        C207461160a c207461160a = this.env;
        if (c207461160a != null) {
            c207461160a.LJII = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Bitmap getBitmapByPath(java.lang.String r8) throws java.lang.Throwable {
        /*
            r7 = this;
            X.0qZr r0 = com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt.LJJII()
            android.content.Context r1 = r0.getApplicationContext()
            X.0HE0 r0 = com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt.LJJJJJ()
            boolean r0 = r0.LJFF()
            if (r0 == 0) goto L1e
            X.0HE0 r0 = com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt.LJJJJJ()
            int r0 = r0.LJ(r1)
        L1a:
            r6 = 0
            if (r0 == 0) goto L27
            return r6
        L1e:
            X.0HE0 r0 = com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt.LJJJJJ()
            int r0 = r0.LIZIZ(r1)
            goto L1a
        L27:
            java.io.File r1 = new java.io.File
            r1.<init>(r8)
            boolean r0 = r1.exists()
            if (r0 != 0) goto L33
            return r6
        L33:
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            android.graphics.BitmapFactory$Options r1 = new android.graphics.BitmapFactory$Options     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L5d
            r1.<init>()     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L5d
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.RGB_565     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L5d
            r1.inPreferredConfig = r0     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L5d
            android.graphics.Bitmap r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(r5, r6, r1)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L5d
            goto L59
        L46:
            r4 = move-exception
            goto L4c
        L48:
            r0 = move-exception
            goto L5f
        L4a:
            r4 = move-exception
            r5 = r6
        L4c:
            java.lang.String r3 = "c.b.lo.p.poi.scr.ui.poi77"
            java.lang.String r2 = "gbitbpat"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L5d
            if (r5 == 0) goto L5c
        L59:
            r5.close()
        L5c:
            return r6
        L5d:
            r0 = move-exception
            r6 = r5
        L5f:
            if (r6 == 0) goto L64
            r6.close()
        L64:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.poi.poidetail.screenshot.ui.PoiScreenshotPanelFragment.getBitmapByPath(java.lang.String):android.graphics.Bitmap");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        View viewLIZLLL;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.onCreate(bundle);
        setRemoveMinHeight(true);
        try {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
            BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(contextRequireContext, null, null, false, false, 30, null);
            ViewExtensionsKt.LJII(basicPanelDefaultHeader.LJIIIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(basicPanelDefaultHeader.LJIIIZ, null);
            basicPanelDefaultHeader.switchToBlackIconStyle();
            basicPanelDefaultHeader.setTitle("截屏成功，你可能想要", 17);
            basicPanelDefaultHeader.setTitleSize(17.0f, 1);
            basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2(this, 1160));
            setPanelHeader(basicPanelDefaultHeader);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.p.poi.scr.ui.poi77", "oc", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        BasicPanelHeader panelHeader = getPanelHeader();
        if (panelHeader != null && (viewLIZLLL = panelHeader.LIZLLL()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZLLL, R.id.iv_close)) != null) {
            C0HHQ.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new InterfaceC832040Wdj() { // from class: X.0XYN
                @Override // X.InterfaceC832040Wdj
                public final void LIZ(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                    accessibilityNodeInfoCompat.setContentDescription("关闭");
                }
            });
        }
        setOnDialogBackPressCallback(AFLambdaS318S0000000_20.get$arr$(98));
        sendEmptyMessageDelayed(1, 5000L);
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        final String str;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (bundle != null) {
            dismissAllowingStateLoss();
            return;
        }
        DuxRadiusImageView duxRadiusImageView = (DuxRadiusImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ng5);
        if (duxRadiusImageView != null && (str = this.originImagePath) != null) {
            this.imageDisposable = Single.create(new SingleOnSubscribe() { // from class: X.0XYU
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<Bitmap> emitter) throws Throwable {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    Bitmap bitmapByPath = this.LIZ.getBitmapByPath(str);
                    if (bitmapByPath == null) {
                        emitter.onError(new Throwable("bitmap null"));
                    } else {
                        emitter.onSuccess(bitmapByPath);
                    }
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20(duxRadiusImageView, 11), new Consumer() { // from class: X.04Z1
                @Override // io.reactivex.functions.Consumer
                public final /* bridge */ /* synthetic */ void accept(Object obj) {
                }
            });
        }
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wp__res_0x7f0a94a9);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
            List<? extends AbstractC832020Wdh> list = this.channels;
            C0WER c0wer = this.screenshotMob;
            if (list != null && c0wer != null) {
                recyclerView.setAdapter(new C832010Wdg(list, c0wer, new ALambdaS851S0100000_20(this, 211)));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d2d21, viewGroup);
    }
}
