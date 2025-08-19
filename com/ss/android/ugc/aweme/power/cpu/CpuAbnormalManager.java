package com.ss.android.ugc.aweme.power.cpu;

import X.C1281950jM6;
import X.C1281970jM8;
import X.C1282290jMe;
import X.InterfaceC20037813Lp;
import com.bytedance.apm6.cpu.ApmCpuManager;
import java.util.HashMap;

/* loaded from: classes21.dex */
public final class CpuAbnormalManager {
    public static volatile CpuAbnormalManager LJI;
    public boolean LIZ;
    public HashMap<String, C1282290jMe> LIZIZ;
    public final MySceneCallback LIZJ = new MySceneCallback();
    public final C1282290jMe LIZLLL = new C1282290jMe();
    public final C1281970jM8 LJ = new C1281970jM8();
    public C1281950jM6 LJFF;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d1 A[PHI: r1
      0x00d1: PHI (r1v2 boolean) = (r1v13 boolean), (r1v14 boolean) binds: [B:7:0x0040, B:6:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CpuAbnormalManager() {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.power.cpu.CpuAbnormalManager.<init>():void");
    }

    public class MySceneCallback implements InterfaceC20037813Lp {
        public String a;
        public String b;
        public final HashMap<String, String> c = new HashMap<String, String>() { // from class: com.ss.android.ugc.aweme.power.cpu.CpuAbnormalManager.MySceneCallback.1
            {
                put("com.ss.android.ugc.aweme.main.MainActivity", "main_activity");
                put("com.ss.android.ugc.aweme.live.LivePlayActivity", "live_activity");
                put("com.ss.android.ugc.aweme.live.LivePlayActivityV2", "live_activity_v2");
                put("com.ss.android.ugc.aweme.live.LiveBroadcastActivity", "live_broadcast_activity");
                put("com.ss.android.ugc.aweme.live.TransparentLiveBroadcastActivity", "live_broadcast_activity");
                put("com.ss.android.ugc.aweme.detail.ui.LiveDetailActivity", "detail_activity");
                put("com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomActivity", "chatroom_activity");
                put("com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordNewActivity", "video_activity");
            }
        };

        public MySceneCallback() {
        }

        @Override // X.InterfaceC20037813Lp
        public final void LIZJ(String str, String str2) {
            if (str == null || str2 == null || str.equals(this.b)) {
                return;
            }
            this.b = str;
            if (this.a != null) {
                ApmCpuManager.getInstance().stopScene(this.a);
                this.a = null;
            }
            String str3 = this.c.get(str);
            if (str3 != null) {
                ApmCpuManager.getInstance().startScene(str3);
                this.a = str3;
            }
            CpuAbnormalManager cpuAbnormalManager = CpuAbnormalManager.this;
            if (cpuAbnormalManager.LIZ && cpuAbnormalManager.LJFF != null) {
                C1282290jMe c1282290jMe = cpuAbnormalManager.LIZIZ.get(str3);
                if (c1282290jMe == null) {
                    c1282290jMe = CpuAbnormalManager.this.LIZLLL;
                }
                CpuAbnormalManager cpuAbnormalManager2 = CpuAbnormalManager.this;
                C1281970jM8 c1281970jM8 = cpuAbnormalManager2.LJ;
                c1281970jM8.LJIIL = c1282290jMe;
                C1281950jM6 c1281950jM6 = cpuAbnormalManager2.LJFF;
                if (c1281950jM6 != null) {
                    c1281950jM6.LJJI(c1281970jM8);
                }
            }
        }
    }
}
