package com.ss.android.ugc.gamora.editor.v2.sticker.commerce;

import X.C701360RWh;
import X.C701690RXo;
import X.C739390Ssg;
import X.InterfaceC733940Sjt;
import X.InterfaceC737660Spt;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVNationalTask;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditPageCommerceHelperKt {
    public static final boolean LIZJ(IEditDataDelegate editData) {
        boolean z;
        String strLJIIJJI;
        boolean zAreEqual;
        ChallengeCenter challengeCenterLJJIIZ;
        ArrayList<AVChallenge> nonRedundantChallenges;
        AVChallenge next;
        List<String> stickerIds;
        Object objFirstOrNull;
        List<String> mvIds;
        Intrinsics.checkNotNullParameter(editData, "editData");
        AVNationalTask aVNationalTask = C701690RXo.LJ().LIZLLL;
        if (aVNationalTask != null && (mvIds = aVNationalTask.getMvIds()) != null && (!mvIds.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC733940Sjt interfaceC733940SjtLJLJLLL = editData.LJLJLLL();
        String strLJIIJJI2 = null;
        if (interfaceC733940SjtLJLJLLL != null) {
            strLJIIJJI = interfaceC733940SjtLJLJLLL.LJIIJJI();
        } else {
            strLJIIJJI = null;
        }
        AVNationalTask aVNationalTask2 = C701690RXo.LJ().LIZLLL;
        if (aVNationalTask2 != null && (stickerIds = aVNationalTask2.getStickerIds()) != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) stickerIds)) != null) {
            zAreEqual = Intrinsics.areEqual(objFirstOrNull, strLJIIJJI);
        } else {
            zAreEqual = false;
        }
        if (!z && !zAreEqual) {
            InterfaceC737660Spt interfaceC737660SptLJLJL = editData.LJLJL();
            if (interfaceC737660SptLJLJL == null || (challengeCenterLJJIIZ = interfaceC737660SptLJLJL.LJJIIZ()) == null || (nonRedundantChallenges = challengeCenterLJJIIZ.getNonRedundantChallenges()) == null) {
                return false;
            }
            Iterator<AVChallenge> it = nonRedundantChallenges.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next.isCommerce) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AVChallenge aVChallenge = next;
            if (aVChallenge == null) {
                return false;
            }
            String str = aVChallenge.mvId;
            if (str == null || str.length() == 0) {
                String str2 = aVChallenge.stickerId;
                if (str2 == null || str2.length() == 0) {
                    return false;
                }
                String str3 = aVChallenge.stickerId;
                InterfaceC733940Sjt interfaceC733940SjtLJLJLLL2 = editData.LJLJLLL();
                if (interfaceC733940SjtLJLJLLL2 != null) {
                    strLJIIJJI2 = interfaceC733940SjtLJLJLLL2.LJIIJJI();
                }
                if (!Intrinsics.areEqual(str3, strLJIIJJI2)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final void LIZIZ(FragmentActivity activity, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C701360RWh c701360RWh = C701690RXo.LJ().LJFF;
        if (c701360RWh != null && !c701360RWh.LJIIIIZZ && Intrinsics.areEqual(str, c701360RWh.LJII)) {
            CreativeStyleToastFactory.LIZJ(activity, C739390Ssg.LIZJ(R.string.__res_0x7f116149));
            CreativeMonitorExperiment.LJII("show_task_activity_warn_toast", new ALambdaS902S0100000_18(c701360RWh, 958));
            c701360RWh.LJIIIIZZ = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(com.bytedance.objectcontainer.ObjectContainer r75, androidx.fragment.app.FragmentActivity r76) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.v2.sticker.commerce.EditPageCommerceHelperKt.LIZ(com.bytedance.objectcontainer.ObjectContainer, androidx.fragment.app.FragmentActivity):void");
    }
}
