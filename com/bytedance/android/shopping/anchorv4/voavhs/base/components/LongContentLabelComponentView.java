package com.bytedance.android.shopping.anchorv4.voavhs.base.components;

import X.C0CUQ;
import X.C0CYF;
import X.C0D6L;
import X.C0XNL;
import X.C317750CQw;
import X.C321790Ccg;
import X.C321800Cch;
import X.C324130CgS;
import X.C337460D4r;
import X.InterfaceC319430CXi;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.Background;
import com.bytedance.android.shopping.anchorv4.dto.base.ShowEvent;
import com.bytedance.android.shopping.anchorv4.dto.components.LongContentLabelComponent;
import com.bytedance.android.shopping.anchorv4.dto.components.LynxAirCardComponent;
import com.bytedance.android.shopping.anchorv4.dto.components.MultiCouponButtonComponent;
import com.bytedance.android.shopping.anchorv4.dto.components.MultiGradientTextWithIconsComponent;
import com.bytedance.android.shopping.anchorv4.dto.components.TagsScrollBoxComponent;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.LongContentLabelComponentView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes53.dex */
public final class LongContentLabelComponentView extends LinearLayout implements ActionHubAccessor, C0CYF, ByteXGenericLifecycleObserver {
    public static final C317750CQw Companion = new Object() { // from class: X.0CQw
    };
    public static final String TAG = C324130CgS.class.getSimpleName();
    public Map<Integer, View> _$_findViewCache;
    public InterfaceC319430CXi actionHub;
    public Lifecycle cachedLifecycle;
    public final C0D6L cardLifeCycle;
    public C321790Ccg couponButtonView;
    public LongContentLabelComponent descriptionVO;
    public TagsScrollBoxComponentView headButtonView;
    public C321800Cch headLabelView;
    public IECLiveHybridComponent hybridComponent;
    public boolean isLynx;
    public ECLynxCard lynxCard;
    public final C337460D4r radiusHelper;
    public final Lazy root$delegate;
    public String schema;
    public C0CUQ skuSpecText;
    public TagsScrollBoxComponentView tailButtonView;

    public boolean com_bytedance_android_shopping_anchorv4_voavhs_base_components_LongContentLabelComponentView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            destroy$ec_shopping_impl_release();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_shopping_anchorv4_voavhs_base_components_LongContentLabelComponentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public InterfaceC319430CXi actionHub() {
        return this.actionHub;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public Object descriptionVO() {
        return this.descriptionVO;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public void dispatchPossibleShow() {
        ActionHubAccessor.DefaultImpls.LIZIZ(this);
    }

    public final String getSchema() {
        return this.schema;
    }

    public final C0CUQ getSkuSpecText() {
        return this.skuSpecText;
    }

    public final boolean isLynxView() {
        return this.isLynx;
    }

    private final LinearLayout getRoot() {
        return (LinearLayout) this.root$delegate.getValue();
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public Action associatedAction() {
        LongContentLabelComponent longContentLabelComponent = this.descriptionVO;
        if (longContentLabelComponent != null) {
            return longContentLabelComponent.getAction();
        }
        return null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void destroy$ec_shopping_impl_release() {
        IECLiveHybridComponent iECLiveHybridComponent = this.hybridComponent;
        if (iECLiveHybridComponent != null) {
            iECLiveHybridComponent.release();
        }
        Lifecycle lifecycle = this.cachedLifecycle;
        if (lifecycle != null) {
            lifecycle.removeObserver(this);
        }
    }

    public final LinearLayout getHeadLayout() {
        return (LinearLayout) _$_findCachedViewById(R.id.p1__res_0x7f0a6a80);
    }

    @Override // X.C0CYF
    public List<ShowEvent> showEvent() {
        LongContentLabelComponent longContentLabelComponent = this.descriptionVO;
        if (longContentLabelComponent != null) {
            return longContentLabelComponent.getShowEvent();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onAttachedToWindow() {
        /*
            r2 = this;
            super.onAttachedToWindow()
            androidx.lifecycle.LifecycleOwner r0 = X.C323820Cfx.LIZ(r2)
            if (r0 == 0) goto L2e
            androidx.lifecycle.Lifecycle r1 = r0.getLifecycle()
            if (r1 != 0) goto L26
        Lf:
            android.content.Context r0 = r2.getContext()
            boolean r0 = r0 instanceof androidx.lifecycle.LifecycleOwner
            if (r0 == 0) goto L26
            android.content.Context r1 = r2.getContext()
            java.lang.String r0 = "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            androidx.lifecycle.LifecycleOwner r1 = (androidx.lifecycle.LifecycleOwner) r1
            androidx.lifecycle.Lifecycle r1 = r1.getLifecycle()
        L26:
            r2.cachedLifecycle = r1
            if (r1 == 0) goto L2d
            r1.addObserver(r2)
        L2d:
            return
        L2e:
            r1 = 0
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.base.components.LongContentLabelComponentView.onAttachedToWindow():void");
    }

    public final void setSkuSpecText(C0CUQ c0cuq) {
        this.skuSpecText = c0cuq;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public String getOnLimitClickBindKey(Action action) {
        return ActionHubAccessor.DefaultImpls.LIZJ(action);
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public void setActionHub(InterfaceC319430CXi hub) {
        Intrinsics.checkNotNullParameter(hub, "hub");
        this.actionHub = hub;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LongContentLabelComponentView(Context context) {
        this(context, null, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.radiusHelper.LJ(canvas);
        super.draw(canvas);
        this.radiusHelper.LIZLLL(canvas);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void update(LongContentLabelComponent longContentLabelComponent) {
        TagsScrollBoxComponentView tagsScrollBoxComponentView;
        C321800Cch c321800Cch;
        C321790Ccg c321790Ccg;
        TagsScrollBoxComponentView tagsScrollBoxComponentView2;
        if (longContentLabelComponent == null) {
            return;
        }
        this.descriptionVO = longContentLabelComponent;
        TagsScrollBoxComponent headButtons = longContentLabelComponent.getHeadButtons();
        if (headButtons != null && (tagsScrollBoxComponentView2 = this.headButtonView) != null) {
            tagsScrollBoxComponentView2.g = headButtons;
        }
        MultiCouponButtonComponent headCouponButtons = longContentLabelComponent.getHeadCouponButtons();
        if (headCouponButtons != null && (c321790Ccg = this.couponButtonView) != null) {
            c321790Ccg.b = headCouponButtons;
        }
        MultiGradientTextWithIconsComponent headLabels = longContentLabelComponent.getHeadLabels();
        if (headLabels != null && (c321800Cch = this.headLabelView) != null) {
            c321800Cch.b = headLabels;
        }
        TagsScrollBoxComponent tailButtons = longContentLabelComponent.getTailButtons();
        if (tailButtons != null && (tagsScrollBoxComponentView = this.tailButtonView) != null) {
            tagsScrollBoxComponentView.g = tailButtons;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01d6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0277  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.shopping.anchorv4.voavhs.base.components.LongContentLabelComponentView bind(com.bytedance.android.shopping.anchorv4.dto.components.LongContentLabelComponent r20) {
        /*
            Method dump skipped, instructions count: 907
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.base.components.LongContentLabelComponentView.bind(com.bytedance.android.shopping.anchorv4.dto.components.LongContentLabelComponent):com.bytedance.android.shopping.anchorv4.voavhs.base.components.LongContentLabelComponentView");
    }

    public void configPossibleAction(View view, Action action) {
        ActionHubAccessor.DefaultImpls.LIZ(this, view, action);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LongContentLabelComponentView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_bytedance_android_shopping_anchorv4_voavhs_base_components_LongContentLabelComponentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(LongContentLabelComponentView longContentLabelComponentView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(longContentLabelComponentView.com_bytedance_android_shopping_anchorv4_voavhs_base_components_LongContentLabelComponentView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, longContentLabelComponentView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.ba.com7.LongContentLabelComponentView", "com_bytedance_android_shopping_anchorv4_voavhs_base_components_LongContentLabelComponentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final LongContentLabelComponentView bindLynxAirCard(LynxAirCardComponent lynxAirCardComponent, Background background) {
        this.schema = lynxAirCardComponent.getSchema();
        String schema = lynxAirCardComponent.getSchema();
        if (schema != null) {
            if (this.lynxCard == null) {
                this.lynxCard = new ECLynxCard();
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ECLynxLoadParam.Builder builder = new ECLynxLoadParam.Builder(context, schema, this);
            builder.timeoutThreshold(2000L);
            builder.initData(lynxAirCardComponent.getData());
            builder.lifecycle(this.cardLifeCycle);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            AnchorV4DataManager.LIZ.getClass();
            String str = AnchorV4DataManager.LJ;
            if (str != null) {
                linkedHashMap.put("identifier", str);
            }
            builder.ecGlobalProps(linkedHashMap);
            ECLynxLoadParam eCLynxLoadParamBuild = builder.build();
            ECLynxCard eCLynxCard = this.lynxCard;
            if (eCLynxCard != null) {
                eCLynxCard.load(eCLynxLoadParamBuild);
            }
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.bytedance.android.shopping.anchorv4.voavhs.base.components.LongContentLabelComponentView bindLynxCard(com.bytedance.android.shopping.anchorv4.dto.components.LynxCardComponent r14, com.bytedance.android.shopping.anchorv4.dto.base.Background r15) {
        /*
            r13 = this;
            java.lang.String r0 = r14.getSchema()
            r13.schema = r0
            java.lang.String r1 = r14.getSchema()
            if (r1 == 0) goto L82
            java.lang.String r0 = r14.getData()
            if (r0 == 0) goto L5e
            org.json.JSONObject r0 = X.C337620D5h.LJIJI(r0)
            if (r0 == 0) goto L5e
            java.util.Map r4 = X.C396401Zf.LIZIZ(r0)
        L1c:
            android.net.Uri r0 = android.net.Uri.parse(r1)
            android.net.Uri$Builder r3 = r0.buildUpon()
            X.02YQ r0 = X.C02YQ.LIZ
            r0.getClass()
            boolean r0 = X.C02YQ.LIZ()
            if (r0 == 0) goto L36
            java.lang.String r1 = "disable_host_jsb_method"
            java.lang.String r0 = "1"
            r3.appendQueryParameter(r1, r0)
        L36:
            if (r4 == 0) goto L60
            java.util.Set r0 = r4.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L40:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L60
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = r0.toString()
            r3.appendQueryParameter(r1, r0)
            goto L40
        L5e:
            r4 = 0
            goto L1c
        L60:
            com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager r0 = com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager.LIZ
            r0.getClass()
            java.lang.String r1 = com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager.LJ
            if (r1 == 0) goto L6e
            java.lang.String r0 = "identifier"
            r3.appendQueryParameter(r0, r1)
        L6e:
            android.net.Uri r0 = r3.build()
            java.lang.String r3 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent r0 = r13.hybridComponent
            if (r0 == 0) goto L83
            r0.renderTemplate(r3, r4)
        L82:
            return r13
        L83:
            android.content.Context r2 = r13.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            r5 = 0
            r10 = 0
            com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil$HybridType r7 = com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil.HybridType.LYNX
            boolean r0 = r2 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto Le6
            r0 = r2
            androidx.core.app.ComponentActivity r0 = (androidx.core.app.ComponentActivity) r0
            if (r0 == 0) goto Le6
            androidx.lifecycle.Lifecycle r8 = r0.getLifecycle()
        L9d:
            r9 = 1
            r6 = r5
            r11 = r5
            r12 = r5
            com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent r0 = com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil.createLiveHybridComponent(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r13.hybridComponent = r0
            r2 = 0
            if (r15 == 0) goto Le2
            com.bytedance.android.shopping.anchorv4.dto.base.Padding r0 = r15.getPadding()
            if (r0 == 0) goto Le2
            int r0 = r0.getTop()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = X.C357840Dtj.LIZIZ(r0)
        Lbc:
            com.bytedance.android.shopping.anchorv4.dto.base.Padding r0 = r15.getPadding()
            if (r0 == 0) goto Lce
            int r0 = r0.getBottom()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r2 = X.C357840Dtj.LIZIZ(r0)
        Lce:
            java.lang.Integer r0 = r14.getHeight()
            if (r0 != 0) goto Lda
            r0 = 60
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        Lda:
            int r0 = X.C357840Dtj.LIZIZ(r0)
            r13.addHybridView(r1, r2, r0)
            return r13
        Le2:
            r1 = 0
            if (r15 == 0) goto Lce
            goto Lbc
        Le6:
            r8 = r5
            goto L9d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.base.components.LongContentLabelComponentView.bindLynxCard(com.bytedance.android.shopping.anchorv4.dto.components.LynxCardComponent, com.bytedance.android.shopping.anchorv4.dto.base.Background):com.bytedance.android.shopping.anchorv4.voavhs.base.components.LongContentLabelComponentView");
    }

    private final void addHybridView(int i, int i2, int i3) {
        View hybridView;
        IECLiveHybridComponent iECLiveHybridComponent = this.hybridComponent;
        if (iECLiveHybridComponent != null && (hybridView = iECLiveHybridComponent.getHybridView()) != null) {
            getRoot().addView(hybridView, new LinearLayout.LayoutParams(-1, (i3 - i2) - i));
        } else {
            setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0D6L] */
    public LongContentLabelComponentView(Context context, AttributeSet attributeSet, InterfaceC319430CXi interfaceC319430CXi) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.actionHub = interfaceC319430CXi;
        this._$_findViewCache = new LinkedHashMap();
        this.radiusHelper = new C337460D4r(this);
        this.root$delegate = LazyKt__LazyJVMKt.lazy(new Function0<LinearLayout>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.base.components.LongContentLabelComponentView$root$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ LinearLayout invoke() {
                return (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.p1_);
            }
        });
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d3403, this, true);
        this.cardLifeCycle = new IECLynxCardLifeCycle.Base() { // from class: X.0D6L
            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle.Base, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onRuntimeReady() throws JSONException {
                ECLynxCard eCLynxCard = this.a.lynxCard;
                if (eCLynxCard != null) {
                    eCLynxCard.onShow();
                }
                ECLogService eCLogService = ECLogService.INSTANCE;
                String str = LongContentLabelComponentView.TAG;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                eCLogService.tag(str).i("IECLynxCardLifeCycle onRuntimeReady");
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle.Base, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onLoadFailed(ECLynxCardErrorType type, Integer num, String str) {
                Intrinsics.checkNotNullParameter(type, "type");
                ECLogService eCLogService = ECLogService.INSTANCE;
                String str2 = LongContentLabelComponentView.TAG;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$cp(...)");
                ECLogService.ECLogger eCLoggerTag = eCLogService.tag(str2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IECLynxCardLifeCycle onLoadFailed: type:");
                sb.append(type.name());
                sb.append(", errorCode: ");
                sb.append(num);
                sb.append(", errorMsg: ");
                sb.append(str);
                eCLoggerTag.i(StringBuilderCache.release(sb));
            }
        };
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.radiusHelper.LIZJ(i, i2);
    }
}
