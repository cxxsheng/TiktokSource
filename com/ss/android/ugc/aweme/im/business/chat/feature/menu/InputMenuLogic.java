package com.ss.android.ugc.aweme.im.business.chat.feature.menu;

import X.C1718730uia;
import X.C1723450uqC;
import X.C1723600uqR;
import X.C1723660uqX;
import X.C1726060uuP;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20433414qf;
import X.InterfaceC559030LpS;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.im.core.model.Conversation;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.menu.api.DynamicApi;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.MenuAction;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.MenuItemOtherStruct;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ServiceComponentSingleConf;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.NestedRipsLogic;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes29.dex */
public final class InputMenuLogic extends NestedRipsLogic<C1718730uia> {
    public boolean hasShowReport;
    public final InputPanelParams mInputPanelParams;
    public final SessionInfo sessionInfo;

    public final InputPanelParams getMInputPanelParams() {
        return this.mInputPanelParams;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        IMLog.e("InputMenu", "logic onCreate");
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        IMLog.e("InputMenu", "logic onResume");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputMenuLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.mInputPanelParams = (InputPanelParams) getInjectionAware().get(InputPanelParams.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }

    private final void logMenuShow(List<ServiceComponentSingleConf> list, int i) {
        Integer numValueOf;
        String singleChatFromUserId;
        String strLIZJ;
        String conversationId;
        String singleChatFromUserId2;
        String mobMenuType;
        String title;
        IMUser singleChatFromUser;
        ServiceComponentSingleConf serviceComponentSingleConf;
        if (!this.hasShowReport) {
            this.hasShowReport = true;
            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
            if (list != null) {
                numValueOf = Integer.valueOf(list.size());
            } else {
                numValueOf = null;
            }
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJI(numValueOf, "first_menu_cnt");
            c1849320y7D.LJIL(i, "second_menu_cnt");
            SessionInfo sessionInfo = this.sessionInfo;
            if (sessionInfo != null) {
                singleChatFromUserId = sessionInfo.getSingleChatFromUserId();
            } else {
                singleChatFromUserId = null;
            }
            c1849320y7D.LJJIFFI("author_id", singleChatFromUserId);
            if (list != null && (serviceComponentSingleConf = list.get(0)) != null) {
                strLIZJ = serviceComponentSingleConf.LIZJ();
            } else {
                strLIZJ = null;
            }
            c1849320y7D.LJJIFFI("menu_source", strLIZJ);
            C1866710yZG.LJFF("show_private_chat_menu", c1849320y7D.builder());
            if (list != null) {
                for (ServiceComponentSingleConf serviceComponentSingleConf2 : list) {
                    InterfaceC559030LpS interfaceC559030LpSLIZLLL2 = C1866710yZG.LIZLLL();
                    SessionInfo sessionInfo2 = this.sessionInfo;
                    Object objValueOf = "";
                    if (sessionInfo2 == null || (conversationId = sessionInfo2.getConversationId()) == null) {
                        conversationId = "";
                    }
                    C1849320y7D c1849320y7D2 = (C1849320y7D) interfaceC559030LpSLIZLLL2;
                    c1849320y7D2.LJJIFFI("conversation_id", conversationId);
                    c1849320y7D2.LJJIFFI("enter_from", "chat");
                    SessionInfo sessionInfo3 = this.sessionInfo;
                    if (sessionInfo3 != null && (singleChatFromUser = sessionInfo3.getSingleChatFromUser()) != null) {
                        objValueOf = Integer.valueOf(singleChatFromUser.getFollowStatus());
                    }
                    c1849320y7D2.LJI(objValueOf, "follow_status");
                    SessionInfo sessionInfo4 = this.sessionInfo;
                    if (sessionInfo4 != null) {
                        singleChatFromUserId2 = sessionInfo4.getSingleChatFromUserId();
                    } else {
                        singleChatFromUserId2 = null;
                    }
                    c1849320y7D2.LJJIFFI("author_id", singleChatFromUserId2);
                    c1849320y7D2.LJJIFFI("menu_source", serviceComponentSingleConf2.LIZJ());
                    MenuItemOtherStruct menuItemOtherStructLJFF = serviceComponentSingleConf2.LJFF();
                    if (menuItemOtherStructLJFF != null) {
                        mobMenuType = menuItemOtherStructLJFF.getMobMenuType();
                    } else {
                        mobMenuType = null;
                    }
                    c1849320y7D2.LJJIFFI("menu_type", mobMenuType);
                    MenuItemOtherStruct menuItemOtherStructLJFF2 = serviceComponentSingleConf2.LJFF();
                    if (menuItemOtherStructLJFF2 != null) {
                        title = menuItemOtherStructLJFF2.getTitle();
                    } else {
                        title = null;
                    }
                    c1849320y7D2.LJJIFFI("menu_name", title);
                    C1866710yZG.LJFF("show_menu", c1849320y7D2.builder());
                }
            }
        }
    }

    public final void doAction(ServiceComponentSingleConf conf, MenuItemOtherStruct menuItemOtherStruct) {
        String content;
        Integer actionType;
        String conversationId;
        long conversationShortId;
        String singleChatFromSecUserId;
        String singleChatFromUserId;
        Intrinsics.checkNotNullParameter(conf, "conf");
        if (menuItemOtherStruct == null) {
            return;
        }
        MenuAction action = menuItemOtherStruct.getAction();
        String conversationId2 = null;
        if (action != null) {
            content = action.getContent();
        } else {
            content = null;
        }
        MenuAction action2 = menuItemOtherStruct.getAction();
        if (action2 != null) {
            actionType = action2.getActionType();
        } else {
            actionType = null;
        }
        int i = 1;
        if (actionType != null && actionType.intValue() == 1) {
            C1726060uuP.LIZIZ(content, "menu");
            return;
        }
        if (actionType != null) {
            if (actionType.intValue() == 2) {
                if (content != null && (StringsKt__StringsJVMKt.startsWith$default(content, "snssdk1128", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(content, "sslocal", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(content, "aweme", false, 2, null))) {
                    C1726060uuP.LIZIZ(content, "menu");
                    return;
                } else {
                    PlatformAbility.LIZIZ.getEnterprise().startAdsAppActivity((Context) getInjectionAware().get(Context.class, null), content);
                    return;
                }
            }
            if (actionType.intValue() == 3) {
                PlatformAbility.LIZIZ.getMiniApp().LIZLLL((Context) getInjectionAware().get(Context.class, null), content);
                return;
            } else if (actionType.intValue() == 4) {
                PlatformAbility.LIZIZ.getEnterprise().LJI((Context) getInjectionAware().get(Context.class, null), content);
                return;
            }
        }
        String str = "";
        if (actionType == null) {
            return;
        }
        if (actionType.intValue() == 5) {
            HashMap<String, String> map = new HashMap<>();
            SessionInfo sessionInfo = this.sessionInfo;
            if (sessionInfo != null && (singleChatFromUserId = sessionInfo.getSingleChatFromUserId()) != null) {
                str = singleChatFromUserId;
            }
            map.put("to_user_id", str);
            map.put("enter_from_merge", "download_link");
            map.put("refer", "chat_download_link");
            map.put("tag", "chat_download_link_menu");
            SessionInfo sessionInfo2 = this.sessionInfo;
            if (sessionInfo2 == null || sessionInfo2.getSingleChatFromUser() == null) {
                return;
            }
            PlatformAbility.LIZIZ.getEnterprise().LJII((Context) getInjectionAware().get(Context.class, null), this.sessionInfo.getSingleChatFromSecUserId(), content, map);
            return;
        }
        if (actionType.intValue() != 6) {
            return;
        }
        DynamicApi.LIZ.getClass();
        DynamicApi dynamicApiLIZ = DynamicApi.Companion.LIZ();
        String strLIZLLL = conf.LIZLLL();
        String strLIZJ = conf.LIZJ();
        String strLJIIIZ = conf.LJIIIZ();
        SessionInfo sessionInfo3 = this.sessionInfo;
        if (sessionInfo3 == null || !sessionInfo3.isSingleChat()) {
            i = 2;
        }
        Integer numValueOf = Integer.valueOf(i);
        SessionInfo sessionInfo4 = this.sessionInfo;
        if (sessionInfo4 != null) {
            conversationId = sessionInfo4.getConversationId();
        } else {
            conversationId = null;
        }
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        SessionInfo sessionInfo5 = this.sessionInfo;
        if (sessionInfo5 != null) {
            conversationId2 = sessionInfo5.getConversationId();
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId2);
        if (conversationLJII != null) {
            conversationShortId = conversationLJII.getConversationShortId();
        } else {
            conversationShortId = 0;
        }
        Long lValueOf = Long.valueOf(conversationShortId);
        SessionInfo sessionInfo6 = this.sessionInfo;
        if (sessionInfo6 != null && (singleChatFromSecUserId = sessionInfo6.getSingleChatFromSecUserId()) != null) {
            str = singleChatFromSecUserId;
        }
        Map<String, String> ext = menuItemOtherStruct.getExt();
        C1723600uqR c1723600uqR = new C1723600uqR();
        c1723600uqR.LIZ(menuItemOtherStruct.getMenuId());
        Single.fromObservable(dynamicApiLIZ.clickDynamicItem(new C1723660uqX(strLIZLLL, strLIZJ, strLJIIIZ, numValueOf, conversationId, lValueOf, str, ext, c1723600uqR, null))).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.0Luz
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(BaseResponse baseResponse) {
                BaseResponse it = baseResponse;
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.status_code != 0 && !TextUtils.isEmpty(it.status_msg)) {
                    C1745020vOz.LIZJ((Context) this.a.getInjectionAware().get(Context.class, null), it.status_msg, 12);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:9:0x0035  */
            @Override // io.reactivex.SingleObserver
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onError(java.lang.Throwable r7) {
                /*
                    r6 = this;
                    java.lang.String r0 = "e"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    boolean r0 = r7 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
                    r3 = 12
                    r2 = 0
                    r5 = 0
                    if (r0 == 0) goto L35
                    r4 = r7
                    com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r4 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r4
                    java.lang.String r0 = r4.getErrorMsg()
                    boolean r0 = android.text.TextUtils.isEmpty(r0)
                    if (r0 != 0) goto L35
                    com.ss.android.ugc.aweme.im.business.chat.feature.menu.InputMenuLogic r0 = r6.a
                    com.ss.android.ugc.aweme.rips.InjectionAware r1 = r0.getInjectionAware()
                    java.lang.Class<android.content.Context> r0 = android.content.Context.class
                    java.lang.Object r1 = r1.get(r0, r5)
                    android.content.Context r1 = (android.content.Context) r1
                    java.lang.String r0 = r4.getErrorMsg()
                    X.C1745020vOz.LIZJ(r1, r0, r3)
                L2f:
                    r0 = 14
                    X.C559630LqQ.LJI(r7, r2, r2, r0)
                    return
                L35:
                    com.ss.android.ugc.aweme.im.business.chat.feature.menu.InputMenuLogic r0 = r6.a
                    com.ss.android.ugc.aweme.rips.InjectionAware r1 = r0.getInjectionAware()
                    java.lang.Class<android.content.Context> r0 = android.content.Context.class
                    java.lang.Object r1 = r1.get(r0, r5)
                    android.content.Context r1 = (android.content.Context) r1
                    r0 = 2131845460(0x7f116154, float:1.9324342E38)
                    X.C1745020vOz.LIZIZ(r1, r0, r2, r3)
                    goto L2f
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C562460Luz.onError(java.lang.Throwable):void");
            }
        });
    }

    public final void logItemClick(ServiceComponentSingleConf conf, MenuItemOtherStruct menuItemOtherStruct, String menuLevel, int i, int i2) {
        String singleChatFromUserId;
        String conversationId;
        Object objValueOf;
        String singleChatFromUserId2;
        String mobMenuType;
        String title;
        IMUser singleChatFromUser;
        Intrinsics.checkNotNullParameter(conf, "conf");
        Intrinsics.checkNotNullParameter(menuLevel, "menuLevel");
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        SessionInfo sessionInfo = this.sessionInfo;
        String logExtra = null;
        if (sessionInfo != null) {
            singleChatFromUserId = sessionInfo.getSingleChatFromUserId();
        } else {
            singleChatFromUserId = null;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("to_user_id", singleChatFromUserId);
        SessionInfo sessionInfo2 = this.sessionInfo;
        if (sessionInfo2 != null) {
            conversationId = sessionInfo2.getConversationId();
        } else {
            conversationId = null;
        }
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJJIFFI("enter_from", "chat");
        SessionInfo sessionInfo3 = this.sessionInfo;
        String str = "";
        if (sessionInfo3 == null || (singleChatFromUser = sessionInfo3.getSingleChatFromUser()) == null) {
            objValueOf = "";
        } else {
            objValueOf = Integer.valueOf(singleChatFromUser.getFollowStatus());
        }
        c1849320y7D.LJI(objValueOf, "follow_status");
        SessionInfo sessionInfo4 = this.sessionInfo;
        if (sessionInfo4 == null || (singleChatFromUserId2 = sessionInfo4.getSingleChatFromUserId()) == null) {
            singleChatFromUserId2 = "";
        }
        c1849320y7D.LJJIFFI("author_id", singleChatFromUserId2);
        if (menuItemOtherStruct != null) {
            mobMenuType = menuItemOtherStruct.getMobMenuType();
        } else {
            mobMenuType = null;
        }
        c1849320y7D.LJJIFFI("menu_type", mobMenuType);
        if (menuItemOtherStruct != null) {
            title = menuItemOtherStruct.getTitle();
        } else {
            title = null;
        }
        c1849320y7D.LJJIFFI("menu_name", title);
        c1849320y7D.LJIL(i + 1, "first_menu_order");
        c1849320y7D.LJIL(i2 + 1, "second_menu_order");
        c1849320y7D.LJJIFFI("menu_level", menuLevel);
        String strLIZJ = conf.LIZJ();
        if (strLIZJ != null) {
            str = strLIZJ;
        }
        c1849320y7D.LJJIFFI("menu_source", str);
        if (menuItemOtherStruct != null) {
            logExtra = menuItemOtherStruct.getLogExtra();
        }
        c1849320y7D.LJJIFFI("logExtra", logExtra);
        C1866710yZG.LJFF("click_menu", c1849320y7D.builder());
    }
}
