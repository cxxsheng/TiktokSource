package com.ss.android.ugc.aweme.teen.api;

import android.content.Context;
import com.ss.android.ugc.aweme.teen.host.service.TeenServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenServiceProxy implements ITeenService {
    public static final TeenServiceProxy INSTANCE = new TeenServiceProxy();
    public final /* synthetic */ ITeenService LIZ = TeenServiceImpl.LIZLLL();

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenService
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ.LIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenService
    public final int LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenService
    public final Class<?> LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenService
    public ITeenMultiAppAdapter getMultiAppAdapter() {
        return this.LIZ.getMultiAppAdapter();
    }
}
