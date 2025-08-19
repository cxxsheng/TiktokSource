package com.ss.android.ugc.aweme.usercenter.internal.sync;

import X.C373790EeM;
import X.C378690EmG;
import X.C379280EnD;
import X.C379300EnF;
import X.C379350EnK;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.usercenter.experiment.UCTablePrivacyEnableExperiment;
import com.ss.android.ugc.aweme.usercenter.experiment.UserCenterConfigDowngradeSettings;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UCCoroutineTools;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UserCenterUtils;
import com.ss.android.ugc.aweme.usercenter.model.RequestSource;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineName;

/* loaded from: classes54.dex */
public final class UCMultiSyncManager {
    public static C379300EnF LIZ = new C379300EnF("");
    public static final PublishSubject<Boolean> LIZIZ;

    static {
        PublishSubject<Boolean> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        LIZIZ = publishSubjectCreate;
    }

    public static boolean LIZ(C379280EnD config) {
        Intrinsics.checkNotNullParameter(config, "config");
        RequestSource requestSource = config.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("syncWithMultiSyncTask ");
        sb.append(requestSource);
        sb.append(" call");
        C379350EnK.LJFF(StringBuilderCache.release(sb));
        if (!UserCenterUtils.LIZ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(requestSource);
            sb2.append(" skip, uc not enable");
            C379350EnK.LJFF(StringBuilderCache.release(sb2));
            return true;
        }
        UCTable.Companion.getClass();
        if (!(!((ArrayList) C378690EmG.LIZ()).isEmpty()) && !((Boolean) UCTablePrivacyEnableExperiment.LIZ.getValue()).booleanValue()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(requestSource);
            sb3.append(" skip, multi sync not enable");
            C379350EnK.LJFF(StringBuilderCache.release(sb3));
            return true;
        }
        if (Intrinsics.areEqual(LIZ.LIZ, AccountProxyService.userService().getCurUserId())) {
            if (config.LIZJ && LIZ.LIZLLL) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(requestSource);
                sb4.append(", before sync, because multi isUpdating");
                C379350EnK.LJFF(StringBuilderCache.release(sb4));
                return true;
            }
            if (config.LIZIZ) {
                C379300EnF c379300EnF = LIZ;
                long j = c379300EnF.LIZJ;
                long j2 = c379300EnF.LIZIZ;
                if (j >= j2) {
                    j = j2;
                }
                if (j > 0 && SystemClock.elapsedRealtime() - j < UserCenterConfigDowngradeSettings.LIZ().LJFF()) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(requestSource);
                    sb5.append(", before sync, skip because multi too frequent");
                    C379350EnK.LJFF(StringBuilderCache.release(sb5));
                    return false;
                }
            }
        } else {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(requestSource);
            sb6.append(", before sync, uid change:");
            sb6.append(LIZ.LIZ);
            sb6.append(" -> ");
            sb6.append(AccountProxyService.userService().getCurUserId());
            C379350EnK.LJFF(StringBuilderCache.release(sb6));
        }
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        C379300EnF c379300EnF2 = new C379300EnF(curUserId);
        LIZ = c379300EnF2;
        c379300EnF2.LIZIZ = SystemClock.elapsedRealtime();
        LIZ.LIZLLL = true;
        UCDataMultiSyncTask uCDataMultiSyncTask = new UCDataMultiSyncTask(requestSource);
        uCDataMultiSyncTask.LIZIZ = new ALambdaS892S0100000_8(requestSource, 403);
        BuildersKt__Builders_commonKt.launch$default(UCCoroutineTools.LIZ(), new CoroutineName("uc_sync_msg").plus(new C373790EeM(CoroutineExceptionHandler.Key, uCDataMultiSyncTask)), null, new UCDataMultiSyncTask$sync$2(uCDataMultiSyncTask, null), 2, null);
        return true;
    }
}
