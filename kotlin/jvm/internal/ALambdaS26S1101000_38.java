package kotlin.jvm.internal;

import X.C10SJ;
import X.C19410610q5;
import X.C19425410sT;
import X.C373950Eec;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.cardentry.cardmanage.CardEntryFunctionManagePage;
import com.ss.android.ugc.aweme.profile.panda.PandaCardEntriesServiceV3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes33.dex */
public class ALambdaS26S1101000_38 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l1;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS26S1101000_38 aLambdaS26S1101000_38, Object obj) {
        List listLIZ;
        IMUser iMUser = (IMUser) obj;
        if (aLambdaS26S1101000_38.i2 == 1) {
            List<Object> list = ((RawFamiliarFriendsViewModel) aLambdaS26S1101000_38.l1).Yk1().LIZ;
            IMUser.Companion.getClass();
            listLIZ = C19425410sT.LIZLLL(IMUser.Companion.LIZLLL(iMUser), list);
        } else {
            listLIZ = C19425410sT.LIZ(aLambdaS26S1101000_38.s0, ((RawFamiliarFriendsViewModel) aLambdaS26S1101000_38.l1).Yk1().LIZ);
        }
        ((RawFamiliarFriendsViewModel) aLambdaS26S1101000_38.l1).Zk1(new ALambdaS922S0100000_38(listLIZ, (List<? extends SearchUser>) 544));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS26S1101000_38 aLambdaS26S1101000_38, Object obj) {
        C19410610q5 build = (C19410610q5) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        Context contextRequireContext = ((CardEntryFunctionManagePage) aLambdaS26S1101000_38.l1).requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        build.getClass();
        build.LIZ = contextRequireContext;
        build.LIZLLL = aLambdaS26S1101000_38.i2;
        IProfileCardEntryView.CardAppearance cardAppearance = ((CardEntryFunctionManagePage) aLambdaS26S1101000_38.l1).j;
        Intrinsics.checkNotNullParameter(cardAppearance, "<set-?>");
        build.LIZIZ = cardAppearance;
        String str = aLambdaS26S1101000_38.s0;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        build.LIZJ = str;
        CardEntryFunctionManagePage cardEntryFunctionManagePage = (CardEntryFunctionManagePage) aLambdaS26S1101000_38.l1;
        build.LJ = cardEntryFunctionManagePage.s;
        build.LJFF = cardEntryFunctionManagePage.v;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS26S1101000_38 aLambdaS26S1101000_38, Object obj) {
        C19410610q5 build = (C19410610q5) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        String str = aLambdaS26S1101000_38.s0;
        build.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        build.LIZJ = str;
        build.LIZLLL = aLambdaS26S1101000_38.i2;
        FragmentActivity fragmentActivityLJJIJIIJI = ((PandaCardEntriesServiceV3) aLambdaS26S1101000_38.l1).LJJIJIIJI();
        Intrinsics.checkNotNull(fragmentActivityLJJIJIIJI);
        Intrinsics.checkNotNullParameter(fragmentActivityLJJIJIIJI, "<set-?>");
        build.LIZ = fragmentActivityLJJIJIIJI;
        PandaCardEntriesServiceV3 pandaCardEntriesServiceV3 = (PandaCardEntriesServiceV3) aLambdaS26S1101000_38.l1;
        build.LJ = pandaCardEntriesServiceV3.u;
        IProfileCardEntryView.CardAppearance cardAppearance = pandaCardEntriesServiceV3.i;
        Intrinsics.checkNotNullParameter(cardAppearance, "<set-?>");
        build.LIZIZ = cardAppearance;
        build.LJFF = ((PandaCardEntriesServiceV3) aLambdaS26S1101000_38.l1).s;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS26S1101000_38 aLambdaS26S1101000_38, Object obj) {
        C10SJ c10sjLIZ;
        C373950Eec setState = (C373950Eec) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        List list = CollectionsKt___CollectionsKt.toList(RangesKt___RangesKt.until(0, setState.a.size()));
        int i = aLambdaS26S1101000_38.i2;
        C10SJ c10sj = (C10SJ) aLambdaS26S1101000_38.l1;
        String str = aLambdaS26S1101000_38.s0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (iIntValue == i) {
                c10sjLIZ = C10SJ.LIZ(c10sj, 0, null, false, false, false, str, 63);
            } else {
                c10sjLIZ = setState.a.get(iIntValue);
            }
            arrayList.add(c10sjLIZ);
        }
        return new C373950Eec(arrayList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS26S1101000_38 aLambdaS26S1101000_38, Object obj) {
        C10SJ c10sjLIZ;
        C373950Eec setState = (C373950Eec) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        List list = CollectionsKt___CollectionsKt.toList(RangesKt___RangesKt.until(0, setState.a.size()));
        int i = aLambdaS26S1101000_38.i2;
        C10SJ c10sj = (C10SJ) aLambdaS26S1101000_38.l1;
        String str = aLambdaS26S1101000_38.s0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (iIntValue == i) {
                c10sjLIZ = C10SJ.LIZ(c10sj, 0, str, false, false, false, null, 125);
            } else {
                c10sjLIZ = setState.a.get(iIntValue);
            }
            arrayList.add(c10sjLIZ);
        }
        return new C373950Eec(arrayList);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S1101000_38(CardEntryFunctionManagePage cardEntryFunctionManagePage, int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = cardEntryFunctionManagePage;
        this.i2 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S1101000_38(String str, int i, PandaCardEntriesServiceV3 pandaCardEntriesServiceV3, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.i2 = i;
        this.l1 = pandaCardEntriesServiceV3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S1101000_38(int i, RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel, String str, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l1 = rawFamiliarFriendsViewModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S1101000_38(int i, C10SJ c10sj, String str, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l1 = c10sj;
        this.s0 = str;
    }
}
