package com.ss.android.ugc.aweme.im.business.chat.feature.topmsg;

import X.C0FXE;
import X.C1745320vPT;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;

/* loaded from: classes54.dex */
public final class TopMsgFloatingBarClickAction implements IRouteAction {
    public static final C0FXE Companion = new Object() { // from class: X.0FXE
    };
    public static final IMModuleTag TAG = IMModuleTag.NewFloatingBarClick;

    /* JADX WARN: Multi-variable type inference failed */
    private final void queryMessage(String str, List<Long> list, final Function1<? super List<Message>, Unit> function1) {
        C1745320vPT.LIZ().LIZLLL(str, list, new IRequestListener<List<? extends Message>>() { // from class: X.0Ehk
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ensureAsyncDataReady onFailure:");
                sb.append(iMError);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                function1.invoke(CollectionsKt__CollectionsKt.emptyList());
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(List<? extends Message> list2) {
                IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ensureAsyncDataReady onSuccess:");
                sb.append(list2);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                Function1<List<Message>, Unit> function12 = function1;
                if (list2 == null) {
                    list2 = CollectionsKt__CollectionsKt.emptyList();
                }
                function12.invoke(list2);
            }
        });
    }

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        IMModuleTag iMModuleTag = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open: url: ");
        sb.append(str);
        sb.append(", extra: ");
        sb.append(bundle);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                String queryParameter = uri.getQueryParameter("msg_id");
                if (queryParameter != null && queryParameter.length() != 0) {
                    String queryParameter2 = uri.getQueryParameter("conversation_id");
                    if (queryParameter2 != null && queryParameter2.length() != 0) {
                        queryMessage(queryParameter2, CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(Long.parseLong(queryParameter))), new ALambdaS897S0100000_13(context, 203));
                        return null;
                    }
                    IMLog2.LIZJ(TAG, "open: cid is null or empty");
                    return null;
                }
                IMLog2.LIZJ(TAG, "open: msgId is null or empty");
                return null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.topmsg.TopMsgFloatingBarClickAction", "op", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LIZJ(TAG, String.valueOf(e.getMessage()));
        }
        return null;
    }
}
