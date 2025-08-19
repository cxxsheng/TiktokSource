package com.ss.android.ugc.aweme.contact.ui;

import X.C0BDA;
import X.C0BH0;
import X.C0G80;
import X.C0IT7;
import X.C105T;
import X.C1105510elW;
import X.C1146250fpE;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1272600j71;
import X.C1289380jY5;
import X.C19317010az;
import X.C19317110b0;
import X.C19317810b7;
import X.C19319010bJ;
import X.C19329410cz;
import X.C19329810d3;
import X.C19330810dD;
import X.C19342510f6;
import X.C19343610fH;
import X.C19344110fM;
import X.C19440210ur;
import X.C19440310us;
import X.C2178201A6l;
import X.C780060Uc5;
import X.C784780Ujh;
import X.C784790Uji;
import X.C784800Ujj;
import X.C784820Ujl;
import X.C821120W2x;
import X.C821180W3d;
import X.C901003Xh;
import X.InterfaceC1239460iFZ;
import X.InterfaceC1512505pI;
import X.InterfaceC19318110bA;
import X.InterfaceC19328310co;
import X.InterfaceC19333710dg;
import X.InterfaceC817150Vuo;
import X.InterfaceC821190W3e;
import Y.ACListenerS19S0200000_6;
import Y.ACallableS1S1001000_19;
import Y.AObjectS316S0100000_25;
import Y.AObjectS342S0200000_38;
import Y.AObjectS744S0100000_25;
import Y.ARunnableS169S0200000_38;
import Y.ARunnableS374S0100000_38;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.apm.ApmAgent;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.contact.adapter.ContactsFollowedHeader;
import com.ss.android.ugc.aweme.contact.adapter.holder.rightbtn.ContactCellRightBtnModule;
import com.ss.android.ugc.aweme.contact.permission.delegate.ContactPermissionDelegate;
import com.ss.android.ugc.aweme.contact.ui.ContactsActivity;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.notice.api.bean.NotificationIndicator;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.promotion.api.campaign.service.SocialCampaignServiceObj;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.task.business.BizContactFollowTaskServiceImpl;
import com.ss.android.ugc.aweme.task.business.IBizContactFollowTaskService;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.aweme.widget.RoundCornerFrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public class ContactsActivity extends AmeSSActivity implements InterfaceC1239460iFZ<User>, InterfaceC1512505pI, InterfaceC821190W3e {
    public static final /* synthetic */ int v = 0;
    public String a = "";
    public final InterfaceC19328310co b;
    public final String c;
    public TextTitleBar d;
    public C19329410cz e;
    public RelativeLayout f;
    public boolean g;
    public C821180W3d h;
    public C19342510f6 i;
    public final HashSet<String> j;
    public RecyclerView k;
    public SwipeRefreshLayout l;

    /* renamed from: m, reason: collision with root package name */
    public C19317010az<User> f9263m;
    public DmtStatusView n;
    public boolean o;
    public C1105510elW p;
    public final IBizContactFollowTaskService q;
    public ContactFollowTaskView r;
    public List<C0BH0> s;

    /* renamed from: t, reason: collision with root package name */
    public RoundCornerFrameLayout f9264t;
    public LinearLayout u;

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<User> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() throws JSONException {
        super.onPause();
        SparseIntArray sparseIntArray = C19329810d3.LIZ;
        C1289380jY5.LJFF(1, "fans", "contact", null);
    }

    @Override // X.C0XH9
    public final void showLoading() {
        if (!isViewValid()) {
            return;
        }
        C19329810d3.LIZ(1, "contact");
    }

    public final void Y3() {
        if (this.i == null) {
            C19342510f6 c19342510f6 = new C19342510f6(this.c);
            this.i = c19342510f6;
            c19342510f6.LJJ(this);
            this.i.bindModel(new C19344110fM(this.c));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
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

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        if (!isViewValid()) {
            return;
        }
        this.f9263m.showLoadMoreLoading();
        C19329810d3.LIZ(4, "contact");
    }

    @Override // X.InterfaceC821190W3e
    public final void t0() {
        C780060Uc5.LIZ("ContactsActivity", "onUploadFailed");
        this.g = false;
        this.b.LJIIZILJ(new C784790Uji(this.c, 0, 0));
        showEmptyView();
    }

    public ContactsActivity() {
        IBizContactFollowTaskService iBizContactFollowTaskServiceLIZLLL;
        InterfaceC19328310co relationListPerformanceMonitor = RelationService.INSTANCE.getRelationListPerformanceMonitor();
        this.b = relationListPerformanceMonitor;
        this.c = relationListPerformanceMonitor.getUniqueKey();
        this.g = false;
        this.j = new HashSet<>();
        this.o = false;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBizContactFollowTaskService.class, false);
        if (serviceFromMap != null) {
            iBizContactFollowTaskServiceLIZLLL = (IBizContactFollowTaskService) serviceFromMap;
        } else {
            iBizContactFollowTaskServiceLIZLLL = BizContactFollowTaskServiceImpl.LIZLLL();
        }
        this.q = iBizContactFollowTaskServiceLIZLLL;
    }

    @Override // X.InterfaceC821190W3e
    public final void LC() {
        C780060Uc5.LIZ("ContactsActivity", "onUploadSuccess");
        this.g = false;
        this.b.LJIIZILJ(new C784790Uji(this.c, 1, 0));
        Y3();
        TimonTransmit.android_view_View_postDelayed(this.n, new ARunnableS374S0100000_38(this, 1), 200L);
        SharePrefCache.inst().getIsContactsUploaded().LIZLLL(Boolean.TRUE, false);
    }

    public final void c4() {
        C19342510f6 c19342510f6 = this.i;
        if (c19342510f6 != null) {
            c19342510f6.sendRequest(1);
        }
        C19317010az<User> c19317010az = this.f9263m;
        if (c19317010az != null) {
            RecyclerView recyclerView = this.k;
            c19317010az.getClass();
            if (recyclerView != null && recyclerView.getContext() != null) {
                for (int iLIZIZ = c19317010az.f3941J.LIZIZ(-2); iLIZIZ > 0; iLIZIZ--) {
                    ((ArrayList) c19317010az.K).add(c19317010az.LLLZI(recyclerView));
                }
            }
        }
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        if (this.i != null) {
            this.b.LJIILL(new C784780Ujh(20, -2, 1, 0, this.c, this.a));
            this.i.sendRequest(4);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.con21.ui.con56", "com_ss_android_ugc_aweme_contact_ui_ContactsActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.con21.ui.con56", "com_ss_android_ugc_aweme_contact_ui_ContactsActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void showEmptyView() {
        List<C0BH0> list;
        this.n.setVisibility(0);
        this.n.showEmpty();
        C19317110b0.LIZ.getClass();
        if (C19317110b0.LIZ().LIZ() || ((list = this.s) != null && ((ArrayList) list).isEmpty())) {
            this.f9264t.setVisibility(8);
        } else {
            this.f9264t.setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("this=");
        sb.append(hashCode());
        sb.append(", finish");
        C780060Uc5.LIZ("ContactsActivity", StringBuilderCache.release(sb));
        if (TextUtils.equals(this.a, "recommend_contact")) {
            overridePendingTransition(R.anim.__res_0x7f0100ee, R.anim.bottom_out);
        }
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("login_action_bundle") && intent.getBooleanExtra("login_notify_popup", false)) {
            AccountProxyService.loginService().LJJJJLI(GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intent, "login_action_bundle"));
        } else {
            C1272600j71.LIZ(this);
        }
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() throws JSONException {
        if (!isViewValid()) {
            return;
        }
        SparseIntArray sparseIntArray = C19329810d3.LIZ;
        C1289380jY5.LJI("fans", "contact", null);
        this.l.setRefreshing(false);
        this.f9263m.setData(null);
        this.f9263m.LLLLZLLLI();
        this.f9263m.resetLoadMoreState();
        showEmptyView();
        a4(true, true);
        if (!this.o) {
            this.o = true;
            SocialCampaignServiceObj.INSTANCE.getSocialCampaignManager().LJFF(getIntent().getExtras());
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        SparseIntArray sparseIntArray;
        int iIndexOfKey;
        super.onDestroy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("this=");
        sb.append(hashCode());
        sb.append(", onDestroy");
        C780060Uc5.LIZ("ContactsActivity", StringBuilderCache.release(sb));
        this.g = false;
        C19342510f6 c19342510f6 = this.i;
        if (c19342510f6 != null) {
            c19342510f6.unBindView();
        }
        C821180W3d c821180W3d = this.h;
        if (c821180W3d != null) {
            c821180W3d.unBindView();
        }
        C19317010az<User> c19317010az = this.f9263m;
        if (c19317010az != null) {
            Iterator it = ((HashSet) c19317010az.M).iterator();
            while (it.hasNext()) {
                C19317810b7 c19317810b7 = (C19317810b7) it.next();
                Iterator it2 = ((ArrayList) c19317810b7.l.LIZ).iterator();
                while (it2.hasNext()) {
                    ((InterfaceC19318110bA) it2.next()).onDestroy();
                }
                ContactCellRightBtnModule contactCellRightBtnModule = c19317810b7.k;
                if (contactCellRightBtnModule != null) {
                    contactCellRightBtnModule.LJ = null;
                    contactCellRightBtnModule.LJFF = null;
                }
            }
            ((HashSet) c19317010az.M).clear();
        }
        ImmersionBar.with(this).destroy();
        this.b.LIZJ(this.c);
        SparseIntArray sparseIntArray2 = C19329810d3.LIZ;
        int iLIZIZ = C19329810d3.LIZIZ("contact");
        if (-1 != iLIZIZ && (iIndexOfKey = (sparseIntArray = C19329810d3.LIZ).indexOfKey(iLIZIZ)) >= 0) {
            sparseIntArray.removeAt(iIndexOfKey);
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        this.b.LJIIIIZZ(this.c);
        int iLIZ = C2178201A6l.LIZ(getApplicationContext(), exc);
        SparseIntArray sparseIntArray = C19329810d3.LIZ;
        C1289380jY5.LIZIZ(iLIZ, "fans", "contact", null);
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) throws JSONException {
        if (!isViewValid()) {
            return;
        }
        a4(false, true);
        int iLIZ = C2178201A6l.LIZ(getApplicationContext(), exc);
        SparseIntArray sparseIntArray = C19329810d3.LIZ;
        C1289380jY5.LIZIZ(iLIZ, "fans", "contact", null);
        this.l.setRefreshing(false);
        if (this.f9263m.mItems == null) {
            showEmptyView();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("this=");
        sb.append(hashCode());
        sb.append(", onCreate");
        C780060Uc5.LIZ("ContactsActivity", StringBuilderCache.release(sb));
        this.b.LJIIL(this.c, "activityOnCreate", new AObjectS342S0200000_38(this, bundle, 0));
    }

    @Subscribe
    public void onFollowStatusUpdate(FollowStatus followStatus) {
        User user;
        if (isViewValid()) {
            C19317010az<User> c19317010az = this.f9263m;
            c19317010az.getClass();
            int iLLLZIL = c19317010az.LLLZIL(followStatus.getUserId());
            if (iLLLZIL != -1 && iLLLZIL < c19317010az.mItems.size() && (user = c19317010az.mItems.get(iLLLZIL)) != null) {
                user.setFollowStatus(followStatus.getFollowStatus());
                c19317010az.L.put(user.getUid(), Boolean.TRUE);
            }
            int iLLLZIL2 = this.f9263m.LLLZIL(followStatus.getUserId());
            if (iLLLZIL2 != -1) {
                if (this.f9263m.LLLLZIL()) {
                    iLLLZIL2++;
                }
                this.f9263m.notifyItemChanged(iLLLZIL2);
                if (this.p != null) {
                    if (followStatus.getFollowStatus() != 1 && followStatus.getFollowStatus() != 2 && followStatus.getFollowStatus() != 4) {
                        return;
                    }
                    this.q.LIZJ(followStatus.getUserId(), new AObjectS744S0100000_25(this, 0));
                }
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void a4(boolean z, boolean z2) throws JSONException {
        int i;
        String str;
        JSONObject jSONObject = new JSONObject();
        if (z2) {
            i = 1;
        } else {
            i = 0;
        }
        try {
            jSONObject.put("empty", i);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con21.ui.con56", "mocon17licon2", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ApmAgent.monitorEvent("aweme_contacts_list_content_monitor", jSONObject, null, null);
        JSONObject jSONObject2 = new JSONObject();
        if (z) {
            str = "success";
        } else {
            str = "fail";
        }
        try {
            jSONObject2.put("load_result", str);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.con21.ui.con56", "mocon17lilo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        ApmAgent.monitorEvent("aweme_contacts_list_load_monitor", jSONObject2, null, null);
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<User> list, boolean z) {
        if (list == null) {
            return;
        }
        for (User user : list) {
            if (!(user instanceof ContactsFollowedHeader) && !this.j.contains(user.getUid())) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("contacts_friends_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.contact.ui.ContactsActivity", "com.ss.android.ugc.aweme.contact.ui.ContactsActivity", "onLoadLatestResult", "(Ljava/util/List;Z)V", "0");
                this.j.add(user.getUid());
            }
        }
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<User> list, boolean z) {
        if (!isViewValid()) {
            return;
        }
        SparseIntArray sparseIntArray = C19329810d3.LIZ;
        C1289380jY5.LJI("fans", "contact", null);
        this.f9263m.resetLoadMoreState();
        if (this.k.isComputingLayout()) {
            TimonTransmit.android_view_View_post(this.k, new ARunnableS169S0200000_38(list, this, 1));
        } else {
            this.f9263m.LLLLZI(list);
        }
        this.n.setVisibility(8);
        this.f9264t.setVisibility(8);
        if (!z) {
            this.f9263m.LLLLLLLLLL();
            C19317010az<User> c19317010az = this.f9263m;
            c19317010az.o = null;
            c19317010az.H = null;
        } else {
            this.f9263m.resetLoadMoreState();
            C19317010az<User> c19317010az2 = this.f9263m;
            c19317010az2.o = this;
            c19317010az2.H = this;
        }
        this.f9263m.I = z;
        for (User user : list) {
            if (!(user instanceof ContactsFollowedHeader) && !this.j.contains(user.getUid())) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("contacts_friends_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.contact.ui.ContactsActivity", "com.ss.android.ugc.aweme.contact.ui.ContactsActivity", "onLoadMoreResult", "(Ljava/util/List;Z)V", "0");
                this.j.add(user.getUid());
            }
        }
        this.b.LJIIIIZZ(this.c);
    }

    public static void X3(final ContactsActivity contactsActivity, Bundle bundle) {
        Boolean bool;
        double d;
        boolean z;
        String stringExtra = "";
        if (contactsActivity.getIntent().hasExtra("enter_from")) {
            String stringExtra2 = contactsActivity.getIntent().getStringExtra("enter_from");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            contactsActivity.a = stringExtra2;
        }
        contactsActivity.b.LJIIIZ(new C784800Ujj(contactsActivity.c, contactsActivity.a));
        C19343610fH c19343610fH = C19343610fH.LIZIZ;
        if (!c19343610fH.LIZIZ().LIZ()) {
            C19440310us.LIZ.getClass();
            SharedPreferences sharedPreferencesLIZ = C19440210ur.LIZ();
            if (sharedPreferencesLIZ != null) {
                z = sharedPreferencesLIZ.getBoolean("key_has_granted_any_uid_permission", false);
            } else {
                z = false;
            }
            int iLIZLLL = c19343610fH.LIZIZ().LIZLLL();
            if (!z && iLIZLLL == 2) {
                ContactPermissionDelegate.LIZ.getClass();
                ContactPermissionDelegate.LJII(true);
            } else {
                Activity validTopActivity = ActivityStack.getValidTopActivity();
                if (validTopActivity != null) {
                    if (TextUtils.equals(contactsActivity.a, "personal_info_page")) {
                        UIUtils.displayToast(validTopActivity, R.string.__res_0x7f111ed6);
                    } else {
                        InterfaceC19333710dg interfaceC19333710dgLIZ = c19343610fH.LIZ();
                        TokenCert tokenCertWith = TokenCert.with("bpea-contact_intercept_dialog_when_enter_contact_activity");
                        C1146250fpE c1146250fpE = new C1146250fpE();
                        c1146250fpE.LIZJ(contactsActivity.a);
                        C821120W2x c821120W2x = new C821120W2x(validTopActivity, tokenCertWith, c1146250fpE.LIZ());
                        c821120W2x.LJ = true;
                        c821120W2x.LJFF = false;
                        c821120W2x.LJI = false;
                        interfaceC19333710dgLIZ.LJIIJ(c821120W2x.LIZ());
                    }
                }
                contactsActivity.finish();
            }
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(contactsActivity, R.layout.__res_0x7f0d0a8d);
        new ContactsActivity_ViewBinding(contactsActivity, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(contactsActivity.getWindow()));
        if (!contactsActivity.isFinishing()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enter ");
            sb.append(contactsActivity.a);
            C780060Uc5.LIZ("ContactsActivity", StringBuilderCache.release(sb));
            if (contactsActivity.getIntent() != null) {
                stringExtra = contactsActivity.getIntent().getStringExtra("enter_method");
            }
            C105T mobService = c19343610fH.getMobService();
            C1146250fpE c1146250fpE2 = new C1146250fpE();
            c1146250fpE2.LIZJ(contactsActivity.a);
            c1146250fpE2.LIZLLL("enter_method", stringExtra);
            mobService.LIZ(c1146250fpE2.LIZ());
            TrackerAttributionWrapper.LIZLLL("address_list_show", "com.ss.android.ugc.aweme.contact.ui.ContactsActivity", "com.ss.android.ugc.aweme.contact.ui.ContactsActivity", "initData", "()V", "0");
            SocialCampaignServiceObj.INSTANCE.getSocialCampaignManager().LJ(contactsActivity.getIntent().getExtras(), contactsActivity);
            if (contactsActivity.q.LIZIZ()) {
                ALog.i("ContactsActivity", "incentive : request task when enter page");
                contactsActivity.q.LIZ(new AObjectS316S0100000_25(contactsActivity, 1));
            }
            HashMap map = (HashMap) contactsActivity.getIntent().getSerializableExtra("mob_map");
            if ((map != null && "true".equals(map.get("incentive_info"))) || "true".equals(contactsActivity.getIntent().getStringExtra("incentive_info"))) {
                bool = Boolean.FALSE;
            } else {
                bool = Boolean.TRUE;
            }
            if (bool.booleanValue()) {
                ALog.i("ContactsActivity", "incentive : page param invalid");
            } else if (c19343610fH.LIZIZ().LIZ()) {
                TaskServiceImpl.LJJII();
            }
            User curUser = AccountProxyService.userService().getCurUser();
            if (!SharePrefCache.inst().getHasEnterBindPhone().getCache().booleanValue() && !curUser.isPhoneBinded()) {
                contactsActivity.f.setVisibility(0);
            } else {
                contactsActivity.f.setVisibility(8);
            }
            if (TextUtils.equals(contactsActivity.a, "recommend_contact")) {
                contactsActivity.d.getBackBtn().setImageResource(R.drawable.__res_0x7f0873d2);
            }
            contactsActivity.d.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.10d1
                @Override // X.InterfaceC817150Vuo
                public final void onEndBtnClick(View view) {
                }

                @Override // X.InterfaceC817150Vuo
                public final void onBackClick(View view) {
                    this.a.onBackPressed();
                }
            });
            contactsActivity.d.setTitle(contactsActivity.getText(R.string.__res_0x7f111ebc));
            contactsActivity.d.setTitleColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(contactsActivity.getResources(), R.color.TextPrimary));
            C19317110b0.LIZ.getClass();
            if (C19317110b0.LIZ().LIZ()) {
                RoundCornerFrameLayout roundCornerFrameLayout = contactsActivity.f9264t;
                if (roundCornerFrameLayout != null) {
                    roundCornerFrameLayout.setVisibility(8);
                }
            } else {
                contactsActivity.s = C19330810dD.LIZ(contactsActivity);
                RoundCornerFrameLayout roundCornerFrameLayout2 = contactsActivity.f9264t;
                if (roundCornerFrameLayout2 != null) {
                    roundCornerFrameLayout2.setRadius(C901003Xh.LIZ(12.0f));
                    List<C0BH0> list = contactsActivity.s;
                    if (list == null || ((ArrayList) list).isEmpty()) {
                        contactsActivity.f9264t.setVisibility(8);
                    } else {
                        Iterator it = ((ArrayList) contactsActivity.s).iterator();
                        while (it.hasNext()) {
                            C0BH0 c0bh0 = (C0BH0) it.next();
                            if (c0bh0 != null) {
                                C0BDA c0bda = new C0BDA(contactsActivity);
                                c0bda.LIZ(c0bh0);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0bda, new ACListenerS19S0200000_6(c0bh0, contactsActivity, 80));
                                contactsActivity.u.addView(c0bda, new ViewGroup.LayoutParams(-1, -2));
                            }
                        }
                        if (((ArrayList) contactsActivity.s).size() > 1) {
                            d = 8;
                        } else {
                            d = 0;
                        }
                        int iDp2px = UnitUtils.dp2px(d);
                        contactsActivity.u.setPadding(0, iDp2px, 0, iDp2px);
                    }
                }
            }
            if (NoticeManager.LJIIIIZZ(4)) {
                NoticeManager.LIZ("ContactsActivity_initData1", 4);
                IMLog2.INSTANCE.getDelegate().logPostUnread(4, 0, "ContactsActivity clear NOTIFICATION_CONTACTS");
                EventBusWrapper.post(new NotificationIndicator("ContactsActivity_initData", 4));
            }
            if (NoticeManager.LJIIIIZZ(102)) {
                NoticeManager.LIZ("ContactsActivity_initData2", 102);
                IMLog2.INSTANCE.getDelegate().logPostUnread(102, 0, "ContactsActivity clear NOTIFICATION_CONTACT_UNREAD_DOT");
                EventBusWrapper.post(new NotificationIndicator("ContactsActivity_initData", 102));
            }
            C19317110b0.LIZ.getClass();
            if (C19317110b0.LIZ().LIZ()) {
                DmtStatusView dmtStatusView = contactsActivity.n;
                DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(contactsActivity);
                builderCreateDefaultBuilder.setEmptyView(LayoutInflater.from(contactsActivity).inflate(R.layout.__res_0x7f0d0a9a, (ViewGroup) null));
                dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            } else {
                DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(contactsActivity);
                builder.LIZLLL(R.drawable.__res_0x7f0840be);
                builder.title(R.string.__res_0x7f1150e1);
                builder.LIZJ(C19343610fH.LIZIZ.LIZLLL().LIZLLL().LIZIZ());
                DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
                DmtStatusView dmtStatusView2 = contactsActivity.n;
                DmtStatusView.Builder builderCreateDefaultBuilder2 = DmtStatusView.Builder.createDefaultBuilder(contactsActivity);
                builderCreateDefaultBuilder2.setEmptyViewStatus(dmtDefaultStatusBuild);
                dmtStatusView2.setBuilder(builderCreateDefaultBuilder2);
            }
            C19317010az<User> c19317010az = new C19317010az<>(contactsActivity.a, contactsActivity, contactsActivity.c, contactsActivity);
            contactsActivity.f9263m = c19317010az;
            c19317010az.o = contactsActivity;
            c19317010az.H = contactsActivity;
            c19317010az.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(contactsActivity.getResources(), R.color.__res_0x7f060198);
            C19317010az<User> c19317010az2 = contactsActivity.f9263m;
            c19317010az2.B = new PopupWindow.OnDismissListener() { // from class: X.10cy
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    SwipeRefreshLayout swipeRefreshLayout;
                    ContactsActivity contactsActivity2 = this.a;
                    if (contactsActivity2.isViewValid() && contactsActivity2.n != null && (swipeRefreshLayout = contactsActivity2.l) != null) {
                        swipeRefreshLayout.setVisibility(4);
                        contactsActivity2.showEmptyView();
                    }
                }
            };
            c19317010az2.C = new C19319010bJ(contactsActivity);
            WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(contactsActivity);
            wrapLinearLayoutManager.setOrientation(1);
            contactsActivity.k.setLayoutManager(wrapLinearLayoutManager);
            contactsActivity.k.setOverScrollMode(2);
            RecyclerView.ItemAnimator itemAnimator = contactsActivity.k.getItemAnimator();
            if (itemAnimator instanceof SimpleItemAnimator) {
                ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
            }
            contactsActivity.e = new C19329410cz(contactsActivity, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(contactsActivity), R.layout.__res_0x7f0d0a98, contactsActivity.k, false));
            contactsActivity.k.setAdapter(contactsActivity.f9263m);
            FpsMonitorFactory.LIZ(contactsActivity.a).startRecyclerView(contactsActivity.k);
            contactsActivity.n.showLoading();
            contactsActivity.l.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.10d0
                @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
                public final void onRefresh() {
                    ContactsActivity contactsActivity2 = this.a;
                    if (!contactsActivity2.g) {
                        contactsActivity2.Y3();
                        contactsActivity2.c4();
                    } else {
                        contactsActivity2.l.setRefreshing(false);
                    }
                }
            });
            C821180W3d c821180W3d = new C821180W3d();
            contactsActivity.h = c821180W3d;
            c821180W3d.LJJ(contactsActivity);
            C821180W3d c821180W3d2 = contactsActivity.h;
            final String str = contactsActivity.a;
            c821180W3d2.bindModel(new C0G80(str) { // from class: X.0W3p
                public final String a;

                @Override // X.C0G80
                public final boolean checkParams(Object... objArr) {
                    return true;
                }

                {
                    this.a = "";
                    this.a = str;
                }

                @Override // X.C0G80
                public final boolean sendRequest(Object... objArr) {
                    if (C821310W3q.LIZ == null) {
                        synchronized (C821310W3q.class) {
                            if (C821310W3q.LIZ == null) {
                                C821310W3q.LIZ = new C821310W3q();
                            }
                        }
                    }
                    C821310W3q c821310W3q = C821310W3q.LIZ;
                    WeakHandler weakHandler = this.mHandler;
                    String str2 = this.a;
                    c821310W3q.getClass();
                    C1008460cEz.LIZIZ().LIZ(weakHandler, new ACallableS1S1001000_19(str2, 0), 0);
                    return super.sendRequest(objArr);
                }
            });
            contactsActivity.g = true;
            contactsActivity.b.LJ(new C784780Ujh(0, -1, 0, 0, contactsActivity.c, contactsActivity.a));
            if (contactsActivity.getIntent() != null && contactsActivity.getIntent().getBooleanExtra("just_granted_read_contacts", false)) {
                C821180W3d c821180W3d3 = contactsActivity.h;
                c821180W3d3.a.add(Long.valueOf(System.currentTimeMillis()));
                c821180W3d3.sendRequest(new Object[0]);
            } else {
                contactsActivity.h.sendRequest(new Object[0]);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("this=");
            sb2.append(contactsActivity.hashCode());
            sb2.append(", send upload request. current Activity stack length=");
            sb2.append(ActivityStack.getActivityStack().length);
            C780060Uc5.LIZ("ContactsActivity", StringBuilderCache.release(sb2));
            if (!NetworkUtils.isNetworkAvailable(contactsActivity)) {
                UIUtils.displayToast(contactsActivity, R.string.__res_0x7f111ebd);
            }
        }
    }

    public static Intent Z3(Context context, String str, boolean z) {
        Intent intent = new Intent(context, (Class<?>) ContactsActivity.class);
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("enter_from", str);
        }
        intent.putExtra("just_granted_read_contacts", z);
        intent.putExtra("enter_method", "click_button");
        return intent;
    }

    @Override // X.InterfaceC1239460iFZ
    public final void QJ0(List list, int i, boolean z) throws JSONException {
        if (!isViewValid()) {
            return;
        }
        ((LinkedHashMap) ((C0IT7) ViewModelProviders.of(this).get(C0IT7.class)).a).clear();
        C780060Uc5.LIZ("ContactsActivity", "onRefreshResult");
        SparseIntArray sparseIntArray = C19329810d3.LIZ;
        C1289380jY5.LJI("fans", "contact", null);
        this.l.setRefreshing(false);
        if (list == null) {
            showEmptyView();
        } else {
            C19329410cz c19329410cz = this.e;
            if (c19329410cz != null && i > 0) {
                String strValueOf = String.valueOf(i);
                DmtTextView dmtTextView = c19329410cz.a;
                ContactsActivity contactsActivity = c19329410cz.b;
                Object[] objArr = new Object[1];
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strValueOf);
                    sb.append("+");
                    strValueOf = StringBuilderCache.release(sb);
                }
                objArr[0] = strValueOf;
                dmtTextView.setText(contactsActivity.getString(R.string.__res_0x7f111ebf, objArr));
                View view = this.e.itemView;
                C19317110b0.LIZ.getClass();
                if (C19317110b0.LIZ().LIZ() && view != null) {
                    ViewExtensionFunctionsKt.updateLayoutSize(-1, 1, view);
                    view.setVisibility(4);
                }
                this.f9263m.LLLZ(view);
            } else {
                this.f9263m.LLLLZLLLI();
            }
            a4(true, false);
            this.f9263m.resetLoadMoreState();
            this.b.LJIJ(new C784820Ujl(this.c));
            this.f9263m.setData(list);
            this.n.setVisibility(8);
            this.f9264t.setVisibility(8);
            if (!z) {
                this.f9263m.LLLLLLLLLL();
                C19317010az<User> c19317010az = this.f9263m;
                c19317010az.o = null;
                c19317010az.H = null;
            } else {
                this.f9263m.resetLoadMoreState();
                C19317010az<User> c19317010az2 = this.f9263m;
                c19317010az2.o = this;
                c19317010az2.H = this;
            }
            this.f9263m.I = z;
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                User user = (User) it.next();
                if (!(user instanceof ContactsFollowedHeader) && !this.j.contains(user.getUid())) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("contacts_friends_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.contact.ui.ContactsActivity", "com.ss.android.ugc.aweme.contact.ui.ContactsActivity", "onRefreshResult", "(Ljava/util/List;ZII)V", "0");
                    this.j.add(user.getUid());
                }
            }
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("count", this.j.size());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("address_list_count", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.contact.ui.ContactsActivity", "com.ss.android.ugc.aweme.contact.ui.ContactsActivity", "onRefreshResult", "(Ljava/util/List;ZII)V", "0");
        }
        if (!this.o) {
            this.o = true;
            SocialCampaignServiceObj.INSTANCE.getSocialCampaignManager().LJFF(getIntent().getExtras());
        }
    }
}
