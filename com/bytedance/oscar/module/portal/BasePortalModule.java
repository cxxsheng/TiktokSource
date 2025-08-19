package com.bytedance.oscar.module.portal;

import X.AbstractC810620VkH;
import X.C0G0J;
import X.C858240Xet;
import X.InterfaceC810640VkJ;
import X.InterfaceC856790XcY;
import X.InterfaceC856930Xcm;
import X.InterfaceC857810XeC;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.common.reporter.DeliveryStatus;
import com.bytedance.oscar.filecache.extension.FileExtensionKt;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.Lock;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes14.dex */
public abstract class BasePortalModule implements InterfaceC856930Xcm {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final C858240Xet Companion;
    public final Lazy fileLock$delegate = C0G0J.LIZ(AFLambdaS318S0000000_20.get$arr$(NitaOptAB.OPEN_ALL));
    public final Lazy fileMgr$delegate = C0G0J.LIZ(new ALambdaS851S0100000_20(this, 214));

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0Xet] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(BasePortalModule.class), "fileLock", "getFileLock()Ljava/util/concurrent/locks/Lock;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(BasePortalModule.class), "fileMgr", "getFileMgr()Lcom/bytedance/oscar/filecache/service/ICacheDir;");
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        Companion = new Object() { // from class: X.0Xet
        };
    }

    public boolean canReport() {
        return true;
    }

    public abstract InterfaceC810640VkJ createInfo(File file);

    public abstract InterfaceC857810XeC fileCacheDir();

    public final Lock getFileLock() {
        Lazy lazy = this.fileLock$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (Lock) lazy.getValue();
    }

    public final InterfaceC857810XeC getFileMgr() {
        Lazy lazy = this.fileMgr$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (InterfaceC857810XeC) lazy.getValue();
    }

    @Override // X.InterfaceC856930Xcm
    public void install() {
    }

    public abstract AbstractC810620VkH reporter();

    @Override // X.InterfaceC856930Xcm
    public List<InterfaceC856790XcY> taskFactories() {
        return null;
    }

    @Override // X.InterfaceC856930Xcm
    public InterfaceC856790XcY taskFactory() {
        return null;
    }

    public final void reportAllExistsData() {
        if (canReport()) {
            try {
                getFileLock().lock();
                Iterator it = SequencesKt___SequencesKt.filter(FileExtensionKt.LIZJ(getFileMgr().toFile(), false), AFLambdaS364S0000000_11.get$arr$(53)).iterator();
                while (it.hasNext()) {
                    reportData((File) it.next());
                }
            } finally {
                getFileLock().unlock();
            }
        }
    }

    @DebugMetadata(c = "com.bytedance.oscar.module.portal.BasePortalModule$reportData$1", f = "BasePortalModule.kt", i = {0}, l = {103}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    /* renamed from: com.bytedance.oscar.module.portal.BasePortalModule$reportData$1, reason: invalid class name */
    /* loaded from: classes13.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ File $file;
        public final /* synthetic */ InterfaceC810640VkJ $info;
        public Object L$0;
        public int label;
        public CoroutineScope p$;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InterfaceC810640VkJ interfaceC810640VkJ, File file, Continuation continuation) {
            super(2, continuation);
            this.$info = interfaceC810640VkJ;
            this.$file = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = BasePortalModule.this.new AnonymousClass1(this.$info, this.$file, continuation);
            anonymousClass1.p$ = (CoroutineScope) obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                CoroutineScope coroutineScope = this.p$;
                AbstractC810620VkH abstractC810620VkHReporter = BasePortalModule.this.reporter();
                this.L$0 = coroutineScope;
                this.label = 1;
                obj = abstractC810620VkHReporter.LIZ();
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (obj != DeliveryStatus.DELIVERED && obj != DeliveryStatus.FAILURE) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reportExistsData status is ");
                sb.append(obj);
                LLog.LIZIZ("BasePortalModule", StringBuilderCache.release(sb), new Object[0]);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("reportExistsData status is ");
                sb2.append(obj);
                sb2.append(" and remove file ");
                sb2.append(this.$file.getPath());
                LLog.LIZIZ("BasePortalModule", StringBuilderCache.release(sb2), new Object[0]);
                BasePortalModule.this.removeFile(this.$file);
            }
            return Unit.INSTANCE;
        }
    }

    public final void removeFile(File file) {
        try {
            getFileLock().lock();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        } finally {
            try {
            } finally {
            }
        }
    }

    public final void reportData(File file) {
        String name;
        if (canReport() && file != null && (name = file.getName()) != null && StringsKt__StringsJVMKt.endsWith$default(name, ".json", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("report file path->");
            sb.append(file.getPath());
            sb.append(' ');
            LLog.LIZIZ("BasePortalModule", StringBuilderCache.release(sb), new Object[0]);
            try {
                getFileLock().lock();
                try {
                    try {
                        try {
                            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AnonymousClass1(createInfo(file), file, null), 3, null);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.os.mod.portal.BasePortalModule", "rd", "java/lang/Throwable", ProfileManager.VERSION);
                            LLog.LJIIIZ.getClass();
                            LLog.LJFF("BasePortalModule", th, "Unexpected error delivering payload", new Object[0]);
                            removeFile(file);
                        }
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.os.mod.portal.BasePortalModule", "rd", "java/io/IOException", ProfileManager.VERSION);
                        LLog.LJIIIZ.getClass();
                        LLog.LJFF("BasePortalModule", e, "IOException encountered in request", new Object[0]);
                    }
                } catch (OutOfMemoryError e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.os.mod.portal.BasePortalModule", "rd", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                    LLog.LJIIIZ.getClass();
                    LLog.LJFF("BasePortalModule", e2, "Encountered OOM delivering payload, falling back to persist on disk", new Object[0]);
                }
            } finally {
                getFileLock().unlock();
            }
        }
    }
}
