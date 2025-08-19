package com.ss.android.ugc.aweme.socialnotice.quick.vm;

import X.C0LRA;
import X.C1387840m6t;
import X.C159X;
import X.C15AV;
import X.C205160159n;
import X.C2241141Cgv;
import X.C2241431ChO;
import X.C823310WBi;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeBusinessTabStruct;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import com.ss.android.ugc.aweme.socialnotice.expriment.HighFansOtherTabOpt;
import com.ss.android.ugc.aweme.socialnotice.expriment.MineDanmakuNoticeAB;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS514S0200000_41;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes37.dex */
public final class NoticeTagFilterVM extends BaseNoticeVM<C15AV> {
    public C159X e;
    public boolean f = true;
    public boolean g = true;

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.vm.BaseNoticeVM
    public final C0LRA dl1() {
        return new C15AV(0);
    }

    public NoticeTagFilterVM() {
        C205160159n.LIZIZ();
    }

    public final void fl1() {
        List<C159X> list = bl1().LIZ;
        if (list != null && !list.isEmpty() && this.g) {
            this.g = false;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((C159X) it.next()).LIZJ(false);
            }
        }
    }

    public final void gl1(C159X c159x) {
        if (c159x != null && this.f) {
            this.f = false;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("tab_name", c159x.LJ);
            eventMapBuilderNewBuilder.appendParam("enter_from", C2241431ChO.LIZIZ(this.c));
            C823310WBi.LIZ("notification_comment_page_show", eventMapBuilderNewBuilder);
            if (c159x.LIZJ == NoticeConstantsHelper.LJIIJ() || c159x.LIZJ == NoticeConstantsHelper.LJIIJJI()) {
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("account_type", "zanshang");
                eventMapBuilderNewBuilder2.appendParam("sub_tab_name", c159x.LJ);
                eventMapBuilderNewBuilder2.appendParam("enter_from", C2241431ChO.LIZIZ(this.c));
                C823310WBi.LIZ("enter_notification_notice_sub_tab", eventMapBuilderNewBuilder2);
            }
        }
    }

    public final void hl1(NoticeResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        List<NoticeBusinessTabStruct> list = response.businessSubTabList;
        if (HighFansOtherTabOpt.LIZ()) {
            boolean z = false;
            if (list != null && !list.isEmpty() && C2241431ChO.LJ(this.c) == NoticeConstantsHelper.LJIIIZ()) {
                List<C159X> list2 = bl1().LIZ;
                if (list2 == null || list2.isEmpty()) {
                    z = true;
                }
                if (z) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(((NoticeBusinessTabStruct) it.next()).LIZ()));
                    }
                    int[] intArray = CollectionsKt___CollectionsKt.toIntArray(arrayList);
                    NoticeManager.LIZ("NoticeTagFilterVM_tryShowOtherSubTabFromResponse", Arrays.copyOf(intArray, intArray.length));
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (NoticeBusinessTabStruct noticeBusinessTabStruct : list) {
                    Intrinsics.checkNotNull(noticeBusinessTabStruct);
                    int iLIZ = C2241431ChO.LIZ(this.c);
                    Intrinsics.checkNotNullParameter(noticeBusinessTabStruct, "<this>");
                    String strLIZIZ = noticeBusinessTabStruct.LIZIZ();
                    if (strLIZIZ == null) {
                        strLIZIZ = "";
                    }
                    arrayList2.add(new C159X(iLIZ, strLIZIZ, noticeBusinessTabStruct.LIZ(), noticeBusinessTabStruct.LIZJ()));
                }
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
                if (!Intrinsics.areEqual(bl1().LIZ, mutableList)) {
                    setState(new ALambdaS925S0100000_41(mutableList, (List<String>) 112));
                    new ALambdaS925S0100000_41(this, 111).invoke(bl1());
                    fl1();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.vm.BaseNoticeVM
    public final void el1(QContext qContext, C2241141Cgv nContext) {
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(nContext, "nContext");
        ArrayList arrayList = new ArrayList();
        int i = -1;
        if (C2241431ChO.LIZ(nContext) == 3) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            int iLIZ = C2241431ChO.LIZ(this.c);
            String string = applicationContext.getString(R.string.__res_0x7f110ba6);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            arrayList.add(new C159X(iLIZ, string, NoticeConstantsHelper.LJFF(), null));
            int iLIZ2 = C2241431ChO.LIZ(this.c);
            String string2 = applicationContext.getString(R.string.__res_0x7f110baa);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            arrayList.add(new C159X(iLIZ2, string2, -101, null));
            int iLIZ3 = C2241431ChO.LIZ(this.c);
            String string3 = applicationContext.getString(R.string.__res_0x7f110ba7);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            arrayList.add(new C159X(iLIZ3, string3, 520, null));
            C1387840m6t.LIZ.getClass();
            if (((Boolean) MineDanmakuNoticeAB.LIZ.getValue()).booleanValue()) {
                int iLIZ4 = C2241431ChO.LIZ(this.c);
                String string4 = applicationContext.getString(R.string.__res_0x7f110b4c);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                arrayList.add(new C159X(iLIZ4, string4, -102, null));
            }
        } else if (C2241431ChO.LIZ(nContext) == 8 && !HighFansOtherTabOpt.LIZ() && NoticeConstantsHelper.LJIIJJI() != -1) {
            Context applicationContext2 = AppContextManager.INSTANCE.getApplicationContext();
            int iLIZ5 = C2241431ChO.LIZ(this.c);
            String string5 = applicationContext2.getString(R.string.__res_0x7f110ba8);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            arrayList.add(new C159X(iLIZ5, string5, NoticeConstantsHelper.LJIIJ(), null));
            int iLIZ6 = C2241431ChO.LIZ(this.c);
            String string6 = applicationContext2.getString(R.string.__res_0x7f110ba9);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            arrayList.add(new C159X(iLIZ6, string6, NoticeConstantsHelper.LJIIJJI(), null));
        }
        Ref.IntRef intRef = new Ref.IntRef();
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (((C159X) it.next()).LIZJ == nContext.b.LIZIZ) {
                i = i2;
                break;
            }
            i2++;
        }
        intRef.element = i;
        if (i < 0) {
            intRef.element = 0;
        }
        setState(new ALambdaS514S0200000_41((List) arrayList, (List<C159X>) intRef, (Ref.IntRef) 10));
        new ALambdaS925S0100000_41(this, 111).invoke(bl1());
        fl1();
    }
}
