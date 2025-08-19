package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage;

import X.C0USX;
import X.C1201420hGD;
import X.C1201600hGV;
import X.C1202070hHG;
import X.InterfaceC957903i2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelKt;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.dux.panel.BottomSheetBehavior;
import com.bytedance.dux.panel.BottomSheetDialog;
import com.bytedance.dux.widget.PanelFrameLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class FeedPauseSearchAiMiddleFragment extends AppCompatDialogFragment implements InterfaceC957903i2, SceneInterface {
    public static final C1202070hHG Companion = new Object() { // from class: X.0hHG
    };
    public C1201420hGD params;
    public final Lazy uiManager$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS324S0000000_26.get$arr$(631));
    public final Lazy viewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 600));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/ai/specificbiz/bizmodule/feedpause/middlepage/FeedPauseSearchAiMiddleFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "FeedPauseSearchAiMiddleFragment";
    }

    public final C1201420hGD getParams() {
        return this.params;
    }

    public final QUIManager getUiManager() {
        return (QUIManager) this.uiManager$delegate.getValue();
    }

    public final C1201600hGV getViewModel() {
        return (C1201600hGV) this.viewModel$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() throws JSONException {
        super.onDestroy();
        getUiManager().unbind(SearchAiFeedMiddleRootModule.class);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        EventBusWrapper.post(new C0USX(true));
    }

    private final int getWindowHeight() {
        WindowManager windowManager;
        Display defaultDisplay;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        FragmentActivity activity = getActivity();
        if (activity != null && (windowManager = activity.getWindowManager()) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        return displayMetrics.heightPixels;
    }

    @Override // X.InterfaceC957903i2
    public void handleDismiss() {
        NextLiveData<Unit> nextLiveData;
        C1201600hGV viewModel = getViewModel();
        if (viewModel != null && (nextLiveData = viewModel.n) != null) {
            nextLiveData.postValue(Unit.INSTANCE);
        }
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0hHF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    EventBusWrapper.post(new C0USX(false));
                    try {
                        super/*androidx.fragment.app.DialogFragment*/.dismissAllowingStateLoss();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.feedpause.middlepage.FeedPauseSearchAiMiddleFragment$handleDismiss$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        Ensure.ensureNotReachHere(e);
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0hHE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    NextLiveData<Unit> nextLiveData;
                    C1201600hGV viewModel = this.a.getViewModel();
                    if (viewModel != null && (nextLiveData = viewModel.o) != null) {
                        nextLiveData.postValue(Unit.INSTANCE);
                    }
                }
            }, 300L);
        }
    }

    public final void setParams(C1201420hGD c1201420hGD) {
        this.params = c1201420hGD;
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return new BottomSheetDialog(requireContext(), R.style.__res_0x7f120486);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b076101", (String) null);
        C1201600hGV viewModel = getViewModel();
        if (viewModel != null) {
            viewModel.a = this.params;
        }
        C1201600hGV viewModel2 = getViewModel();
        if (viewModel2 == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(viewModel2), null, null, new SearchAiFeedMiddleViewModel$fetRS$1(viewModel2, null), 3, null);
    }

    private final void handleDialog(BottomSheetDialog bottomSheetDialog) {
        View viewFindViewById;
        PanelFrameLayout panelFrameLayout;
        ViewGroup.LayoutParams layoutParams = null;
        if (bottomSheetDialog != null) {
            viewFindViewById = bottomSheetDialog.findViewById(R.id.ehu);
        } else {
            viewFindViewById = null;
        }
        FrameLayout frameLayout = (FrameLayout) viewFindViewById;
        if ((frameLayout instanceof PanelFrameLayout) && (panelFrameLayout = (PanelFrameLayout) frameLayout) != null) {
            panelFrameLayout.setAdaptFoldBlackEnable(true);
        }
        if (frameLayout != null) {
            frameLayout.setBackgroundResource(R.color.transparent);
        }
        BottomSheetBehavior bottomSheetBehaviorLJI = BottomSheetBehavior.LJI(frameLayout);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorLJI, "from(...)");
        bottomSheetBehaviorLJI.f7510m = false;
        if (frameLayout != null) {
            layoutParams = frameLayout.getLayoutParams();
        }
        int windowHeight = getWindowHeight();
        if (layoutParams != null) {
            layoutParams.height = windowHeight;
        }
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        }
        bottomSheetBehaviorLJI.setState(3);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type com.bytedance.dux.panel.BottomSheetDialog");
        handleDialog((BottomSheetDialog) dialog);
        getUiManager().bind(SearchAiFeedMiddleRootModule.class, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        QUIManager uiManager = getUiManager();
        SearchAiFeedMiddleRootModule searchAiFeedMiddleRootModule = new SearchAiFeedMiddleRootModule();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        uiManager.init(searchAiFeedMiddleRootModule, contextRequireContext, this);
        return getUiManager().rootView();
    }
}
