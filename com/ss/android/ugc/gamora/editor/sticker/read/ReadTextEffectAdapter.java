package com.ss.android.ugc.gamora.editor.sticker.read;

import X.C1FG5;
import X.C1FG9;
import X.C1FGA;
import X.C1FGD;
import X.C1FGR;
import X.C680400Qfj;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS960S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ReadTextEffectAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements C1FG5 {
    public final AppCompatActivity a;
    public final IEditDataDelegate b;
    public final String c;
    public final C1FGD d;
    public final ReadTextViewModel e;
    public final C1FG9 f;
    public Function2<? super String, ? super String, Boolean> g;
    public RecyclerView h;
    public int i;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.h = recyclerView;
    }

    @Override // X.C1FG5
    public final void LIZ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1FG9 c1fg9 = this.f;
        if (c1fg9 != null) {
            c1fg9.LIZ(i, view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = ReadTextEffectViewHolderNew.i;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d033c, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ReadTextEffectViewHolderNew readTextEffectViewHolderNew = new ReadTextEffectViewHolderNew((ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
        readTextEffectViewHolderNew.h = new ALambdaS960S0100000_23(this, 24);
        return readTextEffectViewHolderNew;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        boolean z = true;
        if (holder instanceof C1FGA) {
            C1FGA c1fga = (C1FGA) holder;
            if (c1fga.getAdapterPosition() == 0 && 1 != c1fga.a) {
                c1fga.a = 1;
                return;
            }
            return;
        }
        if (!(holder instanceof ReadTextEffectViewHolderNew)) {
            return;
        }
        ReadTextEffectViewHolderNew readTextEffectViewHolderNew = (ReadTextEffectViewHolderNew) holder;
        if (readTextEffectViewHolderNew.getAdapterPosition() == 0) {
            ImageView imageView = readTextEffectViewHolderNew.b;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            AppCompatTextView appCompatTextView = readTextEffectViewHolderNew.d;
            if (appCompatTextView != null) {
                appCompatTextView.setVisibility(8);
            }
            ImageView imageView2 = readTextEffectViewHolderNew.c;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            readTextEffectViewHolderNew.j2(false);
            readTextEffectViewHolderNew.h2(1);
        }
        if (i != this.i) {
            z = false;
        }
        readTextEffectViewHolderNew.j2(z);
    }

    public ReadTextEffectAdapter(AppCompatActivity mContext, Scene scene, IEditDataDelegate editData, String str, C1FGR advMobDataGetter) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(editData, "editData");
        Intrinsics.checkNotNullParameter(advMobDataGetter, "advMobDataGetter");
        this.a = mContext;
        this.b = editData;
        this.c = str;
        this.d = advMobDataGetter;
        this.i = -1;
        Intrinsics.checkNotNull(mContext, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.e = (ReadTextViewModel) C680400Qfj.LIZIZ(scene, mContext, SceneExtensionsKt.LJ(scene)).LIZ(ReadTextViewModel.class);
        this.f = new C1FG9(this);
    }
}
