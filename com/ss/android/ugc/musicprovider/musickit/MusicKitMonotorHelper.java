package com.ss.android.ugc.musicprovider.musickit;

import X.C1234190i74;
import com.ss.android.ugc.aweme.music.expect.IMusicKitMonotorHelper;

/* loaded from: classes44.dex */
public final class MusicKitMonotorHelper implements IMusicKitMonotorHelper {
    public static volatile MusicKitMonotorHelper LIZ;

    public static MusicKitMonotorHelper LJ() {
        if (LIZ == null) {
            synchronized (MusicKitMonotorHelper.class) {
                if (LIZ == null) {
                    LIZ = new MusicKitMonotorHelper();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.music.expect.IMusicKitMonotorHelper
    public final void LIZLLL(int i, String str) {
        C1234190i74.LIZ.LJFF().LIZLLL(i, str);
    }

    @Override // com.ss.android.ugc.aweme.music.expect.IMusicKitMonotorHelper
    public final void LIZIZ(int i, String str, Exception exc) {
        C1234190i74.LIZ.LJFF().LIZIZ(i, str, exc);
    }

    @Override // com.ss.android.ugc.aweme.music.expect.IMusicKitMonotorHelper
    public final void LIZ(long j, String str, String str2, String str3) {
        C1234190i74.LIZ.LJFF().LIZ(j, str, str2, str3);
    }

    @Override // com.ss.android.ugc.aweme.music.expect.IMusicKitMonotorHelper
    public final void LIZJ(int i, String str, long j, String str2, String str3, String str4) {
        C1234190i74.LIZ.LJFF().LIZJ(i, str, j, str2, str3, str4);
    }
}
