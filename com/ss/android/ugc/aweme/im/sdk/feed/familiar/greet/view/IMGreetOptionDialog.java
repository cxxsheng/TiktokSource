package com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view;

import X.AbstractC1083370eBo;
import X.C1092220eQ5;
import X.C1092310eQE;
import X.C1092510eQY;
import X.C1093210eRg;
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
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.OptionDescItemLayout;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class IMGreetOptionDialog extends BottomSheetDialogFragment implements InterfaceC945000aad {
    public static final C1093210eRg Companion = new C1093210eRg();
    public final Aweme aweme;
    public final String enterFrom;
    public final String enterMethod;
    public ActionsManager mActionsManager;
    public LinearLayout mOptionsItemTargetLayout;
    public LinearLayout mOptionsView;
    public final Function2<Integer, String, Unit> mReduceRecUserCardListener;
    public View mRootView;
    public View mTopTips;
    public final User mUser;
    public final String previousPage;
    public final String scene;

    @JvmStatic
    public static final void show(FragmentManager fragmentManager, Function2<? super Integer, ? super String, Unit> function2, User user) {
        Companion.getClass();
        C1093210eRg.LIZ(fragmentManager, function2, user);
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final String getScene() {
        return this.scene;
    }

    private final void addOptionItemView() {
        doAddOptionItemView(createUserOption());
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        Context context = super.getContext();
        if (context == null) {
            return AppContextManager.INSTANCE.getApplicationContext();
        }
        return context;
    }

    private final List<AbstractC1083370eBo> createUserOption() {
        ArrayList arrayList = new ArrayList();
        C1092220eQ5 c1092220eQ5 = new C1092220eQ5(R.drawable.im_ic_dislike_solid, R.string.__res_0x7f11474a, 0, 12, 0);
        final ActionsManager actionsManager = this.mActionsManager;
        arrayList.add(new C1092510eQY(c1092220eQ5, new OptionAction(actionsManager) { // from class: X.0eRh
            @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
            public final void LIZ(View v) {
                String uid;
                Intrinsics.checkNotNullParameter(v, "v");
                Function2<Integer, String, Unit> function2 = this.h.mReduceRecUserCardListener;
                if (function2 != null) {
                    User user = this.h.mUser;
                    if (user != null) {
                        uid = user.getUid();
                    } else {
                        uid = null;
                    }
                    function2.invoke(2, uid);
                }
            }
        }));
        return arrayList;
    }

    public IMGreetOptionDialog() {
        this(null, null, null, "", "", "", "");
    }

    @Override // X.InterfaceC945000aad
    public void dismiss(String exitMethod) {
        Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
        super.dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120898);
    }

    private final void setTransparentStatusBar(Window window) {
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
    }

    public IMGreetOptionDialog(Function2<? super Integer, ? super String, Unit> function2) {
        this(function2, null, null, "", "", "", "");
    }

    private final void initView(View view) {
        this.mOptionsView = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sov);
        this.mRootView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root);
        this.mTopTips = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._01h_res_0x7f0aafcd);
        this.mOptionsItemTargetLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wy7);
        addOptionItemView();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        final Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCancelable(false);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.04mL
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
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(dialogOnCreateDialog, 2719));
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

    private final void doAddOptionItemView(List<AbstractC1083370eBo> list) {
        View view = this.mTopTips;
        int i = 0;
        if (view != null) {
            view.setVisibility(0);
        }
        int iPx2dp = UnitUtils.px2dp(UIUtils.getScreenWidth(getContext()));
        LinearLayout linearLayout = this.mOptionsItemTargetLayout;
        if (linearLayout != null) {
            for (AbstractC1083370eBo abstractC1083370eBo : list) {
                int i2 = C1092310eQE.LIZ;
                LinearLayout.LayoutParams layoutParamsLIZIZ = C1092310eQE.LIZIZ(iPx2dp, list.size(), i);
                if (abstractC1083370eBo instanceof C1092510eQY) {
                    Context context = linearLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    insertItemIntoHorizontalScroll((C1092510eQY) abstractC1083370eBo, layoutParamsLIZIZ, context, linearLayout, -1);
                }
                i++;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onCreate(bundle);
        initView(view);
    }

    public IMGreetOptionDialog(Function2<? super Integer, ? super String, Unit> function2, User user) {
        this(function2, user, null, "", "", "", "");
    }

    public IMGreetOptionDialog(Function2<? super Integer, ? super String, Unit> function2, User user, Aweme aweme) {
        this(function2, user, aweme, "", "", "", "");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1873, viewGroup, false);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IMGreetOptionDialog(Function2<? super Integer, ? super String, Unit> function2, User user, Aweme aweme, String enterFrom) {
        this(function2, user, aweme, enterFrom, "", "", "");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    private final void insertItemIntoHorizontalScroll(C1092510eQY c1092510eQY, LinearLayout.LayoutParams layoutParams, Context context, LinearLayout linearLayout, int i) {
        OptionDescItemLayout optionDescItemLayout = new OptionDescItemLayout(context, null, 6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(optionDescItemLayout, new ACListenerS40S0100000_2(c1092510eQY, 2718));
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IMGreetOptionDialog(Function2<? super Integer, ? super String, Unit> function2, User user, Aweme aweme, String enterFrom, String str) {
        this(function2, user, aweme, enterFrom, str, "", "");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IMGreetOptionDialog(Function2<? super Integer, ? super String, Unit> function2, User user, Aweme aweme, String enterFrom, String str, String scene) {
        this(function2, user, aweme, enterFrom, str, scene, "");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IMGreetOptionDialog(Function2<? super Integer, ? super String, Unit> function2, User user, Aweme aweme, String enterFrom, String str, String scene, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.mReduceRecUserCardListener = function2;
        this.mUser = user;
        this.aweme = aweme;
        this.enterFrom = enterFrom;
        this.previousPage = str;
        this.scene = scene;
        this.enterMethod = enterMethod;
        this.mActionsManager = new ActionsManager(this, aweme, enterFrom, str, enterMethod, getContext(), scene, null, null, null, null, null, 3968);
    }
}
