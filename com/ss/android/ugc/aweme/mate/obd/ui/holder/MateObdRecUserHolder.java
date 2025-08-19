package com.ss.android.ugc.aweme.mate.obd.ui.holder;

import X.AbstractC859150XgM;
import X.C859470Xgs;
import X.InterfaceC778360UYl;
import Y.AObjectS153S0300000_8;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatRadioButton;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mate.obd.utils.MateObdMobUtils;
import com.ss.android.ugc.aweme.mate.obd.vm.MateObdListVM;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes14.dex */
public final class MateObdRecUserHolder extends AbstractC859150XgM {
    public final Lazy e;
    public AppCompatRadioButton f;

    public MateObdRecUserHolder() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MateObdListVM.class);
        this.e = LazyKt__LazyJVMKt.lazy(new AObjectS153S0300000_8(this, orCreateKotlinClass, orCreateKotlinClass, 8));
    }

    @Override // X.AbstractC859150XgM, com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onViewCreated(itemView);
        this.f = (AppCompatRadioButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vbb);
        ViewExtensionFunctionsKt.onDebounceClick(500L, itemView, new ALambdaS904S0100000_20(this, 250));
    }

    @Override // X.AbstractC859150XgM, com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final /* bridge */ /* synthetic */ void onBind(InterfaceC778360UYl interfaceC778360UYl, int i, List list) {
        onBind(interfaceC778360UYl, i, list);
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final View createView(Context context, LayoutInflater layoutInflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d1321, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.AbstractC859150XgM
    /* renamed from: h2 */
    public final void onBind(InterfaceC778360UYl item, int i, List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item, i, list);
        if (item instanceof C859470Xgs) {
            AppCompatRadioButton appCompatRadioButton = this.f;
            if (appCompatRadioButton != null) {
                appCompatRadioButton.setChecked(((C859470Xgs) item).LIZJ);
            }
            C859470Xgs c859470Xgs = (C859470Xgs) item;
            if (!c859470Xgs.LIZLLL) {
                c859470Xgs.LIZLLL = true;
                String enterFrom = ((MateObdListVM) this.e.getValue()).i;
                User user = c859470Xgs.LIZ;
                int i2 = c859470Xgs.LIZIZ;
                int i3 = ((MateObdListVM) this.e.getValue()).h;
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                Intrinsics.checkNotNullParameter(user, "user");
                MateObdMobUtils.LJIIIIZZ(enterFrom, user, i2, "impression", Integer.valueOf(i3));
            }
        }
    }
}
