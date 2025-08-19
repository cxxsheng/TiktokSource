package com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.floater.panel;

import X.C15KM;
import X.C15KN;
import X.InterfaceC20541715Jk;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.IMSecuritySchemeHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.lang.ref.WeakReference;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.floater.panel.BaseFloaterPanel$handleButtonClick$1", f = "BaseFloaterPanel.kt", i = {}, l = {216}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class BaseFloaterPanel$handleButtonClick$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $content;
    public final /* synthetic */ C15KM $contentConfig;
    public final /* synthetic */ WeakReference<View> $contentViewRef;
    public final /* synthetic */ WeakReference<C15KN> $floaterPanelRef;
    public final /* synthetic */ List<String> $schemeList;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFloaterPanel$handleButtonClick$1(List<String> list, WeakReference<View> weakReference, C15KM c15km, String str, WeakReference<C15KN> weakReference2, Continuation<? super BaseFloaterPanel$handleButtonClick$1> continuation) {
        super(2, continuation);
        this.$schemeList = list;
        this.$contentViewRef = weakReference;
        this.$contentConfig = c15km;
        this.$content = str;
        this.$floaterPanelRef = weakReference2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseFloaterPanel$handleButtonClick$1(this.$schemeList, this.$contentViewRef, this.$contentConfig, this.$content, this.$floaterPanelRef, continuation);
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
            List<String> list = this.$schemeList;
            final WeakReference<View> weakReference = this.$contentViewRef;
            final C15KM c15km = this.$contentConfig;
            final String str = this.$content;
            final WeakReference<C15KN> weakReference2 = this.$floaterPanelRef;
            InterfaceC20541715Jk interfaceC20541715Jk = new InterfaceC20541715Jk() { // from class: X.15KL
                @Override // X.InterfaceC20541715Jk
                public final void LIZ(Map<String, C11A7> rMap) throws Resources.NotFoundException {
                    Intrinsics.checkNotNullParameter(rMap, "rMap");
                    View view = weakReference.get();
                    if (view != null && view.isShown()) {
                        C15KM c15km2 = c15km;
                        String str2 = str;
                        WeakReference<C15KN> weakReference3 = weakReference2;
                        Context context = view.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        String strLIZ = C11A6.LIZ(context, rMap);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("toast String ");
                        sb.append(strLIZ);
                        IMLog.i(StringBuilderCache.release(sb));
                        if (strLIZ.length() > 0) {
                            C1745020vOz.LJIIIIZZ(view.getContext(), strLIZ, 0, 12);
                        }
                        C15KU.LIZIZ(c15km2.LIZJ, c15km2.LIZ, c15km2.LIZIZ, c15km2.LIZLLL, str2);
                        C15KN c15kn = weakReference3.get();
                        if (c15kn != null) {
                            c15kn.LIZ();
                        }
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
