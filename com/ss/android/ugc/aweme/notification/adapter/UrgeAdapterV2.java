package com.ss.android.ugc.aweme.notification.adapter;

import X.AbstractC1331840keZ;
import X.C1034250cua;
import X.C1034270cuc;
import X.C1325910kV0;
import X.C1325920kV1;
import X.C1325930kV2;
import X.C1325940kV3;
import X.C1334180kiL;
import X.C1HGI;
import X.InterfaceC1754250vds;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.message.model.Gift;
import com.ss.android.ugc.aweme.message.model.UrgeUserStruct;
import com.ss.android.ugc.aweme.notification.model.UrgeModelV2;
import com.ss.android.ugc.aweme.profile.model.UrgeStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes22.dex */
public final class UrgeAdapterV2 extends AbstractC1331840keZ<UrgeListElement> {
    public AppCompatTextView B;

    public static abstract class UrgeListElement {
        public final int LIZ;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class ViewType {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ ViewType[] $VALUES;
            public static final ViewType DIVIDER;
            public static final ViewType HEADER;
            public static final ViewType ITEM;
            public final int viewType;

            public static EnumEntries<ViewType> getEntries() {
                return $ENTRIES;
            }

            public final int getViewType() {
                return this.viewType;
            }

            public static ViewType[] values() {
                return (ViewType[]) $VALUES.clone();
            }

            static {
                ViewType viewType = new ViewType("HEADER", 0, 1001);
                HEADER = viewType;
                ViewType viewType2 = new ViewType("ITEM", 1, 1002);
                ITEM = viewType2;
                ViewType viewType3 = new ViewType("DIVIDER", 2, 1003);
                DIVIDER = viewType3;
                ViewType[] viewTypeArr = {viewType, viewType2, viewType3};
                $VALUES = viewTypeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(viewTypeArr);
            }

            public static ViewType valueOf(String str) {
                return (ViewType) Enum.valueOf(ViewType.class, str);
            }

            public ViewType(String str, int i, int i2) {
                this.viewType = i2;
            }
        }

        public UrgeListElement(int i) {
            this.LIZ = i;
        }
    }

    public final int LLLZIIL() {
        List<T> list = this.mItems;
        if (list != 0) {
            return list.size();
        }
        return 0;
    }

    public static List LLLZI(UrgeModelV2.Data data) {
        return SequencesKt___SequencesKt.toList(SequencesKt__SequenceBuilderKt.sequence(new UrgeAdapterV2$generateAdapterData$1(data, null)));
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof C1034270cuc) {
            ((C1034270cuc) holder).n();
        }
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (i == 0 && this.x != null) {
            return AbstractC1331840keZ.A;
        }
        if (this.mShowFooter && i == getItemCount() - 1) {
            return 20000;
        }
        if (this.x != null) {
            i--;
        }
        UrgeListElement urgeListElement = (UrgeListElement) this.mItems.get(i);
        if (urgeListElement != null) {
            return urgeListElement.LIZ;
        }
        return Integer.MIN_VALUE;
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(parent.getContext(), R.color.__res_0x7f060198);
        this.b = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(parent);
        AppCompatTextView appCompatTextView = new AppCompatTextView(parent.getContext());
        this.B = appCompatTextView;
        appCompatTextView.setGravity(17);
        appCompatTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        appCompatTextView.setTextSize(13.0f);
        appCompatTextView.setText(R.string.__res_0x7f11b595);
        View view = viewHolderOnCreateFooterViewHolder.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtStatusView");
        DmtStatusView dmtStatusView = (DmtStatusView) view;
        DmtStatusView.Builder builderNewBuilder = dmtStatusView.newBuilder();
        builderNewBuilder.setEmptyView(this.B);
        dmtStatusView.setBuilder(builderNewBuilder);
        Intrinsics.checkNotNull(viewHolderOnCreateFooterViewHolder);
        return viewHolderOnCreateFooterViewHolder;
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (getItemViewType(i) == 20000 && (viewHolder instanceof C1334180kiL)) {
            ((C1334180kiL) viewHolder).bind();
            return;
        }
        Intrinsics.checkNotNull(viewHolder);
        if (this.x != null && i != 0) {
            i--;
        }
        LLLLZLL(i, viewHolder);
    }

    @Override // X.AbstractC1331840keZ
    public final RecyclerView.ViewHolder LLLLZLLIL(int i, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == UrgeListElement.ViewType.HEADER.getViewType()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d052e, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C1325910kV0(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        if (i == UrgeListElement.ViewType.ITEM.getViewType()) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d052f, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            return new C1034270cuc(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0cua
                public final View f;
                public final RecyclerView g;
                public final TextView h;

                @Override // X.C1034270cuc
                public final void n() {
                    String strLIZIZ;
                    UrgeUserStruct urgeUserStruct = this.e;
                    String strLIZIZ2 = null;
                    if (urgeUserStruct != null) {
                        strLIZIZ = urgeUserStruct.LIZIZ();
                    } else {
                        strLIZIZ = null;
                    }
                    if (!TextUtils.isEmpty(strLIZIZ)) {
                        C157D socialNotice = PlatformAbility.LIZIZ.getSocialNotice();
                        UrgeUserStruct urgeUserStruct2 = this.e;
                        if (urgeUserStruct2 != null) {
                            strLIZIZ2 = urgeUserStruct2.LIZIZ();
                        }
                        socialNotice.LJIL(strLIZIZ2);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.j0u);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.j0t);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                    RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    this.g = recyclerView;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.j0x);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                    this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                    recyclerView.setLayoutManager(new LinearLayoutManager(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2.getContext(), 0, false));
                }

                @Override // X.C1034270cuc
                public final void h2(UrgeUserStruct struct) {
                    boolean z;
                    int i2;
                    Intrinsics.checkNotNullParameter(struct, "struct");
                    super.h2(struct);
                    this.d.setText(struct.LIZIZ());
                    TextView textView = this.d;
                    String strLIZIZ = struct.LIZIZ();
                    boolean z2 = true;
                    if (strLIZIZ != null && strLIZIZ.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        i2 = 8;
                    } else {
                        i2 = 0;
                    }
                    textView.setVisibility(i2);
                    List<String> listLJFF = struct.LJFF();
                    if (listLJFF == null || !listLJFF.contains("live")) {
                        z2 = false;
                    }
                    List<Gift> listLIZ = struct.LIZ();
                    if (listLIZ != null && !listLIZ.isEmpty()) {
                        this.f.setVisibility(0);
                        this.g.setVisibility(0);
                        this.g.setAdapter(new C1079750e5y(R.layout.__res_0x7f0d052c, listLIZ));
                        if (z2) {
                            this.h.setText("求开播，送");
                            return;
                        }
                        return;
                    }
                    if (z2) {
                        this.f.setVisibility(0);
                        this.h.setText("求开播");
                        this.g.setVisibility(8);
                        this.g.setAdapter(null);
                        return;
                    }
                    this.f.setVisibility(8);
                }
            };
        }
        if (i == UrgeListElement.ViewType.DIVIDER.getViewType()) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d052b, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
            return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3) { // from class: X.0kV4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "itemView");
                }
            };
        }
        return null;
    }

    @Override // X.AbstractC1331840keZ
    public final void LLLLZLL(int i, RecyclerView.ViewHolder holder) throws Resources.NotFoundException {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        UrgeListElement urgeListElement = (UrgeListElement) this.mItems.get(i);
        if (urgeListElement instanceof C1325920kV1) {
            if (holder instanceof C1325910kV0) {
                C1325910kV0 c1325910kV0 = (C1325910kV0) holder;
                C1325920kV1 c1325920kV1 = (C1325920kV1) urgeListElement;
                UrgeStruct urgeStruct = c1325920kV1.LIZIZ;
                UrgeModelV2.Data data = c1325920kV1.LIZJ;
                c1325910kV0.getClass();
                Intrinsics.checkNotNullParameter(urgeStruct, "urgeStruct");
                Intrinsics.checkNotNullParameter(data, "data");
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                String string3 = "";
                int i2 = 0;
                if (platformAbility.getProfile().LJIIJ()) {
                    string = data.LJFF();
                } else {
                    long size = data.LJII().size();
                    if (size <= 0) {
                        string = "";
                    } else {
                        string = c1325910kV0.a.getContext().getResources().getString(R.string.__res_0x7f11b59f, C1HGI.LIZ(size));
                        Intrinsics.checkNotNull(string);
                    }
                }
                String[] strArr = new String[2];
                long latestAwemeTime = urgeStruct.getLatestAwemeTime();
                if (latestAwemeTime <= 0) {
                    string2 = "";
                } else {
                    InterfaceC1754250vds legacy = platformAbility.getLegacy();
                    Context context = c1325910kV0.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "<get-context>(...)");
                    string2 = c1325910kV0.a.getContext().getResources().getString(R.string.__res_0x7f11b596, legacy.LJJIFFI(context, latestAwemeTime * 1000));
                    Intrinsics.checkNotNull(string2);
                }
                strArr[0] = string2;
                long latestRoomTime = urgeStruct.getLatestRoomTime();
                if (latestRoomTime > 0) {
                    InterfaceC1754250vds legacy2 = platformAbility.getLegacy();
                    Context context2 = c1325910kV0.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "<get-context>(...)");
                    string3 = c1325910kV0.a.getContext().getResources().getString(R.string.__res_0x7f11b597, legacy2.LJJIFFI(context2, latestRoomTime * 1000));
                    Intrinsics.checkNotNull(string3);
                }
                strArr[1] = string3;
                List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) strArr);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listListOf) {
                    if (((String) obj).length() > 0) {
                        arrayList.add(obj);
                    }
                }
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, "  ", null, null, 0, null, null, 62, null);
                if (string.length() == 0 && 1 != 0) {
                    c1325910kV0.a.setVisibility(8);
                    return;
                }
                c1325910kV0.a.setVisibility(0);
                c1325910kV0.b.setText(string);
                TextView textView = c1325910kV0.c;
                if (strJoinToString$default.length() == 0) {
                    i2 = 8;
                }
                textView.setVisibility(i2);
                c1325910kV0.c.setText(strJoinToString$default);
                return;
            }
            return;
        }
        if (urgeListElement instanceof C1325930kV2) {
            if (holder instanceof C1034250cua) {
                ((C1034270cuc) holder).h2(((C1325930kV2) urgeListElement).LIZIZ);
            }
        } else {
            if (!(urgeListElement instanceof C1325940kV3)) {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}
