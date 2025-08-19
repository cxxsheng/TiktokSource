package com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.strategy;

import X.C1750540vXt;
import X.C20537715Hw;
import X.C20537815Hx;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.openpush.ImContinuesChatOpenPushTipDialog;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public abstract class OpenPushContinuesChatStrategy {
    public static final C20537715Hw LIZ = new C20537715Hw();
    public static final String LIZIZ = "OpenPushContinuesChatStrategy";
    public static final Lazy<C1750540vXt> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(324));
    public static final Lazy<RecoverOpenPushContinuesChatStrategy> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(325));
    public static final Lazy<C20537815Hx> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(134));

    public abstract void LIZJ(Context context);

    public abstract float LIZLLL(Context context);

    public abstract Drawable LJ(Context context);

    public abstract String LJFF(Context context, Conversation conversation);

    public abstract String LJI();

    public abstract String LJII(Context context);

    public abstract String LJIIIIZZ(Context context);

    public boolean LIZ(Context context, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (LIZIZ(context, sessionInfo, new ALambdaS926S0100000_42(this, 241), 20)) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(Context context, SessionInfo sessionInfo, Function1 checkCondition, int i) {
        List<Message> listLJIILLIIL;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(checkCondition, "checkCondition");
        AdapterController adapterController = (AdapterController) InjectionViewModelKt.LIZIZ(context, "DelegateAdapter");
        if (adapterController != null && (listLJIILLIIL = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) != null) {
            int i2 = 0;
            for (Message message : listLJIILLIIL) {
                if (i2 >= i) {
                    break;
                }
                if (!message.isDeleted() && !message.isRecalled()) {
                    if (((Boolean) checkCondition.invoke(message)).booleanValue()) {
                        return true;
                    }
                    i2++;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            ImContinuesChatOpenPushTipDialog.Companion.getClass();
            sb.append(ImContinuesChatOpenPushTipDialog.logTag);
            sb.append(' ');
            sb.append(LIZIZ);
            sb.append(" no relative notice, ");
            sb.append(listLJIILLIIL.size());
            IMLog.LIZJ(StringBuilderCache.release(sb));
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        ImContinuesChatOpenPushTipDialog.Companion.getClass();
        sb2.append(ImContinuesChatOpenPushTipDialog.logTag);
        sb2.append(' ');
        sb2.append(LIZIZ);
        sb2.append(" skip by innerList = null, ");
        sb2.append(adapterController);
        IMLog.LIZJ(StringBuilderCache.release(sb2));
        return false;
    }
}
