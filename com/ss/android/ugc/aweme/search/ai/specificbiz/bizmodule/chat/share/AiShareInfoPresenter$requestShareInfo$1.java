package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share;

import X.C013L;
import X.C01I3;
import X.C1207820hQX;
import X.C1211450hWO;
import X.C331601Ah;
import X.C517530KBg;
import X.C942103fU;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.live_ad.utils.LiveAdUtilsKt;
import com.ss.android.ugc.aweme.search.ai.basecore.component.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.data.AiDataHolderViewModel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.AiShareInfoPresenter$requestShareInfo$1", f = "AiShareInfoPresenter.kt", i = {0}, l = {82}, m = "invokeSuspend", n = {"loading"}, s = {"L$0"})
/* loaded from: classes20.dex */
public final class AiShareInfoPresenter$requestShareInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<C1211450hWO, Unit> $callback;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ Map<String, String> $extra;
    public final /* synthetic */ Ref.ObjectRef<Job> $job;
    public final /* synthetic */ String $selectedResult;
    public final /* synthetic */ boolean $showLoading;
    public Object L$0;
    public int label;
    public final /* synthetic */ AiShareInfoPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AiShareInfoPresenter$requestShareInfo$1(boolean z, Context context, Map<String, String> map, AiShareInfoPresenter aiShareInfoPresenter, Function1<? super C1211450hWO, Unit> function1, Ref.ObjectRef<Job> objectRef, String str, Continuation<? super AiShareInfoPresenter$requestShareInfo$1> continuation) {
        super(2, continuation);
        this.$showLoading = z;
        this.$context = context;
        this.$extra = map;
        this.this$0 = aiShareInfoPresenter;
        this.$callback = function1;
        this.$job = objectRef;
        this.$selectedResult = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AiShareInfoPresenter$requestShareInfo$1(this.$showLoading, this.$context, this.$extra, this.this$0, this.$callback, this.$job, this.$selectedResult, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DoubleBallLoadingDialog doubleBallLoadingDialog;
        String str;
        String str2;
        String str3;
        FragmentActivity fragmentActivity;
        AiCardClientDataHolder aiCardClientDataHolderCl1;
        int i;
        String strLJIIIIZZ;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                doubleBallLoadingDialog = (DoubleBallLoadingDialog) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            if (this.$showLoading) {
                Context context = this.$context;
                final Function1<C1211450hWO, Unit> function1 = this.$callback;
                final Ref.ObjectRef<Job> objectRef = this.$job;
                doubleBallLoadingDialog = new DoubleBallLoadingDialog(context, new DialogInterface.OnCancelListener() { // from class: X.08zd
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        function1.invoke(null);
                        Job job = objectRef.element;
                        if (job != null) {
                            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                        }
                    }
                });
                doubleBallLoadingDialog.setCanceledOnTouchOutside(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(doubleBallLoadingDialog);
            } else {
                doubleBallLoadingDialog = null;
            }
            HashMap map = new HashMap();
            Map<String, String> map2 = this.$extra;
            if (map2 == null || (str = map2.get("search_scene")) == null) {
                str = "";
            }
            map.put("search_scene", str);
            if ((!C942103fU.LIZ || !C01I3.LIZ()) && !Intrinsics.areEqual(str, "general_vision_ai")) {
                String stringValue = ABManager.getInstance().getStringValue(true, "search_ai_query_style", 31744, "blue_bubble");
                Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                if (Intrinsics.areEqual("gray_bubble", stringValue)) {
                    str2 = "im_style_v2";
                } else {
                    str2 = "im_style";
                }
            } else {
                str2 = "album_set_style";
            }
            map.put("layout_type", str2);
            if (!C331601Ah.LIZ && !C013L.LIZ) {
                str3 = "0";
            } else {
                str3 = ProfileManager.VERSION;
            }
            map.put("is_new_framework_v2_text_style", str3);
            Activity activityLIZIZ = IMExtensionsKt.LIZIZ(this.$context);
            if ((activityLIZIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZIZ) != null) {
                String str4 = this.$selectedResult;
                AiDataHolderViewModel aiDataHolderViewModelLIZ = C517530KBg.LIZ(fragmentActivity);
                if (aiDataHolderViewModelLIZ != null && (aiCardClientDataHolderCl1 = aiDataHolderViewModelLIZ.cl1(str4, true)) != null && (i = aiCardClientDataHolderCl1.F) >= 0) {
                    map.put("cot_card_fold", String.valueOf(i));
                }
            }
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            AiShareInfoPresenter$requestShareInfo$1$shareInfo$1 aiShareInfoPresenter$requestShareInfo$1$shareInfo$1 = new AiShareInfoPresenter$requestShareInfo$1$shareInfo$1(this.$selectedResult, this.$extra, map, null);
            this.L$0 = doubleBallLoadingDialog;
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, aiShareInfoPresenter$requestShareInfo$1$shareInfo$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C1211450hWO c1211450hWO = (C1211450hWO) obj;
        if (c1211450hWO != null && (strLJIIIIZZ = c1211450hWO.LJIIIIZZ()) != null) {
            Uri uri = Uri.parse(strLJIIIIZZ);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            c1211450hWO.LJIIJJI(LiveAdUtilsKt.LIZIZ(uri, "schema_type", "66").toString());
        }
        AiShareInfoPresenter aiShareInfoPresenter = this.this$0;
        C1207820hQX c1207820hQX = new C1207820hQX();
        String str5 = this.$selectedResult;
        c1207820hQX.LIZ = c1211450hWO;
        c1207820hQX.LIZIZ = str5;
        aiShareInfoPresenter.LIZ = c1207820hQX;
        if (doubleBallLoadingDialog != null && doubleBallLoadingDialog.isCancel()) {
            return Unit.INSTANCE;
        }
        this.$callback.invoke(c1211450hWO);
        if (doubleBallLoadingDialog != null) {
            doubleBallLoadingDialog.dismiss();
        }
        if (c1211450hWO == null) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context context2 = this.$context;
            DuxToastV2.makeShowSystemToast$default(duxToastV2, context2, context2.getString(R.string.__res_0x7f117834), null, null, 0, false, null, false, 252, null);
        }
        return Unit.INSTANCE;
    }
}
