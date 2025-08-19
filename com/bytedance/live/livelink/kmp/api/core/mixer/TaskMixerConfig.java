package com.bytedance.live.livelink.kmp.api.core.mixer;

import X.C0P1K;
import X.C0P2R;
import X.C0P34;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class TaskMixerConfig {
    public MixStreamType LIZ = MixStreamType.SERVER_MIX;
    public TaskType LIZIZ = TaskType.MAIN;
    public String LIZJ = "";
    public String LIZLLL = "";
    public C0P2R LJ;
    public C0P1K LJFF;
    public String LJI;
    public JSONObject LJII;
    public String LJIIIIZZ;
    public C0P34 LJIIIZ;

    public enum TaskType {
        MAIN,
        EXTRA
    }

    public final String toString() {
        boolean z;
        boolean z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskMixerConfig(mixStreamType=");
        sb.append(this.LIZ);
        sb.append(", taskType=");
        sb.append(this.LIZIZ);
        sb.append(", taskId='");
        sb.append(this.LIZJ);
        sb.append("', roomId='");
        sb.append(this.LIZLLL);
        sb.append("', (streamMixer!=null)='");
        boolean z3 = true;
        if (this.LJ != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append("', (mixStreamConfig!=null)='");
        if (this.LJFF != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        sb.append("', (mixSteamCallBack!=null)='");
        if (this.LJIIIZ == null) {
            z3 = false;
        }
        sb.append(z3);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }
}
