package com.bytedance.android.window.shop.home.presenter;

import X.AbstractC281970Aue;
import X.C06TT;
import X.C0DTW;
import X.C0NP7;
import X.C0O0W;
import X.C337620D5h;
import X.C405630Foc;
import X.C408440Ft9;
import X.C606020Nj3;
import X.C607140Nkr;
import X.C607860Nm1;
import X.C607870Nm2;
import X.C607880Nm3;
import X.C607900Nm5;
import X.C607960NmB;
import X.C609660Nov;
import X.C612260Nt7;
import X.C612510NtW;
import Y.AConsumerS101S0100000_14;
import Y.AObjectS152S0100000_14;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.ECUrlBuilder;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.window.base.shop.ECWindowFansClubResponse;
import com.bytedance.android.ec.window.base.shop.WindowFansClubInfo;
import com.bytedance.android.ec.window.base.shop.WindowFansClubScene;
import com.bytedance.android.ec.window.base.view.ECWindowLiveCircleView;
import com.bytedance.android.window.shop.eventcard.windowevent.staticevent.WindowFollowStateChangedEvent;
import com.bytedance.android.window.shop.home.ECWindowDialogFragment;
import com.bytedance.android.window.shop.home.ECWindowParam;
import com.bytedance.android.window.shop.home.presenter.ECWindowInfoPresenterBase;
import com.bytedance.android.window.shop.home.presenter.plugin.ECWindowFansClubPlugin;
import com.bytedance.android.window.shop.home.presenter.plugin.ECWindowFollowFromCouponPlugin;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.repository.api.ECWindowApi;
import com.bytedance.android.window.shop.repository.dto.WindowFollowCommitDTO;
import com.bytedance.android.window.shop.repository.dto.WindowFollowDeleteDTO;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ECWindowInfoPresenterBase extends AbsECWindowPresenter implements View.OnClickListener, ByteXGenericLifecycleObserver {

    /* renamed from: m, reason: collision with root package name */
    public boolean f7332m;
    public boolean n;
    public String o;
    public ViewGroup p;
    public SimpleDraweeView q;
    public final int h = 1461065763;
    public final int i = -41884;
    public final int j = -52412;
    public final int k = 253106211;
    public final int[] l = {872349776, 872349776};
    public final C607960NmB r = new C607960NmB();
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 672));

    /* renamed from: t, reason: collision with root package name */
    public final C607900Nm5 f7333t = new IECJsEventSubscriber() { // from class: X.0Nm5
        @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
        public void onReceiveJsEvent(JSONObject params) {
            boolean z;
            Intrinsics.checkNotNullParameter(params, "params");
            int iOptInt = params.optInt("follow_status");
            int iOptInt2 = params.optInt("update_from_remote");
            ECWindowInfoPresenterBase eCWindowInfoPresenterBase = this.LIZ;
            if (iOptInt == 1) {
                z = true;
            } else {
                z = false;
            }
            eCWindowInfoPresenterBase.o0(z);
            if (iOptInt2 == 1) {
                this.LIZ.a0().ll1();
            }
        }
    };
    public final C607860Nm1 u = new IECJsEventSubscriber() { // from class: X.0Nm1
        @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
        public void onReceiveJsEvent(JSONObject params) {
            Intrinsics.checkNotNullParameter(params, "params");
            boolean zOptBoolean = params.optBoolean("success");
            String strOptString = params.optString("author_id");
            int iOptInt = params.optInt("level");
            if (Intrinsics.areEqual(strOptString, this.LIZ.a0().i.getAuthorId()) && zOptBoolean) {
                ECWindowInfoPresenterBase eCWindowInfoPresenterBase = this.LIZ;
                eCWindowInfoPresenterBase.n = true;
                eCWindowInfoPresenterBase.o = String.valueOf(iOptInt);
                Integer followStatus = this.LIZ.a0().i.getFollowStatus();
                if (followStatus != null && followStatus.intValue() == 0) {
                    this.LIZ.a0().i.setFollowStatus(1);
                    this.LIZ.a0().f7346t.LIZ(Boolean.TRUE);
                }
                ECWindowInfoPresenterBase eCWindowInfoPresenterBase2 = this.LIZ;
                eCWindowInfoPresenterBase2.r0(eCWindowInfoPresenterBase2.o, true, true);
            }
        }
    };
    public final C607880Nm3 v = new IECJsEventSubscriber() { // from class: X.0Nm3
        @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
        public void onReceiveJsEvent(JSONObject params) {
            Intrinsics.checkNotNullParameter(params, "params");
            boolean zOptBoolean = params.optBoolean("success");
            if (Intrinsics.areEqual(params.optString("author_id"), this.LIZ.a0().i.getAuthorId()) && zOptBoolean) {
                ECWindowInfoPresenterBase eCWindowInfoPresenterBase = this.LIZ;
                eCWindowInfoPresenterBase.n = false;
                eCWindowInfoPresenterBase.r0(null, true, false);
            }
        }
    };
    public final C607870Nm2 w = new IECJsEventSubscriber() { // from class: X.0Nm2
        @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
        public void onReceiveJsEvent(JSONObject params) {
            Intrinsics.checkNotNullParameter(params, "params");
            String strOptString = params.optString("author_id");
            int iOptInt = params.optInt("level");
            if (Intrinsics.areEqual(strOptString, this.LIZ.a0().i.getAuthorId()) && !Intrinsics.areEqual(String.valueOf(iOptInt), this.LIZ.o)) {
                this.LIZ.r0(String.valueOf(iOptInt), true, true);
            }
        }
    };

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public int k0() {
        return this.k;
    }

    public int m0() {
        return this.h;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        d0().getLifecycle().removeObserver(this);
    }

    public final boolean n0() {
        SimpleDraweeView simpleDraweeView = this.q;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headImg");
            simpleDraweeView = null;
        }
        return Intrinsics.areEqual(simpleDraweeView.getTag(), "scene_head");
    }

    public void q0() {
        if (n0() && V()) {
            a0().p.setValue(Boolean.TRUE);
        } else {
            p0();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        Observable<ECWindowFansClubResponse> fansClubInfo;
        Observable observableIo2main;
        if (this.n) {
            ECWindowApi.LIZ.getClass();
            ECWindowApi eCWindowApi = C607140Nkr.LIZIZ;
            if (eCWindowApi != null && (fansClubInfo = eCWindowApi.getFansClubInfo(a0().i.getAuthorId(), Integer.valueOf(WindowFansClubScene.Window.ordinal()), Boolean.TRUE)) != null && (observableIo2main = SchedulerUtilKt.io2main(fansClubInfo)) != null) {
                observableIo2main.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 440), 90), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(213), 90));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        ECWindowLiveCircleView eCWindowLiveCircleView;
        ValueAnimator valueAnimator;
        super.onUnBind();
        this.r.LIZIZ();
        if (n0() && (valueAnimator = (eCWindowLiveCircleView = (ECWindowLiveCircleView) getQuery().find(R.id.j34).view()).i) != null && valueAnimator.isRunning()) {
            eCWindowLiveCircleView.i.cancel();
        }
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.shop.follow_status_update", this.f7333t);
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.fans_club.join_result", this.u);
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.fans_club.exit_result", this.v);
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.fans_club.update_info", this.w);
        EventBusWrapper.unregister(this);
    }

    public final void p0() {
        if (isFullScreen() && C337620D5h.LIZJ(a0().i.getAuthorId())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://user/profile/");
            sb.append(a0().i.getAuthorId());
            String strRelease = StringBuilderCache.release(sb);
            ECRouterService eCRouterService = ECRouterService.INSTANCE;
            QContext qContext = getQContext();
            FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
            if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
                fragmentActivityFindFragmentActivity = qContext.activity();
            }
            eCRouterService.openSchema(fragmentActivityFindFragmentActivity, strRelease);
        }
    }

    @Subscribe
    public final void onCartCountChanged(C405630Foc event) {
        Intrinsics.checkNotNullParameter(event, "event");
        a0().i.setFollowStatus(Integer.valueOf(event.LIZ));
        boolean z = true;
        if (event.LIZ != 1) {
            z = false;
        }
        o0(z);
    }

    public final void o0(boolean z) {
        WindowFollowStateChangedEvent.FollowSource source;
        if (n0()) {
            source = WindowFollowStateChangedEvent.FollowSource.TOP_BAR;
        } else {
            source = WindowFollowStateChangedEvent.FollowSource.INFO_AREA;
        }
        Function1<? super AbstractC281970Aue, Boolean> function1 = a0().Q;
        if (function1 != null) {
            Intrinsics.checkNotNullParameter(source, "source");
            function1.invoke(new C408440Ft9(z ? 1 : 0, source.getArea()));
        }
        a0().f7346t.setValue(Boolean.valueOf(z));
        a0().i.setFollowStatus(Integer.valueOf(z ? 1 : 0));
        if (!n0()) {
            getQuery().find(R.id.g4c).gone();
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        d0().getLifecycle().addObserver(this);
        this.p = (ViewGroup) getQuery().find(R.id.l_4_res_0x7f0a5307).view();
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) getQuery().find(R.id.ni4).view();
        Intrinsics.checkNotNullParameter(simpleDraweeView, "<set-?>");
        this.q = simpleDraweeView;
        a0().k.LIZIZ(d0(), new AObjectS152S0100000_14(this, 301), false);
        EventBusWrapper.register(this);
        a0().f7346t.LIZIZ(d0(), new AObjectS152S0100000_14(this, 302), false);
        this.r.LIZ(new ECWindowFollowFromCouponPlugin(new ALambdaS845S0100000_14(this, 670), new ALambdaS845S0100000_14(this, 671)));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View v) {
        String string;
        Observable<WindowFollowCommitDTO> observableFollowShop;
        Observable observableIo2main;
        Observable<WindowFollowDeleteDTO> observableUnfollowShop;
        Observable observableIo2main2;
        String fansClubUrl;
        String strRelease;
        String strLIZIZ;
        C609660Nov c609660Nov;
        ViewEventTracker.onViewClick(v);
        Intrinsics.checkNotNullParameter(v, "v");
        if (C06TT.LIZ(v.getId())) {
            return;
        }
        int id = v.getId();
        if (id == R.id.ni4) {
            q0();
            return;
        }
        if (id == R.id.l_4_res_0x7f0a5307) {
            ECWindowParam eCWindowParam = ((ECWindowViewModel) ECQuickUtilKt.vmOfFragmentOrActivitySafe(getQContext(), ECWindowViewModel.class, ECWindowDialogFragment.class)).i;
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b7635.c2240.d8972", Boolean.TRUE);
            btmItemBuilder.withView(getView());
            btmSDK.createBtmId(btmItemBuilder.build());
            C0NP7 value = ((ECWindowViewModel) ECQuickUtilKt.vmOfFragmentOrActivitySafe(getQContext(), ECWindowViewModel.class, ECWindowDialogFragment.class)).k.getValue();
            if (value == null || (c609660Nov = value.LIZJ) == null || (strLIZIZ = c609660Nov.LJIILJJIL) == null) {
                strLIZIZ = C612260Nt7.LIZIZ(eCWindowParam.getFollowStatus(), eCWindowParam.getPageName(), eCWindowParam.getAuthorId(), eCWindowParam.getSecAuthorId());
            }
            ECRouterService eCRouterService = ECRouterService.INSTANCE;
            QContext qContext = getQContext();
            FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
            if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
                fragmentActivityFindFragmentActivity = qContext.activity();
            }
            eCRouterService.openSchema(fragmentActivityFindFragmentActivity, strLIZIZ);
            return;
        }
        if (id != R.id.g4a) {
            return;
        }
        if (this.f7332m && Intrinsics.areEqual(a0().f7346t.getValue(), Boolean.TRUE)) {
            ECWindowFansClubPlugin eCWindowFansClubPlugin = (ECWindowFansClubPlugin) this.s.getValue();
            String str = this.o;
            WindowFansClubInfo fansClubInfo = eCWindowFansClubPlugin.c.i.getFansClubInfo();
            if (fansClubInfo == null || (fansClubUrl = fansClubInfo.getFansClubUrl()) == null) {
                return;
            }
            if (eCWindowFansClubPlugin.g) {
                Uri uri = Uri.parse(fansClubUrl);
                Intrinsics.checkNotNull(uri);
                fansClubUrl = SchemaUtilsKt.removeQueryParametersSafely(uri, ECWindowFansClubPlugin.i).toString();
                Intrinsics.checkNotNullExpressionValue(fansClubUrl, "toString(...)");
            }
            ECUrlBuilder eCUrlBuilder = new ECUrlBuilder(fansClubUrl);
            eCUrlBuilder.addParam("author_id", eCWindowFansClubPlugin.c.i.getAuthorId());
            String strBuild = eCUrlBuilder.build();
            Activity activity = eCWindowFansClubPlugin.b;
            ECWindowViewModel eCWindowViewModel = eCWindowFansClubPlugin.c;
            PageFinder pageFinderVia = PageFinder.via(activity);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            C606020Nj3.LIZIZ(activity, eCWindowViewModel, strBuild, "a1.b7635.c2240.d9340", pageFinderVia, null);
            ECWindowViewModel eCWindowViewModel2 = eCWindowFansClubPlugin.c;
            Pair<String, String>[] pairArr = new Pair[5];
            pairArr[0] = TuplesKt.to("fans_club_type", "ecom_fans_club");
            pairArr[1] = TuplesKt.to("fans_club_channel", "window");
            pairArr[2] = TuplesKt.to("entrance_location", eCWindowFansClubPlugin.c.i.getEntranceLocation());
            if (C337620D5h.LIZJ(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("level_");
                sb.append(str);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = "not_in";
            }
            pairArr[3] = TuplesKt.to("ecom_fans_status", strRelease);
            pairArr[4] = TuplesKt.to("anchor_id", eCWindowFansClubPlugin.c.i.getAuthorId());
            eCWindowViewModel2.doEventAction("livesdk_ecom_fans_club_entrance_click", pairArr);
            return;
        }
        Integer followStatus = a0().i.getFollowStatus();
        if (followStatus == null) {
            return;
        }
        int iIntValue = followStatus.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1) {
                ECWindowApi.LIZ.getClass();
                ECWindowApi eCWindowApi = C607140Nkr.LIZIZ;
                if (eCWindowApi != null && (observableUnfollowShop = eCWindowApi.unfollowShop(a0().i.getSecAuthorId(), null)) != null && (observableIo2main2 = SchedulerUtilKt.io2main(observableUnfollowShop)) != null) {
                    observableIo2main2.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 438), 90), new AConsumerS101S0100000_14((Function1) new ALambdaS891S0100000_7(this, 494), 90));
                }
                C0DTW.LJ("unfollow", null, "shop_window_ad", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("shop_id", a0().i.getAuthorId())), a0().L);
            }
            string = getQContext().context().getString(R.string.__res_0x7f1128d7);
        } else {
            ECWindowApi.LIZ.getClass();
            ECWindowApi eCWindowApi2 = C607140Nkr.LIZIZ;
            if (eCWindowApi2 != null && (observableFollowShop = eCWindowApi2.followShop(a0().i.getSecAuthorId(), null, "header", null)) != null && (observableIo2main = SchedulerUtilKt.io2main(observableFollowShop)) != null) {
                observableIo2main.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 439), 90), new AConsumerS101S0100000_14((Function1) new ALambdaS891S0100000_7(this, 495), 90));
            }
            C0DTW.LJ("follow", null, "shop_window_ad", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("shop_id", a0().i.getAuthorId())), a0().L);
            string = getQContext().context().getString(R.string.__res_0x7f11290d);
        }
        Intrinsics.checkNotNull(string);
        a0().doEventAction("click_store_follow", TuplesKt.to("button_status", string), C0DTW.LIZ("a1.b7635.c2240.d9340", false));
        if (iIntValue != 0) {
            return;
        }
        C0O0W.LIZJ("window_follow_kol", PostActionType.DO);
    }

    public final void r0(String str, boolean z, boolean z2) {
        boolean z3;
        int[] iArr;
        CharSequence text;
        int iM0;
        Drawable drawable;
        String strRelease;
        int i = 0;
        if (this.f7332m && z) {
            z3 = true;
        } else {
            z3 = false;
        }
        View view = getQuery().find(R.id.g4a).view();
        GradientDrawable gradientDrawable = new GradientDrawable();
        C612510NtW.LJFF(gradientDrawable, GradientDrawable.Orientation.TL_BR);
        gradientDrawable.setCornerRadius(DimensUtilKt.getDpFloat(6));
        if (z3) {
            C612510NtW.LJ(gradientDrawable, this.l);
        } else {
            if (z) {
                iArr = new int[]{k0(), k0()};
            } else {
                iArr = new int[]{this.i, this.j};
            }
            C612510NtW.LJ(gradientDrawable, iArr);
        }
        if (!n0()) {
            view = getQuery().find(R.id.g4b).view();
        }
        C612510NtW.LIZLLL(view, gradientDrawable);
        view.requestLayout();
        if (z3) {
            if (!n0()) {
                ((ECWindowFansClubPlugin) this.s.getValue()).LJII();
            }
            getQuery().find(R.id.g4d).view().setVisibility(8);
            getQuery().find(R.id.g3__res_0x7f0a31bb).view().setVisibility(0);
            ImageView imageView = (ImageView) getQuery().find(R.id.g3__res_0x7f0a31bd).view();
            if (z2) {
                drawable = PluginResourcesKt.drawable(getQContext().context(), R.drawable.__res_0x7f081b11);
            } else {
                drawable = PluginResourcesKt.drawable(getQContext().context(), R.drawable.__res_0x7f081b12);
            }
            imageView.setImageDrawable(drawable);
            TextView textView = (TextView) getQuery().find(R.id.g3__res_0x7f0a31be).view();
            if (z2 && C337620D5h.LIZJ(str)) {
                textView.setVisibility(0);
                textView.setText(str);
            } else {
                textView.setVisibility(8);
            }
            ECWindowViewModel eCWindowViewModelA0 = a0();
            Pair<String, String>[] pairArr = new Pair[5];
            pairArr[0] = TuplesKt.to("fans_club_type", "ecom_fans_club");
            pairArr[1] = TuplesKt.to("fans_club_channel", "window");
            pairArr[2] = TuplesKt.to("entrance_location", a0().i.getEntranceLocation());
            if (C337620D5h.LIZJ(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("level_");
                sb.append(str);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = "not_in";
            }
            pairArr[3] = TuplesKt.to("ecom_fans_status", strRelease);
            pairArr[4] = TuplesKt.to("anchor_id", a0().i.getAuthorId());
            eCWindowViewModelA0.doEventAction("livesdk_ecom_fans_club_icon_show", pairArr);
            return;
        }
        getQuery().find(R.id.g4d).view().setVisibility(0);
        getQuery().find(R.id.g3__res_0x7f0a31bb).view().setVisibility(8);
        TextView textView2 = (TextView) getQuery().find(R.id.g4f).view();
        if (z) {
            text = getQContext().context().getText(R.string.__res_0x7f1128d7);
        } else {
            text = getQContext().context().getText(R.string.__res_0x7f1128e0);
        }
        textView2.setText(text);
        textView2.getPaint().setFakeBoldText(!z);
        if (z) {
            iM0 = m0();
        } else {
            iM0 = -1;
        }
        textView2.setTextColor(iM0);
        ImageView imageView2 = (ImageView) getQuery().find(R.id.g4e).view();
        if (z) {
            i = 8;
        }
        imageView2.setVisibility(i);
    }
}
