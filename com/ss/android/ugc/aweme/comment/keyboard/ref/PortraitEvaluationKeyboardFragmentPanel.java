package com.ss.android.ugc.aweme.comment.keyboard.ref;

import X.AbstractC1038750d1q;
import X.C1038870d22;
import X.C1038920d27;
import X.C1055690dTA;
import X.C1058230dXG;
import X.InterfaceC374110Ees;
import Y.ACListenerS54S0100000_17;
import Y.ACListenerS61S0100000_24;
import Y.ATListenerS630S0100000_24;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentAudioProductionExp;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.evaluate.EvaluationKeyboardHelper;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.evaluate.question.EvaluationQuestionModule;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.evaluate.starevaluate.EvaluationStarModule;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.evaluate.wordcount.WordCountModule;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.InputBarContentViewModel;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.edit.BaseInputBarEditViewModel;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.edit.EditChangeType;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.widget.CommentMentionEditText;
import com.ss.android.ugc.aweme.common.keyboard.MeasureLinearLayout;
import com.ss.android.ugc.aweme.keyboard.KeyboardFragment;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class PortraitEvaluationKeyboardFragmentPanel extends PortraitCommentKeyboardFragmentPanel {
    public static final C1058230dXG Companion = new Object() { // from class: X.0dXG
    };
    public View backBtn;
    public View scrollView;
    public View titleBar;
    public boolean titleBarVisible;
    public DuxTextView titleView;

    private final void setSwipeCloseKeyboard() {
        GestureDetector gestureDetector = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.0dXD
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (Math.abs(f2) > 500.0f) {
                    this.a.hideKeyBoard();
                    return true;
                }
                return false;
            }
        });
        View view = this.scrollView;
        if (view != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS630S0100000_24(gestureDetector, 12));
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.keyboard.ref.CommentKeyboardFragmentPanel, com.ss.android.ugc.aweme.keyboard.KeyboardFragmentPanel
    public void updateView() {
        String fullPageTitleText;
        InputFunctionConfig inputFunctionConfig;
        super.updateView();
        DuxTextView duxTextView = this.titleView;
        if (duxTextView != null) {
            C1055690dTA inputContext = getInputContext();
            if (inputContext != null && (inputFunctionConfig = inputContext.A) != null) {
                fullPageTitleText = inputFunctionConfig.getFullPageTitleText();
            } else {
                fullPageTitleText = null;
            }
            duxTextView.setText(fullPageTitleText);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.comment.model.EvaluationContent getContent() {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.ref.PortraitEvaluationKeyboardFragmentPanel.getContent():com.ss.android.ugc.aweme.comment.model.EvaluationContent");
    }

    @Override // com.ss.android.ugc.aweme.comment.keyboard.ref.CommentKeyboardFragmentPanel
    public AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>> buildInputRootComponent(final C1055690dTA inputContext) {
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        inputContext.o = true;
        return new AbstractC1038750d1q<C1038870d22, C1038920d27<C1038870d22>>(inputContext) { // from class: X.0dPe
            public final C1055690dTA LJ;

            @Override // X.AbstractC1038750d1q
            public final StateViewModel LJ() {
                return new C1053480dPb(this.LJ);
            }

            @Override // X.AbstractC1038750d1q
            public final List<AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>>> LIZJ() {
                ArrayList arrayList = new ArrayList();
                final C1055690dTA c1055690dTA = this.LJ;
                arrayList.add(new C1037120czD(c1055690dTA));
                arrayList.add(new AbstractC1038750d1q<C961860b1p, InputBarContentViewModel>(c1055690dTA) { // from class: X.0dI7
                    public final C1055690dTA LJ;

                    @Override // X.AbstractC1038750d1q
                    public final StateViewModel LJ() {
                        return new InputBarContentViewModel(this.LJ, new C961860b1p(false, 0, 7));
                    }

                    @Override // X.AbstractC1038750d1q
                    public final List<AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>>> LIZJ() {
                        ArrayList arrayList2 = new ArrayList();
                        final C1055690dTA c1055690dTA2 = this.LJ;
                        arrayList2.add(new AbstractC1038750d1q<C1063740dg9, BaseInputBarEditViewModel>(c1055690dTA2) { // from class: X.0dg6
                            public final C1055690dTA LJ;

                            @Override // X.AbstractC1038750d1q
                            public final StateViewModel LJ() {
                                return new BaseInputBarEditViewModel(this.LJ, new C1063740dg9(null, null, null, null, false, null, null, 0, 254)) { // from class: X.0dUh
                                    public final C1051100dLl n;
                                    public final C1051100dLl o;
                                    public final C1051100dLl p;
                                    public int q;

                                    @Override // com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.edit.BaseInputBarEditViewModel
                                    public final void ml1(Editable editable) {
                                        Integer numValueOf;
                                        if (editable != null) {
                                            numValueOf = Integer.valueOf(editable.length());
                                        } else {
                                            numValueOf = null;
                                        }
                                        int iLJI = C0G0D.LJI(numValueOf);
                                        this.q = iLJI;
                                        ql1(1, iLJI);
                                        EventBusWrapper.post(this.o);
                                    }

                                    @Override // com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.edit.BaseInputBarEditViewModel, com.ss.android.ugc.aweme.arch.logic.StateViewModel
                                    public final void cl1(C08TW event) {
                                        Intrinsics.checkNotNullParameter(event, "event");
                                        super.cl1(event);
                                        if (event instanceof C2164308Te) {
                                            if (((C2164308Te) event).LIZIZ) {
                                                ql1(0, this.q);
                                                EventBusWrapper.post(this.n);
                                            } else {
                                                ql1(2, this.q);
                                                EventBusWrapper.post(this.p);
                                            }
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(inputContext, initialState);
                                        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
                                        Intrinsics.checkNotNullParameter(initialState, "initialState");
                                        this.n = new C1051100dLl(15, 0);
                                        this.o = new C1051100dLl(15, 1);
                                        this.p = new C1051100dLl(15, 2);
                                    }

                                    public final void ql1(int i, int i2) {
                                        EvaluationKeyboardHelper.LIZLLL(2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("subEventType", Integer.valueOf(i))));
                                        EvaluationKeyboardHelper.LJ(2, "textevent", MapsKt__MapsKt.mapOf(TuplesKt.to("subEventType", Integer.valueOf(i)), TuplesKt.to("count", Integer.valueOf(i2))), this.g.F);
                                    }
                                };
                            }

                            {
                                Intrinsics.checkNotNullParameter(c1055690dTA2, "inputContext");
                                this.LJ = c1055690dTA2;
                            }

                            @Override // X.AbstractC1038750d1q
                            public final UIModule LIZLLL(StateViewModel stateViewModel) {
                                final BaseInputBarEditViewModel viewModel = (BaseInputBarEditViewModel) stateViewModel;
                                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                                final C1055690dTA c1055690dTA3 = this.LJ;
                                return new AbstractC1063770dgC(c1055690dTA3, viewModel) { // from class: X.0dgE
                                    public final int r;

                                    @Override // X.AbstractC1063770dgC
                                    public final void LJJIJIIJI() {
                                        super.LJJIJIIJI();
                                        CommentMentionEditText commentMentionEditText = this.f2883m;
                                        if (commentMentionEditText != null) {
                                            commentMentionEditText.setMaxLines(this.r);
                                        }
                                        CommentMentionEditText commentMentionEditText2 = this.f2883m;
                                        if (commentMentionEditText2 != null) {
                                            commentMentionEditText2.requestLayout();
                                        }
                                    }

                                    @Override // X.AbstractC1063770dgC, X.AbstractC1063780dgD
                                    public final void LJJIJ() {
                                        ConstraintHelper constraintHelper;
                                        super.LJJIJ();
                                        CommentMentionEditText commentMentionEditText = this.f2883m;
                                        if (commentMentionEditText != null) {
                                            TimonTransmit.android_view_View_post(commentMentionEditText, new Runnable() { // from class: X.0dgP
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    final C1063790dgE c1063790dgE = this.a;
                                                    CommentMentionEditText commentMentionEditText2 = c1063790dgE.f2883m;
                                                    if (commentMentionEditText2 != null) {
                                                        commentMentionEditText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0dg5
                                                            @Override // android.view.View.OnFocusChangeListener
                                                            public final void onFocusChange(View view, boolean z) {
                                                                C1063790dgE c1063790dgE2 = c1063790dgE;
                                                                Intrinsics.checkNotNull(view);
                                                                c1063790dgE2.v6(new C2164308Te(view, z));
                                                            }
                                                        });
                                                    }
                                                }
                                            });
                                        }
                                        CommentMentionEditText commentMentionEditText2 = this.f2883m;
                                        if (commentMentionEditText2 != null) {
                                            Context context = commentMentionEditText2.getContext();
                                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                            CommentColorMode commentColorMode = this.e.g;
                                            if (commentColorMode == null) {
                                                commentColorMode = CommentColorMode.MODE_LIGHT;
                                            }
                                            commentMentionEditText2.setHintTextColor(CommentColorUtil.LIZ(context, R.color.__res_0x7f060187, commentColorMode));
                                            Context context2 = commentMentionEditText2.getContext();
                                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                            CommentColorMode commentColorMode2 = this.e.g;
                                            if (commentColorMode2 == null) {
                                                commentColorMode2 = CommentColorMode.MODE_LIGHT;
                                            }
                                            commentMentionEditText2.setTextColor(CommentColorUtil.LIZ(context2, R.color.TextPrimary, commentColorMode2));
                                        }
                                        CommentMentionEditText commentMentionEditText3 = this.f2883m;
                                        if (commentMentionEditText3 != null) {
                                            commentMentionEditText3.setPadding(DuxUnitExtensionKt.dp2px(4), 0, DuxUnitExtensionKt.dp2px(4), 0);
                                        }
                                        CommentMentionEditText commentMentionEditText4 = this.f2883m;
                                        if (commentMentionEditText4 != null) {
                                            commentMentionEditText4.setVerticalScrollBarEnabled(false);
                                        }
                                        View view = this.d;
                                        if (view != null && (constraintHelper = (ConstraintHelper) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jyb)) != null) {
                                            constraintHelper.setReferencedIds(new int[]{R.id._4rn_res_0x7f0ac76f, R.id.u51, R.id.jn7, R.id._4q__res_0x7f0ac760, R.id.hrk, R.id._4rt_res_0x7f0ac775, R.id._4ru_res_0x7f0ac776});
                                        }
                                        ViewGroup viewGroup = this.q;
                                        if (viewGroup != null) {
                                            viewGroup.setBackground(null);
                                        }
                                        ViewGroup viewGroup2 = this.q;
                                        if (viewGroup2 != null) {
                                            viewGroup2.setPadding(0, 0, 0, 0);
                                        }
                                    }

                                    @Override // X.AbstractC1063770dgC, X.AbstractC1063780dgD, android.text.TextWatcher
                                    public final void afterTextChanged(Editable editable) {
                                        super.afterTextChanged(editable);
                                        v6(new C2309108uU(editable));
                                    }

                                    @Override // com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule, X.InterfaceC1038770d1s
                                    public final void JU(InterfaceC374110Ees interfaceC374110Ees) {
                                        CommentMentionEditText commentMentionEditText;
                                        CommentMentionEditText commentMentionEditText2;
                                        CommentMentionEditText commentMentionEditText3;
                                        EditChangeType editChangeType;
                                        Editable editableText;
                                        CommentMentionEditText commentMentionEditText4;
                                        Editable editableText2;
                                        CommentMentionEditText commentMentionEditText5;
                                        C1063740dg9 s = (C1063740dg9) interfaceC374110Ees;
                                        Intrinsics.checkNotNullParameter(s, "s");
                                        CharSequence charSequence = s.LIZ;
                                        if (charSequence != null && (commentMentionEditText5 = this.f2883m) != null) {
                                            commentMentionEditText5.setHint(charSequence);
                                        }
                                        C1063820dgH c1063820dgH = s.LIZIZ;
                                        if (c1063820dgH != null && (editChangeType = c1063820dgH.LIZ) != null) {
                                            int i = C1063880dgN.LIZ[editChangeType.ordinal()];
                                            if (i != 1) {
                                                if (i != 2) {
                                                    if (i == 3 && (commentMentionEditText4 = this.f2883m) != null && (editableText2 = commentMentionEditText4.getEditableText()) != null) {
                                                        C1063820dgH c1063820dgH2 = s.LIZIZ;
                                                        editableText2.insert(c1063820dgH2.LIZIZ, c1063820dgH2.LIZLLL);
                                                    }
                                                } else {
                                                    CommentMentionEditText commentMentionEditText6 = this.f2883m;
                                                    if (commentMentionEditText6 != null && (editableText = commentMentionEditText6.getEditableText()) != null) {
                                                        C1063820dgH c1063820dgH3 = s.LIZIZ;
                                                        editableText.replace(c1063820dgH3.LIZIZ, c1063820dgH3.LIZJ, c1063820dgH3.LIZLLL);
                                                    }
                                                }
                                            } else {
                                                CommentMentionEditText commentMentionEditText7 = this.f2883m;
                                                if (commentMentionEditText7 != null) {
                                                    commentMentionEditText7.setText(s.LIZIZ.LIZLLL);
                                                }
                                            }
                                        }
                                        C1063750dgA c1063750dgA = s.LIZJ;
                                        if (c1063750dgA != null && c1063750dgA.LIZ && (commentMentionEditText3 = this.f2883m) != null) {
                                            commentMentionEditText3.setTextExtraList(c1063750dgA.LIZIZ);
                                        }
                                        if (s.LJ && (commentMentionEditText2 = this.f2883m) != null) {
                                            C1049320dIt.LIZIZ(this.f2883m, commentMentionEditText2.getMentionTextColor());
                                        }
                                        C1063850dgK c1063850dgK = s.LIZLLL;
                                        if (c1063850dgK != null && (commentMentionEditText = this.f2883m) != null) {
                                            C1044620dBJ.LJJJJZI(commentMentionEditText, c1063850dgK.LIZ, c1063850dgK.LIZIZ, c1063850dgK.LIZJ, c1063850dgK.LIZLLL, c1063850dgK.LJ, c1063850dgK.LJFF);
                                        }
                                        Integer num = s.LJI;
                                        if (num != null) {
                                            int iIntValue = num.intValue();
                                            CommentMentionEditText commentMentionEditText8 = this.f2883m;
                                            if (commentMentionEditText8 != null) {
                                                commentMentionEditText8.setHeight(iIntValue);
                                            }
                                        }
                                        Integer num2 = s.LJFF;
                                        if (num2 != null) {
                                            int iIntValue2 = num2.intValue();
                                            CommentMentionEditText commentMentionEditText9 = this.f2883m;
                                            if (commentMentionEditText9 != null) {
                                                commentMentionEditText9.setMinLines(iIntValue2);
                                            }
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(c1055690dTA3, viewModel);
                                        Intrinsics.checkNotNullParameter(c1055690dTA3, "inputContext");
                                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                                        this.r = UserPublishActiveness.INVALID_VALUE;
                                    }
                                };
                            }
                        });
                        arrayList2.add(new C1060380daj(this.LJ));
                        return arrayList2;
                    }

                    {
                        Intrinsics.checkNotNullParameter(c1055690dTA, "inputContext");
                        this.LJ = c1055690dTA;
                    }

                    @Override // X.AbstractC1038750d1q
                    public final UIModule LIZLLL(StateViewModel stateViewModel) {
                        InputBarContentViewModel viewModel = (InputBarContentViewModel) stateViewModel;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new C1048810dI4(this.LJ, viewModel);
                    }
                });
                arrayList.add(new C1063280dfP(c1055690dTA));
                arrayList.add(new C1060180daP(c1055690dTA));
                arrayList.add(new AbstractC1038750d1q<C1056460dUP, C1056450dUO>(c1055690dTA) { // from class: X.0dUN
                    public final C1055690dTA LJ;

                    @Override // X.AbstractC1038750d1q
                    public final StateViewModel LJ() {
                        return new StateViewModel<C1056460dUP>(this.LJ, new C1056460dUP(null)) { // from class: X.0dUO
                            @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
                            public final void cl1(C08TW event) {
                                Intrinsics.checkNotNullParameter(event, "event");
                                if (event instanceof C1049730dJY) {
                                    ll1(new ALambdaS908S0100000_24((AbstractC1049740dJZ) event, 215));
                                } else {
                                    if (!(event instanceof C1049760dJb)) {
                                        return;
                                    }
                                    ll1(new ALambdaS908S0100000_24((AbstractC1049740dJZ) event, 215));
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(initialState);
                                Intrinsics.checkNotNullParameter(inputContext, "inputContext");
                                Intrinsics.checkNotNullParameter(initialState, "initialState");
                            }
                        };
                    }

                    {
                        Intrinsics.checkNotNullParameter(c1055690dTA, "inputContext");
                        this.LJ = c1055690dTA;
                    }

                    @Override // X.AbstractC1038750d1q
                    public final UIModule LIZLLL(StateViewModel stateViewModel) {
                        C1056450dUO viewModel = (C1056450dUO) stateViewModel;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new EvaluationStarModule(this.LJ, viewModel);
                    }
                });
                arrayList.add(new AbstractC1038750d1q<C1059340dZ3, C1059310dZ0>(c1055690dTA) { // from class: X.0dYz
                    public final C1055690dTA LJ;

                    @Override // X.AbstractC1038750d1q
                    public final StateViewModel LJ() {
                        final C1055690dTA c1055690dTA2 = this.LJ;
                        final C1059340dZ3 c1059340dZ3 = new C1059340dZ3(null);
                        return new StateViewModel<C1059340dZ3>(c1055690dTA2, c1059340dZ3) { // from class: X.0dZ0
                            @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
                            public final void cl1(C08TW event) {
                                Intrinsics.checkNotNullParameter(event, "event");
                                if (event instanceof C1049730dJY) {
                                    ll1(new ALambdaS908S0100000_24((AbstractC1049740dJZ) event, 214));
                                } else {
                                    if (!(event instanceof C1049760dJb)) {
                                        return;
                                    }
                                    ll1(new ALambdaS908S0100000_24((AbstractC1049740dJZ) event, 214));
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(c1059340dZ3);
                                Intrinsics.checkNotNullParameter(c1055690dTA2, "inputContext");
                                Intrinsics.checkNotNullParameter(c1059340dZ3, "initialState");
                            }
                        };
                    }

                    {
                        Intrinsics.checkNotNullParameter(c1055690dTA, "inputContext");
                        this.LJ = c1055690dTA;
                    }

                    @Override // X.AbstractC1038750d1q
                    public final UIModule LIZLLL(StateViewModel stateViewModel) {
                        C1059310dZ0 viewModel = (C1059310dZ0) stateViewModel;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new EvaluationQuestionModule(this.LJ, viewModel);
                    }
                });
                arrayList.add(new AbstractC1038750d1q<C1059350dZ4, C1059330dZ2>(c1055690dTA) { // from class: X.0dZ1
                    public final C1055690dTA LJ;

                    @Override // X.AbstractC1038750d1q
                    public final StateViewModel LJ() {
                        return new StateViewModel<C1059350dZ4>(this.LJ, new C1059350dZ4(null)) { // from class: X.0dZ2
                            @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
                            public final void cl1(C08TW event) {
                                Intrinsics.checkNotNullParameter(event, "event");
                                if (event instanceof C1049730dJY) {
                                    ll1(new ALambdaS908S0100000_24((AbstractC1049740dJZ) event, 216));
                                } else {
                                    if (!(event instanceof C1049760dJb)) {
                                        return;
                                    }
                                    ll1(new ALambdaS908S0100000_24((AbstractC1049740dJZ) event, 216));
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(initialState);
                                Intrinsics.checkNotNullParameter(inputContext, "inputContext");
                                Intrinsics.checkNotNullParameter(initialState, "initialState");
                            }
                        };
                    }

                    {
                        Intrinsics.checkNotNullParameter(c1055690dTA, "inputContext");
                        this.LJ = c1055690dTA;
                    }

                    @Override // X.AbstractC1038750d1q
                    public final UIModule LIZLLL(StateViewModel stateViewModel) {
                        C1059330dZ2 viewModel = (C1059330dZ2) stateViewModel;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new WordCountModule(this.LJ, viewModel);
                    }
                });
                arrayList.add(new C1059480dZH(c1055690dTA));
                arrayList.add(new C1061040dbn(c1055690dTA));
                arrayList.add(new C1062720deV(c1055690dTA));
                arrayList.add(new C1048730dHw(c1055690dTA));
                arrayList.add(new C1049490dJA(c1055690dTA));
                arrayList.add(new C1049290dIq(c1055690dTA));
                arrayList.add(new C1056570dUa(c1055690dTA));
                arrayList.add(new C1055890dTU(c1055690dTA));
                arrayList.add(new C1049450dJ6(c1055690dTA));
                C1049050dIS c1049050dISLJII = C1093580eSH.LIZIZ.LIZJ().LJII();
                if ((c1049050dISLJII instanceof AbstractC1038750d1q) && c1049050dISLJII != null) {
                    arrayList.add(c1049050dISLJII);
                }
                if (!C1059240dYt.LIZ() && ((Boolean) CommentAudioProductionExp.LIZ.getValue()).booleanValue()) {
                    arrayList.add(new C1053470dPa(c1055690dTA));
                    arrayList.add(new C1063250dfM(c1055690dTA));
                    arrayList.add(new C1063080df5(c1055690dTA));
                }
                InputFunctionConfig inputFunctionConfig = this.LJ.A;
                if (inputFunctionConfig != null && inputFunctionConfig.isMultiImageDisabled()) {
                    return arrayList;
                }
                arrayList.add(new C1037260czR(c1055690dTA));
                return arrayList;
            }

            {
                Intrinsics.checkNotNullParameter(inputContext, "inputContext");
                this.LJ = inputContext;
            }

            @Override // X.AbstractC1038750d1q
            public final UIModule LIZLLL(StateViewModel viewModel) {
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                return new C1039080d2N(C1038870d22.LIZ, viewModel);
            }
        };
    }

    public final void setTitleBarVisible(boolean z) {
        int i;
        this.titleBarVisible = z;
        View view = this.titleBar;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortraitEvaluationKeyboardFragmentPanel(KeyboardFragment fragment, FragmentActivity fragmentActivity) {
        super(fragment, fragmentActivity);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.titleBarVisible = true;
    }

    @Override // com.ss.android.ugc.aweme.comment.keyboard.ref.PortraitCommentKeyboardFragmentPanel, com.ss.android.ugc.aweme.comment.keyboard.ref.CommentKeyboardFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onViewCreated(View view, Bundle bundle) {
        CommentColorMode commentColorMode;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ssn);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1055690dTA inputContext = getInputContext();
        if (inputContext == null || (commentColorMode = inputContext.g) == null) {
            commentColorMode = CommentColorMode.MODE_LIGHT;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(CommentColorUtil.LIZ(context, R.color.BGPrimary, commentColorMode));
        this.titleBar = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hy_);
        this.titleView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v02);
        this.backBtn = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hy__res_0x7f0a3742);
        this.scrollView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hzi);
        MeasureLinearLayout mOutWrapper = getMOutWrapper();
        if (mOutWrapper != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mOutWrapper, new ACListenerS61S0100000_24(this, 50));
        }
        View view2 = this.backBtn;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS54S0100000_17(this, 4));
        }
        setSwipeCloseKeyboard();
        setTitleBarVisible(this.titleBarVisible);
    }
}
