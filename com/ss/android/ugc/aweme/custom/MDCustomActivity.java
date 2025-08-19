package com.ss.android.ugc.aweme.custom;

import X.AbstractC2194381Anh;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C12Y4;
import X.C150C;
import X.C19908312oA;
import X.C2189291AfU;
import X.C2191221Aib;
import X.C2191621AjF;
import X.C2191981Ajp;
import X.C2191991Ajq;
import X.C2192001Ajr;
import X.C2192041Ajv;
import X.C2193201Aln;
import X.C2194401Anj;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.InterfaceC2192051Ajw;
import X.InterfaceC2192081Ajz;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.custom.MDCustomActivity;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment;
import com.ss.android.ugc.aweme.dsp.common.ui.TitleBarView;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.luna.LunaDownloadButton;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playpage.event.StayDspPlayerEvent;
import com.ss.android.ugc.aweme.dsp.playpage.singlepage.CommonSinglePlayerActivity;
import com.ss.android.ugc.aweme.dsp.settings.TeenagerFixSettings;
import com.ss.android.ugc.aweme.external.DiversionEntranceParam;
import com.ss.android.ugc.aweme.external.DspParam;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.external.PageParam;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.luckytimer.MusicLuckyTimerServiceWrapperImpl;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class MDCustomActivity extends CommonSinglePlayerActivity implements InterfaceC2192081Ajz {
    public static final /* synthetic */ int x = 0;
    public StayDspPlayerEvent j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public String f9286m;
    public final MusicLuckyTimerServiceWrapperImpl n;
    public String o;
    public final C2191981Ajp p;
    public final C2192001Ajr q;
    public boolean r;
    public final AtomicBoolean s;

    /* renamed from: t, reason: collision with root package name */
    public final C2191221Aib f9287t;
    public final C2194401Anj u;
    public boolean v;
    public Long w;

    @Override // X.AbstractActivityC2192071Ajy
    public final boolean a4() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.singlepage.CommonSinglePlayerActivity
    public final AbstractC2194381Anh d4() {
        return this.u;
    }

    @Override // X.InterfaceC2192081Ajz
    public final C2191221Aib getPlayerManager() {
        return this.f9287t;
    }

    @Override // X.AbstractActivityC2192071Ajy, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (this.v && Z3()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // X.InterfaceC2192081Ajz
    public final MDPageKey T1() {
        Parcelable parcelableExtra = getIntent().getParcelableExtra("KEY_PAGE_KEY_INFO");
        if (parcelableExtra instanceof MDPageKey) {
            return (MDPageKey) parcelableExtra;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1Ajp] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1Ajr] */
    public MDCustomActivity() {
        Lazy<MusicLuckyTimerServiceWrapperImpl> lazy = MusicLuckyTimerServiceWrapperImpl.LIZIZ;
        this.n = C12Y4.LIZ();
        this.p = new C150C() { // from class: X.1Ajp
            @Override // X.C150C
            public final void LIZIZ(String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            }

            @Override // X.C150C
            public final void LIZ() {
                final DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.LIZ.getWindow()), R.id.tv_button);
                if (duxTextView != null) {
                    String str = this.LIZ.f9286m;
                    if (str == null) {
                        str = "";
                    }
                    if (C12YL.LIZ(str)) {
                        final MDCustomActivity mDCustomActivity = this.LIZ;
                        TimonTransmit.android_app_Activity_runOnUiThread(mDCustomActivity, new Runnable() { // from class: X.0WWt
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                final DuxTextView duxTextView2;
                                final DuxTextView duxTextView3;
                                ViewGroup viewGroup;
                                final MDCustomActivity mDCustomActivity2 = mDCustomActivity;
                                final DuxTextView duxTextView4 = duxTextView;
                                final LinearLayout linearLayout = (LinearLayout) mDCustomActivity2.findViewById(R.id._1tx_res_0x7f0ab4e4);
                                if (linearLayout != null && (duxTextView2 = (DuxTextView) mDCustomActivity2.findViewById(R.id._1t5_res_0x7f0ab4ec)) != null && (duxTextView3 = (DuxTextView) mDCustomActivity2.findViewById(R.id._1tw_res_0x7f0ab4e3)) != null && (viewGroup = (ViewGroup) mDCustomActivity2.findViewById(R.id.dol)) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, duxTextView4);
                                    linearLayout.setVisibility(0);
                                    duxTextView2.setVisibility(0);
                                    duxTextView3.setVisibility(8);
                                    duxTextView2.setText(duxTextView4.getText());
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(duxTextView2.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0WWv
                                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                                        public final void onGlobalLayout() {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(duxTextView2.getViewTreeObserver(), this);
                                            float height = duxTextView2.getHeight();
                                            int height2 = (linearLayout.getHeight() - duxTextView4.getHeight()) / 2;
                                            LinearLayout linearLayout2 = linearLayout;
                                            linearLayout2.setPadding(linearLayout2.getPaddingLeft(), height2, linearLayout.getPaddingRight(), height2);
                                            MDCustomActivity mDCustomActivity3 = mDCustomActivity2;
                                            final DuxTextView duxTextView5 = duxTextView2;
                                            final DuxTextView duxTextView6 = duxTextView3;
                                            TextView textView = duxTextView4;
                                            final LunaDownloadButton lunaDownloadButton = (LunaDownloadButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(mDCustomActivity3.getWindow()), R.id.pl2);
                                            if (lunaDownloadButton != null) {
                                                final SpannableString spannableStringLIZIZ = C12YL.LIZIZ(UGFileUtilsKt.getContext());
                                                PathInterpolator pathInterpolator = new PathInterpolator(0.25f, 0.0f, 0.25f, 1.0f);
                                                float f = -height;
                                                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(duxTextView5, "translationY", 0.0f, f);
                                                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(duxTextView6, "translationY", 0.0f, f / 2);
                                                AnimatorSet animatorSet = new AnimatorSet();
                                                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                                                animatorSet.setDuration(500L);
                                                animatorSet.setInterpolator(pathInterpolator);
                                                TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.12Xy
                                                    public DelegateAnimatorListener _d_p;

                                                    @Override // android.animation.Animator.AnimatorListener
                                                    public final void onAnimationRepeat(Animator animation) {
                                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                                    }

                                                    @Override // android.animation.Animator.AnimatorListener
                                                    public final void onAnimationCancel(Animator animation) {
                                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                                        C12YL.LIZ = false;
                                                    }

                                                    @Override // android.animation.Animator.AnimatorListener
                                                    public final void onAnimationEnd(Animator animation) {
                                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                                        duxTextView5.setVisibility(4);
                                                        duxTextView6.setVisibility(0);
                                                        C12YL.LIZ = false;
                                                    }

                                                    @Override // android.animation.Animator.AnimatorListener
                                                    public final void onAnimationStart(Animator animation) {
                                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                                        C12YL.LIZ = true;
                                                        C12YL.LIZIZ = true;
                                                        duxTextView6.setText(spannableStringLIZIZ);
                                                        duxTextView5.setVisibility(0);
                                                        duxTextView6.setVisibility(0);
                                                        MusicLoggerUtil.LJJIJL(lunaDownloadButton.getLogParams());
                                                    }
                                                });
                                                if (!Intrinsics.areEqual(spannableStringLIZIZ.toString(), textView.getText().toString())) {
                                                    animatorSet.start();
                                                }
                                            }
                                        }
                                    });
                                }
                            }
                        });
                    }
                    MusicLuckyTimerServiceWrapperImpl musicLuckyTimerServiceWrapperImpl = this.LIZ.n;
                    musicLuckyTimerServiceWrapperImpl.getClass();
                    musicLuckyTimerServiceWrapperImpl.LIZ().LIZIZ(this);
                }
            }
        };
        this.q = new ActivityStack.OnAppBackGroundListener() { // from class: X.1Ajr
            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
                MDCustomActivity mDCustomActivity = this.a;
                if (mDCustomActivity.l && mDCustomActivity.u.LJIJJLI()) {
                    this.a.n.getClass();
                    LuckyDogSDK.stopTaskTimer("excitation_pendant");
                }
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
                MDCustomActivity mDCustomActivity = this.a;
                if (mDCustomActivity.l && mDCustomActivity.u.LJIJJLI()) {
                    this.a.n.getClass();
                    LuckyDogSDK.startTaskTimer("excitation_pendant");
                }
            }
        };
        this.r = true;
        this.s = new AtomicBoolean(false);
        C2191221Aib c2191221Aib = new C2191221Aib(false);
        this.f9287t = c2191221Aib;
        C2194401Anj c2194401Anj = new C2194401Anj();
        c2191221Aib.LIZJ = c2194401Anj;
        this.u = c2194401Anj;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.singlepage.CommonSinglePlayerActivity
    public final void l4() {
        Serializable serializableExtra;
        String pageTitle;
        DspParam dspParam;
        PageParam pageParam;
        TitleBarView titleBarView = this.h;
        StayDspPlayerEvent stayDspPlayerEvent = null;
        if (titleBarView != null) {
            Intent intent = getIntent();
            if (intent != null && (dspParam = (DspParam) intent.getParcelableExtra("EXTRA_KEY_DSP_PARAM")) != null && (pageParam = dspParam.getPageParam()) != null) {
                pageTitle = pageParam.getPageTitle();
            } else {
                pageTitle = null;
            }
            titleBarView.setTitle(pageTitle);
        }
        Intent intent2 = getIntent();
        if (intent2 != null) {
            serializableExtra = intent2.getSerializableExtra("stay_dsp_player");
        } else {
            serializableExtra = null;
        }
        if (serializableExtra instanceof StayDspPlayerEvent) {
            stayDspPlayerEvent = (StayDspPlayerEvent) serializableExtra;
        }
        this.j = stayDspPlayerEvent;
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (this.l && this.u.LJIJJLI()) {
            this.n.getClass();
            LuckyDogSDK.startTaskTimer("excitation_pendant");
        }
    }

    @Override // X.AbstractActivityC2192071Ajy
    public final PageContext X3() {
        String pageName;
        PageParam pageParam;
        MobParam mobParam;
        MobParam mobParam2;
        DiversionEntranceParam diversionEntranceParam = null;
        if (this.b == null) {
            return null;
        }
        DspParam dspParam = this.d;
        if (dspParam == null || (mobParam2 = dspParam.getMobParam()) == null || (pageName = mobParam2.getPageName()) == null) {
            pageName = "";
        }
        MDPageKey mDPageKey = this.b;
        Intrinsics.checkNotNull(mDPageKey);
        PageContext pageContext = new PageContext(mDPageKey, pageName);
        DspParam dspParam2 = this.d;
        if (dspParam2 != null && (mobParam = dspParam2.getMobParam()) != null) {
            pageContext.a = mobParam.getPageName();
            pageContext.c = mobParam;
        }
        DspParam dspParam3 = this.d;
        if (dspParam3 != null && (pageParam = dspParam3.getPageParam()) != null) {
            pageContext.d = pageParam;
        }
        DspParam dspParam4 = this.d;
        if (dspParam4 != null) {
            diversionEntranceParam = dspParam4.getDiversionEntranceParam();
        }
        pageContext.e = diversionEntranceParam;
        return pageContext;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.singlepage.CommonSinglePlayerActivity
    public final MDBaseFragment k4() {
        if (this.v) {
            if (this.l) {
                DspParam dspParam = this.d;
                PageContext pageContext = this.c;
                MiniLunaSceneName.Companion.getClass();
                return C2191991Ajq.LIZ(dspParam, pageContext, MiniLunaSceneName.EXCITATION, 8);
            }
            return C2191991Ajq.LIZ(this.d, this.c, null, 12);
        }
        DspParam dspParam2 = this.d;
        PageContext pageContext2 = this.c;
        MDCustomFragment mDCustomFragment = new MDCustomFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("EXTRA_KEY_DSP_PARAM", dspParam2);
        bundle.putParcelable("EXTRA_KEY_PAGE_CONTEXT", pageContext2);
        mDCustomFragment.setArguments(bundle);
        return mDCustomFragment;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.singlepage.CommonSinglePlayerActivity, X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (this.l) {
            this.n.getClass();
            LuckyDogSDK.stopTaskTimer("excitation_pendant");
        }
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cus2.MDCustomActivity", "com_ss_android_ugc_aweme_custom_MDCustomActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.cus2.MDCustomActivity", "com_ss_android_ugc_aweme_custom_MDCustomActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.singlepage.CommonSinglePlayerActivity, X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        PageParam pageParam;
        PageParam pageParam2;
        DspPlaylist dspPlaylistLJIILIIL;
        String disableDeleteBtnQueueName;
        PageParam pageParam3;
        Object second;
        Pair pair = new Pair(this.w, C2192041Ajv.LIZIZ.LIZ());
        Object first = pair.getFirst();
        if (first != null && (second = pair.getSecond()) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - ((Number) first).longValue();
            MiniLunaCommonParams miniLunaCommonParamsLIZ = C2189291AfU.LIZ(this.c, DspType.MINI);
            MiniLunaSceneName.Companion.getClass();
            miniLunaCommonParamsLIZ.LIZIZ = MiniLunaSceneName.SINGLE_PLAY_PAGE;
            MiniLunaLoggerUtil.LJIIZILJ(jCurrentTimeMillis, (C19908312oA) second, miniLunaCommonParamsLIZ);
        }
        DspParam dspParam = this.d;
        boolean stopWhenExit = false;
        if (dspParam != null && (pageParam2 = dspParam.getPageParam()) != null && pageParam2.getRemoveNoOriginDataSet() && (dspPlaylistLJIILIIL = this.u.LJIILIIL()) != null) {
            if (dspPlaylistLJIILIIL.getCurrentIndex() != 0) {
                this.u.stop(null);
                DspPlaylist dspPlaylistLJIILIIL2 = this.u.LJIILIIL();
                if (dspPlaylistLJIILIIL2 != null) {
                    dspPlaylistLJIILIIL2.LIZ(-1);
                }
            }
            CopyOnWriteArrayList<C2194581Ao1> copyOnWriteArrayListLJII = dspPlaylistLJIILIIL.LJII();
            ArrayList arrayList = new ArrayList();
            Iterator<C2194581Ao1> it = copyOnWriteArrayListLJII.iterator();
            while (it.hasNext()) {
                C2194581Ao1 next = it.next();
                if (next instanceof C2194521Anv) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C2194521Anv dataSource = (C2194521Anv) it2.next();
                String strLIZLLL = C2193201Aln.LIZLLL(dataSource);
                DspParam dspParam2 = this.d;
                if (dspParam2 != null && (pageParam3 = dspParam2.getPageParam()) != null) {
                    disableDeleteBtnQueueName = pageParam3.getDisableDeleteBtnQueueName();
                } else {
                    disableDeleteBtnQueueName = null;
                }
                if (!Intrinsics.areEqual(strLIZLLL, disableDeleteBtnQueueName)) {
                    Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                    dspPlaylistLJIILIIL.LJII().remove(dataSource);
                    dspPlaylistLJIILIIL.LIZJ.remove(dataSource);
                }
            }
        }
        C2194401Anj c2194401Anj = this.u;
        DspParam dspParam3 = this.d;
        if (dspParam3 != null && (pageParam = dspParam3.getPageParam()) != null) {
            stopWhenExit = pageParam.getStopWhenExit();
        }
        c2194401Anj.LJJIJIL(stopWhenExit, this.r);
        MDPageKey mDPageKey = this.b;
        if (mDPageKey != null) {
            C2191621AjF.LJ(mDPageKey);
        }
        this.s.set(true);
        super.finish();
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.singlepage.CommonSinglePlayerActivity, X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        boolean stopWhenExit;
        PageParam pageParam;
        FrameLayout frameLayout = null;
        C2192041Ajv.LIZIZ.LIZ = null;
        if (this.k) {
            C2194401Anj c2194401Anj = this.u;
            c2194401Anj.getClass();
            ServiceCenter serviceCenter = ServiceCenter.LIZ;
            String str = c2194401Anj.a;
            serviceCenter.getClass();
            ServiceCenter.LJFF(InterfaceC2192051Ajw.class, str);
        }
        if (((Boolean) TeenagerFixSettings.LIZ.getValue()).booleanValue() && !this.s.get()) {
            C2194401Anj c2194401Anj2 = this.u;
            DspParam dspParam = this.d;
            if (dspParam != null && (pageParam = dspParam.getPageParam()) != null) {
                stopWhenExit = pageParam.getStopWhenExit();
            } else {
                stopWhenExit = false;
            }
            c2194401Anj2.LJJIJIL(stopWhenExit, this.r);
            MDPageKey mDPageKey = this.b;
            if (mDPageKey != null) {
                C2191621AjF.LJ(mDPageKey);
            }
        }
        ActivityStack.removeAppBackGroundListener(this.q);
        if (this.l) {
            this.n.getClass();
            LuckyDogSDK.stopTaskTimer("excitation_pendant");
            MusicLuckyTimerServiceWrapperImpl musicLuckyTimerServiceWrapperImpl = this.n;
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
            if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof FrameLayout) {
                frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
            }
            musicLuckyTimerServiceWrapperImpl.getClass();
            LuckyDogSDK.hideTimerTaskPendant("excitation_pendant", frameLayout);
            this.n.LIZ().LJFF();
        }
        super.onDestroy();
        StayDspPlayerEvent stayDspPlayerEvent = this.j;
        if (stayDspPlayerEvent != null) {
            stayDspPlayerEvent.setPageDuration(SystemClock.elapsedRealtime() - this.a);
        }
        MusicLoggerUtil.LJJLIIIJLJLI(this.j);
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x0207  */
    @Override // com.ss.android.ugc.aweme.dsp.playpage.singlepage.CommonSinglePlayerActivity, X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r11) {
        /*
            Method dump skipped, instructions count: 670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.custom.MDCustomActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MDCustomActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
