package com.ss.android.ugc.aweme.tools.infini.cover;

import X.C0IFI;
import X.C732690Shs;
import X.C762060To9;
import X.InterfaceC732090Sgu;
import X.InterfaceC732680Shr;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.manager.AutoCutManager;
import java.util.List;
import java.util.UUID;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.cover.CoverEditOperateUIComponent$updateAutoCut$1", f = "CoverEditOperateUIComponent.kt", i = {}, l = {408, 411}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class CoverEditOperateUIComponent$updateAutoCut$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0IFI $params;
    public int label;
    public final /* synthetic */ CoverEditOperateUIComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverEditOperateUIComponent$updateAutoCut$1(C0IFI c0ifi, CoverEditOperateUIComponent coverEditOperateUIComponent, Continuation<? super CoverEditOperateUIComponent$updateAutoCut$1> continuation) {
        super(2, continuation);
        this.$params = c0ifi;
        this.this$0 = coverEditOperateUIComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CoverEditOperateUIComponent$updateAutoCut$1(this.$params, this.this$0, continuation);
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
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            CoverEditOperateUIComponent$updateAutoCut$1$bitmap$1 coverEditOperateUIComponent$updateAutoCut$1$bitmap$1 = new CoverEditOperateUIComponent$updateAutoCut$1$bitmap$1(this.$params, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, coverEditOperateUIComponent$updateAutoCut$1$bitmap$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1((Bitmap) obj, this.this$0, this.$params, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.cover.CoverEditOperateUIComponent$updateAutoCut$1$1", f = "CoverEditOperateUIComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.cover.CoverEditOperateUIComponent$updateAutoCut$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Bitmap $bitmap;
        public final /* synthetic */ C0IFI $params;
        public int label;
        public final /* synthetic */ CoverEditOperateUIComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Bitmap bitmap, CoverEditOperateUIComponent coverEditOperateUIComponent, C0IFI c0ifi, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$bitmap = bitmap;
            this.this$0 = coverEditOperateUIComponent;
            this.$params = c0ifi;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$bitmap, this.this$0, this.$params, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InterfaceC732680Shr interfaceC732680ShrE0;
            MutableLiveData mutableLiveDataIB0;
            C762060To9 c762060To9;
            Pair<Integer, Integer> pair;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                final Bitmap bitmap = this.$bitmap;
                if (bitmap != null) {
                    final CoverEditOperateUIComponent coverEditOperateUIComponent = this.this$0;
                    C0IFI c0ifi = this.$params;
                    Pair<Integer, Integer> pair2 = TuplesKt.to(Boxing.boxInt(bitmap.getWidth()), Boxing.boxInt(bitmap.getHeight()));
                    Pair<Integer, Integer> pair3 = coverEditOperateUIComponent.C;
                    if ((pair3 == null || pair3.getFirst().intValue() != pair2.getFirst().intValue() || (pair = coverEditOperateUIComponent.C) == null || pair.getSecond().intValue() != pair2.getSecond().intValue()) && (interfaceC732680ShrE0 = coverEditOperateUIComponent.E0()) != null && (mutableLiveDataIB0 = interfaceC732680ShrE0.iB0()) != null && (c762060To9 = (C762060To9) mutableLiveDataIB0.getValue()) != null) {
                        coverEditOperateUIComponent.s0(c762060To9.LIZ, pair2);
                    }
                    coverEditOperateUIComponent.C = pair2;
                    InterfaceC732680Shr interfaceC732680ShrE02 = coverEditOperateUIComponent.E0();
                    if (interfaceC732680ShrE02 != null) {
                        interfaceC732680ShrE02.sv0(bitmap);
                    }
                    final String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    AutoCutManager.LIZ.LJII(bitmap, c0ifi.LIZIZ, true, c0ifi.LIZJ, c0ifi.LIZLLL, !c0ifi.LJ, string, new Function2<String, RectF, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.CoverEditOperateUIComponent$processAutoCut$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(String str, RectF rectF) {
                            MutableLiveData mutableLiveDataIB02;
                            C762060To9 c762060To92;
                            Rect rect;
                            Pair pair4;
                            float fHeight;
                            String id = str;
                            RectF rect2 = rectF;
                            Intrinsics.checkNotNullParameter(id, "id");
                            Intrinsics.checkNotNullParameter(rect2, "rect");
                            if (Intrinsics.areEqual(id, string)) {
                                CoverEditOperateUIComponent coverEditOperateUIComponent2 = coverEditOperateUIComponent;
                                Bitmap bitmap2 = bitmap;
                                InterfaceC732680Shr interfaceC732680ShrE03 = coverEditOperateUIComponent2.E0();
                                if (interfaceC732680ShrE03 != null && (mutableLiveDataIB02 = interfaceC732680ShrE03.iB0()) != null && (c762060To92 = (C762060To9) mutableLiveDataIB02.getValue()) != null && (rect = c762060To92.LIZ) != null) {
                                    final List<InterfaceC732090Sgu> listLLJ = coverEditOperateUIComponent2.I0().r5().getEditor().LJIIJ().LLJ();
                                    Pair pair5 = TuplesKt.to(Float.valueOf(bitmap2.getWidth()), Float.valueOf(bitmap2.getHeight()));
                                    float fFloatValue = ((Number) pair5.getFirst()).floatValue();
                                    float fFloatValue2 = ((Number) pair5.getSecond()).floatValue();
                                    if (fFloatValue2 > 0.0f && fFloatValue > 0.0f) {
                                        float f = fFloatValue / fFloatValue2;
                                        Pair<Integer, Integer> pairLIZIZ = C732690Shs.LIZIZ(coverEditOperateUIComponent2.I0());
                                        float fIntValue = pairLIZIZ.getFirst().intValue();
                                        float fIntValue2 = pairLIZIZ.getSecond().intValue();
                                        if (f < fIntValue / fIntValue2) {
                                            pair4 = TuplesKt.to(Float.valueOf(fIntValue2 * f), Float.valueOf(fIntValue2));
                                        } else {
                                            pair4 = TuplesKt.to(Float.valueOf(fIntValue), Float.valueOf(fIntValue / f));
                                        }
                                        float fFloatValue3 = ((Number) pair4.getFirst()).floatValue();
                                        float fFloatValue4 = ((Number) pair4.getSecond()).floatValue();
                                        if (f < rect.width() / rect.height()) {
                                            fHeight = rect.width() / fFloatValue3;
                                        } else {
                                            fHeight = rect.height() / fFloatValue4;
                                        }
                                        final float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtLeast(fHeight, rect.width() / (rect2.width() * fFloatValue3)), RangesKt___RangesKt.coerceAtLeast(fHeight, rect.height() / (rect2.height() * fFloatValue4)));
                                        float f2 = 2;
                                        final float f3 = (-(((rect2.left * fFloatValue3) * fCoerceAtLeast) - (((fFloatValue3 * fCoerceAtLeast) - rect.width()) / f2))) / fIntValue;
                                        final float f4 = (-(((rect2.top * fFloatValue4) * fCoerceAtLeast) - (((fFloatValue4 * fCoerceAtLeast) - rect.height()) / f2))) / fIntValue2;
                                        InterfaceC732680Shr interfaceC732680ShrE04 = coverEditOperateUIComponent2.E0();
                                        if (interfaceC732680ShrE04 != null) {
                                            interfaceC732680ShrE04.BO0(fCoerceAtLeast, f3, f4, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.CoverEditOperateUIComponent$applyAutoCutTransform$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                /* JADX WARN: Multi-variable type inference failed */
                                                {
                                                    super(0);
                                                }

                                                @Override // kotlin.jvm.functions.Function0
                                                public /* bridge */ /* synthetic */ Unit invoke() {
                                                    List<InterfaceC732090Sgu> list = listLLJ;
                                                    float f5 = fCoerceAtLeast;
                                                    float f6 = f3;
                                                    float f7 = f4;
                                                    for (InterfaceC732090Sgu interfaceC732090Sgu : list) {
                                                        interfaceC732090Sgu.LIZ(f5, f5);
                                                        interfaceC732090Sgu.LIZJ(f6, f7);
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            });
                                        }
                                    }
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
