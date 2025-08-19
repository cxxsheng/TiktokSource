package com.ss.android.ugc.aweme.feed.widget.bottomsearch;

import X.AbstractC916820ZrB;
import X.C0NGM;
import X.C1EWD;
import X.C1EWF;
import X.C21620319cc;
import X.C399901aE;
import X.C916730Zr2;
import X.C916790Zr8;
import X.C920120ZwV;
import X.C925450a56;
import X.C925470a58;
import X.C925480a59;
import X.C927180a7t;
import X.InterfaceC916870ZrG;
import X.InterfaceC987230bgk;
import Y.ACListenerS59S0100000_22;
import Y.AConsumerS109S0100000_22;
import Y.AFunctionS455S0100000_22;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.livesdk.preview.merge.IPreviewClientComponentKey;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.livesdk.preview.base.BottomBarAreaPriority;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWordsParams;
import com.ss.android.ugc.aweme.discover.model.suggest.WordsExtraInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.widget.bottomsearch.broadcastanchor.AnchorPointBottomBarSetting;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.abtest.experiment.FeedSearchComponentFontModeV3Exp;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchMaskMobConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS52S1300000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class PreviewBottomUniversalSearchWidget extends AbstractC916820ZrB {
    public static final String L = String.valueOf(AppContextManager.INSTANCE.getAppId());
    public static final LruCache<String, C925450a56> M = new LruCache<>(10);
    public C925450a56 A;
    public boolean B;
    public ImageView C;
    public ImageView D;
    public ImageView E;
    public SmartImageView F;
    public DuxTextView G;
    public AnimatorSet H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public String f10179J = "live_search_refresh";
    public final PreviewBottomUniversalSearchWidget$pitayaMessageHandler$1 K = new PTYMessageHandler() { // from class: com.ss.android.ugc.aweme.feed.widget.bottomsearch.PreviewBottomUniversalSearchWidget$pitayaMessageHandler$1
        @Override // com.bytedance.pitaya.api.PTYMessageHandler
        public JSONObject onMessage(JSONObject message) {
            Long lValueOf;
            String aid;
            Long lValueOf2;
            String strLIZJ;
            long jLongValue;
            Aweme aweme;
            AwemeRawAd awemeRawAdLIZIZ;
            Long creativeId;
            Long lValueOf3;
            Intrinsics.checkNotNullParameter(message, "message");
            PreviewBottomUniversalSearchWidget previewBottomUniversalSearchWidget = this.this$0;
            previewBottomUniversalSearchWidget.getClass();
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("receive Pitaya Message: ");
                sb.append(message);
                sb.append(", current_room_id=");
                Room room = previewBottomUniversalSearchWidget.v;
                if (room != null) {
                    lValueOf = Long.valueOf(room.getRoomId());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                sb.append(", aweme_id=");
                Aweme aweme2 = previewBottomUniversalSearchWidget.w;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                sb.append(aid);
                C1EWF.LIZIZ(4, "PreviewBottomUniversalSearchWidget", StringBuilderCache.release(sb));
                int iOptInt = message.optInt("code");
                int iOptInt2 = message.optInt("refresh");
                if (iOptInt == 0 && iOptInt2 == 1) {
                    String strOptString = message.optString("pitaya_upload_info");
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("pitaya_upload_info", strOptString);
                    jsonObject.addProperty("live_preview_search_style_explore", "search_bottom_bar");
                    JsonObject jsonObject2 = new JsonObject();
                    jsonObject2.add(MiPushMessage.KEY_EXTRA, jsonObject);
                    String strOptString2 = message.optString("room_id");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strOptString2);
                    if (longOrNull == null) {
                        C1EWF.LIZIZ(4, "PreviewBottomUniversalSearchWidget", "start Request Canceled: roomId is null");
                        return null;
                    }
                    Room room2 = previewBottomUniversalSearchWidget.v;
                    if (room2 != null) {
                        lValueOf2 = Long.valueOf(room2.getRoomId());
                    } else {
                        lValueOf2 = null;
                    }
                    if (!Intrinsics.areEqual(longOrNull, lValueOf2)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("start Request Canceled: roomId not match; current_room_id=");
                        Room room3 = previewBottomUniversalSearchWidget.v;
                        if (room3 != null) {
                            lValueOf3 = Long.valueOf(room3.getRoomId());
                        } else {
                            lValueOf3 = null;
                        }
                        sb2.append(lValueOf3);
                        C1EWF.LIZIZ(4, "PreviewBottomUniversalSearchWidget", StringBuilderCache.release(sb2));
                        return null;
                    }
                    String strOptString3 = message.optString("business_id");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(strOptString3);
                    if (longOrNull2 == null) {
                        C1EWF.LIZIZ(4, "PreviewBottomUniversalSearchWidget", "start Request Canceled: businessId is null");
                        return null;
                    }
                    if (PreviewBottomUniversalSearchWidget.M.get(longOrNull.toString()) != null) {
                        C1EWF.LIZIZ(4, "PreviewBottomUniversalSearchWidget", "start Request Canceled: roomId in cache");
                        return null;
                    }
                    String strOptString4 = message.optString("category_name", "aweme_live_cell");
                    Disposable disposable = previewBottomUniversalSearchWidget.u;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    if (C927180a7t.LIZ(previewBottomUniversalSearchWidget, previewBottomUniversalSearchWidget.w)) {
                        strLIZJ = C927180a7t.LIZJ(previewBottomUniversalSearchWidget.w);
                    } else {
                        strLIZJ = "";
                    }
                    if (C927180a7t.LIZ(previewBottomUniversalSearchWidget, previewBottomUniversalSearchWidget.w) && (aweme = previewBottomUniversalSearchWidget.w) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
                        jLongValue = creativeId.longValue();
                    } else {
                        jLongValue = longOrNull.longValue();
                    }
                    C925470a58 c925470a58 = LiveSearchBarWordApi.LIZ;
                    long jLongValue2 = longOrNull2.longValue();
                    Intrinsics.checkNotNull(strOptString4);
                    c925470a58.getClass();
                    previewBottomUniversalSearchWidget.u = C925470a58.LIZ(jLongValue2, strOptString4, jLongValue, strLIZJ, jsonObject2).subscribeOn(Schedulers.io()).map(new AFunctionS455S0100000_22(new ALambdaS52S1300000_22(longOrNull, message, strOptString, previewBottomUniversalSearchWidget, 2), 11)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(longOrNull, previewBottomUniversalSearchWidget, 99), 178), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(previewBottomUniversalSearchWidget, 485), 178));
                    return null;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("ignore code=");
                sb3.append(iOptInt);
                sb3.append(", refresh=");
                sb3.append(iOptInt2);
                C1EWF.LIZIZ(5, "PreviewBottomUniversalSearchWidget", StringBuilderCache.release(sb3));
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.bot7.pre40", "prseasig1me", "java/lang/Exception", ProfileManager.VERSION);
                C1EWF.LIZJ("PreviewBottomUniversalSearchWidget", "pitaya callback failed", e);
                return null;
            }
        }
    };

    /* renamed from: t, reason: collision with root package name */
    public boolean f10180t;
    public Disposable u;
    public Room v;
    public Aweme w;
    public DuxTextView x;
    public DuxTextView y;
    public FrameLayout z;

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d226c;
    }

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "PreviewBottomUniversalSearchWidget";
    }

    @Override // X.AbstractC916820ZrB, X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.o_k_res_0x7f0a65d6;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        super.gi();
    }

    @Override // X.AbstractC916820ZrB
    public final InterfaceC916870ZrG ui() {
        return BottomBarAreaPriority.UNIVERSAL_SEARCH_WIDGET;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Zh() {
        super.Zh();
        Hi();
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget
    public final String getPreviewClientComponentKey() {
        IPreviewClientComponentKey.INSTANCE.getClass();
        return IPreviewClientComponentKey.LJIIIIZZ;
    }

    @Override // X.AbstractC916820ZrB, com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        super.unLoad();
        Hi();
        Disposable disposable = this.u;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Yh() {
        super.Yh();
        if (!C927180a7t.LIZ(this, this.w)) {
            Ci();
        }
        Gi();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        Room room;
        super.hi();
        Hi();
        if (C927180a7t.LIZ(this, this.w) && (room = this.v) != null) {
            M.remove(String.valueOf(room.getRoomId()));
        }
    }

    @Override // X.AbstractC916820ZrB, com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        Hi();
        this.w = null;
        this.v = null;
        Disposable disposable = this.u;
        if (disposable != null) {
            disposable.dispose();
        }
        this.I = false;
        FrameLayout frameLayout = this.z;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            FrameLayout frameLayout2 = this.z;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
            if (!C927180a7t.LIZ(this, this.w)) {
                VHWidget.si(this, C916730Zr2.class, null, 6);
            }
        }
    }

    public final void Ci() {
        String str;
        String aid;
        if (this.f10180t) {
            return;
        }
        HashMap<String, Set<PTYMessageHandler>> map = C0NGM.LIZ;
        final String businessName = this.f10179J;
        PreviewBottomUniversalSearchWidget$pitayaMessageHandler$1 handler = this.K;
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(handler, "handler");
        HashMap<String, Set<PTYMessageHandler>> map2 = C0NGM.LIZ;
        Set<PTYMessageHandler> set = map2.get(businessName);
        if (set != null) {
            set.add(handler);
        } else {
            map2.put(businessName, SetsKt__SetsKt.mutableSetOf(handler));
            PitayaCoreFactory.getCore(L).registerMessageHandler(businessName, new PTYMessageHandler() { // from class: com.ss.android.ugc.aweme.feed.widget.bottomsearch.BottomSearchBarPitayaDispatcher$addMessageHandler$1$1
                @Override // com.bytedance.pitaya.api.PTYMessageHandler
                public JSONObject onMessage(JSONObject message) {
                    boolean z;
                    Intrinsics.checkNotNullParameter(message, "message");
                    HashMap<String, Set<PTYMessageHandler>> map3 = C0NGM.LIZ;
                    Set<PTYMessageHandler> set2 = C0NGM.LIZ.get(businessName);
                    if (set2 != null && !set2.isEmpty()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        return null;
                    }
                    Iterator<T> it = set2.iterator();
                    while (it.hasNext()) {
                        ((PTYMessageHandler) it.next()).onMessage(message);
                    }
                    return null;
                }
            });
        }
        this.f10180t = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register pitaya, holder hash=");
        sb.append(hashCode());
        sb.append(", handler hashcode=");
        sb.append(hashCode());
        sb.append("，sortInfo=");
        Aweme aweme = this.w;
        Long lValueOf = null;
        if (aweme != null) {
            str = aweme.liveSortInfo;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", awemeId=");
        Aweme aweme2 = this.w;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", roomId=");
        Room room = this.v;
        if (room != null) {
            lValueOf = Long.valueOf(room.getRoomId());
        }
        sb.append(lValueOf);
        C1EWF.LIZIZ(4, "PreviewBottomUniversalSearchWidget", StringBuilderCache.release(sb));
    }

    public final void Gi() {
        boolean z;
        String string;
        boolean zWi;
        Long l;
        Long lValueOf;
        Long l2;
        Long lValueOf2;
        FrameLayout frameLayout = this.z;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C925450a56 c925450a56 = this.A;
            if (c925450a56 != null) {
                l2 = c925450a56.LJFF;
            } else {
                l2 = null;
            }
            Room room = this.v;
            if (room != null) {
                lValueOf2 = Long.valueOf(room.getRoomId());
            } else {
                lValueOf2 = null;
            }
            if (Intrinsics.areEqual(l2, lValueOf2)) {
                return;
            }
        }
        FrameLayout frameLayout2 = this.z;
        if (frameLayout2 != null && frameLayout2.getVisibility() == 8) {
            C925450a56 c925450a562 = this.A;
            if (c925450a562 != null) {
                l = c925450a562.LJFF;
            } else {
                l = null;
            }
            Room room2 = this.v;
            if (room2 != null) {
                lValueOf = Long.valueOf(room2.getRoomId());
            } else {
                lValueOf = null;
            }
            if (Intrinsics.areEqual(l, lValueOf) && this.I) {
                return;
            }
        }
        Room room3 = this.v;
        if (room3 == null || (string = Long.valueOf(room3.getRoomId()).toString()) == null) {
            string = "";
        }
        C925450a56 c925450a563 = M.get(string);
        if (c925450a563 != null && c925450a563.LIZ()) {
            if (((Boolean) AnchorPointBottomBarSetting.LIZ.getValue()).booleanValue()) {
                C925450a56 c925450a564 = this.A;
                if (c925450a564 != null && c925450a564.LJIJ == 0) {
                    zWi = wi(new C916790Zr8(0L, 200L, Float.valueOf(1.0f), null, null, null, 248), null, null);
                } else {
                    zWi = wi(null, null, null);
                }
                if (zWi) {
                    zi(c925450a563, true);
                    return;
                }
                return;
            }
            zi(c925450a563, false);
        }
    }

    public final void Hi() {
        boolean z;
        if (this.f10180t) {
            HashMap<String, Set<PTYMessageHandler>> map = C0NGM.LIZ;
            String businessName = this.f10179J;
            PreviewBottomUniversalSearchWidget$pitayaMessageHandler$1 handler = this.K;
            Intrinsics.checkNotNullParameter(businessName, "businessName");
            Intrinsics.checkNotNullParameter(handler, "handler");
            HashMap<String, Set<PTYMessageHandler>> map2 = C0NGM.LIZ;
            Set<PTYMessageHandler> set = map2.get(businessName);
            if (set != null && !set.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                boolean zRemove = set.remove(handler);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("removeMessageHandler: ");
                sb.append(zRemove);
                sb.append(", handler.hasCode=");
                sb.append(handler.hashCode());
                C1EWD.LIZJ(4, "PreviewBottomUniversalSearchWidget", StringBuilderCache.release(sb));
                if (set.isEmpty()) {
                    map2.remove(businessName);
                    PitayaCoreFactory.getCore(L).removeMessageHandler(businessName);
                }
            }
            this.f10180t = false;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("unregister pitaya; holder_hash=");
            sb2.append(hashCode());
            sb2.append(", handler hashcode=");
            sb2.append(hashCode());
            C1EWF.LIZIZ(4, "PreviewBottomUniversalSearchWidget", StringBuilderCache.release(sb2));
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        FrameLayout frameLayout;
        DuxTextView duxTextView;
        DuxTextView duxTextView2;
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        SmartImageView smartImageView;
        super.Wh();
        ViewGroup viewGroup = this.containerView;
        DuxTextView duxTextView3 = null;
        if (viewGroup != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.o_k_res_0x7f0a65d6);
        } else {
            frameLayout = null;
        }
        this.z = frameLayout;
        View view = this.contentView;
        if (view != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xg5);
        } else {
            duxTextView = null;
        }
        this.x = duxTextView;
        View view2 = this.contentView;
        if (view2 != null) {
            duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.w6e);
        } else {
            duxTextView2 = null;
        }
        this.y = duxTextView2;
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.xgv);
        }
        ViewGroup viewGroup3 = this.containerView;
        if (viewGroup3 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.dl_);
        } else {
            imageView = null;
        }
        this.E = imageView;
        ViewGroup viewGroup4 = this.containerView;
        if (viewGroup4 != null) {
            imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.yyj);
        } else {
            imageView2 = null;
        }
        this.C = imageView2;
        ViewGroup viewGroup5 = this.containerView;
        if (viewGroup5 != null) {
            imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.hp5);
        } else {
            imageView3 = null;
        }
        this.D = imageView3;
        ViewGroup viewGroup6 = this.containerView;
        if (viewGroup6 != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.xgu);
        } else {
            smartImageView = null;
        }
        this.F = smartImageView;
        ViewGroup viewGroup7 = this.containerView;
        if (viewGroup7 != null) {
            duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup7, R.id.xgw);
        }
        this.G = duxTextView3;
        Eh().cl1().onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 483), 178));
        Eh().Zk1().onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 484), 178));
        FrameLayout frameLayout2 = this.z;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout2, new ACListenerS59S0100000_22(this, 34));
        }
        C21620319cc c21620319cc = C21620319cc.LIZIZ;
        if (c21620319cc.LJ() && FeedSearchComponentFontModeV3Exp.LIZ()) {
            InterfaceC987230bgk interfaceC987230bgkLJFF = c21620319cc.LJFF();
            if (interfaceC987230bgkLJFF == FeedFontMode.SCALE_115) {
                DuxTextView duxTextView4 = this.x;
                if (duxTextView4 != null) {
                    duxTextView4.setTextSize(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                DuxTextView duxTextView5 = this.y;
                if (duxTextView5 != null) {
                    duxTextView5.setTextSize(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                DuxTextView duxTextView6 = this.G;
                if (duxTextView6 != null) {
                    duxTextView6.setTextSize(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                ImageView imageView4 = this.E;
                if (imageView4 != null) {
                    Di(imageView4, 3, 1.15f, 3);
                    return;
                }
                return;
            }
            if (interfaceC987230bgkLJFF != FeedFontMode.SCALE_130) {
                return;
            }
            DuxTextView duxTextView7 = this.x;
            if (duxTextView7 != null) {
                duxTextView7.setTextSize(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            DuxTextView duxTextView8 = this.y;
            if (duxTextView8 != null) {
                duxTextView8.setTextSize(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            DuxTextView duxTextView9 = this.G;
            if (duxTextView9 != null) {
                duxTextView9.setTextSize(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            ImageView imageView5 = this.E;
            if (imageView5 != null) {
                Di(imageView5, 3, 1.3f, 3);
            }
            SmartImageView smartImageView2 = this.F;
            if (smartImageView2 != null) {
                Di(smartImageView2, 16, 1.15f, 16);
            }
            ImageView imageView6 = this.C;
            if (imageView6 != null) {
                ViewGroup.LayoutParams layoutParams = imageView6.getLayoutParams();
                float f = 22;
                layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            ImageView imageView7 = this.D;
            if (imageView7 == null) {
                return;
            }
            Di(imageView7, 10, 1.15f, 20);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Sh(int i) {
        super.Sh(i);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Uh(int i) {
        super.Uh(i);
        Gi();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        String str;
        C920120ZwV c920120ZwV;
        if (room == null) {
            return;
        }
        VHPreviewContext vHPreviewContextEh = Eh();
        Aweme aweme = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        }
        this.w = aweme;
        this.v = room;
        if (C927180a7t.LIZ(this, aweme)) {
            str = "ad_live_search_refresh";
        } else {
            str = "live_search_refresh";
        }
        this.f10179J = str;
    }

    public final void Ai(String str) {
        Object obj;
        String str2;
        String str3;
        JSONObject jSONObject;
        String strOptString;
        String str4;
        String str5;
        String str6;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        String strOptString2;
        String string;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via((View) this.containerView);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        for (Map.Entry<String, Object> entry : btmSDK.createReportParams("a1128.b0438.c82576.d0", pageFinderVia).entrySet()) {
            Object value = entry.getValue();
            if (value != null && (string = value.toString()) != null) {
                eventMapBuilderNewBuilder.appendParam(entry.getKey(), string);
            }
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", Eh().j);
        C925450a56 c925450a56 = this.A;
        if (c925450a56 == null || (obj = c925450a56.LJFF) == null) {
            obj = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_group_id", obj);
        C925450a56 c925450a562 = this.A;
        HashMap<String, String> mapLIZ = null;
        if (c925450a562 != null) {
            str2 = c925450a562.LIZIZ;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        String str7 = "live_cell";
        eventMapBuilderNewBuilder.appendParam("search_position", "live_cell");
        C925450a56 c925450a563 = this.A;
        if (c925450a563 != null) {
            str3 = c925450a563.LIZ;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("words_content", str3);
        C925450a56 c925450a564 = this.A;
        if (c925450a564 != null) {
            jSONObject = c925450a564.LJ;
        } else {
            jSONObject = null;
        }
        if (C927180a7t.LIZ(this, this.w)) {
            strOptString = "ad_related_search_anchor_live";
        } else if (jSONObject == null || (strOptString = jSONObject.optString("words_source", "related_search_anchor_live")) == null) {
            strOptString = "related_search_anchor_live";
        }
        eventMapBuilderNewBuilder.appendParam("words_source", strOptString);
        C925450a56 c925450a565 = this.A;
        if (c925450a565 != null && (jSONObject3 = c925450a565.LJ) != null && (strOptString2 = jSONObject3.optString("enter_group_type", "live_cell")) != null) {
            str7 = strOptString2;
        }
        eventMapBuilderNewBuilder.appendParam("enter_group_type", str7);
        eventMapBuilderNewBuilder.appendParam("words_num", 1);
        C925450a56 c925450a566 = this.A;
        if (c925450a566 != null) {
            str4 = c925450a566.LJI;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, str4);
        C925450a56 c925450a567 = this.A;
        if (c925450a567 != null) {
            str5 = c925450a567.LJII;
        } else {
            str5 = null;
        }
        eventMapBuilderNewBuilder.appendParam("impr_id", str5);
        eventMapBuilderNewBuilder.appendParam("words_position", "0");
        C925450a56 c925450a568 = this.A;
        if (c925450a568 != null) {
            str6 = c925450a568.LJIILIIL;
        } else {
            str6 = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("tag_type", str6);
        C925450a56 c925450a569 = this.A;
        if (c925450a569 != null && (jSONObject2 = c925450a569.LJ) != null) {
            mapLIZ = C399901aE.LIZ(jSONObject2);
        }
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) mapLIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.bottomsearch.PreviewBottomUniversalSearchWidget", "com.ss.android.ugc.aweme.feed.widget.bottomsearch.PreviewBottomUniversalSearchWidget", "logTeaEvent", "(Ljava/lang/String;)V", "0");
    }

    @Override // X.AbstractC916820ZrB, X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        String str;
        Aweme aweme;
        String[] strArrLIZIZ;
        C920120ZwV c920120ZwV;
        if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            return false;
        }
        String str2 = null;
        if (vHPreviewContext != null) {
            str = vHPreviewContext.j;
        } else {
            str = null;
        }
        if ((vHPreviewContext instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContext) != null) {
            aweme = c920120ZwV.x2;
        } else {
            aweme = null;
        }
        if (C927180a7t.LIZIZ(aweme, str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isAdLivePreviewBottomBar, ");
            if (vHPreviewContext != null) {
                str2 = vHPreviewContext.j;
            }
            sb.append(str2);
            C1EWF.LIZIZ(4, "PreviewBottomUniversalSearchWidget", StringBuilderCache.release(sb));
            return true;
        }
        C925480a59 c925480a59 = (C925480a59) LiveSearchUniversalBottomBarSetting.LIZIZ.getValue();
        if (!c925480a59.LIZ() || (strArrLIZIZ = c925480a59.LIZIZ()) == null) {
            return false;
        }
        if (vHPreviewContext != null) {
            str2 = vHPreviewContext.j;
        }
        if (!ArraysKt___ArraysKt.contains(strArrLIZIZ, str2)) {
            return false;
        }
        return true;
    }

    public final void zi(C925450a56 c925450a56, boolean z) {
        String hideWords;
        boolean z2;
        String str;
        AnimatorSet animatorSet;
        String str2;
        String str3;
        String str4;
        Long l;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        AnimatorSet animatorSet2;
        List<TypeWords> listLIZ;
        TypeWords typeWords;
        TypeWordsParams typeWordsParamsLIZ;
        WordsExtraInfo wordsExtraInfo;
        Unit unit = null;
        string = null;
        String string = null;
        String str5 = null;
        if (!C927180a7t.LIZ(this, this.w)) {
            VHWidget.Mh(this, C916730Zr2.class, null, 6);
        }
        this.A = c925450a56;
        SuggestWordResponse suggestWordResponse = c925450a56.LJIJI;
        if (suggestWordResponse != null && (listLIZ = suggestWordResponse.LIZ()) != null && (typeWords = (TypeWords) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null && (typeWordsParamsLIZ = typeWords.LIZ()) != null && (wordsExtraInfo = typeWordsParamsLIZ.getWordsExtraInfo()) != null) {
            hideWords = wordsExtraInfo.getHideWords();
        } else {
            hideWords = null;
        }
        if (Intrinsics.areEqual(hideWords, ProfileManager.VERSION) && SearchMaskMobConfig.LIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            this.I = true;
            AnimatorSet animatorSet3 = this.H;
            if (animatorSet3 != null && animatorSet3.isRunning() && (animatorSet2 = this.H) != null) {
                animatorSet2.end();
            }
            if (z) {
                ViewGroup viewGroup = this.containerView;
                if (viewGroup != null && (viewPropertyAnimatorAnimate = viewGroup.animate()) != null) {
                    viewPropertyAnimatorAnimate.cancel();
                }
                ViewGroup viewGroup2 = this.containerView;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(8);
                }
            }
            FrameLayout frameLayout = this.z;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            String str6 = c925450a56.LIZ;
            if (str6 != null) {
                Set setMutableSetOf = SetsKt__SetsKt.mutableSetOf(str6);
                ISearchService iSearchServiceLIZ = ISearchService.Companion.LIZ(ISearchService.LIZ);
                C925450a56 c925450a562 = this.A;
                if (c925450a562 != null && (l = c925450a562.LJFF) != null) {
                    string = l.toString();
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("key_live_feed_bar", setMutableSetOf);
                iSearchServiceLIZ.LLILL(string, linkedHashMap, false);
            }
            str = "trending_show_masked";
        } else {
            C925450a56 c925450a563 = this.A;
            if (c925450a563 != null && c925450a563.LJIIJ != null) {
                SmartImageView smartImageView = this.F;
                if (smartImageView != null) {
                    smartImageView.setVisibility(0);
                }
                if (c925450a563 != null) {
                    str3 = c925450a563.LJIIJ;
                } else {
                    str3 = null;
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(CollectionsKt__CollectionsJVMKt.listOf(str3)));
                lightenImageRequestBuilderLoad.intoImageView(this.F);
                lightenImageRequestBuilderLoad.display();
            } else {
                SmartImageView smartImageView2 = this.F;
                if (smartImageView2 != null) {
                    smartImageView2.setVisibility(8);
                }
            }
            if (c925450a563 != null && c925450a563.LJIIJJI != null) {
                DuxTextView duxTextView = this.G;
                if (duxTextView != null) {
                    duxTextView.setVisibility(0);
                }
                DuxTextView duxTextView2 = this.G;
                if (duxTextView2 != null) {
                    if (c925450a563 != null) {
                        str2 = c925450a563.LJIIJJI;
                    } else {
                        str2 = null;
                    }
                    duxTextView2.setText(str2);
                }
                if (c925450a563 != null && c925450a563.LJIIL != null) {
                    try {
                        DuxTextView duxTextView3 = this.G;
                        if (duxTextView3 != null) {
                            if (c925450a563 != null) {
                                str5 = c925450a563.LJIIL;
                            }
                            duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str5));
                            unit = Unit.INSTANCE;
                        }
                        Result.m1866constructorimpl(unit);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.w.bot7.pre40", "sebotbarsty", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            } else {
                DuxTextView duxTextView4 = this.G;
                if (duxTextView4 != null) {
                    duxTextView4.setVisibility(8);
                }
            }
            DuxTextView duxTextView5 = this.y;
            if (duxTextView5 != null) {
                duxTextView5.setText(c925450a56.LIZ);
            }
            if (!z) {
                C925450a56 c925450a564 = this.A;
                if (c925450a564 != null && c925450a564.LJIJ == 0) {
                    AnimatorSet animatorSet4 = this.H;
                    if (animatorSet4 != null && animatorSet4.isRunning() && (animatorSet = this.H) != null) {
                        animatorSet.end();
                    }
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, (int) UIUtils.dip2Px(this.context, 40.0f));
                    valueAnimatorOfInt.setDuration(340L);
                    valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this, 96));
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.setDuration(250L);
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this, 95));
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    animatorSet5.playTogether(valueAnimatorOfFloat);
                    animatorSet5.playTogether(valueAnimatorOfInt);
                    this.H = animatorSet5;
                    TimonTransmit.android_animation_Animator_addListener(animatorSet5, new Animator.AnimatorListener() { // from class: X.07ke
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            FrameLayout frameLayout2 = this.a.z;
                            if (frameLayout2 != null) {
                                frameLayout2.setAlpha(1.0f);
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            FrameLayout frameLayout2 = this.a.z;
                            if (frameLayout2 != null) {
                                frameLayout2.setVisibility(0);
                            }
                            FrameLayout frameLayout3 = this.a.z;
                            if (frameLayout3 != null) {
                                frameLayout3.setAlpha(0.0f);
                            }
                        }
                    });
                    animatorSet5.setInterpolator(new PathInterpolator(0.58f, 0.0f, 0.4f, 1.0f));
                    animatorSet5.start();
                } else {
                    FrameLayout frameLayout2 = this.z;
                    if (frameLayout2 != null) {
                        frameLayout2.setVisibility(0);
                    }
                }
            }
            str = "trending_show";
        }
        Ai(str);
        if (z2) {
            str4 = "trending_words_show_masked";
        } else {
            str4 = "trending_words_show";
        }
        Ai(str4);
    }

    public final void Di(View view, int i, float f, int i2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = MathKt__MathJVMKt.roundToInt(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * f);
        layoutParams.width = MathKt__MathJVMKt.roundToInt(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * f);
    }
}
