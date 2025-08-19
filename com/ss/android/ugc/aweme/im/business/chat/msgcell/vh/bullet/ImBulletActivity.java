package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.bullet;

import X.C0FQE;
import X.C1123730fEu;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1723450uqC;
import X.C1745320vPT;
import X.C1754620veT;
import X.C1854550yFe;
import X.C568800MCl;
import X.C960640azr;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ImDynamicPatch;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.bullet.abmock.ABImBulletHunterRefactorExp;
import com.ss.android.ugc.aweme.im.bullet.bean.ConversationInfo;
import com.ss.android.ugc.aweme.im.bullet.bean.MessageInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class ImBulletActivity extends BackPressOwnerActivity {
    public static final /* synthetic */ int h = 0;
    public int b;
    public long c = 1000;
    public boolean d;
    public String e;
    public boolean f;
    public SessionInfo g;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        if (this.f) {
            EventBusWrapper.post(new C960640azr(false));
        }
        overridePendingTransition(R.anim.__res_0x7f01019e, X3(false));
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.vh.bul.imb10", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_bullet_ImBulletActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.bu.cha.msgcell.vh.bul.imb10", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_bullet_ImBulletActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final int X3(boolean z) {
        int i = this.b;
        if (i != 1) {
            if (i != 2) {
                return 0;
            }
            if (z) {
                return R.anim.__res_0x7f0101a6;
            }
            return R.anim.__res_0x7f0101a7;
        }
        if (z) {
            return R.anim.__res_0x7f0101a4;
        }
        return R.anim.__res_0x7f0101a5;
    }

    @Subscribe
    public final void onEvent(C1123730fEu event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("收到CloseImBulletContainerEvent：containerId:");
        sb.append(event.LIZ);
        sb.append(", current containerId is :");
        sb.append(this.e);
        IMLog.i(StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(event.LIZ, this.e)) {
            finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws NumberFormatException {
        int intExtra;
        Serializable serializableExtra;
        SessionInfo sessionInfo;
        boolean booleanExtra;
        String stringExtra;
        final String stringExtra2;
        Serializable serializableExtra2;
        Map mapEmptyMap;
        int i;
        String str;
        String str2;
        String str3;
        Integer num;
        Integer num2;
        String str4;
        String str5;
        String str6;
        String strValueOf;
        int i2;
        String name = ImBulletActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent != null) {
            intExtra = intent.getIntExtra("open_mode", 0);
        } else {
            intExtra = 0;
        }
        this.b = intExtra;
        overridePendingTransition(X3(true), R.anim.__res_0x7f01019e);
        Intent intent2 = getIntent();
        long longExtra = 1000;
        if (intent2 != null) {
            longExtra = intent2.getLongExtra("time_out", 1000L);
        }
        this.c = longExtra;
        Intent intent3 = getIntent();
        if (intent3 != null) {
            serializableExtra = intent3.getSerializableExtra("session_info");
        } else {
            serializableExtra = null;
        }
        if (serializableExtra instanceof SessionInfo) {
            sessionInfo = (SessionInfo) serializableExtra;
        } else {
            sessionInfo = null;
        }
        this.g = sessionInfo;
        Intent intent4 = getIntent();
        if (intent4 != null) {
            booleanExtra = intent4.getBooleanExtra("forbid_msg_scroll", false);
        } else {
            booleanExtra = false;
        }
        this.f = booleanExtra;
        if (booleanExtra) {
            EventBusWrapper.post(new C960640azr(true));
        }
        Intent intent5 = getIntent();
        if (intent5 != null) {
            stringExtra = intent5.getStringExtra("conversation_id");
        } else {
            stringExtra = null;
        }
        Intent intent6 = getIntent();
        if (intent6 != null) {
            stringExtra2 = intent6.getStringExtra("message_id");
        } else {
            stringExtra2 = null;
        }
        Intent intent7 = getIntent();
        if (intent7 != null) {
            serializableExtra2 = intent7.getSerializableExtra("im_dynamic_patch");
        } else {
            serializableExtra2 = null;
        }
        if (!(serializableExtra2 instanceof HashMap) || (mapEmptyMap = (HashMap) serializableExtra2) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        if (ABImBulletHunterRefactorExp.LIZ()) {
            i = R.layout.__res_0x7f0d1654;
        } else {
            i = R.layout.__res_0x7f0d1653;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, i);
        Object obj = mapEmptyMap.get("id");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        Object obj2 = mapEmptyMap.get("raw_data");
        if (obj2 instanceof String) {
            str2 = (String) obj2;
        } else {
            str2 = null;
        }
        Object obj3 = mapEmptyMap.get("schema");
        if (obj3 instanceof String) {
            str3 = (String) obj3;
        } else {
            str3 = null;
        }
        Object obj4 = mapEmptyMap.get("default_height");
        if (obj4 instanceof Integer) {
            num = (Integer) obj4;
        } else {
            num = null;
        }
        Object obj5 = mapEmptyMap.get("default_width");
        if (obj5 instanceof Integer) {
            num2 = (Integer) obj5;
        } else {
            num2 = null;
        }
        Object obj6 = mapEmptyMap.get("card_type");
        if (obj6 instanceof String) {
            str4 = (String) obj6;
        } else {
            str4 = null;
        }
        Object obj7 = mapEmptyMap.get("card_key");
        if (obj7 instanceof String) {
            str5 = (String) obj7;
        } else {
            str5 = null;
        }
        Object obj8 = mapEmptyMap.get("scene_type");
        if (obj8 instanceof String) {
            str6 = (String) obj8;
        } else {
            str6 = null;
        }
        ImDynamicPatch.Builder builder = new ImDynamicPatch.Builder();
        builder.id(str);
        builder.raw_data(str2);
        builder.schema(str3);
        builder.default_width(num2);
        builder.default_height(num);
        builder.card_type(str4);
        builder.card_key(str5);
        builder.scene_type(str6);
        final ImDynamicPatch imDynamicPatchBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(imDynamicPatchBuild, "build(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openMode: ");
        sb.append(this.b);
        sb.append(", timeOut: ");
        sb.append(this.c);
        sb.append(", patch: ");
        sb.append(imDynamicPatchBuild);
        IMLog.i(StringBuilderCache.release(sb));
        EventBusWrapper.register(this);
        final Conversation conversationLJII = C1723450uqC.LIZ().LJII(stringExtra);
        if (conversationLJII == null) {
            finish();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("conversation is null: ");
            sb2.append(stringExtra);
            IMLog.LIZJ(StringBuilderCache.release(sb2));
            return;
        }
        final long jLIZLLL = C568800MCl.LIZLLL();
        String str7 = "";
        if (!conversationLJII.isSingleChat()) {
            strValueOf = "";
        } else {
            strValueOf = String.valueOf(C1754620veT.LJ(conversationLJII.getConversationId()));
        }
        if (stringExtra == null) {
            stringExtra = "";
        }
        String strValueOf2 = String.valueOf(conversationLJII.getConversationShortId());
        int conversationType = conversationLJII.getConversationType();
        String strLJJJJ = ConversationExtKt.LJJJJ(conversationLJII);
        if (PlatformAbility.LIZIZ.getLegacy().isEnterpriseVerified(C0FQE.LIZIZ())) {
            str7 = "bluev";
        }
        String strLJJIIJZLJL = C1854550yFe.LJJIIJZLJL(this.g);
        String strValueOf3 = String.valueOf(jLIZLLL);
        String strLJJJJZ = ConversationExtKt.LJJJJZ(conversationLJII);
        if (ConversationExtKt.LLIIII(conversationLJII) && !ConversationExtKt.LLII(conversationLJII)) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        final ConversationInfo conversationInfo = new ConversationInfo(stringExtra, strValueOf2, conversationType, strLJJJJ, strLJJJJZ, str7, strLJJIIJZLJL, strValueOf3, strValueOf, i2);
        if (stringExtra2 != null && StringsKt__StringNumberConversionsKt.toLongOrNull(stringExtra2) != null) {
            long j = Long.parseLong(stringExtra2);
            final String str8 = strValueOf;
            final Function1<Message, Unit> function1 = new Function1<Message, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.bullet.ImBulletActivity.onCreate.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Message message) {
                    Message message2 = message;
                    if (message2 != null) {
                        Conversation conversation = conversationLJII;
                        long j2 = jLIZLLL;
                        String strValueOf4 = str8;
                        String str9 = stringExtra2;
                        ImBulletActivity imBulletActivity = this;
                        ImDynamicPatch imDynamicPatch = imDynamicPatchBuild;
                        ConversationInfo conversationInfo2 = conversationInfo;
                        Object contentObj = message2.getContentObj();
                        Intrinsics.checkNotNull(contentObj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent");
                        ImBulletViewContent imBulletViewContent = (ImBulletViewContent) contentObj;
                        if (!conversation.isSingleChat()) {
                            strValueOf4 = "";
                        } else if (j2 != message2.getSender()) {
                            strValueOf4 = String.valueOf(j2);
                        }
                        String uuid = message2.getUuid();
                        int type = imBulletViewContent.getType();
                        String strValueOf5 = String.valueOf(message2.getSender());
                        boolean zIsSelf = message2.isSelf();
                        String description = imBulletViewContent.getDescription();
                        if (description == null) {
                            description = "";
                        }
                        String pushDetail = imBulletViewContent.getPushDetail();
                        if (pushDetail == null) {
                            pushDetail = "";
                        }
                        imBulletActivity.Y3(imDynamicPatch, conversationInfo2, new MessageInfo(str9, uuid, type, strValueOf5, strValueOf4, zIsSelf ? 1 : 0, description, pushDetail));
                    } else {
                        this.Y3(imDynamicPatchBuild, conversationInfo, null);
                    }
                    return Unit.INSTANCE;
                }
            };
            C1745320vPT.LIZ().LJFF(j, conversationLJII, new IRequestListener<Message>() { // from class: X.0Etu
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Message message) {
                    function1.invoke(message);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    function1.invoke(null);
                }
            });
            return;
        }
        Y3(imDynamicPatchBuild, conversationInfo, null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ImBulletActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Y3(com.bytedance.im.core.proto.ImDynamicPatch r19, com.ss.android.ugc.aweme.im.bullet.bean.ConversationInfo r20, com.ss.android.ugc.aweme.im.bullet.bean.MessageInfo r21) {
        /*
            r18 = this;
            com.ss.android.ugc.aweme.im.bullet.bean.CardInfo r14 = new com.ss.android.ugc.aweme.im.bullet.bean.CardInfo
            r7 = r19
            java.lang.String r2 = r7.card_type
            java.lang.String r3 = ""
            if (r2 != 0) goto Lb
            r2 = r3
        Lb:
            java.lang.String r1 = r7.card_key
            if (r1 != 0) goto L10
            r1 = r3
        L10:
            java.lang.String r0 = r7.scene_type
            if (r0 == 0) goto L15
            r3 = r0
        L15:
            r13 = 0
            r9 = r13
            r14.<init>(r2, r1, r3, r13)
            com.ss.android.ugc.aweme.im.bullet.bean.ClientData r8 = new com.ss.android.ugc.aweme.im.bullet.bean.ClientData
            r17 = 0
            r12 = r21
            r11 = r20
            r10 = r8
            r15 = r13
            r16 = r13
            r10.<init>(r11, r12, r13, r14, r15, r16, r17)
            com.ss.android.ugc.aweme.im.bullet.api.IBulletService r1 = com.ss.android.ugc.aweme.im.bullet.IMBulletService.LJIILIIL()
            java.lang.String r0 = "IMCard"
            r3 = r18
            com.ss.android.ugc.aweme.im.bullet.api.IContainerView r5 = r1.generateBulletContainerView(r3, r0)
            boolean r0 = com.ss.android.ugc.aweme.im.zoom.IMViewZoomHelper.LIZJ()
            if (r0 == 0) goto L9a
            X.0y3O r0 = X.C1846950y3O.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.im.zoom.IMLargeFontModeOpt.LIZ()
            if (r0 == 0) goto L9a
            r0 = 1
        L47:
            r5.setZoom(r0)
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.bullet.api.IIMContainerView"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r0)
            X.0vQL r5 = (X.InterfaceC1745860vQL) r5
            r0 = 2131369211(0x7f0a1cfb, float:1.8358394E38)
            android.view.View r4 = r3.findViewById(r0)
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            r2 = r5
            android.view.View r2 = (android.view.View) r2
            android.view.ViewGroup$LayoutParams r0 = new android.view.ViewGroup$LayoutParams
            r1 = -1
            r0.<init>(r1, r1)
            r4.addView(r2, r0)
            boolean r0 = com.ss.android.ugc.aweme.im.bullet.abmock.ABImBulletHunterRefactorExp.LIZ()
            if (r0 != 0) goto L6f
            r5.setContainerSizeFlag(r1, r1)
        L6f:
            X.1Fpj r0 = new X.1Fpj
            r0.<init>()
            r5.setMBusinessLoadLifecycle(r0)
            X.0vQP r0 = new X.0vQP
            r0.<init>()
            r5.setMBulletLifeCycle(r0)
            X.0vQN r6 = new X.0vQN
            r14 = 248(0xf8, float:3.48E-43)
            r10 = r9
            r11 = r9
            r12 = r9
            r13 = r9
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14)
            r5.LIZIZ(r6, r3, r9)
            kotlin.jvm.internal.ALambdaS865S0100000_34 r2 = new kotlin.jvm.internal.ALambdaS865S0100000_34
            r0 = 531(0x213, float:7.44E-43)
            r2.<init>(r3, r0)
            long r0 = r3.c
            com.im.infra.utils.IMExtKt.LJIIJJI(r3, r2, r0)
            return
        L9a:
            r0 = 0
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.bullet.ImBulletActivity.Y3(com.bytedance.im.core.proto.ImDynamicPatch, com.ss.android.ugc.aweme.im.bullet.bean.ConversationInfo, com.ss.android.ugc.aweme.im.bullet.bean.MessageInfo):void");
    }
}
