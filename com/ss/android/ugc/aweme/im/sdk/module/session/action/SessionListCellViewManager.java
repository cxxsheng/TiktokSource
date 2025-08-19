package com.ss.android.ugc.aweme.im.sdk.module.session.action;

import X.AbstractC1859160yN5;
import X.C0XNL;
import X.C1720800ulv;
import X.C1859500yNd;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImStoryChangeForCameraIconExperiment;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.SecUidOfIMUserManager;
import com.ss.android.ugc.aweme.im.sdk.hello.ImSceneSayHelloHelper;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.ChatSession;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes31.dex */
public final class SessionListCellViewManager extends FrameLayout {
    public static final List<AbstractC1859160yN5> b;
    public AbstractC1859160yN5 a;

    public final String getShowDotType() {
        AbstractC1859160yN5 abstractC1859160yN5;
        if (getVisibility() != 0 || (abstractC1859160yN5 = this.a) == null) {
            return null;
        }
        return abstractC1859160yN5.LIZJ();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC1859160yN5 abstractC1859160yN5 = this.a;
        if (abstractC1859160yN5 != null) {
            abstractC1859160yN5.LIZLLL();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AbstractC1859160yN5 abstractC1859160yN5 = this.a;
        if (abstractC1859160yN5 != null) {
            abstractC1859160yN5.LJ();
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new AbstractC1859160yN5() { // from class: X.0yPO
            public String LIZ;

            @Override // X.AbstractC1859160yN5
            public final String LIZJ() {
                return "FollowSayHelloInteractionAction";
            }

            @Override // X.AbstractC1859160yN5
            public final void LJ() {
                this.LIZ = null;
            }

            @Override // X.AbstractC1859160yN5
            public final void LJFF(Conversation conversation, int i) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
            }

            @Override // X.AbstractC1859160yN5
            public final Pair<View, ViewGroup.LayoutParams> LIZIZ(Context context) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                Intrinsics.checkNotNullParameter(context, "context");
                View viewInflate = View.inflate(context, R.layout.__res_0x7f0d1a6e, null);
                if (viewInflate != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.icon)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.im_session_list_play_btn_bg);
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(DuxUnitExtensionKt.LJII(48.0f), DuxUnitExtensionKt.LJII(40.0f));
                Intrinsics.checkNotNull(viewInflate);
                FrescoLoadParams frescoLoadParams = new FrescoLoadParams((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.icon));
                frescoLoadParams.LIZLLL = this.LIZ;
                frescoLoadParams.setCallerId("interactive_vh");
                frescoLoadParams.LJJIJIIJIL = ScalingUtils.ScaleType.FIT_XY;
                ImFrescoHelper.loadFresco(frescoLoadParams);
                layoutParams.setMarginEnd(DuxUnitExtensionKt.LJII(8.0f));
                return new Pair<>(viewInflate, layoutParams);
            }

            @Override // X.AbstractC1859160yN5
            public final boolean LIZ(AbstractC1859050yMu baseSession, Conversation conversation, int i) {
                String strLJ;
                Intrinsics.checkNotNullParameter(baseSession, "baseSession");
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                EntryLightInteractionConf entryLightInteractionConfLJIIIIZZ = LightInteractionService.LIZIZ.LJIIIIZZ("im_recommend_chat", SecUidOfIMUserManager.LIZJ(conversation.getConversationId(), "FollowSayHelloInteractionAction-canShow"));
                if (entryLightInteractionConfLJIIIIZZ != null) {
                    strLJ = entryLightInteractionConfLJIIIIZZ.LJ();
                } else {
                    strLJ = null;
                }
                if (C1754280vdv.LIZLLL(conversation, entryLightInteractionConfLJIIIIZZ, strLJ)) {
                    this.LIZ = strLJ;
                    return true;
                }
                return false;
            }

            @Override // X.AbstractC1859160yN5
            public final void LJI(Context context, AbstractC1859050yMu abstractC1859050yMu, Conversation conversation, AvatarImageView avatarImageView, View view) {
                String conversationId;
                long jLJJZZIII;
                ChatSession chatSession;
                Intrinsics.checkNotNullParameter(context, "context");
                if (abstractC1859050yMu == null) {
                    return;
                }
                if (conversation != null) {
                    conversationId = conversation.getConversationId();
                } else {
                    conversationId = null;
                }
                C1754280vdv.LIZ(conversationId);
                LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
                C1735060v8v c1735060v8v = new C1735060v8v();
                c1735060v8v.LJFF(lightInteractionService.LJIIIIZZ("im_recommend_chat", null));
                Set<Long> set = C1860620yPR.LIZ;
                if ((abstractC1859050yMu instanceof ChatSession) && (chatSession = (ChatSession) abstractC1859050yMu) != null) {
                    jLJJZZIII = chatSession.LJJZZIII();
                } else {
                    jLJJZZIII = 0;
                }
                c1735060v8v.LJIILIIL(String.valueOf(jLJJZZIII));
                c1735060v8v.LJI(new C1734970v8m("chat_cell_hello_emoji", "message", null, null, "message", false, false, null, null, false, null, null, null, null, null, null, null, 0, null, null, 1048556));
                c1735060v8v.LIZIZ(new C1737590vD0(null, avatarImageView));
                c1735060v8v.LJII(new C1382170lxk(true, 2));
                lightInteractionService.LIZJ(c1735060v8v.LIZ());
            }
        });
        arrayList.add(new AbstractC1859160yN5() { // from class: X.0yNe
            public static final /* synthetic */ int LIZJ = 0;
            public EntryLightInteractionConf LIZ;
            public String LIZIZ;

            @Override // X.AbstractC1859160yN5
            public final String LIZJ() {
                return "SayHelloLightInteractionAction";
            }

            @Override // X.AbstractC1859160yN5
            public final Pair<View, ViewGroup.LayoutParams> LIZIZ(Context context) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                Intrinsics.checkNotNullParameter(context, "context");
                String str = null;
                View viewInflate = View.inflate(context, R.layout.__res_0x7f0d1a6e, null);
                if (viewInflate != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.icon)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.im_session_list_play_btn_bg);
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(DuxUnitExtensionKt.LJII(48.0f), DuxUnitExtensionKt.LJII(40.0f));
                Intrinsics.checkNotNull(viewInflate);
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.icon);
                if (imageView != null) {
                    imageView.setFocusableInTouchMode(true);
                    imageView.setImportantForAccessibility(1);
                }
                EntryLightInteractionConf entryLightInteractionConf = this.LIZ;
                if (entryLightInteractionConf != null) {
                    str = entryLightInteractionConf.a;
                }
                C1435805cv.LIZJ(imageView, str);
                FrescoLoadParams frescoLoadParams = new FrescoLoadParams(imageView);
                frescoLoadParams.LIZLLL = this.LIZIZ;
                frescoLoadParams.setCallerId("interactive_vh");
                frescoLoadParams.LJJIJIIJIL = ScalingUtils.ScaleType.FIT_XY;
                ImFrescoHelper.loadFresco(frescoLoadParams);
                layoutParams.setMarginEnd(DuxUnitExtensionKt.LJII(8.0f));
                return new Pair<>(viewInflate, layoutParams);
            }

            @Override // X.AbstractC1859160yN5
            public final void LJFF(Conversation conversation, int i) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                C1860620yPR.LIZIZ(i, conversation, null);
            }

            @Override // X.AbstractC1859160yN5
            public final boolean LIZ(AbstractC1859050yMu baseSession, Conversation conversation, int i) {
                Intrinsics.checkNotNullParameter(baseSession, "baseSession");
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Map<String, Boolean> map = ImSceneSayHelloHelper.LIZ;
                if (!ImSceneSayHelloHelper.LJI(conversation)) {
                    return false;
                }
                EntryLightInteractionConf entryLightInteractionConfLIZ = ImSceneSayHelloHelper.LIZ(conversation);
                this.LIZIZ = entryLightInteractionConfLIZ.LJ();
                this.LIZ = entryLightInteractionConfLIZ;
                return true;
            }

            @Override // X.AbstractC1859160yN5
            public final void LJI(Context context, AbstractC1859050yMu abstractC1859050yMu, Conversation conversation, AvatarImageView avatarImageView, View view) {
                String strLJIIZILJ;
                String strLJIL;
                Intrinsics.checkNotNullParameter(context, "context");
                C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                if (abstractC1859050yMu != null) {
                    strLJIIZILJ = abstractC1859050yMu.LJIIZILJ();
                } else {
                    strLJIIZILJ = null;
                }
                Conversation conversationLJII = c20433414qfLIZ.LJII(strLJIIZILJ);
                if (conversationLJII != null && conversationLJII.isSingleChat() && (strLJIL = ConversationExtKt.LJIL(conversationLJII)) != null) {
                    C1737670vD8.LIZ(conversation, strLJIL, view, avatarImageView, null);
                }
            }
        });
        arrayList.add(new C1859500yNd() { // from class: X.0yNc
            @Override // X.C1859500yNd, X.AbstractC1859160yN5
            public final String LIZJ() {
                return "exchange_shoot";
            }

            @Override // X.C1859500yNd
            public final int LJIIIIZZ() {
                return R.drawable.im_ic_change_picture_in_session_list;
            }

            @Override // X.C1859500yNd, X.AbstractC1859160yN5
            public final void LJFF(Conversation conversation, int i) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                C0FSQ.LIZIZ(conversation.getConversationId());
            }

            @Override // X.C1859500yNd
            public final void LJII(Context context, Conversation conversation, AbstractC1859050yMu abstractC1859050yMu) {
                String conversationId;
                Intrinsics.checkNotNullParameter(context, "context");
                if (ImStoryChangeForCameraIconExperiment.LIZ(null) && conversation != null && (conversationId = conversation.getConversationId()) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aweme://im/pic4pic?conversation_id=");
                    sb.append(conversationId);
                    sb.append("&enter_from=");
                    sb.append("message");
                    sb.append("&entrance=cell_shortcut&goto_chat_room=1&from_class=exchange_picture_action");
                    C1726060uuP.LIZJ(StringBuilderCache.release(sb), "top_window", "smart_router");
                }
            }

            @Override // X.C1859500yNd, X.AbstractC1859160yN5
            public final boolean LIZ(AbstractC1859050yMu baseSession, Conversation conversation, int i) {
                HashMap<String, String> mapLJIIIIZZ;
                String str;
                String str2;
                Intrinsics.checkNotNullParameter(baseSession, "baseSession");
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                if (!(baseSession instanceof ChatSession)) {
                    IMLog iMLog = IMLog.LIZ;
                    return false;
                }
                ChatSession chatSession = (ChatSession) baseSession;
                HashMap<String, String> mapLJIIIIZZ2 = chatSession.LJIIIIZZ();
                if ((mapLJIIIIZZ2 != null && (str2 = mapLJIIIIZZ2.get("enter_method")) != null && str2.equals("chat_manage")) || (((mapLJIIIIZZ = chatSession.LJIIIIZZ()) != null && (str = mapLJIIIIZZ.get("enter_method")) != null && str.equals("chat_manage_recommend")) || C0FSQ.LIZ(chatSession.LJJLJLI("ExchangePictureAction")))) {
                    return false;
                }
                Lazy lazy = ImStoryChangeForCameraIconExperiment.LIZ;
                if (!ImStoryChangeForCameraIconExperiment.LIZ(conversation.getConversationId()) || !super.LIZ(baseSession, conversation, i)) {
                    return false;
                }
                return true;
            }

            @Override // X.C1859500yNd, X.AbstractC1859160yN5
            public final void LJI(Context context, AbstractC1859050yMu abstractC1859050yMu, Conversation conversation, AvatarImageView avatarImageView, View view) throws JSONException {
                Intrinsics.checkNotNullParameter(context, "context");
                LJII(context, conversation, abstractC1859050yMu);
            }
        });
        arrayList.add(new C1859500yNd());
        b = arrayList;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.act1.SessionListCellViewManager", "com_ss_android_ugc_aweme_im_sdk_module_session_action_SessionListCellViewManager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionListCellViewManager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C1720800ulv.LIZIZ(this);
    }
}
