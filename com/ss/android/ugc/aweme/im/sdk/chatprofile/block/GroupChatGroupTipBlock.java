package com.ss.android.ugc.aweme.im.sdk.chatprofile.block;

import X.AbstractC1755130vfI;
import X.C0FQ7;
import X.InterfaceC1832330xfo;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.exp.ImSafeGroupBigFontSetting;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupChatGroupTipBlock extends AbstractC1755130vfI<GroupChatGroupTipBlock> implements InterfaceC1832330xfo {
    public final boolean v;
    public final Lazy w;

    @Override // X.AbstractC1755130vfI
    public final void LJJIIZ() {
    }

    @Override // X.AbstractC1755130vfI
    public final int LJJIJIIJIL() {
        return R.layout.__res_0x7f0d16fc;
    }

    @Override // X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1755130vfI
    public final void LJJIIJZLJL() {
        if (ImSafeGroupBigFontSetting.LIZ()) {
            LJIILJJIL().setPadding(UExKt.LIZIZ(16), UExKt.LIZIZ(10), 0, UExKt.LIZIZ(8));
        }
    }

    @Override // X.AbstractC1755130vfI
    public final void LJJIIZI() {
        Object value = this.w.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((TextView) value).setText(this.s.LIZ);
        if (this.v) {
            Object value2 = this.w.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ViewExtensionFunctionsKt.setBold((TextView) value2, true, false);
        }
    }

    @Override // X.InterfaceC1832330xfo
    public final void LJIIJ(int i) {
        LJJIIJ(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupChatGroupTipBlock(C0FQ7 data, boolean z) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        this.v = z;
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 891));
    }

    @Override // X.AbstractC1755130vfI, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final View LJIIZILJ(Context context, ViewGroup.MarginLayoutParams layoutConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        View viewLJIIZILJ = super.LJIIZILJ(context, layoutConfig);
        layoutConfig.bottomMargin = 0;
        return viewLJIIZILJ;
    }
}
