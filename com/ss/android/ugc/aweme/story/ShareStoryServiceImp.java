package com.ss.android.ugc.aweme.story;

import X.C763260Tq5;
import android.app.Activity;
import com.ss.android.ugc.aweme.familiar.feed.api.IShareStoryService;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService;
import kotlin.Deprecated;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "转发即将迁仓，该类不用再使用")
/* loaded from: classes11.dex */
public final class ShareStoryServiceImp implements IShareStoryService {
    public static volatile ShareStoryServiceImp LIZ;

    public static ShareStoryServiceImp LIZJ() {
        if (LIZ == null) {
            synchronized (ShareStoryServiceImp.class) {
                if (LIZ == null) {
                    LIZ = new ShareStoryServiceImp();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IShareStoryService
    public final String LIZIZ() {
        Object value = CreativeShareStoryEditCaptionConfirmText.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IShareStoryService
    public final void LIZ(Activity activity, String postscript, Function1<? super String, Unit> onDone) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(postscript, "postscript");
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        IToolsExternalBusinessService iToolsExternalBusinessServiceLJJJJZI = ToolsExternalBusinessServiceImpl.LJJJJZI();
        C763260Tq5 c763260Tq5 = new C763260Tq5();
        Object value = CreativeShareStoryEditCaptionTitle.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        c763260Tq5.LIZ = (String) value;
        Object value2 = CreativeShareStoryEditCaptionConfirmText.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        c763260Tq5.LJFF = (String) value2;
        c763260Tq5.LIZLLL = postscript;
        c763260Tq5.LJIIL = MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", "video_edit_page"));
        c763260Tq5.LJII = new ALambdaS896S0100000_12((Function1) onDone, (Function1<? super Long, Unit>) 937);
        c763260Tq5.LJIIJ = null;
        c763260Tq5.LJIIJJI = true;
        iToolsExternalBusinessServiceLJJJJZI.LJIIIIZZ(activity, c763260Tq5, null);
    }
}
