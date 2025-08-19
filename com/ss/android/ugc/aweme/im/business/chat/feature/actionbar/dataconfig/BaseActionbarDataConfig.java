package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dataconfig;

import X.C1720070ukk;
import X.C1721670unK;
import X.C1721850unc;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class BaseActionbarDataConfig {
    public static final /* synthetic */ int LIZJ = 0;
    public SessionInfo LIZ;
    public final Lazy LIZIZ;

    public abstract List<C1721670unK> LIZ(InputPanelParams inputPanelParams, C1720070ukk c1720070ukk);

    public int LIZJ(List<C1721850unc> showInfo) {
        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
        return 0;
    }

    public boolean LIZLLL() {
        return true;
    }

    public BaseActionbarDataConfig(SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.LIZ = sessionInfo;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 171));
    }

    /* JADX WARN: Code restructure failed: missing block: B:337:0x042b, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0412 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:320:0x041d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0381 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1720250ul2 LIZIZ(com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r18, X.C1720070ukk r19) {
        /*
            Method dump skipped, instructions count: 1354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dataconfig.BaseActionbarDataConfig.LIZIZ(com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams, X.0ukk):X.0ul2");
    }
}
