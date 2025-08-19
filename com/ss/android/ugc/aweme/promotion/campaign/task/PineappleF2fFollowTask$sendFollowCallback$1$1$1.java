package com.ss.android.ugc.aweme.promotion.campaign.task;

import X.C1105780elx;
import X.C1105900em9;
import X.C1105910emA;
import X.C1149230fu2;
import X.C19512111Fk;
import X.C531701vU;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.promotion.campaign.task.PineappleF2fFollowTask$sendFollowCallback$1$1$1", f = "PineappleF2fFollowTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class PineappleF2fFollowTask$sendFollowCallback$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1105900em9 $it;
    public int label;
    public final /* synthetic */ C1105780elx this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PineappleF2fFollowTask$sendFollowCallback$1$1$1(C1105780elx c1105780elx, C1105900em9 c1105900em9, Continuation<? super PineappleF2fFollowTask$sendFollowCallback$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = c1105780elx;
        this.$it = c1105900em9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PineappleF2fFollowTask$sendFollowCallback$1$1$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        String str;
        String strLIZIZ;
        String strLIZJ;
        String strLIZ;
        String strLIZJ2;
        String str2;
        String strLIZJ3;
        List<String> urlList;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1105780elx c1105780elx = this.this$0;
            C1105900em9 c1105900em9 = this.$it;
            c1105780elx.getClass();
            Intrinsics.checkNotNullParameter(c1105900em9, "<this>");
            if (c1105900em9.LIZLLL() != null && c1105900em9.LIZIZ() != null) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                C531701vU.LIZ("pineapple_f2f_follow", "followCallbackRewards success, but popupBase invalid");
            } else {
                C531701vU.LIZ("pineapple_f2f_follow", "followCallbackRewards success, showInnerPush");
                UrlModel urlModelLIZ = c1105900em9.LIZ();
                String str3 = "";
                if (urlModelLIZ == null || (urlList = urlModelLIZ.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null) {
                    str = "";
                }
                C1105910emA c1105910emALIZLLL = c1105900em9.LIZLLL();
                if (c1105910emALIZLLL == null || (strLIZIZ = c1105910emALIZLLL.LIZIZ()) == null) {
                    strLIZIZ = "";
                }
                C1105910emA c1105910emALIZLLL2 = c1105900em9.LIZLLL();
                if (c1105910emALIZLLL2 == null || (strLIZJ = c1105910emALIZLLL2.LIZJ()) == null) {
                    strLIZJ = "";
                }
                C1105910emA c1105910emALIZLLL3 = c1105900em9.LIZLLL();
                if (c1105910emALIZLLL3 == null || (strLIZ = c1105910emALIZLLL3.LIZ()) == null) {
                    strLIZ = "";
                }
                C1105910emA c1105910emALIZJ = c1105900em9.LIZJ();
                if (c1105910emALIZJ == null || (strLIZJ2 = c1105910emALIZJ.LIZJ()) == null) {
                    strLIZJ2 = "";
                }
                C1105910emA c1105910emALIZIZ = c1105900em9.LIZIZ();
                if (c1105910emALIZIZ != null && (strLIZJ3 = c1105910emALIZIZ.LIZJ()) != null) {
                    str3 = strLIZJ3;
                }
                C1149230fu2 c1149230fu2 = new C1149230fu2(str, strLIZIZ, strLIZJ, strLIZ, strLIZJ2, str3);
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("chat_type", "sf_follow_others");
                pairArr[1] = TuplesKt.to("activity_type", c1105780elx.a.LIZ);
                Activity topActivity = ActivityStack.getTopActivity();
                if (!(topActivity instanceof FragmentActivity)) {
                    topActivity = null;
                }
                if (C19512111Fk.LIZIZ.isUserProfileActivity(topActivity)) {
                    str2 = "others_homepage";
                } else {
                    str2 = "others";
                }
                pairArr[2] = TuplesKt.to("enter_from", str2);
                RelationService.INSTANCE.showRelationInnerPush(c1149230fu2, MapsKt__MapsKt.mutableMapOf(pairArr), new ALambdaS909S0100000_25(c1105900em9, 174));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
