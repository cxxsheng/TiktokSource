package com.ss.android.ugc.aweme.profile.ui;

import X.C0L4L;
import X.C1032710cs6;
import X.C108Q;
import X.C1221010hlo;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2201991Azy;
import X.C540410L1g;
import X.C819590Vyk;
import X.InterfaceC817150Vuo;
import Y.AComparatorS66S0000000_12;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.cert.TwiceVerifyManager;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.profile.model.ProfileCoverLibActivityTwiceCheck;
import com.ss.android.ugc.aweme.profile.model.UrlModelWrap;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes5.dex */
public class ProfileCoverLibActivity extends AmeSSActivity implements C108Q, WeakHandler.IHandler {
    public static final /* synthetic */ int k = 0;
    public TextTitleBar a;
    public RecyclerView b;
    public DmtStatusView c;
    public UserPresenter d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public ProfileCoverLibActivityTwiceCheck j;

    @Override // X.C108Q
    public final void onAllUpdateFinish(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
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
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ui.ProfileCoverLibActivity", "com_ss_android_ugc_aweme_profile_ui_ProfileCoverLibActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pr.ui.ProfileCoverLibActivity", "com_ss_android_ugc_aweme_profile_ui_ProfileCoverLibActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void X3(UrlModel urlModel) {
        if (TextUtils.isEmpty(urlModel.getUri())) {
            return;
        }
        this.c.showLoading();
        this.d.updateCover(urlModel.getUri(), 3);
        this.j.LIZIZ(urlModel);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Object obj = message.obj;
        if (obj instanceof Exception) {
            C819590Vyk.LJFF(this, (Throwable) obj, R.string.__res_0x7f1170f7);
        } else {
            if (!(obj instanceof User)) {
                return;
            }
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            Object obj2 = message.obj;
            iAccountUserServiceUserService.updateCurUser((User) obj2, ((User) obj2).getUpdateUserFrom());
            finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2a0f);
        new ProfileCoverLibActivity_ViewBinding(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()));
        this.e = (int) UIUtils.dip2Px(this, 16.0f);
        this.f = (int) UIUtils.dip2Px(this, 16.0f);
        this.g = (int) UIUtils.dip2Px(this, 16.0f);
        this.h = (int) UIUtils.dip2Px(this, 8.0f);
        this.i = (int) UIUtils.dip2Px(this, 8.0f);
        this.a.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0L1f
            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view) {
            }

            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view) {
                this.a.onBackPressed();
            }
        });
        C1032710cs6 c1032710cs6 = new C1032710cs6();
        C1221010hlo c1221010hloLIZLLL = C2201991Azy.LIZLLL("profile");
        if (TiktokSkinHelper.isNightMode()) {
            str = "default_profile_cover_url";
        } else {
            str = "default_profile_cover_url_white";
        }
        Set<String> stringSet = c1221010hloLIZLLL.LIZ.getStringSet(str, new HashSet());
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = stringSet.iterator();
        while (it.hasNext()) {
            arrayList.add(UrlModelWrap.fromJson(it.next()));
        }
        Collections.sort(arrayList, new AComparatorS66S0000000_12(13));
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((UrlModelWrap) it2.next()).getUrlModel());
        }
        c1032710cs6.setData(arrayList2);
        c1032710cs6.x = new C540410L1g(this);
        this.b.setLayoutManager(new WrapLinearLayoutManager(this, 1));
        RecyclerView recyclerView = this.b;
        final int i = this.e;
        final int i2 = this.f;
        final int i3 = this.g;
        final int i4 = this.h;
        final int i5 = this.i;
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(i, i2, i3, i4, i5) { // from class: X.05bL
            public final int a;
            public final int b;
            public final int c;
            public final int d;
            public final int e;

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                int childAdapterPosition = recyclerView2.getChildAdapterPosition(view);
                if (childAdapterPosition == 0) {
                    rect.set(this.a, this.c, this.b, this.e / 2);
                } else {
                    if (childAdapterPosition == recyclerView2.getAdapter().getItemCount() - 1) {
                        rect.set(this.a, this.e / 2, this.b, this.d);
                        return;
                    }
                    int i6 = this.a;
                    int i7 = this.e;
                    rect.set(i6, i7 / 2, this.b, i7 / 2);
                }
            }

            {
                this.a = i;
                this.c = i2;
                this.b = i3;
                this.d = i4;
                this.e = i5;
            }
        });
        this.b.setAdapter(c1032710cs6);
        this.c.setBuilder(DmtStatusView.Builder.createDefaultBuilder(this));
        UserPresenter userPresenter = new UserPresenter();
        this.d = userPresenter;
        userPresenter.bindView(this);
        this.j = new ProfileCoverLibActivityTwiceCheck(this);
    }

    @Override // X.C108Q
    public final void onHitIllegalMsg(String str, boolean z) {
        if (!isViewValid()) {
            return;
        }
        DmtStatusView dmtStatusView = this.c;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), str).show();
        if (z) {
            finish();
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

    @Override // X.C108Q
    public final void onUserUpdateFailed(Exception exc, int i) {
        if (isViewValid() && this.d != null) {
            this.c.setVisibility(8);
            if (!TwiceVerifyManager.LIZIZ().LIZ(this, exc, new SingleObserver<String>() { // from class: X.0L1e
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable disposable) {
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(String str) {
                    this.a.j.LIZ();
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable th) {
                    DmtToast.makeNeutralToast(this.a, R.string.__res_0x7f1170f7).show();
                }
            })) {
                C819590Vyk.LJFF(this, exc, R.string.__res_0x7f1170f7);
            }
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("enter_method", "app_album");
            eventMapBuilder.appendParam("enter_from", "personal_homepage");
            C0L4L.LIZ(eventMapBuilder);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("replace_profile_cover_finish", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.ProfileCoverLibActivity", "com.ss.android.ugc.aweme.profile.ui.ProfileCoverLibActivity", "onUserUpdateFailed", "(Ljava/lang/Exception;I)V", "0");
        }
    }

    @Override // X.C108Q
    public final void onUserInfoReviewResult(int i, User user, String str, boolean z, int i2) {
        if (i == 2) {
            onHitIllegalMsg(str, z);
            return;
        }
        if (i == 1) {
            onHitIllegalMsg(str, z);
        }
        if (!isViewValid()) {
            return;
        }
        if (i == 0) {
            DmtToast.makePositiveToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f117086).show();
        }
        this.c.setVisibility(8);
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "ProfileCoverLibActivity_onUserInfoReviewResult");
        iAccountUserServiceUserService.queryUser(weakHandler, "ProfileCoverLibActivity_onUserUpdateSuccess");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_method", "app_album");
        eventMapBuilder.appendParam("enter_from", "personal_homepage");
        C0L4L.LIZ(eventMapBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("replace_profile_cover_finish", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.ProfileCoverLibActivity", "com.ss.android.ugc.aweme.profile.ui.ProfileCoverLibActivity", "onUserInfoReviewResult", "(ILcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;ZI)V", "0");
    }
}
