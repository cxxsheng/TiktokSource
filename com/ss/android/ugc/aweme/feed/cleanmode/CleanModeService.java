package com.ss.android.ugc.aweme.feed.cleanmode;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class CleanModeService implements ICleanModeService {
    public static final CleanModeService INSTANCE = new CleanModeService();
    public final /* synthetic */ ICleanModeService $$delegate_0 = CleanModeServiceImpl.LJJIIJZLJL();

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService
    public void checkXiaomiPushPermission(Context context) {
        this.$$delegate_0.checkXiaomiPushPermission(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService
    public boolean isActivityCleanModeOn(FragmentActivity fragmentActivity) {
        return this.$$delegate_0.isActivityCleanModeOn(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService
    public boolean isCleanModeOn(Fragment fragment, String str) {
        return this.$$delegate_0.isCleanModeOn(fragment, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService
    public void markXiaomiPushPermissionGranted() {
        this.$$delegate_0.markXiaomiPushPermissionGranted();
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService
    public void toggleCleanMode(Fragment fragment, String str, CleanModeCommand command) {
        Intrinsics.checkNotNullParameter(command, "command");
        this.$$delegate_0.toggleCleanMode(fragment, str, command);
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService
    public void toggleCleanMode(FragmentActivity fragmentActivity, String str, CleanModeCommand command) {
        Intrinsics.checkNotNullParameter(command, "command");
        this.$$delegate_0.toggleCleanMode(fragmentActivity, str, command);
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService
    public void toggleCleanModeInVH(Fragment fragment, String str, CleanModeCommand command) {
        Intrinsics.checkNotNullParameter(command, "command");
        this.$$delegate_0.toggleCleanModeInVH(fragment, str, command);
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService
    public void toggleHolderAlpha(Fragment fragment, String eventType, float f, boolean z) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.$$delegate_0.toggleHolderAlpha(fragment, eventType, f, z);
    }
}
