package com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi;

import android.app.Activity;
import com.ss.android.ugc.aweme.shortvideo.newcover.NleCoverEditExportModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi.NaviScene$onCoverReDiagnoseClick$1$onSuccess$1$1", f = "NaviScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class NaviScene$onCoverReDiagnoseClick$1$onSuccess$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $context;
    public final /* synthetic */ String $coverPath;
    public final /* synthetic */ NleCoverEditExportModel $nleCoverEditExportModel;
    public int label;
    public final /* synthetic */ NaviScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NaviScene$onCoverReDiagnoseClick$1$onSuccess$1$1(NaviScene naviScene, NleCoverEditExportModel nleCoverEditExportModel, Activity activity, String str, Continuation<? super NaviScene$onCoverReDiagnoseClick$1$onSuccess$1$1> continuation) {
        super(2, continuation);
        this.this$0 = naviScene;
        this.$nleCoverEditExportModel = nleCoverEditExportModel;
        this.$context = activity;
        this.$coverPath = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NaviScene$onCoverReDiagnoseClick$1$onSuccess$1$1(this.this$0, this.$nleCoverEditExportModel, this.$context, this.$coverPath, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0111  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi.NaviScene$onCoverReDiagnoseClick$1$onSuccess$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
