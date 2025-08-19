package com.google.protobuf;

import com.google.protobuf.Descriptors;

/* loaded from: classes48.dex */
public interface BlockingRpcChannel {
    Message callBlockingMethod(Descriptors.MethodDescriptor methodDescriptor, RpcController rpcController, Message message, Message message2);
}
