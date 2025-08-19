package com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui;

import X.C1089860eMH;
import X.C853520XTn;
import X.InterfaceC1090110eMg;
import X.InterfaceC1094340eTV;
import X.InterfaceC1094480eTj;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToastV2;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class QrCodeSharePanelDialog extends SharePanelDialog implements InterfaceC1094340eTV, InterfaceC1094480eTj {
    public BottomSheetDialog dialog;
    public final String filePath;
    public Boolean isQrCodeHiding;
    public final ShareQrcodeConfig qrCodeConfig;
    public FrameLayout qrContainer;
    public ViewGroup rootView;

    @Override // X.InterfaceC1094340eTV
    public void anim(boolean z) {
    }

    @Override // X.InterfaceC1094340eTV
    public void setDismissListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui.SharePanelDialog
    public ViewGroup getRootView() {
        return this.rootView;
    }

    @Override // com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui.SharePanelDialog
    public SharePackage getSharePackage() {
        return getSharePanelConfig().LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui.SharePanelDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        this.qrCodeConfig.getQrShowInfo().setDismiss(true);
        super.dismiss();
    }

    private final void adjustContainerSize() {
        View viewFindViewById = findViewById(R.id.ehu);
        if ((viewFindViewById instanceof FrameLayout) && viewFindViewById != null) {
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            layoutParams.height = -1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams);
        }
    }

    private final void initView() {
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.x19);
        this.qrContainer = frameLayout;
        if (frameLayout != null) {
            frameLayout.addView(this.qrCodeConfig.getDymModel().LIZ());
        }
    }

    @Override // com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui.SharePanelDialog
    public View getRootView() {
        setRootView((ViewGroup) findViewById(R.id.x5w));
        return getRootView();
    }

    private final void initListener() {
        ViewGroup rootView = getRootView();
        if (rootView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rootView, new ACListenerS40S0100000_2(this, 2944));
        }
        BottomSheetDialog bottomSheetDialog = this.dialog;
        if (bottomSheetDialog != null) {
            bottomSheetDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.04pZ
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    InterfaceC1090110eMg postscriptComponent;
                    if (keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 4 || (postscriptComponent = this.a.getPostscriptComponent()) == null || !postscriptComponent.onBackPressed()) {
                        return false;
                    }
                    return true;
                }
            });
        }
        final int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        FrameLayout frameLayout = this.qrContainer;
        if (frameLayout != null) {
            frameLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.03jB
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    float height;
                    if (i2 == i6) {
                        return;
                    }
                    boolean z = true;
                    if (iRoundToInt - i2 <= 0) {
                        view.setScaleX(1.0f);
                        view.setScaleY(1.0f);
                        height = view.getHeight();
                    } else {
                        float height2 = 1 - ((r2 * 2) / view.getHeight());
                        view.setScaleX(height2);
                        view.setScaleY(height2);
                        height = view.getHeight() * height2;
                    }
                    if (height >= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 180, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                        z = false;
                    }
                    if (Intrinsics.areEqual(Boolean.valueOf(z), this.isQrCodeHiding)) {
                        return;
                    }
                    this.isQrCodeHiding = Boolean.valueOf(z);
                    if (z) {
                        view.animate().setDuration(150L).alpha(0.0f).start();
                    } else {
                        view.animate().setDuration(150L).alpha(1.0f).start();
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui.SharePanelDialog
    public boolean shareDataReady() {
        if (StringExtKt.isNotNullOrEmpty(this.filePath) || this.qrCodeConfig.getQrShowInfo().j) {
            return true;
        }
        if (this.qrCodeConfig.LJI != null) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DuxToastV2.makeShowSystemToast$default(duxToastV2, context, getContext().getString(R.string.__res_0x7f11809a), null, null, 0, false, null, false, 252, null);
            return false;
        }
        DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        DuxToastV2.makeShowSystemToast$default(duxToastV22, context2, getContext().getString(R.string.__res_0x7f1180f2), null, null, 0, false, null, false, 252, null);
        return false;
    }

    public void setRootView(ViewGroup viewGroup) {
        this.rootView = viewGroup;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(R.layout.__res_0x7f0d20a2);
    }

    @Override // com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui.SharePanelDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(51);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            C853520XTn.LJIILL(window2);
        }
        super.onCreate(bundle);
        adjustContainerSize();
        initView();
        initListener();
    }

    @Override // X.InterfaceC1094480eTj
    public void updateImageFilePath(String str) {
        Bundle extras;
        SharePackage sharePackage = getSharePanelConfig().LIZIZ;
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
            UrlModel urlModel = new UrlModel();
            urlModel.setUri(str);
            extras.putSerializable("video_cover", urlModel);
        }
        InterfaceC1090110eMg postscriptComponent = getPostscriptComponent();
        if (postscriptComponent != null) {
            postscriptComponent.LIZJ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QrCodeSharePanelDialog(Fragment fragment, C1089860eMH sharePanelConfig, Context context, int i, ShareQrcodeConfig qrCodeConfig, String str, String shareType) {
        super(fragment, sharePanelConfig, context, i);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(sharePanelConfig, "sharePanelConfig");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qrCodeConfig, "qrCodeConfig");
        Intrinsics.checkNotNullParameter(shareType, "shareType");
        this.qrCodeConfig = qrCodeConfig;
        this.filePath = str;
    }
}
