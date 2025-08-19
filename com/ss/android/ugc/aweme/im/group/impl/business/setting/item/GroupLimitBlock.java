package com.ss.android.ugc.aweme.im.group.impl.business.setting.item;

import X.C0FQ7;
import X.C1180704cs;
import X.C1832920xgl;
import X.C1854550yFe;
import X.C394640FSp;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupEnterLimitFragment;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupLimitBlock extends CommonSettingTextBlock<GroupLimitBlock> {
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        super.LJJIIZI();
        ((C1832920xgl) this.z.getValue()).b.observe(this, new C1180704cs(new ALambdaS920S0100000_36(this, 191)));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
    public final void LJJIZ() {
        FragmentTransaction fragmentTransactionBeginTransaction;
        String str = this.f3733t;
        if (str == null) {
            str = "";
        }
        C1854550yFe.LJLLILLLL(str);
        GroupEnterLimitFragment groupEnterLimitFragment = new GroupEnterLimitFragment();
        Bundle bundle = new Bundle();
        bundle.putString("conversation_id", this.f3733t);
        groupEnterLimitFragment.setArguments(bundle);
        C394640FSp c394640FSp = this.d;
        Intrinsics.checkNotNull(c394640FSp);
        FragmentManager fragmentManagerLIZIZ = c394640FSp.LIZIZ();
        if (fragmentManagerLIZIZ != null && (fragmentTransactionBeginTransaction = fragmentManagerLIZIZ.beginTransaction()) != null) {
            fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.__res_0x7f0101b7, 0, 0, R.anim.__res_0x7f0101b8);
            fragmentTransactionBeginTransaction.add(LJIILLIIL().LIZIZ("fragment_container", 0), groupEnterLimitFragment, "group_enter_limit_fragment");
            fragmentTransactionBeginTransaction.addToBackStack("group_enter_limit_fragment");
            fragmentTransactionBeginTransaction.commit();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupLimitBlock(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 329));
    }
}
