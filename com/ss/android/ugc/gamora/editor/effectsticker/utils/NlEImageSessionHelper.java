package com.ss.android.ugc.gamora.editor.effectsticker.utils;

import X.C0S1H;
import X.C715310Ruw;
import X.C771580U8j;
import X.C772280UBb;
import com.ss.android.ugc.aweme.sticker.image.ResourceInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes11.dex */
public final class NlEImageSessionHelper implements CoroutineScope {
    public final /* synthetic */ CoroutineScope a = CoroutineScopeKt.plus(CoroutineScopeKt.MainScope(), Dispatchers.getMain().getImmediate());
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(910));
    public final Map<String, C771580U8j> c = new LinkedHashMap();

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.a.getCoroutineContext();
    }

    public static void LIZIZ(C0S1H editor, Function1 listener) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C715310Ruw.LIZLLL("", editor, new ALambdaS901S0100000_17(listener, (Function1<? super float[], Unit>) 799));
    }

    public final void LIZ(ResourceInfo resourceInfo, String str, Function1<? super C771580U8j, Unit> listener) {
        Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (str == null) {
            return;
        }
        ((C772280UBb) this.b.getValue()).LIZ = resourceInfo.getResourcePath();
        ((C772280UBb) this.b.getValue()).LIZIZ = resourceInfo.getResouceMap();
        if (this.c.containsKey(str)) {
            Object obj = ((LinkedHashMap) this.c).get(str);
            if (obj != 0) {
                listener.invoke(obj);
                return;
            }
            return;
        }
        C771580U8j c771580U8j = new C771580U8j();
        c771580U8j.LIZJ = resourceInfo.getTemplateModel();
        c771580U8j.LIZIZ = Boolean.FALSE;
        this.c.put(str, c771580U8j);
        listener.invoke(c771580U8j);
    }
}
