package kotlin.jvm.internal;

import X.C192P;
import X.C2324911Fsk;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.delegate.FeedbackDelegate;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.ExtRequestInfo;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.feedback.SubmitFeedBackRequestData;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.util.DataUtil;
import com.ss.android.ugc.aweme.commercialize.pitaya.controller.AnchorChangeModelController;
import com.ss.android.ugc.aweme.dislike.DislikeHelper;
import com.ss.android.ugc.aweme.dislike.presenter.FeedDislikeBasePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes40.dex */
public class ALambdaS71S1300000_44 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS71S1300000_44 aLambdaS71S1300000_44, Object obj) throws JSONException {
        Function1<? super Boolean, Unit> onComplete = (Function1) obj;
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        ((AnchorChangeModelController) aLambdaS71S1300000_44.l3).LIZJ((Aweme) aLambdaS71S1300000_44.l1, aLambdaS71S1300000_44.s0, (Function1) aLambdaS71S1300000_44.l2, onComplete);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS71S1300000_44 aLambdaS71S1300000_44, Object obj) {
        String authorUid = ((Aweme) aLambdaS71S1300000_44.l1).getAuthorUid();
        Intrinsics.checkNotNullExpressionValue(authorUid, "getAuthorUid(...)");
        DislikeHelper.LIZ(authorUid);
        ((FeedDislikeBasePresenter) aLambdaS71S1300000_44.l3).LJJJLL((Context) aLambdaS71S1300000_44.l2, aLambdaS71S1300000_44.s0, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS71S1300000_44 aLambdaS71S1300000_44, Object obj) {
        Object objCreateFailure;
        int i;
        List list = (List) obj;
        FeedbackDelegate feedbackDelegate = (FeedbackDelegate) aLambdaS71S1300000_44.l3;
        C2324911Fsk c2324911Fsk = (C2324911Fsk) aLambdaS71S1300000_44.l1;
        String str = c2324911Fsk.LJFF;
        String str2 = c2324911Fsk.LJIIL;
        String str3 = c2324911Fsk.LIZ;
        try {
            objCreateFailure = DataUtil.LIZIZ().toJson(list);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.aia.del.FeedbackDelegate$clickPositive$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str4 = (String) objCreateFailure;
        C2324911Fsk c2324911Fsk2 = (C2324911Fsk) aLambdaS71S1300000_44.l1;
        String str5 = c2324911Fsk2.LJIIJJI;
        String str6 = c2324911Fsk2.LJIIIIZZ;
        if (((FeedbackDelegate) aLambdaS71S1300000_44.l3).e == 1) {
            i = 1;
        } else {
            i = 3;
        }
        feedbackDelegate.LIZ(new SubmitFeedBackRequestData(str, 1, str2, str3, str4, null, null, str5, str6, i, aLambdaS71S1300000_44.s0, (ExtRequestInfo) aLambdaS71S1300000_44.l2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS71S1300000_44(Aweme aweme, FeedDislikeBasePresenter feedDislikeBasePresenter, Context context, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = aweme;
        this.l3 = feedDislikeBasePresenter;
        this.l2 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS71S1300000_44(FeedbackDelegate feedbackDelegate, C2324911Fsk c2324911Fsk, String str, ExtRequestInfo extRequestInfo, int i) {
        super(1);
        this.$t = i;
        this.l3 = feedbackDelegate;
        this.l1 = c2324911Fsk;
        this.s0 = str;
        this.l2 = extRequestInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS71S1300000_44(AnchorChangeModelController anchorChangeModelController, AnchorChangeModelController anchorChangeModelController2, Aweme aweme, String str, Function1<? super C192P, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l3 = anchorChangeModelController;
        this.l1 = anchorChangeModelController2;
        this.s0 = aweme;
        this.l2 = str;
    }
}
