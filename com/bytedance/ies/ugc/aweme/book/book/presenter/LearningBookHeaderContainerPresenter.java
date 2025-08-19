package com.bytedance.ies.ugc.aweme.book.book.presenter;

import X.AnonymousClass1041;
import X.C104Y;
import X.C1882460yyf;
import X.C192272103v;
import X.C2076007xz;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class LearningBookHeaderContainerPresenter extends LearningBookDetailBasePresenter implements JsEventSubscriber {
    public BulletContainerView e;
    public AnonymousClass1041 f;
    public final ContextProviderFactory g = new ContextProviderFactory();
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 27));

    @Override // X.C10FX
    public final void W() {
        this.e = (BulletContainerView) getQuery().find(R.id.ok2).view();
    }

    @Override // X.C10FX
    public final void X() {
        a0().k.observe(getFragment(), new C1882460yyf(new ALambdaS922S0100000_38(this, 45)));
        EventCenter.registerJsEventSubscriber("bookLynxExposure", this);
    }

    public final void b0() {
        a0().o.setValue(Boolean.FALSE);
        a0().n.setValue(C104Y.LIZ);
    }

    @Override // X.AbstractC19254210Ef, X.C10FX, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        BulletContainerView bulletContainerView = this.e;
        BulletContainerView bulletContainerView2 = null;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainer");
            bulletContainerView = null;
        }
        bulletContainerView.removeLifeCycleListener((IBulletLifeCycle.Base) this.h.getValue());
        BulletContainerView bulletContainerView3 = this.e;
        if (bulletContainerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainer");
            bulletContainerView3 = null;
        }
        BulletContext bulletContext = bulletContainerView3.getBulletContext();
        if (bulletContext != null) {
            bulletContext.release();
        }
        BulletContainerView bulletContainerView4 = this.e;
        if (bulletContainerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainer");
        } else {
            bulletContainerView2 = bulletContainerView4;
        }
        bulletContainerView2.release();
        this.g.removeAll();
        EventCenter.unregisterJsEventSubscriber("bookLynxExposure", this);
        super.onUnBind();
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        String string;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        if (TextUtils.equals(jsEvent.getEventName(), "bookLynxExposure")) {
            XReadableMap params = jsEvent.getParams();
            XReadableMap map = null;
            if (params != null) {
                string = params.getString("from");
            } else {
                string = null;
            }
            if (TextUtils.equals("book_detail", string)) {
                a0().D = true;
                XReadableMap params2 = jsEvent.getParams();
                if (params2 != null) {
                    map = params2.getMap("perfData");
                }
                C192272103v.LJIILL++;
                if (map != null) {
                    C192272103v.LJIILJJIL.putAll(map.toMap());
                    C192272103v.LIZIZ();
                }
            }
        }
    }

    public final void c0(AnonymousClass1041 anonymousClass1041) {
        long createTime;
        String strLIZLLL;
        String enterMethod;
        BookDetailParams bookDetailParamsZk1;
        String enterFrom;
        String fromGroupId;
        String enterMethod2;
        String fromGroupId2;
        String fromAuthorId;
        String enterMethod3;
        String logExtra;
        BookDetailParams bookDetailParamsZk12;
        C192272103v.LJIIJ = System.currentTimeMillis();
        this.f = anonymousClass1041;
        ContextProviderFactory contextProviderFactory = this.g;
        String strLIZ = anonymousClass1041.LIZ();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("book_model", FormatExtensionKtKt.toJSONString(a0().i.getValue()));
        jsonObject.addProperty("data", strLIZ);
        jsonObject.addProperty("bulletLoadStart", Long.valueOf(System.currentTimeMillis()));
        BookDetailParams bookDetailParamsZk13 = a0().Zk1();
        if (bookDetailParamsZk13 != null) {
            createTime = bookDetailParamsZk13.getCreateTime();
        } else {
            createTime = 0;
        }
        jsonObject.addProperty("pageCreateStart", Long.valueOf(createTime));
        contextProviderFactory.registerHolder(LynxInitDataWrapper.class, LynxInitDataWrapper.Companion.fromString(FormatExtensionKtKt.toJSONString(jsonObject)));
        if (StringUtilsKt.isNonNullOrEmpty(anonymousClass1041.LIZLLL())) {
            strLIZLLL = anonymousClass1041.LIZLLL();
            Intrinsics.checkNotNull(strLIZLLL);
        } else {
            strLIZLLL = "aweme://lynxview/?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Fknowledge_reactlynx%2Fknowledge_reactlynx%2Fpages%2Fbook_detail%2Ftemplate.js&channel=knowledge_reactlynx&bundle=pages/book_detail/template.js";
        }
        Pair[] pairArr = new Pair[7];
        BookDetailParams bookDetailParamsZk14 = a0().Zk1();
        if (bookDetailParamsZk14 != null) {
            enterMethod = bookDetailParamsZk14.getEnterMethod();
        } else {
            enterMethod = null;
        }
        String str = "";
        if (!Intrinsics.areEqual(enterMethod, "bottom_bar") ? (bookDetailParamsZk1 = a0().Zk1()) == null || (enterFrom = bookDetailParamsZk1.getEnterFrom()) == null : (bookDetailParamsZk12 = a0().Zk1()) == null || (enterFrom = bookDetailParamsZk12.getPreviousEnterFrom()) == null) {
            enterFrom = "";
        }
        pairArr[0] = new Pair("enter_from", enterFrom);
        BookDetailParams bookDetailParamsZk15 = a0().Zk1();
        if (bookDetailParamsZk15 == null || (fromGroupId = bookDetailParamsZk15.getFromGroupId()) == null) {
            fromGroupId = "";
        }
        pairArr[1] = new Pair("group_id", fromGroupId);
        BookDetailParams bookDetailParamsZk16 = a0().Zk1();
        if (bookDetailParamsZk16 == null || (enterMethod2 = bookDetailParamsZk16.getEnterMethod()) == null) {
            enterMethod2 = "";
        }
        pairArr[2] = new Pair("previous_enter_method", enterMethod2);
        BookDetailParams bookDetailParamsZk17 = a0().Zk1();
        if (bookDetailParamsZk17 == null || (fromGroupId2 = bookDetailParamsZk17.getFromGroupId()) == null) {
            fromGroupId2 = "";
        }
        pairArr[3] = new Pair("group_id", fromGroupId2);
        BookDetailParams bookDetailParamsZk18 = a0().Zk1();
        if (bookDetailParamsZk18 == null || (fromAuthorId = bookDetailParamsZk18.getFromAuthorId()) == null) {
            fromAuthorId = "";
        }
        pairArr[4] = new Pair("author_id", fromAuthorId);
        BookDetailParams bookDetailParamsZk19 = a0().Zk1();
        if (bookDetailParamsZk19 == null || (enterMethod3 = bookDetailParamsZk19.getEnterMethod()) == null) {
            enterMethod3 = "";
        }
        pairArr[5] = new Pair("enter_method", enterMethod3);
        BookDetailParams bookDetailParamsZk110 = a0().Zk1();
        if (bookDetailParamsZk110 != null && (logExtra = bookDetailParamsZk110.getLogExtra()) != null) {
            str = logExtra;
        }
        pairArr[6] = new Pair("log_extra", str);
        String strLIZ2 = C2076007xz.LIZ(strLIZLLL, strLIZLLL, CollectionsKt__CollectionsKt.listOf((Object[]) pairArr));
        BulletContainerView bulletContainerView = this.e;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainer");
            bulletContainerView = null;
        }
        Uri uri = Uri.parse(strLIZ2);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        bulletContainerView.loadUri(uri, null, this.g, (IBulletLifeCycle.Base) this.h.getValue());
    }
}
