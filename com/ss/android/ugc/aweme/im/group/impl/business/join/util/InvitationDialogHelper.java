package com.ss.android.ugc.aweme.im.group.impl.business.join.util;

import X.C1745020vOz;
import X.C1838840xqJ;
import X.C1854550yFe;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class InvitationDialogHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final String str, final Context context, String message, final List contactList, final String type, final Function1 callback) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (context == null) {
            return;
        }
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.title(message);
        duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f11433b, new Function2<DialogInterface, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.im.group.impl.business.join.util.InvitationDialogHelper$showInvitationDialog$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(DialogInterface dialogInterface, Integer num) {
                num.intValue();
                Intrinsics.checkNotNullParameter(dialogInterface, "<unused var>");
                String str2 = str;
                Context context2 = context;
                List<String> contactList2 = contactList;
                String type2 = type;
                Function1<Boolean, Unit> callback2 = callback;
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(contactList2, "contactList");
                Intrinsics.checkNotNullParameter(type2, "type");
                Intrinsics.checkNotNullParameter(callback2, "callback");
                ArrayList arrayList = new ArrayList();
                for (Object obj : contactList2) {
                    if (((String) obj).length() > 0) {
                        arrayList.add(obj);
                    }
                }
                if (str2 != null && str2.length() != 0 && !arrayList.isEmpty()) {
                    C1838840xqJ.LIZIZ.join().LJIIIZ(str2, arrayList, false, 0, null, null);
                    C1854550yFe.LL(type2, "confirm", str2, contactList2);
                    C1745020vOz.LJII(context2, R.string.__res_0x7f11412e, 0, 12);
                    callback2.invoke(Boolean.TRUE);
                } else {
                    callback2.invoke(Boolean.FALSE);
                }
                return Unit.INSTANCE;
            }
        });
        duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f113bee, new Function2<DialogInterface, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.im.group.impl.business.join.util.InvitationDialogHelper$showInvitationDialog$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(DialogInterface dialogInterface, Integer num) {
                num.intValue();
                Intrinsics.checkNotNullParameter(dialogInterface, "<unused var>");
                List<String> contactList2 = contactList;
                String type2 = type;
                String str2 = str;
                Function1<Boolean, Unit> callback2 = callback;
                Intrinsics.checkNotNullParameter(contactList2, "contactList");
                Intrinsics.checkNotNullParameter(type2, "type");
                Intrinsics.checkNotNullParameter(callback2, "callback");
                callback2.invoke(Boolean.FALSE);
                C1854550yFe.LL(type2, "cancel", str2, contactList2);
                return Unit.INSTANCE;
            }
        });
        duxAlertDialogBuilder.show();
    }
}
