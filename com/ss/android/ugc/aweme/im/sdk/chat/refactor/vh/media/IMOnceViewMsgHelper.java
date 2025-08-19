package com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.media;

import X.C0K4Z;
import X.C539450Kyy;
import X.InterfaceC2060407vT;
import Y.AActionS576S0100000_12;
import Y.AConsumerS99S0100000_12;
import Y.AFunctionS445S0100000_12;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImOnceViewShowExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.media.IMOnceViewMsgHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.media.MarkReadMsgIdData;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes5.dex */
public final class IMOnceViewMsgHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(247));

    public interface IOnlySeeOnceService {
        @POST("/aweme/v1/im/read_once/has_read")
        Observable<HasReadData> getHasRead(@Body PostGetMsgReadBody postGetMsgReadBody);

        @GET("/aweme/v1/im/read_once/show")
        Observable<ReadOnceShow> getReadShow(@Query("msg_ids") String str, @Query("conversation_short_id") long j);

        @GET("/aweme/v1/im/read_once/detail")
        Observable<SeeOnceDetail> getSeeOnceDetail(@Query("msg_id") long j, @Query("conversation_short_id") long j2);

        @POST("/aweme/v1/im/read_once/mark")
        Observable<BaseResponse> markRead(@Query("msg_ids") String str, @Query("conversation_short_id") long j);
    }

    public static IOnlySeeOnceService LIZJ() {
        return (IOnlySeeOnceService) LIZ.getValue();
    }

    static {
        if (ImOnceViewShowExperiment.LIZ()) {
            Task.delay(ImSdkSlowDbOpCostLimitSettings.DEFAULT).continueWith((Continuation<Void, TContinuationResult>) new Continuation() { // from class: X.0JjJ
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    MarkReadMsgIdData markReadMsgIdData;
                    List<Pair<Long, Long>> msgId;
                    IMLog iMLog = IMLog.LIZ;
                    Lazy lazy = IMOnceViewMsgHelper.LIZ;
                    String string = Keva.getRepo("IMOnceViewMsg").getString("mark_read_error", "");
                    if (string != null && string.length() != 0 && (markReadMsgIdData = (MarkReadMsgIdData) C20437514rK.LIZ(MarkReadMsgIdData.class, string)) != null && (msgId = markReadMsgIdData.getMsgId()) != null && !msgId.isEmpty()) {
                        MarkReadMsgIdData markReadMsgIdData2 = new MarkReadMsgIdData(new ArrayList());
                        Observable.fromIterable(markReadMsgIdData.getMsgId()).subscribeOn(ImThreadManager.LIZLLL()).flatMap(new AFunctionS445S0100000_12((Function1) new ALambdaS896S0100000_12(markReadMsgIdData2, 420), 18)).subscribe(new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(398), 49), new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(399), 49), new AActionS576S0100000_12(markReadMsgIdData2, 3));
                    }
                    return Unit.INSTANCE;
                }
            }, ImThreadManager.LIZ());
        }
    }

    public static int LIZLLL(Message msg) {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(msg, "msg");
        String str = msg.getExt().get("s:once_view_count");
        if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            return intOrNull.intValue();
        }
        return 0;
    }

    public static Boolean LJFF(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        String str = msg.getLocalExt().get("a:once_ref_msg_recall");
        if (str != null) {
            return Boolean.valueOf(Intrinsics.areEqual(str, ProfileManager.VERSION));
        }
        return null;
    }

    public static Observable LJ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        IOnlySeeOnceService iOnlySeeOnceServiceLIZJ = LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(msg.getMsgId());
        sb.append(']');
        Observable<ReadOnceShow> observableSubscribeOn = iOnlySeeOnceServiceLIZJ.getReadShow(StringBuilderCache.release(sb), msg.getConversationShortId()).subscribeOn(ImThreadManager.LIZLLL());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    public static Observable LJI(Message msg) {
        Observable map;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Observable observableSubscribeOn = Observable.just(msg).flatMap(new AFunctionS445S0100000_12((Function1) new ALambdaS896S0100000_12(msg, 418), 18)).subscribeOn(ImThreadManager.LIZLLL());
        if (observableSubscribeOn != null && (map = observableSubscribeOn.map(new AFunctionS445S0100000_12((Function1) new ALambdaS918S0100000_34(msg, 809), 18))) != null) {
            return map.observeOn(AndroidSchedulers.mainThread());
        }
        return null;
    }

    public static void LJII(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.isSelf()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msgId = ");
        sb.append(msg.getMsgId());
        IMLog.i(StringBuilderCache.release(sb));
        LJIIIIZZ(msg, true);
        IOnlySeeOnceService iOnlySeeOnceServiceLIZJ = LIZJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('[');
        sb2.append(msg.getMsgId());
        sb2.append(']');
        iOnlySeeOnceServiceLIZJ.markRead(StringBuilderCache.release(sb2), msg.getConversationShortId()).subscribeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(397), 49), new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(msg, 419), 49));
    }

    public static void LJIIIIZZ(Message message, boolean z) {
        String str;
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        message.addLocalExt("a:once_view_local_done", str);
        UpdateMessageParam.LJIIIIZZ.getClass();
        CommonExtKt.LJJLIIIJ(message, UpdateMessageParam.LJIIJJI);
    }

    public static void LIZIZ(Message msg, Function1 function1) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (C539450Kyy.LIZIZ(msg) == null) {
            if (LIZLLL(msg) == 0) {
                IMLog.i("setLocalUserRead false when no read");
                LJIIIIZZ(msg, false);
                if (function1 != null) {
                    function1.invoke(Boolean.FALSE);
                    return;
                }
                return;
            }
            LJ(msg).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS477S0200000_4(msg, (Message) function1, (Function1<? super Boolean, Unit>) 41), 49), new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(function1, (Function1<? super Long, Unit>) 415), 49));
            return;
        }
        if (function1 == null) {
            return;
        }
        function1.invoke(C539450Kyy.LIZIZ(msg));
    }

    public static void LIZ(List msgIdList, long j, C0K4Z callback) {
        Intrinsics.checkNotNullParameter(msgIdList, "msgIdList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Observable<HasReadData> observableSubscribeOn = LIZJ().getHasRead(new PostGetMsgReadBody(msgIdList, j)).subscribeOn(ImThreadManager.LIZLLL()).subscribeOn(ImThreadManager.LIZLLL());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        observableSubscribeOn.subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS888S0100000_4((InterfaceC2060407vT) callback, 290), 49), new AConsumerS99S0100000_12((Function1) new ALambdaS888S0100000_4((InterfaceC2060407vT) callback, 291), 49));
    }
}
