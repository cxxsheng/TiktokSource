package com.ss.android.ugc.aweme.profile.model;

import X.C0UT5;
import X.C1919730zwm;
import X.C192188100p;
import X.C19290610Sf;
import X.C19348710g6;
import X.InterfaceC19299710Vs;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class ProfileMoreItemViewModel extends ViewModel implements InterfaceC19299710Vs {
    public static final Companion Companion = new Companion();
    public Aweme aweme;
    public String awemeId;
    public List<? extends Aweme> awemeList;
    public JSONObject commercializeParams;
    public String conversationId;
    public String enterFrom;
    public String enterMethod;
    public String from;
    public Integer fromPreFromProfile;
    public boolean isFromRecLargeCard;
    public String isFromShareCard;
    public Boolean isRemoveFriendsActively;
    public String liveInfo;
    public JSONObject openPageParams;
    public C19290610Sf pandaFragmentData;
    public String previousPage;
    public String profileFrom;
    public String requestId;
    public Boolean taIsFriendSwitchStatus;
    public User user;
    public C19348710g6 userProfileData;
    public final Lazy isGuide$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(823));
    public final Lazy updateReminderEnterMethod$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(830));
    public final Lazy userObserver$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(833));
    public final Lazy isBlock$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(818));
    public final Lazy userNotShow$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(832));
    public final Lazy newFriendType$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(560));
    public final Lazy isSubscribeProductCard$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(825));
    public final Lazy isLifeSubscribeGoodsProductCard$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(824));
    public final Lazy followStatus$delegate = LazyKt__LazyJVMKt.lazy((ProfileMoreItemViewModel$followStatus$2) new Function0<MutableLiveData<Integer>>() { // from class: com.ss.android.ugc.aweme.profile.model.ProfileMoreItemViewModel$followStatus$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ MutableLiveData<Integer> invoke() {
            MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
            mutableLiveData.setValue(0);
            return mutableLiveData;
        }
    });
    public final Lazy isTopFollower$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(826));
    public final Lazy userNotSee$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(831));
    public final Lazy notShowDaily$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(828));
    public final Lazy notSeeDaily$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(827));
    public final Lazy isCloseFriend$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(822));
    public final Lazy closeFriendType$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(817));
    public final Lazy isCancelFollowClick$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(819));
    public final Lazy isCancelFollowRequestClick$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(820));
    public final Lazy isCancelMatesClick$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(821));
    public final Lazy toRemoveFans$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(829));

    @Override // X.InterfaceC19299710Vs
    public final Boolean PR0() {
        return this.isRemoveFriendsActively;
    }

    public final List<Aweme> Yk1() {
        return this.awemeList;
    }

    public final JSONObject al1() {
        return this.commercializeParams;
    }

    public final String bl1() {
        return this.conversationId;
    }

    public final String dl1() {
        return this.from;
    }

    public final Integer el1() {
        return this.fromPreFromProfile;
    }

    public final String fl1() {
        return this.liveInfo;
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    @Override // X.InterfaceC19299710Vs
    public final String getEnterFrom() {
        return this.enterFrom;
    }

    @Override // X.InterfaceC19299710Vs
    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    @Override // X.InterfaceC19299710Vs
    public final User getUser() {
        return this.user;
    }

    public final JSONObject jl1() {
        return this.openPageParams;
    }

    public final C19290610Sf kl1() {
        return this.pandaFragmentData;
    }

    public final Boolean ll1() {
        return this.taIsFriendSwitchStatus;
    }

    public final C19348710g6 rl1() {
        return this.userProfileData;
    }

    public final boolean wl1() {
        return this.isFromRecLargeCard;
    }

    @Override // X.InterfaceC19299710Vs
    public final MutableLiveData E40() {
        return gl1();
    }

    @Override // X.InterfaceC19299710Vs
    public final MutableLiveData GC() {
        return ol1();
    }

    @Override // X.InterfaceC19299710Vs
    public final MutableLiveData KL() {
        return pl1();
    }

    @Override // X.InterfaceC19299710Vs
    public final MutableLiveData Kl0() {
        return ml1();
    }

    @Override // X.InterfaceC19299710Vs
    public final MutableLiveData PF0() {
        return Zk1();
    }

    @Override // X.InterfaceC19299710Vs
    public final MutableLiveData T30() {
        return hl1();
    }

    @Override // X.InterfaceC19299710Vs
    public final MutableLiveData Yu() {
        return il1();
    }

    @Override // X.InterfaceC19299710Vs
    public final MutableLiveData fT0() {
        return tl1();
    }

    @Override // X.InterfaceC19299710Vs
    public final MutableLiveData lR() {
        return ql1();
    }

    @Override // X.InterfaceC19299710Vs
    public final MutableLiveData qt() {
        return vl1();
    }

    @Override // X.InterfaceC19299710Vs
    public final void resetData() {
        this.taIsFriendSwitchStatus = null;
        this.isRemoveFriendsActively = null;
    }

    public final MutableLiveData<Boolean> Al1() {
        return (MutableLiveData) this.isTopFollower$delegate.getValue();
    }

    public final MutableLiveData<Integer> Zk1() {
        return (MutableLiveData) this.closeFriendType$delegate.getValue();
    }

    public final MutableLiveData<Integer> cl1() {
        return (MutableLiveData) this.followStatus$delegate.getValue();
    }

    public final MutableLiveData<C0UT5> gl1() {
        return (MutableLiveData) this.newFriendType$delegate.getValue();
    }

    public final MutableLiveData<Integer> hl1() {
        return (MutableLiveData) this.notSeeDaily$delegate.getValue();
    }

    public final MutableLiveData<Integer> il1() {
        return (MutableLiveData) this.notShowDaily$delegate.getValue();
    }

    public final MutableLiveData<String> ml1() {
        return (MutableLiveData) this.toRemoveFans$delegate.getValue();
    }

    public final MutableLiveData<String> nl1() {
        return (MutableLiveData) this.updateReminderEnterMethod$delegate.getValue();
    }

    public final MutableLiveData<Integer> ol1() {
        return (MutableLiveData) this.userNotSee$delegate.getValue();
    }

    public final MutableLiveData<Integer> pl1() {
        return (MutableLiveData) this.userNotShow$delegate.getValue();
    }

    public final MutableLiveData<User> ql1() {
        return (MutableLiveData) this.userObserver$delegate.getValue();
    }

    public final MutableLiveData<Boolean> sl1() {
        return (MutableLiveData) this.isBlock$delegate.getValue();
    }

    public final MutableLiveData<Boolean> tl1() {
        return (MutableLiveData) this.isCancelFollowClick$delegate.getValue();
    }

    public final MutableLiveData<Boolean> ul1() {
        return (MutableLiveData) this.isCancelFollowRequestClick$delegate.getValue();
    }

    public final MutableLiveData<Boolean> vl1() {
        return (MutableLiveData) this.isCloseFriend$delegate.getValue();
    }

    public final MutableLiveData<Boolean> xl1() {
        return (MutableLiveData) this.isGuide$delegate.getValue();
    }

    public final MutableLiveData<Boolean> yl1() {
        return (MutableLiveData) this.isLifeSubscribeGoodsProductCard$delegate.getValue();
    }

    public final MutableLiveData<Boolean> zl1() {
        return (MutableLiveData) this.isSubscribeProductCard$delegate.getValue();
    }

    public final boolean Bl1() {
        Boolean value = Al1().getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    public final void Cl1(String str) {
        this.awemeId = str;
    }

    public final void Dl1(List<? extends Aweme> list) {
        this.awemeList = list;
    }

    public final void El1(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void Gl1(JSONObject jSONObject) {
        this.commercializeParams = jSONObject;
    }

    public final void Hl1(String str) {
        this.conversationId = str;
    }

    public final void Jl1(String str) {
        this.from = str;
    }

    public final void Kl1(Integer num) {
        this.fromPreFromProfile = num;
    }

    public final void Ll1(boolean z) {
        this.isFromRecLargeCard = z;
    }

    public final void Ml1(String str) {
        this.isFromShareCard = str;
    }

    public final void Ol1(String str) {
        this.liveInfo = str;
    }

    public final void Rl1(JSONObject jSONObject) {
        this.openPageParams = jSONObject;
    }

    public final void Sl1(C19290610Sf c19290610Sf) {
        this.pandaFragmentData = c19290610Sf;
    }

    public final void Tl1(String str) {
        this.profileFrom = str;
    }

    public final void Ul1(Boolean bool) {
        this.isRemoveFriendsActively = bool;
    }

    @Override // X.InterfaceC19299710Vs
    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    @Override // X.InterfaceC19299710Vs
    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    @Override // X.InterfaceC19299710Vs
    public final void setPreviousPage(String str) {
        this.previousPage = str;
    }

    public final void setRequestId(String str) {
        this.requestId = str;
    }

    public final void Yl1(C19348710g6 userProfileData) {
        Intrinsics.checkNotNullParameter(userProfileData, "userProfileData");
        this.userProfileData = userProfileData;
    }

    public final void Nl1(boolean z) {
        tl1().setValue(Boolean.valueOf(z));
    }

    public final void Vl1(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        nl1().setValue(enterMethod);
    }

    /* loaded from: classes14.dex */
    public static final class Companion {
        public static ProfileMoreItemViewModel LIZ(Fragment fragment) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            return (ProfileMoreItemViewModel) ViewModelProviders.of(fragment).get(ProfileMoreItemViewModel.class);
        }

        public static ProfileMoreItemViewModel LIZIZ(FragmentActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return (ProfileMoreItemViewModel) ViewModelProviders.of(activity).get(ProfileMoreItemViewModel.class);
        }
    }

    public final void Fl1(boolean z) {
        sl1().setValue(Boolean.valueOf(z));
        User user = this.user;
        if (user != null) {
            user.setBlock(z);
        }
    }

    public final void Il1(int i) {
        cl1().setValue(0);
        User user = this.user;
        if (user != null) {
            user.setFollowStatus(0);
        }
    }

    public final void Pl1(int i) {
        hl1().setValue(Integer.valueOf(i));
        User user = this.user;
        if (user != null) {
            C192188100p.LIZIZ(user, 2, i);
        }
    }

    public final void Ql1(int i) {
        il1().setValue(Integer.valueOf(i));
        User user = this.user;
        if (user != null) {
            C192188100p.LIZIZ(user, 1, i);
        }
    }

    public final void Wl1(int i) {
        ol1().setValue(Integer.valueOf(i));
        User user = this.user;
        if (user != null) {
            user.userNotSee = i;
        }
    }

    public final void Xl1(int i) {
        pl1().setValue(Integer.valueOf(i));
        User user = this.user;
        if (user != null) {
            user.userNotShow = i;
        }
    }

    @Override // X.InterfaceC19299710Vs
    public final void setUser(User user) {
        if (user == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setUser, ");
        sb.append(C1919730zwm.LIZ(user));
        RelationLog.i("profile_more_action", StringBuilderCache.release(sb));
        this.user = user;
        ql1().setValue(user);
        sl1().setValue(Boolean.valueOf(user.isBlock));
        cl1().setValue(Integer.valueOf(user.followStatus));
        pl1().setValue(Integer.valueOf(user.userNotShow));
        ol1().setValue(Integer.valueOf(user.userNotSee));
        il1().setValue(Integer.valueOf(C192188100p.LIZ(1, user)));
        hl1().setValue(Integer.valueOf(C192188100p.LIZ(2, user)));
        gl1().setValue(new C0UT5(user.newFriendType, false));
        Al1().setValue(Boolean.valueOf(user.isTop));
        vl1().setValue(Boolean.valueOf(C1919730zwm.LIZIZ(user)));
        Zk1().setValue(Integer.valueOf(user.getCloseFriendType()));
    }

    @Override // X.InterfaceC19299710Vs
    public final void Te1(int i, boolean z) {
        gl1().setValue(new C0UT5(i, z));
        User user = this.user;
        if (user != null) {
            user.newFriendType = i;
        }
        boolean z2 = true;
        if (i != 1) {
            z2 = false;
        }
        this.taIsFriendSwitchStatus = Boolean.valueOf(z2);
    }
}
