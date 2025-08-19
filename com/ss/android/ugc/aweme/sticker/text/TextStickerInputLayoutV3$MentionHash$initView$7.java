package com.ss.android.ugc.aweme.sticker.text;

import X.C1AAX;
import X.C2268221DjV;
import X.C420420GTt;
import X.InterfaceC1636270sZa;
import X.InterfaceC2179151AAc;
import X.InterfaceC497690JWy;
import X.InterfaceC765020Tsv;
import com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3;
import com.ss.android.ugc.aweme.sticker.interact.animator.mention.AtFriendViewDelegate;
import com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class TextStickerInputLayoutV3$MentionHash$initView$7 implements InterfaceC1636270sZa {
    public BaseTextStickerInputLayoutV3.TabState a;
    public final /* synthetic */ TextStickerInputLayoutV3 b;
    public final /* synthetic */ TextStickerInputLayoutV3.MentionHash c;

    @Override // X.InterfaceC1636270sZa
    public final boolean LJIILIIL() {
        return this.c.LJIIIIZZ;
    }

    @Override // X.InterfaceC1636270sZa
    public final int LJIILJJIL() {
        InterfaceC2179151AAc stickerCountCallback = this.b.getStickerCountCallback();
        if (stickerCountCallback != null) {
            return stickerCountCallback.LIZIZ();
        }
        return 0;
    }

    @Override // X.InterfaceC1636270sZa
    public final void LJJIIZ() {
        this.c.LJIIIIZZ = false;
        this.b.H0 = false;
    }

    @Override // X.InterfaceC1636270sZa
    public final void LIZIZ() {
        boolean zIsLogin;
        AtFriendViewDelegate atFriendViewDelegate;
        InterfaceC497690JWy accountService;
        TextStickerInputLayoutV3.MentionHash mentionHash = this.c;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        new C420420GTt(zIsLogin);
        mentionHash.LIZ();
        if (zIsLogin && (atFriendViewDelegate = mentionHash.LJFF) != null) {
            atFriendViewDelegate.LIZIZ();
        }
    }

    @Override // X.InterfaceC1636270sZa
    public final boolean LJIIL() {
        switch (C1AAX.LIZ[this.b.getTabState().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return true;
            default:
                return false;
        }
    }

    @Override // X.InterfaceC1636270sZa
    public final void LIZ(String searchKey) {
        boolean zIsLogin;
        AtFriendViewDelegate atFriendViewDelegate;
        InterfaceC497690JWy accountService;
        Intrinsics.checkNotNullParameter(searchKey, "searchKey");
        TextStickerInputLayoutV3.MentionHash mentionHash = this.c;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        new C420420GTt(zIsLogin);
        mentionHash.LIZ();
        if (zIsLogin && (atFriendViewDelegate = mentionHash.LJFF) != null) {
            atFriendViewDelegate.LIZLLL(null, searchKey);
        }
    }

    @Override // X.InterfaceC1636270sZa
    public final void LJIIJJI(boolean z) {
        boolean zIsLogin;
        BaseTextStickerInputLayoutV3.TabState tabState;
        InterfaceC497690JWy accountService;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        new C420420GTt(zIsLogin);
        if (!zIsLogin) {
            return;
        }
        if (z) {
            if (this.b.getTabState() == BaseTextStickerInputLayoutV3.TabState.TEMPLATE) {
                return;
            }
            BaseTextStickerInputLayoutV3.TabState tabState2 = this.b.getTabState();
            BaseTextStickerInputLayoutV3.TabState tabState3 = BaseTextStickerInputLayoutV3.TabState.MENTION_SUG;
            if (tabState2 != tabState3) {
                this.a = this.b.getTabState();
            }
            if (BaseTextStickerInputLayoutV3.TabState.NULL == this.b.getTabState()) {
                this.b.V2.add(new ALambdaS877S0100000_46(this, 985));
                return;
            }
            TextStickerInputLayoutV3 textStickerInputLayoutV3 = this.b;
            if (textStickerInputLayoutV3.f9673J) {
                textStickerInputLayoutV3.LJJIZ(BaseTextStickerInputLayoutV3.TabState.STYLE, false, false);
            }
            this.b.LJJIZ(tabState3, false, false);
            return;
        }
        if (this.b.getTabState() == BaseTextStickerInputLayoutV3.TabState.MENTION_SUG && (tabState = this.a) != null) {
            TextStickerInputLayoutV3 textStickerInputLayoutV32 = this.b;
            Intrinsics.checkNotNull(tabState);
            textStickerInputLayoutV32.LJJIZ(tabState, false, false);
        }
    }

    public TextStickerInputLayoutV3$MentionHash$initView$7(TextStickerInputLayoutV3.MentionHash mentionHash, TextStickerInputLayoutV3 textStickerInputLayoutV3) {
        this.b = textStickerInputLayoutV3;
        this.c = mentionHash;
    }
}
