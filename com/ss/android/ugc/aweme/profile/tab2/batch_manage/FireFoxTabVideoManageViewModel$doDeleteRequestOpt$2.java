package com.ss.android.ugc.aweme.profile.tab2.batch_manage;

import X.AbstractC1328450kZ6;
import X.C084B;
import X.C09H3;
import X.C0LRZ;
import X.C21629419e5;
import X.C414301cY;
import X.C546830LPy;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.experiment.ProfileCoverDiggTintExp;
import com.ss.android.ugc.aweme.profile.tab2.fav_tab.FavAwemeRepo;
import com.ss.android.ugc.aweme.profile.tab3.FireFoxFavoriteTabForAwemes;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab2.batch_manage.FireFoxTabVideoManageViewModel$doDeleteRequestOpt$2", f = "FireFoxTabVideoManageViewModel.kt", i = {}, l = {227, 229}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class FireFoxTabVideoManageViewModel$doDeleteRequestOpt$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<Aweme> $data;
    public final /* synthetic */ FireFoxFavoriteTabForAwemes $dataRepo;
    public int label;
    public final /* synthetic */ C546830LPy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FireFoxTabVideoManageViewModel$doDeleteRequestOpt$2(C546830LPy c546830LPy, List<? extends Aweme> list, FireFoxFavoriteTabForAwemes fireFoxFavoriteTabForAwemes, Continuation<? super FireFoxTabVideoManageViewModel$doDeleteRequestOpt$2> continuation) {
        super(2, continuation);
        this.this$0 = c546830LPy;
        this.$data = list;
        this.$dataRepo = fireFoxFavoriteTabForAwemes;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FireFoxTabVideoManageViewModel$doDeleteRequestOpt$2(this.this$0, this.$data, this.$dataRepo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab2.batch_manage.FireFoxTabVideoManageViewModel$doDeleteRequestOpt$2$1", f = "FireFoxTabVideoManageViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.profile.tab2.batch_manage.FireFoxTabVideoManageViewModel$doDeleteRequestOpt$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ List<Aweme> $data;
        public final /* synthetic */ FireFoxFavoriteTabForAwemes $dataRepo;
        public final /* synthetic */ C084B $response;
        public int label;
        public final /* synthetic */ C546830LPy this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(List<? extends Aweme> list, C084B c084b, FireFoxFavoriteTabForAwemes fireFoxFavoriteTabForAwemes, C546830LPy c546830LPy, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$data = list;
            this.$response = c084b;
            this.$dataRepo = fireFoxFavoriteTabForAwemes;
            this.this$0 = c546830LPy;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$data, this.$response, this.$dataRepo, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Collection collection;
            List mutableList;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Set set = CollectionsKt___CollectionsKt.toSet(C414301cY.LIZ(this.$data));
                ArrayList arrayList = null;
                if (this.$response.LIZ() == 0) {
                    AbstractC1328450kZ6 adapter = this.$dataRepo.getAdapter();
                    if (adapter != null && (collection = adapter.mItems) != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList(collection)) != null) {
                        arrayList = new ArrayList();
                        for (Object obj2 : mutableList) {
                            if (!CollectionsKt___CollectionsKt.contains(set, ((Aweme) obj2).getAid())) {
                                arrayList.add(obj2);
                            }
                        }
                    }
                    AbstractC1328450kZ6 adapter2 = this.$dataRepo.getAdapter();
                    if (adapter2 != null) {
                        adapter2.setData(arrayList);
                    }
                    this.this$0.a.setValue(new C0LRZ(LoadStatus.LOADING_DELETE_SUCCESS, arrayList, "", this.$data));
                    C546830LPy c546830LPy = this.this$0;
                    List<Aweme> list = this.$data;
                    c546830LPy.getClass();
                    if (ProfileCoverDiggTintExp.LIZ()) {
                        for (Aweme aweme : list) {
                            if (StringExtKt.isNotNullOrEmpty(aweme.getAid())) {
                                EventBusWrapper.post(new C21629419e5(13, aweme.getAid()));
                            }
                        }
                    }
                } else {
                    this.this$0.a.setValue(new C0LRZ(LoadStatus.LOADING_DELETE_FAILED, null, this.$response.LIZIZ(), this.$data));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCancelFavorite = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(objCancelFavorite);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objCancelFavorite);
        } else {
            ResultKt.throwOnFailure(objCancelFavorite);
            C546830LPy c546830LPy = this.this$0;
            List<Aweme> list = this.$data;
            this.label = 1;
            c546830LPy.getClass();
            String strLIZIZ = C414301cY.LIZIZ(C414301cY.LIZ(list));
            JsonObject jsonObject = new JsonObject();
            for (Aweme aweme : list) {
                jsonObject.addProperty(aweme.getAid(), Boxing.boxInt(aweme.isAwemeFromXiGua() ? 1 : 0));
            }
            FavAwemeRepo favAwemeRepo = (FavAwemeRepo) C09H3.LIZ(FavAwemeRepo.class);
            String string = jsonObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            objCancelFavorite = favAwemeRepo.cancelFavorite(strLIZIZ, string, this);
            if (objCancelFavorite == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$data, (C084B) objCancelFavorite, this.$dataRepo, this.this$0, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
