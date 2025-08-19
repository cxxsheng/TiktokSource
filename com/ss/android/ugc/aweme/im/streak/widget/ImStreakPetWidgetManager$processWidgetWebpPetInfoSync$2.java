package com.ss.android.ugc.aweme.im.streak.widget;

import X.C552410Lem;
import X.C552430Leo;
import X.C552500Lev;
import X.C552510Lew;
import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager$processWidgetWebpPetInfoSync$2", f = "ImStreakPetWidgetManager.kt", i = {0, 0, 0, 0, 1, 1, 1, 2, 2, 3, 3}, l = {582, 586, 603, 614, 615, 617}, m = "invokeSuspend", n = {"iconDeferred", "petWebpDeferred", "petWithoutBgDeferred", "petDeferred", "petWebpDeferred", "petWithoutBgDeferred", "petDeferred", "petWithoutBgDeferred", "petDeferred", "petWithoutBgDeferred", "petDeferred"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes6.dex */
public final class ImStreakPetWidgetManager$processWidgetWebpPetInfoSync$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C552510Lew $bitmapModel;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ C552410Lem $currentDynamicConfig;
    public final /* synthetic */ C552430Leo $currentPetInfo;
    public final /* synthetic */ C552500Lev $info;
    public final /* synthetic */ String $processFrom;
    public final /* synthetic */ boolean $showOnline;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImStreakPetWidgetManager$processWidgetWebpPetInfoSync$2(C552430Leo c552430Leo, C552500Lev c552500Lev, C552510Lew c552510Lew, boolean z, Context context, C552410Lem c552410Lem, String str, Continuation<? super ImStreakPetWidgetManager$processWidgetWebpPetInfoSync$2> continuation) {
        super(2, continuation);
        this.$currentPetInfo = c552430Leo;
        this.$info = c552500Lev;
        this.$bitmapModel = c552510Lew;
        this.$showOnline = z;
        this.$context = context;
        this.$currentDynamicConfig = c552410Lem;
        this.$processFrom = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ImStreakPetWidgetManager$processWidgetWebpPetInfoSync$2 imStreakPetWidgetManager$processWidgetWebpPetInfoSync$2 = new ImStreakPetWidgetManager$processWidgetWebpPetInfoSync$2(this.$currentPetInfo, this.$info, this.$bitmapModel, this.$showOnline, this.$context, this.$currentDynamicConfig, this.$processFrom, continuation);
        imStreakPetWidgetManager$processWidgetWebpPetInfoSync$2.L$0 = obj;
        return imStreakPetWidgetManager$processWidgetWebpPetInfoSync$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0127 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0233 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0243  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r29) {
        /*
            Method dump skipped, instructions count: 890
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager$processWidgetWebpPetInfoSync$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
