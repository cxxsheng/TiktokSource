package com.ss.android.ugc.aweme.social.relation.storytab.ui;

import X.C10Y1;
import X.C10Z6;
import X.C1D5L;
import android.view.View;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelperKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.ProfileBubbleManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class UnMateCanSeeStorySettingBubbleManager {
    public static final Map<String, Boolean> LIZJ = new LinkedHashMap();
    public static final Lazy<C10Z6> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(692));
    public final ProfileBubbleManager LIZ;
    public boolean LIZIZ;

    public UnMateCanSeeStorySettingBubbleManager(ProfileBubbleManager profileBubbleManager) {
        Intrinsics.checkNotNullParameter(profileBubbleManager, "profileBubbleManager");
        this.LIZ = profileBubbleManager;
    }

    public final void LIZ(int[] iArr, DuxPopover duxPopover, View view) {
        this.LIZIZ = true;
        UnMateCanSeeStorySettingBubbleBeats.LJ.getClass();
        ((C1D5L) UnMateCanSeeStorySettingBubbleBeats.LJI.getValue()).trigger();
        this.LIZ.LIZIZ = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show UnMateCanSeeStorySettingBubble location[0]:");
        sb.append(iArr[0]);
        sb.append(" location[1]:");
        sb.append(iArr[1]);
        C10Y1.LIZ(StringBuilderCache.release(sb));
        PopoverHelperKt.showPopoverSmartly(duxPopover, view, 80, true, 0.0f, 0, 0, false);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("story_tab_toast_show", new LinkedHashMap(), "com.ss.android.ugc.aweme.social.relation.storytab.ui.UnMateCanSeeStorySettingBubbleManager", "com.ss.android.ugc.aweme.social.relation.storytab.ui.UnMateCanSeeStorySettingBubbleManager", "mobBubbleShow", "()V", "0");
        String uid = AccountProxyService.userService().getCurUser().getUid();
        if (uid != null) {
            LIZJ.put(uid, Boolean.TRUE);
        }
    }
}
