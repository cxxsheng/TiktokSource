package com.ss.android.ugc.aweme.video.urlselector;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.android.ugc.playerkit.videoview.urlselector.IVideoSelectHook;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class AwemeBitrateRemoveHook implements IVideoSelectHook {
    public static final AwemeBitrateRemoveHook INSTANCE = new AwemeBitrateRemoveHook();

    private final boolean isValid() {
        Boolean boolIsEnableVideoUrlBitrateRemoveHook = PlayerSettingCenter.isEnableVideoUrlBitrateRemoveHook();
        Intrinsics.checkNotNullExpressionValue(boolIsEnableVideoUrlBitrateRemoveHook, "<get-isEnableVideoUrlBitrateRemoveHook>(...)");
        return boolIsEnableVideoUrlBitrateRemoveHook.booleanValue();
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.IVideoSelectHook
    public void onSelected(String str, SimVideoUrlModel simVideoUrlModel) {
        Object obj;
        Object next;
        if (!isValid()) {
            return;
        }
        Object obj2 = null;
        if (simVideoUrlModel != null) {
            obj = simVideoUrlModel.origin;
        } else {
            obj = null;
        }
        if (obj instanceof VideoUrlModel) {
            if (str == null) {
                try {
                    str = simVideoUrlModel.getBitRatedRatioUri();
                    Intrinsics.checkNotNullExpressionValue(str, "getBitRatedRatioUri(...)");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.ur.awe71", "osel1", "java/lang/Throwable", ProfileManager.VERSION);
                    return;
                }
            }
            List<BitRate> bitRate = ((VideoUrlModel) obj).getBitRate();
            if (bitRate != null) {
                Iterator<T> it = bitRate.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((BitRate) next).getUrlKey(), str)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                BitRate bitRate2 = (BitRate) next;
                if (bitRate2 != null) {
                    ArrayList arrayList = new ArrayList(((VideoUrlModel) obj).getBitRate());
                    CollectionsKt__MutableCollectionsKt.removeAll((List) arrayList, (Function1) new ALambdaS924S0100000_40(bitRate2, 223));
                    ((VideoUrlModel) obj).setBitRate(arrayList);
                    bitRate2.getUrlKey();
                }
            }
            List<SimBitRate> bitRate3 = simVideoUrlModel.getBitRate();
            if (bitRate3 != null) {
                Iterator<T> it2 = bitRate3.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (Intrinsics.areEqual(((SimBitRate) next2).getUrlKey(), str)) {
                        obj2 = next2;
                        break;
                    }
                }
                SimBitRate simBitRate = (SimBitRate) obj2;
                if (simBitRate != null) {
                    ArrayList arrayList2 = new ArrayList(simVideoUrlModel.getBitRate());
                    CollectionsKt__MutableCollectionsKt.removeAll((List) arrayList2, (Function1) new ALambdaS924S0100000_40(simBitRate, 224));
                    simVideoUrlModel.setBitRate(arrayList2);
                    simBitRate.getUrlKey();
                }
            }
        }
    }
}
