package com.ss.android.ugc.aweme.im.business.chat.feature.petai;

import X.C0FF8;
import X.C1709040uSx;
import X.C20553215Nv;
import X.C444470HOg;
import X.C529520Kix;
import X.C529660KjB;
import X.C529970Kjg;
import X.C532290KnQ;
import X.InterfaceC1726040uuN;
import X.InterfaceC530110Kju;
import X.InterfaceC530330KkG;
import Y.AFunctionS445S0100000_12;
import Y.AOSubscribeS31S1000000_8;
import android.os.SystemClock;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigurationCallbacks;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.im.core.core.GlobalMsgObserver;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.exp.PetAIMemorySetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.security.PetAIEncryptUtil;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes5.dex */
public final class PetAIServiceImpl implements InterfaceC530110Kju {
    public static volatile boolean LIZIZ;
    public static final PetAIServiceImpl LIZ = new PetAIServiceImpl();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(182));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(181));

    @Override // X.InterfaceC530110Kju
    public final boolean LIZJ() {
        return C529660KjB.LIZ.LIZ();
    }

    public static MemoryManagerImpl LJII() {
        return (MemoryManagerImpl) LIZLLL.getValue();
    }

    @Override // X.InterfaceC530110Kju
    public final void LJI() {
        LJ("onBootFinished");
        if (!LIZJ()) {
            return;
        }
        final MemoryManagerImpl memoryManagerImplLJII = LJII();
        memoryManagerImplLJII.getClass();
        if (PetAIMemorySetting.LIZIZ()) {
            InterfaceC530330KkG interfaceC530330KkG = new InterfaceC530330KkG() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$listenUserOnlineSync$callback$1
                @Override // X.InterfaceC530330KkG
                public final void eH0(UserActiveFetchScene scene, Set<String> updateKeyList) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    Intrinsics.checkNotNullParameter(updateKeyList, "updateKeyList");
                    Set<String> setKeySet = memoryManagerImplLJII.LJIILL().keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                    if (setKeySet.isEmpty()) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : updateKeyList) {
                        if (setKeySet.contains(obj)) {
                            arrayList.add(obj);
                        }
                    }
                    MemoryManagerImpl memoryManagerImpl = memoryManagerImplLJII;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
                        boolean zLJJ = UserActiveStatusManager.LJJ(str);
                        Pair<Long, Boolean> pair = memoryManagerImpl.LJIILL().get(str);
                        if (pair != null && (!pair.getSecond().booleanValue() || !zLJJ)) {
                            memoryManagerImpl.LJIILL().put(str, Pair.copy$default(pair, null, Boolean.valueOf(zLJJ), 1, null));
                            if (zLJJ) {
                                BuildersKt__Builders_commonKt.launch$default(memoryManagerImpl.LIZIZ, null, null, new MemoryManagerImpl$listenUserOnlineSync$callback$1$onUserActiveStatusUpdate$2$1(memoryManagerImpl, pair, null), 3, null);
                            }
                        }
                    }
                }
            };
            UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
            UserActiveStatusManager.LJJIIJZLJL("petai_memory_manager");
            UserActiveStatusManager.LJJIIJ("petai_memory_manager", interfaceC530330KkG);
        }
        memoryManagerImplLJII.LJIL(0L);
        C532290KnQ.LIZIZ();
        GlobalMsgObserver.a.addObserver((C529970Kjg) memoryManagerImplLJII.LJIIIZ.getValue());
    }

    static {
        C529660KjB c529660KjB = C529660KjB.LIZ;
        long jUptimeMillis = SystemClock.uptimeMillis();
        c529660KjB.LIZIZ("init");
        IMModuleTag iMModuleTag = IMModuleTag.PETAI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("im_fe_flame_ai_pet_elf initConfig, cost=");
        sb.append(SystemClock.uptimeMillis() - jUptimeMillis);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        SettingsManager.getInstance().registerConfigurationCallbacks(new ConfigurationCallbacks() { // from class: X.0Ke1
            @Override // com.bytedance.ies.abmock.ConfigurationCallbacks
            public final void onChanged() {
                Task.callInBackground(new Callable() { // from class: X.0Ke0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        long jUptimeMillis2 = SystemClock.uptimeMillis();
                        C529660KjB.LIZ.LIZIZ("configurationChange");
                        IMModuleTag iMModuleTag2 = IMModuleTag.PETAI;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("im_fe_flame_ai_pet_elf config change,cost=");
                        sb2.append(SystemClock.uptimeMillis() - jUptimeMillis2);
                        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                        return Unit.INSTANCE;
                    }
                });
            }
        });
    }

    @Override // X.InterfaceC530110Kju
    public final boolean LIZ(Message message) {
        if (message == null || !C1709040uSx.LJIILL(message) || !LJFF(Long.valueOf(message.getConversationShortId()))) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC530110Kju
    public final boolean LIZLLL(Conversation conversation) {
        if (conversation == null || !LJFF(Long.valueOf(conversation.getConversationShortId())) || !ConversationExtKt.LJLJLJ(conversation)) {
            return false;
        }
        InterfaceC1726040uuN interfaceC1726040uuNLJIJJLI = C20553215Nv.LIZIZ.LJIJJLI();
        String conversationId = conversation.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        if (!interfaceC1726040uuNLJIJJLI.LIZJ(conversationId, true)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC530110Kju
    public final boolean LJFF(Long l) {
        if (l == null) {
            return false;
        }
        l.longValue();
        if (!C529660KjB.LIZ.LIZ()) {
            return false;
        }
        MemoryStorageHelper memoryStorageHelper = (MemoryStorageHelper) LIZJ.getValue();
        long jLongValue = l.longValue();
        memoryStorageHelper.getClass();
        return memoryStorageHelper.LJIIIZ(String.valueOf(jLongValue), "feature_enable_");
    }

    @Override // X.InterfaceC530110Kju
    public final void LJ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (LIZIZ) {
            return;
        }
        synchronized (this) {
            if (LIZIZ) {
                return;
            }
            if (!C529660KjB.LIZLLL) {
                return;
            }
            LIZIZ = true;
            IMModuleTag iMModuleTag = IMModuleTag.PETAI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryInit.from=");
            sb.append(from);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            LIZ.getClass();
            LJII().LJIJJ();
        }
    }

    @Override // X.InterfaceC530110Kju
    public final byte[] getAiChatContext(Conversation conversation, Message message) {
        boolean z;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(message, "message");
        if (LIZJ() && conversation.isSingleChat() && C1709040uSx.LJIIIZ(message)) {
            MemoryManagerImpl memoryManagerImplLJII = LJII();
            String conversationId = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            long conversationShortId = conversation.getConversationShortId();
            memoryManagerImplLJII.getClass();
            SystemClock.elapsedRealtime();
            C529520Kix c529520KixLJIILIIL = memoryManagerImplLJII.LJIILIIL(conversationShortId, conversationId);
            if (c529520KixLJIILIIL != null) {
                try {
                    String strLJIIJJI = memoryManagerImplLJII.LIZ.LJIIJJI(String.valueOf(conversationShortId));
                    if (strLJIIJJI != null && strLJIIJJI.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        IMLog2.LIZJ(IMModuleTag.PETAI, "getChatContextByteArray " + conversationShortId + ",msgEncryptKey is null");
                        return null;
                    }
                    return PetAIEncryptUtil.LIZJ(strLJIIJJI, C444470HOg.LIZ(GsonUtil.LJIIIZ(c529520KixLJIILIIL)));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.petai.mem.MemoryManagerImpl", "getChatContextByteArray", "java/lang/Exception", ProfileManager.VERSION);
                    IMLog2.LIZJ(IMModuleTag.PETAI, "getChatContextByteArray error,e=" + e.getMessage());
                }
            }
        }
        return null;
    }

    @Override // X.InterfaceC530110Kju
    public final Observable<UrlModel> LIZIZ(String str, final String str2, final String str3) {
        if (str == null) {
            Observable<UrlModel> observableEmpty = Observable.empty();
            Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
            return observableEmpty;
        }
        Observable<UrlModel> observableOnErrorResumeNext = Observable.create(new AOSubscribeS31S1000000_8(str, 0)).onErrorResumeNext(new AFunctionS445S0100000_12((Function1) new Function1<Throwable, ObservableSource<? extends UrlModel>>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIServiceImpl$getPetAIAvatar$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ ObservableSource<? extends UrlModel> invoke(Throwable th) {
                final Throwable e = th;
                Intrinsics.checkNotNullParameter(e, "e");
                final String str4 = str2;
                final String str5 = str3;
                return Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIServiceImpl$getPetAIAvatar$2.1
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(final ObservableEmitter<UrlModel> emitter) {
                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                        if (str4 == null && str5 == null) {
                            PetAIServiceImpl petAIServiceImpl = PetAIServiceImpl.LIZ;
                            Throwable th2 = e;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("uid,secUid is null, pre error is (");
                            sb.append(th2.getMessage());
                            sb.append(')');
                            emitter.onError(new Exception(StringBuilderCache.release(sb)));
                            return;
                        }
                        C0FF8 c0ff8 = new C0FF8();
                        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
                        String str6 = str5;
                        UserRequestParam userRequestParam = c0ff8.LIZ;
                        userRequestParam.LIZIZ = str6;
                        userRequestParam.LIZ = str4;
                        UserRequestParam userRequestParam2 = c0ff8.LIZ;
                        userRequestParam2.LJ = "getPetAIAvatar";
                        final Throwable th3 = e;
                        IMUserRepository.LJIILJJIL(userRequestParam2, new Function1<IMUser, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIServiceImpl.getPetAIAvatar.2.1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(IMUser iMUser) {
                                boolean z;
                                UrlModel displayAvatar;
                                IMUser iMUser2 = iMUser;
                                if (iMUser2 != null && (displayAvatar = iMUser2.getDisplayAvatar()) != null) {
                                    ObservableEmitter<UrlModel> observableEmitter = emitter;
                                    IMLog2.LJIIJ(IMModuleTag.PETAI, "wwwwww getPetAIAvatar get avatar from user", null);
                                    observableEmitter.onNext(displayAvatar);
                                    observableEmitter.onComplete();
                                } else {
                                    PetAIServiceImpl petAIServiceImpl2 = PetAIServiceImpl.LIZ;
                                    ObservableEmitter<UrlModel> observableEmitter2 = emitter;
                                    Throwable th4 = th3;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("getPetAIAvatar no user display Avatar , user is null ");
                                    if (iMUser2 == null) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    sb2.append(z);
                                    sb2.append(", pre error is (");
                                    sb2.append(th4.getMessage());
                                    sb2.append(')');
                                    observableEmitter2.onError(new Exception(StringBuilderCache.release(sb2)));
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }
                });
            }
        }, 14));
        Intrinsics.checkNotNullExpressionValue(observableOnErrorResumeNext, "onErrorResumeNext(...)");
        return observableOnErrorResumeNext;
    }
}
