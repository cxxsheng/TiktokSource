package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.net;

import X.C0K53;
import X.C533320Kp5;
import X.C533330Kp6;
import X.C533360Kp9;
import X.C533370KpA;
import X.C693502gU;
import Y.AConsumerS99S0100000_12;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.mangguo.MangguoNetpi;
import com.ss.android.ugc.aweme.im.business.mangguo.answer.response.RecognizeSenseAnswerGetResponse;
import com.ss.android.ugc.aweme.im.business.mangguo.answer.response.RecognizeSenseAnswerUploadResponse;
import com.ss.android.ugc.aweme.im.business.mangguo.answer.response.RecognizeSenseExerciseGetResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.setting.FacialGuessCardData;
import com.ss.android.ugc.aweme.im.setting.FacialGuessMessageCard;
import com.ss.android.ugc.aweme.im.setting.SpringFacialSettings;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class IMFacialRequestViewModel extends ViewModel {
    public static final /* synthetic */ int d = 0;
    public final CompositeDisposable a = new CompositeDisposable();
    public final ConcurrentHashMap<String, Pair<Long, RecognizeSenseAnswerGetResponse>> b = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Pair<Long, RecognizeSenseExerciseGetResponse>> c = new ConcurrentHashMap<>();

    public final void onDestroy() {
        C693502gU.LIZ("IMFacialRequestViewModel-onDestroy", new ALambdaS843S0100000_12(this, 107));
    }

    public final void al1(String secExerciseAnswerId, Function1<? super RecognizeSenseAnswerGetResponse, Unit> callback) {
        boolean z;
        long cardCacheTimestamp;
        FacialGuessCardData result;
        Intrinsics.checkNotNullParameter(secExerciseAnswerId, "secExerciseAnswerId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (secExerciseAnswerId.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            callback.invoke(null);
            return;
        }
        Pair<Long, RecognizeSenseAnswerGetResponse> pair = this.b.get(secExerciseAnswerId);
        if (pair == null) {
            callback.invoke(null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - pair.getFirst().longValue();
        FacialGuessMessageCard facialGuessCardData = SpringFacialSettings.LIZ().getFacialGuessCardData();
        if (facialGuessCardData != null && (result = facialGuessCardData.getResult()) != null) {
            cardCacheTimestamp = result.getCardCacheTimestamp();
        } else {
            cardCacheTimestamp = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        }
        if (jCurrentTimeMillis > cardCacheTimestamp) {
            this.b.remove(secExerciseAnswerId);
            callback.invoke(null);
        } else {
            callback.invoke(pair.getSecond());
        }
    }

    public final void bl1(String secExerciseId, Function1<? super RecognizeSenseExerciseGetResponse, Unit> callback) {
        boolean z;
        long cardCacheTimestamp;
        FacialGuessCardData game;
        Intrinsics.checkNotNullParameter(secExerciseId, "secExerciseId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (secExerciseId.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            callback.invoke(null);
            return;
        }
        Pair<Long, RecognizeSenseExerciseGetResponse> pair = this.c.get(secExerciseId);
        if (pair == null) {
            callback.invoke(null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - pair.getFirst().longValue();
        FacialGuessMessageCard facialGuessCardData = SpringFacialSettings.LIZ().getFacialGuessCardData();
        if (facialGuessCardData != null && (game = facialGuessCardData.getGame()) != null) {
            cardCacheTimestamp = game.getCardCacheTimestamp();
        } else {
            cardCacheTimestamp = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        }
        if (jCurrentTimeMillis > cardCacheTimestamp) {
            this.c.remove(secExerciseId);
            callback.invoke(null);
        } else {
            callback.invoke(pair.getSecond());
        }
    }

    public final void Yk1(C0K53 requestBody, Function1<? super RecognizeSenseAnswerUploadResponse, Unit> callback, Function1<? super Throwable, Unit> error) {
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(error, "error");
        IMModuleTag iMModuleTag = IMModuleTag.RECOGNIZE_SENSE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("commitAnswer request ");
        sb.append(requestBody);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        MangguoNetpi mangguoNetpi = C533370KpA.LIZ;
        IMLog2.LJIIJ(iMModuleTag, "commitAnswer", null);
        this.a.add(C533370KpA.LIZ.commitAnswerResult(requestBody).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12((Function1) callback, (Function1<? super Long, Unit>) 377), 41), new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12((Function1) error, (Function1<? super Long, Unit>) 378), 41)));
    }

    public final void cl1(C533360Kp9 requestInfo, Function1<? super RecognizeSenseAnswerGetResponse, Unit> callback, Function1<? super Throwable, Unit> error) {
        Intrinsics.checkNotNullParameter(requestInfo, "requestInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(error, "error");
        this.a.add(C533370KpA.LIZ(requestInfo).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS235S0300000_12(requestInfo, (C533360Kp9) this, (IMFacialRequestViewModel) callback, (Function1<? super RecognizeSenseAnswerGetResponse, Unit>) 28), 41), new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12((Function1) error, (Function1<? super Long, Unit>) 379), 41)));
    }

    public final void dl1(C533330Kp6 facialInfo, int i, Function1<? super RecognizeSenseExerciseGetResponse, Unit> callback, Function1<? super Throwable, Unit> error) {
        long jLongValue;
        int iIntValue;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(facialInfo, "facialInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(error, "error");
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_MANGGUO_CARD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getGameResult, uid = ");
        sb.append(facialInfo.LIZ);
        sb.append(", topicId = ");
        sb.append(facialInfo.LIZIZ);
        sb.append(", conversationId = ");
        sb.append(facialInfo.LIZJ);
        sb.append(", conversationShortId = ");
        sb.append(facialInfo.LIZLLL);
        sb.append(", conversationType = ");
        sb.append(facialInfo.LJFF);
        sb.append(", messageId = ");
        sb.append(facialInfo.LJI);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        String str = facialInfo.LIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = facialInfo.LIZIZ;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = facialInfo.LIZJ;
        if (str4 != null) {
            str2 = str4;
        }
        Long l = facialInfo.LIZLLL;
        Integer num = facialInfo.LJFF;
        Long l2 = facialInfo.LJI;
        if (l2 != null) {
            jLongValue = l2.longValue();
        } else {
            jLongValue = 0;
        }
        ALambdaS235S0300000_12 aLambdaS235S0300000_12 = new ALambdaS235S0300000_12(facialInfo, (C533330Kp6) this, (IMFacialRequestViewModel) callback, (Function1<? super RecognizeSenseExerciseGetResponse, Unit>) 29);
        final ALambdaS885S0100000_1 aLambdaS885S0100000_1 = new ALambdaS885S0100000_1(error, (Function1<? super Boolean, Unit>) 186);
        C533320Kp5 c533320Kp5 = new C533320Kp5(str3, str, Integer.valueOf(i), str2, l, num, Long.valueOf(jLongValue));
        MangguoNetpi mangguoNetpi = C533370KpA.LIZ;
        String strLJ = c533320Kp5.LJ();
        String strLJFF = c533320Kp5.LJFF();
        if (c533320Kp5.LIZLLL() == null) {
            iIntValue = 1;
        } else {
            iIntValue = c533320Kp5.LIZLLL().intValue();
        }
        String strLIZ = c533320Kp5.LIZ();
        Long lLIZIZ = c533320Kp5.LIZIZ();
        if (c533320Kp5.LIZJ() == null) {
            iIntValue2 = 0;
        } else {
            iIntValue2 = c533320Kp5.LIZJ().intValue();
        }
        this.a.add(mangguoNetpi.queryTopicInfo(strLJ, strLJFF, iIntValue, strLIZ, lLIZIZ, iIntValue2, c533320Kp5.LJI()).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12((Function1) aLambdaS235S0300000_12, (Function1<? super Long, Unit>) 380), 41), new AConsumerS99S0100000_12((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.net.IMFacialRequestViewModel$queryGameResult$disposable$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                Function1<Throwable, Unit> function1 = aLambdaS885S0100000_1;
                Intrinsics.checkNotNull(th2);
                function1.invoke(th2);
                return Unit.INSTANCE;
            }
        }, 41)));
    }

    public static C533330Kp6 Zk1(Integer num, Long l, String str, String str2, Long l2, String str3) {
        return new C533330Kp6(str, str2, str3, l, null, num, l2, null, 3984);
    }
}
