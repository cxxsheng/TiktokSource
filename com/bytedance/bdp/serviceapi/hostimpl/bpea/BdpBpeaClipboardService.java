package com.bytedance.bdp.serviceapi.hostimpl.bpea;

import android.content.ClipData;
import android.content.ClipboardManager;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.result.BpeaBaseOperateResult;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.result.BpeaExtendDataResult;

/* loaded from: classes30.dex */
public interface BdpBpeaClipboardService extends BdpBpeaService {
    BpeaExtendDataResult<ClipData> getPrimaryClip(ClipboardManager clipboardManager, String str);

    BpeaBaseOperateResult setPrimaryClip(ClipboardManager clipboardManager, ClipData clipData, String str);
}
