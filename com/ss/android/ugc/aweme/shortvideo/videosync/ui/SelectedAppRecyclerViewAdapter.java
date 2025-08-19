package com.ss.android.ugc.aweme.shortvideo.videosync.ui;

import X.C747720TEp;
import X.C747810TEy;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SelectedAppRecyclerViewAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public List<C747720TEp> a;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ViewTypeEnum {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ViewTypeEnum[] $VALUES;
        public static final ViewTypeEnum APP;
        public static final ViewTypeEnum MORE;
        public final int viewType;

        public static EnumEntries<ViewTypeEnum> getEntries() {
            return $ENTRIES;
        }

        public final int getViewType() {
            return this.viewType;
        }

        public static ViewTypeEnum[] values() {
            return (ViewTypeEnum[]) $VALUES.clone();
        }

        static {
            ViewTypeEnum viewTypeEnum = new ViewTypeEnum("APP", 0, 1);
            APP = viewTypeEnum;
            ViewTypeEnum viewTypeEnum2 = new ViewTypeEnum("MORE", 1, 99);
            MORE = viewTypeEnum2;
            ViewTypeEnum[] viewTypeEnumArr = {viewTypeEnum, viewTypeEnum2};
            $VALUES = viewTypeEnumArr;
            $ENTRIES = EnumEntriesKt.enumEntries(viewTypeEnumArr);
        }

        public static ViewTypeEnum valueOf(String str) {
            return (ViewTypeEnum) Enum.valueOf(ViewTypeEnum.class, str);
        }

        public ViewTypeEnum(String str, int i, int i2) {
            this.viewType = i2;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (this.a.size() > 3) {
            return 4;
        }
        return this.a.size();
    }

    public SelectedAppRecyclerViewAdapter(List<C747720TEp> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.a = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == 3) {
            return ViewTypeEnum.MORE.getViewType();
        }
        return ViewTypeEnum.APP.getViewType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C747810TEy) {
            C747720TEp app2 = this.a.get(i);
            holder.getClass();
            Intrinsics.checkNotNullParameter(app2, "app");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.ljl);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            ((SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setImageURI(app2.LIZJ());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == ViewTypeEnum.APP.getViewType()) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1ea8, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0TEy
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                }
            };
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1ea6, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0TEx
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
            }
        };
    }
}
