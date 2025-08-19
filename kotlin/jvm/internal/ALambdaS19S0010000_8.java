package kotlin.jvm.internal;

import X.C0HQ8;
import X.C19362310iI;
import X.C381700Er7;
import X.C381980ErZ;
import X.InterfaceC381890ErQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.friends.friendlist.FamiliarUserList;
import com.ss.android.ugc.aweme.socialrelation.utils.SRUtils;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes54.dex */
public class ALambdaS19S0010000_8 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S0010000_8(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS19S0010000_8 aLambdaS19S0010000_8, Object obj) {
        FamiliarUserList familiarUserList = (FamiliarUserList) obj;
        if (aLambdaS19S0010000_8.z0) {
            InterfaceC381890ErQ interfaceC381890ErQLJIIIZ = C381700Er7.LIZIZ.LJIIIZ();
            if (interfaceC381890ErQLJIIIZ.LJFF()) {
                List<String> listLJJLIIIJLLLLLLLZ = familiarUserList.LJJLIIIJLLLLLLLZ();
                if (listLJJLIIIJLLLLLLLZ == null) {
                    listLJJLIIIJLLLLLLLZ = CollectionsKt__CollectionsKt.emptyList();
                }
                List<String> listLJJLIIIJLJLI = familiarUserList.LJJLIIIJLJLI();
                if (listLJJLIIIJLJLI == null) {
                    listLJJLIIIJLJLI = CollectionsKt__CollectionsKt.emptyList();
                }
                interfaceC381890ErQLJIIIZ.LJII(listLJJLIIIJLLLLLLLZ, listLJJLIIIJLJLI);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS19S0010000_8 aLambdaS19S0010000_8, Object obj) {
        Object objCreateFailure;
        List<String> uids = ((FamiliarUserList) obj).LJJLIIIJLLLLLLLZ();
        if (uids == null) {
            uids = CollectionsKt__CollectionsKt.emptyList();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMutualList api success, friendUidList: ");
        sb.append(SRUtils.LIZ(uids));
        RelationLog.i("friend_list_log", StringBuilderCache.release(sb));
        C381980ErZ c381980ErZ = C381980ErZ.LIZIZ;
        c381980ErZ.getClass();
        Intrinsics.checkNotNullParameter(uids, "uids");
        File fileLJIIL = C19362310iI.LIZIZ.LJIIL(c381980ErZ.LIZ);
        Throwable th = null;
        if (fileLJIIL != null) {
            C0HQ8.LJFF(fileLJIIL);
            try {
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(fileLJIIL));
                try {
                    outputStreamWriter.write(CollectionsKt___CollectionsKt.joinToString$default(uids, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                    CloseableKt.closeFinally(outputStreamWriter, null);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } finally {
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.rel1.fo.lis.IdListFileCache", "saidlisy", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("saveIdList ");
                sb2.append("api getMutualList");
                sb2.append(", success,");
                sb2.append(SRUtils.LIZ(uids));
                String strRelease = StringBuilderCache.release(sb2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(c381980ErZ.LIZ);
                sb3.append(", ");
                sb3.append(strRelease);
                RelationLog.i("relation_id_cache", StringBuilderCache.release(sb3));
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("saveIdList, ");
                sb4.append("api getMutualList");
                sb4.append(", failed,");
                sb4.append(SRUtils.LIZ(uids));
                String strRelease2 = StringBuilderCache.release(sb4);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(c381980ErZ.LIZ);
                sb5.append(", ");
                sb5.append(strRelease2);
                RelationLog.i("relation_id_cache", StringBuilderCache.release(sb5));
            }
        }
        if (aLambdaS19S0010000_8.z0) {
            InterfaceC381890ErQ interfaceC381890ErQLJIIIZ = C381700Er7.LIZIZ.LJIIIZ();
            if (interfaceC381890ErQLJIIIZ.LJIIJ()) {
                interfaceC381890ErQLJIIIZ.LJIIIZ(uids);
            }
        }
        return Unit.INSTANCE;
    }
}
