package com.ss.android.ugc.aweme.notification.foldsetting;

import X.C1257104pC;
import X.C2227308hI;
import Y.ACListenerS16S0200000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeFoldStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class FoldNoticeSettingAdapter extends RecyclerView.Adapter<C1257104pC> {
    public final List<NoticeFoldStruct> a;
    public final FoldNoticeSettingActivity b;
    public final Lazy c;
    public final Function1<? super NoticeFoldStruct, Unit> d;
    public final Function1<? super NoticeFoldStruct, Unit> e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0507, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1257104pC(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public FoldNoticeSettingAdapter(List<NoticeFoldStruct> data, FoldNoticeSettingActivity context) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = data;
        this.b = context;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(158));
        this.d = new ALambdaS886S0100000_2(this, 308);
        this.e = new ALambdaS886S0100000_2(this, 307);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        C1257104pC viewHolder2 = (C1257104pC) viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        NoticeFoldStruct foldInfo = this.a.get(i);
        viewHolder2.getClass();
        Intrinsics.checkNotNullParameter(foldInfo, "foldInfo");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(foldInfo.LJ()));
        lightenImageRequestBuilderLoad.callerId("FoldNoticeSettingActivityicon");
        lightenImageRequestBuilderLoad.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.itemView, R.id.icon));
        lightenImageRequestBuilderLoad.display();
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.itemView, R.id.ob2)).setText(foldInfo.getName());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.itemView, R.id.zot);
        if (foldInfo.LIZIZ() == 1) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHolder2.itemView, new ACListenerS16S0200000_2(viewHolder2, foldInfo, 836));
        viewHolder2.a = this.e;
    }
}
