package com.ss.android.ugc.aweme.closefriends.service;

import X.C034R;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.closefriends.moment3.container.MomentActivity;
import com.ss.android.ugc.aweme.continueplay.IContinuePlayService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes12.dex */
public final class MomentContinuePlayService implements IContinuePlayService {
    public static Map<String, Long> LIZ;
    public static Pair<String, Long> LIZIZ;
    public static volatile MomentContinuePlayService LIZJ;

    public static MomentContinuePlayService LIZJ() {
        if (LIZJ == null) {
            synchronized (MomentContinuePlayService.class) {
                if (LIZJ == null) {
                    LIZJ = new MomentContinuePlayService();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.continueplay.IContinuePlayService
    public final void LIZ(Aweme aweme, String str) {
    }

    @Override // com.ss.android.ugc.aweme.continueplay.IContinuePlayService
    public final long LIZIZ(Aweme aweme, String str, String str2) {
        String aid;
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity instanceof MomentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) topActivity;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            return C034R.LIZIZ(fragmentActivity, aid, str);
        }
        return -1L;
    }
}
