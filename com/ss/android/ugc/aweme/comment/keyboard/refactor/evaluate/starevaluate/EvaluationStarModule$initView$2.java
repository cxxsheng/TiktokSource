package com.ss.android.ugc.aweme.comment.keyboard.refactor.evaluate.starevaluate;

import X.AbstractC1049740dJZ;
import X.C1049760dJb;
import X.C1055130dSG;
import X.C1063160dfD;
import X.InterfaceC1049520dJD;
import android.content.Context;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.EvaluationContentConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.EvaluationExtraConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.RatingBarConfig;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.evaluate.EvaluationKeyboardHelper;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.evaluate.starevaluate.EvaluationStarModule;
import com.ss.android.ugc.aweme.comment.model.EvaluationContent;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.comment.ui.ViewStubDelegate;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.List;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

@DebugMetadata(c = "com.ss.android.ugc.aweme.comment.keyboard.refactor.evaluate.starevaluate.EvaluationStarModule$initView$2", f = "EvaluationStarModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes18.dex */
public final class EvaluationStarModule$initView$2 extends SuspendLambda implements Function2<C1063160dfD<AbstractC1049740dJZ>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ EvaluationStarModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EvaluationStarModule$initView$2(EvaluationStarModule evaluationStarModule, Continuation<? super EvaluationStarModule$initView$2> continuation) {
        super(2, continuation);
        this.this$0 = evaluationStarModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EvaluationStarModule$initView$2 evaluationStarModule$initView$2 = new EvaluationStarModule$initView$2(this.this$0, continuation);
        evaluationStarModule$initView$2.L$0 = obj;
        return evaluationStarModule$initView$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1063160dfD<AbstractC1049740dJZ> c1063160dfD, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1063160dfD, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v64 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        EvaluationContentConfig evaluationContentConfig;
        boolean z;
        EvaluationContentConfig evaluationContentConfig2;
        RatingBarConfig ratingBarConfig;
        RatingBarWithMinStar ratingBarWithMinStar;
        ViewStubDelegate<LinearLayout> viewStubDelegate;
        RatingBarWithMinStar ratingBarWithMinStar2;
        DuxTextView duxTextView;
        ?? ratingPointDes;
        EvaluationContentConfig evaluationContentConfig3;
        RatingBarConfig ratingBarConfig2;
        C1055130dSG c1055130dSGYd;
        CommentInputParam commentInputParam;
        BravoInputConfig bravoInputConfig;
        EvaluationExtraConfig evaluationExtraConfig;
        EvaluationContent evaluationContent;
        Float score;
        RatingBarWithMinStar ratingBarWithMinStar3;
        EvaluationContentConfig evaluationContentConfig4;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1063160dfD c1063160dfD = (C1063160dfD) this.L$0;
            if (c1063160dfD != null) {
                obj2 = c1063160dfD.LIZ;
            } else {
                obj2 = null;
            }
            if (Intrinsics.areEqual(obj2, C1049760dJb.LIZ)) {
                final EvaluationStarModule evaluationStarModule = this.this$0;
                InputFunctionConfig inputFunctionConfig = evaluationStarModule.e.A;
                if (inputFunctionConfig != null && (evaluationContentConfig = inputFunctionConfig.getEvaluationContentConfig()) != null && evaluationContentConfig.getEnableComponent() == 1) {
                    InputFunctionConfig inputFunctionConfig2 = evaluationStarModule.e.A;
                    if (inputFunctionConfig2 != null && (evaluationContentConfig4 = inputFunctionConfig2.getEvaluationContentConfig()) != null && evaluationContentConfig4.getEnableComponent() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    float f = 1.0f;
                    if (z && (viewStubDelegate = evaluationStarModule.f8984m) != null && !viewStubDelegate.LIZJ) {
                        DuxTextView duxTextView2 = (DuxTextView) viewStubDelegate.LIZLLL(R.id.hy9);
                        evaluationStarModule.n = duxTextView2;
                        if (duxTextView2 != null) {
                            Context context = duxTextView2.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            CommentColorMode commentColorMode = evaluationStarModule.e.g;
                            if (commentColorMode == null) {
                                commentColorMode = CommentColorMode.MODE_LIGHT;
                            }
                            duxTextView2.setTextColor(CommentColorUtil.LIZ(context, R.color.TextPrimary, commentColorMode));
                        }
                        ViewStubDelegate<LinearLayout> viewStubDelegate2 = evaluationStarModule.f8984m;
                        if (viewStubDelegate2 != null) {
                            ratingBarWithMinStar2 = (RatingBarWithMinStar) viewStubDelegate2.LIZLLL(R.id.hy7);
                        } else {
                            ratingBarWithMinStar2 = null;
                        }
                        evaluationStarModule.o = ratingBarWithMinStar2;
                        ViewStubDelegate<LinearLayout> viewStubDelegate3 = evaluationStarModule.f8984m;
                        if (viewStubDelegate3 != null) {
                            duxTextView = (DuxTextView) viewStubDelegate3.LIZLLL(R.id.hy8);
                        } else {
                            duxTextView = null;
                        }
                        evaluationStarModule.p = duxTextView;
                        if (duxTextView != null) {
                            Context context2 = duxTextView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            CommentColorMode commentColorMode2 = evaluationStarModule.e.g;
                            if (commentColorMode2 == null) {
                                commentColorMode2 = CommentColorMode.MODE_LIGHT;
                            }
                            duxTextView.setTextColor(CommentColorUtil.LIZ(context2, R.color.TextPrimary, commentColorMode2));
                        }
                        InterfaceC1049520dJD interfaceC1049520dJD = evaluationStarModule.e.B;
                        if (interfaceC1049520dJD != null && (c1055130dSGYd = interfaceC1049520dJD.yd()) != null && (commentInputParam = c1055130dSGYd.h) != null && (bravoInputConfig = commentInputParam.LJIIJ) != null && (evaluationExtraConfig = bravoInputConfig.getEvaluationExtraConfig()) != null && (evaluationContent = evaluationExtraConfig.getEvaluationContent()) != null && (score = evaluationContent.getScore()) != null) {
                            float fFloatValue = score.floatValue();
                            if (fFloatValue >= 1.0f && (ratingBarWithMinStar3 = evaluationStarModule.o) != null) {
                                ratingBarWithMinStar3.setRating(fFloatValue);
                            }
                        }
                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        InputFunctionConfig inputFunctionConfig3 = evaluationStarModule.e.A;
                        if (inputFunctionConfig3 != null && (evaluationContentConfig3 = inputFunctionConfig3.getEvaluationContentConfig()) != null && (ratingBarConfig2 = evaluationContentConfig3.getRatingBarConfig()) != null) {
                            ratingPointDes = ratingBarConfig2.getRatingPointDes();
                        } else {
                            ratingPointDes = 0;
                        }
                        objectRef.element = ratingPointDes;
                        if (ratingPointDes == 0 || ratingPointDes.size() != 5) {
                            objectRef.element = null;
                        }
                        RatingBarWithMinStar ratingBarWithMinStar4 = evaluationStarModule.o;
                        if (ratingBarWithMinStar4 != null) {
                            ratingBarWithMinStar4.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() { // from class: X.0dUM
                                @Override // android.widget.RatingBar.OnRatingBarChangeListener
                                public final void onRatingChanged(RatingBar ratingBar, float f2, boolean z2) {
                                    DuxTextView duxTextView3;
                                    List<String> list = objectRef.element;
                                    if (list != null) {
                                        EvaluationStarModule evaluationStarModule2 = evaluationStarModule;
                                        int i = (int) (f2 - 0.5f);
                                        if (ArraysKt___ArraysKt.contains(new int[]{0, 1, 2, 3, 4}, i) && (duxTextView3 = evaluationStarModule2.p) != null) {
                                            duxTextView3.setText(list.get(i));
                                        }
                                        if (f2 == 0.0f) {
                                            DuxTextView duxTextView4 = evaluationStarModule2.p;
                                            if (duxTextView4 != null) {
                                                duxTextView4.setText("");
                                            }
                                            DuxTextView duxTextView5 = evaluationStarModule2.p;
                                            if (duxTextView5 != null) {
                                                ViewExtensionFunctionsKt.setMargin(duxTextView5, -1, UnitUtils.dp2px(6), -1, -1);
                                            }
                                        } else {
                                            DuxTextView duxTextView6 = evaluationStarModule2.p;
                                            if (duxTextView6 != null) {
                                                ViewExtensionFunctionsKt.setMargin(duxTextView6, -1, UnitUtils.dp2px(16), -1, UnitUtils.dp2px(12));
                                            }
                                        }
                                    }
                                    C1036380cy1 c1036380cy1 = InterfaceC1036390cy2.k0;
                                    C1055690dTA c1055690dTA = evaluationStarModule.e;
                                    c1036380cy1.getClass();
                                    InterfaceC1036390cy2 interfaceC1036390cy2LIZ = C1036380cy1.LIZ(c1055690dTA);
                                    if (interfaceC1036390cy2LIZ != null) {
                                        interfaceC1036390cy2LIZ.Ru0(true);
                                    }
                                    EvaluationKeyboardHelper.LIZLLL(1, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("score", Float.valueOf(f2))));
                                    if (f2 > 0.0f) {
                                        EvaluationKeyboardHelper.LJ(1, "ratingevent", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("score", Float.valueOf(f2))), evaluationStarModule.e.F);
                                    }
                                    EventBusWrapper.post(new C1051100dLl(14, Float.valueOf(f2)));
                                }
                            });
                        }
                    }
                    ViewStubDelegate<LinearLayout> viewStubDelegate4 = evaluationStarModule.f8984m;
                    if (viewStubDelegate4 != null) {
                        viewStubDelegate4.LJII(0);
                    }
                    InputFunctionConfig inputFunctionConfig4 = evaluationStarModule.e.A;
                    if (inputFunctionConfig4 != null && (evaluationContentConfig2 = inputFunctionConfig4.getEvaluationContentConfig()) != null && (ratingBarConfig = evaluationContentConfig2.getRatingBarConfig()) != null) {
                        DuxTextView duxTextView3 = evaluationStarModule.n;
                        if (duxTextView3 != null) {
                            duxTextView3.setText(ratingBarConfig.getRatingTitle());
                        }
                        if (ratingBarConfig.getRatingDisablePan() && (ratingBarWithMinStar = evaluationStarModule.o) != null) {
                            ratingBarWithMinStar.setCanSlide(true);
                        }
                        RatingBarWithMinStar ratingBarWithMinStar5 = evaluationStarModule.o;
                        if (ratingBarWithMinStar5 != null) {
                            if (!ratingBarConfig.getRatingDisableHalfPoint()) {
                                f = 0.5f;
                            }
                            ratingBarWithMinStar5.setStepSize(f);
                        }
                    }
                } else {
                    ViewStubDelegate<LinearLayout> viewStubDelegate5 = evaluationStarModule.f8984m;
                    if (viewStubDelegate5 != null) {
                        viewStubDelegate5.LJII(8);
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
