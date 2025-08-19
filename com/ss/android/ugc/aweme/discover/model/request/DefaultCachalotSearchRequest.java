package com.ss.android.ugc.aweme.discover.model.request;

import X.C898510Z6o;
import com.ss.android.ugc.aweme.search.op.standard.AbstractSearchRequest;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes20.dex */
public class DefaultCachalotSearchRequest extends AbstractSearchRequest<C898510Z6o> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadWriteProperty cursor$delegate;
    public final ReadWriteProperty source$delegate;

    public String LJJIL() {
        return "";
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(DefaultCachalotSearchRequest.class, "cursor", "getCursor()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(DefaultCachalotSearchRequest.class, "source", "getSource()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
    }

    public final void LJJIZ(int i) {
        this.cursor$delegate.setValue(this, $$delegatedProperties[0], Integer.valueOf(i));
    }

    public final void LJJJ(String str) {
        this.source$delegate.setValue(this, $$delegatedProperties[1], str);
    }

    public DefaultCachalotSearchRequest(String str) {
        super(str);
        this.cursor$delegate = LIZJ(0, "cursor");
        this.source$delegate = LIZLLL(null, "source");
        LJJII(LJJIL());
    }
}
