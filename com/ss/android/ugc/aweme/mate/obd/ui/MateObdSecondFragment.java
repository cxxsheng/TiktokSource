package com.ss.android.ugc.aweme.mate.obd.ui;

import X.C118I;
import X.C118R;
import X.C19389610mh;
import X.C509990JsY;
import X.C853520XTn;
import X.C859080XgF;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.mate.obd.experiment.MateObdConfigSettings;
import com.ss.android.ugc.aweme.mate.obd.utils.MateObdMobUtils;
import com.ss.android.ugc.aweme.mate.obd.vm.MateObdListVM;
import com.ss.android.ugc.aweme.mate.obd.vm.MateObdPagingVM;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS312S0300000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes33.dex */
public final class MateObdSecondFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C118R Companion = new Object() { // from class: X.118R
    };
    public DuxButton duxBtnSubmit;
    public final Lazy listVM$delegate;
    public final Lazy pagingVM$delegate;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/mate/obd/ui/MateObdSecondFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MateObdSecondFragment";
    }

    public final MateObdListVM getListVM() {
        return (MateObdListVM) this.listVM$delegate.getValue();
    }

    public final String getObdType() {
        if (getListVM().h == 4) {
            return "publish_landing";
        }
        return "obd_half_screen";
    }

    public final MateObdPagingVM getPagingVM() {
        return (MateObdPagingVM) this.pagingVM$delegate.getValue();
    }

    public MateObdSecondFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MateObdListVM.class);
        this.listVM$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS312S0300000_38(this, orCreateKotlinClass, orCreateKotlinClass, 4));
        this.pagingVM$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 448));
    }

    private final int getDisplayHeight() {
        int screenHeight;
        if (getResources().getConfiguration().orientation == 2) {
            screenHeight = ScreenUtils.getScreenWidth(getActivity());
        } else {
            screenHeight = ScreenUtils.getScreenHeight(getActivity());
        }
        return (screenHeight - ScreenUtils.getNavigationBarHeight(getActivity())) - ScreenUtils.getStatusBarHeight();
    }

    private final void initObserver() {
        getListVM().fl1().observe(this, new C509990JsY(new ALambdaS922S0100000_38(this, 587)));
        getListVM().dl1().observe(this, new C509990JsY(new ALambdaS922S0100000_38(this, 588)));
    }

    public final void showPostSuccessToast() {
        PopupToast.LIZJ(new PopupToast(getActivity(), LayoutInflater.from(getActivity()).inflate(R.layout.__res_0x7f0d1344, (ViewGroup) null)), null, 0, 48, 6);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        View viewFindViewById;
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            C853520XTn.LJIIJ(window, !TiktokSkinHelper.isNightMode());
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (viewFindViewById = dialog2.findViewById(R.id.ehu)) != null) {
            viewFindViewById.getLayoutParams().height = -1;
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
            bottomSheetBehaviorFrom.setPeekHeight(getDisplayHeight());
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.118H
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View p0, float f) {
                    Window window2;
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    Dialog dialog3 = this.LIZ.getDialog();
                    if (dialog3 != null && (window2 = dialog3.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setBackgroundColor(Color.argb((int) (1 - (Math.abs(f) * 255)), 0, 0, 0));
                    }
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View p0, int i) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    if (i == 5) {
                        MateObdMobUtils.LIZ.LJII(this.LIZ.getListVM().i, this.LIZ.getObdType());
                        this.LIZ.dismissAllowingStateLoss();
                    }
                }
            });
        }
        getPagingVM().cl1();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f1207ea);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        MateObdMobUtils.LIZ.LJII(getListVM().i, getObdType());
        C19389610mh.LIZ("MateObdSecondFragment-onCancel");
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        getPagingVM().Yk1();
        C19389610mh.LIZ("MateObdSecondFragment-onDismiss");
    }

    private final void initView(View view) {
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.go7);
        if (textView != null) {
            C118I c118i = MateObdConfigSettings.LIZ;
            textView.setText(MateObdConfigSettings.LIZIZ(getListVM().h).LJFF());
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_close);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS922S0100000_38(this, 589));
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.go4);
        if (textView2 != null) {
            C118I c118i2 = MateObdConfigSettings.LIZ;
            String strLIZ = MateObdConfigSettings.LIZIZ(getListVM().h).LIZ();
            if (strLIZ == null) {
                strLIZ = "发送申请后，朋友将会收到申请通知";
            }
            textView2.setText(strLIZ);
        }
        DuxButton duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gon);
        if (duxButton != null) {
            C118I c118i3 = MateObdConfigSettings.LIZ;
            duxButton.setText(MateObdConfigSettings.LIZJ(getListVM().h));
            ViewExtensionFunctionsKt.onDebounceClick(500L, duxButton, new ALambdaS922S0100000_38(this, 590));
        } else {
            duxButton = null;
        }
        this.duxBtnSubmit = duxButton;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.spn);
        if (recyclerView != null) {
            RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
            if (itemAnimator != null) {
                itemAnimator.setChangeDuration(0L);
            }
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
            Fragment fragmentRequireParentFragment = requireParentFragment();
            Intrinsics.checkNotNullExpressionValue(fragmentRequireParentFragment, "requireParentFragment(...)");
            C859080XgF c859080XgF = new C859080XgF(fragmentRequireParentFragment);
            c859080XgF.observeViewModel(getListVM());
            recyclerView.setAdapter(c859080XgF);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
        initObserver();
        MateObdListVM.hl1(getListVM(), this, false, false, 6);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d130c, viewGroup, false);
    }
}
