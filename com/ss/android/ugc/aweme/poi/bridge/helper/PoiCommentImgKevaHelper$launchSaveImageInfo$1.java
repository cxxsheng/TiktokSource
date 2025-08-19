package com.ss.android.ugc.aweme.poi.bridge.helper;

import X.C15MR;
import X.C520490KMq;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.poi.utils.PoiConstantsKt;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Iterator;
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
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONArray;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.bridge.helper.PoiCommentImgKevaHelper$launchSaveImageInfo$1", f = "PoiCommentImgKevaHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class PoiCommentImgKevaHelper$launchSaveImageInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $creationId;
    public final /* synthetic */ AVPublishInfo $publishInfo;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiCommentImgKevaHelper$launchSaveImageInfo$1(AVPublishInfo aVPublishInfo, String str, Continuation<? super PoiCommentImgKevaHelper$launchSaveImageInfo$1> continuation) {
        super(2, continuation);
        this.$publishInfo = aVPublishInfo;
        this.$creationId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PoiCommentImgKevaHelper$launchSaveImageInfo$1(this.$publishInfo, this.$creationId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Keva repo = Keva.getRepo("poi_repo");
            if (this.$publishInfo.getImageList().isEmpty()) {
                repo.erase(PoiConstantsKt.genImgInfoKevaKey(this.$creationId));
                return Unit.INSTANCE;
            }
            String str = this.$creationId;
            AVPublishInfo aVPublishInfo = this.$publishInfo;
            try {
                JSONArray jSONArray = new JSONArray();
                for (C520490KMq c520490KMq : aVPublishInfo.getImageList()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("is_video", c520490KMq.LIZ);
                    jSONObject.put("vid", c520490KMq.LJIIL);
                    jSONObject.put("video_cover", c520490KMq.LJIILLIIL);
                    jSONObject.put("video_duration", c520490KMq.LJIILIIL);
                    jSONObject.put("video_height", c520490KMq.LJIILL);
                    jSONObject.put("video_width", c520490KMq.LJIILJJIL);
                    jSONObject.put("id", c520490KMq.LIZIZ);
                    jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, c520490KMq.LIZJ);
                    jSONObject.put("original_path", c520490KMq.LIZLLL);
                    jSONObject.put("asset_id", c520490KMq.LJIIZILJ);
                    jSONObject.put("base64", c520490KMq.LJ);
                    jSONObject.put("uri", c520490KMq.LJI);
                    jSONObject.put("raw_uri", c520490KMq.LJII);
                    JSONArray jSONArray2 = new JSONArray();
                    List<String> list = c520490KMq.LJIIIIZZ;
                    if (list != null) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            jSONArray2.put((String) it.next());
                        }
                    }
                    jSONObject.put("custom_stickers_uri", jSONArray2);
                    jSONObject.put("is_from_shoot", c520490KMq.LJIIIZ);
                    if (C15MR.LIZ(c520490KMq.LJIIJ, c520490KMq.LJIIJJI)) {
                        jSONObject.put("latitude", c520490KMq.LJIIJ);
                        jSONObject.put("longitude", c520490KMq.LJIIJJI);
                    }
                    jSONArray.put(jSONObject);
                }
                repo.storeString(PoiConstantsKt.genImgInfoKevaKey(str), jSONArray.toString());
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.h.PoiCommentImgKevaHelper$launchSaveImageInfo$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
