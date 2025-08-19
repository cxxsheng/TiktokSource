package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble;

import X.C0FXJ;
import X.C0FXU;
import X.C1723450uqC;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.group.api.ability.AIDoubleShowModel;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.EnterAiDoubleListPageParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupAiDoubleListAdapter extends BaseAdapter<AIDoubleShowModel> {
    public C0FXU A;
    public final Conversation B;
    public boolean C;
    public final GroupAiDoubleListAdapter$scrollerListener$1 D;
    public final EnterAiDoubleListPageParams x;
    public String y;
    public boolean z;

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (this.x.getCurrentPage() == PageType.INVITE || this.x.getCurrentPage() == PageType.CHAT_INVITE) {
            recyclerView.addOnScrollListener(this.D);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (this.x.getCurrentPage() == PageType.INVITE || this.x.getCurrentPage() == PageType.CHAT_INVITE) {
            recyclerView.removeOnScrollListener(this.D);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.GroupAiDoubleListAdapter$scrollerListener$1] */
    public GroupAiDoubleListAdapter(EnterAiDoubleListPageParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.x = params;
        this.y = "";
        this.B = C1723450uqC.LIZ().LJII(params.getConversationId());
        this.D = new RecyclerView.OnScrollListener() { // from class: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.GroupAiDoubleListAdapter$scrollerListener$1
            public Integer a;

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                LinearLayoutManager linearLayoutManager;
                int iFindLastVisibleItemPosition;
                long conversationShortId;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                if (this.b.C) {
                    return;
                }
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null && (iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition()) >= this.b.mItems.size() - 3 && this.b.z) {
                    Integer num = this.a;
                    if (num == null || num.intValue() != iFindLastVisibleItemPosition) {
                        this.a = Integer.valueOf(iFindLastVisibleItemPosition);
                        IMModuleTag iMModuleTag = IMModuleTag.GROUP_AI;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("lastPosition = ");
                        sb.append(iFindLastVisibleItemPosition);
                        sb.append(", onScrolled");
                        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                        this.b.C = true;
                        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.b.x.getConversationId());
                        if (conversationLJII != null) {
                            conversationShortId = conversationLJII.getConversationShortId();
                        } else {
                            conversationShortId = 0;
                        }
                        String conversationId = this.b.x.getConversationId();
                        GroupAiDoubleListAdapter groupAiDoubleListAdapter = this.b;
                        AIDoubleManageUtils.LIZJ(conversationShortId, conversationId, "group_invite_recommend", "click_group_add_bot_setting", groupAiDoubleListAdapter.y, new ALambdaS892S0100000_8(groupAiDoubleListAdapter, 208));
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        } else {
            context = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1880, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C0FXJ c0fxj = new C0FXJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        c0fxj.i = this.A;
        return c0fxj;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0166  */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r8, int r9) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.GroupAiDoubleListAdapter.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
