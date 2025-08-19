package com.bytedance.ug.sdk.luckydog.adapter.manager;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.IOperator;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.OperateLevel;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.IconData;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.IconDataBuilder;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.LottieData;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.LottieDataBuilder;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.TipsData;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.TipsDataBuilder;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes19.dex */
public final class LuckyDogTabOperator {
    public static final IOperator LIZ = IOperator.Companion.from(OperateLevel.Companion.createOperateLevel(1000, "LuckyDog TabView Operator"));

    public static void LIZ(final String str, final float f, final float f2, View.OnClickListener onClickListener) {
        IOperator iOperator;
        if (str != null && (iOperator = LIZ) != null) {
            iOperator.operate(new IconData(new Function1<IconDataBuilder, Unit>() { // from class: com.bytedance.ug.sdk.luckydog.adapter.manager.LuckyDogTabOperator$showTabIcon$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(IconDataBuilder iconDataBuilder) {
                    IconDataBuilder iconDataBuilder2 = iconDataBuilder;
                    iconDataBuilder2.setType(IconData.IconType.Url);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("file://");
                    sb.append(str);
                    iconDataBuilder2.setUrl(StringBuilderCache.release(sb));
                    iconDataBuilder2.setWidth(f);
                    iconDataBuilder2.setHeight(f2);
                    return Unit.INSTANCE;
                }
            }));
            IOperator.DefaultImpls.setClickAction$default(iOperator, onClickListener, false, 2, null);
        }
    }

    public static void LIZJ(final String str, final long j, final boolean z, final boolean z2) {
        IOperator iOperator;
        if (str != null && (iOperator = LIZ) != null) {
            iOperator.operate(new TipsData(new Function1<TipsDataBuilder, Unit>() { // from class: com.bytedance.ug.sdk.luckydog.adapter.manager.LuckyDogTabOperator$showTabTips$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(TipsDataBuilder tipsDataBuilder) {
                    TipsDataBuilder tipsDataBuilder2 = tipsDataBuilder;
                    tipsDataBuilder2.setContent(str);
                    long j2 = j;
                    if (j2 <= 0) {
                        j2 = Long.MAX_VALUE;
                    }
                    tipsDataBuilder2.setDuration(j2);
                    tipsDataBuilder2.setDismissWhenClick(z);
                    tipsDataBuilder2.setNeedStartAnimation(z2);
                    return Unit.INSTANCE;
                }
            }));
        }
    }

    public static void LIZIZ(final String str, final float f, final float f2, final boolean z, final boolean z2) {
        IOperator iOperator = LIZ;
        if (iOperator != null) {
            iOperator.operate(new LottieData(new Function1<LottieDataBuilder, Unit>() { // from class: com.bytedance.ug.sdk.luckydog.adapter.manager.LuckyDogTabOperator$showTabLottie$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(LottieDataBuilder lottieDataBuilder) {
                    int i;
                    LottieDataBuilder lottieDataBuilder2 = lottieDataBuilder;
                    lottieDataBuilder2.setType(LottieData.Type.File);
                    lottieDataBuilder2.setFilePath(str);
                    lottieDataBuilder2.setWidth(f);
                    lottieDataBuilder2.setHeight(f2);
                    if (z) {
                        i = UserPublishActiveness.INVALID_VALUE;
                    } else {
                        i = 0;
                    }
                    lottieDataBuilder2.setRepeatCount(i);
                    lottieDataBuilder2.setCancelWhenClick(z2);
                    return Unit.INSTANCE;
                }
            }));
        }
    }
}
