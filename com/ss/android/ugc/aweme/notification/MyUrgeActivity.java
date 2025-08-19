package com.ss.android.ugc.aweme.notification;

import X.C0XH9;
import X.C1034240cuZ;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1321810kOO;
import X.C1363380lTR;
import X.C1745020vOz;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.titlebar.DuxNormalTitleBar;
import com.bytedance.dux.titlebar.listener.OnTitleBarClickListener;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.im.platform.PlatformAbility;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.message.model.UrgeUserStruct;
import com.ss.android.ugc.aweme.notification.model.MyUrgeModel;
import com.ss.android.ugc.aweme.notification.view.FixedLinearlayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MyUrgeActivity extends BaseImAmeSSActivity implements C0XH9<UrgeUserStruct>, InterfaceC1512505pI, WeakHandler.IHandler {
    public RecyclerView a;
    public C1034240cuZ b;
    public C1321810kOO c;
    public DuxNormalTitleBar d;
    public DmtStatusView e;

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<UrgeUserStruct> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public final void showLoading() {
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparent(this);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        PlatformAbility.LIZIZ.getLegacy().onFinish(this);
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        C1034240cuZ c1034240cuZ = this.b;
        if (c1034240cuZ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c1034240cuZ = null;
        }
        c1034240cuZ.showLoadMoreLoading();
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        C1321810kOO c1321810kOO = this.c;
        if (c1321810kOO == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            c1321810kOO = null;
        }
        c1321810kOO.sendRequest(4);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C1321810kOO c1321810kOO = this.c;
        if (c1321810kOO == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            c1321810kOO = null;
        }
        c1321810kOO.unBindView();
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

    @Override // com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.no.myu", "com_ss_android_ugc_aweme_notification_MyUrgeActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.no.myu", "com_ss_android_ugc_aweme_notification_MyUrgeActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void onRefresh() {
        C1034240cuZ c1034240cuZ = null;
        C1321810kOO c1321810kOO = null;
        if (PlatformAbility.LIZIZ.getNetwork().LJIIJJI(this)) {
            C1034240cuZ c1034240cuZ2 = this.b;
            if (c1034240cuZ2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                c1034240cuZ2 = null;
            }
            List<T> list = c1034240cuZ2.mItems;
            if (list == 0 || list.size() == 0) {
                DmtStatusView dmtStatusView = this.e;
                if (dmtStatusView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statusView");
                    dmtStatusView = null;
                }
                dmtStatusView.showLoading();
            }
            C1321810kOO c1321810kOO2 = this.c;
            if (c1321810kOO2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
            } else {
                c1321810kOO = c1321810kOO2;
            }
            c1321810kOO.sendRequest(1);
            return;
        }
        C1034240cuZ c1034240cuZ3 = this.b;
        if (c1034240cuZ3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            c1034240cuZ = c1034240cuZ3;
        }
        List<T> list2 = c1034240cuZ.mItems;
        if (list2 != 0 && list2.size() != 0) {
            return;
        }
        Worker.postMain(new Runnable() { // from class: X.0kOJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!this.a.isViewValid()) {
                    return;
                }
                DmtStatusView dmtStatusView2 = this.a.e;
                if (dmtStatusView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statusView");
                    dmtStatusView2 = null;
                }
                dmtStatusView2.showError();
                C1745020vOz.LIZIZ(this.a, R.string.network_unavailable, 0, 12);
            }
        }, 100);
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        C1034240cuZ c1034240cuZ = this.b;
        DmtStatusView dmtStatusView = null;
        if (c1034240cuZ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c1034240cuZ = null;
        }
        if (c1034240cuZ.isShowFooter()) {
            C1034240cuZ c1034240cuZ2 = this.b;
            if (c1034240cuZ2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                c1034240cuZ2 = null;
            }
            c1034240cuZ2.setShowFooter(false);
            C1034240cuZ c1034240cuZ3 = this.b;
            if (c1034240cuZ3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                c1034240cuZ3 = null;
            }
            c1034240cuZ3.notifyDataSetChanged();
        }
        C1034240cuZ c1034240cuZ4 = this.b;
        if (c1034240cuZ4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c1034240cuZ4 = null;
        }
        List<T> list = c1034240cuZ4.mItems;
        if (list == 0 || list.size() == 0) {
            DmtStatusView dmtStatusView2 = this.e;
            if (dmtStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                dmtStatusView = dmtStatusView2;
            }
            dmtStatusView.showEmpty();
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        C1034240cuZ c1034240cuZ = this.b;
        if (c1034240cuZ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c1034240cuZ = null;
        }
        c1034240cuZ.LLLLLLZZ();
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Object obj = msg.obj;
        if (obj instanceof Exception) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Exception");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
            Object obj2 = msg.obj;
            if (obj2 instanceof ApiServerException) {
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException");
                C1745020vOz.LIZJ(this, ((ApiServerException) obj2).getErrorMsg(), 12);
                return;
            }
            return;
        }
        if (obj instanceof BaseResponse) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.BaseResponse");
            BaseResponse baseResponse = (BaseResponse) obj;
            if (baseResponse.status_code != 0 && !TextUtils.isEmpty(baseResponse.status_msg)) {
                C1745020vOz.LIZJ(this, baseResponse.status_msg, 12);
            }
        }
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        C1034240cuZ c1034240cuZ = this.b;
        DmtStatusView dmtStatusView = null;
        if (c1034240cuZ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c1034240cuZ = null;
        }
        if (c1034240cuZ.isShowFooter()) {
            C1034240cuZ c1034240cuZ2 = this.b;
            if (c1034240cuZ2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                c1034240cuZ2 = null;
            }
            c1034240cuZ2.setShowFooter(false);
            C1034240cuZ c1034240cuZ3 = this.b;
            if (c1034240cuZ3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                c1034240cuZ3 = null;
            }
            c1034240cuZ3.notifyDataSetChanged();
        }
        C1034240cuZ c1034240cuZ4 = this.b;
        if (c1034240cuZ4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c1034240cuZ4 = null;
        }
        List<T> list = c1034240cuZ4.mItems;
        if (list == 0 || list.size() == 0) {
            DmtStatusView dmtStatusView2 = this.e;
            if (dmtStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                dmtStatusView = dmtStatusView2;
            }
            dmtStatusView.showError();
        }
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [X.0kOO, X.1CmQ] */
    @Override // com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        SimpleItemAnimator simpleItemAnimator;
        String name = MyUrgeActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d04dc);
        findViewById(R.id.status_bar).getLayoutParams().height = StatusBarUtils.getStatusBarHeight(this);
        View viewFindViewById = findViewById(R.id.uje);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.e = (DmtStatusView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.sed);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.a = (RecyclerView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.title_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.d = (DuxNormalTitleBar) viewFindViewById3;
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(this);
        builder.LIZLLL(R.drawable.__res_0x7f0840be);
        builder.LJFF(getString(R.string.__res_0x7f116134));
        builder.LIZ.LJIIZILJ = true;
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtStatusView dmtStatusView = this.e;
        DmtStatusView dmtStatusView2 = null;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this);
        builderCreateDefaultBuilder.useDefaultLoadingView();
        builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild);
        builderCreateDefaultBuilder.setErrorView(R.drawable.__res_0x7f0840bf, R.string.__res_0x7f11b48d, R.string.__res_0x7f11b489, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 3254));
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        DuxNormalTitleBar duxNormalTitleBar = this.d;
        if (duxNormalTitleBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            duxNormalTitleBar = null;
        }
        duxNormalTitleBar.setOnTitleBarClickListener(new OnTitleBarClickListener() { // from class: X.0kOK
            @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
            public final void onEndBtnClick(View view) {
            }

            @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
            public final void onBackClick(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                this.a.finish();
            }
        });
        ?? r1 = new BaseListPresenter<MyUrgeModel>() { // from class: X.0kOO
        };
        this.c = r1;
        r1.bindModel(new MyUrgeModel());
        C1321810kOO c1321810kOO = this.c;
        if (c1321810kOO == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            c1321810kOO = null;
        }
        c1321810kOO.LJJ(this);
        RecyclerView recyclerView = this.a;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.addOnScrollListener(new C1363380lTR(this));
        RecyclerView recyclerView2 = this.a;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        RecyclerView.ItemAnimator itemAnimator = recyclerView2.getItemAnimator();
        if (itemAnimator instanceof SimpleItemAnimator) {
            simpleItemAnimator = (SimpleItemAnimator) itemAnimator;
        } else {
            simpleItemAnimator = null;
        }
        if (simpleItemAnimator != null) {
            simpleItemAnimator.setSupportsChangeAnimations(false);
        }
        RecyclerView recyclerView3 = this.a;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setLayoutManager(new FixedLinearlayoutManager(this));
        C1034240cuZ c1034240cuZ = new C1034240cuZ();
        this.b = c1034240cuZ;
        c1034240cuZ.o = this;
        c1034240cuZ.setShowFooter(false);
        RecyclerView recyclerView4 = this.a;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView4 = null;
        }
        C1034240cuZ c1034240cuZ2 = this.b;
        if (c1034240cuZ2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c1034240cuZ2 = null;
        }
        recyclerView4.setAdapter(c1034240cuZ2);
        DmtStatusView dmtStatusView3 = this.e;
        if (dmtStatusView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            dmtStatusView2 = dmtStatusView3;
        }
        dmtStatusView2.showLoading();
        onRefresh();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MyUrgeActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<UrgeUserStruct> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        C1321810kOO c1321810kOO = null;
        if (z) {
            C1034240cuZ c1034240cuZ = this.b;
            if (c1034240cuZ == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                c1034240cuZ = null;
            }
            c1034240cuZ.resetLoadMoreState();
        } else {
            C1034240cuZ c1034240cuZ2 = this.b;
            if (c1034240cuZ2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                c1034240cuZ2 = null;
            }
            c1034240cuZ2.LLLLLLLLLL();
        }
        C1034240cuZ c1034240cuZ3 = this.b;
        if (c1034240cuZ3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c1034240cuZ3 = null;
        }
        C1321810kOO c1321810kOO2 = this.c;
        if (c1321810kOO2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        } else {
            c1321810kOO = c1321810kOO2;
        }
        Object data = c1321810kOO.mModel.getData();
        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
        MyUrgeModel.Data data2 = (MyUrgeModel.Data) data;
        c1034240cuZ3.getClass();
        Intrinsics.checkNotNullParameter(data2, "data");
        c1034240cuZ3.LLLLZI(C1034240cuZ.LLLZI(data2));
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<UrgeUserStruct> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        DmtStatusView dmtStatusView = null;
        if (z) {
            C1034240cuZ c1034240cuZ = this.b;
            if (c1034240cuZ == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                c1034240cuZ = null;
            }
            c1034240cuZ.setShowFooter(true);
            C1034240cuZ c1034240cuZ2 = this.b;
            if (c1034240cuZ2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                c1034240cuZ2 = null;
            }
            c1034240cuZ2.resetLoadMoreState();
        } else {
            C1034240cuZ c1034240cuZ3 = this.b;
            if (c1034240cuZ3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                c1034240cuZ3 = null;
            }
            c1034240cuZ3.setShowFooter(false);
        }
        C1034240cuZ c1034240cuZ4 = this.b;
        if (c1034240cuZ4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c1034240cuZ4 = null;
        }
        C1321810kOO c1321810kOO = this.c;
        if (c1321810kOO == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            c1321810kOO = null;
        }
        Object data = c1321810kOO.mModel.getData();
        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
        MyUrgeModel.Data data2 = (MyUrgeModel.Data) data;
        c1034240cuZ4.getClass();
        Intrinsics.checkNotNullParameter(data2, "data");
        c1034240cuZ4.setData(C1034240cuZ.LLLZI(data2));
        DmtStatusView dmtStatusView2 = this.e;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            dmtStatusView = dmtStatusView2;
        }
        dmtStatusView.reset();
    }
}
