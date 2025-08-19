package com.ss.android.ugc.aweme.profile.tab.tabimpl;

import X.AbstractC19287710Rc;
import X.C2262301DZx;
import X.C817760Vvn;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.experiment.PostTabWeakRefreshExperiment;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.profile.event.ProfileTabMergeEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.adapter.HotsoonDraftEntranceManager;
import com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.MediaMixListViewHolder;
import com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListClickComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListEventComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListMonitorComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListScrollComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabRootContainerComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.my.PostTabListActionMyComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.my.PostTabListRVMyComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common.PostEffectManagementComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common.PostSmartLoadComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common.PostTabNetworkOptComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common.PostTabPreloadOptComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common.PostTabProfileShareComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostDraftComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostEmptyGuideComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabCombineMixListMyComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabMixMyComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabPublishGuideComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabSerialStyleComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabShootMyComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabStoryComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabTopGuideMyComponent;
import com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabManager;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener;
import com.ss.android.ugc.aweme.profile.widget.record.ShowCountRecordManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes33.dex */
public final class AwemePublicTab implements IProfileTab {
    public static volatile AwemePublicTab LIZ;

    public static AwemePublicTab LIZ() {
        if (LIZ == null) {
            synchronized (AwemePublicTab.class) {
                if (LIZ == null) {
                    LIZ = new AwemePublicTab();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final boolean isProfileTabV3() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final boolean shouldAddWhenInit(User user, IProfileTabManager profileTabManager) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(profileTabManager, "profileTabManager");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final int tabType() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final AbstractC19287710Rc createFragment(IProfileTabManager profileTabManager) {
        Intrinsics.checkNotNullParameter(profileTabManager, "profileTabManager");
        if (profileTabManager.isMyProfile()) {
            return new PostTabFragment2() { // from class: X.1DZy
                public final List<C2081007yn> I = new ArrayList();

                @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2, X.AbstractC2262411Da8, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneFullName() {
                    return "com/ss/android/ugc/aweme/profile/tab2/post_tab/PostTabMyFragment";
                }

                @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2, X.AbstractC2262411Da8, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneSimpleName() {
                    return "PostTabMyFragment";
                }

                @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
                public final void cN() {
                    gz0();
                }

                @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2, X.AbstractC19287710Rc
                public final void hh() {
                    KV().LJIIIIZZ();
                }

                @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2
                public final C2244751Cmk IV() {
                    return new C2244751Cmk(new C1DZ8() { // from class: X.1Da6
                        /* JADX WARN: Type inference failed for: r0v24, types: [T, kotlin.Unit] */
                        @Override // X.C1DZ8, X.AbstractC2244771Cmm
                        public final void LIZ(Fragment fragment) {
                            Intrinsics.checkNotNullParameter(fragment, "fragment");
                            super.LIZ(fragment);
                            if (C11JL.LIZ()) {
                                PostTabRootContainerComponent postTabRootContainerComponent = new PostTabRootContainerComponent();
                                C788130Up6.LIZ.getClass();
                                C788130Up6.LIZ(InterfaceC2263331Dbc.class, postTabRootContainerComponent, fragment);
                                LIZJ(postTabRootContainerComponent);
                            }
                            PostTabListRVMyComponent postTabListRVMyComponent = new PostTabListRVMyComponent();
                            C788130Up6 c788130Up6 = C788130Up6.LIZ;
                            c788130Up6.getClass();
                            C788130Up6.LIZ(InterfaceC2262521DaJ.class, postTabListRVMyComponent, fragment);
                            LIZJ(postTabListRVMyComponent);
                            PostTabListActionMyComponent postTabListActionMyComponent = new PostTabListActionMyComponent();
                            c788130Up6.getClass();
                            C788130Up6.LIZ(InterfaceC2263171DbM.class, postTabListActionMyComponent, fragment);
                            LIZJ(postTabListActionMyComponent);
                            PostTabListScrollComponent postTabListScrollComponent = new PostTabListScrollComponent();
                            c788130Up6.getClass();
                            C788130Up6.LIZ(InterfaceC2262851Daq.class, postTabListScrollComponent, fragment);
                            LIZJ(postTabListScrollComponent);
                            PostTabListClickComponent postTabListClickComponent = new PostTabListClickComponent();
                            c788130Up6.getClass();
                            C788130Up6.LIZ(InterfaceC2263541Dbx.class, postTabListClickComponent, fragment);
                            LIZJ(postTabListClickComponent);
                            LIZJ(new PostTabListEventComponent());
                            PostTabListMonitorComponent postTabListMonitorComponent = new PostTabListMonitorComponent();
                            c788130Up6.getClass();
                            C788130Up6.LIZ(InterfaceC2263251DbU.class, postTabListMonitorComponent, fragment);
                            LIZJ(postTabListMonitorComponent);
                            PostTabPreloadOptComponent postTabPreloadOptComponent = new PostTabPreloadOptComponent();
                            c788130Up6.getClass();
                            C788130Up6.LIZ(InterfaceC2263351Dbe.class, postTabPreloadOptComponent, fragment);
                            LIZJ(postTabPreloadOptComponent);
                            PostTabNetworkOptComponent postTabNetworkOptComponent = new PostTabNetworkOptComponent();
                            c788130Up6.getClass();
                            C788130Up6.LIZ(InterfaceC2263591Dc2.class, postTabNetworkOptComponent, fragment);
                            LIZJ(postTabNetworkOptComponent);
                            LIZJ(new PostSmartLoadComponent());
                            PostEffectManagementComponent postEffectManagementComponent = new PostEffectManagementComponent();
                            c788130Up6.getClass();
                            C788130Up6.LIZ(InterfaceC2263581Dc1.class, postEffectManagementComponent, fragment);
                            LIZJ(postEffectManagementComponent);
                            PostTabProfileShareComponent postTabProfileShareComponent = new PostTabProfileShareComponent();
                            c788130Up6.getClass();
                            C788130Up6.LIZ(InterfaceC2263131DbI.class, postTabProfileShareComponent, fragment);
                            LIZJ(postTabProfileShareComponent);
                            PostTabShootMyComponent postTabShootMyComponent = new PostTabShootMyComponent();
                            c788130Up6.getClass();
                            C788130Up6.LIZ(InterfaceC2263551Dby.class, postTabShootMyComponent, fragment);
                            LIZJ(postTabShootMyComponent);
                            PostTabTopGuideMyComponent postTabTopGuideMyComponent = new PostTabTopGuideMyComponent();
                            c788130Up6.getClass();
                            C788130Up6.LIZ(InterfaceC2263481Dbr.class, postTabTopGuideMyComponent, fragment);
                            LIZJ(postTabTopGuideMyComponent);
                            PostEmptyGuideComponent postEmptyGuideComponent = new PostEmptyGuideComponent();
                            c788130Up6.getClass();
                            C788130Up6.LIZ(C10XG.class, postEmptyGuideComponent, fragment);
                            LIZJ(postEmptyGuideComponent);
                            PostDraftComponent postDraftComponent = new PostDraftComponent();
                            c788130Up6.getClass();
                            C788130Up6.LIZ(InterfaceC19509511Ek.class, postDraftComponent, fragment);
                            LIZJ(postDraftComponent);
                            PostTabMixMyComponent postTabMixMyComponent = new PostTabMixMyComponent();
                            c788130Up6.getClass();
                            C788130Up6.LIZ(InterfaceC2263461Dbp.class, postTabMixMyComponent, fragment);
                            LIZJ(postTabMixMyComponent);
                            PostTabPublishGuideComponent postTabPublishGuideComponent = new PostTabPublishGuideComponent();
                            c788130Up6.getClass();
                            C788130Up6.LIZ(InterfaceC19501011Bd.class, postTabPublishGuideComponent, fragment);
                            LIZJ(postTabPublishGuideComponent);
                            PostTabSerialStyleComponent postTabSerialStyleComponent = new PostTabSerialStyleComponent();
                            c788130Up6.getClass();
                            C788130Up6.LIZ(InterfaceC2262161DZj.class, postTabSerialStyleComponent, fragment);
                            LIZJ(postTabSerialStyleComponent);
                            CallScope callScope = new CallScope();
                            AwemePaasTargetUtilsKt.getCurrentAppTarget();
                            if (!callScope.getHasMatched()) {
                                callScope.getCallResult().value = Unit.INSTANCE;
                            }
                            callScope.getCallResult();
                            PostTabCombineMixListMyComponent postTabCombineMixListMyComponent = new PostTabCombineMixListMyComponent();
                            c788130Up6.getClass();
                            C788130Up6.LIZ(C1DZX.class, postTabCombineMixListMyComponent, fragment);
                            LIZJ(postTabCombineMixListMyComponent);
                            if (C11JL.LIZ()) {
                                LIZJ(new PostTabStoryComponent());
                            }
                        }
                    });
                }

                @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2, X.InterfaceC19289810Rx
                public final void r10() {
                    InterfaceC2263481Dbr interfaceC2263481Dbr = (InterfaceC2263481Dbr) uV(InterfaceC2263481Dbr.class);
                    if (interfaceC2263481Dbr != null) {
                        interfaceC2263481Dbr.Fw();
                    }
                }

                @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2, X.InterfaceC19289810Rx
                public final boolean P3() {
                    Boolean boolValueOf;
                    InterfaceC2263481Dbr interfaceC2263481Dbr = (InterfaceC2263481Dbr) uV(InterfaceC2263481Dbr.class);
                    if (interfaceC2263481Dbr != null) {
                        boolValueOf = Boolean.valueOf(interfaceC2263481Dbr.P3());
                    } else {
                        boolValueOf = null;
                    }
                    return C098S.LIZIZ(boolValueOf);
                }

                @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                public final void onDestroyView() {
                    super.onDestroyView();
                    if (SM0(false)) {
                        return;
                    }
                    Lazy<HotsoonDraftEntranceManager> lazy = HotsoonDraftEntranceManager.LIZIZ;
                    C2252491CzE.LIZ().LIZLLL(this);
                }

                @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2, X.AbstractC19287710Rc
                public final int j7() {
                    int scrollHeight;
                    int iJ7;
                    InterfaceC19509511Ek interfaceC19509511Ek = (InterfaceC19509511Ek) uV(InterfaceC19509511Ek.class);
                    if (interfaceC19509511Ek != null && (iJ7 = interfaceC19509511Ek.j7()) > 0) {
                        return iJ7;
                    }
                    C10XG c10xg = (C10XG) uV(C10XG.class);
                    if (c10xg != null && (scrollHeight = c10xg.getScrollHeight()) > 0) {
                        return scrollHeight;
                    }
                    return this.q - this.f11873t.LIZIZ;
                }

                @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                public final void onResume() {
                    PostAwemeModel postAwemeModel;
                    super.onResume();
                    if (!SM0(false) && !((ArrayList) this.I).isEmpty() && (postAwemeModel = this.v.a) != null) {
                        List<Aweme> items = postAwemeModel.getItems();
                        if (items != null) {
                            for (Aweme aweme : items) {
                                if (C21629519e6.LJIILLIIL(aweme) && FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIIIZZ("personal_homepage")) {
                                    String aid = aweme.getAid();
                                    Intrinsics.checkNotNull(aid);
                                    if (!StringsKt__StringsKt.contains$default((CharSequence) aid, (CharSequence) "story_", false, 2, (Object) null)) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("story_");
                                        sb.append(aweme.getAid());
                                        aweme.setAid(StringBuilderCache.release(sb));
                                    }
                                }
                            }
                        }
                        int size = ((ArrayList) this.I).size();
                        for (int i = 0; i < size; i++) {
                            C2081007yn c2081007yn = (C2081007yn) ((ArrayList) this.I).get(i);
                            Aweme aweme2 = c2081007yn.LIZIZ;
                            if (aweme2 != null) {
                                postAwemeModel.LJIILL(aweme2, this.s.LIZIZ);
                                boolean zLJIJJ = postAwemeModel.LJIJJ(aweme2, c2081007yn.LIZJ, null);
                                boolean zLJJIIZI = postAwemeModel.LJJIIZI(aweme2, false);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(" StoryWrappedAwemeId: ");
                                sb2.append((String) null);
                                sb2.append("awemeId: ");
                                sb2.append(aweme2.getAid());
                                sb2.append(" delete: ");
                                sb2.append(zLJIJJ);
                                sb2.append(" insert: ");
                                sb2.append(zLJJIIZI);
                                StringBuilderCache.release(sb2);
                            } else {
                                return;
                            }
                        }
                        ((ArrayList) this.I).clear();
                    }
                }

                @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2, X.AbstractC19287710Rc, X.InterfaceC19280110Oe
                public final void W(User user) {
                    setUser(user);
                }

                @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2
                public final boolean SM0(boolean z) {
                    return C11JL.LIZ();
                }

                @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                public final void onCreate(Bundle bundle) {
                    ShowCountRecordManager.LIZLLL();
                    super.onCreate(bundle);
                }

                @Override // X.AbstractC19287710Rc
                public final void LLZZZZ(int i) {
                    MobClickHelper.onEvent(getActivity(), "slide_left", "personal_homepage", 0L, 0L);
                }

                @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
                public final void i1(boolean z) {
                    gz0();
                    Worker.postMain(new Runnable() { // from class: X.1DZk
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C2262311DZy c2262311DZy = this.a;
                            c2262311DZy.getClass();
                            User curUser = AccountProxyService.userService().getCurUser();
                            C19290810Sh c19290810ShLIZIZ = C19287610Rb.LIZIZ(c2262311DZy);
                            if (c19290810ShLIZIZ != null) {
                                MyPandaFragment myPandaFragment = c19290810ShLIZIZ.c;
                                int size = 0;
                                if (myPandaFragment != null && myPandaFragment.isAdded()) {
                                    PostAwemeModel postAwemeModel = c2262311DZy.v.a;
                                    if (postAwemeModel != null && postAwemeModel.getItems() != null) {
                                        size = postAwemeModel.getItems().size();
                                    }
                                    if (curUser != null && curUser.getAwemeCount() != size && curUser.getAwemeCount() < 20) {
                                        EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
                                        eventJsonBuilder.addValuePair("post_list_size", String.valueOf(size));
                                        eventJsonBuilder.addValuePair("user_aweme_count", String.valueOf(curUser.getAwemeCount()));
                                        TerminalMonitor.monitorCommonLog("aweme_post_display_unnormal_log", eventJsonBuilder.build());
                                    }
                                }
                            }
                        }
                    }, 1000);
                }

                @Override // X.AbstractC19287710Rc
                public final boolean AV(int i) {
                    C2262321DZz c2262321DZzKV = KV();
                    c2262321DZzKV.getClass();
                    InterfaceC2262851Daq interfaceC2262851Daq = (InterfaceC2262851Daq) c2262321DZzKV.LIZ(InterfaceC2262851Daq.class);
                    if (interfaceC2262851Daq != null) {
                        interfaceC2262851Daq.q21();
                        return true;
                    }
                    return true;
                }

                @Override // X.AbstractC19287710Rc
                public final void zV(Boolean bool) {
                    bool.booleanValue();
                    InterfaceC2263451Dbo interfaceC2263451Dbo = (InterfaceC2263451Dbo) uV(InterfaceC2263451Dbo.class);
                    if (interfaceC2263451Dbo != null) {
                        interfaceC2263451Dbo.SW0();
                    }
                }

                @Subscribe(threadMode = ThreadMode.MAIN)
                public final void onStoryAwemeExchangeEvent(C2081007yn event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    PandaLog.LIZLLL("PostTabFragment2TAG", "onStoryAwemeExchangeEvent()");
                    if (this.z && event.LIZIZ != null && !((ArrayList) this.I).contains(event)) {
                        ((ArrayList) this.I).add(event);
                    }
                }

                @Subscribe(threadMode = ThreadMode.MAIN)
                public final void onTabMerged(ProfileTabMergeEvent event) {
                    PostAwemeAdapter postAwemeAdapterJV;
                    MediaMixListViewHolder mediaMixListViewHolder;
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event.LIZ == 10 && event.LIZIZ == ProfileTabMergeEvent.EventType.LANDING && (postAwemeAdapterJV = JV()) != null && (mediaMixListViewHolder = postAwemeAdapterJV.S) != null) {
                        mediaMixListViewHolder.h.scrollToPosition(0);
                    }
                }

                @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
                public final void setUserVisibleHint(boolean z) {
                    boolean userVisibleHint = getUserVisibleHint();
                    super.setUserVisibleHint(z);
                    if (!SM0(false) && z) {
                        if (this.z && !userVisibleHint) {
                            Lazy<HotsoonDraftEntranceManager> lazy = HotsoonDraftEntranceManager.LIZIZ;
                            C2252491CzE.LIZ().LIZJ(this);
                        }
                        Task.call(new Callable() { // from class: com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabMyFragment$mobDrafEntranceShow$1
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                return ServiceManagerExt.loadPlugin("m.l.plugin.tools_plugin", null).then(AFLambdaS365S0000000_12.get$arr$(611));
                            }
                        }, Task.BACKGROUND_EXECUTOR);
                    }
                }

                @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
                public final void fe(C19290510Se c19290510Se) {
                    int i;
                    if (Intrinsics.areEqual(this, c19290510Se.LIZIZ) && getUserVisibleHint()) {
                        CrashlyticsWrapper.log(3, "MyProfileFragment", "refresh post list on visible");
                        C2262321DZz c2262321DZzKV = KV();
                        if (c2262321DZzKV.a.g) {
                            Boolean boolValueOf = null;
                            if (c2262321DZzKV.LIZIZ().LJJIFFI != null) {
                                InterfaceC2263341Dbd interfaceC2263341Dbd = (InterfaceC2263341Dbd) c2262321DZzKV.LIZ(InterfaceC2263341Dbd.class);
                                if (interfaceC2263341Dbd != null) {
                                    interfaceC2263341Dbd.aF();
                                }
                                c2262321DZzKV.LIZIZ().LJJIFFI = null;
                            }
                            if (!c2262321DZzKV.LIZIZ().LJJI && (i = PostTabWeakRefreshExperiment.LIZJ) > 0) {
                                AbsPostAwemeModel absPostAwemeModelLIZLLL = c2262321DZzKV.LIZLLL();
                                if (absPostAwemeModelLIZLLL != null) {
                                    boolValueOf = Boolean.valueOf(absPostAwemeModelLIZLLL.isDataEmpty());
                                }
                                if (!C098S.LIZIZ(boolValueOf) && (System.currentTimeMillis() - c2262321DZzKV.LIZIZ().LJJ) / 1000 < i) {
                                    c2262321DZzKV.a.v.LIZ();
                                    return;
                                }
                            }
                            c2262321DZzKV.LLIFFJFJJ();
                            c2262321DZzKV.LJIIJ();
                            c2262321DZzKV.LIZIZ().LJJI = false;
                        }
                    }
                }

                @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2, com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener
                public final void V0(boolean z, IProfileTabVisibleListener.VisibleChangeType changeType) {
                    Intrinsics.checkNotNullParameter(changeType, "changeType");
                    super.V0(z, changeType);
                    if (z) {
                        if (this.u.LJJIII && C2319041FjH.LIZIZ.LJIIJ()) {
                            tryRefreshList();
                            this.u.LJJIII = false;
                        } else {
                            InterfaceC2263251DbU interfaceC2263251DbU = (InterfaceC2263251DbU) uV(InterfaceC2263251DbU.class);
                            if (interfaceC2263251DbU != null) {
                                interfaceC2263251DbU.yN0();
                            }
                        }
                    }
                    InterfaceC2263451Dbo interfaceC2263451Dbo = (InterfaceC2263451Dbo) uV(InterfaceC2263451Dbo.class);
                    if (interfaceC2263451Dbo != null) {
                        interfaceC2263451Dbo.V0(z, changeType);
                    }
                }

                @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
                public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    if (SM0(false)) {
                        return super.onCreateView(inflater, viewGroup, bundle);
                    }
                    View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
                    if (viewOnCreateView != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.y_j_res_0x7f0aa505);
                    }
                    Lazy<HotsoonDraftEntranceManager> lazy = HotsoonDraftEntranceManager.LIZIZ;
                    HotsoonDraftEntranceManager hotsoonDraftEntranceManagerLIZ = C2252491CzE.LIZ();
                    Intrinsics.checkNotNull(viewOnCreateView);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.y_p_res_0x7f0aa50b);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    hotsoonDraftEntranceManagerLIZ.LIZ(this, (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    return viewOnCreateView;
                }

                @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2, X.AbstractC2262411Da8, X.AbstractC19287710Rc
                public final void vV(C10P5 data, boolean z, int i) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    super.vV(data, z, i);
                    if (z) {
                        C2261691DXo c2261691DXo = C2261691DXo.LIZ;
                        String curUserId = AccountProxyService.userService().getCurUserId();
                        String curSecUserId = AccountProxyService.userService().getCurSecUserId();
                        Bundle bundle = new Bundle();
                        c2261691DXo.getClass();
                        C2261691DXo.LJIIL(this, i, curUserId, curSecUserId, true, bundle);
                        this.u.LJII = data.LIZJ;
                        this.z = true;
                        int i2 = C14HE.LJIIL;
                        C14HE c14he = C920003bv.LIZ;
                        FragmentActivity activity = getActivity();
                        c14he.getClass();
                        this.f11873t.LIZIZ = C14HE.LJ(activity);
                        if (NetworkStateManager.getInstance().LIZ()) {
                            if (Keva.getRepo("keva_repo_profile_component").getBoolean(C08RA.LIZ("post_tab_has_cache_file"), false)) {
                                PandaLog.LIZLLL("PostTabFragment2TAG", "tryRefreshListFromCreate() hasCache true");
                            } else {
                                PandaLog.LIZLLL("PostTabFragment2TAG", "tryRefreshListFromCreate() hasCache false");
                                C19290810Sh c19290810ShLIZIZ = C19287610Rb.LIZIZ(this);
                                if (c19290810ShLIZIZ != null && c19290810ShLIZIZ.C40(0) == 0) {
                                    this.u.LJIL = true;
                                    if (TextUtils.isEmpty(this.s.LIZIZ)) {
                                        this.s.LIZIZ = AccountProxyService.userService().getCurUserId();
                                    }
                                    if (TextUtils.isEmpty(this.s.LIZJ)) {
                                        this.s.LIZJ = AccountProxyService.userService().getCurSecUserId();
                                    }
                                    if (SM0(false)) {
                                        this.E = KV();
                                        this.F = KV().b;
                                    } else {
                                        this.C = new C2262331Da0(KV(), this);
                                    }
                                    initPresenter();
                                    C2262751Dag c2262751Dag = new C2262751Dag();
                                    c2262751Dag.LIZ = 0;
                                    c2262751Dag.LIZIZ = 1;
                                    c2262751Dag.LIZJ = false;
                                    C19361310i8 c19361310i8LIZ = c2262751Dag.LIZ();
                                    C19293210Tf.LIZ(this, this.z).LJIIL(c19361310i8LIZ);
                                    C19361010i5 c19361010i5LIZ = C19348110g0.LIZ(this.z);
                                    if (c19361010i5LIZ != null) {
                                        c19361010i5LIZ.LJII(c19361310i8LIZ);
                                    }
                                    this.v.LIZJ("");
                                    if (this.z) {
                                        C566650M4e.LIZJ(0, 0, false);
                                    }
                                    C566650M4e.LIZ(0, this.s.LIZIZ);
                                    C14F6.LJ(0, android.R.bool.config_showDefaultEmergency, this.z);
                                    C2262381Da5 c2262381Da5 = this.u;
                                    c2262381Da5.LIZJ = false;
                                    c2262381Da5.LJ = false;
                                }
                            }
                        }
                    }
                    this.w = data.LJIJI;
                    this.d = data.LIZLLL;
                    boolean z2 = data.LJ;
                    this.c = z2;
                    C2262381Da5 c2262381Da52 = this.u;
                    c2262381Da52.LIZ = z2;
                    c2262381Da52.LJIIZILJ = data.LJIIL;
                }
            };
        }
        return new C2262301DZx();
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final String tabName(User user) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(user, "user");
        String string = C817760Vvn.LJ().getString(R.string.__res_0x7f11b8da);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
