package kotlin.jvm.internal;

import X.C0FF8;
import X.C0UCW;
import X.C1849560y7b;
import X.C23641098a;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer;
import com.ss.android.ugc.aweme.im.service.contact.IMUserColumnsV2;
import com.ss.android.ugc.aweme.im.service.contact.IMUserWriteParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditorEffectPanelMobHelper;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.utils.BottomBarMobHelper;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMob;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public class ALambdaS13S3100000_36 extends Lambda implements Function1 {
    public final int $t;
    public Object l3;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS13S3100000_36 aLambdaS13S3100000_36, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        BottomBarMobHelper.LIZ(((ADVEditorEffectPanelMobHelper) aLambdaS13S3100000_36.l3).a, creativeMobEvent);
        creativeMobEvent.appendParam("effect_name", aLambdaS13S3100000_36.s1);
        creativeMobEvent.appendParam("effect_id", aLambdaS13S3100000_36.s0);
        creativeMobEvent.appendParam("enter_method", aLambdaS13S3100000_36.s2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS13S3100000_36 aLambdaS13S3100000_36, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        GenericEffectPanelMob.LIZ((CreationData) aLambdaS13S3100000_36.l3, creativeMobEvent);
        creativeMobEvent.appendParam("enter_method", aLambdaS13S3100000_36.s0);
        creativeMobEvent.appendParam("panel_type", aLambdaS13S3100000_36.s1);
        creativeMobEvent.appendParam("mv_source", C0UCW.LIZIZ((CreationData) aLambdaS13S3100000_36.l3, aLambdaS13S3100000_36.s2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS13S3100000_36 aLambdaS13S3100000_36, Object obj) {
        IMUser imUser;
        IMMember iMMember = (IMMember) obj;
        if (iMMember != null && (imUser = iMMember.getImUser()) != null) {
            imUser.setRemarkName(aLambdaS13S3100000_36.s1);
            String str = aLambdaS13S3100000_36.s0;
            String str2 = aLambdaS13S3100000_36.s2;
            String str3 = aLambdaS13S3100000_36.s1;
            IMContactAdaptDataLayer.LIZ.getClass();
            if (!IMContactAdaptDataLayer.LJIIJ()) {
                IMUserRepository.LJJJJIZL("updateOneIMMemberInfoInMem", str, null, null, CollectionsKt__CollectionsKt.mutableListOf(imUser));
            } else {
                IMUserRepository iMUserRepository = IMUserRepository.LIZ;
                C23641098a c23641098a = new C23641098a(CollectionsKt__CollectionsKt.mutableListOf(imUser));
                c23641098a.LIZIZ = new IMUserWriteParam("remark_name_change", CollectionsKt__CollectionsJVMKt.listOf(IMUserColumnsV2.REMARK_NAME), "request");
                c23641098a.LIZJ = "WHAT_QUERY_USER";
                c23641098a.LIZLLL = str;
                C1849560y7b c1849560y7bLIZ = c23641098a.LIZ();
                iMUserRepository.getClass();
                IMUserRepository.LJJJJI(c1849560y7bLIZ);
                if (IMContactAdaptDataLayer.LJIIIIZZ()) {
                    C0FF8 c0ff8 = new C0FF8();
                    str2.toString();
                    c0ff8.LIZ.LIZ = str2;
                    c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LJ = "GroupMemberManager-updateOneIMMemberInfoInMem";
                    userRequestParam.LJFF = true;
                    IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS32S2000000_36(str3, str, 2));
                }
            }
        }
        Function1 function1 = (Function1) aLambdaS13S3100000_36.l3;
        if (function1 != null) {
            function1.invoke(iMMember);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS13S3100000_36(String str, String str2, Function1<? super IMMember, Unit> function1, String str3, String str4) {
        super(1);
        this.$t = str4;
        this.s1 = str;
        this.l3 = str2;
        this.s0 = function1;
        this.s2 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S3100000_36(ADVEditorEffectPanelMobHelper aDVEditorEffectPanelMobHelper, String str, String str2, String str3, int i) {
        super(1);
        this.$t = i;
        this.l3 = aDVEditorEffectPanelMobHelper;
        this.s1 = str;
        this.s0 = str2;
        this.s2 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S3100000_36(CreationData creationData, String str, String str2, String str3, int i) {
        super(1);
        this.$t = i;
        this.l3 = creationData;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
    }
}
