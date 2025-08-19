package com.ss.android.ugc.aweme.familiar.canvas;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.DraftTransMark;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt___CollectionsKt;

@Deprecated(message = "use CanvasVideoData")
/* loaded from: classes5.dex */
public final class OldCanvasVideoData implements Serializable {

    @SerializedName("a")
    public List<OldPhotoCanvasTransformFilterParam> _transformInfo;

    @SerializedName("c")
    public final OldPhotoCanvasBackground background;

    @SerializedName("b")
    @DraftTransMark
    public List<String> sourceInfo;

    public final OldPhotoCanvasBackground getBackground() {
        return this.background;
    }

    public final List<String> getSourceInfo() {
        return this.sourceInfo;
    }

    public final CanvasVideoData transferToNewStruct() {
        String str;
        PhotoCanvasBackground photoCanvasBackgroundTransferToNewStruct;
        try {
            List<String> list = this.sourceInfo;
            if (list != null && !list.isEmpty()) {
                List<String> list2 = this.sourceInfo;
                if (list2 != null) {
                    str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list2);
                } else {
                    str = null;
                }
                if (FileUtils.LIZJ(str)) {
                    ArrayList arrayList = new ArrayList();
                    List<String> list3 = this.sourceInfo;
                    if (list3 != null) {
                        Iterator<T> it = list3.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new CanvasSegment((String) it.next(), 0L, 0L));
                        }
                    }
                    OldPhotoCanvasBackground oldPhotoCanvasBackground = this.background;
                    if (oldPhotoCanvasBackground != null) {
                        photoCanvasBackgroundTransferToNewStruct = oldPhotoCanvasBackground.transferToNewStruct();
                    } else {
                        photoCanvasBackgroundTransferToNewStruct = null;
                    }
                    CanvasVideoData canvasVideoData = new CanvasVideoData(arrayList, photoCanvasBackgroundTransferToNewStruct, null, null, false, null);
                    List<OldPhotoCanvasTransformFilterParam> list4 = this._transformInfo;
                    if (list4 != null) {
                        Iterator<T> it2 = list4.iterator();
                        while (it2.hasNext()) {
                            canvasVideoData.putTransform(((OldPhotoCanvasTransformFilterParam) it2.next()).transferToNewStruct());
                        }
                    }
                    return canvasVideoData;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.can1.old9", "tra3tnestr5", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return null;
    }

    public final void setSourceInfo(List<String> list) {
        this.sourceInfo = list;
    }

    public OldCanvasVideoData(List<String> list, OldPhotoCanvasBackground oldPhotoCanvasBackground) {
        this.sourceInfo = list;
        this.background = oldPhotoCanvasBackground;
    }
}
