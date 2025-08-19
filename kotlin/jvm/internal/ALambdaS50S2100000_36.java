package kotlin.jvm.internal;

import X.C1707880uR5;
import X.C1725450utQ;
import X.C1725460utR;
import X.C1725560utb;
import X.C1729700v0H;
import X.C1745020vOz;
import X.C1754270vdu;
import X.C1847520y4J;
import X.C562980Lvp;
import X.C817760Vvn;
import X.C901003Xh;
import X.InterfaceC1721510un4;
import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.abtest.ImSearchColorRing;
import com.ss.android.ugc.aweme.im.abtest.ImSearchEnterChatMob;
import com.ss.android.ugc.aweme.im.business.tickle.setting.vm.TickleSettingVM;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.search.history.ui.SingleHistoryViewHolder;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public class ALambdaS50S2100000_36 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS50S2100000_36 aLambdaS50S2100000_36, Object obj) {
        int i;
        int iIntValue;
        String str;
        BaseResponse rsp = (BaseResponse) obj;
        Intrinsics.checkNotNullParameter(rsp, "rsp");
        TickleSettingVM tickleSettingVM = (TickleSettingVM) aLambdaS50S2100000_36.l2;
        String str2 = aLambdaS50S2100000_36.s0;
        String str3 = aLambdaS50S2100000_36.s1;
        tickleSettingVM.getClass();
        if (Intrinsics.areEqual(str2, "allow_im_tickle_me")) {
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str3);
            if (intOrNull != null) {
                iIntValue = intOrNull.intValue();
                if (iIntValue == 1) {
                    str = "open";
                    i = R.string.__res_0x7f114023;
                }
                C1725560utb c1725560utb = C1725560utb.LIZ;
                C1725560utb.LIZ.LIZIZ(Integer.valueOf(iIntValue), null);
                C1725450utQ.LIZLLL(str, tickleSettingVM.g, tickleSettingVM.h);
            } else {
                iIntValue = 0;
            }
            str = "close";
            i = R.string.__res_0x7f114022;
            C1725560utb c1725560utb2 = C1725560utb.LIZ;
            C1725560utb.LIZ.LIZIZ(Integer.valueOf(iIntValue), null);
            C1725450utQ.LIZLLL(str, tickleSettingVM.g, tickleSettingVM.h);
        } else if (Intrinsics.areEqual(str2, "im_tickle_content")) {
            C1725560utb.LIZ.LIZIZ(null, str3);
            C1725450utQ.LIZJ(str3, tickleSettingVM.g, tickleSettingVM.h, true);
            i = R.string.__res_0x7f1149ba;
        } else {
            i = -1;
        }
        C1725460utR.LJ(str2, str3, true, null, tickleSettingVM.h);
        if (i != -1) {
            C1745020vOz.LJII(PlatformAbility.LIZIZ.getApplication().getApplication(), i, 0, 12);
        }
        tickleSettingVM.b.postValue(new C1847520y4J(true, str2, str3));
        IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSetting success, key: ");
        sb.append(str2);
        sb.append(", value: ");
        sb.append(str3);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        ((TickleSettingVM) aLambdaS50S2100000_36.l2).i = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS50S2100000_36 aLambdaS50S2100000_36, Object obj) {
        Throwable th = (Throwable) obj;
        TickleSettingVM tickleSettingVM = (TickleSettingVM) aLambdaS50S2100000_36.l2;
        String str = aLambdaS50S2100000_36.s0;
        String str2 = aLambdaS50S2100000_36.s1;
        Intrinsics.checkNotNull(th);
        tickleSettingVM.getClass();
        String errorMsg = ObjectExtKt.getErrorMsg(C817760Vvn.LJFF(R.string.__res_0x7f1145f0), th);
        int statusCode = ObjectExtKt.getStatusCode(-1, th);
        C1745020vOz.LJIIIIZZ(PlatformAbility.LIZIZ.getApplication().getApplication(), errorMsg, 0, 12);
        tickleSettingVM.b.postValue(new C1847520y4J(false, str, str2));
        IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSetting error, key: ");
        sb.append(str);
        sb.append(", value: ");
        sb.append(str2);
        sb.append(" error_code: ");
        sb.append(ObjectExtKt.getStatusCode(-1, th));
        IMLog2.LIZLLL(iMModuleTag, StringBuilderCache.release(sb), th);
        if (Intrinsics.areEqual(str, "im_tickle_content")) {
            C1725450utQ.LIZJ(str2, tickleSettingVM.g, tickleSettingVM.h, false);
        }
        C1725460utR.LJ(str, str2, false, Integer.valueOf(statusCode), tickleSettingVM.h);
        ((TickleSettingVM) aLambdaS50S2100000_36.l2).i = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [T, java.lang.Object, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS50S2100000_36 aLambdaS50S2100000_36, Object obj) {
        List<String> urlList;
        long jLongValue;
        final IMUser iMUser = (IMUser) obj;
        if (iMUser == null) {
            IMLog.LIZJ("user null");
            ((SingleHistoryViewHolder) aLambdaS50S2100000_36.l2).hide();
        } else if (C1754270vdu.LJ().isBlockSingleFormatChat() && IMUserExtKt.LJFF(iMUser, false)) {
            IMLog.LIZJ("format user is blocked");
            ((SingleHistoryViewHolder) aLambdaS50S2100000_36.l2).hide();
        } else {
            UrlModel avatarThumb = iMUser.getAvatarThumb();
            if (avatarThumb != null && (urlList = avatarThumb.getUrlList()) != null && !urlList.isEmpty()) {
                ((SingleHistoryViewHolder) aLambdaS50S2100000_36.l2).show();
                SingleHistoryViewHolder singleHistoryViewHolder = (SingleHistoryViewHolder) aLambdaS50S2100000_36.l2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(singleHistoryViewHolder.itemView, R.id.bea);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                if (IMUserExtKt.LJFF(iMUser, true)) {
                    C1707880uR5.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    C562980Lvp.LIZ(singleHistoryViewHolder.itemView.getContext(), (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.beb));
                } else {
                    C1707880uR5.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                }
                ImFrescoHelper.LIZ(singleHistoryViewHolder.j2(), avatarThumb, "ImFrescoHelper.bindAvatar1");
                SingleHistoryViewHolder singleHistoryViewHolder2 = (SingleHistoryViewHolder) aLambdaS50S2100000_36.l2;
                String secUid = aLambdaS50S2100000_36.s0;
                singleHistoryViewHolder2.getClass();
                UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
                if (secUid == null && (secUid = iMUser.getSecUid()) == null) {
                    secUid = "";
                }
                Long lLJIIJ = UserActiveStatusManager.LJIIJ(secUid);
                if (lLJIIJ != null) {
                    jLongValue = lLJIIJ.longValue();
                } else {
                    jLongValue = 0;
                }
                final boolean zBooleanValue = ((Boolean) UserActiveStatusManager.LJJII(jLongValue).getFirst()).booleanValue();
                ((SingleHistoryViewHolder) aLambdaS50S2100000_36.l2).h2(zBooleanValue);
                ((SingleHistoryViewHolder) aLambdaS50S2100000_36.l2).i2(C1729700v0H.LJIILL(iMUser, true, "contact.name", null));
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = "";
                if (IMUserExtKt.LJFF(iMUser, true)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("format_enter_from", "message");
                        jSONObject.put("format_enter_method", "chat_cell");
                        ?? Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkNotNullExpressionValue(Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        objectRef.element = Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sea.hi.ui.SingleHistoryViewHolder$bind$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                View itemView = ((SingleHistoryViewHolder) aLambdaS50S2100000_36.l2).itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                final SingleHistoryViewHolder singleHistoryViewHolder3 = (SingleHistoryViewHolder) aLambdaS50S2100000_36.l2;
                final String str = aLambdaS50S2100000_36.s1;
                final String str2 = aLambdaS50S2100000_36.s0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new View.OnClickListener() { // from class: X.0LKO
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C0LKO.class.getName());
                            LIZ(this, view);
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public static void LIZ(C0LKO c0lko, View view) {
                        c0lko.getClass();
                        String simpleName = null;
                        if (!C1373505Ja.LIZIZ(view, 1200)) {
                            Intrinsics.checkNotNull(view);
                            singleHistoryViewHolder3.k2();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("enter_from_search", "click_im_search_recent");
                            IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                            Context context = view.getContext();
                            C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
                            c0lkr.LIZIZ = str;
                            c0lkr.LIZJ = str2;
                            c0lkr.LJI = "message";
                            c0lkr.LJII = "click_im_search_history";
                            EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                            businessExtra.setRelationTag(Integer.valueOf(iMUser.getFollowStatus()));
                            businessExtra.setExtraJson((String) objectRef.element);
                            if (ImSearchEnterChatMob.LIZ()) {
                                businessExtra.setExtStatus(Integer.valueOf(zBooleanValue ? 1 : 0));
                                linkedHashMap.put("online_dot", String.valueOf(zBooleanValue ? 1 : 0));
                            }
                            c0lkr.LJIIIIZZ = businessExtra;
                            c0lkr.LIZIZ(linkedHashMap);
                            iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c0lko.toString());
                                sb.append(',');
                                if (view != null) {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sea.hi.ui.SingleHistoryViewHolder$bind$1$invoke$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_search_history_ui_SingleHistoryViewHolder$bind$1$invoke$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                String str3 = aLambdaS50S2100000_36.s1;
                if (str3 != null) {
                    SingleHistoryViewHolder singleHistoryViewHolder4 = (SingleHistoryViewHolder) aLambdaS50S2100000_36.l2;
                    singleHistoryViewHolder4.getClass();
                    if (ImSearchColorRing.LIZLLL) {
                        View itemView2 = singleHistoryViewHolder4.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        if (singleHistoryViewHolder4.g == null) {
                            singleHistoryViewHolder4.g = PlatformAbility.LIZIZ.getMoment().LIZIZ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id._44u_res_0x7f0ac985), true, (int) C901003Xh.LIZ(56.0f), true);
                        }
                        InterfaceC1721510un4 interfaceC1721510un4 = singleHistoryViewHolder4.g;
                        if (interfaceC1721510un4 != null) {
                            interfaceC1721510un4.LIZ(str3, false, 0.0f, 360.0f, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", "message_recent_search")));
                        }
                    }
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("avatarThumb ");
                sb.append(avatarThumb);
                IMLog.LIZJ(StringBuilderCache.release(sb));
                ((SingleHistoryViewHolder) aLambdaS50S2100000_36.l2).hide();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S2100000_36(SingleHistoryViewHolder singleHistoryViewHolder, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = singleHistoryViewHolder;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S2100000_36(TickleSettingVM tickleSettingVM, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = tickleSettingVM;
        this.s0 = str;
        this.s1 = str2;
    }
}
