package com.ss.android.ugc.aweme.recuser.service;

import X.C0G0B;
import X.C19326810cZ;
import X.C19345410fZ;
import X.C19345710fc;
import X.C19362310iI;
import X.C941240aUZ;
import X.InterfaceC1021040cZH;
import X.InterfaceC941250aUa;
import Y.AConsumerS89S0100000_1;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bigcard.manager.InsertRecUserCardIntoRecFeedManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.feed.utils.RelationStatistics;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recentlyremoved.RemovedFriendItemView;
import com.ss.android.ugc.aweme.recuser.config.RelationActionConfig;
import com.ss.android.ugc.aweme.recuser.config.RelationAdapterConfig;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.recuser.core.api.RecommendApi;
import com.ss.android.ugc.aweme.recuser.core.logic.RecommendUserHelper;
import com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService;
import com.ss.android.ugc.aweme.recuserdialog.RecommendUserDialogFragment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RecommendUsersServiceImpl implements IRecommendUsersService {
    public static RecommendUsersServiceImpl LJIILL() {
        return new RecommendUsersServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService
    public final long LJIIJ() {
        return 200L;
    }

    @Override // com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService
    public final InterfaceC941250aUa LIZ() {
        return C941240aUZ.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService
    public final InterfaceC1021040cZH LJIIL() {
        return InsertRecUserCardIntoRecFeedManager.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService
    public final boolean LJFF() {
        RecommendUserDialogFragment.Companion.getClass();
        return RecommendUserDialogFragment.isShowing;
    }

    @Override // com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService
    public final void LIZJ(C19345410fZ param) {
        Intrinsics.checkNotNullParameter(param, "param");
        final String str = param.LIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        EventBusWrapper.post(new Object(str) { // from class: X.10fd
            {
                Intrinsics.checkNotNullParameter(str, "uid");
            }
        });
        String str3 = param.LIZ;
        if (str3 != null) {
            str2 = str3;
        }
        C0G0B.LIZ(RecommendApi.LIZ(new C19326810cZ(str2, param.LIZIZ, param.LIZLLL, param.LJ))).subscribe(new AConsumerS89S0100000_1(new ALambdaS922S0100000_38(param, 845), 20), new AConsumerS89S0100000_1(new ALambdaS922S0100000_38(param, 846), 20));
    }

    @Override // com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService
    public final void LJIILIIL(C19345710fc param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Set<String> set = RelationStatistics.LIZ;
        if (Intrinsics.areEqual(param.LIZJ, "click_push_offline_friends")) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "others_homepage");
            eventMapBuilderNewBuilder.appendParam("previous_page", "out_push");
            eventMapBuilderNewBuilder.appendParam("user_id", AccountProxyService.userService().getCurUserId());
            eventMapBuilderNewBuilder.appendParam("rec_uid", param.LIZ);
            eventMapBuilderNewBuilder.appendParam("push_id", param.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("gd_label", param.LIZJ);
            eventMapBuilderNewBuilder.appendParam("event_type", "enter_profile");
            eventMapBuilderNewBuilder.appendParam("card_type", "card");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_card", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.utils.RelationStatistics", "com.ss.android.ugc.aweme.feed.utils.RelationStatistics", "mobClickRecommendUserPush", "(Lcom/ss/android/ugc/aweme/recuserbiz/data/RecommendPushParam;)V", "0");
        }
        if (Intrinsics.areEqual(param.LIZJ, "click_push_rec_mate") || (Intrinsics.areEqual(param.LIZJ, "click_push_offline_friends") && C19362310iI.LIZIZ.LJIIIIZZ())) {
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("event_type", "enter_profile");
            eventMapBuilderNewBuilder2.appendParam("enter_from", "push");
            eventMapBuilderNewBuilder2.appendParam("card_type", "push");
            eventMapBuilderNewBuilder2.appendParam("rec_uid", param.LIZ);
            eventMapBuilderNewBuilder2.appendParam("rec_reason", "");
            eventMapBuilderNewBuilder2.appendParam("relation_tag", "");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("friend_card", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.feed.utils.RelationStatistics", "com.ss.android.ugc.aweme.feed.utils.RelationStatistics", "mobClickRecommendUserPush", "(Lcom/ss/android/ugc/aweme/recuserbiz/data/RecommendPushParam;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService
    public final BaseAdapter<User> LJIIIIZZ(final LifecycleOwner lifecycleOwner, final RelationItemViewMobParams mMobParams) {
        Intrinsics.checkNotNullParameter(mMobParams, "mMobParams");
        return new BaseAdapter<User>(lifecycleOwner, mMobParams) { // from class: X.10c2
            public final LifecycleOwner x;
            public final RelationItemViewMobParams y;
            public final RelationAdapterConfig z;

            @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
            public final void LLLLZI(List<User> list) {
                if (list != null && !list.isEmpty()) {
                    super.LLLLZI(list);
                    return;
                }
                List<T> list2 = this.mItems;
                if (list2 != 0) {
                    list2.clear();
                }
                notifyDataSetChanged();
            }

            @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
                C19324310cA c19324310cA;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if ((holder instanceof C19324310cA) && (c19324310cA = (C19324310cA) holder) != null) {
                    c19324310cA.a.LJIILLIIL();
                }
            }

            @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
                RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(viewGroup);
                View view = viewHolderOnCreateFooterViewHolder.itemView;
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f06011f));
                viewHolderOnCreateFooterViewHolder.itemView.getLayoutParams().height = UnitUtils.dp2px(74.0d);
                Intrinsics.checkNotNull(viewHolderOnCreateFooterViewHolder);
                return viewHolderOnCreateFooterViewHolder;
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return new C19324310cA(new RemovedFriendItemView(context, this.y, this.z.LJ));
            }

            {
                RelationAdapterConfig.Builder builder = new RelationAdapterConfig.Builder();
                builder.LIZ = lifecycleOwner;
                builder.LJIIZILJ = 0;
                C19323410c1 c19323410c1 = new C19323410c1();
                c19323410c1.LIZIZ = false;
                c19323410c1.LIZJ = true;
                C19321110be c19321110be = new C19321110be();
                c19321110be.LJIIIIZZ = 0;
                c19321110be.LIZ = false;
                c19321110be.LJ = UnitUtils.dp2px(80.0d);
                c19323410c1.LJI = new RelationActionConfig(c19321110be);
                C19323610c3 c19323610c3 = new C19323610c3();
                c19323610c3.LIZIZ = false;
                c19323610c3.LIZJ = true;
                c19323410c1.LJ = new C19323910c6(c19323610c3);
                C19323810c5 c19323810c5 = new C19323810c5();
                c19323810c5.LIZIZ = 1;
                c19323410c1.LJFF = new C19324010c7(c19323810c5);
                builder.LIZLLL = new C19322910bw(c19323410c1);
                RelationAdapterConfig relationAdapterConfig = new RelationAdapterConfig(builder);
                Intrinsics.checkNotNullParameter(mMobParams, "mobParams");
                this.x = lifecycleOwner;
                this.y = mMobParams;
                this.z = relationAdapterConfig;
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                View view;
                RemovedFriendItemView removedFriendItemView;
                View divider;
                RemovedFriendItemView removedFriendItemView2;
                View divider2;
                RemovedFriendItemView removedFriendItemView3;
                View divider3;
                C19324310cA c19324310cA;
                if ((viewHolder instanceof C19324310cA) && (c19324310cA = (C19324310cA) viewHolder) != null) {
                    Object obj = this.mItems.get(i);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
                    c19324310cA.a.LJIILL((User) obj, i);
                }
                if (viewHolder != null && (view = viewHolder.itemView) != null) {
                    if (i == 0) {
                        view.setBackground(ContextCompat.getDrawable(view.getContext(), R.drawable.__res_0x7f0852ae));
                        if ((view instanceof RemovedFriendItemView) && (removedFriendItemView3 = (RemovedFriendItemView) view) != null && (divider3 = removedFriendItemView3.getDivider()) != null) {
                            divider3.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    if (i == getBasicItemCount() - 1) {
                        view.setBackground(ContextCompat.getDrawable(view.getContext(), R.drawable.__res_0x7f0852ad));
                        if (!(view instanceof RemovedFriendItemView) || (removedFriendItemView2 = (RemovedFriendItemView) view) == null || (divider2 = removedFriendItemView2.getDivider()) == null) {
                            return;
                        }
                        divider2.setVisibility(8);
                        return;
                    }
                    view.setBackground(ContextCompat.getDrawable(view.getContext(), R.color.__res_0x7f0600d5));
                    if (!(view instanceof RemovedFriendItemView) || (removedFriendItemView = (RemovedFriendItemView) view) == null || (divider = removedFriendItemView.getDivider()) == null) {
                        return;
                    }
                    divider.setVisibility(0);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService
    public final void LIZIZ(User user, RelationItemViewMobParams mobParams, int i) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        RecommendUserHelper.LJIIIZ(user, mobParams, i);
    }

    @Override // com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService
    public final void LIZLLL(User user, RelationItemViewMobParams mobParams, int i) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        RecommendUserHelper.LJIIIIZZ(user, mobParams, i);
    }

    @Override // com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService
    public final void LJI(int i, User user, RelationItemViewMobParams mobParams) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        RecommendUserHelper.LIZJ(user, mobParams, "click_big_card", i);
    }

    @Override // com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService
    public final void LJIIIZ(User user, RelationItemViewMobParams mobParams, int i) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        RecommendUserHelper.LJIIJJI(user, mobParams, i);
    }

    @Override // com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService
    public final void LJIIJJI(User user, RelationItemViewMobParams mobParams, int i) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        RecommendUserHelper.LJIIL(user, mobParams, i);
    }

    @Override // com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService
    public final void LJII(User user, RelationItemViewMobParams mobParams, int i) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        RecommendUserHelper.LJIILIIL(user, mobParams, i, AFLambdaS396S0000000_38.get$arr$(458));
    }

    @Override // com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService
    public final void LJ(User user, RelationItemViewMobParams mobParams, int i, int i2) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        RecommendUserHelper.LIZLLL(user, mobParams, i, i2);
    }

    @Override // com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService
    public final void LJIILJJIL(Context context, User user, RelationItemViewMobParams mobParams, int i) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        RecommendUserHelper.LIZIZ(context, user, mobParams, i);
    }
}
