package com.ss.android.ugc.aweme.feed.cocreate.panel.data;

import X.C21644119gS;
import X.C21644419gV;
import X.C21644519gW;
import X.C379090Emu;
import Y.AConsumerS131S0100000_44;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.cocreate.CoCreateApi;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class CoCreateProfileSceneDataManager extends C21644119gS<SceneUserModel> {
    public final QLiveData<Boolean> b;
    public boolean c;
    public boolean d;
    public final CompositeDisposable e;
    public SceneUserModel f;
    public String g;
    public String h;

    @Override // X.C21644119gS
    public final boolean LIZ() {
        C21644419gV c21644419gV = C21644519gW.LIZ;
        if (c21644419gV == null) {
            return true;
        }
        return Intrinsics.areEqual(c21644419gV.LIZIZ(), Boolean.TRUE);
    }

    @Override // X.C21644119gS
    public final long LIZLLL() {
        Long lLIZ;
        C21644419gV c21644419gV = C21644519gW.LIZ;
        if (c21644419gV != null && (lLIZ = c21644419gV.LIZ()) != null) {
            return lLIZ.longValue();
        }
        return 1000L;
    }

    @Override // X.InterfaceC23649098i
    public final void unBind() {
        QmiHandler.removeCallbacksAndMessages2(this.a, null);
        this.f = null;
        this.e.clear();
        this.c = false;
        this.d = false;
    }

    @Override // X.C21644119gS
    public final void LIZIZ() {
        QmiHandler.removeCallbacksAndMessages2(this.a, null);
        if (this.c) {
            return;
        }
        this.c = true;
        this.d = false;
        this.f = null;
        CoCreateApi.LIZ.getClass();
        CoCreateApi coCreateApiLIZ = C379090Emu.LIZ();
        String str = this.g;
        if (str == null) {
            str = "";
        }
        String str2 = this.h;
        if (str2 == null) {
            str2 = "";
        }
        this.e.add(coCreateApiLIZ.queryUserWithScene(str, str2, "", "0", 6).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(this, 106), 44), new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(this, 107), 44)));
    }

    public CoCreateProfileSceneDataManager(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new QLiveData<>();
        this.e = new CompositeDisposable();
        this.g = "";
        this.h = "";
    }
}
