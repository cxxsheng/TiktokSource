package com.ss.android.ugc.aweme.feed.long_press_panel.utils;

import X.C1072280dtv;
import X.C1088690eKO;
import X.C1090930eO0;
import X.C1227770hwi;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelExpandableCommonItemView;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.Iterator;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.NonCancellable;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelItemDetector$detectModuleVisible$2", f = "LongPressPanelItemDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes18.dex */
public final class LongPressPanelItemDetector$detectModuleVisible$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $jobOnCreate;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LongPressPanelItemDetector this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongPressPanelItemDetector$detectModuleVisible$2(LongPressPanelItemDetector longPressPanelItemDetector, boolean z, Continuation<? super LongPressPanelItemDetector$detectModuleVisible$2> continuation) {
        super(2, continuation);
        this.this$0 = longPressPanelItemDetector;
        this.$jobOnCreate = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LongPressPanelItemDetector$detectModuleVisible$2 longPressPanelItemDetector$detectModuleVisible$2 = new LongPressPanelItemDetector$detectModuleVisible$2(this.this$0, this.$jobOnCreate, continuation);
        longPressPanelItemDetector$detectModuleVisible$2.L$0 = obj;
        return longPressPanelItemDetector$detectModuleVisible$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelItemDetector$detectModuleVisible$2$1", f = "LongPressPanelItemDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelItemDetector$detectModuleVisible$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ boolean $jobOnCreate;
        public final /* synthetic */ LongPressPanelAbsModule $lppModule;
        public final /* synthetic */ boolean $useDefaultVisibleMethod;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ LongPressPanelItemDetector this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LongPressPanelAbsModule longPressPanelAbsModule, boolean z, LongPressPanelItemDetector longPressPanelItemDetector, boolean z2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$lppModule = longPressPanelAbsModule;
            this.$useDefaultVisibleMethod = z;
            this.this$0 = longPressPanelItemDetector;
            this.$jobOnCreate = z2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$lppModule, this.$useDefaultVisibleMethod, this.this$0, this.$jobOnCreate, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelItemDetector$detectModuleVisible$2$1$1", f = "LongPressPanelItemDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelItemDetector$detectModuleVisible$2$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02501 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ boolean $jobOnCreate;
            public final /* synthetic */ LongPressPanelAbsModule $lppModule;
            public int label;
            public final /* synthetic */ LongPressPanelItemDetector this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02501(LongPressPanelItemDetector longPressPanelItemDetector, LongPressPanelAbsModule longPressPanelAbsModule, boolean z, Continuation<? super C02501> continuation) {
                super(2, continuation);
                this.this$0 = longPressPanelItemDetector;
                this.$lppModule = longPressPanelAbsModule;
                this.$jobOnCreate = z;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02501(this.this$0, this.$lppModule, this.$jobOnCreate, continuation);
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
                    C1072280dtv.LIZJ(this.this$0.c, C1090930eO0.LJFF(this.$lppModule), this.$jobOnCreate, this.$lppModule.LJIIZILJ(this.this$0.c));
                    if (this.$jobOnCreate) {
                        ((Set) this.this$0.c.U.getValue()).add(C1090930eO0.LJFF(this.$lppModule));
                    }
                    LongPressPanelItemDetector longPressPanelItemDetector = this.this$0;
                    LongPressPanelAbsModule longPressPanelAbsModule = this.$lppModule;
                    String str = longPressPanelAbsModule.f;
                    AFLambdaS382S0000000_24 aFLambdaS382S0000000_24 = AFLambdaS382S0000000_24.get$arr$(82);
                    longPressPanelAbsModule.LJJ().toString();
                    longPressPanelItemDetector.getClass();
                    ((Boolean) aFLambdaS382S0000000_24.invoke(str)).booleanValue();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                if (C1227770hwi.LIZLLL(this.$lppModule.LJJIJIIJI(), 1, this.$lppModule.getView(), this.$useDefaultVisibleMethod)) {
                    Object value = this.this$0.e.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    if (((Set) value).add(this.$lppModule.LJJ())) {
                        this.$lppModule.onShow();
                        BuildersKt__Builders_commonKt.launch$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(NonCancellable.INSTANCE), null, new C02501(this.this$0, this.$lppModule, this.$jobOnCreate, null), 2, null);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LongPressPanelAbsModule longPressPanelAbsModule;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object value = this.this$0.d.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            Iterator it = ((Set) value).iterator();
            while (true) {
                boolean z = true;
                if (!it.hasNext()) {
                    break;
                }
                QUIModule qUIModule = (QUIModule) it.next();
                if (!CoroutineScopeKt.isActive(coroutineScope)) {
                    break;
                }
                View view = qUIModule.getView();
                if (view != null && view.getVisibility() != 8) {
                    if ((view instanceof LongPressPanelExpandableCommonItemView) && ((LongPressPanelExpandableCommonItemView) view).getState() == LongPressPanelExpandableCommonItemView.State.COLLAPSED) {
                        it.remove();
                    } else if ((qUIModule instanceof LongPressPanelAbsModule) && (longPressPanelAbsModule = (LongPressPanelAbsModule) qUIModule) != null) {
                        Object value2 = this.this$0.e.getValue();
                        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                        if (!((Set) value2).contains(longPressPanelAbsModule.LJJ())) {
                            if (view instanceof LongPressPanelCommonItemView) {
                                z = false;
                            } else if (view instanceof C1088690eKO) {
                            }
                            BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass1(longPressPanelAbsModule, z, this.this$0, this.$jobOnCreate, null), 2, null);
                        }
                    }
                } else {
                    it.remove();
                }
            }
            this.this$0.h = true;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
