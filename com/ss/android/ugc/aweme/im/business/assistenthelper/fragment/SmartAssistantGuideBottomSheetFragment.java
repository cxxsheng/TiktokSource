package com.ss.android.ugc.aweme.im.business.assistenthelper.fragment;

import X.C1300104w8;
import X.C15LC;
import X.C1750190vXK;
import X.C1892540zEv;
import X.C1919080zvj;
import X.C555440Ljf;
import Y.ACListenerS40S0100000_2;
import android.graphics.drawable.Animatable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.CircleOptions;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.SmartAssistantGuideSettings;
import com.ss.android.ugc.aweme.im.business.assistenthelper.fragment.SmartAssistantGuideBottomSheetFragment;
import com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class SmartAssistantGuideBottomSheetFragment extends ImHintDialogFragment {
    public static final C15LC Companion = new Object() { // from class: X.15LC
    };
    public DuxButton btnDismiss;
    public DuxImageView ivClose;
    public RemoteImageView ivHeader;
    public DuxTextView tvSubtitle;
    public DuxTextView tvTitle;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/assistenthelper/fragment/SmartAssistantGuideBottomSheetFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SmartAssistantGuideBottomSheetFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1919080zvj c1919080zvj = (C1919080zvj) SmartAssistantGuideSettings.LIZIZ.getValue();
        RemoteImageView remoteImageView = this.ivHeader;
        DuxImageView duxImageView = null;
        if (remoteImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivHeader");
            remoteImageView = null;
        }
        C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
        c555440Ljf.LIZ.LIZLLL = c1919080zvj.LIZ();
        c555440Ljf.LIZ("SmartAssistantGuideBottomSheetFragment");
        CircleOptions.Builder builder = new CircleOptions.Builder();
        builder.LJFF = new C1892540zEv(C1300104w8.LIZ(getContext(), 20.0f), C1300104w8.LIZ(getContext(), 20.0f), 0.0f, 0.0f);
        c555440Ljf.LIZ.LJJ = builder.build();
        c555440Ljf.LIZ.setFrescoDisplayListener(new BaseControllerListener<ImageInfo>() { // from class: X.0OBR
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                ImageInfo imageInfo = (ImageInfo) obj;
                super.onFinalImageSet(str, imageInfo, animatable);
                if (imageInfo != null) {
                    float width = imageInfo.getWidth() / imageInfo.getHeight();
                    RemoteImageView remoteImageView2 = this.LIZ.ivHeader;
                    RemoteImageView remoteImageView3 = null;
                    if (remoteImageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ivHeader");
                        remoteImageView2 = null;
                    }
                    ViewGroup.LayoutParams layoutParams = remoteImageView2.getLayoutParams();
                    if (layoutParams != null) {
                        SmartAssistantGuideBottomSheetFragment smartAssistantGuideBottomSheetFragment = this.LIZ;
                        layoutParams.width = UIUtils.getScreenWidth(smartAssistantGuideBottomSheetFragment.getContext());
                        layoutParams.height = (int) (UIUtils.getScreenWidth(smartAssistantGuideBottomSheetFragment.getContext()) / width);
                        RemoteImageView remoteImageView4 = smartAssistantGuideBottomSheetFragment.ivHeader;
                        if (remoteImageView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("ivHeader");
                        } else {
                            remoteImageView3 = remoteImageView4;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView3, layoutParams);
                    }
                }
            }
        });
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        DuxTextView duxTextView = this.tvTitle;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            duxTextView = null;
        }
        duxTextView.setText(c1919080zvj.LIZLLL());
        DuxTextView duxTextView2 = this.tvSubtitle;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSubtitle");
            duxTextView2 = null;
        }
        duxTextView2.setText(c1919080zvj.LIZJ());
        DuxButton duxButton = this.btnDismiss;
        if (duxButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnDismiss");
            duxButton = null;
        }
        duxButton.setText(c1919080zvj.LIZIZ());
        DuxButton duxButton2 = this.btnDismiss;
        if (duxButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnDismiss");
            duxButton2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton2, new ACListenerS40S0100000_2(this, 2353));
        DuxImageView duxImageView2 = this.ivClose;
        if (duxImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
        } else {
            duxImageView = duxImageView2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS40S0100000_2(this, 2354));
        IMKevaConfig.Companion.getClass();
        C1750190vXK.LIZ().setSmartAssistantGuideShown(true);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1c79, viewGroup, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kda);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.ivHeader = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_title);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.tvTitle = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_subtitle);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            this.tvSubtitle = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.chf);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            this.btnDismiss = (DuxButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iv_close);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            this.ivClose = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return null;
    }
}
