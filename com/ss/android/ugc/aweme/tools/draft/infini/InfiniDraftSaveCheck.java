package com.ss.android.ugc.aweme.tools.draft.infini;

import X.C0TWM;
import X.C0TWN;
import X.C0TWO;
import X.C0TWP;
import X.C0TWQ;
import X.C0TWR;
import X.C0TWV;
import X.C715310Ruw;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.draft.repository.DraftCopyException;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.tools.utils.FileUtils;
import kotlin.jvm.internal.ALambdaS146S1200000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class InfiniDraftSaveCheck {
    public static final /* synthetic */ int LIZ = 0;

    public static final boolean LIZ(String str, String str2) {
        if (str == null || str.length() <= 0 || !FileUtils.LIZJ(str) || (str2 != null && str2.length() != 0 && C0TWR.LIZ("pre_copy_check", str, str2))) {
            return true;
        }
        return false;
    }

    public static C0TWM LIZJ(InfiniClipOriginalData infiniClipOriginalData, String str, int i) {
        C0TWM c0twm = new C0TWM(C0TWV.LIZ, new C0TWN(infiniClipOriginalData.getOriginResourcePath(), infiniClipOriginalData.getDraftDirFilePath(), null, 12));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniDraftSaveCheck [copyVideo]: origin ");
        sb.append(infiniClipOriginalData.getOriginResourcePath());
        sb.append("  draft: ");
        sb.append(infiniClipOriginalData.getDraftDirFilePath());
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        C0TWR.LJ(str, c0twm, i);
        return c0twm;
    }

    public static C0TWM LIZIZ(int i, String str, String str2, String str3) {
        C0TWM c0twm = new C0TWM(C0TWV.LIZ, new C0TWN(str, str2, null, 12));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniDraftSaveCheck [copyCutSameAV]: origin ");
        sb.append(str);
        sb.append("  draft: ");
        sb.append(str2);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        C0TWR.LJ(str3, c0twm, i);
        return c0twm;
    }

    public static void LJFF(String str, InfiniPackData infiniPackData, InfiniClipOriginalData infiniClipOriginalData, C0TWM c0twm) throws DraftCopyException {
        if (Intrinsics.areEqual(c0twm.LIZ, C0TWQ.LIZ)) {
            String str2 = c0twm.LIZIZ.LIZJ;
            if (str2 == null) {
                str2 = "";
            }
            infiniClipOriginalData.updateFilePath(str, str2);
            C0TWN c0twn = c0twm.LIZIZ;
            String nleString = infiniPackData.getNleString();
            if (nleString == null) {
                nleString = "";
            }
            C715310Ruw.LJ("", new ALambdaS146S1200000_17(nleString, infiniPackData, c0twn, 6));
            return;
        }
        C0TWP c0twp = c0twm.LIZ;
        if (!(c0twp instanceof C0TWO)) {
            return;
        }
        Intrinsics.checkNotNull(c0twp, "null cannot be cast to non-null type com.ss.android.ugc.aweme.arrow.model.ArrowStatus.Failed");
        throw ((C0TWO) c0twp).LIZ;
    }

    public static void LIZLLL(InfiniPackData infiniPackData, InfiniClipOriginalData infiniClipOriginalData, String str, int i) throws DraftCopyException {
        boolean z;
        if (AwemeDraftExtension.LJIJ(i)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("InfiniDraftSaveCheck [doCopyAndReplacePath]:clip.originResourcePath in draft: ");
            sb.append(infiniClipOriginalData.getOriginResourcePath());
            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
            if (infiniClipOriginalData.getOriginResourcePath().length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z && !StringsKt__StringsKt.contains$default((CharSequence) infiniClipOriginalData.getOriginResourcePath(), (CharSequence) str, false, 2, (Object) null)) {
                LJFF(str, infiniPackData, infiniClipOriginalData, LIZJ(infiniClipOriginalData, str, i));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("InfiniDraftSaveCheck [doCopyAndReplacePath]:clip.originSoundPath in draft: ");
            sb2.append(infiniClipOriginalData.getOriginSoundPath());
            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
            String originSoundPath = infiniClipOriginalData.getOriginSoundPath();
            if (originSoundPath != null && originSoundPath.length() != 0) {
                String originSoundPath2 = infiniClipOriginalData.getOriginSoundPath();
                Intrinsics.checkNotNull(originSoundPath2);
                if (!StringsKt__StringsKt.contains$default((CharSequence) originSoundPath2, (CharSequence) str, false, 2, (Object) null)) {
                    C0TWM c0twm = new C0TWM(C0TWV.LIZ, new C0TWN(infiniClipOriginalData.getOriginSoundPath(), infiniClipOriginalData.getDraftSoundPath(), null, 12));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("InfiniDraftSaveCheck [copyVideo]: origin ");
                    sb3.append(infiniClipOriginalData.getOriginSoundPath());
                    sb3.append("  draft: ");
                    sb3.append(infiniClipOriginalData.getDraftSoundPath());
                    DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb3));
                    C0TWR.LJ(str, c0twm, i);
                    if (Intrinsics.areEqual(c0twm.LIZ, C0TWQ.LIZ)) {
                        String str2 = c0twm.LIZIZ.LIZJ;
                        if (str2 == null) {
                            str2 = "";
                        }
                        infiniClipOriginalData.updateSoundFilePath(str2);
                        C0TWN c0twn = c0twm.LIZIZ;
                        String nleString = infiniPackData.getNleString();
                        if (nleString == null) {
                            nleString = "";
                        }
                        C715310Ruw.LJ("", new ALambdaS146S1200000_17(nleString, infiniPackData, c0twn, 4));
                        return;
                    }
                    C0TWP c0twp = c0twm.LIZ;
                    if (!(c0twp instanceof C0TWO)) {
                        return;
                    }
                    Intrinsics.checkNotNull(c0twp, "null cannot be cast to non-null type com.ss.android.ugc.aweme.arrow.model.ArrowStatus.Failed");
                    throw ((C0TWO) c0twp).LIZ;
                }
                return;
            }
            return;
        }
        LJFF(str, infiniPackData, infiniClipOriginalData, LIZJ(infiniClipOriginalData, str, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x026f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LJ(java.lang.String r27, com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r28, com.ss.android.ugc.aweme.shortvideo.infini.CreationData r29, com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r30) {
        /*
            Method dump skipped, instructions count: 1844
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.infini.InfiniDraftSaveCheck.LJ(java.lang.String, com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData, com.ss.android.ugc.aweme.shortvideo.infini.CreationData, com.ss.android.ugc.aweme.draft.model.DraftSaveFrom):kotlin.Pair");
    }
}
