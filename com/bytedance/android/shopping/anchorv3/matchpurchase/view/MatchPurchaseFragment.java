package com.bytedance.android.shopping.anchorv3.matchpurchase.view;

import X.C0E5M;
import X.C342980DPx;
import X.InterfaceC338530D8u;
import Y.AObjectS147S0100000_7;
import Y.ATListenerS617S0100000_7;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.arch.viewmodel.FragmentViewModelLazyKt;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.SharedUtils;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.anchorv3.matchpurchase.MatchPurchaseHelper;
import com.bytedance.android.shopping.anchorv3.matchpurchase.model.MatchPurchaseParams;
import com.bytedance.android.shopping.anchorv3.matchpurchase.module.MatchPurchaseLiveModule;
import com.bytedance.android.shopping.anchorv3.matchpurchase.repository.MatchPurchaseRepository;
import com.bytedance.android.shopping.anchorv3.matchpurchase.view.MatchPurchaseFragment;
import com.bytedance.android.shopping.anchorv3.matchpurchase.viewmodel.MatchPurchaseGroupViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;

/* loaded from: classes53.dex */
public final class MatchPurchaseFragment extends BottomSheetDialogFragment implements QViewModelOwner, SceneInterface {
    public static final C342980DPx Companion = new Object() { // from class: X.0DPx
    };
    public BottomSheetBehavior<FrameLayout> behavior;
    public Context ctx;
    public final Lazy viewModel$delegate = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(MatchPurchaseGroupViewModel.class), new ALambdaS838S0100000_7((Function0) new ALambdaS838S0100000_7((Fragment) this, 193), 194), new ALambdaS838S0100000_7(this, 195));
    public final QUIManager uiManager = new QUIManager();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/shopping/anchorv3/matchpurchase/view/MatchPurchaseFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MatchPurchaseFragment";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    public final MatchPurchaseGroupViewModel getViewModel() {
        return (MatchPurchaseGroupViewModel) this.viewModel$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() throws JSONException {
        this.uiManager.unbind(MatchPurchaseLiveModule.class);
        super.onDestroy();
    }

    private final void initScribe() {
        getViewModel().n.observe(this, new AObjectS147S0100000_7(this, 89));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (this.ctx == null) {
            Context context = super.getContext();
            Context contextPluginContext = null;
            if (context != null) {
                contextPluginContext = PluginResourcesKt.pluginContext(context, true);
            }
            this.ctx = contextPluginContext;
        }
        return this.ctx;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        getViewModel().c.getClass();
        MatchPurchaseRepository.LIZIZ = CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new FixedDialog(context, getTheme());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Serializable serializable;
        super.onActivityCreated(bundle);
        Bundle arguments = getArguments();
        final MatchPurchaseParams matchPurchaseParams = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("match_purchase_param");
        } else {
            serializable = null;
        }
        if (serializable instanceof MatchPurchaseParams) {
            matchPurchaseParams = (MatchPurchaseParams) serializable;
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0DPw
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    Integer heightPercent;
                    Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
                    AppCompatDialog appCompatDialog = (AppCompatDialog) dialogInterface;
                    View viewFindViewById = appCompatDialog.findViewById(R.id.ehu);
                    if (viewFindViewById != null) {
                        SharedUtils.Companion companion = SharedUtils.Companion;
                        MatchPurchaseParams matchPurchaseParams2 = matchPurchaseParams;
                        if (matchPurchaseParams2 != null) {
                            heightPercent = matchPurchaseParams2.getHeightPercent();
                        } else {
                            heightPercent = null;
                        }
                        int heightByPercent = companion.getHeightByPercent(heightPercent, companion.getPREFERRED_DIALOG_HEIGHT());
                        viewFindViewById.getLayoutParams().height = heightByPercent;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, viewFindViewById.getLayoutParams());
                        MatchPurchaseFragment matchPurchaseFragment = this;
                        final BottomSheetBehavior<FrameLayout> bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                        bottomSheetBehaviorFrom.setPeekHeight(heightByPercent);
                        bottomSheetBehaviorFrom.setSkipCollapsed(true);
                        bottomSheetBehaviorFrom.setHideable(false);
                        bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0BA2
                            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                            public final void onSlide(View bottomSheet, float f) {
                                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                            }

                            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                            public final void onStateChanged(View bottomSheet, int i) {
                                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                                if (i == 1) {
                                    bottomSheetBehaviorFrom.setState(3);
                                }
                            }
                        });
                        matchPurchaseFragment.behavior = bottomSheetBehaviorFrom;
                    }
                    View viewFindViewById2 = appCompatDialog.findViewById(R.id.v9__res_0x7f0a9185);
                    if (viewFindViewById2 != null) {
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewFindViewById2, new ATListenerS617S0100000_7(this, 3));
                    }
                }
            });
        }
        this.uiManager.bind(MatchPurchaseLiveModule.class, matchPurchaseParams);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Serializable serializable;
        MatchPurchaseParams matchPurchaseParams;
        super.onCreate(bundle);
        C0E5M c0e5m = C0E5M.LIZ;
        MatchPurchaseHelper.LIZ.getClass();
        InterfaceC338530D8u interfaceC338530D8u = c0e5m.get(MatchPurchaseHelper.LIZIZ);
        if (interfaceC338530D8u != null) {
            interfaceC338530D8u.LIZ("render_start");
        }
        setStyle(0, R.style.__res_0x7f12095a);
        Bundle arguments = getArguments();
        String sourceBtmToken = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("match_purchase_param");
        } else {
            serializable = null;
        }
        if (serializable instanceof MatchPurchaseParams) {
            matchPurchaseParams = (MatchPurchaseParams) serializable;
        } else {
            matchPurchaseParams = null;
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        if (matchPurchaseParams != null) {
            sourceBtmToken = matchPurchaseParams.getSourceBtmToken();
        }
        btmSDK.registerBtmPageOnCreate(this, "a1.b08434", sourceBtmToken);
        getViewModel().a = btmSDK.getPageId(PageFinder.via((Fragment) this));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initScribe();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void showNow(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            if (manager.findFragmentByTag(str) != null) {
                return;
            }
            Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
            if (currentActivity != null && currentActivity.isFinishing()) {
                return;
            }
            super.showNow(manager, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.mat4.v.mat23", "snow", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        View viewInflate = null;
        if (context != null) {
            viewInflate = PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d3480, viewGroup, false);
        }
        QUIManager qUIManager = this.uiManager;
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        MatchPurchaseLiveModule matchPurchaseLiveModule = new MatchPurchaseLiveModule((ViewGroup) viewInflate);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        qUIManager.init(matchPurchaseLiveModule, PluginResourcesKt.pluginContext(contextRequireContext, true), this);
        return this.uiManager.rootView();
    }
}
