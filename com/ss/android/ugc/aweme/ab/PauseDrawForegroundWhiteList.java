package com.ss.android.ugc.aweme.ab;

import X.C687102fS;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("pause_draw_foreground_white_list_item")
/* loaded from: classes.dex */
public final class PauseDrawForegroundWhiteList {
    public static final PauseDrawForegroundWhiteList LIZ = new PauseDrawForegroundWhiteList();

    @Group(isDefault = true, value = "默认白名单列表")
    public static final C687102fS[] LIZIZ = {new C687102fS("com.ss.android.ugc.aweme.detail.ui.DetailActivity", 300, 0), new C687102fS("com.ss.android.ugc.aweme.search.activity.SearchResultActivity", 300, 0), new C687102fS("com.bytedance.ies.ugc.aweme.photos.detail.flow.page.FlowPageActivity", 300, 0), new C687102fS("com.bytedance.ies.ugc.aweme.slides.minidetail.SlidesMiniDetailActivity", 300, 0), new C687102fS("com.bytedance.ies.ugc.aweme.photos.detail.slides.detail.SlidesDetailActivity", 300, 0), new C687102fS("com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity", 300, 0), new C687102fS("com.bytedance.android.shopping.orderlist.list.container.OrderListActivity", 300, 0), new C687102fS("com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordNewActivity", 300, 0), new C687102fS("com.ss.android.ugc.aweme.live.LivePlayActivity", 0, 0), new C687102fS("com.ss.android.ugc.aweme.live.LivePlayActivityV2", 0, 0)};
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((PauseDrawForegroundWhiteList$configValue$2) new Function0<C687102fS[]>() { // from class: com.ss.android.ugc.aweme.ab.PauseDrawForegroundWhiteList$configValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C687102fS[] invoke() {
            try {
                ABManager aBManager = ABManager.getInstance();
                C687102fS[] c687102fSArr = PauseDrawForegroundWhiteList.LIZIZ;
                C687102fS[] c687102fSArr2 = (C687102fS[]) aBManager.getValueSafely(true, "pause_draw_foreground_white_list_item", 31744, C687102fS[].class, c687102fSArr);
                if (c687102fSArr2 == null) {
                    PauseDrawForegroundWhiteList.LIZ.getClass();
                    return c687102fSArr;
                }
                return c687102fSArr2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ab.PauseDrawForegroundWhiteList$configValue$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                PauseDrawForegroundWhiteList.LIZ.getClass();
                return PauseDrawForegroundWhiteList.LIZIZ;
            }
        }
    });
}
