package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.guessUAsk;

import X.C1712750uYw;
import X.C1713130uZY;
import X.C1713150uZa;
import X.C1724780usL;
import X.C1831510xeU;
import X.C1866710yZG;
import X.C387501Vu;
import X.C426101eS;
import X.InterfaceC1734660v8H;
import X.InterfaceC1744050vNQ;
import Y.AConsumerS121S0100000_34;
import Y.AObjectS144S0100000_4;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.guessUAsk.netapi.InputRecommendNet;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.service.model.IMChatExt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public class InputFaqRecommendLogic extends PriorityOptionalLogic<C1713130uZY> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1712750uYw Companion;
    public final String TAG;
    public C426101eS b2cSuggestQuestionResponse;
    public final float canShowBias;
    public final ReadOnlyProperty drawerApi$delegate;
    public final Observer<Boolean> enterPriseMenuObserver;
    public final ReadOnlyProperty inputApi$delegate;
    public final Observer<Integer> inputChannelClickObserver;
    public final ReadOnlyProperty panelApi$delegate;
    public final InputPanelParams params;
    public final Observer<Boolean> privateChatMenuObserver;
    public final SessionInfo sessionInfo;

    @Override // com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalLogic
    public boolean isEnable() {
        return true;
    }

    public final Observer<Boolean> getEnterPriseMenuObserver() {
        return this.enterPriseMenuObserver;
    }

    public final Observer<Integer> getInputChannelClickObserver() {
        return this.inputChannelClickObserver;
    }

    public final InputPanelParams getParams() {
        return this.params;
    }

    public final Observer<Boolean> getPrivateChatMenuObserver() {
        return this.privateChatMenuObserver;
    }

    @Override // com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalLogic
    public String getTAG() {
        return this.TAG;
    }

    private final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final void observePanelChange() {
        getPanelApi().addOnPanelChangeListener(new InterfaceC1734660v8H() { // from class: X.0uZs
            @Override // X.InterfaceC1734660v8H
            public final /* synthetic */ void resetToTextPanel() {
            }

            @Override // X.InterfaceC1734660v8H
            public final void onPanelChange(int i, View view) {
                if (this.a.isShowing()) {
                    this.a.performClose("PanelChange");
                }
            }
        });
    }

    public final InputDrawerApi getDrawerApi() {
        return (InputDrawerApi) this.drawerApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final InputApi getInputApi() {
        return (InputApi) this.inputApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() throws NumberFormatException {
        super.onCreate();
        observeActionBarData();
        observePanelChange();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InputFaqRecommendLogic.class, "inputApi", "getInputApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/old/InputApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InputFaqRecommendLogic.class, "drawerApi", "getDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InputFaqRecommendLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        Companion = new C1712750uYw();
    }

    @Override // com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalLogic
    public boolean isDataValid() {
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.params.LIZ.getChatType()))) {
            if (getRequireState().c.isEmpty()) {
                return false;
            }
        } else {
            if (!(!getRequireState().c.isEmpty())) {
                return false;
            }
            Boolean value = getInputApi().getEnterPriseMenuShowStatus().getValue();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(value, bool) || Intrinsics.areEqual(getInputApi().getImPrivateChatMenuShowStatus().getValue(), bool)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalLogic
    public void onHide() {
        super.onHide();
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.params.LIZ.getChatType()))) {
            getDrawerApi().getInputChannelClickStatus().removeObserver(this.inputChannelClickObserver);
            return;
        }
        getInputApi().getInputChannelClickStatus().removeObserver(this.inputChannelClickObserver);
        getInputApi().getEnterPriseMenuShowStatus().removeObserver(this.enterPriseMenuObserver);
        getInputApi().getImPrivateChatMenuShowStatus().removeObserver(this.privateChatMenuObserver);
    }

    @Override // com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalLogic
    public void onShow() {
        super.onShow();
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.params.LIZ.getChatType()))) {
            getDrawerApi().getInputChannelClickStatus().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), this.inputChannelClickObserver);
            return;
        }
        getInputApi().getInputChannelClickStatus().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), this.inputChannelClickObserver);
        getInputApi().getEnterPriseMenuShowStatus().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), this.enterPriseMenuObserver);
        getInputApi().getImPrivateChatMenuShowStatus().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), this.privateChatMenuObserver);
    }

    private final void observeActionBarData() throws NumberFormatException {
        Long lValueOf;
        long j;
        String str;
        String str2;
        String desc;
        String uid;
        String uid2;
        if (this.sessionInfo == null) {
            return;
        }
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (this.sessionInfo.getAutoFocus() && this.params.LJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getTAG());
            sb.append(" observeActionBarData 自动弹起键盘，不展示");
            IMLog.LIZ(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getTAG());
        sb2.append(" observeActionBarData FromUserId=");
        IMUser singleChatFromUser = this.params.LIZ.getSingleChatFromUser();
        if (singleChatFromUser != null && (uid2 = singleChatFromUser.getUid()) != null) {
            lValueOf = Long.valueOf(Long.parseLong(uid2));
        } else {
            lValueOf = null;
        }
        sb2.append(lValueOf);
        IMLog.LIZ(StringBuilderCache.release(sb2));
        if (this.sessionInfo.getFromHalfScreen()) {
            if (this.sessionInfo.getFloatPageHeightPx() > 0 && this.sessionInfo.getFloatPageHeightPx() < (ScreenUtil.INSTANCE.getScreenHeight() - ScreenUtil.LIZ()) * this.canShowBias) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(getTAG());
                sb3.append(" observeActionBarData 高度小于七分屏，不展示");
                IMLog.LIZ(StringBuilderCache.release(sb3));
                return;
            }
            if (this.sessionInfo.getFloatPageHeightBias() > 0.0f && this.sessionInfo.getFloatPageHeightBias() < this.canShowBias) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(getTAG());
                sb4.append(" observeActionBarData 比例小于七分屏，不展示");
                IMLog.LIZ(StringBuilderCache.release(sb4));
                return;
            }
        }
        InputRecommendNet.LIZ.getClass();
        Object objLIZIZ = C1831510xeU.LIZIZ(InputRecommendNet.class, Constants.LIZ, null);
        Intrinsics.checkNotNullExpressionValue(objLIZIZ, "getApi(...)");
        InputRecommendNet inputRecommendNet = (InputRecommendNet) objLIZIZ;
        IMUser singleChatFromUser2 = this.params.LIZ.getSingleChatFromUser();
        if (singleChatFromUser2 != null && (uid = singleChatFromUser2.getUid()) != null) {
            j = Long.parseLong(uid);
        } else {
            j = 0;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        SessionInfo sessionInfo = this.params.LIZ;
        Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
        SessionInfo sessionInfo2 = this.params.LIZ;
        Intrinsics.checkNotNull(sessionInfo2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
        C1724780usL.LIZIZ(linkedHashMap, (SingleSessionInfo) sessionInfo, sessionInfo2.getSingleChatFromUser(), true, false);
        C1724780usL.LIZ(linkedHashMap, (SingleSessionInfo) this.params.LIZ, 2);
        InterfaceC1744050vNQ aweme = PlatformAbility.LIZIZ.getAweme();
        SessionInfo sessionInfo3 = this.params.LIZ;
        Intrinsics.checkNotNull(sessionInfo3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
        IMChatExt chatExt = ((SingleSessionInfo) sessionInfo3).getChatExt();
        String str3 = "";
        if (chatExt == null || (str = chatExt.objectId) == null) {
            str = "";
        }
        Aweme awemeById = aweme.getAwemeById(str);
        if (awemeById != null && (desc = awemeById.getDesc()) != null) {
            str3 = desc;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(getTAG());
        sb5.append(" observeActionBarData ADTitle=");
        sb5.append(str3);
        sb5.append(", aid = ");
        IMChatExt chatExt2 = ((SingleSessionInfo) this.params.LIZ).getChatExt();
        if (chatExt2 != null) {
            str2 = chatExt2.objectId;
        } else {
            str2 = null;
        }
        sb5.append(str2);
        IMLog.LIZ(StringBuilderCache.release(sb5));
        Disposable disposableSubscribe = inputRecommendNet.getRecommendQuestionList(new C387501Vu(j, linkedHashMap, str3)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 122), 26), new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 123), 26));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        IMExtKt.autoDispose(disposableSubscribe, (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null));
    }

    private final void mobClose(String str) {
        String str2;
        if (Intrinsics.areEqual(str, "CloseBtn")) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        C1866710yZG.LJFF("chat_guess_question_close", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_button", str2)));
    }

    @Override // com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalLogic
    public C1713130uZY copyStateForVisible(C1713150uZa visibleState) {
        Intrinsics.checkNotNullParameter(visibleState, "visibleState");
        return C1713130uZY.LIZ(getRequireState(), visibleState, null, 6);
    }

    public final void sendFaqMessage(String question) {
        Intrinsics.checkNotNullParameter(question, "question");
        C1712750uYw c1712750uYw = Companion;
        String conversationId = this.params.LIZ.getConversationId();
        c1712750uYw.getClass();
        C1712750uYw.LIZIZ(question, conversationId, "bottom_floating_view");
    }

    public final void mobItemClick(String buttonName) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(buttonName, "buttonName");
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("button_name", buttonName);
        C426101eS c426101eS = this.b2cSuggestQuestionResponse;
        if (c426101eS != null) {
            strLIZIZ = c426101eS.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        pairArr[1] = TuplesKt.to("log_extra", strLIZIZ);
        C1866710yZG.LJFF("chat_guess_question_click", MapsKt__MapsKt.mapOf(pairArr));
    }

    public final void mobShow(String buttonName) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(buttonName, "buttonName");
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("button_name", buttonName);
        C426101eS c426101eS = this.b2cSuggestQuestionResponse;
        if (c426101eS != null) {
            strLIZIZ = c426101eS.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        pairArr[1] = TuplesKt.to("log_extra", strLIZIZ);
        C1866710yZG.LJFF("chat_guess_question_show", MapsKt__MapsKt.mapOf(pairArr));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputFaqRecommendLogic(InjectionAware injectionAware) {
        super(injectionAware, true, false);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.TAG = "InputFaqRecommendLogic";
        this.inputApi$delegate = getInjectionAware().LJIIIZ(this, InputApi.class, null);
        this.drawerApi$delegate = getInjectionAware().LJIIIZ(this, InputDrawerApi.class, null);
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.params = (InputPanelParams) getInjectionAware().get(InputPanelParams.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.canShowBias = 0.7f;
        this.inputChannelClickObserver = new AObjectS144S0100000_4(this, 87);
        this.enterPriseMenuObserver = new AObjectS144S0100000_4(this, 86);
        this.privateChatMenuObserver = new AObjectS144S0100000_4(this, 88);
    }

    @Override // com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalLogic
    public void doPerformHide(boolean z, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        super.doPerformHide(z, reason);
        mobClose(reason);
    }
}
