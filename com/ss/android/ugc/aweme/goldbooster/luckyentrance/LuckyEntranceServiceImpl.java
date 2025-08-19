package com.ss.android.ugc.aweme.goldbooster.luckyentrance;

import X.C1140770fgO;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.luckyentrance.ILuckyEntranceService;
import com.ss.android.ugc.aweme.top.right.TopRightEntranceServiceDummy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class LuckyEntranceServiceImpl implements ILuckyEntranceService {
    public static final C1140770fgO Companion = new Object() { // from class: X.0fgO
    };

    public void showLuckyBubble(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("展示福袋气泡内容:");
        sb.append(content);
        ALog.d("LuckyEntranceServiceImpl", StringBuilderCache.release(sb));
        View btnEntranceInTopRight = TopRightEntranceServiceDummy.LIZ().getBtnEntranceInTopRight();
        if (btnEntranceInTopRight != null && btnEntranceInTopRight.getVisibility() == 0) {
            realShowLuckyBubble(btnEntranceInTopRight, content, true);
            return;
        }
        View bottomLuckyEntranceView = GoldBoosterDowngradeImpl.LIZ().getBottomLuckyEntranceView();
        if (bottomLuckyEntranceView == null) {
            return;
        }
        realShowLuckyBubble(bottomLuckyEntranceView, content, false);
    }

    private final void realShowLuckyBubble(final View view, String str, boolean z) {
        Context context = view.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        DuxPopover.Builder builder = new DuxPopover.Builder((Activity) context);
        builder.setBubbleText(str);
        builder.setOnClickListener(new DuxPopover.OnBubbleClickListener() { // from class: X.0fdA
            @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleClickListener
            public final void clickBubble() {
                GoldBoosterDowngradeImpl.LIZ().onMoneyEntranceClick(view);
            }
        });
        DuxPopover duxPopoverBuild = builder.build();
        if (z) {
            int bubbledWidth = duxPopoverBuild.getBubbledWidth();
            int measuredWidth = view.getMeasuredWidth();
            int i = bubbledWidth / 2;
            duxPopoverBuild.show(view, 80, true, (int) (i + UIUtils.dip2Px(view.getContext(), 22.0f)), -((i - (measuredWidth / 2)) - ((int) UIUtils.dip2Px(view.getContext(), 2.0f))), (int) UIUtils.dip2Px(view.getContext(), 4.0f));
            return;
        }
        PopoverHelper.LIZ.showPopoverSmartly(duxPopoverBuild, view, 48, true, 0.0f, 0, -((int) UIUtils.dip2Px(view.getContext(), 8.0f)), false);
    }
}
