package com.ss.android.ugc.aweme.shortvideo.creation_jumper;

import X.C0GL0;
import X.C0GL4;
import X.C0GRG;
import X.C422030GZy;
import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationRetryContext;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCEffectAlbumActivityJumper extends C0GL4<Unit> {
    public static final /* synthetic */ int LJIILLIIL = 0;
    public final C422030GZy LIZIZ;
    public final Activity LIZJ;
    public final Effect LIZLLL;
    public final String LJ;
    public final List<String> LJFF;
    public final String LJI;
    public final String LJII;
    public final ShortVideoContext LJIIIIZZ;
    public final String LJIIIZ;
    public final AIGCMobData LJIIJ;
    public final Map<String, String> LJIIJJI;
    public final AICreationRetryContext LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;

    static {
        new C0GRG();
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x01de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            Method dump skipped, instructions count: 1406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCEffectAlbumActivityJumper.LIZ():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCEffectAlbumActivityJumper(C0GL0 commonData, C422030GZy bizData) {
        super(commonData);
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        Intrinsics.checkNotNullParameter(bizData, "bizData");
        this.LIZIZ = bizData;
        Context context = commonData.LIZ;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        this.LIZJ = (Activity) context;
        this.LIZLLL = commonData.LIZJ.getEffect();
        this.LJ = commonData.LIZJ.getEffectList();
        this.LJFF = commonData.LIZJ.getKeyword();
        this.LJI = commonData.LIZJ.getAigcCreateWay();
        this.LJII = commonData.LIZJ.getFromPropId();
        this.LJIIIIZZ = commonData.LIZIZ;
        this.LJIIIZ = commonData.LIZJ.getPresetMusic();
        this.LJIIJ = commonData.LIZJ.getAigcMobData();
        this.LJIIJJI = commonData.LIZJ.getExtra();
        this.LJIIL = commonData.LIZJ.getLoraRetryContext();
        this.LJIILIIL = bizData.LIZ;
        this.LJIILJJIL = bizData.LIZIZ;
        this.LJIILL = bizData.LIZJ;
    }
}
