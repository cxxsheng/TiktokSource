package kotlin.jvm.internal;

import X.C192P;
import X.C21326318Re;
import X.C2187341AcL;
import X.C2187421AcT;
import X.InterfaceC21506818zP;
import com.bytedance.ies.logic.model.api.response.ProfileNaviUserConfigAcquirerResponse;
import com.ss.android.downloadlib.utils.OpenAppUtils;
import com.ss.android.ugc.aweme.commercialize.pitaya.trigger.AdPTYTriggerManager;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes40.dex */
public class ALambdaS95S1000000_44 extends Lambda implements Function1 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS95S1000000_44 aLambdaS95S1000000_44, Object obj) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S1000000_44(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS95S1000000_44 aLambdaS95S1000000_44, Object obj) {
        OpenAppUtils.tryOpenByUrl(aLambdaS95S1000000_44.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS95S1000000_44 aLambdaS95S1000000_44, Object obj) {
        return Boolean.valueOf(Intrinsics.areEqual(((C21326318Re) obj).LIZIZ, aLambdaS95S1000000_44.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS95S1000000_44 aLambdaS95S1000000_44, Object obj) throws Exception {
        ProfileNaviUserConfigAcquirerResponse profileNaviUserConfigAcquirerResponse = (ProfileNaviUserConfigAcquirerResponse) obj;
        if (profileNaviUserConfigAcquirerResponse != null && profileNaviUserConfigAcquirerResponse.error_code == 0) {
            C2187421AcT c2187421AcT = C2187341AcL.LIZIZ;
            C2187341AcL.LJII(profileNaviUserConfigAcquirerResponse, aLambdaS95S1000000_44.s0);
            return Unit.INSTANCE;
        }
        throw new Exception("error_code not ok");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS95S1000000_44 aLambdaS95S1000000_44, Object obj) {
        InterfaceC21506818zP it = (InterfaceC21506818zP) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.getType(), aLambdaS95S1000000_44.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS95S1000000_44 aLambdaS95S1000000_44, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setCreationId(aLambdaS95S1000000_44.s0);
        bizData.setShootWay("playlist_content_upload_entrance");
        bizData.setEnterFrom("playlist_detail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS95S1000000_44 aLambdaS95S1000000_44, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        return Boolean.valueOf(LiveOuterService.LLLLLLIL().getLive().openLiveRecordBySchema(aLambdaS95S1000000_44.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS95S1000000_44 aLambdaS95S1000000_44, Object obj) {
        AtomicBoolean atomicBoolean;
        C192P c192p = (C192P) obj;
        if (c192p != null && c192p.LIZ && (atomicBoolean = (AtomicBoolean) ((ConcurrentHashMap) AdPTYTriggerManager.LIZ.getValue()).get(aLambdaS95S1000000_44.s0)) != null) {
            atomicBoolean.set(true);
        }
        return Unit.INSTANCE;
    }
}
