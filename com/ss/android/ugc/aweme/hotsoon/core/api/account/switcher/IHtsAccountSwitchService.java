package com.ss.android.ugc.aweme.hotsoon.core.api.account.switcher;

import android.app.Activity;
import com.bytedance.dux.popover.DuxPopover;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes14.dex */
public interface IHtsAccountSwitchService {
    boolean canShowAccountSwitchEntrance(HtsAccountSwitchEntranceScene htsAccountSwitchEntranceScene);

    void onAccountSwitchResult(boolean z);

    void onAccountSwitchVisible(boolean z);

    void onTriggerEntranceShow(HtsAccountSwitchEntranceScene htsAccountSwitchEntranceScene);

    DuxPopover tryShowBubble(Activity activity, Function0<Unit> function0, Function0<Unit> function02);
}
