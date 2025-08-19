package com.ss.android.ugc.aweme.im.sdk.decrypt;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class VideoDecryption$decryptVideo$decryptVideo$2 extends Lambda implements Function1<String, Unit> {
    public final /* synthetic */ Function1<Pair<Boolean, String>, Unit> $onComplete;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VideoDecryption$decryptVideo$decryptVideo$2(Function1<? super Pair<Boolean, String>, Unit> function1) {
        super(1);
        this.$onComplete = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        String it = str;
        Intrinsics.checkNotNullParameter(it, "it");
        IMModuleTag iMModuleTag = IMModuleTag.SAVE_VIDEO;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("decryptVideo error ");
        sb.append(it);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Function1<Pair<Boolean, String>, Unit> function1 = this.$onComplete;
        Boolean bool = Boolean.FALSE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("error msg ");
        sb2.append(it);
        function1.invoke(new Pair<>(bool, StringBuilderCache.release(sb2)));
        return Unit.INSTANCE;
    }
}
