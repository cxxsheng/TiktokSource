package com.ss.android.ugc.aweme.feedliveshare.impl;

import X.AnonymousClass1477;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.api.service.FlsExpService;
import com.ss.android.ugc.aweme.feedliveshare.setting.FsFloatWindowExp;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FlsExpServiceImpl implements FlsExpService {
    public static volatile FlsExpServiceImpl LIZ;

    public static FlsExpServiceImpl LJIIJJI() {
        if (LIZ == null) {
            synchronized (FlsExpServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FlsExpServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.FlsExpService
    public final void LJIIIIZZ() {
    }

    public static FlsExpService LJIIJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(FlsExpService.class, false);
        if (serviceFromMap != null) {
            return (FlsExpService) serviceFromMap;
        }
        return LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.FlsExpService
    public final boolean LIZIZ() {
        if (AccountProxyService.userService().getCurUser().isOverseaNewUser()) {
            return false;
        }
        return LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.FlsExpService
    public final boolean LIZJ() {
        if (AccountProxyService.userService().getCurUser().isOverseaNewUser()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.FlsExpService
    public final boolean LJ() {
        if (AccountProxyService.userService().getCurUser().isOverseaNewUser()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.FlsExpService
    public final boolean LJFF() {
        if (AccountProxyService.userService().getCurUser().isOverseaNewUser() || SettingsManager.getInstance().getIntValue("rtv_feedshare_support_landscape", 1) != 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.FlsExpService
    public final boolean LJII() {
        if (AccountProxyService.userService().getCurUser().isOverseaNewUser() || !LJIILIIL()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.FlsExpService
    public final boolean LJIIIZ() {
        if (AccountProxyService.userService().getCurUser().isOverseaNewUser() || !LJIILIIL()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.FlsExpService
    public final boolean LIZ() {
        if (AccountProxyService.userService().getCurUser().isOverseaNewUser() || !LIZJ()) {
            return false;
        }
        if (Intrinsics.areEqual("co_play", "co_play")) {
            return SettingsManager.getInstance().getBooleanValue("co_play_watch_enable_create", true);
        }
        if (!Intrinsics.areEqual("co_play", "voip")) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.FlsExpService
    public final boolean LJIIL() {
        if (AccountProxyService.userService().getCurUser().isOverseaNewUser() || !canCreateFlsRoom() || !XrtcProxyServiceImpl.LJJIJ().LJIIL() || !FsFloatWindowExp.LIZIZ()) {
            return false;
        }
        return true;
    }

    public final boolean LJIILIIL() {
        if (AccountProxyService.userService().getCurUser().isOverseaNewUser() || !AccountProxyService.userService().isLogin() || ComplianceServiceProvider.teenModeService().isTeenModeON() || !canCreateFlsRoom() || !LIZJ()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.FlsExpService
    public final boolean canCreateFlsRoom() {
        Integer num;
        if (AccountProxyService.userService().getCurUser().isOverseaNewUser() || !ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getExperimentService().LIZJ() || !LIZJ()) {
            return false;
        }
        if (XrtcProxyServiceImpl.LJJIJ().LJIILJJIL(null)) {
            return true;
        }
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (num = (Integer) liveService.getLiveSettingValue("live_acquaintance_short_video_version", 0)) != null && num.intValue() == 1) {
            return SettingsManager.getInstance().getBooleanValue("co_play_watch_enable_create", true);
        }
        return SettingsManager.getInstance().getBooleanValue("play_remote_enable_create", true);
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.FlsExpService
    public final boolean LIZLLL(Aweme aweme) {
        Boolean bool;
        if (AccountProxyService.userService().getCurUser().isOverseaNewUser()) {
            return false;
        }
        if (!LJIILIIL() || !AnonymousClass1477.LJIIIZ(aweme)) {
            bool = Boolean.FALSE;
        } else {
            bool = Boolean.TRUE;
        }
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.FlsExpService
    public final boolean LJI(Aweme aweme) {
        Boolean bool;
        if (AccountProxyService.userService().getCurUser().isOverseaNewUser()) {
            return false;
        }
        if (!LJIILIIL()) {
            bool = Boolean.FALSE;
        } else if (aweme != null && !AnonymousClass1477.LJIIIZ(aweme)) {
            bool = Boolean.FALSE;
        } else {
            bool = Boolean.TRUE;
        }
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return false;
        }
        return true;
    }
}
