package com.ss.android.ugc.aweme.search.ai.specificbiz.container.dynamic.ability;

import X.AbstractC892640YtH;
import X.C1204210hKi;
import X.C867790XuI;
import X.C889660YoT;
import X.C893390YuU;
import X.C893960YvP;
import X.InterfaceC1162440gFL;
import X.InterfaceC889820Yoj;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.ai.AiConversationSearchInfo;
import com.ss.android.ugc.aweme.search.ai.data.AiStatusRecordInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.data.AiDataHolderViewModel;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class AiSupportAbility extends AbstractC892640YtH {
    public static final /* synthetic */ int l = 0;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 850));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 661));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 663));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 666));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 667));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 662));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 665));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 664));
    public boolean k;

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return "AiSupportAbility";
    }

    public final FragmentActivity LJIILL() {
        return (FragmentActivity) this.c.getValue();
    }

    public final String LJIILLIIL() {
        DynamicCardData dynamicCardDataLIZ;
        String imprId;
        String searchId;
        C893960YvP c893960YvP = this.b;
        if (c893960YvP != null && (dynamicCardDataLIZ = C889660YoT.LIZ(c893960YvP)) != null) {
            AiConversationSearchInfo conversationInfo = dynamicCardDataLIZ.getConversationInfo();
            if (conversationInfo == null || (searchId = conversationInfo.getSearchId()) == null) {
                LogPbBean logPbBean = dynamicCardDataLIZ.getLogPbBean();
                if (logPbBean != null && (imprId = logPbBean.getImprId()) != null) {
                    return imprId;
                }
            } else {
                return searchId;
            }
        }
        return "";
    }

    public final boolean LJIJ() {
        C893960YvP c893960YvP;
        DynamicCardData dynamicCardDataLIZ;
        Boolean boolValueOf;
        DynamicDocument dynamicDocument;
        C893390YuU c893390YuU;
        DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
        String str = null;
        if (dynamicCardContextLJIIJJI != null && (dynamicDocument = dynamicCardContextLJIIJJI.c) != null && (c893390YuU = dynamicDocument.c) != null) {
            str = c893390YuU.LIZIZ;
        }
        if (str == null || Intrinsics.areEqual(str, "ai_chat") || Intrinsics.areEqual(str, "ai_entity") || (c893960YvP = this.b) == null || (dynamicCardDataLIZ = C889660YoT.LIZ(c893960YvP)) == null || (boolValueOf = Boolean.valueOf(dynamicCardDataLIZ.isFromAI())) == null || Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return true;
        }
        return false;
    }

    public final void LJIJI(int i) {
        InterfaceC889820Yoj interfaceC889820YojLJIIJ;
        if (i != 0) {
            if (i == 1 && (interfaceC889820YojLJIIJ = LJIIJ()) != null) {
                interfaceC889820YojLJIIJ.sendEvent("didResignActive", new JSONObject());
                return;
            }
            return;
        }
        InterfaceC889820Yoj interfaceC889820YojLJIIJ2 = LJIIJ();
        if (interfaceC889820YojLJIIJ2 == null) {
            return;
        }
        interfaceC889820YojLJIIJ2.sendEvent("didBecomeActive", new JSONObject());
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewAttachedToWindow(View v) {
        Window window;
        InterfaceC1162440gFL interfaceC1162440gFL;
        Intrinsics.checkNotNullParameter(v, "v");
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (appMonitor.getCurrentActivity() instanceof InterfaceC1162440gFL) {
            ComponentCallbacks2 currentActivity = appMonitor.getCurrentActivity();
            if ((currentActivity instanceof InterfaceC1162440gFL) && (interfaceC1162440gFL = (InterfaceC1162440gFL) currentActivity) != null) {
                interfaceC1162440gFL.e((C1204210hKi) this.i.getValue());
                return;
            }
            return;
        }
        if (!(appMonitor.getCurrentActivity() instanceof AppMonitor.IHomeActivity) || !C867790XuI.LIZ() || !AppContextManager.INSTANCE.isHubble()) {
            return;
        }
        Activity currentActivity2 = appMonitor.getCurrentActivity();
        if (currentActivity2 != null && (window = currentActivity2.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).getViewTreeObserver().addOnWindowFocusChangeListener((ViewTreeObserver.OnWindowFocusChangeListener) this.j.getValue());
        }
        Activity currentActivity3 = appMonitor.getCurrentActivity();
        if (currentActivity3 == null || !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_hasWindowFocus(currentActivity3) || this.k) {
            return;
        }
        this.k = true;
        ((C1204210hKi) this.i.getValue()).onWindowFocusChanged(true);
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewDetachedFromWindow(View v) {
        Activity currentActivity;
        Window window;
        InterfaceC1162440gFL interfaceC1162440gFL;
        Intrinsics.checkNotNullParameter(v, "v");
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (appMonitor.getCurrentActivity() instanceof InterfaceC1162440gFL) {
            ComponentCallbacks2 currentActivity2 = appMonitor.getCurrentActivity();
            if ((currentActivity2 instanceof InterfaceC1162440gFL) && (interfaceC1162440gFL = (InterfaceC1162440gFL) currentActivity2) != null) {
                interfaceC1162440gFL.LLLII((C1204210hKi) this.i.getValue());
                return;
            }
            return;
        }
        if (!(appMonitor.getCurrentActivity() instanceof AppMonitor.IHomeActivity) || (currentActivity = appMonitor.getCurrentActivity()) == null || (window = currentActivity.getWindow()) == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).getViewTreeObserver().removeOnWindowFocusChangeListener((ViewTreeObserver.OnWindowFocusChangeListener) this.j.getValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00cb  */
    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.C893960YvP r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.dynamic.ability.AiSupportAbility.LJ(X.0YvP):void");
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
        AiCardClientDataHolder aiCardClientDataHolderCl1;
        AiCardClientDataHolder aiCardClientDataHolderCl12;
        AiStatusRecordInfo aiStatusRecordInfoLJII;
        if (!LJIJ()) {
            return;
        }
        AiDataHolderViewModel aiDataHolderViewModel = (AiDataHolderViewModel) this.e.getValue();
        if (aiDataHolderViewModel != null && (aiCardClientDataHolderCl12 = aiDataHolderViewModel.cl1(LJIILLIIL(), true)) != null && (aiStatusRecordInfoLJII = aiCardClientDataHolderCl12.LJII()) != null) {
            aiStatusRecordInfoLJII.setClient_dynamic_card_error_count(aiStatusRecordInfoLJII.getClient_dynamic_card_error_count() + 1);
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                aiStatusRecordInfoLJII.setClient_dynamic_card_error_latest_info(str);
            }
        }
        AiDataHolderViewModel aiDataHolderViewModel2 = (AiDataHolderViewModel) this.e.getValue();
        if (aiDataHolderViewModel2 != null && (aiCardClientDataHolderCl1 = aiDataHolderViewModel2.cl1(LJIILLIIL(), true)) != null) {
            aiCardClientDataHolderCl1.f12006t = Boolean.TRUE;
        }
    }
}
