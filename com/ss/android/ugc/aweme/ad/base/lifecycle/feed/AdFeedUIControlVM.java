package com.ss.android.ugc.aweme.ad.base.lifecycle.feed;

import X.C1672950tWk;
import X.C1673230tXC;
import X.C1673830tYA;
import X.C21401418iP;
import X.C21401518iQ;
import X.C951690alQ;
import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;

/* loaded from: classes28.dex */
public final class AdFeedUIControlVM extends QViewModel {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f8459m = 0;
    public final C1673830tYA<Integer> a;
    public final C1673830tYA<Integer> b;
    public final C1673830tYA<Integer> c;
    public final C1673830tYA<Boolean> d;
    public final C1673830tYA<C21401418iP> e;
    public final C1673830tYA<C21401518iQ> f;
    public final C1673830tYA<C1672950tWk> g;
    public final C1673830tYA<C1673230tXC> h;
    public final C1673830tYA<C1673230tXC> i;
    public final C1673830tYA<MotionEvent> j;
    public final QArchLiveData<String> k;
    public final C1673830tYA<String> l;

    static {
        new Companion();
    }

    public AdFeedUIControlVM() {
        C1673830tYA<Integer> c1673830tYA = new C1673830tYA<>("nativeAreaDisplayControl");
        c1673830tYA.setValue(0);
        this.a = c1673830tYA;
        C1673830tYA<Integer> c1673830tYA2 = new C1673830tYA<>("nativeRightAreaDisplayControl");
        c1673830tYA2.setValue(0);
        this.b = c1673830tYA2;
        C1673830tYA<Integer> c1673830tYA3 = new C1673830tYA<>("nativeBottomAreaDisplayControl");
        c1673830tYA3.setValue(0);
        this.c = c1673830tYA3;
        this.d = new C1673830tYA<>("switchVideoMusicTitleStaticMode");
        this.e = new C1673830tYA<>("switchVideoMusicTitleStaticMode");
        this.f = new C1673830tYA<>("isInCleanMode");
        this.g = new C1673830tYA<>("点赞UI被点击");
        this.h = new C1673830tYA<>("点赞状态改变");
        this.i = new C1673830tYA<>("双击点赞");
        this.j = new C1673830tYA<>("主动双击");
        this.k = new QArchLiveData<>();
        new C1673830tYA("dismissShareDialog");
        this.l = new C1673830tYA<>("主动点赞");
    }

    /* loaded from: classes45.dex */
    public static final class Companion {
        public static AdFeedUIControlVM LIZ(Fragment fragment) {
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ == null) {
                return null;
            }
            return (AdFeedUIControlVM) viewModelProviderLIZ.get(AdFeedUIControlVM.class);
        }
    }
}
