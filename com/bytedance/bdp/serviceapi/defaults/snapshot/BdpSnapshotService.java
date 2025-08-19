package com.bytedance.bdp.serviceapi.defaults.snapshot;

import android.graphics.Bitmap;
import android.view.View;
import android.view.Window;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public interface BdpSnapshotService extends IBdpService {

    public static class AbsSnapshotProcessor {
        public Bitmap afterSnapshot(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            return bitmap;
        }

        public void beforeSnapshot() {
        }
    }

    SnapshotResponse requestViewSnapshot(boolean z, View view, SnapshotRequest snapshotRequest);

    SnapshotResponse requestWindowSnapshot(boolean z, Window window, SnapshotRequest snapshotRequest);

    public static final class SnapshotRequest {
        public final Bitmap.Config bitmapConfig;
        public final List<AbsSnapshotProcessor> processors;

        public final Bitmap.Config getBitmapConfig() {
            return this.bitmapConfig;
        }

        public final List<AbsSnapshotProcessor> getProcessors() {
            return this.processors;
        }

        public SnapshotRequest() {
            this(Bitmap.Config.ARGB_8888, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public SnapshotRequest(Bitmap.Config bitmapConfig, List<? extends AbsSnapshotProcessor> list) {
            Intrinsics.checkNotNullParameter(bitmapConfig, "bitmapConfig");
            this.bitmapConfig = bitmapConfig;
            this.processors = list;
        }
    }

    public static final class SnapshotResponse {
        public static final Companion Companion = new Companion();
        public final Bitmap bitmap;
        public final String errorMsg;
        public final boolean success;

        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public final String getErrorMsg() {
            return this.errorMsg;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        public static final class Companion {
            public final SnapshotResponse buildFailResponse(String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                return new SnapshotResponse(false, null, errorMsg);
            }

            public final SnapshotResponse buildSuccessResponse(Bitmap bitmap) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                return new SnapshotResponse(true, bitmap, null);
            }
        }

        public SnapshotResponse(boolean z, Bitmap bitmap, String str) {
            this.success = z;
            this.bitmap = bitmap;
            this.errorMsg = str;
        }
    }
}
