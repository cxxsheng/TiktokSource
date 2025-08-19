package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore;

import X.C0MQ6;
import X.C1842060xvV;
import X.C1842120xvb;
import X.InterfaceC1838040xp1;
import X.InterfaceC555920LkR;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.picker.ChangeType;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ShareFeedMorePickerLauncher$onGetCellTopPlaceParams$2$1", f = "ShareFeedMorePickerLauncher.kt", i = {}, l = {271}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ShareFeedMorePickerLauncher$onGetCellTopPlaceParams$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IMContact $contact;
    public final /* synthetic */ boolean $isSelect;
    public int label;
    public final /* synthetic */ ShareFeedMorePickerLauncher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareFeedMorePickerLauncher$onGetCellTopPlaceParams$2$1(ShareFeedMorePickerLauncher shareFeedMorePickerLauncher, IMContact iMContact, boolean z, Continuation<? super ShareFeedMorePickerLauncher$onGetCellTopPlaceParams$2$1> continuation) {
        super(2, continuation);
        this.this$0 = shareFeedMorePickerLauncher;
        this.$contact = iMContact;
        this.$isSelect = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShareFeedMorePickerLauncher$onGetCellTopPlaceParams$2$1(this.this$0, this.$contact, this.$isSelect, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ShareFeedMorePickerLauncher$onGetCellTopPlaceParams$2$1$1", f = "ShareFeedMorePickerLauncher.kt", i = {}, l = {272}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ShareFeedMorePickerLauncher$onGetCellTopPlaceParams$2$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C1842120xvb>, Object> {
        public final /* synthetic */ IMContact $contact;
        public int label;
        public final /* synthetic */ ShareFeedMorePickerLauncher this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ShareFeedMorePickerLauncher shareFeedMorePickerLauncher, IMContact iMContact, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = shareFeedMorePickerLauncher;
            this.$contact = iMContact;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$contact, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C1842120xvb> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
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
                C1842060xvV c1842060xvVLJJ = this.this$0.LJJ("");
                IMContact iMContact = this.$contact;
                this.label = 1;
                obj = c1842060xvVLJJ.LIZLLL(null, iMContact);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC555920LkR interfaceC555920LkRLIZ;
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
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$contact, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        boolean z = this.$isSelect;
        ShareFeedMorePickerLauncher shareFeedMorePickerLauncher = this.this$0;
        C1842120xvb c1842120xvb = (C1842120xvb) obj;
        c1842120xvb.LJ = z;
        InterfaceC1838040xp1 interfaceC1838040xp1 = shareFeedMorePickerLauncher.b;
        if (interfaceC1838040xp1 != null && (interfaceC555920LkRLIZ = interfaceC1838040xp1.LIZ()) != null) {
            interfaceC555920LkRLIZ.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(new C0MQ6(c1842120xvb, "clickRecent", ChangeType.CHECK_STATE)));
        }
        return Unit.INSTANCE;
    }
}
