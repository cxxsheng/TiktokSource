package com.bytedance.bdp.serviceapi.hostimpl.share;

import android.app.Activity;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import java.util.List;
import kotlin.Pair;

/* loaded from: classes30.dex */
public interface BdpShareService extends IBdpService {
    void addShareInfo(Pair<String, List<Object>> pair);

    boolean auditShareInfo();

    void clearShareInfo();

    Pair<String, List<Object>> getNextShareInfo();

    boolean isBlockChannelDefault(String str, boolean z);

    boolean isShareToDailyEnable(int i);

    boolean isSupportPictureToken();

    void openShareDialog(Activity activity, BdpShareBaseInfo bdpShareBaseInfo, BdpShareDialogCallback bdpShareDialogCallback, boolean z);

    void openShareDialog(Activity activity, BdpShareBaseInfo bdpShareBaseInfo, String[] strArr, BdpShareDialogCallback bdpShareDialogCallback, boolean z);

    void registerShareCallback(BdpShareCallback bdpShareCallback);

    boolean share(Activity activity, BdpShareBaseInfo bdpShareBaseInfo, BdpShareCallback bdpShareCallback, BdpShareCallback bdpShareCallback2);

    boolean solidifyImageWhenImageShare();
}
