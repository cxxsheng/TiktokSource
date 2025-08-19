package com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.newstyle;

import X.C0T3C;
import X.C1371290lgC;
import X.C1371430lgQ;
import X.C644102Wm;
import X.C644302Wo;
import X.C644502Wq;
import X.C644702Ws;
import X.C644902Wu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.newstyle.NewTextScene$initDialogContent$8", f = "NewTextScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class NewTextScene$initDialogContent$8 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1371290lgC $selectFontLayout;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewTextScene$initDialogContent$8(C1371290lgC c1371290lgC, Continuation<? super NewTextScene$initDialogContent$8> continuation) {
        super(2, continuation);
        this.$selectFontLayout = c1371290lgC;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewTextScene$initDialogContent$8(this.$selectFontLayout, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(unit, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ViewGroup viewGroup;
        List<View> list;
        ViewGroup viewGroup2;
        List listTake;
        List list2;
        View view;
        ViewGroup viewGroup3;
        List listTake2;
        List list3;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1371290lgC c1371290lgC = this.$selectFontLayout;
            if (c1371290lgC != null) {
                C0T3C.LIZIZ().getClass();
                Boxing.boxBoolean(c1371290lgC.LIZJ(C0T3C.LIZ()));
            }
            C1371290lgC c1371290lgC2 = this.$selectFontLayout;
            Intrinsics.checkNotNull(c1371290lgC2);
            Object objFirst = CollectionsKt___CollectionsKt.first((List<? extends Object>) CollectionsKt___CollectionsKt.toList(CollectionsKt___CollectionsKt.take(new C644102Wm(c1371290lgC2), 1)));
            View view2 = null;
            if ((objFirst instanceof ViewGroup) && (viewGroup3 = (ViewGroup) objFirst) != null && (listTake2 = CollectionsKt___CollectionsKt.take(new C644302Wo(viewGroup3), 1)) != null && (list3 = CollectionsKt___CollectionsKt.toList(listTake2)) != null) {
                view2 = (View) CollectionsKt___CollectionsKt.first(list3);
            }
            if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != null && (list = CollectionsKt___CollectionsKt.toList(new C644502Wq(viewGroup))) != null) {
                for (View view3 : list) {
                    if (view3 instanceof C1371430lgQ) {
                        Object objFirst2 = CollectionsKt___CollectionsKt.first((List<? extends Object>) CollectionsKt___CollectionsKt.toList(CollectionsKt___CollectionsKt.take(new C644702Ws((ViewGroup) view3), 1)));
                        if ((objFirst2 instanceof RelativeLayout) && (viewGroup2 = (ViewGroup) objFirst2) != null && (listTake = CollectionsKt___CollectionsKt.take(new C644902Wu(viewGroup2), 1)) != null && (list2 = CollectionsKt___CollectionsKt.toList(listTake)) != null && (view = (View) CollectionsKt___CollectionsKt.first(list2)) != null) {
                            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, UtilityKotlinExtentionsKt.getDpInt(28));
                            layoutParams.setMargins(0, UtilityKotlinExtentionsKt.getDpInt(8), UtilityKotlinExtentionsKt.getDpInt(8), 0);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
