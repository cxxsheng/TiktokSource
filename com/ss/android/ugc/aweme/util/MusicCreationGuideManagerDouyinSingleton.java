package com.ss.android.ugc.aweme.util;

import X.C0CVC;
import X.C1028230cks;
import X.C1656440t67;
import X.C1675430tak;
import X.C1675440tal;
import X.C1675450tam;
import X.C1675460tan;
import X.C818010VwC;
import X.C818020VwD;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.ToolsDetailServiceImpl;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.miniapp.utils.MiniAppDataUtils;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.service.RelationService;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public final class MusicCreationGuideManagerDouyinSingleton implements IMusicCreationGuideManagerService {
    public static volatile MusicCreationGuideManagerDouyinSingleton LJIL;
    public WeakReference<Aweme> LIZ;
    public Integer LIZIZ;
    public final int LIZJ = 360000;
    public final String LIZLLL = "click_hint_music_cover";
    public final C1675430tak LJ = C1656440t67.LIZ;
    public final C1675460tan LJFF = new C1675460tan(false, 1, "", false, 0, 0, 0, false);
    public final C1675440tal LJI = C1675450tam.LIZ;
    public final boolean LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final String LJIIZILJ;
    public final String LJIJ;
    public final int LJIJI;
    public final int LJIJJ;
    public boolean LJIJJLI;

    public static MusicCreationGuideManagerDouyinSingleton LJIIIZ() {
        if (LJIL == null) {
            synchronized (MusicCreationGuideManagerDouyinSingleton.class) {
                if (LJIL == null) {
                    LJIL = new MusicCreationGuideManagerDouyinSingleton();
                }
            }
        }
        return LJIL;
    }

    @Override // com.ss.android.ugc.aweme.util.IMusicCreationGuideManagerService
    public final void LJIIIIZZ(Aweme aweme, String str) {
    }

    @Override // com.ss.android.ugc.aweme.util.IMusicCreationGuideManagerService
    public final boolean LIZIZ() {
        if (this.LJFF.LIZ() && this.LJII) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.util.IMusicCreationGuideManagerService
    public final boolean LJII() {
        if (this.LJI.LIZIZ() == 1) {
            return true;
        }
        return false;
    }

    public MusicCreationGuideManagerDouyinSingleton() {
        C818020VwD.LIZ.getClass();
        this.LJII = SettingsManager.getInstance().getBooleanValue("is_low_publish_activeness", false);
        this.LJIIIIZZ = 1;
        this.LJIIIZ = 2;
        this.LJIIJ = 86400000;
        this.LJIIJJI = "shown_music_id";
        this.LJIIL = "music_guide_times";
        this.LJIILIIL = "music_guide_times_about_friends";
        this.LJIILJJIL = "shown_times";
        this.LJIILL = "last_shown_time";
        this.LJIILLIIL = "music_cover_popup_fail";
        this.LJIIZILJ = MiPushCommandMessage.KEY_REASON;
        this.LJIJ = "group_id";
        this.LJIJI = 1;
        this.LJIJJ = 2;
    }

    @Subscribe
    public final void onEnterShootPage(C0CVC event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.areEqual(event.LIZ, this.LIZLLL);
    }

    @Override // com.ss.android.ugc.aweme.util.IMusicCreationGuideManagerService
    public final void LIZLLL(Aweme aweme) {
        Long lValueOf;
        if (aweme == null || aweme.getFollowStatus() != 2) {
            return;
        }
        Keva repo = Keva.getRepo(this.LJIILIIL);
        if (System.currentTimeMillis() / this.LJIIJ != repo.getLong(this.LJIILL, 0L) / this.LJIIJ) {
            repo.storeInt(this.LJIILJJIL, 0);
        }
        if (repo.getInt(this.LJIILJJIL, 0) < this.LJI.LIZJ()) {
            Keva repo2 = Keva.getRepo(this.LJIIJJI);
            if (System.currentTimeMillis() / this.LJIIJ != repo2.getLong(this.LJIILL, 0L) / this.LJIIJ) {
                repo2.clear();
            }
            Music music = aweme.getMusic();
            if (music != null) {
                lValueOf = Long.valueOf(music.getId());
            } else {
                lValueOf = null;
            }
            if (repo2.getLong(String.valueOf(lValueOf), 0L) != 0) {
                this.LJI.LIZ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.util.IMusicCreationGuideManagerService
    public final boolean LJI(Aweme aweme, boolean z) {
        return Intrinsics.areEqual(this.LJ.LIZ(), Boolean.TRUE);
    }

    public final void LJIIJ(int i, String str) {
        if (!this.LJIJJLI) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam(this.LJIIZILJ, String.valueOf(i));
            eventMapBuilder.appendParam(this.LJIJ, str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(this.LJIILLIIL, eventMapBuilder.builder(), "com.ss.android.ugc.aweme.util.MusicCreationGuideManagerDouyinSingleton", "com.ss.android.ugc.aweme.util.MusicCreationGuideManagerDouyinSingleton", "mocCoverFailReason", "(ILjava/lang/String;)V", "0");
            this.LJIJJLI = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.util.IMusicCreationGuideManagerService
    public final void LIZJ(Aweme aweme, String str) {
        String aid;
        String aid2;
        Aweme aweme2;
        Music music;
        int iIntValue;
        Aweme aweme3;
        if (Intrinsics.areEqual("homepage_hot", str)) {
            WeakReference<Aweme> weakReference = this.LIZ;
            if (weakReference != null && (aweme3 = weakReference.get()) != null) {
                aid = aweme3.getAid();
            } else {
                aid = null;
            }
            if (aweme != null) {
                aid2 = aweme.getAid();
            } else {
                aid2 = null;
            }
            if (Intrinsics.areEqual(aid, aid2)) {
                WeakReference<Aweme> weakReference2 = this.LIZ;
                if (weakReference2 != null && (aweme2 = weakReference2.get()) != null && (music = aweme2.getMusic()) != null && music.getUserCount() == 0) {
                    Integer num = this.LIZIZ;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    music.setUserCount(iIntValue);
                }
                this.LIZ = null;
                this.LIZIZ = null;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.util.IMusicCreationGuideManagerService
    public final void LIZ(String str, Aweme aweme, int i) {
        String aid;
        Aweme aweme2;
        if (aweme == null) {
            return;
        }
        if (Intrinsics.areEqual("homepage_hot", str)) {
            WeakReference<Aweme> weakReference = this.LIZ;
            if (weakReference != null && (aweme2 = weakReference.get()) != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid, aweme.getAid()) && i == this.LJFF.LJ() && (this.LJFF.LIZIZ() <= 0 || System.currentTimeMillis() - C818010VwC.LIZ.getLong("last_time_music_shown", 0L) > this.LJFF.LIZIZ() * this.LIZJ)) {
                Music music = aweme.getMusic();
                if (music == null) {
                    music = new Music();
                }
                if (this.LJFF.LIZJ()) {
                    if (music.getUserCount() > 0) {
                        music.getUserCount();
                    } else {
                        Integer num = this.LIZIZ;
                        if (num != null) {
                            num.intValue();
                        }
                    }
                    this.LJFF.LJFF();
                } else if (music.getDuration() > 0) {
                    music.getDuration();
                    this.LJFF.LIZLLL();
                }
            }
        }
        LIZLLL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.util.IMusicCreationGuideManagerService
    public final void LJ(Aweme aweme, String eventType, boolean z) {
        Integer numValueOf;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (aweme != null) {
            Integer numValueOf3 = null;
            if (LIZIZ() && Intrinsics.areEqual("homepage_hot", eventType) && !RelationService.INSTANCE.feedService().LIZIZ(aweme, eventType) && !aweme.isAd() && !C1028230cks.LIZ(aweme) && !MiniAppDataUtils.LIZIZ(aweme) && !ToolsDetailServiceImpl.LJJIJIIJI().LJIJ(aweme, eventType)) {
                this.LIZ = new WeakReference<>(aweme);
                Music music = aweme.getMusic();
                if (music != null) {
                    numValueOf2 = Integer.valueOf(music.getUserCount());
                } else {
                    numValueOf2 = null;
                }
                this.LIZIZ = numValueOf2;
            }
            if (LJI(null, true)) {
                this.LIZ = new WeakReference<>(aweme);
                Music music2 = aweme.getMusic();
                if (music2 != null) {
                    numValueOf = Integer.valueOf(music2.getUserCount());
                } else {
                    numValueOf = null;
                }
                this.LIZIZ = numValueOf;
                this.LJIJJLI = false;
            }
            if (LJII()) {
                this.LIZ = new WeakReference<>(aweme);
                Music music3 = aweme.getMusic();
                if (music3 != null) {
                    numValueOf3 = Integer.valueOf(music3.getUserCount());
                }
                this.LIZIZ = numValueOf3;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00fb  */
    @Override // com.ss.android.ugc.aweme.util.IMusicCreationGuideManagerService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.ss.android.ugc.aweme.feed.model.Aweme r9, java.lang.String r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.util.MusicCreationGuideManagerDouyinSingleton.LJFF(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, boolean):void");
    }
}
