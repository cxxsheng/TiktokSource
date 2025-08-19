package com.ss.android.ugc.aweme.profile.panda;

import X.AbstractC19287710Rc;
import X.AbstractC21647719h2;
import X.C08RA;
import X.C1062803yx;
import X.C10M3;
import X.C10O3;
import X.C10OK;
import X.C10RI;
import X.C10S1;
import X.C10S2;
import X.C10S4;
import X.C10S5;
import X.C10SC;
import X.C10SN;
import X.C10T0;
import X.C10T1;
import X.C10T5;
import X.C10TV;
import X.C10TZ;
import X.C10UV;
import X.C10W6;
import X.C112J;
import X.C112K;
import X.C1323980kRt;
import X.C14F5;
import X.C192374107t;
import X.C19290510Se;
import X.C19292310Sw;
import X.C19295410Ub;
import X.C19297110Us;
import X.C19305310Xw;
import X.C19348710g6;
import X.C19471010zp;
import X.C2263821DcP;
import X.C2387021IPp;
import X.C2387041IPr;
import X.C565630M0g;
import X.C565660M0j;
import X.C895903Vi;
import X.C931260aET;
import X.InterfaceC1214170ham;
import X.InterfaceC1323950kRq;
import X.InterfaceC1324000kRv;
import X.InterfaceC19280110Oe;
import X.InterfaceC19289810Rx;
import X.InterfaceC2262951Db0;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.nestscroll.NestedScrollOperationPanel;
import com.ss.android.ugc.aweme.common.widget.nestscroll.view.ChildNestScrollLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.metrics.TabStayTimeEvent;
import com.ss.android.ugc.aweme.profile.experiment.ProfileFunctionAreaRefactorExperiment;
import com.ss.android.ugc.aweme.profile.experiment.ProfileNestedScrollOptExp;
import com.ss.android.ugc.aweme.profile.guide.OtherProfilePopViewTrigger;
import com.ss.android.ugc.aweme.profile.model.ProfileTabInfoStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager;
import com.ss.android.ugc.aweme.profile.panda.PandaTabLayout;
import com.ss.android.ugc.aweme.profile.panda.titlebar.PandaMoles;
import com.ss.android.ugc.aweme.profile.panda.titlebar.PandaUserMoles;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.tab.ProfileTabManager;
import com.ss.android.ugc.aweme.profile.ui.EnterpriseTabFragment;
import com.ss.android.ugc.aweme.profile.ui.UserProfileActivity;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener;
import com.ss.android.ugc.aweme.services.IMainService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class PandaProfileUserPager extends C10TV implements ViewPager.OnPageChangeListener, InterfaceC1214170ham, DmtTabLayout.OnTabSelectedListener, ByteXGenericLifecycleObserver {
    public boolean B;
    public int E;
    public C1062803yx g;
    public boolean h;
    public C931260aET i;
    public Aweme j;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11817m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11818t;
    public boolean u;
    public int w;
    public final String d = "PandaProfileUserPager";
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 562));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 561));
    public final IMainService k = MainServiceImpl.createIMainServicebyMonsterPlugin(false);
    public long l = -1;
    public boolean q = true;
    public int v = -1;
    public final int x = 1;
    public final int y = 2;
    public final int z = 4;
    public final int A = 7;
    public final Lazy C = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(787));
    public final C10T5 D = new C10O3() { // from class: X.10T5
        @Override // X.C10O3, X.InterfaceC19288210Rh
        public final boolean LIZIZ() {
            C10TZ c10tzLJJIZ = this.LIZ.LJJIZ();
            if (c10tzLJJIZ != null) {
                return c10tzLJJIZ.LJJI();
            }
            return false;
        }

        @Override // X.C10O3, X.InterfaceC19288210Rh
        public final void LJI(int i) {
            final PandaProfileUserPager pandaProfileUserPager;
            C1062803yx c1062803yx;
            if (i == 0) {
                this.LIZ.p = true;
                if (ProfileNestedScrollOptExp.LIZ() && (c1062803yx = (pandaProfileUserPager = this.LIZ).g) != null) {
                    TimonTransmit.android_view_View_post(c1062803yx, new Runnable() { // from class: X.10T7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            pandaProfileUserPager.oc1();
                        }
                    });
                }
            }
        }

        @Override // X.C10O3, X.InterfaceC19288210Rh
        public final void LJFF(User user) {
            C10ZV c10zv;
            C2168908Uy c2168908Uy;
            if (user == null) {
                return;
            }
            user.setAwemeCount(0);
            if (ProfileFunctionAreaRefactorExperiment.LIZ()) {
                C10ZG c10zg = (C10ZG) this.LIZ.LJJIJ(C10ZG.class);
                if (c10zg != null && c10zg.LJLJI()) {
                    FrameLayout frameLayout = c10zg.h;
                    Lazy lazy = PandaViewUtils.LIZ;
                    ViewUtils.LJ(frameLayout);
                }
            } else {
                C10ZO c10zo = (C10ZO) this.LIZ.LJJIJ(C10ZO.class);
                if (c10zo != null && !ProfileFunctionAreaRefactorExperiment.LIZ() && (c10zv = c10zo.e) != null && c10zv.LJJIJIIJI()) {
                    FrameLayout frameLayout2 = c10zv.y;
                    Lazy lazy2 = PandaViewUtils.LIZ;
                    ViewUtils.LJ(frameLayout2);
                }
            }
            PandaProfileUserPager pandaProfileUserPager = this.LIZ;
            pandaProfileUserPager.getClass();
            PandaTabLayout pandaTabLayout = (PandaTabLayout) pandaProfileUserPager.LJJIJ(PandaTabLayout.class);
            if (pandaTabLayout != null) {
                pandaTabLayout.LLFZ();
            }
            C10T9 c10t9 = (C10T9) this.LIZ.LJJIJ(C10T9.class);
            if (c10t9 != null && (c2168908Uy = c10t9.d) != null) {
                c2168908Uy.setVisibility(8);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0059  */
        @Override // X.C10O3, X.InterfaceC19288210Rh
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZ(com.ss.android.ugc.aweme.profile.model.User r6, java.util.List r7) {
            /*
                r5 = this;
                r4 = 0
                if (r7 == 0) goto Lb4
                boolean r0 = r7.isEmpty()
                if (r0 != 0) goto Lb4
                if (r6 != 0) goto Lc
                return
            Lc:
                int r1 = r7.size()
                int r0 = r6.getAwemeCountCorrectionThreshold()
                if (r1 >= r0) goto L7d
                java.util.Iterator r2 = r7.iterator()
                r3 = 0
            L1b:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L5b
                java.lang.Object r1 = r2.next()
                com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
                boolean r0 = r1.isStory()
                if (r0 == 0) goto L39
                com.ss.android.ugc.aweme.feed.model.StoryGroupStruct r0 = r1.getStoryGroup()
                if (r0 == 0) goto L59
                int r0 = r0.getTotal()
            L37:
                int r3 = r3 + r0
                goto L1b
            L39:
                X.1FjH r0 = X.C2319041FjH.LIZIZ
                boolean r0 = r0.LJIIJ()
                if (r0 == 0) goto L59
                boolean r0 = X.C21629519e6.LJIJI(r1)
                if (r0 == 0) goto L59
                com.ss.android.ugc.aweme.feed.model.StoryGroupStruct r0 = r1.getStoryGroup()
                if (r0 == 0) goto L52
                int r0 = r0.getTotal()
                goto L37
            L52:
                com.ss.ugc.aweme.CFGroupStruct r0 = r1.cfGroup
                if (r0 == 0) goto L59
                int r0 = r0.total
                goto L37
            L59:
                r0 = 1
                goto L37
            L5b:
                X.10RI r0 = X.C10RI.LIZ
                int r2 = r6.getAwemeCount()
                r0.getClass()
                java.lang.String r1 = "output"
                java.lang.String r0 = "finish_load_more"
                X.C10RI.LJJIIZ(r1, r0, r2, r3, r4)
                r6.setAwemeCount(r3)
                com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager r1 = r5.LIZ
                java.lang.Class<com.ss.android.ugc.aweme.profile.panda.PandaTabLayout> r0 = com.ss.android.ugc.aweme.profile.panda.PandaTabLayout.class
                X.10TV r0 = r1.LJJIJ(r0)
                com.ss.android.ugc.aweme.profile.panda.PandaTabLayout r0 = (com.ss.android.ugc.aweme.profile.panda.PandaTabLayout) r0
                if (r0 == 0) goto L7d
                r0.LJJZ(r3)
            L7d:
                int r1 = r7.size()
                int r0 = r6.getTotalFavoritedCorrectionThreshold()
                if (r1 >= r0) goto Lb3
                java.util.Iterator r4 = r7.iterator()
                r2 = 0
            L8d:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto La8
                java.lang.Object r0 = r4.next()
                com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
                com.ss.android.ugc.aweme.feed.model.AwemeStatistics r0 = r0.getStatistics()
                if (r0 == 0) goto La5
                long r0 = r0.getDiggCount()
            La3:
                long r2 = r2 + r0
                goto L8d
            La5:
                r0 = 0
                goto La3
            La8:
                com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager r0 = r5.LIZ
                X.10TZ r0 = r0.LJJIZ()
                if (r0 == 0) goto Lb3
                r0.LJJIJIL(r2)
            Lb3:
                return
            Lb4:
                int r0 = X.C011D.LIZ
                com.bytedance.ies.abmock.SettingsManager r1 = com.bytedance.ies.abmock.SettingsManager.getInstance()
                java.lang.String r0 = "profile_fix_aweme_count_reverse"
                boolean r0 = r1.getBooleanValue(r0, r4)
                if (r0 != 0) goto Ld2
                com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager r1 = r5.LIZ
                java.lang.Class<com.ss.android.ugc.aweme.profile.panda.PandaTabLayout> r0 = com.ss.android.ugc.aweme.profile.panda.PandaTabLayout.class
                X.10TV r1 = r1.LJJIJ(r0)
                com.ss.android.ugc.aweme.profile.panda.PandaTabLayout r1 = (com.ss.android.ugc.aweme.profile.panda.PandaTabLayout) r1
                if (r1 == 0) goto Ld2
                r0 = -1
                r1.LJJZ(r0)
            Ld2:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C10T5.LIZ(com.ss.android.ugc.aweme.profile.model.User, java.util.List):void");
        }

        @Override // X.C10O3, X.InterfaceC19288210Rh
        public final void LJ(int i, int i2, boolean z) {
            C10UV c10uv;
            ProfileTabManager profileTabManagerLJLIIIL;
            ProfileTabManager profileTabManagerLJLIIIL2;
            final PandaProfileUserPager pandaProfileUserPager;
            C1062803yx c1062803yx;
            C10T9 c10t9;
            C2168908Uy c2168908Uy;
            ProfileTabManager profileTabManagerLJLIIIL3 = this.LIZ.LJLIIIL();
            User user = null;
            if (profileTabManagerLJLIIIL3 != null) {
                c10uv = profileTabManagerLJLIIIL3.LJIIL;
            } else {
                c10uv = null;
            }
            C19348710g6 c19348710g6LJJJJLL = this.LIZ.LJJJJLL();
            if (c19348710g6LJJJJLL != null) {
                user = c19348710g6LJJJJLL.LJJLL;
            }
            int iLJIIJJI = this.LIZ.LJLIIIL().LJIIJJI(i);
            if (i == 0) {
                if (i2 == 4) {
                    PandaProfileUserPager pandaProfileUserPager2 = this.LIZ;
                    pandaProfileUserPager2.q = z;
                    pandaProfileUserPager2.LLFII(pandaProfileUserPager2.z, user);
                } else {
                    ProfileTabManager profileTabManagerLJLIIIL4 = this.LIZ.LJLIIIL();
                    if (profileTabManagerLJLIIIL4 != null && profileTabManagerLJLIIIL4.LJ == iLJIIJJI && c10uv != null) {
                        c10uv.setCanScrollUp(!z);
                    }
                    if (!this.LIZ.LJJJLIIL() && !this.LIZ.B && c10uv != null) {
                        c10uv.setCanScrollUp(false);
                    }
                    PandaProfileUserPager pandaProfileUserPager3 = this.LIZ;
                    pandaProfileUserPager3.p = z;
                    pandaProfileUserPager3.LLFII(pandaProfileUserPager3.y, user);
                }
                if (z && i2 == 0 && (c10t9 = (C10T9) this.LIZ.LJJIJ(C10T9.class)) != null && (c2168908Uy = c10t9.d) != null) {
                    c2168908Uy.setVisibility(8);
                }
                if (ProfileNestedScrollOptExp.LIZ() && (c1062803yx = (pandaProfileUserPager = this.LIZ).g) != null) {
                    TimonTransmit.android_view_View_post(c1062803yx, new Runnable() { // from class: X.10T6
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            pandaProfileUserPager.oc1();
                        }
                    });
                }
            } else if (i == 8 && (profileTabManagerLJLIIIL = this.LIZ.LJLIIIL()) != null && profileTabManagerLJLIIIL.LJ == iLJIIJJI && c10uv != null) {
                c10uv.setCanScrollUp(!z);
            }
            if (z) {
                if (i != 0 && i != 2 && i != 8) {
                    return;
                }
                if (this.LIZ.LJLL() && !C10SC.LIZ(user, false) && c10uv != null) {
                    c10uv.setCanScrollUp(true);
                }
                if (!this.LIZ.LJLJL() || c10uv == null) {
                    return;
                }
                c10uv.setCanScrollUp(true);
                return;
            }
            if (i != 2 || (profileTabManagerLJLIIIL2 = this.LIZ.LJLIIIL()) == null || profileTabManagerLJLIIIL2.LJ != iLJIIJJI || c10uv == null) {
                return;
            }
            c10uv.setCanScrollUp(true);
        }
    };

    @Override // X.C10TV
    public final boolean LJJLIIIJ() {
        return true;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
    public final void onTabReselected(DmtTabLayout.Tab tab) {
    }

    @Override // X.C10TV
    public final String LJJIJIL() {
        return this.d;
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.g;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        LLF();
        LJZI();
    }

    public final AbstractC19287710Rc LJJZ() {
        ProfileTabManager profileTabManagerLJLIIIL = LJLIIIL();
        if (profileTabManagerLJLIIIL != null) {
            return profileTabManagerLJLIIIL.LJIIIZ();
        }
        return null;
    }

    public final C10OK LJJZZIII() {
        return (C10OK) this.f.getValue();
    }

    public final ProfileTabManager LJLIIIL() {
        return (ProfileTabManager) this.e.getValue();
    }

    public final DmtTabLayout LJLIL() {
        C10TZ c10tzLJJIZ = LJJIZ();
        if (c10tzLJJIZ != null) {
            return c10tzLJJIZ.LJIJ();
        }
        return null;
    }

    public final ArrayList<Aweme> LJL() {
        InterfaceC19289810Rx interfaceC19289810Rx = (InterfaceC19289810Rx) LJLIIIL().LJ(InterfaceC19289810Rx.class);
        if (interfaceC19289810Rx != null) {
            return interfaceC19289810Rx.b();
        }
        return null;
    }

    public final void LJLJJLL() {
        AbstractC19287710Rc abstractC19287710RcLJII = LJLIIIL().LJII(14);
        if (abstractC19287710RcLJII instanceof C931260aET) {
            this.i = (C931260aET) abstractC19287710RcLJII;
        }
        LJLIIIL().LJIJ();
    }

    public final boolean LJLL() {
        User user;
        C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
        if (c19348710g6LJJJJLL != null && (user = c19348710g6LJJJJLL.LJJLL) != null) {
            return C10W6.LJIJJ(user);
        }
        return this.h;
    }

    public final void LJZI() {
        AbstractC19287710Rc abstractC19287710RcLJJZ;
        DmtTabLayout dmtTabLayoutLJLIL = LJLIL();
        if (dmtTabLayoutLJLIL != null && dmtTabLayoutLJLIL.getSelectedTabPosition() >= 0 && (abstractC19287710RcLJJZ = LJJZ()) != null && (abstractC19287710RcLJJZ instanceof EnterpriseTabFragment)) {
            ((EnterpriseTabFragment) abstractC19287710RcLJJZ).IV();
        }
    }

    public final int LJLJI() {
        int top;
        C2387041IPr c2387041IPr;
        NestedScrollOperationPanel nestedScrollPanel;
        ChildNestScrollLayout childNestScrollLayout;
        int top2 = 0;
        if (ProfileNestedScrollOptExp.LIZ()) {
            Object obj = LJLIIIL().LJIIL;
            if ((obj instanceof C2387021IPp) && (c2387041IPr = (C2387041IPr) obj) != null && (nestedScrollPanel = c2387041IPr.getNestedScrollPanel()) != null && (childNestScrollLayout = nestedScrollPanel.LIZJ) != null) {
                top = childNestScrollLayout.getTop();
            } else {
                top = 0;
            }
            C1062803yx c1062803yx = this.g;
            if (c1062803yx != null) {
                top2 = c1062803yx.getTop();
            }
            return top2 + top;
        }
        C1062803yx c1062803yx2 = this.g;
        if (c1062803yx2 == null) {
            return 0;
        }
        return c1062803yx2.getTop();
    }

    public final boolean LJLJL() {
        User user;
        PandaProfilePagerInfo pandaProfilePagerInfo = (PandaProfilePagerInfo) LJJIJ(PandaProfilePagerInfo.class);
        if (pandaProfilePagerInfo == null) {
            return false;
        }
        C19348710g6 c19348710g6LJJJJLL = pandaProfilePagerInfo.LJJJJLL();
        ConstraintLayout constraintLayout = null;
        if (c19348710g6LJJJJLL != null) {
            user = c19348710g6LJJJJLL.LJJLL;
        } else {
            user = null;
        }
        if (!C10RI.LJJIIJ(user)) {
            return false;
        }
        ConstraintLayout constraintLayout2 = pandaProfilePagerInfo.d;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mProfileInfoBelowHeader");
        } else {
            constraintLayout = constraintLayout2;
        }
        if (!ViewUtils.LJI(constraintLayout)) {
            return false;
        }
        return true;
    }

    public final void LLF() {
        final User user;
        C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
        if (c19348710g6LJJJJLL != null) {
            user = c19348710g6LJJJJLL.LJJLL;
        } else {
            user = null;
        }
        if (this.l > 0) {
            final long jCurrentTimeMillis = System.currentTimeMillis() - this.l;
            if (jCurrentTimeMillis > 0) {
                final String strLJLIIL = LJLIIL(this.n);
                if (!TextUtils.isEmpty(strLJLIIL)) {
                    Task.call(new Callable() { // from class: X.10T2
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            Aweme aweme;
                            TabStayTimeEvent tabStayTimeEvent = new TabStayTimeEvent();
                            tabStayTimeEvent.LIZJ = "others_homepage";
                            tabStayTimeEvent.LJJJJZ = String.valueOf(jCurrentTimeMillis);
                            tabStayTimeEvent.LJIJJLI = strLJLIIL;
                            tabStayTimeEvent.LJJJLIIL = C10W6.LJIL(user);
                            tabStayTimeEvent.LJJJLL = C192374107t.LIZJ(user);
                            tabStayTimeEvent.LJJJLZIJ = C10T1.LIZJ(user);
                            tabStayTimeEvent.LJJJZ = C10T1.LIZ(user);
                            C19348710g6 c19348710g6LJJJJLL2 = this.LJJJJLL();
                            if (c19348710g6LJJJJLL2 != null) {
                                aweme = c19348710g6LJJJJLL2.LIZIZ;
                            } else {
                                aweme = null;
                            }
                            tabStayTimeEvent.LJJL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C10T0.LIZ(aweme));
                            if (Intrinsics.areEqual("trends", strLJLIIL)) {
                                tabStayTimeEvent.LJJJJZI = "list";
                            }
                            tabStayTimeEvent.post();
                            return null;
                        }
                    }, MobClickHelper.getExecutorService());
                }
            }
            this.l = -1L;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        ProfileTabManager profileTabManagerLJLIIIL = LJLIIIL();
        if (profileTabManagerLJLIIIL != null) {
            profileTabManagerLJLIIIL.LJIIJ = LJJIJLIJ();
        }
        ProfileTabManager profileTabManagerLJLIIIL2 = LJLIIIL();
        if (profileTabManagerLJLIIIL2 != null) {
            JSONObject jSONObjectLJJIJLIJ = LJJIJLIJ();
            if (jSONObjectLJJIJLIJ == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJJIJLIJ)) == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            }
            profileTabManagerLJLIIIL2.LJIIIZ = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        ProfileTabManager profileTabManagerLJLIIIL = LJLIIIL();
        if (profileTabManagerLJLIIIL != null) {
            Iterator it = ((ArrayList) profileTabManagerLJLIIIL.LJIILL).iterator();
            while (it.hasNext()) {
                AbstractC19287710Rc abstractC19287710Rc = (AbstractC19287710Rc) it.next();
                if ((abstractC19287710Rc instanceof InterfaceC19280110Oe) && abstractC19287710Rc != null) {
                    abstractC19287710Rc.Zs();
                }
            }
        }
        C1062803yx c1062803yx = this.g;
        if (c1062803yx != null) {
            c1062803yx.clearOnPageChangeListeners();
        }
    }

    public final boolean LJLLI() {
        if (LJJIJIIJI() != null) {
            if (!this.k.isMainPage(LJJIJIIJI()) && !C2263821DcP.LIZIZ.LJ(LJJIJIIJI())) {
                return LJJIJIIJI() instanceof UserProfileActivity;
            }
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
            Intrinsics.checkNotNull(fragmentActivityLJJIJIIJI, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            c565630M0g.getClass();
            if (!C565630M0g.LIZ(fragmentActivityLJJIJIIJI).isCurrentPager("page_feed")) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C10TV
    public final void LJJIIZI() throws Resources.NotFoundException {
        FragmentActivity fragmentActivityLJJIJIIJI;
        C1062803yx c1062803yx;
        if (!LJJJLIIL()) {
            PandaViewUtils.LJIIIZ(this.g);
            C10UV c10uv = LJLIIIL().LJIIL;
            if (c10uv != null) {
                c10uv.setCanScrollUp(false);
            }
            this.B = false;
        } else {
            C1062803yx c1062803yx2 = this.g;
            if (c1062803yx2 != null) {
                c1062803yx2.setVisibility(0);
            }
        }
        C1062803yx c1062803yx3 = this.g;
        if (c1062803yx3 != null) {
            c1062803yx3.setCurrentItem(0, false);
        }
        if ((this.s || this.f11818t) && (fragmentActivityLJJIJIIJI = LJJIJIIJI()) != null && (c1062803yx = this.g) != null) {
            c1062803yx.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(fragmentActivityLJJIJIIJI.getResources(), R.color.BGPrimary));
        }
        LJLIIIL().LIZIZ();
        ProfileTabManager profileTabManagerLJLIIIL = LJLIIIL();
        profileTabManagerLJLIIIL.getClass();
        profileTabManagerLJLIIIL.LJJIII(null, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 2}));
        try {
            C10OK c10okLJJZZIII = LJJZZIII();
            if (c10okLJJZZIII != null) {
                c10okLJJZZIII.notifyDataSetChanged();
            }
            PandaTabLayout pandaTabLayout = (PandaTabLayout) LJJIJ(PandaTabLayout.class);
            if (pandaTabLayout != null) {
                pandaTabLayout.LLIFFJFJJ(null);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.pan.pan18", "res6tabfra5tdef", "java/lang/Throwable", ProfileManager.VERSION);
        }
        this.w = 0;
        this.p = false;
        this.q = true;
        this.s = false;
        this.f11818t = false;
        this.h = false;
        ProfileTabManager profileTabManagerLJLIIIL2 = LJLIIIL();
        if (profileTabManagerLJLIIIL2 != null) {
            profileTabManagerLJLIIIL2.LJIJI = -1;
        }
        LJJIL().LJIIZILJ = -1;
        LJJIL().LJIJJLI.LIZIZ();
    }

    public final float LJLI() {
        int height;
        View viewLJJZZIII;
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI == null) {
            return 0.0f;
        }
        if (this.v == -1) {
            DmtTextView dmtTextView = new DmtTextView(fragmentActivityLJJIJIIJI);
            dmtTextView.setTextSize(21);
            Rect rect = new Rect();
            TextPaint paint = dmtTextView.getPaint();
            Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
            int height2 = 0;
            paint.getTextBounds(fragmentActivityLJJIJIIJI.getString(R.string.__res_0x7f118b32), 0, fragmentActivityLJJIJIIJI.getString(R.string.__res_0x7f118b32).length(), rect);
            int iHeight = rect.height();
            dmtTextView.setTextSize(13.0f);
            paint.getTextBounds(fragmentActivityLJJIJIIJI.getString(R.string.__res_0x7f116c85), 0, fragmentActivityLJJIJIIJI.getString(R.string.__res_0x7f116c85).length(), rect);
            int iHeight2 = rect.height();
            if (LJLIL() != null) {
                PandaMoles pandaMoles = (PandaMoles) LJJIJ(PandaUserMoles.class);
                if (pandaMoles != null && (viewLJJZZIII = pandaMoles.LJJZZIII()) != null) {
                    height = viewLJJZZIII.getHeight();
                } else {
                    height = 0;
                }
                int screenHeight = UIUtils.getScreenHeight(fragmentActivityLJJIJIIJI);
                C1062803yx c1062803yx = this.g;
                if (c1062803yx != null) {
                    height2 = c1062803yx.getTop();
                }
                DmtTabLayout dmtTabLayoutLJLIL = LJLIL();
                Intrinsics.checkNotNull(dmtTabLayoutLJLIL);
                height2 = ((screenHeight - height2) - dmtTabLayoutLJLIL.getHeight()) - height;
            }
            this.v = ((int) (((2 * UIUtils.dip2Px(fragmentActivityLJJIJIIJI, 100.0f)) + iHeight) + iHeight2)) - height2;
        }
        int i = this.v;
        if (i < 0) {
            return 0.0f;
        }
        return i;
    }

    public final void LJZ() {
        User user;
        Boolean boolValueOf;
        String str;
        User user2;
        C10OK c10okLJJZZIII;
        AbstractC19287710Rc abstractC19287710RcLJIIIZ = LJLIIIL().LJIIIZ();
        if (abstractC19287710RcLJIIIZ == null && (c10okLJJZZIII = LJJZZIII()) != null) {
            c10okLJJZZIII.b = LJLIIIL().LJ;
        }
        C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
        String str2 = null;
        if (c19348710g6LJJJJLL != null) {
            user = c19348710g6LJJJJLL.LJJLL;
        } else {
            user = null;
        }
        boolean z = abstractC19287710RcLJIIIZ instanceof AbstractC19287710Rc;
        if (z && abstractC19287710RcLJIIIZ != null) {
            C19348710g6 c19348710g6LJJJJLL2 = LJJJJLL();
            if (c19348710g6LJJJJLL2 != null) {
                user2 = c19348710g6LJJJJLL2.LJJLL;
            } else {
                user2 = null;
            }
            boolValueOf = Boolean.valueOf(abstractC19287710RcLJIIIZ.BV(user2));
        } else {
            boolValueOf = null;
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && z) {
            if (user != null) {
                abstractC19287710RcLJIIIZ.EV(user.isBlock);
                abstractC19287710RcLJIIIZ.FV(user.isBlocked());
            }
            if (abstractC19287710RcLJIIIZ.LJJJZ()) {
                abstractC19287710RcLJIIIZ.GV(LJLL());
                if (user != null) {
                    abstractC19287710RcLJIIIZ.CV(user.getFollowStatus());
                }
                C19348710g6 c19348710g6LJJJJLL3 = LJJJJLL();
                if (c19348710g6LJJJJLL3 != null) {
                    str = c19348710g6LJJJJLL3.LJJIIZI;
                } else {
                    str = null;
                }
                C19348710g6 c19348710g6LJJJJLL4 = LJJJJLL();
                if (c19348710g6LJJJJLL4 != null) {
                    str2 = c19348710g6LJJJJLL4.LJJIJ;
                }
                abstractC19287710RcLJIIIZ.qF0(str, str2);
                abstractC19287710RcLJIIIZ.LJIILLIIL();
            }
        }
    }

    public final void oc1() {
        View childAt;
        View viewLJJJJZ;
        View viewLJJJJZ2;
        C10UV c10uv = LJLIIIL().LJIIL;
        if (c10uv == null) {
            return;
        }
        int bottom = 0;
        if (LJLJL()) {
            c10uv.setCanScrollUp(true);
            PandaProfilePagerInfo pandaProfilePagerInfo = (PandaProfilePagerInfo) LJJIJ(PandaProfilePagerInfo.class);
            if (pandaProfilePagerInfo != null) {
                bottom = pandaProfilePagerInfo.g;
            }
            c10uv.setMaxScrollHeight(bottom);
            return;
        }
        AbstractC19287710Rc abstractC19287710RcLJJZ = LJJZ();
        if (abstractC19287710RcLJJZ == null) {
            return;
        }
        View viewLJJI = abstractC19287710RcLJJZ.LJJI();
        if (viewLJJI instanceof RecyclerView) {
            if (abstractC19287710RcLJJZ.f == 0 && !this.q && this.p) {
                int height = viewLJJI.getHeight();
                C10TV c10tvLJJIJ = LJJIJ(C19295410Ub.class);
                if (c10tvLJJIJ != null && (viewLJJJJZ2 = c10tvLJJIJ.LJJJJZ()) != null) {
                    bottom = viewLJJJJZ2.getBottom();
                }
                c10uv.setMaxScrollHeight(((height + bottom) - UIUtils.getScreenHeight(LJJIJIIJI())) + ((int) UIUtils.dip2Px(LJJIJIIJI(), 120.0f)) + abstractC19287710RcLJJZ.j7());
                return;
            }
            RecyclerView recyclerView = (RecyclerView) viewLJJI;
            if (recyclerView.getChildCount() == 0 && !LJLL()) {
                C10TV c10tvLJJIJ2 = LJJIJ(C19295410Ub.class);
                if (c10tvLJJIJ2 != null && (viewLJJJJZ = c10tvLJJIJ2.LJJJJZ()) != null) {
                    bottom = viewLJJJJZ.getBottom();
                }
                c10uv.setMaxScrollHeight((bottom - UIUtils.getScreenHeight(LJJIJIIJI())) + ((int) UIUtils.dip2Px(LJJIJIIJI(), 120.0f)) + abstractC19287710RcLJJZ.j7());
                return;
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager != null && (childAt = layoutManager.getChildAt(recyclerView.getChildCount() - 1)) != null) {
                c10uv.setMaxScrollHeight((childAt.getBottom() + LJLJI()) - UIUtils.getScreenHeight(LJJIJIIJI()));
                return;
            } else {
                if (!LJLL()) {
                    return;
                }
                c10uv.setMaxScrollHeight((int) LJLI());
                return;
            }
        }
        if (viewLJJI instanceof InterfaceC1323950kRq) {
            c10uv.setMaxScrollHeight((viewLJJI.getHeight() + LJLJI()) - UIUtils.getScreenHeight(LJJIJIIJI()));
        } else {
            if (!(viewLJJI instanceof ScrollView)) {
                return;
            }
            ViewGroup viewGroup = (ViewGroup) viewLJJI;
            LJZL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, viewGroup.getChildCount() - 1));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x022d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLLJ() {
        /*
            Method dump skipped, instructions count: 569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager.LJLLJ():void");
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        LJLLL(i, false);
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (!LJJJLIIL()) {
            PandaViewUtils.LJIIIZ(this.g);
            C10UV c10uv = LJLIIIL().LJIIL;
            if (c10uv != null) {
                c10uv.setCanScrollUp(false);
            }
        }
    }

    public final boolean LJLLILLLL(User user) {
        if (C10RI.LJIJ(user) && !C10W6.LJIJJ(user) && this.p && this.q) {
            return true;
        }
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        if (this.E == 1 && i == 2) {
            LJLIIIL().LJJIIJ("slide");
        } else {
            if (i == 2) {
            }
            this.E = i;
        }
        this.f11817m = true;
        this.E = i;
    }

    public final void LJJLJLI(User user) {
        int profileLandingTab;
        Aweme aweme;
        ProfileTabInfoStruct profileTabInfoStruct = user.getProfileTabInfoStruct();
        if (profileTabInfoStruct != null) {
            profileLandingTab = profileTabInfoStruct.getProfileLandingTab();
        } else {
            profileLandingTab = 0;
        }
        int iLJIIJJI = LJLIIIL().LJIIJJI(profileLandingTab);
        LJLIIIL().LJJIIJ("auto");
        LJJLJ(iLJIIJJI);
        C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
        if (c19348710g6LJJJJLL != null && (aweme = c19348710g6LJJJJLL.LIZIZ) != null && aweme.isAd()) {
            FeedRawAdLogServiceImpl.LJLLI().LJLIL(LJJIJIIJI(), aweme, LJLIIL(iLJIIJJI));
        }
    }

    public final String LJLIIL(int i) {
        int count;
        User user;
        C10OK c10okLJJZZIII = LJJZZIII();
        int itemId = 0;
        if (c10okLJJZZIII != null && c10okLJJZZIII.getCount() == 0) {
            return "";
        }
        C10OK c10okLJJZZIII2 = LJJZZIII();
        if (c10okLJJZZIII2 != null) {
            count = c10okLJJZZIII2.getCount();
        } else {
            count = 0;
        }
        if (i >= count || i < 0) {
            return "";
        }
        C10OK c10okLJJZZIII3 = LJJZZIII();
        if (c10okLJJZZIII3 != null) {
            itemId = (int) c10okLJJZZIII3.getItemId(i);
        }
        C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
        if (c19348710g6LJJJJLL != null) {
            user = c19348710g6LJJJJLL.LJJLL;
        } else {
            user = null;
        }
        String strLIZJ = C19292310Sw.LIZJ(itemId, user);
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "getTabNameUtils(...)");
        return strLIZJ;
    }

    public final void LJLLLLLL(int i) {
        C10UV c10uv = LJLIIIL().LJIIL;
        AbstractC19287710Rc abstractC19287710RcLJII = LJLIIIL().LJII(Integer.valueOf(i));
        if (c10uv != null && c10uv.ay() && abstractC19287710RcLJII != null) {
            c10uv.scrollTo(0, 0);
            if (!abstractC19287710RcLJII.AV(i)) {
                ProfileTabManager profileTabManagerLJLIIIL = LJLIIIL();
                View viewLJJI = abstractC19287710RcLJII.LJJI();
                profileTabManagerLJLIIIL.getClass();
                ProfileTabManager.LIZLLL(viewLJJI);
            }
            c10uv.setPinOnSticked(false);
        }
    }

    public final void LJZL(View view) {
        if (view == null) {
            return;
        }
        C10UV c10uv = LJLIIIL().LJIIL;
        int bottom = (view.getBottom() + LJLJI()) - UIUtils.getScreenHeight(LJJIJIIJI());
        if (c10uv != null) {
            c10uv.setMaxScrollHeight(bottom);
        }
    }

    public final void LL(User user) {
        C1062803yx c1062803yx;
        this.s = C10W6.LJJI(user);
        boolean zLJIIZILJ = C10W6.LJIIZILJ(user);
        this.f11818t = zLJIIZILJ;
        if ((this.s || zLJIIZILJ) && C19297110Us.LJ(user) != 0 && (c1062803yx = this.g) != null) {
            c1062803yx.setBackgroundColor(C19297110Us.LJ(user));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMsgFromRnAndH5(C895903Vi broadCastEvent) {
        Intrinsics.checkNotNullParameter(broadCastEvent, "broadCastEvent");
        if (broadCastEvent.LIZIZ == null) {
            return;
        }
        C10UV c10uv = LJLIIIL().LJIIL;
        C10S2 c10s2 = (C10S2) LJLIIIL().LJ(C10S2.class);
        if (c10s2 != null) {
            c10s2.yR0(broadCastEvent, new ALambdaS563S0200000_38(this, c10uv, 78));
        }
    }

    @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
    public final void onTabUnselected(DmtTabLayout.Tab tab) {
        InterfaceC2262951Db0 interfaceC2262951Db0;
        Intrinsics.checkNotNullParameter(tab, "tab");
        C565660M0j c565660M0jLJJJJI = LJJJJI();
        if (c565660M0jLJJJJI != null && (interfaceC2262951Db0 = (InterfaceC2262951Db0) c565660M0jLJJJJI.LIZIZ(InterfaceC2262951Db0.class)) != null) {
            interfaceC2262951Db0.onTabUnselected(tab);
        }
        AbstractC19287710Rc abstractC19287710RcLJIIJ = LJLIIIL().LJIIJ(tab.getPosition());
        if (abstractC19287710RcLJIIJ != null) {
            tab.getPosition();
            abstractC19287710RcLJIIJ.xV();
        }
    }

    public final void LJJLJ(int i) {
        int count;
        C10S5 c10s5;
        PagerAdapter adapter;
        if (i < 0) {
            i = 0;
        }
        C1062803yx c1062803yx = this.g;
        if (c1062803yx != null && (adapter = c1062803yx.getAdapter()) != null) {
            count = adapter.getCount();
        } else {
            count = 0;
        }
        int iMin = Math.min(count - 1, i);
        if (iMin < 0) {
            iMin = 0;
        } else if (iMin != 0 && (c10s5 = (C10S5) LJLIIIL().LJ(C10S5.class)) != null) {
            c10s5.nR0();
        }
        C1062803yx c1062803yx2 = this.g;
        if (c1062803yx2 == null || c1062803yx2.getCurrentItem() != iMin) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("changeDefaultShowTab to ");
            sb.append(iMin);
            sb.append(", current tab is ");
            C1062803yx c1062803yx3 = this.g;
            Intrinsics.checkNotNull(c1062803yx3);
            sb.append(c1062803yx3.getCurrentItem());
            C10S4.LIZ(StringBuilderCache.release(sb));
            C1062803yx c1062803yx4 = this.g;
            if (c1062803yx4 != null) {
                c1062803yx4.setCurrentItem(iMin, false);
            }
        }
        LJLLL(iMin, false);
    }

    public final void LLD(boolean z) {
        String str;
        String str2;
        if (this.B && z) {
            LJLLJ();
            ProfileTabManager profileTabManagerLJLIIIL = LJLIIIL();
            int i = profileTabManagerLJLIIIL.LJ;
            String str3 = profileTabManagerLJLIIIL.LJIJJLI;
            if (str3 == null) {
                str3 = profileTabManagerLJLIIIL.LJIJJ;
            }
            profileTabManagerLJLIIIL.LJIJJLI(i, str3, true);
        }
        ProfileTabManager profileTabManagerLJLIIIL2 = LJLIIIL();
        if (profileTabManagerLJLIIIL2.LJJIFFI(profileTabManagerLJLIIIL2.LJ)) {
            Fragment fragment = (Fragment) ((ArrayList) profileTabManagerLJLIIIL2.LJIILL).get(profileTabManagerLJLIIIL2.LJ);
            if (fragment != null) {
                fragment.setUserVisibleHint(z);
            }
        }
        LJLIIIL().LJJIIZI(LJJJLZIJ(), IProfileTabVisibleListener.VisibleChangeType.PARENT_SWITCH_CHANGE);
        ProfileTabManager profileTabManagerLJLIIIL3 = LJLIIIL();
        profileTabManagerLJLIIIL3.LJIL(new C19290510Se(z, profileTabManagerLJLIIIL3.LJIIIZ(), 28));
        AbstractC19287710Rc abstractC19287710RcLJIIIZ = LJLIIIL().LJIIIZ();
        if (abstractC19287710RcLJIIIZ != null) {
            abstractC19287710RcLJIIIZ.setUserVisibleHint(z);
        }
        if (z) {
            String str4 = null;
            if (!TextUtils.isEmpty(LJLIIL(LJLIIIL().LJ))) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
                if (c19348710g6LJJJJLL != null) {
                    str = c19348710g6LJJJJLL.LJFF;
                } else {
                    str = null;
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", str);
                eventMapBuilderNewBuilder.appendParam("tab_name", LJLIIL(LJLIIIL().LJ));
                C19348710g6 c19348710g6LJJJJLL2 = LJJJJLL();
                if (c19348710g6LJJJJLL2 != null) {
                    str2 = c19348710g6LJJJJLL2.LJJIIZI;
                } else {
                    str2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("to_user_id", str2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("landing_first_tab", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager", "com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager", "mobLandingFirstTabEvent", "()V", "0");
            }
            this.l = System.currentTimeMillis();
            LJLLL(LJLIIIL().LJ, false);
            C19348710g6 c19348710g6LJJJJLL3 = LJJJJLL();
            if (c19348710g6LJJJJLL3 != null) {
                str4 = c19348710g6LJJJJLL3.LJFF;
            }
            C931260aET c931260aET = this.i;
            if (c931260aET != null) {
                c931260aET.e = str4;
                return;
            }
            return;
        }
        LLF();
    }

    @Override // X.InterfaceC1214170ham
    public final void LIZ(DmtTabLayout.Tab tab) {
        User user;
        String str;
        Integer numValueOf;
        Aweme aweme;
        C10OK c10okLJJZZIII;
        Aweme aweme2;
        C10OK c10okLJJZZIII2;
        int iC40;
        C10SN c10snLJLJJLL;
        String str2;
        Intrinsics.checkNotNullParameter(tab, "tab");
        int position = tab.getPosition();
        C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
        AbstractC19287710Rc abstractC19287710RcLJFF = null;
        if (c19348710g6LJJJJLL != null) {
            user = c19348710g6LJJJJLL.LJJLL;
        } else {
            user = null;
        }
        String strLJLIIL = LJLIIL(position);
        PandaTabLayout pandaTabLayout = (PandaTabLayout) LJJIJ(PandaTabLayout.class);
        if (pandaTabLayout != null) {
            int iLJIILL = LJLIIIL().LJIILL(position);
            if (!pandaTabLayout.LJJIZ().LJ() && ((iLJIILL == 0 || iLJIILL == 14) && (iC40 = pandaTabLayout.C40(iLJIILL)) >= 0 && (c10snLJLJJLL = pandaTabLayout.LJLJJLL(iC40)) != null)) {
                if (iLJIILL == 0) {
                    pandaTabLayout.LJLLJ();
                } else if (c10snLJLJJLL.E()) {
                    DuxPopover duxPopover = pandaTabLayout.l;
                    if (duxPopover != null) {
                        Intrinsics.checkNotNull(duxPopover);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
                    }
                    PandaProfileUserPager pandaProfileUserPager = (PandaProfileUserPager) pandaTabLayout.LJJIJ(PandaProfileUserPager.class);
                    if (pandaProfileUserPager != null) {
                        pandaProfileUserPager.LJLLLLLL(iLJIILL);
                    }
                    HashMap map = new HashMap();
                    map.put("enter_from", "others_homepage");
                    C19348710g6 c19348710g6LJJJJLL2 = pandaTabLayout.LJJJJLL();
                    if (c19348710g6LJJJJLL2 != null) {
                        str2 = c19348710g6LJJJJLL2.LJJIIZI;
                    } else {
                        str2 = null;
                    }
                    map.put("to_user_id", str2);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("output_fast_return_click", map, "com.ss.android.ugc.aweme.profile.panda.PandaTabLayout", "com.ss.android.ugc.aweme.profile.panda.PandaTabLayout", "onTabClick", "(Lcom/bytedance/ies/dmt/ui/widget/tablayout/DmtTabLayout$Tab;I)V", "0");
                }
            }
        }
        if (TextUtils.isEmpty(strLJLIIL)) {
            return;
        }
        if (TextUtils.equals(strLJLIIL, C19292310Sw.LIZIZ(5))) {
            Keva repo = Keva.getRepo("keva_repo_profile_component");
            if (repo.getInt(C08RA.LIZ("show_enterprise_bubble_guide"), 0) < 3) {
                repo.storeInt(C08RA.LIZ("show_enterprise_bubble_guide"), 3);
            }
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "others_homepage");
        eventMapBuilder.appendParam("enter_method", "click");
        eventMapBuilder.appendParam("tab_name", strLJLIIL);
        C19348710g6 c19348710g6LJJJJLL3 = LJJJJLL();
        if (c19348710g6LJJJJLL3 != null) {
            str = c19348710g6LJJJJLL3.LJJIIZI;
        } else {
            str = null;
        }
        eventMapBuilder.appendParam("to_user_id", str);
        C19348710g6 c19348710g6LJJJJLL4 = LJJJJLL();
        if (c19348710g6LJJJJLL4 != null) {
            numValueOf = Integer.valueOf(c19348710g6LJJJJLL4.LJJIIJ);
        } else {
            numValueOf = null;
        }
        eventMapBuilder.appendParam("relation_tag", numValueOf);
        eventMapBuilder.appendParam("is_self", C10W6.LJIL(user) ? 1 : 0);
        eventMapBuilder.appendParam("is_enterprise", C192374107t.LIZJ(user) ? 1 : 0);
        eventMapBuilder.appendParam("enterprise_tab_type", C10T1.LIZJ(user));
        eventMapBuilder.appendParam("enterprise_tab_name", C10T1.LIZ(user));
        eventMapBuilder.appendParam("vs_app_theme", C19305310Xw.LIZ());
        eventMapBuilder.appendParam("is_vs", C10W6.LJJI(user) ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("change_profile_tab", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager", "com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager", "onTabClick", "(Lcom/bytedance/ies/dmt/ui/widget/tablayout/DmtTabLayout$Tab;)V", "0");
        Bundle bundleLJJIJIIJIL = LJJIJIIJIL();
        C19348710g6 c19348710g6LJJJJLL5 = LJJJJLL();
        if (c19348710g6LJJJJLL5 != null) {
            aweme = c19348710g6LJJJJLL5.LIZIZ;
        } else {
            aweme = null;
        }
        C10T0.LIZJ("click", strLJLIIL, user, bundleLJJIJIIJIL, aweme);
        int iLJIILL2 = LJLIIIL().LJIILL(position);
        if (C10M3.LIZ(iLJIILL2)) {
            C10M3.LIZJ(iLJIILL2, LJJIL().LJIIIZ, LJJJLIIL(), user);
        }
        if (isViewValid() && (c10okLJJZZIII2 = LJJZZIII()) != null) {
            abstractC19287710RcLJFF = LJLIIIL().LJFF((int) c10okLJJZZIII2.getItemId(position));
        }
        if (abstractC19287710RcLJFF == null) {
            C10OK c10okLJJZZIII3 = LJJZZIII();
            if (c10okLJJZZIII3 != null) {
                C14F5.LJFF((int) c10okLJJZZIII3.getItemId(position), 1, false);
            }
        } else if (abstractC19287710RcLJFF.LJJJZ() && (c10okLJJZZIII = LJJZZIII()) != null) {
            C14F5.LJFF((int) c10okLJJZZIII.getItemId(position), 1, false);
        }
        C19348710g6 c19348710g6LJJJJLL6 = LJJJJLL();
        if (c19348710g6LJJJJLL6 != null && (aweme2 = c19348710g6LJJJJLL6.LIZIZ) != null && aweme2.isAd()) {
            FeedRawAdLogServiceImpl.LJLLI().LJLIL(LJJIJIIJI(), aweme2, strLJLIIL);
        }
        this.o = true;
        LJLIIIL().LJJIIJ("click");
        tab.LIZIZ();
    }

    @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
    public final void onTabSelected(DmtTabLayout.Tab tab) {
        User user;
        String str;
        Integer numValueOf;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(tab, "tab");
        int position = tab.getPosition();
        String strLJLIIL = LJLIIL(position);
        C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
        Aweme aweme2 = null;
        if (c19348710g6LJJJJLL != null) {
            user = c19348710g6LJJJJLL.LJJLL;
        } else {
            user = null;
        }
        AbstractC19287710Rc abstractC19287710RcLJIIJ = LJLIIIL().LJIIJ(tab.getPosition());
        if (abstractC19287710RcLJIIJ != null) {
            abstractC19287710RcLJIIJ.LLZZZZ(position);
        }
        if (this.o) {
            this.o = false;
        } else if (!TextUtils.isEmpty(strLJLIIL) && LJJJLZIJ()) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("enter_from", "others_homepage");
            eventMapBuilder.appendParam("enter_method", "slide");
            eventMapBuilder.appendParam("tab_name", strLJLIIL);
            C19348710g6 c19348710g6LJJJJLL2 = LJJJJLL();
            if (c19348710g6LJJJJLL2 != null) {
                str = c19348710g6LJJJJLL2.LJJIIZI;
            } else {
                str = null;
            }
            eventMapBuilder.appendParam("to_user_id", str);
            C19348710g6 c19348710g6LJJJJLL3 = LJJJJLL();
            if (c19348710g6LJJJJLL3 != null) {
                numValueOf = Integer.valueOf(c19348710g6LJJJJLL3.LJJIIJ);
            } else {
                numValueOf = null;
            }
            eventMapBuilder.appendParam("relation_tag", numValueOf);
            eventMapBuilder.appendParam("vs_app_theme", C19305310Xw.LIZ());
            eventMapBuilder.appendParam("is_vs", C10W6.LJJI(user) ? 1 : 0);
            eventMapBuilder.appendParam("is_self", C10W6.LJIL(user) ? 1 : 0);
            eventMapBuilder.appendParam("is_enterprise", C192374107t.LIZJ(user) ? 1 : 0);
            eventMapBuilder.appendParam("enterprise_tab_type", C10T1.LIZJ(user));
            eventMapBuilder.appendParam("enterprise_tab_name", C10T1.LIZ(user));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("change_profile_tab", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager", "com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager", "onTabSelected", "(Lcom/bytedance/ies/dmt/ui/widget/tablayout/DmtTabLayout$Tab;)V", "0");
            Bundle bundleLJJIJIIJIL = LJJIJIIJIL();
            C19348710g6 c19348710g6LJJJJLL4 = LJJJJLL();
            if (c19348710g6LJJJJLL4 != null) {
                aweme2 = c19348710g6LJJJJLL4.LIZIZ;
            }
            C10T0.LIZJ("slide", strLJLIIL, user, bundleLJJIJIIJIL, aweme2);
            int iLJIILL = LJLIIIL().LJIILL(position);
            if (C10M3.LIZ(iLJIILL)) {
                C10M3.LIZJ(iLJIILL, LJJIL().LJIIIZ, LJJJLIIL(), user);
            }
            if (this.f11817m) {
                this.f11817m = false;
                C19348710g6 c19348710g6LJJJJLL5 = LJJJJLL();
                if (c19348710g6LJJJJLL5 != null && (aweme = c19348710g6LJJJJLL5.LIZIZ) != null && aweme.isAd()) {
                    FeedRawAdLogServiceImpl.LJLLI().LJLIL(LJJIJIIJI(), aweme, strLJLIIL);
                }
            }
        }
        if (LJJJLZIJ()) {
            if (this.n != position) {
                LLF();
                this.l = System.currentTimeMillis();
            }
            this.n = position;
        }
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) {
        C10S1 c10s1;
        C1323980kRt helper;
        int count;
        int offscreenPageLimit;
        boolean z;
        View view;
        C1323980kRt helper2;
        Intrinsics.checkNotNullParameter(user, "user");
        if (!LJJJLIIL()) {
            this.B = true;
            C1062803yx c1062803yx = this.g;
            Lazy lazy = PandaViewUtils.LIZ;
            ViewUtils.LJIILLIIL(c1062803yx);
            C10UV c10uv = LJLIIIL().LJIIL;
            if (c10uv != null) {
                c10uv.setCanScrollUp(true);
                oc1();
            }
        }
        LJLIIIL().LJII = user;
        LL(user);
        user.getUid();
        user.getSecUid();
        C10UV c10uv2 = LJLIIIL().LJIIL;
        View viewLJJI = null;
        if (C10RI.LJJIIJ(user)) {
            C1062803yx c1062803yx2 = this.g;
            if (c1062803yx2 != null) {
                c1062803yx2.setVisibility(8);
            }
            InterfaceC19289810Rx interfaceC19289810Rx = (InterfaceC19289810Rx) LJLIIIL().LJ(InterfaceC19289810Rx.class);
            if (interfaceC19289810Rx != null) {
                viewLJJI = interfaceC19289810Rx.LJJI();
            }
            if (c10uv2 != null) {
                C1323980kRt helper3 = c10uv2.getHelper();
                if ((helper3 == null || (helper3.LIZ() == null && c10uv2 != null)) && (helper2 = c10uv2.getHelper()) != null) {
                    helper2.LIZ = viewLJJI;
                    return;
                }
                return;
            }
            return;
        }
        C1062803yx c1062803yx3 = this.g;
        if (c1062803yx3 != null) {
            c1062803yx3.setVisibility(0);
        }
        DmtTabLayout dmtTabLayoutLJLIL = LJLIL();
        if (dmtTabLayoutLJLIL != null) {
            dmtTabLayoutLJLIL.setVisibility(0);
        }
        PandaTabLayout pandaTabLayout = (PandaTabLayout) LJJIJ(PandaTabLayout.class);
        if (pandaTabLayout != null && (view = pandaTabLayout.g) != null) {
            view.setVisibility(0);
        }
        ProfileTabManager profileTabManagerLJLIIIL = LJLIIIL();
        ((ArrayList) profileTabManagerLJLIIIL.LJIILL).remove(profileTabManagerLJLIIIL.LJII(5));
        if (((ArrayList) profileTabManagerLJLIIIL.LJIILLIIL).contains(5)) {
            ((ArrayList) profileTabManagerLJLIIIL.LJIILLIIL).remove((Object) 5);
        }
        ((ArrayList) profileTabManagerLJLIIIL.LJIILL).remove(profileTabManagerLJLIIIL.LJII(7));
        if (((ArrayList) profileTabManagerLJLIIIL.LJIILLIIL).contains(7)) {
            ((ArrayList) profileTabManagerLJLIIIL.LJIILLIIL).remove((Object) 7);
        }
        ((ArrayList) profileTabManagerLJLIIIL.LJIILL).remove(profileTabManagerLJLIIIL.LJII(9));
        if (((ArrayList) profileTabManagerLJLIIIL.LJIILLIIL).contains(9)) {
            ((ArrayList) profileTabManagerLJLIIIL.LJIILLIIL).remove((Object) 9);
        }
        ProfileTabManager profileTabManagerLJLIIIL2 = LJLIIIL();
        ((ArrayList) profileTabManagerLJLIIIL2.LJIILL).remove(profileTabManagerLJLIIIL2.LJI(3));
        if (((ArrayList) profileTabManagerLJLIIIL2.LJIILLIIL).contains(3)) {
            ((ArrayList) profileTabManagerLJLIIIL2.LJIILLIIL).remove((Object) 3);
        }
        ((ArrayList) profileTabManagerLJLIIIL2.LJIILL).remove(profileTabManagerLJLIIIL2.LJI(15));
        if (((ArrayList) profileTabManagerLJLIIIL2.LJIILLIIL).contains(15)) {
            ((ArrayList) profileTabManagerLJLIIIL2.LJIILLIIL).remove((Object) 15);
        }
        ProfileTabManager profileTabManagerLJLIIIL3 = LJLIIIL();
        if (profileTabManagerLJLIIIL3 != null) {
            profileTabManagerLJLIIIL3.LJIJJ(user);
        }
        ProfileTabManager profileTabManagerLJLIIIL4 = LJLIIIL();
        profileTabManagerLJLIIIL4.getClass();
        profileTabManagerLJLIIIL4.LJJIII(user, profileTabManagerLJLIIIL4.LJJIIZ(user));
        LJLJJLL();
        LLFII(this.x, user);
        C10OK c10okLJJZZIII = LJJZZIII();
        if (c10okLJJZZIII != null) {
            c10okLJJZZIII.notifyDataSetChanged();
        }
        PandaTabLayout pandaTabLayout2 = (PandaTabLayout) LJJIJ(PandaTabLayout.class);
        if (pandaTabLayout2 != null) {
            pandaTabLayout2.LLIFFJFJJ(user);
        }
        C10OK c10okLJJZZIII2 = LJJZZIII();
        if ((c10okLJJZZIII2 instanceof LazyFragmentPagerAdapter) && c10okLJJZZIII2 != null) {
            C10OK c10okLJJZZIII3 = LJJZZIII();
            if (c10okLJJZZIII3 != null) {
                count = c10okLJJZZIII3.getCount();
            } else {
                count = 0;
            }
            C1062803yx c1062803yx4 = this.g;
            if (c1062803yx4 != null) {
                offscreenPageLimit = c1062803yx4.getOffscreenPageLimit();
            } else {
                offscreenPageLimit = 1;
            }
            if (count > offscreenPageLimit) {
                z = true;
            } else {
                z = false;
            }
            c10okLJJZZIII2.setShouldCheckAddBeforeDetach(z);
        }
        this.n = 0;
        ProfileTabManager profileTabManagerLJLIIIL5 = LJLIIIL();
        if (profileTabManagerLJLIIIL5 != null) {
            profileTabManagerLJLIIIL5.LJJ = true;
        }
        LJJLJLI(user);
        ProfileTabManager profileTabManagerLJLIIIL6 = LJLIIIL();
        if (profileTabManagerLJLIIIL6 != null) {
            profileTabManagerLJLIIIL6.LJJ = false;
        }
        LJLLJ();
        PandaTabLayout pandaTabLayout3 = (PandaTabLayout) LJJIJ(PandaTabLayout.class);
        if (pandaTabLayout3 != null) {
            pandaTabLayout3.LLFZ();
        }
        if (LJLLILLLL(user)) {
            LJLIIIL().replaceFragment(0, 8);
            InterfaceC19280110Oe interfaceC19280110OeLJII = LJLIIIL().LJII(8);
            if ((interfaceC19280110OeLJII instanceof C10S1) && (c10s1 = (C10S1) interfaceC19280110OeLJII) != null) {
                c10s1.NB();
                View viewVT = c10s1.vT();
                if (viewVT != null && c10uv2 != null && (helper = c10uv2.getHelper()) != null) {
                    helper.LIZ = viewVT;
                }
            }
        }
        C1062803yx c1062803yx5 = this.g;
        if (c1062803yx5 != null) {
            TimonTransmit.android_view_View_post(c1062803yx5, new Runnable() { // from class: X.10Sc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BasePandaFragment basePandaFragmentLJJJIL = this.a.LJJJIL();
                    if (basePandaFragmentLJJJIL != null && basePandaFragmentLJJJIL.isAdded()) {
                        C19353610gt.LIZJ("others_homepage").LJIILJJIL();
                    }
                }
            });
        }
        C19471010zp.LIZIZ.LJJIIJ(user);
    }

    public final void LLFII(int i, User user) {
        C10S1 c10s1;
        C1323980kRt helper;
        int i2 = this.w;
        if ((i2 & i) > 0) {
            return;
        }
        int i3 = i | i2;
        this.w = i3;
        int i4 = this.A;
        int awemeCount = 0;
        if ((i3 & i4) == i4) {
            C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
            User user2 = null;
            if (c19348710g6LJJJJLL != null) {
                user2 = c19348710g6LJJJJLL.LJJLL;
            }
            C10UV c10uv = LJLIIIL().LJIIL;
            if (LJLLILLLL(user2)) {
                LJLIIIL().replaceFragment(0, 8);
                InterfaceC19280110Oe interfaceC19280110OeLJII = LJLIIIL().LJII(8);
                if ((interfaceC19280110OeLJII instanceof C10S1) && (c10s1 = (C10S1) interfaceC19280110OeLJII) != null) {
                    c10s1.NB();
                    if (LJLIIIL().LJIJI(8) && c10uv != null && (helper = c10uv.getHelper()) != null) {
                        helper.LIZIZ = c10s1.Ki();
                    }
                }
                PandaTabLayout pandaTabLayout = (PandaTabLayout) LJJIJ(PandaTabLayout.class);
                if (pandaTabLayout != null) {
                    pandaTabLayout.LLIFFJFJJ(user2);
                }
            }
            PandaTabLayout pandaTabLayout2 = (PandaTabLayout) LJJIJ(PandaTabLayout.class);
            if (pandaTabLayout2 != null) {
                if (user != null) {
                    awemeCount = user.getAwemeCount();
                }
                pandaTabLayout2.LJJZ(awemeCount);
            }
        }
    }

    public final void LJLLL(int i, boolean z) {
        int count;
        User user;
        View viewLJJI;
        RecyclerView.LayoutManager layoutManager;
        View childAt;
        AbstractC19287710Rc abstractC19287710Rc;
        LJLIIIL().LJJ(i);
        if (i == 0) {
            if (LJLLI()) {
                MobClickHelper.onEvent(LJJIJIIJI(), "slide_left", "personal_homepage", 0L, 0L);
            }
        } else if (i < 4 && LJLLI()) {
            MobClickHelper.onEvent(LJJIJIIJI(), "slide_right", "personal_homepage", 0L, 0L);
        }
        C10OK c10okLJJZZIII = LJJZZIII();
        int i2 = 0;
        if (c10okLJJZZIII != null) {
            count = c10okLJJZZIII.getCount();
        } else {
            count = 0;
        }
        int i3 = 0;
        while (true) {
            boolean z2 = true;
            user = null;
            Fragment item = null;
            if (i3 >= count) {
                break;
            }
            C10OK c10okLJJZZIII2 = LJJZZIII();
            if (c10okLJJZZIII2 != null) {
                item = c10okLJJZZIII2.getItem(i3);
            }
            if ((item instanceof AbstractC19287710Rc) && (abstractC19287710Rc = (AbstractC19287710Rc) item) != null && abstractC19287710Rc.getFragmentManager() != null) {
                if (i3 != i) {
                    z2 = false;
                }
                abstractC19287710Rc.setUserVisibleHint(z2);
                abstractC19287710Rc.LLLLZLL();
            }
            i3++;
        }
        if (!z) {
            AbstractC19287710Rc abstractC19287710RcLJJZ = LJJZ();
            C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
            if (c19348710g6LJJJJLL != null) {
                user = c19348710g6LJJJJLL.LJJLL;
            }
            if ((abstractC19287710RcLJJZ instanceof InterfaceC1324000kRv) && (viewLJJI = abstractC19287710RcLJJZ.LJJI()) != null) {
                C10UV c10uv = LJLIIIL().LJIIL;
                if (LJLJL()) {
                    if (c10uv != null) {
                        c10uv.setCanScrollUp(true);
                        PandaProfilePagerInfo pandaProfilePagerInfo = (PandaProfilePagerInfo) LJJIJ(PandaProfilePagerInfo.class);
                        if (pandaProfilePagerInfo != null) {
                            i2 = pandaProfilePagerInfo.g;
                        }
                        c10uv.setMaxScrollHeight(i2);
                    }
                } else if (viewLJJI instanceof RecyclerView) {
                    RecyclerView recyclerView = (RecyclerView) viewLJJI;
                    if ((recyclerView.getChildCount() != 0 || LJLL() || C10SC.LIZ(user, false)) && (layoutManager = recyclerView.getLayoutManager()) != null && (childAt = layoutManager.getChildAt(recyclerView.getChildCount() - 1)) != null) {
                        int bottom = (childAt.getBottom() + LJLJI()) - UIUtils.getScreenHeight(LJJIJIIJI());
                        if (c10uv != null) {
                            c10uv.setMaxScrollHeight(bottom);
                        }
                        if (!LJJJLIIL() && !this.B && c10uv != null) {
                            c10uv.setCanScrollUp(false);
                        }
                    }
                } else if (viewLJJI instanceof InterfaceC1323950kRq) {
                    int bottom2 = (viewLJJI.getBottom() + LJLJI()) - UIUtils.getScreenHeight(LJJIJIIJI());
                    if (c10uv != null) {
                        c10uv.setMaxScrollHeight(bottom2);
                    }
                } else if (viewLJJI instanceof ScrollView) {
                    ViewGroup viewGroup = (ViewGroup) viewLJJI;
                    if (viewGroup.getChildCount() != 0 && !LJLL()) {
                        LJZL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, viewGroup.getChildCount() - 1));
                    }
                }
            }
        }
        LJZ();
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI != null && (!C10RI.LJIILIIL(LJJIJIIJI()))) {
            BasePandaFragment basePandaFragmentLJJJIL = LJJJIL();
            Intrinsics.checkNotNull(basePandaFragmentLJJJIL);
            PopViewManager.LJIIIIZZ(basePandaFragmentLJJJIL, new String[]{"ProfileUpdateReminderPopViewRegistry"}, new ALambdaS853S0100000_22(this, 770));
            C112K c112k = C112J.LIZJ;
            BasePandaFragment basePandaFragmentLJJJIL2 = LJJJIL();
            Intrinsics.checkNotNull(basePandaFragmentLJJJIL2);
            PopViewManager.LJIIJJI(C112K.LIZ(c112k, fragmentActivityLJJIJIIJI, basePandaFragmentLJJJIL2), OtherProfilePopViewTrigger.LIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b6  */
    @Override // X.C10TV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LJJJJZI(android.view.ViewGroup r9, androidx.fragment.app.FragmentActivity r10) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 684
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager.LJJJJZI(android.view.ViewGroup, androidx.fragment.app.FragmentActivity):android.view.View");
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLLLL(float r8, int r9, int r10) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager.LJLLLL(float, int, int):void");
    }
}
