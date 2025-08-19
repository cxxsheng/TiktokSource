package com.ss.android.excitingvideo.sdk;

import X.C18O9;
import android.content.Context;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.morereward.INextRewardListener;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ExcitingVideoConfig {
    public final ExcitingAdParamsModel LIZ;
    public final Context LIZIZ;
    public final INextRewardListener LIZJ;
    public VideoAd LIZLLL;
    public IFragmentCloseListener LJ;
    public boolean LJFF;
    public C18O9 LJI;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExcitingVideoConfig(ExcitingAdParamsModel paramsModel, Context context, INextRewardListener iNextRewardListener) {
        this(paramsModel, context, iNextRewardListener, 8);
        Intrinsics.checkNotNullParameter(paramsModel, "paramsModel");
    }

    public final void setCloseVideoFragmentListener(IFragmentCloseListener iFragmentCloseListener) {
        this.LJ = iFragmentCloseListener;
    }

    public ExcitingVideoConfig(ExcitingAdParamsModel paramsModel, Context context, INextRewardListener iNextRewardListener, int i) {
        iNextRewardListener = (i & 4) != 0 ? null : iNextRewardListener;
        Intrinsics.checkNotNullParameter(paramsModel, "paramsModel");
        this.LIZ = paramsModel;
        this.LIZIZ = context;
        this.LIZJ = iNextRewardListener;
    }
}
