package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.recent_relation;

import X.AbstractC1845060y0L;
import X.C1750190vXK;
import X.C1841550xug;
import X.C1841960xvL;
import X.C1844520xzT;
import X.C1845030y0I;
import X.C1846690y2y;
import X.C1847130y3g;
import X.C579520MhP;
import Y.ACallableS28S0110000_36;
import Y.ACallableS392S0100000_4;
import Y.ACallableS423S0100000_36;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.setting.IMShareReportRecentShareOptSettings;
import com.ss.android.ugc.aweme.im.sdk.share.helper.IMChatShareHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMSharePanelAddFlow;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SaveMixRecentShareSlice extends AbstractC1845060y0L<BaseContent> {
    public static volatile SaveMixRecentShareSlice LIZIZ;

    public static SaveMixRecentShareSlice LJI() {
        if (LIZIZ == null) {
            synchronized (SaveMixRecentShareSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SaveMixRecentShareSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.AfterSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> content, C1847130y3g shareContext) {
        IMContact.UserSource userSource;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        StringBuilder sb = new StringBuilder("zyh ttt share panel SaveMixRecentShareSlice ");
        List<IMContact> list = shareContext.LJ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((IMContact) it.next()).getDisplayName());
        }
        sb.append(arrayList);
        IMLog.i(sb.toString());
        if (!IMSharePanelAddFlow.LIZ()) {
            IMContact iMContact = (IMContact) CollectionsKt___CollectionsKt.getOrNull(shareContext.LJ, 0);
            if (iMContact != null) {
                userSource = iMContact.getUserSource();
            } else {
                userSource = null;
            }
            if (userSource == IMContact.UserSource.Flow) {
                return false;
            }
        }
        return true;
    }

    @Override // X.AbstractC1845060y0L
    public final void LJ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        IMChatShareHelper iMChatShareHelper = IMChatShareHelper.LIZ;
        List<IMContact> list = shareContext.LJ;
        iMChatShareHelper.getClass();
        Task.callInBackground(new ACallableS423S0100000_36(list, 20));
        List<IMContact> list2 = shareContext.LJ;
        if (IMChatShareHelper.LIZ()) {
            Task.callInBackground(new ACallableS28S0110000_36(list2, true, 1));
            Task.callInBackground(new ACallableS28S0110000_36(list2, false, 1));
        }
        List<IMContact> list3 = shareContext.LJ;
        if (IMChatShareHelper.LIZ() && list3 != null && !list3.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list3) {
                if (obj instanceof IMConversation) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(C1841960xvL.LIZIZ((IMContact) it.next()));
            }
            if (!arrayList3.isEmpty()) {
                IMKevaConfig.Companion.getClass();
                List<String> recentShareGroupConvIdList = C1750190vXK.LIZ().getRecentShareGroupConvIdList();
                if (recentShareGroupConvIdList == null) {
                    recentShareGroupConvIdList = CollectionsKt__CollectionsKt.emptyList();
                }
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : recentShareGroupConvIdList) {
                    if (!arrayList3.contains(obj2)) {
                        arrayList4.add(obj2);
                    }
                }
                List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4);
                mutableList.addAll(0, arrayList3);
                IMKevaConfig.Companion.getClass();
                C1750190vXK.LIZ().setRecentShareGroupConvIdList(mutableList);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("update: recent share groups list from client: ");
                sb.append(mutableList);
                C1841550xug.LIZ(StringBuilderCache.release(sb));
            }
        }
        IMChatShareHelper iMChatShareHelper2 = IMChatShareHelper.LIZ;
        List<IMContact> list4 = shareContext.LJ;
        String string = shareContext.LIZJ.getExtras().getString("enter_method");
        iMChatShareHelper2.getClass();
        if (((Boolean) IMShareReportRecentShareOptSettings.LIZ.getValue()).booleanValue()) {
            if (list4 != null) {
                arrayList = new ArrayList();
                Iterator<T> it2 = list4.iterator();
                while (it2.hasNext()) {
                    C1845030y0I c1845030y0ILIZ = C1844520xzT.LIZ((IMContact) it2.next());
                    if (c1845030y0ILIZ != null) {
                        arrayList.add(c1845030y0ILIZ);
                    }
                }
            } else {
                arrayList = null;
            }
            Task.call(new ACallableS392S0100000_4(arrayList, 22), ImThreadManager.LJFF());
            IMModuleTag iMModuleTag = IMModuleTag.SHARE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("reportRecentShareContacts: ");
            sb2.append(string);
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb2), null);
        }
        C1846690y2y.LIZIZ.LJIIJJI(shareContext.LJ);
    }
}
