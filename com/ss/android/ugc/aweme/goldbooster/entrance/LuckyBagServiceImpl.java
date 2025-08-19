package com.ss.android.ugc.aweme.goldbooster.entrance;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.goldbooster.ExtKt;
import com.ss.android.ugc.aweme.goldbooster_api.ILuckyBagService;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.EntranceComponents;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.OperateLevel;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.IconData;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.TipsData;
import kotlin.jvm.internal.ALambdaS76S1000000_25;

/* loaded from: classes19.dex */
public final class LuckyBagServiceImpl implements ILuckyBagService {
    public static volatile LuckyBagServiceImpl LIZ;

    public static LuckyBagServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (LuckyBagServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LuckyBagServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.ILuckyBagService
    public final void LIZ() {
        OperateLevel.Companion.getClass();
        ExtKt.LIZJ(OperateLevel.LJFF).recoverDefault(EntranceComponents.Icon);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.ILuckyBagService
    public final void LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showUnloginAwardInfo, text=");
        sb.append(str);
        ALog.i("LuckyBagService", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            OperateLevel.Companion.getClass();
            ExtKt.LIZJ(OperateLevel.LJFF).operate(new IconData(new ALambdaS76S1000000_25(str, 2)));
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.ILuckyBagService
    public final void LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showUnloginAwardTips, tips=");
        sb.append(str);
        ALog.i("LuckyBagService", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            OperateLevel.Companion.getClass();
            boolean zOperate = ExtKt.LIZJ(OperateLevel.LIZLLL).operate(new TipsData(new ALambdaS76S1000000_25(str, 3)));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("showUnloginAwardTips, showSuccess=");
            sb2.append(zOperate);
            ALog.i("LuckyBagService", StringBuilderCache.release(sb2));
        }
    }
}
