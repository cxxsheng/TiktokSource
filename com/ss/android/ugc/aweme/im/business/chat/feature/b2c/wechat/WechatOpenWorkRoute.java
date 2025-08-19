package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat;

import X.C0HKD;
import X.C1713440ua3;
import X.C1723450uqC;
import X.C1724780usL;
import X.C1740710vI2;
import X.C1748690vUu;
import X.C1750190vXK;
import X.C2326108xE;
import X.C2326208xF;
import X.C2326308xG;
import X.C2326508xI;
import X.C559630LqQ;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.dialog.WechatWorkGuestGuideDialogFragment;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.dialog.WechatWorkMasterGuideDialogFragment;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.dialog.WechatWorkMasterListDialogFragment;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.model.WechatCALink;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.model.WechatPanelData;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.net.GetGuestEWechatPanelResponse;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.net.GetMasterEWechatPanelResponse;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.net.WechatWorkApi;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes29.dex */
public final class WechatOpenWorkRoute extends BaseActionbarRoute {
    public static final C1713440ua3 Companion = new Object() { // from class: X.0ua3
    };

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.WechatOpenWorkRoute$getWechatCard$1", f = "WechatOpenWorkRoute.kt", i = {}, l = {172}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.WechatOpenWorkRoute$getWechatCard$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Context $context;
        public final /* synthetic */ Map<String, String> $extra;
        public final /* synthetic */ String $toSecUid;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Map<String, String> map, Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$toSecUid = str;
            this.$extra = map;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$toSecUid, this.$extra, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.WechatOpenWorkRoute$getWechatCard$1$2", f = "WechatOpenWorkRoute.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.WechatOpenWorkRoute$getWechatCard$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Context $context;
            public final /* synthetic */ Exception $e;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(Context context, Exception exc, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$context = context;
                this.$e = exc;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$context, this.$e, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, this.$context, ((ApiServerException) this.$e).getErrorMsg(), null, null, 0, false, null, false, 252, null);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.WechatOpenWorkRoute$getWechatCard$1$1", f = "WechatOpenWorkRoute.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.WechatOpenWorkRoute$getWechatCard$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02651 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ GetGuestEWechatPanelResponse $response;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02651(GetGuestEWechatPanelResponse getGuestEWechatPanelResponse, Continuation<? super C02651> continuation) {
                super(2, continuation);
                this.$response = getGuestEWechatPanelResponse;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02651(this.$response, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.$response.LJJLIIIJLJLI() != null) {
                        C2326308xG c2326308xG = WechatWorkGuestGuideDialogFragment.Companion;
                        WechatPanelData wechatPanelDataLJJLIIIJLJLI = this.$response.LJJLIIIJLJLI();
                        String schema = this.$response.getSchema();
                        c2326308xG.getClass();
                        C2326308xG.LIZ(wechatPanelDataLJJLIIIJLJLI, schema);
                    } else {
                        IMModuleTag iMModuleTag = IMModuleTag.WECHAT_WORK;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getWechatCard error panelData null ");
                        sb.append(this.$response);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0066 A[Catch: Exception -> 0x007a, TRY_LEAVE, TryCatch #0 {Exception -> 0x007a, blocks: (B:12:0x0038, B:13:0x003b, B:15:0x0041, B:17:0x0047, B:21:0x0050, B:22:0x0066, B:9:0x0019), top: B:32:0x0009 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r12.label
                r5 = 0
                r4 = 1
                r7 = 0
                if (r0 == 0) goto L16
                if (r0 != r4) goto Le
                goto L38
            Le:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L16:
                kotlin.ResultKt.throwOnFailure(r13)
                com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.net.WechatWorkApi$Companion r0 = com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.net.WechatWorkApi.LIZ     // Catch: java.lang.Exception -> L7a
                r0.getClass()     // Catch: java.lang.Exception -> L7a
                kotlin.Lazy<com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.net.WechatWorkApi> r0 = com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.net.WechatWorkApi.Companion.LIZIZ     // Catch: java.lang.Exception -> L7a
                java.lang.Object r3 = r0.getValue()     // Catch: java.lang.Exception -> L7a
                com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.net.WechatWorkApi r3 = (com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.net.WechatWorkApi) r3     // Catch: java.lang.Exception -> L7a
                X.08xJ r2 = new X.08xJ     // Catch: java.lang.Exception -> L7a
                java.lang.String r1 = r12.$toSecUid     // Catch: java.lang.Exception -> L7a
                java.util.Map<java.lang.String, java.lang.String> r0 = r12.$extra     // Catch: java.lang.Exception -> L7a
                r2.<init>(r1, r0)     // Catch: java.lang.Exception -> L7a
                r12.label = r4     // Catch: java.lang.Exception -> L7a
                java.lang.Object r13 = r3.getGuestWechatPanel(r2, r12)     // Catch: java.lang.Exception -> L7a
                if (r13 != r6) goto L3b
                return r6
            L38:
                kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Exception -> L7a
            L3b:
                com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.net.GetGuestEWechatPanelResponse r13 = (com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.net.GetGuestEWechatPanelResponse) r13     // Catch: java.lang.Exception -> L7a
                int r0 = r13.status_code     // Catch: java.lang.Exception -> L7a
                if (r0 == 0) goto L66
                java.lang.String r0 = r13.getSchema()     // Catch: java.lang.Exception -> L7a
                if (r0 == 0) goto L4e
                int r0 = r0.length()     // Catch: java.lang.Exception -> L7a
                if (r0 == 0) goto L4e
                r4 = 0
            L4e:
                if (r4 != 0) goto L66
                com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.WECHAT_WORK     // Catch: java.lang.Exception -> L7a
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L7a
                java.lang.String r0 = "getWechatCard error "
                r1.append(r0)     // Catch: java.lang.Exception -> L7a
                r1.append(r13)     // Catch: java.lang.Exception -> L7a
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L7a
                com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r7)     // Catch: java.lang.Exception -> L7a
                goto Lac
            L66:
                kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()     // Catch: java.lang.Exception -> L7a
                kotlinx.coroutines.CoroutineScope r6 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)     // Catch: java.lang.Exception -> L7a
                com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.WechatOpenWorkRoute$getWechatCard$1$1 r9 = new com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.WechatOpenWorkRoute$getWechatCard$1$1     // Catch: java.lang.Exception -> L7a
                r9.<init>(r13, r7)     // Catch: java.lang.Exception -> L7a
                r10 = 3
                r8 = r7
                r11 = r7
                kotlinx.coroutines.BuildersKt.launch$default(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L7a
                goto Lac
            L7a:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.i.bu.cha.fea.b2.wechat.WechatOpenWorkRoute$getWechatCard$1"
                java.lang.String r2 = "invokeSuspend"
                java.lang.String r1 = "java/lang/Exception"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                boolean r0 = r4 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
                if (r0 == 0) goto Laf
                r0 = r4
                com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r0 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r0
                java.lang.String r0 = r0.getErrorMsg()
                boolean r0 = X.C1748690vUu.LIZ(r0)
                if (r0 == 0) goto Lac
                kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
                kotlinx.coroutines.CoroutineScope r6 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)
                com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.WechatOpenWorkRoute$getWechatCard$1$2 r9 = new com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.WechatOpenWorkRoute$getWechatCard$1$2
                android.content.Context r0 = r12.$context
                r9.<init>(r0, r4, r7)
                r10 = 3
                r8 = r7
                r11 = r7
                kotlinx.coroutines.BuildersKt.launch$default(r6, r7, r8, r9, r10, r11)
            Lac:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            Laf:
                r0 = 14
                X.C559630LqQ.LJI(r4, r5, r5, r0)
                goto Lac
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.WechatOpenWorkRoute.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.WechatOpenWorkRoute$sendWechatCard$1", f = "WechatOpenWorkRoute.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.WechatOpenWorkRoute$sendWechatCard$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes45.dex */
    public static final class C2431461 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $barId;
        public final /* synthetic */ Context $context;
        public final /* synthetic */ Conversation $conversation;
        public final /* synthetic */ String $extString;
        public final /* synthetic */ int $guideShowCount;
        public final /* synthetic */ String $source;
        public final /* synthetic */ String $toSecUid;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2431461(int i, Conversation conversation, String str, String str2, String str3, String str4, Context context, Continuation<? super C2431461> continuation) {
            super(2, continuation);
            this.$guideShowCount = i;
            this.$conversation = conversation;
            this.$toSecUid = str;
            this.$extString = str2;
            this.$source = str3;
            this.$barId = str4;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2431461(this.$guideShowCount, this.$conversation, this.$toSecUid, this.$extString, this.$source, this.$barId, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.WechatOpenWorkRoute$sendWechatCard$1$2", f = "WechatOpenWorkRoute.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.WechatOpenWorkRoute$sendWechatCard$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ String $barId;
            public final /* synthetic */ Context $context;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(Context context, String str, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$context = context;
                this.$barId = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$context, this.$barId, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    ChatStickTopBarApi chatStickTopBarApi = (ChatStickTopBarApi) RipsDslKt.getRipsService(this.$context, ChatStickTopBarApi.class, RipsScene.ChatRoom);
                    if (chatStickTopBarApi != null) {
                        chatStickTopBarApi.removeGlobal(this.$barId);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.WechatOpenWorkRoute$sendWechatCard$1$3", f = "WechatOpenWorkRoute.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.WechatOpenWorkRoute$sendWechatCard$1$3, reason: invalid class name */
        public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Context $context;
            public final /* synthetic */ Exception $e;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(Context context, Exception exc, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$context = context;
                this.$e = exc;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.$context, this.$e, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, this.$context, ((ApiServerException) this.$e).getErrorMsg(), null, null, 0, false, null, false, 252, null);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.WechatOpenWorkRoute$sendWechatCard$1$1", f = "WechatOpenWorkRoute.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.WechatOpenWorkRoute$sendWechatCard$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02661 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ String $barId;
            public final /* synthetic */ Context $context;
            public final /* synthetic */ String $extString;
            public final /* synthetic */ GetMasterEWechatPanelResponse $response;
            public final /* synthetic */ String $source;
            public final /* synthetic */ String $toSecUid;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02661(String str, Context context, GetMasterEWechatPanelResponse getMasterEWechatPanelResponse, String str2, String str3, String str4, Continuation<? super C02661> continuation) {
                super(2, continuation);
                this.$barId = str;
                this.$context = context;
                this.$response = getMasterEWechatPanelResponse;
                this.$toSecUid = str2;
                this.$source = str3;
                this.$extString = str4;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02661(this.$barId, this.$context, this.$response, this.$toSecUid, this.$source, this.$extString, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ChatStickTopBarApi chatStickTopBarApi;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!TextUtils.isEmpty(this.$barId) && (chatStickTopBarApi = (ChatStickTopBarApi) RipsDslKt.getRipsService(this.$context, ChatStickTopBarApi.class, RipsScene.ChatRoom)) != null) {
                        chatStickTopBarApi.removeGlobal(this.$barId);
                    }
                    if (this.$response.LJJLIIIJLJLI() != null) {
                        C2326208xF c2326208xF = WechatWorkMasterGuideDialogFragment.Companion;
                        String str = this.$toSecUid;
                        String str2 = this.$source;
                        WechatPanelData wechatPanelDataLJJLIIIJLJLI = this.$response.LJJLIIIJLJLI();
                        List<WechatCALink> list = this.$response.getList();
                        String str3 = this.$extString;
                        c2326208xF.getClass();
                        C2326208xF.LIZ(str, str2, wechatPanelDataLJJLIIIJLJLI, list, str3);
                    } else {
                        List<WechatCALink> list2 = this.$response.getList();
                        if (list2 != null && list2.size() == 1) {
                            if (C1748690vUu.LIZ(this.$response.status_msg)) {
                                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                                Context applicationContext = this.$context;
                                if (applicationContext == null) {
                                    applicationContext = C1740710vI2.LIZJ().getApplicationContext();
                                }
                                Intrinsics.checkNotNull(applicationContext);
                                DuxToastV2.makeShowSystemToast$default(duxToastV2, applicationContext, this.$response.status_msg, null, null, 0, false, null, false, 252, null);
                            }
                        } else {
                            C2326108xE c2326108xE = WechatWorkMasterListDialogFragment.Companion;
                            String str4 = this.$toSecUid;
                            String str5 = this.$source;
                            List<WechatCALink> list3 = this.$response.getList();
                            String str6 = this.$extString;
                            c2326108xE.getClass();
                            C2326108xE.LIZ(str4, str5, list3, str6);
                        }
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i;
            long conversationShortId;
            Object masterWechatPanel = obj;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            try {
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(masterWechatPanel);
                } else {
                    ResultKt.throwOnFailure(masterWechatPanel);
                    if (this.$guideShowCount > 0) {
                        i = 0;
                    } else {
                        i = 1;
                    }
                    WechatWorkApi.LIZ.getClass();
                    WechatWorkApi value = WechatWorkApi.Companion.LIZIZ.getValue();
                    Integer numBoxInt = Boxing.boxInt(i);
                    Conversation conversation = this.$conversation;
                    if (conversation != null) {
                        conversationShortId = conversation.getConversationShortId();
                    } else {
                        conversationShortId = -1;
                    }
                    C2326508xI c2326508xI = new C2326508xI(numBoxInt, Boxing.boxLong(conversationShortId), this.$toSecUid, this.$extString);
                    this.label = 1;
                    masterWechatPanel = value.getMasterWechatPanel(c2326508xI, this);
                    if (masterWechatPanel == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                GetMasterEWechatPanelResponse getMasterEWechatPanelResponse = (GetMasterEWechatPanelResponse) masterWechatPanel;
                if (getMasterEWechatPanelResponse.status_code == 0) {
                    if (C1748690vUu.LIZIZ(getMasterEWechatPanelResponse.getList())) {
                        if (getMasterEWechatPanelResponse.LJJLIIIJLJLI() != null) {
                            IMKevaConfig.Companion.getClass();
                            C1750190vXK.LIZ().setWechatWorkGuideShowCount(this.$source, this.$guideShowCount + 1);
                        }
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C02661(this.$barId, this.$context, getMasterEWechatPanelResponse, this.$toSecUid, this.$source, this.$extString, null), 3, null);
                    } else if (!TextUtils.isEmpty(this.$barId)) {
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass2(this.$context, this.$barId, null), 3, null);
                    }
                } else {
                    IMModuleTag iMModuleTag = IMModuleTag.WECHAT_WORK;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getMasterWechatPanel error ");
                    sb.append(getMasterEWechatPanelResponse);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.b2.wechat.WechatOpenWorkRoute$sendWechatCard$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                if (e instanceof ApiServerException) {
                    if (C1748690vUu.LIZ(((ApiServerException) e).getErrorMsg())) {
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass3(this.$context, e, null), 3, null);
                    }
                } else {
                    C559630LqQ.LJI(e, false, false, 14);
                }
            }
            return Unit.INSTANCE;
        }
    }

    private final void getWechatCard(Context context, String str, String str2) {
        boolean z;
        LinkedHashMap linkedHashMap;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && str2 != null && str2.length() != 0) {
            SessionInfo sessionInfo = getSessionInfo();
            if (sessionInfo instanceof SingleSessionInfo) {
                linkedHashMap = new LinkedHashMap();
                SingleSessionInfo singleSessionInfo = (SingleSessionInfo) sessionInfo;
                C1724780usL.LIZIZ(linkedHashMap, singleSessionInfo, singleSessionInfo.getSingleChatFromUser(), true, false);
                C1724780usL.LIZ(linkedHashMap, singleSessionInfo, 1);
            } else {
                linkedHashMap = null;
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass1(str, linkedHashMap, context, null), 3, null);
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.WECHAT_WORK, "getWechatCard toUserId empty", null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context == null) {
            return Boolean.TRUE;
        }
        if (!C0HKD.LIZ()) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, "网络异常，请稍后重试", null, null, 0, false, null, false, 252, null);
            return Boolean.TRUE;
        }
        String param = getParam("type");
        if (param != null) {
            int i = Integer.parseInt(param);
            String param2 = getParam("to_sec_uid");
            String param3 = getParam("conversation_id");
            String param4 = getParam("source");
            String param5 = getParam("ext");
            String param6 = getParam("bar_id");
            if (i != 0) {
                if (i != 1) {
                    IMModuleTag iMModuleTag = IMModuleTag.WECHAT_WORK;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("type =");
                    sb.append(i);
                    sb.append(" not support");
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                } else {
                    sendWechatCard(context, param2, param3, param4, param5, param6);
                }
            } else {
                getWechatCard(context, param2, param3);
            }
            return Boolean.TRUE;
        }
        return Boolean.TRUE;
    }

    private final void sendWechatCard(Context context, String str, String str2, String str3, String str4, String str5) {
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(str2);
            IMKevaConfig.Companion.getClass();
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new C2431461(C1750190vXK.LIZ().getWechatWorkGuideShowCount(str3), conversationLJII, str, str4, str3, str5, context, null), 3, null);
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.WECHAT_WORK, "sendWechatCard toSecUid empty", null);
    }
}
