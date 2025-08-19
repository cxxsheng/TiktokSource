package com.ss.android.ugc.aweme.cmtmanager.adapter;

import X.C1220130hkO;
import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.experiment.CommentLargeFontFitPhaseThreeExp;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class TitleHolder extends RecyclerView.ViewHolder {
    public final TextView a;
    public final ImageView b;
    public final Lazy c;
    public final FragmentActivity d;
    public final Lazy e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TitleHolder(View view) {
        FragmentActivity fragmentActivity;
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(view, CameraPositionSearchWaitTime.DEFAULT));
        Activity activityLIZ = C1220130hkO.LIZ(this.itemView.getContext());
        if (activityLIZ instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) activityLIZ;
        } else {
            fragmentActivity = null;
        }
        this.d = fragmentActivity;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 201));
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0q4_res_0x7f0aae14);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hyd);
        this.a = textView;
        if (CommentLargeFontFitPhaseThreeExp.LIZ() && textView != null) {
            textView.setTextAppearance(R.style.__res_0x7f120602);
        }
    }
}
