package com.ss.android.ugc.aweme.hotsoon.core.api.account.switcher;

import android.app.Activity;
import com.bytedance.dux.popover.DuxPopover;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class HtsAccountSwitchServiceDefault implements IHtsAccountSwitchService {
    @Override // com.ss.android.ugc.aweme.hotsoon.core.api.account.switcher.IHtsAccountSwitchService
    public boolean canShowAccountSwitchEntrance(HtsAccountSwitchEntranceScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return false;
    }

    public boolean hasShownBubble() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.core.api.account.switcher.IHtsAccountSwitchService
    public void onAccountSwitchResult(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.core.api.account.switcher.IHtsAccountSwitchService
    public void onAccountSwitchVisible(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.core.api.account.switcher.IHtsAccountSwitchService
    public void onTriggerEntranceShow(HtsAccountSwitchEntranceScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.core.api.account.switcher.IHtsAccountSwitchService
    public DuxPopover tryShowBubble(Activity activity, Function0<Unit> function0, Function0<Unit> function02) {
        return null;
    }
}
