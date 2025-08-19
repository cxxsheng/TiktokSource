package com.ss.android.ugc.aweme.im.slardar;

import X.AbstractC1279750jIY;
import X.C1279730jIW;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Npth;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.slardar.DefaultCrashReporter;
import com.ss.android.ugc.aweme.im.slardar.IMCrashReporter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes21.dex */
public final class DefaultCrashReporter implements IMCrashReporter {
    public static int LJI;
    public final IMCrashReporter.Page LIZIZ;
    public final Set<String> LIZJ;
    public final Map<String, AbstractC1279750jIY> LIZLLL;
    public final C1279730jIW LJ;
    public final Lazy LJFF;

    @Override // com.ss.android.ugc.aweme.im.slardar.IMCrashReporter
    public final void removeAll() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(ProcessLifecycleOwner.Companion.get()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AnonymousClass1(null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.im.slardar.IMCrashReporter
    public final void LIZ(AbstractC1279750jIY... info) {
        Intrinsics.checkNotNullParameter(info, "info");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(ProcessLifecycleOwner.Companion.get()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new DefaultCrashReporter$putBizInfo$1(info, this, null), 2, null);
    }

    public final String LIZIZ(AbstractC1279750jIY abstractC1279750jIY) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) this.LJFF.getValue());
        sb.append('_');
        sb.append(abstractC1279750jIY.LIZ);
        return StringBuilderCache.release(sb);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.slardar.DefaultCrashReporter$removeAll$1", f = "DefaultCrashReporter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.slardar.DefaultCrashReporter$removeAll$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DefaultCrashReporter.this.new AnonymousClass1(continuation);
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
                Npth.removeAttachUserData(DefaultCrashReporter.this.LJ, CrashType.ALL);
                Collection collectionValues = ((ConcurrentHashMap) DefaultCrashReporter.this.LIZLLL).values();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : collectionValues) {
                    if (((AbstractC1279750jIY) obj2).LIZJ == IMCrashReporter.Type.CustomTag) {
                        arrayList.add(obj2);
                    }
                }
                DefaultCrashReporter defaultCrashReporter = DefaultCrashReporter.this;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Npth.removeTag(defaultCrashReporter.LIZIZ((AbstractC1279750jIY) it.next()));
                }
                ((ConcurrentHashMap) DefaultCrashReporter.this.LIZLLL).clear();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0jIW, com.bytedance.crash.AttachUserData] */
    public DefaultCrashReporter(IMCrashReporter.Page page, Set<String> disableKeys) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(disableKeys, "disableKeys");
        this.LIZIZ = page;
        this.LIZJ = disableKeys;
        this.LIZLLL = new ConcurrentHashMap();
        ?? r1 = new AttachUserData() { // from class: X.0jIW
            @Override // com.bytedance.crash.AttachUserData
            public final Map<? extends String, ? extends String> getUserData(CrashType crashType) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                DefaultCrashReporter defaultCrashReporter = this.LIZ;
                for (AbstractC1279750jIY abstractC1279750jIY : ((ConcurrentHashMap) defaultCrashReporter.LIZLLL).values()) {
                    if (abstractC1279750jIY.LIZJ == IMCrashReporter.Type.UserData) {
                        linkedHashMap.put(defaultCrashReporter.LIZIZ(abstractC1279750jIY), abstractC1279750jIY.LIZIZ);
                    }
                }
                return linkedHashMap;
            }
        };
        this.LJ = r1;
        Npth.addAttachUserData(r1, CrashType.ALL);
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 159));
    }
}
