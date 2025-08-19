package com.bytedance.ies.ugc.aweme.hangout.bridge;

import X.C1334770kjI;
import X.C14M5;
import X.C14M6;
import X.C14M9;
import X.InterfaceC1667310tNe;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.subjects.PublishSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class HangoutPageBridge extends C1334770kjI implements InterfaceC1667310tNe {
    public static final /* synthetic */ int h = 0;
    public Aweme b;
    public boolean d;
    public final PublishSubject<C14M5> f;
    public final MutableLiveData<Boolean> g;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(14));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(36));

    public final C14M9 Zk1() {
        return (C14M9) this.e.getValue();
    }

    public HangoutPageBridge() {
        PublishSubject<C14M5> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.f = publishSubjectCreate;
        this.g = new MutableLiveData<>();
    }

    @Override // X.InterfaceC1667310tNe
    public final void Zy0(String str) {
        C14M9 c14m9Zk1 = Zk1();
        if (c14m9Zk1 != null) {
            c14m9Zk1.LIZ(str);
        }
    }

    @Override // X.InterfaceC1667310tNe
    public final void H4(int i, Aweme aweme) {
        this.f.onNext(new Object() { // from class: X.14M5
        });
    }

    @Override // X.InterfaceC1667310tNe
    public final void Lk(FeedScene scene, Aweme aweme) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (C14M6.LIZ[scene.LIZ.ordinal()] == 1) {
            if (aweme != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Lazy lazy = HangoutUtilsKt.LIZ;
                aweme.putOtherParams("click_timestamp", Long.valueOf(jCurrentTimeMillis));
            } else {
                aweme = null;
            }
            this.b = aweme;
        }
    }
}
