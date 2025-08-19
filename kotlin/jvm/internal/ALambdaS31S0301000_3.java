package kotlin.jvm.internal;

import X.C1824306yU;
import X.C2513809mP;
import X.C2556109tE;
import X.InterfaceC1679906bC;
import X.InterfaceC1824506yW;
import X.InterfaceC1825806yj;
import android.view.View;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeGroup;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes34.dex */
public class ALambdaS31S0301000_3 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS31S0301000_3 aLambdaS31S0301000_3, Object obj) {
        InterfaceC1824506yW it = (InterfaceC1824506yW) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.bindData(((C1824306yU) aLambdaS31S0301000_3.l2).LIZ.LIZLLL(), (InterfaceC1825806yj) aLambdaS31S0301000_3.l1, (View) aLambdaS31S0301000_3.l0, aLambdaS31S0301000_3.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS31S0301000_3 aLambdaS31S0301000_3, Object obj) {
        Map<Integer, C2556109tE> privilegeInfo;
        C2556109tE c2556109tE;
        C2513809mP c2513809mP;
        int iIntValue;
        Map<Integer, C2556109tE> privilegeInfo2;
        C2556109tE c2556109tE2;
        C2513809mP c2513809mP2;
        int iIntValue2;
        List episodeGroup = (List) obj;
        Intrinsics.checkNotNullParameter(episodeGroup, "episodeGroup");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(episodeGroup, 10));
        Iterator it = episodeGroup.iterator();
        while (it.hasNext()) {
            List<Episode> listEmptyList = ((EpisodeGroup) it.next()).episodes;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList.add(listEmptyList);
        }
        List listFlatten = CollectionsKt__IterablesKt.flatten(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listFlatten) {
            IMainEpisode iMainEpisode = (IMainEpisode) ((FlexModelBase) obj2).castToOrNull(IMainEpisode.class);
            if (iMainEpisode != null && iMainEpisode.isPrivilegeCameraReplay()) {
                arrayList2.add(obj2);
            }
        }
        if (!arrayList2.isEmpty()) {
            int i = aLambdaS31S0301000_3.i3;
            Integer num = (Integer) aLambdaS31S0301000_3.l2;
            Integer num2 = (Integer) aLambdaS31S0301000_3.l0;
            InterfaceC1679906bC interfaceC1679906bC = (InterfaceC1679906bC) aLambdaS31S0301000_3.l1;
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Episode episode = (Episode) it2.next();
                IMainEpisode iMainEpisode2 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
                if (iMainEpisode2 != null && (privilegeInfo2 = iMainEpisode2.getPrivilegeInfo()) != null && (c2556109tE2 = privilegeInfo2.get(Integer.valueOf(i))) != null && (c2513809mP2 = c2556109tE2.d) != null) {
                    if (num != null) {
                        iIntValue2 = num.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    c2513809mP2.b = iIntValue2;
                }
                IMainEpisode iMainEpisode3 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
                if (iMainEpisode3 != null && (privilegeInfo = iMainEpisode3.getPrivilegeInfo()) != null && (c2556109tE = privilegeInfo.get(Integer.valueOf(i))) != null && (c2513809mP = c2556109tE.d) != null) {
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    c2513809mP.c = iIntValue;
                }
                interfaceC1679906bC.refreshItem(episode);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S0301000_3(int i, Integer num, Integer num2, InterfaceC1679906bC interfaceC1679906bC, int i2) {
        super(1);
        this.$t = i2;
        this.i3 = i;
        this.l2 = num;
        this.l0 = num2;
        this.l1 = interfaceC1679906bC;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S0301000_3(C1824306yU c1824306yU, InterfaceC1825806yj interfaceC1825806yj, View view, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = c1824306yU;
        this.l1 = interfaceC1825806yj;
        this.l0 = view;
        this.i3 = i;
    }
}
