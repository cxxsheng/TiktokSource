package com.ss.android.ugc.aweme.im.share.sharelist;

import X.C0FQE;
import X.C0FRT;
import X.C0K4F;
import X.C1082370eAC;
import X.C1082520eAR;
import X.C1082710eAk;
import X.C1089980eMT;
import X.C1754270vdu;
import X.C1846690y2y;
import X.C1855070yGU;
import X.C1856520yIp;
import X.C391060FEv;
import X.InterfaceC1727610uwu;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.internal.ILegacyService;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbImShareCandidateReduceExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbTestUnReadFeedExp;
import com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelper;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.share.abtest.IMAbSharePanelVerticalExp;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMShareContactListRefactorExp;
import com.ss.android.ugc.aweme.im.share.sharelist.contacts.IMShareFakeRecentContact;
import com.ss.android.ugc.aweme.im.share.utils.IMShareUtils;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS23S1400000_24;
import kotlin.jvm.internal.ALambdaS54S1300000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* loaded from: classes18.dex */
public final class IMShareContactsPresenter implements ByteXGenericLifecycleObserver {
    public IUserActiveViewModel a;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        IUserActiveViewModel iUserActiveViewModel = this.a;
        if (iUserActiveViewModel != null) {
            iUserActiveViewModel.Dz0();
        }
        this.a = null;
    }

    public final void LIZ(Fragment fragment, List<? extends IMContact> contacts, String from) {
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        Intrinsics.checkNotNullParameter(from, "from");
        IMModuleTag iMModuleTag = IMModuleTag.NEW_SHARE_PANEL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initUserActiveStatus from ");
        sb.append(from);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        ILegacyService iLegacyServiceLJFF = C1754270vdu.LJFF();
        UserActiveFetchScene userActiveFetchScene = UserActiveFetchScene.SHARE_PANEL_PULL;
        IUserActiveViewModel userViewModel = iLegacyServiceLJFF.getUserViewModel(fragment, userActiveFetchScene);
        this.a = userViewModel;
        if (userViewModel == null) {
            CrashlyticsWrapper.log("test", "initUserActiveStatus failed because viewModel is null");
        } else {
            userViewModel.l80(new ArrayList(contacts), userActiveFetchScene, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v86, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme] */
    /* JADX WARN: Type inference failed for: r4v3, types: [X.0FPO] */
    public final void LIZIZ(C1082370eAC config, String str, Function1<? super List<IMContact>, Unit> function1) {
        Aweme awemeExtractAwemeFromSharePackage;
        String string;
        String shareUniqueId;
        int iLIZIZ;
        String shareUniqueId2;
        List<String> list;
        String string2;
        List mutableList;
        Bundle extras;
        String string3;
        String string4;
        String string5;
        Bundle extras2;
        Bundle extras3;
        IMModuleTag iMModuleTag = IMModuleTag.NEW_SHARE_PANEL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("internalLoadAllContacts from ");
        sb.append(str);
        String shareUniqueId3 = null;
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        ALambdaS54S1300000_24 aLambdaS54S1300000_24 = new ALambdaS54S1300000_24(str, (String) this, (IMShareContactsPresenter) config, (C1082370eAC) function1, (Function1<? super List<IMContact>, Unit>) 3);
        Intrinsics.checkNotNullParameter(config, "config");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getShare().screenStart(platformAbility.getShare().getSHARE_IM_LOAD_TIME());
        ArrayList<String> arrayList = IMShareContactListRefactorExp.LIZ;
        String str2 = "";
        if (IMShareContactListRefactorExp.LIZIZ(config.LJIIL)) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            SharePackage sharePackage = config.LIZLLL;
            if (sharePackage != null && platformAbility.getShare().isAwemeSharePackage(sharePackage)) {
                objectRef.element = platformAbility.getShare().extractAwemeFromSharePackage(sharePackage);
            }
            SharePackage sharePackage2 = config.LIZLLL;
            if (sharePackage2 == null || (extras3 = sharePackage2.getExtras()) == null || (string3 = extras3.getString("enter_from", "")) == null) {
                string3 = "";
            }
            ArrayList arrayList2 = new ArrayList();
            Long lLIZIZ = AbTestUnReadFeedExp.LIZ.LIZIZ((Aweme) objectRef.element, string3);
            if (lLIZIZ == null || (string4 = lLIZIZ.toString()) == null) {
                string4 = "";
            }
            InterfaceC1727610uwu detailFeed = platformAbility.getDetailFeed();
            Aweme aweme = (Aweme) objectRef.element;
            if (aweme == null || (string5 = aweme.getShareUniqueId()) == null) {
                SharePackage sharePackage3 = config.LIZLLL;
                if (sharePackage3 != null && (extras2 = sharePackage3.getExtras()) != null) {
                    string5 = extras2.getString("share_preload_single_id");
                } else {
                    string5 = null;
                }
            }
            List<IMContact> listLIZLLL = detailFeed.LIZLLL(string5);
            if (listLIZLLL == null) {
                C1846690y2y c1846690y2y = C1846690y2y.LIZIZ;
                InterfaceC1727610uwu detailFeed2 = platformAbility.getDetailFeed();
                Aweme aweme2 = (Aweme) objectRef.element;
                if (aweme2 != null) {
                    shareUniqueId3 = aweme2.getShareUniqueId();
                }
                List<IMContact> listLIZIZ = detailFeed2.LIZIZ(shareUniqueId3);
                if (listLIZIZ == null) {
                    listLIZIZ = CollectionsKt__CollectionsKt.emptyList();
                }
                c1846690y2y.addExternalDataSource(CollectionsKt__CollectionsJVMKt.listOf(new C391060FEv(listLIZIZ)));
                String str3 = config.LJIIL;
                if (str3 != null) {
                    str2 = str3;
                }
                C1856520yIp.LIZ(str2, new ALambdaS23S1400000_24((List) arrayList2, (List<IMContact>) config, (C1082370eAC) aLambdaS54S1300000_24, (Function1<? super List<IMContact>, Unit>) objectRef, (Ref.ObjectRef<Aweme>) string4, (String) 2));
                return;
            }
            arrayList2.addAll(listLIZLLL);
            C1082520eAR.LIZ(config, "list_non_null", aLambdaS54S1300000_24, (Aweme) objectRef.element, string4, arrayList2);
            return;
        }
        SharePackage sharePackage4 = config.LIZLLL;
        if (sharePackage4 != null && platformAbility.getShare().isAwemeSharePackage(sharePackage4)) {
            awemeExtractAwemeFromSharePackage = platformAbility.getShare().extractAwemeFromSharePackage(sharePackage4);
        } else {
            awemeExtractAwemeFromSharePackage = null;
        }
        SharePackage sharePackage5 = config.LIZLLL;
        if (sharePackage5 == null || (extras = sharePackage5.getExtras()) == null || (string = extras.getString("enter_from", "")) == null) {
            string = "";
        }
        ArrayList arrayList3 = new ArrayList();
        if (!platformAbility.getShare().isDialogB() && config.LJ) {
            List listLIZJ = IMShareUtils.LIZJ(platformAbility.getFlowBiz().LJ(awemeExtractAwemeFromSharePackage, string));
            if (listLIZJ != null) {
                ArrayList arrayList4 = new ArrayList();
                Iterator it = ((ArrayList) listLIZJ).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    ImSharePanelPopoverHelper.LIZ.getClass();
                    if (!ImSharePanelPopoverHelper.LIZJ((IMContact) next)) {
                        arrayList4.add(next);
                    }
                }
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4);
            } else {
                mutableList = null;
            }
            IMModuleTag iMModuleTag2 = IMModuleTag.NEW_SHARE_PANEL;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getRecentShareContact list=");
            sb2.append(mutableList);
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            if (mutableList != null && (!mutableList.isEmpty()) && mutableList.size() > 1) {
                arrayList3.add(new IMShareFakeRecentContact(mutableList));
            }
        }
        Long lLIZIZ2 = AbTestUnReadFeedExp.LIZ.LIZIZ(awemeExtractAwemeFromSharePackage, string);
        if (lLIZIZ2 != null && (string2 = lLIZIZ2.toString()) != null) {
            str2 = string2;
        }
        PlatformAbility platformAbility2 = PlatformAbility.LIZIZ;
        InterfaceC1727610uwu detailFeed3 = platformAbility2.getDetailFeed();
        if (awemeExtractAwemeFromSharePackage != null) {
            shareUniqueId = awemeExtractAwemeFromSharePackage.getShareUniqueId();
        } else {
            shareUniqueId = null;
        }
        List<IMContact> listLIZLLL2 = detailFeed3.LIZLLL(shareUniqueId);
        if (listLIZLLL2 == null) {
            C1089980eMT c1089980eMT = IMAbSharePanelVerticalExp.LIZ;
            int iLIZIZ2 = IMAbSharePanelVerticalExp.LIZIZ(arrayList3.size() + 1, config.LJIIL);
            final ALambdaS23S1400000_24 aLambdaS23S1400000_24 = new ALambdaS23S1400000_24((List) arrayList3, (List<IMContact>) config, (C1082370eAC) aLambdaS54S1300000_24, (Function1<? super List<IMContact>, Unit>) awemeExtractAwemeFromSharePackage, (Aweme) str2, (String) 1);
            C1082710eAk c1082710eAk = new C1082710eAk();
            c1082710eAk.LJIIIIZZ = awemeExtractAwemeFromSharePackage;
            c1082710eAk.LJIIIZ = string;
            InterfaceC1727610uwu detailFeed4 = platformAbility2.getDetailFeed();
            if (awemeExtractAwemeFromSharePackage != null) {
                shareUniqueId2 = awemeExtractAwemeFromSharePackage.getShareUniqueId();
            } else {
                shareUniqueId2 = null;
            }
            c1082710eAk.LJIIJ = detailFeed4.LIZIZ(shareUniqueId2);
            c1082710eAk.LIZ = iLIZIZ2;
            ?? r4 = new IImContactService.ILoadCallback() { // from class: X.0FPO
                @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
                public final void onLoadSuccess(List<IMContact> list2) {
                    Intrinsics.checkNotNullParameter(list2, "list");
                    aLambdaS23S1400000_24.invoke(list2);
                }

                @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
                public final void onLoadError(Throwable t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("loadShareUsers onLoadError t=");
                    sb3.append(t2.getMessage());
                    IMLog.LIZJ(StringBuilderCache.release(sb3));
                    aLambdaS23S1400000_24.invoke(new ArrayList());
                }
            };
            RelationFilterParams relationFilterParams = new RelationFilterParams(1, c1082710eAk.LJ);
            relationFilterParams.LJFF = false;
            relationFilterParams.LJI = c1082710eAk.LIZJ;
            relationFilterParams.LJIJJ = c1082710eAk.LIZIZ;
            relationFilterParams.LIZJ = c1082710eAk.LJFF;
            ArrayList arrayList5 = new ArrayList();
            if (c1082710eAk.LJI) {
                arrayList5.add(C0FQE.LIZ());
            }
            List<String> list2 = c1082710eAk.LJII;
            if (list2 != null) {
                arrayList5.addAll(list2);
            }
            relationFilterParams.LJIILIIL = arrayList5;
            relationFilterParams.LJJIJL = c1082710eAk.LJIIJ;
            relationFilterParams.LJJIIZ = C1855070yGU.LIZIZ.LIZJ().LJIIL(C0FRT.LIZ);
            Aweme aweme3 = c1082710eAk.LJIIIIZZ;
            relationFilterParams.LJJIJ = aweme3;
            relationFilterParams.LJJIJIIJI = c1082710eAk.LJIIIZ;
            if (aweme3 != null) {
                list = aweme3.shareRankSecUidList;
            } else {
                list = null;
            }
            relationFilterParams.LJJIJIIJIL = list;
            if (AbImShareCandidateReduceExp.LIZ().LIZ()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Aweme aweme4 = c1082710eAk.LJIIIIZZ;
                if (aweme4 != null) {
                    shareUniqueId3 = aweme4.triangleShareListRankMap;
                }
                for (Map.Entry entry : C0K4F.LIZ(shareUniqueId3).entrySet()) {
                    Float floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(String.valueOf(entry.getValue()));
                    if (floatOrNull != null) {
                        linkedHashMap.put(entry.getKey(), Float.valueOf(floatOrNull.floatValue()));
                    }
                }
                relationFilterParams.LJJIJIL = MapsKt__MapsKt.toMap(CollectionsKt___CollectionsKt.sortedWith(MapsKt___MapsKt.toList(linkedHashMap), new Comparator() { // from class: X.02BN
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t2, T t3) {
                        return ComparisonsKt__ComparisonsKt.compareValues(Float.valueOf(((Number) ((Pair) t3).getSecond()).floatValue()), Float.valueOf(((Number) ((Pair) t2).getSecond()).floatValue()));
                    }
                }));
            }
            relationFilterParams.LJJIFFI = true;
            C1754270vdu.LJFF().LJIIZILJ(c1082710eAk.LIZLLL, relationFilterParams, r4, c1082710eAk.LIZ);
            return;
        }
        arrayList3.addAll(listLIZLLL2);
        C1089980eMT c1089980eMT2 = IMAbSharePanelVerticalExp.LIZ;
        if (IMAbSharePanelVerticalExp.LIZ(config.LJIIL) > 0 && arrayList3.size() > IMAbSharePanelVerticalExp.LIZIZ(0, r1) - 1) {
            int size = arrayList3.size() - iLIZIZ;
            for (int i = 0; i < size; i++) {
                CollectionsKt__MutableCollectionsKt.removeLast(arrayList3);
            }
        }
        C1082520eAR.LIZ(config, "list_non_null", aLambdaS54S1300000_24, awemeExtractAwemeFromSharePackage, str2, arrayList3);
    }
}
