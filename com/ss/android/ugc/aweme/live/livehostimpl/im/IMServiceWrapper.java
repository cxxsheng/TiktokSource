package com.ss.android.ugc.aweme.live.livehostimpl.im;

import X.C0LKR;
import X.C1621770sCC;
import X.C1728540uyP;
import X.C1737240vCR;
import X.C1835810xlQ;
import X.C1858010yLE;
import X.C1858150yLS;
import X.C1858160yLT;
import X.C1858470yLy;
import X.C1858640yMF;
import X.C1858710yMM;
import X.C20433614qh;
import X.InterfaceC1579120r5P;
import X.InterfaceC1621830sCI;
import Y.ACallableS18S0100100_36;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultMessageTabFlavorService;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.consult.fragment.IMConsultListFragment;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.callbacks.ISimpleCallback;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.service.IExternalConversationService;
import com.ss.android.ugc.aweme.im.service.service.IImEmojiService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import java.io.File;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class IMServiceWrapper implements InterfaceC1579120r5P {
    public final InterfaceC1621830sCI LIZ;
    public final IIMService LIZIZ;

    public final boolean LIZLLL() {
        this.LIZ.getClass();
        DefaultMessageTabFlavorService.LJIJI().LJIIIIZZ();
        DefaultFlavorService.LIZIZ().isImReduction();
        return true;
    }

    public final void LIZ(Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        IIMService iIMService = IMProxy.get();
        if (iIMService != null) {
            iIMService.getGroupService().LJIILLIIL(new ALambdaS926S0100000_42(callback, 306));
        } else {
            callback.invoke(CollectionsKt__CollectionsKt.emptyList());
        }
    }

    public IMServiceWrapper(InterfaceC1621830sCI hostIMConsultService, IIMService hostIMService) {
        Intrinsics.checkNotNullParameter(hostIMConsultService, "hostIMConsultService");
        Intrinsics.checkNotNullParameter(hostIMService, "hostIMService");
        this.LIZ = hostIMConsultService;
        this.LIZIZ = hostIMService;
    }

    public final void LIZJ(String str, final Function1<? super String, Unit> callback) {
        IImEmojiService emojiService;
        final String strLJIIL;
        Intrinsics.checkNotNullParameter(callback, "callback");
        IIMService iIMService = IMProxy.get();
        if (iIMService != null && (emojiService = iIMService.getEmojiService()) != null && (strLJIIL = emojiService.LJIIL(str)) != null) {
            if (new File(strLJIIL, "config.json").exists()) {
                callback.invoke(strLJIIL);
                return;
            } else {
                EmojiServiceProxy.get().LJJIL();
                C1737240vCR.LIZ.LIZ(str, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.live.livehostimpl.im.IMServiceWrapper$getEmojiVideoPathByName$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        if (bool.booleanValue()) {
                            callback.invoke(strLJIIL);
                        } else {
                            callback.invoke(null);
                        }
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
        }
        callback.invoke(null);
    }

    public final void LIZIZ(int i, String spUid, final Function1 function1) {
        Intrinsics.checkNotNullParameter(spUid, "spUid");
        InterfaceC1621830sCI interfaceC1621830sCI = this.LIZ;
        long awemeUserId = UserIdCompat.Companion.toAwemeUserId(spUid);
        ISimpleCallback iSimpleCallback = new ISimpleCallback() { // from class: X.0QV4
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.ISimpleCallback
            public final void callback(Object obj) {
                Function1<Integer, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(obj);
                }
            }
        };
        interfaceC1621830sCI.getClass();
        PlatformAbility.LIZIZ.getHostEnv().LJIIZILJ().getClass();
        if (C1858640yMF.LJIIJJI) {
            if (i == C1858710yMM.LIZ) {
                Task.call(new ACallableS18S0100100_36(awemeUserId, iSimpleCallback, 0), ImThreadManager.LJFF());
                return;
            }
            if (i == C1858710yMM.LIZIZ) {
                C1858470yLy.LIZ().getClass();
                iSimpleCallback.callback(Integer.valueOf((int) C20433614qh.LJIILLIIL().LLLZ()));
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unread role=");
            sb.append(i);
            sb.append(" is invalid");
            IMLog.LIZJ(StringBuilderCache.release(sb));
            iSimpleCallback.callback(-1);
        }
    }

    public final void LJ(Context context, C1621770sCC liveEnterParams, Function1<? super C1858160yLT, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(liveEnterParams, "liveEnterParams");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("role", C1858710yMM.LIZ);
            jSONObject.put("source", "inroom");
            jSONObject.put("biz_info", liveEnterParams.LIZ);
            jSONObject.put("enter_from", liveEnterParams.LIZJ);
            jSONObject.put("enter_method", liveEnterParams.LIZLLL);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.i.ims6", "stcha3", "org/json/JSONException", ProfileManager.VERSION);
        }
        IExternalConversationService conversationService = this.LIZIZ.getConversationService();
        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeConsult.getIntValue());
        String str = liveEnterParams.LIZIZ;
        str.toString();
        c0lkr.LJFF = str;
        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
        businessExtra.setNeedHalfScreen(true);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        businessExtra.setExtraJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        c0lkr.LJIIIIZZ = businessExtra;
        conversationService.LJIILL(context, c0lkr.LIZ(), new C1858150yLS(function1));
    }

    public final void LJFF(String spUid, int i, String extra, HashMap<String, String> logMap, Function1<? super C1858160yLT, Unit> function1) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(spUid, "spUid");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        InterfaceC1621830sCI interfaceC1621830sCI = this.LIZ;
        long awemeUserId = UserIdCompat.Companion.toAwemeUserId(spUid);
        C1858150yLS c1858150yLS = new C1858150yLS(function1);
        interfaceC1621830sCI.getClass();
        if (C1858710yMM.LIZIZ == i) {
            DefaultFlavorService.LIZIZ().isImReduction();
            String strValueOf = String.valueOf(awemeUserId);
            Activity activityLIZ = C1728540uyP.LIZ();
            if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
                FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                IMConsultListFragment iMConsultListFragmentLIZ = C1858010yLE.LIZ(logMap, strValueOf, i, null, true);
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.bottom_in, R.anim.bottom_out, 0, R.anim.bottom_out);
                fragmentTransactionBeginTransaction.add(android.R.id.content, iMConsultListFragmentLIZ);
                fragmentTransactionBeginTransaction.addToBackStack(null);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
            c1858150yLS.invoke(null);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start list but role=");
        sb.append(i);
        sb.append(" is invalid, reduction=");
        DefaultFlavorService.LIZIZ().isImReduction();
        sb.append(false);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        C1835810xlQ c1835810xlQ = new C1835810xlQ();
        c1835810xlQ.LIZ = -1;
        c1835810xlQ.LIZJ = "角色不支持";
        c1858150yLS.invoke(c1835810xlQ);
    }
}
