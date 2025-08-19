package com.ss.android.ugc.aweme.homepage.tab.bottom;

import X.C2331708y8;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.tab.bottom.BottomTabAntiBurnCheck$tryReportTabColorInfo$1", f = "BottomTabAntiBurnCheck.kt", i = {}, l = {98, 99}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class BottomTabAntiBurnCheck$tryReportTabColorInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C2331708y8 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomTabAntiBurnCheck$tryReportTabColorInfo$1(C2331708y8 c2331708y8, Continuation<? super BottomTabAntiBurnCheck$tryReportTabColorInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = c2331708y8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BottomTabAntiBurnCheck$tryReportTabColorInfo$1(this.this$0, continuation);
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
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(ImSdkSlowDbOpCostLimitSettings.DEFAULT, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.tab.bottom.BottomTabAntiBurnCheck$tryReportTabColorInfo$1$1", f = "BottomTabAntiBurnCheck.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.homepage.tab.bottom.BottomTabAntiBurnCheck$tryReportTabColorInfo$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ C2331708y8 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C2331708y8 c2331708y8, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = c2331708y8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x007b A[PHI: r0
          0x007b: PHI (r0v10 java.lang.String) = (r0v4 java.lang.String), (r0v13 java.lang.String) binds: [B:29:0x0079, B:27:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00b3 A[EDGE_INSN: B:45:0x00b3->B:41:0x00b3 BREAK  A[LOOP:0: B:17:0x0054->B:23:0x0068]] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r12.label
                if (r0 != 0) goto Lb5
                kotlin.ResultKt.throwOnFailure(r13)
                X.08y8 r0 = r12.this$0
                r0.getClass()
                com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r3 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
                r10 = 0
                if (r3 == 0) goto L6e
                java.lang.String r0 = r3.currentShowTab()
                android.view.View r1 = r3.getTabView(r0)
            L1e:
                boolean r0 = r1 instanceof X.C2210251BVs
                if (r0 == 0) goto L6b
                com.ss.android.ugc.aweme.homepage.ui.view.MainTab r1 = (com.ss.android.ugc.aweme.homepage.ui.view.MainTab) r1
                if (r1 == 0) goto L6b
                android.widget.TextView r1 = r1.getTabTitle()
                if (r1 == 0) goto L6b
                float r0 = r1.getAlpha()
                java.lang.Float r9 = java.lang.Float.valueOf(r0)
                int r0 = r1.getCurrentTextColor()
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                java.lang.String r8 = X.C1017103ra.LIZ(r0)
            L40:
                X.09Ac r4 = new X.09Ac
                java.lang.String r5 = "bottom"
                r6 = 1
                java.lang.String r7 = "word"
                r4.<init>(r5, r6, r7, r8, r9)
                X.C2369609Ad.LIZJ(r4)
                r2 = 0
                if (r3 == 0) goto L77
                int r1 = r3.getTabCount()
            L54:
                if (r2 >= r1) goto L77
                if (r3 == 0) goto Lb3
                int r0 = r3.currentTabPosition()
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                if (r0 == 0) goto L70
                int r0 = r0.intValue()
                if (r2 != r0) goto L70
                int r2 = r2 + 1
                goto L54
            L6b:
                r9 = r10
                r8 = r10
                goto L40
            L6e:
                r1 = r10
                goto L1e
            L70:
                if (r3 == 0) goto Lb3
                java.lang.String r0 = r3.getTabId(r2)
                goto L7b
            L77:
                java.lang.String r0 = ""
                if (r3 == 0) goto Lb3
            L7b:
                android.view.View r1 = r3.getTabView(r0)
            L7f:
                boolean r0 = r1 instanceof X.C2210251BVs
                if (r0 == 0) goto Lb1
                com.ss.android.ugc.aweme.homepage.ui.view.MainTab r1 = (com.ss.android.ugc.aweme.homepage.ui.view.MainTab) r1
                if (r1 == 0) goto Lb1
                android.widget.TextView r1 = r1.getTabTitle()
                if (r1 == 0) goto Lb1
                float r0 = r1.getAlpha()
                java.lang.Float r11 = java.lang.Float.valueOf(r0)
                int r0 = r1.getCurrentTextColor()
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                java.lang.String r10 = X.C1017103ra.LIZ(r0)
            La1:
                X.09Ac r6 = new X.09Ac
                java.lang.String r7 = "bottom"
                r8 = 0
                java.lang.String r9 = "word"
                r6.<init>(r7, r8, r9, r10, r11)
                X.C2369609Ad.LIZJ(r6)
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            Lb1:
                r11 = r10
                goto La1
            Lb3:
                r1 = r10
                goto L7f
            Lb5:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.bottom.BottomTabAntiBurnCheck$tryReportTabColorInfo$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
