package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.module;

import X.C04GS;
import X.C0Z4H;
import X.C0Z9X;
import X.C0ZHL;
import X.C0ZHW;
import X.C1200500hEj;
import X.C1204920hLr;
import X.C1210460hUn;
import X.C888160Ym3;
import X.C898510Z6o;
import X.InterfaceC1207970hQm;
import X.InterfaceC899320Z9r;
import Y.ACListenerS63S0100000_26;
import Y.AObjectS82S0200000_26;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class SearchAiOriginalAskBubbleModule extends BaseModule implements InterfaceC1207970hQm {
    public final C0Z9X d;
    public C04GS e;
    public ConstraintLayout f;
    public ViewGroup g;
    public C0ZHW h;
    public C0Z4H<C898510Z6o> i;
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 595));
    public C1210460hUn k;
    public C1204920hLr l;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        super.onDetach();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroyView() {
        boolean zPush = SceneContextTracker.push(this, "onDestroyView", "business");
        super.onDestroyView();
        SceneContextTracker.pop(zPush);
    }

    public final void J0() {
        C0Z9X c0z9x;
        Aweme aweme;
        int height;
        C1200500hEj.LIZIZ("SearchAiContentAskBubbleModule", "尝试展示气泡");
        C1210460hUn c1210460hUn = null;
        if (this.g != null && this.e != null && B0() != null && this.f != null && (c0z9x = this.d) != null && (aweme = c0z9x.LIZ) != null) {
            String str = c0z9x.LIZJ;
            Intrinsics.checkNotNull(aweme);
            C1210460hUn c1210460hUn2 = this.k;
            if (c1210460hUn2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bubbleData");
                c1210460hUn2 = null;
            }
            String str2 = c1210460hUn2.LJFF;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            C1210460hUn c1210460hUn3 = this.k;
            if (c1210460hUn3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bubbleData");
            } else {
                c1210460hUn = c1210460hUn3;
            }
            String str4 = c1210460hUn.LJ;
            if (str4 != null) {
                str3 = str4;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("ai_chat_button_position", "ai_chat_original_page");
            eventMapBuilderNewBuilder.appendParam("search_id", str2);
            eventMapBuilderNewBuilder.appendParam("search_keyword", str3);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ai_chat_button_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.utils.SearchAiOriginalMobUtils", "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.utils.SearchAiOriginalMobUtils", "mobAiChatButtonShowEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;)V", "0");
            C04GS c04gs = this.e;
            if (c04gs != null) {
                ViewGroup viewGroup = this.g;
                if (viewGroup != null) {
                    height = viewGroup.getHeight();
                } else {
                    height = 0;
                }
                c04gs.setPadding(0, 0, 0, height + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c04gs, R.id.abw), new ACListenerS63S0100000_26(this, 46));
                ConstraintLayout constraintLayout = this.f;
                Intrinsics.checkNotNull(constraintLayout);
                ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.abv)).addView(c04gs);
                C0ZHW c0zhw = this.h;
                if (c0zhw != null) {
                    ConstraintLayout constraintLayout2 = this.f;
                    Intrinsics.checkNotNull(constraintLayout2);
                    c0zhw.I0(constraintLayout2);
                    return;
                }
                return;
            }
            return;
        }
        C1200500hEj.LJ("SearchAiContentAskBubbleModule", "onCreateView:容器view或气泡view创建失败，不展示气泡", null);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
    }

    public SearchAiOriginalAskBubbleModule(C0Z9X c0z9x) {
        this.d = c0z9x;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        ConstraintLayout constraintLayoutLLJLLL;
        ConstraintLayout constraintLayout;
        Object next2;
        Object next3;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC899320Z9r) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC899320Z9r)) {
            next = null;
        }
        InterfaceC899320Z9r interfaceC899320Z9r = (InterfaceC899320Z9r) next;
        if (interfaceC899320Z9r != null) {
            constraintLayoutLLJLLL = interfaceC899320Z9r.LLJLLL();
        } else {
            constraintLayoutLLJLLL = null;
        }
        this.g = constraintLayoutLLJLLL;
        View viewInflate = LayoutInflater.from(moduleContext.LIZ).inflate(R.layout.__res_0x7f0d0223, (ViewGroup) null);
        if (viewInflate instanceof ConstraintLayout) {
            constraintLayout = (ConstraintLayout) viewInflate;
        } else {
            constraintLayout = null;
        }
        this.f = constraintLayout;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 == null || (next2 instanceof C0ZHW)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof C0ZHW)) {
            next2 = null;
        }
        this.h = (C0ZHW) next2;
        Iterator<T> it3 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (next3 instanceof C0Z4H) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        if (next3 instanceof C0Z4H) {
            obj = next3;
        }
        C0Z4H<C898510Z6o> c0z4h = (C0Z4H) obj;
        this.i = c0z4h;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS82S0200000_26(moduleContext, this, 9));
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.Unit] */
    public final void I0(String str, String str2) {
        if (str2 == null) {
            return;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            C0ZHL c0zhlB0 = B0();
            Intrinsics.checkNotNull(c0zhlB0);
            SmartRouter.buildRoute(c0zhlB0.LIZJ, str).open();
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC1207970hQm
    public final void LJJLIIIJ(String str, String str2) {
        Context context;
        if (str == null) {
            return;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null) {
                context = c0zhlB0.LIZ;
            } else {
                context = null;
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//search/aigc");
            smartRouteBuildRoute.withParam("enter_from", "ai_chat_original_page");
            smartRouteBuildRoute.withParam("enter_from_second", "ai_chat_original_page");
            smartRouteBuildRoute.withParam("search_keyword", str);
            smartRouteBuildRoute.withParam("auto_open_keyboard", true);
            smartRouteBuildRoute.withParam("enter_method", str2);
            smartRouteBuildRoute.withParam("enter_type", "full_screen");
            smartRouteBuildRoute.open();
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        boolean zPush = SceneContextTracker.push(this, "onCreateView", "business");
        super.onCreateView(inflater, viewGroup, bundle);
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB0 = B0();
        Intrinsics.checkNotNull(c0zhlB0);
        C1204920hLr c1204920hLrLIZ = C888160Ym3.LIZ(c0zhlB0.LIZJ);
        if (c1204920hLrLIZ == null) {
            return;
        }
        this.l = c1204920hLrLIZ;
    }
}
