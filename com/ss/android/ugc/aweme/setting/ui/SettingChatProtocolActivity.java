package com.ss.android.ugc.aweme.setting.ui;

import X.AbstractC2251971CyO;
import X.C05KV;
import X.C0HDD;
import X.C0W1G;
import X.C0W5M;
import X.C0W60;
import X.C0W6B;
import X.C0W6G;
import X.C0XE4;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1464905hc;
import X.C15IU;
import X.C19270310Kk;
import X.C194921117s;
import X.C20639315im;
import X.C2244551CmQ;
import X.C2251981CyP;
import X.C2251991CyQ;
import X.C776902tw;
import X.C855730Xaq;
import X.InterfaceC1825850xVM;
import X.InterfaceC2252021CyT;
import X.InterfaceC821540W4n;
import Y.ACListenerS0S1200000_2;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS4S0300000_2;
import Y.AConsumerS135S0100000_48;
import Y.AConsumerS34S0110000_42;
import Y.ADListenerS441S0200000_48;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xrsdk.api.ab.IXrtcAbService;
import com.bytedance.android.xrsdk.api.sdk.IXrRingToneService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.IMSettingPigeonDialogController;
import com.ss.android.ugc.aweme.im.IMSettingPigeonSwitchStatus;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.INotificationManager;
import com.ss.android.ugc.aweme.im.service.experiment.ImPushOrVibrateExperiment;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.tickle.IMTickleSettingPageController;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.ab.IMOfflinePushShowDetailAb;
import com.ss.android.ugc.aweme.setting.ab.IMSetReadState;
import com.ss.android.ugc.aweme.setting.serverpush.api.PushSettingsApiManager;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.setting.ui.SettingChatProtocolActivity;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS123S0101000_19;
import kotlin.jvm.internal.ALambdaS158S0110000_48;
import kotlin.jvm.internal.ALambdaS18S0120000_19;
import kotlin.jvm.internal.ALambdaS225S0300000_2;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS83S0400000_2;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes44.dex */
public final class SettingChatProtocolActivity extends C0XE4 implements C0W5M, C0W6B, View.OnClickListener {
    public static final /* synthetic */ int o = 0;
    public InterfaceC1825850xVM b;
    public DoubleColorBallAnimationView i;
    public final C2251981CyP l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12304m;
    public final Lazy n;
    public Map<Integer, View> a = new LinkedHashMap();
    public final MutableLiveData<Boolean> c = new MutableLiveData<>();
    public final MutableLiveData<Boolean> d = new MutableLiveData<>();
    public final MutableLiveData<Boolean> e = new MutableLiveData<>();
    public final MutableLiveData<Boolean> f = new MutableLiveData<>();
    public final List<String> g = new ArrayList();
    public final Map<String, Boolean> h = new LinkedHashMap();
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 567));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 566));

    public final boolean X3() {
        if (C0HDD.LIZJ(this)) {
            return true;
        }
        C15IU.LJ(this, true);
        return false;
    }

    @Override // X.C0W6B
    public final void onChangeSuccess() {
        ((C2244551CmQ) this.j.getValue()).sendRequest(new Object[0]);
    }

    @Override // X.C0XE4
    public final int getLayout() {
        if (IMProxy.get().getShootPublishShare().LJII()) {
            return R.layout.__res_0x7f0d327e;
        }
        return R.layout.__res_0x7f0d327d;
    }

    @Override // X.C0W6B
    public final void onChangeFailed() {
        DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116154).show();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        Hive.INSTANCE.getClass();
        IXrRingToneService iXrRingToneService = (IXrRingToneService) Hive.LIZIZ(IXrRingToneService.class);
        if (iXrRingToneService != null) {
            iXrRingToneService.LIZLLL(this);
        }
        ImmersionBar.with(this).destroy();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtil.setStatusBarColor(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary));
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    public final void Z3() {
        int iLJJJLL;
        IExternalExperimentService experimentService;
        Ref.IntRef intRef = new Ref.IntRef();
        IMSetReadState iMSetReadState = IMSetReadState.a;
        IIMService iIMService = (IIMService) IMSetReadState.b.getValue();
        if (iIMService != null && (experimentService = iIMService.getExperimentService()) != null) {
            iLJJJLL = experimentService.LJJJLL();
        } else {
            iLJJJLL = 0;
        }
        intRef.element = iLJJJLL;
        a4(intRef, this, iLJJJLL, null);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.zph);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS4S0300000_2(view_$_findCachedViewById, this, intRef, 145));
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        IXrRingToneService iXrRingToneService;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        InterfaceC1825850xVM interfaceC1825850xVM = this.b;
        if (interfaceC1825850xVM != null) {
            this.b = null;
            Hive.INSTANCE.getClass();
            IXrtcAbService iXrtcAbService = (IXrtcAbService) Hive.LIZIZ(IXrtcAbService.class);
            if (iXrtcAbService != null && iXrtcAbService.LIZ() && (iXrRingToneService = (IXrRingToneService) Hive.LIZIZ(IXrRingToneService.class)) != null) {
                iXrRingToneService.LIZ(this, interfaceC1825850xVM);
            }
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.set24", "com_ss_android_ugc_aweme_setting_ui_SettingChatProtocolActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.ui.set24", "com_ss_android_ugc_aweme_setting_ui_SettingChatProtocolActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.1CyR] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.1CyP] */
    public SettingChatProtocolActivity() {
        final ?? r0 = new InterfaceC2252021CyT() { // from class: X.1CyR
            @Override // X.InterfaceC2252021CyT
            public final void LIZIZ() throws Resources.NotFoundException {
                this.LIZ.n4();
            }

            @Override // X.InterfaceC2252021CyT
            public final void LIZ(int i, String tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                ((C2244551CmQ) this.LIZ.k.getValue()).sendRequest(tag, Integer.valueOf(i));
            }
        };
        this.l = new AbstractC2251971CyO(r0) { // from class: X.1CyP
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(r0);
                Intrinsics.checkNotNullParameter(r0, "host");
            }

            @Override // X.AbstractC2251971CyO
            public final void LIZ(String tag, boolean z) {
                String str;
                Intrinsics.checkNotNullParameter(tag, "tag");
                this.LIZ.LIZ(z ? 1 : 0, tag);
                INotificationManager iNotificationManagerLIZ = NotificationManager.LIZ();
                if (Intrinsics.areEqual(tag, "im_push")) {
                    iNotificationManagerLIZ.LJIJ(Integer.valueOf(z ? 1 : 0));
                }
                if (Intrinsics.areEqual(tag, "im_msg_detail")) {
                    C0W6G.LIZ.getClass();
                    C0W6G.LIZ("message_setting", z);
                    return;
                }
                if (z) {
                    str = "on";
                } else {
                    str = "off";
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("label", tag);
                eventMapBuilderNewBuilder.appendParam("to_status", str);
                eventMapBuilderNewBuilder.appendParam("enter_from", "message_setting");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_switch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.IMAbsSettingPageController", "com.ss.android.ugc.aweme.im.IMAbsSettingPageController", "mobNotificationSwitch", "(Ljava/lang/String;Ljava/lang/String;Z)V", "0");
            }
        };
        this.f12304m = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 508));
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(584));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        String stringExtra;
        if (IMProxy.get().getExperimentService().LJJL() && !IMProxy.get().isImReduction()) {
            Intent intent = getIntent();
            if (intent != null) {
                stringExtra = intent.getStringExtra("enter_from");
            } else {
                stringExtra = null;
            }
            IMProxy.get().getExperimentService().LJIILIIL();
            if (TextUtils.equals(stringExtra, "sendMsgNlTips")) {
                CommonItemView commonItemView = (CommonItemView) _$_findCachedViewById(R.id.zrj);
                Intent intent2 = new Intent();
                IMProxy.get().getExperimentService().LLIFFJFJJ();
                intent2.putExtra("key_enable_send_msg_nl", commonItemView.LJIIIZ());
                setResult(-1, intent2);
            }
        }
        super.onBackPressed();
    }

    public final void n4() throws Resources.NotFoundException {
        int i;
        boolean z;
        int size;
        String string;
        getClass();
        if (AbstractC2251971CyO.LIZJ()) {
            C2251981CyP c2251981CyP = this.l;
            c2251981CyP.getClass();
            Integer value = c2251981CyP.LJ("im_push").LJ.getValue();
            if (value != null && value.intValue() == 1) {
                z = true;
            } else {
                z = false;
            }
            C2251991CyQ c2251991CyQ = null;
            int i2 = 0;
            for (Map.Entry<String, C2251991CyQ> entry : c2251981CyP.LIZIZ.entrySet()) {
                String key = entry.getKey();
                C2251991CyQ value2 = entry.getValue();
                if (value2.LIZ() && (z || (!Intrinsics.areEqual(key, "im_msg_detail") && !Intrinsics.areEqual(key, "im_push_vibrate_mode")))) {
                    i2++;
                    c2251991CyQ = value2;
                }
            }
            if (c2251981CyP.LIZIZ.get("im_msg_detail") != null && !z) {
                size = c2251981CyP.LIZIZ.size() - 1;
            } else {
                size = c2251981CyP.LIZIZ.size();
            }
            if (i2 == size) {
                string = getString(R.string.__res_0x7f117ebb);
            } else if (i2 == 0) {
                string = getString(R.string.__res_0x7f117eca);
            } else if (i2 == 1) {
                Intrinsics.checkNotNull(c2251991CyQ);
                string = c2251991CyQ.LIZ;
            } else {
                string = getString(R.string.__res_0x7f117ec9);
            }
            Intrinsics.checkNotNull(string);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("desc is ");
            sb.append(string);
            IMLog.i(StringBuilderCache.release(sb));
            if (!TextUtils.isEmpty(string)) {
                ((CommonItemView) _$_findCachedViewById(R.id.mcl)).setRightText(string);
                return;
            }
            return;
        }
        int size2 = ((ArrayList) this.g).size();
        if (size2 < 1) {
            return;
        }
        int iIndexOf = ((ArrayList) this.g).indexOf("im_msg_detail");
        int iIndexOf2 = ((ArrayList) this.g).indexOf("im_push_vibrate_mode");
        Object obj = ((LinkedHashMap) this.h).get("im_push");
        Iterator it = ((ArrayList) this.g).iterator();
        int i3 = -1;
        int i4 = 0;
        int i5 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Object obj2 = ((LinkedHashMap) this.h).get(next);
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(obj2, bool) && (Intrinsics.areEqual(obj, bool) || (i5 != iIndexOf && i5 != iIndexOf2))) {
                i4++;
                i3 = i5;
            }
            i5 = i6;
        }
        if (i4 == size2) {
            ((CommonItemView) _$_findCachedViewById(R.id.mcl)).setRightText(getString(R.string.__res_0x7f117ebb));
            return;
        }
        if (i4 == 0) {
            ((CommonItemView) _$_findCachedViewById(R.id.mcl)).setRightText(getString(R.string.__res_0x7f117eca));
            return;
        }
        if (i4 == 1) {
            Resources resources = getResources();
            if (C776902tw.LIZ) {
                if (!IMProxy.get().isImReduction() && ((Number) ImPushOrVibrateExperiment.LIZ.getValue()).intValue() == 1) {
                    i = R.array.__res_0x7f03003d;
                } else {
                    i = R.array.__res_0x7f03003e;
                }
            } else {
                i = R.array.__res_0x7f03003c;
            }
            String[] stringArray = resources.getStringArray(i);
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            ((CommonItemView) _$_findCachedViewById(R.id.mcl)).setRightText(stringArray[i3]);
            return;
        }
        ((CommonItemView) _$_findCachedViewById(R.id.mcl)).setRightText(getString(R.string.__res_0x7f117ec9));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Y3(this, view);
        } else {
            OperateMonitor.onClick(view, SettingChatProtocolActivity.class.getName());
            Y3(this, view);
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

    @Deprecated(message = "see IMSettingPageController")
    public final void j4(boolean z) {
        boolean z2 = !z;
        NotificationManager.LIZ().LJIJ(Integer.valueOf(z2 ? 1 : 0));
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        publishSubjectCreate.debounce(400L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS34S0110000_42(this, z2, 0));
        publishSubjectCreate.onNext(_$_findCachedViewById(R.id.zpf));
        c4("im_push", z2);
    }

    @Deprecated(message = "see IMSettingPageController")
    public final void k4(boolean z) {
        boolean z2 = !z;
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        publishSubjectCreate.debounce(400L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS34S0110000_42(this, z2, 1));
        publishSubjectCreate.onNext(_$_findCachedViewById(R.id.zpc));
        c4("im_voip_push", z2);
    }

    @Deprecated(message = "see IMSettingPageController")
    public final void d4(boolean z) {
        String string = getString(R.string.__res_0x7f117b6a);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        C1464905hc c1464905hc = new C1464905hc(string);
        c1464905hc.LIZIZ = getString(R.string.__res_0x7f117f98);
        c1464905hc.LIZLLL = 0;
        c1464905hc.LJIIJJI = string;
        c1464905hc.LIZJ(R.drawable.__res_0x7f085858);
        c1464905hc.LJIIIZ = z;
        c1464905hc.LJII = AFLambdaS401S0000000_42.get$arr$(106);
        c1464905hc.LJI = new ALambdaS932S0100000_48(this, 408);
        C0W1G c0w1gLIZ = c1464905hc.LIZ();
        this.d.observe(this, new C20639315im(new ALambdaS932S0100000_48(c0w1gLIZ, 407)));
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        c0w1gLIZ.showDialog(supportFragmentManager, "tag_voice_call_dialog");
    }

    @Deprecated(message = "see IMSettingPageController")
    public final void h4(boolean z) {
        String string = getString(R.string.__res_0x7f117d61);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        C1464905hc c1464905hc = new C1464905hc(string);
        c1464905hc.LIZIZ = getString(R.string.__res_0x7f117e53);
        c1464905hc.LIZLLL = 0;
        c1464905hc.LJIIJJI = string;
        c1464905hc.LIZJ(R.drawable.__res_0x7f08585f);
        c1464905hc.LJIIIZ = z;
        c1464905hc.LJII = AFLambdaS401S0000000_42.get$arr$(107);
        c1464905hc.LJI = new ALambdaS932S0100000_48(this, 410);
        C0W1G c0w1gLIZ = c1464905hc.LIZ();
        this.c.observe(this, new C20639315im(new ALambdaS932S0100000_48(c0w1gLIZ, 409)));
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        c0w1gLIZ.showDialog(supportFragmentManager, "tag_im_message_dialog");
    }

    public final void l4(int i) {
        if (i == IMSettingPigeonSwitchStatus.HIDE.getValue()) {
            _$_findCachedViewById(R.id.lbz).setVisibility(8);
            _$_findCachedViewById(R.id.lb0).setVisibility(8);
            _$_findCachedViewById(R.id.zpj).setVisibility(8);
        } else {
            if (i == IMSettingPigeonSwitchStatus.OPEN.getValue()) {
                _$_findCachedViewById(R.id.lbz).setVisibility(0);
                _$_findCachedViewById(R.id.lb0).setVisibility(0);
                CommonItemView commonItemView = (CommonItemView) _$_findCachedViewById(R.id.zpj);
                commonItemView.setVisibility(0);
                commonItemView.setRightText(getString(R.string.__res_0x7f117d07));
                return;
            }
            if (i != IMSettingPigeonSwitchStatus.CLOSE.getValue()) {
                return;
            }
            _$_findCachedViewById(R.id.lbz).setVisibility(0);
            _$_findCachedViewById(R.id.lb0).setVisibility(0);
            CommonItemView commonItemView2 = (CommonItemView) _$_findCachedViewById(R.id.zpj);
            commonItemView2.setVisibility(0);
            commonItemView2.setRightText(getString(R.string.__res_0x7f117d06));
        }
    }

    @Override // X.C0W5M
    public final void onFailed(Exception exc) {
        InterfaceC821540W4n spService;
        try {
            DmtToast.makeNegativeToast(this, R.string.__res_0x7f117d7f).show();
            int iLJIIL = 0;
            IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
            if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (spService = iIMServiceCreateIIMServicebyMonsterPlugin.getSpService()) != null) {
                iLJIIL = spService.LJIIL();
            }
            IMSetReadState iMSetReadState = IMSetReadState.a;
            if (((Boolean) IMSetReadState.c.getValue()).booleanValue()) {
                iMSetReadState.LIZ(iLJIIL, -1L);
                Z3();
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.set24", "ofai", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.C0W5M
    public final void onSuccess(PushSettings pushSettings) throws Resources.NotFoundException {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i;
        int i2;
        int i3;
        int iLLJL;
        boolean z7;
        boolean z8;
        InterfaceC821540W4n spService;
        boolean z9;
        int i4 = pushSettings.R6;
        IMSetReadState iMSetReadState = IMSetReadState.a;
        if (((Boolean) IMSetReadState.c.getValue()).booleanValue()) {
            iMSetReadState.LIZ(i4, -1L);
            Z3();
        }
        l4(pushSettings.LLJLLIL());
        IMSettingPigeonDialogController iMSettingPigeonDialogController = (IMSettingPigeonDialogController) this.f12304m.getValue();
        int iLLJLLIL = pushSettings.LLJLLIL();
        iMSettingPigeonDialogController.LIZIZ.set(iLLJLLIL);
        C855730Xaq c855730Xaq = C855730Xaq.LIZJ;
        c855730Xaq.LIZLLL(iLLJLLIL, "im_to_pigeon_switch");
        getClass();
        int i5 = 0;
        if (AbstractC2251971CyO.LIZJ()) {
            LIZLLL(this, pushSettings);
        } else {
            if (pushSettings.LLJL() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (pushSettings.LLJZIJLIL() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            ((CommonItemView) _$_findCachedViewById(R.id.zpf)).setChecked(z);
            ((CommonItemView) _$_findCachedViewById(R.id.zpc)).setChecked(z2);
            CommonItemView commonItemView = (CommonItemView) _$_findCachedViewById(R.id.zpe);
            if (pushSettings.LLJZ() == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            commonItemView.setChecked(z3);
            if (!PlatformAbility.LIZIZ.getAccount().LJI()) {
                this.h.put("im_voip_push", Boolean.valueOf(z2));
            }
            this.h.put("im_push", Boolean.valueOf(z));
            Map<String, Boolean> map = this.h;
            if (pushSettings.LLJZ() == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            map.put("im_push_vibrate_mode", Boolean.valueOf(z4));
            this.c.setValue(Boolean.valueOf(z));
            this.d.setValue(Boolean.valueOf(z2));
            c855730Xaq.LIZLLL(pushSettings.LLJL(), "im_msg_notification");
            c855730Xaq.LIZLLL(pushSettings.LLJZIJLIL(), "voice_call_notification");
            c855730Xaq.LIZLLL(pushSettings.LLJZ(), "im_push_vibrate_mode");
        }
        n4();
        CommonItemView commonItemView2 = (CommonItemView) _$_findCachedViewById(R.id.mch);
        if (pushSettings.LLJJI() == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        commonItemView2.setChecked(z5);
        if (pushSettings.J4 == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        boolean zLJII = IMProxy.get().getShootPublishShare().LJII();
        if (zLJII) {
            NoticeSessionUtilsKt.runOnMain(this, new ALambdaS18S0120000_19(this, zLJII, z6, 1));
        }
        IIMService iIMService = IMProxy.get();
        if (iIMService != null && (spService = iIMService.getSpService()) != null) {
            if (pushSettings.J4 == 1) {
                z9 = true;
            } else {
                z9 = false;
            }
            spService.LJIIIIZZ(z9);
        }
        getClass();
        if (!AbstractC2251971CyO.LIZJ()) {
            C0W6G c0w6g = C0W6G.LIZ;
            if (pushSettings.LLJL() == 1 && pushSettings.LLLZ() != 0) {
                z8 = true;
            } else {
                z8 = false;
            }
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.zpg);
            c0w6g.getClass();
            C0W6G.LIZIZ(z8, view_$_findCachedViewById);
        }
        INotificationManager iNotificationManagerLIZ = NotificationManager.LIZ();
        if (iNotificationManagerLIZ != null) {
            if (pushSettings.LLZZ() == 0) {
                i = 0;
            } else {
                i = 1;
            }
            iNotificationManagerLIZ.LJJJI(Integer.valueOf(i));
            if (pushSettings.q() <= 1 && pushSettings.LLLLIL() != 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            iNotificationManagerLIZ.LJIL(Integer.valueOf(i2));
            getClass();
            if (!AbstractC2251971CyO.LIZJ()) {
                if (pushSettings.q() > 1) {
                    iLLJL = 0;
                } else {
                    iLLJL = pushSettings.LLJL();
                }
                iNotificationManagerLIZ.LJJIJIIJI(Integer.valueOf(iLLJL));
                if (pushSettings.LLJZ() == 1) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                iNotificationManagerLIZ.LJJIIZI(z7);
            }
            if (pushSettings.LLLZ() == 0) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            iNotificationManagerLIZ.LJIIJJI(Integer.valueOf(i3));
            if (pushSettings.LLJIJIL() != 0) {
                i5 = 1;
            }
            iNotificationManagerLIZ.LJJJJIZL(Integer.valueOf(i5));
            iNotificationManagerLIZ.LJIILL(Integer.valueOf(pushSettings.LLJJI()));
            iNotificationManagerLIZ.LJJIJIIJIL();
        }
        IMTickleSettingPageController iMTickleSettingPageController = (IMTickleSettingPageController) this.n.getValue();
        if (iMTickleSettingPageController != null) {
            ((C0W60) iMTickleSettingPageController.LIZ).LIZ(pushSettings, "IMTickleSettingPageController onSuccess");
        }
    }

    public void com_ss_android_ugc_aweme_setting_ui_SettingChatProtocolActivity__onClick$___twin___(View view) throws Throwable {
        CommonItemView commonItemView;
        boolean zBooleanValue;
        int i;
        boolean zBooleanValue2;
        ArrayList arrayList;
        String str;
        final CommonItemView commonItemView2;
        if (view == null) {
            return;
        }
        int id = view.getId();
        if (id == R.id.back_btn) {
            onBackBtnClick();
            return;
        }
        if (id == R.id.zpj) {
            IMSettingPigeonDialogController iMSettingPigeonDialogController = (IMSettingPigeonDialogController) this.f12304m.getValue();
            iMSettingPigeonDialogController.getClass();
            SettingPigeonSwitchDialog settingPigeonSwitchDialog = new SettingPigeonSwitchDialog(this, iMSettingPigeonDialogController);
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            IMLog.i("DialogFragmentHelper", "showAllowingStateLoss");
            try {
                Field declaredField = DialogFragment.class.getDeclaredField("mDismissed");
                Intrinsics.checkNotNullExpressionValue(declaredField, "getDeclaredField(...)");
                declaredField.setAccessible(true);
                declaredField.set(settingPigeonSwitchDialog, Boolean.FALSE);
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ut.dia8", "sall1sta1los", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            } catch (NoSuchFieldException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.set.ut.dia8", "sall1sta1los", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            try {
                Field declaredField2 = DialogFragment.class.getDeclaredField("mShownByMe");
                Intrinsics.checkNotNullExpressionValue(declaredField2, "getDeclaredField(...)");
                declaredField2.setAccessible(true);
                declaredField2.set(settingPigeonSwitchDialog, Boolean.TRUE);
            } catch (IllegalAccessException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.set.ut.dia8", "sall1sta1los", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            } catch (NoSuchFieldException e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.set.ut.dia8", "sall1sta1los", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
            }
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            fragmentTransactionBeginTransaction.add(settingPigeonSwitchDialog, "IMSettingPigeonSwitchDialog");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            return;
        }
        if (id == R.id.dxx) {
            boolean z = !((CommonItemView) _$_findCachedViewById(R.id.dxx)).LJIIIZ();
            C194921117s.LIZIZ.LJFF("message_setting", new ALambdaS158S0110000_48(this, z, 3), z);
            return;
        }
        if (id == R.id._4u8_res_0x7f0ac7ff) {
            final boolean z2 = !((CommonItemView) _$_findCachedViewById(R.id._4u8_res_0x7f0ac7ff)).LJIIIZ();
            Single.create(new SingleOnSubscribe() { // from class: X.0GDZ
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<BaseResponse> emitter) {
                    int i2;
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    try {
                        if (z2) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        emitter.onSuccess(PushSettingsApiManager.LJII("disable_skylight_virtual_avatar", i2));
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.set.ui.SettingChatProtocolActivity$clickVirtualAvatar$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                        emitter.tryOnError(e5);
                    }
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>(this) { // from class: X.0W54
                public final /* synthetic */ SettingChatProtocolActivity b;

                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e5) {
                    Intrinsics.checkNotNullParameter(e5, "e");
                    DmtToast.makeNeutralToast(this.b, R.string.__res_0x7f116590).show();
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(BaseResponse t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    IMProxy.get().getContactService().LIZLLL(z2);
                    ((CommonItemView) this.b._$_findCachedViewById(R.id._4u8_res_0x7f0ac7ff)).setChecked(z2);
                }

                {
                    this.b = this;
                }
            });
            return;
        }
        if (id == R.id.zq_) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.zq_);
            if (view_$_findCachedViewById == null || (commonItemView2 = (CommonItemView) view_$_findCachedViewById) == null) {
                return;
            }
            final boolean zLJIIIZ = true ^ commonItemView2.LJIIIZ();
            Single.create(new SingleOnSubscribe() { // from class: X.0GDU
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<BaseResponse> emitter) {
                    int i2;
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    try {
                        if (zLJIIIZ) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        emitter.onSuccess(PushSettingsApiManager.LJII("im_pic_save2system", i2));
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.set.ui.SettingChatProtocolActivity$clickSaveToAlbum$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                        emitter.tryOnError(e5);
                    }
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.0W51
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e5) {
                    Intrinsics.checkNotNullParameter(e5, "e");
                    DmtToast.makeNeutralToast(this, R.string.__res_0x7f116590).show();
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(BaseResponse t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    IMProxy.get().getSpService().LJIIIIZZ(zLJIIIZ);
                    commonItemView2.setChecked(zLJIIIZ);
                }
            });
            return;
        }
        if (id == R.id.l9x) {
            final boolean z3 = !((CommonItemView) _$_findCachedViewById(R.id.l9x)).LJIIIZ();
            Single.create(new SingleOnSubscribe() { // from class: X.0GDT
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<BaseResponse> emitter) {
                    int i2;
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    try {
                        if (z3) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        emitter.onSuccess(PushSettingsApiManager.LJII("msg_audio_auto_trans", i2));
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.set.ui.SettingChatProtocolActivity$clickAutoAudioToText$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                        emitter.tryOnError(e5);
                    }
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>(this) { // from class: X.0W55
                public final /* synthetic */ SettingChatProtocolActivity b;

                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e5) {
                    Intrinsics.checkNotNullParameter(e5, "e");
                    DmtToast.makeNeutralToast(this.b, R.string.__res_0x7f116590).show();
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(BaseResponse t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    IMProxy.get().getSpService().LJIJI(z3);
                    ((CommonItemView) this.b._$_findCachedViewById(R.id.l9x)).setChecked(z3);
                    this.b.c4("auto_audio_to_text", z3);
                }

                {
                    this.b = this;
                }
            });
            return;
        }
        if (id == R.id.zpd) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, new Intent(this, (Class<?>) IMDBRepairActivityV2.class));
            return;
        }
        if (id == R.id.zq2) {
            final boolean z4 = !((CommonItemView) _$_findCachedViewById(R.id.zq2)).LJIIIZ();
            Single.create(new SingleOnSubscribe() { // from class: X.0GDY
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<BaseResponse> emitter) {
                    int i2;
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    try {
                        if (z4) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        emitter.onSuccess(PushSettingsApiManager.LJII("enable_rec_emoticon", i2));
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.set.ui.SettingChatProtocolActivity$clickRecEmoticon$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                        emitter.tryOnError(e5);
                    }
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.0W56
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e5) {
                    Intrinsics.checkNotNullParameter(e5, "e");
                    DmtToast.makeNegativeToast(this.a, R.string.__res_0x7f116590).show();
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(BaseResponse baseResponse) {
                    String str2;
                    Intrinsics.checkNotNullParameter(baseResponse, "baseResponse");
                    ((CommonItemView) this.a._$_findCachedViewById(R.id.zq2)).setChecked(z4);
                    IMProxy.get().getSpService().LJIJJ(((CommonItemView) this.a._$_findCachedViewById(R.id.zq2)).LJIIIZ());
                    IMProxy.get().getSpService().LJIILIIL();
                    if (!IMProxy.get().getExperimentService().LJJLIIIJJIZ()) {
                        SettingChatProtocolActivity settingChatProtocolActivity = this.a;
                        boolean z5 = z4;
                        settingChatProtocolActivity.getClass();
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        if (z5) {
                            str2 = "on";
                        } else {
                            str2 = "off";
                        }
                        eventMapBuilderNewBuilder.appendParam("to_status", str2);
                        eventMapBuilderNewBuilder.appendParam("enter_from", "message_setting");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("chat_emoji_recommend_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingChatProtocolActivity", "com.ss.android.ugc.aweme.setting.ui.SettingChatProtocolActivity", "mobRecEmoticon", "(Z)V", "0");
                        return;
                    }
                    this.a.c4("chat_functions_recommend", z4);
                }
            });
            return;
        }
        if (id == R.id.mch) {
            boolean z5 = !((CommonItemView) _$_findCachedViewById(R.id.mch)).LJIIIZ();
            PublishSubject publishSubjectCreate = PublishSubject.create();
            Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
            publishSubjectCreate.debounce(400L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS34S0110000_42(this, z5, 2));
            publishSubjectCreate.onNext(_$_findCachedViewById(R.id.mch));
            c4("friend_online_push", z5);
            return;
        }
        if (id == R.id.zpf) {
            if (!X3()) {
                return;
            }
            boolean zLJIIIZ2 = ((CommonItemView) _$_findCachedViewById(R.id.zpf)).LJIIIZ();
            if (zLJIIIZ2) {
                h4(zLJIIIZ2);
                return;
            } else {
                j4(zLJIIIZ2);
                return;
            }
        }
        if (id == R.id.zq8) {
            boolean z6 = !((CommonItemView) _$_findCachedViewById(R.id.zq8)).LJIIIZ();
            ((CommonItemView) _$_findCachedViewById(R.id.zq8)).setChecked(z6);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (z6) {
                str = "on";
            } else {
                str = "off";
            }
            eventMapBuilderNewBuilder.appendParam("to_status", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_video_call_quality_improve_switch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingChatProtocolActivity", "com.ss.android.ugc.aweme.setting.ui.SettingChatProtocolActivity", "clickSwitchRtcEnhanceInWeakWifi", "()V", "0");
            C855730Xaq.LIZJ.LIZLLL(z6 ? 1 : 0, "enhance_rtc_in_weak_wifi");
            return;
        }
        if (id == R.id.mcl) {
            getClass();
            if (AbstractC2251971CyO.LIZJ()) {
                final C2251981CyP c2251981CyP = this.l;
                c2251981CyP.getClass();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                final SettingBottomPushSwitchDialog settingBottomPushSwitchDialog = new SettingBottomPushSwitchDialog(this, true, arrayList2, arrayList3);
                for (Map.Entry<String, C2251991CyQ> entry : c2251981CyP.LIZIZ.entrySet()) {
                    String key = entry.getKey();
                    C2251991CyQ value = entry.getValue();
                    if (value.LIZJ) {
                        arrayList = arrayList2;
                    } else {
                        arrayList = arrayList3;
                    }
                    C05KV c05kv = new C05KV(value.LIZ, value.LIZ(), new ACListenerS16S0200000_2(value, settingBottomPushSwitchDialog, 682), 2);
                    c05kv.LJ = key;
                    c05kv.LJFF = value.LIZIZ;
                    arrayList.add(c05kv);
                }
                if (IMOfflinePushShowDetailAb.a.LIZ()) {
                    final WeakReference weakReference = new WeakReference(settingBottomPushSwitchDialog);
                    settingBottomPushSwitchDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.ss.android.ugc.aweme.im.IMAbsSettingPageController$showImAndCallDialog$2
                        /* JADX WARN: Removed duplicated region for block: B:29:0x00f1  */
                        @Override // android.content.DialogInterface.OnShowListener
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onShow(android.content.DialogInterface r14) {
                            /*
                                r13 = this;
                                java.lang.String r0 = "<unused var>"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                                X.1CyO r1 = r1
                                java.lang.String r0 = "im_push"
                                X.1CyQ r0 = r1.LJ(r0)
                                androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.LJ
                                java.lang.Object r0 = r0.getValue()
                                java.lang.Integer r0 = (java.lang.Integer) r0
                                if (r0 == 0) goto Lf1
                                int r0 = r0.intValue()
                                r2 = 1
                                if (r0 != r2) goto Lf1
                            L1e:
                                X.1CyO r0 = r1
                                com.ss.android.ugc.aweme.setting.ui.SettingBottomPushSwitchDialog r1 = r2
                                r0.getClass()
                                java.lang.String r0 = "im_msg_detail"
                                android.view.View r0 = r1.findItemViewByTag(r0)
                                if (r0 == 0) goto L30
                                r1.setSwitchedAndTextEnable(r0, r2)
                            L30:
                                java.lang.String r0 = "im_push_vibrate_mode"
                                android.view.View r0 = r1.findItemViewByTag(r0)
                                if (r0 == 0) goto L3b
                                r1.setSwitchedAndTextEnable(r0, r2)
                            L3b:
                                X.1CyO r0 = r1
                                java.util.LinkedHashMap<java.lang.String, X.1CyQ> r1 = r0.LIZIZ
                                java.lang.String r0 = "im_voip_ring_tone"
                                java.lang.Object r5 = r1.get(r0)
                                X.1CyQ r5 = (X.C2251991CyQ) r5
                                java.lang.String r1 = "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner"
                                if (r5 == 0) goto La8
                                android.app.Activity r4 = r3
                                java.lang.String r6 = "setting_call_ringtone_panel_show"
                                com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = new com.ss.android.ugc.aweme.app.event.EventMapBuilder
                                r3.<init>()
                                java.lang.String r2 = "enter_from"
                                java.lang.String r0 = "setting_chat_and_call_set"
                                r3.appendParam(r2, r0)
                                java.lang.String r2 = "enter_method"
                                java.lang.String r0 = "setting_call_ringtone_set"
                                r3.appendParam(r2, r0)
                                androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r5.LJ
                                java.lang.Object r0 = r0.getValue()
                                java.lang.Integer r0 = (java.lang.Integer) r0
                                if (r0 == 0) goto Lee
                                int r0 = r0.intValue()
                                if (r0 <= 0) goto Lee
                                java.lang.String r2 = "set"
                            L74:
                                java.lang.String r0 = "ringtone_set_status"
                                r3.appendParam(r0, r2)
                                java.util.Map r7 = r3.builder()
                                java.lang.String r8 = "com.ss.android.ugc.aweme.im.IMAbsSettingPageController"
                                java.lang.String r9 = "com.ss.android.ugc.aweme.im.IMAbsSettingPageController$showImAndCallDialog$2"
                                java.lang.String r10 = "onShow"
                                java.lang.String r11 = "(Landroid/content/DialogInterface;)V"
                                java.lang.String r12 = "0"
                                com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r6, r7, r8, r9, r10, r11, r12)
                                com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive r2 = com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive.INSTANCE
                                java.lang.Class<com.bytedance.android.xrsdk.api.sdk.IXrRingToneService> r0 = com.bytedance.android.xrsdk.api.sdk.IXrRingToneService.class
                                r2.getClass()
                                java.lang.Object r3 = com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive.LIZIZ(r0)
                                com.bytedance.android.xrsdk.api.sdk.IXrRingToneService r3 = (com.bytedance.android.xrsdk.api.sdk.IXrRingToneService) r3
                                if (r3 == 0) goto La8
                                kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r1)
                                androidx.lifecycle.LifecycleOwner r4 = (androidx.lifecycle.LifecycleOwner) r4
                                Y.AObserverS274S0100000_48 r2 = new Y.AObserverS274S0100000_48
                                r0 = 10
                                r2.<init>(r5, r0)
                                r3.LJ(r4, r2)
                            La8:
                                X.1CyO r12 = r1
                                java.util.LinkedHashMap<java.lang.String, X.1CyQ> r0 = r12.LIZIZ
                                com.ss.android.ugc.aweme.setting.ui.SettingBottomPushSwitchDialog r6 = r2
                                android.app.Activity r5 = r3
                                java.lang.ref.WeakReference<com.ss.android.ugc.aweme.setting.ui.SettingBottomPushSwitchDialog> r8 = r4
                                java.util.Set r0 = r0.entrySet()
                                java.util.Iterator r4 = r0.iterator()
                            Lba:
                                boolean r0 = r4.hasNext()
                                if (r0 == 0) goto Lf4
                                java.lang.Object r0 = r4.next()
                                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                                java.lang.Object r11 = r0.getKey()
                                java.lang.String r11 = (java.lang.String) r11
                                java.lang.Object r9 = r0.getValue()
                                X.1CyQ r9 = (X.C2251991CyQ) r9
                                android.view.View r10 = r6.findItemViewByTag(r11)
                                if (r10 == 0) goto Lba
                                androidx.lifecycle.MutableLiveData<java.lang.Integer> r3 = r9.LJ
                                kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r1)
                                r2 = r5
                                androidx.lifecycle.LifecycleOwner r2 = (androidx.lifecycle.LifecycleOwner) r2
                                com.ss.android.ugc.aweme.im.IMAbsSettingPageController$showImAndCallDialog$2$2$1 r7 = new com.ss.android.ugc.aweme.im.IMAbsSettingPageController$showImAndCallDialog$2$2$1
                                r7.<init>()
                                X.17PL r0 = new X.17PL
                                r0.<init>(r7)
                                r3.observe(r2, r0)
                                goto Lba
                            Lee:
                                java.lang.String r2 = "unset"
                                goto L74
                            Lf1:
                                r2 = 0
                                goto L1e
                            Lf4:
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.IMAbsSettingPageController$showImAndCallDialog$2.onShow(android.content.DialogInterface):void");
                        }
                    });
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(settingBottomPushSwitchDialog, new ADListenerS441S0200000_48(c2251981CyP, this, 0));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("show dialog size is ");
                sb.append(c2251981CyP.LIZIZ.size());
                IMLog.i(StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(settingBottomPushSwitchDialog);
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            final SettingBottomPushSwitchDialog settingBottomPushSwitchDialog2 = new SettingBottomPushSwitchDialog(this, true, arrayList4, new ArrayList());
            if (C776902tw.LIZ) {
                Resources resources = getResources();
                if (!IMProxy.get().isImReduction() && ((Number) ImPushOrVibrateExperiment.LIZ.getValue()).intValue() == 1) {
                    i = R.array.__res_0x7f03003d;
                } else {
                    i = R.array.__res_0x7f03003e;
                }
                String[] stringArray = resources.getStringArray(i);
                Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
                TypedArray typedArrayObtainTypedArray = getResources().obtainTypedArray(R.array.__res_0x7f030032);
                Intrinsics.checkNotNullExpressionValue(typedArrayObtainTypedArray, "obtainTypedArray(...)");
                final LinkedHashMap linkedHashMap = new LinkedHashMap();
                int length = stringArray.length;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    String str2 = stringArray[i2];
                    int i4 = i3 + 1;
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i3, 0);
                    if (i3 < ((ArrayList) this.g).size()) {
                        linkedHashMap.put(((ArrayList) this.g).get(i3), Integer.valueOf(resourceId));
                        Boolean bool = (Boolean) ((LinkedHashMap) this.h).get(((ArrayList) this.g).get(i3));
                        if (bool != null) {
                            zBooleanValue2 = bool.booleanValue();
                        } else {
                            zBooleanValue2 = false;
                        }
                        Intrinsics.checkNotNull(str2);
                        arrayList4.add(new C05KV(resourceId, new ACListenerS0S1200000_2(this, settingBottomPushSwitchDialog2, (String) ((ArrayList) this.g).get(i3), 33), str2, zBooleanValue2));
                    }
                    i2++;
                    i3 = i4;
                }
                settingBottomPushSwitchDialog2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.ss.android.ugc.aweme.setting.ui.SettingChatProtocolActivity$setBottomDialogSwitchImCallItemDataExchangePosition$2
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        boolean zBooleanValue3;
                        int iIntValue;
                        int iIntValue2;
                        int iIntValue3;
                        Boolean bool2 = (Boolean) ((LinkedHashMap) this.a.h).get("im_push");
                        int iIntValue4 = 0;
                        if (bool2 != null) {
                            zBooleanValue3 = bool2.booleanValue();
                        } else {
                            zBooleanValue3 = false;
                        }
                        SettingBottomPushSwitchDialog settingBottomPushSwitchDialog3 = settingBottomPushSwitchDialog2;
                        Integer num = linkedHashMap.get("im_push");
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        View viewFindViewById = settingBottomPushSwitchDialog3.findViewById(iIntValue);
                        SettingBottomPushSwitchDialog settingBottomPushSwitchDialog4 = settingBottomPushSwitchDialog2;
                        Integer num2 = linkedHashMap.get("im_voip_push");
                        if (num2 != null) {
                            iIntValue2 = num2.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        View viewFindViewById2 = settingBottomPushSwitchDialog4.findViewById(iIntValue2);
                        SettingBottomPushSwitchDialog settingBottomPushSwitchDialog5 = settingBottomPushSwitchDialog2;
                        Integer num3 = linkedHashMap.get("im_msg_detail");
                        if (num3 != null) {
                            iIntValue3 = num3.intValue();
                        } else {
                            iIntValue3 = 0;
                        }
                        View viewFindViewById3 = settingBottomPushSwitchDialog5.findViewById(iIntValue3);
                        SettingBottomPushSwitchDialog settingBottomPushSwitchDialog6 = settingBottomPushSwitchDialog2;
                        Integer num4 = linkedHashMap.get("im_push_vibrate_mode");
                        if (num4 != null) {
                            iIntValue4 = num4.intValue();
                        }
                        View viewFindViewById4 = settingBottomPushSwitchDialog6.findViewById(iIntValue4);
                        if (viewFindViewById3 != null) {
                            settingBottomPushSwitchDialog2.setSwitchedEnable(viewFindViewById3, zBooleanValue3);
                        }
                        SettingChatProtocolActivity settingChatProtocolActivity = this.a;
                        settingChatProtocolActivity.c.observe(settingChatProtocolActivity, new C20639315im(new ALambdaS83S0400000_2(viewFindViewById, viewFindViewById3, viewFindViewById4, settingBottomPushSwitchDialog2, 8)));
                        SettingChatProtocolActivity settingChatProtocolActivity2 = this.a;
                        settingChatProtocolActivity2.d.observe(settingChatProtocolActivity2, new C20639315im(new ALambdaS520S0200000_48(viewFindViewById2, settingBottomPushSwitchDialog2, 114)));
                        SettingChatProtocolActivity settingChatProtocolActivity3 = this.a;
                        settingChatProtocolActivity3.e.observe(settingChatProtocolActivity3, new C20639315im(new ALambdaS520S0200000_48(viewFindViewById3, settingBottomPushSwitchDialog2, 115)));
                        SettingChatProtocolActivity settingChatProtocolActivity4 = this.a;
                        settingChatProtocolActivity4.f.observe(settingChatProtocolActivity4, new C20639315im(new ALambdaS520S0200000_48(viewFindViewById4, settingBottomPushSwitchDialog2, 116)));
                    }
                });
                typedArrayObtainTypedArray.recycle();
            } else {
                ACListenerS16S0200000_2 aCListenerS16S0200000_2 = new ACListenerS16S0200000_2(this, settingBottomPushSwitchDialog2, 1020);
                String[] stringArray2 = getResources().getStringArray(R.array.__res_0x7f03003c);
                Intrinsics.checkNotNullExpressionValue(stringArray2, "getStringArray(...)");
                TypedArray typedArrayObtainTypedArray2 = getResources().obtainTypedArray(R.array.__res_0x7f030032);
                Intrinsics.checkNotNullExpressionValue(typedArrayObtainTypedArray2, "obtainTypedArray(...)");
                int length2 = stringArray2.length;
                int i5 = 0;
                int i6 = 0;
                while (i5 < length2) {
                    String str3 = stringArray2[i5];
                    int i7 = i6 + 1;
                    int resourceId2 = typedArrayObtainTypedArray2.getResourceId(i6, 0);
                    if (i6 < ((ArrayList) this.g).size()) {
                        Boolean bool2 = (Boolean) ((LinkedHashMap) this.h).get(((ArrayList) this.g).get(i6));
                        if (bool2 != null) {
                            zBooleanValue = bool2.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        Intrinsics.checkNotNull(str3);
                        arrayList4.add(new C05KV(resourceId2, aCListenerS16S0200000_2, str3, zBooleanValue));
                    }
                    i5++;
                    i6 = i7;
                }
                settingBottomPushSwitchDialog2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.ss.android.ugc.aweme.setting.ui.SettingChatProtocolActivity$setBottomDialogSwitchImCallItemData$2
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        boolean zBooleanValue3;
                        Boolean bool3 = (Boolean) ((LinkedHashMap) this.a.h).get("im_push");
                        if (bool3 != null) {
                            zBooleanValue3 = bool3.booleanValue();
                        } else {
                            zBooleanValue3 = false;
                        }
                        View viewFindViewById = settingBottomPushSwitchDialog2.findViewById(R.id.xx2);
                        View viewFindViewById2 = settingBottomPushSwitchDialog2.findViewById(R.id.xx3);
                        View viewFindViewById3 = settingBottomPushSwitchDialog2.findViewById(R.id.xx4);
                        View viewFindViewById4 = settingBottomPushSwitchDialog2.findViewById(R.id.xx5);
                        if (viewFindViewById3 != null) {
                            settingBottomPushSwitchDialog2.setSwitchedEnable(viewFindViewById3, zBooleanValue3);
                        }
                        SettingChatProtocolActivity settingChatProtocolActivity = this.a;
                        settingChatProtocolActivity.c.observe(settingChatProtocolActivity, new C20639315im(new ALambdaS225S0300000_2(viewFindViewById, viewFindViewById3, settingBottomPushSwitchDialog2, 13)));
                        SettingChatProtocolActivity settingChatProtocolActivity2 = this.a;
                        settingChatProtocolActivity2.d.observe(settingChatProtocolActivity2, new C20639315im(new ALambdaS520S0200000_48(viewFindViewById2, settingBottomPushSwitchDialog2, 111)));
                        SettingChatProtocolActivity settingChatProtocolActivity3 = this.a;
                        settingChatProtocolActivity3.e.observe(settingChatProtocolActivity3, new C20639315im(new ALambdaS520S0200000_48(viewFindViewById3, settingBottomPushSwitchDialog2, 112)));
                        SettingChatProtocolActivity settingChatProtocolActivity4 = this.a;
                        settingChatProtocolActivity4.f.observe(settingChatProtocolActivity4, new C20639315im(new ALambdaS520S0200000_48(viewFindViewById4, settingBottomPushSwitchDialog2, 113)));
                    }
                });
                typedArrayObtainTypedArray2.recycle();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(settingBottomPushSwitchDialog2);
            return;
        }
        if (id == R.id.zq4) {
            if (isFinishing() || (commonItemView = (CommonItemView) _$_findCachedViewById(R.id.zq4)) == null) {
                return;
            }
            boolean z7 = !commonItemView.LJIIIZ();
            CommonItemView commonItemView3 = (CommonItemView) _$_findCachedViewById(R.id.zq4);
            if (commonItemView3 != null) {
                commonItemView3.setChecked(z7);
            }
            int i8 = !z7 ? 1 : 0;
            C19270310Kk.LIZIZ.LIZJ().LIZIZ(i8, "share_rec_for_feed").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS123S0101000_19(i8, this, 9), 89), new AConsumerS135S0100000_48((Function1) AFLambdaS356S0000000_4.get$arr$(567), 89));
            return;
        }
        if (id == R.id.zrj) {
            final CommonItemView commonItemView4 = (CommonItemView) _$_findCachedViewById(R.id.zrj);
            c4("enter_to_send", !commonItemView4.LJIIIZ());
            final boolean zLJIIIZ3 = true ^ commonItemView4.LJIIIZ();
            Single.create(new SingleOnSubscribe() { // from class: X.0GDV
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<BaseResponse> emitter) {
                    int i9;
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    try {
                        if (zLJIIIZ3) {
                            i9 = 1;
                        } else {
                            i9 = 0;
                        }
                        emitter.onSuccess(PushSettingsApiManager.LJII("im_send_msg_with_nl", i9));
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.set.ui.SettingChatProtocolActivity$clickSwitchSendMsgEnterNl$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                        emitter.tryOnError(e5);
                    }
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.0W52
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e5) {
                    Intrinsics.checkNotNullParameter(e5, "e");
                    DmtToast.makeNegativeToast(this, R.string.__res_0x7f116590).show();
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(BaseResponse baseResponse) {
                    Intrinsics.checkNotNullParameter(baseResponse, "baseResponse");
                    commonItemView4.setChecked(zLJIIIZ3);
                    IMProxy.get().getSpService().LJIILJJIL(zLJIIIZ3);
                }
            });
            return;
        }
        if (id != R.id.zq3) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_method", "click_recent_delete_cell");
        eventMapBuilderNewBuilder2.appendParam("enter_from", "message_setting");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("im_recent_delete_chat_history_entrance_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingChatProtocolActivity", "com.ss.android.ugc.aweme.setting.ui.SettingChatProtocolActivity", "clickItemRecentDeleteMsg", "()V", "0");
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.i;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.setVisibility(0);
        }
        IMProxy.get().getConversationService().LIZLLL(this, new ALambdaS932S0100000_48(this, 406));
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x0507  */
    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r18) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.ui.SettingChatProtocolActivity.onCreate(android.os.Bundle):void");
    }

    public final void c4(String str, boolean z) {
        String str2;
        if (z) {
            str2 = "on";
        } else {
            str2 = "off";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("label", str);
        eventMapBuilderNewBuilder.appendParam("to_status", str2);
        eventMapBuilderNewBuilder.appendParam("enter_from", "message_setting");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_switch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingChatProtocolActivity", "com.ss.android.ugc.aweme.setting.ui.SettingChatProtocolActivity", "mobNotificationSwitch", "(Ljava/lang/String;Ljava/lang/String;Z)V", "0");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SettingChatProtocolActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void Y3(SettingChatProtocolActivity settingChatProtocolActivity, View view) throws Throwable {
        String simpleName;
        settingChatProtocolActivity.com_ss_android_ugc_aweme_setting_ui_SettingChatProtocolActivity__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(settingChatProtocolActivity.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.set24", "com_ss_android_ugc_aweme_setting_ui_SettingChatProtocolActivity_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void a4(Ref.IntRef intRef, SettingChatProtocolActivity settingChatProtocolActivity, int i, C0W1G c0w1g) {
        int i2;
        boolean z;
        intRef.element = i;
        CommonItemView commonItemView = (CommonItemView) settingChatProtocolActivity._$_findCachedViewById(R.id.zph);
        if (i == -1) {
            i2 = R.string.__res_0x7f117e3f;
        } else {
            i2 = R.string.__res_0x7f117e45;
        }
        commonItemView.setRightText(settingChatProtocolActivity.getString(i2));
        if (c0w1g != null) {
            if (intRef.element != -1) {
                z = true;
            } else {
                z = false;
            }
            c0w1g.setSwitchOn(z);
        }
    }
}
