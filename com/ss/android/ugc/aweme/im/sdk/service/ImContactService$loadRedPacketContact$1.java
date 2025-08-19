package com.ss.android.ugc.aweme.im.sdk.service;

import X.C0FQF;
import X.C1082710eAk;
import X.C559630LqQ;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.ShareConfigRepo;
import com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareIMContactConfigParser;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.service.ImContactService$loadRedPacketContact$1", f = "ImContactService.kt", i = {0, 0}, l = {1223, 1235, 1241}, m = "invokeSuspend", n = {"parser", "list"}, s = {"L$0", "L$1"})
/* loaded from: classes54.dex */
public final class ImContactService$loadRedPacketContact$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IImContactService.ILoadCallback $callback;
    public final /* synthetic */ C0FQF $monitor;
    public final /* synthetic */ RelationFilterParams $parameters;
    public final /* synthetic */ C1082710eAk $params;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImContactService$loadRedPacketContact$1(RelationFilterParams relationFilterParams, C1082710eAk c1082710eAk, C0FQF c0fqf, IImContactService.ILoadCallback iLoadCallback, Continuation<? super ImContactService$loadRedPacketContact$1> continuation) {
        super(2, continuation);
        this.$parameters = relationFilterParams;
        this.$params = c1082710eAk;
        this.$monitor = c0fqf;
        this.$callback = iLoadCallback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImContactService$loadRedPacketContact$1(this.$parameters, this.$params, this.$monitor, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.service.ImContactService$loadRedPacketContact$1$2", f = "ImContactService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.service.ImContactService$loadRedPacketContact$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ IImContactService.ILoadCallback $callback;
        public final /* synthetic */ Ref.ObjectRef<List<IMContact>> $list;
        public final /* synthetic */ C0FQF $monitor;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(C0FQF c0fqf, Ref.ObjectRef<List<IMContact>> objectRef, IImContactService.ILoadCallback iLoadCallback, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$monitor = c0fqf;
            this.$list = objectRef;
            this.$callback = iLoadCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$monitor, this.$list, this.$callback, continuation);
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
                this.$monitor.LIZIZ(this.$list.element.size());
                this.$callback.onLoadSuccess(this.$list.element);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.service.ImContactService$loadRedPacketContact$1$3", f = "ImContactService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.service.ImContactService$loadRedPacketContact$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ IImContactService.ILoadCallback $callback;
        public final /* synthetic */ Exception $e;
        public final /* synthetic */ C0FQF $monitor;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(C0FQF c0fqf, IImContactService.ILoadCallback iLoadCallback, Exception exc, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$monitor = c0fqf;
            this.$callback = iLoadCallback;
            this.$e = exc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$monitor, this.$callback, this.$e, continuation);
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
                this.$monitor.LIZIZ(0);
                this.$callback.onLoadError(this.$e);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v40, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v53, types: [T, java.util.ArrayList] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ShareIMContactConfigParser shareIMContactConfigParser;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.se.ImContactService$loadRedPacketContact$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$monitor, this.$callback, e, null);
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 3;
            if (BuildersKt.withContext(main, anonymousClass3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2 || i == 3) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) this.L$2;
            objectRef2 = (Ref.ObjectRef) this.L$1;
            shareIMContactConfigParser = (ShareIMContactConfigParser) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            shareIMContactConfigParser = new ShareIMContactConfigParser(ShareConfigRepo.LJFF(this.$parameters, this.$params.LIZ));
            objectRef = new Ref.ObjectRef();
            int i2 = this.$params.LIZ;
            this.L$0 = shareIMContactConfigParser;
            this.L$1 = objectRef;
            this.L$2 = objectRef;
            this.label = 1;
            obj = shareIMContactConfigParser.LIZIZ(i2, this);
            if (obj != coroutine_suspended) {
                objectRef2 = objectRef;
            } else {
                return coroutine_suspended;
            }
        }
        objectRef.element = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt__IterablesKt.flatten((Iterable) obj));
        shareIMContactConfigParser.LIZ(this.$monitor);
        if (((List) objectRef2.element).size() == 1 && (((List) objectRef2.element).get(0) instanceof IMUser)) {
            Object obj2 = ((List) objectRef2.element).get(0);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
            if (TextUtils.equals(((IMUser) obj2).getUid(), PlatformAbility.LIZIZ.getAccount().getCurUserId())) {
                IMLog.i("load loadRedPacketContact: only hava self, remove, share list is null");
                objectRef2.element = new ArrayList();
            }
        }
        int size = ((List) objectRef2.element).size();
        int i3 = this.$params.LIZ;
        if (size > i3) {
            objectRef2.element = ((List) objectRef2.element).subList(0, i3);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("load loadRedPacketContact: final load count=");
        sb.append(((List) objectRef2.element).size());
        sb.append(", source=");
        sb.append(this.$params.LIZLLL);
        sb.append(", result=");
        Iterable iterable = (Iterable) objectRef2.element;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((IMContact) it.next()).getDisplayName());
        }
        sb.append(arrayList);
        IMLog.i(sb.toString());
        C0FQF c0fqf = this.$monitor;
        c0fqf.getClass();
        c0fqf.LIZLLL = System.currentTimeMillis();
        MainCoroutineDispatcher main2 = Dispatchers.getMain();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$monitor, objectRef2, this.$callback, null);
        this.L$0 = null;
        this.L$1 = null;
        this.L$2 = null;
        this.label = 2;
        if (BuildersKt.withContext(main2, anonymousClass2, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
