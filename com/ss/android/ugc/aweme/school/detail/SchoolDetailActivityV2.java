package com.ss.android.ugc.aweme.school.detail;

import X.C02FG;
import X.C1065250dia;
import X.C1078350e3i;
import X.C1078390e3m;
import X.C1078400e3n;
import X.C1078420e3p;
import X.C1080510e7C;
import X.C1080620e7N;
import X.C1080650e7Q;
import X.C112J;
import X.C112K;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1317804yz;
import X.C1317904z0;
import X.C1362305Es;
import X.C296430Bcs;
import X.C858830Xfq;
import X.InterfaceC1277160jEN;
import X.InterfaceC296260Bcb;
import Y.ACListenerS42S0100000_4;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.google.android.material.appbar.AppBarLayout;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.school.ChooseSchoolDialog;
import com.ss.android.ugc.aweme.school.api.SchoolApi;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.school.campus2023.popview.trigger.CampusDetailPopViewTrigger;
import com.ss.android.ugc.aweme.school.campus2023.verify.VerifySchoolManager;
import com.ss.android.ugc.aweme.school.detail.SchoolDetailActivityV2;
import com.ss.android.ugc.aweme.school.detail.data.model.SchoolDetailFlowParam;
import com.ss.android.ugc.aweme.school.detail.experiment.SchoolStoryConfig;
import com.ss.android.ugc.aweme.school.detail.tabs.SchoolDetailContentFragment;
import com.ss.android.ugc.aweme.school.detail.ui.SchoolAppbarLayout;
import com.ss.android.ugc.aweme.school.model.SchoolDetail;
import com.ss.android.ugc.aweme.school.report.ReportableObserver;
import com.ss.android.ugc.aweme.service.HomepageComplexServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.social.SocialData;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class SchoolDetailActivityV2 extends AmeSSActivity {
    public ViewPager a;
    public View b;
    public View c;
    public View d;
    public SchoolAppbarLayout e;
    public View f;
    public C858830Xfq g;
    public View h;
    public Toolbar i;
    public View j;
    public TextView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f11978m;
    public DuxButton n;
    public Pair<Integer, Integer> o;
    public Pair<Integer, Integer> p;
    public int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f11979t;
    public int q = UnitUtils.dp2px(174.0d);
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 684));
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 683));
    public final C1078420e3p w = new InterfaceC1277160jEN() { // from class: X.0e3p
        @Override // X.InterfaceC1277160jEN
        public final void onAppEnterForeground() {
        }

        @Override // X.InterfaceC1277160jEN
        public final void onMainActivityResumed() {
        }

        @Override // X.InterfaceC1277160jEN
        public final void onAppEnterBackGround() {
            C1078350e3i.LIZIZ(this.a, "background", "from_background");
        }
    };
    public final C1080510e7C x = new AppBarLayout.OnOffsetChangedListener() { // from class: X.0e7C
        @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
        public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
            int measuredHeight;
            int iIntValue;
            int iIntValue2;
            int iIntValue3;
            int iIntValue4;
            boolean z;
            boolean z2;
            double d;
            Integer second;
            Integer second2;
            Integer first;
            Integer first2;
            SchoolDetailActivityV2 schoolDetailActivityV2 = this.a;
            double d2 = schoolDetailActivityV2.q;
            Toolbar toolbar = schoolDetailActivityV2.i;
            if (toolbar != null) {
                measuredHeight = toolbar.getMeasuredHeight();
            } else {
                measuredHeight = 0;
            }
            double dAbs = Math.abs(UnitUtils.dp2px(i)) / UnitUtils.dp2px(((d2 - measuredHeight) - UnitUtils.dp2px(40.0d)) - UnitUtils.dp2px(20.0d));
            if (dAbs > 0.99d) {
                dAbs = 1.0d;
            } else if (dAbs < 0.01d) {
                dAbs = 0.0d;
            }
            double dAbs2 = Math.abs(dAbs);
            Pair<Integer, Integer> pair = this.a.p;
            if (pair != null && (first2 = pair.getFirst()) != null) {
                iIntValue = first2.intValue();
            } else {
                iIntValue = 0;
            }
            Pair<Integer, Integer> pair2 = this.a.o;
            if (pair2 != null && (first = pair2.getFirst()) != null) {
                iIntValue2 = first.intValue();
            } else {
                iIntValue2 = 0;
            }
            double dAbs3 = Math.abs(iIntValue - iIntValue2) * dAbs2;
            Pair<Integer, Integer> pair3 = this.a.p;
            if (pair3 != null && (second2 = pair3.getSecond()) != null) {
                iIntValue3 = second2.intValue();
            } else {
                iIntValue3 = 0;
            }
            Pair<Integer, Integer> pair4 = this.a.o;
            if (pair4 != null && (second = pair4.getSecond()) != null) {
                iIntValue4 = second.intValue();
            } else {
                iIntValue4 = 0;
            }
            double dAbs4 = Math.abs(iIntValue3 - iIntValue4) * dAbs2;
            int iAbs = Math.abs(UnitUtils.dp2px(44.0d)) - Math.abs(this.a.r);
            if (iAbs < 0) {
                iAbs = 0;
            }
            if (dAbs2 == 0.0d) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                View view = this.a.h;
                if (view != null) {
                    view.setVisibility(0);
                }
                View view2 = this.a.h;
                if (view2 != null) {
                    view2.setAlpha(1.0f);
                }
            } else {
                TextView textView = this.a.k;
                if (textView != null) {
                    textView.setVisibility(0);
                }
                TextView textView2 = this.a.k;
                if (textView2 != null) {
                    textView2.setAlpha(1.0f);
                }
            }
            SchoolDetailActivityV2 schoolDetailActivityV22 = this.a;
            schoolDetailActivityV22.getClass();
            if (0.0d <= dAbs2 && dAbs2 <= 0.6d) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                double d3 = (0.6d - dAbs2) / 0.6d;
                View view3 = schoolDetailActivityV22.h;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
                View view4 = schoolDetailActivityV22.h;
                if (view4 != null) {
                    view4.setAlpha((float) (1.0f * d3));
                }
                if (d3 == 0.0d) {
                    View view5 = schoolDetailActivityV22.h;
                    if (view5 != null) {
                        view5.setVisibility(4);
                    }
                    View view6 = schoolDetailActivityV22.h;
                    if (view6 != null) {
                        view6.setAlpha(0.0f);
                    }
                }
                if (d3 == 1.0d) {
                    View view7 = schoolDetailActivityV22.h;
                    if (view7 != null) {
                        view7.setVisibility(0);
                    }
                    View view8 = schoolDetailActivityV22.h;
                    if (view8 != null) {
                        view8.setAlpha(1.0f);
                    }
                }
                TextView textView3 = schoolDetailActivityV22.k;
                if (textView3 != null) {
                    textView3.setVisibility(4);
                }
            } else {
                double d4 = (dAbs2 - 0.6d) / 0.4d;
                TextView textView4 = schoolDetailActivityV22.k;
                if (textView4 != null) {
                    textView4.setVisibility(0);
                }
                TextView textView5 = schoolDetailActivityV22.k;
                if (textView5 != null) {
                    textView5.setAlpha((float) (1.0f * d4));
                    d = 0.0d;
                } else {
                    d = 0.0d;
                }
                if (d4 == d) {
                    TextView textView6 = schoolDetailActivityV22.k;
                    if (textView6 != null) {
                        textView6.setVisibility(4);
                    }
                    TextView textView7 = schoolDetailActivityV22.k;
                    if (textView7 != null) {
                        textView7.setAlpha(0.0f);
                    }
                }
                if (d4 == 1.0d) {
                    TextView textView8 = schoolDetailActivityV22.k;
                    if (textView8 != null) {
                        textView8.setVisibility(0);
                    }
                    TextView textView9 = schoolDetailActivityV22.k;
                    if (textView9 != null) {
                        textView9.setAlpha(1.0f);
                    }
                }
                View view9 = schoolDetailActivityV22.h;
                if (view9 != null) {
                    view9.setVisibility(4);
                }
            }
            View view10 = this.a.h;
            if (view10 != null) {
                view10.setTranslationY((float) (-dAbs4));
            }
            View view11 = this.a.h;
            if (view11 != null) {
                view11.setTranslationX((float) dAbs3);
            }
            View view12 = this.a.c;
            if (view12 != null) {
                view12.setTranslationY((float) ((-iAbs) * dAbs2));
            }
        }
    };

    public final C1078400e3n a4() {
        return (C1078400e3n) this.u.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        SchoolService.INSTANCE.LJI(hashCode());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        C1078350e3i.LIZIZ(this, "gesture", null);
        CommentService.LIZ.getClass();
        if (CommentServiceImpl.LLLL().LJJLJ(this)) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
        HomepageComplexServiceImpl.LIZ().LJIIL(this.w);
        ImmersionBar.with(this).destroy();
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparentSystemUI(this);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    public final void Z3() {
        String schoolId;
        SchoolApi schoolApi = C1080620e7N.LIZ;
        SchoolDetailFlowParam schoolDetailFlowParam = a4().b;
        if (schoolDetailFlowParam == null || (schoolId = schoolDetailFlowParam.getSchoolId()) == null) {
            schoolId = "";
        }
        Observable<SchoolDetail> observableObserveOn = C1080620e7N.LIZ.getSchoolDetail(schoolId).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        final ALambdaS908S0100000_24 aLambdaS908S0100000_24 = new ALambdaS908S0100000_24(this, 593);
        final ALambdaS908S0100000_24 aLambdaS908S0100000_242 = new ALambdaS908S0100000_24(this, 594);
        final AFLambdaS381S0000000_23 aFLambdaS381S0000000_23 = AFLambdaS381S0000000_23.get$arr$(259);
        observableObserveOn.subscribe(new ReportableObserver<SchoolDetail>(aLambdaS908S0100000_24, aLambdaS908S0100000_242, aFLambdaS381S0000000_23) { // from class: X.0e7I
        });
    }

    public final void j4() {
        int i = this.f11979t;
        String enterFrom = a4().d;
        SchoolDetailFlowParam schoolDetailFlowParamLIZ = C1078390e3m.LIZ(this);
        EventMapBuilder eventMapBuilderLIZ = C1078350e3i.LIZ(i, schoolDetailFlowParamLIZ);
        if ((enterFrom == null || TextUtils.isEmpty(enterFrom)) && (enterFrom = schoolDetailFlowParamLIZ.getEnterFrom()) == null) {
            enterFrom = "";
        }
        eventMapBuilderLIZ.appendParam("enter_from", enterFrom);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_school_detail", eventMapBuilderLIZ.builder(), "com.ss.android.ugc.aweme.school.detail.util.SchoolDetailPageMobUtils", "com.ss.android.ugc.aweme.school.detail.util.SchoolDetailPageMobUtils", "mobEnterSchoolDetail", "(Landroidx/fragment/app/FragmentActivity;ILjava/lang/String;)V", "0");
        C1078400e3n c1078400e3nA4 = a4();
        c1078400e3nA4.getClass();
        c1078400e3nA4.d = "";
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        String schoolId;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (this.s) {
            j4();
        }
        a4().f = SystemClock.elapsedRealtime();
        if (!SchoolService.INSTANCE.LJIILL()) {
            C296430Bcs c296430Bcs = ChooseSchoolDialog.Companion;
            SchoolDetailFlowParam schoolDetailFlowParam = a4().b;
            if (schoolDetailFlowParam == null || (schoolId = schoolDetailFlowParam.getSchoolId()) == null) {
                schoolId = "";
            }
            InterfaceC296260Bcb interfaceC296260Bcb = new InterfaceC296260Bcb() { // from class: X.0e7D
                @Override // X.InterfaceC296260Bcb
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC296260Bcb
                public final void LIZJ() {
                }

                @Override // X.InterfaceC296260Bcb
                public final void LIZ(String schoolName, String schoolId2) {
                    String schoolId3;
                    Fragment item;
                    SchoolDetailContentFragment schoolDetailContentFragment;
                    Intrinsics.checkNotNullParameter(schoolName, "schoolName");
                    Intrinsics.checkNotNullParameter(schoolId2, "schoolId");
                    SchoolDetailActivityV2 schoolDetailActivityV2 = this.LIZ;
                    SchoolDetailFlowParam schoolDetailFlowParam2 = schoolDetailActivityV2.a4().b;
                    if (schoolDetailFlowParam2 != null) {
                        schoolId3 = schoolDetailFlowParam2.getSchoolId();
                    } else {
                        schoolId3 = null;
                    }
                    if (!TextUtils.equals(schoolId2, schoolId3)) {
                        SchoolDetailFlowParam schoolDetailFlowParam3 = schoolDetailActivityV2.a4().b;
                        if (schoolDetailFlowParam3 != null) {
                            schoolDetailFlowParam3.setSchoolId(schoolId2);
                            schoolDetailFlowParam3.setSchoolName(schoolName);
                        }
                        schoolDetailActivityV2.Y3(schoolName);
                        C858830Xfq c858830Xfq = schoolDetailActivityV2.g;
                        if (c858830Xfq != null) {
                            int count = c858830Xfq.getCount();
                            for (int i = 0; i < count; i++) {
                                C858830Xfq c858830Xfq2 = schoolDetailActivityV2.g;
                                if (c858830Xfq2 != null) {
                                    item = c858830Xfq2.getItem(i);
                                } else {
                                    item = null;
                                }
                                if ((item instanceof SchoolDetailContentFragment) && (schoolDetailContentFragment = (SchoolDetailContentFragment) item) != null) {
                                    schoolDetailContentFragment.vV(3);
                                    C858810Xfo c858810Xfo = schoolDetailContentFragment.j;
                                    if (c858810Xfo != null) {
                                        EzListAdapter.LLLLLJIL(c858810Xfo);
                                    }
                                }
                            }
                        }
                    }
                }
            };
            c296430Bcs.getClass();
            C296430Bcs.LIZIZ(interfaceC296260Bcb, "school_daily", this, schoolId);
        }
    }

    public final void c4() {
        String schoolId;
        String aid;
        C1078350e3i.LIZIZ(this, "click_shoot", "camera");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        SocialData socialData = new SocialData(null, null, 0, null, null, null, null, null);
        SchoolDetailFlowParam schoolDetailFlowParam = a4().b;
        if (schoolDetailFlowParam != null) {
            schoolId = schoolDetailFlowParam.getSchoolId();
        } else {
            schoolId = null;
        }
        socialData.setSchoolId(schoolId);
        RecordConfig.Builder builder = new RecordConfig.Builder();
        builder.shootWay("school_detail_shoot_button");
        builder.shootEnterFrom("school_detail");
        builder.creationId(string);
        builder.socialData(socialData);
        builder.translationType(3);
        IExternalService.Companion companion = IExternalService.Companion;
        companion.loadPluginWithDouyinOS().then(new ALambdaS497S0200000_24(this, builder, 130));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("creation_id", string);
        eventMapBuilderNewBuilder.appendParam("shoot_way", "school_detail_shoot_button");
        eventMapBuilderNewBuilder.appendParam("enter_from", "school_detail");
        eventMapBuilderNewBuilder.appendParam("enter_method", "click");
        SchoolDetailFlowParam schoolDetailFlowParam2 = a4().b;
        if (schoolDetailFlowParam2 == null || (aid = schoolDetailFlowParam2.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("from_group_id", aid);
        X3(eventMapBuilderNewBuilder);
        IExternalService.Companion.getOrDefault$default(companion, null, 1, null).monitorService().provideMobService().onEventV3("shoot", eventMapBuilderNewBuilder.builder());
    }

    public final void d4() {
        DuxButton duxButton = this.n;
        if (duxButton != null) {
            if (C1080650e7Q.LIZ().isEnabled()) {
                VerifySchoolManager.LIZ.getClass();
                Integer num = (Integer) ((LiveData) VerifySchoolManager.LIZIZ.getValue()).getValue();
                if (num != null && num.intValue() > 0) {
                    duxButton.setText("发校园圈");
                    this.f11979t = 1;
                    duxButton.setIconResource(R.drawable.__res_0x7f082b6c);
                    ViewExtensionFunctionsKt.onDebounceClick(500L, duxButton, new ALambdaS908S0100000_24(this, 595));
                } else {
                    duxButton.setText("加入校园圈");
                    this.f11979t = 2;
                    duxButton.setIconResource(R.drawable.__res_0x7f082bf3);
                    ViewExtensionFunctionsKt.onDebounceClick(500L, duxButton, new ALambdaS888S0100000_4(this, 667));
                }
            } else {
                duxButton.setText(BrandService.INSTANCE.getString("拍校园{social_brand}"));
                this.f11979t = 3;
                duxButton.setIconResource(R.drawable.__res_0x7f08172f);
                ViewExtensionFunctionsKt.onDebounceClick(500L, duxButton, new ALambdaS908S0100000_24(this, 596));
            }
        }
        SchoolService.INSTANCE.LJIILLIIL().observe(this, new C1362305Es(new ALambdaS908S0100000_24(this, 599)));
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        long j = a4().f;
        int i = this.f11979t;
        String exitMethod = a4().e;
        Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
        EventMapBuilder eventMapBuilderLIZ = C1078350e3i.LIZ(i, C1078390e3m.LIZ(this));
        eventMapBuilderLIZ.appendParam("exit_method", exitMethod);
        eventMapBuilderLIZ.appendParam("duration", SystemClock.elapsedRealtime() - j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_school_detail", eventMapBuilderLIZ.builder(), "com.ss.android.ugc.aweme.school.detail.util.SchoolDetailPageMobUtils", "com.ss.android.ugc.aweme.school.detail.util.SchoolDetailPageMobUtils", "mobExitSchoolDetail", "(Landroidx/fragment/app/FragmentActivity;JILjava/lang/String;)V", "0");
        C1078400e3n c1078400e3nA4 = a4();
        c1078400e3nA4.getClass();
        c1078400e3nA4.e = "";
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sch.de.SchoolDetailActivityV2", "com_ss_android_ugc_aweme_school_detail_SchoolDetailActivityV2_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sch.de.SchoolDetailActivityV2", "com_ss_android_ugc_aweme_school_detail_SchoolDetailActivityV2_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Subscribe
    public final void onEvent(ShareCompleteEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (TextUtils.equals("aweme", event.itemType) && this.b != null) {
            DuxToast.showText(this, "已发送");
        }
    }

    public final void Y3(String str) {
        String schoolDescription;
        TextView textView = this.l;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.f11978m;
        if (textView2 != null) {
            SchoolStoryConfig schoolStoryConfigLIZ = C02FG.LIZ();
            if (schoolStoryConfigLIZ == null || (schoolDescription = schoolStoryConfigLIZ.getSchoolDescription()) == null) {
                schoolDescription = "关于%s的一切都在这里";
            }
            String str2 = String.format(schoolDescription, Arrays.copyOf(new Object[]{str}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView2.setText(str2);
        }
        TextView textView3 = this.k;
        if (textView3 != null) {
            textView3.setText(str);
        }
    }

    public final void h4(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        eventMapBuilderNewBuilder.appendParam("button_type", this.f11979t);
        X3(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("school_detail_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.school.detail.SchoolDetailActivityV2", "com.ss.android.ugc.aweme.school.detail.SchoolDetailActivityV2", "mobBtnEvent", "(Ljava/lang/String;)V", "0");
    }

    public final void X3(EventMapBuilder eventMapBuilder) {
        String schoolId;
        String schoolId2;
        String str;
        User curUser = AccountProxyService.userService().getCurUser();
        SchoolDetailFlowParam schoolDetailFlowParam = a4().b;
        String schoolName = null;
        if (schoolDetailFlowParam != null) {
            schoolId = schoolDetailFlowParam.getSchoolId();
        } else {
            schoolId = null;
        }
        eventMapBuilder.appendParam("school_detail_id", schoolId);
        SchoolDetailFlowParam schoolDetailFlowParam2 = a4().b;
        if (schoolDetailFlowParam2 != null) {
            schoolName = schoolDetailFlowParam2.getSchoolName();
        }
        eventMapBuilder.appendParam("school_detail_name", schoolName);
        String str2 = "";
        if (curUser == null || (schoolId2 = curUser.getSchoolId()) == null) {
            schoolId2 = "";
        }
        eventMapBuilder.appendParam("user_school_id", schoolId2);
        if (curUser != null && (str = curUser.schoolName) != null) {
            str2 = str;
        }
        eventMapBuilder.appendParam("user_school_name", str2);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [X.0Xfq] */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        Fragment item;
        PagerAdapter adapter;
        CharSequence pageTitle;
        String name = SchoolDetailActivityV2.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        StatusBarUtils.setTranslucent(this);
        super.onCreate(bundle);
        EventBusWrapper.register(this);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d4596);
        HomepageComplexServiceImpl.LIZ().LJIILJJIL(this.w);
        SchoolDetailFlowParam schoolDetailFlowParam = new SchoolDetailFlowParam();
        schoolDetailFlowParam.setEventType(getIntent().getStringExtra("event_type"));
        schoolDetailFlowParam.setEnterFrom(getIntent().getStringExtra("enter_from"));
        schoolDetailFlowParam.setEnterMethod(getIntent().getStringExtra("enter_method"));
        schoolDetailFlowParam.setAid(getIntent().getStringExtra("group_id"));
        schoolDetailFlowParam.setSchoolId(getIntent().getStringExtra("school_id"));
        String stringExtra = getIntent().getStringExtra("school_name");
        if (stringExtra == null) {
            stringExtra = "";
        }
        schoolDetailFlowParam.setSchoolName(stringExtra);
        ((C1078400e3n) ViewModelProviders.of(this).get(C1078400e3n.class)).b = schoolDetailFlowParam;
        this.a = (ViewPager) findViewById(R.id.viewpager);
        this.k = (TextView) findViewById(R.id.ww6);
        this.l = (TextView) findViewById(R.id.ww2);
        this.f11978m = (TextView) findViewById(R.id.ww1);
        this.h = findViewById(R.id.ww0);
        this.f = findViewById(R.id.m9q);
        this.i = (Toolbar) findViewById(R.id.v3q);
        this.c = findViewById(R.id.klc);
        this.e = (SchoolAppbarLayout) findViewById(R.id.klb);
        this.d = findViewById(R.id.bj8);
        this.j = findViewById(R.id.cnp);
        this.b = findViewById(R.id.ql);
        this.n = (DuxButton) findViewById(R.id.wwx);
        ViewPager viewPager = this.a;
        if (viewPager != null) {
            C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(viewPager);
            c1317904z0LIZ.LIZ(R.color.BGPrimary);
            c1317904z0LIZ.LIZIZ(UnitUtils.dp2px(20.0d), 0.0f, 0.0f, 0.0f);
            c1317904z0LIZ.LIZJ();
        }
        View view = this.f;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins(0, ((Number) this.v.getValue()).intValue(), 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
        final FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        this.g = new FragmentPagerAdapter(supportFragmentManager) { // from class: X.0Xfq
            public final List<SchoolDetailContentFragment> a;

            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                return this.a.size();
            }

            @Override // androidx.fragment.app.FragmentPagerAdapter
            public final Fragment getItem(int i) {
                return this.a.get(i);
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final CharSequence getPageTitle(int i) {
                return this.a.get(i).c;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(supportFragmentManager);
                Intrinsics.checkNotNullParameter(supportFragmentManager, "fm");
                this.a = CollectionsKt__CollectionsKt.mutableListOf(new SchoolDetailContentFragment());
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getItemPosition(Object obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                if (obj instanceof Fragment) {
                    return CollectionsKt___CollectionsKt.indexOf((List<? extends Object>) this.a, obj);
                }
                return 0;
            }
        };
        C1078400e3n c1078400e3nA4 = a4();
        C858830Xfq c858830Xfq = this.g;
        if (c858830Xfq != null) {
            item = c858830Xfq.getItem(0);
        } else {
            item = null;
        }
        boolean z = item instanceof SchoolDetailContentFragment;
        c1078400e3nA4.getClass();
        ViewPager viewPager2 = this.a;
        if (viewPager2 != null) {
            viewPager2.setAdapter(this.g);
        }
        ViewPager viewPager3 = this.a;
        if (viewPager3 != null) {
            viewPager3.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: X.0e7E
                @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(final int i) {
                    Fragment item2;
                    super.onPageSelected(i);
                    C1078400e3n c1078400e3nA42 = this.a.a4();
                    C858830Xfq c858830Xfq2 = this.a.g;
                    if (c858830Xfq2 != null) {
                        item2 = c858830Xfq2.getItem(i);
                    } else {
                        item2 = null;
                    }
                    boolean z2 = item2 instanceof SchoolDetailContentFragment;
                    c1078400e3nA42.getClass();
                    this.a.getClass();
                    final SchoolDetailActivityV2 schoolDetailActivityV2 = this.a;
                    ViewPager viewPager4 = schoolDetailActivityV2.a;
                    if (viewPager4 != null) {
                        TimonTransmit.android_view_View_postDelayed(viewPager4, new Runnable() { // from class: X.0e7F
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                PagerAdapter adapter2;
                                CharSequence pageTitle2;
                                if (!schoolDetailActivityV2.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.INITIALIZED)) {
                                    return;
                                }
                                ViewPager viewPager5 = schoolDetailActivityV2.a;
                                if (viewPager5 != null && (adapter2 = viewPager5.getAdapter()) != null && (pageTitle2 = adapter2.getPageTitle(i)) != null) {
                                    pageTitle2.toString();
                                }
                                schoolDetailActivityV2.getClass();
                            }
                        }, 500L);
                    }
                }
            });
        }
        SchoolAppbarLayout schoolAppbarLayout = this.e;
        if (schoolAppbarLayout != null) {
            schoolAppbarLayout.setHeightChangeListener(new ALambdaS908S0100000_24(this, 597));
        }
        SchoolAppbarLayout schoolAppbarLayout2 = this.e;
        if (schoolAppbarLayout2 != null) {
            TimonTransmit.android_view_View_post(schoolAppbarLayout2, new Runnable() { // from class: X.0e7H
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SchoolDetailActivityV2 schoolDetailActivityV2 = this.a;
                    SchoolAppbarLayout schoolAppbarLayout3 = schoolDetailActivityV2.e;
                    if (schoolAppbarLayout3 != null) {
                        schoolAppbarLayout3.removeOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) schoolDetailActivityV2.x);
                    }
                    SchoolDetailActivityV2 schoolDetailActivityV22 = this.a;
                    SchoolAppbarLayout schoolAppbarLayout4 = schoolDetailActivityV22.e;
                    if (schoolAppbarLayout4 != null) {
                        schoolAppbarLayout4.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) schoolDetailActivityV22.x);
                    }
                }
            });
        }
        View view2 = this.d;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS42S0100000_4(this, 490));
        }
        C1065250dia.LIZLLL(6, this.j);
        View view3 = this.j;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS42S0100000_4(this, 489));
        }
        TextView textView = this.k;
        if (textView != null) {
            TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.08Fz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int left;
                    Integer numValueOf;
                    SchoolDetailActivityV2 schoolDetailActivityV2 = this.a;
                    TextView textView2 = schoolDetailActivityV2.k;
                    if (textView2 != null) {
                        left = textView2.getLeft();
                    } else {
                        left = 0;
                    }
                    Integer numValueOf2 = Integer.valueOf(left + UnitUtils.dp2px(16.0d));
                    TextView textView3 = this.a.k;
                    if (textView3 != null) {
                        numValueOf = Integer.valueOf(textView3.getTop());
                    } else {
                        numValueOf = null;
                    }
                    schoolDetailActivityV2.p = new Pair<>(numValueOf2, numValueOf);
                }
            });
        }
        View view4 = this.h;
        if (view4 != null) {
            TimonTransmit.android_view_View_post(view4, new Runnable() { // from class: X.0e7G
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Integer numValueOf;
                    int top;
                    SchoolDetailActivityV2 schoolDetailActivityV2 = this.a;
                    View view5 = schoolDetailActivityV2.h;
                    if (view5 != null) {
                        numValueOf = Integer.valueOf(view5.getLeft());
                    } else {
                        numValueOf = null;
                    }
                    View view6 = this.a.h;
                    int top2 = 0;
                    if (view6 != null) {
                        top = view6.getTop();
                    } else {
                        top = 0;
                    }
                    TextView textView2 = this.a.l;
                    if (textView2 != null) {
                        top2 = textView2.getTop();
                    }
                    schoolDetailActivityV2.o = new Pair<>(numValueOf, Integer.valueOf(top + top2));
                }
            });
        }
        d4();
        a4().a.observe(this, new C1362305Es(new ALambdaS908S0100000_24(this, 598)));
        Z3();
        ViewPager viewPager4 = this.a;
        if (viewPager4 != null && (adapter = viewPager4.getAdapter()) != null && (pageTitle = adapter.getPageTitle(0)) != null) {
            pageTitle.toString();
        }
        PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, this, this), CampusDetailPopViewTrigger.LIZ);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SchoolDetailActivityV2.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
