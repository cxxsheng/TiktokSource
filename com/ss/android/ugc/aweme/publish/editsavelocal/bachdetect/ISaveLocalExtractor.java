package com.ss.android.ugc.aweme.publish.editsavelocal.bachdetect;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes2.dex */
public interface ISaveLocalExtractor {
    public static final Companion LIZ = Companion.LIZ;

    /* loaded from: classes12.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<List<ISaveLocalExtractor>> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(793));
    }

    Object LIZ(CreationData creationData, Continuation<? super Map<String, ? extends List<String>>> continuation);
}
