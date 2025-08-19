package com.ss.android.ugc.aweme.im.sdk.detail;

import X.AbstractC1754990vf4;
import X.AbstractC1834280xix;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public /* synthetic */ class GroupSilentMemberListFragment$adapter$2$2 extends FunctionReferenceImpl implements Function1<IMMember, Unit> {
    public GroupSilentMemberListFragment$adapter$2$2(Object obj) {
        super(1, obj, GroupSilentMemberListFragment.class, "unSilentMember", "unSilentMember(Lcom/ss/android/ugc/aweme/im/sdk/chat/group/model/IMMember;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(IMMember iMMember) {
        invoke2(iMMember);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(final IMMember p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        final GroupSilentMemberListFragment groupSilentMemberListFragment = (GroupSilentMemberListFragment) this.receiver;
        AbstractC1754990vf4 conversationModel = groupSilentMemberListFragment.getConversationModel();
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(Long.valueOf(p0.getUid()));
        final String strLIZJ = groupSilentMemberListFragment.getConversationModel().LIZJ();
        conversationModel.LJIIJ(listMutableListOf, new AbstractC1834280xix<List<? extends Long>>(strLIZJ) { // from class: X.0FeP
            @Override // X.AbstractC1834280xix
            public final C1834290xiy LIZ() {
                return new C1834290xiy("v1/conversation/block_member", System.currentTimeMillis(), "block_the_members", "GroupSilentMemberListFragment", MapsKt__MapsKt.mapOf(TuplesKt.to("to_status", "off"), TuplesKt.to("silent_time", String.valueOf(System.currentTimeMillis())), TuplesKt.to("silent_members", C01NS.LIZ(CollectionsKt__CollectionsKt.mutableListOf(Long.valueOf(p0.getUid()))))));
            }

            @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                super.onFailure(iMError);
                IMModuleTag iMModuleTag = IMModuleTag.SPEAK_PERMISSION;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GroupSilentMemberListFragment.unSilentMember failed: ");
                sb.append(iMError);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                C1745020vOz.LJII(groupSilentMemberListFragment.getContext(), R.string.__res_0x7f1145f0, 0, 12);
            }

            @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Object obj) {
                super.onSuccess(obj);
                C1854550yFe.LJJZZI("unmute_member_click", ConversationExtKt.LLIIJI(groupSilentMemberListFragment.getConversationModel().LIZIZ()));
                IMModuleTag iMModuleTag = IMModuleTag.SPEAK_PERMISSION;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GroupSilentMemberListFragment.unSilentMember success: ");
                sb.append(obj);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            }
        });
    }
}
