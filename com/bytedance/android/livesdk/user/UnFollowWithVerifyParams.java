package com.bytedance.android.livesdk.user;

import com.bytedance.android.livesdk.user.AbsParams;
import com.bytedance.android.livesdk.user.UnFollowParams;

/* loaded from: classes34.dex */
public class UnFollowWithVerifyParams extends UnFollowParams {

    public static abstract class AbsBuilder<T extends AbsBuilder<T>> extends UnFollowParams.AbsBuilder<T> {
        public abstract T LIZJ();

        @Override // com.bytedance.android.livesdk.user.UnFollowParams.AbsBuilder
        public abstract UnFollowWithVerifyParams build();

        @Override // com.bytedance.android.livesdk.user.UnFollowParams.AbsBuilder, com.bytedance.android.livesdk.user.AbsParams.AbsBuilder
        public /* bridge */ /* synthetic */ AbsParams.AbsBuilder LIZ() {
            LIZJ();
            return this;
        }

        @Override // com.bytedance.android.livesdk.user.UnFollowParams.AbsBuilder
        public /* bridge */ /* synthetic */ UnFollowParams.AbsBuilder LIZIZ() {
            LIZJ();
            return this;
        }

        public T setPage(String str) {
            LIZJ();
            return this;
        }

        public T setScene(String str) {
            LIZJ();
            return this;
        }
    }

    public static final class Builder<T extends Builder<T>> extends AbsBuilder<T> {
        @Override // com.bytedance.android.livesdk.user.UnFollowWithVerifyParams.AbsBuilder, com.bytedance.android.livesdk.user.UnFollowParams.AbsBuilder, com.bytedance.android.livesdk.user.AbsParams.AbsBuilder
        public final AbsParams.AbsBuilder LIZ() {
            return this;
        }

        @Override // com.bytedance.android.livesdk.user.UnFollowWithVerifyParams.AbsBuilder, com.bytedance.android.livesdk.user.UnFollowParams.AbsBuilder
        public final UnFollowParams.AbsBuilder LIZIZ() {
            return this;
        }

        @Override // com.bytedance.android.livesdk.user.UnFollowWithVerifyParams.AbsBuilder
        public final AbsBuilder LIZJ() {
            return this;
        }

        @Override // com.bytedance.android.livesdk.user.UnFollowWithVerifyParams.AbsBuilder, com.bytedance.android.livesdk.user.UnFollowParams.AbsBuilder
        public final /* bridge */ /* synthetic */ UnFollowParams build() {
            return build();
        }

        @Override // com.bytedance.android.livesdk.user.UnFollowWithVerifyParams.AbsBuilder, com.bytedance.android.livesdk.user.UnFollowParams.AbsBuilder
        public UnFollowWithVerifyParams build() {
            return new UnFollowWithVerifyParams(this);
        }
    }

    public static final class BuilderForKt extends AbsBuilder<BuilderForKt> {
        @Override // com.bytedance.android.livesdk.user.UnFollowWithVerifyParams.AbsBuilder, com.bytedance.android.livesdk.user.UnFollowParams.AbsBuilder, com.bytedance.android.livesdk.user.AbsParams.AbsBuilder
        public final AbsParams.AbsBuilder LIZ() {
            return this;
        }

        @Override // com.bytedance.android.livesdk.user.UnFollowWithVerifyParams.AbsBuilder, com.bytedance.android.livesdk.user.UnFollowParams.AbsBuilder
        public final UnFollowParams.AbsBuilder LIZIZ() {
            return this;
        }

        @Override // com.bytedance.android.livesdk.user.UnFollowWithVerifyParams.AbsBuilder
        public final AbsBuilder LIZJ() {
            return this;
        }

        @Override // com.bytedance.android.livesdk.user.UnFollowWithVerifyParams.AbsBuilder, com.bytedance.android.livesdk.user.UnFollowParams.AbsBuilder
        public final /* bridge */ /* synthetic */ UnFollowParams build() {
            return build();
        }

        @Override // com.bytedance.android.livesdk.user.UnFollowWithVerifyParams.AbsBuilder, com.bytedance.android.livesdk.user.UnFollowParams.AbsBuilder
        public UnFollowWithVerifyParams build() {
            return new UnFollowWithVerifyParams(this);
        }
    }

    public UnFollowWithVerifyParams(AbsBuilder absBuilder) {
        super(absBuilder);
    }
}
