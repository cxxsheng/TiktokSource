package com.ss.android.ugc.aweme.mate.obd.ui.holder;

import X.AbstractC859160XgN;
import X.C859250XgW;
import X.InterfaceC778360UYl;
import Y.AObjectS153S0300000_8;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mate.obd.vm.MateObdListVM;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes14.dex */
public final class MateObdSectionHolder extends AbstractC859160XgN {
    public final Lazy a;
    public DuxTextView b;
    public DuxTextView c;
    public DuxTextView d;

    public MateObdSectionHolder() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MateObdListVM.class);
        this.a = LazyKt__LazyJVMKt.lazy(new AObjectS153S0300000_8(this, orCreateKotlinClass, orCreateKotlinClass, 9));
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onViewCreated(itemView);
        this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.go7);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.go3);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.go1);
        if (duxTextView != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, duxTextView, new ALambdaS904S0100000_20(this, 251));
        } else {
            duxTextView = null;
        }
        this.d = duxTextView;
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final View createView(Context context, LayoutInflater layoutInflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d1322, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onBind(InterfaceC778360UYl interfaceC778360UYl, int i, List list) {
        String str;
        InterfaceC778360UYl item = interfaceC778360UYl;
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item, i, list);
        if (item instanceof C859250XgW) {
            DuxTextView duxTextView = this.b;
            if (duxTextView != null) {
                duxTextView.setText(((C859250XgW) item).LIZ);
            }
            C859250XgW c859250XgW = (C859250XgW) item;
            if (c859250XgW.LIZIZ.length() == 0) {
                DuxTextView duxTextView2 = this.c;
                if (duxTextView2 != null) {
                    ViewExtensionsKt.makeGone(duxTextView2);
                }
            } else {
                DuxTextView duxTextView3 = this.c;
                if (duxTextView3 != null) {
                    duxTextView3.setText(c859250XgW.LIZIZ);
                }
                DuxTextView duxTextView4 = this.c;
                if (duxTextView4 != null) {
                    ViewExtensionsKt.LJIIIIZZ(duxTextView4);
                }
            }
            if (c859250XgW.LIZJ) {
                DuxTextView duxTextView5 = this.d;
                if (duxTextView5 != null) {
                    if (c859250XgW.LIZLLL) {
                        str = "取消全选";
                    } else {
                        str = "全选";
                    }
                    duxTextView5.setText(str);
                }
                DuxTextView duxTextView6 = this.d;
                if (duxTextView6 != null) {
                    ViewExtensionsKt.LJIIIIZZ(duxTextView6);
                    return;
                }
                return;
            }
            DuxTextView duxTextView7 = this.d;
            if (duxTextView7 == null) {
                return;
            }
            duxTextView7.setVisibility(8);
            return;
        }
        DuxTextView duxTextView8 = this.b;
        if (duxTextView8 != null) {
            duxTextView8.setVisibility(4);
        }
        DuxTextView duxTextView9 = this.d;
        if (duxTextView9 == null) {
            return;
        }
        duxTextView9.setVisibility(4);
    }
}
