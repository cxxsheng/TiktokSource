package com.ss.android.ugc.aweme.im.business.chat.feature.title.component;

import X.AbstractC1721230umc;
import X.C1720910um6;
import X.C1752640vbH;
import X.InterfaceC1728110uxi;
import X.InterfaceC1738450vEO;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.BasicIconSlotUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.event.ChatRoomEvent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes29.dex */
public final class LeaveChatUI extends BasicIconSlotUI {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty unreadCountApi$delegate;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.BasicIconSlotUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final UnreadCountApi getUnreadCountApi() {
        return (UnreadCountApi) this.unreadCountApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LeaveChatUI.class, "unreadCountApi", "getUnreadCountApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/component/UnreadCountApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public final void doLeaveChat() {
        InterfaceC1738450vEO interfaceC1738450vEO;
        String str;
        String str2;
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        AbstractC1721230umc abstractC1721230umc = (AbstractC1721230umc) getInjectionAware().get(AbstractC1721230umc.class, "title_init_scene");
        if (!abstractC1721230umc.LIZ() && !sessionInfo.getLoadingByFragmentInFullScreen()) {
            ((Activity) getInjectionAware().get(Activity.class, null)).finish();
        } else {
            Object obj = getInjectionAware().get(Fragment.class, null);
            if ((obj instanceof InterfaceC1738450vEO) && (interfaceC1738450vEO = (InterfaceC1738450vEO) obj) != null) {
                interfaceC1738450vEO.w(true);
            }
        }
        C1752640vbH.LIZIZ((Context) getInjectionAware().get(Context.class, null), false);
        ChatRoomEvent chatRoomEvent = new ChatRoomEvent();
        chatRoomEvent.LIZ = "event_closed";
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("refer", "button");
        if (abstractC1721230umc.LIZ()) {
            str = "half";
        } else {
            str = "full";
        }
        pairArr[1] = TuplesKt.to("mode", str);
        pairArr[2] = TuplesKt.to("type", getInjectionAware().get(String.class, "event_type"));
        HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        String str3 = "";
        if (Intrinsics.areEqual(sessionInfo.getEnterFromForMob(), "dy_open_client") || Intrinsics.areEqual(sessionInfo.getEnterFromForMob(), "dy_open")) {
            Map<String, String> logExtras = sessionInfo.getLogExtras();
            if (logExtras == null || (str2 = logExtras.get("client_key")) == null) {
                str2 = "";
            }
            mapHashMapOf.put("client_key", str2);
        }
        chatRoomEvent.LIZIZ = mapHashMapOf;
        String event = chatRoomEvent.getEvent();
        if (event != null) {
            str3 = event;
        }
        IMLog.LIZIZ("ChatRoomEvent", str3);
        EventBusWrapper.post(chatRoomEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LeaveChatUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, R.drawable.im_title_bar_left_back_icon, new C1720910um6(44, 44));
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.unreadCountApi$delegate = getInjectionAware().LJI(this, UnreadCountApi.class, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.component.LeaveChatUI$onViewCreated$2", f = "LeaveChatUI.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.component.LeaveChatUI$onViewCreated$2, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ View $myView;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(View view, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$myView = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LeaveChatUI.this.new AnonymousClass2(this.$myView, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            StateFlow<Integer> unreadCount;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                UnreadCountApi unreadCountApi = LeaveChatUI.this.getUnreadCountApi();
                if (unreadCountApi != null && (unreadCount = unreadCountApi.getUnreadCount()) != null) {
                    final View view = this.$myView;
                    final LeaveChatUI leaveChatUI = LeaveChatUI.this;
                    FlowCollector<? super Integer> flowCollector = new FlowCollector() { // from class: X.05cg
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            String string;
                            int iIntValue = ((Number) obj2).intValue();
                            View view2 = view;
                            Context context = (Context) leaveChatUI.getInjectionAware().get(Context.class, null);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(context.getString(R.string.__res_0x7f1108d8));
                            if (iIntValue > 0) {
                                string = context.getString(R.string.__res_0x7f114272, String.valueOf(iIntValue));
                            } else {
                                string = "";
                            }
                            sb.append(string);
                            C1435805cv.LIZJ(view2, StringBuilderCache.release(sb));
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (unreadCount.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return Unit.INSTANCE;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        myView.setPadding(ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 16), ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 12), ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 4), ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 12));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(myView, new ACListenerS40S0100000_2(this, 2384));
        ExtensionsKt.LIZIZ(this, 0L, new AnonymousClass2(myView, null), 7);
    }
}
