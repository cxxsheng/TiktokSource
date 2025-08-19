package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.ai;

import X.InterfaceC2325771Fu8;
import android.os.Handler;
import androidx.room.RoomDatabase;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes30.dex */
public abstract class LLMShoppingAIDatabase extends RoomDatabase {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LLMShoppingAIDatabase$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.ai.LLMShoppingAIDatabase$handler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LLMShoppingAIDatabase$handler$2_invoke");
            return transmitHandler;
        }
    });

    public abstract InterfaceC2325771Fu8 LIZJ();
}
