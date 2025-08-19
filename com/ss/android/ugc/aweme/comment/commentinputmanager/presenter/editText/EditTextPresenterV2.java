package com.ss.android.ugc.aweme.comment.commentinputmanager.presenter.editText;

import X.AbstractC1053660dPt;
import X.AbstractC1055340dSb;
import X.AbstractC1055540dSv;
import X.C08CP;
import X.C08HA;
import X.C1052020dNF;
import X.C1055130dSG;
import X.C1055410dSi;
import X.C1055440dSl;
import X.C556160Lkp;
import X.InterfaceC1051000dLb;
import X.InterfaceC1054340dQz;
import X.InterfaceC1055400dSh;
import X.InterfaceC1055490dSq;
import X.InterfaceC1055610dT2;
import X.InterfaceC1055630dT4;
import X.InterfaceC1055780dTJ;
import Y.ACListenerS40S0100000_2;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.ss.android.ugc.aweme.comment.commentinputmanager.presenter.editText.EditTextPresenterV2;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.input.TransformerType;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import com.ss.android.ugc.aweme.comment.param.HintConfig;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.OnKeyBoardService;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV5;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class EditTextPresenterV2 extends AbstractC1055340dSb implements InterfaceC1055780dTJ {
    public MentionEditText i;
    public C1055410dSi j;
    public final Lazy k;
    public final Lazy l;

    @Override // X.InterfaceC1055490dSq
    public final EditText getEditText() {
        return LJIIL();
    }

    public final MentionEditText LJIIL() {
        MentionEditText mentionEditText;
        if (this.i == null) {
            View view = this.h;
            if (view instanceof MentionEditText) {
                mentionEditText = (MentionEditText) view;
            } else {
                mentionEditText = null;
            }
            this.i = mentionEditText;
        }
        return this.i;
    }

    @Override // X.AbstractC1055520dSt
    public final void onDestroy() {
        InterfaceC1055400dSh interfaceC1055400dSh;
        C1055410dSi c1055410dSi = this.j;
        if (c1055410dSi != null && (interfaceC1055400dSh = this.c.C) != null) {
            interfaceC1055400dSh.hy(c1055410dSi);
        }
        InterfaceC1055610dT2 interfaceC1055610dT2LJIIIZ = LJIIIZ();
        if (interfaceC1055610dT2LJIIIZ != null) {
            interfaceC1055610dT2LJIIIZ.Jl(this);
        }
        if (ViewLeakFixV5.LIZ()) {
            C556160Lkp.LIZ.LIZIZ((Observer) this.l.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0dSi, com.ss.android.ugc.aweme.comment.services.OnKeyBoardService] */
    @Override // X.AbstractC1055280dSV
    public final void LIZJ() {
        CharSequence charSequenceFy0;
        ?? r1 = new OnKeyBoardService() { // from class: X.0dSi
            @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
            public final void LIZLLL(Boolean bool, CommentMobParameters commentMobParameters) {
                CharSequence charSequenceFy02;
                if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    EditTextPresenterV2 editTextPresenterV2 = this.LIZ;
                    InterfaceC1055630dT4 interfaceC1055630dT4 = editTextPresenterV2.c.A;
                    if (interfaceC1055630dT4 != null) {
                        charSequenceFy02 = interfaceC1055630dT4.fy0(true);
                    } else {
                        charSequenceFy02 = null;
                    }
                    editTextPresenterV2.DY(charSequenceFy02);
                }
            }
        };
        this.j = r1;
        InterfaceC1055400dSh interfaceC1055400dSh = this.c.C;
        if (interfaceC1055400dSh != 0) {
            interfaceC1055400dSh.PL0(r1);
        }
        MentionEditText mentionEditTextLJIIL = LJIIL();
        if (mentionEditTextLJIIL != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mentionEditTextLJIIL, new ACListenerS40S0100000_2(this, 1614));
            mentionEditTextLJIIL.setFocusable(false);
            mentionEditTextLJIIL.setFocusableInTouchMode(false);
            mentionEditTextLJIIL.setInputType(0);
            LJIILIIL(mentionEditTextLJIIL);
        }
        CommentRoot<?> commentRootLJIIJJI = this.c.LJIIJJI();
        if (commentRootLJIIJJI != null && C1052020dNF.LJIILJJIL(commentRootLJIIJJI)) {
            C556160Lkp.LIZ.LJJJ(C08CP.LIZ(new ALambdaS904S0100000_20(this, 111)), (Observer) this.l.getValue());
        }
        InterfaceC1055630dT4 interfaceC1055630dT4 = this.c.A;
        if (interfaceC1055630dT4 != null) {
            charSequenceFy0 = interfaceC1055630dT4.fy0(true);
        } else {
            charSequenceFy0 = null;
        }
        DY(charSequenceFy0);
    }

    public final String LJIIJ() {
        String str;
        Comment commentLJIIJ;
        String cid;
        InterfaceC1054340dQz interfaceC1054340dQz = this.c.i;
        if (interfaceC1054340dQz != null && interfaceC1054340dQz.LJIIL()) {
            return "multi_reply";
        }
        CommentRoot<?> commentRootLJIIJJI = this.c.LJIIJJI();
        if (commentRootLJIIJJI != null) {
            str = commentRootLJIIJJI.LIZIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "1201") && ((commentLJIIJ = this.c.LJIIJ()) == null || (cid = commentLJIIJ.getCid()) == null || cid.length() == 0)) {
            return String.valueOf(this.c.LJII());
        }
        Comment commentLJIIJ2 = this.c.LJIIJ();
        if (commentLJIIJ2 == null) {
            return null;
        }
        return commentLJIIJ2.getCid();
    }

    @Override // X.InterfaceC1055490dSq
    public final void O7(boolean z) {
        MentionEditText mentionEditTextLJIIL = LJIIL();
        if (mentionEditTextLJIIL != null) {
            mentionEditTextLJIIL.setHandlingMentionHint(z);
        }
    }

    @Override // X.InterfaceC1055490dSq
    public final void DY(CharSequence charSequence) {
        CommentInputParam commentInputParam;
        HintConfig hintConfig;
        MentionEditText mentionEditTextLJIIL;
        if (LJIIL() != null && (commentInputParam = this.c.h) != null && (hintConfig = commentInputParam.LJI) != null && hintConfig.LIZ && (mentionEditTextLJIIL = LJIIL()) != null) {
            mentionEditTextLJIIL.setHint(charSequence);
        }
    }

    public final void LJIILIIL(MentionEditText mentionEditText) {
        if (mentionEditText != null && ((AbstractC1053660dPt) this.a).f) {
            if (mentionEditText.getText() != null) {
                Editable text = mentionEditText.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                if (text.length() > 0) {
                    mentionEditText.setEllipsize(null);
                    return;
                }
            }
            mentionEditText.setEllipsize(TextUtils.TruncateAt.END);
        }
    }

    @Override // X.InterfaceC1055490dSq
    public final void u4(InputContent inputContent) {
        InterfaceC1055610dT2 interfaceC1055610dT2LJIIIZ;
        if (LJIIIZ() != null && this.c.LJII() != null) {
            String strLJIIJ = LJIIJ();
            if (inputContent != null && !inputContent.LIZJ() && (interfaceC1055610dT2LJIIIZ = LJIIIZ()) != null) {
                interfaceC1055610dT2LJIIIZ.DR0(inputContent, this.c.LJII(), strLJIIJ);
            }
        }
    }

    @Override // X.AbstractC1055280dSV
    /* renamed from: LJ */
    public final void LIZLLL(C1055440dSl viewProvider) {
        MentionEditText mentionEditTextLJIIL;
        TransformerType transformerType;
        Intrinsics.checkNotNullParameter(viewProvider, "viewProvider");
        View viewLIZ = viewProvider.LIZ(this.b);
        this.h = viewLIZ;
        CommentInputParam commentInputParam = this.c.h;
        InterfaceC1051000dLb interfaceC1051000dLb = null;
        final MentionEditText mentionEditText = null;
        interfaceC1051000dLb = null;
        interfaceC1051000dLb = null;
        if (commentInputParam != null && (transformerType = commentInputParam.LJIILLIIL) != null && C08HA.LIZ[transformerType.ordinal()] == 1) {
            if (viewLIZ instanceof MentionEditText) {
                mentionEditText = (MentionEditText) viewLIZ;
            }
            interfaceC1051000dLb = new InterfaceC1051000dLb(mentionEditText) { // from class: X.0dLP
                public final MentionEditText LIZ;

                {
                    this.LIZ = mentionEditText;
                }

                /* JADX WARN: Removed duplicated region for block: B:56:0x00b2  */
                /* JADX WARN: Removed duplicated region for block: B:57:0x00b5  */
                @Override // X.InterfaceC1051000dLb
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(com.ss.android.ugc.aweme.comment.input.InputContent r11) {
                    /*
                        r10 = this;
                        com.ss.android.ugc.aweme.social.at.MentionEditText r5 = r10.LIZ
                        if (r5 == 0) goto L68
                        r7 = 1
                        r4 = 0
                        if (r11 == 0) goto Lba
                        boolean r0 = r11.LIZJ()
                        if (r0 != 0) goto Lba
                        r0 = 1
                    Lf:
                        java.lang.String r6 = ""
                        if (r0 == 0) goto Lbd
                        int r0 = r5.getMentionTextColor()
                        java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
                        android.text.Editable r0 = r11.LIZ
                        if (r0 != 0) goto L20
                        r0 = r6
                    L20:
                        r5.setText(r0)
                        boolean r0 = r11.LIZIZ()
                        if (r0 == 0) goto L50
                        android.text.Editable r3 = r5.getText()
                        if (r3 == 0) goto L50
                        java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.util.List<com.ss.android.ugc.aweme.comment.model.ImageModel> r0 = r11.LJFF
                        if (r0 == 0) goto Lb8
                        int r8 = r0.size()
                    L3b:
                        com.ss.android.ugc.aweme.comment.model.AudioModel r0 = r11.LJII
                        if (r0 == 0) goto L69
                        java.lang.String r6 = "[语音]"
                    L41:
                        r2.append(r6)
                        r0 = 32
                        r2.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                        r3.insert(r4, r0)
                    L50:
                        if (r9 == 0) goto L59
                        int r0 = r9.intValue()
                        r5.LIZIZ(r0)
                    L59:
                        boolean r0 = com.ss.android.ugc.aweme.experiment.TimeCommentExp.LIZ()
                        if (r0 == 0) goto L68
                        if (r9 == 0) goto L68
                        int r0 = r9.intValue()
                        r5.LIZJ(r0)
                    L68:
                        return
                    L69:
                        com.ss.android.ugc.aweme.comment.model.CommentGroupChatModel r0 = r11.LJIIIZ
                        if (r0 == 0) goto L70
                        java.lang.String r6 = "[群聊]"
                        goto L41
                    L70:
                        com.ss.android.ugc.aweme.emoji.model.Emoji r0 = r11.LJ
                        if (r0 == 0) goto L77
                        java.lang.String r6 = "[表情]"
                        goto L41
                    L77:
                        java.util.List<com.ss.android.ugc.aweme.comment.model.ImageModel> r0 = r11.LJFF
                        if (r0 == 0) goto L96
                        boolean r0 = r0.isEmpty()
                        if (r0 != 0) goto L96
                        if (r8 == r7) goto Lb2
                        if (r8 <= r7) goto L41
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "[图片]x"
                        r1.append(r0)
                        r1.append(r8)
                        java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        goto L41
                    L96:
                        com.ss.android.ugc.aweme.comment.model.VideoModel r0 = r11.LJI
                        if (r0 != 0) goto Lb5
                        com.ss.android.ugc.aweme.comment.model.CameraCommentInputStruct r0 = r11.LJIIIIZZ
                        if (r0 == 0) goto L41
                        com.ss.android.ugc.aweme.comment.model.CameraCommentContentType r0 = r0.LIZLLL()
                        if (r0 == 0) goto L41
                        int[] r1 = X.C1050890dLQ.LIZ
                        int r0 = r0.ordinal()
                        r1 = r1[r0]
                        if (r1 == r7) goto Lb5
                        r0 = 2
                        if (r1 == r0) goto Lb2
                        goto L41
                    Lb2:
                        java.lang.String r6 = "[图片]"
                        goto L41
                    Lb5:
                        java.lang.String r6 = "[视频]"
                        goto L41
                    Lb8:
                        r8 = 0
                        goto L3b
                    Lba:
                        r0 = 0
                        goto Lf
                    Lbd:
                        r5.setText(r6)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1050880dLP.LIZ(com.ss.android.ugc.aweme.comment.input.InputContent):void");
                }
            };
        }
        this.g = interfaceC1051000dLb;
        if (!((AbstractC1053660dPt) this.a).f && (mentionEditTextLJIIL = LJIIL()) != null) {
            mentionEditTextLJIIL.setEllipsize(TextUtils.TruncateAt.END);
        }
    }

    @Override // X.AbstractC1055280dSV
    public final void LJI(boolean z) {
        InputContent inputContentZN;
        String cid;
        InterfaceC1055610dT2 interfaceC1055610dT2LJIIIZ;
        String cid2;
        CharSequence charSequenceFy0 = null;
        if (!z && (interfaceC1055610dT2LJIIIZ = LJIIIZ()) != null) {
            String strLJII = this.c.LJII();
            Comment commentLJIIJ = this.c.LJIIJ();
            if (commentLJIIJ != null) {
                cid2 = commentLJIIJ.getCid();
            } else {
                cid2 = null;
            }
            inputContentZN = interfaceC1055610dT2LJIIIZ.ZN(strLJII, cid2, true);
        } else {
            inputContentZN = null;
        }
        InterfaceC1055610dT2 interfaceC1055610dT2LJIIIZ2 = LJIIIZ();
        if (interfaceC1055610dT2LJIIIZ2 != null) {
            String strLJII2 = this.c.LJII();
            Comment commentLJIIJ2 = this.c.LJIIJ();
            if (commentLJIIJ2 != null) {
                cid = commentLJIIJ2.getCid();
            } else {
                cid = null;
            }
            interfaceC1055610dT2LJIIIZ2.jG(inputContentZN, strLJII2, cid);
        }
        InterfaceC1055630dT4 interfaceC1055630dT4 = this.c.A;
        if (interfaceC1055630dT4 != null) {
            charSequenceFy0 = interfaceC1055630dT4.fy0(true);
        }
        DY(charSequenceFy0);
        AbstractC1055540dSv abstractC1055540dSv = (AbstractC1055540dSv) this.d;
        if (abstractC1055540dSv != null) {
            abstractC1055540dSv.LIZLLL();
        }
    }

    @Override // X.InterfaceC1055490dSq
    public final void dG0(Editable content) {
        InputContent inputContent;
        Intrinsics.checkNotNullParameter(content, "content");
        if (LJIIIZ() != null && this.c.LJII() != null) {
            String strLJIIJ = LJIIJ();
            if (content.length() > 0) {
                InterfaceC1055610dT2 interfaceC1055610dT2LJIIIZ = LJIIIZ();
                if ((interfaceC1055610dT2LJIIIZ == null || (inputContent = interfaceC1055610dT2LJIIIZ.ZN(this.c.LJII(), strLJIIJ, true)) == null) && (inputContent = this.c.u) == null) {
                    inputContent = new InputContent();
                }
                inputContent.setText(content);
                InterfaceC1055610dT2 interfaceC1055610dT2LJIIIZ2 = LJIIIZ();
                if (interfaceC1055610dT2LJIIIZ2 != null) {
                    interfaceC1055610dT2LJIIIZ2.DR0(inputContent, this.c.LJII(), strLJIIJ);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010f  */
    @Override // X.InterfaceC1055490dSq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void xp0(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.commentinputmanager.presenter.editText.EditTextPresenterV2.xp0(java.lang.String):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditTextPresenterV2(C1055130dSG managerContext, String tag) {
        super(managerContext, tag);
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        Intrinsics.checkNotNullParameter(tag, "tag");
        LJIIIIZZ(InterfaceC1055490dSq.class, this);
        managerContext.x = this;
        InterfaceC1055610dT2 interfaceC1055610dT2LJIIIZ = LJIIIZ();
        if (interfaceC1055610dT2LJIIIZ != null) {
            interfaceC1055610dT2LJIIIZ.Q41(this);
        }
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(managerContext, 269));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS549S0200000_24(managerContext, this, 23));
    }

    @Override // X.InterfaceC1055780dTJ
    public final void LIZ(InputContent inputContent, String str, String str2) {
        String cid;
        AbstractC1055540dSv abstractC1055540dSv = (AbstractC1055540dSv) this.d;
        if (abstractC1055540dSv != null) {
            abstractC1055540dSv.LIZJ(inputContent);
        }
        if (!Intrinsics.areEqual(str, this.c.LJII())) {
            return;
        }
        if (str2 != null) {
            Comment commentLJIIJ = this.c.LJIIJ();
            if (commentLJIIJ != null) {
                cid = commentLJIIJ.getCid();
            } else {
                cid = null;
            }
            if (!Intrinsics.areEqual(str2, cid)) {
                return;
            }
        }
        Log.i(this.f, " onchange run ");
        LJIILIIL(LJIIL());
        InterfaceC1051000dLb interfaceC1051000dLb = this.g;
        if (interfaceC1051000dLb != null) {
            interfaceC1051000dLb.LIZ(inputContent);
        }
    }
}
