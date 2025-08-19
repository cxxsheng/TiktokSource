package com.ss.android.ugc.aweme.player.plugin.mediasession;

import X.C18RH;
import X.C19813612Xj;
import X.C21712719rW;
import X.C2193281Alv;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C2195581Apd;
import X.C2195731Aps;
import X.C2199941Awf;
import X.C2199951Awg;
import X.C2200011Awm;
import X.C2201321Ayt;
import X.InterfaceC2194661Ao9;
import X.InterfaceC2194751AoI;
import X.InterfaceC2194801AoN;
import X.InterfaceC2195061Aon;
import X.InterfaceC2195411ApM;
import X.InterfaceC2199061AvF;
import X.InterfaceC2199961Awh;
import X.InterfaceC2199991Awk;
import X.InterfaceC2200041Awp;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.net.Uri;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.music.model.MusicPreviewInfoStruct;
import com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.player.plugin.mediasession.notification.NotificationController;
import com.ss.android.ugc.aweme.player.plugin.mediasession.session.AndroidSessionController;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListenerRegistry;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes42.dex */
public final class MusicMediaSessionService extends C2195731Aps implements InterfaceC2195411ApM, IMusicQueueListener, InterfaceC2199061AvF, InterfaceC2199991Awk {
    public final Context a;
    public final C2199941Awf b;
    public final Lazy c;
    public final Lazy d;
    public NotificationController e;
    public AndroidSessionController f;
    public boolean g;

    @Override // X.InterfaceC2199061AvF
    public final void onBufferingUpdate(float f) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onCompletion() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChangedFast(long j) {
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlaylistChanged(InterfaceC2195061Aon interfaceC2195061Aon) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepare() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onRenderStart() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onVideoSizeChanged(int i, int i2) {
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean pause(C18RH c18rh) {
        return false;
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean seek() {
        return false;
    }

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public final void onUnRegister() {
        super.onUnRegister();
        InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2194661Ao9 != null) {
            interfaceC2194661Ao9.LJJJJZ(this);
            interfaceC2194661Ao9.LJJ(this);
        }
        IMusicQueueListenerRegistry iMusicQueueListenerRegistry = (IMusicQueueListenerRegistry) getService(InterfaceC2194801AoN.class);
        if (iMusicQueueListenerRegistry != null) {
            iMusicQueueListenerRegistry.removeMusicQueueListener(this);
        }
        release();
    }

    public final void LJJJLIIL() {
        AndroidSessionController androidSessionController = new AndroidSessionController(this.a, getNameSpace(), (ComponentName) this.d.getValue());
        Context context = this.a;
        String nameSpace = getNameSpace();
        C2199941Awf c2199941Awf = this.b;
        C2201321Ayt c2201321Ayt = c2199941Awf.LIZJ;
        InterfaceC2200041Awp interfaceC2200041Awp = c2199941Awf.LIZIZ;
        MediaSessionCompat.Token sessionToken = androidSessionController.d.getSessionToken();
        Intrinsics.checkNotNullExpressionValue(sessionToken, "getSessionToken(...)");
        this.e = new NotificationController(context, nameSpace, c2201321Ayt, interfaceC2200041Awp, sessionToken, (ComponentName) this.d.getValue());
        this.f = androidSessionController;
        LocalBroadcastManager.getInstance(this.a).registerReceiver((BroadcastReceiver) this.c.getValue(), new IntentFilter("player.plugin.mediasession.common.intent.filter.AWE_MEDIA_SESSION_BROADCAST"));
        this.g = true;
    }

    public final void LJJJLZIJ() {
        PlaybackState currentPlaybackState;
        AndroidSessionController androidSessionController = this.f;
        if (androidSessionController != null) {
            androidSessionController.LJIIIIZZ();
        }
        NotificationController notificationController = this.e;
        if (notificationController != null) {
            InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class);
            if (interfaceC2194661Ao9 == null || (currentPlaybackState = interfaceC2194661Ao9.LIZ()) == null) {
                currentPlaybackState = PlaybackState.PLAYBACK_STATE_STOPPED;
            }
            Intrinsics.checkNotNullParameter(currentPlaybackState, "currentPlaybackState");
            boolean zIsPlayingState = currentPlaybackState.isPlayingState();
            C2199951Awg c2199951Awg = notificationController.g;
            c2199951Awg.LIZ = Boolean.valueOf(zIsPlayingState);
            ServiceCenter serviceCenter = ServiceCenter.LIZ;
            String str = notificationController.b;
            serviceCenter.getClass();
            InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) ServiceCenter.LIZLLL(InterfaceC2194801AoN.class, str);
            if (interfaceC2194751AoI != null) {
                c2199951Awg.LIZIZ = Boolean.valueOf(interfaceC2194751AoI.LJJI(-1));
                c2199951Awg.LIZJ = Boolean.valueOf(interfaceC2194751AoI.LJI(-1));
            }
            notificationController.LJIIZILJ();
        }
    }

    public final void release() {
        Object objCreateFailure;
        InterfaceC2199961Awh interfaceC2199961Awh = this.b.LIZ;
        if (interfaceC2199961Awh != null) {
            interfaceC2199961Awh.release();
        }
        try {
            LocalBroadcastManager.getInstance(this.a).unregisterReceiver((C2200011Awm) this.c.getValue());
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.plu.med25.mus96", "rel", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C21712719rW c21712719rW = new C21712719rW("Dsp.MusicPlayerService");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Dsp.");
            sb.append("Dsp.MusicPlayerService");
            c21712719rW.LIZIZ(StringBuilderCache.release(sb), null, thM1869exceptionOrNullimpl);
        }
        NotificationController notificationController = this.e;
        if (notificationController != null) {
            notificationController.release();
        }
        this.e = null;
        AndroidSessionController androidSessionController = this.f;
        if (androidSessionController != null) {
            androidSessionController.release();
        }
        this.f = null;
        this.g = false;
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepared() {
        C2194581Ao1 current;
        long jCoerceAtMost;
        long playDuration;
        long duration;
        long jLongValue;
        C2194581Ao1 current2;
        IPlayable lunaOriginData;
        C2194581Ao1 current3;
        MusicPreviewInfoStruct previewInfoStruct;
        Long durationMs;
        AndroidSessionController androidSessionController = this.f;
        if (androidSessionController != null) {
            MediaMetadataCompat.Builder builderLJ = androidSessionController.LJ();
            ServiceCenter serviceCenter = ServiceCenter.LIZ;
            String str = androidSessionController.b;
            serviceCenter.getClass();
            InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) ServiceCenter.LIZLLL(InterfaceC2194801AoN.class, str);
            C2194581Ao1 c2194581Ao1 = null;
            if (interfaceC2194751AoI != null) {
                current = interfaceC2194751AoI.getCurrent();
            } else {
                current = null;
            }
            if (current != null) {
                jCoerceAtMost = current.getDuration();
                playDuration = current.getPlayDuration();
            } else {
                jCoerceAtMost = 0;
                playDuration = 0;
            }
            InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, androidSessionController.b);
            if (interfaceC2194661Ao9 != null) {
                duration = interfaceC2194661Ao9.getDuration();
            } else {
                duration = 0;
            }
            if (playDuration > 0) {
                jCoerceAtMost = playDuration;
            } else if (duration > 0) {
                jCoerceAtMost = duration;
            }
            InterfaceC2194751AoI interfaceC2194751AoI2 = (InterfaceC2194751AoI) ServiceCenter.LIZLLL(InterfaceC2194801AoN.class, androidSessionController.b);
            if (interfaceC2194751AoI2 != null && (current3 = interfaceC2194751AoI2.getCurrent()) != null && (previewInfoStruct = current3.getPreviewInfoStruct()) != null && (durationMs = previewInfoStruct.getDurationMs()) != null) {
                jLongValue = durationMs.longValue();
            } else {
                jLongValue = 30000;
            }
            if ((current instanceof MDLunaDataSource) && (lunaOriginData = ((MDLunaDataSource) current).getLunaOriginData()) != null && lunaOriginData.getIsPreviewDelegate()) {
                jCoerceAtMost = RangesKt___RangesKt.coerceAtMost(jCoerceAtMost, jLongValue);
            } else {
                InterfaceC2194751AoI interfaceC2194751AoI3 = (InterfaceC2194751AoI) ServiceCenter.LIZLLL(InterfaceC2194801AoN.class, androidSessionController.b);
                if (interfaceC2194751AoI3 != null) {
                    current2 = interfaceC2194751AoI3.getCurrent();
                } else {
                    current2 = null;
                }
                if (current2 instanceof C2194521Anv) {
                    c2194581Ao1 = current2;
                }
                if (C2193281Alv.LIZ(c2194581Ao1)) {
                    jCoerceAtMost = RangesKt___RangesKt.coerceAtMost(jLongValue, jCoerceAtMost);
                }
            }
            builderLJ.putLong("android.media.metadata.DURATION", jCoerceAtMost);
            androidSessionController.d.setMetadata(androidSessionController.LJ().build());
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayableChanged(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChanged(long j) {
        AndroidSessionController androidSessionController = this.f;
        if (androidSessionController != null) {
            androidSessionController.LJIIIIZZ();
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayerInfoSet(IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean play(C18RH c18rh) {
        LJJIII(true);
        return false;
    }

    @Override // X.InterfaceC2199991Awk
    public final C2194581Ao1 processPlayable(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
        return playable;
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean resume(C18RH c18rh) {
        LJJIII(true);
        return false;
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean stop(C18RH c18rh) {
        LJJIII(false);
        return false;
    }

    @Override // X.InterfaceC2199061AvF
    public final void onError(C2195581Apd errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        LJJIII(false);
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlayModeChanged(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        LJJJLZIJ();
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackStateChanged(PlaybackState currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        LJJJLZIJ();
    }

    @Override // X.InterfaceC2199061AvF
    public final void onSeekStateChanged(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
        LJJJLZIJ();
    }

    @Override // X.InterfaceC2195411ApM
    public final void LJIJJ(C2194581Ao1 dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        if (!this.g) {
            LJJJLIIL();
        }
        LJJJLL(dataSource);
        LJJJLZIJ();
    }

    @Override // X.InterfaceC2195411ApM
    public final void LJJIII(boolean z) {
        AndroidSessionController androidSessionController = this.f;
        if (androidSessionController != null) {
            androidSessionController.d.setActive(z);
        }
        NotificationController notificationController = this.e;
        if (notificationController != null) {
            notificationController.h = z;
            if (z) {
                notificationController.LJIIZILJ();
            } else {
                notificationController.LJIIJ();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0L4y] */
    public MusicMediaSessionService(Context mContext) {
        C2199941Awf c2199941Awf = new C2199941Awf(new InterfaceC2199961Awh() { // from class: X.0L4y
            public DataSource<CloseableReference<CloseableImage>> a;
            public final int b = Math.min(DeviceUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext()) / 3, 300);

            @Override // X.InterfaceC2199971Awi
            public final void release() {
                DataSource<CloseableReference<CloseableImage>> dataSource = this.a;
                if (dataSource != null) {
                    dataSource.close();
                }
                this.a = null;
            }

            @Override // X.InterfaceC2199961Awh
            public final void LJJJJL(String str, final Function1<? super Bitmap, Unit> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                DataSource<CloseableReference<CloseableImage>> dataSource = this.a;
                if (dataSource != null) {
                    dataSource.close();
                }
                if (str == null) {
                    return;
                }
                ImagePipeline imagePipeline = Fresco.getImagePipeline();
                ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
                int i = this.b;
                imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(i, i));
                DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = imagePipeline.fetchDecodedImage(imageRequestBuilderNewBuilderWithSource.build(), null);
                dataSourceFetchDecodedImage.subscribe(new BaseBitmapDataSubscriber() { // from class: X.0L4z
                    @Override // com.facebook.datasource.BaseDataSubscriber
                    public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource2) {
                        result.invoke(null);
                    }

                    @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
                    public final void onNewResultImpl(Bitmap bitmap) {
                        if (bitmap != null) {
                            result.invoke(bitmap.copy(bitmap.getConfig(), bitmap.isMutable()));
                        } else {
                            result.invoke(null);
                        }
                    }
                }, CallerThreadExecutor.getInstance());
                this.a = dataSourceFetchDecodedImage;
            }
        }, new C19813612Xj(), new C2201321Ayt());
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.a = mContext;
        this.b = c2199941Awf;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 956));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 957));
    }

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public final void onRegister(String namespcae) {
        Intrinsics.checkNotNullParameter(namespcae, "namespcae");
        super.onRegister(namespcae);
        InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2194661Ao9 != null) {
            interfaceC2194661Ao9.LJJJJI(this);
            interfaceC2194661Ao9.LJJJIL(this);
        }
        IMusicQueueListenerRegistry iMusicQueueListenerRegistry = (IMusicQueueListenerRegistry) getService(InterfaceC2194801AoN.class);
        if (iMusicQueueListenerRegistry != null) {
            iMusicQueueListenerRegistry.addMusicQueueListener(this);
        }
    }

    public final void LJJJLL(C2194581Ao1 dataSource) {
        long jLongValue;
        C2194581Ao1 current;
        IPlayable lunaOriginData;
        C2194581Ao1 current2;
        MusicPreviewInfoStruct previewInfoStruct;
        Long durationMs;
        AndroidSessionController androidSessionController = this.f;
        if (androidSessionController != null) {
            Intrinsics.checkNotNullParameter(dataSource, "dataSource");
            MediaMetadataCompat.Builder builderLJ = androidSessionController.LJ();
            builderLJ.putString("android.media.metadata.TITLE", dataSource.getSongName());
            builderLJ.putString("android.media.metadata.ALBUM", dataSource.getAlbumName());
            builderLJ.putString("android.media.metadata.ARTIST", dataSource.getArtistName());
            long duration = dataSource.getDuration();
            ServiceCenter serviceCenter = ServiceCenter.LIZ;
            String str = androidSessionController.b;
            serviceCenter.getClass();
            InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, str);
            if (interfaceC2194661Ao9 != null) {
                long duration2 = interfaceC2194661Ao9.getDuration();
                if (duration2 > 0) {
                    duration = duration2;
                }
            }
            InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) ServiceCenter.LIZLLL(InterfaceC2194801AoN.class, androidSessionController.b);
            if (interfaceC2194751AoI != null && (current2 = interfaceC2194751AoI.getCurrent()) != null && (previewInfoStruct = current2.getPreviewInfoStruct()) != null && (durationMs = previewInfoStruct.getDurationMs()) != null) {
                jLongValue = durationMs.longValue();
            } else {
                jLongValue = 30000;
            }
            if ((dataSource instanceof MDLunaDataSource) && (lunaOriginData = ((MDLunaDataSource) dataSource).getLunaOriginData()) != null && lunaOriginData.getIsPreviewDelegate()) {
                duration = RangesKt___RangesKt.coerceAtMost(duration, jLongValue);
            } else {
                InterfaceC2194751AoI interfaceC2194751AoI2 = (InterfaceC2194751AoI) ServiceCenter.LIZLLL(InterfaceC2194801AoN.class, androidSessionController.b);
                if (interfaceC2194751AoI2 != null) {
                    current = interfaceC2194751AoI2.getCurrent();
                } else {
                    current = null;
                }
                if (!(current instanceof C2194521Anv)) {
                    current = null;
                }
                if (C2193281Alv.LIZ(current)) {
                    duration = RangesKt___RangesKt.coerceAtMost(jLongValue, duration);
                }
            }
            builderLJ.putLong("android.media.metadata.DURATION", duration);
            builderLJ.putBitmap("android.media.metadata.ART", null);
            androidSessionController.d.setActive(true);
            androidSessionController.d.setMetadata(androidSessionController.LJ().build());
        }
        NotificationController notificationController = this.e;
        if (notificationController != null) {
            if (dataSource != null && dataSource.getReallyPlayable()) {
                C2199951Awg c2199951Awg = notificationController.g;
                c2199951Awg.LIZ = Boolean.FALSE;
                ServiceCenter serviceCenter2 = ServiceCenter.LIZ;
                String str2 = notificationController.b;
                serviceCenter2.getClass();
                InterfaceC2194751AoI interfaceC2194751AoI3 = (InterfaceC2194751AoI) ServiceCenter.LIZLLL(InterfaceC2194801AoN.class, str2);
                if (interfaceC2194751AoI3 != null) {
                    c2199951Awg.LIZIZ = Boolean.valueOf(interfaceC2194751AoI3.LJJI(-1));
                    c2199951Awg.LIZJ = Boolean.valueOf(interfaceC2194751AoI3.LJI(-1));
                }
                c2199951Awg.LIZLLL = dataSource.getSongName();
                c2199951Awg.LJ = dataSource.getArtistName();
                c2199951Awg.LJFF = dataSource.getAlbumName();
                c2199951Awg.LJI = null;
                notificationController.LJIIZILJ();
            } else {
                notificationController.release();
            }
        }
        InterfaceC2199961Awh interfaceC2199961Awh = this.b.LIZ;
        if (interfaceC2199961Awh != null) {
            interfaceC2199961Awh.LJJJJL(dataSource.getCoverUrl(), new ALambdaS930S0100000_46(this, 706));
        }
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
        if (c2194581Ao1 == null) {
            release();
            return;
        }
        if (!this.g) {
            LJJJLIIL();
        }
        LJJJLL(c2194581Ao1);
        LJJJLZIJ();
    }
}
