package kotlin.jvm.internal;

import X.AbstractC1851640yAx;
import X.AbstractC1851800yBD;
import X.AbstractC1859420yNV;
import X.C0KHD;
import X.C1726060uuP;
import X.C1744080vNT;
import X.C1754620veT;
import X.C1820650xMy;
import X.C1851410yAa;
import X.C1852270yBy;
import X.C1859170yN6;
import X.C1865570yXQ;
import X.C1865580yXR;
import X.InterfaceC1852260yBx;
import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.fusion.business.XrGameSceneManager;
import com.bytedance.android.xr.xrsdk_api.model.XrGameInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.PushBody;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.backpack.IMGroupPanelRouteCenterRoute;
import com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.card.birthdaywishes.DownloadProgressDialog;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.messagecard.birthdaywishes.BirthdayMvViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.hint.SessionHintGenerator;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.TopWindowType;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.conversation.WorkBenchConversationFragment;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.mvtheme.BirthdayBlessMvParam;
import com.ss.android.ugc.aweme.mvtheme.BirthdayEffectTemplate;
import com.ss.android.ugc.aweme.playlet.push.PletletPushResponse;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.mvtheme.OpenEditPageWithMvThemeParam;
import com.ss.android.ugc.aweme.services.mvtheme.TinyCameraToolSession;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMob;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMobHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ToolsServiceHelper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public class ALambdaS113S0400000_36 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws JSONException {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [T, java.lang.Object, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS113S0400000_36 aLambdaS113S0400000_36, Object obj) {
        ?? it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS113S0400000_36.l1;
        objectRef.element = it;
        IMGroupPanelRouteCenterRoute.open$jumpToTargetPanel((IMGroupPanelRouteCenterRoute) aLambdaS113S0400000_36.l3, objectRef, (Uri) aLambdaS113S0400000_36.l2, (Bundle) aLambdaS113S0400000_36.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS113S0400000_36 aLambdaS113S0400000_36, Object obj) throws JSONException {
        String roomId;
        XrGameInfo xrGameInfo;
        ((Boolean) obj).booleanValue();
        ResultData resultData = (ResultData) aLambdaS113S0400000_36.l0;
        if (resultData != null && (xrGameInfo = (XrGameInfo) resultData.getData()) != null) {
            ((XrGameSceneManager) aLambdaS113S0400000_36.l3).LJJ(xrGameInfo);
        }
        ((Function1) aLambdaS113S0400000_36.l2).invoke(Boolean.TRUE);
        C1820650xMy c1820650xMy = C1820650xMy.LIZ;
        String effectId = ((Effect) aLambdaS113S0400000_36.l1).getEffectId();
        String name = ((Effect) aLambdaS113S0400000_36.l1).getName();
        ServerRoom serverRoom = ((XrGameSceneManager) aLambdaS113S0400000_36.l3).LIZ.LIZJ;
        if (serverRoom != null) {
            roomId = serverRoom.getRoomId();
        } else {
            roomId = null;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (roomId != null) {
            try {
                jSONObject.put("room_id", roomId);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.fus.mon.xre", "lcgacha", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (effectId != null) {
            jSONObject.put("game_id", effectId);
        }
        if (name != null) {
            jSONObject.put("game_name", name);
        }
        C1820650xMy.LJFF(c1820650xMy, "rtv_effect_game_dev_change", jSONObject, jSONObject2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS113S0400000_36 aLambdaS113S0400000_36, Object obj) {
        if (((AbstractC1851640yAx) aLambdaS113S0400000_36.l3).LJJLIIIIJ().getContext() != null) {
            IconInfo iconInfo = (IconInfo) aLambdaS113S0400000_36.l0;
            AbstractC1851800yBD abstractC1851800yBD = (AbstractC1851800yBD) aLambdaS113S0400000_36.l1;
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS113S0400000_36.l2;
            if (iconInfo != null && iconInfo.LJJI() == TopWindowType.TogetherWatchBigRoom.getType() && (abstractC1851800yBD instanceof C1851410yAa)) {
                C1851410yAa c1851410yAa = (C1851410yAa) abstractC1851800yBD;
                if ((c1851410yAa instanceof C1851410yAa) && !c1851410yAa.LJIILL()) {
                    c1851410yAa.LIZJ.storeBoolean(PlatformAbility.LIZIZ.getAccount().getCurUserId(), true);
                    EventBusWrapper.post(new C1852270yBy());
                }
            }
            if (!TextUtils.isEmpty((CharSequence) objectRef.element)) {
                C1726060uuP.LIZJ((String) objectRef.element, "top_window", "smart_router");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS113S0400000_36 aLambdaS113S0400000_36, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C0KHD.LIZ(Integer.valueOf(((C1865580yXR) aLambdaS113S0400000_36.l1).f));
            C1865570yXQ c1865570yXQ = ((WorkBenchConversationFragment) aLambdaS113S0400000_36.l3).h;
            if (c1865570yXQ == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c1865570yXQ = null;
            }
            Integer num = (Integer) aLambdaS113S0400000_36.l2;
            C1865580yXR conv = (C1865580yXR) aLambdaS113S0400000_36.l0;
            c1865570yXQ.getClass();
            Intrinsics.checkNotNullParameter(conv, "conv");
            if (num != null) {
                int iIntValue = num.intValue();
                c1865570yXQ.mItems.remove(conv);
                c1865570yXQ.notifyItemRemoved(iIntValue);
                c1865570yXQ.notifyItemRangeChanged(iIntValue, c1865570yXQ.getItemCount() - iIntValue);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS113S0400000_36 r8, java.lang.Object r9) {
        /*
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            java.lang.Object r0 = r8.l2
            X.0yNV r0 = (X.AbstractC1859420yNV) r0
            r4 = 1
            r0.LJI(r4)
            if (r9 == 0) goto L12
            int r0 = r9.length()
            if (r0 != 0) goto L32
        L12:
            java.lang.Object r0 = r8.l2
            X.0yNV r0 = (X.AbstractC1859420yNV) r0
            boolean r0 = r0.LIZLLL
            if (r0 != 0) goto L30
            java.lang.Object r0 = r8.l3
            com.ss.android.ugc.aweme.im.sdk.module.session.session.hint.SessionHintGenerator r0 = (com.ss.android.ugc.aweme.im.sdk.module.session.session.hint.SessionHintGenerator) r0
            X.0yNV r2 = r0.LIZLLL()
            java.lang.Object r1 = r8.l3
            com.ss.android.ugc.aweme.im.sdk.module.session.session.hint.SessionHintGenerator r1 = (com.ss.android.ugc.aweme.im.sdk.module.session.session.hint.SessionHintGenerator) r1
            java.lang.Object r0 = r8.l0
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r1.LIZIZ(r2, r0)
        L2d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L30:
            if (r9 == 0) goto L4b
        L32:
            int r0 = r9.length()
            if (r0 == 0) goto L4b
            java.lang.Object r0 = r8.l2
            X.0yNV r0 = (X.AbstractC1859420yNV) r0
            boolean r0 = r0.LJII()
            if (r0 == 0) goto L92
            java.lang.Object r0 = r8.l3
            com.ss.android.ugc.aweme.im.sdk.module.session.session.hint.SessionHintGenerator r0 = (com.ss.android.ugc.aweme.im.sdk.module.session.session.hint.SessionHintGenerator) r0
            int r1 = r0.LIZJ
            r0 = 3
            if (r1 < r0) goto L92
        L4b:
            java.lang.Object r0 = r8.l2
            X.0yNV r0 = (X.AbstractC1859420yNV) r0
            java.util.Set r0 = r0.LIZ()
            if (r0 == 0) goto Ld1
            java.lang.Object r7 = r8.l3
            com.ss.android.ugc.aweme.im.sdk.module.session.session.hint.SessionHintGenerator r7 = (com.ss.android.ugc.aweme.im.sdk.module.session.session.hint.SessionHintGenerator) r7
            java.lang.Object r6 = r8.l1
            X.0yN6 r6 = (X.C1859170yN6) r6
            java.util.Iterator r5 = r0.iterator()
        L61:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Ld1
            java.lang.Object r3 = r5.next()
            X.0vce r3 = (X.C1753490vce) r3
            java.util.LinkedHashMap<java.lang.Integer, X.0yNV> r1 = r7.LIZ
            int r0 = r3.LIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r1.get(r0)
            X.0yNV r2 = (X.AbstractC1859420yNV) r2
            if (r2 == 0) goto L61
            boolean r0 = r2.LIZJ()
            r0 = r0 ^ 1
            if (r0 == 0) goto L61
            r2.LIZLLL = r4
            kotlin.jvm.internal.ALambdaS509S0200000_36 r1 = new kotlin.jvm.internal.ALambdaS509S0200000_36
            r0 = 58
            r1.<init>(r3, r6, r0)
            r7.LIZIZ(r2, r1)
            goto L61
        L92:
            java.lang.Object r0 = r8.l2
            X.0yNV r0 = (X.AbstractC1859420yNV) r0
            r0.LIZJ = r4
            java.lang.Object r3 = r8.l1
            X.0yN6 r3 = (X.C1859170yN6) r3
            int r2 = r0.LJ()
            r3.getClass()
            java.lang.String r0 = "hint"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.util.List<java.lang.Integer> r1 = r3.LIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.add(r0)
            android.text.SpannableStringBuilder r0 = r3.LIZIZ
            r0.append(r9)
            java.lang.Object r1 = r8.l3
            com.ss.android.ugc.aweme.im.sdk.module.session.session.hint.SessionHintGenerator r1 = (com.ss.android.ugc.aweme.im.sdk.module.session.session.hint.SessionHintGenerator) r1
            java.lang.Object r0 = r8.l2
            X.0yNV r0 = (X.AbstractC1859420yNV) r0
            r1.getClass()
            boolean r0 = r0.LJII()
            if (r0 == 0) goto L4b
            int r0 = r1.LIZJ
            int r0 = r0 + 1
            r1.LIZJ = r0
            goto L4b
        Ld1:
            java.lang.Object r1 = r8.l0
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.Object r0 = r8.l1
            X.0yN6 r0 = (X.C1859170yN6) r0
            r1.invoke(r0)
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS113S0400000_36.invoke$3(kotlin.jvm.internal.ALambdaS113S0400000_36, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS113S0400000_36 aLambdaS113S0400000_36, Object obj) {
        String displayName;
        String nickName;
        UrlModel urlModel;
        Pair pair = (Pair) obj;
        DownloadProgressDialog downloadProgressDialog = ((BirthdayMvViewModel) aLambdaS113S0400000_36.l3).e;
        if (downloadProgressDialog != null) {
            downloadProgressDialog.cancel();
        }
        BirthdayMvViewModel birthdayMvViewModel = (BirthdayMvViewModel) aLambdaS113S0400000_36.l3;
        Context context = (Context) aLambdaS113S0400000_36.l0;
        Object first = pair.getFirst();
        Effect effect = (Effect) pair.getSecond();
        BirthdayMvViewModel birthdayMvViewModel2 = (BirthdayMvViewModel) aLambdaS113S0400000_36.l3;
        List<Effect> list = (List) aLambdaS113S0400000_36.l2;
        birthdayMvViewModel2.getClass();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (Effect effect2 : list) {
            String effectId = effect2.getEffectId();
            String name = effect2.getName();
            String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) effect2.getIconUrl().getUrlList());
            if (str == null) {
                str = "";
            }
            arrayList.add(new BirthdayEffectTemplate(effectId, name, str));
        }
        BirthdayBlessMvParam birthdayBlessMvParam = new BirthdayBlessMvParam(arrayList);
        SingleSessionInfo singleSessionInfo = (SingleSessionInfo) aLambdaS113S0400000_36.l1;
        birthdayMvViewModel.getClass();
        Bundle bundle = new Bundle();
        IMUser singleChatFromUser = singleSessionInfo.getSingleChatFromUser();
        final Function1 function1 = null;
        if (singleChatFromUser != null) {
            displayName = singleChatFromUser.getDisplayName();
        } else {
            displayName = null;
        }
        bundle.putString("conversation_show_name", displayName);
        if (singleChatFromUser != null) {
            nickName = singleChatFromUser.getNickName();
        } else {
            nickName = null;
        }
        bundle.putString("im_to_user_nick_name", nickName);
        if (singleChatFromUser == null || (urlModel = singleChatFromUser.getDisplayAvatar()) == null) {
            urlModel = new UrlModel();
        }
        bundle.putSerializable("send_to_user_head", urlModel);
        bundle.putString("to_user_id", String.valueOf(C1754620veT.LJ(singleSessionInfo.getConversationId())));
        bundle.putString("shoot_way", "birthday_card");
        bundle.putString("enter_from", "from_chat");
        bundle.putInt("extra_launch_type", 1);
        bundle.putString("conversation_id", singleSessionInfo.getConversationId());
        bundle.putInt("extra_request_code", 8);
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        OpenEditPageWithMvThemeParam openEditPageWithMvThemeParam = new OpenEditPageWithMvThemeParam((FragmentActivity) context, new TinyCameraToolSession("chat", "happy_birthday", string), CollectionsKt__CollectionsJVMKt.listOf(first), effect, CollectionsKt__CollectionsKt.emptyList(), new HashMap(), new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.messagecard.birthdaywishes.BirthdayMvViewModel$openMvEditPage$param$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                boolean zBooleanValue = bool.booleanValue();
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.valueOf(zBooleanValue));
                }
                return Unit.INSTANCE;
            }
        }, bundle);
        IExternalService iExternalServiceLIZ = ToolsServiceHelper.LIZ();
        if (iExternalServiceLIZ != null) {
            String conversationId = singleSessionInfo.getConversationId();
            LinkScene linkScene = LinkScene.UPLOAD;
            C1744080vNT.LIZ(birthdayMvViewModel, conversationId, linkScene);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(singleSessionInfo.getConversationId());
            sb.append("_camera");
            C1744080vNT.LJIIJ(birthdayMvViewModel, StringBuilderCache.release(sb), linkScene);
            iExternalServiceLIZ.abilityService().mvThemeService().openBirthdayBlessMvEditPage(openEditPageWithMvThemeParam, birthdayBlessMvParam);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|2|(1:4)|5|(1:7)|8|(1:10)|11|(1:18)(3:(0)|16|17)|19|23|20|16|17) */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00f4, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00f5, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.s.a.u.aw.pla2.pus.PlayletCustomPushUtil", "onPushShow", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        kotlin.Result.m1866constructorimpl(kotlin.ResultKt.createFailure(r4));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS113S0400000_36 r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS113S0400000_36.invoke$6(kotlin.jvm.internal.ALambdaS113S0400000_36, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS113S0400000_36 aLambdaS113S0400000_36, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair<Integer, Integer> pairLIZJ = ((GenericEffectPanelMobHelper) aLambdaS113S0400000_36.l3).e.LIZJ();
        GenericEffectPanelMob.LIZ(((GenericEffectPanelMobHelper) aLambdaS113S0400000_36.l3).a, creativeMobEvent);
        creativeMobEvent.appendParam("tab_type", "main_panel");
        creativeMobEvent.appendParam("mv_source", CollectionsKt___CollectionsKt.joinToString$default((List) aLambdaS113S0400000_36.l2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, new ALambdaS920S0100000_36((GenericEffectPanelMobHelper) aLambdaS113S0400000_36.l3, 549), 30, null));
        creativeMobEvent.appendParam("mv_index", CollectionsKt___CollectionsKt.joinToString$default((List) aLambdaS113S0400000_36.l0, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        creativeMobEvent.appendParam("mv_request_id", CollectionsKt___CollectionsKt.joinToString$default((List) aLambdaS113S0400000_36.l1, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS394S0000000_36.get$arr$(159), 30, null));
        creativeMobEvent.appendParam("mv_type", CollectionsKt___CollectionsKt.joinToString$default((List) aLambdaS113S0400000_36.l1, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS394S0000000_36.get$arr$(BalanceExecutionNormalLow.ID), 30, null));
        creativeMobEvent.appendParam("mv_list", CollectionsKt___CollectionsKt.joinToString$default((List) aLambdaS113S0400000_36.l1, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS394S0000000_36.get$arr$(161), 30, null));
        creativeMobEvent.appendParam("pic_cnt", String.valueOf(pairLIZJ.getSecond()));
        creativeMobEvent.appendParam("video_cnt", String.valueOf(pairLIZJ.getFirst()));
        creativeMobEvent.appendParam("skip_cnt", ((List) aLambdaS113S0400000_36.l1).size());
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, ((GenericEffectPanelMobHelper) aLambdaS113S0400000_36.l3).d);
        ((GenericEffectPanelMobHelper) aLambdaS113S0400000_36.l3).LJIILJJIL(creativeMobEvent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS113S0400000_36(BirthdayMvViewModel birthdayMvViewModel, BirthdayMvViewModel birthdayMvViewModel2, Context context, List<? extends Effect> list, SingleSessionInfo singleSessionInfo) {
        super(1);
        this.$t = singleSessionInfo;
        this.l3 = birthdayMvViewModel;
        this.l0 = birthdayMvViewModel2;
        this.l2 = context;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS113S0400000_36(ResultData resultData, ResultData<XrGameInfo> resultData2, Function1<? super Boolean, Unit> function1, Effect effect, XrGameSceneManager xrGameSceneManager) {
        super(1);
        this.$t = xrGameSceneManager;
        this.l0 = resultData;
        this.l2 = resultData2;
        this.l1 = function1;
        this.l3 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS113S0400000_36(AbstractC1851640yAx abstractC1851640yAx, AbstractC1851640yAx<InterfaceC1852260yBx> abstractC1851640yAx2, IconInfo iconInfo, AbstractC1851800yBD abstractC1851800yBD, Ref.ObjectRef<String> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l3 = abstractC1851640yAx;
        this.l0 = abstractC1851640yAx2;
        this.l1 = iconInfo;
        this.l2 = abstractC1851800yBD;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS113S0400000_36(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, IMGroupPanelRouteCenterRoute iMGroupPanelRouteCenterRoute, Uri uri, Bundle bundle) {
        super(1);
        this.$t = bundle;
        this.l1 = objectRef;
        this.l3 = objectRef2;
        this.l2 = iMGroupPanelRouteCenterRoute;
        this.l0 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS113S0400000_36(C1865580yXR c1865580yXR, WorkBenchConversationFragment workBenchConversationFragment, Integer num, C1865580yXR c1865580yXR2, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1865580yXR;
        this.l3 = workBenchConversationFragment;
        this.l2 = num;
        this.l0 = c1865580yXR2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS113S0400000_36(Activity activity, NotificationManager notificationManager, PletletPushResponse pletletPushResponse, PushBody pushBody, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l1 = notificationManager;
        this.l3 = pletletPushResponse;
        this.l2 = pushBody;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS113S0400000_36(AbstractC1859420yNV abstractC1859420yNV, AbstractC1859420yNV abstractC1859420yNV2, SessionHintGenerator sessionHintGenerator, Function1<? super C1859170yN6, Unit> function1, C1859170yN6 c1859170yN6) {
        super(1);
        this.$t = c1859170yN6;
        this.l2 = abstractC1859420yNV;
        this.l3 = abstractC1859420yNV2;
        this.l0 = sessionHintGenerator;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS113S0400000_36(GenericEffectPanelMobHelper genericEffectPanelMobHelper, GenericEffectPanelMobHelper genericEffectPanelMobHelper2, List<String> list, List<Integer> list2, List<GenericEffectPanelModel> list3) {
        super(1);
        this.$t = list3;
        this.l3 = genericEffectPanelMobHelper;
        this.l2 = genericEffectPanelMobHelper2;
        this.l0 = list;
        this.l1 = list2;
    }
}
