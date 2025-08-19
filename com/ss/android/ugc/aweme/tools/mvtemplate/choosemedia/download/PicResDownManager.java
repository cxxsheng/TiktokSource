package com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.download;

import X.AbstractC708340Rjh;
import X.C019F;
import X.C019H;
import X.C1395270mIs;
import X.C1AOH;
import X.C2268221DjV;
import X.C3161014i;
import X.C703480Rbr;
import X.C708160RjP;
import X.C708190RjS;
import X.C708270Rja;
import X.C708410Rjo;
import X.C708430Rjq;
import X.C708440Rjr;
import X.C708450Rjs;
import X.C708470Rju;
import X.HandlerC285110Azi;
import X.InterfaceC708180RjR;
import X.InterfaceC708530Rk0;
import X.InterfaceC708570Rk4;
import Y.ACallableS396S0100000_9;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.effectplatform.MobEventFetchEffectProgressListener;
import com.ss.android.ugc.aweme.services.upload.IPhotoPreDownloadMusic;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.mvtemplate.choosemedia.music.AlbumPreMusicComponent;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvThemeData;
import com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.download.music.MusicCacheProcessor;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS290S0300000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class PicResDownManager {
    public static final /* synthetic */ int LJI = 0;
    public final FragmentActivity LIZ;
    public final HandlerC285110Azi LIZIZ;
    public volatile boolean LIZJ;
    public MvThemeData LIZLLL;
    public String LJ;
    public final C1AOH LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public PicResDownManager(FragmentActivity activity, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(lifecycleOwner != 0 ? lifecycleOwner : activity);
        QmiHandler.setName2(handlerC285110Azi, "PicResDownManager_<init>_handler");
        this.LIZIZ = handlerC285110Azi;
        this.LJFF = C2268221DjV.LIZ().LJLJLLL();
    }

    public final AbstractC708340Rjh LIZJ(C708160RjP c708160RjP, String str, final String str2, boolean z, InterfaceC708570Rk4 interfaceC708570Rk4) {
        final C708410Rjo c708410Rjo = new C708410Rjo(c708160RjP, new WeakReference(this.LIZ), interfaceC708570Rk4, null, null, null, null, null, null, null, 2040);
        c708410Rjo.LJIIJJI = str;
        C708470Rju c708470Rju = new C708470Rju(str2, c708410Rjo);
        C708450Rjs c708450Rjs = new C708450Rjs(str2, c708410Rjo);
        AbstractC708340Rjh abstractC708340Rjh = new AbstractC708340Rjh(c708410Rjo) { // from class: X.0Rjn
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c708410Rjo);
                Intrinsics.checkNotNullParameter(c708410Rjo, "data");
            }

            @Override // X.InterfaceC708230RjW
            public final void LIZ(Object obj) {
                MvThemeData mvThemeDataLIZIZ;
                if (obj instanceof ArrayList) {
                    if (SettingsManager.getInstance().getBooleanValue("enable_1080p_photo_mv", false)) {
                        mvThemeDataLIZIZ = LIZIZ(1080, (ArrayList) obj);
                    } else {
                        mvThemeDataLIZIZ = LIZIZ(OpenOptimizeTakePhotoMaxW.OPTION_W, (ArrayList) obj);
                    }
                    if (mvThemeDataLIZIZ != null) {
                        InterfaceC708230RjW interfaceC708230RjW = this.LIZIZ;
                        if (interfaceC708230RjW != null) {
                            interfaceC708230RjW.LIZ(mvThemeDataLIZIZ);
                            return;
                        }
                        return;
                    }
                    InterfaceC708230RjW interfaceC708230RjW2 = this.LIZIZ;
                    if (interfaceC708230RjW2 == null) {
                        return;
                    }
                    interfaceC708230RjW2.LIZ(((ArrayList) obj).get(0));
                    return;
                }
                C708410Rjo c708410Rjo2 = this.LIZ;
                C708160RjP c708160RjP2 = c708410Rjo2.LIZ;
                if (c708160RjP2 != null) {
                    c708160RjP2.LJIIIZ = "mv list pass error";
                    c708160RjP2.LJIIIIZZ = 3;
                }
                InterfaceC708570Rk4 interfaceC708570Rk42 = c708410Rjo2.LIZJ;
                if (interfaceC708570Rk42 == null) {
                    return;
                }
                interfaceC708570Rk42.onFailed();
            }

            public static MvThemeData LIZIZ(int i, ArrayList arrayList) {
                Object next;
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if ((next instanceof MvThemeData) && ((MvThemeData) next).h == i) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (!(next instanceof MvThemeData)) {
                    return null;
                }
                return (MvThemeData) next;
            }
        };
        AbstractC708340Rjh abstractC708340Rjh2 = new AbstractC708340Rjh(c708410Rjo) { // from class: X.0Rjl
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c708410Rjo);
                Intrinsics.checkNotNullParameter(c708410Rjo, "data");
            }

            @Override // X.InterfaceC708230RjW
            public final void LIZ(Object obj) {
                this.LIZJ.LIZIZ();
                C708160RjP c708160RjP2 = this.LIZ.LIZ;
                if (c708160RjP2 != null) {
                    c708160RjP2.LJIIJ = 2;
                }
                if (obj instanceof MvThemeData) {
                    final MvThemeData mvThemeData = (MvThemeData) obj;
                    Effect effect = mvThemeData.a;
                    Intrinsics.checkNotNullExpressionValue(effect, "getEffect(...)");
                    if (C708360Rjj.LIZ(effect)) {
                        long jLIZ = this.LIZJ.LIZ("download mv effect", "success by cache.");
                        C708410Rjo c708410Rjo2 = this.LIZ;
                        C708160RjP c708160RjP3 = c708410Rjo2.LIZ;
                        if (c708160RjP3 != null) {
                            c708160RjP3.LIZIZ = (int) jLIZ;
                        }
                        InterfaceC708570Rk4 interfaceC708570Rk42 = c708410Rjo2.LIZJ;
                        if (interfaceC708570Rk42 != null) {
                            interfaceC708570Rk42.LIZ(mvThemeData);
                            return;
                        }
                        return;
                    }
                    C0GU1 c0gu1 = this.LIZ.LJII;
                    if (c0gu1 == null) {
                        return;
                    }
                    c0gu1.fetchEffect(mvThemeData.a, new MobEventFetchEffectProgressListener(new IEffectDownloadProgressListener() { // from class: X.0Rjm
                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
                        public final void onProgress(Effect effect2, int i, long j) {
                            Intrinsics.checkNotNullParameter(effect2, "effect");
                        }

                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                        public final void onStart(Effect effect2) {
                            Intrinsics.checkNotNullParameter(effect2, "effect");
                        }

                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final void onSuccess(Effect effect2) {
                            Effect effect3 = effect2;
                            Intrinsics.checkNotNullParameter(effect3, "effect");
                            if (!C708360Rjj.LIZ(effect3)) {
                                getClass();
                                Task.callInBackground(new ACallableS396S0100000_9(effect3, 26));
                                long jLIZ2 = this.LIZ.LIZJ.LIZ("download mv effect", "failed.");
                                C708410Rjo c708410Rjo3 = this.LIZ.LIZ;
                                C708160RjP c708160RjP4 = c708410Rjo3.LIZ;
                                if (c708160RjP4 != null) {
                                    c708160RjP4.LIZIZ = (int) jLIZ2;
                                    c708160RjP4.LJIIIZ = "mv list is null";
                                    c708160RjP4.LJIIIIZZ = 3;
                                }
                                InterfaceC708570Rk4 interfaceC708570Rk43 = c708410Rjo3.LIZJ;
                                if (interfaceC708570Rk43 != null) {
                                    interfaceC708570Rk43.onFailed();
                                    return;
                                }
                                return;
                            }
                            long jLIZ3 = this.LIZ.LIZJ.LIZ("download mv effect", "success");
                            C708410Rjo c708410Rjo4 = this.LIZ.LIZ;
                            C708160RjP c708160RjP5 = c708410Rjo4.LIZ;
                            if (c708160RjP5 != null) {
                                c708160RjP5.LIZIZ = (int) jLIZ3;
                            }
                            InterfaceC708570Rk4 interfaceC708570Rk44 = c708410Rjo4.LIZJ;
                            if (interfaceC708570Rk44 == null) {
                                return;
                            }
                            interfaceC708570Rk44.LIZ(mvThemeData);
                        }

                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                        public final void onFail(Effect effect2, ExceptionResult e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            long jLIZ2 = this.LIZ.LIZJ.LIZ("download mv effect", "failed.");
                            C708160RjP c708160RjP4 = this.LIZ.LIZ.LIZ;
                            if (c708160RjP4 != null) {
                                c708160RjP4.LIZIZ = (int) jLIZ2;
                                c708160RjP4.LJIIIZ = e.getMsg();
                            }
                            C708410Rjo c708410Rjo3 = this.LIZ.LIZ;
                            C708160RjP c708160RjP5 = c708410Rjo3.LIZ;
                            if (c708160RjP5 != null) {
                                c708160RjP5.LJIIIIZZ = 3;
                            }
                            InterfaceC708570Rk4 interfaceC708570Rk43 = c708410Rjo3.LIZJ;
                            if (interfaceC708570Rk43 != null) {
                                interfaceC708570Rk43.onFailed();
                            }
                        }
                    }, "mv", false));
                    return;
                }
                long jLIZ2 = this.LIZJ.LIZ("download mv effect", "failed.");
                C708410Rjo c708410Rjo3 = this.LIZ;
                C708160RjP c708160RjP4 = c708410Rjo3.LIZ;
                if (c708160RjP4 != null) {
                    c708160RjP4.LIZIZ = (int) jLIZ2;
                    c708160RjP4.LJIIIZ = "mv list pass error";
                    c708160RjP4.LJIIIIZZ = 3;
                }
                InterfaceC708570Rk4 interfaceC708570Rk43 = c708410Rjo3.LIZJ;
                if (interfaceC708570Rk43 == null) {
                    return;
                }
                interfaceC708570Rk43.onFailed();
            }
        };
        c708470Rju.LIZIZ = c708450Rjs;
        c708450Rjs.LIZIZ = abstractC708340Rjh;
        abstractC708340Rjh.LIZIZ = abstractC708340Rjh2;
        if (z) {
            AbstractC708340Rjh abstractC708340Rjh3 = new AbstractC708340Rjh(str2, c708410Rjo) { // from class: X.0Rjg
                public final String LIZLLL;

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
                /* JADX WARN: Removed duplicated region for block: B:21:0x0065  */
                /* JADX WARN: Removed duplicated region for block: B:46:0x010d  */
                /* JADX WARN: Removed duplicated region for block: B:50:0x0123  */
                /* JADX WARN: Removed duplicated region for block: B:53:0x012c  */
                @Override // X.InterfaceC708230RjW
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(java.lang.Object r13) {
                    /*
                        Method dump skipped, instructions count: 336
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C708330Rjg.LIZ(java.lang.Object):void");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(c708410Rjo);
                    Intrinsics.checkNotNullParameter(str2, "panel");
                    Intrinsics.checkNotNullParameter(c708410Rjo, "data");
                    this.LIZLLL = str2;
                }
            };
            abstractC708340Rjh3.LIZIZ = c708470Rju;
            return abstractC708340Rjh3;
        }
        return c708470Rju;
    }

    public final C708440Rjr LIZIZ(C708160RjP c708160RjP, MusicModel musicModel, InterfaceC708530Rk0 interfaceC708530Rk0, List list, String str, String str2, int i) {
        final C708410Rjo c708410Rjo = new C708410Rjo(c708160RjP, new WeakReference(this.LIZ), null, interfaceC708530Rk0, list, str, str2, null, null, null, 896);
        c708410Rjo.LJIIL = musicModel;
        c708410Rjo.LJIJI = this.LJ;
        c708410Rjo.LJIJJ = i;
        C708440Rjr c708440Rjr = new C708440Rjr(c708410Rjo);
        AbstractC708340Rjh abstractC708340Rjh = new AbstractC708340Rjh(c708410Rjo) { // from class: X.0zRR
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c708410Rjo);
                Intrinsics.checkNotNullParameter(c708410Rjo, "data");
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
            /* JADX WARN: Removed duplicated region for block: B:18:0x0027  */
            @Override // X.InterfaceC708230RjW
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(final java.lang.Object r7) {
                /*
                    r6 = this;
                    boolean r0 = r7 instanceof com.ss.android.ugc.aweme.shortvideo.model.MusicModel
                    r5 = 0
                    if (r0 == 0) goto L24
                    r4 = r7
                    com.ss.android.ugc.aweme.shortvideo.model.MusicModel r4 = (com.ss.android.ugc.aweme.shortvideo.model.MusicModel) r4
                    if (r4 == 0) goto L25
                    java.lang.String r0 = r4.getExtra()
                    if (r0 != 0) goto L1a
                    com.ss.android.ugc.aweme.music.model.Music r0 = r4.getMusic()
                    if (r0 == 0) goto L25
                    java.lang.String r0 = r0.getExtra()
                L1a:
                    if (r0 != 0) goto L27
                    X.0RjW r0 = r6.LIZIZ
                    if (r0 == 0) goto L23
                    r0.LIZ(r7)
                L23:
                    return
                L24:
                    r4 = r5
                L25:
                    r0 = r5
                    goto L1a
                L27:
                    java.lang.String r3 = com.ss.android.ugc.musicprovider.util.RhythmMusicUtil.LIZ(r0)
                    if (r3 == 0) goto L78
                    int r0 = r3.length()
                    if (r0 == 0) goto L78
                    X.0lfC r2 = X.C1370670lfC.LIZIZ
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "[BeatDownload] ImageMusicBeatDownloadProcessor:downloadBeat musicTitle: "
                    r1.append(r0)
                    if (r4 == 0) goto L44
                    java.lang.String r5 = r4.getName()
                L44:
                    r1.append(r5)
                    com.bytedance.memoryx.StringBuilderCache.release(r1)
                    int r0 = X.C1G59.LIZ
                    java.lang.String r0 = "tag"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                    if (r4 == 0) goto L70
                    java.lang.String r1 = r4.getLocalPath()
                    if (r1 == 0) goto L70
                    int r0 = r1.length()
                    if (r0 == 0) goto L70
                    java.lang.String r2 = X.C1900290zRQ.LIZIZ(r1)
                    android.app.Application r1 = X.C2268221DjV.LIZIZ()
                    X.0zRS r0 = new X.0zRS
                    r0.<init>()
                    X.C1900290zRQ.LIZ(r1, r3, r2, r0)
                    return
                L70:
                    X.0RjW r0 = r6.LIZIZ
                    if (r0 == 0) goto L77
                    r0.LIZ(r7)
                L77:
                    return
                L78:
                    X.0RjW r0 = r6.LIZIZ
                    if (r0 == 0) goto L7f
                    r0.LIZ(r7)
                L7f:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1900300zRR.LIZ(java.lang.Object):void");
            }
        };
        C708430Rjq c708430Rjq = new C708430Rjq(c708410Rjo);
        c708440Rjr.LIZIZ = abstractC708340Rjh;
        abstractC708340Rjh.LIZIZ = c708430Rjq;
        return c708440Rjr;
    }

    public final MusicCacheProcessor LIZ(C708160RjP c708160RjP, InterfaceC708180RjR interfaceC708180RjR, List list, String str, String str2, MvThemeData mvThemeData, String str3, MusicModel musicModel, IPhotoPreDownloadMusic iPhotoPreDownloadMusic, boolean z, boolean z2, AlbumPreMusicComponent albumPreMusicComponent, boolean z3) {
        boolean z4;
        MusicModel musicModel2 = musicModel;
        C708270Rja c708270Rja = new C708270Rja(this, interfaceC708180RjR, mvThemeData);
        C708410Rjo c708410Rjo = new C708410Rjo(c708160RjP, new WeakReference(this.LIZ), null, c708270Rja, list, str, str2, str3, musicModel2, null, 1024);
        c708410Rjo.LJIILJJIL = iPhotoPreDownloadMusic;
        c708410Rjo.LJIILL = z;
        c708410Rjo.LJIILLIIL = z2;
        if (z3 && musicModel2 != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        c708410Rjo.LJIIZILJ = z4;
        c708410Rjo.LJIJ = albumPreMusicComponent;
        c708410Rjo.LJIJI = this.LJ;
        MusicCacheProcessor musicCacheProcessor = new MusicCacheProcessor(c708410Rjo);
        if (!c708410Rjo.LJIIZILJ) {
            musicModel2 = null;
        }
        musicCacheProcessor.LIZIZ = LIZIZ(c708160RjP, musicModel2, c708270Rja, list, str, str2, 0);
        return musicCacheProcessor;
    }

    public final void LIZLLL(C708160RjP c708160RjP, InterfaceC708180RjR interfaceC708180RjR, List<String> list, String str, MvThemeData mvThemeData, String str2, MusicModel musicModel, boolean z, String str3, IPhotoPreDownloadMusic iPhotoPreDownloadMusic, C708190RjS c708190RjS, AlbumPreMusicComponent albumPreMusicComponent, boolean z2) {
        boolean z3;
        boolean z4;
        Boolean boolValueOf;
        if (C703480Rbr.LIZ()) {
            C1395270mIs.LIZJ(0L, new ALambdaS290S0300000_16(this, interfaceC708180RjR, mvThemeData, 39));
            return;
        }
        if (list != null && list.size() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 && C3161014i.LIZ() == 3 && (!C019F.LIZ() || (boolValueOf = Boolean.valueOf(Keva.getRepo("TOOLS_PUBLISH_REPO_NAME").getBoolean("last_single_photo_publish_music_status_new", !C019H.LIZ()))) == null || !boolValueOf.booleanValue())) {
            C1395270mIs.LIZJ(0L, new ALambdaS290S0300000_16(this, interfaceC708180RjR, mvThemeData, 40));
            return;
        }
        if (z2) {
            LIZ(c708160RjP, interfaceC708180RjR, list, str, str3, mvThemeData, str2, musicModel, iPhotoPreDownloadMusic, false, !z, albumPreMusicComponent, z2).LIZ(null);
            return;
        }
        int i = c708190RjS.LIZ;
        if (i == 2) {
            C708270Rja c708270Rja = new C708270Rja(this, interfaceC708180RjR, mvThemeData);
            if (musicModel != null && FileUtils.LIZJ(str2)) {
                Intrinsics.checkNotNull(str2);
                c708270Rja.LIZ(musicModel, str2, true);
                return;
            } else {
                MusicModel musicModel2 = new MusicModel();
                musicModel2.setId(Long.MIN_VALUE);
                c708270Rja.LIZ(musicModel2, "", false);
                return;
            }
        }
        if (i == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        LIZ(c708160RjP, interfaceC708180RjR, list, str, str3, mvThemeData, str2, musicModel, iPhotoPreDownloadMusic, z4, !z, albumPreMusicComponent, false).LIZ(null);
    }
}
