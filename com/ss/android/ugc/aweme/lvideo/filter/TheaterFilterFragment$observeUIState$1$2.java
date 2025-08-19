package com.ss.android.ugc.aweme.lvideo.filter;

import X.C1234404lX;
import X.C1234504lY;
import X.C15WW;
import X.C19405010pB;
import X.C782502uq;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.filter.DuxFilter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.exp.LVTheaterLargeFontAdaptationExp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterFragment$observeUIState$1$2", f = "TheaterFilterFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class TheaterFilterFragment$observeUIState$1$2 extends SuspendLambda implements Function2<List<? extends C782502uq>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ TheaterFilterFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TheaterFilterFragment$observeUIState$1$2(TheaterFilterFragment theaterFilterFragment, Continuation<? super TheaterFilterFragment$observeUIState$1$2> continuation) {
        super(2, continuation);
        this.this$0 = theaterFilterFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TheaterFilterFragment$observeUIState$1$2 theaterFilterFragment$observeUIState$1$2 = new TheaterFilterFragment$observeUIState$1$2(this.this$0, continuation);
        theaterFilterFragment$observeUIState$1$2.L$0 = obj;
        return theaterFilterFragment$observeUIState$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(List<? extends C782502uq> list, Continuation<? super Unit> continuation) {
        return invoke2((List<C782502uq>) list, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(List<C782502uq> list, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        boolean z2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List list = (List) this.L$0;
            if (!list.isEmpty()) {
                TheaterFilterFragment theaterFilterFragment = this.this$0;
                int i = R.id.c7z;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) theaterFilterFragment._$_findCachedViewById(R.id.c7z));
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (true) {
                    z = false;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((C782502uq) next).LIZ() != null && (!r0.isEmpty())) {
                        arrayList.add(next);
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C782502uq c782502uq = (C782502uq) it2.next();
                    C1234404lX c1234404lX = new C1234404lX();
                    ViewGroup viewGroup = (ViewGroup) theaterFilterFragment._$_findCachedViewById(i);
                    Context contextRequireContext = theaterFilterFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    Context contextLIZIZ = C19405010pB.LIZIZ(contextRequireContext);
                    List<C15WW> categories = c782502uq.LIZ();
                    if (categories == null) {
                        categories = CollectionsKt__CollectionsKt.emptyList();
                    }
                    Intrinsics.checkNotNullParameter(contextLIZIZ, "<this>");
                    Intrinsics.checkNotNullParameter(categories, "categories");
                    HorizontalScrollView horizontalScrollView = new HorizontalScrollView(contextLIZIZ);
                    int i2 = -2;
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    float f = 16;
                    layoutParams.setMargins(z ? 1 : 0, z ? 1 : 0, z ? 1 : 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(horizontalScrollView, layoutParams);
                    horizontalScrollView.setHorizontalScrollBarEnabled(z);
                    LinearLayout linearLayout = new LinearLayout(contextLIZIZ);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-2, -1));
                    horizontalScrollView.addView(linearLayout);
                    View view = new View(contextLIZIZ);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -2));
                    linearLayout.addView(view);
                    for (C15WW c15ww : categories) {
                        DuxFilter duxFilter = new DuxFilter(62, contextLIZIZ, null);
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i2, i2);
                        layoutParams2.setMargins(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxFilter, layoutParams2);
                        duxFilter.setText(c15ww.LIZJ());
                        Integer numLIZLLL = c15ww.LIZLLL();
                        if (numLIZLLL != null && numLIZLLL.intValue() == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        duxFilter.setSelected(z2);
                        duxFilter.setTag(c15ww);
                        duxFilter.setTextSize(13.0f);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxFilter, new ACListenerS16S0200000_2(duxFilter, c1234404lX, 3));
                        if (LVTheaterLargeFontAdaptationExp.LIZ()) {
                            duxFilter.setTextSize(2, 13.0f);
                        }
                        linearLayout.addView(duxFilter);
                        z = false;
                        i2 = -2;
                    }
                    c1234404lX.LIZ(horizontalScrollView);
                    viewGroup.addView(horizontalScrollView);
                    c1234404lX.LIZIZ = new C1234504lY(new ALambdaS888S0100000_4(theaterFilterFragment, 544));
                    i = R.id.c7z;
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
