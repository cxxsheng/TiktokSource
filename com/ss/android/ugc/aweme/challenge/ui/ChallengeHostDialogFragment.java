package com.ss.android.ugc.aweme.challenge.ui;

import X.C015M;
import X.C1286104ts;
import X.C1330470kcM;
import X.C1330480kcN;
import X.InterfaceC20520815Bj;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.challenge.model.LiveHashTagCallbackAdapter;
import com.ss.android.ugc.aweme.challenge.ui.behavior.LockableBottomSheetBehavior;
import com.ss.android.ugc.aweme.pad_api.business.major_business.IPadBusinessMajorBusinessService;
import com.ss.android.ugc.aweme.pad_impl.business.major_business.PadBusinessMajorBusinessServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public class ChallengeHostDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C1330470kcM Companion = new C1330470kcM();
    public LiveHashTagCallbackAdapter liveCallBack;
    public BottomSheetBehavior<View> mBottomSheetBehavior;
    public final Lazy mDetailParam$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 49));

    @JvmStatic
    public static final ChallengeHostDialogFragment show(FragmentActivity fragmentActivity, ChallengeDetailParam challengeDetailParam, FragmentManager fragmentManager) {
        Companion.getClass();
        return C1330470kcM.LIZ(fragmentActivity, challengeDetailParam, fragmentManager);
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/challenge/ui/ChallengeHostDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ChallengeHostDialogFragment";
    }

    public final LiveHashTagCallbackAdapter getLiveCallBack() {
        return this.liveCallBack;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        EventBusWrapper.unregister(this);
    }

    private final ChallengeDetailParam getMDetailParam() {
        return (ChallengeDetailParam) this.mDetailParam$delegate.getValue();
    }

    private final BottomSheetBehavior<View> getBottomSheetBehavior() {
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        Object behavior;
        CoordinatorLayout.LayoutParams layoutParams2;
        View view;
        BottomSheetBehavior<View> bottomSheetBehavior = this.mBottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            return bottomSheetBehavior;
        }
        View view2 = getView();
        BottomSheetBehavior<View> bottomSheetBehavior2 = null;
        if (view2 != null) {
            parent = view2.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams) != null) {
            behavior = layoutParams2.getBehavior();
        } else {
            behavior = null;
        }
        if (behavior instanceof BottomSheetBehavior) {
            bottomSheetBehavior2 = (BottomSheetBehavior) behavior;
        }
        this.mBottomSheetBehavior = bottomSheetBehavior2;
        return bottomSheetBehavior2;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        ViewParent parent;
        IPadBusinessMajorBusinessService iPadBusinessMajorBusinessServiceLIZIZ;
        Resources resources;
        Configuration configuration;
        super.onStart();
        setPeekHeight();
        View view = getView();
        View view2 = null;
        if (view != null) {
            parent = view.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof View) {
            view2 = (View) parent;
        }
        boolean z = false;
        if (view2 != null) {
            view2.setBackgroundColor(0);
        }
        View view3 = getView();
        if (view3 != null) {
            TimonTransmit.android_view_View_postDelayed(view3, new Runnable() { // from class: X.0jun
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Window window;
                    Dialog dialog = this.a.getDialog();
                    if (dialog != null && (window = dialog.getWindow()) != null) {
                        window.setWindowAnimations(R.style.__res_0x7f12091f);
                    }
                }
            }, 50L);
        }
        EventBusWrapper.register(this);
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadBusinessMajorBusinessService.class, false);
        if (serviceFromMap != null) {
            iPadBusinessMajorBusinessServiceLIZIZ = (IPadBusinessMajorBusinessService) serviceFromMap;
        } else {
            iPadBusinessMajorBusinessServiceLIZIZ = PadBusinessMajorBusinessServiceImpl.LIZIZ();
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (resources = activity.getResources()) != null && (configuration = resources.getConfiguration()) != null && configuration.orientation == 2) {
            z = true;
        }
        iPadBusinessMajorBusinessServiceLIZIZ.LIZ(z, getActivity() instanceof InterfaceC20520815Bj, getBottomSheetBehavior());
    }

    public void setPeekHeight() {
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        CoordinatorLayout.LayoutParams layoutParams2;
        int screenHeight;
        View view;
        View view2 = getView();
        BottomSheetBehavior bottomSheetBehavior = null;
        if (view2 != null) {
            parent = view2.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams) != null) {
            LockableBottomSheetBehavior lockableBottomSheetBehavior = new LockableBottomSheetBehavior();
            lockableBottomSheetBehavior.a = true;
            layoutParams2.setBehavior(lockableBottomSheetBehavior);
            CoordinatorLayout.Behavior behavior = layoutParams2.getBehavior();
            if (behavior instanceof BottomSheetBehavior) {
                bottomSheetBehavior = (BottomSheetBehavior) behavior;
            }
            Integer dialogHeightPx = getMDetailParam().getDialogHeightPx();
            if (dialogHeightPx != null) {
                screenHeight = dialogHeightPx.intValue();
            } else {
                screenHeight = ScreenUtils.getScreenHeight(getContext()) - UnitUtils.dp2px(220.0d);
            }
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.setPeekHeight(screenHeight);
            }
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = screenHeight;
        }
    }

    public final void setLiveCallBack(LiveHashTagCallbackAdapter liveHashTagCallbackAdapter) {
        this.liveCallBack = liveHashTagCallbackAdapter;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onChallengeDialogCloseEvent(C1286104ts event) {
        Intrinsics.checkNotNullParameter(event, "event");
        dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f12091a);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        LiveHashTagCallbackAdapter liveHashTagCallbackAdapter = this.liveCallBack;
        if (liveHashTagCallbackAdapter != null) {
            liveHashTagCallbackAdapter.onDismiss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
        if (bundle != null) {
            dismiss();
        }
    }

    public final void toLive(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        LiveHashTagCallbackAdapter liveHashTagCallbackAdapter = this.liveCallBack;
        if (liveHashTagCallbackAdapter != null) {
            liveHashTagCallbackAdapter.LIZIZ(room);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0kcO
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                LiveHashTagCallbackAdapter liveCallBack = this.a.getLiveCallBack();
                if (liveCallBack != null) {
                    liveCallBack.onShow();
                }
            }
        });
        return dialogOnCreateDialog;
    }

    @JvmStatic
    public static final ChallengeHostDialogFragment show(FragmentActivity activity, ChallengeDetailParam param) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(param, "param");
        return C1330470kcM.LIZ(activity, param, activity.getSupportFragmentManager());
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (C015M.LIZ()) {
            getMDetailParam().setEnterFrom("vs_player_detail");
        }
        int i = ChallengeDetailFragment.U;
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        C1330480kcN.LIZ(childFragmentManager, getMDetailParam());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d062e, viewGroup, false);
    }
}
