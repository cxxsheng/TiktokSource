package com.ss.android.ugc.aweme.searcharticle.detail.presenter;

import X.AbstractC2377509De;
import X.C1068460dnl;
import X.C511170JuS;
import X.C817760Vvn;
import X.InterfaceC1056080dTn;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.searcharticle.detail.utils.CmtInputManagerUtil;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import java.lang.ref.SoftReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ArticleBottomCmtInputPresenter extends AbstractC2377509De {
    public MentionEditText b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 707));

    @Override // X.AbstractC2377409Dd, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
    }

    @Override // X.AbstractC2377409Dd
    public final void U() {
        MentionEditText mentionEditText = (MentionEditText) T(R.id.a4m);
        this.b = mentionEditText;
        MentionEditText mentionEditText2 = null;
        if (mentionEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mentionEditText");
            mentionEditText = null;
        }
        mentionEditText.setMentionTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mentionEditText.getContext(), R.color.TextPrimary));
        mentionEditText.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mentionEditText.getContext(), R.color.TextPrimary));
        mentionEditText.setHintTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mentionEditText.getContext(), R.color.__res_0x7f060198));
        MentionEditText mentionEditText3 = this.b;
        if (mentionEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mentionEditText");
        } else {
            mentionEditText2 = mentionEditText3;
        }
        mentionEditText2.setHint(C817760Vvn.LJFF(R.string.__res_0x7f1154de));
        ((C1068460dnl) this.c.getValue()).i.LIZLLL(getFragment(), new C511170JuS(new Function1<SoftReference<InterfaceC1056080dTn>, Unit>() { // from class: com.ss.android.ugc.aweme.searcharticle.detail.presenter.ArticleBottomCmtInputPresenter$initView$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SoftReference<InterfaceC1056080dTn> softReference) {
                SoftReference<InterfaceC1056080dTn> it = softReference;
                Intrinsics.checkNotNullParameter(it, "it");
                final ArticleBottomCmtInputPresenter articleBottomCmtInputPresenter = this.this$0;
                InterfaceC1056080dTn interfaceC1056080dTn = it.get();
                articleBottomCmtInputPresenter.getClass();
                ICommentInputManager iCommentInputManagerLIZ = CmtInputManagerUtil.LIZ(articleBottomCmtInputPresenter.getQContext(), interfaceC1056080dTn);
                if (iCommentInputManagerLIZ != null) {
                    MentionEditText mentionEditText4 = articleBottomCmtInputPresenter.b;
                    if (mentionEditText4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mentionEditText");
                        mentionEditText4 = null;
                    }
                    iCommentInputManagerLIZ.LJIIJ(mentionEditText4, "commentInputManager_edit");
                    iCommentInputManagerLIZ.LJIIJJI("commentInputManager_edit");
                }
                MentionEditText mentionEditText5 = articleBottomCmtInputPresenter.b;
                if (mentionEditText5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mentionEditText");
                    mentionEditText5 = null;
                }
                mentionEditText5.setKeyListener(null);
                mentionEditText5.setEllipsize(TextUtils.TruncateAt.END);
                mentionEditText5.addTextChangedListener(new TextWatcher() { // from class: X.0dnF
                    @Override // android.text.TextWatcher
                    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    }

                    @Override // android.text.TextWatcher
                    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    }

                    @Override // android.text.TextWatcher
                    public final void afterTextChanged(Editable editable) {
                        if (editable == null) {
                            return;
                        }
                        C1068460dnl c1068460dnl = (C1068460dnl) articleBottomCmtInputPresenter.c.getValue();
                        c1068460dnl.getClass();
                        c1068460dnl.j.setValue(editable);
                    }
                });
                return Unit.INSTANCE;
            }
        }));
        ((C1068460dnl) this.c.getValue()).k.LJFF(getFragment(), new C511170JuS(new ALambdaS908S0100000_24(this, 619)));
    }
}
