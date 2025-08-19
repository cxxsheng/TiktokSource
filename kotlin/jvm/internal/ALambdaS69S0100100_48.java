package kotlin.jvm.internal;

import X.C0G0D;
import X.C1234190i74;
import X.C1901220zSv;
import X.C1DNW;
import X.C1G59;
import X.C2236531CYu;
import X.C2237981Cbp;
import X.C2259081DNn;
import X.C2263811DcO;
import X.C676260QXt;
import X.C677850Qbc;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.minigame_api.merge.feed.MglFeedCardConfig;
import com.ss.android.ugc.aweme.music.model.CollectedMusicList;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.setting.ui.DiskDeepCleanActivity;
import com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.social.gif.GifEmojiListState;
import com.ss.android.ugc.aweme.social.gif.QuickGifWidget;
import com.ss.android.ugc.aweme.tools.infini.voiceclone.InfiniVoiceCloneComponent;
import com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneMobUtils;
import com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneTaskError;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes44.dex */
public class ALambdaS69S0100100_48 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS69S0100100_48 aLambdaS69S0100100_48, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final DiskDeepCleanActivity diskDeepCleanActivity = (DiskDeepCleanActivity) aLambdaS69S0100100_48.l0;
        execute.asyncService("DeepClean", new SimpleServiceLoadCallback() { // from class: X.1DCb
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                System.currentTimeMillis();
                diskDeepCleanActivity.w4();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS69S0100100_48 aLambdaS69S0100100_48, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final DiskManagerActivity diskManagerActivity = (DiskManagerActivity) aLambdaS69S0100100_48.l0;
        execute.asyncService("DeepClean", new SimpleServiceLoadCallback() { // from class: X.1DCc
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                System.currentTimeMillis();
                diskManagerActivity.H4();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS69S0100100_48 aLambdaS69S0100100_48, Object obj) {
        ((ChooseMusicDataModel) aLambdaS69S0100100_48.l0).o.LIZIZ = false;
        C1DNW c1dnwLJFF = C1234190i74.LIZ.LJFF();
        String.valueOf(SystemClock.elapsedRealtime() - aLambdaS69S0100100_48.j1);
        ((Throwable) obj).getMessage();
        c1dnwLJFF.LJIILLIIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS69S0100100_48 aLambdaS69S0100100_48, Object obj) {
        ChooseMusicDataModel chooseMusicDataModel = (ChooseMusicDataModel) aLambdaS69S0100100_48.l0;
        chooseMusicDataModel.o.LIZIZ = false;
        chooseMusicDataModel.dl1().setValue(ChooseMusicDataModel.LoadMoreState.None);
        C1DNW c1dnwLJFF = C1234190i74.LIZ.LJFF();
        String.valueOf(SystemClock.elapsedRealtime() - aLambdaS69S0100100_48.j1);
        ((Throwable) obj).getMessage();
        c1dnwLJFF.LJIILLIIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS69S0100100_48 aLambdaS69S0100100_48, Object obj) {
        MglFeedCardConfig getConfig = (MglFeedCardConfig) obj;
        Intrinsics.checkNotNullParameter(getConfig, "$this$getConfig");
        if (aLambdaS69S0100100_48.j1 <= getConfig.getSkipConfig().getSkipThreshold()) {
            ((Ref.BooleanRef) aLambdaS69S0100100_48.l0).element = true;
            C2236531CYu.a.onDynamicCardSkip();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS69S0100100_48 aLambdaS69S0100100_48, Object obj) {
        InfiniVoiceCloneComponent infiniVoiceCloneComponent = (InfiniVoiceCloneComponent) aLambdaS69S0100100_48.l0;
        infiniVoiceCloneComponent.q = (Effect) obj;
        infiniVoiceCloneComponent.setState(AFLambdaS407S0000000_48.get$arr$(170));
        Lazy lazy = VoiceCloneMobUtils.LIZ;
        VoiceCloneMobUtils.LJ(aLambdaS69S0100100_48.j1, 0, null);
        InfiniVoiceCloneComponent infiniVoiceCloneComponent2 = (InfiniVoiceCloneComponent) aLambdaS69S0100100_48.l0;
        VoiceCloneMobUtils.LJII(infiniVoiceCloneComponent2.i, infiniVoiceCloneComponent2.s, null, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS69S0100100_48 aLambdaS69S0100100_48, Object obj) {
        ArrayList<MusicBuzModel> arrayList;
        CollectedMusicList collectedMusicList = (CollectedMusicList) obj;
        ChooseMusicDataModel chooseMusicDataModel = (ChooseMusicDataModel) aLambdaS69S0100100_48.l0;
        C2259081DNn c2259081DNn = chooseMusicDataModel.o;
        c2259081DNn.LIZIZ = false;
        if (collectedMusicList != null) {
            c2259081DNn.LIZ = collectedMusicList.getCursor();
            chooseMusicDataModel.o.LIZJ = collectedMusicList.isHasMore();
            C2259081DNn c2259081DNn2 = chooseMusicDataModel.o;
            List<Music> response = C0G0D.LIZIZ(collectedMusicList.getItems());
            c2259081DNn2.getClass();
            Intrinsics.checkNotNullParameter(response, "response");
            c2259081DNn2.LIZLLL = new ArrayList<>();
            ChooseMusicDataModel chooseMusicDataModel2 = c2259081DNn2.LJ;
            for (Music music : response) {
                ArrayList<MusicBuzModel> arrayList2 = c2259081DNn2.LIZLLL;
                Intrinsics.checkNotNull(arrayList2);
                arrayList2.add(chooseMusicDataModel2.gl1(music));
            }
            chooseMusicDataModel.ll1(true);
        }
        C2259081DNn c2259081DNn3 = ((ChooseMusicDataModel) aLambdaS69S0100100_48.l0).o;
        if (!c2259081DNn3.LIZJ && (arrayList = c2259081DNn3.LIZLLL) != null && !arrayList.isEmpty()) {
            ((ChooseMusicDataModel) aLambdaS69S0100100_48.l0).dl1().setValue(ChooseMusicDataModel.LoadMoreState.Empty);
        }
        C1DNW c1dnwLJFF = C1234190i74.LIZ.LJFF();
        String.valueOf(SystemClock.elapsedRealtime() - aLambdaS69S0100100_48.j1);
        c1dnwLJFF.LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS69S0100100_48 aLambdaS69S0100100_48, Object obj) {
        ArrayList<MusicBuzModel> arrayList;
        CollectedMusicList collectedMusicList = (CollectedMusicList) obj;
        ChooseMusicDataModel chooseMusicDataModel = (ChooseMusicDataModel) aLambdaS69S0100100_48.l0;
        chooseMusicDataModel.o.LIZIZ = false;
        chooseMusicDataModel.dl1().setValue(ChooseMusicDataModel.LoadMoreState.None);
        if (collectedMusicList != null) {
            ChooseMusicDataModel chooseMusicDataModel2 = (ChooseMusicDataModel) aLambdaS69S0100100_48.l0;
            chooseMusicDataModel2.o.LIZ = collectedMusicList.getCursor();
            chooseMusicDataModel2.o.LIZJ = collectedMusicList.isHasMore();
            C2259081DNn c2259081DNn = chooseMusicDataModel2.o;
            List<Music> response = C0G0D.LIZIZ(collectedMusicList.getItems());
            c2259081DNn.getClass();
            Intrinsics.checkNotNullParameter(response, "response");
            ChooseMusicDataModel chooseMusicDataModel3 = c2259081DNn.LJ;
            for (Music music : response) {
                ArrayList<MusicBuzModel> arrayList2 = c2259081DNn.LIZLLL;
                Intrinsics.checkNotNull(arrayList2);
                arrayList2.add(chooseMusicDataModel3.gl1(music));
            }
            chooseMusicDataModel2.ll1(true);
        }
        C2259081DNn c2259081DNn2 = ((ChooseMusicDataModel) aLambdaS69S0100100_48.l0).o;
        if (!c2259081DNn2.LIZJ && (arrayList = c2259081DNn2.LIZLLL) != null && !arrayList.isEmpty()) {
            ((ChooseMusicDataModel) aLambdaS69S0100100_48.l0).dl1().setValue(ChooseMusicDataModel.LoadMoreState.Empty);
        }
        C1DNW c1dnwLJFF = C1234190i74.LIZ.LJFF();
        String.valueOf(SystemClock.elapsedRealtime() - aLambdaS69S0100100_48.j1);
        c1dnwLJFF.LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS69S0100100_48 aLambdaS69S0100100_48, Object obj) {
        String imprId;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        GifEmojiListState it = (GifEmojiListState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LogPbBean logPb = it.getLogPb();
        if (logPb == null || (imprId = logPb.getImprId()) == null) {
            imprId = "";
        }
        QuickGifWidget quickGifWidget = (QuickGifWidget) aLambdaS69S0100100_48.l0;
        String keyword = quickGifWidget.f12710t;
        long j = aLambdaS69S0100100_48.j1;
        C2263811DcO c2263811DcO = quickGifWidget.h;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("search_log_id", imprId);
        eventMapBuilderNewBuilder.appendParam("search_query", keyword);
        eventMapBuilderNewBuilder.appendParam("show_duration", j);
        String str7 = null;
        if (c2263811DcO != null) {
            str = c2263811DcO.LIZ;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (c2263811DcO != null) {
            str2 = c2263811DcO.LJ;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        if (c2263811DcO != null) {
            str3 = c2263811DcO.LJFF;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str3);
        if (c2263811DcO != null) {
            str4 = c2263811DcO.LIZJ;
        } else {
            str4 = null;
        }
        if (StringExtKt.isNotNullOrEmpty(str4)) {
            if (c2263811DcO != null) {
                str6 = c2263811DcO.LIZJ;
            } else {
                str6 = null;
            }
            eventMapBuilderNewBuilder.appendParam("reply_uid", str6);
        }
        if (c2263811DcO != null) {
            str5 = c2263811DcO.LIZIZ;
        } else {
            str5 = null;
        }
        if (StringExtKt.isNotNullOrEmpty(str5)) {
            if (c2263811DcO != null) {
                str7 = c2263811DcO.LIZIZ;
            }
            eventMapBuilderNewBuilder.appendParam("reply_comment_id", str7);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_auto_emoji_leave", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.social.statistics.CommentGifStatistics", "com.ss.android.ugc.aweme.social.statistics.CommentGifStatistics", "mobAutoEmojiLeave", "(Ljava/lang/String;Ljava/lang/String;JLcom/ss/android/ugc/aweme/comment/statistics/RecommendEmojiMobParams;)V", "0");
        ((QuickGifWidget) aLambdaS69S0100100_48.l0).f12710t = "";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS69S0100100_48 aLambdaS69S0100100_48, Object obj) {
        String str;
        Throwable th = (Throwable) obj;
        ((InfiniVoiceCloneComponent) aLambdaS69S0100100_48.l0).setState(AFLambdaS407S0000000_48.get$arr$(171));
        if (th instanceof VoiceCloneTaskError) {
            C1901220zSv c1901220zSv = C1901220zSv.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("name:");
            VoiceCloneTaskError voiceCloneTaskError = (VoiceCloneTaskError) th;
            sb.append(voiceCloneTaskError.getName());
            sb.append(", msg:");
            sb.append(voiceCloneTaskError.getMsg());
            sb.append(", errorCode:");
            sb.append(voiceCloneTaskError.getErrorCode());
            C1G59.LJI(c1901220zSv, StringBuilderCache.release(sb));
            InfiniVoiceCloneComponent infiniVoiceCloneComponent = (InfiniVoiceCloneComponent) aLambdaS69S0100100_48.l0;
            infiniVoiceCloneComponent.getClass();
            boolean z = voiceCloneTaskError instanceof VoiceCloneTaskError.AuthKeyError;
            int i = R.string.__res_0x7f11b7cc;
            if (!z && !(voiceCloneTaskError instanceof VoiceCloneTaskError.UploadAudioFileError) && !(voiceCloneTaskError instanceof VoiceCloneTaskError.LokiCreateEffectError) && !(voiceCloneTaskError instanceof VoiceCloneTaskError.OtherError)) {
                if (voiceCloneTaskError instanceof VoiceCloneTaskError.SamiCreateVoiceCloneError) {
                    if (voiceCloneTaskError.getErrorCode() == 43001109) {
                        i = R.string.__res_0x7f11b7cd;
                    }
                    FragmentActivity activity = infiniVoiceCloneComponent.getActivity();
                    C677850Qbc c677850Qbc = new C677850Qbc();
                    c677850Qbc.LIZ.LIZ = infiniVoiceCloneComponent.getActivity().getString(i);
                    c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                    CreativeStyleToastFactory.LIZ(activity, c677850Qbc).show();
                } else if (voiceCloneTaskError instanceof VoiceCloneTaskError.FetchEffectError) {
                    Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
                    effect.setEffectId(String.valueOf(infiniVoiceCloneComponent.p));
                    Gson gsonLJ = CukaieManifest.LJ();
                    C2237981Cbp c2237981Cbp = new C2237981Cbp("", "", "", false);
                    String strT0 = infiniVoiceCloneComponent.t0();
                    Intrinsics.checkNotNullParameter(strT0, "<set-?>");
                    c2237981Cbp.LIZ = strT0;
                    c2237981Cbp.LIZLLL(infiniVoiceCloneComponent.o);
                    c2237981Cbp.LIZJ();
                    effect.setExtra(GsonProtectorUtils.toJson(gsonLJ, c2237981Cbp));
                    infiniVoiceCloneComponent.q = effect;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                FragmentActivity activity2 = infiniVoiceCloneComponent.getActivity();
                C677850Qbc c677850Qbc2 = new C677850Qbc();
                c677850Qbc2.LIZ.LIZ = infiniVoiceCloneComponent.getActivity().getString(R.string.__res_0x7f11b7cc);
                c677850Qbc2.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                CreativeStyleToastFactory.LIZ(activity2, c677850Qbc2).show();
            }
            boolean z2 = voiceCloneTaskError instanceof VoiceCloneTaskError.FetchEffectError;
            if (!z2) {
                infiniVoiceCloneComponent.l = null;
                infiniVoiceCloneComponent.n = null;
                infiniVoiceCloneComponent.o = null;
                infiniVoiceCloneComponent.p = null;
                infiniVoiceCloneComponent.q = null;
            }
            Lazy lazy = VoiceCloneMobUtils.LIZ;
            long taskStartTime = voiceCloneTaskError.getTaskStartTime();
            if (z) {
                str = "auth_key";
            } else if (voiceCloneTaskError instanceof VoiceCloneTaskError.UploadAudioFileError) {
                str = "upload_audio_file";
            } else if (voiceCloneTaskError instanceof VoiceCloneTaskError.SamiCreateVoiceCloneError) {
                str = "sami_voicc_clone";
            } else if (voiceCloneTaskError instanceof VoiceCloneTaskError.LokiCreateEffectError) {
                str = "loki_create_voice_effect";
            } else if (z2) {
                str = "fetch_effect";
            } else {
                str = "other";
            }
            VoiceCloneMobUtils.LJFF(1, voiceCloneTaskError.getErrorCode(), taskStartTime, str, voiceCloneTaskError.getMsg());
            InfiniVoiceCloneComponent infiniVoiceCloneComponent2 = (InfiniVoiceCloneComponent) aLambdaS69S0100100_48.l0;
            int i2 = infiniVoiceCloneComponent2.i;
            String str2 = infiniVoiceCloneComponent2.s;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(voiceCloneTaskError.getName());
            sb2.append(' ');
            sb2.append(voiceCloneTaskError.getMsg());
            sb2.append(' ');
            sb2.append(voiceCloneTaskError.getErrorCode());
            VoiceCloneMobUtils.LJII(i2, str2, StringBuilderCache.release(sb2), false);
            VoiceCloneMobUtils.LJ(aLambdaS69S0100100_48.j1, 1, voiceCloneTaskError);
        } else {
            C1G59.LJI(C1901220zSv.LIZIZ, th.getMessage());
            Lazy lazy2 = VoiceCloneMobUtils.LIZ;
            InfiniVoiceCloneComponent infiniVoiceCloneComponent3 = (InfiniVoiceCloneComponent) aLambdaS69S0100100_48.l0;
            VoiceCloneMobUtils.LJII(infiniVoiceCloneComponent3.i, infiniVoiceCloneComponent3.s, th.getMessage(), false);
            VoiceCloneMobUtils.LJ(aLambdaS69S0100100_48.j1, 1, new VoiceCloneTaskError.OtherError(String.valueOf(th.getMessage()), -2, aLambdaS69S0100100_48.j1));
        }
        ((InfiniVoiceCloneComponent) aLambdaS69S0100100_48.l0).z0();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S0100100_48(InfiniVoiceCloneComponent infiniVoiceCloneComponent, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = infiniVoiceCloneComponent;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S0100100_48(ChooseMusicDataModel chooseMusicDataModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = chooseMusicDataModel;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S0100100_48(QuickGifWidget quickGifWidget, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = quickGifWidget;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S0100100_48(DiskDeepCleanActivity diskDeepCleanActivity, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = diskDeepCleanActivity;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S0100100_48(long j, Ref.BooleanRef booleanRef, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S0100100_48(long j, DiskManagerActivity diskManagerActivity, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = diskManagerActivity;
    }
}
