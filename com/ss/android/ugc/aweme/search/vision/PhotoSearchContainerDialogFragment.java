package com.ss.android.ugc.aweme.search.vision;

import X.C06UG;
import X.C1197870hAU;
import X.C1198760hBv;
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
public final class PhotoSearchContainerDialogFragment extends DialogFragment implements C06UG, DialogInterface.OnKeyListener, SceneInterface {
    public static final C1198760hBv Companion = new Object() { // from class: X.0hBv
    };
    public static int i;
    public PhotoSearchContainerFragment fragment;
    public boolean isFirstPreloadLynxCard = true;
    public PhotoSearchUIConfig photoSearchUIConfig;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/vision/PhotoSearchContainerDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PhotoSearchContainerDialogFragment";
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.pho29", "disall1sta1los", "java/lang/Exception", ProfileManager.VERSION);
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
        BusinessTypeAdapterFactoryDelegate.INSTANCE.addFactory("CachalotBusiness", AFLambdaS324S0000000_26.get$arr$(837));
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
            PhotoSearchContainerFragment photoSearchContainerFragment = new PhotoSearchContainerFragment();
            this.fragment = photoSearchContainerFragment;
            photoSearchContainerFragment.setArguments(getArguments());
            PhotoSearchContainerFragment photoSearchContainerFragment2 = this.fragment;
            if (photoSearchContainerFragment2 != null) {
                photoSearchContainerFragment2.s = this;
            }
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            PhotoSearchContainerFragment photoSearchContainerFragment3 = this.fragment;
            Intrinsics.checkNotNull(photoSearchContainerFragment3);
            fragmentTransactionBeginTransaction.replace(R.id.taf, photoSearchContainerFragment3);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.pho29", "ovcr", "java/lang/Exception", ProfileManager.VERSION);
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
        PhotoSearchContainerFragment photoSearchContainerFragment;
        if (i2 != 4 || keyEvent == null || keyEvent.getAction() != 1 || (photoSearchContainerFragment = this.fragment) == null) {
            return false;
        }
        photoSearchContainerFragment.back(true);
        return true;
    }
}
