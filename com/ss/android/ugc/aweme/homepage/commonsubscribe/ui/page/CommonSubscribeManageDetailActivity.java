package com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.page;

import X.C0XE4;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1309604xf;
import X.C394760FTb;
import X.InterfaceC390170FBk;
import Y.ACListenerS40S0100000_2;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.PermissionControl;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.ServiceAccount;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.Subcategory;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribeChannel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.api.CommonSubscribeApi;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.api.bean.SubscribeManageDetailResponse;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.view.CommonSubscribeSwitchItemView;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.viewmodel.CommonSubscribeManageDetailViewModel;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import io.reactivex.disposables.Disposable;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class CommonSubscribeManageDetailActivity extends C0XE4 {
    public View a;
    public DuxTextView b;
    public CommonSubscribeSwitchItemView c;
    public CommonSubscribeSwitchItemView d;
    public RecyclerView e;
    public final Lazy f = IMExtKt.LJIIIZ(new ALambdaS839S0100000_8(this, 143));
    public final Lazy g = IMExtKt.LJIIIZ(new ALambdaS839S0100000_8(this, 141));
    public final Lazy h = IMExtKt.LJIIIZ(new ALambdaS839S0100000_8(this, 142));

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d1532;
    }

    public final CommonSubscribeManageDetailViewModel X3() {
        return (CommonSubscribeManageDetailViewModel) this.f.getValue();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        ServiceAccount value;
        if (Intrinsics.areEqual(X3().b, "notice_manage_page") && (value = X3().Yk1().getValue()) != null) {
            Intent intent = new Intent();
            intent.putExtra("service_account", value);
            setResult(-1, intent);
        }
        super.finish();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.com60.ui.pag.CommonSubscribeManageDetailActivity", "com_ss_android_ugc_aweme_homepage_commonsubscribe_ui_page_CommonSubscribeManageDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ho.com60.ui.pag.CommonSubscribeManageDetailActivity", "com_ss_android_ugc_aweme_homepage_commonsubscribe_ui_page_CommonSubscribeManageDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Subcategory subcategory;
        SubscribeChannel subscribeChannel;
        Object obj5;
        Object obj6;
        List<SubscribeChannel> channelList;
        Object next;
        Object next2;
        super.onDestroy();
        Disposable disposable = X3().n;
        if (disposable != null) {
            disposable.dispose();
        }
        ServiceAccount serviceAccount = (ServiceAccount) ((LiveData) X3().j.getValue()).getValue();
        ServiceAccount value = X3().Yk1().getValue();
        if (serviceAccount != null && value != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Object value2 = this.g.getValue();
            if (C394760FTb.LIZIZ(value)) {
                obj = "confirm";
            } else {
                obj = "cancel";
            }
            linkedHashMap.put(value2, obj);
            Object value3 = this.h.getValue();
            if (C394760FTb.LJFF(value)) {
                obj2 = "confirm";
            } else {
                obj2 = "cancel";
            }
            linkedHashMap.put(value3, obj2);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Object value4 = this.g.getValue();
            if (C394760FTb.LIZIZ(value) == C394760FTb.LIZIZ(serviceAccount)) {
                obj3 = "hold";
            } else {
                obj3 = "change";
            }
            linkedHashMap2.put(value4, obj3);
            Object value5 = this.h.getValue();
            if (C394760FTb.LJFF(value) == C394760FTb.LJFF(serviceAccount)) {
                obj4 = "hold";
            } else {
                obj4 = "change";
            }
            linkedHashMap2.put(value5, obj4);
            List<Subcategory> subcategoryList = value.getSubcategoryList();
            if (subcategoryList != null) {
                for (Subcategory subcategory2 : subcategoryList) {
                    List<Subcategory> subcategoryList2 = serviceAccount.getSubcategoryList();
                    if (subcategoryList2 != null) {
                        Iterator<T> it = subcategoryList2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next2 = it.next();
                                if (Intrinsics.areEqual(((Subcategory) next2).getId(), subcategory2.getId())) {
                                    break;
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                        subcategory = (Subcategory) next2;
                    } else {
                        subcategory = null;
                    }
                    List<SubscribeChannel> channelList2 = subcategory2.getChannelList();
                    if (channelList2 != null) {
                        for (SubscribeChannel subscribeChannel2 : channelList2) {
                            if (subcategory != null && (channelList = subcategory.getChannelList()) != null) {
                                Iterator<T> it2 = channelList.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        next = it2.next();
                                        if (Intrinsics.areEqual(((SubscribeChannel) next).getId(), subscribeChannel2.getId())) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                subscribeChannel = (SubscribeChannel) next;
                            } else {
                                subscribeChannel = null;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(subcategory2.getId());
                            sb.append('_');
                            sb.append(subscribeChannel2.getId());
                            String strRelease = StringBuilderCache.release(sb);
                            if (C394760FTb.LIZLLL(subscribeChannel2)) {
                                obj5 = "confirm";
                            } else {
                                obj5 = "cancel";
                            }
                            linkedHashMap.put(strRelease, obj5);
                            if (C394760FTb.LIZLLL(subscribeChannel2) == C394760FTb.LIZLLL(subscribeChannel)) {
                                obj6 = "hold";
                            } else {
                                obj6 = "change";
                            }
                            linkedHashMap2.put(strRelease, obj6);
                        }
                    }
                }
            }
            String str = X3().b;
            String id = value.getId();
            String name = value.getName();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("notice_id", id);
            eventMapBuilderNewBuilder.appendParam("notice_name", name);
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            eventMapBuilderNewBuilder.appendParam("click_target_status", linkedHashMap);
            eventMapBuilderNewBuilder.appendParam("is_click_target_change", linkedHashMap2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("notice_msg_setting_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.commonsubscribe.util.CommonSubscribeTracker", "com.ss.android.ugc.aweme.homepage.commonsubscribe.util.CommonSubscribeTracker", "trackNoticeMsgSettingClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "0");
        }
        ImmersionBar.with(this).destroy();
    }

    public final void Y3(ServiceAccount serviceAccount) {
        if (C394760FTb.LIZIZ(serviceAccount)) {
            View view = this.a;
            if (view != null) {
                ViewExtensionsKt.LJIIIIZZ(view);
            }
            DuxTextView duxTextView = this.b;
            if (duxTextView != null) {
                ViewExtensionsKt.makeGone(duxTextView);
                return;
            }
            return;
        }
        View view2 = this.a;
        if (view2 != null) {
            ViewExtensionsKt.makeGone(view2);
        }
        PermissionControl permissionControl = serviceAccount.getPermissionControl();
        if (permissionControl != null && permissionControl.getShowUnSubBotton()) {
            DuxTextView duxTextView2 = this.b;
            if (duxTextView2 == null) {
                return;
            }
            ViewExtensionsKt.LJIIIIZZ(duxTextView2);
            return;
        }
        DuxTextView duxTextView3 = this.b;
        if (duxTextView3 == null) {
            return;
        }
        ViewExtensionsKt.makeGone(duxTextView3);
    }

    /* JADX WARN: Type inference failed for: r0v38, types: [X.0FBj] */
    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra;
        TextView textView;
        ViewGroup.LayoutParams layoutParams;
        String name = CommonSubscribeManageDetailActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        CommonSubscribeManageDetailViewModel commonSubscribeManageDetailViewModelX3 = X3();
        commonSubscribeManageDetailViewModelX3.a = new WeakReference<>(this);
        Intent intent = getIntent();
        Serializable serializable = null;
        if (intent != null) {
            stringExtra = intent.getStringExtra("enter_from");
        } else {
            stringExtra = null;
        }
        commonSubscribeManageDetailViewModelX3.b = stringExtra;
        Intent intent2 = getIntent();
        if (intent2 != null) {
            stringExtra2 = intent2.getStringExtra("service_account_id");
        } else {
            stringExtra2 = null;
        }
        commonSubscribeManageDetailViewModelX3.c = stringExtra2;
        Intent intent3 = getIntent();
        if (intent3 != null) {
            stringExtra3 = intent3.getStringExtra("service_account_name");
        } else {
            stringExtra3 = null;
        }
        commonSubscribeManageDetailViewModelX3.d = stringExtra3;
        Intent intent4 = getIntent();
        if (intent4 != null) {
            bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intent4, "bundle");
        } else {
            bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = null;
        }
        commonSubscribeManageDetailViewModelX3.e = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra;
        ((LiveData) X3().f.getValue()).observe(this, new C1309604xf(new ALambdaS892S0100000_8(this, 169)));
        ((LiveData) X3().g.getValue()).observe(this, new C1309604xf(new ALambdaS892S0100000_8(this, 170)));
        ((LiveData) X3().k.getValue()).observe(this, new C1309604xf(new ALambdaS892S0100000_8(this, 171)));
        ((LiveData) X3().l.getValue()).observe(this, new C1309604xf(new ALambdaS892S0100000_8(this, 172)));
        ((LiveData) X3().f10363m.getValue()).observe(this, new C1309604xf(new ALambdaS892S0100000_8(this, 173)));
        View viewFindViewById = findViewById(R.id.status_bar);
        if (viewFindViewById != null && (layoutParams = viewFindViewById.getLayoutParams()) != null) {
            layoutParams.height = StatusBarUtil.getStatusBarHeight();
        }
        StatusBarUtils.setTransparentSystemUI(this);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
        View viewFindViewById2 = findViewById(R.id.iv_back);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 2313));
        }
        String str = X3().d;
        if (str != null && (textView = (TextView) findViewById(R.id.tv_title)) != null) {
            textView.setText(str);
        }
        final CommonSubscribeManageDetailViewModel commonSubscribeManageDetailViewModelX32 = X3();
        Bundle bundle2 = commonSubscribeManageDetailViewModelX32.e;
        if (bundle2 != null) {
            serializable = bundle2.getSerializable("service_account");
        }
        if ((serializable instanceof ServiceAccount) && serializable != null) {
            ((LiveData) commonSubscribeManageDetailViewModelX32.f.getValue()).setValue(serializable);
            return;
        }
        String str2 = commonSubscribeManageDetailViewModelX32.c;
        if (str2 == null) {
            ((LiveData) commonSubscribeManageDetailViewModelX32.g.getValue()).setValue(Boolean.TRUE);
        } else {
            commonSubscribeManageDetailViewModelX32.n = CommonSubscribeApi.LIZJ(str2, new InterfaceC390170FBk<SubscribeManageDetailResponse>() { // from class: X.0FBj
                @Override // X.InterfaceC390170FBk
                public final void onFailure(Throwable th) {
                    ((LiveData) commonSubscribeManageDetailViewModelX32.g.getValue()).setValue(Boolean.TRUE);
                }

                @Override // X.InterfaceC390170FBk
                public final void onSuccess(SubscribeManageDetailResponse subscribeManageDetailResponse) {
                    ServiceAccount serviceAccountLJJLIIIJLJLI;
                    SubscribeManageDetailResponse subscribeManageDetailResponse2 = subscribeManageDetailResponse;
                    if (subscribeManageDetailResponse2 != null && (serviceAccountLJJLIIIJLJLI = subscribeManageDetailResponse2.LJJLIIIJLJLI()) != null) {
                        ((LiveData) commonSubscribeManageDetailViewModelX32.f.getValue()).setValue(serviceAccountLJJLIIIJLJLI);
                    } else {
                        ((LiveData) commonSubscribeManageDetailViewModelX32.g.getValue()).setValue(Boolean.TRUE);
                    }
                }
            });
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CommonSubscribeManageDetailActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
