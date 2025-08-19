package kotlin.jvm.internal;

import X.C0KVA;
import X.C1DD2;
import X.C1DMM;
import X.C1DMP;
import X.C432510Gqs;
import X.InterfaceC20148213ll;
import X.InterfaceC2259851DQm;
import X.InterfaceC722480SFn;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.monitor.trace.TraceEventSenderImpl;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.choosemusic.fragment.SearchMusicDataModel;
import com.ss.android.ugc.aweme.choosemusic.model.MusicSearchSugResponse;
import com.ss.android.ugc.aweme.emoji.aiemoji.AIEmojiViewModel;
import com.ss.android.ugc.aweme.emoji.xemoji.model.AiEmoji;
import com.ss.android.ugc.aweme.external.download.SubscribeDownloadEventTask;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.FacialState;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.service.IMusicServiceV2;
import com.ss.android.ugc.aweme.musicStream.MusicSupportStreamDownload;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.voiceclone.InfiniVoiceCloneComponent;
import com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneMobUtils;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.music_legacy.DownloadException;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class ALambdaS128S1200000_48 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS128S1200000_48 aLambdaS128S1200000_48, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("upload failed, fallback to slardar. desc: ");
        sb.append(aLambdaS128S1200000_48.s0);
        ALogger.e("TraceClientMonitor", StringBuilderCache.release(sb), (Throwable) obj);
        TraceEventSenderImpl traceEventSenderImpl = (TraceEventSenderImpl) aLambdaS128S1200000_48.l2;
        JSONObject jSONObject = (JSONObject) aLambdaS128S1200000_48.l1;
        traceEventSenderImpl.getClass();
        TraceEventSenderImpl.LIZIZ(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS128S1200000_48 aLambdaS128S1200000_48, Object obj) {
        MusicSearchSugResponse musicSearchSugResponse = (MusicSearchSugResponse) obj;
        if (musicSearchSugResponse != null) {
            C1DMM c1dmm = (C1DMM) aLambdaS128S1200000_48.l1;
            SearchMusicDataModel searchMusicDataModel = (SearchMusicDataModel) aLambdaS128S1200000_48.l2;
            String str = aLambdaS128S1200000_48.s0;
            C1DMP c1dmp = c1dmm.LIZJ;
            if (c1dmp == null || c1dmp.finish()) {
                ((LiveData) searchMusicDataModel.f8899J.getValue()).setValue(new Pair(str, musicSearchSugResponse));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS128S1200000_48 aLambdaS128S1200000_48, Object obj) {
        FacialState setState = (FacialState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        FacialState facialState = (FacialState) aLambdaS128S1200000_48.l1;
        return facialState.copy(facialState.isDarkMode, (C0KVA) aLambdaS128S1200000_48.l2, aLambdaS128S1200000_48.s0, facialState.contentBg, facialState.contentBgDefault, facialState.title, facialState.subNameTitle, facialState.subTitle, facialState.btnText, facialState.btnTextColor, facialState.btnTextAlpha, facialState.btnBg, facialState.btnBgDefault, facialState.onCardClick, facialState.mobAttachCallback);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS128S1200000_48 aLambdaS128S1200000_48, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        ((Function0) aLambdaS128S1200000_48.l1).invoke();
        ((InfiniVoiceCloneComponent) aLambdaS128S1200000_48.l2).k.LIZIZ(aLambdaS128S1200000_48.s0, "click_delete_btn");
        VoiceCloneMobUtils.LJIIIIZZ(0, jLongValue, -1, "loki", "click_delete_btn", "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS128S1200000_48 aLambdaS128S1200000_48, Object obj) throws Throwable {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((AIEmojiViewModel) aLambdaS128S1200000_48.l2).dl1().postValue(new C1DD2(false));
        boolean zLIZ = FileUtils.LIZ((String) ((AiEmoji) aLambdaS128S1200000_48.l1).LJIIIZ.getValue());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ch.kb download  ");
        sb.append(zBooleanValue);
        sb.append(" exists ");
        sb.append(zLIZ);
        sb.append("  downloadPath ");
        sb.append((String) ((AiEmoji) aLambdaS128S1200000_48.l1).LJIIIZ.getValue());
        IMLog.i(StringBuilderCache.release(sb));
        if (zBooleanValue && zLIZ) {
            ((AIEmojiViewModel) aLambdaS128S1200000_48.l2).o.LJIIJJI = 4;
            ((AiEmoji) aLambdaS128S1200000_48.l1).LJFF = true;
            ((AiEmoji) aLambdaS128S1200000_48.l1).LJ = ((AIEmojiViewModel) aLambdaS128S1200000_48.l2).fl1();
            AIEmojiViewModel aIEmojiViewModel = (AIEmojiViewModel) aLambdaS128S1200000_48.l2;
            String str = (String) ((AiEmoji) aLambdaS128S1200000_48.l1).LJIIIZ.getValue();
            String strLIZIZ = ((AiEmoji) aLambdaS128S1200000_48.l1).LIZIZ(null);
            String displayName = ((AiEmoji) aLambdaS128S1200000_48.l1).LIZ.getDisplayName();
            if (displayName == null) {
                displayName = "";
            }
            boolean zZk1 = aIEmojiViewModel.Zk1(str, strLIZIZ, displayName);
            boolean zLIZ2 = FileUtils.LIZ(((AiEmoji) aLambdaS128S1200000_48.l1).LIZIZ(null));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ch.kb compileSuc suc ");
            sb2.append(zZk1);
            sb2.append(" compilePathExists ");
            sb2.append(zLIZ2);
            sb2.append(' ');
            sb2.append(((AiEmoji) aLambdaS128S1200000_48.l1).LIZIZ(null));
            IMLog.i(StringBuilderCache.release(sb2));
            if (zZk1 && zLIZ2) {
                ToolsExtKt.runInUIThread(new ALambdaS573S0200000_48((AiEmoji) aLambdaS128S1200000_48.l1, (AIEmojiViewModel) aLambdaS128S1200000_48.l2, 10));
            }
        }
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS128S1200000_48 aLambdaS128S1200000_48, Object obj) {
        UrlModel playUrl;
        Music music;
        MusicBuzModel musicBuzModel = (MusicBuzModel) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch music model success musicId:");
        sb.append(aLambdaS128S1200000_48.s0);
        CreativeMonitorExperiment.LIZIZ(4, "SubscribeDownloadEventTask", StringBuilderCache.release(sb));
        if (MusicSupportStreamDownload.LIZ()) {
            C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
            ToolsLogUtil.i(c432510Gqs, "=== MusicStreamDownload: === SubscribeDownloadEventTask.fetchMusic : start stream download ===");
            InterfaceC2259851DQm interfaceC2259851DQmLJ = IMusicExternalServiceKt.LIZ().LJ();
            if (interfaceC2259851DQmLJ != null) {
                if (musicBuzModel != null && (music = musicBuzModel.getMusic()) != null) {
                    playUrl = music.getPlayUrl();
                } else {
                    playUrl = null;
                }
                String simpleName = ((SubscribeDownloadEventTask) aLambdaS128S1200000_48.l2).getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                final String str = aLambdaS128S1200000_48.s0;
                interfaceC2259851DQmLJ.LIZJ(playUrl, simpleName, new InterfaceC722480SFn() { // from class: X.1DRG
                    @Override // X.InterfaceC722480SFn
                    public final void onFinish(String str2) {
                    }

                    @Override // X.InterfaceC722480SFn
                    public final void onStart() {
                    }

                    @Override // X.InterfaceC722480SFn
                    public final void LIZ(String str2) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("stream download music file onSuccess musicId:");
                        sb2.append(str);
                        sb2.append(", url:");
                        sb2.append(str2);
                        CreativeMonitorExperiment.LIZIZ(4, "SubscribeDownloadEventTask", StringBuilderCache.release(sb2));
                    }

                    @Override // X.InterfaceC722480SFn
                    public final void onError(String str2, String str3) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("stream download music file onFailed musicId:");
                        sb2.append(str);
                        sb2.append(", err:");
                        sb2.append(str3);
                        CreativeMonitorExperiment.LIZIZ(4, "SubscribeDownloadEventTask", StringBuilderCache.release(sb2));
                    }
                });
            }
            ToolsLogUtil.i(c432510Gqs, "=== MusicStreamDownload: === SubscribeDownloadEventTask.fetchMusic : end stream download ===");
        } else {
            C432510Gqs c432510Gqs2 = C432510Gqs.LIZIZ;
            ToolsLogUtil.i(c432510Gqs2, "=== MusicStreamDownload: === SubscribeDownloadEventTask.fetchMusic : start normal download ===");
            IMusicServiceV2 iMusicServiceV2 = (IMusicServiceV2) aLambdaS128S1200000_48.l1;
            Intrinsics.checkNotNull(musicBuzModel);
            final String str2 = aLambdaS128S1200000_48.s0;
            iMusicServiceV2.LJJII(musicBuzModel, false, new InterfaceC20148213ll() { // from class: X.1DRF
                @Override // X.InterfaceC20148213ll
                public final void onProgress(int i) {
                }

                @Override // X.InterfaceC20148213ll
                public final void onStart() {
                }

                @Override // X.InterfaceC20148213ll
                public final void onCancel() {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("download music file onCancel musicId:");
                    sb2.append(str2);
                    CreativeMonitorExperiment.LIZIZ(4, "SubscribeDownloadEventTask", StringBuilderCache.release(sb2));
                }

                @Override // X.InterfaceC20148213ll
                public final void LIZIZ(DownloadException error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("download music file onFailed musicId:");
                    sb2.append(str2);
                    sb2.append(", err:");
                    sb2.append(error.getErrorMsg());
                    CreativeMonitorExperiment.LIZIZ(4, "SubscribeDownloadEventTask", StringBuilderCache.release(sb2));
                }

                @Override // X.InterfaceC20148213ll
                public final void LIZ(String musicFile, MusicWaveBean musicWaveBean) {
                    Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("download music file onSuccess musicId:");
                    sb2.append(str2);
                    sb2.append(", file:");
                    sb2.append(musicFile);
                    CreativeMonitorExperiment.LIZIZ(4, "SubscribeDownloadEventTask", StringBuilderCache.release(sb2));
                }
            });
            ToolsLogUtil.i(c432510Gqs2, "=== MusicStreamDownload: === SubscribeDownloadEventTask.fetchMusic : end normal download ===");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS128S1200000_48(Function0 function0, Function0<Unit> function02, InfiniVoiceCloneComponent infiniVoiceCloneComponent, String str) {
        super(1);
        this.$t = str;
        this.l1 = function0;
        this.l2 = function02;
        this.s0 = infiniVoiceCloneComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S1200000_48(C1DMM c1dmm, SearchMusicDataModel searchMusicDataModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1dmm;
        this.l2 = searchMusicDataModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S1200000_48(FacialState facialState, C0KVA c0kva, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = facialState;
        this.l2 = c0kva;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S1200000_48(String str, SubscribeDownloadEventTask subscribeDownloadEventTask, IMusicServiceV2 iMusicServiceV2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = subscribeDownloadEventTask;
        this.l1 = iMusicServiceV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S1200000_48(String str, TraceEventSenderImpl traceEventSenderImpl, JSONObject jSONObject, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = traceEventSenderImpl;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S1200000_48(AIEmojiViewModel aIEmojiViewModel, String str, AiEmoji aiEmoji, int i) {
        super(1);
        this.$t = i;
        this.l2 = aIEmojiViewModel;
        this.s0 = str;
        this.l1 = aiEmoji;
    }
}
