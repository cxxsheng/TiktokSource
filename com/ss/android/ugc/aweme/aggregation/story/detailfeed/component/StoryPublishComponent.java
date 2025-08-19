package com.ss.android.ugc.aweme.aggregation.story.detailfeed.component;

import O.O;
import X.C0XK0;
import X.C1044620dBJ;
import X.C1405120mYl;
import X.C1405140mYn;
import X.InterfaceC1405160mYp;
import X.InterfaceC1659530tB6;
import Y.AConsumerS116S0100000_29;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aggregation.story.detailfeed.util.StoryPublishManager;
import com.ss.android.ugc.aweme.closefriends.runtime.publish.MomentPublishManager;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishManager;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.services.social.closefriends.IPublishStateChangeEvent;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes24.dex */
public final class StoryPublishComponent extends AbsFeedComponent implements InterfaceC1405160mYp {
    public static final /* synthetic */ int s = 0;
    public final Lazy j;
    public C0XK0 k;
    public Function0<Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public int f8532m;
    public List<IMomentPublishModel> n;
    public IMomentPublishModel o;
    public final Set<IMomentPublishModel> p;
    public final CompositeDisposable q;
    public boolean r;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "StoryPublishComponent";
    }

    public final IMomentPublishManager LJJZ() {
        ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService;
        INowCameraComponentService nowComponentService;
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService == null || (iCloseFriendsExternalServiceCloseFriendsExternalService = iExternalService.closeFriendsExternalService()) == null || (nowComponentService = iCloseFriendsExternalServiceCloseFriendsExternalService.getNowComponentService()) == null) {
            return null;
        }
        nowComponentService.LIZ();
        return MomentPublishManager.LIZ;
    }

    @Override // X.InterfaceC1405160mYp
    public final void onHide() {
        if (!this.n.isEmpty()) {
            LJL(this.n.get(0));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass1(null), 3, null);
        this.q.clear();
        StoryPublishManager storyPublishManager = StoryPublishManager.LJ;
        AFLambdaS327S0000000_29 callback = this.l;
        if (callback == null) {
            callback = AFLambdaS327S0000000_29.get$arr$(159);
        }
        storyPublishManager.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((ArrayList) storyPublishManager.LIZJ).remove(callback);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        this.f8532m = i;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.aggregation.story.detailfeed.component.StoryPublishComponent$onDestroyView$1", f = "StoryPublishComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.aggregation.story.detailfeed.component.StoryPublishComponent$onDestroyView$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StoryPublishComponent.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                StoryPublishComponent storyPublishComponent = StoryPublishComponent.this;
                for (IMomentPublishModel iMomentPublishModel : storyPublishComponent.p) {
                    IMomentPublishManager iMomentPublishManagerLJJZ = storyPublishComponent.LJJZ();
                    if (iMomentPublishManagerLJJZ != null) {
                        Boxing.boxBoolean(iMomentPublishManagerLJJZ.deletePendingTask(iMomentPublishModel));
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryPublishComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 111));
        this.n = new ArrayList();
        this.p = new LinkedHashSet();
        this.q = new CompositeDisposable();
    }

    public final void LJL(IMomentPublishModel iMomentPublishModel) {
        IMomentPublishModel iMomentPublishModel2;
        try {
            this.o = iMomentPublishModel;
            if (!CollectionsKt___CollectionsKt.contains(this.p, iMomentPublishModel) && (iMomentPublishModel2 = this.o) != null) {
                this.p.add(iMomentPublishModel2);
            }
            this.n.remove(iMomentPublishModel);
            ((C1405140mYn) this.j.getValue()).LIZIZ(iMomentPublishModel);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ag.sto2.det2.com3.sto25", "hssna2bar", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("StoryFeedDetailComponent", O.C("handleShowSnackBar failed reason ", e.getMessage()));
        }
    }

    @Override // X.InterfaceC1405160mYp
    public final void LJJJIL(IMomentPublishModel publishModel) {
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("publish draft permission = ");
        sb.append(publishModel.getPermissionType());
        sb.append(", after permission = ");
        C1405120mYl c1405120mYl = C1405120mYl.LIZIZ;
        sb.append(c1405120mYl.LIZJ());
        ALog.i("StoryFeedDetailComponent", StringBuilderCache.release(sb));
        if (c1405120mYl.LIZIZ().contains(Integer.valueOf(publishModel.getPermissionType()))) {
            publishModel.setPermission(c1405120mYl.LIZJ());
        }
        IMomentPublishManager iMomentPublishManagerLJJZ = LJJZ();
        if (iMomentPublishManagerLJJZ != null) {
            ((MomentPublishManager) iMomentPublishManagerLJJZ).commitRetryTask(getContext(), publishModel);
        }
        LJLIL(publishModel.getPublishId(), true, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Observable<IPublishStateChangeEvent> observableObservePublishFail;
        Disposable disposableSubscribe;
        Observable<IPublishStateChangeEvent> observableObservePublishSuccess;
        Disposable disposableSubscribe2;
        Observable<IMomentPublishModel> observableObservePublishFakeSuccess;
        Disposable disposableSubscribe3;
        LJLIL(null, false, null);
        StoryPublishManager storyPublishManager = StoryPublishManager.LJ;
        storyPublishManager.LIZJ();
        ALambdaS860S0100000_29 aLambdaS860S0100000_29 = new ALambdaS860S0100000_29(this, 110);
        this.l = aLambdaS860S0100000_29;
        ((ArrayList) storyPublishManager.LIZJ).add(aLambdaS860S0100000_29);
        IMomentPublishManager iMomentPublishManagerLJJZ = LJJZ();
        if (iMomentPublishManagerLJJZ != null && (observableObservePublishFakeSuccess = ((MomentPublishManager) iMomentPublishManagerLJJZ).observePublishFakeSuccess()) != null && (disposableSubscribe3 = observableObservePublishFakeSuccess.subscribe(new AConsumerS116S0100000_29((Function1) AFLambdaS387S0000000_29.get$arr$(31), 27), new AConsumerS116S0100000_29((Function1) AFLambdaS377S0000000_19.get$arr$(277), 27))) != null) {
            this.q.add(disposableSubscribe3);
        }
        IMomentPublishManager iMomentPublishManagerLJJZ2 = LJJZ();
        if (iMomentPublishManagerLJJZ2 != null && (observableObservePublishSuccess = ((MomentPublishManager) iMomentPublishManagerLJJZ2).observePublishSuccess()) != null && (disposableSubscribe2 = observableObservePublishSuccess.subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 70), 27), new AConsumerS116S0100000_29((Function1) AFLambdaS377S0000000_19.get$arr$(278), 27))) != null) {
            this.q.add(disposableSubscribe2);
        }
        IMomentPublishManager iMomentPublishManagerLJJZ3 = LJJZ();
        if (iMomentPublishManagerLJJZ3 != null && (observableObservePublishFail = ((MomentPublishManager) iMomentPublishManagerLJJZ3).observePublishFail()) != null && (disposableSubscribe = observableObservePublishFail.subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 71), 27), new AConsumerS116S0100000_29((Function1) AFLambdaS377S0000000_19.get$arr$(276), 27))) != null) {
            this.q.add(disposableSubscribe);
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new StoryPublishComponent$showHistorySnackBar$job$1(this, null), 3, null);
    }

    public final void LJLIL(String str, boolean z, IMomentPublishModel iMomentPublishModel) {
        Fragment fragment;
        FragmentManager childFragmentManager;
        Map map;
        try {
            if (C1044620dBJ.LJJJJJ(getFragment())) {
                StoryPublishManager storyPublishManager = StoryPublishManager.LJ;
                String curUserId = AccountProxyService.userService().getCurUserId();
                if (curUserId == null) {
                    curUserId = "";
                }
                if ((storyPublishManager.LIZLLL.containsKey(curUserId) && (map = (Map) ((LinkedHashMap) storyPublishManager.LIZLLL).get(curUserId)) != null && (!map.isEmpty())) || z) {
                    Fragment fragment2 = getFragment();
                    if ((fragment2 == null || (childFragmentManager = fragment2.getFragmentManager()) == null) && ((fragment = getFragment()) == null || (childFragmentManager = fragment.getChildFragmentManager()) == null)) {
                        return;
                    }
                    if (str == null) {
                        str = storyPublishManager.LIZIZ();
                    }
                    if (!TextUtils.isEmpty(str) && !this.r) {
                        Bundle bundle = new Bundle();
                        bundle.putString("publish_id", str);
                        this.r = true;
                        C0XK0 c0xk0 = this.k;
                        if (c0xk0 == null) {
                            c0xk0 = new C0XK0();
                            c0xk0.setArguments(bundle);
                            c0xk0.j = iMomentPublishModel;
                        }
                        this.k = c0xk0;
                        c0xk0.uV(childFragmentManager, iMomentPublishModel);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ag.sto2.det2.com3.sto25", "spubdi", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("StoryFeedDetailComponent", O.C("showPublishDialog failed reason: ", e.getMessage()));
        }
    }
}
