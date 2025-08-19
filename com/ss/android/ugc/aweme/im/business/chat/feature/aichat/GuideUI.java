package com.ss.android.ugc.aweme.im.business.chat.feature.aichat;

import X.C1866710yZG;
import X.C2285108qc;
import X.C558270LoE;
import X.C559630LqQ;
import X.C973990bLO;
import X.InterfaceC1728110uxi;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AIChatStatusServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.ChatWallpaperHelper;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMAbAIChatFoundationSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes29.dex */
public final class GuideUI extends NestedRipsUI<GuideLogic, C973990bLO> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty aiChatStatusServiceLogic$delegate;
    public final ReadOnlyProperty chatRoomRootUIApi$delegate;
    public final SessionInfo sessionInfo;
    public final Lazy wallpaperHelper$delegate;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1a72;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C973990bLO initialState() {
        return new C973990bLO(null);
    }

    private final ChatRoomRootUIApi getChatRoomRootUIApi() {
        return (ChatRoomRootUIApi) this.chatRoomRootUIApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final AIChatStatusServiceLogic getAiChatStatusServiceLogic() {
        return (AIChatStatusServiceLogic) this.aiChatStatusServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final ChatWallpaperHelper getWallpaperHelper() {
        return (ChatWallpaperHelper) this.wallpaperHelper$delegate.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GuideUI.class, "aiChatStatusServiceLogic", "getAiChatStatusServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/msgcell/common/content/root/ai/AIChatStatusServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GuideUI.class, "chatRoomRootUIApi", "getChatRoomRootUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final void startAiMessage(String action_type) {
        Intrinsics.checkNotNullParameter(action_type, "action_type");
        String singleChatFromUserId = this.sessionInfo.getSingleChatFromUserId();
        if (singleChatFromUserId == null) {
            singleChatFromUserId = "";
        }
        startAiMessage("ai_role", singleChatFromUserId, this.sessionInfo.getConversationId(), action_type);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuideUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.aiChatStatusServiceLogic$delegate = getInjectionAware().LJI(this, AIChatStatusServiceLogic.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.chatRoomRootUIApi$delegate = getInjectionAware().LJI(this, ChatRoomRootUIApi.class, null);
        this.wallpaperHelper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 175));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        MutableLiveData<Integer> mutableLiveDataLJIIZILJ;
        LiveData<C558270LoE> chatBgChange;
        MutableLiveData<Integer> mutableLiveDataLJIIZILJ2;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        DuxButton duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.ccm);
        if (duxButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS42S0100000_4(this, 304));
        }
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.aichat.GuideUI.onViewCreated.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C973990bLO) obj).a;
            }
        }).observe(getLifecycleOwner(), new C2285108qc(new ALambdaS475S0200000_2(duxButton, myView, 30)));
        String strLIZIZ = IMAbAIChatFoundationSetting.LIZJ().LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = myView.getContext().getString(R.string.__res_0x7f113b15);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getString(...)");
        }
        duxButton.setText(strLIZIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("acsss ");
        AIChatStatusServiceLogic aiChatStatusServiceLogic = getAiChatStatusServiceLogic();
        if (aiChatStatusServiceLogic != null) {
            mutableLiveDataLJIIZILJ = aiChatStatusServiceLogic.LJIIZILJ();
        } else {
            mutableLiveDataLJIIZILJ = null;
        }
        sb.append(mutableLiveDataLJIIZILJ);
        IMLog.LIZ(StringBuilderCache.release(sb));
        AIChatStatusServiceLogic aiChatStatusServiceLogic2 = getAiChatStatusServiceLogic();
        if (aiChatStatusServiceLogic2 != null && (mutableLiveDataLJIIZILJ2 = aiChatStatusServiceLogic2.LJIIZILJ()) != null) {
            mutableLiveDataLJIIZILJ2.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2285108qc(new ALambdaS507S0200000_34(myView, this, 16)));
        }
        ChatRoomRootUIApi chatRoomRootUIApi = getChatRoomRootUIApi();
        if (chatRoomRootUIApi != null && (chatBgChange = chatRoomRootUIApi.getChatBgChange()) != null) {
            chatBgChange.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2285108qc(new ALambdaS507S0200000_34(this, myView, 17)));
        }
        startAiMessage("show");
    }

    public final void handleGuideText(final DuxTextView duxTextView, String str, String str2) {
        boolean zLIZLLL;
        try {
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, "$0$", 0, false, 6, (Object) null);
            String strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "$0$", str2, false, 4, (Object) null);
            int length = str2.length() + iIndexOf$default;
            SpannableString spannableString = new SpannableString(strReplace$default);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0uT3
                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ChatWallpaperHelper wallpaperHelper = this.a.getWallpaperHelper();
                    if (wallpaperHelper != null && wallpaperHelper.LIZLLL()) {
                        ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.__res_0x7f060e9d));
                    } else {
                        ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.__res_0x7f0601f2));
                    }
                    ds.setUnderlineText(false);
                }

                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    String strLIZJ;
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    if (ConversationExtKt.LJZL(this.a.sessionInfo)) {
                        strLIZJ = IMAbAIChatFoundationSetting.LIZJ().LJII();
                        if (strLIZJ == null) {
                            strLIZJ = "aweme://lynxview/?enable_prefetch=1&enable_canvas=1&enable_canvas_optimize=1&url=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Femotion_care_fe%2Femotion_care_fe%2Fpages%2Fxiaoan-psychological-area%2Fmood-agreement%2Ftemplate%2Ftemplate.js&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Femotion_care_fe%2Femotion_care_fe%2Fpages%2Fxiaoan-psychological-area%2Fmood-agreement%2Ftemplate%2Ftemplate.js&channel=emotion_care_fe&bundle=/pages/xiaoan-psychological-area/mood-agreement/template/template.js&hide_nav_bar=true&should_full_screen=1&use_gecko_first=1";
                        }
                    } else {
                        strLIZJ = IMAbAIChatFoundationSetting.LIZJ().LIZJ();
                        if (strLIZJ == null) {
                            strLIZJ = "aweme://webview?url=https://lf9-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/im/ai-chat.html";
                        }
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("guideUI  go to web ");
                    sb.append(strLIZJ);
                    IMLog.i(StringBuilderCache.release(sb));
                    C1726060uuP.LIZIZ(strLIZJ, "ai_protocol_page");
                }
            }, iIndexOf$default, length, 33);
            duxTextView.setText(spannableString);
            duxTextView.setMovementMethod(LinkMovementMethod.getInstance());
            Context context = (Context) getInjectionAware().get(Context.class, null);
            ChatWallpaperHelper wallpaperHelper = getWallpaperHelper();
            if (wallpaperHelper != null) {
                zLIZLLL = wallpaperHelper.LIZLLL();
            } else {
                zLIZLLL = false;
            }
            MessageViewHelper.LIZJ(duxTextView, context, zLIZLLL, R.color.__res_0x7f060198);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.aic17.gui14", "hgute", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            C559630LqQ.LJFF(message, false, false, false, 14);
        }
    }

    public final void startAiMessage(String chat_type, String to_user_id, String conversation_id, String action_type) {
        Intrinsics.checkNotNullParameter(chat_type, "chat_type");
        Intrinsics.checkNotNullParameter(to_user_id, "to_user_id");
        Intrinsics.checkNotNullParameter(conversation_id, "conversation_id");
        Intrinsics.checkNotNullParameter(action_type, "action_type");
        C1866710yZG.LJFF("start_ai_message", MapsKt__MapsKt.mapOf(TuplesKt.to("chat_type", chat_type), TuplesKt.to("to_user_id", to_user_id), TuplesKt.to("conversation_id", conversation_id), TuplesKt.to("action_type", action_type)));
    }
}
