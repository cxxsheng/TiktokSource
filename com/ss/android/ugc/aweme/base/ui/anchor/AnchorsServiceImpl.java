package com.ss.android.ugc.aweme.base.ui.anchor;

import X.C1690690tzM;
import X.C16B6;
import X.C21567719Ma;
import X.C21567819Mb;
import X.C21567919Mc;
import X.C21568119Me;
import X.HandlerC21568019Md;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.requesttask.idle.AnchorListRequest;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AnchorsServiceImpl implements IAnchorsService {
    public static final C21567819Mb LIZ = new C21567819Mb();
    public static final Lazy<C21567919Mc> LIZIZ = LazyKt__LazyJVMKt.lazy((AnchorsServiceImpl$Companion$manager$2) new Function0<C21567919Mc>() { // from class: com.ss.android.ugc.aweme.base.ui.anchor.AnchorsServiceImpl$Companion$manager$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C21567919Mc invoke() {
            return new C21567919Mc();
        }
    });
    public static boolean LIZJ;
    public static volatile AnchorsServiceImpl LIZLLL;

    public static AnchorsServiceImpl LIZIZ() {
        if (LIZLLL == null) {
            synchronized (AnchorsServiceImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new AnchorsServiceImpl();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.IAnchorsService
    public final LegoRequest getAnchorListRequest() {
        return new AnchorListRequest();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.IAnchorsService
    public final boolean isLogin() {
        return AccountService.LIZLLL().userService().isLogin();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.IAnchorsService
    public final void setOtherAnchorIsPlaying() {
        LIZJ = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying();
    }

    public static IAnchorsService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAnchorsService.class, false);
        if (serviceFromMap != null) {
            return (IAnchorsService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.IAnchorsService
    public final void initVideoPlayTaskManager() {
        LIZ.getClass();
        C21567919Mc c21567919McLIZ = C21567819Mb.LIZ();
        c21567919McLIZ.LIZIZ = 0;
        if (!c21567919McLIZ.LIZ.isEmpty()) {
            HandlerC21568019Md handlerC21568019Md = c21567919McLIZ.LIZJ;
            handlerC21568019Md.getClass();
            if (!QmiHandler.hasMessages2(handlerC21568019Md, 1)) {
                handlerC21568019Md.sendEmptyMessage(1);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.IAnchorsService
    public final void onPlayCompleted() {
        LIZ.getClass();
        C21567919Mc c21567919McLIZ = C21567819Mb.LIZ();
        c21567919McLIZ.LIZIZ++;
        if (c21567919McLIZ.LIZ.isEmpty()) {
            HandlerC21568019Md handlerC21568019Md = c21567919McLIZ.LIZJ;
            handlerC21568019Md.getClass();
            if (QmiHandler.hasMessages2(handlerC21568019Md, 1)) {
                QmiHandler.removeMessages2(handlerC21568019Md, 1);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.IAnchorsService
    public final void resetVideoPlayTaskManager() {
        LIZ.getClass();
        C21567919Mc c21567919McLIZ = C21567819Mb.LIZ();
        c21567919McLIZ.LIZIZ = 0;
        c21567919McLIZ.LIZ.clear();
        HandlerC21568019Md handlerC21568019Md = c21567919McLIZ.LIZJ;
        handlerC21568019Md.getClass();
        if (QmiHandler.hasMessages2(handlerC21568019Md, 1)) {
            QmiHandler.removeMessages2(handlerC21568019Md, 1);
        }
        c21567919McLIZ.LIZJ.s = 1000L;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.IAnchorsService
    public final void setHeartBeat(long j) {
        LIZ.getClass();
        C21567819Mb.LIZ().LIZJ.s = j;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.IAnchorsService
    public final void registerObserverTask(Function1<? super Long, Unit> callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        LIZ.getClass();
        C21567919Mc c21567919McLIZ = C21567819Mb.LIZ();
        C21567719Ma c21567719Ma = new C21567719Ma();
        c21567719Ma.LIZLLL = callBack;
        C21568119Me c21568119Me = new C21568119Me(c21567719Ma.LIZ, c21567719Ma.LIZIZ, c21567719Ma.LIZJ, callBack, c21567719Ma.LJ);
        c21567919McLIZ.getClass();
        if (!c21567919McLIZ.LIZ.contains(c21568119Me)) {
            c21567919McLIZ.LIZ.add(c21568119Me);
            HandlerC21568019Md handlerC21568019Md = c21567919McLIZ.LIZJ;
            handlerC21568019Md.getClass();
            if (!QmiHandler.hasMessages2(handlerC21568019Md, 1)) {
                handlerC21568019Md.sendEmptyMessage(1);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.IAnchorsService
    public final void tryPauseVideo(String str) {
        if (str == null) {
            return;
        }
        switch (str.hashCode()) {
            case -1289597002:
                if (!str.equals("homepage_familiar")) {
                    return;
                }
                break;
            case -1271119582:
                if (!str.equals("homepage_follow")) {
                    return;
                }
                break;
            case -562830579:
                if (!str.equals("personal_homepage")) {
                    return;
                }
                break;
            case 809483594:
                if (!str.equals("others_homepage")) {
                    return;
                }
                break;
            case 1691937916:
                if (!str.equals("homepage_hot")) {
                    return;
                }
                break;
            default:
                return;
        }
        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.IAnchorsService
    public final void appendAnchorParams(C16B6 c16b6, Function2<? super String, ? super String, Unit> append) {
        Intrinsics.checkNotNullParameter(append, "append");
        if (c16b6 != null) {
            QUIModuleBusinessScene qUIModuleBusinessScene = c16b6.LIZ;
            if (qUIModuleBusinessScene != null) {
                if (qUIModuleBusinessScene == QUIModuleBusinessScene.COMMENT) {
                    append.invoke("show_from", "comment_panel");
                }
                if (qUIModuleBusinessScene == QUIModuleBusinessScene.FEED_LAYER_MASK) {
                    append.invoke("show_from", "title_toast");
                }
                if (qUIModuleBusinessScene == QUIModuleBusinessScene.RELATED_VIDEO) {
                    append.invoke("show_from", "related_video_page");
                }
                if (qUIModuleBusinessScene == QUIModuleBusinessScene.FEED_PLAYER_CTRL) {
                    append.invoke("show_from", "player_ctrl_mode");
                }
            }
            PhotosService.LIZIZ.LJJLIIIJJIZ(c16b6.LIZIZ, append);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.IAnchorsService
    public final void tryResumeVideo(String str, boolean z) {
        if ((!z && !LIZJ) || str == null) {
            return;
        }
        switch (str.hashCode()) {
            case -1289597002:
                if (!str.equals("homepage_familiar")) {
                    return;
                }
                break;
            case -1271119582:
                if (!str.equals("homepage_follow")) {
                    return;
                }
                break;
            case -562830579:
                if (!str.equals("personal_homepage")) {
                    return;
                }
                break;
            case 809483594:
                if (!str.equals("others_homepage")) {
                    return;
                }
                break;
            case 1691937916:
                if (!str.equals("homepage_hot")) {
                    return;
                }
                break;
            default:
                return;
        }
        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.IAnchorsService
    public final String appendUrlParamForMomentMemory(String str, String str2, String shootWay) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        return MomentService.INSTANCE.appendUrlParamForMomentMemory(str, str2, shootWay);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.IAnchorsService
    public final void registerTask(long j, Runnable callBack, Integer num, Boolean bool) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        LIZ.getClass();
        C21567919Mc c21567919McLIZ = C21567819Mb.LIZ();
        C21567719Ma c21567719Ma = new C21567719Ma();
        if (j <= 0) {
            j = 1;
        }
        c21567719Ma.LIZ = j;
        c21567719Ma.LIZJ = callBack;
        boolean zBooleanValue = false;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        c21567719Ma.LIZIZ = iIntValue;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        }
        c21567719Ma.LJ = zBooleanValue;
        C21568119Me c21568119Me = new C21568119Me(c21567719Ma.LIZ, c21567719Ma.LIZIZ, c21567719Ma.LIZJ, c21567719Ma.LIZLLL, zBooleanValue);
        c21567919McLIZ.getClass();
        if (!c21567919McLIZ.LIZ.contains(c21568119Me)) {
            c21567919McLIZ.LIZ.add(c21568119Me);
            HandlerC21568019Md handlerC21568019Md = c21567919McLIZ.LIZJ;
            handlerC21568019Md.getClass();
            if (!QmiHandler.hasMessages2(handlerC21568019Md, 1)) {
                handlerC21568019Md.sendEmptyMessage(1);
            }
        }
    }
}
