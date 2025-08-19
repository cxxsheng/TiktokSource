package com.ss.android.ugc.aweme.comment.adapter.vh.components.translate;

import X.C1037960d0Z;
import X.C1037980d0b;
import X.C1038390d1G;
import X.C1039670d3K;
import X.C1041090d5c;
import X.C1041130d5g;
import X.C1042140d7J;
import X.C1044770dBY;
import X.C644350P9a;
import X.InterfaceC1039280d2h;
import X.InterfaceC1040230d4E;
import X.InterfaceC1044830dBe;
import X.InterfaceC1044930dBo;
import X.InterfaceC961310b0w;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.BaseContentComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.CommentTranslateParam;
import com.ss.android.ugc.aweme.comment.model.TranslateConfig;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class TranslateContentComponent extends BaseContentComponent implements InterfaceC1040230d4E {
    public CommentViewDelegate LJIILIIL;

    @Override // com.ss.android.ugc.aweme.comment.adapter.vh.components.BaseContentComponent
    public final String LJJIFFI() {
        CommentItemViewState commentItemViewState;
        C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z != null && (commentItemViewState = c1037960d0Z.LIZ) != null) {
            return C1042140d7J.LJIIJJI(commentItemViewState, LJJIJLIJ());
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.vh.components.BaseContentComponent
    public final void LJJIJIL() {
        CommentItemViewState commentItemViewState;
        CommentTranslateParam commentTranslateParamLIZIZ;
        C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z != null && (commentItemViewState = c1037960d0Z.LIZ) != null && (commentTranslateParamLIZIZ = commentItemViewState.LIZIZ()) != null) {
            commentTranslateParamLIZIZ.LJIIIZ(Boolean.FALSE);
            commentTranslateParamLIZIZ.LJIIJJI(new ALambdaS855S0100000_24(this, 242));
        }
    }

    public final String LJJIJLIJ() {
        TranslateConfig translateConfig;
        String putAwayLabel;
        boolean z = C1044770dBY.LIZ;
        CommentListVMData commentListVMDataLIZJ = C1044770dBY.LIZJ(LJJIL(), LJJJ());
        if (commentListVMDataLIZJ != null && (translateConfig = commentListVMDataLIZJ.LJIILJJIL) != null && (putAwayLabel = translateConfig.getPutAwayLabel()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(putAwayLabel);
            sb.append(' ');
            return StringBuilderCache.release(sb);
        }
        return "收起 ";
    }

    public final InterfaceC1044930dBo LJJIL() {
        VHSharedDataComponent vHSharedDataComponentLIZIZ;
        InterfaceC1039280d2h interfaceC1039280d2h;
        Fragment fragment;
        if (!C1044770dBY.LIZ || (vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this)) == null || (interfaceC1039280d2h = vHSharedDataComponentLIZIZ.LJII) == null || (fragment = interfaceC1039280d2h.getFragment()) == null) {
            return null;
        }
        InterfaceC1044930dBo.I2.getClass();
        return C1041090d5c.LIZ(fragment);
    }

    public final String LJJIZ() {
        TranslateConfig translateConfig;
        String unfoldLabel;
        boolean z = C1044770dBY.LIZ;
        CommentListVMData commentListVMDataLIZJ = C1044770dBY.LIZJ(LJJIL(), LJJJ());
        if (commentListVMDataLIZJ != null && (translateConfig = commentListVMDataLIZJ.LJIILJJIL) != null && (unfoldLabel = translateConfig.getUnfoldLabel()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(unfoldLabel);
            sb.append(' ');
            return StringBuilderCache.release(sb);
        }
        return "展开 ";
    }

    public final CommentViewDelegate LJJJ() {
        InterfaceC1039280d2h interfaceC1039280d2h;
        Fragment fragment;
        if (C1044770dBY.LIZ) {
            return null;
        }
        CommentViewDelegate commentViewDelegate = this.LJIILIIL;
        if (commentViewDelegate != null) {
            return commentViewDelegate;
        }
        VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ == null || (interfaceC1039280d2h = vHSharedDataComponentLIZIZ.LJII) == null || (fragment = interfaceC1039280d2h.getFragment()) == null) {
            return null;
        }
        CommentViewDelegate commentViewDelegate2 = C1037980d0b.LIZ(fragment).F;
        this.LJIILIIL = commentViewDelegate2;
        return commentViewDelegate2;
    }

    public final void LJJIJL() {
        CommentItemViewState commentItemViewState;
        CommentTranslateParam commentTranslateParamLIZIZ;
        InterfaceC1039280d2h interfaceC1039280d2h;
        Fragment fragment;
        VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
        C644350P9a c644350P9a = null;
        if (vHSharedDataComponentLIZIZ != null) {
            c644350P9a = vHSharedDataComponentLIZIZ.LJIIIIZZ;
        }
        C1039670d3K.LIZ(c644350P9a);
        if (C1044770dBY.LIZ) {
            VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ2 != null && (interfaceC1039280d2h = vHSharedDataComponentLIZIZ2.LJII) != null && (fragment = interfaceC1039280d2h.getFragment()) != null) {
                InterfaceC1044830dBe.K2.getClass();
                InterfaceC1044830dBe interfaceC1044830dBeLIZ = C1041130d5g.LIZ(fragment);
                if (interfaceC1044830dBeLIZ != null) {
                    interfaceC1044830dBeLIZ.mi(LJIIJJI().getAdapterPosition(), true);
                }
            }
        } else {
            CommentViewDelegate commentViewDelegateLJJJ = LJJJ();
            if (commentViewDelegateLJJJ != null) {
                commentViewDelegateLJJJ.mi(LJIIJJI().getAdapterPosition(), true);
            }
        }
        if (this.LJII != null) {
            C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
            if (c1037960d0Z != null && (commentItemViewState = c1037960d0Z.LIZ) != null && (commentTranslateParamLIZIZ = commentItemViewState.LIZIZ()) != null) {
                commentTranslateParamLIZIZ.LJIIIZ(Boolean.TRUE);
                commentTranslateParamLIZIZ.LJIIJJI(new ALambdaS855S0100000_24(this, 239));
            }
            LIZ();
        }
        LJJ("cell_longtext_fold_tap");
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x011f  */
    @Override // com.ss.android.ugc.aweme.comment.adapter.vh.components.BaseContentComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            Method dump skipped, instructions count: 1023
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.adapter.vh.components.translate.TranslateContentComponent.LIZ():void");
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w state) {
        Intrinsics.checkNotNullParameter(state, "state");
        LIZ();
    }
}
