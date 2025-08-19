package com.ss.android.ugc.aweme.im.sdk.core;

import X.C1748690vUu;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApi;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.model.UserInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$fetchUserListSync$1", f = "IMUserRepository.kt", i = {}, l = {1062}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class IMUserRepository$fetchUserListSync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<String> $ownerSecUid;
    public final /* synthetic */ ArrayList<IMUser> $result;
    public final /* synthetic */ List<String> $secUidList;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMUserRepository$fetchUserListSync$1(List<String> list, Ref.ObjectRef<String> objectRef, ArrayList<IMUser> arrayList, Continuation<? super IMUserRepository$fetchUserListSync$1> continuation) {
        super(2, continuation);
        this.$secUidList = list;
        this.$ownerSecUid = objectRef;
        this.$result = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        IMUserRepository$fetchUserListSync$1 iMUserRepository$fetchUserListSync$1 = new IMUserRepository$fetchUserListSync$1(this.$secUidList, this.$ownerSecUid, this.$result, continuation);
        iMUserRepository$fetchUserListSync$1.L$0 = obj;
        return iMUserRepository$fetchUserListSync$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$fetchUserListSync$1$1", f = "IMUserRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$fetchUserListSync$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super UserInfo>, Object> {
        public final /* synthetic */ Ref.IntRef $index;
        public final /* synthetic */ Ref.ObjectRef<String> $ownerSecUid;
        public final /* synthetic */ List<String> $toQuerySecUidList;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List<String> list, Ref.IntRef intRef, Ref.ObjectRef<String> objectRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$toQuerySecUidList = list;
            this.$index = intRef;
            this.$ownerSecUid = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$toQuerySecUidList, this.$index, this.$ownerSecUid, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super UserInfo> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            UserInfo result;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                List<String> list = this.$toQuerySecUidList;
                CommonNetApi commonNetApi = CommonNetApiUtil.LIZ;
                StringBuilder sb = new StringBuilder("[");
                for (int i = 0; i < list.size(); i++) {
                    sb.append("\"");
                    sb.append(list.get(i));
                    sb.append("\"");
                    if (i != list.size() - 1) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
                sb.append("]");
                T ownerSecUid = 0;
                try {
                    Task<UserInfo> taskQueryIMUserList = CommonNetApiUtil.LIZ.queryIMUserList(sb.toString());
                    taskQueryIMUserList.waitForCompletion();
                    result = taskQueryIMUserList.getResult();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.com46", "fetuslisy", "java/lang/Exception", ProfileManager.VERSION);
                    IMLog.LIZJ("fetchUserInfoSync exception: " + e);
                    result = null;
                }
                IMModuleTag iMModuleTag = IMUserRepository.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("deferred finished, index=");
                sb2.append(this.$index.element);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                Ref.ObjectRef<String> objectRef = this.$ownerSecUid;
                if (result != null) {
                    ownerSecUid = result.getOwnerSecUid();
                }
                objectRef.element = ownerSecUid;
                return result;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objAwaitAll = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objAwaitAll);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objAwaitAll);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ArrayList arrayList = new ArrayList((int) Math.ceil(this.$secUidList.size() / 50));
            Ref.IntRef intRef = new Ref.IntRef();
            while (intRef.element < this.$secUidList.size()) {
                int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(50, this.$secUidList.size() - intRef.element);
                ArrayList arrayList2 = new ArrayList(iCoerceAtMost);
                List<String> list = this.$secUidList;
                int i2 = intRef.element;
                arrayList2.addAll(list.subList(i2, i2 + iCoerceAtMost));
                IMUserRepository.LIZ.getClass();
                List listLIZJ = IMUserRepository.LIZJ(arrayList2);
                if (!((ArrayList) listLIZJ).isEmpty()) {
                    arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, IMUserRepository.LJJIIJ(false), null, new AnonymousClass1(listLIZJ, intRef, this.$ownerSecUid, null), 2, null));
                    IMModuleTag iMModuleTag = IMUserRepository.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("deferred added, index=");
                    sb.append(intRef.element);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    intRef.element += iCoerceAtMost;
                }
            }
            this.label = 1;
            objAwaitAll = AwaitKt.awaitAll(arrayList, this);
            if (objAwaitAll == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List<UserInfo> list2 = (List) objAwaitAll;
        if (C1748690vUu.LIZIZ(list2)) {
            ArrayList<IMUser> arrayList3 = this.$result;
            for (UserInfo userInfo : list2) {
                if (userInfo != null) {
                    List<IMUser> data = userInfo.getData();
                    Intrinsics.checkNotNullParameter(arrayList3, "<this>");
                    if (!CollectionUtils.isEmpty(data)) {
                        Intrinsics.checkNotNull(data);
                        arrayList3.addAll(data);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
