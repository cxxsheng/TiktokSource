package com.ss.android.ugc.aweme.feed.recommenduser.widget;

import X.AbstractC1083370eBo;
import X.C1092220eQ5;
import X.C1092310eQE;
import X.C1092510eQY;
import X.C1093270eRm;
import X.InterfaceC945000aad;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.recommenduser.util.SwapScene;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.OptionDescItemLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LongPressOptionDialog extends BottomSheetDialogFragment implements InterfaceC945000aad {
    public static final C1093270eRm Companion = new Object() { // from class: X.0eRm
    };
    public LinearLayout optionsItemTargetLayout;
    public Function1<? super SwapScene, Unit> swapListener;
    public String enterFrom = "";
    public String previousPage = "";
    public final Lazy actionManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 547));

    private final ActionsManager getActionManager() {
        return (ActionsManager) this.actionManager$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        Context context = super.getContext();
        if (context == null) {
            return AppContextManager.INSTANCE.getApplicationContext();
        }
        return context;
    }

    private final List<AbstractC1083370eBo> createOptionItem() {
        ArrayList arrayList = new ArrayList();
        C1092220eQ5 c1092220eQ5 = new C1092220eQ5(R.drawable.__res_0x7f081ff4, R.string.__res_0x7f11254b, 0, 12, 0);
        final ActionsManager actionManager = getActionManager();
        arrayList.add(new C1092510eQY(c1092220eQ5, new OptionAction(actionManager) { // from class: X.0eRl
            @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                Function1<? super SwapScene, Unit> function1 = this.h.swapListener;
                if (function1 != null) {
                    function1.invoke(SwapScene.DISLIKE);
                }
            }
        }));
        return arrayList;
    }

    private final void addOptionItemView() {
        List<AbstractC1083370eBo> listCreateOptionItem = createOptionItem();
        int iPx2dp = UnitUtils.px2dp(UIUtils.getScreenWidth(getContext()));
        LinearLayout linearLayout = this.optionsItemTargetLayout;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("optionsItemTargetLayout");
            linearLayout = null;
        }
        int i = 0;
        for (AbstractC1083370eBo abstractC1083370eBo : listCreateOptionItem) {
            int i2 = C1092310eQE.LIZ;
            LinearLayout.LayoutParams layoutParamsLIZIZ = C1092310eQE.LIZIZ(iPx2dp, listCreateOptionItem.size(), i);
            if (abstractC1083370eBo instanceof C1092510eQY) {
                Context context = linearLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                insertItemIntoHorizontalScroll((C1092510eQY) abstractC1083370eBo, layoutParamsLIZIZ, context, linearLayout, -1);
            }
            i++;
        }
    }

    @Override // X.InterfaceC945000aad
    public void dismiss(String exitMethod) {
        Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
        super.dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f1207b8);
    }

    private final void initView(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wy7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.optionsItemTargetLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        addOptionItemView();
    }

    private final void setTransparentStatusBar(Window window) {
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        final Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCancelable(false);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.04mK
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                Object parent;
                View view;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View view2;
                View view3 = this.a.getView();
                Object parent2 = null;
                if (view3 != null) {
                    parent = view3.getParent();
                } else {
                    parent = null;
                }
                if ((parent instanceof View) && (view2 = (View) parent) != null) {
                    parent2 = view2.getParent();
                }
                if ((parent2 instanceof View) && (view = (View) parent2) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9__res_0x7f0a9185)) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(dialogOnCreateDialog, 2125));
                }
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setSoftInputMode(16);
            window.setDimAmount(0.0f);
        }
        setTransparentStatusBar(dialogOnCreateDialog.getWindow());
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d11cf, viewGroup, false);
    }

    @JvmStatic
    public static final void show(FragmentManager fragmentManager, Function1<? super SwapScene, Unit> function1, String enterFrom) {
        FragmentTransaction fragmentTransactionBeginTransaction;
        Companion.getClass();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Fragment fragmentFindFragmentByTag = null;
        if (fragmentManager != null) {
            fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("LongPressOptionDialog");
        }
        boolean z = fragmentFindFragmentByTag instanceof LongPressOptionDialog;
        Fragment fragment = fragmentFindFragmentByTag;
        if (!z || fragmentFindFragmentByTag == null) {
            LongPressOptionDialog longPressOptionDialog = new LongPressOptionDialog();
            longPressOptionDialog.swapListener = function1;
            longPressOptionDialog.enterFrom = enterFrom;
            fragment = longPressOptionDialog;
        }
        if (!fragment.isAdded() && fragmentManager != null && (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) != null) {
            fragmentTransactionBeginTransaction.add(fragment, "LongPressOptionDialog");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    private final void insertItemIntoHorizontalScroll(C1092510eQY c1092510eQY, LinearLayout.LayoutParams layoutParams, Context context, LinearLayout linearLayout, int i) {
        OptionDescItemLayout optionDescItemLayout = new OptionDescItemLayout(context, null, 6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(optionDescItemLayout, new ACListenerS40S0100000_2(c1092510eQY, 2124));
        optionDescItemLayout.LIZJ(c1092510eQY.a);
        optionDescItemLayout.setBackgroundResource(R.drawable.__res_0x7f0812ba);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(optionDescItemLayout, R.id.desc);
        ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
        layoutParams3.width = -1;
        layoutParams3.setMarginStart(UnitUtils.dp2px(12.0d));
        layoutParams3.setMarginEnd(UnitUtils.dp2px(12.0d));
        textView.setEms(0);
        if (linearLayout != null) {
            linearLayout.addView(optionDescItemLayout, i, layoutParams);
        }
    }
}
