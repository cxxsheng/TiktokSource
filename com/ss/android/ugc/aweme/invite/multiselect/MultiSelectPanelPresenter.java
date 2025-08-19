package com.ss.android.ugc.aweme.invite.multiselect;

import X.C03WC;
import X.C0G0B;
import X.C15CD;
import X.C15JT;
import X.C19326610cX;
import X.C19326710cY;
import X.C20527915Ec;
import X.C20528015Ed;
import X.C20529915Ew;
import X.C20603415cz;
import X.C20605015dF;
import X.C410370FwG;
import X.InterfaceC20522015Bv;
import X.InterfaceC20603815d3;
import X.InterfaceC20605115dG;
import Y.AConsumerS129S0100000_42;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.invite.model.InvitePanelConfig;
import com.ss.android.ugc.aweme.recuser.service.RecommendRequestApiImpl;
import com.ss.android.ugc.aweme.service.RelationService;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS65S0100100_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class MultiSelectPanelPresenter implements C15CD {
    public final InvitePanelConfig LIZ;
    public Fragment LIZIZ;
    public InterfaceC20603815d3 LIZJ;
    public final MultiSelectPanelModel LIZLLL;
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 398));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(209));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(208));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(206));
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(207));

    @Override // X.C15CD
    public final void LIZ() {
    }

    @Override // X.C15CD
    public final void onDestroy() {
        MultiSelectPanelModel multiSelectPanelModel = this.LIZLLL;
        multiSelectPanelModel.LJFF.clear();
        Iterator it = ((HashMap) multiSelectPanelModel.LJI).values().iterator();
        while (it.hasNext()) {
            ((Disposable) it.next()).dispose();
        }
        IUserActiveViewModel iUserActiveViewModel = multiSelectPanelModel.LJIIJ;
        if (iUserActiveViewModel != null) {
            iUserActiveViewModel.Dz0();
        }
        multiSelectPanelModel.LJIIJ = null;
        ((HashMap) multiSelectPanelModel.LJI).clear();
    }

    @Override // X.C15CD
    public final boolean LIZIZ() {
        Context context;
        List list;
        InterfaceC20522015Bv interfaceC20522015Bv;
        Fragment fragment = this.LIZIZ;
        if (fragment == null || (context = fragment.getContext()) == null) {
            return false;
        }
        C20603415cz c20603415cz = (C20603415cz) this.LJ.getValue();
        if (c20603415cz != null) {
            list = CollectionsKt___CollectionsKt.toList(c20603415cz.f);
        } else {
            list = null;
        }
        if (C410370FwG.LIZ(list)) {
            DmtToast.makeNeutralToast(context, "请先选择联系人").show();
            return false;
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(C20528015Ed.LIZ((IMContact) it.next()));
            }
        }
        InvitePanelConfig invitePanelConfig = this.LIZ;
        if (invitePanelConfig != null && (interfaceC20522015Bv = invitePanelConfig.LJIILL) != null) {
            C20527915Ec.LIZ(interfaceC20522015Bv, arrayList);
            return true;
        }
        return true;
    }

    @Override // X.C15CD
    public final void onRefreshResult(List<C20605015dF> list) {
        InterfaceC20603815d3 interfaceC20603815d3;
        IMContact iMContact;
        InvitePanelConfig invitePanelConfig;
        C15JT c15jt;
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(list, "list");
        C20603415cz c20603415cz = (C20603415cz) this.LJ.getValue();
        Integer value = null;
        if (c20603415cz != null && (mutableLiveData = c20603415cz.a) != null) {
            value = mutableLiveData.getValue();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C20605015dF c20605015dF = (C20605015dF) obj;
            Integer num = c20605015dF.LIZ;
            if (num != null && num.intValue() == 4) {
                Object obj2 = c20605015dF.LIZJ;
                if ((obj2 instanceof IMContact) && (iMContact = (IMContact) obj2) != null && ((invitePanelConfig = this.LIZ) == null || (c15jt = invitePanelConfig.LJJJJJ) == null || c15jt.LIZ(C20528015Ed.LIZ(iMContact)))) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : list) {
            C20605015dF c20605015dF2 = (C20605015dF) obj3;
            Integer num2 = c20605015dF2.LIZ;
            if (num2 != null && num2.intValue() == 8 && (c20605015dF2.LIZJ instanceof IMContact)) {
                arrayList2.add(obj3);
            }
        }
        if (value != null) {
            if (value.intValue() == 2) {
                ArrayList arrayList3 = new ArrayList();
                InvitePanelConfig invitePanelConfig2 = this.LIZ;
                if (invitePanelConfig2 != null && Intrinsics.areEqual(invitePanelConfig2.LJIIIZ, Boolean.TRUE)) {
                    arrayList3.add(this.LJFF.getValue());
                }
                arrayList3.add(this.LJI.getValue());
                if (!arrayList.isEmpty()) {
                    arrayList3.add(this.LJII.getValue());
                    arrayList3.addAll(arrayList);
                }
                InvitePanelConfig invitePanelConfig3 = this.LIZ;
                if (invitePanelConfig3 != null && invitePanelConfig3.LJIIJJI && (!arrayList2.isEmpty())) {
                    arrayList3.add(this.LJIIIIZZ.getValue());
                    arrayList3.addAll(arrayList2);
                }
                InterfaceC20603815d3 interfaceC20603815d32 = this.LIZJ;
                if (interfaceC20603815d32 != null) {
                    interfaceC20603815d32.onRefreshResult(arrayList3);
                    return;
                }
                return;
            }
            if (value.intValue() != 1 || (interfaceC20603815d3 = this.LIZJ) == null) {
                return;
            }
            interfaceC20603815d3.onRefreshResult(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
        }
    }

    @Override // X.C15CD
    public final void search(String keyword) {
        Integer numValueOf;
        final MultiSelectPanelModel multiSelectPanelModel = this.LIZLLL;
        if (keyword != null) {
            multiSelectPanelModel.getClass();
            if (keyword.length() != 0) {
                MultiSelectPanelModel$searchCallback$1 multiSelectPanelModel$searchCallback$1 = multiSelectPanelModel.LJIIIIZZ;
                multiSelectPanelModel$searchCallback$1.getClass();
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                ((LinkedList) multiSelectPanelModel$searchCallback$1.LIZ).offer(keyword);
                ((LinkedList) multiSelectPanelModel$searchCallback$1.LIZIZ).offer(Long.valueOf(System.currentTimeMillis()));
                InterfaceC20605115dG interfaceC20605115dG = multiSelectPanelModel.LJIIIZ;
                if (interfaceC20605115dG != null) {
                    interfaceC20605115dG.search(keyword);
                    return;
                }
                return;
            }
        }
        if (!C410370FwG.LIZ(multiSelectPanelModel.LJII)) {
            C15CD c15cd = multiSelectPanelModel.LIZJ;
            if (c15cd == null) {
                return;
            }
            c15cd.onRefreshResult(multiSelectPanelModel.LJII);
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        IMProxy.get().getContactService().loadRecentContact(new IImContactService.ILoadCallback() { // from class: com.ss.android.ugc.aweme.invite.multiselect.MultiSelectPanelModel$fetchFamiliarContacts$callBack$1
            @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
            public final void onLoadError(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
            }

            @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
            public final void onLoadSuccess(List<IMContact> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load ");
                sb.append(list.size());
                sb.append(" recent contacts cost ");
                sb.append(jCurrentTimeMillis2);
                C20529915Ew.LIZ(StringBuilderCache.release(sb));
                MultiSelectPanelModel multiSelectPanelModel2 = multiSelectPanelModel;
                multiSelectPanelModel2.LIZ(list, new ALambdaS65S0100100_42(multiSelectPanelModel2, jCurrentTimeMillis, 2));
            }
        });
        InvitePanelConfig invitePanelConfig = multiSelectPanelModel.LIZ;
        if (invitePanelConfig != null && (numValueOf = Integer.valueOf(invitePanelConfig.LJ)) != null && numValueOf.intValue() != 0) {
            RecommendRequestApiImpl recommendRequestApiImplLIZIZ = RelationService.INSTANCE.recommendService().LIZIZ();
            C19326610cX c19326610cX = new C19326610cX();
            c19326610cX.LIZIZ = numValueOf.intValue();
            c19326610cX.LIZ = 20;
            C03WC.LIZ(C0G0B.LIZ(recommendRequestApiImplLIZIZ.LIZ(new C19326710cY(c19326610cX), 0)).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS65S0100100_42(jCurrentTimeMillis, multiSelectPanelModel, 1), 65), new AConsumerS129S0100000_42((Function1) AFLambdaS378S0000000_20.get$arr$(159), 65)), multiSelectPanelModel.LJFF);
            return;
        }
        multiSelectPanelModel.LJ = new ArrayList();
        multiSelectPanelModel.LIZIZ(jCurrentTimeMillis);
    }

    public MultiSelectPanelPresenter(InvitePanelConfig invitePanelConfig, Context context) {
        this.LIZ = invitePanelConfig;
        MultiSelectPanelModel multiSelectPanelModel = new MultiSelectPanelModel(invitePanelConfig, context);
        multiSelectPanelModel.LIZJ = this;
        this.LIZLLL = multiSelectPanelModel;
    }
}
