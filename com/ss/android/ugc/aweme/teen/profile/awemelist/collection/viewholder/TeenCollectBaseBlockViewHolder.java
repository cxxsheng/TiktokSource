package com.ss.android.ugc.aweme.teen.profile.awemelist.collection.viewholder;

import X.AbstractC1304430jwM;
import X.C1295300jhd;
import X.C1305130jxU;
import X.C512650Jwq;
import X.InterfaceC1304240jw3;
import X.InterfaceC1304460jwP;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel;
import com.ss.android.ugc.aweme.teen.profile.awemelist.collection.ui.TeenCollectTabFragment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public abstract class TeenCollectBaseBlockViewHolder<T> extends RecyclerView.ViewHolder implements InterfaceC1304240jw3 {
    public final TeenCollectTabFragment a;
    public final RecyclerView b;
    public final View c;
    public final TextView d;
    public final ImageView e;
    public final ImageView f;
    public AbstractC1304430jwM<T> g;
    public final List<T> h;
    public int i;
    public final Lazy j;

    public abstract AbstractC1304430jwM<T> i2();

    public abstract HashMap<String, String> j2();

    public abstract int k2();

    public abstract int l2();

    public void m2() {
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.a.getContext(), "//teen_mode_only/collection");
        HashMap<String, String> mapJ2 = j2();
        if (mapJ2 != null) {
            for (Map.Entry<String, String> entry : mapJ2.entrySet()) {
                smartRouteBuildRoute.withParam(entry.getKey(), entry.getValue());
            }
        }
        smartRouteBuildRoute.open();
    }

    public final void p2() {
        InterfaceC1304460jwP interfaceC1304460jwP;
        AbstractC1304430jwM<T> abstractC1304430jwM = this.g;
        if (abstractC1304430jwM != null) {
            Iterator<RecyclerView.ViewHolder> it = abstractC1304430jwM.d.iterator();
            while (it.hasNext()) {
                Object obj = (RecyclerView.ViewHolder) it.next();
                if ((obj instanceof InterfaceC1304460jwP) && (interfaceC1304460jwP = (InterfaceC1304460jwP) obj) != null) {
                    interfaceC1304460jwP.y1();
                }
            }
        }
    }

    public void o2() {
        int i;
        LiveData<Integer> screenOrientation;
        Integer value;
        this.g = i2();
        if (C1295300jhd.LIZ()) {
            ScrollSwitchViewModel scrollSwitchViewModel = (ScrollSwitchViewModel) this.j.getValue();
            if (scrollSwitchViewModel != null && (screenOrientation = scrollSwitchViewModel.getScreenOrientation()) != null && (value = screenOrientation.getValue()) != null && value.intValue() == 1) {
                i = 4;
            } else {
                i = 5;
            }
        } else {
            i = 3;
        }
        this.i = i;
        AbstractC1304430jwM<T> abstractC1304430jwM = this.g;
        if (abstractC1304430jwM != null) {
            abstractC1304430jwM.LLLLIL(i);
        }
        RecyclerView recyclerView = this.b;
        recyclerView.setOverScrollMode(2);
        recyclerView.setLayoutManager(new GridLayoutManager(this.itemView.getContext(), this.i));
        recyclerView.setAdapter(this.g);
        UiExtKt.LJIL(this.c, new ALambdaS912S0100000_28(this, (TeenCollectBaseBlockViewHolder<Object>) 518));
    }

    public final void h2(C1305130jxU<T> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        o2();
        this.d.setText(UiExtKt.LJIILJJIL(l2()));
        this.e.setImageResource(k2());
        ((ArrayList) this.h).clear();
        ((ArrayList) this.h).addAll(data.LIZIZ);
        AbstractC1304430jwM<T> abstractC1304430jwM = this.g;
        if (abstractC1304430jwM != null) {
            List<T> list = data.LIZIZ;
            ((ArrayList) abstractC1304430jwM.a).clear();
            ((ArrayList) abstractC1304430jwM.a).addAll(list);
            ((ArrayList) abstractC1304430jwM.b).clear();
            int size = list.size();
            int i = abstractC1304430jwM.c;
            if (size > i) {
                ((ArrayList) abstractC1304430jwM.b).addAll(list.subList(0, i));
            } else {
                ((ArrayList) abstractC1304430jwM.b).addAll(list);
            }
            UiExtKt.LJIJJLI(abstractC1304430jwM, data);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenCollectBaseBlockViewHolder(View itemView, TeenCollectTabFragment fragment) {
        ScrollSwitchViewModel scrollSwitchViewModel;
        LiveData<Integer> screenOrientation;
        super(itemView);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = fragment;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d7l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4_v_res_0x7f0acaa4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.txt_title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b08);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.red_dot);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.h = new ArrayList();
        this.i = 3;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, (TeenCollectBaseBlockViewHolder<Object>) 852));
        this.j = lazy;
        if (C1295300jhd.LIZ() && (scrollSwitchViewModel = (ScrollSwitchViewModel) lazy.getValue()) != null && (screenOrientation = scrollSwitchViewModel.getScreenOrientation()) != null) {
            screenOrientation.observe(fragment, new C512650Jwq(new ALambdaS912S0100000_28(this, (TeenCollectBaseBlockViewHolder<Object>) 517)));
        }
    }
}
