package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import X.C552350Leg;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeSettingActivity$complete$1$1", f = "ChatThemeSettingActivity.kt", i = {}, l = {453}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ChatThemeSettingActivity$complete$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ChatTheme $currentTheme;
    public final /* synthetic */ PopupToast $loadingPopToast;
    public int label;
    public final /* synthetic */ ChatThemeSettingActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatThemeSettingActivity$complete$1$1(ChatThemeSettingActivity chatThemeSettingActivity, ChatTheme chatTheme, PopupToast popupToast, Continuation<? super ChatThemeSettingActivity$complete$1$1> continuation) {
        super(2, continuation);
        this.this$0 = chatThemeSettingActivity;
        this.$currentTheme = chatTheme;
        this.$loadingPopToast = popupToast;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatThemeSettingActivity$complete$1$1(this.this$0, this.$currentTheme, this.$loadingPopToast, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objDl1;
        int i;
        int i2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.throwOnFailure(obj);
                objDl1 = ((Result) obj).m1875unboximpl();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            ChatThemeSettingViewModel chatThemeSettingViewModelA4 = this.this$0.a4();
            String str = this.this$0.p;
            if (str == null) {
                str = "";
            }
            ChatTheme chatTheme = this.$currentTheme;
            this.label = 1;
            objDl1 = chatThemeSettingViewModelA4.dl1(str, true, chatTheme, this);
            if (objDl1 == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        PopupToast popupToast = this.$loadingPopToast;
        ChatThemeSettingActivity chatThemeSettingActivity = this.this$0;
        if (Result.m1873isSuccessimpl(objDl1)) {
            BaseResponse baseResponse = (BaseResponse) objDl1;
            IMModuleTag iMModuleTag = IMModuleTag.CHAT_THEME;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("success act ");
            sb.append(baseResponse);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (baseResponse != null) {
                popupToast.hidePopupToast();
                int i4 = baseResponse.status_code;
                if (i4 != 0) {
                    if (i4 != 10001) {
                        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                        String string = chatThemeSettingActivity.getString(R.string.__res_0x7f113cea);
                        i2 = R.string.__res_0x7f113ce7;
                        DuxToastV2.makeShowSystemToast$default(duxToastV2, chatThemeSettingActivity, string, null, null, 0, false, null, false, 252, null);
                    } else {
                        i2 = R.string.__res_0x7f113ce7;
                        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, chatThemeSettingActivity, chatThemeSettingActivity.getString(R.string.__res_0x7f113ce7), null, null, 0, false, null, false, 252, null);
                    }
                } else {
                    i2 = R.string.__res_0x7f113ce7;
                    chatThemeSettingActivity.finish();
                }
                i = 2;
                if (baseResponse.status_code != 0) {
                }
            } else {
                i = 2;
                i2 = R.string.__res_0x7f113ce7;
                popupToast.hidePopupToast();
            }
            C552350Leg.LIZJ(i, chatThemeSettingActivity.p);
        } else {
            i = 2;
            i2 = R.string.__res_0x7f113ce7;
        }
        PopupToast popupToast2 = this.$loadingPopToast;
        ChatThemeSettingActivity chatThemeSettingActivity2 = this.this$0;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objDl1);
        if (thM1869exceptionOrNullimpl != null) {
            IMModuleTag iMModuleTag2 = IMModuleTag.CHAT_THEME;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fail act ");
            sb2.append(thM1869exceptionOrNullimpl);
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            popupToast2.hidePopupToast();
            boolean z = thM1869exceptionOrNullimpl instanceof ApiServerException;
            if (z && ((ApiException) thM1869exceptionOrNullimpl).getErrorCode() == 10001) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, chatThemeSettingActivity2, chatThemeSettingActivity2.getString(i2), null, null, 0, false, null, false, 252, null);
            } else {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, chatThemeSettingActivity2, chatThemeSettingActivity2.getString(R.string.__res_0x7f113cea), null, null, 0, false, null, false, 252, null);
                if (z) {
                }
            }
            C552350Leg.LIZJ(i, chatThemeSettingActivity2.p);
        }
        return Unit.INSTANCE;
    }
}
