package com.bytedance.iac.iacGen.impl;

import X.C815710VsU;
import com.bytedance.iac.iacGen.api.MainStructureApi;

/* loaded from: classes13.dex */
public final class MainStructureImpl implements MainStructureApi {
    public static volatile MainStructureImpl LIZJ;
    public final String LIZ = "https://www.douyin.com/falcon/douyin_falcon/privacy_agreement/";
    public final C815710VsU LIZIZ;

    public static MainStructureImpl LIZJ() {
        if (LIZJ == null) {
            synchronized (MainStructureImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new MainStructureImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.iac.iacGen.api.MainStructureApi
    public final String LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.iac.iacGen.api.MainStructureApi
    public final C815710VsU LIZIZ() {
        return this.LIZIZ;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0VsU] */
    public MainStructureImpl() {
        new Object() { // from class: X.0VsT
        };
        this.LIZIZ = new Object() { // from class: X.0VsU
        };
    }
}
