package com.ss.android.ugc.aweme.feed.bl;

import X.C13S7;
import X.C13U1;
import X.C13YK;
import X.C20058113Tk;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;

/* loaded from: classes36.dex */
public class VideoPreLoadHelper {
    public static void LIZ(Aweme aweme) {
        if (aweme != null) {
            C13YK.LIZJ(aweme.getAid());
        }
        if (!C20058113Tk.LJIIIZ()) {
            C13U1.LIZ().cancelAll();
        }
        C13S7.LJIIJJI(aweme);
        if (aweme != null && aweme.getVideo() != null) {
            aweme.getVideo().setSourceId(aweme.getAid());
            VideoUrlModel properPlayAddr = aweme.getVideo().getProperPlayAddr();
            if (properPlayAddr != null) {
                properPlayAddr.setSourceId(aweme.getAid());
            }
        }
    }
}
