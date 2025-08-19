package com.ss.android.ugc.aweme.ml.video.panel.presenter;

import X.C0XIK;
import X.C510250Jsy;
import X.C850300XHd;
import X.C850490XHw;
import Y.AObserverS250S0100000_20;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.ml.video.panel.model.AlbumQModel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS243S0300000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PayBtnPresenter extends QFragmentPresenter {
    public final boolean a;
    public DuxButton b;
    public final Lazy c;
    public Aweme d;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        if (qModel instanceof AlbumQModel) {
            this.d = C0XIK.LIZ(getQContext().activity()).sv(((AlbumQModel) qModel).a);
            C850490XHw.LJIIIZ(this).f.observe(getQContext().lifecycleOwner(), new AObserverS250S0100000_20(this, 31));
            this.b = (DuxButton) getQuery().find(R.id.clx).viewNullable();
            Map<String, String> mapLJII = C850490XHw.LJII(this);
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            if (iAccountUserServiceUserService.isLogin() && Intrinsics.areEqual(iAccountUserServiceUserService.getCurUserId(), mapLJII.get("author_id"))) {
                DuxButton duxButton = this.b;
                if (duxButton != null) {
                    ViewExtensionsKt.makeGone(duxButton);
                    return;
                }
                return;
            }
            ((C850300XHd) this.c.getValue()).d.observe(getQContext().lifecycleOwner(), new C510250Jsy(new ALambdaS243S0300000_20(this, (PayBtnPresenter) mapLJII, (Map<String, String>) qModel, (QModel) 17)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayBtnPresenter(Fragment fragment, boolean z) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = z;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 528));
    }
}
