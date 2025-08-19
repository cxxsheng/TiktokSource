package com.ss.android.ugc.aweme.sticker.text;

import X.C1355040lFz;
import X.C1359930lNs;
import X.C1360180lOH;
import X.C1360210lOK;
import X.InterfaceC1360190lOI;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class TextTemplateCategoryDetailAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final C1355040lFz a;
    public InterfaceC1360190lOI b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS860S0100000_29(this, 745));
    public final List<C1359930lNs> d = new ArrayList();
    public Effect e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.d).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return super.getItemViewType(i);
    }

    public TextTemplateCategoryDetailAdapter(C1355040lFz c1355040lFz) {
        this.a = c1355040lFz;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d031f, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1360210lOK(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, (C1360180lOH) this.c.getValue(), this.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0070  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r9, int r10) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.text.TextTemplateCategoryDetailAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
