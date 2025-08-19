package com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive;

import X.C048A;
import X.C09EY;
import X.C1377430lq6;
import X.C1377450lq8;
import X.C1377470lqA;
import X.C1377580lqL;
import X.C1377650lqS;
import X.C1377660lqT;
import X.C1377670lqU;
import X.C1377680lqV;
import X.C1377690lqW;
import X.C1435805cv;
import X.C1740710vI2;
import X.C1754270vdu;
import X.C1865790yXm;
import X.C1866710yZG;
import X.C2145108Lu;
import X.C2145408Lx;
import X.C2274508ou;
import X.C2379809Eb;
import X.C559630LqQ;
import X.InterfaceC1377440lq7;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS66S0100000_29;
import Y.ACallableS19S1100000_34;
import Y.AContinuationS677S0100000_29;
import Y.AObserverS238S0100000_4;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.sdk.account.utils.ToastUtils;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class SkylightInteractiveFragment extends DialogFragment implements SceneInterface {
    public static final C1377680lqV Companion = new Object() { // from class: X.0lqV
    };
    public View currentTarget;
    public C1377660lqT highLightMask;
    public C1377580lqL panel;
    public final InterfaceC1377440lq7 provider;
    public View rootView;
    public final Map<String, String> transparentMobExtra;
    public C1377430lq6 viewModel;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/chat/skylightinteractive/SkylightInteractiveFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SkylightInteractiveFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        com_ss_android_ugc_aweme_im_sdk_chat_skylightinteractive_SkylightInteractiveFragment_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    public final InterfaceC1377440lq7 getProvider() {
        return this.provider;
    }

    public final Map<String, String> getTransparentMobExtra() {
        return this.transparentMobExtra;
    }

    public final C1377660lqT getHighLightMask() {
        C1377660lqT c1377660lqT = this.highLightMask;
        if (c1377660lqT != null) {
            return c1377660lqT;
        }
        Intrinsics.throwUninitializedPropertyAccessException("highLightMask");
        return null;
    }

    public final C1377580lqL getPanel() {
        C1377580lqL c1377580lqL = this.panel;
        if (c1377580lqL != null) {
            return c1377580lqL;
        }
        Intrinsics.throwUninitializedPropertyAccessException("panel");
        return null;
    }

    public final View getRootView() {
        View view = this.rootView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootView");
        return null;
    }

    public final C1377430lq6 getViewModel() {
        C1377430lq6 c1377430lq6 = this.viewModel;
        if (c1377430lq6 != null) {
            return c1377430lq6;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    private final void initPanel() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.lar);
        C1377580lqL c1377580lqL = new C1377580lqL(this);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        c1377580lqL.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        setPanel(c1377580lqL);
    }

    private final void initObserveEvent() {
        getViewModel().c.observe(this, new AObserverS238S0100000_4(this, 48));
        getViewModel().e.observe(this, new C2274508ou(new ALambdaS888S0100000_4(this, 292)));
        getViewModel().d.observe(this, new C2274508ou(new ALambdaS888S0100000_4(this, 293)));
    }

    private final void initHighLightMask() {
        ViewGroup viewGroup;
        int iIndexOfChild;
        Integer numValueOf;
        String str;
        String string;
        C048A c048a;
        TextView textView;
        CharSequence text;
        WeakReference<View> cloneRef;
        View view;
        String str2;
        C09EY c09ey;
        View rootView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.kni);
        C1377660lqT c1377660lqT = new C1377660lqT(this);
        Intrinsics.checkNotNull(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.kni);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        CloneLayout cloneLayout = (CloneLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        c1377660lqT.LIZJ = cloneLayout;
        if (cloneLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("highLightLayout");
            cloneLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(cloneLayout, new ACListenerS40S0100000_2(c1377660lqT, 4626));
        View selectedItem = this.provider.M0();
        Intrinsics.checkNotNullParameter(selectedItem, "selectedItem");
        ViewParent parent = selectedItem.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null && (iIndexOfChild = viewGroup.indexOfChild(selectedItem)) != -1) {
            C1377650lqS c1377650lqS = new C1377650lqS(c1377660lqT.LIZ);
            Context context = selectedItem.getContext();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(selectedItem, R.id._4u9_res_0x7f0ac800);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                numValueOf = Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getVisibility());
            } else {
                numValueOf = null;
            }
            if (numValueOf != null && numValueOf.intValue() == 0) {
                c1377650lqS.LJII = true;
            } else {
                c1377650lqS.LJII = false;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(selectedItem, R.id.bed);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                Intrinsics.checkNotNull(context);
                C09EY c09ey2 = new C09EY(context);
                c09ey2.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                c1377650lqS.LIZIZ = c09ey2;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(selectedItem, R.id.user_name);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                C2145408Lx c2145408Lx = new C2145408Lx(context);
                c2145408Lx.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                c1377650lqS.LIZJ = c2145408Lx;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(selectedItem, R.id.nlg);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                C2145408Lx c2145408Lx2 = new C2145408Lx(context);
                c2145408Lx2.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
                c1377650lqS.LIZLLL = c2145408Lx2;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(selectedItem, R.id.mxo);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                C2145408Lx c2145408Lx3 = new C2145408Lx(context);
                c2145408Lx3.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
                c1377650lqS.LJ = c2145408Lx3;
            }
            Intrinsics.checkNotNull(context);
            C048A c048a2 = new C048A(context);
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(selectedItem, iArr);
            c048a2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c048a2.getContext(), R.color.__res_0x7f060117));
            C2145108Lu c2145108Lu = new C2145108Lu(selectedItem.getWidth(), selectedItem.getHeight());
            c2145108Lu.LIZ = iArr[0];
            c2145108Lu.LIZIZ = iArr[1];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c048a2, c2145108Lu);
            c048a2.b.set(0, 0, c048a2.getLayoutParams().width, c048a2.getLayoutParams().height);
            c1377650lqS.LJFF = c048a2;
            C2379809Eb c2379809Eb = new C2379809Eb(context);
            c2379809Eb.LIZ(selectedItem);
            c1377650lqS.LJI = c2379809Eb;
            if (!c1377650lqS.LJII && (c09ey = c1377650lqS.LIZIZ) != null) {
                c09ey.setShowBorder(true);
            }
            C2379809Eb c2379809Eb2 = c1377650lqS.LJI;
            if (c2379809Eb2 != null) {
                c2379809Eb2.setShowMask(false);
            }
            C1377430lq6 c1377430lq6LIZ = C1377450lq8.LIZ(c1377650lqS.LIZ);
            C048A c048a3 = c1377650lqS.LJFF;
            if (c048a3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c048a3, new ACListenerS66S0100000_29(c1377430lq6LIZ, 73));
                C09EY c09ey3 = c1377650lqS.LIZIZ;
                if (c09ey3 != null) {
                    c1377430lq6LIZ.getClass();
                    c1377430lq6LIZ.e.setValue(c09ey3);
                    C1377470lqA c1377470lqA = c1377430lq6LIZ.j;
                    if (c1377470lqA != null) {
                        Task taskContinueWith = Task.call(new ACallableS19S1100000_34(c1377470lqA.LIZLLL, c1377470lqA.LIZJ, 8), ImThreadManager.LJFF()).continueWith(new C1377690lqW(c1377470lqA.LIZIZ, c1377470lqA.LIZ));
                        Intrinsics.checkNotNullExpressionValue(taskContinueWith, "continueWith(...)");
                        taskContinueWith.continueWith(new AContinuationS677S0100000_29(c1377430lq6LIZ, 1), Task.UI_THREAD_EXECUTOR);
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C1377470lqA c1377470lqA2 = c1377430lq6LIZ.j;
                    if (c1377470lqA2 == null || (str2 = c1377470lqA2.LIZIZ) == null) {
                        str2 = "";
                    }
                    linkedHashMap.put("to_user_id", str2);
                    C1866710yZG.LJFF("show_online_board_interaction", linkedHashMap);
                }
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(selectedItem, R.id.user_name);
            C2145408Lx c2145408Lx4 = c1377650lqS.LIZLLL;
            if (c2145408Lx4 != null && (cloneRef = c2145408Lx4.getCloneRef()) != null && (view = cloneRef.get()) != null && view.getVisibility() == 0) {
                str = "在线";
            } else {
                str = "未在线";
            }
            StringBuilder sb = StringBuilderCache.get();
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 instanceof TextView) && (textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6) != null && (text = textView.getText()) != null) {
                string = text.toString();
            } else {
                string = null;
            }
            sb.append(string);
            sb.append(", ");
            sb.append(str);
            sb.append(", ");
            sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
            C1435805cv.LIZIZ(c1377650lqS.LJFF, StringBuilderCache.release(sb));
            CloneLayout cloneLayout2 = c1377660lqT.LIZJ;
            if (cloneLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("highLightLayout");
                cloneLayout2 = null;
            }
            Intrinsics.checkNotNullParameter(cloneLayout2, "cloneLayout");
            if (c1377650lqS.LIZIZ != null && c1377650lqS.LIZJ != null && (c048a = c1377650lqS.LJFF) != null && c1377650lqS.LJI != null) {
                cloneLayout2.addView(c048a);
                C09EY c09ey4 = c1377650lqS.LIZIZ;
                Intrinsics.checkNotNull(c09ey4);
                cloneLayout2.LIZ(c09ey4);
                C2145408Lx c2145408Lx5 = c1377650lqS.LIZJ;
                Intrinsics.checkNotNull(c2145408Lx5);
                cloneLayout2.LIZ(c2145408Lx5);
                C2145408Lx c2145408Lx6 = c1377650lqS.LIZLLL;
                if (c2145408Lx6 != null) {
                    cloneLayout2.LIZ(c2145408Lx6);
                }
                C2145408Lx c2145408Lx7 = c1377650lqS.LJ;
                if (c2145408Lx7 != null) {
                    cloneLayout2.LIZ(c2145408Lx7);
                }
                cloneLayout2.addView(c1377650lqS.LJI);
            }
            int iMin = Math.min(iIndexOfChild + 4, viewGroup.getChildCount());
            for (int iMax = Math.max(0, iIndexOfChild - 4); iMax < iMin; iMax++) {
                if (iMax != iIndexOfChild) {
                    View view2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, iMax);
                    Intrinsics.checkNotNull(view2);
                    C1377670lqU c1377670lqU = new C1377670lqU();
                    Intrinsics.checkNotNullParameter(view2, "view");
                    C2145408Lx c2145408Lx8 = new C2145408Lx(view2.getContext());
                    c2145408Lx8.LIZ(view2);
                    c1377670lqU.LIZ = c2145408Lx8;
                    Context context2 = view2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    C2379809Eb c2379809Eb3 = new C2379809Eb(context2);
                    c2379809Eb3.LIZ(view2);
                    c1377670lqU.LIZIZ = c2379809Eb3;
                    CloneLayout cloneLayout3 = c1377660lqT.LIZJ;
                    if (cloneLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("highLightLayout");
                        cloneLayout3 = null;
                    }
                    Intrinsics.checkNotNullParameter(cloneLayout3, "cloneLayout");
                    C2145408Lx c2145408Lx9 = c1377670lqU.LIZ;
                    if (c2145408Lx9 != null && c1377670lqU.LIZIZ != null) {
                        Intrinsics.checkNotNull(c2145408Lx9);
                        cloneLayout3.LIZ(c2145408Lx9);
                        cloneLayout3.addView(c1377670lqU.LIZIZ);
                    }
                }
            }
            Rect rect = new Rect();
            viewGroup.getGlobalVisibleRect(rect);
            CloneLayout cloneLayout4 = c1377660lqT.LIZJ;
            if (cloneLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("highLightLayout");
                cloneLayout4 = null;
            }
            IMViewExtKt.setTopMargin(cloneLayout4, rect.top - UIUtils.getStatusBarHeight(viewGroup.getContext()));
        }
        setHighLightMask(c1377660lqT);
    }

    public final void setHighLightMask(C1377660lqT c1377660lqT) {
        Intrinsics.checkNotNullParameter(c1377660lqT, "<set-?>");
        this.highLightMask = c1377660lqT;
    }

    public final void setPanel(C1377580lqL c1377580lqL) {
        Intrinsics.checkNotNullParameter(c1377580lqL, "<set-?>");
        this.panel = c1377580lqL;
    }

    public final void setRootView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.rootView = view;
    }

    public final void setViewModel(C1377430lq6 c1377430lq6) {
        Intrinsics.checkNotNullParameter(c1377430lq6, "<set-?>");
        this.viewModel = c1377430lq6;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f1208d1);
        setViewModel(C1377450lq8.LIZ(this));
        this.currentTarget = this.provider.M0();
        C1377430lq6 viewModel = getViewModel();
        InterfaceC1377440lq7 provider = this.provider;
        Map<String, String> transparentMobExtra = this.transparentMobExtra;
        viewModel.getClass();
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(transparentMobExtra, "transparentMobExtra");
        viewModel.k = provider;
        viewModel.j = provider.LLLZZIL();
        viewModel.i.putAll(transparentMobExtra);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        WindowManager.LayoutParams attributes;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 262176);
        }
        Window window2 = dialogOnCreateDialog.getWindow();
        if (window2 != null && (attributes = window2.getAttributes()) != null) {
            attributes.gravity = 80;
        }
        Window window3 = dialogOnCreateDialog.getWindow();
        if (window3 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window3)) != null && !C1865790yXm.LJIILJJIL()) {
            int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) | 8192;
            if (Build.VERSION.SDK_INT >= 26) {
                iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility |= 16;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility);
        }
        return dialogOnCreateDialog;
    }

    public SkylightInteractiveFragment(InterfaceC1377440lq7 provider, Map<String, String> transparentMobExtra) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(transparentMobExtra, "transparentMobExtra");
        this.provider = provider;
        this.transparentMobExtra = transparentMobExtra;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initHighLightMask();
        initPanel();
        initObserveEvent();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1c75, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        setRootView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return getRootView();
    }

    public void com_ss_android_ugc_aweme_im_sdk_chat_skylightinteractive_SkylightInteractiveFragment_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        if (intent == null) {
            C559630LqQ.LJI(new NullPointerException("data null"), false, false, 14);
            return;
        }
        String stringExtra = intent.getStringExtra("conversation_id");
        if (!TextUtils.isEmpty(stringExtra)) {
            IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
            Intrinsics.checkNotNull(stringExtra);
            iChatRoomServiceLIZIZ.LJLLILLLL(stringExtra, intent, "message", "online_board", null, null, null);
            ToastUtils.showToast(C1740710vI2.LIZJ(), R.string.__res_0x7f1146b1);
            dismissAllowingStateLoss();
        }
    }
}
