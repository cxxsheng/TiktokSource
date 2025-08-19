package kotlin.jvm.internal;

import X.C1139710feg;
import X.C2184731AVo;
import X.C2184761AVr;
import X.C2184791AVu;
import X.C2184801AVv;
import X.C2184811AVw;
import X.C2184821AVx;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviVirtualRoleState;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.clonex.LightInteractModel;
import com.ss.android.ugc.incentive_social.sendgold.vm.GoldInteractionBaseViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes42.dex */
public class ALambdaS5S2110000_46 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S2110000_46 aLambdaS5S2110000_46, Object obj) {
        ProfileNaviVirtualRoleState setStateImmediate = (ProfileNaviVirtualRoleState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.videoPath, aLambdaS5S2110000_46.s0, aLambdaS5S2110000_46.s1, (List) aLambdaS5S2110000_46.l2, setStateImmediate.changeClothes, setStateImmediate.changeEmotions, aLambdaS5S2110000_46.z3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S2110000_46 aLambdaS5S2110000_46, Object obj) {
        int size;
        String strLIZ;
        C1139710feg c1139710feg = (C1139710feg) obj;
        if (c1139710feg.LIZIZ() == 0 && c1139710feg.LIZ() != null) {
            C2184791AVu c2184791AVu = (C2184791AVu) c1139710feg.LIZ();
            if (c2184791AVu != null && (strLIZ = c2184791AVu.LIZ()) != null) {
                GoldInteractionBaseViewModel goldInteractionBaseViewModel = (GoldInteractionBaseViewModel) aLambdaS5S2110000_46.l2;
                goldInteractionBaseViewModel.getClass();
                goldInteractionBaseViewModel.e = strLIZ;
            }
            Object objLIZ = c1139710feg.LIZ();
            Intrinsics.checkNotNull(objLIZ);
            List<C2184761AVr> list = ((C2184791AVu) objLIZ).LIZIZ();
            if (list == null) {
                list = CollectionsKt__CollectionsKt.emptyList();
            }
            Object objLIZ2 = c1139710feg.LIZ();
            Intrinsics.checkNotNull(objLIZ2);
            if (((C2184791AVu) objLIZ2).LIZIZ() != null) {
                Object objLIZ3 = c1139710feg.LIZ();
                Intrinsics.checkNotNull(objLIZ3);
                ((GoldInteractionBaseViewModel) aLambdaS5S2110000_46.l2).getClass();
                Intrinsics.checkNotNullParameter(list, "list");
                ((C2184791AVu) objLIZ3).LJ(list);
            }
            ((GoldInteractionBaseViewModel) aLambdaS5S2110000_46.l2).a.setValue(new C2184811AVw(new C2184801AVv(c1139710feg.LIZ(), aLambdaS5S2110000_46.z3)));
            NextLiveData<Long> nextLiveData = ((GoldInteractionBaseViewModel) aLambdaS5S2110000_46.l2).c;
            Object objLIZ4 = c1139710feg.LIZ();
            Intrinsics.checkNotNull(objLIZ4);
            List<C2184761AVr> listLIZIZ = ((C2184791AVu) objLIZ4).LIZIZ();
            if (listLIZIZ != null) {
                size = listLIZIZ.size();
            } else {
                size = 0;
            }
            nextLiveData.setValue(Long.valueOf(size));
            GoldInteractionBaseViewModel goldInteractionBaseViewModel2 = (GoldInteractionBaseViewModel) aLambdaS5S2110000_46.l2;
            Aweme aweme = goldInteractionBaseViewModel2.g;
            Object objLIZ5 = c1139710feg.LIZ();
            Intrinsics.checkNotNull(objLIZ5);
            objLIZ5.getClass();
            goldInteractionBaseViewModel2.cl1(aweme, ((GoldInteractionBaseViewModel) aLambdaS5S2110000_46.l2).h, c1139710feg.LIZIZ());
        } else {
            GoldInteractionBaseViewModel goldInteractionBaseViewModel3 = (GoldInteractionBaseViewModel) aLambdaS5S2110000_46.l2;
            goldInteractionBaseViewModel3.cl1(goldInteractionBaseViewModel3.g, goldInteractionBaseViewModel3.h, c1139710feg.LIZIZ());
            ((GoldInteractionBaseViewModel) aLambdaS5S2110000_46.l2).c.setValue(0L);
            ((GoldInteractionBaseViewModel) aLambdaS5S2110000_46.l2).a.setValue(new C2184821AVx(new Throwable(), aLambdaS5S2110000_46.z3));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSendGoldList success, aid=");
        sb.append(aLambdaS5S2110000_46.s0);
        sb.append(", authorId=");
        sb.append(aLambdaS5S2110000_46.s1);
        sb.append(", errorNum=");
        sb.append(c1139710feg.LIZIZ());
        sb.append(", isDeleted=");
        GoldInteractionBaseViewModel goldInteractionBaseViewModel4 = (GoldInteractionBaseViewModel) aLambdaS5S2110000_46.l2;
        goldInteractionBaseViewModel4.getClass();
        sb.append(goldInteractionBaseViewModel4 instanceof C2184731AVo);
        ALog.i("GoldInteractionBaseViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S2110000_46(GoldInteractionBaseViewModel goldInteractionBaseViewModel, boolean z, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = goldInteractionBaseViewModel;
        this.z3 = z;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS5S2110000_46(String str, String str2, String str3, List<LightInteractModel> list, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = str3;
        this.z3 = list;
    }
}
