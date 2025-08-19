package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting;

import X.AbstractC1755130vfI;
import X.AbstractC1832210xfc;
import X.C0FQ7;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupMemberTagBannerBlock extends AbstractC1755130vfI<GroupMemberTagBannerBlock> {
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public boolean z;

    @Override // X.AbstractC1755130vfI
    public final int LJJIJIIJIL() {
        return R.layout.__res_0x7f0d18a3;
    }

    @Override // X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1755130vfI
    public final void LJJIIZ() {
        LJJII();
    }

    @Override // X.AbstractC1755130vfI
    public final void LJJIIZI() {
        LJJIJLIJ();
    }

    public final DuxTextView LJJIJL() {
        Object value = this.x.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    @Override // X.AbstractC1755130vfI, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void LJIIJJI() {
        super.LJIIJJI();
        LJIILLIIL().LJFF("tag_choose", new AbstractC1832210xfc<String>() { // from class: X.0vVM
            {
                super(true);
            }

            @Override // X.AbstractC1832210xfc
            public final void LIZIZ(String str) {
                this.LIZIZ.LJJIJLIJ();
            }
        });
    }

    public GroupMemberTagBannerBlock() {
        super(new C0FQ7(null, null, 0, 63));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 800));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 802));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 799));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 801));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJLIJ() {
        /*
            Method dump skipped, instructions count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting.GroupMemberTagBannerBlock.LJJIJLIJ():void");
    }
}
