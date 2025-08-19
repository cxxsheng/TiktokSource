package com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.panel;

import X.InterfaceC20541715Jk;
import android.content.res.Resources;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.IMSecuritySchemeHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.panel.BaseDialogPanel$handleButtonClick$1", f = "BaseDialogPanel.kt", i = {}, l = {BuildConfig.VERSION_CODE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class BaseDialogPanel$handleButtonClick$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<String> $actions;
    public int label;
    public final /* synthetic */ BaseDialogPanel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDialogPanel$handleButtonClick$1(List<String> list, BaseDialogPanel baseDialogPanel, Continuation<? super BaseDialogPanel$handleButtonClick$1> continuation) {
        super(2, continuation);
        this.$actions = list;
        this.this$0 = baseDialogPanel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseDialogPanel$handleButtonClick$1(this.$actions, this.this$0, continuation);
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
            IMSecuritySchemeHelper iMSecuritySchemeHelper = IMSecuritySchemeHelper.LIZ;
            List<String> list = this.$actions;
            final BaseDialogPanel baseDialogPanel = this.this$0;
            InterfaceC20541715Jk interfaceC20541715Jk = new InterfaceC20541715Jk() { // from class: X.15Jr
                @Override // X.InterfaceC20541715Jk
                public final void LIZ(Map<String, C11A7> rMap) throws Resources.NotFoundException {
                    Intrinsics.checkNotNullParameter(rMap, "rMap");
                    if (baseDialogPanel.LIZ.LLJILJIL()) {
                        String strLIZ = C11A6.LIZ(baseDialogPanel.LIZJ(), rMap);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("toast String ");
                        sb.append(strLIZ);
                        IMLog.i(StringBuilderCache.release(sb));
                        if (strLIZ.length() > 0) {
                            C1745020vOz.LJIIIIZZ(baseDialogPanel.LIZJ(), strLIZ, 0, 12);
                        }
                        baseDialogPanel.LIZ.LLJILJILJ(0);
                    }
                }
            };
            this.label = 1;
            if (iMSecuritySchemeHelper.LIZIZ(list, interfaceC20541715Jk, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
