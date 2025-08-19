package com.ss.android.ugc.aweme.aicreation.lora;

import X.C1898770zOy;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final /* synthetic */ class AICreationLoraPreDownloader$loadImage$2 extends FunctionReferenceImpl implements Function2<String, File, File> {
    public AICreationLoraPreDownloader$loadImage$2(Object obj) {
        super(2, obj, AICreationLoraPreDownloader.class, "generateImageFile", "generateImageFile(Ljava/lang/String;Ljava/io/File;)Ljava/io/File;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final File invoke(String p0, File p1) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.receiver.getClass();
        String strLJIILJJIL = AICreationLoraPreDownloader.LJIILJJIL(p0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLJIILJJIL);
        sb.append(".png");
        return C1898770zOy.LIZJ(p1, StringBuilderCache.release(sb));
    }
}
