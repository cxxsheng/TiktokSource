package com.ss.android.ugc.aweme.legoImp.task.kmp.basic_ability;

import X.C885703Rk;
import com.bytedance.kmp.kv.IKmpKVStorageService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class KmpKVStorageImpl implements IKmpKVStorageService {
    public static volatile KmpKVStorageImpl LIZ;

    public static KmpKVStorageImpl LJJLIIJ() {
        if (LIZ == null) {
            synchronized (KmpKVStorageImpl.class) {
                if (LIZ == null) {
                    LIZ = new KmpKVStorageImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.kmp.kv.IKmpKVStorageService
    public final C885703Rk LIZ(String repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        return new C885703Rk(repo);
    }
}
