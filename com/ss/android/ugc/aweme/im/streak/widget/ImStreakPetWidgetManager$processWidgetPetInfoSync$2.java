package com.ss.android.ugc.aweme.im.streak.widget;

import X.C552430Leo;
import X.C552500Lev;
import X.C552510Lew;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager$processWidgetPetInfoSync$2", f = "ImStreakPetWidgetManager.kt", i = {0, 0, 1}, l = {509, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID, 524}, m = "invokeSuspend", n = {"iconDeferred", "petDeferred", "petDeferred"}, s = {"L$0", "L$1", "L$0"})
/* loaded from: classes6.dex */
public final class ImStreakPetWidgetManager$processWidgetPetInfoSync$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C552510Lew $bitmapModel;
    public final /* synthetic */ C552430Leo $currentPetInfo;
    public final /* synthetic */ C552500Lev $info;
    public final /* synthetic */ boolean $showOnline;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImStreakPetWidgetManager$processWidgetPetInfoSync$2(C552510Lew c552510Lew, C552500Lev c552500Lev, boolean z, C552430Leo c552430Leo, Continuation<? super ImStreakPetWidgetManager$processWidgetPetInfoSync$2> continuation) {
        super(2, continuation);
        this.$bitmapModel = c552510Lew;
        this.$info = c552500Lev;
        this.$showOnline = z;
        this.$currentPetInfo = c552430Leo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ImStreakPetWidgetManager$processWidgetPetInfoSync$2 imStreakPetWidgetManager$processWidgetPetInfoSync$2 = new ImStreakPetWidgetManager$processWidgetPetInfoSync$2(this.$bitmapModel, this.$info, this.$showOnline, this.$currentPetInfo, continuation);
        imStreakPetWidgetManager$processWidgetPetInfoSync$2.L$0 = obj;
        return imStreakPetWidgetManager$processWidgetPetInfoSync$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010b A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager$processWidgetPetInfoSync$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
