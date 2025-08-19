package com.ss.android.ugc.aweme.horizon.model;

import com.bytedance.android.horizon.base.model.BizModelData;
import com.bytedance.android.horizon.base.model.HorizonModel;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS864S0100000_33;

/* loaded from: classes28.dex */
public final class CommonHorizonModel extends HorizonModel {
    public final Aweme LIZJ;
    public final Function1<List<HorizonStruct>, Unit> LIZLLL;
    public final Function1<CommonHorizonModel, List<HorizonStruct>> LJ;
    public final Lazy LJFF;
    public final Map<String, BizModelData> LJI;
    public Integer LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;

    public CommonHorizonModel() {
        this(null, null, 7);
    }

    @Override // com.bytedance.android.horizon.base.model.HorizonModel
    public final Map<String, BizModelData> LIZIZ() {
        return this.LJI;
    }

    public final Aweme getAweme() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.horizon.base.model.HorizonModel
    public final List<HorizonStruct> LIZJ() {
        return (List) this.LJFF.getValue();
    }

    public CommonHorizonModel(Aweme aweme, Function1 function1, int i) {
        aweme = (i & 1) != 0 ? null : aweme;
        function1 = (i & 2) != 0 ? null : function1;
        this.LIZJ = aweme;
        this.LIZLLL = function1;
        this.LJ = null;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 464));
        this.LJI = new LinkedHashMap();
    }
}
