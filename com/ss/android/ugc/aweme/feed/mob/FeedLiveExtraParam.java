package com.ss.android.ugc.aweme.feed.mob;

import X.BinderC280170Ark;
import X.C445490HSe;
import X.C670810QCu;
import X.InterfaceC925600a5L;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.experiment.LiveRevLinkEnterOptConfig;
import com.ss.android.ugc.aweme.live.InteractFeedViewManager;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class FeedLiveExtraParam {
    @JvmStatic
    public static final void LIZJ(InteractFeedViewManager interactFeedViewManager, Bundle bundle) {
        String str;
        View feedView;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (interactFeedViewManager == null || (str = interactFeedViewManager.M) == null) {
            str = "";
        }
        bundle.putString("feed_live_enter_room_sei", str);
        Lazy lazy = ServiceCache.LIZ;
        if (((C670810QCu) ((InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class)).getLiveSettingValue("live_player_rev_smooth_enter_room", new C670810QCu())).LIZJ() && interactFeedViewManager != null && interactFeedViewManager.D == 2 && interactFeedViewManager != null && (feedView = interactFeedViewManager.getFeedView()) != null) {
            if (((Boolean) ((InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class)).getLiveSettingValue("live_pk_enter_lynx_reuse_enable", Boolean.TRUE)).booleanValue() || LiveRevLinkEnterOptConfig.enabled()) {
                C445490HSe.LIZIZ(bundle, "feed_live_rev_view_stub", new BinderC280170Ark(feedView));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0138  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(com.ss.android.ugc.aweme.live.InteractFeedViewManager r13, android.os.Bundle r14) {
        /*
            Method dump skipped, instructions count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.mob.FeedLiveExtraParam.LIZ(com.ss.android.ugc.aweme.live.InteractFeedViewManager, android.os.Bundle):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01d1  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(android.os.Bundle r12, X.InterfaceC909170Zeq r13, X.InterfaceC904330ZSy r14) {
        /*
            Method dump skipped, instructions count: 631
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.mob.FeedLiveExtraParam.LIZIZ(android.os.Bundle, X.0Zeq, X.0ZSy):void");
    }
}
