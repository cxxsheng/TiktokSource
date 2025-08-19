package com.google.gson.patch;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class PatchElement extends LinkedList<PatchOperation> {
    public static final Companion Companion = new Companion(null);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ int size() {
        return getSize();
    }

    public final boolean isSSRPatch() {
        Iterator<PatchOperation> it = iterator();
        while (it.hasNext()) {
            PatchOperation next = it.next();
            if (Intrinsics.areEqual("ssr_patch", next.op)) {
                if (next != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public final boolean isSSRUnmarshal() {
        Iterator<PatchOperation> it = iterator();
        while (it.hasNext()) {
            PatchOperation next = it.next();
            if (Intrinsics.areEqual("ssr_unmarshal", next.op)) {
                if (next != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public final PatchTree toPatchTree$legacy_release() {
        PatchTree patchTree = new PatchTree("/", "");
        patchTree.setChildren(new ArrayList());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<PatchOperation> it = iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            PatchOperation next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            PatchOperation patchOperation = next;
            String path = patchOperation.path;
            Intrinsics.checkNotNullExpressionValue(path, "path");
            String strSubstring = path.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            int i = 0;
            PatchTree patchTree2 = patchTree;
            String strRelease = "";
            for (Object obj : StringsKt__StringsKt.split$default((CharSequence) strSubstring, new String[]{"/"}, false, 0, 6, (Object) null)) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str = (String) obj;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append('/');
                sb.append(str);
                strRelease = StringBuilderCache.release(sb);
                PatchTree patchTree3 = (PatchTree) linkedHashMap.get(strRelease);
                if (patchTree3 == null || i == r14.size() - 1) {
                    patchTree3 = new PatchTree(strRelease, str);
                    linkedHashMap.put(strRelease, patchTree3);
                    if (patchTree2.getChildren() == null) {
                        patchTree2.setChildren(new ArrayList());
                    }
                    List<PatchTree> children = patchTree2.getChildren();
                    if (children != null) {
                        children.add(patchTree3);
                    }
                }
                patchTree2 = patchTree3;
                i = i2;
            }
            PatchTree patchTree4 = (PatchTree) linkedHashMap.remove(patchOperation.path);
            if (patchTree4 != null) {
                patchTree4.setOp(patchOperation.op);
                patchTree4.setValue(patchOperation.value);
                patchTree4.setChildren(null);
            }
            Iterator it2 = linkedHashMap.entrySet().iterator();
            while (it2.hasNext()) {
                String str2 = (String) ((Map.Entry) it2.next()).getKey();
                String path2 = patchOperation.path;
                Intrinsics.checkNotNullExpressionValue(path2, "path");
                if (StringsKt__StringsJVMKt.startsWith$default(str2, path2, false, 2, null)) {
                    it2.remove();
                }
            }
        }
        return patchTree;
    }

    public /* bridge */ boolean contains(PatchOperation patchOperation) {
        return super.contains((Object) patchOperation);
    }

    public /* bridge */ int indexOf(PatchOperation patchOperation) {
        return super.indexOf((Object) patchOperation);
    }

    public /* bridge */ int lastIndexOf(PatchOperation patchOperation) {
        return super.lastIndexOf((Object) patchOperation);
    }

    public /* bridge */ boolean remove(PatchOperation patchOperation) {
        return super.remove((Object) patchOperation);
    }

    public /* bridge */ PatchOperation removeAt(int i) {
        return remove(i);
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof PatchOperation)) {
            return false;
        }
        return contains((PatchOperation) obj);
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof PatchOperation)) {
            return -1;
        }
        return indexOf((PatchOperation) obj);
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof PatchOperation)) {
            return -1;
        }
        return lastIndexOf((PatchOperation) obj);
    }

    @Override // java.util.LinkedList, java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final /* bridge */ PatchOperation remove(int i) {
        return removeAt(i);
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ boolean remove(Object obj) {
        if (!(obj instanceof PatchOperation)) {
            return false;
        }
        return remove((PatchOperation) obj);
    }
}
