package com.ss.android.ugc.aweme.profile.panda;

import X.AbstractC19287710Rc;
import X.C0W3D;
import X.C1062803yx;
import X.C10TV;
import X.C10UV;
import X.C11B4;
import X.C19348710g6;
import X.C19353810gv;
import X.C19354010gx;
import X.C19810812Wh;
import X.C19810912Wi;
import X.C21615119bm;
import X.C304400zv;
import X.C895903Vi;
import X.InterfaceC19353910gw;
import X.RunnableC19307910Yw;
import X.RunnableC19350510gO;
import Y.ACListenerS57S0100000_20;
import Y.AObjectS175S0100000_38;
import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.bottomsheet.dialogfragment.AbsBottomSheetDialogFragment;
import com.ss.android.ugc.aweme.commercialize.IAdProfileService;
import com.ss.android.ugc.aweme.commercialize.bottomsheet.BottomSheetWebPageServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.profile.impl.AdProfileServiceImpl;
import com.ss.android.ugc.aweme.commercialize.profile.impl.ProfileAdBottomLayout;
import com.ss.android.ugc.aweme.commercialize.service.IAdShowUtilsService;
import com.ss.android.ugc.aweme.commercialize.service.IBottomSheetWebPageService;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.utils.AdShowUtilsServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaAdBottomContainer;
import com.ss.android.ugc.aweme.profile.ui.EnterpriseTabFragment;
import com.ss.android.ugc.aweme.profile.ui.UserProfileActivity;
import com.ss.android.ugc.aweme.profile.util.ProfileSchemaKey;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class PandaAdBottomContainer extends C10TV implements WeakHandler.IHandler, ViewPager.OnPageChangeListener, ByteXGenericLifecycleObserver {
    public final RunnableC19307910Yw A;
    public final RunnableC19350510gO B;
    public long h;
    public long i;
    public ViewGroup j;
    public ViewStub k;
    public C19353810gv l;

    /* renamed from: m, reason: collision with root package name */
    public View f11801m;
    public InterfaceC19353910gw r;
    public final WeakHandler s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11802t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;
    public final String d = "PandaAdBottomContainer";
    public final int e = 300;
    public final int f = 100;
    public final int g = 90;
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 545));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 546));
    public final double p = 0.030000000000000027d;
    public final C21615119bm q = new C21615119bm();

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.C10TV
    public final boolean LJJLIIIJ() {
        return true;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    @Override // X.C10TV
    public final String LJJIJIL() {
        return this.d;
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.j;
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        LJJZ(0);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        InterfaceC19353910gw interfaceC19353910gw = this.r;
        if (interfaceC19353910gw != null) {
            Intrinsics.checkNotNull(interfaceC19353910gw);
            interfaceC19353910gw.w1();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        InterfaceC19353910gw interfaceC19353910gw = this.r;
        if (interfaceC19353910gw != null) {
            Intrinsics.checkNotNull(interfaceC19353910gw);
            interfaceC19353910gw.R0();
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.10Yw] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.10gO] */
    public PandaAdBottomContainer() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "PandaAdBottomContainer_<init>_mHandler");
        this.s = weakHandler;
        this.A = new Runnable() { // from class: X.10Yw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Aweme aweme;
                C19348710g6 c19348710g6LJJJJLL = this.a.LJJJJLL();
                if (c19348710g6LJJJJLL != null) {
                    aweme = c19348710g6LJJJJLL.LIZIZ;
                } else {
                    aweme = null;
                }
                if (aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null) {
                    PandaAdBottomContainer pandaAdBottomContainer = this.a;
                    if (pandaAdBottomContainer.h != 0) {
                        pandaAdBottomContainer.LJL(aweme);
                        PandaAdBottomContainer pandaAdBottomContainer2 = this.a;
                        pandaAdBottomContainer2.h = 0L;
                        pandaAdBottomContainer2.LJJIZ().LJJIIZ(this.a.h);
                    }
                }
                Aweme awemeLJIILLIIL = this.a.LJJIZ().LJIILLIIL();
                if (awemeLJIILLIIL != null) {
                    PandaAdBottomContainer pandaAdBottomContainer3 = this.a;
                    if (AwemeRawAdExtensions.LIZIZ(awemeLJIILLIIL) != null && pandaAdBottomContainer3.i != 0) {
                        pandaAdBottomContainer3.LJL(awemeLJIILLIIL);
                        pandaAdBottomContainer3.i = 0L;
                        pandaAdBottomContainer3.LJJIZ().LJJIIZ(pandaAdBottomContainer3.i);
                    }
                }
            }
        };
        this.B = new Runnable() { // from class: X.10gO
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:42:0x008b  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 461
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC19350510gO.run():void");
            }
        };
    }

    public final void LJJLJLI() {
        int curScrollY;
        AbstractC19287710Rc abstractC19287710RcLJJZ;
        int curScrollY2;
        TextView textView;
        PandaProfileUserPager pandaProfileUserPager = (PandaProfileUserPager) LJJIJ(PandaProfileUserPager.class);
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        float fDip2Px = UIUtils.dip2Px(appContextManager.getApplicationContext(), this.f);
        C19353810gv c19353810gv = this.l;
        if (c19353810gv != null) {
            Intrinsics.checkNotNull(c19353810gv);
            if (c19353810gv.LIZ) {
                C10UV c10uv = (C10UV) this.o.getValue();
                if (c10uv != null) {
                    curScrollY = c10uv.getCurScrollY();
                } else {
                    curScrollY = 0;
                }
                if (curScrollY > fDip2Px) {
                    if (pandaProfileUserPager != null) {
                        abstractC19287710RcLJJZ = pandaProfileUserPager.LJJZ();
                    } else {
                        abstractC19287710RcLJJZ = null;
                    }
                    if (abstractC19287710RcLJJZ instanceof EnterpriseTabFragment) {
                        if (this.f11801m == null) {
                            ViewStub viewStub = (ViewStub) this.n.getValue();
                            Intrinsics.checkNotNull(viewStub);
                            View viewInflate = viewStub.inflate();
                            this.f11801m = viewInflate;
                            if (viewInflate != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.hrz)) != null) {
                                C19353810gv c19353810gv2 = this.l;
                                Intrinsics.checkNotNull(c19353810gv2);
                                String str = c19353810gv2.LIZIZ;
                                if (str == null) {
                                    str = "";
                                }
                                textView.setText(str);
                            }
                            View view = this.f11801m;
                            if (view != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS57S0100000_20(pandaProfileUserPager, 143));
                            }
                        }
                        float fDip2Px2 = UIUtils.dip2Px(appContextManager.getApplicationContext(), this.g);
                        C10UV c10uv2 = (C10UV) this.o.getValue();
                        if (c10uv2 != null) {
                            curScrollY2 = c10uv2.getCurScrollY();
                        } else {
                            curScrollY2 = 0;
                        }
                        float f = (curScrollY2 - fDip2Px) / fDip2Px2;
                        View view2 = this.f11801m;
                        Intrinsics.checkNotNull(view2);
                        view2.setAlpha(Math.min(1.0f, Math.max(0.0f, f)));
                        View view3 = this.f11801m;
                        Intrinsics.checkNotNull(view3);
                        view3.setVisibility(0);
                        C19353810gv c19353810gv3 = this.l;
                        Intrinsics.checkNotNull(c19353810gv3);
                        c19353810gv3.onShowEvent();
                        return;
                    }
                }
            }
        }
        View view4 = this.f11801m;
        if (view4 == null) {
            return;
        }
        view4.setVisibility(8);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        LJJLJLI();
    }

    public final void LJJZ(int i) {
        InterfaceC19353910gw interfaceC19353910gw;
        if (isViewValid() && (interfaceC19353910gw = this.r) != null) {
            Intrinsics.checkNotNull(interfaceC19353910gw);
            interfaceC19353910gw.LLJL(i);
        }
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) {
        InterfaceC19353910gw interfaceC19353910gw;
        Intrinsics.checkNotNullParameter(user, "user");
        this.f11802t = false;
        UrlModel urlModelLIZIZ = C0W3D.LIZIZ(user);
        if (urlModelLIZIZ != null && isViewValid() && this.v && (interfaceC19353910gw = this.r) != null) {
            Intrinsics.checkNotNull(interfaceC19353910gw);
            interfaceC19353910gw.LLJZ(urlModelLIZIZ);
        }
    }

    public final void LJL(Aweme aweme) {
        if (AwemeRawAdExtensions.LIZIZ(aweme) != null) {
            C19810812Wh c19810812WhLIZ = C19810912Wi.LIZ();
            c19810812WhLIZ.LIZ = "homepage_ad";
            c19810812WhLIZ.LIZIZ = "homepage_close";
            c19810812WhLIZ.LJIIIZ("other");
            c19810812WhLIZ.LIZLLL(TimeUnit.SECONDS.toMillis(C304400zv.LIZ()));
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            Intrinsics.checkNotNull(awemeRawAdLIZIZ);
            c19810812WhLIZ.LIZJ(awemeRawAdLIZIZ.getCreativeId());
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            Intrinsics.checkNotNull(awemeRawAdLIZIZ2);
            c19810812WhLIZ.LJIIIIZZ(awemeRawAdLIZIZ2.getLogExtra());
            c19810812WhLIZ.LJIIJ(LJJIJIIJI());
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMsgFromRnAndH5(C895903Vi broadCastEvent) {
        JSONObject jSONObjectOptJSONObject;
        String str;
        Intrinsics.checkNotNullParameter(broadCastEvent, "broadCastEvent");
        JSONObject jSONObject = broadCastEvent.LIZIZ;
        if (jSONObject != null && TextUtils.equals(jSONObject.optString("eventName"), "showEnterpriseAppointmentServiceButton") && (jSONObjectOptJSONObject = broadCastEvent.LIZIZ.optJSONObject("data")) != null) {
            C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
            Aweme aweme = null;
            if (c19348710g6LJJJJLL != null) {
                str = c19348710g6LJJJJLL.LJJIIZI;
            } else {
                str = null;
            }
            if (TextUtils.equals(str, jSONObjectOptJSONObject.optString("userId"))) {
                if (this.l == null) {
                    this.l = new C19353810gv();
                }
                C19353810gv c19353810gv = this.l;
                if (c19353810gv != null) {
                    C19348710g6 c19348710g6LJJJJLL2 = LJJJJLL();
                    if (c19348710g6LJJJJLL2 != null) {
                        aweme = c19348710g6LJJJJLL2.LIZIZ;
                    }
                    c19353810gv.LIZ = true;
                    c19353810gv.LIZIZ = jSONObjectOptJSONObject.optString(MiPushMessage.KEY_TITLE);
                    c19353810gv.LIZJ = jSONObjectOptJSONObject.optString("page_type");
                    c19353810gv.LIZLLL = jSONObjectOptJSONObject.optString("module_id");
                    c19353810gv.LJFF = aweme;
                }
                LJJLJLI();
            }
        }
    }

    public final void LJLI(boolean z) {
        AwemeRawAd awemeRawAdLIZIZ;
        boolean z2;
        boolean z3;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ2;
        Aweme aweme2;
        Aweme aweme3;
        if (!isViewValid() || this.r == null || this.f11802t) {
            return;
        }
        C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
        String openUrl = null;
        if (c19348710g6LJJJJLL != null && (aweme3 = c19348710g6LJJJJLL.LIZIZ) != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19348710g6 c19348710g6LJJJJLL2 = LJJJJLL();
        if (c19348710g6LJJJJLL2 != null && (aweme2 = c19348710g6LJJJJLL2.LIZIZ) != null && aweme2.isAd() && awemeRawAdLIZIZ != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        IAdOpenUtilsService iAdOpenUtilsServiceLIZ = AdOpenUtilsService.LIZ();
        C19348710g6 c19348710g6LJJJJLL3 = LJJJJLL();
        if (c19348710g6LJJJJLL3 != null && (aweme = c19348710g6LJJJJLL3.LIZIZ) != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            openUrl = awemeRawAdLIZIZ2.getOpenUrl();
        }
        boolean zLJII = iAdOpenUtilsServiceLIZ.LJII(openUrl);
        if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getOriginalSystemOrigin() == 72) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (((!z2 || !zLJII || !z3) && !this.q.hasLandPage() && !this.q.isDownloadMode() && !this.q.hasAdPhone()) || !this.q.isRealAuthor()) {
            return;
        }
        InterfaceC19353910gw interfaceC19353910gw = this.r;
        Intrinsics.checkNotNull(interfaceC19353910gw);
        interfaceC19353910gw.LJJZZI(z);
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        ViewStub viewStub;
        C1062803yx c1062803yx;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.j = viewGroup;
        if (viewGroup != null) {
            viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.x3);
        } else {
            viewStub = null;
        }
        this.k = viewStub;
        LJJLIIJ(new AObjectS175S0100000_38(this, 130));
        LJJLIIIJILLIZJL(this);
        LJJLIIIJLLLLLLLZ(new AObjectS175S0100000_38(this, 134));
        PandaProfileUserPager pandaProfileUserPager = (PandaProfileUserPager) LJJIJ(PandaProfileUserPager.class);
        if (pandaProfileUserPager != null && (c1062803yx = pandaProfileUserPager.g) != null) {
            c1062803yx.addOnPageChangeListener(this);
        }
        InterfaceC19353910gw interfaceC19353910gw = this.r;
        if (interfaceC19353910gw != null) {
            Intrinsics.checkNotNull(interfaceC19353910gw);
            interfaceC19353910gw.LJZI();
        }
        if (viewGroup != null) {
            TimonTransmit.android_view_View_removeCallbacks(viewGroup, this.B);
            TimonTransmit.android_view_View_post(viewGroup, this.B);
        }
        return viewGroup;
    }

    public final void LJJLJ(final Aweme aweme, final Boolean bool) {
        final Aweme aweme2;
        IAdProfileService iAdProfileServiceLIZJ;
        String str;
        String str2 = null;
        if (this.r == null) {
            C19354010gx c19354010gx = new C19354010gx();
            C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
            if (c19348710g6LJJJJLL != null) {
                aweme2 = c19348710g6LJJJJLL.LIZIZ;
                if (aweme2 != null) {
                    IAdShowUtilsService iAdShowUtilsServiceLJI = AdShowUtilsServiceImpl.LJI();
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
                    C19348710g6 c19348710g6LJJJJLL2 = LJJJJLL();
                    if (c19348710g6LJJJJLL2 != null) {
                        str = c19348710g6LJJJJLL2.LJFF;
                    } else {
                        str = null;
                    }
                    c19354010gx.LJFF = iAdShowUtilsServiceLJI.LIZ(awemeRawAdLIZIZ, str);
                }
            } else {
                aweme2 = null;
            }
            this.s.postDelayed(new Runnable() { // from class: X.1192
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException, Resources.NotFoundException {
                    String str3;
                    AwemeRawAd awemeRawAdLIZIZ2;
                    Bundle bundleLJIILL;
                    Object objCreateFailure;
                    Map<String, Object> adExtraData;
                    String strLIZLLL;
                    PandaAdBottomContainer pandaAdBottomContainer = this.a;
                    Aweme aweme3 = aweme2;
                    Boolean bool2 = bool;
                    if ((pandaAdBottomContainer.LJJIJIIJI() instanceof UserProfileActivity) && aweme3 != null) {
                        C19348710g6 c19348710g6LJJJJLL3 = pandaAdBottomContainer.LJJJJLL();
                        if (c19348710g6LJJJJLL3 != null) {
                            str3 = c19348710g6LJJJJLL3.LJFF;
                        } else {
                            str3 = null;
                        }
                        if (Intrinsics.areEqual(str3, "general_search") && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null) {
                            if (awemeRawAdLIZIZ2.isUseGoodsDetail()) {
                                C19290610Sf c19290610SfLJJIL = pandaAdBottomContainer.LJJIL();
                                if (c19290610SfLJJIL != null) {
                                    strLIZLLL = c19290610SfLJJIL.LIZLLL(ProfileSchemaKey.RAW_AD_DATA);
                                } else {
                                    strLIZLLL = null;
                                }
                                if (Intrinsics.areEqual(bool2, Boolean.TRUE)) {
                                    C2264041Dcl.LIZIZ.LJIIL(pandaAdBottomContainer.LJJIJIIJI(), aweme3, null, strLIZLLL);
                                    return;
                                }
                                return;
                            }
                            if (awemeRawAdLIZIZ2.getProfileWithIM() != 0 && !awemeRawAdLIZIZ2.isDisableUserprofileAdLabel()) {
                                C2264041Dcl.LIZIZ.LIZIZ(pandaAdBottomContainer.LJJIJIIJI(), aweme3, "general_search", null, null);
                                return;
                            }
                            if (awemeRawAdLIZIZ2.getProfileWithWebview() != 2) {
                                return;
                            }
                            FragmentActivity fragmentActivityLJJIJIIJI = pandaAdBottomContainer.LJJIJIIJI();
                            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme3);
                            Intrinsics.checkNotNull(awemeRawAdLIZIZ3);
                            String webUrl = awemeRawAdLIZIZ3.getWebUrl();
                            if (TextUtils.isEmpty(webUrl) || fragmentActivityLJJIJIIJI == null) {
                                return;
                            }
                            C196Y c196y = C196Y.LIZIZ;
                            if (c196y.LJIILL(fragmentActivityLJJIJIIJI, aweme3) == null) {
                                bundleLJIILL = new Bundle();
                            } else {
                                bundleLJIILL = c196y.LJIILL(fragmentActivityLJJIJIIJI, aweme3);
                                Intrinsics.checkNotNull(bundleLJIILL);
                            }
                            Resources resources = fragmentActivityLJJIJIIJI.getResources();
                            int dimensionPixelSize = resources.getDimensionPixelSize(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "status_bar_height", "dimen", "android"));
                            if (dimensionPixelSize == 0) {
                                dimensionPixelSize = (int) (ScreenUtils.getScreenHeight(fragmentActivityLJJIJIIJI) * pandaAdBottomContainer.p);
                            }
                            IBottomSheetWebPageService iBottomSheetWebPageServiceLIZLLL = BottomSheetWebPageServiceImpl.LIZLLL();
                            Intrinsics.checkNotNull(webUrl);
                            AbsBottomSheetDialogFragment absBottomSheetDialogFragmentLIZ = iBottomSheetWebPageServiceLIZLLL.LIZ(dimensionPixelSize, webUrl, bundleLJIILL, fragmentActivityLJJIJIIJI);
                            if (absBottomSheetDialogFragmentLIZ == null || fragmentActivityLJJIJIIJI.isFinishing() || fragmentActivityLJJIJIIJI.isDestroyed() || fragmentActivityLJJIJIIJI.getSupportFragmentManager().isStateSaved()) {
                                return;
                            }
                            try {
                                absBottomSheetDialogFragmentLIZ.show(fragmentActivityLJJIJIIJI.getSupportFragmentManager(), "");
                                objCreateFailure = Unit.INSTANCE;
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.pan.PandaAdBottomContainer", "openSearchAdLightWebPage", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (thM1869exceptionOrNullimpl != null) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("error_msg", thM1869exceptionOrNullimpl.getMessage());
                                ApmAgent.monitorEvent("open_search_ad_light_web_page_error", jSONObject, null, null);
                            }
                            C19810812Wh c19810812WhLIZ = C19810912Wi.LIZ();
                            c19810812WhLIZ.LIZ = "result_ad";
                            c19810812WhLIZ.LIZIZ = "open_url_h5";
                            c19810812WhLIZ.LJ(aweme3);
                            C0YG3 c0yg3LLLLLZL = C1IUN.LIZJ.LLLLLZL();
                            if (c0yg3LLLLLZL != null && (adExtraData = c0yg3LLLLLZL.getAdExtraData(awemeRawAdLIZIZ3.getCreativeIdStr())) != null) {
                                c19810812WhLIZ.LIZ(adExtraData);
                            }
                            c19810812WhLIZ.LJIIJ(null);
                        }
                    }
                }
            }, 50L);
            c19354010gx.LJ = this.k;
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdProfileService.class, false);
            if (serviceFromMap != null) {
                iAdProfileServiceLIZJ = (IAdProfileService) serviceFromMap;
            } else {
                iAdProfileServiceLIZJ = AdProfileServiceImpl.LIZJ();
            }
            ProfileAdBottomLayout profileAdBottomLayoutLIZ = iAdProfileServiceLIZJ.LIZ(c19354010gx);
            this.r = profileAdBottomLayoutLIZ;
            if (profileAdBottomLayoutLIZ != null) {
                profileAdBottomLayoutLIZ.LJZI();
            }
        }
        InterfaceC19353910gw interfaceC19353910gw = this.r;
        if (interfaceC19353910gw != null) {
            C19354010gx c19354010gx2 = new C19354010gx();
            FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
            C19348710g6 c19348710g6LJJJJLL3 = LJJJJLL();
            if (c19348710g6LJJJJLL3 != null) {
                str2 = c19348710g6LJJJJLL3.LJFF;
            }
            C11B4 c11b4 = new C11B4() { // from class: X.11B0
                @Override // X.C11B4
                public final void LIZLLL() {
                    PandaAdBottomContainer pandaAdBottomContainer = this.LIZ;
                    pandaAdBottomContainer.f11802t = true;
                    pandaAdBottomContainer.LJJIJIIJI();
                    Aweme aweme3 = aweme;
                    if (aweme3 != null && aweme3.isAd()) {
                        C1570310qrC.LIZIZ.onClickProfileAdBottomCloseEvent("homepage_ad", "close", AwemeRawAdExtensions.LIZIZ(aweme3));
                    }
                }

                @Override // X.C11B4
                public final void LIZJ(Activity activity) {
                    Aweme aweme3 = aweme;
                    if (activity != null && aweme3 != null) {
                        AdOpenUtilsService.LIZ().LJIIZILJ(activity, aweme3);
                    }
                }

                @Override // X.C11B4
                public final void LIZIZ(Aweme aweme3, C19774212If adOpenCallBack, String eventType, String str3) {
                    String openUrl;
                    AwemeRawAd awemeRawAdLIZIZ2;
                    Intrinsics.checkNotNullParameter(adOpenCallBack, "adOpenCallBack");
                    Intrinsics.checkNotNullParameter(eventType, "eventType");
                    if (aweme3 != null && aweme3.isAd() && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null && awemeRawAdLIZIZ2.getAdStyleType() == 11) {
                        eventType = "homepage_hot";
                    }
                    AdOpenUtilsService.LIZ().LJIIIIZZ(aweme3, eventType);
                    FragmentActivity fragmentActivityLJJIJIIJI2 = this.LIZ.LJJIJIIJI();
                    C21615119bm c21615119bm = this.LIZ.q;
                    if (aweme3 != null && aweme3.isAd()) {
                        openUrl = AwemeRawAdExtensions.LIZIZ(aweme3).getOpenUrl();
                    } else {
                        openUrl = "";
                    }
                    if (C1570310qrC.LIZIZ.LJIILL(openUrl)) {
                        FeedRawAdLogServiceImpl.LJLLI().LJJIFFI(fragmentActivityLJJIJIIJI2, aweme3);
                    } else {
                        FeedRawAdLogServiceImpl.LJLLI().LJL(fragmentActivityLJJIJIIJI2, aweme3);
                        FeedRawAdLogServiceImpl.LJLLI().LJJJJI(fragmentActivityLJJIJIIJI2, aweme3);
                    }
                    AdOpenUtilsService.LIZ().LJJ(fragmentActivityLJJIJIIJI2, aweme3, c21615119bm, 7, str3, adOpenCallBack);
                }

                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                /* JADX WARN: Removed duplicated region for block: B:36:0x00ce  */
                @Override // X.C11B4
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r10, X.C19774212If r11, java.lang.String r12, java.lang.String r13) {
                    /*
                        r9 = this;
                        java.lang.String r0 = "adOpenCallBack"
                        r8 = r11
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                        java.lang.String r0 = "eventType"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                        com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService r0 = com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService.LIZ()
                        r4 = r10
                        r0.LJIIIIZZ(r4, r12)
                        com.ss.android.ugc.aweme.profile.panda.PandaAdBottomContainer r0 = r9.LIZ
                        androidx.fragment.app.FragmentActivity r3 = r0.LJJIJIIJI()
                        com.ss.android.ugc.aweme.profile.panda.PandaAdBottomContainer r0 = r9.LIZ
                        X.19bm r5 = r0.q
                        if (r4 == 0) goto L4f
                        boolean r0 = r4.isAd()
                        if (r0 == 0) goto L4f
                        com.ss.android.ugc.aweme.feed.model.AwemeRawAd r1 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r4)
                        com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r4)
                        java.lang.String r2 = r0.getOpenUrl()
                        java.lang.String r1 = r1.getType()
                        boolean r0 = android.text.TextUtils.isEmpty(r1)
                        if (r0 != 0) goto L4f
                        r1.getClass()
                        int r0 = r1.hashCode()
                        switch(r0) {
                            case -1354573786: goto L50;
                            case 96801: goto L67;
                            case 117588: goto L8d;
                            case 3083120: goto L96;
                            case 3148996: goto Lad;
                            case 957829685: goto Lc4;
                            case 1893962841: goto Lfe;
                            default: goto L45;
                        }
                    L45:
                        com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService r2 = com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService.LIZ()
                        r6 = 8
                        r7 = r13
                        r2.LJJ(r3, r4, r5, r6, r7, r8)
                    L4f:
                        return
                    L50:
                        java.lang.String r0 = "coupon"
                        boolean r0 = r1.equals(r0)
                        if (r0 == 0) goto L45
                        com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService r0 = com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl.LJLLI()
                        r0.LJJLIIIJJI(r3, r4)
                        com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService r0 = com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl.LJLLI()
                        r0.LJIJ(r3, r4)
                        goto L45
                    L67:
                        java.lang.String r0 = "app"
                        boolean r0 = r1.equals(r0)
                        if (r0 == 0) goto L45
                        com.ss.android.ugc.aweme.feed.model.AwemeRawAd r1 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r4)
                        if (r1 == 0) goto L45
                        com.ss.android.ugc.aweme.feed.model.PkgInfos r0 = r1.getPkgInfos()
                        if (r0 == 0) goto L45
                        com.ss.android.ugc.aweme.feed.model.PkgInfos r0 = r1.getPkgInfos()
                        boolean r0 = r0.getJumpWeb()
                        if (r0 == 0) goto L45
                        com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService r0 = com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl.LJLLI()
                        r0.LJJLIIIJJI(r3, r4)
                        goto L45
                    L8d:
                        java.lang.String r0 = "web"
                        boolean r0 = r1.equals(r0)
                        if (r0 != 0) goto Lce
                        goto L45
                    L96:
                        java.lang.String r0 = "dial"
                        boolean r0 = r1.equals(r0)
                        if (r0 == 0) goto L45
                        com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService r0 = com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl.LJLLI()
                        r0.LJLIIL(r3, r4)
                        com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService r0 = com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl.LJLLI()
                        r0.LJJLIIIJJI(r3, r4)
                        goto L45
                    Lad:
                        java.lang.String r0 = "form"
                        boolean r0 = r1.equals(r0)
                        if (r0 == 0) goto L45
                        com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService r0 = com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl.LJLLI()
                        r0.LJJJJIZL(r3, r4)
                        com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService r0 = com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl.LJLLI()
                        r0.LJJLIIIJJI(r3, r4)
                        goto L45
                    Lc4:
                        java.lang.String r0 = "counsel"
                        boolean r0 = r1.equals(r0)
                        if (r0 != 0) goto Lce
                        goto L45
                    Lce:
                        X.0qrC r0 = X.C1570310qrC.LIZIZ
                        boolean r0 = r0.LJIILL(r2)
                        if (r0 == 0) goto Ldf
                        com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService r0 = com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl.LJLLI()
                        r0.LJJIFFI(r3, r4)
                        goto L45
                    Ldf:
                        boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJJJJL(r12)
                        if (r0 == 0) goto Lee
                        com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService r0 = com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl.LJLLI()
                        r0.LJJLIIIJJI(r3, r4)
                        goto L45
                    Lee:
                        com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService r0 = com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl.LJLLI()
                        r0.LJJLIIIJJI(r3, r4)
                        com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService r0 = com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl.LJLLI()
                        r0.LJIIIZ(r3, r4)
                        goto L45
                    Lfe:
                        java.lang.String r0 = "redpacket"
                        boolean r0 = r1.equals(r0)
                        if (r0 == 0) goto L45
                        com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService r0 = com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl.LJLLI()
                        r0.LJJLIIIJJI(r3, r4)
                        com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService r0 = com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl.LJLLI()
                        r0.LJIIIIZZ(r3, r4)
                        goto L45
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C11B0.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, X.12If, java.lang.String, java.lang.String):void");
                }
            };
            c19354010gx2.LIZ = fragmentActivityLJJIJIIJI;
            c19354010gx2.LIZIZ = aweme;
            c19354010gx2.LIZJ = str2;
            c19354010gx2.LIZLLL = c11b4;
            interfaceC19353910gw.LLIIIJ(c19354010gx2);
        }
    }

    public final void LJJZZIII(long j, Aweme aweme) {
        if (AwemeRawAdExtensions.LIZIZ(aweme) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            C19810812Wh c19810812WhLIZ = C19810912Wi.LIZ();
            c19810812WhLIZ.LIZ = "homepage_ad";
            c19810812WhLIZ.LIZIZ = "homepage_close";
            c19810812WhLIZ.LJIIIZ("back");
            c19810812WhLIZ.LIZLLL(jCurrentTimeMillis);
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            Intrinsics.checkNotNull(awemeRawAdLIZIZ);
            c19810812WhLIZ.LIZJ(awemeRawAdLIZIZ.getCreativeId());
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            Intrinsics.checkNotNull(awemeRawAdLIZIZ2);
            c19810812WhLIZ.LJIIIIZZ(awemeRawAdLIZIZ2.getLogExtra());
            c19810812WhLIZ.LJIIJ(LJJIJIIJI());
            QmiHandler.removeCallbacks2(this.s, this.A);
        }
    }
}
