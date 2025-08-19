package com.ss.android.ugc.aweme.feed.adapter;

import X.C21629519e6;
import X.C8242033t;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class PhotosViewHolderTypeConfig extends FeedTypeConfig {
    public static final C8242033t LJFF = new Object() { // from class: X.033t
    };

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotosViewHolderTypeConfig(Function1<? super VideoViewHolderProducerParams, ? extends VideoViewHolder> producer) {
        super(20, new AnonymousClass1(LJFF), FeedTypeConfigKt.LIZ, new ALambdaS885S0100000_1(producer, (Function1<? super Boolean, Unit>) 140));
        Intrinsics.checkNotNullParameter(producer, "producer");
    }

    /* renamed from: com.ss.android.ugc.aweme.feed.adapter.PhotosViewHolderTypeConfig$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<TypeParams, Boolean> {
        public AnonymousClass1(Object obj) {
            super(1, obj, C8242033t.class, "isParamForPhotoType", "isParamForPhotoType(Lcom/ss/android/ugc/aweme/feed/adapter/TypeParams;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(TypeParams p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            this.receiver.getClass();
            boolean z = false;
            if (p0.LIZ.getAwemeType() == 68 && !C21629519e6.LJJLIIIIJ(p0.LIZ) && !Intrinsics.areEqual(p0.getEventType(), "compilation_recommend")) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }
}
