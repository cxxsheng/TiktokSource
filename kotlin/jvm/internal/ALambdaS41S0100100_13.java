package kotlin.jvm.internal;

import X.C099G;
import X.C0LW8;
import X.C0M80;
import X.C1G59;
import X.C398700FdR;
import X.C418110GKw;
import X.C721270SAw;
import X.C726130STo;
import X.InterfaceC393770FPg;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.repo.PublisherRes;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.MentionState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.MentionTipsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.view.IMNewShootTogetherDetailDialog;
import com.ss.android.ugc.aweme.im.service.service.IExternalSTService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public class ALambdaS41S0100100_13 extends Lambda implements Function1 {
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
            case 10:
                return invoke$10(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS41S0100100_13 aLambdaS41S0100100_13, Object obj) {
        String message;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("sd_available_size", aLambdaS41S0100100_13.j1);
        Throwable cause = ((Exception) aLambdaS41S0100100_13.l0).getCause();
        if (cause != null) {
            message = cause.getMessage();
        } else {
            message = null;
        }
        creativeMobEvent.appendParam("error_desc", message);
        creativeMobEvent.appendParam("type", "EncodeSynthetiseTask");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS41S0100100_13 aLambdaS41S0100100_13, Object obj) {
        String message;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("sd_available_size", aLambdaS41S0100100_13.j1);
        Throwable cause = ((Exception) aLambdaS41S0100100_13.l0).getCause();
        if (cause != null) {
            message = cause.getMessage();
        } else {
            message = null;
        }
        creativeMobEvent.appendParam("error_desc", message);
        creativeMobEvent.appendParam("type", "CompileTask");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS41S0100100_13 aLambdaS41S0100100_13, Object obj) {
        String message;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("sd_available_size", aLambdaS41S0100100_13.j1);
        Throwable cause = ((Exception) aLambdaS41S0100100_13.l0).getCause();
        if (cause != null) {
            message = cause.getMessage();
        } else {
            message = null;
        }
        creativeMobEvent.appendParam("error_desc", message);
        creativeMobEvent.appendParam("type", "VideoCompileSubTask");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS41S0100100_13 aLambdaS41S0100100_13, Object obj) {
        String message;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("sd_available_size", aLambdaS41S0100100_13.j1);
        Throwable cause = ((Exception) aLambdaS41S0100100_13.l0).getCause();
        if (cause != null) {
            message = cause.getMessage();
        } else {
            message = null;
        }
        creativeMobEvent.appendParam("error_desc", message);
        creativeMobEvent.appendParam("type", "InfiniSingleVideoCompileTask");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS41S0100100_13 aLambdaS41S0100100_13, Object obj) {
        Integer numValueOf;
        List<? extends C099G> list = (List) obj;
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMediasGroupByFolderFirstRender: subscribe ");
        Intrinsics.checkNotNull(list);
        C099G c099g = (C099G) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        if (c099g != null) {
            numValueOf = Integer.valueOf(c099g.LIZ());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", time cost: ");
        sb.append(System.currentTimeMillis() - aLambdaS41S0100100_13.j1);
        C1G59.LJIILJJIL(c418110GKw, "MediaRepoManager", StringBuilderCache.release(sb));
        C0M80 c0m80 = (C0M80) aLambdaS41S0100100_13.l0;
        if (c0m80 != null) {
            c0m80.LIZ(list);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS41S0100100_13 aLambdaS41S0100100_13, Object obj) {
        C0LW8 c0lw8 = (C0LW8) obj;
        int i = c0lw8.LIZIZ;
        int i2 = c0lw8.LIZJ;
        if (i <= i2) {
            while (true) {
                ((C726130STo) aLambdaS41S0100100_13.l0).getAllWavePoints().add(new Pair<>(Long.valueOf(i * 33), Float.valueOf(c0lw8.LIZ[i])));
                if (i == i2) {
                    break;
                }
                i++;
            }
        }
        if (c0lw8.LIZLLL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("timeCost ");
            sb.append(System.currentTimeMillis() - aLambdaS41S0100100_13.j1);
            C721270SAw.LIZIZ("getWave", StringBuilderCache.release(sb));
            ((C726130STo) aLambdaS41S0100100_13.l0).requestLayout();
            ((C726130STo) aLambdaS41S0100100_13.l0).postInvalidate();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS41S0100100_13 aLambdaS41S0100100_13, Object obj) {
        Integer numValueOf;
        List<? extends C099G> list = (List) obj;
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadMediasGroup: subscribe ");
        Intrinsics.checkNotNull(list);
        C099G c099g = (C099G) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        if (c099g != null) {
            numValueOf = Integer.valueOf(c099g.LIZ());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", time cost: ");
        sb.append(System.currentTimeMillis() - aLambdaS41S0100100_13.j1);
        C1G59.LJIILJJIL(c418110GKw, "MediaRepoManager", StringBuilderCache.release(sb));
        C0M80 c0m80 = (C0M80) aLambdaS41S0100100_13.l0;
        if (c0m80 != null) {
            c0m80.LIZ(list);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS41S0100100_13 aLambdaS41S0100100_13, Object obj) {
        String str = (String) obj;
        if (str != null && aLambdaS41S0100100_13.j1 == ((MentionTipsCellLogic) aLambdaS41S0100100_13.l0).getCurrentMessage().getMsgId()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("回复了 ");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            if (!Intrinsics.areEqual(strRelease, ((MentionState) ((MentionTipsCellLogic) aLambdaS41S0100100_13.l0).getStateReference().LIZ).getText())) {
                ((MentionTipsCellLogic) aLambdaS41S0100100_13.l0).setState(new ALambdaS64S1000000_13(strRelease, 4));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS41S0100100_13 aLambdaS41S0100100_13, Object obj) {
        String string;
        String loraTaskId;
        Long conShortId;
        BaseResponse baseResponse = (BaseResponse) obj;
        List<InterfaceC393770FPg> list = C398700FdR.LIZ;
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams = ((IMNewShootTogetherDetailDialog) aLambdaS41S0100100_13.l0).params;
        if (innerAIPhotoDetailParticipateParams != null && (conShortId = innerAIPhotoDetailParticipateParams.getConShortId()) != null) {
            string = conShortId.toString();
        } else {
            string = null;
        }
        C398700FdR.LIZ("im/mix_photo_sync/", "msg_detail", true, string, Integer.valueOf(baseResponse.error_code), Integer.valueOf(baseResponse.status_code), Long.valueOf(System.currentTimeMillis() - aLambdaS41S0100100_13.j1), null);
        IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("detailDialog asyncMixPhoto taskId");
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams2 = ((IMNewShootTogetherDetailDialog) aLambdaS41S0100100_13.l0).params;
        if (innerAIPhotoDetailParticipateParams2 != null) {
            loraTaskId = innerAIPhotoDetailParticipateParams2.getLoraTaskId();
        } else {
            loraTaskId = null;
        }
        sb.append(loraTaskId);
        sb.append(" success");
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS41S0100100_13 aLambdaS41S0100100_13, Object obj) {
        String str;
        C0M80 c0m80;
        C0M80 c0m802;
        PublisherRes publisherRes = (PublisherRes) obj;
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMediasGroupByFolderObservable: subscribe ");
        C099G c099g = (C099G) CollectionsKt___CollectionsKt.firstOrNull((List) publisherRes.LIZ);
        Integer numValueOf = null;
        if (c099g != null) {
            str = c099g.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(" : ");
        C099G c099g2 = (C099G) CollectionsKt___CollectionsKt.firstOrNull((List) publisherRes.LIZ);
        if (c099g2 != null) {
            numValueOf = Integer.valueOf(c099g2.LIZ());
        }
        sb.append(numValueOf);
        sb.append(", time cost: ");
        sb.append(System.currentTimeMillis() - aLambdaS41S0100100_13.j1);
        C1G59.LJIILJJIL(c418110GKw, "MediaRepoManager", StringBuilderCache.release(sb));
        PublisherRes.Status status = publisherRes.LIZJ;
        PublisherRes.Status status2 = PublisherRes.Status.END_WITH_EMPTY;
        if (status != status2 && (c0m802 = (C0M80) aLambdaS41S0100100_13.l0) != null) {
            c0m802.LIZ(publisherRes.LIZ);
        }
        Throwable th = publisherRes.LIZLLL;
        if (th != null) {
            C1G59.LJIIIIZZ(c418110GKw, "MediaRepoManager", th);
            C0M80 c0m803 = (C0M80) aLambdaS41S0100100_13.l0;
            if (c0m803 != null) {
                c0m803.onFailed(publisherRes.LIZLLL);
            }
        }
        PublisherRes.Status status3 = publisherRes.LIZJ;
        if ((status3 == PublisherRes.Status.END || status3 == status2) && (c0m80 = (C0M80) aLambdaS41S0100100_13.l0) != null) {
            c0m80.LIZIZ(publisherRes.LIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS41S0100100_13 aLambdaS41S0100100_13, Object obj) {
        Object rawResponse;
        BaseResponse baseResponse;
        String string;
        Integer numValueOf;
        Integer numValueOf2;
        String loraTaskId;
        Integer numValueOf3;
        Integer numValueOf4;
        Long conShortId;
        ApiServerException apiServerException;
        Throwable th = (Throwable) obj;
        if ((th instanceof ApiServerException) && (apiServerException = (ApiServerException) th) != null) {
            rawResponse = apiServerException.getRawResponse();
        } else {
            rawResponse = null;
        }
        if (rawResponse instanceof BaseResponse) {
            baseResponse = (BaseResponse) rawResponse;
        } else {
            baseResponse = null;
        }
        List<InterfaceC393770FPg> list = C398700FdR.LIZ;
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams = ((IMNewShootTogetherDetailDialog) aLambdaS41S0100100_13.l0).params;
        if (innerAIPhotoDetailParticipateParams != null && (conShortId = innerAIPhotoDetailParticipateParams.getConShortId()) != null) {
            string = conShortId.toString();
        } else {
            string = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS41S0100100_13.j1;
        if (baseResponse != null) {
            numValueOf = Integer.valueOf(baseResponse.error_code);
            numValueOf2 = Integer.valueOf(baseResponse.status_code);
        } else {
            numValueOf = null;
            numValueOf2 = null;
        }
        C398700FdR.LIZ("im/mix_photo_sync/", "msg_detail", false, string, numValueOf, numValueOf2, Long.valueOf(jCurrentTimeMillis), null);
        IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("detailDialog asyncMixPhoto taskId");
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams2 = ((IMNewShootTogetherDetailDialog) aLambdaS41S0100100_13.l0).params;
        if (innerAIPhotoDetailParticipateParams2 != null) {
            loraTaskId = innerAIPhotoDetailParticipateParams2.getLoraTaskId();
        } else {
            loraTaskId = null;
        }
        sb.append(loraTaskId);
        sb.append(" fail statusCode: ");
        if (baseResponse != null) {
            numValueOf3 = Integer.valueOf(baseResponse.status_code);
        } else {
            numValueOf3 = null;
        }
        sb.append(numValueOf3);
        sb.append(", errorCode: ");
        if (baseResponse != null) {
            numValueOf4 = Integer.valueOf(baseResponse.error_code);
        } else {
            numValueOf4 = null;
        }
        sb.append(numValueOf4);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS41S0100100_13(long j, MentionTipsCellLogic mentionTipsCellLogic, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = mentionTipsCellLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS41S0100100_13(long j, Exception exc, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = exc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS41S0100100_13(long j, C0M80 c0m80, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = c0m80;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS41S0100100_13(IMNewShootTogetherDetailDialog iMNewShootTogetherDetailDialog, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = iMNewShootTogetherDetailDialog;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS41S0100100_13(C726130STo c726130STo, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = c726130STo;
        this.j1 = j;
    }
}
