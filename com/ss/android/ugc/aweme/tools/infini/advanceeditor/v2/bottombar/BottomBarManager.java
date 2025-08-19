package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar;

import X.AbstractC2274651Dts;
import X.AbstractViewOnClickListenerC1395280mIt;
import X.C058X;
import X.C0SQA;
import X.C1395270mIs;
import X.C1G59;
import X.C502440JgN;
import X.C530450KkS;
import X.C680150QfK;
import X.C680170QfM;
import X.C694510R5y;
import X.C714890RuG;
import X.C723270SIo;
import X.C723320SIt;
import X.C725000SPf;
import X.InterfaceC680210QfQ;
import X.InterfaceC724980SPd;
import Y.AComparatorS70S0000000_17;
import Y.AObjectS155S0100000_17;
import android.os.Looper;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adveditor.AdvanceEditorBottomBarConfigV2;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.EditMode;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.AdvKevaHelper;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarLocalPosition;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarMenu;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config.ADVEffectConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config.AddStickerConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config.AddTextConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config.ApplyAllConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config.ApplyCurrentConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config.CopyConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config.DeleteConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config.FadeConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config.GraphicEffectConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config.MirrorConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config.PersonalEffectConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config.PointCutConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config.PointRangeConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config.ReadTextConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config.ReplaceConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config.ReshootConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config.RotateConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config.SplitConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config.StickerConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config.StyleConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config.SubtitleConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.utils.BottomBarMobHelper;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.utils.StickerMobHelper;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi;
import com.ss.ugc.android.editor.track.widget.TrackStyle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS291S0300000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class BottomBarManager implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ObjectContainer a;
    public final LifecycleOwner b;
    public final C694510R5y<C0SQA> c;
    public final C694510R5y d;
    public final Map<String, List<String>> e;
    public final List<AbsBottomBarItemConfig> f;
    public final Map<InterfaceC724980SPd, View.OnClickListener> g;
    public final C680150QfK h;
    public List<C058X> i;
    public List<C058X> j;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final CreationData LIZ() {
        return (CreationData) this.h.getValue(this, k[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BottomBarManager.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(BottomBarManager.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl2);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C058X> LIZIZ(com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarMenu r11) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarManager.LIZIZ(com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarMenu):java.util.List");
    }

    public final void LIZJ(BottomBarMenu bottomBarMenu, Function1<? super BottomBarMenu, Unit> function1) {
        List<C058X> arrayList;
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            C1395270mIs.LIZJ(0L, new ALambdaS291S0300000_17(this, (BottomBarManager) bottomBarMenu, (BottomBarMenu) function1, (Function1<? super BottomBarMenu, Unit>) 13));
            C1G59.LIZLLL(C530450KkS.LIZIZ, "BottomBarManager", "BottomBarManager called from non-ui thread");
            return;
        }
        List<C058X> list = this.i;
        if (list == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
            arrayList = new ArrayList<>();
        }
        this.j = arrayList;
        List<C058X> listLIZIZ = LIZIZ(bottomBarMenu);
        if (!listLIZIZ.isEmpty()) {
            if (function1 != null) {
                function1.invoke(bottomBarMenu);
            }
        } else {
            BottomBarMenu bottomBarMenu2 = BottomBarMenu.DEFAULT;
            if (bottomBarMenu == bottomBarMenu2) {
                if (function1 != null) {
                    function1.invoke(bottomBarMenu);
                }
            } else {
                listLIZIZ = LIZIZ(bottomBarMenu2);
            }
        }
        this.i = listLIZIZ;
        final List<C058X> list2 = this.j;
        if (list2 == null) {
            return;
        }
        Intrinsics.checkNotNull(list2);
        final List<C058X> newList = this.i;
        Intrinsics.checkNotNull(newList);
        final C694510R5y<C0SQA> configUpdate = this.c;
        Intrinsics.checkNotNullParameter(newList, "newList");
        Intrinsics.checkNotNullParameter(configUpdate, "configUpdate");
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C058X) it.next()).LIZ);
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(newList, 10));
        Iterator<T> it2 = newList.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((C058X) it2.next()).LIZ);
        }
        DiffUtil.Callback callback = new DiffUtil.Callback() { // from class: X.0SPv
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return newList.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return list2.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                return Intrinsics.areEqual(list2.get(i), newList.get(i2));
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                return Intrinsics.areEqual(list2.get(i).LIZ, newList.get(i2).LIZ);
            }
        };
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ListUpdateCallback listUpdateCallback = new ListUpdateCallback() { // from class: X.0SPh
            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onInserted(int i, int i2) {
                C530450KkS c530450KkS = C530450KkS.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InternalConfigUpdate TYPE_INSERT position:");
                sb.append(i);
                sb.append(" count:");
                sb.append(i2);
                C1G59.LJIILJJIL(c530450KkS, "BottomBarDiffNotifier", StringBuilderCache.release(sb));
                booleanRef.element = true;
                configUpdate.LJI(new C0SQA(1, i, i2, list2, newList));
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onMoved(int i, int i2) {
                C530450KkS c530450KkS = C530450KkS.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InternalConfigUpdate TYPE_MOVE fromPosition:");
                sb.append(i);
                sb.append(" toPosition:");
                sb.append(i2);
                C1G59.LJIILJJIL(c530450KkS, "BottomBarDiffNotifier", StringBuilderCache.release(sb));
                booleanRef.element = true;
                configUpdate.LJI(new C0SQA(4, i, i2, list2, newList));
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onRemoved(int i, int i2) {
                C530450KkS c530450KkS = C530450KkS.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InternalConfigUpdate TYPE_REMOVE position:");
                sb.append(i);
                sb.append(" count:");
                sb.append(i2);
                C1G59.LJIILJJIL(c530450KkS, "BottomBarDiffNotifier", StringBuilderCache.release(sb));
                booleanRef.element = true;
                configUpdate.LJI(new C0SQA(3, i, i2, list2, newList));
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onChanged(int i, int i2, Object obj) {
                C530450KkS c530450KkS = C530450KkS.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InternalConfigUpdate TYPE_CHANGE position:");
                sb.append(i);
                sb.append(" count:");
                sb.append(i2);
                C1G59.LJIILJJIL(c530450KkS, "BottomBarDiffNotifier", StringBuilderCache.release(sb));
                booleanRef.element = true;
                configUpdate.LJI(new C0SQA(2, i, i2, list2, newList));
            }
        };
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(callback);
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        diffResultCalculateDiff.dispatchUpdatesTo(listUpdateCallback);
        if (!booleanRef.element) {
            return;
        }
        configUpdate.LJI(new C0SQA(5, 0, 0, list2, newList));
    }

    public BottomBarManager(AbstractC2274651Dts lifecycleOwner, ObjectContainer diContainer) {
        C725000SPf c725000SPf;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = diContainer;
        this.b = lifecycleOwner;
        C694510R5y<C0SQA> c694510R5y = new C694510R5y<>();
        this.c = c694510R5y;
        this.d = c694510R5y;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.e = linkedHashMap;
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        this.g = linkedHashMap2;
        this.h = C680170QfM.LIZ(diContainer, CreationData.class);
        C680150QfK c680150QfKLIZ = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        linkedHashMap.clear();
        arrayList.clear();
        linkedHashMap2.clear();
        C502440JgN c502440JgN = new C502440JgN(LIZ(), (FragmentActivity) c680150QfKLIZ.getValue(this, k[1]));
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_tools_infini_advanceeditor_v2_bottombar_IADVEditorBottomBarConfigProvider = MonsterSingleTon.com_ss_android_ugc_aweme_tools_infini_advanceeditor_v2_bottombar_IADVEditorBottomBarConfigProvider(false);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_tools_infini_advanceeditor_v2_bottombar_IADVEditorBottomBarConfigProvider, "getServices(...)");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : setCom_ss_android_ugc_aweme_tools_infini_advanceeditor_v2_bottombar_IADVEditorBottomBarConfigProvider) {
            if (((IADVEditorBottomBarConfigProvider) obj).LIZJ(c502440JgN)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList3, ((IADVEditorBottomBarConfigProvider) it.next()).LIZIZ(c502440JgN));
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            String strLIZ = ((C725000SPf) next).LIZ();
            Object arrayList4 = linkedHashMap3.get(strLIZ);
            if (arrayList4 == null) {
                arrayList4 = new ArrayList();
                linkedHashMap3.put(strLIZ, arrayList4);
            }
            ((List) arrayList4).add(next);
        }
        String menu = BottomBarMenu.DEFAULT.getMenu();
        LinkedHashMap linkedHashMap4 = (LinkedHashMap) this.e;
        Object arrayList5 = linkedHashMap4.get(menu);
        if (arrayList5 == null) {
            arrayList5 = new ArrayList();
            linkedHashMap4.put(menu, arrayList5);
        }
        List list = (List) arrayList5;
        List<String> listLIZ = ((C714890RuG) AdvanceEditorBottomBarConfigV2.LIZIZ.getValue()).LIZ();
        Iterator<T> it3 = (listLIZ == null ? C714890RuG.LIZJ : listLIZ).iterator();
        while (it3.hasNext()) {
            List list2 = (List) linkedHashMap3.get(it3.next());
            if (list2 != null && (c725000SPf = (C725000SPf) CollectionsKt___CollectionsKt.firstOrNull(list2)) != null) {
                list.add(c725000SPf.LIZ());
                ArrayList<String> arrayListLIZJ = c725000SPf.LIZJ();
                if (arrayListLIZJ != null && !arrayListLIZJ.isEmpty()) {
                    Map<String, List<String>> map = this.e;
                    String strLIZ2 = c725000SPf.LIZ();
                    LinkedHashMap linkedHashMap5 = (LinkedHashMap) map;
                    Object arrayList6 = linkedHashMap5.get(strLIZ2);
                    if (arrayList6 == null) {
                        arrayList6 = new ArrayList();
                        linkedHashMap5.put(strLIZ2, arrayList6);
                    }
                    ((List) arrayList6).addAll(c725000SPf.LIZJ());
                }
            }
        }
        ArrayList arrayList7 = new ArrayList();
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList7, ((IADVEditorBottomBarConfigProvider) it4.next()).LIZ(c502440JgN));
        }
        Iterator it5 = arrayList7.iterator();
        while (it5.hasNext()) {
            C725000SPf c725000SPf2 = (C725000SPf) it5.next();
            ArrayList<String> arrayListLIZJ2 = c725000SPf2.LIZJ();
            if (arrayListLIZJ2 != null && !arrayListLIZJ2.isEmpty()) {
                Map<String, List<String>> map2 = this.e;
                String strLIZ3 = c725000SPf2.LIZ();
                LinkedHashMap linkedHashMap6 = (LinkedHashMap) map2;
                Object arrayList8 = linkedHashMap6.get(strLIZ3);
                if (arrayList8 == null) {
                    arrayList8 = new ArrayList();
                    linkedHashMap6.put(strLIZ3, arrayList8);
                }
                ((List) arrayList8).addAll(c725000SPf2.LIZJ());
            }
        }
        ((ArrayList) this.f).add(new AddStickerConfig(this.a));
        ((ArrayList) this.f).add(new AddTextConfig(this.a));
        ((ArrayList) this.f).add(new ApplyAllConfig(this.a));
        ((ArrayList) this.f).add(new ApplyCurrentConfig(this.a));
        List<AbsBottomBarItemConfig> list3 = this.f;
        final ObjectContainer objectContainer = this.a;
        ((ArrayList) list3).add(new AbsBottomBarItemConfig(objectContainer) { // from class: X.0SPg
            public final ObjectContainer n;

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final String LJIIIIZZ() {
                return "返回";
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final int LJIIJ() {
                return R.drawable.__res_0x7f080337;
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final String LJIILIIL() {
                return "返回";
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final boolean LJIILL() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final BottomBarLocalPosition LJIIJJI() {
                return BottomBarLocalPosition.BACK;
            }

            @Override // X.InterfaceC680210QfQ
            public final ObjectContainer getDiContainer() {
                return this.n;
            }

            {
                Intrinsics.checkNotNullParameter(objectContainer, "diContainer");
                this.n = objectContainer;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final void onClick(View view) {
                int i;
                BottomBarMenu bottomBarMenu = (BottomBarMenu) LIZJ().tN().getValue();
                if (bottomBarMenu == null) {
                    i = -1;
                } else {
                    i = C725060SPl.LIZ[bottomBarMenu.ordinal()];
                }
                switch (i) {
                    case 1:
                    case 2:
                        C0SPE c0speLIZIZ = LIZIZ();
                        if (c0speLIZIZ != null) {
                            c0speLIZIZ.oh1(EditMode.MUSIC);
                        }
                        LIZJ().Pr(BottomBarMenu.DEFAULT, "click_back");
                        break;
                    case 3:
                    case 4:
                        LIZJ().Pr(BottomBarMenu.EFFECT, "click_back");
                        break;
                    case 5:
                        C0SPE c0speLIZIZ2 = LIZIZ();
                        if (c0speLIZIZ2 != null) {
                            c0speLIZIZ2.oh1(EditMode.MUSIC);
                        }
                        LIZJ().Pr(BottomBarMenu.DEFAULT, "click_back");
                        break;
                    case 6:
                        C0SPE c0speLIZIZ3 = LIZIZ();
                        if (c0speLIZIZ3 != null) {
                            c0speLIZIZ3.oh1(EditMode.MUSIC);
                        }
                        LIZJ().Pr(BottomBarMenu.DEFAULT, "click_back");
                        break;
                }
                C0SPE c0speLIZIZ4 = LIZIZ();
                if (c0speLIZIZ4 != null) {
                    c0speLIZIZ4.f0();
                }
            }
        });
        ((ArrayList) this.f).add(new CopyConfig(this.a));
        List<AbsBottomBarItemConfig> list4 = this.f;
        final ObjectContainer objectContainer2 = this.a;
        ((ArrayList) list4).add(new AbsBottomBarItemConfig(objectContainer2) { // from class: X.0SPF
            public final ObjectContainer n;

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final String LJIIIIZZ() {
                return "剪辑";
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final int LJIIJ() {
                return R.drawable.__res_0x7f0825bc;
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final String LJIILIIL() {
                return "剪辑";
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final boolean LJIILL() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final BottomBarLocalPosition LJIIJJI() {
                return BottomBarLocalPosition.CUT;
            }

            @Override // X.InterfaceC680210QfQ
            public final ObjectContainer getDiContainer() {
                return this.n;
            }

            {
                Intrinsics.checkNotNullParameter(objectContainer2, "diContainer");
                this.n = objectContainer2;
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final void onClick(View view) {
                C0SPE c0speLIZIZ = LIZIZ();
                if (c0speLIZIZ != null) {
                    c0speLIZIZ.Dy0(TrackStyle.CLIP);
                }
                LIZJ().Pr(BottomBarMenu.CUT, null);
                BottomBarMobHelper.LJI(LIZLLL());
            }
        });
        ((ArrayList) this.f).add(new DeleteConfig(this.a));
        List<AbsBottomBarItemConfig> list5 = this.f;
        final ObjectContainer objectContainer3 = this.a;
        final LifecycleOwner lifecycleOwner2 = this.b;
        ((ArrayList) list5).add(new AbsBottomBarItemConfig(lifecycleOwner2, objectContainer3) { // from class: X.0SPr
            public final ObjectContainer n;
            public final LifecycleOwner o;
            public final Lazy p;
            public final Lazy q;
            public final AObjectS155S0100000_17 r;

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final boolean LJIILL() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final BottomBarLocalPosition LJIIJJI() {
                return BottomBarLocalPosition.EDIT;
            }

            @Override // X.InterfaceC680210QfQ
            public final ObjectContainer getDiContainer() {
                return this.n;
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final void LJI() {
                LIZJ().tN().observe(this.o, this.r);
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final String LJIIIIZZ() {
                if (LIZJ().tN().getValue() == BottomBarMenu.SUBTITLE && !C719590S4k.LIZ()) {
                    return "批量编辑";
                }
                return "编辑";
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final int LJIIJ() {
                if (LIZJ().tN().getValue() == BottomBarMenu.SUBTITLE && !C719590S4k.LIZ()) {
                    return R.drawable.__res_0x7f0825be;
                }
                return R.drawable.__res_0x7f0825bf;
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final String LJIILIIL() {
                if (LIZJ().tN().getValue() == BottomBarMenu.SUBTITLE && !C719590S4k.LIZ()) {
                    return "批量编辑";
                }
                return "编辑";
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final void onClick(View view) {
                BottomBarMenu bottomBarMenu = (BottomBarMenu) LIZJ().tN().getValue();
                if (bottomBarMenu != null) {
                    int i = C725130SPs.LIZ[bottomBarMenu.ordinal()];
                    if (i != 1) {
                        if (i == 2) {
                            LIZJ().uC0().LIZIZ((C724500SNh) this.q.getValue());
                            return;
                        }
                        return;
                    }
                    LIZJ().uC0().LIZIZ((C724500SNh) this.p.getValue());
                }
            }

            {
                Intrinsics.checkNotNullParameter(objectContainer3, "diContainer");
                Intrinsics.checkNotNullParameter(lifecycleOwner2, "lifecycleOwner");
                this.n = objectContainer3;
                this.o = lifecycleOwner2;
                this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(227));
                this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(228));
                this.r = new AObjectS155S0100000_17(this, 24);
            }
        });
        ((ArrayList) this.f).add(new FadeConfig(this.a));
        ((ArrayList) this.f).add(new MirrorConfig(this.b, this.a));
        List<AbsBottomBarItemConfig> list6 = this.f;
        final ObjectContainer objectContainer4 = this.a;
        ((ArrayList) list6).add(new AbsBottomBarItemConfig(objectContainer4) { // from class: X.0SPC
            public static final /* synthetic */ KProperty<Object>[] s;
            public final ObjectContainer n;
            public final C680150QfK o;
            public final C680150QfK p;
            public final C680150QfK q;
            public final C680150QfK r;

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final String LJIIIIZZ() {
                return "音乐";
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final int LJIIJ() {
                return R.drawable.__res_0x7f0825c5;
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final String LJIILIIL() {
                return "音乐";
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final boolean LJIILL() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final BottomBarLocalPosition LJIIJJI() {
                return BottomBarLocalPosition.MUSIC;
            }

            @Override // X.InterfaceC680210QfQ
            public final ObjectContainer getDiContainer() {
                return this.n;
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final boolean LJIILJJIL() {
                Lazy lazy = AdvKevaHelper.LIZ;
                return AdvKevaHelper.LIZ(BottomBarLocalPosition.MUSIC, LIZLLL());
            }

            static {
                PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0SPC.class, "infiniPreviewApi", "getInfiniPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
                Reflection.property1(propertyReference1Impl);
                PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0SPC.class, "musicPanelApi", "getMusicPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorMusicPanelApi;", 0);
                Reflection.property1(propertyReference1Impl2);
                PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C0SPC.class, "trackPanel", "getTrackPanel()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorTrackPanelAPI;", 0);
                Reflection.property1(propertyReference1Impl3);
                PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C0SPC.class, "consoleApi", "getConsoleApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorConsoleAPI;", 0);
                Reflection.property1(propertyReference1Impl4);
                s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
            }

            {
                Intrinsics.checkNotNullParameter(objectContainer4, "diContainer");
                this.n = objectContainer4;
                this.o = C680170QfM.LIZ(objectContainer4, InfiniWindowsPreviewApi.class);
                this.p = C680170QfM.LIZ(objectContainer4, C0SI7.class);
                this.q = C680170QfM.LIZ(objectContainer4, C0SPE.class);
                this.r = C680170QfM.LIZ(objectContainer4, C0SPD.class);
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final void onClick(View view) {
                List listSortedWith;
                boolean z;
                C0SPE c0speLIZIZ = LIZIZ();
                if (c0speLIZIZ != null) {
                    c0speLIZIZ.oh1(EditMode.MUSIC);
                }
                if (CreationReviewerExtKt.q(LIZLLL())) {
                    LIZJ().Pr(BottomBarMenu.MUSIC, null);
                    C0SPE c0speLIZIZ2 = LIZIZ();
                    if (c0speLIZIZ2 != null) {
                        c0speLIZIZ2.oh1(EditMode.MUSIC_SPLIT);
                    }
                    C680150QfK c680150QfK = this.r;
                    KProperty<?>[] kPropertyArr = s;
                    if (((C0SPD) c680150QfK.getValue(this, kPropertyArr[3])).isPlaying()) {
                        ((C0SPD) this.r.getValue(this, kPropertyArr[3])).pause();
                    }
                } else {
                    C680150QfK c680150QfK2 = this.o;
                    KProperty<?>[] kPropertyArr2 = s;
                    NLEModel nLEModelLJIIIZ = ((InfiniWindowsPreviewApi) c680150QfK2.getValue(this, kPropertyArr2[0])).r5().getEditor().LIZ.LJIIIZ();
                    Intrinsics.checkNotNull(nLEModelLJIIIZ);
                    if (((ArrayList) C721520SBv.LJII(nLEModelLJIIIZ)).isEmpty()) {
                        ((C0SI7) this.p.getValue(this, kPropertyArr2[1])).show();
                    } else {
                        long jFc1 = ((InfiniWindowsPreviewApi) this.o.getValue(this, kPropertyArr2[0])).fc1();
                        List<C0SKR> list7 = ((C0SPE) this.q.getValue(this, kPropertyArr2[2])).Yd1().LIZLLL.get(EditMode.MUSIC);
                        String uuid = "";
                        if (list7 != null && (listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list7, new AComparatorS70S0000000_17(13))) != null) {
                            Iterator it6 = listSortedWith.iterator();
                            long jAbs = 0;
                            loop0: while (true) {
                                if (!it6.hasNext()) {
                                    break;
                                }
                                for (NLETimeSpaceNode nLETimeSpaceNode : ((C0SKR) it6.next()).LIZIZ.keySet()) {
                                    long jLJIIJJI = nLETimeSpaceNode.LJIIJJI();
                                    if (jFc1 <= nLETimeSpaceNode.LIZLLL() && jLJIIJJI <= jFc1) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        uuid = nLETimeSpaceNode.getUUID();
                                        Intrinsics.checkNotNullExpressionValue(uuid, "getUUID(...)");
                                        break loop0;
                                    } else if (uuid.length() == 0) {
                                        uuid = nLETimeSpaceNode.getUUID();
                                        Intrinsics.checkNotNullExpressionValue(uuid, "getUUID(...)");
                                        jAbs = Math.abs(jFc1 - nLETimeSpaceNode.LJIIJJI());
                                    } else if (Math.abs(jFc1 - nLETimeSpaceNode.LJIIJJI()) < jAbs) {
                                        uuid = nLETimeSpaceNode.getUUID();
                                        Intrinsics.checkNotNullExpressionValue(uuid, "getUUID(...)");
                                        jAbs = Math.abs(jFc1 - nLETimeSpaceNode.LJIIJJI());
                                    }
                                }
                            }
                        }
                        if (uuid.length() > 0) {
                            ((C0SPE) this.q.getValue(this, s[2])).EG0(uuid, TrackStyle.CLIP);
                        }
                    }
                }
                CreationData creationDataLIZLLL = LIZLLL();
                NLEModel nLEModelLJIIIZ2 = ((InfiniWindowsPreviewApi) this.o.getValue(this, s[0])).r5().getEditor().LIZ.LJIIIZ();
                Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ2, "getModel(...)");
                BottomBarMobHelper.LJIIJJI(creationDataLIZLLL, ((ArrayList) C721520SBv.LJII(nLEModelLJIIIZ2)).isEmpty());
                AdvKevaHelper.LIZJ().storeBoolean("show_music_new", true);
            }
        });
        if (CreationReviewerExtKt.q(LIZ())) {
            List<AbsBottomBarItemConfig> list7 = this.f;
            final ObjectContainer objectContainer5 = this.a;
            ((ArrayList) list7).add(new AbsBottomBarItemConfig(objectContainer5) { // from class: X.0SIn
                public static final /* synthetic */ KProperty<Object>[] q;
                public final ObjectContainer n;
                public final C680150QfK o;
                public final C680150QfK p;

                @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
                public final String LJIIIIZZ() {
                    return "添加音乐";
                }

                @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
                public final int LJIIJ() {
                    return R.drawable.__res_0x7f0825b5;
                }

                @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
                public final String LJIILIIL() {
                    return "添加音乐";
                }

                @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
                public final boolean LJIILL() {
                    return true;
                }

                @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
                public final BottomBarLocalPosition LJIIJJI() {
                    return BottomBarLocalPosition.ADD_MUSIC;
                }

                @Override // X.InterfaceC680210QfQ
                public final ObjectContainer getDiContainer() {
                    return this.n;
                }

                static {
                    PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C723260SIn.class, "infiniPreviewApi", "getInfiniPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
                    Reflection.property1(propertyReference1Impl);
                    PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C723260SIn.class, "musicPanelApi", "getMusicPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorMusicPanelApi;", 0);
                    Reflection.property1(propertyReference1Impl2);
                    q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
                }

                {
                    Intrinsics.checkNotNullParameter(objectContainer5, "diContainer");
                    this.n = objectContainer5;
                    this.o = C680170QfM.LIZ(objectContainer5, InfiniWindowsPreviewApi.class);
                    this.p = C680170QfM.LIZ(objectContainer5, C0SI7.class);
                }

                @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
                public final void onClick(View view) {
                    BottomBarMobHelper.LIZJ(LIZLLL());
                    C680150QfK c680150QfK = this.o;
                    KProperty<?>[] kPropertyArr = q;
                    if (((InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[0])).Op0() - ((InfiniWindowsPreviewApi) this.o.getValue(this, kPropertyArr[0])).fc1() < 100000) {
                        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11031f, C2268221DjV.LIZIZ());
                    } else {
                        ((C0SI7) this.p.getValue(this, kPropertyArr[1])).show();
                    }
                }
            });
            List<AbsBottomBarItemConfig> list8 = this.f;
            final ObjectContainer objectContainer6 = this.a;
            ((ArrayList) list8).add(new AbsBottomBarItemConfig(objectContainer6) { // from class: X.0SIp
                public static final /* synthetic */ KProperty<Object>[] q;
                public final ObjectContainer n;
                public final C680150QfK o;
                public final C680150QfK p;

                @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
                public final String LJIIIIZZ() {
                    return "添加音效";
                }

                @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
                public final int LJIIJ() {
                    return R.drawable.__res_0x7f0825b6;
                }

                @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
                public final String LJIILIIL() {
                    return "添加音效";
                }

                @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
                public final boolean LJIILL() {
                    return true;
                }

                @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
                public final BottomBarLocalPosition LJIIJJI() {
                    return BottomBarLocalPosition.ADD_SOUND_EFFECT;
                }

                @Override // X.InterfaceC680210QfQ
                public final ObjectContainer getDiContainer() {
                    return this.n;
                }

                @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
                public final boolean LJIILJJIL() {
                    return !AdvKevaHelper.LIZJ().getBoolean("show_sound_effect_new", false);
                }

                static {
                    PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C723280SIp.class, "soundEffectPanelApi", "getSoundEffectPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/music/soundeffect/ADVEditorSoundEffectPanelApi;", 0);
                    Reflection.property1(propertyReference1Impl);
                    PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C723280SIp.class, "infiniPreviewApi", "getInfiniPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
                    Reflection.property1(propertyReference1Impl2);
                    q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
                }

                {
                    Intrinsics.checkNotNullParameter(objectContainer6, "diContainer");
                    this.n = objectContainer6;
                    this.o = C680170QfM.LIZ(objectContainer6, C0SI6.class);
                    this.p = C680170QfM.LIZ(objectContainer6, InfiniWindowsPreviewApi.class);
                }

                @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
                public final void onClick(View view) {
                    C680150QfK c680150QfK = this.p;
                    KProperty<?>[] kPropertyArr = q;
                    if (((InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[1])).Op0() - ((InfiniWindowsPreviewApi) this.p.getValue(this, kPropertyArr[1])).fc1() < 100000) {
                        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11031f, C2268221DjV.LIZIZ());
                        return;
                    }
                    ((C0SI6) this.o.getValue(this, kPropertyArr[0])).show();
                    AdvKevaHelper.LIZJ().storeBoolean("show_sound_effect_new", true);
                    BottomBarMobHelper.LIZLLL(LIZLLL());
                }
            });
        }
        ((ArrayList) this.f).add(new PointCutConfig(this.b, this.a));
        ((ArrayList) this.f).add(new PointRangeConfig(this.b, this.a));
        ((ArrayList) this.f).add(new ReadTextConfig(this.b, this.a));
        ((ArrayList) this.f).add(new ReplaceConfig(this.a));
        ((ArrayList) this.f).add(new ReshootConfig(this.a));
        ((ArrayList) this.f).add(new C723270SIo(this.b, this.a));
        if (CreationReviewerExtKt.LJFF(LIZ())) {
            ((ArrayList) this.f).add(new RotateConfig(this.a));
        }
        List<AbsBottomBarItemConfig> list9 = this.f;
        final ObjectContainer objectContainer7 = this.a;
        final LifecycleOwner lifecycleOwner3 = this.b;
        ((ArrayList) list9).add(new AbsBottomBarItemConfig(lifecycleOwner3, objectContainer7) { // from class: X.0SIq
            public final ObjectContainer n;
            public final LifecycleOwner o;
            public final Lazy p;
            public final Lazy q;
            public final AObjectS155S0100000_17 r;

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final String LJIIIIZZ() {
                return "变速";
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final int LJIIJ() {
                return R.drawable.__res_0x7f0825cf;
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final String LJIILIIL() {
                return "变速";
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final boolean LJIILL() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final BottomBarLocalPosition LJIIJJI() {
                return BottomBarLocalPosition.SPEED;
            }

            @Override // X.InterfaceC680210QfQ
            public final ObjectContainer getDiContainer() {
                return this.n;
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final void LJI() {
                C722920SHf.LIZIZ(LJFF().f40(), "selected_track_slot_event").observe(this.o, this.r);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final void onClick(View view) throws Exception {
                BottomBarMenu bottomBarMenu = (BottomBarMenu) LIZJ().tN().getValue();
                if (bottomBarMenu != null) {
                    int i = C723300SIr.LIZ[bottomBarMenu.ordinal()];
                    if (i != 1) {
                        if (i != 2 && i != 3) {
                            return;
                        }
                        LIZJ().aT0().LIZIZ((C724500SNh) this.q.getValue());
                        return;
                    }
                    LIZJ().fB0().LIZIZ((C724500SNh) this.p.getValue());
                }
            }

            {
                Intrinsics.checkNotNullParameter(objectContainer7, "diContainer");
                Intrinsics.checkNotNullParameter(lifecycleOwner3, "lifecycleOwner");
                this.n = objectContainer7;
                this.o = lifecycleOwner3;
                this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(ReportExperiment.MASK_REPORT));
                this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(239));
                this.r = new AObjectS155S0100000_17(this, 26);
            }
        });
        ((ArrayList) this.f).add(new SplitConfig(this.a));
        ((ArrayList) this.f).add(new StickerConfig(this.a));
        ((ArrayList) this.f).add(new StyleConfig(this.a));
        ((ArrayList) this.f).add(new SubtitleConfig(this.a));
        List<AbsBottomBarItemConfig> list10 = this.f;
        final ObjectContainer objectContainer8 = this.a;
        ((ArrayList) list10).add(new AbsBottomBarItemConfig(objectContainer8) { // from class: X.0SPn
            public final ObjectContainer n;

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final String LJIIIIZZ() {
                return "文字";
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final int LJIIJ() {
                return R.drawable.__res_0x7f0825d5;
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final String LJIILIIL() {
                return "文字";
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final boolean LJIILL() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final BottomBarLocalPosition LJIIJJI() {
                return BottomBarLocalPosition.TEXT;
            }

            @Override // X.InterfaceC680210QfQ
            public final ObjectContainer getDiContainer() {
                return this.n;
            }

            {
                Intrinsics.checkNotNullParameter(objectContainer8, "diContainer");
                this.n = objectContainer8;
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
            public final void onClick(View view) {
                C0SPE c0speLIZIZ = LIZIZ();
                if (c0speLIZIZ != null) {
                    c0speLIZIZ.oh1(EditMode.STICKER);
                }
                LIZJ().Pr(BottomBarMenu.TEXT, null);
                StickerMobHelper.LJI(LIZLLL());
            }
        });
        ((ArrayList) this.f).add(new C723320SIt(this.b, this.a));
        if (CreationReviewerExtKt.p(LIZ())) {
            List<AbsBottomBarItemConfig> list11 = this.f;
            final ObjectContainer objectContainer9 = this.a;
            final LifecycleOwner lifecycleOwner4 = this.b;
            ((ArrayList) list11).add(new AbsBottomBarItemConfig(lifecycleOwner4, objectContainer9) { // from class: X.0SOE
                public static final /* synthetic */ KProperty<Object>[] q;
                public final ObjectContainer n;
                public final LifecycleOwner o;
                public final C680160QfL p;

                @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
                public final String LJIIIIZZ() {
                    return "滤镜";
                }

                @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
                public final int LJIIJ() {
                    return R.drawable.__res_0x7f0825c2;
                }

                @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
                public final String LJIILIIL() {
                    return "滤镜";
                }

                @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
                public final BottomBarLocalPosition LJIIJJI() {
                    return BottomBarLocalPosition.FILTER;
                }

                @Override // X.InterfaceC680210QfQ
                public final ObjectContainer getDiContainer() {
                    return this.n;
                }

                @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
                public final boolean LJIILJJIL() {
                    Lazy lazy = AdvKevaHelper.LIZ;
                    return AdvKevaHelper.LIZ(BottomBarLocalPosition.FILTER, LIZLLL());
                }

                public final InfiniFilterApi LJIILLIIL() {
                    return (InfiniFilterApi) this.p.getValue(this, q[0]);
                }

                static {
                    PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0SOE.class, "editFilterApi", "getEditFilterApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/InfiniFilterApi;", 0);
                    Reflection.property1(propertyReference1Impl);
                    q = new KProperty[]{propertyReference1Impl};
                }

                @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
                public final boolean LJIILL() {
                    if (!CreationReviewerExtKt.p(LIZLLL()) || LJIILLIIL() == null) {
                        return false;
                    }
                    return true;
                }

                @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
                public final void onClick(View view) {
                    Boolean value;
                    LiveData<Boolean> liveDataLIZLLL;
                    InfiniFilterApi infiniFilterApiLJIILLIIL = LJIILLIIL();
                    if (infiniFilterApiLJIILLIIL != null && (liveDataLIZLLL = infiniFilterApiLJIILLIIL.LIZLLL()) != null) {
                        value = liveDataLIZLLL.getValue();
                    } else {
                        value = null;
                    }
                    AdvKevaHelper.LIZJ().storeBoolean("show_filter_new", true);
                    if (!Intrinsics.areEqual(value, Boolean.TRUE)) {
                        InfiniFilterApi infiniFilterApiLJIILLIIL2 = LJIILLIIL();
                        if (infiniFilterApiLJIILLIIL2 != null) {
                            infiniFilterApiLJIILLIIL2.Sy(true, InfiniFilterApi.ShowPanelFrom.ADVANCE_EDITOR);
                        }
                        BottomBarMobHelper.LJIIIZ(LIZLLL());
                        return;
                    }
                    InfiniFilterApi infiniFilterApiLJIILLIIL3 = LJIILLIIL();
                    if (infiniFilterApiLJIILLIIL3 == null) {
                        return;
                    }
                    infiniFilterApiLJIILLIIL3.Sy(false, InfiniFilterApi.ShowPanelFrom.ADVANCE_EDITOR);
                }

                {
                    Intrinsics.checkNotNullParameter(objectContainer9, "diContainer");
                    Intrinsics.checkNotNullParameter(lifecycleOwner4, "lifecycleOwner");
                    this.n = objectContainer9;
                    this.o = lifecycleOwner4;
                    this.p = C680170QfM.LIZIZ(objectContainer9, InfiniFilterApi.class);
                }
            });
        }
        if (CreationReviewerExtKt.o(LIZ())) {
            ((ArrayList) this.f).add(new ADVEffectConfig(this.a));
            ((ArrayList) this.f).add(new PersonalEffectConfig(this.a));
            ((ArrayList) this.f).add(new GraphicEffectConfig(this.a));
        }
        for (final AbsBottomBarItemConfig absBottomBarItemConfig : this.f) {
            if (this.g.containsKey(absBottomBarItemConfig.LJIIJJI())) {
                if (((LinkedHashMap) this.g).get(absBottomBarItemConfig.LJIIJJI()) == null) {
                }
            }
            this.g.put(absBottomBarItemConfig.LJIIJJI(), new AbstractViewOnClickListenerC1395280mIt() { // from class: X.0SPx
                {
                    super(LivePhotoEditExperiments.DEFAULT, 2);
                }

                @Override // X.AbstractViewOnClickListenerC1395280mIt
                public final void LIZ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    absBottomBarItemConfig.onClick(v);
                }
            });
        }
    }
}
