package com.ss.android.ugc.aweme.im.sdk.single;

import X.C0FS6;
import X.C1849560y7b;
import X.C23641098a;
import X.C378740EmL;
import X.C380880Epn;
import X.C381040Eq3;
import com.GlobalProxyLancet;
import com.coremedia.iso.boxes.FreeSpaceBox;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer;
import com.ss.android.ugc.aweme.im.sdk.model.UserInfo;
import com.ss.android.ugc.aweme.im.service.contact.IMUserColumnsV2;
import com.ss.android.ugc.aweme.im.service.contact.IMUserWriteParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS79S0110000_8;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.single.IMUserLabelManager$fetchUserLabelInner$resultList$1$1", f = "IMUserLabelManager.kt", i = {0}, l = {112}, m = "invokeSuspend", n = {"$this$runBlocking"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class IMUserLabelManager$fetchUserLabelInner$resultList$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<IMUser>>, Object> {
    public final /* synthetic */ String $fromUid;
    public final /* synthetic */ List<String> $secUids;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMUserLabelManager$fetchUserLabelInner$resultList$1$1(List<String> list, String str, Continuation<? super IMUserLabelManager$fetchUserLabelInner$resultList$1$1> continuation) {
        super(2, continuation);
        this.$secUids = list;
        this.$fromUid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        IMUserLabelManager$fetchUserLabelInner$resultList$1$1 iMUserLabelManager$fetchUserLabelInner$resultList$1$1 = new IMUserLabelManager$fetchUserLabelInner$resultList$1$1(this.$secUids, this.$fromUid, continuation);
        iMUserLabelManager$fetchUserLabelInner$resultList$1$1.L$0 = obj;
        return iMUserLabelManager$fetchUserLabelInner$resultList$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<IMUser>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.single.IMUserLabelManager$fetchUserLabelInner$resultList$1$1$1", f = "IMUserLabelManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.single.IMUserLabelManager$fetchUserLabelInner$resultList$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $fromUid;
        public final /* synthetic */ List<String> $secUids;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List<String> list, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$secUids = list;
            this.$fromUid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$secUids, this.$fromUid, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List mutableList;
            List<IMUser> data;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                UserInfo userInfoLIZIZ = CommonNetApiUtil.LIZIZ(this.$secUids);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (userInfoLIZIZ != null && (data = userInfoLIZIZ.getData()) != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(data, 10));
                    for (IMUser iMUser : data) {
                        iMUser.setLastUpdateUserLabelInfoTime(jCurrentTimeMillis);
                        arrayList.add(iMUser);
                    }
                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                } else {
                    mutableList = null;
                }
                IMUserRepository.LJJJJIZL("fetchUserLabelInner", this.$fromUid, null, userInfoLIZIZ.getOwnerSecUid(), mutableList);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            IMContactAdaptDataLayer iMContactAdaptDataLayer = IMContactAdaptDataLayer.LIZ;
            C378740EmL c378740EmLLIZ = C381040Eq3.LIZ(new ALambdaS79S0110000_8((List) this.$secUids, (List<String>) true, true));
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = iMContactAdaptDataLayer.LIZJ(c378740EmLLIZ, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<IMUser> listLIZIZ = C0FS6.LIZIZ((C380880Epn) obj);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
        for (IMUser iMUser : listLIZIZ) {
            iMUser.setLastUpdateUserLabelInfoTime(jCurrentTimeMillis);
            arrayList.add(iMUser);
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        IMUserRepository iMUserRepository = IMUserRepository.LIZ;
        C23641098a c23641098a = new C23641098a(mutableList);
        c23641098a.LIZIZ = new IMUserWriteParam("user_label_last_update_time_change", CollectionsKt__CollectionsJVMKt.listOf(IMUserColumnsV2.USER_LABEL_LAST_UPDATE_TIME), FreeSpaceBox.TYPE);
        c23641098a.LIZJ = "fetchUserLabelInner";
        c23641098a.LIZLLL = this.$fromUid;
        C1849560y7b c1849560y7bLIZ = c23641098a.LIZ();
        iMUserRepository.getClass();
        IMUserRepository.LJJJJI(c1849560y7bLIZ);
        IMContactAdaptDataLayer.LIZ.getClass();
        if (IMContactAdaptDataLayer.LJIIIIZZ()) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(this.$secUids, this.$fromUid, null), 2, null);
        }
        return mutableList;
    }
}
