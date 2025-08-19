package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.operation;

import X.AbstractC1206910hP4;
import X.C0UT7;
import X.C0YN2;
import X.C0Z4V;
import X.C0Z4X;
import X.C0ZHL;
import X.C1186000grL;
import X.C1190700gyv;
import X.C1200500hEj;
import X.C1203130hIy;
import X.C1205140hMD;
import X.C1206590hOY;
import X.C1207840hQZ;
import X.C1207860hQb;
import X.C1207920hQh;
import X.C1208010hQq;
import X.C1208070hQw;
import X.C1208080hQx;
import X.C1208180hR7;
import X.C1208620hRp;
import X.C1210200hUN;
import X.C2285801ESh;
import X.C896600Yzf;
import X.C897720Z3n;
import X.C898510Z6o;
import X.C942003fT;
import X.InterfaceC1203780hK1;
import X.InterfaceC1206880hP1;
import X.InterfaceC1206940hP7;
import X.InterfaceC1207880hQd;
import X.InterfaceC1207930hQi;
import X.InterfaceC1207940hQj;
import X.InterfaceC1208040hQt;
import X.InterfaceC1208200hR9;
import X.InterfaceC891850Ys0;
import Y.ACListenerS19S0200000_6;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.Layout;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.larus.business.markdown.api.view.text.IMarkdownTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.operation.OperationLikeState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiTTSViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.core.StateType;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.voice.AiChatVoiceBroadcastStateValue;
import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;
import com.ss.android.ugc.aweme.search.module.OperationType;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS108S1200000_26;
import kotlin.jvm.internal.ALambdaS154S1200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class AiChatOperationModule extends BaseModule implements InterfaceC1206940hP7<C1206590hOY> {
    public final C1207920hQh d;
    public final Map<String, OperationLikeState> e = new LinkedHashMap();
    public final Map<String, List<InterfaceC1207940hQj>> f = new LinkedHashMap();
    public final Map<String, List<InterfaceC1208040hQt>> g = new LinkedHashMap();
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 749));
    public final C1208180hR7 i = new C1208180hR7();
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 748));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 750));
    public final C1207840hQZ l = new C1207840hQZ(this);

    /* renamed from: m, reason: collision with root package name */
    public final C1207860hQb f12030m = new JsEventSubscriber() { // from class: X.0hQb
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            XReadableMap params;
            String string;
            XReadableMap params2;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            XReadableMap params3 = jsEvent.getParams();
            if ((params3 == null || !params3.getBoolean("is_from_na")) && (params = jsEvent.getParams()) != null && (string = params.getString("search_id")) != null && (params2 = jsEvent.getParams()) != null) {
                double d = params2.getDouble("like_status");
                if (MathKt__MathJVMKt.roundToInt(d) > 0) {
                    this.a.l.LJIIJ(string, OperationType.LIKE, new C405880Fp1(true));
                    return;
                }
                if (MathKt__MathJVMKt.roundToInt(d) < 0) {
                    this.a.l.LJIIJ(string, OperationType.DISLIKE, new C961430b18(null, true));
                } else if (this.a.l.LJFF(string) == OperationLikeState.LIKE) {
                    this.a.l.LJIIJ(string, OperationType.LIKE, new C405880Fp1(true));
                } else {
                    this.a.l.LJIIJ(string, OperationType.DISLIKE, new C961430b18(null, true));
                }
            }
        }
    };

    public final C0Z4V I0() {
        return (C0Z4V) this.j.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        super.onDetach();
        EventCenter.unregisterJsEventSubscriber("search_ai_like_action", this.f12030m);
    }

    public final C1203130hIy J0() {
        FragmentActivity fragmentActivity;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null) {
            return C897720Z3n.LIZ(fragmentActivity);
        }
        return null;
    }

    public final AiTTSViewModel K0() {
        FragmentActivity fragmentActivity;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null) {
            return C1190700gyv.LIZ(fragmentActivity);
        }
        return null;
    }

    public final C0Z4V L0() {
        Fragment fragment;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null) {
            return C0Z4X.LIZ(fragment);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        C1205140hMD c1205140hMD;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0LJIILIIL;
        InterfaceC1206880hP1 interfaceC1206880hP1;
        AbstractC1206910hP4 abstractC1206910hP4;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        C0Z4V c0z4vI0 = I0();
        if (c0z4vI0 != null && (c1205140hMD = c0z4vI0.b) != null && (interfaceC891850Ys0LJIILIIL = c1205140hMD.LJIILIIL()) != null && (interfaceC1206880hP1 = (InterfaceC1206880hP1) interfaceC891850Ys0LJIILIIL.LLZLI(InterfaceC1206880hP1.class)) != null && (abstractC1206910hP4 = (AbstractC1206910hP4) interfaceC1206880hP1.LIZ(StateType.VOICE_BROADCAST)) != null) {
            abstractC1206910hP4.LIZ(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC891850Ys0) {
            obj = next;
        }
        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj;
        if (interfaceC891850Ys0 != null) {
            interfaceC891850Ys0.f(InterfaceC1208200hR9.class, new ALambdaS857S0100000_26(this, 751));
        }
        EventCenter.registerJsEventSubscriber("search_ai_like_action", this.f12030m);
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0hQb] */
    public AiChatOperationModule(C1207920hQh c1207920hQh) {
        this.d = c1207920hQh;
    }

    @Override // X.InterfaceC1206940hP7
    public final void LLIZ(C1206590hOY c1206590hOY, C1206590hOY c1206590hOY2) {
        String str;
        boolean z;
        C1206590hOY c1206590hOY3 = c1206590hOY;
        C1206590hOY c1206590hOY4 = c1206590hOY2;
        String str2 = c1206590hOY4.LIZIZ;
        if (c1206590hOY3 != null) {
            str = c1206590hOY3.LIZIZ;
        } else {
            str = null;
        }
        for (Map.Entry entry : ((LinkedHashMap) this.g).entrySet()) {
            if (Intrinsics.areEqual(entry.getKey(), str2)) {
                for (InterfaceC1208040hQt interfaceC1208040hQt : (Iterable) entry.getValue()) {
                    if (c1206590hOY4.LIZ == AiChatVoiceBroadcastStateValue.BROADCASTING) {
                        z = true;
                    } else {
                        z = false;
                    }
                    interfaceC1208040hQt.LLZLLIL(z);
                }
            }
            if (!Intrinsics.areEqual(str, str2) && Intrinsics.areEqual(entry.getKey(), str)) {
                Iterator it = ((Iterable) entry.getValue()).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1208040hQt) it.next()).LLZLLIL(false);
                }
            }
        }
    }

    public static Pair M0(int i, int i2, IMarkdownTextView iMarkdownTextView, boolean z) {
        int primaryHorizontal;
        int primaryHorizontal2;
        int lineBottom;
        Layout layout = iMarkdownTextView.asTextView().getLayout();
        if (layout == null) {
            return null;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(iMarkdownTextView.asTextView(), iArr);
        if (layout.getLineForOffset(i) != layout.getLineForOffset(i2)) {
            primaryHorizontal2 = iArr[0];
            primaryHorizontal = ((iMarkdownTextView.asTextView().getWidth() + primaryHorizontal2) - primaryHorizontal2) / 2;
        } else {
            primaryHorizontal = iArr[0] + ((int) layout.getPrimaryHorizontal(i));
            primaryHorizontal2 = ((iArr[0] + ((int) layout.getPrimaryHorizontal(i2 - 1))) - primaryHorizontal) / 2;
        }
        int i3 = primaryHorizontal2 + primaryHorizontal;
        int i4 = iArr[1];
        if (z) {
            lineBottom = layout.getLineTop(layout.getLineForOffset(i));
        } else {
            lineBottom = layout.getLineBottom(layout.getLineForOffset(i2));
        }
        return new Pair(Integer.valueOf(i3), Integer.valueOf(i4 + lineBottom));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v6, types: [T, android.view.View, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v8 */
    public final PopupWindow N0(final String searchId, final Integer num, final Integer num2, final IMarkdownTextView iMarkdownTextView, RecyclerView recyclerView, final String str, Map<String, ? extends Object> map) {
        String string;
        FragmentActivity fragmentActivity;
        Pair pairM0;
        Pair pairM02;
        AiContainerScene aiContainerScene;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        Pair pair;
        ImageView imageView;
        int iRoundToInt;
        C1205140hMD c1205140hMD;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ;
        C1205140hMD c1205140hMD2;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0LJIILIIL;
        C896600Yzf c896600Yzf;
        Layout layout = iMarkdownTextView.asTextView().getLayout();
        if (num != null && num2 != null && layout != null) {
            try {
                string = iMarkdownTextView.asTextView().getText().subSequence(num.intValue(), num2.intValue()).toString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.mod.ope3.AiChatOperationModule", "showTextSelectionPopupWindow", "java/lang/Exception", ProfileManager.VERSION);
                string = null;
            }
            if (string == null) {
                C1200500hEj.LIZIZ("AiChatOperation", "SelectTextMenu: show long press sub menu fail, text is null");
                return null;
            }
            C1200500hEj.LIZIZ("AiChatOperation", "SelectTextMenu: show long press sub menu start=" + num + ", end=" + num2 + ", searchText=" + string);
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 == null || (fragmentActivity = c0zhlB0.LIZJ) == null || (pairM0 = M0(num.intValue(), num2.intValue(), iMarkdownTextView, true)) == null || (pairM02 = M0(num.intValue(), num2.intValue(), iMarkdownTextView, false)) == null) {
                return null;
            }
            final C1207840hQZ handler = this.l;
            final ALambdaS108S1200000_26 aLambdaS108S1200000_26 = new ALambdaS108S1200000_26(this, (AiChatOperationModule) map, (Map<String, ? extends Object>) searchId, (String) 2);
            Intrinsics.checkNotNullParameter(searchId, "searchId");
            Intrinsics.checkNotNullParameter(handler, "handler");
            C1208180hR7 c1208180hR7 = handler.LIZ.i;
            C1208080hQx[] c1208080hQxArr = new C1208080hQx[2];
            String strLJIIIIZZ = SearchTool.LJIIIIZZ(R.string.__res_0x7f1177ff);
            String str2 = "";
            if (strLJIIIIZZ == null) {
                strLJIIIIZZ = "";
            }
            OperationType operationType = OperationType.COPY;
            c1208180hR7.getClass();
            c1208080hQxArr[0] = new C1208080hQx(strLJIIIIZZ, operationType, R.drawable.__res_0x7f08538a, null, null, null, new Function2<C1208080hQx<C1208070hQw>, C1208070hQw, Unit>() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.operation.OperationMenuUtils$getAiAnswerCardTextSelectionChildMenu$menuList$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C1208080hQx<C1208070hQw> c1208080hQx, C1208070hQw c1208070hQw) {
                    InterfaceC1207930hQi interfaceC1207930hQi;
                    InterfaceC1207880hQd textSelector;
                    C1208070hQw childPopupContext = c1208070hQw;
                    Intrinsics.checkNotNullParameter(c1208080hQx, "<unused var>");
                    Intrinsics.checkNotNullParameter(childPopupContext, "childPopupContext");
                    Function1<String, Unit> function1 = aLambdaS108S1200000_26;
                    if (function1 != null) {
                        function1.invoke("click_copy");
                    }
                    handler.LJIIJ(searchId, OperationType.COPY, new C0UT7(C2285801ESh.LIZ(iMarkdownTextView, num, num2, 16)));
                    PopupWindow popupWindow = childPopupContext.LJII;
                    if (popupWindow != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
                    }
                    IMarkdownTextView iMarkdownTextView2 = iMarkdownTextView;
                    if ((iMarkdownTextView2 instanceof InterfaceC1207930hQi) && (interfaceC1207930hQi = (InterfaceC1207930hQi) iMarkdownTextView2) != null && (textSelector = interfaceC1207930hQi.getTextSelector()) != null && textSelector.LIZJ()) {
                        textSelector.LJFF();
                    }
                    return Unit.INSTANCE;
                }
            }, 56);
            String strLJIIIIZZ2 = SearchTool.LJIIIIZZ(R.string.__res_0x7f117803);
            if (strLJIIIIZZ2 != null) {
                str2 = strLJIIIIZZ2;
            }
            final String str3 = string;
            c1208080hQxArr[1] = new C1208080hQx(str2, OperationType.SEARCH, R.drawable.__res_0x7f085390, null, null, null, new Function2<C1208080hQx<C1208070hQw>, C1208070hQw, Unit>() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.operation.OperationMenuUtils$getAiAnswerCardTextSelectionChildMenu$menuList$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C1208080hQx<C1208070hQw> c1208080hQx, C1208070hQw c1208070hQw) {
                    InterfaceC1207930hQi interfaceC1207930hQi;
                    InterfaceC1207880hQd textSelector;
                    C1208070hQw childPopupContext = c1208070hQw;
                    Intrinsics.checkNotNullParameter(c1208080hQx, "<unused var>");
                    Intrinsics.checkNotNullParameter(childPopupContext, "childPopupContext");
                    Function1<String, Unit> function1 = aLambdaS108S1200000_26;
                    if (function1 != null) {
                        function1.invoke("click_search");
                    }
                    handler.LJIIJ(searchId, OperationType.SEARCH, new C1186000grL(str3, str));
                    PopupWindow popupWindow = childPopupContext.LJII;
                    if (popupWindow != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
                    }
                    IMarkdownTextView iMarkdownTextView2 = iMarkdownTextView;
                    if ((iMarkdownTextView2 instanceof InterfaceC1207930hQi) && (interfaceC1207930hQi = (InterfaceC1207930hQi) iMarkdownTextView2) != null && (textSelector = interfaceC1207930hQi.getTextSelector()) != null && textSelector.LIZJ()) {
                        textSelector.LJFF();
                    }
                    return Unit.INSTANCE;
                }
            }, 56);
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(c1208080hQxArr);
            C0Z4V c0z4vI0 = I0();
            if (c0z4vI0 == null || (c1205140hMD2 = c0z4vI0.b) == null || (interfaceC891850Ys0LJIILIIL = c1205140hMD2.LJIILIIL()) == null || (c896600Yzf = (C896600Yzf) interfaceC891850Ys0LJIILIIL.LLZLI(C896600Yzf.class)) == null || (aiContainerScene = c896600Yzf.LIZIZ) == null) {
                aiContainerScene = AiContainerScene.MAIN_BOT;
            }
            C0Z4V c0z4vL0 = L0();
            if (c0z4vL0 != null && (c1205140hMD = c0z4vL0.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null) {
                interfaceC1203780hK1LJ.LLLLLJIL(searchId, true);
            }
            ?? r3 = 0;
            C1208070hQw c1208070hQw = new C1208070hQw(fragmentActivity, pairM0, pairM02, iMarkdownTextView.asTextView(), listMutableListOf, recyclerView, new C1208010hQq(C942003fT.LIZ(aiContainerScene), C942003fT.LIZIZ(aiContainerScene)), new ALambdaS154S1200000_26((Map) map, (Map<String, ? extends Object>) this, (AiChatOperationModule) searchId, (String) 2));
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime - C1208620hRp.LIZJ < 300) {
                z = false;
            } else {
                C1208620hRp.LIZJ = jElapsedRealtime;
                z = true;
            }
            if (!z) {
                return null;
            }
            C1208620hRp.LIZIZ.getClass();
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            Activity activity = c1208070hQw.LIZ;
            LinearLayout linearLayout = new LinearLayout(activity);
            int i2 = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-2, -2));
            linearLayout.setPadding(iRoundToInt2, iRoundToInt2, iRoundToInt2, iRoundToInt2);
            linearLayout.setOrientation(1);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Iterator<T> it = c1208070hQw.LJ.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                C1208080hQx c1208080hQx = (C1208080hQx) it.next();
                int i4 = i3 % 5;
                if (i4 == 0) {
                    if (i3 >= 5) {
                        View view = new View(activity);
                        i4 = 0;
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        layoutParams.bottomMargin = iRoundToInt2;
                        layoutParams.topMargin = iRoundToInt2;
                        layoutParams.leftMargin = iRoundToInt2;
                        layoutParams.rightMargin = iRoundToInt2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f0600f2));
                        linearLayout.addView(view);
                    } else {
                        i4 = 0;
                    }
                    ?? linearLayout2 = new LinearLayout(activity);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, new LinearLayout.LayoutParams(i2, i2));
                    linearLayout2.setOrientation(r3);
                    float f = 4;
                    linearLayout2.setPadding(r3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), r3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    objectRef.element = linearLayout2;
                    linearLayout.addView(linearLayout2);
                }
                if (c1208080hQx.LIZLLL != null) {
                    SmartImageView smartImageView = new SmartImageView(activity);
                    float f2 = 24;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                    FrescoHelper.LIZ(smartImageView, c1208080hQx.LIZLLL);
                    imageView = smartImageView;
                } else {
                    ImageView imageView2 = new ImageView(activity);
                    float f3 = 24;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                    imageView2.setImageResource(c1208080hQx.LIZJ);
                    imageView = imageView2;
                }
                TextView textView = new TextView(activity);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new LinearLayout.LayoutParams(i2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 23, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                textView.setText(c1208080hQx.LIZ);
                textView.setGravity(81);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.TextPrimary));
                if (c1208070hQw.LJI.LIZ) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                textView.setTextSize(0, iRoundToInt);
                LinearLayout linearLayout3 = new LinearLayout(activity);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -2);
                if (i4 != 0) {
                    layoutParams2.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout3, layoutParams2);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(1);
                linearLayout3.addView(imageView);
                linearLayout3.addView(textView);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout3, new ACListenerS19S0200000_6(c1208080hQx, c1208070hQw, 156));
                i3++;
                ViewGroup viewGroup = (ViewGroup) objectRef.element;
                if (viewGroup != null) {
                    viewGroup.addView(linearLayout3);
                }
                i2 = -2;
                r3 = 0;
            }
            Context context = c1208070hQw.LIZLLL.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DuxPopoverLayout duxPopoverLayout = new DuxPopoverLayout(context);
            duxPopoverLayout.setUseDefaultView(r3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxPopoverLayout, new FrameLayout.LayoutParams(i2, i2));
            duxPopoverLayout.setMBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1208070hQw.LIZLLL.getContext(), c1208070hQw.LJI.LIZIZ));
            duxPopoverLayout.setGravity(17);
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 29) {
                z2 = true;
            } else {
                z2 = false;
            }
            duxPopoverLayout.setMNeedArrow(z2);
            duxPopoverLayout.setMNeedShadow(r3);
            duxPopoverLayout.setCornerRadius(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            duxPopoverLayout.addView(linearLayout);
            int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            duxPopoverLayout.measure(r3, r3);
            if (c1208070hQw.LIZIZ.getSecond().intValue() < C0YN2.LIZLLL(c1208070hQw.LJFF)[1] + duxPopoverLayout.getMHeight() + iRoundToInt3) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3) {
                i = 3;
            } else {
                i = 0;
            }
            duxPopoverLayout.setBubbleOrientation(i);
            duxPopoverLayout.f7514m = (duxPopoverLayout.getMWidth() + (DuxPopoverLayout.C * 2)) / 2.0f;
            duxPopoverLayout.n = i;
            PopupWindow popupWindow = new PopupWindow(duxPopoverLayout, -2, -2);
            popupWindow.setElevation(50.0f);
            duxPopoverLayout.setMNeedShadow(r3);
            duxPopoverLayout.LIZ(duxPopoverLayout.getMWidth(), duxPopoverLayout.getMHeight());
            popupWindow.getContentView().setOutlineProvider(new C1210200hUN(duxPopoverLayout));
            if (i5 >= 28) {
                popupWindow.getContentView().setOutlineSpotShadowColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#8C000000"));
            }
            popupWindow.getContentView().setClipToOutline(true);
            if (z3) {
                pair = TuplesKt.to(Integer.valueOf(c1208070hQw.LIZIZ.getFirst().intValue() - (duxPopoverLayout.getMeasuredWidth() / 2)), Integer.valueOf((c1208070hQw.LIZIZ.getSecond().intValue() - duxPopoverLayout.getMeasuredHeight()) - iRoundToInt3));
            } else {
                pair = TuplesKt.to(Integer.valueOf(c1208070hQw.LIZJ.getFirst().intValue() - (duxPopoverLayout.getMeasuredWidth() / 2)), Integer.valueOf(c1208070hQw.LIZJ.getSecond().intValue() + iRoundToInt3));
            }
            popupWindow.update();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindow, c1208070hQw.LIZLLL, r3, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
            Function0<Unit> function0 = c1208070hQw.LJIIIIZZ;
            if (function0 != null) {
                function0.invoke();
            }
            c1208070hQw.LJII = popupWindow;
            return popupWindow;
        }
        C1200500hEj.LIZIZ("AiChatOperation", "SelectTextMenu: show long press sub menu fail, param is invalid");
        return null;
    }
}
