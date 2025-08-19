package com.ss.android.ugc.aweme.following.ui;

import X.AnonymousClass1164;
import X.C019C;
import X.C08CP;
import X.C0BDH;
import X.C0XNL;
import X.C1065250dia;
import X.C10W6;
import X.C112J;
import X.C112K;
import X.C1220130hkO;
import X.C1321460kNp;
import X.C19306410Yh;
import X.C19362310iI;
import X.C19391710n2;
import X.C19454010x5;
import X.C19454110x6;
import X.C19454210x7;
import X.C19454310x8;
import X.C19454510xA;
import X.C1DCZ;
import X.C1HGI;
import X.C3193015o;
import X.C509360JrX;
import X.C556160Lkp;
import X.InterfaceC1229990i0I;
import X.InterfaceC1323930kRo;
import X.InterfaceC19394510nU;
import Y.AObjectS175S0100000_38;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bizlogic.trigger.EnterSelfFansPageTrigger;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.scrollablelayout.ScrollableLayout;
import com.ss.android.ugc.aweme.friends.trigger.FriendsListPageSelectedTrigger;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.FansManagerServiceImpl;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes33.dex */
public final class FollowRelationTabFragment extends AmeBaseFragment implements InterfaceC1323930kRo, ViewPager.OnPageChangeListener, View.OnClickListener {
    public C0BDH d;
    public C19454310x8 l;

    /* renamed from: m, reason: collision with root package name */
    public String f10228m;
    public Map<Integer, View> c = new LinkedHashMap();
    public final C19454210x7 e = new C19454210x7(0);
    public boolean f = true;
    public final List<Fragment> g = new ArrayList();
    public final List<String> h = new ArrayList();
    public final List<String> j = new ArrayList();
    public int k = -1;
    public final Lazy n = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, 259));
    public final CoroutineScope o = CoroutineScopeKt.MainScope();

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/following/ui/FollowRelationTabFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FollowRelationTabFragment";
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // X.InterfaceC1323930kRo
    public final void onScroll(int i, int i2) {
    }

    @Override // X.InterfaceC1323930kRo
    public final boolean onScrollEnd() {
        return false;
    }

    @Override // X.InterfaceC1323930kRo
    public final void onScrolled(float f, float f2) {
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        updateTitle();
    }

    public final C19454010x5 FV() {
        return (C19454010x5) this.n.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        C19454310x8 c19454310x8 = this.l;
        if (c19454310x8 != null) {
            c19454310x8.LIZIZ = System.currentTimeMillis();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        C19454310x8 c19454310x8 = this.l;
        if (c19454310x8 != null) {
            c19454310x8.LIZ();
        }
    }

    public final boolean vV() {
        if (C3193015o.LIZ() && this.e.LIZJ) {
            return true;
        }
        return false;
    }

    public final String AV() {
        if (vV()) {
            String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11333a);
            Intrinsics.checkNotNull(string);
            return string;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11333a));
        sb.append(' ');
        sb.append(C1HGI.LIZ(this.e.LJI));
        return StringBuilderCache.release(sb);
    }

    public final String BV() {
        String str;
        if (!this.e.LIZJ && (str = this.f10228m) != null && str.length() > 0) {
            String str2 = this.f10228m;
            if (str2 == null) {
                return "";
            }
            return str2;
        }
        return FansManagerServiceImpl.INSTANCE.getDisplayFansCount(r4.LJFF, this.e.LIZ, false);
    }

    public final String CV() {
        if (vV()) {
            String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1132a4);
            Intrinsics.checkNotNull(string);
            return string;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1132a4));
        sb.append(' ');
        sb.append(BV());
        return StringBuilderCache.release(sb);
    }

    public final String EV() {
        if (vV()) {
            String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1132b1);
            Intrinsics.checkNotNull(string);
            return string;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1132b1));
        sb.append(' ');
        sb.append(C1HGI.LIZ(this.e.LJ));
        return StringBuilderCache.release(sb);
    }

    public final User getUser() {
        String uid;
        C19454210x7 c19454210x7 = this.e;
        if (c19454210x7.LIZJ) {
            return AccountProxyService.userService().getCurUser();
        }
        String str = c19454210x7.LIZ;
        User user = C1321460kNp.LIZLLL;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (!TextUtils.equals(str, uid)) {
            return null;
        }
        return C1321460kNp.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        String str;
        int i;
        super.onDestroy();
        C19454110x6 c19454110x6 = FV().g;
        Set<String> setKeySet = c19454110x6.LIZ.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            C19454510xA c19454510xA = c19454110x6.LIZ.get(it.next());
            if (c19454510xA != null && c19454510xA.LIZ) {
                if (c19454110x6.LIZIZ.equals(c19454510xA.LIZIZ)) {
                    str = "follow_cnt";
                } else {
                    str = "follower_cnt";
                }
                if (c19454110x6.LIZIZ.equals(c19454510xA.LIZIZ)) {
                    i = c19454510xA.LJ;
                } else {
                    i = c19454510xA.LJFF;
                }
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("tab_name", c19454510xA.LIZIZ);
                eventMapBuilder.appendParam("is_self", Boolean.valueOf(c19454510xA.LIZJ));
                eventMapBuilder.appendParam("source_type", c19454510xA.LIZLLL);
                eventMapBuilder.appendParam(str, i);
                eventMapBuilder.appendParam("page_num", c19454510xA.LJI);
                eventMapBuilder.appendParam("consume_cnt", c19454510xA.LJII);
                eventMapBuilder.appendParam("from_user_id", c19454510xA.LJIIIIZZ);
                eventMapBuilder.appendParam("to_user_id", c19454510xA.LJIIIZ);
                eventMapBuilder.appendParam("time", c19454510xA.LJIIJ);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("relation_list_consume_info", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.following.RecordRelationListConsumeInfo", "com.ss.android.ugc.aweme.following.RecordRelationListConsumeInfo", "mobTabConsumeInfo", "(Lcom/ss/android/ugc/aweme/following/RelationListConsumeInfo;)V", "0");
            }
        }
        CoroutineScopeKt.cancel$default(this.o, null, 1, null);
    }

    public final void updateTitle() {
        View customView;
        View customView2;
        View customView3;
        View customView4;
        View customView5;
        View customView6;
        DuxTabLayout.Tab tabLJIIJ;
        DuxTabLayout.Tab tabLJIIJ2;
        DuxTabLayout.Tab tabLJIIJ3;
        DuxTabLayout.Tab tabLJIIJ4;
        TextView textView;
        DuxTabLayout.Tab tabLJIIJ5;
        TextView textView2;
        DuxTabLayout.Tab tabLJIIJ6;
        TextView textView3;
        DuxTabLayout.Tab tabLJIIJ7;
        DuxTabLayout duxTabLayout = (DuxTabLayout) _$_findCachedViewById(R.id.wn6);
        if (duxTabLayout != null && (tabLJIIJ7 = duxTabLayout.LJIIJ(((ArrayList) this.j).indexOf("following_relation"))) != null) {
            customView = tabLJIIJ7.getCustomView();
        } else {
            customView = null;
        }
        if ((customView instanceof DmtTextView) && (textView3 = (TextView) customView) != null) {
            textView3.setText(EV());
        }
        DuxTabLayout duxTabLayout2 = (DuxTabLayout) _$_findCachedViewById(R.id.wn6);
        if (duxTabLayout2 != null && (tabLJIIJ6 = duxTabLayout2.LJIIJ(((ArrayList) this.j).indexOf("follower_relation"))) != null) {
            customView2 = tabLJIIJ6.getCustomView();
        } else {
            customView2 = null;
        }
        if ((customView2 instanceof DmtTextView) && (textView2 = (TextView) customView2) != null) {
            textView2.setText(CV());
        }
        DuxTabLayout duxTabLayout3 = (DuxTabLayout) _$_findCachedViewById(R.id.wn6);
        if (duxTabLayout3 != null && (tabLJIIJ5 = duxTabLayout3.LJIIJ(((ArrayList) this.j).indexOf("familiar_friend_relation"))) != null) {
            customView3 = tabLJIIJ5.getCustomView();
        } else {
            customView3 = null;
        }
        if ((customView3 instanceof DmtTextView) && (textView = (TextView) customView3) != null) {
            textView.setText(AV());
        }
        StringBuilder sb = StringBuilderCache.get();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        sb.append(appContextManager.getApplicationContext().getString(R.string.__res_0x7f1132b1));
        sb.append(' ');
        sb.append(C1HGI.LIZ(this.e.LJ));
        sb.append("，按钮");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(appContextManager.getApplicationContext().getString(R.string.__res_0x7f1132a4));
        sb2.append(' ');
        sb2.append(BV());
        sb2.append("，按钮");
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(appContextManager.getApplicationContext().getString(R.string.__res_0x7f11333a));
        sb3.append(' ');
        sb3.append(C1HGI.LIZ(this.e.LJI));
        sb3.append(", 按钮");
        String strRelease3 = StringBuilderCache.release(sb3);
        DuxTabLayout duxTabLayout4 = (DuxTabLayout) _$_findCachedViewById(R.id.wn6);
        if (duxTabLayout4 != null && (tabLJIIJ4 = duxTabLayout4.LJIIJ(((ArrayList) this.j).indexOf("following_relation"))) != null) {
            customView4 = tabLJIIJ4.getCustomView();
        } else {
            customView4 = null;
        }
        if ((customView4 instanceof DmtTextView) && customView4 != null) {
            customView4.setContentDescription(strRelease);
        }
        DuxTabLayout duxTabLayout5 = (DuxTabLayout) _$_findCachedViewById(R.id.wn6);
        if (duxTabLayout5 != null && (tabLJIIJ3 = duxTabLayout5.LJIIJ(((ArrayList) this.j).indexOf("follower_relation"))) != null) {
            customView5 = tabLJIIJ3.getCustomView();
        } else {
            customView5 = null;
        }
        if ((customView5 instanceof DmtTextView) && customView5 != null) {
            customView5.setContentDescription(strRelease2);
        }
        DuxTabLayout duxTabLayout6 = (DuxTabLayout) _$_findCachedViewById(R.id.wn6);
        if (duxTabLayout6 != null && (tabLJIIJ2 = duxTabLayout6.LJIIJ(((ArrayList) this.j).indexOf("familiar_friend_relation"))) != null) {
            customView6 = tabLJIIJ2.getCustomView();
        } else {
            customView6 = null;
        }
        if ((customView6 instanceof DmtTextView) && customView6 != null) {
            customView6.setContentDescription(strRelease3);
        }
        DuxTabLayout duxTabLayout7 = (DuxTabLayout) _$_findCachedViewById(R.id.wn6);
        if (duxTabLayout7 == null || (tabLJIIJ = duxTabLayout7.LJIIJ(((ArrayList) this.j).indexOf("double_follow_friend_relation"))) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.o, null, null, new FollowRelationTabFragment$updateTitle$1$1(this, tabLJIIJ, null), 3, null);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        FV().d.setValue(Integer.valueOf(i));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            wV(this, view);
        } else {
            OperateMonitor.onClick(view, FollowRelationTabFragment.class.getName());
            wV(this, view);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        String str = (String) CollectionsKt___CollectionsKt.getOrNull(this.j, this.k);
        if (str != null) {
            outState.putString("follow_relation_type", str);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void xV(int i) {
        if (TextUtils.equals(GV(i), "fans") && this.e.LIZJ) {
            C112K c112k = C112J.LIZJ;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            PopViewManager.LJIIJJI(C112K.LIZ(c112k, contextRequireContext, this), EnterSelfFansPageTrigger.LIZ);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final String GV(int i) {
        if (i >= 0 && i < ((ArrayList) this.j).size()) {
            String str = (String) ((ArrayList) this.j).get(i);
            switch (str.hashCode()) {
                case -1917104899:
                    if (str.equals("follower_relation")) {
                        return "fans";
                    }
                    break;
                case -1331773245:
                    if (str.equals("familiar_friend_relation")) {
                        return "friends_list";
                    }
                    break;
                case -1276581347:
                    if (str.equals("double_follow_friend_relation")) {
                        return "mutual_list";
                    }
                    break;
                case -1030444690:
                    if (str.equals("recommend_user")) {
                        return "recommendation";
                    }
                    break;
                case -293406256:
                    if (str.equals("common_relation")) {
                        return "relation_common_node_page";
                    }
                    break;
                case 2080082922:
                    if (str.equals("following_relation")) {
                        return "following";
                    }
                    break;
            }
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object zV(kotlin.coroutines.Continuation<? super java.lang.String> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.following.ui.FollowRelationTabFragment$getDoubleFollowTitleText$1
            if (r0 == 0) goto L66
            r5 = r7
            com.ss.android.ugc.aweme.following.ui.FollowRelationTabFragment$getDoubleFollowTitleText$1 r5 = (com.ss.android.ugc.aweme.following.ui.FollowRelationTabFragment$getDoubleFollowTitleText$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L66
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r0 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r3 = 1
            if (r1 == 0) goto L39
            if (r1 != r3) goto L6c
            java.lang.Object r2 = r5.L$0
            java.lang.StringBuilder r2 = (java.lang.StringBuilder) r2
            kotlin.ResultKt.throwOnFailure(r0)
        L26:
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            long r0 = (long) r0
            java.lang.String r0 = X.C1HGI.LIZ(r0)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            return r0
        L39:
            kotlin.ResultKt.throwOnFailure(r0)
            boolean r0 = r6.vV()
            if (r0 == 0) goto L45
            java.lang.String r0 = "互关"
            return r0
        L45:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r0 = "互关 "
            r2.append(r0)
            X.1DCZ r0 = X.C1DCZ.LIZIZ
            X.0Esh r1 = r0.LIZLLL()
            java.lang.String r0 = "FollowRelationTabFragment"
            X.0Esb r0 = r1.LIZJ(r0)
            r5.L$0 = r2
            r5.label = r3
            java.lang.Object r0 = r0.LIZIZ(r5)
            if (r0 != r4) goto L26
            return r4
        L66:
            com.ss.android.ugc.aweme.following.ui.FollowRelationTabFragment$getDoubleFollowTitleText$1 r5 = new com.ss.android.ugc.aweme.following.ui.FollowRelationTabFragment$getDoubleFollowTitleText$1
            r5.<init>(r6, r7)
            goto L12
        L6c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.following.ui.FollowRelationTabFragment.zV(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void uV(List<String> list) {
        for (Object obj : list) {
            if (Intrinsics.areEqual(obj, "double_follow")) {
                Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(HV(R.id.viewpager, ((ArrayList) this.g).size()));
                if (fragmentFindFragmentByTag == null) {
                    C19391710n2 c19391710n2 = C19391710n2.LIZIZ;
                    Bundle arguments = getArguments();
                    if (arguments == null) {
                        arguments = new Bundle();
                    }
                    arguments.putInt("familiar_friends_page_type", 3);
                    fragmentFindFragmentByTag = c19391710n2.LJJIFFI(arguments);
                }
                fragmentFindFragmentByTag.setArguments(getArguments());
                ((ArrayList) this.g).add(fragmentFindFragmentByTag);
                ((ArrayList) this.h).add("互关");
                ((ArrayList) this.j).add("double_follow_friend_relation");
            } else if (Intrinsics.areEqual(obj, "friend")) {
                Fragment fragmentFindFragmentByTag2 = getChildFragmentManager().findFragmentByTag(HV(R.id.viewpager, ((ArrayList) this.g).size()));
                if (fragmentFindFragmentByTag2 == null) {
                    C19391710n2 c19391710n22 = C19391710n2.LIZIZ;
                    Bundle arguments2 = getArguments();
                    if (arguments2 == null) {
                        arguments2 = new Bundle();
                    }
                    arguments2.putInt("familiar_friends_page_type", 3);
                    arguments2.putInt("list_container_mode", 1);
                    fragmentFindFragmentByTag2 = c19391710n22.LIZLLL(arguments2);
                }
                fragmentFindFragmentByTag2.setArguments(getArguments());
                ((ArrayList) this.g).add(fragmentFindFragmentByTag2);
                ((ArrayList) this.h).add(AV());
                ((ArrayList) this.j).add("familiar_friend_relation");
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:75:0x018b A[PHI: r4
      0x018b: PHI (r4v3 java.lang.String) = (r4v1 java.lang.String), (r4v2 java.lang.String), (r4v4 java.lang.String) binds: [B:73:0x0188, B:67:0x0176, B:64:0x016d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01a6  */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageSelected(int r22) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.following.ui.FollowRelationTabFragment.onPageSelected(int):void");
    }

    public final String HV(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("android:switcher:");
        sb.append(R.id.viewpager);
        sb.append(':');
        sb.append(i2);
        return StringBuilderCache.release(sb);
    }

    public static void wV(FollowRelationTabFragment followRelationTabFragment, View view) {
        String simpleName;
        followRelationTabFragment.getClass();
        ClickUtils.LIZ.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view) && view != null) {
            int id = view.getId();
            if (id == R.id.back_btn) {
                if (followRelationTabFragment.getActivity() instanceof FollowRelationTabActivity) {
                    C1220130hkO.LIZJ(followRelationTabFragment.getActivity(), followRelationTabFragment._$_findCachedViewById(R.id.back_btn));
                    FragmentActivity activity = followRelationTabFragment.getActivity();
                    Intrinsics.checkNotNull(activity);
                    activity.finish();
                } else {
                    followRelationTabFragment.onDestroy();
                }
            } else if (id == R.id.uoe) {
                AnonymousClass1164.LIZIZ.LJIIJJI().LJIIIIZZ().goToPrivacyManager(followRelationTabFragment.getContext(), followRelationTabFragment.GV(((ViewPager) followRelationTabFragment._$_findCachedViewById(R.id.viewpager)).getCurrentItem()));
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", followRelationTabFragment.GV(((ViewPager) followRelationTabFragment._$_findCachedViewById(R.id.viewpager)).getCurrentItem()));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_more_button_find_friends", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.ui.FollowRelationTabFragment", "com.ss.android.ugc.aweme.following.ui.FollowRelationTabFragment", "com_ss_android_ugc_aweme_following_ui_FollowRelationTabFragment__onClick$___twin___", "(Landroid/view/View;)V", "0");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(followRelationTabFragment.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.ui.FollowRelationTabFragment", "com_ss_android_ugc_aweme_following_ui_FollowRelationTabFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void IV(boolean z, boolean z2) {
        String str;
        String str2;
        String str3;
        C112K c112k = C112J.LIZJ;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        PopViewManager.LJIIJJI(C112K.LIZ(c112k, contextRequireContext, this), FriendsListPageSelectedTrigger.LIZ);
        if (z2) {
            str = "enter_mutual_list";
        } else {
            str = "enter_friends_list";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (FV().Yk1("following_relation")) {
            str2 = "following_list";
        } else if (FV().Yk1("follower_relation")) {
            str2 = "fans_list";
        } else if (FV().Yk1("familiar_friend_relation")) {
            str2 = "friends_list";
        } else if (FV().Yk1("double_follow_friend_relation")) {
            str2 = "mutual_list";
        } else {
            str2 = "homepage_icon_friends";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        if (z) {
            str3 = "click";
        } else {
            str3 = "slide";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str3);
        if (C19362310iI.LIZIZ.LJIIIIZZ() && !z2) {
            eventMapBuilderNewBuilder.appendParam("friends_num", ((Number) C1DCZ.LIZIZ.LIZLLL().LJ("follow_relation_tab").value()).intValue());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.ui.FollowRelationTabFragment", "com.ss.android.ugc.aweme.following.ui.FollowRelationTabFragment", "mobEnterFriendList", "(ZZ)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        int iIndexOf;
        boolean z;
        FragmentActivity activity;
        User curUser;
        DuxTabLayout duxTabLayout;
        int i;
        boolean z2;
        View view2;
        DuxTabLayout duxTabLayout2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.e.LIZJ) {
            this.l = new C19454310x8();
        }
        ((ScrollableLayout) _$_findCachedViewById(R.id.scroll_layout)).setOnScrollListener(this);
        _$_findCachedViewById(R.id.y0i).getLayoutParams().height = StatusBarUtil.getStatusBarHeight();
        StatusBarUtils.setTransparentSystemUI(getActivity());
        TextView textView = (TextView) _$_findCachedViewById(R.id.vz6);
        String str = this.e.LIZLLL;
        if (str == null) {
            str = "";
        }
        textView.setText(str);
        ((ArrayList) this.g).clear();
        C19306410Yh c19306410Yh = new C19306410Yh();
        ArrayList arrayList = new ArrayList();
        arrayList.add("follow_update_tag");
        arrayList.add("follow_update_bar");
        if (!arrayList.contains(this.e.LJIIIIZZ) && this.e.LIZJ) {
            c19306410Yh = C19391710n2.LIZIZ.LJIILLIIL().LJFF();
        }
        uV(c19306410Yh.LIZ);
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(HV(R.id.viewpager, ((ArrayList) this.g).size()));
        if (fragmentFindFragmentByTag == null) {
            if (this.e.LIZJ) {
                fragmentFindFragmentByTag = new SelfFollowingRelationFragment();
            } else {
                fragmentFindFragmentByTag = new OtherFollowingRelationFragment();
            }
        }
        fragmentFindFragmentByTag.setArguments(getArguments());
        ((ArrayList) this.g).add(fragmentFindFragmentByTag);
        ((ArrayList) this.h).add(EV());
        ((ArrayList) this.j).add("following_relation");
        Fragment fragmentFindFragmentByTag2 = getChildFragmentManager().findFragmentByTag(HV(R.id.viewpager, ((ArrayList) this.g).size()));
        if (fragmentFindFragmentByTag2 == null) {
            if (this.e.LIZJ) {
                fragmentFindFragmentByTag2 = new SelfFollowerRelationFragment();
            } else if (C10W6.LJIJ(getUser())) {
                fragmentFindFragmentByTag2 = new NewOtherFollowerRelationFragment();
            } else {
                fragmentFindFragmentByTag2 = new OtherFollowerRelationFragment();
            }
        }
        fragmentFindFragmentByTag2.setArguments(getArguments());
        Bundle arguments = fragmentFindFragmentByTag2.getArguments();
        if (arguments != null) {
            arguments.putString("fans_count", BV());
        }
        ((ArrayList) this.g).add(fragmentFindFragmentByTag2);
        ((ArrayList) this.h).add(CV());
        ((ArrayList) this.j).add("follower_relation");
        uV(c19306410Yh.LIZIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initFragment: ");
        C0BDH c0bdh = null;
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.j, null, null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(215), 31, null));
        RelationLog.i("FollowRelationTabFragment", StringBuilderCache.release(sb));
        if (((ArrayList) this.j).size() >= 4 && vV() && (view2 = getView()) != null && (duxTabLayout2 = (DuxTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.wn6)) != null) {
            duxTabLayout2.c.setPadding(0, 0, 0, 0);
            ViewGroup.LayoutParams layoutParams = duxTabLayout2.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTabLayout2, marginLayoutParams);
            }
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        this.d = new C0BDH(childFragmentManager, this.g, this.h);
        ViewPager viewPager = (ViewPager) _$_findCachedViewById(R.id.viewpager);
        C0BDH c0bdh2 = this.d;
        if (c0bdh2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c0bdh2 = null;
        }
        viewPager.setAdapter(c0bdh2);
        ((ViewPager) _$_findCachedViewById(R.id.viewpager)).addOnPageChangeListener(this);
        ((ViewPager) _$_findCachedViewById(R.id.viewpager)).setOffscreenPageLimit(3);
        if (CollectionsKt___CollectionsKt.contains(this.j, this.e.LIZIZ)) {
            iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends String>) this.j, this.e.LIZIZ);
        } else {
            iIndexOf = 0;
        }
        this.k = iIndexOf;
        String strGV = GV(iIndexOf);
        if ((Intrinsics.areEqual(strGV, "friends_list") || Intrinsics.areEqual(strGV, "mutual_list")) && iIndexOf == 0) {
            IV(true, Intrinsics.areEqual(strGV, "mutual_list"));
        }
        xV(iIndexOf);
        if (iIndexOf != 0) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        ((ViewPager) _$_findCachedViewById(R.id.viewpager)).setCurrentItem(iIndexOf);
        C0BDH c0bdh3 = this.d;
        if (c0bdh3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            c0bdh = c0bdh3;
        }
        int i2 = 0;
        for (Object obj : c0bdh.a) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ActivityResultCaller activityResultCaller = (Fragment) obj;
            if (activityResultCaller instanceof InterfaceC19394510nU) {
                InterfaceC19394510nU interfaceC19394510nU = (InterfaceC19394510nU) activityResultCaller;
                if (i2 != iIndexOf) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                interfaceC19394510nU.Mw(z2);
            }
            i2 = i3;
        }
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.uoe);
        if (imageView != null) {
            if (this.e.LIZJ) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
        }
        C19454010x5 c19454010x5FV = FV();
        List<String> fragmentTag = this.j;
        c19454010x5FV.getClass();
        Intrinsics.checkNotNullParameter(fragmentTag, "fragmentTag");
        c19454010x5FV.e = fragmentTag;
        FV().d.setValue(0);
        FV().a.setValue(Integer.valueOf(iIndexOf));
        if (C019C.LIZ() && (curUser = AccountProxyService.userService().getCurUser()) != null && curUser.isBusinessAccount() && this.e.LIZJ && ((ArrayList) this.j).size() == 2 && !SettingsManager.getInstance().getBooleanValue("business_account_follow_relation_tab_fix_downgrade", false) && (duxTabLayout = (DuxTabLayout) _$_findCachedViewById(R.id.wn6)) != null) {
            duxTabLayout.setTabMode(1);
            duxTabLayout.setTabGravity(1);
        }
        if (vV()) {
            ((DuxTabLayout) _$_findCachedViewById(R.id.wn6)).setCustomTabViewResId(R.layout.__res_0x7f0d1201);
        } else {
            ((DuxTabLayout) _$_findCachedViewById(R.id.wn6)).setCustomTabViewResId(R.layout.__res_0x7f0d2b35);
        }
        ((DuxTabLayout) _$_findCachedViewById(R.id.wn6)).G = true;
        ((DuxTabLayout) _$_findCachedViewById(R.id.wn6)).setAutoFillWhenScrollable(true);
        ((DuxTabLayout) _$_findCachedViewById(R.id.wn6)).c.setPadding(UnitUtils.dp2px(16.0d), 0, UnitUtils.dp2px(16.0d), 0);
        ((DuxTabLayout) _$_findCachedViewById(R.id.wn6)).setupWithViewPager((ViewPager) _$_findCachedViewById(R.id.viewpager));
        ((DuxTabLayout) _$_findCachedViewById(R.id.wn6)).setOnTabClickListener(new InterfaceC1229990i0I() { // from class: X.10xB
            @Override // X.InterfaceC1229990i0I
            public final void LIZ(DuxTabLayout.Tab tab) {
                if (tab != null) {
                    tab.setTag("from_click");
                }
                tab.LIZ();
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.back_btn), this);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.uoe);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, this);
        }
        C1065250dia.LJ(_$_findCachedViewById(R.id.wn6));
        C1065250dia.LIZJ(_$_findCachedViewById(R.id.back_btn));
        C1065250dia.LIZJ(_$_findCachedViewById(R.id.uoe));
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJJ(C08CP.LIZ(new ALambdaS922S0100000_38(this, 397)), new AObjectS175S0100000_38(this, 73));
        iUserService.LJIIZILJ(C08CP.LIZ(new ALambdaS922S0100000_38(this, 398)), new AObjectS175S0100000_38(this, 74));
        iUserService.LJII(C08CP.LIZ(new ALambdaS922S0100000_38(this, 399)), new AObjectS175S0100000_38(this, 76));
        if (this.e.LIZJ && !vV()) {
            if (((ArrayList) this.j).contains("double_follow_friend_relation")) {
                C1DCZ.LIZIZ.LIZLLL().LIZJ("follow_relation_tab").LIZ(this, new ALambdaS922S0100000_38(this, 400));
            }
            C1DCZ.LIZIZ.LIZLLL().LIZ("follow_relation_tab").LIZ(this, new ALambdaS922S0100000_38(this, 401));
        }
        if (!vV() && (activity = getActivity()) != null) {
            FV().c.observe(activity, new C509360JrX(new ALambdaS922S0100000_38(this, 402)));
            FV().b.observe(activity, new C509360JrX(new ALambdaS922S0100000_38(this, 403)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0144  */
    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r8, android.view.ViewGroup r9, android.os.Bundle r10) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.following.ui.FollowRelationTabFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
