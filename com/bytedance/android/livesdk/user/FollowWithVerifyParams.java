package com.bytedance.android.livesdk.user;

import android.app.Activity;
import com.bytedance.android.livesdk.user.AbsParams;
import com.bytedance.android.livesdk.user.FollowParams;

/* loaded from: classes34.dex */
public class FollowWithVerifyParams extends FollowParams {

    public static abstract class AbsBuilder<T extends FollowParams.AbsBuilder<T>> extends FollowParams.AbsBuilder<T> {
        @Override // com.bytedance.android.livesdk.user.FollowParams.AbsBuilder
        public abstract FollowWithVerifyParams build();

        @Override // com.bytedance.android.livesdk.user.FollowParams.AbsBuilder, com.bytedance.android.livesdk.user.AbsParams.AbsBuilder
        public /* bridge */ /* synthetic */ AbsParams.AbsBuilder LIZ() {
            LIZIZ();
            return this;
        }

        public T setActivity(Activity activity) {
            LIZIZ();
            return this;
        }

        public T setPage(String str) {
            LIZIZ();
            return this;
        }

        public T setScene(String str) {
            LIZIZ();
            return this;
        }
    }

    public static final class Builder<T extends AbsBuilder<T>> extends AbsBuilder<T> {
        @Override // com.bytedance.android.livesdk.user.FollowWithVerifyParams.AbsBuilder, com.bytedance.android.livesdk.user.FollowParams.AbsBuilder, com.bytedance.android.livesdk.user.AbsParams.AbsBuilder
        public final AbsParams.AbsBuilder LIZ() {
            return this;
        }

        @Override // com.bytedance.android.livesdk.user.FollowParams.AbsBuilder
        public final FollowParams.AbsBuilder LIZIZ() {
            return this;
        }

        @Override // com.bytedance.android.livesdk.user.FollowWithVerifyParams.AbsBuilder, com.bytedance.android.livesdk.user.FollowParams.AbsBuilder
        public final /* bridge */ /* synthetic */ FollowParams build() {
            return build();
        }

        @Override // com.bytedance.android.livesdk.user.FollowWithVerifyParams.AbsBuilder, com.bytedance.android.livesdk.user.FollowParams.AbsBuilder
        public FollowWithVerifyParams build() {
            return new FollowWithVerifyParams(this);
        }
    }

    public static final class BuilderForKt extends AbsBuilder<BuilderForKt> {
        @Override // com.bytedance.android.livesdk.user.FollowWithVerifyParams.AbsBuilder, com.bytedance.android.livesdk.user.FollowParams.AbsBuilder, com.bytedance.android.livesdk.user.AbsParams.AbsBuilder
        public final AbsParams.AbsBuilder LIZ() {
            return this;
        }

        @Override // com.bytedance.android.livesdk.user.FollowParams.AbsBuilder
        public final FollowParams.AbsBuilder LIZIZ() {
            return this;
        }

        @Override // com.bytedance.android.livesdk.user.FollowWithVerifyParams.AbsBuilder, com.bytedance.android.livesdk.user.FollowParams.AbsBuilder
        public final /* bridge */ /* synthetic */ FollowParams build() {
            return build();
        }

        @Override // com.bytedance.android.livesdk.user.FollowWithVerifyParams.AbsBuilder, com.bytedance.android.livesdk.user.FollowParams.AbsBuilder
        public FollowWithVerifyParams build() {
            return new FollowWithVerifyParams(this);
        }
    }

    public FollowWithVerifyParams(AbsBuilder absBuilder) {
        super(absBuilder);
    }
}
