package com.ss.android.ugc.aweme.im.service.model;

import X.C0WXH;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes31.dex */
public class EnterChatReadStateParams implements Serializable {
    public String hasReaders = "";
    public long lastMsgId = -1;

    public long getLastMsgId() {
        return this.lastMsgId;
    }

    public Long[] getReaders() {
        if (TextUtils.isEmpty(this.hasReaders)) {
            return new Long[0];
        }
        try {
            return (Long[]) C0WXH.LIZ(this.hasReaders, Long[].class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.se.mo.ent71", "grea9", "java/lang/Exception", ProfileManager.VERSION);
            return new Long[0];
        }
    }

    public void setLastMsgId(long j) {
        this.lastMsgId = j;
    }

    public void setReaders(List<Long> list) {
        if (list != null) {
            this.hasReaders = C0WXH.LIZJ(list.toArray());
        } else {
            this.hasReaders = "";
        }
    }
}
