package com.ss.android.ugc.aweme.socialnotice.view.adapter;

import X.C08CP;
import X.C08CQ;
import X.C19319210bL;
import X.C19319310bM;
import X.C19321610bj;
import X.C19391710n2;
import X.C19442610vF;
import X.C556160Lkp;
import X.C854750XYg;
import X.InterfaceC1382030lxW;
import X.InterfaceC19442910vI;
import Y.ACListenerS18S0200000_4;
import Y.AObjectS175S0100000_38;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditDialogConfig;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditViewV2;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.UserVerify;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class LikeUserListAdapter extends BaseAdapter<User> {
    public final LifecycleOwner x;
    public final FragmentActivity y;
    public final Map<String, Boolean> z;

    public LikeUserListAdapter(FragmentActivity mActivity, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        this.x = lifecycleOwner;
        this.y = mActivity;
        this.z = new LinkedHashMap();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        } else {
            context = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0501, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new LikeUserItemViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.x, this.y, this.z);
    }

    public static final class LikeUserItemViewHolder extends RecyclerView.ViewHolder {
        public final LifecycleOwner a;
        public final FragmentActivity b;
        public final Map<String, Boolean> c;
        public final AvatarImageWithVerify d;
        public final FollowUserBtn e;
        public final DmtTextView f;
        public final DmtTextView g;
        public final RemarkEditViewV2 h;
        public C19442610vF i;
        public User j;

        public final void h2(int i, User user) {
            boolean z;
            boolean z2;
            this.g.setVisibility(0);
            String strLIZLLL = UserNameUtils.LIZLLL(user);
            boolean z3 = true;
            if (!TextUtils.isEmpty(strLIZLLL)) {
                this.f.setText(strLIZLLL);
                this.g.setText(this.itemView.getContext().getResources().getString(R.string.__res_0x7f1131d6, user.getNickname()));
                z2 = false;
                z = true;
            } else {
                this.f.setText(user.getNickname());
                z = false;
                z2 = true;
            }
            String strLJJIIJ = C19391710n2.LIZIZ.LJJIIJ(user);
            boolean z4 = !TextUtils.isEmpty(strLJJIIJ);
            if (i != 1 && i != 2) {
                z3 = false;
            }
            if (!z3 && z4) {
                this.g.setText(strLJJIIJ);
                this.g.setCompoundDrawablesWithIntrinsicBounds(R.drawable.__res_0x7f08097b, 0, 0, 0);
                UIUtils.setViewVisibility(this.g, 0);
                return;
            }
            this.g.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            if (z4 && this.c.get(user.getUid()) != null) {
                if (z) {
                    return;
                }
                this.g.setText(strLJJIIJ);
                this.g.setCompoundDrawablesWithIntrinsicBounds(R.drawable.__res_0x7f08097b, 0, 0, 0);
                UIUtils.setViewVisibility(this.g, 0);
                return;
            }
            if (!z2) {
                return;
            }
            this.g.setText("");
            this.g.setVisibility(8);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LikeUserItemViewHolder(View view, LifecycleOwner lifecycleOwner, FragmentActivity mActivity, Map<String, Boolean> mFollowClickMap) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            Intrinsics.checkNotNullParameter(mActivity, "mActivity");
            Intrinsics.checkNotNullParameter(mFollowClickMap, "mFollowClickMap");
            this.a = lifecycleOwner;
            this.b = mActivity;
            this.c = mFollowClickMap;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.avatar);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.d = (AvatarImageWithVerify) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jbj);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.e = (FollowUserBtn) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ob2);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            this.f = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ehv);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            this.g = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hhd);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            RemarkEditViewV2 remarkEditViewV2 = (RemarkEditViewV2) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            this.h = remarkEditViewV2;
            AObjectS175S0100000_38 aObjectS175S0100000_38 = new AObjectS175S0100000_38(this, 226);
            AObjectS175S0100000_38 aObjectS175S0100000_382 = new AObjectS175S0100000_38(this, 227);
            C08CQ c08cqLIZ = C08CP.LIZ(new ALambdaS922S0100000_38(this, 913));
            IUserService iUserService = C556160Lkp.LIZ;
            iUserService.LJJJ(c08cqLIZ, aObjectS175S0100000_38);
            iUserService.LJJIIJ(c08cqLIZ, aObjectS175S0100000_382);
            C19319310bM c19319310bM = new C19319310bM();
            c19319310bM.LIZJ = mFollowClickMap;
            c19319310bM.LIZLLL = false;
            C19319210bL c19319210bL = new C19319210bL(c19319310bM);
            FragmentManager supportFragmentManager = mActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            RemarkEditDialogConfig remarkEditDialogConfigLIZ = new RemarkEditDialogConfig.Builder().LIZ();
            C854750XYg c854750XYg = new C854750XYg();
            c854750XYg.LIZ = "fans";
            remarkEditViewV2.LIZIZ(c19319210bL, supportFragmentManager, remarkEditDialogConfigLIZ, c854750XYg.LIZ());
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Object obj = this.mItems.get(i);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        User user = (User) obj;
        if (viewHolder instanceof LikeUserItemViewHolder) {
            final LikeUserItemViewHolder likeUserItemViewHolder = (LikeUserItemViewHolder) viewHolder;
            likeUserItemViewHolder.getClass();
            Intrinsics.checkNotNullParameter(user, "user");
            likeUserItemViewHolder.j = user;
            C19442610vF c19442610vF = likeUserItemViewHolder.i;
            if (c19442610vF != null) {
                IUserService iUserService = C556160Lkp.LIZ;
                iUserService.LIZIZ(c19442610vF);
                iUserService.LJJJLL(c19442610vF.n);
                c19442610vF.e = null;
                likeUserItemViewHolder.i = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(likeUserItemViewHolder.itemView, new ACListenerS18S0200000_4(user, likeUserItemViewHolder, 331));
            if (likeUserItemViewHolder.i == null) {
                C19442610vF c19442610vF2 = new C19442610vF((InterfaceC1382030lxW) likeUserItemViewHolder.e, (InterfaceC19442910vI) new C19321610bj() { // from class: X.10up
                    @Override // X.C19321610bj, X.InterfaceC19442910vI
                    public final int LIZ() {
                        return 69;
                    }

                    @Override // X.C19321610bj, X.InterfaceC19442910vI
                    public final int LIZIZ() {
                        return 23;
                    }

                    @Override // X.C19321610bj, X.InterfaceC19442910vI
                    public final String getEnterFrom() {
                        return "favourite_message_detail";
                    }

                    @Override // X.C19321610bj, X.InterfaceC19442910vI
                    public final void LJ(int i2, User user2) {
                        String str;
                        String str2;
                        String str3;
                        likeUserItemViewHolder.e.LJIIIZ(i2, user2.getFollowerStatus());
                        if (i2 == 0) {
                            str = "follow_cancel";
                        } else {
                            str = "follow";
                        }
                        FollowUserEvent followUserEvent = new FollowUserEvent(str);
                        followUserEvent.LIZJ = "favourite_message_detail";
                        String uid = user2.getUid();
                        followUserEvent.LJJJLL = uid;
                        followUserEvent.LLFII = uid;
                        if (Intrinsics.areEqual(str, "follow_cancel")) {
                            if (user2.getFollowStatus() == 2) {
                                str3 = "be_followed";
                            } else {
                                str3 = "unfollow";
                            }
                            followUserEvent.LJJZ = str3;
                        } else {
                            if (user2.getFollowerStatus() == 1) {
                                str2 = "mutual";
                            } else {
                                str2 = "single";
                            }
                            followUserEvent.LJJZ = str2;
                        }
                        followUserEvent.post();
                    }
                }, false);
                likeUserItemViewHolder.i = c19442610vF2;
                c19442610vF2.LJ(user);
            }
            likeUserItemViewHolder.d.setUserData(new UserVerify(user.getAvatarThumb(), user.getCustomVerify(), user.getEnterpriseVerifyReason(), Integer.valueOf(user.getVerificationType()), user.getWeiboVerify(), user.getAccountCertInfoStruct()));
            likeUserItemViewHolder.h2(user.getFollowStatus(), user);
            likeUserItemViewHolder.h.LIZ(user);
        }
    }
}
