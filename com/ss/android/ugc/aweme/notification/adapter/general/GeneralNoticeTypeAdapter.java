package com.ss.android.ugc.aweme.notification.adapter.general;

import X.C1034140cuP;
import X.C15AJ;
import X.C1866710yZG;
import Y.ACListenerS7S0300000_6;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.experiment.GeneralNoticeCompactStyleExperiment;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class GeneralNoticeTypeAdapter extends RecyclerView.Adapter<ViewHolder> {
    public final UIType a;
    public final Function3<C1034140cuP, C1034140cuP, Boolean, Unit> b;
    public final List<C1034140cuP> c;
    public C1034140cuP d;

    public final class ViewHolder extends RecyclerView.ViewHolder {
        public final Lazy a;
        public final Lazy b;
        public final Lazy c;
        public C1034140cuP d;

        public final DuxTextView h2() {
            Object value = this.c.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (DuxTextView) value;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(GeneralNoticeTypeAdapter generalNoticeTypeAdapter, View view) {
            ViewGroup.LayoutParams layoutParams;
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(view, 663));
            this.a = lazy;
            Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(view, 664));
            this.b = lazy2;
            this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(view, 665));
            h2().setSelected(false);
            DuxTextView duxTextViewH2 = h2();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextViewH2, new ACListenerS7S0300000_6(duxTextViewH2, generalNoticeTypeAdapter, this, 37));
            if (generalNoticeTypeAdapter.a == UIType.POP) {
                h2().getLayoutParams().width = (int) ((ScreenUtil.INSTANCE.getScreenWidth() - UExKt.LIZ(48.0f)) / 3);
            }
            if (generalNoticeTypeAdapter.a == UIType.CAPSULE && GeneralNoticeCompactStyleExperiment.LIZ(null)) {
                h2().getLayoutParams().height = UnitUtils.dp2px(32.0d);
                DuxTextView duxTextViewH22 = h2();
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(UnitUtils.dp2px(28.0d));
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060114));
                duxTextViewH22.setBackground(gradientDrawable);
                View view2 = (View) lazy.getValue();
                if (view2 != null && (layoutParams = view2.getLayoutParams()) != null) {
                    layoutParams.height = UnitUtils.dp2px(56.0d);
                }
                View view3 = (View) lazy2.getValue();
                if (view3 != null) {
                    ViewExtensionFunctionsKt.setMargin(view3, -1, -1, -1, UnitUtils.dp2px(31.0d));
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GeneralNoticeTypeAdapter(UIType uiType, Function3<? super C1034140cuP, ? super C1034140cuP, ? super Boolean, Unit> select) {
        Intrinsics.checkNotNullParameter(uiType, "uiType");
        Intrinsics.checkNotNullParameter(select, "select");
        this.a = uiType;
        this.b = select;
        this.c = new ArrayList();
    }

    public final void LLLLIL(List<C1034140cuP> mutableList, C1034140cuP c1034140cuP) {
        Intrinsics.checkNotNullParameter(mutableList, "mutableList");
        ((ArrayList) this.c).clear();
        ((ArrayList) this.c).addAll(mutableList);
        if (c1034140cuP != null) {
            this.d = c1034140cuP;
            c1034140cuP.LJ();
        } else if (this.d == null && (!mutableList.isEmpty())) {
            C1034140cuP c1034140cuP2 = mutableList.get(0);
            this.d = c1034140cuP2;
            if (c1034140cuP2 != null) {
                c1034140cuP2.LJ();
            }
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.a == UIType.CAPSULE) {
            boolean z = C15AJ.LIZ;
            Context context = parent.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            return new ViewHolder(this, C15AJ.LIZ((Activity) context, R.layout.__res_0x7f0d04f8, new ALambdaS832S0100000_1(parent, 362)));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d053f, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new ViewHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        boolean z2;
        String str;
        ViewHolder holder = (ViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1034140cuP c1034140cuP = (C1034140cuP) ((ArrayList) this.c).get(i);
        boolean z3 = false;
        if (this.a == UIType.CAPSULE && !c1034140cuP.LJ) {
            c1034140cuP.LJ = true;
            String strLIZ = c1034140cuP.LIZ();
            String strValueOf = String.valueOf(c1034140cuP.LIZJ());
            if (c1034140cuP.LIZLLL() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            Pair[] pairArr = new Pair[3];
            if (strLIZ == null) {
                strLIZ = "";
            }
            pairArr[0] = TuplesKt.to("box_name", strLIZ);
            if (Intrinsics.areEqual(strValueOf, GeckoXAdapter.INVALID_BUCKET_ID)) {
                strValueOf = "all";
            } else if (strValueOf == null) {
                strValueOf = "";
            }
            pairArr[1] = TuplesKt.to("type_id", strValueOf);
            if (z2) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            pairArr[2] = TuplesKt.to("has_red_dot", str);
            C1866710yZG.LJFF("msg_box_show", MapsKt__MapsKt.mutableMapOf(pairArr));
        }
        View view = (View) holder.b.getValue();
        if (view != null) {
            if (c1034140cuP.LIZLLL() > 0) {
                z = true;
            } else {
                z = false;
            }
            ViewExtentionKt.LIZIZ(view, z);
        }
        holder.h2().setText(c1034140cuP.LIZ());
        holder.d = c1034140cuP;
        DuxTextView duxTextViewH2 = holder.h2();
        C1034140cuP c1034140cuP2 = this.d;
        if (c1034140cuP2 != null && c1034140cuP.LIZJ() == c1034140cuP2.LIZJ()) {
            z3 = true;
        }
        duxTextViewH2.setSelected(z3);
    }
}
