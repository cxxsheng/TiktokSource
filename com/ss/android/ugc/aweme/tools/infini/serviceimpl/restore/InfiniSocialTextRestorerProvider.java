package com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore;

import X.C0GJR;
import X.C0GJT;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.data.CreationModel;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.experiment.CreationModelExperiment;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.DraftRestorerFrom;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniEditActivity;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class InfiniSocialTextRestorerProvider implements IDraftRestorerProvider {
    public static InfiniSocialTextRestorerProvider LIZJ() {
        return new InfiniSocialTextRestorerProvider();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider
    public final String scene() {
        return "InfiniSocialTextRestorerProvider";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider
    public final C0GJT LIZ(final C0GJR params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new C0GJT(params) { // from class: X.0TUZ
            @Override // X.C0GJT
            public final boolean LIZ() {
                return true;
            }

            @Override // X.C0GJT
            public final void LIZJ(CreationData creationData, DraftRestorerFrom from) {
                Intrinsics.checkNotNullParameter(from, "from");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(params);
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C0GJT
            public final void LIZIZ(CreationData creationData) {
                Log.INSTANCE.d("InfiniSocialTextRestorer", "processJump call");
                C0GJR c0gjr = this.LIZ;
                Context context = c0gjr.LIZ;
                AwemeDraft awemeDraft = c0gjr.LIZIZ;
                Intent intent = new Intent(context, (Class<?>) InfiniEditActivity.class);
                boolean z = context instanceof Activity;
                if (z) {
                    if (((Activity) context).isFinishing()) {
                        DraftMonitorLog.LJFF("contextInValid");
                        return;
                    }
                } else {
                    intent.addFlags(268435456);
                }
                if (creationData != null) {
                    if (CreationModelExperiment.LIZ()) {
                        C761870Tnq c761870TnqLIZ = C761880Tnr.LIZ();
                        String creationId = creationData.getEditContextModel().getCreationId();
                        if (creationId == null) {
                            creationId = C500380Jd3.LIZ();
                        }
                        CreationModel creationModelLIZ = c761870TnqLIZ.LIZ(creationId, C717890Rz6.LIZ);
                        creationModelLIZ.LIZIZ(InfiniComposer.class, null);
                        creationModelLIZ.LIZIZ(CreationData.class, creationData);
                        String creationId2 = creationData.getEditContextModel().getCreationId();
                        if (creationId2 == null) {
                            creationId2 = C500380Jd3.LIZ();
                        }
                        intent.putExtra("creation_model_creation_id", creationId2);
                        if (z) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult((Activity) context, intent, 12350);
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                        }
                        Lazy lazy = DraftMonitorLog.LJ;
                        String strLJJIII = awemeDraft.LJJIII();
                        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getCreationId(...)");
                        DraftMonitorLog.LJFF(strLJJIII);
                        if (!z) {
                            return;
                        }
                    } else {
                        intent.putExtra("creation_id", creationData.getEditContextModel().getCreationId());
                        intent.putExtra("creation_data", (Parcelable) creationData);
                        Lazy lazy2 = DraftMonitorLog.LJ;
                        String strLJJIII2 = awemeDraft.LJJIII();
                        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getCreationId(...)");
                        DraftMonitorLog.LJFF(strLJJIII2);
                        if (z) {
                            if (EnableLargeTransaction.LIZ()) {
                                LargeTransaction.LIZ.getClass();
                                LargeTransaction.LJIIJ(12350, (Activity) context, intent, false);
                            } else {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult((Activity) context, intent, 12350);
                            }
                        } else if (EnableLargeTransaction.LIZ()) {
                            LargeTransaction.LIZ.getClass();
                            LargeTransaction.LJIIIIZZ(context, intent, false);
                            return;
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                            return;
                        }
                    }
                    ((Activity) context).overridePendingTransition(0, 0);
                    return;
                }
                DraftMonitorLog.LJFF("creationDataIsNull");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider
    public final boolean LIZIZ(C0GJR params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LIZIZ.LLJILLL() && params.LIZJ.getRestoreFrom().getEditDraftFrom() == 22) {
            return true;
        }
        return false;
    }
}
