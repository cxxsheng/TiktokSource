package com.ss.android.ugc.aweme.ad_xplayer_impl;

import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes52.dex */
public /* synthetic */ class AdXPlayerContainerV2$adXPlayerInstallDialogController$2$1$2 extends FunctionReferenceImpl implements Function0<Boolean> {
    public AdXPlayerContainerV2$adXPlayerInstallDialogController$2$1$2(Object obj) {
        super(0, obj, AdXPlayerContainerV2.class, "canShowInstallDialog", "canShowInstallDialog()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean z;
        if (((AdXPlayerContainerV2) this.receiver)._$_findCachedViewById(R.id.rym).getVisibility() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
