package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips;

import X.C0W2T;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerLogic;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.awemepushapi.PushGuideMessage;
import com.ss.android.ugc.awemepushapi.PushGuideResponse;
import com.ss.android.ugc.awemepushapi.PushGuideSelection;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes38.dex */
public final class TabPushBannerLogic extends BasicPushBannerLogic {
    public IMPushBannerManager pushBannerManager;
    public String tagKey;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerLogic
    public IMPushBannerManager getPushBannerManager() {
        return this.pushBannerManager;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerLogic
    public String getTagKey() {
        return this.tagKey;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerLogic, com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        super.performShow();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        refreshBanner();
    }

    @Subscribe
    public final void onEnableImBannerDismissEvent(C0W2T c0w2t) {
        refreshBanner();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerLogic
    public void setPushBannerManager(IMPushBannerManager iMPushBannerManager) {
        Intrinsics.checkNotNullParameter(iMPushBannerManager, "<set-?>");
        this.pushBannerManager = iMPushBannerManager;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerLogic
    public void setTagKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tagKey = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabPushBannerLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.pushBannerManager = new IMPushBannerManager() { // from class: X.15HY
            public static C20536515Hk LIZIZ;
            public static int LIZJ;
            public static Runnable LIZLLL;
            public static boolean LJ;

            @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager
            public final String LIZLLL() {
                return "message_tab_banner";
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager
            public final C20536515Hk LIZ() {
                return LIZIZ;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager
            public final int LIZIZ() {
                return LIZJ;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager
            public final void LJII() {
                Runnable runnable = LIZLLL;
                if (runnable != null) {
                    runnable.run();
                }
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager
            public final Observable<PushGuideResponse> LJFF() {
                PushGuideManager.LIZ.getClass();
                return PushGuideManager.LJIIJJI("message_tab_banner");
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager
            public final void LJIIIZ(Runnable runnable) {
                LIZLLL = runnable;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager
            public final void LJIIJJI(int i) {
                LIZJ = i;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager
            public final void LJIIIIZZ(Map<String, String> map) {
                if (!LJ) {
                    PushGuideManager pushGuideManager = PushGuideManager.LIZ;
                    C20536515Hk c20536515Hk = LIZIZ;
                    pushGuideManager.getClass();
                    PushGuideManager.LJIJ("message_tab_banner", c20536515Hk, map);
                    LJ = true;
                }
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager
            public final boolean LJIIJ(PushGuideMessage data) {
                String selectionTitle;
                List<PushGuideSelection> selections;
                PushGuideSelection pushGuideSelection;
                Intrinsics.checkNotNullParameter(data, "data");
                if (LIZIZ != null || !LIZJ() || (selectionTitle = data.getSelectionTitle()) == null || (selections = data.getSelections()) == null || (pushGuideSelection = selections.get(0)) == null) {
                    return false;
                }
                LIZIZ = new C20536515Hk(selectionTitle, pushGuideSelection, data.getGroupId(), data.getExtraStr());
                return true;
            }
        };
        this.tagKey = "message_detail";
    }
}
