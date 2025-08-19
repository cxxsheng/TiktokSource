package com.ss.android.ugc.aweme.profile.clonex;

import X.C1783520wP5;
import X.C2227308hI;
import X.C830240Wap;
import Y.ACListenerS41S0100000_3;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.File;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CloneXGuideChangeAvatarSheetFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C830240Wap Companion = new Object() { // from class: X.0Wap
    };
    public String localFilePath;
    public UrlModel urlModel;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/clonex/CloneXGuideChangeAvatarSheetFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CloneXGuideChangeAvatarSheetFragment";
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        final Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0Waq
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                try {
                    C0L4O.LIZ("show");
                    View viewFindViewById = dialogOnCreateDialog.findViewById(R.id.ehu);
                    if (viewFindViewById != null) {
                        BottomSheetBehavior.from(viewFindViewById).setState(3);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.clo4.CloneXGuideChangeAvatarSheetFragment$onCreateDialog$1", "os", "java/lang/Throwable", ProfileManager.VERSION);
                    ALog.e("CloseFriend", "onGuideDialogShow", th);
                }
            }
        });
        dialogOnCreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.06Uu
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                C0L4O.LIZ("ext");
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        Serializable serializable;
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f120a3e);
        Bundle arguments = getArguments();
        UrlModel urlModel = null;
        if (arguments != null) {
            string = arguments.getString("local_file_path");
        } else {
            string = null;
        }
        this.localFilePath = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            serializable = arguments2.getSerializable("anim_avatar");
        } else {
            serializable = null;
        }
        if (serializable instanceof UrlModel) {
            urlModel = (UrlModel) serializable;
        }
        this.urlModel = urlModel;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.close), new ACListenerS41S0100000_3(this, 394));
        if (!TextUtils.isEmpty(this.localFilePath)) {
            String str = this.localFilePath;
            if (str != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new File(str));
                CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                builderNewBuilder.roundAsCircle(true);
                lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ymd);
                Intrinsics.checkNotNull(callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type com.bytedance.lighten.core.ISmartImageView");
                lightenImageRequestBuilderLoad.into((ISmartImageView) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                lightenImageRequestBuilderLoad.display();
            }
        } else if (this.urlModel != null) {
            SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ymd);
            smartImageView.getLayoutParams().width = (int) UIUtils.dip2Px(getContext(), 230.0f);
            smartImageView.getLayoutParams().height = (int) (UIUtils.dip2Px(getContext(), 230.0f) / 1.09f);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(this.urlModel));
            lightenImageRequestBuilderLoad2.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad2.autoPlayAnimations(true);
            lightenImageRequestBuilderLoad2.into(smartImageView);
            lightenImageRequestBuilderLoad2.display();
        } else {
            C1783520wP5.LIZ("CloneXGuideChangeAvatarSheetFragment", "onViewCreated error localFilePath and urlModel is null");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.das), new ACListenerS41S0100000_3(this, 395));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2a32, viewGroup, false);
    }
}
