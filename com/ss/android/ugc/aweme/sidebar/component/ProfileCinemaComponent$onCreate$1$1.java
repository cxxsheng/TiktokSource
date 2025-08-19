package com.ss.android.ugc.aweme.sidebar.component;

import X.C815870Vsk;
import X.C853780XUn;
import X.InterfaceC535510Ksc;
import X.InterfaceC853900XUz;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sidebar.component.ProfileCinemaComponent$onCreate$1$1", f = "ProfileCinemaComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class ProfileCinemaComponent$onCreate$1$1 extends SuspendLambda implements Function2<C815870Vsk, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC853900XUz $guideBloc;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ProfileCinemaComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileCinemaComponent$onCreate$1$1(InterfaceC853900XUz interfaceC853900XUz, ProfileCinemaComponent profileCinemaComponent, Continuation<? super ProfileCinemaComponent$onCreate$1$1> continuation) {
        super(2, continuation);
        this.$guideBloc = interfaceC853900XUz;
        this.this$0 = profileCinemaComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ProfileCinemaComponent$onCreate$1$1 profileCinemaComponent$onCreate$1$1 = new ProfileCinemaComponent$onCreate$1$1(this.$guideBloc, this.this$0, continuation);
        profileCinemaComponent$onCreate$1$1.L$0 = obj;
        return profileCinemaComponent$onCreate$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C815870Vsk c815870Vsk, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c815870Vsk, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        C853780XUn c853780XUn;
        String strLIZJ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.L$0 != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                c853780XUn = new C853780XUn("point", 0, null, null, null, 62);
                StringBuilder sb = StringBuilderCache.get();
                C815870Vsk c815870VskLIZ = this.$guideBloc.LIZ();
                if (c815870VskLIZ == null || (strLIZJ = c815870VskLIZ.LIZJ()) == null) {
                    strLIZJ = "";
                }
                sb.append(strLIZJ);
                sb.append('_');
                sb.append(AccountProxyService.userService().getCurUserId());
                String strRelease = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
                c853780XUn.LJI = strRelease;
            } else {
                c853780XUn = null;
            }
            InterfaceC535510Ksc interfaceC535510Ksc = this.this$0.q;
            if (interfaceC535510Ksc != null) {
                interfaceC535510Ksc.LIZLLL(c853780XUn, "", true);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
