package com.ss.android.ugc.aweme.im.format.rips.publish;

import X.C0HQ8;
import X.C0LC8;
import X.C1737230vCQ;
import X.C1745390vPa;
import X.C2371709Ay;
import X.C2522909ns;
import X.C576640Mcl;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.CircleLoadingDialog;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABFormatPublishV2ConfigSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AIPlogMsgContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemBaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemTextContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogStreamContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.format.rips.publish.FormatPublishHelper$publishMsgListV2$currentJob$1", f = "FormatPublishHelper.kt", i = {}, l = {174}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class FormatPublishHelper$publishMsgListV2$currentJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<CircleLoadingDialog> $circleLoadingDialog;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ Function0<Unit> $dismissDialog;
    public final /* synthetic */ String $enterFrom;
    public final /* synthetic */ String $entranceFrom;
    public final /* synthetic */ Map<String, String> $mobExt;
    public final /* synthetic */ List<Message> $msgList;
    public final /* synthetic */ CoroutineScope $scope;
    public final /* synthetic */ SessionInfo $sessionInfo;
    public final /* synthetic */ String $shootWay;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatPublishHelper$publishMsgListV2$currentJob$1(SessionInfo sessionInfo, List<Message> list, Function0<Unit> function0, Context context, CoroutineScope coroutineScope, Ref.ObjectRef<CircleLoadingDialog> objectRef, String str, String str2, String str3, Map<String, String> map, Continuation<? super FormatPublishHelper$publishMsgListV2$currentJob$1> continuation) {
        super(2, continuation);
        this.$sessionInfo = sessionInfo;
        this.$msgList = list;
        this.$dismissDialog = function0;
        this.$context = context;
        this.$scope = coroutineScope;
        this.$circleLoadingDialog = objectRef;
        this.$shootWay = str;
        this.$enterFrom = str2;
        this.$entranceFrom = str3;
        this.$mobExt = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FormatPublishHelper$publishMsgListV2$currentJob$1(this.$sessionInfo, this.$msgList, this.$dismissDialog, this.$context, this.$scope, this.$circleLoadingDialog, this.$shootWay, this.$enterFrom, this.$entranceFrom, this.$mobExt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.format.rips.publish.FormatPublishHelper$publishMsgListV2$currentJob$1$1", f = "FormatPublishHelper.kt", i = {0}, l = {184, 196}, m = "invokeSuspend", n = {"$this$withTimeout"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.im.format.rips.publish.FormatPublishHelper$publishMsgListV2$currentJob$1$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Long $avatarUid;
        public final /* synthetic */ Ref.ObjectRef<CircleLoadingDialog> $circleLoadingDialog;
        public final /* synthetic */ List<C2522909ns> $contentList;
        public final /* synthetic */ Context $context;
        public final /* synthetic */ Function0<Unit> $dismissDialog;
        public final /* synthetic */ String $enterFrom;
        public final /* synthetic */ String $entranceFrom;
        public final /* synthetic */ Map<String, String> $mobExt;
        public final /* synthetic */ SessionInfo $sessionInfo;
        public final /* synthetic */ String $shootWay;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref.ObjectRef<CircleLoadingDialog> objectRef, Long l, List<C2522909ns> list, Function0<Unit> function0, Context context, SessionInfo sessionInfo, String str, String str2, String str3, Map<String, String> map, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$circleLoadingDialog = objectRef;
            this.$avatarUid = l;
            this.$contentList = list;
            this.$dismissDialog = function0;
            this.$context = context;
            this.$sessionInfo = sessionInfo;
            this.$shootWay = str;
            this.$enterFrom = str2;
            this.$entranceFrom = str3;
            this.$mobExt = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$circleLoadingDialog, this.$avatarUid, this.$contentList, this.$dismissDialog, this.$context, this.$sessionInfo, this.$shootWay, this.$enterFrom, this.$entranceFrom, this.$mobExt, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.format.rips.publish.FormatPublishHelper$publishMsgListV2$currentJob$1$1$1", f = "FormatPublishHelper.kt", i = {}, l = {179}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.im.format.rips.publish.FormatPublishHelper$publishMsgListV2$currentJob$1$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02771 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Ref.ObjectRef<CircleLoadingDialog> $circleLoadingDialog;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02771(Ref.ObjectRef<CircleLoadingDialog> objectRef, Continuation<? super C02771> continuation) {
                super(2, continuation);
                this.$circleLoadingDialog = objectRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02771(this.$circleLoadingDialog, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @DebugMetadata(c = "com.ss.android.ugc.aweme.im.format.rips.publish.FormatPublishHelper$publishMsgListV2$currentJob$1$1$1$1", f = "FormatPublishHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.ss.android.ugc.aweme.im.format.rips.publish.FormatPublishHelper$publishMsgListV2$currentJob$1$1$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C02781 extends SuspendLambda implements Function3<FlowCollector<? super Integer>, Throwable, Continuation<? super Unit>, Object> {
                public /* synthetic */ Object L$0;
                public int label;

                public C02781(Continuation<? super C02781> continuation) {
                    super(3, continuation);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(FlowCollector<? super Integer> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                    C02781 c02781 = new C02781(continuation);
                    c02781.L$0 = th;
                    return c02781.invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        Object obj2 = this.L$0;
                        IMModuleTag iMModuleTag = IMModuleTag.FORMAT_PUBLISH;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("pollProgress error = ");
                        sb.append(obj2);
                        IMLog2.LJIIL(iMModuleTag, StringBuilderCache.release(sb));
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    List<Integer> list = C1745390vPa.LIZ;
                    Flow flowM3542catch = FlowKt.m3542catch(FlowKt.flow(new FormatPublishHelper$pollProgress$1(null)), new C02781(null));
                    final Ref.ObjectRef<CircleLoadingDialog> objectRef = this.$circleLoadingDialog;
                    FlowCollector flowCollector = new FlowCollector() { // from class: X.09Ax
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            int iIntValue = ((Number) obj2).intValue();
                            CircleLoadingDialog circleLoadingDialog = objectRef.element;
                            if (circleLoadingDialog != null) {
                                circleLoadingDialog.LIZJ(iIntValue);
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (flowM3542catch.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.format.rips.publish.FormatPublishHelper$publishMsgListV2$currentJob$1$1$2", f = "FormatPublishHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.im.format.rips.publish.FormatPublishHelper$publishMsgListV2$currentJob$1$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super C0LC8>, Throwable, Continuation<? super Unit>, Object> {
            public final /* synthetic */ CoroutineScope $$this$withTimeout;
            public final /* synthetic */ Context $context;
            public final /* synthetic */ Function0<Unit> $dismissDialog;
            public /* synthetic */ Object L$0;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(Function0<Unit> function0, Context context, CoroutineScope coroutineScope, Continuation<? super AnonymousClass2> continuation) {
                super(3, continuation);
                this.$dismissDialog = function0;
                this.$context = context;
                this.$$this$withTimeout = coroutineScope;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super C0LC8> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$dismissDialog, this.$context, this.$$this$withTimeout, continuation);
                anonymousClass2.L$0 = th;
                return anonymousClass2.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    IMLog2.LIZLLL(IMModuleTag.FORMAT_PUBLISH, "pollPublishInfo error", (Throwable) this.L$0);
                    this.$dismissDialog.invoke();
                    List<Integer> list = C1745390vPa.LIZ;
                    C1745390vPa.LIZJ(this.$context);
                    CoroutineScopeKt.cancel$default(this.$$this$withTimeout, null, 1, null);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            Object objWithContext = obj;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(objWithContext);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(objWithContext);
            } else {
                ResultKt.throwOnFailure(objWithContext);
                coroutineScope = (CoroutineScope) this.L$0;
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C02771(this.$circleLoadingDialog, null), 3, null);
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                FormatPublishHelper$publishMsgListV2$currentJob$1$1$publishId$1 formatPublishHelper$publishMsgListV2$currentJob$1$1$publishId$1 = new FormatPublishHelper$publishMsgListV2$currentJob$1$1$publishId$1(this.$avatarUid, this.$contentList, null);
                this.L$0 = coroutineScope;
                this.label = 1;
                objWithContext = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, formatPublishHelper$publishMsgListV2$currentJob$1$1$publishId$1, this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            long jLongValue = ((Number) objWithContext).longValue();
            List<Integer> list = C1745390vPa.LIZ;
            Flow flowM3542catch = FlowKt.m3542catch(FlowKt.flowOn(FlowKt.flow(new FormatPublishHelper$pollPublishInfo$1(jLongValue, null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), new AnonymousClass2(this.$dismissDialog, this.$context, coroutineScope, null));
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(jLongValue, this.$dismissDialog, this.$context, this.$sessionInfo, this.$shootWay, this.$enterFrom, this.$entranceFrom, this.$mobExt, coroutineScope);
            this.L$0 = null;
            this.label = 2;
            if (flowM3542catch.collect(anonymousClass3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* renamed from: com.ss.android.ugc.aweme.im.format.rips.publish.FormatPublishHelper$publishMsgListV2$currentJob$1$1$3, reason: invalid class name */
        /* loaded from: classes5.dex */
        public static final class AnonymousClass3<T> implements FlowCollector {
            public final /* synthetic */ long a;
            public final /* synthetic */ Function0<Unit> b;
            public final /* synthetic */ Context c;
            public final /* synthetic */ SessionInfo d;
            public final /* synthetic */ String e;
            public final /* synthetic */ String f;
            public final /* synthetic */ Map<String, String> g;
            public final /* synthetic */ CoroutineScope h;

            public AnonymousClass3(long j, Function0<Unit> function0, Context context, SessionInfo sessionInfo, String str, String str2, String str3, Map<String, String> map, CoroutineScope coroutineScope) {
                this.a = j;
                this.b = function0;
                this.c = context;
                this.d = sessionInfo;
                this.e = str;
                this.f = str3;
                this.g = map;
                this.h = coroutineScope;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(X.C0LC8 r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 457
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.format.rips.publish.FormatPublishHelper$publishMsgListV2$currentJob$1.AnonymousClass1.AnonymousClass3.emit(X.0LC8, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.aweme.im.format.rips.publish.FormatPublishHelper$publishMsgListV2$currentJob$1, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SingleSessionInfo singleSessionInfo;
        Long avatarUid;
        long jLIZ;
        final int i;
        Object obj2;
        AIPlogMsgContent aIPlogMsgContent;
        List<PlogElement> plogElements;
        PlogStreamContent plogStreamContent;
        TextContent textContent;
        final String text;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        FormatPublishHelper$publishMsgListV2$currentJob$1 formatPublishHelper$publishMsgListV2$currentJob$1WithTimeout = this;
        int i2 = formatPublishHelper$publishMsgListV2$currentJob$1WithTimeout.label;
        final int i3 = 1;
        try {
            try {
                try {
                    if (i2 != 0) {
                        if (i2 == 1) {
                            ResultKt.throwOnFailure(obj);
                            formatPublishHelper$publishMsgListV2$currentJob$1WithTimeout = formatPublishHelper$publishMsgListV2$currentJob$1WithTimeout;
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        SessionInfo sessionInfo = formatPublishHelper$publishMsgListV2$currentJob$1WithTimeout.$sessionInfo;
                        if (sessionInfo instanceof SingleSessionInfo) {
                            singleSessionInfo = (SingleSessionInfo) sessionInfo;
                        } else {
                            singleSessionInfo = null;
                        }
                        if (singleSessionInfo != null) {
                            avatarUid = singleSessionInfo.getAvatarUid();
                        } else {
                            avatarUid = null;
                        }
                        List<Message> list = formatPublishHelper$publishMsgListV2$currentJob$1WithTimeout.$msgList;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        for (Message message : list) {
                            List<Integer> list2 = C1745390vPa.LIZ;
                            if (message.isSelf()) {
                                i = 2;
                            } else {
                                i = 3;
                            }
                            if (message.getMsgType() == 7) {
                                BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
                                if (baseContentLIZ instanceof TextContent) {
                                    textContent = (TextContent) baseContentLIZ;
                                } else {
                                    textContent = null;
                                }
                                final String strValueOf = String.valueOf(message.getMsgId());
                                if (textContent == null || (text = textContent.getText()) == null) {
                                    text = "";
                                }
                                final long sender = message.getSender();
                                obj2 = new Object(strValueOf, text, i3, sender, i) { // from class: X.09ns

                                    @SerializedName("msg_id")
                                    public final String LIZ;

                                    @SerializedName(MiPushMessage.KEY_CONTENT)
                                    public final String LIZIZ;

                                    @SerializedName("content_type")
                                    public final int LIZJ;

                                    @SerializedName("uid")
                                    public final long LIZLLL;

                                    @SerializedName("role")
                                    public final int LJ;

                                    public final Object[] LIZ() {
                                        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
                                    }

                                    public final boolean equals(Object obj3) {
                                        if (this == obj3) {
                                            return true;
                                        }
                                        if (obj3 instanceof C2522909ns) {
                                            return CheckNpe.checkEqual(((C2522909ns) obj3).LIZ(), LIZ());
                                        }
                                        return false;
                                    }

                                    public final int hashCode() {
                                        return Objects.hash(LIZ());
                                    }

                                    public final String toString() {
                                        return CheckNpe.toStringFormat("FormatPublishMsgContent:%s,%s,%s,%s,%s", LIZ());
                                    }

                                    {
                                        Intrinsics.checkNotNullParameter(strValueOf, "msgId");
                                        Intrinsics.checkNotNullParameter(text, "content");
                                        this.LIZ = strValueOf;
                                        this.LIZIZ = text;
                                        this.LIZJ = i3;
                                        this.LIZLLL = sender;
                                        this.LJ = i;
                                    }
                                };
                            } else if (message.getMsgType() == 155) {
                                BaseContent baseContentLIZ2 = C576640Mcl.LIZ(message);
                                if (baseContentLIZ2 instanceof AIPlogMsgContent) {
                                    aIPlogMsgContent = (AIPlogMsgContent) baseContentLIZ2;
                                } else {
                                    aIPlogMsgContent = null;
                                }
                                StringBuilder sb = new StringBuilder("");
                                if (aIPlogMsgContent != null && (plogElements = aIPlogMsgContent.getPlogElements()) != null) {
                                    Iterator<T> it = plogElements.iterator();
                                    while (it.hasNext()) {
                                        PlogItemBaseContent realContent = ((PlogElement) it.next()).getRealContent();
                                        if (realContent instanceof PlogItemTextContent) {
                                            plogStreamContent = (PlogStreamContent) realContent;
                                        } else {
                                            plogStreamContent = null;
                                        }
                                        if (plogStreamContent != null) {
                                            sb.append(plogStreamContent.getTextOnly());
                                        }
                                    }
                                }
                                final String strValueOf2 = String.valueOf(message.getMsgId());
                                final String string = sb.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                final long sender2 = message.getSender();
                                obj2 = new Object(strValueOf2, string, i3, sender2, i) { // from class: X.09ns

                                    @SerializedName("msg_id")
                                    public final String LIZ;

                                    @SerializedName(MiPushMessage.KEY_CONTENT)
                                    public final String LIZIZ;

                                    @SerializedName("content_type")
                                    public final int LIZJ;

                                    @SerializedName("uid")
                                    public final long LIZLLL;

                                    @SerializedName("role")
                                    public final int LJ;

                                    public final Object[] LIZ() {
                                        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
                                    }

                                    public final boolean equals(Object obj3) {
                                        if (this == obj3) {
                                            return true;
                                        }
                                        if (obj3 instanceof C2522909ns) {
                                            return CheckNpe.checkEqual(((C2522909ns) obj3).LIZ(), LIZ());
                                        }
                                        return false;
                                    }

                                    public final int hashCode() {
                                        return Objects.hash(LIZ());
                                    }

                                    public final String toString() {
                                        return CheckNpe.toStringFormat("FormatPublishMsgContent:%s,%s,%s,%s,%s", LIZ());
                                    }

                                    {
                                        Intrinsics.checkNotNullParameter(strValueOf2, "msgId");
                                        Intrinsics.checkNotNullParameter(string, "content");
                                        this.LIZ = strValueOf2;
                                        this.LIZIZ = string;
                                        this.LIZJ = i3;
                                        this.LIZLLL = sender2;
                                        this.LJ = i;
                                    }
                                };
                            } else {
                                final String strValueOf3 = String.valueOf(message.getMsgId());
                                final String str = "异常消息";
                                final int i4 = 0;
                                final long sender3 = message.getSender();
                                obj2 = new Object(strValueOf3, str, i4, sender3, i) { // from class: X.09ns

                                    @SerializedName("msg_id")
                                    public final String LIZ;

                                    @SerializedName(MiPushMessage.KEY_CONTENT)
                                    public final String LIZIZ;

                                    @SerializedName("content_type")
                                    public final int LIZJ;

                                    @SerializedName("uid")
                                    public final long LIZLLL;

                                    @SerializedName("role")
                                    public final int LJ;

                                    public final Object[] LIZ() {
                                        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
                                    }

                                    public final boolean equals(Object obj3) {
                                        if (this == obj3) {
                                            return true;
                                        }
                                        if (obj3 instanceof C2522909ns) {
                                            return CheckNpe.checkEqual(((C2522909ns) obj3).LIZ(), LIZ());
                                        }
                                        return false;
                                    }

                                    public final int hashCode() {
                                        return Objects.hash(LIZ());
                                    }

                                    public final String toString() {
                                        return CheckNpe.toStringFormat("FormatPublishMsgContent:%s,%s,%s,%s,%s", LIZ());
                                    }

                                    {
                                        Intrinsics.checkNotNullParameter(strValueOf3, "msgId");
                                        Intrinsics.checkNotNullParameter(str, "content");
                                        this.LIZ = strValueOf3;
                                        this.LIZIZ = str;
                                        this.LIZJ = i4;
                                        this.LIZLLL = sender3;
                                        this.LJ = i;
                                    }
                                };
                            }
                            arrayList.add(obj2);
                        }
                        List<Integer> list3 = C1745390vPa.LIZ;
                        try {
                            String strLIZJ = C1737230vCQ.LIZJ("format_publish");
                            Intrinsics.checkNotNullExpressionValue(strLIZJ, "getResourcesFatherDir(...)");
                            C0HQ8.LJIIJ(strLIZJ);
                            jLIZ = ((C2371709Ay) ABFormatPublishV2ConfigSetting.LIZIZ.getValue()).LIZ() * 1000;
                            try {
                                try {
                                } catch (TimeoutCancellationException e) {
                                    e = e;
                                } catch (CancellationException e2) {
                                    e = e2;
                                } catch (Exception e3) {
                                    e = e3;
                                }
                            } catch (TimeoutCancellationException e4) {
                                e = e4;
                            } catch (Exception e5) {
                                e = e5;
                            }
                        } catch (TimeoutCancellationException e6) {
                            e = e6;
                        } catch (CancellationException e7) {
                            e = e7;
                        }
                        try {
                            AnonymousClass1 anonymousClass1 = new AnonymousClass1(formatPublishHelper$publishMsgListV2$currentJob$1WithTimeout.$circleLoadingDialog, avatarUid, arrayList, formatPublishHelper$publishMsgListV2$currentJob$1WithTimeout.$dismissDialog, formatPublishHelper$publishMsgListV2$currentJob$1WithTimeout.$context, formatPublishHelper$publishMsgListV2$currentJob$1WithTimeout.$sessionInfo, formatPublishHelper$publishMsgListV2$currentJob$1WithTimeout.$shootWay, formatPublishHelper$publishMsgListV2$currentJob$1WithTimeout.$enterFrom, formatPublishHelper$publishMsgListV2$currentJob$1WithTimeout.$entranceFrom, formatPublishHelper$publishMsgListV2$currentJob$1WithTimeout.$mobExt, null);
                            formatPublishHelper$publishMsgListV2$currentJob$1WithTimeout.label = 1;
                            formatPublishHelper$publishMsgListV2$currentJob$1WithTimeout = TimeoutKt.withTimeout(jLIZ, anonymousClass1, formatPublishHelper$publishMsgListV2$currentJob$1WithTimeout);
                            formatPublishHelper$publishMsgListV2$currentJob$1WithTimeout = formatPublishHelper$publishMsgListV2$currentJob$1WithTimeout;
                            if (formatPublishHelper$publishMsgListV2$currentJob$1WithTimeout == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } catch (TimeoutCancellationException e8) {
                            e = e8;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.ri.pu.FormatPublishHelper$publishMsgListV2$currentJob$1", "invokeSuspend", "kotlinx/coroutines/TimeoutCancellationException", ProfileManager.VERSION);
                            formatPublishHelper$publishMsgListV2$currentJob$1WithTimeout.$dismissDialog.invoke();
                            List<Integer> list4 = C1745390vPa.LIZ;
                            C1745390vPa.LIZJ(formatPublishHelper$publishMsgListV2$currentJob$1WithTimeout.$context);
                            IMLog2.LIZLLL(IMModuleTag.FORMAT_PUBLISH, "publishV2 error", e);
                            return Unit.INSTANCE;
                        } catch (CancellationException e9) {
                            e = e9;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.ri.pu.FormatPublishHelper$publishMsgListV2$currentJob$1", "invokeSuspend", "java/util/concurrent/CancellationException", ProfileManager.VERSION);
                            formatPublishHelper$publishMsgListV2$currentJob$1WithTimeout.$dismissDialog.invoke();
                            return Unit.INSTANCE;
                        } catch (Exception e10) {
                            e = e10;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.ri.pu.FormatPublishHelper$publishMsgListV2$currentJob$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                            formatPublishHelper$publishMsgListV2$currentJob$1WithTimeout.$dismissDialog.invoke();
                            List<Integer> list5 = C1745390vPa.LIZ;
                            C1745390vPa.LIZJ(formatPublishHelper$publishMsgListV2$currentJob$1WithTimeout.$context);
                            IMLog2.LIZLLL(IMModuleTag.FORMAT_PUBLISH, "publishV2 error", e);
                            CoroutineScopeKt.cancel$default(formatPublishHelper$publishMsgListV2$currentJob$1WithTimeout.$scope, null, 1, null);
                            return Unit.INSTANCE;
                        }
                    }
                } catch (TimeoutCancellationException e11) {
                    e = e11;
                }
            } catch (Exception e12) {
                e = e12;
            }
        } catch (CancellationException e13) {
            e = e13;
        }
        return Unit.INSTANCE;
    }
}
