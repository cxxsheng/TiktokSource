package com.ss.android.ugc.aweme.poi.content.service;

import X.C0KNM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.utils.PoiConstantsKt;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONArray;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.content.service.LocalLifeServiceImpl$getImageListFromKeva$2$1$1", f = "LocalLifeServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class LocalLifeServiceImpl$getImageListFromKeva$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<C0KNM> $imageEditResult;
    public final /* synthetic */ boolean $needClear;
    public final /* synthetic */ Keva $poiRepo;
    public final /* synthetic */ String $toCommentId;
    public int label;
    public final /* synthetic */ LocalLifeServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalLifeServiceImpl$getImageListFromKeva$2$1$1(LocalLifeServiceImpl localLifeServiceImpl, Keva keva, String str, List<C0KNM> list, boolean z, Continuation<? super LocalLifeServiceImpl$getImageListFromKeva$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = localLifeServiceImpl;
        this.$poiRepo = keva;
        this.$toCommentId = str;
        this.$imageEditResult = list;
        this.$needClear = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalLifeServiceImpl$getImageListFromKeva$2$1$1(this.this$0, this.$poiRepo, this.$toCommentId, this.$imageEditResult, this.$needClear, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            LocalLifeServiceImpl localLifeServiceImpl = this.this$0;
            Keva keva = this.$poiRepo;
            Intrinsics.checkNotNull(keva);
            String str = this.$toCommentId;
            List<C0KNM> list = this.$imageEditResult;
            boolean z = this.$needClear;
            localLifeServiceImpl.getClass();
            if (list != null && !list.isEmpty() && str != null && str.length() != 0) {
                String strGenImgInfoKevaKey = PoiConstantsKt.genImgInfoKevaKey(str);
                try {
                    if (!z) {
                        objCreateFailure = new JSONArray(keva.getString(strGenImgInfoKevaKey, "[]"));
                    } else {
                        objCreateFailure = new JSONArray();
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.con4.se.loc5", "apimgi", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                JSONArray jSONArray = (JSONArray) objCreateFailure;
                if (jSONArray == null) {
                    jSONArray = new JSONArray();
                }
                try {
                    for (C0KNM c0knm : list) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("id", c0knm.LIZ);
                        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, c0knm.LIZ);
                        jSONObject.put("original_path", c0knm.LIZIZ);
                        jSONObject.put("base64", c0knm.LJI);
                        jSONObject.put("is_from_shoot", c0knm.LJIIIIZZ);
                        jSONArray.put(jSONObject);
                    }
                    keva.storeString(strGenImgInfoKevaKey, jSONArray.toString());
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.con4.se.loc5", "apimgi", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
