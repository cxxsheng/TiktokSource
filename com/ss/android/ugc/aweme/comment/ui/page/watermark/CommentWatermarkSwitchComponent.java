package com.ss.android.ugc.aweme.comment.ui.page.watermark;

import X.C039G;
import X.C0O4K;
import X.C956203hl;
import Y.AConsumerS89S0100000_1;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.comment.ui.page.watermark.CommentWatermarkHelper;
import com.ss.android.ugc.aweme.comment.ui.page.watermark.CommentWatermarkSwitchComponent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommentWatermarkSwitchComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection c;
    public Disposable a;
    public final C956203hl b = new IAccountUserService.IAccountUserChangeListener() { // from class: X.03hl
        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final String getListenerTag() {
            return "CommentWatermarkSwitchComponent";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserInfoUpdate(User user, User newUser) {
            Intrinsics.checkNotNullParameter(newUser, "newUser");
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogout(User user) {
            Intrinsics.checkNotNullParameter(user, "user");
            CommentWatermarkHelper.LIZ.clear();
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogin(User user) {
            Disposable disposableSubscribe;
            CommentWatermarkSwitchComponent commentWatermarkSwitchComponent = this.a;
            commentWatermarkSwitchComponent.getClass();
            CommentWatermarkHelper.LIZ.clear();
            Observable observableLIZ = CommentWatermarkHelper.LIZ();
            if (observableLIZ != null) {
                disposableSubscribe = observableLIZ.subscribe(new AConsumerS89S0100000_1(AFLambdaS382S0000000_24.get$arr$(61), 6), new AConsumerS89S0100000_1(AFLambdaS353S0000000_1.get$arr$(122), 6));
            } else {
                disposableSubscribe = null;
            }
            commentWatermarkSwitchComponent.a = disposableSubscribe;
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserSwitched(User oldUser, User newUser) {
            Intrinsics.checkNotNullParameter(oldUser, "oldUser");
            Intrinsics.checkNotNullParameter(newUser, "newUser");
            CommentWatermarkHelper.LIZ.clear();
        }
    };

    static {
        ArrayList arrayList = new ArrayList(2);
        c = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return c;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "CommentWatermarkSwitchComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            AccountProxyService.userService().addUserChangeListener(this.b);
            return;
        }
        if (i == 102) {
            AccountProxyService.userService().removeUserChangeListener(this.b);
            Disposable disposable = this.a;
            if (disposable != null && !disposable.isDisposed()) {
                disposable.dispose();
            }
        }
    }
}
