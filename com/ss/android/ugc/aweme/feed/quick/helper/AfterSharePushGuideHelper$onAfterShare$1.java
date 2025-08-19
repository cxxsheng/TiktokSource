package com.ss.android.ugc.aweme.feed.quick.helper;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.awemepushapi.PushGuideGroups;
import com.ss.android.ugc.awemepushapi.PushGuideMessage;
import com.ss.android.ugc.awemepushapi.PushGuideSelection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public /* synthetic */ class AfterSharePushGuideHelper$onAfterShare$1 extends FunctionReferenceImpl implements Function1<PushGuideMessage, PushGuideMessage> {
    public AfterSharePushGuideHelper$onAfterShare$1(Object obj) {
        super(1, obj, AfterSharePushGuideHelper.class, "interceptPushGuideMessage", "interceptPushGuideMessage(Lcom/ss/android/ugc/awemepushapi/PushGuideMessage;)Lcom/ss/android/ugc/awemepushapi/PushGuideMessage;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ PushGuideMessage invoke(PushGuideMessage pushGuideMessage) {
        PushGuideMessage pushGuideMessage2 = pushGuideMessage;
        invoke2(pushGuideMessage2);
        return pushGuideMessage2;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final PushGuideMessage invoke2(PushGuideMessage p0) {
        Object next;
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        ArrayList arrayList = new ArrayList();
        PushGuideGroups pushGuideGroups = new PushGuideGroups();
        Context context = AfterSharePushGuideHelper.LIZIZ;
        String string = context.getString(R.string.__res_0x7f1119a0);
        String str = "";
        if (string == null) {
            string = "";
        }
        pushGuideGroups.setPushTitle(string);
        String string2 = context.getString(R.string.__res_0x7f11199f);
        if (string2 != null) {
            str = string2;
        }
        pushGuideGroups.setPushContent(str);
        pushGuideGroups.setAvatarUrl("https://p6.douyinpic.com/aweme-client-static-resource/douyin_icon_circle.png~tplv-obj.image");
        arrayList.add(pushGuideGroups);
        List<PushGuideSelection> selections = p0.getSelections();
        if (selections != null) {
            Iterator<T> it = selections.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((PushGuideSelection) next).getSelectionType(), "all")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            PushGuideSelection pushGuideSelection = (PushGuideSelection) next;
            if (pushGuideSelection != null) {
                pushGuideSelection.setPushGroups(arrayList);
            }
        }
        return p0;
    }
}
