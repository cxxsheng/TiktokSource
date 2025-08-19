package com.ss.android.ugc.aweme.feed.cleanmode;

import X.C409790FvK;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class CleanModeExecutor implements ICleanModeExecutor {
    public static final CleanModeExecutor INSTANCE = new CleanModeExecutor();
    public final /* synthetic */ ICleanModeExecutor $$delegate_0 = CleanModeServiceImpl.LJJIIJ();

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor
    public CleanModeCommand getLastCommand(Fragment fragment, String str) {
        return this.$$delegate_0.getLastCommand(fragment, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor
    public CleanModeCommand getLastCommand(FragmentActivity fragmentActivity) {
        return this.$$delegate_0.getLastCommand(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor
    public CleanModeCommand getLatestCommandByRequest(Fragment fragment, String str, String str2) {
        return this.$$delegate_0.getLatestCommandByRequest(fragment, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor
    public void observeHolderAlpha(Fragment fragment, String str, Observer<C409790FvK> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.$$delegate_0.observeHolderAlpha(fragment, str, observer);
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor
    public void observeHolderClean(Fragment fragment, String str, Observer<CleanModeCommand> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.$$delegate_0.observeHolderClean(fragment, str, observer);
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor
    public void observeHolderClean(FragmentActivity fragmentActivity, String str, Observer<CleanModeCommand> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.$$delegate_0.observeHolderClean(fragmentActivity, str, observer);
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor
    public void observeNonHolderClean(Fragment fragment, String str, Observer<CleanModeCommand> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.$$delegate_0.observeNonHolderClean(fragment, str, observer);
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor
    public void observeNonHolderClean(FragmentActivity fragmentActivity, Observer<CleanModeCommand> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.$$delegate_0.observeNonHolderClean(fragmentActivity, observer);
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor
    public void removeHolderAlphaObserver(Fragment fragment, String str, Observer<C409790FvK> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.$$delegate_0.removeHolderAlphaObserver(fragment, str, observer);
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor
    public void removeHolderCleanObserver(Fragment fragment, String str, Observer<CleanModeCommand> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.$$delegate_0.removeHolderCleanObserver(fragment, str, observer);
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor
    public void removeNonHolderCleanObserver(FragmentActivity fragmentActivity, Observer<CleanModeCommand> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.$$delegate_0.removeNonHolderCleanObserver(fragmentActivity, observer);
    }
}
