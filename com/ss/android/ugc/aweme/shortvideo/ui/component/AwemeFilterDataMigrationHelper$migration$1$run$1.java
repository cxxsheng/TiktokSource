package com.ss.android.ugc.aweme.shortvideo.ui.component;

import X.C0R77;
import X.C0R78;
import X.C0R7B;
import X.C2268221DjV;
import X.C413610G3o;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Supplier;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.component.AwemeFilterDataMigrationHelper$migration$1$run$1", f = "AwemeFilterDataMigrationHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class AwemeFilterDataMigrationHelper$migration$1$run$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<String, Unit> $onDefaultFilterChanged;
    public final /* synthetic */ Function0<Unit> $onSuccess;
    public int label;
    public final /* synthetic */ C0R7B this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AwemeFilterDataMigrationHelper$migration$1$run$1(C0R7B c0r7b, Function0<Unit> function0, Function1<? super String, Unit> function1, Continuation<? super AwemeFilterDataMigrationHelper$migration$1$run$1> continuation) {
        super(2, continuation);
        this.this$0 = c0r7b;
        this.$onSuccess = function0;
        this.$onDefaultFilterChanged = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AwemeFilterDataMigrationHelper$migration$1$run$1(this.this$0, this.$onSuccess, this.$onDefaultFilterChanged, continuation);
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
            final C0R7B c0r7b = this.this$0;
            final Function0<Unit> function0 = this.$onSuccess;
            final Function1<String, Unit> function1 = this.$onDefaultFilterChanged;
            c0r7b.getClass();
            final String str = c0r7b.LIZLLL.get(C2268221DjV.LIZ().LJJZZI().LIZIZ().get());
            if (str != null) {
                Keva keva = c0r7b.LJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Filter_Data_Has_Migrated_");
                sb.append(str);
                if (!keva.getBoolean(StringBuilderCache.release(sb), false)) {
                    final int iLIZIZ = c0r7b.LIZJ.LIZIZ(1);
                    new C413610G3o(new Supplier() { // from class: X.0R7C
                        @Override // com.google.common.base.Supplier
                        public final Object get() {
                            return C2268221DjV.LIZ().LJJZZI().getEffectPlatform();
                        }
                    }, new Supplier() { // from class: X.0R7D
                        @Override // com.google.common.base.Supplier
                        public final Object get() {
                            return str;
                        }
                    }).LIZ(new Function1<List<? extends Effect>, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.component.AwemeFilterDataMigrationHelper$internalMigration$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(List<? extends Effect> list) {
                            List<? extends Effect> effectList = list;
                            Intrinsics.checkNotNullParameter(effectList, "effectList");
                            C0R7B c0r7b2 = c0r7b;
                            int i = iLIZIZ;
                            Function1<String, Unit> function12 = function1;
                            for (Effect effect : effectList) {
                                FilterBean filterBean = new FilterBean();
                                filterBean.setId(Integer.parseInt(effect.getEffectId()));
                                filterBean.setFilterFolder(effect.getUnzipPath());
                                filterBean.setFilterFilePath(effect.getUnzipPath());
                                filterBean.setResId(effect.getResourceId());
                                filterBean.setExtra(effect.getExtra());
                                float fLIZJ = c0r7b2.LIZ.LIZJ(filterBean);
                                float fLIZJ2 = c0r7b2.LIZIZ.LIZJ(filterBean);
                                if (fLIZJ2 == c0r7b2.LIZIZ.LIZ(filterBean) && fLIZJ2 != fLIZJ) {
                                    c0r7b2.LIZIZ.LIZLLL(filterBean, fLIZJ);
                                }
                                if (i == Integer.parseInt(effect.getEffectId())) {
                                    C0R77 c0r77 = c0r7b2.LIZJ;
                                    if (c0r77 instanceof C0R78) {
                                        if (!Intrinsics.areEqual(effect.getResourceId(), ((C0R78) c0r77).LIZJ()) && !((C0R78) c0r7b2.LIZJ).LIZ()) {
                                            ((C0R78) c0r7b2.LIZJ).LIZLLL(effect.getResourceId());
                                            function12.invoke(effect.getResourceId());
                                        }
                                    }
                                }
                            }
                            Keva keva2 = c0r7b.LJ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Filter_Data_Has_Migrated_");
                            sb2.append(str);
                            keva2.storeBoolean(StringBuilderCache.release(sb2), true);
                            function0.invoke();
                            return Unit.INSTANCE;
                        }
                    }, AFLambdaS371S0000000_16.get$arr$(312));
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
