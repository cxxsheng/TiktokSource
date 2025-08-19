package com.ss.android.ugc.aweme.shortvideo.creation_jumper;

import X.C0GL0;
import X.C0GL4;
import X.C0GLC;
import X.C2268221DjV;
import X.C8189031s;
import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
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
public final class AIGCLoraUgcJumper extends C0GL4<Unit> {
    public static final /* synthetic */ int LJIILJJIL = 0;
    public final C8189031s LIZIZ;
    public final Context LIZJ;
    public final ShortVideoContext LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final LoraUgcPrompt LJI;
    public final String LJII;
    public final Effect LJIIIIZZ;
    public AiPortraitModelListResponse LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final List<AigcRefImageResource> LJIILIIL;

    static {
        new C0GLC();
    }

    public final void LIZ() {
        if (!NetworkUtils.isNetworkAvailable(this.LIZJ)) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, this.LIZJ);
            return;
        }
        ShortVideoContext shortVideoContext = this.LIZLLL;
        if (shortVideoContext != null) {
            shortVideoContext.LJJJJZI(UUID.randomUUID().toString());
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AIGCLoraUgcJumper$jump$1(this, C2268221DjV.LIZ().getAccountService().getCurrentUserID(), null), 3, null);
    }

    public AIGCLoraUgcJumper(C0GL0 commonData) {
        LoraUgcPrompt ugcPrompts;
        String aiTabName;
        C8189031s c8189031s = new C8189031s(0);
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        super(commonData);
        this.LIZIZ = c8189031s;
        this.LIZJ = commonData.LIZ;
        this.LIZLLL = commonData.LIZIZ;
        AIGCUGCLORAData ugcLoraData = commonData.LIZJ.getUgcLoraData();
        this.LJ = ugcLoraData != null ? Intrinsics.areEqual(ugcLoraData.getNeedGenerateSticker(), Boolean.TRUE) : false;
        this.LJFF = commonData.LJFF;
        AIGCUGCLORAData ugcLoraData2 = commonData.LIZJ.getUgcLoraData();
        if (ugcLoraData2 != null) {
            ugcPrompts = ugcLoraData2.getUgcPrompts();
        } else {
            ugcPrompts = null;
        }
        this.LJI = ugcPrompts;
        this.LJII = commonData.LIZJ.getEffectList();
        this.LJIIIIZZ = commonData.LIZJ.getEffect();
        this.LJIIIZ = commonData.LIZJ.getMultiPortraitModel();
        AIGCUGCLORAData ugcLoraData3 = commonData.LIZJ.getUgcLoraData();
        if (ugcLoraData3 != null) {
            aiTabName = ugcLoraData3.getAiTabName();
        } else {
            aiTabName = null;
        }
        this.LJIIJ = aiTabName;
        this.LJIIJJI = commonData.LJI;
        this.LJIIL = commonData.LIZJ.getAiEntrance();
        AIGCUGCLORAData ugcLoraData4 = commonData.LIZJ.getUgcLoraData();
        this.LJIILIIL = ugcLoraData4 != null ? ugcLoraData4.getRefImageResources() : null;
    }
}
