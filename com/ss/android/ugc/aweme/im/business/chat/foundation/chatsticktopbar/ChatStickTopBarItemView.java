package com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar;

import X.C0XNL;
import X.C16ET;
import X.C1723450uqC;
import X.C1726060uuP;
import X.C1748690vUu;
import X.C1753030vbu;
import X.C1753230vcE;
import X.C1838840xqJ;
import X.C1848800y6N;
import X.C1866710yZG;
import X.C20433414qf;
import X.C531960Kmt;
import X.InterfaceC1264604qP;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.res.ResourcesCompat;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.group.api.model.common.GroupOwnerABConstantsKt;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.FloatingBarItemEvent;
import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.exview.ImImageView;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS349S0300000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ChatStickTopBarItemView extends FrameLayout implements InterfaceC1264604qP {
    public final View a;
    public final FrameLayout b;
    public final int c;
    public final int d;
    public final DuxTextView e;
    public PriorityChatStickTopBarModel f;
    public final RemoteImageView g;
    public final ImImageView h;
    public final DuxBadgeView i;
    public final DuxTextView j;
    public final TextView k;
    public final Drawable l;

    /* renamed from: m, reason: collision with root package name */
    public final Drawable f10476m;
    public Conversation n;
    public ChatStickTopBarLogic o;

    public final DuxTextView getActionGlobalRemoveTop() {
        return this.j;
    }

    public final ImImageView getActionIcon() {
        return this.h;
    }

    public final int getArrowIcon() {
        return this.d;
    }

    public final Drawable getArrowIconDrawable() {
        return this.f10476m;
    }

    public final FrameLayout getAvatarFl() {
        return this.b;
    }

    public final DuxBadgeView getBadgeView() {
        return this.i;
    }

    public final DuxTextView getContentMarquee() {
        return this.e;
    }

    public final PriorityChatStickTopBarModel getFloatBarModule() {
        return this.f;
    }

    public final RemoteImageView getIconIv() {
        return this.g;
    }

    public final Drawable getLocalCancelDrawable() {
        return this.l;
    }

    public final int getLocalCancelIcon() {
        return this.c;
    }

    public final ChatStickTopBarLogic getLogic() {
        return this.o;
    }

    public final TextView getRedPoint() {
        return this.k;
    }

    public final void LJFF() {
        String schema;
        long conversationShortId;
        GeneralFloatingBar originModel;
        PriorityChatStickTopBarModel priorityChatStickTopBarModel = this.f;
        String conversationId = null;
        if (priorityChatStickTopBarModel != null) {
            schema = priorityChatStickTopBarModel.getSchema();
        } else {
            schema = null;
        }
        if (C1748690vUu.LIZ(schema)) {
            PriorityChatStickTopBarModel priorityChatStickTopBarModel2 = this.f;
            Intrinsics.checkNotNull(priorityChatStickTopBarModel2);
            String schema2 = priorityChatStickTopBarModel2.getSchema();
            Intrinsics.checkNotNull(schema2);
            C16ET c16etLIZ = C1726060uuP.LIZ(schema2, "general_chat_top_floating_bar");
            c16etLIZ.LJFF = "smart_router";
            c16etLIZ.LIZIZ();
            PriorityChatStickTopBarModel priorityChatStickTopBarModel3 = this.f;
            if (priorityChatStickTopBarModel3 != null) {
                originModel = priorityChatStickTopBarModel3.getOriginModel();
            } else {
                originModel = null;
            }
            LJI("consume", originModel, null);
            PriorityChatStickTopBarModel priorityChatStickTopBarModel4 = this.f;
            if (priorityChatStickTopBarModel4 != null && priorityChatStickTopBarModel4.getType() == 4) {
                LJII("play");
            }
            IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doModelAction2 success: schema is ");
            sb.append(schema2);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        } else {
            IMLog2.LIZJ(IMModuleTag.NewFloatingBar, "doModelAction2 error: schema is null");
        }
        PriorityChatStickTopBarModel priorityChatStickTopBarModel5 = this.f;
        if (priorityChatStickTopBarModel5 != null) {
            Conversation conversation = this.n;
            if (conversation != null) {
                conversationShortId = conversation.getConversationShortId();
            } else {
                conversationShortId = 0;
            }
            C1753030vbu.LIZ(5, conversationShortId, priorityChatStickTopBarModel5.getId());
        }
        Conversation conversation2 = this.n;
        if (conversation2 != null) {
            conversationId = conversation2.getConversationId();
        }
        PriorityChatStickTopBarModel priorityChatStickTopBarModel6 = this.f;
        Intrinsics.checkNotNull(priorityChatStickTopBarModel6);
        EventBusWrapper.post(new FloatingBarItemEvent(conversationId, 0, priorityChatStickTopBarModel6.getOriginModel()));
    }

    public final void LIZJ() {
        boolean z;
        LiveData<C1753230vcE> exposureStateLiveData;
        C1753230vcE value;
        GeneralFloatingBar originModel;
        Integer rightOperation;
        Member member;
        String conversationId;
        PriorityChatStickTopBarModel priorityChatStickTopBarModel = this.f;
        if (priorityChatStickTopBarModel != null && priorityChatStickTopBarModel.getType() == 113) {
            z = true;
        } else {
            z = false;
        }
        Integer numValueOf = null;
        if (z) {
            C1838840xqJ.LIZIZ.LIZJ().LJIIIIZZ();
            C531960Kmt c531960Kmt = C531960Kmt.LIZ;
            Conversation conversation = this.n;
            if (conversation != null) {
                conversationId = conversation.getConversationId();
            } else {
                conversationId = null;
            }
            if (!((Boolean) c531960Kmt.LIZIZ(conversationId, GroupOwnerABConstantsKt.LJIIJJI)).booleanValue()) {
                TextView textView = this.k;
                if (textView != null) {
                    textView.setVisibility(0);
                }
            } else {
                TextView textView2 = this.k;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
            }
        } else {
            TextView textView3 = this.k;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
        }
        ChatStickTopBarLogic chatStickTopBarLogic = this.o;
        if (chatStickTopBarLogic != null && (exposureStateLiveData = chatStickTopBarLogic.getExposureStateLiveData()) != null && (value = exposureStateLiveData.getValue()) != null && value.c != 0) {
            PriorityChatStickTopBarModel priorityChatStickTopBarModel2 = this.f;
            if (priorityChatStickTopBarModel2 != null && (originModel = priorityChatStickTopBarModel2.getOriginModel()) != null && (rightOperation = originModel.getRightOperation()) != null) {
                if (rightOperation.intValue() == 0) {
                    this.h.setImageDrawable(this.l);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, new ACListenerS40S0100000_2(this, 2392));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.j, new ACListenerS40S0100000_2(this, 2393));
                    Conversation conversation2 = this.n;
                    if (conversation2 != null && (member = conversation2.getMember()) != null) {
                        numValueOf = Integer.valueOf(member.getRole());
                    }
                    int value2 = GroupRole.OWNER.getValue();
                    if (numValueOf == null || numValueOf.intValue() != value2) {
                        int value3 = GroupRole.MANAGER.getValue();
                        if (numValueOf == null || numValueOf.intValue() != value3) {
                            ImImageView imImageView = this.h;
                            if (imImageView != null) {
                                imImageView.setVisibility(0);
                            }
                            DuxTextView duxTextView = this.j;
                            if (duxTextView == null) {
                                return;
                            }
                            duxTextView.setVisibility(8);
                            return;
                        }
                    }
                    ImImageView imImageView2 = this.h;
                    if (imImageView2 != null) {
                        imImageView2.setVisibility(8);
                    }
                    DuxTextView duxTextView2 = this.j;
                    if (duxTextView2 != null) {
                        duxTextView2.setVisibility(0);
                        return;
                    }
                    return;
                }
                if (rightOperation.intValue() == 1) {
                    ImImageView imImageView3 = this.h;
                    if (imImageView3 != null) {
                        imImageView3.setVisibility(0);
                    }
                    DuxTextView duxTextView3 = this.j;
                    if (duxTextView3 != null) {
                        duxTextView3.setVisibility(8);
                    }
                    this.h.setImageDrawable(this.l);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, new ACListenerS40S0100000_2(this, 2395));
                    return;
                }
                if (rightOperation.intValue() == 2) {
                    ImImageView imImageView4 = this.h;
                    if (imImageView4 != null) {
                        imImageView4.setVisibility(0);
                    }
                    DuxTextView duxTextView4 = this.j;
                    if (duxTextView4 != null) {
                        duxTextView4.setVisibility(8);
                    }
                    this.h.setImageDrawable(this.f10476m);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, new ACListenerS40S0100000_2(this, 2394));
                    return;
                }
            }
            ImImageView imImageView5 = this.h;
            if (imImageView5 != null) {
                imImageView5.setVisibility(8);
            }
            DuxTextView duxTextView5 = this.j;
            if (duxTextView5 == null) {
                return;
            }
            duxTextView5.setVisibility(8);
            return;
        }
        ImImageView imImageView6 = this.h;
        if (imImageView6 != null) {
            imImageView6.setVisibility(8);
        }
        DuxTextView duxTextView6 = this.j;
        if (duxTextView6 == null) {
            return;
        }
        duxTextView6.setVisibility(8);
    }

    public final void setFloatBarModule(PriorityChatStickTopBarModel priorityChatStickTopBarModel) {
        this.f = priorityChatStickTopBarModel;
    }

    public final void setLogic(ChatStickTopBarLogic chatStickTopBarLogic) {
        this.o = chatStickTopBarLogic;
    }

    @Override // X.InterfaceC1264604qP
    public final List<Pair<String, Integer>> LIZIZ(GeneralFloatingBar model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return CollectionsKt__CollectionsJVMKt.listOf(TuplesKt.to("移除置顶", Integer.valueOf(R.color.__res_0x7f060156)));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fou.chatsticktopbar.ChatStickTopBarItemView", "com_ss_android_ugc_aweme_im_business_chat_foundation_chatsticktopbar_ChatStickTopBarItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJII(String event) {
        String schema;
        PriorityChatStickTopBarModel priorityChatStickTopBarModel = this.f;
        if (priorityChatStickTopBarModel != null) {
            schema = priorityChatStickTopBarModel.getSchema();
        } else {
            schema = null;
        }
        Uri uri = Uri.parse(schema);
        String queryParameter = uri.getQueryParameter("room_id");
        String queryParameter2 = uri.getQueryParameter("enter_method");
        String queryParameter3 = uri.getQueryParameter("enter_from_merge");
        String queryParameter4 = uri.getQueryParameter("chat_type");
        String queryParameter5 = uri.getQueryParameter("anchor_id");
        String queryParameter6 = uri.getQueryParameter("conversation_id");
        Intrinsics.checkNotNullParameter(event, "event");
        HashMap map = new HashMap();
        if (queryParameter == null) {
            queryParameter = "";
        }
        map.put("room_id", queryParameter);
        if (queryParameter5 == null) {
            queryParameter5 = "";
        }
        map.put("anchor_id", queryParameter5);
        if (queryParameter3 == null) {
            queryParameter3 = "";
        }
        map.put("enter_from_merge", queryParameter3);
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        map.put("enter_method", queryParameter2);
        if (queryParameter4 == null) {
            queryParameter4 = "";
        }
        map.put("chat_type", queryParameter4);
        if (queryParameter6 == null) {
            queryParameter6 = "";
        }
        map.put("conversation_id", queryParameter6);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livesdk_live_");
        sb.append(event);
        C1866710yZG.LJFF(StringBuilderCache.release(sb), map);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatStickTopBarItemView(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1719, this, true);
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.b = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j9f);
        this.c = R.drawable.__res_0x7f081f5a;
        this.d = R.drawable.__res_0x7f081f59;
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0pn_res_0x7f0aaddb);
        this.g = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.icon_iv);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.h = (ImImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bma);
        DuxBadgeView duxBadgeView = (DuxBadgeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        duxBadgeView.setTextColor(ResourcesCompat.getColor(context.getResources(), R.color.__res_0x7f060fa0, context.getTheme()));
        duxBadgeView.LJJ(12.0f, 18);
        TextPaint paint = duxBadgeView.getPaint();
        if (paint != null) {
            paint.setFakeBoldText(true);
        }
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "apply(...)");
        this.i = duxBadgeView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.j = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vtu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.k = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.l = AppCompatResources.getDrawable(context, R.drawable.__res_0x7f081f5a);
        this.f10476m = AppCompatResources.getDrawable(context, R.drawable.__res_0x7f081f59);
    }

    @Override // X.InterfaceC1264604qP
    public final void LIZ(GeneralFloatingBar model, String option) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(option, "option");
        if (Intrinsics.areEqual(option, "移除置顶")) {
            ChatStickTopBarLogic chatStickTopBarLogic = this.o;
            if (chatStickTopBarLogic != null) {
                chatStickTopBarLogic.doGlobalRemove(model);
            }
            LJI("close", model, null);
        }
    }

    public final void LJ(ChatStickTopBarLogic chatStickTopBarLogic, String str) {
        int i;
        C1753230vcE value;
        IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clickItem from = ");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        PriorityChatStickTopBarModel priorityChatStickTopBarModel = this.f;
        if (priorityChatStickTopBarModel != null) {
            priorityChatStickTopBarModel.getType();
            LiveData<C1753230vcE> exposureStateLiveData = chatStickTopBarLogic.getExposureStateLiveData();
            if (exposureStateLiveData != null && (value = exposureStateLiveData.getValue()) != null) {
                i = value.c;
            } else {
                i = 0;
            }
            ALambdaS349S0300000_34 aLambdaS349S0300000_34 = new ALambdaS349S0300000_34(chatStickTopBarLogic, this, priorityChatStickTopBarModel, 1);
            if (i == 0) {
                aLambdaS349S0300000_34.invoke(Boolean.TRUE, 1);
            } else {
                aLambdaS349S0300000_34.invoke(Boolean.FALSE, null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0209 A[EDGE_INSN: B:133:0x0209->B:82:0x0209 BREAK  A[LOOP:2: B:76:0x01ce->B:135:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.bytedance.im.core.model.Conversation r16, com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.PriorityChatStickTopBarModel r17) {
        /*
            Method dump skipped, instructions count: 689
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarItemView.LIZLLL(com.bytedance.im.core.model.Conversation, com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.PriorityChatStickTopBarModel):void");
    }

    public final void LJI(String str, GeneralFloatingBar generalFloatingBar, String str2) {
        Map<String, String> mobExtra;
        String conversationId;
        Integer numValueOf;
        String str3;
        Long lValueOf = null;
        if (generalFloatingBar != null) {
            mobExtra = generalFloatingBar.getMobExtra();
        } else {
            mobExtra = null;
        }
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        Conversation conversation = this.n;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        if (conversationLJII == null) {
            return;
        }
        Member member = conversationLJII.getMember();
        if (member != null) {
            numValueOf = Integer.valueOf(member.getRole());
        } else {
            numValueOf = null;
        }
        int value = GroupRole.OWNER.getValue();
        if (numValueOf != null && numValueOf.intValue() == value) {
            str3 = "owner";
        } else {
            int value2 = GroupRole.MANAGER.getValue();
            if (numValueOf != null && numValueOf.intValue() == value2) {
                str3 = "manager";
            } else {
                str3 = "member";
            }
        }
        if (generalFloatingBar != null && generalFloatingBar.getBarType() == 104) {
            ChatStickTopBarLogic chatStickTopBarLogic = this.o;
            if (chatStickTopBarLogic != null) {
                chatStickTopBarLogic.logMessageTopBarClick(str, generalFloatingBar, str2);
                return;
            }
            return;
        }
        ConversationCoreInfo coreInfo = conversationLJII.getCoreInfo();
        if (coreInfo != null) {
            lValueOf = Long.valueOf(coreInfo.getOwner());
        }
        String strValueOf = String.valueOf(lValueOf);
        String conversationId2 = conversationLJII.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
        C1848800y6N.LJIL(strValueOf, conversationId2, str2, str, ConversationExtKt.LJJJLZIJ(conversationLJII), str3, mobExtra, null, null, null, null);
    }
}
