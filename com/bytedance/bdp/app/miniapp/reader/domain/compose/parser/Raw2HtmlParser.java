package com.bytedance.bdp.app.miniapp.reader.domain.compose.parser;

import X.C1096570eX6;
import X.C21328718Sc;
import Y.AComparatorS78S0000000_25;
import com.bytedance.bdp.app.miniapp.reader.host.ReaderSettingsHelper;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes40.dex */
public final class Raw2HtmlParser {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str, String str2, List attachment) {
        String raw = str;
        Intrinsics.checkNotNullParameter(raw, "raw");
        Intrinsics.checkNotNullParameter(attachment, "attachment");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (C1096570eX6 c1096570eX6 : CollectionsKt___CollectionsKt.sortedWith(attachment, new AComparatorS78S0000000_25(22))) {
            int i = c1096570eX6.LJ;
            if (i < 0) {
                arrayList.add(new C21328718Sc(i, new ALambdaS875S0100000_44(c1096570eX6, 7)));
            } else {
                arrayList2.add(new C21328718Sc(i, new ALambdaS875S0100000_44(c1096570eX6, 8)));
            }
        }
        if (str2 != null) {
            arrayList.add(new C21328718Sc(0, new ALambdaS105S1000000_7(str2, 85)));
        }
        Iterator it = ((List) ReaderSettingsHelper.LJIIL.getValue()).iterator();
        while (it.hasNext()) {
            raw = StringsKt__StringsJVMKt.replace$default(raw, (String) it.next(), "", false, 4, (Object) null);
        }
        StringBuilder sb = new StringBuilder(raw);
        Iterator it2 = CollectionsKt___CollectionsKt.reversed(arrayList).iterator();
        int length = 0;
        while (it2.hasNext()) {
            try {
                String strInvoke = ((C21328718Sc) it2.next()).LIZIZ.invoke();
                length += strInvoke.length();
                sb.insert(0, strInvoke);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.dom.com28.par.raw3", "pa", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("HtmlParser", "parse: ", e);
            }
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            C21328718Sc c21328718Sc = (C21328718Sc) it3.next();
            if (c21328718Sc.LIZ > sb.length()) {
                String strInvoke2 = c21328718Sc.LIZIZ.invoke();
                length += strInvoke2.length();
                sb.append(strInvoke2);
            } else {
                try {
                    int i2 = c21328718Sc.LIZ + length;
                    String strInvoke3 = c21328718Sc.LIZIZ.invoke();
                    length += strInvoke3.length();
                    sb.insert(i2, strInvoke3);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.rea1.dom.com28.par.raw3", "pa", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("HtmlParser", "parse: ", e2);
                }
            }
        }
        StringBuilder sb2 = new StringBuilder("<body>");
        for (String str3 : new Regex("[\\r\\n]").split(sb, 0)) {
            sb2.append("<p>");
            sb2.append(StringsKt__StringsKt.trim((CharSequence) str3).toString());
            sb2.append("</p>");
        }
        sb2.append("</body>");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt__StringsJVMKt.replace$default(string, "<p></p>", "", false, 4, (Object) null);
    }
}
