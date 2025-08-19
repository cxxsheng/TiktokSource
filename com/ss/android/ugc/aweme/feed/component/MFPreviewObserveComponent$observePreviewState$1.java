package com.ss.android.ugc.aweme.feed.component;

import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewAnimOpt;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewEntrySettingStyleExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewLayoutStyleExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewWindowLayoutConfig;
import com.ss.android.ugc.aweme.feed.component.MFPreviewObserveComponent;
import com.ss.android.ugc.aweme.setting.services.C2PreviewSettingImpl;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.component.MFPreviewObserveComponent$observePreviewState$1", f = "MFPreviewObserveComponent.kt", i = {}, l = {1149}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MFPreviewObserveComponent$observePreviewState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MFPreviewObserveComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MFPreviewObserveComponent$observePreviewState$1(MFPreviewObserveComponent mFPreviewObserveComponent, Continuation<? super MFPreviewObserveComponent$observePreviewState$1> continuation) {
        super(2, continuation);
        this.this$0 = mFPreviewObserveComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MFPreviewObserveComponent$observePreviewState$1(this.this$0, continuation);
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
            C2PreviewViewModel c2PreviewViewModelLLIIII = this.this$0.LLIIII();
            if (c2PreviewViewModelLLIIII != null && (mutableStateFlow = c2PreviewViewModelLLIIII.e) != null) {
                final MFPreviewObserveComponent mFPreviewObserveComponent = this.this$0;
                FlowCollector<? super PreviewState> flowCollector = new FlowCollector() { // from class: X.1BIs
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        Boolean boolValueOf;
                        IHomeBottomTabAbility bottomTabAbility;
                        Boolean boolBoxBoolean;
                        MutableLiveData<Boolean> mutableLiveData;
                        View view;
                        PreviewState previewState = (PreviewState) obj2;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("observePreviewState ");
                        sb.append(previewState);
                        ALog.d("xqdebug", StringBuilderCache.release(sb));
                        if (Intrinsics.areEqual(previewState, PreviewState.NORMAL_TO_DOUBLE_PREVIEW.INSTANCE)) {
                            int i2 = C18MM.LIZ[C2PreviewLayoutStyleExp.LIZ().ordinal()];
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    if (i2 == 3) {
                                        mFPreviewObserveComponent.LLILLJJLI(previewState);
                                    } else {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                } else {
                                    mFPreviewObserveComponent.LLILLIZIL(previewState);
                                }
                            } else {
                                mFPreviewObserveComponent.LLILL(previewState);
                            }
                            mFPreviewObserveComponent.LLILZIL();
                            IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                            if (bottomTabAbility2 != null) {
                                bottomTabAbility2.ZD0("homepage_home", (C1FJ0) mFPreviewObserveComponent.c.getValue(), 2);
                            }
                            if (!C2PreviewAnimOpt.LIZ()) {
                                C1BTA.LIZIZ.LJIILL(Boolean.FALSE, "homepage_hot_container");
                            }
                        } else if (Intrinsics.areEqual(previewState, PreviewState.NORMAL_TO_SINGLE_PREVIEW.INSTANCE)) {
                            int i3 = C18MM.LIZ[C2PreviewLayoutStyleExp.LIZ().ordinal()];
                            if (i3 != 1) {
                                if (i3 != 2) {
                                    if (i3 == 3) {
                                        mFPreviewObserveComponent.LLILLJJLI(previewState);
                                    } else {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                } else {
                                    mFPreviewObserveComponent.LLILLIZIL(previewState);
                                }
                            } else {
                                mFPreviewObserveComponent.LLILL(previewState);
                            }
                            mFPreviewObserveComponent.LLILZIL();
                            IHomeBottomTabAbility bottomTabAbility3 = EzHomePage.getBottomTabAbility();
                            if (bottomTabAbility3 != null) {
                                bottomTabAbility3.ZD0("homepage_home", (C1FJ0) mFPreviewObserveComponent.c.getValue(), 2);
                            }
                        } else if (Intrinsics.areEqual(previewState, PreviewState.SINGLE_PREVIEW.INSTANCE) || Intrinsics.areEqual(previewState, PreviewState.DOUBLE_PREVIEW.INSTANCE)) {
                            C2MoveAnimHelper.LIZ.getClass();
                            C2MoveAnimHelper.LJI();
                        } else if (!Intrinsics.areEqual(previewState, PreviewState.SINGLE_PREVIEW_TO_NORMAL.INSTANCE) && !Intrinsics.areEqual(previewState, PreviewState.DOUBLE_PREVIEW_TO_NORMAL.INSTANCE)) {
                            if (Intrinsics.areEqual(previewState, PreviewState.NORMAL.INSTANCE)) {
                                Fragment fragment = mFPreviewObserveComponent.getFragment();
                                if (fragment != null && (view = fragment.getView()) != null) {
                                    boolBoxBoolean = Boxing.boxBoolean(view.isLaidOut());
                                } else {
                                    boolBoxBoolean = null;
                                }
                                if (C098S.LIZIZ(boolBoxBoolean)) {
                                    MFPreviewObserveComponent mFPreviewObserveComponent2 = mFPreviewObserveComponent;
                                    FrameLayout frameLayoutLLILIL = mFPreviewObserveComponent2.LLILIL();
                                    if (frameLayoutLLILIL != null) {
                                        frameLayoutLLILIL.setBackground(mFPreviewObserveComponent2.D);
                                    }
                                    int i4 = C18MM.LIZ[C2PreviewLayoutStyleExp.LIZ().ordinal()];
                                    if (i4 != 1) {
                                        if (i4 != 2) {
                                            if (i4 == 3) {
                                                MFPreviewObserveComponent mFPreviewObserveComponent3 = mFPreviewObserveComponent;
                                                mFPreviewObserveComponent3.LLILZ((View) mFPreviewObserveComponent3.o.getValue());
                                                mFPreviewObserveComponent3.LLILZ((View) mFPreviewObserveComponent3.q.getValue());
                                                mFPreviewObserveComponent3.LLILZ((View) mFPreviewObserveComponent3.n.getValue());
                                                if (C2PreviewEntrySettingStyleExp.LIZ()) {
                                                    mFPreviewObserveComponent3.LLILZ(mFPreviewObserveComponent3.LLIL());
                                                }
                                                if (C2PreviewWindowLayoutConfig.LIZLLL()) {
                                                    mFPreviewObserveComponent3.LLILZ((View) mFPreviewObserveComponent3.p.getValue());
                                                }
                                            } else {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                        } else {
                                            MFPreviewObserveComponent mFPreviewObserveComponent4 = mFPreviewObserveComponent;
                                            mFPreviewObserveComponent4.LLILZ((View) mFPreviewObserveComponent4.k.getValue());
                                            mFPreviewObserveComponent4.LLILZ((View) mFPreviewObserveComponent4.j.getValue());
                                            mFPreviewObserveComponent4.LLILZ((View) mFPreviewObserveComponent4.l.getValue());
                                            if (C2PreviewEntrySettingStyleExp.LIZ()) {
                                                mFPreviewObserveComponent4.LLILZ((View) mFPreviewObserveComponent4.f9825m.getValue());
                                            }
                                        }
                                    } else {
                                        MFPreviewObserveComponent mFPreviewObserveComponent5 = mFPreviewObserveComponent;
                                        mFPreviewObserveComponent5.LLILZ((View) mFPreviewObserveComponent5.f.getValue());
                                        mFPreviewObserveComponent5.LLILZ((View) mFPreviewObserveComponent5.g.getValue());
                                        mFPreviewObserveComponent5.LLILZ(mFPreviewObserveComponent5.LLIIZ());
                                        mFPreviewObserveComponent5.LLILZ(mFPreviewObserveComponent5.LLIILZL());
                                        if (((Number) C2PreviewEntrySettingStyleExp.LIZ.getValue()).intValue() == 1) {
                                            mFPreviewObserveComponent5.LLILZ((View) mFPreviewObserveComponent5.h.getValue());
                                        }
                                        if (C2PreviewEntrySettingStyleExp.LIZIZ()) {
                                            mFPreviewObserveComponent5.LLILZ((View) mFPreviewObserveComponent5.i.getValue());
                                        }
                                    }
                                    C2PreviewViewModel c2PreviewViewModelLLIIII2 = mFPreviewObserveComponent.LLIIII();
                                    if (c2PreviewViewModelLLIIII2 != null && (mutableLiveData = c2PreviewViewModelLLIIII2.l) != null) {
                                        mutableLiveData.setValue(Boxing.boxBoolean(false));
                                    }
                                }
                                C2PreviewViewModel c2PreviewViewModelLLIIII3 = mFPreviewObserveComponent.LLIIII();
                                if (c2PreviewViewModelLLIIII3 != null) {
                                    c2PreviewViewModelLLIIII3.v = null;
                                }
                            } else if (Intrinsics.areEqual(previewState, PreviewState.SINGLE_PREVIEW_TO_DOUBLE_NORMAL_END.INSTANCE) || Intrinsics.areEqual(previewState, PreviewState.DOUBLE_PREVIEW_TO_DOUBLE_NORMAL_END.INSTANCE)) {
                                C1BTA.LIZIZ.LJIILL(Boolean.FALSE, "homepage_hot_container");
                            }
                        } else {
                            C1BJI.LIZIZ.LJ = Boxing.boxLong(System.currentTimeMillis());
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("previewMob startEnterC2Ts1:");
                            sb2.append(System.currentTimeMillis());
                            sb2.append(' ');
                            ALog.d("xqdebug", StringBuilderCache.release(sb2));
                            C2PreviewViewModel c2PreviewViewModelLLIIII4 = mFPreviewObserveComponent.LLIIII();
                            if (c2PreviewViewModelLLIIII4 != null) {
                                boolValueOf = Boolean.valueOf(c2PreviewViewModelLLIIII4.bl1());
                            } else {
                                boolValueOf = null;
                            }
                            if (C098S.LIZIZ(boolValueOf) && !C2PreviewSettingImpl.LJ().isOpen() && !C2PreviewSettingImpl.LJ().LIZ() && (bottomTabAbility = EzHomePage.getBottomTabAbility()) != null) {
                                bottomTabAbility.xZ0(null);
                            }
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
