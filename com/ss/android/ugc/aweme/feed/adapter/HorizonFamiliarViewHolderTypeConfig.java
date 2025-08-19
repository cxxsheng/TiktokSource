package com.ss.android.ugc.aweme.feed.adapter;

import X.C1660490tCe;
import X.C21629519e6;
import X.C8239033q;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class HorizonFamiliarViewHolderTypeConfig extends FeedTypeConfig {
    public static final C8239033q LJFF = new Object() { // from class: X.033q
    };

    /* renamed from: com.ss.android.ugc.aweme.feed.adapter.HorizonFamiliarViewHolderTypeConfig$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<TypeParams, Boolean> {
        public AnonymousClass1(Object obj) {
            super(1, obj, C8239033q.class, "isParamForHorizonFamiliarType", "isParamForHorizonFamiliarType(Lcom/ss/android/ugc/aweme/feed/adapter/TypeParams;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(TypeParams p0) {
            boolean zIsStory;
            Intrinsics.checkNotNullParameter(p0, "p0");
            this.receiver.getClass();
            if (p0.LIZ.getAwemeType() == 68 && !C21629519e6.LJJLIIIIJ(p0.LIZ) && !Intrinsics.areEqual(p0.getEventType(), "compilation_recommend") && !C21629519e6.LJJLIIIJLJLI(p0.LIZ) && !C1660490tCe.LJIIJJI(p0.LIZ)) {
                zIsStory = p0.LIZ.isStory();
            } else {
                zIsStory = false;
            }
            return Boolean.valueOf(zIsStory);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizonFamiliarViewHolderTypeConfig(int i, Function1<? super VideoViewHolderProducerParams, ? extends VideoViewHolder> producer) {
        super(i, new AnonymousClass1(LJFF), FeedTypeConfigKt.LIZ, new ALambdaS885S0100000_1(producer, (Function1<? super Boolean, Unit>) 137));
        Intrinsics.checkNotNullParameter(producer, "producer");
    }
}
