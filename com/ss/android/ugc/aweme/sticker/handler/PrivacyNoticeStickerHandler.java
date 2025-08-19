package com.ss.android.ugc.aweme.sticker.handler;

import X.C0RQ2;
import X.C2268221DjV;
import X.C699860RQn;
import X.C700330RSi;
import X.InterfaceC1826950xX8;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bytekn.foundation.logger.Log;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class PrivacyNoticeStickerHandler extends C0RQ2 implements ByteXGenericLifecycleObserver {
    public final InterfaceC1826950xX8 b;
    public final Context c;
    public Effect d;
    public final Lazy e;

    @Override // X.C0RQ2
    public final void LJ() {
        this.d = null;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final boolean LJIIIIZZ() {
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        Keva keva = (Keva) this.e.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show_notice_");
        sb.append(currentUserID);
        return keva.getBoolean(StringBuilderCache.release(sb), false);
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        boolean zLJIIZILJ;
        Intrinsics.checkNotNullParameter(session, "session");
        this.d = session.LIZ;
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isNeedNoticeSticker:");
        Effect effect = this.d;
        if (effect != null && !TextUtils.isEmpty(effect.getLabels())) {
            zLJIIZILJ = C699860RQn.LJIIZILJ(effect.getLabels(), "3334");
        } else {
            zLJIIZILJ = false;
        }
        sb.append(zLJIIZILJ);
        log.d("StickerPrivacyNotice", StringBuilderCache.release(sb));
        Effect effect2 = this.d;
        if (effect2 == null || TextUtils.isEmpty(effect2.getLabels())) {
            return false;
        }
        return C699860RQn.LJIIZILJ(effect2.getLabels(), "3334");
    }

    public PrivacyNoticeStickerHandler(InterfaceC1826950xX8 baseMobParamsDelegate, Context context) {
        Intrinsics.checkNotNullParameter(baseMobParamsDelegate, "baseMobParamsDelegate");
        this.b = baseMobParamsDelegate;
        this.c = context;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(663));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00e4  */
    @Override // X.C0RQ2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse r14, X.C700330RSi r15) {
        /*
            r13 = this;
            java.lang.String r0 = "result"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r0 = "session"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r15.LIZ
            r13.d = r0
            bytekn.foundation.logger.Log r3 = bytekn.foundation.logger.Log.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "has showed notice: "
            r1.append(r0)
            boolean r0 = r13.LJIIIIZZ()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r2 = "StickerPrivacyNotice"
            r3.d(r2, r0)
            com.ss.android.ugc.effectmanager.effect.model.Effect r1 = r13.d
            if (r1 == 0) goto Lda
            java.lang.String r0 = r1.getLabels()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lda
            java.lang.String r1 = r1.getLabels()
            java.lang.String r0 = "3334"
            boolean r0 = X.C699860RQn.LJIIZILJ(r1, r0)
            r6 = 1
            if (r0 == 0) goto Lda
            boolean r0 = r13.LJIIIIZZ()
            if (r0 != 0) goto Lda
            android.content.Context r5 = r13.c
            if (r5 == 0) goto L73
            X.0Qbc r4 = new X.0Qbc
            r4.<init>()
            r0 = 2131866985(0x7f11b569, float:1.9368E38)
            java.lang.String r1 = X.C739390Ssg.LIZJ(r0)
            X.0Qbd r0 = r4.LIZ
            r0.LIZ = r1
            X.0QXt r7 = new X.0QXt
            r8 = 48
            r9 = 0
            r11 = 4635048441494372352(0x4053000000000000, double:76.0)
            r7.<init>(r8, r9, r11)
            r4.LIZ(r7)
            X.0QkT r0 = com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZ(r5, r4)
            r0.show()
        L73:
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0JWy r0 = r0.getAccountService()
            java.lang.String r5 = r0.getCurrentUserID()
            kotlin.Lazy r0 = r13.e
            java.lang.Object r4 = r0.getValue()
            com.bytedance.keva.Keva r4 = (com.bytedance.keva.Keva) r4
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "show_notice_"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4.storeBoolean(r0, r6)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "userId:"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = ",setShowedNotice"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.d(r2, r0)
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r13.d
            boolean r0 = com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt.isGenericTemplate(r0)
            if (r0 == 0) goto Ldb
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r13.d
            if (r0 == 0) goto Le4
            com.ss.android.ugc.aweme.sticker.template.GenericTemplate r0 = com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt.toGenericTemplate(r0)
            if (r0 == 0) goto Le4
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r0.getGenericTemplateModel()
            if (r0 == 0) goto Le4
            java.lang.String r2 = r0.getTemplate_id()
        Lce:
            kotlin.jvm.internal.ALambdaS141S1100000_16 r1 = new kotlin.jvm.internal.ALambdaS141S1100000_16
            r0 = 44
            r1.<init>(r13, r2, r0)
            java.lang.String r0 = "toast_risk_upload_photo"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r1)
        Lda:
            return
        Ldb:
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r13.d
            if (r0 == 0) goto Le4
            java.lang.String r2 = r0.getEffectId()
            goto Lce
        Le4:
            r2 = 0
            goto Lce
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.handler.PrivacyNoticeStickerHandler.LJFF(com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse, X.0RSi):void");
    }
}
