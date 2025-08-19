package kotlin.jvm.internal;

import X.C0FQJ;
import X.C0IUU;
import X.C12MO;
import X.C1707820uQz;
import X.C1707830uR0;
import X.C1707950uRC;
import X.C1707980uRF;
import X.C1708040uRL;
import X.C1708130uRU;
import X.C1709400uTX;
import X.C1710510uVK;
import X.C1711350uWg;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C20437814rN;
import X.C559630LqQ;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1707960uRD;
import android.content.Context;
import android.util.LruCache;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.shop.ResourceInfo;
import com.ss.android.ugc.aweme.emoji.store.detail.EmojiResourcesDetailActivity;
import com.ss.android.ugc.aweme.emoji.store.detail.ResourceDetailPreloadHelper;
import com.ss.android.ugc.aweme.im.abtest.SettingNewMemberReportCopyWritting;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.GroupInputUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.MultiTypeInputPanelWith2Row;
import com.ss.android.ugc.aweme.im.business.chat.platform.pluspanel.PlatformPlusPanelChannel;
import com.ss.android.ugc.aweme.im.business.chat.root.strategy.IMStrategyRetryEnable;
import com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager;
import com.ss.android.ugc.aweme.im.format.base.network.CustomApiServerException;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatStreamOpenChatLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.formatengine.task.EnterFormatTask;
import com.ss.android.ugc.aweme.im.format.chatroom.formatengine.task.RoomState;
import com.ss.android.ugc.aweme.im.format.log.FormatMonitorData;
import com.ss.android.ugc.aweme.im.format.log.FormatTechLoggerServiceLogic;
import com.ss.android.ugc.aweme.im.format.model.FormatChatMode;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.im.format.utils.ConstValue$LeaveReason;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.pluspanel.PlusPanelEntranceEnum;
import com.ss.android.ugc.aweme.im.sdk.chat.view.RichEditText;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.NetworkDependImpl;
import com.ss.android.ugc.aweme.im.sdk.resource.IMResourceManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.widget.SearchableEditText;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public class ALambdaS59S0100100_34 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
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
            case 8:
                return invoke$8(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS59S0100100_34 aLambdaS59S0100100_34, Object obj) {
        final List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IMModuleTag iMModuleTag = IMModuleTag.STRATEGY;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshData getPanelConfigData ");
        sb.append(it.size());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        final MultiTypeInputPanelWith2Row multiTypeInputPanelWith2Row = (MultiTypeInputPanelWith2Row) aLambdaS59S0100100_34.l0;
        ViewGroup viewGroup = multiTypeInputPanelWith2Row.c;
        if (viewGroup != null) {
            final long j = aLambdaS59S0100100_34.j1;
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0uo1
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r6v0, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r6v1, types: [java.util.Collection, java.util.List] */
                /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList] */
                @Override // java.lang.Runnable
                public final void run() {
                    ?? FilterNotNull;
                    String str;
                    String str2;
                    List<Long> roleIds;
                    int iLIZLLL;
                    PlatformPlusPanelChannel platformPlusPanelChannel;
                    AbstractC1722200uoB abstractC1722200uoB;
                    MultiTypeInputPanelWith2Row.ViewPagerAdapter viewPagerAdapter = multiTypeInputPanelWith2Row.i;
                    if (viewPagerAdapter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        viewPagerAdapter = null;
                    }
                    List<AbstractC1722200uoB> list = it;
                    viewPagerAdapter.getClass();
                    Intrinsics.checkNotNullParameter(list, "list");
                    PlatformAbility.LIZIZ.getHostEnv().LJIIZILJ().getClass();
                    if (!C1858640yMF.LJIIJ) {
                        List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list);
                        FilterNotNull = new ArrayList();
                        for (Object obj2 : listFilterNotNull) {
                            AbstractC1722200uoB abstractC1722200uoB2 = (AbstractC1722200uoB) obj2;
                            if ((abstractC1722200uoB2 instanceof PlatformPlusPanelChannel) && (platformPlusPanelChannel = (PlatformPlusPanelChannel) abstractC1722200uoB2) != null && (abstractC1722200uoB = platformPlusPanelChannel.LIZLLL) != null) {
                                iLIZLLL = abstractC1722200uoB.LIZLLL();
                            } else {
                                iLIZLLL = abstractC1722200uoB2.LIZLLL();
                            }
                            if (iLIZLLL == 2) {
                                FilterNotNull.add(obj2);
                            }
                        }
                    } else {
                        FilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list);
                    }
                    viewPagerAdapter.LJJ().clear();
                    viewPagerAdapter.LJJ().addAll(FilterNotNull);
                    ((LinkedHashMap) viewPagerAdapter.g).clear();
                    viewPagerAdapter.notifyDataSetChanged();
                    int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(viewPagerAdapter.a * viewPagerAdapter.b, FilterNotNull.size()) - 1;
                    if (iCoerceAtMost >= 0) {
                        int i = 0;
                        while (true) {
                            AbstractC1722200uoB abstractC1722200uoB3 = (AbstractC1722200uoB) FilterNotNull.get(i);
                            if (abstractC1722200uoB3 instanceof PlatformPlusPanelChannel) {
                                Integer plusPanelType = ((PlatformPlusPanelChannel) abstractC1722200uoB3).LIZIZ.getPlusPanelType();
                                int type = PlusPanelEntranceEnum.GrouponC2B.getType();
                                if (plusPanelType != null && plusPanelType.intValue() == type) {
                                    InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                                    Map<String, String> logExtras = viewPagerAdapter.c.LIZ.getLogExtras();
                                    if (logExtras != null) {
                                        str = logExtras.get(MiPushMessage.KEY_EXTRA);
                                    } else {
                                        str = null;
                                    }
                                    C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                                    c1849320y7D.LJJIFFI("extra_data", str);
                                    IMUser singleChatFromUser = viewPagerAdapter.c.LIZ.getSingleChatFromUser();
                                    if (singleChatFromUser != null && (roleIds = singleChatFromUser.getRoleIds()) != null && roleIds.contains(5L)) {
                                        str2 = ProfileManager.VERSION;
                                    } else {
                                        str2 = "0";
                                    }
                                    c1849320y7D.LJJIFFI("is_life_account_chat", str2);
                                    c1849320y7D.LJJIFFI("chat_enter_page", viewPagerAdapter.c.LIZ.getEnterFromForMob());
                                    c1849320y7D.LJJIFFI("chat_enter_method", viewPagerAdapter.c.LIZ.getEnterMethodForMob());
                                    c1849320y7D.LJJIFFI("to_user_id", viewPagerAdapter.c.LIZ.getSingleChatFromUserId());
                                    c1849320y7D.LJI(viewPagerAdapter.c.LIZ.getSingleChatFromRoleIds(), "peer_role_ids");
                                    C1866710yZG.LJFF("chat_menu_groupbuy_show", c1849320y7D.builder());
                                }
                            }
                            if (i == iCoerceAtMost) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                    MultiTypeInputPanelWith2Row multiTypeInputPanelWith2Row2 = multiTypeInputPanelWith2Row;
                    long j2 = j;
                    if (multiTypeInputPanelWith2Row2.r) {
                        multiTypeInputPanelWith2Row2.r = false;
                        C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
                        c1849320y7D2.LJIJJLI(System.currentTimeMillis() - j2, "duration");
                        c1849320y7D2.LJJIFFI("chat_enter_page", multiTypeInputPanelWith2Row2.d.LIZ.getEnterFromForMob());
                        c1849320y7D2.LJJIFFI("chat_enter_method", multiTypeInputPanelWith2Row2.d.LIZ.getEnterMethodForMob());
                        c1849320y7D2.LJIL(multiTypeInputPanelWith2Row2.d.LIZ.getChatType(), "chat_type");
                        C1866710yZG.LJFF("chat_menu_first_frame", c1849320y7D2.builder());
                    }
                    MultiTypeInputPanelWith2Row multiTypeInputPanelWith2Row3 = multiTypeInputPanelWith2Row;
                    List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) it);
                    multiTypeInputPanelWith2Row3.getClass();
                    if (mutableList != null && !mutableList.isEmpty()) {
                        Iterator it2 = mutableList.iterator();
                        while (it2.hasNext()) {
                            if (PlatformAbility.LIZIZ.getEnterprise().LJJIIJ((AbstractC1722200uoB) it2.next())) {
                                multiTypeInputPanelWith2Row3.o = true;
                            }
                        }
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS59S0100100_34 aLambdaS59S0100100_34, Object obj) {
        Throwable th = (Throwable) obj;
        C0FQJ.LIZIZ(System.currentTimeMillis() - aLambdaS59S0100100_34.j1, th, false);
        IMResourceManager.LIZJ = true;
        Function0 function0 = (Function0) aLambdaS59S0100100_34.l0;
        if (function0 != null) {
            function0.invoke();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchResourceInfo error = ");
        sb.append(th.getMessage());
        IMLog.e("IMResourceManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS59S0100100_34 aLambdaS59S0100100_34, Object obj) {
        Throwable th = (Throwable) obj;
        C0FQJ.LIZJ(System.currentTimeMillis() - aLambdaS59S0100100_34.j1, false);
        StrategyConfigManager strategyConfigManager = StrategyConfigManager.a;
        StrategyConfigManager.c = true;
        IMModuleTag iMModuleTag = IMModuleTag.STRATEGY;
        Intrinsics.checkNotNull(th);
        IMLog2.LIZLLL(iMModuleTag, "request scene fail", th);
        Function0 function0 = (Function0) aLambdaS59S0100100_34.l0;
        if (function0 != null) {
            function0.invoke();
        }
        if ((((Number) IMStrategyRetryEnable.LIZ.getValue()).intValue() & 1) > 0) {
            StrategyConfigManager strategyConfigManager2 = StrategyConfigManager.a;
            if (StrategyConfigManager.LJIILIIL() == null) {
                IMLog2.LIZJ(iMModuleTag, "addNetworkCallback");
                C20437814rN.LJ();
                NetworkDependImpl.LIZ.LIZ(strategyConfigManager2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS59S0100100_34 aLambdaS59S0100100_34, Object obj) {
        Long longOrNull;
        C1710510uVK it = (C1710510uVK) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Conversation conversation = it.LIZ;
        if (conversation != null) {
            FormatPlayServiceLogic formatPlayServiceLogic = (FormatPlayServiceLogic) aLambdaS59S0100100_34.l0;
            long j = aLambdaS59S0100100_34.j1;
            if (!formatPlayServiceLogic.i && conversation.getConversationShortId() > 0) {
                formatPlayServiceLogic.i = true;
                C1708130uRU c1708130uRU = new C1708130uRU();
                Context context = C1740710vI2.LIZJ();
                Intrinsics.checkNotNullParameter(context, "context");
                c1708130uRU.LIZIZ = context;
                c1708130uRU.LIZ = j;
                String uid = formatPlayServiceLogic.d.getUid();
                if (uid != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid)) != null) {
                    longOrNull.longValue();
                }
                c1708130uRU.LIZJ = conversation.getConversationShortId();
                String conversationId = conversation.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                formatPlayServiceLogic.LJIJ().LJIIZILJ(new C1708040uRL(c1708130uRU.LIZIZ, c1708130uRU.LIZ, c1708130uRU.LIZJ, conversationId), formatPlayServiceLogic.e);
                formatPlayServiceLogic.LJIJ().LJIILLIIL(formatPlayServiceLogic);
                formatPlayServiceLogic.LJIJ().e.LIZ(EnterFormatTask.class, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS59S0100100_34 aLambdaS59S0100100_34, Object obj) {
        List list = (List) obj;
        if (list != null && !list.isEmpty()) {
            ((EmojiResourcesDetailActivity) aLambdaS59S0100100_34.l0).a4((ResourceInfo) list.get(0));
            Lazy lazy = ResourceDetailPreloadHelper.LIZ;
            Long lValueOf = Long.valueOf(aLambdaS59S0100100_34.j1);
            Object obj2 = list.get(0);
            if (lValueOf != null) {
                lValueOf.longValue();
                if (obj2 != null) {
                    Lazy lazy2 = ResourceDetailPreloadHelper.LIZ;
                    if (((LruCache) lazy2.getValue()).get(lValueOf) == null) {
                        ((LruCache) lazy2.getValue()).put(lValueOf, obj2);
                    }
                }
            }
        } else {
            EmojiResourcesDetailActivity emojiResourcesDetailActivity = (EmojiResourcesDetailActivity) aLambdaS59S0100100_34.l0;
            emojiResourcesDetailActivity.getClass();
            DmtDefaultView dmtDefaultView = new DmtDefaultView(emojiResourcesDetailActivity, null);
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(emojiResourcesDetailActivity);
            builder.LJFF(emojiResourcesDetailActivity.getString(R.string.__res_0x7f112adb));
            builder.LIZJ(emojiResourcesDetailActivity.getString(R.string.__res_0x7f112abb));
            dmtDefaultView.setStatus(builder.build());
            DmtStatusView dmtStatusView = (DmtStatusView) emojiResourcesDetailActivity.A.getValue();
            DmtStatusView.Builder builder2 = new DmtStatusView.Builder(emojiResourcesDetailActivity);
            builder2.setEmptyView(dmtDefaultView);
            dmtStatusView.setBuilder(builder2);
            ((DmtStatusView) emojiResourcesDetailActivity.A.getValue()).showEmpty();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS59S0100100_34 aLambdaS59S0100100_34, Object obj) {
        String str;
        IMMember iMMember = (IMMember) obj;
        if (iMMember != null) {
            GroupInputUI groupInputUI = (GroupInputUI) aLambdaS59S0100100_34.l0;
            long j = aLambdaS59S0100100_34.j1;
            SearchableEditText searchableEditTextM869getEditText = groupInputUI.m869getEditText();
            if (searchableEditTextM869getEditText != null) {
                List<String> welcomeList = SettingNewMemberReportCopyWritting.LIZ().getWelcomeList();
                if (welcomeList != null && !welcomeList.isEmpty()) {
                    List<String> welcomeList2 = SettingNewMemberReportCopyWritting.LIZ().getWelcomeList();
                    Intrinsics.checkNotNull(welcomeList2);
                    List<String> welcomeList3 = SettingNewMemberReportCopyWritting.LIZ().getWelcomeList();
                    Intrinsics.checkNotNull(welcomeList3);
                    str = welcomeList2.get(RangesKt___RangesKt.random(CollectionsKt__CollectionsKt.getIndices(welcomeList3), Random.Default));
                } else {
                    str = "欢迎欢迎～";
                }
                searchableEditTextM869getEditText.setText(str);
                searchableEditTextM869getEditText.setSelection(0);
                RichEditText.LJFF(searchableEditTextM869getEditText, iMMember.getGroupAliasOrNickName(), String.valueOf(j));
                searchableEditTextM869getEditText.setSelection(searchableEditTextM869getEditText.length());
                groupInputUI.switchInput(4, true, false);
            }
        } else {
            C1745020vOz.LJIIIIZZ((Context) ((GroupInputUI) aLambdaS59S0100100_34.l0).getInjectionAware().get(Context.class, null), "群成员不存在", 0, 12);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS59S0100100_34 aLambdaS59S0100100_34, Object obj) {
        String message;
        int errorCode;
        String str;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("请求接口失败, ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        IMLog.e("StreamOpenChatServiceLogic", StringBuilderCache.release(sb));
        if (th != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS59S0100100_34.j1;
        ILiveOuterService iLiveOuterService = C1707820uQz.LIZ;
        FormatMonitorData formatMonitorData = FormatMonitorData.OpeningChat;
        C1707820uQz.LJ(formatMonitorData, th);
        FormatStreamOpenChatLogic formatStreamOpenChatLogic = (FormatStreamOpenChatLogic) aLambdaS59S0100100_34.l0;
        FormatTechLoggerServiceLogic formatTechLoggerServiceLogic = (FormatTechLoggerServiceLogic) formatStreamOpenChatLogic.d.getValue(formatStreamOpenChatLogic, FormatStreamOpenChatLogic.f10591m[1]);
        String eventName = formatMonitorData.getEventName();
        KProperty<Object>[] kPropertyArr = FormatTechLoggerServiceLogic.i;
        formatTechLoggerServiceLogic.getClass();
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str2 = "";
        if (th instanceof CustomApiServerException) {
            CustomApiServerException customApiServerException = (CustomApiServerException) th;
            String logId = customApiServerException.getLogId();
            if (logId != null) {
                str2 = logId;
            }
            errorCode = customApiServerException.getErrorCode();
            String errorMsg = customApiServerException.getErrorMsg();
            if (errorMsg == null) {
                errorMsg = "未知错误";
            }
            str = str2;
            str2 = errorMsg;
        } else {
            errorCode = -1;
            str = "";
        }
        linkedHashMap.put("status", "0");
        linkedHashMap.put("duration", String.valueOf(jCurrentTimeMillis));
        linkedHashMap.put("error_code", String.valueOf(errorCode));
        linkedHashMap.put("error_msg", str2);
        linkedHashMap.put("logid", str);
        formatTechLoggerServiceLogic.LJIILLIIL().LJIJ(eventName, linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS59S0100100_34 aLambdaS59S0100100_34, Object obj) {
        String prompt;
        int errorCode;
        String str;
        Throwable th = (Throwable) obj;
        boolean z = th instanceof CustomApiServerException;
        String str2 = "";
        if (!z || (prompt = ((CustomApiServerException) th).getPrompt()) == null) {
            prompt = "";
        }
        if (prompt.length() != 0) {
            UIUtils.displayToast(((EnterFormatTask) aLambdaS59S0100100_34.l0).LIZJ.LIZ, prompt);
        }
        if (prompt.length() == 0) {
            UIUtils.displayToast(((EnterFormatTask) aLambdaS59S0100100_34.l0).LIZJ.LIZ, R.string.__res_0x7f11975a);
        }
        InterfaceC1707960uRD interfaceC1707960uRD = ((EnterFormatTask) aLambdaS59S0100100_34.l0).LIZ;
        if (interfaceC1707960uRD != null) {
            interfaceC1707960uRD.LIZ(C1707980uRF.class, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("leave_reason", ConstValue$LeaveReason.ENTER_ERROR)));
        }
        EnterFormatTask enterFormatTask = (EnterFormatTask) aLambdaS59S0100100_34.l0;
        long j = aLambdaS59S0100100_34.j1;
        enterFormatTask.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        ILiveOuterService iLiveOuterService = C1707820uQz.LIZ;
        FormatMonitorData formatMonitorData = FormatMonitorData.EnterRoom;
        C1707820uQz.LJ(formatMonitorData, th);
        if (z) {
            CustomApiServerException customApiServerException = (CustomApiServerException) th;
            String logId = customApiServerException.getLogId();
            if (logId != null) {
                str2 = logId;
            }
            errorCode = customApiServerException.getErrorCode();
            String errorMsg = customApiServerException.getErrorMsg();
            if (errorMsg == null) {
                errorMsg = "未知错误";
            }
            str = str2;
            str2 = errorMsg;
        } else {
            errorCode = -1;
            str = "";
        }
        String eventName = formatMonitorData.getEventName();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("status", "0");
        linkedHashMap.put("error_code", String.valueOf(errorCode));
        linkedHashMap.put("error_msg", str2);
        linkedHashMap.put("logid", str);
        linkedHashMap.put("duration", String.valueOf(jCurrentTimeMillis));
        EventBusWrapper.post(new C0IUU(eventName, linkedHashMap));
        Intrinsics.checkNotNull(th);
        C559630LqQ.LJI(th, false, true, 4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS59S0100100_34 aLambdaS59S0100100_34, Object obj) {
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl1;
        FormatRoom value;
        String requestTopicCard;
        InterfaceC1162204Zt<FormatChatMode> interfaceC1162204ZtEl1;
        FormatChatMode formatChatMode;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl12;
        C12MO c12mo = (C12MO) obj;
        DATA data = c12mo.LIZ;
        EnterFormatTask enterFormatTask = (EnterFormatTask) aLambdaS59S0100100_34.l0;
        FormatRoom formatRoom = (FormatRoom) data;
        C1708040uRL c1708040uRL = enterFormatTask.LIZJ;
        if (c1708040uRL != null) {
            RoomState roomState = RoomState.PREPARED;
            Intrinsics.checkNotNullParameter(roomState, "<set-?>");
            c1708040uRL.LJI = roomState;
        }
        C1711350uWg c1711350uWg = enterFormatTask.LIZLLL;
        if (c1711350uWg != null && (interfaceC1162704ZyKl12 = c1711350uWg.kl1()) != null) {
            interfaceC1162704ZyKl12.setValue(formatRoom);
        }
        C1711350uWg c1711350uWg2 = enterFormatTask.LIZLLL;
        if (c1711350uWg2 != null && (interfaceC1162204ZtEl1 = c1711350uWg2.el1()) != null) {
            C1707950uRC c1707950uRC = FormatChatMode.Companion;
            int digitalManMode = formatRoom.getDigitalManMode();
            c1707950uRC.getClass();
            if (digitalManMode != 1) {
                if (digitalManMode != 2) {
                    formatChatMode = FormatChatMode.INVALID;
                } else {
                    formatChatMode = FormatChatMode.VOICE;
                }
            } else {
                formatChatMode = FormatChatMode.TEXT;
            }
            interfaceC1162204ZtEl1.setValue(formatChatMode);
        }
        enterFormatTask.LIZIZ.LJII(formatRoom);
        EnterFormatTask enterFormatTask2 = (EnterFormatTask) aLambdaS59S0100100_34.l0;
        String str = c12mo.logId;
        long j = aLambdaS59S0100100_34.j1;
        enterFormatTask2.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("logid", str);
            C1711350uWg c1711350uWg3 = enterFormatTask2.LIZLLL;
            if (c1711350uWg3 != null && (interfaceC1162704ZyKl1 = c1711350uWg3.kl1()) != null && (value = interfaceC1162704ZyKl1.getValue()) != null) {
                jSONObject.put("is_send_welcome", value.isSendWelcome() ? 1 : 0);
                jSONObject.put("can_change_mode", !value.getDisableSwitchAvatarMode() ? 1 : 0);
                FormatRoom.Extra extra = value.getExtra();
                if (extra == null || (requestTopicCard = extra.getRequestTopicCard()) == null) {
                    requestTopicCard = "";
                }
                jSONObject.put("request_topic_card", requestTopicCard);
                if (StringExtKt.isNotNullOrEmpty(value.getDisableSwitchAvatarModeReason())) {
                    jSONObject.put("cant_change_mode_reason", String.valueOf(value.getDisableSwitchAvatarModeReason()));
                }
            }
            HashMap<String, String> mapLJIILIIL = C1709400uTX.LJIILIIL(jSONObject);
            ILiveOuterService iLiveOuterService = C1707820uQz.LIZ;
            FormatMonitorData formatMonitorData = FormatMonitorData.EnterRoom;
            C1707820uQz.LJII(formatMonitorData, new C1707830uR0((String) null, jSONObject, 6));
            String eventName = formatMonitorData.getEventName();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("status", ProfileManager.VERSION);
            linkedHashMap.put("duration", String.valueOf(jCurrentTimeMillis));
            linkedHashMap.putAll(mapLJIILIIL);
            EventBusWrapper.post(new C0IUU(eventName, linkedHashMap));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.for.ch.for4.ta.ent42", "moapisu", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS59S0100100_34(long j, FormatStreamOpenChatLogic formatStreamOpenChatLogic, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = formatStreamOpenChatLogic;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS59S0100100_34) (LINE:50528259) kotlin.jvm.internal.ALambdaS59S0100100_34.j1 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS59S0100100_34) (LINE:50528261) kotlin.jvm.internal.ALambdaS59S0100100_34.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS59S0100100_34, kotlin.jvm.internal.Lambda] */
    public ALambdaS59S0100100_34(long j, long j2, Function0<Unit> function0) {
        long j3;
        Object obj;
        lambda.$t = function0;
        lambda.j1 = j3;
        lambda.l0 = obj;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS59S0100100_34(GroupInputUI groupInputUI, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = groupInputUI;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS59S0100100_34(EmojiResourcesDetailActivity emojiResourcesDetailActivity, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = emojiResourcesDetailActivity;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS59S0100100_34(FormatPlayServiceLogic formatPlayServiceLogic, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = formatPlayServiceLogic;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS59S0100100_34(MultiTypeInputPanelWith2Row multiTypeInputPanelWith2Row, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = multiTypeInputPanelWith2Row;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS59S0100100_34(EnterFormatTask enterFormatTask, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = enterFormatTask;
        this.j1 = j;
    }
}
