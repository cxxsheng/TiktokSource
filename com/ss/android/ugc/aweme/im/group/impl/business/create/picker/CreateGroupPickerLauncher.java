package com.ss.android.ugc.aweme.im.group.impl.business.create.picker;

import X.AbstractC1838200xpH;
import X.AbstractC1838680xq3;
import X.C098S;
import X.C0FEA;
import X.C0LUD;
import X.C0LUG;
import X.C0LUI;
import X.C0LUN;
import X.C0LUQ;
import X.C0M2X;
import X.C0MQE;
import X.C0MR6;
import X.C0MR9;
import X.C1070370dqq;
import X.C1376610lom;
import X.C1723450uqC;
import X.C1754270vdu;
import X.C1838520xpn;
import X.C1838530xpo;
import X.C1838650xq0;
import X.C1841050xts;
import X.C1841170xu4;
import X.C1841250xuC;
import X.C1841420xuT;
import X.C1841430xuU;
import X.C1841530xue;
import X.C1841560xuh;
import X.C1841640xup;
import X.C1841660xur;
import X.C1841670xus;
import X.C1841750xv0;
import X.C1841760xv1;
import X.C1841790xv4;
import X.C1842060xvV;
import X.C1843580xxx;
import X.C1843620xy1;
import X.C1845260y0f;
import X.C559780Lqf;
import X.C572400MQh;
import X.C572480MQp;
import X.C580010MiC;
import X.InterfaceC1838030xp0;
import X.InterfaceC1838040xp1;
import X.InterfaceC1841320xuJ;
import Y.ACallableS21S1100000_36;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.internal.ILegacyService;
import com.ss.android.ugc.aweme.im.picker.business.migrate.datasource.RecentDataSource;
import com.ss.android.ugc.aweme.im.picker.business.migrate.datasource.RecentOneDayDataSource;
import com.ss.android.ugc.aweme.im.picker.business.migrate.datasource.RecommendDataSource;
import com.ss.android.ugc.aweme.im.picker.data.datasource.provider.CombineDataSource;
import com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineFilter;
import com.ss.android.ugc.aweme.im.picker.data.processor.provider.FilterScope;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABTestSelectPanelUIRefactor;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.PickerTitleTagRender;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.GroupCreateFrom;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;
import kotlin.jvm.internal.AFLambdaS475S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes31.dex */
public final class CreateGroupPickerLauncher extends C1841170xu4 {
    public final Integer d;
    public final String e;
    public final String f;
    public final CreateGroupParams g;
    public final Function2<AbstractC1838200xpH, BottomSheetDialog, Unit> h;
    public final ChatEnterParams i;
    public final ShareParams j;
    public C1838650xq0 k;

    @Override // X.C1841170xu4, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C1841170xu4
    public final InterfaceC1841320xuJ LJIIJ() {
        return new InterfaceC1841320xuJ() { // from class: X.0xuE
            @Override // X.InterfaceC1841320xuJ
            public final InterfaceC1101400eet LIZIZ() {
                return null;
            }

            @Override // X.InterfaceC1841320xuJ
            public final InterfaceC1841800xv5 LIZJ() {
                return null;
            }

            @Override // X.InterfaceC1841320xuJ
            public final C0MQ5 LJ() {
                return null;
            }

            @Override // X.InterfaceC1841320xuJ
            public final void LJII(InterfaceC1838040xp1 pickerContext) {
                Intrinsics.checkNotNullParameter(pickerContext, "pickerContext");
            }

            @Override // X.InterfaceC1841320xuJ
            public final void LJFF(List<C1842120xvb> selectedDataList) {
                Intrinsics.checkNotNullParameter(selectedDataList, "selectedDataList");
                C1838650xq0 c1838650xq0 = this.LIZ.k;
                if (c1838650xq0 != null) {
                    c1838650xq0.LIZJ();
                }
            }
        };
    }

    @Override // X.C1841170xu4
    public final C0MR6 LJIILJJIL() {
        C0MR6 c0mr6 = new C0MR6();
        c0mr6.LIZ = false;
        return c0mr6;
    }

    @Override // X.C1841170xu4
    public final C1841250xuC LJIJI() {
        return new C1841250xuC(null, this.d, null, null, 1015);
    }

    @Override // X.C1841170xu4
    public final C0MR9 LJIIJJI() {
        Boolean boolValueOf;
        int i = ABTestSelectPanelUIRefactor.LIZ;
        CreateGroupParams createGroupParams = this.g;
        if (createGroupParams != null) {
            boolValueOf = Boolean.valueOf(createGroupParams.isFullScreen());
        } else {
            boolValueOf = null;
        }
        final boolean zLIZIZ = ABTestSelectPanelUIRefactor.LIZIZ(!C098S.LIZIZ(boolValueOf));
        return new C0M2X(zLIZIZ) { // from class: X.0M2Y
            public final InterfaceC1838620xpx LIZLLL;
            public final C1843510xxq LJ;
            public final int LJFF;

            @Override // X.AbstractC555800LkF, X.C0MRD
            public final InterfaceC1838620xpx LIZ() {
                return this.LIZLLL;
            }

            @Override // X.AbstractC555800LkF, X.C0MRD
            public final InterfaceC1838610xpw LIZIZ() {
                return this.LJ;
            }

            {
                PickerTitleTagRender pickerTitleTagRenderLJIIL = C1754270vdu.LJFF().LJIIL("create_group", zLIZIZ);
                this.LIZLLL = pickerTitleTagRenderLJIIL instanceof InterfaceC1838620xpx ? pickerTitleTagRenderLJIIL : null;
                this.LJ = new C1843510xxq(false);
                this.LJFF = 10;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
            @Override // X.AbstractC555800LkF
            public final void LJIILIIL(C1842120xvb model) {
                ?? EmptyList;
                Context context;
                InterfaceC555920LkR interfaceC555920LkRLIZ;
                List<C1842120xvb> listLIZ;
                Intrinsics.checkNotNullParameter(model, "model");
                InterfaceC1838040xp1 interfaceC1838040xp1 = this.LIZ;
                if (interfaceC1838040xp1 != null && (interfaceC555920LkRLIZ = interfaceC1838040xp1.LIZ()) != null && (listLIZ = interfaceC555920LkRLIZ.LIZ()) != null) {
                    EmptyList = new ArrayList();
                    for (Object obj : listLIZ) {
                        if (obj instanceof C1842120xvb) {
                            EmptyList.add(obj);
                        }
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (EmptyList.size() >= this.LJFF && !model.LJ) {
                    InterfaceC1838040xp1 interfaceC1838040xp12 = this.LIZ;
                    if (interfaceC1838040xp12 != null && (context = interfaceC1838040xp12.context()) != null) {
                        DuxToast.showText(context, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114926, Integer.valueOf(this.LJFF)));
                        return;
                    }
                    return;
                }
                super.LJIILIIL(model);
            }
        };
    }

    @Override // X.C1841170xu4
    public final C1843620xy1 LJIJJ() {
        return new C1843620xy1(C0FEA.LIZ(R.string.__res_0x7f111fbd), null, null, null, 496);
    }

    public static CombineFilter LJJ() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(C1841640xup.LIZIZ);
        linkedHashSet.add(C1841660xur.LIZIZ);
        linkedHashSet.add(C1841670xus.LIZIZ);
        linkedHashSet.add(C1841560xuh.LIZIZ);
        linkedHashSet.add(C580010MiC.LIZIZ);
        linkedHashSet.add(new C0LUI(FilterScope.PAGE, AFLambdaS394S0000000_36.get$arr$(61)));
        return new CombineFilter(CollectionsKt___CollectionsKt.toList(linkedHashSet));
    }

    @Override // X.C1841170xu4
    public final C1841750xv0 LJIIIZ() {
        C1838650xq0 c1838650xq0 = new C1838650xq0(this.e, this.f, this.g, this.h, this.i, this.j);
        this.k = c1838650xq0;
        C1841750xv0 c1841750xv0 = new C1841750xv0();
        Intrinsics.checkNotNull(c1838650xq0);
        c1841750xv0.LIZ = CollectionsKt__CollectionsJVMKt.listOf(c1838650xq0);
        return c1841750xv0;
    }

    @Override // X.C1841170xu4
    public final C1841760xv1 LJIIL() {
        C1841760xv1 c1841760xv1 = new C1841760xv1();
        c1841760xv1.LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1838680xq3[]{new C1838520xpn(this.e, this.f, this.g, this.h, this.i, this.j), new C1838530xpo(this.e, this.f)});
        return c1841760xv1;
    }

    @Override // X.C1841170xu4
    public final C1841790xv4 LJIILIIL() {
        C1841790xv4 c1841790xv4 = new C1841790xv4();
        C572480MQp c572480MQp = new C572480MQp();
        c572480MQp.LIZIZ = AFLambdaS426S0000000_13.get$arr$(25);
        c1841790xv4.LIZIZ = c572480MQp;
        C572480MQp c572480MQp2 = new C572480MQp();
        c572480MQp2.LIZIZ = AFLambdaS426S0000000_13.get$arr$(26);
        c1841790xv4.LIZ = c572480MQp2;
        return c1841790xv4;
    }

    @Override // X.C1841170xu4
    public final Map<String, String> LJIILLIIL() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("page", "CreateGroupPickerLauncher"), TuplesKt.to("enter_from", this.e), TuplesKt.to("enter_method", this.f));
    }

    @Override // X.C1841170xu4
    public final void onDestroy() {
        InterfaceC1838030xp0 interfaceC1838030xp0LIZIZ;
        Dialog dialog;
        SharePackage sharePackage;
        super.onDestroy();
        InterfaceC1838040xp1 interfaceC1838040xp1 = this.b;
        if (interfaceC1838040xp1 != null && (interfaceC1838030xp0LIZIZ = interfaceC1838040xp1.LIZIZ()) != null && (dialog = interfaceC1838030xp0LIZIZ.dialog()) != null) {
            ILegacyService iLegacyServiceLJFF = C1754270vdu.LJFF();
            ShareParams shareParams = this.j;
            if (shareParams != null) {
                sharePackage = shareParams.c;
            } else {
                sharePackage = null;
            }
            iLegacyServiceLJFF.LJJIZ(dialog, 3, sharePackage);
        }
        EventBusWrapper.post(new C1841050xts());
        EventBusWrapper.unregister(this);
    }

    @Override // X.C1841170xu4
    public final C1843580xxx LJIJ() {
        C559780Lqf c559780LqfLJIL = C1754270vdu.LJFF().LJIL();
        List listListOf = null;
        if (!(c559780LqfLJIL instanceof C0LUQ)) {
            c559780LqfLJIL = null;
        }
        String strLIZ = C0FEA.LIZ(R.string.__res_0x7f1126ef);
        C1841530xue c1841530xue = new C1841530xue(0);
        if (c559780LqfLJIL != null) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C0LUN(c559780LqfLJIL, LJJ(), new C1842060xvV(true, false, (Function3) AFLambdaS475S0000000_13.get$arr$(7), (Function1) null, 24), 20));
        }
        return new C1843580xxx(null, null, strLIZ, false, null, c1841530xue, listListOf, false, 7287);
    }

    @Override // X.C1841170xu4
    public final void onCreate() {
        SharePackage sharePackage;
        String str;
        InterfaceC1838030xp0 interfaceC1838030xp0LIZIZ;
        Dialog dialog;
        SharePackage sharePackage2;
        SharePackage sharePackage3;
        super.onCreate();
        String string = null;
        IMLog2.LJIIJ(IMModuleTag.PICKER, "CreateGroupPickerLauncher onCreate", null);
        EventBusWrapper.register(this);
        EventBusWrapper.post(new C1841050xts());
        InterfaceC1838040xp1 interfaceC1838040xp1 = this.b;
        if (interfaceC1838040xp1 != null && (interfaceC1838030xp0LIZIZ = interfaceC1838040xp1.LIZIZ()) != null && (dialog = interfaceC1838030xp0LIZIZ.dialog()) != null) {
            ILegacyService iLegacyServiceLJFF = C1754270vdu.LJFF();
            ShareParams shareParams = this.j;
            if (shareParams != null) {
                sharePackage2 = shareParams.c;
            } else {
                sharePackage2 = null;
            }
            iLegacyServiceLJFF.LJJIZ(dialog, 1, sharePackage2);
            ILegacyService iLegacyServiceLJFF2 = C1754270vdu.LJFF();
            ShareParams shareParams2 = this.j;
            if (shareParams2 != null) {
                sharePackage3 = shareParams2.c;
            } else {
                sharePackage3 = null;
            }
            iLegacyServiceLJFF2.LJJIZ(dialog, 2, sharePackage3);
        }
        ShareParams shareParams3 = this.j;
        if (shareParams3 != null && (sharePackage = shareParams3.c) != null) {
            Bundle extras = sharePackage.getExtras();
            if (extras != null) {
                string = extras.getString("expect_mob_event_name");
            }
            if (this.g != null) {
                str = "create_group";
            } else {
                str = "search_share";
                if (Intrinsics.areEqual(string, "share_live")) {
                    return;
                }
            }
            ImTask.callInBackground("CreateGroupPicker_logShare", new ACallableS21S1100000_36(sharePackage, str, 6));
        }
    }

    @Override // X.C1841170xu4
    public final C0MQE LJIIZILJ() {
        ArrayList arrayList = new ArrayList();
        CombineFilter combineFilterLJJ = LJJ();
        ArrayList arrayList2 = new ArrayList();
        C1842060xvV c1842060xvV = new C1842060xvV(true, false, (Function3) AFLambdaS475S0000000_13.get$arr$(6), (Function1) null, 24);
        arrayList2.add(new C0LUG(new RecommendDataSource(), combineFilterLJJ, null, c1842060xvV, 3, 30000, 68));
        arrayList2.add(new C0LUG(new RecentOneDayDataSource(), combineFilterLJJ, new C1841430xuU(), c1842060xvV, 30000, 30000, 64));
        arrayList2.add(new C0LUG(new RecommendDataSource(), combineFilterLJJ, null, c1842060xvV, 30000, 30000, 68));
        arrayList2.add(new C0LUG(new RecentDataSource(), combineFilterLJJ, new C1841430xuU(), c1842060xvV, 25, 30000, 64));
        arrayList.add(new C0LUG(new CombineDataSource(arrayList2), null, null, new C0LUD(), 25, 30000, 70));
        arrayList.add(new C0LUG(new C1845260y0f(0), combineFilterLJJ, new C1841420xuT(), c1842060xvV, 30000, 30000, 64));
        return new C0MQE(CollectionsKt__CollectionsJVMKt.listOf(new C572400MQh("", arrayList, null, null, 12)), null, 14);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(sticky = false, threadMode = ThreadMode.MAIN)
    public final void onF2fEvent(C1376610lom event) {
        C1070370dqq c1070370dqq;
        Long lSafeToLong;
        Dialog dialog;
        InterfaceC1838040xp1 interfaceC1838040xp1;
        InterfaceC1838030xp0 interfaceC1838030xp0LIZIZ;
        InterfaceC1838030xp0 interfaceC1838030xp0LIZIZ2;
        String name;
        Intrinsics.checkNotNullParameter(event, "event");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(event.LIZ);
        Dialog dialog2 = null;
        if (conversationLJII != null) {
            c1070370dqq = new C1070370dqq();
            c1070370dqq.LIZJ = conversationLJII.getConversationId();
            c1070370dqq.LIZLLL = Long.valueOf(conversationLJII.getConversationShortId());
            c1070370dqq.LJFF = ConversationExtKt.LJJJJ(conversationLJII);
            ConversationCoreInfo coreInfo = conversationLJII.getCoreInfo();
            if (coreInfo == null || (name = coreInfo.getName()) == null) {
                name = "";
            }
            c1070370dqq.LJ = name;
            c1070370dqq.LIZIZ = GroupCreateFrom.F2F;
        } else {
            c1070370dqq = new C1070370dqq();
            String str = event.LIZ;
            c1070370dqq.LIZJ = str;
            if (str != null) {
                lSafeToLong = ExtKt.safeToLong(str);
            } else {
                lSafeToLong = null;
            }
            c1070370dqq.LIZLLL = lSafeToLong;
            c1070370dqq.LJFF = "0";
            c1070370dqq.LIZIZ = GroupCreateFrom.F2F;
        }
        InterfaceC1838040xp1 interfaceC1838040xp12 = this.b;
        if (interfaceC1838040xp12 != null && (interfaceC1838030xp0LIZIZ2 = interfaceC1838040xp12.LIZIZ()) != null) {
            dialog = interfaceC1838030xp0LIZIZ2.dialog();
        } else {
            dialog = null;
        }
        if (dialog instanceof BottomSheetDialog) {
            dialog2 = dialog;
        }
        Function2<AbstractC1838200xpH, BottomSheetDialog, Unit> function2 = this.h;
        if (function2 != 0) {
            function2.invoke(c1070370dqq, dialog2);
        }
        if (C1754270vdu.LIZLLL().LJIIJJI()) {
            CreateGroupParams createGroupParams = this.g;
            if ((createGroupParams != null && createGroupParams.getNotDismiss()) || (interfaceC1838040xp1 = this.b) == null || (interfaceC1838030xp0LIZIZ = interfaceC1838040xp1.LIZIZ()) == null) {
                return;
            }
            interfaceC1838030xp0LIZIZ.finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CreateGroupPickerLauncher(Integer num, String str, String str2, CreateGroupParams createGroupParams, Function2<? super AbstractC1838200xpH, ? super BottomSheetDialog, Unit> function2, ChatEnterParams chatEnterParams, ShareParams shareParams) {
        this.d = num;
        this.e = str;
        this.f = str2;
        this.g = createGroupParams;
        this.h = function2;
        this.i = chatEnterParams;
        this.j = shareParams;
    }
}
