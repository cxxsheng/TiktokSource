package com.ss.android.ugc.aweme.pad_api.fold;

import android.content.Context;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.pad_impl.fold.common.FoldCommonServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class IFoldCommonServiceDelegate implements IFoldCommonService {
    public static final IFoldCommonServiceDelegate INSTANCE = new IFoldCommonServiceDelegate();
    public final /* synthetic */ IFoldCommonService LIZ = FoldCommonServiceImpl.LJFF();

    @Override // com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonService
    public final LegoTask LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonService
    public final int LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LIZIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonService
    public final void LIZJ() {
        this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonService
    public final int[] LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonService
    public final boolean LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonService
    public final int getFoldStatus() {
        return this.LIZ.getFoldStatus();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonService
    public final int getFoldStatusV2() {
        return this.LIZ.getFoldStatusV2();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonService
    public final int getFoldType() {
        return this.LIZ.getFoldType();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonService
    public boolean isFoldDevice() {
        return this.LIZ.isFoldDevice();
    }
}
