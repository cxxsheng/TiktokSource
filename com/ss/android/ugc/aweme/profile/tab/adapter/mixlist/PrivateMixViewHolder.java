package com.ss.android.ugc.aweme.profile.tab.adapter.mixlist;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse;
import com.ss.android.ugc.aweme.profile.viewmodel.MediaMixListViewModel;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PrivateMixViewHolder extends JediSimpleViewHolder<CombineMixListResponse> {
    public static final /* synthetic */ int b = 0;
    public final MediaMixListViewModel a;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(CombineMixListResponse combineMixListResponse) {
        CombineMixListResponse item = combineMixListResponse;
        Intrinsics.checkNotNullParameter(item, "item");
        withState(this.a, new ALambdaS511S0200000_38(item, this, 117));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PrivateMixViewHolder(ViewGroup viewGroup, MediaMixListViewModel mediaMixListViewModel) throws Throwable {
        View view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2b2b, viewGroup, false);
        Intrinsics.checkNotNullParameter(mediaMixListViewModel, "mediaMixListViewModel");
        Intrinsics.checkNotNullParameter(view, "view");
        super(view);
        this.a = mediaMixListViewModel;
    }

    public static final class Companion {
        /* JADX WARN: Removed duplicated region for block: B:45:0x012f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static void LIZ(com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse r13, android.view.View r14, X.C10MG r15) {
            /*
                Method dump skipped, instructions count: 473
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.PrivateMixViewHolder.Companion.LIZ(com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse, android.view.View, X.10MG):void");
        }
    }
}
