package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C0G0D;
import X.C0QNA;
import X.C1682500tm9;
import X.C1BXO;
import X.C788130Up6;
import X.C818150VwQ;
import X.C847903Cw;
import X.InterfaceC1005800cAh;
import X.InterfaceC1114450ezw;
import X.InterfaceC1675940tbZ;
import Y.AObjectS170S0100000_33;
import Y.AObserverS382S0200000_1;
import android.view.Surface;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.adapter.MusicPlayerDelegate;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.seekbar.PlayerControllerVideoStatusEvent;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public final class IMGreetCardPresenter extends C818150VwQ implements InterfaceC1114450ezw {
    public static final Set<String> g = new LinkedHashSet();
    public boolean a;
    public C847903Cw b;
    public InterfaceC1675940tbZ c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS864S0100000_33(this, 406));
    public boolean e;
    public int f;

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ Surface getSurface() {
        return null;
    }

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ boolean isUseTextureViewDirectly() {
        return false;
    }

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ boolean useForSharePlayer() {
        return false;
    }

    public final MusicPlayerDelegate U() {
        return (MusicPlayerDelegate) this.d.getValue();
    }

    public final Aweme getAweme() {
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            return videoItemParams.getAweme();
        }
        return null;
    }

    @Override // X.InterfaceC1114450ezw
    public final String getMusicURL() {
        String musicURL;
        InterfaceC1675940tbZ interfaceC1675940tbZ = this.c;
        if (interfaceC1675940tbZ == null || (musicURL = interfaceC1675940tbZ.getMusicURL()) == null) {
            return "";
        }
        return musicURL;
    }

    @Override // X.InterfaceC20091213cZ
    public final FrameLayout getPlayViewContainer() {
        return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.zd1);
    }

    public final void T() {
        String eventType = this.videoItemParams.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        boolean zV = V(eventType);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doOnResume: lazySelect=");
        sb.append(this.e);
        sb.append(", lazyPosition=");
        sb.append(this.f);
        sb.append(", isInvisibleToUser=");
        sb.append(zV);
        C1682500tm9.LIZIZ(StringBuilderCache.release(sb));
        if (zV) {
            return;
        }
        if (this.e) {
            this.e = false;
            onPageSelected(this.f);
            return;
        }
        MusicPlayerDelegate musicPlayerDelegateU = U();
        musicPlayerDelegateU.LIZLLL = true;
        musicPlayerDelegateU.LIZIZ(3);
        InterfaceC1675940tbZ interfaceC1675940tbZ = this.c;
        if (interfaceC1675940tbZ == null) {
            return;
        }
        interfaceC1675940tbZ.X0();
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        String aid;
        super.unBindSafe();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unBindSafe: aid=");
        Aweme aweme = getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C1682500tm9.LIZIZ(StringBuilderCache.release(sb));
        MusicPlayerDelegate musicPlayerDelegateU = U();
        musicPlayerDelegateU.getClass();
        if (EventBusWrapper.isRegistered(musicPlayerDelegateU)) {
            EventBusWrapper.unregister(musicPlayerDelegateU);
        }
        musicPlayerDelegateU.LJ.clear();
        InterfaceC1675940tbZ interfaceC1675940tbZ = this.c;
        if (interfaceC1675940tbZ != null) {
            interfaceC1675940tbZ.unBind();
        }
        EventBusWrapper.unregister(this);
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        String aid;
        super.onBindSafe(qModel);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBindSafe: aid=");
        Aweme aweme = getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C1682500tm9.LIZIZ(StringBuilderCache.release(sb));
        U().LIZ();
        InterfaceC1675940tbZ interfaceC1675940tbZ = this.c;
        if (interfaceC1675940tbZ != null) {
            interfaceC1675940tbZ.bind(getAweme());
        }
        EventBusWrapper.register(this);
    }

    public final void onPageSelected(int i) {
        String awemeUniqueKey;
        C847903Cw c847903Cw;
        MutableLiveData<String> mutableLiveData;
        FeedEventCardInfo feedEventCardInfo;
        this.a = true;
        MusicPlayerDelegate musicPlayerDelegateU = U();
        musicPlayerDelegateU.LIZLLL = true;
        musicPlayerDelegateU.LIZIZ(1);
        InterfaceC1675940tbZ interfaceC1675940tbZ = this.c;
        if (interfaceC1675940tbZ != null) {
            interfaceC1675940tbZ.onViewHolderSelected(i);
        }
        InterfaceC1675940tbZ interfaceC1675940tbZ2 = this.c;
        String str = null;
        if (interfaceC1675940tbZ2 != null && (awemeUniqueKey = interfaceC1675940tbZ2.getAwemeUniqueKey()) != null && !StringsKt__StringsKt.isBlank(awemeUniqueKey) && g.add(awemeUniqueKey) && (c847903Cw = this.b) != null && (mutableLiveData = c847903Cw.a) != null) {
            Aweme aweme = getAweme();
            if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null) {
                str = feedEventCardInfo.businessId;
            }
            mutableLiveData.setValue(str);
        }
    }

    @Subscribe
    public final void onPlayerControllerVideoStatusEvent(PlayerControllerVideoStatusEvent playerControllerVideoStatusEvent) {
        String aid;
        if (playerControllerVideoStatusEvent == null) {
            return;
        }
        Aweme aweme = playerControllerVideoStatusEvent.LIZ;
        String aid2 = null;
        if (aweme != null && (aid = aweme.getAid()) != null && !StringsKt__StringsKt.isBlank(aid)) {
            Aweme aweme2 = getAweme();
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            if (Intrinsics.areEqual(aid, aid2)) {
                int i = playerControllerVideoStatusEvent.LIZJ;
                if (i != 1) {
                    if (i == 2) {
                        T();
                        return;
                    }
                    return;
                }
                MusicPlayerDelegate musicPlayerDelegateU = U();
                musicPlayerDelegateU.LIZLLL = false;
                musicPlayerDelegateU.LIZIZ(2);
                InterfaceC1675940tbZ interfaceC1675940tbZ = this.c;
                if (interfaceC1675940tbZ == null) {
                    return;
                }
                interfaceC1675940tbZ.Y0();
            }
        }
    }

    public final boolean V(String str) {
        Boolean boolValueOf;
        if (!Intrinsics.areEqual(ActivityStack.getValidTopActivity(), this.videoItemParams.fragment.getActivity())) {
            return true;
        }
        if (Intrinsics.areEqual(str, "homepage_familiar")) {
            Fragment fragment = this.videoItemParams.fragment;
            FragmentActivity activity = fragment.getActivity();
            if (activity != null) {
                FamiliarTabService familiarTabService = FamiliarTabService.INSTANCE;
                if (C0G0D.LIZLLL(Boolean.valueOf(familiarTabService.baseService().LLIIL(activity))) && C0G0D.LIZLLL(Boolean.valueOf(familiarTabService.baseService().LLJI(activity)))) {
                    ActivityResultCaller parentFragment = fragment.getParentFragment();
                    if (!(parentFragment instanceof C1BXO) || Intrinsics.areEqual(((C1BXO) parentFragment).Gv(), "friend_moment")) {
                        return false;
                    }
                }
            }
        } else if (Intrinsics.areEqual(str, "homepage_hot")) {
            FragmentActivity activity2 = this.videoItemParams.fragment.getActivity();
            if (activity2 != null) {
                C788130Up6.LIZ.getClass();
                InterfaceC1005800cAh interfaceC1005800cAh = (InterfaceC1005800cAh) C788130Up6.LJFF(InterfaceC1005800cAh.class, activity2);
                if (interfaceC1005800cAh != null) {
                    boolValueOf = Boolean.valueOf(interfaceC1005800cAh.isUnderRecommendFeed());
                } else {
                    boolValueOf = null;
                }
                if (!C0G0D.LIZLLL(boolValueOf)) {
                    return true;
                }
                return false;
            }
        } else {
            return false;
        }
        return true;
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        super.observeVM(fragment);
        if (fragment != null && fragment.getActivity() != null) {
            InterfaceC1675940tbZ interfaceC1675940tbZ = this.c;
            if (interfaceC1675940tbZ != null) {
                interfaceC1675940tbZ.setContext(new C0QNA(this.videoItemParams.fragment));
            }
            Fragment fragment2 = this.videoItemParams.fragment;
            if (fragment2 != null) {
                this.b = (C847903Cw) ViewModelProviders.of(fragment2).get(C847903Cw.class);
            }
            FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
            W(feedItemFragmentVM.S4, fragment, new AObjectS170S0100000_33(this, 214));
            W(feedItemFragmentVM.b, fragment, new AObjectS170S0100000_33(this, 215));
            W(feedItemFragmentVM.e, fragment, new AObjectS170S0100000_33(this, 216));
            W(feedItemFragmentVM.W, fragment, new AObjectS170S0100000_33(this, 217));
            W(feedItemFragmentVM.K4, fragment, new AObjectS170S0100000_33(this, 218));
            W(feedItemFragmentVM.f, fragment, new AObjectS170S0100000_33(this, 219));
            W(feedItemFragmentVM.L4, fragment, new AObjectS170S0100000_33(this, 220));
        }
    }

    public final <T> void W(QLiveData<T> qLiveData, LifecycleOwner lifecycleOwner, Observer<T> observer) {
        qLiveData.observe(lifecycleOwner, new AObserverS382S0200000_1(this, observer, 5));
    }
}
