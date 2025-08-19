package com.ss.android.ugc.aweme.poi.bridge.helper;

import X.C15MR;
import X.C520490KMq;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONArray;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.bridge.helper.PoiCommentImgKevaHelper$launchSaveImageInfoOld$1", f = "PoiCommentImgKevaHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class PoiCommentImgKevaHelper$launchSaveImageInfoOld$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $creationId;
    public final /* synthetic */ AVPublishInfo $publishInfo;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiCommentImgKevaHelper$launchSaveImageInfoOld$1(String str, AVPublishInfo aVPublishInfo, Continuation<? super PoiCommentImgKevaHelper$launchSaveImageInfoOld$1> continuation) {
        super(2, continuation);
        this.$creationId = str;
        this.$publishInfo = aVPublishInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PoiCommentImgKevaHelper$launchSaveImageInfoOld$1(this.$creationId, this.$publishInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v41, types: [T, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, org.json.JSONArray] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Keva repo = Keva.getRepo("poi_repo");
            String string = repo.getString("poi_draft_image_info_list", "");
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (string != null && string.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                try {
                    List<Object> list = JsonExtKt.toList(new JSONArray(string));
                    if (TypeIntrinsics.isMutableList(list) && list != null) {
                        String str = this.$creationId;
                        Iterator<Object> it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if ((next instanceof Map) && Intrinsics.areEqual(((Map) next).get("to_comment_id"), str)) {
                                it.remove();
                                break;
                            }
                        }
                        objectRef.element = new JSONArray(FormatExtensionKtKt.toJSONString(list));
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.h.PoiCommentImgKevaHelper$launchSaveImageInfoOld$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    CrashlyticsWrapper.log(th.toString());
                }
            }
            if (objectRef.element == 0) {
                objectRef.element = new JSONArray();
            }
            try {
                JSONObject jSONObject = new JSONObject();
                Object obj2 = this.$creationId;
                AVPublishInfo aVPublishInfo = this.$publishInfo;
                jSONObject.put("to_comment_id", obj2);
                JSONArray jSONArray = new JSONArray();
                for (C520490KMq c520490KMq : aVPublishInfo.getImageList()) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("id", c520490KMq.LIZIZ);
                    jSONObject2.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, c520490KMq.LIZJ);
                    jSONObject2.put("original_path", c520490KMq.LIZLLL);
                    jSONObject2.put("base64", c520490KMq.LJ);
                    jSONObject2.put("uri", c520490KMq.LJI);
                    jSONObject2.put("raw_uri", c520490KMq.LJII);
                    JSONArray jSONArray2 = new JSONArray();
                    List<String> list2 = c520490KMq.LJIIIIZZ;
                    if (list2 != null) {
                        Iterator<T> it2 = list2.iterator();
                        while (it2.hasNext()) {
                            jSONArray2.put((String) it2.next());
                        }
                    }
                    jSONObject2.put("custom_stickers_uri", jSONArray2);
                    jSONObject2.put("is_from_shoot", c520490KMq.LJIIIZ);
                    if (C15MR.LIZ(c520490KMq.LJIIJ, c520490KMq.LJIIJJI)) {
                        jSONObject2.put("latitude", c520490KMq.LJIIJ);
                        jSONObject2.put("longitude", c520490KMq.LJIIJJI);
                    }
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("poi_draft_image_info", jSONArray);
                T t2 = objectRef.element;
                Intrinsics.checkNotNull(t2);
                ((JSONArray) t2).put(jSONObject);
                repo.storeString("poi_draft_image_info_list", String.valueOf(objectRef.element));
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.br.h.PoiCommentImgKevaHelper$launchSaveImageInfoOld$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.log(th2.toString());
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
