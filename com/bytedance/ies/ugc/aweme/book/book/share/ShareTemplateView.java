package com.bytedance.ies.ugc.aweme.book.book.share;

import X.C0XNL;
import X.C10EW;
import X.C10EY;
import X.C1349200l6Z;
import X.C1349210l6a;
import X.C1349220l6b;
import X.C1349230l6c;
import X.C19253910Ec;
import X.C2076007xz;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class ShareTemplateView extends BulletContainerView implements JsEventSubscriber {
    public static final /* synthetic */ int g = 0;
    public Function0<Unit> a;
    public boolean b;
    public String c;
    public String d;
    public final Lazy e;
    public Function0<Unit> f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShareTemplateView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final String getBgUrl() {
        return this.d;
    }

    public final Function0<Unit> getCloseCallBack() {
        return this.f;
    }

    public final String getTemplateId() {
        return this.c;
    }

    private final C1349220l6b getBulletLifeDelegate() {
        return (C1349220l6b) this.e.getValue();
    }

    public final ViewGroup getSelectView() {
        View viewRealView;
        View viewFindViewByIdSelector;
        LynxView lynxView;
        if (!this.b) {
            return null;
        }
        IKitViewService kitView = getKitView();
        if (kitView != null) {
            viewRealView = kitView.realView();
        } else {
            viewRealView = null;
        }
        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null) {
            viewFindViewByIdSelector = lynxView.findViewByIdSelector("share_book_selected_view");
        } else {
            viewFindViewByIdSelector = null;
        }
        if (!(viewFindViewByIdSelector instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) viewFindViewByIdSelector;
    }

    public final void setCloseCallBack(Function0<Unit> function0) {
        this.f = function0;
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.boo.boo.sha.ShareTemplateView", "com_bytedance_ies_ugc_aweme_book_book_share_ShareTemplateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        Function0<Unit> function0;
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        String eventName = jsEvent.getEventName();
        int iHashCode = eventName.hashCode();
        if (iHashCode != -1761202488) {
            if (iHashCode != 1320375747) {
                if (iHashCode == 1755972089 && eventName.equals("bookShareTemplateUpdate")) {
                    XReadableMap params = jsEvent.getParams();
                    String str = "";
                    if (params == null || (string = params.getString("template_id")) == null) {
                        string = "";
                    }
                    this.c = string;
                    XReadableMap params2 = jsEvent.getParams();
                    if (params2 != null && (string2 = params2.getString("bg_url")) != null) {
                        str = string2;
                    }
                    this.d = str;
                    return;
                }
                return;
            }
            if (!eventName.equals("bookShareTemplateFinish")) {
                return;
            }
            if (this.b) {
                EventCenter.unregisterJsEventSubscriber("bookShareTemplateFinish", this);
                return;
            }
            this.b = true;
            Function0<Unit> function02 = this.a;
            if (function02 == null) {
                return;
            }
            function02.invoke();
            return;
        }
        if (!eventName.equals("bookShareTemplateClose") || (function0 = this.f) == null) {
            return;
        }
        function0.invoke();
    }

    public final void LJJI(String str, String str2) throws JSONException {
        IKitViewService kitView = getKitView();
        if (kitView != null) {
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("qrcode_url", str);
            }
            jSONObject.put("qrcode_base64", str2);
            kitView.sendEvent("updateQRcode", jSONObject);
        }
    }

    public final void LJJ(C1349230l6c params, int i) {
        String fromGroupId;
        String fromAuthorId;
        String str;
        C1349210l6a c1349210l6a;
        String enterMethod;
        Intrinsics.checkNotNullParameter(params, "params");
        C10EY c10ey = params.LIZIZ;
        if (c10ey != null) {
            c10ey.LJIILIIL(Integer.valueOf(i));
        }
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        C1349200l6Z c1349200l6Z = params.LIZLLL;
        if (c1349200l6Z != null) {
            BookDetailParams bookDetailParams = params.LIZJ;
            String str2 = c1349200l6Z.LIZ;
            Pair[] pairArr = new Pair[5];
            pairArr[0] = new Pair("enter_from", C10EW.LJI(bookDetailParams));
            String str3 = "";
            if (bookDetailParams == null || (fromGroupId = bookDetailParams.getFromGroupId()) == null) {
                fromGroupId = "";
            }
            pairArr[1] = new Pair("from_group_id", fromGroupId);
            if (bookDetailParams == null || (fromAuthorId = bookDetailParams.getFromAuthorId()) == null) {
                fromAuthorId = "";
            }
            pairArr[2] = new Pair("from_author_id", fromAuthorId);
            if (bookDetailParams != null && (enterMethod = bookDetailParams.getEnterMethod()) != null) {
                str3 = enterMethod;
            }
            pairArr[3] = new Pair("enter_method", str3);
            if (params.LJFF instanceof C19253910Ec) {
                str = "book_detail_comment";
            } else {
                str = "book_detail";
            }
            pairArr[4] = new Pair("page_name", str);
            String strLIZ = C2076007xz.LIZ(str2, str2, CollectionsKt__CollectionsKt.listOf((Object[]) pairArr));
            C1349200l6Z c1349200l6Z2 = params.LIZLLL;
            if (c1349200l6Z2 != null) {
                c1349210l6a = c1349200l6Z2.LIZIZ;
            } else {
                c1349210l6a = null;
            }
            String strLIZLLL = JsonParseUtils.LIZLLL(c1349210l6a);
            LynxInitDataWrapper.Companion companion = LynxInitDataWrapper.Companion;
            strLIZLLL.toString();
            contextProviderFactory.registerHolder(LynxInitDataWrapper.class, companion.fromString(strLIZLLL));
            Uri uri = Uri.parse(strLIZ);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            loadUri(uri, null, contextProviderFactory, getBulletLifeDelegate());
        }
        EventCenter.registerJsEventSubscriber("bookShareTemplateUpdate", this);
        EventCenter.registerJsEventSubscriber("bookShareTemplateFinish", this);
        EventCenter.registerJsEventSubscriber("bookShareTemplateClose", this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareTemplateView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = "";
        this.d = "";
        this.e = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, 22));
    }

    public /* synthetic */ ShareTemplateView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }
}
