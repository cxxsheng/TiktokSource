package com.ss.android.ugc.aweme.im.selectpanel;

import X.C02AA;
import X.C0FF8;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1748690vUu;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1842020xvR;
import X.C1849320y7D;
import X.C1849480y7T;
import X.C1866710yZG;
import X.C194974119t;
import X.C20433414qf;
import Y.AComparatorS802S0100000_19;
import android.text.TextUtils;
import com.bytedance.ies.im.core.api.exp.ImSharePanelDataOpt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.im.abtest.IMSharePanelMuteGroupSortExp;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class MixedLoader extends Loader<Object, IMContact> {
    public final String LJIIIIZZ;
    public Function0<? extends List<String>> LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;

    public void LJIIL() {
    }

    @Override // com.ss.android.ugc.aweme.im.selectpanel.Loader
    public final Function1<Object, IMContact> LJ() {
        return new MixedLoader$converter$1(this);
    }

    @Override // com.ss.android.ugc.aweme.im.selectpanel.Loader
    public final List<Object> LJII() {
        throw new UnsupportedOperationException("Mixed not support load more");
    }

    public final HashMap<String, Object> LJIIJ() {
        return (HashMap) this.LJIILIIL.getValue();
    }

    public final List<String> LJIIJJI() {
        return (List) this.LJIIJJI.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.selectpanel.Loader
    public final List<Object> LJI() {
        String displayName;
        IMContact iMContact;
        Conversation conversationLJII;
        List<IMUser> listLJII;
        String secUid;
        ArrayList arrayList = new ArrayList();
        LJIIL();
        if (!LJIIJJI().isEmpty()) {
            if (ImSharePanelDataOpt.LIZ()) {
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                c0ff8.LIZJ(this.LJIIIIZZ);
                List<String> listLJIIJJI = LJIIJJI();
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LIZLLL = listLJIIJJI;
                listLJII = IMUserRepository.LJIJJ(userRequestParam);
                if (LJIIJJI().size() != listLJII.size()) {
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJII, 10));
                    Iterator<T> it = listLJII.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((IMContact) it.next()).getSecUid());
                    }
                    C0FF8 c0ff82 = new C0FF8();
                    c0ff82.LIZ.LJ = "MixedLoader-loadIMUserInternal-2";
                    c0ff82.LIZIZ(UserRequestParam.Scene.NET);
                    List<String> listLJIIJJI2 = LJIIJJI();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : listLJIIJJI2) {
                        if (!arrayList2.contains(obj)) {
                            arrayList3.add(obj);
                        }
                    }
                    UserRequestParam userRequestParam2 = c0ff82.LIZ;
                    userRequestParam2.LIZLLL = arrayList3;
                    IMUserRepository.LJIILLIIL(userRequestParam2, null);
                }
            } else {
                C194974119t c194974119tLJIILLIIL = C194974119t.LJIILLIIL();
                List<String> listLJIIJJI3 = LJIIJJI();
                c194974119tLJIILLIIL.getClass();
                listLJII = C194974119t.LJII("MixedLoader", null, listLJIIJJI3);
                Intrinsics.checkNotNull(listLJII);
            }
            String source = this.LJIIIIZZ;
            Intrinsics.checkNotNullParameter(source, "source");
            int iHashCode = source.hashCode();
            if (iHashCode == 1052057849 ? source.equals("SearchShareListViewModel-obj") : !(iHashCode == 1221040560 ? !source.equals("SharePanelWidget-initViewModel") : !(iHashCode == 1259468897 && source.equals("SearchShareListViewModel-global")))) {
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("is_hit", "0");
                C1866710yZG.LJFF("share_panel_mixed_cache_hit", c1849320y7D.builder());
            }
            if (C1748690vUu.LIZIZ(listLJII)) {
                for (IMContact iMContact2 : listLJII) {
                    if (iMContact2 != null) {
                        secUid = iMContact2.getSecUid();
                    } else {
                        secUid = null;
                    }
                    if (!TextUtils.isEmpty(secUid)) {
                        String str = "";
                        if (this.LJIILL) {
                            Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(LJIIIZ(iMContact2));
                            if (conversationLJII2 != null && conversationLJII2.isDisplayed() && !conversationLJII2.isDeleted()) {
                                HashMap<String, Object> mapLJIIJ = LJIIJ();
                                String secUid2 = iMContact2.getSecUid();
                                if (secUid2 != null) {
                                    str = secUid2;
                                }
                                mapLJIIJ.put(str, iMContact2);
                            }
                        } else {
                            HashMap<String, Object> mapLJIIJ2 = LJIIJ();
                            String secUid3 = iMContact2.getSecUid();
                            if (secUid3 != null) {
                                str = secUid3;
                            }
                            mapLJIIJ2.put(str, iMContact2);
                        }
                    }
                }
            }
        }
        if (!((List) this.LJIIL.getValue()).isEmpty()) {
            boolean zIsMainProcess = ToolUtils.isMainProcess(C1740710vI2.LIZJ());
            for (String str2 : (List) this.LJIIL.getValue()) {
                C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                if (!zIsMainProcess) {
                    conversationLJII = c20433414qfLIZ.LJIILL(str2, false);
                } else {
                    conversationLJII = c20433414qfLIZ.LJII(str2);
                }
                if (conversationLJII != null) {
                    if (this.LJIILL) {
                        if (conversationLJII.isDisplayed() && !conversationLJII.isDeleted()) {
                            LJIIJ().put(conversationLJII.getConversationId(), conversationLJII);
                        }
                    } else if (!TextUtils.isEmpty(conversationLJII.getConversationId())) {
                        LJIIJ().put(conversationLJII.getConversationId(), conversationLJII);
                    }
                }
            }
        }
        Iterator it2 = ((List) this.LJIIJ.getValue()).iterator();
        while (it2.hasNext()) {
            Object obj2 = LJIIJ().get(it2.next());
            if (obj2 != null) {
                arrayList.add(obj2);
            }
        }
        C1754270vdu.LJIIIIZZ().LJFF(this.LJIIIIZZ, arrayList, this.LJIILLIIL);
        if (this.LJIILL) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS802S0100000_19(this, 9));
        }
        if (!ImSharePanelDataOpt.LIZ()) {
            IMLog.e("MixedLoader", "loadInternal================\n");
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                Object next = it3.next();
                StringBuilder sb = StringBuilderCache.get();
                if ((next instanceof IMContact) && (iMContact = (IMContact) next) != null) {
                    displayName = iMContact.getDisplayName();
                } else {
                    displayName = null;
                }
                sb.append(displayName);
                sb.append('\n');
                IMLog.e("MixedLoader", StringBuilderCache.release(sb));
                arrayList4.add(Unit.INSTANCE);
            }
        }
        if (this.LJIILJJIL && IMSharePanelMuteGroupSortExp.LIZIZ()) {
            IMLog.i("MixedLoader", "loader: repositionElement");
            C02AA.LIZIZ(arrayList, IMSharePanelMuteGroupSortExp.LIZ(), AFLambdaS392S0000000_34.get$arr$(263));
        }
        return arrayList;
    }

    public static String LJIIIZ(Object obj) {
        if (obj instanceof IMUser) {
            return C1754620veT.LIZJ(((IMContact) obj).getUidS());
        }
        if (obj instanceof Conversation) {
            String conversationId = ((Conversation) obj).getConversationId();
            Intrinsics.checkNotNull(conversationId);
            return conversationId;
        }
        return "";
    }

    public MixedLoader(String source, int i) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LJIIIIZZ = source;
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(621));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(620));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(619));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(617));
        C1849480y7T c1849480y7TLJ = C1754270vdu.LJIIIIZZ().LJ();
        List<C1842020xvR> listEmptyList = (c1849480y7TLJ == null || (listEmptyList = c1849480y7TLJ.LIZJ()) == null) ? CollectionsKt__CollectionsKt.emptyList() : listEmptyList;
        if (i > 0 && listEmptyList.size() > i) {
            listEmptyList = CollectionsKt___CollectionsKt.take(listEmptyList, i);
        }
        if (C1748690vUu.LIZIZ(listEmptyList) && listEmptyList != null) {
            for (C1842020xvR c1842020xvR : listEmptyList) {
                if (!TextUtils.isEmpty(c1842020xvR.LIZIZ())) {
                    List list = (List) this.LJIIJ.getValue();
                    String strLIZIZ = c1842020xvR.LIZIZ();
                    Intrinsics.checkNotNull(strLIZIZ);
                    list.add(strLIZIZ);
                    List<String> listLJIIJJI = LJIIJJI();
                    String strLIZIZ2 = c1842020xvR.LIZIZ();
                    Intrinsics.checkNotNull(strLIZIZ2);
                    listLJIIJJI.add(strLIZIZ2);
                } else if (!TextUtils.isEmpty(c1842020xvR.LIZ())) {
                    List list2 = (List) this.LJIIJ.getValue();
                    String strLIZ = c1842020xvR.LIZ();
                    Intrinsics.checkNotNull(strLIZ);
                    list2.add(strLIZ);
                    List list3 = (List) this.LJIIL.getValue();
                    String strLIZ2 = c1842020xvR.LIZ();
                    Intrinsics.checkNotNull(strLIZ2);
                    list3.add(strLIZ2);
                }
            }
        }
    }
}
