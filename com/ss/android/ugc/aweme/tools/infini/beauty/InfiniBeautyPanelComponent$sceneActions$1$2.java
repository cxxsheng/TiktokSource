package com.ss.android.ugc.aweme.tools.infini.beauty;

import X.C1391540mCr;
import X.C1391550mCs;
import X.C1391620mCz;
import X.C1391630mD0;
import X.C1391640mD1;
import X.C1391680mD5;
import X.InterfaceC741680SwN;
import android.text.TextUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.property.BeautyArchitectureTransformation;
import com.ss.android.ugc.aweme.shortvideo.beauty.EditBeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniBeautyData;
import com.ss.android.ugc.aweme.shortvideo.infini.utils.NewBeautyModel;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.tools.infini.beauty.mob.InfiniBeautyMobHelper;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniBeautyPanelComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniBeautyPanelComponent$sceneActions$1$2(Object obj) {
        super(0, obj, InfiniBeautyPanelComponent.class, "save", "save()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        String strLJI;
        String name;
        List<String> listEmptyList;
        List<String> listEmptyList2;
        List<String> listEmptyList3;
        List<String> listEmptyList4;
        String str;
        String str2;
        Effect effect;
        List<NewBeautyModel> beautyModelList;
        List<C1391640mD1> list;
        InfiniBeautyPanelComponent infiniBeautyPanelComponent = (InfiniBeautyPanelComponent) this.receiver;
        infiniBeautyPanelComponent.getClass();
        if (BeautyArchitectureTransformation.LIZ()) {
            infiniBeautyPanelComponent.bM0().LJIJJ("save", C1391630mD0.LJI(infiniBeautyPanelComponent.x0()), infiniBeautyPanelComponent.B0(), C1391630mD0.LIZLLL(infiniBeautyPanelComponent.x0()));
        } else {
            InfiniBeautyMobHelper.LJII("save", C1391630mD0.LJI(infiniBeautyPanelComponent.x0()), infiniBeautyPanelComponent.B0(), C1391630mD0.LIZLLL(infiniBeautyPanelComponent.x0()));
            C1391620mCz.LIZJ(infiniBeautyPanelComponent.x0());
        }
        C1391680mD5 c1391680mD5 = (C1391680mD5) CollectionsKt___CollectionsKt.firstOrNull((List) infiniBeautyPanelComponent.x0().LIZ);
        if (c1391680mD5 != null && (list = c1391680mD5.LIZJ) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((C1391640mD1) it.next()).LJ.LIZ = false;
            }
        }
        Iterator it2 = ((ArrayList) C1391630mD0.LIZJ(infiniBeautyPanelComponent.x0())).iterator();
        while (true) {
            Object obj = null;
            if (!it2.hasNext()) {
                break;
            }
            C1391640mD1 c1391640mD1 = (C1391640mD1) it2.next();
            InfiniBeautyData infiniBeautyData = infiniBeautyPanelComponent.ik().r5().getData().getInfiniBeautyData();
            if (infiniBeautyData != null && (beautyModelList = infiniBeautyData.getBeautyModelList()) != null) {
                Iterator<T> it3 = beautyModelList.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    Object next = it3.next();
                    if (Intrinsics.areEqual(((NewBeautyModel) next).getEffectId(), c1391640mD1.LJI())) {
                        obj = next;
                        break;
                    }
                }
                NewBeautyModel newBeautyModel = (NewBeautyModel) obj;
                if (newBeautyModel != null) {
                    newBeautyModel.setResourceId(c1391640mD1.LJIIIIZZ());
                    newBeautyModel.setIntensity(c1391640mD1.LJ.LJII.LIZIZ);
                    newBeautyModel.setSelected(Boolean.valueOf(c1391640mD1.LJ.LIZ));
                    newBeautyModel.setShowDot(Boolean.valueOf(c1391640mD1.LJ.LJ));
                    newBeautyModel.setHasApplyDefault(Boolean.valueOf(c1391640mD1.LJ.LJFF));
                } else if (beautyModelList != null) {
                    String strLJI2 = c1391640mD1.LJI();
                    String strLJIIIIZZ = c1391640mD1.LJIIIIZZ();
                    String name2 = c1391640mD1.LIZ.getName();
                    C1391540mCr c1391540mCr = c1391640mD1.LJ;
                    beautyModelList.add(new NewBeautyModel(strLJI2, strLJIIIIZZ, name2, c1391540mCr.LJII.LIZIZ, Boolean.valueOf(c1391540mCr.LIZ), Boolean.valueOf(c1391640mD1.LJ.LJ), Boolean.valueOf(c1391640mD1.LJ.LJFF)));
                }
            }
        }
        infiniBeautyPanelComponent.ik().r5().getData().getInfiniBeautyData().setHasApplyBeauty(C1391630mD0.LJI(infiniBeautyPanelComponent.x0()));
        infiniBeautyPanelComponent.ik().r5().LIZ(false);
        InfiniSaveDraftApi infiniSaveDraftApi = (InfiniSaveDraftApi) infiniBeautyPanelComponent.w.getValue(infiniBeautyPanelComponent, InfiniBeautyPanelComponent.L[6]);
        if (infiniSaveDraftApi != null) {
            infiniSaveDraftApi.yA0(null);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        Iterator it4 = ((ArrayList) C1391630mD0.LIZLLL(infiniBeautyPanelComponent.x0())).iterator();
        while (it4.hasNext()) {
            C1391640mD1 c1391640mD12 = (C1391640mD1) it4.next();
            if (c1391640mD12.LJIIIZ()) {
                arrayList3.add(c1391640mD12.LIZ.getName());
                arrayList4.add(c1391640mD12.LJI());
            } else {
                arrayList.add(c1391640mD12.LIZ.getName());
                arrayList2.add(c1391640mD12.LJI());
            }
        }
        Map<InterfaceC741680SwN, C1391550mCs> map = infiniBeautyPanelComponent.x;
        InterfaceC741680SwN interfaceC741680SwNR5 = infiniBeautyPanelComponent.ik().r5();
        C1391640mD1 c1391640mD1LJ = C1391630mD0.LJ(infiniBeautyPanelComponent.x0());
        if (c1391640mD1LJ == null || (strLJI = c1391640mD1LJ.LJI()) == null) {
            strLJI = "";
        }
        C1391640mD1 c1391640mD1LJ2 = C1391630mD0.LJ(infiniBeautyPanelComponent.x0());
        if (c1391640mD1LJ2 == null || (effect = c1391640mD1LJ2.LIZ) == null || (name = effect.getName()) == null) {
            name = "";
        }
        map.put(interfaceC741680SwNR5, new C1391550mCs(arrayList, strLJI, arrayList2, name, arrayList3, arrayList4));
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        Iterator<T> it5 = infiniBeautyPanelComponent.ik().Ae().LJJIJLIJ().iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next2 = it5.next();
            if (((InterfaceC741680SwN) next2).getData().getInfiniBeautyData().getHasApplyBeauty()) {
                if (next2 != null) {
                    EditBeautifySegmentInfo editBeautySegmentInfo = infiniBeautyPanelComponent.getCreationData().getEditBeautyModel().getEditBeautySegmentInfo();
                    if (editBeautySegmentInfo != null) {
                        editBeautySegmentInfo.setUseEditBeautify(true);
                    }
                }
            }
        }
        EditBeautifySegmentInfo editBeautySegmentInfo2 = infiniBeautyPanelComponent.getCreationData().getEditBeautyModel().getEditBeautySegmentInfo();
        if (editBeautySegmentInfo2 != null) {
            editBeautySegmentInfo2.setUseEditBeautify(false);
        }
        for (InterfaceC741680SwN interfaceC741680SwN : infiniBeautyPanelComponent.ik().Ae().LJJIJLIJ()) {
            ArrayList arrayList13 = new ArrayList();
            ArrayList arrayList14 = new ArrayList();
            for (NewBeautyModel newBeautyModel2 : interfaceC741680SwN.getData().getInfiniBeautyData().getBeautyModelList()) {
                String name3 = newBeautyModel2.getName();
                if (name3 == null) {
                    name3 = "";
                }
                arrayList13.add(name3);
                arrayList14.add(Integer.valueOf(newBeautyModel2.getIntensity()));
            }
            String strJoin = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList13);
            Intrinsics.checkNotNullExpressionValue(strJoin, "join(...)");
            arrayList5.add(strJoin);
            String strJoin2 = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList14);
            Intrinsics.checkNotNullExpressionValue(strJoin2, "join(...)");
            arrayList6.add(strJoin2);
            C1391550mCs c1391550mCs = (C1391550mCs) ((LinkedHashMap) infiniBeautyPanelComponent.x).get(interfaceC741680SwN);
            if (c1391550mCs == null || (listEmptyList = c1391550mCs.LIZ) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            String strJoin3 = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, listEmptyList);
            Intrinsics.checkNotNullExpressionValue(strJoin3, "join(...)");
            arrayList7.add(strJoin3);
            C1391550mCs c1391550mCs2 = (C1391550mCs) ((LinkedHashMap) infiniBeautyPanelComponent.x).get(interfaceC741680SwN);
            if (c1391550mCs2 == null || (listEmptyList2 = c1391550mCs2.LIZIZ) == null) {
                listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            String strJoin4 = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, listEmptyList2);
            Intrinsics.checkNotNullExpressionValue(strJoin4, "join(...)");
            arrayList8.add(strJoin4);
            C1391550mCs c1391550mCs3 = (C1391550mCs) ((LinkedHashMap) infiniBeautyPanelComponent.x).get(interfaceC741680SwN);
            if (c1391550mCs3 == null || (listEmptyList3 = c1391550mCs3.LIZJ) == null) {
                listEmptyList3 = CollectionsKt__CollectionsKt.emptyList();
            }
            String strJoin5 = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, listEmptyList3);
            Intrinsics.checkNotNullExpressionValue(strJoin5, "join(...)");
            arrayList9.add(strJoin5);
            C1391550mCs c1391550mCs4 = (C1391550mCs) ((LinkedHashMap) infiniBeautyPanelComponent.x).get(interfaceC741680SwN);
            if (c1391550mCs4 == null || (listEmptyList4 = c1391550mCs4.LIZLLL) == null) {
                listEmptyList4 = CollectionsKt__CollectionsKt.emptyList();
            }
            String strJoin6 = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, listEmptyList4);
            Intrinsics.checkNotNullExpressionValue(strJoin6, "join(...)");
            arrayList10.add(strJoin6);
            C1391550mCs c1391550mCs5 = (C1391550mCs) ((LinkedHashMap) infiniBeautyPanelComponent.x).get(interfaceC741680SwN);
            if (c1391550mCs5 == null || (str = c1391550mCs5.LJFF) == null) {
                str = "";
            }
            arrayList11.add(str);
            C1391550mCs c1391550mCs6 = (C1391550mCs) ((LinkedHashMap) infiniBeautyPanelComponent.x).get(interfaceC741680SwN);
            if (c1391550mCs6 == null || (str2 = c1391550mCs6.LJ) == null) {
                str2 = "";
            }
            arrayList12.add(str2);
        }
        EditBeautifySegmentInfo editBeautySegmentInfo3 = infiniBeautyPanelComponent.getCreationData().getEditBeautyModel().getEditBeautySegmentInfo();
        if (editBeautySegmentInfo3 != null) {
            editBeautySegmentInfo3.setEditBeautifyNameList(arrayList5);
            editBeautySegmentInfo3.setEditBeautifyvalueList(arrayList6);
            editBeautySegmentInfo3.setEditBeautifyNameParent(GsonProtectorUtils.toJson(CreativeNetworkFactory.LIZLLL(), arrayList7));
            editBeautySegmentInfo3.setEditBeautifyIdParent(GsonProtectorUtils.toJson(CreativeNetworkFactory.LIZLLL(), arrayList8));
            editBeautySegmentInfo3.setEditBeautifyNameChild(GsonProtectorUtils.toJson(CreativeNetworkFactory.LIZLLL(), arrayList9));
            editBeautySegmentInfo3.setEditBeautifyIdChild(GsonProtectorUtils.toJson(CreativeNetworkFactory.LIZLLL(), arrayList10));
            Iterator it6 = arrayList12.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    break;
                }
                Object next3 = it6.next();
                if (((String) next3).length() > 0) {
                    if (next3 != null) {
                        editBeautySegmentInfo3.setEditBeautifyStyleId(GsonProtectorUtils.toJson(CreativeNetworkFactory.LIZLLL(), arrayList12));
                    }
                }
            }
            Iterator it7 = arrayList11.iterator();
            while (true) {
                if (!it7.hasNext()) {
                    break;
                }
                Object next4 = it7.next();
                if (((String) next4).length() > 0) {
                    if (next4 != null) {
                        editBeautySegmentInfo3.setEditBeautifyStyleName(GsonProtectorUtils.toJson(CreativeNetworkFactory.LIZLLL(), arrayList11));
                    }
                }
            }
        }
        infiniBeautyPanelComponent.hidePanel();
    }
}
