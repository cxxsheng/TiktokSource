package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component;

import com.ss.android.ugc.aweme.c2feed.helper.EnterMethod;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecBackBtnAnimExp;
import kotlin.KotlinNothingValueException;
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
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.C2HomepageTabClickSettingsComponent$observePreviewState$1", f = "C2HomepageTabClickSettingsComponent.kt", i = {}, l = {268}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class C2HomepageTabClickSettingsComponent$observePreviewState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C2HomepageTabClickSettingsComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2HomepageTabClickSettingsComponent$observePreviewState$1(C2HomepageTabClickSettingsComponent c2HomepageTabClickSettingsComponent, Continuation<? super C2HomepageTabClickSettingsComponent$observePreviewState$1> continuation) {
        super(2, continuation);
        this.this$0 = c2HomepageTabClickSettingsComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2HomepageTabClickSettingsComponent$observePreviewState$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow<PreviewState> mutableStateFlow;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            C2PreviewViewModel c2PreviewViewModel = (C2PreviewViewModel) this.this$0.i.getValue();
            if (c2PreviewViewModel != null && (mutableStateFlow = c2PreviewViewModel.e) != null) {
                final C2HomepageTabClickSettingsComponent c2HomepageTabClickSettingsComponent = this.this$0;
                FlowCollector<? super PreviewState> flowCollector = new FlowCollector() { // from class: X.1BHe
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        if (!Intrinsics.areEqual(obj2, PreviewState.NORMAL_TO_DOUBLE_PREVIEW.INSTANCE) && !Intrinsics.areEqual(obj2, PreviewState.NORMAL_TO_SINGLE_PREVIEW.INSTANCE)) {
                            String str = "";
                            if (Intrinsics.areEqual(obj2, PreviewState.NORMAL.INSTANCE)) {
                                if (C2RecBackBtnAnimExp.LIZ()) {
                                    String str2 = c2HomepageTabClickSettingsComponent.g;
                                    if (str2 != null) {
                                        str = str2;
                                    }
                                    if (C2RecBackBtnAnimExp.LIZJ(str)) {
                                        c2HomepageTabClickSettingsComponent.LJJIJ(true);
                                    }
                                }
                            } else if (Intrinsics.areEqual(obj2, PreviewState.SINGLE_PREVIEW_TO_DOUBLE_NORMAL_END.INSTANCE)) {
                                c2HomepageTabClickSettingsComponent.g = EnterMethod.CLICK_HOME_VIEW.getMethod();
                                if (C2RecBackBtnAnimExp.LIZ()) {
                                    String str3 = c2HomepageTabClickSettingsComponent.g;
                                    if (str3 != null) {
                                        str = str3;
                                    }
                                    if (C2RecBackBtnAnimExp.LIZJ(str)) {
                                        c2HomepageTabClickSettingsComponent.LJJIJ(true);
                                    }
                                }
                            } else if (Intrinsics.areEqual(obj2, PreviewState.DOUBLE_PREVIEW_TO_DOUBLE_NORMAL_END.INSTANCE) && C2RecBackBtnAnimExp.LIZ()) {
                                String str4 = c2HomepageTabClickSettingsComponent.g;
                                if (str4 != null) {
                                    str = str4;
                                }
                                if (C2RecBackBtnAnimExp.LIZJ(str)) {
                                    c2HomepageTabClickSettingsComponent.LJJIJ(true);
                                }
                            }
                        } else {
                            c2HomepageTabClickSettingsComponent.LJJIJ(false);
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (mutableStateFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return Unit.INSTANCE;
            }
        }
        throw new KotlinNothingValueException();
    }
}
