package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.playcontrol.mute;

import X.AbstractC2204171B8i;
import X.C0ME3;
import X.C1685460tqv;
import X.C1685470tqw;
import X.C1686790tt4;
import X.InterfaceC2204151B8g;
import Y.ACListenerS45S0200000_33;
import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes28.dex */
public final class MuteSwitchUiPresenter extends AbstractC2204171B8i implements InterfaceC2204151B8g {
    @Override // X.InterfaceC2204151B8g
    public final View LJIJJLI() {
        return null;
    }

    @Override // X.InterfaceC2204151B8g
    public final boolean LJJIII() {
        return true;
    }

    public final void LIZ() {
        String string;
        int i;
        if (getAweme() != null) {
            View rootView = getRootView();
            if (rootView != null) {
                rootView.setSelected(C1686790tt4.LIZ);
            }
            View rootView2 = getRootView();
            if (rootView2 != null) {
                Context context = getPageContext().getContext();
                if (context != null) {
                    if (C1686790tt4.LIZ) {
                        i = R.string.__res_0x7f115da5;
                    } else {
                        i = R.string.__res_0x7f115db0;
                    }
                    string = context.getString(i);
                } else {
                    string = null;
                }
                rootView2.setContentDescription(string);
            }
        }
    }

    @Override // X.InterfaceC2204151B8g
    public final void LJJZZI(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // X.InterfaceC2204151B8g
    public final void LJJZZIII(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        getCardContext().M70(new C1685460tqv(C1686790tt4.LIZ), IDispatcher.EventType.NONE);
        LIZ();
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCardViewCreated(itemView);
        C0ME3 pageContext = getPageContext();
        pageContext.WE0(Reflection.getOrCreateKotlinClass(C1685470tqw.class), pageContext.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS917S0100000_33(this, 460));
        View rootView = getRootView();
        if (rootView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rootView, new ACListenerS45S0200000_33(rootView, this, 15));
        }
        View rootView2 = getRootView();
        if (rootView2 != null) {
            rootView2.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.0YXL
                @Override // android.view.View.AccessibilityDelegate
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setSelected(false);
                }
            });
        }
    }
}
