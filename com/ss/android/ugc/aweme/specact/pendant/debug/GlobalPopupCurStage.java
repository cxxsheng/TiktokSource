package com.ss.android.ugc.aweme.specact.pendant.debug;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.luckydog.api.stage.ActivityStageBean;
import com.ss.android.ugc.aweme.local_test.services.UgDebugTextButtonViewProvider;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

/* loaded from: classes37.dex */
public final class GlobalPopupCurStage implements UgDebugTextButtonViewProvider {
    public static volatile GlobalPopupCurStage LIZ;

    public static GlobalPopupCurStage LIZ() {
        if (LIZ == null) {
            synchronized (GlobalPopupCurStage.class) {
                if (LIZ == null) {
                    LIZ = new GlobalPopupCurStage();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextButtonViewProvider
    public final String btnText() {
        return "触发该弹窗\n（不依赖中台回调）";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextButtonViewProvider
    public final String debugTitle() {
        return "当前活动中的全局弹窗信息";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextButtonViewProvider
    public final String entry() {
        return "global_popup";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextButtonViewProvider
    public final Function0<Unit> btnClickAction() {
        return AFLambdaS339S0000000_41.get$arr$(653);
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextButtonViewProvider
    public final String infoText() {
        ActivityStageBean entranceStartData = LuckyDogSDK.getEntranceStartData("douyin_global_popup");
        if (entranceStartData != null && !entranceStartData.LJIIIZ) {
            String str = entranceStartData.LIZIZ;
            String str2 = entranceStartData.LIZJ;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            long j = 1000;
            String str3 = simpleDateFormat.format(new Date(entranceStartData.LIZLLL * j));
            String str4 = simpleDateFormat.format(new Date(entranceStartData.LJ * j));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("当前活动id=");
            sb.append(str);
            sb.append('-');
            sb.append(str2);
            sb.append(", 时间范围=[");
            sb.append(str3);
            sb.append(", ");
            sb.append(str4);
            sb.append(']');
            return StringBuilderCache.release(sb);
        }
        return "当前没有活动中的弹窗";
    }
}
