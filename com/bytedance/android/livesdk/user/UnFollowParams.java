package com.bytedance.android.livesdk.user;

import android.app.Activity;
import com.bytedance.android.livesdk.user.AbsParams;
import java.util.HashMap;

/* loaded from: classes34.dex */
public class UnFollowParams extends AbsParams {
    public final boolean LIZIZ;
    public Activity activity;
    public int followStatus;
    public long roomId;

    public static abstract class AbsBuilder<T extends AbsBuilder<T>> extends AbsParams.AbsBuilder<T> {
        public int LIZLLL;
        public Activity LJ;
        public long LJFF;
        public boolean LJI;

        public abstract T LIZIZ();

        public abstract UnFollowParams build();

        @Override // com.bytedance.android.livesdk.user.AbsParams.AbsBuilder
        public /* bridge */ /* synthetic */ AbsParams.AbsBuilder LIZ() {
            LIZIZ();
            return this;
        }

        public T setActivity(Activity activity) {
            this.LJ = activity;
            LIZIZ();
            return this;
        }

        public T setExtraParams(HashMap<String, String> map) {
            this.LIZJ = map;
            LIZIZ();
            return this;
        }

        public T setFollowStatus(int i) {
            this.LIZLLL = i;
            LIZIZ();
            return this;
        }

        public T setFromLabel(String str) {
            LIZIZ();
            return this;
        }

        public T setRoomId(long j) {
            this.LJFF = j;
            LIZIZ();
            return this;
        }

        public T setReportFromAction(String str) {
            if (this.LIZJ == null) {
                this.LIZJ = new HashMap<>();
            }
            this.LIZJ.put("report_from_action", str);
            LIZIZ();
            return this;
        }

        public T setReportFromLabel(String str) {
            if (this.LIZJ == null) {
                this.LIZJ = new HashMap<>();
            }
            this.LIZJ.put("report_from_label", str);
            LIZIZ();
            return this;
        }

        public T setReportFromPre(String str) {
            if (this.LIZJ == null) {
                this.LIZJ = new HashMap<>();
            }
            this.LIZJ.put("report_from_pre", str);
            LIZIZ();
            return this;
        }
    }

    public static final class Builder<T extends Builder<T>> extends AbsBuilder<T> {
        @Override // com.bytedance.android.livesdk.user.UnFollowParams.AbsBuilder, com.bytedance.android.livesdk.user.AbsParams.AbsBuilder
        public final AbsParams.AbsBuilder LIZ() {
            return this;
        }

        @Override // com.bytedance.android.livesdk.user.UnFollowParams.AbsBuilder
        public final AbsBuilder LIZIZ() {
            return this;
        }

        @Override // com.bytedance.android.livesdk.user.UnFollowParams.AbsBuilder
        public UnFollowParams build() {
            return new UnFollowParams(this);
        }
    }

    public static final class BuilderForKt extends AbsBuilder<BuilderForKt> {
        @Override // com.bytedance.android.livesdk.user.UnFollowParams.AbsBuilder, com.bytedance.android.livesdk.user.AbsParams.AbsBuilder
        public final AbsParams.AbsBuilder LIZ() {
            return this;
        }

        @Override // com.bytedance.android.livesdk.user.UnFollowParams.AbsBuilder
        public final AbsBuilder LIZIZ() {
            return this;
        }

        @Override // com.bytedance.android.livesdk.user.UnFollowParams.AbsBuilder
        public UnFollowParams build() {
            return new UnFollowParams(this);
        }
    }

    public UnFollowParams(AbsBuilder absBuilder) {
        super(absBuilder);
        this.followStatus = absBuilder.LIZLLL;
        this.activity = absBuilder.LJ;
        this.roomId = absBuilder.LJFF;
        this.LIZIZ = absBuilder.LJI;
    }
}
