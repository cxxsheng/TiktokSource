package com.ss.android.ugc.aweme.homepage.tab.top;

import X.C2332108yC;
import androidx.core.view.MotionEventCompat;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.tab.top.TopTabAntiBurnManager$tryReportTabColorInfo$1", f = "TopTabAntiBurnManager.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_13, MotionEventCompat.AXIS_GENERIC_14}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class TopTabAntiBurnManager$tryReportTabColorInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C2332108yC this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopTabAntiBurnManager$tryReportTabColorInfo$1(C2332108yC c2332108yC, Continuation<? super TopTabAntiBurnManager$tryReportTabColorInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = c2332108yC;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TopTabAntiBurnManager$tryReportTabColorInfo$1(this.this$0, continuation);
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

    @DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.tab.top.TopTabAntiBurnManager$tryReportTabColorInfo$1$1", f = "TopTabAntiBurnManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.homepage.tab.top.TopTabAntiBurnManager$tryReportTabColorInfo$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ C2332108yC this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C2332108yC c2332108yC, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = c2332108yC;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x0075 A[PHI: r0
          0x0075: PHI (r0v10 java.lang.String) = (r0v4 java.lang.String), (r0v13 java.lang.String) binds: [B:27:0x0073, B:25:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00a7 A[EDGE_INSN: B:40:0x00a7->B:37:0x00a7 BREAK  A[LOOP:0: B:15:0x004e->B:21:0x0062]] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r11.label
                if (r0 != 0) goto La9
                kotlin.ResultKt.throwOnFailure(r12)
                X.08yC r0 = r11.this$0
                r0.getClass()
                com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r3 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
                r10 = 0
                if (r3 == 0) goto L68
                java.lang.String r0 = r3.currentShowTab()
                android.view.View r1 = r3.getTabContentView(r0)
            L1e:
                boolean r0 = r1 instanceof com.bytedance.dux.text.DuxTextView
                if (r0 == 0) goto L65
                android.widget.TextView r1 = (android.widget.TextView) r1
                if (r1 == 0) goto L65
                int r0 = r1.getCurrentTextColor()
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                java.lang.String r8 = X.C1017103ra.LIZ(r0)
                float r0 = r1.getAlpha()
                java.lang.Float r9 = java.lang.Float.valueOf(r0)
            L3a:
                X.09Ac r4 = new X.09Ac
                java.lang.String r5 = "top"
                r6 = 1
                java.lang.String r7 = "word"
                r4.<init>(r5, r6, r7, r8, r9)
                X.C2369609Ad.LIZJ(r4)
                r2 = 0
                if (r3 == 0) goto L71
                int r1 = r3.getTabCount()
            L4e:
                if (r2 >= r1) goto L71
                if (r3 == 0) goto La7
                int r0 = r3.currentTabPosition()
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                if (r0 == 0) goto L6a
                int r0 = r0.intValue()
                if (r2 != r0) goto L6a
                int r2 = r2 + 1
                goto L4e
            L65:
                r8 = r10
                r9 = r10
                goto L3a
            L68:
                r1 = r10
                goto L1e
            L6a:
                if (r3 == 0) goto La7
                java.lang.String r0 = r3.getTabId(r2)
                goto L75
            L71:
                java.lang.String r0 = ""
                if (r3 == 0) goto La7
            L75:
                android.view.View r1 = r3.getTabContentView(r0)
            L79:
                boolean r0 = r1 instanceof com.bytedance.dux.text.DuxTextView
                if (r0 == 0) goto La5
                android.widget.TextView r1 = (android.widget.TextView) r1
                if (r1 == 0) goto La5
                int r0 = r1.getCurrentTextColor()
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                java.lang.String r9 = X.C1017103ra.LIZ(r0)
                float r0 = r1.getAlpha()
                java.lang.Float r10 = java.lang.Float.valueOf(r0)
            L95:
                X.09Ac r5 = new X.09Ac
                java.lang.String r6 = "top"
                r7 = 0
                java.lang.String r8 = "word"
                r5.<init>(r6, r7, r8, r9, r10)
                X.C2369609Ad.LIZJ(r5)
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            La5:
                r9 = r10
                goto L95
            La7:
                r1 = r10
                goto L79
            La9:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.top.TopTabAntiBurnManager$tryReportTabColorInfo$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
