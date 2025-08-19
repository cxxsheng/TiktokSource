package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewholder.other;

import X.C1435605ct;
import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.model.join.OtherPublicGroup;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.OtherPublicGroupViewModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class OtherFakeUnfoldFullFansGroupViewHolder extends C1435605ct {
    public static final /* synthetic */ int f = 0;
    public final Lazy d;
    public final TextView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OtherFakeUnfoldFullFansGroupViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(view, 304));
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3ht_res_0x7f0abf91);
    }

    @Override // X.C1435605ct
    public final void h2(int i, OtherPublicGroup otherPublicGroup) {
        Integer numValueOf;
        Integer numValueOf2;
        int iIntValue;
        int i2;
        List<Long> list;
        TextView tvUnfoldGroup = this.e;
        Intrinsics.checkNotNullExpressionValue(tvUnfoldGroup, "tvUnfoldGroup");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(tvUnfoldGroup, new ACListenerS40S0100000_2(this, 2772));
        OtherPublicGroupViewModel otherPublicGroupViewModel = (OtherPublicGroupViewModel) this.d.getValue();
        Integer numValueOf3 = null;
        if (otherPublicGroupViewModel != null) {
            numValueOf = Integer.valueOf(otherPublicGroupViewModel.G);
        } else {
            numValueOf = null;
        }
        OtherPublicGroupViewModel otherPublicGroupViewModel2 = (OtherPublicGroupViewModel) this.d.getValue();
        if (otherPublicGroupViewModel2 != null && (list = otherPublicGroupViewModel2.v) != null) {
            numValueOf3 = Integer.valueOf(list.size());
        }
        if (Intrinsics.areEqual(numValueOf, numValueOf3)) {
            OtherPublicGroupViewModel otherPublicGroupViewModel3 = (OtherPublicGroupViewModel) this.d.getValue();
            if (otherPublicGroupViewModel3 != null) {
                i2 = otherPublicGroupViewModel3.G;
            } else {
                i2 = 2;
            }
            numValueOf2 = Integer.valueOf(i2 - 1);
        } else {
            OtherPublicGroupViewModel otherPublicGroupViewModel4 = (OtherPublicGroupViewModel) this.d.getValue();
            if (otherPublicGroupViewModel4 != null) {
                numValueOf2 = Integer.valueOf(otherPublicGroupViewModel4.G);
            }
            iIntValue = 1;
            this.e.setText(this.itemView.getContext().getString(R.string.__res_0x7f114c5a, Integer.valueOf(iIntValue)));
        }
        if (numValueOf2 != null) {
            iIntValue = numValueOf2.intValue();
        } else {
            iIntValue = 1;
        }
        this.e.setText(this.itemView.getContext().getString(R.string.__res_0x7f114c5a, Integer.valueOf(iIntValue)));
    }
}
