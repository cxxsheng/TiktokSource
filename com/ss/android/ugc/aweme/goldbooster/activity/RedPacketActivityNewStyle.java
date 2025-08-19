package com.ss.android.ugc.aweme.goldbooster.activity;

import X.C0WHN;
import X.C0WXH;
import X.C1141860fi9;
import X.C1214150hak;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C296760BdP;
import X.C779860Ubl;
import X.C817760Vvn;
import X.C824130WEm;
import X.C824140WEn;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS57S0100000_20;
import Y.AConsumerS107S0100000_20;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.ug.sdk.luckycat.impl.bigredpacket.model.RedPacketModel;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.goldbooster.api.RedPackRequest;
import com.ss.android.ugc.aweme.goldbooster_api.taskpage.core_event.IIncentiveCoreEventService;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.ui.FontType;
import com.ss.android.ugc.aweme.ui.UIExtKt;
import com.ss.android.ugc.aweme.vibrator.ITaskPageVibratorService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS48S0100100_20;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class RedPacketActivityNewStyle extends C0WHN {
    public boolean h;
    public DmtStatusView i;
    public C824140WEn j;
    public long k;
    public Map<Integer, View> b = new LinkedHashMap();
    public Integer c = 2;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 271));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 439));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 440));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 441));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(NitaOptAB.OPEN_ALL));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10320m = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(411));

    @Override // X.C0WHN, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        c4(false);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        Object value = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((IIncentiveCoreEventService) value).notifyBehaviorChange("incentive_system_return");
        Y3("back", "");
        super.onBackPressed();
    }

    @Override // X.C0WHN, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final void Z3() {
        if (isFinishing()) {
            return;
        }
        ALog.d("RedPacketActivityNewStyle", "onRetryClick is called.");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (Math.abs(jElapsedRealtime - this.k) >= PageSessionHandleDelay.DEFAULT) {
            this.k = jElapsedRealtime;
            this.h = true;
            h4();
        }
    }

    public final void d4() {
        if (isFinishing()) {
            return;
        }
        try {
            DmtStatusView dmtStatusView = this.i;
            DmtStatusView dmtStatusView2 = null;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
                dmtStatusView = null;
            }
            if (dmtStatusView.isLoading()) {
                DmtStatusView dmtStatusView3 = this.i;
                if (dmtStatusView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
                } else {
                    dmtStatusView2 = dmtStatusView3;
                }
                dmtStatusView2.reset();
            }
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.act.red13", "pro2didissaf1", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
        }
    }

    public final void h4() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        RedPackRequest.LIZ((String) this.e.getValue(), "new_user_red_envelope_simplified_path").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS48S0100100_20(jCurrentTimeMillis, this, 0), 33), new AConsumerS107S0100000_20((Function1) new ALambdaS48S0100100_20(jCurrentTimeMillis, this, 1), 33));
    }

    @Override // X.C0WHN, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.act.red13", "com_ss_android_ugc_aweme_goldbooster_activity_RedPacketActivityNewStyle_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.go.act.red13", "com_ss_android_ugc_aweme_goldbooster_activity_RedPacketActivityNewStyle_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void X3() {
        int iLIZIZ;
        C824140WEn c824140WEn = this.j;
        String str = "none";
        if (c824140WEn != null) {
            String strLIZJ = c824140WEn.LIZJ();
            if (Intrinsics.areEqual(strLIZJ, "gold")) {
                str = "coin";
            } else if (Intrinsics.areEqual(strLIZJ, "rmb")) {
                str = "cash";
            }
        }
        C824140WEn c824140WEn2 = this.j;
        if (c824140WEn2 != null) {
            iLIZIZ = c824140WEn2.LIZIZ();
        } else {
            iLIZIZ = 0;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("amount", iLIZIZ);
        eventMapBuilderNewBuilder.appendParam("reward_category", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("big_red_packet_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.utils.RedPacketMobHelper", "com.ss.android.ugc.aweme.goldbooster.utils.RedPacketMobHelper", "mobBigRedPacketResult", "(ILjava/lang/String;)V", "0");
    }

    public final JSONObject a4() throws JSONException {
        String strLJIIIIZZ;
        String strLJIIZILJ;
        int iLIZIZ;
        String strLIZJ;
        String strLJIILJJIL;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", this.d.getValue());
        jSONObject.put("is_login", AccountProxyService.userService().isLogin() ? 1 : 0);
        jSONObject.put("red_packet_style", this.g.getValue());
        C824140WEn c824140WEn = this.j;
        String str = "";
        if (c824140WEn == null || (strLJIIIIZZ = c824140WEn.LJIIIIZZ()) == null) {
            strLJIIIIZZ = "";
        }
        jSONObject.put("button_text", strLJIIIIZZ);
        C824140WEn c824140WEn2 = this.j;
        if (c824140WEn2 == null || (strLJIIZILJ = c824140WEn2.LJIIZILJ()) == null) {
            strLJIIZILJ = "";
        }
        jSONObject.put(MiPushMessage.KEY_TITLE, strLJIIZILJ);
        C824140WEn c824140WEn3 = this.j;
        if (c824140WEn3 != null && (strLJIILJJIL = c824140WEn3.LJIILJJIL()) != null) {
            str = strLJIILJJIL;
        }
        jSONObject.put("sub_title", str);
        C824140WEn c824140WEn4 = this.j;
        if (c824140WEn4 != null) {
            iLIZIZ = c824140WEn4.LIZIZ();
        } else {
            iLIZIZ = 0;
        }
        jSONObject.put("reward_amount", iLIZIZ);
        C824140WEn c824140WEn5 = this.j;
        if (c824140WEn5 != null) {
            strLIZJ = c824140WEn5.LIZJ();
        } else {
            strLIZJ = null;
        }
        jSONObject.put("reward_type", C1141860fi9.LIZ(strLIZJ));
        jSONObject.put("is_first_launch", Feed0VVManagerUtils.isFirstInstallAndFirstLaunch().booleanValue() ? 1 : 0);
        return jSONObject;
    }

    public final void j4() {
        String strLJIIZILJ;
        String strLJIILJJIL;
        Integer num = this.c;
        if (num != null) {
            if (num.intValue() == 1) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(_$_findCachedViewById(R.id.vr__res_0x7f0a8ea9), "scaleX", 1.2f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(_$_findCachedViewById(R.id.vr__res_0x7f0a8ea9), "scaleY", 1.2f, 1.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                animatorSet.setDuration(250L);
                animatorSet.start();
                C824140WEn c824140WEn = this.j;
                if (c824140WEn != null) {
                    _$_findCachedViewById(R.id.e5a).setVisibility(8);
                    _$_findCachedViewById(R.id.e43).setVisibility(8);
                    _$_findCachedViewById(R.id.e4l).setVisibility(0);
                    _$_findCachedViewById(R.id.r_u_res_0x7f0a78e8).setVisibility(8);
                    _$_findCachedViewById(R.id.hvm).setVisibility(8);
                    ((TextView) _$_findCachedViewById(R.id._3fq_res_0x7f0abf3e)).setText(c824140WEn.LJIIZILJ());
                    ((TextView) _$_findCachedViewById(R.id._3b__res_0x7f0abeb3)).setText(c824140WEn.LJIILJJIL());
                    ((TextView) _$_findCachedViewById(R.id.vr7)).setText(c824140WEn.LJIIIIZZ());
                    _$_findCachedViewById(R.id.vsq).setVisibility(8);
                    _$_findCachedViewById(R.id.vr7).setVisibility(0);
                    _$_findCachedViewById(R.id._2ah_res_0x7f0ab81e).setVisibility(0);
                    if (C824130WEm.LIZ(c824140WEn)) {
                        ((TextView) _$_findCachedViewById(R.id._1q1_res_0x7f0ab46e)).setText(C817760Vvn.LJFF(R.string.__res_0x7f113738));
                        _$_findCachedViewById(R.id._2ah_res_0x7f0ab81e).setVisibility(8);
                        ((TextView) _$_findCachedViewById(R.id._1qu_res_0x7f0ab467)).setText(String.valueOf(c824140WEn.LIZIZ()));
                    } else {
                        ((TextView) _$_findCachedViewById(R.id._1q1_res_0x7f0ab46e)).setText(C817760Vvn.LJFF(R.string.__res_0x7f113754));
                        ((TextView) _$_findCachedViewById(R.id._1qu_res_0x7f0ab467)).setText(RedPacketModel.getFormatPrice(c824140WEn.LIZIZ()));
                    }
                    TextView textView = (TextView) _$_findCachedViewById(R.id._1qu_res_0x7f0ab467);
                    Typeface typefaceLIZLLL = UIExtKt.LIZLLL(FontType.DOUYIN_NUMBER_EXTRA_BOLD.getFontName());
                    if (typefaceLIZLLL == null) {
                        typefaceLIZLLL = Typeface.DEFAULT;
                    }
                    textView.setTypeface(typefaceLIZLLL);
                }
            } else {
                String strLJIIIIZZ = null;
                if (num != null) {
                    if (num.intValue() == 0) {
                        _$_findCachedViewById(R.id.e5a).setVisibility(0);
                        _$_findCachedViewById(R.id.e4l).setVisibility(8);
                        _$_findCachedViewById(R.id.e43).setVisibility(8);
                        _$_findCachedViewById(R.id.r_u_res_0x7f0a78e8).setVisibility(8);
                        _$_findCachedViewById(R.id.hvm).setVisibility(8);
                        TextView textView2 = (TextView) _$_findCachedViewById(R.id._3fu_res_0x7f0abf42);
                        C824140WEn c824140WEn2 = this.j;
                        if (c824140WEn2 != null) {
                            strLJIIZILJ = c824140WEn2.LJIIZILJ();
                        } else {
                            strLJIIZILJ = null;
                        }
                        textView2.setText(strLJIIZILJ);
                        TextView textView3 = (TextView) _$_findCachedViewById(R.id._3b__res_0x7f0abeb5);
                        C824140WEn c824140WEn3 = this.j;
                        if (c824140WEn3 != null) {
                            strLJIILJJIL = c824140WEn3.LJIILJJIL();
                        } else {
                            strLJIILJJIL = null;
                        }
                        textView3.setText(strLJIILJJIL);
                        TextView textView4 = (TextView) _$_findCachedViewById(R.id.vr7);
                        C824140WEn c824140WEn4 = this.j;
                        if (c824140WEn4 != null) {
                            strLJIIIIZZ = c824140WEn4.LJIIIIZZ();
                        }
                        textView4.setText(strLJIIIIZZ);
                        _$_findCachedViewById(R.id.vsq).setVisibility(8);
                        _$_findCachedViewById(R.id.vr7).setVisibility(0);
                    } else if (num.intValue() == 2) {
                        Integer num2 = (Integer) this.f.getValue();
                        if (num2 != null && num2.intValue() == 1) {
                            _$_findCachedViewById(R.id.e5a).setVisibility(8);
                            _$_findCachedViewById(R.id.e4l).setVisibility(8);
                            _$_findCachedViewById(R.id.e43).setVisibility(8);
                            _$_findCachedViewById(R.id.r_u_res_0x7f0a78e8).setVisibility(8);
                            _$_findCachedViewById(R.id.hvm).setVisibility(0);
                            _$_findCachedViewById(R.id.vss).setVisibility(8);
                            _$_findCachedViewById(R.id.vsr).setVisibility(0);
                            _$_findCachedViewById(R.id.vst).setVisibility(0);
                            ((TextView) _$_findCachedViewById(R.id.vst)).setText(getString(R.string.__res_0x7f113752));
                            _$_findCachedViewById(R.id._2ah_res_0x7f0ab81e).setVisibility(0);
                            _$_findCachedViewById(R.id.vr7).setVisibility(0);
                        } else {
                            _$_findCachedViewById(R.id.e5a).setVisibility(8);
                            _$_findCachedViewById(R.id.e4l).setVisibility(8);
                            _$_findCachedViewById(R.id.e43).setVisibility(0);
                            _$_findCachedViewById(R.id.r_u_res_0x7f0a78e8).setVisibility(8);
                            _$_findCachedViewById(R.id.hvm).setVisibility(8);
                            _$_findCachedViewById(R.id.vsq).setVisibility(0);
                            _$_findCachedViewById(R.id.vr7).setVisibility(8);
                        }
                    } else if (num.intValue() == 3) {
                        _$_findCachedViewById(R.id.e5a).setVisibility(8);
                        _$_findCachedViewById(R.id.e4l).setVisibility(8);
                        _$_findCachedViewById(R.id.e43).setVisibility(8);
                        _$_findCachedViewById(R.id.r_u_res_0x7f0a78e8).setVisibility(0);
                        _$_findCachedViewById(R.id.hvm).setVisibility(8);
                        C824140WEn c824140WEn5 = this.j;
                        if (c824140WEn5 != null) {
                            _$_findCachedViewById(R.id.vti).setVisibility(0);
                            _$_findCachedViewById(R.id._243_res_0x7f0abcef).setVisibility(0);
                            if (c824140WEn5.LIZIZ() > 0) {
                                _$_findCachedViewById(R.id.vs5).setVisibility(0);
                                if (C824130WEm.LIZ(c824140WEn5)) {
                                    ((TextView) _$_findCachedViewById(R.id.vs7)).setText(C817760Vvn.LJFF(R.string.__res_0x7f113738));
                                    _$_findCachedViewById(R.id._2ah_res_0x7f0ab81e).setVisibility(8);
                                    ((TextView) _$_findCachedViewById(R.id.vs6)).setText(String.valueOf(c824140WEn5.LIZIZ()));
                                } else {
                                    ((TextView) _$_findCachedViewById(R.id.vs7)).setText(C817760Vvn.LJFF(R.string.__res_0x7f113754));
                                    ((TextView) _$_findCachedViewById(R.id.vs6)).setText(RedPacketModel.getFormatPrice(c824140WEn5.LIZIZ()));
                                    _$_findCachedViewById(R.id._2ah_res_0x7f0ab81e).setVisibility(0);
                                }
                            } else {
                                _$_findCachedViewById(R.id.vs5).setVisibility(4);
                            }
                        }
                        _$_findCachedViewById(R.id.vr7).setVisibility(0);
                        TextView textView5 = (TextView) _$_findCachedViewById(R.id.vr7);
                        C824140WEn c824140WEn6 = this.j;
                        if (c824140WEn6 != null) {
                            strLJIIIIZZ = c824140WEn6.LJIIIIZZ();
                        }
                        textView5.setText(strLJIIIIZZ);
                        _$_findCachedViewById(R.id.vsq).setVisibility(8);
                    }
                }
            }
        }
        X3();
    }

    public final View _$_findCachedViewById(int i) {
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        View viewFindViewById = this.b.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.b.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    public final void c4(boolean z) {
        C296760BdP c296760BdP = new C296760BdP(new Pair("login_task_page", Boolean.valueOf(z)), new Pair("big_red_packet_result_page", Boolean.valueOf(z)));
        Object value = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((IIncentiveCoreEventService) value).notifyEventChange(c296760BdP);
    }

    @Override // X.C0WHN, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int iValueOf;
        Bundle extras;
        String string;
        String name = RedPacketActivityNewStyle.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d14ac);
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.uje);
        this.i = dmtStatusView;
        C824140WEn c824140WEn = null;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
            dmtStatusView = null;
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(UGFileUtilsKt.getContext());
        int i = 0;
        builderCreateDefaultBuilder.setColorMode(0);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        DmtStatusView dmtStatusView2 = this.i;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
            dmtStatusView2 = null;
        }
        dmtStatusView2.showLoading();
        Integer num = (Integer) this.f.getValue();
        if (num != null && num.intValue() == 2) {
            ((ImageView) _$_findCachedViewById(R.id.j3_)).setVisibility(0);
            ((ImageView) _$_findCachedViewById(R.id.j3__res_0x7f0a448d)).setVisibility(8);
            ((ImageView) _$_findCachedViewById(R.id.lmg)).setVisibility(8);
            _$_findCachedViewById(R.id.vr7).setBackgroundResource(R.drawable.__res_0x7f0822e6);
            ((TextView) _$_findCachedViewById(R.id.vs6)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060d56));
        } else {
            ((ImageView) _$_findCachedViewById(R.id.j3_)).setVisibility(8);
            ((ImageView) _$_findCachedViewById(R.id.j3__res_0x7f0a448d)).setVisibility(0);
            ((ImageView) _$_findCachedViewById(R.id.lmg)).setVisibility(0);
            _$_findCachedViewById(R.id.vr7).setBackgroundResource(R.drawable.__res_0x7f0822e5);
            C1214150hak.LJIIIIZZ(_$_findCachedViewById(R.id.vr__res_0x7f0a8ea9), DuxUnitExtensionKt.dp2px(76));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.vsq), new ACListenerS40S0100000_2(this, 2282));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.vsr), new ACListenerS40S0100000_2(this, 2283));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.i6p), new ACListenerS40S0100000_2(this, 2284));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.vr7), new ACListenerS57S0100000_20(this, 123));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._2ah_res_0x7f0ab81e), new ACListenerS57S0100000_20(this, 124));
        Intent intent = getIntent();
        String str = "";
        if (intent != null && (extras = intent.getExtras()) != null && (string = extras.getString("ket_data_from_done_red_pack", "")) != null) {
            str = string;
        }
        try {
            c824140WEn = (C824140WEn) C0WXH.LIZ(str, C824140WEn.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.act.red13", "suidfint2", "java/lang/Throwable", ProfileManager.VERSION);
            C779860Ubl.LIZIZ("RedPacketActivityNewStyle", "suitDataFromIntent e:" + th);
        }
        if (c824140WEn != null) {
            this.j = c824140WEn;
            if (c824140WEn.LJIILIIL() == 0) {
                iValueOf = 3;
            } else {
                if (c824140WEn.LIZIZ() > 0) {
                    i = 1;
                }
                iValueOf = Integer.valueOf(i);
            }
            this.c = iValueOf;
            j4();
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("receive_red_packet_show", a4(), "com.ss.android.ugc.aweme.goldbooster.activity.RedPacketActivityNewStyle", "com.ss.android.ugc.aweme.goldbooster.activity.RedPacketActivityNewStyle", "doOnReceiveRedPacketShowEvent", "()V", "0");
            ((ITaskPageVibratorService) this.f10320m.getValue()).tryPlayContinuousWithDuration("login_success", c824140WEn.LJIILLIIL());
            d4();
        } else {
            h4();
        }
        c4(true);
    }

    public final void Y3(String str, String str2) {
        JSONObject jSONObjectA4 = a4();
        jSONObjectA4.put("click_position", str);
        if (str2 == null) {
            str2 = "";
        }
        jSONObjectA4.put("landing_url", str2);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("receive_red_packet_click", jSONObjectA4, "com.ss.android.ugc.aweme.goldbooster.activity.RedPacketActivityNewStyle", "com.ss.android.ugc.aweme.goldbooster.activity.RedPacketActivityNewStyle", "doOnReceiveRedPacketClickEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), RedPacketActivityNewStyle.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
