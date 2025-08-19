package com.ss.android.ugc.aweme.im.sdk.share.utils;

import X.C1081910e9S;
import X.C1082780eAr;
import X.C1750190vXK;
import X.C970203k1;
import X.InterfaceC1081840e9L;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.relationpanel.IMShareFlowContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.ALambdaS938S0100000_1;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes18.dex */
public final class ImSharePanelPopoverHelper implements InterfaceC1081840e9L {
    public static DuxPopover LIZJ;
    public static final ImSharePanelPopoverHelper LIZ = new ImSharePanelPopoverHelper();
    public static final int LIZIZ = UExKt.LIZIZ(8);
    public static int LIZLLL = -1;

    public static void LJ(List list) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ImSharePanelPopoverHelper$recoverSharePanelRemoved$1(list, null), 2, null);
    }

    public static C1082780eAr LIZIZ(IMContact iMContact) {
        if (iMContact instanceof IMUser) {
            C1082780eAr c1082780eAr = new C1082780eAr(null, null, null, 0);
            c1082780eAr.LJII(iMContact.getSecUid());
            c1082780eAr.LJI(1);
            return c1082780eAr;
        }
        if (iMContact instanceof IMConversation) {
            C1082780eAr c1082780eAr2 = new C1082780eAr(null, null, null, 0);
            c1082780eAr2.LJFF(String.valueOf(((IMConversation) iMContact).getConversationShortId()));
            c1082780eAr2.LJI(2);
            return c1082780eAr2;
        }
        if (iMContact instanceof IMShareFlowContact) {
            C1082780eAr c1082780eAr3 = new C1082780eAr(null, null, null, 0);
            c1082780eAr3.LJI(1);
            c1082780eAr3.LJII(iMContact.getSecUid());
            c1082780eAr3.LJ();
            return c1082780eAr3;
        }
        return null;
    }

    public static boolean LIZJ(IMContact iMContact) {
        if (iMContact == null) {
            return false;
        }
        if (iMContact instanceof IMUser) {
            IMKevaConfig.Companion.getClass();
            Set<String> sharePanelRemovedUserIdList = C1750190vXK.LIZ().getSharePanelRemovedUserIdList();
            if (sharePanelRemovedUserIdList == null || !sharePanelRemovedUserIdList.contains(iMContact.getSecUid())) {
                return false;
            }
        } else if (iMContact instanceof IMConversation) {
            IMKevaConfig.Companion.getClass();
            Set<String> sharePanelRemovedConvIdList = C1750190vXK.LIZ().getSharePanelRemovedConvIdList();
            if (sharePanelRemovedConvIdList == null || !sharePanelRemovedConvIdList.contains(String.valueOf(((IMConversation) iMContact).getConversationShortId()))) {
                return false;
            }
        } else {
            if (!(iMContact instanceof IMShareFlowContact)) {
                return false;
            }
            IMKevaConfig.Companion.getClass();
            Set<Integer> sharePanelRemovedBusTypeList = C1750190vXK.LIZ().getSharePanelRemovedBusTypeList();
            if (sharePanelRemovedBusTypeList == null || !sharePanelRemovedBusTypeList.contains(1)) {
                return false;
            }
        }
        return true;
    }

    public static void LJI(List list) {
        Set<String> mutableSet;
        Set<String> mutableSet2;
        if (list != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : list) {
                Integer numLIZJ = ((C1082780eAr) obj).LIZJ();
                Object arrayList = linkedHashMap.get(numLIZJ);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(numLIZJ, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            IMKevaConfig.Companion.getClass();
            IMKevaConfig iMKevaConfigLIZ = C1750190vXK.LIZ();
            List list2 = (List) linkedHashMap.get(1);
            if (list2 != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((C1082780eAr) it.next()).LIZLLL());
                }
                mutableSet = CollectionsKt___CollectionsKt.toMutableSet(arrayList2);
            } else {
                mutableSet = null;
            }
            iMKevaConfigLIZ.setSharePanelRemovedUserIdList(mutableSet);
            IMKevaConfig.Companion.getClass();
            IMKevaConfig iMKevaConfigLIZ2 = C1750190vXK.LIZ();
            List list3 = (List) linkedHashMap.get(2);
            if (list3 != null) {
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((C1082780eAr) it2.next()).LIZIZ());
                }
                mutableSet2 = CollectionsKt___CollectionsKt.toMutableSet(arrayList3);
            } else {
                mutableSet2 = null;
            }
            iMKevaConfigLIZ2.setSharePanelRemovedConvIdList(mutableSet2);
            IMLog2.LJIIJ(IMModuleTag.SHARE_PANEL_REMOVE, "updateRemoveSharePanelInfo: " + list, null);
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                arrayList4.add(Integer.valueOf(((C1082780eAr) it3.next()).LIZ()));
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator it4 = arrayList4.iterator();
            while (it4.hasNext()) {
                Object next = it4.next();
                if (((Number) next).intValue() != 0) {
                    arrayList5.add(next);
                }
            }
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setSharePanelRemovedBusTypeList(CollectionsKt___CollectionsKt.toMutableSet(arrayList5));
        }
        IMModuleTag iMModuleTag = IMModuleTag.SHARE_PANEL_REMOVE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zyh flow updateRemoveSharePanelInfo: ");
        sb.append(list);
        sb.append(" biz");
        IMKevaConfig.Companion.getClass();
        sb.append(C1750190vXK.LIZ().getSharePanelRemovedBusTypeList());
        sb.append(' ');
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    public static void LJFF(IMContact iMContact, String str) {
        IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getShareService().LJJJJLL(iMContact, "", "remove share contact", str);
    }

    public static boolean LIZLLL(int i, String str) {
        Set<String> sharePanelRemovedConvIdList;
        Set<Integer> sharePanelRemovedBusTypeList;
        if (str == null) {
            return false;
        }
        IMKevaConfig.Companion.getClass();
        Set<String> sharePanelRemovedUserIdList = C1750190vXK.LIZ().getSharePanelRemovedUserIdList();
        if ((sharePanelRemovedUserIdList == null || !sharePanelRemovedUserIdList.contains(str)) && (((sharePanelRemovedConvIdList = C1750190vXK.LIZ().getSharePanelRemovedConvIdList()) == null || !sharePanelRemovedConvIdList.contains(str)) && ((sharePanelRemovedBusTypeList = C1750190vXK.LIZ().getSharePanelRemovedBusTypeList()) == null || !sharePanelRemovedBusTypeList.contains(Integer.valueOf(i))))) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1081840e9L
    public final void LIZ(final int i, final C1081910e9S c1081910e9S, final Function0 function0, final Function1 function1, final Function2 function2) {
        View view;
        View.OnLongClickListener onLongClickListener = new View.OnLongClickListener() { // from class: X.0eAq
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view2);
                }
                OperateMonitor.onLongClick(view2, ViewOnLongClickListenerC1082770eAq.class.getName());
                return LIZ(this, view2);
            }

            /* JADX WARN: Removed duplicated region for block: B:68:0x01b7  */
            /* JADX WARN: Removed duplicated region for block: B:79:0x01e8  */
            /* JADX WARN: Removed duplicated region for block: B:80:0x01ea  */
            /* JADX WARN: Removed duplicated region for block: B:87:0x0207 A[PHI: r6
              0x0207: PHI (r6v2 int) = (r6v1 int), (r6v4 int), (r6v4 int) binds: [B:85:0x0203, B:62:0x017e, B:64:0x0182] A[DONT_GENERATE, DONT_INLINE]] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static boolean LIZ(X.ViewOnLongClickListenerC1082770eAq r15, android.view.View r16) {
                /*
                    Method dump skipped, instructions count: 565
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.ViewOnLongClickListenerC1082770eAq.LIZ(X.0eAq, android.view.View):boolean");
            }
        };
        C970203k1 c970203k1 = c1081910e9S.LIZIZ;
        if (c970203k1 != null && (view = c970203k1.LIZ) != null) {
            LongPressEventDelegate longPressEventDelegate = new LongPressEventDelegate(view);
            longPressEventDelegate.LJ = new ALambdaS938S0100000_1(c970203k1, 22);
            longPressEventDelegate.LJIIL = AFLambdaS417S0000000_4.get$arr$(77);
            longPressEventDelegate.LIZLLL = onLongClickListener;
        }
    }
}
