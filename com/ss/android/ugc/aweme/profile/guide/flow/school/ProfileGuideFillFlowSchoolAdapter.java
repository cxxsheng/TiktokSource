package com.ss.android.ugc.aweme.profile.guide.flow.school;

import X.C1327580kXh;
import X.C1327600kXj;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.profile.model.SchoolStruct;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS153S1100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ProfileGuideFillFlowSchoolAdapter extends BaseAdapter<SchoolStruct.School> {
    public final Function1<String, Unit> x;

    /* JADX WARN: Multi-variable type inference failed */
    public ProfileGuideFillFlowSchoolAdapter(Function1<? super String, Unit> itemClickListener) {
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        this.x = itemClickListener;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        List<T> list = this.mItems;
        if (list == 0 || i < 0 || i >= list.size()) {
            return 0;
        }
        Object obj = list.get(i);
        if (obj instanceof C1327580kXh) {
            return 1;
        }
        if (obj == null) {
            return 0;
        }
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        List<T> list;
        String strLIZ;
        if (!(viewHolder instanceof C1327600kXj) || (list = this.mItems) == 0 || i < 0 || i >= list.size() || (strLIZ = ((SchoolStruct.School) list.get(i)).LIZ()) == null) {
            return;
        }
        C1327600kXj c1327600kXj = (C1327600kXj) viewHolder;
        c1327600kXj.getClass();
        c1327600kXj.c.setText(strLIZ);
        c1327600kXj.d.setVisibility(8);
        ViewExtensionFunctionsKt.onDebounceClick(500L, c1327600kXj.b, new ALambdaS153S1100000_28(c1327600kXj, strLIZ, 12));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.recyclerview.widget.RecyclerView.ViewHolder onCreateBasicViewHolder(android.view.ViewGroup r6, int r7) throws java.lang.Throwable {
        /*
            r5 = this;
            r0 = 2
            if (r7 != r0) goto L22
            if (r6 == 0) goto L35
            X.0kXj r0 = new X.0kXj
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r4 = r5.x
            android.content.Context r1 = r6.getContext()
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r1)
            r2 = 2131569501(0x7f0d2b5d, float:1.876463E38)
            r1 = 0
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r3, r2, r6, r1)
            java.lang.String r1 = "inflate(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)
            r0.<init>(r4, r2)
            return r0
        L22:
            if (r6 == 0) goto L35
            android.content.Context r4 = r6.getContext()
        L28:
            android.view.View r3 = new android.view.View
            r3.<init>(r4)
            if (r4 != 0) goto L37
            X.0kXk r0 = new X.0kXk
            r0.<init>(r3)
            return r0
        L35:
            r4 = 0
            goto L28
        L37:
            android.view.ViewGroup$MarginLayoutParams r2 = new android.view.ViewGroup$MarginLayoutParams
            r0 = 1056964608(0x3f000000, float:0.5)
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r4, r0)
            int r1 = (int) r0
            r0 = -1
            r2.<init>(r0, r1)
            r0 = 1098907648(0x41800000, float:16.0)
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r4, r0)
            int r1 = (int) r0
            r0 = 1092616192(0x41200000, float:10.0)
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r4, r0)
            int r0 = (int) r0
            r2.setMarginStart(r1)
            r2.setMarginEnd(r1)
            r2.topMargin = r0
            r2.bottomMargin = r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r3, r2)
            java.lang.String r0 = "#1E161823"
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
            r3.setBackgroundColor(r0)
            X.0kXk r0 = new X.0kXk
            r0.<init>(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.guide.flow.school.ProfileGuideFillFlowSchoolAdapter.onCreateBasicViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }
}
