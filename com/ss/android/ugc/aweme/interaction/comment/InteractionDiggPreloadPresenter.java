package com.ss.android.ugc.aweme.interaction.comment;

import X.C818380Vwn;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.interaction.comment.InteractionDiggPreloadPresenter;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.FriendInteractionInfoStruct;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes54.dex */
public final class InteractionDiggPreloadPresenter extends C818380Vwn {

    /* renamed from: m, reason: collision with root package name */
    public static final ConcurrentHashMap<String, List<User>> f10942m = new ConcurrentHashMap<>();

    static {
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.0Er2
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "InteractionDiggPreloadPresenter";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (i != 3 && i != 5) {
                    return;
                }
                InteractionDiggPreloadPresenter.f10942m.clear();
            }
        });
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.interaction.comment.InteractionDiggPreloadPresenter$bind$1", f = "InteractionDiggPreloadPresenter.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.interaction.comment.InteractionDiggPreloadPresenter$bind$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $aid;
        public final /* synthetic */ List<String> $diggPreloadUidList;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, List<String> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$aid = str;
            this.$diggPreloadUidList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InteractionDiggPreloadPresenter.this.new AnonymousClass1(this.$aid, this.$diggPreloadUidList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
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
                InteractionDiggPreloadPresenter interactionDiggPreloadPresenter = InteractionDiggPreloadPresenter.this;
                String str = this.$aid;
                List<String> list = this.$diggPreloadUidList;
                this.label = 1;
                if (interactionDiggPreloadPresenter.V(str, list, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) {
        Aweme aweme;
        String aid;
        FriendInteractionInfoStruct friendInteractionInfoStruct;
        List<String> list;
        if (videoItemParams == null || (aweme = videoItemParams.getAweme()) == null || (aid = aweme.getAid()) == null || f10942m.containsKey(aid) || (friendInteractionInfoStruct = aweme.interactiveInfo) == null || (list = friendInteractionInfoStruct.diggPreloadUidList) == null || list.isEmpty()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass1(aid, list, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0073  */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object V(java.lang.String r11, java.util.List<java.lang.String> r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.comment.InteractionDiggPreloadPresenter.V(java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
