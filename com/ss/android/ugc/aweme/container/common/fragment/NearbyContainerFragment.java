package com.ss.android.ugc.aweme.container.common.fragment;

import X.C012K;
import X.C098S;
import X.C1000600c2J;
import X.C1000780c2b;
import X.C1001630c3y;
import X.C1002490c5M;
import X.C1002580c5V;
import X.C1002590c5W;
import X.C1003890c7c;
import X.C1004010c7o;
import X.C1006140cBF;
import X.C1042450d7o;
import X.C1690660tzJ;
import X.C1B2O;
import X.C2236081CXb;
import X.C391901Xm;
import X.C509120Jr9;
import X.C547560LSt;
import X.C781130Udo;
import X.C8327037a;
import X.C972480bIx;
import X.C972830bJW;
import X.C975920bOV;
import X.C976360bPD;
import X.C979050bTY;
import X.C979700bUb;
import X.C982170bYa;
import X.C982290bYm;
import X.C983220baH;
import X.C983940bbR;
import X.C984150bbm;
import X.C984160bbn;
import X.C985030bdC;
import X.C985260bdZ;
import X.C988360biZ;
import X.C989090bjk;
import X.C989320bk7;
import X.C989600bkZ;
import X.C989900bl3;
import X.C990090blM;
import X.C993790brK;
import X.C994330bsC;
import X.C994420bsL;
import X.C994450bsO;
import X.C994460bsP;
import X.C995350btq;
import X.C995390btu;
import X.C995620buH;
import X.C998170byO;
import X.InterfaceC1002600c5X;
import X.InterfaceC1146560fpj;
import X.InterfaceC202449143g;
import X.RunnableC985350bdi;
import Y.AConsumerS110S0100000_23;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.MsgUploadManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.changecity.CityChangeHandler;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.NearbyTabPinTopDelegate;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfDialogManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfScreenFmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.StartState;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment;
import com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2FragmentV2;
import com.bytedance.locallife.aweme.groupon.container.impl.model.LaunchParams;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.locallife.aweme.groupon.experiment.GrouponRefreshRefactorExp;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyUndertakeScene;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.INitaView;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.basic.experiment.NearbyLabelJumpSetting;
import com.ss.android.ugc.aweme.basic.utils.NLynxShotHelper;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedMemoryDetailUploadExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2MultiTabOptExperiment;
import com.ss.android.ugc.aweme.bizmodule.common.moving.reminder.GrouponTabMovingReminder;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.NearbyTabPopupMenu;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base.NearbyTabPopupMenuBubbleManager;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base.NearbyTabPopupMenuManager;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.data.NearbyTabPopupCloseType;
import com.ss.android.ugc.aweme.bizmodule.opt.NearbyLocationReminder;
import com.ss.android.ugc.aweme.container.c2.NearbyC2Fragment;
import com.ss.android.ugc.aweme.container.common.lifecycle.NearbyLifecycle;
import com.ss.android.ugc.aweme.container.full.NearByFullScreenFragment;
import com.ss.android.ugc.aweme.container.full.NearbyFullScreenFragmentPanel;
import com.ss.android.ugc.aweme.experiment.ElseTabPreloadExp;
import com.ss.android.ugc.aweme.experiment.HomeTopTabFragLoadDelay;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.nearby.ImpressionData;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS234S1100000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class NearbyContainerFragment extends C1B2O implements INearbyFragment, InterfaceC1146560fpj {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ int f9270J = 0;
    public InterfaceC202449143g A;
    public Pair<String, String> B;
    public NearbyTabPinTopDelegate C;
    public boolean D;
    public boolean E;
    public String F;
    public String G;
    public Disposable H;
    public final Lazy I;

    /* renamed from: m, reason: collision with root package name */
    public NearbyPageType f9271m;
    public View o;
    public FrameLayout p;
    public SmartImageView q;
    public FrameLayout r;
    public FrameLayout s;

    /* renamed from: t, reason: collision with root package name */
    public FrameLayout f9272t;
    public NearbyTabPopupMenu u;
    public View v;
    public View w;
    public NearbyC2BaseFragment x;
    public NearByFullScreenFragment y;
    public C1B2O z;
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 331));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 329));

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/container/common/fragment/NearbyContainerFragment";
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "NearbyContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.InterfaceC1146560fpj
    public final Fragment LJJLIL() {
        return this.z;
    }

    @Override // X.InterfaceC1146560fpj
    public final NearbyPageType is() {
        return getPageType();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0bkO, X.1B2O] */
    @Override // X.InterfaceC989490bkO
    public final void wU() {
        ?? r0 = this.z;
        if (r0 != 0) {
            r0.wU();
        }
    }

    public final InterfaceC1002600c5X FV() {
        return (InterfaceC1002600c5X) this.n.getValue();
    }

    public final NearbyContainerViewModel HV() {
        return (NearbyContainerViewModel) this.l.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0bsQ, X.1B2O] */
    @Override // X.InterfaceC994470bsQ
    public final String getChannelName() {
        String channelName;
        ?? r0 = this.z;
        if (r0 == 0 || (channelName = r0.getChannelName()) == null) {
            return "nearby";
        }
        return channelName;
    }

    public final NearbyPageType getPageType() {
        NearbyPageType nearbyPageType = this.f9271m;
        if (nearbyPageType != null) {
            return nearbyPageType;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pageType");
        return null;
    }

    public final NearbyFeedStyle GV() {
        NearbyFeedStyle nearbyFeedStyleLJFF = FV().LIZJ().LJFF();
        if (nearbyFeedStyleLJFF == null) {
            return NearbyFeedStyle.FULL;
        }
        return nearbyFeedStyleLJFF;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0bsR, X.1B2O] */
    @Override // X.InterfaceC994480bsR
    public final String f1() {
        String strF1;
        if (getPageType() == NearbyPageType.PAGE_GROUP_BUY) {
            return "NearByFragmentGroupBuy";
        }
        ?? r0 = this.z;
        if (r0 != 0 && (strF1 = r0.f1()) != null) {
            return strF1;
        }
        return "NearByFragment";
    }

    public NearbyContainerFragment() {
        Parcelable.Creator<NearbyFeedStyle> creator = NearbyFeedStyle.CREATOR;
        this.F = "";
        this.G = "";
        this.I = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(438));
    }

    public final NearbyTabPinTopDelegate IV() {
        NearbyTabPinTopDelegate nearbyTabPinTopDelegate;
        NearbyTabPinTopDelegate nearbyTabPinTopDelegate2 = this.C;
        if (nearbyTabPinTopDelegate2 != null) {
            return nearbyTabPinTopDelegate2;
        }
        if (!C982170bYa.LIZ() && isAdded() && !isDetached() && C1002580c5V.LIZIZ.LIZ(getPageType()).LIZIZ()) {
            nearbyTabPinTopDelegate = new NearbyTabPinTopDelegate(getPageType(), this, HV());
        } else {
            nearbyTabPinTopDelegate = null;
        }
        this.C = nearbyTabPinTopDelegate;
        return nearbyTabPinTopDelegate;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0bsQ, X.1B2O] */
    @Override // X.InterfaceC994470bsQ
    public final boolean isDarkMode() {
        ?? r0 = this.z;
        if (r0 != 0) {
            return r0.isDarkMode();
        }
        if (Intrinsics.areEqual(((C8327037a) HomeTopTabFragLoadDelay.LIZIZ.getValue()).LIZ(), Boolean.TRUE) && !FV().LIZJ().LIZJ().isDual()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0bsQ, X.1B2O] */
    @Override // X.InterfaceC994470bsQ
    public final boolean l3() {
        ?? r0 = this.z;
        if (r0 != 0) {
            return r0.l3();
        }
        if (Intrinsics.areEqual(((C8327037a) HomeTopTabFragLoadDelay.LIZIZ.getValue()).LIZ(), Boolean.TRUE) && !FV().LIZJ().LIZJ().isDual()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPause() {
        /*
            r2 = this;
            super.onPause()
            boolean r0 = X.C012K.LIZ
            if (r0 != 0) goto L21
            X.0bJW<com.ss.android.ugc.aweme.bizmodule.opt.NearbyLocationReminder> r0 = com.ss.android.ugc.aweme.bizmodule.opt.NearbyLocationReminder.LIZIZ
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r2.getPageType()
            com.ss.android.ugc.aweme.bizmodule.opt.NearbyLocationReminder r0 = X.C994450bsO.LIZ(r0)
            if (r0 == 0) goto L37
            boolean r0 = r0.LIZ()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L1b:
            boolean r0 = X.C098S.LIZIZ(r0)
            if (r0 == 0) goto L2b
        L21:
            X.0c2b r0 = X.C1000780c2b.LIZ
            r1 = 0
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r2.getPageType()
            X.C1000780c2b.LIZLLL(r0, r1)
        L2b:
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r1 = r2.getPageType()
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType.TAB_NEARBY
            if (r1 != r0) goto L36
            r0 = 1
            r2.E = r0
        L36:
            return
        L37:
            r0 = 0
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.container.common.fragment.NearbyContainerFragment.onPause():void");
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        if (getPageType() == NearbyPageType.TAB_NEARBY && !Intrinsics.areEqual(ActivityStack.getTopActivity(), getActivity())) {
            C972830bJW<NearbyTabPopupMenuManager> c972830bJW = NearbyTabPopupMenuManager.LJIJI;
            NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ = C985030bdC.LIZ(getPageType());
            if (nearbyTabPopupMenuManagerLIZ != null) {
                nearbyTabPopupMenuManagerLIZ.LIZLLL(NearbyTabPopupCloseType.LEAVE_FRESH, false);
            }
        }
    }

    public final NearByFullScreenFragment MV() {
        Bundle bundle;
        Bundle arguments = getArguments();
        NearByFullScreenFragment.Companion.LaunchParams launchParams = new NearByFullScreenFragment.Companion.LaunchParams(getPageType());
        NearByFullScreenFragment nearByFullScreenFragment = new NearByFullScreenFragment();
        nearByFullScreenFragment.v = launchParams.a;
        if (arguments != null) {
            bundle = new Bundle(arguments);
        } else {
            bundle = new Bundle();
        }
        bundle.putParcelable("nearby_full_launch_params", launchParams);
        nearByFullScreenFragment.setArguments(bundle);
        NearbyContainerViewModel nearbyContainerViewModelHV = HV();
        Intrinsics.checkNotNullParameter(nearbyContainerViewModelHV, "<set-?>");
        nearByFullScreenFragment.w = nearbyContainerViewModelHV;
        InterfaceC1002600c5X interfaceC1002600c5XFV = FV();
        Intrinsics.checkNotNullParameter(interfaceC1002600c5XFV, "<set-?>");
        nearByFullScreenFragment.x = interfaceC1002600c5XFV;
        NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel = nearByFullScreenFragment.L;
        NearbyContainerViewModel nearbyContainerViewModelHV2 = HV();
        nearbyFullScreenFragmentPanel.getClass();
        Intrinsics.checkNotNullParameter(nearbyContainerViewModelHV2, "<set-?>");
        nearbyFullScreenFragmentPanel.p2 = nearbyContainerViewModelHV2;
        C1004010c7o.LIZ = UIUtils.px2dip(AppContextManager.INSTANCE.getApplicationContext(), 0);
        nearByFullScreenFragment.H0 = null;
        nearByFullScreenFragment.Pf(this.A);
        this.y = nearByFullScreenFragment;
        return nearByFullScreenFragment;
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        Disposable disposable;
        super.onDestroy();
        NearbyTabPinTopDelegate nearbyTabPinTopDelegateIV = IV();
        if (nearbyTabPinTopDelegateIV != null) {
            nearbyTabPinTopDelegateIV.LJ();
        }
        C988360biZ.LIZIZ(getPageType());
        C972830bJW<NearbyLifecycle> c972830bJW = NearbyLifecycle.LIZJ;
        NearbyLifecycle nearbyLifecycleLIZ = C989090bjk.LIZ(getPageType());
        if (nearbyLifecycleLIZ != null) {
            nearbyLifecycleLIZ.LIZIZ(null);
        }
        NearbyLifecycle nearbyLifecycleLIZ2 = C989090bjk.LIZ(getPageType());
        if (nearbyLifecycleLIZ2 != null) {
            ((ArrayList) nearbyLifecycleLIZ2.LIZIZ).remove(this);
        }
        C998170byO.LIZ.clear();
        ((LinkedHashMap) C998170byO.LIZIZ).clear();
        C972830bJW<NearbyTabPopupMenuManager> c972830bJW2 = NearbyTabPopupMenuManager.LJIJI;
        NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ = C985030bdC.LIZ(getPageType());
        if (nearbyTabPopupMenuManagerLIZ != null && nearbyTabPopupMenuManagerLIZ.LJII()) {
            nearbyTabPopupMenuManagerLIZ.LIZIZ = null;
            Disposable disposable2 = nearbyTabPopupMenuManagerLIZ.LIZLLL;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            Disposable disposable3 = nearbyTabPopupMenuManagerLIZ.LIZJ;
            if (disposable3 != null) {
                disposable3.dispose();
            }
        }
        Disposable disposable4 = this.H;
        if (disposable4 != null) {
            if (!disposable4.isDisposed() && (disposable = this.H) != null) {
                disposable.dispose();
            }
            this.H = null;
        }
    }

    public final NearbyC2BaseFragment KV() {
        Bundle bundle;
        NearbyC2BaseFragment nearbyC2BaseFragment;
        Bundle bundle2;
        Bundle bundle3;
        if (getPageType() == NearbyPageType.TAB_GROUP_BUY) {
            C781130Udo c781130Udo = NearbyC2FeedMemoryDetailUploadExp.LIZ;
            if (NearbyC2FeedMemoryDetailUploadExp.LIZ(getPageType())) {
                C985260bdZ.LJ(getPageType());
                TransmitHandler transmitHandler = C985260bdZ.LIZ;
                if (transmitHandler != null) {
                    transmitHandler.post(RunnableC985350bdi.a);
                }
            }
        }
        if (C975920bOV.LIZ(getPageType())) {
            Bundle arguments = getArguments();
            LaunchParams launchParams = new LaunchParams(getPageType());
            if (C995620buH.LIZLLL()) {
                C1002490c5M c1002490c5M = NLynxShotHelper.LIZ;
                NLynxShotHelper.LJIIIZ(launchParams.a);
            }
            if (C975920bOV.LIZ(launchParams.a)) {
                NearbyC2BaseFragment nearbyC2FragmentV2 = new NearbyC2FragmentV2();
                nearbyC2FragmentV2.KV(launchParams.a);
                if (arguments != null) {
                    bundle3 = new Bundle(arguments);
                } else {
                    bundle3 = new Bundle();
                }
                bundle3.putParcelable("nearby_c2_launch_params", launchParams);
                nearbyC2FragmentV2.setArguments(bundle3);
                nearbyC2BaseFragment = nearbyC2FragmentV2;
            } else {
                NearbyC2BaseFragment nearbyC2Fragment = new NearbyC2Fragment();
                nearbyC2Fragment.KV(launchParams.a);
                if (arguments != null) {
                    bundle2 = new Bundle(arguments);
                } else {
                    bundle2 = new Bundle();
                }
                bundle2.putParcelable("nearby_c2_launch_params", launchParams);
                nearbyC2Fragment.setArguments(bundle2);
                nearbyC2BaseFragment = nearbyC2Fragment;
            }
        } else {
            Bundle arguments2 = getArguments();
            LaunchParams launchParams2 = new LaunchParams(getPageType());
            NearbyC2Fragment nearbyC2Fragment2 = new NearbyC2Fragment();
            if (C995620buH.LIZLLL()) {
                C1002490c5M c1002490c5M2 = NLynxShotHelper.LIZ;
                NLynxShotHelper.LJIIIZ(launchParams2.a);
            }
            nearbyC2Fragment2.KV(launchParams2.a);
            if (arguments2 != null) {
                bundle = new Bundle(arguments2);
            } else {
                bundle = new Bundle();
            }
            bundle.putParcelable("nearby_c2_launch_params", launchParams2);
            nearbyC2Fragment2.setArguments(bundle);
            nearbyC2Fragment2.F.LIZ = nearbyC2Fragment2.f7938m;
            nearbyC2BaseFragment = nearbyC2Fragment2;
        }
        nearbyC2BaseFragment.KV(getPageType());
        InterfaceC1002600c5X interfaceC1002600c5XFV = FV();
        Intrinsics.checkNotNullParameter(interfaceC1002600c5XFV, "<set-?>");
        nearbyC2BaseFragment.o = interfaceC1002600c5XFV;
        NearbyContainerViewModel nearbyContainerViewModelHV = HV();
        Intrinsics.checkNotNullParameter(nearbyContainerViewModelHV, "<set-?>");
        nearbyC2BaseFragment.n = nearbyContainerViewModelHV;
        nearbyC2BaseFragment.JV();
        nearbyC2BaseFragment.Pf(this.A);
        this.x = nearbyC2BaseFragment;
        return nearbyC2BaseFragment;
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [X.0bju, X.1B2O] */
    public final void NV() {
        Boolean boolValueOf;
        NearbyBottomDialogStruct guideContext;
        ?? r0;
        NearbyHalfDialogManager nearbyHalfDialogManagerFj;
        C993790brK undertakeParams;
        String str;
        if (!getUserVisibleHint()) {
            return;
        }
        C972480bIx c972480bIx = NewNearbyUndertakeManager.Companion;
        NearbyPageType pageType = getPageType();
        c972480bIx.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(pageType);
        Boolean boolValueOf2 = null;
        if (newNearbyUndertakeManagerLIZ != null) {
            boolValueOf = Boolean.valueOf(newNearbyUndertakeManagerLIZ.getUndertakeFromResumeNearby());
        } else {
            boolValueOf = null;
        }
        if (!C547560LSt.LIZLLL(boolValueOf, false)) {
            return;
        }
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ2 = C972480bIx.LIZ(getPageType());
        if (newNearbyUndertakeManagerLIZ2 != null) {
            boolValueOf2 = Boolean.valueOf(newNearbyUndertakeManagerLIZ2.isUndertakeState());
        }
        if (!C547560LSt.LIZLLL(boolValueOf2, false)) {
            return;
        }
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ3 = C972480bIx.LIZ(getPageType());
        if (newNearbyUndertakeManagerLIZ3 != null && (undertakeParams = newNearbyUndertakeManagerLIZ3.getUndertakeParams()) != null && (str = undertakeParams.LJJJJL) != null) {
            C979050bTY c979050bTYLIZ = C976360bPD.LIZ(this.z);
            if (c979050bTYLIZ != null) {
                c979050bTYLIZ.bl1(str);
            }
            NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ4 = C972480bIx.LIZ(getPageType());
            if (newNearbyUndertakeManagerLIZ4 != null) {
                newNearbyUndertakeManagerLIZ4.clearAtomicTask();
            }
        }
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ5 = C972480bIx.LIZ(getPageType());
        if (newNearbyUndertakeManagerLIZ5 != null && (guideContext = newNearbyUndertakeManagerLIZ5.getGuideContext()) != null && guideContext.getHalfScreen() != null && (r0 = this.z) != 0 && (nearbyHalfDialogManagerFj = r0.fj()) != null) {
            nearbyHalfDialogManagerFj.LIZJ();
        }
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ6 = C972480bIx.LIZ(getPageType());
        if (newNearbyUndertakeManagerLIZ6 != null) {
            newNearbyUndertakeManagerLIZ6.setUndertakeFromResumeNearby(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a8  */
    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResume() {
        /*
            r6 = this;
            super.onResume()
            X.0bJW<com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfScreenFmpManager> r0 = com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfScreenFmpManager.LJIIJ
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r6.getPageType()
            com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfScreenFmpManager r1 = X.C983220baH.LIZ(r0)
            if (r1 == 0) goto L14
            com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.StartState r0 = com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.StartState.ON_RESUME
            r1.LIZLLL(r0)
        L14:
            r6.CV()
            r6.NV()
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r1 = r6.getPageType()
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            X.0bIx r4 = com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager.Companion
            r4.getClass()
            com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager r0 = X.C972480bIx.LIZ(r1)
            r2 = 0
            if (r0 == 0) goto Ld9
            com.bytedance.locallife.aweme.groupon.bizmodule.undertake.model.NearbyUnderTakeStatus r0 = r0.getUndertakeStatus()
            if (r0 == 0) goto Ld9
            com.bytedance.locallife.aweme.groupon.bizmodule.undertake.model.NearbyUndertakeState r3 = r0.getState()
        L39:
            com.bytedance.locallife.aweme.groupon.bizmodule.undertake.model.NearbyUndertakeState r0 = com.bytedance.locallife.aweme.groupon.bizmodule.undertake.model.NearbyUndertakeState.NEARBY_IN
            r1 = 1
            if (r3 != r0) goto L8a
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r3 = r6.getPageType()
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType.PAGE_GROUP_BUY
            if (r3 == r0) goto L8a
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r6.getPageType()
            r4.getClass()
            com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager r0 = X.C972480bIx.LIZ(r0)
            if (r0 == 0) goto L8a
            X.0brK r0 = r0.getUndertakeParams()
            if (r0 == 0) goto L8a
            boolean r0 = r0.LJJIZ
            if (r0 != r1) goto L8a
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r6.getPageType()
            com.bytedance.locallife.aweme.groupon.struct.NearbyFloatBackContextStruct r0 = X.C989900bl3.LJIIIIZZ(r0)
            if (r0 != 0) goto L8a
            X.12Ne r5 = new X.12Ne
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r6.getPageType()
            X.0brK r0 = X.C989900bl3.LJIIL(r0)
            if (r0 == 0) goto Ld7
            java.lang.String r4 = r0.LJJJ
        L75:
            java.lang.String r0 = ""
            if (r4 != 0) goto L7a
            r4 = r0
        L7a:
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r3 = r6.getPageType()
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType.TAB_GROUP_BUY
            if (r3 != r0) goto Ld4
            java.lang.String r0 = "homepage_groupon"
        L84:
            r5.<init>(r4, r0)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r5)
        L8a:
            boolean r0 = X.C012K.LIZ
            if (r0 != 0) goto La8
            X.0bJW<com.ss.android.ugc.aweme.bizmodule.opt.NearbyLocationReminder> r0 = com.ss.android.ugc.aweme.bizmodule.opt.NearbyLocationReminder.LIZIZ
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r6.getPageType()
            com.ss.android.ugc.aweme.bizmodule.opt.NearbyLocationReminder r0 = X.C994450bsO.LIZ(r0)
            if (r0 == 0) goto Ld2
            boolean r0 = r0.LIZ()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        La2:
            boolean r0 = X.C098S.LIZIZ(r0)
            if (r0 == 0) goto Lb5
        La8:
            boolean r0 = r6.D
            if (r0 == 0) goto Lb5
            X.0c2b r0 = X.C1000780c2b.LIZ
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r6.getPageType()
            X.C1000780c2b.LIZLLL(r0, r1)
        Lb5:
            com.ss.android.ugc.aweme.bizmodule.common.tabmenu.NearbyTabPopupMenu r0 = r6.u
            if (r0 != 0) goto Ld0
            java.lang.String r0 = "tabPopupMenu"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        Lbe:
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r2.d
            boolean r0 = com.ss.android.ugc.aweme.bizmodule.common.tabmenu.NearbyTabPopupMenu.LIZJ(r0)
            if (r0 == 0) goto Lcf
            boolean r0 = r2.v
            if (r0 != 0) goto Lcf
            r2.LJIIIZ(r1)
            r2.v = r1
        Lcf:
            return
        Ld0:
            r2 = r0
            goto Lbe
        Ld2:
            r0 = r2
            goto La2
        Ld4:
            java.lang.String r0 = "homepage_nearby"
            goto L84
        Ld7:
            r4 = r2
            goto L75
        Ld9:
            r3 = r2
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.container.common.fragment.NearbyContainerFragment.onResume():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void CV() {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.container.common.fragment.NearbyContainerFragment.CV():void");
    }

    @Override // X.InterfaceC202384140t
    public final void Pf(InterfaceC202449143g interfaceC202449143g) {
        this.A = interfaceC202449143g;
        NearbyC2BaseFragment nearbyC2BaseFragment = this.x;
        if (nearbyC2BaseFragment != null) {
            nearbyC2BaseFragment.Pf(interfaceC202449143g);
        }
        NearByFullScreenFragment nearByFullScreenFragment = this.y;
        if (nearByFullScreenFragment != null) {
            nearByFullScreenFragment.Pf(interfaceC202449143g);
        }
    }

    @Override // X.C1B2O
    public final void handlePageResume(boolean z) {
        super.handlePageResume(z);
        CrashlyticsWrapper.log("NearbyContainerFragment", "handlePageResume");
        C1B2O c1b2o = this.z;
        if ((c1b2o instanceof C1B2O) && c1b2o != null) {
            c1b2o.handlePageResume(z);
        }
    }

    @Override // X.C1B2O
    public final void handlePageStop(boolean z) {
        super.handlePageStop(z);
        CrashlyticsWrapper.log("NearbyContainerFragment", "handlePageStop");
        C1B2O c1b2o = this.z;
        if ((c1b2o instanceof C1B2O) && c1b2o != null) {
            c1b2o.handlePageStop(z);
        }
    }

    @Subscribe
    public final void onSetGroupChangeCityEvent(C989320bk7 event) {
        NearbyC2BaseFragment nearbyC2BaseFragment;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ == getPageType() && (nearbyC2BaseFragment = this.x) != null) {
            nearbyC2BaseFragment.onSetGroupChangeCityEvent(event);
        }
    }

    @Override // X.C1B2O
    public final boolean nf(boolean z) {
        C972830bJW<NearbyTabPopupMenuManager> c972830bJW = NearbyTabPopupMenuManager.LJIJI;
        NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ = C985030bdC.LIZ(getPageType());
        if (nearbyTabPopupMenuManagerLIZ != null) {
            nearbyTabPopupMenuManagerLIZ.LIZLLL(NearbyTabPopupCloseType.PANEL_OUTER, true);
        }
        C994330bsC.LJIIJ(getPageType(), "click_bottom_icon", null);
        C1B2O c1b2o = this.z;
        if ((c1b2o instanceof C1B2O) && c1b2o != null) {
            return c1b2o.nf(z);
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0bju, X.1B2O] */
    @Subscribe
    public final void onNearbyCityChangeEvent(C990090blM event) {
        CityChangeHandler cityChangeHandlerGp;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZJ != getPageType()) {
            return;
        }
        ?? r0 = this.z;
        if (r0 != 0 && (cityChangeHandlerGp = r0.gp()) != null) {
            cityChangeHandlerGp.LIZIZ(event, (C1000600c2J) this.I.getValue());
        }
        if (this.E) {
            C994330bsC.LJIIL(getPageType(), getActivity(), this.F, this.G);
            this.E = false;
        }
    }

    public final void OV(NearbyFeedStyle nearbyFeedStyle) throws JSONException {
        ImpressionData.Type type = ImpressionData.Type.CLICK;
        JSONObject jSONObject = new JSONObject();
        int i = C994420bsL.LIZIZ[nearbyFeedStyle.ordinal()];
        int i2 = 1;
        if (i != 1) {
            if (i == 2) {
                i2 = 3;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        jSONObject.put("button_type", i2);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        C984160bbn c984160bbnLIZ = C984150bbm.LIZ(new ImpressionData(type, "50", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, ""), 7);
        Context context = getContext();
        if (context != null) {
            MsgUploadManager.LIZ.LIZIZ(context, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c984160bbnLIZ.LIZ));
        }
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        SceneContextTracker.pop(SceneContextTracker.push(this, "handleResumeP", "fragment"));
        this.D = true;
        CrashlyticsWrapper.log("NearbyContainerFragment", "handleResumeP");
        C1B2O c1b2o = this.z;
        Boolean boolValueOf = null;
        if ((c1b2o instanceof C1B2O) && c1b2o != null) {
            boolean zPush = SceneContextTracker.push(c1b2o, "handleResumeP", "fragment");
            c1b2o.handleResumeP(c1690660tzJ);
            SceneContextTracker.pop(zPush);
        }
        NearbyTabPinTopDelegate nearbyTabPinTopDelegateIV = IV();
        if (nearbyTabPinTopDelegateIV != null) {
            nearbyTabPinTopDelegateIV.LIZJ();
        }
        CV();
        FragmentActivity activity = getActivity();
        if (activity != null && getPageType() == NearbyPageType.TAB_GROUP_BUY) {
            new GrouponTabMovingReminder(activity, null, null, null);
            GrouponTabMovingReminder.LJIIL();
            GrouponTabMovingReminder.LIZJ();
        }
        if (!C012K.LIZ) {
            C972830bJW<NearbyLocationReminder> c972830bJW = NearbyLocationReminder.LIZIZ;
            NearbyLocationReminder nearbyLocationReminderLIZ = C994450bsO.LIZ(getPageType());
            if (nearbyLocationReminderLIZ != null) {
                boolValueOf = Boolean.valueOf(nearbyLocationReminderLIZ.LIZ());
            }
            if (!C098S.LIZIZ(boolValueOf)) {
                return;
            }
        }
        C1000780c2b c1000780c2b = C1000780c2b.LIZ;
        C1000780c2b.LIZLLL(getPageType(), true);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        NearbyTabPinTopDelegate nearbyTabPinTopDelegateIV = IV();
        if (nearbyTabPinTopDelegateIV != null) {
            nearbyTabPinTopDelegateIV.LIZLLL();
        }
        C972830bJW<NearbyLifecycle> c972830bJW = NearbyLifecycle.LIZJ;
        NearbyLifecycle nearbyLifecycleLIZ = C989090bjk.LIZ(getPageType());
        if (nearbyLifecycleLIZ != null) {
            ((ArrayList) nearbyLifecycleLIZ.LIZIZ).add(this);
        }
        HV().getSwitchFeedStyleLD().observe(getViewLifecycleOwner(), new C509120Jr9(new ALambdaS907S0100000_23(this, 328)));
        HV().getFullSwitchDidMountEvent().observe(getViewLifecycleOwner(), new C509120Jr9(new ALambdaS907S0100000_23(this, 329)));
        HV().getDualSwitchDidMountEvent().observe(getViewLifecycleOwner(), new C509120Jr9(new ALambdaS907S0100000_23(this, 330)));
    }

    @Override // com.ss.android.ugc.aweme.container.common.fragment.INearbyFragment
    @Subscribe
    public void onNearbyTabRefreshEvent(C994460bsP event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (getPageType() != event.LIZJ) {
            return;
        }
        int i = C994420bsL.LIZ[event.LIZIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    NearbyC2BaseFragment nearbyC2BaseFragment = this.x;
                    if (nearbyC2BaseFragment != null) {
                        nearbyC2BaseFragment.onNearbyTabRefreshEvent(event);
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            NearByFullScreenFragment nearByFullScreenFragment = this.y;
            if (nearByFullScreenFragment == null) {
                return;
            }
            nearByFullScreenFragment.onNearbyTabRefreshEvent(event);
            return;
        }
        NearbyC2BaseFragment nearbyC2BaseFragment2 = this.x;
        if (nearbyC2BaseFragment2 != null) {
            nearbyC2BaseFragment2.onNearbyTabRefreshEvent(event);
        }
        NearByFullScreenFragment nearByFullScreenFragment2 = this.y;
        if (nearByFullScreenFragment2 == null) {
            return;
        }
        nearByFullScreenFragment2.onNearbyTabRefreshEvent(event);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void PV(boolean r5) {
        /*
            r4 = this;
            com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel r0 = r4.HV()
            r0.updateHasTriggerFeedStyleSwitch(r5)
            com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment r0 = r4.x
            r2 = 0
            if (r0 != 0) goto Lb1
            com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment r3 = r4.KV()
        L10:
            androidx.fragment.app.FragmentManager r0 = r4.getChildFragmentManager()
            androidx.fragment.app.FragmentTransaction r1 = r0.beginTransaction()
            r0 = 2131377690(0x7f0a3e1a, float:1.8375591E38)
            r1.add(r0, r3)
            r1.hide(r3)
            r1.commitNowAllowingStateLoss()
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.container.common.fragment.INearbyFragment"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
            kotlin.Pair<java.lang.String, java.lang.String> r0 = r4.B
            if (r0 == 0) goto Laf
            java.lang.Object r1 = r0.getFirst()
            java.lang.String r1 = (java.lang.String) r1
        L33:
            kotlin.Pair<java.lang.String, java.lang.String> r0 = r4.B
            if (r0 == 0) goto Lad
            java.lang.Object r0 = r0.getSecond()
            java.lang.String r0 = (java.lang.String) r0
        L3d:
            r3.s(r1, r0)
        L40:
            X.1B2O r1 = r4.z
            com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment r0 = r4.x
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            java.lang.String r3 = "flContainerBg"
            if (r0 == 0) goto L93
            com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel r0 = r4.HV()
            X.0bYm r0 = r0.getFullSkylightBg()
            BV(r0, r4)
            android.widget.FrameLayout r1 = r4.p
            if (r1 != 0) goto L5f
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r1 = r2
        L5f:
            r0 = 2131104958(0x7f0614be, float:1.7822425E38)
            r1.setBackgroundResource(r0)
        L65:
            android.widget.FrameLayout r0 = r4.p
            if (r0 != 0) goto L6d
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r0 = r2
        L6d:
            r1 = 0
            r0.setAlpha(r1)
            com.bytedance.lighten.loader.SmartImageView r0 = r4.q
            if (r0 != 0) goto L7b
            java.lang.String r0 = "ivContainerBg"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r2
        L7b:
            r0.setAlpha(r1)
            android.view.View r0 = r4.o
            if (r0 != 0) goto L91
            java.lang.String r0 = "flRoot"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L87:
            kotlin.jvm.internal.ALambdaS136S0110000_23 r1 = new kotlin.jvm.internal.ALambdaS136S0110000_23
            r0 = 2
            r1.<init>(r4, r5, r0)
            X.C1007220cCz.LJFF(r1, r4, r2)
            return
        L91:
            r2 = r0
            goto L87
        L93:
            com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel r0 = r4.HV()
            X.0bYm r0 = r0.getDualSkylightBg()
            BV(r0, r4)
            android.widget.FrameLayout r1 = r4.p
            if (r1 != 0) goto La6
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r1 = r2
        La6:
            r0 = 2131104926(0x7f06149e, float:1.782236E38)
            r1.setBackgroundResource(r0)
            goto L65
        Lad:
            r0 = r2
            goto L3d
        Laf:
            r1 = r2
            goto L33
        Lb1:
            com.ss.android.ugc.aweme.container.full.NearByFullScreenFragment r0 = r4.y
            if (r0 != 0) goto L40
            com.ss.android.ugc.aweme.container.full.NearByFullScreenFragment r3 = r4.MV()
            if (r3 != 0) goto L10
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.container.common.fragment.NearbyContainerFragment.PV(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0074  */
    @Override // X.C1B2O, X.InterfaceC1025670cgk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handlePauseP(X.C1690660tzJ r7) {
        /*
            r6 = this;
            java.lang.String r5 = "handlePauseP"
            java.lang.String r4 = "fragment"
            boolean r0 = com.bytedance.timon.scenecontext.SceneContextTracker.push(r6, r5, r4)
            com.bytedance.timon.scenecontext.SceneContextTracker.pop(r0)
            r2 = 0
            r6.D = r2
            java.lang.String r0 = "NearbyContainerFragment"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r5)
            X.1B2O r1 = r6.z
            boolean r0 = r1 instanceof X.C1B2O
            r3 = 0
            if (r0 == 0) goto L26
            if (r1 == 0) goto L26
            boolean r0 = com.bytedance.timon.scenecontext.SceneContextTracker.push(r1, r5, r4)
            r1.handlePauseP(r7)
            com.bytedance.timon.scenecontext.SceneContextTracker.pop(r0)
        L26:
            if (r7 == 0) goto L3e
            int r1 = r7.LIZ
            r0 = 3
            if (r1 == r0) goto L32
            int r1 = r7.LIZ
            r0 = 4
            if (r1 != r0) goto L3e
        L32:
            X.08DE r1 = new X.08DE
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r6.getPageType()
            r1.<init>(r0)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r1)
        L3e:
            com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.NearbyTabPinTopDelegate r0 = r6.IV()
            if (r0 == 0) goto L47
            r0.LIZIZ()
        L47:
            X.0bJW<com.ss.android.ugc.aweme.container.common.lifecycle.NearbyLifecycle> r0 = com.ss.android.ugc.aweme.container.common.lifecycle.NearbyLifecycle.LIZJ
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r6.getPageType()
            com.ss.android.ugc.aweme.container.common.lifecycle.NearbyLifecycle r0 = X.C989090bjk.LIZ(r0)
            if (r0 == 0) goto L56
            r0.LIZIZ(r3)
        L56:
            boolean r0 = X.C012K.LIZ
            if (r0 != 0) goto L74
            X.0bJW<com.ss.android.ugc.aweme.bizmodule.opt.NearbyLocationReminder> r0 = com.ss.android.ugc.aweme.bizmodule.opt.NearbyLocationReminder.LIZIZ
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r6.getPageType()
            com.ss.android.ugc.aweme.bizmodule.opt.NearbyLocationReminder r0 = X.C994450bsO.LIZ(r0)
            if (r0 == 0) goto L6e
            boolean r0 = r0.LIZ()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
        L6e:
            boolean r0 = X.C098S.LIZIZ(r3)
            if (r0 == 0) goto L7d
        L74:
            X.0c2b r0 = X.C1000780c2b.LIZ
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r6.getPageType()
            X.C1000780c2b.LIZLLL(r0, r2)
        L7d:
            X.0bJW<com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base.NearbyTabPopupMenuManager> r0 = com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base.NearbyTabPopupMenuManager.LJIJI
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r6.getPageType()
            com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base.NearbyTabPopupMenuManager r1 = X.C985030bdC.LIZ(r0)
            if (r1 == 0) goto L8e
            com.ss.android.ugc.aweme.bizmodule.common.tabmenu.data.NearbyTabPopupCloseType r0 = com.ss.android.ugc.aweme.bizmodule.common.tabmenu.data.NearbyTabPopupCloseType.LEAVE_FRESH
            r1.LIZLLL(r0, r2)
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.container.common.fragment.NearbyContainerFragment.handlePauseP(X.0tzJ):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.container.common.fragment.INearbyFragment
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onChangeCityEvent(X.C995390btu r9) {
        /*
            r8 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r1 = r9.LJFF
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r8.getPageType()
            if (r1 == r0) goto Le
            return
        Le:
            androidx.fragment.app.FragmentActivity r7 = r8.getActivity()
            if (r7 != 0) goto L15
            return
        L15:
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r8.getPageType()
            com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean r4 = X.C1006140cBF.LJIIJ(r0)
            if (r4 != 0) goto L27
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r8.getPageType()
            com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean r4 = X.C1006140cBF.LIZIZ(r0)
        L27:
            X.0bJW<com.ss.android.ugc.aweme.bizmodule.guide.NearbyTripGuideManager> r0 = com.ss.android.ugc.aweme.bizmodule.guide.NearbyTripGuideManager.LJIIIZ
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r8.getPageType()
            com.ss.android.ugc.aweme.bizmodule.guide.NearbyTripGuideManager r3 = X.C981400bXL.LIZ(r0)
            r6 = 0
            if (r3 == 0) goto L6d
            com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean r0 = r9.LIZ
            java.lang.String r2 = r0.getCode()
            java.lang.String r1 = ""
            if (r2 != 0) goto L3f
            r2 = r1
        L3f:
            if (r4 == 0) goto L48
            java.lang.String r0 = r4.getCode()
            if (r0 == 0) goto L48
            r1 = r0
        L48:
            com.ss.android.ugc.aweme.nearby.NearbyFeedStyle r0 = r8.GV()
            boolean r0 = r3.LJII(r2, r1, r0)
            if (r0 == 0) goto L6d
            X.0bJW<com.bytedance.locallife.aweme.groupon.basic.mob.NearbyMobCommonManager> r0 = com.bytedance.locallife.aweme.groupon.basic.mob.NearbyMobCommonManager.LJI     // Catch: java.lang.Throwable -> L6a
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r3.LIZ     // Catch: java.lang.Throwable -> L6a
            com.bytedance.locallife.aweme.groupon.basic.mob.NearbyMobCommonManager r1 = X.C985020bdB.LIZ(r0)     // Catch: java.lang.Throwable -> L6a
            if (r1 == 0) goto L63
            com.ss.android.ugc.aweme.nearby.NearbyFeedStyle r0 = r8.GV()     // Catch: java.lang.Throwable -> L6a
            r1.LJFF(r4, r0)     // Catch: java.lang.Throwable -> L6a
        L63:
            r5 = 1
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L6f
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L6f
            goto L82
        L6a:
            r4 = move-exception
            r5 = 0
            goto L70
        L6d:
            r5 = 0
            goto L82
        L6f:
            r4 = move-exception
        L70:
            java.lang.String r3 = "c.s.a.u.aw.con.com.fra.nea34"
            java.lang.String r2 = "ochacie"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L82:
            com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment r0 = r8.x
            if (r0 == 0) goto L89
            r0.onChangeCityEvent(r9)
        L89:
            com.ss.android.ugc.aweme.nearby.NearbyFeedStyle r0 = r8.GV()
            if (r5 == 0) goto L93
            com.ss.android.ugc.aweme.nearby.NearbyFeedStyle r0 = r0.opposite()
        L93:
            X.C995370bts.LIZ(r9, r7, r0)
            com.ss.android.ugc.aweme.container.full.NearByFullScreenFragment r0 = r8.y
            if (r0 == 0) goto L9d
            r0.onChangeCityEvent(r9)
        L9d:
            if (r5 == 0) goto La2
            r8.PV(r6)
        La2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.container.common.fragment.NearbyContainerFragment.onChangeCityEvent(X.0btu):void");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        LaunchParams launchParams;
        C1B2O c1b2oMV;
        super.onCreate(bundle);
        C972830bJW<NearbyHalfScreenFmpManager> c972830bJW = NearbyHalfScreenFmpManager.LJIIJ;
        NearbyHalfScreenFmpManager nearbyHalfScreenFmpManagerLIZ = C983220baH.LIZ(getPageType());
        if (nearbyHalfScreenFmpManagerLIZ != null) {
            nearbyHalfScreenFmpManagerLIZ.LIZLLL(StartState.ON_CREATE);
        }
        Bundle arguments = getArguments();
        if (arguments == null || (launchParams = (LaunchParams) arguments.getParcelable("key_nearby_container_launch_params")) == null) {
            launchParams = new LaunchParams(0);
        }
        this.f9271m = launchParams.a;
        FV().LIZJ().LIZLLL(FV().LIZJ().LIZJ());
        HV().showSearchUI(FV().LIZJ().LIZIZ());
        HV().showSwitchBtnUI(FV().LIZJ().LJ());
        if (GV().isDual()) {
            c1b2oMV = KV();
        } else {
            c1b2oMV = MV();
        }
        this.z = c1b2oMV;
        if (getPageType() == NearbyPageType.TAB_NEARBY) {
            this.H = AppMonitor.INSTANCE.getAppEnterBackgroundOb().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(this, 331), 47));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onTabChanged(X.C1008700cFN r4) {
        /*
            r3 = this;
            if (r4 != 0) goto L3
            return
        L3:
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r1 = r3.getPageType()
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType.TAB_NEARBY
            if (r1 == r0) goto Lc
            return
        Lc:
            java.lang.String r1 = r4.LIZIZ
            if (r1 != 0) goto L11
            return
        L11:
            java.lang.String r0 = r4.LIZ
            if (r0 != 0) goto L16
            return
        L16:
            java.lang.String r2 = "HOME"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L1f
            return
        L1f:
            com.ss.android.ugc.aweme.ability.EzHomePage r0 = com.ss.android.ugc.aweme.ability.EzHomePage.INSTANCE
            com.ss.android.ugc.aweme.ability.IMFPageAbility r0 = r0.getIMFPageAbility()
            if (r0 == 0) goto L4f
            boolean r0 = r0.z70()
            if (r0 == 0) goto L4f
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r0 != 0) goto L4f
            java.lang.String r0 = "NEARBY"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L4f
            java.lang.String r0 = "PUBLISH"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L4f
            int r0 = r1.hashCode()
            switch(r0) {
                case -1382453013: goto L50;
                case 2358804: goto L5b;
                case 2614219: goto L66;
                case 117888373: goto L71;
                case 1570034309: goto L7c;
                case 2079338417: goto L87;
                default: goto L4a;
            }
        L4a:
            java.lang.String r0 = ""
        L4c:
            X.C1003340c6j.LIZJ(r0)
        L4f:
            return
        L50:
            java.lang.String r0 = "NOTIFICATION"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L4a
            java.lang.String r0 = "message"
            goto L4c
        L5b:
            java.lang.String r0 = "MALL"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L4a
            java.lang.String r0 = "homepage_ecom"
            goto L4c
        L66:
            java.lang.String r0 = "USER"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L4a
            java.lang.String r0 = "personal_homepage"
            goto L4c
        L71:
            java.lang.String r0 = "FRIENDS"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L4a
            java.lang.String r0 = "homepage_friends"
            goto L4c
        L7c:
            java.lang.String r0 = "FAMILIAR"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L4a
            java.lang.String r0 = "homepage_familiar"
            goto L4c
        L87:
            java.lang.String r0 = "FOLLOW"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L4a
            java.lang.String r0 = "homepage_follow"
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.container.common.fragment.NearbyContainerFragment.onTabChanged(X.0cFN):void");
    }

    @Override // X.C1B2O, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setUserVisibleHint ; isVisibleToUser : ");
        sb.append(z);
        CrashlyticsWrapper.log("NearbyContainerFragment", StringBuilderCache.release(sb));
        C1B2O c1b2o = this.z;
        Boolean boolValueOf = null;
        if ((c1b2o instanceof C1B2O) && c1b2o != null) {
            c1b2o.setUserVisibleHint(z);
        }
        if (z) {
            C972830bJW<NearbyHalfScreenFmpManager> c972830bJW = NearbyHalfScreenFmpManager.LJIIJ;
            NearbyHalfScreenFmpManager nearbyHalfScreenFmpManagerLIZ = C983220baH.LIZ(getPageType());
            if (nearbyHalfScreenFmpManagerLIZ != null) {
                nearbyHalfScreenFmpManagerLIZ.LIZLLL(StartState.ON_RESUME);
            }
            NearbyPageType pageType = getPageType();
            Intrinsics.checkNotNullParameter(pageType, "pageType");
            C988360biZ.LIZ.put(pageType.name(), Boolean.TRUE);
            C1002590c5W.LIZJ(pageType, "nearby_bubble_guide").storeLong("nearby_bubble_last_enter_nearby", System.currentTimeMillis());
        }
        if (!C012K.LIZ) {
            C972830bJW<NearbyLocationReminder> c972830bJW2 = NearbyLocationReminder.LIZIZ;
            NearbyLocationReminder nearbyLocationReminderLIZ = C994450bsO.LIZ(getPageType());
            if (nearbyLocationReminderLIZ != null) {
                boolValueOf = Boolean.valueOf(nearbyLocationReminderLIZ.LIZ());
            }
            if (C098S.LIZ(boolValueOf)) {
                C1000780c2b c1000780c2b = C1000780c2b.LIZ;
                C1000780c2b.LIZLLL(getPageType(), z);
            }
        }
        CV();
        NV();
    }

    public static final void EV(NearbyContainerFragment nearbyContainerFragment) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        C995350btq c995350btq;
        NearbyUndertakeScene nearbyUndertakeScene;
        NearByFullScreenFragment nearByFullScreenFragment;
        C989600bkZ c989600bkZ;
        Boolean boolValueOf3;
        C993790brK undertakeParams;
        NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel;
        nearbyContainerFragment.getClass();
        C972480bIx c972480bIx = NewNearbyUndertakeManager.Companion;
        NearbyPageType pageType = nearbyContainerFragment.getPageType();
        c972480bIx.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(pageType);
        Boolean boolValueOf4 = null;
        if (newNearbyUndertakeManagerLIZ != null) {
            boolValueOf = Boolean.valueOf(newNearbyUndertakeManagerLIZ.isFullFirstResultGet());
        } else {
            boolValueOf = null;
        }
        boolean zLIZLLL = C547560LSt.LIZLLL(boolValueOf, false);
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ2 = C972480bIx.LIZ(nearbyContainerFragment.getPageType());
        if (newNearbyUndertakeManagerLIZ2 != null) {
            boolValueOf2 = Boolean.valueOf(newNearbyUndertakeManagerLIZ2.isDualFirstResultGet());
        } else {
            boolValueOf2 = null;
        }
        boolean zLIZLLL2 = C547560LSt.LIZLLL(boolValueOf2, false);
        NearByFullScreenFragment nearByFullScreenFragment2 = nearbyContainerFragment.y;
        if (nearByFullScreenFragment2 != null && (nearbyFullScreenFragmentPanel = nearByFullScreenFragment2.L) != null) {
            c995350btq = nearbyFullScreenFragmentPanel.F4;
        } else {
            c995350btq = null;
        }
        if (zLIZLLL) {
            if (zLIZLLL2) {
                nearbyUndertakeScene = NearbyUndertakeScene.ALL;
            } else {
                nearbyUndertakeScene = NearbyUndertakeScene.FULL;
            }
        } else {
            if (zLIZLLL2) {
                nearbyUndertakeScene = NearbyUndertakeScene.DUAL;
            }
            nearByFullScreenFragment = nearbyContainerFragment.y;
            if (nearByFullScreenFragment == null && (c989600bkZ = nearByFullScreenFragment.I) != null) {
                c989600bkZ.LIZIZ(1);
                return;
            }
        }
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ3 = C972480bIx.LIZ(nearbyContainerFragment.getPageType());
        if (newNearbyUndertakeManagerLIZ3 != null && (undertakeParams = newNearbyUndertakeManagerLIZ3.getUndertakeParams()) != null) {
            boolValueOf3 = Boolean.valueOf(undertakeParams.LJIILJJIL);
        } else {
            boolValueOf3 = null;
        }
        if (C547560LSt.LIZLLL(boolValueOf3, false)) {
            CrashlyticsWrapper.log(4, "NearbyForceSwitchCity", "not cold start clearForceCity, under take without force city, change to current\"");
            EventBusWrapper.post(new C995390btu(C1006140cBF.LIZIZ(nearbyContainerFragment.getPageType()), true, nearbyContainerFragment.getPageType(), true));
        } else {
            CrashlyticsWrapper.log(4, "NearbyForceSwitchCity", "not cold start, no need clear");
            EventBusWrapper.post(new C994460bsP(false, nearbyUndertakeScene, nearbyContainerFragment.getPageType(), 39));
        }
        if (c995350btq != null) {
            NearbyPageType pageType2 = nearbyContainerFragment.getPageType();
            Intrinsics.checkNotNullParameter(pageType2, "pageType");
            if (!c995350btq.LIZIZ) {
                c995350btq.LIZ = false;
            } else {
                C993790brK c993790brKLJIIL = C989900bl3.LJIIL(pageType2);
                if (c993790brKLJIIL != null) {
                    boolValueOf4 = Boolean.valueOf(c993790brKLJIIL.LJJIJIIJIL);
                }
                if (!C547560LSt.LIZLLL(boolValueOf4, false)) {
                    c995350btq.LIZ = false;
                } else {
                    int i = c995350btq.LIZLLL.getInt("bubble_show_times", 0);
                    Lazy lazy = NearbyLabelJumpSetting.LIZIZ;
                    if (i >= ((C391901Xm) lazy.getValue()).LIZIZ()) {
                        c995350btq.LIZIZ = false;
                        c995350btq.LIZ = false;
                    } else if (C1042450d7o.LIZLLL(((C391901Xm) lazy.getValue()).LIZ(), c995350btq.LIZLLL.getLong("last_bubble_show_time", 0L))) {
                        c995350btq.LIZIZ = false;
                        c995350btq.LIZ = false;
                    } else {
                        c995350btq.LIZ = true;
                    }
                }
            }
        }
        nearByFullScreenFragment = nearbyContainerFragment.y;
        if (nearByFullScreenFragment == null) {
        }
    }

    public static void JV(C1B2O c1b2o, C1B2O c1b2o2) {
        c1b2o.setUserVisibleHint(true);
        c1b2o.handlePageResume(false);
        C1690660tzJ c1690660tzJ = new C1690660tzJ(8, 2, 0);
        boolean zPush = SceneContextTracker.push(c1b2o, "handleResumeP", "fragment");
        c1b2o.handleResumeP(c1690660tzJ);
        SceneContextTracker.pop(zPush);
        c1b2o2.setUserVisibleHint(false);
        c1b2o2.handlePageStop(false);
        C1690660tzJ c1690660tzJ2 = new C1690660tzJ(8, 2, 0);
        boolean zPush2 = SceneContextTracker.push(c1b2o2, "handlePauseP", "fragment");
        c1b2o2.handlePauseP(c1690660tzJ2);
        SceneContextTracker.pop(zPush2);
    }

    public static final void BV(C982290bYm c982290bYm, NearbyContainerFragment nearbyContainerFragment) {
        SmartImageView smartImageView = null;
        if (c982290bYm == null) {
            SmartImageView smartImageView2 = nearbyContainerFragment.q;
            if (smartImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivContainerBg");
                smartImageView2 = null;
            }
            smartImageView2.setBackgroundResource(R.color.transparent);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.color.transparent);
            SmartImageView smartImageView3 = nearbyContainerFragment.q;
            if (smartImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivContainerBg");
            } else {
                smartImageView = smartImageView3;
            }
            lightenImageRequestBuilderLoad.intoImageView(smartImageView);
            lightenImageRequestBuilderLoad.display();
            return;
        }
        UrlStruct urlStruct = c982290bYm.LIZIZ;
        if (urlStruct == null && (urlStruct = c982290bYm.LIZ) == null) {
            SmartImageView smartImageView4 = nearbyContainerFragment.q;
            if (smartImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivContainerBg");
                smartImageView4 = null;
            }
            smartImageView4.setBackgroundResource(c982290bYm.LIZJ);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.color.transparent);
            SmartImageView smartImageView5 = nearbyContainerFragment.q;
            if (smartImageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivContainerBg");
            } else {
                smartImageView = smartImageView5;
            }
            lightenImageRequestBuilderLoad2.intoImageView(smartImageView);
            lightenImageRequestBuilderLoad2.display();
            return;
        }
        SmartImageView smartImageView6 = nearbyContainerFragment.q;
        if (smartImageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivContainerBg");
            smartImageView6 = null;
        }
        smartImageView6.setBackgroundResource(R.color.transparent);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(new BaseImageUrlModel(urlStruct.getUrlListImpl()));
        lightenImageRequestBuilderLoad3.callerId("nearby_container");
        lightenImageRequestBuilderLoad3.placeholder(c982290bYm.LIZJ);
        lightenImageRequestBuilderLoad3.actualImageScaleType(ScaleType.FIT_XY);
        SmartImageView smartImageView7 = nearbyContainerFragment.q;
        if (smartImageView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivContainerBg");
        } else {
            smartImageView = smartImageView7;
        }
        lightenImageRequestBuilderLoad3.intoImageView(smartImageView);
        lightenImageRequestBuilderLoad3.display();
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        C1B2O c1b2o = this.z;
        Intrinsics.checkNotNull(c1b2o, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        fragmentTransactionBeginTransaction.add(R.id.i2__res_0x7f0a3e1a, c1b2o);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            bottomTabAbility.e31();
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            topTabAbility.refreshTheme(Boolean.FALSE);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i29);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.p = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m_g_res_0x7f0a593c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.q = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i2__res_0x7f0a3e1a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.r = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jm5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.s = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jm4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f9272t = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zva);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.u = (NearbyTabPopupMenu) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        C988360biZ.LIZ(getPageType());
        C972830bJW<NearbyTabPopupMenuManager> c972830bJW = NearbyTabPopupMenuManager.LJIJI;
        NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ = C985030bdC.LIZ(getPageType());
        if (nearbyTabPopupMenuManagerLIZ != null) {
            NearbyTabPopupMenu menu = this.u;
            if (menu == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabPopupMenu");
                menu = null;
            }
            InterfaceC1002600c5X containerAbility = FV();
            NearbyContainerViewModel nearbyContainerVM = HV();
            Intrinsics.checkNotNullParameter(menu, "menu");
            Intrinsics.checkNotNullParameter(containerAbility, "containerAbility");
            Intrinsics.checkNotNullParameter(nearbyContainerVM, "nearbyContainerVM");
            if (nearbyTabPopupMenuManagerLIZ.LJII()) {
                nearbyTabPopupMenuManagerLIZ.LIZIZ = new WeakReference<>(menu);
                nearbyTabPopupMenuManagerLIZ.LJ = new NearbyTabPopupMenuBubbleManager();
                C1001630c3y c1001630c3y = new C1001630c3y(nearbyTabPopupMenuManagerLIZ.LIZ);
                nearbyTabPopupMenuManagerLIZ.LJFF = c1001630c3y;
                menu.LJIIIIZZ(nearbyTabPopupMenuManagerLIZ.LIZ, containerAbility, nearbyContainerVM, c1001630c3y);
            }
        }
    }

    @Override // X.InterfaceC994470bsQ
    public final void s(String str, String str2) {
        String str3;
        String str4;
        C979700bUb undertakeCityHandler;
        JSONObject jSONObject;
        String strOptString;
        String strOptString2;
        C979700bUb undertakeCityHandler2;
        JSONObject jSONObject2;
        String strOptString3;
        C979700bUb undertakeCityHandler3;
        JSONObject jSONObject3;
        String str5 = "";
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        this.F = str3;
        if (str2 == null) {
            str4 = "";
        } else {
            str4 = str2;
        }
        this.G = str4;
        C994330bsC.LJIIJJI(getPageType(), getActivity(), str, str2, new ALambdaS234S1100000_23(this, str, 1));
        C994330bsC.LJIIL(getPageType(), getActivity(), str, str2);
        C972480bIx c972480bIx = NewNearbyUndertakeManager.Companion;
        NearbyPageType pageType = getPageType();
        c972480bIx.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(pageType);
        if (newNearbyUndertakeManagerLIZ != null && (undertakeCityHandler = newNearbyUndertakeManagerLIZ.getUndertakeCityHandler()) != null && (jSONObject = undertakeCityHandler.LIZLLL) != null && (strOptString = jSONObject.optString("city_code")) != null && strOptString.length() > 0) {
            NearbyCities.CityBean cityBean = new NearbyCities.CityBean();
            NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ2 = C972480bIx.LIZ(getPageType());
            if (newNearbyUndertakeManagerLIZ2 == null || (undertakeCityHandler3 = newNearbyUndertakeManagerLIZ2.getUndertakeCityHandler()) == null || (jSONObject3 = undertakeCityHandler3.LIZLLL) == null || (strOptString2 = jSONObject3.optString("roam_city_name")) == null) {
                strOptString2 = "";
            }
            cityBean.setName(strOptString2);
            NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ3 = C972480bIx.LIZ(getPageType());
            if (newNearbyUndertakeManagerLIZ3 != null && (undertakeCityHandler2 = newNearbyUndertakeManagerLIZ3.getUndertakeCityHandler()) != null && (jSONObject2 = undertakeCityHandler2.LIZLLL) != null && (strOptString3 = jSONObject2.optString("city_code")) != null) {
                str5 = strOptString3;
            }
            cityBean.setCode(str5);
            C1006140cBF.LJIJJLI(cityBean);
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewLJIIIZ;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (GrouponRefreshRefactorExp.LIZ() && getPageType() == NearbyPageType.TAB_GROUP_BUY && viewGroup != null) {
            View viewLIZ = C1003890c7c.LIZ(R.layout.__res_0x7f0d26b8, viewGroup);
            this.o = viewLIZ;
            if (viewLIZ == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flRoot");
                return null;
            }
            return viewLIZ;
        }
        C983940bbR c983940bbR = NearbyC2MultiTabOptExperiment.LIZ;
        if (NearbyC2MultiTabOptExperiment.LJ(getPageType()) && (viewLJIIIZ = C2236081CXb.LIZIZ.LJIIIZ(R.layout.__res_0x7f0d26b8, getContext(), "homepage_groupon")) != null) {
            this.o = viewLJIIIZ;
            return viewLJIIIZ;
        }
        if (getPageType() == NearbyPageType.TAB_NEARBY && ElseTabPreloadExp.LIZ()) {
            Nita nita = Nita.INSTANCE;
            if (nita.hasNitaView("nearby_container_nita_tag")) {
                INitaView nitaView = nita.getNitaView("nearby_container_nita_tag");
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                View view = nitaView.getView(R.layout.__res_0x7f0d26b8, fragmentActivityRequireActivity, true);
                this.o = view;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flRoot");
                    return null;
                }
                return view;
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d26b8, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
