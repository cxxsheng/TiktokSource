package com.ss.android.ugc.aweme.im.sdk.group.review;

import X.C0XH9;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1321504za;
import X.C1723450uqC;
import X.C1754270vdu;
import X.C20432514qW;
import X.C20433114qc;
import X.C20433614qh;
import X.C514940K1h;
import X.C557170LmS;
import X.C557190LmU;
import X.C557200LmV;
import X.C557240LmZ;
import X.C561090Lsm;
import X.C561130Lsq;
import X.C561140Lsr;
import X.InterfaceC1512505pI;
import X.InterfaceC1847080y3b;
import X.InterfaceC557150LmQ;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.client.callback.IRequestListener2;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationAuditListResult;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.im.abtest.ImEnterGroupApplySetting;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS32S0300100_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KClass;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class EnterGroupReviewActivity extends BaseImSlideActivity implements SwipeRefreshLayout.OnRefreshListener, InterfaceC1512505pI, C0XH9<C561140Lsr>, InterfaceC557150LmQ {
    public static final /* synthetic */ int n = 0;
    public ImTextTitleBar d;
    public RecyclerView e;
    public DoubleBallSwipeRefreshLayout f;
    public C561130Lsq g;
    public DmtStatusView h;
    public BottomMultipleChoiceView i;
    public long k;

    /* renamed from: m, reason: collision with root package name */
    public C561090Lsm f10728m;
    public String j = "";
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(330));

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<C561140Lsr> list, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "enter_group_review";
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

    @Override // X.InterfaceC557150LmQ
    public final List<Object> getAdapterData() {
        return X3().mItems;
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        a4().loadMore();
    }

    public final C561130Lsq X3() {
        C561130Lsq c561130Lsq = this.g;
        if (c561130Lsq != null) {
            return c561130Lsq;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapter");
        return null;
    }

    public final BottomMultipleChoiceView Y3() {
        BottomMultipleChoiceView bottomMultipleChoiceView = this.i;
        if (bottomMultipleChoiceView != null) {
            return bottomMultipleChoiceView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bottomMultipleChoiceView");
        return null;
    }

    public final DoubleBallSwipeRefreshLayout Z3() {
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.f;
        if (doubleBallSwipeRefreshLayout != null) {
            return doubleBallSwipeRefreshLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
        return null;
    }

    public final C557200LmV a4() {
        return (C557200LmV) this.l.getValue();
    }

    public final ImTextTitleBar c4() {
        ImTextTitleBar imTextTitleBar = this.d;
        if (imTextTitleBar != null) {
            return imTextTitleBar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("titleBar");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        C1754270vdu.LJI().LJJIJLIJ();
    }

    public final DmtStatusView getStatusView() {
        DmtStatusView dmtStatusView = this.h;
        if (dmtStatusView != null) {
            return dmtStatusView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("statusView");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        a4().unBindView();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.gr.rev3.EnterGroupReviewActivity", "com_ss_android_ugc_aweme_im_sdk_group_review_EnterGroupReviewActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.gr.rev3.EnterGroupReviewActivity", "com_ss_android_ugc_aweme_im_sdk_group_review_EnterGroupReviewActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        if (X3().isShowFooter()) {
            X3().setShowFooter(false);
            X3().notifyDataSetChanged();
        }
        Z3().setRefreshing(false);
        getStatusView().showEmpty();
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        if (X3().mItems.size() == 0) {
            getStatusView().showLoading();
        } else {
            if (X3().LLLLZIL() >= 0) {
                return;
            }
            X3().showLoadMoreLoading();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
    public final void onRefresh() {
        if (PlatformAbility.LIZIZ.getNetwork().LJIIJJI(this)) {
            if (X3().getBasicItemCount() == 0) {
                getStatusView().showLoading();
            } else {
                X3().setShowFooter(false);
                getStatusView().reset();
            }
            C557200LmV c557200LmVA4 = a4();
            final EnterGroupReviewModel enterGroupReviewModel = (EnterGroupReviewModel) c557200LmVA4.mModel;
            if (enterGroupReviewModel != null) {
                IMLog.i("fetchNewestEnterGroupReviewData");
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                enterGroupReviewModel.e = false;
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                C20432514qW c20432514qWLIZ = C20433114qc.LIZ();
                int fetchApplyPageCount = ((ImEnterGroupApplySetting.Config) ImEnterGroupApplySetting.LIZIZ.getValue()).getFetchApplyPageCount();
                IRequestListener2<ConversationAuditListResult> iRequestListener2 = new IRequestListener2<ConversationAuditListResult>() { // from class: X.0Lt1
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                    }

                    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.util.Iterator] */
                    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.Object] */
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) throws JSONException {
                        String string;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fetchNewestEnterGroupReviewDataFailure error=");
                        if (iMError != null) {
                            string = iMError.toString();
                        } else {
                            string = null;
                        }
                        sb.append(string);
                        IMLog.i(StringBuilderCache.release(sb));
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        enterGroupReviewModel.LJIIJJI(true, false, iMError, jElapsedRealtime2, jElapsedRealtime2, 0L, null);
                        List<InterfaceC410620Fwf> list = enterGroupReviewModel.mNotifyListeners;
                        if (list != null) {
                            objectRef.element = list.iterator();
                            while (objectRef.element.hasNext()) {
                                Ref.ObjectRef<InterfaceC410620Fwf> objectRef3 = objectRef2;
                                ?? next = objectRef.element.next();
                                Intrinsics.checkNotNull(next, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.INotifyListener");
                                objectRef3.element = next;
                                objectRef2.element.onFailed(null);
                            }
                        }
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener2
                    public final void onSuccessWithInfo(ConversationAuditListResult conversationAuditListResult, IMError iMError) {
                        ThreadExtensionKt.LIZ(new ALambdaS32S0300100_13(conversationAuditListResult, jElapsedRealtime, enterGroupReviewModel, iMError, 1));
                    }
                };
                long j = enterGroupReviewModel.b;
                c20432514qWLIZ.getClass();
                C20432514qW.LIZJ("getNewestAuditList");
                C20433614qh.LIZLLL().LLLLLZL(0L, fetchApplyPageCount, j, iRequestListener2);
            }
            c557200LmVA4.showLoading();
            return;
        }
        X3().clearData();
        Z3().setRefreshing(false);
        getStatusView().showError(false);
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        X3().LLLLLLZZ();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void EnterGroupReviewRefreshEvent(C557190LmU event) {
        Intrinsics.checkNotNullParameter(event, "event");
        onRefresh();
    }

    @Override // X.InterfaceC557150LmQ
    public final void U2(C561140Lsr model) {
        Intrinsics.checkNotNullParameter(model, "model");
        C561130Lsq c561130LsqX3 = X3();
        if (c561130LsqX3 != null) {
            c561130LsqX3.LLLLZLL(model);
        }
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        if (X3().isShowFooter()) {
            X3().setShowFooter(false);
            X3().notifyDataSetChanged();
        }
        X3().clearData();
        getStatusView().showError();
    }

    @Override // X.InterfaceC557150LmQ
    public final void updateData(List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        X3().setData(list);
        if (list.isEmpty()) {
            if (!a4().getModel().c) {
                showLoadEmpty();
            } else {
                loadMore();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        long conversationShortId;
        final String stringExtra;
        MutableLiveData<C557170LmS> mutableLiveData;
        MutableLiveData<List<Long>> mutableLiveData2;
        String stringExtra2;
        String name = EnterGroupReviewActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d17cd);
        C1754270vdu.LIZ().LIZ().setupStatusBar(this);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.__res_0x7f060004);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
        String stringExtra3 = getIntent().getStringExtra("conversation_id");
        String str = "";
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.j = stringExtra3;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.j);
        if (conversationLJII != null) {
            conversationShortId = conversationLJII.getConversationShortId();
        } else {
            conversationShortId = 0;
        }
        this.k = conversationShortId;
        final String conversationId = this.j;
        Intent intent = getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("my_fan_group_list")) == null) {
            stringExtra = "";
        }
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C561090Lsm c561090Lsm = (C561090Lsm) ViewModelProviders.of(this, new ViewModelProvider.Factory(conversationId, stringExtra) { // from class: X.0LzB
            public final String a;
            public final String b;

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                return new C561090Lsm(this.a, this.b);
            }

            {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                Intrinsics.checkNotNullParameter(stringExtra, "enterFrom");
                this.a = conversationId;
                this.b = stringExtra;
            }
        }).get(C561090Lsm.class);
        this.f10728m = c561090Lsm;
        C561090Lsm c561090Lsm2 = null;
        if (c561090Lsm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterGroupReviewViewModel");
            c561090Lsm = null;
        }
        c561090Lsm.g = this;
        View viewFindViewById = findViewById(R.id.title_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ImTextTitleBar imTextTitleBar = (ImTextTitleBar) viewFindViewById;
        Intrinsics.checkNotNullParameter(imTextTitleBar, "<set-?>");
        this.d = imTextTitleBar;
        View viewFindViewById2 = findViewById(R.id.vp6);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById2;
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.e = recyclerView;
        View viewFindViewById3 = findViewById(R.id.s73);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = (DoubleBallSwipeRefreshLayout) viewFindViewById3;
        Intrinsics.checkNotNullParameter(doubleBallSwipeRefreshLayout, "<set-?>");
        this.f = doubleBallSwipeRefreshLayout;
        View viewFindViewById4 = findViewById(R.id.rpp);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        BottomMultipleChoiceView bottomMultipleChoiceView = (BottomMultipleChoiceView) viewFindViewById4;
        Intrinsics.checkNotNullParameter(bottomMultipleChoiceView, "<set-?>");
        this.i = bottomMultipleChoiceView;
        View viewFindViewById5 = findViewById(R.id.uje);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        DmtStatusView dmtStatusView = (DmtStatusView) viewFindViewById5;
        Intrinsics.checkNotNullParameter(dmtStatusView, "<set-?>");
        this.h = dmtStatusView;
        DmtStatusView statusView = getStatusView();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this);
        builderCreateDefaultBuilder.useDefaultLoadingView();
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(this);
        builder.LIZLLL(R.drawable.__res_0x7f0840be);
        builder.title(R.string.__res_0x7f114986);
        builder.desc(R.string.__res_0x7f1141dc);
        builderCreateDefaultBuilder.setEmptyViewStatus(builder.build());
        builderCreateDefaultBuilder.setErrorView(R.drawable.__res_0x7f0840bf, R.string.__res_0x7f11b48d, R.string.__res_0x7f11b489, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 2782));
        statusView.setBuilder(builderCreateDefaultBuilder);
        C561090Lsm c561090Lsm3 = this.f10728m;
        if (c561090Lsm3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterGroupReviewViewModel");
            c561090Lsm3 = null;
        }
        if (c561090Lsm3.hl1()) {
            c4().setRightTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f0601f2));
        }
        Intent intent2 = getIntent();
        if (intent2 != null && (stringExtra2 = intent2.getStringExtra("my_fan_group_list")) != null) {
            str = stringExtra2;
        }
        EnterGroupReviewActivity$initView$1 enterGroupReviewActivity$initView$1 = new EnterGroupReviewActivity$initView$1(this);
        EnterGroupReviewActivity$initView$2 enterGroupReviewActivity$initView$2 = new EnterGroupReviewActivity$initView$2(this);
        ALambdaS897S0100000_13 aLambdaS897S0100000_13 = new ALambdaS897S0100000_13(this, 521);
        C561090Lsm c561090Lsm4 = this.f10728m;
        if (c561090Lsm4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterGroupReviewViewModel");
            c561090Lsm4 = null;
        }
        this.g = new C561130Lsq(str, enterGroupReviewActivity$initView$1, enterGroupReviewActivity$initView$2, aLambdaS897S0100000_13, c561090Lsm4);
        RecyclerView recyclerView2 = this.e;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycleView");
            recyclerView2 = null;
        }
        recyclerView2.setAdapter(X3());
        RecyclerView recyclerView3 = this.e;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycleView");
            recyclerView3 = null;
        }
        recyclerView3.setLayoutManager(new WrapLinearLayoutManager(this));
        Z3().setOnRefreshListener(this);
        X3().o = this;
        X3().setShowFooter(false);
        a4().bindModel(new EnterGroupReviewModel(X3(), this.k));
        a4().LJJ(this);
        c4().setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0LmT
            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void R3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void S3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void T3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void U3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void V3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void W3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void X3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void Y3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZIZ() {
                this.LIZ.finish();
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZ() {
                C561090Lsm c561090Lsm5 = this.LIZ.f10728m;
                C561090Lsm c561090Lsm6 = null;
                if (c561090Lsm5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("enterGroupReviewViewModel");
                    c561090Lsm5 = null;
                }
                if (c561090Lsm5.hl1()) {
                    C561090Lsm c561090Lsm7 = this.LIZ.f10728m;
                    if (c561090Lsm7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("enterGroupReviewViewModel");
                        c561090Lsm7 = null;
                    }
                    if (!c561090Lsm7.Zk1()) {
                        C561090Lsm c561090Lsm8 = this.LIZ.f10728m;
                        if (c561090Lsm8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("enterGroupReviewViewModel");
                        } else {
                            c561090Lsm6 = c561090Lsm8;
                        }
                        MutableLiveData<Boolean> mutableLiveData3 = c561090Lsm6.e;
                        Boolean value = mutableLiveData3.getValue();
                        Boolean bool = Boolean.TRUE;
                        if (Intrinsics.areEqual(value, bool)) {
                            bool = Boolean.FALSE;
                        }
                        mutableLiveData3.setValue(bool);
                    }
                }
            }
        });
        C561090Lsm c561090Lsm5 = this.f10728m;
        if (c561090Lsm5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterGroupReviewViewModel");
            c561090Lsm5 = null;
        }
        if (c561090Lsm5.hl1()) {
            BottomMultipleChoiceView bottomMultipleChoiceViewY3 = Y3();
            Context context = bottomMultipleChoiceViewY3.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            LifecycleOwner lifecycleOwner = ContextExtKt.getLifecycleOwner(context);
            if (lifecycleOwner != null) {
                C561090Lsm enterGroupReviewVM = bottomMultipleChoiceViewY3.getEnterGroupReviewVM();
                if (enterGroupReviewVM != null && (mutableLiveData2 = enterGroupReviewVM.d) != null) {
                    mutableLiveData2.observe(lifecycleOwner, new C514940K1h(new ALambdaS897S0100000_13(bottomMultipleChoiceViewY3, 517)));
                }
                C561090Lsm enterGroupReviewVM2 = bottomMultipleChoiceViewY3.getEnterGroupReviewVM();
                if (enterGroupReviewVM2 != null && (mutableLiveData = enterGroupReviewVM2.c) != null) {
                    mutableLiveData.observe(lifecycleOwner, new C514940K1h(new ALambdaS897S0100000_13(bottomMultipleChoiceViewY3, 518)));
                }
            }
            C561090Lsm c561090Lsm6 = this.f10728m;
            if (c561090Lsm6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("enterGroupReviewViewModel");
                c561090Lsm6 = null;
            }
            if (c561090Lsm6.Zk1()) {
                C561090Lsm c561090Lsm7 = this.f10728m;
                if (c561090Lsm7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("enterGroupReviewViewModel");
                    c561090Lsm7 = null;
                }
                MutableLiveData<Boolean> mutableLiveData3 = c561090Lsm7.e;
                Boolean value = mutableLiveData3.getValue();
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(value, bool)) {
                    bool = Boolean.FALSE;
                }
                mutableLiveData3.setValue(bool);
            }
            C561090Lsm c561090Lsm8 = this.f10728m;
            if (c561090Lsm8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("enterGroupReviewViewModel");
                c561090Lsm8 = null;
            }
            c561090Lsm8.e.observe(this, new C1321504za(new ALambdaS897S0100000_13(this, 519)));
            C561090Lsm c561090Lsm9 = this.f10728m;
            if (c561090Lsm9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("enterGroupReviewViewModel");
            } else {
                c561090Lsm2 = c561090Lsm9;
            }
            c561090Lsm2.c.observe(this, new C1321504za(new ALambdaS897S0100000_13(this, 520)));
        }
        onRefresh();
        EventBusWrapper.register(this);
    }

    @Override // X.InterfaceC557150LmQ
    public final void LLLLLILLIL(int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        X3().notifyItemChanged(i, payloads);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), EnterGroupReviewActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<C561140Lsr> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        IMModuleTag iMModuleTag = IMModuleTag.ENTER_GROUP_REVIEW;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadMoreResult ");
        sb.append(list.size());
        sb.append(", ");
        sb.append(z);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        X3().setShowFooter(true);
        Z3().setRefreshing(false);
        getStatusView().reset();
        C561130Lsq c561130LsqX3 = X3();
        int iLLLLZIL = c561130LsqX3.LLLLZIL();
        if (iLLLLZIL >= 0) {
            Object obj = c561130LsqX3.mItems.get(iLLLLZIL);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.group.review.EnterGroupReviewStatus");
            ((C557240LmZ) obj).LJIJJ = 3;
            c561130LsqX3.notifyItemChanged(iLLLLZIL);
        }
        C561130Lsq c561130LsqX32 = X3();
        c561130LsqX32.getClass();
        if (!list.isEmpty()) {
            List arrayList = c561130LsqX32.mItems;
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            if (c561130LsqX32.LLLLZIL() >= 0) {
                arrayList.remove(c561130LsqX32.LLLLZIL());
                c561130LsqX32.notifyItemRemoved(c561130LsqX32.LLLLZIL());
            }
            arrayList.addAll(list);
            c561130LsqX32.setData(arrayList);
        }
        Collection collection = X3().mItems;
        if (collection != null && !collection.isEmpty()) {
            if (a4().getModel().c) {
                X3().setShowFooter(true);
                X3().resetLoadMoreState();
                return;
            } else {
                X3().setShowFooter(true);
                X3().LLLLLLLLLL();
                return;
            }
        }
        showLoadEmpty();
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<C561140Lsr> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        IMModuleTag iMModuleTag = IMModuleTag.ENTER_GROUP_REVIEW;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRefreshResult, ");
        sb.append(list.size());
        sb.append(", ");
        sb.append(z);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Z3().setRefreshing(false);
        getStatusView().reset();
        X3().setData(list);
        if (list.isEmpty()) {
            showLoadEmpty();
            return;
        }
        if (X3().LLLLZIL() >= 0) {
            X3().setShowFooter(false);
        } else if (a4().getModel().c) {
            X3().setShowFooter(true);
            X3().resetLoadMoreState();
        } else {
            X3().setShowFooter(true);
            X3().LLLLLLLLLL();
        }
    }
}
