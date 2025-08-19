package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo;

import X.C097D;
import X.C0FF8;
import X.C0LKR;
import X.C1261570ipE;
import X.C1740710vI2;
import X.C1748700vUv;
import X.C1754270vdu;
import X.C1866710yZG;
import X.C1892540zEv;
import X.C555440Ljf;
import X.C559630LqQ;
import X.C818860VxZ;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS9S0300000_8;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.DraweeView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABMangoOutShareInfoSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.BackFlowPageInfo;
import com.ss.android.ugc.aweme.im.sdk.abtest.OutShareBehaviorInfo;
import com.ss.android.ugc.aweme.im.sdk.abtest.OutShareBehaviorInfoData;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.BackFlowInfo;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.IMGrowthAsyncExtKt;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS225S0300000_2;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class MangoOutShareBackFlowDialog extends Dialog {
    public String activityId;
    public String activityType;
    public final Function0<Unit> callback;
    public HashMap<String, String> extMap;
    public final Bundle extra;
    public DmtTextView openBtn;
    public BackFlowPageInfo pageInfo;
    public String schema;
    public String shareSecUid;
    public IMUser shareUser;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoOutShareBackFlowDialog", f = "MangoOutShareBackFlowDialog.kt", i = {}, l = {271}, m = "fillValues", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoOutShareBackFlowDialog$fillValues$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public static final class C2431901 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2431901(Continuation<? super C2431901> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MangoOutShareBackFlowDialog.this.fillValues(null, null, this);
        }
    }

    public void com_ss_android_ugc_aweme_im_sdk_relations_newpanel_mangguo_MangoOutShareBackFlowDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_im_sdk_relations_newpanel_mangguo_MangoOutShareBackFlowDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_relations_newpanel_mangguo_MangoOutShareBackFlowDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_im_sdk_relations_newpanel_mangguo_MangoOutShareBackFlowDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_im_sdk_relations_newpanel_mangguo_MangoOutShareBackFlowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_im_sdk_relations_newpanel_mangguo_MangoOutShareBackFlowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_im_sdk_relations_newpanel_mangguo_MangoOutShareBackFlowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Function0<Unit> getCallback() {
        return this.callback;
    }

    public final Bundle getExtra() {
        return this.extra;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Function0<Unit> function0 = this.callback;
        if (function0 != null) {
            function0.invoke();
        }
        super.dismiss();
    }

    private final void clickOpen() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(System.currentTimeMillis(), null), 3, null);
    }

    public final void clickConfirm() {
        dismiss();
        mobDialogEvent("click", "open");
        mobClick("open_to_watch");
        BackFlowPageInfo backFlowPageInfo = this.pageInfo;
        if (backFlowPageInfo != null && Intrinsics.areEqual(backFlowPageInfo.getDirectOpenSchema(), Boolean.TRUE)) {
            SmartRouter.buildRoute(getContext(), this.schema).open();
        } else {
            clickOpen();
        }
    }

    public final void enterPersonDetail() {
        String str;
        String str2;
        String str3;
        mobClick("share_user_info");
        C1748700vUv c1748700vUv = C1748700vUv.LIZ;
        String str4 = this.shareSecUid;
        HashMap<String, String> map = this.extMap;
        if (map != null) {
            str = map.get("reflow_channel");
        } else {
            str = null;
        }
        OutShareBehaviorInfoData outShareBehaviorInfoData = ABMangoOutShareInfoSetting.LIZ;
        Map mapLIZIZ = ABMangoOutShareInfoSetting.LIZIZ(this.activityType);
        if (mapLIZIZ != null) {
            str2 = (String) mapLIZIZ.get("activity_name");
        } else {
            str2 = null;
        }
        HashMap<String, String> map2 = this.extMap;
        if (map2 != null) {
            str3 = map2.get("reflow_channel");
        } else {
            str3 = null;
        }
        c1748700vUv.LIZLLL(null, str4, str, str2, null, str3);
        Map mapLIZIZ2 = ABMangoOutShareInfoSetting.LIZIZ(this.activityType);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", "token_find"));
        if (mapLIZIZ2 != null) {
            mapMutableMapOf.putAll(mapLIZIZ2);
        }
        C1866710yZG.LJFF("enter_personal_detail", mapMutableMapOf);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_relations_newpanel_mangguo_MangoOutShareBackFlowDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_im_sdk_relations_newpanel_mangguo_MangoOutShareBackFlowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(MangoOutShareBackFlowDialog mangoOutShareBackFlowDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(mangoOutShareBackFlowDialog, false);
        }
        mangoOutShareBackFlowDialog.com_ss_android_ugc_aweme_im_sdk_relations_newpanel_mangguo_MangoOutShareBackFlowDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_im_sdk_relations_newpanel_mangguo_MangoOutShareBackFlowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(MangoOutShareBackFlowDialog mangoOutShareBackFlowDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(mangoOutShareBackFlowDialog, true);
        }
        mangoOutShareBackFlowDialog.com_ss_android_ugc_aweme_im_sdk_relations_newpanel_mangguo_MangoOutShareBackFlowDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_im_sdk_relations_newpanel_mangguo_MangoOutShareBackFlowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(MangoOutShareBackFlowDialog mangoOutShareBackFlowDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(mangoOutShareBackFlowDialog, false);
        }
        mangoOutShareBackFlowDialog.com_ss_android_ugc_aweme_im_sdk_relations_newpanel_mangguo_MangoOutShareBackFlowDialog__onStop$___twin___();
    }

    private final void mobClick(String str) {
        String uid;
        OutShareBehaviorInfoData outShareBehaviorInfoData = ABMangoOutShareInfoSetting.LIZ;
        Map mapLIZIZ = ABMangoOutShareInfoSetting.LIZIZ(this.activityType);
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("click_position", str);
        IMUser iMUser = this.shareUser;
        if (iMUser != null) {
            uid = iMUser.getUid();
        } else {
            uid = null;
        }
        pairArr[1] = TuplesKt.to("from_user_id", uid);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (mapLIZIZ != null) {
            mapMutableMapOf.putAll(mapLIZIZ);
        }
        C1866710yZG.LJFF("token_find_click", mapMutableMapOf);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoOutShareBackFlowDialog$mobDialogEvent$1", f = "MangoOutShareBackFlowDialog.kt", i = {1, 1, 1}, l = {243, 259}, m = "invokeSuspend", n = {"userId", "dialogEventName", "map"}, s = {"L$0", "L$1", "L$2"})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoOutShareBackFlowDialog$mobDialogEvent$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public static final class C2431911 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $actionType;
        public final /* synthetic */ String $buttonName;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2431911(String str, String str2, Continuation<? super C2431911> continuation) {
            super(2, continuation);
            this.$actionType = str;
            this.$buttonName = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MangoOutShareBackFlowDialog.this.new C2431911(this.$actionType, this.$buttonName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00ff  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x004a -> B:7:0x0021). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                Method dump skipped, instructions count: 278
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoOutShareBackFlowDialog.C2431911.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoOutShareBackFlowDialog$clickOpen$1", f = "MangoOutShareBackFlowDialog.kt", i = {}, l = {282}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoOutShareBackFlowDialog$clickOpen$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ long $startTime;
        public Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$startTime = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MangoOutShareBackFlowDialog.this.new AnonymousClass1(this.$startTime, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            Object orThrow = obj;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(orThrow);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(orThrow);
                MangoOutShareBackFlowDialog mangoOutShareBackFlowDialog = MangoOutShareBackFlowDialog.this;
                this.L$0 = mangoOutShareBackFlowDialog;
                this.label = 1;
                SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new MangoOutShareBackFlowDialog$clickOpen$1$result$1$deferred$1(mangoOutShareBackFlowDialog, null), 3, null);
                deferredAsync$default.invokeOnCompletion(new ALambdaS477S0200000_4(deferredAsync$default, (Deferred<? extends C097D>) safeContinuation, (Continuation<? super C097D>) 45));
                orThrow = safeContinuation.getOrThrow();
                if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (orThrow == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (orThrow instanceof BaseResponse) {
                BaseResponse baseResponse = (BaseResponse) orThrow;
                int i2 = baseResponse.status_code;
                if (i2 != 0 && i2 != 1) {
                    DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                    Context applicationContext = C1740710vI2.LIZJ().getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    DuxToastV2.makeShowSystemToast$default(duxToastV2, applicationContext, baseResponse.status_msg, null, null, 0, false, null, false, 252, null);
                } else {
                    BackFlowInfo backFlowInfo = new BackFlowInfo();
                    MangoOutShareBackFlowDialog mangoOutShareBackFlowDialog2 = MangoOutShareBackFlowDialog.this;
                    backFlowInfo.setActivityType(mangoOutShareBackFlowDialog2.activityType);
                    backFlowInfo.setActivityId(mangoOutShareBackFlowDialog2.activityId);
                    backFlowInfo.setJumpSchema(mangoOutShareBackFlowDialog2.schema);
                    if (baseResponse.status_code == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    backFlowInfo.setRepeat(Boxing.boxBoolean(z));
                    backFlowInfo.setExt(mangoOutShareBackFlowDialog2.extMap);
                    MangoOutShareBackFlowDialog mangoOutShareBackFlowDialog3 = MangoOutShareBackFlowDialog.this;
                    mangoOutShareBackFlowDialog3.enterChat(mangoOutShareBackFlowDialog3.shareSecUid, backFlowInfo);
                }
                C1866710yZG.LJFF("mango_reflow_result", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_success", ProfileManager.VERSION), TuplesKt.to("error_code", String.valueOf(baseResponse.error_code)), TuplesKt.to("error_domain", baseResponse.status_msg), TuplesKt.to("activity_type", MangoOutShareBackFlowDialog.this.activityType), TuplesKt.to("activity_id", MangoOutShareBackFlowDialog.this.activityId), TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - this.$startTime)), TuplesKt.to("reflow_status", String.valueOf(baseResponse.status_code)), TuplesKt.to("share_sec_uid", MangoOutShareBackFlowDialog.this.shareSecUid)));
            } else if (orThrow instanceof ApiServerException) {
                ApiServerException apiServerException = (ApiServerException) orThrow;
                if (apiServerException.getErrorCode() == 1) {
                    BackFlowInfo backFlowInfo2 = new BackFlowInfo();
                    MangoOutShareBackFlowDialog mangoOutShareBackFlowDialog4 = MangoOutShareBackFlowDialog.this;
                    backFlowInfo2.setActivityType(mangoOutShareBackFlowDialog4.activityType);
                    backFlowInfo2.setActivityId(mangoOutShareBackFlowDialog4.activityId);
                    backFlowInfo2.setJumpSchema(mangoOutShareBackFlowDialog4.schema);
                    backFlowInfo2.setRepeat(Boxing.boxBoolean(true));
                    backFlowInfo2.setExt(mangoOutShareBackFlowDialog4.extMap);
                    MangoOutShareBackFlowDialog mangoOutShareBackFlowDialog5 = MangoOutShareBackFlowDialog.this;
                    mangoOutShareBackFlowDialog5.enterChat(mangoOutShareBackFlowDialog5.shareSecUid, backFlowInfo2);
                } else {
                    DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
                    Context applicationContext2 = C1740710vI2.LIZJ().getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                    DuxToastV2.makeShowSystemToast$default(duxToastV22, applicationContext2, apiServerException.getErrorMsg(), null, null, 0, false, null, false, 252, null);
                }
                C1866710yZG.LJFF("mango_reflow_result", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_success", "0"), TuplesKt.to("error_code", String.valueOf(apiServerException.getErrorCode())), TuplesKt.to("error_domain", apiServerException.getErrorMsg()), TuplesKt.to("activity_type", MangoOutShareBackFlowDialog.this.activityType), TuplesKt.to("activity_id", MangoOutShareBackFlowDialog.this.activityId), TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - this.$startTime)), TuplesKt.to("reflow_status", String.valueOf(apiServerException.getErrorCode())), TuplesKt.to("share_sec_uid", MangoOutShareBackFlowDialog.this.shareSecUid)));
            }
            return Unit.INSTANCE;
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        BackFlowPageInfo backFlowInfo;
        GenericDraweeHierarchy genericDraweeHierarchy;
        String config;
        String subTitle;
        String title;
        Map<String, OutShareBehaviorInfo> behaviorData;
        OutShareBehaviorInfo outShareBehaviorInfo;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d1bbe);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.content_layout);
        DraweeView draweeView = (DraweeView) findViewById(R.id._0oy_res_0x7f0aadbe);
        AvatarImageView avatarImageView = (AvatarImageView) findViewById(R.id.bed);
        DuxTextView duxTextView = (DuxTextView) findViewById(R.id.si5);
        TextView textView = (TextView) findViewById(R.id.vz6);
        TextView textView2 = (TextView) findViewById(R.id.uqu);
        this.openBtn = (DmtTextView) findViewById(R.id.sj3);
        View viewFindViewById = findViewById(R.id.cjk);
        Bundle bundle2 = this.extra;
        String titleUrl = null;
        if (bundle2 != null) {
            string = bundle2.getString("share_sec_uid");
        } else {
            string = null;
        }
        this.shareSecUid = string;
        Bundle bundle3 = this.extra;
        if (bundle3 != null) {
            string2 = bundle3.getString("activity_type");
        } else {
            string2 = null;
        }
        this.activityType = string2;
        Bundle bundle4 = this.extra;
        if (bundle4 != null) {
            string3 = bundle4.getString("activity_id");
        } else {
            string3 = null;
        }
        this.activityId = string3;
        Bundle bundle5 = this.extra;
        if (bundle5 != null) {
            string4 = bundle5.getString("schema");
        } else {
            string4 = null;
        }
        this.schema = string4;
        if (string4 == null || !StringsKt__StringsKt.contains$default((CharSequence) string4, (CharSequence) "://", false, 2, (Object) null)) {
            this.schema = URLDecoder.decode(this.schema);
        }
        Bundle bundle6 = this.extra;
        if (bundle6 != null) {
            string5 = bundle6.getString("ext");
        } else {
            string5 = null;
        }
        String strDecode = URLDecoder.decode(string5);
        if (!TextUtils.isEmpty(strDecode)) {
            try {
                this.extMap = new HashMap<>();
                JSONObject jSONObject = new JSONObject(strDecode);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    HashMap<String, String> map = this.extMap;
                    if (map != null) {
                        String strOptString = jSONObject.optString(next);
                        if (strOptString == null) {
                            strOptString = "";
                        }
                        map.put(next, strOptString);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.new24.man3.man25", "oc", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
            }
        }
        OutShareBehaviorInfoData outShareBehaviorInfoData = ABMangoOutShareInfoSetting.LIZ;
        String str = this.activityType;
        if (!TextUtils.isEmpty(str) && (behaviorData = ABMangoOutShareInfoSetting.LIZJ().getBehaviorData()) != null && (outShareBehaviorInfo = behaviorData.get(str)) != null) {
            backFlowInfo = outShareBehaviorInfo.getBackFlowInfo();
        } else {
            backFlowInfo = null;
        }
        this.pageInfo = backFlowInfo;
        if (PlatformAbility.LIZIZ.getAccount().isLogin()) {
            if (duxTextView != null) {
                duxTextView.setVisibility(0);
            }
            if (avatarImageView != null) {
                avatarImageView.setVisibility(0);
            }
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZIZ = this.shareSecUid;
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "back_flow";
            IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS225S0300000_2(this, avatarImageView, duxTextView, 10));
            if (duxTextView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS16S0200000_2(duxTextView, this, 715));
            }
            if (avatarImageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageView, new ACListenerS16S0200000_2(avatarImageView, this, 716));
            }
        } else {
            if (duxTextView != null) {
                duxTextView.setVisibility(8);
            }
            if (avatarImageView != null) {
                avatarImageView.setVisibility(8);
            }
        }
        if (textView != null) {
            BackFlowPageInfo backFlowPageInfo = this.pageInfo;
            if (backFlowPageInfo != null) {
                title = backFlowPageInfo.getTitle();
            } else {
                title = null;
            }
            textView.setText(title);
        }
        if (textView2 != null) {
            BackFlowPageInfo backFlowPageInfo2 = this.pageInfo;
            if (backFlowPageInfo2 != null) {
                subTitle = backFlowPageInfo2.getSubTitle();
            } else {
                subTitle = null;
            }
            textView2.setText(subTitle);
        }
        DmtTextView dmtTextView = this.openBtn;
        if (dmtTextView != null) {
            BackFlowPageInfo backFlowPageInfo3 = this.pageInfo;
            if (backFlowPageInfo3 != null) {
                config = backFlowPageInfo3.getConfig();
            } else {
                config = null;
            }
            dmtTextView.setText(config);
        }
        if (draweeView != null) {
            genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy();
        } else {
            genericDraweeHierarchy = null;
        }
        if (genericDraweeHierarchy != null) {
            RoundingParams roundingParams = new RoundingParams();
            roundingParams.setCornersRadii(DuxUnitExtensionKt.dp2px(20.0f), DuxUnitExtensionKt.dp2px(20.0f), 0.0f, 0.0f);
            genericDraweeHierarchy.setRoundingParams(roundingParams);
        }
        if (draweeView != null) {
            draweeView.setHierarchy(genericDraweeHierarchy);
        }
        C555440Ljf c555440Ljf = new C555440Ljf(draweeView);
        c555440Ljf.LIZ("cause_MangoOutShareBackFlowDialog");
        BackFlowPageInfo backFlowPageInfo4 = this.pageInfo;
        if (backFlowPageInfo4 != null) {
            titleUrl = backFlowPageInfo4.getTitleUrl();
        }
        c555440Ljf.LIZ.LIZLLL = titleUrl;
        CircleOptions.Builder builder = new CircleOptions.Builder();
        builder.LJFF = new C1892540zEv(DuxUnitExtensionKt.dp2px(20.0f), DuxUnitExtensionKt.dp2px(20.0f), 0.0f, 0.0f);
        CircleOptions circleOptionsBuild = builder.build();
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJJ = circleOptionsBuild;
        ImFrescoHelper.loadFresco(frescoLoadParams);
        DmtTextView dmtTextView2 = this.openBtn;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS9S0300000_8(dmtTextView2, this, linearLayout, 8));
        }
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS16S0200000_2(viewFindViewById, this, 717));
        }
        C1866710yZG.LJFF("token_find_show", ABMangoOutShareInfoSetting.LIZIZ(this.activityType));
        mobDialogEvent("show", "");
    }

    public final Job mobDialogEvent(String str, String str2) {
        return IMGrowthAsyncExtKt.LIZ(EmptyCoroutineContext.INSTANCE, new C2431911(str, str2, null));
    }

    public final void enterChat(String str, BackFlowInfo backFlowInfo) {
        IMModuleTag iMModuleTag = IMModuleTag.MANGO_CONTACT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("backflow enterChat secUid =");
        sb.append(str);
        sb.append(" backFlowInfo = ");
        sb.append(backFlowInfo);
        sb.append(' ');
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (TextUtils.isEmpty(str)) {
            IMLog2.LIZJ(iMModuleTag, "backflow enterChat secUid is null");
            return;
        }
        OutShareBehaviorInfoData outShareBehaviorInfoData = ABMangoOutShareInfoSetting.LIZ;
        Map mapLIZIZ = ABMangoOutShareInfoSetting.LIZIZ(this.activityType);
        if (mapLIZIZ == null) {
            mapLIZIZ = new LinkedHashMap();
        }
        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
        Context contextLIZJ = C1740710vI2.LIZJ();
        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
        c0lkr.LIZJ = str;
        c0lkr.LJI = "mango_reflow_alert";
        c0lkr.LJII = "";
        c0lkr.LIZIZ(mapLIZIZ);
        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
        businessExtra.setNeedHalfScreen(true);
        businessExtra.setEnterFromEnum(40);
        businessExtra.setBackFlowInfo(backFlowInfo);
        businessExtra.setSkipMultiActivityChecking(true);
        c0lkr.LJIIIIZZ = businessExtra;
        iChatRoomServiceLIZIZ.LJJLIIIJJI(contextLIZJ, c0lkr.LIZ(), null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MangoOutShareBackFlowDialog(Context context, Bundle extra, Function0<Unit> function0) {
        super(context, R.style.__res_0x7f120946);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.extra = extra;
        this.callback = function0;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fillValues(java.util.Map.Entry<java.lang.String, java.lang.String> r7, java.lang.String r8, kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.String, java.lang.String>> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoOutShareBackFlowDialog.C2431901
            if (r0 == 0) goto L69
            r5 = r9
            com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoOutShareBackFlowDialog$fillValues$1 r5 = (com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoOutShareBackFlowDialog.C2431901) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L69
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L33
            if (r0 != r3) goto L6f
            java.lang.Object r2 = r5.L$0
            kotlin.ResultKt.throwOnFailure(r1)
        L24:
            java.lang.Number r1 = (java.lang.Number) r1
            int r0 = r1.intValue()
            java.lang.String r1 = java.lang.String.valueOf(r0)
        L2e:
            kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r1)
            return r0
        L33:
            kotlin.ResultKt.throwOnFailure(r1)
            java.lang.Object r2 = r7.getKey()
            java.lang.Object r1 = r7.getValue()
            r0 = r1
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt.isNonNullOrEmpty(r0)
            if (r0 == 0) goto L49
            if (r1 != 0) goto L2e
        L49:
            java.lang.Object r1 = r7.getKey()
            java.lang.String r0 = "streak_status"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L66
            java.lang.String r1 = X.C1754620veT.LIZJ(r8)
            X.15Nv r0 = X.C20553215Nv.LIZIZ
            r5.L$0 = r2
            r5.label = r3
            java.lang.Object r1 = r0.LJJIFFI(r1, r5)
            if (r1 != r4) goto L24
            return r4
        L66:
            java.lang.String r1 = ""
            goto L2e
        L69:
            com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoOutShareBackFlowDialog$fillValues$1 r5 = new com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoOutShareBackFlowDialog$fillValues$1
            r5.<init>(r9)
            goto L12
        L6f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoOutShareBackFlowDialog.fillValues(java.util.Map$Entry, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
