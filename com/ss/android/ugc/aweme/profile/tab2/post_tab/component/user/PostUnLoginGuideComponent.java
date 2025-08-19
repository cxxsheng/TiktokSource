package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.user;

import X.C039G;
import X.C0O4K;
import X.C10TZ;
import X.C19288310Ri;
import X.C19291410Sn;
import X.C1DZD;
import X.C2263001Db5;
import X.C565660M0j;
import X.InterfaceC19288210Rh;
import X.InterfaceC19307810Yv;
import X.InterfaceC2262901Dav;
import X.InterfaceC2263271DbW;
import X.InterfaceC2263281DbX;
import android.os.Bundle;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.experiment.ProfileUnloginGuideSettings;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.ProfileUnLoginPostGuide;
import com.ss.android.ugc.aweme.profile.PostSerialType;
import com.ss.android.ugc.aweme.profile.experiment.UnLoginGuideRefreshUserSettings;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PostUnLoginGuideComponent extends AbsTabComponent implements InterfaceC2263271DbW {
    public static final /* synthetic */ Collection i;
    public boolean f;
    public boolean g;
    public final String e = "PostUnLoginGuideComponent";
    public final C2263001Db5 h = new IAccountUserService.IAccountUserChangeListener() { // from class: X.1Db5
        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final String getListenerTag() {
            return "PostUnLoginGuideComponent";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserInfoUpdate(User user, User newUser) {
            Intrinsics.checkNotNullParameter(newUser, "newUser");
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogout(User user) {
            Intrinsics.checkNotNullParameter(user, "user");
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserSwitched(User oldUser, User newUser) {
            Intrinsics.checkNotNullParameter(oldUser, "oldUser");
            Intrinsics.checkNotNullParameter(newUser, "newUser");
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogin(User user) {
            this.a.g = true;
        }
    };

    static {
        ArrayList arrayList = new ArrayList(2);
        i = arrayList;
        arrayList.add(new C0O4K(101, 0, TabPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, TabPageState.ON_DESTROY, false, "onDestroy"));
    }

    @Override // X.InterfaceC565670M0k
    public final void eC() {
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return i;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "PostUnLoginGuideComponent";
    }

    public final C1DZD LJIIIZ() {
        InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
        if (interfaceC19307810Yv != null) {
            return interfaceC19307810Yv.py();
        }
        return null;
    }

    public final void LJIIJ() {
        PostAwemeAdapter awemeAdapter;
        int iLLLZL;
        if (this.f) {
            C1DZD c1dzdLJIIIZ = LJIIIZ();
            if (c1dzdLJIIIZ != null && (awemeAdapter = c1dzdLJIIIZ.getAwemeAdapter()) != null) {
                boolean zLLZLL = awemeAdapter.LLZLL();
                awemeAdapter.V2 = false;
                awemeAdapter.T2 = null;
                awemeAdapter.y2 = true;
                if (zLLZLL && (iLLLZL = awemeAdapter.LLLZL()) >= 0) {
                    int i2 = 0;
                    while (true) {
                        if (awemeAdapter.getItemViewType(i2) == 24) {
                            if (i2 != -1) {
                                awemeAdapter.notifyItemRemoved(i2);
                            }
                        } else if (i2 == iLLLZL) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
            this.f = false;
        }
    }

    @Override // X.InterfaceC2263271DbW
    public final boolean Bk() {
        AbsPostAwemeModel absPostAwemeModelOT;
        ProfileUnLoginPostGuide profileUnLoginPostGuideLJJII;
        if (((Number) ProfileUnloginGuideSettings.LIZ.getValue()).intValue() == 1) {
            C1DZD c1dzdLJIIIZ = LJIIIZ();
            if ((c1dzdLJIIIZ == null || !Intrinsics.areEqual(c1dzdLJIIIZ.isMyProfile(), Boolean.TRUE)) && !AccountProxyService.userService().isLogin()) {
                C1DZD c1dzdLJIIIZ2 = LJIIIZ();
                if (c1dzdLJIIIZ2 != null && (absPostAwemeModelOT = c1dzdLJIIIZ2.oT()) != null && (profileUnLoginPostGuideLJJII = absPostAwemeModelOT.LJJII()) != null && profileUnLoginPostGuideLJJII.getGuideLoginTipExist()) {
                    PandaLog.LIZLLL(this.e, "canShowPostUnLoginGuide: true");
                    return true;
                }
                PandaLog.LIZLLL(this.e, "unLoginGuide.guideLoginTipExist is false");
                return false;
            }
            PandaLog.LIZLLL(this.e, "isMyProfile or isLogin");
            return false;
        }
        PandaLog.LIZLLL(this.e, "settings disable");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    @Override // X.InterfaceC2263271DbW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a80() {
        /*
            r9 = this;
            boolean r0 = r9.Bk()
            if (r0 != 0) goto La
            r9.LJIIJ()
            return
        La:
            X.1DZD r0 = r9.LJIIIZ()
            r1 = 0
            if (r0 == 0) goto L1b
            com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel r0 = r0.oT()
            if (r0 == 0) goto L1b
            com.ss.android.ugc.aweme.feed.model.ProfileUnLoginPostGuide r1 = r0.LJJII()
        L1b:
            X.1DZD r0 = r9.LJIIIZ()
            if (r0 == 0) goto L57
            com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter r8 = r0.getAwemeAdapter()
            if (r8 == 0) goto L57
            if (r1 == 0) goto L57
            int r0 = r1.getGuideLoginStyle()
            r7 = 1
            if (r0 != r7) goto L55
            r8.V2 = r7
            r8.T2 = r1
            r8.y2 = r7
            int r6 = r1.getGuideLoginStyle()
            int r5 = r8.LLLZL()
            r4 = -1
            r3 = 0
            r2 = -1
            if (r5 < 0) goto L58
            r1 = 0
        L44:
            int r0 = r8.getItemViewType(r1)
            if (r0 != r6) goto L4b
            r2 = r1
        L4b:
            if (r1 == r5) goto L50
            int r1 = r1 + 1
            goto L44
        L50:
            if (r2 == r4) goto L58
            r8.notifyItemChanged(r2)
        L55:
            r9.f = r7
        L57:
            return
        L58:
            boolean r0 = r8.LLZ()
            if (r0 == 0) goto L62
            r8.notifyItemInserted(r7)
            goto L55
        L62:
            r8.notifyItemInserted(r3)
            goto L55
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.post_tab.component.user.PostUnLoginGuideComponent.a80():void");
    }

    @Override // X.InterfaceC2263271DbW
    public final void X1() {
        PostAwemeAdapter awemeAdapter;
        InterfaceC19288210Rh interfaceC19288210RhIZ0;
        List mutableList;
        User user;
        int iLJJJ;
        Collection collection;
        AbsPostAwemeModel absPostAwemeModelOT;
        FeedItemList data;
        C1DZD c1dzdLJIIIZ;
        InterfaceC2262901Dav interfaceC2262901DavYb;
        C1DZD c1dzdLJIIIZ2 = LJIIIZ();
        if (c1dzdLJIIIZ2 != null && (absPostAwemeModelOT = c1dzdLJIIIZ2.oT()) != null && (data = absPostAwemeModelOT.getData()) != null && data.getPostSerial() == PostSerialType.STAGGER_LAYOUT.getServerCode() && (c1dzdLJIIIZ = LJIIIZ()) != null && (interfaceC2262901DavYb = c1dzdLJIIIZ.yb()) != null) {
            interfaceC2262901DavYb.LIZJ(absPostAwemeModelOT);
        }
        a80();
        C1DZD c1dzdLJIIIZ3 = LJIIIZ();
        User user2 = null;
        if (c1dzdLJIIIZ3 != null) {
            awemeAdapter = c1dzdLJIIIZ3.getAwemeAdapter();
        } else {
            awemeAdapter = null;
        }
        C1DZD c1dzdLJIIIZ4 = LJIIIZ();
        if (c1dzdLJIIIZ4 != null && (interfaceC19288210RhIZ0 = c1dzdLJIIIZ4.iZ0()) != null) {
            if (awemeAdapter != null && (collection = awemeAdapter.mItems) != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList(collection);
            } else {
                mutableList = null;
            }
            C1DZD c1dzdLJIIIZ5 = LJIIIZ();
            if (c1dzdLJIIIZ5 != null) {
                user = c1dzdLJIIIZ5.getUser();
            } else {
                user = null;
            }
            interfaceC19288210RhIZ0.LIZ(user, mutableList);
            C1DZD c1dzdLJIIIZ6 = LJIIIZ();
            if (c1dzdLJIIIZ6 != null) {
                user2 = c1dzdLJIIIZ6.getUser();
            }
            interfaceC19288210RhIZ0.LJFF(user2);
            C1DZD c1dzdLJIIIZ7 = LJIIIZ();
            if (c1dzdLJIIIZ7 != null) {
                iLJJJ = c1dzdLJIIIZ7.LJJJ();
            } else {
                iLJJJ = 0;
            }
            interfaceC19288210RhIZ0.LJ(iLJJJ, 0, false);
        }
    }

    @Override // X.InterfaceC2263271DbW
    public final void s41() {
        C565660M0j c565660M0jLJ;
        InterfaceC2263281DbX interfaceC2263281DbX;
        PostAwemeAdapter awemeAdapter;
        PostAwemeAdapter awemeAdapter2;
        int iLJJJ;
        if (this.f && this.g) {
            C19291410Sn c19291410SnLIZLLL = C19288310Ri.LIZLLL(this.b);
            if (c19291410SnLIZLLL != null) {
                C1DZD c1dzdLJIIIZ = LJIIIZ();
                if (c1dzdLJIIIZ != null) {
                    iLJJJ = c1dzdLJIIIZ.LJJJ();
                } else {
                    iLJJJ = 0;
                }
                C10TZ c10tz = c19291410SnLIZLLL.a;
                c10tz.getClass();
                PandaProfileUserPager pandaProfileUserPager = (PandaProfileUserPager) c10tz.LIZLLL(PandaProfileUserPager.class);
                if (pandaProfileUserPager != null) {
                    pandaProfileUserPager.LJLLLLLL(iLJJJ);
                }
            }
            C1DZD c1dzdLJIIIZ2 = LJIIIZ();
            if (c1dzdLJIIIZ2 != null && (awemeAdapter2 = c1dzdLJIIIZ2.getAwemeAdapter()) != null) {
                awemeAdapter2.h(0);
            }
            C1DZD c1dzdLJIIIZ3 = LJIIIZ();
            if (c1dzdLJIIIZ3 != null && (awemeAdapter = c1dzdLJIIIZ3.getAwemeAdapter()) != null) {
                awemeAdapter.i(false);
            }
            LJIIJ();
            if (((Number) UnLoginGuideRefreshUserSettings.LIZ.getValue()).intValue() == 1 && (c565660M0jLJ = LJ()) != null && (interfaceC2263281DbX = (InterfaceC2263281DbX) c565660M0jLJ.LIZIZ(InterfaceC2263281DbX.class)) != null) {
                interfaceC2263281DbX.u00();
            }
            InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
            if (interfaceC19307810Yv != null) {
                interfaceC19307810Yv.tryRefreshList();
            }
            this.f = false;
            this.g = false;
        }
    }

    @Override // X.InterfaceC2263271DbW
    public final void Q90(boolean z) {
        C1DZD c1dzdLJIIIZ;
        PostAwemeAdapter awemeAdapter;
        if (this.f && z && (c1dzdLJIIIZ = LJIIIZ()) != null && (awemeAdapter = c1dzdLJIIIZ.getAwemeAdapter()) != null) {
            awemeAdapter.V2 = false;
            awemeAdapter.y2 = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i2, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        if (i2 == 101) {
            AccountProxyService.userService().addUserChangeListener(this.h);
        } else if (i2 == 102) {
            AccountProxyService.userService().removeUserChangeListener(this.h);
        }
    }
}
