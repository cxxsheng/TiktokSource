package com.ss.android.ugc.aweme.profile.tab.mention.privacy;

import X.C374900Eg9;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.utils.BaseViewModel;
import com.ss.android.ugc.aweme.utils.base.NormalRequestAction;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes54.dex */
public final class MentionDetailFeedViewModel extends BaseViewModel implements NormalRequestAction<C374900Eg9> {
    public final Lazy e;
    public final StateFlow<Integer> f;
    public final Lazy g;

    @Override // com.ss.android.ugc.aweme.utils.base.NormalRequestAction
    public final Unit Hr() {
        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "网络异常，请重试");
        return Unit.INSTANCE;
    }

    public MentionDetailFeedViewModel() {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(312));
        this.e = lazy;
        this.f = FlowKt.asStateFlow((MutableStateFlow) lazy.getValue());
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(313));
    }

    @Override // com.ss.android.ugc.aweme.utils.base.NormalRequestAction
    public final Object pv(Object obj, Continuation<? super Unit> continuation) {
        return NormalRequestAction.DefaultImpls.LIZ(this, obj, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0075  */
    @Override // com.ss.android.ugc.aweme.utils.base.NormalRequestAction
    /* renamed from: cl1, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Qr0(X.C374900Eg9 r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.profile.tab.mention.privacy.MentionDetailFeedViewModel$doNormalRequest$1
            if (r0 == 0) goto L75
            r6 = r9
            com.ss.android.ugc.aweme.profile.tab.mention.privacy.MentionDetailFeedViewModel$doNormalRequest$1 r6 = (com.ss.android.ugc.aweme.profile.tab.mention.privacy.MentionDetailFeedViewModel$doNormalRequest$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L75
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 1
            if (r0 == 0) goto L55
            if (r0 != r4) goto L7b
            java.lang.Object r8 = r6.L$1
            X.0Eg9 r8 = (X.C374900Eg9) r8
            java.lang.Object r2 = r6.L$0
            com.ss.android.ugc.aweme.profile.tab.mention.privacy.MentionDetailFeedViewModel r2 = (com.ss.android.ugc.aweme.profile.tab.mention.privacy.MentionDetailFeedViewModel) r2
            kotlin.ResultKt.throwOnFailure(r1)
        L2a:
            X.0Eb8 r1 = (X.C371790Eb8) r1
            boolean r0 = r1.LJ()
            if (r0 == 0) goto L41
            int r0 = r8.LIZIZ
            if (r0 != r4) goto L41
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r1 = r0.getApplicationContext()
            java.lang.String r0 = "作品已移除"
            com.bytedance.dux.toast.DuxToast.showText(r1, r0)
        L41:
            kotlin.Lazy r0 = r2.e
            java.lang.Object r1 = r0.getValue()
            kotlinx.coroutines.flow.MutableStateFlow r1 = (kotlinx.coroutines.flow.MutableStateFlow) r1
            int r0 = r8.LIZIZ
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            r1.setValue(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L55:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.Lazy r0 = r7.g
            java.lang.Object r3 = r0.getValue()
            com.ss.android.ugc.aweme.profile.tab.mention.privacy.IMentionItemPrivacyService r3 = (com.ss.android.ugc.aweme.profile.tab.mention.privacy.IMentionItemPrivacyService) r3
            java.lang.String r2 = r8.LIZ
            int r1 = r8.LIZIZ
            java.lang.String r0 = r8.LIZJ
            r6.L$0 = r7
            r6.L$1 = r8
            r6.label = r4
            java.lang.Object r1 = r3.changePrivacy(r2, r1, r0, r6)
            if (r1 != r5) goto L73
            return r5
        L73:
            r2 = r7
            goto L2a
        L75:
            com.ss.android.ugc.aweme.profile.tab.mention.privacy.MentionDetailFeedViewModel$doNormalRequest$1 r6 = new com.ss.android.ugc.aweme.profile.tab.mention.privacy.MentionDetailFeedViewModel$doNormalRequest$1
            r6.<init>(r7, r9)
            goto L12
        L7b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab.mention.privacy.MentionDetailFeedViewModel.Qr0(X.0Eg9, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
