package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.gaokao;

import X.C1200500hEj;
import X.C1209860hTp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.gaokao.AiGaokaoObserveModule$onAllModulesAttached$1$1$2$1", f = "AiGaokaoObserveModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class AiGaokaoObserveModule$onAllModulesAttached$1$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Integer $barDisplayTime;
    public final /* synthetic */ Integer $barStyleDisplayTimeGap;
    public final /* synthetic */ String $barText;
    public final /* synthetic */ String $buttonText;
    public final /* synthetic */ String $darkIcon;
    public final /* synthetic */ String $normalIcon;
    public final /* synthetic */ String $schema;
    public int label;
    public final /* synthetic */ C1209860hTp this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiGaokaoObserveModule$onAllModulesAttached$1$1$2$1(String str, C1209860hTp c1209860hTp, String str2, String str3, String str4, String str5, Integer num, Integer num2, Continuation<? super AiGaokaoObserveModule$onAllModulesAttached$1$1$2$1> continuation) {
        super(2, continuation);
        this.$normalIcon = str;
        this.this$0 = c1209860hTp;
        this.$buttonText = str2;
        this.$barText = str3;
        this.$darkIcon = str4;
        this.$schema = str5;
        this.$barDisplayTime = num;
        this.$barStyleDisplayTimeGap = num2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AiGaokaoObserveModule$onAllModulesAttached$1$1$2$1(this.$normalIcon, this.this$0, this.$buttonText, this.$barText, this.$darkIcon, this.$schema, this.$barDisplayTime, this.$barStyleDisplayTimeGap, continuation);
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
            try {
                String str = this.$normalIcon;
                if (str != null && str.length() > 0) {
                    this.this$0.f.storeString("normalIcon", this.$normalIcon);
                }
                String str2 = this.$buttonText;
                if (str2 != null && str2.length() > 0) {
                    this.this$0.f.storeString("buttonText", this.$buttonText);
                }
                String str3 = this.$barText;
                if (str3 != null && str3.length() > 0) {
                    this.this$0.f.storeString("barText", this.$barText);
                }
                String str4 = this.$darkIcon;
                if (str4 != null && str4.length() > 0) {
                    this.this$0.f.storeString("darkIcon", this.$darkIcon);
                }
                String str5 = this.$schema;
                if (str5 != null && str5.length() > 0) {
                    this.this$0.f.storeString("schema", this.$schema);
                }
                Integer num = this.$barDisplayTime;
                if (num != null) {
                    this.this$0.f.storeInt("barDisplayTime", num.intValue());
                }
                Integer num2 = this.$barStyleDisplayTimeGap;
                if (num2 != null) {
                    this.this$0.f.storeInt("barStyleDisplayTimeGap", num2.intValue());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.ui.pag.v2.gaokao.AiGaokaoObserveModule$onAllModulesAttached$1$1$2$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                C1200500hEj.LJ("SearchAiGaokaoTips", "存储协程执行失败", null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
