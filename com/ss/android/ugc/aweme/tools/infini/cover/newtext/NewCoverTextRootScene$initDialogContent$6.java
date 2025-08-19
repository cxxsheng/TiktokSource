package com.ss.android.ugc.aweme.tools.infini.cover.newtext;

import X.C02XG;
import X.C0T3C;
import X.C1371290lgC;
import X.C1371430lgQ;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import java.util.List;
import kotlin.Lazy;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootScene$initDialogContent$6", f = "NewCoverTextRootScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class NewCoverTextRootScene$initDialogContent$6 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ NewCoverTextRootScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewCoverTextRootScene$initDialogContent$6(NewCoverTextRootScene newCoverTextRootScene, Continuation<? super NewCoverTextRootScene$initDialogContent$6> continuation) {
        super(2, continuation);
        this.this$0 = newCoverTextRootScene;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewCoverTextRootScene$initDialogContent$6(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(unit, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        View view;
        ViewGroup viewGroup;
        List<View> list;
        ViewGroup viewGroup2;
        List listTake;
        List list2;
        View view2;
        ViewGroup viewGroup3;
        List listTake2;
        List list3;
        List listTake3;
        List list4;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1371290lgC c1371290lgC = this.this$0.q;
            if (c1371290lgC != null) {
                C0T3C.LIZIZ().getClass();
                Boxing.boxBoolean(c1371290lgC.LIZJ(C0T3C.LIZ()));
            }
            C1371290lgC c1371290lgC2 = this.this$0.q;
            View view3 = null;
            if (c1371290lgC2 != null && (listTake3 = CollectionsKt___CollectionsKt.take(new C02XG(c1371290lgC2), 1)) != null && (list4 = CollectionsKt___CollectionsKt.toList(listTake3)) != null) {
                view = (View) CollectionsKt___CollectionsKt.first(list4);
            } else {
                view = null;
            }
            if ((view instanceof ViewGroup) && (viewGroup3 = (ViewGroup) view) != null && (listTake2 = CollectionsKt___CollectionsKt.take(new C02XG(viewGroup3), 1)) != null && (list3 = CollectionsKt___CollectionsKt.toList(listTake2)) != null) {
                view3 = (View) CollectionsKt___CollectionsKt.first(list3);
            }
            if ((view3 instanceof ViewGroup) && (viewGroup = (ViewGroup) view3) != null && (list = CollectionsKt___CollectionsKt.toList(new C02XG(viewGroup))) != null) {
                for (View view4 : list) {
                    if (view4 instanceof C1371430lgQ) {
                        Object objFirst = CollectionsKt___CollectionsKt.first((List<? extends Object>) CollectionsKt___CollectionsKt.toList(CollectionsKt___CollectionsKt.take(new C02XG((ViewGroup) view4), 1)));
                        if ((objFirst instanceof RelativeLayout) && (viewGroup2 = (ViewGroup) objFirst) != null && (listTake = CollectionsKt___CollectionsKt.take(new C02XG(viewGroup2), 1)) != null && (list2 = CollectionsKt___CollectionsKt.toList(listTake)) != null && (view2 = (View) CollectionsKt___CollectionsKt.first(list2)) != null) {
                            Lazy lazy = UtilsKt.LIZ;
                            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, UnitUtils.dp2px(28));
                            double d = 8;
                            layoutParams.setMargins(0, UnitUtils.dp2px(d), UnitUtils.dp2px(d), 0);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
