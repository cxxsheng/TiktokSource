package com.ss.android.ugc.aweme.services.composer;

import android.app.Activity;
import android.graphics.Bitmap;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.tools.IEffectCheckerResult;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public interface IComposerToolsService {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    public interface ICreativeToast {
        void hide();

        void show();
    }

    /* loaded from: classes19.dex */
    public interface ProduceVideoCallback {
        void onFail(String str);

        void onProgress(float f);

        void onSuccess(String str, String str2);
    }

    void albumSearchPreSplit(String str, int i);

    boolean checkCanShowAlbumSearch(int i);

    void checkFaceImage(Effect effect, String str, IFetchEffectListener iFetchEffectListener, IEffectCheckerResult iEffectCheckerResult, Function0<Boolean> function0);

    void deleteCachedVideoPath(Activity activity, String str);

    void hookAfterCreationInit(Creation creation);

    void prefetchFaceResource(IFetchEffectListener iFetchEffectListener);

    void preloadEffectResource(String str, String str2);

    void produceVideoWithPicture(Activity activity, String str, Bitmap bitmap, String str2, boolean z, VideoConfig videoConfig, MonitorParams monitorParams, ProduceVideoCallback produceVideoCallback);

    ICreativeToast showToast(Activity activity, String str);

    /* loaded from: classes19.dex */
    public static final class MonitorParams {
        public Map<String, String> extras;
        public String name;

        public final Map<String, String> getExtras() {
            return this.extras;
        }

        public final String getName() {
            return this.name;
        }

        public final void setExtras(Map<String, String> map) {
            this.extras = map;
        }

        public final void setName(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.name = str;
        }

        public MonitorParams(String name, Map<String, String> map) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.extras = map;
        }
    }

    public static final class PicToVideoMessage {

        @SerializedName("aspectRatio")
        public final float aspectRatio;

        @SerializedName("backgroundColor")
        public final List<Float> backgroundColor;

        @SerializedName("imagePath")
        public final String imagePath;

        @SerializedName("interface")
        public final String interfaceName;

        @SerializedName("videoTime")
        public final float videoTime;

        private Object[] getObjects() {
            return new Object[]{this.interfaceName, Float.valueOf(this.videoTime), this.imagePath, this.backgroundColor, Float.valueOf(this.aspectRatio)};
        }

        public final PicToVideoMessage copy(String interfaceName, float f, String imagePath, List<Float> backgroundColor, float f2) {
            Intrinsics.checkNotNullParameter(interfaceName, "interfaceName");
            Intrinsics.checkNotNullParameter(imagePath, "imagePath");
            Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
            return new PicToVideoMessage(interfaceName, f, imagePath, backgroundColor, f2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof PicToVideoMessage) {
                return CheckNpe.checkEqual(((PicToVideoMessage) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("IComposerToolsService$PicToVideoMessage:%s,%s,%s,%s,%s", getObjects());
        }

        public final float getAspectRatio() {
            return this.aspectRatio;
        }

        public final List<Float> getBackgroundColor() {
            return this.backgroundColor;
        }

        public final String getImagePath() {
            return this.imagePath;
        }

        public final String getInterfaceName() {
            return this.interfaceName;
        }

        public final float getVideoTime() {
            return this.videoTime;
        }

        public PicToVideoMessage() {
            ArrayList arrayList = new ArrayList(3);
            arrayList.add(Float.valueOf(0.02f));
            arrayList.add(Float.valueOf(0.075f));
            arrayList.add(Float.valueOf(0.133f));
            this("AISearch", 4000.0f, "", arrayList, 1.7777778f);
        }

        public PicToVideoMessage(String interfaceName, float f, String imagePath, List<Float> backgroundColor, float f2) {
            Intrinsics.checkNotNullParameter(interfaceName, "interfaceName");
            Intrinsics.checkNotNullParameter(imagePath, "imagePath");
            Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
            this.interfaceName = interfaceName;
            this.videoTime = f;
            this.imagePath = imagePath;
            this.backgroundColor = backgroundColor;
            this.aspectRatio = f2;
        }
    }

    /* loaded from: classes19.dex */
    public static final class VideoConfig {
        public float aspectRatio;
        public int bitrate;
        public int fps;
        public int scrollTimePerPage;
        public long videoTime;

        public final float getAspectRatio() {
            return this.aspectRatio;
        }

        public final int getBitrate() {
            return this.bitrate;
        }

        public final int getFps() {
            return this.fps;
        }

        public final int getScrollTimePerPage() {
            return this.scrollTimePerPage;
        }

        public final long getVideoTime() {
            return this.videoTime;
        }

        public final void setAspectRatio(float f) {
            this.aspectRatio = f;
        }

        public final void setBitrate(int i) {
            this.bitrate = i;
        }

        public final void setFps(int i) {
            this.fps = i;
        }

        public final void setScrollTimePerPage(int i) {
            this.scrollTimePerPage = i;
        }

        public final void setVideoTime(long j) {
            this.videoTime = j;
        }

        public VideoConfig(long j, float f, int i, int i2, int i3) {
            this.videoTime = j;
            this.aspectRatio = f;
            this.fps = i;
            this.bitrate = i2;
            this.scrollTimePerPage = i3;
        }
    }

    public static final class DefaultImpls {
        public static /* synthetic */ void checkFaceImage$default(IComposerToolsService iComposerToolsService, Effect effect, String str, IFetchEffectListener iFetchEffectListener, IEffectCheckerResult iEffectCheckerResult, Function0 function0, int i, Object obj) {
            IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
            Effect effect2 = effect;
            if (obj == null) {
                Function0 function02 = null;
                if ((i & 1) != 0) {
                    effect2 = null;
                }
                if ((i & 4) != 0) {
                    iFetchEffectListener2 = null;
                }
                if ((i & 16) == 0) {
                    function02 = function0;
                }
                iComposerToolsService.checkFaceImage(effect2, str, iFetchEffectListener2, iEffectCheckerResult, function02);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkFaceImage");
        }
    }
}
