package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.quick.presenter;

import X.C1006140cBF;
import X.C1229530hzY;
import X.C1972707hK;
import X.C8398039t;
import X.C882420Ycn;
import X.InterfaceC1992507kW;
import Y.ACListenerS42S0100000_4;
import Y.ACallableS0S1100000_1;
import Y.AConsumerS115S0100000_28;
import Y.AOSubscribeS49S0201000_19;
import Y.ATListenerS634S0100000_28;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.SimpleOnGestureListenerProxy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.ui.MaxHeightScrollView;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.widget.DiggLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.quick.presenter.ClickDescFeedLayerMaskNickNameAndBlankPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.metrics.LikeVideoEvent;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS110S0101000_4;
import kotlin.jvm.internal.ALambdaS135S1200000_4;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class ClickDescFeedLayerMaskNickNameAndBlankPresenter extends FeedKtAsyncPresenter {
    public static final /* synthetic */ int z = 0;
    public final Fragment q;
    public final ILargeFontModeService r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public MaxHeightScrollView f9944t;
    public DiggLayout u;
    public ViewGroup v;
    public View w;
    public DuxTextView x;
    public final CompositeDisposable y;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final QModel LJJIIJZLJL(QModel qModel) {
        return qModel;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        this.y.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJJJLL() {
        String str;
        T tLJIIJJI;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ == null) {
            return;
        }
        String str2 = "";
        ALambdaS135S1200000_4 aLambdaS135S1200000_4 = new ALambdaS135S1200000_4(this, "", new AccountProxyService.OnLoginCallback() { // from class: X.0kNQ
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                this.a.LJJJJLL();
            }
        }, 5);
        boolean z2 = false;
        if (!AccountProxyService.userService().isLogin()) {
            aLambdaS135S1200000_4.invoke();
            return;
        }
        if (awemeLJJIJLIJ.getUserDigg() == 0) {
            z2 = true;
        }
        Context context = getQContext().context();
        if (z2) {
            if (awemeLJJIJLIJ.isCanPlay() && !awemeLJJIJLIJ.isDelete()) {
                if (PrivacyPermissionService.LIZIZ.LIZ(awemeLJJIJLIJ)) {
                    DmtToast.makeNeutralToast(context, R.string.__res_0x7f116c94).show();
                    return;
                }
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                if (TextUtils.isEmpty(C1006140cBF.LJIIJJI())) {
                    str = "getCurrentCityCode(...)";
                    tLJIIJJI = C1006140cBF.LIZJ();
                } else {
                    str = "getSelectCityCode(...)";
                    tLJIIJJI = C1006140cBF.LJIIJJI();
                }
                Intrinsics.checkNotNullExpressionValue(tLJIIJJI, str);
                objectRef.element = tLJIIJJI;
                Disposable disposableSubscribe = Observable.create(new AOSubscribeS49S0201000_19(awemeLJJIJLIJ, objectRef, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) AFLambdaS377S0000000_19.get$arr$(333), 40), new AConsumerS115S0100000_28((Function1) new ALambdaS110S0101000_4(1, context, 1), 40));
                if (disposableSubscribe != null) {
                    this.y.add(disposableSubscribe);
                }
                LikeVideoEvent likeVideoEvent = new LikeVideoEvent("like");
                likeVideoEvent.LJJJJIZL(awemeLJJIJLIJ);
                likeVideoEvent.LIZJ = "recommend_page";
                likeVideoEvent.LJJLIIIJ = "click_double_like";
                C882420Ycn c882420Ycn = C1972707hK.LIZ;
                String requestId = awemeLJJIJLIJ.getRequestId();
                if (requestId != null) {
                    str2 = requestId;
                }
                String strLIZIZ = c882420Ycn.LIZIZ(str2);
                C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                likeVideoEvent.LJ("log_pb", strLIZIZ, c8398039t);
                likeVideoEvent.LJ("is_in_client_show", ProfileManager.VERSION, c8398039t);
                likeVideoEvent.LJ("to_user_id", awemeLJJIJLIJ.getAuthorUid(), c8398039t);
                likeVideoEvent.LJ("show_from", "title_toast", c8398039t);
                likeVideoEvent.post();
                return;
            }
            DmtToast.makeNeutralToast(context, R.string.__res_0x7f113023).show();
        }
    }

    public final void LJJJJLI(String str) {
        QLiveData<String> qLiveData;
        Task.call(new ACallableS0S1100000_1(this, str, 2), MobClickHelper.getExecutorService());
        C1229530hzY c1229530hzY = (C1229530hzY) this.s.getValue();
        if (c1229530hzY != null && (qLiveData = c1229530hzY.b) != null) {
            qLiveData.postValue(str);
        }
    }

    public ClickDescFeedLayerMaskNickNameAndBlankPresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.q = fragment;
        this.r = LargeFontModeService.LIZ();
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 222));
        this.y = new CompositeDisposable();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        boolean z2;
        DiggLayout diggLayout;
        View view;
        View view2;
        getQContext().setFragment(this.q);
        Fragment fragment = this.q;
        if (fragment.isAdded() && !fragment.isDetached()) {
            z2 = true;
        } else {
            z2 = false;
        }
        ViewGroup viewGroup = null;
        if (z2 && (view2 = fragment.getView()) != null) {
            diggLayout = (DiggLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.f6p);
        } else {
            diggLayout = null;
        }
        this.u = diggLayout;
        Fragment fragment2 = this.q;
        if (fragment2.isAdded() && !fragment2.isDetached() && (view = fragment2.getView()) != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zq7);
        }
        this.v = viewGroup;
        this.f9944t = (MaxHeightScrollView) getQuery().LJIIJ(R.id.fwx).LJJIJL();
        this.w = getQuery().LJIIJ(R.id.fwv).LJJIJL();
        this.x = (DuxTextView) getQuery().LJIIJ(R.id._32s_res_0x7f0ac2e5).LJJIJL();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        GestureDetector gestureDetector = new GestureDetector(getQContext().context(), new SimpleOnGestureListenerProxy() { // from class: X.0kNU
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.LJJJJLL();
                DiggLayout diggLayout = this.a.u;
                if (diggLayout != null) {
                    diggLayout.LIZIZ(e.getRawX(), e.getRawY());
                }
                return super.onDoubleTap(e);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.LJJJJLI("click_blank");
                return onSingleTapConfirmed(e);
            }

            @Override // com.ss.android.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent == null || !C812600VnT.LIZ(motionEvent.getX(), e2.getX(), motionEvent.getY(), e2.getY())) {
                    return false;
                }
                this.a.LJJJJLI("slide_blank");
                return true;
            }
        });
        View view2 = this.w;
        if (view2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view2, new ATListenerS634S0100000_28(gestureDetector, 2));
        }
        GestureDetector gestureDetector2 = new GestureDetector(getQContext().context(), new GestureDetector.SimpleOnGestureListener() { // from class: X.0kNS
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return super.onSingleTapConfirmed(e);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.LJJJJLL();
                DiggLayout diggLayout = this.a.u;
                if (diggLayout != null) {
                    diggLayout.LIZIZ(e.getRawX(), e.getRawY());
                }
                return super.onDoubleTap(e);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                boolean z2;
                MaxHeightScrollView maxHeightScrollView;
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent == null) {
                    return false;
                }
                float x = motionEvent.getX();
                float x2 = e2.getX();
                float y = motionEvent.getY();
                float y2 = e2.getY();
                MaxHeightScrollView maxHeightScrollView2 = this.a.f9944t;
                if (maxHeightScrollView2 != null && maxHeightScrollView2.canScrollVertically(-1)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 || ((maxHeightScrollView = this.a.f9944t) != null && maxHeightScrollView.canScrollVertically(1))) {
                    float fAbs = Math.abs(x - x2);
                    if (fAbs - Math.abs(y - y2) > 0.0f && fAbs >= 40.0f) {
                        this.a.LJJJJLI("slide_title");
                    }
                    return true;
                }
                if (!C812600VnT.LIZ(x, x2, y, y2)) {
                    return false;
                }
                this.a.LJJJJLI("slide_title");
                return true;
            }
        });
        MaxHeightScrollView maxHeightScrollView = this.f9944t;
        if (maxHeightScrollView != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(maxHeightScrollView, new ATListenerS634S0100000_28(gestureDetector2, 3));
        }
        GestureDetector gestureDetector3 = new GestureDetector(getQContext().context(), new GestureDetector.SimpleOnGestureListener() { // from class: X.0kNT
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.LJJJJLL();
                DiggLayout diggLayout = this.a.u;
                if (diggLayout != null) {
                    diggLayout.LIZIZ(e.getRawX(), e.getRawY());
                }
                return super.onDoubleTap(e);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.LJJJJLI("click_blank");
                return super.onSingleTapConfirmed(e);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent == null || !C812600VnT.LIZ(motionEvent.getX(), e2.getX(), motionEvent.getY(), e2.getY())) {
                    return false;
                }
                this.a.LJJJJLI("slide_blank");
                return true;
            }
        });
        ViewGroup viewGroup = this.v;
        if (viewGroup != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup, new ATListenerS634S0100000_28(gestureDetector3, 4));
        }
        final DuxTextView duxTextView = this.x;
        if (duxTextView != null) {
            TimonTransmit.android_view_View_post(duxTextView, new Runnable() { // from class: X.08dh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    User author;
                    Aweme awemeLJJIJLIJ = this.a.LJJIJLIJ();
                    if (awemeLJJIJLIJ != null && (author = awemeLJJIJLIJ.getAuthor()) != null) {
                        ClickDescFeedLayerMaskNickNameAndBlankPresenter clickDescFeedLayerMaskNickNameAndBlankPresenter = this.a;
                        DuxTextView duxTextView2 = duxTextView;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('@');
                        clickDescFeedLayerMaskNickNameAndBlankPresenter.getClass();
                        sb.append(UserNameUtils.LIZIZ(author, ""));
                        duxTextView2.setText(StringBuilderCache.release(sb));
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS42S0100000_4(this.a, 271));
                    if (this.a.r.isLargeFontMode()) {
                        DuxTextView duxTextView3 = duxTextView;
                        ViewGroup.LayoutParams layoutParams = duxTextView3.getLayoutParams();
                        layoutParams.height = (int) (duxTextView.getHeight() * this.a.r.getCurrentFontScale());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView3, layoutParams);
                    }
                }
            });
        }
    }
}
