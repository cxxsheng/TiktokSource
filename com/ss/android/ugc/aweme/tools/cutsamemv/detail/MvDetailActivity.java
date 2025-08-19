package com.ss.android.ugc.aweme.tools.cutsamemv.detail;

import X.AbstractActivityC706820RhF;
import X.AbstractC423170Gbo;
import X.AbstractViewOnClickListenerC693200R0x;
import X.C05U6;
import X.C0RK7;
import X.C0RZT;
import X.C0S8O;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1324980kTV;
import X.C1325620kUX;
import X.C1354505Bs;
import X.C21634119eq;
import X.C2248501Csn;
import X.C2319361Fjn;
import X.C421590GYg;
import X.C423210Gbs;
import X.C432630Gr4;
import X.C432830GrO;
import X.C434090GtQ;
import X.C676810QZw;
import X.C701690RXo;
import X.C759160TjT;
import X.C765500Tth;
import X.InterfaceC432780GrJ;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ug.VideoCutDiversionTraceUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.inspire.event.AICreationRecreateRecordPage;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.material.IFamiliarVideoCutService;
import com.ss.android.ugc.aweme.material.VideoCutDownloadStatusChangeEvent;
import com.ss.android.ugc.aweme.material.service.FamiliarVideoCutServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.cutsamemv.data.Category;
import com.ss.android.ugc.aweme.tools.cutsamemv.detail.DetailViewModel;
import com.ss.android.ugc.aweme.tools.cutsamemv.detail.MvDetailActivity;
import com.ss.android.ugc.aweme.tools.cutsamemv.event.TemplateScrollEvent;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CutsameDataItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.view.widget.AVAutoRTLImageView;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS38S0100100_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS89S0400000_9;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes2.dex */
public final class MvDetailActivity extends AbstractActivityC706820RhF {
    public static final MutableLiveData<Integer> u1 = new MutableLiveData<>();
    public static int v1;
    public String A;
    public String B;
    public String D;
    public String E;
    public String F;
    public String G;
    public String H;
    public String H0;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public String f13080J;
    public Integer K;
    public String L;
    public int L0;
    public String M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public ImageView f13081O;
    public ImageView P;
    public boolean P0;
    public View Q;
    public String R;
    public String S;
    public int T;
    public long U;
    public String V;
    public boolean V0;
    public String W;

    /* renamed from: X, reason: collision with root package name */
    public String f13082X;

    /* renamed from: Y, reason: collision with root package name */
    public String f13083Y;
    public String Z;
    public String b1;
    public long g1;
    public AVAutoRTLImageView k;
    public ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public DmtTextView f13084m;
    public DmtTextView n;
    public DmtTextView o;
    public String p1;
    public boolean q;
    public C423210Gbs r;
    public Category u;
    public String w;
    public String x;
    public String y;
    public String z;
    public Map<Integer, View> j = new LinkedHashMap();
    public boolean p = true;
    public final ArrayList<NewMvItem> s = new ArrayList<>();

    /* renamed from: t, reason: collision with root package name */
    public int f13085t = -1;
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 266));
    public String C = "mv";

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.AbstractActivityC706820RhF
    public final void n4() {
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        ActivityCompat.finishAfterTransition(this);
        this.b1 = VideoCutDiversionTraceUtil.EXIT_TYPE_EXIT;
    }

    public final DetailViewModel B4() {
        return (DetailViewModel) this.v.getValue();
    }

    public final IFamiliarVideoCutService F4() {
        IFamiliarVideoCutService iFamiliarVideoCutServiceLJIJJ = FamiliarVideoCutServiceImpl.LJIJJ();
        Intrinsics.checkNotNullExpressionValue(iFamiliarVideoCutServiceLJIJJ, "getService(...)");
        return iFamiliarVideoCutServiceLJIJJ;
    }

    public static RecordConfig H4() {
        RecordConfig.Builder builder = new RecordConfig.Builder();
        builder.enterFrom("card_detail_page");
        builder.shootWay("record_inspire_detail");
        builder.shootEnterFrom("record_inspire_detail");
        builder.shootPreviousPage("record_inspire_detail");
        return builder.build();
    }

    @Override // X.AbstractActivityC706820RhF, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final void w4() {
        View view = this.Q;
        if (view != null) {
            view.setVisibility(8);
        }
        F4().LIZIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    public static boolean J4() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        String uid;
        User author;
        super.onPause();
        NewMvItem newMvItem = this.s.get(this.f13085t);
        if (newMvItem != null) {
            String str = this.b1;
            String str2 = this.A;
            CutsameDataItem cutsameDataItem = newMvItem.getCutsameDataItem();
            if (cutsameDataItem != null && (author = cutsameDataItem.getAuthor()) != null) {
                uid = author.getUid();
            } else {
                uid = null;
            }
            VideoCutDiversionTraceUtil.endRecodeOnExitMiddlePage(str, null, str2, uid, Long.valueOf(newMvItem.getId()).toString());
        }
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.cut.de.mvd1", "com_ss_android_ugc_aweme_tools_cutsamemv_detail_MvDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.cut.de.mvd1", "com_ss_android_ugc_aweme_tools_cutsamemv_detail_MvDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.String, java.lang.String> E4() {
        /*
            r4 = this;
            java.util.ArrayList<com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem> r1 = r4.s
            int r0 = r4.f13085t
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r1, r0)
            com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem r0 = (com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem) r0
            r3 = 0
            if (r0 == 0) goto L5f
            com.ss.android.ugc.aweme.tools.cutsamemv.model.CutsameDataItem r2 = r0.getCutsameDataItem()
            if (r2 == 0) goto L60
            java.lang.String r0 = r2.getExtra()
        L17:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L5b
            org.json.JSONTokener r1 = new org.json.JSONTokener
            if (r2 == 0) goto L59
            java.lang.String r0 = r2.getExtra()
        L25:
            r1.<init>(r0)
            java.lang.Object r0 = r1.nextValue()
            boolean r0 = r0 instanceof org.json.JSONObject
            if (r0 == 0) goto L5b
            org.json.JSONObject r1 = new org.json.JSONObject
            if (r2 == 0) goto L38
            java.lang.String r3 = r2.getExtra()
        L38:
            r1.<init>(r3)
            java.lang.String r0 = "new_url"
            java.lang.String r0 = r1.optString(r0)
            if (r0 == 0) goto L5b
            android.net.Uri r1 = android.net.Uri.parse(r0)
            java.lang.String r0 = "download_url"
            java.lang.String r2 = r1.getQueryParameter(r0)
            java.lang.String r0 = "server_jump_lv_schema"
            java.lang.String r1 = r1.getQueryParameter(r0)
        L53:
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r2, r1)
            return r0
        L59:
            r0 = r3
            goto L25
        L5b:
            java.lang.String r2 = ""
            r1 = r2
            goto L53
        L5f:
            r2 = r3
        L60:
            r0 = r3
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.cutsamemv.detail.MvDetailActivity.E4():kotlin.Pair");
    }

    @Override // com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, android.app.Activity
    public final void finish() {
        if (getIntent() != null && getIntent().getSerializableExtra("micro_app_info") != null && getIntent().getBooleanExtra("is_direct_enter_edit_mini_app", false)) {
            Serializable serializableExtra = getIntent().getSerializableExtra("micro_app_info");
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel");
            MicroAppModel microAppModel = (MicroAppModel) serializableExtra;
            if (microAppModel.isCanMoveMiniAppToFront()) {
                ((C2319361Fjn) AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getMiniAppService()).LIZ(microAppModel.getAppId(), microAppModel.getSchema());
            }
        }
        super.finish();
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        AbstractC423170Gbo abstractC423170GboLIZIZ = C432830GrO.LIZIZ();
        if (abstractC423170GboLIZIZ != null) {
            C423210Gbs listener = this.r;
            Intrinsics.checkNotNull(listener);
            Intrinsics.checkNotNullParameter(listener, "listener");
            abstractC423170GboLIZIZ.LIZ.remove(listener);
        }
        C701690RXo.LJ().LIZLLL = null;
        C701690RXo.LJ().LJ = null;
        C701690RXo.LJ().LJFF = null;
        if (this.q) {
            C432630Gr4.LIZJ(null);
        }
        EventBusWrapper.unregister(this);
        if (Intrinsics.areEqual(this.y, "record_inspire_card")) {
            long j = this.U;
            if (j > 0) {
                CreativeMonitorExperiment.LJII("record_inspiration_tab_standing_time", new ALambdaS38S0100100_9(j, this, 3));
            }
        }
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        String stringExtra;
        Intent intent;
        Intent intent2;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        P4();
        NewMvItem newMvItem = this.s.get(this.f13085t);
        if (newMvItem != null && newMvItem.isJianying()) {
            Activity activityLIZ = C421590GYg.LIZ(this);
            String stringExtra2 = null;
            if (activityLIZ != null && (intent2 = activityLIZ.getIntent()) != null) {
                stringExtra = intent2.getStringExtra("diversion_enter_from");
            } else {
                stringExtra = null;
            }
            Activity activityLIZ2 = C421590GYg.LIZ(this);
            if (activityLIZ2 != null && (intent = activityLIZ2.getIntent()) != null) {
                stringExtra2 = intent.getStringExtra("from_entrance");
            }
            VideoCutDiversionTraceUtil.beginRecordOnEnterMiddlePage(stringExtra, stringExtra2);
        }
    }

    public final void P4() {
        String string;
        String str;
        String str2;
        String str3;
        String str4;
        NewMvItem newMvItem = (NewMvItem) CollectionsKt___CollectionsKt.getOrNull(this.s, this.f13085t);
        if (newMvItem != null) {
            DmtTextView dmtTextView = null;
            if (newMvItem.isJianying()) {
                ImageView imageView = this.f13081O;
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.__res_0x7f0816f7);
                }
                if (!F4().LJIILJJIL(C765500Tth.LIZIZ())) {
                    int i = this.L0;
                    if (i > 0 && i != 100) {
                        ImageView imageView2 = this.f13081O;
                        if (imageView2 != null) {
                            C759160TjT.LIZ(imageView2);
                        }
                        if (this.P0) {
                            DmtTextView dmtTextView2 = this.f13084m;
                            if (dmtTextView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("selectTv");
                            } else {
                                dmtTextView = dmtTextView2;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("继续下载");
                            sb.append(this.L0);
                            sb.append('%');
                            dmtTextView.setText(StringBuilderCache.release(sb));
                        } else {
                            DmtTextView dmtTextView3 = this.f13084m;
                            if (dmtTextView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("selectTv");
                            } else {
                                dmtTextView = dmtTextView3;
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("下载中");
                            sb2.append(this.L0);
                            sb2.append('%');
                            dmtTextView.setText(StringBuilderCache.release(sb2));
                            F4().LIZIZ();
                        }
                        N4(this.L0);
                        if (F4().LIZJ()) {
                            View view = this.Q;
                            if (view != null) {
                                view.setVisibility(0);
                            }
                            View view2 = this.Q;
                            if (view2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 4206));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    ImageView imageView3 = this.f13081O;
                    if (imageView3 != null) {
                        C759160TjT.LJ(imageView3);
                    }
                    DmtTextView dmtTextView4 = this.f13084m;
                    if (dmtTextView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("selectTv");
                    } else {
                        dmtTextView = dmtTextView4;
                    }
                    dmtTextView.setText("下载剪映使用");
                    N4(100);
                    w4();
                    return;
                }
                DmtTextView dmtTextView5 = this.f13084m;
                if (dmtTextView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectTv");
                } else {
                    dmtTextView = dmtTextView5;
                }
                dmtTextView.setText(getString(R.string.__res_0x7f116106));
                ImageView imageView4 = this.f13081O;
                if (imageView4 != null) {
                    C759160TjT.LJ(imageView4);
                }
                N4(100);
                w4();
                return;
            }
            if (J4() && (str = this.G) != null && str.length() != 0 && (str2 = this.H) != null && str2.length() != 0 && (str3 = this.I) != null && str3.length() != 0 && (str4 = this.f13080J) != null && str4.length() != 0) {
                ImageView imageView5 = this.f13081O;
                if (imageView5 != null) {
                    imageView5.setImageResource(R.drawable.__res_0x7f082989);
                }
                DmtTextView dmtTextView6 = this.f13084m;
                if (dmtTextView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectTv");
                } else {
                    dmtTextView = dmtTextView6;
                }
                C759160TjT.LIZ(dmtTextView);
                String string2 = this.f13080J;
                if (string2 == null) {
                    string2 = getString(R.string.__res_0x7f116106);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                }
                DmtTextView dmtTextView7 = this.o;
                if (dmtTextView7 != null) {
                    dmtTextView7.setText(string2);
                }
                DmtTextView dmtTextView8 = this.o;
                if (dmtTextView8 != null) {
                    dmtTextView8.setContentDescription(string2);
                }
                DmtTextView dmtTextView9 = this.o;
                if (dmtTextView9 != null) {
                    C759160TjT.LJ(dmtTextView9);
                }
                ImageView imageView6 = this.f13081O;
                if (imageView6 != null) {
                    C759160TjT.LJ(imageView6);
                }
                DmtTextView dmtTextView10 = this.n;
                if (dmtTextView10 != null) {
                    C759160TjT.LJ(dmtTextView10);
                }
            } else {
                ImageView imageView7 = this.f13081O;
                if (imageView7 != null) {
                    imageView7.setImageResource(R.drawable.__res_0x7f08298a);
                }
                ImageView imageView8 = this.f13081O;
                if (imageView8 != null) {
                    C759160TjT.LJ(imageView8);
                }
                DmtTextView dmtTextView11 = this.f13084m;
                if (dmtTextView11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectTv");
                } else {
                    dmtTextView = dmtTextView11;
                }
                if (StringExtKt.isNotNullOrEmpty(this.N)) {
                    string = this.N;
                } else {
                    string = getString(R.string.__res_0x7f116106);
                }
                dmtTextView.setText(string);
            }
            N4(100);
            w4();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0S8O event) {
        Intrinsics.checkNotNullParameter(event, "event");
        finish();
    }

    @Subscribe
    public final void onRecordPageRecreate(AICreationRecreateRecordPage event) {
        Intrinsics.checkNotNullParameter(event, "event");
        overridePendingTransition(0, 0);
        finish();
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
    }

    public static boolean L4(String str) {
        if (!TextUtils.equals(str, "pitaya24_dragonball") && !TextUtils.equals(str, "pitaya24_bigdragon") && !TextUtils.equals(str, "pitaya24_luckycards")) {
            return false;
        }
        return true;
    }

    public final void N4(int i) {
        ImageView imageView = this.P;
        Drawable drawable = null;
        if (imageView != null) {
            drawable = imageView.getDrawable();
        }
        if ((drawable instanceof ClipDrawable) && drawable != null) {
            drawable.setLevel(i * 100);
        }
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        try {
            C21634119eq.LIZ(outState);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.cut.de.mvd1", "osains1sta1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.j == null) {
            this.j = new LinkedHashMap();
        }
        View viewFindViewById = this.j.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.j.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // X.AbstractActivityC706820RhF
    public final void q4(boolean z) {
        v1 = Math.max(C0RZT.LIZ(this), 0);
        AVAutoRTLImageView aVAutoRTLImageView = this.k;
        AVAutoRTLImageView aVAutoRTLImageView2 = null;
        if (aVAutoRTLImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backBtn");
            aVAutoRTLImageView = null;
        }
        ViewGroup.LayoutParams layoutParams = aVAutoRTLImageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = v1;
        AVAutoRTLImageView aVAutoRTLImageView3 = this.k;
        if (aVAutoRTLImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backBtn");
        } else {
            aVAutoRTLImageView2 = aVAutoRTLImageView3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(aVAutoRTLImageView2, layoutParams2);
    }

    @Subscribe
    public final void onVideoCutDownloadStatusChangeEvent(VideoCutDownloadStatusChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (isDestroyed()) {
            return;
        }
        switch (C1325620kUX.LIZ[event.LIZ.ordinal()]) {
            case 1:
                this.L0 = 0;
                P4();
                if (this.V0) {
                    M4(this, "download_cancel");
                }
                this.V0 = false;
                return;
            case 2:
                ToolsLogUtil.i(C0RK7.LIZIZ, "MvDetailActivity_", "onDownloadStart");
                this.V0 = true;
                P4();
                M4(this, "download_start");
                return;
            case 3:
                int i = event.LIZJ;
                C0RK7 c0rk7 = C0RK7.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDownloadActive, progress = ");
                sb.append(i);
                ToolsLogUtil.i(c0rk7, "MvDetailActivity_", StringBuilderCache.release(sb));
                this.P0 = false;
                this.L0 = i;
                this.V0 = true;
                P4();
                return;
            case 4:
                int i2 = event.LIZJ;
                C0RK7 c0rk72 = C0RK7.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onDownloadPaused, progress = ");
                sb2.append(i2);
                ToolsLogUtil.i(c0rk72, "MvDetailActivity_", StringBuilderCache.release(sb2));
                this.P0 = true;
                this.L0 = i2;
                this.V0 = true;
                P4();
                M4(this, "download_suspend");
                return;
            case 5:
                ToolsLogUtil.i(C0RK7.LIZIZ, "MvDetailActivity_", "onDownloadFailed");
                this.V0 = false;
                P4();
                return;
            case 6:
                ToolsLogUtil.i(C0RK7.LIZIZ, "MvDetailActivity_", "onInstalled");
                this.P0 = false;
                this.V0 = false;
                this.L0 = event.LIZJ;
                P4();
                return;
            case 7:
                ToolsLogUtil.i(C0RK7.LIZIZ, "MvDetailActivity_", "onDownloadFinished");
                this.P0 = false;
                this.V0 = false;
                P4();
                M4(this, "download_finish");
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C1324980kTV v4(Long l) {
        String str;
        CutsameDataItem cutsameDataItem;
        String stringExtra;
        Intent intent;
        String stringExtra2;
        Intent intent2;
        String string = null;
        if (Intrinsics.areEqual(this.y, "album_page")) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            callScope.getCallResult().value = "aweme_album_template";
            callScope.setHasMatched(true);
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = "aweme_lite_album_template";
            }
            str = (String) callScope.getCallResult().value;
        } else {
            str = null;
        }
        NewMvItem newMvItem = (NewMvItem) CollectionsKt___CollectionsKt.getOrNull(this.s, this.f13085t);
        if (newMvItem != null) {
            cutsameDataItem = newMvItem.getCutsameDataItem();
        } else {
            cutsameDataItem = null;
        }
        if (l != null) {
            string = l.toString();
        }
        String str2 = this.A;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cutsameDataItem != null) {
            Integer numValueOf = Integer.valueOf(cutsameDataItem.getFreePaidTemplate());
            if (numValueOf.intValue() != -1) {
                linkedHashMap.put("free_paid_template", String.valueOf(numValueOf.intValue()));
            }
        }
        Activity activityLIZ = C421590GYg.LIZ(this);
        String str3 = "";
        if (activityLIZ == null || (intent2 = activityLIZ.getIntent()) == null || (stringExtra = intent2.getStringExtra("from_entrance")) == null) {
            stringExtra = "";
        }
        linkedHashMap.put("from_entrance", stringExtra);
        Activity activityLIZ2 = C421590GYg.LIZ(this);
        if (activityLIZ2 != null && (intent = activityLIZ2.getIntent()) != null && (stringExtra2 = intent.getStringExtra("diversion_enter_from")) != null) {
            str3 = stringExtra2;
        }
        linkedHashMap.put("diversion_enter_from", str3);
        return new C1324980kTV(null, this, string, str2, null, "aweme_template", str, null, linkedHashMap);
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        boolean booleanExtra;
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        String stringExtra4;
        String stringExtra5;
        String stringExtra6;
        String stringExtra7;
        String stringExtra8;
        String stringExtra9;
        String stringExtra10;
        String stringExtra11;
        String stringExtra12;
        LiveData liveData;
        MutableLiveData<NewMvItem> mutableLiveDataYk1;
        ArrayList<NewMvItem> arrayList;
        Integer numValueOf;
        String stringExtra13;
        String stringExtra14;
        String stringExtra15;
        String stringExtra16;
        String name = MvDetailActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        getWindow().requestFeature(12);
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0127);
        EventBusWrapper.register(this);
        B4().e = System.currentTimeMillis();
        ViewStub viewStub = (ViewStub) findViewById(R.id._46b_res_0x7f0ac9c4);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d0adf);
        try {
            Result.m1866constructorimpl(viewStub.inflate());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.cut.de.mvd1", "inv", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        View viewFindViewById = findViewById(R.id.rv__res_0x7f0a7618);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.k = (AVAutoRTLImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.rw4);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.l = (ViewGroup) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id._5gy_res_0x7f0acef1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.f13084m = (DmtTextView) viewFindViewById3;
        this.n = (DmtTextView) findViewById(R.id._12__res_0x7f0ab65a);
        this.o = (DmtTextView) findViewById(R.id._2cu_res_0x7f0ab87b);
        if (getIntent() != null && getIntent().hasExtra("enable_mv_detail_slide")) {
            booleanExtra = getIntent().getBooleanExtra("enable_mv_detail_slide", true);
        } else {
            booleanExtra = true;
        }
        if (getIntent() != null && getIntent().hasExtra("key_current_category")) {
            this.u = (Category) getIntent().getParcelableExtra("key_current_category");
        }
        if (getIntent() != null && getIntent().hasExtra("mv_source")) {
            this.w = getIntent().getStringExtra("mv_source");
        }
        if (getIntent() != null && getIntent().hasExtra("group_id")) {
            this.A = getIntent().getStringExtra("group_id");
        }
        if (getIntent() != null && getIntent().hasExtra("mv_enter_method")) {
            this.x = getIntent().getStringExtra("mv_enter_method");
        }
        Intent intent = getIntent();
        AVAutoRTLImageView aVAutoRTLImageView = null;
        if (intent != null) {
            stringExtra = intent.getStringExtra("enter_from");
        } else {
            stringExtra = null;
        }
        this.y = stringExtra;
        Intent intent2 = getIntent();
        if (intent2 != null) {
            stringExtra2 = intent2.getStringExtra("shoot_way");
        } else {
            stringExtra2 = null;
        }
        this.z = stringExtra2;
        Intent intent3 = getIntent();
        if (intent3 != null) {
            stringExtra3 = intent3.getStringExtra("category_id");
        } else {
            stringExtra3 = null;
        }
        this.B = stringExtra3;
        if (J4()) {
            Intent intent4 = getIntent();
            if (intent4 != null) {
                stringExtra13 = intent4.getStringExtra("task_id");
            } else {
                stringExtra13 = null;
            }
            this.G = stringExtra13;
            Intent intent5 = getIntent();
            if (intent5 != null) {
                stringExtra14 = intent5.getStringExtra("task_name");
            } else {
                stringExtra14 = null;
            }
            this.H = stringExtra14;
            Intent intent6 = getIntent();
            if (intent6 != null) {
                stringExtra15 = intent6.getStringExtra("task_key");
            } else {
                stringExtra15 = null;
            }
            this.I = stringExtra15;
            Intent intent7 = getIntent();
            if (intent7 != null) {
                stringExtra16 = intent7.getStringExtra("gold_amount");
            } else {
                stringExtra16 = null;
            }
            this.f13080J = stringExtra16;
        }
        if (getIntent() != null && getIntent().hasExtra("content_type")) {
            this.C = getIntent().getStringExtra("content_type");
        }
        if (getIntent() != null && getIntent().hasExtra("interest_method")) {
            this.D = getIntent().getStringExtra("interest_method");
        }
        if (getIntent() != null && getIntent().hasExtra("enter_way")) {
            this.E = getIntent().getStringExtra("enter_way");
        }
        if (getIntent() != null && getIntent().hasExtra("category_name")) {
            this.F = getIntent().getStringExtra("category_name");
        }
        Intent intent8 = getIntent();
        if (intent8 != null) {
            intent8.getIntExtra("present_album", -1);
        }
        Intent intent9 = getIntent();
        if (intent9 != null) {
            stringExtra4 = intent9.getStringExtra("prefered_pick_btn_title");
        } else {
            stringExtra4 = null;
        }
        this.N = stringExtra4;
        if (stringExtra4 != null) {
            DmtTextView dmtTextView = this.f13084m;
            if (dmtTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectTv");
                dmtTextView = null;
            }
            dmtTextView.setText(stringExtra4);
        }
        Intent intent10 = getIntent();
        if (intent10 != null && intent10.hasExtra("activity_video_type")) {
            Intent intent11 = getIntent();
            if (intent11 != null) {
                numValueOf = Integer.valueOf(intent11.getIntExtra("activity_video_type", -1));
            } else {
                numValueOf = null;
            }
            this.K = numValueOf;
        }
        Intent intent12 = getIntent();
        if (intent12 != null) {
            stringExtra5 = intent12.getStringExtra("activity_extra_json");
        } else {
            stringExtra5 = null;
        }
        this.L = stringExtra5;
        Intent intent13 = getIntent();
        if (intent13 != null) {
            stringExtra6 = intent13.getStringExtra("activity_mob_json");
        } else {
            stringExtra6 = null;
        }
        this.M = stringExtra6;
        Intent intent14 = getIntent();
        if (intent14 != null) {
            stringExtra7 = intent14.getStringExtra("req_id");
        } else {
            stringExtra7 = null;
        }
        this.V = stringExtra7;
        Intent intent15 = getIntent();
        if (intent15 != null) {
            stringExtra8 = intent15.getStringExtra("card_type");
        } else {
            stringExtra8 = null;
        }
        this.W = stringExtra8;
        Intent intent16 = getIntent();
        if (intent16 != null) {
            stringExtra9 = intent16.getStringExtra("material_id");
        } else {
            stringExtra9 = null;
        }
        this.f13082X = stringExtra9;
        Intent intent17 = getIntent();
        if (intent17 != null) {
            stringExtra10 = intent17.getStringExtra("inspiration_mv_type");
        } else {
            stringExtra10 = null;
        }
        this.f13083Y = stringExtra10;
        Intent intent18 = getIntent();
        if (intent18 != null) {
            stringExtra11 = intent18.getStringExtra("mv_provider");
        } else {
            stringExtra11 = null;
        }
        this.Z = stringExtra11;
        Intent intent19 = getIntent();
        if (intent19 != null) {
            stringExtra12 = intent19.getStringExtra("mv_ability");
        } else {
            stringExtra12 = null;
        }
        this.H0 = stringExtra12;
        if (getIntent() != null && getIntent().hasExtra("quick_flash_sticker_id")) {
            this.R = getIntent().getStringExtra("quick_flash_sticker_id");
            if (getIntent().hasExtra("quick_flash_text_info")) {
                this.S = getIntent().getStringExtra("quick_flash_text_info");
            }
            if (getIntent().hasExtra("flash_style_type")) {
                this.T = getIntent().getIntExtra("flash_style_type", 0);
            }
        }
        ViewGroup viewGroup = this.l;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectBtn");
            viewGroup = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new AbstractViewOnClickListenerC693200R0x() { // from class: com.ss.android.ugc.aweme.tools.cutsamemv.detail.MvDetailActivity$initView$3
            {
                super(500L);
            }

            /* JADX WARN: Removed duplicated region for block: B:69:0x0300  */
            /* JADX WARN: Type inference failed for: r4v19, types: [com.ss.android.ugc.aweme.tools.cutsamemv.detail.MvDetailActivity$initView$3$doClick$runnable$1] */
            @Override // X.AbstractViewOnClickListenerC693200R0x
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(android.view.View r51) {
                /*
                    Method dump skipped, instructions count: 903
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.cutsamemv.detail.MvDetailActivity$initView$3.LIZ(android.view.View):void");
            }
        });
        ViewGroup viewGroup2 = this.l;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectBtn");
            viewGroup2 = null;
        }
        C05U6.LIZ(viewGroup2);
        AVAutoRTLImageView aVAutoRTLImageView2 = this.k;
        if (aVAutoRTLImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backBtn");
        } else {
            aVAutoRTLImageView = aVAutoRTLImageView2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(aVAutoRTLImageView, new ACListenerS40S0100000_2(this, 4204));
        ArrayList arrayList2 = new ArrayList();
        WeakReference<ArrayList<NewMvItem>> weakReference = C432830GrO.LIZIZ;
        if (weakReference != null && (arrayList = weakReference.get()) != null) {
            arrayList2.addAll(arrayList);
        }
        if (C676810QZw.LIZ(arrayList2)) {
            finish();
        }
        this.s.addAll(arrayList2);
        ArrayList<NewMvItem> arrayList3 = this.s;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        C423210Gbs c423210Gbs = new C423210Gbs(arrayList3, supportFragmentManager, this.u, this.w, this.A);
        this.r = c423210Gbs;
        c423210Gbs.e = new WeakReference<>(_$_findCachedViewById(R.id.viewpager));
        ((VerticalViewPager) _$_findCachedViewById(R.id.viewpager)).setDisableScroll(!booleanExtra);
        ((VerticalViewPager) _$_findCachedViewById(R.id.viewpager)).setAdapter(this.r);
        ((ArrayList) ((VerticalViewPager) _$_findCachedViewById(R.id.viewpager)).S).add(new ViewPager.OnPageChangeListener() { // from class: X.0GrU
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                boolean z;
                String str;
                String str2;
                LiveData liveData2;
                MvDetailActivity mvDetailActivity = this.a;
                if (i != mvDetailActivity.f13085t) {
                    DetailViewModel detailViewModelB4 = mvDetailActivity.B4();
                    if (detailViewModelB4 != null && (liveData2 = (LiveData) detailViewModelB4.a.getValue()) != null) {
                        MvDetailActivity mvDetailActivity2 = this.a;
                        liveData2.setValue(mvDetailActivity2.s.get(mvDetailActivity2.f13085t));
                    }
                    MvDetailActivity mvDetailActivity3 = this.a;
                    int i2 = mvDetailActivity3.f13085t;
                    mvDetailActivity3.f13085t = i;
                    long id = mvDetailActivity3.s.get(i).getId();
                    MvDetailActivity mvDetailActivity4 = this.a;
                    String requestId = mvDetailActivity4.s.get(mvDetailActivity4.f13085t).getMvRequestId();
                    MvDetailActivity mvDetailActivity5 = this.a;
                    int i3 = mvDetailActivity5.f13085t;
                    if (mvDetailActivity5.s.get(i3).getType() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Intrinsics.checkNotNullParameter(requestId, "requestId");
                    if (i2 < i3) {
                        str = "up";
                    } else {
                        str = "down";
                    }
                    InterfaceC432780GrJ interfaceC432780GrJ = C432630Gr4.LIZIZ;
                    if (interfaceC432780GrJ != null) {
                        Pair[] pairArr = new Pair[6];
                        pairArr[0] = new Pair("mv_id", String.valueOf(id));
                        pairArr[1] = new Pair("direction", str);
                        pairArr[2] = new Pair("enter_from", "mv_card");
                        if (z) {
                            str2 = "jianying_mv";
                        } else {
                            str2 = "mv";
                        }
                        pairArr[3] = new Pair("content_type", str2);
                        pairArr[4] = TuplesKt.to("mv_recommend", ProfileManager.VERSION);
                        pairArr[5] = TuplesKt.to("mv_request_id", requestId);
                        interfaceC432780GrJ.LJFF("slide_change_mv", MapsKt__MapsKt.mapOf(pairArr), true);
                    }
                }
                MvDetailActivity mvDetailActivity6 = this.a;
                NewMvItem newMvItem = mvDetailActivity6.s.get(mvDetailActivity6.f13085t);
                Intrinsics.checkNotNullExpressionValue(newMvItem, "get(...)");
                NewMvItem newMvItem2 = newMvItem;
                MvDetailActivity mvDetailActivity7 = this.a;
                C432830GrO.LIZJ = mvDetailActivity7.f13085t;
                MutableLiveData<NewMvItem> mutableLiveDataYk12 = mvDetailActivity7.B4().Yk1();
                if (mutableLiveDataYk12 != null) {
                    mutableLiveDataYk12.setValue(newMvItem2);
                }
                this.a.B4().d = true;
                EventBus.getDefault().post(new TemplateScrollEvent(newMvItem2, i));
            }
        });
        B4().Yk1().observe(this, new C1354505Bs(new ALambdaS893S0100000_9(this, 701)));
        if (F4().LJI()) {
            ((ImageView) _$_findCachedViewById(R.id.m7x)).setVisibility(0);
            CreativeMonitorExperiment.LJ("lv_creater_entrance_show");
            AVFrescoHelper.bindImage((SimpleDraweeView) _$_findCachedViewById(R.id.m7x), F4().LJ());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.m7x), new ACListenerS40S0100000_2(this, 4205));
        }
        AbstractC423170Gbo abstractC423170GboLIZIZ = C432830GrO.LIZIZ();
        if (abstractC423170GboLIZIZ != null) {
            C423210Gbs listener = this.r;
            Intrinsics.checkNotNull(listener);
            Intrinsics.checkNotNullParameter(listener, "listener");
            abstractC423170GboLIZIZ.LIZ.add(listener);
        }
        int intExtra = getIntent().getIntExtra("key_position", 0);
        this.f13085t = intExtra;
        if (intExtra >= this.s.size()) {
            this.f13085t = 0;
        }
        ((VerticalViewPager) _$_findCachedViewById(R.id.viewpager)).setCurrentItem(this.f13085t);
        if (this.f13085t == 0 && (!this.s.isEmpty())) {
            int i = this.f13085t;
            C432830GrO.LIZJ = i;
            NewMvItem newMvItem = this.s.get(i);
            Intrinsics.checkNotNullExpressionValue(newMvItem, "get(...)");
            DetailViewModel detailViewModelB4 = B4();
            if (detailViewModelB4 != null && (mutableLiveDataYk1 = detailViewModelB4.Yk1()) != null) {
                mutableLiveDataYk1.setValue(newMvItem);
            }
        }
        this.p = getIntent().getBooleanExtra("key_show_collect_layout", true);
        DetailViewModel detailViewModelB42 = B4();
        if (detailViewModelB42 != null && (liveData = (LiveData) detailViewModelB42.c.getValue()) != null) {
            liveData.setValue(Boolean.valueOf(this.p));
        }
        this.q = getIntent().getBooleanExtra("key_release_mvservice", false);
        B4().f = this.f13085t;
        B4().d = false;
        B4().Zk1();
        F4().LJIIJ(this);
        this.p1 = getIntent().getStringExtra("extra_features_json");
        View viewFindViewById4 = findViewById(R.id.rw3);
        this.P = (ImageView) findViewById(R.id.m_8);
        this.Q = findViewById(R.id.iv__res_0x7f0a3cff);
        this.f13081O = (ImageView) findViewById(R.id.nhy);
        B4().Yk1().observe(this, new C1354505Bs(new ALambdaS893S0100000_9(this, 699)));
        if (!C2248501Csn.LIZ() && this.p && !StringExtKt.isNotNullOrEmpty(this.N)) {
            B4().Yk1().observe(this, new C1354505Bs(new ALambdaS89S0400000_9(this, viewFindViewById4, findViewById(R.id.put), findViewById(R.id.pfg), 14)));
        } else {
            C759160TjT.LIZ(viewFindViewById4);
            View viewFindViewById5 = findViewById(R.id.divider);
            if (viewFindViewById5 != null) {
                C759160TjT.LIZ(viewFindViewById5);
            }
        }
        if (L4(this.y) && this.f13085t == 0 && (!this.s.isEmpty())) {
            NewMvItem newMvItem2 = this.s.get(this.f13085t);
            Intrinsics.checkNotNullExpressionValue(newMvItem2, "get(...)");
            CreativeMonitorExperiment.LJII("sf_enter_mv_card", new ALambdaS482S0200000_9(this, newMvItem2, 149));
        }
        if (Intrinsics.areEqual(this.y, "record_inspire_card")) {
            this.U = SystemClock.uptimeMillis();
        }
    }

    @Override // X.AbstractActivityC706820RhF
    public final void l4(boolean z, boolean z2) {
        int iValueOf;
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        int iLIZIZ = aVScreenAdaptPresenter.LIZIZ();
        MutableLiveData<Integer> mutableLiveData = u1;
        if (iLIZIZ > 0) {
            iValueOf = 0;
        } else {
            iValueOf = Integer.valueOf(aVScreenAdaptPresenter.LJIILJJIL(null));
        }
        mutableLiveData.setValue(iValueOf);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MvDetailActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void M4(Context context, String str) {
        int i;
        String uid;
        User author;
        NewMvItem newMvItem = this.s.get(this.f13085t);
        Intrinsics.checkNotNullExpressionValue(newMvItem, "get(...)");
        NewMvItem newMvItem2 = newMvItem;
        IFamiliarVideoCutService iFamiliarVideoCutServiceLJIJJ = FamiliarVideoCutServiceImpl.LJIJJ();
        boolean zLJIILJJIL = FamiliarVideoCutServiceImpl.LJIJJ().LJIILJJIL(context);
        if (newMvItem2.getType() == 1) {
            i = 0;
        } else {
            i = 1;
        }
        long id = newMvItem2.getId();
        CutsameDataItem cutsameDataItem = newMvItem2.getCutsameDataItem();
        String str2 = "";
        if (cutsameDataItem == null || (author = cutsameDataItem.getAuthor()) == null || (uid = author.getUid()) == null) {
            uid = "";
        }
        String str3 = this.A;
        if (str3 != null) {
            str2 = str3;
        }
        iFamiliarVideoCutServiceLJIJJ.LJIILL(str, zLJIILJJIL ? 1 : 0, i, id, uid, str2, "anchor", null);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        C434090GtQ c434090GtQLJI;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("MvDetailActivity");
        }
        InterfaceC432780GrJ interfaceC432780GrJ = C432630Gr4.LIZIZ;
        if (interfaceC432780GrJ != null && (c434090GtQLJI = interfaceC432780GrJ.LJI()) != null) {
            c434090GtQLJI.LIZ(this, i, i2, intent);
        }
        super.onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }
}
