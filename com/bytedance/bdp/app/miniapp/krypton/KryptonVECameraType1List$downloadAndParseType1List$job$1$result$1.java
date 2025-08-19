package com.bytedance.bdp.app.miniapp.krypton;

import X.C464190I2c;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.network.BdpAppNetService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.util.GsonUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.bdp.app.miniapp.krypton.KryptonVECameraType1List$downloadAndParseType1List$job$1$result$1", f = "KryptonVECameraType1List.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class KryptonVECameraType1List$downloadAndParseType1List$job$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ BdpAppContext $appContext;
    public int label;
    public final /* synthetic */ C464190I2c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KryptonVECameraType1List$downloadAndParseType1List$job$1$result$1(C464190I2c c464190I2c, BdpAppContext bdpAppContext, Continuation<? super KryptonVECameraType1List$downloadAndParseType1List$job$1$result$1> continuation) {
        super(2, continuation);
        this.this$0 = c464190I2c;
        this.$appContext = bdpAppContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new KryptonVECameraType1List$downloadAndParseType1List$job$1$result$1(this.this$0, this.$appContext, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C464190I2c c464190I2c = this.this$0;
            BdpAppContext bdpAppContext = this.$appContext;
            c464190I2c.getClass();
            boolean z = false;
            try {
                BdpResponse bdpResponse = ((BdpAppNetService) BdpManager.getInst().getService(BdpAppNetService.class)).get(bdpAppContext.getApplicationContext(), "https://lf3-developer.bytemastatic.com/obj/developer/misc/vecamera2_block_list.txt", null, BdpRequest.FromSource.shortcut, bdpAppContext.getAppInfo().getSchemeInfo());
                if (bdpResponse.isSuccessful()) {
                    String stringBody = bdpResponse.getStringBody();
                    Intrinsics.checkNotNullExpressionValue(stringBody, "response.stringBody");
                    List listLines = StringsKt__StringsKt.lines(stringBody);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : listLines) {
                        if (!StringsKt__StringsKt.isBlank((String) obj2)) {
                            arrayList.add(obj2);
                        }
                    }
                    if (arrayList.size() >= 15000) {
                        BdpLogger.i("VECameraType1List", "Download completed, caching the Type1 list to keva krypton-ve-type1");
                        Keva.getRepo("krypton-ve-type1").storeString("krypton-ve-type1", GsonUtil.INSTANCE.getGson().toJson(arrayList));
                        c464190I2c.LIZ = arrayList;
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Download completed, but the list size is too small ");
                        sb.append(arrayList.size());
                        BdpLogger.i("VECameraType1List", StringBuilderCache.release(sb));
                    }
                } else {
                    BdpLogger.i("VECameraType1List", "Download failed. Network request was not successful.");
                }
                if (c464190I2c.LIZ != null) {
                    z = true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.kr.kry3", "dowas", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.i("VECameraType1List", "Any exception occurred during the download. + %e");
            }
            return Boxing.boxBoolean(z);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
