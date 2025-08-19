package com.ss.android.ugc.aweme.lab.ui;

import X.AbstractC1830530xcu;
import X.C01Z8;
import X.C0XE4;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1828920xaJ;
import X.C1828960xaN;
import X.C1830540xcv;
import X.C1830580xcz;
import X.C1830590xd0;
import X.C1830600xd1;
import X.C1830670xd8;
import X.C1830800xdL;
import X.C2244551CmQ;
import X.InterfaceC1830790xdK;
import X.InterfaceC817150Vuo;
import Y.ACListenerS29S1100000_2;
import Y.ACListenerS40S0100000_2;
import Y.AContinuationS681S0100000_36;
import Y.ASListenerS24S0100000_36;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lab.model.DouLabType;
import com.ss.android.ugc.aweme.lab.model.data.Idea;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class DouLabActivity extends C0XE4 implements InterfaceC1830790xdK {
    public C1828920xaJ c;
    public Map<Integer, View> a = new LinkedHashMap();
    public final C1830800xdL b = new C2244551CmQ<C1830580xcz, InterfaceC1830790xdK>() { // from class: X.0xdL
        @Override // X.C2244551CmQ
        public final void showLoading() {
            ((InterfaceC1830790xdK) this.mView).showLoading();
        }

        {
            bindModel(new C1830580xcz());
        }

        @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
        public final void onSuccess() {
            T t2;
            K k = this.mView;
            if (k != 0 && (t2 = this.mModel) != 0) {
                Object data = t2.getData();
                Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                ((InterfaceC1830790xdK) k).W50((C1828960xaN) data);
            }
        }

        @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
        public final void onFailed(Exception exc) {
            K k = this.mView;
            if (k != 0 && this.mModel != 0 && exc != null) {
                ((InterfaceC1830790xdK) k).showLoadError(exc);
            }
        }

        @Override // X.C2244551CmQ
        public final boolean sendRequest(Object... params) {
            Intrinsics.checkNotNullParameter(params, "params");
            return super.sendRequest(params);
        }
    };
    public final LinearLayoutManager d = new LinearLayoutManager(this);
    public final Set<String> e = new LinkedHashSet();

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d326c;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // X.InterfaceC1830790xdK
    public final void showLoading() {
        ((DmtStatusView) _$_findCachedViewById(R.id.y0f)).showLoading();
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
        C1828920xaJ c1828920xaJ = this.c;
        if (c1828920xaJ != null) {
            c1828920xaJ.notifyDataSetChanged();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtil.setStatusBarColor(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary));
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lab4.ui.DouLabActivity", "com_ss_android_ugc_aweme_lab_ui_DouLabActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.lab4.ui.DouLabActivity", "com_ss_android_ugc_aweme_lab_ui_DouLabActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void X3() {
        Idea idea;
        String str;
        int iFindLastVisibleItemPosition = this.d.findLastVisibleItemPosition();
        int iFindFirstVisibleItemPosition = this.d.findFirstVisibleItemPosition();
        if (iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
            return;
        }
        while (true) {
            C1828920xaJ c1828920xaJ = this.c;
            if (c1828920xaJ != null) {
                int itemViewType = c1828920xaJ.getItemViewType(iFindFirstVisibleItemPosition);
                if (itemViewType != 0) {
                    if (itemViewType == 2 || itemViewType == 3 || itemViewType == 4 || itemViewType == 5) {
                        if (c1828920xaJ.a.LIZIZ() != 0) {
                            idea = (Idea) ((ArrayList) c1828920xaJ.a.LIZ).get(iFindFirstVisibleItemPosition - 2);
                        } else {
                            idea = (Idea) ((ArrayList) c1828920xaJ.a.LIZ).get(iFindFirstVisibleItemPosition - 1);
                        }
                    }
                } else {
                    idea = (Idea) ((ArrayList) c1828920xaJ.a.LIZ).get(iFindFirstVisibleItemPosition - 1);
                }
                if (idea != null && idea.getIdeaId() != null) {
                    Set<String> set = this.e;
                    String ideaId = idea.getIdeaId();
                    Intrinsics.checkNotNull(ideaId);
                    if (!set.contains(ideaId)) {
                        Set<String> set2 = this.e;
                        String ideaId2 = idea.getIdeaId();
                        Intrinsics.checkNotNull(ideaId2);
                        set2.add(ideaId2);
                        EventMapBuilder eventMapBuilder = new EventMapBuilder();
                        eventMapBuilder.appendParam("function_id", idea.getIdeaId());
                        eventMapBuilder.appendParam("function_name", idea.getTitle());
                        if (idea.getLabType() == DouLabType.OUTER) {
                            str = "outer";
                        } else {
                            str = "inner";
                        }
                        eventMapBuilder.appendParam("function_type", str);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("lab_function_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.lab.ui.DouLabActivity", "com.ss.android.ugc.aweme.lab.ui.DouLabActivity", "filterVisible", "()V", "0");
                    }
                }
            }
            if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                iFindFirstVisibleItemPosition++;
            } else {
                return;
            }
        }
    }

    @Override // X.InterfaceC1830790xdK
    public final void showLoadError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        ((DmtStatusView) _$_findCachedViewById(R.id.y0f)).showError(true);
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

    @Override // X.InterfaceC1830790xdK
    public final void W50(C1828960xaN data) {
        Intrinsics.checkNotNullParameter(data, "data");
        _$_findCachedViewById(R.id.y0f).setVisibility(8);
        if (data.LIZ() == 0 && data.LIZIZ() == 0) {
            ((DmtStatusView) _$_findCachedViewById(R.id.y0f)).showEmpty();
            return;
        }
        C1828920xaJ c1828920xaJ = this.c;
        if (c1828920xaJ != null) {
            c1828920xaJ.notifyDataSetChanged();
        }
        Task.delay(100L).continueWith(new AContinuationS681S0100000_36(this, 30), Task.UI_THREAD_EXECUTOR);
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Throwable {
        String name = DouLabActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        LJJ(this);
        ((TextTitleBar) _$_findCachedViewById(R.id.vv7)).setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0xcw
            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view) {
            }

            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                this.a.finish();
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this), R.layout.__res_0x7f0d3313, null, false);
        DmtStatusView.Builder builder = new DmtStatusView.Builder(this);
        builder.setEmptyView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        builder.LJ(R.string.load_status_click_retry, new ACListenerS40S0100000_2(this, 3011));
        builder.useDefaultLoadingView();
        ((DmtStatusView) _$_findCachedViewById(R.id.y0f)).setBuilder(builder);
        _$_findCachedViewById(R.id.status_bar).getLayoutParams().height = StatusBarUtil.getStatusBarHeight();
        ((RecyclerView) _$_findCachedViewById(R.id.ox0)).setLayoutManager(this.d);
        this.c = new C1828920xaJ(getModel().b);
        ((RecyclerView) _$_findCachedViewById(R.id.ox0)).setAdapter(this.c);
        ((RecyclerView) _$_findCachedViewById(R.id.ox0)).addOnScrollListener(new ASListenerS24S0100000_36(this, 5));
        String doulabUseInformationUrl = C01Z8.LIZIZ.LIZ.getDoulabUseInformationUrl();
        if (TextUtils.isEmpty(doulabUseInformationUrl)) {
            _$_findCachedViewById(R.id.ga2).setVisibility(8);
        } else {
            _$_findCachedViewById(R.id.ga2).setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ga1), new ACListenerS29S1100000_2(this, doulabUseInformationUrl, 30));
        }
        sendRequest(new Object[0]);
        C1830590xd0 c1830590xd0 = C1830590xd0.LIZLLL;
        if (c1830590xd0.LIZ(true)) {
            c1830590xd0.LIZIZ = Boolean.FALSE;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Map<String, ? extends AbstractC1830530xcu> map = C1830670xd8.LIZ;
            for (AbstractC1830530xcu abstractC1830530xcu : C1830540xcv.LIZ().values()) {
                if (abstractC1830530xcu.LIZJ() == DouLabType.OUTER) {
                    if (abstractC1830530xcu.LIZLLL() && c1830590xd0.LJI(abstractC1830530xcu.LIZ())) {
                        linkedHashSet.add(abstractC1830530xcu.LIZ());
                    }
                } else if (abstractC1830530xcu.LIZLLL()) {
                    linkedHashSet.add(abstractC1830530xcu.LIZ());
                }
            }
            C1830600xd1 c1830600xd1 = c1830590xd0.LIZ;
            c1830600xd1.getClass();
            c1830600xd1.LIZ.storeString("_&last_pool", GsonProtectorUtils.toJson(c1830600xd1.LIZIZ, linkedHashSet));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_douyin_lab", new EventMapBuilder().builder(), "com.ss.android.ugc.aweme.lab.ui.DouLabActivity", "com.ss.android.ugc.aweme.lab.ui.DouLabActivity", "com_ss_android_ugc_aweme_lab_ui_DouLabActivity__onCreate$___twin___", "(Landroid/os/Bundle;)V", "0");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), DouLabActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
