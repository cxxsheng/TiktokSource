package com.ss.android.ugc.aweme.poi.share.screenshot.ui;

import X.C0HHR;
import X.C0T9N;
import X.C0XYQ;
import X.C0XYR;
import X.C0XYS;
import X.HandlerC1438805dP;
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
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PoiScreenshotPanelFragment extends DuxBasicPanelFragment {
    public static final C0XYQ Companion = new Object() { // from class: X.0XYQ
    };
    public final HandlerC1438805dP autoDismissHandler;
    public List<Object> channels;
    public C0XYR env;
    public Disposable imageDisposable;
    public String originImagePath;
    public C0XYS screenshotMob;

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/poi/share/screenshot/ui/PoiScreenshotPanelFragment";
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PoiScreenshotPanelFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
    }

    public PoiScreenshotPanelFragment() {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.05dP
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
        this.autoDismissHandler = (HandlerC1438805dP) transmitHandler;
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
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Bitmap getBitmapByPath(java.lang.String r8) throws java.lang.Throwable {
        /*
            r7 = this;
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r1 = r0.getApplicationContext()
            boolean r0 = X.C3260018d.LIZ
            if (r0 == 0) goto L12
            int r0 = com.ss.android.ugc.aweme.utils.permission.PermissionUtils.LIZ(r1)
        Le:
            r6 = 0
            if (r0 == 0) goto L17
            return r6
        L12:
            int r0 = com.ss.android.ugc.aweme.utils.permission.PermissionUtils.checkExternalStoragePermission(r1)
            goto Le
        L17:
            java.io.File r1 = new java.io.File
            r1.<init>(r8)
            boolean r0 = r1.exists()
            if (r0 != 0) goto L23
            return r6
        L23:
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            android.graphics.BitmapFactory$Options r1 = new android.graphics.BitmapFactory$Options     // Catch: java.lang.Exception -> L36 java.lang.Throwable -> L4d
            r1.<init>()     // Catch: java.lang.Exception -> L36 java.lang.Throwable -> L4d
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.RGB_565     // Catch: java.lang.Exception -> L36 java.lang.Throwable -> L4d
            r1.inPreferredConfig = r0     // Catch: java.lang.Exception -> L36 java.lang.Throwable -> L4d
            android.graphics.Bitmap r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(r5, r6, r1)     // Catch: java.lang.Exception -> L36 java.lang.Throwable -> L4d
            goto L49
        L36:
            r4 = move-exception
            goto L3c
        L38:
            r0 = move-exception
            goto L4f
        L3a:
            r4 = move-exception
            r5 = r6
        L3c:
            java.lang.String r3 = "c.s.a.u.aw.p.sha.scr.ui.poi77"
            java.lang.String r2 = "gbitbpat"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L4d
            if (r5 == 0) goto L4c
        L49:
            r5.close()
        L4c:
            return r6
        L4d:
            r0 = move-exception
            r6 = r5
        L4f:
            if (r6 == 0) goto L54
            r6.close()
        L54:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.share.screenshot.ui.PoiScreenshotPanelFragment.getBitmapByPath(java.lang.String):android.graphics.Bitmap");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        View viewLIZLLL;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.onCreate(bundle);
        setRemoveMinHeight(true);
        try {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(contextRequireContext, null, null, false, false, 30, null);
            ViewExtensionsKt.LJII(basicPanelDefaultHeader.LJIIIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(basicPanelDefaultHeader.LJIIIZ, null);
            basicPanelDefaultHeader.switchToBlackIconStyle();
            basicPanelDefaultHeader.setTitle("截屏成功，你可能想要", 17);
            basicPanelDefaultHeader.setTitleSize(17.0f, 1);
            basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2(this, 3405));
            setPanelHeader(basicPanelDefaultHeader);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.sha.scr.ui.poi77", "oc", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        BasicPanelHeader panelHeader = getPanelHeader();
        if (panelHeader != null && (viewLIZLLL = panelHeader.LIZLLL()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZLLL, R.id.iv_close)) != null) {
            C0HHR.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new C0T9N() { // from class: X.0XYP
                @Override // X.C0T9N
                public final void LIZ(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                    accessibilityNodeInfoCompat.setContentDescription("关闭");
                }
            });
        }
        setOnDialogBackPressCallback(AFLambdaS318S0000000_20.get$arr$(519));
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
            this.imageDisposable = Single.create(new SingleOnSubscribe() { // from class: X.0XYT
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
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(duxRadiusImageView, 266), 46), new AConsumerS107S0100000_20((Function1) AFLambdaS378S0000000_20.get$arr$(176), 46));
        }
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wp__res_0x7f0a94a9);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d2900, viewGroup);
    }
}
