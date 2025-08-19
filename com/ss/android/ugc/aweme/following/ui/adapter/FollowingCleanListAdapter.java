package com.ss.android.ugc.aweme.following.ui.adapter;

import X.C08CP;
import X.C1034290cue;
import X.C19321610bj;
import X.C19442610vF;
import X.C19460310y6;
import X.C19466210z3;
import X.C194818113t;
import X.C556160Lkp;
import X.InterfaceC1382030lxW;
import X.InterfaceC19442910vI;
import X.InterfaceC194819113u;
import Y.ACListenerS16S0200000_2;
import Y.AObjectS175S0100000_38;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.VipIconSource;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditViewV2;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.following.ui.adapter.FollowingCleanListAdapter;
import com.ss.android.ugc.aweme.following.ui.view.FollowingCleanFollowUserBtn;
import com.ss.android.ugc.aweme.following.ui.viewmodel.FollowingCleanViewModel;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import com.ss.android.ugc.aweme.relation.UserCallbackType;
import com.ss.android.ugc.aweme.relation.view.RelationUserNameBlock;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FollowingCleanListAdapter extends BaseAdapter<Object> {
    public final FragmentActivity x;
    public final FollowingCleanViewModel y;

    public final class FollowingCleanViewHolder extends RecyclerView.ViewHolder {
        public final TextView a;
        public final FollowingCleanFollowUserBtn b;
        public final RemarkEditViewV2 c;
        public final TextView d;
        public final Lazy e;
        public final Lazy f;
        public final C19442610vF g;
        public User h;
        public final /* synthetic */ FollowingCleanListAdapter i;

        public final void h2(User user) {
            if (user.getFollowStatus() == 2) {
                this.d.setText("互相关注");
                this.d.setVisibility(0);
            } else {
                this.d.setVisibility(8);
            }
        }

        public final void i2(View view, User user) {
            Map<Integer, String> map = C19460310y6.LIZ;
            C19460310y6.LJI(user, "clean_following", this.i.y.d.LIZLLL, null, 56);
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(view.getContext(), "//user/profile");
            smartRouteBuildRoute.withParam("enter_from", "clean_following");
            smartRouteBuildRoute.withParam("uid", user.getUid());
            smartRouteBuildRoute.withParam("sec_user_id", user.getSecUid());
            smartRouteBuildRoute.withParam("profile_enterprise_type", user.getCommerceUserLevel());
            smartRouteBuildRoute.open();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FollowingCleanViewHolder(FollowingCleanListAdapter followingCleanListAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.i = followingCleanListAdapter;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.txt_desc);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            this.a = textView;
            FollowingCleanFollowUserBtn followingCleanFollowUserBtn = (FollowingCleanFollowUserBtn) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3o9_res_0x7f0ac0c0);
            this.b = followingCleanFollowUserBtn;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.mxc);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.c = (RemarkEditViewV2) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._16f_res_0x7f0ab6da);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 327));
            this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS563S0200000_38(this, followingCleanListAdapter, 60));
            this.g = new C19442610vF((InterfaceC1382030lxW) followingCleanFollowUserBtn, (InterfaceC19442910vI) new C19321610bj() { // from class: X.10z9
                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final int LIZ() {
                    return 124;
                }

                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final int LIZIZ() {
                    return 34;
                }

                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final int getChannelId() {
                    return 234;
                }

                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final String getEnterFrom() {
                    return "clean_following";
                }

                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final void LJ(int i, User user) {
                    int followerStatus;
                    String str;
                    String str2;
                    String str3;
                    String str4;
                    FollowingCleanListAdapter.FollowingCleanViewHolder followingCleanViewHolder = this.LIZ;
                    FollowingCleanFollowUserBtn followingCleanFollowUserBtn2 = followingCleanViewHolder.b;
                    User user2 = followingCleanViewHolder.h;
                    if (user2 != null) {
                        followerStatus = user2.getFollowerStatus();
                    } else {
                        followerStatus = 0;
                    }
                    followingCleanFollowUserBtn2.LJIIIZ(i, followerStatus);
                    FollowingCleanListAdapter.FollowingCleanViewHolder followingCleanViewHolder2 = this.LIZ;
                    followingCleanViewHolder2.getClass();
                    if (i == 0) {
                        str = "follow_cancel";
                    } else {
                        str = "follow";
                    }
                    FollowUserEvent followUserEvent = new FollowUserEvent(str);
                    followUserEvent.LJJJJZI = followingCleanViewHolder2.i.y.d.LIZLLL;
                    followUserEvent.LIZJ = "clean_following";
                    followUserEvent.LJJLI = "follow_button";
                    if (user.getFollowStatus() == 0) {
                        str2 = "1007";
                    } else {
                        str2 = "1036";
                    }
                    followUserEvent.LJJJJZ = str2;
                    String uid = user.getUid();
                    followUserEvent.LJJJLL = uid;
                    followUserEvent.LLFII = uid;
                    followUserEvent.LJLI = C192241102q.LIZIZ(user);
                    followUserEvent.LJLLLLLL = user.getFollowStatus();
                    if (Intrinsics.areEqual(str, "follow_cancel")) {
                        if (user.getFollowStatus() == 2) {
                            str4 = "be_followed";
                        } else {
                            str4 = "unfollow";
                        }
                        followUserEvent.LJJZ = str4;
                    } else {
                        if (user.getFollowerStatus() == 1) {
                            str3 = "mutual";
                        } else {
                            str3 = "single";
                        }
                        followUserEvent.LJJZ = str3;
                    }
                    followUserEvent.post();
                }
            }, false);
            C556160Lkp.LIZ.LJJJ(C08CP.LIZ(new ALambdaS922S0100000_38(followingCleanListAdapter, 416)), new AObjectS175S0100000_38(this, 67));
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C19466210z3.LIZJ(context, textView, true);
        }
    }

    public FollowingCleanListAdapter(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.x = context;
        this.y = (FollowingCleanViewModel) ViewModelProviders.of(context).get(FollowingCleanViewModel.class);
        new C194818113t(C08CP.LIZ(new ALambdaS922S0100000_38(this, 418)), new InterfaceC194819113u() { // from class: X.10zA
            @Override // X.InterfaceC194819113u
            public final /* synthetic */ void LIZIZ(User user, UserCallbackType userCallbackType) {
            }

            @Override // X.InterfaceC194819113u
            public final User LIZ(String str) {
                Object next;
                Collection collection = this.LIZ.mItems;
                if (collection != null) {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        next = it.next();
                        if ((next instanceof User) && Intrinsics.areEqual(((User) next).getUid(), str)) {
                            break;
                        }
                    }
                    next = null;
                } else {
                    next = null;
                }
                if (!(next instanceof User)) {
                    return null;
                }
                return (User) next;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b0b, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new FollowingCleanViewHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        FollowingCleanViewHolder followingCleanViewHolder;
        if ((viewHolder instanceof FollowingCleanViewHolder) && (followingCleanViewHolder = (FollowingCleanViewHolder) viewHolder) != null) {
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
            User item = (User) obj;
            Intrinsics.checkNotNullParameter(item, "item");
            followingCleanViewHolder.g.LJ(item);
            C1034290cue c1034290cue = (C1034290cue) followingCleanViewHolder.e.getValue();
            followingCleanViewHolder.getAdapterPosition();
            c1034290cue.LIZ(item);
            RelationUserNameBlock relationUserNameBlock = (RelationUserNameBlock) followingCleanViewHolder.f.getValue();
            followingCleanViewHolder.getAdapterPosition();
            relationUserNameBlock.LIZ(item);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(followingCleanViewHolder.itemView, new ACListenerS16S0200000_2(followingCleanViewHolder, item, 577));
            followingCleanViewHolder.h = item;
            if (StringUtilsKt.isNonNullOrEmpty(item.getRecommendReason())) {
                followingCleanViewHolder.a.setText(item.getRecommendReason());
                followingCleanViewHolder.a.setVisibility(0);
            } else {
                followingCleanViewHolder.a.setVisibility(8);
            }
            followingCleanViewHolder.h2(item);
            Map<Integer, String> map = C19460310y6.LIZ;
            String previousPage = followingCleanViewHolder.i.y.d.LIZLLL;
            Intrinsics.checkNotNullParameter(previousPage, "previousPage");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "clean_following");
            eventMapBuilderNewBuilder.appendParam("relation_tag", item.getFollowStatus());
            eventMapBuilderNewBuilder.appendParam("uid", item.getUid());
            eventMapBuilderNewBuilder.appendParam("second_info_label", item.getCleanFollowingTypes());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("following_item_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "logFollowingCleanCellShow", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
            UserCertInfo accountCertInfoStruct = item.getAccountCertInfoStruct();
            if (accountCertInfoStruct != null) {
                AccountProxyService.accountPrivilegesService().LIZ(accountCertInfoStruct, "clean_following", VipIconSource.FOLLOW, item.getUid());
            }
        }
    }
}
