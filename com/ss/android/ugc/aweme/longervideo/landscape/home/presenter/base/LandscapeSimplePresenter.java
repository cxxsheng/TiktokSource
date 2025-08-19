package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base;

import X.C09C4;
import X.C2312108uy;
import X.C2330508xw;
import X.C872460Y4j;
import X.InterfaceC1684230tow;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class LandscapeSimplePresenter extends QFragmentPresenter {
    public LandscapeFeedItem a;
    public InterfaceC1684230tow b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;

    public void LLJZ(LandscapeFeedItem landscapeFeedItem) {
        throw null;
    }

    public final C2330508xw LLJL() {
        return (C2330508xw) this.e.getValue();
    }

    public final LandscapeActivityVM LLJLIL() {
        return (LandscapeActivityVM) this.d.getValue();
    }

    public final LandscapeFeedItem LLJLILLLLZIIL() {
        LandscapeFeedItem landscapeFeedItem = this.a;
        if (landscapeFeedItem != null) {
            return landscapeFeedItem;
        }
        Intrinsics.throwUninitializedPropertyAccessException("feedModel");
        return null;
    }

    public final C2312108uy LLJLLL() {
        return (C2312108uy) this.c.getValue();
    }

    public final HashMap<String, String> LLJJL() {
        String str;
        HashMap<String, String> map = new HashMap<>();
        C09C4 value = LLJL().H.getValue();
        if (value != null && value.LIZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_fitscreen", str);
        return map;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            this.a = landscapeFeedItem;
            this.b = C872460Y4j.LIZ(getQContext());
            LLJZ(LLJLILLLLZIIL());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeSimplePresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 414));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 413));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 412));
    }
}
