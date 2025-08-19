package com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.edit;

import X.C08TW;
import X.C0O3W;
import X.C1036370cy0;
import X.C1036380cy1;
import X.C1041840d6p;
import X.C1041850d6q;
import X.C1044620dBJ;
import X.C1048760dHz;
import X.C1048990dIM;
import X.C1049730dJY;
import X.C1049750dJa;
import X.C1049760dJb;
import X.C1052020dNF;
import X.C1053410dPU;
import X.C1055690dTA;
import X.C1058500dXh;
import X.C1063740dg9;
import X.C2164208Td;
import X.C2309108uU;
import X.C2309308uW;
import X.C2309508uY;
import X.InterfaceC1036390cy2;
import X.InterfaceC1049390dJ0;
import X.InterfaceC1049550dJG;
import X.InterfaceC1055700dTB;
import X.InterfaceC1058400dXX;
import X.InterfaceC1058480dXf;
import android.os.Bundle;
import android.text.Editable;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class BaseInputBarEditViewModel extends StateViewModel<C1063740dg9> {
    public final C1055690dTA g;
    public InterfaceC1058400dXX h;
    public InterfaceC1036390cy2 i;
    public InterfaceC1049390dJ0 j;
    public InterfaceC1058480dXf k;
    public CharSequence l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8992m;

    public void ml1(Editable editable) {
    }

    public void ol1() {
        this.f8992m = true;
    }

    public final InterfaceC1058480dXf nl1() {
        if (this.k == null) {
            C1058500dXh c1058500dXh = InterfaceC1058480dXf.g0;
            C1055690dTA c1055690dTA = this.g;
            c1058500dXh.getClass();
            this.k = C1058500dXh.LIZ(c1055690dTA);
        }
        return this.k;
    }

    public void pl1() {
        Aweme awemeLIZIZ;
        CharSequence charSequence = this.l;
        if (charSequence == null || charSequence.length() == 0) {
            CommentRoot<?> commentRoot = this.g.d;
            if (commentRoot != null) {
                awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
            } else {
                awemeLIZIZ = null;
            }
            this.l = C1053410dPU.LIZ(this.g.b, awemeLIZIZ);
        }
        ll1(new ALambdaS908S0100000_24(this, 231));
    }

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public void cl1(C08TW event) {
        String uid;
        User userLIZIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = null;
        CharSequence charSequence = null;
        if (event instanceof C1049730dJY) {
            Bundle bundle = ((C1049730dJY) event).LIZ;
            if (bundle != null) {
                charSequence = bundle.getCharSequence("hint");
            }
            this.l = charSequence;
            return;
        }
        if (event instanceof C1049760dJb) {
            pl1();
            return;
        }
        if (event instanceof C1049750dJa) {
            ol1();
            return;
        }
        if (event instanceof C2164208Td) {
            C1055690dTA c1055690dTA = this.g;
            if (c1055690dTA.i) {
                InterfaceC1055700dTB interfaceC1055700dTB = c1055690dTA.E;
                if (interfaceC1055700dTB != null) {
                    interfaceC1055700dTB.LIZIZ("box");
                }
                CommentMobParameters commentMobParameters = this.g.s;
                if (commentMobParameters != null) {
                    commentMobParameters.setEmojiToKeyboardMethod("click_text_bar_above_emoji_board");
                }
            }
            C1036370cy0 c1036370cy0 = InterfaceC1049550dJG.LLZLLIL;
            C1055690dTA c1055690dTA2 = this.g;
            c1036370cy0.getClass();
            InterfaceC1049550dJG interfaceC1049550dJGLIZ = C1036370cy0.LIZ(c1055690dTA2);
            if (interfaceC1049550dJGLIZ != null) {
                interfaceC1049550dJGLIZ.openKeyboard(true, 0L, true);
            }
            C1041840d6p.LIZ(new C1041850d6q("input_textview_tap", C0O3W.LIZIZ(this.g.e), this.g.d, null, false, 120), this.g);
            return;
        }
        if (event instanceof C2309508uY) {
            C2309508uY c2309508uY = (C2309508uY) event;
            CharSequence charSequence2 = c2309508uY.LIZ;
            int i = c2309508uY.LIZIZ;
            int i2 = c2309508uY.LIZJ;
            int i3 = c2309508uY.LIZLLL;
            if (this.h == null) {
                C1048990dIM c1048990dIM = InterfaceC1058400dXX.D1;
                C1055690dTA c1055690dTA3 = this.g;
                c1048990dIM.getClass();
                this.h = C1048990dIM.LIZ(c1055690dTA3);
            }
            InterfaceC1058400dXX interfaceC1058400dXX = this.h;
            if (interfaceC1058400dXX != null) {
                interfaceC1058400dXX.onTextChanged(charSequence2, i, i2, i3);
            }
            if (this.j == null) {
                C1048760dHz c1048760dHz = InterfaceC1049390dJ0.LLZLL;
                C1055690dTA c1055690dTA4 = this.g;
                c1048760dHz.getClass();
                this.j = C1048760dHz.LIZ(c1055690dTA4);
            }
            InterfaceC1049390dJ0 interfaceC1049390dJ0 = this.j;
            if (interfaceC1049390dJ0 != null) {
                interfaceC1049390dJ0.onTextChanged(charSequence2, i, i2, i3);
            }
            if (charSequence2 == null || charSequence2.length() == 0 || !this.f8992m) {
                return;
            }
            this.f8992m = false;
            if (i != 0 || i2 != 0) {
                return;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.g.q);
            eventMapBuilderNewBuilder.appendParam("group_id", this.g.LJFF());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("text_typing", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.edit.BaseInputBarEditViewModel", "com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.edit.BaseInputBarEditViewModel", "onTextChanged", "(Ljava/lang/CharSequence;III)V", "0");
            return;
        }
        if (event instanceof C2309308uW) {
            Integer num = ((C2309308uW) event).LIZIZ;
            if (num == null) {
                return;
            }
            if (num.intValue() == 4) {
                if (this.i == null) {
                    C1036380cy1 c1036380cy1 = InterfaceC1036390cy2.k0;
                    C1055690dTA c1055690dTA5 = this.g;
                    c1036380cy1.getClass();
                    this.i = C1036380cy1.LIZ(c1055690dTA5);
                }
                InterfaceC1036390cy2 interfaceC1036390cy2 = this.i;
                if (interfaceC1036390cy2 == null) {
                    return;
                }
                interfaceC1036390cy2.UZ("keyboard_send");
                return;
            }
            if (num.intValue() != 0) {
                return;
            }
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_from", this.g.q);
            CommentRoot<?> commentRoot = this.g.d;
            if (commentRoot != null && (userLIZIZ = commentRoot.LIZIZ()) != null) {
                uid = userLIZIZ.getUid();
            } else {
                uid = null;
            }
            eventMapBuilderNewBuilder2.appendParam("author_id", uid);
            CommentRoot<?> commentRoot2 = this.g.d;
            if (commentRoot2 != null) {
                str = commentRoot2.LIZ;
            }
            eventMapBuilderNewBuilder2.appendParam("group_id", str);
            CommentRoot<?> commentRoot3 = this.g.d;
            if (commentRoot3 != null) {
                commentRoot3.LIZIZ();
            }
            eventMapBuilderNewBuilder2.appendParam("is_author", C1044620dBJ.LJIILJJIL(this.g.d));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("line_break", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.edit.BaseInputBarEditViewModel", "com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.edit.BaseInputBarEditViewModel", "onEditorAction", "(Landroid/widget/TextView;Ljava/lang/Integer;Landroid/view/KeyEvent;)V", "0");
            return;
        }
        if (!(event instanceof C2309108uU)) {
            return;
        }
        ml1(((C2309108uU) event).LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseInputBarEditViewModel(C1055690dTA inputContext, C1063740dg9 initialState) {
        super(initialState);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.g = inputContext;
        this.f8992m = true;
    }
}
