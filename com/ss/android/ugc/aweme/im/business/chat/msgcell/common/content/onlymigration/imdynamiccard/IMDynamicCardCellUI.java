package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.imdynamiccard;

import O.O;
import X.C05I4;
import X.C1754270vdu;
import X.C2234501CQz;
import X.InterfaceC1733950v78;
import X.InterfaceC1733960v79;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.dynamic.model.IMDynamicCardContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.dynamic.model.IMDynamicContainerType;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS971S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes29.dex */
public final class IMDynamicCardCellUI extends AbsCellUI<IMDynamicCardState> {
    public String contentUrl;
    public FrameLayout contentView;
    public IMDynamicCardContent currentContent;
    public Message currentMessage;
    public InterfaceC1733950v78 dynamicView;
    public String fallbackUrl;
    public final int DEFAULT_WIDTH = 230;
    public final int KEY_LOCAL_CACHE_WIDTH = 10;
    public int KEY_LOCAL_CACHE_HEIGHT = 11;
    public int cardWidth = -1;
    public int cardHeight = -1;
    public final JsEventSubscriber jsEventSubscriber = new JsEventSubscriber() { // from class: X.0vQu
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            boolean zAsBoolean;
            XDynamic xDynamic;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            if (Intrinsics.areEqual(jsEvent.getEventName(), "half_input_overlay_state")) {
                XReadableMap params = jsEvent.getParams();
                if (params != null && (xDynamic = params.get("is_open")) != null) {
                    zAsBoolean = xDynamic.asBoolean();
                } else {
                    zAsBoolean = false;
                }
                EventBusWrapper.post(new C960640azr(zAsBoolean));
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public final JsEventSubscriber getJsEventSubscriber() {
        return this.jsEventSubscriber;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        IMLog.LIZJ("onAttachedToWindow");
        InterfaceC1733950v78 interfaceC1733950v78 = this.dynamicView;
        if (interfaceC1733950v78 != null) {
            interfaceC1733950v78.onResume();
        }
        EventCenter.registerJsEventSubscriber("half_input_overlay_state", this.jsEventSubscriber);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        IMLog.LIZJ("onDetachedFromWindow");
        InterfaceC1733950v78 interfaceC1733950v78 = this.dynamicView;
        if (interfaceC1733950v78 != null) {
            interfaceC1733950v78.onPause();
        }
        EventCenter.unregisterJsEventSubscriber("half_input_overlay_state", this.jsEventSubscriber);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.jp4);
        this.contentView = frameLayout;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(frameLayout, new View.OnLongClickListener() { // from class: X.0BDU
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, C0BDU.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(C0BDU c0bdu, View view) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(c0bdu.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.imdynamiccard.IMDynamicCardCellUI$onViewCreated$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_imdynamiccard_IMDynamicCardCellUI$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    CellInteract cellInteractLIZ = c0bdu.a.getMHolderContext().LIZ();
                    if (cellInteractLIZ != null) {
                        Intrinsics.checkNotNull(view);
                        cellInteractLIZ.LJJJJJ(view);
                    }
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
    }

    private final InterfaceC1733950v78 getDynamicView(int i) {
        Activity activity;
        InterfaceC1733960v79 interfaceC1733960v79LJJII;
        if (IMDynamicContainerType.INSTANCE.isLive(i)) {
            Context context = getItemView().getContext();
            if (!(context instanceof Activity) || (activity = (Activity) context) == null || (interfaceC1733960v79LJJII = C1754270vdu.LJI().LJJII()) == null) {
                return null;
            }
            return interfaceC1733960v79LJJII.LIZIZ(activity, new ALambdaS971S0100000_34(this, 31));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("im dynamicView invalid type=");
        sb.append(i);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d18f7, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    public final void resizeCard(int i, int i2) {
        View view;
        InterfaceC1733950v78 interfaceC1733950v78 = this.dynamicView;
        if (interfaceC1733950v78 != null && (view = interfaceC1733950v78.getView()) != null) {
            view.getLayoutParams().width = (int) UIUtils.dip2Px(view.getContext(), i);
            view.getLayoutParams().height = (int) UIUtils.dip2Px(view.getContext(), i2);
            view.requestLayout();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((IMDynamicCardState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(IMDynamicCardState state, int i, List<? extends Object> payloads) {
        Object localCache;
        Integer num;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        Map<String, String> ext;
        String str;
        Integer intOrNull;
        Map<String, String> ext2;
        String str2;
        Integer intOrNull2;
        Integer num2;
        View view;
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        this.currentMessage = state.getMessage();
        IMDynamicCardContent content = state.getContent();
        this.currentContent = content;
        if (content != null) {
            Object localCache2 = null;
            if (this.dynamicView == null) {
                InterfaceC1733950v78 dynamicView = getDynamicView(content.getContainerType());
                this.dynamicView = dynamicView;
                if (dynamicView != null && dynamicView.getView() != null) {
                    InterfaceC1733950v78 interfaceC1733950v78 = this.dynamicView;
                    if (interfaceC1733950v78 != null && (view = interfaceC1733950v78.getView()) != null && (frameLayout = this.contentView) != null) {
                        frameLayout.addView(view);
                    }
                } else {
                    IMLog.LIZJ("im dynamicView is null");
                }
            }
            try {
                Message message = this.currentMessage;
                if (message != null) {
                    localCache = message.getLocalCache(this.KEY_LOCAL_CACHE_WIDTH);
                } else {
                    localCache = null;
                }
                if (localCache instanceof Integer) {
                    num = (Integer) localCache;
                } else {
                    num = null;
                }
                int iIntValue4 = -1;
                if (num == null) {
                    iIntValue = -1;
                } else {
                    iIntValue = num.intValue();
                }
                this.cardWidth = iIntValue;
                Message message2 = this.currentMessage;
                if (message2 != null) {
                    localCache2 = message2.getLocalCache(this.KEY_LOCAL_CACHE_HEIGHT);
                }
                if ((localCache2 instanceof Integer) && (num2 = (Integer) localCache2) != null) {
                    iIntValue4 = num2.intValue();
                }
                this.cardHeight = iIntValue4;
                if (this.cardWidth < 0 || iIntValue4 < 0) {
                    Message message3 = this.currentMessage;
                    if (message3 != null && (ext2 = message3.getExt()) != null && (str2 = ext2.get("a:dynamic_card_width")) != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) != null) {
                        iIntValue2 = intOrNull2.intValue();
                    } else {
                        iIntValue2 = this.DEFAULT_WIDTH;
                    }
                    this.cardWidth = iIntValue2;
                    Message message4 = this.currentMessage;
                    if (message4 != null && (ext = message4.getExt()) != null && (str = ext.get("a:dynamic_card_height")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
                        iIntValue3 = intOrNull.intValue();
                    } else {
                        iIntValue3 = this.DEFAULT_WIDTH;
                    }
                    this.cardHeight = iIntValue3;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.imdynamiccard.IMDynamicCardCellUI", "obista1", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.LIZJ(O.C("dynamic card size e=", e.getMessage()));
                int i2 = this.DEFAULT_WIDTH;
                this.cardWidth = i2;
                this.cardHeight = i2;
            }
            if (!Intrinsics.areEqual(this.contentUrl, content.getUrl()) || !Intrinsics.areEqual(this.fallbackUrl, content.getFallbackUrl())) {
                this.contentUrl = content.getUrl();
                this.fallbackUrl = content.getFallbackUrl();
                resizeCard(this.cardWidth, this.cardHeight);
                InterfaceC1733950v78 interfaceC1733950v782 = this.dynamicView;
                if (interfaceC1733950v782 != null) {
                    interfaceC1733950v782.LIZ(content.getUrl(), content.getFallbackUrl());
                }
            }
        }
    }
}
