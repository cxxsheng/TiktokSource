package com.ss.android.ugc.aweme.mate.obd.ui;

import X.C0IQZ;
import X.C118I;
import X.C118Q;
import X.C1389300m9F;
import X.C19389610mh;
import X.C19390610mr;
import X.C19390810mt;
import X.C853520XTn;
import X.C972403kN;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.IBinder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.story.exp.StoryExpService;
import com.ss.android.ugc.aweme.friends.service.MateObdCardInsertState;
import com.ss.android.ugc.aweme.mate.feedcard.insert.FluencyScene;
import com.ss.android.ugc.aweme.mate.obd.experiment.MateObdConfigSettings;
import com.ss.android.ugc.aweme.mate.obd.utils.MateObdMobUtils;
import com.ss.android.ugc.aweme.mate.obd.utils.MateObdStateUtils;
import com.ss.android.ugc.aweme.mate.obd.vm.MateObdListVM;
import com.ss.android.ugc.aweme.mate.obd.vm.MateObdPagingVM;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS312S0300000_38;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class MateObdFirstFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C118Q Companion = new Object() { // from class: X.118Q
    };
    public DuxButton duxBtnConfirm;
    public final Lazy listVM$delegate;
    public final Lazy pagingVM$delegate;
    public final Lazy obdScene$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 458));
    public final Lazy obdType$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 445));
    public final Lazy needShowListPage$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(550));
    public final Lazy mobEnterFrom$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 457));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/mate/obd/ui/MateObdFirstFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MateObdFirstFragment";
    }

    private final MateObdPagingVM getPagingVM() {
        return (MateObdPagingVM) this.pagingVM$delegate.getValue();
    }

    public final void exitDirectly() {
        getPagingVM().Zk1();
        dismissAllowingStateLoss();
    }

    public final MateObdListVM getListVM() {
        return (MateObdListVM) this.listVM$delegate.getValue();
    }

    public final String getMobEnterFrom() {
        return (String) this.mobEnterFrom$delegate.getValue();
    }

    public final boolean getNeedShowListPage() {
        return ((Boolean) this.needShowListPage$delegate.getValue()).booleanValue();
    }

    public final int getObdScene() {
        return ((Number) this.obdScene$delegate.getValue()).intValue();
    }

    public final String getObdType() {
        return (String) this.obdType$delegate.getValue();
    }

    private final void initObserver() {
        getListVM().el1().observe(this, new C972403kN(new ALambdaS922S0100000_38(this, 578)));
    }

    public final void showPage2Content() {
        new MateObdSecondFragment().show(getParentFragmentManager(), "MateObdSecondFragment");
        dismissAllowingStateLoss();
    }

    private final void initData() {
        getListVM().h = getObdScene();
        MateObdListVM listVM = getListVM();
        String mobEnterFrom = getMobEnterFrom();
        listVM.getClass();
        Intrinsics.checkNotNullParameter(mobEnterFrom, "<set-?>");
        listVM.i = mobEnterFrom;
        if (getNeedShowListPage()) {
            MateObdListVM.hl1(getListVM(), this, false, false, 6);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            C853520XTn.LJIIJ(window, !TiktokSkinHelper.isNightMode());
        }
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0lXK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object systemService;
                    InputMethodManager inputMethodManager;
                    FragmentActivity activity = this.a.getActivity();
                    IBinder windowToken = null;
                    if (activity != null) {
                        systemService = activity.getSystemService("input_method");
                    } else {
                        systemService = null;
                    }
                    if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
                        View view2 = this.a.getView();
                        if (view2 != null) {
                            windowToken = view2.getWindowToken();
                        }
                        inputMethodManager.hideSoftInputFromWindow(windowToken, 2);
                    }
                    this.a.resetPeekHeight();
                }
            }, 200L);
        }
    }

    public final void resetPeekHeight() {
        View viewFindViewById;
        int measuredHeight;
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.ehu)) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById, R.id.pfw);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredHeight();
            } else {
                measuredHeight = -1;
            }
            viewFindViewById.getLayoutParams().height = measuredHeight;
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
            bottomSheetBehaviorFrom.setPeekHeight(measuredHeight);
            bottomSheetBehaviorFrom.setState(3);
        }
    }

    public MateObdFirstFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MateObdListVM.class);
        this.listVM$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS312S0300000_38(this, orCreateKotlinClass, orCreateKotlinClass, 3));
        this.pagingVM$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 446));
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        resetPeekHeight();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!StoryExpService.INSTANCE.isNewStoryListEnable()) {
            setStyle(0, R.style.__res_0x7f1207ea);
        } else {
            setStyle(0, R.style.__res_0x7f1207e5);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        MateObdMobUtils.LIZ.LJI(getMobEnterFrom(), getObdType());
        getPagingVM().Zk1();
        C19389610mh.LIZ("MateObdFirstFragment-onCancel");
    }

    private final void initView(View view) {
        DuxButton duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gom);
        if (duxButton != null) {
            C118I c118i = MateObdConfigSettings.LIZ;
            String strLJII = MateObdConfigSettings.LIZIZ(getObdScene()).LJII();
            if (strLJII == null) {
                strLJII = "我知道了";
            }
            duxButton.setText(strLJII);
            ViewExtensionFunctionsKt.onDebounceClick(500L, duxButton, new ALambdaS922S0100000_38(this, 579));
        } else {
            duxButton = null;
        }
        this.duxBtnConfirm = duxButton;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_close);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS922S0100000_38(this, 580));
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.go6);
        if (textView != null) {
            C118I c118i2 = MateObdConfigSettings.LIZ;
            textView.setText(MateObdConfigSettings.LIZIZ(getObdScene()).LIZJ());
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.go5);
        if (textView2 != null) {
            C118I c118i3 = MateObdConfigSettings.LIZ;
            textView2.setText(MateObdConfigSettings.LIZIZ(getObdScene()).LIZIZ());
        }
        LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_p_res_0x7f0a5f3c);
        if (lottieAnimationView != null) {
            C1389300m9F.LIZ(lottieAnimationView, false);
        }
        MateObdPagingVM pagingVM = getPagingVM();
        pagingVM.getClass();
        C19389610mh.LIZ("showFromUnblockPage");
        if (!pagingVM.b) {
            pagingVM.b = true;
            ((LiveData) pagingVM.f.getValue()).setValue(Boolean.TRUE);
            if (pagingVM.d) {
                MateObdPagingVM.h++;
            }
        }
        Lazy lazy = MateObdStateUtils.LIZ;
        MateObdStateUtils.LJ(getObdScene(), getMobEnterFrom());
        MateObdMobUtils mateObdMobUtils = MateObdMobUtils.LIZ;
        String enterFrom = getMobEnterFrom();
        String obdType = getObdType();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(obdType, "obdType");
        mateObdMobUtils.getClass();
        MateObdMobUtils.LIZJ(null, enterFrom, "notify_page", "show", obdType, "");
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
        initObserver();
        initData();
        EventBusWrapper.post(new C0IQZ(getObdScene()));
        MateObdCardInsertState mateObdCardInsertState = C19390810mt.LIZ;
        C19390610mr.LIZ(FluencyScene.OBD_PAGE_SHOW);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d130b, viewGroup, false);
    }
}
