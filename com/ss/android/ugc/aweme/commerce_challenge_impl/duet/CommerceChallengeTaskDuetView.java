package com.ss.android.ugc.aweme.commerce_challenge_impl.duet;

import X.C0XNL;
import X.C1103304Dc;
import X.C1257830ijC;
import X.C1323230kQg;
import X.C1323260kQj;
import X.C1323270kQk;
import X.C1323330kQq;
import X.C13ZT;
import X.InterfaceC1103204Db;
import X.InterfaceC1323240kQh;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS65S0100000_28;
import Y.ATListenerS612S0100000_1;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.AnimatedImageView;
import com.ss.android.ugc.aweme.commerce_challenge_impl.duet.ChallengeTaskDuetSelectEvent;
import com.ss.android.ugc.aweme.commerce_challenge_impl.duet.CommerceChallengeTaskDuetView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.DuetModel;
import com.ss.android.ugc.aweme.discover.model.NationalTask;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.playerkit.PlayerKitUtils;
import com.ss.android.ugc.playerkit.model.Config;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import defpackage.v2;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class CommerceChallengeTaskDuetView extends FrameLayout {
    public Map<Integer, View> a;
    public boolean b;
    public DuetModel c;
    public String d;
    public String e;
    public Challenge f;
    public NationalTask g;
    public JSONObject h;
    public C1323260kQj i;
    public int j;
    public FragmentActivity k;
    public C1323230kQg l;

    /* renamed from: m, reason: collision with root package name */
    public ChallengeTaskDuetListViewPager f9123m;
    public int n;
    public int o;
    public int p;
    public ChallengeTaskDuetSelectEvent.Producer q;

    public final boolean getCanShoot() {
        return this.b;
    }

    public final Challenge getChallenge() {
        return this.f;
    }

    public final C1323230kQg getChallengeTaskDuetViewPagerAdapter() {
        return this.l;
    }

    public final DuetModel getDuetModel() {
        return this.c;
    }

    public final String getEnterFrom() {
        return this.d;
    }

    public final FragmentActivity getMActivity() {
        return this.k;
    }

    public final NationalTask getNationalTask() {
        return this.g;
    }

    public final String getShootWay() {
        return this.e;
    }

    public final JSONObject getStarAtlasConfig() {
        return this.h;
    }

    public final C1323260kQj getTransformer() {
        return this.i;
    }

    public final int getDataCount() {
        C1323230kQg c1323230kQg = this.l;
        if (c1323230kQg != null) {
            return c1323230kQg.getCount();
        }
        return 0;
    }

    private final int getItemWidth() {
        C1323330kQq c1323330kQqLJJ;
        if (this.j <= 0) {
            C1323230kQg c1323230kQg = this.l;
            int measuredWidth = 0;
            if (c1323230kQg != null && (c1323330kQqLJJ = c1323230kQg.getItem(0)) != null) {
                View view = c1323330kQqLJJ.c;
                if (view != null) {
                    measuredWidth = view.getMeasuredWidth();
                }
                this.j = measuredWidth;
            }
        }
        return this.j;
    }

    public final void LJFF() throws NumberFormatException {
        C13ZT c13zt;
        C13ZT c13zt2;
        Video video;
        C1323330kQq c1323330kQqLIZIZ = LIZIZ(this.o);
        if (c1323330kQqLIZIZ != null && (c13zt = c1323330kQqLIZIZ.h) != null && !c13zt.LIZIZ() && (c13zt2 = c1323330kQqLIZIZ.h) != null) {
            Aweme aweme = c1323330kQqLIZIZ.g;
            if (aweme != null) {
                video = aweme.getVideo();
            } else {
                video = null;
            }
            c13zt2.LJI("challenge_task_duet", video);
        }
    }

    public final void LIZLLL() {
        if (this.b) {
            LIZ(R.id.x7k).setVisibility(0);
            LIZ(R.id.gnc).setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.yx__res_0x7f0aa298), new ACListenerS65S0100000_28(this, 13));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.yx8), new ACListenerS40S0100000_2(this, 1652));
            return;
        }
        LIZ(R.id.x7k).setVisibility(8);
        LIZ(R.id.gnc).setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.gnc), new ACListenerS40S0100000_2(this, 1653));
    }

    public final void LIZJ() {
        Aweme aweme;
        C1323330kQq c1323330kQqLIZIZ = LIZIZ(this.o);
        if (c1323330kQqLIZIZ != null && (aweme = c1323330kQqLIZIZ.g) != null) {
            String stickerId = null;
            if (TextUtils.equals(this.e, "challenge")) {
                C1257830ijC c1257830ijC = C1257830ijC.LIZ;
                c1257830ijC.LIZ().addChallenge(this.f);
                Challenge challenge = this.f;
                if (challenge != null && challenge.getCommerceChallengeTask() != null) {
                    c1257830ijC.LIZ().LJIIL(this.f);
                }
            } else if (TextUtils.equals(this.e, "task_platform")) {
                C1257830ijC c1257830ijC2 = C1257830ijC.LIZ;
                c1257830ijC2.LIZ().LJI(this.g);
                c1257830ijC2.LIZ().LJIIIIZZ(this.g);
            } else if (TextUtils.equals(this.e, "star_atlas")) {
                C1257830ijC.LIZ.LIZ().LJIIJJI(this.g);
            }
            if (this.k != null) {
                InterfaceC1323240kQh interfaceC1323240kQhLIZ = C1257830ijC.LIZ.LIZ();
                FragmentActivity fragmentActivity = this.k;
                Intrinsics.checkNotNull(fragmentActivity, "null cannot be cast to non-null type android.app.Activity");
                String str = this.d;
                String str2 = this.e;
                DuetModel duetModel = this.c;
                if (duetModel != null) {
                    stickerId = duetModel.getStickerId();
                }
                interfaceC1323240kQhLIZ.LJII(aweme, fragmentActivity, str, str2, stickerId, this.f, this.h);
            }
            LJ(false);
        }
    }

    public final void setCanShoot(boolean z) {
        this.b = z;
    }

    public final void setChallenge(Challenge challenge) {
        this.f = challenge;
    }

    public final void setChallengeTaskDuetViewPagerAdapter(C1323230kQg c1323230kQg) {
        this.l = c1323230kQg;
    }

    public final void setDuetModel(DuetModel duetModel) {
        this.c = duetModel;
    }

    public final void setMActivity(FragmentActivity fragmentActivity) {
        this.k = fragmentActivity;
    }

    public final void setNationalTask(NationalTask nationalTask) {
        this.g = nationalTask;
    }

    public final void setStarAtlasConfig(JSONObject jSONObject) {
        this.h = jSONObject;
    }

    public final void setTransformer(C1323260kQj c1323260kQj) {
        this.i = c1323260kQj;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.d = str;
    }

    public final void setShootWay(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.e = str;
    }

    public final C1323330kQq LIZIZ(int i) {
        int count;
        C1323230kQg c1323230kQg;
        C1323230kQg c1323230kQg2 = this.l;
        if (c1323230kQg2 != null) {
            count = c1323230kQg2.getCount();
        } else {
            count = 0;
        }
        if (count <= 0 || i < 0 || i >= count || (c1323230kQg = this.l) == null) {
            return null;
        }
        return c1323230kQg.getItem(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getPointerCount() >= 2) {
            return true;
        }
        return super.dispatchTouchEvent(event);
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.due.CommerceChallengeTaskDuetView", "com_ss_android_ugc_aweme_commerce_challenge_impl_duet_CommerceChallengeTaskDuetView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJ(boolean z) {
        String str;
        String cid;
        String taskId;
        String taskId2;
        String cid2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (z) {
            str = "dm_go_origin";
        } else {
            str = "dm_go_duet";
        }
        DuetModel duetModel = this.c;
        String enterFrom = null;
        if (duetModel != null) {
            cid = duetModel.getCid();
        } else {
            cid = null;
        }
        if (!TextUtils.isEmpty(cid)) {
            DuetModel duetModel2 = this.c;
            if (duetModel2 != null) {
                cid2 = duetModel2.getCid();
            } else {
                cid2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("tag_id", cid2);
        }
        DuetModel duetModel3 = this.c;
        if (duetModel3 != null) {
            taskId = duetModel3.getTaskId();
        } else {
            taskId = null;
        }
        if (!TextUtils.isEmpty(taskId)) {
            DuetModel duetModel4 = this.c;
            if (duetModel4 != null) {
                taskId2 = duetModel4.getTaskId();
            } else {
                taskId2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("task_id", taskId2);
        }
        DuetModel duetModel5 = this.c;
        if (duetModel5 != null) {
            enterFrom = duetModel5.getEnterFrom();
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce_challenge_impl.duet.CommerceChallengeTaskDuetView", "com.ss.android.ugc.aweme.commerce_challenge_impl.duet.CommerceChallengeTaskDuetView", "mob", "(Z)V", "0");
    }

    @Subscribe
    public final void handleSelectEvent(ChallengeTaskDuetSelectEvent event) throws Resources.NotFoundException {
        ChallengeTaskDuetListViewPager challengeTaskDuetListViewPager;
        C1323330kQq c1323330kQqLJJ;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == ChallengeTaskDuetSelectEvent.SelectState.START) {
            this.q = event.LIZIZ;
        } else {
            ChallengeTaskDuetSelectEvent.Producer producer = this.q;
            if (producer != null && event.LIZIZ != producer) {
                return;
            }
        }
        if (C1103304Dc.LIZ[event.LIZIZ.ordinal()] == 1 && event.LIZ == ChallengeTaskDuetSelectEvent.SelectState.SCROLL) {
            float f = event.LIZLLL;
            ChallengeTaskDuetListViewPager challengeTaskDuetListViewPager2 = this.f9123m;
            if (challengeTaskDuetListViewPager2 != null) {
                challengeTaskDuetListViewPager2.scrollTo((int) ((event.LIZJ + f) * (getItemWidth() + this.p)), 0);
            }
            ChallengeTaskDuetListViewPager challengeTaskDuetListViewPager3 = this.f9123m;
            if ((challengeTaskDuetListViewPager3 == null || event.LIZJ != challengeTaskDuetListViewPager3.getCurrentItem()) && f < 0.01d && (challengeTaskDuetListViewPager = this.f9123m) != null) {
                challengeTaskDuetListViewPager.setCurrentItem(event.LIZJ);
            }
            C1323230kQg c1323230kQg = this.l;
            if (c1323230kQg != null && (c1323330kQqLJJ = c1323230kQg.getItem(event.LIZJ)) != null) {
                View view = c1323330kQqLJJ.getView();
                C1323260kQj c1323260kQj = this.i;
                if (c1323260kQj != null) {
                    Intrinsics.checkNotNull(view);
                    c1323260kQj.transformPage(view, f);
                }
                int i = event.LIZJ + 1;
                C1323230kQg c1323230kQg2 = this.l;
                Intrinsics.checkNotNull(c1323230kQg2);
                if (i < c1323230kQg2.getCount()) {
                    C1323230kQg c1323230kQg3 = this.l;
                    Intrinsics.checkNotNull(c1323230kQg3);
                    View view2 = c1323230kQg3.getItem(i).getView();
                    C1323260kQj c1323260kQj2 = this.i;
                    if (c1323260kQj2 != null) {
                        Intrinsics.checkNotNull(view2);
                        c1323260kQj2.transformPage(view2, 1.0f - f);
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommerceChallengeTaskDuetView(Context context, AttributeSet attributeSet) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        C1323230kQg c1323230kQg;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.b = true;
        this.d = "";
        this.e = "";
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                break;
            } else if (context instanceof FragmentActivity) {
                this.k = (FragmentActivity) context;
                break;
            }
        }
        setClipChildren(false);
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        LayoutInflater.from(baseContext).inflate(R.layout.__res_0x7f0d0721, this);
        LIZLLL();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.dww), new ACListenerS16S0200000_2(this, baseContext, 1330));
        LIZ(R.id.gnd).setVisibility(0);
        this.p = (int) UIUtils.dip2Px(this.k, 0.0f);
        ChallengeTaskDuetListViewPager challengeTaskDuetListViewPager = (ChallengeTaskDuetListViewPager) LIZ(R.id.gnd);
        this.f9123m = challengeTaskDuetListViewPager;
        if (challengeTaskDuetListViewPager != null) {
            challengeTaskDuetListViewPager.setOffscreenPageLimit(3);
            Context context2 = challengeTaskDuetListViewPager.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C1323270kQk c1323270kQk = new C1323270kQk(context2);
            try {
                Field declaredField = ViewPager.class.getDeclaredField("mScroller");
                declaredField.setAccessible(true);
                declaredField.set(challengeTaskDuetListViewPager, c1323270kQk);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.due.vie50", "invpag1scr1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            c1323270kQk.LIZ = LivePhotoEditExperiments.DEFAULT;
            this.i = new C1323260kQj();
            ChallengeTaskDuetListViewPager challengeTaskDuetListViewPager2 = this.f9123m;
            if (challengeTaskDuetListViewPager2 != null) {
                challengeTaskDuetListViewPager2.setPageMargin((int) UIUtils.dip2Px(getContext(), 0.0f));
            }
            ChallengeTaskDuetListViewPager challengeTaskDuetListViewPager3 = this.f9123m;
            if (challengeTaskDuetListViewPager3 != null) {
                challengeTaskDuetListViewPager3.setPageTransformer(true, this.i);
            }
            ChallengeTaskDuetListViewPager challengeTaskDuetListViewPager4 = this.f9123m;
            if (challengeTaskDuetListViewPager4 != null) {
                challengeTaskDuetListViewPager4.setBounceScrollListener(new InterfaceC1103204Db() { // from class: X.0kQl
                });
            }
            FragmentActivity fragmentActivity = this.k;
            if (fragmentActivity == null) {
                c1323230kQg = null;
            } else {
                Intrinsics.checkNotNull(fragmentActivity);
                FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                c1323230kQg = new C1323230kQg(supportFragmentManager);
            }
            this.l = c1323230kQg;
            ChallengeTaskDuetListViewPager challengeTaskDuetListViewPager5 = this.f9123m;
            if (challengeTaskDuetListViewPager5 != null) {
                challengeTaskDuetListViewPager5.setAdapter(c1323230kQg);
            }
            ChallengeTaskDuetListViewPager challengeTaskDuetListViewPager6 = this.f9123m;
            if (challengeTaskDuetListViewPager6 != null) {
                challengeTaskDuetListViewPager6.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0kQp
                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrollStateChanged(int i) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageSelected(int i) throws NumberFormatException {
                        C13ZT c13zt;
                        C1323230kQg challengeTaskDuetViewPagerAdapter = this.a.getChallengeTaskDuetViewPagerAdapter();
                        Integer numValueOf = null;
                        if (challengeTaskDuetViewPagerAdapter != null && !C619602Nb.LIZ(challengeTaskDuetViewPagerAdapter.b) && i >= 0 && i < challengeTaskDuetViewPagerAdapter.b.size() && challengeTaskDuetViewPagerAdapter.b.get(i) != null) {
                            CommerceChallengeTaskDuetView commerceChallengeTaskDuetView = this.a;
                            int i2 = commerceChallengeTaskDuetView.n;
                            if (i2 != i) {
                                StringBuilder sb = StringBuilderCache.get();
                                int i3 = i + 1;
                                sb.append(i3);
                                sb.append('/');
                                C1323230kQg c1323230kQg2 = commerceChallengeTaskDuetView.l;
                                if (c1323230kQg2 != null) {
                                    numValueOf = Integer.valueOf(c1323230kQg2.getCount());
                                }
                                sb.append(numValueOf);
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringBuilderCache.release(sb));
                                int length = String.valueOf(i3).length();
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(commerceChallengeTaskDuetView.getContext().getResources(), R.color.ConstTextInverse)), 0, length, 17);
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(commerceChallengeTaskDuetView.getContext().getResources(), R.color.__res_0x7f0609c3)), length, spannableStringBuilder.length(), 17);
                                ((TextView) commerceChallengeTaskDuetView.LIZ(R.id.e9e)).setText(spannableStringBuilder);
                                C1323330kQq c1323330kQqLIZIZ = commerceChallengeTaskDuetView.LIZIZ(i2);
                                if (c1323330kQqLIZIZ != null && c1323330kQqLIZIZ.g != null && (c13zt = c1323330kQqLIZIZ.h) != null) {
                                    if (PlayerLog.LIZ) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("stop() called ");
                                        sb2.append(c13zt.a);
                                        PlayerLog.LIZIZ("VideoViewComponent", StringBuilderCache.release(sb2));
                                    }
                                    ISimplifyPlayer iSimplifyPlayer = c13zt.a;
                                    if (iSimplifyPlayer != null) {
                                        if (C1323360kQt.LIZ && PlayerKitUtils.LIZ(iSimplifyPlayer.getPlayerType()) && Config.getInstance().isEnableBytevc1BlackList()) {
                                            C1323360kQt.LIZ = c13zt.a.LJIILLIIL();
                                        }
                                        c13zt.a.stop();
                                    }
                                    VideoSurfaceHolderImpl videoSurfaceHolderImpl = c13zt.b;
                                    if (videoSurfaceHolderImpl != null) {
                                        videoSurfaceHolderImpl.LIZLLL();
                                    }
                                    c1323330kQqLIZIZ.k = false;
                                    AnimatedImageView animatedImageView = c1323330kQqLIZIZ.d;
                                    if (animatedImageView != null) {
                                        animatedImageView.setVisibility(0);
                                    }
                                }
                                C1323330kQq c1323330kQqLIZIZ2 = commerceChallengeTaskDuetView.LIZIZ(i);
                                if (c1323330kQqLIZIZ2 != null && c1323330kQqLIZIZ2.g != null) {
                                    c1323330kQqLIZIZ2.playVideo();
                                }
                            }
                            this.a.n = i;
                        }
                        this.a.o = i;
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrolled(int i, float f, int i2) {
                        EventBusWrapper.post(new ChallengeTaskDuetSelectEvent(ChallengeTaskDuetSelectEvent.SelectState.SCROLL, ChallengeTaskDuetSelectEvent.Producer.MAIN_DUET, i, f));
                    }
                });
            }
            ChallengeTaskDuetListViewPager challengeTaskDuetListViewPager7 = this.f9123m;
            if (challengeTaskDuetListViewPager7 != null) {
                challengeTaskDuetListViewPager7.setHandleClickChange(true);
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(LIZ(R.id._4tt_res_0x7f0ac7c8), new ATListenerS612S0100000_1(this, 6));
        }
    }
}
