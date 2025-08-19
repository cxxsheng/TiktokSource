package kotlin.jvm.internal;

import X.C13F5;
import X.C13I1;
import X.C13WZ;
import X.C1544500qBZ;
import X.C1671130tTo;
import X.C20049013Px;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.AdV1CardComponent;
import com.ss.android.ugc.aweme.commercialize.pitaya.refactor.AwemeAdPitayaRefactorService;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.monitor.BlockType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.groot.model.QuestionCache;
import com.ss.android.ugc.aweme.groot.service.IGrootFeedService;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.QuestionCacheComponent;
import com.ss.android.ugc.aweme.player.sdk.psmv3.control.AccelerateControl;
import com.ss.android.ugc.aweme.player.sdk.psmv3.control.ColdBootAsyncControl;
import com.ss.android.ugc.aweme.video.preload.DVideoPreloadManager;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class ALambdaS184S0101000_40 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS184S0101000_40 aLambdaS184S0101000_40) {
        ((DVideoPreloadManager) aLambdaS184S0101000_40.l0).LIZLLL.LJJLIIIJILLIZJL(aLambdaS184S0101000_40.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS184S0101000_40 aLambdaS184S0101000_40) {
        ((DVideoPreloadManager) aLambdaS184S0101000_40.l0).LIZLLL.LJJLIIJ(aLambdaS184S0101000_40.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS184S0101000_40 aLambdaS184S0101000_40) {
        ((DVideoPreloadManager) aLambdaS184S0101000_40.l0).LIZLLL.LJJIJIIJIL(aLambdaS184S0101000_40.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS184S0101000_40 aLambdaS184S0101000_40) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStart: position=");
        sb.append(aLambdaS184S0101000_40.i1);
        sb.append(", isCache=");
        sb.append(HangoutUtilsKt.LJFF((Aweme) aLambdaS184S0101000_40.l0));
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS184S0101000_40 aLambdaS184S0101000_40) {
        ((AdV1CardComponent) aLambdaS184S0101000_40.l0).LJJLIIIJLJLI(aLambdaS184S0101000_40.i1);
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("status", "preload");
            eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_EXTRA, "request_failed");
            iAppLogDepend.onEventV3Map("ad_quick_slide_card_preload", eventMapBuilderNewBuilder.builder());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS184S0101000_40 aLambdaS184S0101000_40) {
        AwemeAdPitayaRefactorService awemeAdPitayaRefactorService = AwemeAdPitayaRefactorService.LIZ;
        AwemeAdPitayaRefactorService.LIZJ = (C13F5) aLambdaS184S0101000_40.l0;
        AwemeAdPitayaRefactorService awemeAdPitayaRefactorService2 = AwemeAdPitayaRefactorService.LIZ;
        if (awemeAdPitayaRefactorService2.LJIIJ() != -1 || aLambdaS184S0101000_40.i1 <= 1) {
            if (aLambdaS184S0101000_40.i1 > awemeAdPitayaRefactorService2.LJIIJ()) {
                AwemeAdPitayaRefactorService.LIZLLL = aLambdaS184S0101000_40.i1;
            }
            AwemeAdPitayaRefactorService.LIZLLL = Math.max(AwemeAdPitayaRefactorService.LIZLLL, aLambdaS184S0101000_40.i1);
            if (awemeAdPitayaRefactorService2.LJIIIIZZ().LJIIZILJ()) {
                awemeAdPitayaRefactorService2.LJIIZILJ(0, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS184S0101000_40 aLambdaS184S0101000_40) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put(MiPushCommandMessage.KEY_REASON, (BlockType) aLambdaS184S0101000_40.l0).put("network_type", NetworkUtils.getNetworkTypeFast(AppContextManager.INSTANCE.getApplicationContext()).name());
        C13WZ.a.getClass();
        JSONObject jSONObjectPut2 = jSONObjectPut.put("internet_speed", C20049013Px.LIZLLL()).put("release_ret", aLambdaS184S0101000_40.i1);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
        return jSONObjectPut2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS184S0101000_40 aLambdaS184S0101000_40) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ensureState error : ");
        sb.append(((AccelerateControl) aLambdaS184S0101000_40.l0).LJIIIIZZ);
        sb.append(" >= ");
        sb.append(aLambdaS184S0101000_40.i1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS184S0101000_40 aLambdaS184S0101000_40) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ensureState error : ");
        sb.append(((ColdBootAsyncControl) aLambdaS184S0101000_40.l0).LJIIIIZZ);
        sb.append(" >= ");
        sb.append(aLambdaS184S0101000_40.i1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS184S0101000_40 aLambdaS184S0101000_40) {
        SmartService service;
        String str;
        IGrootFeedService.LIZ.getClass();
        QuestionCache questionCacheLJFF = C1671130tTo.LIZIZ.LJFF(15, Integer.valueOf(aLambdaS184S0101000_40.i1));
        Integer numLJJLJLI = questionCacheLJFF.LJJLJLI();
        if (numLJJLJLI != null && numLJJLJLI.intValue() == 170010) {
            C13I1.LIZ(((QuestionCacheComponent) aLambdaS184S0101000_40.l0).LJIILIIL().getFragment()).a.postValue(questionCacheLJFF);
            QuestionCacheComponent questionCacheComponent = (QuestionCacheComponent) aLambdaS184S0101000_40.l0;
            int i = aLambdaS184S0101000_40.i1;
            questionCacheComponent.getClass();
            if (i != 1) {
                if (i != 2) {
                    str = "";
                } else {
                    str = "long_video_in_question_last_time_get_cache";
                }
            } else {
                str = "long_video_out_question_last_time_get_cache";
            }
            if (str.length() <= 0) {
                str = null;
            }
            QuestionCacheComponent.e.storeLong(str, System.currentTimeMillis());
        } else {
            QuestionCacheComponent questionCacheComponent2 = (QuestionCacheComponent) aLambdaS184S0101000_40.l0;
            if (!questionCacheComponent2.c && !questionCacheComponent2.d && (service = SmartServiceManager.Companion.instance().getService("smart_long_video_feed_questionnaire")) != null && service.enable()) {
                service.LIZIZ(questionCacheComponent2);
                questionCacheComponent2.c = true;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS184S0101000_40(C13F5 c13f5, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = c13f5;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS184S0101000_40(AccelerateControl accelerateControl, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = accelerateControl;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS184S0101000_40(AdV1CardComponent adV1CardComponent, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = adV1CardComponent;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS184S0101000_40(DVideoPreloadManager dVideoPreloadManager, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = dVideoPreloadManager;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS184S0101000_40(ColdBootAsyncControl coldBootAsyncControl, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = coldBootAsyncControl;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS184S0101000_40(BlockType blockType, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = blockType;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS184S0101000_40(int i, QuestionCacheComponent questionCacheComponent, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = questionCacheComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS184S0101000_40(int i, Aweme aweme, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = aweme;
    }
}
