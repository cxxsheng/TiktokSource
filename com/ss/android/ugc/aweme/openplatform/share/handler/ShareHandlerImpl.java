package com.ss.android.ugc.aweme.openplatform.share.handler;

import X.C0L8A;
import X.C0LDA;
import X.C0LEE;
import X.C0LEP;
import X.C0LER;
import X.C0LET;
import X.C0LEV;
import X.C0LEW;
import X.C0LF4;
import X.C0LF9;
import X.C0LFF;
import X.C0LFG;
import X.C0LG1;
import X.C0LG2;
import X.C535900KtF;
import X.C537720KwB;
import X.C543620LDp;
import X.C543630LDq;
import X.C543640LDr;
import X.C543650LDs;
import X.C543680LDv;
import X.C543690LDw;
import X.C543700LDx;
import X.C543710LDy;
import X.C543730LEa;
import X.C543980LEz;
import X.C544110LFm;
import X.InterfaceC544500LGz;
import Y.AComparatorS66S0000000_12;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.initializer.StorageManagerService;
import com.ss.android.ugc.aweme.openplatform.model.DYBaseRequest;
import com.ss.android.ugc.aweme.openplatform.model.Share$Request;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.android.ugc.aweme.openplatform.share.ShareException;
import com.ss.android.ugc.aweme.openplatform.share.ShareStage;
import com.ss.android.ugc.aweme.openplatform.share.handler.ShareHandlerImpl;
import com.ss.android.ugc.aweme.openplatform.utils.MediaContentHelper;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.IStorageManagerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.edit.GlobalStickersConfigDSL;
import com.ss.android.ugc.aweme.services.composer.edit.StickerDsl;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.sticker.GlobalStickersConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.NotImplementedError;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS40S0100100_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes5.dex */
public final class ShareHandlerImpl implements C0LDA {
    public static final /* synthetic */ int LIZJ = 0;
    public int LIZ;
    public C543980LEz LIZIZ;

    @Override // X.C0LDA
    public final boolean LJFF() {
        return false;
    }

    @Override // X.C0LDA
    public final boolean LJIIIIZZ(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        return true;
    }

    @Override // X.C0LDA
    public final boolean LJIIJ() {
        return true;
    }

    @Override // X.C0LDA
    public final boolean LJIILL(ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        return false;
    }

    @Override // X.C0LDA
    public final void LIZJ(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        C543980LEz c543980LEz = this.LIZIZ;
        if (c543980LEz != null) {
            c543980LEz.LIZ();
        }
    }

    @Override // X.C0LDA
    public final Single<ShareDataWrapService> LJ(ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        Single<ShareDataWrapService> singleJust = Single.just(wrap);
        Intrinsics.checkNotNullExpressionValue(singleJust, "just(...)");
        return singleJust;
    }

    @Override // X.C0LDA
    public final Single<C543730LEa> LJI(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        Single<C543730LEa> singleJust = Single.just(new C543730LEa());
        Intrinsics.checkNotNullExpressionValue(singleJust, "just(...)");
        return singleJust;
    }

    @Override // X.C0LDA
    public final Single<ShareDataWrapService> LJIIL(final ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        final C0LFF c0lff = wrap.LIZIZ;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Single<ShareDataWrapService> singleCreate = Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.openplatform.share.handler.ShareHandlerImpl$handleParams$1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<ShareDataWrapService> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(this.LIZ, wrap, c0lff, emitter, jCurrentTimeMillis, null), 2, null);
            }

            @DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.share.handler.ShareHandlerImpl$handleParams$1$1", f = "ShareHandlerImpl.kt", i = {0, 1}, l = {362, 378, 380}, m = "invokeSuspend", n = {"$this$launch", "asyncTask"}, s = {"L$0", "L$0"})
            /* renamed from: com.ss.android.ugc.aweme.openplatform.share.handler.ShareHandlerImpl$handleParams$1$1, reason: invalid class name */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                public final /* synthetic */ SingleEmitter<ShareDataWrapService> $emitter;
                public final /* synthetic */ C0LFF $shareData;
                public final /* synthetic */ long $startTime;
                public final /* synthetic */ ShareDataWrapService $wrap;
                public /* synthetic */ Object L$0;
                public Object L$1;
                public int label;
                public final /* synthetic */ ShareHandlerImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(ShareHandlerImpl shareHandlerImpl, ShareDataWrapService shareDataWrapService, C0LFF c0lff, SingleEmitter<ShareDataWrapService> singleEmitter, long j, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = shareHandlerImpl;
                    this.$wrap = shareDataWrapService;
                    this.$shareData = c0lff;
                    this.$emitter = singleEmitter;
                    this.$startTime = j;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$wrap, this.$shareData, this.$emitter, this.$startTime, continuation);
                    anonymousClass1.L$0 = obj;
                    return anonymousClass1;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:32:0x010e A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:33:0x010f  */
                /* JADX WARN: Removed duplicated region for block: B:37:0x013e A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:41:0x0169 A[Catch: Exception -> 0x016f, TRY_LEAVE, TryCatch #0 {Exception -> 0x016f, blocks: (B:38:0x013f, B:39:0x0142, B:41:0x0169, B:34:0x0111, B:35:0x0114, B:22:0x006c, B:23:0x006f, B:25:0x0077, B:27:0x0093, B:28:0x009f, B:30:0x00a2, B:12:0x002b, B:14:0x0035, B:16:0x0042, B:19:0x0053), top: B:48:0x000a }] */
                /* JADX WARN: Type inference failed for: r2v22, types: [java.util.List] */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                    /*
                        Method dump skipped, instructions count: 398
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.share.handler.ShareHandlerImpl$handleParams$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    @Override // X.C0LDA
    public final Single<ShareDataWrapService> LJIIZILJ(final ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        Single<ShareDataWrapService> singleCreate = Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.openplatform.share.handler.ShareHandlerImpl$handleAnchor$1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<ShareDataWrapService> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AnonymousClass1(this, wrap, it, null), 2, null);
            }

            @DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.share.handler.ShareHandlerImpl$handleAnchor$1$1", f = "ShareHandlerImpl.kt", i = {}, l = {253}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.ss.android.ugc.aweme.openplatform.share.handler.ShareHandlerImpl$handleAnchor$1$1, reason: invalid class name */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                public final /* synthetic */ SingleEmitter<ShareDataWrapService> $it;
                public final /* synthetic */ ShareDataWrapService $wrap;
                public int label;
                public final /* synthetic */ ShareHandlerImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(ShareHandlerImpl shareHandlerImpl, ShareDataWrapService shareDataWrapService, SingleEmitter<ShareDataWrapService> singleEmitter, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = shareHandlerImpl;
                    this.$wrap = shareDataWrapService;
                    this.$it = singleEmitter;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, this.$wrap, this.$it, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    C544110LFm c544110LFmLJ;
                    C544110LFm c544110LFmLJ2;
                    String str;
                    C0LG2 c0lg2LJ;
                    C0LER c0lerLIZJ;
                    C0LG2 c0lg2LJ2;
                    C0LER c0lerLIZJ2;
                    C0LG2 c0lg2LJ3;
                    C0LER c0lerLIZJ3;
                    C0LG2 c0lg2LJ4;
                    C0LER c0lerLIZJ4;
                    Integer numLIZ;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    boolean z = true;
                    try {
                        if (i != 0) {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        } else {
                            ResultKt.throwOnFailure(obj);
                            ShareHandlerImpl shareHandlerImpl = this.this$0;
                            ShareDataWrapService shareDataWrapService = this.$wrap;
                            this.label = 1;
                            shareHandlerImpl.getClass();
                            obj = ShareHandlerImpl.LJIJ(shareDataWrapService, this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        ((Boolean) obj).booleanValue();
                        if (C0LEE.LJII().LIZIZ() == 1) {
                            C543730LEa c543730LEa = this.$wrap.LIZIZ.LJJIJLIJ;
                            if (c543730LEa == null || (c0lg2LJ4 = c543730LEa.LJ()) == null || (c0lerLIZJ4 = c0lg2LJ4.LIZJ()) == null || (numLIZ = c0lerLIZJ4.LIZ()) == null || numLIZ.intValue() != 0) {
                                z = false;
                            }
                            if (z) {
                                C543730LEa c543730LEa2 = this.$wrap.LIZIZ.LJJIJLIJ;
                                C544110LFm c544110LFmLJ3 = null;
                                if (c543730LEa2 != null && (c0lg2LJ3 = c543730LEa2.LJ()) != null && (c0lerLIZJ3 = c0lg2LJ3.LIZJ()) != null) {
                                    c544110LFmLJ = c0lerLIZJ3.LJ();
                                } else {
                                    c544110LFmLJ = null;
                                }
                                if (c544110LFmLJ != null) {
                                    try {
                                        Gson gson = GsonUtil.getGson();
                                        C543730LEa c543730LEa3 = this.$wrap.LIZIZ.LJJIJLIJ;
                                        if (c543730LEa3 != null && (c0lg2LJ2 = c543730LEa3.LJ()) != null && (c0lerLIZJ2 = c0lg2LJ2.LIZJ()) != null) {
                                            c544110LFmLJ2 = c0lerLIZJ2.LJ();
                                        } else {
                                            c544110LFmLJ2 = null;
                                        }
                                        String json = gson.toJson(c544110LFmLJ2);
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("replace anchor info。before=");
                                        ShareContext shareContextLJII = this.$wrap.LIZIZ.LJII();
                                        if (shareContextLJII != null) {
                                            str = shareContextLJII.mAnchorInfo;
                                        } else {
                                            str = null;
                                        }
                                        sb.append(str);
                                        sb.append(" after=");
                                        C543730LEa c543730LEa4 = this.$wrap.LIZIZ.LJJIJLIJ;
                                        if (c543730LEa4 != null && (c0lg2LJ = c543730LEa4.LJ()) != null && (c0lerLIZJ = c0lg2LJ.LIZJ()) != null) {
                                            c544110LFmLJ3 = c0lerLIZJ.LJ();
                                        }
                                        sb.append(c544110LFmLJ3);
                                        C535900KtF.LJ("SHARE_ShareHandlerImpl", StringBuilderCache.release(sb));
                                        ShareContext shareContextLJII2 = this.$wrap.LIZIZ.LJII();
                                        if (shareContextLJII2 != null) {
                                            shareContextLJII2.mAnchorInfo = json;
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.sha.ha.ShareHandlerImpl$handleAnchor$1$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            }
                        }
                        ShareHandlerImpl shareHandlerImpl2 = this.this$0;
                        C0LFF c0lff = this.$wrap.LIZIZ;
                        shareHandlerImpl2.getClass();
                        ShareHandlerImpl.LJIJJLI(c0lff);
                        SingleEmitter<ShareDataWrapService> singleEmitter = this.$it;
                        Intrinsics.checkNotNull(singleEmitter);
                        SingleEmitter singleEmitterLIZIZ = C0LF4.LIZIZ(singleEmitter);
                        if (singleEmitterLIZIZ != null) {
                            singleEmitterLIZIZ.onSuccess(this.$wrap);
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.sha.ha.ShareHandlerImpl$handleAnchor$1$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                        SingleEmitter<ShareDataWrapService> singleEmitter2 = this.$it;
                        Intrinsics.checkNotNull(singleEmitter2);
                        SingleEmitter singleEmitterLIZIZ2 = C0LF4.LIZIZ(singleEmitter2);
                        if (singleEmitterLIZIZ2 != null) {
                            singleEmitterLIZIZ2.onError(e2);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    public static boolean LJIL(Uri uri) {
        try {
            return CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"http", "https"}), uri.getScheme());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.sha.ha.sha23", "isnet1ur", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }

    @Override // X.C0LDA
    public final boolean LJII(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        Iterator it = ((ArrayList) shareData.LJIIIIZZ).iterator();
        while (it.hasNext()) {
            if (!C537720KwB.LJ(shareData.LIZ, (Uri) it.next())) {
                shareData.LJJIZ = shareData.LIZ.getString(R.string.__res_0x7f11654e);
                shareData.LJJIL = 20010;
                return false;
            }
        }
        return true;
    }

    public static boolean LJIJI(ShareDataWrapService shareDataWrapService) {
        ArrayList<C543620LDp> arrayList;
        ArrayList<C543630LDq> arrayList2;
        HashSet hashSet = new HashSet();
        C543710LDy c543710LDy = shareDataWrapService.LIZIZ.LJJJI;
        if (c543710LDy != null && (arrayList2 = c543710LDy.LIZIZ) != null) {
            Iterator<C543630LDq> it = arrayList2.iterator();
            while (it.hasNext()) {
                C543630LDq next = it.next();
                String str = next.LJIIIZ;
                if (str != null && str.length() > 0) {
                    String str2 = next.LJIIIZ;
                    Intrinsics.checkNotNull(str2);
                    hashSet.add(str2);
                }
            }
        }
        C543700LDx c543700LDx = shareDataWrapService.LIZIZ.LJJJ;
        if (c543700LDx != null && (arrayList = c543700LDx.LJ) != null) {
            Iterator<C543620LDp> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C543620LDp next2 = it2.next();
                String str3 = next2.LIZIZ;
                if (str3 != null && str3.length() > 0) {
                    String str4 = next2.LIZIZ;
                    Intrinsics.checkNotNull(str4);
                    hashSet.add(str4);
                }
            }
        }
        return !hashSet.isEmpty();
    }

    @Override // X.C0LDA
    public final Single<Boolean> LIZ(final ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        C0LFF c0lff = wrap.LIZIZ;
        int i = c0lff.LJFF & 255;
        if (i != 1 && i != 2 && i != 3) {
            Single<Boolean> singleJust = Single.just(Boolean.TRUE);
            Intrinsics.checkNotNullExpressionValue(singleJust, "just(...)");
            return singleJust;
        }
        Iterator it = ((ArrayList) c0lff.LJIIIIZZ).iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (LJIL((Uri) it.next())) {
                z = true;
            }
        }
        if (!z) {
            Single<Boolean> singleJust2 = Single.just(Boolean.TRUE);
            Intrinsics.checkNotNullExpressionValue(singleJust2, "just(...)");
            return singleJust2;
        }
        Single<Boolean> singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0LEf
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<Boolean> emitter) {
                final boolean z2;
                int iIntValue;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
                    C535900KtF.LJ("SHARE_ShareHandlerImpl", "isNetworkAvailable false");
                    C0LFF c0lff2 = wrap.LIZIZ;
                    c0lff2.LJJIL = 20006;
                    c0lff2.LJJIZ = "网络错误";
                    SingleEmitter singleEmitterLIZIZ = C0LF4.LIZIZ(emitter);
                    if (singleEmitterLIZIZ != null) {
                        singleEmitterLIZIZ.onError(new ShareException(7, wrap.LIZIZ));
                        return;
                    }
                    return;
                }
                Context context = appContextManager.getApplicationContext();
                Intrinsics.checkNotNullParameter(context, "context");
                if (FileHelper.LJIILLIIL()) {
                    if (FileHelper.LJIILJJIL() < 20971520) {
                        MainThreadExecutor.INSTANCE.LIZ(1000L, new Runnable() { // from class: X.0LEh
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                IStorageManagerService iStorageManagerServiceLIZ = StorageManagerService.LIZ();
                                Intrinsics.checkNotNull(iStorageManagerServiceLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.services.IStorageManagerService");
                                iStorageManagerServiceLIZ.showStorageFullDialog();
                            }
                        });
                        DmtToast.makeNegativeToast(context, R.string.__res_0x7f1177cf).show();
                    } else {
                        final ArrayList arrayList = new ArrayList(wrap.LIZIZ.LJIIIIZZ);
                        final HashMap map = new HashMap();
                        ShareHandlerImpl shareHandlerImpl = this;
                        Iterator it2 = arrayList.iterator();
                        int i2 = 0;
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            Uri uri = (Uri) next;
                            shareHandlerImpl.getClass();
                            boolean zLJIL = ShareHandlerImpl.LJIL(uri);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("index=");
                            sb.append(i2);
                            sb.append(" uri=");
                            sb.append(uri);
                            sb.append(" isNetResource=");
                            sb.append(zLJIL);
                            C535900KtF.LIZ("SHARE_ShareHandlerImpl", StringBuilderCache.release(sb));
                            if (zLJIL) {
                                map.put(uri.toString(), new C543770LEe(uri));
                            }
                            i2 = i3;
                        }
                        if (map.size() == 0) {
                            emitter.onSuccess(Boolean.TRUE);
                            return;
                        }
                        Set<String> setKeySet = map.keySet();
                        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                        ShareDataWrapService shareDataWrapService = wrap;
                        int i4 = 0;
                        for (String str : setKeySet) {
                            Lazy<MediaContentHelper> lazy = MediaContentHelper.LIZJ;
                            MediaContentHelper mediaContentHelperLIZ = C543820LEj.LIZ();
                            FragmentActivity context2 = shareDataWrapService.LIZIZ.LIZ;
                            Uri uri2 = Uri.parse(str);
                            Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                            mediaContentHelperLIZ.getClass();
                            Intrinsics.checkNotNullParameter(context2, "context");
                            Integer num = mediaContentHelperLIZ.LIZ(context2, uri2).LIZIZ;
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            i4 += iIntValue;
                        }
                        C0LFF c0lff3 = wrap.LIZIZ;
                        if ((c0lff3.LJFF & 255) == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ((ArrayList) c0lff3.LJIIIIZZ).clear();
                        this.LIZIZ = new C543980LEz();
                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        objectRef.element = (T) new AtomicInteger(0);
                        final ShareHandlerImpl shareHandlerImpl2 = this;
                        final ShareDataWrapService shareDataWrapService2 = wrap;
                        C0LF1 c0lf1 = new C0LF1() { // from class: X.0LEc
                            @Override // X.C0LF1
                            public final void onCancel() {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("onCancel uri=");
                                sb2.append(arrayList);
                                C535900KtF.LJ("SHARE_ShareHandlerImpl", StringBuilderCache.release(sb2));
                            }

                            @Override // X.C0LF1
                            public final void onProgress(int i5) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("download progress:");
                                sb2.append(i5);
                                C535900KtF.LIZ("SHARE_ShareHandlerImpl", StringBuilderCache.release(sb2));
                                shareDataWrapService2.LIZIZ.LJIILLIIL(ShareStage.CHECKOUT_URI, i5);
                                if (emitter.isDisposed()) {
                                    ShareHandlerImpl shareHandlerImpl3 = shareHandlerImpl2;
                                    if (shareHandlerImpl3.LIZ == 0) {
                                        shareHandlerImpl3.LIZ = 3;
                                    }
                                }
                            }

                            @Override // X.C0LF1
                            public final void onError(String errorMsg) {
                                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("download file fail:");
                                sb2.append(errorMsg);
                                C535900KtF.LJ("SHARE_ShareHandlerImpl", StringBuilderCache.release(sb2));
                                shareHandlerImpl2.LIZ = 4;
                                C0LFF c0lff4 = shareDataWrapService2.LIZIZ;
                                c0lff4.LJJIL = 20026;
                                c0lff4.LJJIZ = "文件下载失败";
                                SingleEmitter<Boolean> singleEmitter = emitter;
                                Intrinsics.checkNotNull(singleEmitter);
                                SingleEmitter singleEmitterLIZIZ2 = C0LF4.LIZIZ(singleEmitter);
                                if (singleEmitterLIZIZ2 != null) {
                                    singleEmitterLIZIZ2.onError(new ShareException(5, shareDataWrapService2.LIZIZ));
                                }
                                C543980LEz c543980LEz = shareHandlerImpl2.LIZIZ;
                                if (c543980LEz != null) {
                                    c543980LEz.LIZ();
                                }
                            }

                            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                            java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
                            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
                            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
                            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
                            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
                             */
                            /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
                            @Override // X.C0LF1
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void onSuccess(java.lang.String r14, java.lang.String r15) {
                                /*
                                    Method dump skipped, instructions count: 396
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C543750LEc.onSuccess(java.lang.String, java.lang.String):void");
                            }
                        };
                        C543980LEz c543980LEz = shareHandlerImpl2.LIZIZ;
                        if (c543980LEz != null) {
                            Set setKeySet2 = map.keySet();
                            Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
                            c543980LEz.LIZIZ(CollectionsKt___CollectionsKt.toList(setKeySet2), i4, c0lf1);
                            return;
                        }
                        return;
                    }
                }
                C535900KtF.LJ("SHARE_ShareHandlerImpl", "checkSdCardAvailable false");
                C0LFF c0lff4 = wrap.LIZIZ;
                c0lff4.LJJIL = 20024;
                c0lff4.LJJIZ = "SD卡不可用";
                SingleEmitter singleEmitterLIZIZ2 = C0LF4.LIZIZ(emitter);
                if (singleEmitterLIZIZ2 != null) {
                    singleEmitterLIZIZ2.onError(new ShareException(17, wrap.LIZIZ));
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x004c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // X.C0LDA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.Single<java.lang.Boolean> LJIILIIL(com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService r8) {
        /*
            r7 = this;
            java.lang.String r0 = "wrap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.0LFF r0 = r8.LIZIZ
            X.0LDy r0 = r0.LJJJI
            r2 = 0
            java.lang.String r5 = "1"
            java.lang.String r4 = "isneesto2pe"
            java.lang.String r3 = "c.s.a.u.aw.o.sha.ha.sha23"
            if (r0 == 0) goto L46
            java.util.ArrayList<X.0LDr> r0 = r0.LIZJ
            if (r0 == 0) goto L46
            java.util.Iterator r6 = r0.iterator()
        L1a:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L46
            java.lang.Object r0 = r6.next()
            X.0LDr r0 = (X.C543640LDr) r0
            java.lang.String r0 = r0.LJIIIZ     // Catch: java.lang.NullPointerException -> L3f
            android.net.Uri r1 = android.net.Uri.parse(r0)     // Catch: java.lang.NullPointerException -> L3f
            java.util.List<java.lang.String> r0 = com.ss.android.ugc.aweme.openplatform.share.Utils.LIZ     // Catch: java.lang.NullPointerException -> L3f
            boolean r0 = com.ss.android.ugc.aweme.openplatform.share.Utils.LJIIIIZZ(r1)     // Catch: java.lang.NullPointerException -> L3f
            if (r0 == 0) goto L69
            X.0LFF r0 = r8.LIZIZ     // Catch: java.lang.NullPointerException -> L3f
            androidx.fragment.app.FragmentActivity r0 = r0.LIZ     // Catch: java.lang.NullPointerException -> L3f
            boolean r0 = com.ss.android.ugc.aweme.openplatform.share.Utils.LIZJ(r0, r1)     // Catch: java.lang.NullPointerException -> L3f
            if (r0 != 0) goto L69
            goto L1a
        L3f:
            r1 = move-exception
            java.lang.String r0 = "java/lang/NullPointerException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)
            goto L69
        L46:
            X.0LFF r0 = r8.LIZIZ
            java.lang.String r0 = r0.LJJJZ
            if (r0 == 0) goto L78
            android.net.Uri r1 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> L63
            java.util.List<java.lang.String> r0 = com.ss.android.ugc.aweme.openplatform.share.Utils.LIZ     // Catch: java.lang.Exception -> L63
            boolean r0 = com.ss.android.ugc.aweme.openplatform.share.Utils.LJIIIIZZ(r1)     // Catch: java.lang.Exception -> L63
            if (r0 == 0) goto L69
            X.0LFF r0 = r8.LIZIZ     // Catch: java.lang.Exception -> L63
            androidx.fragment.app.FragmentActivity r0 = r0.LIZ     // Catch: java.lang.Exception -> L63
            boolean r0 = com.ss.android.ugc.aweme.openplatform.share.Utils.LIZJ(r0, r1)     // Catch: java.lang.Exception -> L63
            if (r0 != 0) goto L69
            goto L78
        L63:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)
        L69:
            java.util.List<java.lang.String> r0 = com.ss.android.ugc.aweme.openplatform.share.Utils.LIZ
            X.0LFF r0 = r8.LIZIZ
            androidx.fragment.app.FragmentActivity r1 = r0.LIZ
            int r0 = r0.LJFF
            r0 = r0 & 255(0xff, float:3.57E-43)
            io.reactivex.Single r0 = com.ss.android.ugc.aweme.openplatform.share.Utils.LJ(r0, r1, r2)
            return r0
        L78:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            io.reactivex.Single r0 = io.reactivex.Single.just(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.share.handler.ShareHandlerImpl.LJIILIIL(com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService):io.reactivex.Single");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0LEN] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0LES] */
    /* JADX WARN: Type inference failed for: r8v1, types: [X.0LET] */
    /* JADX WARN: Type inference failed for: r8v3, types: [X.0LET] */
    @Override // X.C0LDA
    public final C0LG1 LJIILLIIL(C0LFF shareData) {
        boolean z;
        C0LET c0let;
        Bundle bundle;
        String strLIZ;
        String strLIZIZ;
        String strLIZJ;
        String str;
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        if (shareData.LJIIIZ.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        String string = null;
        if (z) {
            ?? r8 = new Object() { // from class: X.0LET

                @SerializedName("client_key")
                public String LIZ;

                @SerializedName("music_id")
                public String LIZIZ;

                public final void LIZ(String str2) {
                    this.LIZ = str2;
                }

                public final void LIZIZ(String str2) {
                    this.LIZIZ = str2;
                }
            };
            r8.LIZ(shareData.LJ);
            r8.LIZIZ(shareData.LJIIIZ);
            c0let = r8;
        } else {
            C0LFG c0lfg = shareData.LJJJIL;
            if (c0lfg != null) {
                ?? r82 = new Object() { // from class: X.0LET

                    @SerializedName("client_key")
                    public String LIZ;

                    @SerializedName("music_id")
                    public String LIZIZ;

                    public final void LIZ(String str2) {
                        this.LIZ = str2;
                    }

                    public final void LIZIZ(String str2) {
                        this.LIZIZ = str2;
                    }
                };
                r82.LIZ(shareData.LJ);
                r82.LIZIZ(c0lfg.LIZ);
                c0let = r82;
            } else {
                c0let = null;
            }
        }
        C0LEV c0lev = new C0LEV();
        c0lev.LIZ(shareData.LJ);
        C0LG1 c0lg1 = new C0LG1(null, null, c0let, c0lev, null);
        if (StringUtilsKt.isNonNullOrEmpty(shareData.LJJIIZI)) {
            c0lg1.LJ(new C0LEW(shareData.LJ, shareData.LJJIIZI));
        }
        if (C0LEE.LJII().LIZ() == 1 && shareData.LJI() != null) {
            ?? r1 = new Object() { // from class: X.0LEN

                @SerializedName("client_key")
                public String LIZ;

                @SerializedName("micro_app_url")
                public String LIZIZ;

                @SerializedName("micro_app_title")
                public String LIZJ;

                @SerializedName("micro_app_id")
                public String LIZLLL;

                @SerializedName("task_id")
                public Long LJ;

                @SerializedName("agent_client_key")
                public String LJFF;

                @SerializedName(Scene.SCENE_SERVICE)
                public Integer LJI;

                @SerializedName("third_app_schema")
                public String LJII;

                public final void LIZ(String str2) {
                    this.LJFF = str2;
                }

                public final void LIZIZ(String str2) {
                    this.LIZ = str2;
                }

                public final void LIZJ(String str2) {
                    this.LIZLLL = str2;
                }

                public final void LIZLLL(String str2) {
                    this.LIZJ = str2;
                }

                public final void LJ(String str2) {
                    this.LIZIZ = str2;
                }

                public final void LJFF(Integer num) {
                    this.LJI = num;
                }

                public final void LJI(Long l) {
                    this.LJ = l;
                }

                public final void LJII(String str2) {
                    this.LJII = str2;
                }
            };
            r1.LIZIZ(shareData.LJ);
            C0LEP c0lepLJI = shareData.LJI();
            if (c0lepLJI != null) {
                strLIZ = c0lepLJI.LIZ();
            } else {
                strLIZ = null;
            }
            r1.LIZJ(strLIZ);
            C0LEP c0lepLJI2 = shareData.LJI();
            if (c0lepLJI2 != null) {
                strLIZIZ = c0lepLJI2.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            r1.LIZLLL(strLIZIZ);
            C0LEP c0lepLJI3 = shareData.LJI();
            if (c0lepLJI3 != null) {
                strLIZJ = c0lepLJI3.LIZJ();
            } else {
                strLIZJ = null;
            }
            r1.LJ(strLIZJ);
            if ((shareData.LJIJJLI & 15) == 0) {
                r1.LJI(shareData.LJJIJIL);
                r1.LIZ(shareData.LJJIJL);
                r1.LJFF(1);
            }
            if ((shareData.LJIJJLI & 15) == 1) {
                r1.LJFF(2);
                C0LEP c0lepLJI4 = shareData.LJI();
                if (c0lepLJI4 != null) {
                    str = c0lepLJI4.LJ;
                } else {
                    str = null;
                }
                r1.LJII(str);
            }
            c0lg1.LJFF(r1);
        }
        ?? r2 = new Object() { // from class: X.0LES

            @SerializedName("client_key")
            public String LIZ;

            @SerializedName(MiPushMessage.KEY_EXTRA)
            public String LIZIZ;

            public final void LIZ(String str2) {
                this.LIZIZ = str2;
            }

            public final void LIZIZ(String str2) {
                this.LIZ = str2;
            }
        };
        r2.LIZIZ(shareData.LJ);
        Share$Request share$Request = shareData.LJJIJ;
        if (share$Request != null && (bundle = ((DYBaseRequest) share$Request).extras) != null) {
            string = bundle.getString("open_anchor_extra");
        }
        r2.LIZ(string);
        c0lg1.LIZLLL(r2);
        return c0lg1;
    }

    public static void LJIJJLI(C0LFF c0lff) {
        boolean z;
        String str;
        String str2;
        String str3;
        String poiId;
        String str4;
        String poiName;
        String str5;
        String str6;
        ShareContext shareContextLJII = c0lff.LJII();
        if (shareContextLJII != null && (str6 = shareContextLJII.mMicroAppInfo) != null && str6.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        String str7 = null;
        if (z) {
            try {
                ShareContext shareContextLJII2 = c0lff.LJII();
                if (shareContextLJII2 != null) {
                    str = shareContextLJII2.mMicroAppInfo;
                } else {
                    str = null;
                }
                if (((C0LEP) GsonUtil.fromJson(str, C0LEP.class)) != null) {
                    StringBuilder sb = new StringBuilder("采用小程序锚点=");
                    ShareContext shareContextLJII3 = c0lff.LJII();
                    if (shareContextLJII3 != null) {
                        str2 = shareContextLJII3.mMicroAppInfo;
                    } else {
                        str2 = null;
                    }
                    sb.append(str2);
                    sb.append("，剔除poi=");
                    sb.append(c0lff.LJJIIJZLJL);
                    sb.append(",普通锚点=");
                    ShareContext shareContextLJII4 = c0lff.LJII();
                    if (shareContextLJII4 != null) {
                        str3 = shareContextLJII4.mAnchorInfo;
                    } else {
                        str3 = null;
                    }
                    sb.append(str3);
                    C535900KtF.LJ("SHARE_ShareHandlerImpl", sb.toString());
                    ShareContext shareContextLJII5 = c0lff.LJII();
                    if (shareContextLJII5 != null) {
                        shareContextLJII5.mAnchorInfo = null;
                    }
                    c0lff.LJJIIZ = null;
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.sha.ha.sha23", "hanci", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        ShareContext shareContextLJII6 = c0lff.LJII();
        if (shareContextLJII6 != null) {
            shareContextLJII6.mMicroAppInfo = null;
        }
        PoiDetail poiDetail = c0lff.LJJIIZ;
        if (poiDetail != null) {
            poiId = poiDetail.getPoiId();
        } else {
            poiId = null;
        }
        if (!TextUtils.isEmpty(poiId)) {
            PoiDetail poiDetail2 = c0lff.LJJIIZ;
            if (poiDetail2 != null) {
                poiName = poiDetail2.getPoiName();
            } else {
                poiName = null;
            }
            if (!TextUtils.isEmpty(poiName)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("采用poi=");
                sb2.append(c0lff.LJJIIJZLJL);
                sb2.append("剔除普通锚点=");
                ShareContext shareContextLJII7 = c0lff.LJII();
                if (shareContextLJII7 != null) {
                    str5 = shareContextLJII7.mAnchorInfo;
                } else {
                    str5 = null;
                }
                sb2.append(str5);
                C535900KtF.LJ("SHARE_ShareHandlerImpl", StringBuilderCache.release(sb2));
                ShareContext shareContextLJII8 = c0lff.LJII();
                if (shareContextLJII8 != null) {
                    shareContextLJII8.mAnchorInfo = null;
                    return;
                }
                return;
            }
        }
        c0lff.LJJIIZ = null;
        ShareContext shareContextLJII9 = c0lff.LJII();
        if (shareContextLJII9 != null && (str4 = shareContextLJII9.mAnchorInfo) != null && str4.length() > 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("采用普通锚点=");
            ShareContext shareContextLJII10 = c0lff.LJII();
            if (shareContextLJII10 != null) {
                str7 = shareContextLJII10.mAnchorInfo;
            }
            sb3.append(str7);
            C535900KtF.LJ("SHARE_ShareHandlerImpl", StringBuilderCache.release(sb3));
        }
        C535900KtF.LJ("SHARE_ShareHandlerImpl", "无锚点");
    }

    @Override // X.C0LDA
    public final void LJIIJJI(Bundle extra, C0LFF shareData) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        ShareContext shareContextLJII = shareData.LJII();
        if (shareContextLJII != null) {
            extra.putSerializable("open_platform_share_context", shareContextLJII);
        }
    }

    @Override // X.C0LDA
    public final Single<ShareDataWrapService> LIZIZ(final ShareDataWrapService wrap, final InterfaceC544500LGz interfaceC544500LGz) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        final C0LFF c0lff = wrap.LIZIZ;
        List<C0LF9> listLJ = c0lff.LJ();
        if (listLJ.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(listLJ, new AComparatorS66S0000000_12(11));
        }
        Single<ShareDataWrapService> singleCreate = Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.openplatform.share.handler.ShareHandlerImpl$checkShare$2
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<ShareDataWrapService> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                final ShareDataWrapService shareDataWrapService = wrap;
                IExternalService iExternalService = shareDataWrapService.LIZ;
                final C0LFF c0lff2 = c0lff;
                FragmentActivity fragmentActivity = c0lff2.LIZ;
                final InterfaceC544500LGz interfaceC544500LGz2 = interfaceC544500LGz;
                iExternalService.asyncService(fragmentActivity, "handle_share_process", new IExternalService.ServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.openplatform.share.handler.ShareHandlerImpl$checkShare$2.1
                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onOK() {
                    }

                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onDismiss() {
                        IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
                    }

                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onFailed() {
                        C535900KtF.LJ("SHARE_ShareHandlerImpl", "IExternalService load fail");
                        c0lff2.LIZ().add("async_service_faild");
                        c0lff2.LJJIL = 20016;
                        SingleEmitter<ShareDataWrapService> singleEmitter = emitter;
                        Intrinsics.checkNotNull(singleEmitter);
                        SingleEmitter singleEmitterLIZIZ = C0LF4.LIZIZ(singleEmitter);
                        if (singleEmitterLIZIZ != null) {
                            singleEmitterLIZIZ.onError(new ShareException(15, c0lff2));
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onLoad(AsyncAVService service, long j) {
                        Intrinsics.checkNotNullParameter(service, "service");
                        C535900KtF.LJ("SHARE_ShareHandlerImpl", "IExternalService load success");
                        ShareContext shareContextLJII = c0lff2.LJII();
                        if (shareContextLJII != null) {
                            shareContextLJII.openShareExtra = c0lff2.LJIL.LJIJ();
                        }
                        String strLIZLLL = shareDataWrapService.LIZIZ.LIZLLL();
                        C0LDA c0ldaLJIIIIZZ = c0lff2.LJIIIIZZ();
                        C0LFF c0lff3 = c0lff2;
                        FragmentActivity fragmentActivity2 = c0lff3.LIZ;
                        ShareDataWrapService shareDataWrapService2 = shareDataWrapService;
                        ShareContext shareContextLJII2 = c0lff3.LJII();
                        Intrinsics.checkNotNull(shareContextLJII2);
                        c0ldaLJIIIIZZ.LIZLLL(fragmentActivity2, shareDataWrapService2, shareContextLJII2, strLIZLLL, service, interfaceC544500LGz2, new ALambdaS485S0200000_12((SingleEmitter) emitter, (SingleEmitter<ShareDataWrapService>) shareDataWrapService, (ShareDataWrapService) 218), new ALambdaS485S0200000_12((SingleEmitter) emitter, (SingleEmitter<ShareDataWrapService>) c0lff2, (C0LFF) 219));
                    }
                });
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    public static Object LJIJJ(String str, Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        try {
            ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getContactService().LJJJJZI(str, "", "third_app_from_open_platform", true, new ALambdaS40S0100100_12(System.currentTimeMillis(), (long) safeContinuation, (Continuation<? super IMUser>) 22));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.sha.ha.sha23", "gimus", "java/lang/Exception", ProfileManager.VERSION);
            C535900KtF.LIZLLL("SHARE_ShareHandlerImpl", e);
            Result.m1866constructorimpl(null);
            safeContinuation.resumeWith(null);
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0154 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0194  */
    /* JADX WARN: Type inference failed for: r11v2, types: [X.0LEp] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LJIJ(final com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 578
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.share.handler.ShareHandlerImpl.LJIJ(com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.C0LDA
    public final void LJIIIZ(int i, VideoComposer videoComposer, ShareDataWrapService wrap) {
        C543710LDy c543710LDy;
        C543690LDw c543690LDw;
        C543710LDy c543710LDy2;
        C543680LDv c543680LDv;
        ArrayList<C543640LDr> arrayList;
        ArrayList<C543630LDq> arrayList2;
        ArrayList<C543650LDs> arrayList3;
        Intrinsics.checkNotNullParameter(videoComposer, "videoComposer");
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        if ((i & 1) != 0) {
            if (!C0LEE.LJ()) {
                C535900KtF.LJ("ShareHandler", "OpenPlatformShareSetting.hashTagStickerOpen = false");
            } else {
                C543710LDy c543710LDy3 = wrap.LIZIZ.LJJJI;
                if (c543710LDy3 != null && (arrayList3 = c543710LDy3.LIZ) != null) {
                    ArrayList arrayList4 = new ArrayList();
                    Iterator<C543650LDs> it = arrayList3.iterator();
                    while (it.hasNext()) {
                        C543650LDs next = it.next();
                        if (next.LIZIZ()) {
                            arrayList4.add(next);
                        }
                    }
                    Iterator it2 = arrayList4.iterator();
                    while (it2.hasNext()) {
                        videoComposer.hashTagSticker(new ALambdaS896S0100000_12((C543650LDs) it2.next(), 655));
                    }
                }
            }
        }
        if ((i & 2) == 2) {
            if (!C0LEE.LJFF()) {
                C535900KtF.LJ("ShareHandler", "OpenPlatformShareSetting.mentionStickerOpen =false");
            } else {
                C543710LDy c543710LDy4 = wrap.LIZIZ.LJJJI;
                if (c543710LDy4 != null && (arrayList2 = c543710LDy4.LIZIZ) != null) {
                    ArrayList arrayList5 = new ArrayList();
                    Iterator<C543630LDq> it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        C543630LDq next2 = it3.next();
                        if (next2.LIZIZ()) {
                            arrayList5.add(next2);
                        }
                    }
                    Iterator it4 = arrayList5.iterator();
                    while (it4.hasNext()) {
                        videoComposer.mentionSticker(new ALambdaS896S0100000_12((C543630LDq) it4.next(), 656));
                    }
                }
            }
        }
        if ((i & 4) == 4) {
            if (!C0LEE.LIZIZ()) {
                C535900KtF.LJ("ShareHandler", "OpenPlatformShareSetting.customStickerOpen = false");
            } else {
                C543710LDy c543710LDy5 = wrap.LIZIZ.LJJJI;
                if (c543710LDy5 != null && (arrayList = c543710LDy5.LIZJ) != null) {
                    ArrayList arrayList6 = new ArrayList();
                    Iterator<C543640LDr> it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        C543640LDr next3 = it5.next();
                        if (next3.LIZIZ()) {
                            arrayList6.add(next3);
                        }
                    }
                    Iterator it6 = arrayList6.iterator();
                    while (it6.hasNext()) {
                        videoComposer.customSticker(new ALambdaS896S0100000_12((C543640LDr) it6.next(), 657));
                    }
                }
            }
        }
        if ((i & 8) == 8 && (c543710LDy2 = wrap.LIZIZ.LJJJI) != null && (c543680LDv = c543710LDy2.LIZLLL) != null && c543680LDv.LIZIZ()) {
            videoComposer.poiSticker(new ALambdaS896S0100000_12(c543680LDv, 658));
        }
        if ((i & 16) == 16 && (c543710LDy = wrap.LIZIZ.LJJJI) != null && (c543690LDw = c543710LDy.LJ) != null && InfiniShareHelperKt.LJFF(c543690LDw)) {
            videoComposer.flashSticker(new ALambdaS896S0100000_12(c543690LDw, 654));
        }
    }

    @Override // X.C0LDA
    public final void LJIILJJIL(int i, Creation creation, ShareDataWrapService wrap) {
        C543710LDy c543710LDy;
        C543690LDw c543690LDw;
        EditorComposer infiniEditor;
        GlobalStickersConfigDSL globalStickersConfigDSL;
        C543710LDy c543710LDy2;
        C543680LDv c543680LDv;
        StickerDsl stickerDslLIZ;
        ArrayList<C543640LDr> arrayList;
        ArrayList<C543630LDq> arrayList2;
        ArrayList<C543650LDs> arrayList3;
        Intrinsics.checkNotNullParameter(creation, "creation");
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        if ((i & 1) != 0) {
            if (!C0LEE.LJ()) {
                C535900KtF.LJ("ShareHandler", "OpenPlatformShareSetting.hashTagStickerOpen = false");
            } else {
                C543710LDy c543710LDy3 = wrap.LIZIZ.LJJJI;
                if (c543710LDy3 != null && (arrayList3 = c543710LDy3.LIZ) != null) {
                    ArrayList arrayList4 = new ArrayList();
                    Iterator<C543650LDs> it = arrayList3.iterator();
                    while (it.hasNext()) {
                        C543650LDs next = it.next();
                        if (next.LIZIZ()) {
                            arrayList4.add(next);
                        }
                    }
                    Iterator it2 = arrayList4.iterator();
                    while (it2.hasNext()) {
                        C543650LDs c543650LDs = (C543650LDs) it2.next();
                        StickerDsl stickerDslLIZ2 = C0L8A.LIZ(creation);
                        if (stickerDslLIZ2 != null) {
                            stickerDslLIZ2.hashTagSticker(new ALambdaS896S0100000_12(c543650LDs, 645));
                        }
                    }
                }
            }
        }
        if ((i & 2) == 2) {
            if (!C0LEE.LJFF()) {
                C535900KtF.LJ("ShareHandler", "OpenPlatformShareSetting.mentionStickerOpen =false");
            } else {
                C543710LDy c543710LDy4 = wrap.LIZIZ.LJJJI;
                if (c543710LDy4 != null && (arrayList2 = c543710LDy4.LIZIZ) != null) {
                    ArrayList arrayList5 = new ArrayList();
                    Iterator<C543630LDq> it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        C543630LDq next2 = it3.next();
                        if (next2.LIZIZ()) {
                            arrayList5.add(next2);
                        }
                    }
                    Iterator it4 = arrayList5.iterator();
                    while (it4.hasNext()) {
                        C543630LDq c543630LDq = (C543630LDq) it4.next();
                        StickerDsl stickerDslLIZ3 = C0L8A.LIZ(creation);
                        if (stickerDslLIZ3 != null) {
                            stickerDslLIZ3.mentionSticker(new ALambdaS896S0100000_12(c543630LDq, 648));
                        }
                    }
                }
            }
        }
        if ((i & 4) == 4) {
            if (!C0LEE.LIZIZ()) {
                C535900KtF.LJ("ShareHandler", "OpenPlatformShareSetting.customStickerOpen = false");
            } else {
                C543710LDy c543710LDy5 = wrap.LIZIZ.LJJJI;
                if (c543710LDy5 != null && (arrayList = c543710LDy5.LIZJ) != null) {
                    ArrayList arrayList6 = new ArrayList();
                    Iterator<C543640LDr> it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        C543640LDr next3 = it5.next();
                        if (next3.LIZIZ()) {
                            arrayList6.add(next3);
                        }
                    }
                    Iterator it6 = arrayList6.iterator();
                    while (it6.hasNext()) {
                        C543640LDr c543640LDr = (C543640LDr) it6.next();
                        StickerDsl stickerDslLIZ4 = C0L8A.LIZ(creation);
                        if (stickerDslLIZ4 != null) {
                            stickerDslLIZ4.customSticker(new ALambdaS896S0100000_12(c543640LDr, 650));
                        }
                    }
                }
            }
        }
        GlobalStickersConfig globalStickers = null;
        if ((i & 8) == 8 && (c543710LDy2 = wrap.LIZIZ.LJJJI) != null && (c543680LDv = c543710LDy2.LIZLLL) != null && c543680LDv.LIZIZ() && (stickerDslLIZ = C0L8A.LIZ(creation)) != null) {
            stickerDslLIZ.poiSticker(new ALambdaS896S0100000_12(c543680LDv, 653));
        }
        if ((i & 16) == 16 && (c543710LDy = wrap.LIZIZ.LJJJI) != null && (c543690LDw = c543710LDy.LJ) != null && InfiniShareHelperKt.LJFF(c543690LDw)) {
            EditorComposer infiniEditor2 = creation.getInfiniEditor();
            if ((infiniEditor2 == null || infiniEditor2.getGlobalStickers() == null) && (infiniEditor = creation.getInfiniEditor()) != null) {
                infiniEditor.setGlobalStickers(new GlobalStickersConfigDSL());
            }
            EditorComposer infiniEditor3 = creation.getInfiniEditor();
            if (infiniEditor3 != null) {
                globalStickers = infiniEditor3.getGlobalStickers();
            }
            if ((globalStickers instanceof GlobalStickersConfigDSL) && (globalStickersConfigDSL = (GlobalStickersConfigDSL) globalStickers) != null) {
                globalStickersConfigDSL.quickFlashSticker(new ALambdaS896S0100000_12(c543690LDw, 642));
            }
        }
    }

    @Override // X.C0LDA
    public final void LIZLLL(FragmentActivity activity, ShareDataWrapService wrap, ShareContext shareModel, String creationId, AsyncAVService service, InterfaceC544500LGz interfaceC544500LGz, Function1 next, Function1 failedCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        Intrinsics.checkNotNullParameter(shareModel, "shareModel");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(next, "next");
        Intrinsics.checkNotNullParameter(failedCallback, "failedCallback");
        throw new NotImplementedError("分享未实现");
    }
}
