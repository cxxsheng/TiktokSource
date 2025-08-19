package com.ss.android.ugc.aweme.socialnotice.fans;

import X.C110Z;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1272600j71;
import X.C1289380jY5;
import X.C1301950jsM;
import X.C1486205l3;
import X.C19391710n2;
import X.C19394410nT;
import X.C19448610wD;
import X.C985303mS;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS56S0100000_19;
import Y.AConsumerS115S0100000_28;
import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.analysis.Analysis;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.following.fans.FansToolsEntry;
import com.ss.android.ugc.aweme.following.fans.FansToolsNoticeEntry;
import com.ss.android.ugc.aweme.following.fans.IRelationFansToolsService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.setting.SkinResourceManager;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.socialnotice.expriment.FansNoticeRemoveFollowExperiment;
import com.ss.android.ugc.aweme.socialnotice.expriment.NotificationDetailAdaptLargeFontExp;
import com.ss.android.ugc.aweme.socialnotice.expriment.SocialNoticeLargeFontOptExp;
import com.ss.android.ugc.aweme.socialnotice.view.fragment.FansNoticeListFragment;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;

/* loaded from: classes33.dex */
public final class FansDetailActivity extends AmeSSActivity {
    public Map<Integer, View> a = new LinkedHashMap();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 769));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, CameraPositionConfigMaxFrameSize.DEFAULT));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 765));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 764));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 763));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 762));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 767));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 761));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 622));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS869S0100000_38(this, 766));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(703));

    /* renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f12715m = new CompositeDisposable();

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        C1272600j71.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.analysis.AnalysisProvider
    public final Analysis getAnalysis() {
        Analysis analysis = new Analysis();
        analysis.setLabelName("fans");
        return analysis;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparent(this);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() throws JSONException {
        super.onPause();
        String strLIZIZ = C110Z.LIZIZ(0);
        if (strLIZIZ != null) {
            C1289380jY5.LJFF(1, "message", strLIZIZ, null);
        }
        PlatformAbility.LIZIZ.getHunter().LJIIIIZZ().LIZ("im_chat_cell_page_disappear", new ALambdaS869S0100000_38(this, 770), false);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        PlatformAbility.LIZIZ.getHunter().LJIIIIZZ().LIZ("im_chat_cell_page_appear", new ALambdaS869S0100000_38(this, 771), false);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.soc.fan2.FansDetailActivity", "com_ss_android_ugc_aweme_socialnotice_fans_FansDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.soc.fan2.FansDetailActivity", "com_ss_android_ugc_aweme_socialnotice_fans_FansDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        String string;
        Bundle extras;
        super.onDestroy();
        CompositeDisposable compositeDisposable = this.f12715m;
        if (!compositeDisposable.isDisposed()) {
            compositeDisposable.dispose();
        }
        ImmersionBar.with(this).destroy();
        if (PlatformAbility.LIZIZ.getFamiliar().LJIIJJI()) {
            Intent intent = getIntent();
            if (intent != null && (extras = intent.getExtras()) != null) {
                string = extras.getString("enter_method");
            } else {
                string = null;
            }
            if (Intrinsics.areEqual(string, "click_message_notification")) {
                overridePendingTransition(R.anim.__res_0x7f010487, R.anim.slide_out_left);
            }
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Bundle bundle2;
        View viewFindViewById;
        Disposable disposableSubscribe;
        Bundle extras;
        String name = FansDetailActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        String string = null;
        if (PlatformAbility.LIZIZ.getFamiliar().LJIIJJI()) {
            Intent intent = getIntent();
            if (intent != null && (extras = intent.getExtras()) != null) {
                string = extras.getString("enter_method");
            }
            if (Intrinsics.areEqual(string, "click_message_notification")) {
                overridePendingTransition(R.anim.slide_in_right, R.anim.__res_0x7f010488);
            }
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d04df);
        ((View) this.c.getValue()).getLayoutParams().height = StatusBarUtils.getStatusBarHeight(this);
        Object value = this.j.getValue();
        getResources().getConfiguration();
        value.getClass();
        IRelationFansToolsService iRelationFansToolsService = C1301950jsM.LIZ;
        if (iRelationFansToolsService.LJIIJ()) {
            View view = (View) this.g.getValue();
            if (view != null) {
                view.setBackground(SkinResourceManager.INSTANCE.getDotBackground(this, R.drawable.__res_0x7f085c2d));
            }
            TextView textView = (TextView) this.f.getValue();
            if (textView != null) {
                textView.setVisibility(0);
                textView.setText(getString(R.string.__res_0x7f110b3d));
                Observable<Boolean> observableLIZJ = iRelationFansToolsService.LIZJ(FansToolsNoticeEntry.IM_FOLLOWER_MESSAGE);
                if (observableLIZJ != null && (disposableSubscribe = observableLIZJ.subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 358), 93))) != null) {
                    this.f12715m.add(disposableSubscribe);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: X.0LZI
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ViewEventTracker.onViewClick(view2);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view2);
                        } else {
                            OperateMonitor.onClick(view2, C0LZI.class.getName());
                            LIZ(this, view2);
                        }
                    }

                    public static void LIZ(C0LZI c0lzi, View view2) {
                        c0lzi.getClass();
                        String simpleName = null;
                        C1301950jsM.LIZ.LJI(FansToolsEntry.MESSAGE_FANS, null, null);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c0lzi.toString());
                                sb.append(',');
                                if (view2 != null) {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.fan2.FansDetailActivity$initFansToolsEntranceView$2$2", "com_ss_android_ugc_aweme_socialnotice_fans_FansDetailActivity$initFansToolsEntranceView$2$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            ImageView imageView = (ImageView) this.h.getValue();
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "message_fans");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_fanstong_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.fans.FansDetailActivity", "com.ss.android.ugc.aweme.socialnotice.fans.FansDetailActivity", "initFansToolsEntranceView", "()V", "0");
        } else {
            if (((Boolean) this.l.getValue()).booleanValue()) {
                View view2 = (View) this.i.getValue();
                if (view2 != null) {
                    ViewExtentionKt.LIZIZ(view2, !((Boolean) FansNoticeRemoveFollowExperiment.LIZ.getValue()).booleanValue());
                }
                View view3 = (View) this.i.getValue();
                if (view3 != null) {
                    ViewExtensionFunctionsKt.onDebounceClick(500L, view3, new ALambdaS903S0100000_19(this, 650));
                }
            }
            ((AppCompatImageView) this.h.getValue()).setImageResource(R.drawable.__res_0x7f085c53);
            ImageView imageView2 = (ImageView) this.h.getValue();
            if (imageView2 != null) {
                imageView2.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS56S0100000_19(this, 76));
            }
            View view4 = (View) this.f.getValue();
            if (view4 != null) {
                view4.setVisibility(8);
            }
        }
        if (((Boolean) this.l.getValue()).booleanValue() && (viewFindViewById = findViewById(R.id.mb8)) != null) {
            ViewExtensionFunctionsKt.updateLayoutSize(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewFindViewById);
        }
        if (SocialNoticeLargeFontOptExp.LIZ()) {
            if (NotificationDetailAdaptLargeFontExp.LIZ()) {
                C19448610wD.LIZLLL((View) this.b.getValue(), 17);
                C19448610wD.LIZLLL((View) this.f.getValue(), 15);
                TextView textView2 = (TextView) this.d.getValue();
                textView2.setMinWidth(C19448610wD.LJFF(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                C19448610wD.LJ(textView2, -1, 20);
                C19448610wD.LIZLLL(textView2, 12);
                C19448610wD.LIZIZ((View) this.e.getValue());
                C19448610wD.LIZIZ((View) this.i.getValue());
                C19448610wD.LIZIZ((View) this.h.getValue());
            }
        } else {
            C19448610wD.LIZJ((View) this.b.getValue(), 17);
            C19448610wD.LIZJ((View) this.f.getValue(), 15);
            C19448610wD.LIZJ((View) this.d.getValue(), 12);
            C19448610wD.LJ((View) this.e.getValue(), 36, 44);
            C19448610wD.LJ((View) this.i.getValue(), 44, 44);
            C19448610wD.LJ((View) this.h.getValue(), 44, 44);
        }
        ((C19394410nT) this.k.getValue()).a.observe(this, new C985303mS(new ALambdaS922S0100000_38(this, 898)));
        ((TextView) this.b.getValue()).setText(C19391710n2.LIZIZ.LJJIIJZLJL().LIZIZ());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.iv_back), new ACListenerS40S0100000_2(this, 4016));
        Intent intent2 = getIntent();
        if (intent2 != null && intent2.getExtras() != null) {
            bundle2 = new Bundle(intent2.getExtras());
        } else {
            bundle2 = new Bundle();
        }
        if (IMProxy.get().getExperimentService().LLIIII()) {
            IMProxy.get().getNavBarService().LIZ(this);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).setBackgroundColor(IMProxy.get().getExperimentService().LLFZ());
            bundle2.putSerializable("modify_back_ground_color", Boolean.TRUE);
        } else {
            C1486205l3.LIZ(this);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("IFansNoticeListFragment");
        if (fragmentFindFragmentByTag == null) {
            fragmentFindFragmentByTag = new FansNoticeListFragment();
            fragmentFindFragmentByTag.setArguments(bundle2);
        }
        fragmentTransactionBeginTransaction.replace(R.id.container, fragmentFindFragmentByTag, "IFansNoticeListFragment");
        fragmentTransactionBeginTransaction.commit();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), FansDetailActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0062  */
    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRequestPermissionsResult(int r12, java.lang.String[] r13, int[] r14) {
        /*
            r11 = this;
            boolean r0 = com.ss.android.ugc.aweme.experiment.LocationStateOptAB.isCacheEnable()
            if (r0 == 0) goto Lb
            java.lang.String r0 = "permission-activity"
            com.ss.android.ugc.aweme.utils.LocationStateHelper.dispatchStateChanged(r0)
        Lb:
            java.lang.String r0 = "permissions"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "grantResults"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            r3 = 102611(0x190d3, float:1.43789E-40)
            r7 = r11
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            r1 = 1
            if (r0 != 0) goto L62
            r0 = 3
            java.lang.Object[] r8 = new java.lang.Object[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r12)
            r2 = 0
            r8[r2] = r0
            r8[r1] = r13
            r0 = 2
            r8[r0] = r14
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L62
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I[Ljava/lang/String;[I)V"
            r10.<init>(r2, r0)
            r0 = 1640726746(0x61cb80da, float:4.6924672E20)
            r10.setHashTokenValue(r0)
            r10.psm = r2
            r4 = 102611(0x190d3, float:1.43789E-40)
            java.lang.String r5 = "com/ss/android/ugc/aweme/base/activity/AmeSSActivity"
            java.lang.String r6 = "onRequestPermissionsResult"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L62
        L5c:
            if (r12 != r1) goto L61
            com.ss.android.ugc.aweme.utils.permission.AwemePermissionUtils.onRequestPermissionsResult(r7, r12, r13, r14)
        L61:
            return
        L62:
            super.onRequestPermissionsResult(r12, r13, r14)
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.fans.FansDetailActivity.onRequestPermissionsResult(int, java.lang.String[], int[]):void");
    }
}
