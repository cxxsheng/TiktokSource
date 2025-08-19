package com.ss.android.ugc.aweme.dsp.collect;

import X.AbstractActivityC2192071Ajy;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1307904xO;
import X.C14R6;
import X.C21712719rW;
import X.C2189081Af9;
import X.C2189171AfI;
import X.C2189191AfK;
import X.C2189431Afi;
import X.C2189451Afk;
import X.C2189551Afu;
import X.C2191221Aib;
import X.C2191251Aie;
import X.C2191521Aj5;
import X.C2191621AjF;
import X.InterfaceC2189141AfF;
import X.InterfaceC2189161AfH;
import X.InterfaceC2189231AfO;
import X.InterfaceC2192081Ajz;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS82S0100000_46;
import Y.AObjectS182S0100000_46;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.collect.CollectViewModel;
import com.ss.android.ugc.aweme.dsp.collect.OtherCollectActivity;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.DspScene;
import com.ss.android.ugc.aweme.dsp.guider.background.BackgroundPlayableGuideLogicCenter;
import com.ss.android.ugc.aweme.dsp.minibar.MinibarLogicCenter;
import com.ss.android.ugc.aweme.dsp.minibar.MinibarView;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playpage.event.StayDspPlayerEvent;
import com.ss.android.ugc.aweme.external.DspParam;
import com.ss.android.ugc.aweme.external.MiniLunaPageParams;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.external.PageParam;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.miniluna.collection.LunaOtherCollectViewModel;
import com.ss.android.ugc.aweme.miniluna.collection.MDLunaOtherCollectFragment;
import com.ss.android.ugc.aweme.miniluna.playlist.MiniLunaQueueName;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class OtherCollectActivity extends AbstractActivityC2192071Ajy implements InterfaceC2192081Ajz {
    public View g;
    public TextView h;
    public MinibarView i;
    public C2191221Aib j;
    public InterfaceC2189161AfH k;
    public C2189551Afu l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC2189141AfF f9589m;
    public boolean n;

    @Override // X.AbstractActivityC2192071Ajy
    public final boolean a4() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.InterfaceC2192081Ajz
    public final C2191221Aib getPlayerManager() {
        return this.j;
    }

    public OtherCollectActivity() {
        C2191221Aib c2191221Aib = new C2191221Aib(false);
        c2191221Aib.LJ = false;
        this.j = c2191221Aib;
    }

    @Override // X.InterfaceC2192081Ajz
    public final MDPageKey T1() {
        MDPageKey mDPageKey = (MDPageKey) getIntent().getParcelableExtra("KEY_PAGE_KEY_INFO");
        if (mDPageKey == null) {
            MDPageKey mDPageKeyLIZ = C14R6.LIZ(hashCode(), "others_music");
            getIntent().putExtra("KEY_PAGE_KEY_INFO", mDPageKeyLIZ);
            return mDPageKeyLIZ;
        }
        return mDPageKey;
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        InterfaceC2189161AfH interfaceC2189161AfH = this.k;
        if (interfaceC2189161AfH != null) {
            interfaceC2189161AfH.finish();
        }
        MDPageKey mDPageKey = this.b;
        if (mDPageKey != null) {
            C2191621AjF.LJ(mDPageKey);
        }
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        this.j.LJ();
        C2191521Aj5.LIZIZ = 0L;
        C2191521Aj5.LIZJ = 0L;
        C2191521Aj5.LIZLLL = false;
        super.onDestroy();
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.AbstractActivityC2192071Ajy
    public final PageContext X3() {
        MobParam mobParam;
        MDPageKey mDPageKey = this.b;
        Intrinsics.checkNotNull(mDPageKey);
        PageContext pageContext = new PageContext(mDPageKey, "others_music");
        DspParam dspParam = this.d;
        PageParam pageParam = null;
        if (dspParam != null) {
            mobParam = dspParam.getMobParam();
        } else {
            mobParam = null;
        }
        pageContext.c = mobParam;
        DspParam dspParam2 = this.d;
        if (dspParam2 != null) {
            pageParam = dspParam2.getPageParam();
        }
        pageContext.d = pageParam;
        return pageContext;
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.col.OtherCollectActivity", "com_ss_android_ugc_aweme_dsp_collect_OtherCollectActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ds.col.OtherCollectActivity", "com_ss_android_ugc_aweme_dsp_collect_OtherCollectActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void d4(int i) {
        MinibarLogicCenter minibarLogicCenter;
        MinibarLogicCenter minibarLogicCenter2;
        if (i == 0) {
            C2189551Afu c2189551Afu = this.l;
            if (c2189551Afu != null && (minibarLogicCenter2 = c2189551Afu.e) != null) {
                minibarLogicCenter2.LJIIJJI(false);
                return;
            }
            return;
        }
        C2189551Afu c2189551Afu2 = this.l;
        if (c2189551Afu2 == null || (minibarLogicCenter = c2189551Afu2.e) == null) {
            return;
        }
        minibarLogicCenter.LJIIJ(false);
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        ViewGroup.LayoutParams layoutParams;
        InterfaceC2189161AfH c2189191AfK;
        MutableLiveData<DspPlaylist> mutableLiveData;
        BackgroundPlayableGuideLogicCenter backgroundPlayableGuideLogicCenter;
        MutableLiveData<Unit> mutableLiveData2;
        BackgroundPlayableGuideLogicCenter backgroundPlayableGuideLogicCenter2;
        MutableLiveData<BackgroundPlayableGuideLogicCenter.GuideStatus> mutableLiveData3;
        C2189451Afk c2189451AfkLIZJ;
        String stringExtra;
        FrameLayout.LayoutParams layoutParams2;
        String name = OtherCollectActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        Intent intent = getIntent();
        boolean z = false;
        if (intent != null && intent.getIntExtra("mini_luna", 0) == 1) {
            C2191221Aib c2191221Aib = new C2191221Aib(true);
            c2191221Aib.LJ = false;
            this.j = c2191221Aib;
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d23d8);
        View viewFindViewById = findViewById(R.id._0wg_res_0x7f0aaf00);
        MinibarView minibarView = null;
        if (viewFindViewById != null) {
            layoutParams = viewFindViewById.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
            layoutParams2.topMargin = StatusBarUtils.getStatusBarHeight(this);
        }
        this.g = findViewById(R.id.c_x_res_0x7f0a19ab);
        this.h = (TextView) findViewById(R.id.ryc);
        View view = this.g;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 1915));
        }
        TextView textView = this.h;
        if (textView != null) {
            Intent intent2 = getIntent();
            if (intent2 == null || (stringExtra = intent2.getStringExtra("KEY_SINGLE_PLAYER_PAGE_TITLE")) == null) {
                stringExtra = "";
            }
            textView.setText(stringExtra);
        }
        MDPageKey mDPageKey = this.b;
        if (mDPageKey != null) {
            C2189451Afk c2189451AfkLIZJ2 = C2191621AjF.LIZJ(mDPageKey);
            c2189451AfkLIZJ2.LIZLLL = getIntent().getStringExtra("KEY_USER_ID");
            c2189451AfkLIZJ2.LJ = getIntent().getStringExtra("KEY_SEC_USER_ID");
        }
        Intent intent3 = getIntent();
        if (intent3 != null && intent3.getIntExtra("mini_luna", 0) == 1) {
            z = true;
        }
        this.n = z;
        C2189171AfI c2189171AfI = new C21712719rW() { // from class: X.1AfI
        };
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mini_luna", this.n);
        c2189171AfI.LIZJ("OtherCollectActivity#initSetup", jSONObject);
        MinibarView minibarView2 = (MinibarView) findViewById(R.id.thz);
        if (minibarView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(minibarView2, new ACListenerS82S0100000_46(this, 20));
            minibarView2.setPlayButtonClickListener(new ACListenerS43S0100000_6(this, 439));
            minibarView2.setGuideUseClickListener(new ACListenerS82S0100000_46(this, 21));
            minibarView2.setPlayListClickListener(new ACListenerS43S0100000_6(this, 440));
            minibarView2.showPlayList(!this.n);
            minibarView = minibarView2;
        }
        this.i = minibarView;
        this.j.LIZLLL(this.c);
        if (this.n) {
            c2189191AfK = new InterfaceC2189161AfH() { // from class: X.1AfL
                public MDPageKey LIZ;
                public InterfaceC2189231AfO LIZIZ;
                public C2189241AfP LIZJ;
                public Boolean LIZLLL = Boolean.FALSE;

                @Override // X.InterfaceC2189161AfH
                public final void finish() {
                    EventBus.getDefault().unregister(this);
                    C2191521Aj5.LIZIZ = 0L;
                }

                @Subscribe(threadMode = ThreadMode.MAIN)
                public final void onCollectListDataReceive(C2189211AfM event) {
                    ArrayList<C2194521Anv> arrayList;
                    C2189241AfP c2189241AfP;
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (!Intrinsics.areEqual(event.LIZJ, this.LIZ) || (arrayList = event.LIZLLL) == null) {
                        return;
                    }
                    boolean z2 = event.LJ;
                    String str = event.LJFF;
                    if (str == null) {
                        str = "";
                    }
                    if (this.LIZ != null && (c2189241AfP = this.LIZJ) != null) {
                        boolean zBooleanValue = true;
                        DspPlaylist dspPlaylistLIZ = C2188381Ae1.LIZ(c2189241AfP.LIZ, true);
                        if (dspPlaylistLIZ != null) {
                            dspPlaylistLIZ.LJ();
                            dspPlaylistLIZ.LJFF(arrayList);
                            dspPlaylistLIZ.setHasMore(z2);
                            C1233770i6O c1233770i6O = dspPlaylistLIZ.LJI().LIZIZ;
                            c1233770i6O.getClass();
                            c1233770i6O.LIZ = str;
                            dspPlaylistLIZ.setMQueueType(MiniLunaQueueName.DOUYIN_FAVORITE_TRACK_PLAYLIST.getValue());
                            InterfaceC2189231AfO interfaceC2189231AfO = this.LIZIZ;
                            if (interfaceC2189231AfO != null) {
                                Boolean bool = this.LIZLLL;
                                if (bool != null) {
                                    zBooleanValue = bool.booleanValue();
                                }
                                interfaceC2189231AfO.LIZ(dspPlaylistLIZ, zBooleanValue);
                            }
                        }
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:14:0x0027 A[PHI: r1
                  0x0027: PHI (r1v3 java.lang.String) = (r1v0 java.lang.String), (r1v4 java.lang.String) binds: [B:13:0x0025, B:11:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // X.InterfaceC2189161AfH
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(android.content.Intent r6, X.InterfaceC2189231AfO r7) {
                    /*
                        r5 = this;
                        r5.LIZIZ = r7
                        r4 = 0
                        if (r6 == 0) goto L4a
                        java.lang.String r0 = "KEY_PAGE_KEY_INFO"
                        android.os.Parcelable r0 = r6.getParcelableExtra(r0)
                        com.ss.android.ugc.aweme.dsp.MDPageKey r0 = (com.ss.android.ugc.aweme.dsp.MDPageKey) r0
                    Ld:
                        r5.LIZ = r0
                        if (r6 == 0) goto L16
                        java.lang.String r0 = "KEY_SEC_USER_ID"
                        r6.getStringExtra(r0)
                    L16:
                        X.1AfP r3 = new X.1AfP
                        java.lang.String r0 = "KEY_COLLECT_PLAY_LIST_TYPE"
                        java.lang.String r2 = ""
                        if (r6 == 0) goto L24
                        java.lang.String r1 = r6.getStringExtra(r0)
                        if (r1 != 0) goto L27
                    L24:
                        r1 = r2
                        if (r6 == 0) goto L2e
                    L27:
                        java.lang.String r0 = r6.getStringExtra(r0)
                        if (r0 == 0) goto L2e
                        r2 = r0
                    L2e:
                        r3.<init>(r1, r2)
                        r5.LIZJ = r3
                        if (r6 == 0) goto L40
                        java.lang.String r1 = "KEY_AUTO_PLAY"
                        r0 = 0
                        boolean r0 = r6.getBooleanExtra(r1, r0)
                        java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
                    L40:
                        r5.LIZLLL = r4
                        org.greenrobot.eventbus.EventBus r0 = org.greenrobot.eventbus.EventBus.getDefault()
                        r0.register(r5)
                        return
                    L4a:
                        r0 = r4
                        goto Ld
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2189201AfL.LIZ(android.content.Intent, X.1AfO):void");
                }
            };
        } else {
            c2189191AfK = new C2189191AfK();
        }
        this.k = c2189191AfK;
        c2189191AfK.LIZ(getIntent(), new InterfaceC2189231AfO() { // from class: X.1AfE
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC2189231AfO
            public final void LIZ(DspPlaylist playlist, boolean z2) {
                String stringExtra2;
                MobParam mobParam;
                String str;
                MobParam mobParam2;
                Object obj;
                Intrinsics.checkNotNullParameter(playlist, "playlist");
                this.LIZ.j.LIZIZ.LJJIIZI(playlist, z2);
                this.LIZ.j.LIZIZ.LJJI(playlist.LJIIIZ(), true);
                OtherCollectActivity otherCollectActivity = this.LIZ;
                InterfaceC2189141AfF interfaceC2189141AfF = otherCollectActivity.f9589m;
                if (interfaceC2189141AfF == null) {
                    if (otherCollectActivity.n) {
                        obj = ViewModelProviders.of(otherCollectActivity).get((Class<Object>) LunaOtherCollectViewModel.class);
                    } else {
                        obj = ViewModelProviders.of(otherCollectActivity).get((Class<Object>) CollectViewModel.class);
                    }
                    interfaceC2189141AfF = (InterfaceC2189141AfF) obj;
                    otherCollectActivity.f9589m = interfaceC2189141AfF;
                }
                interfaceC2189141AfF.qE0(playlist);
                OtherCollectActivity otherCollectActivity2 = this.LIZ;
                otherCollectActivity2.getClass();
                List<C2194581Ao1> listLIZIZ = playlist.LIZIZ();
                if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
                    Bundle bundle2 = new Bundle();
                    Intent intent4 = otherCollectActivity2.getIntent();
                    String str2 = "";
                    if (intent4 == null || (stringExtra2 = intent4.getStringExtra("KEY_SINGLE_PLAYER_PAGE_TITLE")) == null) {
                        stringExtra2 = "";
                    }
                    C2189431Afi.LJIIIIZZ(bundle2, "KEY_SINGLE_PLAYER_PAGE_TITLE", stringExtra2);
                    PageContext pageContext = otherCollectActivity2.c;
                    MiniLunaPageParams miniLunaPageParams = null;
                    if (pageContext != null) {
                        PageContext.CREATOR.getClass();
                        PageContext pageContextLIZ = C2191591AjC.LIZ(pageContext);
                        PageContext pageContext2 = otherCollectActivity2.c;
                        if (pageContext2 != null && (mobParam2 = pageContext2.c) != null) {
                            mobParam = (MobParam) C418600GMt.LIZ(mobParam2);
                        } else {
                            mobParam = null;
                        }
                        pageContextLIZ.c = mobParam;
                        if (mobParam != null) {
                            PageContext pageContext3 = otherCollectActivity2.c;
                            if (pageContext3 != null && (str = pageContext3.a) != null) {
                                str2 = str;
                            }
                            mobParam.setEnterFrom(str2);
                        }
                        MiniLunaPageParams miniLunaPageParams2 = pageContextLIZ.f;
                        if (miniLunaPageParams2 != null) {
                            miniLunaPageParams = (MiniLunaPageParams) C418600GMt.LIZ(miniLunaPageParams2);
                        }
                        pageContextLIZ.g = miniLunaPageParams;
                        miniLunaPageParams = pageContextLIZ;
                    }
                    C2189431Afi.LJII(bundle2, "EXTRA_KEY_PAGE_CONTEXT", miniLunaPageParams);
                    otherCollectActivity2.c4(bundle2, "auto_popup");
                    C2188291Ads.LIZIZ(otherCollectActivity2, bundle2, otherCollectActivity2.n);
                    return;
                }
                this.LIZ.d4(0);
            }
        });
        C2189551Afu c2189551Afu = (C2189551Afu) ViewModelProviders.of(this).get(C2189551Afu.class);
        MDPageKey mDPageKey2 = this.b;
        boolean z2 = this.n;
        c2189551Afu.getClass();
        C2189081Af9 c2189081Af9 = new C2189081Af9();
        c2189081Af9.LIZ = true;
        MinibarLogicCenter minibarLogicCenter = c2189551Afu.e;
        minibarLogicCenter.getClass();
        minibarLogicCenter.l = c2189081Af9;
        boolean z3 = false;
        C2191251Aie c2191251Aie = new C2191251Aie(mDPageKey2, c2189551Afu.c, AccountProxyService.userService().isLogin(), z3, z3);
        c2189551Afu.e.LIZIZ(c2191251Aie);
        c2189551Afu.f.LIZIZ(c2191251Aie);
        TabInfo tabInfo = c2189551Afu.c;
        if (mDPageKey2 != null && (c2189451AfkLIZJ = C2191621AjF.LIZJ(mDPageKey2)) != null) {
            c2189451AfkLIZJ.LJFF = tabInfo;
        }
        c2189551Afu.d = z2;
        this.l = c2189551Afu;
        MinibarLogicCenter minibarLogicCenter2 = c2189551Afu.e;
        if (minibarLogicCenter2 != null) {
            minibarLogicCenter2.e.observe(this, new AObjectS182S0100000_46(this, 56));
            minibarLogicCenter2.g.observe(this, new AObjectS182S0100000_46(this, 57));
            minibarLogicCenter2.f.observe(this, new AObjectS182S0100000_46(this, 58));
            minibarLogicCenter2.h.observe(this, new AObjectS182S0100000_46(this, 59));
        }
        C2189551Afu c2189551Afu2 = this.l;
        if (c2189551Afu2 != null && (backgroundPlayableGuideLogicCenter2 = c2189551Afu2.f) != null && (mutableLiveData3 = backgroundPlayableGuideLogicCenter2.d) != null) {
            mutableLiveData3.observe(this, new AObjectS182S0100000_46(this, 60));
        }
        C2189551Afu c2189551Afu3 = this.l;
        if (c2189551Afu3 != null && (backgroundPlayableGuideLogicCenter = c2189551Afu3.f) != null && (mutableLiveData2 = backgroundPlayableGuideLogicCenter.e) != null) {
            mutableLiveData2.observe(this, new C1307904xO(new ALambdaS930S0100000_46(this, 235)));
        }
        C2189551Afu c2189551Afu4 = this.l;
        if (c2189551Afu4 != null && (mutableLiveData = c2189551Afu4.g) != null) {
            mutableLiveData.observe(this, new AObjectS182S0100000_46(this, 55));
        }
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "OtherCollectActivity_com_ss_android_ugc_aweme_dsp_collect_OtherCollectActivity__onCreate$___twin___");
        transmitHandler.postDelayed(new Runnable() { // from class: X.1Afs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Fragment fragmentLIZ;
                OtherCollectActivity otherCollectActivity = this.a;
                if (otherCollectActivity.n) {
                    String stringExtra2 = otherCollectActivity.getIntent().getStringExtra("KEY_USER_ID");
                    String stringExtra3 = this.a.getIntent().getStringExtra("KEY_SEC_USER_ID");
                    TabInfo tabInfo2 = TabInfo.DSP_OTHER_COLLECTION;
                    DspScene scene = DspScene.FULL_SONG;
                    PageContext pageContext = this.a.c;
                    Intrinsics.checkNotNullParameter(tabInfo2, "tabInfo");
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    fragmentLIZ = new MDLunaOtherCollectFragment();
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("KEY_USER_ID", stringExtra2);
                    bundle2.putString("KEY_SEC_USER_ID", stringExtra3);
                    bundle2.putSerializable("tab_info", tabInfo2);
                    bundle2.putInt("EXTRA_KEY_SCENE", scene.getServerValue());
                    bundle2.putParcelable("EXTRA_KEY_PAGE_CONTEXT", pageContext);
                    bundle2.putBoolean("need_privilege_guide", true);
                    bundle2.putBundle("KEY_ENTER_SCENE_EXTRA_INFO", null);
                    fragmentLIZ.setArguments(bundle2);
                } else {
                    fragmentLIZ = C2189541Aft.LIZ(TabInfo.DSP_OTHER_COLLECTION, DspScene.FULL_SONG, otherCollectActivity.c, true, null);
                }
                FragmentTransaction fragmentTransactionBeginTransaction = this.a.getSupportFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.replace(R.id.qbb, fragmentLIZ);
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            }
        }, 100L);
    }

    public final void c4(Bundle bundle, String str) {
        StayDspPlayerEvent stayDspPlayerEvent = new StayDspPlayerEvent();
        stayDspPlayerEvent.setEnterFrom("others_music");
        stayDspPlayerEvent.setOpenMethod(str);
        C2189431Afi.LJI(bundle, stayDspPlayerEvent);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), OtherCollectActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
