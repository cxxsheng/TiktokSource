package com.bytedance.hotfix.base.utils;

import com.bytedance.hotfix.base.ChangeQuickRedirect;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes21.dex */
public class PatchTemplate implements ChangeQuickRedirect {
    public static final Map<Object, Object> keyToValueRelation = new WeakHashMap();

    @Override // com.bytedance.hotfix.base.ChangeQuickRedirect
    public Object accessDispatch(String str, Object[] objArr) {
        return null;
    }

    @Override // com.bytedance.hotfix.base.ChangeQuickRedirect
    public boolean isSupport(String str, Object[] objArr) {
        return false;
    }

    public static Object fixObj(Object obj) {
        boolean z;
        if (obj instanceof Byte) {
            if (((Byte) obj).byteValue() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new Boolean(z);
        }
        return obj;
    }
}
