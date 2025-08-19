package com.ss.android.ugc.aweme.commercialize.depend;

import X.C21422218ll;
import X.InterfaceC879140YUb;
import android.util.SparseArray;
import com.ss.android.ugc.aweme.commercialize_ad_api.service.ICommercializeAdService;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes15.dex */
public final class CommercializeAdServiceImpl implements ICommercializeAdService {
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static volatile CommercializeAdServiceImpl LIZJ;
    public final C21422218ll LIZ = new C21422218ll();

    public static CommercializeAdServiceImpl LIZIZ() {
        if (LIZJ == null) {
            synchronized (CommercializeAdServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new CommercializeAdServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(CommercializeAdServiceImpl.class, "depends", "getDepends()Landroid/util/SparseArray;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.commercialize_ad_api.service.ICommercializeAdService
    public final InterfaceC879140YUb LIZ(int i) {
        SparseArray<InterfaceC879140YUb> value = this.LIZ.getValue(this, LIZIZ[0]);
        if (value != null) {
            return value.get(i);
        }
        return null;
    }
}
