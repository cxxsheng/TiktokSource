package com.ss.android.ugc.aweme.im.format.chatroom;

import X.C1707860uR3;
import X.C1708040uRL;
import X.C1711350uWg;
import X.C1723450uqC;
import X.C21041086a;
import X.C800110VKc;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import X.InterfaceC1708010uRI;
import X.InterfaceC1728110uxi;
import Y.AConsumerS106S0100000_19;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.abtest.AbImDeepSeekModeExp;
import com.ss.android.ugc.aweme.im.abtest.AbImDeepSeekSwitchExp;
import com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.formatengine.FormatEngineServiceLogic;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.im.format.model.Owner;
import com.ss.android.ugc.aweme.im.sdk.chat.FormatChatInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public final class FormatPlayServiceLogic extends RipsServiceLogic implements InterfaceC1708010uRI {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final SessionInfo c;
    public final IMUser d;
    public C1711350uWg e;
    public final MutableLiveData<C1707860uR3> f;
    public final ReadOnlyProperty g;
    public final ReadOnlyProperty h;
    public boolean i;
    public final CompositeDisposable j;
    public final MutableLiveData<Boolean> k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f10590m;
    public boolean n;

    public final FormatEngineServiceLogic LJIJ() {
        return (FormatEngineServiceLogic) this.g.getValue(this, o[0]);
    }

    @Override // X.InterfaceC1708010uRI
    public final void LIZ() {
        RipsChatRoomFragment ripsChatRoomFragment;
        Object obj = getInjectionAware().get(Fragment.class, null);
        if ((obj instanceof RipsChatRoomFragment) && (ripsChatRoomFragment = (RipsChatRoomFragment) obj) != null) {
            ripsChatRoomFragment.w(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        if (this.n) {
            PlatformAbility.LIZIZ.getSearch().LIZ(false);
        }
        EventBusWrapper.unregister(this);
        this.j.clear();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatPlayServiceLogic.class, "formatEngineServiceLogic", "getFormatEngineServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/formatengine/FormatEngineServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatPlayServiceLogic.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        o = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x053a A[Catch: all -> 0x0562, TryCatch #2 {all -> 0x0562, blocks: (B:69:0x043d, B:75:0x044a, B:78:0x0455, B:79:0x0458, B:81:0x0468, B:84:0x0484, B:85:0x048e, B:87:0x0494, B:90:0x049d, B:93:0x04aa, B:97:0x04b7, B:98:0x04c0, B:100:0x04c8, B:103:0x04cf, B:105:0x04dd, B:104:0x04d9, B:96:0x04b2, B:106:0x0530, B:108:0x053a, B:109:0x055c), top: B:189:0x043d }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0603  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x065c A[Catch: all -> 0x0670, LOOP:0: B:152:0x0656->B:154:0x065c, LOOP_END, TryCatch #0 {all -> 0x0670, blocks: (B:151:0x0648, B:152:0x0656, B:154:0x065c, B:155:0x066a), top: B:185:0x0648 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x06b0  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x06e2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x044a A[Catch: all -> 0x0562, TRY_ENTER, TryCatch #2 {all -> 0x0562, blocks: (B:69:0x043d, B:75:0x044a, B:78:0x0455, B:79:0x0458, B:81:0x0468, B:84:0x0484, B:85:0x048e, B:87:0x0494, B:90:0x049d, B:93:0x04aa, B:97:0x04b7, B:98:0x04c0, B:100:0x04c8, B:103:0x04cf, B:105:0x04dd, B:104:0x04d9, B:96:0x04b2, B:106:0x0530, B:108:0x053a, B:109:0x055c), top: B:189:0x043d }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0468 A[Catch: all -> 0x0562, TryCatch #2 {all -> 0x0562, blocks: (B:69:0x043d, B:75:0x044a, B:78:0x0455, B:79:0x0458, B:81:0x0468, B:84:0x0484, B:85:0x048e, B:87:0x0494, B:90:0x049d, B:93:0x04aa, B:97:0x04b7, B:98:0x04c0, B:100:0x04c8, B:103:0x04cf, B:105:0x04dd, B:104:0x04d9, B:96:0x04b2, B:106:0x0530, B:108:0x053a, B:109:0x055c), top: B:189:0x043d }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0494 A[Catch: all -> 0x0562, TryCatch #2 {all -> 0x0562, blocks: (B:69:0x043d, B:75:0x044a, B:78:0x0455, B:79:0x0458, B:81:0x0468, B:84:0x0484, B:85:0x048e, B:87:0x0494, B:90:0x049d, B:93:0x04aa, B:97:0x04b7, B:98:0x04c0, B:100:0x04c8, B:103:0x04cf, B:105:0x04dd, B:104:0x04d9, B:96:0x04b2, B:106:0x0530, B:108:0x053a, B:109:0x055c), top: B:189:0x043d }] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v8 */
    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 1779
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic.onCreate():void");
    }

    public final void LJIILLIIL(Observer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.k.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), observer);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatPlayServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.d = (IMUser) getInjectionAware().get(IMUser.class, "mine");
        this.f = new MutableLiveData<>();
        this.g = getInjectionAware().LJIIIZ(this, FormatEngineServiceLogic.class, null);
        this.h = getInjectionAware().LJI(this, ConversationInfoServiceLogic.class, null);
        this.j = new CompositeDisposable();
        this.k = new MutableLiveData<>(Boolean.FALSE);
        this.l = "";
        this.f10590m = "";
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onRefreshAIExtEvent(C21041086a event) {
        InterfaceC1162704Zy<Map<String, String>> interfaceC1162704ZyDl1;
        Map<String, String> value;
        SingleSessionInfo singleSessionInfo;
        Object value2;
        Intrinsics.checkNotNullParameter(event, "event");
        C1711350uWg c1711350uWg = this.e;
        if (c1711350uWg != null && (interfaceC1162704ZyDl1 = c1711350uWg.dl1()) != null && (value = interfaceC1162704ZyDl1.getValue()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(value);
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.c.getConversationId());
            if (conversationLJII != null) {
                Map<String, String> ext = conversationLJII.getExt();
                if (ext == null || (value2 = ext.get("a:ai_ds_switch")) == null) {
                    value2 = AbImDeepSeekSwitchExp.LIZ.getValue();
                }
                if (Intrinsics.areEqual(value2, ProfileManager.VERSION) && ((Boolean) AbImDeepSeekModeExp.LIZ.getValue()).booleanValue()) {
                    linkedHashMap.put("model_name", "deepseek");
                }
            }
            SessionInfo sessionInfo = this.c;
            if ((sessionInfo instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo) != null) {
                singleSessionInfo.setAiChatExt(FormatExtensionKtKt.toJSONString(linkedHashMap));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        if (r8.getConversationShortId() <= 0) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(long r11) {
        /*
            r10 = this;
            X.14qf r1 = X.C1723450uqC.LIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r10.c
            java.lang.String r0 = r0.getConversationId()
            com.bytedance.im.core.model.Conversation r8 = r1.LJII(r0)
            r2 = 0
            if (r8 == 0) goto L68
            long r0 = r8.getConversationShortId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L19:
            r7 = 1
            if (r0 == 0) goto L66
            r0 = 1
        L1d:
            r3 = 0
            if (r0 == 0) goto L2b
            if (r8 == 0) goto L64
            long r5 = r8.getConversationShortId()
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 > 0) goto L6a
        L2b:
            if (r8 == 0) goto L64
            java.lang.String r0 = r8.getConversationId()
        L31:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 != 0) goto L6a
            kotlin.properties.ReadOnlyProperty r1 = r10.h
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic.o
            r0 = r0[r7]
            java.lang.Object r0 = r1.getValue(r10, r0)
            com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic r0 = (com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic) r0
            if (r0 == 0) goto L63
            androidx.lifecycle.MutableLiveData<X.0uVK> r3 = r0.h
            if (r3 == 0) goto L63
            com.ss.android.ugc.aweme.rips.InjectionAware r1 = r10.getInjectionAware()
            java.lang.Class<androidx.lifecycle.LifecycleOwner> r0 = androidx.lifecycle.LifecycleOwner.class
            java.lang.Object r2 = r1.get(r0, r2)
            androidx.lifecycle.LifecycleOwner r2 = (androidx.lifecycle.LifecycleOwner) r2
            kotlin.jvm.internal.ALambdaS59S0100100_34 r1 = new kotlin.jvm.internal.ALambdaS59S0100100_34
            r0 = 4
            r1.<init>(r10, r11, r0)
            X.0K1H r0 = new X.0K1H
            r0.<init>(r1)
            r3.observe(r2, r0)
        L63:
            return
        L64:
            r0 = r2
            goto L31
        L66:
            r0 = 0
            goto L1d
        L68:
            r0 = r2
            goto L19
        L6a:
            r10.i = r7
            X.0uRU r1 = new X.0uRU
            r1.<init>()
            android.content.Context r5 = X.C1740710vI2.LIZJ()
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r1.LIZIZ = r5
            r1.LIZ = r11
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = r10.d
            java.lang.String r0 = r0.getUid()
            if (r0 == 0) goto L8f
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)
            if (r0 == 0) goto L8f
            r0.longValue()
        L8f:
            if (r8 == 0) goto L95
            long r3 = r8.getConversationShortId()
        L95:
            r1.LIZJ = r3
            if (r8 == 0) goto L9f
            java.lang.String r9 = r8.getConversationId()
            if (r9 != 0) goto La1
        L9f:
            java.lang.String r9 = ""
        La1:
            X.0uRL r3 = new X.0uRL
            android.content.Context r4 = r1.LIZIZ
            long r5 = r1.LIZ
            long r7 = r1.LIZJ
            r3.<init>(r4, r5, r7, r9)
            com.ss.android.ugc.aweme.im.format.chatroom.formatengine.FormatEngineServiceLogic r1 = r10.LJIJ()
            X.0uWg r0 = r10.e
            r1.LJIIZILJ(r3, r0)
            com.ss.android.ugc.aweme.im.format.chatroom.formatengine.FormatEngineServiceLogic r0 = r10.LJIJ()
            r0.LJIILLIIL(r10)
            com.ss.android.ugc.aweme.im.format.chatroom.formatengine.FormatEngineServiceLogic r0 = r10.LJIJ()
            X.0uRH r1 = r0.e
            java.lang.Class<com.ss.android.ugc.aweme.im.format.chatroom.formatengine.task.EnterFormatTask> r0 = com.ss.android.ugc.aweme.im.format.chatroom.formatengine.task.EnterFormatTask.class
            r1.LIZ(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic.LJIIZILJ(long):void");
    }

    @Override // X.InterfaceC1708010uRI
    public final void LJII(FormatRoom room) {
        C1711350uWg c1711350uWg;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        Long lValueOf;
        FormatRoom value;
        String jSONString;
        InterfaceC1162704Zy<Map<String, String>> interfaceC1162704ZyDl1;
        Map<String, String> value2;
        Long lValueOf2;
        Long lValueOf3;
        SingleSessionInfo singleSessionInfo;
        String blockFormatPost;
        String value3;
        InterfaceC1702306eo<String> interfaceC1702306eoFl1;
        FormatRoom.Extra extra;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl1;
        SingleSessionInfo singleSessionInfo2;
        Long value4;
        InterfaceC1702306eo<Long> interfaceC1702306eoJl1;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl12;
        FormatRoom value5;
        Owner owner;
        CompositeDisposable compositeDisposable;
        Owner owner2;
        Intrinsics.checkNotNullParameter(room, "room");
        C1708040uRL c1708040uRL = LJIJ().c;
        if (c1708040uRL != null) {
            c1708040uRL.LJ = room;
        }
        if ((StringExtKt.isNotNullOrEmpty(this.d.getUid()) || ((owner2 = room.getOwner()) != null && owner2.getUserId() > 0)) && (c1711350uWg = this.e) != null && (interfaceC1162204ZtQl1 = c1711350uWg.ql1()) != null) {
            String uid = this.d.getUid();
            Owner owner3 = room.getOwner();
            if (owner3 != null) {
                lValueOf = Long.valueOf(owner3.getUserId());
            } else {
                lValueOf = null;
            }
            interfaceC1162204ZtQl1.setValue(Boolean.valueOf(Intrinsics.areEqual(uid, String.valueOf(lValueOf))));
        }
        Disposable disposableSubscribe = Observable.timer(10L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS918S0100000_34(this, 706), 158));
        C1708040uRL c1708040uRL2 = LJIJ().c;
        if (c1708040uRL2 != null && (compositeDisposable = (CompositeDisposable) c1708040uRL2.LJFF.getValue()) != null) {
            compositeDisposable.add(disposableSubscribe);
        }
        this.f.postValue(new C1707860uR3(room));
        SessionInfo sessionInfo = this.c;
        if ((sessionInfo instanceof SingleSessionInfo) && (singleSessionInfo2 = (SingleSessionInfo) sessionInfo) != null) {
            C1711350uWg c1711350uWg2 = this.e;
            if (c1711350uWg2 != null && (interfaceC1162704ZyKl12 = c1711350uWg2.kl1()) != null && (value5 = interfaceC1162704ZyKl12.getValue()) != null && (owner = value5.getOwner()) != null) {
                value4 = Long.valueOf(owner.getUserId());
            } else {
                C1711350uWg c1711350uWg3 = this.e;
                if (c1711350uWg3 != null && (interfaceC1702306eoJl1 = c1711350uWg3.jl1()) != null) {
                    value4 = interfaceC1702306eoJl1.getValue();
                } else {
                    value4 = null;
                }
            }
            singleSessionInfo2.setAvatarUid(value4);
        }
        C1711350uWg c1711350uWg4 = this.e;
        if (c1711350uWg4 != null && (interfaceC1162704ZyKl1 = c1711350uWg4.kl1()) != null) {
            value = interfaceC1162704ZyKl1.getValue();
        } else {
            value = null;
        }
        SessionInfo sessionInfo2 = this.c;
        if ((sessionInfo2 instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo2) != null) {
            FormatChatInfo formatChatInfo = new FormatChatInfo();
            if (value != null && (extra = value.getExtra()) != null) {
                blockFormatPost = extra.getBlockFormatPost();
            } else {
                blockFormatPost = null;
            }
            formatChatInfo.setBlockFormatPost(Intrinsics.areEqual(blockFormatPost, ProfileManager.VERSION));
            C1711350uWg c1711350uWg5 = this.e;
            if (c1711350uWg5 == null || (interfaceC1702306eoFl1 = c1711350uWg5.fl1()) == null || (value3 = interfaceC1702306eoFl1.getValue()) == null) {
                value3 = "";
            }
            formatChatInfo.setFormatEnterFrom(value3);
            singleSessionInfo.setFormatRoomInfo(formatChatInfo);
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.c.getConversationId());
        if (conversationLJII != null) {
            Map<String, String> localExt = conversationLJII.getLocalExt();
            if (localExt != null) {
                FormatRoom.FormatUser formatInfo = room.getFormatInfo();
                if (formatInfo != null) {
                    lValueOf3 = Long.valueOf(formatInfo.getFormatId());
                } else {
                    lValueOf3 = null;
                }
                localExt.put("format_id", String.valueOf(lValueOf3));
            }
            Map<String, String> localExt2 = conversationLJII.getLocalExt();
            if (localExt2 != null) {
                Owner owner4 = room.getOwner();
                if (owner4 != null) {
                    lValueOf2 = Long.valueOf(owner4.getUserId());
                } else {
                    lValueOf2 = null;
                }
                localExt2.put("format_owner_id", String.valueOf(lValueOf2));
            }
            C1711350uWg c1711350uWg6 = this.e;
            if (c1711350uWg6 != null && (interfaceC1162704ZyDl1 = c1711350uWg6.dl1()) != null && (value2 = interfaceC1162704ZyDl1.getValue()) != null) {
                jSONString = FormatExtensionKtKt.toJSONString(value2);
            } else {
                jSONString = null;
            }
            ConversationExtKt.LLLFZ(conversationLJII, "format_chat_ai_ext", jSONString, null);
            Map<String, String> localExt3 = conversationLJII.getLocalExt();
            if (localExt3 != null) {
                localExt3.put("format_is_assistant", C800110VKc.LIZIZ(room.isAssistant()));
            }
        }
    }
}
