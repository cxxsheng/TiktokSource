package com.ss.android.ugc.aweme.tools.infini.imagetemplate.utils;

import X.C1120920fAN;
import X.C1G59;
import X.C2268221DjV;
import X.C2276561Dwx;
import X.C760580Tll;
import X.C760850TmC;
import X.InterfaceC741680SwN;
import X.InterfaceC753170TZo;
import X.InterfaceC756950Tfu;
import Y.AConsumerS105S0100000_18;
import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewFrameConfig;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.io.File;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS194S1100000_18;
import kotlin.jvm.internal.ALambdaS46S0100100_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniProductPackCoverTask {
    public final Context LIZ;
    public final InterfaceC756950Tfu LIZIZ;
    public final InterfaceC741680SwN LIZJ;
    public final Function0<Unit> LIZLLL;
    public final CreationData LJ;

    public final void LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1G59.LJIILIIL(ToolsLogBusiness.InfiniFramework.LIZIZ, "InfiniProductSingleCoverTask: start ");
        InterfaceC741680SwN interfaceC741680SwN = this.LIZJ;
        if (C760580Tll.LJII(interfaceC741680SwN)) {
            C760850TmC.LIZIZ.LIZ(this.LIZIZ.LJJIJLIJ().indexOf(interfaceC741680SwN), this.LIZ, interfaceC741680SwN, PreviewFrameConfig.TaskFrom.PIXEL_TEMPLATE, C2276561Dwx.LIZJ(CreationReviewerExtKt.LLLZ(this.LJ))).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS46S0100100_18(this, jCurrentTimeMillis, 14), 66), new AConsumerS105S0100000_18((Function1) new ALambdaS46S0100100_18(this, jCurrentTimeMillis, 15), 66));
        } else {
            this.LIZLLL.invoke();
        }
    }

    public final void LIZIZ(int i, long j, Bitmap bitmap) {
        ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniProductSingleCoverTask: ");
        sb.append(bitmap);
        C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb));
        if (!C760580Tll.LJII(this.LIZJ)) {
            this.LIZLLL.invoke();
            return;
        }
        if (bitmap != null && !bitmap.isRecycled()) {
            StringBuilder sb2 = StringBuilderCache.get();
            InterfaceC753170TZo interfaceC753170TZoLJJIIJ = C2268221DjV.LIZ().LJJIIJ();
            String creationId = this.LJ.getEditContextModel().getCreationId();
            if (creationId == null) {
                creationId = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(creationId, "toString(...)");
            }
            sb2.append(interfaceC753170TZoLJJIIJ.LJII(creationId));
            sb2.append(UUID.randomUUID());
            String strRelease = StringBuilderCache.release(sb2);
            C1120920fAN.LIZLLL(60, Bitmap.CompressFormat.JPEG, bitmap, new File(strRelease));
            InfiniPackData data = this.LIZJ.getData();
            ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) data.getOriginDataList())).setDraftDirFilePath(strRelease);
            ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) data.getOriginDataList())).setOriginResourcePath(strRelease);
            C2268221DjV.LIZ().LJIJ();
            CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS194S1100000_18(this, strRelease, 15));
            this.LIZLLL.invoke();
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("InfiniProductSingleCoverTask: cost ");
        sb3.append(System.currentTimeMillis() - j);
        sb3.append(", scene: ");
        sb3.append(i);
        C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb3));
    }

    public InfiniProductPackCoverTask(Context context, InterfaceC756950Tfu infiniProject, InterfaceC741680SwN pack, Function0<Unit> success) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(infiniProject, "infiniProject");
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(success, "success");
        this.LIZ = context;
        this.LIZIZ = infiniProject;
        this.LIZJ = pack;
        this.LIZLLL = success;
        this.LJ = infiniProject.getCreationData();
    }
}
