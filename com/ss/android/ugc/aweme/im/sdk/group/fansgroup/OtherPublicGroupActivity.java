package com.ss.android.ugc.aweme.im.sdk.group.fansgroup;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1748690vUu;
import X.C1831510xeU;
import X.C1835810xlQ;
import X.C1836550xmc;
import X.C1836570xme;
import X.C1836580xmf;
import X.C1836600xmh;
import X.C1836640xml;
import X.C1836680xmp;
import X.C1837050xnQ;
import X.C1837060xnR;
import X.C1838840xqJ;
import X.C1847060y3Z;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1865790yXm;
import X.C1866710yZG;
import X.C522410KUa;
import X.C568800MCl;
import X.InterfaceC398260Fcj;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ProgressBar;
import androidx.lifecycle.LifecycleObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.compatible.CommonCreatorFansGroupApi;
import com.ss.android.ugc.aweme.im.group.api.exp.IMGroupJoinSourceConvertMap;
import com.ss.android.ugc.aweme.im.group.api.model.join.OtherPublicGroup;
import com.ss.android.ugc.aweme.im.sdk.group.IMCustomUiModeActivity;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.FansPromptResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.PromptSource;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewholder.IAction;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.OtherPublicGroupViewModel;
import com.ss.android.ugc.aweme.im.sdk.monitor.ImMonitorHelper;
import com.ss.android.ugc.aweme.im.sdk.monitor.MonitorData;
import com.ss.android.ugc.aweme.im.sdk.setting.LiveVipFeatureIterationSetting;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.EntryInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS135S0101000_36;
import kotlin.jvm.internal.ALambdaS17S0401000_36;
import kotlin.jvm.internal.ALambdaS212S1100000_36;
import kotlin.jvm.internal.ALambdaS351S0300000_36;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;

/* loaded from: classes31.dex */
public final class OtherPublicGroupActivity extends IMCustomUiModeActivity implements IAction, InterfaceC398260Fcj {
    public LifecycleObserver k;
    public Pair<? extends OtherPublicGroup, CheckMsgInfo> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10711m;
    public DuxPopover n;
    public final /* synthetic */ C1847060y3Z c = new C1847060y3Z(0);
    public Map<Integer, View> d = new LinkedHashMap();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 296));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 492));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 490));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 493));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 491));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 488));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(535));
    public boolean p = true;

    @Override // X.InterfaceC398260Fcj
    public final int getDp(int i) {
        return this.c.getDp(i);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        j4();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        j4();
    }

    public final C1836570xme Z3() {
        return (C1836570xme) this.j.getValue();
    }

    public final OtherPublicGroupViewModel a4() {
        return (OtherPublicGroupViewModel) this.e.getValue();
    }

    public final ProgressBar c4() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ProgressBar) value;
    }

    public final ImTextTitleBar d4() {
        return (ImTextTitleBar) this.h.getValue();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final int getStatusBarColor() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary);
    }

    public final void h4() {
        String stringExtra;
        Intent intent = getIntent();
        if (intent != null && (stringExtra = intent.getStringExtra("from_user_sec_uid")) != null) {
            a4().Yk1(stringExtra);
        } else {
            IMLog.e("OtherFansGroupActivity", "the user secId is Null");
        }
    }

    public final void j4() {
        if (a4().y) {
            overridePendingTransition(0, R.anim.__res_0x7f010405);
        } else {
            overridePendingTransition(0, R.anim.slide_out_right);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    @Override // com.ss.android.ugc.aweme.im.sdk.group.IMCustomUiModeActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<com.ss.android.ugc.aweme.im.sdk.group.IMCustomUiModeActivity.Mode, com.ss.android.ugc.aweme.im.sdk.group.IMCustomUiModeActivity.Scope> X3() {
        /*
            r3 = this;
            android.content.Intent r2 = r3.getIntent()
            if (r2 == 0) goto L2d
            java.lang.String r1 = "dark_mode"
            r0 = 0
            int r0 = r2.getIntExtra(r1, r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r2 == 0) goto L2d
            int r1 = r2.intValue()
            r0 = 1
            if (r1 != r0) goto L23
            com.ss.android.ugc.aweme.im.sdk.group.IMCustomUiModeActivity$Mode r1 = com.ss.android.ugc.aweme.im.sdk.group.IMCustomUiModeActivity.Mode.LIGHT
        L1c:
            com.ss.android.ugc.aweme.im.sdk.group.IMCustomUiModeActivity$Scope r0 = com.ss.android.ugc.aweme.im.sdk.group.IMCustomUiModeActivity.Scope.CONTENT_VIEW
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            return r0
        L23:
            int r1 = r2.intValue()
            r0 = 2
            if (r1 != r0) goto L2d
            com.ss.android.ugc.aweme.im.sdk.group.IMCustomUiModeActivity$Mode r1 = com.ss.android.ugc.aweme.im.sdk.group.IMCustomUiModeActivity.Mode.DARK
            goto L1c
        L2d:
            com.ss.android.ugc.aweme.im.sdk.group.IMCustomUiModeActivity$Mode r1 = com.ss.android.ugc.aweme.im.sdk.group.IMCustomUiModeActivity.Mode.DEFAULT
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.fansgroup.OtherPublicGroupActivity.X3():kotlin.Pair");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.IMCustomUiModeActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.gr.fan.OtherPublicGroupActivity", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_OtherPublicGroupActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.gr.fan.OtherPublicGroupActivity", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_OtherPublicGroupActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        if (a4().y) {
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            immersionBarWith.statusBarColor(R.color.Transparent);
            immersionBarWith.autoStatusBarDarkModeEnable(true);
            immersionBarWith.init();
            return;
        }
        ImmersionBar immersionBarWith2 = ImmersionBar.with(this);
        immersionBarWith2.statusBarColor(R.color.transparent);
        immersionBarWith2.statusBarDarkFont(true ^ C1865790yXm.LJIILJJIL());
        immersionBarWith2.fitsSystemWindows(false);
        immersionBarWith2.init();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        LifecycleObserver lifecycleObserver = this.k;
        if (lifecycleObserver != null) {
            getLifecycle().removeObserver(lifecycleObserver);
        }
        this.k = null;
        C1836680xmp c1836680xmp = (C1836680xmp) this.o.getValue();
        c1836680xmp.getClass();
        PlatformAbility.LIZIZ.getInnerPush().LJIIJJI(c1836680xmp);
        WeakReference<DuxPopover> weakReference = c1836680xmp.LIZ;
        if (weakReference != null) {
            weakReference.clear();
        }
        ImMonitorHelper.LIZJ("im_other_fans_group_activity");
        Disposable disposable = a4().A;
        if (disposable != null) {
            disposable.dispose();
        }
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.IMCustomUiModeActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        final OtherPublicGroup first;
        final CheckMsgInfo second;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        final Long lValueOf = null;
        if (!C568800MCl.LJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AppUtil.isLogin() ");
            sb.append(C568800MCl.LJ());
            IMLog.i("OtherFansGroupActivity", StringBuilderCache.release(sb));
            ViewExtensionsKt.makeGone(c4());
            DuxToast.showToast(this, R.string.__res_0x7f114528, (Drawable) null);
            return;
        }
        if (!LiveVipFeatureIterationSetting.LIZ()) {
            h4();
            return;
        }
        if (this.l == null) {
            h4();
            return;
        }
        final ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(this, 489);
        if (this.f10711m) {
            aLambdaS867S0100000_36.invoke();
            return;
        }
        this.f10711m = true;
        Pair<? extends OtherPublicGroup, CheckMsgInfo> pair = this.l;
        if (pair != null) {
            first = pair.getFirst();
        } else {
            first = null;
        }
        Pair<? extends OtherPublicGroup, CheckMsgInfo> pair2 = this.l;
        if (pair2 != null) {
            second = pair2.getSecond();
        } else {
            second = null;
        }
        if (first != null && second != null) {
            String str = a4().d;
            if (str != null) {
                lValueOf = Long.valueOf(C522410KUa.LJ(str));
            }
            final Ref.IntRef intRef = new Ref.IntRef();
            int iIndexOf = Z3().mItems.indexOf(first);
            intRef.element = iIndexOf;
            if (iIndexOf < 0) {
                intRef.element = 0;
            }
            a4().bl1(new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.fansgroup.OtherPublicGroupActivity$tryHandleToOpenLiveMemberShipGroup$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) throws JSONException {
                    boolean z;
                    String stringExtra;
                    boolean zBooleanValue = bool.booleanValue();
                    if (!Intrinsics.areEqual(first.LJFF(), "18") && !Intrinsics.areEqual(first.LJFF(), "25")) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (zBooleanValue) {
                        if (z) {
                            OtherPublicGroupActivity otherPublicGroupActivity = this;
                            OtherPublicGroup otherPublicGroup = first;
                            int i = intRef.element;
                            String strValueOf = String.valueOf(lValueOf);
                            Function0<Unit> function0 = aLambdaS867S0100000_36;
                            Intent intent = otherPublicGroupActivity.getIntent();
                            if (intent == null || (stringExtra = intent.getStringExtra("enter_from")) == null) {
                                stringExtra = "";
                            }
                            otherPublicGroup.LJIJJLI(new C1836600xmh(otherPublicGroupActivity, otherPublicGroupActivity.a4().y, stringExtra, strValueOf, i, Long.valueOf(C568800MCl.LIZLLL())), new ALambdaS351S0300000_36(otherPublicGroupActivity, (OtherPublicGroupActivity) otherPublicGroup, (OtherPublicGroup) function0, (Function0<Unit>) 4));
                        } else {
                            CheckMsgInfo checkMsgInfo = second;
                            OtherPublicGroupActivity otherPublicGroupActivity2 = this;
                            checkMsgInfo.setStatusCode(9);
                            checkMsgInfo.setStatusMsg(otherPublicGroupActivity2.getString(R.string.__res_0x7f1140e2));
                            List<EntryInfo> entryLimitInfos = checkMsgInfo.getEntryLimitInfos();
                            if (entryLimitInfos != null) {
                                Iterator<T> it = entryLimitInfos.iterator();
                                while (it.hasNext()) {
                                    ((EntryInfo) it.next()).setStatus(1);
                                }
                            }
                            this.k4(first, second, intRef.element);
                            aLambdaS867S0100000_36.invoke();
                        }
                    } else {
                        this.k4(first, second, intRef.element);
                        aLambdaS867S0100000_36.invoke();
                    }
                    OtherPublicGroupActivity otherPublicGroupActivity3 = this;
                    otherPublicGroupActivity3.l = null;
                    otherPublicGroupActivity3.f10711m = false;
                    return Unit.INSTANCE;
                }
            }, lValueOf);
            return;
        }
        this.l = null;
        this.f10711m = false;
        aLambdaS867S0100000_36.invoke();
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.c.LIZ(new ALambdaS212S1100000_36(this, name, 26));
    }

    @Subscribe
    public final void onOpenLiveVipEvent(C1836550xmc event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.l = new Pair<>(event.LIZ, event.LIZIZ);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.d).get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.d.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Intrinsics.checkNotNullParameter(ev, "ev");
            PlatformAbility.LIZIZ.getNationalTask().onDispatchTouchEvent(this.k, ev);
            return super.dispatchTouchEvent(ev);
        }
        Intrinsics.checkNotNullParameter(ev, "ev");
        PlatformAbility.LIZIZ.getNationalTask().onDispatchTouchEvent(this.k, ev);
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(ev);
        OperateMonitor.LIZJ(ev);
        return zDispatchTouchEvent;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02c8  */
    @Override // com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r20) {
        /*
            Method dump skipped, instructions count: 1348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.fansgroup.OtherPublicGroupActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), OtherPublicGroupActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void l4(boolean z, boolean z2) {
        List<OtherPublicGroup> mutableList;
        List arrayList;
        OtherPublicGroup otherPublicGroup;
        if (a4().f10723t.getValue() == null) {
            return;
        }
        int i = 0;
        if (z2) {
            mutableList = a4().f10723t.getValue();
        } else {
            List<OtherPublicGroup> list = a4().u;
            if (z) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    OtherPublicGroup otherPublicGroup2 = (OtherPublicGroup) next;
                    if (otherPublicGroup2 == null || !otherPublicGroup2.LJIJ) {
                        arrayList2.add(next);
                    }
                }
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
            } else {
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = ((ArrayList) list).iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    OtherPublicGroup otherPublicGroup3 = (OtherPublicGroup) next2;
                    if (otherPublicGroup3 != null && otherPublicGroup3.LJIJI()) {
                        i2++;
                        List<Long> list2 = a4().v;
                        if (list2 == null || list2.size() != a4().G || i2 > 1) {
                        }
                    }
                    arrayList3.add(next2);
                }
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3);
            }
        }
        if (mutableList == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) mutableList)) == null) {
            arrayList = new ArrayList();
        }
        if ((!arrayList.isEmpty()) && ((otherPublicGroup = (OtherPublicGroup) CollectionsKt___CollectionsKt.last(arrayList)) == null || !otherPublicGroup.LJIJ)) {
            a4().getClass();
        }
        C1836570xme c1836570xmeZ3 = Z3();
        c1836570xmeZ3.getClass();
        if (c1836570xmeZ3.mItems.size() > 0) {
            Iterator it3 = c1836570xmeZ3.mItems.iterator();
            while (it3.hasNext()) {
                OtherPublicGroup otherPublicGroup4 = (OtherPublicGroup) it3.next();
                if (otherPublicGroup4 == null || otherPublicGroup4.LJIJ() != 2) {
                    it3.remove();
                }
            }
        } else {
            MonitorData monitorDataLIZ = ImMonitorHelper.LIZ("im_other_fans_group_activity");
            if (monitorDataLIZ != null) {
                MonitorData.end$default(monitorDataLIZ, null, 1, null);
            }
        }
        c1836570xmeZ3.mItems.addAll(0, arrayList);
        c1836570xmeZ3.notifyDataSetChanged();
        if (this.p) {
            this.p = false;
            List<OtherPublicGroup> value = a4().f10723t.getValue();
            if (value != null) {
                i = 0;
                for (OtherPublicGroup otherPublicGroup5 : value) {
                    if (otherPublicGroup5 != null && otherPublicGroup5.LJIJ() == 1) {
                        i++;
                    }
                }
            }
            C1848800y6N.LJLLLL(i, "others_homepage");
        }
    }

    public final void k4(OtherPublicGroup otherPublicGroup, CheckMsgInfo checkMsgInfo, int i) {
        C1836570xme c1836570xmeZ3 = Z3();
        Long lLJIIIIZZ = otherPublicGroup.LJIIIIZZ();
        String str = a4().d;
        if (str == null) {
            str = "";
        }
        c1836570xmeZ3.LLLLZLL(checkMsgInfo, lLJIIIIZZ, str, a4().e, otherPublicGroup, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v48, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.String] */
    @Override // com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewholder.IAction
    public final void IJ(int i, final int i2, String str, Object obj) {
        OtherPublicGroup otherPublicGroup;
        int iLIZJ;
        Integer intOrNull;
        String stringExtra;
        String stringExtra2;
        final OtherPublicGroup otherPublicGroup2;
        String stringExtra3;
        String str2 = str;
        String string = null;
        String str3 = "";
        switch (i) {
            case 100:
                if ((obj instanceof OtherPublicGroup) && (otherPublicGroup2 = (OtherPublicGroup) obj) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("joinGroupClick the pos is ");
                    sb.append(i2);
                    sb.append(" fansGroup is ");
                    sb.append(otherPublicGroup2);
                    IMLog.i(StringBuilderCache.release(sb));
                    Intent intent = getIntent();
                    if (intent != null && (stringExtra3 = intent.getStringExtra("enter_from")) != null) {
                        str3 = stringExtra3;
                    }
                    ViewExtensionsKt.LJIIIIZZ(c4());
                    if (!otherPublicGroup2.LJIJJLI(new C1836600xmh(this, a4().y, str3, a4().d, i2, Long.valueOf(C568800MCl.LIZLLL())), new Function2<C1835810xlQ, CheckMsgInfo, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.fansgroup.OtherPublicGroupActivity$joinGroup$hasRealRequest$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(C1835810xlQ c1835810xlQ, CheckMsgInfo checkMsgInfo) {
                            ViewExtensionsKt.makeGone(this.this$0.c4());
                            this.this$0.a4().Zk1(c1835810xlQ, checkMsgInfo, otherPublicGroup2, i2, this.this$0.a4().y);
                            return Unit.INSTANCE;
                        }
                    })) {
                        ViewExtensionsKt.makeGone(c4());
                        break;
                    }
                }
                break;
            case 101:
                Integer numValueOf = Integer.valueOf(i2);
                int i3 = a4().x;
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("card_type", "notice_create_group");
                c1849320y7D.LJJIFFI("group_type", "fans");
                c1849320y7D.LJIL(i3, "show_remain_cnt");
                C1866710yZG.LJFF("click_others_group_list_notice_card", c1849320y7D.builder());
                if ((obj instanceof C1836640xml) && numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("promptCreateGroup the pos is ");
                    sb2.append(iIntValue);
                    sb2.append(" fansGroup is ");
                    sb2.append(obj);
                    IMLog.i(StringBuilderCache.release(sb2));
                    Intent intent2 = getIntent();
                    if (intent2 != null && (stringExtra2 = intent2.getStringExtra("from_user_sec_uid")) != null) {
                        str3 = stringExtra2;
                    }
                    final ALambdaS135S0101000_36 aLambdaS135S0101000_36 = new ALambdaS135S0101000_36(this, iIntValue, 1);
                    obj.getClass();
                    CommonCreatorFansGroupApi.LIZ.getClass();
                    C1831510xeU.LIZJ(CommonCreatorFansGroupApi.Companion.LIZIZ.getValue().promptCreateGroup(str3, Integer.valueOf(PromptSource.OTHER_FANS_GROUP.getSource())), new ApiObserver<FansPromptResponse>() { // from class: X.0UYG
                        @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                        public final void LIZJ(FansPromptResponse fansPromptResponse) {
                            aLambdaS135S0101000_36.invoke(fansPromptResponse);
                        }

                        @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
                        public final void onError(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            Context context = this;
                            C1745020vOz.LJIIIIZZ(context, context.getString(R.string.__res_0x7f113f8c), 0, 12);
                        }
                    }, null);
                    break;
                }
                break;
            case 102:
                if ((obj instanceof OtherPublicGroup) && (otherPublicGroup = (OtherPublicGroup) obj) != null) {
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    String str4 = a4().d;
                    T t2 = str4;
                    if (str4 == null) {
                        t2 = "";
                    }
                    objectRef.element = t2;
                    Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    objectRef2.element = a4().e;
                    if (obj instanceof C1836580xmf) {
                        OtherPublicGroup otherPublicGroup3 = (OtherPublicGroup) obj;
                        objectRef.element = String.valueOf(otherPublicGroup3.LJIIIZ());
                        String strLJIIJ = otherPublicGroup3.LJIIJ();
                        T t3 = strLJIIJ;
                        if (strLJIIJ == null) {
                            t3 = "";
                        }
                        objectRef2.element = t3;
                    }
                    Intent intent3 = getIntent();
                    if (intent3 != null && (stringExtra = intent3.getStringExtra("enter_from")) != null) {
                        str3 = stringExtra;
                    }
                    String str5 = (String) ((Map) IMGroupJoinSourceConvertMap.LIZIZ.getValue()).get(str3);
                    if (str5 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str5)) != null) {
                        iLIZJ = intOrNull.intValue();
                    } else {
                        iLIZJ = otherPublicGroup.LIZJ();
                    }
                    if (C1748690vUu.LIZ(a4().h)) {
                        str2 = a4().h;
                    }
                    C1837060xnR c1837060xnR = new C1837060xnR();
                    c1837060xnR.LIZ.LJIIZILJ = str2;
                    c1837060xnR.LIZ.LIZJ = Integer.valueOf(otherPublicGroup.LIZJ());
                    c1837060xnR.LIZ.LJJIL = a4().i;
                    Long lLJIIIIZZ = otherPublicGroup.LJIIIIZZ();
                    if (lLJIIIIZZ != null) {
                        string = lLJIIIIZZ.toString();
                    }
                    C1837050xnQ c1837050xnQ = c1837060xnR.LIZ;
                    c1837050xnQ.LIZ = string;
                    c1837050xnQ.LJJI = iLIZJ;
                    c1837060xnR.LIZ.LJII = a4().d;
                    c1837060xnR.LIZ.LJJIII = a4().y;
                    c1837060xnR.LIZ.LJJJ = a4().k;
                    c1837060xnR.LIZ.LJJIZ = a4().j;
                    c1837060xnR.LIZ.LJJJI = a4().l;
                    c1837060xnR.LIZ.LJJJIL = a4().f10721m;
                    c1837060xnR.LIZ.LJJJJ = a4().n;
                    c1837060xnR.LIZ.LJJJJI = a4().o;
                    c1837060xnR.LIZ.LJIJJLI = new ALambdaS17S0401000_36(this, (OtherPublicGroupActivity) otherPublicGroup, (OtherPublicGroup) i2, (int) objectRef, (Ref.ObjectRef<String>) objectRef2, (Ref.ObjectRef<String>) 1);
                    Map<String, String> map = a4().H;
                    C1837050xnQ c1837050xnQ2 = c1837060xnR.LIZ;
                    c1837050xnQ2.LJIIJ = map;
                    C1838840xqJ.LIZIZ.join().LJIILLIIL(getSupportFragmentManager(), c1837050xnQ2);
                    break;
                }
                break;
        }
    }
}
