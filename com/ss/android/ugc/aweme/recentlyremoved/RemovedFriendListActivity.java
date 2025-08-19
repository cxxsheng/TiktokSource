package com.ss.android.ugc.aweme.recentlyremoved;

import X.AbstractC1023460cdB;
import X.C0XH9;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C19363210iR;
import X.C410110Fvq;
import X.InterfaceC1512505pI;
import X.InterfaceC817150Vuo;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS0S0001100_9;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recentlyremoved.RemovedFriendList;
import com.ss.android.ugc.aweme.recentlyremoved.RemovedFriendListActivity;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class RemovedFriendListActivity extends AmeSSActivity implements C0XH9<User>, InterfaceC1512505pI {
    public static final /* synthetic */ int f = 0;
    public TextTitleBar a;
    public RecyclerView b;
    public BaseAdapter<User> c;
    public BaseListPresenter<C410110Fvq> d;
    public DmtStatusView e;

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<User> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        BaseAdapter<User> baseAdapter = this.c;
        if (baseAdapter != null) {
            baseAdapter.showLoadMoreLoading();
        }
    }

    @Override // X.C0XH9
    public final void showLoading() {
        DmtStatusView dmtStatusView = this.e;
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.slide_out_right);
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        BaseListPresenter<C410110Fvq> baseListPresenter = this.d;
        if (baseListPresenter != null) {
            baseListPresenter.sendRequest(4);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        BaseListPresenter<C410110Fvq> baseListPresenter = this.d;
        if (baseListPresenter != null) {
            baseListPresenter.unBindModel();
        }
        BaseListPresenter<C410110Fvq> baseListPresenter2 = this.d;
        if (baseListPresenter2 != null) {
            baseListPresenter2.unBindView();
        }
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
        StatusBarUtil.setStatusBarColor(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.BGPrimary));
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        DmtStatusView dmtStatusView = this.e;
        if (dmtStatusView != null) {
            dmtStatusView.showEmpty();
        }
        TextTitleBar textTitleBar = this.a;
        if (textTitleBar != null) {
            textTitleBar.setEndText("");
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.recentlyremoved.RemovedFriendListActivity", "com_ss_android_ugc_aweme_recentlyremoved_RemovedFriendListActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.recentlyremoved.RemovedFriendListActivity", "com_ss_android_ugc_aweme_recentlyremoved_RemovedFriendListActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        DmtStatusView dmtStatusView = this.e;
        if (dmtStatusView != null) {
            dmtStatusView.showError();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = RemovedFriendListActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2ca9);
        overridePendingTransition(R.anim.slide_in_right, 0);
        BaseListPresenter<C410110Fvq> baseListPresenter = new BaseListPresenter<>();
        this.d = baseListPresenter;
        baseListPresenter.bindModel(new AbstractC1023460cdB<User, RemovedFriendList>() { // from class: X.0Fvq
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1023460cdB
            public final List<User> getItems() {
                List<User> userList;
                RemovedFriendList removedFriendList = (RemovedFriendList) this.mData;
                if (removedFriendList == null || (userList = removedFriendList.getUserList()) == null) {
                    return new ArrayList();
                }
                return userList;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1023460cdB
            public final boolean isHasMore() {
                Boolean boolValueOf;
                RemovedFriendList removedFriendList = (RemovedFriendList) this.mData;
                if (removedFriendList != null) {
                    boolValueOf = Boolean.valueOf(removedFriendList.getHasMore());
                } else {
                    boolValueOf = null;
                }
                return C0G0D.LIZLLL(boolValueOf);
            }

            @Override // X.C0G80
            public final boolean checkParams(Object... params) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (params.length == 1) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1023460cdB
            public final void loadMoreList(Object... params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS0S0001100_9(((RemovedFriendList) this.mData).getCursor(), 4), 0);
            }

            @Override // X.AbstractC1023460cdB
            public final void refreshList(Object... params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS0S0001100_9(0L, 4), 0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:36:0x0091  */
            /* JADX WARN: Type inference failed for: r8v1, types: [T, com.ss.android.ugc.aweme.recentlyremoved.RemovedFriendList] */
            @Override // X.C0G80
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handleData(java.lang.Object r8) {
                /*
                    r7 = this;
                    com.ss.android.ugc.aweme.recentlyremoved.RemovedFriendList r8 = (com.ss.android.ugc.aweme.recentlyremoved.RemovedFriendList) r8
                    r6 = 0
                    if (r8 == 0) goto L5f
                    java.util.List r0 = r8.getUserList()
                    if (r0 == 0) goto L5f
                    boolean r0 = r0.isEmpty()
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                L13:
                    boolean r0 = X.C0G0D.LIZLLL(r0)
                    r7.mIsNewDataEmpty = r0
                    int r1 = r7.mListQueryType
                    r5 = 1
                    if (r1 == r5) goto L93
                    r0 = 4
                    if (r1 != r0) goto L97
                    if (r8 == 0) goto L61
                    java.util.List r1 = r8.getUserList()
                    if (r1 == 0) goto L61
                    T r0 = r7.mData
                    com.ss.android.ugc.aweme.recentlyremoved.RemovedFriendList r0 = (com.ss.android.ugc.aweme.recentlyremoved.RemovedFriendList) r0
                    java.util.List r0 = r0.getUserList()
                    if (r0 == 0) goto L36
                    r0.addAll(r1)
                L36:
                    java.util.HashSet r4 = new java.util.HashSet
                    r4.<init>()
                    java.util.ArrayList r3 = new java.util.ArrayList
                    r3.<init>()
                    java.util.Iterator r2 = r1.iterator()
                L44:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L61
                    java.lang.Object r1 = r2.next()
                    r0 = r1
                    com.ss.android.ugc.aweme.profile.model.User r0 = (com.ss.android.ugc.aweme.profile.model.User) r0
                    java.lang.String r0 = r0.getUid()
                    boolean r0 = r4.add(r0)
                    if (r0 == 0) goto L44
                    r3.add(r1)
                    goto L44
                L5f:
                    r0 = r6
                    goto L13
                L61:
                    T r1 = r7.mData
                    com.ss.android.ugc.aweme.recentlyremoved.RemovedFriendList r1 = (com.ss.android.ugc.aweme.recentlyremoved.RemovedFriendList) r1
                    boolean r0 = r1.getHasMore()
                    if (r0 == 0) goto L91
                    if (r8 == 0) goto L75
                    boolean r0 = r8.getHasMore()
                    java.lang.Boolean r6 = java.lang.Boolean.valueOf(r0)
                L75:
                    boolean r0 = X.C0G0D.LIZLLL(r6)
                    if (r0 == 0) goto L91
                L7b:
                    r1.setHasMore(r5)
                    T r2 = r7.mData
                    com.ss.android.ugc.aweme.recentlyremoved.RemovedFriendList r2 = (com.ss.android.ugc.aweme.recentlyremoved.RemovedFriendList) r2
                    if (r8 == 0) goto L8c
                    long r0 = r8.getCursor()
                L88:
                    r2.setCursor(r0)
                    return
                L8c:
                    long r0 = r2.getCursor()
                    goto L88
                L91:
                    r5 = 0
                    goto L7b
                L93:
                    if (r8 == 0) goto L97
                    r7.mData = r8
                L97:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C410110Fvq.handleData(java.lang.Object):void");
            }
        });
        BaseListPresenter<C410110Fvq> baseListPresenter2 = this.d;
        if (baseListPresenter2 != null) {
            baseListPresenter2.LJJ(this);
        }
        BaseListPresenter<C410110Fvq> baseListPresenter3 = this.d;
        if (baseListPresenter3 != null) {
            baseListPresenter3.sendRequest(1);
        }
        this.a = (TextTitleBar) findViewById(R.id.vzo);
        this.b = (RecyclerView) findViewById(R.id.recycler_view);
        this.e = (DmtStatusView) findViewById(R.id.uje);
        TextTitleBar textTitleBar = this.a;
        if (textTitleBar != null) {
            textTitleBar.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0LvJ
                @Override // X.InterfaceC817150Vuo
                public final void onBackClick(View view) {
                    RemovedFriendListActivity removedFriendListActivity = this.a;
                    removedFriendListActivity.setResult(-1, removedFriendListActivity.getIntent());
                    this.a.finish();
                }

                @Override // X.InterfaceC817150Vuo
                public final void onEndBtnClick(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    RemovedFriendListActivity removedFriendListActivity = this.a;
                    removedFriendListActivity.getClass();
                    DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(removedFriendListActivity);
                    duxAlertDialogBuilder.title(R.string.__res_0x7f1175b0);
                    duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f11647a, new ALambdaS950S0100000_13(removedFriendListActivity, 70));
                    duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f110cca, AFLambdaS426S0000000_13.get$arr$(50));
                    DialogInterfaceOnShowListenerC562650LvI onShowListener = new DialogInterface.OnShowListener() { // from class: X.0LvI
                        @Override // android.content.DialogInterface.OnShowListener
                        public final void onShow(DialogInterface dialogInterface) {
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("clean_recently_removed_follow_card", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("event_type", "show")), "com.ss.android.ugc.aweme.recentlyremoved.RemovedFriendListActivity", "com.ss.android.ugc.aweme.recentlyremoved.RemovedFriendListActivity$showClearRemovedFriendDialog$3", "onShow", "(Landroid/content/DialogInterface;)V", "0");
                        }
                    };
                    duxAlertDialogBuilder.getClass();
                    Intrinsics.checkNotNullParameter(onShowListener, "onShowListener");
                    duxAlertDialogBuilder.LIZIZ = onShowListener;
                    duxAlertDialogBuilder.cancelable(true);
                    duxAlertDialogBuilder.show();
                }
            });
        }
        C19363210iR c19363210iR = C19363210iR.LIZIZ;
        RelationItemViewMobParams.Builder builder = new RelationItemViewMobParams.Builder();
        builder.LIZ = "recently_removed_follow_card";
        builder.LJIIIZ = 80;
        builder.LJIIJ = -1;
        builder.LJJI = "others";
        builder.LJJ = 201;
        this.c = c19363210iR.LJIIIIZZ(this, new RelationItemViewMobParams(builder));
        WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(this, 1);
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(wrapLinearLayoutManager);
        }
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.c);
        }
        BaseAdapter<User> baseAdapter = this.c;
        if (baseAdapter != null) {
            baseAdapter.setShowFooter(true);
        }
        BaseAdapter<User> baseAdapter2 = this.c;
        if (baseAdapter2 != null) {
            baseAdapter2.LLLLLL(this);
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this);
        builderCreateDefaultBuilder.LIZ(R.string.__res_0x7f1175b1);
        builderCreateDefaultBuilder.LIZLLL(R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 3624));
        DmtStatusView dmtStatusView = this.e;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        DmtStatusView dmtStatusView2 = this.e;
        if (dmtStatusView2 != null) {
            dmtStatusView2.showLoading();
        }
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<User> list, boolean z) {
        BaseAdapter<User> baseAdapter = this.c;
        if (baseAdapter != null) {
            baseAdapter.setData(list);
        }
        DmtStatusView dmtStatusView = this.e;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        TextTitleBar textTitleBar = this.a;
        if (textTitleBar != null) {
            textTitleBar.setEndText(R.string.__res_0x7f1175af);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), RemovedFriendListActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002d  */
    @Override // X.C0XH9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoadMoreResult(java.util.List<com.ss.android.ugc.aweme.profile.model.User> r2, boolean r3) {
        /*
            r1 = this;
            if (r3 != 0) goto L2d
            com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<X.0Fvq> r0 = r1.d
            if (r0 == 0) goto L2b
            X.0G80 r0 = r0.getModel()
            X.0cdB r0 = (X.AbstractC1023460cdB) r0
            if (r0 == 0) goto L2b
            boolean r0 = r0.isNewDataEmpty()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L16:
            boolean r0 = X.C0G0D.LIZLLL(r0)
            if (r0 == 0) goto L2d
            com.ss.android.ugc.aweme.common.adapter.BaseAdapter<com.ss.android.ugc.aweme.profile.model.User> r0 = r1.c
            if (r0 == 0) goto L23
            r0.LLLLLLLLLL()
        L23:
            com.ss.android.ugc.aweme.common.adapter.BaseAdapter<com.ss.android.ugc.aweme.profile.model.User> r0 = r1.c
            if (r0 == 0) goto L2a
            r0.LLLLZI(r2)
        L2a:
            return
        L2b:
            r0 = 0
            goto L16
        L2d:
            com.ss.android.ugc.aweme.common.adapter.BaseAdapter<com.ss.android.ugc.aweme.profile.model.User> r0 = r1.c
            if (r0 == 0) goto L23
            r0.resetLoadMoreState()
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.recentlyremoved.RemovedFriendListActivity.onLoadMoreResult(java.util.List, boolean):void");
    }
}
