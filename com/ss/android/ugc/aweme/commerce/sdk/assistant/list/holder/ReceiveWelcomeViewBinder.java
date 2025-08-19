package com.ss.android.ugc.aweme.commerce.sdk.assistant.list.holder;

import X.AbstractC2294651El2;
import X.AbstractC2301711EwQ;
import X.AbstractC2324271Fri;
import X.C19281310Oq;
import X.C2301701EwP;
import X.C2301721EwR;
import X.C2322421Foj;
import X.C2324011FrI;
import X.C2324021FrJ;
import X.C2324231Fre;
import X.C2324241Frf;
import X.InterfaceC1101290eei;
import X.InterfaceC1830370xce;
import X.InterfaceC2324001FrH;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.EcomModuleViewEvent;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ReceiveWelcomeViewBinder extends AbstractC2294651El2<C2324241Frf, ViewHolder> {
    public final SlcRenderContext LIZ;
    public final ShoppingGuideViewModel LIZIZ;
    public final InterfaceC2324001FrH LIZJ;
    public final Set<Integer> LIZLLL;

    @Override // X.AbstractC2294651El2
    public final boolean LIZIZ(int i) {
        return i == 204;
    }

    public final class ViewHolder extends AbstractC2324271Fri<C2324241Frf> implements InterfaceC1830370xce {
        public final TextView c;
        public final ViewGroup d;
        public final View e;
        public final Lazy f;
        public final Lazy g;
        public final /* synthetic */ ReceiveWelcomeViewBinder h;

        @Override // X.AbstractC2324271Fri
        public final View i2() {
            return null;
        }

        @Override // X.AbstractC2294591Ekw
        public final void onDetached() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // X.InterfaceC1830370xce
        public final int LLZ() {
            C2324241Frf c2324241Frf = (C2324241Frf) this.b;
            if (c2324241Frf != null) {
                return c2324241Frf.LJIIL;
            }
            return 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // X.AbstractC2294591Ekw
        public final void LLJILJIL() {
            C2324241Frf c2324241Frf = (C2324241Frf) this.b;
            if (c2324241Frf == null || this.h.LIZLLL.contains(Integer.valueOf(c2324241Frf.hashCode()))) {
                return;
            }
            this.h.LIZLLL.add(Integer.valueOf(c2324241Frf.hashCode()));
            EcomModuleViewEvent ecomModuleViewEvent = new EcomModuleViewEvent();
            ReceiveWelcomeViewBinder receiveWelcomeViewBinder = this.h;
            ecomModuleViewEvent.LJ = c2324241Frf.LJIIIIZZ;
            ecomModuleViewEvent.LIZLLL = c2324241Frf.LJIIJJI;
            ShoppingGuideViewModel shoppingGuideViewModel = receiveWelcomeViewBinder.LIZIZ;
            this.itemView.getContext();
            ecomModuleViewEvent.LIZJ(shoppingGuideViewModel, null, null);
        }

        @Override // X.AbstractC2324271Fri, X.AbstractC2294591Ekw
        public final void onBind(Object obj) {
            int i;
            AbstractC2324271Fri abstractC2324271Fri;
            C2324241Frf data = (C2324241Frf) obj;
            Intrinsics.checkNotNullParameter(data, "data");
            super.onBind(data);
            C2322421Foj.LIZLLL(this.c, this.h.LIZIZ, data.LJI);
            View view = this.e;
            if (data.LJIIIZ) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
            AbstractC2301711EwQ abstractC2301711EwQ = data.LJII;
            if (abstractC2301711EwQ != null) {
                if (abstractC2301711EwQ instanceof C2301701EwP) {
                    C2324011FrI c2324011FrI = (C2324011FrI) this.g.getValue();
                    if (c2324011FrI != null) {
                        C2301701EwP data2 = (C2301701EwP) abstractC2301711EwQ;
                        Intrinsics.checkNotNullParameter(data2, "data");
                        c2324011FrI.h2(data2, c2324011FrI.h);
                    }
                    abstractC2324271Fri = (AbstractC2324271Fri) this.g.getValue();
                } else {
                    if (abstractC2301711EwQ instanceof C2301721EwR) {
                        C2324021FrJ c2324021FrJ = (C2324021FrJ) this.f.getValue();
                        C2301721EwR data3 = (C2301721EwR) abstractC2301711EwQ;
                        c2324021FrJ.getClass();
                        Intrinsics.checkNotNullParameter(data3, "data");
                        c2324021FrJ.h2(data3, c2324021FrJ.h);
                        abstractC2324271Fri = (AbstractC2324271Fri) this.f.getValue();
                    }
                    this.d.setVisibility(8);
                    return;
                }
                if (abstractC2324271Fri != null) {
                    this.d.setVisibility(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.d);
                    if (abstractC2324271Fri.itemView.getParent() == null) {
                        this.d.addView(abstractC2324271Fri.itemView);
                    }
                    View viewI2 = abstractC2324271Fri.i2();
                    if (viewI2 != null) {
                        viewI2.setPadding(0, 0, 0, 0);
                        viewI2.setBackgroundResource(R.color.transparent);
                        return;
                    }
                    return;
                }
                this.d.setVisibility(8);
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.d);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(ReceiveWelcomeViewBinder receiveWelcomeViewBinder, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.h = receiveWelcomeViewBinder;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lzn);
            this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_text);
            this.d = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jp4);
            this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._9a_res_0x7f0a05d9);
            this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS575S0200000_50(receiveWelcomeViewBinder, this, 27));
            this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS575S0200000_50(receiveWelcomeViewBinder, this, 28));
        }
    }

    @Override // X.AbstractC2294651El2
    public final int LIZ(InterfaceC1101290eei data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return 204;
    }

    @Override // X.AbstractC2294651El2
    public final ViewHolder LIZJ(ViewGroup parent) {
        Activity activity;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        return new ViewHolder(this, C19281310Oq.LIZIZ(activity, R.layout.__res_0x7f0d078d, context2, parent));
    }

    public ReceiveWelcomeViewBinder(SlcRenderContext slcRenderContext, ShoppingGuideViewModel viewModel, C2324231Fre handle) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(handle, "handle");
        this.LIZ = slcRenderContext;
        this.LIZIZ = viewModel;
        this.LIZJ = handle;
        this.LIZLLL = new LinkedHashSet();
    }
}
