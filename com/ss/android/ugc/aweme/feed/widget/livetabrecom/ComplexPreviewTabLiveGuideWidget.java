package com.ss.android.ugc.aweme.feed.widget.livetabrecom;

import X.AbstractC925730a5Y;
import X.C05MF;
import X.C0BE4;
import X.C1027790ckA;
import X.C1067410dm4;
import X.C1621630sBy;
import X.C23611096w;
import X.C280530AsK;
import X.C775700UOf;
import X.C916570Zqm;
import X.C916640Zqt;
import X.C916660Zqv;
import X.C916790Zr8;
import X.C920700ZxR;
import X.C920890Zxk;
import X.C921650Zyy;
import X.C922050Zzc;
import X.C924990a4M;
import X.C925050a4S;
import X.C925070a4U;
import X.C925080a4V;
import X.C925390a50;
import X.InterfaceC916960ZrP;
import X.RunnableC917150Zri;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.livesdk.chatroom.model.LivePreviewExitGuideConfig;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExitGuideData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.livesdk.preview.base.PreviewDialogPriority;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.AvatarWithBorderView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewLiveTabGuideExp;
import com.ss.android.ugc.aweme.feed.experiments.LocalTestGlobalLiveTabFreqSetting;
import com.ss.android.ugc.aweme.feed.widget.livetabrecom.ComplexPreviewTabLiveGuideWidget;
import com.ss.android.ugc.aweme.feed.widget.pageguide.PreviewLiveTabGuideScene;
import com.ss.android.ugc.aweme.homepage.land.IHomePageTabsChangeService;
import com.ss.android.ugc.aweme.homepage.landing.listen.HomePageTabsOnSelectDelegte;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes16.dex */
public final class ComplexPreviewTabLiveGuideWidget extends AbstractC925730a5Y implements InterfaceC916960ZrP {
    public static int F;
    public boolean B;
    public TextView C;
    public String D;
    public PreviewExitGuideData r;
    public C05MF s;

    /* renamed from: t, reason: collision with root package name */
    public Room f10189t;
    public boolean u;
    public IHomePageTabsChangeService v;
    public Disposable w;
    public Disposable y;
    public static final HashMap<String, String> E = new HashMap<>();
    public static String G = "";
    public final String o = "ComplexPreviewTabLiveGuideWidget";
    public final String p = "tablive_guide_matched";
    public final String q = "tablive_tab_guide_button";
    public final Lazy x = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(883));
    public PreviewLiveTabGuideScene z = PreviewLiveTabGuideScene.UNKNOW;
    public final RunnableC917150Zri A = new Runnable() { // from class: X.0Zri
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            ViewGroup viewGroup = this.a.containerView;
            if (viewGroup != null && viewGroup.getVisibility() == 8) {
                return;
            }
            ComplexPreviewTabLiveGuideWidget complexPreviewTabLiveGuideWidget = this.a;
            complexPreviewTabLiveGuideWidget.getClass();
            C925390a50.LIZ(complexPreviewTabLiveGuideWidget);
        }
    };

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "PreviewTabLiveGuideWidget";
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.ui_;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        super.unLoad();
        if (ViewLeakFixV3.LIZ()) {
            IHomePageTabsChangeService iHomePageTabsChangeService = this.v;
            if (iHomePageTabsChangeService != null) {
                iHomePageTabsChangeService.removeAllHomePageTabsChangeListener();
            }
            this.v = null;
        }
    }

    @Override // X.InterfaceC916960ZrP
    public final C916570Zqm Y4() {
        List listListOf;
        if (this.z == PreviewLiveTabGuideScene.DIALOG_WITH_ICON_STYLE) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(C916660Zqv.class);
        } else {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C916660Zqv.class, C916640Zqt.class});
        }
        PreviewDialogPriority previewDialogPriority = PreviewDialogPriority.LIVE_TAB_EXIT_GUIDE;
        C916790Zr8 c916790Zr8 = C925080a4V.LIZ;
        return new C916570Zqm(previewDialogPriority, listListOf, C925080a4V.LIZIZ, C925080a4V.LIZ);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        super.gi();
        this.u = true;
        Disposable disposable = this.y;
        if (disposable != null && (true ^ disposable.isDisposed())) {
            disposable.dispose();
        }
        this.y = C0BE4.LIZ.LIZIZ(this.p).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 540), 205));
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        this.u = false;
        Long lValueOf = null;
        this.r = null;
        ViewGroup viewGroup = this.containerView;
        if ((viewGroup instanceof ViewGroup) && viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        EventBusWrapper.unregister(this);
        IHomePageTabsChangeService iHomePageTabsChangeService = this.v;
        if (iHomePageTabsChangeService != null) {
            iHomePageTabsChangeService.removeAllHomePageTabsChangeListener();
        }
        this.v = null;
        Room room = this.f10189t;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        }
        C924990a4M.LIZ(lValueOf);
    }

    @Override // X.InterfaceC916960ZrP
    public final void c0() {
        Long lValueOf;
        C922050Zzc unRecyclableData = getUnRecyclableData();
        if (unRecyclableData != null) {
            unRecyclableData.LJ = false;
        }
        C922050Zzc unRecyclableData2 = getUnRecyclableData();
        if ((unRecyclableData2 instanceof C920700ZxR) && unRecyclableData2 != null) {
            unRecyclableData2.LJIIZILJ = false;
        }
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            ViewGroup viewGroup2 = this.containerView;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
            if (this.z == PreviewLiveTabGuideScene.DIALOG_WITH_ICON_STYLE) {
                LocalTestGlobalLiveTabFreqSetting.LIZ();
            }
            C1067410dm4.LIZIZ.LJII(this.q);
        }
        Room room = this.f10189t;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        C924990a4M.LIZ(lValueOf);
        if (this.B) {
            xi(false, true);
            this.B = false;
        } else {
            xi(false, false);
            this.r = null;
            G = "";
            F = 0;
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        this.u = false;
        EventBusWrapper.unregister(this);
        Room room = this.f10189t;
        Long lValueOf = null;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        }
        C924990a4M.LIZ(lValueOf);
        Disposable disposable = this.w;
        if (disposable != null) {
            disposable.dispose();
        }
        ViewGroup viewGroup = this.containerView;
        if (viewGroup == null || viewGroup.getVisibility() != 8) {
            C925390a50.LIZ(this);
        }
        Disposable disposable2 = this.y;
        if (disposable2 != null && (!disposable2.isDisposed())) {
            disposable2.dispose();
        }
        MainThreadPostUtils.LIZLLL(this.A);
    }

    public final String wi() {
        List<User> userList;
        PreviewExitGuideData previewExitGuideData = this.r;
        String strRelease = "";
        if (previewExitGuideData != null && (userList = previewExitGuideData.getUserList()) != null) {
            int i = 0;
            for (Object obj : userList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                User user = (User) obj;
                if (C280530AsK.LIZIZ(user.getIdStr())) {
                    if (i != 0 && strRelease.length() != 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strRelease);
                        sb.append(',');
                        sb.append(user.getIdStr());
                        strRelease = StringBuilderCache.release(sb);
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strRelease);
                        sb2.append(user.getIdStr());
                        strRelease = StringBuilderCache.release(sb2);
                    }
                }
                i = i2;
            }
        }
        return strRelease;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        super.Wh();
        Disposable disposableSubscribe = Eh().Zk1().onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 541), 205));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        autoDispose(disposableSubscribe);
        Disposable disposableSubscribe2 = Eh().cl1().onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 542), 205));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        autoDispose(disposableSubscribe2);
        this.v = HomePageTabsOnSelectDelegte.LIZ();
        if (ViewLeakFixV3.LIZ()) {
            IHomePageTabsChangeService iHomePageTabsChangeService = this.v;
            if (iHomePageTabsChangeService != null) {
                iHomePageTabsChangeService.registerHomePageTabsChangeListener(new Function1<String, Unit>(this) { // from class: X.0Zrh
                    public final WeakReference<ComplexPreviewTabLiveGuideWidget> a;

                    {
                        Intrinsics.checkNotNullParameter(this, "wiget");
                        this.a = new WeakReference<>(this);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(String str) {
                        ComplexPreviewTabLiveGuideWidget complexPreviewTabLiveGuideWidget = this.a.get();
                        if (complexPreviewTabLiveGuideWidget != null && complexPreviewTabLiveGuideWidget.containerView.getVisibility() != 8) {
                            C925390a50.LIZ(complexPreviewTabLiveGuideWidget);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        } else {
            IHomePageTabsChangeService iHomePageTabsChangeService2 = this.v;
            if (iHomePageTabsChangeService2 != null) {
                iHomePageTabsChangeService2.registerHomePageTabsChangeListener(new ALambdaS906S0100000_22(this, 543));
            }
        }
        Disposable disposableSubscribe3 = Eh().hl1().onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 544), 205));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
        autoDispose(disposableSubscribe3);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void vi() {
        /*
            r10 = this;
            com.ss.android.ugc.aweme.feed.widget.pageguide.PreviewLiveTabGuideScene r1 = r10.z
            com.ss.android.ugc.aweme.feed.widget.pageguide.PreviewLiveTabGuideScene r0 = com.ss.android.ugc.aweme.feed.widget.pageguide.PreviewLiveTabGuideScene.UNKNOW
            if (r1 != r0) goto L23
            java.lang.String r2 = r10.o
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "illegal server guide scene, scene is "
            r1.append(r0)
            com.ss.android.ugc.aweme.feed.widget.pageguide.PreviewLiveTabGuideScene r0 = r10.z
            java.lang.String r0 = r0.getScene()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 4
            X.C1EWF.LIZIZ(r0, r2, r1)
            return
        L23:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r10.f10189t
            r5 = 0
            if (r0 == 0) goto Lab
            com.bytedance.android.live.base.model.user.User r0 = r0.getOwner()
            if (r0 == 0) goto Lab
            com.bytedance.android.live.base.model.user.FollowInfo r0 = r0.getFollowInfo()
            if (r0 == 0) goto Lab
            long r3 = r0.followStatus
            r1 = 1
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L43
            r1 = 2
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto Lab
        L43:
            r8 = 1
        L44:
            io.reactivex.disposables.Disposable r1 = r10.w
            if (r1 == 0) goto L53
            boolean r0 = r1.isDisposed()
            r0 = r0 ^ 1
            if (r0 == 0) goto L53
            r1.dispose()
        L53:
            X.0a4P r0 = com.ss.android.ugc.aweme.feed.widget.livetabrecom.PreviewLiveTabGuideApi.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.feed.widget.livetabrecom.PreviewLiveTabGuideApi r4 = X.C925020a4P.LIZIZ
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r10.f10189t
            if (r0 == 0) goto L62
            long r5 = r0.getId()
        L62:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r10.f10189t
            if (r0 == 0) goto L6c
            java.lang.String r7 = r0.getOwnerUserIdString()
            if (r7 != 0) goto L6e
        L6c:
            java.lang.String r7 = "0"
        L6e:
            com.ss.android.ugc.aweme.feed.widget.pageguide.PreviewLiveTabGuideScene r0 = r10.z
            java.lang.String r9 = r0.getScene()
            io.reactivex.Observable r1 = r4.fetchLiveTabGuide(r5, r7, r8, r9)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r4 = r1.observeOn(r0)
            kotlin.jvm.internal.ALambdaS906S0100000_22 r1 = new kotlin.jvm.internal.ALambdaS906S0100000_22
            r0 = 538(0x21a, float:7.54E-43)
            r1.<init>(r10, r0)
            Y.AConsumerS109S0100000_22 r3 = new Y.AConsumerS109S0100000_22
            r0 = 205(0xcd, float:2.87E-43)
            r3.<init>(r1, r0)
            kotlin.jvm.internal.ALambdaS906S0100000_22 r2 = new kotlin.jvm.internal.ALambdaS906S0100000_22
            r0 = 539(0x21b, float:7.55E-43)
            r2.<init>(r10, r0)
            Y.AConsumerS109S0100000_22 r1 = new Y.AConsumerS109S0100000_22
            r0 = 205(0xcd, float:2.87E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r4.subscribe(r3, r1)
            r10.w = r0
            return
        Lab:
            r8 = 0
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.livetabrecom.ComplexPreviewTabLiveGuideWidget.vi():void");
    }

    /* JADX WARN: Type inference failed for: r0v49, types: [X.05MF] */
    @Override // X.InterfaceC916960ZrP
    public final void P2() {
        TextView scrollText;
        String str;
        String str2;
        String string;
        String subText;
        Integer type;
        Long lValueOf;
        final Context context;
        PreviewExitGuideData previewExitGuideData = this.r;
        if (previewExitGuideData != null) {
            if (this.s == null && (context = this.context) != null) {
                this.s = new FrameLayout(context) { // from class: X.05MF
                    public final View a;
                    public final DuxTextView b;
                    public final DuxTextView c;
                    public final DuxTextView d;
                    public final AvatarWithBorderView e;
                    public final AvatarWithBorderView f;
                    public final TextView g;
                    public final DuxImageView h;
                    public final ViewGroup i;
                    public final TextView j;

                    public final DuxTextView getBottomTextView() {
                        return this.c;
                    }

                    public final View getContainerView() {
                        return this.a;
                    }

                    public final ViewGroup getContentView() {
                        return this.i;
                    }

                    public final AvatarWithBorderView getLiveTabGuideAvatarView() {
                        return this.f;
                    }

                    public final AvatarWithBorderView getLiveTabGuideAvatarViewWhole() {
                        return this.e;
                    }

                    public final TextView getLiveTag() {
                        return this.g;
                    }

                    public final DuxTextView getPageGuideButton() {
                        return this.d;
                    }

                    public final DuxImageView getPageGuideIcon() {
                        return this.h;
                    }

                    public final TextView getScrollText() {
                        return this.j;
                    }

                    public final DuxTextView getTopTextView() {
                        return this.b;
                    }

                    @Override // android.view.View
                    public final boolean onTouchEvent(MotionEvent motionEvent) {
                        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                        if (boolValueOf != null) {
                            boolean zBooleanValue = boolValueOf.booleanValue();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    v2.LIZJ(zBooleanValue, motionEvent, this);
                                    return zBooleanValue;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.pageguide.PreviewPageGuideViewV2", "com_ss_android_ugc_aweme_feed_widget_pageguide_PreviewPageGuideViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, null, 0);
                        Intrinsics.checkNotNullParameter(context, "context");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d226a, this, true);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bc2);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        AvatarWithBorderView avatarWithBorderView = (AvatarWithBorderView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        this.e = avatarWithBorderView;
                        avatarWithBorderView.setBorderColor(R.color.__res_0x7f061234);
                        avatarWithBorderView.setBorderWidth(2);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bc3);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        AvatarWithBorderView avatarWithBorderView2 = (AvatarWithBorderView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        this.f = avatarWithBorderView2;
                        avatarWithBorderView2.setBorderColor(R.color.__res_0x7f061234);
                        avatarWithBorderView2.setBorderWidth(2);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._01d_res_0x7f0aafc9);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                        this.b = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b_r_res_0x7f0a130a);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                        this.c = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kfe);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
                        this.d = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.o_o_res_0x7f0a6602);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
                        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kcd);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
                        this.h = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
                        this.i = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.d0e);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wy3);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
                        this.j = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
                    }

                    public static void LIZ(C05MF c05mf, PreviewExitGuideData previewExitGuide, Function0 onGuideClick, final Function0 onOtherAreaClick, PreviewLiveTabGuideScene scene) {
                        int size;
                        String str3;
                        User user;
                        ImageModel avatarThumb;
                        List<String> list;
                        User user2;
                        ImageModel avatarThumb2;
                        List<String> list2;
                        Intrinsics.checkNotNullParameter(previewExitGuide, "previewExitGuide");
                        Intrinsics.checkNotNullParameter(onGuideClick, "onGuideClick");
                        Intrinsics.checkNotNullParameter(onOtherAreaClick, "onOtherAreaClick");
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        List<User> userList = previewExitGuide.getUserList();
                        if (userList != null) {
                            size = userList.size();
                        } else {
                            size = 0;
                        }
                        if (size >= 2) {
                            AvatarWithBorderView avatarWithBorderView = c05mf.e;
                            List<User> userList2 = previewExitGuide.getUserList();
                            String str4 = null;
                            if (userList2 != null && (user2 = userList2.get(0)) != null && (avatarThumb2 = user2.getAvatarThumb()) != null && (list2 = avatarThumb2.mUrls) != null) {
                                str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list2);
                            } else {
                                str3 = null;
                            }
                            FrescoHelper.bindImage((RemoteImageView) avatarWithBorderView, str3);
                            AvatarWithBorderView avatarWithBorderView2 = c05mf.f;
                            List<User> userList3 = previewExitGuide.getUserList();
                            if (userList3 != null && (user = userList3.get(1)) != null && (avatarThumb = user.getAvatarThumb()) != null && (list = avatarThumb.mUrls) != null) {
                                str4 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list);
                            }
                            FrescoHelper.bindImage((RemoteImageView) avatarWithBorderView2, str4);
                        }
                        c05mf.g.setText(previewExitGuide.getTag());
                        c05mf.b.setText(previewExitGuide.getMainText());
                        c05mf.c.setText(previewExitGuide.getSubText());
                        int i = C05MG.LIZ[scene.ordinal()];
                        if (i != 1) {
                            if (i == 2) {
                                c05mf.d.setVisibility(8);
                                c05mf.h.setVisibility(0);
                            }
                        } else {
                            c05mf.h.setVisibility(8);
                            c05mf.d.setVisibility(0);
                            c05mf.d.setText(previewExitGuide.getButtText());
                        }
                        ViewGroup viewGroup = c05mf.i;
                        if (viewGroup != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS40S0100000_2(onGuideClick, 2178));
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c05mf.a, new ACListenerS40S0100000_2(onOtherAreaClick, 2179));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(c05mf.a, new View.OnLongClickListener() { // from class: X.0512
                            @Override // android.view.View.OnLongClickListener
                            public final boolean onLongClick(View view) {
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    return LIZ(this, view);
                                }
                                OperateMonitor.onLongClick(view, AnonymousClass0512.class.getName());
                                return LIZ(this, view);
                            }

                            public static boolean LIZ(AnonymousClass0512 anonymousClass0512, View view) {
                                String simpleName;
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",3,");
                                        sb.append(anonymousClass0512.toString());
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
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.pageguide.PreviewPageGuideViewV2$bindData$5", "com_ss_android_ugc_aweme_feed_widget_pageguide_PreviewPageGuideViewV2$bindData$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                onOtherAreaClick.invoke();
                                if (Boolean.TRUE != null) {
                                    return true;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }
                        });
                    }
                };
            }
            C05MF c05mf = this.s;
            if (c05mf != null) {
                C05MF.LIZ(c05mf, previewExitGuideData, new ComplexPreviewTabLiveGuideWidget$showDialogAction$1$2(this), new ComplexPreviewTabLiveGuideWidget$showDialogAction$1$3(this), this.z);
            }
            C05MF c05mf2 = this.s;
            if (c05mf2 != null) {
                scrollText = c05mf2.getScrollText();
            } else {
                scrollText = null;
            }
            this.C = scrollText;
            ViewGroup viewGroup = this.containerView;
            if ((viewGroup instanceof ViewGroup) && viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            }
            ViewGroup viewGroup2 = this.containerView;
            if ((viewGroup2 instanceof ViewGroup) && viewGroup2 != null) {
                viewGroup2.addView(this.s);
            }
            ViewGroup viewGroup3 = this.containerView;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(0);
            }
            C922050Zzc unRecyclableData = getUnRecyclableData();
            if (unRecyclableData != null) {
                unRecyclableData.LJ = true;
            }
            C922050Zzc unRecyclableData2 = getUnRecyclableData();
            if ((unRecyclableData2 instanceof C920700ZxR) && unRecyclableData2 != null) {
                unRecyclableData2.LJIIZILJ = true;
            }
            if (this.z == PreviewLiveTabGuideScene.DIALOG_WITH_TEXT_STYLE) {
                Lazy lazy = LiveExitGuidePreviewShowKeva.LIZ;
                Room room = this.f10189t;
                if (room != null) {
                    lValueOf = Long.valueOf(room.getId());
                } else {
                    lValueOf = null;
                }
                String roomId = String.valueOf(lValueOf);
                Intrinsics.checkNotNullParameter(roomId, "roomId");
                C925070a4U.LIZIZ.LIZJ(new C23611096w(roomId));
            }
            if (this.z == PreviewLiveTabGuideScene.DIALOG_WITH_ICON_STYLE) {
                LocalTestGlobalLiveTabFreqSetting.LIZ();
                C1067410dm4 c1067410dm4 = C1067410dm4.LIZIZ;
                c1067410dm4.LJIIIIZZ(this.q);
                c1067410dm4.LIZ(new C1027790ckA(null, null, null));
                MainThreadPostUtils.LIZJ(this.A, ((C925050a4S) LivePreviewLiveTabGuideExp.LIZIZ.getValue()).LIZ() * 1000);
            }
            xi(true, false);
            Room room2 = this.f10189t;
            if (room2 != null) {
                LiveLogParam liveLogParamFromRoom = LiveLogParamUtilKt.fromRoom(LiveLogParam.LJIIIZ, room2);
                VHPreviewContext vHPreviewContextEh = Eh();
                String str3 = "";
                if (vHPreviewContextEh == null || (str = vHPreviewContextEh.j) == null) {
                    str = "";
                }
                liveLogParamFromRoom.LIZ = str;
                liveLogParamFromRoom.LIZIZ = "live_cell";
                liveLogParamFromRoom.LJ = "click";
                VHPreviewContext vHPreviewContextEh2 = Eh();
                if (vHPreviewContextEh2 == null || (str2 = vHPreviewContextEh2.o) == null) {
                    str2 = "";
                }
                liveLogParamFromRoom.LIZJ("request_id", str2);
                PreviewExitGuideData previewExitGuideData2 = this.r;
                if (previewExitGuideData2 == null || (type = previewExitGuideData2.getType()) == null || (string = type.toString()) == null) {
                    string = "";
                }
                liveLogParamFromRoom.LIZJ("guide_type", string);
                liveLogParamFromRoom.LIZJ("guide_scene", this.z.getScene());
                PreviewExitGuideData previewExitGuideData3 = this.r;
                if (previewExitGuideData3 != null && (subText = previewExitGuideData3.getSubText()) != null) {
                    str3 = subText;
                }
                liveLogParamFromRoom.LIZJ("guide_text_subtitle", str3);
                ui(liveLogParamFromRoom);
                LiveOuterService.LLLLLLIL().LLIIIJ();
                C921650Zyy.LIZ.LIZIZ("livesdk_leavescene_tablive_guide_show", liveLogParamFromRoom);
            }
            C0BE4.LIZ.LIZ(this.p);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        this.f10189t = room;
    }

    @Subscribe
    public final void onReceiveOccupyEvent(C775700UOf event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public final void onCountDownEvent(int i) {
        String strLIZ;
        TextView textView = this.C;
        if (textView != null) {
            if (i == 0) {
                strLIZ = C1621630sBy.LJJIII(R.string.__res_0x7f1152f3);
            } else {
                strLIZ = C920890Zxk.LIZ(i);
            }
            textView.setText(strLIZ);
        }
    }

    public final void ui(LiveLogParam liveLogParam) {
        String str = this.D;
        if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
            liveLogParam.LIZJ("tablive_guide_id", str);
        }
        String strWi = wi();
        if ((!StringsKt__StringsKt.isBlank(strWi)) && strWi != null) {
            liveLogParam.LIZJ("tablive_guide_anchor_id", strWi);
        }
    }

    public final void xi(boolean z, boolean z2) {
        String string;
        if (z) {
            string = UUID.randomUUID().toString();
        } else if (!z2) {
            string = null;
        } else {
            string = this.D;
        }
        this.D = string;
    }

    @Override // X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        String str;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility == null || topTabAbility.getTabPosition("homepage_tablive") < 0) {
            return false;
        }
        if (!((LivePreviewExitGuideConfig) this.x.getValue()).LIZIZ() && ((C925050a4S) LivePreviewLiveTabGuideExp.LIZIZ.getValue()).LIZIZ() != 0) {
            return false;
        }
        Lazy lazy = LiveExitGuidePreviewShowKeva.LIZ;
        if (vHPreviewContext == null || (str = vHPreviewContext.j) == null) {
            str = "";
        }
        return LiveExitGuidePreviewShowKeva.LIZ(str);
    }
}
