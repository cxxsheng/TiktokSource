package com.huawei.hms.core.aidl;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class f extends e {
    @Override // com.huawei.hms.core.aidl.e
    public List<Object> a(Type type, Bundle bundle) throws InstantiationException {
        int i = bundle.getInt("_list_size_");
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("_list_item_");
            sb.append(i2);
            Object obj = bundle.get(StringBuilderCache.release(sb));
            if (!obj.getClass().isPrimitive() && !(obj instanceof String) && !(obj instanceof Serializable)) {
                if (obj instanceof Bundle) {
                    Bundle bundle2 = (Bundle) obj;
                    int i3 = bundle2.getInt("_val_type_", -1);
                    if (i3 != 1) {
                        if (i3 == 0) {
                            IMessageEntity iMessageEntity = (IMessageEntity) ((Class) ((ParameterizedType) type).getActualTypeArguments()[0]).newInstance();
                            a(bundle2, iMessageEntity);
                            arrayList.add(iMessageEntity);
                        } else {
                            throw new InstantiationException("Unknown type can not be supported");
                        }
                    } else {
                        throw new InstantiationException("Nested List can not be supported");
                    }
                } else {
                    continue;
                }
            } else {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // com.huawei.hms.core.aidl.e
    public void a(String str, List list, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt("_val_type_", 1);
        bundle2.putInt("_list_size_", list.size());
        for (int i = 0; i < list.size(); i++) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("_list_item_");
            sb.append(i);
            a(StringBuilderCache.release(sb), list.get(i), bundle2);
        }
        bundle.putBundle(str, bundle2);
    }
}
