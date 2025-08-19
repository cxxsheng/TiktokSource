package com.ss.android.ugc.aweme.shortvideo.infini;

import X.C0TV2;
import X.C545560LLb;
import X.C732750Shy;
import Y.AActionS71S1200000_18;
import Y.AConsumerS105S0100000_18;
import Y.AFunctionS451S0100000_18;
import Y.AOSubscribeS196S0300000_18;
import android.content.Context;
import bolts.Task;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes11.dex */
public final class InfiniOriginSoundUploader {

    public interface InfiniAudioUploadApi {
        @FormUrlEncoded
        @POST("/aweme/v2/aweme/audiotrack/update/")
        Task<BaseResponse> uploadAudio(@Field("aweme_id") String str, @Field("slides_audio_track") String str2);
    }

    public static void LIZ(String msg, boolean z) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (z) {
            C545560LLb.LIZJ.LJFF("slides_upload_task_tag_audio", msg);
        } else {
            C545560LLb.LIZJ.LJIIJJI("slides_upload_task_tag_audio", msg);
        }
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.util.ArrayList] */
    public final void LIZIZ(CreationData creationData, String awemeId, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (C732750Shy.LIZ()) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new ArrayList();
            Observable observableCreate = Observable.create(new AOSubscribeS196S0300000_18(creationData, this, context, 0));
            final ALambdaS902S0100000_18 aLambdaS902S0100000_18 = new ALambdaS902S0100000_18(this, 133);
            observableCreate.filter(new Predicate(aLambdaS902S0100000_18) { // from class: X.0TV3
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS902S0100000_18, "function");
                    this.a = aLambdaS902S0100000_18;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).flatMap(new AFunctionS451S0100000_18(new ALambdaS491S0200000_18(this, creationData, 43), 5)).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS491S0200000_18(this, (InfiniOriginSoundUploader) objectRef, (Ref.ObjectRef<ArrayList<C0TV2>>) 44), 20), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 134), 20), new AActionS71S1200000_18(this, objectRef, awemeId, 0));
        }
    }
}
