package com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo;

import X.C1898770zOy;
import X.C2317371Fga;
import X.C409480Fup;
import X.C534300Kqf;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.jni.NPCustomSlotInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.BasePhotoStringValueInfoHandler$format$textStickerMap$1", f = "ITemplateCustomInfoHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class BasePhotoStringValueInfoHandler$format$textStickerMap$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends C409480Fup>>, Object> {
    public final /* synthetic */ NPCustomSlotInfo $customSlotInfo;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePhotoStringValueInfoHandler$format$textStickerMap$1(NPCustomSlotInfo nPCustomSlotInfo, Continuation<? super BasePhotoStringValueInfoHandler$format$textStickerMap$1> continuation) {
        super(2, continuation);
        this.$customSlotInfo = nPCustomSlotInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BasePhotoStringValueInfoHandler$format$textStickerMap$1(this.$customSlotInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends C409480Fup>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<C409480Fup>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<C409480Fup>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String effectPath = this.$customSlotInfo.getEffectPath();
            Intrinsics.checkNotNullExpressionValue(effectPath, "getEffectPath(...)");
            InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(FilesKt__UtilsKt.resolve(C1898770zOy.LIZ(effectPath, true), "extra.json")), Charsets.UTF_8);
            try {
                Gson gson = C2317371Fga.LIZIZ;
                List list = (List) gson.fromJson(((JsonObject) gson.fromJson((Reader) inputStreamReader, JsonObject.class)).get("text_stickerMap"), C534300Kqf.LIZ.getType());
                CloseableKt.closeFinally(inputStreamReader, null);
                return list;
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.applytemplate.bu.custominfo.BasePhotoStringValueInfoHandler$format$textStickerMap$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        th = th2;
                        CloseableKt.closeFinally(inputStreamReader, th);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = null;
                }
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
