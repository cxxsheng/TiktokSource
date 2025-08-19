package com.ss.android.ugc.aweme.comment.keyboard.refactor.evaluate.question;

import X.C1037840d0N;
import X.C1051100dLl;
import X.C1055690dTA;
import X.C1056400dUJ;
import X.C1059310dZ0;
import X.C1059340dZ3;
import X.InterfaceC1058180dXB;
import android.text.Editable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.CommentImageViewWrapper;
import com.ss.android.ugc.aweme.comment.api.bravo.config.EvaluationContentConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.QuestionConfig;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.evaluate.EvaluationKeyboardHelper;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.evaluate.wordcount.CommentWordCountView;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.comment.ui.ViewStubDelegate;
import com.ss.android.ugc.aweme.comment.widget.CommentMentionEditText;
import java.util.ArrayList;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes18.dex */
public final class EvaluationQuestionModule extends BaseCmtInputModule<C1059340dZ3, C1059310dZ0> implements InterfaceC1058180dXB {

    /* renamed from: m, reason: collision with root package name */
    public ViewStubDelegate<LinearLayout> f8982m;
    public CommentMentionEditText n;
    public CommentWordCountView o;
    public TextView p;
    public ViewStubDelegate<LinearLayout> q;
    public final List<CommentImageViewWrapper> r;
    public final C1051100dLl s;

    /* renamed from: t, reason: collision with root package name */
    public final C1051100dLl f8983t;
    public final C1051100dLl u;

    @Override // X.InterfaceC1058180dXB
    public final String getQuestionText() {
        Editable text;
        CommentMentionEditText commentMentionEditText = this.n;
        if (commentMentionEditText != null && (text = commentMentionEditText.getText()) != null) {
            return text.toString();
        }
        return null;
    }

    @Override // X.InterfaceC1058180dXB
    public final boolean qs() {
        EvaluationContentConfig evaluationContentConfig;
        QuestionConfig questionConfig;
        int length;
        Editable text;
        InputFunctionConfig inputFunctionConfig = this.e.A;
        if (inputFunctionConfig == null || (evaluationContentConfig = inputFunctionConfig.getEvaluationContentConfig()) == null || (questionConfig = evaluationContentConfig.getQuestionConfig()) == null) {
            return false;
        }
        CommentMentionEditText commentMentionEditText = this.n;
        if (commentMentionEditText != null && (text = commentMentionEditText.getText()) != null) {
            length = text.length();
        } else {
            length = 0;
        }
        if (length < questionConfig.getQuestionMinCount()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        this.f8982m = C1037840d0N.LIZ(R.id._4rg_res_0x7f0ac768, rootView, false);
        this.a.gl1(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.comment.keyboard.refactor.evaluate.question.EvaluationQuestionModule$initView$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1059340dZ3) obj).LIZ;
            }
        }, new EvaluationQuestionModule$initView$2(this, null));
    }

    public final void LJJIJ(int i) {
        EvaluationKeyboardHelper.LIZLLL(0, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("subEventType", Integer.valueOf(i))));
        EvaluationKeyboardHelper.LJ(0, "titleevent", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("subEventType", Integer.valueOf(i))), this.e.F);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EvaluationQuestionModule(C1055690dTA inputContext, C1059310dZ0 viewModel) {
        super(inputContext, viewModel);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.r = new ArrayList();
        this.s = new C1051100dLl(13, 0);
        this.f8983t = new C1051100dLl(13, 1);
        this.u = new C1051100dLl(13, 2);
        Fragment fragment = inputContext.e;
        if (fragment != null) {
            C1056400dUJ.LIZLLL(InterfaceC1058180dXB.class, this, fragment);
        }
    }
}
