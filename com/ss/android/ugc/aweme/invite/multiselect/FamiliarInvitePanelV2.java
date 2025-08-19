package com.ss.android.ugc.aweme.invite.multiselect;

import X.C05AO;
import X.C1310704xq;
import X.C15CD;
import X.C20603415cz;
import X.C20604015d5;
import X.C20604315d8;
import X.C20604415d9;
import X.C20605015dF;
import X.C410370FwG;
import X.InterfaceC20521715Bs;
import X.InterfaceC20603815d3;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.invite.model.InvitePanelConfig;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class FamiliarInvitePanelV2 extends BottomSheetDialogFragment {
    public InvitePanelConfig config;
    public TextView etSearch;
    public Integer exOrientation;
    public boolean firstLoaded;
    public C15CD presenter;
    public RecyclerView recyclerView;
    public View rootView;
    public View searchLayout;
    public C20603415cz viewModel;
    public C20604315d8 adapter = new C20604315d8();
    public final boolean isPad = PadCommonServiceImpl.LIZJ().isPad();
    public final int marginInPad = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));

    public final InvitePanelConfig getConfig() {
        return this.config;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C15CD c15cd = this.presenter;
        if (c15cd != null) {
            c15cd.onDestroy();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        InterfaceC20521715Bs interfaceC20521715Bs;
        super.onDestroyView();
        InvitePanelConfig invitePanelConfig = this.config;
        if (invitePanelConfig != null && (interfaceC20521715Bs = invitePanelConfig.LJIIZILJ) != null) {
            interfaceC20521715Bs.onDismiss();
        }
    }

    public final void showKeyBoard() {
        Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(this.etSearch, 1);
    }

    private final int getPanelHeight() {
        float fIntValue;
        Integer num;
        InvitePanelConfig invitePanelConfig = this.config;
        if (invitePanelConfig != null && (num = invitePanelConfig.LJIILIIL) != null) {
            fIntValue = num.intValue();
        } else if (this.isPad) {
            fIntValue = 405.0f;
        } else {
            fIntValue = 470.0f;
        }
        return Math.min((int) UIUtils.dip2Px(getActivity(), fIntValue), ScreenUtils.getScreenHeight(getActivity()));
    }

    private final void initBiz() {
        ComponentActivity componentActivity;
        MultiSelectPanelPresenter multiSelectPanelPresenter = new MultiSelectPanelPresenter(this.config, getContext());
        multiSelectPanelPresenter.LIZIZ = this;
        multiSelectPanelPresenter.LIZJ = new InterfaceC20603815d3() { // from class: X.15d2
            @Override // X.InterfaceC20603815d3
            public final void onRefreshResult(List<C20605015dF> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                this.LIZ.onRefreshResult(list);
            }
        };
        this.presenter = multiSelectPanelPresenter;
        Context context = getContext();
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null) {
            C20603415cz c20603415cz = (C20603415cz) ViewModelProviders.of(this).get(C20603415cz.class);
            c20603415cz.a.postValue(2);
            c20603415cz.b.observe(componentActivity, new C1310704xq(new ALambdaS926S0100000_42(this, 299)));
            c20603415cz.a.observe(componentActivity, new C1310704xq(new ALambdaS926S0100000_42(this, 300)));
            c20603415cz.d.observe(componentActivity, new C1310704xq(new ALambdaS926S0100000_42(this, 301)));
            c20603415cz.c.observe(componentActivity, new C1310704xq(new ALambdaS926S0100000_42(this, 302)));
            this.viewModel = c20603415cz;
        }
    }

    private final void initView() {
        TextView textView;
        View view = this.rootView;
        RecyclerView recyclerView = null;
        if (view != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rou);
        }
        if ((recyclerView instanceof RecyclerView) && recyclerView != null) {
            this.recyclerView = recyclerView;
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            C20604315d8 c20604315d8 = this.adapter;
            c20604315d8.a = this.config;
            c20604315d8.b = this;
            recyclerView.setAdapter(c20604315d8);
        }
        View view2 = this.rootView;
        if (view2 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.cdp)) != null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            float f = 8;
            stateListDrawable.addState(new int[]{-16842910}, C20604015d5.LIZIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), "#0D161823"));
            stateListDrawable.addState(new int[]{android.R.attr.state_enabled}, C20604015d5.LIZIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), "#FE2C55"));
            textView.setBackground(stateListDrawable);
            textView.setTextColor(new ColorStateList(new int[][]{new int[]{-16842910}, new int[]{android.R.attr.state_enabled}}, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E5FFFFFF")}));
            textView.setEnabled(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 3004));
        }
    }

    private final void toggleEmptyViewState() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        LinearLayout.LayoutParams layoutParams;
        int i;
        LinearLayout.LayoutParams layoutParams2;
        boolean zLIZ = C410370FwG.LIZ(this.adapter.c);
        RecyclerView recyclerView = this.recyclerView;
        int i2 = 0;
        if (recyclerView != null) {
            if (zLIZ) {
                i = 4;
            } else {
                i = 0;
            }
            recyclerView.setVisibility(i);
            ViewGroup.LayoutParams layoutParams3 = recyclerView.getLayoutParams();
            if ((layoutParams3 instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams3) != null) {
                layoutParams2.height = 0;
                layoutParams2.weight = 1.0f;
            }
        }
        View view = this.rootView;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3nv_res_0x7f0ac08a)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        View view2 = this.rootView;
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._3n8_res_0x7f0ac097)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        C20603415cz c20603415cz = this.viewModel;
        if (c20603415cz != null && (mutableLiveData = c20603415cz.a) != null && (value = mutableLiveData.getValue()) != null) {
            if (value.intValue() == 1) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    if (!zLIZ) {
                        i2 = 8;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(i2);
                    return;
                }
                return;
            }
            if (value.intValue() != 2) {
                return;
            }
            Iterator it = ((ArrayList) this.adapter.c).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                Integer num = ((C20605015dF) next).LIZ;
                if (num != null && num.intValue() == 4) {
                    if (next != null) {
                        return;
                    }
                }
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            RecyclerView recyclerView2 = this.recyclerView;
            if (recyclerView2 == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams4 = recyclerView2.getLayoutParams();
            if (!(layoutParams4 instanceof LinearLayout.LayoutParams) || (layoutParams = (LinearLayout.LayoutParams) layoutParams4) == null) {
                return;
            }
            layoutParams.height = -2;
            layoutParams.weight = 0.0f;
        }
    }

    public final void setConfig(InvitePanelConfig invitePanelConfig) {
        this.config = invitePanelConfig;
    }

    /* loaded from: classes23.dex */
    public static final class BottomSheetDialogV2 extends BottomSheetDialog {
        public static void com_ss_android_ugc_aweme_invite_multiselect_FamiliarInvitePanelV2$BottomSheetDialogV2$MyView_fork_by_sceneContext_setId(C05AO c05ao, int i) {
            c05ao.setId(i);
            SceneContextHookUtil.setViewInvokePoint(c05ao, "com.ss.android.ugc.aweme.invite.multiselect.FamiliarInvitePanelV2$BottomSheetDialogV2.accessibilityCompat()");
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
        public void setCanceledOnTouchOutside(boolean z) {
            super.setCanceledOnTouchOutside(z);
            accessibilityCompat(z);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
        public void setContentView(int i) {
            super.setContentView(i);
            accessibilityCompat(true);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
        public void setContentView(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.setContentView(view);
            accessibilityCompat(true);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v3, types: [X.05AO, android.view.View] */
        private final void accessibilityCompat(boolean z) {
            View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
            final C05AO c05ao;
            ViewGroup viewGroup;
            Window window = getWindow();
            if (window != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.v9__res_0x7f0a9185)) != null) {
                if (!(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById instanceof C05AO)) {
                    ViewParent parent = viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != 0) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(viewGroup, 0);
                        final Context context = viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        ?? r2 = new View(context) { // from class: X.05AO
                            public boolean a;

                            public final boolean getFreeze() {
                                return this.a;
                            }

                            public final void setFreeze(boolean z2) {
                                this.a = z2;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context);
                                Intrinsics.checkNotNullParameter(context, "context");
                            }

                            @Override // android.view.View
                            public void setImportantForAccessibility(int i) {
                                if (this.a) {
                                    return;
                                }
                                super.setImportantForAccessibility(i);
                            }

                            @Override // android.view.View
                            public final boolean onTouchEvent(MotionEvent motionEvent) {
                                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                                if (boolValueOf != null) {
                                    boolean zBooleanValue = boolValueOf.booleanValue();
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            v2.LIZJ(zBooleanValue, motionEvent, this);
                                            return zBooleanValue;
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inv.multiselect.FamiliarInvitePanelV2$BottomSheetDialogV2$MyView", "com_ss_android_ugc_aweme_invite_multiselect_FamiliarInvitePanelV2$BottomSheetDialogV2$MyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return zBooleanValue;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }
                        };
                        com_ss_android_ugc_aweme_invite_multiselect_FamiliarInvitePanelV2$BottomSheetDialogV2$MyView_fork_by_sceneContext_setId(r2, R.id.v9__res_0x7f0a9185);
                        viewGroup.addView((View) r2, 0, new ViewGroup.LayoutParams(-1, -1));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, new ACListenerS40S0100000_2(this, 3003));
                        c05ao = r2;
                    } else {
                        return;
                    }
                } else {
                    c05ao = (C05AO) viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
                }
                c05ao.setFreeze(false);
                if (z) {
                    c05ao.setImportantForAccessibility(1);
                    c05ao.setFocusable(true);
                    ViewCompat.setAccessibilityDelegate(c05ao, new AccessibilityDelegateCompat() { // from class: X.05AN
                        @Override // androidx.core.view.AccessibilityDelegateCompat
                        public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                            Intrinsics.checkNotNullParameter(host, "host");
                            Intrinsics.checkNotNullParameter(info, "info");
                            super.onInitializeAccessibilityNodeInfo(host, info);
                            info.setContentDescription("关闭");
                            info.setClassName(Button.class.getName());
                        }
                    });
                    TimonTransmit.android_view_View_post(c05ao, new Runnable() { // from class: X.05AP
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById2;
                            int height;
                            Window window2 = this.a.getWindow();
                            if (window2 != null) {
                                viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window2, R.id.ehu);
                            } else {
                                viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById2 = null;
                            }
                            C05AO c05ao2 = c05ao;
                            if (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById2 != null) {
                                height = viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById2.getHeight();
                            } else {
                                height = 0;
                            }
                            LayoutParamExtensionsKt.LJIIJJI(c05ao2, height);
                        }
                    });
                } else {
                    c05ao.setImportantForAccessibility(2);
                    c05ao.setFocusable(false);
                    ViewCompat.setAccessibilityDelegate(c05ao, null);
                    LayoutParamExtensionsKt.LJIIJJI(c05ao, 0);
                }
                c05ao.setFreeze(true);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BottomSheetDialogV2(Context context, int i) {
            super(context, i);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
        public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.setContentView(view, layoutParams);
            accessibilityCompat(true);
        }
    }

    public final void searchContacts(String str) {
        C15CD c15cd = this.presenter;
        if (c15cd != null) {
            c15cd.search(str);
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        Integer num = this.exOrientation;
        if (num != null && newConfig.orientation != num.intValue()) {
            dismissAllowingStateLoss();
            this.exOrientation = Integer.valueOf(newConfig.orientation);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        if (context == null) {
            Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
            Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
            return dialogOnCreateDialog;
        }
        return new BottomSheetDialogV2(context, getTheme());
    }

    public final void onLoadMoreResult(List<C20605015dF> newData) {
        C20604315d8 c20604315d8 = this.adapter;
        c20604315d8.getClass();
        Intrinsics.checkNotNullParameter(newData, "newData");
        ((ArrayList) c20604315d8.c).addAll(newData);
        c20604315d8.notifyItemInserted(((ArrayList) c20604315d8.c).size());
    }

    public final void onRefreshResult(List<C20605015dF> list) {
        C20603415cz c20603415cz;
        IMContact iMContact;
        if (!this.firstLoaded) {
            this.firstLoaded = true;
            for (C20605015dF c20605015dF : list) {
                Integer num = c20605015dF.LIZ;
                if (num != null && num.intValue() == 4 && C20604415d9.LIZIZ(c20605015dF)) {
                    Object obj = c20605015dF.LIZJ;
                    if ((obj instanceof IMUser) && (c20603415cz = this.viewModel) != null) {
                        if (obj instanceof IMContact) {
                            iMContact = (IMContact) obj;
                        } else {
                            iMContact = null;
                        }
                        c20603415cz.Zk1(iMContact);
                    }
                }
            }
        }
        C20604315d8 c20604315d8 = this.adapter;
        c20604315d8.getClass();
        Intrinsics.checkNotNullParameter(list, "list");
        ((ArrayList) c20604315d8.c).clear();
        ((ArrayList) c20604315d8.c).addAll(list);
        c20604315d8.notifyDataSetChanged();
        toggleEmptyViewState();
    }

    public final void togglePanelMode(int i) {
        ViewStub viewStub;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        TextView textView;
        float fRoundToInt = 0.0f;
        if (i != 1) {
            if (i == 2) {
                KeyboardUtils.dismissKeyboard(this.etSearch);
                View view = this.rootView;
                if (view != null) {
                    if (this.isPad) {
                        fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    view.setBackground(C20604015d5.LIZIZ(fRoundToInt, "#f8f8f8"));
                }
                View view2 = this.searchLayout;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                RecyclerView recyclerView = this.recyclerView;
                if (recyclerView != null) {
                    recyclerView.setBackground(new ColorDrawable(0));
                }
                TextView textView2 = this.etSearch;
                if (textView2 != null) {
                    textView2.setText("");
                    return;
                } else {
                    searchContacts("");
                    return;
                }
            }
            return;
        }
        if (this.searchLayout == null) {
            View view3 = this.rootView;
            TextView textView3 = null;
            if (view3 != null) {
                viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.w0n);
            } else {
                viewStub = null;
            }
            if ((viewStub instanceof ViewStub) && viewStub != null) {
                viewStub.inflate();
            }
            View view4 = this.rootView;
            if (view4 != null) {
                if (this.isPad) {
                    fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                view4.setBackground(C20604015d5.LIZIZ(fRoundToInt, "#ffffff"));
            }
            View view5 = this.rootView;
            if (view5 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.w0l);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.searchLayout = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (this.isPad && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(C20604015d5.LIZIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), "#ffffff"));
            }
            View view6 = this.rootView;
            if (view6 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.hwm)) != null) {
                textView.addTextChangedListener(new TextWatcher() { // from class: X.15cy
                    @Override // android.text.TextWatcher
                    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                    }

                    @Override // android.text.TextWatcher
                    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                    }

                    @Override // android.text.TextWatcher
                    public final void afterTextChanged(Editable editable) {
                        MutableLiveData<String> mutableLiveData;
                        C20603415cz c20603415cz = this.a.viewModel;
                        if (c20603415cz != null && (mutableLiveData = c20603415cz.b) != null) {
                            mutableLiveData.postValue(String.valueOf(editable));
                        }
                    }
                });
                textView.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.15d0
                    @Override // android.widget.TextView.OnEditorActionListener
                    public final boolean onEditorAction(TextView textView4, int i2, KeyEvent keyEvent) {
                        if (i2 != 3 && i2 != 6) {
                            return false;
                        }
                        KeyboardUtils.dismissKeyboard(this.a.etSearch);
                        return false;
                    }
                });
                textView3 = textView;
            }
            this.etSearch = textView3;
            View view7 = this.rootView;
            if (view7 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id._3nq_res_0x7f0ac085)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS40S0100000_2(this, 3005));
            }
            View view8 = this.rootView;
            if (view8 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.i51)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS40S0100000_2(this, 3006));
            }
            View view9 = this.rootView;
            if (view9 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.w0j)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(C20604015d5.LIZIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), "#0D161823"));
            }
        }
        View view10 = this.searchLayout;
        if (view10 != null) {
            view10.setVisibility(0);
        }
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setBackground(new ColorDrawable(-1));
        }
        C20604315d8 c20604315d8 = this.adapter;
        List list = CollectionsKt__CollectionsKt.emptyList();
        c20604315d8.getClass();
        Intrinsics.checkNotNullParameter(list, "list");
        ((ArrayList) c20604315d8.c).clear();
        ((ArrayList) c20604315d8.c).addAll(list);
        c20604315d8.notifyDataSetChanged();
        TextView textView4 = this.etSearch;
        if (textView4 == null) {
            return;
        }
        TimonTransmit.android_view_View_post(textView4, new Runnable() { // from class: X.15d1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TextView textView5 = this.a.etSearch;
                if (textView5 != null) {
                    textView5.requestFocus();
                }
                this.a.showKeyBoard();
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        InvitePanelConfig invitePanelConfig;
        InterfaceC20521715Bs interfaceC20521715Bs;
        Window window;
        Window window2;
        Intrinsics.checkNotNullParameter(view, "view");
        Dialog dialog = getDialog();
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            window2.setDimAmount(0.0f);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setSoftInputMode(48);
        }
        this.rootView = view;
        initView();
        initBiz();
        InvitePanelConfig invitePanelConfig2 = this.config;
        Object parent = null;
        if (invitePanelConfig2 != null && (interfaceC20521715Bs = invitePanelConfig2.LJIIZILJ) != null) {
            interfaceC20521715Bs.onShow(null);
        }
        this.exOrientation = Integer.valueOf(getResources().getConfiguration().orientation);
        View view2 = this.rootView;
        if (view2 != null && (invitePanelConfig = this.config) != null && invitePanelConfig.LJIIL) {
            TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.15cu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object parent2;
                    View view3 = this.a.rootView;
                    if (view3 != null) {
                        parent2 = view3.getParent();
                    } else {
                        parent2 = null;
                    }
                    Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
                    BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent2);
                    if (bottomSheetBehaviorFrom != null) {
                        bottomSheetBehaviorFrom.setHideable(false);
                    }
                }
            });
        }
        if (this.isPad) {
            View view3 = this.rootView;
            if (view3 != null) {
                parent = view3.getParent();
            }
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
            if (bottomSheetBehaviorFrom != null) {
                bottomSheetBehaviorFrom.setPeekHeight(getPanelHeight());
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        int screenWidth;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 375, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        final View viewInflate = inflater.inflate(R.layout.__res_0x7f0d1032, (ViewGroup) null);
        if (this.isPad) {
            i = iRoundToInt;
        } else {
            i = -1;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(i, getPanelHeight());
        if (this.isPad) {
            screenWidth = (ScreenUtils.getScreenWidth(getActivity()) - iRoundToInt) - this.marginInPad;
        } else {
            screenWidth = 0;
        }
        marginLayoutParams.setMarginStart(screenWidth);
        if (this.isPad) {
            marginLayoutParams.setMarginEnd(this.marginInPad);
            marginLayoutParams.bottomMargin = this.marginInPad;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, marginLayoutParams);
        if (this.isPad) {
            viewInflate.setBackground(C20604015d5.LIZIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), "#f8f8f8"));
            TimonTransmit.android_view_View_post(viewInflate, new Runnable() { // from class: X.03nF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view;
                    Object parent = viewInflate.getParent();
                    if ((parent instanceof View) && (view = (View) parent) != null) {
                        view.setBackground(new ColorDrawable(0));
                    }
                }
            });
        }
        return viewInflate;
    }
}
