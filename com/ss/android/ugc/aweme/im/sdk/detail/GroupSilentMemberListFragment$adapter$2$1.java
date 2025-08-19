package com.ss.android.ugc.aweme.im.sdk.detail;

import X.C1854550yFe;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.GroupSilentSelectFragment;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes54.dex */
public /* synthetic */ class GroupSilentMemberListFragment$adapter$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public GroupSilentMemberListFragment$adapter$2$1(Object obj) {
        super(0, obj, GroupSilentMemberListFragment.class, "selectSilentMember", "selectSilentMember()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        GroupSilentMemberListFragment groupSilentMemberListFragment = (GroupSilentMemberListFragment) this.receiver;
        groupSilentMemberListFragment.getClass();
        Fragment groupSilentSelectFragment = new GroupSilentSelectFragment();
        Bundle bundle = new Bundle();
        EnterRelationParams.V2.getClass();
        EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(26, null);
        String strLIZJ = groupSilentMemberListFragment.getConversationModel().LIZJ();
        EnterRelationParams enterRelationParams = builderLIZ.LIZ;
        enterRelationParams.A = strLIZJ;
        bundle.putParcelable("key_enter_relation_select_params", enterRelationParams);
        bundle.putInt("fragment_container", ((Number) groupSilentMemberListFragment.j.getValue()).intValue());
        groupSilentSelectFragment.setArguments(bundle);
        FragmentTransaction fragmentTransactionBeginTransaction = groupSilentMemberListFragment.getParentFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.__res_0x7f0101b7, R.anim.__res_0x7f0101b8, R.anim.__res_0x7f0101b7, R.anim.__res_0x7f0101b8);
        fragmentTransactionBeginTransaction.add(((Number) groupSilentMemberListFragment.j.getValue()).intValue(), groupSilentSelectFragment, (String) null);
        fragmentTransactionBeginTransaction.addToBackStack(null);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        C1854550yFe.LJJZZI("add_mute_member_click", ConversationExtKt.LLIIJI(groupSilentMemberListFragment.getConversationModel().LIZIZ()));
    }
}
