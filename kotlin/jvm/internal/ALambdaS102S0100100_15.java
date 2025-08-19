package kotlin.jvm.internal;

import X.AbstractC652560Pbv;
import X.C0PDC;
import X.C269880Ab9;
import X.C652510Pbq;
import X.C652520Pbr;
import X.C653560PdX;
import X.C653580PdZ;
import X.InterfaceC1162704Zy;
import X.InterfaceC652420Pbh;
import Y.AConsumerS102S0100000_15;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.model.bean.DownloadResourceType;
import com.bytedance.android.live.ktv.common.music.download.DownloadException;
import com.bytedance.android.live.soloktv.controller.PlayRecordHandler;
import com.bytedance.android.live.soloktv.music.download.DownloadServiceImpl;
import com.bytedance.android.live.soloktv.record.SoloKtvRecordManager;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytedance.ies.audiorecord.api.IAudioRecorder;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class ALambdaS102S0100100_15 extends Lambda implements Function3 {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0100100_15(DownloadServiceImpl downloadServiceImpl, long j, int i) {
        super(3);
        this.$t = i;
        this.l0 = downloadServiceImpl;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0100100_15(PlayRecordHandler playRecordHandler, long j, int i) {
        super(3);
        this.$t = i;
        this.l0 = playRecordHandler;
        this.j1 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS102S0100100_15 aLambdaS102S0100100_15, Object obj, Object obj2, Object obj3) {
        final MusicPanel panel = (MusicPanel) obj;
        final String str = (String) obj2;
        final String str2 = (String) obj3;
        Intrinsics.checkNotNullParameter(panel, "panel");
        Observable<Long> observableObserveOn = Observable.timer(((PlayRecordHandler) aLambdaS102S0100100_15.l0).delayStartBGM, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread());
        final PlayRecordHandler playRecordHandler = (PlayRecordHandler) aLambdaS102S0100100_15.l0;
        final long j = aLambdaS102S0100100_15.j1;
        Disposable disposableSubscribe = observableObserveOn.subscribe(new AConsumerS102S0100000_15((Function1) new Function1<Long, Unit>() { // from class: com.bytedance.android.live.soloktv.controller.PlayRecordHandler$handle$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Long l) throws JSONException {
                Long lValueOf;
                KtvMusic music;
                KtvMusic music2;
                Long lValueOf2;
                KtvMusic music3;
                KtvMusic music4;
                C653560PdX c653560PdX = C653560PdX.LIZ;
                MusicPanel musicPanel = panel;
                c653560PdX.getClass();
                boolean zLIZIZ = true ^ C653560PdX.LIZIZ(musicPanel, true);
                SoloKtvRecordManager soloKtvRecordManager = playRecordHandler.getSoloKtvRecordManager();
                MusicPanel musicPanel2 = panel;
                String str3 = str2;
                String str4 = str;
                long j2 = j;
                String strLJIJJ = null;
                if (zLIZIZ) {
                    long j3 = soloKtvRecordManager.LJIL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("startFullTrack ;; progress == ");
                    sb.append(soloKtvRecordManager.LJIL);
                    sb.append(" ;; music_id == ");
                    MusicPanel musicPanelLIZLLL = soloKtvRecordManager.LIZLLL();
                    if (musicPanelLIZLLL != null && (music4 = musicPanelLIZLLL.getMusic()) != null) {
                        lValueOf2 = Long.valueOf(music4.LJIILIIL());
                    } else {
                        lValueOf2 = null;
                    }
                    sb.append(lValueOf2);
                    sb.append(" ;; music_name == ");
                    MusicPanel musicPanelLIZLLL2 = soloKtvRecordManager.LIZLLL();
                    if (musicPanelLIZLLL2 != null && (music3 = musicPanelLIZLLL2.getMusic()) != null) {
                        strLJIJJ = music3.LJIJJ();
                    }
                    sb.append(strLJIJJ);
                    ALogger.i("solo_ktv_download_opt_tag", StringBuilderCache.release(sb));
                    IAudioRecorder iAudioRecorder = soloKtvRecordManager.LJJIII;
                    if (iAudioRecorder != null) {
                        iAudioRecorder.startFullTrack(j3);
                    }
                } else {
                    long j4 = soloKtvRecordManager.LJIL;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("startAccompanyTrack ;; progress == ");
                    sb2.append(soloKtvRecordManager.LJIL);
                    sb2.append(" ;; music_id == ");
                    MusicPanel musicPanelLIZLLL3 = soloKtvRecordManager.LIZLLL();
                    if (musicPanelLIZLLL3 != null && (music2 = musicPanelLIZLLL3.getMusic()) != null) {
                        lValueOf = Long.valueOf(music2.LJIILIIL());
                    } else {
                        lValueOf = null;
                    }
                    sb2.append(lValueOf);
                    sb2.append(" ;; music_name == ");
                    MusicPanel musicPanelLIZLLL4 = soloKtvRecordManager.LIZLLL();
                    if (musicPanelLIZLLL4 != null && (music = musicPanelLIZLLL4.getMusic()) != null) {
                        strLJIJJ = music.LJIJJ();
                    }
                    sb2.append(strLJIJJ);
                    ALogger.i("solo_ktv_download_opt_tag", StringBuilderCache.release(sb2));
                    IAudioRecorder iAudioRecorder2 = soloKtvRecordManager.LJJIII;
                    if (iAudioRecorder2 != null) {
                        iAudioRecorder2.startAccompanyTrack(j4);
                    }
                }
                C652520Pbr c652520Pbr = C652520Pbr.LIZ;
                String str5 = "";
                if (str3 == null) {
                    str3 = "";
                }
                if (str4 != null) {
                    str5 = str4;
                }
                c652520Pbr.LIZIZ(System.currentTimeMillis() - j2, musicPanel2, str3, str5);
                C652510Pbq c652510Pbq = C653580PdZ.G;
                C0PDC c0pdc = new C0PDC(DownloadResourceType.OTHER_RESOURCE, false);
                c652510Pbq.getClass();
                C652510Pbq.LIZJ(c0pdc);
                return Unit.INSTANCE;
            }
        }, 143));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, ((PlayRecordHandler) aLambdaS102S0100100_15.l0).compositeDisposable);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS102S0100100_15 aLambdaS102S0100100_15, Object obj, Object obj2, Object obj3) {
        String str = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        String str2 = (String) obj3;
        MusicPanel value = null;
        if (str != null) {
            PublishSubject<Boolean> publishSubject = ((DownloadServiceImpl) aLambdaS102S0100100_15.l0).LJ;
            if (publishSubject != null) {
                publishSubject.onNext(Boolean.TRUE);
            }
            InterfaceC652420Pbh interfaceC652420Pbh = ((DownloadServiceImpl) aLambdaS102S0100100_15.l0).LIZ;
            if (interfaceC652420Pbh != null) {
                AbstractC652560Pbv abstractC652560Pbv = new AbstractC652560Pbv() { // from class: X.0Pbm
                };
                C653580PdZ.G.getClass();
                InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
                if (interfaceC1162704ZyAl1 != null) {
                    value = interfaceC1162704ZyAl1.getValue();
                }
                interfaceC652420Pbh.LIZJ(abstractC652560Pbv, value, null, aLambdaS102S0100100_15.j1);
            }
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DownloadServiceImpl");
            sb.append(" :");
            sb.append("requestPersonalKaraokeMediaInfo success");
            sb.append(", invoke class :");
            sb.append(DownloadServiceImpl.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        } else {
            PublishSubject<Boolean> publishSubject2 = ((DownloadServiceImpl) aLambdaS102S0100100_15.l0).LJ;
            if (publishSubject2 != null) {
                publishSubject2.onError(new DownloadException("params error", null));
            }
            InterfaceC652420Pbh interfaceC652420Pbh2 = ((DownloadServiceImpl) aLambdaS102S0100100_15.l0).LIZ;
            if (interfaceC652420Pbh2 != null) {
                AbstractC652560Pbv abstractC652560Pbv2 = new AbstractC652560Pbv() { // from class: X.0Pbm
                };
                C653580PdZ.G.getClass();
                InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl12 = C652510Pbq.LIZ().al1();
                if (interfaceC1162704ZyAl12 != null) {
                    value = interfaceC1162704ZyAl12.getValue();
                }
                interfaceC652420Pbh2.LIZIZ(abstractC652560Pbv2, value, iIntValue, str2, "/webcast/ktv_profit/get_personal_karaoke_media_info/");
            }
            String strLIZIZ2 = C269880Ab9.LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("DownloadServiceImpl");
            sb2.append(" :");
            sb2.append("requestPersonalKaraokeMediaInfo failed");
            sb2.append(", invoke class :");
            sb2.append(DownloadServiceImpl.class.getSimpleName());
            ALogger.i(strLIZIZ2, StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }
}
