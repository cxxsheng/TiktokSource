package com.ss.android.ugc.aweme.shareplatform.root;

import X.AbstractC1069140dor;
import X.C1066930dlI;
import X.C1069070dok;
import X.C1069110doo;
import X.C1086920eHX;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class SharePanelModel extends C1069070dok {
    public C1086920eHX n;
    public boolean o;
    public int p;
    public final Lazy q;

    /* JADX WARN: Multi-variable type inference failed */
    public SharePanelModel() {
        this(0, null, 0 == true ? 1 : 0, 7);
    }

    @Override // X.C1069070dok, com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final C1086920eHX LJIIJ() {
        C1086920eHX c1086920eHX = this.n;
        if (c1086920eHX != null) {
            return c1086920eHX;
        }
        Intrinsics.throwUninitializedPropertyAccessException("config");
        return null;
    }

    public final C1066930dlI LJIIJJI() {
        return (C1066930dlI) this.q.getValue();
    }

    public SharePanelModel LJI(int i, ShareChannelModel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (this.h.get(i) == null) {
            this.h.put(i, new ArrayList<>());
        }
        ArrayList<AbstractC1069140dor> arrayList = this.h.get(i);
        if (arrayList != null) {
            arrayList.add(channel);
        }
        return this;
    }

    public SharePanelModel LJII(int i, SharePanelModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (this.i.get(i) == null) {
            this.i.put(i, new ArrayList<>());
        }
        ArrayList<C1069070dok> arrayList = this.i.get(i);
        if (arrayList != null) {
            arrayList.add(item);
        }
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharePanelModel(int i, QPresenter presenter, boolean z) {
        super(i, presenter, z);
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        new LinkedHashSet();
        this.p = -1;
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(618));
    }

    public /* synthetic */ SharePanelModel(int i, QPresenter qPresenter, boolean z, int i2) {
        this((i2 & 1) != 0 ? -1 : i, (i2 & 2) != 0 ? new C1069110doo() : qPresenter, (i2 & 4) != 0 ? false : z);
    }
}
