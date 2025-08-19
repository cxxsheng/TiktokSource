package com.bytedance.ies.ugc.aweme.book.book.presenter;

import X.AnonymousClass1042;
import X.AnonymousClass1044;
import X.C10EJ;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.bytedance.ies.ugc.aweme.book.book.vm.LearningBookDetailViewModel;
import com.google.gson.JsonObject;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.BulletContainerViewOfCanClick;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class LearningBookBulletContainerPresenter extends LearningBookDetailBasePresenter implements C10EJ {
    public final AnonymousClass1042 e;
    public final LearningBookDetailViewModel f;
    public BulletContainerViewOfCanClick g;
    public LynxBaseUI h;
    public boolean i;
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 22));

    public static final class Companion {
    }

    @Override // X.C10EJ
    public final LynxBaseUI j() {
        return this.h;
    }

    public final BulletContainerViewOfCanClick c0() {
        BulletContainerViewOfCanClick bulletContainerViewOfCanClick = this.g;
        if (bulletContainerViewOfCanClick != null) {
            return bulletContainerViewOfCanClick;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
        return null;
    }

    @Override // X.C10FX
    public final void W() {
        BulletContainerViewOfCanClick bulletContainerViewOfCanClick = (BulletContainerViewOfCanClick) getQuery().find(R.id.ok9).view();
        Intrinsics.checkNotNullParameter(bulletContainerViewOfCanClick, "<set-?>");
        this.g = bulletContainerViewOfCanClick;
    }

    @Override // X.AbstractC19254210Ef, X.C10FX, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        c0().removeLifeCycleListener((IBulletLifeCycle.Base) this.j.getValue());
        BulletContext bulletContext = c0().getBulletContext();
        if (bulletContext != null) {
            bulletContext.release();
        }
        c0().getProviderFactory().removeAll();
        c0().release();
        super.onUnBind();
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x01ef  */
    @Override // X.C10FX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X() {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.book.book.presenter.LearningBookBulletContainerPresenter.X():void");
    }

    public LearningBookBulletContainerPresenter(AnonymousClass1042 anonymousClass1042, LearningBookDetailViewModel learningBookDetailViewModel) {
        this.e = anonymousClass1042;
        this.f = learningBookDetailViewModel;
    }

    public final LynxInitDataWrapper b0(int i, String str, Function1 function1) {
        String str2;
        long createTime;
        MutableLiveData<AnonymousClass1044> mutableLiveData;
        JsonObject jsonObject = new JsonObject();
        AnonymousClass1042 anonymousClass1042 = this.e;
        AnonymousClass1044 value = null;
        if (anonymousClass1042 != null) {
            str2 = anonymousClass1042.LIZ;
        } else {
            str2 = null;
        }
        jsonObject.addProperty("tab_id", str2);
        jsonObject.addProperty("data", str);
        jsonObject.addProperty("pageStatus", Integer.valueOf(i));
        LearningBookDetailViewModel learningBookDetailViewModel = this.f;
        if (learningBookDetailViewModel != null && (mutableLiveData = learningBookDetailViewModel.i) != null) {
            value = mutableLiveData.getValue();
        }
        jsonObject.addProperty("book_model", FormatExtensionKtKt.toJSONString(value));
        BookDetailParams bookDetailParamsZk1 = a0().Zk1();
        if (bookDetailParamsZk1 != null) {
            createTime = bookDetailParamsZk1.getCreateTime();
        } else {
            createTime = 0;
        }
        jsonObject.addProperty("pageCreateStart", Long.valueOf(createTime));
        if (function1 != null) {
            function1.invoke(jsonObject);
        }
        return LynxInitDataWrapper.Companion.fromString(FormatExtensionKtKt.toJSONString(jsonObject));
    }
}
