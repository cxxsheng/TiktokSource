package com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal;

import X.C1461105h0;
import X.C1G59;
import X.C415850GCe;
import X.C429010GlE;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes2.dex */
public final class DraftBoxSaveLocalViewModel extends ViewModel {
    public final Mutex a = MutexKt.Mutex$default(false, 1, null);

    public static void Zk1(String str) {
        C1G59.LJIILIIL(C429010GlE.LIZIZ, str);
    }

    public static void Yk1(String str, String str2) {
        C429010GlE c429010GlE = C429010GlE.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" | ");
        sb.append(str2);
        C1G59.LIZJ(c429010GlE, StringBuilderCache.release(sb));
    }

    public final C1461105h0 bl1(FragmentActivity activity, List drafts, C415850GCe callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(drafts, "drafts");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ArrayList arrayList = new ArrayList();
        C1461105h0 c1461105h0 = new C1461105h0();
        String str = c1461105h0.LIZ;
        FlowKt.launchIn(FlowKt.onCompletion(FlowKt.onEach(FlowKt.flow(new DraftBoxSaveLocalViewModel$saveLocal$1(this, callback, drafts, str, c1461105h0, activity, null)), new DraftBoxSaveLocalViewModel$saveLocal$2(arrayList, this, str, callback, drafts, null)), new DraftBoxSaveLocalViewModel$saveLocal$3(drafts, arrayList, this, str, callback, null)), CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()));
        return c1461105h0;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object al1(android.content.Context r17, com.ss.android.ugc.aweme.draft.model.AwemeDraft r18, kotlin.coroutines.Continuation<? super X.C0GC9> r19) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal.DraftBoxSaveLocalViewModel.al1(android.content.Context, com.ss.android.ugc.aweme.draft.model.AwemeDraft, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0426 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x05d0  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x05d5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x062a  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x062f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0630  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0692  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0697  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x06cf  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x06d7  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x06d9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0105  */
    /* JADX WARN: Type inference failed for: r13v51, types: [com.ss.android.ugc.aweme.shortvideo.savelocal.SaveLocalPermissionCheckerApi] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v16, types: [com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18, types: [com.ss.android.ugc.aweme.shortvideo.infini.CreationData, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal.DraftBoxSaveLocalViewModel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v14, types: [com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal.DraftBoxSaveLocalViewModel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v5, types: [android.content.Context] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object cl1(androidx.fragment.app.FragmentActivity r31, int r32, com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft r33, kotlin.coroutines.Continuation<? super X.C0GCI> r34) {
        /*
            Method dump skipped, instructions count: 1774
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal.DraftBoxSaveLocalViewModel.cl1(androidx.fragment.app.FragmentActivity, int, com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
