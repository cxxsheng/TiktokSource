package com.ss.android.ugc.aweme.privacy.commonpanel;

import X.C01IZ;
import X.C1275804sD;
import X.C1275904sE;
import X.C1512305pG;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.mgl.merge.local.BuildConfig;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.privacy.model.UserSelectSceneConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS991S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class UserSelectAdapter extends BaseAdapter<Object> {
    public final Function3<Integer, Object, Boolean, Unit> A;
    public final Function3<Integer, C01IZ, Boolean, Unit> B;
    public final Fragment x;
    public final String y;
    public final UserSelectSceneConfig z;

    public UserSelectAdapter(C1512305pG data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.x = data.LIZ;
        this.y = data.LIZIZ;
        this.z = data.LIZJ;
        this.A = data.LIZLLL;
        this.B = data.LJ;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (Intrinsics.areEqual(this.y, "search") || (this.mItems.get(i) instanceof User)) {
            return BuildConfig.VERSION_CODE;
        }
        return 10003;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
        if (i == 10003) {
            return new C1275904sE(this.x, viewGroup, this.z, new ALambdaS991S0100000_2(this, 5));
        }
        return new C1275804sD(this.x, viewGroup, this.z, new ALambdaS991S0100000_2(this, 6));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b4  */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r12, int r13) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.privacy.commonpanel.UserSelectAdapter.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
