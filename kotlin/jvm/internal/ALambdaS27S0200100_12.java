package kotlin.jvm.internal;

import X.C0JX5;
import X.C0K3V;
import X.C0K3X;
import X.C0L97;
import X.C1403505Uo;
import X.C2201271Ayo;
import X.C418110GKw;
import X.C542250L8i;
import X.InterfaceC1745160vPD;
import Y.AConsumerS99S0100000_12;
import Y.AFunctionS445S0100000_12;
import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.im.mangguo.answer.IMGuessFacialFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.external.ecom.ShareCommodityServiceImpl$silentPublish$1;
import com.ss.android.ugc.aweme.im.FacialGuessShootInfo;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.net.IMFacialManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.setting.SpringFacialSettings;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.external.forward.VideoSharePresenter;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.gamora.editor.text.util.TextModeQuitType;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes5.dex */
public class ALambdaS27S0200100_12 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS27S0200100_12 aLambdaS27S0200100_12, Object obj) {
        ToolsLogUtil.e(C418110GKw.LIZIZ, "AlbumSearchFeaturesComponent showError, getVideoFeatures onError");
        ((C0JX5) aLambdaS27S0200100_12.l1).monitorFetchVideoFeatures(((AlbumSearchTagModel) aLambdaS27S0200100_12.l0).getItemId(), "album_page", false, System.currentTimeMillis() - aLambdaS27S0200100_12.j2, -1, ((Throwable) obj).getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS27S0200100_12 aLambdaS27S0200100_12, Object obj) {
        C0K3V it = (C0K3V) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function1) aLambdaS27S0200100_12.l1).invoke(new C0K3X(it.LJ, it.LIZIZ, it.LJFF, it.LIZJ, false));
        C1403505Uo.LIZIZ((Context) aLambdaS27S0200100_12.l0, it.LJ, 1000, (int) aLambdaS27S0200100_12.j2, -1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS27S0200100_12 aLambdaS27S0200100_12, Object obj) {
        VideoComposer videoComposer = (VideoComposer) obj;
        Intrinsics.checkNotNullParameter(videoComposer, "videoComposer");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new ShareCommodityServiceImpl$silentPublish$1((Activity) aLambdaS27S0200100_12.l1, videoComposer, new ALambdaS40S0100100_12((Function1) aLambdaS27S0200100_12.l0, (Function1<Object, Unit>) aLambdaS27S0200100_12.j2, 5), null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS27S0200100_12 aLambdaS27S0200100_12, Object obj) {
        C0L97.LIZIZ(0, "prepareStyle", ((VideoSharePresenter) aLambdaS27S0200100_12.l1).LJFF);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_to_story_donwload_effect_failed", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.feed.utils.VideoShareToDailyHelper", "com.ss.android.ugc.aweme.feed.utils.VideoShareToDailyHelper$Companion", "postDownloadEffectMobEvent", "()V", "0");
        C542250L8i.LIZJ(C542250L8i.LIZIZ((ShareVideoToStoryModel) aLambdaS27S0200100_12.l0));
        ((VideoSharePresenter) aLambdaS27S0200100_12.l1).LIZJ.onAnyFail();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS27S0200100_12 aLambdaS27S0200100_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS27S0200100_12.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS27S0200100_12.l0).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS27S0200100_12.l0));
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS27S0200100_12.l0));
        creativeMobEvent.appendParam("cost_time", aLambdaS27S0200100_12.j2);
        creativeMobEvent.appendParam("quit_type", ((TextModeQuitType) aLambdaS27S0200100_12.l1).getType());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS27S0200100_12 aLambdaS27S0200100_12, Object obj) {
        Number faceMergeTimeOutThreshold;
        Pair pair = (Pair) obj;
        CopyOnWriteArrayList<Long> copyOnWriteArrayList = C2201271Ayo.LIZ;
        C2201271Ayo.LIZJ("image_decrypt", "before_answering", "success", null, null, Long.valueOf(System.currentTimeMillis() - aLambdaS27S0200100_12.j2), 24);
        final IMGuessFacialFragment iMGuessFacialFragment = (IMGuessFacialFragment) aLambdaS27S0200100_12.l1;
        iMGuessFacialFragment.getClass();
        Observable observableSubscribeOn = Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.im.mangguo.answer.IMGuessFacialFragment$getNleEffectPath$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<String> emitter) {
                String mergeFaceEffectId;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                IMModuleTag iMModuleTag = IMModuleTag.RECOGNIZE_SENSE;
                IMLog2.LJIIJ(iMModuleTag, "start preload effect", null);
                if (StringExtKt.isNotNullOrEmpty(IMFacialManager.LIZ)) {
                    String str = IMFacialManager.LIZ;
                    if (str != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getNleEffectPath has cache, path: ");
                        sb.append(str);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        emitter.onNext(str);
                        return;
                    }
                    return;
                }
                InterfaceC1745160vPD avTools = PlatformAbility.LIZIZ.getAvTools();
                Context context = iMGuessFacialFragment.getContext();
                FacialGuessShootInfo facialGuessShootInfo = SpringFacialSettings.LIZ().getFacialGuessShootInfo();
                if (facialGuessShootInfo == null || (mergeFaceEffectId = facialGuessShootInfo.getMergeFaceEffectId()) == null) {
                    mergeFaceEffectId = "92915514";
                }
                avTools.LJJJIL(context, mergeFaceEffectId, new ALambdaS896S0100000_12((ObservableEmitter) emitter, (ObservableEmitter<ShelfCardInfo>) 80));
            }
        }).subscribeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        FacialGuessShootInfo facialGuessShootInfo = SpringFacialSettings.LIZ().getFacialGuessShootInfo();
        if (facialGuessShootInfo == null || (faceMergeTimeOutThreshold = facialGuessShootInfo.getFaceMergeTimeOutThreshold()) == null) {
            faceMergeTimeOutThreshold = 20;
        }
        ((IMGuessFacialFragment) aLambdaS27S0200100_12.l1).V2.add(observableSubscribeOn.timeout(faceMergeTimeOutThreshold.longValue(), TimeUnit.SECONDS).flatMap(new AFunctionS445S0100000_12((Function1) new ALambdaS485S0200000_12((IMGuessFacialFragment) aLambdaS27S0200100_12.l1, (IMGuessFacialFragment) pair, (Pair<String, String>) 13), 4)).flatMap(new AFunctionS445S0100000_12((Function1) new ALambdaS235S0300000_12((IMGuessFacialFragment) aLambdaS27S0200100_12.l1, (IMGuessFacialFragment) pair, (Pair<String, String>) aLambdaS27S0200100_12.l0, (Map<String, ? extends List<Integer>>) 7), 4)).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12(new Function1<String, Unit>() { // from class: com.bytedance.im.mangguo.answer.IMGuessFacialFragment$decryptPicAndUpload$disposable$2$disposable1$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                IMLog2.LJIIJ(IMModuleTag.CHAT_MANGGUO_CARD, "decryptPicAndUpload all success", null);
                return Unit.INSTANCE;
            }
        }, 9), new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12((IMGuessFacialFragment) aLambdaS27S0200100_12.l1, 78), 9), new Action() { // from class: X.025B
            @Override // io.reactivex.functions.Action
            public final void run() {
                IMLog2.LJIIJ(IMModuleTag.CHAT_MANGGUO_CARD, "decryptPicAndUpload all compelete, 不应该走到这", null);
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S0200100_12(long j, VideoSharePresenter videoSharePresenter, ShareVideoToStoryModel shareVideoToStoryModel, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l1 = videoSharePresenter;
        this.l0 = shareVideoToStoryModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS27S0200100_12) (LINE:67305475) kotlin.jvm.internal.ALambdaS27S0200100_12.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS27S0200100_12) (LINE:67305477) kotlin.jvm.internal.ALambdaS27S0200100_12.l1 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS27S0200100_12, kotlin.jvm.internal.Lambda] */
    public ALambdaS27S0200100_12(long j, long j2, IMGuessFacialFragment iMGuessFacialFragment, Map<String, ? extends List<Integer>> map) {
        long j3;
        Object obj;
        lambda.$t = map;
        lambda.j2 = j3;
        lambda.l1 = obj;
        lambda.l0 = iMGuessFacialFragment;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS27S0200100_12) (LINE:67371008) kotlin.jvm.internal.ALambdaS27S0200100_12.$t int, block:B:2:0x0000 */
    public ALambdaS27S0200100_12(Activity activity, Activity activity2, Function1<Object, Unit> function1, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l1 = activity;
        this.l0 = activity2;
        this.j2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S0200100_12(C0JX5 c0jx5, AlbumSearchTagModel albumSearchTagModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0jx5;
        this.l0 = albumSearchTagModel;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S0200100_12(VideoPublishEditModel videoPublishEditModel, long j, TextModeQuitType textModeQuitType, int i) {
        super(1);
        this.$t = i;
        this.l0 = videoPublishEditModel;
        this.j2 = j;
        this.l1 = textModeQuitType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS27S0200100_12) (LINE:67567616) kotlin.jvm.internal.ALambdaS27S0200100_12.$t int, block:B:2:0x0000 */
    public ALambdaS27S0200100_12(Function1 function1, Function1<? super C0K3X, Unit> function12, Context context, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l1 = function1;
        this.l0 = function12;
        this.j2 = context;
    }
}
