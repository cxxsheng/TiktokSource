package com.bytedance.android.shopping.anchorv3.comment.widget;

import X.C0DMV;
import X.C15UM;
import X.C20575015Wf;
import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final /* synthetic */ class CommentHeaderView$mobProductCommentTag$1$click$1 extends FunctionReferenceImpl implements Function7<Context, Long, Long, Long, Long, String, String, Unit> {
    public CommentHeaderView$mobProductCommentTag$1$click$1(Object obj) {
        super(7, obj, C15UM.class, "mobProductCommentTagClick", "mobProductCommentTagClick(Landroid/content/Context;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function7
    public /* bridge */ /* synthetic */ Unit invoke(Context context, Long l, Long l2, Long l3, Long l4, String str, String str2) {
        invoke2(context, l, l2, l3, l4, str, str2);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Context context, Long l, Long l2, Long l3, Long l4, String p5, String p6) {
        Intrinsics.checkNotNullParameter(p5, "p5");
        Intrinsics.checkNotNullParameter(p6, "p6");
        this.receiver.getClass();
        C20575015Wf c20575015Wf = new C20575015Wf();
        c20575015Wf.a = l;
        c20575015Wf.b = l2;
        c20575015Wf.c = l3;
        c20575015Wf.d = l4;
        c20575015Wf.e = p5;
        c20575015Wf.f = "comment_page";
        c20575015Wf.g = p6;
        C0DMV.LIZIZ(c20575015Wf, context, null);
    }
}
