package com.ss.android.ugc.aweme.services.external;

import X.C567980M9h;
import com.ss.android.ugc.aweme.common.VideoImageExtractBean;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public interface IStickPointVideoService {

    public static final class DefaultImpls {
    }

    public interface SynthesisVideoCallback {
        void onComplete(SynthesisVideoResult synthesisVideoResult);

        void onError(int i, String str);
    }

    void synthesisVideo(List<String> list, SynthesisVideoCallback synthesisVideoCallback, C567980M9h c567980M9h);

    public static final class SynthesisVideoResult {
        public final List<VideoImageExtractBean> cutVideoSegmentList;
        public final String musicId;
        public final String path;

        private Object[] getObjects() {
            return new Object[]{this.path, this.musicId, this.cutVideoSegmentList};
        }

        public final SynthesisVideoResult copy(String path, String musicId, List<VideoImageExtractBean> cutVideoSegmentList) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(musicId, "musicId");
            Intrinsics.checkNotNullParameter(cutVideoSegmentList, "cutVideoSegmentList");
            return new SynthesisVideoResult(path, musicId, cutVideoSegmentList);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof SynthesisVideoResult) {
                return CheckNpe.checkEqual(((SynthesisVideoResult) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("IStickPointVideoService$SynthesisVideoResult:%s,%s,%s", getObjects());
        }

        public final List<VideoImageExtractBean> getCutVideoSegmentList() {
            return this.cutVideoSegmentList;
        }

        public final String getMusicId() {
            return this.musicId;
        }

        public final String getPath() {
            return this.path;
        }

        public SynthesisVideoResult(String path, String musicId, List<VideoImageExtractBean> cutVideoSegmentList) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(musicId, "musicId");
            Intrinsics.checkNotNullParameter(cutVideoSegmentList, "cutVideoSegmentList");
            this.path = path;
            this.musicId = musicId;
            this.cutVideoSegmentList = cutVideoSegmentList;
        }
    }
}
