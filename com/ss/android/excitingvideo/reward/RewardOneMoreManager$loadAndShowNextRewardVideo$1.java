package com.ss.android.excitingvideo.reward;

import X.InterfaceC21432118nM;
import com.ss.android.ad.lynx.api.model.AdJs2NativeParams;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes40.dex */
public final class RewardOneMoreManager$loadAndShowNextRewardVideo$1 implements InterfaceC21432118nM {
    public final /* synthetic */ VideoCacheModel LIZ;
    public final /* synthetic */ AdJs2NativeParams LIZIZ;
    public final /* synthetic */ ExcitingAdParamsModel LIZJ;
    public final /* synthetic */ long LIZLLL;

    @Override // X.InterfaceC21432118nM
    public final void LIZ(VideoCacheModel videoCacheModel) {
        Intrinsics.checkNotNullParameter(videoCacheModel, "videoCacheModel");
        ExtensionsKt.runOnUiThread(new ALambdaS569S0200000_44(this, videoCacheModel, 5));
    }

    @Override // X.InterfaceC21432118nM
    public final void onError(int i, String str) throws JSONException {
        RewardOneMoreManager.LIZLLL(this.LIZ, this.LIZIZ, i, str);
    }

    public RewardOneMoreManager$loadAndShowNextRewardVideo$1(VideoCacheModel videoCacheModel, AdJs2NativeParams adJs2NativeParams, ExcitingAdParamsModel excitingAdParamsModel, long j) {
        this.LIZ = videoCacheModel;
        this.LIZIZ = adJs2NativeParams;
        this.LIZJ = excitingAdParamsModel;
        this.LIZLLL = j;
    }
}
