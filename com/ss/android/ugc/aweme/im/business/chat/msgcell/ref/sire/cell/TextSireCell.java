package com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell;

import X.AbstractC576280McB;
import X.C1702080uHj;
import X.C1748140vU1;
import X.C576160Mbz;
import X.C576190Mc2;
import X.C576220Mc5;
import X.InterfaceC576170Mc0;
import X.InterfaceC576230Mc6;
import android.content.Context;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMMsgSupportBubbleExp;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class TextSireCell extends AbstractC576280McB {
    public C576190Mc2 i;
    public boolean j;

    @Override // X.AbstractC576280McB
    public final boolean LIZJ() {
        return false;
    }

    @Override // X.AbstractC576280McB
    public final boolean LJI() {
        return false;
    }

    @Override // X.AbstractC576280McB
    public final int LJIIJ() {
        return 0;
    }

    @Override // X.AbstractC576280McB
    public final int LJIILJJIL(boolean z) {
        return 8388611;
    }

    @Override // X.AbstractC576280McB
    public final int LJIJI(boolean z) {
        return 8388611;
    }

    public int LJIJJ() {
        return 0;
    }

    @Override // X.AbstractC576280McB
    public final boolean LIZLLL() {
        return this.j;
    }

    @Override // X.AbstractC576280McB
    public final int LJIIJJI() {
        InterfaceC576230Mc6.LJIIL.getClass();
        return C576220Mc5.LIZIZ;
    }

    @Override // X.AbstractC576280McB
    public void LJFF() throws Throwable {
        super.LJFF();
        View view = this.d;
        if (view != null) {
            this.i = new C576190Mc2(view, LJIJJ());
        }
    }

    public final void LJIJJLI() {
        C576190Mc2 c576190Mc2;
        SireUtils$Text sireUtils$Text = SireUtils$Text.LIZ;
        InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
        RefMsgHint refMsgHint = this.g;
        Context context = this.f;
        boolean z = false;
        if (interfaceC576170Mc0 != null && interfaceC576170Mc0.isWallpaperFinalSet()) {
            z = true;
        }
        CharSequence charSequenceLIZ = sireUtils$Text.LIZ(interfaceC576170Mc0, refMsgHint, context, false, z, new ALambdaS897S0100000_13(this, 375));
        InterfaceC576170Mc0 interfaceC576170Mc02 = this.e;
        if (interfaceC576170Mc02 != null && (c576190Mc2 = this.i) != null) {
            c576190Mc2.LIZIZ(MessageCellStyleHelper.LIZ(interfaceC576170Mc02.isMsgSender()), charSequenceLIZ, interfaceC576170Mc02);
        }
    }

    @Override // X.AbstractC576280McB
    public final void LJIILLIIL(Boolean bool) {
        Message currentMsg;
        if (!IMMsgSupportBubbleExp.LIZIZ()) {
            return;
        }
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            C576190Mc2 c576190Mc2 = this.i;
            if (c576190Mc2 != null) {
                c576190Mc2.LIZ();
                return;
            }
            return;
        }
        Message currentMsg2 = null;
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
            InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
            if (interfaceC576170Mc0 != null) {
                currentMsg = interfaceC576170Mc0.getCurrentMsg();
            } else {
                currentMsg = null;
            }
            if (!IMExtensionsKt.isNonNullOrEmpty(ChatBubbleHelper.LJFF(currentMsg))) {
                return;
            }
        }
        LruCache<Long, C1748140vU1> lruCache2 = ChatBubbleHelper.LIZ;
        InterfaceC576170Mc0 interfaceC576170Mc02 = this.e;
        if (interfaceC576170Mc02 != null) {
            currentMsg2 = interfaceC576170Mc02.getCurrentMsg();
        }
        Integer numLJI = ChatBubbleHelper.LJI(currentMsg2);
        if (numLJI == null) {
            return;
        }
        int iIntValue = numLJI.intValue();
        C576190Mc2 c576190Mc22 = this.i;
        if (c576190Mc22 == null) {
            return;
        }
        c576190Mc22.LIZJ(iIntValue);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextSireCell(ViewGroup parentView, int i) {
        super(parentView, i, R.layout.__res_0x7f0d1c69);
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.j = true;
    }

    @Override // X.AbstractC576280McB
    public final void LJIIZILJ(Boolean bool, Integer num) {
        C576190Mc2 c576190Mc2;
        if (IMMsgSupportBubbleExp.LIZIZ() && (c576190Mc2 = this.i) != null && num != null) {
            c576190Mc2.LIZIZ.setMaxWidth(num.intValue());
        }
    }

    @Override // X.AbstractC576280McB
    public final void LIZ(RefMsgHint refMsgHint, C1702080uHj c1702080uHj) {
        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
        this.g = refMsgHint;
        LJIJJLI();
        InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
        if (interfaceC576170Mc0 != null) {
            if (interfaceC576170Mc0.provideTextContentContainer() != null) {
                this.j = false;
            } else {
                this.j = true;
            }
            C576160Mbz.LJFF(interfaceC576170Mc0);
            C576160Mbz.LIZLLL(interfaceC576170Mc0, c1702080uHj);
        }
    }
}
