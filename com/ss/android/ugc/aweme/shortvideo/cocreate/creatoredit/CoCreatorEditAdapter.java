package com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit;

import X.AbstractC430600Gnn;
import X.C057W;
import X.C1402205Ub;
import X.C1412505Ya;
import X.C430620Gnp;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreateMobParam;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreatorRoleStruct;
import com.ss.ugc.aweme.creative.CoCreatorModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CoCreatorEditAdapter extends RecyclerView.Adapter<AbstractC430600Gnn> {
    public final int a;
    public final List<CoCreatorRoleStruct> b;
    public final CoCreateMobParam c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final Function1<Boolean, Unit> g;
    public List<CoCreatorModel> h;
    public final C430620Gnp i;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ItemType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ItemType[] $VALUES;
        public static final ItemType ADD;
        public static final ItemType BOTTOM;
        public static final ItemType ITEM;

        public static EnumEntries<ItemType> getEntries() {
            return $ENTRIES;
        }

        public static ItemType[] values() {
            return (ItemType[]) $VALUES.clone();
        }

        static {
            ItemType itemType = new ItemType("ITEM", 0);
            ITEM = itemType;
            ItemType itemType2 = new ItemType("ADD", 1);
            ADD = itemType2;
            ItemType itemType3 = new ItemType("BOTTOM", 2);
            BOTTOM = itemType3;
            ItemType[] itemTypeArr = {itemType, itemType2, itemType3};
            $VALUES = itemTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(itemTypeArr);
        }

        public static ItemType valueOf(String str) {
            return (ItemType) Enum.valueOf(ItemType.class, str);
        }

        public ItemType(String str, int i) {
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.h.size() + 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        ItemType itemType;
        if (i == this.h.size()) {
            itemType = ItemType.ADD;
        } else if (i == this.h.size() + 1) {
            itemType = ItemType.BOTTOM;
        } else {
            itemType = ItemType.ITEM;
        }
        return itemType.ordinal();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC430600Gnn holder = (AbstractC430600Gnn) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.i2((CoCreatorModel) CollectionsKt___CollectionsKt.getOrNull(this.h, i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        if (i == ItemType.ITEM.ordinal()) {
            int i2 = CoCreatorEditItemViewHolder.f12372m;
            Intrinsics.checkNotNull(inflater);
            List<CoCreatorRoleStruct> roles = this.b;
            CoCreateMobParam coCreateMobParam = this.c;
            boolean z = this.d;
            boolean z2 = this.e;
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            Intrinsics.checkNotNullParameter(roles, "roles");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2c04, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new CoCreatorEditItemViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, roles, coCreateMobParam, z, z2);
        }
        if (i == ItemType.ADD.ordinal()) {
            int i3 = C1402205Ub.h;
            Intrinsics.checkNotNull(inflater);
            boolean z3 = this.d;
            C430620Gnp c430620Gnp = this.i;
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2c02, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            return new C1402205Ub(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, z3, c430620Gnp);
        }
        if (i == ItemType.BOTTOM.ordinal()) {
            int i4 = C1412505Ya.i;
            Intrinsics.checkNotNull(inflater);
            boolean z4 = this.e;
            int i5 = this.f;
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2c03, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
            return new C1412505Ya(i5, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, z4);
        }
        throw new NotImplementedError(null, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Gnp] */
    public CoCreatorEditAdapter(int i, List<CoCreatorRoleStruct> roles, CoCreateMobParam coCreateMobParam, boolean z, boolean z2, int i2, Function1<? super Boolean, Unit> userAddListener) {
        Intrinsics.checkNotNullParameter(roles, "roles");
        Intrinsics.checkNotNullParameter(userAddListener, "userAddListener");
        this.a = i;
        this.b = roles;
        this.c = coCreateMobParam;
        this.d = z;
        this.e = z2;
        this.f = i2;
        this.g = userAddListener;
        this.h = new ArrayList();
        this.i = new C057W() { // from class: X.0Gnp
            @Override // X.C057W
            public final boolean LIZ() {
                if (this.LIZ.h.size() < this.LIZ.a + 1) {
                    return true;
                }
                return false;
            }

            @Override // X.C057W
            public final void LIZIZ(boolean z3) {
                this.LIZ.g.invoke(Boolean.valueOf(z3));
            }
        };
    }
}
