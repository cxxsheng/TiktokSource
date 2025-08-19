package com.ss.android.ugc.aweme.memories.component.thumbnail;

import X.InterfaceC1374940lm5;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class MemoriesThumbnailComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<Integer, Aweme> {
    public MemoriesThumbnailComponent$sceneActions$1$2(Object obj) {
        super(1, obj, InterfaceC1374940lm5.class, "getAwemeByPosition", "getAwemeByPosition(I)Lcom/ss/android/ugc/aweme/feed/model/Aweme;", 0);
    }

    public final Aweme invoke(int i) {
        return ((InterfaceC1374940lm5) this.receiver).sG0(i);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Aweme invoke(Integer num) {
        return invoke(num.intValue());
    }
}
