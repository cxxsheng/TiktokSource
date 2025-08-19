package com.bytedance.android.livesdk.user;

import com.bytedance.android.livesdk.user.AbsParams;
import java.util.HashMap;

/* loaded from: classes34.dex */
public class FollowParams extends AbsParams {
    public final boolean LIZIZ;
    public HashMap<String, String> extraParams;
    public String fromLabel;
    public long roomId;

    public static abstract class AbsBuilder<T extends AbsBuilder<T>> extends AbsParams.AbsBuilder<AbsBuilder<T>> {
        public String LIZLLL = "";
        public long LJ;
        public HashMap<String, String> LJFF;
        public boolean LJI;

        public abstract T LIZIZ();

        public abstract FollowParams build();

        @Override // com.bytedance.android.livesdk.user.AbsParams.AbsBuilder
        public /* bridge */ /* synthetic */ AbsParams.AbsBuilder LIZ() {
            LIZIZ();
            return this;
        }

        public T setEnterLiveSource(String str) {
            LIZIZ();
            return this;
        }

        public T setExtraParams(HashMap<String, String> map) {
            this.LJFF = map;
            LIZIZ();
            return this;
        }

        public T setFromLabel(String str) {
            this.LIZLLL = str;
            LIZIZ();
            return this;
        }

        public T setRequestId(String str) {
            LIZIZ();
            return this;
        }

        public T setRoomId(long j) {
            this.LJ = j;
            LIZIZ();
            return this;
        }

        public T setRoomLabels(String str) {
            LIZIZ();
            return this;
        }

        public T setReportFromAction(String str) {
            if (this.LJFF == null) {
                this.LJFF = new HashMap<>();
            }
            this.LJFF.put("report_from_action", str);
            LIZIZ();
            return this;
        }

        public T setReportFromLabel(String str) {
            if (this.LJFF == null) {
                this.LJFF = new HashMap<>();
            }
            this.LJFF.put("report_from_label", str);
            LIZIZ();
            return this;
        }

        public T setReportFromPre(String str) {
            if (this.LJFF == null) {
                this.LJFF = new HashMap<>();
            }
            this.LJFF.put("report_from_pre", str);
            LIZIZ();
            return this;
        }
    }

    public static final class Builder<T extends AbsBuilder<T>> extends AbsBuilder<T> {
        @Override // com.bytedance.android.livesdk.user.FollowParams.AbsBuilder, com.bytedance.android.livesdk.user.AbsParams.AbsBuilder
        public final AbsParams.AbsBuilder LIZ() {
            return this;
        }

        @Override // com.bytedance.android.livesdk.user.FollowParams.AbsBuilder
        public final T LIZIZ() {
            return this;
        }

        @Override // com.bytedance.android.livesdk.user.FollowParams.AbsBuilder
        public FollowParams build() {
            return new FollowParams(this);
        }
    }

    public static final class BuilderForKt extends AbsBuilder<BuilderForKt> {
        @Override // com.bytedance.android.livesdk.user.FollowParams.AbsBuilder, com.bytedance.android.livesdk.user.AbsParams.AbsBuilder
        public final AbsParams.AbsBuilder LIZ() {
            return this;
        }

        @Override // com.bytedance.android.livesdk.user.FollowParams.AbsBuilder
        public final AbsBuilder LIZIZ() {
            return this;
        }

        @Override // com.bytedance.android.livesdk.user.FollowParams.AbsBuilder
        public FollowParams build() {
            return new FollowParams(this);
        }
    }

    public FollowParams(AbsBuilder absBuilder) {
        super(absBuilder);
        this.fromLabel = absBuilder.LIZLLL;
        this.roomId = absBuilder.LJ;
        this.extraParams = absBuilder.LJFF;
        this.LIZIZ = absBuilder.LJI;
    }
}
