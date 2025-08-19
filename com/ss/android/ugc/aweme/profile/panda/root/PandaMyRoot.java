package com.ss.android.ugc.aweme.profile.panda.root;

import X.AbstractC19287710Rc;
import X.AbstractC21647719h2;
import X.C00E3;
import X.C00EF;
import X.C020J;
import X.C098S;
import X.C0LNW;
import X.C0XNL;
import X.C0XZ3;
import X.C1062803yx;
import X.C10M6;
import X.C10OK;
import X.C10W6;
import X.C112J;
import X.C112K;
import X.C19295410Ub;
import X.C19347610fv;
import X.C195100iI;
import X.C19512111Fk;
import X.C2255181D8n;
import X.C2401111IsM;
import X.C565630M0g;
import X.C997103oM;
import X.InterfaceC19280110Oe;
import Y.AConsumerS116S0100000_29;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.utils.ProfileCollectGuideHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.ProfileEffectTabTrigger;
import com.ss.android.ugc.aweme.profile.ProfilePopViewTrigger;
import com.ss.android.ugc.aweme.profile.ProfilePopViewTriggerAfterOnce;
import com.ss.android.ugc.aweme.profile.model.ProfileStripePositionViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaProfileMyPager;
import com.ss.android.ugc.aweme.profile.preload.PreloadScene;
import com.ss.android.ugc.aweme.profile.preload.PreloadType;
import com.ss.android.ugc.aweme.profile.tab.ProfileTabManager;
import com.ss.android.ugc.aweme.profile.tab.entertainment.EntertainmentTabPopTrigger;
import com.ss.android.ugc.aweme.profile.tab.groupbuy.TabInfoApi;
import com.ss.android.ugc.aweme.profile.tab.smart.ProfileFavTabDataPreloadExp;
import com.ss.android.ugc.aweme.profile.tab.smart.ProfileTabDataPreloadHelper;
import com.ss.android.ugc.aweme.profile.tab.smart.SmartPredictError;
import com.ss.android.ugc.aweme.profile.ui.ProfileBottomTipView;
import com.ss.android.ugc.aweme.profile.ui.RefreshType;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileViewModel;
import com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.social.utils.PrivateTabManager;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import defpackage.v2;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PandaMyRoot extends PandaBaseRoot {
    public PandaProfileMyPager A;
    public MyProfileGuideWidget x;
    public boolean y;
    public final String u = "PandaMyRoot";
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 627));
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 586));
    public final Lazy z = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 626));

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.root.PandaBaseRoot
    public final int LJLI() {
        return R.layout.__res_0x7f0d2ab6;
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.root.PandaBaseRoot, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    @Override // X.C10TV
    public final String LJJIJIL() {
        return this.u;
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.root.PandaBaseRoot
    public final ViewPager LJJZZIII() {
        PandaProfileMyPager pandaProfileMyPager = this.A;
        if (pandaProfileMyPager != null) {
            return pandaProfileMyPager.i;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.root.PandaBaseRoot
    public final void onDestroy() {
        try {
            super.onDestroy();
            LJJJJIZL().LJFF();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.pan.roo.pan22", "odes", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LJLLI() {
        RelationService relationService = RelationService.INSTANCE;
        if (!relationService.abService().LJIJJ() || relationService.recommendService().LIZJ()) {
            C19347610fv c19347610fv = (C19347610fv) this.v.getValue();
            c19347610fv.getClass();
            C19512111Fk.LIZIZ.requestNewUserCount(c19347610fv.a, 1);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        ProfileViewModel profileViewModelLJIILL;
        Intent intent;
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        String stringExtra = null;
        if (fragmentActivityLJJIJIIJI != null && (intent = fragmentActivityLJJIJIIJI.getIntent()) != null) {
            stringExtra = intent.getStringExtra("token");
        }
        if (!TextUtils.equals(stringExtra, "") && stringExtra != null) {
            C2255181D8n c2255181D8n = C2255181D8n.LIZIZ;
            String curUserId = AccountProxyService.userService().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
            c2255181D8n.LJFF(stringExtra, curUserId);
        }
        User curUser = AccountProxyService.userService().getCurUser();
        this.n = curUser;
        if (curUser != null && (profileViewModelLJIILL = LJJIZ().LJIILL()) != null) {
            profileViewModelLJIILL.ol1(curUser);
        }
        if (LJJJLZIJ()) {
            LJJJJIZL().LJI();
        } else {
            LJJJJIZL().LIZ();
        }
    }

    @Override // X.InterfaceC1323930kRo
    public final boolean onScrollEnd() {
        int currentItem;
        Fragment item;
        if (this.y) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_homepage_slide_down", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.profile.panda.root.PandaMyRoot", "com.ss.android.ugc.aweme.profile.panda.root.PandaMyRoot", "onScrollEnd", "()Z", "0");
            this.y = false;
        }
        PandaProfileMyPager pandaProfileMyPager = this.A;
        if (pandaProfileMyPager != null && C2401111IsM.LIZIZ.LJJLIIIJLJLI()) {
            C1062803yx c1062803yx = pandaProfileMyPager.i;
            if (c1062803yx != null) {
                currentItem = c1062803yx.getCurrentItem();
                if (currentItem >= 0) {
                }
            } else {
                currentItem = 0;
            }
            C10OK c10okLJLIIIL = pandaProfileMyPager.LJLIIIL();
            if (c10okLJLIIIL != null && currentItem < c10okLJLIIIL.getCount()) {
                C10OK c10okLJLIIIL2 = pandaProfileMyPager.LJLIIIL();
                if (c10okLJLIIIL2 != null) {
                    item = c10okLJLIIIL2.getItem(currentItem);
                } else {
                    item = null;
                }
                if (item instanceof AbstractC19287710Rc) {
                    ((AbstractC19287710Rc) item).hh();
                }
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.root.PandaBaseRoot
    public final void LJLJJLL() {
        PandaProfileMyPager pandaProfileMyPager;
        FragmentActivity fragmentActivityLJJIJIIJI;
        String str;
        final Set set;
        if (!C00EF.LIZ || LJJJLZIJ()) {
            FragmentActivity fragmentActivityLJJIJIIJI2 = LJJIJIIJI();
            Bundle bundleLJJIJIIJIL = LJJIJIIJIL();
            if (bundleLJJIJIIJIL != null && (fragmentActivityLJJIJIIJI = LJJIJIIJI()) != null && LJJJLZIJ()) {
                AbstractC21647719h2.w.getClass();
                String str2 = C565630M0g.LIZ(fragmentActivityLJJIJIIJI).v;
                int iHashCode = str2.hashCode();
                if (iHashCode != -1289597002) {
                    if (iHashCode != 954925063) {
                        if (iHashCode == 1691937916 && str2.equals("homepage_hot")) {
                            str = "HOME";
                            bundleLJJIJIIJIL.putString("fromTab", str);
                            bundleLJJIJIIJIL.putString("toTab", "USER");
                        }
                    } else if (str2.equals("message")) {
                        str = "NOTIFICATION";
                        bundleLJJIJIIJIL.putString("fromTab", str);
                        bundleLJJIJIIJIL.putString("toTab", "USER");
                    }
                } else if (str2.equals("homepage_familiar")) {
                    str = "FAMILIAR";
                    bundleLJJIJIIJIL.putString("fromTab", str);
                    bundleLJJIJIIJIL.putString("toTab", "USER");
                }
            }
            BasePandaFragment basePandaFragmentLJJJIL = LJJJIL();
            ProfilePopViewTrigger profilePopViewTrigger = ProfilePopViewTrigger.LIZ;
            profilePopViewTrigger.getClass();
            PopViewManager.LJIIIIZZ(basePandaFragmentLJJJIL, new String[]{C0LNW.LIZ(profilePopViewTrigger)}, new ALambdaS869S0100000_38(bundleLJJIJIIJIL, 587));
            C112K c112k = C112J.LIZJ;
            Intrinsics.checkNotNull(fragmentActivityLJJIJIIJI2);
            if (!PopViewManager.LJIILL(C112K.LIZ(c112k, fragmentActivityLJJIJIIJI2, LJJJIL()), profilePopViewTrigger)) {
                BasePandaFragment basePandaFragmentLJJJIL2 = LJJJIL();
                ProfilePopViewTriggerAfterOnce profilePopViewTriggerAfterOnce = ProfilePopViewTriggerAfterOnce.LIZ;
                profilePopViewTriggerAfterOnce.getClass();
                PopViewManager.LJIIIIZZ(basePandaFragmentLJJJIL2, new String[]{C0LNW.LIZ(profilePopViewTriggerAfterOnce)}, new ALambdaS869S0100000_38(bundleLJJIJIIJIL, 588));
                PopViewManager.LJIIJJI(C112K.LIZ(c112k, fragmentActivityLJJIJIIJI2, LJJJIL()), profilePopViewTriggerAfterOnce);
            }
            User userLIZJ = C10W6.LIZJ();
            if (userLIZJ != null && userLIZJ.isEffectArtist() && (pandaProfileMyPager = this.A) != null && pandaProfileMyPager.XP0() == 4) {
                BasePandaFragment basePandaFragmentLJJJIL3 = LJJJIL();
                ProfileEffectTabTrigger profileEffectTabTrigger = ProfileEffectTabTrigger.LIZ;
                profileEffectTabTrigger.getClass();
                PopViewManager.LJIIIIZZ(basePandaFragmentLJJJIL3, new String[]{C0LNW.LIZ(profileEffectTabTrigger)}, new ALambdaS869S0100000_38(bundleLJJIJIIJIL, 589));
                PopViewManager.LJIILL(C112K.LIZ(c112k, fragmentActivityLJJIJIIJI2, LJJJIL()), profileEffectTabTrigger);
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(100);
        arrayList.add(Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT));
        MyProfileGuideWidget myProfileGuideWidget = this.x;
        if (myProfileGuideWidget != null) {
            myProfileGuideWidget.LJIIL(arrayList, RefreshType.NONE);
        }
        if (LJJJLZIJ()) {
            LJJJJIZL().LJI();
            if (LJJJLL() && C00E3.LIZ) {
                TabInfoApi.LIZ.getClass();
                TabInfoApi value = TabInfoApi.Companion.LIZIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                value.isAhead(String.valueOf(C997103oM.LIZ.LJIIIIZZ), AccountProxyService.userService().getCurUserId()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS116S0100000_29((Function1) AFLambdaS396S0000000_38.get$arr$(420), 105), new AConsumerS116S0100000_29((Function1) AFLambdaS383S0000000_25.get$arr$(492), 105));
            }
            if (LJJJLL()) {
                Lazy lazy = ProfileFavTabDataPreloadExp.LIZ;
                if (((Boolean) lazy.getValue()).booleanValue()) {
                    final LinkedHashSet linkedHashSet = new LinkedHashSet();
                    if (((Boolean) lazy.getValue()).booleanValue()) {
                        linkedHashSet.add(PreloadType.FAV);
                    }
                    Lazy lazy2 = ProfileTabDataPreloadHelper.LIZ;
                    Map<? extends String, ? extends Object> features = MapsKt__MapsKt.mapOf(TuplesKt.to("fav_count", Integer.valueOf(AccountProxyService.userService().getCurUser().getFavoritingCount())), TuplesKt.to("fav_tab_index", Integer.valueOf(LJL().LJIIJJI(2))), TuplesKt.to("collect_tab_index", Integer.valueOf(LJL().LJIIJJI(16))));
                    Intrinsics.checkNotNullParameter(features, "features");
                    Map<String, Set<PreloadType>> map = ProfileTabDataPreloadHelper.LIZIZ;
                    LinkedHashMap linkedHashMap = (LinkedHashMap) map;
                    if (linkedHashMap.get(ProfileTabDataPreloadHelper.LIZIZ().getUid()) == null) {
                        map.put(ProfileTabDataPreloadHelper.LIZIZ().getUid(), new LinkedHashSet());
                    }
                    if (!Intrinsics.areEqual(linkedHashMap.get(ProfileTabDataPreloadHelper.LIZIZ().getUid()), linkedHashSet) && (set = (Set) linkedHashMap.get(ProfileTabDataPreloadHelper.LIZIZ().getUid())) != null) {
                        SmartService service = SmartServiceManager.Companion.instance().getService("smart_profile_behavior_predict");
                        Boolean boolValueOf = null;
                        if (service != null && service.enable()) {
                            SmartInputData smartInputData = new SmartInputData(0, 1, null);
                            smartInputData.importantMap().putAll(features);
                            service.LJIIJJI(0L, smartInputData, new SmartService.Callback() { // from class: X.10mA
                                public final /* synthetic */ int LIZJ = 20;

                                @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                                public final void onSmartResult(SmartOutputData smartOutputData) {
                                    String str3;
                                    Object obj;
                                    Boolean boolValueOf2 = null;
                                    if (smartOutputData != null && smartOutputData.success()) {
                                        Set setMinus = SetsKt___SetsKt.minus((Set) linkedHashSet, (Iterable) set);
                                        ArrayList arrayList2 = new ArrayList();
                                        for (Object obj2 : setMinus) {
                                            Lazy lazy3 = ProfileTabDataPreloadHelper.LIZ;
                                            int i = C19386210m9.LIZ[((PreloadType) obj2).ordinal()];
                                            if (i != 1) {
                                                if (i != 2) {
                                                    str3 = "";
                                                } else {
                                                    str3 = "favorite_click_predict";
                                                }
                                            } else {
                                                str3 = "collect_click_predict";
                                            }
                                            SmartOutputData smartOutputDataLJI = smartOutputData.LJI(str3);
                                            if (smartOutputDataLJI != null) {
                                                obj = smartOutputDataLJI.LIZJ().get("label");
                                            } else {
                                                obj = null;
                                            }
                                            if (Intrinsics.areEqual(obj, "true")) {
                                                arrayList2.add(obj2);
                                            }
                                        }
                                        int i2 = this.LIZJ;
                                        Iterator it = arrayList2.iterator();
                                        while (it.hasNext()) {
                                            PreloadType preloadType = (PreloadType) it.next();
                                            ProfileTabDataPreloadHelper.LIZJ(preloadType);
                                            ((InterfaceC19386410mB) ProfileTabDataPreloadHelper.LIZ.getValue()).LJIIIIZZ(ProfileTabDataPreloadHelper.LIZIZ().getUid(), ProfileTabDataPreloadHelper.LIZIZ().getSecUid(), i2, PreloadScene.PROFILE, preloadType);
                                        }
                                        return;
                                    }
                                    C020J.LIZ(SmartPredictError.PredictFailed);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("onSmartResult: result:");
                                    sb.append(smartOutputData);
                                    sb.append(" result.success:");
                                    if (smartOutputData != null) {
                                        boolValueOf2 = Boolean.valueOf(smartOutputData.success());
                                    }
                                    sb.append(boolValueOf2);
                                    sb.append(' ');
                                    StringBuilderCache.release(sb);
                                }
                            });
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onSmartResult: service:");
                        sb.append(service);
                        sb.append(", service.enable:");
                        if (service != null) {
                            boolValueOf = Boolean.valueOf(service.enable());
                        }
                        sb.append(boolValueOf);
                        StringBuilderCache.release(sb);
                        C020J.LIZ(SmartPredictError.ServiceNotEnable);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        LJJJJIZL().LIZ();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJLL(this, view);
        } else {
            OperateMonitor.onClick(view, PandaMyRoot.class.getName());
            LJLL(this, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.root.PandaBaseRoot, X.C10TV
    public final void LJJJZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (!user.isCacheForProfile()) {
            ConcurrentHashMap<String, C10M6> concurrentHashMap = PrivateTabManager.LIZ;
            String uid = user.getUid();
            if (uid != null) {
                C10M6 c10m6 = new C10M6(user.privateCombine, user.publishTipsMoveUp, user.needPrivateAwemeCount);
                if (PrivateTabManager.LIZIZ == null) {
                    PrivateTabManager.LIZIZ = c10m6;
                }
                ConcurrentHashMap<String, C10M6> concurrentHashMap2 = PrivateTabManager.LIZ;
                if (concurrentHashMap2.get(uid) == null) {
                    concurrentHashMap2.put(uid, c10m6);
                }
            }
        }
        ProfileStripePositionViewModel.Companion companion = ProfileStripePositionViewModel.Companion;
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        companion.getClass();
        ProfileStripePositionViewModel profileStripePositionViewModelLIZIZ = ProfileStripePositionViewModel.Companion.LIZIZ(fragmentActivityLJJIJIIJI);
        if (profileStripePositionViewModelLIZIZ != null) {
            ConcurrentHashMap<String, C10M6> concurrentHashMap3 = PrivateTabManager.LIZ;
            C10M6 c10m6LIZ = PrivateTabManager.LIZ(AccountProxyService.userService().getCurUserId());
            boolean z = false;
            if (c10m6LIZ != null && c10m6LIZ.LIZIZ > 0) {
                z = true;
            }
            profileStripePositionViewModelLIZIZ.bl1(z);
        }
        super.LJJJZ(user);
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.root.PandaBaseRoot
    public final void LJLIL(boolean z) {
        PandaProfileMyPager pandaProfileMyPager = this.A;
        if (pandaProfileMyPager != null) {
            Iterator it = ((ArrayList) pandaProfileMyPager.LJLJJLL().LJIILL).iterator();
            while (it.hasNext()) {
                AbstractC19287710Rc abstractC19287710Rc = (AbstractC19287710Rc) it.next();
                if ((abstractC19287710Rc instanceof InterfaceC19280110Oe) && abstractC19287710Rc != null) {
                    abstractC19287710Rc.i1(z);
                }
            }
            if (z) {
                pandaProfileMyPager.LJLLLLLL();
                pandaProfileMyPager.LJZ();
            } else {
                pandaProfileMyPager.LJLLLL();
                ProfileTabManager profileTabManagerLJLJJLL = pandaProfileMyPager.LJLJJLL();
                int i = profileTabManagerLJLJJLL.LJ;
                String str = profileTabManagerLJLJJLL.LJIJJLI;
                if (str == null) {
                    str = profileTabManagerLJLJJLL.LJIJJ;
                }
                profileTabManagerLJLJJLL.LJIJJLI(i, str, true);
                ProfileCollectGuideHelper.LIZ.getClass();
                ProfileCollectGuideHelper.LIZJ();
                pandaProfileMyPager.q = System.currentTimeMillis();
            }
        }
        ((C19347610fv) this.v.getValue()).b.setValue(Boolean.valueOf(!z));
        if (!z) {
            LJLLI();
        }
        ProfileViewModel profileViewModelLJIILL = LJJIZ().LJIILL();
        if (profileViewModelLJIILL != null) {
            profileViewModelLJIILL.il1(z);
        }
        if (z) {
            FamiliarTabService.INSTANCE.getSocialSceneService().exitSocialScene("personal_homepage", 1);
        } else {
            FamiliarTabService.INSTANCE.getSocialSceneService().enterSocialScene("personal_homepage", 1);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        Boolean boolValueOf;
        FragmentActivity fragmentActivityLJJIJIIJI;
        PandaProfileMyPager pandaProfileMyPager = this.A;
        ProfileBottomTipView profileBottomTipViewLJIIJJI = null;
        if (pandaProfileMyPager != null) {
            boolValueOf = Boolean.valueOf(pandaProfileMyPager.LJLJJLL().LJJIFFI(i));
        } else {
            boolValueOf = null;
        }
        if (!C098S.LIZIZ(boolValueOf)) {
            return;
        }
        MyProfileGuideWidget myProfileGuideWidget = this.x;
        if (myProfileGuideWidget != null) {
            View[] viewArr = new View[2];
            viewArr[0] = myProfileGuideWidget.LIZIZ();
            MyProfileGuideWidget myProfileGuideWidget2 = this.x;
            if (myProfileGuideWidget2 != null) {
                profileBottomTipViewLJIIJJI = myProfileGuideWidget2.LJIIJJI();
            }
            viewArr[1] = profileBottomTipViewLJIIJJI;
            List<View> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) viewArr);
            PandaProfileMyPager pandaProfileMyPager2 = this.A;
            if (pandaProfileMyPager2 == null || pandaProfileMyPager2.XP0() != 10) {
                for (View view : listListOf) {
                    if (view != null && view.getVisibility() == 4) {
                        view.setVisibility(0);
                    }
                }
            }
        }
        PandaProfileMyPager pandaProfileMyPager3 = this.A;
        if (pandaProfileMyPager3 != null && pandaProfileMyPager3.XP0() == 37 && (fragmentActivityLJJIJIIJI = LJJIJIIJI()) != null) {
            PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, fragmentActivityLJJIJIIJI, LJJJIL()), EntertainmentTabPopTrigger.LIZ);
        }
    }

    @Override // X.InterfaceC1323930kRo
    public final void onScrolled(float f, float f2) {
        PandaProfileMyPager pandaProfileMyPager = this.A;
        if (pandaProfileMyPager != null && pandaProfileMyPager.isViewValid() && !((ArrayList) pandaProfileMyPager.LJLJJLL().LJIILL).isEmpty()) {
            pandaProfileMyPager.oc1();
        }
    }

    public static void LJLL(PandaMyRoot pandaMyRoot, View view) {
        String simpleName;
        pandaMyRoot.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(pandaMyRoot.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.roo.pan22", "com_ss_android_ugc_aweme_profile_panda_root_PandaMyRoot_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.root.PandaBaseRoot
    public final void LJLJI(float f, int i, int i2) {
        if (!isViewValid()) {
            return;
        }
        boolean z = true;
        if (i < 0) {
            this.y = true;
            return;
        }
        float f2 = 1 - f;
        C19295410Ub c19295410Ub = (C19295410Ub) LJJIJ(C19295410Ub.class);
        if (c19295410Ub != null) {
            c19295410Ub.LJLI(f2);
        }
        if (C195100iI.LIZ) {
            if (!LJJJLZIJ()) {
                return;
            }
            if (f2 >= 0.75d) {
                z = false;
            }
            C0XZ3.LIZIZ(LJJIJIIJI(), z);
            return;
        }
        if (f2 >= 0.75d) {
            z = false;
        }
        C0XZ3.LIZIZ(LJJIJIIJI(), z);
    }
}
