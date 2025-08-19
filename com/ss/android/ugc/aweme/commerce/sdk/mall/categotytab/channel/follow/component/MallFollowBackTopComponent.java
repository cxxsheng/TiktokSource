package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.component;

import X.C039G;
import X.C0N64;
import X.C0N66;
import X.C0N6L;
import X.C0O4K;
import X.C585330Mqm;
import X.C585360Mqp;
import X.InterfaceC585340Mqn;
import Y.ACListenerS43S0100000_6;
import Y.ASListenerS7S0100000_14;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.MallFollowContext;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.component.MallFollowBackTopComponent;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MallFollowBackTopComponent extends MallBaseViewComponent<C0N6L, MallFollowContext> {
    public static final /* synthetic */ Collection h;
    public View d;
    public ViewGroup e;
    public final ASListenerS7S0100000_14 f = new ASListenerS7S0100000_14(this, 26);
    public final C0N64 g = new C0N66() { // from class: X.0N64
        @Override // X.C0N66
        public final void LIZ(C585330Mqm style) {
            FrameLayout.LayoutParams layoutParams;
            Intrinsics.checkNotNullParameter(style, "style");
            View view = this.LIZ.d;
            ViewGroup.LayoutParams layoutParams2 = null;
            if (view != null) {
                layoutParams2 = view.getLayoutParams();
            }
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                MallFollowBackTopComponent mallFollowBackTopComponent = this.LIZ;
                Number number = style.LIZ;
                if (number != null) {
                    layoutParams.bottomMargin = ECDensityUtil.INSTANCE.getDp(number);
                    View view2 = mallFollowBackTopComponent.d;
                    if (view2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                    }
                }
            }
        }
    };

    static {
        ArrayList arrayList = new ArrayList(2);
        h = arrayList;
        arrayList.add(new C0O4K(201, 0, MallPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(202, 0, MallPageState.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final Collection<C0O4K<MallPageState>> getComponentMessages() {
        return h;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final String key() {
        return "MallFollowBackTopComponent";
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent, X.InterfaceC202376140l
    public final View LJJJIL(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.e = parent;
        return parent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent
    public final void LJ(int i, Bundle bundle, C039G c039g) throws Throwable {
        InterfaceC585340Mqn interfaceC585340MqnLIZIZ;
        Context context;
        C585330Mqm c585330MqmHO;
        Number number;
        FrameLayout.LayoutParams layoutParams;
        if (i == 201) {
            ViewGroup viewGroup = this.e;
            if (viewGroup != null && (context = viewGroup.getContext()) != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0e13, viewGroup, false);
                InterfaceC585340Mqn interfaceC585340MqnLIZIZ2 = C585360Mqp.LIZIZ();
                if (interfaceC585340MqnLIZIZ2 != null && (c585330MqmHO = interfaceC585340MqnLIZIZ2.hO()) != null && (number = c585330MqmHO.LIZ) != null) {
                    ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
                    if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                        layoutParams.bottomMargin = ECDensityUtil.INSTANCE.getDp(number);
                    }
                }
                viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setVisibility(8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS43S0100000_6(this, 430));
                this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                ((ArrayList) ((MallFollowContext) LIZLLL()).LJIIIZ).add(this.f);
                InterfaceC585340Mqn interfaceC585340MqnLIZIZ3 = C585360Mqp.LIZIZ();
                if (interfaceC585340MqnLIZIZ3 != null) {
                    interfaceC585340MqnLIZIZ3.ru(this.g);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 202 && (interfaceC585340MqnLIZIZ = C585360Mqp.LIZIZ()) != null) {
            interfaceC585340MqnLIZIZ.Tg(this.g);
        }
    }
}
