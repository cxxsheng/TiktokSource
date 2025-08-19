package kotlin.jvm.internal;

import X.AnonymousClass1592;
import X.C1120920fAN;
import X.C1898770zOy;
import X.C530420KkP;
import X.C540270L0s;
import Y.AConsumerS99S0100000_12;
import android.graphics.Bitmap;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.permission.PermissionEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.socialnotice.session.config.NoticeConfigApi;
import com.ss.android.ugc.aweme.socialnotice.session.config.SocialNoticeConfigModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS32S1201000_12 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS32S1201000_12 aLambdaS32S1201000_12) {
        PermissionEntry.Companion companion = PermissionEntry.Companion;
        C540270L0s c540270L0s = (C540270L0s) aLambdaS32S1201000_12.l2;
        Object[] array = ((List) aLambdaS32S1201000_12.l1).toArray(new String[0]);
        if (array != null) {
            companion.requestPermissions(c540270L0s, (String[]) array, aLambdaS32S1201000_12.i3, TokenCert.Companion.with(aLambdaS32S1201000_12.s0));
            return Unit.INSTANCE;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS32S1201000_12 aLambdaS32S1201000_12) {
        Bitmap bitmap = (Bitmap) aLambdaS32S1201000_12.l1;
        if (bitmap != null) {
            String str = aLambdaS32S1201000_12.s0;
            int i = aLambdaS32S1201000_12.i3;
            final Function0 function0 = (Function0) aLambdaS32S1201000_12.l2;
            C1120920fAN.LIZLLL(i, Bitmap.CompressFormat.JPEG, bitmap, C1898770zOy.LIZ(str, false));
            C530420KkP.LIZIZ(new Runnable() { // from class: X.0Jc9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v29, types: [T, kotlin.Unit] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS32S1201000_12 aLambdaS32S1201000_12) {
        int i;
        String str;
        boolean z;
        boolean z2 = false;
        if (((AnonymousClass1592) aLambdaS32S1201000_12.l2).i == 50) {
            i = 0;
        } else {
            i = 1;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        Function1 function1 = (Function1) aLambdaS32S1201000_12.l1;
        if (function1 != null) {
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            function1.invoke(Boolean.valueOf(z));
        }
        AnonymousClass1592 anonymousClass1592 = (AnonymousClass1592) aLambdaS32S1201000_12.l2;
        if (i == 1) {
            z2 = true;
        }
        Intrinsics.checkNotNullParameter(anonymousClass1592, "<this>");
        HashMap map = new HashMap();
        map.put("enter_from", "message");
        map.put("enter_method", "long_press");
        map.put("conversation_id", anonymousClass1592.a);
        map.put("account_type", anonymousClass1592.a);
        if (z2) {
            str = "on";
        } else {
            str = "off";
        }
        map.put("to_status", str);
        map.put("enter_from", "message");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("chat_top_click", map, "com.ss.android.ugc.aweme.socialnotice.session.config.SessionInteractExtKt", "com.ss.android.ugc.aweme.socialnotice.session.config.SessionInteractExtKt", "mobStickTopClick", "(Lcom/ss/android/ugc/aweme/socialnotice/session/AbsInteractiveNoticeSessionInteract;Z)V", ProfileManager.VERSION);
        NoticeConfigApi noticeConfigApi = SocialNoticeConfigModel.LIZ;
        int i2 = aLambdaS32S1201000_12.i3;
        String sessionId = aLambdaS32S1201000_12.s0;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        NoticeConfigApi noticeConfigApi2 = SocialNoticeConfigModel.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pin_group_");
        sb.append(i2);
        Observable<BaseResponse> observableObserveOn = noticeConfigApi2.setItem(StringBuilderCache.release(sb), i).doOnNext(new AConsumerS99S0100000_12((Function1) new ALambdaS3S1002000_12(i2, i, sessionId, 1), 98)).doOnError(new AConsumerS99S0100000_12((Function1) AFLambdaS356S0000000_4.get$arr$(578), 98)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        observableObserveOn.subscribe(new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(810), 97), new AConsumerS99S0100000_12((Function1) AFLambdaS356S0000000_4.get$arr$(577), 97));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S1201000_12(C540270L0s c540270L0s, List list, int i, String str, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = c540270L0s;
        this.l1 = list;
        this.i3 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS32S1201000_12(AnonymousClass1592 anonymousClass1592, AnonymousClass1592 anonymousClass15922, Function1<? super Boolean, Unit> function1, int i, String str) {
        super(0);
        this.$t = str;
        this.l2 = anonymousClass1592;
        this.l1 = anonymousClass15922;
        this.i3 = function1;
        this.s0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS32S1201000_12(Bitmap bitmap, Bitmap bitmap2, String str, int i, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = bitmap;
        this.s0 = bitmap2;
        this.i3 = str;
        this.l2 = i;
    }
}
