package com.ss.android.ugc.aweme.search.components.dynamic;

import X.C1173040gWR;
import X.InterfaceC873680Y9b;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchMediaCommandManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(710));

    public static HashMap LIZJ() {
        return (HashMap) LIZ.getValue();
    }

    public static boolean LIZLLL() {
        Collection<List> collectionValues = LIZJ().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        if (collectionValues.isEmpty()) {
            return false;
        }
        for (List list : collectionValues) {
            Intrinsics.checkNotNull(list);
            if (CollectionsKt___CollectionsKt.lastOrNull(list) == SearchMediaCommand.PAUSE) {
                return true;
            }
        }
        return false;
    }

    public static void LIZIZ(SearchMediaCommand searchMediaCommand) {
        InterfaceC873680Y9b interfaceC873680Y9b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exec command: ");
        sb.append(searchMediaCommand.getValue());
        Log.d("SearchMediaCommandManager", StringBuilderCache.release(sb));
        int i = C1173040gWR.LIZ[searchMediaCommand.ordinal()];
        if (i != 1) {
            if (i == 2) {
                SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
                WeakReference<InterfaceC873680Y9b> weakReference = SearchMediaCenter.LIZIZ;
                if (weakReference != null && (interfaceC873680Y9b = weakReference.get()) != null) {
                    interfaceC873680Y9b.LJIIIZ();
                    return;
                }
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        SearchMediaCenter searchMediaCenter2 = SearchMediaCenter.LIZ;
        SearchMediaCenter.LJIIZILJ();
    }

    public static void LIZ(String scene, String command) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(command, "command");
        SearchMediaCommand.Companion.getClass();
        SearchMediaCommand searchMediaCommand = SearchMediaCommand.PLAY;
        if (!Intrinsics.areEqual(command, searchMediaCommand.getValue())) {
            searchMediaCommand = SearchMediaCommand.PAUSE;
            if (!Intrinsics.areEqual(command, searchMediaCommand.getValue())) {
                return;
            }
        }
        if (LIZJ().containsKey(scene)) {
            Intrinsics.checkNotNull(LIZJ().get(scene));
            if (!((Collection) r0).isEmpty()) {
                Object obj = LIZJ().get(scene);
                Intrinsics.checkNotNull(obj);
                if (searchMediaCommand != CollectionsKt___CollectionsKt.last((List) obj)) {
                    Object obj2 = LIZJ().get(scene);
                    Intrinsics.checkNotNull(obj2);
                    CollectionsKt__MutableCollectionsKt.removeLast((List) obj2);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("dequeue ");
                    sb.append(scene);
                    sb.append(" command: ");
                    sb.append(searchMediaCommand.getValue());
                    sb.append("  commandList: ");
                    Object obj3 = LIZJ().get(scene);
                    Intrinsics.checkNotNull(obj3);
                    sb.append(obj3);
                    Log.d("SearchMediaCommandManager", StringBuilderCache.release(sb));
                    Object obj4 = LIZJ().get(scene);
                    Intrinsics.checkNotNull(obj4);
                    if (((List) obj4).isEmpty()) {
                        LIZIZ(searchMediaCommand);
                        return;
                    }
                    return;
                }
            }
            Object obj5 = LIZJ().get(scene);
            Intrinsics.checkNotNull(obj5);
            ((List) obj5).add(searchMediaCommand);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("enqueue ");
            sb2.append(scene);
            sb2.append(" command: ");
            sb2.append(searchMediaCommand.getValue());
            sb2.append("  commandList: ");
            Object obj6 = LIZJ().get(scene);
            Intrinsics.checkNotNull(obj6);
            sb2.append(obj6);
            Log.d("SearchMediaCommandManager", StringBuilderCache.release(sb2));
            Object obj7 = LIZJ().get(scene);
            Intrinsics.checkNotNull(obj7);
            if (((List) obj7).size() != 1) {
                return;
            }
            LIZIZ(searchMediaCommand);
            return;
        }
        LIZJ().put(scene, CollectionsKt__CollectionsKt.arrayListOf(searchMediaCommand));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("init ");
        sb3.append(scene);
        sb3.append(" command: ");
        sb3.append(searchMediaCommand.getValue());
        Log.d("SearchMediaCommandManager", StringBuilderCache.release(sb3));
        LIZIZ(searchMediaCommand);
    }
}
