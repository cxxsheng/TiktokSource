package com.ss.android.ugc.aweme.search.vision.result.v1;

import X.C06UG;
import X.C1197870hAU;
import X.C1198810hC0;
import X.C1IUN;
import X.C2396611Il6;
import X.C877770YOu;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.gson.BusinessTypeAdapterFactoryDelegate;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchUIConfig;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class PhotoSearchContainerDialogV1Fragment extends DialogFragment implements C06UG, DialogInterface.OnKeyListener, SceneInterface {
    public static final C1198810hC0 Companion = new Object() { // from class: X.0hC0
    };
    public static int i;
    public PhotoSearchContainerV1Fragment fragment;
    public boolean isFirstPreloadLynxCard = true;
    public PhotoSearchUIConfig photoSearchUIConfig;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/vision/result/v1/PhotoSearchContainerDialogV1Fragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PhotoSearchContainerDialogV1Fragment";
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        try {
            EventBusWrapper.unregister(this);
            super.dismissAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.v1.pho32", "disall1sta1los", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private final void preloadLynxCard() {
        Context context;
        if (C1197870hAU.LIZ() && (context = getContext()) != null) {
            ICommodityBusinessService.LIZ.getClass();
            ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
            if (iCommodityBusinessServiceLIZ != null) {
                iCommodityBusinessServiceLIZ.LJJJJI(166, context, this.isFirstPreloadLynxCard);
            }
            this.isFirstPreloadLynxCard = false;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 67108864, 67108864);
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 1024);
            }
            window.setStatusBarColor(0);
        }
    }

    @Override // X.C06UG
    public void back(boolean z) {
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
        }
        Window window2 = dialogOnCreateDialog.getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawable(new ColorDrawable(0));
        }
        Window window3 = dialogOnCreateDialog.getWindow();
        if (window3 != null) {
            window3.setLayout(-1, -1);
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f1204e1);
        BusinessTypeAdapterFactoryDelegate.INSTANCE.addFactory("CachalotBusiness", AFLambdaS324S0000000_26.get$arr$(864));
        C1IUN.LIZJ.LLIIZ(new WeakReference<>(requireActivity()));
        C2396611Il6.LIZ.onCreate(this);
        preloadLynxCard();
        Object obj = requireArguments().get("style_config");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchUIConfig");
        this.photoSearchUIConfig = (PhotoSearchUIConfig) obj;
        EventBusWrapper.register(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        try {
            PhotoSearchContainerV1Fragment photoSearchContainerV1Fragment = new PhotoSearchContainerV1Fragment();
            this.fragment = photoSearchContainerV1Fragment;
            photoSearchContainerV1Fragment.setArguments(getArguments());
            PhotoSearchContainerV1Fragment photoSearchContainerV1Fragment2 = this.fragment;
            if (photoSearchContainerV1Fragment2 != null) {
                photoSearchContainerV1Fragment2.s = this;
            }
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            PhotoSearchContainerV1Fragment photoSearchContainerV1Fragment3 = this.fragment;
            Intrinsics.checkNotNull(photoSearchContainerV1Fragment3);
            fragmentTransactionBeginTransaction.replace(R.id.taf, photoSearchContainerV1Fragment3);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.v1.pho32", "ovcr", "java/lang/Exception", ProfileManager.VERSION);
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d27c3, viewGroup, false);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
        PhotoSearchContainerV1Fragment photoSearchContainerV1Fragment;
        if (i2 != 4 || keyEvent == null || keyEvent.getAction() != 1 || (photoSearchContainerV1Fragment = this.fragment) == null) {
            return false;
        }
        photoSearchContainerV1Fragment.back(true);
        return true;
    }
}
