package com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.longlink;

import X.C0KE4;
import X.C0KE5;
import X.C0KEG;
import X.C0KEH;
import X.C0KEI;
import X.C0KEK;
import X.C1498740ozl;
import X.C1637570sbg;
import X.C508101rg;
import X.C524120KaF;
import X.C945080aal;
import X.InterfaceC1602890rhk;
import Y.ACallableS391S0100000_3;
import Y.AConsumerS99S0100000_12;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.infrastructure.LiveJsbAbilityContextXBridge3Impl;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class LiveRegisterLongLinkMessageTypeMethod extends C0KEG {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(8));

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        Pair pair;
        C0KEH params = (C0KEH) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1498740ozl.LIZ(bridgeContext);
        Object value = this.d.getValue();
        final LiveJsbAbilityContextXBridge3Impl context = C508101rg.LIZ(bridgeContext);
        C0KEI c0kei = new C0KEI(params.getTypes());
        ALambdaS896S0100000_12 aLambdaS896S0100000_12 = new ALambdaS896S0100000_12(callback, (CompletionBlock<Object>) 44);
        value.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        final C0KE5 c0ke5LIZ = C0KE4.LIZ(context.LIZ.getContainerID());
        List<String> types = c0kei.LIZ;
        Intrinsics.checkNotNullParameter(types, "types");
        C524120KaF c524120KaF = C524120KaF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveHybridLiteMessageManager(");
        sb.append(c0ke5LIZ.LIZ);
        sb.append(")#registerLongLinkMessageTypes >>> types: ");
        sb.append(types);
        C524120KaF.LIZ(c524120KaF, StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        for (String str : types) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Webcast");
            sb2.append(str);
            Integer messageIntType = MessageType.getMessageIntType(StringBuilderCache.release(sb2));
            if (messageIntType != null && (pair = TuplesKt.to(str, Integer.valueOf(messageIntType.intValue()))) != null) {
                arrayList.add(pair);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair2 = (Pair) it.next();
            final String str2 = (String) pair2.getFirst();
            int iIntValue = ((Number) pair2.getSecond()).intValue();
            C524120KaF c524120KaF2 = C524120KaF.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("LiveHybridLiteMessageManager(");
            sb3.append(c0ke5LIZ.LIZ);
            sb3.append(")#registerLongLinkMessageTypes >>> addMessageListener ");
            sb3.append(iIntValue);
            C524120KaF.LIZ(c524120KaF2, StringBuilderCache.release(sb3));
            InterfaceC1602890rhk interfaceC1602890rhk = c0ke5LIZ.LIZIZ;
            if (interfaceC1602890rhk != null) {
                interfaceC1602890rhk.addMessageListener(iIntValue, new OnMessageListener() { // from class: com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.longlink.LiveHybridLiteMessageManager$registerLongLinkMessageTypes$2$1
                    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                    public final void onMessage(IMessage iMessage) {
                        C524120KaF c524120KaF3 = C524120KaF.LIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("LiveHybridLiteMessageManager(");
                        sb4.append(c0ke5LIZ.LIZ);
                        sb4.append(")#registerLongLinkMessageTypes >>> OnMessageListener ");
                        sb4.append(iMessage);
                        C524120KaF.LIZ(c524120KaF3, StringBuilderCache.release(sb4));
                        if (iMessage == null) {
                            return;
                        }
                        Single singleFromCallable = Single.fromCallable(new ACallableS391S0100000_3(iMessage, 1));
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        Disposable disposableSubscribe = singleFromCallable.compose(new C945080aal()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS135S1100000_9(str2, context, 0), 6), new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(c0ke5LIZ, 43), 6));
                        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                        c0ke5LIZ.LIZJ.add(disposableSubscribe);
                    }
                });
            }
        }
        aLambdaS896S0100000_12.invoke(C0KEK.LIZIZ);
    }
}
