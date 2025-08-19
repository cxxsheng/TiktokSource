package com.ss.android.ugc.aweme.im.sdk.chat.menu;

import X.C1362860lSb;
import X.C1718740uib;
import X.C1723450uqC;
import X.C1723600uqR;
import X.C1723660uqX;
import X.C1726060uuP;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20433414qf;
import X.InterfaceC1718760uid;
import X.InterfaceC1721890ung;
import X.InterfaceC559030LpS;
import X.ViewTreeObserverOnGlobalLayoutListenerC1723560uqN;
import Y.ACListenerS0S0402000_4;
import Y.ACListenerS2S0301000_4;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.menu.InputMenuManagerNew;
import com.ss.android.ugc.aweme.im.sdk.chat.menu.api.DynamicApi;
import com.ss.android.ugc.aweme.im.sdk.chat.menu.view.ItemInputMenu;
import com.ss.android.ugc.aweme.im.sdk.chat.menu.view.MenuBubbleLayout;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.MenuAction;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.MenuItemOtherStruct;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ServiceComponentSingleConf;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS83S0201000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class InputMenuManagerNew {
    public final InterfaceC1718760uid LIZ;
    public final SessionInfo LIZIZ;
    public final List<PopupWindow> LIZJ;
    public LinearLayout LIZLLL;
    public ImageView LJ;
    public Function1<? super Boolean, Unit> LJFF;
    public final ViewTreeObserverOnGlobalLayoutListenerC1723560uqN LJI;
    public boolean LJII;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0uqN] */
    public InputMenuManagerNew(InterfaceC1718760uid rootView, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = rootView;
        this.LIZIZ = sessionInfo;
        this.LIZJ = new ArrayList();
        this.LJI = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0uqN
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                final InputMenuManagerNew inputMenuManagerNew = this.a;
                ImageView imageView = inputMenuManagerNew.LJ;
                if (imageView != null) {
                    TimonTransmit.android_view_View_post(imageView, new Runnable() { // from class: X.0uqO
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InputMenuManagerNew inputMenuManagerNew2 = inputMenuManagerNew;
                            ImageView imageView2 = inputMenuManagerNew2.LJ;
                            if (imageView2 != null) {
                                imageView2.setActivated(inputMenuManagerNew2.LIZ.LIZJ());
                            }
                        }
                    });
                }
            }
        };
    }

    public final void LIZIZ(List<ServiceComponentSingleConf> list, boolean z) {
        int size;
        boolean z2;
        List<MenuItemOtherStruct> subMenuItems;
        int i = 0;
        if (list != null && !list.isEmpty() && this.LIZIZ != null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.LIZ.LIZ().getContext());
            InterfaceC1718760uid interfaceC1718760uid = this.LIZ;
            Intrinsics.checkNotNull(layoutInflaterFrom);
            final LinearLayout linearLayoutLIZ = C1718740uib.LIZ(interfaceC1718760uid, z, layoutInflaterFrom, this.LIZLLL);
            this.LIZLLL = linearLayoutLIZ;
            InterfaceC1718760uid interfaceC1718760uid2 = this.LIZ;
            final ImageView imageViewLIZLLL = C1718740uib.LIZLLL(interfaceC1718760uid2, z, layoutInflaterFrom, interfaceC1718760uid2.LJFF(), this.LJ, this.LJI);
            this.LJ = imageViewLIZLLL;
            if (list != null) {
                int i2 = 0;
                int i3 = 0;
                for (Object obj : list) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ServiceComponentSingleConf serviceComponentSingleConf = (ServiceComponentSingleConf) obj;
                    MenuItemOtherStruct menuItemOtherStructLJFF = serviceComponentSingleConf.LJFF();
                    if (menuItemOtherStructLJFF != null && (subMenuItems = menuItemOtherStructLJFF.getSubMenuItems()) != null) {
                        size = subMenuItems.size();
                    } else {
                        size = 0;
                    }
                    i2 += size;
                    ItemInputMenu itemInputMenuLIZIZ = C1718740uib.LIZIZ(this.LIZ, linearLayoutLIZ, false);
                    MenuItemOtherStruct menuItemOtherStructLJFF2 = serviceComponentSingleConf.LJFF();
                    String title = null;
                    if (menuItemOtherStructLJFF2 != null) {
                        title = menuItemOtherStructLJFF2.getTitle();
                    }
                    MenuItemOtherStruct menuItemOtherStructLJFF3 = serviceComponentSingleConf.LJFF();
                    if (menuItemOtherStructLJFF3 != null && menuItemOtherStructLJFF3.getSubMenuItems() != null && size > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    C1718740uib.LJ(itemInputMenuLIZIZ, title, z2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemInputMenuLIZIZ, new ACListenerS2S0301000_4(i3, itemInputMenuLIZIZ, serviceComponentSingleConf, this, 10));
                    linearLayoutLIZ.addView(itemInputMenuLIZIZ);
                    C1362860lSb.LJ(0.5f, itemInputMenuLIZIZ);
                    i3 = i4;
                }
                i = i2;
            }
            final InterfaceC1718760uid interfaceC1718760uid3 = this.LIZ;
            final ALambdaS83S0201000_34 aLambdaS83S0201000_34 = new ALambdaS83S0201000_34(this, (InputMenuManagerNew) list, (List<ServiceComponentSingleConf>) i, 8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageViewLIZLLL, new View.OnClickListener(interfaceC1718760uid3, linearLayoutLIZ, aLambdaS83S0201000_34) { // from class: X.056A
                public final InterfaceC1718760uid a;
                public final View b;
                public final Function1<Boolean, Unit> c;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, C056A.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(C056A c056a, View switchBtn) {
                    c056a.getClass();
                    Intrinsics.checkNotNullParameter(switchBtn, "switchBtn");
                    if (c056a.a.LJ() != null) {
                        if (c056a.a.LJ().getVisibility() == 8) {
                            switchBtn.setSelected(false);
                            c056a.a.LJ().setVisibility(0);
                            InterfaceC1718760uid interfaceC1718760uid4 = c056a.a;
                            Boolean bool = Boolean.FALSE;
                            interfaceC1718760uid4.LJI(bool);
                            c056a.b.setVisibility(8);
                            Function1<Boolean, Unit> function1 = c056a.c;
                            if (function1 != null) {
                                function1.invoke(bool);
                            }
                        } else {
                            switchBtn.setSelected(true);
                            c056a.a.LJ().setVisibility(8);
                            c056a.a.LIZLLL();
                            InterfaceC1718760uid interfaceC1718760uid5 = c056a.a;
                            Boolean bool2 = Boolean.TRUE;
                            interfaceC1718760uid5.LJI(bool2);
                            c056a.b.setVisibility(0);
                            Function1<Boolean, Unit> function12 = c056a.c;
                            if (function12 != null) {
                                function12.invoke(bool2);
                            }
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c056a.toString() + ',' + switchBtn.getClass().getSimpleName() + ',' + v2.LIZ());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.men.SwitchClickListener", "com_ss_android_ugc_aweme_im_sdk_chat_menu_SwitchClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(interfaceC1718760uid3, "view");
                    Intrinsics.checkNotNullParameter(linearLayoutLIZ, "menuLayout");
                    this.a = interfaceC1718760uid3;
                    this.b = linearLayoutLIZ;
                    this.c = aLambdaS83S0201000_34;
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(imageViewLIZLLL.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0uqP
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    final ImageView imageView = imageViewLIZLLL;
                    final InputMenuManagerNew inputMenuManagerNew = this;
                    TimonTransmit.android_view_View_post(imageView, new Runnable() { // from class: X.0uqQ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            imageView.setActivated(inputMenuManagerNew.LIZ.LIZJ());
                        }
                    });
                }
            });
            if (z) {
                this.LIZ.LIZ().setBackground(ContextCompat.getDrawable(this.LIZ.LIZ().getContext(), R.color.__res_0x7f06001d));
            }
            LIZJ(list, i);
            return;
        }
        IMLog.i("menuList is Empty or NULL!");
    }

    public final void LIZJ(List<ServiceComponentSingleConf> list, int i) {
        Integer numValueOf;
        String singleChatFromUserId;
        String strLIZJ;
        String conversationId;
        String singleChatFromUserId2;
        String mobMenuType;
        String title;
        IMUser singleChatFromUser;
        ServiceComponentSingleConf serviceComponentSingleConf;
        if (!this.LJII) {
            this.LJII = true;
            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
            if (list != null) {
                numValueOf = Integer.valueOf(list.size());
            } else {
                numValueOf = null;
            }
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJI(numValueOf, "first_menu_cnt");
            c1849320y7D.LJIL(i, "second_menu_cnt");
            SessionInfo sessionInfo = this.LIZIZ;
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
                    SessionInfo sessionInfo2 = this.LIZIZ;
                    Object objValueOf = "";
                    if (sessionInfo2 == null || (conversationId = sessionInfo2.getConversationId()) == null) {
                        conversationId = "";
                    }
                    C1849320y7D c1849320y7D2 = (C1849320y7D) interfaceC559030LpSLIZLLL2;
                    c1849320y7D2.LJJIFFI("conversation_id", conversationId);
                    c1849320y7D2.LJJIFFI("enter_from", "chat");
                    SessionInfo sessionInfo3 = this.LIZIZ;
                    if (sessionInfo3 != null && (singleChatFromUser = sessionInfo3.getSingleChatFromUser()) != null) {
                        objValueOf = Integer.valueOf(singleChatFromUser.getFollowStatus());
                    }
                    c1849320y7D2.LJI(objValueOf, "follow_status");
                    SessionInfo sessionInfo4 = this.LIZIZ;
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

    public final void LIZ(ItemInputMenu itemInputMenu, ServiceComponentSingleConf serviceComponentSingleConf, MenuItemOtherStruct menuItemOtherStruct, String str, int i, int i2) throws Throwable {
        List<MenuItemOtherStruct> subMenuItems;
        boolean z;
        int iMax;
        List<MenuItemOtherStruct> subMenuItems2;
        String conversationId;
        Object objValueOf;
        String singleChatFromUserId;
        IMUser singleChatFromUser;
        String singleChatFromUserId2;
        String conversationId2;
        Object objValueOf2;
        String singleChatFromUserId3;
        String mobMenuType;
        String title;
        String logExtra;
        IMUser singleChatFromUser2;
        String content;
        Integer actionType;
        String conversationId3;
        String conversationId4;
        long conversationShortId;
        String singleChatFromSecUserId;
        String singleChatFromUserId4;
        if (menuItemOtherStruct != null) {
            subMenuItems = menuItemOtherStruct.getSubMenuItems();
        } else {
            subMenuItems = null;
        }
        if (subMenuItems != null && !subMenuItems.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        int i3 = 2;
        if (z) {
            if (menuItemOtherStruct != null) {
                MenuAction action = menuItemOtherStruct.getAction();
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
                if (actionType != null) {
                    if (actionType.intValue() == 1) {
                        C1726060uuP.LIZIZ(content, "menu");
                    } else if (actionType.intValue() == 2) {
                        if (content != null && (StringsKt__StringsJVMKt.startsWith$default(content, "snssdk1128", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(content, "sslocal", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(content, "aweme", false, 2, null))) {
                            C1726060uuP.LIZIZ(content, "menu");
                        } else {
                            PlatformAbility.LIZIZ.getEnterprise().startAdsAppActivity(this.LIZ.LIZ().getContext(), content);
                        }
                    } else if (actionType.intValue() == 3) {
                        InterfaceC1721890ung miniApp = PlatformAbility.LIZIZ.getMiniApp();
                        Context context = this.LIZ.LIZ().getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        miniApp.LIZLLL(context, content);
                    } else if (actionType.intValue() == 4) {
                        PlatformAbility.LIZIZ.getEnterprise().LJI(this.LIZ.LIZ().getContext(), content);
                    } else if (actionType.intValue() == 5) {
                        HashMap<String, String> map = new HashMap<>();
                        SessionInfo sessionInfo = this.LIZIZ;
                        if (sessionInfo == null || (singleChatFromUserId4 = sessionInfo.getSingleChatFromUserId()) == null) {
                            singleChatFromUserId4 = "";
                        }
                        map.put("to_user_id", singleChatFromUserId4);
                        map.put("enter_from_merge", "download_link");
                        map.put("refer", "chat_download_link");
                        map.put("tag", "chat_download_link_menu");
                        SessionInfo sessionInfo2 = this.LIZIZ;
                        if (sessionInfo2 != null && sessionInfo2.getSingleChatFromUser() != null) {
                            PlatformAbility.LIZIZ.getEnterprise().LJII(this.LIZ.LIZ().getContext(), this.LIZIZ.getSingleChatFromSecUserId(), content, map);
                        }
                    } else if (actionType.intValue() == 6) {
                        DynamicApi.LIZ.getClass();
                        DynamicApi dynamicApiLIZ = DynamicApi.Companion.LIZ();
                        String strLIZLLL = serviceComponentSingleConf.LIZLLL();
                        String strLIZJ = serviceComponentSingleConf.LIZJ();
                        String strLJIIIZ = serviceComponentSingleConf.LJIIIZ();
                        SessionInfo sessionInfo3 = this.LIZIZ;
                        if (sessionInfo3 != null && sessionInfo3.isSingleChat()) {
                            i3 = 1;
                        }
                        Integer numValueOf = Integer.valueOf(i3);
                        SessionInfo sessionInfo4 = this.LIZIZ;
                        if (sessionInfo4 != null) {
                            conversationId3 = sessionInfo4.getConversationId();
                        } else {
                            conversationId3 = null;
                        }
                        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                        SessionInfo sessionInfo5 = this.LIZIZ;
                        if (sessionInfo5 != null) {
                            conversationId4 = sessionInfo5.getConversationId();
                        } else {
                            conversationId4 = null;
                        }
                        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId4);
                        if (conversationLJII != null) {
                            conversationShortId = conversationLJII.getConversationShortId();
                        } else {
                            conversationShortId = 0;
                        }
                        Long lValueOf = Long.valueOf(conversationShortId);
                        SessionInfo sessionInfo6 = this.LIZIZ;
                        if (sessionInfo6 == null || (singleChatFromSecUserId = sessionInfo6.getSingleChatFromSecUserId()) == null) {
                            singleChatFromSecUserId = "";
                        }
                        Map<String, String> ext = menuItemOtherStruct.getExt();
                        C1723600uqR c1723600uqR = new C1723600uqR();
                        c1723600uqR.LIZ(menuItemOtherStruct.getMenuId());
                        Single.fromObservable(dynamicApiLIZ.clickDynamicItem(new C1723660uqX(strLIZLLL, strLIZJ, strLJIIIZ, numValueOf, conversationId3, lValueOf, singleChatFromSecUserId, ext, c1723600uqR, null))).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.0uqM
                            @Override // io.reactivex.SingleObserver
                            public final void onSubscribe(Disposable p0) {
                                Intrinsics.checkNotNullParameter(p0, "p0");
                            }

                            @Override // io.reactivex.SingleObserver
                            public final void onSuccess(BaseResponse baseResponse) {
                                Context context2;
                                LinearLayout linearLayoutLIZ;
                                BaseResponse it = baseResponse;
                                Intrinsics.checkNotNullParameter(it, "it");
                                if (it.status_code != 0 && !TextUtils.isEmpty(it.status_msg)) {
                                    InterfaceC1718760uid interfaceC1718760uid = this.a.LIZ;
                                    if (interfaceC1718760uid != null && (linearLayoutLIZ = interfaceC1718760uid.LIZ()) != null) {
                                        context2 = linearLayoutLIZ.getContext();
                                    } else {
                                        context2 = null;
                                    }
                                    C1745020vOz.LIZJ(context2, it.status_msg, 12);
                                }
                            }

                            /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
                            @Override // io.reactivex.SingleObserver
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void onError(java.lang.Throwable r6) {
                                /*
                                    r5 = this;
                                    java.lang.String r0 = "e"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                                    boolean r0 = r6 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
                                    r4 = 12
                                    r3 = 0
                                    r2 = 0
                                    if (r0 == 0) goto L37
                                    r1 = r6
                                    com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r1 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r1
                                    java.lang.String r0 = r1.getErrorMsg()
                                    boolean r0 = android.text.TextUtils.isEmpty(r0)
                                    if (r0 != 0) goto L37
                                    com.ss.android.ugc.aweme.im.sdk.chat.menu.InputMenuManagerNew r0 = r5.a
                                    X.0uid r0 = r0.LIZ
                                    if (r0 == 0) goto L2a
                                    android.widget.LinearLayout r0 = r0.LIZ()
                                    if (r0 == 0) goto L2a
                                    android.content.Context r2 = r0.getContext()
                                L2a:
                                    java.lang.String r0 = r1.getErrorMsg()
                                    X.C1745020vOz.LIZJ(r2, r0, r4)
                                L31:
                                    r0 = 14
                                    X.C559630LqQ.LJI(r6, r3, r3, r0)
                                    return
                                L37:
                                    com.ss.android.ugc.aweme.im.sdk.chat.menu.InputMenuManagerNew r0 = r5.a
                                    X.0uid r0 = r0.LIZ
                                    if (r0 == 0) goto L47
                                    android.widget.LinearLayout r0 = r0.LIZ()
                                    if (r0 == 0) goto L47
                                    android.content.Context r2 = r0.getContext()
                                L47:
                                    r0 = 2131845460(0x7f116154, float:1.9324342E38)
                                    X.C1745020vOz.LIZIZ(r2, r0, r3, r4)
                                    goto L31
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C1723550uqM.onError(java.lang.Throwable):void");
                            }
                        });
                    }
                }
            }
            Iterator it = ((ArrayList) this.LIZJ).iterator();
            while (it.hasNext()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss((PopupWindow) it.next());
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(itemInputMenu.getContext()), R.layout.__res_0x7f0d1b15, null, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qr2);
            MenuBubbleLayout menuBubbleLayout = (MenuBubbleLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.plp);
            menuBubbleLayout.isArrowInBottomAndCalculatePadding(true);
            Context context2 = itemInputMenu.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            menuBubbleLayout.setRADIUS(ZoomUtils.LJ(context2, 8.0d));
            linearLayout.setBackgroundDrawable(null);
            if (menuItemOtherStruct != null && (subMenuItems2 = menuItemOtherStruct.getSubMenuItems()) != null) {
                iMax = 0;
                int i4 = 0;
                for (Object obj : subMenuItems2) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    MenuItemOtherStruct menuItemOtherStruct2 = (MenuItemOtherStruct) obj;
                    Intrinsics.checkNotNull(linearLayout);
                    ItemInputMenu itemInputMenuLIZJ = C1718740uib.LIZJ(linearLayout, i4);
                    C1718740uib.LJFF(itemInputMenuLIZJ, menuItemOtherStruct2.getTitle(), false);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemInputMenuLIZJ, new ACListenerS0S0402000_4(this, itemInputMenuLIZJ, serviceComponentSingleConf, menuItemOtherStruct2, i, i4, 1));
                    linearLayout.addView(itemInputMenuLIZJ);
                    iMax = Math.max(iMax, itemInputMenuLIZJ.getMeasuredWidth());
                    InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                    SessionInfo sessionInfo7 = this.LIZIZ;
                    if (sessionInfo7 != null) {
                        conversationId = sessionInfo7.getConversationId();
                    } else {
                        conversationId = null;
                    }
                    C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                    c1849320y7D.LJJIFFI("conversation_id", conversationId);
                    c1849320y7D.LJJIFFI("enter_from", "chat");
                    SessionInfo sessionInfo8 = this.LIZIZ;
                    if (sessionInfo8 == null || (singleChatFromUser = sessionInfo8.getSingleChatFromUser()) == null) {
                        objValueOf = "";
                    } else {
                        objValueOf = Integer.valueOf(singleChatFromUser.getFollowStatus());
                    }
                    c1849320y7D.LJI(objValueOf, "follow_status");
                    SessionInfo sessionInfo9 = this.LIZIZ;
                    if (sessionInfo9 != null) {
                        singleChatFromUserId = sessionInfo9.getSingleChatFromUserId();
                    } else {
                        singleChatFromUserId = null;
                    }
                    c1849320y7D.LJJIFFI("author_id", singleChatFromUserId);
                    c1849320y7D.LJJIFFI("menu_source", serviceComponentSingleConf.LIZJ());
                    c1849320y7D.LJJIFFI("menu_type", menuItemOtherStruct2.getMobMenuType());
                    c1849320y7D.LJJIFFI("menu_name", menuItemOtherStruct2.getTitle());
                    C1866710yZG.LJFF("show_menu", c1849320y7D.builder());
                    i4 = i5;
                }
            } else {
                iMax = 0;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.measure(View.MeasureSpec.makeMeasureSpec(iMax, 1073741824), View.MeasureSpec.makeMeasureSpec(ScreenUtils.getScreenHeight(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext()) - itemInputMenu.getHeight(), Integer.MIN_VALUE));
            int measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getMeasuredHeight();
            PopupWindow popupWindow = new PopupWindow(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, iMax, measuredHeight);
            popupWindow.setBackgroundDrawable(new ColorDrawable(0));
            popupWindow.setFocusable(true);
            popupWindow.setOutsideTouchable(true);
            popupWindow.setAnimationStyle(R.anim.__res_0x7f0101b3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(popupWindow, itemInputMenu, (itemInputMenu.getMeasuredWidth() - popupWindow.getWidth()) / 2, (-measuredHeight) - itemInputMenu.getHeight());
            ((ArrayList) this.LIZJ).add(popupWindow);
        }
        InterfaceC559030LpS interfaceC559030LpSLIZLLL2 = C1866710yZG.LIZLLL();
        SessionInfo sessionInfo10 = this.LIZIZ;
        if (sessionInfo10 != null) {
            singleChatFromUserId2 = sessionInfo10.getSingleChatFromUserId();
        } else {
            singleChatFromUserId2 = null;
        }
        C1849320y7D c1849320y7D2 = (C1849320y7D) interfaceC559030LpSLIZLLL2;
        c1849320y7D2.LJJIFFI("to_user_id", singleChatFromUserId2);
        SessionInfo sessionInfo11 = this.LIZIZ;
        if (sessionInfo11 != null) {
            conversationId2 = sessionInfo11.getConversationId();
        } else {
            conversationId2 = null;
        }
        c1849320y7D2.LJJIFFI("conversation_id", conversationId2);
        c1849320y7D2.LJJIFFI("enter_from", "chat");
        SessionInfo sessionInfo12 = this.LIZIZ;
        if (sessionInfo12 == null || (singleChatFromUser2 = sessionInfo12.getSingleChatFromUser()) == null) {
            objValueOf2 = "";
        } else {
            objValueOf2 = Integer.valueOf(singleChatFromUser2.getFollowStatus());
        }
        c1849320y7D2.LJI(objValueOf2, "follow_status");
        SessionInfo sessionInfo13 = this.LIZIZ;
        if (sessionInfo13 == null || (singleChatFromUserId3 = sessionInfo13.getSingleChatFromUserId()) == null) {
            singleChatFromUserId3 = "";
        }
        c1849320y7D2.LJJIFFI("author_id", singleChatFromUserId3);
        if (menuItemOtherStruct != null) {
            mobMenuType = menuItemOtherStruct.getMobMenuType();
        } else {
            mobMenuType = null;
        }
        c1849320y7D2.LJJIFFI("menu_type", mobMenuType);
        if (menuItemOtherStruct != null) {
            title = menuItemOtherStruct.getTitle();
        } else {
            title = null;
        }
        c1849320y7D2.LJJIFFI("menu_name", title);
        c1849320y7D2.LJIL(i + 1, "first_menu_order");
        c1849320y7D2.LJIL(i2 + 1, "second_menu_order");
        c1849320y7D2.LJJIFFI("menu_level", str);
        String strLIZJ2 = serviceComponentSingleConf.LIZJ();
        if (strLIZJ2 == null) {
            strLIZJ2 = "";
        }
        c1849320y7D2.LJJIFFI("menu_source", strLIZJ2);
        if (menuItemOtherStruct != null) {
            logExtra = menuItemOtherStruct.getLogExtra();
        } else {
            logExtra = null;
        }
        c1849320y7D2.LJJIFFI("logExtra", logExtra);
        C1866710yZG.LJFF("click_menu", c1849320y7D2.builder());
    }
}
