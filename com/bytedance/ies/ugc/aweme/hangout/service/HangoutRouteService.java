package com.bytedance.ies.ugc.aweme.hangout.service;

import X.C1013620cNJ;
import X.C105Y;
import X.C14M1;
import X.C1BKR;
import X.C1BSK;
import X.C20293314Lw;
import X.C788130Up6;
import X.InterfaceC1146810fq8;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService;
import com.ss.android.ugc.aweme.homepage.land.router.IRouteListener;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes36.dex */
public final class HangoutRouteService implements C1BSK, IRouteListener {
    public static boolean d;
    public static final HangoutRouteService a = new HangoutRouteService();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(63));
    public static final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(62));
    public static volatile C20293314Lw e = new C20293314Lw();

    public final List<Aweme> LIZJ(List<Aweme> list) {
        final List listSplit$default;
        Intrinsics.checkNotNullParameter(list, "list");
        Bundle bundle = e.LIZ;
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        String string = bundle.getString("insert_items");
        if (string == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null || HangoutUtilsKt.LJIIJ(list, listSplit$default, (HangoutRouteService$ensureInsertItemsFirst$1) new Function2<Aweme, String, Boolean>() { // from class: com.bytedance.ies.ugc.aweme.hangout.service.HangoutRouteService$ensureInsertItemsFirst$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Boolean invoke(Aweme aweme, String str) {
                Aweme aweme2 = aweme;
                String aid = str;
                Intrinsics.checkNotNullParameter(aweme2, "aweme");
                Intrinsics.checkNotNullParameter(aid, "aid");
                return Boolean.valueOf(Intrinsics.areEqual(aweme2.getAid(), aid));
            }
        })) {
            return list;
        }
        C105Y.LIZ(this, "ensureInsertItemsFirst");
        Function1<Aweme, Boolean> function1 = new Function1<Aweme, Boolean>() { // from class: com.bytedance.ies.ugc.aweme.hangout.service.HangoutRouteService$ensureInsertItemsFirst$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Aweme aweme) {
                Aweme it = aweme;
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(CollectionsKt___CollectionsKt.contains(listSplit$default, it.getAid()));
            }
        };
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Aweme aweme : list) {
            if (((Boolean) function1.invoke(aweme)).booleanValue()) {
                arrayList2.add(aweme);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        ArrayList arrayList3 = new ArrayList();
        for (Aweme aweme2 : list) {
            if (!((Boolean) function1.invoke(aweme2)).booleanValue()) {
                arrayList3.add(aweme2);
            }
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next());
        }
        return arrayList;
    }

    @Override // X.C1BSK
    public final boolean LIZ(C20293314Lw params, FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (fragmentActivity == null) {
            return false;
        }
        C1BKR c1bkr = C1BKR.LIZIZ;
        if (!c1bkr.LJIIJJI()) {
            return false;
        }
        C788130Up6.LIZ.getClass();
        InterfaceC1146810fq8 interfaceC1146810fq8 = (InterfaceC1146810fq8) C788130Up6.LJFF(InterfaceC1146810fq8.class, fragmentActivity);
        if (interfaceC1146810fq8 == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putString("bundle_source", "hangout_self");
        if (Intrinsics.areEqual("homepage_hangout", params.LIZIZ("enter_from", null))) {
            params.LIZ.putString("enter_from", c1bkr.getEventType());
        }
        C20293314Lw c20293314Lw = new C20293314Lw();
        c20293314Lw.LIZ.clear();
        c20293314Lw.LIZ.putAll(params.LIZ);
        c20293314Lw.LIZ.putString("tabid", "homepage_hangout");
        bundle.putAll(c20293314Lw.LIZ);
        e = c20293314Lw;
        if (!d) {
            ((IHomePageRouteService) b.getValue()).addRouteListener(this);
            d = true;
        }
        interfaceC1146810fq8.z81(bundle, fragmentActivity);
        return true;
    }

    @Override // X.C1BSK
    public final void LIZIZ(FragmentActivity fragmentActivity, Bundle source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (Intrinsics.areEqual("hangout_self", source.getString("bundle_source")) || fragmentActivity == null || !Intrinsics.areEqual("homepage_hangout", source.getString("tabid"))) {
            return;
        }
        C1BKR c1bkr = C1BKR.LIZIZ;
        if (!c1bkr.LJIIJJI()) {
            return;
        }
        if (Intrinsics.areEqual("homepage_hangout", source.getString("enter_from"))) {
            source.putString("enter_from", c1bkr.getEventType());
        }
        C20293314Lw c20293314Lw = new C20293314Lw();
        c20293314Lw.LIZ.clear();
        c20293314Lw.LIZ.putAll(source);
        e = c20293314Lw;
        if (!d) {
            ((IHomePageRouteService) b.getValue()).addRouteListener(this);
            d = true;
        }
        HangoutWidgetGuideServiceImpl hangoutWidgetGuideServiceImpl = HangoutWidgetGuideServiceImpl.a;
        HangoutWidgetGuideServiceImpl.LJIJ(new ALambdaS498S0200000_25(fragmentActivity, source, 5));
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
    public final void onSuccess(String tabId, IRouteListener.SuccessType type) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(type, "type");
        if (d) {
            ((IHomePageRouteService) b.getValue()).removeRouteListener(this);
            d = false;
        }
        if (!Intrinsics.areEqual(tabId, "homepage_hangout")) {
            e = new C20293314Lw();
            return;
        }
        Iterator it = ((CopyOnWriteArrayList) c.getValue()).iterator();
        while (it.hasNext()) {
            ((C14M1) it.next()).LIZ(e);
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
    public final void Lx(Bundle bundle, String str, String str2) {
        C1013620cNJ.LIZ(str, str2, bundle);
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
    public final void onFailed(String tabId, String url, IRouteListener.FailType type) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(type, "type");
        if (d) {
            ((IHomePageRouteService) b.getValue()).removeRouteListener(this);
            d = false;
        }
        if (!Intrinsics.areEqual(tabId, "homepage_hangout")) {
            return;
        }
        e = new C20293314Lw();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("land in failed, type=");
        sb.append(type.getValue());
        C105Y.LIZ(this, StringBuilderCache.release(sb));
    }
}
