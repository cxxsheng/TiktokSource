package com.ss.android.ugc.aweme.trends.adapter;

import X.AbstractC1078560e43;
import X.C1075010dyK;
import X.C1076210e0G;
import X.C1334870kjS;
import X.C1334890kjU;
import X.C1334930kjY;
import X.C1334960kjb;
import X.C1334970kjc;
import X.C1335260kk5;
import X.C2234501CQz;
import X.C513250Jxo;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.trends.ab.TrendsDetailAndInflaterSwitch;
import com.ss.android.ugc.aweme.trends.model.TrendsDetailAwemeModel;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailAwemeViewModel;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailViewModel;
import com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailAwemeViewHolder;
import com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailBaseViewHolder;
import com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailMaterialsScrollViewHolder;
import com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailMusicCardScrollViewHolder;
import com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailStatusViewHolder;
import com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailTitleViewHolder;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes22.dex */
public final class TrendsDetailRVAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final C1075010dyK<TrendsDetailActivityPageData> a;
    public final List<TrendsDetailAwemeModel> b;
    public RecyclerView c;
    public final C1334970kjc d;
    public final C1335260kk5 e;
    public final C1334960kjb f;
    public final C1334890kjU g;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type ITEM_TYPE_FOOTER;
        public static final Type ITEM_TYPE_HEADER_TRENDS_TITLE;
        public static final Type ITEM_TYPE_MATERIALS;
        public static final Type ITEM_TYPE_MUSIC_CARD;
        public static final Type ITEM_TYPE_NORMAL;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("ITEM_TYPE_HEADER_TRENDS_TITLE", 0);
            ITEM_TYPE_HEADER_TRENDS_TITLE = type;
            Type type2 = new Type("ITEM_TYPE_MUSIC_CARD", 1);
            ITEM_TYPE_MUSIC_CARD = type2;
            Type type3 = new Type("ITEM_TYPE_MATERIALS", 2);
            ITEM_TYPE_MATERIALS = type3;
            Type type4 = new Type("ITEM_TYPE_FOOTER", 3);
            ITEM_TYPE_FOOTER = type4;
            Type type5 = new Type("ITEM_TYPE_NORMAL", 4);
            ITEM_TYPE_NORMAL = type5;
            Type[] typeArr = {type, type2, type3, type4, type5};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size() + 4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.c = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        AbstractC1078560e43 abstractC1078560e43;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof TrendsDetailBaseViewHolder) && (abstractC1078560e43 = (AbstractC1078560e43) holder) != null) {
            abstractC1078560e43.LIZIZ();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        AbstractC1078560e43 abstractC1078560e43;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if ((holder instanceof TrendsDetailBaseViewHolder) && (abstractC1078560e43 = (AbstractC1078560e43) holder) != null) {
            abstractC1078560e43.detach();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        AbstractC1078560e43 abstractC1078560e43;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        if ((holder instanceof TrendsDetailBaseViewHolder) && (abstractC1078560e43 = (AbstractC1078560e43) holder) != null) {
            abstractC1078560e43.unbind();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        Type type;
        if (i == 0) {
            type = Type.ITEM_TYPE_HEADER_TRENDS_TITLE;
        } else if (i == 1) {
            type = Type.ITEM_TYPE_MUSIC_CARD;
        } else if (i == 2) {
            type = Type.ITEM_TYPE_MATERIALS;
        } else if (i == getItemCount() - 1) {
            type = Type.ITEM_TYPE_FOOTER;
        } else {
            type = Type.ITEM_TYPE_NORMAL;
        }
        return type.ordinal();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0kjc] */
    public TrendsDetailRVAdapter(C1075010dyK<TrendsDetailActivityPageData> vhContext) {
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.a = vhContext;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        OwnerViewModelLazy ownerViewModelLazy = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(TrendsDetailViewModel.class), new ALambdaS859S0100000_28(this, 989), null);
        OwnerViewModelLazy ownerViewModelLazy2 = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(TrendsDetailAwemeViewModel.class), new ALambdaS859S0100000_28(this, 988), null);
        new LinkedHashSet();
        this.d = new Object() { // from class: X.0kjc
        };
        this.e = new C1335260kk5(new TrendsDetailRVAdapter$statusModel$1(arrayList));
        this.f = new C1334960kjb();
        this.g = new C1334890kjU();
        ChainLifecycleOwner chainLifecycleOwnerLIZ = C1076210e0G.LIZ(vhContext.LIZIZ);
        ((TrendsDetailViewModel) ownerViewModelLazy.getValue()).b.observe(chainLifecycleOwnerLIZ, new C513250Jxo(new ALambdaS912S0100000_28(this, 615)));
        ((TrendsDetailViewModel) ownerViewModelLazy.getValue()).c.observe(chainLifecycleOwnerLIZ, new C513250Jxo(new ALambdaS912S0100000_28(this, 616)));
        ((TrendsDetailAwemeViewModel) ownerViewModelLazy2.getValue()).e.observe(chainLifecycleOwnerLIZ, new C513250Jxo(new ALambdaS912S0100000_28(this, 617)));
        ((TrendsDetailAwemeViewModel) ownerViewModelLazy2.getValue()).f.observe(chainLifecycleOwnerLIZ, new C513250Jxo(new ALambdaS912S0100000_28(this, 618)));
        ((TrendsDetailAwemeViewModel) ownerViewModelLazy2.getValue()).g.observe(chainLifecycleOwnerLIZ, new C513250Jxo(new ALambdaS912S0100000_28(this, 619)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof TrendsDetailTitleViewHolder) {
            ((AbstractC1078560e43) holder).bind(this.d, 0);
            return;
        }
        if (holder instanceof TrendsDetailMusicCardScrollViewHolder) {
            ((AbstractC1078560e43) holder).bind(this.f, 0);
            return;
        }
        if (holder instanceof TrendsDetailMaterialsScrollViewHolder) {
            ((AbstractC1078560e43) holder).bind(this.g, 0);
            return;
        }
        if (holder instanceof TrendsDetailStatusViewHolder) {
            ((AbstractC1078560e43) holder).bind(this.e, 0);
            return;
        }
        if (!(holder instanceof TrendsDetailAwemeViewHolder)) {
            return;
        }
        int i2 = i - 3;
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.b, i2);
        if (orNull == null) {
            return;
        }
        ((AbstractC1078560e43) holder).bind(orNull, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        int i2;
        int i3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4;
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        Type type = (Type) ArraysKt___ArraysKt.getOrNull(Type.values(), i);
        if (type == null) {
            i2 = -1;
        } else {
            i2 = C1334930kjY.LIZ[type.ordinal()];
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (TrendsDetailAndInflaterSwitch.LIZ()) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = C2234501CQz.LIZIZ(parent.getContext(), R.layout.__res_0x7f0d3782, parent, false, -1);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d3782, parent, false);
                        }
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
                        return new TrendsDetailAwemeViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, this.a);
                    }
                    Context context = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    return new TrendsDetailStatusViewHolder(context, this.a);
                }
                if (TrendsDetailAndInflaterSwitch.LIZ()) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = C2234501CQz.LIZIZ(parent.getContext(), R.layout.__res_0x7f0d377e, parent, false, -1);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d377e, parent, false);
                }
                if (C1334870kjS.LIZ()) {
                    ViewExtensionFunctionsKt.setMargin(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id._068_res_0x7f0ab0b0), -1, -1, -1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                return new TrendsDetailMaterialsScrollViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, this.a);
            }
            if (TrendsDetailAndInflaterSwitch.LIZ()) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = C2234501CQz.LIZIZ(parent.getContext(), R.layout.__res_0x7f0d377f, parent, false, -1);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d377f, parent, false);
            }
            if (C1334870kjS.LIZ()) {
                ViewExtensionFunctionsKt.setMargin(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id._069_res_0x7f0ab0b1), -1, -1, -1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            return new TrendsDetailMusicCardScrollViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.a);
        }
        if (C1334870kjS.LIZ()) {
            i3 = R.layout.__res_0x7f0d3781;
        } else {
            i3 = R.layout.__res_0x7f0d3780;
        }
        if (TrendsDetailAndInflaterSwitch.LIZ()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C2234501CQz.LIZIZ(parent.getContext(), i3, parent, false, -1);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i3, parent, false);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new TrendsDetailTitleViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a);
    }
}
