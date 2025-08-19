package com.ss.android.ugc.aweme.wavepublish.normal;

import X.AbstractC745160T4t;
import X.C0T42;
import X.C0T6I;
import X.C0T6K;
import X.C0T6L;
import X.C0T6T;
import X.C0T85;
import X.C0TQH;
import X.C2268221DjV;
import X.C744950T3y;
import X.C745140T4r;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.wave.core.WaveException;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import com.ss.android.ugc.aweme.wavepublish.PublishNodeTag;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS137S0400000_18;
import kotlin.jvm.internal.ALambdaS53S0500000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CreationXBizMixedMaterialsMonitor extends C0T6T {
    public final String LJ;
    public C745140T4r LJFF;
    public PublishModel LJI;
    public C744950T3y LJII;
    public C0T6I LJIIIIZZ;

    @Override // X.C0T6T
    public final void LIZIZ(Object sourceTag, AbstractC745160T4t cause, int i, int i2) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(cause, "cause");
    }

    @Override // X.C0T6T
    public final void LIZJ(Object sourceTag, WaveException error, int i, int i2) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(error, "error");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreationXBizMixedMaterialsMonitor(String netTag) {
        super(null, null, 3);
        Intrinsics.checkNotNullParameter(netTag, "netTag");
        this.LJ = netTag;
    }

    @Override // X.C0T6T
    public final void LIZLLL(Object sourceTag, C0T42 args) {
        Object objCreateFailure;
        C0TQH c0tqh;
        Object next;
        Object next2;
        Object next3;
        Object next4;
        CreationData creationData;
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            Iterator<T> it = args.LIZ.iterator();
            while (true) {
                c0tqh = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next == null || (next instanceof C745140T4r)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof C745140T4r)) {
                next = null;
            }
            this.LJFF = (C745140T4r) next;
            Iterator<T> it2 = args.LIZ.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (next2 == null || (next2 instanceof PublishModel)) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            if (!(next2 instanceof PublishModel)) {
                next2 = null;
            }
            this.LJI = (PublishModel) next2;
            Iterator<T> it3 = args.LIZ.iterator();
            while (true) {
                if (it3.hasNext()) {
                    next3 = it3.next();
                    if (next3 == null || (next3 instanceof C744950T3y)) {
                        break;
                    }
                } else {
                    next3 = null;
                    break;
                }
            }
            if (!(next3 instanceof C744950T3y)) {
                next3 = null;
            }
            this.LJII = (C744950T3y) next3;
            Iterator<T> it4 = args.LIZ.iterator();
            while (true) {
                if (it4.hasNext()) {
                    next4 = it4.next();
                    if (next4 == null || (next4 instanceof C0T6I)) {
                        break;
                    }
                } else {
                    next4 = null;
                    break;
                }
            }
            if (!(next4 instanceof C0T6I)) {
                next4 = null;
            }
            this.LJIIIIZZ = (C0T6I) next4;
            PublishModel publishModel = this.LJI;
            Intrinsics.checkNotNull(publishModel);
            C744950T3y c744950T3y = this.LJII;
            if (c744950T3y != null) {
                creationData = c744950T3y.LIZ;
            } else {
                creationData = null;
            }
            Intrinsics.checkNotNull(creationData);
            C0T6I c0t6i = this.LJIIIIZZ;
            if (c0t6i != null) {
                c0tqh = c0t6i.LIZ;
            }
            Intrinsics.checkNotNull(c0tqh);
            if (Intrinsics.areEqual(sourceTag, this.LJ)) {
                C2268221DjV.LIZ().LJIJ();
                CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS137S0400000_18(creationData, this, c0tqh, publishModel, 4));
            } else if (sourceTag == PublishNodeTag.CREATE_AWEME) {
                C2268221DjV.LIZ().LJIJ();
                CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS137S0400000_18(creationData, this, c0tqh, publishModel, 5));
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.wa.nor.CreationXBizMixedMaterialsMonitor", "ost", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
    }

    @Override // X.C0T6T
    public final void LJ(int i, int i2, Object sourceTag, Object obj, boolean z) {
        Object objCreateFailure;
        CreationData creationData;
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        try {
            PublishModel publishModel = this.LJI;
            Intrinsics.checkNotNull(publishModel);
            C744950T3y c744950T3y = this.LJII;
            C0TQH c0tqh = null;
            if (c744950T3y != null) {
                creationData = c744950T3y.LIZ;
            } else {
                creationData = null;
            }
            Intrinsics.checkNotNull(creationData);
            C0T6I c0t6i = this.LJIIIIZZ;
            if (c0t6i != null) {
                c0tqh = c0t6i.LIZ;
            }
            Intrinsics.checkNotNull(c0tqh);
            if (sourceTag != PublishNodeTag.PRE_UPLOAD_VIDEO_COMPILE_TASK && sourceTag != PublishNodeTag.PRE_UPLOAD_IMAGE_COMPILE_TASK && sourceTag != PublishNodeTag.PRE_UPLOAD_LOW_VERSION_COMPILE_TASK && sourceTag != PublishNodeTag.NORMAL_VIDEO_COMPILE_TASK && sourceTag != PublishNodeTag.NORMAL_IMAGE_COMPILE_TASK && sourceTag != PublishNodeTag.NORMAL_LOW_VERSION_COMPILE_TASK) {
                if (sourceTag != PublishNodeTag.PRE_UPLOAD_VIDEO_UPLOAD_TASK && sourceTag != PublishNodeTag.PRE_UPLOAD_IMAGE_UPLOAD_TASK && sourceTag != PublishNodeTag.PRE_UPLOAD_LOW_VERSION_UPLOAD_TASK && sourceTag != PublishNodeTag.NORMAL_VIDEO_UPLOAD_TASK && sourceTag != PublishNodeTag.NORMAL_IMAGE_UPLOAD_TASK && sourceTag != PublishNodeTag.NORMAL_LOW_VERSION_UPLOAD_TASK) {
                    if (sourceTag == PublishNodeTag.CREATE_AWEME) {
                        C2268221DjV.LIZ().LJIJ();
                        CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS137S0400000_18(creationData, this, c0tqh, publishModel, 6));
                    }
                } else {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.infini.tasks.results.MixedMaterialsUploadResult");
                    List<C0T85<InfiniPackData, InfiniPackSyntheticData>> list = ((C0T6L) obj).LIZ;
                    if (!list.isEmpty()) {
                        C2268221DjV.LIZ().LJIJ();
                        CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS53S0500000_18(creationData, (CreationData) this, (CreationXBizMixedMaterialsMonitor) c0tqh, (C0TQH) publishModel, (PublishModel) list, (List<C0T85<InfiniPackData, InfiniPackSyntheticData>>) 7));
                    }
                }
            } else {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.infini.tasks.results.MixedMaterialsCompileResult");
                List<C0T85<InfiniPackData, InfiniPackSyntheticData>> list2 = ((C0T6K) obj).LIZ;
                if (!list2.isEmpty()) {
                    C2268221DjV.LIZ().LJIJ();
                    CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS53S0500000_18(creationData, (CreationData) this, (CreationXBizMixedMaterialsMonitor) c0tqh, (C0TQH) publishModel, (PublishModel) list2, (List<C0T85<InfiniPackData, InfiniPackSyntheticData>>) 6));
                }
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.wa.nor.CreationXBizMixedMaterialsMonitor", "osu", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
    }
}
