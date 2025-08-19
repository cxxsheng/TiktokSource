package com.ss.android.ugc.aweme.modules.videoInfo.mix;

import X.C08F8;
import X.C092D;
import X.C09C8;
import X.C1686330tsK;
import X.C1697090u9g;
import X.C19362010iF;
import X.C23493092i;
import X.C549390LZu;
import X.InterfaceC1341470ku6;
import Y.ACListenerS42S0100000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatusStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public final class MixCollectComponent implements InterfaceC1341470ku6, ByteXGenericLifecycleObserver {
    public final View a;
    public final String b;
    public final Function1<Boolean, Unit> c;
    public int d;
    public boolean e;
    public final FragmentActivity f;
    public final C549390LZu g;
    public final CollectActionPresenter h;
    public DuxPopupNotice i;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        EventBusWrapper.register(this);
        this.g.getClass();
    }

    public final void LIZ() {
        int i;
        String str;
        MixStruct value = this.g.a.getValue();
        if (value == null) {
            return;
        }
        MixStatusStruct mixStatusStruct = value.status;
        boolean z = false;
        if (mixStatusStruct != null && mixStatusStruct.isCollected() == 1) {
            i = 1;
        } else {
            i = 0;
        }
        this.d = i ^ 1;
        this.e = true;
        this.h.sendRequest(5, value.mixId, Integer.valueOf(this.d));
        Function1<Boolean, Unit> function1 = this.c;
        if (this.d == 1) {
            z = true;
        }
        function1.invoke(Boolean.valueOf(z));
        Aweme value2 = this.g.d.getValue();
        if (value2 == null) {
            return;
        }
        C1686330tsK value3 = C092D.LIZIZ(this.f).d.getValue();
        if (value3 == null || (str = value3.d) == null) {
            str = "";
        }
        String str2 = null;
        if (this.d == 0) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("log_pb", C23493092i.LIZ(this.f, value2.getAid()));
            eventMapBuilder.appendParam("enter_from", str);
            MixStruct mixInfo = value2.getMixInfo();
            if (mixInfo != null) {
                str2 = mixInfo.mixId;
            }
            eventMapBuilder.appendParam("compilation_id", str2);
            eventMapBuilder.appendParam("author_id", value2.getAuthorUid());
            eventMapBuilder.appendParam("is_related_video_page", ProfileManager.VERSION);
            C08F8.LIZIZ(eventMapBuilder, this.a);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("cancel_favourite_compilation", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.modules.videoInfo.mix.MixCollectComponent", "com.ss.android.ugc.aweme.modules.videoInfo.mix.MixCollectComponent", "requestCollect", "()V", "0");
            return;
        }
        EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
        eventMapBuilder2.appendParam("log_pb", C23493092i.LIZ(this.f, value2.getAid()));
        eventMapBuilder2.appendParam("enter_from", str);
        MixStruct mixInfo2 = value2.getMixInfo();
        if (mixInfo2 != null) {
            str2 = mixInfo2.mixId;
        }
        eventMapBuilder2.appendParam("compilation_id", str2);
        eventMapBuilder2.appendParam("author_id", value2.getAuthorUid());
        eventMapBuilder2.appendParam("is_related_video_page", ProfileManager.VERSION);
        C08F8.LIZIZ(eventMapBuilder2, this.a);
        C1697090u9g.LIZJ(eventMapBuilder2, value2, str, "favourite_compilation");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("favourite_compilation", eventMapBuilder2.builder(), "com.ss.android.ugc.aweme.modules.videoInfo.mix.MixCollectComponent", "com.ss.android.ugc.aweme.modules.videoInfo.mix.MixCollectComponent", "requestCollect", "()V", "0");
    }

    @Override // X.InterfaceC1341470ku6
    public final void onCollectFailed(Exception exc) {
        boolean z = false;
        this.e = false;
        MixStruct value = this.g.a.getValue();
        if (value == null) {
            return;
        }
        Function1<Boolean, Unit> function1 = this.c;
        MixStatusStruct mixStatusStruct = value.status;
        if (mixStatusStruct != null && mixStatusStruct.isCollected() == 1) {
            z = true;
        }
        function1.invoke(Boolean.valueOf(z));
    }

    @Subscribe
    public final void updateCollectStatus(C09C8 mixAddCollectEvent) {
        String str;
        Intrinsics.checkNotNullParameter(mixAddCollectEvent, "mixAddCollectEvent");
        MixStruct value = this.g.a.getValue();
        if (value != null && (str = mixAddCollectEvent.LIZ) != null) {
            boolean z = false;
            if (StringsKt__StringsJVMKt.equals$default(str, value.mixId, false, 2, null)) {
                MixStatusStruct mixStatusStruct = value.status;
                if (mixStatusStruct != null && mixStatusStruct.isCollected() == mixAddCollectEvent.LIZIZ) {
                    return;
                }
                MixStatusStruct mixStatusStruct2 = value.status;
                if (mixStatusStruct2 != null) {
                    mixStatusStruct2.setCollected(mixAddCollectEvent.LIZIZ);
                }
                Function1<Boolean, Unit> function1 = this.c;
                if (mixAddCollectEvent.LIZIZ == 1) {
                    z = true;
                }
                function1.invoke(Boolean.valueOf(z));
            }
        }
    }

    @Override // X.InterfaceC1341470ku6
    public final void onCollectSuccess(BaseResponse baseResponse) {
        this.e = false;
        MixStruct value = this.g.a.getValue();
        if (value == null) {
            return;
        }
        MixStatusStruct mixStatusStruct = value.status;
        if (mixStatusStruct != null) {
            mixStatusStruct.setCollected(this.d);
        }
        this.g.getClass();
        EventBusWrapper.post(new C09C8(this.d, null, value.mixId));
        if (this.f.isFinishing()) {
            return;
        }
        int i = this.d;
        if (i == 0) {
            DuxToast.showText(this.f, "取消收藏成功");
            return;
        }
        if (i != 1) {
            return;
        }
        DuxPopupNotice duxPopupNotice = this.i;
        if (duxPopupNotice != null) {
            duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
        DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(this.f, C19362010iF.LIZIZ);
        builder.setLeftTitle("收藏成功");
        builder.setLeftIcon(R.drawable.__res_0x7f082b89);
        builder.setRightTitle("去看看");
        builder.setRightIconAttrs(AFLambdaS353S0000000_1.get$arr$(347));
        builder.setPopViewClickAction(new ALambdaS904S0100000_20(this, 259));
        builder.setOutsideTouchable(true);
        builder.setEnableAutoDismiss(true);
        Object parent = this.a.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        builder.setAnchorView((View) parent);
        builder.setYOffset((int) UIUtils.dip2Px(this.f, 60.0f));
        DuxPopupNotice duxPopupNoticeBuild = builder.build();
        duxPopupNoticeBuild.show();
        this.i = duxPopupNoticeBuild;
    }

    public MixCollectComponent(Fragment fragment, DuxButton view, String enterFrom, Function1 bind) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(bind, "bind");
        this.a = view;
        this.b = enterFrom;
        this.c = bind;
        this.d = 1;
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.f = fragmentActivityRequireActivity;
        this.g = (C549390LZu) ViewModelProviders.of(fragmentActivityRequireActivity).get(C549390LZu.class);
        CollectActionPresenter collectActionPresenter = new CollectActionPresenter();
        this.h = collectActionPresenter;
        collectActionPresenter.LJJ(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(this, 430));
    }
}
