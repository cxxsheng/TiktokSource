package com.bytedance.android.livesdkapi.paidlive;

import X.C07V1;
import X.C926220a6L;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneViewEntry;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes16.dex */
public interface IPaidLivePresenter {
    void LIZ();

    void LIZIZ();

    void LIZLLL(PaidSceneViewEntry paidSceneViewEntry, boolean z);

    void LJ(boolean z);

    void LJFF(ILivePlayerClient iLivePlayerClient, Boolean bool);

    int LJI();

    void LJII(Map map);

    void LJIIIIZZ(C926220a6L c926220a6L);

    boolean LJIIIZ();

    void LJIIJ(Context context, String str, Boolean bool, Map<String, String> map, boolean z);

    void bindData(IRoom iRoom, ViewGroup viewGroup, boolean z, HashMap<String, String> map, PaidLiveCallback paidLiveCallback, Integer num, Bundle bundle, C07V1 c07v1, Boolean bool);

    boolean checkTempWatchEndMaskShow();

    long currentWatchDuration();

    int getPaidLiveType();

    void logTempMaskShow();

    long logTempWatchEndDuration(boolean z);

    void release();

    void setPreviewPlayerGetter(PreviewPlayClientGetter previewPlayClientGetter);

    public static final class DefaultImpls {
        public static /* synthetic */ void bindData$default(IPaidLivePresenter iPaidLivePresenter, IRoom iRoom, ViewGroup viewGroup, boolean z, HashMap map, PaidLiveCallback paidLiveCallback, Integer num, Bundle bundle, C07V1 c07v1, Boolean bool, int i, Object obj) {
            Bundle bundle2 = bundle;
            PaidLiveCallback paidLiveCallback2 = paidLiveCallback;
            Boolean bool2 = bool;
            HashMap map2 = map;
            boolean z2 = z;
            if (obj == null) {
                if ((i & 4) != 0) {
                    z2 = false;
                }
                C07V1 c07v12 = null;
                if ((i & 8) != 0) {
                    map2 = null;
                }
                if ((i & 16) != 0) {
                    paidLiveCallback2 = null;
                }
                if ((i & 64) != 0) {
                    bundle2 = null;
                }
                if ((i & 128) == 0) {
                    c07v12 = c07v1;
                }
                if ((i & 256) != 0) {
                    bool2 = Boolean.TRUE;
                }
                iPaidLivePresenter.bindData(iRoom, viewGroup, z2, map2, paidLiveCallback2, num, bundle2, c07v12, bool2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bindData");
        }
    }
}
