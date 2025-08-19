package com.ss.android.ugc.aweme.challenge.ui;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes13.dex */
public /* synthetic */ class ChallengeDetailFragment$performGotoRecord$result$6 extends FunctionReferenceImpl implements Function0<Boolean> {
    public ChallengeDetailFragment$performGotoRecord$result$6(Object obj) {
        super(0, obj, ChallengeDetailFragment.class, "enableCommerceChallengeOpenMvDetail", "enableCommerceChallengeOpenMvDetail()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        this.receiver.getClass();
        boolean booleanValue = true;
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("enable_commerce_challenge_open_mv_detail", true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cha2.ab.ena6", "ena", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return Boolean.valueOf(booleanValue);
    }
}
