package com.bytedance.xbridge.cn.gen;

import X.C0K5K;
import X.C0K5S;
import Y.AConsumerS99S0100000_12;
import Y.AFunctionS445S0100000_12;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class xbridge3_Creator_getDecryptedImage {
    public static final xbridge3_Creator_getDecryptedImage INSTANCE = new xbridge3_Creator_getDecryptedImage();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new C0K5K() { // from class: X.0K5A
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                C0K5O params = (C0K5O) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                IMLog2.LJIIJ(IMModuleTag.CHAT_MANGGUO_CARD, "GetDecryptedImageMethod", null);
                try {
                    Intrinsics.checkNotNullExpressionValue(Observable.fromIterable(params.getData()).concatMap(new AFunctionS445S0100000_12((Function1) new ALambdaS896S0100000_12(this, 386), 15)).toList().subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(callback, (CompletionBlock<Object>) 387), 42), new AConsumerS99S0100000_12((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.platform.bullet.xbridge.idlbridges.GetDecryptedImageMethod$handle$disposable$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                            Throwable th2 = th;
                            IMModuleTag iMModuleTag = IMModuleTag.CHAT_MANGGUO_CARD;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("requestImage, error = ");
                            sb.append(th2);
                            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                            CompletionBlock<C0K5S> completionBlock = callback;
                            String message = th2.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, message, null, 4, null);
                            return Unit.INSTANCE;
                        }
                    }, 42)), "subscribe(...)");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.pla.bul.xb.idl.get69", "h", "java/lang/Exception", ProfileManager.VERSION);
                    IMModuleTag iMModuleTag = IMModuleTag.CHAT_MANGGUO_CARD;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("GetDecryptedImageMethod, error = ");
                    sb.append(e);
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                }
            }
        };
    }
}
