package com.ss.android.ugc.aweme.music.service;

import X.C1DNW;
import X.C1DQD;
import X.C1DQF;
import X.C1DQL;
import X.C1DQU;
import X.C1DR5;
import android.app.Activity;
import android.widget.Toast;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.ugc.aweme.music.aimusic.AIChooseMusicManager;
import com.ss.android.ugc.aweme.music.aimusic.IAIChooseMusicManager;
import com.ss.android.ugc.aweme.music.aimusic.ICollectMusicManager;
import com.ss.android.ugc.aweme.music.aimusic.IRecentMusicManager;
import com.ss.android.ugc.aweme.music.dependencies.IMusicInternalService;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MusicInternalServiceImpl implements IMusicInternalService {
    public static volatile MusicInternalServiceImpl LJFF;
    public AIChooseMusicManager LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(328));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(389));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(388));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(387));

    public static MusicInternalServiceImpl LJI() {
        if (LJFF == null) {
            synchronized (MusicInternalServiceImpl.class) {
                if (LJFF == null) {
                    LJFF = new MusicInternalServiceImpl();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.music.dependencies.IMusicInternalService
    public final IRecentMusicManager LIZ() {
        return (IRecentMusicManager) this.LIZJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.music.dependencies.IMusicInternalService
    public final C1DR5 LIZIZ() {
        return (C1DR5) this.LIZLLL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.music.dependencies.IMusicInternalService
    public final ICollectMusicManager LJ() {
        return (ICollectMusicManager) this.LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.music.dependencies.IMusicInternalService
    public final C1DNW LJFF() {
        return (C1DNW) this.LJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.music.dependencies.IMusicInternalService
    public final IAIChooseMusicManager LIZJ() {
        if (this.LIZ == null) {
            this.LIZ = new AIChooseMusicManager();
        }
        AIChooseMusicManager aIChooseMusicManager = this.LIZ;
        Intrinsics.checkNotNull(aIChooseMusicManager);
        return aIChooseMusicManager;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1DQC] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1DQF] */
    @Override // com.ss.android.ugc.aweme.music.dependencies.IMusicInternalService
    public final C1DQF LIZLLL(final C1DQD c1dqd) {
        final ?? r0 = new C1DQU() { // from class: X.1DQC
            @Override // X.C1DQU
            public final /* synthetic */ void Ex(MusicBuzModel musicBuzModel, long j) {
            }

            @Override // X.C1DQU
            public final /* synthetic */ void Kb() {
            }

            @Override // X.C1DQU
            public final /* synthetic */ void Ma(MusicBuzModel musicBuzModel) {
            }

            @Override // X.C1DQU
            public final boolean LLILLIZIL() {
                C1DQD c1dqd2 = c1dqd;
                Intrinsics.checkNotNull(c1dqd2);
                return c1dqd2.LLILLIZIL();
            }

            @Override // X.C1DQU
            public final Activity getCurActivity() {
                C1DQD c1dqd2 = c1dqd;
                Intrinsics.checkNotNull(c1dqd2);
                Activity curActivity = c1dqd2.getCurActivity();
                Intrinsics.checkNotNullExpressionValue(curActivity, "getCurActivity(...)");
                return curActivity;
            }

            @Override // X.C1DQU
            public final MusicBuzModel getModel() {
                C1DQD c1dqd2 = c1dqd;
                Intrinsics.checkNotNull(c1dqd2);
                MusicBuzModel model = c1dqd2.getModel();
                Intrinsics.checkNotNullExpressionValue(model, "getModel(...)");
                return model;
            }

            @Override // X.C1DQU
            public final void LLLLLIL(String musicPath, MusicBuzModel musicModel, String musicOrigin) {
                Intrinsics.checkNotNullParameter(musicPath, "musicPath");
                Intrinsics.checkNotNullParameter(musicModel, "musicModel");
                Intrinsics.checkNotNullParameter(musicOrigin, "musicOrigin");
                C1DQD c1dqd2 = c1dqd;
                Intrinsics.checkNotNull(c1dqd2);
                c1dqd2.LLLLLIL(musicPath, musicModel, musicOrigin);
            }
        };
        return new C1DQL(r0) { // from class: X.1DQF
            public Toast LJIILL;
            public final ArrayList<Integer> LJIILLIIL = new ArrayList<>();

            @Override // X.C1DQL, X.InterfaceC2199501Avx
            public final void onDestroy() {
                C1DQU c1dqu = this.LIZ;
                if (c1dqu != null) {
                    Downloader downloader = Downloader.getInstance(c1dqu.getCurActivity());
                    if (!CollectionUtils.isEmpty(this.LJIILLIIL)) {
                        Iterator<Integer> it = this.LJIILLIIL.iterator();
                        while (it.hasNext()) {
                            Integer next = it.next();
                            if (next != null) {
                                downloader.cancel(next.intValue());
                            }
                        }
                    }
                }
                super.onDestroy();
            }

            {
                this.LIZ = r0;
                this.LIZJ = new C1DQ3(null);
                this.LIZLLL = new C1DRO(true, true, true, "video_edit_page");
            }

            /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x006f  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x007a  */
            @Override // X.C1DQL
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZ(com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r7, android.content.Context r8) {
                /*
                    r6 = this;
                    r4 = 0
                    if (r7 == 0) goto L23
                    boolean r0 = r7.isPlayUrlValid()
                    if (r0 != 0) goto L23
                    r0 = 2131845175(0x7f116037, float:1.9323764E38)
                    java.lang.String r1 = r8.getString(r0)
                    android.widget.Toast r0 = r6.LJIILL
                    if (r0 == 0) goto L17
                    r0.cancel()
                L17:
                    android.widget.Toast r0 = android.widget.Toast.makeText(r8, r1, r4)
                    r6.LJIILL = r0
                    if (r0 == 0) goto L22
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(r0)
                L22:
                    return r4
                L23:
                    com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService r0 = com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt.LIZ()     // Catch: java.lang.Exception -> L32
                    com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig r0 = r0.LJIIIZ()     // Catch: java.lang.Exception -> L32
                    boolean r0 = r0.LJI()     // Catch: java.lang.Exception -> L32
                    if (r0 == 0) goto L41
                    goto L44
                L32:
                    r5 = move-exception
                    java.lang.String r3 = "c.s.a.u.aw.mu.aim.AIMusicDownloadPlayHelper"
                    java.lang.String r2 = "checkValidMusic"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r5)
                L41:
                    if (r7 == 0) goto L7e
                    goto L4e
                L44:
                    if (r7 == 0) goto L7e
                    com.ss.android.ugc.aweme.music.new_model.MusicBuzModel$MusicType r1 = r7.getMusicType()
                    com.ss.android.ugc.aweme.music.new_model.MusicBuzModel$MusicType r0 = com.ss.android.ugc.aweme.music.new_model.MusicBuzModel.MusicType.BAIDU
                    if (r1 == r0) goto L58
                L4e:
                    com.ss.android.ugc.aweme.music.model.Music r0 = r7.getMusic()
                    int r0 = r0.getMusicStatus()
                    if (r0 != 0) goto L7e
                L58:
                    com.ss.android.ugc.aweme.music.model.Music r0 = r7.music
                    java.lang.String r1 = r0.getOfflineDesc()
                    boolean r0 = android.text.TextUtils.isEmpty(r1)
                    if (r0 == 0) goto L6b
                    r0 = 2131845162(0x7f11602a, float:1.9323737E38)
                    java.lang.String r1 = r8.getString(r0)
                L6b:
                    android.widget.Toast r0 = r6.LJIILL
                    if (r0 == 0) goto L72
                    r0.cancel()
                L72:
                    android.widget.Toast r0 = android.widget.Toast.makeText(r8, r1, r4)
                    r6.LJIILL = r0
                    if (r0 == 0) goto L7d
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(r0)
                L7d:
                    return r4
                L7e:
                    r0 = 1
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1DQF.LIZ(com.ss.android.ugc.aweme.music.new_model.MusicBuzModel, android.content.Context):boolean");
            }
        };
    }
}
