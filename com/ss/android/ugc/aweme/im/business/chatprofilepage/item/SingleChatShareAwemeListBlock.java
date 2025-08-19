package com.ss.android.ugc.aweme.im.business.chatprofilepage.item;

import X.AbstractC1755130vfI;
import X.C0FQ7;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ui.SpecificMsgListView;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes54.dex */
public class SingleChatShareAwemeListBlock extends AbstractC1755130vfI<SingleChatShareAwemeListBlock> {
    public final Lazy v;
    public final Lazy w;
    public boolean x;

    @Override // X.AbstractC1755130vfI
    public final int LJJIJIIJIL() {
        return R.layout.__res_0x7f0d16ee;
    }

    @Override // X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1755130vfI
    public final void LJJIIZI() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new SingleChatShareAwemeListBlock$bindItemView$1(this, null), 3, null);
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onDestroy() {
        super.onDestroy();
        if (this.x) {
            Object value = this.w.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((SpecificMsgListView) value).LIZIZ();
        }
    }

    public SingleChatShareAwemeListBlock() {
        super(new C0FQ7(null, null, 0, 63));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 165));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 164));
    }

    public boolean LJJIJL(IMUser imUser) {
        Intrinsics.checkNotNullParameter(imUser, "imUser");
        if (imUser.getFollowStatus() == 2) {
            return true;
        }
        return false;
    }
}
