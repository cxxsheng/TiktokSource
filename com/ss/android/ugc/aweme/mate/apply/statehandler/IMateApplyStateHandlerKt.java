package com.ss.android.ugc.aweme.mate.apply.statehandler;

import X.C194924117v;
import X.C194925117w;
import X.C378970Emi;
import X.C555701zM;
import X.InterfaceC391130FFc;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.mate.apply.MateApplyViewModel;
import com.ss.android.ugc.aweme.mate.apply.exp.MateApplyMessageConfigSetting;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes33.dex */
public final class IMateApplyStateHandlerKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS336S0000000_38.get$arr$(420));
    public static final Function1<C194924117v, Unit> LIZIZ = AFLambdaS396S0000000_38.get$arr$(275);
    public static final CoroutineScope LIZJ = CoroutineScopeKt.MainScope();

    public static final String LIZ(int i) {
        C555701zM c555701zM = (C555701zM) ((Map) MateApplyMessageConfigSetting.LIZJ.getValue()).get(String.valueOf(i));
        if (c555701zM == null) {
            c555701zM = new C555701zM(null, null);
        }
        String strLIZ = c555701zM.LIZ();
        if (strLIZ == null) {
            return "";
        }
        return strLIZ;
    }

    public static final void LIZIZ(C194925117w c194925117w) {
        String uid;
        if (c194925117w.LIZ.LJIIIZ()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "friend_application_list");
            eventMapBuilderNewBuilder.appendParam("to_status", "add_pass");
            eventMapBuilderNewBuilder.appendParam("previous_page", "homepage_familiar");
            User userLJIIIIZZ = c194925117w.LIZ.LJIIIIZZ();
            if (userLJIIIIZZ != null) {
                uid = userLJIIIIZZ.getUid();
            } else {
                uid = null;
            }
            eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("friend_greet_emoji_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandlerKt", "com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandlerKt", "mobFriendGreetEmojiShow", "(Lcom/ss/android/ugc/aweme/mate/apply/statehandler/OnCellShowParam;)V", ProfileManager.VERSION);
        }
    }

    public static final void LIZJ(String str, MateApplyViewModel mateApplyViewModel, Function1<? super C378970Emi, C378970Emi> function1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateList called with applyId: ");
        sb.append(str);
        RelationLog.i("Social_Friends_IMateApplyStateHandler", StringBuilderCache.release(sb));
        Iterator<InterfaceC391130FFc> it = mateApplyViewModel.getData().getData().iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(str, it.next().getId())) {
                if (i != -1) {
                    InterfaceC391130FFc interfaceC391130FFc = mateApplyViewModel.getData().get(i);
                    if ((interfaceC391130FFc instanceof C378970Emi) && interfaceC391130FFc != null) {
                        mateApplyViewModel.getData().LIZLLL(i, function1.invoke(interfaceC391130FFc));
                        return;
                    }
                    return;
                }
                return;
            }
            i++;
        }
    }
}
