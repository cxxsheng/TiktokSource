package kotlin.jvm.internal;

import O.O;
import X.AbstractC19783912Ly;
import X.AbstractC650910PYg;
import X.C0AZG;
import X.C0CKT;
import X.C0P9F;
import X.C0PRG;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C269880Ab9;
import X.C644280P8t;
import X.C644940PBh;
import X.C648740PPx;
import X.C651380Pa1;
import X.C652410Pbg;
import X.C652510Pbq;
import X.C652520Pbr;
import X.C653470PdO;
import X.C653490PdQ;
import X.C653580PdZ;
import X.C653890Pe4;
import X.C653900Pe5;
import X.C653970PeC;
import X.C661500PqL;
import X.C936650aNA;
import X.C936910aNa;
import X.InterfaceC652430Pbi;
import Y.AConsumerS102S0100000_15;
import android.util.Log;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.broadcast.stream.CaptureImageUploadController;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveEventMonitorUtils;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.ktv.common.midi.KSongToneLinesView;
import com.bytedance.android.live.ktv.common.midi.KtvMidiView;
import com.bytedance.android.live.ktv.common.midi.v2.KtvMidiViewV2;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.soloktv.controller.PlayRecordHandler;
import com.bytedance.android.live.soloktv.midi.SoloKtvMidiViewModel;
import com.bytedance.android.live.soloktv.timeline.resource.midi.v2.MidiResourceToneLayerV2;
import com.bytedance.android.livesdk.ktvimpl.base.component.midi.KaraokeMidiViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.controlnode.PauseMusicControlNode;
import com.bytedance.android.livesdk.ktvimpl.base.frame.RecycleWidgetHelper;
import com.bytedance.android.livesdk.ktvimpl.feed.KtvComponentMidiFeedViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.setting.CloseChallengeType;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.viewmodel.KtvComponentMidiViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.vm.KtvSingChallengeViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.previewsongs.KtvPreviewSongsViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.stage.KtvMidiStageViewModel;
import com.bytedance.android.livesdk.ktvimpl.mv.MvPlayController;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.midi.RealTimeChorusMidiViewModel;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.player.layout.MiniPlayPlayerLayoutManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.livelink.kmp.impl.base.thread.TaskExecutor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public class ALambdaS43S0100100_15 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S0100100_15(long j, KtvPreviewSongsViewModel ktvPreviewSongsViewModel, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = ktvPreviewSongsViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S0100100_15(C644280P8t c644280P8t, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = c644280P8t;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S0100100_15(CaptureImageUploadController captureImageUploadController, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = captureImageUploadController;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S0100100_15(KtvMidiView ktvMidiView, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = ktvMidiView;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S0100100_15(KtvMidiViewV2 ktvMidiViewV2, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = ktvMidiViewV2;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S0100100_15(PlayRecordHandler playRecordHandler, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = playRecordHandler;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S0100100_15(SoloKtvMidiViewModel soloKtvMidiViewModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = soloKtvMidiViewModel;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S0100100_15(RecycleWidgetHelper.Builder builder, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = builder;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S0100100_15(CloseChallengeType closeChallengeType, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = closeChallengeType;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S0100100_15(KtvMidiStageViewModel ktvMidiStageViewModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = ktvMidiStageViewModel;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S0100100_15(MiniPlayPlayerLayoutManager miniPlayPlayerLayoutManager, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = miniPlayPlayerLayoutManager;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S0100100_15(TaskExecutor taskExecutor, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = taskExecutor;
        this.j1 = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS43S0100100_15 aLambdaS43S0100100_15, Object obj) {
        ViewGroup viewGroup;
        AbstractC650910PYg widget = (AbstractC650910PYg) obj;
        Intrinsics.checkNotNullParameter(widget, "widget");
        final RecycleWidgetHelper.Builder builder = (RecycleWidgetHelper.Builder) aLambdaS43S0100100_15.l0;
        if (builder.LJII != null && (viewGroup = widget.e) != null) {
            final long j = aLambdaS43S0100100_15.j1;
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0PXx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ALogger.i("recycleTsMv", String.valueOf(System.currentTimeMillis() - j));
                    Function0<Unit> function0 = builder.LJII;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS43S0100100_15 aLambdaS43S0100100_15, Object obj) {
        List<C653970PeC> list = (List) obj;
        KSongToneLinesView kSongToneLinesView = (KSongToneLinesView) ((KtvMidiView) aLambdaS43S0100100_15.l0).LIZ(R.id._0tk_res_0x7f0aae8b);
        long j = aLambdaS43S0100100_15.j1;
        Intrinsics.checkNotNull(list);
        kSongToneLinesView.LIZLLL(j, list);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS43S0100100_15 aLambdaS43S0100100_15, Object obj) {
        List<C653970PeC> list = (List) obj;
        KSongToneLinesView kSongToneLinesView = ((KtvMidiViewV2) aLambdaS43S0100100_15.l0).o;
        if (kSongToneLinesView != null) {
            long j = aLambdaS43S0100100_15.j1;
            Intrinsics.checkNotNull(list);
            kSongToneLinesView.LIZLLL(j, list);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS43S0100100_15 aLambdaS43S0100100_15, Object obj) {
        ((PlayRecordHandler) aLambdaS43S0100100_15.l0).getSoloKtvRecordManager().LJIIJJI(aLambdaS43S0100100_15.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS43S0100100_15 aLambdaS43S0100100_15, Object obj) {
        ((PlayRecordHandler) aLambdaS43S0100100_15.l0).getSoloKtvRecordManager().LIZJ(aLambdaS43S0100100_15.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS43S0100100_15 aLambdaS43S0100100_15, Object obj) {
        C0P9F c0p9f = ((C644280P8t) aLambdaS43S0100100_15.l0).LJIIJJI.get(aLambdaS43S0100100_15.j1);
        if (c0p9f != null) {
            c0p9f.LIZ(-999, aLambdaS43S0100100_15.j1, "timeout");
        }
        ((C644280P8t) aLambdaS43S0100100_15.l0).LJIIJJI.remove(aLambdaS43S0100100_15.j1);
        ((C644280P8t) aLambdaS43S0100100_15.l0).LJIIL.remove(aLambdaS43S0100100_15.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS43S0100100_15 aLambdaS43S0100100_15, Object obj) throws JSONException {
        ((CaptureImageUploadController) aLambdaS43S0100100_15.l0).LJFF = false;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS43S0100100_15.j1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("upload complete duration:");
        sb.append(jCurrentTimeMillis);
        ALogger.d("CaptureImageUploadController", StringBuilderCache.release(sb));
        if (!LiveEventMonitorUtils.LIZ("ttlive_sticker_upload_image_all")) {
            C936910aNa.LJIIJJI("ttlive_sticker_upload_image_all", 0, C936910aNa.LIZ(jCurrentTimeMillis), null);
        }
        ((CaptureImageUploadController) aLambdaS43S0100100_15.l0).LJIIIIZZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS43S0100100_15 aLambdaS43S0100100_15, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initMidiRes error: ");
        sb.append(((Throwable) obj).getMessage());
        C644940PBh.LIZ("KaraokeMidiViewModel", StringBuilderCache.release(sb));
        C0PRG.LIZIZ.LJJIZ(aLambdaS43S0100100_15.j1);
        ((KaraokeMidiViewModel) aLambdaS43S0100100_15.l0).b = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS43S0100100_15 aLambdaS43S0100100_15, Object obj) {
        C661500PqL.LIZIZ("KtvComponentMidiFeedViewModel", "initMidiRes failed");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        C0PRG.LIZIZ.LJJIZ(aLambdaS43S0100100_15.j1);
        ((KtvComponentMidiFeedViewModel) aLambdaS43S0100100_15.l0).g.setValue(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS43S0100100_15 aLambdaS43S0100100_15, Object obj) {
        C661500PqL.LIZIZ("KtvComponentMidiViewModel", "initMidiRes fail");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        C0PRG.LIZIZ.LJJIZ(aLambdaS43S0100100_15.j1);
        ((KtvComponentMidiViewModel) aLambdaS43S0100100_15.l0).u.setValue(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS43S0100100_15 aLambdaS43S0100100_15, Object obj) {
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initMidiRes fail");
        sb.append(", invoke class :");
        sb.append(KtvMidiStageViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        C0PRG.LIZIZ.LJJIZ(aLambdaS43S0100100_15.j1);
        ((KtvMidiStageViewModel) aLambdaS43S0100100_15.l0).E.setValue(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS43S0100100_15 aLambdaS43S0100100_15, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initMidiRes fail ");
        sb.append(th.getMessage());
        C0AZG.LIZ("RealTimeChorusMidiViewModel", StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        C0PRG.LIZIZ.LJJIZ(aLambdaS43S0100100_15.j1);
        ((RealTimeChorusMidiViewModel) aLambdaS43S0100100_15.l0).n.setValue(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS43S0100100_15 aLambdaS43S0100100_15, Object obj) {
        Disposable it = (Disposable) obj;
        ConcurrentHashMap<Long, Disposable> concurrentHashMap = ((TaskExecutor) aLambdaS43S0100100_15.l0).LIZLLL;
        Long lValueOf = Long.valueOf(aLambdaS43S0100100_15.j1);
        Intrinsics.checkNotNullExpressionValue(it, "it");
        concurrentHashMap.put(lValueOf, it);
        ((TaskExecutor) aLambdaS43S0100100_15.l0).LJFF.add(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS43S0100100_15 aLambdaS43S0100100_15, Object obj) {
        try {
            long jLongValue = ((Long) obj).longValue() * 33;
            long j = aLambdaS43S0100100_15.j1;
            if (jLongValue > j) {
                Disposable disposable = ((MidiResourceToneLayerV2) aLambdaS43S0100100_15.l0).LJJIZ;
                if (disposable != null) {
                    disposable.dispose();
                }
                MidiResourceToneLayerV2 midiResourceToneLayerV2 = (MidiResourceToneLayerV2) aLambdaS43S0100100_15.l0;
                midiResourceToneLayerV2.LJJIJIL = 0.0f;
                if (midiResourceToneLayerV2.LJJIJ) {
                    midiResourceToneLayerV2.LIZLLL();
                }
            } else {
                ((MidiResourceToneLayerV2) aLambdaS43S0100100_15.l0).LJJIJIL = 1 - (jLongValue / j);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.ti.res2.mid1.v2.MidiResourceToneLayerV2$startDismissingAdvanceBgAnimation$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            String str = ((MidiResourceToneLayerV2) aLambdaS43S0100100_15.l0).LIZIZ;
            String strC = O.C("startDismissingAdvanceBgAnimation exception=", Log.getStackTraceString(e));
            String strLIZIZ = C269880Ab9.LIZIZ();
            new StringBuilder();
            ALogger.e(strLIZIZ, O.C(str, " :", strC, ", invoke class :", MidiResourceToneLayerV2.class.getSimpleName()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS43S0100100_15 aLambdaS43S0100100_15, Object obj) {
        Throwable th = (Throwable) obj;
        RxBus.LIZJ().LIZ(new C651380Pa1((CloseChallengeType) aLambdaS43S0100100_15.l0, false));
        if (th instanceof CustomApiServerException) {
            String prompt = ((ApiServerException) th).getPrompt();
            if (prompt == null) {
                prompt = C1621630sBy.LJJIII(R.string.__res_0x7f119eb7);
            }
            ToastUtil.centerToast(prompt);
        } else {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119eb7));
        }
        C0PRG.LIZIZ.LJI(LinkMonitorData.ApiSingingChallengeConfigChangedNotice, System.currentTimeMillis() - aLambdaS43S0100100_15.j1, th, new JSONObject());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS43S0100100_15 aLambdaS43S0100100_15, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        ((CaptureImageUploadController) aLambdaS43S0100100_15.l0).LJFF = false;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS43S0100100_15.j1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("upload error msg:");
        sb.append(th.getMessage());
        sb.append(" duration:");
        sb.append(jCurrentTimeMillis);
        ALogger.d("CaptureImageUploadController", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        if (th instanceof ApiException) {
            BaseMonitor.LJIIL(jSONObject, "error_code", ((ApiException) th).getErrorCode());
        } else {
            BaseMonitor.LJIIL(jSONObject, "error_code", -1);
        }
        BaseMonitor.LJIILJJIL(jSONObject, "error_msg", th.getMessage());
        C936910aNa.LJIIJ("ttlive_sticker_upload_image_error", 0, jCurrentTimeMillis, jSONObject);
        ((CaptureImageUploadController) aLambdaS43S0100100_15.l0).LJIIIIZZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS43S0100100_15 aLambdaS43S0100100_15, Object obj) {
        List list = (List) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPreviewSongs API cost=");
        sb.append(System.currentTimeMillis() - aLambdaS43S0100100_15.j1);
        ALogger.i("KtvPreviewSongsViewModel", StringBuilderCache.release(sb));
        if (list.isEmpty()) {
            KtvPreviewSongsViewModel ktvPreviewSongsViewModel = (KtvPreviewSongsViewModel) aLambdaS43S0100100_15.l0;
            ktvPreviewSongsViewModel.n = 0L;
            ktvPreviewSongsViewModel.f6731m.clear();
        } else {
            KtvPreviewSongsViewModel ktvPreviewSongsViewModel2 = (KtvPreviewSongsViewModel) aLambdaS43S0100100_15.l0;
            ktvPreviewSongsViewModel2.n += 15;
            ktvPreviewSongsViewModel2.f6731m.addAll(list);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$22(kotlin.jvm.internal.ALambdaS43S0100100_15 r4, java.lang.Object r5) {
        /*
            X.0AYt r5 = (X.C268840AYt) r5
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r5.getClass()
            java.lang.String r0 = "startPlayForGuest"
            r5.LJII = r0
            long r0 = r4.j1
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r5.LJIIIZ = r0
            java.lang.Object r0 = r4.l0
            com.bytedance.android.livesdk.ktvimpl.mv.MvPlayController r0 = (com.bytedance.android.livesdk.ktvimpl.mv.MvPlayController) r0
            kotlin.jvm.functions.Function0<X.0AYr> r0 = r0.LJ
            r3 = 0
            if (r0 == 0) goto L4a
            java.lang.Object r1 = r0.invoke()
            X.0AYr r1 = (X.C268820AYr) r1
            if (r1 == 0) goto L4a
            java.lang.Object r0 = r4.l0
            com.bytedance.android.livesdk.ktvimpl.mv.MvPlayController r0 = (com.bytedance.android.livesdk.ktvimpl.mv.MvPlayController) r0
            r0.getClass()
            boolean r0 = com.bytedance.android.livesdk.ktvimpl.mv.MvPlayController.LIZ(r5, r1)
            if (r0 != 0) goto L4a
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "checkMvInfoValid fail,"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C652010Pb2.LIZJ(r0)
        L47:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4a:
            java.lang.Object r2 = r4.l0
            com.bytedance.android.livesdk.ktvimpl.mv.MvPlayController r2 = (com.bytedance.android.livesdk.ktvimpl.mv.MvPlayController) r2
            r1 = 0
            r0 = 3
            com.bytedance.android.livesdk.ktvimpl.mv.MvPlayController.LJ(r2, r5, r3, r1, r0)
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS43S0100100_15.invoke$22(kotlin.jvm.internal.ALambdaS43S0100100_15, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS43S0100100_15 aLambdaS43S0100100_15, Object obj) {
        MiniPlayPlayerLayoutManager miniPlayPlayerLayoutManager = (MiniPlayPlayerLayoutManager) aLambdaS43S0100100_15.l0;
        Pair<String, Long> pair = miniPlayPlayerLayoutManager.c;
        long j = aLambdaS43S0100100_15.j1;
        miniPlayPlayerLayoutManager.getClass();
        if (pair.getSecond().longValue() != 0) {
            C2359291HGy.LIZLLL().sendLog("livesdk_mini_play_send_gift_sei_delay", MapsKt__MapsKt.mapOf(TuplesKt.to("sei_delay", pair.getFirst()), TuplesKt.to("current_time", String.valueOf(j))), Reflection.getOrCreateKotlinClass(IRoom.class));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS43S0100100_15 aLambdaS43S0100100_15, Object obj) {
        C653900Pe5 c653900Pe5;
        C653890Pe4 c653890Pe4LIZIZ;
        C653470PdO c653470PdOLJFF;
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initMidiRes fail");
        sb.append(", invoke class :");
        sb.append(SoloKtvMidiViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        C652520Pbr.LIZ.getClass();
        ((SoloKtvMidiViewModel) aLambdaS43S0100100_15.l0).l.setValue(Boolean.TRUE);
        C653580PdZ.G.getClass();
        C653490PdQ c653490PdQ = C652510Pbq.LIZ().j;
        if (c653490PdQ != null && (c653900Pe5 = c653490PdQ.LIZ) != null && (c653890Pe4LIZIZ = c653900Pe5.LIZIZ()) != null && (c653470PdOLJFF = c653890Pe4LIZIZ.LJFF()) != null) {
            c653470PdOLJFF.LIZIZ = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS43S0100100_15 aLambdaS43S0100100_15, Object obj) {
        try {
            long jLongValue = ((Long) obj).longValue() * 33;
            long j = aLambdaS43S0100100_15.j1;
            if (jLongValue > j) {
                MidiResourceToneLayerV2 midiResourceToneLayerV2 = (MidiResourceToneLayerV2) aLambdaS43S0100100_15.l0;
                midiResourceToneLayerV2.LJJIII = false;
                midiResourceToneLayerV2.LJJII = 0.0f;
                Disposable disposable = midiResourceToneLayerV2.LJLJLJ;
                if (disposable != null) {
                    disposable.dispose();
                }
            } else {
                MidiResourceToneLayerV2 midiResourceToneLayerV22 = (MidiResourceToneLayerV2) aLambdaS43S0100100_15.l0;
                float f = midiResourceToneLayerV22.LJJII;
                midiResourceToneLayerV22.LJJII = f - ((jLongValue / j) * f);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.ti.res2.mid1.v2.MidiResourceToneLayerV2$startBgDismissAnimation$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            String str = ((MidiResourceToneLayerV2) aLambdaS43S0100100_15.l0).LIZIZ;
            String strC = O.C("startBgDismissAnimation exception=", Log.getStackTraceString(e));
            String strLIZIZ = C269880Ab9.LIZIZ();
            new StringBuilder();
            ALogger.e(strLIZIZ, O.C(str, " :", strC, ", invoke class :", MidiResourceToneLayerV2.class.getSimpleName()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS43S0100100_15 aLambdaS43S0100100_15, Object obj) {
        try {
            long jLongValue = ((Long) obj).longValue() * 33;
            long j = aLambdaS43S0100100_15.j1;
            if (jLongValue > j) {
                MidiResourceToneLayerV2 midiResourceToneLayerV2 = (MidiResourceToneLayerV2) aLambdaS43S0100100_15.l0;
                midiResourceToneLayerV2.LJJIII = false;
                midiResourceToneLayerV2.LJJII = 1.0f;
                Disposable disposable = midiResourceToneLayerV2.LJLJL;
                if (disposable != null) {
                    disposable.dispose();
                }
            } else {
                float f = jLongValue / j;
                MidiResourceToneLayerV2 midiResourceToneLayerV22 = (MidiResourceToneLayerV2) aLambdaS43S0100100_15.l0;
                float f2 = midiResourceToneLayerV22.LJJII;
                midiResourceToneLayerV22.LJJII = f2 + ((1 - f2) * f);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.ti.res2.mid1.v2.MidiResourceToneLayerV2$startBgHitAnimation$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            String str = ((MidiResourceToneLayerV2) aLambdaS43S0100100_15.l0).LIZIZ;
            String strC = O.C("startBgHitAnimation exception=", Log.getStackTraceString(e));
            String strLIZIZ = C269880Ab9.LIZIZ();
            new StringBuilder();
            ALogger.e(strLIZIZ, O.C(str, " :", strC, ", invoke class :", MidiResourceToneLayerV2.class.getSimpleName()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS43S0100100_15 aLambdaS43S0100100_15, Object obj) {
        try {
            long jLongValue = ((Long) obj).longValue() * 33;
            long j = aLambdaS43S0100100_15.j1;
            if (jLongValue > j) {
                Disposable disposable = ((MidiResourceToneLayerV2) aLambdaS43S0100100_15.l0).LJJIL;
                if (disposable != null) {
                    disposable.dispose();
                }
                MidiResourceToneLayerV2 midiResourceToneLayerV2 = (MidiResourceToneLayerV2) aLambdaS43S0100100_15.l0;
                midiResourceToneLayerV2.LJJIJIL = 1.0f;
                midiResourceToneLayerV2.LJLJJLL.add(Observable.interval(33L, TimeUnit.MILLISECONDS).doOnSubscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(midiResourceToneLayerV2, 355), 158)).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS43S0100100_15(500L, midiResourceToneLayerV2, 10), 158)));
            } else {
                ((MidiResourceToneLayerV2) aLambdaS43S0100100_15.l0).LJJIJIL = jLongValue / j;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.ti.res2.mid1.v2.MidiResourceToneLayerV2$startShowingAdvanceBgAnimation$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            String str = ((MidiResourceToneLayerV2) aLambdaS43S0100100_15.l0).LIZIZ;
            String strC = O.C("startShowingAdvanceBgAnimation exception=", Log.getStackTraceString(e));
            String strLIZIZ = C269880Ab9.LIZIZ();
            new StringBuilder();
            ALogger.e(strLIZIZ, O.C(str, " :", strC, ", invoke class :", MidiResourceToneLayerV2.class.getSimpleName()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS43S0100100_15 aLambdaS43S0100100_15, Object obj) throws JSONException {
        long id;
        String title;
        AbstractC19783912Ly abstractC19783912Ly = (AbstractC19783912Ly) obj;
        C0PRG.LIZIZ.LJIIJ(LinkMonitorData.ApiPausePlayMusic, System.currentTimeMillis() - aLambdaS43S0100100_15.j1, abstractC19783912Ly.logId, new JSONObject());
        PauseMusicControlNode pauseMusicControlNode = (PauseMusicControlNode) aLambdaS43S0100100_15.l0;
        MusicPanel musicPanel = pauseMusicControlNode.LIZ;
        String logId = abstractC19783912Ly.logId;
        boolean z = pauseMusicControlNode.LJFF;
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        KtvMusic music = musicPanel.getMusic();
        if (music != null) {
            id = music.getId();
        } else {
            id = 0;
        }
        C648740PPx.LIZIZ(id, jSONObject);
        KtvMusic music2 = musicPanel.getMusic();
        if (music2 != null) {
            title = music2.getTitle();
        } else {
            title = "";
        }
        C648740PPx.LIZJ(title, jSONObject);
        jSONObject.put("logId", logId);
        jSONObject.put("isPause", String.valueOf(z));
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.SongControl, "musicPause", 0, null, jSONObject, 88);
        PauseMusicControlNode pauseMusicControlNode2 = (PauseMusicControlNode) aLambdaS43S0100100_15.l0;
        MusicPanel panel = pauseMusicControlNode2.LIZ;
        Intrinsics.checkNotNullParameter(panel, "panel");
        Disposable disposable = pauseMusicControlNode2.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        InterfaceC652430Pbi interfaceC652430Pbi = pauseMusicControlNode2.LJ;
        if (interfaceC652430Pbi != null) {
            interfaceC652430Pbi.LIZ(new C652410Pbg(pauseMusicControlNode2.LJI, panel), pauseMusicControlNode2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS43S0100100_15 aLambdaS43S0100100_15, Object obj) throws JSONException {
        long id;
        String title;
        Throwable throwable = (Throwable) obj;
        C0PRG.LIZIZ.LJI(LinkMonitorData.ApiPausePlayMusic, System.currentTimeMillis() - aLambdaS43S0100100_15.j1, throwable, new JSONObject());
        MusicPanel musicPanel = ((PauseMusicControlNode) aLambdaS43S0100100_15.l0).LIZ;
        Intrinsics.checkNotNull(throwable);
        boolean z = ((PauseMusicControlNode) aLambdaS43S0100100_15.l0).LJFF;
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        JSONObject jSONObject = new JSONObject();
        KtvMusic music = musicPanel.getMusic();
        if (music != null) {
            id = music.getId();
        } else {
            id = 0;
        }
        C648740PPx.LIZIZ(id, jSONObject);
        KtvMusic music2 = musicPanel.getMusic();
        if (music2 != null) {
            title = music2.getTitle();
        } else {
            title = "";
        }
        C648740PPx.LIZJ(title, jSONObject);
        jSONObject.put("isPause", String.valueOf(z));
        Pair pairLJJII = C0CKT.LJJII(throwable, jSONObject);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.SongControl, "musicPause", ((Number) pairLJJII.getFirst()).intValue(), (String) pairLJJII.getSecond(), jSONObject, 64);
        if (throwable instanceof ApiServerException) {
            ToastUtil.centerToast(((ApiServerException) throwable).getPrompt());
        }
        PauseMusicControlNode pauseMusicControlNode = (PauseMusicControlNode) aLambdaS43S0100100_15.l0;
        MusicPanel panel = pauseMusicControlNode.LIZ;
        Intrinsics.checkNotNullParameter(panel, "panel");
        Disposable disposable = pauseMusicControlNode.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        InterfaceC652430Pbi interfaceC652430Pbi = pauseMusicControlNode.LJ;
        if (interfaceC652430Pbi != null) {
            interfaceC652430Pbi.LIZJ(new C652410Pbg(pauseMusicControlNode.LJI, panel), pauseMusicControlNode);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x027b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$18(kotlin.jvm.internal.ALambdaS43S0100100_15 r8, java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 712
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS43S0100100_15.invoke$18(kotlin.jvm.internal.ALambdaS43S0100100_15, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S0100100_15(long j, KtvComponentMidiFeedViewModel ktvComponentMidiFeedViewModel, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = ktvComponentMidiFeedViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S0100100_15(long j, MvPlayController mvPlayController, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = mvPlayController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S0100100_15(long j, RealTimeChorusMidiViewModel realTimeChorusMidiViewModel, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = realTimeChorusMidiViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S0100100_15(long j, MidiResourceToneLayerV2 midiResourceToneLayerV2, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = midiResourceToneLayerV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S0100100_15(long j, KtvComponentMidiViewModel ktvComponentMidiViewModel, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = ktvComponentMidiViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S0100100_15(long j, KtvSingChallengeViewModel ktvSingChallengeViewModel, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = ktvSingChallengeViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S0100100_15(long j, KaraokeMidiViewModel karaokeMidiViewModel, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = karaokeMidiViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S0100100_15(long j, PauseMusicControlNode pauseMusicControlNode, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = pauseMusicControlNode;
    }
}
