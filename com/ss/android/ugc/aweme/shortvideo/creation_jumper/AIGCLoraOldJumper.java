package com.ss.android.ugc.aweme.shortvideo.creation_jumper;

import X.C0GL0;
import X.C0GL4;
import X.C0GLD;
import X.C2268221DjV;
import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes2.dex */
public final class AIGCLoraOldJumper extends C0GL4<Unit> {
    public final C0GLD LIZIZ;
    public final Context LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Effect LJFF;
    public final ShortVideoContext LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final AiPortraitModelListResponse LJIIJJI;
    public final List<String> LJIIL;

    public final void LIZ() {
        if (!NetworkUtils.isNetworkAvailable(this.LIZJ)) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, this.LIZJ);
            return;
        }
        ShortVideoContext shortVideoContext = this.LJI;
        if (shortVideoContext != null) {
            shortVideoContext.LJJJJZI(UUID.randomUUID().toString());
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AIGCLoraOldJumper$jump$1(this, C2268221DjV.LIZ().getAccountService().getCurrentUserID(), null), 3, null);
    }

    public AIGCLoraOldJumper(C0GL0 commonData) {
        C0GLD c0gld = new C0GLD(null);
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        super(commonData);
        this.LIZIZ = c0gld;
        this.LIZJ = commonData.LIZ;
        this.LIZLLL = commonData.LJ;
        this.LJ = commonData.LIZJ.getEffectList();
        this.LJFF = commonData.LIZJ.getEffect();
        this.LJI = commonData.LIZIZ;
        AIGCUGCLORAData ugcLoraData = commonData.LIZJ.getUgcLoraData();
        this.LJII = ugcLoraData != null ? ugcLoraData.getAiTabName() : null;
        this.LJIIIIZZ = commonData.LJI;
        String aiType = commonData.LIZJ.getAiType();
        this.LJIIIZ = aiType == null ? "lora_ai" : aiType;
        this.LJIIJ = commonData.LIZJ.getAiEntrance();
        this.LJIIJJI = commonData.LIZJ.getMultiPortraitModel();
        this.LJIIL = commonData.LIZJ.getModelIdList();
    }
}
