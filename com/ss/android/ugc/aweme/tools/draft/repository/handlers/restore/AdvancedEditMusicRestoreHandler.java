package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import X.C1AOH;
import X.C1AQI;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C426490GhA;
import X.C429090GlM;
import X.C710490RnA;
import X.InterfaceC426510GhC;
import android.app.Application;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftRepositoryUtilsKt;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AdvancedEditMusicRestoreHandler implements InterfaceC426510GhC {
    public static final /* synthetic */ int LIZLLL = 0;
    public final List<Music> LIZ = new ArrayList();
    public final List<Music> LIZIZ = new ArrayList();
    public Disposable LIZJ;

    @Override // X.InterfaceC426510GhC
    public final void LIZJ() {
    }

    public final void LJ() {
        Disposable disposable;
        Disposable disposable2 = this.LIZJ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LIZJ) != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC426510GhC
    public final void LIZLLL(C426490GhA params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZ(C426490GhA params) {
        Intrinsics.checkNotNullParameter(params, "params");
        AdvanceEditorModel advanceEditorModel = params.LIZ.LJJIJ().getAdvanceEditorModel();
        if (advanceEditorModel == null) {
            return C429090GlM.LJI;
        }
        ArrayList arrayList = new ArrayList();
        for (Music music : advanceEditorModel.getMusicList()) {
            if (music.getPlayUrl() != null) {
                ((ArrayList) this.LIZIZ).add(music);
            } else {
                arrayList.add(music);
            }
        }
        List<Music> list = this.LIZIZ;
        if (list != null && !list.isEmpty()) {
            for (Music music2 : this.LIZIZ) {
                String path = music2.getPath();
                if (path == null || VEUtils.checkAudioFile(path) != 0) {
                    ((ArrayList) this.LIZ).add(music2);
                }
            }
            if (((ArrayList) this.LIZ).isEmpty()) {
                return C429090GlM.LJI;
            }
            return C429090GlM.LJII;
        }
        return C429090GlM.LJI;
    }

    public static Pair LJFF(NLEModel nLEModel, Music music) {
        Iterator it = ((ArrayList) C710490RnA.LIZ(nLEModel)).iterator();
        NLETrackSlot nLETrackSlot = null;
        NLETrack nLETrack = null;
        while (it.hasNext()) {
            NLETrack nLETrack2 = (NLETrack) it.next();
            NLETrackSlot nLETrackSlotLJJJJLL = nLETrack2.LJJJJLL(music.getMid());
            if (nLETrackSlotLJJJJLL != null) {
                nLETrack = nLETrack2;
                nLETrackSlot = nLETrackSlotLJJJJLL;
            }
        }
        return new Pair(nLETrackSlot, nLETrack);
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZIZ(final C426490GhA params, final Function1<? super Integer, Unit> progressCallback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        LJ();
        DraftMobUtils.LJIILIIL(params.LIZ, false, "AdvancedEditMusic", null);
        C429090GlM c429090GlM = (C429090GlM) Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.AdvancedEditMusicRestoreHandler$downloadResource$result$1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<C429090GlM> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                this.LIZ.LIZJ = DraftRepositoryUtilsKt.LJ(progressCallback, 60L, 1.5d, new ALambdaS543S0200000_18((SingleEmitter) emitter, (SingleEmitter<C429090GlM>) params, (C426490GhA) 32));
                final AdvancedEditMusicRestoreHandler advancedEditMusicRestoreHandler = this.LIZ;
                List<Music> list = advancedEditMusicRestoreHandler.LIZIZ;
                final C426490GhA c426490GhA = params;
                Iterator it = ((ArrayList) list).iterator();
                final int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    final Music music = (Music) next;
                    C1AOH c1aoh = C2317371Fga.LJII;
                    Application applicationLIZIZ = C2268221DjV.LIZIZ();
                    Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
                    String mid = music.getMid();
                    if (mid == null) {
                        mid = "";
                    }
                    c1aoh.LJJIJIL(applicationLIZIZ, mid, 1, false, null, new C1AQI() { // from class: X.0TVd
                        @Override // X.C1AQI
                        public final void onFailed(Exception exc) {
                            if (i == ((ArrayList) advancedEditMusicRestoreHandler.LIZIZ).size() - 1) {
                                emitter.onSuccess(C752040TVf.LIZ(music.getMid(), c426490GhA.LIZJ));
                                advancedEditMusicRestoreHandler.LJ();
                            }
                        }

                        /* JADX WARN: Removed duplicated region for block: B:29:0x011d  */
                        /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
                        @Override // X.C1AQI
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LIZ(com.ss.android.ugc.aweme.shortvideo.AVMusic r20) {
                            /*
                                Method dump skipped, instructions count: 298
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C752020TVd.LIZ(com.ss.android.ugc.aweme.shortvideo.AVMusic):void");
                        }

                        @Override // X.C1AQI
                        public final void LIZIZ(AVMusic music2, String path) {
                            Intrinsics.checkNotNullParameter(path, "path");
                            Intrinsics.checkNotNullParameter(music2, "music");
                            if (i == ((ArrayList) advancedEditMusicRestoreHandler.LIZIZ).size() - 1) {
                                emitter.onSuccess(C429090GlM.LJI);
                                advancedEditMusicRestoreHandler.LJ();
                            }
                        }
                    });
                    i = i2;
                }
            }
        }).blockingGet();
        DraftMobUtils.LJIILIIL(params.LIZ, true, "AdvancedEditMusic", null);
        Intrinsics.checkNotNull(c429090GlM);
        return c429090GlM;
    }
}
