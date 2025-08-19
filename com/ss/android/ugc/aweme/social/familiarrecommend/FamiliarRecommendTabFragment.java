package com.ss.android.ugc.aweme.social.familiarrecommend;

import X.AbstractC19287710Rc;
import X.C098S;
import X.C0XZ2;
import X.C1024200ceN;
import X.C10KP;
import X.C10KQ;
import X.C10KS;
import X.C10P5;
import X.C1315304ya;
import X.C1334180kiL;
import X.C14HE;
import X.C1672530tW4;
import X.C19287610Rb;
import X.C19288310Ri;
import X.C19290610Sf;
import X.C19295510Uc;
import X.C19450110wS;
import X.C19450410wV;
import X.C19450610wX;
import X.C19451010wb;
import X.C207300kG;
import X.C21629419e5;
import X.C21629519e6;
import X.C2253641D2p;
import X.C2261691DXo;
import X.C243300q4;
import X.C920003bv;
import X.InterfaceC19288210Rh;
import X.InterfaceC19450710wY;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS175S0100000_38;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.viewmodel.ViewModelLazy;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.ProfileTabLongPressPanelExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.profile.experiment.ProfileCoverDiggTintExp;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener;
import com.ss.android.ugc.aweme.social.familiarrecommend.exp.ProfileRecommendTipSettings;
import com.ss.android.ugc.aweme.social.familiarrecommend.tip.FamiliarRecommendTipVM;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__IndentKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes33.dex */
public final class FamiliarRecommendTabFragment extends AbstractC19287710Rc implements IProfileTabVisibleListener {

    /* renamed from: m, reason: collision with root package name */
    public boolean f12706m;
    public int n;
    public InterfaceC19288210Rh r;
    public Observer<BreakPointUpdate> v;
    public boolean w;
    public Map<Integer, View> l = new LinkedHashMap();
    public final Lazy o = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(929));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(685));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 746));
    public final Lazy s = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(686));

    /* renamed from: t, reason: collision with root package name */
    public int f12707t = -1;
    public int u = -1;
    public final Lazy x = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 748));
    public final Lazy y = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 750));
    public final Lazy z = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 747));
    public final Lazy A = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 394));
    public boolean B = true;

    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/social/familiarrecommend/FamiliarRecommendTabFragment";
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FamiliarRecommendTabFragment";
    }

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        return false;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        Lazy lazy = FamiliarRecommendUtils.LIZ;
    }

    public final C10KP KV() {
        return (C10KP) this.q.getValue();
    }

    @Override // X.InterfaceC19282210Oz
    public final void LJIILLIIL() {
        if (!isViewValid()) {
            return;
        }
        LLILZLL();
    }

    @Override // X.InterfaceC1324000kRv
    public final View LJJI() {
        if (isViewValid()) {
            return _$_findCachedViewById(R.id.recycler_view);
        }
        return null;
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe, X.C10OS
    public final void clearData() {
        super.clearData();
        this.B = true;
        Lazy lazy = FamiliarRecommendUtils.LIZ;
        JV(true);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        Lazy lazy = FamiliarRecommendUtils.LIZ;
        this.w = false;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.w = true;
        NV();
    }

    @Override // X.InterfaceC19282210Oz
    public final boolean LJJJZ() {
        boolean z = this.B;
        Lazy lazy = FamiliarRecommendUtils.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needRefresh");
        sb.append(z);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        return z;
    }

    public final void OV() {
        if (!this.f12706m) {
            initStatusView();
        }
        ((DmtStatusView) _$_findCachedViewById(R.id.uje)).showEmpty();
        ((C19450110wS) this.y.getValue()).LJ();
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
        super.onDestroy();
        Lazy lazy = FamiliarRecommendUtils.LIZ;
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<BreakPointUpdate> observer = this.v;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJ(observer);
        this.v = null;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        Lazy lazy = FamiliarRecommendUtils.LIZ;
        InterfaceC19450710wY interfaceC19450710wY = (InterfaceC19450710wY) this.s.getValue();
        if (interfaceC19450710wY != null) {
            interfaceC19450710wY.clear();
        }
        ((LinkedHashMap) this.l).clear();
    }

    public final void LLILZLL() {
        FamiliarRecommendTabViewModel familiarRecommendTabViewModelMV = MV();
        if (familiarRecommendTabViewModelMV != null && familiarRecommendTabViewModelMV.d == 0 && isVisible()) {
            Lazy lazy = FamiliarRecommendUtils.LIZ;
            KV().resetLoadMoreState();
            ((DmtStatusView) _$_findCachedViewById(R.id.uje)).showLoading();
            FamiliarRecommendTabViewModel familiarRecommendTabViewModelMV2 = MV();
            if (familiarRecommendTabViewModelMV2 != null) {
                familiarRecommendTabViewModelMV2.refresh();
            }
            this.B = false;
        }
    }

    public final FamiliarRecommendTabViewModel MV() {
        if (C19295510Uc.LIZIZ(this)) {
            return (FamiliarRecommendTabViewModel) new ViewModelLazy(Reflection.getOrCreateKotlinClass(FamiliarRecommendTabViewModel.class), new ALambdaS857S0100000_26(new ALambdaS869S0100000_38((Fragment) this, 749), 1168), new ALambdaS869S0100000_38(this, 751)).getValue();
        }
        return null;
    }

    public final void IV() {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        View view;
        Boolean boolValueOf3;
        FamiliarRecommendTabViewModel familiarRecommendTabViewModelMV;
        List<Aweme> list;
        Collection collection = KV().mItems;
        if (collection != null && !collection.isEmpty()) {
            FamiliarRecommendTabViewModel familiarRecommendTabViewModelMV2 = MV();
            Boolean boolValueOf4 = null;
            if (familiarRecommendTabViewModelMV2 != null) {
                boolValueOf = Boolean.valueOf(familiarRecommendTabViewModelMV2.c);
            } else {
                boolValueOf = null;
            }
            if (C098S.LIZ(boolValueOf) && (familiarRecommendTabViewModelMV = MV()) != null && (list = familiarRecommendTabViewModelMV.i) != null && !list.isEmpty()) {
                Lazy lazy = FamiliarRecommendUtils.LIZ;
                KV().LLLLLLLLLL();
                return;
            }
            FamiliarRecommendTabViewModel familiarRecommendTabViewModelMV3 = MV();
            if (familiarRecommendTabViewModelMV3 != null) {
                boolValueOf2 = Boolean.valueOf(familiarRecommendTabViewModelMV3.c);
            } else {
                boolValueOf2 = null;
            }
            if (!C098S.LIZIZ(boolValueOf2)) {
                return;
            }
            C10KP c10kpKV = KV();
            c10kpKV.getClass();
            C2261691DXo c2261691DXo = C2261691DXo.LIZ;
            C1334180kiL c1334180kiL = c10kpKV.n;
            if (c1334180kiL != null) {
                view = c1334180kiL.itemView;
            } else {
                view = null;
            }
            c2261691DXo.getClass();
            if (!C2261691DXo.LJIILIIL(view)) {
                return;
            }
            if (MV() != null) {
                boolValueOf3 = Boolean.valueOf(!r0.al1().LIZIZ);
            } else {
                boolValueOf3 = null;
            }
            if (!C098S.LIZIZ(boolValueOf3)) {
                return;
            }
            if (MV() != null) {
                boolValueOf4 = Boolean.valueOf(!r0.al1().LIZ);
            }
            if (!C098S.LIZIZ(boolValueOf4)) {
                return;
            }
            Lazy lazy2 = FamiliarRecommendUtils.LIZ;
            FamiliarRecommendTabViewModel familiarRecommendTabViewModelMV4 = MV();
            if (familiarRecommendTabViewModelMV4 != null) {
                familiarRecommendTabViewModelMV4.loadMore();
            }
            KV().showLoadMoreLoading();
        }
    }

    public final void initStatusView() {
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
        View viewInflate = getLayoutInflater().inflate(R.layout.__res_0x7f0d2a7e, (ViewGroup) null);
        View viewInflate2 = getLayoutInflater().inflate(R.layout.__res_0x7f0d2a7d, (ViewGroup) null);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id._2sm_res_0x7f0abafa);
        if (textView != null) {
            textView.setText(C2253641D2p.LIZIZ.LJJIJIIJI().LIZIZ());
        }
        String strLIZ = C243300q4.LIZ();
        if (TextUtils.isEmpty(strLIZ)) {
            strLIZ = "推荐的作品将展示在这里";
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.gml);
        if (textView2 != null) {
            textView2.setText(strLIZ);
        }
        if (!this.g && textView2 != null) {
            textView2.setVisibility(4);
        }
        builderCreateDefaultBuilder.setErrorView(viewInflate);
        builderCreateDefaultBuilder.setEmptyView(viewInflate2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.uje), new ACListenerS40S0100000_2(this, 4013));
        ((DmtStatusView) _$_findCachedViewById(R.id.uje)).setBuilder(builderCreateDefaultBuilder);
        this.f12706m = true;
    }

    public final void NV() {
        List<Aweme> list;
        List<Aweme> list2;
        List<Aweme> list3;
        if (this.g && !((Map) this.o.getValue()).isEmpty()) {
            ArrayList arrayList = new ArrayList();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            boolean z = false;
            for (Map.Entry entry : ((Map) this.o.getValue()).entrySet()) {
                FamiliarRecommendTabViewModel familiarRecommendTabViewModelMV = MV();
                if (familiarRecommendTabViewModelMV != null && (list3 = familiarRecommendTabViewModelMV.i) != null) {
                    Iterator it = ((ArrayList) list3).iterator();
                    boolean z2 = false;
                    while (it.hasNext()) {
                        Aweme aweme = (Aweme) it.next();
                        if (Intrinsics.areEqual(aweme.getAid(), entry.getKey())) {
                            if (!((C19450610wX) entry.getValue()).LIZIZ) {
                                arrayList.add(aweme);
                                linkedHashSet.add(entry.getValue());
                            }
                            z2 = true;
                        }
                    }
                    if (!z2) {
                    }
                }
                if (((C19450610wX) entry.getValue()).LIZIZ) {
                    z = true;
                }
            }
            ((Map) this.o.getValue()).clear();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Aweme aweme2 = (Aweme) it2.next();
                Lazy lazy = FamiliarRecommendUtils.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handle status changed, need remove ");
                sb.append(aweme2.getAid());
                String msg = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(msg, "msg");
            }
            Lazy lazy2 = FamiliarRecommendUtils.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handle status changed, has new comer = ");
            sb2.append(z);
            String msg2 = StringBuilderCache.release(sb2);
            Intrinsics.checkNotNullParameter(msg2, "msg");
            if (z) {
                JV(false);
                LLILZLL();
                return;
            }
            if (arrayList.isEmpty()) {
                return;
            }
            FamiliarRecommendTabViewModel familiarRecommendTabViewModelMV2 = MV();
            if (familiarRecommendTabViewModelMV2 != null && (list2 = familiarRecommendTabViewModelMV2.i) != null) {
                ((ArrayList) list2).removeAll(arrayList);
            }
            KV().notifyDataSetChanged();
            FamiliarRecommendTabViewModel familiarRecommendTabViewModelMV3 = MV();
            Boolean boolValueOf = null;
            if (familiarRecommendTabViewModelMV3 != null && (list = familiarRecommendTabViewModelMV3.i) != null) {
                boolValueOf = Boolean.valueOf(((ArrayList) list).isEmpty());
            }
            if (C098S.LIZIZ(boolValueOf)) {
                KV().resetLoadMoreState();
                OV();
                return;
            }
            Iterator it3 = linkedHashSet.iterator();
            while (it3.hasNext()) {
                Object next = it3.next();
                if (Intrinsics.areEqual(((C19450610wX) next).LIZLLL, "personal_homepage")) {
                    if (next != null) {
                        C19450110wS c19450110wS = (C19450110wS) this.y.getValue();
                        if (c19450110wS.LIZ()) {
                            int iLIZIZ = c19450110wS.LIZIZ();
                            ProfileRecommendTipSettings.LIZ.getClass();
                            Lazy lazy3 = ProfileRecommendTipSettings.LIZJ;
                            if (iLIZIZ >= ((C19450410wV) lazy3.getValue()).LIZIZ()) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("\n                tryShowTipByCancelRecommend=>\n                defaultShowTipCount: ");
                                sb3.append(c19450110wS.LIZIZ());
                                sb3.append("  maxCount: ");
                                sb3.append(((C19450410wV) lazy3.getValue()).LIZIZ());
                                sb3.append("\n                curTimeStamp:");
                                sb3.append(jCurrentTimeMillis);
                                sb3.append(" lastShowTipTimeStampByCancelRecommend:");
                                C1024200ceN c1024200ceN = c19450110wS.LIZLLL;
                                KProperty<?>[] kPropertyArr = C19450110wS.LJFF;
                                sb3.append(c1024200ceN.LIZ(c19450110wS, kPropertyArr[1]));
                                sb3.append("\n                hour: ");
                                sb3.append((jCurrentTimeMillis - c19450110wS.LIZLLL.LIZ(c19450110wS, kPropertyArr[1])) / 3600000);
                                sb3.append("\n            ");
                                C10KQ.LIZ(StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb3)));
                                if (jCurrentTimeMillis - c19450110wS.LIZLLL.LIZ(c19450110wS, kPropertyArr[1]) > ((C19450410wV) lazy3.getValue()).LIZ() * 60 * 60 * 1000 || c19450110wS.LIZJ()) {
                                    if (!c19450110wS.LIZJ()) {
                                        c19450110wS.LIZLLL.LIZIZ(c19450110wS, kPropertyArr[1], jCurrentTimeMillis);
                                    }
                                    c19450110wS.LIZLLL();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void i1(boolean z) {
        Lazy lazy = FamiliarRecommendUtils.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHiddenChange, hidden=");
        sb.append(z);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        NV();
    }

    @Subscribe
    public final void onFollowStatusUpdate(FollowStatus followStatus) {
        C10KP c10kpKV;
        if (isViewValid() && (c10kpKV = KV()) != null) {
            c10kpKV.LLLZIIL(followStatus);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.l == null) {
            this.l = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.l.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.l.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUpdatePostTabEvent(C19451010wb event) {
        Collection<Aweme> collection;
        Video video;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 3 && (collection = KV().mItems) != null) {
            for (Aweme aweme : collection) {
                if (C21629519e6.LJJJJLL(aweme) && (video = aweme.getVideo()) != null) {
                    video.setUseStaticCover(!event.LIZIZ);
                }
            }
        }
    }

    public final void JV(boolean z) {
        FamiliarRecommendTabViewModel familiarRecommendTabViewModelMV = MV();
        if (familiarRecommendTabViewModelMV != null) {
            if (z) {
                familiarRecommendTabViewModelMV.l = "";
            }
            familiarRecommendTabViewModelMV.c = false;
            familiarRecommendTabViewModelMV.d = 0L;
        }
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.uje);
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        if (z) {
            ((C10KS) this.p.getValue()).LIZ.clear();
        }
        KV().clearData();
        ((C19450110wS) this.y.getValue()).LJ();
    }

    @Subscribe
    public final void onPrivateModelEvent(C1672530tW4 privateModelEvent) {
        Intrinsics.checkNotNullParameter(privateModelEvent, "privateModelEvent");
        Lazy lazy = FamiliarRecommendUtils.LIZ;
        if (privateModelEvent.LIZIZ != null && KV() != null && KV().mItems != null) {
            int size = KV().mItems.size();
            for (int i = 0; i < size; i++) {
                Aweme aweme = (Aweme) KV().mItems.get(i);
                if (aweme.getAid() != null && Intrinsics.areEqual(aweme.getAid(), privateModelEvent.LIZIZ.getAid())) {
                    aweme.setStatus(privateModelEvent.LIZIZ.getStatus());
                    if (SettingsManager.getInstance().getBooleanValue("familiar_recommend_tab_crash_fix", true)) {
                        KV().notifyDataSetChanged();
                    } else {
                        KV().notifyItemChanged(i);
                    }
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onRecommendStatusChangedEvent(C19450610wX event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.g) {
            return;
        }
        ((Map) this.o.getValue()).put(event.LIZ, event);
        if (ProfileTabLongPressPanelExp.LIZ() && isResumed() && this.w) {
            NV();
        }
        Lazy lazy = FamiliarRecommendUtils.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("got recommend status changed id=");
        sb.append(event.LIZ);
        sb.append(", recommend_flag=");
        sb.append(event.LIZIZ);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Subscribe(sticky = true)
    public final void onVideoEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (ProfileCoverDiggTintExp.LIZ() && event.LIZ == 13) {
            Object obj = event.LIZIZ;
            Object obj2 = null;
            if ((obj instanceof String) && obj != null) {
                List<T> list = KV().mItems;
                Intrinsics.checkNotNullExpressionValue(list, "getItems(...)");
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((Aweme) next).getAid(), obj)) {
                        obj2 = next;
                        break;
                    }
                }
                KV().notifyItemChanged(KV().mItems.indexOf(obj2) + (KV().LLLLZIL() ? 1 : 0), 101);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        LiveData<C0XZ2> liveDataLJJI;
        super.onCreate(bundle);
        MV();
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain(), null, new FamiliarRecommendTabFragment$registerObserve$1(this, null), 2, null);
        EventBusWrapper.register(this);
        FamiliarRecommendTipVM familiarRecommendTipVMLIZ = FamiliarRecommendTipVM.Companion.LIZ(this);
        if (familiarRecommendTipVMLIZ != null) {
            boolean z = this.g;
            AObjectS175S0100000_38 aObjectS175S0100000_38 = new AObjectS175S0100000_38(this, 215);
            if (z) {
                ((LiveData) familiarRecommendTipVMLIZ.a.getValue()).observe(this, aObjectS175S0100000_38);
            }
        }
        FamiliarRecommendTipVM familiarRecommendTipVMLIZ2 = FamiliarRecommendTipVM.Companion.LIZ(this);
        if (familiarRecommendTipVMLIZ2 != null) {
            ((LiveData) familiarRecommendTipVMLIZ2.b.getValue()).observe(this, new AObjectS175S0100000_38(this, 216));
        }
        if (IPadUIService.LIZ.getInstance().LJIILJJIL()) {
            FragmentActivity activity = getActivity();
            if (activity != null && (liveDataLJJI = IPadMultiScreenDelegate.INSTANCE.LJJI(activity)) != null) {
                liveDataLJJI.observe(this, new C1315304ya(new ALambdaS922S0100000_38(this, 886)));
            }
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            BreakPointConfig breakPointConfig = new BreakPointConfig((LifecycleOwner) this);
            OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.10wW
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                public final void onChange(BreakPointUpdate windowSizeWithPageSize) {
                    Intrinsics.checkNotNullParameter(windowSizeWithPageSize, "windowSizeWithPageSize");
                    if (this.a.f12707t != windowSizeWithPageSize.getHorizontalBreakPoint().LIZ) {
                        this.a.f12707t = windowSizeWithPageSize.getHorizontalBreakPoint().LIZ;
                        IPadUIService.LIZ.getInstance().LIZLLL((RecyclerView) this.a._$_findCachedViewById(R.id.recycler_view), true);
                    }
                }
            };
            duxWindowAdaptManager.getClass();
            this.v = DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
        }
    }

    @Override // X.AbstractC19287710Rc
    public final void qF0(String str, String str2) {
        String str3;
        FamiliarRecommendTabViewModel familiarRecommendTabViewModelMV = MV();
        if (familiarRecommendTabViewModelMV != null) {
            str3 = familiarRecommendTabViewModelMV.l;
        } else {
            str3 = null;
        }
        if (!TextUtils.equals(str3, str2)) {
            this.B = true;
        }
        FamiliarRecommendTabViewModel familiarRecommendTabViewModelMV2 = MV();
        if (familiarRecommendTabViewModelMV2 != null) {
            if (str2 == null) {
                str2 = "";
            }
            familiarRecommendTabViewModelMV2.l = str2;
        }
    }

    public final void HV(int i, boolean z) {
        if (i > 0 && i != this.u && IPadMultiScreenDelegate.INSTANCE.LJI(this)) {
            this.u = i;
            this.f12707t = UnitUtils.px2dp(i);
            IPadUIService.LIZ.getInstance().LJIJ((RecyclerView) _$_findCachedViewById(R.id.recycler_view), z, Integer.valueOf(this.f12707t));
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener
    public final void V0(boolean z, IProfileTabVisibleListener.VisibleChangeType changeType) {
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        Lazy lazy = FamiliarRecommendUtils.LIZ;
        this.w = z;
        if (z && isViewValid()) {
            User user = null;
            if (this.g) {
                FamiliarRecommendTabViewModel familiarRecommendTabViewModelMV = MV();
                if (familiarRecommendTabViewModelMV != null) {
                    C19290610Sf c19290610SfLIZJ = C19287610Rb.LIZJ(this);
                    if (c19290610SfLIZJ != null) {
                        user = c19290610SfLIZJ.LJIIIIZZ;
                    }
                    familiarRecommendTabViewModelMV.n = user;
                }
            } else {
                FamiliarRecommendTabViewModel familiarRecommendTabViewModelMV2 = MV();
                if (familiarRecommendTabViewModelMV2 != null) {
                    C19290610Sf c19290610SfLIZ = C19288310Ri.LIZ(this);
                    if (c19290610SfLIZ != null) {
                        user = c19290610SfLIZ.LJIIIIZZ;
                    }
                    familiarRecommendTabViewModelMV2.n = user;
                }
            }
            if (C207300kG.LIZ()) {
                NV();
            }
        }
        InterfaceC19450710wY interfaceC19450710wY = (InterfaceC19450710wY) this.s.getValue();
        if (interfaceC19450710wY != null) {
            interfaceC19450710wY.LJ(z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0139  */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r8, android.os.Bundle r9) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Lazy lazy = FamiliarRecommendUtils.LIZ;
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2aaa, viewGroup, false);
    }

    @Override // X.AbstractC19287710Rc
    public final void vV(C10P5 data, boolean z, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.vV(data, z, i);
        if (z) {
            int i2 = C14HE.LJIIL;
            C14HE c14he = C920003bv.LIZ;
            FragmentActivity activity = getActivity();
            c14he.getClass();
            this.n = C14HE.LJ(activity);
        }
        if (!this.g) {
            this.r = data.LJIJI;
        }
    }
}
