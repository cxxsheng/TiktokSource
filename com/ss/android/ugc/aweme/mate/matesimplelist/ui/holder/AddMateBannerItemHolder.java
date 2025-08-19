package com.ss.android.ugc.aweme.mate.matesimplelist.ui.holder;

import X.AbstractC565410Lzk;
import X.C0FFC;
import X.C11B6;
import X.C11B8;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mate.guide.AddMateBannerScene;
import com.ss.android.ugc.aweme.mate.matesimplelist.data.MateSimpleListOtherVM;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class AddMateBannerItemHolder extends AbstractC565410Lzk {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(437));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 442));
    public MateSimpleListOtherVM d;
    public boolean e;

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onCreate() {
        boolean z;
        String str;
        super.onCreate();
        LifecycleOwner parent = getParent();
        if (parent == null || this.e) {
            return;
        }
        this.e = true;
        MateSimpleListOtherVM mateSimpleListOtherVMLIZ = C0FFC.LIZ(parent);
        this.d = mateSimpleListOtherVMLIZ;
        if (mateSimpleListOtherVMLIZ != null && mateSimpleListOtherVMLIZ.a) {
            z = true;
        } else {
            z = false;
        }
        C11B8 mobParam = ((AddMateBannerScene) this.b.getValue()).getMobParam();
        MateSimpleListOtherVM mateSimpleListOtherVM = this.d;
        if (mateSimpleListOtherVM == null || (str = mateSimpleListOtherVM.c) == null || !Intrinsics.areEqual(str, "video_post_page")) {
            str = "story_detail";
        }
        mobParam.getClass();
        mobParam.LIZJ = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddMateBannerItemHolder create, hasRememberShow:");
        sb.append(z);
        RelationLog.i("simple_mate_list", StringBuilderCache.release(sb));
        if (!z) {
            MateSimpleListOtherVM mateSimpleListOtherVM2 = this.d;
            if (mateSimpleListOtherVM2 != null) {
                mateSimpleListOtherVM2.a = true;
            }
            C11B6 c11b6 = (C11B6) this.c.getValue();
            if (c11b6 != null) {
                c11b6.onShow();
            }
        }
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onViewCreated(itemView);
        RelationLog.i("simple_mate_list", "addMateGuide");
        C11B6 c11b6 = (C11B6) this.c.getValue();
        if (c11b6 != null) {
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.i1z);
            if (viewGroup != null) {
                viewGroup.addView(c11b6.getView(), 0);
            }
            c11b6.setOnCloseClick(new ALambdaS839S0100000_8(this, 382));
        }
    }
}
