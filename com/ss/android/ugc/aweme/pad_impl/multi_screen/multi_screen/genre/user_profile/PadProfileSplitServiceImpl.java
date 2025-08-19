package com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.user_profile;

import X.C0XZ2;
import X.C2051507u2;
import X.C2249351CuA;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.pad_api.multi_screen.profile_split.IPadProfileSplitService;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.user_profile.experiment.ProfileSplitSettings;

/* loaded from: classes44.dex */
public final class PadProfileSplitServiceImpl implements IPadProfileSplitService {
    public static volatile PadProfileSplitServiceImpl LIZ;

    public static PadProfileSplitServiceImpl LJIIIIZZ() {
        if (LIZ == null) {
            synchronized (PadProfileSplitServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PadProfileSplitServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.profile_split.IPadProfileSplitService
    public final boolean LIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.profile_split.IPadProfileSplitService
    public final boolean LIZJ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.profile_split.IPadProfileSplitService
    public final boolean LJ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.profile_split.IPadProfileSplitService
    public final boolean LJFF() {
        DuxWindowAdaptManager.INSTANCE.getClass();
        AvailableWindowSize availableWindowSizeLJI = DuxWindowAdaptManager.LJI(null);
        int i = C2249351CuA.LIZ;
        if (!C2249351CuA.LIZ(availableWindowSizeLJI.LIZJ, availableWindowSizeLJI.LIZLLL)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.profile_split.IPadProfileSplitService
    public final int LIZIZ(Fragment fragment) {
        FragmentActivity activity;
        LiveData<C0XZ2> liveDataLJJI;
        C0XZ2 value;
        if (fragment != null && (activity = fragment.getActivity()) != null && (liveDataLJJI = IPadMultiScreenDelegate.INSTANCE.LJJI(activity)) != null && (value = liveDataLJJI.getValue()) != null) {
            return value.LIZ;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.profile_split.IPadProfileSplitService
    public final boolean LIZLLL(Fragment fragment) {
        C2051507u2 c2051507u2 = ProfileSplitSettings.LIZ;
        if (((C2051507u2) ProfileSplitSettings.LIZIZ.getValue()).LIZ() && IPadMultiScreenDelegate.INSTANCE.LJI(fragment)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.profile_split.IPadProfileSplitService
    public final boolean LJI(Activity activity) {
        if (activity instanceof FragmentActivity) {
            IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
            if (iPadMultiScreenDelegate.LIZ()) {
                FragmentActivity fragmentActivity = (FragmentActivity) activity;
                if (iPadMultiScreenDelegate.LJIILL(fragmentActivity, "profile_split_container") || iPadMultiScreenDelegate.LJIILL(fragmentActivity, "profile_split_container_comment") || iPadMultiScreenDelegate.LJIILL(fragmentActivity, "profile_split_container_desc")) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x003c A[PHI: r3
      0x003c: PHI (r3v1 java.lang.String) = (r3v0 java.lang.String), (r3v3 java.lang.String) binds: [B:24:0x0039, B:14:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.profile_split.IPadProfileSplitService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJII(androidx.fragment.app.FragmentActivity r8, com.ss.android.ugc.aweme.feed.model.Aweme r9) {
        /*
            r7 = this;
            r6 = 0
            if (r8 != 0) goto L4
            return r6
        L4:
            com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate r5 = com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate.INSTANCE
            java.lang.String r0 = "profile_split_container"
            boolean r0 = r5.LJIILL(r8, r0)
            r4 = 1
            if (r0 == 0) goto L10
            return r4
        L10:
            r1 = 0
            if (r9 == 0) goto L37
            com.ss.android.ugc.aweme.profile.model.User r0 = r9.getAuthor()
            if (r0 == 0) goto L38
            java.lang.String r3 = r0.getUid()
        L1d:
            com.ss.android.ugc.aweme.profile.model.User r0 = r9.getAuthor()
            if (r0 == 0) goto L3c
            java.lang.String r2 = r0.getSecUid()
        L27:
            if (r3 == 0) goto L2f
            int r0 = r3.length()
            if (r0 != 0) goto L3e
        L2f:
            if (r2 == 0) goto L37
            int r0 = r2.length()
            if (r0 != 0) goto L3e
        L37:
            return r6
        L38:
            r3 = r1
            if (r9 == 0) goto L3c
            goto L1d
        L3c:
            r2 = r1
            goto L27
        L3e:
            java.lang.String r0 = "profile_split_container_comment"
            boolean r0 = r5.LJIILL(r8, r0)
            if (r0 != 0) goto L4f
            java.lang.String r0 = "profile_split_container_desc"
            boolean r0 = r5.LJIILL(r8, r0)
            if (r0 != 0) goto L4f
            return r6
        L4f:
            X.1Dfl r0 = X.C21600419Yp.LIZ(r8)
            if (r0 == 0) goto L59
            androidx.fragment.app.Fragment r1 = r0.X()
        L59:
            boolean r0 = r1 instanceof X.InterfaceC19384410lr
            if (r0 == 0) goto L68
            X.10lr r1 = (X.InterfaceC19384410lr) r1
            if (r1 == 0) goto L68
            boolean r0 = r1.qr(r3, r2)
            if (r0 != r4) goto L68
            r6 = 1
        L68:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.user_profile.PadProfileSplitServiceImpl.LJII(androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }
}
