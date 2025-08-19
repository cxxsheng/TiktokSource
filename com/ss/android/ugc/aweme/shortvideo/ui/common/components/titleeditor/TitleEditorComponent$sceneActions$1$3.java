package com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor;

import X.C2274291DtI;
import X.InterfaceC529360Kih;
import X.InterfaceC758950Tj8;
import android.app.Activity;
import android.text.Editable;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.expand.TitleMobUtils;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.view.HashTagMentionEditText;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public /* synthetic */ class TitleEditorComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public TitleEditorComponent$sceneActions$1$3(Object obj) {
        super(0, obj, TitleEditorComponent.class, "onTitleTemplateClick", "onTitleTemplateClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Editable text;
        final TitleEditorComponent titleEditorComponent = (TitleEditorComponent) this.receiver;
        if (titleEditorComponent.f12611J.getValue().booleanValue() && titleEditorComponent.O0().LIZIZ()) {
            CreativeStyleToastFactory.LIZLLL(C2274291DtI.LJ(titleEditorComponent), C2274291DtI.LJ(titleEditorComponent).getString(R.string.__res_0x7f112c20), CreativeStyleToastFactory.ToastScene.PUBLISH);
            return;
        }
        final HashTagMentionEditText hashTagMentionEditTextLLJJJIL = titleEditorComponent.V0().LLJJJIL();
        if (hashTagMentionEditTextLLJJJIL.getSelectionStart() < hashTagMentionEditTextLLJJJIL.getSelectionEnd() || (text = hashTagMentionEditTextLLJJJIL.getText()) == null) {
            return;
        }
        TitleMobUtils.LIZLLL(titleEditorComponent.Q0());
        if (text.length() >= titleEditorComponent.s.getFirst().intValue()) {
            Activity activityLJ = C2274291DtI.LJ(titleEditorComponent);
            String second = titleEditorComponent.s.getSecond();
            if (second.length() == 0) {
                second = C2274291DtI.LJ(titleEditorComponent).getString(R.string.__res_0x7f117ac2, titleEditorComponent.s.getFirst());
                Intrinsics.checkNotNullExpressionValue(second, "getString(...)");
            }
            CreativeStyleToastFactory.LIZLLL(activityLJ, second, CreativeStyleToastFactory.ToastScene.PUBLISH);
            return;
        }
        hashTagMentionEditTextLLJJJIL.requestFocus();
        if (titleEditorComponent.O0().LIZIZ()) {
            T value = titleEditorComponent.i01().getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            titleEditorComponent.v = ((Boolean) value).booleanValue();
            titleEditorComponent.O0().LIZ(new InterfaceC758950Tj8() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorComponent$onTitleTemplateClick$2
                @Override // X.InterfaceC758950Tj8
                public final void onKeyboardShow(int i) {
                }

                @Override // X.InterfaceC758950Tj8
                public final void LJII(int i) {
                    titleEditorComponent.O0().LIZJ(this);
                    HashTagMentionEditText hashTagMentionEditText = hashTagMentionEditTextLLJJJIL;
                    final TitleEditorComponent titleEditorComponent2 = titleEditorComponent;
                    TimonTransmit.android_view_View_post(hashTagMentionEditText, new Runnable() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorComponent$onTitleTemplateClick$2$onKeyboardHide$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceC529360Kih interfaceC529360KihT0 = titleEditorComponent2.T0();
                            if (interfaceC529360KihT0 != null) {
                                interfaceC529360KihT0.NB0(new ALambdaS902S0100000_18(titleEditorComponent2, 301));
                            }
                        }
                    });
                }
            });
            titleEditorComponent.setState(AFLambdaS375S0000000_18.get$arr$(125));
            return;
        }
        InterfaceC529360Kih interfaceC529360KihT0 = titleEditorComponent.T0();
        if (interfaceC529360KihT0 == null) {
            return;
        }
        interfaceC529360KihT0.NB0(new ALambdaS902S0100000_18(titleEditorComponent, 302));
    }
}
