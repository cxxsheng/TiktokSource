package com.ss.android.ugc.aweme.familiar.friends_story.card.quick;

import X.AbstractC1078480e3v;
import X.AbstractViewOnClickListenerC2164708Ti;
import X.C0YU2;
import X.C1078470e3u;
import X.C10W6;
import X.C11B2;
import X.C1668510tPa;
import X.C1AVY;
import X.C2227308hI;
import X.C372501Qa;
import X.C786380UmH;
import X.C852703Es;
import X.C938800aQd;
import X.InterfaceC972203kL;
import X.ViewOnTouchListenerC2204408db;
import android.graphics.Bitmap;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.event.RoomStatusEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.commercialize.IAvatarDecorationViewService;
import com.ss.android.ugc.aweme.commercialize.service.AvatarDecorationViewService;
import com.ss.android.ugc.aweme.familiar.friends_story.exp.Story2LiveCircleAnimUISwitch;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateRequest;
import com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.UserVerify;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS33S0200100_22;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes33.dex */
public final class Story2FeedAvatarPresenter extends AbstractC1078480e3v {
    public static final /* synthetic */ int w = 0;
    public AvatarImageWithVerify n;
    public SmartImageView o;
    public View p;
    public LiveCircleView q;
    public C1668510tPa r;

    /* renamed from: t, reason: collision with root package name */
    public IAvatarDecorationViewService f9737t;
    public C0YU2 u;
    public final Lazy s = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(226));
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 264));

    public final void b0() {
        View view = this.p;
        if (view != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ViewOnTouchListenerC2204408db(0.5f, 1.0f));
        }
        View view2 = this.p;
        if (view2 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, view2, new ALambdaS908S0100000_24(this, 378));
        }
    }

    public final void Y(boolean z) {
        if (z) {
            SmartImageView smartImageView = this.o;
            if (smartImageView != null) {
                smartImageView.setVisibility(0);
            }
            AvatarImageWithVerify avatarImageWithVerify = this.n;
            if (avatarImageWithVerify != null) {
                avatarImageWithVerify.setVisibility(8);
                return;
            }
            return;
        }
        SmartImageView smartImageView2 = this.o;
        if (smartImageView2 != null) {
            smartImageView2.setVisibility(8);
        }
        AvatarImageWithVerify avatarImageWithVerify2 = this.n;
        if (avatarImageWithVerify2 == null) {
            return;
        }
        avatarImageWithVerify2.setVisibility(0);
    }

    @Override // X.AbstractC1078480e3v
    public final void observeVM(Fragment fragment) {
        C938800aQd c938800aQd;
        MutableLiveData mutableLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.r = (C1668510tPa) ViewModelProviders.of(fragment).get(C1668510tPa.class);
        InterfaceC972203kL interfaceC972203kL = this.g.i;
        if (interfaceC972203kL != null && (c938800aQd = (C938800aQd) interfaceC972203kL.LIZJ(C938800aQd.class)) != null && (mutableLiveData = c938800aQd.b) != null) {
            mutableLiveData.observe(fragment, new C852703Es(new ALambdaS906S0100000_22(this, 353)));
        }
    }

    public final void X(User user) {
        C0YU2 c0yu2 = this.u;
        if (c0yu2 != null) {
            c0yu2.LIZ(user, null, this.j);
        }
        if (user != null && user.isLive() && !user.isBlock() && !C10W6.LJIIIZ()) {
            C0YU2 c0yu22 = this.u;
            if (c0yu22 != null) {
                c0yu22.LJIILIIL = true;
            }
            LiveCircleView liveCircleView = this.q;
            if (liveCircleView != null) {
                liveCircleView.setVisibility(0);
            }
            MapModeKtxKt.runOnUiThread(getQuery(), 0L, new ALambdaS869S0100000_38(this, 180));
            return;
        }
        C0YU2 c0yu23 = this.u;
        if (c0yu23 != null) {
            c0yu23.LJIILIIL = false;
        }
        MapModeKtxKt.runOnUiThread(getQuery(), 0L, new ALambdaS869S0100000_38(this, 179));
        LiveCircleView liveCircleView2 = this.q;
        if (liveCircleView2 == null) {
            return;
        }
        liveCircleView2.setVisibility(8);
    }

    @Override // X.AbstractC1078480e3v
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        AvatarImageWithVerify avatarImageWithVerify = (AvatarImageWithVerify) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ns__res_0x7f0a5c81);
        if (avatarImageWithVerify != null) {
            avatarImageWithVerify.LJ();
        } else {
            avatarImageWithVerify = null;
        }
        this.n = avatarImageWithVerify;
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.id__res_0x7f0a3a35);
        this.q = (LiveCircleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._3zx_res_0x7f0ac272);
        this.f9737t = AvatarDecorationViewService.LJIIIZ();
        this.o = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.dwm);
        if (((Boolean) Story2LiveCircleAnimUISwitch.LIZ.getValue()).booleanValue()) {
            AvatarImageWithVerify avatarImageWithVerify2 = this.n;
            C0YU2 c0yu2 = new C0YU2(false, avatarImageWithVerify2, avatarImageWithVerify2, this.q, 0);
            C0YU2 c0yu22 = this.u;
            if (c0yu22 != null) {
                c0yu22.LJIILL = false;
            }
            this.u = c0yu2;
        }
    }

    @Override // X.AbstractC1078480e3v
    public final void T(C1078470e3u c1078470e3u) {
        User author;
        Long longOrNull;
        InterfaceC972203kL interfaceC972203kL;
        super.T(c1078470e3u);
        Aweme aweme = this.j;
        String eventType = null;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            C1AVY c1avy = C1AVY.b;
            C11B2 c11b2 = C11B2.LIZ;
            if (c1avy.LIZJ(author, c11b2)) {
                UrlModel urlModelLJIIJ = c1avy.LJIIJ(author, c11b2);
                if (urlModelLJIIJ != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModelLJIIJ));
                    lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                    lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                    lightenImageRequestBuilderLoad.callerId("story_feed_avatar");
                    lightenImageRequestBuilderLoad.into(this.o);
                    lightenImageRequestBuilderLoad.display();
                } else {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.ic_img_signin_defaultavatar);
                    lightenImageRequestBuilderLoad2.LJJIZ = true;
                    lightenImageRequestBuilderLoad2.callerId("story_feed_avatar");
                    lightenImageRequestBuilderLoad2.into(this.o);
                    lightenImageRequestBuilderLoad2.display();
                }
                Y(true);
            } else {
                AvatarImageWithVerify avatarImageWithVerify = this.n;
                if (avatarImageWithVerify != null) {
                    avatarImageWithVerify.setUserData(new UserVerify(author.getAvatarThumb(), author.getCustomVerify(), author.getEnterpriseVerifyReason(), Integer.valueOf(author.getVerificationType()), author.getWeiboVerify(), author.getAccountCertInfoStruct()));
                }
                AvatarImageWithVerify avatarImageWithVerify2 = this.n;
                if (avatarImageWithVerify2 != null) {
                    avatarImageWithVerify2.setVerifyIconSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                Y(false);
            }
            View view = this.p;
            if (view != null) {
                IAvatarDecorationViewService iAvatarDecorationViewService = this.f9737t;
                if (iAvatarDecorationViewService != null) {
                    iAvatarDecorationViewService.LJ(view, true);
                }
                IAvatarDecorationViewService iAvatarDecorationViewService2 = this.f9737t;
                if (iAvatarDecorationViewService2 != null) {
                    iAvatarDecorationViewService2.LIZJ(author, view.getContext(), new AbstractViewOnClickListenerC2164708Ti() { // from class: X.08Np
                        {
                            super(null);
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ViewEventTracker.onViewClick(view2);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view2);
                            } else {
                                OperateMonitor.onClick(view2, C2149808Np.class.getName());
                                LIZ(this, view2);
                            }
                        }

                        public static void LIZ(C2149808Np c2149808Np, View view2) {
                            String simpleName;
                            c2149808Np.c.b0();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(c2149808Np.toString());
                                    sb.append(',');
                                    if (view2 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view2.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.fri2.car.q.Story2FeedAvatarPresenter$bindAvatarDecoration$1$1", "com_ss_android_ugc_aweme_familiar_friends_story_card_quick_Story2FeedAvatarPresenter$bindAvatarDecoration$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                }
            }
            String uid = author.getUid();
            if (uid != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid)) != null) {
                long jLongValue = longOrNull.longValue();
                C0YU2 c0yu2 = this.u;
                if (c0yu2 != null) {
                    if (c1078470e3u != null && (interfaceC972203kL = c1078470e3u.i) != null) {
                        eventType = interfaceC972203kL.getEventType();
                    }
                    c0yu2.LJIILJJIL = eventType;
                }
                C0YU2 c0yu22 = this.u;
                if (c0yu22 != null) {
                    c0yu22.LJIILIIL = false;
                }
                X(author);
                Z(jLongValue, author);
            }
            b0();
        }
    }

    @Subscribe
    public final void onLiveStatusEvent(RoomStatusEvent event) {
        User author;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = this.j;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            String uid = author.getUid();
            Object liveSettingValue = null;
            if (uid != null) {
                longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid);
            } else {
                longOrNull = null;
            }
            long j = event.b;
            if (longOrNull != null && longOrNull.longValue() == j) {
                if (event.d) {
                    if (author.roomId != 0) {
                        ((LiveStateManagerV2) C786380UmH.LIZIZ()).LJIIJ(a0(this.j, this.h), longOrNull.longValue());
                    }
                    author.roomId = 0L;
                } else if (event.a != 0) {
                    if (author.roomId == 0) {
                        ((LiveStateManagerV2) C786380UmH.LIZIZ()).LJIIJ(a0(this.j, this.h), longOrNull.longValue());
                    }
                    author.roomId = event.a;
                }
                if (C372501Qa.LIZIZ.LIZJ()) {
                    liveSettingValue = Boolean.TRUE;
                } else {
                    ILive iLiveLLLFF = LiveOuterService.LLLLLLIL().LLLFF();
                    if (iLiveLLLFF != null) {
                        liveSettingValue = iLiveLLLFF.getLiveSettingValue("live_check_live_status_change", Boolean.TRUE);
                    }
                }
                if (Intrinsics.areEqual(liveSettingValue, Boolean.TRUE)) {
                    Z(longOrNull.longValue(), author);
                } else {
                    X(author);
                }
            }
        }
    }

    public final int a0(Aweme aweme, String str) {
        if (str == null || aweme == null) {
            return 0;
        }
        return LiveOuterService.LLLLLLIL().LJL(aweme, str);
    }

    public final void c0(UserLiveStatus userLiveStatus, User user) {
        if (user.roomId != userLiveStatus.LIZJ() || user.liveStatus != userLiveStatus.getLiveStatus()) {
            user.roomId = userLiveStatus.LIZJ();
            user.liveStatus = userLiveStatus.getLiveStatus();
            X(user);
        }
    }

    public final void Z(long j, User user) {
        LiveStateRequest.Builder builder = new LiveStateRequest.Builder();
        builder.LIZLLL(CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(j)));
        builder.LIZJ(CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(a0(this.j, this.h))));
        builder.LIZ(CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(LiveAdSupportService.LJIJ().LJIIIIZZ(this.j))));
        builder.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(LiveAdSupportService.LJIJ().LJIIL(this.j))));
        builder.LJIIIZ = new ALambdaS33S0200100_22(this, j, user, 2);
        ((LiveStateManagerV2) C786380UmH.LIZIZ()).LIZLLL(new LiveStateRequest(builder));
    }
}
