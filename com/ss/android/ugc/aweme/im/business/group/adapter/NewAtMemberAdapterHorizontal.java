package com.ss.android.ugc.aweme.im.business.group.adapter;

import X.AbstractC375870Ehi;
import X.AbstractC396590Fa2;
import X.C0FE8;
import X.C398630FdK;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.group.adapter.FakeSearchMoreAiIMContact;
import com.ss.android.ugc.aweme.im.business.group.viewmodel.GroupAtMemberListViewModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.MangoAIPhase2Setting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.SingleChatAIMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.exview.ImAvatarImageView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS630S0200000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes54.dex */
public final class NewAtMemberAdapterHorizontal extends NewAtMemberAdapter {
    public final C0FE8 H;
    public final RecyclerView I;

    /* renamed from: J, reason: collision with root package name */
    public final Function3<? super Integer, ? super Integer, ? super View, Unit> f10527J;
    public final Lazy K;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
    public final void LLLLZLLLI(AbstractC396590Fa2<IMContact> holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
    public final Function3<Integer, Integer, View, Unit> LLLZ() {
        return this.f10527J;
    }

    public final GroupAtMemberListViewModel LLLZIL() {
        return (GroupAtMemberListViewModel) this.K.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (i < LLLLZIL()) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        if (getItem(i) instanceof FakeSearchMoreAiIMContact) {
            return 10001;
        }
        if (getItem(i) instanceof SingleChatAIMember) {
            return BuildConfig.VERSION_CODE;
        }
        return super.getBasicItemViewType(i);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, final int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onBindBasicViewHolder(holder, i);
        TimonTransmit.android_view_View_post(holder.itemView, new Runnable() { // from class: X.0FdI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView.LayoutManager layoutManager;
                LinearLayoutManager linearLayoutManager;
                int iFindLastVisibleItemPosition;
                String conversationId;
                if (this.a.LLLZIL() != null) {
                    GroupAtMemberListViewModel groupAtMemberListViewModelLLLZIL = this.a.LLLZIL();
                    Intrinsics.checkNotNull(groupAtMemberListViewModelLLLZIL);
                    if (groupAtMemberListViewModelLLLZIL.B > 0) {
                        RecyclerView recyclerView = this.a.I;
                        Conversation conversationXl1 = null;
                        if (recyclerView != null) {
                            layoutManager = recyclerView.getLayoutManager();
                        } else {
                            layoutManager = null;
                        }
                        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                            if (linearLayoutManager.getStackFromEnd()) {
                                iFindLastVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                            } else {
                                iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                            }
                            if (iFindLastVisibleItemPosition == i) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                C398640FdL c398640FdL = new C398670FdO() { // from class: X.0FdL
                                };
                                GroupAtMemberListViewModel groupAtMemberListViewModelLLLZIL2 = this.a.LLLZIL();
                                Intrinsics.checkNotNull(groupAtMemberListViewModelLLLZIL2);
                                Conversation conversationXl12 = groupAtMemberListViewModelLLLZIL2.xl1();
                                if (conversationXl12 != null) {
                                    conversationId = conversationXl12.getConversationId();
                                } else {
                                    conversationId = null;
                                }
                                GroupAtMemberListViewModel groupAtMemberListViewModelLLLZIL3 = this.a.LLLZIL();
                                Intrinsics.checkNotNull(groupAtMemberListViewModelLLLZIL3);
                                long j = groupAtMemberListViewModelLLLZIL3.C;
                                GroupAtMemberListViewModel groupAtMemberListViewModelLLLZIL4 = this.a.LLLZIL();
                                Intrinsics.checkNotNull(groupAtMemberListViewModelLLLZIL4);
                                long j2 = j - groupAtMemberListViewModelLLLZIL4.B;
                                GroupAtMemberListViewModel groupAtMemberListViewModelLLLZIL5 = this.a.LLLZIL();
                                Intrinsics.checkNotNull(groupAtMemberListViewModelLLLZIL5);
                                long j3 = jCurrentTimeMillis - groupAtMemberListViewModelLLLZIL5.B;
                                GroupAtMemberListViewModel groupAtMemberListViewModelLLLZIL6 = this.a.LLLZIL();
                                if (groupAtMemberListViewModelLLLZIL6 != null) {
                                    conversationXl1 = groupAtMemberListViewModelLLLZIL6.xl1();
                                }
                                String strLJJIJIIJIL = ConversationExtKt.LJJIJIIJIL(conversationXl1);
                                c398640FdL.getClass();
                                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                                c1849320y7D.LJJIFFI("conversation_id", conversationId);
                                c1849320y7D.LJIJJLI(j2, "data_cost_time");
                                c1849320y7D.LJIJJLI(j3, "cost_time");
                                c1849320y7D.LJJIFFI("group_create_type", strLJJIJIIJIL);
                                c398640FdL.LIZ("im_group_at_panel_event", conversationId, c1849320y7D.builder());
                                GroupAtMemberListViewModel groupAtMemberListViewModelLLLZIL7 = this.a.LLLZIL();
                                Intrinsics.checkNotNull(groupAtMemberListViewModelLLLZIL7);
                                groupAtMemberListViewModelLLLZIL7.B = 0L;
                            }
                        }
                    }
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
    public final AbstractC396590Fa2 LLLZI(int i, final ViewGroup parent, LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (i != 10001) {
            if (i != 10002) {
                return new C398630FdK(parent, this.F);
            }
            final AbstractC375870Ehi abstractC375870Ehi = this.F;
            return new C398630FdK(parent, abstractC375870Ehi) { // from class: X.0FdJ
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(parent, abstractC375870Ehi);
                    Intrinsics.checkNotNullParameter(parent, "parent");
                }

                @Override // X.C398630FdK, X.AbstractC396590Fa2
                public final /* bridge */ /* synthetic */ void h2(int i2, Object obj, Object obj2) throws NumberFormatException {
                    h2((IMContact) obj, (IMContact) obj2, i2);
                }

                @Override // X.C398630FdK
                /* renamed from: o2 */
                public final void h2(IMContact item, IMContact iMContact, int i2) throws NumberFormatException {
                    ImAvatarImageView imAvatarImageView;
                    Intrinsics.checkNotNullParameter(item, "item");
                    super.h2(item, iMContact, i2);
                    if (item instanceof SingleChatAIMember) {
                        this.v.setVisibility(0);
                        C562980Lvp.LIZ(this.itemView.getContext(), this.v);
                        AvatarImageView avatarImageView = this.e;
                        if ((avatarImageView instanceof ImAvatarImageView) && (imAvatarImageView = (ImAvatarImageView) avatarImageView) != null) {
                            imAvatarImageView.LJIIL(7.0f, 3.0f, true);
                        }
                    }
                }
            };
        }
        return new AbstractC396590Fa2<IMContact>(parent) { // from class: X.0FdH
            public final SessionInfo r;
            public final ImageView s;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1909, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, false);
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                this.r = (SessionInfo) InjectionViewModelKt.LIZIZ(context, "sessionInfo");
                this.s = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.icon);
                View view = this.c;
                if (view != null) {
                    view.setBackground(null);
                }
            }

            @Override // X.AbstractC396590Fa2
            public final void h2(int i2, Object obj, Object obj2) {
                String conversationId;
                IMContact item = (IMContact) obj;
                Intrinsics.checkNotNullParameter(item, "item");
                SessionInfo sessionInfo = this.r;
                Boolean boolValueOf = null;
                if (sessionInfo != null) {
                    conversationId = sessionInfo.getConversationId();
                } else {
                    conversationId = null;
                }
                SessionInfo sessionInfo2 = this.r;
                if (sessionInfo2 != null) {
                    boolValueOf = Boolean.valueOf(sessionInfo2.getFromHalfScreen());
                }
                boolean zLIZ = C1722330uoO.LIZ(boolValueOf, conversationId);
                int i3 = R.drawable.im_icon_search_ai_night;
                if (zLIZ) {
                    this.h.setTextColor(-1);
                    this.s.setBackground(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_item_group_member_at_search_ai_bg_with_chatbg));
                    ImageView imageView = this.s;
                    if (!TiktokSkinHelper.isNightMode()) {
                        i3 = R.drawable.im_icon_search_ai;
                    }
                    imageView.setImageResource(i3);
                } else {
                    TextView textView = this.h;
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getResources(), R.color.TextPrimary));
                    this.s.setBackground(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_item_group_member_at_seatch_ai_bg));
                    ImageView imageView2 = this.s;
                    if (!TiktokSkinHelper.isNightMode()) {
                        i3 = R.drawable.im_icon_search_ai;
                    }
                    imageView2.setImageResource(i3);
                }
                if (item instanceof FakeSearchMoreAiIMContact) {
                    FakeSearchMoreAiIMContact fakeSearchMoreAiIMContact = (FakeSearchMoreAiIMContact) item;
                    if (fakeSearchMoreAiIMContact.getAtType() == GroupAtMemberListViewModel.GroupAtType.AI_DOUBLE_MANGO || fakeSearchMoreAiIMContact.getAtType() == GroupAtMemberListViewModel.GroupAtType.AI_SATISFY_ROLE) {
                        TextView textView2 = this.h;
                        String strLIZJ = ((C398660FdN) MangoAIPhase2Setting.LIZIZ.getValue()).LIZJ();
                        if (strLIZJ == null) {
                            strLIZJ = "添加更多";
                        }
                        textView2.setText(strLIZJ);
                    }
                }
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewAtMemberAdapterHorizontal(C0FE8 panel, AbstractC375870Ehi abstractC375870Ehi, LifecycleOwner owner, RecyclerView recyclerView) {
        super(abstractC375870Ehi, owner);
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.H = panel;
        this.I = recyclerView;
        this.z = 0;
        this.f10527J = new ALambdaS630S0200000_8(this, abstractC375870Ehi, 5);
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 166));
    }
}
