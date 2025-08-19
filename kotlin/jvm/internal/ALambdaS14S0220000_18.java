package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.jvm.functions.Function0;

/* loaded from: classes11.dex */
public class ALambdaS14S0220000_18 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS14S0220000_18 r1) {
        /*
            java.lang.Object r0 = r1.l0
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r0 = (com.ss.android.ugc.aweme.draft.model.AwemeDraft) r0
            boolean r0 = r0.LLJJIJIIJIL()
            if (r0 == 0) goto L3e
            java.lang.Object r0 = r1.l0
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r0 = (com.ss.android.ugc.aweme.draft.model.AwemeDraft) r0
            boolean r0 = com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension.LJIILLIIL(r0)
            if (r0 != 0) goto L18
            boolean r0 = r1.z2
            if (r0 == 0) goto L3e
        L18:
            boolean r0 = r1.z3
            if (r0 != 0) goto L3e
            java.lang.Object r0 = r1.l1
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = (com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel) r0
            if (r0 == 0) goto L3c
            com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData r0 = r0.canvasVideoData
            if (r0 == 0) goto L3c
            com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra r0 = r0.getExtra()
            if (r0 == 0) goto L3c
            java.lang.String r0 = r0.getCustomLayout()
        L30:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L3e
            r0 = 1
        L37:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L3c:
            r0 = 0
            goto L30
        L3e:
            r0 = 0
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS14S0220000_18.invoke$0(kotlin.jvm.internal.ALambdaS14S0220000_18):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS14S0220000_18 aLambdaS14S0220000_18) {
        VideoPublishEditModel videoPublishEditModel;
        boolean z = false;
        if (((AwemeDraft) aLambdaS14S0220000_18.l0).LJJLIIIJLLLLLLLZ() == null && !aLambdaS14S0220000_18.z3 && !((AwemeDraft) aLambdaS14S0220000_18.l0).LLJILJIL() && !aLambdaS14S0220000_18.z2 && !((AwemeDraft) aLambdaS14S0220000_18.l0).LLJJL() && !((AwemeDraft) aLambdaS14S0220000_18.l0).LLILZ() && ((videoPublishEditModel = (VideoPublishEditModel) aLambdaS14S0220000_18.l1) == null || !VideoPublishEditModelExtKt.LJLIIL(videoPublishEditModel))) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS14S0220000_18(com.ss.android.ugc.aweme.draft.model.AwemeDraft r3, boolean r4, boolean r5, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r6, int r7) {
        /*
            r2 = this;
            r2.$t = r7
            if (r7 == 0) goto L12
            r1 = r2
            r1.l0 = r3
            r1.z3 = r4
            r1.z2 = r5
            r1.l1 = r6
            r0 = 0
        Le:
            r1.<init>(r0)
            return
        L12:
            r1 = r2
            r1.l0 = r3
            r1.z2 = r4
            r1.z3 = r5
            r1.l1 = r6
            r0 = 0
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS14S0220000_18.<init>(com.ss.android.ugc.aweme.draft.model.AwemeDraft, boolean, boolean, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel, int):void");
    }
}
