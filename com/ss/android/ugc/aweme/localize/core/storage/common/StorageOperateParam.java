package com.ss.android.ugc.aweme.localize.core.storage.common;

import X.C377860Ekv;
import com.ss.android.ugc.aweme.localize.storage.model.LocalizeDataNetScene;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;

/* loaded from: classes54.dex */
public final class StorageOperateParam {
    public static final Lazy<Set<String>> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(273));
    public final C377860Ekv LIZ;
    public final String LIZIZ;
    public LocalizeDataNetScene LIZJ = LocalizeDataNetScene.None;

    public StorageOperateParam(C377860Ekv c377860Ekv, String str) {
        this.LIZ = c377860Ekv;
        this.LIZIZ = str;
    }
}
