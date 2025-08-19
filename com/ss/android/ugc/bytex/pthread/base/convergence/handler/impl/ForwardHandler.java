package com.ss.android.ugc.bytex.pthread.base.convergence.handler.impl;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.IHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.IHandlerExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.IHandlerHolder;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.IMessageHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes21.dex */
public final class ForwardHandler extends Handler implements IHandlerHolder {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public final IHandlerExecutor executor;
    public final Lazy iHandler$delegate;
    public final IMessageHandler messageHandler;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ForwardHandler.class), "iHandler", "getIHandler()Lcom/ss/android/ugc/bytex/pthread/base/convergence/handler/IHandler;");
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public ForwardHandler(Looper looper, IHandlerExecutor iHandlerExecutor, IMessageHandler iMessageHandler) {
        super(looper);
        this.executor = iHandlerExecutor;
        this.messageHandler = iMessageHandler;
        this.iHandler$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 235));
    }

    private final IHandler getIHandler() {
        Lazy lazy = this.iHandler$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (IHandler) lazy.getValue();
    }

    @Override // android.os.Handler
    public void dispatchMessage(Message message) {
        if (UnifiedHandlerThread.INSTANCE.isCurrentThread()) {
            IHandlerExecutor iHandlerExecutor = this.executor;
            Message messageObtain = Message.obtain(message);
            Intrinsics.checkExpressionValueIsNotNull(messageObtain, "Message.obtain(msg)");
            iHandlerExecutor.dispatchMessage(messageObtain);
            return;
        }
        IMessageHandler iMessageHandler = this.messageHandler;
        if (iMessageHandler != null) {
            iMessageHandler.dispatchMessage(message);
        } else {
            super.dispatchMessage(message);
        }
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.handler.IHandlerHolder
    public IHandler getHandler() {
        return getIHandler();
    }
}
