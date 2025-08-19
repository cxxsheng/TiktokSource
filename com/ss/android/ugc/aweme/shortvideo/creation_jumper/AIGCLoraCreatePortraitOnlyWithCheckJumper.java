package com.ss.android.ugc.aweme.shortvideo.creation_jumper;

import X.C0GHO;
import X.C0GL0;
import X.C0GL4;
import X.C0GLL;
import X.C0GMO;
import X.C0GMP;
import X.C676260QXt;
import X.C677850Qbc;
import android.content.Context;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes2.dex */
public final class AIGCLoraCreatePortraitOnlyWithCheckJumper extends C0GL4<Unit> {
    public static final /* synthetic */ int LIZLLL = 0;
    public final C0GMP LIZIZ;
    public final Context LIZJ;

    static {
        new C0GLL();
    }

    public final void LIZ() {
        AiPortraitModelListResponse multiPortraitModel = this.LIZ.LIZJ.getMultiPortraitModel();
        if (multiPortraitModel != null) {
            LIZJ(multiPortraitModel);
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AIGCLoraCreatePortraitOnlyWithCheckJumper$jump$2$1(this, null), 3, null);
        }
    }

    public final void LIZIZ(int i) {
        Context context = this.LIZJ;
        C677850Qbc c677850Qbc = new C677850Qbc();
        c677850Qbc.LIZ.LIZ = ContextCompat.getString(this.LIZJ, i);
        c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
        CreativeStyleToastFactory.LIZ(context, c677850Qbc).show();
    }

    public final void LIZJ(AiPortraitModelListResponse aiPortraitModelListResponse) {
        if (aiPortraitModelListResponse != null && aiPortraitModelListResponse.getStatusCodeImpl() == 0) {
            if (C0GHO.LJFF(aiPortraitModelListResponse) <= 0) {
                LIZIZ(R.string.__res_0x7f111fc1);
                return;
            } else if (C0GHO.LIZ(aiPortraitModelListResponse) <= 0) {
                LIZIZ(R.string.__res_0x7f1103e3);
                return;
            } else {
                new C0GMO(C0GL0.LIZJ(this.LIZ, null, null, null, null, null, null, null, null, null, aiPortraitModelListResponse, null, false, null, -1, 30), this.LIZIZ).LIZ();
                return;
            }
        }
        LIZIZ(R.string.__res_0x7f11b489);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCLoraCreatePortraitOnlyWithCheckJumper(C0GL0 commonData, C0GMP bizData) {
        super(commonData);
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        Intrinsics.checkNotNullParameter(bizData, "bizData");
        this.LIZIZ = bizData;
        this.LIZJ = commonData.LIZ;
    }
}
