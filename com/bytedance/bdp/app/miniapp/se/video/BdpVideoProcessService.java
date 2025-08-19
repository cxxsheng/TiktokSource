package com.bytedance.bdp.app.miniapp.se.video;

import X.InterfaceC1807680x23;
import X.InterfaceC491440J8x;
import android.app.Activity;
import com.bytedance.bdp.app.miniapp.se.video.mount.model.VideoMountInfo;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.VideoPublishInfo;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.tt.miniapp.business.media.cut.AbsClipManager;
import java.util.List;

/* loaded from: classes30.dex */
public interface BdpVideoProcessService extends IBdpService {
    void videoCutSame(BdpAppContext bdpAppContext, Activity activity, VideoPublishInfo videoPublishInfo, InterfaceC1807680x23 interfaceC1807680x23);

    void videoCutSameWithSilentClip(BdpAppContext bdpAppContext, Activity activity, VideoPublishInfo videoPublishInfo, List<String> list, AbsClipManager.ClipCallback clipCallback, InterfaceC1807680x23 interfaceC1807680x23);

    void videoMount(BdpAppContext bdpAppContext, Activity activity, VideoMountInfo videoMountInfo, InterfaceC491440J8x interfaceC491440J8x);

    void videoPublish(BdpAppContext bdpAppContext, Activity activity, VideoPublishInfo videoPublishInfo, InterfaceC1807680x23 interfaceC1807680x23);
}
