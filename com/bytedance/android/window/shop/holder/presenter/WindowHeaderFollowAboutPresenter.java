package com.bytedance.android.window.shop.holder.presenter;

import X.AbstractC281970Aue;
import X.C06TT;
import X.C0DTW;
import X.C0O0W;
import X.C0O6C;
import X.C0XNL;
import X.C337620D5h;
import X.C357840Dtj;
import X.C405630Foc;
import X.C408440Ft9;
import X.C606020Nj3;
import X.C607140Nkr;
import X.C607830Nly;
import X.C607840Nlz;
import X.C607850Nm0;
import X.C607890Nm4;
import X.C607960NmB;
import X.C609740Np3;
import X.C612510NtW;
import Y.AActionS578S0100000_14;
import Y.AConsumerS101S0100000_14;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.ECUrlBuilder;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.window.base.shop.ECWindowBubblePrompt;
import com.bytedance.android.ec.window.base.shop.WindowFansClubInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.window.shop.eventcard.windowevent.staticevent.WindowFollowStateChangedEvent;
import com.bytedance.android.window.shop.holder.presenter.WindowHeaderFollowAboutPresenter;
import com.bytedance.android.window.shop.home.presenter.plugin.ECWindowFansClubPlugin;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.repository.api.ECWindowApi;
import com.bytedance.android.window.shop.repository.dto.WindowFollowCommitDTO;
import com.bytedance.android.window.shop.repository.dto.WindowFollowDeleteDTO;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS237S0300000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class WindowHeaderFollowAboutPresenter extends ECWindowHolderBaseFragmentPresenter implements View.OnClickListener, ByteXGenericLifecycleObserver {
    public ECWindowBubblePrompt d;
    public boolean e;
    public boolean f;
    public String g;
    public C609740Np3 h;
    public final C607960NmB i;
    public Disposable j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7324m;
    public final Lazy n;
    public final C607890Nm4 o;
    public final C607830Nly p;
    public final C607850Nm0 q;
    public final C607840Nlz r;
    public final Lazy s;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final String LLJLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ec_store_flag_fans_bubble_displayed_");
        sb.append((String) this.l.getValue());
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.i.LIZIZ();
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.shop.follow_status_update", this.o);
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.fans_club.join_result", this.p);
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.fans_club.exit_result", this.q);
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.fans_club.update_info", this.r);
        EventBusWrapper.unregister(this);
    }

    @Subscribe
    public final void onCartCountChanged(C405630Foc event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LLJJL().i.setFollowStatus(Integer.valueOf(event.LIZ));
        boolean z = true;
        if (event.LIZ != 1) {
            z = false;
        }
        LLJZ(z);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLJLILLLLZIIL(this, view);
        } else {
            OperateMonitor.onClick(view, WindowHeaderFollowAboutPresenter.class.getName());
            LLJLILLLLZIIL(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0Nm4] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0Nly] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0Nm0] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0Nlz] */
    public WindowHeaderFollowAboutPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.i = new C607960NmB();
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 610));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(455));
        this.f7324m = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(456));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 608));
        this.o = new IECJsEventSubscriber() { // from class: X.0Nm4
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                boolean z;
                Intrinsics.checkNotNullParameter(params, "params");
                int iOptInt = params.optInt("follow_status");
                int iOptInt2 = params.optInt("update_from_remote");
                WindowHeaderFollowAboutPresenter windowHeaderFollowAboutPresenter = this.LIZ;
                if (iOptInt == 1) {
                    z = true;
                } else {
                    z = false;
                }
                windowHeaderFollowAboutPresenter.LLJZ(z);
                if (iOptInt2 == 1) {
                    this.LIZ.LLJJL().ll1();
                }
            }
        };
        this.p = new IECJsEventSubscriber() { // from class: X.0Nly
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                boolean zOptBoolean = params.optBoolean("success");
                String strOptString = params.optString("author_id");
                int iOptInt = params.optInt("level");
                if (Intrinsics.areEqual(strOptString, this.LIZ.LLJJL().i.getAuthorId()) && zOptBoolean) {
                    WindowHeaderFollowAboutPresenter windowHeaderFollowAboutPresenter = this.LIZ;
                    windowHeaderFollowAboutPresenter.f = true;
                    windowHeaderFollowAboutPresenter.g = String.valueOf(iOptInt);
                    Integer followStatus = this.LIZ.LLJJL().i.getFollowStatus();
                    if (followStatus != null && followStatus.intValue() == 0) {
                        this.LIZ.LLJJL().i.setFollowStatus(1);
                        this.LIZ.LLJJL().f7346t.LIZ(Boolean.TRUE);
                    }
                    WindowHeaderFollowAboutPresenter windowHeaderFollowAboutPresenter2 = this.LIZ;
                    windowHeaderFollowAboutPresenter2.LLJZIJLIL(windowHeaderFollowAboutPresenter2.g, true, true);
                }
            }
        };
        this.q = new IECJsEventSubscriber() { // from class: X.0Nm0
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                boolean zOptBoolean = params.optBoolean("success");
                if (Intrinsics.areEqual(params.optString("author_id"), this.LIZ.LLJJL().i.getAuthorId()) && zOptBoolean) {
                    WindowHeaderFollowAboutPresenter windowHeaderFollowAboutPresenter = this.LIZ;
                    windowHeaderFollowAboutPresenter.f = false;
                    windowHeaderFollowAboutPresenter.LLJZIJLIL(null, true, false);
                }
            }
        };
        this.r = new IECJsEventSubscriber() { // from class: X.0Nlz
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                String strOptString = params.optString("author_id");
                int iOptInt = params.optInt("level");
                if (Intrinsics.areEqual(strOptString, this.LIZ.LLJJL().i.getAuthorId()) && !Intrinsics.areEqual(String.valueOf(iOptInt), this.LIZ.g)) {
                    this.LIZ.LLJZIJLIL(String.valueOf(iOptInt), true, true);
                }
            }
        };
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 607));
    }

    public final void LLJZ(boolean z) {
        LLJJL().f7346t.setValue(Boolean.valueOf(z));
        LLJJL().i.setFollowStatus(Integer.valueOf(z ? 1 : 0));
        Function1<? super AbstractC281970Aue, Boolean> function1 = LLJJL().Q;
        if (function1 != null) {
            WindowFollowStateChangedEvent.FollowSource source = WindowFollowStateChangedEvent.FollowSource.INFO_AREA;
            Intrinsics.checkNotNullParameter(source, "source");
            function1.invoke(new C408440Ft9(z ? 1 : 0, source.getArea()));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJLIL(), R.id.g4c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0209  */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r11) {
        /*
            Method dump skipped, instructions count: 812
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.window.shop.holder.presenter.WindowHeaderFollowAboutPresenter.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }

    public final void LLL(boolean z, ECUrlModel eCUrlModel) {
        float fCoerceIn;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJLIL(), R.id.g4c);
        if (z) {
            if (eCUrlModel == null) {
                return;
            }
            GenericDraweeView genericDraweeView = (GenericDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJLIL(), R.id.g4c);
            try {
                fCoerceIn = RangesKt___RangesKt.coerceIn(eCUrlModel.getWidth() / RangesKt___RangesKt.coerceAtLeast(eCUrlModel.getHeight(), 1.0f), 0.1f, 1.0f);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.hol.pre.win17", "bifolbub", "java/lang/Exception", ProfileManager.VERSION);
                fCoerceIn = 0.0f;
            }
            genericDraweeView.setAspectRatio(fCoerceIn);
            Intrinsics.checkNotNull(genericDraweeView);
            ImageHelper.LIZIZ(genericDraweeView, eCUrlModel, LLJJL().bl1(), null, null, null, null);
            imageView.setVisibility(8);
            Intrinsics.checkNotNull(imageView);
            C0O6C.LIZ(3, 200L, imageView, true);
            Disposable disposable = this.j;
            if (disposable != null) {
                disposable.dispose();
            }
            this.j = Observable.timer(5000L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 422), 82), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(204), 82));
            return;
        }
        Intrinsics.checkNotNull(imageView);
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        C0O6C.LIZ(3, 200L, imageView, false);
    }

    public static void LLJLILLLLZIIL(WindowHeaderFollowAboutPresenter windowHeaderFollowAboutPresenter, View v) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view;
        String str;
        String string;
        Observable<WindowFollowCommitDTO> observableFollowShop;
        Observable observableIo2main;
        Observable<WindowFollowDeleteDTO> observableUnfollowShop;
        Observable observableIo2main2;
        String fansClubUrl;
        String strRelease;
        windowHeaderFollowAboutPresenter.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        if (!C06TT.LIZ(v.getId()) && !ECAppInfoService.INSTANCE.isSaas() && v.getId() == R.id.g4a) {
            if (windowHeaderFollowAboutPresenter.e && Intrinsics.areEqual(windowHeaderFollowAboutPresenter.LLJJL().f7346t.getValue(), Boolean.TRUE)) {
                WindowFansClubInfo fansClubInfo = windowHeaderFollowAboutPresenter.LLJJL().i.getFansClubInfo();
                if (fansClubInfo != null && (fansClubUrl = fansClubInfo.getFansClubUrl()) != null) {
                    ECUrlBuilder eCUrlBuilder = new ECUrlBuilder(fansClubUrl);
                    eCUrlBuilder.addParam("author_id", windowHeaderFollowAboutPresenter.LLJJL().i.getAuthorId());
                    String strBuild = eCUrlBuilder.build();
                    PageFinder pageFinderVia = PageFinder.via(windowHeaderFollowAboutPresenter.getView());
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                    String strLIZJ = C606020Nj3.LIZJ(null, pageFinderVia, strBuild, "a1.b7635.c2240.d9340");
                    ECRouterService eCRouterService = ECRouterService.INSTANCE;
                    QContext qContext = windowHeaderFollowAboutPresenter.getQContext();
                    FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
                    if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
                        fragmentActivityFindFragmentActivity = qContext.activity();
                    }
                    eCRouterService.openSchema(fragmentActivityFindFragmentActivity, strLIZJ);
                    ECWindowViewModel eCWindowViewModelLLJJL = windowHeaderFollowAboutPresenter.LLJJL();
                    Pair<String, String>[] pairArr = new Pair[5];
                    pairArr[0] = TuplesKt.to("fans_club_type", "ecom_fans_club");
                    pairArr[1] = TuplesKt.to("fans_club_channel", "window");
                    pairArr[2] = TuplesKt.to("entrance_location", windowHeaderFollowAboutPresenter.LLJJL().i.getEntranceLocation());
                    if (C337620D5h.LIZJ(windowHeaderFollowAboutPresenter.g)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("level_");
                        sb.append(windowHeaderFollowAboutPresenter.g);
                        strRelease = StringBuilderCache.release(sb);
                    } else {
                        strRelease = "not_in";
                    }
                    pairArr[3] = TuplesKt.to("ecom_fans_status", strRelease);
                    pairArr[4] = TuplesKt.to("anchor_id", windowHeaderFollowAboutPresenter.LLJJL().i.getAuthorId());
                    eCWindowViewModelLLJJL.doEventAction("livesdk_ecom_fans_club_entrance_click", pairArr);
                }
            } else {
                Integer followStatus = windowHeaderFollowAboutPresenter.LLJJL().i.getFollowStatus();
                if (followStatus != null) {
                    int iIntValue = followStatus.intValue();
                    if (iIntValue != 0) {
                        if (iIntValue == 1) {
                            ECWindowApi.LIZ.getClass();
                            ECWindowApi eCWindowApi = C607140Nkr.LIZIZ;
                            if (eCWindowApi != null && (observableUnfollowShop = eCWindowApi.unfollowShop(windowHeaderFollowAboutPresenter.LLJJL().i.getSecAuthorId(), null)) != null && (observableIo2main2 = SchedulerUtilKt.io2main(observableUnfollowShop)) != null) {
                                observableIo2main2.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(windowHeaderFollowAboutPresenter, 423), 82), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(windowHeaderFollowAboutPresenter, 424), 82));
                            }
                            C0DTW.LJ("unfollow", null, "shop_window_ad", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("shop_id", windowHeaderFollowAboutPresenter.LLJJL().i.getAuthorId())), windowHeaderFollowAboutPresenter.LLJJL().L);
                        }
                        string = windowHeaderFollowAboutPresenter.getQContext().context().getString(R.string.__res_0x7f1128d7);
                    } else {
                        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(windowHeaderFollowAboutPresenter.getView(), R.id.g4a);
                        if (viewGroup != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.g4e);
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.g4f);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, ((Number) windowHeaderFollowAboutPresenter.f7324m.getValue()).intValue());
                            view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 == null) {
                                ProgressBar progressBar = new ProgressBar(windowHeaderFollowAboutPresenter.getView().getContext());
                                Context context = windowHeaderFollowAboutPresenter.getView().getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                progressBar.setIndeterminateDrawable(PluginResourcesKt.pluginResources(context).getDrawable(R.drawable.__res_0x7f081b4b, null));
                                progressBar.setIndeterminate(true);
                                progressBar.setId(((Number) windowHeaderFollowAboutPresenter.f7324m.getValue()).intValue());
                                SceneContextHookUtil.setViewInvokePoint(progressBar, "com.bytedance.android.window.shop.holder.presenter.WindowHeaderFollowAboutPresenter.getFollowLoadingView()");
                                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(12));
                                layoutParams.gravity = 17;
                                viewGroup.addView(progressBar, layoutParams);
                                view = progressBar;
                            }
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                            view = null;
                        }
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                        }
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                        }
                        if (view != null) {
                            view.setVisibility(0);
                        }
                        C609740Np3 c609740Np3 = windowHeaderFollowAboutPresenter.h;
                        if (c609740Np3 != null && c609740Np3.s != null) {
                            str = "header";
                        } else {
                            str = null;
                        }
                        ECWindowApi.LIZ.getClass();
                        ECWindowApi eCWindowApi2 = C607140Nkr.LIZIZ;
                        if (eCWindowApi2 != null && (observableFollowShop = eCWindowApi2.followShop(windowHeaderFollowAboutPresenter.LLJJL().i.getSecAuthorId(), null, str, null)) != null && (observableIo2main = SchedulerUtilKt.io2main(observableFollowShop)) != null) {
                            observableIo2main.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS237S0300000_14(windowHeaderFollowAboutPresenter, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 47), 82), new AConsumerS101S0100000_14((Function1) new ALambdaS237S0300000_14(windowHeaderFollowAboutPresenter, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 48), 82), new AActionS578S0100000_14(view, 6));
                        }
                        C0DTW.LJ("follow", null, "shop_window_ad", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("shop_id", windowHeaderFollowAboutPresenter.LLJJL().i.getAuthorId())), windowHeaderFollowAboutPresenter.LLJJL().L);
                        string = windowHeaderFollowAboutPresenter.getQContext().context().getString(R.string.__res_0x7f11290d);
                    }
                    Intrinsics.checkNotNull(string);
                    windowHeaderFollowAboutPresenter.LLJJL().doEventAction("click_store_follow", TuplesKt.to("button_status", string), C0DTW.LIZ("a1.b7635.c2240.d9340", true));
                    if (iIntValue == 0) {
                        C0O0W.LIZJ("window_follow_kol", PostActionType.DO);
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + windowHeaderFollowAboutPresenter.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.hol.pre.win17", "com_bytedance_android_window_shop_holder_presenter_WindowHeaderFollowAboutPresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LLJZIJLIL(String str, boolean z, boolean z2) {
        boolean z3;
        int[] iArr;
        CharSequence text;
        int i;
        Drawable drawable;
        String strRelease;
        int i2 = 0;
        if (this.e && z) {
            z3 = true;
        } else {
            z3 = false;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJLIL(), R.id.g4a);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJLIL(), R.id.g4b);
        if (!z3 && !z) {
            Context context = getView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Drawable drawable2 = PluginResourcesKt.pluginResources(context).getDrawable(R.drawable.__res_0x7f081b7a, null);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            C612510NtW.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, drawable2);
        } else {
            GradientDrawable gradientDrawable = new GradientDrawable();
            C612510NtW.LJFF(gradientDrawable, GradientDrawable.Orientation.TL_BR);
            gradientDrawable.setCornerRadius(C357840Dtj.LIZIZ(14));
            if (z3) {
                C612510NtW.LJ(gradientDrawable, new int[]{-5138, -5138});
            } else {
                if (z) {
                    iArr = new int[]{1275068415, 1275068415};
                } else {
                    iArr = new int[]{-41884, -52412};
                }
                C612510NtW.LJ(gradientDrawable, iArr);
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            C612510NtW.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, gradientDrawable);
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.requestLayout();
        if (z3) {
            ((ECWindowFansClubPlugin) this.n.getValue()).LJII();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJLIL(), R.id.g4d).setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJLIL(), R.id.g3__res_0x7f0a31bb).setVisibility(0);
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJLIL(), R.id.g3__res_0x7f0a31bd);
            if (z2) {
                drawable = PluginResourcesKt.drawable(getQContext().context(), R.drawable.__res_0x7f081b11);
            } else {
                drawable = PluginResourcesKt.drawable(getQContext().context(), R.drawable.__res_0x7f081b12);
            }
            imageView.setImageDrawable(drawable);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJLIL(), R.id.g3__res_0x7f0a31be);
            if (z2 && C337620D5h.LIZJ(str)) {
                textView.setVisibility(0);
                textView.setText(str);
            } else {
                textView.setVisibility(8);
            }
            ECWindowViewModel eCWindowViewModelLLJJL = LLJJL();
            Pair<String, String>[] pairArr = new Pair[5];
            pairArr[0] = TuplesKt.to("fans_club_type", "ecom_fans_club");
            pairArr[1] = TuplesKt.to("fans_club_channel", "window");
            pairArr[2] = TuplesKt.to("entrance_location", LLJJL().i.getEntranceLocation());
            if (C337620D5h.LIZJ(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("level_");
                sb.append(str);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = "not_in";
            }
            pairArr[3] = TuplesKt.to("ecom_fans_status", strRelease);
            pairArr[4] = TuplesKt.to("anchor_id", LLJJL().i.getAuthorId());
            eCWindowViewModelLLJJL.doEventAction("livesdk_ecom_fans_club_icon_show", pairArr);
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJLIL(), R.id.g4d).setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJLIL(), R.id.g3__res_0x7f0a31bb).setVisibility(8);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJLIL(), R.id.g4f);
        if (z) {
            text = getQContext().context().getText(R.string.__res_0x7f1128d7);
        } else {
            text = getQContext().context().getText(R.string.__res_0x7f1128e0);
        }
        textView2.setText(text);
        textView2.getPaint().setFakeBoldText(!z);
        if (z) {
            i = -1073741825;
        } else {
            i = -1;
        }
        textView2.setTextColor(i);
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJLIL(), R.id.g4e);
        if (z) {
            i2 = 8;
        }
        imageView2.setVisibility(i2);
    }
}
