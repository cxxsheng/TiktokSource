package com.ss.android.ugc.aweme.innerpush.api.banner;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushDismissReason;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes42.dex */
public interface IBannerWindow {
    void addBannerView(Activity activity, View view);

    void cancelTimer();

    void dismiss(InnerPushDismissReason innerPushDismissReason, boolean z, Function0<Unit> function0);

    long getLeftShowTime();

    boolean isLivePush();

    boolean isShowing();

    void removeBannerView(ViewGroup viewGroup);

    void restartTimer();

    void show(BannerInfo bannerInfo);

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void dismiss$default(IBannerWindow iBannerWindow, InnerPushDismissReason innerPushDismissReason, boolean z, Function0 function0, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    innerPushDismissReason = InnerPushDismissReason.UNKNOWN;
                }
                if ((i & 2) != 0) {
                    z = true;
                }
                if ((i & 4) != 0) {
                    function0 = null;
                }
                iBannerWindow.dismiss(innerPushDismissReason, z, function0);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dismiss");
        }
    }
}
