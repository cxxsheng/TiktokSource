package com.ss.android.ugc.aweme.search.ai.commonbiz.typewriter;

import X.C547360LRz;
import com.ss.android.ugc.aweme.search.ai.typewriter.BaseTypeWriter;
import com.ss.android.ugc.aweme.search.ai.typewriter.ITypeWriterService;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS189S1100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes6.dex */
public final class TypeWriterService implements ITypeWriterService {
    public static volatile TypeWriterService LIZIZ;
    public final ConcurrentHashMap<String, BaseTypeWriter<C547360LRz>> LIZ = new ConcurrentHashMap<>();

    public static TypeWriterService LIZ() {
        if (LIZIZ == null) {
            synchronized (TypeWriterService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new TypeWriterService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.ai.typewriter.ITypeWriterService
    public final MutableSharedFlow LLLFF(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return LIZIZ(id).LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.ai.typewriter.ITypeWriterService
    public final void LLL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        BaseTypeWriter<C547360LRz> baseTypeWriter = this.LIZ.get(id);
        if (baseTypeWriter != null) {
            baseTypeWriter.LIZ();
        }
        this.LIZ.remove(id);
    }

    @Override // com.ss.android.ugc.aweme.search.ai.typewriter.ITypeWriterService
    public final Integer getCurrentPosition(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        BaseTypeWriter<C547360LRz> baseTypeWriter = this.LIZ.get(id);
        if (baseTypeWriter != null) {
            return Integer.valueOf(baseTypeWriter.LIZJ());
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ai.typewriter.ITypeWriterService
    public final void pause(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        BaseTypeWriter<C547360LRz> baseTypeWriter = this.LIZ.get(id);
        if (baseTypeWriter != null) {
            baseTypeWriter.LJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ai.typewriter.ITypeWriterService
    public final void resume(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        BaseTypeWriter<C547360LRz> baseTypeWriter = this.LIZ.get(id);
        if (baseTypeWriter != null) {
            baseTypeWriter.LJFF();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ai.typewriter.ITypeWriterService
    public final void stop(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        BaseTypeWriter<C547360LRz> baseTypeWriter = this.LIZ.get(id);
        if (baseTypeWriter != null) {
            baseTypeWriter.LJIIIIZZ();
        }
    }

    public final BaseTypeWriter<C547360LRz> LIZIZ(String id) {
        BaseTypeWriter<C547360LRz> baseTypeWriter = this.LIZ.get(id);
        if (baseTypeWriter == null) {
            Intrinsics.checkNotNullParameter(id, "id");
            DynamicTypeAlgorithm dynamicTypeAlgorithm = new DynamicTypeAlgorithm(id, new ALambdaS189S1100000_13(this, id, 12));
            this.LIZ.put(id, dynamicTypeAlgorithm);
            return dynamicTypeAlgorithm;
        }
        return baseTypeWriter;
    }

    @Override // com.ss.android.ugc.aweme.search.ai.typewriter.ITypeWriterService
    public final void LLLF(int i, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        BaseTypeWriter<C547360LRz> baseTypeWriter = this.LIZ.get(id);
        if (baseTypeWriter != null) {
            baseTypeWriter.LJI(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ai.typewriter.ITypeWriterService
    public final void LLLFZ(int i, String id) {
        C547360LRz c547360LRzLIZIZ;
        Intrinsics.checkNotNullParameter(id, "id");
        BaseTypeWriter<C547360LRz> baseTypeWriter = this.LIZ.get(id);
        if (baseTypeWriter != null && (c547360LRzLIZIZ = baseTypeWriter.LIZIZ()) != null) {
            c547360LRzLIZIZ.LIZJ = 1000 / i;
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ai.typewriter.ITypeWriterService
    public final void LLLFFI(String id, String content, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(content, "content");
        LIZIZ(id).LJII(content, z, z2);
    }
}
