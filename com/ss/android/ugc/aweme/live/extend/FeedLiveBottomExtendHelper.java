package com.ss.android.ugc.aweme.live.extend;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Part;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes16.dex */
public final class FeedLiveBottomExtendHelper {
    public PreviewExtendArea LIZ;
    public Aweme LIZIZ;
    public String LIZJ = "";

    public final String LIZIZ() {
        List<Part> midPart;
        PreviewExtendArea previewExtendArea = this.LIZ;
        if (previewExtendArea != null) {
            midPart = previewExtendArea.getMidPart();
        } else {
            midPart = null;
        }
        return LIZ(midPart);
    }

    public static String LIZ(List list) {
        String strRelease = "";
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Part part = (Part) it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(part.getText());
                strRelease = StringBuilderCache.release(sb);
            }
        }
        return strRelease;
    }

    public final void LIZLLL(PreviewExtendArea previewExtendArea, Aweme aweme, String str) {
        IRoom liveRoom;
        this.LIZIZ = aweme;
        if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null) {
            AwemeUtilsKt.toRoom(liveRoom);
        }
        this.LIZ = previewExtendArea;
        if (str == null) {
            str = "";
        }
        this.LIZJ = str;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:0|2|(21:10|(0)|17|(3:31|(2:34|32)|71)|36|(1:38)(1:57)|39|(1:41)(1:56)|42|(3:46|(1:48)(1:55)|49)|50|(1:52)(1:54)|53|69|58|(1:60)|61|64|(1:66)|67|68)(1:35)|14|(1:16)|17|(9:19|21|23|25|27|29|31|(1:32)|71)|36|(0)(0)|39|(0)(0)|42|(4:44|46|(0)(0)|49)|50|(0)(0)|53|69|58|(0)|61|64|(0)|67|68) */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0115, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0116, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, "c.s.a.u.aw.l.ext4.FeedLiveBottomExtendHelper", "realGoLive", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        kotlin.Result.m1866constructorimpl(kotlin.ResultKt.createFailure(r3));
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0077 A[LOOP:0: B:32:0x0071->B:34:0x0077, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010b A[Catch: all -> 0x0115, TryCatch #0 {all -> 0x0115, blocks: (B:58:0x00f8, B:60:0x010b, B:61:0x0111), top: B:69:0x00f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(android.content.Context r8, long r9, X.C1281390jLC r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.extend.FeedLiveBottomExtendHelper.LIZJ(android.content.Context, long, X.0jLC, java.lang.String):void");
    }
}
