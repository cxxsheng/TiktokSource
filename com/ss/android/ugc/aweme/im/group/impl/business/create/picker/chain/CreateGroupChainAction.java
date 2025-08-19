package com.ss.android.ugc.aweme.im.group.impl.business.create.picker.chain;

import X.AbstractC1838200xpH;
import X.C1839270xr0;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.im.picker.ActionChain;
import com.ss.android.ugc.aweme.im.picker.ChainAction;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class CreateGroupChainAction extends ChainAction {
    public final ActionChain LIZLLL;
    public final BottomSheetDialog LJ;
    public final CreateGroupParams LJFF;
    public final String LJI;
    public final Function2<AbstractC1838200xpH, BottomSheetDialog, Unit> LJII;

    @Override // com.ss.android.ugc.aweme.im.picker.ChainAction
    public final void LIZ(int i, Map<String, String> formalChainParams) {
        Intrinsics.checkNotNullParameter(formalChainParams, "formalChainParams");
        this.LIZIZ = i;
        CreateGroupParams createGroupParams = this.LJFF;
        if (createGroupParams == null) {
            this.LIZLLL.LIZLLL(i, this);
        } else {
            C1839270xr0.LIZIZ.LJIILLIIL(createGroupParams, new ALambdaS920S0100000_36(this, 168));
        }
    }

    public /* synthetic */ CreateGroupChainAction(ActionChain actionChain, BottomSheetDialog bottomSheetDialog, CreateGroupParams createGroupParams, Function2 function2) {
        this(actionChain, bottomSheetDialog, createGroupParams, null, null, function2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CreateGroupChainAction(ActionChain chain, BottomSheetDialog bottomSheetDialog, CreateGroupParams createGroupParams, Long l, String str, Function2<? super AbstractC1838200xpH, ? super BottomSheetDialog, Unit> createGroupCallback) {
        super(chain, l);
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(createGroupCallback, "createGroupCallback");
        this.LIZLLL = chain;
        this.LJ = bottomSheetDialog;
        this.LJFF = createGroupParams;
        this.LJI = str;
        this.LJII = createGroupCallback;
    }
}
