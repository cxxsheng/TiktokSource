package com.ss.android.vesdk;

import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.vesdk.VEPreviewSettings;
import java.util.Queue;

/* loaded from: classes30.dex */
public final class TERecorderContext {
    public String LIZ;
    public Queue<String> LIZLLL;
    public Queue<String> LJ;
    public volatile int LJFF;
    public String LIZIZ = "";
    public String LIZJ = "";
    public int LJI = VEPreviewSettings.VERecordContentType.RecordFullContent.ordinal();
    public boolean LJII = false;
    public boolean LJIIIIZZ = false;
    public long LJIIIZ = 1;
    public boolean LJIIJ = false;
    public boolean LJIIJJI = true;
    public boolean LJIIL = false;
    public boolean LJIILIIL = true;
    public boolean LJIILJJIL = true;
    public boolean LJIILL = false;
    public boolean LJIILLIIL = false;
    public boolean LJIIZILJ = false;
    public boolean LJIJ = false;
    public boolean LJIJI = false;
    public boolean LJIJJ = false;
    public boolean LJIJJLI = false;
    public boolean LJIL = false;
    public boolean LJJ = false;
    public boolean LJJI = true;
    public int LJJIFFI = 0;
    public boolean LJJII = false;
    public boolean LJJIII = false;
    public boolean LJJIIJ = false;
    public MicConfig LJJIIJZLJL = MicConfig.DEFAULT;
    public VESize LJJIIZ = new VESize(OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H);

    public enum MicConfig {
        DEFAULT,
        DISABLE,
        ENABLE
    }
}
