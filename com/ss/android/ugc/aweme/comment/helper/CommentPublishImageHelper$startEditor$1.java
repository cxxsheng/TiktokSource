package com.ss.android.ugc.aweme.comment.helper;

import X.C1041510d6I;
import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS179S1200000_9;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final /* synthetic */ class CommentPublishImageHelper$startEditor$1 extends FunctionReferenceImpl implements Function3<Activity, String, Context, Unit> {
    public CommentPublishImageHelper$startEditor$1(Object obj) {
        super(3, obj, C1041510d6I.class, "doStartEditor", "doStartEditor(Landroid/app/Activity;Ljava/lang/String;Landroid/content/Context;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Activity activity, String str, Context context) {
        invoke2(activity, str, context);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Activity p0, String str, Context p2) {
        List<CommentImageStruct> imageList;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p2, "p2");
        C1041510d6I c1041510d6I = (C1041510d6I) this.receiver;
        Comment comment = c1041510d6I.LIZIZ;
        if (comment != null && (imageList = comment.getImageList()) != null && c1041510d6I.LJFF.size() == imageList.size()) {
            Hive.INSTANCE.loadServiceByUser(IExternalService.class, "CommentPublishImageHelper#doStartEditor", new ALambdaS179S1200000_9(p0, c1041510d6I, str, 0));
        }
    }
}
