package com.ss.android.ugc.aweme.feed.danmaku.ui.setting;

import X.InterfaceC830320Wax;
import android.view.View;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig;
import com.ss.android.ugc.aweme.feed.danmaku.model.bean.ConfigContentBean;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;

/* loaded from: classes14.dex */
public final class DanmakuSettingPanelVM extends QViewModel {
    public String a;
    public String b;
    public String c;
    public String d;
    public Aweme e;
    public boolean f;
    public final QLiveData<Unit> g = new QLiveData<>();
    public final QLiveData<View> h = new QLiveData<>();
    public final String i = (String) PadCommonServiceImpl.LIZJ().LJJIFFI(AFLambdaS318S0000000_20.get$arr$(318), AFLambdaS318S0000000_20.get$arr$(319));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 364));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 365));
    public ConfigContentBean l;

    /* renamed from: m, reason: collision with root package name */
    public ConfigContentBean f9831m;
    public ConfigContentBean n;

    public final DanmakuConfig Yk1() {
        return (DanmakuConfig) this.j.getValue();
    }

    public final InterfaceC830320Wax Zk1() {
        return (InterfaceC830320Wax) this.k.getValue();
    }
}
