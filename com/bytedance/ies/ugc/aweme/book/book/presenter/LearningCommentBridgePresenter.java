package com.bytedance.ies.ugc.aweme.book.book.presenter;

import X.AbstractC19254210Ef;
import X.C10E3;
import X.C10E4;
import X.C10E5;
import X.C10E7;
import X.C10E9;
import X.C10EA;
import X.C10EB;
import X.C10EF;
import X.C10EH;
import X.C10EI;
import X.C10EJ;
import X.C10EL;
import X.C10EO;
import X.C10EY;
import X.C19254410Eh;
import X.C2076007xz;
import X.C506270JmY;
import X.C817760Vvn;
import Y.AConsumerS125S0100000_38;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.book.book.comment.CommentDialogFragment;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.bytedance.ies.ugc.aweme.book.book.model.BookUserCommentStruct;
import com.bytedance.ies.ugc.aweme.book.book.vm.LearningBookDetailViewModel;
import com.bytedance.ies.ugc.aweme.book.model.BookCommentResp;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgePlatform;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.ies.xbridge.platform.lynx.LynxPlatform;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.reflect.TypeToken;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.list.UIList;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.ugc.aweme.CommentStruct;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS119S1200000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class LearningCommentBridgePresenter extends AbstractC19254210Ef {
    public final LearningBookDetailViewModel b;
    public C10EJ c;
    public int d;
    public final C10E3 e = new JsEventSubscriber() { // from class: X.10E3
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            String string;
            String string2;
            String string3;
            String string4;
            BookDetailParams bookDetailParamsZk1;
            C10EY value;
            Long lValueOf;
            MutableLiveData<C10EY> mutableLiveData;
            String string5;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            Fragment fragment = this.a.getFragment();
            Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            if (fragment.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                XReadableMap params = jsEvent.getParams();
                String str = "";
                if (params == null || (string = params.getString("book_id")) == null) {
                    string = "";
                }
                XReadableMap params2 = jsEvent.getParams();
                if (params2 == null || (string2 = params2.getString("reply_id")) == null) {
                    string2 = "";
                }
                XReadableMap params3 = jsEvent.getParams();
                if (params3 == null || (string3 = params3.getString("reply_to_reply_id")) == null) {
                    string3 = "";
                }
                XReadableMap params4 = jsEvent.getParams();
                if (params4 == null || (string4 = params4.getString("reply_username")) == null) {
                    string4 = "";
                }
                XReadableMap params5 = jsEvent.getParams();
                if (params5 != null && (string5 = params5.getString("click_timestamp")) != null) {
                    str = string5;
                }
                C19254410Eh c19254410Eh = CommentDialogFragment.Companion;
                Context context = this.a.getQContext().context();
                LearningBookDetailViewModel learningBookDetailViewModel = this.a.b;
                if (learningBookDetailViewModel != null) {
                    bookDetailParamsZk1 = learningBookDetailViewModel.Zk1();
                } else {
                    bookDetailParamsZk1 = null;
                }
                LearningBookDetailViewModel learningBookDetailViewModel2 = this.a.b;
                if (learningBookDetailViewModel2 != null && (mutableLiveData = learningBookDetailViewModel2.u) != null) {
                    value = mutableLiveData.getValue();
                } else {
                    value = null;
                }
                C10EF c10ef = new C10EF(string, string2, 0L, string3, string4, (String) null, (Integer) null, ReportExperiment.MASK_REPORT);
                LearningBookDetailViewModel learningBookDetailViewModel3 = this.a.b;
                if (learningBookDetailViewModel3 != null) {
                    lValueOf = Long.valueOf(learningBookDetailViewModel3.y);
                } else {
                    lValueOf = null;
                }
                C10EA c10ea = new C10EA(bookDetailParamsZk1, value, c10ef, C10E8.LIZIZ, new C10E4(4, null, new ALambdaS922S0100000_38(this.a, 50), new ALambdaS922S0100000_38(this.a, 51)), lValueOf);
                LearningBookDetailViewModel learningBookDetailViewModel4 = this.a.b;
                c19254410Eh.getClass();
                if (C19254410Eh.LIZ(context, c10ea, learningBookDetailViewModel4) && (!StringsKt__StringsKt.isBlank(str))) {
                    try {
                        String time = String.valueOf(System.currentTimeMillis() - Long.parseLong(str));
                        Intrinsics.checkNotNullParameter(time, "time");
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("open_time", time);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("learning_book_comment_panel_open_time", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.book.book.utils.mob.LearningMob", "com.bytedance.ies.ugc.aweme.book.book.utils.mob.LearningMob", "reportOpenCommentPanelTime", "(Ljava/lang/String;)V", "0");
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.boo.boo.pre.LearningCommentBridgePresenter$openCommentDialogMethod$1", "shoeReplyPanel", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        }
    };
    public final C10EH f = new JsEventSubscriber() { // from class: X.10EH
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            int i;
            LynxBaseUI lynxBaseUIJ;
            MutableLiveData<Boolean> mutableLiveData;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            if (!AccountProxyService.userService().isLogin()) {
                return;
            }
            Fragment fragment = this.a.getFragment();
            Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            if (fragment.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    i = params.getInt("contentOffset");
                } else {
                    i = 0;
                }
                C10EJ c10ej = this.a.c;
                Boolean boolValueOf = null;
                if (c10ej != null) {
                    lynxBaseUIJ = c10ej.j();
                } else {
                    lynxBaseUIJ = null;
                }
                if (lynxBaseUIJ instanceof UIList) {
                    LearningBookDetailViewModel learningBookDetailViewModel = this.a.b;
                    if (learningBookDetailViewModel != null) {
                        boolValueOf = Boolean.valueOf(learningBookDetailViewModel.r);
                    }
                    if (CommonUtilsKt.LJIILL(boolValueOf)) {
                        LearningBookDetailViewModel learningBookDetailViewModel2 = this.a.b;
                        if (learningBookDetailViewModel2 != null && (mutableLiveData = learningBookDetailViewModel2.c) != null) {
                            mutableLiveData.postValue(Boolean.FALSE);
                        }
                        this.a.c0(C23573095k.LIZLLL(i), true);
                    }
                }
            }
        }
    };
    public final LearningCommentBridgePresenter$updateBookCommentMethod$1 g = new JsEventSubscriber() { // from class: com.bytedance.ies.ugc.aweme.book.book.presenter.LearningCommentBridgePresenter$updateBookCommentMethod$1
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            BookDetailParams bookDetailParamsZk1;
            C10EY value;
            Long lValueOf;
            MutableLiveData<C10EY> mutableLiveData;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            Fragment fragment = this.a.getFragment();
            Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            if (fragment.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                C19254410Eh c19254410Eh = CommentDialogFragment.Companion;
                Context context = this.a.getQContext().context();
                LearningBookDetailViewModel learningBookDetailViewModel = this.a.b;
                if (learningBookDetailViewModel != null) {
                    bookDetailParamsZk1 = learningBookDetailViewModel.Zk1();
                } else {
                    bookDetailParamsZk1 = null;
                }
                LearningBookDetailViewModel learningBookDetailViewModel2 = this.a.b;
                if (learningBookDetailViewModel2 != null && (mutableLiveData = learningBookDetailViewModel2.u) != null) {
                    value = mutableLiveData.getValue();
                } else {
                    value = null;
                }
                C10E9 c10e9 = C10E9.LIZIZ;
                LearningBookDetailViewModel learningBookDetailViewModel3 = this.a.b;
                if (learningBookDetailViewModel3 != null) {
                    lValueOf = Long.valueOf(learningBookDetailViewModel3.y);
                } else {
                    lValueOf = null;
                }
                C10EA c10ea = new C10EA(bookDetailParamsZk1, value, null, c10e9, new C10E4(4, null, new ALambdaS922S0100000_38(this.a, 52), new ALambdaS922S0100000_38(this.a, 53)), lValueOf, 4);
                LearningBookDetailViewModel learningBookDetailViewModel4 = this.a.b;
                c19254410Eh.getClass();
                C19254410Eh.LIZ(context, c10ea, learningBookDetailViewModel4);
            }
        }
    };
    public final C10E5 h = new JsEventSubscriber() { // from class: X.10E5
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) throws NumberFormatException {
            String string;
            String string2;
            String string3;
            String string4;
            String string5;
            String string6;
            BookDetailParams bookDetailParamsZk1;
            C10EY value;
            String cid;
            C10EI c10ei;
            LearningBookDetailViewModel learningBookDetailViewModel;
            MutableLiveData<BookUserCommentStruct> mutableLiveData;
            BookUserCommentStruct value2;
            MutableLiveData<C10EY> mutableLiveData2;
            String string7;
            String string8;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            Fragment fragment = this.a.getFragment();
            Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            if (fragment.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                XReadableMap params = jsEvent.getParams();
                String str = "";
                if (params == null || (string = params.getString("book_id")) == null) {
                    string = "";
                }
                XReadableMap params2 = jsEvent.getParams();
                if (params2 == null || (string2 = params2.getString("reply_id")) == null) {
                    string2 = "";
                }
                XReadableMap params3 = jsEvent.getParams();
                if (params3 == null || (string3 = params3.getString("reply_to_reply_id")) == null) {
                    string3 = "";
                }
                XReadableMap params4 = jsEvent.getParams();
                if (params4 == null || (string4 = params4.getString("reply_username")) == null) {
                    string4 = "";
                }
                XReadableMap params5 = jsEvent.getParams();
                if (params5 != null && (string8 = params5.getString("reply_content")) != null) {
                    str = string8;
                }
                XReadableMap params6 = jsEvent.getParams();
                String str2 = "0";
                if (params6 == null || (string5 = params6.getString("rating")) == null) {
                    string5 = "0";
                }
                XReadableMap params7 = jsEvent.getParams();
                if (params7 == null || (string6 = params7.getString("publish_time")) == null) {
                    string6 = "0";
                }
                XReadableMap params8 = jsEvent.getParams();
                if (params8 != null && (string7 = params8.getString("retry_scene")) != null) {
                    str2 = string7;
                }
                boolean z = true;
                if (string2.length() != 0 || string3.length() != 0) {
                    z = false;
                }
                LearningBookDetailViewModel learningBookDetailViewModel2 = this.a.b;
                Long lValueOf = null;
                if (learningBookDetailViewModel2 != null) {
                    bookDetailParamsZk1 = learningBookDetailViewModel2.Zk1();
                } else {
                    bookDetailParamsZk1 = null;
                }
                LearningBookDetailViewModel learningBookDetailViewModel3 = this.a.b;
                if (learningBookDetailViewModel3 != null && (mutableLiveData2 = learningBookDetailViewModel3.u) != null) {
                    value = mutableLiveData2.getValue();
                } else {
                    value = null;
                }
                int i = Integer.parseInt(string5);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (z && (learningBookDetailViewModel = this.a.b) != null && (mutableLiveData = learningBookDetailViewModel.A) != null && (value2 = mutableLiveData.getValue()) != null) {
                    cid = value2.getCid();
                } else {
                    cid = null;
                }
                C10EF c10ef = new C10EF(string, Integer.valueOf(i), string2, string3, string4, str, jCurrentTimeMillis, cid);
                LearningBookDetailViewModel learningBookDetailViewModel4 = this.a.b;
                if (learningBookDetailViewModel4 != null) {
                    lValueOf = Long.valueOf(learningBookDetailViewModel4.y);
                }
                if (Intrinsics.areEqual(str2, "updateComment")) {
                    c10ei = C10E9.LIZIZ;
                } else if (Intrinsics.areEqual(str2, "publishComment")) {
                    c10ei = C10E6.LIZIZ;
                } else {
                    c10ei = C10E6.LIZIZ;
                }
                this.a.b0(new C10EA(bookDetailParamsZk1, value, c10ef, c10ei, null, lValueOf, 16), string6);
            }
        }
    };
    public final C10EO i = new JsEventSubscriber() { // from class: X.10EO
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
                if (TextUtils.equals("book_comment", string)) {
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
    };
    public Disposable j;

    @Override // X.AbstractC19254210Ef, X.C10FX, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        EventCenter.unregisterJsEventSubscriber("openBookPublishCommentPanel", this.e);
        EventCenter.unregisterJsEventSubscriber("commentScrollChange", this.f);
        EventCenter.unregisterJsEventSubscriber("retryCommentPublish", this.h);
        EventCenter.unregisterJsEventSubscriber("updateBookComment", this.g);
        EventCenter.unregisterJsEventSubscriber("bookLynxExposure", this.i);
    }

    @Override // X.AbstractC19254210Ef
    public final void Z() {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<C10EA> mutableLiveData2;
        MutableLiveData<C10EB> mutableLiveData3;
        EventCenter.registerJsEventSubscriber("openBookPublishCommentPanel", this.e);
        EventCenter.registerJsEventSubscriber("commentScrollChange", this.f);
        EventCenter.registerJsEventSubscriber("retryCommentPublish", this.h);
        EventCenter.registerJsEventSubscriber("updateBookComment", this.g);
        EventCenter.registerJsEventSubscriber("bookLynxExposure", this.i);
        LearningBookDetailViewModel learningBookDetailViewModel = this.b;
        if (learningBookDetailViewModel != null && (mutableLiveData3 = learningBookDetailViewModel.v) != null) {
            mutableLiveData3.observe(getFragment(), new C506270JmY(new ALambdaS922S0100000_38(this, 47)));
        }
        LearningBookDetailViewModel learningBookDetailViewModel2 = this.b;
        if (learningBookDetailViewModel2 != null && (mutableLiveData2 = learningBookDetailViewModel2.w) != null) {
            mutableLiveData2.observe(getFragment(), new C506270JmY(new ALambdaS922S0100000_38(this, 48)));
        }
        LearningBookDetailViewModel learningBookDetailViewModel3 = this.b;
        if (learningBookDetailViewModel3 != null && (mutableLiveData = learningBookDetailViewModel3.x) != null) {
            mutableLiveData.observe(getFragment(), new C506270JmY(new ALambdaS922S0100000_38(this, 49)));
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.10E3] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.10EH] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.ies.ugc.aweme.book.book.presenter.LearningCommentBridgePresenter$updateBookCommentMethod$1] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.10E5] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.10EO] */
    public LearningCommentBridgePresenter(LearningBookDetailViewModel learningBookDetailViewModel) {
        this.b = learningBookDetailViewModel;
    }

    public static void d0(C10EI c10ei) {
        String str;
        if (c10ei == null || c10ei.LIZ == null) {
            return;
        }
        XBridgePlatform platform = XBridge.INSTANCE.getPlatform(LynxPlatform.class);
        XReadableMap xReadableMapCreateXReadableMap = null;
        String clickUidForFe = null;
        if (platform != null) {
            BookCommentResp bookCommentResp = c10ei.LIZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C2076007xz.LIZJ(FormatExtensionKtKt.toJSONString(bookCommentResp), "result", linkedHashMap);
            if (Intrinsics.areEqual(c10ei, C10E9.LIZIZ)) {
                str = "updateComment";
            } else {
                str = "retry_scene";
            }
            C2076007xz.LIZJ(str, Scene.SCENE_SERVICE, linkedHashMap);
            if (bookCommentResp != null) {
                clickUidForFe = bookCommentResp.getClickUidForFe();
            }
            C2076007xz.LIZJ(clickUidForFe, "publish_time", linkedHashMap);
            xReadableMapCreateXReadableMap = platform.createXReadableMap(linkedHashMap);
        }
        EventCenter.enqueueEvent(new Event("bookCommentPublishResult", System.currentTimeMillis(), xReadableMapCreateXReadableMap));
    }

    public final void e0(C10EA c10ea) {
        C10EI c10ei;
        BookCommentResp bookCommentResp;
        C10EF c10ef;
        String str;
        LearningBookDetailViewModel learningBookDetailViewModel;
        LearningBookDetailViewModel learningBookDetailViewModel2;
        MutableLiveData<BookUserCommentStruct> mutableLiveData;
        MutableLiveData<BookUserCommentStruct> mutableLiveData2;
        LearningBookDetailViewModel learningBookDetailViewModel3;
        MutableLiveData<BookUserCommentStruct> mutableLiveData3;
        BookUserCommentStruct value;
        String str2;
        String str3;
        CommentStruct comment;
        String rating;
        Map mapEmptyMap;
        CommentStruct comment2;
        MutableLiveData<Boolean> mutableLiveData4;
        String str4;
        if (c10ea == null || (c10ei = c10ea.LIZLLL) == null || (bookCommentResp = c10ei.LIZ) == null) {
            return;
        }
        boolean z = true;
        if (bookCommentResp.status_code == 0) {
            C10EF c10ef2 = c10ea.LIZJ;
            Float fValueOf = null;
            if ((c10ef2 != null && (str4 = c10ef2.LIZIZ) != null && !StringsKt__StringsKt.isBlank(str4)) || ((c10ef = c10ea.LIZJ) != null && (str = c10ef.LIZJ) != null && !StringsKt__StringsKt.isBlank(str))) {
                z = false;
            }
            if ((c10ei instanceof C10E9) || (c10ei instanceof C10E7) || z) {
                if (((c10ei instanceof C10E7) || z) && (((learningBookDetailViewModel = this.b) == null || (mutableLiveData2 = learningBookDetailViewModel.A) == null || mutableLiveData2.getValue() == null) && (learningBookDetailViewModel2 = this.b) != null && (mutableLiveData = learningBookDetailViewModel2.A) != null)) {
                    mutableLiveData.setValue(new BookUserCommentStruct(null, null, null, null));
                }
                LearningBookDetailViewModel learningBookDetailViewModel4 = this.b;
                if (learningBookDetailViewModel4 != null && (mutableLiveData4 = learningBookDetailViewModel4.z) != null) {
                    mutableLiveData4.postValue(Boolean.TRUE);
                }
                C10EI c10ei2 = c10ea.LIZLLL;
                if (c10ei2 != null && c10ei2.LIZ != null && (learningBookDetailViewModel3 = this.b) != null && (mutableLiveData3 = learningBookDetailViewModel3.A) != null && (value = mutableLiveData3.getValue()) != null) {
                    C10EF c10ef3 = c10ea.LIZJ;
                    if (c10ef3 != null) {
                        str2 = c10ef3.LJ;
                    } else {
                        str2 = null;
                    }
                    value.setText(str2);
                    BookCommentResp bookCommentResp2 = c10ei2.LIZ;
                    if (bookCommentResp2 != null && (comment2 = bookCommentResp2.getComment()) != null) {
                        str3 = comment2.cid;
                    } else {
                        str3 = null;
                    }
                    value.setCid(str3);
                    BookCommentResp bookCommentResp3 = c10ei2.LIZ;
                    if (bookCommentResp3 != null && (comment = bookCommentResp3.getComment()) != null && (rating = comment.getRating()) != null) {
                        try {
                            mapEmptyMap = (Map) GsonHolder.LIZIZ().getGson().fromJson(rating, new TypeToken<Map<String, ? extends Integer>>() { // from class: X.01So
                            }.getType());
                            if (mapEmptyMap == null) {
                                mapEmptyMap = MapsKt__MapsKt.emptyMap();
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.boo.boo.pre.lea14", "ucom1", "java/lang/Exception", ProfileManager.VERSION);
                            mapEmptyMap = MapsKt__MapsKt.emptyMap();
                        }
                        if (((Integer) mapEmptyMap.get("default")) != null) {
                            fValueOf = Float.valueOf(r0.intValue());
                        }
                        value.setRating(fValueOf);
                    }
                }
            }
        }
    }

    public final void b0(C10EA c10ea, String str) {
        if (!NetworkUtils.isNetworkAvailable(getQContext().context())) {
            DmtToast.makeNeutralToast(getQContext().context(), R.string.__res_0x7f11b48d).show();
            BookCommentResp bookCommentResp = new BookCommentResp(null, "", "");
            bookCommentResp.status_code = -1;
            bookCommentResp.status_msg = C817760Vvn.LJFF(R.string.__res_0x7f115047);
            bookCommentResp.setClickUidForFe(str);
            C10EI c10ei = c10ea.LIZLLL;
            if (c10ei != null) {
                c10ei.LIZ = bookCommentResp;
            }
            d0(c10ei);
            return;
        }
        this.j = C10EL.LIZ(c10ea).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS119S1200000_38(c10ea, str, this, 1), 13), new AConsumerS125S0100000_38((Function1) new ALambdaS119S1200000_38(c10ea, this, str, 2), 13));
    }

    public final void c0(int i, boolean z) {
        UIList uIList;
        RecyclerView recyclerView;
        C10EJ c10ej = this.c;
        LynxBaseUI lynxBaseUIJ = null;
        if (c10ej != null) {
            lynxBaseUIJ = c10ej.j();
        }
        if ((lynxBaseUIJ instanceof UIList) && (uIList = (UIList) lynxBaseUIJ) != null && (recyclerView = uIList.getRecyclerView()) != null) {
            if (z) {
                int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(0, (recyclerView.computeVerticalScrollRange() - recyclerView.computeVerticalScrollOffset()) - recyclerView.getHeight());
                if (i > iCoerceAtLeast) {
                    recyclerView.animate().translationY(iCoerceAtLeast - i).setDuration(300L).start();
                    i = iCoerceAtLeast;
                }
                this.d = i;
            } else {
                recyclerView.animate().translationY(0.0f).setDuration(300L).start();
                i = -this.d;
                this.d = 0;
            }
            recyclerView.smoothScrollBy(0, i);
        }
    }

    public final void a0(C10EA c10ea, BookCommentResp bookCommentResp, String str) {
        MutableLiveData<C10EA> mutableLiveData;
        if (bookCommentResp == null) {
            return;
        }
        C10EI c10ei = c10ea.LIZLLL;
        if (c10ei != null) {
            BookCommentResp bookCommentResp2 = new BookCommentResp(null, "", "");
            bookCommentResp2.status_code = bookCommentResp.status_code;
            bookCommentResp2.status_msg = bookCommentResp.status_msg;
            bookCommentResp2.setClickUidForFe(str);
            c10ei.LIZ = bookCommentResp2;
        }
        LearningBookDetailViewModel learningBookDetailViewModel = this.b;
        if (learningBookDetailViewModel != null && (mutableLiveData = learningBookDetailViewModel.w) != null) {
            mutableLiveData.postValue(c10ea);
        }
    }
}
