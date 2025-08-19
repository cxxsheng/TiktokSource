package com.ss.android.ugc.aweme.feed.presenter;

import X.C0XH9;
import X.C1023370cd2;
import X.C243800q9;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.bean.TolerateScene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel;
import com.ss.android.ugc.aweme.feed.preload.refactor.FTTolerateManager;
import com.ss.android.ugc.aweme.feed.ui.FamiliarFullFeedFragmentPanel;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter$addTolerateData$1", f = "FullFeedFamiliarFetchPresenter.kt", i = {}, l = {388}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class FullFeedFamiliarFetchPresenter$addTolerateData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Exception $e;
    public final /* synthetic */ FamiliarFeedModel $model;
    public int label;
    public final /* synthetic */ FullFeedFamiliarFetchPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullFeedFamiliarFetchPresenter$addTolerateData$1(Exception exc, FamiliarFeedModel familiarFeedModel, FullFeedFamiliarFetchPresenter fullFeedFamiliarFetchPresenter, Continuation<? super FullFeedFamiliarFetchPresenter$addTolerateData$1> continuation) {
        super(2, continuation);
        this.$e = exc;
        this.$model = familiarFeedModel;
        this.this$0 = fullFeedFamiliarFetchPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FullFeedFamiliarFetchPresenter$addTolerateData$1(this.$e, this.$model, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            boolean z = this.$e instanceof NetworkNotAvailabeException;
            if (z) {
                str = "no_network";
            } else {
                str = "http_error_code";
            }
            List<FamiliarFeed> items = null;
            FamiliarFeedList familiarFeedListLIZIZ = FTTolerateManager.LIZIZ(str, null, false);
            if (familiarFeedListLIZIZ != null) {
                items = familiarFeedListLIZIZ.getItems();
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$model, items, familiarFeedListLIZIZ, this.this$0, this.$e, z, null);
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter$addTolerateData$1$1", f = "FullFeedFamiliarFetchPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter$addTolerateData$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Exception $e;
        public final /* synthetic */ FamiliarFeedModel $model;
        public final /* synthetic */ boolean $networkNotAvailable;
        public final /* synthetic */ FamiliarFeedList $tolerateData;
        public final /* synthetic */ List<FamiliarFeed> $tolerateItems;
        public int label;
        public final /* synthetic */ FullFeedFamiliarFetchPresenter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FamiliarFeedModel familiarFeedModel, List<FamiliarFeed> list, FamiliarFeedList familiarFeedList, FullFeedFamiliarFetchPresenter fullFeedFamiliarFetchPresenter, Exception exc, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$model = familiarFeedModel;
            this.$tolerateItems = list;
            this.$tolerateData = familiarFeedList;
            this.this$0 = fullFeedFamiliarFetchPresenter;
            this.$e = exc;
            this.$networkNotAvailable = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$model, this.$tolerateItems, this.$tolerateData, this.this$0, this.$e, this.$networkNotAvailable, continuation);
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
                FTTolerateManager.LIZ(this.$model, this.$tolerateItems, new ALambdaS907S0100000_23(this.this$0, 389));
                C1023370cd2 c1023370cd2 = new C1023370cd2(null, false, true, TolerateScene.USE_CACHE.getValue());
                FamiliarFeedList data = this.$model.getData();
                if (data != null) {
                    data.LJLIL(c1023370cd2);
                }
                FamiliarFeedList familiarFeedList = this.$tolerateData;
                if (familiarFeedList != null) {
                    familiarFeedList.LJLIL(c1023370cd2);
                }
                List<FamiliarFeed> list = this.$tolerateItems;
                if (list != null && !list.isEmpty()) {
                    Iterator<T> it = this.$tolerateItems.iterator();
                    while (it.hasNext()) {
                        AwemeService.LJIJI().LLIIIZ(((BaseFlowFeed) it.next()).getAweme());
                    }
                    this.$model.LJJIZ(this.$tolerateData, this.$tolerateItems);
                }
                FullFeedFamiliarFetchPresenter fullFeedFamiliarFetchPresenter = this.this$0;
                FamiliarFeedModel familiarFeedModel = this.$model;
                Exception exc = this.$e;
                boolean z = this.$networkNotAvailable;
                fullFeedFamiliarFetchPresenter.getClass();
                List<Aweme> listLJLLJ = familiarFeedModel.LJLLJ();
                if (listLJLLJ != null && !((ArrayList) listLJLLJ).isEmpty()) {
                    C0XH9 c0xh9 = (C0XH9) fullFeedFamiliarFetchPresenter.mView;
                    if (c0xh9 != null) {
                        c0xh9.onRefreshResult(listLJLLJ, false);
                    }
                    if (z) {
                        FamiliarFullFeedFragmentPanel familiarFullFeedFragmentPanelLJJJLIIL = fullFeedFamiliarFetchPresenter.LJJJLIIL();
                        if (familiarFullFeedFragmentPanelLJJJLIIL != null) {
                            DmtToast.makeNeutralToast(familiarFullFeedFragmentPanelLJJJLIIL.getContext(), R.string.__res_0x7f116154).show();
                        }
                    } else {
                        FamiliarFullFeedFragmentPanel familiarFullFeedFragmentPanelLJJJLIIL2 = fullFeedFamiliarFetchPresenter.LJJJLIIL();
                        if (familiarFullFeedFragmentPanelLJJJLIIL2 != null) {
                            familiarFullFeedFragmentPanelLJJJLIIL2.zJ(C243800q9.LIZ);
                        }
                    }
                } else if (z) {
                    C0XH9 c0xh92 = (C0XH9) fullFeedFamiliarFetchPresenter.mView;
                    if (c0xh92 != null) {
                        c0xh92.showLoadError(exc);
                    }
                } else {
                    C0XH9 c0xh93 = (C0XH9) fullFeedFamiliarFetchPresenter.mView;
                    if (c0xh93 != null) {
                        c0xh93.showLoadEmpty();
                    }
                    FamiliarFullFeedFragmentPanel familiarFullFeedFragmentPanelLJJJLIIL3 = fullFeedFamiliarFetchPresenter.LJJJLIIL();
                    if (familiarFullFeedFragmentPanelLJJJLIIL3 != null) {
                        familiarFullFeedFragmentPanelLJJJLIIL3.zJ(C243800q9.LIZ);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
