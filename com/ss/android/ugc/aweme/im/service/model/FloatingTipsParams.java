package com.ss.android.ugc.aweme.im.service.model;

import android.view.View;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.TipShowMoment;

/* loaded from: classes31.dex */
public class FloatingTipsParams implements ITipParams {
    public final View LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public Integer LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public FloatingTipsParams() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 63);
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.ITipParams
    public final Integer LIZ() {
        return this.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.ITipParams
    public final void LIZIZ(Integer num) {
        this.LJFF = num;
    }

    public FloatingTipsParams(View view, Integer num, Integer num2, String str, String str2, Integer num3) {
        this.LIZ = view;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = num3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FloatingTipsParams(View view, Integer num, Integer num2, String str, String str2, Integer num3, int i) {
        TipShowMoment tipShowMoment;
        String str3 = str;
        Integer num4 = num2;
        Integer num5 = num;
        Integer numValueOf = num3;
        View view2 = (i & 1) != 0 ? null : view;
        num5 = (i & 2) != 0 ? null : num5;
        num4 = (i & 4) != 0 ? null : num4;
        str3 = (i & 8) != 0 ? null : str3;
        String str4 = (i & 16) == 0 ? str2 : null;
        if ((i & 32) != 0) {
            if (PlatformAbility.LIZIZ.getShare().isShareImBan()) {
                tipShowMoment = TipShowMoment.SHARE_SUCCESS_OR_FAIL_WITH_USER;
            } else {
                tipShowMoment = TipShowMoment.ON_SHARE_START;
            }
            numValueOf = Integer.valueOf(tipShowMoment.getValue());
        }
        this(view2, num5, num4, str3, str4, numValueOf);
    }
}
