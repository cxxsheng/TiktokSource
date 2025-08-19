package com.ss.android.ugc.aweme.feed.llm.assist;

import X.AbstractC2285991ETa;
import X.AbstractC2286001ETb;
import X.AbstractC841160WsR;
import X.C056E;
import X.C0XDZ;
import X.C1044620dBJ;
import X.C1225470ht0;
import X.C1319004zB;
import X.C1919850zwy;
import X.C19315110ag;
import X.C1ETF;
import X.C1ETO;
import X.C1ETT;
import X.C1ETU;
import X.C1ETV;
import X.C1ETW;
import X.C1ETX;
import X.C1ETY;
import X.C1ETZ;
import X.C2049407th;
import X.C2286011ETc;
import X.C2286031ETe;
import X.C945090aam;
import X.InterfaceC849230XDa;
import Y.ACListenerS16S0200000_2;
import Y.ARunnableS157S0200000_20;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayViewExtensionsKt;
import com.bytedance.commerce.base.viewmodel.ViewModelLazy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.llm.api.LLMApi;
import com.ss.android.ugc.aweme.feed.llm.assist.IRecommendLlmAssistantService;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.ALambdaS123S0400000_49;
import kotlin.jvm.internal.ALambdaS271S0300000_49;
import kotlin.jvm.internal.ALambdaS45S0500000_49;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class RecommendAssistantChatDialog extends DuxBasicPanel implements C1ETF, C056E, InterfaceC849230XDa {
    public static final C19315110ag Companion = new Object() { // from class: X.10ag
    };
    public static int panelInnerHeaderHeight = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 68, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public int actualPanelContentHeightWithKeyboardHide;
    public IRecommendLlmAssistantService.EnterParams enterParams;
    public int keyboardSize;
    public int lastKeyboardHeight;
    public View parentPanel;
    public RAChatInputView raChatInputView;
    public RAChatRecyclerView raChatRecyclerView;
    public RAMoreMsgToolsView raMoreMsgToolsView;
    public RASoftInputFilterFrameLayout recyclerViewContainer;
    public C0XDZ softInputHeightProvider;
    public View touchOutSize;
    public final Lazy raViewModel$delegate = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C1ETU.class), new ALambdaS857S0100000_26(new ALambdaS880S0100000_49(this, 141), 277), AFLambdaS347S0000000_49.get$arr$(102));
    public final List<C1ETT> onKeyboardChangeListeners = new ArrayList();
    public int panelInputMinHeight = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final int panelContentHeightWithKeyboardShow = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 230, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + this.panelInputMinHeight;
    public final int panelContentHeightWithKeyboardHide = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 320, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + this.panelInputMinHeight;

    public final boolean keyboardIsShowing() {
        if (this.lastKeyboardHeight != 0) {
            return true;
        }
        return false;
    }

    private final C1ETU getRaViewModel() {
        return (C1ETU) this.raViewModel$delegate.getValue();
    }

    @Override // X.C056E
    public boolean canInput() {
        if (getRaViewModel().b.LIZ == 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        Window window;
        super.onStop();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setWindowAnimations(-1);
        }
    }

    /* loaded from: classes33.dex */
    public static final class RAPanelHeader extends AbstractC841160WsR {
        public final View LJII;
        public final Lazy LJIIIIZZ;
        public final TextView LJIIIZ;

        @Override // com.bytedance.dux.panel.header.BasicPanelHeader
        public final View LIZLLL() {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJII, new ViewGroup.LayoutParams(-1, RecommendAssistantChatDialog.panelInnerHeaderHeight));
            TextView textView = this.LJIIIZ;
            String str = "推荐助手";
            String stringValue = ABManager.getInstance().getStringValue(true, "llm_panel_text", 31744, "推荐助手");
            if (stringValue != null) {
                str = stringValue;
            }
            textView.setText(str);
            return this.LJII;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RAPanelHeader(Context context) {
            super(context, false, 6, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(context, "context");
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0927, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            this.LJII = viewInflate;
            this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 243));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.title);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.LJIIIZ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanel, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        View viewFindViewById;
        Window window;
        Window window2;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 131080);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setSoftInputMode(48);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (viewFindViewById = dialog3.findViewById(R.id.v9__res_0x7f0a9185)) != null) {
            CJPayViewExtensionsKt.setDebouncingOnClickListener(viewFindViewById, new ALambdaS933S0100000_49(this, 157));
        } else {
            viewFindViewById = null;
        }
        this.touchOutSize = viewFindViewById;
        IRecommendLlmAssistantService.EnterParams enterParams = this.enterParams;
        if (enterParams != null) {
            enterParams.c = System.currentTimeMillis();
        }
    }

    public final void dismissSafety$common_feed_release() {
        boolean z;
        String str;
        KeyboardUtils.dismissKeyboard(this.raChatInputView);
        dismiss();
        IRecommendLlmAssistantService.EnterParams enterParams = this.enterParams;
        if (enterParams == null || enterParams.c == 0) {
            return;
        }
        List<AbstractC2285991ETa> list = CollectionsKt___CollectionsKt.toList(getRaViewModel().a.b);
        if ((list instanceof Collection) && list.isEmpty()) {
            z = true;
        } else {
            loop0: for (AbstractC2285991ETa abstractC2285991ETa : list) {
                if (abstractC2285991ETa instanceof C1ETW) {
                    C1ETW c1etw = (C1ETW) abstractC2285991ETa;
                    z = false;
                    if (c1etw != null) {
                        List<C1ETO> list2 = c1etw.f;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator<T> it = list2.iterator();
                            while (it.hasNext()) {
                                if (((C1ETO) it.next()).c == 0) {
                                    break loop0;
                                }
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
            z = true;
        }
        boolean z2 = !z;
        long jCurrentTimeMillis = System.currentTimeMillis() - enterParams.c;
        HashMap map = new HashMap();
        map.put("stay_duration", String.valueOf(jCurrentTimeMillis));
        if (z2) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("if_valid", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_page_reco_assistant", map, "com.ss.android.ugc.aweme.feed.llm.assist.RAMobHelper", "com.ss.android.ugc.aweme.feed.llm.assist.RAMobHelper", "mobExitRecoAsisstant", "(JZ)V", "0");
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        C0XDZ c0xdz = this.softInputHeightProvider;
        if (c0xdz != null) {
            c0xdz.c = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c0xdz);
        }
        this.onKeyboardChangeListeners.clear();
        DialogShowingManager.Companion companion = DialogShowingManager.Companion;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        companion.getInstance(contextRequireContext).setRecommendLlmAsistantPanelState(false);
    }

    private final void onAdjustResize(int i) {
        int i2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int screenHeight;
        View view = this.parentPanel;
        if (view == null) {
            return;
        }
        if (i > 0) {
            if (this.actualPanelContentHeightWithKeyboardHide == 0) {
                View view2 = this.touchOutSize;
                if (view2 != null) {
                    screenHeight = view2.getHeight();
                } else {
                    screenHeight = UIUtils.getScreenHeight(getContext());
                }
                this.actualPanelContentHeightWithKeyboardHide = Math.min(this.panelContentHeightWithKeyboardShow, (screenHeight - i) - panelInnerHeaderHeight);
            }
            CJPayViewExtensionsKt.setMargins(view, 0, 0, 0, i);
            C1044620dBJ.LJJJLL(view, this.actualPanelContentHeightWithKeyboardHide);
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            i2 = marginLayoutParams.bottomMargin;
        } else {
            i2 = 0;
        }
        C1044620dBJ.LJJJLL(view, i2 + this.actualPanelContentHeightWithKeyboardHide);
        CJPayViewExtensionsKt.setMargins(view, 0, 0, 0, 0);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        IRecommendLlmAssistantService.EnterParams enterParams;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            enterParams = (IRecommendLlmAssistantService.EnterParams) arguments.getParcelable("enter_params");
        } else {
            enterParams = null;
        }
        this.enterParams = enterParams;
        if (enterParams != null) {
            String enterFrom = enterParams.a;
            String enterMethod = enterParams.b;
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            HashMap map = new HashMap();
            map.put("enter_from", enterFrom);
            map.put("enter_method", enterMethod);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_page_reco_assistant", map, "com.ss.android.ugc.aweme.feed.llm.assist.RAMobHelper", "com.ss.android.ugc.aweme.feed.llm.assist.RAMobHelper", "mobEnterRecoAsisstant", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
    }

    @Override // X.C056E
    public void onInput(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        C1ETU raViewModel = getRaViewModel();
        raViewModel.getClass();
        C1ETZ c1etz = new C1ETZ(keyword, new AbstractC2286001ETb() { // from class: X.1ETg
        });
        c1etz.b = true;
        C2286031ETe c2286031ETe = new C2286031ETe(c1etz.a);
        raViewModel.a.LIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC2285991ETa[]{c1etz, c2286031ETe}), C1ETY.LIZ(true));
        Lazy lazy = LLMApi.LIZ;
        LLMApi.LIZ(0, keyword, raViewModel.d, new ALambdaS880S0100000_49(raViewModel, 146), new ALambdaS880S0100000_49(raViewModel, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), new ALambdaS521S0200000_49(raViewModel, c2286031ETe, 27), new ALambdaS521S0200000_49(raViewModel, c2286031ETe, 28));
    }

    @Override // X.InterfaceC849230XDa
    public void onSoftInputHeightChanged(int i) {
        RAChatInputView rAChatInputView;
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSoftInputHeightChanged height= ");
        sb.append(i);
        C1225470ht0.LIZ("RecommendAssistantChatDialog", StringBuilderCache.release(sb));
        if (this.lastKeyboardHeight != i) {
            this.lastKeyboardHeight = i;
            if (i > 0) {
                this.keyboardSize = i;
            } else if (i == 0 && (rAChatInputView = this.raChatInputView) != null) {
                rAChatInputView.a.clearFocus();
                rAChatInputView.a.setFocusable(false);
                rAChatInputView.a.setFocusableInTouchMode(false);
            }
            onAdjustResize(this.lastKeyboardHeight);
            for (C1ETT c1ett : this.onKeyboardChangeListeners) {
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                c1ett.LIZ(z);
            }
        }
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        RAChatRecyclerAdapter raChatRecyclerAdapter;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.recyclerViewContainer = (RASoftInputFilterFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.container);
        RAChatRecyclerView rAChatRecyclerView = (RAChatRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.va__res_0x7f0a8bff);
        if (rAChatRecyclerView != null) {
            this.onKeyboardChangeListeners.add(rAChatRecyclerView);
            final Ref.FloatRef floatRef = new Ref.FloatRef();
            final Ref.FloatRef floatRef2 = new Ref.FloatRef();
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(rAChatRecyclerView, new View.OnTouchListener() { // from class: X.0lU3
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    if (motionEvent.getAction() == 0) {
                        floatRef.element = motionEvent.getX();
                        floatRef2.element = motionEvent.getY();
                    }
                    if (this.keyboardIsShowing()) {
                        float scaledTouchSlop = ViewConfiguration.get(view2.getContext()).getScaledTouchSlop();
                        if (Math.abs(floatRef.element - motionEvent.getX()) < scaledTouchSlop && Math.abs(floatRef2.element - motionEvent.getY()) < scaledTouchSlop) {
                            view2.performClick();
                        }
                    }
                    return false;
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rAChatRecyclerView, new ACListenerS16S0200000_2(rAChatRecyclerView, this, 525));
        } else {
            rAChatRecyclerView = null;
        }
        this.raChatRecyclerView = rAChatRecyclerView;
        this.raMoreMsgToolsView = (RAMoreMsgToolsView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.va__res_0x7f0a8c00);
        this.raChatInputView = (RAChatInputView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.va_);
        RAChatRecyclerView rAChatRecyclerView2 = this.raChatRecyclerView;
        if (rAChatRecyclerView2 != null && (raChatRecyclerAdapter = rAChatRecyclerView2.getRaChatRecyclerAdapter()) != null) {
            raChatRecyclerAdapter.a = this;
        }
        RAChatInputView rAChatInputView = this.raChatInputView;
        if (rAChatInputView != null) {
            rAChatInputView.setOnInputListener(this);
        }
        getRaViewModel().c.observe(this, new C1319004zB(new ALambdaS933S0100000_49(this, 158)));
        C1ETU raViewModel = getRaViewModel();
        raViewModel.getClass();
        C2286031ETe c2286031ETe = new C2286031ETe(-1);
        raViewModel.a.LIZ(CollectionsKt__CollectionsJVMKt.listOf(c2286031ETe), C1ETY.LIZ(false));
        Lazy lazy = LLMApi.LIZ;
        LLMApi.LIZ(1, null, null, new ALambdaS880S0100000_49(raViewModel, 144), new ALambdaS880S0100000_49(raViewModel, 145), new ALambdaS521S0200000_49(raViewModel, c2286031ETe, 25), new ALambdaS521S0200000_49(raViewModel, c2286031ETe, 26));
        C0XDZ c0xdz = new C0XDZ(getActivity());
        this.softInputHeightProvider = c0xdz;
        c0xdz.d = ScreenUtils.getFullScreenHeight(c0xdz.a);
        c0xdz.e = Boolean.TRUE;
        if (!c0xdz.isShowing()) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(c0xdz.a.getWindow());
            TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new ARunnableS157S0200000_20(c0xdz, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 5));
        }
        c0xdz.c = this;
    }

    @Override // X.C1ETF
    public void onItemAction(int i, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (!NetworkUtils.isNetworkAvailable(contextRequireContext)) {
            DuxToast.showText(requireContext(), R.string.__res_0x7f111ae7);
            return;
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    C1ETU raViewModel = getRaViewModel();
                    Object obj = args[0];
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.llm.assist.msg.SysRecommendKeyWordsMsg");
                    C1ETW oldMsg = (C1ETW) obj;
                    raViewModel.getClass();
                    Intrinsics.checkNotNullParameter(oldMsg, "oldMsg");
                    C2286031ETe c2286031ETe = new C2286031ETe(oldMsg.a);
                    C1ETV.LJ(raViewModel.a, oldMsg, c2286031ETe);
                    Lazy lazy = LLMApi.LIZ;
                    LLMApi.LIZJ(new ALambdaS880S0100000_49(raViewModel, 142), new ALambdaS880S0100000_49(raViewModel, 143), new ALambdaS271S0300000_49(raViewModel, c2286031ETe, oldMsg, 11), new ALambdaS271S0300000_49(raViewModel, c2286031ETe, oldMsg, 12));
                    C945090aam.LIZ("option", "change", null);
                    return;
                }
                return;
            }
            Object obj2 = args[0];
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.llm.assist.msg.SysKeyWordReplyMsg");
            C1ETX sysKeyWordReplyMsg = (C1ETX) obj2;
            C1ETU raViewModel2 = getRaViewModel();
            raViewModel2.getClass();
            Intrinsics.checkNotNullParameter(sysKeyWordReplyMsg, "sysKeyWordReplyMsg");
            C1ETO c1eto = sysKeyWordReplyMsg.e;
            c1eto.c = 1;
            C1ETX c1etx = new C1ETX(new C1ETO(c1eto.a, c1eto.b, 1, c1eto.d), sysKeyWordReplyMsg.d);
            c1etx.e.c = 1;
            C1ETV c1etv = raViewModel2.a;
            AbstractC2285991ETa abstractC2285991ETa = c1etv.a.get(sysKeyWordReplyMsg.d);
            if (abstractC2285991ETa instanceof C1ETW) {
                raViewModel2.a.LIZIZ(abstractC2285991ETa, ((C1ETW) abstractC2285991ETa).clone(), C1ETY.LIZ(false), true);
            }
            raViewModel2.a.LIZIZ(sysKeyWordReplyMsg, c1etx, C1ETY.LIZ(false), true);
            Lazy lazy2 = LLMApi.LIZ;
            LLMApi.LJIIIIZZ(2, new C2049407th(sysKeyWordReplyMsg.e.d), new ALambdaS123S0400000_49(sysKeyWordReplyMsg, raViewModel2, c1etx, abstractC2285991ETa, 2), new ALambdaS123S0400000_49(sysKeyWordReplyMsg, raViewModel2, c1etx, abstractC2285991ETa, 3));
            C945090aam.LIZ("option_confirm", "cancel", sysKeyWordReplyMsg.e.a);
            return;
        }
        Object obj3 = args[0];
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.llm.assist.msg.SysRecommendKeyWord");
        C1ETO recommendKeyWord = (C1ETO) obj3;
        C1ETU raViewModel3 = getRaViewModel();
        Object obj4 = args[1];
        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.llm.assist.msg.SysRecommendKeyWordsMsg");
        C1ETW sysRecommendKeyWordMsg = (C1ETW) obj4;
        raViewModel3.getClass();
        Intrinsics.checkNotNullParameter(recommendKeyWord, "recommendKeyWord");
        Intrinsics.checkNotNullParameter(sysRecommendKeyWordMsg, "sysRecommendKeyWordMsg");
        C2286011ETc c2286011ETc = new C2286011ETc(new C1919850zwy(true, false, 4));
        C1ETX c1etx2 = new C1ETX(recommendKeyWord, sysRecommendKeyWordMsg.a);
        c1etx2.c = c2286011ETc;
        recommendKeyWord.c = 0;
        C1ETW c1etwLIZ = sysRecommendKeyWordMsg.clone();
        raViewModel3.a.LIZIZ(sysRecommendKeyWordMsg, c1etwLIZ, C1ETY.LIZ(false), true);
        raViewModel3.a.LIZ(CollectionsKt__CollectionsJVMKt.listOf(c1etx2), c2286011ETc);
        Lazy lazy3 = LLMApi.LIZ;
        LLMApi.LJIIIIZZ(1, new C2049407th(recommendKeyWord.d), new ALambdaS45S0500000_49(recommendKeyWord, raViewModel3, c1etwLIZ, sysRecommendKeyWordMsg, c1etx2, 0), new ALambdaS45S0500000_49(recommendKeyWord, raViewModel3, c1etwLIZ, sysRecommendKeyWordMsg, c1etx2, 1));
        C945090aam.LIZ("option", "item", recommendKeyWord.a);
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanel, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        if (viewOnCreateView != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.eo);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.parentPanel = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
            layoutParams.height = this.panelContentHeightWithKeyboardHide;
        }
        return viewOnCreateView;
    }
}
