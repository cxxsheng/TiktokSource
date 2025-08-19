package com.ss.android.ugc.aweme.closefriends.colorring;

import X.C03WC;
import X.C1405120mYl;
import X.C1760210vnU;
import X.C1788900wXl;
import X.C1788930wXo;
import X.C21629419e5;
import X.C21629519e6;
import X.C381700Er7;
import X.C967300bAb;
import X.InterfaceC1788980wXt;
import Y.AComparatorS78S0000000_25;
import Y.AConsumerS122S0100000_35;
import Y.AContinuationS680S0100000_35;
import Y.AFunctionS467S0100000_35;
import bolts.Task;
import com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.closefriends.colorring.UcColorRingDataProvider;
import com.ss.android.ugc.aweme.closefriends.runtime.publish.MomentPublishManager;
import com.ss.android.ugc.aweme.experiment.HComponentSwitchPageOpt;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishManager;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.services.social.closefriends.IPublishStateChangeEvent;
import com.ss.android.ugc.aweme.usercenter.model.ColorRingModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes30.dex */
public final class MomentColorRingStatusManager extends BaseColorRingStatusManager {
    public static final MomentColorRingStatusManager LJII = new MomentColorRingStatusManager();
    public int LJ;
    public final Lazy LJFF;
    public CompositeDisposable LJI;

    public static IMomentPublishManager LJIIJJI() {
        ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService;
        INowCameraComponentService nowComponentService;
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService == null || (iCloseFriendsExternalServiceCloseFriendsExternalService = iExternalService.closeFriendsExternalService()) == null || (nowComponentService = iCloseFriendsExternalServiceCloseFriendsExternalService.getNowComponentService()) == null) {
            return null;
        }
        nowComponentService.LIZ();
        return MomentPublishManager.LIZ;
    }

    public MomentColorRingStatusManager() {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 252));
        this.LJFF = lazy;
        this.LJI = new CompositeDisposable();
        AccountProxyService.userService().addUserChangeListener((C1788900wXl) lazy.getValue());
        if (AccountProxyService.userService().isLogin()) {
            LJIIL();
            LJIILIIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.colorring.BaseColorRingStatusManager
    public final void LJ() {
        Iterator it = ((CopyOnWriteArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            InterfaceC1788980wXt interfaceC1788980wXt = (InterfaceC1788980wXt) it.next();
            if (((Boolean) HComponentSwitchPageOpt.LIZ.getValue()).booleanValue()) {
                ThreadExtensionKt.postOnUiThread(new ALambdaS866S0100000_35(interfaceC1788980wXt, 251));
            } else {
                interfaceC1788980wXt.onChanged();
            }
        }
    }

    public final void LJIIL() {
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0Er9
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<List<ColorRingModel>> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                try {
                    List<ColorRingModel> listLIZJ = UcColorRingDataProvider.LIZJ();
                    if (listLIZJ == null) {
                        emitter.onError(new Throwable("queryAllSync return null"));
                    } else {
                        emitter.onNext(listLIZJ);
                        emitter.onComplete();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.col58.UcColorRingDataProvider$queryAllAsync$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                    emitter.onError(e);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        observableCreate.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(this, 128), 15), new AConsumerS122S0100000_35(AFLambdaS365S0000000_12.get$arr$(173), 15));
    }

    public final void LJIILIIL() {
        this.LJI.dispose();
        this.LJI = new CompositeDisposable();
        this.LJ = 0;
        LJIILJJIL();
        if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LIZIZ()) {
            EventBusWrapper.register(this);
        }
        C381700Er7.LIZIZ.LJIILJJIL().map(new AFunctionS467S0100000_35(AFLambdaS360S0000000_8.get$arr$(172), 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(this, 129), 15), new AConsumerS122S0100000_35(AFLambdaS365S0000000_12.get$arr$(174), 15));
    }

    public final void LJIILJJIL() {
        Observable<IPublishStateChangeEvent> observableObservePublishFail;
        Disposable disposableSubscribe;
        Observable<IPublishStateChangeEvent> observableObservePublishSuccess;
        Disposable disposableSubscribe2;
        IMomentPublishManager iMomentPublishManagerLJIIJJI;
        Observable<IMomentPublishModel> observableObservePublishFakeSuccess;
        Disposable disposableSubscribe3;
        if (LJIIJJI() == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("retry observe: ");
            sb.append(this.LJ);
            ALog.i("MomentColorRingStatusManager", StringBuilderCache.release(sb));
            if (this.LJ > 5) {
                ALog.e("MomentColorRingStatusManager", "retry observe failed");
                EnsureManager.ensureNotReachHere(new Exception("observe PublishManager failed, reach max retry times"));
                return;
            } else {
                Task.delay(60000L).continueWith(new AContinuationS680S0100000_35(this, 2));
                return;
            }
        }
        if (!FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL() && (iMomentPublishManagerLJIIJJI = LJIIJJI()) != null && (observableObservePublishFakeSuccess = ((MomentPublishManager) iMomentPublishManagerLJIIJJI).observePublishFakeSuccess()) != null && (disposableSubscribe3 = observableObservePublishFakeSuccess.subscribe(new AConsumerS122S0100000_35(new ALambdaS913S0100000_29(this, BuildConfig.VERSION_CODE), 15), new AConsumerS122S0100000_35(AFLambdaS365S0000000_12.get$arr$(176), 15))) != null) {
            C03WC.LIZ(disposableSubscribe3, this.LJI);
        }
        IMomentPublishManager iMomentPublishManagerLJIIJJI2 = LJIIJJI();
        if (iMomentPublishManagerLJIIJJI2 != null && (observableObservePublishSuccess = ((MomentPublishManager) iMomentPublishManagerLJIIJJI2).observePublishSuccess()) != null && (disposableSubscribe2 = observableObservePublishSuccess.subscribe(new AConsumerS122S0100000_35(new ALambdaS913S0100000_29(this, 122), 15), new AConsumerS122S0100000_35(AFLambdaS365S0000000_12.get$arr$(177), 15))) != null) {
            C03WC.LIZ(disposableSubscribe2, this.LJI);
        } else {
            EnsureManager.ensureNotReachHere(new Exception("observe observePublishSuccess failed"));
        }
        IMomentPublishManager iMomentPublishManagerLJIIJJI3 = LJIIJJI();
        if (iMomentPublishManagerLJIIJJI3 != null && (observableObservePublishFail = ((MomentPublishManager) iMomentPublishManagerLJIIJJI3).observePublishFail()) != null && (disposableSubscribe = observableObservePublishFail.subscribe(new AConsumerS122S0100000_35(new ALambdaS913S0100000_29(this, 120), 15), new AConsumerS122S0100000_35(AFLambdaS365S0000000_12.get$arr$(175), 15))) != null) {
            C03WC.LIZ(disposableSubscribe, this.LJI);
        } else {
            EnsureManager.ensureNotReachHere(new Exception("observe observePublishFail failed"));
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.colorring.BaseColorRingStatusManager
    public final void LJIIIZ(final List<C967300bAb> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Runnable runnable = new Runnable() { // from class: com.ss.android.ugc.aweme.closefriends.colorring.MomentColorRingStatusManager$updateOthersPost$runnable$1
            public CallbackRunnable _d_p;

            /* JADX WARN: Code restructure failed: missing block: B:92:0x01fb, code lost:
            
                r9.add(0, new X.C1760210vnU(r0.LIZJ, -1, true, 0, null, 248));
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 806
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.colorring.MomentColorRingStatusManager$updateOthersPost$runnable$1.run():void");
            }
        };
        if (((Boolean) HComponentSwitchPageOpt.LIZ.getValue()).booleanValue()) {
            LegoExecutor.INSTANCE.workExecutor(false).execute(runnable);
        } else {
            runnable.run();
        }
    }

    @Subscribe
    public final void onVideoPublishEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 15) {
            IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
            Object obj = event.LIZIZ;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
            Aweme awemeLLIIIZ = iAwemeServiceLJIJI.LLIIIZ((Aweme) obj);
            if (awemeLLIIIZ != null && C21629519e6.LJJJZ(awemeLLIIIZ) && FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LIZIZ()) {
                LJIIJ(awemeLLIIIZ);
            }
        }
    }

    public final void LJIIJ(Aweme aweme) {
        int i;
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (privacyPermissionService.LIZ(aweme)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("publish success, but is private, aid = ");
            sb.append(aweme.getAid());
            ALog.i("MomentColorRingStatusManager", StringBuilderCache.release(sb));
            return;
        }
        String aid = aweme.getAid();
        if (aid != null) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            C1788930wXo c1788930wXo = this.LIZ.get(curUserId);
            if (C1405120mYl.LIZIZ.LIZ(aweme)) {
                i = 2;
            } else if (privacyPermissionService.LJJIJIL(aweme)) {
                i = 1;
            } else {
                i = 0;
            }
            if (c1788930wXo != null) {
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) c1788930wXo.LIZIZ);
                mutableList.add(new C1760210vnU(aid, aweme.getCreateTime(), false, i, null, ReportExperiment.MASK_REPORT));
                List<C1760210vnU> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(mutableList, new AComparatorS78S0000000_25(39));
                Intrinsics.checkNotNullParameter(listSortedWith, "<set-?>");
                c1788930wXo.LIZIZ = listSortedWith;
                c1788930wXo.LIZJ = 2;
            } else {
                List<C1760210vnU> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C1760210vnU(aid, aweme.getCreateTime(), false, i, null, ReportExperiment.MASK_REPORT));
                ConcurrentHashMap<String, C1788930wXo> concurrentHashMap = this.LIZ;
                Intrinsics.checkNotNull(curUserId);
                concurrentHashMap.put(curUserId, new C1788930wXo(curUserId, listListOf, LIZ(listListOf, true)));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("trigger invokeListeners as realPublishSuccess return hashCode = ");
            sb2.append(hashCode());
            ALog.i("MomentColorRingStatusManager", StringBuilderCache.release(sb2));
            LJ();
        }
    }
}
