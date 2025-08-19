package com.ss.android.ugc.aweme.payment.popup;

import X.InterfaceC2332408yF;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.payment.popup.PlayletPopupApi;
import com.ss.android.ugc.aweme.payment.popup.model.ThemeConfigResponse;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS135S1200000_4;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.popup.PopupInfoManager$fetchPlayletThemeConfig$2", f = "PopupInfoManager.kt", i = {0}, l = {109, 110}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class PopupInfoManager$fetchPlayletThemeConfig$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC2332408yF $callback;
    public final /* synthetic */ String $configKey;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopupInfoManager$fetchPlayletThemeConfig$2(String str, InterfaceC2332408yF interfaceC2332408yF, Continuation<? super PopupInfoManager$fetchPlayletThemeConfig$2> continuation) {
        super(2, continuation);
        this.$configKey = str;
        this.$callback = interfaceC2332408yF;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PopupInfoManager$fetchPlayletThemeConfig$2 popupInfoManager$fetchPlayletThemeConfig$2 = new PopupInfoManager$fetchPlayletThemeConfig$2(this.$configKey, this.$callback, continuation);
        popupInfoManager$fetchPlayletThemeConfig$2.L$0 = obj;
        return popupInfoManager$fetchPlayletThemeConfig$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final CoroutineScope coroutineScope;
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
            coroutineScope = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            Lazy lazy = PlayletPopupApi.PlayletPopupRequest.LIZ;
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = FlowKt.m3542catch(FlowKt.flow(new PlayletPopupApi$PlayletPopupRequest$fetchThemeConfig$2(null, null)), new PlayletPopupApi$PlayletPopupRequest$fetchThemeConfig$3(null));
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        final String str = this.$configKey;
        final InterfaceC2332408yF interfaceC2332408yF = this.$callback;
        FlowCollector flowCollector = new FlowCollector() { // from class: com.ss.android.ugc.aweme.payment.popup.PopupInfoManager$fetchPlayletThemeConfig$2.1
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj2, Continuation<? super Unit> continuation) {
                Result result = (Result) obj2;
                if (Result.m1873isSuccessimpl(result.m1875unboximpl())) {
                    Object objM1875unboximpl = result.m1875unboximpl();
                    Integer numBoxInt = null;
                    if (Result.m1872isFailureimpl(objM1875unboximpl)) {
                        objM1875unboximpl = null;
                    }
                    ThemeConfigResponse themeConfigResponse = (ThemeConfigResponse) objM1875unboximpl;
                    boolean z = false;
                    if (themeConfigResponse != null && themeConfigResponse.status_code == 0) {
                        z = true;
                    }
                    if (z) {
                        String str2 = PopupInfoManager.LIZLLL;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fetchThemeConfig success applyCoupon for ");
                        sb.append(str);
                        sb.append(" response = ");
                        sb.append(themeConfigResponse);
                        ALog.i(str2, StringBuilderCache.release(sb));
                        MapModeKtxKt.runOnUiThread(coroutineScope, 0L, new ALambdaS135S1200000_4(themeConfigResponse, str, interfaceC2332408yF, 6));
                    } else {
                        InterfaceC2332408yF interfaceC2332408yF2 = interfaceC2332408yF;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("reponsecode: ");
                        if (themeConfigResponse != null) {
                            numBoxInt = Boxing.boxInt(themeConfigResponse.status_code);
                        }
                        sb2.append(numBoxInt);
                        interfaceC2332408yF2.onFailure(StringBuilderCache.release(sb2));
                        String str3 = PopupInfoManager.LIZLLL;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("fetchThemeConfig onFailure applyCoupon error for ");
                        sb3.append(str);
                        sb3.append(" response = ");
                        sb3.append(themeConfigResponse);
                        ALog.i(str3, StringBuilderCache.release(sb3));
                    }
                }
                return Unit.INSTANCE;
            }
        };
        this.L$0 = null;
        this.label = 2;
        if (((Flow) obj).collect(flowCollector, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
