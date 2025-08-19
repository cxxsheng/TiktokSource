package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import X.C1AOH;
import X.C1AQI;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C426490GhA;
import X.C429090GlM;
import X.C620802Nn;
import X.C701690RXo;
import X.C715310Ruw;
import X.C752050TVg;
import X.InterfaceC426510GhC;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.musicStream.DraftRestoreDownloadMusicMobHelper;
import com.ss.android.ugc.aweme.setting.MockEffectPlatformOnDraftRestore;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.MusicRecommendControl;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftRepositoryUtilsKt;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.MusicRestoreHandler;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.MusicRestoreHandler$clearDraftMusic$2;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.vesdk.VEUtils;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS147S1200000_18;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes11.dex */
public final class MusicRestoreHandler implements InterfaceC426510GhC {
    public static final /* synthetic */ int LIZIZ = 0;
    public Disposable LIZ;

    @Override // X.InterfaceC426510GhC
    public final void LIZJ() {
        LJ();
        C2268221DjV.LIZ().LJLJLLL().LIZLLL();
    }

    public final void LJ() {
        Disposable disposable;
        Disposable disposable2 = this.LIZ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LIZ) != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC426510GhC
    public final void LIZLLL(C426490GhA params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ((LinkedHashMap) MusicRecommendControl.LIZ).clear();
        MusicRecommendControl.LIZJ("draft");
        C701690RXo.LJ().LJI(params.LIZ.LJJZ(), false);
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZ(C426490GhA params) {
        Intrinsics.checkNotNullParameter(params, "params");
        AwemeDraft awemeDraft = params.LIZ;
        AVMusic aVMusicLJJZ = awemeDraft.LJJZ();
        if (aVMusicLJJZ == null) {
            return C429090GlM.LJI;
        }
        if (aVMusicLJJZ.musicType == MusicModel.MusicType.LOCAL.ordinal()) {
            return C429090GlM.LJI;
        }
        String musicId = aVMusicLJJZ.getMusicId();
        boolean z = true;
        if (awemeDraft.LJLLI() != 1 && musicId != null && musicId.length() != 0) {
            String name = aVMusicLJJZ.getName();
            if (name != null && name.length() != 0) {
                z = false;
            }
            if (z) {
                params.LJ.put("should_fetch_detail", Boolean.FALSE);
                return C429090GlM.LJII;
            }
            try {
                LJFF(awemeDraft, aVMusicLJJZ);
                if (awemeDraft.LJJZZI() != null && VEUtils.checkAudioFile(awemeDraft.LJJZZI()) == 0) {
                    if (params.LJ.containsKey("has_checked_valid_music") && Intrinsics.areEqual(params.LJ.get("has_checked_valid_music"), Boolean.TRUE)) {
                        return C429090GlM.LJI;
                    }
                    params.LJ.put("should_fetch_detail", Boolean.FALSE);
                    Context context = params.LIZJ.get();
                    if (context == null) {
                        return C429090GlM.LJI;
                    }
                    if (NetworkUtils.isNetworkAvailable(context)) {
                        return C429090GlM.LJII;
                    }
                    return C429090GlM.LJI;
                }
                params.LJ.put("should_fetch_detail", Boolean.TRUE);
                return C429090GlM.LJII;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.rep.han1.res3.mus35", "chres2val3", "java/lang/Exception", ProfileManager.VERSION);
                CreativeStyleToastFactory.LIZJ(C2268221DjV.LIZIZ(), C2268221DjV.LIZIZ().getResources().getString(R.string.__res_0x7f112185));
                DraftRestoreDownloadMusicMobHelper.LIZ(musicId, e.getMessage());
                return C429090GlM.LJI;
            }
        }
        return C429090GlM.LJI;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(com.ss.android.ugc.aweme.draft.model.AwemeDraft r4, com.ss.android.ugc.aweme.shortvideo.AVMusic r5) {
        /*
            java.lang.String r0 = "music"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.musicStream.OdlDraftRestoreCheckMusicStreamUrl.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r3 = 0
            if (r0 == 0) goto L47
            X.0Sen r2 = X.C730780Sen.LIZ
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r5.playUrl
            if (r0 == 0) goto L45
            java.lang.String r1 = X.C414940G8r.LIZ(r0)
        L1e:
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r5.playUrl
            if (r0 == 0) goto L43
            java.lang.String r0 = r0.getUrlKey()
        L26:
            java.lang.String r1 = r2.LJFF(r1, r0)
            if (r1 == 0) goto L47
            int r0 = r1.length()
            if (r0 == 0) goto L47
            r3 = r1
        L33:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L42
            r4.LLLLL(r3)
            com.ss.android.ugc.aweme.shortvideo.AVMusic r0 = r4.LJJZ()
            r0.path = r3
        L42:
            return
        L43:
            r0 = r3
            goto L26
        L45:
            r1 = r3
            goto L1e
        L47:
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.1AOH r0 = r0.LJLJLLL()
            java.lang.String r1 = r0.LJIJJLI(r5)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L33
            r3 = r1
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.MusicRestoreHandler.LJFF(com.ss.android.ugc.aweme.draft.model.AwemeDraft, com.ss.android.ugc.aweme.shortvideo.AVMusic):void");
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZIZ(final C426490GhA params, final Function1<? super Integer, Unit> progressCallback) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        if (MockEffectPlatformOnDraftRestore.enable()) {
            params.LIZ.LLLLL(null);
            return C429090GlM.LJI;
        }
        final AwemeDraft awemeDraft = params.LIZ;
        AVMusic aVMusicLJJZ = awemeDraft.LJJZ();
        if (aVMusicLJJZ == null) {
            return C429090GlM.LJI;
        }
        final String musicId = aVMusicLJJZ.getMusicId();
        Intrinsics.checkNotNullExpressionValue(musicId, "<get-musicId>(...)");
        Boolean bool = (Boolean) params.LJ.get("should_fetch_detail");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        params.LJ.put("has_checked_valid_music", Boolean.TRUE);
        LJ();
        if (!zBooleanValue) {
            return C429090GlM.LJI;
        }
        DraftMobUtils.LJIILIIL(params.LIZ, false, "Music", null);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        C429090GlM c429090GlM = (C429090GlM) Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.MusicRestoreHandler$downloadResource$result$1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<C429090GlM> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                this.LIZ.LIZ = DraftRepositoryUtilsKt.LJ(progressCallback, 60L, 1.5d, new ALambdaS147S1200000_18((SingleEmitter) emitter, (SingleEmitter<C429090GlM>) params, (C426490GhA) musicId, (String) 1));
                DraftMonitorLog.LIZIZ("MusicRestoreHandler start download");
                C1AOH c1aoh = C2317371Fga.LJII;
                Application applicationLIZIZ = C2268221DjV.LIZIZ();
                Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
                final String str = musicId;
                final Ref.BooleanRef booleanRef2 = booleanRef;
                final C426490GhA c426490GhA = params;
                final MusicRestoreHandler musicRestoreHandler = this.LIZ;
                final AwemeDraft awemeDraft2 = awemeDraft;
                c1aoh.LJJIJIL(applicationLIZIZ, str, 1, false, null, new C1AQI() { // from class: X.0TVe
                    @Override // X.C1AQI
                    public final void onFailed(Exception exc) {
                        if (!booleanRef2.element) {
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("MusicRestoreHandler refreshAndDownload onFailed : ");
                        sb.append(exc);
                        sb.append(' ');
                        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                        emitter.onSuccess(C752050TVg.LIZ(str, c426490GhA.LIZJ));
                        musicRestoreHandler.LJ();
                        DraftRestoreDownloadMusicMobHelper.LIZIZ(str, exc.getMessage(), false);
                    }

                    @Override // X.C1AQI
                    public final void LIZ(AVMusic music) {
                        String strLJJIJIIJI;
                        Intrinsics.checkNotNullParameter(music, "music");
                        if (!booleanRef2.element) {
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("MusicRestoreHandler music invalid, id = ");
                        sb.append(music.id);
                        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                        MusicRestoreHandler musicRestoreHandler2 = musicRestoreHandler;
                        AwemeDraft draft = awemeDraft2;
                        musicRestoreHandler2.getClass();
                        Intrinsics.checkNotNullParameter(draft, "draft");
                        C0GFS c0gfs = C0GFS.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("clear draft music, id = ");
                        sb2.append(draft.LJJIJIIJI());
                        C1G59.LIZLLL(c0gfs, "music-invalid", StringBuilderCache.release(sb2));
                        draft.LLLLL(null);
                        draft.LLLLJI(null);
                        if (draft.LLJJLIIIJLLLLLLLZ()) {
                            draft.LLLLLILLIL(0);
                            draft.LLZIL(0);
                        }
                        C715310Ruw.LJ("", new ALambdaS848S0100000_17(draft, 368));
                        C2268221DjV.LIZ().LJLJLLL().LJIJ(true);
                        try {
                            strLJJIJIIJI = draft.LJJIJIIJI();
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.rep.han1.res3.mus35", "cledrmu", "java/lang/Throwable", ProfileManager.VERSION);
                            C0GFS c0gfs2 = C0GFS.LIZIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("failed: ");
                            sb3.append(C0TV9.LIZ(th));
                            C1G59.LJII(c0gfs2, "music-invalid", StringBuilderCache.release(sb3));
                        }
                        if (C416000GCt.LIZ()) {
                            BuildersKt.runBlocking(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), new MusicRestoreHandler$clearDraftMusic$2(strLJJIJIIJI, null));
                        } else {
                            C427270GiQ.LIZ.getClass();
                            AwemeDraft awemeDraftLJIL = ((C751210TSa) C427270GiQ.LIZ()).LJIL(strLJJIJIIJI);
                            if (awemeDraftLJIL != null) {
                                awemeDraftLJIL.LLLLL(null);
                                awemeDraftLJIL.LLLLJI(null);
                                C715310Ruw.LJ("", new ALambdaS848S0100000_17(awemeDraftLJIL, 370));
                            }
                            emitter.onSuccess(C429090GlM.LJI);
                            musicRestoreHandler.LJ();
                        }
                        C2268221DjV.LIZ().LJJLL();
                        C0TQ4.LIZLLL = true;
                        C1G59.LIZLLL(c0gfs, "music-invalid", "update musicModel to null");
                        emitter.onSuccess(C429090GlM.LJI);
                        musicRestoreHandler.LJ();
                    }

                    @Override // X.C1AQI
                    public final void LIZIZ(AVMusic music, String path) {
                        Intrinsics.checkNotNullParameter(path, "path");
                        Intrinsics.checkNotNullParameter(music, "music");
                        if (!booleanRef2.element) {
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("MusicRestoreHandler refreshAndDownload onSuccess path : ");
                        sb.append(path);
                        sb.append(' ');
                        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                        awemeDraft2.LLLLJI(music);
                        awemeDraft2.LJJZ().path = path;
                        awemeDraft2.LLLLL(path);
                        emitter.onSuccess(C429090GlM.LJI);
                        musicRestoreHandler.LJ();
                        DraftRestoreDownloadMusicMobHelper.LIZJ(str, false);
                    }
                });
                DraftMonitorLog.LIZIZ("MusicRestoreHandler end download");
            }
        }).timeout(10L, TimeUnit.SECONDS, new SingleSource() { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.MusicRestoreHandler$downloadResource$result$2
            @Override // io.reactivex.SingleSource
            public final void subscribe(final SingleObserver<? super C429090GlM> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                final Ref.BooleanRef booleanRef2 = booleanRef;
                final String str = musicId;
                final C426490GhA c426490GhA = params;
                final MusicRestoreHandler musicRestoreHandler = this;
                final AwemeDraft awemeDraft2 = awemeDraft;
                C620802Nn.LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.MusicRestoreHandler$downloadResource$result$2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() throws Resources.NotFoundException {
                        booleanRef2.element = false;
                        C2317371Fga.LJII.LJJJJIZL(str);
                        C715310Ruw.LJ("", new ALambdaS848S0100000_17(awemeDraft2, 371));
                        it.onSuccess(C752050TVg.LIZ(str, c426490GhA.LIZJ));
                        musicRestoreHandler.LJ();
                        String string = C2268221DjV.LIZIZ().getResources().getString(R.string.__res_0x7f112187);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        CreativeStyleToastFactory.LIZJ(C2268221DjV.LIZIZ(), string);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("MusicRestoreHandler timeout : ");
                        sb.append(str);
                        sb.append(' ');
                        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                        DraftRestoreDownloadMusicMobHelper.LIZIZ(str, string, false);
                        return Unit.INSTANCE;
                    }
                });
            }
        }).blockingGet();
        DraftMobUtils.LJIILIIL(params.LIZ, true, "Music", null);
        Intrinsics.checkNotNull(c429090GlM);
        return c429090GlM;
    }
}
