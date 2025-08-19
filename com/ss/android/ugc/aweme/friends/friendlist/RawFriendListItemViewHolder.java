package com.ss.android.ugc.aweme.friends.friendlist;

import X.AnonymousClass1164;
import X.C04HE;
import X.C055B;
import X.C05AE;
import X.C08CP;
import X.C0G0D;
import X.C0LKR;
import X.C10X0;
import X.C1362860lSb;
import X.C1382170lxk;
import X.C1734970v8m;
import X.C1735050v8u;
import X.C1735060v8v;
import X.C1737590vD0;
import X.C192188100p;
import X.C19302110Wq;
import X.C19425210sR;
import X.C19453610x1;
import X.C19512111Fk;
import X.C556160Lkp;
import X.C781120Udn;
import X.C817760Vvn;
import X.C845903Cc;
import X.InterfaceC1082820eAv;
import X.InterfaceC1861020yQ5;
import X.InterfaceC19299710Vs;
import X.InterfaceC19359610hr;
import X.InterfaceC19371510jm;
import X.InterfaceC19372810jz;
import X.InterfaceC19374710kI;
import X.InterfaceC194781112i;
import X.InterfaceC781030Ude;
import Y.AContinuationS96S1100000_36;
import Y.AObjectS175S0100000_38;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.friends.adapter.FriendList;
import com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.security.IMSendMessageLinkUtils;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.service.IExternalConversationService;
import com.ss.android.ugc.aweme.mate.matelist.MateListUtils;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.UserVerify;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class RawFriendListItemViewHolder extends RecyclerView.ViewHolder implements InterfaceC19359610hr {
    public Pair<Boolean, String> A;
    public Set<String> B;
    public int C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final LifecycleOwner a;
    public final ViewGroup b;
    public final InterfaceC194781112i c;
    public final View d;
    public final DmtTextView e;
    public final DmtTextView f;
    public final ImageView g;
    public final ImageView h;
    public final DmtTextView i;
    public final ImageView j;
    public final DmtTextView k;
    public final ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public UserVerify f10256m;
    public FriendList n;
    public final RawFriendListViewModel o;
    public User p;
    public InterfaceC1861020yQ5 q;
    public final Map<String, String> r;
    public final RawFamiliarFriendsViewModel s;

    /* renamed from: t, reason: collision with root package name */
    public final InterfaceC19299710Vs f10257t;
    public boolean u;
    public Set<String> v;
    public EntryLightInteractionConf w;
    public final Lazy x;
    public InterfaceC1082820eAv y;
    public Boolean z;

    @Override // X.InterfaceC19359610hr
    public final void onFollowFail(Exception exc) {
    }

    @Override // X.InterfaceC19359610hr
    public final void onFollowSuccess(FollowStatus followStatus) {
    }

    public final void j2() {
        C04HE.LIZIZ(this.j);
        C04HE.LIZIZ(this.l);
        C04HE.LIZ(this.j, UnitUtils.dp2px(26.0d), UnitUtils.dp2px(26.0d), UnitUtils.dp2px(16.0d), UnitUtils.dp2px(16.0d));
        C04HE.LIZ(this.l, UnitUtils.dp2px(26.0d), UnitUtils.dp2px(26.0d), UnitUtils.dp2px(16.0d), UnitUtils.dp2px(16.0d));
    }

    public final void q2() {
        if (getAdapterPosition() >= 0 && this.u) {
            RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel = this.s;
            if (rawFamiliarFriendsViewModel.v && C0G0D.LIZLLL(rawFamiliarFriendsViewModel.C.getValue())) {
                AnonymousClass1164.LIZIZ.LJIJI().LJIJ(new C10X0(this.p, k2(this.p, this.A), "friends_list"));
            }
        }
    }

    public final void u2() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C05AE.LIZ(itemView, h2(this.f, h2(((InterfaceC19371510jm) ((InterfaceC19374710kI) this.G.getValue()).view()).getNameView(), "")).toString());
    }

    public final void t2() {
        User user = this.p;
        if (user == null) {
            return;
        }
        String str = null;
        String str2 = "friends_list";
        boolean z = true;
        if (this.w != null) {
            C1735060v8v c1735060v8v = new C1735060v8v();
            c1735060v8v.LJFF(this.w);
            String uid = user.getUid();
            if (uid == null) {
                uid = "";
            }
            c1735060v8v.LJIILIIL(uid);
            c1735060v8v.LJI(new C1734970v8m(str2, str, 6));
            c1735060v8v.LIZIZ(new C1737590vD0(this.k, ((InterfaceC19372810jz) ((InterfaceC19374710kI) this.F.getValue()).view()).getAvatarImageWithVerify()));
            c1735060v8v.LJII(new C1382170lxk(z, 2));
            C1735050v8u c1735050v8uLIZ = c1735060v8v.LIZ();
            Lazy lazy = IMSendMessageLinkUtils.LIZ;
            IMSendMessageLinkUtils.LIZ(this.k, c1735050v8uLIZ, LinkScene.LIGHT_INTERACT);
            IMProxy.get().getInteractionService().LIZJ(c1735050v8uLIZ);
            return;
        }
        this.r.put("onboard_cell_show", String.valueOf(Intrinsics.areEqual(this.z, Boolean.TRUE) ? 1 : 0));
        this.r.put("previous_page", this.c.LJI());
        IExternalConversationService conversationService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getConversationService();
        Context context = this.itemView.getContext();
        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
        c0lkr.LIZIZ = user.getUid();
        c0lkr.LIZJ = user.getSecUid();
        FriendList friendList = this.n;
        if (friendList != null && friendList.usedForRecent) {
            str2 = "friends_list_recent_visit";
        }
        c0lkr.LJI = str2;
        c0lkr.LIZIZ(this.r);
        conversationService.LJIILL(context, c0lkr.LIZ(), null);
    }

    public final void p2(String str) {
        int i;
        if (str == "show") {
            i = CameraPositionSearchWaitTime.DEFAULT;
        } else {
            i = 1;
        }
        Task.delay(i).continueWith(new AContinuationS96S1100000_36(this, str, 1));
    }

    public final void l2(User user) {
        String str;
        String str2;
        String uid;
        if (MateListUtils.LJ()) {
            str = "mutual_list";
        } else {
            str = "friends_list";
        }
        FriendList friendList = this.n;
        int i = 0;
        if (friendList != null && friendList.usedForRecent) {
            str2 = "friends_list_recent_visit";
        } else {
            str2 = str;
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", str2);
        Object objValueOf = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilder.appendParam("to_user_id", uid);
        if (user != null) {
            objValueOf = Integer.valueOf(user.getFollowStatus());
        }
        eventMapBuilder.appendParam("relation_tag", objValueOf);
        eventMapBuilder.appendParam("onboard_cell_show", Intrinsics.areEqual(this.z, Boolean.TRUE) ? 1 : 0);
        eventMapBuilder.appendParam("previous_page", this.c.LJI());
        eventMapBuilder.appendParam("is_online", this.C);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.friends.friendlist.RawFriendListItemViewHolder", "com.ss.android.ugc.aweme.friends.friendlist.RawFriendListItemViewHolder", "goToProfile", "(Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
        m2(user, "click open profile");
        if (user != null) {
            C19453610x1 c19453610x1 = C19453610x1.LIZIZ;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c19453610x1.launchProfileActivity(context, user, str, "", 43);
        }
        C781120Udn value = this.o.b.getValue();
        if (value == null) {
            value = new C781120Udn(i);
        }
        if (value.LIZ && user != null) {
            RawFriendListViewModel rawFriendListViewModel = this.o;
            rawFriendListViewModel.getClass();
            rawFriendListViewModel.bl1(new ALambdaS903S0100000_19(user, 475));
        }
    }

    public final CharSequence h2(TextView textView, CharSequence charSequence) {
        CharSequence text;
        if (textView == null) {
            return "";
        }
        if (textView.getVisibility() == 0 && (text = textView.getText()) != null && !StringsKt__StringsKt.isBlank(text)) {
            if (StringsKt__StringsKt.isBlank(charSequence)) {
                return text;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) charSequence);
            sb.append(',');
            sb.append((Object) text);
            return StringBuilderCache.release(sb);
        }
        return charSequence;
    }

    public final void m2(User user, String str) {
        String uid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(", uid:");
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        sb.append(", hash:");
        sb.append(hashCode());
        RelationLog.i("friend_list_item", StringBuilderCache.release(sb));
    }

    public final void o2(User user, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(", uid:");
        sb.append(user.getUid());
        sb.append(",hash:");
        sb.append(hashCode());
        sb.append(",secUid:");
        sb.append(user.getSecUid());
        RelationLog.i("friend_list_item", StringBuilderCache.release(sb));
    }

    public static String k2(User user, Pair pair) {
        boolean z;
        String strLIZ = C19302110Wq.LIZ(UGFileUtilsKt.getContext(), user, PrivacyPermissionService.LIZIZ.LJJ());
        if (strLIZ.length() <= 0) {
            if (user != null && user.getFollowStatus() == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z && pair != null && pair.getSecond() != null) {
                return (String) pair.getSecond();
            }
            if (user == null) {
                return null;
            }
            if (user.getFollowStatus() == 1) {
                return C817760Vvn.LJFF(R.string.__res_0x7f1133ce);
            }
            return user.getSignature();
        }
        return strLIZ;
    }

    public final void i2(final User user, String str) {
        IImUserActiveService userActiveStatusService;
        if (this.y == null) {
            IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
            ActiveStatusViewHolderHolder activeStatusViewHolderHolderLIZIZ = null;
            Fragment fragment = null;
            activeStatusViewHolderHolderLIZIZ = null;
            if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (userActiveStatusService = iIMServiceCreateIIMServicebyMonsterPlugin.getUserActiveStatusService()) != null) {
                ImageView imageView = (ImageView) this.x.getValue();
                UserActiveFetchScene userActiveFetchScene = UserActiveFetchScene.FOLLOWING_LIST_PULL;
                LifecycleOwner lifecycleOwner = this.a;
                if (lifecycleOwner instanceof Fragment) {
                    fragment = (Fragment) lifecycleOwner;
                }
                activeStatusViewHolderHolderLIZIZ = userActiveStatusService.LIZIZ(imageView, userActiveFetchScene, fragment);
            }
            this.y = activeStatusViewHolderHolderLIZIZ;
        }
        if (this.y == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bindUserActiveStatus failed, scene:");
            sb.append(str);
            o2(user, StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("bindUserActiveStatus, scene:");
            sb2.append(str);
            o2(user, StringBuilderCache.release(sb2));
        }
        InterfaceC1082820eAv interfaceC1082820eAv = this.y;
        if (interfaceC1082820eAv != null) {
            interfaceC1082820eAv.LIZIZ(user.getSecUid(), 0, new InterfaceC781030Ude() { // from class: X.0yF7
                /* JADX WARN: Removed duplicated region for block: B:29:0x0118  */
                @Override // X.InterfaceC781030Ude
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(kotlin.Pair<java.lang.Boolean, java.lang.String> r12) {
                    /*
                        Method dump skipped, instructions count: 586
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1854220yF7.LIZ(kotlin.Pair):void");
                }
            });
        }
    }

    public final void r2(String str, C845903Cc c845903Cc) {
        User user;
        if (c845903Cc == null || (user = this.p) == null || !Intrinsics.areEqual(user.getUid(), c845903Cc.LIZ)) {
            return;
        }
        if (Intrinsics.areEqual(str, "not_see_daily")) {
            C192188100p.LIZIZ(user, 2, c845903Cc.LIZIZ);
        } else if (!Intrinsics.areEqual(str, "not_show_daily")) {
            return;
        } else {
            C192188100p.LIZIZ(user, 1, c845903Cc.LIZIZ);
        }
        this.o.getClass();
        this.s.wl1(user);
        if (!Intrinsics.areEqual(this.f.getText(), k2(user, this.A))) {
            q2();
        }
        i2(user, "onNotSeeDailyStatusChanged");
    }

    public final void s2(User user, String str) {
        User user2;
        if (user == null || (user2 = this.p) == null || !Intrinsics.areEqual(user2.getUid(), user.getUid())) {
            return;
        }
        if (Intrinsics.areEqual(str, "user_not_see")) {
            user2.userNotSee = user.userNotSee;
        } else if (!Intrinsics.areEqual(str, "user_not_show")) {
            return;
        } else {
            user2.userNotShow = user.userNotShow;
        }
        this.o.getClass();
        this.s.wl1(user2);
        if (!Intrinsics.areEqual(this.f.getText(), k2(user2, this.A))) {
            q2();
        }
        i2(user2, "onNotSeeStatusChanged");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RawFriendListItemViewHolder(LifecycleOwner owner, ViewGroup parent, InterfaceC194781112i scene, C19425210sR holderParam, Bundle extras) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d131d, parent, false));
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(holderParam, "holderParam");
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.a = owner;
        this.b = parent;
        this.c = scene;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.iv_avatar);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
        }
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.dfx);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2___res_0x7f0abe12);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nae);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.g = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nh7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.h = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.cnv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.i = dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vza);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.j = imageView2;
        this.k = dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.n3t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        ImageView imageView3 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        this.l = imageView3;
        Intrinsics.checkNotNull(owner, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        Fragment fragment = (Fragment) owner;
        RawFriendListViewModel rawFriendListViewModel = (RawFriendListViewModel) ViewModelProviders.of(fragment).get(RawFriendListViewModel.class);
        this.o = rawFriendListViewModel;
        this.r = new LinkedHashMap();
        Intrinsics.checkNotNull(owner, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel = (RawFamiliarFriendsViewModel) ViewModelProviders.of(fragment).get(RawFamiliarFriendsViewModel.class);
        this.s = rawFamiliarFriendsViewModel;
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        Intrinsics.checkNotNull(owner, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        this.f10257t = c19512111Fk.getProfileMoreItemViewModel(fragment);
        ImageView imageView4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4l4_res_0x7f0ac68f);
        if (imageView4 != null) {
            imageView4.setVisibility(8);
        }
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.x = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 340));
        this.z = Boolean.FALSE;
        this.D = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 343));
        C1362860lSb.LIZJ(imageView);
        this.itemView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.0Wce
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setClassName(Button.class.getName());
            }
        });
        NextLiveData<RawFriendListPayload> nextLiveData = rawFriendListViewModel.a;
        Intrinsics.checkNotNull(owner, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        nextLiveData.observe(fragment.getViewLifecycleOwner(), new C055B(new ALambdaS922S0100000_38(this, 465)));
        imageView2.setVisibility(8);
        imageView3.setVisibility(0);
        j2();
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJIZ(C08CP.LIZ(new ALambdaS922S0100000_38(this, 466)), new AObjectS175S0100000_38(this, 84));
        iUserService.LJ(C08CP.LIZ(new ALambdaS922S0100000_38(this, 467)), new AObjectS175S0100000_38(this, 85));
        iUserService.LJJIL(C08CP.LIZ(new ALambdaS922S0100000_38(this, 468)), new AObjectS175S0100000_38(this, 86));
        iUserService.LJIIJ(C08CP.LIZ(new ALambdaS922S0100000_38(this, 469)), new AObjectS175S0100000_38(this, 87));
        rawFamiliarFriendsViewModel.u.observe(fragment.getViewLifecycleOwner(), new C055B(new ALambdaS892S0100000_8(this, 151)));
        rawFamiliarFriendsViewModel.C.observe(fragment.getViewLifecycleOwner(), new C055B(new ALambdaS922S0100000_38(this, 464)));
        imageView3.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.TextPrimary));
        if (holderParam.LIZ && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.right)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        this.E = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 342));
        this.F = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 339));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tv_name);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10.setVisibility(8);
        }
        this.G = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 341));
    }
}
