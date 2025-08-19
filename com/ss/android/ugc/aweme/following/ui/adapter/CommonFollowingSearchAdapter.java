package com.ss.android.ugc.aweme.following.ui.adapter;

import X.C08CP;
import X.C110E;
import X.C1830110xcE;
import X.C19321610bj;
import X.C19442610vF;
import X.C556160Lkp;
import X.InterfaceC1082820eAv;
import X.InterfaceC1382030lxW;
import X.InterfaceC19442910vI;
import X.InterfaceC19443510vO;
import X.InterfaceC781030Ude;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS6S0300000_4;
import Y.AObjectS91S0200000_38;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.following.recent.unread.UnreadRecentUpdateActivity;
import com.ss.android.ugc.aweme.following.ui.adapter.CommonFollowingSearchAdapter;
import com.ss.android.ugc.aweme.following.ui.moreOption.MoreOptionManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import com.ss.android.ugc.aweme.utils.UserVerify;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CommonFollowingSearchAdapter extends BaseAdapter<IMUser> {
    public final String A;
    public String B;
    public final FragmentManager x;
    public final LifecycleOwner y;
    public final String z;

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d120a, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new ViewHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.y);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        final ViewHolder viewHolder;
        final IMUser iMUser;
        User user;
        ActiveStatusViewHolderHolder activeStatusViewHolderHolderLJ;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Context context = null;
        if ((holder instanceof ViewHolder) && (viewHolder = (ViewHolder) holder) != null && (iMUser = (IMUser) this.mItems.get(i)) != null) {
            RelativeLayout relativeLayout = viewHolder.j;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            ImageView imageView = viewHolder.i;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            RelativeLayout relativeLayout2 = viewHolder.j;
            if (relativeLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout2, new ACListenerS18S0200000_4(viewHolder, viewHolder.r, 168));
            }
            IMUser.Companion.getClass();
            User userLIZLLL = IMUser.Companion.LIZLLL(iMUser);
            if (userLIZLLL.getFollowStatus() == 2) {
                userLIZLLL.setFollowerStatus(1);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHolder.itemView, new ACListenerS6S0300000_4(userLIZLLL, viewHolder, viewHolder.r, 37));
            UserVerify userVerify = new UserVerify(userLIZLLL.getAvatarThumb(), userLIZLLL.getCustomVerify(), userLIZLLL.getEnterpriseVerifyReason(), Integer.valueOf(userLIZLLL.getVerificationType()), userLIZLLL.getWeiboVerify(), userLIZLLL.getAccountCertInfoStruct());
            AvatarImageWithVerify avatarImageWithVerify = viewHolder.b;
            if (avatarImageWithVerify != null) {
                avatarImageWithVerify.setUserData(userVerify);
            }
            C110E.LJ(viewHolder.c, iMUser, viewHolder.r.B);
            C110E.LIZJ(viewHolder.d, iMUser, viewHolder.r.B, viewHolder.o);
            C19442610vF c19442610vF = viewHolder.l;
            final CommonFollowingSearchAdapter commonFollowingSearchAdapter = viewHolder.r;
            c19442610vF.e = new InterfaceC19443510vO() { // from class: X.110C
                @Override // X.InterfaceC19443510vO
                public final void LIZ(FollowStatus followStatus) {
                    if (followStatus != null) {
                        C110E.LJ(viewHolder.c, iMUser, commonFollowingSearchAdapter.B);
                        CommonFollowingSearchAdapter.ViewHolder viewHolder2 = viewHolder;
                        C110E.LIZJ(viewHolder2.d, iMUser, commonFollowingSearchAdapter.B, viewHolder2.o);
                        if (followStatus.isFollowSuccess()) {
                            iMUser.setFollowStatus(followStatus.getFollowStatus());
                        }
                    }
                }
            };
            c19442610vF.LJ(userLIZLLL);
            viewHolder.f10243m = userLIZLLL;
            viewHolder.n = iMUser;
            IImUserActiveService userActiveStatusService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getUserActiveStatusService();
            if (viewHolder.p == null && userActiveStatusService != null) {
                Object obj = viewHolder.a;
                if (obj instanceof Fragment) {
                    activeStatusViewHolderHolderLJ = userActiveStatusService.LIZIZ(viewHolder.g, UserActiveFetchScene.FOLLOWING_LIST_PULL, (Fragment) obj);
                } else {
                    ImageView imageView2 = viewHolder.g;
                    UserActiveFetchScene userActiveFetchScene = UserActiveFetchScene.FOLLOWING_LIST_PULL;
                    if (obj instanceof Context) {
                        context = (Context) obj;
                    }
                    activeStatusViewHolderHolderLJ = userActiveStatusService.LJ(imageView2, userActiveFetchScene, context);
                }
                viewHolder.p = activeStatusViewHolderHolderLJ;
            }
            InterfaceC1082820eAv interfaceC1082820eAv = viewHolder.p;
            if (interfaceC1082820eAv != null && (user = viewHolder.f10243m) != null) {
                String secUid = user.getSecUid();
                final CommonFollowingSearchAdapter commonFollowingSearchAdapter2 = viewHolder.r;
                interfaceC1082820eAv.LIZIZ(secUid, 0, new InterfaceC781030Ude() { // from class: X.110B
                    @Override // X.InterfaceC781030Ude
                    public final void LIZ(Pair<Boolean, String> pair) {
                        viewHolder.o = pair.getSecond();
                        CommonFollowingSearchAdapter.ViewHolder viewHolder2 = viewHolder;
                        C110E.LIZJ(viewHolder2.d, viewHolder2.n, commonFollowingSearchAdapter2.B, viewHolder2.o);
                    }
                });
            }
            AvatarImageWithVerify avatarImageWithVerify2 = viewHolder.b;
            if (avatarImageWithVerify2 != null) {
                avatarImageWithVerify2.LIZJ();
            }
            viewHolder.itemView.getContext();
            C1830110xcE.LIZ(viewHolder.h, userLIZLLL, false);
        }
    }

    public CommonFollowingSearchAdapter(FragmentManager fm, UnreadRecentUpdateActivity lifecycleOwner, String str) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.x = fm;
        this.y = lifecycleOwner;
        this.z = "follow_recent_update";
        this.A = str;
        this.B = "";
    }

    public final class ViewHolder extends RecyclerView.ViewHolder {
        public final LifecycleOwner a;
        public AvatarImageWithVerify b;
        public TextView c;
        public TextView d;
        public FollowUserButton e;
        public View f;
        public ImageView g;
        public ImageView h;
        public ImageView i;
        public RelativeLayout j;
        public View k;
        public final C19442610vF l;

        /* renamed from: m, reason: collision with root package name */
        public User f10243m;
        public IMUser n;
        public String o;
        public InterfaceC1082820eAv p;
        public final MoreOptionManager q;
        public final /* synthetic */ CommonFollowingSearchAdapter r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(final CommonFollowingSearchAdapter commonFollowingSearchAdapter, View itemView, LifecycleOwner lifecycleOwner) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            this.r = commonFollowingSearchAdapter;
            this.a = lifecycleOwner;
            new CommonFollowingSearchAdapterViewHolderViewBinding(this, itemView);
            FollowUserButton followUserButton = this.e;
            if (followUserButton != null) {
                followUserButton.LIZ(R.drawable.__res_0x7f080ea7, R.drawable.__res_0x7f080eac, R.drawable.__res_0x7f080ea9);
            }
            FollowUserButton followUserButton2 = this.e;
            if (followUserButton2 != null) {
                followUserButton2.setUnFollowBgResId(R.drawable.__res_0x7f08528e);
            }
            this.l = new C19442610vF((InterfaceC1382030lxW) this.e, (InterfaceC19442910vI) new C19321610bj() { // from class: X.10ww
                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final int LIZ() {
                    return 25;
                }

                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final int LIZIZ() {
                    return 25;
                }

                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final int getChannelId() {
                    return 230;
                }

                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final String getEnterFrom() {
                    return commonFollowingSearchAdapter.z;
                }

                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final String getPreviousPage() {
                    String str = commonFollowingSearchAdapter.A;
                    if (str == null) {
                        return "";
                    }
                    return str;
                }

                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final void LJ(int i, User user) {
                    String str;
                    String str2;
                    Intrinsics.checkNotNullParameter(user, "user");
                    if (i == 0) {
                        str = "follow_cancel";
                    } else {
                        str = "follow";
                    }
                    FollowUserEvent followUserEvent = new FollowUserEvent(str);
                    followUserEvent.LJJJJZI = getPreviousPage();
                    followUserEvent.LIZJ = commonFollowingSearchAdapter.z;
                    followUserEvent.LJJLI = "click_search_result";
                    followUserEvent.LJJZ = C19453210wx.LIZJ(user, str);
                    if (i == 1) {
                        str2 = "1007";
                    } else {
                        str2 = "1036";
                    }
                    followUserEvent.LJJJJZ = str2;
                    String uid = user.getUid();
                    followUserEvent.LJJJLL = uid;
                    followUserEvent.LLFII = uid;
                    followUserEvent.post();
                }
            }, false);
            Context context = itemView.getContext();
            if (context instanceof FragmentActivity) {
                this.q = MoreOptionManager.Companion.LIZ((FragmentActivity) context, lifecycleOwner, commonFollowingSearchAdapter.z, "click_search_result", "homepage_follow", MoreOptionManager.Companion.LIZIZ());
            }
            C556160Lkp.LIZ.LJJIIJ(C08CP.LIZ(new ALambdaS922S0100000_38(this, 414)), new AObjectS91S0200000_38(this, commonFollowingSearchAdapter, 1));
            TextView textView = this.d;
            if (textView != null) {
                textView.setTextSize(1, 13.0f);
            }
            ImageView imageView = this.i;
            if (imageView != null) {
                imageView.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.TextPrimary));
            }
        }
    }
}
