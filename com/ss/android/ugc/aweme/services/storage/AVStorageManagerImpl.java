package com.ss.android.ugc.aweme.services.storage;

import X.InterfaceC1894330zHo;
import X.InterfaceC1900670zS2;
import X.InterfaceC755500TdZ;
import X.InterfaceC755940TeH;
import X.InterfaceC757800ThH;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

/* loaded from: classes11.dex */
public final class AVStorageManagerImpl implements InterfaceC757800ThH {
    public final Lazy monitor$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(343));
    public final Lazy whiteListService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(345));
    public final Lazy fileProvider$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(342));
    public final Lazy persistedWhiteListManager$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(344));

    @Override // X.InterfaceC757800ThH
    public InterfaceC1900670zS2 getFileProvider() {
        return (InterfaceC1900670zS2) this.fileProvider$delegate.getValue();
    }

    @Override // X.InterfaceC757800ThH
    public InterfaceC1894330zHo getMonitor() {
        return (InterfaceC1894330zHo) this.monitor$delegate.getValue();
    }

    @Override // X.InterfaceC757800ThH
    public InterfaceC755940TeH getPersistedWhiteListManager() {
        return (InterfaceC755940TeH) this.persistedWhiteListManager$delegate.getValue();
    }

    @Override // X.InterfaceC757800ThH
    public InterfaceC755500TdZ getWhiteListService() {
        return (InterfaceC755500TdZ) this.whiteListService$delegate.getValue();
    }
}
