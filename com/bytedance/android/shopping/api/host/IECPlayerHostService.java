package com.bytedance.android.shopping.api.host;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;

/* loaded from: classes53.dex */
public interface IECPlayerHostService {
    void interceptVideoPlay(boolean z, String str, String str2, FragmentActivity fragmentActivity, boolean z2, boolean z3, String str3);

    void interruptResumePlayerOnResume(boolean z, Context context);

    boolean isPlaying();

    void pauseVideoPlaying();

    void pauseVideoPlaying(View view);

    boolean playerPlaying();

    boolean playerViewPlaying();

    boolean poolPlayerPlaying();

    void recoverAudio();

    void recoverVideo();

    void tryPlayCurrentAweme();

    public static final class DefaultImpls {
        public static /* synthetic */ void interceptVideoPlay$default(IECPlayerHostService iECPlayerHostService, boolean z, String str, String str2, FragmentActivity fragmentActivity, boolean z2, boolean z3, String str3, int i, Object obj) {
            if (obj == null) {
                if ((i & 16) != 0) {
                    z2 = false;
                }
                if ((i & 32) != 0) {
                    z3 = false;
                }
                if ((i & 64) != 0) {
                    str3 = null;
                }
                iECPlayerHostService.interceptVideoPlay(z, str, str2, fragmentActivity, z2, z3, str3);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: interceptVideoPlay");
        }
    }
}
