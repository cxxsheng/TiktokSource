package com.ss.android.ugc.aweme.im.incentive_chat.impl;

import X.AbstractC1846180y29;
import X.AbstractC1855290yGq;
import X.C0FQE;
import X.C0FRT;
import X.C0K4F;
import X.C0KWV;
import X.C1723450uqC;
import X.C1731290v2q;
import X.C1737530vCu;
import X.C1740710vI2;
import X.C1748690vUu;
import X.C1750870vYQ;
import X.C1754620veT;
import X.C1838840xqJ;
import X.C1846170y28;
import X.C1846190y2A;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C1854690yFs;
import X.C1855030yGQ;
import X.C1855040yGR;
import X.C1855050yGS;
import X.C1855090yGW;
import X.C1855110yGY;
import X.C1855120yGZ;
import X.C1855160yGd;
import X.C1855170yGe;
import X.C1855180yGf;
import X.C1855210yGi;
import X.C1855220yGj;
import X.C1855240yGl;
import X.C1855250yGm;
import X.C1855270yGo;
import X.C1855330yGu;
import X.C1855340yGv;
import X.C1855350yGw;
import X.C1855360yGx;
import X.C1855370yGy;
import X.C1855390yH0;
import X.C1855400yH1;
import X.C1855560yHH;
import X.C1855640yHP;
import X.C1855750yHa;
import X.C1855820yHh;
import X.C1855920yHr;
import X.C404380Fmb;
import X.C504201r3;
import X.C504930JkO;
import X.C504950JkQ;
import X.C519300KIb;
import X.C522410KUa;
import X.C536801wJ;
import X.C568800MCl;
import X.C778910UaE;
import X.InterfaceC1094950eUU;
import X.InterfaceC1743910vNC;
import X.InterfaceC1854770yG0;
import X.InterfaceC1854960yGJ;
import X.InterfaceC1866720yZH;
import X.RunnableC1728000uxX;
import Y.AConsumerS123S0100000_36;
import android.util.LruCache;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.MessageType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.incentive_chat.api.services.ActivityType;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IMIncentiveRouteSettings;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatByteSyncPreInitSetting;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatEntranceSetting;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatPushExp;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatPushTypeExp;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.group.repo.IncentiveChatCircleGroupManager;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.network.IncentiveChatColdStartManager;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.settings.IncentiveChatDebugSettings;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.settings.IncentiveChatLiveDataOptimizeSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IncentiveContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.IndicatorInfo;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.RelationIdentity;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.IMGrowthAsyncExtKt;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS44S0200100_36;
import kotlin.jvm.internal.ALambdaS60S0100100_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class IncentiveChatModelImpl implements InterfaceC1743910vNC, InterfaceC1854960yGJ, InterfaceC1854770yG0 {
    public String LIZ;
    public C1854690yFs LIZLLL;
    public String LJ;
    public List<C536801wJ> LJIIL;
    public boolean LJIILL;
    public String LJIILLIIL;
    public C1855920yHr LJIIZILJ;
    public List<String> LJIJ;
    public C1855390yH0 LJJII;
    public C1855250yGm LJJIII;
    public final MutableLiveData LJJIIJ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(388));
    public final MutableLiveData<String> LIZJ = new MutableLiveData<>();
    public final MutableLiveData<C1855750yHa> LJFF = new MutableLiveData<>(null);
    public final MutableLiveData<C1855750yHa> LJI = new MutableLiveData<>(null);
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(213));
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(212));
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(389));
    public final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(563));
    public final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(216));
    public final ConcurrentHashMap<String, MutableLiveData<ChatRelation>> LJIILIIL = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, MutableLiveData<ChatRelation>> LJIILJJIL = new ConcurrentHashMap<>();
    public final LruCache<String, Long> LJIJI = new LruCache<>(50);
    public final Lazy LJIJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(219));
    public final Lazy LJIJJLI = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(217));
    public final Lazy LJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(218));
    public final Lazy LJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(214));
    public final Lazy LJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(215));
    public final boolean LJJIFFI = IncentiveChatEntranceSetting.LIZJ();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class InstructionFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ InstructionFrom[] $VALUES;
        public static final InstructionFrom CommandMessage;
        public static final InstructionFrom InfoOther;
        public final String from;

        public static EnumEntries<InstructionFrom> getEntries() {
            return $ENTRIES;
        }

        public final String getFrom() {
            return this.from;
        }

        public static InstructionFrom[] values() {
            return (InstructionFrom[]) $VALUES.clone();
        }

        static {
            InstructionFrom instructionFrom = new InstructionFrom("InfoOther", 0, "info_other");
            InfoOther = instructionFrom;
            InstructionFrom instructionFrom2 = new InstructionFrom("CommandMessage", 1, "command_message");
            CommandMessage = instructionFrom2;
            InstructionFrom[] instructionFromArr = {instructionFrom, instructionFrom2};
            $VALUES = instructionFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(instructionFromArr);
        }

        public static InstructionFrom valueOf(String str) {
            return (InstructionFrom) Enum.valueOf(InstructionFrom.class, str);
        }

        public InstructionFrom(String str, int i, String str2) {
            this.from = str2;
        }
    }

    @Override // X.InterfaceC1854770yG0
    public final boolean LIZIZ() {
        return this.LJIILL;
    }

    @Override // X.InterfaceC1854960yGJ
    public final MutableLiveData<String> LJIIIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1854960yGJ
    public final C1855920yHr LJIILLIIL() {
        return this.LJIIZILJ;
    }

    @Override // X.InterfaceC1854770yG0
    public final boolean LJIIZILJ() {
        return this.LJJIFFI;
    }

    @Override // X.InterfaceC1854960yGJ
    public final MutableLiveData LJJIII() {
        return this.LJJIIJ;
    }

    @Override // X.InterfaceC1854960yGJ
    public final List<C536801wJ> getTaskList() {
        return this.LJIIL;
    }

    @Override // X.InterfaceC1854960yGJ
    public final C1854690yFs getUIConfig() {
        return this.LIZLLL;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes5.dex */
    public static final class Source {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Source[] $VALUES;
        public static final Source ByteSync;
        public static final Source CommandMessage;
        public static final Source P2P;

        public static EnumEntries<Source> getEntries() {
            return $ENTRIES;
        }

        public static Source[] values() {
            return (Source[]) $VALUES.clone();
        }

        static {
            Source source = new Source("ByteSync", 0);
            ByteSync = source;
            Source source2 = new Source("CommandMessage", 1);
            CommandMessage = source2;
            Source source3 = new Source("P2P", 2);
            P2P = source3;
            Source[] sourceArr = {source, source2, source3};
            $VALUES = sourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sourceArr);
        }

        public static Source valueOf(String str) {
            return (Source) Enum.valueOf(Source.class, str);
        }

        public Source(String str, int i) {
        }
    }

    public static void LJJLIIIJLJLI() {
        ((Number) IncentiveChatDebugSettings.LIZ.getValue()).intValue();
    }

    @Override // X.InterfaceC1854960yGJ
    public final MutableLiveData LIZJ() {
        return (MutableLiveData) this.LJIIIZ.getValue();
    }

    @Override // X.InterfaceC1854960yGJ
    public final MutableLiveData LJ() {
        return (MutableLiveData) this.LJIIIIZZ.getValue();
    }

    @Override // X.InterfaceC1854960yGJ
    public final MutableLiveData LJJIIJZLJL() {
        return (MutableLiveData) this.LJII.getValue();
    }

    @Override // X.InterfaceC1854960yGJ
    public final MutableLiveData LJJIJIIJIL() {
        return (MutableLiveData) this.LJIIJJI.getValue();
    }

    public final MutableLiveData<C1750870vYQ> LJJJIL() {
        return (MutableLiveData) this.LIZIZ.getValue();
    }

    public final C519300KIb LJJJJJ() {
        return (C519300KIb) this.LJIJJ.getValue();
    }

    @Override // X.InterfaceC1854770yG0
    public final boolean LJJIJIIJI() {
        C1855390yH0 c1855390yH0 = this.LJJII;
        if (c1855390yH0 != null) {
            return Intrinsics.areEqual(c1855390yH0.LIZ(), Boolean.TRUE);
        }
        return false;
    }

    public final C1855180yGf LJJJJ() {
        C1750870vYQ value = LJJJIL().getValue();
        if (value != null) {
            return value.LJFF;
        }
        return null;
    }

    public final C1855180yGf LJJJJI() {
        C1750870vYQ value = LJJJIL().getValue();
        if (value != null) {
            return value.LJ;
        }
        return null;
    }

    @Override // X.InterfaceC1854960yGJ
    public final AbstractC1855290yGq LIZ() {
        final String str = this.LJIILLIIL;
        C1855350yGw c1855350yGw = new AbstractC1855290yGq() { // from class: X.0yGw
        };
        if (!Intrinsics.areEqual(str, "non_c_account")) {
            C1855340yGv c1855340yGv = new AbstractC1855290yGq() { // from class: X.0yGv
            };
            if (!Intrinsics.areEqual(str, "reverse_group")) {
                C1855360yGx c1855360yGx = new AbstractC1855290yGq() { // from class: X.0yGx
                };
                if (!Intrinsics.areEqual(str, "overseas_ip")) {
                    C1855330yGu c1855330yGu = new AbstractC1855290yGq() { // from class: X.0yGu
                    };
                    if (!Intrinsics.areEqual(str, "low_version")) {
                        if (str != null) {
                            return new AbstractC1855290yGq(str) { // from class: X.0yGt
                                public final String LIZJ;

                                @Override // X.AbstractC1855290yGq
                                public final String LIZ() {
                                    return this.LIZJ;
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(str);
                                    Intrinsics.checkNotNullParameter(str, "reason");
                                    this.LIZJ = str;
                                }
                            };
                        }
                        final String str2 = "other_reason";
                        return new AbstractC1855290yGq(str2) { // from class: X.0yGt
                            public final String LIZJ;

                            @Override // X.AbstractC1855290yGq
                            public final String LIZ() {
                                return this.LIZJ;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(str2);
                                Intrinsics.checkNotNullParameter(str2, "reason");
                                this.LIZJ = str2;
                            }
                        };
                    }
                    return c1855330yGu;
                }
                return c1855360yGx;
            }
            return c1855340yGv;
        }
        return c1855350yGw;
    }

    public IncentiveChatModelImpl() {
        JsEventSubscriber jsEventSubscriber = new JsEventSubscriber() { // from class: com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$privateFrontStateSubscriber$1
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(final Js2NativeEvent jsEvent) {
                String string;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    string = params.getString("type");
                } else {
                    string = null;
                }
                if (Intrinsics.areEqual(string, "approve") || Intrinsics.areEqual(string, "cancel")) {
                    Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0yHL
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.reactivex.SingleOnSubscribe
                        public final void subscribe(SingleEmitter<C1854740yFx> emitter) {
                            String string2;
                            Intrinsics.checkNotNullParameter(emitter, "emitter");
                            XReadableMap params2 = jsEvent.getParams();
                            if (params2 != null) {
                                string2 = params2.getString("data");
                            } else {
                                string2 = null;
                            }
                            Object objLJII = GsonUtil.LJII(C1854740yFx.class, string2);
                            if (objLJII != null) {
                                emitter.onSuccess(objLJII);
                            }
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
                    SchedulerUtilKt.io2main(singleCreate).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS920S0100000_36(this.a, 209), 28), new AConsumerS123S0100000_36((Function1) AFLambdaS365S0000000_12.get$arr$(382), 28));
                }
            }
        };
        JsEventSubscriber jsEventSubscriber2 = new JsEventSubscriber() { // from class: com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$groupFrontStateSubscriber$1
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(final Js2NativeEvent jsEvent) {
                String string;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    string = params.getString("type");
                } else {
                    string = null;
                }
                if (Intrinsics.areEqual(string, "approve") || Intrinsics.areEqual(string, "cancel")) {
                    Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0yHK
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.reactivex.SingleOnSubscribe
                        public final void subscribe(SingleEmitter<C1854740yFx> emitter) {
                            String string2;
                            Intrinsics.checkNotNullParameter(emitter, "emitter");
                            XReadableMap params2 = jsEvent.getParams();
                            if (params2 != null) {
                                string2 = params2.getString("data");
                            } else {
                                string2 = null;
                            }
                            Object objLJII = GsonUtil.LJII(C1854740yFx.class, string2);
                            if (objLJII != null) {
                                emitter.onSuccess(objLJII);
                            }
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
                    SchedulerUtilKt.io2main(singleCreate).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS920S0100000_36(this.a, 208), 28), new AConsumerS123S0100000_36((Function1) AFLambdaS365S0000000_12.get$arr$(381), 28));
                }
            }
        };
        this.LJJIIJ = LJJJIL();
        IncentiveChatCircleGroupManager incentiveChatCircleGroupManagerLIZIZ = IncentiveChatCircleGroupManager.LJII.LIZIZ();
        InterfaceC1094950eUU interfaceC1094950eUU = new InterfaceC1094950eUU() { // from class: X.0yGn
            @Override // X.InterfaceC1094950eUU
            public final void LIZ(List<String> conversationIds) {
                Intrinsics.checkNotNullParameter(conversationIds, "conversationIds");
                ((LiveData) this.LIZ.LJIIIIZZ.getValue()).postValue(new C394301Yk(conversationIds));
            }
        };
        incentiveChatCircleGroupManagerLIZIZ.getClass();
        incentiveChatCircleGroupManagerLIZIZ.LIZIZ.add(interfaceC1094950eUU);
        incentiveChatCircleGroupManagerLIZIZ.LJIIIIZZ();
        EventCenter.registerJsEventSubscriber("incentive_chat_group_invite_approve_data", jsEventSubscriber2);
        EventCenter.registerJsEventSubscriber("incentive_chat_private_invite_approve_data", jsEventSubscriber);
        C1855090yGW c1855090yGW = C1855110yGY.LIZIZ;
        EventCenter.registerJsEventSubscriber("private_invite_draw_data_refresh", new JsEventSubscriber() { // from class: X.0yGa
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    string = params.getString("private_draw_data");
                } else {
                    string = null;
                }
                C1855120yGZ c1855120yGZ = (C1855120yGZ) GsonUtil.LJII(C1855120yGZ.class, string);
                if (c1855120yGZ != null) {
                    C1855110yGY.LIZIZ.LIZIZ().LIZLLL(c1855120yGZ);
                }
            }
        });
        String[] stringArray = C1855160yGd.LIZ().LIZ.getStringArray("group_filter_notice_scene_list", new String[0]);
        this.LJIJ = stringArray != null ? ArraysKt___ArraysKt.toList(stringArray) : null;
    }

    @Override // X.InterfaceC1854960yGJ
    public final MutableLiveData LJJIIZI(boolean z) {
        if (z) {
            return this.LJI;
        }
        return this.LJFF;
    }

    public final ConcurrentHashMap<String, MutableLiveData<ChatRelation>> LJJJJIZL(boolean z) {
        if (z) {
            return this.LJIILJJIL;
        }
        return this.LJIILIIL;
    }

    @Override // X.InterfaceC1854770yG0
    public final boolean LIZLLL(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        ChatRelation chatRelationLJJIJIL = LJJIJIL(conversationId);
        if (chatRelationLJJIJIL != null && chatRelationLJJIJIL.getRelationStatus() == 2) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1854770yG0
    public final boolean LJIIJ(IMContact iMContact) {
        String conversationId;
        if (iMContact == null || !(iMContact instanceof IMConversation) || (conversationId = ((IMConversation) iMContact).getConversationId()) == null || !LJIILL(conversationId, false)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1743910vNC
    public final void LJIIIIZZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullExpressionValue(message.getContent(), "getContent(...)");
        Source source = Source.P2P;
        LJJLIIIJLJLI();
        if (message.getMsgType() != MessageType.MESSAGE_TYPE_PUSH_INCENTIVE_CHAT_PROGRESS_DATA.getValue()) {
            return;
        }
        String content = message.getContent();
        Intrinsics.checkNotNullExpressionValue(content, "getContent(...)");
        if (!LJJIL(content)) {
            return;
        }
        String content2 = message.getContent();
        Intrinsics.checkNotNullExpressionValue(content2, "getContent(...)");
        LJJJJZ(content2, message.getCreatedAt(), source);
    }

    @Override // X.InterfaceC1854960yGJ
    public final MutableLiveData LJIIJJI(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        MutableLiveData mutableLiveData = (MutableLiveData) ((LruCache) this.LJIJJLI.getValue()).get(conversationId);
        if (mutableLiveData == null) {
            MutableLiveData mutableLiveData2 = new MutableLiveData(null);
            ((LruCache) this.LJIJJLI.getValue()).put(conversationId, mutableLiveData2);
            return mutableLiveData2;
        }
        return mutableLiveData;
    }

    @Override // X.InterfaceC1854960yGJ
    public final ChatRelation LJJIJIL(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        MutableLiveData<ChatRelation> mutableLiveData = this.LJIILIIL.get(conversationId);
        if (mutableLiveData != null) {
            return mutableLiveData.getValue();
        }
        MutableLiveData<ChatRelation> mutableLiveData2 = this.LJIILJJIL.get(conversationId);
        if (mutableLiveData2 != null) {
            return mutableLiveData2.getValue();
        }
        MutableLiveData<ChatRelation> mutableLiveData3 = LJJJJJ().get(conversationId);
        if (mutableLiveData3 != null) {
            return mutableLiveData3.getValue();
        }
        return null;
    }

    public static boolean LJJIL(String str) {
        Object objCreateFailure;
        try {
            List listEmptyList = (List) GsonUtil.LJIIIIZZ(new JSONObject(str).optString("visible_app_ids"), new TypeToken<List<? extends Integer>>() { // from class: X.088g
            }.getType());
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            objCreateFailure = Boolean.valueOf(listEmptyList.contains(Integer.valueOf(C1740710vI2.LIZ())));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.incentive_chat.im.inc3", "chvisappids", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC1854770yG0
    public final boolean LJIIL(AbstractC1846180y29 entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (Intrinsics.areEqual(entry, C1846170y28.LIZ)) {
            if (IncentiveChatEntranceSetting.LIZIZ() && LJJII(ActivityType.Both)) {
                return true;
            }
            return false;
        }
        if (Intrinsics.areEqual(entry, C0FRT.LIZ)) {
            if (Intrinsics.areEqual(IncentiveChatEntranceSetting.LIZ().LJIIJJI(), Boolean.TRUE) && LJJII(ActivityType.Both)) {
                return true;
            }
            return false;
        }
        if (Intrinsics.areEqual(entry, C1846190y2A.LIZ) && Intrinsics.areEqual(IncentiveChatEntranceSetting.LIZ().LJIIL(), Boolean.TRUE) && LJJII(ActivityType.Both)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1743910vNC
    public final void LJIILJJIL(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullExpressionValue(message.getContent(), "getContent(...)");
        Source source = Source.CommandMessage;
        LJJLIIIJLJLI();
        if (((Number) IncentiveChatPushExp.LIZ.getValue()).intValue() != 0 && message.getMsgType() == MessageType.MESSAGE_TYPE_PUSH_INCENTIVE_CHAT_DATA.getValue()) {
            String conversationId = message.getConversationId();
            if (conversationId == null) {
                conversationId = "";
            }
            if (StringsKt__StringsKt.contains$default((CharSequence) conversationId, ':', false, 2, (Object) null)) {
                if (((Number) IncentiveChatPushTypeExp.LIZ.getValue()).intValue() == 1) {
                    return;
                }
            } else if (((Number) IncentiveChatPushTypeExp.LIZ.getValue()).intValue() == 0) {
                return;
            }
            String content = message.getContent();
            Intrinsics.checkNotNullExpressionValue(content, "getContent(...)");
            if (!LJJIL(content)) {
                return;
            }
            String content2 = message.getContent();
            Intrinsics.checkNotNullExpressionValue(content2, "getContent(...)");
            LJJJJZ(content2, message.getCreatedAt(), source);
        }
    }

    @Override // X.InterfaceC1854770yG0
    public final boolean LJJII(ActivityType type) {
        C1855180yGf c1855180yGfLJJJJ;
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C0KWV.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    C1855180yGf c1855180yGfLJJJJI = LJJJJI();
                    if ((c1855180yGfLJJJJI == null || !c1855180yGfLJJJJI.LIZJ()) && ((c1855180yGfLJJJJ = LJJJJ()) == null || !c1855180yGfLJJJJ.LIZJ())) {
                        return false;
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                C1855180yGf c1855180yGfLJJJJ2 = LJJJJ();
                if (c1855180yGfLJJJJ2 == null || !c1855180yGfLJJJJ2.LIZJ()) {
                    return false;
                }
            }
        } else {
            C1855180yGf c1855180yGfLJJJJI2 = LJJJJI();
            if (c1855180yGfLJJJJI2 == null || !c1855180yGfLJJJJI2.LIZJ()) {
                return false;
            }
        }
        return true;
    }

    @Override // X.InterfaceC1743910vNC
    public final void onSendMessage(Message message) {
        String enterFromForMob;
        String str;
        if (message != null) {
            SessionInfo sessionInfoLJJIJ = C1854550yFe.LJJIJ(message.getConversationId());
            if (message.getMsgStatus() == 2) {
                if (sessionInfoLJJIJ != null) {
                    enterFromForMob = sessionInfoLJJIJ.getEnterFromForMob();
                } else {
                    enterFromForMob = null;
                }
                if (Intrinsics.areEqual("ug_greet_square", enterFromForMob)) {
                    String conversationId = message.getConversationId();
                    String strValueOf = String.valueOf(message.getConversationShortId());
                    long jLIZ = C1737530vCu.LIZ();
                    Event event = new Event("send_message_success_from_ug", jLIZ, null);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("conversation_short_id", strValueOf);
                    if (conversationId == null) {
                        str = "";
                    } else {
                        str = conversationId;
                    }
                    linkedHashMap.put("conversation_id", str);
                    linkedHashMap.put("timestamp", Long.valueOf(jLIZ));
                    linkedHashMap.put("current_uid", C0FQE.LIZ());
                    linkedHashMap.put("opposite_uid", String.valueOf(C1754620veT.LJ(conversationId)));
                    event.setMapParams(linkedHashMap);
                    EventCenter.enqueueEvent(event);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006d  */
    @Override // X.InterfaceC1854770yG0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJII(com.ss.android.ugc.aweme.im.service.model.IMContact r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.im.service.model.IMConversation
            r4 = 0
            if (r0 == 0) goto L43
            r3 = r6
            com.ss.android.ugc.aweme.im.service.model.IMConversation r3 = (com.ss.android.ugc.aweme.im.service.model.IMConversation) r3
            boolean r2 = r3.isGroupChat()
            if (r2 == 0) goto L3a
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r3.getConversationId()
            com.bytedance.im.core.model.Conversation r1 = r1.LJII(r0)
            if (r1 == 0) goto L34
            boolean r0 = r1.isDissolved()
            if (r0 != 0) goto L34
            boolean r0 = r1.isMember()
            if (r0 == 0) goto L34
            X.0xqJ r0 = X.C1838840xqJ.LIZIZ
            X.0y6W r0 = r0.LIZJ()
            boolean r0 = r0.LJII(r1)
            if (r0 == 0) goto L3a
        L34:
            java.lang.String r0 = "group is invalid"
            LJJJJLL(r6, r0)
            return r4
        L3a:
            java.lang.String r1 = r3.getConversationId()
            if (r2 == 0) goto L5f
            com.ss.android.ugc.aweme.im.incentive_chat.api.services.ActivityType r0 = com.ss.android.ugc.aweme.im.incentive_chat.api.services.ActivityType.Group
            goto L61
        L43:
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.im.service.model.IMUser
            if (r0 == 0) goto L83
            r2 = r6
            com.ss.android.ugc.aweme.im.service.model.IMUser r2 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r2
            int r1 = r2.getFollowStatus()
            r0 = 2
            if (r1 == r0) goto L57
            java.lang.String r0 = "not follow each other"
            LJJJJLL(r6, r0)
            return r4
        L57:
            java.lang.String r0 = r2.getUid()
            java.lang.String r1 = X.C1754620veT.LIZJ(r0)
        L5f:
            com.ss.android.ugc.aweme.im.incentive_chat.api.services.ActivityType r0 = com.ss.android.ugc.aweme.im.incentive_chat.api.services.ActivityType.Private
        L61:
            boolean r0 = r5.LJJII(r0)
            if (r0 != 0) goto L6d
            java.lang.String r0 = "activity disable"
            LJJJJLL(r6, r0)
            return r4
        L6d:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation r0 = r5.LJJIJIL(r1)
            if (r0 == 0) goto L7e
            boolean r0 = X.C1855640yHP.LIZLLL(r0)
            if (r0 == 0) goto L7e
            r0 = 1
            return r0
        L7e:
            java.lang.String r0 = "not RelationStatusEstablished"
            LJJJJLL(r6, r0)
        L83:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl.LJII(com.ss.android.ugc.aweme.im.service.model.IMContact):boolean");
    }

    public static final void LJJJJLL(IMContact iMContact, String str) {
        IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getShareService().LJJJJLL(iMContact, "", "show status text: incentive chat", str);
    }

    public static boolean LJJLIIIJL(C504950JkQ c504950JkQ, C504950JkQ c504950JkQ2) {
        if (c504950JkQ == null) {
            if (c504950JkQ2 == null) {
                return false;
            }
        } else if (c504950JkQ2 != null) {
            if (c504950JkQ2.LIZJ() <= c504950JkQ.LIZJ()) {
                if (c504950JkQ2.LIZJ() != c504950JkQ.LIZJ() || Intrinsics.areEqual(c504950JkQ, c504950JkQ2)) {
                    return false;
                }
                return true;
            }
            return true;
        }
        if (Intrinsics.areEqual(c504950JkQ, c504950JkQ2)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1854960yGJ
    public final Map<String, ChatRelation> LJIJ(ActivityType activityType, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(activityType, "activityType");
        if (LJJII(activityType)) {
            boolean z2 = false;
            if (activityType != ActivityType.Private && activityType != ActivityType.Both) {
                z = false;
            } else {
                z = true;
            }
            if (activityType == ActivityType.Group || activityType == ActivityType.Both) {
                z2 = true;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (z) {
                LJJJI(linkedHashMap, this.LJIILIIL, i);
            }
            if (z2) {
                LJJJI(linkedHashMap, this.LJIILJJIL, i);
            }
            return linkedHashMap;
        }
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // X.InterfaceC1854960yGJ
    public final C1855180yGf LJIL(boolean z, boolean z2) {
        C1855180yGf c1855180yGfLJJJJI;
        if (z) {
            c1855180yGfLJJJJI = LJJJJ();
            if (c1855180yGfLJJJJI == null && ((c1855180yGfLJJJJI = C1855160yGd.LIZ().LJIIJ(true)) == null || !z2)) {
                return null;
            }
        } else {
            c1855180yGfLJJJJI = LJJJJI();
            if (c1855180yGfLJJJJI == null) {
                C1855180yGf c1855180yGfLJIIJ = C1855160yGd.LIZ().LJIIJ(false);
                if (c1855180yGfLJIIJ != null && z2) {
                    return c1855180yGfLJIIJ;
                }
                return null;
            }
        }
        return c1855180yGfLJJJJI;
    }

    @Override // X.InterfaceC1743910vNC
    public final void LJJ(long j, ChatRelation chatRelation) {
        Intrinsics.checkNotNullParameter(chatRelation, "chatRelation");
        Conversation conversationLJI = C1723450uqC.LIZ().LJI(Long.valueOf(j));
        if (conversationLJI == null) {
            return;
        }
        boolean zIsGroupChat = conversationLJI.isGroupChat();
        String conversationId = conversationLJI.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        LJJLIIIIJ(zIsGroupChat, conversationId, chatRelation, true, true, "handleRelationBreak");
    }

    public static boolean LJJLIIIJJIZ(C1855820yHh c1855820yHh, C1855820yHh c1855820yHh2) {
        if (c1855820yHh != null && c1855820yHh2 != null) {
            if (Intrinsics.areEqual(c1855820yHh.LJIIIZ(), c1855820yHh2.LJIIIZ()) && c1855820yHh2.LJIILIIL() <= c1855820yHh.LJIILIIL()) {
                if (c1855820yHh2.LJIILIIL() == c1855820yHh.LJIILIIL() && LJJLIIIJL(c1855820yHh.LJIIJJI(), c1855820yHh2.LJIIJJI())) {
                    return true;
                }
                if (c1855820yHh2.LJIILIIL() == c1855820yHh.LJIILIIL() && !Intrinsics.areEqual(c1855820yHh, c1855820yHh2)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        if (!Intrinsics.areEqual(c1855820yHh, c1855820yHh2)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0yGr, X.0yGy, java.lang.Object] */
    @Override // X.InterfaceC1854960yGJ
    public final String LJI(String conversationId, boolean z) {
        long jLIZLLL;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (IncentiveChatEntranceSetting.LIZJ()) {
            if (z) {
                C1855370yGy c1855370yGy = new C1855370yGy();
                c1855370yGy.LIZ();
                return GsonUtil.LJIIL(c1855370yGy);
            }
            ?? r2 = new C1855370yGy() { // from class: X.0yGr

                @SerializedName("private_prize_cache_time")
                public long LIZIZ;

                public final void LIZIZ(long j) {
                    this.LIZIZ = j;
                }
            };
            r2.LIZ();
            C1855120yGZ c1855120yGZLIZJ = C1855110yGY.LIZIZ.LIZIZ().LIZJ();
            if (c1855120yGZLIZJ != null) {
                jLIZLLL = c1855120yGZLIZJ.LIZLLL();
            } else {
                jLIZLLL = 0;
            }
            r2.LIZIZ(jLIZLLL);
            return GsonUtil.LJIIL(r2);
        }
        return "";
    }

    @Override // X.InterfaceC1854960yGJ
    public final boolean LJIJI(int i, String str) {
        Object objCreateFailure;
        List<String> list;
        boolean zBooleanValue = true;
        try {
            objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_incentive_forbid_notice_message_show_switch", true));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.incentive_chat.api.private.set1.ImIncentiveForbidNoticeMessageShowSwitch", "ena", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        }
        if (!zBooleanValue || str == null || i != 164 || (list = this.LJIJ) == null) {
            return false;
        }
        return list.contains(str);
    }

    @Override // X.InterfaceC1854960yGJ
    public final MutableLiveData LJJIIJ(String conversationId, boolean z) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        MutableLiveData<ChatRelation> mutableLiveData = LJJJJIZL(z).get(conversationId);
        if (mutableLiveData != null) {
            return mutableLiveData;
        }
        MutableLiveData<ChatRelation> mutableLiveData2 = LJJJJJ().get(conversationId);
        if (mutableLiveData2 != null) {
            return mutableLiveData2;
        }
        synchronized (LJJJJJ()) {
            MutableLiveData<ChatRelation> mutableLiveData3 = LJJJJJ().get(conversationId);
            if (mutableLiveData3 != null) {
                return mutableLiveData3;
            }
            MutableLiveData mutableLiveData4 = new MutableLiveData(null);
            LJJJJJ().put(conversationId, mutableLiveData4);
            return mutableLiveData4;
        }
    }

    @Override // X.InterfaceC1854960yGJ
    /* renamed from: LJJIZ, reason: merged with bridge method [inline-methods] */
    public final MutableLiveData<C1855240yGl> LJIJJLI(String conversationId, boolean z) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        MutableLiveData<C1855240yGl> mutableLiveData = (MutableLiveData) ((ConcurrentMap) this.LJJI.getValue()).get(conversationId);
        if (mutableLiveData == null) {
            mutableLiveData = new MutableLiveData<>(null);
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
            if (conversationLJII != null) {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain().getImmediate(), null, new IncentiveChatModelImpl$findDynamicIndicatorLiveData$1$1$1(z, this, conversationId, mutableLiveData, conversationLJII, null), 2, null);
            }
            Map map = (Map) this.LJJI.getValue();
            Intrinsics.checkNotNullExpressionValue(map, "<get-indicatorDynamicDataCache>(...)");
            map.put(conversationId, mutableLiveData);
        }
        return mutableLiveData;
    }

    public final void LJJLIL(String str, boolean z) {
        LiveData liveData = (LiveData) this.LJIIIZ.getValue();
        C778910UaE c778910UaE = (C778910UaE) ((LiveData) this.LJIIIZ.getValue()).getValue();
        if (c778910UaE == null) {
            c778910UaE = new C778910UaE(0);
        }
        Set<String> set = c778910UaE.LIZ;
        if (z) {
            set.add(str);
        } else {
            set.remove(str);
        }
        C778910UaE c778910UaE2 = new C778910UaE(set);
        if (!IncentiveChatLiveDataOptimizeSettings.LIZ()) {
            liveData.postValue(c778910UaE2);
        } else if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            liveData.setValue(c778910UaE2);
        } else {
            liveData.postValue(c778910UaE2);
        }
    }

    public static final void LJJJJL(C1855210yGi c1855210yGi, IncentiveChatModelImpl incentiveChatModelImpl) {
        boolean z;
        C1855750yHa c1855750yHaLIZIZ;
        C1750870vYQ c1750870vYQLIZ;
        C1855270yGo c1855270yGoLJ;
        List<ChatRelation> listLIZ;
        C1855270yGo c1855270yGoLJ2;
        C1855180yGf c1855180yGfLJII = c1855210yGi.LJII();
        incentiveChatModelImpl.LJJLIIIJLLLLLLLZ(c1855180yGfLJII, true);
        if (c1855180yGfLJII != null && c1855180yGfLJII.LIZJ()) {
            z = true;
        } else {
            z = false;
        }
        if (z && (c1855270yGoLJ2 = c1855210yGi.LJ()) != null) {
            c1855750yHaLIZIZ = c1855270yGoLJ2.LIZIZ();
            incentiveChatModelImpl.LJIILJJIL.clear();
            incentiveChatModelImpl.LJJIJL(c1855270yGoLJ2.LIZJ(), incentiveChatModelImpl.LJIILJJIL, true);
            incentiveChatModelImpl.LJJIJL(c1855270yGoLJ2.LIZ(), incentiveChatModelImpl.LJIILJJIL, true);
        } else {
            c1855750yHaLIZIZ = null;
        }
        incentiveChatModelImpl.LJIILL = c1855210yGi.LIZJ();
        incentiveChatModelImpl.LJI.setValue(c1855750yHaLIZIZ);
        MutableLiveData<C1750870vYQ> mutableLiveDataLJJJIL = incentiveChatModelImpl.LJJJIL();
        C1750870vYQ value = incentiveChatModelImpl.LJJJIL().getValue();
        if (value != null) {
            c1750870vYQLIZ = C1750870vYQ.LIZ(value, 0, 1, null, Integer.valueOf(c1855210yGi.LIZLLL()), null, c1855180yGfLJII, 21);
        } else {
            c1750870vYQLIZ = null;
        }
        mutableLiveDataLJJJIL.setValue(c1750870vYQLIZ);
        LJJLJ(true, c1855210yGi, null, c1855180yGfLJII);
        if (((Boolean) IncentiveChatByteSyncPreInitSetting.LIZ.getValue()).booleanValue() && c1855180yGfLJII != null && c1855180yGfLJII.LIZJ() && (c1855270yGoLJ = c1855210yGi.LJ()) != null && (listLIZ = c1855270yGoLJ.LIZ()) != null && C1748690vUu.LIZIZ(listLIZ)) {
            ThreadUtils.runOnUiThread(RunnableC1728000uxX.a);
        }
    }

    public static final void LJJJJLI(C1855210yGi c1855210yGi, IncentiveChatModelImpl incentiveChatModelImpl) {
        boolean z;
        C1855750yHa c1855750yHaLIZIZ;
        C1750870vYQ c1750870vYQLIZ;
        C1855270yGo c1855270yGoLJIIL;
        List<ChatRelation> listLIZ;
        C1855270yGo c1855270yGoLJIIL2;
        C1855180yGf c1855180yGfLJIILJJIL = c1855210yGi.LJIILJJIL();
        incentiveChatModelImpl.LJJLIIIJLLLLLLLZ(c1855180yGfLJIILJJIL, false);
        if (c1855180yGfLJIILJJIL != null && c1855180yGfLJIILJJIL.LIZJ()) {
            z = true;
        } else {
            z = false;
        }
        if (z && (c1855270yGoLJIIL2 = c1855210yGi.LJIIL()) != null) {
            c1855750yHaLIZIZ = c1855270yGoLJIIL2.LIZIZ();
            incentiveChatModelImpl.LJIILIIL.clear();
            incentiveChatModelImpl.LJJIJL(c1855270yGoLJIIL2.LIZJ(), incentiveChatModelImpl.LJIILIIL, false);
            incentiveChatModelImpl.LJJIJL(c1855270yGoLJIIL2.LIZ(), incentiveChatModelImpl.LJIILIIL, false);
        } else {
            c1855750yHaLIZIZ = null;
        }
        incentiveChatModelImpl.LJFF.setValue(c1855750yHaLIZIZ);
        MutableLiveData<C1750870vYQ> mutableLiveDataLJJJIL = incentiveChatModelImpl.LJJJIL();
        C1750870vYQ value = incentiveChatModelImpl.LJJJIL().getValue();
        if (value != null) {
            c1750870vYQLIZ = C1750870vYQ.LIZ(value, 1, 0, Integer.valueOf(c1855210yGi.LIZ()), null, c1855180yGfLJIILJJIL, null, 42);
        } else {
            c1750870vYQLIZ = null;
        }
        mutableLiveDataLJJJIL.setValue(c1750870vYQLIZ);
        LJJLJ(false, c1855210yGi, c1855180yGfLJIILJJIL, null);
        C1855110yGY.LIZIZ.LIZIZ().LIZLLL(c1855210yGi.LJIILIIL());
        if (((Boolean) IncentiveChatByteSyncPreInitSetting.LIZ.getValue()).booleanValue() && c1855180yGfLJIILJJIL != null && c1855180yGfLJIILJJIL.LIZJ() && (c1855270yGoLJIIL = c1855210yGi.LJIIL()) != null && (listLIZ = c1855270yGoLJIIL.LIZ()) != null && C1748690vUu.LIZIZ(listLIZ)) {
            ThreadUtils.runOnUiThread(RunnableC1728000uxX.a);
        }
    }

    public final void LJJLIIIJLLLLLLLZ(C1855180yGf c1855180yGf, boolean z) {
        IndicatorInfo indicatorInfoLJ;
        C1855180yGf c1855180yGfLJIIJ;
        IndicatorInfo indicatorInfoLJ2;
        Integer numValueOf;
        IndicatorInfo indicatorInfoLJ3;
        Integer numValueOf2;
        IndicatorInfo indicatorInfoCopy;
        IndicatorInfo indicatorInfoLJ4;
        if (c1855180yGf != null) {
            if (c1855180yGf.LJ() == null) {
                C1855180yGf c1855180yGfLJIIJ2 = C1855160yGd.LIZ().LJIIJ(z);
                if (c1855180yGfLJIIJ2 != null) {
                    indicatorInfoLJ4 = c1855180yGfLJIIJ2.LJ();
                } else {
                    indicatorInfoLJ4 = null;
                }
                c1855180yGf.LJIIIZ(indicatorInfoLJ4);
                IMModuleTag iMModuleTag = IMModuleTag.INCENTIVE_CHAT;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryCompensateIndicatorInfo, indicatorInfo is null, use client db cache:");
                sb.append(c1855180yGf.LJ());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            }
            if (z && (indicatorInfoLJ = c1855180yGf.LJ()) != null && indicatorInfoLJ.getInactivateStyle() == 3) {
                C1855180yGf c1855180yGfLJJJJ = LJJJJ();
                if (((c1855180yGfLJJJJ != null && (indicatorInfoLJ2 = c1855180yGfLJJJJ.LJ()) != null) || ((c1855180yGfLJIIJ = C1855160yGd.LIZ().LJIIJ(true)) != null && (indicatorInfoLJ2 = c1855180yGfLJIIJ.LJ()) != null)) && (numValueOf2 = Integer.valueOf(indicatorInfoLJ2.getInactivateStyle())) != null) {
                    int iIntValue = numValueOf2.intValue();
                    IndicatorInfo indicatorInfoLJ5 = c1855180yGf.LJ();
                    if (indicatorInfoLJ5 != null) {
                        indicatorInfoCopy = indicatorInfoLJ5.copy(indicatorInfoLJ5.coolDownStyle, iIntValue, indicatorInfoLJ5.showStyle, indicatorInfoLJ5.suppressionStyle);
                    } else {
                        indicatorInfoCopy = null;
                    }
                    c1855180yGf.LJIIIZ(indicatorInfoCopy);
                }
                IMModuleTag iMModuleTag2 = IMModuleTag.INCENTIVE_CHAT_GROUP;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("tryCompensateIndicatorInfo, group inactivateStyle is UNKNOWN, use client cache:");
                C1855180yGf c1855180yGfLJJJJ2 = LJJJJ();
                if (c1855180yGfLJJJJ2 != null && (indicatorInfoLJ3 = c1855180yGfLJJJJ2.LJ()) != null) {
                    numValueOf = Integer.valueOf(indicatorInfoLJ3.getInactivateStyle());
                } else {
                    numValueOf = null;
                }
                sb2.append(numValueOf);
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1854770yG0
    public final boolean LJIILL(final String str, boolean z) {
        C1855750yHa c1855750yHa;
        boolean z2;
        if (str != null) {
            if (C1838840xqJ.LIZIZ.LIZJ().LIZIZ(str)) {
                return false;
            }
            if (z) {
                IncentiveChatModelImpl incentiveChatModelImpl = C1855400yH1.LIZ;
                ChatRelation chatRelationLJJIJIL = incentiveChatModelImpl.LJJIJIL(str);
                if (chatRelationLJJIJIL == null || !C1855640yHP.LIZIZ(chatRelationLJJIJIL)) {
                    C1855180yGf c1855180yGfLJIL = incentiveChatModelImpl.LJIL(true, false);
                    if (c1855180yGfLJIL != null && c1855180yGfLJIL.LJI() == 3 && (c1855750yHa = (C1855750yHa) incentiveChatModelImpl.LJJIIZI(true).getValue()) != null && c1855750yHa.LIZLLL(true)) {
                        final IncentiveChatCircleGroupManager incentiveChatCircleGroupManagerLIZIZ = IncentiveChatCircleGroupManager.LJII.LIZIZ();
                        incentiveChatCircleGroupManagerLIZIZ.getClass();
                        if (C1723450uqC.LIZ().LJII(str) != null && (!((ArrayList) C1855560yHH.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(r0))).isEmpty())) {
                            return true;
                        }
                        ConcurrentHashSet<String> concurrentHashSet = incentiveChatCircleGroupManagerLIZIZ.LIZLLL;
                        if ((concurrentHashSet instanceof Collection) && concurrentHashSet.isEmpty()) {
                            z2 = false;
                        } else {
                            Iterator<String> it = concurrentHashSet.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual(it.next(), str)) {
                                    z2 = true;
                                    break;
                                }
                            }
                            z2 = false;
                        }
                        try {
                            C1723450uqC.LIZ().LJIIIIZZ(str, new IRequestListener<Conversation>() { // from class: X.0yGk
                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                public final void onFailure(IMError iMError) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("isCircleGroup getConversationAsync fail, error: ");
                                    sb.append(iMError);
                                    C1855560yHH.LIZ(StringBuilderCache.release(sb));
                                }

                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                public final void onSuccess(Conversation conversation) {
                                    if (conversation != null) {
                                        if (!((ArrayList) C1855560yHH.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(conversation))).isEmpty()) {
                                            incentiveChatCircleGroupManagerLIZIZ.LIZLLL.add(str);
                                        } else {
                                            incentiveChatCircleGroupManagerLIZIZ.LIZLLL.remove(str);
                                        }
                                    }
                                }
                            });
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("isCircleGroup conversationId: ");
                            sb.append(str);
                            sb.append(", isCircleGroup: ");
                            sb.append(z2);
                            C1855560yHH.LIZ(StringBuilderCache.release(sb));
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.incentive_chat.im.gr.rep3.inc11", "iscirgr", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                        if (z2) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
            } else {
                ChatRelation chatRelationLJJIJIL2 = C1855400yH1.LIZ.LJJIJIL(str);
                if (chatRelationLJJIJIL2 != null && C1855640yHP.LIZLLL(chatRelationLJJIJIL2)) {
                    return true;
                }
                return false;
            }
        } else {
            IncentiveChatModelImpl incentiveChatModelImpl2 = C1855400yH1.LIZ;
            if (!(!incentiveChatModelImpl2.LJIJ(ActivityType.Group, 0).isEmpty())) {
                C1855180yGf c1855180yGfLJIL2 = incentiveChatModelImpl2.LJIL(true, false);
                if (c1855180yGfLJIL2 != null && c1855180yGfLJIL2.LJI() == 3) {
                    if (IncentiveChatCircleGroupManager.LJII.LIZIZ().LJFF() || incentiveChatModelImpl2.LJIILL) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        }
        return true;
    }

    public final Pair<Integer, Integer> LJJLIIIJILLIZJL(boolean z, boolean z2) {
        boolean z3;
        C1855390yH0 c1855390yH0;
        C1854690yFs c1854690yFs;
        C1750870vYQ c1750870vYQLIZ;
        C1750870vYQ c1750870vYQLIZ2;
        C1855170yGe c1855170yGeLIZ = C1855160yGd.LIZ();
        String string = c1855170yGeLIZ.LIZ.getString("cold_wallet_info", "");
        if (string != null && string.length() != 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3) {
            c1855390yH0 = null;
        } else {
            c1855390yH0 = (C1855390yH0) C0K4F.LIZIZ(C1855390yH0.class, string);
        }
        this.LJJII = c1855390yH0;
        String string2 = c1855170yGeLIZ.LIZ.getString("ui_conf", "");
        if (string2 != null && string2.length() != 0) {
            c1854690yFs = (C1854690yFs) C0K4F.LIZIZ(C1854690yFs.class, string2);
        } else {
            c1854690yFs = null;
        }
        this.LIZLLL = c1854690yFs;
        this.LJ = c1855170yGeLIZ.LJIIL();
        String string3 = c1855170yGeLIZ.LIZ.getString("cell_conf", "");
        if (string3 != null && string3.length() != 0) {
            C0K4F.LIZIZ(C504201r3.class, string3);
        }
        int i = C1855160yGd.LIZ().LIZ.getInt("biz_error_code", 2700001);
        int i2 = C1855160yGd.LIZ().LIZ.getInt("group_biz_error_code", 2700001);
        if (z) {
            C1855180yGf c1855180yGfLJIIJ = c1855170yGeLIZ.LJIIJ(false);
            this.LJFF.setValue(c1855170yGeLIZ.LJIILIIL(false));
            MutableLiveData<C1750870vYQ> mutableLiveDataLJJJIL = LJJJIL();
            C1750870vYQ value = LJJJIL().getValue();
            if (value != null) {
                c1750870vYQLIZ2 = C1750870vYQ.LIZ(value, 1, 0, Integer.valueOf(i), null, c1855180yGfLJIIJ, null, 42);
            } else {
                c1750870vYQLIZ2 = null;
            }
            mutableLiveDataLJJJIL.setValue(c1750870vYQLIZ2);
        }
        if (z2) {
            C1855180yGf c1855180yGfLJIIJ2 = c1855170yGeLIZ.LJIIJ(true);
            this.LJI.setValue(c1855170yGeLIZ.LJIILIIL(true));
            this.LJIILL = c1855170yGeLIZ.LIZ.getBoolean("group_activity_participated", false);
            MutableLiveData<C1750870vYQ> mutableLiveDataLJJJIL2 = LJJJIL();
            C1750870vYQ value2 = LJJJIL().getValue();
            if (value2 != null) {
                c1750870vYQLIZ = C1750870vYQ.LIZ(value2, 0, 1, null, Integer.valueOf(i2), null, c1855180yGfLJIIJ2, 21);
            } else {
                c1750870vYQLIZ = null;
            }
            mutableLiveDataLJJJIL2.setValue(c1750870vYQLIZ);
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new IncentiveChatModelImpl$recoverDataFromCache$1(this, z2, z, null), 2, null);
        return new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // X.InterfaceC1743910vNC
    public final void LJIJJ(String source, boolean z, Function4<? super Boolean, ? super C1855210yGi, ? super Integer, ? super String, Unit> function4) {
        Intrinsics.checkNotNullParameter(source, "source");
        IncentiveChatColdStartManager incentiveChatColdStartManager = IncentiveChatColdStartManager.LIZ;
        IncentiveChatColdStartManager.LIZIZ(source, z, function4);
    }

    public static Pair LJJJLIIL(C1855750yHa c1855750yHa, C1855750yHa c1855750yHa2, boolean z) {
        String strLIZ;
        String strLIZ2;
        Pair pair;
        String strLIZ3 = C0FQE.LIZ();
        if (c1855750yHa2 != null) {
            strLIZ = c1855750yHa2.LIZ();
        } else {
            strLIZ = null;
        }
        if (Intrinsics.areEqual(strLIZ3, strLIZ)) {
            pair = new Pair(c1855750yHa2, c1855750yHa);
        } else {
            if (c1855750yHa != null) {
                strLIZ2 = c1855750yHa.LIZ();
            } else {
                strLIZ2 = null;
            }
            if (Intrinsics.areEqual(strLIZ3, strLIZ2)) {
                pair = new Pair(c1855750yHa, c1855750yHa2);
            } else {
                pair = new Pair(null, null);
            }
        }
        if (z) {
            return new Pair(pair.getFirst(), null);
        }
        return pair;
    }

    public static ChatRelation LJJIJLIJ(ChatRelation chatRelation, ChatRelation chatRelation2, boolean z) {
        List<RelationIdentity> identityList;
        if (chatRelation == null || !Intrinsics.areEqual(chatRelation.getRelationId(), chatRelation2.getRelationId())) {
            return chatRelation2;
        }
        if (chatRelation.getLastUpdateTime() > chatRelation2.getLastUpdateTime()) {
            return chatRelation;
        }
        if (chatRelation.getLastUpdateTime() == chatRelation2.getLastUpdateTime()) {
            List<RelationIdentity> identityList2 = chatRelation.getIdentityList();
            if (((identityList2 == null || identityList2.isEmpty()) && (identityList = chatRelation2.getIdentityList()) != null && !identityList.isEmpty()) || !z || !Intrinsics.areEqual(chatRelation2, chatRelation)) {
                return chatRelation2;
            }
            return chatRelation;
        }
        return chatRelation2;
    }

    public static final void LJJJI(Map<String, ChatRelation> map, ConcurrentHashMap<String, MutableLiveData<ChatRelation>> concurrentHashMap, int i) {
        String conversationId;
        String conversationId2;
        Collection<MutableLiveData<ChatRelation>> collectionValues = concurrentHashMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ChatRelation chatRelation = (ChatRelation) ((LiveData) it.next()).getValue();
            if (chatRelation != null) {
                if ((i == 0 || i == 2) && chatRelation.getRelationStatus() == 2 && (conversationId = chatRelation.getConversationId()) != null) {
                    map.put(conversationId, chatRelation);
                }
                if (i == 1 || i == 2) {
                    if (chatRelation.getRelationStatus() == 1 && (conversationId2 = chatRelation.getConversationId()) != null) {
                        map.put(conversationId2, chatRelation);
                    }
                }
            }
        }
    }

    public static final void LJJJJJL(IncentiveChatModelImpl incentiveChatModelImpl, C1855210yGi c1855210yGi, String str) {
        String strLIZJ;
        c1855210yGi.getClass();
        incentiveChatModelImpl.getClass();
        incentiveChatModelImpl.LIZLLL = c1855210yGi.LJIILL();
        incentiveChatModelImpl.LJJII = c1855210yGi.LJIILLIIL();
        incentiveChatModelImpl.LJIIL = c1855210yGi.LJIIIZ();
        incentiveChatModelImpl.LJ = str;
        C1855170yGe c1855170yGeLIZ = C1855160yGd.LIZ();
        String str2 = incentiveChatModelImpl.LJ;
        if (str2 == null) {
            strLIZJ = null;
        } else {
            c1855170yGeLIZ.getClass();
            strLIZJ = C0K4F.LIZJ(str2);
        }
        c1855170yGeLIZ.LIZ.storeString("cold_start_raw_string", strLIZJ);
        ((LiveData) incentiveChatModelImpl.LJII.getValue()).postValue(new C504930JkO());
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new IncentiveChatModelImpl$syncDBByColdStart$1(c1855210yGi.LIZ(), c1855210yGi.LIZLLL(), incentiveChatModelImpl, null), 2, null);
    }

    public final void LJJIJL(List list, Map map, boolean z) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ChatRelation chatRelation = (ChatRelation) it.next();
                chatRelation.setColdStart(true);
                chatRelation.setGroupChat(z);
                String conversationId = chatRelation.getConversationId();
                if (conversationId != null) {
                    MutableLiveData<ChatRelation> mutableLiveData = LJJJJJ().get(conversationId);
                    if (mutableLiveData == null) {
                        mutableLiveData = new MutableLiveData<>(chatRelation);
                    } else {
                        mutableLiveData.postValue(LJJIJLIJ(mutableLiveData.getValue(), chatRelation, false));
                        LJJJJJ().remove(conversationId);
                    }
                    ((ConcurrentHashMap) map).put(conversationId, mutableLiveData);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("putAllData but not conversationId,relation:");
                    sb.append(chatRelation);
                    IMLog.LIZJ(StringBuilderCache.release(sb));
                }
            }
        }
    }

    public final void LJJL(String str, C1855750yHa c1855750yHa, String str2) {
        long jLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("called with: quota = ");
        sb.append(c1855750yHa);
        sb.append(", source = ");
        sb.append(str2);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (c1855750yHa == null) {
            return;
        }
        LiveData liveData = (LiveData) ((LruCache) this.LJIJJLI.getValue()).get(str);
        if (liveData != null) {
            long jLIZIZ2 = c1855750yHa.LIZIZ();
            C1855750yHa c1855750yHa2 = (C1855750yHa) liveData.getValue();
            if (c1855750yHa2 != null) {
                jLIZIZ = c1855750yHa2.LIZIZ();
            } else {
                jLIZIZ = 0;
            }
            if (jLIZIZ2 > jLIZIZ) {
                liveData.postValue(c1855750yHa);
                return;
            }
            return;
        }
        ((LruCache) this.LJIJJLI.getValue()).put(str, new MutableLiveData(c1855750yHa));
    }

    public final void LJJLIIIJ(boolean z, C1855750yHa c1855750yHa, String str) {
        MutableLiveData<C1855750yHa> mutableLiveData;
        long jLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isGroup = ");
        sb.append(z);
        sb.append(", quota = ");
        sb.append(c1855750yHa);
        sb.append(", source = ");
        sb.append(str);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (z) {
            mutableLiveData = this.LJI;
        } else {
            mutableLiveData = this.LJFF;
        }
        long jLIZIZ2 = c1855750yHa.LIZIZ();
        C1855750yHa value = mutableLiveData.getValue();
        if (value != null) {
            jLIZIZ = value.LIZIZ();
        } else {
            jLIZIZ = 0;
        }
        if (jLIZIZ2 > jLIZIZ) {
            mutableLiveData.setValue(c1855750yHa);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updated isGroup = ");
            sb2.append(z);
            sb2.append(", quota = ");
            sb2.append(c1855750yHa);
            sb2.append(", source = ");
            sb2.append(str);
            IMLog.LIZ(StringBuilderCache.release(sb2));
            C1855160yGd.LIZ().LJIILLIIL(z, c1855750yHa);
        }
    }

    @Override // X.InterfaceC1854960yGJ
    /* renamed from: LJJJ, reason: merged with bridge method [inline-methods] */
    public final MutableLiveData<C1855820yHh> LJFF(String conversationId, boolean z, boolean z2) {
        LruCache lruCache;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (z) {
            lruCache = (LruCache) this.LJJ.getValue();
        } else {
            lruCache = (LruCache) this.LJIL.getValue();
        }
        MutableLiveData<C1855820yHh> mutableLiveData = (MutableLiveData) lruCache.get(conversationId);
        if (mutableLiveData == null) {
            synchronized (lruCache) {
                MutableLiveData<C1855820yHh> mutableLiveData2 = (MutableLiveData) lruCache.get(conversationId);
                if (mutableLiveData2 != null) {
                    return mutableLiveData2;
                }
                ChatRelation value = null;
                mutableLiveData = new MutableLiveData<>(null);
                if (z2) {
                    MutableLiveData<ChatRelation> mutableLiveData3 = LJJJJIZL(z).get(conversationId);
                    if (mutableLiveData3 != null) {
                        value = mutableLiveData3.getValue();
                    }
                    boolean z3 = false;
                    if (value != null && C1855640yHP.LIZLLL(value)) {
                        z3 = true;
                    }
                    if (z3) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("real query progress from db,conversationId=");
                        sb.append(conversationId);
                        IMLog.LIZ(StringBuilderCache.release(sb));
                        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain().getImmediate(), null, new IncentiveChatModelImpl$queryDbRelationProgress$1(this, conversationId, mutableLiveData, z, null), 2, null);
                    }
                }
                lruCache.put(conversationId, mutableLiveData);
            }
        }
        return mutableLiveData;
    }

    public final void LJJLIIJ(boolean z, C1855180yGf c1855180yGf, Integer num) {
        LJJLIIIJLLLLLLLZ(c1855180yGf, z);
        C1750870vYQ c1750870vYQLIZ = null;
        if (z) {
            if (c1855180yGf != null && !Intrinsics.areEqual(LJJJJ(), c1855180yGf)) {
                MutableLiveData<C1750870vYQ> mutableLiveDataLJJJIL = LJJJIL();
                C1750870vYQ value = LJJJIL().getValue();
                if (value != null) {
                    c1750870vYQLIZ = C1750870vYQ.LIZ(value, 0, 0, null, null, null, c1855180yGf, 31);
                    if (num != null) {
                        C1750870vYQ.LIZ(c1750870vYQLIZ, 0, num.intValue(), null, null, null, null, 61);
                    }
                }
                mutableLiveDataLJJJIL.setValue(c1750870vYQLIZ);
                C1855160yGd.LIZ().LJIILL(true, c1855180yGf, false);
                return;
            }
            return;
        }
        if (c1855180yGf == null || Intrinsics.areEqual(LJJJJI(), c1855180yGf)) {
            return;
        }
        MutableLiveData<C1750870vYQ> mutableLiveDataLJJJIL2 = LJJJIL();
        C1750870vYQ value2 = LJJJIL().getValue();
        if (value2 != null) {
            c1750870vYQLIZ = C1750870vYQ.LIZ(value2, 0, 0, null, null, c1855180yGf, null, 47);
            if (num != null) {
                c1750870vYQLIZ = c1750870vYQLIZ;
                C1750870vYQ.LIZ(c1750870vYQLIZ, num.intValue(), 0, null, null, null, null, 62);
            }
        }
        mutableLiveDataLJJJIL2.setValue(c1750870vYQLIZ);
        C1855160yGd.LIZ().LJIILL(false, c1855180yGf, false);
    }

    @Override // X.InterfaceC1743910vNC
    public final void LJJI(int i, long j, List list) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Message message = (Message) it.next();
            if (message.getMsgType() == 138) {
                IncentiveContent incentiveContent = (IncentiveContent) CommonExtKt.LJJJZ(message, IncentiveContent.class, true);
                if (incentiveContent != null) {
                    if (incentiveContent.getType() == 13801) {
                        C1855030yGQ.LIZLLL("incentive_invite_cost", j, message.isSelf(), incentiveContent, i);
                    } else if (incentiveContent.getType() == 13802) {
                        C1855030yGQ.LIZLLL("incentive_approve_cost", j, message.isSelf(), incentiveContent, i);
                    }
                }
            } else if (message.getMsgType() == 110) {
                switch (C1731290v2q.LIZJ(message)) {
                    case 110161:
                        ImBulletViewContent imBulletViewContent = (ImBulletViewContent) CommonExtKt.LJJJZ(message, ImBulletViewContent.class, true);
                        if (imBulletViewContent == null) {
                            break;
                        } else {
                            boolean zIsSelf = message.isSelf();
                            Map<String, String> bulletLogParams = imBulletViewContent.getBulletLogParams();
                            if (bulletLogParams != null) {
                                str = bulletLogParams.get("click_time");
                            } else {
                                str = null;
                            }
                            long jLJ = C522410KUa.LJ(str);
                            Map<String, String> bulletLogParams2 = imBulletViewContent.getBulletLogParams();
                            if (bulletLogParams2 != null) {
                                str2 = bulletLogParams2.get("request_arrive_time");
                            } else {
                                str2 = null;
                            }
                            long jLJ2 = C522410KUa.LJ(str2);
                            Map<String, String> bulletLogParams3 = imBulletViewContent.getBulletLogParams();
                            if (bulletLogParams3 != null) {
                                str3 = bulletLogParams3.get("send_message_time");
                            } else {
                                str3 = null;
                            }
                            long jLJ3 = C522410KUa.LJ(str3);
                            if (jLJ > 0 && jLJ2 > 0 && jLJ3 > 0) {
                                long j2 = jLJ3 - jLJ2;
                                long j3 = j - jLJ3;
                                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                                InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
                                C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
                                c1849320y7DLJI.LJIJJLI(j - jLJ, "total_cost");
                                c1849320y7DLJI.LJIJJLI(jLJ2 - jLJ, "request_cost");
                                c1849320y7DLJI.LJIJJLI(j2, "server_cost");
                                c1849320y7DLJI.LJIJJLI(j3, "push_msg_cost");
                                c1849320y7DLJI.LJJIFFI("chat_type", "group");
                                Map<String, String> bulletLogParams4 = imBulletViewContent.getBulletLogParams();
                                if (bulletLogParams4 != null) {
                                    str4 = bulletLogParams4.get(Scene.SCENE_SERVICE);
                                } else {
                                    str4 = null;
                                }
                                c1849320y7DLJI.LJJIFFI(Scene.SCENE_SERVICE, str4);
                                if (zIsSelf) {
                                    str5 = ProfileManager.VERSION;
                                } else {
                                    str5 = "0";
                                }
                                c1849320y7DLJI.LJJIFFI("sender", str5);
                                c1849320y7DLJI.LJIL(i, "source");
                                mobEvent.onEventV3("incentive_invite_cost", c1849320y7DLJI.builder());
                                break;
                            } else {
                                break;
                            }
                        }
                    case 110191:
                        ImBulletViewContent imBulletViewContent2 = (ImBulletViewContent) CommonExtKt.LJJJZ(message, ImBulletViewContent.class, true);
                        if (imBulletViewContent2 == null) {
                            break;
                        } else {
                            C1855030yGQ.LJ("incentive_invite_cost", j, message.isSelf(), imBulletViewContent2, i);
                            break;
                        }
                    case 110192:
                        ImBulletViewContent imBulletViewContent3 = (ImBulletViewContent) CommonExtKt.LJJJZ(message, ImBulletViewContent.class, true);
                        if (imBulletViewContent3 == null) {
                            break;
                        } else {
                            C1855030yGQ.LJ("incentive_approve_cost", j, message.isSelf(), imBulletViewContent3, i);
                            break;
                        }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0046 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJJLL(com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl.InstructionFrom r31, X.C407790Fs6 r32, kotlin.coroutines.Continuation<? super java.lang.String> r33) {
        /*
            Method dump skipped, instructions count: 508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl.LJJJLL(com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$InstructionFrom, X.0Fs6, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0303 A[Catch: Exception -> 0x0341, TRY_ENTER, TRY_LEAVE, TryCatch #17 {Exception -> 0x0341, blocks: (B:117:0x02fb, B:123:0x0303), top: B:172:0x0079 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0232 A[Catch: Exception -> 0x0279, TRY_ENTER, TryCatch #8 {Exception -> 0x0279, blocks: (B:72:0x0209, B:74:0x0211, B:76:0x021b, B:80:0x0232, B:87:0x024b), top: B:154:0x0209 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJZ(java.lang.String r48, long r49, com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl.Source r51) {
        /*
            Method dump skipped, instructions count: 942
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl.LJJJJZ(java.lang.String, long, com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$Source):void");
    }

    @Override // X.InterfaceC1743910vNC
    public final void LJJIJ(byte[] data, String did, String secUid, long j) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(did, "did");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Charset charset = Charsets.UTF_8;
        new String(data, charset);
        Source source = Source.ByteSync;
        LJJLIIIJLJLI();
        if (((Number) IncentiveChatPushExp.LIZ.getValue()).intValue() == 1) {
            return;
        }
        if (!Intrinsics.areEqual(secUid, C568800MCl.LIZJ())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("secUids do not match. received: ");
            sb.append(secUid);
            sb.append(", current: ");
            sb.append(C568800MCl.LIZJ());
            IMLog.LIZJ(StringBuilderCache.release(sb));
            return;
        }
        LJJJJZ(new String(data, charset), j, source);
    }

    public static void LJJLJ(boolean z, C1855210yGi c1855210yGi, C1855180yGf c1855180yGf, C1855180yGf c1855180yGf2) {
        C1855750yHa c1855750yHaLIZIZ;
        String strLIZJ;
        String strLIZJ2;
        C1855750yHa c1855750yHaLIZIZ2;
        C1855170yGe c1855170yGeLIZ = C1855160yGd.LIZ();
        String strLIZJ3 = null;
        if (z) {
            c1855170yGeLIZ.LIZ.storeInt("group_biz_error_code", c1855210yGi.LIZLLL());
            c1855170yGeLIZ.LJIILL(true, c1855180yGf2, true);
            C1855270yGo c1855270yGoLJ = c1855210yGi.LJ();
            if (c1855270yGoLJ != null) {
                c1855750yHaLIZIZ2 = c1855270yGoLJ.LIZIZ();
            } else {
                c1855750yHaLIZIZ2 = null;
            }
            c1855170yGeLIZ.LJIILLIIL(true, c1855750yHaLIZIZ2);
            c1855170yGeLIZ.LIZ.storeBoolean("group_activity_participated", c1855210yGi.LIZJ());
        } else {
            c1855170yGeLIZ.LIZ.storeInt("biz_error_code", c1855210yGi.LIZ());
            c1855170yGeLIZ.LJIILL(false, c1855180yGf, true);
            C1855270yGo c1855270yGoLJIIL = c1855210yGi.LJIIL();
            if (c1855270yGoLJIIL != null) {
                c1855750yHaLIZIZ = c1855270yGoLJIIL.LIZIZ();
            } else {
                c1855750yHaLIZIZ = null;
            }
            c1855170yGeLIZ.LJIILLIIL(false, c1855750yHaLIZIZ);
        }
        C1854690yFs c1854690yFsLJIILL = c1855210yGi.LJIILL();
        if (c1854690yFsLJIILL == null) {
            strLIZJ = null;
        } else {
            c1855170yGeLIZ.getClass();
            strLIZJ = C0K4F.LIZJ(c1854690yFsLJIILL);
        }
        c1855170yGeLIZ.LIZ.storeString("ui_conf", strLIZJ);
        C1855390yH0 c1855390yH0LJIILLIIL = c1855210yGi.LJIILLIIL();
        if (c1855390yH0LJIILLIIL == null) {
            strLIZJ2 = null;
        } else {
            strLIZJ2 = C0K4F.LIZJ(c1855390yH0LJIILLIIL);
        }
        c1855170yGeLIZ.LIZ.storeString("cold_wallet_info", strLIZJ2);
        C504201r3 c504201r3LIZIZ = c1855210yGi.LIZIZ();
        if (c504201r3LIZIZ != null) {
            strLIZJ3 = C0K4F.LIZJ(c504201r3LIZIZ);
        }
        c1855170yGeLIZ.LIZ.storeString("cell_conf", strLIZJ3);
    }

    @Override // X.InterfaceC1743910vNC
    public final void LJIILIIL(C1855050yGS c1855050yGS, String conversationId, boolean z, Long l) {
        C1855220yGj c1855220yGjLIZJ;
        boolean z2;
        boolean z3;
        C1855180yGf c1855180yGfLJFF;
        String string;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (!this.LJJIFFI) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("called with: enterInfo = ");
        sb.append(c1855050yGS);
        sb.append(",isGroup=");
        sb.append(z);
        IMLog.LIZ(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        Integer numValueOf = null;
        if (c1855050yGS != null) {
            c1855220yGjLIZJ = c1855050yGS.LIZJ();
        } else {
            c1855220yGjLIZJ = null;
        }
        if (c1855050yGS != null && c1855050yGS.LIZIZ() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && c1855220yGjLIZJ != null) {
            if (c1855220yGjLIZJ.LJ() != null && ((Boolean) IMIncentiveRouteSettings.LIZ.getValue()).booleanValue()) {
                InstructionFrom instructionFrom = InstructionFrom.InfoOther;
                JsonElement jsonElementLJ = c1855220yGjLIZJ.LJ();
                if (jsonElementLJ == null || (string = jsonElementLJ.toString()) == null) {
                    string = "";
                }
                IMGrowthAsyncExtKt.LIZJ("parseRedPacketInstruction", new IncentiveChatModelImpl$parsePopUpInstruction$1(instructionFrom, string, this, null), 2);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handleEnterChat success, isGroup=");
            sb2.append(z);
            IMLog.i(StringBuilderCache.release(sb2));
            if (c1855220yGjLIZJ.LIZ() == 2700001 || (z && c1855220yGjLIZJ.LIZ() == 2700011)) {
                IMLog.i("handleEnterChat,2700001 disable");
                if (LJJIIJ(conversationId, z).getValue() != 0) {
                    z3 = true;
                    LJJLIIIIJ(z, conversationId, null, true, true, "bizErrorCode2700001");
                } else {
                    z3 = true;
                }
                if (LJFF(conversationId, z, z3).getValue() != 0) {
                    LJJLI(conversationId, z, null, z3, "bizErrorCode2700001", z3);
                }
                if (z && c1855220yGjLIZJ.LIZ() == 2700011) {
                    LJJLIL(conversationId, z3);
                }
                C1855030yGQ.LIZ.LIZ("conv_info_other", null, new ALambdaS44S0200100_36(jCurrentTimeMillis, l, c1855220yGjLIZJ, 2), z3);
                return;
            }
            if (c1855220yGjLIZJ.LIZ() == 0) {
                if (z) {
                    c1855180yGfLJFF = c1855220yGjLIZJ.LIZIZ();
                } else {
                    c1855180yGfLJFF = c1855220yGjLIZJ.LJFF();
                }
                C1750870vYQ value = LJJJIL().getValue();
                if ((value != null && value.LIZIZ(z)) || (c1855180yGfLJFF != null && c1855180yGfLJFF.LJI() == 0)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("handleEnterChat not handle,activityState=");
                    sb3.append(LJJJIL().getValue());
                    IMLog.LIZJ(StringBuilderCache.release(sb3));
                    C1855030yGQ.LIZ.LIZ("conv_info_other", null, new ALambdaS60S0100100_36(jCurrentTimeMillis, l, 15), true);
                    return;
                }
                if (z && c1855220yGjLIZJ.LIZ() == 0) {
                    LJJLIL(conversationId, false);
                }
                LJJLIIJ(z, c1855180yGfLJFF, null);
                C1855820yHh c1855820yHhLJII = c1855220yGjLIZJ.LJII();
                ChatRelation chatRelationLJIIIIZZ = c1855220yGjLIZJ.LJIIIIZZ();
                Pair pairLJJJLIIL = LJJJLIIL(c1855220yGjLIZJ.LIZLLL(), c1855220yGjLIZJ.LIZJ(), z);
                C1855750yHa c1855750yHa = (C1855750yHa) pairLJJJLIIL.getFirst();
                C1855750yHa c1855750yHa2 = (C1855750yHa) pairLJJJLIIL.getSecond();
                if (c1855750yHa != null) {
                    LJJLIIIJ(z, c1855750yHa, "enterchat");
                }
                if (!z && c1855750yHa2 != null) {
                    LJJL(conversationId, c1855750yHa2, "enterchat");
                }
                LJJLI(conversationId, z, c1855820yHhLJII, C1855640yHP.LIZLLL(chatRelationLJIIIIZZ), "enterChat", 2);
                LJJLIIIIJ(z, conversationId, chatRelationLJIIIIZZ, true, true, "enterChat");
                LJJJLZIJ(this, conversationId, z, c1855050yGS.LIZ(), null, null, 24);
                if (!z) {
                    C1855110yGY.LIZIZ.LIZIZ().LIZLLL(c1855220yGjLIZJ.LJI());
                }
                C1855030yGQ.LIZ.LIZ("conv_info_other", null, new ALambdaS60S0100100_36(jCurrentTimeMillis, l, 16), true);
                return;
            }
            return;
        }
        C1855030yGQ.LIZ.LIZ("conv_info_other", null, new ALambdaS44S0200100_36(c1855050yGS, jCurrentTimeMillis, l, 1), false);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("handleEnterChat fail, isGroup=");
        sb4.append(z);
        sb4.append(", statusCode = ");
        if (c1855050yGS != null) {
            numValueOf = Integer.valueOf(c1855050yGS.LIZIZ());
        }
        sb4.append(numValueOf);
        IMLog.i(StringBuilderCache.release(sb4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01ea  */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v48, types: [com.ss.android.ugc.aweme.im.incentive_chat.api.group.DataUpdateSource, java.lang.String, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r0v57 */
    /* JADX WARN: Type inference failed for: r1v70, types: [X.0yGm, X.10mb] */
    @Override // X.InterfaceC1743910vNC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIFFI(final X.C1855210yGi r37, final java.lang.Integer r38, final java.lang.String r39, final long r40, java.lang.String r42) {
        /*
            Method dump skipped, instructions count: 1041
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl.LJJIFFI(X.0yGi, java.lang.Integer, java.lang.String, long, java.lang.String):void");
    }

    public static final void LJJJJZI(String str, String str2, final long j, final long j2, final long j3, final C1855820yHh c1855820yHh) {
        C1855030yGQ c1855030yGQ = C1855030yGQ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(str2);
        c1855030yGQ.LIZ(StringBuilderCache.release(sb), MapsKt__MapsKt.mapOf(TuplesKt.to("overall_progress", String.valueOf(c1855820yHh.LJII())), TuplesKt.to("target_progress", String.valueOf(c1855820yHh.LJIIL())), TuplesKt.to("has_completed", C404380Fmb.LJFF(c1855820yHh.LJFF()))), new Function1<C1855040yGR, Unit>() { // from class: com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$onIncentiveDataReceive$mobByteSyncProgress$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C1855040yGR c1855040yGR) {
                C1855040yGR mobCommon = c1855040yGR;
                Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
                mobCommon.LIZ = Long.valueOf(j - j2);
                mobCommon.LIZJ = Long.valueOf(System.currentTimeMillis() - j3);
                long serverTimeMillis = TimeUtils.getServerTimeMillis();
                long jLJIILIIL = c1855820yHh.LJIILIIL();
                if (jLJIILIIL != 0) {
                    mobCommon.LJ = Long.valueOf(serverTimeMillis - jLJIILIIL);
                }
                long jLJI = c1855820yHh.LJI();
                if (jLJI != 0) {
                    mobCommon.LJFF = Long.valueOf(serverTimeMillis - jLJI);
                }
                IMModuleTag iMModuleTag = IMModuleTag.INCENTIVE_CHAT;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updateProgress,fullLinkDuration=");
                sb2.append(mobCommon.LJ);
                sb2.append(",msgfullLinkDuration=");
                sb2.append(mobCommon.LJFF);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                return Unit.INSTANCE;
            }
        }, true);
    }

    @Override // X.InterfaceC1743910vNC
    public final void LJJIIZ(boolean z, ChatRelation chatRelation, C1855180yGf c1855180yGf, C1855180yGf c1855180yGf2, C1855750yHa c1855750yHa, C1855750yHa c1855750yHa2) {
        String conversationId;
        String strLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("chatRelation.convid=");
        if (chatRelation != null) {
            conversationId = chatRelation.getConversationId();
        } else {
            conversationId = null;
        }
        sb.append(conversationId);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (z) {
            c1855180yGf = c1855180yGf2;
        }
        LJJLIIJ(z, c1855180yGf, 3);
        if (chatRelation != null) {
            String conversationId2 = chatRelation.getConversationId();
            if (conversationId2 == null) {
                conversationId2 = "";
            }
            LJJLIIIIJ(z, conversationId2, chatRelation, false, false, "approve");
            Pair pairLJJJLIIL = LJJJLIIL(c1855750yHa2, c1855750yHa, z);
            C1855750yHa c1855750yHa3 = (C1855750yHa) pairLJJJLIIL.getFirst();
            C1855750yHa c1855750yHa4 = (C1855750yHa) pairLJJJLIIL.getSecond();
            if (c1855750yHa3 != null) {
                LJJLIIIJ(z, c1855750yHa3, "approve");
            }
            if (c1855750yHa4 != null) {
                LJJL(conversationId2, c1855750yHa4, "approve");
            }
        }
        if (!z && c1855750yHa != null && (strLIZ = c1855750yHa.LIZ()) != null) {
            this.LIZJ.postValue(strLIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJZ(java.lang.String r11, java.lang.String r12, boolean r13, X.C1855820yHh r14, boolean r15, java.lang.String r16) {
        /*
            r10 = this;
            r0 = 0
            androidx.lifecycle.MutableLiveData r3 = r10.LJFF(r12, r13, r0)
            java.lang.Object r1 = r3.getValue()
            X.0yHh r1 = (X.C1855820yHh) r1
            r6 = 0
            if (r1 == 0) goto Lc0
            X.0yHh r2 = X.C1855820yHh.LIZ(r1)
            if (r14 == 0) goto Lbd
            X.0JkP r0 = r14.LIZIZ()
        L18:
            r2.LJIILJJIL(r0)
            if (r14 == 0) goto Lba
            X.0JkP r0 = r14.LJ()
        L21:
            r2.LJIIZILJ(r0)
            if (r14 == 0) goto Lb7
            X.0JkQ r0 = r14.LJIIJJI()
        L2a:
            r2.LJIL(r0)
        L2d:
            r0 = 3
            r2.LJIILIIL = r0
        L30:
            java.lang.String r0 = "chat_activation"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r0)
            r5 = 1
            if (r0 == 0) goto L98
            com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation r0 = r10.LJJIJIL(r12)
            if (r0 == 0) goto L6c
            java.lang.String r1 = r0.getRelationId()
            if (r2 == 0) goto L96
            java.lang.String r0 = r2.LJIIIZ()
        L49:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L6c
            X.14qf r0 = X.C1723450uqC.LIZ()
            com.bytedance.im.core.model.Conversation r4 = r0.LJII(r12)
            if (r4 == 0) goto L6c
            if (r2 == 0) goto L94
            X.0JkP r0 = r2.LIZIZ()
        L5f:
            java.lang.String r1 = X.C1855650yHQ.LIZ(r0)
            if (r1 != 0) goto L67
            java.lang.String r1 = ""
        L67:
            java.lang.String r0 = "incentive_chat_activation_status"
            com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLLII(r4, r0, r1, r5)
        L6c:
            r3.setValue(r2)
            kotlin.Lazy r0 = r10.LJIIJJI
            java.lang.Object r1 = r0.getValue()
            androidx.lifecycle.LiveData r1 = (androidx.lifecycle.LiveData) r1
            X.0CV4 r0 = new X.0CV4
            r0.<init>(r12)
            r1.postValue(r0)
            if (r15 == 0) goto L93
            kotlinx.coroutines.GlobalScope r4 = kotlinx.coroutines.GlobalScope.INSTANCE
            kotlinx.coroutines.CoroutineDispatcher r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$syncProgress2Db$1 r7 = new com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$syncProgress2Db$1
            r0 = r16
            r7.<init>(r12, r0, r14, r6)
            r8 = 2
            r9 = r6
            kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)
        L93:
            return
        L94:
            r0 = r6
            goto L5f
        L96:
            r0 = r6
            goto L49
        L98:
            java.lang.String r0 = "chat_suppression"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r0)
            if (r0 == 0) goto L6c
            if (r1 == 0) goto Lb5
            X.0JkQ r1 = r1.LJIIJJI()
        La6:
            if (r14 == 0) goto Lb3
            X.0JkQ r0 = r14.LJIIJJI()
        Lac:
            boolean r0 = LJJLIIIJL(r1, r0)
            if (r0 == 0) goto L93
            goto L6c
        Lb3:
            r0 = r6
            goto Lac
        Lb5:
            r1 = r6
            goto La6
        Lb7:
            r0 = r6
            goto L2a
        Lba:
            r0 = r6
            goto L21
        Lbd:
            r0 = r6
            goto L18
        Lc0:
            r2 = r14
            if (r2 == 0) goto L30
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl.LJJJZ(java.lang.String, java.lang.String, boolean, X.0yHh, boolean, java.lang.String):void");
    }

    public final void LJJLI(String str, boolean z, C1855820yHh c1855820yHh, boolean z2, String str2, int i) {
        Long lValueOf;
        Long lValueOf2;
        if (c1855820yHh != null) {
            c1855820yHh.LJIILIIL = i;
        }
        MutableLiveData<C1855820yHh> mutableLiveDataLJFF = LJFF(str, z, false);
        C1855820yHh value = mutableLiveDataLJFF.getValue();
        if (value != null) {
            lValueOf = Long.valueOf(value.LJIILIIL());
        } else {
            lValueOf = null;
        }
        boolean zLJJLIIIJJIZ = LJJLIIIJJIZ(value, c1855820yHh);
        if (zLJJLIIIJJIZ) {
            mutableLiveDataLJFF.setValue(c1855820yHh);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("conversationId=");
        sb.append(str);
        sb.append(",source=");
        sb.append(str2);
        sb.append(",update=");
        sb.append(zLJJLIIIJJIZ);
        sb.append(",syncDB=");
        sb.append(z2);
        sb.append(",oldVersion=");
        sb.append(lValueOf);
        sb.append(",new=");
        if (c1855820yHh != null) {
            lValueOf2 = Long.valueOf(c1855820yHh.LJIILIIL());
        } else {
            lValueOf2 = null;
        }
        sb.append(lValueOf2);
        IMLog.i(StringBuilderCache.release(sb));
        if (zLJJLIIIJJIZ && z2) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new IncentiveChatModelImpl$syncProgress2Db$1(str, str2, c1855820yHh, null), 2, null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:149:0x03d8, code lost:
    
        if (r13 != false) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0409, code lost:
    
        if (r1 != null) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0139, code lost:
    
        if (r0 != 2) goto L56;
     */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:179:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIIJ(boolean r20, java.lang.String r21, com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation r22, boolean r23, boolean r24, java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 1066
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl.LJJLIIIIJ(boolean, java.lang.String, com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation, boolean, boolean, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0063 A[PHI: r4
      0x0063: PHI (r4v2 X.0yGl) = (r4v1 X.0yGl), (r4v3 X.0yGl), (r4v3 X.0yGl), (r4v3 X.0yGl), (r4v3 X.0yGl) binds: [B:37:0x0086, B:23:0x0043, B:25:0x004d, B:27:0x0057, B:29:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJJLZIJ(final com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl r9, final java.lang.String r10, boolean r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, int r15) {
        /*
            r14 = r14
            r13 = r13
            r12 = r12
            r0 = r15 & 4
            r1 = 0
            if (r0 == 0) goto L9
            r12 = r1
        L9:
            r0 = r15 & 8
            if (r0 == 0) goto Le
            r13 = r1
        Le:
            r0 = r15 & 16
            if (r0 == 0) goto L13
            r14 = r1
        L13:
            r0 = r11
            r10 = r10
            r11 = r9
            androidx.lifecycle.MutableLiveData r1 = r11.LJIJJLI(r10, r0)
            java.lang.Object r2 = r1.getValue()
            X.0yGl r2 = (X.C1855240yGl) r2
            if (r2 == 0) goto L75
            if (r12 != 0) goto L73
            java.lang.String r7 = r2.LIZJ
        L26:
            if (r13 != 0) goto L71
            java.lang.String r8 = r2.LIZLLL
        L2a:
            java.lang.String r6 = r11.LJ
            if (r6 != 0) goto L30
            java.lang.String r6 = r2.LIZIZ
        L30:
            if (r14 != 0) goto L6f
            java.lang.String r9 = r2.LJ
        L34:
            java.lang.Boolean r5 = r2.LIZ
            X.0yGl r4 = new X.0yGl
            r4.<init>(r5, r6, r7, r8, r9)
            java.lang.String r3 = r2.LIZIZ
            java.lang.String r0 = r4.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L63
            java.lang.String r3 = r2.LIZJ
            java.lang.String r0 = r4.LIZJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L63
            java.lang.String r3 = r2.LIZLLL
            java.lang.String r0 = r4.LIZLLL
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L63
            java.lang.String r2 = r2.LJ
            java.lang.String r0 = r4.LJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L66
        L63:
            r1.setValue(r4)
        L66:
            X.0Kdt r9 = new X.0Kdt
            r9.<init>()
            bolts.Task.callInBackground(r9)
            return
        L6f:
            r9 = r14
            goto L34
        L71:
            r8 = r13
            goto L2a
        L73:
            r7 = r12
            goto L26
        L75:
            java.lang.String r0 = r11.LJ
            X.0yGl r4 = new X.0yGl
            r9 = 1
            r4 = r4
            r5 = r0
            r6 = r12
            r7 = r13
            r8 = r14
            r4.<init>(r5, r6, r7, r8, r9)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
            if (r0 != 0) goto L66
            goto L63
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl.LJJJLZIJ(com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, int):void");
    }

    public final void LJJLIIIJJI(boolean z, boolean z2, boolean z3, boolean z4, C1750870vYQ c1750870vYQ, String str, C1855390yH0 c1855390yH0) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" resetPrivate = ");
        sb.append(z);
        sb.append(", resetGroup = ");
        sb.append(z2);
        sb.append(", cleanPrivateFileCache = ");
        sb.append(z3);
        sb.append(", cleanGroupFileCache = ");
        sb.append(z4);
        sb.append(", source = ");
        sb.append(str);
        IMLog.i(StringBuilderCache.release(sb));
        if (z) {
            this.LJFF.setValue(null);
            Iterator<Map.Entry<String, MutableLiveData<ChatRelation>>> it = this.LJIILIIL.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().postValue(null);
            }
            this.LJIILIIL.clear();
            Map<String, MutableLiveData<ChatRelation>> mapSnapshot = LJJJJJ().snapshot();
            Intrinsics.checkNotNullExpressionValue(mapSnapshot, "snapshot(...)");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, MutableLiveData<ChatRelation>> entry : mapSnapshot.entrySet()) {
                if (!ConversationExtKt.LLIFFJFJJ(entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                ((LiveData) entry2.getValue()).postValue(null);
                LJJJJJ().remove(entry2.getKey());
            }
        }
        if (z2) {
            this.LJIILL = false;
            this.LJI.setValue(null);
            Iterator<Map.Entry<String, MutableLiveData<ChatRelation>>> it2 = this.LJIILJJIL.entrySet().iterator();
            while (it2.hasNext()) {
                it2.next().getValue().postValue(null);
            }
            this.LJIILJJIL.clear();
            Map<String, MutableLiveData<ChatRelation>> mapSnapshot2 = LJJJJJ().snapshot();
            Intrinsics.checkNotNullExpressionValue(mapSnapshot2, "snapshot(...)");
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<String, MutableLiveData<ChatRelation>> entry3 : mapSnapshot2.entrySet()) {
                if (ConversationExtKt.LLIFFJFJJ(entry3.getKey())) {
                    linkedHashMap2.put(entry3.getKey(), entry3.getValue());
                }
            }
            for (Map.Entry entry4 : linkedHashMap2.entrySet()) {
                ((LiveData) entry4.getValue()).postValue(null);
                LJJJJJ().remove(entry4.getKey());
            }
        }
        if (z && z2) {
            this.LIZ = null;
            this.LIZLLL = null;
            this.LJ = null;
        }
        this.LJJII = c1855390yH0;
        if (c1750870vYQ != null) {
            LJJJIL().setValue(c1750870vYQ);
        }
        C1855170yGe c1855170yGeLIZ = C1855160yGd.LIZ();
        c1855170yGeLIZ.getClass();
        if (z3) {
            c1855170yGeLIZ.LIZ.storeInt("biz_error_code", 2700001);
            c1855170yGeLIZ.LJIILL(false, null, false);
            c1855170yGeLIZ.LJIILLIIL(false, null);
        }
        if (z4) {
            c1855170yGeLIZ.LIZ.storeInt("group_biz_error_code", 2700001);
            c1855170yGeLIZ.LJIILL(true, null, false);
            c1855170yGeLIZ.LJIILLIIL(true, null);
            c1855170yGeLIZ.LIZ.storeBoolean("group_activity_participated", false);
        }
        if (z3 && z4) {
            c1855170yGeLIZ.LIZ.storeString("ui_conf", null);
            c1855170yGeLIZ.LIZ.storeString("cell_conf", null);
            c1855170yGeLIZ.LIZ.storeString("cold_start_raw_string", null);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("resetStatus cost=");
        sb2.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
        IMLog.LIZ(StringBuilderCache.release(sb2));
    }
}
