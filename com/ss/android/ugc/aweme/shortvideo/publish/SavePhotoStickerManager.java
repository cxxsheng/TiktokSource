package com.ss.android.ugc.aweme.shortvideo.publish;

import X.C0GUX;
import X.C1394690mHw;
import X.C420510GUc;
import X.C420520GUd;
import X.InterfaceC420490GUa;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.bytedance.common.utility.Lists;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.permission.AdoptStoragePermissionAboveR;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS24S0500000_9;
import kotlin.jvm.internal.ALambdaS3S2210000_29;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes2.dex */
public final class SavePhotoStickerManager {
    public final Context LIZ;
    public final InterfaceC420490GUa LIZIZ;
    public final C1394690mHw LIZJ;
    public final Lazy LIZLLL;
    public String LJ;

    public final void LIZ(AwemeDraft awemeDraft) {
        ArrayList<TimeSpeedModelExtension> arrayList;
        if (awemeDraft != null && awemeDraft.LLIIIZ() == 0) {
            if (TextUtils.isEmpty(awemeDraft.LLILII())) {
                MultiEditVideoStatusRecordData multiEditVideoStatusRecordDataLJJLJLI = awemeDraft.LJJLJLI();
                if (multiEditVideoStatusRecordDataLJJLJLI != null) {
                    arrayList = multiEditVideoStatusRecordDataLJJLJLI.editCutSegments;
                } else {
                    arrayList = null;
                }
                if (Lists.isEmpty(arrayList)) {
                    return;
                }
            }
            if (!TargetSdkAdaptKt.needAdaptToTarget33() && !AdoptStoragePermissionAboveR.LIZ() && !CreativePermissionManager.LJFF(16, this.LIZ)) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new SavePhotoStickerManager$process$1(awemeDraft, this, null), 3, null);
        }
    }

    public SavePhotoStickerManager(Context context, C0GUX resultProcessor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(resultProcessor, "resultProcessor");
        this.LIZ = context;
        this.LIZIZ = resultProcessor;
        this.LIZJ = new C1394690mHw(context);
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 234));
    }

    public final void LIZIZ(List<C420510GUc> list, AtomicInteger atomicInteger, ArrayList<C420510GUc> arrayList) {
        int i = atomicInteger.get();
        if (i >= list.size()) {
            if (!arrayList.isEmpty()) {
                C420520GUd.LIZJ(this.LJ);
            }
            this.LIZIZ.onResult(arrayList);
            return;
        }
        C420510GUc c420510GUc = list.get(i);
        ALambdaS24S0500000_9 aLambdaS24S0500000_9 = new ALambdaS24S0500000_9((ArrayList) arrayList, (ArrayList<C420510GUc>) c420510GUc, (C420510GUc) atomicInteger, (AtomicInteger) this, (SavePhotoStickerManager) list, (List<C420510GUc>) 1);
        C1394690mHw c1394690mHw = this.LIZJ;
        String srcPath = c420510GUc.LIZ;
        String str = c420510GUc.LIZIZ;
        String content = (String) this.LIZLLL.getValue();
        boolean z = c420510GUc.LIZLLL;
        ALambdaS482S0200000_9 aLambdaS482S0200000_9 = new ALambdaS482S0200000_9((Function1) aLambdaS24S0500000_9, (Function1<? super Boolean, Unit>) c420510GUc, (C420510GUc) 100);
        c1394690mHw.getClass();
        Intrinsics.checkNotNullParameter(srcPath, "srcPath");
        Intrinsics.checkNotNullParameter(content, "content");
        C1394690mHw.LIZ(srcPath, new ALambdaS3S2210000_29((Function1) aLambdaS482S0200000_9, (Function1<? super Bitmap, Unit>) c1394690mHw, (C1394690mHw) z, (boolean) content, str, (String) 2));
    }
}
