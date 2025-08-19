package com.ss.android.ugc.aweme.scheduler;

import X.C2201671AzS;
import X.C749650TMa;
import Y.AConsumerS133S0100000_46;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.scheduler.PublishBroadcastReceiver;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.services.publish.IPublishService;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PublishBroadcastReceiver extends BroadcastReceiver {
    public AsyncContext _async_context;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    /* loaded from: classes2.dex */
    public static final class RetryException extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RetryException(String msg) {
            super(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
        }
    }

    public static final void LIZIZ(final String str, Function1 function1) {
        Single.create(new SingleOnSubscribe() { // from class: X.0GDx
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<AwemeDraft> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                C2268221DjV.LIZ().LJJIIZ();
                AwemeDraft awemeDraftQueryDraft = DraftServiceOld.LIZ.queryDraft(str);
                if (awemeDraftQueryDraft == null) {
                    it.tryOnError(new PublishBroadcastReceiver.RetryException("retry onFail draft null"));
                } else {
                    it.onSuccess(awemeDraftQueryDraft);
                }
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS896S0100000_12(function1, (Function1<? super Long, Unit>) 741), 119), new AConsumerS133S0100000_46((Function1) AFLambdaS375S0000000_18.get$arr$(38), 119));
    }

    public static void LIZ(Context context, Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (Intrinsics.areEqual(intent.getStringExtra("DEBUG_MSG"), "MSG_SUCCESS")) {
            PublishScheduler.INSTANCE.log("PublishBroadcastReceiver onReceive success");
            return;
        }
        C2201671AzS.LIZ();
        String stringExtra = intent.getStringExtra("creation_id");
        final String stringExtra2 = intent.getStringExtra("draft_key");
        PublishScheduler publishScheduler = PublishScheduler.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishBroadcastReceiver onReceive intentCreationId:");
        sb.append(stringExtra);
        sb.append(" draftKey:");
        sb.append(stringExtra2);
        publishScheduler.log(StringBuilderCache.release(sb));
        final AFLambdaS375S0000000_18 aFLambdaS375S0000000_18 = AFLambdaS375S0000000_18.get$arr$(39);
        if (stringExtra2 != null && stringExtra2.length() != 0) {
            LIZIZ(stringExtra2, aFLambdaS375S0000000_18);
            return;
        }
        C749650TMa c749650TMa = C749650TMa.LIZ;
        IPublishService.OnGetRecoverDraftCallback onGetRecoverDraftCallback = new IPublishService.OnGetRecoverDraftCallback() { // from class: X.1AzT
            @Override // com.ss.android.ugc.aweme.services.publish.IPublishService.OnGetRecoverDraftCallback
            public final void onFail() {
                PublishScheduler.reportError("PublishBroadcastReceiver retry onFail, try draftKey", true);
                String str = stringExtra2;
                if (str != null && str.length() != 0) {
                    PublishBroadcastReceiver.LIZIZ(stringExtra2, aFLambdaS375S0000000_18);
                }
            }

            @Override // com.ss.android.ugc.aweme.services.publish.IPublishService.OnGetRecoverDraftCallback
            public final void onSuccess(AwemeDraft draft) {
                Intrinsics.checkNotNullParameter(draft, "draft");
                aFLambdaS375S0000000_18.invoke(draft);
            }
        };
        c749650TMa.getClass();
        C749650TMa.LJ(onGetRecoverDraftCallback);
    }
}
