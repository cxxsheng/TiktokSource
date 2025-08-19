package com.ss.android.ugc.aweme.im.format.rips.topbar;

import X.C12MO;
import X.C1708140uRV;
import X.C1711350uWg;
import X.C1723450uqC;
import X.C1751770vZs;
import X.C3286019d;
import X.C503580JiD;
import X.C969850bEi;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import Y.AConsumerS121S0100000_34;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.im.format.model.Owner;
import com.ss.android.ugc.aweme.im.format.utils.FormatRoomApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.NestedRipsLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public final class FormatSingleChatTopbarLogic extends NestedRipsLogic<C969850bEi> implements JsEventSubscriber {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1708140uRV Companion;
    public String enterFrom;
    public boolean isAnchor;
    public final ReadOnlyProperty playService$delegate;

    private final FormatPlayServiceLogic getPlayService() {
        return (FormatPlayServiceLogic) this.playService$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        EventCenter.unregisterJsEventSubscriber("avatar_status_change", this);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0uRV] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatSingleChatTopbarLogic.class, "playService", "getPlayService()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatPlayServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Object() { // from class: X.0uRV
        };
    }

    private final String getLocalGuideCache() {
        Map<String, String> localExt;
        String str;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(((SessionInfo) getInjectionAware().get(SessionInfo.class, null)).getConversationId());
        if (conversationLJII == null || (localExt = conversationLJII.getLocalExt()) == null || (str = localExt.get("format_avatar_guide_status")) == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        String value;
        InterfaceC1702306eo<String> interfaceC1702306eoFl1;
        super.onCreate();
        C1711350uWg c1711350uWg = getPlayService().e;
        if (c1711350uWg != null && (interfaceC1702306eoFl1 = c1711350uWg.fl1()) != null) {
            value = interfaceC1702306eoFl1.getValue();
        } else {
            value = null;
        }
        this.enterFrom = value;
        EventBusWrapper.register(this);
        EventCenter.registerJsEventSubscriber("avatar_status_change", this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0kyD] */
    private final void getAvatarState() {
        final long userId;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl1;
        FormatRoom value;
        Owner owner;
        C1711350uWg c1711350uWg = getPlayService().e;
        if (c1711350uWg != null && (interfaceC1162704ZyKl1 = c1711350uWg.kl1()) != null && (value = interfaceC1162704ZyKl1.getValue()) != null && (owner = value.getOwner()) != null) {
            userId = owner.getUserId();
        } else {
            userId = 0;
        }
        FormatRoomApi formatRoomApi = C1751770vZs.LIZ;
        final long j = 0;
        final int[] iArr = {3};
        Observable<C12MO<C3286019d>> observableObserveOn = C1751770vZs.LIZ.getAvatarState(new Object(userId, j, iArr) { // from class: X.0kyD
            public final long LIZ;
            public final long LIZIZ;

            @SerializedName("avatar_state_identity")
            public final int[] LIZJ;

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GetAvatarStateRequest(uid=");
                sb.append(this.LIZ);
                sb.append(", cid=");
                sb.append(this.LIZIZ);
                sb.append(", avatarStateIdentity=");
                sb.append(Arrays.toString(this.LIZJ));
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final int hashCode() {
                long j2 = this.LIZ;
                int i = ((int) (j2 ^ (j2 >>> 32))) * 31;
                long j3 = this.LIZIZ;
                return ((i + ((int) ((j3 >>> 32) ^ j3))) * 31) + Arrays.hashCode(this.LIZJ);
            }

            public final boolean equals(Object obj) {
                Class<?> cls;
                if (this == obj) {
                    return true;
                }
                if (obj != null) {
                    cls = obj.getClass();
                } else {
                    cls = null;
                }
                if (!Intrinsics.areEqual(C1344020kyD.class, cls)) {
                    return false;
                }
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.format.model.request.GetAvatarStateRequest");
                C1344020kyD c1344020kyD = (C1344020kyD) obj;
                if (this.LIZ == c1344020kyD.LIZ && this.LIZIZ == c1344020kyD.LIZIZ && Arrays.equals(this.LIZJ, c1344020kyD.LIZJ)) {
                    return true;
                }
                return false;
            }

            {
                Intrinsics.checkNotNullParameter(iArr, "avatarStateIdentity");
                this.LIZ = userId;
                this.LIZIZ = j;
                this.LIZJ = iArr;
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        if (observableObserveOn != null) {
            observableObserveOn.subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 743), 82), new AConsumerS121S0100000_34(AFLambdaS365S0000000_12.get$arr$(378), 82));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatSingleChatTopbarLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.playService$delegate = getInjectionAware().LJIIIZ(this, FormatPlayServiceLogic.class, null);
    }

    public final void saveLocalGuideCache(AvatarStateStatus avatarStateStatus) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(((SessionInfo) getInjectionAware().get(SessionInfo.class, null)).getConversationId());
        if (conversationLJII != null) {
            ConversationExtKt.LLLFZ(conversationLJII, "format_avatar_guide_status", String.valueOf(avatarStateStatus.getCode()), null);
        }
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        XReadableMap params;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        IMModuleTag iMModuleTag = IMModuleTag.FORMAT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceiveJsEvent ");
        sb.append(jsEvent.getEventName());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (Intrinsics.areEqual(jsEvent.getEventName(), "avatar_status_change") && (params = jsEvent.getParams()) != null && (numValueOf = Integer.valueOf(params.getInt("to_status"))) != null && numValueOf.intValue() == 1) {
            setState(AFLambdaS392S0000000_34.get$arr$(228));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.01Jl] */
    public final void updateAvatarState(AvatarStateStatus avatarStateStatus) {
        final long userId;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl1;
        FormatRoom value;
        Owner owner;
        Intrinsics.checkNotNullParameter(avatarStateStatus, "avatarStateStatus");
        C1711350uWg c1711350uWg = getPlayService().e;
        if (c1711350uWg != null && (interfaceC1162704ZyKl1 = c1711350uWg.kl1()) != null && (value = interfaceC1162704ZyKl1.getValue()) != null && (owner = value.getOwner()) != null) {
            userId = owner.getUserId();
        } else {
            userId = 0;
        }
        FormatRoomApi formatRoomApi = C1751770vZs.LIZ;
        final long j = 0;
        final int i = 3;
        final int code = avatarStateStatus.getCode();
        Observable<C12MO<Object>> observableObserveOn = C1751770vZs.LIZ.updateAvatarState(new Object(userId, j, i, code) { // from class: X.01Jl
            public final long LIZ;
            public final long LIZIZ;

            @SerializedName("avatar_state_identity")
            public final int LIZJ;

            @SerializedName("avatar_state_status")
            public final int LIZLLL;

            public final Object[] LIZ() {
                return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C355401Jl) {
                    return CheckNpe.checkEqual(((C355401Jl) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("UpdateAvatarStateRequest:%s,%s,%s,%s", LIZ());
            }

            {
                this.LIZ = userId;
                this.LIZIZ = j;
                this.LIZJ = i;
                this.LIZLLL = code;
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        if (observableObserveOn != null) {
            observableObserveOn.subscribe(new AConsumerS121S0100000_34(new ALambdaS507S0200000_34(this, avatarStateStatus, 96), 82), new AConsumerS121S0100000_34(AFLambdaS365S0000000_12.get$arr$(379), 82));
        }
        setState(AFLambdaS392S0000000_34.get$arr$(229));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSendMsgEvent(C503580JiD event) {
        boolean z;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl1;
        FormatRoom value;
        FormatRoom.FormatUser formatInfo;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl12;
        FormatRoom value2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        Intrinsics.checkNotNullParameter(event, "event");
        C1711350uWg c1711350uWg = getPlayService().e;
        boolean z2 = true;
        boolean zAreEqual = false;
        if (c1711350uWg != null && (interfaceC1162204ZtQl1 = c1711350uWg.ql1()) != null && interfaceC1162204ZtQl1.getValue().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        this.isAnchor = z;
        C1711350uWg c1711350uWg2 = getPlayService().e;
        if (c1711350uWg2 == null || (interfaceC1162704ZyKl12 = c1711350uWg2.kl1()) == null || (value2 = interfaceC1162704ZyKl12.getValue()) == null || value2.getTeamType() != 0) {
            z2 = false;
        }
        C1711350uWg c1711350uWg3 = getPlayService().e;
        if (c1711350uWg3 != null && (interfaceC1162704ZyKl1 = c1711350uWg3.kl1()) != null && (value = interfaceC1162704ZyKl1.getValue()) != null && (formatInfo = value.getFormatInfo()) != null) {
            zAreEqual = Intrinsics.areEqual(formatInfo.isShow(), Boolean.TRUE);
        }
        if (this.isAnchor && z2 && !Intrinsics.areEqual(getLocalGuideCache(), String.valueOf(AvatarStateStatus.FINISHED.getCode())) && !zAreEqual) {
            getAvatarState();
        }
    }
}
