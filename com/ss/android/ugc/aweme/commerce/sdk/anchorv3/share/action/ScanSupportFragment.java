package com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.action;

import X.C022I;
import X.C047S;
import X.C0DOK;
import X.C1076700e13;
import X.C1894460zI1;
import X.C20661215mJ;
import X.C344170DUm;
import X.C550160Lb9;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.fresco.IECHostFrescoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.goodsposter.GoodsPosterHelper;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS979S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ScanSupportFragment extends BottomSheetDialogFragment implements SceneInterface {
    public final Context context;
    public final C20661215mJ panelConfig;
    public final SharePackage sharePackage;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/anchorv3/share/action/ScanSupportFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ScanSupportFragment";
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f1206d5);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Object objCreateFailure;
        QrCodeMessageV2 qrCodeMessageV2;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        try {
            objCreateFailure = null;
            String shareScene = null;
            View viewInflate = View.inflate(this.context, R.layout.__res_0x7f0d07a3, null);
            Window window = dialogOnCreateDialog.getWindow();
            boolean z = false;
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
            }
            dialogOnCreateDialog.setContentView(viewInflate, new ViewGroup.LayoutParams(-1, C047S.LIZ(456)));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ehc), new ACListenerS40S0100000_2(this, 1637));
            SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ehe);
            String strLIZ = C550160Lb9.LIZ(this.sharePackage.getExtras().getString("qr_code_url"));
            if (strLIZ != null) {
                IECHostFrescoService iECHostFrescoServiceLIZ = C0DOK.LIZ(C1894460zI1.LIZ);
                Intrinsics.checkNotNull(simpleDraweeView);
                iECHostFrescoServiceLIZ.bindImage(simpleDraweeView, strLIZ);
                objCreateFailure = Unit.INSTANCE;
            } else {
                ShareQrcodeConfig shareQrcodeConfigLIZ = GoodsPosterHelper.LIZ(this.panelConfig.LIZLLL, this.sharePackage, this.context);
                QrCodeMessage qrCodeMessage = shareQrcodeConfigLIZ.LIZJ;
                if (qrCodeMessage instanceof QrCodeMessageV2) {
                    qrCodeMessageV2 = (QrCodeMessageV2) qrCodeMessage;
                } else {
                    qrCodeMessageV2 = null;
                }
                if (qrCodeMessageV2 != null) {
                    int i = shareQrcodeConfigLIZ.LIZIZ;
                    String objectId = qrCodeMessageV2.getObjectId();
                    String strLIZIZ = C022I.LIZIZ(qrCodeMessageV2.getMetaParams());
                    int qrCodeType = qrCodeMessageV2.getQrCodeType();
                    HashMap<String, String> activityInfo = qrCodeMessageV2.getActivityInfo();
                    String shareScene2 = qrCodeMessageV2.getShareScene();
                    if (shareScene2 == null || shareScene2.length() == 0) {
                        z = true;
                    }
                    if (!z) {
                        shareScene = qrCodeMessageV2.getShareScene();
                    }
                    C1076700e13.LIZ(i, objectId, strLIZIZ, qrCodeType, activityInfo, shareScene, new ALambdaS979S0100000_42(simpleDraweeView, 22));
                    objCreateFailure = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.anc.sha.act1.sca36", "ocdi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C344170DUm.LIZJ(thM1869exceptionOrNullimpl.toString());
        }
        return dialogOnCreateDialog;
    }

    public ScanSupportFragment(Context context, SharePackage sharePackage, C20661215mJ panelConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(panelConfig, "panelConfig");
        this.context = context;
        this.sharePackage = sharePackage;
        this.panelConfig = panelConfig;
    }
}
