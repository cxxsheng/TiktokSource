package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceviewvideo;

import X.AbstractC558080Lnv;
import X.C05I4;
import X.C558070Lnu;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceview.SimplifyOnceViewCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceview.SimplifyOnceViewState;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SimplifyOnceViewVideoCellUI extends SimplifyOnceViewCellUI<SimplifyOnceViewVideoState> {
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceview.SimplifyOnceViewCellUI
    public AbstractC558080Lnv contentType() {
        return C558070Lnu.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceview.SimplifyOnceViewCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceview.SimplifyOnceViewCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceview.SimplifyOnceViewCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceview.SimplifyOnceViewCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceview.SimplifyOnceViewCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceview.SimplifyOnceViewCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((SimplifyOnceViewVideoState) c05i4, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceview.SimplifyOnceViewCellUI
    public /* bridge */ /* synthetic */ void onBindState(SimplifyOnceViewState simplifyOnceViewState, int i, List list) {
        onBindState((SimplifyOnceViewVideoState) simplifyOnceViewState, i, (List<? extends Object>) list);
    }

    public void onBindState(SimplifyOnceViewVideoState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindState((SimplifyOnceViewVideoCellUI) state, i, payloads);
    }
}
