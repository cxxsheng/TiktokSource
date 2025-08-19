package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai;

import X.C1831510xeU;
import X.C2016607oP;
import X.InterfaceC1728110uxi;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AIChatStatusServiceLogic extends RipsServiceLogic {
    public final SessionInfo c;
    public final Lazy d;

    public final MutableLiveData<Integer> LJIIZILJ() {
        return (MutableLiveData) this.d.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIChatStatusServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 455));
    }

    public static void LJIILLIIL(final AIChatStatusServiceLogic aIChatStatusServiceLogic, final SessionInfo sessionInfo) {
        String str;
        if (ConversationExtKt.LJZL(sessionInfo)) {
            str = "emotion";
        } else {
            str = "common";
        }
        Integer value = aIChatStatusServiceLogic.LJIIZILJ().getValue();
        if (value != null && value.intValue() == 1) {
            return;
        }
        Observable<BaseResponse> aiChatAgreementStatusRequest = ChatRoomApiUtil.LIZ.setAiChatAgreementStatusRequest(new C2016607oP(1, str));
        final Function1 function1 = null;
        final LifecycleOwner lifecycleOwner = (LifecycleOwner) aIChatStatusServiceLogic.getInjectionAware().get(LifecycleOwner.class, null);
        C1831510xeU.LIZJ(aiChatAgreementStatusRequest, new ApiObserver<BaseResponse>(lifecycleOwner) { // from class: X.0uT9
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                DuxToast.showText((Context) this.d.getInjectionAware().get(Context.class, null), R.string.__res_0x7f113eeb);
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(BaseResponse baseResponse) {
                boolean z;
                BaseResponse baseResponse2 = baseResponse;
                if (baseResponse2 != null && baseResponse2.status_code == 0) {
                    z = true;
                } else {
                    z = false;
                }
                Integer numValueOf = null;
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("running ");
                    if (baseResponse2 != null) {
                        numValueOf = Integer.valueOf(baseResponse2.status_code);
                    }
                    sb.append(numValueOf);
                    IMLog.LIZ(StringBuilderCache.release(sb));
                    this.d.LJIIZILJ().setValue(1);
                    Function1<Integer, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(1);
                    }
                    if (ConversationExtKt.LJZL(sessionInfo)) {
                        IMKevaConfig.Companion.getClass();
                        C1750190vXK.LIZ().setEmotionAiChatAuth(1);
                        return;
                    } else {
                        IMKevaConfig.Companion.getClass();
                        C1750190vXK.LIZ().setAiChatAuth(1);
                        return;
                    }
                }
                DuxToast.showText((Context) this.d.getInjectionAware().get(Context.class, null), R.string.__res_0x7f113eeb);
            }
        }, null);
    }
}
