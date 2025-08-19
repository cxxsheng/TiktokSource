package com.ss.android.ugc.aweme.feed.pause_mode.framework.service;

import X.C03XX;
import X.InterfaceC1659530tB6;
import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class AbsFeedPauseModePresenter implements C03XX {
    public View LIZ;
    public VideoItemParams LIZIZ;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS864S0100000_33(this, 332));

    @Override // X.C03XX
    public void LIZ() {
    }

    @Override // X.C03XX
    public void LIZIZ(String str) {
    }

    @Override // X.C03XX
    public void LIZJ() {
    }

    @Override // X.C03XX
    public boolean LJIIL() {
        return false;
    }

    @Override // X.C03XX
    public void onShow() {
    }

    @Override // X.C03XX
    public void onUnBind() {
    }

    public final InterfaceC1659530tB6 LJFF() {
        VideoItemParams videoItemParams = this.LIZIZ;
        if (videoItemParams != null) {
            return videoItemParams.mFeedContext;
        }
        return null;
    }

    public final FragmentActivity LJ() {
        Activity activityP;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        VideoItemParams videoItemParams = this.LIZIZ;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null) {
            activityP = interfaceC1659530tB6.getActivityP();
        } else {
            activityP = null;
        }
        if (!(activityP instanceof FragmentActivity)) {
            return null;
        }
        return (FragmentActivity) activityP;
    }

    @Override // X.C03XX
    public void LIZLLL(View view, VideoItemParams params) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = view;
        this.LIZIZ = params;
    }
}
