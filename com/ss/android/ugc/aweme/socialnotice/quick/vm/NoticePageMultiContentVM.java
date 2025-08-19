package com.ss.android.ugc.aweme.socialnotice.quick.vm;

import X.AnonymousClass0187;
import X.C0LRA;
import X.C1364960lVz;
import X.C1365030lW6;
import X.C159Q;
import X.C15AZ;
import X.C2241141Cgv;
import X.C2241431ChO;
import X.C823310WBi;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.socialnotice.expriment.HighFansMultiTabsNoticePageExp;
import com.ss.android.ugc.aweme.socialnotice.expriment.HighFansRecommendTabNameExp;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.header.NoticeCompositeIndicatorVM;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS140S0101000_41;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes37.dex */
public final class NoticePageMultiContentVM extends BaseNoticeVM<C15AZ> {
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 205));

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.vm.BaseNoticeVM
    public final C0LRA dl1() {
        return new C15AZ(0);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.vm.BaseNoticeVM
    public final void el1(QContext qContext, C2241141Cgv nContext) {
        NoticeCompositeIndicatorVM noticeCompositeIndicatorVM;
        List<C1364960lVz> listFl1;
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(nContext, "nContext");
        int i = 1;
        if (C2241431ChO.LJI(nContext)) {
            ArrayList arrayList = new ArrayList();
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            arrayList.clear();
            String string = applicationContext.getString(R.string.__res_0x7f110bad);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (HighFansMultiTabsNoticePageExp.LIZ()) {
                string = applicationContext.getString(R.string.__res_0x7f113e68);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            if (AnonymousClass0187.LIZ != 0) {
                string = applicationContext.getString(R.string.__res_0x7f110bae);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (HighFansMultiTabsNoticePageExp.LIZ()) {
                    string = applicationContext.getString(R.string.__res_0x7f110b2f);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
            }
            arrayList.add(new C159Q(string, i));
            String string2 = applicationContext.getString(R.string.__res_0x7f110baf);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            arrayList.add(new C159Q(string2, 2));
            String string3 = applicationContext.getString(R.string.__res_0x7f110bac);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            arrayList.add(new C159Q(string3, 3));
            if (HighFansMultiTabsNoticePageExp.LIZ()) {
                String str = (String) HighFansRecommendTabNameExp.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(str, "name(...)");
                arrayList.add(new C159Q(str, 8));
            }
            if (!arrayList.isEmpty()) {
                int iLIZ = C1365030lW6.LIZ(this.c, arrayList);
                setState(new ALambdaS140S0101000_41(arrayList, (List<C159Q>) iLIZ, 6));
                fl1(iLIZ, C2241431ChO.LIZJ(this.c).getEnterMethod(), true);
                return;
            }
            return;
        }
        if (!C2241431ChO.LJFF(nContext) || (noticeCompositeIndicatorVM = (NoticeCompositeIndicatorVM) this.e.getValue()) == null || (listFl1 = noticeCompositeIndicatorVM.fl1()) == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFl1, 10));
        for (C1364960lVz c1364960lVz : listFl1) {
            Intrinsics.checkNotNullParameter(c1364960lVz, "<this>");
            arrayList2.add(new C159Q(c1364960lVz.LIZJ, c1364960lVz.LIZ, ArraysKt___ArraysKt.toList(c1364960lVz.LIZIZ)));
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        setState(new ALambdaS140S0101000_41(arrayList2, (List<C159Q>) C1365030lW6.LIZ(this.c, arrayList2), 5));
    }

    public final void fl1(int i, String str, boolean z) {
        C159Q c159q;
        boolean z2;
        String str2;
        String str3;
        if (C2241431ChO.LJI(this.c) && (c159q = (C159Q) CollectionsKt___CollectionsKt.getOrNull(bl1().LIZ, i)) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("tab_name", c159q.LIZLLL);
            eventMapBuilderNewBuilder.appendParam("enter_method", str);
            if (!Intrinsics.areEqual(str, "click_outer_push") && !Intrinsics.areEqual(str, "click_inner_push")) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                String strLIZIZ = C2241431ChO.LIZIZ(this.c);
                if (c159q.getUnreadCount() > 0) {
                    if (z) {
                        Intrinsics.areEqual(strLIZIZ, "message");
                    }
                    str3 = "number_dot";
                } else {
                    str3 = "none";
                }
                eventMapBuilderNewBuilder.appendParam("notice_type", str3);
                eventMapBuilderNewBuilder.appendParam("show_cnt", RangesKt___RangesKt.coerceAtLeast(c159q.getUnreadCount(), 0));
            }
            if (Intrinsics.areEqual(C2241431ChO.LIZIZ(this.c), "message")) {
                str2 = "message_notification_page_show";
            } else {
                str2 = "personal_homepage_notification_page_show";
            }
            C823310WBi.LIZ(str2, eventMapBuilderNewBuilder);
        }
    }
}
