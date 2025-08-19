package com.ss.android.ugc.aweme.comment.keyboard.refactor;

import X.C1036370cy0;
import X.C1048990dIM;
import X.C1052230dNa;
import X.C1052580dO9;
import X.C1055690dTA;
import X.C1058810dYC;
import X.C3106012f;
import X.C840740Wrl;
import X.InterfaceC1048240dH9;
import X.InterfaceC1049550dJG;
import X.InterfaceC1058160dX9;
import X.InterfaceC1058400dXX;
import X.InterfaceC1061360dcJ;
import android.content.Context;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.widget.CommentMentionEditText;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LandscapeInputPanel extends BaseInputPanel implements WeakHandler.IHandler {
    public static final C1058810dYC Companion = new Object() { // from class: X.0dYC
    };
    public WeakHandler handler;
    public int sendMessageTimes;

    @Override // com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseInputPanel, X.InterfaceC1052210dNY
    public CommentColorMode getColorMode() {
        return CommentColorMode.MODE_DARK;
    }

    @Override // com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseInputPanel, com.ss.android.ugc.aweme.arch.panel.BasePanel
    public /* bridge */ /* synthetic */ InterfaceC1061360dcJ buildCmtContext() {
        return buildCmtContext();
    }

    @Override // com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseInputPanel, com.ss.android.ugc.aweme.arch.panel.BasePanel
    public C1055690dTA buildCmtContext() {
        super.buildCmtContext();
        C1055690dTA inputContext = getInputContext();
        if (inputContext != null) {
            inputContext.f = true;
        }
        C1055690dTA inputContext2 = getInputContext();
        if (inputContext2 != null) {
            Fragment fragment = getFragment();
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            inputContext2.e = fragment;
        }
        C1055690dTA inputContext3 = getInputContext();
        Intrinsics.checkNotNull(inputContext3);
        return inputContext3;
    }

    @Override // com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseInputPanel, com.ss.android.ugc.aweme.arch.panel.BasePanel
    public void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        C1055690dTA inputContext = getInputContext();
        if (inputContext != null && inputContext.i) {
            return;
        }
        this.sendMessageTimes = 0;
        this.handler.sendEmptyMessageDelayed(99, 200L);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message msg) {
        CommentMentionEditText mEditText;
        C1055690dTA inputContext;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (this.sendMessageTimes < 10) {
            C1055690dTA inputContext2 = getInputContext();
            if ((inputContext2 != null && inputContext2.i) || msg.what != 99) {
                return;
            }
            CommentMentionEditText mEditText2 = getMEditText();
            if (mEditText2 == null || !mEditText2.hasFocus() || (mEditText = getMEditText()) == null || !mEditText.hasWindowFocus() || ((inputContext = getInputContext()) != null && inputContext.h)) {
                this.handler.sendEmptyMessageDelayed(99, 200L);
                this.sendMessageTimes++;
                return;
            }
            C1036370cy0 c1036370cy0 = InterfaceC1049550dJG.LLZLLIL;
            C1055690dTA inputContext3 = getInputContext();
            c1036370cy0.getClass();
            InterfaceC1049550dJG interfaceC1049550dJGLIZ = C1036370cy0.LIZ(inputContext3);
            if (interfaceC1049550dJGLIZ != null) {
                interfaceC1049550dJGLIZ.openKeyboard(true, 0L, true);
            }
            this.sendMessageTimes = 0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeInputPanel(Fragment fragment, InterfaceC1048240dH9 pageOwner) {
        super(fragment, pageOwner);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(pageOwner, "pageOwner");
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "LandscapeInputPanel_<init>_handler");
        this.handler = weakHandler;
    }

    @Override // com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseInputPanel, X.InterfaceC1049550dJG
    public void onKeyboardVisibleStateChanged(boolean z, boolean z2) {
        C1055690dTA inputContext;
        boolean z3;
        C1052580dO9 c1052580dO9 = new C1052580dO9("Landscape#onKeyboardVisibleStateChanged", null);
        c1052580dO9.LIZLLL(Boolean.valueOf(z), "visible");
        c1052580dO9.LIZLLL(Boolean.valueOf(z2), "isFloating");
        C1052230dNa.LIZIZ(c1052580dO9);
        C1055690dTA inputContext2 = getInputContext();
        if (inputContext2 != null) {
            inputContext2.h = z;
        }
        if (z) {
            if (C3106012f.LIZ) {
                C1055690dTA inputContext3 = getInputContext();
                if (inputContext3 != null) {
                    inputContext3.i = false;
                }
                C1036370cy0 c1036370cy0 = InterfaceC1049550dJG.LLZLLIL;
                C1055690dTA inputContext4 = getInputContext();
                c1036370cy0.getClass();
                InterfaceC1049550dJG interfaceC1049550dJGLIZ = C1036370cy0.LIZ(inputContext4);
                if (interfaceC1049550dJGLIZ != null) {
                    interfaceC1049550dJGLIZ.changeInputContainerVisibility(true);
                }
            }
            C1048990dIM c1048990dIM = InterfaceC1058400dXX.D1;
            C1055690dTA inputContext5 = getInputContext();
            c1048990dIM.getClass();
            InterfaceC1058400dXX interfaceC1058400dXXLIZ = C1048990dIM.LIZ(inputContext5);
            if (interfaceC1058400dXXLIZ != null) {
                interfaceC1058400dXXLIZ.tv();
            }
            C840740Wrl c840740Wrl = InterfaceC1058160dX9.LLZLLLL;
            C1055690dTA inputContext6 = getInputContext();
            c840740Wrl.getClass();
            InterfaceC1058160dX9 interfaceC1058160dX9LIZ = C840740Wrl.LIZ(inputContext6);
            if (interfaceC1058160dX9LIZ != null) {
                interfaceC1058160dX9LIZ.aH0(false);
                return;
            }
            return;
        }
        C1048990dIM c1048990dIM2 = InterfaceC1058400dXX.D1;
        C1055690dTA inputContext7 = getInputContext();
        c1048990dIM2.getClass();
        InterfaceC1058400dXX interfaceC1058400dXXLIZ2 = C1048990dIM.LIZ(inputContext7);
        if (interfaceC1058400dXXLIZ2 != null) {
            interfaceC1058400dXXLIZ2.ue0();
        }
        C840740Wrl c840740Wrl2 = InterfaceC1058160dX9.LLZLLLL;
        C1055690dTA inputContext8 = getInputContext();
        c840740Wrl2.getClass();
        InterfaceC1058160dX9 interfaceC1058160dX9LIZ2 = C840740Wrl.LIZ(inputContext8);
        if (interfaceC1058160dX9LIZ2 != null) {
            C1055690dTA inputContext9 = getInputContext();
            if (inputContext9 != null && inputContext9.i) {
                z3 = true;
            } else {
                z3 = false;
            }
            interfaceC1058160dX9LIZ2.aH0(z3);
        }
        if (!C3106012f.LIZ || (inputContext = getInputContext()) == null || inputContext.i) {
            return;
        }
        C1036370cy0 c1036370cy02 = InterfaceC1049550dJG.LLZLLIL;
        C1055690dTA inputContext10 = getInputContext();
        c1036370cy02.getClass();
        InterfaceC1049550dJG interfaceC1049550dJGLIZ2 = C1036370cy0.LIZ(inputContext10);
        if (interfaceC1049550dJGLIZ2 == null) {
            return;
        }
        interfaceC1049550dJGLIZ2.changeInputContainerVisibility(false);
    }

    @Override // X.AbstractC1055530dSu
    public View onCreateView(Context context, LayoutInflater inflater, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return new View(context);
    }
}
