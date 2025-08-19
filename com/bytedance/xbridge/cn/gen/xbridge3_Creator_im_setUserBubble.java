package com.bytedance.xbridge.cn.gen;

import X.C0K6N;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import kotlin.jvm.JvmStatic;

/* loaded from: classes5.dex */
public final class xbridge3_Creator_im_setUserBubble {
    public static final xbridge3_Creator_im_setUserBubble INSTANCE = new xbridge3_Creator_im_setUserBubble();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new C0K6N() { // from class: X.0K91
            /* JADX WARN: Code restructure failed: missing block: B:25:0x00a4, code lost:
            
                if (r3.equals("setOff") != false) goto L26;
             */
            /* JADX WARN: Code restructure failed: missing block: B:26:0x00a6, code lost:
            
                r0 = com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper.LIZ;
                com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper.LJIILL(r2.getAction(), r2.getBubbleID(), r2.getConversationShortID(), r2.getConversationID(), r2.getConversationType().intValue(), new kotlin.jvm.internal.ALambdaS896S0100000_12(r18, (com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock<java.lang.Object>) 412));
             */
            /* JADX WARN: Code restructure failed: missing block: B:27:0x00ca, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:9:0x0034, code lost:
            
                if (r3.equals("setOn") != false) goto L26;
             */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r16, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel r17, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r18) {
                /*
                    r15 = this;
                    r2 = r17
                    X.0K90 r2 = (X.C0K90) r2
                    java.lang.String r0 = "bridgeContext"
                    r1 = r16
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                    java.lang.String r0 = "callback"
                    r8 = r18
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    java.lang.String r3 = r2.getAction()
                    int r1 = r3.hashCode()
                    r0 = -905804371(0xffffffffca0285ad, float:-2138475.2)
                    if (r1 == r0) goto L9e
                    r0 = -228839126(0xfffffffff25c312a, float:-4.3613528E30)
                    if (r1 == r0) goto L52
                    r0 = 109327841(0x68435e1, float:4.973205E-35)
                    if (r1 != r0) goto L36
                    java.lang.String r0 = "setOn"
                    boolean r0 = r3.equals(r0)
                    if (r0 != 0) goto La6
                L36:
                    r9 = 1
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "wrong params.action = "
                    r1.append(r0)
                    java.lang.String r0 = r2.getAction()
                    r1.append(r0)
                    java.lang.String r10 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r11 = 0
                    r12 = 4
                    r13 = r11
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r8, r9, r10, r11, r12, r13)
                    return
                L52:
                    java.lang.String r0 = "setRenewed"
                    boolean r0 = r3.equals(r0)
                    if (r0 == 0) goto L36
                    android.util.LruCache<java.lang.Long, X.0vU1> r0 = com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper.LIZ
                    java.lang.String r1 = r2.getBubbleID()
                    java.lang.String r0 = r2.getExpireTime()
                    r6 = 0
                    if (r0 == 0) goto L9c
                    java.lang.Long r7 = kotlin.text.StringsKt.toLongOrNull(r0)
                L6b:
                    java.lang.String r0 = "bubbleId"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
                    X.0vPb r0 = r0.getAccount()
                    com.ss.android.ugc.aweme.profile.model.User r5 = r0.getCurUser()
                    long r3 = r5.getImBubbleId()
                    long r1 = java.lang.Long.parseLong(r1)
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 != 0) goto L8f
                    if (r7 == 0) goto L8f
                    long r0 = r7.longValue()
                    r5.setImBubbleExp(r0)
                L8f:
                    java.lang.Class<X.0K6H> r0 = X.C0K6H.class
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel r1 = com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt.createXModel(r0)
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel r1 = (com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel) r1
                    r0 = 2
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock.DefaultImpls.onSuccess$default(r8, r1, r6, r0, r6)
                    return
                L9c:
                    r7 = r6
                    goto L6b
                L9e:
                    java.lang.String r0 = "setOff"
                    boolean r0 = r3.equals(r0)
                    if (r0 == 0) goto L36
                La6:
                    android.util.LruCache<java.lang.Long, X.0vU1> r0 = com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper.LIZ
                    java.lang.String r9 = r2.getAction()
                    java.lang.String r10 = r2.getBubbleID()
                    java.lang.String r11 = r2.getConversationShortID()
                    java.lang.String r12 = r2.getConversationID()
                    java.lang.Number r0 = r2.getConversationType()
                    int r13 = r0.intValue()
                    kotlin.jvm.internal.ALambdaS896S0100000_12 r14 = new kotlin.jvm.internal.ALambdaS896S0100000_12
                    r0 = 412(0x19c, float:5.77E-43)
                    r14.<init>(r8, r0)
                    com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper.LJIILL(r9, r10, r11, r12, r13, r14)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0K91.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
            }
        };
    }
}
