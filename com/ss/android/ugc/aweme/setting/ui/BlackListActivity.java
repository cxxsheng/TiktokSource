package com.ss.android.ugc.aweme.setting.ui;

import X.AnonymousClass1164;
import X.C08CP;
import X.C0XE4;
import X.C0XH9;
import X.C10WY;
import X.C1232420i4D;
import X.C1254810ieK;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C19301210Wh;
import X.C19301510Wk;
import X.C19512111Fk;
import X.C1DCZ;
import X.C556160Lkp;
import X.C821330W3s;
import X.InterfaceC1046440dEF;
import X.InterfaceC1512505pI;
import X.InterfaceC19298310Ve;
import X.InterfaceC19304710Xq;
import Y.ACListenerS75S0100000_38;
import Y.AObjectS175S0100000_38;
import Y.AObjectS327S0100000_38;
import Y.ARunnableS44S0101000_38;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.model.BlackListModel;
import com.ss.android.ugc.aweme.setting.model.BlackListPresenter;
import com.ss.android.ugc.aweme.setting.ui.BlackListActivity;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes33.dex */
public class BlackListActivity extends C0XE4 implements C0XH9<User>, InterfaceC1512505pI, C10WY, InterfaceC1046440dEF {
    public static final /* synthetic */ int r = 0;
    public TextView a;
    public DmtStatusView b;
    public RecyclerView c;
    public View d;
    public int e;
    public int f;
    public C19301210Wh g;
    public BlackListPresenter h;
    public DmtStatusView.Builder i;
    public boolean j;
    public int k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12282m;
    public Map<String, WeakHandler.IHandler> n;
    public Map<String, WeakHandler> o;
    public InterfaceC19298310Ve p;
    public String q = "";

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d3261;
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<User> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        this.g.showLoadMoreLoading();
    }

    @Override // X.C0XH9
    public final void showLoading() {
        this.b.showLoading();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.slide_out_right);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        setResult(-1, getIntent());
        finish();
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        this.h.sendRequest(4);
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

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        if (this.j) {
            this.b.reset();
            this.g.LLLLZIL();
        } else {
            d4();
        }
    }

    public final void d4() {
        if (this.k == 1) {
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(this);
            String string = this.l;
            if (string == null) {
                string = getString(R.string.__res_0x7f11b655);
            }
            builder.LIZJ(string);
            this.i.setEmptyViewStatus(builder.build());
            this.b.setBuilder(this.i);
        }
        this.b.showEmpty();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (!this.f12282m) {
            this.g.setData(new ArrayList());
            this.h.sendRequest(1);
            this.f12282m = true;
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.BlackListActivity", "com_ss_android_ugc_aweme_setting_ui_BlackListActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.ui.BlackListActivity", "com_ss_android_ugc_aweme_setting_ui_BlackListActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        this.b.showError();
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        this.g.showLoadMoreError();
    }

    public static String X3(User user) {
        if (user != null) {
            return user.getUid();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void setContentView(int i) {
        super.setContentView(i);
        C1254810ieK.LIZ(this, getWindow().getDecorView());
        new BlackListActivity_ViewBinding(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()));
    }

    public final void Y3(String str) {
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this);
        builderCreateDefaultBuilder.getClass();
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(builderCreateDefaultBuilder.LIZ);
        builder.LIZIZ(str);
        builderCreateDefaultBuilder.setEmptyViewStatus(builder.build());
        builderCreateDefaultBuilder.LIZLLL(R.string.__res_0x7f11b495, new ACListenerS75S0100000_38(this, 39));
        this.i = builderCreateDefaultBuilder;
        this.b.setBuilder(builderCreateDefaultBuilder);
        this.b.showLoading();
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onBlockUserBaseEvent(C1232420i4D c1232420i4D) {
        if (c1232420i4D.LIZIZ == 2 && !TextUtils.equals(c1232420i4D.LIZLLL, "mute_list")) {
            List<T> list = this.g.mItems;
            for (int i = 0; i < list.size(); i++) {
                User user = (User) list.get(i);
                if (TextUtils.equals(user.getUid(), c1232420i4D.LIZ)) {
                    user.setUserNotSee(c1232420i4D.LIZJ);
                    ThreadUtils.runOnUiThread(new ARunnableS44S0101000_38(this, i, 0));
                    return;
                }
            }
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        this.e = getIntent().getIntExtra("block_type", 0);
        this.f = getIntent().getIntExtra("theme_mode", 0);
        this.n = new HashMap();
        this.o = new HashMap();
        String stringExtra = getIntent().getStringExtra("enter_from");
        this.q = stringExtra;
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            this.q = "privacy_setting";
        }
        super.onCreate(bundle);
        overridePendingTransition(R.anim.slide_in_right, 0);
        View view = this.d;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = StatusBarUtil.getStatusBarHeight();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, layoutParams);
        }
        this.g = new C19301210Wh(this, this.e, this.f);
        this.c.setLayoutManager(new WrapLinearLayoutManager(this, 1));
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            recyclerView.setPadding(0, (int) UIUtils.dip2Px(recyclerView.getContext(), 6), 0, 0);
            recyclerView.setClipToPadding(false);
        }
        this.c.setAdapter(this.g);
        this.c.addItemDecoration(new RecyclerView.ItemDecoration(this) { // from class: X.05Rc
            public final Context a;
            public final Paint b;
            public final int c;

            {
                Intrinsics.checkNotNullParameter(this, "context");
                this.a = this;
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f0600f2));
                this.b = paint;
                this.c = (int) UIUtils.dip2Px(this, 76.0f);
            }

            public static final void LIZLLL(GradientDrawable gradientDrawable, C1394505Rc c1394505Rc) {
                gradientDrawable.setShape(0);
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1394505Rc.a, R.color.__res_0x7f0600d5));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
                GradientDrawable gradientDrawable;
                Intrinsics.checkNotNullParameter(c, "c");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.onDraw(c, parent, state);
                float fDip2Px = UIUtils.dip2Px(this.a, 8.0f);
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                LIZLLL(gradientDrawable2, this);
                gradientDrawable2.setCornerRadii(new float[]{fDip2Px, fDip2Px, fDip2Px, fDip2Px, 0.0f, 0.0f, 0.0f, 0.0f});
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                LIZLLL(gradientDrawable3, this);
                gradientDrawable3.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, fDip2Px, fDip2Px, fDip2Px, fDip2Px});
                GradientDrawable gradientDrawable4 = new GradientDrawable();
                LIZLLL(gradientDrawable4, this);
                gradientDrawable4.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f});
                GradientDrawable gradientDrawable5 = new GradientDrawable();
                LIZLLL(gradientDrawable5, this);
                gradientDrawable5.setCornerRadii(new float[]{fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px});
                int childCount = parent.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, i);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof DmtStatusView)) {
                        break;
                    }
                    if (i == 0) {
                        if (childCount == 2) {
                            gradientDrawable = gradientDrawable5;
                        } else {
                            gradientDrawable = gradientDrawable2;
                        }
                    } else if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, i + 1) instanceof DmtStatusView) {
                        gradientDrawable = gradientDrawable3;
                    } else {
                        gradientDrawable = gradientDrawable4;
                    }
                    gradientDrawable.setBounds(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom());
                    gradientDrawable.draw(c);
                }
                int childCount2 = parent.getChildCount();
                int paddingLeft = parent.getPaddingLeft() + this.c;
                int width = parent.getWidth() - parent.getPaddingRight();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    if (childCount2 != 2 && !(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, i2 + 1) instanceof DmtStatusView)) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, i2);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 != null) {
                            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                            c.drawRect(paddingLeft, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin, width, r1 + 1, this.b);
                        } else {
                            return;
                        }
                    }
                }
            }
        });
        C19301210Wh c19301210Wh = this.g;
        c19301210Wh.o = this;
        c19301210Wh.E = this;
        c19301210Wh.setShowFooter(true);
        this.g.C = new C19301510Wk(this);
        BlackListPresenter blackListPresenter = new BlackListPresenter();
        this.h = blackListPresenter;
        blackListPresenter.bindModel(new BlackListModel(this.e));
        this.h.LJJ(this);
        InterfaceC19298310Ve blockUserPresenter = C19512111Fk.LIZIZ.getBlockUserPresenter(this.e);
        this.p = blockUserPresenter;
        blockUserPresenter.setPreviousPage(this.q);
        int i = this.e;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        this.a.setText(R.string.__res_0x7f110e0b);
                        Y3(getString(R.string.__res_0x7f110e0a));
                    } else {
                        TextView textView = this.a;
                        AnonymousClass1164 anonymousClass1164 = AnonymousClass1164.LIZIZ;
                        textView.setText(anonymousClass1164.LJIJI().LJIIJJI());
                        Y3(getString(R.string.__res_0x7f117d87, anonymousClass1164.LJIJI().LJIIJJI()));
                        this.p.LJJIII(new InterfaceC19304710Xq() { // from class: X.10WU
                            @Override // X.InterfaceC19304710Xq
                            public final void onBlockUserFailed(User user, String str) {
                                int userNotSee;
                                int i2 = this.a.e;
                                if (i2 != 2) {
                                    if (i2 != 3) {
                                        if (i2 == 4) {
                                            if (!TextUtils.isEmpty(str)) {
                                                DmtToast.makeNegativeToast(this.a.getApplicationContext(), str).show();
                                                return;
                                            } else if (C192188100p.LIZ(2, user) == 0) {
                                                DmtToast.makeNegativeToast(this.a.getApplicationContext(), R.string.__res_0x7f117085).show();
                                                return;
                                            } else {
                                                if (C192188100p.LIZ(2, user) != 1) {
                                                    return;
                                                }
                                                DmtToast.makeNegativeToast(this.a.getApplicationContext(), R.string.__res_0x7f116d40).show();
                                                return;
                                            }
                                        }
                                        return;
                                    }
                                    if (!TextUtils.isEmpty(str)) {
                                        DmtToast.makeNegativeToast(this.a.getApplicationContext(), str).show();
                                        return;
                                    } else if (C192188100p.LIZ(1, user) == 0) {
                                        DmtToast.makeNegativeToast(this.a.getApplicationContext(), R.string.__res_0x7f117085).show();
                                        return;
                                    } else {
                                        if (C192188100p.LIZ(1, user) != 1) {
                                            return;
                                        }
                                        DmtToast.makeNegativeToast(this.a.getApplicationContext(), R.string.__res_0x7f116d40).show();
                                        return;
                                    }
                                }
                                PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                                if (user != null) {
                                    userNotSee = user.getUserNotSee();
                                } else {
                                    userNotSee = -1;
                                }
                                this.a.getClass();
                                privacyPermissionService.LJJJLIIL(userNotSee, "隐私设置页", "请求失败", BlackListActivity.X3(user));
                                if (!TextUtils.isEmpty(str)) {
                                    DmtToast.makeNegativeToast(this.a.getApplicationContext(), str).show();
                                } else if (user.getUserNotSee() == 0) {
                                    DmtToast.makeNegativeToast(this.a.getApplicationContext(), R.string.__res_0x7f117085).show();
                                } else {
                                    if (user.getUserNotSee() != 1) {
                                        return;
                                    }
                                    DmtToast.makeNegativeToast(this.a.getApplicationContext(), R.string.__res_0x7f116d40).show();
                                }
                            }

                            @Override // X.InterfaceC19304710Xq
                            public final void onBlockUserSuccess(User user, int i2) {
                                int i3 = this.a.e;
                                if (i3 != 2) {
                                    if (i3 != 3) {
                                        if (i3 == 4) {
                                            if (i2 == 1) {
                                                C192188100p.LIZIZ(user, 2, 1);
                                                DmtToast.makePositiveToast(this.a.getBaseContext(), this.a.getString(R.string.__res_0x7f111a1c, AnonymousClass1164.LIZIZ.LJIJI().LIZJ(user))).show();
                                            } else if (i2 == 0) {
                                                C192188100p.LIZIZ(user, 2, 0);
                                                DmtToast.makePositiveToast(this.a.getBaseContext(), this.a.getString(R.string.__res_0x7f1119f0, AnonymousClass1164.LIZIZ.LJIJI().LIZJ(user))).show();
                                            }
                                        }
                                    } else if (i2 == 1) {
                                        C192188100p.LIZIZ(user, 1, 1);
                                        DmtToast.makePositiveToast(this.a.getBaseContext(), this.a.getString(R.string.__res_0x7f111a1c, AnonymousClass1164.LIZIZ.LJIJI().LJIIZILJ(user))).show();
                                    } else if (i2 == 0) {
                                        C192188100p.LIZIZ(user, 1, 0);
                                        DmtToast.makePositiveToast(this.a.getBaseContext(), this.a.getString(R.string.__res_0x7f1119f0, AnonymousClass1164.LIZIZ.LJIJI().LJIIZILJ(user))).show();
                                    }
                                } else if (i2 == 1) {
                                    PrivacyPermissionService.LIZIZ.LJJJLIIL(1, "隐私设置页", "请求成功", BlackListActivity.X3(user));
                                    user.setUserNotSee(1);
                                    DmtToast.makePositiveToast(this.a.getBaseContext(), this.a.getString(R.string.__res_0x7f111a1c, AnonymousClass1164.LIZIZ.LJIJI().LJFF(user))).show();
                                } else if (i2 == 0) {
                                    PrivacyPermissionService.LIZIZ.LJJJLIIL(0, "隐私设置页", "请求成功", BlackListActivity.X3(user));
                                    user.setUserNotSee(0);
                                    DmtToast.makePositiveToast(this.a.getBaseContext(), this.a.getString(R.string.__res_0x7f1119f0, AnonymousClass1164.LIZIZ.LJIJI().LJFF(user))).show();
                                }
                                this.a.g.notifyDataSetChanged();
                            }
                        });
                    }
                } else {
                    TextView textView2 = this.a;
                    AnonymousClass1164 anonymousClass11642 = AnonymousClass1164.LIZIZ;
                    textView2.setText(anonymousClass11642.LJIJI().LJIILLIIL());
                    Y3(getString(R.string.__res_0x7f117d87, anonymousClass11642.LJIJI().LJIILLIIL()));
                    this.p.LJJIII(new InterfaceC19304710Xq() { // from class: X.10WU
                        @Override // X.InterfaceC19304710Xq
                        public final void onBlockUserFailed(User user, String str) {
                            int userNotSee;
                            int i2 = this.a.e;
                            if (i2 != 2) {
                                if (i2 != 3) {
                                    if (i2 == 4) {
                                        if (!TextUtils.isEmpty(str)) {
                                            DmtToast.makeNegativeToast(this.a.getApplicationContext(), str).show();
                                            return;
                                        } else if (C192188100p.LIZ(2, user) == 0) {
                                            DmtToast.makeNegativeToast(this.a.getApplicationContext(), R.string.__res_0x7f117085).show();
                                            return;
                                        } else {
                                            if (C192188100p.LIZ(2, user) != 1) {
                                                return;
                                            }
                                            DmtToast.makeNegativeToast(this.a.getApplicationContext(), R.string.__res_0x7f116d40).show();
                                            return;
                                        }
                                    }
                                    return;
                                }
                                if (!TextUtils.isEmpty(str)) {
                                    DmtToast.makeNegativeToast(this.a.getApplicationContext(), str).show();
                                    return;
                                } else if (C192188100p.LIZ(1, user) == 0) {
                                    DmtToast.makeNegativeToast(this.a.getApplicationContext(), R.string.__res_0x7f117085).show();
                                    return;
                                } else {
                                    if (C192188100p.LIZ(1, user) != 1) {
                                        return;
                                    }
                                    DmtToast.makeNegativeToast(this.a.getApplicationContext(), R.string.__res_0x7f116d40).show();
                                    return;
                                }
                            }
                            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                            if (user != null) {
                                userNotSee = user.getUserNotSee();
                            } else {
                                userNotSee = -1;
                            }
                            this.a.getClass();
                            privacyPermissionService.LJJJLIIL(userNotSee, "隐私设置页", "请求失败", BlackListActivity.X3(user));
                            if (!TextUtils.isEmpty(str)) {
                                DmtToast.makeNegativeToast(this.a.getApplicationContext(), str).show();
                            } else if (user.getUserNotSee() == 0) {
                                DmtToast.makeNegativeToast(this.a.getApplicationContext(), R.string.__res_0x7f117085).show();
                            } else {
                                if (user.getUserNotSee() != 1) {
                                    return;
                                }
                                DmtToast.makeNegativeToast(this.a.getApplicationContext(), R.string.__res_0x7f116d40).show();
                            }
                        }

                        @Override // X.InterfaceC19304710Xq
                        public final void onBlockUserSuccess(User user, int i2) {
                            int i3 = this.a.e;
                            if (i3 != 2) {
                                if (i3 != 3) {
                                    if (i3 == 4) {
                                        if (i2 == 1) {
                                            C192188100p.LIZIZ(user, 2, 1);
                                            DmtToast.makePositiveToast(this.a.getBaseContext(), this.a.getString(R.string.__res_0x7f111a1c, AnonymousClass1164.LIZIZ.LJIJI().LIZJ(user))).show();
                                        } else if (i2 == 0) {
                                            C192188100p.LIZIZ(user, 2, 0);
                                            DmtToast.makePositiveToast(this.a.getBaseContext(), this.a.getString(R.string.__res_0x7f1119f0, AnonymousClass1164.LIZIZ.LJIJI().LIZJ(user))).show();
                                        }
                                    }
                                } else if (i2 == 1) {
                                    C192188100p.LIZIZ(user, 1, 1);
                                    DmtToast.makePositiveToast(this.a.getBaseContext(), this.a.getString(R.string.__res_0x7f111a1c, AnonymousClass1164.LIZIZ.LJIJI().LJIIZILJ(user))).show();
                                } else if (i2 == 0) {
                                    C192188100p.LIZIZ(user, 1, 0);
                                    DmtToast.makePositiveToast(this.a.getBaseContext(), this.a.getString(R.string.__res_0x7f1119f0, AnonymousClass1164.LIZIZ.LJIJI().LJIIZILJ(user))).show();
                                }
                            } else if (i2 == 1) {
                                PrivacyPermissionService.LIZIZ.LJJJLIIL(1, "隐私设置页", "请求成功", BlackListActivity.X3(user));
                                user.setUserNotSee(1);
                                DmtToast.makePositiveToast(this.a.getBaseContext(), this.a.getString(R.string.__res_0x7f111a1c, AnonymousClass1164.LIZIZ.LJIJI().LJFF(user))).show();
                            } else if (i2 == 0) {
                                PrivacyPermissionService.LIZIZ.LJJJLIIL(0, "隐私设置页", "请求成功", BlackListActivity.X3(user));
                                user.setUserNotSee(0);
                                DmtToast.makePositiveToast(this.a.getBaseContext(), this.a.getString(R.string.__res_0x7f1119f0, AnonymousClass1164.LIZIZ.LJIJI().LJFF(user))).show();
                            }
                            this.a.g.notifyDataSetChanged();
                        }
                    });
                }
            } else {
                TextView textView3 = this.a;
                AnonymousClass1164 anonymousClass11643 = AnonymousClass1164.LIZIZ;
                textView3.setText(anonymousClass11643.LJIJI().LJIIL());
                Y3(getString(R.string.__res_0x7f117d87, anonymousClass11643.LJIJI().LJIIL()));
                this.p.setEnterFrom("mute_list");
                this.p.LJJIII(new InterfaceC19304710Xq() { // from class: X.10WU
                    @Override // X.InterfaceC19304710Xq
                    public final void onBlockUserFailed(User user, String str) {
                        int userNotSee;
                        int i2 = this.a.e;
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 == 4) {
                                    if (!TextUtils.isEmpty(str)) {
                                        DmtToast.makeNegativeToast(this.a.getApplicationContext(), str).show();
                                        return;
                                    } else if (C192188100p.LIZ(2, user) == 0) {
                                        DmtToast.makeNegativeToast(this.a.getApplicationContext(), R.string.__res_0x7f117085).show();
                                        return;
                                    } else {
                                        if (C192188100p.LIZ(2, user) != 1) {
                                            return;
                                        }
                                        DmtToast.makeNegativeToast(this.a.getApplicationContext(), R.string.__res_0x7f116d40).show();
                                        return;
                                    }
                                }
                                return;
                            }
                            if (!TextUtils.isEmpty(str)) {
                                DmtToast.makeNegativeToast(this.a.getApplicationContext(), str).show();
                                return;
                            } else if (C192188100p.LIZ(1, user) == 0) {
                                DmtToast.makeNegativeToast(this.a.getApplicationContext(), R.string.__res_0x7f117085).show();
                                return;
                            } else {
                                if (C192188100p.LIZ(1, user) != 1) {
                                    return;
                                }
                                DmtToast.makeNegativeToast(this.a.getApplicationContext(), R.string.__res_0x7f116d40).show();
                                return;
                            }
                        }
                        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                        if (user != null) {
                            userNotSee = user.getUserNotSee();
                        } else {
                            userNotSee = -1;
                        }
                        this.a.getClass();
                        privacyPermissionService.LJJJLIIL(userNotSee, "隐私设置页", "请求失败", BlackListActivity.X3(user));
                        if (!TextUtils.isEmpty(str)) {
                            DmtToast.makeNegativeToast(this.a.getApplicationContext(), str).show();
                        } else if (user.getUserNotSee() == 0) {
                            DmtToast.makeNegativeToast(this.a.getApplicationContext(), R.string.__res_0x7f117085).show();
                        } else {
                            if (user.getUserNotSee() != 1) {
                                return;
                            }
                            DmtToast.makeNegativeToast(this.a.getApplicationContext(), R.string.__res_0x7f116d40).show();
                        }
                    }

                    @Override // X.InterfaceC19304710Xq
                    public final void onBlockUserSuccess(User user, int i2) {
                        int i3 = this.a.e;
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 == 4) {
                                    if (i2 == 1) {
                                        C192188100p.LIZIZ(user, 2, 1);
                                        DmtToast.makePositiveToast(this.a.getBaseContext(), this.a.getString(R.string.__res_0x7f111a1c, AnonymousClass1164.LIZIZ.LJIJI().LIZJ(user))).show();
                                    } else if (i2 == 0) {
                                        C192188100p.LIZIZ(user, 2, 0);
                                        DmtToast.makePositiveToast(this.a.getBaseContext(), this.a.getString(R.string.__res_0x7f1119f0, AnonymousClass1164.LIZIZ.LJIJI().LIZJ(user))).show();
                                    }
                                }
                            } else if (i2 == 1) {
                                C192188100p.LIZIZ(user, 1, 1);
                                DmtToast.makePositiveToast(this.a.getBaseContext(), this.a.getString(R.string.__res_0x7f111a1c, AnonymousClass1164.LIZIZ.LJIJI().LJIIZILJ(user))).show();
                            } else if (i2 == 0) {
                                C192188100p.LIZIZ(user, 1, 0);
                                DmtToast.makePositiveToast(this.a.getBaseContext(), this.a.getString(R.string.__res_0x7f1119f0, AnonymousClass1164.LIZIZ.LJIJI().LJIIZILJ(user))).show();
                            }
                        } else if (i2 == 1) {
                            PrivacyPermissionService.LIZIZ.LJJJLIIL(1, "隐私设置页", "请求成功", BlackListActivity.X3(user));
                            user.setUserNotSee(1);
                            DmtToast.makePositiveToast(this.a.getBaseContext(), this.a.getString(R.string.__res_0x7f111a1c, AnonymousClass1164.LIZIZ.LJIJI().LJFF(user))).show();
                        } else if (i2 == 0) {
                            PrivacyPermissionService.LIZIZ.LJJJLIIL(0, "隐私设置页", "请求成功", BlackListActivity.X3(user));
                            user.setUserNotSee(0);
                            DmtToast.makePositiveToast(this.a.getBaseContext(), this.a.getString(R.string.__res_0x7f1119f0, AnonymousClass1164.LIZIZ.LJIJI().LJFF(user))).show();
                        }
                        this.a.g.notifyDataSetChanged();
                    }
                });
            }
        } else {
            TextView textView4 = this.a;
            AnonymousClass1164 anonymousClass11644 = AnonymousClass1164.LIZIZ;
            textView4.setText(anonymousClass11644.LJIJI().LJIILJJIL());
            Y3(getString(R.string.__res_0x7f117f03, anonymousClass11644.LJIJI().LJIILJJIL()));
        }
        EventBusWrapper.register(this);
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJIJI(C08CP.LIZ(new AObjectS327S0100000_38(this, 26)), new AObjectS175S0100000_38(this, 214));
        iUserService.LJJIIJ(C08CP.LIZ(new AObjectS327S0100000_38(this, 24)), new AObjectS175S0100000_38(this, 212));
        iUserService.LJJJ(C08CP.LIZ(new AObjectS327S0100000_38(this, 25)), new AObjectS175S0100000_38(this, 213));
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<User> list, boolean z) {
        this.g.setShowFooter(true);
        if (!z) {
            this.g.LLLLLLLLLL();
        } else {
            this.g.resetLoadMoreState();
        }
        this.g.setData(list);
        this.b.reset();
    }

    public final void a4(User user, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.q);
        eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
        eventMapBuilderNewBuilder.appendParam("is_friend", C1DCZ.LIZIZ.LIZ().LIZJ(user, "privacy_setting") ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.BlackListActivity", "com.ss.android.ugc.aweme.setting.ui.BlackListActivity", "mobNotSeeHimEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<User> list, boolean z) {
        if (CollectionUtils.isEmpty(list)) {
            if (z) {
                this.g.LLLLZIL();
                return;
            } else {
                this.g.resetLoadMoreState();
                d4();
                return;
            }
        }
        if (!z) {
            this.g.LLLLLLLLLL();
        } else {
            this.g.resetLoadMoreState();
        }
        this.g.LLLLZI(list);
    }

    @Override // X.InterfaceC1046440dEF
    public final void o0(int i, String str, boolean z) {
        this.j = z;
        this.g.x = z;
        if (!TextUtils.isEmpty(str)) {
            this.l = str;
        }
        if (i == 1) {
            this.k = i;
            C19301210Wh c19301210Wh = this.g;
            String string = this.l;
            if (string == null) {
                string = getString(R.string.__res_0x7f11b655);
            }
            c19301210Wh.B = string;
        }
    }

    public final void Z3(User user, String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.q);
        eventMapBuilderNewBuilder.appendParam("enter_method", "privacy_setting");
        eventMapBuilderNewBuilder.appendParam("is_friend", C1DCZ.LIZIZ.LIZ().LJI(user, "privacy_setting") ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
        eventMapBuilderNewBuilder.appendParam("to_status", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.BlackListActivity", "com.ss.android.ugc.aweme.setting.ui.BlackListActivity", "mobDailyEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;)V", "0");
    }

    public static void c4(int i, final int i2, final int i3, final String str) {
        PrivacyPermissionService.LIZIZ.LJJIFFI(C821330W3s.LIZ(i, "awe_privacy_user_block_result", "block_it_see_me", new Function1() { // from class: X.10Wo
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i2;
                int i5 = i3;
                String str2 = str;
                C821320W3r c821320W3r = (C821320W3r) obj;
                c821320W3r.LIZLLL = i4;
                c821320W3r.LJ = i5;
                c821320W3r.LJFF = str2;
                return null;
            }
        }));
    }
}
